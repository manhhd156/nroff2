/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class EnergyBottleStack {
    private static final int ENERGY_BOTTLE_ID = 1795;
    private static final int KILIS_OPTION_ID = 250;

    private EnergyBottleStack() {
    }

    public static void consumeOne(Object object) {
        if (object == null) {
            return;
        }
        try {
            Class<?> clazz = object.getClass();
            Field field = clazz.getField("cG");
            Field field2 = clazz.getField("xh");
            int n2 = field.getInt(object);
            int n3 = field2.getInt(object);
            Method method = clazz.getMethod("clear", new Class[0]);
            if (n2 != 1795 || n3 <= 1) {
                method.invoke(object, new Object[0]);
                return;
            }
            field2.setInt(object, n3 - 1);
            int[] nArray = (int[])clazz.getField("cE").get(object);
            int[] nArray2 = (int[])clazz.getField("cF").get(object);
            Field field3 = clazz.getField("xk");
            int n4 = field3.getInt(object);
            if (n4 < 0) {
                n4 = 0;
            }
            if (nArray != null && n4 > nArray.length) {
                n4 = nArray.length;
            }
            if (nArray2 != null && n4 > nArray2.length) {
                n4 = nArray2.length;
            }
            boolean bl2 = false;
            if (nArray != null && nArray2 != null) {
                for (int i = 0; i < n4; ++i) {
                    if (nArray[i] != 250) continue;
                    nArray2[i] = 0;
                    bl2 = true;
                    break;
                }
                if (!bl2 && n4 < nArray.length && n4 < nArray2.length) {
                    nArray[n4] = 250;
                    nArray2[n4] = 0;
                    field3.setInt(object, n4 + 1);
                }
            }
            clazz.getMethod("fU", new Class[0]).invoke(object, new Object[0]);
        }
        catch (Throwable throwable) {
            try {
                object.getClass().getMethod("clear", new Class[0]).invoke(object, new Object[0]);
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }
}

