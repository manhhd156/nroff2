/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Calendar;
import patch.GiftCodeClaimStore;
import patch.GiftPlayerResolver;
import patch.PlayerScope;
import patch.RubyCurrency;
import patch.ServerGameClock;

public final class GiftCodeBirthday {
    private static final String CLAIM_BASE = "giftcode_birthday_2026_v1";
    private static final long GOLD_REWARD = 50000000L;
    private static final int RUBY_REWARD = 500;

    private GiftCodeBirthday() {
    }

    public static String redeem() {
        if (GiftCodeBirthday.expired()) {
            return "M\u00e3 birthday \u0111\u00e3 h\u1ebft h\u1ea1n.";
        }
        String string = PlayerScope.key(CLAIM_BASE);
        if (GiftCodeBirthday.claimed(string)) {
            return "M\u00e3 birthday ch\u1ec9 \u0111\u01b0\u1ee3c s\u1eed d\u1ee5ng 1 l\u1ea7n.";
        }
        Object object = GiftPlayerResolver.current();
        if (object == null) {
            return "Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt hi\u1ec7n t\u1ea1i.";
        }
        try {
            GiftCodeBirthday.addLongField(object, "bS", 50000000L);
            GiftCodeBirthday.addIntField(object, "xw", 500);
        }
        catch (Throwable throwable) {
            return "Kh\u00f4ng th\u1ec3 c\u1ed9ng ph\u1ea7n th\u01b0\u1edfng birthday.";
        }
        try {
            RubyCurrency.commitObject(object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        GiftCodeBirthday.nativeSaveAndRefresh(object);
        GiftCodeBirthday.markClaimed(string);
        return "Nh\u1eadn m\u00e3 birthday th\u00e0nh c\u00f4ng: 500 h\u1ed3ng ng\u1ecdc v\u00e0 50 tri\u1ec7u v\u00e0ng.";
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
            return n4 > 30;
        }
        catch (Throwable throwable) {
            return true;
        }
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
        return l4 < 0L ? 0L : l4;
    }

    private static void addIntField(Object object, String string, int n2) throws Exception {
        Field field = object.getClass().getField(string);
        field.setInt(object, GiftCodeBirthday.safeAddInt(field.getInt(object), n2));
    }

    private static void addLongField(Object object, String string, long l2) throws Exception {
        Field field = object.getClass().getField(string);
        field.setLong(object, GiftCodeBirthday.safeAddLong(field.getLong(object), l2));
    }

    private static boolean claimed(String string) {
        try {
            byte[] byArray = GiftCodeClaimStore.a(string);
            return byArray != null && byArray.length > 0 && byArray[0] == 1;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void markClaimed(String string) {
        try {
            GiftCodeClaimStore.a(string, new byte[]{1});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void nativeSaveAndRefresh(Object object) {
        Method method;
        Method[] methodArray;
        Class<?> clazz;
        try {
            clazz = Class.forName("a.a.H");
            methodArray = Class.forName("a.a.x");
            method = methodArray.getMethod("b", clazz, Boolean.TYPE);
            method.invoke(null, object, Boolean.TRUE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            Object object2;
            clazz = Class.forName("a.a.r");
            methodArray = clazz.getMethods();
            method = null;
            for (int i = 0; i < methodArray.length; ++i) {
                Method method2 = methodArray[i];
                if (!"a".equals(method2.getName()) || method2.getParameterTypes().length != 0 || method2.getReturnType() != clazz) continue;
                method = method2;
                break;
            }
            if (method != null && (object2 = method.invoke(null, new Object[0])) != null) {
                clazz.getMethod("fL", new Class[0]).invoke(object2, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

