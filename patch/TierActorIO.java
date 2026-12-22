/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.TierCupIdentity;

public final class TierActorIO {
    private TierActorIO() {
    }

    public static void initNative(c_0 c_02, long l2, long l3, int n2, int n3) {
        if (c_02 == null) {
            return;
        }
        try {
            long l4;
            long l5 = l4 = Math.max(1L, l2);
            long l6 = Math.max(1L, l3);
            int n4 = TierActorIO.clampInt(l4);
            int n5 = TierActorIO.clampInt(l5);
            int n6 = TierActorIO.clampInt(l6);
            int n7 = TierActorIO.getInt(c_02, "D", 0);
            if (n7 < 0 || n7 > 2) {
                n7 = 0;
            }
            TierActorIO.setInt(c_02, "bc", n4);
            TierActorIO.setInt(c_02, "bd", n5);
            TierActorIO.setInt(c_02, "bb", n6);
            TierActorIO.setInt(c_02, "be", n7);
            TierActorIO.setInt(c_02, "bf", 0);
            TierActorIO.setLong(c_02, "d", l4);
            TierActorIO.setLong(c_02, "e", l5);
            TierActorIO.setLong(c_02, "f", l6);
            TierActorIO.setLong(c_02, "g", 1000L);
            TierActorIO.setInt(c_02, "I", 0);
            TierActorIO.setLong(c_02, "c", l4);
            TierActorIO.setLong(c_02, "b", l5);
            TierActorIO.setInt(c_02, "ab", 0);
            long l7 = Math.max(l4, l6 * 100L);
            TierActorIO.setLong(c_02, "a", l7);
            TierActorIO.setLong(c_02, "i", l7);
            TierActorIO.invokeNoArg(c_02, "m");
            TierActorIO.setInt(c_02, "bc", n4);
            TierActorIO.setInt(c_02, "bd", n5);
            TierActorIO.setInt(c_02, "bb", n6);
            TierActorIO.setInt(c_02, "be", n7);
            TierActorIO.setInt(c_02, "bf", 0);
            TierActorIO.setLong(c_02, "c", l4);
            TierActorIO.setLong(c_02, "d", l4);
            TierActorIO.setLong(c_02, "t", l4);
            TierActorIO.setLong(c_02, "b", l5);
            TierActorIO.setLong(c_02, "e", l5);
            TierActorIO.setLong(c_02, "f", l6);
            TierActorIO.setInt(c_02, "bl", 100);
            TierActorIO.setInt(c_02, "B", n6);
            TierActorIO.setBoolean(c_02, "k", true);
            TierActorIO.setInt(c_02, "x", -1);
            TierActorIO.setInt(c_02, "p", n2);
            TierActorIO.setInt(c_02, "q", n3);
            TierActorIO.setInt(c_02, "as", n3);
            TierActorIO.setInt(c_02, "g", n2);
            TierActorIO.setInt(c_02, "h", n3);
            TierCupIdentity.ensureEquipment(c_02, n7);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setRenderX(c_0 c_02, int n2) {
        if (c_02 == null) {
            return;
        }
        try {
            TierActorIO.setInt(c_02, "g", n2);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void setRenderY(c_0 c_02, int n2) {
        if (c_02 == null) {
            return;
        }
        try {
            TierActorIO.setInt(c_02, "h", n2);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    private static int clampInt(long l2) {
        if (l2 < 1L) {
            return 1;
        }
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }

    private static Field field(Object object, String string, Class<?> clazz) throws Exception {
        for (Class<?> clazz2 = object.getClass(); clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            Field[] fieldArray = clazz2.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != clazz) continue;
                field.setAccessible(true);
                return field;
            }
        }
        throw new NoSuchFieldException(string + ":" + clazz.getName());
    }

    private static void setLong(Object object, String string, long l2) throws Exception {
        TierActorIO.field(object, string, Long.TYPE).setLong(object, l2);
    }

    private static void setInt(Object object, String string, int n2) throws Exception {
        TierActorIO.field(object, string, Integer.TYPE).setInt(object, n2);
    }

    private static void setBoolean(Object object, String string, boolean bl2) throws Exception {
        TierActorIO.field(object, string, Boolean.TYPE).setBoolean(object, bl2);
    }

    private static int getInt(Object object, String string, int n2) {
        try {
            return TierActorIO.field(object, string, Integer.TYPE).getInt(object);
        }
        catch (Throwable throwable) {
            return n2;
        }
    }

    private static void invokeNoArg(Object object, String string) {
        try {
            for (Class<?> clazz = object.getClass(); clazz != null; clazz = clazz.getSuperclass()) {
                Method[] methodArray = clazz.getDeclaredMethods();
                for (int i = 0; i < methodArray.length; ++i) {
                    Method method = methodArray[i];
                    if (!string.equals(method.getName()) || method.getParameterTypes().length != 0 || method.getReturnType() != Void.TYPE) continue;
                    method.setAccessible(true);
                    method.invoke(object, new Object[0]);
                    return;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

