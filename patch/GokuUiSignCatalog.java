/*
 * Decompiled with CFR 0.152.
 */
package patch;

public final class GokuUiSignCatalog {
    private GokuUiSignCatalog() {
    }

    public static String[][] append(String[][] stringArray) {
        if (stringArray == null) {
            return null;
        }
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i] == null || stringArray[i].length <= 0 || !"2148".equals(stringArray[i][0])) continue;
            return stringArray;
        }
        String[][] stringArray2 = new String[stringArray.length + 1][];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        stringArray2[stringArray.length] = new String[]{"2148", "5", "3", "Goku Ultra Instinct -Sign-", "C\u1ea3i trang Goku Ultra Instinct -Sign-.", "0", "16976", "2202", "0", "0", "0", "0", "2202", "2203", "2204"};
        return stringArray2;
    }
}

