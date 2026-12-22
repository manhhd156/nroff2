/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.m;
import patch.BGAccess;
import patch.BlackRoseBoss;
import patch.DH23Access;
import patch.DT;
import patch.FutureBlackChain;
import patch.LuckLoot;
import patch.ServerGameClock;

public final class FutureBlackChainV918 {
    private static c_0 zamasuInstance;
    private static boolean zamasuAwake;
    private static c_0 lastDead;
    private static long lastDeadAt;

    private FutureBlackChainV918() {
    }

    public static void ignoreSetX(c_0 c_02, int n2) {
    }

    public static void ignoreSetDir(c_0 c_02, int n2) {
    }

    public static synchronized boolean nativeEligible(boolean bl2, c_0 c_02) {
        int n2;
        int n3;
        if (!bl2 || c_02 == null) {
            return false;
        }
        try {
            n3 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return bl2;
        }
        try {
            n2 = FutureBlackChain.currentStage();
        }
        catch (Throwable throwable) {
            n2 = 0;
        }
        if (n3 == -30111) {
            return false;
        }
        if (n3 == -30112) {
            if (n2 != 1) {
                zamasuInstance = null;
                zamasuAwake = false;
                return false;
            }
            if (zamasuInstance != c_02) {
                zamasuInstance = c_02;
                zamasuAwake = false;
            }
            if (!zamasuAwake) {
                try {
                    long l2;
                    long l3;
                    c_0 c_03 = DH23Access.player();
                    if (c_03 != null && (l3 = (long)DH23Access.x(c_03) - (long)DH23Access.x(c_02)) * l3 + (l2 = (long)DH23Access.ypos(c_03) - (long)DH23Access.ypos(c_02)) * l2 <= 360000L) {
                        zamasuAwake = true;
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            return zamasuAwake;
        }
        if (n3 == -30113) {
            return n2 == 2;
        }
        return bl2;
    }

    public static long roseDamage() {
        try {
            long l2;
            c_0 c_02 = DH23Access.player();
            long l3 = l2 = c_02 == null ? 0L : DH23Access.maxHp(c_02);
            if (l2 <= 0L && c_02 != null) {
                l2 = DH23Access.hp(c_02);
            }
            if (l2 <= 0L) {
                return 1L;
            }
            int n2 = 8 + BGAccess.random(23);
            long l4 = l2 / 100L * (long)n2 + l2 % 100L * (long)n2 / 100L;
            return l4 < 1L ? 1L : l4;
        }
        catch (Throwable throwable) {
            return 1L;
        }
    }

    private static m anchor(c_0 c_02) {
        m m2 = new m();
        m2.cp = DH23Access.x(c_02);
        m2.cq = DH23Access.ypos(c_02);
        m2.cI = 1;
        return m2;
    }

    private static int randBetween(int n2, int n3) {
        return n2 + BGAccess.random(n3 - n2 + 1);
    }

    private static void attract(int n2) {
        if (n2 < 0) {
            return;
        }
        try {
            DT.autoAttract(n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void dropAngelGloveFragments(m m2) {
        FutureBlackChainV918.attract(BGAccess.drop5(m2, 1070, 2, -1, 0));
    }

    private static void dropBlackCostume(m m2) {
        int[] nArray = new int[]{50, 77, 103, 14, 5};
        int[] nArray2 = new int[]{FutureBlackChainV918.randBetween(40, 60), FutureBlackChainV918.randBetween(40, 60), FutureBlackChainV918.randBetween(40, 60), FutureBlackChainV918.randBetween(10, 20), FutureBlackChainV918.randBetween(20, 30)};
        FutureBlackChainV918.attract(BGAccess.dropOptions(m2, 1732, 1, nArray, nArray2));
    }

    private static void dropRoseCostume(m m2) {
        int[] nArray = new int[]{50, 77, 103, 14, 5, 106};
        int[] nArray2 = new int[]{FutureBlackChainV918.randBetween(50, 100), FutureBlackChainV918.randBetween(50, 100), FutureBlackChainV918.randBetween(50, 100), FutureBlackChainV918.randBetween(20, 40), FutureBlackChainV918.randBetween(20, 50), 0};
        FutureBlackChainV918.attract(BGAccess.dropOptions(m2, 1731, 1, nArray, nArray2));
    }

    public static synchronized void onBossDead(c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return;
        }
        try {
            n2 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return;
        }
        if (n2 != -30112 && n2 != -30113 && n2 != -30111) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        if (c_02 == lastDead && l2 - lastDeadAt < 5000L) {
            return;
        }
        lastDead = c_02;
        lastDeadAt = l2;
        try {
            c_0 c_03;
            m m2 = FutureBlackChainV918.anchor(c_02);
            FutureBlackChainV918.dropAngelGloveFragments(m2);
            if (n2 == -30113) {
                if (LuckLoot.roll(100, 20)) {
                    FutureBlackChainV918.dropBlackCostume(m2);
                }
            } else if (n2 == -30111 && (c_03 = DH23Access.player()) != null && BlackRoseBoss.costumeEquippedId(c_03) == 1732) {
                FutureBlackChainV918.dropRoseCostume(m2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

