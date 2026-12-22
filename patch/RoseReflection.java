/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public final class RoseReflection {
    private static volatile boolean bypass;

    private RoseReflection() {
    }

    private static Field field(Class clazz, String string, Class clazz2) throws Exception {
        Field[] fieldArray = clazz.getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            Field field = fieldArray[i];
            if (!string.equals(field.getName()) || field.getType() != clazz2) continue;
            field.setAccessible(true);
            return field;
        }
        Class clazz3 = clazz.getSuperclass();
        if (clazz3 != null) {
            return RoseReflection.field(clazz3, string, clazz2);
        }
        throw new NoSuchFieldException(string + ":" + clazz2);
    }

    private static Method method(Class clazz, String string, Class[] classArray, boolean bl2) throws Exception {
        Method[] methodArray = clazz.getDeclaredMethods();
        for (int i = 0; i < methodArray.length; ++i) {
            Class<?>[] classArray2;
            Method method = methodArray[i];
            if (!string.equals(method.getName()) || Modifier.isStatic(method.getModifiers()) != bl2 || (classArray2 = method.getParameterTypes()).length != classArray.length) continue;
            boolean bl3 = true;
            for (int j = 0; j < classArray2.length; ++j) {
                if (classArray2[j] == classArray[j]) continue;
                bl3 = false;
                break;
            }
            if (!bl3) continue;
            method.setAccessible(true);
            return method;
        }
        throw new NoSuchMethodException(string);
    }

    private static Object roseBoss() throws Exception {
        Class<?> clazz = Class.forName("patch.BlackRoseBoss");
        return RoseReflection.field(clazz, "boundBoss", Class.forName("a.c")).get(null);
    }

    public static long hp(Object object) {
        try {
            if (object == null) {
                return 0L;
            }
            return RoseReflection.field(object.getClass(), "c", Long.TYPE).getLong(object);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    public static boolean bypassAttackLock(Object object) {
        if (!bypass || object == null) {
            return false;
        }
        try {
            return object == RoseReflection.roseBoss();
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void after(Object object, long l2) {
        try {
            long l3;
            if (object == null || l2 <= 0L) {
                return;
            }
            long l4 = RoseReflection.hp(object);
            long l5 = l2 - l4;
            if (l5 <= 0L) {
                return;
            }
            Class<?> clazz = Class.forName("a.a.r");
            Object object2 = RoseReflection.method(clazz, "a", new Class[0], true).invoke(null, new Object[0]);
            if (object2 == null) {
                return;
            }
            Class<?> clazz2 = Class.forName("a.a.H");
            Object object3 = RoseReflection.field(clazz, "b", clazz2).get(object2);
            if (object3 == null) {
                return;
            }
            Class<?> clazz3 = Class.forName("a.a.x");
            Method method = RoseReflection.method(clazz3, "c", new Class[]{clazz2, Long.TYPE}, true);
            Object object4 = method.invoke(null, object3, new Long(l5));
            long l6 = l3 = object4 instanceof Long ? (Long)object4 : 0L;
            if (l3 <= 0L) {
                return;
            }
            Object object5 = RoseReflection.roseBoss();
            if (object5 == null) {
                return;
            }
            Class<?> clazz4 = object5.getClass();
            Field field = RoseReflection.field(clazz4, "c", Long.TYPE);
            if (field.getLong(object5) <= 0L) {
                return;
            }
            int n2 = RoseReflection.field(clazz4, "y", Integer.TYPE).getInt(object5);
            Class<?> clazz5 = Class.forName("a.a.d");
            Method method2 = RoseReflection.method(clazz5, "a", new Class[]{Integer.TYPE, Long.TYPE, Boolean.TYPE}, true);
            boolean bl2 = bypass;
            try {
                bypass = true;
                Object object6 = method2.invoke(null, new Integer(n2), new Long(l3), Boolean.FALSE);
                if (Boolean.TRUE.equals(object6)) {
                    int n3 = RoseReflection.field(clazz4, "p", Integer.TYPE).getInt(object5);
                    int n4 = RoseReflection.field(clazz4, "q", Integer.TYPE).getInt(object5);
                    RoseReflection.method(clazz3, "w", new Class[]{Integer.TYPE, Integer.TYPE}, true).invoke(null, new Integer(n3), new Integer(n4));
                }
            }
            finally {
                bypass = bl2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

