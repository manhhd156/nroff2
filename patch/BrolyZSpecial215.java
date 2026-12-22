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
import javax.microedition.lcdui.Image;
import patch.BrolyZAerialSpecial215;
import patch.BrolyZChase215;
import patch.BrolyZDamage215;
import patch.BrolyZEraserBlow215;
import patch.BrolyZIntro215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;

public final class BrolyZSpecial215 {
    private static final int MAP = 215;
    private static final int REQUIRED_KI = 100;
    private static final int COST_KI = 50;
    private static final long COOLDOWN_MS = 30000L;
    private static final int REQUIRED_LIGHT_CHAINS = 8;
    private static final int TELE_DISTANCE = 150;
    private static final int TELE_FPS = 18;
    private static final long TELE_MS = 224L;
    private static final long TELE_SWITCH_MS = 112L;
    private static final int FPS = 15;
    private static final long PT1_MS = 133L;
    private static final long PT2_MS = 1000L;
    private static final long FINAL_MS = 133L;
    private static final long TOTAL_MS = 1266L;
    private static final int SHOT_COUNT = 7;
    private static final long SHOT_INTERVAL_MS = 150L;
    private static final long SHOT_MS = 133L;
    private static final int BULLET_SPEED = 1500;
    private static final long BULLET_LIFETIME_MS = 1400L;
    private static final int BULLET_HIT_RADIUS_X = 32;
    private static final int BULLET_HIT_RADIUS_Y = 54;
    private static final String[] POSES = new String[]{"Special_Pt1", "Special_Pt2", "Special_Final"};
    private static final int[] POSE_COUNT = new int[]{2, 3, 2};
    private static final int[][] OX = new int[][]{{23, 20}, {20, 20, 20}, {20, 18}};
    private static final int[][] OY = new int[][]{{74, 76}, {76, 76, 76}, {76, 74}};
    private static final int[] TELE_OX = new int[]{24, 24, 22, 17};
    private static final int[] TELE_OY = new int[]{68, 68, 57, 58};
    private static final int[] BULLET_OX = new int[]{25, 26, 27, 23};
    private static final int[] BULLET_OY = new int[]{25, 27, 28, 24};
    private static final int[] FLASH_OX = new int[]{9, 12, 12, 15, 18, 19};
    private static final int[] FLASH_OY = new int[]{7, 12, 21, 25, 34, 28};
    private static final int[] EXPLOSION_OX = new int[]{45, 63, 71, 72, 74, 72, 74, 57, 35, 35, 33, 35};
    private static final int[] EXPLOSION_OY = new int[]{46, 75, 90, 93, 92, 92, 45, 44, 45, 43, 43, 44};
    private static final int[] HIT_OX = new int[]{31, 36, 37, 45, 47, 48};
    private static final int[] HIT_OY = new int[]{30, 36, 40, 47, 49, 52};
    private static final int[] DUST_OX = new int[]{27, 28, 50, 57, 65, 70, 71, 72, 74, 68, 76, 80, 87, 91, 97, 103, 108, 118, 122, 127};
    private static final int[] DUST_OY = new int[]{11, 11, 17, 24, 37, 45, 45, 47, 50, 19, 13, 13, 14, 14, 12, 12, 8, 8, 4, 4};
    private static final Image[][] poseImages = new Image[3][];
    private static final Image[] teleportImages = new Image[4];
    private static final Image[] bulletImages = new Image[4];
    private static final Image[] flashImages = new Image[6];
    private static final Image[] dustImages = new Image[20];
    private static final Image[] explosionImages = new Image[12];
    private static final Image[] hitImages = new Image[6];
    private static c_0 owner;
    private static boolean casting;
    private static int shotsFired;
    private static long castAt;
    private static int initialCastX;
    private static int castX;
    private static int castY;
    private static int castFace;
    private static int teleportX;
    private static boolean teleported;
    private static int consumedLightCount;
    private static long nextReadyAt;
    private static final boolean[] bulletActive;
    private static final long[] bulletAt;
    private static final int[] bulletStartX;
    private static final int[] bulletX;
    private static final int[] bulletY;
    private static final int[] bulletFace;
    private static final long[] flashAt;
    private static final int[] flashX;
    private static final int[] flashY;
    private static final long[] dustAt;
    private static final int[] dustX;
    private static final int[] dustY;
    private static final int[] dustFace;
    private static final long[] impactAt;
    private static final int[] impactX;
    private static final int[] impactY;

    private BrolyZSpecial215() {
    }

    public static synchronized void reset() {
        owner = null;
        casting = false;
        shotsFired = 0;
        castAt = 0L;
        initialCastX = 0;
        castX = 0;
        castY = 0;
        castFace = 1;
        teleportX = 0;
        teleported = false;
        consumedLightCount = 0;
        nextReadyAt = 0L;
        for (int i = 0; i < 7; ++i) {
            BrolyZSpecial215.bulletActive[i] = false;
            BrolyZSpecial215.bulletAt[i] = 0L;
            BrolyZSpecial215.bulletStartX[i] = 0;
            BrolyZSpecial215.bulletX[i] = 0;
            BrolyZSpecial215.bulletY[i] = 0;
            BrolyZSpecial215.bulletFace[i] = 1;
            BrolyZSpecial215.flashAt[i] = 0L;
            BrolyZSpecial215.dustAt[i] = 0L;
            BrolyZSpecial215.dustFace[i] = 1;
            BrolyZSpecial215.impactAt[i] = 0L;
        }
    }

    public static boolean eligibleForTest(int n2, int n3, int n4, long l2, long l3, boolean bl2) {
        return (long)n2 - (long)n3 >= 8L && n4 >= 100 && l2 >= l3 && !bl2;
    }

    public static int requiredLightChainsForTest() {
        return 8;
    }

    public static int requiredKiForTest() {
        return 100;
    }

    public static int costKiForTest() {
        return 50;
    }

    public static long cooldownForTest() {
        return 30000L;
    }

    public static int bulletSpeedForTest() {
        return 1500;
    }

    public static int shotCountForTest() {
        return 7;
    }

    public static long shotIntervalForTest() {
        return 150L;
    }

    public static int shotsFiredForTest() {
        return shotsFired;
    }

    public static long shotAtForTest() {
        return 133L;
    }

    public static long shotAtForTest(int n2) {
        return 133L + (long)n2 * 150L;
    }

    public static long poseDurationForTest() {
        return 1266L;
    }

    public static long teleportDurationForTest() {
        return 224L;
    }

    public static long teleportSwitchForTest() {
        return 112L;
    }

    public static int teleportFrameForTest(long l2) {
        return (int)Math.min(3L, Math.max(0L, l2) * 18L / 1000L);
    }

    public static int teleportDestinationForTest(int n2, int n3, int n4) {
        int n5 = 32;
        int n6 = Math.max(n5, n4 - n5);
        return Math.max(n5, Math.min(n6, n2 - (n3 < 0 ? -1 : 1) * 150));
    }

    public static long fullShotAtForTest() {
        return 357L;
    }

    public static long fullLastShotAtForTest() {
        return 224L + BrolyZSpecial215.shotAtForTest(6);
    }

    public static long fullCastDurationForTest() {
        return 1490L;
    }

    public static int projectileDistanceForTest(long l2) {
        return (int)Math.min(3000L, Math.max(0L, l2) * 1500L / 1000L);
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, int n5, boolean bl2) {
        if (!BrolyZSpecial215.eligibleForTest(n5, consumedLightCount, BrolyZKiEnergy215.currentKi(), l2, nextReadyAt, bl2)) {
            return false;
        }
        return BrolyZSpecial215.tryStartSelected(c_02, c_03, l2, n2, n3, n4, n5, bl2);
    }

    static synchronized boolean tryStartSelected(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, int n5, boolean bl2) {
        if (!(ba.pU == 215 && c_02 != null && c_03 != null && !casting && BrolyZWorldBoss215.isBossActor(c_02) && BrolyZIntro215.isFinished() && DH23Access.alive(c_02) && DH23Access.alive(c_03) && DH23Access.hp(c_03) > 0L)) {
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyZSpecial215.reset();
        }
        if (bl2 || BrolyZKiEnergy215.currentKi() < 100 || Math.abs(DH23Access.ypos(c_03) - n3) > 80) {
            return false;
        }
        if (!BrolyZKiEnergy215.spend(50)) {
            return false;
        }
        owner = c_02;
        casting = true;
        shotsFired = 0;
        castAt = l2;
        initialCastX = n2;
        castX = n2;
        castY = n3;
        castFace = n4 < 0 ? -1 : 1;
        teleportX = BrolyZSpecial215.teleportDestinationForTest(n2, castFace, ba.pM);
        teleported = false;
        consumedLightCount = n5;
        nextReadyAt = l2 + 30000L;
        return true;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && c_02 == owner && casting;
    }

    private static int projectileAt(int n2, long l2) {
        long l3 = Math.max(0L, l2 - bulletAt[n2]);
        return bulletStartX[n2] + bulletFace[n2] * BrolyZSpecial215.projectileDistanceForTest(l3);
    }

    public static boolean crossesTargetForTest(int n2, int n3, int n4, int n5, int n6) {
        return n5 >= Math.min(n2, n3) - 32 && n5 <= Math.max(n2, n3) + 32 && Math.abs(n6 - n4) <= 54;
    }

    private static void shoot(int n2, long l2) {
        if (n2 < 0 || n2 >= 7) {
            return;
        }
        BrolyZSpecial215.bulletStartX[n2] = castX + castFace * 49;
        BrolyZSpecial215.bulletX[n2] = bulletStartX[n2];
        BrolyZSpecial215.bulletY[n2] = castY - 50;
        BrolyZSpecial215.bulletFace[n2] = castFace;
        BrolyZSpecial215.bulletAt[n2] = l2;
        BrolyZSpecial215.bulletActive[n2] = true;
        BrolyZSpecial215.flashAt[n2] = l2;
        BrolyZSpecial215.flashX[n2] = bulletStartX[n2];
        BrolyZSpecial215.flashY[n2] = bulletY[n2];
        BrolyZSpecial215.dustAt[n2] = l2;
        BrolyZSpecial215.dustX[n2] = castX;
        BrolyZSpecial215.dustY[n2] = castY;
        BrolyZSpecial215.dustFace[n2] = castFace;
    }

    public static synchronized boolean tickActive(c_0 c_02, long l2) {
        if (!BrolyZSpecial215.activeFor(c_02)) {
            return false;
        }
        long l3 = Math.max(0L, l2 - castAt);
        if (!teleported && l3 >= 112L) {
            castX = teleportX;
            BrolyZChase215.setAttackFeetX(c_02, teleportX);
            teleported = true;
        }
        while (shotsFired < 7 && l3 >= 224L + BrolyZSpecial215.shotAtForTest(shotsFired)) {
            int n2;
            ++shotsFired;
            BrolyZSpecial215.shoot(n2, castAt + 224L + BrolyZSpecial215.shotAtForTest(n2));
        }
        if (l3 >= BrolyZSpecial215.fullCastDurationForTest()) {
            casting = false;
        }
        return casting;
    }

    public static synchronized void updateProjectile(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || owner != c_02) {
            return;
        }
        for (int i = 0; i < 7; ++i) {
            int n2;
            int n3;
            if (!bulletActive[i]) continue;
            int n4 = BrolyZSpecial215.projectileAt(i, l2);
            if (c_03 != null && c_03 != c_02 && DH23Access.alive(c_03) && DH23Access.hp(c_03) > 0L && BrolyZSpecial215.crossesTargetForTest(bulletX[i], n4, bulletY[i], n3 = DH23Access.x(c_03), n2 = DH23Access.ypos(c_03) - 26)) {
                BrolyZDamage215.specialGround(c_03);
                try {
                    c_03.blackRoseSpecialStunPulse();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                BrolyZSpecial215.impactAt[i] = l2;
                BrolyZSpecial215.impactX[i] = n3;
                BrolyZSpecial215.impactY[i] = n2;
                BrolyZSpecial215.bulletActive[i] = false;
                continue;
            }
            BrolyZSpecial215.bulletX[i] = n4;
            if (l2 - bulletAt[i] < 1400L && bulletX[i] >= 0 && bulletX[i] <= ba.pM) continue;
            BrolyZSpecial215.bulletActive[i] = false;
        }
    }

    private static String path(String string, String string2, int n2) {
        String string3 = n2 < 10 ? "00" + n2 : "0" + n2;
        return "/brolyz215/" + string + "/" + string2 + "/frame_" + string3 + ".png";
    }

    private static Image load(Image[] imageArray, String string, String string2, int n2) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            try {
                imageArray[n2] = Image.createImage((String)BrolyZSpecial215.path(string, string2, n2));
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
        int n2;
        int n3;
        if (q_02 == null || !BrolyZSpecial215.activeFor(c_02)) {
            return false;
        }
        long l2 = Math.max(0L, System.currentTimeMillis() - castAt);
        if (l2 < 224L) {
            int n4 = BrolyZSpecial215.teleportFrameForTest(l2);
            int n5 = n4 < 2 ? initialCastX : teleportX;
            BrolyZSpecial215.draw(q_02, BrolyZSpecial215.load(teleportImages, "player", "Teletransporte_Chao", n4), n5, castY, TELE_OX[n4], TELE_OY[n4], castFace);
            return true;
        }
        if ((l2 -= 224L) < 133L) {
            n3 = 0;
            n2 = (int)Math.min(1L, l2 * 15L / 1000L);
        } else if (l2 < 1133L) {
            n3 = 1;
            n2 = (int)((l2 - 133L) * 15L / 1000L % 3L);
        } else {
            n3 = 2;
            n2 = (int)Math.min(1L, (l2 - 133L - 1000L) * 15L / 1000L);
        }
        if (poseImages[n3] == null) {
            BrolyZSpecial215.poseImages[n3] = new Image[POSE_COUNT[n3]];
        }
        BrolyZSpecial215.draw(q_02, BrolyZSpecial215.load(poseImages[n3], "player", POSES[n3], n2), castX, castY, OX[n3][n2], OY[n3][n2], castFace);
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02) {
        int n2;
        int n3;
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        BrolyZAerialSpecial215.renderEffects(q_02);
        BrolyZEraserBlow215.renderEffects(q_02);
        long l2 = System.currentTimeMillis();
        for (n3 = 0; n3 < 7; ++n3) {
            int n4;
            if (!bulletActive[n3] || (n4 = (int)((l2 - bulletAt[n3]) * 12L / 1000L % 4L)) < 0 || n4 >= bulletImages.length) continue;
            BrolyZSpecial215.draw(q_02, BrolyZSpecial215.load(bulletImages, "special", "Projectile", n4), BrolyZSpecial215.projectileAt(n3, l2), bulletY[n3], BULLET_OX[n4], BULLET_OY[n4], bulletFace[n3]);
        }
        for (n3 = 0; n3 < flashAt.length; ++n3) {
            long l3 = l2 - flashAt[n3];
            if (flashAt[n3] <= 0L || l3 < 0L) continue;
            n2 = (int)(l3 * 26L / 1000L);
            if (n2 >= flashImages.length) {
                BrolyZSpecial215.flashAt[n3] = 0L;
                continue;
            }
            BrolyZSpecial215.draw(q_02, BrolyZSpecial215.load(flashImages, "special", "Flash", n2), flashX[n3], flashY[n3], FLASH_OX[n2], FLASH_OY[n2], 1);
        }
        for (n3 = 0; n3 < 7; ++n3) {
            if (dustAt[n3] <= 0L) continue;
            long l4 = l2 - dustAt[n3];
            n2 = (int)(l4 * 24L / 1000L);
            if (n2 >= dustImages.length) {
                BrolyZSpecial215.dustAt[n3] = 0L;
                continue;
            }
            if (n2 < 0) continue;
            BrolyZSpecial215.draw(q_02, BrolyZSpecial215.load(dustImages, "special", "Dust", n2), dustX[n3], dustY[n3], DUST_OX[n2], DUST_OY[n2], dustFace[n3]);
        }
        for (n3 = 0; n3 < 7; ++n3) {
            int n5;
            if (impactAt[n3] <= 0L) continue;
            long l5 = l2 - impactAt[n3];
            n2 = (int)(l5 * 22L / 1000L);
            if (n2 >= explosionImages.length) {
                BrolyZSpecial215.impactAt[n3] = 0L;
                continue;
            }
            if (n2 >= 0) {
                BrolyZSpecial215.draw(q_02, BrolyZSpecial215.load(explosionImages, "special", "Explosion", n2), impactX[n3], impactY[n3], EXPLOSION_OX[n2], EXPLOSION_OY[n2], 1);
            }
            if ((n5 = (int)(l5 * 18L / 1000L)) < 0 || n5 >= hitImages.length) continue;
            BrolyZSpecial215.draw(q_02, BrolyZSpecial215.load(hitImages, "effects", "Hit3", n5), impactX[n3], impactY[n3], HIT_OX[n5], HIT_OY[n5], 1);
        }
    }

    public static synchronized boolean projectileActiveForTest() {
        for (int i = 0; i < 7; ++i) {
            if (!bulletActive[i]) continue;
            return true;
        }
        return false;
    }

    public static synchronized int projectileXForTest() {
        for (int i = 0; i < 7; ++i) {
            if (!bulletActive[i]) continue;
            return bulletX[i];
        }
        return 0;
    }

    public static synchronized int consumedLightsForTest() {
        return consumedLightCount;
    }

    static {
        castFace = 1;
        bulletActive = new boolean[7];
        bulletAt = new long[7];
        bulletStartX = new int[7];
        bulletX = new int[7];
        bulletY = new int[7];
        bulletFace = new int[7];
        flashAt = new long[7];
        flashX = new int[7];
        flashY = new int[7];
        dustAt = new long[7];
        dustX = new int[7];
        dustY = new int[7];
        dustFace = new int[7];
        impactAt = new long[7];
        impactX = new int[7];
        impactY = new int[7];
    }
}

