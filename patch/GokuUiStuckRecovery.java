/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import patch.GokuUiBossBridge;

public final class GokuUiStuckRecovery {
    private static c_0 safeActor;
    private static int safeX;
    private static int safeY;
    private static long lastGroundCheck;
    private static long lastDescentTry;
    private static c_0 watchedBoss;
    private static int watchedBossX;
    private static int watchedBossY;
    private static int watchedPlayerX;
    private static int watchedPlayerY;
    private static long verticalSince;
    private static long lastGroundFix;
    private static final int[] OFFSET;

    private GokuUiStuckRecovery() {
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static boolean solid(int n2, int n3) {
        if (n2 < 0 || n2 >= ba.pM || n3 < 0 || n3 >= ba.pN) {
            return true;
        }
        try {
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static boolean clear(int n2, int n3) {
        if (n2 < 34 || n2 > ba.pM - 34 || n3 < 68 || n3 > ba.pN - 72) {
            return false;
        }
        for (int i = -8; i <= 8; i += 8) {
            for (int j = 3; j <= 63; j += 6) {
                if (!GokuUiStuckRecovery.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return true;
    }

    private static boolean supported(int n2, int n3) {
        return GokuUiStuckRecovery.clear(n2, n3) && GokuUiStuckRecovery.solid(n2 - 6, n3 + 2) && GokuUiStuckRecovery.solid(n2 + 6, n3 + 2);
    }

    private static int floorNear(int n2, int n3, int n4) {
        if (n2 < 16 || n2 >= ba.pM - 16) {
            return -1;
        }
        int n5 = Math.max(70, n3 - n4);
        int n6 = Math.min(ba.pN - 72, n3 + n4);
        for (int i = n5; i <= n6; i += 2) {
            if (!GokuUiStuckRecovery.supported(n2, i)) continue;
            return i;
        }
        return -1;
    }

    private static boolean relocate(c_0 c_02, c_0 c_03, boolean bl2) {
        int n2;
        int n3;
        int n4;
        if (c_02 == null) {
            return false;
        }
        if (c_03 != null) {
            n4 = c_02.var_int_p <= c_03.var_int_p ? -1 : 1;
            for (n3 = 0; n3 < 2; ++n3) {
                for (n2 = 0; n2 < OFFSET.length; ++n2) {
                    int n5 = c_03.var_int_p + (n3 == 0 ? n4 : -n4) * OFFSET[n2];
                    int n6 = GokuUiStuckRecovery.floorNear(n5, c_03.var_int_q, 28);
                    if (n6 < 0) continue;
                    GokuUiBossBridge.put(c_02, n5, n6);
                    GokuUiStuckRecovery.rememberSafe(c_02, n5, n6);
                    return true;
                }
            }
        }
        for (n4 = 0; n4 < OFFSET.length; ++n4) {
            n3 = c_02.var_int_p + OFFSET[n4];
            n2 = GokuUiStuckRecovery.floorNear(n3, c_02.var_int_q, 110);
            if (n2 < 0) continue;
            GokuUiBossBridge.put(c_02, n3, n2);
            GokuUiStuckRecovery.rememberSafe(c_02, n3, n2);
            return true;
        }
        if (bl2 && safeActor == c_02 && GokuUiStuckRecovery.supported(safeX, safeY)) {
            GokuUiBossBridge.put(c_02, safeX, safeY);
            return true;
        }
        return false;
    }

    private static void rememberSafe(c_0 c_02, int n2, int n3) {
        safeActor = c_02;
        safeX = n2;
        safeY = n3;
    }

    public static void observeGround(c_0 c_02, long l2) {
        if (c_02 == null || l2 - lastGroundCheck < 450L) {
            return;
        }
        lastGroundCheck = l2;
        if (GokuUiStuckRecovery.supported(c_02.var_int_p, c_02.var_int_q)) {
            GokuUiStuckRecovery.rememberSafe(c_02, c_02.var_int_p, c_02.var_int_q);
        }
    }

    public static boolean shouldTryVerticalTeleport(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null) {
            return false;
        }
        if (GokuUiStuckRecovery.abs(c_02.var_int_p - c_03.var_int_p) > 22 || GokuUiStuckRecovery.abs(c_02.var_int_q - c_03.var_int_q) <= 24 || GokuUiStuckRecovery.abs(c_02.var_int_q - c_03.var_int_q) > 160) {
            verticalSince = 0L;
            watchedBoss = c_02;
            return false;
        }
        if (watchedBoss != c_02 || GokuUiStuckRecovery.abs(watchedBossX - c_02.var_int_p) > 3 || GokuUiStuckRecovery.abs(watchedBossY - c_02.var_int_q) > 3 || GokuUiStuckRecovery.abs(watchedPlayerX - c_03.var_int_p) > 3 || GokuUiStuckRecovery.abs(watchedPlayerY - c_03.var_int_q) > 3 || verticalSince <= 0L) {
            watchedBoss = c_02;
            watchedBossX = c_02.var_int_p;
            watchedBossY = c_02.var_int_q;
            watchedPlayerX = c_03.var_int_p;
            watchedPlayerY = c_03.var_int_q;
            verticalSince = l2;
            return false;
        }
        return l2 - verticalSince >= 650L;
    }

    public static boolean rescueCloseVertical(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || watchedBoss != c_02 || verticalSince <= 0L || l2 - verticalSince < 2200L) {
            return false;
        }
        if (l2 - lastGroundFix < 650L) {
            return false;
        }
        lastGroundFix = l2;
        if (!GokuUiStuckRecovery.relocate(c_02, c_03, false)) {
            return false;
        }
        GokuUiBossBridge.combatStop(l2);
        verticalSince = 0L;
        return true;
    }

    public static boolean recoverDescent(c_0 c_02, c_0 c_03, long l2, long l3) {
        if (c_02 == null || l2 - l3 < 2100L || l2 - lastDescentTry < 750L) {
            return false;
        }
        lastDescentTry = l2;
        return GokuUiStuckRecovery.relocate(c_02, c_03, true);
    }

    public static void correctLight3Landing(c_0 c_02, c_0 c_03, int n2) {
        if (n2 != 12 || c_02 == null) {
            return;
        }
        if (GokuUiStuckRecovery.supported(c_02.var_int_p, c_02.var_int_q)) {
            GokuUiStuckRecovery.rememberSafe(c_02, c_02.var_int_p, c_02.var_int_q);
            return;
        }
        GokuUiStuckRecovery.relocate(c_02, c_03, true);
    }

    public static boolean ensureGroundAfterCombo(c_0 c_02, c_0 c_03) {
        if (c_02 == null) {
            return false;
        }
        if (GokuUiStuckRecovery.supported(c_02.var_int_p, c_02.var_int_q)) {
            GokuUiStuckRecovery.rememberSafe(c_02, c_02.var_int_p, c_02.var_int_q);
            return true;
        }
        return GokuUiStuckRecovery.relocate(c_02, c_03, true);
    }

    static {
        OFFSET = new int[]{-36, 36, -48, 48, -24, 24, -64, 64, -80, 80, -12, 12, 0, -96, 96, -112, 112, -128, 128, -160, 160};
    }

    public static boolean relocateClose(c_0 c_02, c_0 c_03) {
        return GokuUiStuckRecovery.relocate(c_02, c_03, false);
    }
}

