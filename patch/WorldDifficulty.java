package patch;

import a.O;
import a.aE;
import a.aa_0;
import a.ba;
import a.bl_0;
import java.util.Hashtable;

/**
 * Độ khó thế giới x1 / x3 / x10, lưu theo từng nhân vật. Chọn trong menu khi bấm 1 dòng của bảng
 * "Thông báo boss thế giới" (patch/BossTeleport.java).
 *
 *   - HP boss x N: sát thương lên boss chia cho N, còn thanh HP và HP lưu trong save giữ số gốc. Nhờ vậy
 *     đổi độ khó giữa trận, rời map hay thoát game đều không làm sai HP boss.
 *   - Sát thương boss x N. Boss đánh theo % HP tối đa (10-15% mỗi đòn) chỉ x2 / x3, nếu không thì
 *     x10 luôn chết sau 1 đòn dù nhân vật mạnh cỡ nào.
 *   - Rơi đồ: quay bảng rơi đồ của boss N lần. Đánh dở ở độ khó thấp rồi mới tăng thì tính theo mức thấp.
 *
 * Áp dụng cho boss thế giới, boss nhiệm vụ và Broly. Không áp dụng cho tháp, võ đài, phó bản, luyện tập
 * và các boss mất máu cố định mỗi đòn (3 Thỏ đại ca, Khỉ Đột, Sói Hẹc Quyn, boss mini).
 *
 * Được gọi từ class gốc qua bytecode hook, xem build/hooks/WorldDifficultyHook.java
 * (các hàm DH23Access.wdXxx() cũng do hook đó thêm vào).
 */
public final class WorldDifficulty implements aE {
    private static final int[] LEVELS = {1, 3, 10};
    /** Hệ số sát thương của boss đánh theo % HP, ứng với LEVELS. */
    private static final int[] PERCENT_DAMAGE = {1, 2, 3};
    private static final int OPEN = 100;

    private static final String KEY = "worlddiff_v1";

    private static String owner;
    private static int level;

    /** Phần dư khi chia sát thương, để đòn nhỏ không bị mất. */
    private static int carryBoss;
    private static long carry;

    /** Mã boss → độ khó thấp nhất đã dùng khi đánh con đang sống. */
    private static final Hashtable lowest = new Hashtable();
    private static int lastBoss;

    private final aa_0 panel;

    private WorldDifficulty(aa_0 panel) {
        this.panel = panel;
    }

    // ---------- Menu ----------

    /** Thêm nút độ khó vào menu của bảng boss. */
    public static void addButton(O menu, aa_0 panel) {
        menu.addElement(new bl_0("Độ khó\nboss: x" + factor(), new WorldDifficulty(panel), OPEN, null));
    }

    public void a(int action, Object unused) {
        if (action == OPEN) {
            O menu = new O("world difficulty");
            for (int i = 0; i < LEVELS.length; i++)
                menu.addElement(new bl_0("Độ khó\nx" + LEVELS[i] + (i == level ? "\n(đang chọn)" : ""), this, i, null));
            aa_0.btMenu(panel, menu);
        } else if (action >= 0 && action < LEVELS.length) {
            load();
            level = action;
            Store.write(owner, new byte[]{(byte) level});
            int n = LEVELS[level];
            DH23Access.message(n == 1 ? "Độ khó thế giới x1: boss như bình thường"
                    : "Độ khó thế giới x" + n + ": boss trâu gấp " + n + ", đánh đau hơn, rơi đồ gấp " + n);
        }
    }

    // ---------- Gọi từ class gốc ----------

    /** Sát thương mà boss sắp nhận. */
    public static long scaleIncoming(long damage, Object boss) {
        if (boss == null) return damage;
        int id = DH23Access.wdId(boss);
        if (!eligible(id)) return damage;
        int n = factor();
        // Boss còn đầy HP = con mới (hoặc chưa ai đánh)
        Integer key = new Integer(id);
        Integer seen = (Integer) lowest.get(key);
        if (seen == null || DH23Access.wdHp(boss) >= DH23Access.wdMaxHp(boss) || n < seen.intValue())
            lowest.put(key, new Integer(n));
        lastBoss = id;
        if (n == 1 || damage <= 0L) return damage;
        if (carryBoss != id) {
            carryBoss = id;
            carry = 0L;
        }
        long left = damage % n + carry;
        carry = left % n;
        return damage / n + left / n;
    }

    /** Sát thương boss `id` sắp gây ra. */
    public static long scaleOutgoing(long damage, int id) {
        if (!eligible(id)) return damage;
        return times(damage, byPercent(id) ? PERCENT_DAMAGE[current()] : factor());
    }

    /** Đòn đánh trực tiếp của Gohan Beast, Goku MUI, Vegeta Ego, Broly: không đi qua bảng boss gốc. */
    public static long scaleDirect(long damage, Object target) {
        // Mỗi boss này ở riêng 1 map (211-215), ở đó không ai khác dùng hàm gây sát thương này
        if (ba.pU < 211 || ba.pU > 215 || target == null || target != DH23Access.wdPlayer()) return damage;
        return times(damage, factor());
    }

    /** Số lần quay bảng rơi đồ của boss vừa chết. */
    public static int rolls(Object boss) {
        return boss == null ? 1 : rolls(DH23Access.wdId(boss));
    }

    /** Như trên, cho bảng rơi đồ không nhận boss làm tham số: boss vừa chết là boss vừa bị đánh. */
    public static int rolls() {
        return rolls(lastBoss);
    }

    private static int rolls(int id) {
        if (!eligible(id)) return 1;
        Integer seen = (Integer) lowest.get(new Integer(id));
        return seen == null ? factor() : Math.min(factor(), seen.intValue());
    }

    // ---------- Quy tắc ----------

    private static boolean eligible(int id) {
        return byPercent(id)
                || id >= -30113 && id <= -30111 || id == -30118 || id == -30119       // Tương lai, Beast, MUI
                || id >= -30215 && id <= -30210 || id >= -30225 && id <= -30220       // Namek, Broly, Bojack
                || id == -30402                                                      // Vegeta Ultra Ego
                || id == -1822 || id == -82282                                       // Broly, Super Broly
                || id >= -37 && id <= -20 || id >= -108 && id <= -100                // Boss nhiệm vụ
                || id >= -238 && id <= -233;
    }

    /** Danh sách của WorldBossBalance: mỗi đòn mất 10-15% HP tối đa. */
    private static boolean byPercent(int id) {
        return id >= -30003 && id <= -30001 || id >= -30012 && id <= -30010
                || id >= -30103 && id <= -30101 || id == -30201 || id == -30202;
    }

    private static long times(long damage, int n) {
        if (n == 1 || damage <= 0L) return damage;
        return damage > Long.MAX_VALUE / n ? Long.MAX_VALUE : damage * n;
    }

    private static int factor() {
        return LEVELS[current()];
    }

    private static int current() {
        load();
        return level;
    }

    private static void load() {
        String key = PlayerScope.key(KEY);
        if (key.equals(owner)) return;
        owner = key;
        level = 0;
        lowest.clear();
        byte[] data = Store.read(key);
        if (data != null && data.length > 0 && data[0] > 0 && data[0] < LEVELS.length) level = data[0];
    }
}
