/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.RoamingMiniBoss;

public final class RoamingMiniRender {
    private RoamingMiniRender() {
    }

    public static boolean visible(c_0 c_02, boolean bl2) {
        if (bl2) {
            return true;
        }
        if (c_02 == null) {
            return false;
        }
        try {
            return RoamingMiniBoss.isMiniActor(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}

