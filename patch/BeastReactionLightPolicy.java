/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.util.Random;
import patch.BeastFlight;
import patch.BeastLight;

public final class BeastReactionLightPolicy {
    private static final Random RNG = new Random();

    private BeastReactionLightPolicy() {
    }

    private static boolean lightCombo() {
        try {
            if (BeastLight.activeMoveForTest() >= 0) {
                return true;
            }
            return BeastFlight.modeForTest() == 8;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized boolean shouldBegin() {
        return BeastReactionLightPolicy.lightCombo() || RNG.nextInt(10) == 0;
    }

    public static synchronized int poseForContext(int n2) {
        if (BeastReactionLightPolicy.lightCombo()) {
            return n2;
        }
        try {
            int n3 = BeastFlight.modeForTest();
            return n3 != 0 && n3 != 6 ? 7 : 6;
        }
        catch (Throwable throwable) {
            return 6;
        }
    }
}

