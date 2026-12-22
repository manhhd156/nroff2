/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.q_0;
import patch.DT;
import patch.MasterCostumeBonus;
import patch.OsinKilisBuff;
import patch.RabbitCarrotHud;
import patch.SkillBuffHud;

public final class HD {
    private HD() {
    }

    public static void drawHud(q_0 q_02) {
        DT.drawHud(q_02);
        OsinKilisBuff.drawHud(q_02);
        RabbitCarrotHud.drawHud(q_02);
        SkillBuffHud.drawHud(q_02);
        MasterCostumeBonus.drawHud(q_02);
    }
}

