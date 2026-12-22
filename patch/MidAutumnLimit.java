/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.MidAutumnBuff;
import patch.ServerGameClock;

public final class MidAutumnLimit {
    private MidAutumnLimit() {
    }

    private static Field field(Class clazz, String string, Class clazz2) throws Exception {
        Field[] fieldArray = clazz.getFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            if (!fieldArray[i].getName().equals(string) || fieldArray[i].getType() != clazz2) continue;
            return fieldArray[i];
        }
        throw new NoSuchFieldException(string);
    }

    private static int[] ints(Object object, String string) throws Exception {
        return (int[])MidAutumnLimit.field(object.getClass(), string, int[].class).get(object);
    }

    private static long[] longs(Object object, String string) throws Exception {
        return (long[])MidAutumnLimit.field(object.getClass(), string, long[].class).get(object);
    }

    private static boolean cake(int n2) {
        return n2 == 1308 || n2 == 1306 || n2 == 1307 || n2 == 465 || n2 == 466 || n2 == 472 || n2 == 473 || n2 == 1313;
    }

    public static boolean canUse(Object object, int n2) {
        if (object == null || !MidAutumnLimit.cake(n2)) {
            return true;
        }
        try {
            int[] nArray = MidAutumnLimit.ints(object, "cS");
            int[] nArray2 = MidAutumnLimit.ints(object, "cU");
            long[] lArray = MidAutumnLimit.longs(object, "p");
            long l2 = ServerGameClock.nowMillis();
            int n3 = 0;
            int n4 = nArray.length;
            if (nArray2.length < n4) {
                n4 = nArray2.length;
            }
            if (lArray.length < n4) {
                n4 = lArray.length;
            }
            for (int i = 0; i < n4; ++i) {
                long l3;
                int n5 = nArray[i];
                if (!MidAutumnLimit.cake(n5) || (l3 = lArray[i] + (long)nArray2[i]) <= l2) continue;
                if (n5 == n2) {
                    return true;
                }
                if (++n3 < 2) continue;
                return false;
            }
            return true;
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    public static void syncHud(Object object) {
        try {
            MidAutumnBuff.syncHud(object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            Class<?> clazz = Class.forName("a.a.H");
            if (object == null || !clazz.isInstance(object)) {
                return;
            }
            Class<?> clazz2 = Class.forName("a.a.x");
            Method method = clazz2.getMethod("b", clazz, Boolean.TYPE);
            method.invoke(null, object, Boolean.FALSE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

