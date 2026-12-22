/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.q_0;
import javax.microedition.lcdui.Image;

public final class HakaiNativePivot {
    private static final int[] HAKAI_WIDTH = new int[]{224, 233, 225, 226, 223, 223};
    private static final int[] HAKAI_HEIGHT = new int[]{215, 211, 213, 215, 211, 213};
    private static final int[] HAKAI_ORIGIN_X = new int[]{108, 118, 119, 119, 118, 107};
    private static final int[] HAKAI_ORIGIN_Y = new int[]{108, 106, 107, 108, 106, 107};
    private static final int[] FADE_WIDTH = new int[]{219, 231, 248, 256, 247, 255};
    private static final int[] FADE_HEIGHT = new int[]{227, 228, 241, 252, 246, 262};
    private static final int[] FADE_ORIGIN_X = new int[]{105, 117, 129, 133, 133, 134};
    private static final int[] FADE_ORIGIN_Y = new int[]{123, 115, 121, 126, 124, 132};

    private HakaiNativePivot() {
    }

    private static int origin(int n2, int n3, int n4) {
        return (n2 * n3 * 2 + n4) / (2 * n4);
    }

    public static void drawNormal(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11) {
        HakaiNativePivot.draw(q_02, image, n2, n3, n4, n5, n6, n7, n8, n9, n10, n11 == 2);
    }

    public static void drawFinish(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11) {
        HakaiNativePivot.draw(q_02, image, n2, n3, n4, n5, n6, n7, n8, n9, n10, n11 != 0);
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, boolean bl2) {
        if (q_02 == null || image == null) {
            return;
        }
        int n11 = n10 % 6;
        if (n11 < 0) {
            n11 += 6;
        }
        int[] nArray = bl2 ? FADE_WIDTH : HAKAI_WIDTH;
        int[] nArray2 = bl2 ? FADE_HEIGHT : HAKAI_HEIGHT;
        int[] nArray3 = bl2 ? FADE_ORIGIN_X : HAKAI_ORIGIN_X;
        int[] nArray4 = bl2 ? FADE_ORIGIN_Y : HAKAI_ORIGIN_Y;
        int n12 = n7 + n4 / 2;
        int n13 = n8 + n5 / 2;
        int n14 = n12 - HakaiNativePivot.origin(n4, nArray3[n11], nArray[n11]);
        int n15 = n13 - HakaiNativePivot.origin(n5, nArray4[n11], nArray2[n11]);
        q_02.a(image, n2, n3, n4, n5, n6, n14, n15, n9);
    }
}

