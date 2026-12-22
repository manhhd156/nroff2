/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.aa;
import a.a.r_0;
import a.ba;
import patch.KarinLadder;
import patch.KarinStoryQuest;
import patch.LegendQuest;
import patch.ServerGameClock;

public final class TempleGateX {
    private static long lastWarp;

    private TempleGateX() {
    }

    public static void syncFoodProgress() {
        KarinStoryQuest.tick();
        KarinLadder.tick();
        LegendQuest.syncFoodProgress();
        TempleGateX.tickTempleGate();
    }

    private static void tickTempleGate() {
        try {
            if (ba.pU != 46) {
                return;
            }
            r_0 r_02 = r_0.a();
            if (r_02 == null || r_02.var_a_a_H_b == null) {
                return;
            }
            H h = r_02.var_a_a_H_b;
            int n2 = h.cp;
            int n3 = h.cq;
            if (n2 < 240 || n2 > 480 || n3 > 190) {
                return;
            }
            long l2 = ServerGameClock.nowMillis();
            if (l2 - lastWarp < 1200L) {
                return;
            }
            lastWarp = l2;
            aa.d(45, 348, 408);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

