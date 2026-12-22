/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.Calendar;
import patch.GiftCodeInput;
import patch.GiftPlayerResolver;
import patch.PlayerScope;
import patch.RubyCurrency;
import patch.ServerGameClock;

public final class GiftCodeSystem {
    private static final String CODE = "trungthu";
    private static final String CLAIM_KEY = "giftcode_trungthu_2026_v1";
    private static final int DRAGON_BALL_3_STAR = 16;

    private GiftCodeSystem() {
    }

    public static boolean tryHandle(int n2, int n3, int n4) {
        if (n2 != 39 || n3 != 5) {
            return false;
        }
        GiftCodeInput.open();
        return true;
    }

    public static String redeem(String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string.trim().toLowerCase();
        if (string2.length() == 0) {
            return "Vui l\u00f2ng nh\u1eadp m\u00e3 qu\u00e0 t\u1eb7ng.";
        }
        if (!CODE.equals(string2)) {
            return "M\u00e3 qu\u00e0 t\u1eb7ng kh\u00f4ng h\u1ee3p l\u1ec7.";
        }
        if (GiftCodeSystem.expired()) {
            return "M\u00e3 trungthu \u0111\u00e3 h\u1ebft h\u1ea1n.";
        }
        if (GiftCodeSystem.claimed()) {
            return "M\u00e3 trungthu ch\u1ec9 \u0111\u01b0\u1ee3c s\u1eed d\u1ee5ng 1 l\u1ea7n.";
        }
        Object object = GiftCodeSystem.currentPlayer();
        if (object == null) {
            return "Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt hi\u1ec7n t\u1ea1i.";
        }
        if (!GiftCodeSystem.canAddItem(object, 16)) {
            return "H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y. H\u00e3y ch\u1eeba \u00edt nh\u1ea5t 1 \u00f4 \u0111\u1ec3 nh\u1eadn Ng\u1ecdc R\u1ed3ng 3 sao.";
        }
        if (!GiftCodeSystem.addItem(object, 16, 1)) {
            return "Kh\u00f4ng th\u1ec3 th\u00eam Ng\u1ecdc R\u1ed3ng 3 sao v\u00e0o h\u00e0nh trang.";
        }
        int n2 = GiftCodeSystem.playerGem(object);
        GiftCodeSystem.setPlayerGem(object, GiftCodeSystem.safeAdd(n2, 200));
        GiftCodeSystem.addRuby(object, 200);
        RubyCurrency.commitObject(object);
        GiftCodeSystem.savePlayer();
        GiftCodeSystem.nativeSaveAndRefresh(object);
        GiftCodeSystem.markClaimed();
        return "Nh\u1eadn m\u00e3 trungthu th\u00e0nh c\u00f4ng: 200 ng\u1ecdc xanh, 200 h\u1ed3ng ng\u1ecdc v\u00e0 1 Ng\u1ecdc R\u1ed3ng 3 sao.";
    }

    private static int safeAdd(int n2, int n3) {
        long l2 = (long)n2 + (long)n3;
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (l2 < 0L) {
            return 0;
        }
        return (int)l2;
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

    private static boolean canAddItem(Object object, int n2) {
        try {
            Object object2 = GiftCodeSystem.inventory(object);
            if (object2 == null || !object2.getClass().isArray()) {
                return false;
            }
            int n3 = Array.getLength(object2);
            for (int i = 0; i < n3; ++i) {
                Object object3 = Array.get(object2, i);
                if (object3 == null) {
                    return true;
                }
                int n4 = GiftCodeSystem.itemId(object3);
                int n5 = GiftCodeSystem.itemQty(object3);
                if (n4 < 0 || n5 <= 0) {
                    return true;
                }
                if (n4 != n2 || n5 >= Integer.MAX_VALUE) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static boolean addItem(Object object, int n2, int n3) {
        try {
            Object object2;
            Object object3 = GiftCodeSystem.inventory(object);
            int n4 = Array.getLength(object3);
            int n5 = -1;
            for (int i = 0; i < n4; ++i) {
                object2 = Array.get(object3, i);
                if (object2 == null) {
                    if (n5 >= 0) continue;
                    n5 = i;
                    continue;
                }
                int n6 = GiftCodeSystem.itemId(object2);
                int n7 = GiftCodeSystem.itemQty(object2);
                if (n6 == n2 && n7 > 0) {
                    Field field = object2.getClass().getField("xh");
                    field.setInt(object2, GiftCodeSystem.safeAdd(n7, n3));
                    return true;
                }
                if (n6 >= 0 && n7 > 0 || n5 >= 0) continue;
                n5 = i;
            }
            if (n5 < 0) {
                return false;
            }
            Class<?> clazz = Class.forName("a.a.w");
            object2 = clazz.getMethod("b", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            Object object4 = ((Method)object2).invoke(null, n2, n3, -1, 0);
            if (object4 == null) {
                return false;
            }
            Array.set(object3, n5, object4);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void addRuby(Object object, int n2) {
        try {
            Field field = object.getClass().getField("xw");
            field.setInt(object, GiftCodeSystem.safeAdd(field.getInt(object), n2));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void nativeSaveAndRefresh(Object object) {
        Object object2;
        GenericDeclaration genericDeclaration;
        Class<?> clazz;
        try {
            clazz = Class.forName("a.a.H");
            genericDeclaration = Class.forName("a.a.x");
            object2 = genericDeclaration.getMethod("b", clazz, Boolean.TYPE);
            ((Method)object2).invoke(null, object, Boolean.TRUE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            Object object3;
            clazz = Class.forName("a.a.r");
            genericDeclaration = null;
            object2 = clazz.getMethods();
            for (int i = 0; i < ((Method[])object2).length; ++i) {
                Method method = object2[i];
                if (!"a".equals(method.getName()) || method.getParameterTypes().length != 0 || method.getReturnType() != clazz) continue;
                genericDeclaration = method;
                break;
            }
            if (genericDeclaration != null && (object3 = ((Method)genericDeclaration).invoke(null, new Object[0])) != null) {
                clazz.getMethod("fL", new Class[0]).invoke(object3, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean expired() {
        try {
            Calendar calendar = ServerGameClock.calendarVN();
            int n2 = calendar.get(1);
            int n3 = calendar.get(2);
            int n4 = calendar.get(5);
            if (n2 > 2026) {
                return true;
            }
            if (n2 < 2026) {
                return false;
            }
            if (n3 > 8) {
                return true;
            }
            if (n3 < 8) {
                return false;
            }
            return n4 > 27;
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static String key() {
        return PlayerScope.key(CLAIM_KEY);
    }

    private static boolean claimed() {
        try {
            byte[] byArray = GiftCodeSystem.rmsRead(GiftCodeSystem.key());
            return byArray != null && byArray.length > 0 && byArray[0] == 1;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void markClaimed() {
        try {
            GiftCodeSystem.rmsWrite(GiftCodeSystem.key(), new byte[]{1});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int playerGem(Object object) {
        try {
            return object.getClass().getField("xv").getInt(object);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static void setPlayerGem(Object object, int n2) {
        try {
            object.getClass().getField("xv").setInt(object, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void savePlayer() {
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Object object = clazz.getMethod("a", new Class[0]).invoke(null, new Object[0]);
            if (object != null) {
                clazz.getMethod("fL", new Class[0]).invoke(object, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static byte[] rmsRead(String string) {
        try {
            Class<?> clazz = Class.forName("patch.GiftCodeClaimStore");
            return (byte[])clazz.getMethod("a", String.class).invoke(null, string);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void rmsWrite(String string, byte[] byArray) {
        try {
            Class<?> clazz = Class.forName("patch.GiftCodeClaimStore");
            clazz.getMethod("a", String.class, byte[].class).invoke(null, string, byArray);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object currentPlayer() {
        return GiftPlayerResolver.current();
    }
}

