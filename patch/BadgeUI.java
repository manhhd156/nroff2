/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.aE;
import a.ab;
import a.bl_0;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BadgeActionRefresh;
import patch.BadgeSystem;
import patch.MidAutumnCarrotShop;

public final class BadgeUI {
    private static Object lastPlayer;
    private static Object lastMatrix;
    private static Object ownedSource;
    private static Field shopMatrixField;
    private static Method playerMethod;
    private static Field screenField;
    private static Field tabField;

    private BadgeUI() {
    }

    public static int rowKey(Object object) {
        int n2 = BadgeUI.itemId(object);
        boolean bl2 = BadgeUI.isOwnedCurrentTab();
        switch (n2) {
            case 1286: {
                return bl2 ? 762 : 750;
            }
            case 1287: {
                return bl2 ? 763 : 751;
            }
            case 1289: {
                return bl2 ? 764 : 752;
            }
            case 1290: {
                return bl2 ? 765 : 753;
            }
            case 1291: {
                return bl2 ? 766 : 754;
            }
            case 1292: {
                return bl2 ? 767 : 755;
            }
            case 1293: {
                return bl2 ? 768 : 756;
            }
            case 1294: {
                return bl2 ? 769 : 757;
            }
            case 1295: {
                return bl2 ? 770 : 758;
            }
            case 1296: {
                return bl2 ? 771 : 759;
            }
            case 1299: {
                return bl2 ? 772 : 760;
            }
            case 1300: {
                return bl2 ? 773 : 761;
            }
            case 1392: {
                return bl2 ? 948 : 901;
            }
            case 1393: {
                return bl2 ? 949 : 902;
            }
            case 1394: {
                return bl2 ? 950 : 903;
            }
            case 1457: {
                return bl2 ? 951 : 904;
            }
            case 1514: {
                return bl2 ? 952 : 905;
            }
            case 1790: {
                return bl2 ? 956 : 955;
            }
            case 1297: {
                return bl2 ? 998 : 997;
            }
        }
        return -1;
    }

    public static String buyLabel(Object object, String string) {
        if (BadgeUI.effectByItem(BadgeUI.itemId(object)) >= 0) {
            try {
                return BadgeSystem.buyLabel(string, object);
            }
            catch (Throwable throwable) {
                return BadgeUI.isOwnedCurrentTab() ? "S\u1eed d\u1ee5ng" : "Xem ti\u1ebfn \u0111\u1ed9";
            }
        }
        String string2 = string;
        try {
            string2 = MidAutumnCarrotShop.buyLabel(object, string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return string2;
    }

    public static int displayCurrencyAmount(Object object, Object object2) {
        if (BadgeUI.effectByItem(BadgeUI.itemId(object2)) >= 0) {
            return 0;
        }
        int n2 = 0;
        try {
            n2 = MidAutumnCarrotShop.displayCurrencyAmount(object, object2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n2;
    }

    public static boolean prepareBadgeAction(O o, ab ab2, aE aE2) {
        int n2 = BadgeUI.effectByItem(BadgeUI.itemId(ab2));
        if (n2 < 0 || o == null || ab2 == null || aE2 == null) {
            return false;
        }
        try {
            String string = BadgeUI.isOwnedCurrentTab() ? "S\u1eed d\u1ee5ng" : "Xem ti\u1ebfn \u0111\u1ed9";
            String string2 = BadgeSystem.buyLabel(string, ab2);
            if (string2 == null || string2.length() == 0) {
                string2 = string;
            }
            o.b(new bl_0(string2, aE2, 3000, ab2));
            return true;
        }
        catch (Throwable throwable) {
            try {
                o.b(new bl_0(BadgeUI.isOwnedCurrentTab() ? "S\u1eed d\u1ee5ng" : "Xem ti\u1ebfn \u0111\u1ed9", aE2, 3000, ab2));
                return true;
            }
            catch (Throwable throwable2) {
                return false;
            }
        }
    }

    public static boolean handleAction(int n2, Object object) {
        if (BadgeUI.effectByItem(BadgeUI.itemId(object)) < 0) {
            return false;
        }
        if (n2 != 3000 && n2 != 3001 && n2 != 3004 && n2 != 3005 && n2 != 30001 && n2 != 30002 && n2 != 30003 && n2 != 10015 && n2 != 10016 && n2 != 10017) {
            return false;
        }
        try {
            BadgeActionRefresh.handleTitleShopAction(object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static void tick() {
        try {
            BadgeUI.filterOwnedTab();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean isOwnedCurrentTab() {
        try {
            return BadgeUI.currentTab() == 1;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int currentTab() throws Exception {
        Object object;
        if (screenField == null) {
            object = Class.forName("a.ai");
            Field[] fieldArray = ((Class)object).getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                if (!"a".equals(fieldArray[i].getName()) || !"a.aa".equals(fieldArray[i].getType().getName())) continue;
                fieldArray[i].setAccessible(true);
                screenField = fieldArray[i];
                break;
            }
        }
        if (screenField == null) {
            return -1;
        }
        object = screenField.get(null);
        if (object == null) {
            return -1;
        }
        if (tabField == null || tabField.getDeclaringClass() != object.getClass()) {
            tabField = object.getClass().getDeclaredField("hY");
            tabField.setAccessible(true);
        }
        return ((Number)tabField.get(object)).intValue();
    }

    private static void filterOwnedTab() throws Exception {
        Object object = BadgeUI.player();
        if (object == null) {
            return;
        }
        Field field = BadgeUI.shopMatrixField(object.getClass());
        if (field == null) {
            return;
        }
        Object object2 = field.get(object);
        if (object2 == null || !object2.getClass().isArray()) {
            return;
        }
        int n2 = Array.getLength(object2);
        if (n2 < 2) {
            return;
        }
        Object object3 = Array.get(object2, 0);
        Object object4 = Array.get(object2, 1);
        if (object3 == null || object4 == null || !object3.getClass().isArray() || !object4.getClass().isArray()) {
            return;
        }
        if (BadgeUI.countBadges(object3) < 5) {
            if (object2 != lastMatrix) {
                lastPlayer = null;
                lastMatrix = null;
                ownedSource = null;
            }
            return;
        }
        if (object != lastPlayer || object2 != lastMatrix || ownedSource == null) {
            lastPlayer = object;
            lastMatrix = object2;
            ownedSource = BadgeUI.cloneArray(object4);
        }
        Object object5 = BadgeUI.filteredOwnedArray(ownedSource);
        Object object6 = Array.get(object2, 1);
        if (!BadgeUI.sameRows(object6, object5)) {
            Array.set(object2, 1, object5);
        }
    }

    private static Object player() throws Exception {
        if (playerMethod == null) {
            Class<?> clazz = Class.forName("a.c");
            playerMethod = clazz.getDeclaredMethod("a", new Class[0]);
            playerMethod.setAccessible(true);
        }
        return playerMethod.invoke(null, new Object[0]);
    }

    private static Field shopMatrixField(Class<?> clazz) {
        if (shopMatrixField != null) {
            return shopMatrixField;
        }
        try {
            Field[] fieldArray = clazz.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Class<?> clazz2;
                Field field = fieldArray[i];
                Class<?> clazz3 = field.getType();
                if (!clazz3.isArray() || clazz3.getComponentType() == null || !clazz3.getComponentType().isArray() || (clazz2 = clazz3.getComponentType().getComponentType()) == null || !"a.ab".equals(clazz2.getName())) continue;
                field.setAccessible(true);
                shopMatrixField = field;
                return field;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static int countBadges(Object object) {
        int n2 = Array.getLength(object);
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            if (BadgeUI.effectByItem(BadgeUI.itemId(Array.get(object, i))) < 0) continue;
            ++n3;
        }
        return n3;
    }

    private static Object cloneArray(Object object) {
        int n2 = Array.getLength(object);
        Object object2 = Array.newInstance(object.getClass().getComponentType(), n2);
        System.arraycopy(object, 0, object2, 0, n2);
        return object2;
    }

    private static Object filteredOwnedArray(Object object) {
        int n2;
        int n3 = Array.getLength(object);
        int n4 = 0;
        for (int i = 0; i < n3; ++i) {
            Object object2 = Array.get(object, i);
            n2 = BadgeUI.effectByItem(BadgeUI.itemId(object2));
            if (n2 >= 0 && !BadgeSystem.isOwned(n2)) continue;
            ++n4;
        }
        Object object3 = Array.newInstance(object.getClass().getComponentType(), n4);
        int n5 = 0;
        for (n2 = 0; n2 < n3; ++n2) {
            Object object4 = Array.get(object, n2);
            int n6 = BadgeUI.effectByItem(BadgeUI.itemId(object4));
            if (n6 >= 0 && !BadgeSystem.isOwned(n6)) continue;
            Array.set(object3, n5++, object4);
        }
        return object3;
    }

    private static boolean sameRows(Object object, Object object2) {
        int n2;
        if (object == object2) {
            return true;
        }
        if (object == null || object2 == null) {
            return false;
        }
        int n3 = Array.getLength(object);
        if (n3 != (n2 = Array.getLength(object2))) {
            return false;
        }
        for (int i = 0; i < n3; ++i) {
            if (Array.get(object, i) == Array.get(object2, i)) continue;
            return false;
        }
        return true;
    }

    private static int itemId(Object object) {
        if (object == null) {
            return -1;
        }
        try {
            Field[] fieldArray = object.getClass().getDeclaredFields();
            Object object2 = null;
            for (int i = 0; i < fieldArray.length; ++i) {
                if (!"a.bK".equals(fieldArray[i].getType().getName())) continue;
                fieldArray[i].setAccessible(true);
                object2 = fieldArray[i].get(object);
                break;
            }
            if (object2 == null) {
                return -1;
            }
            Field field = object2.getClass().getDeclaredField("aj");
            field.setAccessible(true);
            return ((Number)field.get(object2)).intValue();
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static int effectByItem(int n2) {
        switch (n2) {
            case 1286: {
                return 215;
            }
            case 1287: {
                return 216;
            }
            case 1289: {
                return 218;
            }
            case 1290: {
                return 219;
            }
            case 1291: {
                return 220;
            }
            case 1292: {
                return 221;
            }
            case 1293: {
                return 222;
            }
            case 1294: {
                return 223;
            }
            case 1295: {
                return 224;
            }
            case 1296: {
                return 225;
            }
            case 1297: {
                return 226;
            }
            case 1299: {
                return 228;
            }
            case 1300: {
                return 229;
            }
            case 1392: {
                return 240;
            }
            case 1393: {
                return 242;
            }
            case 1394: {
                return 243;
            }
            case 1457: {
                return 247;
            }
            case 1514: {
                return 253;
            }
            case 1790: {
                return 256;
            }
        }
        return -1;
    }
}

