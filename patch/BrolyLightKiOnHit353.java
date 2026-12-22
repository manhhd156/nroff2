/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.BrolyKiEnergy214;

public final class BrolyLightKiOnHit353 {
    private static final int GAIN_PER_HIT = 25;

    private BrolyLightKiOnHit353() {
    }

    public static void onGroundHit(int n2) {
        if (n2 < 0 || n2 > 5 || n2 == 2) {
            return;
        }
        BrolyKiEnergy214.gain(25);
    }

    public static void onAerialHit() {
        BrolyKiEnergy214.gain(25);
    }
}

