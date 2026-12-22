/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.S;
import a.a.Z;
import a.a.aa;
import a.a.d_0;
import a.a.e_0;
import a.a.h_0;
import a.a.r_0;
import a.am;
import a.ba;
import a.m;
import patch.DT;

/*
 * Renamed from a.a.b
 */
public final class b_0 {
    private static final int uz = 22;
    public static final int uA = -10003;
    public static final int uB = -10004;
    public static final int uC = -10005;
    public static final int uD = -10006;
    public static final int uE = -10007;
    public static final int uF = -10008;
    public static final int uG = -10009;
    public static final int uH = -100010;
    public static final int uI = -100011;
    public static final int uJ = -100012;
    public static final int uK = -100013;
    public static final int uL = -100014;
    public static final int uM = -100015;
    public static final int uN = -100016;
    private static boolean gi;
    private static long aR;
    private static int uO;
    private static boolean gj;
    private static int uP;

    static {
        aR = 300000L;
    }

    private b_0() {
    }

    public static void fi() {
        gi = false;
        aR = 300000L;
        uO = 0;
        gj = false;
        uP = 0;
    }

    public static void fj() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        gi = true;
        uO = 0;
        gj = false;
        uP = 0;
        b_0.a(h);
        aa.d(53, 35, 432);
        System.out.println(">>>> OFFLINE DOANH TRAI: solo opened point=" + aR);
    }

    public static void ai(int n2) {
        if (!b_0.m(n2)) {
            if (gi) {
                b_0.fi();
            }
            DT.afterCampMapLoad(n2);
            return;
        }
        if (!gi) {
            gi = true;
            uO = 0;
            gj = false;
            uP = 0;
        }
        b_0.a(r_0.a().var_a_a_H_b);
        long l2 = aR / 10L;
        if (l2 < 1L) {
            l2 = 1L;
        }
        int n3 = 0;
        while (n3 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n3);
            if (m2 != null && !m2.aJ) {
                m2.var_long_C = l2;
                m2.var_long_B = l2;
                m2.aq();
            }
            ++n3;
        }
        System.out.println(">>>> OFFLINE DOANH TRAI: map=" + n2 + " mobHp=" + l2 + " mobDamage=" + b_0.b() + " bossHp=" + aR + " bossDamage=" + b_0.A());
        DT.afterCampMapLoad(n2);
    }

    private static void a(H h) {
        long l2 = 0L;
        if (h != null) {
            l2 = (long)h.xH + (long)h.vR * 500L;
        }
        if (l2 < 300000L) {
            l2 = 300000L;
        }
        aR = l2;
    }

    public static boolean m(int n2) {
        return n2 >= 53 && n2 <= 62;
    }

    public static boolean f(int n2, int n3) {
        if (DT.allowCampTravel(n3)) {
            return true;
        }
        if (n2 >= 135 && n2 <= 137 && n3 == n2 + 1 && !b_0.aa()) {
            e_0.B("H\u00e3y ti\u00eau di\u1ec7t h\u1ebft qu\u00e1i v\u00e0 boss trong khu v\u1ef1c tr\u01b0\u1edbc khi sang khu ti\u1ebfp theo.");
            return false;
        }
        if (!b_0.m(n3)) {
            return true;
        }
        if (!gi) {
            e_0.B("H\u00e3y n\u00f3i chuy\u1ec7n v\u1edbi L\u00ednh canh \u1edf R\u1eebng Bamboo \u0111\u1ec3 v\u00e0o doanh tr\u1ea1i");
            return false;
        }
        if (!b_0.m(n2)) {
            if (n3 == 53) {
                return true;
            }
            e_0.B("Ph\u1ea3i b\u1eaft \u0111\u1ea7u t\u1eeb T\u01b0\u1eddng th\u00e0nh 1");
            return false;
        }
        if (b_0.aa()) {
            return true;
        }
        e_0.B("H\u00e3y ti\u00eau di\u1ec7t h\u1ebft qu\u00e1i v\u00e0 boss trong khu v\u1ef1c");
        return false;
    }

    public static boolean aa() {
        int n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n2);
            if (m2 != null && !m2.aJ && m2.var_long_B > 0L && !h_0.boolean_f(m2)) {
                return false;
            }
            ++n2;
        }
        return !d_0.af();
    }

    public static long a(m m2) {
        if (!b_0.m(ba.pU)) {
            return 3000L;
        }
        return b_0.boolean_b(m2) ? 10000L : 0L;
    }

    public static boolean boolean_b(m m2) {
        if (!b_0.m(ba.pU)) {
            return true;
        }
        return ba.pU == 59 && m2 != null && m2.cG == 22 && d_0.q(-10003);
    }

    public static long long_b(m m2) {
        if (m2 == null || !gi || !b_0.m(ba.pU)) {
            return -1L;
        }
        long l2 = b_0.b();
        long l3 = l2 / 100L;
        if (l3 <= 0L) {
            return l2;
        }
        int n2 = l3 > 0x3FFFFFFFL ? Integer.MAX_VALUE : (int)(l3 * 2L + 1L);
        return l2 - l3 + (long)h_0.w(n2);
    }

    private static long b() {
        long l2 = aR / 200L;
        return l2 < 1L ? 1L : l2;
    }

    public static long c() {
        return aR < 1L ? 1L : aR;
    }

    public static int A() {
        long l2 = aR / 40L;
        if (l2 < 1L) {
            return 1;
        }
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public static boolean n(int n2) {
        return n2 == -10007 || n2 == -10008 || n2 == -10009 || n2 == -100010 || n2 == -100011 || n2 == -100012;
    }

    public static boolean g(int n2, int n3) {
        return DT.canSpawnCampBoss(n2, n3);
    }

    public static void aj(int n2) {
        int n3 = b_0.p(n2);
        if (n3 >= 0) {
            uO |= 1 << n3;
        }
    }

    public static boolean a(int n2, long l2, long l3) {
        return n2 == -10006 && !gj && l2 <= l3 / 2L;
    }

    public static void fk() {
        if (gj) {
            DT.setCloneCount(uP);
            return;
        }
        gj = true;
        if (h_0.w(5) < 4) {
            uP = 4;
            if (h_0.w(2) == 0) {
                uP = 6;
            }
        }
        System.out.println(">>>> OFFLINE DOANH TRAI: Ninja \u00e1o t\u00edm g\u1ecdi ph\u00e2n th\u00e2n x" + uP);
        DT.setCloneCount(uP);
    }

    public static boolean a(int n2, byte by2) {
        if (by2 == 3) {
            return false;
        }
        if (n2 == -10003 && b_0.ab()) {
            return false;
        }
        int n3 = 0;
        if (n2 == -10003 || n2 == -10004 || n2 == -10005) {
            n3 = 20;
        } else if (n2 == -10006) {
            n3 = 30;
        } else if (n2 == -10007 || n2 == -10008 || n2 == -10009 || n2 == -100010 || n2 == -100011 || n2 == -100012) {
            n3 = 20;
        }
        return n3 > 0 && h_0.w(100) < n3;
    }

    public static long a(int n2, long l2, byte by2, int n3) {
        if (n2 == -10003 && b_0.ab()) {
            return 0L;
        }
        if (n2 == -9999) {
            boolean bl2;
            boolean bl3 = bl2 = n3 == 0 || n3 == 2 || n3 == 4 || n3 == 9 || n3 == 17;
            if ((by2 == 3 || bl2) && (l2 /= 100L) < 1L) {
                l2 = 1L;
            }
        }
        return l2;
    }

    private static boolean ab() {
        int n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n2);
            if (m2 != null && m2.cG == 22 && m2.var_long_B > 0L && !h_0.boolean_f(m2)) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    public static void fl() {
        if (ba.pU != 57 || !gi) {
            return;
        }
        if (b_0.aa()) {
            Z.c(26, "Ng\u01b0\u01a1i \u0111\u00e3 d\u1ecdn s\u1ea1ch Doanh tr\u1ea1i \u0110\u1ed9c Nh\u00e3n.");
        } else {
            Z.c(26, "H\u00e3y ti\u00eau di\u1ec7t to\u00e0n b\u1ed9 qu\u00e1i v\u00e0 R\u00f4b\u1ed1t V\u1ec7 S\u0129 trong t\u1ea7ng n\u00e0y.");
        }
    }

    public static boolean ac() {
        return gi && ba.pU == 57 && b_0.aa();
    }

    public static boolean ad() {
        DT.finishHuntByChoice();
        if (!b_0.ac()) {
            b_0.fl();
            return true;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return true;
        }
        int n2 = 21 + h.aX;
        b_0.fi();
        S.i(n2, 200, 5);
        System.out.println(">>>> OFFLINE DOANH TRAI: return home map=" + n2);
        return true;
    }

    private static int p(int n2) {
        switch (n2) {
            case -10003: {
                return 0;
            }
            case -10004: {
                return 1;
            }
            case -10005: {
                return 2;
            }
            case -10006: {
                return 3;
            }
            case -10007: {
                return 4;
            }
            case -10008: {
                return 5;
            }
            case -10009: {
                return 6;
            }
            case -100010: {
                return 7;
            }
            case -100011: {
                return 8;
            }
            case -100012: {
                return 9;
            }
            case -100013: {
                return 10;
            }
            case -100014: {
                return 11;
            }
            case -100015: {
                return 12;
            }
            case -100016: {
                return 13;
            }
        }
        return -1;
    }

    private static int q(int n2) {
        if (n2 == -10003) {
            return 59;
        }
        if (n2 == -10004) {
            return 62;
        }
        if (n2 == -10005) {
            return 55;
        }
        if (n2 == -10006 || n2 == -10007 || n2 == -10008 || n2 == -10009 || n2 == -100010 || n2 == -100011 || n2 == -100012) {
            return 54;
        }
        if (n2 == -100013 || n2 == -100014 || n2 == -100015 || n2 == -100016) {
            return 57;
        }
        return -1;
    }
}

