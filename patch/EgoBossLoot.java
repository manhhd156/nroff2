/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.m;
import patch.BGAccess;
import patch.DH23Access;
import patch.KKRBridge;

public final class EgoBossLoot {
    private static final int BOSS_ID = -30402;
    private static final int COSTUME_ID = 2146;
    private static final int FRAGMENT_ID = 2147;
    private static c_0 lastRewarded;

    private EgoBossLoot() {
    }

    private static int random(int n2) {
        try {
            if (n2 <= 1) {
                return 0;
            }
            int n3 = BGAccess.random(n2);
            return n3 < 0 ? -(n3 % n2) : n3 % n2;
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

    public static synchronized void onBossDead(c_0 c_02) {
        if (c_02 == null || c_02 == lastRewarded) {
            return;
        }
        try {
            if (DH23Access.z(c_02) != -30402) {
                return;
            }
        }
        catch (Throwable throwable) {
            return;
        }
        lastRewarded = c_02;
        try {
            BGAccess.drop5(EgoBossLoot.anchor(c_02, -8), 2147, 1 + EgoBossLoot.random(2), -1, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (EgoBossLoot.random(100) >= 70) {
            return;
        }
        try {
            int[] nArray;
            int[] nArray2;
            boolean bl2;
            boolean bl3 = bl2 = EgoBossLoot.random(100) < 10;
            if (bl2) {
                int[] nArray3 = new int[5];
                nArray3[0] = 50;
                nArray3[1] = 77;
                nArray3[2] = 103;
                nArray3[3] = 47;
                nArray2 = nArray3;
                nArray3[4] = 277;
            } else {
                int[] nArray4 = new int[6];
                nArray4[0] = 50;
                nArray4[1] = 77;
                nArray4[2] = 103;
                nArray4[3] = 47;
                nArray4[4] = 277;
                nArray2 = nArray4;
                nArray4[5] = 93;
            }
            int[] nArray5 = nArray2;
            if (bl2) {
                int[] nArray6 = new int[5];
                nArray6[0] = 10 + EgoBossLoot.random(21);
                nArray6[1] = 10 + EgoBossLoot.random(21);
                nArray6[2] = 10 + EgoBossLoot.random(21);
                nArray6[3] = 50 + EgoBossLoot.random(251);
                nArray = nArray6;
                nArray6[4] = 1;
            } else {
                int[] nArray7 = new int[6];
                nArray7[0] = 10 + EgoBossLoot.random(21);
                nArray7[1] = 10 + EgoBossLoot.random(21);
                nArray7[2] = 10 + EgoBossLoot.random(21);
                nArray7[3] = 50 + EgoBossLoot.random(251);
                nArray7[4] = 1;
                nArray = nArray7;
                nArray7[5] = 1 + EgoBossLoot.random(5);
            }
            int[] nArray8 = nArray;
            BGAccess.dropOptions(EgoBossLoot.anchor(c_02, 8), 2146, 1, nArray5, nArray8);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

