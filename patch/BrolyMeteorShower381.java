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
import patch.BrolyBattleStats395;
import patch.BrolyGiganticCharge362;
import patch.BrolyGiganticFury363;
import patch.BrolyGiganticHeave369;
import patch.BrolyGiganticImpact374;
import patch.BrolyLight214;
import patch.BrolySparking214;
import patch.BrolySpecial214;
import patch.DH23Access;

public final class BrolyMeteorShower381 {
    private static final int MAP = 214;
    private static final long COOLDOWN = 5000L;
    private static final long TELE_FRAME_MS = 50L;
    private static final long TELE_DURATION_MS = 200L;
    private static final int TELE_RISE_PX = 70;
    private static final long FAN_SEQUENCE_MS = 650L;
    private static final long LAND_DURATION_MS = 320L;
    private static final int[] COUNT = new int[]{11, 2, 2};
    private static final int[] FPS = new int[]{17, 17, 12};
    private static final String[] NAMES = new String[]{"Special_MeteorShower_Pt1", "Special_MeteorShower_Pt2", "Special_MeteorShower_Final"};
    private static final int[][] PIVOT_X = new int[][]{{18, 28, 72, 79, 72, 79, 72, 79, 72, 79, 44}, {64, 64}, {41, 22}};
    private static final int[][] PIVOT_Y = new int[][]{{48, 58, 105, 97, 105, 97, 105, 97, 105, 97, 71}, {91, 100}, {81, 66}};
    private static final int[] FAN_RIGHT = new int[]{0, 50, 310, 270, 330, 20};
    private static final int[] FAN_LEFT = new int[]{180, 130, 230, 90, 200, 160};
    private static final int[] FAN_RIGHT_POINTS = new int[]{0, 2, 4, 10, 6, 8};
    private static final int[] FAN_LEFT_POINTS = new int[]{1, 3, 5, 11, 7, 9};
    private static final int[] RAIN_X = new int[]{100, 200, 0, -200, -100};
    private static final int[] POINT_X = new int[]{88, 38, 77, 49, 77, 49, 82, 44, 82, 44, 59, 63};
    private static final int[] POINT_Y = new int[]{63, 63, 82, 82, 44, 44, 53, 53, 75, 75, 26, 95};
    private static final Image[][] ACTOR_IMAGES = new Image[][]{new Image[11], new Image[2], new Image[2]};
    private static final Image[] TELE_IMAGES = new Image[4];
    private static final Image[] LAND_IMAGES = new Image[4];
    private static final Image[] PROJECTILE_IMAGES = new Image[360];
    private static Image projectileSource;
    private static final Image[] HIT_IMAGES;
    private static final Image[] BLAST_IMAGES;
    private static final Image[] GROUND_IMAGES;
    private static final int MAX_BULLETS = 32;
    private static final boolean[] LIVE;
    private static final boolean[] RAIN_BULLET;
    private static final double[] X;
    private static final double[] Y;
    private static final double[] VX;
    private static final double[] VY;
    private static final int[] ANGLE;
    private static final long[] BORN;
    private static final long[] LAST;
    private static final int[] FX_X;
    private static final int[] FX_Y;
    private static final int[] FX_KIND;
    private static final long[] FX_TIME;
    private static c_0 owner;
    private static c_0 target;
    private static int face;
    private static int stage;
    private static long stageAt;
    private static long fanAt;
    private static long rainAt;
    private static int fanShots;
    private static int rainShots;
    private static long cooldownUntil;
    private static int lightAtLastUse;
    private static int bulletCursor;
    private static int effectCursor;
    private static long lastAdvanced;
    private static int teleTargetY;
    private static int teleStartY;
    private static boolean teleMoved;

    private BrolyMeteorShower381() {
    }

    public static synchronized void reset() {
        int n2;
        owner = null;
        target = null;
        stage = 0;
        fanAt = -1L;
        rainAt = -1L;
        fanShots = 0;
        rainShots = 0;
        cooldownUntil = 0L;
        lightAtLastUse = 0;
        bulletCursor = 0;
        effectCursor = 0;
        lastAdvanced = 0L;
        teleTargetY = 0;
        teleStartY = 0;
        teleMoved = false;
        for (n2 = 0; n2 < 32; ++n2) {
            BrolyMeteorShower381.LIVE[n2] = false;
        }
        for (n2 = 0; n2 < FX_TIME.length; ++n2) {
            BrolyMeteorShower381.FX_TIME[n2] = 0L;
        }
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && owner == c_02 && stage != 0 && ba.pU == 214;
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    private static boolean someoneElseAttacking(c_0 c_02) {
        return BrolyLight214.activeFor(c_02) || BrolyGiganticImpact374.activeFor(c_02) || BrolyGiganticFury363.activeFor(c_02) || BrolyGiganticHeave369.activeFor(c_02) || BrolyGiganticCharge362.activeFor(c_02) || BrolySpecial214.activeFor(c_02) || BrolySparking214.burstActiveFor(c_02);
    }

    private static long duration(int n2) {
        return n2 == 0 ? 15000L / (long)FPS[n2] : 2000L / (long)FPS[n2];
    }

    private static long stageDuration(int n2) {
        if (n2 == 1) {
            return 200L;
        }
        if (n2 == 3) {
            return 650L;
        }
        if (n2 == 5) {
            return 320L;
        }
        return BrolyMeteorShower381.duration(n2 - 2);
    }

    private static int frameFor(long l2, int n2) {
        long l3 = Math.max(0L, l2) * (long)FPS[n2] / 1000L;
        if (n2 == 0) {
            if (l3 < 1L) {
                return 0;
            }
            if (l3 < 6L) {
                return 1;
            }
            return (int)Math.min(10L, l3 - 4L);
        }
        return (int)Math.min(1L, l3);
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2, int n2) {
        owner = c_02;
        target = c_03;
        stage = 1;
        stageAt = l2;
        face = n2 < 0 ? -1 : 1;
        cooldownUntil = l2 + 25000L;
        lightAtLastUse = BrolyLight214.completedCountForTest();
        fanAt = -1L;
        rainAt = -1L;
        fanShots = 0;
        rainShots = 0;
        lastAdvanced = l2;
        teleStartY = DH23Access.ypos(c_02);
        teleTargetY = teleStartY - 70;
        teleMoved = false;
    }

    public static synchronized boolean flightMux(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        if (ba.pU != 214 || !BrolyMeteorShower381.alive(c_02)) {
            if (owner != null) {
                BrolyMeteorShower381.reset();
            }
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyMeteorShower381.reset();
        }
        if (stage != 0) {
            BrolyMeteorShower381.advance(l2);
            return true;
        }
        BrolyMeteorShower381.advance(l2);
        int n3 = BrolyLight214.completedCountForTest();
        if (!BrolyMeteorShower381.alive(c_03) || BrolyMeteorShower381.someoneElseAttacking(c_02) || n3 - lightAtLastUse < 12 || l2 < cooldownUntil) {
            return false;
        }
        BrolyMeteorShower381.begin(c_02, c_03, l2, n2);
        return true;
    }

    private static void progress(long l2) {
        if (stage == 1 && !teleMoved && l2 - stageAt >= 100L) {
            DH23Access.setY(owner, teleTargetY);
            teleMoved = true;
        }
        while (stage != 0 && l2 - stageAt >= BrolyMeteorShower381.stageDuration(stage)) {
            stageAt += BrolyMeteorShower381.stageDuration(stage);
            if (stage == 1) {
                stage = 2;
                continue;
            }
            if (stage == 2) {
                stage = 3;
                fanAt = stageAt;
                continue;
            }
            if (stage == 3) {
                stage = 4;
                rainAt = stageAt;
                continue;
            }
            if (stage == 4) {
                stage = 5;
                continue;
            }
            stage = 0;
            if (owner == null) continue;
            DH23Access.setY(owner, teleStartY);
        }
        if (stage >= 1 && stage <= 4 && teleMoved && owner != null) {
            DH23Access.setY(owner, teleTargetY);
        }
        if (stage == 5 && owner != null) {
            long l3 = Math.max(0L, Math.min(320L, l2 - stageAt));
            long l4 = 70L * l3 * l3 / 102400L;
            DH23Access.setY(owner, teleTargetY + (int)l4);
        }
    }

    private static void createBullet(double d2, double d3, int n2, int n3, long l2, boolean bl2) {
        int n4 = bulletCursor++ % 32;
        double d4 = Math.PI * (double)n2 / 180.0;
        BrolyMeteorShower381.LIVE[n4] = true;
        BrolyMeteorShower381.RAIN_BULLET[n4] = bl2;
        BrolyMeteorShower381.X[n4] = d2;
        BrolyMeteorShower381.Y[n4] = d3;
        BrolyMeteorShower381.VX[n4] = Math.cos(d4) * (double)n3;
        BrolyMeteorShower381.VY[n4] = Math.sin(d4) * (double)n3;
        BrolyMeteorShower381.ANGLE[n4] = (n2 + 360) % 360;
        BrolyMeteorShower381.BORN[n4] = l2;
        BrolyMeteorShower381.LAST[n4] = l2;
    }

    private static void fireFan(int n2, long l2) {
        if (owner == null) {
            return;
        }
        int n3 = face >= 0 ? FAN_RIGHT[n2] : FAN_LEFT[n2];
        int n4 = face >= 0 ? FAN_RIGHT_POINTS[n2] : FAN_LEFT_POINTS[n2];
        int n5 = POINT_X[n4] - 64;
        int n6 = DH23Access.x(owner) + n5;
        int n7 = DH23Access.ypos(owner) + POINT_Y[n4] - 91;
        BrolyMeteorShower381.createBullet(n6, n7, n3, 950, l2, false);
    }

    private static void fireRain(int n2, long l2) {
        if (target == null || !BrolyMeteorShower381.alive(target)) {
            return;
        }
        int n3 = DH23Access.x(target) + RAIN_X[n2];
        n3 = Math.max(35, Math.min(ba.pM - 35, n3));
        BrolyMeteorShower381.createBullet(n3, 90.0, 90, 1100, l2, true);
    }

    private static void emit(int n2, int n3, int n4, long l2) {
        int n5 = effectCursor++ % FX_TIME.length;
        BrolyMeteorShower381.FX_KIND[n5] = n2;
        BrolyMeteorShower381.FX_X[n5] = n3;
        BrolyMeteorShower381.FX_Y[n5] = n4;
        BrolyMeteorShower381.FX_TIME[n5] = l2;
    }

    private static void checkSegment(int n2, long l2) {
        if (!LIVE[n2]) {
            return;
        }
        if (l2 - BORN[n2] > 2500L) {
            BrolyMeteorShower381.LIVE[n2] = false;
            return;
        }
        long l3 = Math.min(125L, Math.max(0L, l2 - LAST[n2]));
        if (l3 == 0L) {
            return;
        }
        BrolyMeteorShower381.LAST[n2] = l2;
        double d2 = X[n2];
        double d3 = Y[n2];
        double d4 = d2 + VX[n2] * (double)l3 / 1000.0;
        double d5 = d3 + VY[n2] * (double)l3 / 1000.0;
        int n3 = Math.max(1, (int)Math.ceil(Math.max(Math.abs(d4 - d2), Math.abs(d5 - d3)) / 10.0));
        for (int i = 1; i <= n3; ++i) {
            double d6 = (double)i / (double)n3;
            int n4 = (int)Math.round(d2 + (d4 - d2) * d6);
            int n5 = (int)Math.round(d3 + (d5 - d3) * d6);
            if (BrolyMeteorShower381.alive(target)) {
                int n6 = DH23Access.x(target);
                int n7 = DH23Access.ypos(target) - 35;
                if (Math.abs(n4 - n6) <= 31 && Math.abs(n5 - n7) <= 49) {
                    BrolyMeteorShower381.LIVE[n2] = false;
                    BrolyBattleStats395.meteor(target, 1L);
                    BrolyMeteorShower381.emit(1, n4, n5, l2);
                    return;
                }
            }
            if (n4 < 20 || n4 > ba.pM - 20 || n5 < 18 || n5 > ba.pN - 20) {
                BrolyMeteorShower381.LIVE[n2] = false;
                return;
            }
            try {
                long l4 = LAST[n2] - l3 - BORN[n2] + (long)((double)l3 * d6);
                if (l4 < (RAIN_BULLET[n2] ? 100L : 350L) || !ba.c(n4, n5, 2)) continue;
                BrolyMeteorShower381.LIVE[n2] = false;
                BrolyMeteorShower381.emit(2, n4, n5, l2);
                return;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        BrolyMeteorShower381.X[n2] = d4;
        BrolyMeteorShower381.Y[n2] = d5;
    }

    private static void advance(long l2) {
        int n2;
        if (owner == null || ba.pU != 214) {
            return;
        }
        if (l2 < lastAdvanced) {
            lastAdvanced = l2;
        }
        BrolyMeteorShower381.progress(l2);
        if (fanAt >= 0L) {
            while (fanShots < 6 && l2 >= fanAt + (long)(fanShots + 1) * 100L) {
                ++fanShots;
                BrolyMeteorShower381.fireFan(n2, fanAt + (long)(n2 + 1) * 100L);
            }
        }
        if (rainAt >= 0L) {
            while (rainShots < 5 && l2 >= rainAt + (long)rainShots * 100L) {
                ++rainShots;
                BrolyMeteorShower381.fireRain(n2, rainAt + (long)n2 * 100L);
            }
        }
        for (n2 = 0; n2 < 32; ++n2) {
            BrolyMeteorShower381.checkSegment(n2, l2);
        }
        lastAdvanced = l2;
    }

    private static Image actorImage(int n2, int n3) {
        Image image = ACTOR_IMAGES[n2][n3];
        if (image != null) {
            return image;
        }
        try {
            String string = n3 < 10 ? "00" + n3 : "0" + n3;
            BrolyMeteorShower381.ACTOR_IMAGES[n2][n3] = image = Image.createImage((String)("/broly214/meteor/player/" + NAMES[n2] + "/frame_" + string + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return image;
    }

    private static Image teleImage(int n2) {
        if (TELE_IMAGES[n2] != null) {
            return TELE_IMAGES[n2];
        }
        try {
            BrolyMeteorShower381.TELE_IMAGES[n2] = Image.createImage((String)("/broly214/player/Teletransporte_Chao/frame_00" + n2 + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return TELE_IMAGES[n2];
    }

    private static Image landingImage(int n2) {
        if (LAND_IMAGES[n2] != null) {
            return LAND_IMAGES[n2];
        }
        try {
            BrolyMeteorShower381.LAND_IMAGES[n2] = Image.createImage((String)("/broly214/player/Pulando/frame_00" + n2 + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return LAND_IMAGES[n2];
    }

    private static Image effectImage(Image[] imageArray, int n2, String string) {
        if (imageArray[n2] != null) {
            return imageArray[n2];
        }
        try {
            imageArray[n2] = Image.createImage((String)(string + "/frame_" + (n2 < 10 ? "00" : "0") + n2 + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return imageArray[n2];
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, int n4, int n5, boolean bl2) {
        if (image == null || q_02 == null) {
            return;
        }
        try {
            if (bl2) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n2 - image.getWidth() + n4, n3 - n5, 20);
            } else {
                q_02.a(image, n2 - n4, n3 - n5, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Image bulletImage(int n2) {
        if (PROJECTILE_IMAGES[n2 = (n2 + 360) % 360] != null) {
            return PROJECTILE_IMAGES[n2];
        }
        try {
            Image image = projectileSource;
            if (image == null) {
                image = projectileSource = Image.createImage((String)"/broly214/meteor/projectile/frame_000.png");
            }
            if (n2 == 0) {
                BrolyMeteorShower381.PROJECTILE_IMAGES[n2] = image;
                return BrolyMeteorShower381.PROJECTILE_IMAGES[n2];
            }
            int n3 = image.getWidth();
            int n4 = image.getHeight();
            int[] nArray = new int[n3 * n4];
            image.getRGB(nArray, 0, n3, 0, 0, n3, n4);
            double d2 = Math.PI * (double)n2 / 180.0;
            double d3 = Math.cos(d2);
            double d4 = Math.sin(d2);
            int n5 = (int)Math.ceil(Math.abs((double)n3 * d3) + Math.abs((double)n4 * d4));
            int n6 = (int)Math.ceil(Math.abs((double)n3 * d4) + Math.abs((double)n4 * d3));
            int[] nArray2 = new int[n5 * n6];
            for (int i = 0; i < n6; ++i) {
                for (int j = 0; j < n5; ++j) {
                    double d5 = (double)j - (double)(n5 - 1) / 2.0;
                    double d6 = (double)i - (double)(n6 - 1) / 2.0;
                    int n7 = (int)Math.round(d5 * d3 + d6 * d4 + (double)(n3 - 1) / 2.0);
                    int n8 = (int)Math.round(-d5 * d4 + d6 * d3 + (double)(n4 - 1) / 2.0);
                    if (n7 < 0 || n7 >= n3 || n8 < 0 || n8 >= n4) continue;
                    nArray2[i * n5 + j] = nArray[n8 * n3 + n7];
                }
            }
            BrolyMeteorShower381.PROJECTILE_IMAGES[n2] = Image.createRGBImage((int[])nArray2, (int)n5, (int)n6, (boolean)true);
            return BrolyMeteorShower381.PROJECTILE_IMAGES[n2];
        }
        catch (Throwable throwable) {
            BrolyMeteorShower381.PROJECTILE_IMAGES[n2] = projectileSource;
            return BrolyMeteorShower381.PROJECTILE_IMAGES[n2];
        }
    }

    private static void drawBullets(q_0 q_02) {
        for (int i = 0; i < 32; ++i) {
            Image image;
            if (!LIVE[i] || (image = BrolyMeteorShower381.bulletImage(ANGLE[i])) == null) continue;
            BrolyMeteorShower381.draw(q_02, image, (int)Math.round(X[i]), (int)Math.round(Y[i]), image.getWidth() / 2, image.getHeight() / 2, false);
        }
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        if (!BrolyMeteorShower381.activeFor(c_02) || q_02 == null) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        BrolyMeteorShower381.advance(l2);
        if (stage == 0) {
            return false;
        }
        if (stage == 1) {
            int n2 = (int)Math.min(3L, Math.max(0L, l2 - stageAt) / 50L);
            Image image = BrolyMeteorShower381.teleImage(n2);
            if (image != null) {
                BrolyMeteorShower381.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), image.getWidth() / 2, image.getHeight(), face < 0);
            }
        } else if (stage == 5) {
            int n3 = (int)Math.min(3L, Math.max(0L, l2 - stageAt) * 4L / 320L);
            Image image = BrolyMeteorShower381.landingImage(n3);
            if (image != null) {
                BrolyMeteorShower381.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), image.getWidth() / 2, image.getHeight(), face < 0);
            }
        } else {
            int n4 = stage - 2;
            int n5 = BrolyMeteorShower381.frameFor(l2 - stageAt, n4);
            BrolyMeteorShower381.draw(q_02, BrolyMeteorShower381.actorImage(n4, n5), DH23Access.x(c_02), DH23Access.ypos(c_02), PIVOT_X[n4][n5], PIVOT_Y[n4][n5], face < 0);
        }
        BrolyMeteorShower381.drawBullets(q_02);
        return true;
    }

    public static synchronized void renderProjectiles(q_0 q_02, c_0 c_02) {
        if (owner == null || c_02 != owner || ba.pU != 214 || q_02 == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        BrolyMeteorShower381.advance(l2);
        if (stage == 0) {
            BrolyMeteorShower381.drawBullets(q_02);
        }
        for (int i = 0; i < FX_TIME.length; ++i) {
            Image image;
            Image image2;
            long l3 = l2 - FX_TIME[i];
            if (FX_TIME[i] == 0L || l3 < 0L || l3 > 560L) continue;
            int n2 = FX_KIND[i];
            int n3 = (int)(l3 / 75L);
            if (n2 == 1) {
                n3 = Math.min(n3, 5);
                image2 = BrolyMeteorShower381.effectImage(HIT_IMAGES, n3, "/broly214/effects/t335/Hit3");
            } else {
                n3 = Math.min((int)(l3 * 22L / 1000L), 11);
                image2 = BrolyMeteorShower381.effectImage(BLAST_IMAGES, n3, "/broly214/meteor/impact/t331_Explosao1");
            }
            if (image2 != null) {
                BrolyMeteorShower381.draw(q_02, image2, FX_X[i], FX_Y[i], image2.getWidth() / 2, image2.getHeight() / 2, false);
            }
            if (n2 != 2 || l3 >= 250L || (image = BrolyMeteorShower381.effectImage(GROUND_IMAGES, 0, "/broly214/meteor/ground")) == null) continue;
            BrolyMeteorShower381.draw(q_02, image, FX_X[i], FX_Y[i], image.getWidth() / 2, image.getHeight() / 2, false);
        }
    }

    public static synchronized int stageForTest() {
        return stage;
    }

    public static synchronized int firedFanForTest() {
        return fanShots;
    }

    public static synchronized int firedRainForTest() {
        return rainShots;
    }

    public static synchronized int bulletCountForTest() {
        int n2 = 0;
        for (int i = 0; i < 32; ++i) {
            if (!LIVE[i]) continue;
            ++n2;
        }
        return n2;
    }

    public static synchronized long cooldownUntilForTest() {
        return cooldownUntil;
    }

    static {
        HIT_IMAGES = new Image[6];
        BLAST_IMAGES = new Image[12];
        GROUND_IMAGES = new Image[1];
        LIVE = new boolean[32];
        RAIN_BULLET = new boolean[32];
        X = new double[32];
        Y = new double[32];
        VX = new double[32];
        VY = new double[32];
        ANGLE = new int[32];
        BORN = new long[32];
        LAST = new long[32];
        FX_X = new int[32];
        FX_Y = new int[32];
        FX_KIND = new int[32];
        FX_TIME = new long[32];
        face = 1;
        fanAt = -1L;
        rainAt = -1L;
    }
}

