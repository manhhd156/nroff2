/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.BlackRoseCollectionDrop;
import patch.BossPersistence;
import patch.BrolyZDeathSafety499;
import patch.GohanBeastWorldBoss;
import patch.GokuUiBossBridge;
import patch.WorldBossWhetstoneDrop;

public final class WorldBossDeathBridge {
    private WorldBossDeathBridge() {
    }

    public static void onBossDead(c_0 c_02) {
        GokuUiBossBridge.onBossDead(c_02);
        GohanBeastWorldBoss.onAnyBossDead(c_02);
        BossPersistence.onBossDead(c_02);
        WorldBossWhetstoneDrop.tryDrop(c_02);
        BlackRoseCollectionDrop.tryDrop(c_02);
        BrolyZDeathSafety499.onNativeBossDead(c_02);
    }
}

