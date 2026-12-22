/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.ba;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.BrolyZAerialBaixo215;
import patch.BrolyZAerialHeavy215;
import patch.BrolyZAerialSpecial215;
import patch.BrolyZChase215;
import patch.BrolyZDamage215;
import patch.BrolyZEraserBlow215;
import patch.BrolyZEraserCannonBridge215;
import patch.BrolyZGiganticClaw215;
import patch.BrolyZGiganticStrike215;
import patch.BrolyZHeavy215;
import patch.BrolyZIntro215;
import patch.BrolyZKiCharge215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZLariatExpress215;
import patch.BrolyZLight215;
import patch.BrolyZMedium215;
import patch.BrolyZShellPowered215;
import patch.BrolyZSparking215;
import patch.BrolyZSpecial215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;
import patch.NewPlanetVegeta215;

public final class BrolyZUltimateMeteor215 {
    private static final int MAP = 215;
    private static final int REQUIRED_LIGHTS = 15;
    private static final long COOLDOWN = 180000L;
    private static final int KI_COST = 100;
    private static final int TELE = 0;
    private static final int CAST = 1;
    private static final int CHARGE = 2;
    private static final int CINEMA = 3;
    private static final int VAR1 = 4;
    private static final int DESTRUCTIVE_ROCKS = 6;
    private static final int DESTRUCTIVE_FINISH = 7;
    private static final int FINISH = 8;
    private static final String[] FOLDERS = new String[]{"Cast", "Charge", "Hold", "Var1", "Final", "Cinema", "BallForm", "BallFlight", "BallBurst", "BallLoop", "BallExplosion", "Shock", "Wind", "Speed", "Explosion", "Dust", "Rocks", "DestructFinish", "DestructRocks"};
    private static final int[] COUNTS = new int[]{5, 3, 3, 2, 6, 50, 3, 6, 5, 9, 8, 10, 4, 3, 18, 16, 18, 18, 17};
    private static final int[][] BODY_X = new int[][]{{27, 30, 30, 29, 31}, {32, 32, 32}, {31, 31, 31}, {30, 30}, {29, 24, 18, 18, 28, 21}};
    private static final int[][] BODY_Y = new int[][]{{66, 73, 73, 72, 78}, {95, 87, 79}, {78, 78, 78}, {77, 77}, {72, 60, 60, 61, 66, 70}};
    private static final int[] CAST_HAND_X = new int[]{18, 19, 19, 28, 39};
    private static final int[] CAST_HAND_Y = new int[]{34, 39, 39, 42, 42};
    private static final int[] CHARGE_HAND_X = new int[]{32, 32, 34};
    private static final int[] CHARGE_HAND_Y = new int[]{57, 48, 44};
    private static final int[] FORM_ORIGIN_X = new int[]{151, 166, 216};
    private static final int[] FORM_ORIGIN_Y = new int[]{219, 174, 154};
    private static final int[] FLIGHT_ORIGIN_X = new int[]{117, 140, 161, 117, 140, 161};
    private static final int[] FLIGHT_ORIGIN_Y = new int[]{112, 133, 148, 112, 133, 148};
    private static final int[] CAST_HOLD = new int[]{1, 2, 1, 1, 1};
    private static final int[] ROCK_X = new int[]{40, 42, 36, 38, 34, 38, 44, 48, 54, 48, 50, 42, 36, 36, 30, 26, 68, 68};
    private static final int[] ROCK_Y = new int[]{14, 32, 38, 52, 66, 86, 100, 100, 106, 106, 96, 88, 80, 74, 70, 66, 144, 144};
    private static final int TELE_HEIGHT = 60;
    private static final long TELE_MS = 280L;
    private static final long CAST_MS = 400L;
    private static final long CHARGE_MS = 200L;
    private static final long CINEMA_MS = 3340L;
    private static final long CINEMA_VAR1_MS = 3200L;
    private static final long NATIVE_ZOOM_OUT_MS = 260L;
    private static final long VAR1_THROW_MS = 600L;
    private static final long DESTRUCTIVE_ROCKS_MS = 1214L;
    private static final long DESTRUCTIVE_FINISH_MS = 3600L;
    private static final long FINISH_MS = 400L;
    private static final long BALL_FORM_MS = 200L;
    private static final long BALL_FLY_MS = 680L;
    private static final Image[] LAST_IMAGES = new Image[FOLDERS.length];
    private static final int[] LAST_FRAMES = new int[FOLDERS.length];
    private static final Image[] TELE_IMAGES = new Image[4];
    private static final int[] TELE_X = new int[]{24, 24, 22, 17};
    private static final int[] TELE_Y = new int[]{68, 68, 57, 58};
    private static Field nativeBackgroundField;
    private static Image nativeZoomFrame;
    private static int nativeZoomKey;
    private static c_0 owner;
    private static c_0 target;
    private static int phase;
    private static long phaseAt;
    private static long cinematicAt;
    private static long readyAt;
    private static long projectileAt;
    private static int bossX;
    private static int bossY;
    private static int oldBossX;
    private static int oldBossY;
    private static int groundY;
    private static int face;
    private static int launchX;
    private static int launchY;
    private static int impactX;
    private static int impactY;
    private static int consumedLights;
    private static boolean teleMoved;
    private static boolean landedFinal;
    private static boolean damageDone;
    private static boolean impactHit;
    private static Field victimStunUntil;
    private static Field victimAnchorX;
    private static Field victimAnchorY;
    private static long oldStunUntil;
    private static int victimStartX;
    private static int victimEndX;
    private static long knockbackAt;

    private BrolyZUltimateMeteor215() {
    }

    public static int requiredLightsForTest() {
        return 15;
    }

    public static long cooldownForTest() {
        return 180000L;
    }

    public static int kiCostForTest() {
        return 100;
    }

    public static int branchForTest() {
        return 1;
    }

    public static int cinematicFramesForTest() {
        return COUNTS[5];
    }

    public static int teleHeightForTest() {
        return 60;
    }

    public static int finalLandingFrameForTest() {
        return 3;
    }

    public static int rockScaleForTest() {
        return 2;
    }

    public static int cinematicVar1StartFrameForTest() {
        return 48;
    }

    public static int nativeCameraZoomEndTenthsForTest() {
        return 89;
    }

    public static int destructiveFinishFramesForTest() {
        return COUNTS[17];
    }

    public static int destructiveFinishFpsForTest() {
        return 5;
    }

    public static int destructiveFinishPhaseForTest() {
        return 7;
    }

    public static int destructiveRocksFramesForTest() {
        return COUNTS[18];
    }

    public static int destructiveRocksFpsForTest() {
        return 14;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    private static int clampX(int n2) {
        return Math.max(55, Math.min(1865, n2));
    }

    private static boolean eligible(c_0 c_02) {
        return c_02 != null && ba.pU == 215 && BrolyZWorldBoss215.isBossActor(c_02) && BrolyZIntro215.isFinished() && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    private static boolean competing(c_0 c_02) {
        return BrolyZLight215.activeFor(c_02) || BrolyZMedium215.activeFor(c_02) || BrolyZHeavy215.activeFor(c_02) || BrolyZAerialHeavy215.activeFor(c_02) || BrolyZAerialBaixo215.activeFor(c_02) || BrolyZSpecial215.activeFor(c_02) || BrolyZAerialSpecial215.activeFor(c_02) || BrolyZEraserBlow215.activeFor(c_02) || BrolyZEraserCannonBridge215.activeFor(c_02) || BrolyZGiganticClaw215.activeFor(c_02) || BrolyZGiganticStrike215.activeFor(c_02) || BrolyZLariatExpress215.activeFor(c_02) || BrolyZSparking215.posingFor(c_02) || BrolyZKiCharge215.activeFor(c_02) || BrolyZShellPowered215.blocksDamage(c_02);
    }

    private static void clear(boolean bl2) {
        long l2 = System.currentTimeMillis();
        if (target != null) {
            BrolyZUltimateMeteor215.restoreTargetStun(l2);
        }
        if (bl2 && owner != null) {
            try {
                BrolyZChase215.endAerialAttackOnGround(owner, l2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        owner = null;
        target = null;
        knockbackAt = 0L;
        projectileAt = 0L;
        cinematicAt = 0L;
        phaseAt = 0L;
        nativeZoomFrame = null;
        nativeZoomKey = -1;
        impactHit = false;
        landedFinal = false;
        damageDone = false;
        teleMoved = false;
    }

    public static synchronized void reset() {
        BrolyZUltimateMeteor215.clear(false);
        readyAt = 0L;
        consumedLights = 0;
    }

    private static Field victimField(String string, Class clazz) {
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

    private static void stun(long l2) {
        if (target == null) {
            return;
        }
        try {
            target.blackRoseSpecialStunPulse();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (victimStunUntil == null) {
            victimStunUntil = BrolyZUltimateMeteor215.victimField("blackRoseStunUntil", Long.TYPE);
        }
        try {
            if (victimStunUntil != null) {
                victimStunUntil.setLong(target, Math.max(victimStunUntil.getLong(target), l2 + 300L));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void restoreTargetStun(long l2) {
        if (target == null || victimStunUntil == null) {
            return;
        }
        try {
            victimStunUntil.setLong(target, Math.max(l2, oldStunUntil));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        oldStunUntil = 0L;
    }

    private static void repositionTarget(int n2, int n3) {
        if (target == null) {
            return;
        }
        n2 = BrolyZUltimateMeteor215.clampX(n2);
        DH23Access.setX(target, n2);
        DH23Access.setY(target, n3);
        if (victimAnchorX == null) {
            victimAnchorX = BrolyZUltimateMeteor215.victimField("g", Integer.TYPE);
        }
        if (victimAnchorY == null) {
            victimAnchorY = BrolyZUltimateMeteor215.victimField("h", Integer.TYPE);
        }
        try {
            if (victimAnchorX != null) {
                victimAnchorX.setInt(target, n2);
            }
            if (victimAnchorY != null) {
                victimAnchorY.setInt(target, n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void start(c_0 c_02, c_0 c_03, int n2, long l2) {
        owner = c_02;
        target = c_03;
        consumedLights = n2;
        readyAt = l2 + 180000L;
        oldBossX = bossX = BrolyZChase215.x(c_02);
        oldBossY = bossY = BrolyZChase215.y(c_02);
        face = DH23Access.x(c_03) >= bossX ? 1 : -1;
        groundY = BrolyZChase215.groundAt(bossX, bossY);
        impactY = 0;
        impactX = 0;
        launchY = 0;
        launchX = 0;
        phase = 0;
        phaseAt = l2;
        impactHit = false;
        landedFinal = false;
        damageDone = false;
        teleMoved = false;
        knockbackAt = 0L;
        projectileAt = 0L;
        cinematicAt = 0L;
        nativeZoomFrame = null;
        nativeZoomKey = -1;
        oldStunUntil = 0L;
        try {
            if (victimStunUntil == null) {
                victimStunUntil = BrolyZUltimateMeteor215.victimField("blackRoseStunUntil", Long.TYPE);
            }
            if (victimStunUntil != null) {
                oldStunUntil = victimStunUntil.getLong(c_03);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        BrolyZUltimateMeteor215.stun(l2);
        BrolyZChase215.setSpecialFacing(c_02, face);
    }

    private static void moveToTelePosition() {
        if (teleMoved || owner == null || target == null) {
            return;
        }
        int n2 = DH23Access.x(target);
        bossX = BrolyZUltimateMeteor215.clampX(n2 - face * 135);
        groundY = BrolyZChase215.groundAt(bossX, groundY);
        bossY = Math.max(95, groundY - 60);
        BrolyZChase215.setAerialAttackFeet(owner, bossX, bossY);
        teleMoved = true;
    }

    private static void enter(int n2, long l2) {
        phase = n2;
        phaseAt = l2;
        if (n2 == 3) {
            cinematicAt = l2;
            nativeZoomFrame = null;
            nativeZoomKey = -1;
        }
        if (n2 == 6) {
            nativeZoomFrame = null;
            nativeZoomKey = -1;
        }
        if (n2 == 8) {
            landedFinal = false;
        }
        if (n2 == 4) {
            launchX = bossX + face * 29;
            launchY = bossY - 30;
            projectileAt = cinematicAt + 3340L;
            int n3 = target == null ? bossX + face * 140 : DH23Access.x(target);
            impactX = BrolyZUltimateMeteor215.clampX(n3);
            impactY = BrolyZChase215.groundAt(impactX, groundY);
        }
        if (n2 == 6) {
            boolean bl2 = impactHit = target != null && DH23Access.alive(target) && Math.abs(DH23Access.x(target) - impactX) < 155;
            if (impactHit) {
                victimStartX = DH23Access.x(target);
                victimEndX = BrolyZUltimateMeteor215.clampX(victimStartX + face * 105);
                knockbackAt = l2;
            }
        }
    }

    private static void finishDamage(long l2) {
        if (damageDone || target == null || !DH23Access.alive(target)) {
            return;
        }
        damageDone = true;
        if (!impactHit) {
            return;
        }
        BrolyZDamage215.ultimate(target);
    }

    public static synchronized boolean tick(c_0 c_02) {
        long l2;
        if (!BrolyZUltimateMeteor215.eligible(c_02)) {
            if (owner != null) {
                BrolyZUltimateMeteor215.clear(false);
            }
            return false;
        }
        long l3 = System.currentTimeMillis();
        if (owner != null && owner != c_02) {
            BrolyZUltimateMeteor215.clear(false);
        }
        if (owner == null) {
            if (l3 < readyAt || BrolyZUltimateMeteor215.competing(c_02)) {
                return false;
            }
            c_0 c_03 = DH23Access.player();
            if (c_03 == null || c_03 == c_02 || !DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L) {
                return false;
            }
            int n2 = BrolyZLight215.completedGroundLightsForMedium() + BrolyZLight215.completedAirLightsForMedium();
            if (n2 < consumedLights) {
                consumedLights = n2;
            }
            if (n2 - consumedLights < 15) {
                return false;
            }
            if (!BrolyZKiEnergy215.spend(100)) {
                return false;
            }
            BrolyZUltimateMeteor215.start(c_02, c_03, n2, l3);
        }
        BrolyZUltimateMeteor215.stun(l3);
        long l4 = l3 - phaseAt;
        if (phase == 0) {
            if (l4 >= 140L) {
                BrolyZUltimateMeteor215.moveToTelePosition();
            }
            if (l4 >= 280L) {
                BrolyZUltimateMeteor215.enter(1, l3);
            }
        } else if (phase == 1 && l4 >= 400L) {
            BrolyZUltimateMeteor215.enter(2, l3);
        } else if (phase == 2 && l4 >= 200L) {
            BrolyZUltimateMeteor215.enter(3, l3);
        } else if (phase == 3 && l4 >= 3200L) {
            BrolyZUltimateMeteor215.enter(4, l3);
        } else if (phase == 4) {
            l2 = l3 - projectileAt - 200L;
            if (l2 >= 680L && l4 >= 600L) {
                BrolyZUltimateMeteor215.enter(6, l3);
            }
        } else if (phase == 6 && l4 >= 1214L) {
            BrolyZUltimateMeteor215.enter(7, l3);
        } else if (phase == 7 && l4 >= 3600L) {
            BrolyZUltimateMeteor215.enter(8, l3);
        } else if (phase == 8) {
            if (!landedFinal && l4 >= 200L) {
                bossY = BrolyZChase215.groundAt(bossX, groundY);
                BrolyZChase215.setAerialAttackFeet(owner, bossX, bossY);
                landedFinal = true;
            }
            if (l4 >= 400L) {
                BrolyZUltimateMeteor215.finishDamage(l3);
                BrolyZUltimateMeteor215.clear(true);
                return false;
            }
        }
        if (knockbackAt > 0L && target != null) {
            l2 = l3 - knockbackAt;
            if (l2 < 480L) {
                double d2 = (double)l2 / 480.0;
                int n3 = victimStartX + (int)Math.round((double)(victimEndX - victimStartX) * d2);
                int n4 = BrolyZChase215.groundAt(n3, impactY);
                int n5 = n4 - (int)Math.round(200.0 * d2 * (1.0 - d2));
                BrolyZUltimateMeteor215.repositionTarget(n3, n5);
            } else {
                BrolyZUltimateMeteor215.repositionTarget(victimEndX, BrolyZChase215.groundAt(victimEndX, impactY));
                knockbackAt = 0L;
            }
        }
        return owner == c_02;
    }

    private static Image image(int n2, int n3) {
        if (n2 < 0 || n2 >= COUNTS.length || n3 < 0 || n3 >= COUNTS[n2]) {
            return null;
        }
        if (LAST_IMAGES[n2] != null && LAST_FRAMES[n2] == n3) {
            return LAST_IMAGES[n2];
        }
        try {
            Image image;
            String string = n3 < 10 ? "00" : (n3 < 100 ? "0" : "");
            BrolyZUltimateMeteor215.LAST_IMAGES[n2] = image = Image.createImage((String)("/brolyz215/ultimate/" + FOLDERS[n2] + "/frame_" + string + n3 + ".png"));
            BrolyZUltimateMeteor215.LAST_FRAMES[n2] = n3;
            return image;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static Image teleImage(int n2) {
        if (n2 < 0 || n2 >= TELE_IMAGES.length) {
            return null;
        }
        if (TELE_IMAGES[n2] == null) {
            try {
                BrolyZUltimateMeteor215.TELE_IMAGES[n2] = Image.createImage((String)("/brolyz215/player/Teletransporte_Chao/frame_00" + n2 + ".png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return TELE_IMAGES[n2];
    }

    private static int frame(long l2, int n2, int n3) {
        if (l2 <= 0L) {
            return 0;
        }
        return Math.min(n3 - 1, (int)(l2 * (long)n2 / 1000L));
    }

    private static int castFrame(long l2) {
        long l3 = Math.max(0L, l2 * 15L / 1000L);
        for (int i = 0; i < CAST_HOLD.length; ++i) {
            if (l3 < (long)CAST_HOLD[i]) {
                return i;
            }
            l3 -= (long)CAST_HOLD[i];
        }
        return CAST_HOLD.length - 1;
    }

    private static void draw(q_0 q_02, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        Image image = BrolyZUltimateMeteor215.image(n2, n3);
        if (q_02 == null || image == null) {
            return;
        }
        try {
            if (n8 >= 0) {
                q_02.a(image, n4 - n6, n5 - n7, 20);
            } else {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n4 - image.getWidth() + n6, n5 - n7, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void centered(q_0 q_02, int n2, int n3, int n4, int n5) {
        Image image = BrolyZUltimateMeteor215.image(n2, n3);
        if (image != null) {
            BrolyZUltimateMeteor215.draw(q_02, n2, n3, n4, n5, image.getWidth() / 2, image.getHeight() / 2, 1);
        }
    }

    private static Image nativeMapBackground() {
        try {
            if (nativeBackgroundField == null) {
                nativeBackgroundField = NewPlanetVegeta215.class.getDeclaredField("background");
                nativeBackgroundField.setAccessible(true);
            }
            return (Image)nativeBackgroundField.get(null);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static Image nativeCamera(long l2) {
        int n2;
        Object object;
        int n3;
        int n4;
        Object object2;
        int n5;
        int n6;
        int n7;
        long l3 = Math.max(0L, l2 - phaseAt);
        if (phase == 1) {
            n7 = 0;
            n6 = BrolyZUltimateMeteor215.castFrame(l3);
            n5 = (int)Math.min(5L, l3 * 15L / 1000L);
            object2 = 1.1 + 1.36 * (double)n5;
            n4 = bossX + face * CAST_HAND_X[n6];
            n3 = bossY - CAST_HAND_Y[n6];
        } else if (phase == 2) {
            n7 = 1;
            n5 = n6 = BrolyZUltimateMeteor215.frame(l3, 15, 3);
            object2 = 7.9 + 0.5 * (double)n5;
            n4 = bossX + face * CHARGE_HAND_X[n6];
            n3 = bossY - CHARGE_HAND_Y[n6];
        } else if (phase == 4 && cinematicAt > 0L) {
            long l4 = l2 - cinematicAt - 3340L;
            if (l4 < 0L || l4 >= 260L) {
                return null;
            }
            n7 = 3;
            n6 = (int)(l3 * 10L / 1000L % 2L);
            n5 = (int)Math.min(9L, l4 * 10L / 260L);
            object = new double[]{8.9, 7.3, 6.0, 4.9, 4.0, 3.2, 2.5, 1.9, 1.45, 1.1};
            object2 = object[n5];
            n4 = launchX;
            n3 = launchY;
        } else {
            return null;
        }
        int n8 = phase == 4 && l2 >= projectileAt ? (l2 - projectileAt < 200L ? BrolyZUltimateMeteor215.frame(l2 - projectileAt, 15, 3) : BrolyZUltimateMeteor215.frame(l2 - projectileAt - 200L, 13, 6)) : 0;
        int n9 = phase * 100000 + n5 * 1000 + n6 * 100 + n8 * 2 + (face < 0 ? 1 : 0);
        if (nativeZoomFrame != null && nativeZoomKey == n9) {
            return nativeZoomFrame;
        }
        object = BrolyZUltimateMeteor215.nativeMapBackground();
        Image image = BrolyZUltimateMeteor215.image(n7, n6);
        if (object == null || image == null) {
            return null;
        }
        int n10 = Math.max(1, (int)Math.ceil(540.0 / object2));
        int n11 = Math.max(1, (int)Math.ceil(304.0 / object2));
        int n12 = Math.max(0, Math.min(object.getWidth() - n10, (int)Math.round((double)n4 - 540.0 / (2.0 * object2))));
        int n13 = Math.max(0, Math.min(object.getHeight() - n11, (int)Math.round((double)(n3 + 72) - 304.0 / (2.0 * object2))));
        int[] nArray = new int[n10 * n11];
        object.getRGB(nArray, 0, n10, n12, n13, n10, n11);
        int[] nArray2 = new int[164160];
        for (int i = 0; i < 304; ++i) {
            int n14 = Math.min(n11 - 1, (int)((double)i / object2));
            for (n2 = 0; n2 < 540; ++n2) {
                int n15 = Math.min(n10 - 1, (int)((double)n2 / object2));
                nArray2[i * 540 + n2] = nArray[n14 * n10 + n15] | 0xFF000000;
            }
        }
        BrolyZUltimateMeteor215.overlayNative(nArray2, 540, 304, image, bossX, bossY, BODY_X[n7][n6], BODY_Y[n7][n6], face, n12, n13, object2);
        if (phase == 4 && l2 >= projectileAt) {
            long l5 = l2 - projectileAt;
            if (l5 < 200L) {
                n2 = BrolyZUltimateMeteor215.frame(l5, 15, 3);
                Image image2 = BrolyZUltimateMeteor215.image(6, n2);
                if (image2 != null) {
                    BrolyZUltimateMeteor215.overlayNative(nArray2, 540, 304, image2, launchX, launchY, FORM_ORIGIN_X[n2], FORM_ORIGIN_Y[n2], 1, n12, n13, object2);
                }
            } else if (l5 < 880L) {
                Image image3;
                long l6 = l5 - 200L;
                double d2 = Math.max(0.0, Math.min(1.0, (double)l6 / 680.0));
                int n16 = launchX + (int)Math.round((double)(impactX - launchX) * d2);
                int n17 = launchY + (int)Math.round((double)(impactY - 58 - launchY) * d2);
                int n18 = (int)(l6 * 13L / 1000L % 6L);
                int n19 = impactX >= launchX ? 1 : -1;
                Image image4 = BrolyZUltimateMeteor215.image(13, BrolyZUltimateMeteor215.frame(l6, 15, 3));
                if (image4 != null) {
                    BrolyZUltimateMeteor215.overlayNative(nArray2, 540, 304, image4, n16 - n19 * 8, n17 - 10, 8, 96, -n19, n12, n13, object2);
                }
                if ((image3 = BrolyZUltimateMeteor215.image(7, n18)) != null) {
                    BrolyZUltimateMeteor215.overlayNative(nArray2, 540, 304, image3, n16, n17, FLIGHT_ORIGIN_X[n18], FLIGHT_ORIGIN_Y[n18], 1, n12, n13, object2);
                }
            }
        }
        nativeZoomFrame = Image.createRGBImage((int[])nArray2, (int)540, (int)304, (boolean)true);
        nativeZoomKey = n9;
        return nativeZoomFrame;
    }

    private static void overlayNative(int[] nArray, int n2, int n3, Image image, int n4, int n5, int n6, int n7, int n8, int n9, int n10, double d2) {
        int n11 = image.getWidth();
        int n12 = image.getHeight();
        int[] nArray2 = new int[n11 * n12];
        image.getRGB(nArray2, 0, n11, 0, 0, n11, n12);
        int n13 = n8 >= 0 ? n4 - n6 : n4 - n11 + n6;
        int n14 = n5 - n7 + 72;
        int n15 = Math.max(0, (int)Math.floor((double)(n13 - n9) * d2));
        int n16 = Math.max(0, (int)Math.floor((double)(n14 - n10) * d2));
        int n17 = Math.min(n2, (int)Math.ceil((double)(n13 + n11 - n9) * d2));
        int n18 = Math.min(n3, (int)Math.ceil((double)(n14 + n12 - n10) * d2));
        for (int i = n16; i < n18; ++i) {
            int n19 = (int)((double)n10 + (double)i / d2 - (double)n14);
            if (n19 < 0 || n19 >= n12) continue;
            for (int j = n15; j < n17; ++j) {
                int n20;
                int n21;
                int n22 = (int)((double)n9 + (double)j / d2 - (double)n13);
                if (n22 < 0 || n22 >= n11) continue;
                if (n8 < 0) {
                    n22 = n11 - 1 - n22;
                }
                if ((n21 = (n20 = nArray2[n19 * n11 + n22]) >>> 24) == 0) continue;
                int n23 = i * n2 + j;
                if (n21 == 255) {
                    nArray[n23] = n20;
                    continue;
                }
                int n24 = nArray[n23];
                int n25 = 255 - n21;
                int n26 = ((n20 >>> 16 & 0xFF) * n21 + (n24 >>> 16 & 0xFF) * n25 + 127) / 255;
                int n27 = ((n20 >>> 8 & 0xFF) * n21 + (n24 >>> 8 & 0xFF) * n25 + 127) / 255;
                int n28 = ((n20 & 0xFF) * n21 + (n24 & 0xFF) * n25 + 127) / 255;
                nArray[n23] = 0xFF000000 | n26 << 16 | n27 << 8 | n28;
            }
        }
    }

    private static void ball(q_0 q_02, long l2) {
        if (projectileAt <= 0L) {
            return;
        }
        long l3 = l2 - projectileAt;
        if (l3 < 0L) {
            return;
        }
        if (phase == 4) {
            if (l3 < 200L) {
                int n2 = BrolyZUltimateMeteor215.frame(l3, 15, 3);
                BrolyZUltimateMeteor215.draw(q_02, 6, n2, launchX, launchY, FORM_ORIGIN_X[n2], FORM_ORIGIN_Y[n2], 1);
            } else {
                double d2 = Math.max(0.0, Math.min(1.0, (double)(l3 - 200L) / 680.0));
                int n3 = launchX + (int)Math.round((double)(impactX - launchX) * d2);
                int n4 = launchY + (int)Math.round((double)(impactY - 58 - launchY) * d2);
                int n5 = (int)((l3 - 200L) * 13L / 1000L % 6L);
                if (d2 < 1.0) {
                    int n6 = impactX >= launchX ? 1 : -1;
                    BrolyZUltimateMeteor215.draw(q_02, 13, BrolyZUltimateMeteor215.frame(l3 - 200L, 15, 3), n3 - n6 * 8, n4 - 10, 8, 96, -n6);
                }
                BrolyZUltimateMeteor215.draw(q_02, 7, n5, n3, n4, FLIGHT_ORIGIN_X[n5], FLIGHT_ORIGIN_Y[n5], 1);
            }
        }
    }

    private static void impactExplosion(q_0 q_02, long l2, int n2, int n3) {
        if (l2 < 0L || l2 >= 1050L) {
            return;
        }
        if (l2 < 300L) {
            BrolyZUltimateMeteor215.centered(q_02, 8, BrolyZUltimateMeteor215.frame(l2, 17, 5), n2, n3 - 60);
        } else if (l2 < 900L) {
            BrolyZUltimateMeteor215.centered(q_02, 9, (int)((l2 - 300L) * 15L / 1000L % 9L), n2, n3 - 56);
        }
        if (l2 < 400L) {
            BrolyZUltimateMeteor215.centered(q_02, 10, BrolyZUltimateMeteor215.frame(l2, 20, 8), n2, n3 - 55);
        }
        if (l2 < 500L) {
            BrolyZUltimateMeteor215.centered(q_02, 11, BrolyZUltimateMeteor215.frame(l2, 20, 10), n2, n3 - 60);
        }
        if (l2 < 340L) {
            BrolyZUltimateMeteor215.centered(q_02, 12, BrolyZUltimateMeteor215.frame(l2, 12, 4), n2, n3 - 48);
        }
        if (l2 < 1000L) {
            BrolyZUltimateMeteor215.centered(q_02, 14, BrolyZUltimateMeteor215.frame(l2, 17, 18), n2, n3 - 70);
        }
        if (l2 < 750L) {
            int n4 = BrolyZUltimateMeteor215.frame(l2, 18, 18);
            BrolyZUltimateMeteor215.draw(q_02, 16, n4, n2, n3, ROCK_X[n4], ROCK_Y[n4], face);
        }
        if (l2 < 670L) {
            BrolyZUltimateMeteor215.draw(q_02, 15, BrolyZUltimateMeteor215.frame(l2, 24, 16), n2, n3, 110, 47, face);
        }
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        long l2;
        block17: {
            if (q_02 == null || owner != c_02 || !BrolyZUltimateMeteor215.eligible(c_02)) {
                return false;
            }
            l2 = System.currentTimeMillis() - phaseAt;
            if (phase == 0) {
                int n2 = (int)Math.min(3L, Math.max(0L, l2) / 70L);
                int n3 = n2 < 2 ? oldBossX : bossX;
                int n4 = n2 < 2 ? oldBossY : bossY;
                Image image = BrolyZUltimateMeteor215.teleImage(n2);
                if (image != null) {
                    try {
                        if (face >= 0) {
                            q_02.a(image, n3 - TELE_X[n2], n4 - TELE_Y[n2], 20);
                            break block17;
                        }
                        q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n3 - image.getWidth() + TELE_X[n2], n4 - TELE_Y[n2], 20);
                    }
                    catch (Throwable throwable) {}
                }
            } else if (phase == 1) {
                int n5 = BrolyZUltimateMeteor215.castFrame(l2);
                BrolyZUltimateMeteor215.draw(q_02, 0, n5, bossX, bossY, BODY_X[0][n5], BODY_Y[0][n5], face);
            } else if (phase == 2) {
                int n6 = BrolyZUltimateMeteor215.frame(l2, 15, 3);
                BrolyZUltimateMeteor215.draw(q_02, 1, n6, bossX, bossY, BODY_X[1][n6], BODY_Y[1][n6], face);
            } else if (phase == 3) {
                int n7 = (int)(l2 * 12L / 1000L % 3L);
                BrolyZUltimateMeteor215.draw(q_02, 2, n7, bossX, bossY, BODY_X[2][n7], BODY_Y[2][n7], face);
            } else if (phase == 4 || phase == 6 || phase == 7) {
                int n8 = (int)(l2 * 10L / 1000L % 2L);
                BrolyZUltimateMeteor215.draw(q_02, 3, n8, bossX, bossY, BODY_X[3][n8], BODY_Y[3][n8], face);
            } else if (phase == 8) {
                int n9 = BrolyZUltimateMeteor215.frame(l2, 15, 6);
                BrolyZUltimateMeteor215.draw(q_02, 4, n9, bossX, bossY, BODY_X[4][n9], BODY_Y[4][n9], face);
            }
        }
        BrolyZUltimateMeteor215.ball(q_02, System.currentTimeMillis());
        if (phase == 6) {
            BrolyZUltimateMeteor215.impactExplosion(q_02, l2, impactX, impactY);
        }
        return true;
    }

    public static synchronized void paintCinema(q_0 q_02) {
        Image image;
        if (q_02 == null || owner == null || !BrolyZUltimateMeteor215.eligible(owner)) {
            return;
        }
        long l2 = System.currentTimeMillis();
        boolean bl2 = false;
        if (phase == 1 || phase == 2 || phase == 4 && l2 - cinematicAt >= 3340L) {
            try {
                image = BrolyZUltimateMeteor215.nativeCamera(l2);
            }
            catch (Throwable throwable) {
                image = null;
            }
            bl2 = true;
        } else if (phase == 6) {
            image = BrolyZUltimateMeteor215.image(18, BrolyZUltimateMeteor215.frame(l2 - phaseAt, 14, 17));
        } else if (phase == 7) {
            image = BrolyZUltimateMeteor215.image(17, BrolyZUltimateMeteor215.frame(l2 - phaseAt, 5, 18));
        } else if ((phase == 3 || phase == 4) && cinematicAt > 0L && l2 - cinematicAt < 3340L) {
            image = BrolyZUltimateMeteor215.image(5, BrolyZUltimateMeteor215.frame(l2 - cinematicAt, 15, 50));
        } else {
            return;
        }
        if (image == null) {
            return;
        }
        try {
            int n2 = q_02.i();
            int n3 = q_02.j();
            if (n2 != 0 || n3 != 0) {
                q_02.e(-n2, -n3);
            }
            int n4 = ai_0.jZ > 0 ? ai_0.jZ : 540;
            int n5 = ai_0.ka > 0 ? ai_0.ka : 304;
            q_02.f(0, 0, n4, n5);
            if (face >= 0 || bl2) {
                q_02.a(image, n4 / 2, n5 / 2, 3);
            } else {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, (n4 - image.getWidth()) / 2, (n5 - image.getHeight()) / 2, 20);
            }
            if (n2 != 0 || n3 != 0) {
                q_02.e(n2, n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        nativeZoomKey = -1;
    }
}

