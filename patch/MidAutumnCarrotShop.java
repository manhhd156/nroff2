/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.RubyCurrency;

public final class MidAutumnCarrotShop {
    private static final int SHOP_CAKE = 38;
    private static final int SHOP_COSTUME = 39;
    private static final int CARROT_ID = 462;
    private static Image carrotCurrencyIcon;
    private static Image rubyCurrencyIcon;
    private static boolean pendingNativeBypass;

    private MidAutumnCarrotShop() {
    }

    public static int price(int n2) {
        switch (n2) {
            case 465: 
            case 466: 
            case 1203: 
            case 1204: {
                return 20;
            }
            case 472: 
            case 473: 
            case 1205: 
            case 1206: 
            case 1207: 
            case 1208: 
            case 1209: 
            case 1210: 
            case 1306: 
            case 1307: 
            case 1308: 
            case 1313: {
                return 30;
            }
            case 1211: 
            case 1316: {
                return 70;
            }
            case 1212: 
            case 1317: {
                return 130;
            }
            case 1213: 
            case 1701: {
                return 200;
            }
        }
        return 0;
    }

    public static int rubyPrice(int n2) {
        switch (n2) {
            case 463: {
                return 699;
            }
            case 464: {
                return 1299;
            }
            case 1041: {
                return 1299;
            }
            case 1042: {
                return 1299;
            }
            case 1043: {
                return 1399;
            }
            case 1684: {
                return 1499;
            }
            case 1698: {
                return 1399;
            }
            case 1700: {
                return 1499;
            }
        }
        return 0;
    }

    public static boolean handles(int n2, int n3) {
        if (n2 == 38 && MidAutumnCarrotShop.price(n3) > 0) {
            return true;
        }
        return n2 == 39 && MidAutumnCarrotShop.rubyPrice(n3) > 0;
    }

    private static int itemIdForRow(int n2) {
        switch (n2) {
            case 1203: {
                return 465;
            }
            case 1204: {
                return 466;
            }
            case 1205: {
                return 472;
            }
            case 1206: {
                return 473;
            }
            case 1207: {
                return 1306;
            }
            case 1208: {
                return 1307;
            }
            case 1209: {
                return 1308;
            }
            case 1210: {
                return 1313;
            }
            case 1211: {
                return 1316;
            }
            case 1212: {
                return 1317;
            }
            case 1213: {
                return 1701;
            }
        }
        return -1;
    }

    public static void patchShopRows(String[][] stringArray) {
        if (stringArray == null) {
            return;
        }
        for (String[] stringArray2 : stringArray) {
            if (stringArray2 == null || stringArray2.length < 7) continue;
            try {
                int n2 = Integer.parseInt(stringArray2[0]);
                int n3 = Integer.parseInt(stringArray2[2]);
                int n4 = 0;
                if (n2 >= 1203 && n2 <= 1213) {
                    int n5 = MidAutumnCarrotShop.itemIdForRow(n2);
                    if (n5 > 0) {
                        n3 = n5;
                    }
                    n4 = MidAutumnCarrotShop.price(n2);
                } else if ("65".equals(stringArray2[1])) {
                    n4 = MidAutumnCarrotShop.price(n3);
                }
                if (n4 <= 0) continue;
                stringArray2[1] = "65";
                stringArray2[2] = Integer.toString(n3);
                stringArray2[5] = "1";
                stringArray2[6] = Integer.toString(n4);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static Object[] inventory(Object object) throws Exception {
        if (object == null) {
            return null;
        }
        Object object2 = object.getClass().getField("e").get(object);
        return object2 instanceof Object[] ? (Object[])object2 : null;
    }

    private static boolean empty(Object object) throws Exception {
        if (object == null) {
            return true;
        }
        return (Boolean)object.getClass().getMethod("av", new Class[0]).invoke(object, new Object[0]);
    }

    private static int itemId(Object object) throws Exception {
        return object.getClass().getField("cG").getInt(object);
    }

    private static int quantity(Object object) throws Exception {
        return object.getClass().getField("xh").getInt(object);
    }

    private static void setQuantity(Object object, int n2) throws Exception {
        object.getClass().getField("xh").setInt(object, n2);
    }

    private static void clear(Object object) throws Exception {
        object.getClass().getMethod("clear", new Class[0]).invoke(object, new Object[0]);
    }

    private static int countItem(Object object, int n2) {
        try {
            Object[] objectArray = MidAutumnCarrotShop.inventory(object);
            if (objectArray == null) {
                return 0;
            }
            long l2 = 0L;
            for (Object object2 : objectArray) {
                int n3;
                if (MidAutumnCarrotShop.empty(object2) || MidAutumnCarrotShop.itemId(object2) != n2 || (n3 = MidAutumnCarrotShop.quantity(object2)) <= 0 || (l2 += (long)n3) < Integer.MAX_VALUE) continue;
                return Integer.MAX_VALUE;
            }
            return (int)l2;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static void consumeN(Object object, int n2, int n3) {
        if (n3 <= 0) {
            return;
        }
        try {
            Object[] objectArray = MidAutumnCarrotShop.inventory(object);
            if (objectArray == null) {
                return;
            }
            int n4 = n3;
            for (Object object2 : objectArray) {
                if (n4 > 0) {
                    int n5;
                    if (MidAutumnCarrotShop.empty(object2) || MidAutumnCarrotShop.itemId(object2) != n2 || (n5 = MidAutumnCarrotShop.quantity(object2)) <= 0) continue;
                    int n6 = Math.min(n5, n4);
                    n4 -= n6;
                    MidAutumnCarrotShop.setQuantity(object2, n5 -= n6);
                    if (n5 > 0) continue;
                    MidAutumnCarrotShop.clear(object2);
                    continue;
                }
                break;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void message(String string) {
        try {
            Class<?> clazz = Class.forName("a.a.E");
            clazz.getMethod("B", String.class).invoke(null, string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int intField(Object object, String string) {
        try {
            return object == null ? 0 : object.getClass().getField(string).getInt(object);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static void setIntField(Object object, String string, int n2) {
        try {
            if (object != null) {
                object.getClass().getField(string).setInt(object, n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void syncRuby(int n2) {
        try {
            Class<?> clazz = Class.forName("a.c");
            Object object = clazz.getMethod("a", new Class[0]).invoke(null, new Object[0]);
            if (object != null) {
                clazz.getField("V").setInt(object, n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean check(Object object, int n2) {
        pendingNativeBypass = false;
        int n3 = MidAutumnCarrotShop.rubyPrice(n2);
        if (n3 > 0) {
            int n4 = MidAutumnCarrotShop.intField(object, "xw");
            if (n4 < n3) {
                MidAutumnCarrotShop.message("C\u1ea7n " + n3 + " H\u1ed3ng ng\u1ecdc \u0111\u1ec3 mua v\u1eadt ph\u1ea9m n\u00e0y (\u0111ang c\u00f3 " + n4 + ")");
                return false;
            }
            pendingNativeBypass = true;
            return true;
        }
        int n5 = MidAutumnCarrotShop.price(n2);
        if (n5 <= 0) {
            return true;
        }
        int n6 = MidAutumnCarrotShop.countItem(object, 462);
        if (n6 < n5) {
            MidAutumnCarrotShop.message("C\u1ea7n " + n5 + " C\u1ee7 c\u00e0 r\u1ed1t \u0111\u1ec3 \u0111\u1ed5i v\u1eadt ph\u1ea9m n\u00e0y (\u0111ang c\u00f3 " + n6 + ")");
            return false;
        }
        pendingNativeBypass = true;
        return true;
    }

    public static boolean takeNativePaymentBypass() {
        if (!pendingNativeBypass) {
            return false;
        }
        pendingNativeBypass = false;
        return true;
    }

    public static void consume(Object object, int n2) {
        int n3 = MidAutumnCarrotShop.rubyPrice(n2);
        if (n3 > 0) {
            int n4 = MidAutumnCarrotShop.intField(object, "xw");
            int n5 = n4 - n3;
            if (n5 < 0) {
                n5 = 0;
            }
            MidAutumnCarrotShop.setIntField(object, "xw", n5);
            MidAutumnCarrotShop.syncRuby(n5);
            return;
        }
        int n6 = MidAutumnCarrotShop.price(n2);
        if (n6 > 0) {
            MidAutumnCarrotShop.consumeN(object, 462, n6);
        }
    }

    private static int previewItemId(Object object) {
        try {
            if (object == null) {
                return -1;
            }
            Object object2 = object.getClass().getField("a").get(object);
            if (object2 == null) {
                return -1;
            }
            return object2.getClass().getField("aj").getShort(object2) & 0xFFFF;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static boolean isCarrotShopItem(Object object) {
        return MidAutumnCarrotShop.price(MidAutumnCarrotShop.previewItemId(object)) > 0;
    }

    private static int currentShopId() {
        try {
            Class<?> clazz = Class.forName("a.a.O");
            Field field = clazz.getDeclaredField("zs");
            field.setAccessible(true);
            return field.getInt(null);
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static boolean isRubyCostume(Object object) {
        int n2 = MidAutumnCarrotShop.previewItemId(object);
        return MidAutumnCarrotShop.currentShopId() == 39 && MidAutumnCarrotShop.rubyPrice(n2) > 0;
    }

    private static Image staticImage(String string) {
        try {
            Class<?> clazz = Class.forName("a.aa");
            Field field = clazz.getDeclaredField(string);
            field.setAccessible(true);
            return (Image)field.get(null);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static Image normalGemIcon() {
        return MidAutumnCarrotShop.staticImage("ai");
    }

    private static Image rubyIcon() {
        if (rubyCurrencyIcon != null) {
            return rubyCurrencyIcon;
        }
        try {
            rubyCurrencyIcon = Image.createImage((String)"/ruby_currency.png");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return rubyCurrencyIcon != null ? rubyCurrencyIcon : MidAutumnCarrotShop.normalGemIcon();
    }

    private static Image carrotIcon() {
        if (carrotCurrencyIcon != null) {
            return carrotCurrencyIcon;
        }
        try {
            carrotCurrencyIcon = Image.createImage((String)"/carrot_currency.png");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return carrotCurrencyIcon;
    }

    public static Image currencyIcon(Object object) {
        if (MidAutumnCarrotShop.isRubyCostume(object)) {
            return MidAutumnCarrotShop.rubyIcon();
        }
        if (!MidAutumnCarrotShop.isCarrotShopItem(object)) {
            return MidAutumnCarrotShop.normalGemIcon();
        }
        Image image = MidAutumnCarrotShop.carrotIcon();
        return image != null ? image : MidAutumnCarrotShop.normalGemIcon();
    }

    private static int amountField(Object object, String string) {
        try {
            if (object == null) {
                return 0;
            }
            return object.getClass().getField(string).getInt(object);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static int normalGemAmount(Object object) {
        return MidAutumnCarrotShop.amountField(object, "U");
    }

    private static int rubyAmount(Object object) {
        return RubyCurrency.amount();
    }

    private static Object currentPlayer() {
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Object object = clazz.getMethod("a", new Class[0]).invoke(null, new Object[0]);
            if (object == null) {
                return null;
            }
            return clazz.getField("b").get(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static String buyLabel(Object object, String string) {
        if (MidAutumnCarrotShop.isRubyCostume(object)) {
            return "Mua b\u1eb1ng H\u1ed3ng ng\u1ecdc";
        }
        if (MidAutumnCarrotShop.isCarrotShopItem(object)) {
            return "\u0110\u1ed5i b\u1eb1ng C\u1ee7 c\u00e0 r\u1ed1t";
        }
        return string;
    }

    public static int displayCurrencyAmount(Object object, Object object2) {
        if (MidAutumnCarrotShop.isRubyCostume(object2)) {
            return MidAutumnCarrotShop.rubyAmount(object);
        }
        if (!MidAutumnCarrotShop.isCarrotShopItem(object2)) {
            return MidAutumnCarrotShop.normalGemAmount(object);
        }
        return MidAutumnCarrotShop.countItem(MidAutumnCarrotShop.currentPlayer(), 462);
    }
}

