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
import patch.BrolyZChase215;
import patch.BrolyZDamage215;
import patch.BrolyZIntro215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;

public final class BrolyZAerialSpecial215 {
    private static final int MAP = 215;
    private static final int SHOTS = 4;
    private static final int REQUIRED_LIGHTS = 8;
    private static final int REQUIRED_KI = 100;
    private static final int COST_KI = 50;
    private static final long COOLDOWN_MS = 30000L;
    private static final long TELE_MS = 224L;
    private static final long SWITCH_MS = 112L;
    private static final long PT1_MS = 133L;
    private static final long PT2_MS = 600L;
    private static final long FINAL_MS = 133L;
    private static final long INTERVAL_MS = 180L;
    private static final long BULLET_LIFETIME_MS = 1400L;
    private static final int BULLET_SPEED = 1500;
    private static final int PALM_FORWARD = 38;
    private static final int PALM_UP = 36;
    private static final int COS30 = 866;
    private static final int SIN30 = 500;
    private static final int TAN30 = 577;
    private static final String[] POSES = new String[]{"Special_Aereo_Pt1", "Special_Aereo_Pt2", "Special_Aereo_Final"};
    private static final int[] COUNTS = new int[]{2, 3, 2};
    private static final int[][] OX = new int[][]{{24, 27}, {27, 27, 27}, {27, 26}};
    private static final int[][] OY = new int[][]{{79, 80}, {80, 80, 80}, {80, 76}};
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
    private static final Image[][] poseImages = new Image[3][];
    private static final Image[] teleImages = new Image[4];
    private static final Image[] bulletImages = new Image[4];
    private static final Image[] muzzleImages = new Image[6];
    private static final Image[] explosionImages = new Image[12];
    private static final Image[] hitImages = new Image[6];
    private static final Image[] crackImages = new Image[1];
    private static final Image[] rocksImages = new Image[9];
    private static final Image[] dustImages = new Image[9];
    private static c_0 owner;
    private static boolean casting;
    private static boolean teleported;
    private static long startedAt;
    private static long nextReadyAt;
    private static int consumedLights;
    private static int shotsFired;
    private static int fromX;
    private static int fromY;
    private static int castX;
    private static int castY;
    private static int castFace;
    private static final boolean[] bulletActive;
    private static final long[] bulletAt;
    private static final int[] bulletStartX;
    private static final int[] bulletStartY;
    private static final int[] bulletX;
    private static final int[] bulletY;
    private static final int[] bulletFace;
    private static final long[] impactAt;
    private static final int[] impactX;
    private static final int[] impactY;
    private static final boolean[] groundImpact;

    private BrolyZAerialSpecial215() {
    }

    public static synchronized void reset() {
        owner = null;
        casting = false;
        teleported = false;
        startedAt = 0L;
        nextReadyAt = 0L;
        consumedLights = 0;
        shotsFired = 0;
        for (int i = 0; i < 4; ++i) {
            BrolyZAerialSpecial215.bulletActive[i] = false;
            BrolyZAerialSpecial215.bulletAt[i] = 0L;
            BrolyZAerialSpecial215.impactAt[i] = 0L;
            BrolyZAerialSpecial215.groundImpact[i] = false;
        }
    }

    public static int shotCountForTest() {
        return 4;
    }

    public static int requiredLightsForTest() {
        return 8;
    }

    public static long cooldownForTest() {
        return 30000L;
    }

    public static long shotAtForTest(int n2) {
        return 357L + (long)n2 * 180L;
    }

    public static long totalDurationForTest() {
        return 1090L;
    }

    public static int teleportFrameForTest(long l2) {
        return (int)Math.min(3L, Math.max(0L, l2) * 18L / 1000L);
    }

    public static boolean eligibleForTest(int n2, int n3, int n4, long l2, long l3) {
        return n2 - n3 >= 8 && n4 >= 100 && l2 >= l3;
    }

    public static int[] aimForTest(int n2, int n3, int n4, int n5, int n6) {
        int n7 = n3 >= n2 ? 1 : -1;
        int n8 = 36;
        int n9 = Math.max(n8 * 2 + 1, n5);
        int n10 = 215;
        int n11 = n3 - n7 * n10;
        if (n11 < n8 || n11 > n9 - n8) {
            n7 = -n7;
            n11 = n3 - n7 * n10;
        }
        n11 = Math.max(n8, Math.min(n9 - n8, n11));
        int n12 = Math.max(1, n7 * (n3 - (n11 + n7 * 38)));
        int n13 = n4 - 26;
        int n14 = n13 + 36 - n12 * 577 / 1000;
        int n15 = Math.max(82, n6 - 115);
        n14 = Math.max(82, Math.min(n15, n14));
        int n16 = Math.max(1, (n13 + 36 - n14) * 1000 / 577);
        int n17 = n3 - n7 * (n16 + 38);
        if (n17 >= n8 && n17 <= n9 - n8) {
            n11 = n17;
        }
        return new int[]{n11, n14, n7};
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, boolean bl2) {
        if (!BrolyZAerialSpecial215.eligibleForTest(n4, consumedLights, BrolyZKiEnergy215.currentKi(), l2, nextReadyAt)) {
            return false;
        }
        return BrolyZAerialSpecial215.tryStartSelected(c_02, c_03, l2, n2, n3, n4, bl2);
    }

    static synchronized boolean tryStartSelected(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, boolean bl2) {
        if (ba.pU != 215 || c_02 == null || c_03 == null || casting || !BrolyZWorldBoss215.isBossActor(c_02) || !BrolyZIntro215.isFinished() || !DH23Access.alive(c_02) || !DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L || bl2 || Math.abs(DH23Access.ypos(c_03) - n3) > 80) {
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyZAerialSpecial215.reset();
        }
        if (BrolyZKiEnergy215.currentKi() < 100) {
            return false;
        }
        if (!BrolyZKiEnergy215.spend(50)) {
            return false;
        }
        int[] nArray = BrolyZAerialSpecial215.aimForTest(n2, DH23Access.x(c_03), DH23Access.ypos(c_03), ba.pM, ba.pN);
        owner = c_02;
        casting = true;
        teleported = false;
        startedAt = l2;
        nextReadyAt = l2 + 30000L;
        consumedLights = n4;
        shotsFired = 0;
        fromX = n2;
        fromY = n3;
        castX = nArray[0];
        castY = nArray[1];
        castFace = nArray[2];
        return true;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return casting && c_02 != null && c_02 == owner;
    }

    private static int flightX(int n2, long l2) {
        long l3 = Math.max(0L, l2 - bulletAt[n2]);
        return bulletStartX[n2] + bulletFace[n2] * (int)(l3 * 1500L * 866L / 1000000L);
    }

    private static int flightY(int n2, long l2) {
        long l3 = Math.max(0L, l2 - bulletAt[n2]);
        return bulletStartY[n2] + (int)(l3 * 1500L * 500L / 1000000L);
    }

    private static void shoot(int n2, long l2) {
        BrolyZAerialSpecial215.bulletStartX[n2] = castX + castFace * 38;
        BrolyZAerialSpecial215.bulletStartY[n2] = castY - 36;
        BrolyZAerialSpecial215.bulletX[n2] = bulletStartX[n2];
        BrolyZAerialSpecial215.bulletY[n2] = bulletStartY[n2];
        BrolyZAerialSpecial215.bulletFace[n2] = castFace;
        BrolyZAerialSpecial215.bulletAt[n2] = l2;
        BrolyZAerialSpecial215.bulletActive[n2] = true;
        BrolyZAerialSpecial215.impactAt[n2] = 0L;
        BrolyZAerialSpecial215.groundImpact[n2] = false;
    }

    public static synchronized boolean tickActive(c_0 c_02, long l2) {
        if (!BrolyZAerialSpecial215.activeFor(c_02)) {
            return false;
        }
        long l3 = Math.max(0L, l2 - startedAt);
        if (!teleported && l3 >= 112L) {
            BrolyZChase215.setAerialAttackFeet(c_02, castX, castY);
            BrolyZChase215.setSpecialFacing(c_02, castFace);
            teleported = true;
        }
        while (shotsFired < 4 && l3 >= BrolyZAerialSpecial215.shotAtForTest(shotsFired)) {
            BrolyZAerialSpecial215.shoot(shotsFired, startedAt + BrolyZAerialSpecial215.shotAtForTest(shotsFired));
            ++shotsFired;
        }
        if (l3 >= BrolyZAerialSpecial215.totalDurationForTest()) {
            casting = false;
            BrolyZChase215.resumeDescentAfterSpecial(c_02, l2);
            return true;
        }
        return true;
    }

    private static boolean segmentHits(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        int n10 = Math.max(1, Math.max(Math.abs(n4 - n2), Math.abs(n5 - n3)) / 6);
        for (int i = 0; i <= n10; ++i) {
            int n11 = n2 + (n4 - n2) * i / n10;
            int n12 = n3 + (n5 - n3) * i / n10;
            if (Math.abs(n11 - n6) > n8 || Math.abs(n12 - n7) > n9) continue;
            return true;
        }
        return false;
    }

    public static synchronized void updateProjectile(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_02 != owner || ba.pU != 215) {
            return;
        }
        for (int i = 0; i < 4; ++i) {
            int n2;
            if (!bulletActive[i]) continue;
            int n3 = BrolyZAerialSpecial215.flightX(i, l2);
            int n4 = BrolyZAerialSpecial215.flightY(i, l2);
            int n5 = c_03 == null ? Integer.MIN_VALUE : DH23Access.x(c_03);
            int n6 = n2 = c_03 == null ? Integer.MIN_VALUE : DH23Access.ypos(c_03) - 26;
            if (c_03 != null && c_03 != c_02 && DH23Access.alive(c_03) && DH23Access.hp(c_03) > 0L && BrolyZAerialSpecial215.segmentHits(bulletX[i], bulletY[i], n3, n4, n5, n2, 24, 37)) {
                BrolyZDamage215.specialAir(c_03);
                try {
                    c_03.blackRoseSpecialStunPulse();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                BrolyZAerialSpecial215.impactAt[i] = l2;
                BrolyZAerialSpecial215.impactX[i] = n5;
                BrolyZAerialSpecial215.impactY[i] = n2;
                BrolyZAerialSpecial215.groundImpact[i] = false;
                BrolyZAerialSpecial215.bulletActive[i] = false;
                continue;
            }
            int n7 = BrolyZChase215.floorBelowAerialAttack(n3, bulletY[i]);
            if (n7 > 0 && n4 >= n7 - 9) {
                int n8 = n7 - 9;
                int n9 = n4 - bulletY[i];
                int n10 = n9 <= 0 ? n3 : bulletX[i] + (n3 - bulletX[i]) * Math.max(0, n8 - bulletY[i]) / n9;
                BrolyZAerialSpecial215.impactAt[i] = l2;
                BrolyZAerialSpecial215.impactX[i] = n10;
                BrolyZAerialSpecial215.impactY[i] = n7;
                BrolyZAerialSpecial215.groundImpact[i] = true;
                BrolyZAerialSpecial215.bulletActive[i] = false;
                continue;
            }
            BrolyZAerialSpecial215.bulletX[i] = n3;
            BrolyZAerialSpecial215.bulletY[i] = n4;
            if (l2 - bulletAt[i] < 1400L && n3 >= 0 && n3 <= ba.pM && n4 <= ba.pN) continue;
            BrolyZAerialSpecial215.bulletActive[i] = false;
        }
    }

    private static String path(String string, String string2, int n2) {
        String string3 = n2 < 10 ? "00" + n2 : "0" + n2;
        return "/brolyz215/" + string + "/" + string2 + "/frame_" + string3 + ".png";
    }

    private static Image image(Image[] imageArray, String string, String string2, int n2) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            try {
                imageArray[n2] = Image.createImage((String)BrolyZAerialSpecial215.path(string, string2, n2));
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
        int n2;
        int n3;
        if (q_02 == null || !BrolyZAerialSpecial215.activeFor(c_02)) {
            return false;
        }
        long l2 = Math.max(0L, System.currentTimeMillis() - startedAt);
        if (l2 < 224L) {
            int n4 = BrolyZAerialSpecial215.teleportFrameForTest(l2);
            BrolyZAerialSpecial215.draw(q_02, BrolyZAerialSpecial215.image(teleImages, "player", "Teletransporte_Chao", n4), n4 < 2 ? fromX : castX, n4 < 2 ? fromY : castY, TELE_OX[n4], TELE_OY[n4], castFace);
            return true;
        }
        if ((l2 -= 224L) < 133L) {
            n3 = 0;
            n2 = (int)Math.min(1L, l2 * 15L / 1000L);
        } else if (l2 < 733L) {
            n3 = 1;
            n2 = (int)((l2 - 133L) * 15L / 1000L % 3L);
        } else {
            n3 = 2;
            n2 = (int)Math.min(1L, (l2 - 133L - 600L) * 15L / 1000L);
        }
        if (poseImages[n3] == null) {
            BrolyZAerialSpecial215.poseImages[n3] = new Image[COUNTS[n3]];
        }
        BrolyZAerialSpecial215.draw(q_02, BrolyZAerialSpecial215.image(poseImages[n3], "player", POSES[n3], n2), castX, castY, OX[n3][n2], OY[n3][n2], castFace);
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02) {
        int n2;
        int n3;
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        long l2 = System.currentTimeMillis();
        for (n3 = 0; n3 < 4; ++n3) {
            if (!bulletActive[n3]) continue;
            int n4 = (int)((l2 - bulletAt[n3]) * 12L / 1000L % 4L);
            BrolyZAerialSpecial215.draw(q_02, BrolyZAerialSpecial215.image(bulletImages, "special", "Projectile", n4), BrolyZAerialSpecial215.flightX(n3, l2), BrolyZAerialSpecial215.flightY(n3, l2), BULLET_OX[n4], BULLET_OY[n4], bulletFace[n3]);
        }
        for (n3 = 0; n3 < 4; ++n3) {
            if (bulletAt[n3] <= 0L) continue;
            long l3 = l2 - bulletAt[n3];
            n2 = (int)(l3 * 26L / 1000L);
            if (l3 < 0L || n2 < 0 || n2 >= 6) continue;
            BrolyZAerialSpecial215.draw(q_02, BrolyZAerialSpecial215.image(muzzleImages, "special", "Flash", n2), bulletStartX[n3], bulletStartY[n3], FLASH_OX[n2], FLASH_OY[n2], bulletFace[n3]);
        }
        for (n3 = 0; n3 < 4; ++n3) {
            int n5;
            long l4;
            if (impactAt[n3] <= 0L || (l4 = l2 - impactAt[n3]) < 0L) continue;
            if (groundImpact[n3] && l4 < 550L) {
                Image image;
                int n6;
                Image image2;
                Image image3 = BrolyZAerialSpecial215.image(crackImages, "aerial", "t332_crack", 0);
                if (image3 != null) {
                    BrolyZAerialSpecial215.draw(q_02, image3, impactX[n3], impactY[n3] - 12, image3.getWidth() / 2, image3.getHeight() / 2, 1);
                }
                if ((n5 = (int)(l4 * 18L / 1000L)) < 9 && (image2 = BrolyZAerialSpecial215.image(rocksImages, "aerial", "Rochas3", n5)) != null) {
                    BrolyZAerialSpecial215.draw(q_02, image2, impactX[n3], impactY[n3] - 13, image2.getWidth() / 2, image2.getHeight() / 2, bulletFace[n3]);
                }
                if ((n6 = (int)(l4 * 20L / 1000L)) < 9 && (image = BrolyZAerialSpecial215.image(dustImages, "aerial", "Animation7", n6)) != null) {
                    BrolyZAerialSpecial215.draw(q_02, image, impactX[n3], impactY[n3] - 10, image.getWidth() / 2, image.getHeight(), bulletFace[n3]);
                }
            }
            if ((n2 = (int)(l4 * 22L / 1000L)) < 12) {
                BrolyZAerialSpecial215.draw(q_02, BrolyZAerialSpecial215.image(explosionImages, "special", "Explosion", n2), impactX[n3], groundImpact[n3] ? impactY[n3] - 10 : impactY[n3], EXPLOSION_OX[n2], EXPLOSION_OY[n2], 1);
            }
            if (!groundImpact[n3] && (n5 = (int)(l4 * 18L / 1000L)) < 6) {
                BrolyZAerialSpecial215.draw(q_02, BrolyZAerialSpecial215.image(hitImages, "effects", "Hit3", n5), impactX[n3], impactY[n3], HIT_OX[n5], HIT_OY[n5], 1);
            }
            if (l4 < 650L) continue;
            BrolyZAerialSpecial215.impactAt[n3] = 0L;
        }
    }

    static {
        bulletActive = new boolean[4];
        bulletAt = new long[4];
        bulletStartX = new int[4];
        bulletStartY = new int[4];
        bulletX = new int[4];
        bulletY = new int[4];
        bulletFace = new int[4];
        impactAt = new long[4];
        impactX = new int[4];
        impactY = new int[4];
        groundImpact = new boolean[4];
    }
}

