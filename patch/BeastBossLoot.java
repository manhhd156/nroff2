/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.m;
import patch.BGAccess;
import patch.GohanBeastWorldBoss;
import patch.KKRBridge;

public final class BeastBossLoot {
    private static final int FRAGMENT_ITEM_ID = 2101;
    private static final int COSTUME_ITEM_ID = 2144;
    private static final int[] COSTUME_OPT_IDS = new int[]{50, 77, 103, 101, 5};

    private BeastBossLoot() {
    }

    private static int random(int n2) {
        try {
            return BGAccess.random(n2);
        }
        catch (Throwable throwable) {
            return 0;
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
        if (c_02 == null || !GohanBeastWorldBoss.isBossActor(c_02)) {
            return;
        }
        try {
            BGAccess.drop5(BeastBossLoot.anchor(c_02, -7), 2101, 1 + BeastBossLoot.random(2), -1, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (BeastBossLoot.random(100) >= 30) {
            return;
        }
        try {
            boolean bl2 = BeastBossLoot.random(100) < 10;
            int n2 = bl2 ? COSTUME_OPT_IDS.length : COSTUME_OPT_IDS.length + 1;
            int[] nArray = new int[n2];
            int[] nArray2 = new int[n2];
            for (int i = 0; i < COSTUME_OPT_IDS.length; ++i) {
                nArray[i] = COSTUME_OPT_IDS[i];
                nArray2[i] = 20 + BeastBossLoot.random(11);
            }
            if (!bl2) {
                nArray[n2 - 1] = 93;
                nArray2[n2 - 1] = 1 + BeastBossLoot.random(5);
            }
            BGAccess.dropOptions(BeastBossLoot.anchor(c_02, 7), 2144, 1, nArray, nArray2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

