/*
 * Decompiled with CFR 0.152.
 */
package patch;

public final class ToriStackFix {
    private ToriStackFix() {
    }

    public static boolean forceStack(int n2) {
        if (n2 == 462 || n2 == 568 || n2 == 611 || n2 == 1045 || n2 == 1795) {
            return true;
        }
        return n2 >= 1071 && n2 <= 1086;
    }

    public static boolean noOptions(int n2) {
        if (n2 == 1795) {
            return false;
        }
        return ToriStackFix.forceStack(n2);
    }

    public static void clearOptionArrays(int n2, int[] nArray, int[] nArray2) {
        int n3;
        if (!ToriStackFix.noOptions(n2)) {
            return;
        }
        if (nArray != null) {
            for (n3 = 0; n3 < nArray.length; ++n3) {
                nArray[n3] = -1;
            }
        }
        if (nArray2 != null) {
            for (n3 = 0; n3 < nArray2.length; ++n3) {
                nArray2[n3] = 0;
            }
        }
    }
}

