/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.m;
import patch.BGAccess;
import patch.BrolyDbsFragmentItem399;
import patch.BrolyWorldBoss214;
import patch.GemDailyLimit;
import patch.KKRBridge;

public final class BrolyBossLoot400 {
    private static c_0 lastRewarded;
    private static long lastRewardedAt;

    private BrolyBossLoot400() {
    }

    private static int roll(int n2) {
        if (n2 <= 1) {
            return 0;
        }
        try {
            return (BGAccess.random(n2) & Integer.MAX_VALUE) % n2;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static m anchor(c_0 c_02) {
        m m2 = new m();
        m2.cp = KKRBridge.charX(c_02) - 10;
        m2.cq = KKRBridge.charY(c_02);
        m2.cI = 1;
        return m2;
    }

    public static synchronized void onBossDead(c_0 c_02) {
        if (c_02 == null || !BrolyWorldBoss214.isBossActor(c_02)) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (c_02 == lastRewarded && l2 >= lastRewardedAt && l2 - lastRewardedAt < 5000L) {
            return;
        }
        lastRewarded = c_02;
        lastRewardedAt = l2;
        m m2 = BrolyBossLoot400.anchor(c_02);
        try {
            BrolyDbsFragmentItem399.ensureTemplate();
            BGAccess.drop5(m2, 2151, 1 + BrolyBossLoot400.roll(2), -1, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            GemDailyLimit.createMobGemDrop(m2, 77, 100 + BrolyBossLoot400.roll(101));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

