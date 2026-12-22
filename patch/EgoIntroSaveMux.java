/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.BillVegetaEgoSave;
import patch.BrolyZWorldBoss215;
import patch.EgoAnimSave;
import patch.EgoChaseMotion;
import patch.EgoIntro;

public final class EgoIntroSaveMux {
    private EgoIntroSaveMux() {
    }

    public static void afterTick() {
        BillVegetaEgoSave.afterTick();
        EgoChaseMotion.afterTick();
        EgoAnimSave.afterTick();
    }

    public static void onDead(c_0 c_02) {
        BillVegetaEgoSave.onDead(c_02);
        EgoIntro.onDead(c_02);
        EgoAnimSave.onDead(c_02);
        BrolyZWorldBoss215.onBossDead(c_02);
    }
}

