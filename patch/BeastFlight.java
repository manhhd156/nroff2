/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.lang.reflect.Method;
import java.util.Random;
import patch.BeastAirSlam;
import patch.BeastControlPause;
import patch.BeastGroundMedium;
import patch.BeastGroundRecovery;
import patch.BeastHitKillCharge;
import patch.BeastKiEnergy;
import patch.BeastReaction;
import patch.BeastUltimateHitKill;
import patch.BeastUltimateSpecialBeamCannon;
import patch.DH23Access;
import patch.GohanBeastWorldBoss;

public final class BeastFlight {
    public static final int OFF = 0;
    public static final int TAKEOFF = 1;
    public static final int START = 2;
    public static final int DASH = 3;
    public static final int HOVER = 4;
    public static final int DESCEND = 5;
    public static final int LAND = 6;
    public static final int DEAD_WAIT = 7;
    public static final int AIR_LIGHT = 8;
    public static final int AIR_ATTACK = 8;
    public static final int AIR_HEAVY_TELE = 9;
    public static final int AIR_SLAM_WAIT = 10;
    public static final int AIR_HITKILL_CHARGE = 11;
    private static final int UP_SPEED = 215;
    private static final int DASH_SPEED = 310;
    private static final int DOWN_SPEED = 225;
    private static final int STOP = 40;
    private static final long TAKEOFF_MS = 612L;
    private static final long START_MS = 234L;
    private static final long LAND_MS = 336L;
    private static final int[] ATTACK_MS = new int[]{530, 530, 800, 534};
    private static final int[] ATTACK_HIT_TICKS = new int[]{6, 3, 7, 4};
    private static final long AIR_LIGHT_REST_MS = 160L;
    private static final long TELE_RELOCATE_MS = 112L;
    private static final long TELE_KICK_MS = 334L;
    private static final long TELE_TOTAL_MS = 556L;
    private static final String[] ANIMATIONS = new String[]{"Dragon_Rush_Pt4", "Dash_Start", "Dash", "Pulando", "Attack_Light_Aereo", "Attack_Medium_Aereo", "Attack_Heavy_Aereo", "Attack_Heavy_Aereo_Baixo", "Teletransporte_Chao"};
    private static final int[] FPS = new int[]{18, 30, 15, 12, 17, 17, 15, 15, 18};
    private static final int[][] TIMING = new int[][]{{1, 1, 2, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1}, {5, 1, 1, 1}, {2, 2, 2, 1, 1, 1}, {1, 2, 1, 1, 1, 1, 1, 1}, {1, 2, 2, 2, 2, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}};
    private static final int[][] PIVOT_X = new int[][]{{20, 25, 31, 35, 40, 42, 31, 37, 38, 39, -82}, {40, 46, 58, 60, 40, 41, 37}, {129, 111, 114, 132}, {17, 11, 15, 18}, {19, 18, 18, 23, 15, 11}, {15, 21, 21, 22, 17, 24, 14, 11}, {14, 12, 26, 29, 28, 15, 24, 14}, {18, 12, 13, 15, 16, 16, 18, 14}, {21, 21, 15, 8, 15, 21, 21, 22, 17, 24}};
    private static final int[][] PIVOT_Y = new int[][]{{59, 57, 56, 72, 113, 124, 117, 117, 117, 117, 117}, {60, 70, 86, 82, 60, 58, 59}, {80, 80, 76, 75}, {64, 54, 56, 65}, {58, 58, 58, 59, 56, 56}, {56, 57, 56, 59, 55, 60, 57, 56}, {58, 48, 43, 47, 38, 55, 59, 57}, {56, 53, 54, 57, 59, 59, 61, 57}, {63, 63, 59, 64, 57, 57, 56, 57, 54, 58}};
    private static Object owner;
    private static int mode;
    private static int face;
    private static long modeSince;
    private static long lastTick;
    private static long airPendingSince;
    private static long groundedSince;
    private static long travelCarry;
    private static int safeGround;
    private static boolean obstacle;
    private static int obstacleGoalX;
    private static long airLightRestUntil;
    private static boolean airLightHit;
    private static int airAttackMove;
    private static boolean slamOnHeavy;
    private static boolean telePlaced;
    private static boolean teleKickHit;
    private static int airAttackCompletions;
    private static final Random ATTACK_RANDOM;
    private static final Object[][] IMAGES;
    private static Class<?> imageClass;
    private static Method imageLoad;
    private static Method imageWidth;
    private static Method imageHeight;
    private static Method drawRegion;

    private BeastFlight() {
    }

    private static int get(Object object, String string) {
        try {
            return object.getClass().getField(string).getInt(object);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static void set(Object object, String string, int n2) {
        try {
            object.getClass().getField(string).setInt(object, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long hp(Object object) {
        if (object == null) {
            return 0L;
        }
        try {
            Class<?> clazz = Class.forName("patch.DH23Access");
            Method method = clazz.getMethod("hp", object.getClass());
            return (Long)method.invoke(null, object);
        }
        catch (Throwable throwable) {
            return -1L;
        }
    }

    private static Object player() {
        try {
            return Class.forName("patch.DH23Access").getMethod("player", new Class[0]).invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void put(Object object, int n2, int n3) {
        BeastFlight.set(object, "p", n2);
        BeastFlight.set(object, "g", n2);
        BeastFlight.set(object, "q", n3);
        BeastFlight.set(object, "h", n3);
    }

    public static synchronized void reset() {
        owner = null;
        mode = 0;
        face = 1;
        modeSince = 0L;
        lastTick = 0L;
        airPendingSince = 0L;
        groundedSince = 0L;
        travelCarry = 0L;
        safeGround = 0;
        obstacle = false;
        obstacleGoalX = 0;
        airLightRestUntil = 0L;
        airLightHit = false;
        airAttackMove = 0;
        slamOnHeavy = false;
        telePlaced = false;
        teleKickHit = false;
        airAttackCompletions = 0;
        BeastAirSlam.reset();
    }

    private static void enter(int n2, long l2) {
        if (mode != n2) {
            mode = n2;
            modeSince = l2;
            travelCarry = 0L;
        }
    }

    private static boolean solid(int n2, int n3) {
        if (n2 < 0 || n3 < 0 || n2 >= ba.pM || n3 >= ba.pN) {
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
                if (!BeastFlight.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return true;
    }

    private static boolean grounded(Object object) {
        int n2 = BeastFlight.get(object, "p");
        int n3 = BeastFlight.get(object, "q");
        for (int i = 1; i <= 8; ++i) {
            if (!BeastFlight.solid(n2, n3 + i) && (!BeastFlight.solid(n2 - 5, n3 + i) || !BeastFlight.solid(n2 + 5, n3 + i))) continue;
            return true;
        }
        return false;
    }

    private static int groundGap(Object object) {
        int n2 = BeastFlight.get(object, "p");
        int n3 = BeastFlight.get(object, "q");
        for (int i = n3 + 9; i < ba.pN - 72; i += 3) {
            if (!BeastFlight.solid(n2, i) && (!BeastFlight.solid(n2 - 5, i) || !BeastFlight.solid(n2 + 5, i))) continue;
            return i - n3;
        }
        return ba.pN - 72 - n3 + 100;
    }

    private static boolean airborne(Object object, long l2) {
        if (object == null || BeastFlight.hp(object) <= 0L || BeastFlight.grounded(object)) {
            airPendingSince = 0L;
            return false;
        }
        int n2 = BeastFlight.get(object, "q");
        int n3 = BeastFlight.groundGap(object);
        if (n3 < 45 || n2 < 72 || n2 > ba.pN - 100) {
            airPendingSince = 0L;
            return false;
        }
        if (airPendingSince == 0L) {
            airPendingSince = l2;
        }
        return l2 - airPendingSince >= (n3 >= 75 ? 700L : 1100L);
    }

    private static int groundBelow(int n2, int n3) {
        int n4;
        for (int i = n4 = Math.max(68, n3); i <= ba.pN - 72; i += 2) {
            if (!BeastFlight.solid(n2 - 6, i + 2) || !BeastFlight.solid(n2 + 6, i + 2) || !BeastFlight.clear(n2, i)) continue;
            while (i > n4 && BeastFlight.solid(n2 - 6, i + 1) && BeastFlight.solid(n2 + 6, i + 1) && BeastFlight.clear(n2, i - 1)) {
                --i;
            }
            return i;
        }
        return -1;
    }

    private static int moveStep(int n2, long l2) {
        long l3 = Math.max(0L, Math.min(100L, l2));
        int n3 = (int)((travelCarry += (long)n2 * l3) / 1000L);
        travelCarry %= 1000L;
        return n3;
    }

    private static boolean hitAirLight(Object object, Object object2) {
        if (object2 == null || BeastFlight.hp(object2) <= 0L || BeastFlight.hp(object) <= 0L) {
            return false;
        }
        int n2 = BeastFlight.get(object2, "p") - BeastFlight.get(object, "p");
        int n3 = BeastFlight.get(object2, "q") - BeastFlight.get(object, "q");
        int n4 = airAttackMove == 2 ? 64 : 47;
        int n5 = airAttackMove == 3 ? 65 : 55;
        int n6 = n5;
        if (Math.abs(n2) > n4 || Math.abs(n3) > n5 || n2 * face < -8) {
            return false;
        }
        try {
            Class<?> clazz = Class.forName("a.c");
            Class.forName("patch.DH23Access").getMethod("damage", clazz, Long.TYPE).invoke(null, object2, 1L);
            BeastFlight.gainOnSuccessfulAirLight();
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void landBeside(Object object, Object object2) {
        int n2;
        if (object == null || object2 == null) {
            return;
        }
        int n3 = BeastFlight.get(object2, "p");
        int n4 = BeastFlight.get(object2, "q");
        int n5 = BeastFlight.get(object, "p") > n3 ? -1 : 1;
        int[] nArray = new int[]{18, 24, 34, 12, 42};
        for (n2 = 0; n2 < 2; ++n2) {
            int n6 = n2 == 0 ? n5 : -n5;
            for (int n7 : nArray) {
                int n8 = n3 - n6 * n7;
                int n9 = BeastFlight.groundBelow(n8, n4 - 8);
                if (n9 < 0 || Math.abs(n9 - n4) > 12) continue;
                face = n6;
                BeastFlight.put(object, n8, n9);
                return;
            }
        }
        n2 = BeastFlight.groundBelow(n3, n4 - 8);
        if (n2 >= 0) {
            BeastFlight.put(object, n3, n2);
        }
        face = n5;
    }

    private static void startHeavyTeleport(long l2) {
        telePlaced = false;
        teleKickHit = false;
        BeastFlight.enter(9, l2);
        BeastAirSlam.holdFor(716L);
    }

    private static void teleportKick(Object object, Object object2) {
        if (teleKickHit || object2 == null) {
            return;
        }
        teleKickHit = true;
        int n2 = BeastFlight.get(object2, "p") - BeastFlight.get(object, "p");
        int n3 = BeastFlight.get(object2, "q") - BeastFlight.get(object, "q");
        if (BeastFlight.hp(object) <= 0L || BeastFlight.hp(object2) <= 0L || Math.abs(n2) > 55 || Math.abs(n3) > 60 || n2 * face < -8) {
            return;
        }
        try {
            DH23Access.damage((c_0)object2, GohanBeastWorldBoss.rollBaseDamage());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean tryObstacle(Object object, Object object2) {
        if (mode != 0 || object == null || object2 == null || BeastFlight.hp(object2) <= 0L) {
            return false;
        }
        int n2 = BeastFlight.get(object, "p");
        int n3 = BeastFlight.get(object, "q");
        int n4 = BeastFlight.get(object2, "p") - n2;
        if (Math.abs(n4) <= 65 || !BeastFlight.grounded(object)) {
            return false;
        }
        int n5 = n4 < 0 ? -1 : 1;
        int n6 = n5;
        if (BeastFlight.clear(n2 + n5 * 23, n3)) {
            return false;
        }
        if (!BeastFlight.clear(n2, n3 - 8)) {
            return false;
        }
        owner = object;
        face = n5;
        safeGround = n3;
        obstacle = true;
        obstacleGoalX = n2 + n5 * 155;
        long l2 = System.currentTimeMillis();
        BeastFlight.enter(1, l2);
        lastTick = l2;
        return true;
    }

    public static synchronized boolean tick(Object object) {
        if (BeastControlPause.blocked(object)) {
            return true;
        }
        return BeastFlight.tickAt(object, System.currentTimeMillis());
    }

    public static synchronized boolean tickAt(Object object, long l2) {
        if (object == null || BeastFlight.get(object, "z") != -30118) {
            return false;
        }
        if (BeastReaction.activeFor(object)) {
            return mode != 0;
        }
        if (owner != null && owner != object) {
            BeastFlight.reset();
        }
        BeastAirSlam.tickAt(l2);
        Object object2 = BeastFlight.player();
        boolean bl2 = object2 != null && BeastFlight.hp(object2) > 0L;
        boolean bl3 = bl2;
        if (mode == 0) {
            if (!(bl2 && BeastFlight.grounded(object) && BeastFlight.airborne(object2, l2) && BeastFlight.clear(BeastFlight.get(object, "p"), BeastFlight.get(object, "q") - 3))) {
                return false;
            }
            owner = object;
            face = BeastFlight.get(object2, "p") < BeastFlight.get(object, "p") ? -1 : 1;
            safeGround = BeastFlight.get(object, "q");
            obstacle = false;
            BeastFlight.enter(1, l2);
            lastTick = l2;
            return true;
        }
        if (owner != object) {
            return false;
        }
        long l3 = l2 - lastTick;
        if (l3 < 0L || l3 > 2500L) {
            l3 = 50L;
        }
        lastTick = l2;
        if (mode == 11) {
            BeastHitKillCharge.tickAt(object, object2, l2);
            if (!BeastHitKillCharge.activeFor(object)) {
                airLightRestUntil = l2 + 160L;
                BeastFlight.enter(bl2 && !BeastFlight.grounded(object2) ? 4 : 5, l2);
            }
            return true;
        }
        int n2 = BeastFlight.get(object, "p");
        int n3 = BeastFlight.get(object, "q");
        if (!bl2 && mode != 8) {
            BeastAirSlam.reset();
            groundedSince = 0L;
            if (mode != 6 && mode != 7) {
                BeastFlight.enter(7, l2);
            }
            return true;
        }
        int n4 = BeastFlight.get(object2, "p");
        int n5 = BeastFlight.get(object2, "q");
        if (n4 != n2 && mode != 6 && mode != 1 && mode != 8) {
            face = n4 < n2 ? -1 : 1;
        }
        boolean bl4 = bl2 && BeastFlight.grounded(object2);
        boolean bl5 = bl4;
        if (bl4) {
            if (groundedSince == 0L) {
                groundedSince = l2;
            }
        } else {
            groundedSince = 0L;
        }
        boolean bl6 = !obstacle && groundedSince != 0L && l2 - groundedSince >= 250L;
        boolean bl7 = bl6;
        if (mode == 8) {
            long l4 = l2 - modeSince;
            int n6 = 4 + airAttackMove;
            long l5 = (long)ATTACK_HIT_TICKS[airAttackMove] * 1000L / (long)FPS[n6];
            if (!airLightHit && l4 >= l5) {
                airLightHit = true;
                boolean bl8 = BeastFlight.hitAirLight(object, object2);
                if (airAttackMove == 2 && bl8 && bl2) {
                    slamOnHeavy = BeastAirSlam.startAt(object2, modeSince + l5);
                    BeastAirSlam.tickAt(l2);
                }
            }
            if (l4 >= (long)ATTACK_MS[airAttackMove]) {
                ++airAttackCompletions;
                airLightRestUntil = l2 + 160L;
                if (!bl2) {
                    BeastFlight.enter(7, l2);
                } else if (slamOnHeavy) {
                    if (BeastAirSlam.landed()) {
                        BeastFlight.startHeavyTeleport(l2);
                    } else {
                        BeastFlight.enter(10, l2);
                    }
                } else if (bl6) {
                    BeastFlight.enter(5, l2);
                } else if (Math.abs(n4 - n2) > 65 || Math.abs(n5 - n3) > 38) {
                    BeastFlight.enter(Math.abs(n4 - n2) >= 112 ? 2 : 3, l2);
                } else {
                    BeastFlight.enter(4, l2);
                }
            }
            return true;
        }
        if (mode == 10) {
            if (BeastAirSlam.landed()) {
                BeastFlight.startHeavyTeleport(l2);
            }
            return true;
        }
        if (mode == 9) {
            long l6 = Math.max(0L, l2 - modeSince);
            if (!telePlaced && l6 >= 112L) {
                BeastFlight.landBeside(object, object2);
                telePlaced = true;
            }
            if (l6 >= 334L) {
                BeastFlight.teleportKick(object, object2);
            }
            BeastAirSlam.holdFor(Math.max(0L, 334L - l6) + 180L);
            if (l6 >= 556L) {
                BeastFlight.reset();
                return false;
            }
            return true;
        }
        if (mode == 7) {
            BeastFlight.enter(bl4 ? 5 : 2, l2);
            return true;
        }
        if (mode == 1) {
            int n7 = BeastFlight.moveStep(215, l3);
            if (n7 > 0 && BeastFlight.clear(n2, n3 - n7)) {
                BeastFlight.put(object, n2, n3 - n7);
            }
            if (l2 - modeSince >= 612L) {
                BeastFlight.enter(BeastFlight.clear(BeastFlight.get(object, "p"), BeastFlight.get(object, "q")) ? 2 : 5, l2);
            }
            return true;
        }
        if (mode == 2) {
            if (bl6) {
                BeastFlight.enter(5, l2);
                return true;
            }
            if (l2 - modeSince >= 234L) {
                BeastFlight.enter(3, l2);
            }
            return true;
        }
        if (mode == 3) {
            if (bl6) {
                BeastFlight.enter(5, l2);
                return true;
            }
            int n8 = n4 - n2;
            int n9 = n5 - n3;
            if (Math.abs(n8) <= 40 && Math.abs(n9) <= 28) {
                BeastFlight.enter(4, l2);
                return true;
            }
            int n10 = BeastFlight.moveStep(310, l3);
            if (n10 > 0) {
                double d2;
                double d3 = Math.sqrt((double)n8 * (double)n8 + (double)n9 * (double)n9);
                if (d2 > 0.0) {
                    int n11;
                    int n12;
                    int n13 = (int)Math.round((double)(n10 * n8) / d3);
                    int n14 = n2 + n13;
                    if (BeastFlight.clear(n14, n12 = n3 + (n11 = (int)Math.round((double)(n10 * n9) / d3)))) {
                        BeastFlight.put(object, n14, n12);
                    } else if (BeastFlight.clear(n2, n3 - n10)) {
                        BeastFlight.put(object, n2, n3 - n10);
                    } else if (BeastFlight.clear(n14, n3)) {
                        BeastFlight.put(object, n14, n3);
                    }
                }
            }
            if (obstacle && face * (BeastFlight.get(object, "p") - obstacleGoalX) >= -40) {
                obstacle = false;
            }
            return true;
        }
        if (mode == 4) {
            if (bl6) {
                BeastFlight.enter(5, l2);
            } else if (Math.abs(n4 - n2) > 65 || Math.abs(n5 - n3) > 38) {
                BeastFlight.enter(Math.abs(n4 - n2) >= 112 ? 2 : 3, l2);
            } else if (airAttackCompletions >= 5 && l2 >= airLightRestUntil && Math.abs(n4 - n2) <= 70 && Math.abs(n5 - n3) <= 65 && BeastHitKillCharge.begin(object, object2, l2, true)) {
                airAttackCompletions = 0;
                BeastFlight.enter(11, l2);
            } else if (l2 >= airLightRestUntil && Math.abs(n4 - n2) <= 45 && Math.abs(n5 - n3) <= 48 && BeastFlight.hp(object) > 0L) {
                airLightHit = false;
                airAttackMove = ATTACK_RANDOM.nextInt(4);
                slamOnHeavy = false;
                BeastFlight.enter(8, l2);
            }
            return true;
        }
        if (mode == 5) {
            int n15;
            int n16;
            int n17 = BeastFlight.groundBelow(n2, n3);
            if (n17 < 0) {
                n17 = Math.max(n3, safeGround);
            }
            if ((n16 = Math.min(n17, n3 + (n15 = BeastFlight.moveStep(225, l3)))) >= n17 || BeastFlight.grounded(object)) {
                BeastFlight.put(object, n2, n17);
                BeastFlight.enter(6, l2);
            } else if (n15 > 0) {
                BeastFlight.put(object, n2, n16);
            }
            return true;
        }
        if (mode == 6) {
            if (l2 - modeSince >= 336L) {
                if (BeastGroundRecovery.validateLanding(object)) {
                    return true;
                }
                BeastFlight.reset();
                return false;
            }
            return true;
        }
        return false;
    }

    public static synchronized int modeForTest() {
        return mode;
    }

    public static synchronized int directionForTest() {
        return face;
    }

    public static synchronized boolean airLightHitForTest() {
        return airLightHit;
    }

    public static synchronized int aerialMoveForTest() {
        return airAttackMove;
    }

    private static int animationIndex() {
        if (mode == 1) {
            return 0;
        }
        if (mode == 2) {
            return 1;
        }
        if (mode == 3) {
            return 2;
        }
        if (mode == 8) {
            return 4 + airAttackMove;
        }
        if (mode == 9) {
            return 8;
        }
        return 3;
    }

    private static int frameAt(int n2, long l2) {
        int n3;
        if (n2 == 3) {
            if (mode == 5) {
                return 3;
            }
            if (mode == 6) {
                int n4 = (int)(Math.max(0L, l2) * 4L / 336L);
                return 3 - Math.min(3, n4);
            }
            return 1;
        }
        int[] nArray = TIMING[n2];
        long l3 = Math.max(0L, l2) * (long)FPS[n2] / 1000L;
        int n5 = 0;
        for (n3 = 0; n3 < nArray.length; ++n3) {
            n5 += nArray[n3];
        }
        if (n2 == 2 && n5 > 0) {
            l3 %= (long)n5;
        }
        for (n3 = 0; n3 < nArray.length; ++n3) {
            if ((l3 -= (long)nArray[n3]) >= 0L) continue;
            return n3;
        }
        return nArray.length - 1;
    }

    private static Object image(int n2, int n3) throws Exception {
        if (imageClass == null) {
            imageClass = Class.forName("javax.microedition.lcdui.Image");
            imageLoad = imageClass.getMethod("createImage", String.class);
            imageWidth = imageClass.getMethod("getWidth", new Class[0]);
            imageHeight = imageClass.getMethod("getHeight", new Class[0]);
        }
        if (IMAGES[n2] == null) {
            BeastFlight.IMAGES[n2] = new Object[TIMING[n2].length];
        }
        if (IMAGES[n2][n3] == null) {
            String string = n3 < 10 ? "00" + n3 : "0" + n3;
            String string2 = n2 == 8 ? "/x1/beast_intro/teleport/" : "/x1/beast_intro/flight/";
            String string3 = string2 + ANIMATIONS[n2] + "/frame_" + string + ".png";
            BeastFlight.IMAGES[n2][n3] = imageLoad.invoke(null, string3);
        }
        return IMAGES[n2][n3];
    }

    public static synchronized boolean renderBoss(Object object, Object object2) {
        if (object == null || object2 == null || owner != object || mode == 0) {
            return false;
        }
        if (mode == 11 && BeastHitKillCharge.activeFor(object)) {
            return BeastHitKillCharge.render(object, object2);
        }
        try {
            int n2 = BeastFlight.animationIndex();
            int n3 = BeastFlight.frameAt(n2, System.currentTimeMillis() - modeSince);
            Object object3 = BeastFlight.image(n2, n3);
            int n4 = (Integer)imageWidth.invoke(object3, new Object[0]);
            int n5 = (Integer)imageHeight.invoke(object3, new Object[0]);
            int n6 = BeastFlight.get(object, "p") - (face < 0 ? n4 - PIVOT_X[n2][n3] : PIVOT_X[n2][n3]);
            int n7 = BeastFlight.get(object, "q") - PIVOT_Y[n2][n3];
            if (drawRegion == null) {
                Class<Integer> clazz = Integer.TYPE;
                drawRegion = object2.getClass().getMethod("a", imageClass, clazz, clazz, clazz, clazz, clazz, clazz, clazz, clazz);
            }
            drawRegion.invoke(object2, object3, 0, 0, n4, n5, face < 0 ? 2 : 0, n6, n7, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static boolean renderOrLight(Object object, Object object2) {
        if (BeastControlPause.render(object, object2)) {
            return true;
        }
        if (BeastUltimateSpecialBeamCannon.renderOrStart(object, object2)) {
            return true;
        }
        if (BeastUltimateHitKill.renderOrStart(object, object2)) {
            return true;
        }
        if (BeastReaction.renderFirst(object, object2)) {
            return true;
        }
        return BeastFlight.renderBoss(object, object2) || BeastGroundMedium.renderOrLight(object, object2);
    }

    static {
        face = 1;
        ATTACK_RANDOM = new Random();
        IMAGES = new Object[9][];
    }

    public static synchronized boolean groundedForLanding(Object object) {
        return BeastFlight.grounded(object);
    }

    public static synchronized int groundBelowForLanding(int n2, int n3) {
        return BeastFlight.groundBelow(n2, n3);
    }

    public static synchronized boolean clearForLanding(int n2, int n3) {
        return BeastFlight.clear(n2, n3);
    }

    public static synchronized boolean groundedAtForLanding(int n2, int n3) {
        for (int i = 1; i <= 8; ++i) {
            if (!(BeastFlight.solid(n2, n3 + i) || BeastFlight.solid(n2 - 5, n3 + i) && BeastFlight.solid(n2 + 5, n3 + i))) {
                continue;
            }
            return true;
        }
        return false;
    }

    public static synchronized int xForLanding(Object object) {
        return BeastFlight.get(object, "p");
    }

    public static synchronized int yForLanding(Object object) {
        return BeastFlight.get(object, "q");
    }

    public static synchronized void putForLanding(Object object, int n2, int n3) {
        BeastFlight.put(object, n2, n3);
    }

    public static synchronized void descendForLanding(Object object, int n2) {
        owner = object;
        safeGround = n2;
        obstacle = false;
        long l2 = System.currentTimeMillis();
        BeastFlight.enter(5, l2);
        lastTick = l2;
    }

    public static synchronized void landForLanding(Object object) {
        owner = object;
        long l2 = System.currentTimeMillis();
        BeastFlight.enter(6, l2);
        lastTick = l2;
    }

    private static void gainOnSuccessfulAirLight() {
        if (airAttackMove == 0) {
            BeastKiEnergy.gain(25);
        }
    }
}

