/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.BGAccess;

public final class GokuMuiZoneFallback {
    private GokuMuiZoneFallback() {
    }

    public static int choose() {
        try {
            return 1 + Math.abs(BGAccess.random(7) % 7);
        }
        catch (Throwable throwable) {
            return 1;
        }
    }
}

