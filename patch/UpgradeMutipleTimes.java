package patch;

import a.a.H;
import a.a.I;
import a.a.e_0;
import a.a.j_0;
// Giữ import r_0 và x: bước dedup của inject.sh chỉ giữ class chữ thường có import, hook cần cả hai
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.aE;
import a.aG;
import a.ah_0;
import a.ai_0;
import a.ak_0;
import a.bK;
import a.bW;
import a.bl_0;
import a.q_0;

/**
 * Nâng cấp x1 / x10 / x100 cho mọi chức năng có tỉ lệ thất bại ở cửa sổ ghép đồ (a.a.j).
 *
 * Popup xác nhận gốc (Nâng cấp / Từ chối) được thay bằng popup 4 nút: x1, x10, x100, Đóng.
 * Mỗi lần đập gọi đúng hàm gốc nên phí, nguyên liệu, tỉ lệ giữ nguyên; dừng ở lần thành công
 * đầu tiên hoặc khi không còn đủ điều kiện, vì vậy tổng phí = tổng phí các lần đã đập.
 * Không chạy animation.
 *
 * Chức năng 100% thành công (ép sao, nhập đá, nhập ngọc...) vẫn dùng popup gốc, nhưng hook
 * cũng bỏ animation: xác nhận xong là có kết quả ngay.
 *
 * Được gọi từ class gốc qua bytecode hook, xem build/hooks/UpgradeMutipleTimesHook.java
 * (các hàm j_0.umXxx() cũng do hook đó thêm vào).
 */
public final class UpgradeMutipleTimes extends ak_0 implements aE {
    private static final int CLOSE = 999;
    private static final int[] TIMES = new int[]{1, 10, 100};

    private static final int CRYSTALLIZE = 501;
    private static final int UPGRADE = 510;
    private static final int CRAFT_OLD_BOOK = 535;
    private static final int CONVERT_BY_GEM = 995;
    private static final int OLD_BOOK = 1283;

    private static final int OPT_LEVEL = 72;
    private static final int OPT_HOLES = 107;

    /** Luồng đang đập hàng loạt; các hook chỉ chặn lời gọi từ chính luồng này. */
    private static Thread batch;
    private static String lastNotice;

    private final ah_0 box;
    private final bl_0[] buttons = new bl_0[TIMES.length + 1];
    private int selected;

    // ---------------------------------------------------------------- hook

    /** Thay ai.b(text, ok, cancel) trong j.b(int[]). */
    public static void confirm(String text, bl_0 ok, bl_0 cancel) {
        if (RC.isRecycleCombineMode() || !canFail(j_0.umMode())) {
            ai_0.b(text, ok, cancel);
            return;
        }
        j_0.umDialog(new UpgradeMutipleTimes(text));
    }

    /** Đầu E.B(String): giữ lại thông báo thay vì xếp hàng 100 dòng chat. */
    public static boolean muteNotice(String text) {
        if (!inBatch()) {
            return false;
        }
        lastNotice = text;
        return true;
    }

    /** Đầu các hàm lưu / mở lại cửa sổ: trong lúc đập hàng loạt thì để run() làm 1 lần ở cuối. */
    public static boolean inBatch() {
        return batch != null && batch == Thread.currentThread();
    }

    // ---------------------------------------------------------------- popup

    private UpgradeMutipleTimes(String text) {
        this.box = j_0.umTextBox();
        this.box.a(text + "\nx10, x100: dừng khi thành công", null, null, null);
        this.selected = ai_0.cj ? -1 : 0;
        int n = this.buttons.length;
        int width = Math.min(aG.nW, (ai_0.jZ - 10) / n - 4);
        int left = (ai_0.jZ - n * width - (n - 1) * 4) / 2;
        for (int i = 0; i < n; ++i) {
            bl_0 button = i < TIMES.length ? new bl_0("x" + TIMES[i], this, TIMES[i], null) : new bl_0("Đóng", this, CLOSE, null);
            button.tH = left + i * (width + 4);
            button.tI = ai_0.cj ? ai_0.ka - 50 : ai_0.ka - aG.nX - 1;
            button.tJ = width;
            this.buttons[i] = button;
        }
    }

    public void ak(q_0 g) {
        this.box.ak(g);
        for (int i = 0; i < this.buttons.length; ++i) {
            this.buttons[i].aL(g);
        }
    }

    public void v(int key) {
        int n = this.buttons.length;
        if (key == -3 || key == -1 || key == -38 || key == '4' || key == '2') {
            this.selected = this.selected <= 0 ? n - 1 : this.selected - 1;
        } else if (key == -4 || key == -2 || key == -39 || key == '6' || key == '8') {
            this.selected = (this.selected + 1) % n;
        } else {
            super.v(key);
        }
    }

    public void co() {
        boolean[] keys = j_0.umKeys();
        int pressed = -1;
        for (int i = 0; i < this.buttons.length; ++i) {
            if (this.buttons[i].Z()) {
                pressed = i;
            }
        }
        if (this.selected >= 0) {
            this.buttons[this.selected].gb = true;
        }
        if (keys[5] || keys[12]) {
            pressed = Math.max(this.selected, 0);
        } else if (keys[13]) {
            pressed = this.buttons.length - 1;
        }
        ai_0.cw();
        ai_0.cx();
        if (pressed >= 0) {
            aG.nY = -1;
            this.buttons[pressed].eY();
        }
    }

    public void a(int action, Object arg) {
        j_0.umDialog(null);
        if (action != CLOSE) {
            run(action);
        }
    }

    // ---------------------------------------------------------------- đập

    private static boolean canFail(int mode) {
        switch (mode) {
            case CRYSTALLIZE:
            case UPGRADE:
            case 520: // trang bị Thiên Sứ
            case 521: // nâng cấp bông tai Porata
            case 522: // mở chỉ số bông tai Porata
            case 523: // tạo đá Hematite
            case 525: // cường hóa lỗ sao pha lê
            case 526: // đánh bóng sao pha lê
            case 527: // gỡ khảm sao pha lê thứ 10
            case 532: // nâng cấp Sách Tuyệt Kỹ
            case CRAFT_OLD_BOOK:
            case CONVERT_BY_GEM:
                return true;
        }
        return false;
    }

    private static void run(int times) {
        H h = a.a.r_0.a().b;
        if (h == null || j_0.umBusy()) {
            return;
        }
        int mode = j_0.umMode();
        int[] picked = j_0.umPicked();
        int count = picked.length;
        w_0[] items = new w_0[count];
        int[] quantity = new int[count];
        String[] names = new String[count];
        for (int i = 0; i < count; ++i) {
            items[i] = picked[i] >= 0 && picked[i] < h.e.length ? h.e[picked[i]] : null;
            quantity[i] = quantity(items[i]);
            names[i] = name(items[i]);
        }
        int option = mode == UPGRADE ? OPT_LEVEL : OPT_HOLES;
        w_0 gear = mode == UPGRADE || mode == CRYSTALLIZE ? gear(items) : null;
        int before = gear == null ? 0 : gear.L(option);
        long gold = h.bS;
        int gems = h.xv;

        int done = 0;
        boolean success = false;
        String stop = null;
        lastNotice = null;
        batch = Thread.currentThread();
        try {
            while (done < times && !success) {
                stop = j_0.umValidate(h, picked);
                if (stop != null) {
                    // Ô nguyên liệu vừa cạn: nói rõ món nào, thay cho câu hướng dẫn chung của hàm gốc
                    for (int i = 0; i < count; ++i) {
                        if (quantity[i] > 0 && quantity(items[i]) == 0) {
                            stop = "hết " + names[i];
                        }
                    }
                    break;
                }
                long state = state(h, items);
                success = attempt(mode, h, picked);
                if (!success && state(h, items) == state) {
                    // Hàm gốc từ chối mà không trừ gì: lặp tiếp cũng vô ích
                    stop = lastNotice == null ? "Không thể thực hiện" : lastNotice;
                    break;
                }
                ++done;
            }
        } catch (Throwable error) {
            error.printStackTrace();
            stop = "Lỗi khi nâng cấp";
        } finally {
            batch = null;
        }

        if (done == 0 && !success) {
            e_0.B(stop);
            return;
        }
        commit(h, picked, items);
        if (times == 1) {
            if (gear != null || lastNotice == null) {
                e_0.B(success ? "Chúc mừng con nhé" : "Lần này xui thôi, đập tiếp đi!");
            } else {
                e_0.B(lastNotice);
            }
            return;
        }

        StringBuffer text = new StringBuffer();
        if (success) {
            text.append("Thành công ở lần thứ ").append(done).append("!");
        } else if (stop == null) {
            text.append("Cả ").append(done).append(" lần đều thất bại");
        } else {
            text.append("Thất bại ").append(done).append(" lần, dừng lại: ").append(stop);
        }
        if (gear != null) {
            text.append(mode == UPGRADE ? "\nCấp: +" : "\nSố lỗ sao: ").append(before);
            text.append(mode == UPGRADE ? " -> +" : " -> ").append(gear.L(option));
        }
        text.append("\nĐã dùng:");
        if (gold > h.bS) {
            text.append("\n").append(number(gold - h.bS)).append(" vàng");
        }
        if (gems > h.xv) {
            text.append("\n").append(number(gems - h.xv)).append(" ngọc");
        }
        for (int i = 0; i < count; ++i) {
            int used = quantity[i] - quantity(items[i]);
            if (used > 0) {
                text.append("\n").append(number(used)).append(" ").append(names[i]);
            }
        }
        ai_0.f(text.toString());
    }

    private static boolean attempt(int mode, H h, int[] picked) {
        if (mode == UPGRADE) {
            return j_0.umUpgrade(h, picked);
        }
        if (mode == CRYSTALLIZE) {
            return j_0.umCrystallize(h, picked[0]);
        }
        if (mode == CONVERT_BY_GEM) {
            // executeHook luôn trả true; chỉ khi thành công nó mới tắt chế độ chuyển hóa
            EquipmentConvert.executeHook(h, picked);
            return !EquipmentConvert.isActive();
        }
        if (mode == CRAFT_OLD_BOOK) {
            // execute trả true cả khi thất bại → xét theo số Cuốn sách cũ nhận được
            int books = count(h, OLD_BOOK);
            BookModeBridge.execute(h, picked);
            return count(h, OLD_BOOK) > books;
        }
        return BookModeBridge.execute(h, picked);
    }

    /** Đồng bộ chỉ số, lưu game và cập nhật cửa sổ; đồ còn lại vẫn nằm trong ô để đập tiếp. */
    private static void commit(H h, int[] picked, w_0[] items) {
        j_0.umSave(h);
        if (!BookModeBridge.isCraftMode(j_0.umMode())) {
            I.C(h);
        }
        a.a.r_0.a().fL();
        int left = 0;
        for (int i = 0; i < picked.length; ++i) {
            if (quantity(items[i]) > 0 && h.e[picked[i]] == items[i]) {
                ++left;
            }
        }
        int[] rest = new int[left];
        left = 0;
        for (int i = 0; i < picked.length; ++i) {
            if (quantity(items[i]) > 0 && h.e[picked[i]] == items[i]) {
                rest[left++] = picked[i];
            }
        }
        j_0.umShowItems(rest);
    }

    // ---------------------------------------------------------------- tiện ích

    private static int quantity(w_0 item) {
        return item == null || item.av() ? 0 : item.xh;
    }

    private static int count(H h, int id) {
        int total = 0;
        for (int i = 0; i < h.e.length; ++i) {
            if (quantity(h.e[i]) > 0 && h.e[i].cG == id) {
                total += h.e[i].xh;
            }
        }
        return total;
    }

    /** Vàng + ngọc + số lượng đồ đã chọn: lần đập nào cũng làm giảm ít nhất một thứ. */
    private static long state(H h, w_0[] items) {
        long total = h.bS + h.xv;
        for (int i = 0; i < items.length; ++i) {
            total += quantity(items[i]);
        }
        return total;
    }

    private static bK template(w_0 item) {
        return quantity(item) == 0 ? null : bW.a((short) item.cG);
    }

    private static String name(w_0 item) {
        bK info = template(item);
        return info == null ? "Vật phẩm" : info.hE;
    }

    /** Trang bị trong các món đã chọn: loại 0-4 hoặc 32, giống điều kiện của j. */
    private static w_0 gear(w_0[] items) {
        for (int i = 0; i < items.length; ++i) {
            bK info = template(items[i]);
            if (info != null && (info.aK >= 0 && info.aK < 5 || info.aK == 32)) {
                return items[i];
            }
        }
        return null;
    }

    private static String number(long value) {
        StringBuffer text = new StringBuffer(String.valueOf(value));
        for (int i = text.length() - 3; i > 0; i -= 3) {
            text.insert(i, '.');
        }
        return text.toString();
    }
}
