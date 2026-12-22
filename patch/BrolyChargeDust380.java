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
import patch.BrolyChargeGroundDust379;
import patch.DH23Access;

public final class BrolyChargeDust380 {
    private static final int FIRST = 0;
    private static final int LOOP_COUNT = 9;
    private static final int FPS = 24;
    private static final int STAGGER_MS = 170;
    private static final Image[] IMAGES = new Image[9];

    private BrolyChargeDust380() {
    }

    public static void skipLegacyDustGroup(q_0 q_02, int n2, int n3, int n4, int n5, boolean bl2) {
    }

    public static int frameForTest(long l2, int n2) {
        if (l2 < 0L) {
            return -1;
        }
        return 0 + (int)((l2 + (long)n2) * 24L / 1000L % 9L);
    }

    private static Image image(int n2) {
        if (n2 < 0 || n2 >= 9) {
            return null;
        }
        if (IMAGES[n2] == null) {
            String string = n2 < 10 ? "00" : "0";
            try {
                BrolyChargeDust380.IMAGES[n2] = Image.createImage((String)("/broly214/gigantic_charge/energy/frame_" + string + n2 + ".png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return IMAGES[n2];
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3) {
        if (image == null) {
            return;
        }
        try {
            q_02.a(image, n2 - image.getWidth() / 2, n3 - image.getHeight() + 4, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void render(q_0 q_02, c_0 c_02, int n2, int n3, long l2, long l3) {
        if (q_02 == null || c_02 == null || ba.pU != 214 || l3 <= 0L || l2 < l3 || n2 != 2 && n2 != 3) {
            return;
        }
        int n4 = DH23Access.x(c_02);
        int n5 = DH23Access.ypos(c_02);
        int n6 = BrolyChargeGroundDust379.groundYPlus30(n4, n5) - 30;
        long l4 = l2 - l3;
        BrolyChargeDust380.draw(q_02, BrolyChargeDust380.image(BrolyChargeDust380.frameForTest(l4, 0)), n4 - 7, n6);
        BrolyChargeDust380.draw(q_02, BrolyChargeDust380.image(BrolyChargeDust380.frameForTest(l4, 170)), n4 + 7, n6);
    }
}

