/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.G;
import a.ai_0;
import a.u_0;
import patch.RainAudio;

public final class RainForce {
    private RainForce() {
    }

    public static void spawn(int n2) {
        try {
            if (ai_0.cg) {
                RainAudio.sync(false);
                return;
            }
            if (u_0.b(0, 2) != 0) {
                RainAudio.sync(false);
                return;
            }
            if (!G.u()) {
                G.m(0);
            }
            RainAudio.sync(true);
        }
        catch (Throwable throwable) {
            try {
                RainAudio.sync(false);
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }
}

