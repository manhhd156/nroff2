/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;

public final class ToriBookPageFix {
    private ToriBookPageFix() {
    }

    public static void apply() {
        try {
            Class<?> clazz = Class.forName("a.a.a.w");
            Field field = clazz.getField("u");
            String[][] stringArray = (String[][])field.get(null);
            if (stringArray == null) {
                return;
            }
            for (int i = 0; i < stringArray.length; ++i) {
                String[] stringArray2 = stringArray[i];
                if (stringArray2 == null || stringArray2.length <= 7) continue;
                if ("1281".equals(stringArray2[2])) {
                    stringArray2[1] = "37";
                    stringArray2[5] = "0";
                    stringArray2[6] = "10000000";
                    continue;
                }
                if (!"1794".equals(stringArray2[2])) continue;
                stringArray2[1] = "34";
                stringArray2[5] = "1";
                stringArray2[6] = "1000";
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

