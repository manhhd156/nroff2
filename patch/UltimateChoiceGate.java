/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import patch.BeastHitKillCharge;
import patch.BeastIntro;
import patch.BeastKiEnergy;
import patch.BeastUltimateHitKill;
import patch.BeastUltimateSpecialBeamCannon;
import patch.DH23Access;

public final class UltimateChoiceGate {
    private UltimateChoiceGate() {
    }

    public static boolean chooseSbc(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || ba.pU != 213) {
            return false;
        }
        if (!DH23Access.alive(c_02) || !DH23Access.alive(c_03)) {
            return false;
        }
        if (!BeastIntro.readyForChase(c_02) || BeastUltimateHitKill.isActive() || BeastUltimateSpecialBeamCannon.isActive()) {
            return false;
        }
        if (BeastHitKillCharge.ultimateLevelForTest() < 7 || BeastKiEnergy.currentKi() < 350) {
            return false;
        }
        if (l2 - BeastUltimateHitKill.lastUsedForTest() < 180000L) {
            return false;
        }
        if (BeastUltimateHitKill.busyForSbc(c_02)) {
            return false;
        }
        if (Math.abs(DH23Access.x(c_03) - DH23Access.x(c_02)) > 180) {
            return false;
        }
        if (Math.abs(DH23Access.ypos(c_03) - DH23Access.ypos(c_02)) > 65) {
            return false;
        }
        if (Math.random() >= 0.5) {
            return false;
        }
        if (!BeastKiEnergy.spend(350)) {
            return false;
        }
        BeastHitKillCharge.consumeUltimateLevel();
        BeastUltimateHitKill.markSharedUse(l2);
        return true;
    }
}

