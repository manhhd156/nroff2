/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.h_0;
import a.a.w_0;

public final class SparkleOptionFix {
    private SparkleOptionFix() {
    }

    private static int optionId(int n2) {
        switch (n2) {
            case 1426: {
                return 95;
            }
            case 1427: {
                return 96;
            }
            case 1428: {
                return 97;
            }
            case 1429: {
                return 98;
            }
            case 1430: {
                return 99;
            }
            case 1431: {
                return 100;
            }
            case 1432: {
                return 101;
            }
            case 1433: {
                return 153;
            }
            case 1434: {
                return 160;
            }
        }
        return -1;
    }

    private static boolean empty(w_0 w_02) {
        return w_02 == null || w_02.av();
    }

    private static int findEmpty(H h) {
        if (h == null || h.e == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            if (!SparkleOptionFix.empty(h.e[i])) continue;
            return i;
        }
        return -1;
    }

    private static boolean giveNormal(H h, int n2) {
        int n3;
        if (h == null || h.e == null) {
            return false;
        }
        for (n3 = 0; n3 < h.e.length; ++n3) {
            w_0 w_02 = h.e[n3];
            if (SparkleOptionFix.empty(w_02) || w_02.cG != n2) continue;
            ++w_02.xh;
            return true;
        }
        n3 = SparkleOptionFix.findEmpty(h);
        if (n3 < 0) {
            return false;
        }
        h.e[n3] = w_0.b(n2, 1, -1, 0);
        return h.e[n3] != null;
    }

    public static boolean giveOne(H h, int n2) {
        w_0 w_02;
        int n3;
        int n4 = SparkleOptionFix.optionId(n2);
        if (n4 < 0) {
            return SparkleOptionFix.giveNormal(h, n2);
        }
        if (h == null || h.e == null) {
            return false;
        }
        int n5 = 5 + h_0.w(6);
        for (n3 = 0; n3 < h.e.length; ++n3) {
            w_02 = h.e[n3];
            if (SparkleOptionFix.empty(w_02) || w_02.cG != n2 || w_02.xk <= 0 || w_02.cE[0] != n4 || w_02.cF[0] != n5) continue;
            ++w_02.xh;
            return true;
        }
        n3 = SparkleOptionFix.findEmpty(h);
        if (n3 < 0) {
            return false;
        }
        w_02 = w_0.b(n2, 1, -1, 0);
        if (w_02 == null) {
            return false;
        }
        w_02.v(n4, n5);
        h.e[n3] = w_02;
        return true;
    }
}

