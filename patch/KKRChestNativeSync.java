/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class KKRChestNativeSync {
    private KKRChestNativeSync() {
    }

    public static void sync(Object object) {
        if (object == null) {
            return;
        }
        try {
            Object object2;
            Class<?> clazz = Class.forName("a.a.H");
            Class<?> clazz2 = Class.forName("a.a.w");
            Class<?> clazz3 = Class.forName("a.a.v");
            Class<?> clazz4 = Class.forName("a.a.r");
            if (!clazz.isInstance(object)) {
                return;
            }
            Field field = clazz.getField("e");
            Object object3 = field.get(object);
            if (object3 == null) {
                return;
            }
            Field field2 = clazz2.getField("cG");
            Field field3 = clazz2.getField("xk");
            Field field4 = clazz2.getField("cE");
            Field field5 = clazz2.getField("cF");
            Method method = clazz2.getMethod("av", new Class[0]);
            Method method2 = clazz2.getMethod("fU", new Class[0]);
            Method method3 = clazz2.getMethod("b", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            Method method4 = clazz2.getMethod("v", Integer.TYPE, Integer.TYPE);
            int n2 = Array.getLength(object3);
            for (int i = 0; i < n2; ++i) {
                object2 = Array.get(object3, i);
                if (object2 == null || ((Boolean)method.invoke(object2, new Object[0])).booleanValue() || field2.getInt(object2) != 570) continue;
                method2.invoke(object2, new Object[0]);
                int n3 = 0;
                int n4 = field3.getInt(object2);
                int[] nArray = (int[])field4.get(object2);
                int[] nArray2 = (int[])field5.get(object2);
                int n5 = Math.min(n4, Math.min(nArray.length, nArray2.length));
                for (int j = 0; j < n5; ++j) {
                    if (nArray[j] != 72) continue;
                    n3 = nArray2[j];
                    break;
                }
                if (n3 <= 0) {
                    n3 = 1;
                }
                Object object4 = method3.invoke(null, 570, 1, 72, n3);
                method4.invoke(object4, 30, 0);
                Array.set(object3, i, object4);
                break;
            }
            Method method5 = clazz3.getMethod("n", clazz);
            method5.invoke(null, object);
            object2 = clazz4.getMethod("a", new Class[0]).invoke(null, new Object[0]);
            if (object2 != null) {
                clazz4.getMethod("fL", new Class[0]).invoke(object2, new Object[0]);
            }
            method5.invoke(null, object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

