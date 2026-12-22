/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class BulmaCostumeFix {
    private BulmaCostumeFix() {
    }

    public static void apply(Object object) {
        if (object == null) {
            return;
        }
        try {
            int n2;
            Class<?> clazz = object.getClass();
            Field field = clazz.getField("cG");
            if (field.getInt(object) != 464) {
                return;
            }
            Field field2 = clazz.getField("cE");
            Field field3 = clazz.getField("cF");
            Field field4 = clazz.getField("xk");
            Field field5 = clazz.getField("xi");
            Field field6 = clazz.getField("xj");
            int[] nArray = (int[])field2.get(object);
            int[] nArray2 = (int[])field3.get(object);
            if (nArray != null) {
                for (n2 = 0; n2 < nArray.length; ++n2) {
                    nArray[n2] = -1;
                }
            }
            if (nArray2 != null) {
                for (n2 = 0; n2 < nArray2.length; ++n2) {
                    nArray2[n2] = 0;
                }
            }
            field4.setInt(object, 0);
            field5.setInt(object, -1);
            field6.setInt(object, 0);
            Method method = clazz.getMethod("v", Integer.TYPE, Integer.TYPE);
            method.invoke(object, 50, 24);
            method.invoke(object, 117, 15);
            method.invoke(object, 114, 25);
            method.invoke(object, 77, 24);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

