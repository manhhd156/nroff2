/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.q_0;
import javax.microedition.lcdui.Image;

public final class BrolyFuryDust377 {
    private static final Image[] FRAMES = new Image[6];
    private static final int DURATION_MS = 400;
    private static final int FRAMERATE = 15;
    private static final int GROUND_VISUAL_OFFSET = 8;

    private BrolyFuryDust377() {
    }

    public static int frameIndexForTest(long l2) {
        if (l2 < 0L || l2 >= 400L) {
            return -1;
        }
        return Math.min(5, (int)(l2 * 15L / 1000L));
    }

    private static Image frame(int n2) {
        if (n2 < 0 || n2 >= FRAMES.length) {
            return null;
        }
        if (FRAMES[n2] == null) {
            String string = n2 < 10 ? "00" : "0";
            try {
                BrolyFuryDust377.FRAMES[n2] = Image.createImage((String)("/broly214/heave/dust/frame_" + string + n2 + ".png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return FRAMES[n2];
    }

    public static synchronized void render(q_0 q_02, long l2, int n2, int n3) {
        if (q_02 == null || l2 <= 0L) {
            return;
        }
        int n4 = BrolyFuryDust377.frameIndexForTest(System.currentTimeMillis() - l2);
        if (n4 < 0) {
            return;
        }
        Image image = BrolyFuryDust377.frame(n4);
        if (image == null) {
            return;
        }
        try {
            q_02.a(image, n2 - image.getWidth() / 2, n3 - image.getHeight() + 8, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

