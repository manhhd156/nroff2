package patch;

// Class gốc mà build/hooks/ItemLevelUnlockHook.java sửa:
// inject-keep: a.g
// inject-keep: a.j
// inject-keep: a.l
// inject-keep: a.m

/**
 * Bỏ giới hạn cấp nâng của trang bị (gốc: +8 ở cửa sổ nâng cấp, +7 với điều ước nâng găng,
 * +10 khi chuyển hóa trang bị).
 *
 * Bảng đá / vàng gốc chỉ có 8 mức (+0 -> +1 ... +7 -> +8); từ +8 trở lên dùng mức cuối:
 * 70 đá, 2 tỷ vàng. Tỉ lệ gốc từ +7 đã chạm sàn 16% nên giữ nguyên, và gốc chỉ rớt cấp khi
 * thất bại ở +2, +4, +6 nên từ +8 trở lên thất bại không mất cấp.
 *
 * Mỗi cấp vẫn cộng 10% chỉ số chính như gốc, dừng ở Integer.MAX_VALUE.
 *
 * Được gọi từ class gốc qua bytecode hook, xem build/hooks/ItemLevelUnlockHook.java.
 */
public final class ItemLevelUnlock {
    /** Mức cuối trong bảng đá (cB) và bảng vàng (cC) của a.a.j. */
    private static final int LAST_COST = 7;

    private ItemLevelUnlock() {
    }

    /** Chỉ số tra bảng đá / vàng trong j.A(cấp), j.B(cấp). */
    public static int costIndex(int level) {
        return Math.min(level, LAST_COST);
    }

    /** Thay UPGRADE_COST[index] trong EquipmentConvert: quá bảng (+10) thì tính phí như +10. */
    public static long convertCost(long[] table, int index) {
        return table[Math.min(index, table.length - 1)];
    }

    /** Thay `x * 10 / 100` của điều ước nâng găng: bản gốc tràn int khi x > 214 triệu. */
    public static int gloveBonus(int value) {
        return (int) Math.min((long) value * 10L / 100L, (long) Integer.MAX_VALUE - value);
    }
}
