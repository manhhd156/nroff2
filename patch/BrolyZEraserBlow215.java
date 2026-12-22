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
import patch.BrolyZIntro215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;

public final class BrolyZEraserBlow215 {
    private static final int MAP = 215;
    private static final int RANGED = 0;
    private static final int MELEE = 1;
    private static final int NONE = -1;
    private static final int REQUIRED_LIGHTS = 12;
    private static final int REQUIRED_KI = 100;
    private static final int COST_KI = 50;
    private static final long COOLDOWN_MS = 30000L;
    private static final int TELE_DISTANCE = 100;
    private static final long TELE_SWITCH_MS = 112L;
    private static final long TELE_DURATION_MS = 224L;
    private static final int ANIM_FPS = 17;
    private static final int ANIM_FRAMES = 16;
    private static final int MELEE_SPHERE_START_FRAME = 8;
    private static final long MELEE_EXPLOSION_DELAY_MS = 90L;
    private static final int HIT_FPS = 15;
    private static final int[] HIT_FRAME_HOLD = new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 5, 1, 3, 1, 1};
    private static final int BULLET_SPEED = 1300;
    private static final long BULLET_LIFE_MS = 1650L;
    private static final int CONTACT_GAP = 43;
    private static final int CONTACT_RANGE_X = 65;
    private static final int CONTACT_RANGE_Y = 70;
    private static final int KNOCK_DISTANCE = 110;
    private static final int KNOCK_HEIGHT = 65;
    private static final long KNOCK_MS = 480L;
    private static final int[] START_OX = new int[]{25, 58, 48, 52, 56, 75, 77, 61, 23, 32, 17, 19, 19, 19, 18, 17};
    private static final int[] START_OY = new int[]{75, 79, 82, 80, 82, 88, 101, 83, 68, 70, 62, 64, 64, 64, 70, 70};
    private static final int[] HIT_OX = new int[]{61, 57, 54, 59, 55, 52, 58, 54, 51, 91, 17, 17, 19, 18, 17};
    private static final int[] HIT_OY = new int[]{62, 62, 62, 62, 62, 62, 62, 62, 62, 64, 64, 64, 64, 70, 70};
    private static final int[] TELE_OX = new int[]{24, 24, 22, 17};
    private static final int[] TELE_OY = new int[]{68, 68, 57, 58};
    private static final int[] SPHERE_OX = new int[]{63, 60, 59, 59, 59, 63};
    private static final int[] SPHERE_OY = new int[]{60, 60, 61, 61, 61, 61};
    private static final int[] EXP_OX = new int[]{110, 117, 123, 213, 220, 215, 219, 146, 123, 120, 79, 79, 53};
    private static final int[] EXP_OY = new int[]{118, 119, 129, 203, 233, 205, 209, 155, 158, 127, 127, 129, 116};
    private static final int[] HIT3_OX = new int[]{31, 36, 37, 45, 47, 48};
    private static final int[] HIT3_OY = new int[]{30, 36, 40, 47, 49, 52};
    private static final int[] IMPACT_OX = new int[]{209, 210, 208, 211, 210, 206, 138, 134, 97};
    private static final int[] IMPACT_OY = new int[]{191, 193, 191, 193, 193, 189, 92, 88, 88};
    private static final Image[] startImages = new Image[16];
    private static final Image[] hitImages = new Image[HIT_OX.length];
    private static final Image[] teleImages = new Image[4];
    private static final Image[] sphereImages = new Image[6];
    private static final Image[] explosionImages = new Image[13];
    private static final Image[] hit3Images = new Image[6];
    private static final Image[] impactImages = new Image[9];
    private static final Random RANDOM = new Random();
    private static c_0 owner;
    private static c_0 victim;
    private static int variant;
    private static long startAt;
    private static long phaseAt;
    private static long lastMotionAt;
    private static int startX;
    private static int castX;
    private static int castY;
    private static int castFace;
    private static int teleX;
    private static boolean teleMoved;
    private static boolean meleeResolved;
    private static boolean hitSequence;
    private static long hitAt;
    private static boolean bulletFired;
    private static boolean bulletActive;
    private static long bulletAt;
    private static int bulletStartX;
    private static int bulletX;
    private static int bulletY;
    private static int bulletFace;
    private static long impactAt;
    private static boolean impactExplosion;
    private static int impactX;
    private static int impactY;
    private static long meleeSphereAt;
    private static boolean meleeSphereStarted;
    private static long meleeExplosionAt;
    private static long victimLaunchAt;
    private static int victimFromX;
    private static int victimFromY;
    private static int victimLandX;
    private static int victimLandY;
    private static long oldStunUntil;
    private static Field stunUntil;
    private static Field anchorX;
    private static Field anchorY;
    private static int consumedLights;
    private static long nextReadyAt;

    private BrolyZEraserBlow215() {
    }

    public static synchronized void reset() {
        BrolyZEraserBlow215.releaseVictim(System.currentTimeMillis());
        owner = null;
        variant = -1;
        startAt = 0L;
        phaseAt = 0L;
        lastMotionAt = 0L;
        startX = 0;
        castX = 0;
        castY = 0;
        castFace = 1;
        teleX = 0;
        teleMoved = false;
        meleeResolved = false;
        hitSequence = false;
        hitAt = 0L;
        bulletFired = false;
        bulletActive = false;
        bulletAt = 0L;
        impactAt = 0L;
        impactExplosion = false;
        meleeSphereAt = 0L;
        meleeSphereStarted = false;
        meleeExplosionAt = 0L;
        victimLaunchAt = 0L;
        consumedLights = 0;
        nextReadyAt = 0L;
    }

    public static boolean eligibleForTest(int n2, int n3, int n4, long l2, long l3, boolean bl2, int n5) {
        return (long)n2 - (long)n3 >= 12L && n4 >= 100 && l2 >= l3 && !bl2 && Math.abs(n5) <= 80;
    }

    public static boolean chooseRangedForTest(Random random) {
        return random.nextBoolean();
    }

    public static int teleportDestinationForTest(int n2, int n3, int n4) {
        int n5 = Math.max(32, n4 - 32);
        int n6 = n2 - (n3 < 0 ? -1 : 1) * 100;
        return Math.max(32, Math.min(n5, n6));
    }

    public static long cooldownForTest() {
        return 30000L;
    }

    public static int requiredLightsForTest() {
        return 12;
    }

    public static int requiredKiForTest() {
        return 100;
    }

    public static int costKiForTest() {
        return 50;
    }

    public static long teleportDurationForTest() {
        return 224L;
    }

    public static int rangedFrameCountForTest() {
        return 16;
    }

    public static int meleeHitFrameCountForTest() {
        return HIT_OX.length;
    }

    public static long bulletLaunchForTest() {
        return 871L;
    }

    public static long hitDurationForTest() {
        int n2 = 0;
        for (int i = 0; i < HIT_FRAME_HOLD.length; ++i) {
            n2 += HIT_FRAME_HOLD[i];
        }
        return (long)n2 * 1000L / 15L;
    }

    public static int meleeSphereFrameForTest(long l2, long l3, long l4) {
        if (l3 <= 0L || l2 < l3 || l4 > 0L && l2 >= l4 + 90L) {
            return -1;
        }
        int n2 = (int)((l2 - l3) * 17L / 1000L);
        return n2 < sphereImages.length ? n2 : -1;
    }

    public static int meleeExplosionFrameForTest(long l2, long l3) {
        if (l3 <= 0L) {
            return -1;
        }
        long l4 = l2 - l3 - 90L;
        if (l4 < 0L) {
            return -1;
        }
        int n2 = (int)(l4 * 22L / 1000L);
        return n2 < explosionImages.length ? n2 : -1;
    }

    public static int activeVariantForTest() {
        return variant;
    }

    public static boolean bulletActiveForTest() {
        return bulletActive;
    }

    public static synchronized int consumedLightsForTest() {
        return consumedLights;
    }

    public static synchronized boolean readyFor(c_0 c_02, c_0 c_03, int n2, long l2, boolean bl2, int n3) {
        return c_02 != null && c_03 != null && !BrolyZEraserBlow215.activeFor(c_02) && BrolyZEraserBlow215.eligibleForTest(n2, consumedLights, BrolyZKiEnergy215.currentKi(), l2, nextReadyAt, bl2, DH23Access.ypos(c_03) - n3);
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, int n5, boolean bl2, boolean bl3) {
        if (!(ba.pU == 215 && c_02 != null && c_03 != null && !BrolyZEraserBlow215.activeFor(c_02) && BrolyZWorldBoss215.isBossActor(c_02) && BrolyZIntro215.isFinished() && DH23Access.alive(c_02) && DH23Access.alive(c_03) && DH23Access.hp(c_03) > 0L)) {
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyZEraserBlow215.reset();
        }
        if (!BrolyZEraserBlow215.eligibleForTest(n5, consumedLights, BrolyZKiEnergy215.currentKi(), l2, nextReadyAt, bl2, DH23Access.ypos(c_03) - n3)) {
            return false;
        }
        if (!BrolyZKiEnergy215.spend(50)) {
            return false;
        }
        owner = c_02;
        variant = bl3 ? 0 : 1;
        startAt = l2;
        phaseAt = bl3 ? l2 + 224L : l2;
        lastMotionAt = l2;
        startX = n2;
        castX = n2;
        castY = n3;
        int n6 = DH23Access.x(c_03) - n2;
        castFace = n6 > 0 ? 1 : (n6 < 0 ? -1 : (n4 < 0 ? -1 : 1));
        teleX = BrolyZEraserBlow215.teleportDestinationForTest(n2, castFace, ba.pM);
        teleMoved = false;
        meleeResolved = false;
        hitSequence = false;
        hitAt = 0L;
        bulletFired = false;
        meleeSphereAt = 0L;
        meleeSphereStarted = false;
        meleeExplosionAt = 0L;
        consumedLights = n5;
        nextReadyAt = l2 + 30000L;
        return true;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && owner == c_02 && variant != -1;
    }

    private static int clampX(int n2) {
        return Math.max(32, Math.min(Math.max(32, ba.pM - 32), n2));
    }

    private static int baseFrame(long l2) {
        return (int)Math.min(16L, Math.max(0L, l2) * 17L / 1000L);
    }

    private static int hitFrame(long l2) {
        if (l2 < 0L) {
            return 0;
        }
        long l3 = l2 * 15L / 1000L;
        for (int i = 0; i < HIT_FRAME_HOLD.length; ++i) {
            if (l3 < (long)HIT_FRAME_HOLD[i]) {
                return i;
            }
            l3 -= (long)HIT_FRAME_HOLD[i];
        }
        return HIT_FRAME_HOLD.length;
    }

    private static Field findField(String string, Class clazz) {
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

    private static void positionVictim(c_0 c_02, int n2, int n3) {
        if (c_02 == null) {
            return;
        }
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        try {
            if (anchorX == null) {
                anchorX = BrolyZEraserBlow215.findField("g", Integer.TYPE);
            }
            if (anchorY == null) {
                anchorY = BrolyZEraserBlow215.findField("h", Integer.TYPE);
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

    private static void stunVictim(long l2) {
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
                stunUntil = BrolyZEraserBlow215.findField("blackRoseStunUntil", Long.TYPE);
            }
            if (stunUntil != null) {
                stunUntil.setLong(victim, Math.max(stunUntil.getLong(victim), l2 + 230L));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void releaseVictim(long l2) {
        if (victim != null) {
            try {
                if (stunUntil == null) {
                    stunUntil = BrolyZEraserBlow215.findField("blackRoseStunUntil", Long.TYPE);
                }
                if (stunUntil != null) {
                    stunUntil.setLong(victim, Math.max(l2, oldStunUntil));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        victim = null;
        victimLaunchAt = 0L;
    }

    private static void catchVictim(c_0 c_02, long l2) {
        victim = c_02;
        try {
            if (stunUntil == null) {
                stunUntil = BrolyZEraserBlow215.findField("blackRoseStunUntil", Long.TYPE);
            }
            oldStunUntil = stunUntil == null ? 0L : stunUntil.getLong(c_02);
        }
        catch (Throwable throwable) {
            oldStunUntil = 0L;
        }
        BrolyZEraserBlow215.stunVictim(l2);
    }

    private static void beginHit(c_0 c_02, long l2) {
        hitSequence = true;
        hitAt = l2;
        if (!meleeSphereStarted) {
            meleeSphereStarted = true;
            meleeSphereAt = l2;
        }
        BrolyZEraserBlow215.catchVictim(c_02, l2);
        BrolyZDamage215.eraserBlow(c_02);
        impactAt = l2;
        impactExplosion = false;
        impactX = DH23Access.x(c_02);
        impactY = DH23Access.ypos(c_02) - 29;
        meleeExplosionAt = l2 + 90L;
    }

    private static void advanceMelee(c_0 c_02, c_0 c_03, long l2, int n2) {
        long l3 = Math.max(0L, Math.min(100L, l2 - lastMotionAt));
        lastMotionAt = l2;
        if (c_03 == null || !DH23Access.alive(c_03) || n2 < 6 || n2 > 10) {
            return;
        }
        int n3 = (DH23Access.x(c_03) - castX) * castFace;
        int n4 = n3 - 43;
        if (n4 <= 0) {
            return;
        }
        int n5 = n2 <= 7 ? 800 : 500;
        int n6 = Math.max(1, (int)(l3 * (long)n5 / 1000L));
        castX = BrolyZEraserBlow215.clampX(castX + castFace * Math.min(n4, n6));
        BrolyZChase215.setAttackFeetX(c_02, castX);
    }

    private static void startBullet(long l2) {
        bulletFired = true;
        bulletActive = true;
        bulletAt = l2;
        bulletFace = castFace;
        bulletX = bulletStartX = castX + castFace * 53;
        bulletY = castY - 33;
    }

    private static void startLaunch(long l2) {
        if (victim == null || victimLaunchAt != 0L) {
            return;
        }
        victimFromX = DH23Access.x(victim);
        victimFromY = DH23Access.ypos(victim);
        victimLandX = BrolyZEraserBlow215.clampX(victimFromX + castFace * 110);
        victimLandY = BrolyZChase215.groundAt(victimLandX, castY);
        if (victimLandY > ba.pN - 18 || victimLandY < castY - 40) {
            victimLandY = castY;
        }
        victimLaunchAt = l2;
    }

    private static void updateVictim(long l2) {
        if (victim == null) {
            return;
        }
        if (!DH23Access.alive(victim)) {
            BrolyZEraserBlow215.releaseVictim(l2);
            return;
        }
        if (victimLaunchAt == 0L) {
            int n2 = BrolyZEraserBlow215.hitFrame(l2 - hitAt);
            int n3 = n2 < 3 ? 58 : (n2 < 6 ? 62 : 65);
            BrolyZEraserBlow215.positionVictim(victim, BrolyZEraserBlow215.clampX(castX + castFace * n3), castY - 25);
            BrolyZEraserBlow215.stunVictim(l2);
            return;
        }
        double d2 = Math.max(0.0, Math.min(1.0, (double)(l2 - victimLaunchAt) / 480.0));
        int n4 = victimFromX + (int)Math.round((double)(victimLandX - victimFromX) * d2);
        int n5 = victimFromY + (int)Math.round((double)(victimLandY - victimFromY) * d2 - 260.0 * d2 * (1.0 - d2));
        BrolyZEraserBlow215.positionVictim(victim, n4, n5);
        BrolyZEraserBlow215.stunVictim(l2);
        if (d2 >= 1.0) {
            BrolyZEraserBlow215.positionVictim(victim, victimLandX, victimLandY);
            BrolyZEraserBlow215.releaseVictim(l2);
        }
    }

    public static synchronized boolean tickActive(c_0 c_02, c_0 c_03, long l2) {
        if (!BrolyZEraserBlow215.activeFor(c_02)) {
            return false;
        }
        if (variant == 0) {
            long l3 = l2 - startAt;
            if (!teleMoved && l3 >= 112L) {
                castX = teleX;
                BrolyZChase215.setAttackFeetX(c_02, castX);
                teleMoved = true;
            }
            long l4 = l2 - phaseAt;
            if (!bulletFired && l4 >= 647L) {
                BrolyZEraserBlow215.startBullet(phaseAt + 647L);
            }
            if (l4 >= 941L) {
                variant = -1;
            }
            return variant != -1;
        }
        if (hitSequence) {
            int n2 = BrolyZEraserBlow215.hitFrame(l2 - hitAt);
            if (n2 >= 10 && victimLaunchAt == 0L) {
                BrolyZEraserBlow215.startLaunch(l2);
            }
            BrolyZEraserBlow215.updateVictim(l2);
            if (n2 >= HIT_FRAME_HOLD.length && victim == null) {
                variant = -1;
            }
            return variant != -1;
        }
        long l5 = l2 - phaseAt;
        int n3 = BrolyZEraserBlow215.baseFrame(l5);
        BrolyZEraserBlow215.advanceMelee(c_02, c_03, l2, n3);
        if (n3 >= 8 && !meleeSphereStarted) {
            meleeSphereStarted = true;
            meleeSphereAt = phaseAt + 470L;
        }
        if (!meleeResolved && n3 >= 10) {
            meleeResolved = true;
            if (c_03 != null && DH23Access.alive(c_03) && DH23Access.hp(c_03) > 0L && Math.abs(DH23Access.x(c_03) - castX) <= 65 && Math.abs(DH23Access.ypos(c_03) - castY) <= 70 && (DH23Access.x(c_03) - castX) * castFace >= -15) {
                BrolyZEraserBlow215.beginHit(c_03, l2);
                return true;
            }
        }
        if (n3 >= 16) {
            variant = -1;
        }
        return variant != -1;
    }

    public static synchronized void updateProjectile(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_02 != owner || !bulletActive) {
            return;
        }
        long l3 = Math.max(0L, l2 - bulletAt);
        int n2 = bulletStartX + bulletFace * (int)Math.min(3000L, l3 * 1300L / 1000L);
        if (c_03 != null && DH23Access.alive(c_03) && DH23Access.hp(c_03) > 0L) {
            int n3 = DH23Access.x(c_03);
            int n4 = DH23Access.ypos(c_03) - 26;
            if (n3 >= Math.min(bulletX, n2) - 42 && n3 <= Math.max(bulletX, n2) + 42 && Math.abs(n4 - bulletY) <= 70) {
                bulletActive = false;
                impactAt = l2;
                impactExplosion = true;
                impactX = n3;
                impactY = n4;
                BrolyZDamage215.eraserBlow(c_03);
                try {
                    c_03.blackRoseSpecialStunPulse();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                return;
            }
        }
        bulletX = n2;
        if (l3 >= 1650L || n2 < 0 || n2 > ba.pM) {
            bulletActive = false;
        }
    }

    private static String path(String string, int n2) {
        return "/brolyz215/eraser/" + string + "/frame_" + (n2 < 10 ? "00" : "0") + n2 + ".png";
    }

    private static Image load(Image[] imageArray, String string, int n2) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            try {
                imageArray[n2] = Image.createImage((String)BrolyZEraserBlow215.path(string, n2));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return imageArray[n2];
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6) {
        if (image == null) {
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
        if (q_02 == null || !BrolyZEraserBlow215.activeFor(c_02)) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        if (variant == 0 && l2 - startAt < 224L) {
            int n2 = (int)Math.min(3L, Math.max(0L, l2 - startAt) * 18L / 1000L);
            BrolyZEraserBlow215.draw(q_02, BrolyZEraserBlow215.load(teleImages, "Tele", n2), n2 < 2 ? startX : teleX, castY, TELE_OX[n2], TELE_OY[n2], castFace);
            return true;
        }
        if (hitSequence) {
            int n3 = BrolyZEraserBlow215.hitFrame(l2 - hitAt);
            if (n3 < HIT_OX.length) {
                BrolyZEraserBlow215.draw(q_02, BrolyZEraserBlow215.load(hitImages, "Acertou", n3), castX, castY, HIT_OX[n3], HIT_OY[n3], castFace);
            }
            return true;
        }
        int n4 = BrolyZEraserBlow215.baseFrame(l2 - phaseAt);
        if (n4 < 16) {
            BrolyZEraserBlow215.draw(q_02, BrolyZEraserBlow215.load(startImages, "Start", n4), castX, castY, START_OX[n4], START_OY[n4], castFace);
        }
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02) {
        int n2;
        int n3;
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (bulletActive) {
            long l3 = Math.max(0L, l2 - bulletAt);
            int n4 = (int)(l3 * 17L / 1000L % (long)sphereImages.length);
            n3 = bulletStartX + bulletFace * (int)Math.min(3000L, l3 * 1300L / 1000L);
            BrolyZEraserBlow215.draw(q_02, BrolyZEraserBlow215.load(sphereImages, "Sphere", n4), n3, bulletY, SPHERE_OX[n4], SPHERE_OY[n4], bulletFace);
        }
        if ((n2 = BrolyZEraserBlow215.meleeSphereFrameForTest(l2, meleeSphereAt, hitAt)) >= 0) {
            BrolyZEraserBlow215.draw(q_02, BrolyZEraserBlow215.load(sphereImages, "Sphere", n2), castX + castFace * 53, castY - 33, SPHERE_OX[n2], SPHERE_OY[n2], castFace);
        } else if (meleeSphereAt > 0L) {
            meleeSphereAt = 0L;
        }
        if (meleeExplosionAt > 0L) {
            int n5 = BrolyZEraserBlow215.meleeExplosionFrameForTest(l2, hitAt);
            if (n5 >= 0) {
                BrolyZEraserBlow215.draw(q_02, BrolyZEraserBlow215.load(explosionImages, "Explosion", n5), impactX, impactY, EXP_OX[n5], EXP_OY[n5], 1);
            } else if (l2 >= meleeExplosionAt) {
                meleeExplosionAt = 0L;
            }
        }
        if (impactAt > 0L) {
            long l4 = l2 - impactAt;
            n3 = impactExplosion ? 22 : 25;
            int n6 = impactExplosion ? explosionImages.length : impactImages.length;
            int n7 = (int)(l4 * (long)n3 / 1000L);
            if (l4 < 0L || n7 >= n6) {
                impactAt = 0L;
            } else {
                if (impactExplosion) {
                    BrolyZEraserBlow215.draw(q_02, BrolyZEraserBlow215.load(explosionImages, "Explosion", n7), impactX, impactY, EXP_OX[n7], EXP_OY[n7], 1);
                } else {
                    BrolyZEraserBlow215.draw(q_02, BrolyZEraserBlow215.load(impactImages, "Impact", n7), impactX, impactY, IMPACT_OX[n7], IMPACT_OY[n7], 1);
                }
                int n8 = (int)(l4 * 18L / 1000L);
                if (n8 < hit3Images.length) {
                    BrolyZEraserBlow215.draw(q_02, BrolyZEraserBlow215.load(hit3Images, "Hit3", n8), impactX, impactY, HIT3_OX[n8], HIT3_OY[n8], 1);
                }
            }
        }
    }

    static {
        variant = -1;
        castFace = 1;
    }
}

