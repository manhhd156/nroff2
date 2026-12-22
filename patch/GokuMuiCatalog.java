/*
 * Decompiled with CFR 0.152.
 */
package patch;

public final class GokuMuiCatalog {
    private GokuMuiCatalog() {
    }

    public static String[][] append(String[][] stringArray) {
        if (stringArray == null) {
            return null;
        }
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i] == null || stringArray[i].length <= 0 || !"2149".equals(stringArray[i][0])) continue;
            return stringArray;
        }
        String[][] stringArray2 = new String[stringArray.length + 1][];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        stringArray2[stringArray.length] = new String[]{"2149", "5", "3", "Goku Ultra Instinct (MUI)", "C\u1ea3i trang Goku B\u1ea3n N\u0103ng V\u00f4 C\u1ef1c ho\u00e0n thi\u1ec7n.", "0", "17631", "2290", "0", "0", "0", "0", "2290", "2291", "2292"};
        return stringArray2;
    }
}

