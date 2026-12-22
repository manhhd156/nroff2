/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.h_0;
import a.a.r_0;
import a.a.w_0;
import a.am;
import a.ba;
import a.bi_0;
import a.bv_0;
import a.c_0;
import a.d_0;
import a.m;
import patch.HiruBridge;
import patch.ServerGameClock;

public final class HirudegarnKKR {
    private static final int Fj = 126;
    private static final int Fk = 19;
    private static final long fm = 5000L;
    private static final long fn = 600000L;
    private static final long fo = 3000L;
    private static final boolean hM = true;
    private static H d;
    private static bi_0 a;
    private static boolean hN;
    private static int Fl;
    private static int Fm;
    private static long C;
    private static long fp;
    private static long fq;
    private static long fr;
    private static int Fn;
    private static int Fo;
    private static int Fp;
    private static int Fq;
    private static boolean hO;

    private HirudegarnKKR() {
    }

    public static boolean t(m m2) {
        return m2 != null && m2.cG == 70 && ba.pU == 126;
    }

    public static long a(m m2, long l2) {
        if (m2 == null || l2 <= 0L) {
            return 0L;
        }
        long l3 = l2 / 2L;
        long l4 = m2.var_long_B / (((long)Fl + 1L) * 20L);
        if (l4 <= 0L) {
            l4 = 1L;
        }
        return l3 > l4 ? l4 : l3;
    }

    public static void aq(int n2) {
        HirudegarnKKR.hV();
        hO = false;
        if (n2 != 126) {
            a = null;
            return;
        }
        bi_0 bi_02 = HirudegarnKKR.b();
        if (bi_02 == null) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        if (!hN) {
            hN = true;
            Fl = 0;
            Fm = 0;
            C = bi_02.C;
            fp = bi_02.B;
            Fn = bi_02.cp;
            Fo = bi_02.cq;
            fq = 0L;
            fr = 0L;
        } else {
            if (C <= 0L) {
                C = bi_02.C;
            }
            HirudegarnKKR.a(l2, false);
        }
        a = bi_02;
        HirudegarnKKR.hU();
    }

    public static void o(m m2) {
        block6: {
            block5: {
                HirudegarnKKR.hV();
                if (!HirudegarnKKR.t(m2)) break block5;
                if (!hN) {
                    HirudegarnKKR.aq(126);
                }
                if (fq == 0L && Fl <= 2) break block6;
            }
            return;
        }
        if (m2 instanceof bi_0) {
            a = (bi_0)m2;
        }
        fp = 0L;
        Fp = m2.cp;
        Fq = m2.cq;
        Fn = m2.cp;
        Fo = m2.cq;
        fq = ServerGameClock.nowMillis();
    }

    public static void a(long l2) {
        int[] nArray;
        HirudegarnKKR.hV();
        if (ba.pU != 126) {
            a = null;
            hO = false;
            return;
        }
        hO = false;
        if (a == null || !HirudegarnKKR.boolean_a(a)) {
            a = HirudegarnKKR.b();
        }
        if (a == null) {
            return;
        }
        if (!hN) {
            HirudegarnKKR.aq(126);
            if (a == null) {
                return;
            }
        }
        if (fq != 0L || Fl == 3) {
            HirudegarnKKR.a(l2, true);
            return;
        }
        if (HirudegarnKKR.a.B <= 0L) {
            return;
        }
        fp = HirudegarnKKR.a.B;
        Fn = HirudegarnKKR.a.cp;
        Fo = HirudegarnKKR.a.cq;
        if (!HiruBridge.active(a) || l2 < fr + 3000L) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_long_c <= 0L || c_02.var_int_w == 5) {
            return;
        }
        if (Fl >= 2) {
            int[] nArray2 = new int[2];
            nArray2[0] = 1;
            nArray = nArray2;
            nArray2[1] = 2;
        } else {
            int[] nArray3 = new int[4];
            nArray3[0] = 1;
            nArray3[1] = 2;
            nArray3[2] = 3;
            nArray = nArray3;
            nArray3[3] = 7;
        }
        int[] nArray4 = nArray;
        int n2 = Fm = Fm == 7 ? 0 : nArray4[h_0.w(nArray4.length)];
        if (Fm == 3) {
            HirudegarnKKR.a.qp = HirudegarnKKR.a.cC = c_02.var_int_p;
            HirudegarnKKR.a.cD = HirudegarnKKR.a.cq;
            a.eD();
        } else if (Fm == 7) {
            a.b(null, null, (byte)7);
        } else {
            if (Fm == 1) {
                HirudegarnKKR.a.qp = HirudegarnKKR.a.cC = c_02.var_int_p;
                HirudegarnKKR.a.cD = HirudegarnKKR.a.cq;
                HirudegarnKKR.a.cy = 2;
            }
            long l3 = HiruBridge.damage(a, c_02);
            a.b(new c_0[]{c_02}, new long[]{l3}, (byte)Fm);
        }
        fr = l2;
    }

    static boolean c(bv_0 bv_02) {
        int n2 = ba.pU;
        if (n2 != 19 && n2 != 126) {
            return false;
        }
        if (bv_02 == null) {
            return true;
        }
        String string = n2 == 19 ? "\u00c1c qu\u1ef7 truy\u1ec1n thuy\u1ebft Hirudegarn\n\u0111\u00e3 tho\u00e1t kh\u1ecfi phong \u1ea5n ng\u00e0n n\u0103m\nH\u00e3y gi\u00fap t\u00f4i ch\u1ebf ng\u1ef1 n\u00f3" : "T\u00f4i s\u1ebd \u0111\u01b0a b\u1ea1n v\u1ec1";
        am.a(new String[]{"OK", "T\u1eeb ch\u1ed1i"}, bv_02);
        d_0.a_d_0_a(string, 100000, bv_02);
        return true;
    }

    static boolean b(int n2, bv_0 bv_02) {
        if (n2 != 0) {
            return true;
        }
        int n3 = ba.pU;
        if (n3 == 19) {
            HiruBridge.travel(126, 100 + h_0.w(201), 360);
            return true;
        }
        if (n3 == 126) {
            HiruBridge.travel(19, 900 + h_0.w(201), 360);
            return true;
        }
        return false;
    }

    private static void a(long l2, boolean bl2) {
        if (!hN) {
            return;
        }
        if (Fl <= 2 && fq != 0L && l2 - fq > 5000L) {
            if (bl2 && a != null) {
                HirudegarnKKR.a(a, Fp, Fq);
            }
            if (Fl == 0) {
                Fl = 1;
                Fm = 6;
                fp = C;
                fq = 0L;
                if (a != null) {
                    a.ap();
                    HirudegarnKKR.void_a(a);
                }
            } else if (Fl == 1) {
                Fl = 2;
                Fm = 5;
                fp = C;
                fq = 0L;
                if (a != null) {
                    HirudegarnKKR.a.fq = true;
                    HirudegarnKKR.void_a(a);
                }
            } else {
                Fl = 3;
                Fm = 9;
                fp = 0L;
                if (a != null) {
                    HirudegarnKKR.b(a);
                }
            }
            return;
        }
        if (Fl == 3 && fq != 0L && l2 - fq > 600000L) {
            Fl = 0;
            Fm = 0;
            fp = C;
            fq = 0L;
            fr = 0L;
            int n2 = 100 + h_0.w(801);
            Fo = 360;
            if (a != null) {
                if ((a = HiruBridge.respawn(a, n2, Fo, C)) != null) {
                    Fn = HirudegarnKKR.a.cp;
                    Fo = HirudegarnKKR.a.cq;
                }
            } else {
                Fn = n2;
            }
        }
    }

    private static void a(m m2, int n2, int n3) {
        int n4 = 0;
        int n5 = 1;
        boolean bl2 = false;
        int n6 = 0;
        while (n6 < 30) {
            int n7;
            int n8 = n7 = !bl2 ? -5 * n4 : 5 * n5;
            if (!bl2) {
                ++n4;
            } else {
                ++n5;
            }
            boolean bl3 = bl2 = !bl2;
            if (n4 > 10) {
                n4 = 0;
            }
            if (n5 > 10) {
                n5 = 1;
            }
            h_0.a(m2, 190, 32000, n2 + n7, n3);
            ++n6;
        }
        n6 = HiruBridge.groundY(n2, n3 - 24);
        if (w_0.rollDrop(10, 4)) {
            h_0.a(m2, 568, 1, n2, n6);
        }
        if (w_0.rollDropOne(40)) {
            int[] nArray = new int[]{555, 557, 559};
            HiruBridge.specialDrop(m2, nArray[h_0.w(nArray.length)], n2, n6);
        }
        HiruBridge.maybeDropEnergy(m2, n2, n3);
    }

    private static void void_a(bi_0 bi_02) {
        bi_02.B = C;
        bi_02.C = C;
        bi_02.aL = false;
        bi_02.cy = 2;
        bi_02.cp = Fn;
        bi_02.cq = Fo;
        bi_02.cC = Fn;
        bi_02.cD = Fo;
        bi_02.aq();
    }

    private static void b(bi_0 bi_02) {
        bi_02.B = 0L;
        bi_02.cD = -1000;
        bi_02.cC = -1000;
        bi_02.qp = -1000;
        bi_02.cq = -1000;
        bi_02.cp = -1000;
        bi_02.aq();
    }

    private static void hU() {
        if (a == null) {
            return;
        }
        HirudegarnKKR.a.C = C;
        if (Fl == 3) {
            HirudegarnKKR.b(a);
            return;
        }
        if (Fl >= 1) {
            a.ap();
        }
        if (Fl >= 2) {
            HirudegarnKKR.a.fq = true;
        }
        HirudegarnKKR.a.cp = Fn;
        HirudegarnKKR.a.cq = Fo;
        HirudegarnKKR.a.cC = Fn;
        HirudegarnKKR.a.cD = Fo;
        if (fq != 0L) {
            HirudegarnKKR.a.B = 0L;
            a.h();
        } else {
            HirudegarnKKR.a.B = fp > 0L ? fp : C;
            HirudegarnKKR.a.cy = 2;
        }
        a.aq();
    }

    private static bi_0 b() {
        int n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            Object e2 = am.var_a_O_X.elementAt(n2);
            if (e2 instanceof bi_0 && ((bi_0)e2).cG == 70) {
                return (bi_0)e2;
            }
            ++n2;
        }
        return null;
    }

    private static boolean boolean_a(bi_0 bi_02) {
        int n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            if (am.var_a_O_X.elementAt(n2) == bi_02) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    private static void hV() {
        H h = r_0.a().var_a_a_H_b;
        if (h == d) {
            return;
        }
        d = h;
        a = null;
        hN = false;
        Fl = 0;
        Fm = 0;
        C = 0L;
        fp = 0L;
        fq = 0L;
        fr = 0L;
        Fq = 0;
        Fp = 0;
        Fo = 0;
        Fn = 0;
        hO = false;
    }
}

