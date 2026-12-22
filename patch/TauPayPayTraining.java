/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.a.H;
import a.a.V;
import a.a.r_0;
import a.a.x_0;
import a.am;
import a.c_0;

public final class TauPayPayTraining {
    private TauPayPayTraining() {
    }

    public static long onPlayerHit(int n2, long l2) {
        O o;
        if (l2 > 0L && (o = am.U) != null) {
            int n3 = 0;
            while (n3 < o.size()) {
                Object e2 = o.elementAt(n3);
                if (e2 instanceof c_0) {
                    c_0 c_02 = (c_0)e2;
                    if (c_02.var_int_y == n2 && c_02.var_int_z == -308 && c_02.var_boolean_k && c_02.var_long_c > 0L) {
                        c_0 c_03;
                        long l3;
                        H h;
                        r_0 r_02;
                        long l4 = l2;
                        if (l4 > 100L) {
                            l4 = 100L;
                        }
                        if (l4 < 1L) {
                            l4 = 1L;
                        }
                        if ((r_02 = r_0.a()) != null && (h = r_02.var_a_a_H_b) != null && h.bT < 1500000L && (l3 = V.a(h, l4, l4)) > 0L && (c_03 = c_0.a_c_0_a()) != null) {
                            c_03.var_long_a = h.bT;
                            c_03.var_long_i = h.bU;
                            c_03.void_m();
                            x_0.gJ();
                            r_0 r_03 = r_0.a();
                            if (r_03 != null) {
                                r_03.fL();
                            }
                            int n4 = l3 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l3;
                            am.a("+" + n4, c_03.var_int_p, c_03.var_int_q - c_03.var_int_P, 0, -4, 2);
                        }
                        return l4;
                    }
                }
                ++n3;
            }
        }
        return l2;
    }
}

