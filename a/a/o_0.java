/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.I;
import a.a.W;
import a.a.aa;
import a.a.n;
import a.a.p;
import a.a.p_0;
import a.a.r_0;
import a.a.s_0;
import a.a.x;
import a.a.x_0;
import a.a.y;
import a.ab;
import a.am;
import a.c_0;
import a.q;

/*
 * Renamed from a.a.o
 */
public final class o_0 {
    private o_0() {
    }

    public static void fJ() {
        c_0 c_02;
        r_0 r_02 = r_0.a();
        if (!r_02.au()) {
            System.out.println(">> OFFLINE: no player, waiting for create character");
            return;
        }
        H h = r_02.var_a_a_H_b;
        r_02.gE = false;
        System.out.println(">> OFFLINE: enterGame name=" + h.r + " map=" + h.vP);
        am.a_am_a();
        p_0.gt();
        c_0.void_n();
        am.o = c_02 = c_0.a_c_0_a();
        c_02.var_java_lang_String_h = h.r;
        c_02.var_int_E = h.yk;
        c_02.var_int_y = 1;
        c_02.var_int_x = 1;
        c_0.var_boolean_H = false;
        c_02.var_a_q_a = new q();
        c_02.var_a_ab_arr_c = new ab[6];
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
        int n2 = h.aX;
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 > 2) {
            n2 = 2;
        }
        c_02.var_int_D = n2;
        c_02.aB = h.xu;
        c_02.L();
        System.out.println(">>>>>> OFFLINE PLAYER PARTS head=" + c_02.aB + " body=" + c_02.aD + " leg=" + c_02.aC);
        n.fI();
        y.fI();
        am.dL = h.gL;
        I.C(h);
        x.b(h, true);
        s_0.fO();
        W.C(h);
        am.cX();
        r_0 r_03 = r_02;
        H h2 = h;
        c_0 c_03 = c_02;
        if (!aa.a(h, c_02, new p(r_03, h2, c_03))) {
            return;
        }
    }

    private static void a(r_0 r_02, H h, c_0 c_02) {
        c_0.a(true);
        r_02.gE = true;
        x.w(h);
        x.x(h);
        x.r(h);
        x.s(h);
        x.u(h);
        System.out.println(">>>> OFFLINE SPAWN READY pos=" + c_02.var_int_p + "," + c_02.var_int_q + " cam=" + am.kZ + "," + am.la);
        x_0.gF();
    }

    static void b(r_0 r_02, H h, c_0 c_02) {
        o_0.a(r_02, h, c_02);
    }
}

