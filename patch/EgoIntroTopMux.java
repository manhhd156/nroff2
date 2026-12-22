/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.q_0;
import patch.BeastIntro;
import patch.BeastStatusHud;
import patch.BeastUltimateHitKill;
import patch.BeastUltimateSpecialBeamCannon;
import patch.BrolyIntro214;
import patch.BrolyStatusHud214;
import patch.BrolyZIntro215;
import patch.BrolyZStatusHud215;
import patch.EgoBlindnessCinema;
import patch.EgoBossHpHud;
import patch.EgoEnergyFlashCombat;
import patch.EgoIntro;
import patch.GokuUiZIntro;

public final class EgoIntroTopMux {
    public static void paintTop(q_0 q_02) {
        GokuUiZIntro.paintTop(q_02);
        EgoIntro.paintTop(q_02);
        EgoBlindnessCinema.paintTop(q_02);
        EgoEnergyFlashCombat.paintTop(q_02);
        BeastIntro.paintTop(q_02);
        BeastStatusHud.paintTop(q_02);
        BeastUltimateHitKill.paintCinematic(q_02);
        BeastUltimateSpecialBeamCannon.paintCinematic(q_02);
        EgoBossHpHud.paintTop(q_02);
        BrolyStatusHud214.paintTop(q_02);
        BrolyIntro214.paintTop(q_02);
        BrolyZStatusHud215.paintTop(q_02);
        BrolyZIntro215.paintTop(q_02);
    }
}

