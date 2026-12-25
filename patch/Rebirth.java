package patch;

import a.a.H;
import a.am;
import a.bv_0;

/**
 * Chuyển sinh: đạt mức giới hạn sức mạnh cuối cùng (200 tỷ) thì làm lại từ đầu để nhận chỉ số vĩnh viễn.
 * Chọn ở Quốc Vương (NPC 42, map 43).
 *
 *   - Được: mỗi lần chuyển sinh +10% HP, KI, sức đánh (tính trên tổng chỉ số đã gồm đồ), cộng dồn.
 *   - Mất: sức mạnh, tiềm năng, chỉ số gốc và các bậc giới hạn sức mạnh của bản thân về như lúc mới tạo.
 *   - Giữ: đồ, vàng, ngọc, kỹ năng, nhiệm vụ, đệ tử.
 *
 * Số lần chuyển sinh nằm ở khoá riêng, không đổi định dạng file save gốc; mã save có thêm 1 khối phụ ở
 * cuối (bản build trước bỏ qua khối lạ, mã save cũ thiếu khối này vẫn nhập được và tính là 0 lần).
 *
 * Được gọi từ class gốc qua bytecode hook, xem build/hooks/RebirthHook.java
 * (PowerLimit.rbReset() và x.rbRefresh() cũng do hook đó thêm vào).
 */
public final class Rebirth {
    private static final int KING = 42;
    private static final int REBIRTH_BUTTON = 1;

    private static final long REQUIRED = 199999999999L;
    /** Thiếu chừng này vẫn tính là đạt, như lúc mở giới hạn sức mạnh. */
    private static final long NEAR = 200000L;
    private static final int BONUS_PERCENT = 10;

    private static final String KEY = "rebirth_v1";
    private static final int VERSION = 1;

    private static final int MENU_NONE = 0;
    private static final int MENU_CONFIRM = 1;
    /** Chưa đủ điều kiện: chỉ có nút Đóng, cũng là nút 0 như "Nâng giới hạn" nên phải nhớ để nuốt lần bấm đó. */
    private static final int MENU_CLOSE = 2;
    private static int menu;

    private static String owner;
    private static int count;

    private Rebirth() {
    }

    // ---------- Chỉ số ----------

    /** Cộng % vào HP / KI / sức đánh vừa tính xong của nhân vật h. */
    public static long boost(long value, H h) {
        if (h == null || h.r == null || h.r.length() == 0) return value;
        load(h);
        return count == 0 ? value : value + value * count * BONUS_PERCENT / 100L;
    }

    // ---------- Menu Quốc Vương ----------

    /** Menu gốc: {"Nâng giới hạn sức mạnh", "Từ chối"} → chèn nút Chuyển sinh vào giữa. */
    public static String[] kingMenu(String[] labels, int npc, int map) {
        if (npc != KING || map != 43 || labels.length != 2) return labels;
        // Vừa mở lại menu: bỏ các bước đang dở của lần trước
        menu = MENU_NONE;
        KaioLimitMenu.reset();
        return new String[]{labels[0], "Chuyển sinh", labels[1]};
    }

    /** Chọn 1 nút của Quốc Vương. true = đã xử lý. step = bước của menu nâng giới hạn, 0 = menu chính. */
    public static boolean onKingSelect(int button, int step) {
        int from = menu;
        menu = MENU_NONE;
        if (from != MENU_NONE) {
            if (from == MENU_CONFIRM && button == 0) rebirth();
            return true;
        }
        if (step != 0 || button != REBIRTH_BUTTON) return false;
        openMenu();
        return true;
    }

    private static void openMenu() {
        H h = (H) KKRBridge.player();
        bv_0 king = am.a((short) KING);
        if (h == null || king == null) return;
        load(h);
        String missing = missing(h);
        menu = missing == null ? MENU_CONFIRM : MENU_CLOSE;
        am.a(missing == null ? new String[]{"Chuyển sinh\nngay", "Từ chối"} : new String[]{"Đóng"}, king);
        KKRBridge.npcMenuText("Con đã chuyển sinh " + count + " lần (+" + count * BONUS_PERCENT + "% HP, KI, sức đánh). "
                + "Lần tới: +" + (count + 1) * BONUS_PERCENT + "%.\n"
                + (missing != null ? missing
                : "Sức mạnh, tiềm năng, chỉ số gốc và giới hạn sức mạnh sẽ về như lúc mới tạo. Giữ nguyên đồ, vàng, "
                + "kỹ năng, nhiệm vụ, đệ tử. Đồ tháo ra thì phải đủ sức mạnh mới mặc lại được."), king);
    }

    /** Điều kiện còn thiếu, null = đủ. */
    private static String missing(H h) {
        if (PowerLimit.selfCap() < REQUIRED) return "Con phải mở giới hạn sức mạnh tới bậc cuối cùng (200 tỷ) trước đã.";
        if (h.bT < REQUIRED - NEAR) return "Con phải đạt 200 tỷ sức mạnh. Hiện giờ con mới có " + h.bT / 1000000000L + " tỷ.";
        return null;
    }

    // ---------- Chuyển sinh ----------

    private static void rebirth() {
        H h = (H) KKRBridge.player();
        if (h == null) return;
        load(h);
        String missing = missing(h);
        if (missing != null) {
            DH23Access.message(missing);
            return;
        }
        // Ghi phần thưởng trước: lỡ thoát game giữa chừng thì không bị mất trắng
        count++;
        store();
        // Như H.p(hành tinh) lúc tạo nhân vật
        h.bT = 2000L;
        h.bU = 2000L;
        h.xx = h.aX == 0 ? 200 : 100;
        h.xy = h.aX == 1 ? 200 : 100;
        h.xz = h.aX == 2 ? 15 : 10;
        h.xA = 0;
        h.xB = 0;
        // Đưa ra nhân vật đang chơi trước: hàm lưu chép chỉ số từ đó ngược về h
        a.a.x.rbRefresh(h);
        PowerLimit.rbReset(h);
        a.a.x.rbRefresh(h);
        KKRBridge.cdrdFullRestore();
        KKRBridge.savePlayer();
        DH23Access.message("Chuyển sinh lần " + count + " thành công: +" + count * BONUS_PERCENT + "% HP, KI, sức đánh vĩnh viễn");
    }

    // ---------- Đọc / ghi ----------

    /** Khoá được chép vào mã save: thêm vào cuối để không lệch thứ tự các khoá gốc. */
    public static String[] saveKeys(String[] keys) {
        String[] result = new String[keys.length + 1];
        System.arraycopy(keys, 0, result, 0, keys.length);
        result[keys.length] = KEY;
        return result;
    }

    /** Dữ liệu vừa bị xoá (tạo nhân vật mới) hoặc vừa nhập từ mã save: đọc lại. */
    public static void forget() {
        owner = null;
        menu = MENU_NONE;
    }

    private static void load(H h) {
        // Như PlayerScope.key(), nhưng dùng được cả khi h chưa phải nhân vật đang chơi (lúc nạp save)
        String key = KEY + "_" + Integer.toHexString(h.r.hashCode()) + "_" + h.aX;
        if (key.equals(owner)) return;
        owner = key;
        count = 0;
        byte[] data = Store.read(key);
        if (data != null && data.length >= 3 && data[0] == VERSION) count = (data[1] & 0xFF) << 8 | data[2] & 0xFF;
    }

    private static void store() {
        Store.write(owner, new byte[]{VERSION, (byte) (count >> 8), (byte) count});
    }
}
