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

public final class GokuUiCloseRecovery {
    private static c_0 watched;
    private static int bossX;
    private static int bossY;
    private static int playerX;
    private static int playerY;
    private static long stableSince;
    private static long lastAction;
    private static int attempts;

    private GokuUiCloseRecovery() {
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static void clear(c_0 c_02) {
        watched = c_02;
        stableSince = 0L;
        lastAction = 0L;
        attempts = 0;
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || c_02 == c_03) {
            GokuUiCloseRecovery.clear(null);
            return false;
        }
        if (watched != c_02) {
            GokuUiCloseRecovery.clear(c_02);
        }
        if (GokuUiSpecialCombat.ownsTurn() || GokuUiUltimateCombat.active() || GokuUiHeavyCombat.ownsTurn() || GokuUiMediumCombat.ownsTurn() || GokuUiLightCombat.activeKindForTest() >= 0 || GokuUiFlight.modeForTest() != 0) {
            stableSince = 0L;
            attempts = 0;
            return false;
        }
        if (GokuUiCloseRecovery.abs(c_02.var_int_p - c_03.var_int_p) > 34 || GokuUiCloseRecovery.abs(c_02.var_int_q - c_03.var_int_q) > 38) {
            stableSince = 0L;
            attempts = 0;
            return false;
        }
        if (stableSince == 0L || l2 < stableSince || GokuUiCloseRecovery.abs(bossX - c_02.var_int_p) > 3 || GokuUiCloseRecovery.abs(bossY - c_02.var_int_q) > 3 || GokuUiCloseRecovery.abs(playerX - c_03.var_int_p) > 3 || GokuUiCloseRecovery.abs(playerY - c_03.var_int_q) > 3) {
            bossX = c_02.var_int_p;
            bossY = c_02.var_int_q;
            playerX = c_03.var_int_p;
            playerY = c_03.var_int_q;
            stableSince = l2;
            return false;
        }
        if (l2 - stableSince < 1650L || l2 - lastAction < 1050L) {
            return false;
        }
        if (!GokuUiLightCombat.groundReady(c_02)) {
            lastAction = l2;
            if (GokuUiStuckRecovery.relocateClose(c_02, c_03)) {
                GokuUiBossBridge.combatStop(l2);
                stableSince = 0L;
                attempts = 0;
                return true;
            }
            GokuUiFlight.forceGroundLightLanding(c_02, l2);
            stableSince = 0L;
            return true;
        }
        lastAction = l2;
        if (attempts == 0) {
            attempts = 1;
            GokuUiBossBridge.combatStop(l2);
            return false;
        }
        if (GokuUiStuckRecovery.relocateClose(c_02, c_03)) {
            GokuUiBossBridge.combatStop(l2);
            stableSince = 0L;
            attempts = 0;
            return true;
        }
        GokuUiBossBridge.combatStop(l2);
        return false;
    }
}

