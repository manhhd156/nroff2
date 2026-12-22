/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.BrolyGiganticFury363;

public final class BrolyFuryFinish364 {
    private static final int FURY_FINAL_PHASE = 2;
    private static final int THROW_FRAME = 20;
    private static final int FURY_THROW_PX = 150;

    private BrolyFuryFinish364() {
    }

    public static int adjustReleaseTarget(int n2, int n3, int n4) {
        if (BrolyGiganticFury363.phaseForTest() != 2 || BrolyGiganticFury363.frameForTest() != 20) {
            return n2;
        }
        return n3 + (n4 < 0 ? -150 : 150);
    }

    public static int throwDistanceForTest() {
        return 150;
    }
}

