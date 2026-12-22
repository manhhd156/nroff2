/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.af;
import a.am;
import patch.ServerGameClock;

public final class OfflineTrainingNativeClock {
    private OfflineTrainingNativeClock() {
    }

    public static long nowMillis() {
        try {
            return af.a() - am.var_long_Z;
        }
        catch (Throwable throwable) {
            return ServerGameClock.nowMillis();
        }
    }
}

