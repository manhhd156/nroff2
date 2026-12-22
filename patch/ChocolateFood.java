/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.h_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.c_0;
import a.m;
import patch.DT;

public final class ChocolateFood {
    private static final int ITEM_ID = 516;

    private ChocolateFood() {
    }

    public static void dropMob(m m2) {
        if (m2 != null) {
            int n2 = h_0.tm$cdrdDropAt(516, 1, m2.cp, m2.cq);
            DT.autoAttract(n2);
        }
    }

    public static void dropChar(c_0 c_02) {
        if (c_02 != null) {
            int n2 = h_0.tm$cdrdDropAt(516, 1, c_02.var_int_p, c_02.var_int_q);
            DT.autoAttract(n2);
        }
    }

    public static boolean use(H h, w_0 w_02) {
        if (h != null && w_02 != null && w_02.cG == 516) {
            if (w_02.xh <= 1) {
                w_02.clear();
            } else {
                --w_02.xh;
            }
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 == null) {
                long l2 = h.xH;
                long l3 = h.xF;
                if ((l3 += l2 * (long)30 / (long)100) > l2) {
                    l3 = l2;
                }
                h.xF = (int)l3;
                long l4 = h.xI;
                long l5 = h.xG;
                if ((l5 += l4 * (long)30 / (long)100) > l4) {
                    l5 = l4;
                }
                h.xG = (int)l5;
            } else {
                long l6 = c_02.var_long_c;
                long l7 = c_02.var_long_d;
                if ((l6 += l7 * (long)30 / (long)100) > l7) {
                    l6 = l7;
                }
                c_02.var_long_c = l6;
                long l8 = c_02.var_long_b;
                long l9 = c_02.var_long_e;
                if ((l8 += l9 * (long)30 / (long)100) > l9) {
                    l8 = l9;
                }
                c_02.var_long_b = l8;
                h.xF = (int)l6;
                h.xG = (int)l8;
            }
            x.b(h, false);
            r_0 r_02 = r_0.a();
            if (r_02 != null) {
                r_02.fL();
            }
            e_0.B("\u0110\u00e3 d\u00f9ng S\u00f4c\u00f4la: h\u1ed3i 30% HP v\u00e0 30% KI");
            return true;
        }
        return false;
    }
}

