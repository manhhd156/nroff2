/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.G;
import a.a.ah;
import a.aZ;
import a.ai_0;
import a.u_0;
import a.x_0;
import patch.RainAudio;

public final class SoundHooks {
    private SoundHooks() {
    }

    public static void toggle() {
        ai_0.cz = !ai_0.cz;
        try {
            x_0.b("isPlaySound", ai_0.cz ? 1 : 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!ai_0.cz) {
            try {
                ah.iN();
                RainAudio.stop();
            }
            catch (Throwable throwable) {}
        } else {
            try {
                RainAudio.sync(G.u());
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        try {
            aZ.ex();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void melee(boolean bl2, boolean bl3) {
        if (!ai_0.cz) {
            return;
        }
        int n2 = u_0.g(3);
        if (bl2) {
            ah.s(n2 != 0 ? 10 : 3, 10);
            return;
        }
        ah.s(n2 != 0 ? 9 : 2, bl3 ? 10 : 5);
    }

    public static void airshipStart() {
        if (!ai_0.cz) {
            return;
        }
        if (!ah.bc()) {
            ah.A(0, 21);
        }
    }

    public static void airshipPause() {
        ah.fa();
    }

    public static void airshipResume() {
        if (!ai_0.cz) {
            return;
        }
        ah.fb();
    }
}

