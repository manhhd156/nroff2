package patch;

import a.a.H;
import a.a.w_0;
import a.O;
import a.aE;
import a.am;
import a.bK;
import a.bW;
import a.bl_0;

/**
 * Tự ăn đậu thần khi HP hoặc KI xuống dưới mức đã chọn. Mức chọn được nhớ theo từng nhân vật.
 *
 * Ăn đậu qua đúng hàm của nút đậu gốc nên vẫn giữ hồi chiêu 10 giây và vẫn hồi cho cả đệ tử.
 * Nút bấm nằm ở patch/ScreenCustomButtons.java.
 */
public final class AutoBean implements aE {
    private static final AutoBean INSTANCE = new AutoBean();
    private static final String KEY = "auto_bean_v1";
    /** Mức % cho chọn, 0 = tắt. */
    private static final int[] LEVELS = {0, 20, 30, 50, 70};
    private static final long CHECK_MS = 300L;
    private static final int BEAN_TYPE = 6;

    private static int percent;
    private static String owner;
    private static long nextCheck;
    /** Đã báo hết đậu, không báo lại cho tới khi có đậu. */
    private static boolean warned;

    private AutoBean() {
    }

    /** Mức đang dùng (%), 0 = tắt. */
    public static int percent() {
        return percent;
    }

    /** Mỗi khung hình của màn chơi, kể cả khi đang mở hành trang. */
    public static void tick(am screen) {
        long now = System.currentTimeMillis();
        if (now < nextCheck && nextCheck - now <= CHECK_MS) return;
        nextCheck = now + CHECK_MS;
        load();
        if (percent == 0 || !ScreenCustomButtons.alive() || !low()) return;
        if (!hasBean()) {
            if (!warned) am.scToast("Hết đậu thần, không thể tự ăn đậu");
            warned = true;
            return;
        }
        warned = false;
        am.scEatBean(screen);
    }

    private static boolean low() {
        return am.scHp() * 100L < am.scMaxHp() * percent || am.scKi() * 100L < am.scMaxKi() * percent;
    }

    private static boolean hasBean() {
        H bag = am.scBag();
        if (bag == null || bag.e == null) return false;
        for (int i = 0; i < bag.e.length; i++) {
            w_0 item = bag.e[i];
            if (item == null || item.av()) continue;
            bK type = bW.a((short) item.cG);
            if (type != null && type.aK == BEAN_TYPE) return true;
        }
        return false;
    }

    /** Đọc mức đã lưu khi vừa vào game hoặc đổi nhân vật. */
    private static void load() {
        String key = PlayerScope.key(KEY);
        if (key.equals(owner)) return;
        owner = key;
        warned = false;
        byte[] data = Store.read(key);
        percent = data != null && data.length == 1 && data[0] >= 0 && data[0] < 100 ? data[0] : 0;
    }

    // ---------- Menu ----------

    public static void openMenu() {
        O menu = new O("auto bean");
        for (int i = 0; i < LEVELS.length; i++) {
            String name = LEVELS[i] == 0 ? "Tắt" : "HP / KI\ndưới " + LEVELS[i] + "%";
            menu.addElement(new bl_0(LEVELS[i] == percent ? name + "\n(đang chọn)" : name, INSTANCE, LEVELS[i], null));
        }
        am.scMenu(menu);
    }

    public void a(int level, Object unused) {
        load();
        percent = level;
        warned = false;
        Store.write(owner, new byte[]{(byte) level});
        am.scToast(level == 0 ? "Đã tắt tự ăn đậu" : "Tự ăn đậu khi HP hoặc KI dưới " + level + "%");
    }
}
