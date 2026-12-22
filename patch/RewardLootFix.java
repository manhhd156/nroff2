/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.V;
import a.ba;
import a.m;
import patch.GTLFix;
import patch.GemDailyLimit;
import patch.OfflineFlag;
import patch.TM;
import patch.TnsmBuffChain;
import patch.WukongMountain;

public final class RewardLootFix {
    private RewardLootFix() {
    }

    private static boolean doubleMap() {
        if (ba.pU >= 122 && ba.pU <= 124 && WukongMountain.active()) {
            return true;
        }
        int n2 = ba.pU;
        return n2 >= 53 && n2 <= 62 || n2 >= 135 && n2 <= 138;
    }

    private static long twice(long l2) {
        if (l2 <= 0L) {
            return l2;
        }
        if (l2 > 0x3FFFFFFFFFFFFFFFL) {
            return Long.MAX_VALUE;
        }
        return l2 * 2L;
    }

    public static long scaleRewardMobHp(long l2) {
        return TM.scaleRewardMobHp(l2);
    }

    public static int scaleRewardBase(int n2) {
        return TM.scaleRewardBase(n2);
    }

    public static long applyDiscipleReward(H h, long l2) {
        return GTLFix.applyDiscipleReward(h, l2);
    }

    public static long awardPlayerCombat(H h, long l2, long l3) {
        l2 = OfflineFlag.applyExpBonus(TnsmBuffChain.apply(l2));
        l3 = OfflineFlag.applyExpBonus(TnsmBuffChain.apply(l3));
        if (RewardLootFix.doubleMap()) {
            l2 = RewardLootFix.twice(l2);
            l3 = RewardLootFix.twice(l3);
        }
        return V.a(h, l2, l3);
    }

    public static long awardDiscipleCombat(H h, long l2, long l3) {
        l2 = OfflineFlag.applyExpBonus(TnsmBuffChain.applyDisciple(l2));
        l3 = OfflineFlag.applyExpBonus(TnsmBuffChain.applyDisciple(l3));
        if (RewardLootFix.doubleMap()) {
            l2 = RewardLootFix.twice(l2);
            l3 = RewardLootFix.twice(l3);
        }
        return V.b(h, l2, l3);
    }

    public static int addGemDrop(m m2, int[] nArray, int n2) {
        if (m2 == null || nArray == null || n2 < 0 || n2 >= nArray.length) {
            return n2;
        }
        if (!GemDailyLimit.rollDrop(100, 50)) {
            return n2;
        }
        int n3 = GemDailyLimit.qty();
        nArray[n2] = GemDailyLimit.createMobGemDrop(m2, 77, n3);
        return n2 + 1;
    }
}

