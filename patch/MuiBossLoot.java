/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.m;
import patch.BGAccess;
import patch.GokuMuiWorldBoss;
import patch.KKRBridge;

public final class MuiBossLoot {
    private MuiBossLoot() {
    }

    private static int roll(int n2) {
        if (n2 <= 1) {
            return 0;
        }
        int n3 = BGAccess.random(n2);
        if (n3 < 0) {
            n3 = -(n3 % n2);
        }
        return n3 % n2;
    }

    private static m at(c_0 c_02, int n2) {
        m m2 = new m();
        m2.cp = KKRBridge.charX(c_02) + n2;
        m2.cq = KKRBridge.charY(c_02);
        m2.cI = 1;
        return m2;
    }

    private static int statOption(int n2) {
        switch (n2) {
            case 0: {
                return 47;
            }
            case 1: {
                return 22;
            }
            case 2: {
                return 0;
            }
            case 3: {
                return 23;
            }
        }
        return 14;
    }

    private static int statBase(int n2, int n3) {
        switch (n2) {
            case 0: {
                return (new int[]{1920, 2040, 2160})[n3];
            }
            case 1: {
                return (new int[]{125, 120, 115})[n3];
            }
            case 2: {
                return (new int[]{12000, 10320, 10800})[n3];
            }
            case 3: {
                return (new int[]{115, 120, 110})[n3];
            }
        }
        return 18;
    }

    public static void onBossDead(c_0 c_02) {
        if (c_02 == null || !GokuMuiWorldBoss.isBossActor(c_02)) {
            return;
        }
        try {
            BGAccess.drop5(MuiBossLoot.at(c_02, -12), 2150, 1 + MuiBossLoot.roll(2), -1, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (MuiBossLoot.roll(100) >= 10) {
                return;
            }
            int n2 = 1048 + MuiBossLoot.roll(15);
            int n3 = (n2 - 1048) / 3;
            int n4 = (n2 - 1048) % 3;
            int n5 = MuiBossLoot.statOption(n3);
            int n6 = (MuiBossLoot.statBase(n3, n4) * (95 + MuiBossLoot.roll(21)) + 50) / 100;
            BGAccess.dropOptions(MuiBossLoot.at(c_02, 12), n2, 1, new int[]{n5}, new int[]{n6});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

