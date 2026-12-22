/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.KKRBridge;
import patch.PrivateZone;

public final class PrivateZoneEntryGuard {
    private PrivateZoneEntryGuard() {
    }

    public static void onMapLoaded(int n2) {
        if (n2 != 164) {
            return;
        }
        try {
            if (PrivateZone.active()) {
                return;
            }
            KKRBridge.capsuleTravel(5, 120, 5);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

