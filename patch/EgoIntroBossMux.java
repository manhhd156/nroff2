/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.q_0;
import patch.BeastIntro;
import patch.BrolyWorldBoss214;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;
import patch.EgoAgachadoCombo;
import patch.EgoBlindnessCombat;
import patch.EgoIntro;
import patch.EgoIntroIdle;
import patch.GokuUiBossBridge;

public final class EgoIntroBossMux {
    private EgoIntroBossMux() {
    }

    private static boolean ego(c_0 c_02) {
        try {
            return c_02 != null && DH23Access.z(c_02) == -30402;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean isBossActor(c_0 c_02) {
        if (BrolyZWorldBoss215.isBossActor(c_02)) {
            return true;
        }
        if (EgoIntroBossMux.ego(c_02) || BrolyWorldBoss214.isBossActor(c_02)) {
            return true;
        }
        return GokuUiBossBridge.isBossActor(c_02) || BeastIntro.isPlayingActor(c_02);
    }

    public static boolean renderBoss(c_0 c_02, q_0 q_02) {
        if (BrolyZWorldBoss215.renderBoss(c_02, q_02)) {
            return true;
        }
        if (BrolyWorldBoss214.renderBoss(c_02, q_02)) {
            return true;
        }
        if (EgoIntroBossMux.ego(c_02)) {
            boolean bl2 = false;
            try {
                bl2 = EgoIntro.renderBoss(c_02, q_02);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (!bl2) {
                EgoIntroIdle.paint(c_02, q_02);
                EgoAgachadoCombo.draw(c_02, q_02);
                EgoBlindnessCombat.drawShot(c_02, q_02);
            }
            return true;
        }
        if (EgoIntro.renderBoss(c_02, q_02)) {
            return true;
        }
        return GokuUiBossBridge.renderBoss(c_02, q_02) | BeastIntro.renderBoss(c_02, q_02);
    }
}

