/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.bP;
import a.q_0;
import patch.BeastHitKillCharge;

public final class BeastHitKillHud {
    private BeastHitKillHud() {
    }

    public static void paint(q_0 q_02, int n2) {
        if (q_02 == null || bP.c == null) {
            return;
        }
        int n3 = BeastHitKillCharge.ultimateLevelForTest();
        if (n3 < 0) {
            n3 = 0;
        }
        if (n3 > 7) {
            n3 = 7;
        }
        bP.c.a(q_02, "Level " + n3, n2 - 4, 38, 1);
    }
}

