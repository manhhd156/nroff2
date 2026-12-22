/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.I;
import a.a.p_0;
import a.a.r_0;
import a.a.u_0;
import a.a.v_0;
import a.a.w_0;
import a.a.x;
import a.aU;
import a.af;
import a.c_0;
import patch.PowerLimit;
import patch.ServerGameClock;
import patch.StaminaBootstrap;

public final class V {
    public static final long cy = 1000000000000L;
    public static final long cz = 1000000000000L;
    private static boolean gY;
    private static boolean gZ;

    private V() {
    }

    public static void gE() {
        if (gZ) {
            return;
        }
        gZ = true;
        H h = new H();
        h.xz = 100;
        h.xy = 100;
        h.xx = 100;
        h.vR = 100;
        h.xI = 100;
        h.xH = 100;
        h.xF = 135;
        h.xG = 100;
        h.cS[0] = 13;
        h.cT[0] = 1;
        h.p[0] = ServerGameClock.nowMillis();
        h.cU[0] = 60000;
        V.L(h);
        if (h.xF != 135 || V.c(h) != 140L) {
            throw new IllegalStateException("offline state: active HP overlay was clamped as base state");
        }
        h.cS[0] = -1;
        h.cT[0] = 0;
        h.p[0] = 0L;
        h.cU[0] = 0;
        V.L(h);
        if (h.xF != 100) {
            throw new IllegalStateException("offline state: expired HP overlay was not clamped");
        }
        h.e[0] = w_0.b(13, 0, 48, 100);
        V.L(h);
        if (!h.e[0].av()) {
            throw new IllegalStateException("offline state: invalid inventory slot survived normalization");
        }
        h.vP = 105;
        h.xH = 101;
        h.xF = 101;
        if (V.j(h, 101L) != 50L) {
            throw new IllegalStateException("offline state: Cold HP penalty mismatch");
        }
        h.d[5] = w_0.b(827, 1, 106, 0);
        if (V.j(h, 101L) != 101L) {
            throw new IllegalStateException("offline state: option 106 did not resist Cold");
        }
        H h2 = new H();
        h2.p((byte)0);
        w_0 w_02 = w_0.b(525, 1, 3, 100);
        w_02.v(114, 100);
        h2.d[5] = w_02;
        x.p(h2);
        if (h2.yd != 100 || x.k(h2) != 10) {
            throw new IllegalStateException("offline state: costume option 3/114 mismatch");
        }
        h.bT = 999999999995L;
        h.bU = 123L;
        long l2 = V.a(h, 20L, 20L);
        if (l2 != 5L || h.bT != 1000000000000L || h.bU != 128L) {
            throw new IllegalStateException("offline state: player power cap mismatch");
        }
        if (V.a(h, 1L, 1L) != 0L || h.bU != 128L) {
            throw new IllegalStateException("offline state: potential still grows at power cap");
        }
        h.gN = true;
        h.cj = 999999999995L;
        h.ck = 321L;
        l2 = V.b(h, 20L, 20L);
        if (l2 != 5L || h.cj != 1000000000000L || h.ck != 326L) {
            throw new IllegalStateException("offline state: disciple power cap mismatch");
        }
        if (V.b(h, 1L, 1L) != 0L || h.ck != 326L) {
            throw new IllegalStateException("offline state: disciple potential still grows at power cap");
        }
        h.cj = 10L;
        h.ck = 1000000000001L;
        V.L(h);
        if (h.ck != 1000000000000L) {
            throw new IllegalStateException("offline state: disciple potential cap sanitize mismatch");
        }
        System.out.println(">>>> OFFLINE STATE: core invariants OK");
    }

    public static void d(H h, boolean bl2) {
        if (h == null || gY) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return;
        }
        gY = true;
        try {
            if (bl2) {
                x.p(h);
            }
            V.L(h);
            c_02.bc = h.xx;
            c_02.bd = h.xy;
            c_02.bb = h.xz;
            c_02.be = h.xA;
            c_02.bf = h.xB;
            c_02.var_long_d = h.xH;
            c_02.var_long_e = h.xI;
            c_02.var_long_f = h.vR;
            c_02.var_long_g = h.xD;
            c_02.var_int_I = h.xE;
            c_02.var_int_H = x.k(h);
            c_02.var_long_a = h.bT;
            c_02.var_long_i = h.bU;
            c_02.void_m();
            c_02.var_long_l = h.bS;
            c_02.var_int_U = h.xv;
            c_02.var_int_V = h.xw;
            c_02.var_java_lang_String_e = String.valueOf(h.bS);
            c_02.var_java_lang_String_f = af.d(h.xv);
            c_02.var_java_lang_String_g = af.d(h.xw);
            v_0.n(h);
            x.b(c_02, h);
            p_0.gr();
            V.a(h, c_02, "refresh");
            aU.dE();
        }
        finally {
            gY = false;
        }
        StaminaBootstrap.onNativeRefresh(h, c_02);
    }

    public static long a(H h, long l2, long l3) {
        return PowerLimit.addSelf(h, l2, l3);
    }

    public static long b(H h, long l2, long l3) {
        return PowerLimit.addDisciple(h, l2, l3);
    }

    public static boolean O(int n2) {
        return n2 >= 105 && n2 <= 110;
    }

    public static boolean l(H h) {
        return h != null && V.O(h.vP) && !x.e(h);
    }

    public static void h(H h, c_0 c_02) {
        if (h == null || c_02 == null || !V.l(h)) {
            return;
        }
        c_02.var_long_d /= 2L;
        c_02.var_long_f /= 2L;
        if (c_02.var_long_d < 1L) {
            c_02.var_long_d = 1L;
        }
        if (c_02.var_long_f < 1L) {
            c_02.var_long_f = 1L;
        }
        if (c_02.var_long_c > c_02.var_long_d) {
            c_02.var_long_c = c_02.var_long_d;
        }
    }

    public static long j(H h, long l2) {
        if (V.l(h)) {
            l2 /= 2L;
        }
        return l2 < 1L ? 1L : l2;
    }

    public static void H(H h) {
        c_0 c_02 = c_0.a_c_0_a();
        if (h == null || c_02 == null) {
            return;
        }
        p_0.gs();
        V.a(h, c_02, "environment");
        aU.dE();
    }

    public static void I(H h) {
        c_0 c_02 = c_0.a_c_0_a();
        if (h == null || c_02 == null) {
            return;
        }
        V.a(h, c_02, "vitals");
    }

    public static void J(H h) {
        if (h == null) {
            return;
        }
        I.D(h);
        V.L(h);
    }

    public static void K(H h) {
        if (h == null) {
            return;
        }
        if (r_0.a().gE) {
            V.I(h);
        }
        V.L(h);
    }

    public static void aG(int n2) {
        r_0 r_02 = r_0.a();
        if (!r_02.gE || r_02.var_a_a_H_b == null) {
            return;
        }
        V.I(r_02.var_a_a_H_b);
    }

    public static void L(H h) {
        long l2;
        if (h == null) {
            PowerLimit.enforce(h);
            return;
        }
        if (h.bT < 0L) {
            h.bT = 0L;
        } else if (h.bT > 1000000000000L) {
            h.bT = 1000000000000L;
        }
        if (h.bU < 0L) {
            h.bU = 0L;
        }
        if (h.cj < 0L) {
            h.cj = 0L;
        } else if (h.cj > 1000000000000L) {
            h.cj = 1000000000000L;
        }
        if (h.ck < 0L) {
            h.ck = 0L;
        } else if (h.ck > 1000000000000L) {
            h.ck = 1000000000000L;
        }
        if (h.xx < 1) {
            h.xx = 1;
        }
        if (h.xy < 1) {
            h.xy = 1;
        }
        if (h.xz < 1) {
            h.xz = 1;
        }
        if (h.xH < 1) {
            h.xH = h.xx;
        }
        if (h.xI < 1) {
            h.xI = h.xy;
        }
        if (h.vR < 1) {
            h.vR = h.xz;
        }
        if (h.xC < 5) {
            h.xC = 5;
        }
        if (h.xE < 0) {
            h.xE = 0;
        } else if (h.xE > 100) {
            h.xE = 100;
        }
        u_0.l(h);
        if (h.xF < 0) {
            h.xF = 0;
        }
        if (h.xG < 0) {
            h.xG = 0;
        }
        int n2 = 0;
        while (n2 < h.o.length) {
            if (h.o[n2] < 0L) {
                h.o[n2] = 0L;
            }
            ++n2;
        }
        V.M(h);
        long l3 = p_0.long_h(h, ServerGameClock.nowMillis());
        if ((long)h.xF > l3) {
            h.xF = V.f(l3);
        }
        if ((long)h.xG > (l2 = p_0.i(h, ServerGameClock.nowMillis()))) {
            h.xG = V.f(l2);
        }
        V.a(h.d);
        V.a(h.e);
        V.a(h.f);
        V.a(h.g);
        V.a(h.b);
        V.a(h.c);
        if (h.yh < 1) {
            h.yh = 1200;
        }
        if (h.yg < 0) {
            h.yg = 0;
        } else if (h.yg > h.yh) {
            h.yg = h.yh;
        }
        if (h.yy < 1) {
            h.yy = 1000;
        }
        if (h.yx < 0) {
            h.yx = 0;
        } else if (h.yx > h.yy) {
            h.yx = h.yy;
        }
        if (h.yv < 0) {
            h.yv = 0;
        }
        if (h.yw < 0) {
            h.yw = 0;
        }
        PowerLimit.enforce(h);
    }

    private static void a(H h, c_0 c_02, String string) {
        if (c_02.var_long_d < 1L) {
            c_02.var_long_d = 1L;
        }
        if (c_02.var_long_e < 1L) {
            c_02.var_long_e = 1L;
        }
        if (c_02.var_long_c < 0L) {
            c_02.var_long_c = 0L;
        }
        if (c_02.var_long_b < 0L) {
            c_02.var_long_b = 0L;
        }
        if (c_02.var_long_c > c_02.var_long_d) {
            c_02.var_long_c = c_02.var_long_d;
        }
        if (c_02.var_long_b > c_02.var_long_e) {
            c_02.var_long_b = c_02.var_long_e;
        }
        if (c_02.var_int_ab < 0) {
            c_02.var_int_ab = 0;
        }
        if (c_02.var_short_j > 0 && c_02.var_int_ab > c_02.var_short_j) {
            c_02.var_int_ab = c_02.var_short_j;
        }
        h.xF = V.f(c_02.var_long_c);
        h.xG = V.f(c_02.var_long_b);
        h.yg = c_02.var_int_ab;
        h.yh = c_02.var_short_j > 0 ? c_02.var_short_j : h.yh;
    }

    private static void M(H h) {
        long l2 = ServerGameClock.nowMillis();
        int n2 = 0;
        while (n2 < h.cS.length) {
            if (h.cS[n2] >= 0) {
                long l3 = h.p[n2];
                int n3 = h.cU[n2];
                if (l3 <= 0L || n3 <= 0 || l3 > l2 + 5000L) {
                    h.cS[n2] = -1;
                    h.cT[n2] = 0;
                    h.p[n2] = 0L;
                    h.cU[n2] = 0;
                }
            }
            ++n2;
        }
    }

    private static void a(w_0[] w_0Array) {
        if (w_0Array == null) {
            return;
        }
        int n2 = 0;
        while (n2 < w_0Array.length) {
            w_0 w_02 = w_0Array[n2];
            if (w_02 == null) {
                w_0Array[n2] = w_0.a();
            } else if (w_02.cG < 0 || w_02.xh <= 0) {
                w_02.clear();
            } else {
                w_02.fU();
            }
            ++n2;
        }
    }

    private static int f(long l2) {
        if (l2 <= 0L) {
            return 0;
        }
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    private static long c(H h) {
        return p_0.long_h(h, ServerGameClock.nowMillis());
    }
}

