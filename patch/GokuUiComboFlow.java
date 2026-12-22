/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.DH23Access;
import patch.GokuMuiContinueLife;
import patch.GokuMuiControlPause;
import patch.GokuUiFlight;
import patch.GokuUiGroundReaction;
import patch.GokuUiHeavyCombat;
import patch.GokuUiLightCombat;
import patch.GokuUiMediumCombat;
import patch.GokuUiSpecialCombat;
import patch.GokuUiUltimateClock;
import patch.GokuUiUltimateCombat;

public final class GokuUiComboFlow {
    private GokuUiComboFlow() {
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (GokuMuiControlPause.intercept(c_02)) {
            return true;
        }
        GokuUiGroundReaction.observeHp(c_02, l2);
        GokuUiUltimateClock.observe(c_02, l2);
        if (GokuUiGroundReaction.interceptTick(c_02, c_03, l2)) {
            return true;
        }
        if (GokuUiUltimateCombat.tick(c_02, c_03, l2)) {
            return true;
        }
        if (GokuUiHeavyCombat.ownsTurn()) {
            boolean bl2 = GokuUiSpecialCombat.ownsTurn();
            boolean bl3 = GokuUiHeavyCombat.tick(c_02, c_03, l2);
            if (bl3) {
                if (GokuUiSpecialCombat.ownsTurn() && !bl2) {
                    GokuUiSpecialCombat.tick(c_02, c_03, l2);
                } else if (!GokuUiHeavyCombat.ownsTurn() && !GokuUiUltimateCombat.tick(c_02, c_03, l2)) {
                    GokuUiLightCombat.tickOriginal(c_02, c_03, l2);
                }
            }
            return bl3;
        }
        int n2 = GokuUiLightCombat.activeKindForTest();
        boolean bl4 = GokuUiMediumCombat.ownsTurn() && GokuUiMediumCombat.activeMoveForTest() == 1;
        boolean bl5 = GokuUiLightCombat.tickWithMedium(c_02, c_03, l2);
        if (bl4 && !GokuUiMediumCombat.ownsTurn() && c_02 != null && c_03 != null && DH23Access.hp(c_02) > 0L && GokuMuiContinueLife.duringAttack(c_03) > 0L && GokuUiFlight.modeForTest() == 0 && GokuUiLightCombat.groundReady(c_02)) {
            GokuUiHeavyCombat.arm(c_02, c_03, l2);
        }
        if (bl5 && GokuUiMediumCombat.ownsTurn() && GokuUiMediumCombat.activeMoveForTest() < 0) {
            GokuUiMediumCombat.tick(c_02, c_03, l2);
        } else if (bl5 && GokuUiHeavyCombat.ownsTurn()) {
            GokuUiHeavyCombat.tick(c_02, c_03, l2);
        } else if (bl5 && n2 >= 0 && GokuUiLightCombat.activeKindForTest() < 0 && !GokuUiUltimateCombat.tick(c_02, c_03, l2)) {
            GokuUiLightCombat.tickOriginal(c_02, c_03, l2);
        }
        return bl5;
    }
}

