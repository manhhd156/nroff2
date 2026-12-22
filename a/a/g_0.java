/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.e_0;
import a.a.r_0;
import a.a.v_0;
import a.a.w_0;
import a.a.x;
import a.a.y;
import a.ai_0;
import patch.ToriStackFix;

/*
 * Renamed from a.a.g
 */
public final class g_0 {
    private g_0() {
    }

    public static void fr() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        y.fI();
        g_0.c(h);
        ai_0.var_a_aa_0_a.bi();
        ai_0.var_a_aa_0_a.bq();
    }

    public static boolean c(byte[] byArray) {
        return x.o(byArray);
    }

    private static void a(w_0[] w_0Array, w_0[] w_0Array2, int n2) {
        if (n2 < 0 || n2 >= w_0Array.length || w_0Array[n2] == null || w_0Array[n2].av()) {
            return;
        }
        int n3 = g_0.a(w_0Array2, w_0Array[n2]);
        if (n3 < 0) {
            e_0.B("T\u00fai \u0111\u1ed3 \u0111\u00e3 \u0111\u1ea7y");
            return;
        }
        if (w_0Array2[n3] != null && !w_0Array2[n3].av()) {
            w_0Array2[n3].xh += w_0Array[n2].xh;
        } else {
            w_0Array2[n3] = w_0Array[n2];
        }
        w_0Array[n2] = w_0.a();
    }

    static int a(w_0[] w_0Array, w_0 w_02) {
        int n2 = 0;
        while (n2 < w_0Array.length) {
            w_0 w_03 = w_0Array[n2];
            if (w_02.aw() && w_03 != null && !w_03.av() && w_03.cG == w_02.cG && g_0.a(w_03, w_02)) {
                return n2;
            }
            ++n2;
        }
        n2 = 0;
        while (n2 < w_0Array.length) {
            if (w_0Array[n2] == null || w_0Array[n2].av()) {
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    private static boolean a(w_0 w_02, w_0 w_03) {
        if (w_02 != null && w_03 != null && w_02.cG == w_03.cG && ToriStackFix.forceStack(w_02.cG)) {
            return true;
        }
        if (w_02 != null && w_03 != null && w_02.cG == 1016 && w_03.cG == 1016) {
            return true;
        }
        w_02.fU();
        w_03.fU();
        if (w_02.xk != w_03.xk) {
            return false;
        }
        int n2 = 0;
        while (n2 < w_02.xk) {
            if (w_02.cE[n2] != w_03.cE[n2] || w_02.cF[n2] != w_03.cF[n2]) {
                return false;
            }
            ++n2;
        }
        return true;
    }

    static void c(H h) {
        v_0.n(h);
        g_0.d(h);
        ai_0.var_a_aa_0_a.bx = false;
    }

    static void d(H h) {
        int n2 = 0;
        int n3 = 0;
        while (n3 < h.f.length) {
            w_0 w_02 = h.f[n3];
            if (w_02 != null && !w_02.av()) {
                ++n2;
            }
            ++n3;
        }
        ai_0.var_a_aa_0_a.ib = n2;
    }
}

