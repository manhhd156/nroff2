/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.S;
import a.a.h_0;
import a.am;
import a.ba;
import a.bi_0;
import a.c_0;
import a.m;
import patch.HirudegarnKKR;
import patch.ServerGameClock;

public final class HiruMobFactory {
    public static m make(int n2, int n3, int n4, long l2, int n5, int n6) {
        m m2 = n3 == 70 ? new bi_0(n2, (short)n5, (short)n6, 70, l2, l2, 0) : new m(n2, false, false, false, false, false, n3, 0, l2, (byte)n4, l2, (short)n5, (short)n6, 5, 0);
        m2.cI = n4;
        m2.var_int_g = m2.cp;
        m2.h = m2.cq;
        m2.aq();
        am.var_a_O_X.b(m2);
        h_0.c(m2);
        if (n3 == 70) {
            HirudegarnKKR.aq(ba.pU);
        }
        return m2;
    }

    public static bi_0 respawn(bi_0 bi_02, int n2, int n3, long l2) {
        if (bi_02 == null) {
            return null;
        }
        int n4 = am.var_a_O_X.indexOf(bi_02);
        if (n4 < 0) {
            return null;
        }
        bi_0 bi_03 = new bi_0(bi_02.cF, (short)n2, (short)n3, 70, l2, l2, 0);
        bi_03.cI = bi_02.cI;
        bi_03.g = bi_03.cp;
        bi_03.h = bi_03.cq;
        bi_03.aq();
        am.var_a_O_X.setElementAt(bi_03, n4);
        h_0.c(bi_03);
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null && c_02.var_a_m_a == bi_02) {
            c_02.var_a_m_a = null;
        }
        return bi_03;
    }

    public static void tick() {
        S.d();
        HirudegarnKKR.a(ServerGameClock.nowMillis());
    }
}

