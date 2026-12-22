/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.w_0;

public final class DestroyCrystalOptionFix {
    private DestroyCrystalOptionFix() {
    }

    private static int clampAdd(int n2, int n3) {
        long l2 = (long)n2 + (long)n3;
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (l2 < Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        return (int)l2;
    }

    public static boolean applyIfDestroy(Object object, int n2, int n3, int n4) {
        int n5;
        if (!(object instanceof w_0) || n2 < 0) {
            return false;
        }
        w_0 w_02 = (w_0)object;
        if (w_02.cG < 1048 || w_02.cG > 1062) {
            return false;
        }
        if (n4 >= 8) {
            return false;
        }
        int n6 = w_02.xk;
        if (n6 < 0) {
            n6 = 0;
        }
        if (n6 > w_02.cE.length) {
            n6 = w_02.cE.length;
        }
        if (n6 > w_02.cF.length) {
            n6 = w_02.cF.length;
        }
        int n7 = -1;
        for (n5 = 0; n5 < n6; ++n5) {
            if (w_02.cE[n5] != 102) continue;
            n7 = n5;
            break;
        }
        if (n7 < 0) {
            if (n6 >= w_02.cE.length || n6 >= w_02.cF.length) {
                return true;
            }
            w_02.v(102, n4);
            n6 = w_02.xk;
            if (n6 > w_02.cE.length) {
                n6 = w_02.cE.length;
            }
            if (n6 > w_02.cF.length) {
                n6 = w_02.cF.length;
            }
            for (n5 = 0; n5 < n6; ++n5) {
                if (w_02.cE[n5] != 102) continue;
                n7 = n5;
                break;
            }
            if (n7 < 0) {
                return true;
            }
        }
        for (n5 = n7 + 1; n5 < n6; ++n5) {
            if (w_02.cE[n5] != n2) continue;
            w_02.cF[n5] = DestroyCrystalOptionFix.clampAdd(w_02.cF[n5], n3);
            return true;
        }
        if (n6 < w_02.cE.length && n6 < w_02.cF.length) {
            w_02.v(n2, n3);
        }
        return true;
    }
}

