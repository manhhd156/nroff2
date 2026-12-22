/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.CDRD;
import patch.KKRBDKB;

public final class CDRDBDKBBridge {
    private CDRDBDKBBridge() {
    }

    private static boolean cdrdMap(int n2) {
        return n2 >= 141 && n2 <= 144;
    }

    public static void onMapLoaded(int n2) {
        KKRBDKB.onMapLoaded(n2);
        if (!CDRDBDKBBridge.cdrdMap(n2)) {
            return;
        }
        try {
            CDRD.onMapLoaded(n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean canTravelToPersist(int n2) {
        if (!KKRBDKB.canTravelToPersist(n2)) {
            return false;
        }
        if (!CDRDBDKBBridge.cdrdMap(n2)) {
            return true;
        }
        try {
            return CDRD.canTravelToPersist(n2);
        }
        catch (Throwable throwable) {
            return true;
        }
    }
}

