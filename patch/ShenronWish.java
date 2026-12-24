package patch;

import a.a.H;
import a.a.e_0;
import a.a.m;
import a.al;

/**
 * Điều ước rồng thần 1 sao:
 *  - "+200 Tr sức mạnh và tiềm năng": luôn ước được (bản gốc luôn từ chối), cộng đủ 200 triệu kể cả
 *    khi đã chạm giới hạn sức mạnh. Bậc giới hạn không đổi: vượt trần rồi thì đánh quái vẫn không
 *    lên sức mạnh cho tới khi mở giới hạn.
 *  - "Đổi chiêu 4 đệ tử": đổi sang chiêu khác chiêu đang có, về cấp 1 (giống đổi chiêu 2-3).
 *
 * Được gọi từ a.a.m và PowerLimit qua bytecode hook, xem build/hooks/ShenronWishHook.java
 * (các hàm m.wishXxx() cũng do hook đó thêm vào).
 */
public final class ShenronWish {
    // Trang điều ước (m.wX) của rồng 1 sao và vị trí nút trong trang
    private static final int PAGE_1 = 3;
    private static final int PAGE_2 = 4;
    private static final int SKILL_4 = 4;
    private static final int POWER = 2;

    private static final long BONUS = 200000000L;

    // Mức sức mạnh / tiềm năng được phép giữ dù cao hơn giới hạn
    private static long power;
    private static long potential;

    private ShenronWish() {
    }

    /** Thêm nút vào trang 1, ngay trước "Điều ước khác" (nút cuối luôn là nút chuyển trang). */
    public static String[] addOption(String[] page) {
        String[] out = new String[page.length + 1];
        System.arraycopy(page, 0, out, 0, SKILL_4);
        out[SKILL_4] = "Đổi\nChiêu 4\nĐệ tử";
        System.arraycopy(page, SKILL_4, out, SKILL_4 + 1, page.length - SKILL_4);
        return out;
    }

    public static boolean handles(int page, int option) {
        return page == PAGE_1 && option == SKILL_4 || page == PAGE_2 && option == POWER;
    }

    /** Trả false → không mất điều ước, menu mở lại cho chọn. */
    public static boolean grant(H h, int page) {
        return page == PAGE_1 ? changeSkill4(h) : addPower(h);
    }

    private static boolean addPower(H h) {
        h.bT += BONUS;
        h.bU += BONUS;
        loaded(h);
        m.wishHud(h);
        return true;
    }

    private static boolean changeSkill4(H h) {
        if (!h.gN) {
            e_0.B("Ngươi làm gì có đệ tử?");
            return false;
        }
        if (h.cV[3] < 0) {
            e_0.B("Ít nhất đệ tử ngươi phải có chiêu 4 chứ!");
            return false;
        }
        int skill;
        do {
            skill = randomSkill4();
        } while (sameSkill(skill, h.cV[3]));
        h.cV[3] = skill;
        h.cW[3] = 1;
        m.wishRefresh(h);
        return true;
    }

    /** Tỉ lệ như a.a.l.J(3) gốc. */
    private static int randomSkill4() {
        int n = m.wishRandom(100);
        return n < 10 ? 91 : n < 80 ? 84 : 121;
    }

    /** Mỗi cấp của chiêu có id riêng nên phải so theo chiêu gốc. */
    private static boolean sameSkill(int a, int b) {
        return a == b || al.a((short) a) != null && al.a((short) b) != null
                && al.a((short) a).a == al.a((short) b).a;
    }

    /** PowerLimit vừa nạp nhân vật: phần vượt trần trong file save chỉ có thể từ điều ước → giữ lại. */
    public static void loaded(H h) {
        power = h == null ? 0L : h.bT;
        potential = h == null ? 0L : h.bU;
    }

    /** Trần thực tế khi PowerLimit cắt sức mạnh. */
    public static long powerCap(long cap) {
        return Math.max(cap, power);
    }

    /** Trần thực tế khi PowerLimit cắt tiềm năng. */
    public static long potentialCap(long cap) {
        return Math.max(cap, potential);
    }
}
