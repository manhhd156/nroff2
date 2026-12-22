/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.c_0;
import patch.KKRBDKB;
import patch.KKRBridge;

public final class BDKBGateFix {
    private static final int TREASURE_BOSS_ID = -10004;
    private static final int BOSS_MAP = 137;
    private static int lastMap = -1;
    private static boolean seenBoss;
    private static int lastBossX;
    private static int lastBossY;

    private BDKBGateFix() {
    }

    private static void reset(int n2) {
        lastMap = n2;
        seenBoss = false;
        lastBossX = 0;
        lastBossY = 0;
    }

    public static void tick() {
        boolean bl2;
        boolean bl3;
        block21: {
            int n2;
            try {
                n2 = ba.pU;
            }
            catch (Throwable throwable) {
                return;
            }
            if (n2 != lastMap) {
                BDKBGateFix.reset(n2);
            }
            if (n2 != 137 || !KKRBDKB.isActive()) {
                if (n2 != 137) {
                    seenBoss = false;
                }
                return;
            }
            if (!KKRBDKB.canSpawnTreasureBoss()) {
                return;
            }
            bl3 = false;
            bl2 = false;
            try {
                if (am.U == null) break block21;
                int n3 = am.U.size();
                for (int i = 0; i < n3; ++i) {
                    int n4;
                    Object e2 = am.U.elementAt(i);
                    if (!(e2 instanceof c_0)) continue;
                    c_0 c_02 = (c_0)e2;
                    try {
                        n4 = KKRBridge.charBossId(c_02);
                    }
                    catch (Throwable throwable) {
                        continue;
                    }
                    if (n4 != -10004) continue;
                    bl3 = true;
                    seenBoss = true;
                    try {
                        lastBossX = KKRBridge.charX(c_02);
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    try {
                        lastBossY = KKRBridge.charY(c_02);
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    try {
                        if (KKRBridge.charHp(c_02) <= 0L) {
                            bl2 = true;
                        }
                    }
                    catch (Throwable throwable) {}
                    break;
                }
            }
            catch (Throwable throwable) {
                return;
            }
        }
        if (bl2 || seenBoss && !bl3) {
            try {
                KKRBDKB.onBossKilled("xanh", lastBossX, lastBossY);
                seenBoss = false;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }
}

