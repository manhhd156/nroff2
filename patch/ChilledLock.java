/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.r_0;
import a.c_0;
import patch.CH;
import patch.DH23Access;
import patch.PlantInvasionQuest;
import patch.PlayerScope;

public final class ChilledLock {
    private static final int CHILL1 = -30201;
    private static final int CHILL2 = -30202;
    private static boolean prepared;

    private ChilledLock() {
    }

    private static H player() {
        try {
            r_0 r_02 = r_0.a();
            return r_02 == null ? null : r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean questAllows() {
        H h = ChilledLock.player();
        if (h != null) {
            if (h.yk > 30) {
                return true;
            }
            if (h.yk == 30 && h.an >= 1) {
                return true;
            }
        }
        return false;
    }

    private static boolean encounterProtected() {
        short s;
        H h = ChilledLock.player();
        return h != null && h.yk == 30 && (s = h.an) >= 2 && s <= 4;
    }

    private static void syncQuestStage() {
    }

    private static synchronized void prepare() {
        H h;
        ChilledLock.scopeSync();
        if (ChilledLock.questAllows() && (h = ChilledLock.player()) != null) {
            if (!prepared) {
                short s;
                prepared = true;
                if (h.yk == 30 && (s = h.an) >= 1 && s <= 5 && CH.currentStage() == 0) {
                    CH.forceStage(1);
                }
            }
            try {
                CH.tick();
            }
            catch (Throwable throwable) {}
        }
    }

    public static synchronized void unlockFinalChain() {
        ChilledLock.prepare();
    }

    public static int[][] skills() {
        return CH.skills();
    }

    public static boolean isBoss(int n2) {
        return CH.isBoss(n2);
    }

    public static synchronized void tick() {
        ChilledLock.scopeSync();
        if (!ChilledLock.questAllows()) {
            return;
        }
        ChilledLock.prepare();
    }

    public static synchronized int allowed(int n2, int n3) {
        ChilledLock.scopeSync();
        if (!CH.isBoss(n2)) {
            return -1;
        }
        H h = ChilledLock.player();
        if (h != null && n3 == 163 && ChilledLock.questAllows()) {
            ChilledLock.prepare();
            return CH.allowed(n2, n3);
        }
        return 0;
    }

    public static synchronized boolean onDead(c_0 c_02) {
        int n2;
        ChilledLock.scopeSync();
        if (c_02 == null) {
            return false;
        }
        try {
            n2 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
        if (!CH.isBoss(n2)) {
            return false;
        }
        if (n2 == -30201 && ChilledLock.encounterProtected()) {
            return true;
        }
        if (!ChilledLock.questAllows()) {
            return true;
        }
        ChilledLock.prepare();
        return CH.onDead(c_02);
    }

    public static long adjustDamage(int n2, long l2) {
        if (n2 == -30201) {
            H h = ChilledLock.player();
            if (h != null && h.yk == 30 && h.an == 1) {
                try {
                    PlantInvasionQuest.onBossHit(n2);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            if (ChilledLock.encounterProtected()) {
                return 0L;
            }
        }
        return CH.adjustDamage(n2, l2);
    }

    public static boolean blockEncounterDamage(int n2) {
        return n2 == -30201 && ChilledLock.encounterProtected();
    }

    public static synchronized int currentStage() {
        ChilledLock.scopeSync();
        if (!ChilledLock.questAllows()) {
            return 0;
        }
        ChilledLock.prepare();
        return CH.currentStage();
    }

    public static synchronized int currentMap() {
        ChilledLock.scopeSync();
        return 163;
    }

    public static synchronized long respawnAt() {
        ChilledLock.scopeSync();
        if (!ChilledLock.questAllows()) {
            return 0L;
        }
        ChilledLock.prepare();
        return CH.respawnAt();
    }

    private static void scopeSync() {
        try {
            if (PlayerScope.changed("boss_chilled_lock")) {
                prepared = false;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

