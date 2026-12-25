package patch;

import a.a.H;
import a.a.w_0;
import a.O;
import a.aE;
import a.am;
import a.bK;
import a.bW;
import a.bl_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

/**
 * Bộ đồ nhanh: lưu 3 bộ đồ đang mặc rồi đổi qua lại bằng menu. Lưu theo từng nhân vật.
 *
 * Mỗi bộ chỉ ghi lại id + chỉ số của từng món, không giữ món đồ. Lúc mặc thì tìm món giống nhất
 * trong hành trang (cùng id, chỉ số khớp nhiều nhất), nên món đã nâng cấp thêm vẫn nhận ra.
 * Đồ được mặc qua hàm gốc nên vẫn kiểm tra hành tinh, sức mạnh, cải trang hợp thể.
 * Nút bấm nằm ở patch/ScreenCustomButtons.java.
 */
public final class OutfitSets implements aE {
    private static final OutfitSets INSTANCE = new OutfitSets();
    private static final String KEY = "outfit_v1";
    private static final int VERSION = 1;
    private static final int COUNT = 3;

    private static final int WEAR = 10;
    private static final int SAVE_MENU = 20;
    private static final int SAVE = 30;

    /** sets[bộ][ô] = {id, chỉ số, giá trị, chỉ số, giá trị...}; ô null = để trống; bộ null = chưa lưu. */
    private static int[][][] sets = new int[COUNT][][];
    private static String owner;

    private OutfitSets() {
    }

    // ---------- Menu ----------

    public static void openMenu() {
        load();
        O menu = new O("outfit");
        for (int i = 0; i < COUNT; i++)
            if (sets[i] != null) menu.addElement(new bl_0("Mặc\nBộ " + (i + 1) + "\n(" + size(sets[i]) + " món)", INSTANCE, WEAR + i, null));
        menu.addElement(new bl_0("Lưu bộ\nđang mặc", INSTANCE, SAVE_MENU, null));
        am.scMenu(menu);
    }

    private static void openSaveMenu() {
        O menu = new O("outfit save");
        for (int i = 0; i < COUNT; i++)
            menu.addElement(new bl_0((sets[i] == null ? "Lưu vào\nBộ " : "Ghi đè\nBộ ") + (i + 1), INSTANCE, SAVE + i, null));
        am.scMenu(menu);
    }

    public void a(int action, Object unused) {
        load();
        H player = am.scBag();
        if (player == null || player.d == null || player.e == null) return;
        if (action == SAVE_MENU) openSaveMenu();
        else if (action >= SAVE && action < SAVE + COUNT) save(player, action - SAVE);
        else if (action >= WEAR && action < WEAR + COUNT) wear(player, action - WEAR);
    }

    // ---------- Lưu / mặc ----------

    private static void save(H player, int index) {
        int[][] set = new int[player.d.length][];
        for (int i = 0; i < set.length; i++) if (exists(player.d[i])) set[i] = describe(player.d[i]);
        int n = size(set);
        if (n == 0) {
            am.scToast("Bạn chưa mặc món nào để lưu");
            return;
        }
        sets[index] = set;
        store();
        am.scToast("Đã lưu Bộ " + (index + 1) + " (" + n + " món)");
    }

    private static void wear(H player, int index) {
        int[][] set = sets[index];
        if (set == null || !ScreenCustomButtons.alive()) return;
        int changed = 0;
        String missing = "";
        boolean full = false;
        for (int slot = 0; slot < set.length && slot < player.d.length; slot++) {
            if (set[slot] == null) continue;
            int found = find(player, slot, set[slot]);
            if (found >= 0) {
                // Hàm gốc tự báo lý do nếu không mặc được
                if (am.scEquip(player, found)) changed++;
            } else if (!same(player.d[slot], set[slot])) {
                missing += (missing.length() == 0 ? "" : ", ") + name(set[slot][0]);
            }
        }
        // Ô để trống lúc lưu thì tháo ra, làm sau cùng vì cần ô trống trong hành trang
        for (int slot = 0; slot < set.length && slot < player.d.length; slot++) {
            if (set[slot] != null || !exists(player.d[slot])) continue;
            int free = freeCell(player);
            if (free < 0) {
                full = true;
                break;
            }
            player.e[free] = player.d[slot];
            player.d[slot] = w_0.a();
            changed++;
        }
        if (changed > 0) am.scRefresh(player);
        String title = "Bộ " + (index + 1);
        if (missing.length() > 0) am.scToast(title + ": không có trong hành trang: " + missing);
        else if (full) am.scToast(title + ": hành trang đầy, chưa tháo hết đồ thừa");
        else am.scToast(changed > 0 ? "Đã mặc " + title : "Bạn đang mặc " + title + " rồi");
    }

    /** Vị trí trong hành trang của món khớp hơn món đang mặc, -1 = giữ nguyên / không có. */
    private static int find(H player, int slot, int[] want) {
        int best = same(player.d[slot], want) ? score(player.d[slot], want) : Integer.MIN_VALUE;
        int found = -1;
        for (int i = 0; i < player.e.length; i++) {
            if (!same(player.e[i], want)) continue;
            int score = score(player.e[i], want);
            if (score > best) {
                best = score;
                found = i;
            }
        }
        return found;
    }

    private static boolean same(w_0 item, int[] want) {
        return exists(item) && item.cG == want[0];
    }

    private static int score(w_0 item, int[] want) {
        int score = 0;
        for (int i = 0; i < item.xk; i++) {
            int point = -1;
            for (int j = 1; j < want.length; j += 2) {
                if (want[j] != item.cE[i]) continue;
                if (want[j + 1] == item.cF[i]) {
                    point = 3;
                    break;
                }
                point = 1;
            }
            score += point;
        }
        return score;
    }

    private static int[] describe(w_0 item) {
        int[] result = new int[1 + item.xk * 2];
        result[0] = item.cG;
        for (int i = 0; i < item.xk; i++) {
            result[1 + i * 2] = item.cE[i];
            result[2 + i * 2] = item.cF[i];
        }
        return result;
    }

    private static int freeCell(H player) {
        for (int i = 0; i < player.e.length; i++) if (!exists(player.e[i])) return i;
        return -1;
    }

    private static boolean exists(w_0 item) {
        return item != null && !item.av();
    }

    private static int size(int[][] set) {
        int n = 0;
        for (int i = 0; i < set.length; i++) if (set[i] != null) n++;
        return n;
    }

    private static String name(int id) {
        bK type = bW.a((short) id);
        return type == null ? "vật phẩm " + id : type.hE;
    }

    // ---------- Đọc / ghi ----------

    private static void load() {
        String key = PlayerScope.key(KEY);
        if (key.equals(owner)) return;
        owner = key;
        sets = new int[COUNT][][];
        byte[] data = Store.read(key);
        if (data == null) return;
        int[][][] loaded = new int[COUNT][][];
        try {
            DataInputStream in = new DataInputStream(new ByteArrayInputStream(data));
            if (in.readByte() != VERSION) return;
            for (int i = 0; i < COUNT; i++) {
                int slots = in.readUnsignedByte();
                if (slots == 0) continue;
                loaded[i] = new int[slots][];
                for (int slot = 0; slot < slots; slot++) {
                    int length = in.readUnsignedByte();
                    if (length == 0) continue;
                    loaded[i][slot] = new int[length];
                    for (int j = 0; j < length; j++) loaded[i][slot][j] = in.readInt();
                }
            }
            sets = loaded;
        } catch (Exception e) {
            System.out.println(">> OUTFIT: load failed " + e);
        }
    }

    private static void store() {
        try {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            DataOutputStream out = new DataOutputStream(bytes);
            out.writeByte(VERSION);
            for (int i = 0; i < COUNT; i++) {
                int[][] set = sets[i];
                out.writeByte(set == null ? 0 : set.length);
                for (int slot = 0; set != null && slot < set.length; slot++) {
                    int[] item = set[slot];
                    out.writeByte(item == null ? 0 : item.length);
                    for (int j = 0; item != null && j < item.length; j++) out.writeInt(item[j]);
                }
            }
            Store.write(owner, bytes.toByteArray());
        } catch (Exception e) {
            System.out.println(">> OUTFIT: save failed " + e);
        }
    }
}
