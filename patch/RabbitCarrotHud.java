/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ai_0;
import a.aq_0;
import a.bP;
import a.q_0;
import patch.EffectAccess;
import patch.RabbitWorldBoss;
import patch.ServerGameClock;

public final class RabbitCarrotHud {
    private static final int ICON_ID = 4083;
    private static final int BASE_X = 32;
    private static final int BASE_Y = 55;
    private static final int STEP_X = 24;
    private static final int STEP_Y = 34;
    private static final int RESERVED_CUSTOM_SLOTS = 3;

    private RabbitCarrotHud() {
    }

    public static void drawHud(q_0 q_02) {
        if (q_02 == null) {
            return;
        }
        long l2 = RabbitWorldBoss.carrotUntil() - ServerGameClock.nowMillis();
        if (l2 <= 0L) {
            return;
        }
        try {
            int n2;
            int n3 = (int)((l2 + 999L) / 1000L);
            int n4 = n3 / 60;
            int n5 = n3 % 60;
            String string = String.valueOf(n4) + ":" + (n5 < 10 ? "0" : "") + String.valueOf(n5);
            int n6 = ai_0.jZ;
            int n7 = n6 - 64;
            int n8 = n2 = n7 >= 0 ? n7 / 24 + 1 : 1;
            if (n2 < 1) {
                n2 = 1;
            }
            int n9 = EffectAccess.count() + 3;
            int n10 = n9 / n2;
            int n11 = n9 % n2;
            int n12 = 32 + n11 * 24;
            int n13 = 55 + n10 * 34;
            if (n12 > n6 - 16) {
                n12 = Math.max(16, n6 - 16);
            }
            aq_0.b(q_02, 4083, n12, n13, 0, 3);
            bP.c.a(q_02, string, n12, n13 + 15, 2, bP.f);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

