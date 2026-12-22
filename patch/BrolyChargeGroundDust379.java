/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import patch.EgoFlight;

public final class BrolyChargeGroundDust379 {
    private BrolyChargeGroundDust379() {
    }

    private static boolean solid(int n2, int n3) {
        if (n2 < 0 || n3 < 0 || n2 >= ba.pM || n3 >= ba.pN) {
            return false;
        }
        try {
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int floorFromTiles(int n2, int n3) {
        int n4;
        int n5 = ba.pN > 0 ? ba.pN - 9 : n3 + 260;
        for (int i = n4 = Math.max(68, n3 - 18); i <= n5; i += 3) {
            if (!BrolyChargeGroundDust379.solid(n2, i) && (!BrolyChargeGroundDust379.solid(n2 - 5, i) || !BrolyChargeGroundDust379.solid(n2 + 5, i))) continue;
            return i - 3;
        }
        return -1;
    }

    public static int groundYPlus30(int n2, int n3) {
        int n4 = -1;
        try {
            n4 = EgoFlight.groundAt(n2, Math.max(68, n3 - 18));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n4 < 0) {
            n4 = BrolyChargeGroundDust379.floorFromTiles(n2, n3);
        }
        if (n4 < 0) {
            n4 = n3;
        }
        return n4 + 30;
    }

    public static int compensateOriginalOffsetForTest(int n2) {
        return n2 + 30 - 30;
    }
}

