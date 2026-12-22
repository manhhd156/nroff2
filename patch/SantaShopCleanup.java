/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;

public final class SantaShopCleanup {
    private static final String DISCOUNT_CATEGORY = "50";
    private static final String HIDDEN_CATEGORY = "-999";

    private SantaShopCleanup() {
    }

    private static void setRow(String[] stringArray, String string, String string2) {
        if (stringArray == null || stringArray.length < 9) {
            return;
        }
        stringArray[1] = DISCOUNT_CATEGORY;
        stringArray[2] = string;
        stringArray[3] = "0";
        stringArray[4] = "1";
        stringArray[5] = "1";
        stringArray[6] = string2;
        stringArray[7] = "0";
    }

    private static boolean itemIs(String[] stringArray, String string) {
        return stringArray != null && stringArray.length >= 9 && string.equals(stringArray[2]);
    }

    public static void apply() {
        try {
            String[] stringArray;
            int n2;
            Class<?> clazz = Class.forName("a.a.a.w");
            Field field = clazz.getField("u");
            String[][] stringArray2 = (String[][])field.get(null);
            if (stringArray2 == null) {
                return;
            }
            boolean bl2 = false;
            boolean bl3 = false;
            boolean bl4 = false;
            boolean bl5 = false;
            boolean bl6 = false;
            for (n2 = 0; n2 < stringArray2.length; ++n2) {
                stringArray = stringArray2[n2];
                if (SantaShopCleanup.itemIs(stringArray, "710")) {
                    SantaShopCleanup.setRow(stringArray, "710", "10000");
                    bl2 = true;
                    continue;
                }
                if (SantaShopCleanup.itemIs(stringArray, "711")) {
                    SantaShopCleanup.setRow(stringArray, "711", "20000");
                    bl3 = true;
                    continue;
                }
                if (SantaShopCleanup.itemIs(stringArray, "2073")) {
                    SantaShopCleanup.setRow(stringArray, "2073", "20000");
                    bl4 = true;
                    continue;
                }
                if (SantaShopCleanup.itemIs(stringArray, "2081")) {
                    SantaShopCleanup.setRow(stringArray, "2081", "20000");
                    bl5 = true;
                    continue;
                }
                if (!SantaShopCleanup.itemIs(stringArray, "2082")) continue;
                SantaShopCleanup.setRow(stringArray, "2082", "20000");
                bl6 = true;
            }
            for (n2 = 0; n2 < stringArray2.length; ++n2) {
                stringArray = stringArray2[n2];
                if (stringArray == null || stringArray.length < 9) continue;
                String string = stringArray[2];
                if (!bl2 && "382".equals(string)) {
                    SantaShopCleanup.setRow(stringArray, "710", "10000");
                    bl2 = true;
                    continue;
                }
                if (!bl3 && "383".equals(string)) {
                    SantaShopCleanup.setRow(stringArray, "711", "20000");
                    bl3 = true;
                    continue;
                }
                if (!bl4 && "384".equals(string)) {
                    SantaShopCleanup.setRow(stringArray, "2073", "20000");
                    bl4 = true;
                    continue;
                }
                if (!bl5 && "16".equals(string)) {
                    SantaShopCleanup.setRow(stringArray, "2081", "20000");
                    bl5 = true;
                    continue;
                }
                if (!bl6 && "1150".equals(string)) {
                    SantaShopCleanup.setRow(stringArray, "2082", "20000");
                    bl6 = true;
                    continue;
                }
                if (!"34".equals(stringArray[1]) && !HIDDEN_CATEGORY.equals(stringArray[1]) || !"1151".equals(string) && !"1152".equals(string) && !"1153".equals(string)) continue;
                stringArray[1] = HIDDEN_CATEGORY;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

