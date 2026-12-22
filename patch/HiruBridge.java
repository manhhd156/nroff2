/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.h_0;
import a.a.r_0;
import a.a.x_0;
import a.am;
import a.bi_0;
import a.c_0;
import a.m;
import patch.DT;
import patch.HirudegarnKKR;
import patch.ServerGameClock;

public final class HiruBridge {
    private HiruBridge() {
    }

    public static boolean active(m m2) {
        return m2 != null;
    }

    public static long damage(m m2, c_0 c_02) {
        return 500000L;
    }

    public static int groundY(int n2, int n3) {
        return n3;
    }

    public static boolean travel(int n2, int n3, int n4) {
        return false;
    }

    public static int specialDrop(m m2, int n2, int n3, int n4) {
        return -1;
    }

    public static bi_0 respawn(bi_0 bi_02, int n2, int n3, long l2) {
        if (bi_02 == null || am.var_a_O_X == null) {
            return null;
        }
        int n4 = am.var_a_O_X.indexOf(bi_02);
        if (n4 < 0) {
            return null;
        }
        bi_0 bi_03 = new bi_0(bi_02.cF, (short)n2, (short)n3, 70, l2, l2, 0);
        bi_03.cI = bi_02.cI;
        bi_03.aq();
        am.var_a_O_X.setElementAt(bi_03, n4);
        return bi_03;
    }

    public static boolean skipNormalAI(m m2) {
        return m2 != null && (m2.aJ || HirudegarnKKR.t(m2));
    }

    public static void tickAndDT() {
        DT.tick();
        HirudegarnKKR.a(ServerGameClock.nowMillis());
    }

    public static long capDamage(m m2, long l2) {
        return HirudegarnKKR.t(m2) ? HirudegarnKKR.a(m2, l2) : l2;
    }

    public static void death1(m m2) {
        if (HirudegarnKKR.t(m2)) {
            HirudegarnKKR.o(m2);
            return;
        }
        h_0.d(m2);
    }

    public static void death2(m m2) {
        if (!HirudegarnKKR.t(m2)) {
            x_0.i(m2);
        }
    }

    public static void maybeDropEnergy(m m2, int n2, int n3) {
        int n4;
        H h = r_0.a().var_a_a_H_b;
        if (h != null && h.gN && h.aZ == 1 && h_0.w(100) < 20 && (n4 = h_0.a(m2, 1795, 1, n2, HiruBridge.groundY(n2, n3 - 24))) >= 0) {
            h_0.skhAdd(n4, 250, 0);
        }
    }
}

