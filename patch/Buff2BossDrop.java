/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.h_0;
import a.c_0;
import a.m;
import patch.DT;

public final class Buff2BossDrop {
    private Buff2BossDrop() {
    }

    private static boolean eligible(int n2) {
        return n2 == -30 || n2 == -31 || n2 == -100 || n2 == -101 || n2 == -1822 || n2 == -82282 || n2 == -30010 || n2 == -30011 || n2 == -30012 || n2 >= -34 && n2 <= -32 || n2 >= -37 && n2 <= -35 || n2 >= -108 && n2 <= -102 || n2 >= -238 && n2 <= -233 || n2 >= -30003 && n2 <= -30001 || n2 >= -30103 && n2 <= -30101 || n2 >= -30202 && n2 <= -30201;
    }

    public static void onBossDead(c_0 c_02) {
        if (c_02 != null && Buff2BossDrop.eligible(c_02.var_int_z)) {
            try {
                m m2 = new m();
                m2.cp = c_02.var_int_p;
                m2.cq = c_02.var_int_q;
                m2.cI = 1;
                int n2 = 1150 + h_0.w(4);
                int n3 = 1 + h_0.w(2);
                int n4 = h_0.tm$drop5(m2, n2, n3, -1, 0);
                if (n4 >= 0) {
                    DT.autoAttract(n4);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }
}

