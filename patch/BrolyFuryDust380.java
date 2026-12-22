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
import patch.BrolyChargeGroundDust379;

public final class BrolyFuryDust380 {
    private static final int SLOTS = 12;
    private static final int FRAMES = 6;
    private static final int FPS = 15;
    private static final long LIFE_MS = 400L;
    private static final Image[] IMAGES = new Image[6];
    private static final int[] X = new int[12];
    private static final int[] Y = new int[12];
    private static final long[] BORN = new long[12];
    private static int cursor;

    private BrolyFuryDust380() {
    }

    public static synchronized void reset() {
        for (int i = 0; i < 12; ++i) {
            BrolyFuryDust380.BORN[i] = 0L;
        }
        cursor = 0;
    }

    private static void spawn(int n2, int n3, long l2) {
        if (l2 <= 0L) {
            return;
        }
        int n4 = cursor++ % 12;
        BrolyFuryDust380.X[n4] = n2;
        BrolyFuryDust380.Y[n4] = n3;
        BrolyFuryDust380.BORN[n4] = l2;
    }

    public static synchronized void spawnAtImpact(int n2, int n3, long l2) {
        int n4 = BrolyChargeGroundDust379.groundYPlus30(n2, n3) - 30;
        BrolyFuryDust380.spawn(n2, n4, l2);
    }

    public static synchronized void spawnAtLanding(int n2, int n3, long l2) {
        BrolyFuryDust380.spawn(n2, n3, l2);
    }

    public static int frameForTest(long l2) {
        if (l2 < 0L || l2 >= 400L) {
            return -1;
        }
        return Math.min(5, (int)(l2 * 15L / 1000L));
    }

    private static Image image(int n2) {
        if (n2 < 0 || n2 >= 6) {
            return null;
        }
        if (IMAGES[n2] == null) {
            try {
                BrolyFuryDust380.IMAGES[n2] = Image.createImage((String)("/broly214/heave/dust/frame_00" + n2 + ".png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return IMAGES[n2];
    }

    public static synchronized void render(q_0 q_02) {
        if (q_02 == null || ba.pU != 214) {
            return;
        }
        long l2 = System.currentTimeMillis();
        for (int i = 0; i < 12; ++i) {
            long l3 = BORN[i];
            if (l3 == 0L) continue;
            int n2 = BrolyFuryDust380.frameForTest(l2 - l3);
            if (n2 < 0) {
                if (l2 < l3) continue;
                BrolyFuryDust380.BORN[i] = 0L;
                continue;
            }
            Image image = BrolyFuryDust380.image(n2);
            if (image == null) continue;
            try {
                q_02.a(image, X[i] - image.getWidth() / 2, Y[i] - image.getHeight() + 8, 20);
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }
}

