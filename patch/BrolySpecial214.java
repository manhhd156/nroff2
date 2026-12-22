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
import patch.BrolyBattleStats395;
import patch.BrolyFlight214;
import patch.BrolyHeavy214;
import patch.BrolyHeavyVictim214;
import patch.BrolyKiCharge214;
import patch.BrolyKiEnergy214;
import patch.BrolyKnockback214;
import patch.BrolyLight214;
import patch.BrolyMedium214;
import patch.DH23Access;

public final class BrolySpecial214 {
    private static final int MAP = 214;
    private static final int OFF = -1;
    private static final int TELE = 0;
    private static final int GROUND = 1;
    private static final int AIR = 2;
    private static final int CROUCH_PREP = 3;
    private static final int CROUCH_FINAL = 4;
    private static final int AIR_DESCEND = 5;
    private static final int ERASER = 6;
    private static final int TELE_DISTANCE = 100;
    private static final int AIR_HORIZONTAL_GAP = 80;
    private static final int AIR_HEIGHT = 60;
    private static final int GROUND_BULLET_SPEED = 780;
    private static final int AIR_BULLET_SPEED = 1400;
    private static final int LIGHTS_PER_SPECIAL = 10;
    private static final int LIGHTS_PER_ERASER = 18;
    private static final long COOLDOWN_MS = 15000L;
    private static final long ERASER_COOLDOWN_MS = 25000L;
    private static final int ERASER_DISTANCE = 150;
    private static final int ERASER_SPEED = 1300;
    private static final long TELE_FRAME_MS = 56L;
    private static final long DESCEND_MS = 250L;
    private static final long NATIVE_TEST_DAMAGE = 1L;
    private static final int[] FPS = new int[]{18, 20, 20, 19, 20, 0, 17};
    private static final int[] COUNTS = new int[]{4, 8, 5, 5, 9, 0, 8};
    private static final String[] NAMES = new String[]{"Teletransporte_Chao", "Special", "Special_Aereo", "Special_Agachado_Pt1", "Special_Agachado_Final", "", "Special_EraserBlow"};
    private static final int[][] PIVOT_X = new int[][]{{21, 21, 15, 10}, {33, 39, 21, 21, 34, 40, 29, 29}, {27, 28, 18, 18, 18}, {24, 31, 58, 50, 52}, {20, 20, 20, 20, 20, 20, 20, 20, 20}, new int[0], {29, 38, 69, 59, 68, 29, 30, 30}};
    private static final int[][] PIVOT_Y = new int[][]{{68, 69, 63, 60}, {57, 57, 50, 50, 54, 54, 57, 56}, {67, 61, 49, 49, 49}, {58, 62, 63, 67, 62}, {89, 90, 91, 88, 90, 87, 92, 110, 114}, new int[0], {56, 56, 73, 74, 65, 70, 70, 62}};
    private static final Image[][] FRAMES = new Image[7][];
    private static final Image[] ERASER_BULLET = new Image[2];
    private static final Image[] ERASER_IMPACT = new Image[12];
    private static final int[] ERASER_BULLET_PIVOT_X = new int[]{16, 23};
    private static final int[] ERASER_BULLET_PIVOT_Y = new int[]{21, 21};
    private static final int[] ERASER_IMPACT_PIVOT_X = new int[]{45, 63, 71, 72, 74, 72, 74, 57, 35, 35, 33, 35};
    private static final int[] ERASER_IMPACT_PIVOT_Y = new int[]{46, 75, 90, 93, 92, 92, 45, 44, 45, 43, 43, 44};
    private static final String[] EFFECT_NAMES = new String[]{"t353_VerdeClaro", "t295_VerdeClaro", "t322_Animation3", "t296_BrolyDbs", "t331_Explosao14_Inimigo", "t324_Default", "t344_Default"};
    private static final int[] EFFECT_FPS = new int[]{18, 12, 24, 12, 17, 18, 15};
    private static final int[] EFFECT_COUNTS = new int[]{3, 2, 20, 2, 7, 12, 5};
    private static final Image[][] EFFECT_FRAMES = new Image[7][];
    private static final Random RANDOM = new Random();
    private static c_0 owner;
    private static int mode;
    private static int kind;
    private static int face;
    private static int frame;
    private static int startX;
    private static int startY;
    private static int teleX;
    private static int teleY;
    private static long beganAt;
    private static long cooldownUntil;
    private static int lightsAtLastSpecial;
    private static long eraserCooldownUntil;
    private static int lightsAtLastEraser;
    private static boolean eraserShot;
    private static boolean eraserBulletPresent;
    private static int eraserBulletDirection;
    private static double eraserBulletX;
    private static double eraserBulletY;
    private static long eraserBulletBorn;
    private static long eraserBulletLast;
    private static long eraserImpactStarted;
    private static int eraserImpactX;
    private static int eraserImpactY;
    private static boolean firstHit;
    private static boolean secondHit;
    private static boolean projectileLaunched;
    private static boolean projectilePresent;
    private static double bulletX;
    private static double bulletY;
    private static double bulletVX;
    private static double bulletVY;
    private static long bulletLastAt;
    private static long bulletBornAt;
    private static final int MAX_GROUND_BULLETS = 4;
    private static final boolean[] GROUND_ACTIVE;
    private static final double[] GROUND_X;
    private static final double[] GROUND_Y;
    private static final int[] GROUND_DIRECTION;
    private static final long[] GROUND_BORN;
    private static final long[] GROUND_LAST;
    private static int groundCursor;
    private static final int[] FX_TYPES;
    private static final int[] FX_X;
    private static final int[] FX_Y;
    private static final long[] FX_STARTED;
    private static int fxCursor;
    private static Field anchorX;
    private static Field anchorY;

    private BrolySpecial214() {
    }

    public static synchronized void reset() {
        int n2;
        owner = null;
        mode = -1;
        kind = -1;
        frame = 0;
        face = 1;
        beganAt = 0L;
        cooldownUntil = 0L;
        lightsAtLastSpecial = 0;
        eraserCooldownUntil = 0L;
        lightsAtLastEraser = 0;
        eraserBulletPresent = false;
        eraserShot = false;
        eraserBulletLast = 0L;
        eraserBulletBorn = 0L;
        eraserImpactStarted = 0L;
        secondHit = false;
        firstHit = false;
        projectilePresent = false;
        projectileLaunched = false;
        for (n2 = 0; n2 < 4; ++n2) {
            BrolySpecial214.GROUND_ACTIVE[n2] = false;
        }
        groundCursor = 0;
        fxCursor = 0;
        for (n2 = 0; n2 < FX_STARTED.length; ++n2) {
            BrolySpecial214.FX_STARTED[n2] = 0L;
        }
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && owner == c_02 && mode != -1;
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    private static int frameAt(int n2, long l2) {
        if (n2 == 0) {
            return (int)Math.min(3L, l2 / 56L);
        }
        if (n2 == 5) {
            return 4;
        }
        return Math.min(COUNTS[n2] - 1, (int)(Math.max(0L, l2) * (long)FPS[n2] / 1000L));
    }

    private static long duration(int n2) {
        if (n2 == 0) {
            return 224L;
        }
        if (n2 == 5) {
            return 250L;
        }
        return ((long)COUNTS[n2] * 1000L + (long)FPS[n2] - 1L) / (long)FPS[n2];
    }

    private static void syncNativePosition(c_0 c_02, int n2, int n3) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        try {
            if (anchorX == null || anchorY == null) {
                for (Field field : c_0.class.getDeclaredFields()) {
                    if (field.getType() != Integer.TYPE) continue;
                    if (field.getName().equals("g")) {
                        field.setAccessible(true);
                        anchorX = field;
                        continue;
                    }
                    if (!field.getName().equals("h")) continue;
                    field.setAccessible(true);
                    anchorY = field;
                }
            }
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

    private static int clamp(int n2, int n3, int n4) {
        return Math.max(n3, Math.min(Math.max(n3, n4), n2));
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2, int n2) {
        owner = c_02;
        kind = RANDOM.nextInt(3);
        mode = 0;
        frame = 0;
        beganAt = l2;
        startX = DH23Access.x(c_02);
        startY = DH23Access.ypos(c_02);
        int n3 = DH23Access.x(c_03) - startX;
        face = n3 == 0 ? (n2 < 0 ? -1 : 1) : (n3 < 0 ? -1 : 1);
        teleX = BrolySpecial214.clamp(startX - face * (kind == 1 ? 80 : 100), 40, ba.pM - 40);
        teleY = kind == 1 ? BrolySpecial214.clamp(startY - 60, 70, ba.pN - 70) : startY;
        secondHit = false;
        firstHit = false;
    }

    private static void beginEraser(c_0 c_02, c_0 c_03, long l2, int n2) {
        owner = c_02;
        kind = 3;
        mode = 0;
        frame = 0;
        beganAt = l2;
        startX = DH23Access.x(c_02);
        startY = DH23Access.ypos(c_02);
        int n3 = DH23Access.x(c_03) - startX;
        face = n3 == 0 ? (n2 < 0 ? -1 : 1) : (n3 < 0 ? -1 : 1);
        teleX = BrolySpecial214.clamp(startX - face * 150, 40, ba.pM - 40);
        teleY = startY;
        eraserShot = false;
    }

    private static void enter(int n2, long l2) {
        mode = n2;
        beganAt = l2;
        frame = 0;
    }

    private static void beginAttack(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        if (!BrolyKiEnergy214.spend(kind == 0 ? 50 : 100)) {
            BrolySpecial214.end(l2);
            return;
        }
        if (c_03 != null && (n2 = DH23Access.x(c_03) - DH23Access.x(c_02)) != 0) {
            int n3 = face = n2 < 0 ? -1 : 1;
        }
        BrolySpecial214.enter(kind == 0 ? 1 : (kind == 1 ? 2 : (kind == 2 ? 3 : 6)), l2);
        if (mode == 2) {
            bulletX = (double)DH23Access.x(c_02) - 2.0;
            bulletY = (double)DH23Access.ypos(c_02) - 93.0;
            bulletBornAt = l2;
            bulletLastAt = l2;
            projectileLaunched = false;
            projectilePresent = true;
        }
    }

    private static void emit(int n2, int n3, int n4, long l2) {
        int n5 = fxCursor++ % FX_STARTED.length;
        BrolySpecial214.FX_TYPES[n5] = n2;
        BrolySpecial214.FX_X[n5] = n3;
        BrolySpecial214.FX_Y[n5] = n4;
        BrolySpecial214.FX_STARTED[n5] = l2;
    }

    private static boolean inFront(c_0 c_02, c_0 c_03, int n2, int n3) {
        if (!BrolySpecial214.alive(c_03)) {
            return false;
        }
        int n4 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n5 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        return n4 * face >= -12 && Math.abs(n4) <= n2 && Math.abs(n5) <= n3;
    }

    private static void groundStrike(c_0 c_02, c_0 c_03, long l2, boolean bl2) {
        int n2 = DH23Access.x(c_02) + face * (bl2 ? 22 : 23);
        int n3 = DH23Access.ypos(c_02) - (bl2 ? 27 : 20);
        BrolySpecial214.emit(0, n2, n3, l2);
        int n4 = groundCursor++ % 4;
        BrolySpecial214.GROUND_ACTIVE[n4] = true;
        BrolySpecial214.GROUND_X[n4] = n2;
        BrolySpecial214.GROUND_Y[n4] = n3;
        BrolySpecial214.GROUND_DIRECTION[n4] = face;
        BrolySpecial214.GROUND_BORN[n4] = l2;
        BrolySpecial214.GROUND_LAST[n4] = l2;
        BrolySpecial214.emit(2, DH23Access.x(c_02) + face * 24, DH23Access.ypos(c_02), l2);
    }

    private static void crouchStrike(c_0 c_02, c_0 c_03, long l2) {
        if (!BrolySpecial214.inFront(c_02, c_03, 400, 95)) {
            return;
        }
        BrolyBattleStats395.special(c_03, 1L);
        BrolySpecial214.emit(0, DH23Access.x(c_03), DH23Access.ypos(c_03) - 35, l2);
    }

    private static void shoot(c_0 c_02, long l2) {
        double d2;
        double d3;
        if (!projectilePresent || projectileLaunched) {
            return;
        }
        projectileLaunched = true;
        double d4 = c_02 == null ? bulletX + (double)face * 250.0 : (double)DH23Access.x(c_02);
        double d5 = d4 - bulletX;
        double d6 = Math.sqrt(d5 * d5 + (d3 = (d2 = c_02 == null ? bulletY + 200.0 : (double)DH23Access.ypos(c_02) - 20.0) - bulletY) * d3);
        if (d6 < 1.0) {
            d5 = (double)face * 0.6;
            d3 = 0.8;
            d6 = 1.0;
        }
        bulletVX = d5 / d6 * 1400.0;
        bulletVY = d3 / d6 * 1400.0;
        bulletLastAt = l2;
    }

    private static void impact(long l2, boolean bl2, int n2) {
        projectilePresent = false;
        int n3 = (int)Math.round(bulletX);
        BrolySpecial214.emit(4, n3, n2, l2);
        if (bl2) {
            BrolySpecial214.emit(5, n3, n2, l2);
        }
    }

    private static void end(long l2) {
        if (kind == 3) {
            eraserCooldownUntil = l2 + 25000L;
            lightsAtLastEraser = BrolyLight214.completedCountForTest();
        } else {
            cooldownUntil = l2 + 15000L;
            lightsAtLastSpecial = BrolyLight214.completedCountForTest();
        }
        mode = -1;
        kind = -1;
        frame = 0;
    }

    private static void fireEraser(c_0 c_02, long l2) {
        if (eraserShot) {
            return;
        }
        eraserShot = true;
        eraserBulletPresent = true;
        eraserBulletDirection = face;
        eraserBulletX = (double)DH23Access.x(c_02) + (double)face * 26.0;
        eraserBulletY = (double)DH23Access.ypos(c_02) - 29.0;
        eraserBulletBorn = l2;
        eraserBulletLast = l2;
    }

    private static void updateAttack(c_0 c_02, c_0 c_03, long l2) {
        long l3 = Math.max(0L, l2 - beganAt);
        if (mode == 0) {
            frame = BrolySpecial214.frameAt(mode, l3);
            if (frame >= 2) {
                BrolySpecial214.syncNativePosition(c_02, teleX, teleY);
            } else {
                BrolySpecial214.syncNativePosition(c_02, startX, startY);
            }
            if (l3 >= BrolySpecial214.duration(0)) {
                BrolySpecial214.beginAttack(c_02, c_03, l2);
            }
            return;
        }
        if (mode == 5) {
            int n2 = (int)((long)teleY + (long)(startY - teleY) * Math.min(l3, 250L) / 250L);
            BrolySpecial214.syncNativePosition(c_02, teleX, n2);
            if (l3 >= 250L) {
                BrolySpecial214.end(l2);
            }
            return;
        }
        BrolySpecial214.syncNativePosition(c_02, teleX, teleY);
        frame = BrolySpecial214.frameAt(mode, l3);
        if (mode == 1) {
            if (frame >= 2 && !firstHit) {
                firstHit = true;
                BrolySpecial214.groundStrike(c_02, c_03, l2, false);
            }
            if (frame >= 6 && !secondHit) {
                secondHit = true;
                BrolySpecial214.groundStrike(c_02, c_03, l2, true);
            }
        } else if (mode == 2) {
            if (frame >= 1) {
                BrolySpecial214.shoot(c_03, l2);
            }
        } else if (mode == 6) {
            if (frame >= 5) {
                BrolySpecial214.fireEraser(c_02, l2);
            }
        } else if (mode == 4 && frame <= 5 && !firstHit && BrolySpecial214.inFront(c_02, c_03, 400, 95)) {
            firstHit = true;
            BrolySpecial214.crouchStrike(c_02, c_03, l2);
        }
        if (l3 < BrolySpecial214.duration(mode)) {
            return;
        }
        if (mode == 3) {
            BrolySpecial214.enter(4, l2);
            BrolySpecial214.emit(2, DH23Access.x(c_02) + face * 30, DH23Access.ypos(c_02), l2);
            BrolySpecial214.emit(2, DH23Access.x(c_02) - face * 30, DH23Access.ypos(c_02), l2);
        } else if (mode == 2) {
            BrolySpecial214.enter(5, l2);
        } else {
            BrolySpecial214.end(l2);
        }
    }

    public static synchronized boolean flightMux(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        if (owner != null && owner != c_02) {
            BrolySpecial214.reset();
        }
        if (BrolySpecial214.activeFor(c_02)) {
            if (!BrolySpecial214.alive(c_02)) {
                BrolySpecial214.reset();
                return false;
            }
            BrolySpecial214.updateAttack(c_02, c_03, l2);
            return true;
        }
        int n3 = BrolyLight214.completedCountForTest();
        if (!(ba.pU != 214 || !BrolySpecial214.alive(c_02) || !BrolySpecial214.alive(c_03) || BrolyKiEnergy214.currentKi() < 100 || BrolyKiCharge214.activeFor(c_02) || BrolyFlight214.activeFor(c_02) || BrolyHeavy214.activeFor(c_02) || BrolyMedium214.activeFor(c_02) || BrolyLight214.activeFor(c_02) || BrolyHeavyVictim214.busy())) {
            if (l2 >= eraserCooldownUntil && n3 - lightsAtLastEraser >= 18) {
                BrolySpecial214.beginEraser(c_02, c_03, l2, n2);
                return true;
            }
            if (l2 >= cooldownUntil && n3 - lightsAtLastSpecial >= 10) {
                BrolySpecial214.begin(c_02, c_03, l2, n2);
                return true;
            }
        }
        return BrolyKiCharge214.flightMux(c_02, c_03, l2, l3, n2);
    }

    private static double playerHitFraction(double d2, double d3, double d4, double d5, c_0 c_02, double d6, double d7) {
        double d8;
        double d9;
        double d10;
        if (!BrolySpecial214.alive(c_02)) {
            return Double.POSITIVE_INFINITY;
        }
        double d11 = DH23Access.x(c_02);
        double d12 = (double)DH23Access.ypos(c_02) - 35.0;
        double d13 = d11 - d6;
        double d14 = d11 + d6;
        double d15 = d12 - d7;
        double d16 = d12 + d7;
        double d17 = d4 - d2;
        double d18 = d5 - d3;
        double d19 = 0.0;
        double d20 = 1.0;
        if (Math.abs(d17) < 0.001) {
            if (d2 < d13 || d2 > d14) {
                return Double.POSITIVE_INFINITY;
            }
        } else {
            d10 = (d13 - d2) / d17;
            d9 = (d14 - d2) / d17;
            if (d10 > d9) {
                d8 = d10;
                d10 = d9;
                d9 = d8;
            }
            d19 = Math.max(d19, d10);
            d20 = Math.min(d20, d9);
        }
        if (Math.abs(d18) < 0.001) {
            if (d3 < d15 || d3 > d16) {
                return Double.POSITIVE_INFINITY;
            }
        } else {
            d10 = (d15 - d3) / d18;
            d9 = (d16 - d3) / d18;
            if (d10 > d9) {
                d8 = d10;
                d10 = d9;
                d9 = d8;
            }
            d19 = Math.max(d19, d10);
            d20 = Math.min(d20, d9);
        }
        return d19 <= d20 ? d19 : Double.POSITIVE_INFINITY;
    }

    private static double terrainHitFraction(double d2, double d3, double d4, double d5, int n2) {
        double d6 = d4 - d2;
        double d7 = d5 - d3;
        int n3 = Math.max(1, (int)Math.ceil(Math.max(Math.abs(d6), Math.abs(d7)) / 10.0));
        for (int i = 1; i <= n3; ++i) {
            double d8 = (double)i / (double)n3;
            int n4 = (int)Math.round(d2 + d6 * d8);
            int n5 = (int)Math.round(d3 + d7 * d8) + n2;
            if (n4 <= 30 || n4 >= ba.pM - 30 || n5 <= 30 || n5 >= ba.pN - 30) {
                return d8;
            }
            try {
                if (!ba.c(n4, n5, 2)) continue;
                return d8;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return Double.POSITIVE_INFINITY;
    }

    public static synchronized void projectileTick(c_0 c_02) {
        BrolySpecial214.projectileTickAt(c_02, System.currentTimeMillis());
    }

    static synchronized void projectileTickAt(c_0 c_02, long l2) {
        double d2;
        double d3;
        double d4;
        double d5;
        if (ba.pU != 214 || owner != c_02) {
            return;
        }
        c_0 c_03 = DH23Access.player();
        if (eraserBulletPresent) {
            if (l2 - eraserBulletBorn > 2000L) {
                eraserBulletPresent = false;
            } else {
                long l3 = Math.max(0L, Math.min(150L, l2 - eraserBulletLast));
                eraserBulletLast = l2;
                d5 = eraserBulletX;
                d4 = d5 + (double)((long)(eraserBulletDirection * 1300) * l3) / 1000.0;
                d3 = BrolySpecial214.playerHitFraction(d5, eraserBulletY, d4, eraserBulletY, c_03, 42.0, 56.0);
                d2 = BrolySpecial214.terrainHitFraction(d5, eraserBulletY, d4, eraserBulletY, 0);
                if (d3 != Double.POSITIVE_INFINITY && d3 <= d2) {
                    eraserBulletX = d5 + (d4 - d5) * d3;
                    eraserBulletPresent = false;
                    eraserImpactX = (int)Math.round(eraserBulletX);
                    eraserImpactY = DH23Access.ypos(c_03) - 35;
                    eraserImpactStarted = l2;
                    BrolyBattleStats395.special(c_03, 1L);
                    BrolyKnockback214.start(c_03, eraserBulletDirection, 100, false, l2);
                } else if (d2 != Double.POSITIVE_INFINITY) {
                    eraserBulletX = d5 + (d4 - d5) * d2;
                    eraserBulletPresent = false;
                    eraserImpactX = (int)Math.round(eraserBulletX);
                    eraserImpactY = (int)Math.round(eraserBulletY);
                    eraserImpactStarted = l2;
                } else {
                    eraserBulletX = d4;
                }
            }
        }
        for (int i = 0; i < 4; ++i) {
            if (!GROUND_ACTIVE[i]) continue;
            if (l2 - GROUND_BORN[i] > 1250L) {
                BrolySpecial214.GROUND_ACTIVE[i] = false;
                continue;
            }
            long l4 = Math.max(0L, Math.min(150L, l2 - GROUND_LAST[i]));
            BrolySpecial214.GROUND_LAST[i] = l2;
            double d6 = GROUND_X[i];
            double d7 = GROUND_Y[i];
            double d8 = d6 + (double)((long)(GROUND_DIRECTION[i] * 780) * l4) / 1000.0;
            double d9 = BrolySpecial214.playerHitFraction(d6, d7, d8, d7, c_03, 44.0, 61.0);
            double d10 = BrolySpecial214.terrainHitFraction(d6, d7, d8, d7, 0);
            if (d9 != Double.POSITIVE_INFINITY && d9 <= d10) {
                BrolySpecial214.GROUND_ACTIVE[i] = false;
                BrolySpecial214.GROUND_X[i] = d6 + (d8 - d6) * d9;
                BrolyBattleStats395.special(c_03, 1L);
                BrolySpecial214.emit(0, (int)GROUND_X[i], (int)d7, l2);
                BrolySpecial214.emit(4, (int)GROUND_X[i], DH23Access.ypos(c_03), l2);
                continue;
            }
            if (d10 != Double.POSITIVE_INFINITY) {
                BrolySpecial214.GROUND_ACTIVE[i] = false;
                BrolySpecial214.GROUND_X[i] = d6 + (d8 - d6) * d10;
                BrolySpecial214.emit(4, (int)GROUND_X[i], (int)d7 + 18, l2);
                BrolySpecial214.emit(5, (int)GROUND_X[i], (int)d7 + 18, l2);
                continue;
            }
            BrolySpecial214.GROUND_X[i] = d8;
        }
        if (!projectilePresent || !projectileLaunched) {
            return;
        }
        if (l2 - bulletBornAt > 1700L) {
            projectilePresent = false;
            return;
        }
        long l5 = Math.max(0L, Math.min(150L, l2 - bulletLastAt));
        bulletLastAt = l2;
        d5 = bulletX;
        d4 = bulletY;
        d3 = d5 + bulletVX * (double)l5 / 1000.0;
        d2 = d4 + bulletVY * (double)l5 / 1000.0;
        double d11 = BrolySpecial214.playerHitFraction(d5, d4, d3, d2, c_03, 47.0, 64.0);
        double d12 = BrolySpecial214.terrainHitFraction(d5, d4, d3, d2, 28);
        if (d11 != Double.POSITIVE_INFINITY && d11 <= d12) {
            bulletX = d5 + (d3 - d5) * d11;
            bulletY = d4 + (d2 - d4) * d11;
            BrolyBattleStats395.special(c_03, 1L);
            BrolySpecial214.impact(l2, false, DH23Access.ypos(c_03));
        } else if (d12 != Double.POSITIVE_INFINITY) {
            bulletX = d5 + (d3 - d5) * d12;
            bulletY = d4 + (d2 - d4) * d12;
            BrolySpecial214.impact(l2, true, (int)Math.round(bulletY) + 28);
        } else {
            bulletX = d3;
            bulletY = d2;
        }
    }

    private static Image load(Image[][] imageArray, int n2, int n3, String string) {
        if (n3 < 0) {
            return null;
        }
        if (imageArray[n2] == null) {
            imageArray[n2] = new Image[string.equals("player") ? COUNTS[n2] : EFFECT_COUNTS[n2]];
        }
        if (n3 >= imageArray[n2].length) {
            return null;
        }
        if (imageArray[n2][n3] == null) {
            try {
                String string2 = string.equals("player") ? NAMES[n2] : EFFECT_NAMES[n2];
                String string3 = n3 < 10 ? "00" + n3 : "0" + n3;
                imageArray[n2][n3] = Image.createImage((String)("/broly214/" + string + "/" + string2 + "/frame_" + string3 + ".png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return imageArray[n2][n3];
    }

    private static Image loadEraser(Image[] imageArray, int n2, String string) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            try {
                String string2 = n2 < 10 ? "00" + n2 : "0" + n2;
                imageArray[n2] = Image.createImage((String)("/broly214/eraser/" + string + "/frame_" + string2 + ".png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return imageArray[n2];
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, int n4, int n5, boolean bl2) {
        if (image == null) {
            return;
        }
        try {
            if (bl2) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n2 - (image.getWidth() - n4), n3 - n5, 20);
            } else {
                q_02.a(image, n2 - n4, n3 - n5, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        Image image;
        int n2;
        if (q_02 == null || !BrolySpecial214.activeFor(c_02)) {
            return false;
        }
        int n3 = mode == 5 ? 2 : mode;
        int n4 = n2 = mode == 5 ? COUNTS[2] - 1 : Math.min(frame, COUNTS[mode] - 1);
        Image image2 = n3 == 6 ? BrolySpecial214.loadEraser(FRAMES[6] == null ? new Image[8] : FRAMES[6], n2, "actor") : (image = BrolySpecial214.load(FRAMES, n3, n2, "player"));
        if (image == null) {
            return false;
        }
        BrolySpecial214.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), PIVOT_X[n3][n2], PIVOT_Y[n3][n2], face < 0);
        return true;
    }

    public static boolean renderFlightMux(q_0 q_02, c_0 c_02, int n2) {
        if (BrolySpecial214.activeFor(c_02)) {
            return BrolySpecial214.render(q_02, c_02);
        }
        return BrolyKiCharge214.renderFlightMux(q_02, c_02, n2);
    }

    public static synchronized void renderProjectiles(q_0 q_02, c_0 c_02) {
        int n2;
        int n3;
        Image image;
        int n4;
        Image image2;
        long l2;
        if (q_02 == null || c_02 == null || c_02 != owner || ba.pU != 214) {
            return;
        }
        long l3 = System.currentTimeMillis();
        if (eraserImpactStarted > 0L && (l2 = l3 - eraserImpactStarted) >= 0L && (image2 = BrolySpecial214.loadEraser(ERASER_IMPACT, n4 = (int)(l2 * 22L / 1000L), "impact")) != null) {
            BrolySpecial214.draw(q_02, image2, eraserImpactX, eraserImpactY, ERASER_IMPACT_PIVOT_X[n4], ERASER_IMPACT_PIVOT_Y[n4], false);
        }
        if (eraserBulletPresent && (image = BrolySpecial214.loadEraser(ERASER_BULLET, n3 = (int)(Math.max(0L, l3 - eraserBulletBorn) * 12L / 1000L % 2L), "bullet")) != null) {
            BrolySpecial214.draw(q_02, image, (int)Math.round(eraserBulletX), (int)Math.round(eraserBulletY), ERASER_BULLET_PIVOT_X[n3], ERASER_BULLET_PIVOT_Y[n3], eraserBulletDirection < 0);
        }
        for (n2 = 0; n2 < FX_STARTED.length; ++n2) {
            Image image3;
            int n5;
            int n6;
            long l4 = l3 - FX_STARTED[n2];
            if (FX_STARTED[n2] <= 0L || l4 < 0L || (n6 = (int)(l4 * (long)EFFECT_FPS[n5 = FX_TYPES[n2]] / 1000L)) >= EFFECT_COUNTS[n5] || (image3 = BrolySpecial214.load(EFFECT_FRAMES, n5, n6, "effects")) == null) continue;
            BrolySpecial214.draw(q_02, image3, FX_X[n2], FX_Y[n2], image3.getWidth() / 2, n5 == 2 || n5 == 4 || n5 == 5 ? image3.getHeight() : image3.getHeight() / 2, false);
        }
        for (n2 = 0; n2 < 4; ++n2) {
            long l5;
            int n7;
            Image image4;
            if (!GROUND_ACTIVE[n2] || (image4 = BrolySpecial214.load(EFFECT_FRAMES, 1, n7 = (int)((l5 = Math.max(0L, l3 - GROUND_BORN[n2])) * (long)EFFECT_FPS[1] / 1000L % (long)EFFECT_COUNTS[1]), "effects")) == null) continue;
            BrolySpecial214.draw(q_02, image4, (int)GROUND_X[n2], (int)GROUND_Y[n2], image4.getWidth() / 2, image4.getHeight() / 2, GROUND_DIRECTION[n2] < 0);
        }
        if (projectilePresent && (image = BrolySpecial214.load(EFFECT_FRAMES, 3, Math.max(0, n2 = (int)((l3 - bulletBornAt) * 12L / 1000L) % 2), "effects")) != null) {
            BrolySpecial214.draw(q_02, image, (int)bulletX, (int)bulletY, image.getWidth() / 2, image.getHeight() / 2, false);
        }
    }

    public static synchronized int modeForTest() {
        return mode;
    }

    public static synchronized int kindForTest() {
        return kind;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized int lightsAtLastSpecialForTest() {
        return lightsAtLastSpecial;
    }

    public static synchronized long cooldownUntilForTest() {
        return cooldownUntil;
    }

    public static synchronized long eraserCooldownUntilForTest() {
        return eraserCooldownUntil;
    }

    public static synchronized int lightsAtLastEraserForTest() {
        return lightsAtLastEraser;
    }

    public static synchronized boolean eraserBulletPresentForTest() {
        return eraserBulletPresent;
    }

    public static synchronized boolean projectilePresentForTest() {
        return projectilePresent;
    }

    public static synchronized int groundBulletCountForTest() {
        int n2 = 0;
        for (int i = 0; i < 4; ++i) {
            if (!GROUND_ACTIVE[i]) continue;
            ++n2;
        }
        return n2;
    }

    static {
        mode = -1;
        face = 1;
        GROUND_ACTIVE = new boolean[4];
        GROUND_X = new double[4];
        GROUND_Y = new double[4];
        GROUND_DIRECTION = new int[4];
        GROUND_BORN = new long[4];
        GROUND_LAST = new long[4];
        FX_TYPES = new int[12];
        FX_X = new int[12];
        FX_Y = new int[12];
        FX_STARTED = new long[12];
    }
}

