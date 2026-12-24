package patch;

import a.O;
import a.a.H;
import a.a.e_0;
import a.aE;
import a.ai_0;
import a.bl_0;

/**
 * Quay x100 ở Vòng quay may mắn (NPC Thượng Đế): 100 lần x 7 viên, thu phí 1 lần cho cả 700 viên.
 *
 * Phí và tỉ lệ rơi dùng đúng hàm gốc (GodWheel.charge, CollectionFragmentAllWheels.rollOne), nên
 * vé vẫn được dùng trước rồi mới tới vàng / ngọc. Không chạy animation, đồ vào thẳng Rương phụ.
 * Không đủ tiền hoặc Rương phụ không đủ chỗ thì không quay và không trừ gì.
 *
 * Được gọi từ GodWheel qua bytecode hook, xem build/hooks/GodWheelMultipleTimesHook.java
 * (các hàm GodWheel.gwXxx() cũng do hook đó thêm vào).
 */
public final class GodWheelMultipleTimes implements aE {
    private static final int CONFIRM = 1;
    private static final int SPIN = 2;
    private static final int BACK = 3;

    private static final int TIMES = 100;
    private static final int BALLS = TIMES * 7;

    // Loại vòng quay (GodWheel.mode)
    private static final int NORMAL = 1;
    private static final int VIP = 2;
    private static final int CAPSULE = 3;

    private static final int TICKET_NORMAL = 820;
    private static final int TICKET_VIP = 821;

    private final int mode;

    private GodWheelMultipleTimes(int mode) {
        this.mode = mode;
    }

    /** Gọi trong GodWheel.openMenu(), ngay trước nút "Rương phụ". */
    public static void addButtons(O menu) {
        for (int mode = NORMAL; mode <= CAPSULE; ++mode) {
            menu.b(new bl_0(name(mode), new GodWheelMultipleTimes(mode), CONFIRM, null));
        }
    }

    public void a(int action, Object arg) {
        ai_0.cy();
        if (action == CONFIRM) {
            this.confirm();
        } else if (action == SPIN) {
            this.spin();
        } else {
            GodWheel.openMenu();
        }
    }

    private void confirm() {
        H h = RubyCurrency.player();
        if (h == null) {
            return;
        }
        String text = name(this.mode) + "\n" + TIMES + " lần x 7 viên = " + BALLS + " viên"
                + "\nPhí: " + this.cost(h) + "\nĐang có: " + this.owned(h);
        ai_0.b(text, new bl_0("Quay", this, SPIN, null), new bl_0("Đóng", this, BACK, null));
    }

    private void spin() {
        H h = RubyCurrency.player();
        if (h == null) {
            return;
        }
        GodWheel.syncChest();
        int[][] rewards = new int[BALLS][];
        int special = 0;
        for (int i = 0; i < BALLS; ++i) {
            rewards[i] = CollectionFragmentAllWheels.rollOne(this.mode);
            if (WheelVipPatch.isWheelItem(rewards[i][0])) {
                ++special;
            }
        }
        // Kiểm tra chỗ trước khi thu phí
        int free = GodWheelFix.MAX - GodWheel.chestN;
        if (GodWheelFix.slotsFor(rewards) > free) {
            e_0.B("Rương phụ chỉ còn " + free + "/" + GodWheelFix.MAX + " ô, không đủ chỗ quay x" + TIMES
                    + ". Hãy nhận hoặc xóa bớt đồ.");
            return;
        }
        String cost = this.cost(h);
        // Không đủ tiền: hàm gốc tự báo
        if (!GodWheel.gwCharge(this.mode, BALLS)) {
            return;
        }
        GodWheelFix.addChestAll(rewards);
        String text = "Đã quay " + TIMES + " lần, " + BALLS + " món đã vào Rương phụ"
                + "\nPhí: " + cost
                + "\nNhận: " + special + " món có chỉ số, " + (BALLS - special) + " vật phẩm khác"
                + "\nRương phụ: " + GodWheel.chestN + "/" + GodWheelFix.MAX + " ô";
        ai_0.b(text, new bl_0("Quay tiếp", this, CONFIRM, null), new bl_0("Đóng", this, BACK, null));
    }

    // ---------------------------------------------------------------- phí (khớp GodWheel.charge, GodWheelCapsule.chargeCapsule)

    private String cost(H h) {
        int tickets = Math.min(this.tickets(h), BALLS);
        int paid = BALLS - tickets;
        String money = number(paid * (this.mode == NORMAL ? 100000L : 100L)) + this.unit();
        if (tickets == 0) {
            return money;
        }
        return number(tickets) + " vé" + (paid == 0 ? "" : " + " + money);
    }

    private String owned(H h) {
        long money = this.mode == NORMAL ? h.bS : this.mode == VIP ? h.xv : h.xw;
        String text = number(money) + this.unit();
        return this.mode == CAPSULE ? text : number(this.tickets(h)) + " vé, " + text;
    }

    private int tickets(H h) {
        return this.mode == CAPSULE ? 0 : GodWheel.gwCount(h, this.mode == NORMAL ? TICKET_NORMAL : TICKET_VIP);
    }

    private String unit() {
        return this.mode == NORMAL ? " vàng" : this.mode == VIP ? " ngọc" : " hồng ngọc";
    }

    private static String name(int mode) {
        return (mode == NORMAL ? "Quay thường x" : mode == VIP ? "Quay VIP x" : "Quay Capsule x") + TIMES;
    }

    private static String number(long value) {
        StringBuffer text = new StringBuffer(String.valueOf(value));
        for (int i = text.length() - 3; i > 0; i -= 3) {
            text.insert(i, '.');
        }
        return text.toString();
    }
}
