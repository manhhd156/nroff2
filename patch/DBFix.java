/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.w_0;

public final class DBFix {
    private DBFix() {
    }

    private static boolean isDragon(int n2) {
        return n2 >= 14 && n2 <= 20;
    }

    public static w_0 newClean(int n2, int n3) {
        return w_0.b(n2, n3, -1, 0);
    }

    public static boolean cleanIfDragon(w_0 w_02) {
        if (w_02 != null && DBFix.isDragon(w_02.cG)) {
            w_02.xi = -1;
            w_02.xj = 0;
            w_02.xk = 0;
            for (int i = 0; i < w_02.cE.length; ++i) {
                w_02.cE[i] = -1;
                w_02.cF[i] = 0;
            }
            return true;
        }
        return false;
    }

    public static void prepare(w_0[] w_0Array) {
        if (w_0Array != null) {
            block0: for (int i = 0; i < w_0Array.length; ++i) {
                w_0 w_02 = w_0Array[i];
                if (w_02 == null || !DBFix.cleanIfDragon(w_02)) continue;
                for (int j = 0; j < i; ++j) {
                    w_0 w_03 = w_0Array[j];
                    if (w_03 == null || w_03.cG != w_02.cG) continue;
                    DBFix.cleanIfDragon(w_03);
                    long l2 = (long)w_03.xh + (long)w_02.xh;
                    w_03.xh = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
                    w_0Array[i] = null;
                    continue block0;
                }
            }
        }
    }
}

