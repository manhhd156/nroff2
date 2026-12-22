/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.a.c_0;

public final class HatMitMenuNative {
    private HatMitMenuNative() {
    }

    public static Object append(Object object, int n2, int n3) {
        block4: {
            if (object instanceof c_0.a && n2 == 21 && (n3 == 42 || n3 == 43 || n3 == 44 || n3 == 84)) {
                int n4;
                c_0.a a2 = (c_0.a)object;
                String[] stringArray = a2.aH;
                int[] nArray = a2.df;
                int[] nArray2 = a2.dg;
                if (stringArray != null && nArray != null && nArray2 != null && nArray.length == (n4 = stringArray.length) && nArray2.length == n4) {
                    for (int i = 0; i < n4; ++i) {
                        String string;
                        if (!(nArray[i] == 11 && nArray2[i] == 592 || (string = stringArray[i]) != null && string.indexOf("S\u00e1ch") >= 0 && string.indexOf("Tuy\u1ec7t") >= 0)) {
                            continue;
                        }
                        break block4;
                    }
                    String[] stringArray2 = new String[n4 + 1];
                    int[] nArray3 = new int[n4 + 1];
                    int[] nArray4 = new int[n4 + 1];
                    System.arraycopy(stringArray, 0, stringArray2, 0, n4);
                    System.arraycopy(nArray, 0, nArray3, 0, n4);
                    System.arraycopy(nArray2, 0, nArray4, 0, n4);
                    stringArray2[n4] = "S\u00e1ch\nTuy\u1ec7t K\u1ef9";
                    nArray3[n4] = 11;
                    nArray4[n4] = 592;
                    return new c_0.a(a2.hY, stringArray2, nArray3, nArray4);
                }
            }
        }
        return object;
    }
}

