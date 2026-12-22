/*
 * Decompiled with CFR 0.152.
 */
package patch;

public final class SF {
    private SF() {
    }

    public static String[] prepend(String[] stringArray) {
        if (stringArray == null) {
            return new String[]{"L\u01b0u d\u1eef li\u1ec7u", "Tho\u00e1t k\u1eb9t", "Th\u00f4ng b\u00e1o"};
        }
        int n2 = stringArray.length > 2 ? 2 : -1;
        int n3 = stringArray.length - (n2 >= 0 ? 1 : 0);
        String[] stringArray2 = new String[n3 + 3];
        stringArray2[0] = "L\u01b0u d\u1eef li\u1ec7u";
        stringArray2[1] = "Tho\u00e1t k\u1eb9t";
        stringArray2[2] = "Th\u00f4ng b\u00e1o";
        int n4 = 3;
        for (int i = 0; i < stringArray.length; ++i) {
            if (i == n2) continue;
            stringArray2[n4++] = stringArray[i];
        }
        return stringArray2;
    }
}

