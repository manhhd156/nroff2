/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import patch.KKRTierCup;

public final class TierCupNativeRuntime {
    private TierCupNativeRuntime() {
    }

    public static void syncKiHud(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            long l2;
            long l3 = Math.max(0L, TierCupNativeRuntime.getLong(c_02, "b", 0L));
            long l4 = Math.max(1L, TierCupNativeRuntime.getLong(c_02, "e", 1L));
            long l5 = l2 = l3 >= l4 ? 100L : l3 * 100L / l4;
            if (l2 < 0L) {
                l2 = 0L;
            }
            if (l2 > 100L) {
                l2 = 100L;
            }
            TierCupNativeRuntime.setInt(c_02, "bl", (int)l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean owns(c_0 c_02) {
        try {
            return c_02 != null && KKRTierCup.isTournamentActor(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static Field f(Object object, String string, Class<?> clazz) throws Exception {
        for (Class<?> clazz2 = object.getClass(); clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            Field[] fieldArray = clazz2.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != clazz) continue;
                field.setAccessible(true);
                return field;
            }
        }
        throw new NoSuchFieldException(string);
    }

    private static long getLong(Object object, String string, long l2) {
        try {
            return TierCupNativeRuntime.f(object, string, Long.TYPE).getLong(object);
        }
        catch (Throwable throwable) {
            return l2;
        }
    }

    private static void setInt(Object object, String string, int n2) {
        try {
            TierCupNativeRuntime.f(object, string, Integer.TYPE).setInt(object, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

