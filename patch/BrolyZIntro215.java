/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.ba;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.BrolyZCycle215;
import patch.BrolyZIntroState499;
import patch.BrolyZUltimateMeteor215;
import patch.PlayerScope;

public final class BrolyZIntro215 {
    private static final int MAP = 215;
    private static final int SCREEN_W = 540;
    private static final int SCREEN_H = 304;
    private static final int SKY_PAN_W = 920;
    private static final int GROUND_PAN_W = 1000;
    private static final int ACTOR_X = 1100;
    private static final int GROUND_Y = 528;
    private static final int WAIT_MS = 1600;
    private static final int[] DURATION = new int[]{1200, 720, 1700, 1000, 3000, 400};
    private static final int[] COUNTS = new int[]{3, 10, 17, 13, 4, 4};
    private static final int[] FPS = new int[]{15, 14, 10, 13, 10, 10};
    private static final String[] CINEMA = new String[]{null, "BrolyZ_Pt1", null, "BrolyZ_Pt2", "BrolyZ_Pt3", "BrolyZ_Final"};
    private static final int[][] ORIGIN_X = new int[][]{{40, 40, 40}, {37, 61, 73, 73, 73, 73, 73, 73, 73, 73, 73, 73, 73, 73, 68, 37, 36}, {28, 29, 29, 29}};
    private static final int[][] ORIGIN_Y = new int[][]{{51, 51, 51}, {60, 60, 60, 60, 60, 60, 60, 60, 60, 60, 65, 67, 66, 68, 66, 68, 67}, {77, 77, 77, 77}};
    private static String owner;
    private static boolean inMap;
    private static boolean started;
    private static boolean finished;
    private static long enteredAt;
    private static long stageAt;
    private static int stage;
    private static int[] groundPanPixels;
    private static int[] skyPanPixels;
    private static int[] cinemaPixels;
    private static final String[] sourceKeys;
    private static final Image[] sourceImages;
    private static int sourceCursor;
    private static int composedStage;
    private static int composedFrame;
    private static Image composedImage;

    private BrolyZIntro215() {
    }

    private static String three(int n2) {
        if (n2 < 10) {
            return "00" + n2;
        }
        if (n2 < 100) {
            return "0" + n2;
        }
        return String.valueOf(n2);
    }

    private static Image source(String string) {
        try {
            for (int i = 0; i < sourceKeys.length; ++i) {
                if (!string.equals(sourceKeys[i])) continue;
                return sourceImages[i];
            }
            Image image = Image.createImage((String)string);
            BrolyZIntro215.sourceKeys[BrolyZIntro215.sourceCursor] = string;
            BrolyZIntro215.sourceImages[BrolyZIntro215.sourceCursor] = image;
            sourceCursor = (sourceCursor + 1) % sourceKeys.length;
            return image;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static String playerPath(String string, int n2) {
        return "/brolyz215/player/" + string + "/frame_" + BrolyZIntro215.three(n2) + ".png";
    }

    private static String cinemaPath(String string, int n2) {
        return "/brolyz215/cinema/" + string + "/frame_" + BrolyZIntro215.three(n2) + ".png";
    }

    private static String effectPath(String string, int n2) {
        return "/brolyz215/effect/" + string + "/frame_" + BrolyZIntro215.three(n2) + ".png";
    }

    private static int[] imagePixels(Image image) {
        int n2 = image.getWidth();
        int n3 = image.getHeight();
        int[] nArray = new int[n2 * n3];
        image.getRGB(nArray, 0, n2, 0, 0, n2, n3);
        return nArray;
    }

    private static void ensureBackdrop() {
        int n2;
        if (groundPanPixels != null && skyPanPixels != null && cinemaPixels != null) {
            return;
        }
        groundPanPixels = new int[304000];
        skyPanPixels = new int[279680];
        cinemaPixels = new int[164160];
        for (n2 = 0; n2 < groundPanPixels.length; ++n2) {
            BrolyZIntro215.groundPanPixels[n2] = -5993098;
        }
        for (n2 = 0; n2 < skyPanPixels.length; ++n2) {
            BrolyZIntro215.skyPanPixels[n2] = -14316849;
        }
        for (n2 = 0; n2 < cinemaPixels.length; ++n2) {
            BrolyZIntro215.cinemaPixels[n2] = -4196367;
        }
        try {
            Image image = Image.createImage((String)"/x1/mapBackGround/595.png");
            image.getRGB(skyPanPixels, 0, 920, 0, 14, 920, 304);
            image.getRGB(groundPanPixels, 0, 1000, 430, 378, 1000, 304);
            image.getRGB(cinemaPixels, 0, 540, 360, 215, 540, 304);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void over(int[] nArray, Image image, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (nArray == null || image == null) {
            return;
        }
        int n8 = image.getWidth();
        int n9 = image.getHeight();
        int[] nArray2 = BrolyZIntro215.imagePixels(image);
        int n10 = n2 - n5 * n4;
        int n11 = n3 - n6 * n4;
        for (int i = 0; i < n9; ++i) {
            int n12 = n11 + i * n4;
            if (n12 >= 304 || n12 + n4 <= 0) continue;
            for (int j = 0; j < n8; ++j) {
                int n13;
                int n14;
                int n15 = n10 + j * n4;
                if (n15 >= 540 || n15 + n4 <= 0 || (n14 = ((n13 = nArray2[i * n8 + j]) >>> 24 & 0xFF) * n7 / 255) == 0) continue;
                for (int i2 = 0; i2 < n4; ++i2) {
                    int n16 = n12 + i2;
                    if (n16 < 0 || n16 >= 304) continue;
                    for (int i3 = 0; i3 < n4; ++i3) {
                        int n17 = n15 + i3;
                        if (n17 < 0 || n17 >= 540) continue;
                        int n18 = n16 * 540 + n17;
                        if (n14 >= 255) {
                            nArray[n18] = 0xFF000000 | n13 & 0xFFFFFF;
                            continue;
                        }
                        int n19 = nArray[n18];
                        int n20 = (n13 & 0xFF00FF) * n14 + (n19 & 0xFF00FF) * (255 - n14) >>> 8 & 0xFF00FF;
                        int n21 = (n13 & 0xFF00) * n14 + (n19 & 0xFF00) * (255 - n14) >>> 8 & 0xFF00;
                        nArray[n18] = 0xFF000000 | n20 | n21;
                    }
                }
            }
        }
    }

    private static int opaqueOver(int n2, int n3) {
        int n4 = n3 >>> 24;
        if (n4 == 0) {
            return n2;
        }
        if (n4 == 255) {
            return 0xFF000000 | n3 & 0xFFFFFF;
        }
        int n5 = 255 - n4;
        int n6 = ((n3 >>> 16 & 0xFF) * n4 + (n2 >>> 16 & 0xFF) * n5 + 127) / 255;
        int n7 = ((n3 >>> 8 & 0xFF) * n4 + (n2 >>> 8 & 0xFF) * n5 + 127) / 255;
        int n8 = ((n3 & 0xFF) * n4 + (n2 & 0xFF) * n5 + 127) / 255;
        return 0xFF000000 | n6 << 16 | n7 << 8 | n8;
    }

    private static int[] panningSky(long l2) {
        int n2 = (int)(Math.min(l2, (long)DURATION[0]) * 380L / (long)DURATION[0]);
        int[] nArray = new int[164160];
        for (int i = 0; i < 304; ++i) {
            System.arraycopy(skyPanPixels, i * 920 + n2, nArray, i * 540, 540);
        }
        return nArray;
    }

    private static int[] panningGround(long l2) {
        int n2 = (int)(Math.min(l2, (long)DURATION[2]) * 460L / (long)DURATION[2]);
        int[] nArray = new int[164160];
        for (int i = 0; i < 304; ++i) {
            System.arraycopy(groundPanPixels, i * 1000 + n2, nArray, i * 540, 540);
        }
        return nArray;
    }

    private static int[] zoomScene(int[] nArray, int n2, int n3, int n4) {
        int n5;
        int[] nArray2 = new int[540];
        for (int i = 0; i < 540; ++i) {
            n5 = n3 + (i - 270) * 1000 / n2;
            if (n5 < 0) {
                n5 = 0;
            }
            if (n5 >= 540) {
                n5 = 539;
            }
            nArray2[i] = n5;
        }
        int[] nArray3 = new int[164160];
        for (n5 = 0; n5 < 304; ++n5) {
            int n6 = n4 + (n5 - 152) * 1000 / n2;
            if (n6 < 0) {
                n6 = 0;
            }
            if (n6 >= 304) {
                n6 = 303;
            }
            int n7 = n6 * 540;
            int n8 = n5 * 540;
            for (int i = 0; i < 540; ++i) {
                nArray3[n8 + i] = nArray[n7 + nArray2[i]];
            }
        }
        return nArray3;
    }

    private static void dissolveInto(int[] nArray, int[] nArray2, int n2) {
        int n3 = 255 - n2;
        for (int i = 0; i < nArray.length; ++i) {
            int n4 = nArray[i];
            int n5 = nArray2[i];
            int n6 = ((n4 >>> 16 & 0xFF) * n3 + (n5 >>> 16 & 0xFF) * n2 + 127) / 255;
            int n7 = ((n4 >>> 8 & 0xFF) * n3 + (n5 >>> 8 & 0xFF) * n2 + 127) / 255;
            int n8 = ((n4 & 0xFF) * n3 + (n5 & 0xFF) * n2 + 127) / 255;
            nArray[i] = 0xFF000000 | n6 << 16 | n7 << 8 | n8;
        }
    }

    private static int zoomedCinemaX(int n2, int n3, int n4, int n5) {
        int n6 = n2 - 270;
        int n7 = n5 + n6 * n3 * 1000 / (540 * n4);
        if (n7 < 0) {
            return 0;
        }
        if (n7 >= n3) {
            return n3 - 1;
        }
        return n7;
    }

    private static int zoomedCinemaY(int n2, int n3, int n4, int n5) {
        int n6 = n2 - 152;
        int n7 = n5 + n6 * n3 * 1000 / (304 * n4);
        if (n7 < 0) {
            return 0;
        }
        if (n7 >= n3) {
            return n3 - 1;
        }
        return n7;
    }

    private static int frameFor(int n2, long l2) {
        int n3 = (int)(l2 * (long)FPS[n2] / 1000L);
        if (n2 == 0 || n2 == 4) {
            return n3 % COUNTS[n2];
        }
        return n3 >= COUNTS[n2] ? COUNTS[n2] - 1 : n3;
    }

    private static Image composed(int n2, int n3, long l2) {
        try {
            int[] nArray;
            if (n2 == 1 || n2 == 3 || n2 == 4 || n2 == 5) {
                BrolyZIntro215.ensureBackdrop();
                Image image = BrolyZIntro215.source(BrolyZIntro215.cinemaPath(CINEMA[n2], n3));
                if (image == null) {
                    return null;
                }
                int n4 = image.getWidth();
                int n5 = image.getHeight();
                int[] nArray2 = BrolyZIntro215.imagePixels(image);
                int[] nArray3 = (int[])cinemaPixels.clone();
                int n6 = n2 == 1 ? 1000 + (int)(Math.min(l2, (long)DURATION[1]) * 350L / (long)DURATION[1]) : 1000;
                int n7 = n4 / 2 + (n2 == 1 ? (n6 - 1000) * 20 / 350 : 0);
                int n8 = n5 / 2 - (n2 == 1 ? (n6 - 1000) * 2 / 350 : 0);
                for (int i = 0; i < 304; ++i) {
                    int n9 = n2 == 1 ? BrolyZIntro215.zoomedCinemaY(i, n5, n6, n8) : i * n5 / 304;
                    for (int j = 0; j < 540; ++j) {
                        int n10 = n2 == 1 ? BrolyZIntro215.zoomedCinemaX(j, n4, n6, n7) : j * n4 / 540;
                        int n11 = nArray2[n9 * n4 + n10];
                        int n12 = i * 540 + j;
                        nArray3[n12] = BrolyZIntro215.opaqueOver(nArray3[n12], n11);
                    }
                }
                return Image.createRGBImage((int[])nArray3, (int)540, (int)304, (boolean)false);
            }
            BrolyZIntro215.ensureBackdrop();
            int[] nArray4 = nArray = n2 == 0 ? BrolyZIntro215.panningSky(l2) : BrolyZIntro215.panningGround(l2);
            if (n2 == 0) {
                Image image;
                long l3;
                int n13;
                int n14;
                if (l2 < 420L) {
                    n14 = 164 + (int)(l2 * 76L / 420L);
                    n13 = 122 + (int)(l2 * 37L / 420L);
                } else {
                    l3 = l2 - 420L;
                    n14 = 240 + (int)(l3 * 130L / 780L);
                    n13 = 159 + (int)(l3 * 108L / 780L);
                }
                if (l2 >= 460L) {
                    l3 = l2 - 460L;
                    int n15 = (int)(l3 / 160L);
                    if (n15 > 2) {
                        n15 = 2;
                    }
                    int n16 = l2 < 900L ? 220 : (int)(220L * Math.max(0L, (long)DURATION[0] - l2) / 300L);
                    BrolyZIntro215.over(nArray, BrolyZIntro215.source(BrolyZIntro215.effectPath("Animation3", n15)), 235 + (int)(l3 * 110L / 740L), 274 + (int)(l3 * 28L / 740L), 2, 75, 100, n16);
                }
                BrolyZIntro215.over(nArray, BrolyZIntro215.source(BrolyZIntro215.playerPath("Intro_Pt1", n3)), n14, n13, 2, ORIGIN_X[0][n3], ORIGIN_Y[0][n3], 255);
                l3 = Math.max(0L, Math.min(l2, (long)DURATION[0]));
                long l4 = DURATION[0];
                int n17 = 1000 + (int)(7600L * l3 * l3 / (l4 * l4));
                long l5 = l3 * 1000L / l4;
                long l6 = l5 * l5 * (3000L - 2L * l5) / 1000000L;
                int n18 = n14;
                int n19 = n13 - 62;
                int n20 = 270 + (int)((long)(n18 - 270) * l6 / 1000L);
                int n21 = 152 + (int)((long)(n19 - 152) * l6 / 1000L);
                nArray = BrolyZIntro215.zoomScene(nArray, n17, n20, n21);
                if (l3 > (long)(DURATION[0] - 120) && (image = BrolyZIntro215.composed(1, 0, 0L)) != null) {
                    int n22 = (int)((l3 - (long)(DURATION[0] - 120)) * 255L / 120L);
                    BrolyZIntro215.dissolveInto(nArray, BrolyZIntro215.imagePixels(image), n22);
                }
            } else {
                int n23 = 55 + (int)(Math.min(l2, (long)DURATION[2]) * 325L / (long)DURATION[2]);
                BrolyZIntro215.over(nArray, BrolyZIntro215.source(BrolyZIntro215.playerPath("Intro_Final", n3)), n23, 222, 4, ORIGIN_X[1][n3], ORIGIN_Y[1][n3], 255);
            }
            return Image.createRGBImage((int[])nArray, (int)540, (int)304, (boolean)false);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void loadOwner(String string) {
        if (string.equals(owner)) {
            return;
        }
        owner = string;
        inMap = false;
        started = false;
        finished = false;
        stage = -1;
    }

    public static synchronized void onBossDefeated() {
        inMap = false;
        started = false;
        finished = false;
        stage = -1;
        stageAt = 0L;
        composedStage = -1;
        composedFrame = -1;
        composedImage = null;
    }

    public static synchronized void update() {
        String string;
        long l2 = System.currentTimeMillis();
        if (ba.pU != 215) {
            inMap = false;
            return;
        }
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string = "current";
        }
        if (string == null) {
            string = "current";
        }
        BrolyZIntro215.loadOwner(string);
        if (BrolyZCycle215.isWaitingRespawn()) {
            inMap = false;
            started = false;
            finished = false;
            stage = -1;
            return;
        }
        if (!inMap) {
            inMap = true;
            enteredAt = l2;
            started = false;
            finished = BrolyZCycle215.hasPlayedIntro();
            stage = finished ? DURATION.length : -1;
            stageAt = 0L;
            composedStage = -1;
            composedFrame = -1;
            composedImage = null;
        }
        if (!started && !finished && l2 - enteredAt >= 3000L) {
            BrolyZIntroState499.onStarted();
            started = true;
            stage = 0;
            stageAt = l2;
        }
        while (started && !finished && stage >= 0 && stage < DURATION.length && l2 - stageAt >= (long)DURATION[stage]) {
            stageAt += (long)DURATION[stage];
            composedStage = -1;
            composedFrame = -1;
            composedImage = null;
            if (++stage < DURATION.length) continue;
            finished = true;
            BrolyZIntroState499.onCompleted();
        }
    }

    public static synchronized boolean isFinished() {
        BrolyZIntro215.update();
        return ba.pU == 215 && finished;
    }

    public static synchronized boolean isPlaying() {
        BrolyZIntro215.update();
        return ba.pU == 215 && started && !finished;
    }

    public static synchronized void drawPlaceholderWorld(q_0 q_02) {
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        BrolyZIntro215.update();
    }

    public static synchronized void drawParado(q_0 q_02, int n2, int n3) {
        if (q_02 == null || ba.pU != 215 || !finished) {
            return;
        }
        int n4 = (int)(System.currentTimeMillis() / 250L % 4L);
        Image image = BrolyZIntro215.source(BrolyZIntro215.playerPath("Parado", n4));
        if (image == null) {
            return;
        }
        try {
            q_02.a(image, n2 - ORIGIN_X[2][n4], n3 - ORIGIN_Y[2][n4], 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static synchronized void paintTopPriorUltimate(q_0 q_02) {
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        BrolyZIntro215.update();
        if (!started || finished || stage < 0 || stage >= DURATION.length) {
            return;
        }
        try {
            boolean bl2;
            Image image;
            int n2;
            long l2 = System.currentTimeMillis() - stageAt;
            int n3 = BrolyZIntro215.frameFor(stage, l2);
            int n4 = stage == 0 ? (int)(l2 / 33L) : (n2 = stage == 1 || stage == 2 ? (int)(l2 / 50L) : n3);
            if ((composedImage == null || composedStage != stage || composedFrame != n2) && (image = BrolyZIntro215.composed(stage, n3, l2)) != null) {
                composedImage = image;
                composedStage = stage;
                composedFrame = n2;
            }
            if (composedImage == null) {
                return;
            }
            int n5 = q_02.i();
            int n6 = q_02.j();
            int n7 = ai_0.jZ > 0 ? ai_0.jZ : 540;
            int n8 = ai_0.ka > 0 ? ai_0.ka : 304;
            boolean bl3 = bl2 = n5 != 0 || n6 != 0;
            if (bl2) {
                q_02.e(-n5, -n6);
            }
            try {
                q_02.f(0, 0, n7, n8);
                q_02.a(composedImage, n7 / 2, n8 / 2, 3);
            }
            finally {
                if (bl2) {
                    q_02.e(n5, n6);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        stage = -1;
        sourceKeys = new String[16];
        sourceImages = new Image[16];
        composedStage = -1;
        composedFrame = -1;
    }

    public static synchronized void paintTop(q_0 q_02) {
        BrolyZIntro215.paintTopPriorUltimate(q_02);
        BrolyZUltimateMeteor215.paintCinema(q_02);
    }
}

