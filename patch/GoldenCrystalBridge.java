/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class GoldenCrystalBridge {
    private static final int ITEM_ID = 2082;

    private GoldenCrystalBridge() {
    }

    private static int id(Object object) {
        if (object == null) {
            return -1;
        }
        try {
            Field field = object.getClass().getField("cG");
            return field.getInt(object);
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static int nativeJ(String string, Object object) {
        if (object == null) {
            return 0;
        }
        try {
            Class<?> clazz = Class.forName("a.a.j");
            Method[] methodArray = clazz.getDeclaredMethods();
            for (int i = 0; i < methodArray.length; ++i) {
                Class<?>[] classArray;
                Method method = methodArray[i];
                if (!method.getName().equals(string) || (classArray = method.getParameterTypes()).length != 1 || !classArray[0].isInstance(object)) continue;
                method.setAccessible(true);
                Object object2 = method.invoke(null, object);
                return (Integer)object2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return 0;
    }

    private static int rand16() {
        try {
            Class<?> clazz = Class.forName("a.a.h");
            Method method = clazz.getMethod("w", Integer.TYPE);
            Object object = method.invoke(null, 16);
            int n2 = (Integer)object;
            if (n2 < 0) {
                n2 = -n2;
            }
            return n2 % 16;
        }
        catch (Throwable throwable) {
            long l2 = System.currentTimeMillis();
            if (l2 < 0L) {
                l2 = -l2;
            }
            return (int)(l2 % 16L);
        }
    }

    public static int optionIdForCombine(Object object) {
        if (GoldenCrystalBridge.id(object) == 2082) {
            return 100;
        }
        return GoldenCrystalBridge.nativeJ("c", object);
    }

    public static int previewValueForCombine(Object object) {
        if (GoldenCrystalBridge.id(object) == 2082) {
            return 10;
        }
        return GoldenCrystalBridge.nativeJ("d", object);
    }

    public static int rollValueForCombine(Object object) {
        if (GoldenCrystalBridge.id(object) == 2082) {
            return 10 + GoldenCrystalBridge.rand16();
        }
        return GoldenCrystalBridge.nativeJ("d", object);
    }
}

