/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.G;
import a.O;
import a.a.H;
import a.a.V;
import a.a.a.A;
import a.a.a.B;
import a.a.a.c;
import a.a.a.d_0;
import a.a.a.y;
import a.a.a.z_0;
import a.a.ab;
import a.a.ac;
import a.a.ad;
import a.a.b_0;
import a.a.f_0;
import a.a.h_0;
import a.a.l;
import a.a.p_0;
import a.a.r_0;
import a.a.u_0;
import a.a.w_0;
import a.a.x;
import a.a.x_0;
import a.a.y_0;
import a.af;
import a.ai_0;
import a.am;
import a.at_0;
import a.bF;
import a.bO;
import a.bT;
import a.ba;
import a.bb_0;
import a.bv_0;
import a.c_0;
import a.i_0;
import a.m;
import a.o_0;
import java.io.DataInputStream;
import patch.CDRD;
import patch.CDRDBDKBBridge;
import patch.CDRDMobCreateBridge;
import patch.CF;
import patch.FutureMobBootstrap;
import patch.HiruBridge;
import patch.HiruMobFactory;
import patch.KarinLadder;
import patch.OfflineZone;
import patch.PrivateZoneEntryGuard;
import patch.RewardLootFix;
import patch.ServerGameClock;
import patch.SuperMobCycle;
import patch.WukongMountain;

public final class aa {
    private static b[] a = new b[0];
    private static long cB;
    private static int zW;
    private static volatile boolean hb;
    private static int zX;
    private static final int[][][] d;
    private static final long[] w;

    static {
        zW = 180;
        zX = -1;
        int[][][] nArrayArray = new int[3][][];
        int[][] nArrayArray2 = new int[5][];
        int[] nArray = new int[12];
        nArray[1] = 33;
        nArray[2] = 3;
        nArray[3] = 34;
        nArray[4] = 136;
        nArray[5] = 137;
        nArray[6] = 138;
        nArray[7] = 139;
        nArray[8] = 230;
        nArray[9] = 231;
        nArray[10] = 232;
        nArray[11] = 233;
        nArrayArray2[0] = nArray;
        nArrayArray2[1] = new int[]{6, 35, 9, 36, 140, 141, 142, 143, 242, 243, 244, 245};
        nArrayArray2[2] = new int[]{21, 24, 37, 38, 144, 145, 146, 147, 254, 255, 256, 257};
        nArrayArray2[3] = new int[]{27, 30, 39, 40, 148, 149, 150, 151, 266, 267, 268, 269};
        nArrayArray2[4] = new int[]{12, 57, 58, 59, 184, 185, 186, 187, 278, 279, 280, 281};
        nArrayArray[0] = nArrayArray2;
        nArrayArray[1] = new int[][]{{1, 41, 4, 42, 152, 153, 154, 155, 234, 235, 236, 237}, {7, 43, 10, 44, 156, 157, 158, 159, 246, 247, 248, 249}, {22, 46, 25, 45, 160, 161, 162, 163, 258, 259, 260, 261}, {28, 47, 31, 48, 164, 165, 166, 167, 270, 271, 272, 273}, {12, 57, 58, 59, 184, 185, 186, 187, 278, 279, 280, 281}};
        nArrayArray[2] = new int[][]{{2, 49, 5, 50, 168, 169, 170, 171, 238, 239, 240, 241}, {8, 51, 11, 52, 172, 173, 174, 175, 250, 251, 252, 253}, {23, 53, 26, 54, 176, 177, 178, 179, 262, 263, 264, 265}, {29, 55, 32, 56, 180, 181, 182, 183, 274, 275, 276, 277}, {12, 57, 58, 59, 184, 185, 186, 187, 278, 279, 280, 281}};
        d = nArrayArray;
        w = new long[]{100000L, 300000L, 700000L, 1500000L, 15000000L, 150000000L, 1500000000L, 5000000000L, 10000000000L, 40000000000L, 50010000000L, Long.MAX_VALUE};
    }

    private aa() {
    }

    public static boolean a(H h, c_0 c_02) {
        aa.gN();
        try {
            boolean bl2 = aa.b(h, c_02);
            return bl2;
        }
        finally {
            aa.gO();
        }
    }

    public static boolean a(H h, c_0 c_02, a a2) {
        if (h == null || c_02 == null || y.e(h.vP) == null) {
            return false;
        }
        if (!aa.aK()) {
            return false;
        }
        aa.gN();
        c_0.var_boolean_F = true;
        try {
            new Thread(new ab(h, c_02, a2)).start();
            return true;
        }
        catch (Exception exception) {
            c_0.var_boolean_F = false;
            aa.gM();
            aa.gO();
            return false;
        }
    }

    private static synchronized boolean b(H h, c_0 c_02) {
        String[] stringArray = y.e(h.vP);
        if (stringArray == null) {
            System.out.println(">> OFFLINE: map template not found id=" + h.vP);
            return false;
        }
        try {
            ba.bB = null;
            ba.bC = null;
            O o = ba.al;
            if (o != null) {
                o.aL();
            }
            System.gc();
            y_0.fI();
            a.a.G.gc();
            aa.gS();
            aa.gT();
            FutureMobBootstrap.ensure();
            aa.gU();
            aa.gQ();
            h_0.fv();
            zW = 180;
            ba.pU = h.vP;
            ba.aB = aa.a(stringArray, 6, h.aX);
            ba.pO = aa.b(aa.a(stringArray, 8, (byte)1));
            ba.pX = aa.a(stringArray, 9, (byte)0);
            ba.pY = aa.a(stringArray, 7, (byte)0);
            ba.hp = stringArray[1];
            ba.pW = 0;
            ba.ad(h.vP);
            ba.eA();
            ba.ac(ba.pO);
            ai_0.x(ba.pX);
            aa.f(c_02, h.cp, h.cq);
            aa.t(c_02);
            c_02.T();
            ai_0.cD();
            aa.gP();
            aa.aH(h.vP);
            aa.F(stringArray.length > 10 ? stringArray[10] : null);
            aa.A(h.cp, h.cq);
            aa.j(h.vP, h.cp, h.cq);
            aa.G(stringArray.length > 12 ? stringArray[12] : null);
            aa.H(stringArray.length > 11 ? stringArray[11] : null);
            b_0.ai(h.vP);
            p_0.gu();
            CDRDBDKBBridge.onMapLoaded(h.vP);
            PrivateZoneEntryGuard.onMapLoaded(h.vP);
            am am2 = am.a_am_a();
            am.l(-1, -1);
            ai_0.kf = -1;
            ai_0.S = 0L;
            am2.cP();
            c_0.var_boolean_G = false;
            ai_0.cx();
            ai_0.cw();
            am2.al();
            V.H(h);
            aa.i(h, c_02);
            System.out.println(">>>> OFFLINE MAP READY id=" + h.vP + " tile=" + ba.pO + " size=" + ba.pM + "x" + ba.pN + " waypoints=" + a.length + " npcs=" + am.var_a_O_Y.size() + " mobs=" + am.var_a_O_X.size());
            x_0.ak(h.vP);
            return true;
        }
        catch (Exception exception) {
            System.out.println(">> OFFLINE: map resource/collision load failed id=" + h.vP);
            exception.printStackTrace();
            return false;
        }
    }

    public static boolean c(H h, c_0 c_02) {
        if (aa.aJ()) {
            return true;
        }
        long l2 = ServerGameClock.nowMillis();
        if (l2 - cB < 800L) {
            return false;
        }
        if (aa.b(h, c_02, l2)) {
            return true;
        }
        int n2 = 0;
        while (n2 < a.length) {
            block9: {
                b b2;
                block8: {
                    b2 = a[n2];
                    if (!b2.he) break block8;
                    if (b2.l(c_02.var_int_p, c_02.var_int_q)) break block9;
                    b2.he = false;
                }
                if (!b2.hc && b2.Ah >= 0 && b2.l(c_02.var_int_p, c_02.var_int_q)) {
                    return aa.a(b2, h, c_02, l2);
                }
            }
            ++n2;
        }
        return false;
    }

    public static boolean c(int n2, int n3, int n4, int n5) {
        if (aa.aJ()) {
            return true;
        }
        H h = r_0.a().var_a_a_H_b;
        c_0 c_02 = c_0.a_c_0_a();
        if (h == null || c_02 == null) {
            return false;
        }
        int n6 = 0;
        while (n6 < a.length) {
            b b2 = a[n6];
            if (b2.hc && b2.Ad == n2 && b2.Ae == n3 && b2.Af == n4 && b2.Ag == n5) {
                boolean bl2 = b2.he;
                b2.he = false;
                if (!(b2.m(c_02.var_int_p, c_02.var_int_q) || h.vP == 47 && b2.Ah == 46 && b2.l(c_02.var_int_p, c_02.var_int_q))) {
                    return false;
                }
                System.out.println(">>>> WP2 MANUAL map=" + h.vP + " target=" + b2.Ah + " pos=" + c_02.var_int_p + "," + c_02.var_int_q + " awaitingWas=" + bl2);
                boolean bl3 = aa.a(b2, h, c_02, ServerGameClock.nowMillis());
                System.out.println(">>>> WP2 RESULT handled=" + bl3 + " changing=" + c_0.var_boolean_F);
                return bl3;
            }
            ++n6;
        }
        return false;
    }

    private static boolean b(H h, c_0 c_02, long l2) {
        boolean bl2;
        if (h.vP != 45 && h.vP != 46) {
            return false;
        }
        boolean bl3 = bl2 = c_02.var_int_p >= 35 && c_02.var_int_p <= 685 && c_02.var_int_q >= 550 && c_02.var_int_q <= 560;
        if (zX == h.vP) {
            if (bl2) {
                return false;
            }
            zX = -1;
        }
        if (!bl2) {
            return false;
        }
        int n2 = h.vP + 1;
        if (y.e(n2) == null) {
            return false;
        }
        cB = l2;
        int n3 = h.vP == 45 ? 420 : 636;
        return aa.a(h, c_02, n2, n3, 150, null);
    }

    private static boolean a(b b2, H h, c_0 c_02, long l2) {
        if (!KarinLadder.canTravel(h.vP, b2.Ah)) {
            return true;
        }
        if (!b_0.f(h.vP, b2.Ah)) {
            cB = l2;
            aa.a(b2, h, c_02);
            return true;
        }
        if (b2.Ah < 0 || y.e(b2.Ah) == null) {
            return false;
        }
        if (!x_0.k(h, b2.Ah)) {
            cB = l2;
            aa.a(b2, h, c_02);
            return true;
        }
        if (!b_0.f(h.vP, b2.Ah)) {
            cB = l2;
            aa.a(b2, h, c_02);
            return true;
        }
        int n2 = b2.Ah;
        if (CDRD.tryKarinGate(n2)) {
            return true;
        }
        if (!CDRDBDKBBridge.canTravelToPersist(n2)) {
            cB = l2;
            aa.a(b2, h, c_02);
            return true;
        }
        int n3 = h.vP;
        cB = l2;
        return aa.a(h, c_02, b2.Ah, b2.Ai, b2.Aj, new ac(n3, b2));
    }

    public static boolean aI() {
        if (aa.aJ()) {
            return true;
        }
        if (ServerGameClock.nowMillis() - cB < 1000L) {
            return true;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null) {
            H h = r_0.a().var_a_a_H_b;
            if (h != null && h.vP == 47 && aa.d(h, c_02)) {
                return true;
            }
            int n2 = 0;
            while (n2 < a.length) {
                b b2 = a[n2];
                if (b2.he && b2.l(c_02.var_int_p, c_02.var_int_q)) {
                    return true;
                }
                ++n2;
            }
        }
        return false;
    }

    private static boolean d(H h, c_0 c_02) {
        int n2 = 0;
        while (n2 < a.length) {
            b b2 = a[n2];
            if (b2.hc && b2.Ah == 46 && b2.l(c_02.var_int_p, c_02.var_int_q)) {
                return aa.a(b2, h, c_02, ServerGameClock.nowMillis());
            }
            ++n2;
        }
        return false;
    }

    public static boolean d(int n2, int n3, int n4) {
        return aa.a(n2, n3, n4, null);
    }

    public static boolean oz$travel0(int n2, int n3, int n4, a a2) {
        if (!KarinLadder.canTravel(ba.pU, n2)) {
            return true;
        }
        H h = r_0.a().var_a_a_H_b;
        c_0 c_02 = c_0.a_c_0_a();
        if (h == null || y.e(n2) == null) {
            return false;
        }
        if (aa.aJ()) {
            return false;
        }
        if (!x_0.k(h, n2)) {
            return true;
        }
        if (!b_0.f(h.vP, n2)) {
            return true;
        }
        int n5 = n2;
        if (CDRD.tryKarinGate(n5)) {
            return true;
        }
        if (!CDRDBDKBBridge.canTravelToPersist(n5)) {
            return true;
        }
        cB = ServerGameClock.nowMillis();
        return aa.a(h, c_02, n2, n3, n4, a2);
    }

    private static boolean a(H h, c_0 c_02, int n2, int n3, int n4, a a2) {
        if (h == null || c_02 == null || y.e(n2) == null) {
            return false;
        }
        if (!aa.aK()) {
            return false;
        }
        int n5 = h.vP;
        int n6 = h.cp;
        int n7 = h.cq;
        aa.gN();
        c_0.var_boolean_F = true;
        try {
            new Thread(new ad(h, n2, n3, n4, c_02, n5, n6, n7, a2)).start();
            return true;
        }
        catch (Exception exception) {
            c_0.var_boolean_F = false;
            aa.gM();
            aa.gO();
            return false;
        }
    }

    public static synchronized boolean aJ() {
        return hb;
    }

    private static synchronized boolean aK() {
        if (hb) {
            return false;
        }
        hb = true;
        return true;
    }

    private static synchronized void gM() {
        hb = false;
    }

    private static void a(b b2, H h, c_0 c_02) {
        int n2 = c_02.var_int_p;
        int n3 = c_02.var_int_q;
        if (n2 >= ba.pM - 60) {
            n2 = ba.pM - 60;
        } else if (n2 <= 60) {
            n2 = 60;
        }
        aa.f(c_02, n2, n3);
        aa.t(c_02);
        h.cp = n2;
        h.cq = n3;
        System.out.println(">>>> OFFLINE WAYPOINT: locked " + b2.r + ", reset to " + n2 + "," + n3);
    }

    public static boolean k(int n2, int n3) {
        return aa.a(n2, n3, false, false);
    }

    public static boolean a(int n2, int n3, boolean bl2, boolean bl3) {
        return aa.a(n2, n3, bl2, bl3, false, false);
    }

    public static boolean a(int n2, int n3, boolean bl2) {
        return aa.a(n2, n3, bl2, false, false, true);
    }

    public static boolean b(int n2, int n3, boolean bl2) {
        return aa.a(n2, n3, bl2, false, true, false);
    }

    private static boolean a(int n2, int n3, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        int n4 = 0;
        while (n4 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n4);
            if (m2.cF == n2 && m2.var_long_B > 0L) {
                long l2;
                if (h_0.boolean_f(m2)) {
                    return true;
                }
                boolean bl6 = a.a.d_0.c(m2);
                if (bl6 && !a.a.d_0.d(m2)) {
                    return true;
                }
                if (bl3) {
                    am.a("H\u1ee5t", m2.cp, m2.cq - m2.cm, 0, -2, 4);
                    return true;
                }
                boolean bl7 = f_0.ai() && !bl6 && m2.cG != 117;
                long l3 = bl7 ? m2.var_long_B : (long)n3;
                l3 = WukongMountain.capPlayerMobDamage(l3);
                if ((l3 = SuperMobCycle.adjustIncomingDamage(m2, l3)) >= (l2 = m2.var_long_B)) {
                    l3 = l2;
                }
                if (!bl7 && !bl6 && m2.var_long_B == m2.var_long_C && l3 >= l2) {
                    l3 = l2 - 1L;
                }
                if (!(bl7 || bl6 || m2.cG != 0 && m2.cG != 103 || l3 <= m2.var_long_C / 10L)) {
                    l3 = m2.var_long_C / 10L;
                }
                if (bl6 && (l3 = a.a.d_0.a(m2, l3)) <= 0L) {
                    return true;
                }
                m2.var_long_B -= l3;
                m2.aq();
                H h = r_0.a().var_a_a_H_b;
                if (bl5 && h != null) {
                    x.a(h, l3, m2.cp, m2.cq, true);
                }
                if (!bl6 && h != null) {
                    if (bl4) {
                        l.e((int)l3, m2.cG == 117);
                        h_0.e(m2);
                    } else {
                        aa.a(h, m2, (int)l3);
                    }
                }
                if (m2.var_long_B > 0L) {
                    m2.void_e();
                    am.a("-" + l3, m2.cp, m2.cq - m2.cm, 0, -2, bl2 ? 3 : 5);
                    return true;
                }
                m2.var_long_B = 0L;
                m2.h();
                c_0 c_02 = c_0.a_c_0_a();
                if (c_02 != null && c_02.var_a_m_a == m2) {
                    am.a_am_a().lK = 0;
                    c_02.var_a_m_a = null;
                    c_0.var_boolean_Y = false;
                }
                int n5 = m2.cG;
                boolean bl8 = a.a.d_0.c(m2);
                if (!bl8 && h != null) {
                    int[] nArray;
                    int n6 = x_0.W(n5);
                    int[] nArray2 = aa.a(m2, h, bl4);
                    if (n6 >= 0) {
                        nArray = new int[nArray2.length + 1];
                        System.arraycopy(nArray2, 0, nArray, 0, nArray2.length);
                        nArray[nArray2.length] = h_0.a(m2, n6, 1);
                    } else {
                        nArray = nArray2;
                    }
                    if (false && (h.bb == 2 || h.bb == 1)) {
                        int n7 = 0;
                        while (n7 < nArray.length) {
                            h_0.am(nArray[n7]);
                            ++n7;
                        }
                    } else if (x.boolean_h(h, 219)) {
                        int n8 = 0;
                        while (n8 < nArray.length) {
                            h_0.d(nArray[n8], false);
                            ++n8;
                        }
                    }
                }
                if (bl8) {
                    a.a.d_0.e(m2);
                } else {
                    HiruBridge.death1(m2);
                    HiruBridge.death2(m2);
                }
                System.out.println(">> OFFLINE COMBAT: defeated " + (bl8 ? "boss" : "mob") + " template=" + n5 + " runtime=" + n2);
                return true;
            }
            ++n4;
        }
        return false;
    }

    private static void tm$reward(H h, m m2, int n2) {
        long l2;
        int n3;
        int n4;
        long l3 = (long)((double)n2 + (double)m2.var_long_C * 5.0E-4);
        if (m2.cG == 0 || m2.cG == 117) {
            l3 = 1L;
        }
        int n5 = aa.g(h.bT);
        int n6 = m2.cI;
        if (b_0.m(ba.pU)) {
            n6 = n5;
        }
        if ((n4 = n5 - n6) < 0) {
            n4 = -n4;
        }
        if (n4 > 5 && n5 > n6) {
            l3 = 1L;
        } else {
            double d2 = (double)((int)((double)n4 * 0.5)) + 1.25;
            l3 = (long)((double)l3 / d2);
        }
        if (l3 < 1L) {
            l3 = 1L;
        }
        if (l3 > Integer.MAX_VALUE) {
            l3 = Integer.MAX_VALUE;
        }
        long l4 = (n3 = x.l(h)) > 1 ? l3 * (long)n3 : l3;
        l4 = u_0.b(l4);
        if ((l4 = x.long_d(h, l4)) < 1L) {
            l4 = 1L;
        }
        if (m2.cG == 117 && l4 > 1L) {
            l4 = 1L;
        }
        if ((l2 = RewardLootFix.awardPlayerCombat(h, l4, l4)) <= 0L) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_long_a = h.bT;
        c_02.var_long_i = h.bU;
        c_02.void_m();
        int n7 = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
        am.a("+" + n7, c_02.var_int_p, c_02.var_int_q - c_02.var_int_P, 0, -4, 2);
        am.a("+" + n7, c_02.var_int_p, c_02.var_int_q - c_02.var_int_P - 10, 0, -2, 1);
    }

    private static int[] a(m m2, H h, boolean bl2) {
        int n2;
        int n3;
        if (CF.suppress(m2)) {
            return new int[0];
        }
        int n4 = ba.pU;
        int[] nArray = new int[24];
        int n5 = 0;
        if (m2.cG >= 58 && m2.cG <= 65 && x.boolean_g(h, 379) && w_0.rollDropOne(20)) {
            nArray[n5++] = h_0.a(m2, 380, 1);
            System.out.println(">>>> OFFLINE CAPSULE DROP: item 380 from mob=" + m2.cG);
        }
        int n6 = h.aX == 0 ? 11 : (n3 = h.aX == 1 ? 12 : 10);
        if (h.yk == 8 && h.an == 1 && m2.cG == n3) {
            nArray[n5++] = h_0.a(m2, 20, 1);
        }
        if (aa.aa(n4)) {
            if (h_0.w(100) >= -1) {
                nArray[n5++] = aa.a(m2, n4);
            }
            if (h_0.w(100) < -1) {
                nArray[n5++] = h_0.a(m2, 225, 1, 74, 0);
            }
            if (h_0.w(100) < 0) {
                nArray[n5++] = h_0.a(m2, aa.a(h, m2), 1);
            }
            if (h_0.w(1) != 0 && aa.p(h, n2 = aa.a(h, m2))) {
                nArray[n5++] = h_0.a(m2, n2, 1, 107, aa.E());
            }
            if (!true) {
                nArray[n5++] = h_0.a(m2, 1074 + h_0.w(5), 1);
            }
            if (h_0.w(1000) < -1) {
                nArray[n5++] = h_0.a(m2, 226, 1);
            }
            if (!true) {
                nArray[n5++] = h_0.a(m2, 193, 1);
            }
            if (h_0.w(100) < -1) {
                nArray[n5++] = h_0.a(m2, aa.F(), 1);
            }
        }
        n5 = RewardLootFix.addGemDrop(m2, nArray, n5);
        if (!aa.boolean_X(n4)) {
            if (!true) {
                nArray[n5++] = h_0.a(m2, 1634, 1);
            }
        }
        if (!aa.V(n4) && h_0.w(100) < -1) {
            nArray[n5++] = h_0.a(m2, 1778, 1);
        }
        if (aa.U(n4) && w_0.rollDrop(100, 20)) {
            n2 = h_0.w(4);
            nArray[n5++] = h_0.a(m2, 220 + n2, 1, 71 - n2, 0);
        }
        if (aa.U(n4) && aa.d(h, 555, 567) && w_0.rollDrop(100, 5)) {
            nArray[n5++] = h_0.a(m2, 663 + h_0.w(5), 1);
        }
        if (!aa.boolean_Y(n4)) {
            if (!true) {
                nArray[n5++] = h_0.a(m2, 1229, 1);
            }
        }
        if (aa.boolean_Y(n4) && aa.d(h, 650, 662) && w_0.rollDrop(1000, 5)) {
            nArray[n5++] = h_0.a(m2, 1066 + h_0.w(2), 1);
        }
        if ((n4 >= 53 && n4 <= 62 || n4 >= 135 && n4 <= 138) && aa.d(h, 650, 662) && n5 < 24 && w_0.rollDrop(1000, 5)) {
            nArray[n5++] = h_0.a(m2, 1069, 1);
        }
        if (!aa.Z(n4)) {
            if (!true) {
                nArray[n5++] = h_0.a(m2, 541, 1);
            }
        }
        if (aa.U(n4) && w_0.rollDrop(1000, 1)) {
            nArray[n5++] = aa.c(m2);
        }
        if (n4 >= 0 && aa.a(h, bl2) && w_0.rollDrop(100, 5)) {
            nArray[n5++] = h_0.a(m2, 441 + h_0.w(7), 1);
            if (m2.cG >= 58 && m2.cG <= 65 && x.boolean_g(h, 379) && n5 < 24 && (n2 = h_0.a(m2, 380, 1)) >= 0) {
                nArray[n5] = n2;
                ++n5;
            }
        }
        n5 = WukongMountain.addPeachDrops(m2, nArray, n5);
        int[] nArray2 = new int[n5];
        System.arraycopy(nArray, 0, nArray2, 0, n5);
        aa.customDrop(m2);
        return nArray2;
    }

    private static int b(m m2, int n2, int n3) {
        int n4 = n2 + h_0.w(n3 - n2 + 1);
        return h_0.a(m2, n4 < 3000 ? 188 : (n4 < 5000 ? 189 : 190), n4);
    }

    private static int a(m m2, int n2) {
        if (aa.U(n2)) {
            return h_0.a(m2, 190, 150000 + h_0.w(100001));
        }
        if (aa.T(n2)) {
            return h_0.a(m2, 190, 80000 + h_0.w(70001));
        }
        if (aa.S(n2)) {
            return aa.b(m2, 2000, 6000);
        }
        return aa.b(m2, 500, 3000);
    }

    private static int a(H h, m m2) {
        int n2;
        byte by2 = h.aX < 0 || h.aX > 2 ? (byte)0 : h.aX;
        int n3 = m2.cI;
        if (n3 < 1) {
            n3 = 1;
        }
        if (n3 > 12) {
            n3 = 12;
        }
        if ((n2 = h_0.w(100)) < 50 && n3 > 1) {
            --n3;
        } else if (n2 < 80 && n3 > 2) {
            n3 -= 2;
        }
        return d[by2][h_0.w(5)][n3 - 1];
    }

    private static int E() {
        int n2 = h_0.w(100);
        return n2 < 70 ? 1 : (n2 < 95 ? 2 : 3);
    }

    private static int F() {
        int n2 = h_0.w(100);
        return n2 < 10 ? 17 : (n2 < 30 ? 18 : (n2 < 60 ? 19 : 20));
    }

    private static boolean p(H h, int n2) {
        int n3 = aa.int_X(n2);
        return n3 > 0 && h.bT <= w[n3 - 1];
    }

    private static int int_X(int n2) {
        int n3 = 0;
        while (n3 < d.length) {
            int n4 = 0;
            while (n4 < d[n3].length) {
                int[] nArray = d[n3][n4];
                int n5 = 0;
                while (n5 < nArray.length) {
                    if (nArray[n5] == n2) {
                        return n5 + 1;
                    }
                    ++n5;
                }
                ++n4;
            }
            ++n3;
        }
        return 0;
    }

    private static int c(m m2) {
        int n2 = h_0.w(100);
        int n3 = n2 < 10 ? 4 : (n2 < 25 ? 2 : (n2 < 45 ? 1 : (n2 < 75 ? 0 : 3)));
        int n4 = h_0.w(3);
        int[][] nArrayArray = new int[][]{{555, 556, 562, 563}, {557, 558, 564, 565}, {559, 560, 566, 567}};
        int n5 = n3 == 4 ? 561 : nArrayArray[n4][n3];
        int n6 = 100 + h_0.w(15);
        int[] nArray = new int[6];
        int[] nArray2 = new int[6];
        int n7 = aa.a(n5, n6, nArray, nArray2);
        if (h_0.w(100) < 30 && h_0.w(100) < 70) {
            nArray[n7] = h_0.w(2) == 0 ? 86 : 87;
            nArray2[n7++] = 0;
        }
        nArray[n7] = 21;
        nArray2[n7++] = 15 + h_0.w(2);
        nArray[n7] = 107;
        nArray2[n7++] = aa.E();
        int[] nArray3 = new int[n7];
        int[] nArray4 = new int[n7];
        System.arraycopy(nArray, 0, nArray3, 0, n7);
        System.arraycopy(nArray2, 0, nArray4, 0, n7);
        return h_0.a(m2, n5, 1, nArray3, nArray4);
    }

    private static int a(int n2, int n3, int[] nArray, int[] nArray2) {
        int n4;
        switch (n2) {
            case 555: {
                n4 = 800;
                break;
            }
            case 557: {
                n4 = 850;
                break;
            }
            case 559: {
                n4 = 900;
                break;
            }
            case 562: {
                n4 = 4400;
                break;
            }
            case 564: {
                n4 = 4300;
                break;
            }
            case 566: {
                n4 = 4500;
                break;
            }
            case 561: {
                nArray[0] = 14;
                nArray2[0] = 14 * n3 / 100;
                return 1;
            }
            case 556: {
                int n5 = 52000;
                return aa.a(nArray, nArray2, 22, 27, n5, n3);
            }
            case 558: {
                int n6 = 50000;
                return aa.a(nArray, nArray2, 22, 27, n6, n3);
            }
            case 560: {
                int n7 = 48000;
                return aa.a(nArray, nArray2, 22, 27, n7, n3);
            }
            case 563: {
                int n8 = 48000;
                return aa.a(nArray, nArray2, 23, 28, n8, n3);
            }
            case 565: {
                int n9 = 50000;
                return aa.a(nArray, nArray2, 23, 28, n9, n3);
            }
            case 567: {
                int n10 = 46000;
                nArray[0] = 23;
                nArray2[0] = n10 * n3 / 100 / 1000;
                nArray[1] = 28;
                nArray2[1] = n10 * n3 / 100 * 150 / 1000;
                return 2;
            }
            default: {
                return 0;
            }
        }
        nArray[0] = n2 == 555 || n2 == 557 || n2 == 559 ? 47 : 0;
        nArray2[0] = n4 * n3 / 100;
        if (n3 > 100) {
            nArray[1] = 206;
            nArray2[1] = n3 - 100;
            return 2;
        }
        return 1;
    }

    private static int a(int[] nArray, int[] nArray2, int n2, int n3, int n4, int n5) {
        int n6 = n4 * n5 / 100;
        nArray[0] = n2;
        nArray2[0] = n6 / 1000;
        nArray[1] = n3;
        nArray2[1] = n6 / 20;
        if (n5 > 100) {
            nArray[2] = 206;
            nArray2[2] = n5 - 100;
            return 3;
        }
        return 2;
    }

    private static boolean R(int n2) {
        return n2 <= 38 && n2 != 24 && n2 != 25 && n2 != 26 && n2 != 0 && n2 != 7 && n2 != 14 && n2 != 21 && n2 != 22 && n2 != 23;
    }

    private static boolean S(int n2) {
        return n2 >= 63 && n2 <= 83;
    }

    private static boolean T(int n2) {
        return n2 >= 92 && n2 <= 94 || n2 >= 96 && n2 <= 100 || n2 == 102 || n2 == 103;
    }

    private static boolean U(int n2) {
        return n2 >= 105 && n2 <= 110;
    }

    private static boolean V(int n2) {
        return n2 >= 53 && n2 <= 62;
    }

    private static boolean W(int n2) {
        return n2 >= 135 && n2 <= 138 || n2 >= 53 && n2 <= 62 || n2 >= 141 && n2 <= 144 || n2 >= 147 && n2 <= 152 && n2 != 150;
    }

    private static boolean boolean_X(int n2) {
        return n2 == 1 || n2 == 2 || n2 == 3 || n2 == 8 || n2 == 9 || n2 == 11 || n2 == 15 || n2 == 16 || n2 == 17;
    }

    private static boolean boolean_Y(int n2) {
        return n2 == 155;
    }

    private static boolean Z(int n2) {
        return n2 >= 122 && n2 <= 124;
    }

    private static boolean aa(int n2) {
        return n2 >= 0 && !aa.W(n2) && !aa.V(n2) && !aa.boolean_Y(n2);
    }

    private static boolean d(H h, int n2, int n3) {
        int n4 = 0;
        while (n4 < 5) {
            w_0 w_02 = h.d[n4];
            if (w_02 == null || w_02.av() || w_02.cG < n2 || w_02.cG > n3) {
                return false;
            }
            ++n4;
        }
        return true;
    }

    private static boolean a(H h, boolean bl2) {
        w_0[] w_0Array;
        w_0[] w_0Array2 = w_0Array = bl2 ? h.b : h.d;
        if (w_0Array == null || w_0Array.length <= 5) {
            return false;
        }
        w_0 w_02 = w_0Array[5];
        return w_02 != null && !w_02.av() && w_02.cG == 461;
    }

    private static void gN() {
        ai_0.ci = true;
        c_0.var_boolean_H = true;
        ai_0.cx();
        ai_0.cw();
        try {
            if (ai_0.var_a_ai_0_b != null) {
                ai_0.var_a_ai_0_b.repaint();
                ai_0.var_a_ai_0_b.serviceRepaints();
            }
        }
        catch (Exception exception) {}
    }

    private static void gO() {
        c_0.var_boolean_H = false;
        ai_0.ci = false;
        try {
            if (ai_0.var_a_ai_0_b != null) {
                ai_0.var_a_ai_0_b.repaint();
            }
        }
        catch (Exception exception) {}
    }

    private static int g(long l2) {
        long[] lArray = new long[]{3000L, 15000L, 40000L, 90000L, 170000L, 340000L, 700000L, 1500000L, 15000000L, 150000000L, 1500000000L, 5000000000L, 10000000000L, 40000000000L, 50010000000L, 60010000000L, 70010000000L, 80010000000L, 90010000000L};
        int n2 = 0;
        while (n2 < lArray.length) {
            if (l2 < lArray[n2]) {
                return n2;
            }
            ++n2;
        }
        return lArray.length;
    }

    private static void f(c_0 c_02, int n2, int n3) {
        c_02.var_int_p = n2;
        c_02.var_int_q = n3;
        c_02.var_int_g = n2;
        c_02.var_int_h = n3;
        c_02.ar = n2;
        c_02.as = n3;
    }

    private static void t(c_0 c_02) {
        c_02.R();
        c_02.var_boolean_I = false;
        c_02.var_int_r = 0;
        c_02.var_int_s = 0;
        c_02.var_int_w = 4;
        c_02.var_a_bT_a = null;
        c_02.var_a_m_a = null;
        c_02.var_a_c_0_a = null;
        c_02.var_a_bv_0_a = null;
        c_02.var_a_bk_0_a = null;
        c_02.var_a_bo_0_a = null;
        c_02.c(false);
        c_02.var_a_bo_0_b = null;
        c_02.var_boolean_x = false;
    }

    private static void i(H h, c_0 c_02) {
        if (h.vP != 46 || h.cp < 35 || h.cp > 685 || h.cq < 550 || h.cq > 560) {
            return;
        }
        c_02.var_a_bT_a = new bT(420, 408);
        c_02.var_int_x = c_02.var_int_p > 420 ? -1 : 1;
    }

    private static void gP() {
        bO.fd();
        am.cG();
        am.var_a_O_X.aL();
        am.U.aL();
        am.var_a_O_Y.aL();
        am.V.aL();
        am.a_am_a().var_a_ae_0_a = null;
        ba.var_a_O_aj.aL();
        ba.al.aL();
        bF.eX();
        at_0.ai.aL();
        G.t.aL();
        a = new b[0];
    }

    private static void gQ() {
        if (ba.ak.size() >= c.Ak) {
            return;
        }
        ba.ak.aL();
        int n2 = 0;
        while (n2 < c.u.length) {
            String[] stringArray = c.u[n2];
            if (stringArray != null && stringArray.length >= 5) {
                bF bF2 = new bF();
                bF2.tn = d_0.b(stringArray[0], n2);
                bF2.ai = (short)d_0.b(stringArray[1], -1);
                bF2.aI = (byte)d_0.b(stringArray[2], 1);
                bF2.tr = d_0.b(stringArray[3], 0);
                bF2.ts = d_0.b(stringArray[4], 0);
                ba.ak.b(bF2);
            }
            ++n2;
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void aH(int var0) {
        block41: {
            if (var0 == 186) {
                var0 = 113;
            }
            if (ba.pU != 186 && ai_0.cg) {
                return;
            }
            var1_1 = null;
            var2_2 = null;
            var3_3 = 0;
            var1_1 = i_0.a("/map/item_bg_map_data/" + var0);
            if (var1_1 != null) break block41;
            System.out.println(">> OFFLINE: no map background layout id=" + var0);
            try {
                if (var2_2 != null) {
                    var2_2.close();
                } else if (var1_1 != null) {
                    var1_1.close();
                }
            }
            catch (Exception v0) {}
            return;
        }
        try {
            try {
                var2_2 = new DataInputStream(var1_1);
                var4_4 = var2_2.readUnsignedShort();
                var5_6 = 0;
                while (var5_6 < var4_4) {
                    block43: {
                        var6_7 = var2_2.readUnsignedShort();
                        var7_8 = var2_2.readShort();
                        var8_9 = var2_2.readShort();
                        var9_10 = ba.a(var6_7);
                        if (var9_10 == null || var9_10.ai < 0) break block43;
                        var10_11 = new bF();
                        var10_11.tn = var6_7;
                        var10_11.ai = var9_10.ai;
                        if (var0 == 210) {
                            var10_11.ai = (short)496;
                        }
                        if (var0 == 211 && var6_7 == 593) {
                            var10_11.ai = (short)497;
                        }
                        if (var0 == 201) {
                            var10_11.ai = (short)489;
                        }
                        if (var0 == 202) {
                            var10_11.ai = (short)490;
                        }
                        if (var0 == 203) {
                            var10_11.ai = (short)491;
                        }
                        if (var0 == 204) {
                            var10_11.ai = (short)492;
                        }
                        if (var0 == 205) {
                            var10_11.ai = (short)493;
                        }
                        if (var0 == 206) {
                            var10_11.ai = (short)488;
                        }
                        if (var0 == 207) {
                            var10_11.ai = (short)494;
                        }
                        if (var0 == 208) {
                            var10_11.ai = (short)495;
                        }
                        if (var0 == 209) {
                            var10_11.ai = (short)487;
                        }
                        if (var0 == 212 && var6_7 == 593) {
                            var10_11.ai = (short)498;
                        }
                        var10_11.aI = var9_10.aI;
                        var10_11.tr = var9_10.tr;
                        var10_11.ts = var9_10.ts;
                        if (var0 == 213 && var6_7 == 593) {
                            var10_11.ai = (short)499;
                        }
                        var10_11.tp = var7_8 * ba.aA;
                        var10_11.tq = var8_9 * ba.aA;
                        if (var0 == 211 && var6_7 == 593) {
                            var10_11.tq += 10;
                        }
                        if (ba.h(var6_7)) {
                            v1 = var10_11.to = var5_6 % 2 == 0 ? 0 : 2;
                            if (ba.pU == 45) {
                                var10_11.to = 0;
                            }
                        }
                        if (bF.f.containsKey(String.valueOf(var10_11.ai))) ** GOTO lbl79
                        if (af.c("/mapBackGround/" + var10_11.ai + ".png") == null) {
                            System.out.println(">> OFFLINE: missing map background image=" + var10_11.ai);
                        } else {
                            bF.f.put(String.valueOf(var10_11.ai), af.c("/mapBackGround/" + var10_11.ai + ".png"));
lbl79:
                            // 2 sources

                            ba.al.b(var10_11);
                            ++var3_3;
                        }
                    }
                    ++var5_6;
                }
            }
            catch (Exception var4_5) {
                System.out.println(">> OFFLINE: map background load failed id=" + var0);
                var4_5.printStackTrace();
            }
        }
        catch (Throwable var12_12) {
            try {
                if (var2_2 != null) {
                    var2_2.close();
                } else if (var1_1 != null) {
                    var1_1.close();
                }
            }
            catch (Exception v2) {}
            throw var12_12;
        }
        try {
            if (var2_2 != null) {
                var2_2.close();
            } else if (var1_1 != null) {
                var1_1.close();
            }
        }
        catch (Exception v3) {}
        System.out.println(">>>> OFFLINE MAP BACKGROUND id=" + var0 + " items=" + var3_3);
    }

    private static void F(String string) {
        int[][] nArray = aa.a(string, true);
        b[] bArray = new b[nArray.length];
        int n2 = 0;
        int n3 = 0;
        while (n3 < nArray.length) {
            int[] nArray2 = nArray[n3];
            if (nArray2.length >= 9) {
                String string2 = aa.a(string, n2);
                boolean bl2 = nArray2[4] != 0;
                boolean bl3 = nArray2[5] != 0;
                b b2 = new b(nArray2[0], nArray2[1], nArray2[2], nArray2[3], nArray2[6], nArray2[7], nArray2[8], bl2, bl3, string2);
                new bb_0((short)nArray2[0], (short)nArray2[1], (short)nArray2[2], (short)nArray2[3], bl2, bl3, string2);
                bArray[n2++] = b2;
            }
            ++n3;
        }
        if (n2 != bArray.length) {
            b[] bArray2 = new b[n2];
            System.arraycopy(bArray, 0, bArray2, 0, n2);
            bArray = bArray2;
        }
        a = bArray;
    }

    private static void A(int n2, int n3) {
        int n4 = 0;
        while (n4 < a.length) {
            if (a[n4].l(n2, n3)) {
                aa.a[n4].he = true;
            }
            ++n4;
        }
    }

    private static void j(int n2, int n3, int n4) {
        zX = (n2 == 45 || n2 == 46) && n3 >= 35 && n3 <= 685 && n4 >= 550 && n4 <= 560 ? n2 : -1;
    }

    public static boolean e(int n2, int n3, int n4) {
        if (zX != n2) {
            return false;
        }
        if (n3 >= 35 && n3 <= 685 && n4 >= 550 && n4 <= 560) {
            return true;
        }
        zX = -1;
        return false;
    }

    private static void G(String string) {
        int[][] nArray = aa.a(string, false);
        int n2 = 0;
        while (n2 < nArray.length) {
            H h;
            int n3;
            int[] nArray2 = nArray[n2];
            if (nArray2.length >= 3 && ((n3 = nArray2[0]) != 71 || (h = r_0.a().var_a_a_H_b) != null && !(ba.pU != 162 ? ba.pU != 160 || h.yk <= 29 && (h.yk != 29 || h.an < 7) : h.yk != 29 || h.an != 5))) {
                if (n3 >= 0 && bv_0.var_a_o_0_arr_a != null && n3 < bv_0.var_a_o_0_arr_a.length && n3 != 6 && n3 != 52 && n3 != 74 && n3 != 81 && n3 != 84) {
                    Object object;
                    if (n3 == 50) {
                        object = r_0.a().var_a_a_H_b;
                        if (object != null && ((H)object).cl > 0L) {
                            aa.k(n2, nArray2[1], nArray2[2]);
                        }
                    } else if (n3 == 4) {
                        a.a.A.m(n2, nArray2[1], nArray2[2], aa.int_Y(n3));
                    } else {
                        object = bv_0.var_a_o_0_arr_a[n3];
                        if (object != null && aa.a((o_0)object)) {
                            am.var_a_O_Y.b(new bv_0(n2, 0, nArray2[1], nArray2[2] + 3, n3, aa.int_Y(n3)));
                        }
                    }
                }
            }
            ++n2;
        }
    }

    public static void gR() {
        String[] stringArray;
        int n2 = am.var_a_O_Y.size() - 1;
        while (n2 >= 0) {
            stringArray = (String[])am.var_a_O_Y.elementAt(n2);
            if (stringArray != null && stringArray.var_a_o_0_a != null && stringArray.var_a_o_0_a.cU == 50) {
                am.var_a_O_Y.o(n2);
            }
            --n2;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h == null || h.cl <= 0L || h.vP != 21 + h.aX) {
            return;
        }
        stringArray = d_0.a(z_0.u, h.vP);
        if (stringArray == null || stringArray.length <= 12) {
            return;
        }
        int[][] nArray = aa.a(stringArray[12], false);
        int n3 = 0;
        while (n3 < nArray.length) {
            if (nArray[n3].length >= 3 && nArray[n3][0] == 50) {
                aa.k(n3, nArray[n3][1], nArray[n3][2]);
                return;
            }
            ++n3;
        }
    }

    private static void k(int n2, int n3, int n4) {
        long l2;
        bv_0 bv_02 = new bv_0(n2, 0, n3, n4 + 3, 50, aa.int_Y(50));
        bv_02.cp = new int[]{4664};
        H h = r_0.a().var_a_a_H_b;
        long l3 = l2 = h == null ? 0L : h.cl - ServerGameClock.nowMillis();
        int n5 = l2 <= 0L ? 0 : (l2 / 1000L > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)(l2 / 1000L));
        bv_02.c((byte)0, n5);
        am.var_a_O_Y.b(bv_02);
    }

    private static void H(String string) {
        Object object;
        int[][] nArray = aa.a(string, false);
        int n2 = 0;
        while (n2 < nArray.length) {
            object = nArray[n2];
            if (((int[])object).length >= 5 && object[0] >= 0 && object[0] < m.var_a_A_arr_a.length) {
                aa.a(n2 + 1, object[0], object[1], (long)object[2], object[3], object[4]);
            }
            ++n2;
        }
        n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            object = (m)am.var_a_O_X.elementAt(n2);
            if (object != null) {
                a.a.c_0.F(object.cG);
            }
            ++n2;
        }
    }

    public static void B(int n2, int n3) {
        aa.a(n2, n3, null);
    }

    public static void a(int n2, int n3, String string) {
        m m2;
        int n4;
        if (string == null && am.var_a_O_X.size() > 0) {
            return;
        }
        if (string != null) {
            n4 = 0;
            while (n4 < am.var_a_O_X.size()) {
                m2 = (m)am.var_a_O_X.elementAt(n4);
                if (m2 != null && string.equals(m2.s) && m2.var_long_B > 0L) {
                    return;
                }
                ++n4;
            }
        }
        if (n3 < 1) {
            n3 = 1;
        }
        n4 = 0;
        while (n4 < n3) {
            if ((m2 = aa.a(zW++, n2, 20, 200000L, 160 + n4 * 110, c_0.a_c_0_a().var_int_q)) != null) {
                m2.s = string;
            }
            ++n4;
        }
        System.out.println(">>>> OFFLINE WORLD: quest encounter template=" + n2 + " count=" + n3);
    }

    public static m a(int n2, int n3, String string, long l2, int n4, int n5, int n6, int n7, boolean bl2, int n8, int n9) {
        m m2 = aa.a(n2, n3, 20, l2, n8, n9);
        if (m2 == null) {
            return null;
        }
        m2.s = string;
        m2.z = n5;
        m2.A = n6;
        m2.var_int_B = n4;
        m2.var_int_C = n7;
        m2.var_boolean_k = bl2;
        m2.aF = !bl2;
        return m2;
    }

    private static m tm$mob(int n2, int n3, int n4, long l2, int n5, int n6) {
        if (n3 < 0 || m.var_a_A_arr_a == null || n3 >= m.var_a_A_arr_a.length) {
            return null;
        }
        long l3 = l2 < 1L ? 1L : l2;
        return HiruMobFactory.make(n2, n3, n4, l3, n5, n6);
    }

    private static void gS() {
        int n2 = 0;
        int n3 = 0;
        while (n3 < B.u.length) {
            int n4 = d_0.b(B.u[n3][0], -1);
            if (n4 > n2) {
                n2 = n4;
            }
            ++n3;
        }
        if (bv_0.var_a_o_0_arr_a != null && bv_0.var_a_o_0_arr_a.length > n2) {
            return;
        }
        bv_0.var_a_o_0_arr_a = new o_0[n2 + 1];
        n3 = 0;
        while (n3 < bv_0.var_a_o_0_arr_a.length) {
            o_0 o_02 = new o_0();
            o_02.cU = n3;
            o_02.r = "NPC";
            o_02.cV = 0;
            o_02.cW = 0;
            o_02.cX = 0;
            o_02.b = new String[0][];
            bv_0.var_a_o_0_arr_a[n3] = o_02;
            ++n3;
        }
        n3 = 0;
        while (n3 < B.u.length) {
            String[] stringArray = B.u[n3];
            int n5 = d_0.b(stringArray[0], -1);
            if (n5 >= 0 && n5 < bv_0.var_a_o_0_arr_a.length) {
                o_0 o_03 = bv_0.var_a_o_0_arr_a[n5];
                o_03.r = stringArray[1];
                o_03.cV = d_0.b(stringArray[2], 0);
                o_03.cW = d_0.b(stringArray[3], 0);
                o_03.cX = d_0.b(stringArray[4], 0);
            }
            ++n3;
        }
    }

    private static void gT() {
        int n2 = 0;
        int n3 = 0;
        while (n3 < A.u.length) {
            int n4 = d_0.b(A.u[n3][0], -1);
            if (n4 > n2) {
                n2 = n4;
            }
            ++n3;
        }
        if (m.var_a_A_arr_a != null && m.var_a_A_arr_a.length > n2) {
            return;
        }
        m.var_a_A_arr_a = new a.A[n2 + 1];
        n3 = 0;
        while (n3 < m.var_a_A_arr_a.length) {
            m.var_a_A_arr_a[n3] = new a.A();
            ++n3;
        }
        n3 = 0;
        while (n3 < A.u.length) {
            String[] stringArray = A.u[n3];
            int n5 = d_0.b(stringArray[0], -1);
            if (n5 >= 0 && n5 < m.var_a_A_arr_a.length) {
                a.A a2 = m.var_a_A_arr_a[n5];
                a2.y = (byte)d_0.b(stringArray[1], 1);
                a2.v = stringArray[2];
                try {
                    a2.H = Long.parseLong(stringArray[3]);
                }
                catch (Exception exception) {
                    a2.H = 1L;
                }
                a2.w = (byte)d_0.b(stringArray[4], 33);
                a2.x = (byte)d_0.b(stringArray[5], 1);
                a2.z = (byte)d_0.b(stringArray[6], 0);
                a2.A = (byte)d_0.b(stringArray[7], 1);
            }
            ++n3;
        }
    }

    private static void gU() {
        if (am.var_int_arr_aV == null || am.var_int_arr_aV.length == 0) {
            am.var_int_arr_aV = new int[]{-1};
        }
        if (am.var_int_arr_aW == null || am.var_int_arr_aW.length == 0) {
            am.var_int_arr_aW = new int[1];
        }
    }

    private static boolean a(o_0 o_02) {
        if (o_02.cU == 3 || o_02.cU == 4 || o_02.cU == 5 || o_02.cU == 6 || o_02.cU == 50 || o_02.cU == 51) {
            return true;
        }
        return aa.ab(o_02.cV) && aa.ab(o_02.cW) && aa.ab(o_02.cX);
    }

    private static boolean ab(int n2) {
        return n2 >= 0 && am.var_a_az_0_arr_a != null && n2 < am.var_a_az_0_arr_a.length && am.var_a_az_0_arr_a[n2] != null;
    }

    private static int int_Y(int n2) {
        String[] stringArray = d_0.a(B.u, n2);
        return stringArray == null || stringArray.length < 6 ? 0 : d_0.b(stringArray[5], 0);
    }

    private static byte b(byte by2) {
        if (by2 > 0 && ba.m != null && by2 <= ba.m.length) {
            return by2;
        }
        System.out.println(">> OFFLINE: unsupported tile id=" + by2 + ", using tile 1");
        return 1;
    }

    private static byte a(String[] stringArray, int n2, byte by2) {
        if (stringArray == null || n2 < 0 || n2 >= stringArray.length) {
            return by2;
        }
        try {
            return Byte.parseByte(stringArray[n2]);
        }
        catch (Exception exception) {
            return by2;
        }
    }

    private static int[][] a(String string, boolean bl2) {
        if (string == null || string.length() == 0) {
            return new int[0][];
        }
        int[][] nArrayArray = new int[32][];
        int n2 = 0;
        int n3 = 0;
        int n4 = -1;
        int n5 = 0;
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            if (c2 == '[') {
                if (++n3 == 2) {
                    n4 = n5 + 1;
                }
            } else if (c2 == ']') {
                if (n3 == 2 && n4 >= 0) {
                    int n6;
                    String string2 = string.substring(n4, n5);
                    if (bl2 && (n6 = string2.indexOf(44)) >= 0) {
                        string2 = string2.substring(n6 + 1);
                    }
                    int[] nArray = aa.a(string2);
                    if (n2 >= nArrayArray.length) {
                        int[][] nArrayArray2 = new int[nArrayArray.length * 2][];
                        System.arraycopy(nArrayArray, 0, nArrayArray2, 0, nArrayArray.length);
                        nArrayArray = nArrayArray2;
                    }
                    nArrayArray[n2++] = nArray;
                    n4 = -1;
                }
                --n3;
            }
            ++n5;
        }
        int[][] nArrayArray3 = new int[n2][];
        System.arraycopy(nArrayArray, 0, nArrayArray3, 0, n2);
        return nArrayArray3;
    }

    private static int[] a(String string) {
        int[] nArray = new int[16];
        int n2 = 0;
        int n3 = 0;
        int n4 = 1;
        boolean bl2 = false;
        int n5 = 0;
        while (n5 < string.length()) {
            char c2 = string.charAt(n5);
            if (c2 == '-' && !bl2) {
                n4 = -1;
            } else if (c2 >= '0' && c2 <= '9') {
                n3 = n3 * 10 + c2 - 48;
                bl2 = true;
            } else if (bl2) {
                if (n2 >= nArray.length) {
                    int[] nArray2 = new int[nArray.length * 2];
                    System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
                    nArray = nArray2;
                }
                nArray[n2++] = n3 * n4;
                n3 = 0;
                n4 = 1;
                bl2 = false;
            }
            ++n5;
        }
        if (bl2) {
            if (n2 >= nArray.length) {
                int[] nArray3 = new int[nArray.length + 1];
                System.arraycopy(nArray, 0, nArray3, 0, nArray.length);
                nArray = nArray3;
            }
            nArray[n2++] = n3 * n4;
        }
        int[] nArray4 = new int[n2];
        System.arraycopy(nArray, 0, nArray4, 0, n2);
        return nArray4;
    }

    private static String a(String string, int n2) {
        if (string == null) {
            return "C\u1ed5ng d\u1ecbch chuy\u1ec3n";
        }
        int n3 = 0;
        int n4 = 0;
        int n5 = -1;
        int n6 = 0;
        while (n6 < string.length()) {
            char c2 = string.charAt(n6);
            if (c2 == '[') {
                if (++n3 == 2) {
                    n5 = n6 + 1;
                }
            } else if (c2 == ']') {
                String string2;
                int n7;
                if (n3 == 2 && n4++ == n2 && n5 >= 0 && (n7 = (string2 = string.substring(n5, n6)).indexOf(44)) > 0) {
                    String string3 = string2.substring(0, n7).replace('\\', ' ').replace('\"', ' ').trim();
                    return string3.length() == 0 ? "C\u1ed5ng d\u1ecbch chuy\u1ec3n" : string3;
                }
                --n3;
            }
            ++n6;
        }
        return "C\u1ed5ng d\u1ecbch chuy\u1ec3n";
    }

    static void gV() {
        aa.gM();
    }

    static void gW() {
        aa.gO();
    }

    static boolean oz$load0(H h, c_0 c_02) {
        return aa.b(h, c_02);
    }

    static void l(long l2) {
        cB = l2;
    }

    private static void customDrop(m m2) {
        int n2;
        block7: {
            block8: {
                block10: {
                    block9: {
                        w_0.maybeDropLevel1Activation(m2);
                        if (ba.pU >= 53 && ba.pU <= 62) {
                            CDRDMobCreateBridge.dropCampMobLoot(m2);
                        }
                        if (m2.cG != -239) break block7;
                        h_0.a(m2, 14 + h_0.w(7), 1);
                        if (!w_0.rollDrop(100, 10)) break block8;
                        int n3 = h_0.w(3);
                        if (n3 == 0) break block9;
                        if (n3 != 1) break block10;
                        h_0.a(m2, 558, 1);
                        break block8;
                    }
                    h_0.a(m2, 556, 1);
                    break block8;
                }
                h_0.a(m2, 560, 1);
            }
            return;
        }
        if (w_0.rollDrop(30, 1)) {
            n2 = h_0.a(m2, 224, 1);
            if (x.boolean_h(r_0.a().var_a_a_H_b, 219)) {
                h_0.d(n2, true);
            }
        }
        if (w_0.rollDrop(100, 5)) {
            n2 = h_0.a(m2, 18, 1);
            if (x.boolean_h(r_0.a().var_a_a_H_b, 219)) {
                h_0.d(n2, true);
            }
        }
        if (w_0.rollDrop(100, 2)) {
            n2 = h_0.a(m2, 20, 1);
            if (x.boolean_h(r_0.a().var_a_a_H_b, 219)) {
                h_0.d(n2, true);
            }
        }
    }

    private static m a(int n2, int n3, int n4, long l2, int n5, int n6) {
        m m2 = aa.tm$mob(n2, n3, n4, l2, n5, n6);
        CDRDMobCreateBridge.scaleMob(m2);
        return m2;
    }

    private static void a(H h, m m2, int n2) {
        long l2 = m2.var_long_C;
        m2.var_long_C = RewardLootFix.scaleRewardMobHp(l2);
        n2 = RewardLootFix.scaleRewardBase(n2);
        aa.tm$reward(h, m2, n2);
        m2.var_long_C = l2;
    }

    public static int tm$dropGod(m m2) {
        return aa.c(m2);
    }

    public static boolean debugWarp(int n2, int n3, int n4) {
        return aa.a(r_0.a().var_a_a_H_b, c_0.a_c_0_a(), n2, n3, n4, null);
    }

    public static boolean a(int n2, int n3, int n4, a a2) {
        OfflineZone.beforeTravel(n2);
        return aa.oz$travel0(n2, n3, n4, a2);
    }

    static boolean e(H h, c_0 c_02) {
        boolean bl2 = aa.oz$load0(h, c_02);
        if (bl2) {
            OfflineZone.onWorldLoaded();
        }
        return bl2;
    }

    public static interface a {
        public void n(boolean var1);
    }

    private static final class b {
        final int Ad;
        final int Ae;
        final int Af;
        final int Ag;
        final int Ah;
        final int Ai;
        final int Aj;
        final boolean hc;
        final boolean hd;
        final String r;
        boolean he;

        b(int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl2, boolean bl3, String string) {
            this.Ad = n2;
            this.Ae = n3;
            this.Af = n4;
            this.Ag = n5;
            this.Ah = n6;
            this.Ai = n7;
            this.Aj = n8;
            this.r = string;
            this.hc = bl2;
            this.hd = bl3;
        }

        boolean l(int n2, int n3) {
            int n4;
            int n5 = this.Ad < this.Af ? this.Ad : this.Af;
            int n6 = this.Ad > this.Af ? this.Ad : this.Af;
            int n7 = this.Ae < this.Ag ? this.Ae : this.Ag;
            int n8 = n4 = this.Ae > this.Ag ? this.Ae : this.Ag;
            return n2 >= n5 - 8 && n2 <= n6 + 8 && n3 >= n7 - 16 && n3 <= n4 + 16;
        }

        boolean m(int n2, int n3) {
            int n4;
            int n5 = this.Ad < this.Af ? this.Ad : this.Af;
            int n6 = this.Ad > this.Af ? this.Ad : this.Af;
            int n7 = this.Ae < this.Ag ? this.Ae : this.Ag;
            int n8 = n4 = this.Ae > this.Ag ? this.Ae : this.Ag;
            return n2 >= n5 && n2 <= n6 && n3 >= n7 && n3 <= n4;
        }
    }
}

