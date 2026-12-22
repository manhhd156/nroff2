/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ba;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import java.util.Random;
import javax.microedition.lcdui.Image;
import patch.BrolyZChase215;
import patch.BrolyZDamage215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZLight215;
import patch.DH23Access;

public final class BrolyZLariatExpress215 {
    private static final int MAP = 215;
    private static final int REQUIRED_LIGHTS = 14;
    private static final long COOLDOWN_MS = 40000L;
    private static final int REQUIRED_KI = 100;
    private static final int COST_KI = 100;
    private static final int TELE = 0;
    private static final int V1 = 1;
    private static final int PT1 = 2;
    private static final int PT2 = 3;
    private static final int PT3 = 4;
    private static final int FINAL = 5;
    private static final int MIN_X = 55;
    private static final int MAX_X = 1865;
    private static final int TAKEOFF_GAP = 100;
    private static final int TELE_GAP = 150;
    private static final int START_GAP = 210;
    private static final int V1_SPEED = 650;
    private static final int V2_SPEED = 560;
    private static final int V2_MISS_TRAVEL = 240;
    private static final int V2_HELD_TRAVEL = 270;
    private static final int AIR_DROP_SPEED = 480;
    private static final long LAUNCH_MS = 320L;
    private static final int[] TELE_OX = new int[]{24, 24, 22, 17};
    private static final int[] TELE_OY = new int[]{68, 68, 57, 58};
    private static final int[][] OX = new int[][]{TELE_OX, {20, 20, 18, 19, 62, 61, 61, 62, 61, 61, 62, 76, 76}, {20, 20}, {18, 19}, {62, 61, 61, 62, 61, 61}, {61, 60, 61, 71, 76, 18, 28}};
    private static final int[][] OY = new int[][]{TELE_OY, {70, 70, 70, 66, 73, 76, 70, 73, 76, 70, 73, 69, 70}, {70, 70}, {70, 66}, {73, 76, 70, 73, 76, 70}, {76, 77, 84, 86, 93, 93, 69}};
    private static final String[] NAMES = new String[]{"Tele", "Variation1", "Pt1", "Pt2", "Pt3", "Final"};
    private static final Image[][] IMAGES = new Image[][]{new Image[4], new Image[13], new Image[2], new Image[2], new Image[6], new Image[7]};
    private static final int DUST = 0;
    private static final int V1_END = 1;
    private static final int GROUND_BURST = 2;
    private static final int ROCKS = 3;
    private static final int IMPACT = 4;
    private static final int MISS_BURST = 5;
    private static final String[] FX_NAMES = new String[]{"Animation3", "Animation5", "Animation14", "Rochas", "Impacto", "Extreme"};
    private static final int[] FX_FPS = new int[]{24, 20, 17, 18, 15, 12};
    private static final int[][] FX_OX = new int[][]{{27, 28, 50, 57, 65, 70, 71, 72, 74, 68, 76, 80, 87, 91, 97, 103, 108, 118, 122, 127}, {1, 0, 0, 1, 0, -1, -2, -3, -5, -10}, {20, 22, 22, 23, 33, 33, 34, 34, 35, 25, 25, 22, 18, 19, 16, 17, 16, 15}, {20, 21, 18, 19, 17, 19, 22, 24, 27, 24, 25, 21, 18, 18, 15, 13, 34, 34}, {53, 57, 66, 69, 74, 77}, {65, 78, 67}};
    private static final int[][] FX_OY = new int[][]{{11, 11, 17, 24, 37, 45, 45, 47, 50, 19, 13, 13, 14, 14, 12, 12, 8, 8, 4, 4}, {7, 10, 11, 26, 29, 31, 7, 7, 5, 4}, {25, 41, 58, 61, 61, 64, 69, 72, 74, 70, 70, 46, 41, 43, 46, 48, 48, 45}, {7, 16, 19, 26, 33, 43, 50, 50, 53, 53, 48, 44, 40, 37, 35, 33, 72, 72}, {45, 49, 51, 54, 56, 58}, {52, 58, 69}};
    private static final Image[][] FX_IMAGES = new Image[][]{new Image[20], new Image[10], new Image[18], new Image[18], new Image[6], new Image[3]};
    private static final int[] WIND_OX = new int[]{127, 87, 107};
    private static final int[] WIND_OY = new int[]{27, 27, 27};
    private static final Image[] WIND = new Image[3];
    private static final int FX_SLOTS = 14;
    private static final int[] fxType = new int[14];
    private static final int[] fxX = new int[14];
    private static final int[] fxY = new int[14];
    private static final int[] fxFace = new int[14];
    private static final long[] fxAt = new long[14];
    private static int fxCursor;
    private static final Random RANDOM;
    private static c_0 owner;
    private static c_0 victim;
    private static boolean active;
    private static boolean airborne;
    private static int selectedVariant;
    private static int forcedVariant;
    private static int phase;
    private static int frame;
    private static int direction;
    private static int bossX;
    private static int bossY;
    private static int teleX;
    private static int travelled;
    private static int carried;
    private static long nextFrameAt;
    private static long lastMotionAt;
    private static long frameStartedAt;
    private static long readyAt;
    private static int consumedGroundLights;
    private static int consumedAirLights;
    private static long motionRemainder;
    private static long dropRemainder;
    private static long rushStartAt;
    private static long windStartAt;
    private static boolean damaged;
    private static boolean captured;
    private static long previousStun;
    private static Field anchorX;
    private static Field anchorY;
    private static Field stunUntil;
    private static long launchAt;
    private static int launchX;
    private static int launchY;
    private static int launchTargetX;
    private static int landingY;
    private static long finisherAt;
    private static int finisherX;
    private static int finisherY;

    private BrolyZLariatExpress215() {
    }

    public static int requiredLightsForTest() {
        return 14;
    }

    public static long cooldownForTest() {
        return 40000L;
    }

    public static synchronized int variantForTest() {
        return selectedVariant;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized boolean caughtForTest() {
        return captured;
    }

    public static synchronized int travelledForTest() {
        return travelled;
    }

    public static synchronized void forceVariantForTest(int n2) {
        forcedVariant = n2 == 1 || n2 == 2 ? n2 : 0;
    }

    private static int clamp(int n2) {
        return Math.max(55, Math.min(1865, n2));
    }

    private static Field getField(String string, Class<?> clazz) {
        try {
            Field field = c_0.class.getDeclaredField(string);
            if (field.getType() != clazz) {
                return null;
            }
            field.setAccessible(true);
            return field;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void place(c_0 c_02, int n2, int n3) {
        if (c_02 == null) {
            return;
        }
        n2 = BrolyZLariatExpress215.clamp(n2);
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        if (anchorX == null) {
            anchorX = BrolyZLariatExpress215.getField("g", Integer.TYPE);
        }
        if (anchorY == null) {
            anchorY = BrolyZLariatExpress215.getField("h", Integer.TYPE);
        }
        try {
            if (anchorX != null) {
                anchorX.setInt(c_02, n2);
            }
            if (anchorY != null) {
                anchorY.setInt(c_02, n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void moveBoss(int n2, int n3) {
        bossX = BrolyZLariatExpress215.clamp(n2);
        bossY = n3;
        if (owner == null) {
            return;
        }
        if (airborne) {
            BrolyZChase215.setAerialAttackFeet(owner, bossX, bossY);
        } else {
            BrolyZChase215.setAttackFeetX(owner, bossX);
            DH23Access.setY(owner, bossY);
        }
        BrolyZChase215.setSpecialFacing(owner, direction);
    }

    private static void stun(long l2) {
        if (victim == null || !DH23Access.alive(victim)) {
            return;
        }
        try {
            victim.blackRoseSpecialStunPulse();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (stunUntil == null) {
            stunUntil = BrolyZLariatExpress215.getField("blackRoseStunUntil", Long.TYPE);
        }
        try {
            if (stunUntil != null) {
                stunUntil.setLong(victim, Math.max(stunUntil.getLong(victim), l2 + 240L));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void release(long l2) {
        if (victim != null) {
            try {
                if (stunUntil != null) {
                    stunUntil.setLong(victim, Math.max(l2, previousStun));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        victim = null;
        captured = false;
        previousStun = 0L;
        launchAt = 0L;
        finisherAt = 0L;
    }

    private static void safeRelease(long l2) {
        if (victim != null && DH23Access.alive(victim)) {
            int n2 = DH23Access.x(victim);
            int n3 = BrolyZChase215.floorBelowAerialAttack(n2, DH23Access.ypos(victim));
            if (n3 < DH23Access.ypos(victim)) {
                n3 = DH23Access.ypos(victim);
            }
            BrolyZLariatExpress215.place(victim, n2, n3);
        }
        BrolyZLariatExpress215.release(l2);
    }

    public static synchronized void reset() {
        BrolyZLariatExpress215.safeRelease(System.currentTimeMillis());
        if (active && airborne && owner != null) {
            BrolyZChase215.resumeDescentAfterSpecial(owner, System.currentTimeMillis());
        }
        owner = null;
        active = false;
        phase = 0;
        frame = 0;
        consumedAirLights = 0;
        consumedGroundLights = 0;
        readyAt = 0L;
        nextFrameAt = 0L;
        carried = 0;
        travelled = 0;
        damaged = false;
        for (int i = 0; i < 14; ++i) {
            BrolyZLariatExpress215.fxAt[i] = 0L;
        }
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return active && c_02 != null && c_02 == owner && ba.pU == 215;
    }

    public static synchronized boolean readyFor(c_0 c_02, c_0 c_03, int n2, long l2, boolean bl2, int n3) {
        int n4;
        if (ba.pU != 215 || c_02 == null || c_03 == null || active) {
            return false;
        }
        if (!DH23Access.alive(c_02) || !DH23Access.alive(c_03) || l2 < readyAt) {
            return false;
        }
        if (BrolyZKiEnergy215.currentKi() < 100) {
            return false;
        }
        int n5 = bl2 ? BrolyZLight215.completedAirLightsForMedium() : n2;
        int n6 = n4 = bl2 ? consumedAirLights : consumedGroundLights;
        if (n5 < n4) {
            if (bl2) {
                consumedAirLights = n5;
            } else {
                consumedGroundLights = n5;
            }
            n4 = n5;
        }
        return n5 >= n4 + 14 && Math.abs(DH23Access.x(c_03) - BrolyZChase215.x(c_02)) <= 210;
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, int n5, boolean bl2) {
        int n6;
        if (!BrolyZLariatExpress215.readyFor(c_02, c_03, n5, l2, bl2, 0)) {
            return false;
        }
        int n7 = DH23Access.x(c_03) - n2;
        if (Math.abs(n7) > 210 || Math.abs(DH23Access.ypos(c_03) - n3) > 68) {
            return false;
        }
        int n8 = forcedVariant == 0 ? (RANDOM.nextBoolean() ? 1 : 2) : (n6 = forcedVariant);
        if (bl2 && n6 == 2 && BrolyZChase215.floorBelowAerialAttack(n2, n3) - n3 > 145) {
            n6 = 1;
        }
        if (!BrolyZKiEnergy215.spend(100)) {
            return false;
        }
        selectedVariant = n6;
        owner = c_02;
        victim = null;
        active = true;
        airborne = bl2;
        bossX = BrolyZLariatExpress215.clamp(n2);
        bossY = n3;
        direction = n7 < 0 ? -1 : (n7 > 0 ? 1 : (n4 < 0 ? -1 : 1));
        carried = 0;
        travelled = 0;
        dropRemainder = 0L;
        motionRemainder = 0L;
        rushStartAt = 0L;
        finisherAt = 0L;
        launchAt = 0L;
        damaged = false;
        captured = false;
        if (bl2) {
            consumedAirLights = BrolyZLight215.completedAirLightsForMedium();
        } else {
            consumedGroundLights = n5;
        }
        readyAt = l2 + 40000L;
        if (Math.abs(n7) < 100) {
            teleX = BrolyZLariatExpress215.clamp(DH23Access.x(c_03) - direction * 150);
            if (Math.abs(teleX - DH23Access.x(c_03)) < 100) {
                direction = -direction;
                teleX = BrolyZLariatExpress215.clamp(DH23Access.x(c_03) - direction * 150);
            }
            BrolyZLariatExpress215.enter(0, l2);
        } else {
            teleX = bossX;
            BrolyZLariatExpress215.enter(n6 == 1 ? 1 : 2, l2);
        }
        BrolyZChase215.setSpecialFacing(owner, direction);
        return true;
    }

    private static long frameMs() {
        int n2 = phase == 0 ? 18 : (phase == 1 ? (frame >= 4 && frame <= 10 ? 22 : 17) : (phase == 4 ? 20 : 15));
        int n3 = phase == 5 && frame == 1 ? 5 : 1;
        return Math.max(1L, ((long)n3 * 1000L + (long)(n2 / 2)) / (long)n2);
    }

    private static void enter(int n2, long l2) {
        phase = n2;
        frame = 0;
        frameStartedAt = l2;
        nextFrameAt = l2 + BrolyZLariatExpress215.frameMs();
        lastMotionAt = l2;
        dropRemainder = 0L;
        motionRemainder = 0L;
        if (n2 == 1 || n2 == 4) {
            rushStartAt = l2;
        }
        if (n2 == 4) {
            windStartAt = l2;
        }
    }

    private static void emit(int n2, int n3, int n4, int n5, long l2) {
        int n6 = fxCursor++ % 14;
        BrolyZLariatExpress215.fxType[n6] = n2;
        BrolyZLariatExpress215.fxX[n6] = n3;
        BrolyZLariatExpress215.fxY[n6] = n4;
        BrolyZLariatExpress215.fxFace[n6] = n5;
        BrolyZLariatExpress215.fxAt[n6] = l2 > 0L ? l2 : 1L;
    }

    private static void beginHit(c_0 c_02, long l2, boolean bl2) {
        if (c_02 == null || victim != null || !DH23Access.alive(c_02)) {
            return;
        }
        victim = c_02;
        previousStun = 0L;
        if (stunUntil == null) {
            stunUntil = BrolyZLariatExpress215.getField("blackRoseStunUntil", Long.TYPE);
        }
        try {
            if (stunUntil != null) {
                previousStun = stunUntil.getLong(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (bl2) {
            captured = true;
            carried = 0;
            BrolyZLariatExpress215.holdVictim(l2);
        } else {
            BrolyZDamage215.lariat(c_02);
            damaged = true;
            launchAt = l2;
            launchX = DH23Access.x(c_02);
            launchY = DH23Access.ypos(c_02);
            launchTargetX = BrolyZLariatExpress215.clamp(launchX + direction * 100);
            landingY = BrolyZChase215.floorBelowAerialAttack(launchTargetX, launchY);
            BrolyZLariatExpress215.emit(4, launchX, launchY - 25, direction, l2);
        }
        BrolyZLariatExpress215.stun(l2);
    }

    private static boolean overlaps(c_0 c_02, int n2, int n3, boolean bl2) {
        if (c_02 == null || !DH23Access.alive(c_02)) {
            return false;
        }
        int n4 = (DH23Access.x(c_02) - n2) * direction;
        int n5 = DH23Access.ypos(c_02) - n3;
        return n4 >= -12 && n4 <= (bl2 ? 42 : 48) && Math.abs(n5) <= (bl2 ? 42 : 48);
    }

    private static void sweep(int n2, int n3, c_0 c_02, long l2, boolean bl2) {
        if (victim != null || c_02 == null) {
            return;
        }
        int n4 = Math.abs(n3 - n2);
        for (int i = 0; i <= n4; i += 8) {
            int n5 = n2 + direction * i;
            if (!BrolyZLariatExpress215.overlaps(c_02, n5, bossY, bl2)) continue;
            BrolyZLariatExpress215.beginHit(c_02, l2, bl2);
            return;
        }
        if (BrolyZLariatExpress215.overlaps(c_02, n3, bossY, bl2)) {
            BrolyZLariatExpress215.beginHit(c_02, l2, bl2);
        }
    }

    private static void holdVictim(long l2) {
        if (victim == null || !DH23Access.alive(victim)) {
            return;
        }
        BrolyZLariatExpress215.place(victim, BrolyZLariatExpress215.clamp(bossX + direction * 33), bossY - 24);
        BrolyZLariatExpress215.stun(l2);
    }

    private static int step(long l2, int n2) {
        int n3 = (int)((motionRemainder += Math.max(0L, Math.min(90L, l2)) * (long)n2) / 1000L);
        motionRemainder %= 1000L;
        return n3;
    }

    private static void descend(long l2) {
        if (!airborne || !captured) {
            return;
        }
        int n2 = BrolyZChase215.floorBelowAerialAttack(bossX, bossY);
        int n3 = (int)((dropRemainder += Math.max(0L, Math.min(90L, l2)) * 480L) / 1000L);
        dropRemainder %= 1000L;
        if (n3 > 0) {
            BrolyZLariatExpress215.moveBoss(bossX, Math.min(n2, bossY + n3));
        }
    }

    private static void knockback(long l2) {
        if (victim == null || launchAt <= 0L || selectedVariant != 1) {
            return;
        }
        double d2 = Math.max(0.0, Math.min(1.0, (double)(l2 - launchAt) / 320.0));
        int n2 = launchX + (int)Math.round((double)(launchTargetX - launchX) * d2);
        int n3 = (int)Math.round((double)launchY + (double)(landingY - launchY) * d2 - 88.0 * d2 * (1.0 - d2));
        BrolyZLariatExpress215.place(victim, n2, n3);
        if (d2 >= 1.0) {
            BrolyZLariatExpress215.release(l2);
        } else {
            BrolyZLariatExpress215.stun(l2);
        }
    }

    private static void finalHold(long l2) {
        if (victim == null || selectedVariant != 2) {
            return;
        }
        if (finisherAt <= 0L) {
            BrolyZLariatExpress215.holdVictim(l2);
            return;
        }
        double d2 = Math.max(0.0, Math.min(1.0, (double)(l2 - finisherAt) / 310.0));
        int n2 = finisherX + direction * (int)Math.round(52.0 * d2);
        int n3 = (int)Math.round((double)finisherY + (double)(BrolyZChase215.floorBelowAerialAttack(n2, finisherY) - finisherY) * d2);
        BrolyZLariatExpress215.place(victim, n2, n3);
        BrolyZLariatExpress215.stun(l2);
    }

    private static void impact(long l2) {
        if (!captured || victim == null || damaged) {
            return;
        }
        damaged = true;
        finisherAt = l2;
        finisherX = BrolyZLariatExpress215.clamp(bossX + direction * 38);
        finisherY = bossY - 24;
        int n2 = BrolyZChase215.floorBelowAerialAttack(finisherX, bossY);
        BrolyZDamage215.lariat(victim);
        BrolyZLariatExpress215.emit(2, finisherX, n2, direction, l2);
        BrolyZLariatExpress215.emit(3, BrolyZLariatExpress215.clamp(finisherX - 32), n2, -1, l2);
        BrolyZLariatExpress215.emit(3, BrolyZLariatExpress215.clamp(finisherX + 32), n2, 1, l2);
        BrolyZLariatExpress215.emit(4, finisherX, bossY - 36, direction, l2);
        BrolyZLariatExpress215.stun(l2);
    }

    private static void finish(long l2) {
        if (victim != null) {
            BrolyZLariatExpress215.safeRelease(l2);
        }
        if (owner != null && airborne) {
            if (selectedVariant == 2 && damaged) {
                int n2 = BrolyZChase215.floorBelowAerialAttack(bossX, bossY);
                BrolyZChase215.setAerialAttackFeet(owner, bossX, n2);
                BrolyZChase215.endAerialAttackOnGround(owner, l2);
            } else {
                BrolyZChase215.resumeDescentAfterSpecial(owner, l2);
            }
        }
        owner = null;
        active = false;
    }

    private static void motion(c_0 c_02, long l2) {
        long l3 = l2 - lastMotionAt;
        if (l3 < 0L) {
            l3 = 0L;
        }
        lastMotionAt = l2;
        if (phase == 1 && frame >= 4 && frame <= 10) {
            int n2 = bossX;
            int n3 = BrolyZLariatExpress215.clamp(n2 + direction * BrolyZLariatExpress215.step(l3, 650));
            BrolyZLariatExpress215.sweep(n2, n3, c_02, l2, false);
            BrolyZLariatExpress215.moveBoss(n3, bossY);
        } else if (phase == 4) {
            int n4 = bossX;
            int n5 = BrolyZLariatExpress215.clamp(n4 + direction * BrolyZLariatExpress215.step(l3, 560));
            int n6 = Math.abs(n5 - n4);
            if (!captured) {
                BrolyZLariatExpress215.sweep(n4, n5, c_02, l2, true);
            }
            BrolyZLariatExpress215.moveBoss(n5, bossY);
            travelled += n6;
            if (captured) {
                carried += n6;
                BrolyZLariatExpress215.descend(l3);
                BrolyZLariatExpress215.holdVictim(l2);
            }
            if (captured && carried >= 270 || n5 == 55 || n5 == 1865) {
                if (captured) {
                    BrolyZLariatExpress215.enter(5, l2);
                } else {
                    BrolyZLariatExpress215.emit(5, bossX, bossY - 33, direction, l2);
                    BrolyZLariatExpress215.finish(l2);
                }
            } else if (!captured && travelled >= 240) {
                BrolyZLariatExpress215.finish(l2);
            }
        }
    }

    public static synchronized boolean tickActive(c_0 c_02, c_0 c_03, long l2) {
        if (!BrolyZLariatExpress215.activeFor(c_02)) {
            return false;
        }
        if (!DH23Access.alive(c_02) || ba.pU != 215) {
            BrolyZLariatExpress215.finish(l2);
            return false;
        }
        if (victim != null && !DH23Access.alive(victim)) {
            BrolyZLariatExpress215.release(l2);
        }
        int n2 = 0;
        while (active && l2 >= nextFrameAt && n2++ < 40) {
            long l3 = nextFrameAt;
            ++frame;
            frameStartedAt = l3;
            if (phase == 0) {
                if (frame == 2) {
                    int n3 = airborne ? bossY : BrolyZChase215.groundAt(teleX, bossY);
                    BrolyZLariatExpress215.moveBoss(teleX, n3);
                }
                if (frame >= 4) {
                    BrolyZLariatExpress215.enter(selectedVariant == 1 ? 1 : 2, l3);
                    continue;
                }
            } else if (phase == 1) {
                if (frame == 4) {
                    lastMotionAt = l3;
                }
                if (frame == 11) {
                    BrolyZLariatExpress215.emit(1, bossX + direction * 30, bossY - 39, direction, l3);
                }
                if (frame >= IMAGES[1].length) {
                    if (victim != null && launchAt > 0L && l3 - launchAt < 320L) {
                        frame = IMAGES[1].length - 1;
                        nextFrameAt = l3 + 35L;
                        continue;
                    }
                    BrolyZLariatExpress215.finish(l3);
                    break;
                }
            } else {
                if (phase == 2 && frame >= IMAGES[2].length) {
                    BrolyZLariatExpress215.enter(3, l3);
                    continue;
                }
                if (phase == 3 && frame >= IMAGES[3].length) {
                    BrolyZLariatExpress215.enter(4, l3);
                    continue;
                }
                if (phase == 4) {
                    frame %= IMAGES[4].length;
                } else if (phase == 5) {
                    if (frame == 1) {
                        BrolyZLariatExpress215.impact(l3);
                    }
                    if (frame == 2 && victim != null) {
                        if (finisherAt > 0L) {
                            BrolyZLariatExpress215.finalHold(finisherAt + 310L);
                        }
                        BrolyZLariatExpress215.release(l3);
                    }
                    if (frame >= IMAGES[5].length) {
                        BrolyZLariatExpress215.finish(l3);
                        break;
                    }
                }
            }
            nextFrameAt = l3 + BrolyZLariatExpress215.frameMs();
        }
        if (!active) {
            return false;
        }
        BrolyZLariatExpress215.motion(c_03, l2);
        if (selectedVariant == 1) {
            BrolyZLariatExpress215.knockback(l2);
        } else if (phase == 4 && captured) {
            BrolyZLariatExpress215.holdVictim(l2);
        } else if (phase == 5 && victim != null) {
            BrolyZLariatExpress215.finalHold(l2);
        }
        return active;
    }

    private static String path(String string, int n2) {
        return "/brolyz215/lariat/" + string + "/frame_" + (n2 < 10 ? "00" : "0") + n2 + ".png";
    }

    private static Image image(Image[] imageArray, String string, int n2) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            try {
                String string2 = "Tele".equals(string) ? "/brolyz215/erasercannon/Tele/frame_" + (n2 < 10 ? "00" : "0") + n2 + ".png" : BrolyZLariatExpress215.path(string, n2);
                imageArray[n2] = Image.createImage((String)string2);
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return imageArray[n2];
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6) {
        if (q_02 == null || image == null) {
            return;
        }
        try {
            if (n6 < 0) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n2 - image.getWidth() + n4, n3 - n5, 20);
            } else {
                q_02.a(image, n2 - n4, n3 - n5, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        if (q_02 == null || !BrolyZLariatExpress215.activeFor(c_02)) {
            return false;
        }
        if (frame < 0 || frame >= IMAGES[phase].length) {
            return true;
        }
        BrolyZLariatExpress215.draw(q_02, BrolyZLariatExpress215.image(IMAGES[phase], NAMES[phase], frame), bossX, bossY, OX[phase][frame], OY[phase][frame], direction);
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02) {
        int n2;
        int n3;
        boolean bl2;
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        long l2 = System.currentTimeMillis();
        boolean bl3 = bl2 = active && (phase == 1 && frame >= 4 && frame <= 10 || phase == 4);
        if (bl2) {
            n3 = BrolyZChase215.floorBelowAerialAttack(bossX, bossY);
            if (n3 < bossY) {
                n3 = bossY;
            }
            if (n3 - bossY <= 95) {
                int n4 = (int)(Math.max(0L, l2 - rushStartAt) * (long)FX_FPS[0] / 1000L);
                for (int i = 2; i >= 0; --i) {
                    n2 = (n4 + i * 6) % FX_IMAGES[0].length;
                    Image image = BrolyZLariatExpress215.image(FX_IMAGES[0], FX_NAMES[0], n2);
                    if (image == null) continue;
                    int n5 = Math.min(FX_OX[0][n2], image.getWidth());
                    BrolyZLariatExpress215.draw(q_02, image, bossX - direction * (10 + i * 15), n3, n5, FX_OY[0][n2], direction);
                }
            }
        }
        if (active && phase == 4) {
            n3 = (int)((l2 - windStartAt) * 15L / 1000L) % 3;
            if (n3 < 0) {
                n3 += 3;
            }
            BrolyZLariatExpress215.draw(q_02, BrolyZLariatExpress215.image(WIND, "QuebraVento4", n3), bossX - direction * 14, bossY - 8, WIND_OX[n3], WIND_OY[n3], direction);
        }
        for (n3 = 0; n3 < 14; ++n3) {
            int n6;
            long l3 = fxAt[n3];
            if (l3 <= 0L || l3 > l2 || (n6 = (int)((l2 - l3) * (long)FX_FPS[n2 = fxType[n3]] / 1000L)) < 0 || n6 >= FX_IMAGES[n2].length) continue;
            BrolyZLariatExpress215.draw(q_02, BrolyZLariatExpress215.image(FX_IMAGES[n2], FX_NAMES[n2], n6), fxX[n3], fxY[n3], FX_OX[n2][n6], FX_OY[n2][n6], fxFace[n3]);
        }
    }

    static {
        RANDOM = new Random();
    }
}

