/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.r_0;
import a.a.w_0;
import a.c_0;

public final class EgoHpRageBonus {
    public static final int OPTION_ID = 277;
    public static final int COSTUME_ID = 2146;

    private EgoHpRageBonus() {
    }

    private static boolean equipped(H h) {
        if (h == null || h.d == null) {
            return false;
        }
        w_0[] w_0Array = h.d;
        for (int i = 0; i < w_0Array.length; ++i) {
            w_0 w_02 = w_0Array[i];
            if (w_02 == null || w_02.cG != 2146 || w_02.av() || w_02.cE == null || w_02.cF == null) continue;
            int n2 = w_02.xk;
            if (n2 > w_02.cE.length) {
                n2 = w_02.cE.length;
            }
            if (n2 > w_02.cF.length) {
                n2 = w_02.cF.length;
            }
            for (int j = 0; j < n2; ++j) {
                if (w_02.cE[j] != 277 || w_02.cF[j] <= 0) continue;
                return true;
            }
        }
        return false;
    }

    public static long apply(H h, long l2) {
        if (h == null || l2 <= 0L) {
            return l2;
        }
        try {
            int n2;
            r_0 r_02 = r_0.a();
            if (r_02 == null || r_02.var_a_a_H_b != h || !EgoHpRageBonus.equipped(h)) {
                return l2;
            }
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 == null) {
                return l2;
            }
            long l3 = c_02.var_long_d;
            long l4 = c_02.var_long_c;
            if (l3 <= 0L || l4 >= l3) {
                return l2;
            }
            if (l4 < 0L) {
                l4 = 0L;
            }
            if ((n2 = (int)(100.0 * (double)(l3 - l4) / (double)l3)) < 1) {
                return l2;
            }
            if (n2 > 100) {
                n2 = 100;
            }
            long l5 = l2 / 100L;
            long l6 = l2 % 100L;
            if (l5 > (Long.MAX_VALUE - l2) / (long)n2) {
                return Long.MAX_VALUE;
            }
            long l7 = l5 * (long)n2 + l6 * (long)n2 / 100L;
            if (l7 > Long.MAX_VALUE - l2) {
                return Long.MAX_VALUE;
            }
            return l2 + l7;
        }
        catch (Throwable throwable) {
            return l2;
        }
    }
}

