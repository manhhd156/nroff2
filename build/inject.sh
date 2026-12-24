#!/bin/bash
# =============================================================================
# inject.sh — Recompile một hoặc nhiều file patch/*.java rồi inject class vào
# NgocRongChay JAR. Tự detect: không truyền đối số = đọc build/patches.list,
# nếu không có file đó = build tất cả patch/.
#
# Cách dùng:
#   ./inject.sh                          # đọc build/patches.list (default)
#   ./inject.sh GodWheelFix             # build 1 file (CLI override file)
#   ./inject.sh "A,B,C"                  # build nhiều file (CLI override file)
#   ./inject.sh GodWheelFix v2.4.3r35   # đổi version JAR nguồn
#
# File manifest build/patches.list: mỗi dòng 1 tên patch (không .java),
# dòng bắt đầu bằng `#` là comment. CLI args override file.
#
# Biến môi trường:
#   CLEAN=1   xoá classes/, orig_classes/, META-INF/ trước khi build
#   DRY_RUN=1 chỉ in plan, không compile/inject
#   NO_AUTO_DEPS=1 tắt auto-resolve patch dependency (chỉ build đúng file user)
#   NO_DEDUP=1 / NO_STRIP=1 / NO_PKG_DEDUP=1 / NO_STUB_OVERRIDE=1 tắt từng bước
#
# Cấu trúc (tính từ build/inject.sh):
#   ../../NgocRongChay-<version>.jar        # JAR gốc (input)
#   ./libs/{cldcapi11,midpapi20,microemu-jsr-135}.jar
#   ./stubs/                                  # stub cho a.* mới (optional)
#   ./classes/                                # output compile
#   ./orig_classes/                           # patch/ + a/ extract từ JAR gốc
#   ./META-INF/                               # manifest tạm
#   ./NgocRongOff-<version>-<hash6>.jar       # JAR output (hash ổn định theo file list)
# =============================================================================
set -euo pipefail

# ---------- Helpers (định nghĩa sớm để dùng trong Args) ----------
# Dùng tên bclog để tránh đụng với macOS `log` builtin (khi script gọi `log` không đứng đầu pipeline).
bclog() { printf '\033[1;34m[build]\033[0m %s\n' "$*"; }
warn()  { printf '\033[1;33m[warn]\033[0m %s\n' "$*" >&2; }
die()   { printf '\033[1;31m[fail]\033[0m %s\n' "$*" >&2; exit 1; }

# ---------- Args ----------
VERSION="${2:-r514}"
PATCH_ARG="${1:-}"

# ---------- Paths ----------
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
REPO_DIR="$(cd "${SCRIPT_DIR}/.." && pwd)"
ROOT_DIR="$(cd "${REPO_DIR}/.." && pwd)"

# ---------- File manifest (optional default) ----------
# Định dạng build/patches.list:
#   - Mỗi dòng 1 tên patch (không .java)
#   - Dòng bắt đầu bằng `#` = comment
#   - Dòng rỗng / whitespace-only = skip
# Nếu không truyền args (PATCH_ARG rỗng) và file tồn tại → đọc từ file.
# Nếu cả args và file đều rỗng → auto-detect (build tất cả patch/*.java).
PATCHES_LIST="${SCRIPT_DIR}/patches.list"
if [[ -z "${PATCH_ARG}" && -f "${PATCHES_LIST}" ]]; then
    PATCH_ARG=$(grep -vE '^[[:space:]]*(#|$)' "${PATCHES_LIST}" 2>/dev/null \
        | sed 's/[[:space:]]*$//' | paste -sd, -)
    if [[ -n "${PATCH_ARG}" ]]; then
        bclog "Đọc danh sách từ ${PATCHES_LIST}"
    fi
fi

SRC_JAR="${ROOT_DIR}/NgocRongChay-${VERSION}.jar"
LIB_DIR="${SCRIPT_DIR}/libs"
STUB_DIR="${SCRIPT_DIR}/stubs"
MANIFEST_DIR="${SCRIPT_DIR}/META-INF"

# ---------- Helpers (đã định nghĩa ở đầu script) ----------

J2ME_CP="${LIB_DIR}/cldcapi11.jar:${LIB_DIR}/midpapi20.jar:${LIB_DIR}/microemu-jsr-135.jar"

# ---------- Java target version ----------
# Mặc định 1.7 (J2ME gốc). Nếu JDK ≥ 17 gặp NullPointerException lúc desugar
# (TransTypes.visitApply "erasedType is null"), set biến này sang 1.8:
#   JAVA_TARGET=1.8 ./inject.sh
# 1.8 bytecode vẫn chạy được trên JVM J2ME/PhoneMe/JBlend hỗ trợ ≥ Java 1.5.
JAVA_TARGET="${JAVA_TARGET:-1.7}"

# ---------- Case-sensitive working dir ----------
# macOS APFS mặc định case-INSENSITIVE → jar xf trích a/X.class ra filesystem
# sẽ đụng với file X/x đã có, làm javac báo "wrong class: a.x".
# Fix: extract + compile trên case-sensitive sparseimage (/Volumes/jcsfs).
CS_VOL="/Volumes/jcsfs"
if [[ -d "${CS_VOL}" ]]; then
    WORK_BASE="${CS_VOL}/build_work_$(basename "${REPO_DIR}")"
    bclog "Dùng case-sensitive FS: ${WORK_BASE}"
else
    WORK_BASE="${SCRIPT_DIR}"
    warn "/Volumes/jcsfs chưa mount → dùng FS mặc định (CÓ THỂ FAIL với X/x conflict)"
fi
CLASSES_DIR="${WORK_BASE}/classes"
ORIG_DIR="${WORK_BASE}/orig_classes"

# ---------- Hash helper (chọn shasum/sha256sum portable) ----------
pick_hash_cmd() {
    if   command -v shasum    >/dev/null 2>&1; then echo "shasum -a 256"
    elif command -v sha256sum >/dev/null 2>&1; then echo "sha256sum"
    else echo ""
    fi
}
HASH_TOOL="$(pick_hash_cmd)"
hash_str() {
    # $1 = string
    if [[ -z "${HASH_TOOL}" ]]; then
        # fallback: cksum (không phải crypto, chỉ để ổn định tên file)
        printf '%s' "$1" | cksum | awk '{print $1}'
    else
        printf '%s' "$1" | ${HASH_TOOL} | awk '{print $1}'
    fi
}

# ---------- Resolve danh sách file patch ----------
resolve_targets() {
    # Lấy danh sách tên file (không có .java), in ra mỗi dòng 1 tên
    local raw="$1"
    local -a names=()

    if [[ -z "${raw}" ]]; then
        # Auto: tất cả patch/*.java
        if [[ ! -d "${REPO_DIR}/patch" ]]; then
            die "Không thấy thư mục patch/: ${REPO_DIR}/patch"
        fi
        while IFS= read -r -d '' f; do
            names+=("$(basename "${f}" .java)")
        done < <(find "${REPO_DIR}/patch" -maxdepth 1 -type f -name '*.java' -print0 | sort -z)
        if [[ ${#names[@]} -eq 0 ]]; then
            die "Không có file .java nào trong ${REPO_DIR}/patch"
        fi
    else
        # Phân tách bằng dấu phẩy
        IFS=',' read -r -a parts <<< "${raw}"
        for p in "${parts[@]}"; do
            # Trim whitespace
            local trimmed
            trimmed="$(printf '%s' "${p}" | sed 's/^[[:space:]]*//;s/[[:space:]]*$//')"
            [[ -z "${trimmed}" ]] && continue
            # Bỏ .java nếu user lỡ truyền
            trimmed="${trimmed%.java}"
            names+=("${trimmed}")
        done
        if [[ ${#names[@]} -eq 0 ]]; then
            die "Argument rỗng sau khi parse: '${raw}'"
        fi
    fi

    # Auto-resolve patch/* dependency (import + reflection).
    # Một số patch gọi class patch khác qua reflection (vd `Class.forName("patch.DH23Chest")`)
    # mà không import — javac không warning, build pass nhưng runtime NoClassDefFoundError.
    # Scan 2 pattern trong từng file đã chọn:
    #   1) `import patch.X;` (trực tiếp)
    #   2) `Class.forName("patch.X")` (reflection)
    # Lặp transitive tới khi không tìm thêm được.
    if [[ "${NO_AUTO_DEPS:-0}" != "Y" ]]; then
        # bash 3.2 (macOS) không có `local -A` → dùng temp file làm set.
        _HAVE_SET="$(mktemp -t inject_have.XXXXXX)"
        local n
        for n in "${names[@]}"; do
            printf '%s\n' "${n}" >> "${_HAVE_SET}"
        done

        # Build 1 lần danh sách class đã có sẵn trong JAR gốc (dạng JAR entry).
        # File patch/*.java bị CFR decompile hỏng (vd NamekRepair có `** GOTO`,
        # PrivateZone có `catch` sau `return`) nhưng bytecode tương ứng TRONG JAR
        # vẫn hợp lệ — KHÔNG nên include .java hỏng vào build. Skip dep nếu class
        # đã có sẵn.
        _JAR_ENTRIES="$(mktemp -t inject_jar.XXXXXX)"
        if [[ -f "${SRC_JAR}" ]]; then
            (cd / && jar tf "${SRC_JAR}" 2>/dev/null) | sort > "${_JAR_ENTRIES}"
        fi

        local progress=1
        while [[ "${progress}" -eq 1 ]]; do
            progress=0
            local -a deps=()
            local src
            for n in "${names[@]}"; do
                src="${REPO_DIR}/patch/${n}.java"
                [[ -f "${src}" ]] || continue
                # Pattern 1: import patch.X;
                local imp
                while IFS= read -r imp; do
                    [[ -z "${imp}" ]] && continue
                    local cls="${imp%.java}"
                    cls="${cls##*.}"
                    # Bỏ qua nếu class đã có trong JAR gốc (file patch/*.java hỏng
                    # sẽ không bị include, bytecode trong JAR dùng là đủ).
                    if grep -qx "patch/${cls}.class" "${_JAR_ENTRIES}" 2>/dev/null; then
                        printf '%s\n' "${cls}" >> "${_HAVE_SET}"
                        continue
                    fi
                    if ! grep -qx "${cls}" "${_HAVE_SET}" 2>/dev/null \
                        && [[ -f "${REPO_DIR}/patch/${cls}.java" ]]; then
                        deps+=("${cls}")
                        printf '%s\n' "${cls}" >> "${_HAVE_SET}"
                        progress=1
                    fi
                done < <(grep -hE '^import[[:space:]]+patch\.' "${src}" 2>/dev/null \
                    | sed -E 's/^import[[:space:]]+//; s/;[[:space:]]*$//; s/.*\.//')
                # Pattern 2: Class.forName("patch.X")
                local ref
                while IFS= read -r ref; do
                    [[ -z "${ref}" ]] && continue
                    # Bỏ qua nếu class đã có trong JAR gốc.
                    if grep -qx "patch/${ref}.class" "${_JAR_ENTRIES}" 2>/dev/null; then
                        printf '%s\n' "${ref}" >> "${_HAVE_SET}"
                        continue
                    fi
                    if ! grep -qx "${ref}" "${_HAVE_SET}" 2>/dev/null \
                        && [[ -f "${REPO_DIR}/patch/${ref}.java" ]]; then
                        deps+=("${ref}")
                        printf '%s\n' "${ref}" >> "${_HAVE_SET}"
                        progress=1
                    fi
                done < <(grep -hoE 'Class\.forName\(\s*"patch\.[A-Za-z0-9_]+"\)' "${src}" 2>/dev/null \
                    | sed -E 's/.*"patch\.([A-Za-z0-9_]+)".*/\1/')
            done
            if [[ ${#deps[@]} -gt 0 ]]; then
                names+=("${deps[@]}")
            fi
        done

        # Ghi marker auto-deps để main scope in log (chỉ khi user pass cụ thể,
        # không phải auto-all vì lúc đó tất cả patch đều có sẵn).
        if [[ -n "${raw}" && ${#deps[@]} -gt 0 ]]; then
            : > "${WORK_BASE}/.auto_deps_${VERSION:-all}"
            printf '%s\n' "${deps[@]}" >> "${WORK_BASE}/.auto_deps_${VERSION:-all}"
        fi
        rm -f "${_HAVE_SET}" "${_JAR_ENTRIES}"
    fi

    printf '%s\n' "${names[@]}"
}

# mapfile không có trên bash 3.2 (macOS) — dùng while-read tương thích
TARGETS=()
while IFS= read -r line; do
    TARGETS+=("${line}")
done < <(resolve_targets "${PATCH_ARG}")

# Đọc marker auto-deps từ resolve_targets (nếu có) để in log minh bạch.
AUTO_DEPS=()
AUTO_DEPS_FILE="${WORK_BASE}/.auto_deps_${VERSION}"
if [[ -f "${AUTO_DEPS_FILE}" ]]; then
    while IFS= read -r line; do
        [[ -n "${line}" ]] && AUTO_DEPS+=("${line}")
    done < "${AUTO_DEPS_FILE}"
    rm -f "${AUTO_DEPS_FILE}"
fi

# ---------- Output JAR name (hash ổn định theo file list) ----------
# Sort để cùng bộ file → cùng tên → đảm bảo ổn định giữa các lần build
SORTED_TARGETS=$(printf '%s\n' "${TARGETS[@]}" | sort | paste -sd, -)
SUFFIX_HASH=$(hash_str "${SORTED_TARGETS}" | cut -c1-6)
OUT_JAR="${SCRIPT_DIR}/NgocRongOff-${VERSION}-${SUFFIX_HASH}.jar"

# ---------- Sanity ----------
[[ -f "${SRC_JAR}" ]] || die "Không thấy source JAR: ${SRC_JAR}"
[[ -d "${LIB_DIR}" ]] || die "Thiếu thư mục libs/: ${LIB_DIR}"
for jar in cldcapi11.jar midpapi20.jar microemu-jsr-135.jar; do
    [[ -f "${LIB_DIR}/${jar}" ]] || die "Thiếu J2ME lib: ${LIB_DIR}/${jar}"
done
command -v javac >/dev/null || die "Không tìm thấy javac trong PATH"
command -v jar   >/dev/null || die "Không tìm thấy jar trong PATH"

# Verify mỗi target tồn tại
for t in "${TARGETS[@]}"; do
    [[ -f "${REPO_DIR}/patch/${t}.java" ]] \
        || die "Không thấy file patch: ${REPO_DIR}/patch/${t}.java"
done

# ---------- Plan ----------
bclog "Version    : ${VERSION}"
bclog "Source JAR : ${SRC_JAR}"
bclog "Output JAR : ${OUT_JAR}"
bclog "Targets (${#TARGETS[@]}):"
for t in "${TARGETS[@]}"; do
    bclog "  - patch/${t}.java"
done
if [[ "${#AUTO_DEPS[@]:-0}" -gt 0 ]]; then
    bclog "Auto-added deps (${#AUTO_DEPS[@]}) — import/reflection scan:"
    for d in "${AUTO_DEPS[@]}"; do
        bclog "  + patch/${d}.java"
    done
    bclog "Tắt auto-deps: NO_AUTO_DEPS=Y ./inject.sh ..."
fi
if [[ "${DRY_RUN:-0}" == "1" ]]; then
    bclog "DRY_RUN=1 — dừng trước khi compile"
    exit 0
fi

# ---------- Clean (tuỳ chọn) ----------
if [[ "${CLEAN:-0}" == "1" ]]; then
    bclog "CLEAN=1 → xoá classes/, orig_classes/, META-INF/"
    rm -rf "${CLASSES_DIR}" "${ORIG_DIR}" "${MANIFEST_DIR}"
fi
mkdir -p "${CLASSES_DIR}" "${ORIG_DIR}" "${MANIFEST_DIR}"

# ---------- Step 1: Manifest ----------
bclog "Bước 1/6 — Chuẩn bị manifest"
MANIFEST_FILE="${MANIFEST_DIR}/MANIFEST.MF"
PATCH_LIST=$(printf '%s,' "${TARGETS[@]}" | sed 's/,$//')
{
    echo "Manifest-Version: 1.0"
    echo "Created-By: mod build/inject.sh (patches=${PATCH_LIST})"
    echo "MicroEdition-Configuration: CLDC-1.1"
    echo "MicroEdition-Profile: MIDP-2.0"
} > "${MANIFEST_FILE}"
bclog "Manifest OK (patches=${PATCH_LIST})"

# ---------- Step 2: Extract patch/ + a/ từ JAR gốc ----------
bclog "Bước 2/6 — Extract patch/ + a/ từ JAR gốc"
rm -rf "${ORIG_DIR}"
mkdir -p "${ORIG_DIR}"
(
    cd "${ORIG_DIR}"
    jar xf "${SRC_JAR}" patch/ a/ 2>&1 | head -5 || true
)
ORIG_COUNT=$(find "${ORIG_DIR}" -name '*.class' 2>/dev/null | wc -l | tr -d ' ')
bclog "Extracted: ${ORIG_COUNT} class file(s)"

# Step 2.1: Rewrite CFR case-collision renames (X_0 -> tên thật trong JAR)
SRC_FIXED="${WORK_BASE}/src_fixed"
rm -rf "${SRC_FIXED}"
python3 -I "${SCRIPT_DIR}/fix_cfr_names.py" "${REPO_DIR}" "${SRC_JAR}" "${SRC_FIXED}" "${TARGETS[@]}" \
    || die "Rewrite tên CFR thất bại"

# Step 2.5: Resolve JDK "wrong class" + "ambiguous import" do Java identifier
# case-insensitive nhưng JAR chứa CẢ X/x cùng tên. Khi cùng dir tồn tại cả 2,
# JDK17 resolve nhầm `H` thành `h`. Chỉ xóa lowercase khi uppercase tương ứng CÓ
# field/method cần thiết (đoán heuristic: luôn ưu tiên uppercase vì source patch
# thường viết `H` chứ không viết `h`).
# LƯU Ý: lowercase classes có ý nghĩa riêng trong JAR (H != h). Nếu patch thực
# sự dùng lowercase class, sẽ fail — workaround là inject class đó vào classes/ hoặc
# dùng ENV `NO_DEDUP=Y` để tắt.
if [[ "${NO_DEDUP:-0}" != "Y" ]]; then
    # Whitelist = tên class từ `import` statements trong patch/*.java.
    # Heuristic: nếu patch import class UPPERCASE (vd `a.X`) → xóa file lowercase
    # tương ứng (vd `a/x.class`) vì Java identifier case-insensitive nên JDK sẽ
    # resolve `X` về cả 2 → ambiguous. Nếu patch KHÔNG import UPPERCASE mà có
    # LOWERCASE trong whitelist → giữ (patch dùng class lowercase thực).
    WHITELIST=""
    if [[ -d "${REPO_DIR}/patch" ]]; then
        # Chỉ scan import từ file sẽ build (TARGETS), không scan toàn bộ patch/.
        # Nếu scan all, file khác import lowercase a.x → giữ x, xóa X, dẫn tới
        # patch hiện tại reference X bị ambiguous (vd GodWheelFix.X.a).
        _SCAN_FILES=()
        _t=""
        for _t in "${TARGETS[@]}"; do
            [[ -f "${SRC_FIXED}/patch/${_t}.java" ]] && _SCAN_FILES+=("${SRC_FIXED}/patch/${_t}.java")
        done
        if [[ ${#_SCAN_FILES[@]} -gt 0 ]]; then
            # `// inject-keep: a.x` = giữ class chữ thường cho hook mà không cần import
            WHITELIST=$(grep -hE '^(import[[:space:]]|// inject-keep:)' "${_SCAN_FILES[@]}" 2>/dev/null \
                | sed -E 's/^import[[:space:]]+//; s/;[[:space:]]*$//; s/.*\.//' \
                | sort -u | tr '\n' '|')
        fi
    fi

    DEDUP=0
    while IFS= read -r -d '' lc; do
        base=$(basename "${lc}")
        first="${base:0:1}"
        [[ "${first}" =~ [a-z] ]] || continue
        upper="$(printf '%s' "${first}" | tr '[:lower:]' '[:upper:]')${base:1}"
        sibling="$(dirname "${lc}")/${upper}"
        [[ -e "${sibling}" ]] || continue

        bare="${base%.*}"
        upper_bare="${upper%.class}"
        if [[ -n "${WHITELIST}" ]]; then
            # Patch import LOWERCASE class → giữ cả 2 (patch dùng class thực)
            if echo "${bare}" | grep -qE "^(${WHITELIST%|})$"; then
                continue
            fi
            # Patch import UPPERCASE mà KHÔNG import LOWERCASE → xóa lowercase (tránh JDK ambiguous)
            if echo "${upper_bare}" | grep -qE "^(${WHITELIST%|})$"; then
                rm -f "${lc}"
                DEDUP=$((DEDUP + 1))
                continue
            fi
            # Cả 2 đều không trong whitelist → giữ (không patch nào reference)
        fi
        # Mặc định: xóa lowercase (giả định patch dùng uppercase hoặc không patch nào dùng)
        rm -f "${lc}"
        DEDUP=$((DEDUP + 1))
    done < <(find "${ORIG_DIR}" -name '*.class' -print0)
    [[ ${DEDUP} -gt 0 ]] && bclog "Removed ${DEDUP} lowercase duplicate(s) (patch import uppercase, NO_DEDUP=Y để tắt)"
fi

# Step 2.6: Class cùng tên với sub-package gây clash (vd `a.a` lowercase class + package `a.a`).
# Source patch ưa dùng `a.a.H` (sub-package) — nếu có class `a.a` ở root, javac fail vì
# "package a.a clashes with class of same name". Fix: xóa class root có tên trùng sub-package dir.
# Cẩn thận: nếu patch nào thực sự dùng class `a.a` thì sẽ fail — set NO_PKG_DEDUP=Y để tắt.
if [[ "${NO_PKG_DEDUP:-0}" != "Y" ]]; then
    PKG_DEDUP=0
    while IFS= read -r -d '' f; do
        rel="${f#${ORIG_DIR}/}"
        # Tìm class X.class ở root — nếu có subdir X/ cùng tên → xóa class
        d="$(dirname "${f}")/$(basename "${f}" .class)"
        if [[ -d "${d}" ]]; then
            warn "Removing class-vs-package clash: ${rel} (subdir $(basename "${d}")/ tồn tại)"
            rm -f "${f}"
            PKG_DEDUP=$((PKG_DEDUP + 1))
        fi
    done < <(find "${ORIG_DIR}" -maxdepth 2 -name '*.class' -print0)
    [[ ${PKG_DEDUP} -gt 0 ]] && bclog "Removed ${PKG_DEDUP} class-vs-package clash (NO_PKG_DEDUP=Y để tắt)"
fi

# ---------- Step 3: Strip methods + Compile stubs ----------
bclog "Bước 3/6 — Strip methods + Compile stubs"

# Step 3a: Strip method gângi JDK ambiguous từ class thực trong orig_classes.
# Một số class (vd `a.X`) có 2 method `a(String)` cùng signature khác return type —
# bytecode do Scala/Kotlin sinh, không hợp lệ Java. javac không thể xử lý → báo
# "reference to a is ambiguous". Fix: strip method thừa khỏi class thực, giữ các
# method khác → runtime không bị mất chức năng.
#
# Format strip.conf (mỗi dòng): `<class-relpath> <method-name> <descriptor>`
#   vd: a/X.class a (Ljava/lang/String;)I    # xóa `int a(String)`
STRIP_CONF="${SCRIPT_DIR}/strip.conf"
STRIPPED=0
if [[ -f "${STRIP_CONF}" && "${NO_STRIP:-0}" != "Y" ]]; then
    STRIP_CLASS_FILE="${SCRIPT_DIR}/StripClass.class"
    # Compile StripClass nếu chưa có hoặc source đã thay đổi
    if [[ ! -f "${STRIP_CLASS_FILE}" ]] || [[ "${SCRIPT_DIR}/StripClass.java" -nt "${STRIP_CLASS_FILE}" ]]; then
        ASM_JAR=""
        for p in \
            "/opt/homebrew/share/android-commandlinetools/cmdline-tools/latest/lib/external/org/ow2/asm/asm/9.7/asm-9.7.jar" \
            "/usr/local/share/android-commandlinetools/cmdline-tools/latest/lib/external/org/ow2/asm/asm/9.7/asm-9.7.jar" \
            "$(find /opt/homebrew -name 'asm-9*.jar' 2>/dev/null | head -1)" \
            "$(find /usr/local -name 'asm-9*.jar' 2>/dev/null | head -1)"; do
            [[ -f "$p" ]] && ASM_JAR="$p" && break
        done
        if [[ -z "${ASM_JAR}" ]]; then
            warn "Không tìm thấy ASM jar — StripClass sẽ bị skip"
        else
            ASM_TREE_JAR=""
            for p in \
                "/opt/homebrew/share/android-commandlinetools/cmdline-tools/latest/lib/external/org/ow2/asm/asm-tree/9.7/asm-tree-9.7.jar" \
                "/usr/local/share/android-commandlinetools/cmdline-tools/latest/lib/external/org/ow2/asm/asm-tree/9.7/asm-tree-9.7.jar" \
                "$(find /opt/homebrew -name 'asm-tree-9*.jar' 2>/dev/null | head -1)" \
                "$(find /usr/local -name 'asm-tree-9*.jar' 2>/dev/null | head -1)"; do
                [[ -f "$p" ]] && ASM_TREE_JAR="$p" && break
            done
            javac -d "${SCRIPT_DIR}" \
                -cp "${ASM_JAR}${ASM_TREE_JAR:+:${ASM_TREE_JAR}}" \
                "${SCRIPT_DIR}/StripClass.java" \
                || die "Compile StripClass thất bại"
        fi
    fi

    if [[ -f "${STRIP_CLASS_FILE}" ]]; then
        ASM_JAR=""
        ASM_TREE_JAR=""
        for p in \
            "/opt/homebrew/share/android-commandlinetools/cmdline-tools/latest/lib/external/org/ow2/asm/asm/9.7/asm-9.7.jar" \
            "/usr/local/share/android-commandlinetools/cmdline-tools/latest/lib/external/org/ow2/asm/asm/9.7/asm-9.7.jar" \
            "$(find /opt/homebrew -name 'asm-9*.jar' 2>/dev/null | head -1)" \
            "$(find /usr/local -name 'asm-9*.jar' 2>/dev/null | head -1)"; do
            [[ -f "$p" ]] && ASM_JAR="$p" && break
        done
        for p in \
            "/opt/homebrew/share/android-commandlinetools/cmdline-tools/latest/lib/external/org/ow2/asm/asm-tree/9.7/asm-tree-9.7.jar" \
            "/usr/local/share/android-commandlinetools/cmdline-tools/latest/lib/external/org/ow2/asm/asm-tree/9.7/asm-tree-9.7.jar" \
            "$(find /opt/homebrew -name 'asm-tree-9*.jar' 2>/dev/null | head -1)" \
            "$(find /usr/local -name 'asm-tree-9*.jar' 2>/dev/null | head -1)"; do
            [[ -f "$p" ]] && ASM_TREE_JAR="$p" && break
        done

        STRIP_CP="${SCRIPT_DIR}:${ASM_JAR}"
        [[ -n "${ASM_TREE_JAR}" ]] && STRIP_CP="${STRIP_CP}:${ASM_TREE_JAR}"

        while IFS= read -r line || [[ -n "${line}" ]]; do
            # Bỏ qua comment + dòng rỗng
            [[ -z "${line}" || "${line}" =~ ^[[:space:]]*# ]] && continue
            # Parse: <class-relpath> <method-name> <descriptor>
            read -r cls_rel mname mdesc _ <<< "${line}"
            target="${ORIG_DIR}/${cls_rel}"
            if [[ ! -f "${target}" ]]; then
                warn "Strip target not found: ${cls_rel}"
                continue
            fi
            java -cp "${STRIP_CP}" StripClass \
                "${target}" "${mname}" "${mdesc}" \
                && STRIPPED=$((STRIPPED + 1))
        done < "${STRIP_CONF}"
        [[ ${STRIPPED} -gt 0 ]] && bclog "Stripped ${STRIPPED} method(s) (NO_STRIP=Y để tắt)"
    fi
fi

# Step 3b: Stub override — nếu có stub cho class thực trong orig → xóa class thực
# để stub override hoàn toàn (tránh JDK thấy cả 2 → ambiguous hoặc compile fail).
STUB_FILES=""
if [[ -d "${STUB_DIR}" ]]; then
    STUB_FILES=$(find "${STUB_DIR}" -type f -name '*.java' 2>/dev/null | sort)
fi
if [[ -n "${STUB_FILES}" && "${NO_STUB_OVERRIDE:-0}" != "Y" ]]; then
    STUB_OVERRIDES=0
    while IFS= read -r sf; do
        rel="${sf#${STUB_DIR}/}"
        rel="${rel%.java}.class"
        target="${ORIG_DIR}/${rel}"
        if [[ -f "${target}" ]]; then
            warn "Stub overrides: ${rel} (xóa class thực trong orig để dùng stub)"
            rm -f "${target}"
            STUB_OVERRIDES=$((STUB_OVERRIDES + 1))
        fi
    done <<< "${STUB_FILES}"
    [[ ${STUB_OVERRIDES} -gt 0 ]] && bclog "Stub overrides ${STUB_OVERRIDES} class trong orig_classes (NO_STUB_OVERRIDE=Y để tắt)"
fi

# Step 3c: Compile stubs
if [[ -n "${STUB_FILES}" ]]; then
    STUB_N=$(printf '%s\n' "${STUB_FILES}" | wc -l | tr -d ' ')
    bclog "Tìm thấy ${STUB_N} stub file(s)"
    javac -source "${JAVA_TARGET}" -target "${JAVA_TARGET}" \
        -bootclasspath "${LIB_DIR}/cldcapi11.jar:${LIB_DIR}/midpapi20.jar" \
        -classpath "${J2ME_CP}:${CLASSES_DIR}:${ORIG_DIR}" \
        -d "${CLASSES_DIR}" -encoding UTF-8 -nowarn -Xlint:none \
        ${STUB_FILES} \
        || die "Compile stubs thất bại"
    bclog "Stubs OK"
else
    bclog "Không có stub — bỏ qua"
fi

# ---------- Step 3d: Bytecode hook cho class gốc ----------
# Patch cần sửa class gốc (a/*.class) thì kèm build/hooks/<Patch>Hook.java (dùng ASM).
# Hook chạy trên orig_classes/ trước khi compile patch, in ra class đã sửa; các class
# đó được inject vào JAR ở bước 5. Patch không nằm trong TARGETS → không hook.
HOOK_BIN="${WORK_BASE}/hook_bin"
HOOKED=()
rm -rf "${HOOK_BIN}" && mkdir -p "${HOOK_BIN}"
for t in "${TARGETS[@]}"; do
    hook_src="${SCRIPT_DIR}/hooks/${t}Hook.java"
    [[ -f "${hook_src}" ]] || continue
    HOOK_CP=""
    for art in asm asm-tree; do
        p="$(find /opt/homebrew /usr/local -name "${art}-9*.jar" 2>/dev/null | head -1 || true)"
        [[ -n "${p}" ]] || die "Không tìm thấy ${art} jar (cần cho ${t}Hook)"
        HOOK_CP="${HOOK_CP}:${p}"
    done
    javac -nowarn -d "${HOOK_BIN}" -cp "${HOOK_CP#:}" "${hook_src}" || die "Compile ${t}Hook thất bại"
    hook_out="$(java -cp "${HOOK_BIN}${HOOK_CP}" "${t}Hook" "${ORIG_DIR}")" || die "${t}Hook thất bại"
    while IFS= read -r c; do
        [[ -n "${c}" ]] && HOOKED+=("${c}")
    done <<< "${hook_out}"
    bclog "Hook ${t}: ${hook_out//$'\n'/ }"
done

# ---------- Step 4: Compile tất cả patch trong 1 lần ----------
bclog "Bước 4/6 — Compile ${#TARGETS[@]} patch file(s)"
# Reset chỉ thư mục patch/ trong classes/ (giữ nguyên stub ở a/, a/a/, v.v.)
if [[ -d "${CLASSES_DIR}/patch" ]]; then
    find "${CLASSES_DIR}/patch" -mindepth 1 -delete 2>/dev/null || true
fi
mkdir -p "${CLASSES_DIR}"

# Chuẩn bị danh sách source tuyệt đối
SRC_ARGS=()
for t in "${TARGETS[@]}"; do
    SRC_ARGS+=("${SRC_FIXED}/patch/${t}.java")
done

CP="${ORIG_DIR}:${CLASSES_DIR}:${J2ME_CP}"

javac -source "${JAVA_TARGET}" -target "${JAVA_TARGET}" \
    -classpath "${CP}" \
    -d "${CLASSES_DIR}" -encoding UTF-8 -nowarn -Xlint:none \
    "${SRC_ARGS[@]}" \
    || die "Compile patch thất bại"

# Verify từng target class tồn tại
for t in "${TARGETS[@]}"; do
    [[ -f "${CLASSES_DIR}/patch/${t}.class" ]] \
        || die "Không thấy output class: patch/${t}.class"
done

GENERATED=$(find "${CLASSES_DIR}" -name '*.class' | wc -l | tr -d ' ')
bclog "Generated ${GENERATED} class file(s) trong classes/"

# ---------- Step 5: Inject vào JAR ----------
bclog "Bước 5/6 — Inject vào JAR"
cp -f "${SRC_JAR}" "${OUT_JAR}"

# Inject tất cả patch/*.class + stub class trong cùng 1 jar uf call
# (nhanh hơn gọi nhiều lần). Stub class (vd a/ab_0.class) là class mới
# không có trong JAR gốc — nếu không inject, runtime NoClassDefFoundError
# ngay khi load class patch.
INJECT_ARGS=()
for t in "${TARGETS[@]}"; do
    INJECT_ARGS+=("patch/${t}.class")
done
while IFS= read -r sc; do
    INJECT_ARGS+=("${sc#${CLASSES_DIR}/}")
done < <(find "${CLASSES_DIR}" -type f -name '*.class' \
    -not -path "${CLASSES_DIR}/patch/*" | sort)
(
    cd "${CLASSES_DIR}"
    jar uf "${OUT_JAR}" "${INJECT_ARGS[@]}"
) || die "jar uf thất bại"
if [[ ${#HOOKED[@]} -gt 0 ]]; then
    ( cd "${ORIG_DIR}" && jar uf "${OUT_JAR}" "${HOOKED[@]}" ) || die "jar uf (hook) thất bại"
fi

# ---------- Step 5b: Dex-compat (J2ME Loader "Dexing error") ----------
# Một số class trong JAR gốc làm D8 crash / dx báo stack overflow. FrameClass
# nâng các class trong dexfix.list lên v50 + tính lại StackMapTable/max stack.
# Sau đó nếu có d8, chạy thử dex cả JAR; class nào còn lỗi được tự sửa thêm.
# Tắt: NO_DEXFIX=Y. Bỏ bước d8 check: NO_DEX_CHECK=Y.
if [[ "${NO_DEXFIX:-0}" != "Y" ]]; then
    bclog "Bước 5b — Dex-compat fix (J2ME Loader)"
    _find_jar() { # $1 = artifact (asm | asm-tree)
        local p
        for p in \
            "/opt/homebrew/share/android-commandlinetools/cmdline-tools/latest/lib/external/org/ow2/asm/$1/9.7/$1-9.7.jar" \
            "/usr/local/share/android-commandlinetools/cmdline-tools/latest/lib/external/org/ow2/asm/$1/9.7/$1-9.7.jar" \
            "$(find /opt/homebrew /usr/local -name "$1-9*.jar" 2>/dev/null | head -1)"; do
            [[ -n "$p" && -f "$p" ]] && { echo "$p"; return; }
        done
    }
    DF_ASM="$(_find_jar asm)"
    [[ -n "${DF_ASM}" ]] || die "Không tìm thấy ASM jar (cần cho dex-compat fix; NO_DEXFIX=Y để bỏ qua)"
    DF_CP="${SCRIPT_DIR}:${DF_ASM}"
    if [[ ! -f "${SCRIPT_DIR}/FrameClass.class" || "${SCRIPT_DIR}/FrameClass.java" -nt "${SCRIPT_DIR}/FrameClass.class" ]]; then
        javac -nowarn -d "${SCRIPT_DIR}" -cp "${DF_ASM}" "${SCRIPT_DIR}/FrameClass.java" || die "Compile FrameClass thất bại"
    fi
    DEXFIX_DIR="${WORK_BASE}/dexfix"
    # $@ = class relpaths; bỏ qua class vừa compile từ patch (đã có frame)
    _dexfix() {
        local c t skip todo=()
        for c in "$@"; do
            skip=0
            for t in "${TARGETS[@]}"; do [[ "$c" == "patch/${t}.class" ]] && skip=1; done
            [[ $skip -eq 0 ]] && todo+=("$c")
        done
        [[ ${#todo[@]} -gt 0 ]] || return 0
        rm -rf "${DEXFIX_DIR}" && mkdir -p "${DEXFIX_DIR}"
        ( cd "${DEXFIX_DIR}" && jar xf "${OUT_JAR}" "${todo[@]}" ) || die "Extract dexfix class thất bại"
        for c in "${todo[@]}"; do
            [[ -f "${DEXFIX_DIR}/${c}" ]] || die "dexfix: không thấy ${c} trong JAR"
        done
        ( cd "${DEXFIX_DIR}" && java -cp "${DF_CP}" FrameClass "${SRC_JAR}" "${todo[@]}" >/dev/null ) \
            || die "FrameClass thất bại"
        ( cd "${DEXFIX_DIR}" && jar uf "${OUT_JAR}" "${todo[@]}" ) || die "jar uf (dexfix) thất bại"
        bclog "Dex-compat: sửa ${#todo[@]} class: ${todo[*]}"
    }
    DF_LIST=()
    if [[ -f "${SCRIPT_DIR}/dexfix.list" ]]; then
        while IFS= read -r line || [[ -n "$line" ]]; do
            line="${line%%#*}"; line="$(echo "$line" | tr -d '[:space:]')"
            [[ -n "$line" ]] && DF_LIST+=("$line")
        done < "${SCRIPT_DIR}/dexfix.list"
    fi
    [[ ${#DF_LIST[@]} -gt 0 ]] && _dexfix "${DF_LIST[@]}"

    # Mỗi phiên bản D8 crash ở class khác nhau, không rõ J2ME Loader nhúng bản nào
    # → check với mọi d8 tìm thấy (cmdline-tools mới + build-tools cũ).
    D8_BINS=()
    for p in "$(command -v d8 2>/dev/null || true)" \
             /opt/homebrew/share/android-commandlinetools/cmdline-tools/latest/bin/d8 \
             /usr/local/share/android-commandlinetools/cmdline-tools/latest/bin/d8 \
             /opt/homebrew/share/android-commandlinetools/build-tools/*/d8 \
             "${HOME}"/Library/Android/sdk/build-tools/*/d8; do
        [[ -n "$p" && -x "$p" ]] || continue
        printf '%s\n' ${D8_BINS[@]+"${D8_BINS[@]}"} | grep -qx "$p" || D8_BINS+=("$p")
    done
    if [[ "${NO_DEX_CHECK:-0}" == "Y" ]]; then
        bclog "NO_DEX_CHECK=Y → bỏ qua d8 check"
    elif [[ ${#D8_BINS[@]} -eq 0 ]]; then
        warn "Không thấy d8 → không kiểm tra được JAR có dex được không"
    else
      for D8_BIN in "${D8_BINS[@]}"; do
        bclog "d8 check: ${D8_BIN}"
        DEX_OUT="${WORK_BASE}/dex_check"
        DEX_LOG="${WORK_BASE}/dex_check.log"
        NEW_FIX=()
        for _i in $(seq 1 30); do
            rm -rf "${DEX_OUT}" && mkdir -p "${DEX_OUT}"
            if "${D8_BIN}" --min-api 21 --output "${DEX_OUT}" \
                    --lib "${LIB_DIR}/cldcapi11.jar" --lib "${LIB_DIR}/midpapi20.jar" \
                    "${OUT_JAR}" >"${DEX_LOG}" 2>&1; then
                bclog "d8 check OK — JAR dex được"
                break
            fi
            bad="$(grep -m1 -oE '^Error in [^:]+:[^ ]+\.class' "${DEX_LOG}" | sed -E 's/^Error in [^:]+://')"
            if [[ -z "${bad}" ]] || printf '%s\n' ${NEW_FIX[@]+"${NEW_FIX[@]}"} | grep -qx "${bad}"; then
                grep -v '^[[:space:]]*at ' "${DEX_LOG}" | grep -iE 'error|exception' | head -5 >&2
                die "d8 check thất bại (log: ${DEX_LOG})"
            fi
            warn "d8 lỗi ở ${bad} → tự sửa (nên thêm vào dexfix.list)"
            NEW_FIX+=("${bad}")
            _dexfix "${bad}"
        done
        [[ ${#NEW_FIX[@]} -gt 0 ]] && warn "Thêm vào build/dexfix.list: ${NEW_FIX[*]}"
      done
    fi
fi

# ---------- Step 6: Verify ----------
# ---------- Step 5c: Nén PNG lossy (pngquant + oxipng) ----------
# Mặc định bật. COMPRESS=none để tắt; PNG_QUALITY=80-98 chỉnh chất lượng pngquant.
# Thư mục/ảnh không muốn nén lossy: thêm prefix vào build/png_exclude.list.
# Kết quả cache theo hash nội dung ở build/.png_cache → lần build sau nhanh.
if [[ "${COMPRESS:-lossy}" == "lossy" ]]; then
    bclog "Bước 5c — Nén PNG lossy (quality ${PNG_QUALITY:-80-98})"
    PNG_EXCL=()
    if [[ -f "${SCRIPT_DIR}/png_exclude.list" ]]; then
        while IFS= read -r line || [[ -n "$line" ]]; do
            line="${line%%#*}"; line="$(echo "$line" | tr -d '[:space:]')"
            [[ -n "$line" ]] && PNG_EXCL+=(--exclude "$line")
        done < "${SCRIPT_DIR}/png_exclude.list"
    fi
    python3 -I "${SCRIPT_DIR}/compress_png.py" "${OUT_JAR}" "${SCRIPT_DIR}/.png_cache" \
        --quality "${PNG_QUALITY:-80-98}" ${PNG_EXCL[@]+"${PNG_EXCL[@]}"} \
        || die "Nén PNG thất bại"
else
    bclog "COMPRESS=${COMPRESS} → bỏ qua nén PNG"
fi

bclog "Bước 6/6 — Verify"
bclog "Output path : ${OUT_JAR}"
bclog "Output size : $(du -h "${OUT_JAR}" | cut -f1)"
if [[ -n "${HASH_TOOL}" ]]; then
    OUT_HASH=$(${HASH_TOOL} "${OUT_JAR}" | awk '{print $1}')
    bclog "SHA-256     : ${OUT_HASH}"
fi

# Hash check từng class đã inject
TMP_DIR="$(mktemp -d)"
trap 'rm -rf "${TMP_DIR}"' EXIT

UNCHANGED=0
CHANGED=0
NEW_ONLY=0
for t in "${TARGETS[@]}"; do
    rel="patch/${t}.class"

    # Class mới trong output
    (
        cd "${TMP_DIR}"
        rm -f "${rel}"
        jar xf "${OUT_JAR}" "${rel}" 2>/dev/null
    )
    if [[ ! -f "${TMP_DIR}/${rel}" ]]; then
        warn "[${t}] không có trong output JAR"
        continue
    fi
    new_h=$([[ -n "${HASH_TOOL}" ]] && ${HASH_TOOL} "${TMP_DIR}/${rel}" | awk '{print $1}' || echo "")

    # Class gốc (nếu có) — chỉ extract khi class thực sự tồn tại trong JAR gốc,
# không dựa vào `mv` (vì nếu jar xf fail, mv sẽ move file từ output → sai hash).
    ORIG_PRESENT=0
    if [[ -n "${HASH_TOOL}" ]] && unzip -l "${SRC_JAR}" "${rel}" >/dev/null 2>&1; then
        (
            cd "${TMP_DIR}"
            rm -f "${rel}.orig"
            unzip -o "${SRC_JAR}" "${rel}" >/dev/null 2>&1 && mv "${rel}" "${rel}.orig"
        )
        [[ -f "${TMP_DIR}/${rel}.orig" ]] && ORIG_PRESENT=1
    fi
    if [[ "${ORIG_PRESENT}" -eq 1 ]]; then
        old_h=$(${HASH_TOOL} "${TMP_DIR}/${rel}.orig" | awk '{print $1}')
        if [[ "${old_h}" == "${new_h}" ]]; then
            warn "[${t}] hash trùng JAR gốc — source chưa đổi?"
            UNCHANGED=$((UNCHANGED + 1))
        else
            bclog "[${t}] OK (gốc=${old_h} → mới=${new_h})"
            CHANGED=$((CHANGED + 1))
        fi
    else
        bclog "[${t}] NEW (chưa có trong JAR gốc) → ${new_h}"
        NEW_ONLY=$((NEW_ONLY + 1))
    fi
done

bclog "Tổng kết: changed=${CHANGED}, unchanged=${UNCHANGED}, new=${NEW_ONLY}"

# ---------- Summary ----------
echo
bclog "✅ Build xong ${VERSION}"
bclog "→ Copy sang thiết bị: ${OUT_JAR}"
bclog "→ Cài qua JBlend / KEmulator / JBed / PhoneMe để test"