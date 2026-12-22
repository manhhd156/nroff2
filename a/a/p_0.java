/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.D;
import a.O;
import a.W;
import a.a.H;
import a.a.I;
import a.a.V;
import a.a.Z;
import a.a.aa;
import a.a.d_0;
import a.a.e_0;
import a.a.h_0;
import a.a.k_0;
import a.a.l;
import a.a.q_0;
import a.a.r_0;
import a.a.u_0;
import a.a.w_0;
import a.a.x;
import a.a.x_0;
import a.aE;
import a.aK;
import a.aV;
import a.aZ;
import a.af;
import a.ai_0;
import a.al;
import a.am;
import a.ap_0;
import a.bK;
import a.bW;
import a.ba;
import a.bl_0;
import a.c_0;
import a.l_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import patch.Bind23Runtime;
import patch.BuffOrder;
import patch.ChocolateFood;
import patch.CollectionOptionRuntime;
import patch.RabbitWorldBossHub;
import patch.ServerGameClock;
import patch.SkillBuffHud;
import patch.TM;
import patch.TenshinAvatar;

/*
 * Renamed from a.a.P
 */
public final class p_0
implements aE {
    private static final p_0 a = new p_0();
    private static final int zt = 1;
    private static final int zu = 2;
    private static final int zv = 3;
    private static final int zw = 4;
    private static final long[] q = new long[]{900000L, 1800000L, 3600000L, 86400000L, 259200000L, 604800000L, 1296000000L};
    private static final int zx = 19;
    private static final int zy = 13;
    private static final int zz = 21;
    private static final int zA = 8;
    private static long co;
    private static int wL;
    private static boolean gP;
    private static long cp;
    private static int zB;
    private static boolean gQ;
    private static long cq;
    private static int zC;
    private static long cr;
    private static aK d;
    private static int zD;
    private static int zE;
    private static final long[] r;
    private static int zF;
    private static int zG;
    private static int zH;
    private static aK e;
    private static long cs;
    private static boolean gR;
    private static int zI;
    private static long ct;
    private static boolean gS;
    private static int zJ;
    private static int zK;
    private static int zL;
    private static boolean gT;
    private static long cu;
    private static m l;
    private static long cv;
    private static int zM;
    private static int zN;
    private static long cw;
    private static aK f;
    private static int zO;
    private static int zP;
    private static byte bd;
    private static final m[] b;
    private static final int[] cX;
    private static final long[] s;
    private static final int[] cY;
    private static final long[] t;
    private static final c_0[] g;
    private static final int[] cZ;
    private static final long[] u;
    private static final int[] da;
    private static final long[] v;
    private static m skill$bind23Mob;
    private static c_0 skill$bind23Char;
    private static long skill9CooldownUntilNative;

    static {
        zC = -1;
        zD = -1;
        zE = Integer.MIN_VALUE;
        r = new long[2];
        zF = -1;
        zG = -1;
        zH = Integer.MIN_VALUE;
        zJ = -1;
        zK = -1;
        zL = -1;
        zN = -1;
        zO = -1;
        zP = -1;
        bd = 1;
        b = new m[32];
        cX = new int[32];
        s = new long[32];
        cY = new int[32];
        t = new long[32];
        g = new c_0[16];
        cZ = new int[16];
        u = new long[16];
        da = new int[16];
        v = new long[16];
    }

    private p_0() {
    }

    public static void go() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        p_0.c(h, true);
        if (h.yj < 0) {
            a.a.O.gm();
            return;
        }
        long l2 = h.bW - ServerGameClock.nowMillis();
        if (l2 < 0L) {
            l2 = 0L;
        }
        O o = new O("learn skill");
        o.b(new bl_0("H\u1ecdc c\u1ea5p t\u1ed1c\n" + p_0.int_e(l2) + " ng\u1ecdc", a, 1, null));
        o.b(new bl_0("Hu\u1ef7 h\u1ecdc\nho\u00e0n 50% ti\u1ec1m n\u0103ng", a, 2, null));
        o.b(new bl_0("B\u1ecf qua", a, 0, null));
        ai_0.var_a_aD_a.a(o);
        e_0.B("Con \u0111ang h\u1ecdc k\u1ef9 n\u0103ng " + p_0.m(h.yj) + "\nTh\u1eddi gian c\u00f2n l\u1ea1i " + p_0.java_lang_String_e(l2));
    }

    public static void tm$masterTalk() {
        O o = new O("master talk");
        o.b(new bl_0("Nhi\u1ec7m v\u1ee5", a, 4, null));
        o.b(new bl_0("H\u1ecdc\nK\u1ef9 n\u0103ng", a, 3, null));
        ai_0.var_a_aD_a.a(o);
    }

    public void a(int n2, Object object) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        if (n2 == 3) {
            p_0.go();
            return;
        }
        if (n2 == 4) {
            Z.B(x_0.g(h));
            return;
        }
        if (n2 == 1) {
            if (h.yj < 0) {
                return;
            }
            int n3 = p_0.int_e(h.bW - ServerGameClock.nowMillis());
            if (h.xv < n3) {
                e_0.B("B\u1ea1n kh\u00f4ng c\u00f3 \u0111\u1ee7 ng\u1ecdc");
                return;
            }
            h.xv -= n3;
            c_0.a_c_0_a().var_int_U = h.xv;
            c_0.a_c_0_a().var_java_lang_String_f = af.d(h.xv);
            h.bW = ServerGameClock.nowMillis();
            p_0.c(h, true);
            return;
        }
        if (n2 == 2) {
            if (h.yj < 0) {
                return;
            }
            long l2 = h.bV / 2L;
            h.bU += l2;
            c_0.a_c_0_a().var_long_i = h.bU;
            p_0.G(h);
            e_0.B("\u0110\u00e3 hu\u1ef7 h\u1ecdc k\u1ef9 n\u0103ng v\u00e0 nh\u1eadn l\u1ea1i " + l2 + " ti\u1ec1m n\u0103ng");
        }
    }

    public static boolean L(int n2) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return true;
        }
        p_0.c(h, true);
        if (h.yj >= 0) {
            p_0.go();
            return true;
        }
        aK aK2 = p_0.a_aK_a(n2);
        int[] nArray = p_0.b(n2);
        if (aK2 == null || nArray == null) {
            e_0.B("S\u00e1ch k\u1ef9 n\u0103ng kh\u00f4ng ph\u00f9 h\u1ee3p");
            return true;
        }
        int n3 = p_0.j(h, nArray[0]);
        if (nArray[1] != n3 + 1) {
            e_0.B(n3 >= nArray[1] ? "K\u1ef9 n\u0103ng \u0111\u00e3 h\u1ecdc" : "H\u00e3y h\u1ecdc c\u1ea5p " + (n3 + 1) + " tr\u01b0\u1edbc");
            return true;
        }
        bK bK2 = bW.a((short)n2);
        if (bK2 != null && h.bT < (long)bK2.tF) {
            e_0.B("S\u1ee9c m\u1ea1nh kh\u00f4ng \u0111\u1ee7 y\u00eau c\u1ea7u");
            return true;
        }
        long l2 = aK2.ay;
        if (h.bU < l2) {
            e_0.B("Kh\u00f4ng \u0111\u1ee7 ti\u1ec1m n\u0103ng");
            return true;
        }
        h.bU -= l2;
        c_0.a_c_0_a().var_long_i = h.bU;
        h.yj = n2;
        h.bV = l2;
        int n4 = nArray[1];
        h.bW = ServerGameClock.nowMillis() + q[n4 > 7 ? 6 : n4 - 1];
        ai_0.var_a_aa_0_a.bJ();
        e_0.B("B\u1eaft \u0111\u1ea7u h\u1ecdc " + p_0.m(n2) + " c\u1ea5p " + n4);
        System.out.println(">>>> OFFLINE SKILL: lesson item=" + n2 + " cost=" + l2 + " finish=" + h.bW);
        return true;
    }

    public static void d() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        p_0.c(h, true);
        long l2 = ServerGameClock.nowMillis();
        p_0.h(l2);
        p_0.i(l2);
        p_0.j(l2);
        p_0.k(l2);
        p_0.void_h(h, l2);
    }

    public static void gq() {
        gT = false;
        gS = false;
        zL = -1;
        zK = -1;
        zJ = -1;
    }

    public static void gr() {
        gS = false;
        zL = -1;
        zK = -1;
        zJ = -1;
        p_0.gC();
    }

    public static void gs() {
        p_0.gC();
    }

    public static void fA() {
        if (l != null && ServerGameClock.nowMillis() >= cv && !x.boolean_h(r_0.a().var_a_a_H_b, 132)) {
            p_0.gz();
        }
        p_0.gw();
        p_0.gx();
        p_0.gy();
        p_0.s(false);
        zI = 0;
        ct = 0L;
        int n2 = 0;
        while (n2 < b.length) {
            if (b[n2] != null) {
                p_0.b[n2].aq = false;
            }
            p_0.b[n2] = null;
            p_0.cX[n2] = 0;
            p_0.s[n2] = 0L;
            p_0.cY[n2] = 0;
            p_0.t[n2] = 0L;
            ++n2;
        }
        n2 = 0;
        while (n2 < g.length) {
            if (g[n2] != null) {
                p_0.g[n2].var_boolean_aq = false;
            }
            p_0.g[n2] = null;
            p_0.cZ[n2] = 0;
            p_0.u[n2] = 0L;
            p_0.da[n2] = 0;
            p_0.v[n2] = 0L;
            ++n2;
        }
    }

    public static void gt() {
        p_0.gz();
        u_0.fT();
    }

    public static void gu() {
        if (l == null) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        if (l2 >= cv && !x.boolean_h(r_0.a().var_a_a_H_b, 132)) {
            p_0.gz();
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return;
        }
        c_02.var_a_m_b = l;
        p_0.l.aJ = true;
        p_0.l.cp = p_0.l.cC = c_02.var_int_p;
        p_0.l.cq = p_0.l.cD = c_02.var_int_q - 40;
        p_0.l.cy = 2;
        p_0.l.cB = 0;
        p_0.l.cA = 0;
        p_0.l.cz = 0;
        p_0.l.aK = false;
        boolean bl2 = false;
        int n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            if (am.var_a_O_X.elementAt(n2) == l) {
                bl2 = true;
                break;
            }
            ++n2;
        }
        if (!bl2) {
            am.var_a_O_X.b(l);
        }
        System.out.println(">>>> OFFLINE MOBME: restored after map change, remain=" + (cv - l2) + "ms");
    }

    public static void gv() {
        c_0 c_02 = c_0.a_c_0_a();
        p_0.s(true);
        zI = 0;
        ct = 0L;
        if (c_02 != null) {
            c_02.var_boolean_aa = false;
            c_02.var_byte_n = 0;
        }
        p_0.aE(13);
        p_0.gC();
    }

    private static void c(H h, boolean bl2) {
        if (h.yj < 0 || h.bW > ServerGameClock.nowMillis()) {
            return;
        }
        int n2 = h.yj;
        aK aK2 = p_0.a_aK_a(n2);
        int[] nArray = p_0.b(n2);
        if (aK2 != null && nArray != null) {
            int n3 = p_0.d(h, nArray[0]);
            if (n3 < 0) {
                n3 = p_0.o(h);
            }
            if (n3 >= 0) {
                int n4 = h.cP[n3];
                h.cP[n3] = aK2.Q;
                h.cQ[n3] = aK2.og;
                h.cR[n3] = 0;
                h.m[n3] = 0L;
                if (h.yi == n4 || h.yi < 0) {
                    h.yi = aK2.Q;
                }
                I.E(h);
                if (bl2) {
                    e_0.B("\u0110\u00e3 h\u1ecdc " + p_0.m(n2) + " c\u1ea5p " + nArray[1]);
                }
                System.out.println(">>>> OFFLINE SKILL: learned template=" + nArray[0] + " level=" + nArray[1]);
            }
        }
        p_0.G(h);
    }

    private static void G(H h) {
        h.yj = -1;
        h.bV = 0L;
        h.bW = -1L;
    }

    public static boolean a(int n2, H h) {
        int[] nArray = p_0.b(n2);
        if (nArray == null || h == null) {
            return false;
        }
        bK bK2 = bW.a((short)n2);
        if (bK2 == null || bK2.aL != h.aX) {
            return false;
        }
        return nArray[1] == p_0.j(h, nArray[0]) + 1;
    }

    public static long long_a(int n2) {
        aK aK2 = p_0.a_aK_a(n2);
        return aK2 == null ? 0L : aK2.ay;
    }

    private static aK a_aK_a(int n2) {
        byte by2;
        int[] nArray = p_0.b(n2);
        if (nArray == null) {
            return null;
        }
        q_0.fI();
        H h = r_0.a().var_a_a_H_b;
        byte by3 = by2 = h == null ? (byte)0 : h.aX;
        if (am.var_a_bH_arr_a == null || by2 < 0 || by2 >= am.var_a_bH_arr_a.length) {
            return null;
        }
        W[] wArray = am.var_a_bH_arr_a[by2].a;
        int n3 = 0;
        while (n3 < wArray.length) {
            if (wArray[n3] != null && wArray[n3].K == nArray[0]) {
                return nArray[1] > 0 && nArray[1] <= wArray[n3].b.length ? wArray[n3].b[nArray[1] - 1] : null;
            }
            ++n3;
        }
        return null;
    }

    private static int j(H h, int n2) {
        int n3 = p_0.d(h, n2);
        if (n3 < 0) {
            return 0;
        }
        aK aK2 = al.a((short)h.cP[n3]);
        int n4 = h.cQ[n3];
        int n5 = aK2 == null ? 0 : aK2.og;
        return n4 > n5 ? n4 : n5;
    }

    private static int d(H h, int n2) {
        int n3 = 0;
        while (n3 < h.cP.length) {
            aK aK2;
            if (h.cP[n3] >= 0 && (aK2 = al.a((short)h.cP[n3])) != null && aK2.a != null && aK2.a.K == n2) {
                return n3;
            }
            ++n3;
        }
        return -1;
    }

    private static int o(H h) {
        int n2 = 0;
        while (n2 < h.cP.length) {
            if (h.cP[n2] < 0) {
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    public static int[] b(int n2) {
        if (n2 >= 66 && n2 <= 72) {
            int[] nArray = new int[2];
            nArray[1] = n2 - 65;
            return nArray;
        }
        if (n2 >= 79 && n2 <= 84) {
            return new int[]{2, n2 - 78};
        }
        if (n2 == 86) {
            return new int[]{2, 7};
        }
        if (n2 >= 87 && n2 <= 93) {
            return new int[]{4, n2 - 86};
        }
        if (n2 >= 94 && n2 <= 100) {
            return new int[]{1, n2 - 93};
        }
        if (n2 >= 101 && n2 <= 107) {
            return new int[]{3, n2 - 100};
        }
        if (n2 >= 108 && n2 <= 114) {
            return new int[]{5, n2 - 107};
        }
        if (n2 >= 115 && n2 <= 121) {
            return new int[]{6, n2 - 114};
        }
        if (n2 >= 122 && n2 <= 128) {
            return new int[]{7, n2 - 121};
        }
        if (n2 >= 129 && n2 <= 135) {
            return new int[]{8, n2 - 128};
        }
        if (n2 >= 300 && n2 <= 306) {
            return new int[]{9, n2 - 299};
        }
        if (n2 >= 307 && n2 <= 313) {
            return new int[]{10, n2 - 306};
        }
        if (n2 >= 314 && n2 <= 320) {
            return new int[]{13, n2 - 313};
        }
        if (n2 >= 321 && n2 <= 327) {
            return new int[]{14, n2 - 320};
        }
        if (n2 >= 328 && n2 <= 334) {
            return new int[]{11, n2 - 327};
        }
        if (n2 >= 335 && n2 <= 341) {
            return new int[]{12, n2 - 334};
        }
        if (n2 >= 434 && n2 <= 440) {
            return new int[]{19, n2 - 433};
        }
        if (n2 >= 474 && n2 <= 480) {
            return new int[]{18, n2 - 473};
        }
        if (n2 >= 481 && n2 <= 487) {
            return new int[]{17, n2 - 480};
        }
        if (n2 >= 488 && n2 <= 494) {
            return new int[]{20, n2 - 487};
        }
        if (n2 >= 495 && n2 <= 501) {
            return new int[]{22, n2 - 494};
        }
        if (n2 >= 502 && n2 <= 508) {
            return new int[]{23, n2 - 501};
        }
        if (n2 >= 509 && n2 <= 515) {
            return new int[]{21, n2 - 508};
        }
        return null;
    }

    private static String m(int n2) {
        int[] nArray = p_0.b(n2);
        if (nArray == null) {
            return "k\u1ef9 n\u0103ng";
        }
        aK aK2 = p_0.a_aK_a(n2);
        return aK2 == null || aK2.a == null ? "k\u1ef9 n\u0103ng" : aK2.a.H;
    }

    private static int int_e(long l2) {
        if (l2 < 0L) {
            l2 = 0L;
        }
        long l3 = 5L;
        if (l2 / 600000L >= 2L) {
            l3 += l2 / 600000L;
        }
        return l3 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l3;
    }

    private static String java_lang_String_e(long l2) {
        long l3 = (l2 + 999L) / 1000L;
        long l4 = l3 / 86400L;
        long l5 = (l3 %= 86400L) / 3600L;
        long l6 = (l3 %= 3600L) / 60L;
        return String.valueOf(l4 > 0L ? String.valueOf(l4) + " ng\u00e0y " : "") + (l5 > 0L ? String.valueOf(l5) + " gi\u1edd " : "") + (l6 > 0L ? String.valueOf(l6) + " ph\u00fat " : "") + (l3 %= 60L) + " gi\u00e2y";
    }

    public static boolean y(byte[] byArray) {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_a_aK_a == null || c_02.var_a_aK_a.a == null) {
            return true;
        }
        byte by2 = c_02.var_a_aK_a.a.K;
        int n2 = c_02.var_a_aK_a.og;
        int n3 = byArray == null || byArray.length == 0 ? -1 : byArray[0];
        boolean bl2 = false;
        if (by2 == 6 || by2 == 7 || by2 == 12 || by2 == 13 || by2 == 14 || by2 == 19 || by2 == 21 || by2 == 8 && n3 != 3) {
            p_0.skill$clearNativeBind23();
        }
        if (by2 >= 24 && by2 <= 26 && n3 == 20) {
            p_0.a(c_02.var_a_aK_a, byArray);
        } else if ((by2 == 10 || by2 == 11) && n3 == 4) {
            long l2;
            long l3;
            long l4 = ServerGameClock.nowMillis();
            H h = r_0.a().var_a_a_H_b;
            long l5 = l3 = by2 == 11 && h != null ? (long)h.xG : c_02.var_long_b;
            if (by2 == 11 && l3 <= 0L) {
                p_0.gw();
                c_02.var_long_b = 0L;
                c_02.var_a_aK_a.az = 0L;
                c_02.var_a_aK_a.eF = false;
                c_02.R();
                e_0.B("Kh\u00f4ng \u0111\u1ee7 KI \u0111\u1ec3 s\u1eed d\u1ee5ng k\u1ef9 n\u0103ng");
            } else if (zC == by2) {
                p_0.p(c_02);
            } else if (!p_0.b(c_02.var_a_aK_a, l4)) {
                if (p_0.boolean_a(c_02.var_a_aK_a, l4)) {
                    p_0.p(c_02);
                } else {
                    p_0.gw();
                    c_02.var_a_aK_a.az = 0L;
                    c_02.var_a_aK_a.eF = false;
                    c_02.R();
                }
            } else {
                l2 = p_0.long_a(c_02.var_a_aK_a);
                c_02.var_a_aK_a.az = l2 - (long)c_02.var_a_aK_a.oh;
                c_02.R();
            }
            if (by2 == 11 && l3 > 0L) {
                l2 = c_02.var_long_e > 0L ? c_02.var_long_e : l3;
                c_02.var_long_b = l3 > l2 ? l2 : l3;
            }
        } else if ((by2 == 10 || by2 == 11) && n3 == 5) {
            p_0.gw();
        } else if (by2 == 6) {
            p_0.av(n2);
            bl2 = true;
        } else if (by2 == 8 && n3 == 3) {
            p_0.gA();
        } else if (by2 == 8) {
            p_0.ay(n2);
            bl2 = true;
        } else if (by2 == 13) {
            p_0.aB(n2);
            bl2 = true;
        } else if (by2 == 14) {
            p_0.aC(n2);
            bl2 = true;
        } else if (by2 == 19) {
            p_0.az(n2);
            bl2 = true;
        } else if (by2 == 21) {
            p_0.aA(n2);
            bl2 = true;
        } else if (by2 == 7) {
            p_0.ax(n2);
            bl2 = true;
        } else if (by2 == 12) {
            p_0.aw(n2);
            bl2 = true;
        }
        if (bl2) {
            u_0.d(c_02.var_a_aK_a);
        }
        p_0.gD();
        return true;
    }

    public static boolean boolean_a(aK aK2) {
        if (aK2 == null) {
            return true;
        }
        if (aK2.a == null) {
            return true;
        }
        byte by2 = aK2.a.K;
        if (by2 == 14) {
            return false;
        }
        if (by2 == 9) {
            c_0 c_02 = c_0.a_c_0_a();
            H h = r_0.a().var_a_a_H_b;
            long l2 = w_0.scaleKaioPlayerCost(c_02.var_long_d / 10L, h, aK2);
            if (c_02.var_long_c <= l2) {
                e_0.B("Kh\u00f4ng \u0111\u1ee7 HP \u0111\u1ec3 d\u00f9ng Kaioken");
                return false;
            }
            c_02.var_long_c -= l2;
            p_0.gD();
        }
        return true;
    }

    public static boolean a(aK aK2, int n2) {
        if (!p_0.b(aK2)) {
            return false;
        }
        if (p_0.a(aK2, n2, Integer.MIN_VALUE)) {
            return false;
        }
        if (!p_0.c(aK2)) {
            return true;
        }
        if (zD < 0 && zE == Integer.MIN_VALUE) {
            zD = n2;
        }
        return true;
    }

    public static boolean b(aK aK2, int n2) {
        if (!p_0.b(aK2)) {
            return false;
        }
        if (p_0.a(aK2, -1, n2)) {
            return false;
        }
        if (!p_0.c(aK2)) {
            return true;
        }
        if (zD < 0 && zE == Integer.MIN_VALUE) {
            zE = n2;
        }
        return true;
    }

    public static void void_e(aK aK2) {
        if (aK2 == null || aK2.a == null) {
            return;
        }
        u_0.d(aK2);
        byte by2 = aK2.a.K;
        if (by2 != 10 && by2 != 11) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return;
        }
        if (by2 == 11) {
            c_02.var_long_b = 0L;
        } else {
            long l2;
            H h = r_0.a().var_a_a_H_b;
            long l3 = h == null ? c_02.var_long_b : (long)h.xG;
            if (l3 >= (l2 = c_02.var_long_e * (long)aK2.ok / 100L)) {
                l3 -= l2;
            }
            c_02.var_long_b = l3;
        }
        p_0.gD();
    }

    private static boolean b(aK aK2) {
        if (aK2 == null || aK2.a == null) {
            return false;
        }
        byte by2 = aK2.a.K;
        return by2 == 10 || by2 == 11;
    }

    private static boolean c(aK aK2) {
        H h;
        byte by2 = aK2.a.K;
        if (by2 == 11 && ((h = r_0.a().var_a_a_H_b) == null || h.xG <= 0)) {
            return false;
        }
        if (zC != by2 || cr <= 0L) {
            long l2 = ServerGameClock.nowMillis();
            if (p_0.b(aK2, l2)) {
                return false;
            }
            if (!p_0.boolean_a(aK2, l2)) {
                return false;
            }
        }
        d = aK2;
        return true;
    }

    private static boolean boolean_a(aK aK2, long l2) {
        int n2;
        H h;
        byte by2 = aK2.a.K;
        if (by2 == 10) {
            long l3;
            c_0 c_02 = c_0.a_c_0_a();
            h = r_0.a().var_a_a_H_b;
            long l4 = h == null ? c_02.var_long_b : (long)h.xG;
            if (l4 < (l3 = c_02.var_long_e * (long)aK2.ok / 100L)) {
                e_0.B("Kh\u00f4ng \u0111\u1ee7 KI \u0111\u1ec3 s\u1eed d\u1ee5ng k\u1ef9 n\u0103ng");
                return false;
            }
            c_02.var_long_b = l4;
        }
        zC = by2;
        cr = l2 + (by2 == 10 ? 4000L : 3000L);
        d = aK2;
        int n3 = by2 == 10 ? 0 : 1;
        p_0.r[n3] = l2 + (long)TenshinAvatar.adjustCooldown(aK2.oh, by2);
        aK2.az = l2;
        h = r_0.a().var_a_a_H_b;
        int n4 = n2 = h == null ? -1 : p_0.d(h, (int)by2);
        if (h != null && n2 >= 0) {
            h.m[n2] = r[n3];
        }
        System.out.println(">>>> OFFLINE SKILL: charged template=" + by2 + " cooldownUntil=" + r[n3]);
        return true;
    }

    private static boolean b(aK aK2, long l2) {
        return p_0.b(aK2) && l2 < p_0.long_a(aK2);
    }

    private static long long_a(aK aK2) {
        int n2;
        if (!p_0.b(aK2)) {
            return 0L;
        }
        byte by2 = aK2.a.K;
        long l2 = r[by2 == 10 ? 0 : 1];
        H h = r_0.a().var_a_a_H_b;
        int n3 = n2 = h == null ? -1 : p_0.d(h, (int)by2);
        if (h != null && n2 >= 0 && h.m[n2] > l2) {
            l2 = h.m[n2];
        }
        return l2;
    }

    public static void void_a(aK aK2, long l2) {
        if (!p_0.b(aK2)) {
            return;
        }
        p_0.r[(var3_2 = aK2.a.K) == 10 ? 0 : 1] = l2;
    }

    private static void h(long l2) {
        if (zF >= 0) {
            if (l2 >= cs) {
                int n2 = zG;
                int n3 = zH;
                int n4 = zF;
                aK aK2 = e;
                p_0.gx();
                boolean bl2 = n2 >= 0 ? h_0.c(n2, aK2) : n3 != Integer.MIN_VALUE && h_0.a(n3, aK2);
                System.out.println(">>>> OFFLINE SKILL: charged visual fallback template=" + n4 + " hit=" + bl2);
            }
            return;
        }
        if (zC < 0 || cr <= 0L || l2 < cr) {
            return;
        }
        if (zD < 0 && zE == Integer.MIN_VALUE) {
            p_0.p(c_0.a_c_0_a());
            if (zD < 0 && zE == Integer.MIN_VALUE && l2 < cr + 6000L) {
                return;
            }
        }
        int n5 = zD;
        int n6 = zE;
        aK aK3 = d;
        int n7 = zC;
        p_0.gw();
        c_0 c_02 = c_0.a_c_0_a();
        zF = n7;
        zG = n5;
        zH = n6;
        e = aK3;
        cs = l2 + 2500L;
        p_0.d(c_02, n5, n6);
        boolean bl3 = false;
        if (c_02 != null && aK3 != null && aK3.Q >= 0 && am.var_a_bo_0_arr_a != null && aK3.Q < am.var_a_bo_0_arr_a.length) {
            int n8 = ba.c(c_02.var_int_p, c_02.var_int_q, 2) ? 0 : 1;
            bl3 = c_02.boolean_a(am.var_a_bo_0_arr_a[aK3.Q], n8);
        }
        if (!bl3) {
            cs = l2;
        }
        System.out.println(">>>> OFFLINE SKILL: charged template=" + n7 + " native release paint=" + bl3);
    }

    private static void p(c_0 c_02) {
        if (c_02 == null || zD >= 0 || zE != Integer.MIN_VALUE) {
            return;
        }
        if (c_02.var_a_c_0_a != null && c_02.var_a_c_0_a != c_02 && c_02.var_a_c_0_a.var_long_c > 0L && c_02.var_a_c_0_a.var_int_y != -114) {
            zE = c_02.var_a_c_0_a.var_int_y;
        } else if (c_02.var_a_m_a != null && c_02.var_a_m_a.var_long_B > 0L) {
            zD = c_02.var_a_m_a.cF;
        }
    }

    private static void gw() {
        zC = -1;
        cr = 0L;
        d = null;
        zD = -1;
        zE = Integer.MIN_VALUE;
    }

    private static boolean a(aK aK2, int n2, int n3) {
        if (zF < 0 || aK2 == null || aK2.a == null || aK2.a.K != zF) {
            return false;
        }
        if (n2 >= 0 && n2 != zG || n3 != Integer.MIN_VALUE && n3 != zH) {
            return false;
        }
        int n4 = zF;
        p_0.gx();
        System.out.println(">>>> OFFLINE SKILL: charged native impact template=" + n4);
        return true;
    }

    private static void gx() {
        zF = -1;
        zG = -1;
        zH = Integer.MIN_VALUE;
        e = null;
        cs = 0L;
    }

    private static void a(aK aK2, byte[] byArray) {
        int n2;
        Object object;
        if (aK2 == null || zN >= 0) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (l2 < skill9CooldownUntilNative) {
            return;
        }
        int n3 = aK2.oh;
        if (n3 > 0) {
            skill9CooldownUntilNative = l2 + (long)n3;
            aK2.az = l2;
        }
        if (aK2 == null || zN >= 0) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        byte by2 = aK2.a.K;
        try {
            object = new DataInputStream(new ByteArrayInputStream(byArray));
            ((DataInputStream)object).readByte();
            ((DataInputStream)object).readByte();
            ((DataInputStream)object).readShort();
            ((DataInputStream)object).readShort();
            bd = ((DataInputStream)object).readByte();
            zO = ((DataInputStream)object).readShort();
            zP = ((DataInputStream)object).readShort();
        }
        catch (Exception exception) {
            bd = (byte)c_02.var_int_x;
            zO = -1;
            zP = -1;
        }
        zN = by2;
        f = aK2;
        cw = ServerGameClock.nowMillis() + 2000L;
        if (aK2.S < 1000) {
            aK2.S = (short)(aK2.S + 1);
        }
        int n4 = n2 = (object = r_0.a().var_a_a_H_b) == null ? -1 : p_0.d((H)object, (int)by2);
        if (object != null && n2 >= 0) {
            ((H)object).cR[n2] = aK2.S;
        }
        p_0.skill9AutoLevel(aK2, (H)object, n2);
        byte by3 = (byte)(by2 == 24 ? 1 : (by2 == 25 ? 2 : 3));
        c_02.a(by2, false, by3, (byte)0, bd, (short)2000, (byte)0);
        System.out.println(">>>> OFFLINE SKILL: special prepare template=" + by2);
    }

    private static void i(long l2) {
        if (zN < 0 || l2 < cw) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        int n2 = zN;
        aK aK2 = f;
        int n3 = zO;
        int n4 = zP;
        byte by2 = bd;
        p_0.gy();
        if (c_02 == null || aK2 == null || c_02.var_long_c <= 0L) {
            return;
        }
        if (n3 < 0) {
            n3 = c_02.var_int_p + by2 * 400;
            n4 = c_02.var_int_q;
        }
        ap_0 ap_02 = new ap_0();
        ap_02.oU = n3;
        ap_02.oV = n4;
        ap_0[] ap_0Array = p_0.a(c_02, n2, aK2, by2);
        c_02.a(1, (short)n2, ap_02, (short)2000, (short)Math.max(80, aK2.oj), (byte)0, ap_0Array, (byte)0);
        int n5 = 0;
        while (n5 < ap_0Array.length) {
            ap_0 ap_03 = ap_0Array[n5];
            if (n2 == 26) {
                aV aV2;
                if (ap_03.av == 0) {
                    aV2 = p_0.c(ap_03.pe);
                    if (aV2 != null) {
                        p_0.b(aV2, aK2.og);
                    }
                } else {
                    aV2 = p_0.e(ap_03.pe);
                    if (aV2 != null) {
                        p_0.c((c_0)aV2, aK2.og);
                    }
                }
            } else if (ap_03.av == 0) {
                h_0.d(ap_03.pe, aK2);
            } else {
                h_0.b(ap_03.pe, aK2);
            }
            ++n5;
        }
        System.out.println(">>>> OFFLINE SKILL: special release template=" + n2 + " targets=" + ap_0Array.length);
    }

    private static ap_0[] a(c_0 c_02, int n2, aK aK2, byte by2) {
        ap_0 ap_02;
        int n3;
        aV aV2;
        ap_0[] ap_0Array = new ap_0[am.var_a_O_X.size() + am.U.size()];
        int n4 = 0;
        int n5 = n2 == 26 ? 500 : 400 + aK2.og;
        int n6 = n2 == 26 ? 500 : Math.max(80, aK2.oj);
        int n7 = 0;
        while (n7 < am.var_a_O_X.size()) {
            aV2 = (m)am.var_a_O_X.elementAt(n7);
            if (aV2 != null && aV2.var_long_B > 0L && !aV2.aJ) {
                n3 = (aV2.cp - c_02.var_int_p) * by2;
                if (n2 == 26 ? p_0.b(c_02.var_int_p, c_02.var_int_q, aV2.cp, aV2.cq) <= n5 : n3 >= 0 && n3 <= n5 && Math.abs(aV2.cq - c_02.var_int_q) <= n6) {
                    ap_02 = new ap_0();
                    ap_02.av = 0;
                    ap_02.pe = aV2.cF;
                    ap_0Array[n4++] = ap_02;
                }
            }
            ++n7;
        }
        n7 = 0;
        while (n7 < am.U.size()) {
            aV2 = (c_0)am.U.elementAt(n7);
            if (aV2 != null && aV2 != c_02 && ((c_0)aV2).var_long_c > 0L) {
                n3 = (((c_0)aV2).var_int_p - c_02.var_int_p) * by2;
                if (n2 == 26 ? p_0.b(c_02.var_int_p, c_02.var_int_q, ((c_0)aV2).var_int_p, ((c_0)aV2).var_int_q) <= n5 : n3 >= 0 && n3 <= n5 && Math.abs(((c_0)aV2).var_int_q - c_02.var_int_q) <= n6) {
                    ap_02 = new ap_0();
                    ap_02.av = 1;
                    ap_02.pe = ((c_0)aV2).var_int_y;
                    ap_0Array[n4++] = ap_02;
                }
            }
            ++n7;
        }
        ap_0[] ap_0Array2 = new ap_0[n4];
        System.arraycopy(ap_0Array, 0, ap_0Array2, 0, n4);
        return ap_0Array2;
    }

    private static void gy() {
        zN = -1;
        cw = 0L;
        f = null;
        zO = -1;
        zP = -1;
        bd = 1;
    }

    private static m c(int n2) {
        int n3 = 0;
        while (n3 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n3);
            if (m2 != null && m2.cF == n2) {
                return m2;
            }
            ++n3;
        }
        return null;
    }

    private static c_0 e(int n2) {
        int n3 = 0;
        while (n3 < am.U.size()) {
            c_0 c_02 = (c_0)am.U.elementAt(n3);
            if (c_02 != null && c_02.var_int_y == n2) {
                return c_02;
            }
            ++n3;
        }
        return null;
    }

    private static void d(c_0 c_02, int n2, int n3) {
        block6: {
            block5: {
                if (c_02 == null) {
                    return;
                }
                if (n2 < 0) break block5;
                int n4 = 0;
                while (n4 < am.var_a_O_X.size()) {
                    m m2 = (m)am.var_a_O_X.elementAt(n4);
                    if (m2 != null && m2.cF == n2) {
                        c_02.var_a_m_a = m2;
                        c_02.var_a_c_0_a = null;
                        return;
                    }
                    ++n4;
                }
                break block6;
            }
            if (n3 == Integer.MIN_VALUE) break block6;
            int n5 = 0;
            while (n5 < am.U.size()) {
                c_0 c_03 = (c_0)am.U.elementAt(n5);
                if (c_03 != null && c_03.var_int_y == n3) {
                    c_02.var_a_c_0_a = c_03;
                    c_02.var_a_m_a = null;
                    return;
                }
                ++n5;
            }
        }
    }

    public static boolean d(aK aK2) {
        if (aK2 == null || aK2.a == null) {
            return false;
        }
        byte by2 = aK2.a.K;
        return by2 == 18 || by2 == 22 || by2 == 23;
    }

    public static void a(m m2, int n2, boolean bl2, aK aK2) {
        if (m2 == null || !p_0.boolean_e(aK2)) {
            return;
        }
        int n3 = 350 + aK2.og * 30;
        int n4 = 0;
        while (n4 < am.var_a_O_X.size()) {
            m m3 = (m)am.var_a_O_X.elementAt(n4);
            if (m3 != null && m3 != m2 && m3.var_long_B > 0L && p_0.b(m2.cp, m2.cq, m3.cp, m3.cq) <= n3) {
                aa.a(m3.cF, n2, bl2);
            }
            ++n4;
        }
    }

    public static void a(c_0 c_02, int n2, boolean bl2, aK aK2) {
        if (c_02 == null || !p_0.boolean_e(aK2)) {
            return;
        }
        int n3 = 350 + aK2.og * 30;
        int n4 = 0;
        while (n4 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n4);
            if (m2 != null && m2.var_long_B > 0L && p_0.b(c_02.var_int_p, c_02.var_int_q, m2.cp, m2.cq) <= n3) {
                aa.a(m2.cF, n2, bl2);
            }
            ++n4;
        }
    }

    private static boolean boolean_e(aK aK2) {
        return aK2 != null && aK2.a != null && aK2.a.K == 10;
    }

    public static void a(m m2, int n2) {
        if (!p_0.M(n2) || l == null || m2 == null || m2 == l || zM <= 0) {
            return;
        }
        if (m2.var_long_B <= (long)zM) {
            return;
        }
        l.a(m2);
        aa.a(m2.cF, zM, false, false);
    }

    public static void b(c_0 c_02, int n2) {
        if (!p_0.M(n2) || l == null || c_02 == null || zM <= 0) {
            return;
        }
        if (c_02.var_long_c <= (long)zM && !x.boolean_h(r_0.a().var_a_a_H_b, 132)) {
            return;
        }
        if (!p_0.l.aK) {
            l.a(c_02);
        }
        d_0.a(c_02.var_int_y, (long)zM);
    }

    private static boolean M(int n2) {
        return n2 >= 0 && n2 <= 5 || n2 == 9 || n2 == 17;
    }

    public static void h(m m2) {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || m2 == null || c_02.var_a_aK_a == null || c_02.var_a_aK_a.a == null) {
            Bind23Runtime.captureNativePlayerCast();
            return;
        }
        byte by2 = c_02.var_a_aK_a.a.K;
        int n2 = c_02.var_a_aK_a.og;
        ServerGameClock.nowMillis();
        if (by2 == 18) {
            m2.a((short)4133);
            p_0.a(m2, 18, 30000);
            p_0.skill$setChocolateMob(m2, p_0.skill$chocolateStrength(c_02.var_a_aK_a));
        } else if (by2 == 20) {
            c_02.var_int_p = m2.cp;
            c_02.var_int_q = m2.cq;
            m2.ai = true;
            gR = true;
            p_0.a(m2, 20, (n2 + 1) * 500);
        } else if (by2 == 22) {
            m2.ak = true;
            l_0.b(new D(41, m2.cp, m2.cq, 3, 1, 1));
            p_0.a(m2, 22, (n2 + 4) * 1000);
        } else if (by2 == 23) {
            m2.bi = 32;
            skill$bind23Mob = m2;
            skill$bind23Char = null;
            c_02.b(m2);
            p_0.a(m2, 23, n2 * 5000);
        }
        Bind23Runtime.captureNativePlayerCast();
    }

    public static boolean i(m m2) {
        return m2 != null && !m2.aq && !m2.var_boolean_v && !m2.ai && !m2.ak && m2.bi == 0;
    }

    public static boolean g(c_0 c_02) {
        return c_02 != null && !c_02.var_boolean_aq && !c_02.var_boolean_v && !c_02.var_boolean_ai && !c_02.var_boolean_ak && c_02.bi == 0;
    }

    public static boolean aB() {
        H h = r_0.a().var_a_a_H_b;
        return h != null && p_0.boolean_a(h, 19, ServerGameClock.nowMillis());
    }

    public static boolean aC() {
        if (!gR) {
            return false;
        }
        gR = false;
        System.out.println(">>>> OFFLINE SKILL: DCTT guaranteed critical consumed");
        return true;
    }

    public static long d(long l2) {
        if (!p_0.aB()) {
            return l2;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null && l2 > c_02.var_long_d) {
            p_0.aE(19);
            c_02.ac();
            e_0.B("Khi\u00ean n\u0103ng l\u01b0\u1ee3ng \u0111\u00e3 b\u1ecb v\u1ee1!");
        }
        return 1L;
    }

    private static void a(m m2, int n2, int n3) {
        int n4 = -1;
        int n5 = 0;
        while (n5 < b.length) {
            if (b[n5] == m2 || b[n5] == null) {
                n4 = n5;
                break;
            }
            ++n5;
        }
        if (n4 >= 0) {
            p_0.b[n4] = m2;
            p_0.cX[n4] = n2;
            p_0.s[n4] = ServerGameClock.nowMillis() + (long)n3;
        }
    }

    public static void b(m m2, int n2) {
        m2.aq = true;
        m2.bu = m2.cp;
        m2.bv = m2.cq;
        int n3 = -1;
        int n4 = 0;
        while (n4 < b.length) {
            if (b[n4] == m2 || b[n4] == null) {
                n3 = n4;
                break;
            }
            ++n4;
        }
        if (n3 >= 0) {
            p_0.b[n3] = m2;
            p_0.cX[n3] = 26;
            p_0.s[n3] = ServerGameClock.nowMillis() + 11000L;
            p_0.cY[n3] = n2;
            p_0.t[n3] = 0L;
        }
    }

    public static void c(c_0 c_02, int n2) {
        c_02.var_boolean_aq = true;
        c_02.bu = c_02.var_int_p;
        c_02.bv = c_02.var_int_q;
        int n3 = -1;
        int n4 = 0;
        while (n4 < g.length) {
            if (g[n4] == c_02 || g[n4] == null) {
                n3 = n4;
                break;
            }
            ++n4;
        }
        if (n3 >= 0) {
            p_0.g[n3] = c_02;
            p_0.cZ[n3] = 26;
            p_0.u[n3] = ServerGameClock.nowMillis() + 11000L;
            p_0.da[n3] = n2;
            p_0.v[n3] = 0L;
        }
    }

    private static void e(c_0 c_02, int n2, int n3) {
        int n4 = -1;
        int n5 = 0;
        while (n5 < g.length) {
            if (g[n5] == c_02 || g[n5] == null) {
                n4 = n5;
                break;
            }
            ++n5;
        }
        if (n4 >= 0) {
            p_0.g[n4] = c_02;
            p_0.cZ[n4] = n2;
            p_0.u[n4] = ServerGameClock.nowMillis() + (long)n3;
        }
    }

    public static boolean aD() {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_a_aK_a == null || c_02.var_a_aK_a.a == null || c_02.var_a_aK_a.a.K != 7) {
            return false;
        }
        int n2 = c_02.var_a_aK_a.og;
        int n3 = (n2 + 9) * 5;
        a.a.l.z(n3);
        p_0.ax(n2);
        p_0.gD();
        u_0.d(c_02.var_a_aK_a);
        return true;
    }

    public static void q(c_0 c_02) {
        c_0 c_03 = c_0.a_c_0_a();
        if (c_03 == null || c_02 == null || c_03.var_a_aK_a == null || c_03.var_a_aK_a.a == null) {
            Bind23Runtime.captureNativePlayerCast();
            return;
        }
        byte by2 = c_03.var_a_aK_a.a.K;
        int n2 = c_03.var_a_aK_a.og;
        int n3 = 0;
        if (by2 == 18) {
            c_02.ag();
            c_02.a(412, 413, 414, -1);
            n3 = 30000;
        } else if (by2 == 20) {
            c_03.var_int_p = c_02.var_int_p;
            c_03.var_int_q = c_02.var_int_q;
            c_02.var_boolean_ai = true;
            gR = true;
            n3 = (n2 + 1) * 500;
        } else if (by2 == 22) {
            c_02.var_boolean_ak = true;
            l_0.b(new D(41, c_02.var_int_p, c_02.var_int_q, 3, 1, 1));
            n3 = (n2 + 4) * 1000;
        } else if (by2 == 23) {
            c_02.bi = 32;
            skill$bind23Char = c_02;
            skill$bind23Mob = null;
            c_03.void_b(c_02);
            n3 = n2 * 5000;
        }
        if (n3 <= 0) {
            Bind23Runtime.captureNativePlayerCast();
            return;
        }
        p_0.e(c_02, by2, n3);
        if (by2 == 18) {
            p_0.skill$setChocolateChar(c_02, p_0.skill$chocolateStrength(c_03.var_a_aK_a));
        }
        Bind23Runtime.captureNativePlayerCast();
    }

    private static void av(int n2) {
        c_0 c_02 = c_0.a_c_0_a();
        int n3 = 120 + n2 * 30;
        int n4 = n2 + 2;
        n4 = w_0.applyTdhsDuration(r_0.a().var_a_a_H_b, n4);
        long l2 = ServerGameClock.nowMillis();
        int n5 = 0;
        int n6 = 0;
        while (n6 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n6);
            if (m2 != null && m2.var_long_B > 0L && !m2.aJ && p_0.b(c_02.var_int_p, c_02.var_int_q, m2.cp, m2.cq) <= n3) {
                m2.var_boolean_v = true;
                m2.ad = n4;
                m2.o = l2;
                p_0.a(m2, 6, n4 * 1000);
                ++n5;
            }
            ++n6;
        }
        c_0 c_03 = c_0.a_c_0_b();
        int n7 = 0;
        while (n7 < am.U.size()) {
            c_0 c_04 = (c_0)am.U.elementAt(n7);
            if (c_04 != null && c_04 != c_02 && c_04 != c_03 && c_04.var_long_c > 0L && p_0.b(c_02.var_int_p, c_02.var_int_q, c_04.var_int_p, c_04.var_int_q) <= n3 && !RabbitWorldBossHub.isTdhsImmune(c_04)) {
                c_04.var_boolean_v = true;
                CollectionOptionRuntime.setBlindDuration(c_04, n4);
                c_04.var_int_ac = n4;
                CollectionOptionRuntime.setBlindStart(c_04, l2);
                p_0.e(c_04, 6, n4 * 1000);
                ++n5;
            }
            ++n7;
        }
        System.out.println(">>>> OFFLINE SKILL: TDHS range=" + n3 + " stunned=" + n5);
    }

    private static void aw(int n2) {
        long l2;
        p_0.gz();
        c_0 c_02 = c_0.a_c_0_a();
        int[] nArray = new int[]{8, 11, 32, 25, 43, 49, 50};
        int[] nArray2 = new int[]{30, 40, 50, 60, 70, 80, 90};
        if (n2 < 1) {
            n2 = 1;
        }
        if (n2 > 7) {
            n2 = 7;
        }
        if ((l2 = c_02.var_long_d * (long)nArray2[n2 - 1] / 100L) < 1L) {
            l2 = 1L;
        }
        l = new m(c_02.var_int_y, false, false, false, false, false, nArray[n2 - 1], 1, l2, 0, l2, (short)(c_02.var_int_p + (c_02.var_int_x == 1 ? 40 : -40)), (short)c_02.var_int_q, 4, 0);
        p_0.l.aJ = true;
        c_02.var_a_m_b = l;
        c_02.var_int_Y = 30;
        am.var_a_O_X.b(l);
        l_0.b(new D(18, p_0.l.cp, p_0.l.cq, 2, 10, -1));
        long l3 = c_02.var_long_f * (long)nArray2[n2 - 1] / 100L;
        zM = l3 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l3;
        zM = w_0.applyEggDiscipleDamage(r_0.a().var_a_a_H_b, zM);
        cv = ServerGameClock.nowMillis() + (long)(n2 + 5) * 20000L;
    }

    private static void gz() {
        if (l == null) {
            return;
        }
        int n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            if (am.var_a_O_X.elementAt(n2) == l) {
                am.var_a_O_X.o(n2);
                break;
            }
            ++n2;
        }
        if (c_0.a_c_0_a().var_a_m_b == l) {
            c_0.a_c_0_a().var_a_m_b = null;
        }
        l = null;
        cv = 0L;
        zM = 0;
    }

    private static void ax(int n2) {
        c_0 c_02 = c_0.a_c_0_a();
        long l2 = (long)(n2 + 9) * 5L;
        c_02.var_long_c += c_02.var_long_d * l2 / 100L;
        c_02.var_long_b += c_02.var_long_e * l2 / 100L;
        if (c_02.var_long_c > c_02.var_long_d) {
            c_02.var_long_c = c_02.var_long_d;
        }
        if (c_02.var_long_b > c_02.var_long_e) {
            c_02.var_long_b = c_02.var_long_e;
        }
    }

    private static void ay(int n2) {
        wL = 0;
        co = 0L;
        p_0.h(8, n2, 10000);
    }

    private static void gA() {
        p_0.aE(8);
        wL = 0;
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null) {
            c_02.var_boolean_w = false;
        }
        aZ.a();
    }

    private static void az(int n2) {
        c_0.a_c_0_a().ac();
        p_0.h(19, n2, (n2 + 2) * 5000);
        c_0.a_c_0_a().var_boolean_ad = true;
    }

    private static void aA(int n2) {
        c_0 c_02 = c_0.a_c_0_a();
        p_0.h(21, n2, 30000);
        p_0.gC();
        c_02.var_boolean_ah = true;
        long l2 = c_02.var_long_c * (long)(n2 + 3) * 10L / 100L;
        c_02.var_long_c += l2;
        if (c_02.var_long_c > c_02.var_long_d) {
            c_02.var_long_c = c_02.var_long_d;
        }
    }

    private static void aB(int n2) {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_long_c <= 0L || c_02.var_int_w == 5 || c_02.var_byte_n != 0 || zI > 0) {
            return;
        }
        if (n2 < 1) {
            n2 = 1;
        }
        if (n2 > 7) {
            n2 = 7;
        }
        zI = n2;
        ct = ServerGameClock.nowMillis() + 2000L;
        p_0.r(c_02);
    }

    private static void j(long l2) {
        if (zI <= 0 || l2 < ct) {
            return;
        }
        int n2 = zI;
        zI = 0;
        ct = 0L;
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_long_c <= 0L) {
            return;
        }
        p_0.r(c_02);
        c_02.var_boolean_aa = false;
        c_02.var_boolean_I = false;
        int n3 = (n2 + 5) * 10000;
        if (p_0.k(r_0.a().var_a_a_H_b)) {
            n3 *= 5;
        }
        p_0.h(13, n2, n3);
        p_0.gC();
        c_02.var_byte_n = 1;
        if (c_02.var_long_c > c_02.var_long_d) {
            c_02.var_long_c = c_02.var_long_d;
        }
        p_0.gD();
        System.out.println(">>>> OFFLINE MONKEY: level=" + n2 + " duration=" + n3 + " damageBonus=" + (n2 + 3) + "%");
    }

    private static void aC(int n2) {
        long l2 = ServerGameClock.nowMillis();
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_long_c <= 0L || c_02.var_int_w == 5) {
            p_0.s(true);
            return;
        }
        if (!gP) {
            gP = true;
            cp = l2;
            zB = n2;
            c_02.var_int_ac = 2000;
            c_02.var_long_m = l2;
            return;
        }
        if (l2 - cp >= 1500L) {
            p_0.f(c_02.var_a_aK_a);
        }
    }

    private static void k(long l2) {
        if (!gP) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_long_c <= 0L || c_02.var_int_w == 5 || c_02.var_boolean_ab) {
            p_0.s(true);
            return;
        }
        if (gQ) {
            if (c_02.var_a_bo_0_a == null && l2 - cq >= 100L || l2 - cq >= 4000L) {
                p_0.aD(zB > 0 ? zB : 1);
            }
        } else if (l2 - cp >= 3500L) {
            p_0.f(c_02.var_a_aK_a);
        }
    }

    public static boolean f(aK aK2) {
        c_0 c_02 = c_0.a_c_0_a();
        if (!gP || gQ || c_02 == null || aK2 == null || c_02.var_long_c <= 0L || c_02.var_int_w == 5) {
            return false;
        }
        short s = aK2.Q;
        if (s < 0 || s >= am.var_a_bo_0_arr_a.length || am.var_a_bo_0_arr_a[s] == null) {
            return false;
        }
        gQ = true;
        cq = ServerGameClock.nowMillis();
        c_02.b(am.var_a_bo_0_arr_a[s], ba.c(c_02.var_int_p, c_02.var_int_q, 2) ? 0 : 1);
        return true;
    }

    private static void aD(int n2) {
        aV aV2;
        c_0 c_02 = c_0.a_c_0_a();
        gP = false;
        cp = 0L;
        zB = 0;
        gQ = false;
        cq = 0L;
        if (c_02 == null || c_02.var_long_c <= 0L || c_02.var_int_w == 5 || c_02.var_boolean_ab) {
            p_0.s(true);
            return;
        }
        c_02.R();
        int n3 = 400 + n2 * 30;
        n3 = w_0.scaleCadicPlayerExplosionRange(n3);
        long l2 = c_02.var_byte_n == 1 ? c_02.var_long_d * 10L / 24L : c_02.var_long_d / 2L;
        l2 = w_0.scaleCadicPlayerExplosionDamage(l2);
        if (l2 < 1L) {
            l2 = 1L;
        }
        am.a_am_a().n(c_02.var_int_p, c_02.var_int_q);
        int n4 = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
        int n5 = 0;
        while (n5 < am.var_a_O_X.size()) {
            aV2 = (m)am.var_a_O_X.elementAt(n5);
            if (aV2 != null && aV2.var_long_B > 0L && p_0.b(c_02.var_int_p, c_02.var_int_q, aV2.cp, aV2.cq) <= n3) {
                aa.a(aV2.cF, n4, false, false);
            }
            ++n5;
        }
        n5 = 0;
        while (n5 < am.U.size()) {
            aV2 = (c_0)am.U.elementAt(n5);
            if (aV2 != null && aV2 != c_02 && ((c_0)aV2).var_long_c > 0L && ((c_0)aV2).var_int_y != -114) {
                d_0.a(((c_0)aV2).var_int_y, l2, false, 14);
            }
            ++n5;
        }
        c_02.var_long_c = 0L;
        h_0.j(c_02);
    }

    private static void s(boolean bl2) {
        boolean bl3 = gP || gQ;
        gP = false;
        cp = 0L;
        zB = 0;
        gQ = false;
        cq = 0L;
        c_0 c_02 = c_0.a_c_0_a();
        if (bl2 && bl3 && c_02 != null) {
            c_02.R();
            c_02.var_int_ac = 0;
            c_02.var_a_bo_0_a = null;
            c_02.var_a_bo_0_b = null;
        }
    }

    private static void h(int n2, int n3, int n4) {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        SkillBuffHud.onServerBuff(n2, n4);
        int n5 = -1;
        int n6 = 0;
        while (n6 < h.cS.length) {
            if (h.cS[n6] == n2 || h.cS[n6] < 0) {
                n5 = n6;
                break;
            }
            ++n6;
        }
        if (n5 >= 0) {
            h.cS[n5] = n2;
            h.cT[n5] = n3;
            h.p[n5] = ServerGameClock.nowMillis();
            h.cU[n5] = n4;
        }
    }

    private static void aE(int n2) {
        SkillBuffHud.onServerBuffRemoved(n2);
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        int n3 = 0;
        while (n3 < h.cS.length) {
            if (h.cS[n3] == n2) {
                h.cS[n3] = -1;
                h.cT[n3] = 0;
                h.p[n3] = 0L;
                h.cU[n3] = 0;
            }
            ++n3;
        }
    }

    private static boolean boolean_a(H h, int n2, long l2) {
        int n3 = 0;
        while (n3 < h.cS.length) {
            if (h.cS[n3] == n2 && l2 < h.p[n3] + (long)h.cU[n3]) {
                return true;
            }
            ++n3;
        }
        return false;
    }

    private static void void_h(H h, long l2) {
        long l3;
        Bind23Runtime.tick(l2);
        p_0.skill$cleanupDeadChocolateBind();
        c_0 c_02 = c_0.a_c_0_a();
        if (l != null && l2 >= cv && !x.boolean_h(h, 132)) {
            p_0.gz();
        }
        boolean bl2 = false;
        int n2 = 0;
        while (n2 < h.cS.length) {
            int n3 = h.cS[n2];
            if (n3 >= 0) {
                l3 = h.p[n2] + (long)h.cU[n2];
                if (l2 < l3 && n3 == 19) {
                    c_02.var_boolean_ad = true;
                } else if ((l2 >= l3 || n3 != 21) && l2 < l3 && n3 == 13) {
                    c_02.var_byte_n = 1;
                }
                if (n3 == 8 && l2 < l3 && l2 >= co + 1000L) {
                    co = l2;
                    ++wL;
                    int n4 = h.cT[n2] + 3;
                    c_02.var_long_c += c_02.var_long_d * (long)n4 / 100L;
                    c_02.var_long_b += c_02.var_long_e * (long)n4 / 100L;
                    if (c_02.var_long_c > c_02.var_long_d) {
                        c_02.var_long_c = c_02.var_long_d;
                    }
                    if (c_02.var_long_b > c_02.var_long_e) {
                        c_02.var_long_b = c_02.var_long_e;
                    }
                    p_0.gD();
                    if (wL >= 10 || c_02.var_long_c >= c_02.var_long_d && c_02.var_long_b >= c_02.var_long_e) {
                        p_0.gA();
                        break;
                    }
                }
                if (l2 >= l3) {
                    if (n3 == 19) {
                        c_02.ac();
                    } else if (n3 == 21) {
                        bl2 = true;
                    } else if (n3 == 8) {
                        c_02.var_boolean_w = false;
                        wL = 0;
                    } else if (n3 == 13) {
                        c_02.var_byte_n = 0;
                        c_02.var_boolean_aa = false;
                        c_02.var_a_bo_0_a = null;
                        c_02.var_a_bo_0_b = null;
                        bl2 = true;
                    } else if (p_0.N(n3)) {
                        bl2 = true;
                    }
                    h.cS[n2] = -1;
                    h.cT[n2] = 0;
                    h.p[n2] = 0L;
                    h.cU[n2] = 0;
                }
            }
            ++n2;
        }
        if (bl2) {
            p_0.gC();
        }
        n2 = 0;
        while (n2 < b.length) {
            if (b[n2] != null && l2 >= s[n2]) {
                m m2 = b[n2];
                if (cX[n2] == 18) {
                    m2.void_b();
                } else if (cX[n2] == 20) {
                    m2.ai = false;
                } else if (cX[n2] == 22) {
                    m2.ak = false;
                } else if (cX[n2] == 23) {
                    m2.bi = 0;
                    p_0.skill$expireBind23Mob(m2);
                    c_02.ab();
                } else if (cX[n2] == 26) {
                    m2.aq = false;
                }
                p_0.b[n2] = null;
                p_0.cX[n2] = 0;
                p_0.s[n2] = 0L;
                p_0.cY[n2] = 0;
                p_0.t[n2] = 0L;
            }
            ++n2;
        }
        n2 = 0;
        while (n2 < b.length) {
            if (b[n2] != null && cX[n2] == 26 && l2 < s[n2] && l2 >= t[n2] + 500L) {
                p_0.t[n2] = l2;
                m m3 = b[n2];
                l3 = c_02.var_long_d * (long)cY[n2] / 100L;
                if (l3 >= m3.var_long_B) {
                    l3 = m3.var_long_B - 1L;
                }
                if (l3 > 0L) {
                    aa.a(m3.cF, (int)Math.min(Integer.MAX_VALUE, l3), false, false);
                }
            }
            ++n2;
        }
        n2 = 0;
        while (n2 < g.length) {
            if (g[n2] != null && l2 >= u[n2]) {
                c_0 c_03 = g[n2];
                int n5 = cZ[n2];
                if (n5 == 6) {
                    c_03.var_boolean_v = false;
                } else if (n5 == 18) {
                    c_03.ah();
                } else if (n5 == 20) {
                    c_03.var_boolean_ai = false;
                } else if (n5 == 22) {
                    c_03.var_boolean_ak = false;
                } else if (n5 == 23) {
                    c_03.ab();
                    p_0.skill$expireBind23Char(c_03);
                    c_02.ab();
                } else if (n5 == 26) {
                    c_03.var_boolean_aq = false;
                }
                p_0.g[n2] = null;
                p_0.cZ[n2] = 0;
                p_0.u[n2] = 0L;
                p_0.da[n2] = 0;
                p_0.v[n2] = 0L;
            }
            ++n2;
        }
        n2 = 0;
        while (n2 < g.length) {
            if (g[n2] != null && cZ[n2] == 26 && l2 < u[n2] && l2 >= v[n2] + 500L) {
                p_0.v[n2] = l2;
                c_0 c_04 = g[n2];
                long l4 = c_02.var_long_d * (long)da[n2] / 100L;
                if (l4 >= c_04.var_long_c) {
                    l4 = c_04.var_long_c - 1L;
                }
                if (l4 > 0L) {
                    d_0.a(c_04.var_int_y, l4, false);
                }
            }
            ++n2;
        }
    }

    private static void r(c_0 c_02) {
        if (c_02 == null || c_02.var_a_aK_a == null) {
            return;
        }
        short s = c_02.var_a_aK_a.Q;
        if (s >= 0 && s < am.var_a_bo_0_arr_a.length && am.var_a_bo_0_arr_a[s] != null) {
            c_02.b(am.var_a_bo_0_arr_a[s], 0);
        }
    }

    private static void d(c_0 c_02, int n2) {
        if (c_02 == null) {
            return;
        }
        if (!gS) {
            zJ = c_02.aB;
            zK = c_02.aD;
            zL = c_02.aC;
            gS = true;
        }
        int[] nArray = new int[]{192, 195, 196, 199, 197, 200, 198};
        int n3 = n2 - 1;
        if (n3 < 0) {
            n3 = 0;
        }
        if (n3 >= nArray.length) {
            n3 = nArray.length - 1;
        }
        c_02.aB = nArray[n3];
        c_02.aD = 193;
        c_02.aC = 194;
        c_02.var_byte_n = 1;
    }

    private static void s(c_0 c_02) {
        if (c_02 == null || !gS) {
            return;
        }
        if (zJ >= 0) {
            c_02.aB = zJ;
        }
        if (zK >= 0) {
            c_02.aD = zK;
        }
        if (zL >= 0) {
            c_02.aC = zL;
        }
        gS = false;
        zL = -1;
        zK = -1;
        zJ = -1;
    }

    private static void aF(int n2) {
        if (gT) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        gT = true;
        cu = c_02.var_long_d;
        c_02.var_long_d = cu + cu * (long)(n2 + 3) * 10L / 100L;
        c_02.var_boolean_ah = true;
    }

    private static void gB() {
        if (!gT) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_long_d = cu;
        if (c_02.var_long_c > c_02.var_long_d) {
            c_02.var_long_c = c_02.var_long_d;
        }
        gT = false;
    }

    private static void gC() {
        H h = r_0.a().var_a_a_H_b;
        c_0 c_02 = c_0.a_c_0_a();
        if (h == null || c_02 == null) {
            return;
        }
        long l2 = h.xH > 0 ? (long)h.xH : c_02.var_long_d;
        long l3 = h.xI > 0 ? (long)h.xI : c_02.var_long_e;
        long l4 = h.vR > 0 ? (long)h.vR : c_02.var_long_f;
        long l5 = ServerGameClock.nowMillis();
        int n2 = p_0.int_a(h, 13, l5);
        int n3 = p_0.int_a(h, 21, l5);
        if (n2 > 0) {
            l2 += l2 * (long)(n2 + 3) * 10L / 100L;
            l4 += l4 * (long)(n2 + 3) / 100L;
            p_0.d(c_02, n2);
            c_02.var_int_H = 6;
        } else {
            c_02.var_byte_n = 0;
            p_0.s(c_02);
            c_02.var_int_H = x.k(h);
        }
        if (n3 > 0) {
            l2 += l2 * (long)(n3 + 3) * 10L / 100L;
            c_02.var_boolean_ah = true;
        }
        int n4 = x.int_a(h, 382, 1152);
        int n5 = x.int_a(h, 383, 1151);
        int n6 = x.int_a(h, 381, 1150);
        c_02.var_long_d = l2 += BuffOrder.hpAdd(h, n4, n2, n3);
        c_02.var_long_e = l3 += BuffOrder.kiAdd(h, n5);
        c_02.var_long_f = l4 += BuffOrder.damageAdd(h, n6, n2);
        V.h(h, c_02);
        int n7 = c_02.var_int_I = n2 > 0 ? 110 : h.xE;
        if (c_02.var_long_c > l2) {
            c_02.var_long_c = l2;
        }
    }

    private static int int_a(H h, int n2, long l2) {
        int n3 = 0;
        while (n3 < h.cS.length) {
            if (h.cS[n3] == n2 && l2 < h.p[n3] + (long)h.cU[n3]) {
                return h.cT[n3];
            }
            ++n3;
        }
        return 0;
    }

    public static long f(H h, long l2) {
        long l3 = ServerGameClock.nowMillis();
        int n2 = p_0.int_a(h, 13, l3);
        int n3 = p_0.int_a(h, 21, l3);
        if (n3 > 0) {
            l2 = l2 * 100L / (100L + (long)(n3 + 3) * 10L);
        }
        if (n2 > 0) {
            l2 = l2 * 100L / (100L + (long)(n2 + 3) * 10L);
        }
        return l2;
    }

    public static long g(H h, long l2) {
        int n2 = p_0.int_a(h, 13, ServerGameClock.nowMillis());
        return n2 > 0 ? l2 * 100L / (103L + (long)n2) : l2;
    }

    public static int k(H h, int n2) {
        return p_0.int_a(h, 13, ServerGameClock.nowMillis()) > 0 ? h.xE : n2;
    }

    public static int l(H h, int n2) {
        return h != null && h.xC >= 5 ? h.xC : 5;
    }

    private static boolean k(H h) {
        if (h == null || h.d == null || h.d.length < 5) {
            return false;
        }
        int n2 = 0;
        int n3 = 0;
        while (n3 < 5) {
            w_0 w_02 = h.d[n3];
            if (w_02 == null || w_02.av()) {
                return false;
            }
            w_02.fU();
            boolean bl2 = false;
            int n4 = 0;
            while (n4 < w_02.xk) {
                int n5 = w_02.cE[n4];
                if (n5 == 134 || n5 == 137) {
                    bl2 = true;
                    break;
                }
                ++n4;
            }
            if (bl2) {
                ++n2;
            }
            ++n3;
        }
        return n2 == 5;
    }

    public static long long_h(H h, long l2) {
        int n2;
        if (h == null) {
            return 1L;
        }
        long l3 = h.xH > 0 ? (long)h.xH : 1L;
        int n3 = p_0.int_a(h, 13, l2);
        int n4 = p_0.int_a(h, 21, l2);
        if (n3 > 0) {
            l3 += l3 * (long)(n3 + 3) * 10L / 100L;
        }
        if (n4 > 0) {
            l3 += l3 * (long)(n4 + 3) * 10L / 100L;
        }
        if ((n2 = x.int_a(h, 382, 1152)) > 0) {
            l3 += l3 * (long)n2 / 100L;
        }
        return V.j(h, l3);
    }

    public static long i(H h, long l2) {
        if (h == null) {
            return 1L;
        }
        long l3 = h.xI > 0 ? (long)h.xI : 1L;
        int n2 = x.int_a(h, 383, 1151);
        if (n2 > 0) {
            l3 += l3 * (long)n2 / 100L;
        }
        return l3 < 1L ? 1L : l3;
    }

    private static boolean N(int n2) {
        return n2 == 381 || n2 == 382 || n2 == 383 || n2 == 384 || n2 == 1150 || n2 == 1151 || n2 == 1152 || n2 == 1153;
    }

    private static void gD() {
        V.I(r_0.a().var_a_a_H_b);
    }

    private static int b(int n2, int n3, int n4, int n5) {
        int n6 = n2 - n4;
        int n7 = n3 - n5;
        return (int)Math.sqrt((long)n6 * (long)n6 + (long)n7 * (long)n7);
    }

    public static void gp() {
        O o = new O("master talk");
        o.b(new bl_0("Nhi\u1ec7m v\u1ee5", a, 4, null));
        o.b(new bl_0("H\u1ecdc\nK\u1ef9 n\u0103ng", a, 3, null));
        if (TM.canContinue()) {
            o.b(new bl_0("Ti\u1ebfp t\u1ee5c\nB\u0110KB", TM.INSTANCE, 2, null));
        }
        o.b(new bl_0("B\u1ea3n \u0111\u1ed3\nkho b\u00e1u", TM.INSTANCE, 1, null));
        o.b(new bl_0("L\u00e3nh \u0111\u1ecba\nBang H\u1ed9i", TM.INSTANCE, 3, null));
        ai_0.var_a_aD_a.a(o);
    }

    public static boolean godWheelSkill9(aK aK2, int n2, int n3) {
        byte by2;
        c_0 c_02;
        if (aK2 != null && aK2.a != null && (c_02 = c_0.a_c_0_a()) != null && (by2 = aK2.a.K) >= 24 && by2 <= 26) {
            zN = by2;
            f = aK2;
            zO = n2;
            zP = n3;
            bd = (byte)-1;
            cw = ServerGameClock.nowMillis() + 2000L;
            int n4 = by2 == 24 ? 1 : (by2 == 25 ? 2 : 3);
            c_02.a(by2, false, (byte)n4, (byte)0, (byte)-1, (short)2000, (byte)0);
            return true;
        }
        return false;
    }

    public static void godWheelCancelSkill9() {
        p_0.gy();
    }

    private static int skill$chocolateStrength(aK aK2) {
        if (aK2 == null) {
            return 0;
        }
        int n2 = aK2.R;
        if (n2 > 0) {
            return n2;
        }
        n2 = aK2.og;
        if (n2 < 1) {
            n2 = 1;
        }
        if (n2 > 7) {
            n2 = 7;
        }
        return 13 + n2 * 2;
    }

    private static void skill$setChocolateMob(m m2, int n2) {
        for (int i = 0; i < b.length; ++i) {
            if (b[i] != m2 || cX[i] != 18) continue;
            p_0.cY[i] = n2;
            return;
        }
    }

    private static void skill$setChocolateChar(c_0 c_02, int n2) {
        for (int i = 0; i < g.length; ++i) {
            if (g[i] != c_02 || cZ[i] != 18) continue;
            p_0.da[i] = n2;
            return;
        }
    }

    public static long skill$chocolateMobDamage(m m2, long l2) {
        if (m2 != null && l2 > 0L) {
            long l3 = ServerGameClock.nowMillis();
            for (int i = 0; i < b.length; ++i) {
                long l4;
                if (b[i] != m2 || cX[i] != 18 || l3 >= s[i]) {
                    continue;
                }
                int n2 = cY[i];
                if (n2 <= 0) break;
                if (n2 > 95) {
                    n2 = 95;
                }
                if ((l4 = l2 * (100L - (long)n2) / 100L) < 1L) {
                    return 1L;
                }
                return l4;
            }
        }
        return l2;
    }

    public static long skill$chocolateCharDamage(c_0 c_02, long l2) {
        if (c_02 != null && l2 > 0L) {
            long l3 = ServerGameClock.nowMillis();
            for (int i = 0; i < g.length; ++i) {
                long l4;
                if (g[i] != c_02 || cZ[i] != 18 || l3 >= u[i]) {
                    continue;
                }
                int n2 = da[i];
                if (n2 <= 0) break;
                if (n2 > 95) {
                    n2 = 95;
                }
                if ((l4 = l2 * (100L - (long)n2) / 100L) < 1L) {
                    return 1L;
                }
                return l4;
            }
        }
        return l2;
    }

    private static void skill$expireBind23Mob(m m2) {
        Bind23Runtime.forceTargetRelease(m2);
        if (skill$bind23Mob == m2) {
            skill$bind23Mob = null;
        }
    }

    private static void skill$expireBind23Char(c_0 c_02) {
        Bind23Runtime.forceTargetRelease(c_02);
        if (skill$bind23Char == c_02) {
            skill$bind23Char = null;
        }
    }

    private static void skill$clearNativeBind23() {
        int n2;
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return;
        }
        boolean bl2 = false;
        m m2 = skill$bind23Mob;
        if (m2 != null) {
            for (n2 = 0; n2 < b.length; ++n2) {
                if (b[n2] != m2 || cX[n2] != 23) continue;
                m2.bi = 0;
                p_0.b[n2] = null;
                p_0.cX[n2] = 0;
                p_0.s[n2] = 0L;
                p_0.cY[n2] = 0;
                p_0.t[n2] = 0L;
                bl2 = true;
                break;
            }
        }
        skill$bind23Mob = null;
        c_0 c_03 = skill$bind23Char;
        if (c_03 != null) {
            for (n2 = 0; n2 < g.length; ++n2) {
                if (g[n2] != c_03 || cZ[n2] != 23) continue;
                c_03.ab();
                p_0.g[n2] = null;
                p_0.cZ[n2] = 0;
                p_0.u[n2] = 0L;
                p_0.da[n2] = 0;
                p_0.v[n2] = 0L;
                bl2 = true;
                break;
            }
        }
        skill$bind23Char = null;
        if (bl2 || c_02.var_boolean_ac) {
            c_02.ab();
        }
    }

    private static void skill$cleanupDeadChocolateBind() {
        c_0 c_02;
        int n2;
        int n3;
        for (n3 = 0; n3 < b.length; ++n3) {
            m m2 = b[n3];
            if (m2 == null || (n2 = cX[n3]) != 18 && n2 != 23 || m2.var_long_B > 0L) continue;
            if (n2 == 18) {
                ChocolateFood.dropMob(m2);
                m2.void_b();
            } else {
                m2.bi = 0;
                p_0.skill$expireBind23Mob(m2);
                c_02 = c_0.a_c_0_a();
                if (c_02 != null) {
                    c_02.ab();
                }
            }
            p_0.b[n3] = null;
            p_0.cX[n3] = 0;
            p_0.s[n3] = 0L;
            p_0.cY[n3] = 0;
            p_0.t[n3] = 0L;
        }
        for (n3 = 0; n3 < g.length; ++n3) {
            c_0 c_03 = g[n3];
            if (c_03 == null || (n2 = cZ[n3]) != 18 && n2 != 23 || c_03.var_long_c > 0L) continue;
            if (n2 == 18) {
                ChocolateFood.dropChar(c_03);
                c_03.ah();
            } else {
                c_03.ab();
                p_0.skill$expireBind23Char(c_03);
                c_02 = c_0.a_c_0_a();
                if (c_02 != null) {
                    c_02.ab();
                }
            }
            p_0.g[n3] = null;
            p_0.cZ[n3] = 0;
            p_0.u[n3] = 0L;
            p_0.da[n3] = 0;
            p_0.v[n3] = 0L;
        }
    }

    private static void skill9AutoLevel(aK aK2, H h, int n2) {
        Object object;
        if (aK2 == null || aK2.a == null || h == null || n2 < 0 || h.cP == null || h.cQ == null || h.cR == null || n2 >= h.cP.length || n2 >= h.cQ.length || n2 >= h.cR.length) {
            return;
        }
        byte by2 = aK2.a.K;
        if (by2 != 24 && by2 != 25 && by2 != 26) {
            return;
        }
        int n3 = aK2.og;
        if (n3 < 1 || n3 > 7) {
            return;
        }
        Object object2 = aK2;
        if (aK2.S >= 1000 && n3 < 7) {
            c_0 c_02;
            object = null;
            if (aK2.a.b != null) {
                for (int i = 0; i < aK2.a.b.length; ++i) {
                    aK aK3 = aK2.a.b[i];
                    if (aK3 == null || aK3.og != n3 + 1 || aK3.Q < 0) continue;
                    object = aK3;
                    break;
                }
            }
            if (object != null && (c_02 = c_0.a_c_0_a()) != null && c_02.var_a_O_a != null) {
                Object object3;
                int n4;
                boolean bl2 = false;
                for (n4 = 0; n4 < c_02.var_a_O_a.size(); ++n4) {
                    object3 = c_02.var_a_O_a.elementAt(n4);
                    if (object3 != aK2) continue;
                    c_02.var_a_O_a.setElementAt(object, n4);
                    bl2 = true;
                    break;
                }
                if (!bl2) {
                    for (n4 = 0; n4 < c_02.var_a_O_a.size(); ++n4) {
                        object3 = c_02.var_a_O_a.elementAt(n4);
                        if (!(object3 instanceof aK) || ((aK)object3).a == null || ((aK)object3).a.K != by2) continue;
                        c_02.var_a_O_a.setElementAt(object, n4);
                        bl2 = true;
                        break;
                    }
                }
                if (bl2) {
                    ((aK)object).S = 0;
                    ((aK)object).az = aK2.az;
                    object2 = object;
                    skill9CooldownUntilNative = ((aK)object).az + (long)((aK)object).oh;
                    h.cP[n2] = ((aK)object).Q;
                    h.cQ[n2] = ((aK)object).og;
                    h.cR[n2] = 0;
                    if (h.yi == aK2.Q) {
                        h.yi = ((aK)object).Q;
                    }
                    if (c_02.var_a_aK_a != null && c_02.var_a_aK_a.a != null && c_02.var_a_aK_a.a.K == by2) {
                        c_02.var_a_aK_a = object;
                    }
                    if (c_02.var_a_aK_arr_a != null) {
                        for (n4 = 0; n4 < c_02.var_a_aK_arr_a.length; ++n4) {
                            object3 = c_02.var_a_aK_arr_a[n4];
                            if (object3 == null || ((aK)object3).a == null || ((aK)object3).a.K != by2) continue;
                            c_02.var_a_aK_arr_a[n4] = object;
                        }
                    }
                    e_0.B(new StringBuilder().append("Tuy\u1ec7t k\u0129 \u0111\u00e3 l\u00ean c\u1ea5p ").append(((aK)object).og).append("!").toString());
                }
            }
        }
        if (h.m != null && n2 < h.m.length) {
            h.m[n2] = ((aK)object2).oh > 0 ? ((aK)object2).az + (long)((aK)object2).oh : 0L;
        }
        try {
            object = r_0.a();
            if (object != null) {
                ((r_0)object).fL();
            }
            k_0.i(h);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

