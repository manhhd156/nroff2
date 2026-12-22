/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

import patch.GiftPlayerResolver;

public final class GiftCodeCustom {
    // gift code constants
    private static final String CODE_GET = "get";
    private static final String CODE_DRAGON = "getdb";
    private static final String CODE_CS_DESTROY = "getdestroy";
    private static final String CODE_CARROT = "getcarrot";
    private static final String CODE_UPGRADE = "getupgrade";
    private static final String CODE_POTARA = "getpotara";
    private static final String CODE_BOOK = "getbook";
    private static final String CODE_GET_ITEM = "getitem";

    // get 20 billion gold, 100k gems, 10k rubies
    private static final long GOLD_GET = 200000000000L;
    private static final int GEM_GET = 100000;
    private static final int RUBY_GET = 10000;
    // lay x99 bo ngoc rong thuong
    // ids from 14 to 20
    private static final List<Integer> DRAGON_BALL_IDS = Arrays.asList(14, 15, 16, 17, 18, 19, 20);
    // lay vat pham can thiet
    // ids from 650 to 662
    // private static final List<Integer> DESTROY_ITEM_IDS = Arrays.asList(650, 651, 652, 653, 654, 655, 656, 657, 658, 659, 660, 661, 662);
    private static final int CAPSULE_HD_ID = 2000;
    // carrot id
    private static final int CARROT_ID = 462;
    // hematite id
    private static final int HEMATITE_ID = 1423;
    private static final int DUI_DUC_ID = 1438;
    // item ids for upgrade potara
    private static final int MVBT2_ID = 933;
    private static final int MVBT3_ID = 1820;
    private static final int MHBT_ID = 934;
    // book ids
    private static final List<Integer> BOOK_IDS = Arrays.asList(1044, 1211, 1212, 1278, 1279, 1280);

    private GiftCodeCustom() {
    }

    public static String redeem(String string) {
        if (string == null) {
            return "Mã không hợp lệ.";
        }
        // Tách lệnh và phần tham số còn lại (giữ nguyên khoảng trắng cho phần args)
        String trimmed = string.trim().toLowerCase();
        // Tìm vị trí khoảng trắng đầu tiên phân cách lệnh và args
        int spaceIdx = trimmed.indexOf(' ');
        String code;
        String args;
        if (spaceIdx < 0) {
            code = trimmed;
            args = "";
        } else {
            code = trimmed.substring(0, spaceIdx);
            args = trimmed.substring(spaceIdx + 1).trim();
        }
        // Chuẩn hoá lệnh (bỏ ký tự không phải chữ/số)
        String codeOnly = GiftCodeCustom.normalize(code);
        // Nếu lệnh là getitem thì giữ nguyên phần args (chỉ loại bỏ ký tự lạ ngoài số)
        if (CODE_GET_ITEM.equals(codeOnly)) {
            String itemArgs = GiftCodeCustom.normalizeItemArgs(args);
            return GiftCodeCustom.redeemItemViaGiftcode(itemArgs);
        }
        // Với các lệnh khác: bỏ qua phần args nếu có
        if (CODE_BOOK.equals(codeOnly)) {
            return GiftCodeCustom.redeemBook();
        }
        if (CODE_POTARA.equals(codeOnly)) {
            return GiftCodeCustom.redeemPotara();
        }
        if (CODE_CS_DESTROY.equals(codeOnly)) {
            return GiftCodeCustom.redeemDestroyCapsule();
        }
        if (CODE_DRAGON.equals(codeOnly)) {
            return GiftCodeCustom.redeemDragon();
        }
        if (CODE_GET.equals(codeOnly)) {
            return GiftCodeCustom.redeemGet();
        }
        if (CODE_UPGRADE.equals(codeOnly)) {
            return GiftCodeCustom.redeemUpgrade();
        }
        if (CODE_CARROT.equals(codeOnly)) {
            return GiftCodeCustom.redeemCarrot();
        }
        return "Mã không hợp lệ.";
    }

    private static String normalize(String string) {
        if (string == null) {
            return "";
        }
        string = string.toLowerCase();
        StringBuffer stringBuffer = new StringBuffer(string.length());
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if ((c2 < 'a' || c2 > 'z') && (c2 < '0' || c2 > '9')) continue;
            stringBuffer.append(c2);
        }
        return stringBuffer.toString();
    }

    // Chuan hoa phan args cua lenh getitem: giu lai chi cac ky tu so va khoang trang
    private static String normalizeItemArgs(String string) {
        if (string == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(string.length());
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if ((c2 < '0' || c2 > '9') && c2 != ' ') continue;
            stringBuffer.append(c2);
        }
        return stringBuffer.toString().trim();
    }

    /* ================== Get Item Section Start ================== */
    private static String redeemGet() {
        Object object = GiftCodeCustom.currentPlayer();
        if (object == null) {
            return "Không tìm thấy nhân vật hiện tại.";
        }
        try {
            GiftCodeCustom.addLongField(object, "bS", GOLD_GET);
            GiftCodeCustom.addIntField(object, "xv", GEM_GET);
            GiftCodeCustom.addIntField(object, "xw", RUBY_GET);
        }
        catch (Throwable throwable) {
            return "Không thể cộng tiền cho nhân vật.";
        }
        GiftCodeCustom.nativeSaveAndRefresh(object);
        return "Nhận quà thành công: +200 tỷ vàng, +100.000 ngọc, +10.000 hồng ngọc.";
    }

    private static String redeemDragon() {
        Object object = GiftCodeCustom.currentPlayer();
        if (object == null) {
            return "Không tìm thấy nhân vật hiện tại.";
        }
        try {
            int n2 = GiftCodeCustom.requiredSlots(object);
            if (GiftCodeCustom.freeSlots(object) < n2) {
                return "Hành trang đã đầy. Hãy chừa đủ ô để nhận Ngọc Rồng.";
            }
            for (Integer id : DRAGON_BALL_IDS) {
                if (!GiftCodeCustom.addStack(object, id.intValue(), 99)) {
                    return "Không thể thêm Ngọc Rồng vào hành trang.";
                }
            }
        }
        catch (Throwable throwable) {
            return "Không thể nhận phần thưởng mã getdb.";
        }
        GiftCodeCustom.nativeSaveAndRefresh(object);
        return "Nhận quà thành công: +99 x Bộ 7 viên Ngọc Rồng.";
    }

    private static String redeemDestroyCapsule() {
        Object object = GiftCodeCustom.currentPlayer();
        if (object == null) {
            return "Không tìm thấy nhân vật hiện tại.";
        }
        try {
            if (!GiftCodeCustom.addStack(object, CAPSULE_HD_ID, 5)) {
                return "Không thể thêm Capsule Huỷ Diệt vào hành trang.";
            }
        }
        catch (Throwable throwable) {
            return "Không thể nhận phần thưởng mã getdestroy.";
        }
        GiftCodeCustom.nativeSaveAndRefresh(object);
        return "Nhận quà thành công: +5 x Capsule Huỷ Diệt.";
    }

    private static String redeemCarrot() {
        Object object = GiftCodeCustom.currentPlayer();
        if (object == null) {
            return "Không tìm thấy nhân vật hiện tại.";
        }
        try {
            if (!GiftCodeCustom.addStack(object, CARROT_ID, 10000)) {
                return "Không thể thêm Cà Rốt vào hành trang.";
            }
        }
        catch (Throwable throwable) {
            return "Không thể nhận phần thưởng mã getcarrot.";
        }
        GiftCodeCustom.nativeSaveAndRefresh(object);
        return "Nhận quà thành công: +10.000 x Cà Rốt.";
    }

    private static String redeemUpgrade() {
        Object object = GiftCodeCustom.currentPlayer();
        if (object == null) {
            return "Không tìm thấy nhân vật hiện tại.";
        }
        try {
            // add 1000 Hematite and 1000 Dui Duc
            if (!GiftCodeCustom.addStack(object, HEMATITE_ID, 1000)) {
                return "Không thể thêm Hematite vào hành trang.";
            }
            if (!GiftCodeCustom.addStack(object, DUI_DUC_ID, 1000)) {
                return "Không thể thêm Đui Đục vào hành trang.";
            }
        }
        catch (Throwable throwable) {
            return "Không thể nhận phần thưởng mã getupgrade.";
        }
        GiftCodeCustom.nativeSaveAndRefresh(object);
        return "Nhận quà thành công: +1.000 x Hematite và Đui Đục.";
    }

    private static String redeemPotara() {
        Object object = GiftCodeCustom.currentPlayer();
        if (object == null) {
            return "Không tìm thấy nhân vật hiện tại.";
        }
        try {
            if (!GiftCodeCustom.addStack(object, MVBT2_ID, 99990)) {
                return "Không thể thêm MVBT2 vào hành trang.";
            }
            if (!GiftCodeCustom.addStack(object, MVBT3_ID, 99990)) {
                return "Không thể thêm MVBT3 vào hành trang.";
            }
            if (!GiftCodeCustom.addStack(object, MHBT_ID, 990)) {
                return "Không thể thêm MHBT vào hành trang.";
            }
        }
        catch (Throwable throwable) {
            return "Không thể nhận phần thưởng mã getpotara.";
        }
        GiftCodeCustom.nativeSaveAndRefresh(object);
        return "Nhận quà thành công: +99.990 x MVBT2, MVBT3 và MHBT.";
    }

    private static String redeemBook() {
        Object object = GiftCodeCustom.currentPlayer();
        if (object == null) {
            return "Không tìm thấy nhân vật hiện tại.";
        }
        try {
            for (Integer id : BOOK_IDS) {
                if (!GiftCodeCustom.addStack(object, id.intValue(), 1)) {
                    return "Không thể thêm sách vào hành trang.";
                }
            }
        }
        catch (Throwable throwable) {
            return "Không thể nhận phần thưởng mã getbook.";
        }
        GiftCodeCustom.nativeSaveAndRefresh(object);
        return "Nhận quà thành công: +1 x mỗi cuốn sách.";
    }

    private static String redeemItemViaGiftcode(String args) {
        Object object = GiftCodeCustom.currentPlayer();
        if (object == null) {
            return "Không tìm thấy nhân vật hiện tại.";
        }
        // Parse itemId va itemQty tu chuoi args (vd: "2000 99")
        int itemId = -1;
        int itemQty = 1;
        try {
            String[] tokens = args.trim().split("\\s+");
            if (tokens.length == 0 || tokens[0].isEmpty()) {
                return "Vui lòng nhập itemId. Ví dụ: getitem 2000 99";
            }
            itemId = Integer.parseInt(tokens[0]);
            if (itemId < 0) {
                return "itemId không hợp lệ.";
            }
            if (tokens.length >= 2 && !tokens[1].isEmpty()) {
                int parsedQty = Integer.parseInt(tokens[1]);
                if (parsedQty <= 0) {
                    return "Số lượng phải lớn hơn 0.";
                }
                itemQty = parsedQty;
            }
        }
        catch (NumberFormatException e) {
            return "itemId hoặc số lượng không hợp lệ. Ví dụ: getitem 2000 99";
        }
        try {
            if (!GiftCodeCustom.addStack(object, itemId, itemQty)) {
                return "Không thể thêm item " + itemId + " x " + itemQty + " vào hành trang.";
            }
        }
        catch (Throwable throwable) {
            return "Không thể nhận phần thưởng mã getitem.";
        }
        GiftCodeCustom.nativeSaveAndRefresh(object);
        return "Nhận quà thành công: +" + itemQty + " x item " + itemId + ".";
    }

    /* ================== Get Item Section End ================== */

    private static Object currentPlayer() {
        return GiftPlayerResolver.current();
    }

    private static Object inventory(Object object) throws Exception {
        Field field = object.getClass().getField("e");
        return field.get(object);
    }

    private static int itemId(Object object) throws Exception {
        return object.getClass().getField("cG").getInt(object);
    }

    private static int itemQty(Object object) throws Exception {
        return object.getClass().getField("xh").getInt(object);
    }

    private static int requiredSlots(Object object) throws Exception {
        int n2 = 0;
        for (Integer id : DRAGON_BALL_IDS) {
            if (!GiftCodeCustom.hasItem(object, id.intValue())) {
                ++n2;
            }
        }
        return n2;
    }

    private static boolean hasItem(Object object, int n2) throws Exception {
        Object object2 = GiftCodeCustom.inventory(object);
        if (object2 == null || !object2.getClass().isArray()) {
            return false;
        }
        int n3 = Array.getLength(object2);
        for (int i2 = 0; i2 < n3; ++i2) {
            Object object3 = Array.get(object2, i2);
            if (object3 == null || GiftCodeCustom.itemId(object3) != n2 || GiftCodeCustom.itemQty(object3) <= 0) continue;
            return true;
        }
        return false;
    }

    private static int freeSlots(Object object) throws Exception {
        Object object2 = GiftCodeCustom.inventory(object);
        if (object2 == null || !object2.getClass().isArray()) {
            return 0;
        }
        int n2 = 0;
        int n3 = Array.getLength(object2);
        for (int i2 = 0; i2 < n3; ++i2) {
            Object object3 = Array.get(object2, i2);
            if (object3 != null && GiftCodeCustom.itemId(object3) >= 0 && GiftCodeCustom.itemQty(object3) > 0) continue;
            ++n2;
        }
        return n2;
    }

    private static boolean addStack(Object object, int n2, int n3) throws Exception {
        Class<?> clazz = Class.forName("patch.DH23Chest");
        Method[] methodArray = clazz.getMethods();
        for (int i2 = 0; i2 < methodArray.length; ++i2) {
            Method method = methodArray[i2];
            if (!"addStack".equals(method.getName()) || method.getParameterTypes().length != 3) continue;
            Object object2 = method.invoke(null, object, new Integer(n2), new Integer(n3));
            return object2 instanceof Boolean && (Boolean)object2 != false;
        }
        return false;
    }

    private static void nativeSaveAndRefresh(Object object) {
        try {
            Class<?> clazz = Class.forName("a.a.H");
            Class<?> clazz2 = Class.forName("a.a.x");
            Method method = clazz2.getMethod("b", clazz, Boolean.TYPE);
            method.invoke(null, object, Boolean.TRUE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Method method = clazz.getMethod("a", new Class[0]);
            Object r2 = method.invoke(null, new Object[0]);
            if (r2 != null) {
                Method method2 = clazz.getMethod("fL", new Class[0]);
                method2.invoke(r2, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void addIntField(Object object, String string, int n2) {
        try {
            Field field = object.getClass().getField(string);
            int n3 = field.getInt(object);
            long l2 = (long)n3 + (long)n2;
            int n4 = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (l2 < 0L ? 0 : (int)l2);
            field.setInt(object, n4);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void addLongField(Object object, String string, long l2) {
        try {
            Field field = object.getClass().getField(string);
            long l3 = field.getLong(object);
            long l4 = l2 > 0L && l3 > Long.MAX_VALUE - l2 ? Long.MAX_VALUE : l3 + l2;
            if (l4 < 0L) {
                l4 = 0L;
            }
            field.setLong(object, l4);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean isValidCode(String string) {
        if (string == null) {
            return false;
        }
        String trimmed = string.trim().toLowerCase();
        int spaceIdx = trimmed.indexOf(' ');
        String codePart = spaceIdx < 0 ? trimmed : trimmed.substring(0, spaceIdx);
        String codeOnly = GiftCodeCustom.normalize(codePart);
        return CODE_GET.equals(codeOnly) || CODE_DRAGON.equals(codeOnly) || CODE_CS_DESTROY.equals(codeOnly) || CODE_CARROT.equals(codeOnly) || CODE_UPGRADE.equals(codeOnly) || CODE_POTARA.equals(codeOnly) || CODE_BOOK.equals(codeOnly) || CODE_GET_ITEM.equals(codeOnly);
    }
}
