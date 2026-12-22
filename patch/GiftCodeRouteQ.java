/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.h_0;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.Calendar;
import patch.GiftCodeClaimStore;
import patch.GiftCodeSystem;
import patch.GiftPlayerResolver;
import patch.PlayerScope;
import patch.ServerGameClock;

public final class GiftCodeRouteQ {
    private static final String CODE2 = "trungthu2";
    private static final String KEY2 = "giftcode_trungthu2_2026_v1";
    private static final String GOLD_FIX_KEY = "giftcode_trungthu2_goldfix_2026_v1";
    private static final int PRIVATE_TICKET = 1787;
    private static final long GOLD_REWARD = 200000000L;
    private static final int GEM_REWARD = 1000;
    private static final int TICKET_REWARD = 3;

    private GiftCodeRouteQ() {
    }

    public static String redeem(String string) {
        String string2 = GiftCodeRouteQ.normalize(string);
        if ("jackpot".equals(string2)) {
            return GiftCodeRouteQ.redeemJackpot();
        }
        if (!CODE2.equals(string2)) {
            return GiftCodeSystem.redeem(string);
        }
        if (GiftCodeRouteQ.expired()) {
            return "M\u00e3 trungthu2 \u0111\u00e3 h\u1ebft h\u1ea1n.";
        }
        Object object = GiftCodeRouteQ.currentPlayer();
        if (object == null) {
            return "Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt hi\u1ec7n t\u1ea1i.";
        }
        if (GiftCodeRouteQ.claimed()) {
            if (!GiftCodeRouteQ.goldFixed()) {
                GiftCodeRouteQ.repairWrongXu(object);
                GiftCodeRouteQ.addLongField(object, "bS", 200000000L);
                GiftCodeRouteQ.nativeSaveAndRefresh(object);
                GiftCodeRouteQ.markGoldFixed();
                return "\u0110\u00e3 b\u1ed5 sung 200 tri\u1ec7u v\u00e0ng c\u00f2n thi\u1ebfu c\u1ee7a m\u00e3 trungthu2.";
            }
            return "M\u00e3 trungthu2 ch\u1ec9 \u0111\u01b0\u1ee3c s\u1eed d\u1ee5ng 1 l\u1ea7n.";
        }
        if (!GiftCodeRouteQ.canAddItem(object, 1787)) {
            return "H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y. H\u00e3y ch\u1eeba \u00edt nh\u1ea5t 1 \u00f4 \u0111\u1ec3 nh\u1eadn 3 V\u00e9 ri\u00eang t\u01b0.";
        }
        if (!GiftCodeRouteQ.addItem(object, 1787, 3)) {
            return "Kh\u00f4ng th\u1ec3 th\u00eam V\u00e9 ri\u00eang t\u01b0 v\u00e0o h\u00e0nh trang.";
        }
        GiftCodeRouteQ.addLongField(object, "bS", 200000000L);
        GiftCodeRouteQ.addIntField(object, "xv", 1000);
        GiftCodeRouteQ.nativeSaveAndRefresh(object);
        GiftCodeRouteQ.markClaimed();
        GiftCodeRouteQ.markGoldFixed();
        return "Nh\u1eadn m\u00e3 trungthu2 th\u00e0nh c\u00f4ng: 200 tri\u1ec7u v\u00e0ng, 1000 ng\u1ecdc v\u00e0 3 V\u00e9 ri\u00eang t\u01b0.";
    }

    private static String normalize(String string) {
        if (string == null) {
            return "";
        }
        string = string.toLowerCase();
        StringBuffer stringBuffer = new StringBuffer(string.length());
        for (int i = 0; i < string.length(); ++i) {
            char c2 = string.charAt(i);
            if ((c2 < 'a' || c2 > 'z') && (c2 < '0' || c2 > '9')) continue;
            stringBuffer.append(c2);
        }
        return stringBuffer.toString();
    }

    private static int safeAddInt(int n2, int n3) {
        long l2 = (long)n2 + (long)n3;
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (l2 < 0L) {
            return 0;
        }
        return (int)l2;
    }

    private static long safeAddLong(long l2, long l3) {
        if (l3 > 0L && l2 > Long.MAX_VALUE - l3) {
            return Long.MAX_VALUE;
        }
        long l4 = l2 + l3;
        if (l4 < 0L) {
            return 0L;
        }
        return l4;
    }

    private static Object inventory(Object object) throws Exception {
        return object.getClass().getField("e").get(object);
    }

    private static int itemId(Object object) throws Exception {
        return object.getClass().getField("cG").getInt(object);
    }

    private static int itemQty(Object object) throws Exception {
        return object.getClass().getField("xh").getInt(object);
    }

    private static boolean canAddItem(Object object, int n2) {
        try {
            Object object2 = GiftCodeRouteQ.inventory(object);
            if (object2 == null || !object2.getClass().isArray()) {
                return false;
            }
            int n3 = Array.getLength(object2);
            for (int i = 0; i < n3; ++i) {
                Object object3 = Array.get(object2, i);
                if (object3 == null) {
                    return true;
                }
                int n4 = GiftCodeRouteQ.itemId(object3);
                int n5 = GiftCodeRouteQ.itemQty(object3);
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
            Object object3 = GiftCodeRouteQ.inventory(object);
            int n4 = Array.getLength(object3);
            int n5 = -1;
            for (int i = 0; i < n4; ++i) {
                object2 = Array.get(object3, i);
                if (object2 == null) {
                    if (n5 >= 0) continue;
                    n5 = i;
                    continue;
                }
                int n6 = GiftCodeRouteQ.itemId(object2);
                int n7 = GiftCodeRouteQ.itemQty(object2);
                if (n6 == n2 && n7 > 0) {
                    Field field = object2.getClass().getField("xh");
                    field.setInt(object2, GiftCodeRouteQ.safeAddInt(n7, n3));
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

    private static void addIntField(Object object, String string, int n2) {
        try {
            Field field = object.getClass().getField(string);
            field.setInt(object, GiftCodeRouteQ.safeAddInt(field.getInt(object), n2));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void addLongField(Object object, String string, long l2) {
        try {
            Field field = object.getClass().getField(string);
            field.setLong(object, GiftCodeRouteQ.safeAddLong(field.getLong(object), l2));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void repairWrongXu(Object object) {
        try {
            Field field = object.getClass().getField("xu");
            int n2 = field.getInt(object);
            if (n2 >= 200000000) {
                field.setInt(object, n2 - 200000000);
            }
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
            object2 = ((Class)genericDeclaration).getMethod("b", clazz, Boolean.TYPE);
            ((Method)object2).invoke(null, object, Boolean.TRUE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            clazz = Class.forName("a.a.r");
            genericDeclaration = clazz.getMethod("a", new Class[0]);
            object2 = ((Method)genericDeclaration).invoke(null, new Object[0]);
            if (object2 != null) {
                Method method = clazz.getMethod("fL", new Class[0]);
                method.invoke(object2, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static String key() {
        return PlayerScope.key(KEY2);
    }

    private static String goldFixKey() {
        return PlayerScope.key(GOLD_FIX_KEY);
    }

    private static boolean hasFlag(String string) {
        try {
            byte[] byArray = GiftCodeClaimStore.a(string);
            return byArray != null && byArray.length > 0 && byArray[0] == 1;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void setFlag(String string) {
        try {
            GiftCodeClaimStore.a(string, new byte[]{1});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean claimed() {
        return GiftCodeRouteQ.hasFlag(GiftCodeRouteQ.key());
    }

    private static void markClaimed() {
        GiftCodeRouteQ.setFlag(GiftCodeRouteQ.key());
    }

    private static boolean goldFixed() {
        return GiftCodeRouteQ.hasFlag(GiftCodeRouteQ.goldFixKey());
    }

    private static void markGoldFixed() {
        GiftCodeRouteQ.setFlag(GiftCodeRouteQ.goldFixKey());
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

    private static Object currentPlayer() {
        return GiftPlayerResolver.current();
    }

    private static String jackpotKey() {
        return PlayerScope.key("giftcode_jackpot_2026_v1");
    }

    private static boolean jackpotClaimed() {
        return GiftCodeRouteQ.hasFlag(GiftCodeRouteQ.jackpotKey());
    }

    private static void markJackpotClaimed() {
        GiftCodeRouteQ.setFlag(GiftCodeRouteQ.jackpotKey());
    }

    private static String redeemJackpot() {
        if (GiftCodeRouteQ.jackpotClaimed()) {
            return "M\u00e3 jackpot ch\u1ec9 \u0111\u01b0\u1ee3c s\u1eed d\u1ee5ng 1 l\u1ea7n.";
        }
        if (!h_0.jackpotEligible()) {
            return "B\u1ea1n ch\u01b0a \u0111\u1ee7 \u0111i\u1ec1u ki\u1ec7n nh\u1eadn jackpot: c\u1ea7n th\u1eafng Mini game 3 l\u1ea7n, c\u01b0\u1ee3c \u0111\u1ee7 20 t\u1ef7 v\u00e0ng v\u00e0 100.000 ng\u1ecdc.";
        }
        Object object = GiftCodeRouteQ.currentPlayer();
        if (object == null) {
            return "Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt hi\u1ec7n t\u1ea1i.";
        }
        if (!GiftCodeRouteQ.canAddItem(object, 2000)) {
            return "H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y. H\u00e3y ch\u1eeba \u00edt nh\u1ea5t 1 \u00f4 \u0111\u1ec3 nh\u1eadn Capsule H\u1ee7y Di\u1ec7t.";
        }
        if (!GiftCodeRouteQ.addItem(object, 2000, 5)) {
            return "Kh\u00f4ng th\u1ec3 th\u00eam Capsule H\u1ee7y Di\u1ec7t v\u00e0o h\u00e0nh trang.";
        }
        GiftCodeRouteQ.nativeSaveAndRefresh(object);
        GiftCodeRouteQ.markJackpotClaimed();
        return "Nh\u1eadn m\u00e3 jackpot th\u00e0nh c\u00f4ng: 5 Capsule H\u1ee7y Di\u1ec7t.";
    }
}

