/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.GokuUiBossBridge;
import patch.GokuUiFlight;
import patch.GokuUiHeavyCombat;
import patch.GokuUiLightCombat;
import patch.GokuUiMediumCombat;
import patch.GokuUiSpecialCombat;
import patch.GokuUiStuckRecovery;
import patch.GokuUiUltimateCombat;

public final class GokuUiSpecialRecovery {
    private static c_0 watched;
    private static boolean specialWasRunning;
    private static long postSpecialSince;
    private static long lastForce;
    private static long lastRescue;

    private GokuUiSpecialRecovery() {
    }

    private static void clear() {
        specialWasRunning = false;
        postSpecialSince = 0L;
        lastForce = 0L;
        lastRescue = 0L;
    }

    public static void tick(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null) {
            watched = null;
            GokuUiSpecialRecovery.clear();
            return;
        }
        if (watched != c_02) {
            watched = c_02;
            GokuUiSpecialRecovery.clear();
        }
        if (GokuUiSpecialCombat.ownsTurn()) {
            specialWasRunning = true;
            postSpecialSince = 0L;
            return;
        }
        if (specialWasRunning) {
            specialWasRunning = false;
            postSpecialSince = l2;
            lastForce = 0L;
            lastRescue = 0L;
            if (GokuUiLightCombat.groundReady(c_02)) {
                postSpecialSince = 0L;
            } else {
                GokuUiBossBridge.combatStop(l2);
                if (GokuUiFlight.modeForTest() == 0) {
                    GokuUiFlight.forceGroundLightLanding(c_02, l2);
                    lastForce = l2;
                }
            }
        }
        if (postSpecialSince == 0L) {
            return;
        }
        if (GokuUiUltimateCombat.active() || GokuUiHeavyCombat.ownsTurn() || GokuUiMediumCombat.ownsTurn() || GokuUiLightCombat.activeKindForTest() >= 0) {
            return;
        }
        if (GokuUiLightCombat.groundReady(c_02)) {
            postSpecialSince = 0L;
            return;
        }
        int n2 = GokuUiFlight.modeForTest();
        if (n2 == 0 && l2 - lastForce >= 500L) {
            GokuUiBossBridge.combatStop(l2);
            GokuUiFlight.forceGroundLightLanding(c_02, l2);
            lastForce = l2;
        }
        if (l2 - postSpecialSince >= 3400L && l2 - lastRescue >= 1000L) {
            lastRescue = l2;
            if (GokuUiStuckRecovery.ensureGroundAfterCombo(c_02, c_03)) {
                GokuUiBossBridge.combatStop(l2);
                postSpecialSince = 0L;
            }
        }
        if (l2 - postSpecialSince >= 12000L) {
            postSpecialSince = 0L;
        }
    }
}

