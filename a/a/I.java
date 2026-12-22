/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.V;
import a.a.a.e;
import a.a.p_0;
import a.a.q_0;
import a.a.u_0;
import a.a.v_0;
import a.a.x;
import a.aK;
import a.af;
import a.al;
import a.am;
import a.ba;
import a.c_0;
import a.x_0;
import patch.ServerGameClock;
import patch.StaminaBootstrap;

public final class I {
    private I() {
    }

    public static void C(H h) {
        StaminaBootstrap.onEnter(h);
        if (h == null) {
            return;
        }
        x.d(h);
        x.p(h);
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_boolean_J = h.gN;
        c_02.var_java_lang_String_h = h.r;
        c_02.var_int_E = h.yk;
        c_02.var_int_D = h.aX;
        c_02.bc = h.xx;
        c_02.bd = h.xy;
        c_02.bb = h.xz;
        c_02.be = h.xA;
        c_02.bf = h.xB;
        c_02.var_byte_i = (byte)20;
        c_02.var_byte_j = (byte)20;
        c_02.var_byte_k = 1;
        c_02.var_short_k = (short)100;
        c_02.var_int_H = x.k(h);
        c_02.var_long_f = h.vR > 0 ? h.vR : h.xz;
        c_02.var_long_g = h.xD;
        c_02.var_int_I = h.xE;
        c_02.var_long_d = h.xH > 0 ? h.xH : 1;
        c_02.var_long_c = h.xF > 0 ? (long)h.xF : c_02.var_long_d;
        c_02.var_long_e = h.xI > 0 ? h.xI : 1;
        c_02.var_long_b = h.xG > 0 ? (long)h.xG : c_02.var_long_e;
        c_02.var_long_l = h.bS;
        c_02.var_java_lang_String_e = String.valueOf(h.bS);
        c_02.var_int_U = h.xv;
        c_02.var_int_V = h.xw;
        c_02.var_long_a = h.bT;
        c_02.var_long_i = h.bU;
        c_02.var_java_lang_String_f = af.d(h.xv);
        c_02.var_java_lang_String_g = af.d(h.xw);
        c_02.var_int_w = 4;
        I.f(h, c_02);
        u_0.k(h);
        v_0.n(h);
        I.e(h, c_02);
        p_0.gq();
        x.b(h, false);
        StaminaBootstrap.afterLoaded(h, c_02);
    }

    public static void D(H h) {
        if (h == null) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        h.vP = ba.pU;
        h.cp = c_02.var_int_p;
        h.cq = c_02.var_int_q;
        h.bS = c_02.var_long_l;
        h.xv = c_02.var_int_U;
        h.xw = c_02.var_int_V;
        h.bT = c_02.var_long_a;
        h.bU = c_02.var_long_i;
        h.xx = c_02.bc;
        h.xy = c_02.bd;
        h.xz = c_02.bb;
        h.xA = c_02.be;
        h.xB = c_02.bf;
        h.xC = p_0.l(h, c_02.var_int_H);
        if (x.int_a(h, 381, 1150) == 0 && !V.l(h)) {
            h.vR = I.d(p_0.g(h, c_02.var_long_f));
        }
        h.xD = (int)c_02.var_long_g;
        h.xE = p_0.k(h, c_02.var_int_I);
        if (x.int_a(h, 382, 1152) == 0 && !V.l(h)) {
            h.xH = I.d(p_0.f(h, c_02.var_long_d));
        }
        h.xF = I.d(c_02.var_long_c);
        if (x.int_a(h, 383, 1151) == 0) {
            h.xI = I.d(c_02.var_long_e);
        }
        h.xG = I.d(c_02.var_long_b);
        h.yg = c_02.var_int_ab;
        h.yh = c_02.var_short_j;
        v_0.o(h);
        I.g(h, c_02);
        if (h.n[0] < h.bT) {
            h.n[0] = h.bT;
        }
        if (h.n[1] < h.bT) {
            h.n[1] = h.bT;
        }
        if (h.n[16] < h.bT) {
            h.n[16] = h.bT;
        }
        if (h.n[2] < (long)h.aY) {
            h.n[2] = h.aY;
        }
    }

    private static void e(H h, c_0 c_02) {
        q_0.fI();
        long l2 = ServerGameClock.nowMillis();
        c_02.var_a_O_a.aL();
        c_02.var_a_O_b.aL();
        c_02.var_a_aK_a = null;
        if (am.var_a_bH_arr_a != null && h.aX >= 0 && h.aX < am.var_a_bH_arr_a.length) {
            c_02.var_a_bH_a = am.var_a_bH_arr_a[h.aX];
        }
        int n2 = 0;
        while (n2 < h.cP.length) {
            aK aK2;
            if (h.cP[n2] >= 0 && h.cQ[n2] > 0 && (aK2 = al.a((short)h.cP[n2])) != null && aK2.a != null) {
                int n3 = h.cQ[n2];
                aK[] aKArray = aK2.a.b;
                if (n3 > 0 && aKArray != null && n3 <= aKArray.length && aKArray[n3 - 1] != null) {
                    aK aK3 = aKArray[n3 - 1];
                    if (aK3.og == n3) {
                        int n4 = h.cP[n2];
                        aK2 = aK3;
                        h.cP[n2] = aK2.Q;
                        if (h.yi == n4) {
                            h.yi = aK2.Q;
                        }
                    }
                }
                aK2.az = 0L;
                long l3 = h.m[n2];
                long l4 = l3 - l2;
                if (l3 > l2 && aK2.oh > 0 && l4 <= (long)aK2.oh) {
                    aK2.az = l3 - (long)aK2.oh;
                } else if (l3 != 0L) {
                    h.m[n2] = 0L;
                }
                aK2.S = (short)(h.cR[n2] < 0 ? 0 : (h.cR[n2] > 1000 ? 1000 : h.cR[n2]));
                c_02.var_a_O_a.b(aK2);
                if (aK2.a.gF >= 1 && aK2.a.gF <= 4 && (aK2.a.gD == 0 || aK2.og > 0)) {
                    c_02.var_a_O_b.b(aK2);
                }
                if (aK2.Q == h.yi) {
                    c_02.var_a_aK_a = aK2;
                }
            }
            ++n2;
        }
        if (c_02.var_a_aK_a == null && c_02.var_a_O_b.size() > 0) {
            c_02.var_a_aK_a = (aK)c_02.var_a_O_b.elementAt(0);
        }
        if (c_02.var_a_aK_a != null) {
            h.yi = c_02.var_a_aK_a.Q;
            c_02.var_int_X = c_02.var_a_aK_a.a.K;
        }
    }

    public static void E(H h) {
        if (h != null) {
            I.e(h, c_0.a_c_0_a());
        }
    }

    private static void f(H h, c_0 c_02) {
        c_0.var_short_arr_b = e.z;
        c_0.var_short_arr_c = e.A;
        c_02.var_int_ab = h.yg > 0 ? h.yg : 1;
        c_02.var_short_j = (short)(h.yh > 0 ? h.yh : 1);
        am.var_long_arr_c = new long[]{1000L, 3000L, 15000L, 40000L, 90000L, 170000L, 340000L, 700000L, 1500000L, 15000000L, 150000000L, 1500000000L, 5000000000L, 10000000000L, 40000000000L, 50010000000L, 60010000000L, 70010000000L, 80010000000L, 100010000000L, 120000000000L, 160000000000L};
        c_02.var_java_lang_String_arr_a = I.a(h.aX);
        if (x_0.int_a("isPaintAura2") < 0) {
            x_0.b("isPaintAura2", 1);
            c_0.var_boolean_an = true;
        }
        c_02.void_m();
        c_02.var_java_lang_String_i = c_02.var_java_lang_String_arr_a[c_02.var_int_J];
    }

    private static String[] a(byte by2) {
        String string = by2 == 1 ? "Nam\u1ebfc" : (by2 == 2 ? "Xayda" : "Tr\u00e1i \u0110\u1ea5t");
        String string2 = by2 == 0 ? "nh\u00e2n" : string;
        return new String[]{"T\u00e2n th\u1ee7", "T\u1eadp s\u1ef1 s\u01a1 c\u1ea5p", "T\u1eadp s\u1ef1 trung c\u1ea5p", "T\u1eadp s\u1ef1 cao c\u1ea5p", "T\u00e2n binh", "Chi\u1ebfn binh", "Chi\u1ebfn binh cao c\u1ea5p", "V\u1ec7 binh", "V\u1ec7 binh ho\u00e0ng gia", "Si\u00eau " + string2 + " c\u1ea5p 1", "Si\u00eau " + string2 + " c\u1ea5p 2", "Si\u00eau " + string2 + " c\u1ea5p 3", "Si\u00eau " + string2 + " c\u1ea5p 4", "Th\u1ea7n " + string + " c\u1ea5p 1", "Th\u1ea7n " + string + " c\u1ea5p 2", "Th\u1ea7n " + string + " c\u1ea5p 3", "Gi\u1edbi V\u01b0\u01a1ng Th\u1ea7n c\u1ea5p 1", "Gi\u1edbi V\u01b0\u01a1ng Th\u1ea7n c\u1ea5p 2", "Gi\u1edbi V\u01b0\u01a1ng Th\u1ea7n c\u1ea5p 3", "Mr. Hollywood c\u1ea5p 1", "Mr. Hollywood c\u1ea5p 2", "Mr. Hollywood c\u1ea5p 3"};
    }

    private static void g(H h, c_0 c_02) {
        int n2 = 0;
        while (n2 < h.cP.length) {
            h.cP[n2] = -1;
            h.cQ[n2] = 0;
            h.m[n2] = 0L;
            h.cR[n2] = 0;
            ++n2;
        }
        n2 = c_02.var_a_O_a == null ? 0 : c_02.var_a_O_a.size();
        int n3 = 0;
        while (n3 < n2 && n3 < h.cP.length) {
            aK aK2 = (aK)c_02.var_a_O_a.elementAt(n3);
            if (aK2 != null) {
                h.cP[n3] = aK2.Q;
                h.cQ[n3] = aK2.og;
                h.cR[n3] = aK2.S;
                long l2 = aK2.az + (long)aK2.oh;
                long l3 = ServerGameClock.nowMillis();
                if (aK2.az > 0L && aK2.oh > 0 && l2 > l3 && l2 - l3 <= (long)aK2.oh) {
                    h.m[n3] = l2;
                }
            }
            ++n3;
        }
        h.yi = c_02.var_a_aK_a == null ? -1 : (int)c_02.var_a_aK_a.Q;
    }

    private static int d(long l2) {
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (l2 < Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        return (int)l2;
    }
}

