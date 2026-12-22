/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ba;
import a.q_0;
import javax.microedition.lcdui.Image;

public final class BrolyMediumFx214 {
    private static final int MAP = 214;
    private static final int HIT = 0;
    private static final int ROCKS = 1;
    private static final int FLASH = 2;
    private static final String[] PATHS = new String[]{"/broly214/effects/t335/Hit3/", "/broly214/effects/t324/Rochas3/", "/broly214/effects/t322/Animation7/"};
    private static final int[] FRAMES = new int[]{6, 9, 9};
    private static final int[] FPS = new int[]{18, 18, 20};
    private static final int[][] PIVOT_X = new int[][]{{31, 36, 37, 45, 47, 48}, {11, 11, 9, 7, 6, 8, 6, 4, 2}, {8, 9, 10, 21, 20, 20, 20, 20, -10}};
    private static final int[][] PIVOT_Y = new int[][]{{30, 36, 40, 47, 49, 52}, {5, 8, 14, 23, 28, 35, 37, 34, 30}, {13, 15, 20, 30, 33, 37, 38, 42, 42}};
    private static final Image[][] CACHE = new Image[PATHS.length][];
    private static final Effect[] ACTIVE = new Effect[12];
    private static int count;

    private BrolyMediumFx214() {
    }

    public static synchronized void reset() {
        for (int i = 0; i < count; ++i) {
            BrolyMediumFx214.ACTIVE[i] = null;
        }
        count = 0;
    }

    private static void add(int n2, int n3, int n4, int n5, long l2) {
        if (count == ACTIVE.length) {
            for (int i = 1; i < count; ++i) {
                BrolyMediumFx214.ACTIVE[i - 1] = ACTIVE[i];
            }
            --count;
        }
        BrolyMediumFx214.ACTIVE[BrolyMediumFx214.count++] = new Effect(n2, n3, n4, n5, l2);
    }

    public static synchronized void spawnNormal(int n2, int n3, int n4, long l2) {
        BrolyMediumFx214.add(0, n2, n3 - 31, n4, l2);
    }

    public static synchronized void spawnCrouch(int n2, int n3, int n4, long l2) {
        BrolyMediumFx214.add(0, n2, n3 - 31, n4, l2);
        BrolyMediumFx214.add(1, n2, n3, n4, l2);
        BrolyMediumFx214.add(2, n2, n3, n4, l2);
    }

    public static synchronized void spawnAerial(int n2, int n3, int n4, long l2) {
        BrolyMediumFx214.add(0, n2, n3 - 35, n4, l2);
    }

    private static Image image(int n2, int n3) {
        if (CACHE[n2] == null) {
            BrolyMediumFx214.CACHE[n2] = new Image[FRAMES[n2]];
        }
        if (CACHE[n2][n3] != null) {
            return CACHE[n2][n3];
        }
        String string = n3 < 10 ? "00" + n3 : "0" + n3;
        try {
            Image image;
            BrolyMediumFx214.CACHE[n2][n3] = image = Image.createImage((String)(PATHS[n2] + "frame_" + string + ".png"));
            return image;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static synchronized void render(q_0 q_02) {
        if (q_02 == null || ba.pU != 214 || count == 0) {
            return;
        }
        long l2 = System.currentTimeMillis();
        int n2 = 0;
        while (n2 < count) {
            Effect effect = ACTIVE[n2];
            long l3 = Math.max(0L, l2 - effect.startedAt);
            int n3 = (int)(l3 * (long)FPS[effect.type] / 1000L);
            if (n3 >= FRAMES[effect.type]) {
                for (int i = n2 + 1; i < count; ++i) {
                    BrolyMediumFx214.ACTIVE[i - 1] = ACTIVE[i];
                }
                BrolyMediumFx214.ACTIVE[--BrolyMediumFx214.count] = null;
                continue;
            }
            Image image = BrolyMediumFx214.image(effect.type, n3);
            if (image != null) {
                int n4 = image.getWidth();
                int n5 = image.getHeight();
                int n6 = PIVOT_X[effect.type][n3];
                int n7 = effect.type == 0 ? effect.y - PIVOT_Y[effect.type][n3] : effect.y - n5;
                try {
                    if (effect.face < 0) {
                        q_02.a(image, 0, 0, n4, n5, 2, effect.x - (n4 - n6), n7, 20);
                    } else {
                        q_02.a(image, effect.x - n6, n7, 20);
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            ++n2;
        }
    }

    public static synchronized int activeCountForTest() {
        return count;
    }

    private static final class Effect {
        int type;
        int x;
        int y;
        int face;
        long startedAt;

        Effect(int n2, int n3, int n4, int n5, long l2) {
            this.type = n2;
            this.x = n3;
            this.y = n4;
            this.face = n5;
            this.startedAt = l2;
        }
    }
}

