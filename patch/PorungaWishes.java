/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.k_0;
import a.a.l;
import a.a.r_0;
import a.af;
import a.c_0;
import patch.PorungaTnsm;

public final class PorungaWishes {
    private PorungaWishes() {
    }

    public static void apply(int n2) {
        if (n2 == 0) {
            l.B(1760);
            return;
        }
        if (n2 == 3) {
            PorungaTnsm.start();
            return;
        }
        if (n2 == 4) {
            PorungaTnsm.startDisciple();
            return;
        }
        r_0 r_02 = r_0.a();
        if (r_02 == null) {
            return;
        }
        H h = r_02.var_a_a_H_b;
        if (h == null) {
            return;
        }
        if (n2 == 1) {
            h.xv = h.xv > 2147482981 ? Integer.MAX_VALUE : (h.xv += 666);
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 != null) {
                c_02.var_int_U = h.xv;
                c_02.var_java_lang_String_f = af.d(h.xv);
            }
            k_0.i(h);
            return;
        }
        if (n2 == 2) {
            h.bS = h.bS > 9223372036804775807L ? Long.MAX_VALUE : (h.bS += 50000000L);
            c_0 c_03 = c_0.a_c_0_a();
            if (c_03 != null) {
                c_03.var_long_l = h.bS;
                c_03.var_java_lang_String_e = String.valueOf(h.bS);
            }
            k_0.i(h);
        }
    }
}

