/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;

public final class ModernGearUpgradeFix {
    private ModernGearUpgradeFix() {
    }

    public static int filterSecondary(Object object, int n2, int n3) {
        if (object == null || n2 < 0 || n3 < 0) {
            return n2;
        }
        try {
            boolean bl2;
            Class<?> clazz = object.getClass();
            Field field = clazz.getField("cG");
            int n4 = field.getInt(object);
            boolean bl3 = bl2 = n4 >= 650 && n4 <= 662 || n4 >= 1048 && n4 <= 1062;
            if (!bl2) {
                return n2;
            }
            int[] nArray = (int[])clazz.getField("cE").get(object);
            if (nArray == null || n3 >= nArray.length) {
                return n2;
            }
            int n5 = nArray[n3];
            if (n5 == 22 || n5 == 23) {
                return -1;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n2;
    }
}

