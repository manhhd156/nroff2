/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.bt_0;
import a.c_0;
import java.lang.reflect.Field;
import patch.KKRBridge;

public final class BrolyReturn401 {
    private static final int VAMPA = 214;
    private static final int ARU = 0;
    private static final long DEPARTURE_TIMEOUT_MS = 7500L;
    private static final long LAST_RESORT_MS = 10500L;
    private static final long ARRIVAL_RECOVERY_MS = 1800L;
    private static final long LANDING_RELEASE_MS = 6500L;
    private static final long ORPHAN_RELEASE_MS = 4000L;
    private static boolean pending;
    private static boolean finishRequested;
    private static boolean pendingArrival;
    private static boolean landingTriggered;
    private static long departedAt;
    private static long enteredAruAt;
    private static long landingAt;
    private static long orphanSeenAt;
    private static int arrivalX;
    private static int arrivalY;

    private BrolyReturn401() {
    }

    public static synchronized int arrivalGateY(c_0 c_02) {
        if (pendingArrival && ba.pU == 0) {
            pendingArrival = false;
            landingTriggered = true;
            landingAt = System.currentTimeMillis();
            return 10;
        }
        return KKRBridge.charY(c_02);
    }

    private static void hidePlayer(c_0 c_02, boolean bl2) {
        if (c_02 == null) {
            return;
        }
        try {
            Field[] fieldArray = c_0.class.getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"h".equals(field.getName()) || field.getType() != Boolean.TYPE) continue;
                field.setBoolean(c_02, bl2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean isPlayerHidden(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        try {
            Field[] fieldArray = c_0.class.getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"h".equals(field.getName()) || field.getType() != Boolean.TYPE) continue;
                return field.getBoolean(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static void recoverOrphanedAruPlayer(long l2) {
        if (ba.pU != 0) {
            orphanSeenAt = 0L;
            return;
        }
        c_0 c_02 = KKRBridge.playerChar();
        if (c_02 == null || !BrolyReturn401.isPlayerHidden(c_02) || BrolyReturn401.hasLocalCapsule(c_02)) {
            orphanSeenAt = 0L;
            return;
        }
        if (orphanSeenAt == 0L) {
            orphanSeenAt = l2;
        }
        if (l2 - orphanSeenAt >= 4000L) {
            int n2 = KKRBridge.charX(c_02);
            int n3 = KKRBridge.charY(c_02);
            if (n2 < 16 || n2 > 3000 || n3 < 16 || n3 > 900) {
                KKRBridge.setCharPos(c_02, 312, 432);
            }
            BrolyReturn401.hidePlayer(c_02, false);
            c_0.var_boolean_F = false;
            orphanSeenAt = 0L;
        }
    }

    private static void recoverLanding(c_0 c_02, long l2) {
        if (c_02 == null) {
            return;
        }
        pendingArrival = false;
        landingTriggered = true;
        landingAt = l2;
        try {
            if (!BrolyReturn401.hasLocalCapsule(c_02)) {
                bt_0.a(new bt_0(KKRBridge.charX(c_02), KKRBridge.charY(c_02), KKRBridge.charHead(c_02), KKRBridge.charId(c_02), 1, true, 3));
                BrolyReturn401.hidePlayer(c_02, true);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean hasLocalCapsule(c_0 c_02) {
        if (c_02 == null || bt_0.ao == null) {
            return false;
        }
        try {
            for (int i = 0; i < bt_0.ao.size(); ++i) {
                Object e2 = bt_0.ao.elementAt(i);
                if (!(e2 instanceof bt_0)) continue;
                bt_0 bt_02 = (bt_0)e2;
                if (Math.abs(bt_02.sA - KKRBridge.charX(c_02)) > 64 || bt_02.sB < -80 || bt_02.sB > 720) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    public static synchronized void depart(int n2, int n3, int n4) {
        if (ba.pU != 214 || n2 != 0) {
            KKRBridge.capsuleTravel(n2, n3, n4);
            return;
        }
        if (pending) {
            return;
        }
        c_0 c_02 = KKRBridge.playerChar();
        if (c_02 == null || KKRBridge.charHp(c_02) <= 0L) {
            return;
        }
        pending = true;
        finishRequested = false;
        pendingArrival = true;
        landingTriggered = false;
        departedAt = System.currentTimeMillis();
        enteredAruAt = 0L;
        landingAt = 0L;
        orphanSeenAt = 0L;
        arrivalX = n3;
        arrivalY = n4;
        boolean bl2 = BrolyReturn401.hasLocalCapsule(c_02);
        try {
            KKRBridge.capsuleTravel(n2, n3, n4);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!bl2 && !BrolyReturn401.hasLocalCapsule(c_02)) {
            try {
                bt_0.a(new bt_0(KKRBridge.charX(c_02), KKRBridge.charY(c_02), KKRBridge.charHead(c_02), KKRBridge.charId(c_02), 0, true, 3));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static synchronized void tick() {
        long l2 = System.currentTimeMillis();
        if (!(pending || pendingArrival || landingTriggered)) {
            BrolyReturn401.recoverOrphanedAruPlayer(l2);
            return;
        }
        if (ba.pU == 0 && (pendingArrival || landingTriggered)) {
            if (enteredAruAt == 0L) {
                enteredAruAt = l2;
            }
            c_0 c_02 = KKRBridge.playerChar();
            if (pendingArrival && l2 - enteredAruAt >= 1800L) {
                BrolyReturn401.recoverLanding(c_02, l2);
            }
            if (landingTriggered && l2 - landingAt >= 6500L) {
                BrolyReturn401.hidePlayer(c_02, false);
                c_0.var_boolean_F = false;
                landingTriggered = false;
            }
            pending = false;
            finishRequested = false;
            return;
        }
        if (ba.pU != 214 && ba.pU != 0) {
            pending = false;
            pendingArrival = false;
            landingTriggered = false;
            finishRequested = false;
            return;
        }
        if (!pending) {
            return;
        }
        if (ba.pU != 214) {
            pending = false;
            finishRequested = false;
            return;
        }
        long l3 = l2 - departedAt;
        if (l3 < 0L) {
            departedAt = System.currentTimeMillis();
            return;
        }
        if (l3 >= 7500L && !finishRequested) {
            finishRequested = true;
            try {
                c_0.var_boolean_F = true;
                Class.forName("a.a.S").getMethod("d", new Class[0]).invoke(null, new Object[0]);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (l3 >= 10500L) {
            c_0 c_03 = KKRBridge.playerChar();
            if (c_03 != null && KKRBridge.charHp(c_03) > 0L) {
                try {
                    if (KKRBridge.teleport(0, arrivalX, arrivalY)) {
                        pending = false;
                        return;
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            pending = false;
            c_0.var_boolean_F = false;
        }
    }
}

