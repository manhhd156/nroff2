/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.m;
import patch.BGAccess;
import patch.BrolyZFragment504;
import patch.BrolyZWorldBoss215;
import patch.KKRBridge;

public final class BrolyZBossLoot515 {
    private static final int FRAGMENT_ID = 2152;
    private static final int DRAGON_BALL_3_STAR_ID = 16;

    private BrolyZBossLoot515() {
    }

    private static int rollOneOrTwo() {
        try {
            return 1 + (BGAccess.random(2) & 1);
        }
        catch (Throwable throwable) {
            return 1 + (int)(System.nanoTime() & 1L);
        }
    }

    private static m anchor(c_0 c_02, int n2) {
        m m2 = new m();
        m2.cp = KKRBridge.charX(c_02) + n2;
        m2.cq = KKRBridge.charY(c_02);
        m2.cI = 1;
        return m2;
    }

    public static void onBossDead(c_0 c_02) {
        int n2;
        if (c_02 == null || !BrolyZWorldBoss215.isBossActor(c_02)) {
            return;
        }
        try {
            BrolyZFragment504.ensureTemplate();
            n2 = BGAccess.drop5(BrolyZBossLoot515.anchor(c_02, -12), 2152, BrolyZBossLoot515.rollOneOrTwo(), -1, 0);
            if (n2 < 0) {
                System.err.println("[Broly Z] No ground drop slot for collection fragments (2152)");
            }
        }
        catch (Throwable throwable) {
            System.err.println("[Broly Z] Fragment drop failed: " + throwable);
        }
        try {
            n2 = BGAccess.drop5(BrolyZBossLoot515.anchor(c_02, 12), 16, BrolyZBossLoot515.rollOneOrTwo(), -1, 0);
            if (n2 < 0) {
                System.err.println("[Broly Z] No ground drop slot for 3-star Dragon Balls (16)");
            }
        }
        catch (Throwable throwable) {
            System.err.println("[Broly Z] Dragon Ball drop failed: " + throwable);
        }
    }
}

