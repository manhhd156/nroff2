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

public final class BrolyHeavyFx214 {
    private static final int MAP = 214;
    private static final int WIND = 0;
    private static final int HIT = 1;
    private static final int ROCKS = 2;
    private static final int DUST = 3;
    private static final String[] ROOT = new String[]{"/broly214/heavyfx/t351/QuebraVento2/", "/broly214/heavyfx/t335/Hit9/", "/broly214/heavyfx/t324/Rochas/", "/broly214/effects/t322/Animation7/"};
    private static final int[] COUNT = new int[]{7, 3, 18, 9};
    private static final int[] FPS = new int[]{18, 18, 18, 20};
    private static final Image[][] CACHE = new Image[ROOT.length][];
    private static final Effect[] ACTIVE = new Effect[16];
    private static int count;

    private BrolyHeavyFx214() {
    }

    public static synchronized void reset() {
        for (int i = 0; i < count; ++i) {
            BrolyHeavyFx214.ACTIVE[i] = null;
        }
        count = 0;
    }

    private static void add(int n2, int n3, int n4, int n5, long l2) {
        if (count == ACTIVE.length) {
            for (int i = 1; i < count; ++i) {
                BrolyHeavyFx214.ACTIVE[i - 1] = ACTIVE[i];
            }
            --count;
        }
        BrolyHeavyFx214.ACTIVE[BrolyHeavyFx214.count++] = new Effect(n2, n3, n4, n5, l2);
    }

    public static synchronized void spawnRush(int n2, int n3, int n4, long l2) {
        BrolyHeavyFx214.add(0, n2 + (n4 < 0 ? -24 : 24), n3 - 29, n4, l2);
    }

    public static synchronized void spawnHeavyHit(int n2, int n3, int n4, long l2) {
        BrolyHeavyFx214.add(1, n2, n3 - 32, n4, l2);
    }

    public static synchronized void spawnHeadbutt(int n2, int n3, int n4, int n5, long l2) {
        BrolyHeavyFx214.add(1, n2, n3 - 30, n5, l2);
        BrolyHeavyFx214.add(2, n2, n4, n5, l2);
        BrolyHeavyFx214.add(3, n2, n4, n5, l2);
    }

    public static synchronized void spawnLanding(int n2, int n3, int n4, long l2) {
        BrolyHeavyFx214.add(2, n2, n3, n4, l2);
        BrolyHeavyFx214.add(3, n2, n3, n4, l2);
    }

    private static Image image(int n2, int n3) {
        Image image;
        if (CACHE[n2] == null) {
            BrolyHeavyFx214.CACHE[n2] = new Image[COUNT[n2]];
        }
        if ((image = CACHE[n2][n3]) != null) {
            return image;
        }
        String string = n3 < 10 ? "00" + n3 : "0" + n3;
        try {
            BrolyHeavyFx214.CACHE[n2][n3] = image = Image.createImage((String)(ROOT[n2] + "frame_" + string + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return image;
    }

    public static synchronized void render(q_0 q_02) {
        if (q_02 == null || ba.pU != 214) {
            return;
        }
        long l2 = System.currentTimeMillis();
        int n2 = 0;
        while (n2 < count) {
            Effect effect = ACTIVE[n2];
            int n3 = (int)(Math.max(0L, l2 - effect.started) * (long)FPS[effect.type] / 1000L);
            if (n3 >= COUNT[effect.type]) {
                for (int i = n2 + 1; i < count; ++i) {
                    BrolyHeavyFx214.ACTIVE[i - 1] = ACTIVE[i];
                }
                BrolyHeavyFx214.ACTIVE[--BrolyHeavyFx214.count] = null;
                continue;
            }
            Image image = BrolyHeavyFx214.image(effect.type, n3);
            if (image != null) {
                int n4 = image.getWidth();
                int n5 = image.getHeight();
                int n6 = effect.x - n4 / 2;
                int n7 = effect.type == 2 || effect.type == 3 ? effect.y - n5 : effect.y - n5 / 2;
                try {
                    if (effect.face < 0) {
                        q_02.a(image, 0, 0, n4, n5, 2, n6, n7, 20);
                    } else {
                        q_02.a(image, n6, n7, 20);
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            ++n2;
        }
    }

    public static synchronized int activeForTest() {
        return count;
    }

    private static final class Effect {
        int type;
        int x;
        int y;
        int face;
        long started;

        Effect(int n2, int n3, int n4, int n5, long l2) {
            this.type = n2;
            this.x = n3;
            this.y = n4;
            this.face = n5;
            this.started = l2;
        }
    }
}

