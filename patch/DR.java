/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.m;
import java.util.Random;
import patch.TM;

public final class DR {
    private static final Random RNG = new Random();

    private DR() {
    }

    public static int rewardMultiplierPercent() {
        int n2 = TM.getLevel();
        if (n2 < 1) {
            return 100;
        }
        n2 = 110 + (n2 - 1) * 90 / 109;
        return (n2 * 4 + 1) / 3;
    }

    public static void onMobDefeated(m m2) {
        TM.onMobDefeated(m2);
    }
}

