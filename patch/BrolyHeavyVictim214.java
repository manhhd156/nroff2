/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import patch.BrolyFuryFinish364;
import patch.BrolyFuryLanding365;
import patch.BrolyHeavyFx214;
import patch.DH23Access;

public final class BrolyHeavyVictim214 {
    private static final int MAP = 214;
    private static final int OFF = 0;
    private static final int GRABBED = 1;
    private static final int RELEASE = 2;
    private static final int DIVE = 3;
    private static final int LAND_STUN = 4;
    private static final int RELEASE_MS = 225;
    private static final int FALL_SPEED = 1050;
    private static final int POST_LAND_STUN_MS = 1000;
    private static c_0 victim;
    private static int mode;
    private static int targetX;
    private static int targetY;
    private static int beginX;
    private static int beginY;
    private static int floorY;
    private static int impactFace;
    private static long since;
    private static Field anchorX;
    private static Field anchorY;
    private static Field stunUntil;

    private BrolyHeavyVictim214() {
    }

    public static synchronized void reset() {
        victim = null;
        mode = 0;
        since = 0L;
    }

    private static void position(c_0 c_02, int n2, int n3) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        try {
            if (anchorX == null) {
                anchorX = c_0.class.getDeclaredField("g");
                anchorX.setAccessible(true);
            }
            if (anchorY == null) {
                anchorY = c_0.class.getDeclaredField("h");
                anchorY.setAccessible(true);
            }
            anchorX.setInt(c_02, n2);
            anchorY.setInt(c_02, n3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void stun(long l2) {
        if (victim == null) {
            return;
        }
        try {
            victim.blackRoseSpecialStunPulse();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (stunUntil == null) {
                stunUntil = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunUntil.setAccessible(true);
            }
            stunUntil.setLong(victim, Math.max(stunUntil.getLong(victim), l2 + 230L));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void releaseStun(long l2) {
        if (victim == null) {
            return;
        }
        try {
            if (stunUntil == null) {
                stunUntil = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunUntil.setAccessible(true);
            }
            stunUntil.setLong(victim, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void grab(c_0 c_02, int n2, int n3, long l2) {
        if (ba.pU != 214 || c_02 == null || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        victim = c_02;
        mode = 1;
        targetX = n2;
        targetY = n3;
        since = l2;
        BrolyHeavyVictim214.stun(l2);
        BrolyHeavyVictim214.position(c_02, targetX, targetY);
    }

    public static synchronized void followHand(c_0 c_02, int n2, int n3, long l2) {
        if (mode != 1 || victim != c_02) {
            return;
        }
        targetX = n2;
        targetY = n3;
        BrolyHeavyVictim214.stun(l2);
        BrolyHeavyVictim214.position(c_02, targetX, targetY);
    }

    public static synchronized void headbuttRelease(int n2, long l2) {
        if (mode != 1 || victim == null) {
            return;
        }
        beginX = DH23Access.x(victim);
        beginY = DH23Access.ypos(victim);
        targetX = beginX + (n2 < 0 ? -50 : 50);
        targetX = BrolyFuryFinish364.adjustReleaseTarget(targetX, beginX, n2);
        if (ba.pM > 80) {
            targetX = Math.max(34, Math.min(ba.pM - 34, targetX));
        }
        since = l2;
        BrolyHeavyVictim214.releaseStun(l2);
        mode = 2;
        BrolyFuryLanding365.beginIfFury(victim, n2, l2);
    }

    private static boolean solid(int n2, int n3) {
        if (n2 < 0 || n2 >= ba.pM || n3 < 0 || n3 >= ba.pN) {
            return false;
        }
        try {
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int findFloor(int n2, int n3, int n4) {
        int n5 = ba.pN > 0 ? ba.pN - 12 : Math.max(n3 + 180, n4);
        for (int i = n3 + 9; i < n5; i += 3) {
            if (!BrolyHeavyVictim214.solid(n2, i) && (!BrolyHeavyVictim214.solid(n2 - 5, i) || !BrolyHeavyVictim214.solid(n2 + 5, i))) continue;
            return Math.max(n3 + 6, i - 9);
        }
        return Math.max(n3 + 9, n4);
    }

    public static synchronized void launchDown(c_0 c_02, int n2, int n3, long l2) {
        if (ba.pU != 214 || c_02 == null || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        victim = c_02;
        mode = 3;
        beginX = DH23Access.x(c_02);
        beginY = DH23Access.ypos(c_02);
        floorY = BrolyHeavyVictim214.findFloor(beginX, beginY, n3);
        impactFace = n2;
        since = l2;
        BrolyHeavyVictim214.stun(l2);
    }

    public static synchronized void tick(long l2) {
        if (victim == null) {
            return;
        }
        if (ba.pU != 214 || !DH23Access.alive(victim) || DH23Access.hp(victim) <= 0L) {
            BrolyHeavyVictim214.reset();
            return;
        }
        long l3 = Math.max(0L, l2 - since);
        if (mode == 1) {
            BrolyHeavyVictim214.stun(l2);
            BrolyHeavyVictim214.position(victim, targetX, targetY);
        } else if (mode == 2) {
            long l4 = Math.min(225L, l3);
            int n2 = beginX + (int)((long)(targetX - beginX) * l4 / 225L);
            BrolyHeavyVictim214.position(victim, n2, beginY);
            if (l3 >= 225L) {
                BrolyHeavyVictim214.reset();
            }
        } else if (mode == 3) {
            int n3 = Math.min(floorY, beginY + (int)(1050L * l3 / 1000L));
            BrolyHeavyVictim214.stun(l2);
            BrolyHeavyVictim214.position(victim, beginX, n3);
            if (n3 >= floorY) {
                BrolyHeavyFx214.spawnLanding(beginX, floorY, impactFace, l2);
                targetX = beginX;
                targetY = floorY;
                mode = 4;
                since = l2;
            }
        } else if (mode == 4) {
            BrolyHeavyVictim214.position(victim, targetX, targetY);
            if (l3 < 1000L) {
                BrolyHeavyVictim214.stun(l2);
            } else {
                BrolyHeavyVictim214.releaseStun(l2);
                BrolyHeavyVictim214.reset();
            }
        }
    }

    public static synchronized boolean holding(c_0 c_02) {
        return c_02 != null && c_02 == victim && mode == 1;
    }

    public static synchronized boolean busy() {
        return mode != 0;
    }

    public static synchronized int modeForTest() {
        return mode;
    }

    public static int fallSpeedForTest() {
        return 1050;
    }

    public static int releaseDistanceForTest() {
        return 50;
    }

    public static int postLandStunMsForTest() {
        return 1000;
    }
}

