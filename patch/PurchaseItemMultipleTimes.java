package patch;

import a.a.H;
import a.a.O;
import a.a.e_0;
// Giữ import r_0: bước dedup của inject.sh chỉ giữ class chữ thường có import.
// Trong thân class phải viết a.a.r_0 vì field ak_0.r che mất tên này
import a.a.r_0;
import a.a.w_0;
import a.aE;
import a.aG;
import a.ab;
import a.ai_0;
import a.ak_0;
import a.bK;
import a.bP;
import a.bW;
import a.bd_0;
import a.bj;
import a.bl_0;
import a.q_0;

/**
 * Nút "Mua nhiều" trong cửa hàng: mở popup nhập số lượng, tổng giá = đơn giá x số lượng.
 *
 * Mua 1 lần với tổng giá (không lặp hàm mua gốc a.a.O.x), nhưng giữ đúng luật của hàm đó:
 * cách trả tiền, vé / củ cà rốt / phiếu giảm giá đi kèm, chỗ trống, chỉ số ngẫu nhiên, nhiệm vụ.
 *
 * Không có nút ở món mua nhiều là vô nghĩa: kiểu tóc, sách kỹ năng, danh hiệu, mua lại đồ đã bán,
 * Chiến thuyền Tennis.
 *
 * Được gọi từ class gốc qua bytecode hook, xem build/hooks/PurchaseItemMultipleTimesHook.java
 * (các hàm O.pmXxx() cũng do hook đó thêm vào).
 */
public final class PurchaseItemMultipleTimes extends ak_0 implements aE {
    private static final int OPEN = 1;
    private static final int BUY = 2;
    private static final int CLOSE = 3;

    private static final int MAX_DIGITS = 9;
    /** Bùa cộng dồn thời gian; giới hạn để số phút còn lại không tràn int. */
    private static final int MAX_CHARMS = 99;

    // Cửa hàng (a.a.O.zs)
    private static final int SHOP_HAIR = 5;
    private static final int SHOP_DESTROY = 11;
    private static final int SHOP_EXPAND = 22;
    private static final int SHOP_SKILL = 25;
    private static final int SHOP_TITLE = 26;
    private static final int SHOP_DISCOUNT = 30;
    private static final int SHOP_FREE = 10000;

    // Vật phẩm
    private static final int TENNIS_SHIP = 453;
    private static final int DISCOUNT_TICKET = 459;
    private static final int CARROT = 462;
    private static final int EXPAND_BAG = 517;
    private static final int EXPAND_BOX = 518;
    private static final int FOOD_TICKET = 1805;
    private static final int TYPE_CHARM = 13;

    // Loại tiền; số dương = trả bằng vật phẩm có id đó
    private static final int GOLD = -1;
    private static final int GEM = -2;
    private static final int RUBY = -3;
    private static final int FREE = -4;

    private final ab item;
    private int id;
    private int rowId;
    private int shop;
    private String name;
    private int currency;
    private int price;
    /** Vật phẩm phải trả kèm 1 cái cho mỗi món (Phiếu thức ăn ở shop Hủy Diệt), 0 = không có. */
    private int extra;

    private final bj input = new bj();
    private final bl_0 buy = new bl_0("Mua", this, BUY, null);
    private final bl_0 close = new bl_0("Huỷ", this, CLOSE, null);
    private boolean closeSelected;
    private String error;
    private int left;
    private int top;
    private int width;

    // ---------------------------------------------------------------- hook

    /** Gọi ngay trước khi a.aa mở menu nút của món đang chọn. */
    public static void addButton(a.O menu, ab item, int tab, int index, int panelType) {
        int shop = O.pmShop();
        if (item == null || item.a == null || panelType != 0 || shop < 0 || O.pmBuyback()) {
            return;
        }
        // Menu này dùng chung cho cả tab hành trang (bán đồ)
        ab[][] goods = O.pmGoods();
        if (goods == null || tab < 0 || tab >= goods.length || goods[tab] == null
                || index < 0 || index >= goods[tab].length || goods[tab][index] != item) {
            return;
        }
        if (shop == SHOP_HAIR || shop == SHOP_SKILL || shop == SHOP_TITLE || item.a.aj == TENNIS_SHIP) {
            return;
        }
        if (shop != SHOP_FREE && item.jo <= 0 && item.jq <= 0) {
            return;
        }
        menu.b(new bl_0("Mua nhiều", new PurchaseItemMultipleTimes(item), OPEN, null));
    }

    private PurchaseItemMultipleTimes(ab item) {
        this.item = item;
    }

    public void a(int action, Object arg) {
        if (action == OPEN) {
            this.open();
        } else if (action == BUY) {
            this.buy();
        } else {
            O.pmDialog(null);
        }
    }

    // ---------------------------------------------------------------- popup

    private void open() {
        this.id = this.item.a.aj;
        this.name = this.item.a.hE;
        this.shop = O.pmShop();
        if (this.shop < 0 || !this.loadPrice()) {
            return;
        }
        int line = bP.t.z();
        this.width = Math.min(ai_0.jZ - 16, 230);
        this.left = (ai_0.jZ - this.width) / 2;
        int buttonY = ai_0.cj ? ai_0.ka - 50 : ai_0.ka - aG.nX - 1;
        this.top = buttonY - 12 - this.height();
        this.buy.tH = ai_0.jZ / 2 - this.buy.tJ - 5;
        this.close.tH = ai_0.jZ / 2 + 5;
        this.buy.tI = this.close.tI = buttonY;

        this.input.qx = this.left + 20;
        this.input.qy = this.top + 12 + 2 * line;
        this.input.qz = this.width - 40;
        this.input.qA = 24;
        this.input.fw = true;
        this.input.hv = "Nhập số lượng";
        this.input.ag(1);
        this.input.af(MAX_DIGITS);
        O.pmDialog(this);
    }

    private int height() {
        return 5 * bP.t.z() + 24 + 28;
    }

    public void ak(q_0 g) {
        g.e(-g.i(), -g.j());
        g.f(0, 0, ai_0.jZ, ai_0.ka);
        bd_0.a(this.left, this.top, this.width, this.height(), g);
        int line = bP.t.z();
        int y = this.top + 8;
        this.text(g, bP.t, this.name, y);
        this.text(g, bP.f, "Giá: " + this.cost(1), y + line);

        long count = this.count();
        y = this.input.qy + this.input.qA + 6;
        boolean enough = this.shortage(count) == null;
        this.text(g, enough ? bP.f : bP.a, "Tổng: " + this.cost(count), y);
        if (this.currency != FREE) {
            this.text(g, bP.f, "Đang có: " + this.owned(), y + line);
        }
        if (this.error != null) {
            this.text(g, bP.a, this.error, y + 2 * line);
        }
        this.buy.aL(g);
        this.close.aL(g);
        // Vẽ sau cùng vì ô nhập tự đổi vùng clip
        this.input.aE(g);
    }

    /** Vẽ 1 dòng giữa popup; dòng quá dài (màn hình 176px) thì dùng font mảnh. */
    private void text(q_0 g, bP font, String text, int y) {
        if (font.b(text) > this.width - 12) {
            font = font == bP.a ? bP.p : bP.k;
        }
        font.a(g, text, ai_0.jZ / 2, y, 2);
    }

    public void v(int key) {
        if (key >= '0' && key <= '9') {
            if (this.input.d().length() < MAX_DIGITS) {
                this.input.i(key);
            }
            this.error = null;
        } else if (key == 8 || key == -8 || key == 204 || key == '*' || key == '#') {
            this.input.eF();
            this.error = null;
        } else if (key == -1 || key == -2 || key == -3 || key == -4 || key == -38 || key == -39) {
            this.closeSelected = !this.closeSelected;
        } else {
            super.v(key);
        }
    }

    public void co() {
        boolean[] keys = O.pmKeys();
        String before = this.input.d();
        this.input.eI();
        this.input.fw = true;
        if (!before.equals(this.input.d())) {
            this.error = null;
        }
        bl_0 pressed = this.buy.Z() ? this.buy : null;
        if (this.close.Z()) {
            pressed = this.close;
        }
        if (!ai_0.cj) {
            (this.closeSelected ? this.close : this.buy).gb = true;
        }
        if (keys[5]) {
            pressed = this.closeSelected ? this.close : this.buy;
        } else if (keys[12]) {
            pressed = this.buy;
        } else if (keys[13]) {
            pressed = this.close;
        }
        ai_0.cw();
        ai_0.cx();
        if (pressed != null) {
            aG.nY = -1;
            pressed.eY();
        }
    }

    /** Số lượng đã nhập; 0 nếu trống hoặc không hợp lệ (TextBox của máy có thể trả cả dấu âm). */
    private int count() {
        String text = this.input.d();
        if (text == null || text.length() == 0 || text.length() > MAX_DIGITS) {
            return 0;
        }
        for (int i = 0; i < text.length(); ++i) {
            if (text.charAt(i) < '0' || text.charAt(i) > '9') {
                return 0;
            }
        }
        return Integer.parseInt(text);
    }

    // ---------------------------------------------------------------- giá

    /** Lấy đơn giá từ cùng bảng mà hàm mua gốc dùng. false = không được mua món này. */
    private boolean loadPrice() {
        if (this.shop == SHOP_FREE) {
            this.currency = FREE;
            return O.pmIsFree(this.id);
        }
        // Tự báo lý do nếu chưa đủ điều kiện mua (vd cải trang Jacky Chun)
        String[] row = O.pmRow(this.id, this.item.jo > 0 ? 0 : 1);
        if (row == null) {
            return false;
        }
        this.rowId = Integer.parseInt(row[0].trim());
        if (MidAutumnCarrotShop.handles(this.shop, this.id)) {
            int ruby = MidAutumnCarrotShop.rubyPrice(this.id);
            this.currency = ruby > 0 ? RUBY : CARROT;
            this.price = ruby > 0 ? ruby : MidAutumnCarrotShop.price(this.id);
        } else if (this.shop == SHOP_DISCOUNT) {
            // Hàm gốc chỉ thu 1 phiếu, không trừ số ngọc ghi trên món
            this.currency = DISCOUNT_TICKET;
            this.price = 1;
        } else {
            this.currency = this.item.jo > 0 ? GOLD : GEM;
            this.price = Integer.parseInt(row[6].trim());
        }
        // Khớp CL.destroyPurchase
        this.extra = this.shop == SHOP_DESTROY && this.id >= 650 && this.id <= 662 ? FOOD_TICKET : 0;
        return true;
    }

    private String cost(long count) {
        if (this.currency == FREE) {
            return "Miễn phí";
        }
        String text = number(this.price * count) + " " + unit(this.currency);
        return this.extra == 0 ? text : text + " + " + number(count) + " " + unit(this.extra);
    }

    private String owned() {
        H h = a.a.r_0.a().b;
        String text = number(balance(h, this.currency));
        return this.extra == 0 ? text : text + " + " + number(balance(h, this.extra)) + " phiếu";
    }

    private static String unit(int currency) {
        switch (currency) {
            case GOLD:
                return "vàng";
            case GEM:
                return "ngọc";
            case RUBY:
                return "hồng ngọc";
            case FOOD_TICKET:
                return "phiếu";
        }
        return itemName(currency);
    }

    private static long balance(H h, int currency) {
        switch (currency) {
            case GOLD:
                return h.bS;
            case GEM:
                return h.xv;
            case RUBY:
                return h.xw;
        }
        long total = 0L;
        for (int i = 0; i < h.e.length; ++i) {
            if (!empty(h.e[i]) && h.e[i].cG == currency) {
                total += h.e[i].xh;
            }
        }
        return total;
    }

    /** null = đủ tài nguyên, ngược lại là câu báo thiếu. */
    private String shortage(long count) {
        H h = a.a.r_0.a().b;
        if (h == null || this.currency == FREE) {
            return null;
        }
        if (balance(h, this.currency) < this.price * count) {
            return "Không đủ " + unit(this.currency);
        }
        if (this.extra != 0 && balance(h, this.extra) < count) {
            return "Không đủ " + itemName(this.extra);
        }
        return null;
    }

    // ---------------------------------------------------------------- mua

    private void buy() {
        H h = a.a.r_0.a().b;
        int count = this.count();
        if (h == null || O.pmShop() != this.shop) {
            O.pmDialog(null);
            return;
        }
        this.error = count <= 0 ? "Số lượng không hợp lệ" : this.shortage(count);
        if (this.error != null) {
            return;
        }
        boolean charm = this.shop != SHOP_FREE && this.item.a.aK == TYPE_CHARM;
        boolean expand = this.shop == SHOP_EXPAND && (this.id == EXPAND_BAG || this.id == EXPAND_BOX);
        if (charm) {
            this.error = count > MAX_CHARMS ? "Mỗi lần mua tối đa " + MAX_CHARMS : null;
        } else if (expand) {
            int room = this.id == EXPAND_BAG ? 80 - h.e.length : 100 - h.f.length;
            this.error = room <= 0 ? "Đã đạt tối đa" : count > room ? "Chỉ mở thêm được " + room + " ô" : null;
        } else {
            this.error = this.noRoom(h, count);
        }
        if (this.error != null) {
            return;
        }

        this.pay(h, count);
        O.pmDialog(null);
        String done = "Đã mua " + number(count) + " " + this.name;
        if (charm) {
            int minutes = O.pmCharmMinutes(this.shop);
            for (int i = 0; i < count; ++i) {
                h.x(this.id, minutes);
            }
            O.pmCharmIcon(h, this.id, minutes);
            O.pmCharmIcons(h);
            done = "Đã sử dụng " + number(count) + " " + this.name + " (" + minutes / 60 * count + " giờ)";
        } else if (expand) {
            for (int i = 0; i < count; ++i) {
                if (this.id == EXPAND_BAG) {
                    h.e = O.pmExpand(h.e);
                } else {
                    h.f = O.pmExpand(h.f);
                }
            }
        } else {
            this.give(h, count);
        }
        O.pmSave(h);
        a.a.r_0.a().fL();
        if (!charm && !expand && this.shop != SHOP_FREE) {
            PlantInvasionQuest.onShopPurchase(this.shop, this.id);
            MasterCostumeOwnership.onShopPurchase(this.shop, this.id);
        }
        e_0.B(done);
        if (charm) {
            // Như hàm gốc: mở lại cửa hàng để cập nhật thời gian còn lại
            O.ap(this.shop);
        }
    }

    private w_0 create() {
        if (this.shop == SHOP_FREE) {
            w_0 free = w_0.b(this.id, 1, -1, 0);
            O.pmFreeOptions(free);
            return free;
        }
        return O.pmItem(this.id, this.rowId);
    }

    /** null = đủ chỗ trong hành trang. Tính cả ô được giải phóng khi vật phẩm trả giá bị dùng hết. */
    private String noRoom(H h, int count) {
        int free = this.freedSlots(h, this.currency, (long) this.price * count) + this.freedSlots(h, this.extra, count);
        for (int i = 0; i < h.e.length; ++i) {
            if (empty(h.e[i])) {
                ++free;
            }
        }
        w_0 sample = this.create();
        if (sample.aw()) {
            int slot = O.pmSlot(h.e, sample);
            if (slot >= 0 && !empty(h.e[slot])) {
                return h.e[slot].xh > Integer.MAX_VALUE - count ? "Số lượng quá lớn" : null;
            }
            count = 1;
        }
        if (free <= 0) {
            return "Túi đồ đã đầy";
        }
        return free < count ? "Túi đồ chỉ còn " + free + " ô trống" : null;
    }

    private int freedSlots(H h, int currency, long amount) {
        int freed = 0;
        for (int i = 0; currency > 0 && i < h.e.length; ++i) {
            if (!empty(h.e[i]) && h.e[i].cG == currency && h.e[i].xh <= amount) {
                amount -= h.e[i].xh;
                ++freed;
            }
        }
        return freed;
    }

    private void pay(H h, int count) {
        long total = (long) this.price * count;
        if (this.currency == GOLD) {
            h.bS -= total;
        } else if (this.currency == GEM) {
            h.xv -= (int) total;
        } else if (this.currency == RUBY) {
            h.xw -= (int) total;
        } else if (this.currency != FREE) {
            takeItems(h, this.currency, total);
        }
        if (this.extra != 0) {
            takeItems(h, this.extra, count);
        }
    }

    private static void takeItems(H h, int id, long amount) {
        for (int i = 0; i < h.e.length && amount > 0L; ++i) {
            w_0 stack = h.e[i];
            if (empty(stack) || stack.cG != id) {
                continue;
            }
            int used = (int) Math.min((long) stack.xh, amount);
            amount -= used;
            stack.xh -= used;
            if (stack.xh <= 0) {
                stack.clear();
            }
        }
    }

    private void give(H h, int count) {
        while (count > 0) {
            // Tạo từng món riêng: đồ Hủy Diệt có chỉ số ngẫu nhiên
            w_0 bought = this.create();
            if (this.shop != SHOP_FREE) {
                CL.randomizeDestroyStatsAtPurchase(this.shop, this.id, bought);
            }
            int amount = bought.aw() ? count : 1;
            int slot = O.pmSlot(h.e, bought);
            if (empty(h.e[slot])) {
                bought.xh = amount;
                h.e[slot] = bought;
            } else {
                h.e[slot].xh += amount;
            }
            count -= amount;
        }
    }

    // ---------------------------------------------------------------- tiện ích

    private static boolean empty(w_0 item) {
        return item == null || item.av() || item.xh <= 0;
    }

    private static String itemName(int id) {
        bK info = bW.a((short) id);
        return info == null ? "vật phẩm" : info.hE;
    }

    private static String number(long value) {
        StringBuffer text = new StringBuffer(String.valueOf(value));
        for (int i = text.length() - 3; i > 0; i -= 3) {
            text.insert(i, '.');
        }
        return text.toString();
    }
}
