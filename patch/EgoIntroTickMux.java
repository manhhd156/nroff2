/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import patch.BrolyZWorldBoss215;
import patch.EgoAnimSave;
import patch.EgoCerealAuto;

public final class EgoIntroTickMux {
    private EgoIntroTickMux() {
    }

    public static boolean beforeTick() {
        EgoAnimSave.beforeTick();
        if (ba.pU == 215) {
            try {
                BrolyZWorldBoss215.tick();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return EgoCerealAuto.beforeTick();
    }
}

