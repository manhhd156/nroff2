/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.EgoHakaiBall;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;
import patch.HakaiAssistStun;
import patch.HakaiNativeGrowth;
import patch.HakaiNativePivot;

public final class EgoHakaiFinish {
    private static final int FPS_MS = 67;
    private static final int ORB_SCALE_PERCENT = 170;
    private static final int ENTRY_MS = 469;
    private static final int HIT_MS = 200;
    private static final int TOTAL_HITS = 10;
    private static final int LOOP_MS = 2010;
    private static final int EXIT_FRAME_MS = 59;
    private static final int EXIT_MS = 354;
    private static final int TOTAL_MS = 2833;
    private static final String[] MOVE = new String[]{"Special_HakaiBall_Finish_Pt1", "Special_HakaiBall_Finish_Pt2", "Special_HakaiBall_Finish_Final", "GokuMUI_Pt1", "GokuMUI_Pt2", "GokuMUI_Final", "GokuMUI_Assit"};
    private static final int[][] ORIGIN_X = new int[][]{{14, 14}, {14, 14}, {14, 14}, {15, 12, 7, 13, 13, 13, 16}, {13, 13}, {13, 15, 12, 7}, {28, 20, 25}};
    private static final int[][] ORIGIN_Y = new int[][]{{45, 47}, {46, 46}, {47, 47}, {56, 59, 61, 56, 45, 47, 48}, {48, 48}, {48, 56, 59, 61}, {45, 46, 48}};
    private static final Image[][] FRAMES = new Image[7][];
    private static final Image[] WIND_FRAMES = new Image[3];
    private static final Image[] ORB = new Image[6];
    private static final Image[] BURST = new Image[6];
    private static c_0 ego;
    private static c_0 victim;
    private static boolean active;
    private static long startAt;
    private static long renderAt;
    private static int face;
    private static int helperX;
    private static int helperY;
    private static int collisionX;
    private static int collisionY;
    private static int appliedExtraHits;

    private EgoHakaiFinish() {
    }

    public static String[] expandNames(String[] stringArray) {
        String[] stringArray2 = new String[18];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    public static int[] expandCounts(int[] nArray) {
        int[] nArray2 = new int[18];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static int[][] expandInts(int[][] nArray) {
        int[][] nArrayArray = new int[18][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return nArrayArray;
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        Image[][] imageArrayArray = new Image[18][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return imageArrayArray;
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        if (stringArray.length <= 17 || nArray.length <= 17 || nArray2.length <= 17 || nArray3.length <= 17 || nArray4.length <= 17) {
            throw new IllegalStateException("HakaiBall_Finish requires slot 17");
        }
        stringArray[17] = "HakaiBall";
        nArray[17] = nArray[16];
        nArray2[17] = nArray2[16];
        nArray3[17] = nArray3[16];
        nArray4[17] = nArray4[16];
    }

    public static synchronized void reset() {
        HakaiAssistStun.end();
        ego = null;
        victim = null;
        active = false;
        appliedExtraHits = 0;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return active && ego == c_02;
    }

    public static synchronized void onImpact(c_0 c_02, c_0 c_03, long l2) {
        if (active || c_02 == null || c_03 == null) {
            return;
        }
        if (EgoLightCombat.currentMoveForTest() != 17) {
            return;
        }
        if (DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        ego = c_02;
        victim = c_03;
        active = true;
        startAt = l2;
        renderAt = l2;
        face = DH23Access.x(c_03) >= DH23Access.x(c_02) ? 1 : -1;
        helperX = DH23Access.x(c_02) - face * 22;
        helperY = DH23Access.ypos(c_02);
        collisionX = EgoHakaiBall.projectileXForTest();
        collisionY = EgoHakaiBall.projectileYForTest();
        appliedExtraHits = 0;
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2) {
        HakaiAssistStun.refreshFinish(c_03, l2, active);
        if (!active) {
            return;
        }
        if (ego != c_02 || victim != c_03 || DH23Access.hp(c_02) <= 0L) {
            EgoHakaiFinish.reset();
            return;
        }
        renderAt = l2;
        long l3 = l2 - startAt;
        if (l3 < 2479L) {
            int n2 = (int)Math.min(9L, Math.max(0L, l3 / 200L));
            while (appliedExtraHits < n2) {
                if (DH23Access.hp(c_03) > 0L) {
                    DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
                }
                ++appliedExtraHits;
            }
        }
        if (l2 - startAt >= 2833L) {
            EgoHakaiFinish.reset();
        }
    }

    public static synchronized long holdMoveStart(c_0 c_02, long l2, long l3) {
        if (!EgoHakaiFinish.activeFor(c_02)) {
            return l3;
        }
        return l2 - 2730L;
    }

    private static Image load(int n2, int n3) {
        if (FRAMES[n2] == null) {
            EgoHakaiFinish.FRAMES[n2] = new Image[ORIGIN_X[n2].length];
        }
        if (FRAMES[n2][n3] == null) {
            try {
                String string = n3 < 10 ? "00" + n3 : "0" + n3;
                EgoHakaiFinish.FRAMES[n2][n3] = Image.createImage((String)("/x1/ego_finish/" + MOVE[n2] + "_" + string + ".png"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return FRAMES[n2][n3];
    }

    private static Image loadOrbFrame(int n2, boolean bl2) {
        Image[] imageArray;
        Image[] imageArray2 = imageArray = bl2 ? BURST : ORB;
        if (imageArray[n2] == null) {
            try {
                String string = (bl2 ? "Disappear_" : "Orb_") + (n2 < 10 ? "0" : "") + n2;
                imageArray[n2] = EgoHakaiFinish.scaleHakaiImage(Image.createImage((String)("/x1/ego_hakai/" + string + ".png")));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return imageArray[n2];
    }

    public static Image scaleHakaiImage(Image image) {
        return image;
    }

    public static int chargeOrbVariant(int n2) {
        int n3 = EgoLightCombat.currentFrameForTest();
        if (n3 <= 10) {
            return 0;
        }
        if (n3 <= 11) {
            return 1;
        }
        return 2;
    }

    private static void paintCollisionOrb(q_0 q_02, long l2) {
        int n2 = l2 >= 2479L ? 1 : 0;
        int n3 = n2 != 0 ? (int)Math.min(5L, (l2 - 469L - 2010L) / 59L) : (int)(l2 / 67L % 6L);
        try {
            Image image = HakaiNativeGrowth.assist(EgoHakaiFinish.loadOrbFrame(n3, n2 != 0), n3, n2);
            if (image != null) {
                int n4 = image.getWidth();
                int n5 = image.getHeight();
                HakaiNativePivot.drawFinish(q_02, image, 0, 0, n4, n5, 0, collisionX - n4 / 2, collisionY - n5 / 2, 20, n3, n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void draw(q_0 q_02, int n2, int n3, int n4, int n5, int n6) {
        try {
            Image image = EgoHakaiFinish.load(n2, n3);
            if (image == null) {
                return;
            }
            int n7 = image.getWidth();
            int n8 = image.getHeight();
            int n9 = ORIGIN_X[n2][n3];
            int n10 = ORIGIN_Y[n2][n3];
            int n11 = n4 - (n6 < 0 ? n7 - n9 : n9);
            q_02.a(image, 0, 0, n7, n8, n6 < 0 ? 2 : 0, n11, n5 - n10, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Image loadWind(int n2) {
        if (WIND_FRAMES[n2] != null) {
            return WIND_FRAMES[n2];
        }
        try {
            Image image = EgoHakaiFinish.load(6, n2);
            if (image == null) {
                return null;
            }
            int n3 = image.getWidth();
            int n4 = image.getHeight();
            int n5 = 90;
            int[] nArray = new int[n3 * n4];
            int[] nArray2 = new int[n5 * n4];
            image.getRGB(nArray, 0, n3, 0, 0, n3, n4);
            for (int i = 0; i < n4; ++i) {
                for (int j = 0; j < n5; ++j) {
                    nArray2[i * n5 + j] = nArray[i * n3 + j * n3 / n5];
                }
            }
            EgoHakaiFinish.WIND_FRAMES[n2] = Image.createRGBImage((int[])nArray2, (int)n5, (int)n4, (boolean)true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return WIND_FRAMES[n2];
    }

    private static void drawWindOverMui(q_0 q_02, int n2, int n3) {
        try {
            Image image = EgoHakaiFinish.loadWind(n2);
            if (image == null) {
                return;
            }
            int n4 = helperX - face * 2;
            int n5 = image.getWidth();
            Image image2 = EgoHakaiFinish.load(6, n2);
            if (image2 == null || image2.getWidth() <= 0) {
                return;
            }
            int n6 = (ORIGIN_X[6][n2] * n5 + image2.getWidth() / 2) / image2.getWidth();
            int n7 = n4 - (face < 0 ? n5 - n6 : n6);
            int n8 = helperY - ORIGIN_Y[6][n2];
            q_02.a(image, 0, 0, n5, image.getHeight(), face < 0 ? 2 : 0, n7, n8, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean render(c_0 c_02, q_0 q_02) {
        if (!EgoHakaiFinish.activeFor(c_02) || q_02 == null) {
            return false;
        }
        long l2 = Math.max(0L, renderAt - startAt);
        if (l2 < 469L) {
            int n2 = (int)(l2 / 67L);
            int n3 = 0;
            int n4 = Math.min(1, n2);
            int n5 = 3;
            int n6 = Math.min(6, n2);
            int n7 = helperX - face * (6 - n2) * 3;
            EgoHakaiFinish.draw(q_02, n3, n4, DH23Access.x(ego), DH23Access.ypos(ego), face);
            EgoHakaiFinish.draw(q_02, n5, n6, n7, helperY, face);
        } else if (l2 < 2479L) {
            int n8 = (int)((l2 - 469L) / 67L);
            int n9 = 1;
            int n10 = n8 % 2;
            int n11 = 4;
            int n12 = n8 % 2;
            EgoHakaiFinish.draw(q_02, n9, n10, DH23Access.x(ego), DH23Access.ypos(ego), face);
            EgoHakaiFinish.draw(q_02, n11, n12, helperX, helperY, face);
            EgoHakaiFinish.drawWindOverMui(q_02, n8 % 3, n12);
        } else {
            int n13 = (int)((l2 - 469L - 2010L) / 67L);
            int n14 = 2;
            int n15 = Math.min(1, n13);
            int n16 = 5;
            int n17 = Math.min(3, n13);
            EgoHakaiFinish.draw(q_02, n14, n15, DH23Access.x(ego), DH23Access.ypos(ego), face);
            EgoHakaiFinish.draw(q_02, n16, n17, helperX + face * n13 * 3, helperY, face);
        }
        EgoHakaiFinish.paintCollisionOrb(q_02, l2);
        return true;
    }
}

