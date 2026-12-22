/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.w_0;
import a.ba;
import a.m;
import patch.DT;
import patch.KKRBDKB;
import patch.KKRBridge;
import patch.LuckLoot;

public final class BDKBLoot {
    private static final int GOLD_ITEM = 188;
    private static final int DB1 = 14;
    private static final int DB2 = 15;
    private static final int DB3 = 16;

    private BDKBLoot() {
    }

    private static boolean inBDKB() {
        int n2 = ba.pU;
        return KKRBDKB.isActive() && n2 >= 135 && n2 <= 138;
    }

    private static int level() {
        int n2 = KKRBDKB.getLevel();
        if (n2 < 1) {
            n2 = 1;
        }
        if (n2 > 110) {
            n2 = 110;
        }
        return n2;
    }

    private static int goldValue() {
        int n2 = 10000 + KKRBridge.random(20001);
        long l2 = (long)n2 * (long)BDKBLoot.level();
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }

    private static void dropAt(m m2, int n2, int n3, int n4, int n5) {
        int n6 = -1;
        try {
            n6 = KKRBridge.dropGroundAt(m2, n2, n3, n4, n5);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (n6 >= 0) {
                DT.autoAttract(n6);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void dropTenGold(m m2) {
        if (m2 == null) {
            return;
        }
        int n2 = m2.cp;
        int n3 = m2.cq;
        for (int i = 0; i < 10; ++i) {
            int n4 = i % 5;
            int n5 = i / 5;
            int n6 = n2 + (n4 - 2) * 14;
            int n7 = n3 - n5 * 10;
            BDKBLoot.dropAt(m2, 188, BDKBLoot.goldValue(), n6, n7);
        }
    }

    public static void onMobDefeated(m m2) {
        if (m2 == null || !BDKBLoot.inBDKB()) {
            return;
        }
        BDKBLoot.dropTenGold(m2);
    }

    private static int scaledChance(int n2) {
        int n3 = w_0.bdkbScaledChance(n2, BDKBLoot.level());
        return LuckLoot.scaleNumerator(10000, n3);
    }

    public static void onTreasureBossKilled(int n2, int n3) {
        if (!BDKBLoot.inBDKB() || ba.pU != 137) {
            return;
        }
        m m2 = new m();
        m2.cp = n2;
        m2.cq = n3;
        m2.cI = 1;
        BDKBLoot.dropTenGold(m2);
        int n4 = BDKBLoot.scaledChance(100);
        int n5 = BDKBLoot.scaledChance(300);
        int n6 = BDKBLoot.scaledChance(500);
        int n7 = KKRBridge.random(10000);
        int n8 = -1;
        if (n7 < n4) {
            n8 = 14;
        } else if (n7 < n4 + n5) {
            n8 = 15;
        } else if (n7 < n4 + n5 + n6) {
            n8 = 16;
        }
        if (n8 >= 0) {
            BDKBLoot.dropAt(m2, n8, 1, n2, n3 - 12);
        }
    }
}

