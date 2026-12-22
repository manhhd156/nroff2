/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import javax.microedition.lcdui.Image;

public final class BeastSkillSixCinematicMatte {
    private static final int[] FRAME_WIDTH = new int[]{36, 35, 31, 61, 70, 70, 69, 70, 70, 70, 70, 70, 70, 70, 70, 70, 70, 70, 70, 70, 70, 70, 70};
    private static final int[] FRAME_HEIGHT = new int[]{45, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48};
    private static final int[] ORIGIN_X = new int[]{29, 35, 35, 34, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35};
    private static final int[] ORIGIN_Y = new int[]{24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24};

    private BeastSkillSixCinematicMatte() {
    }

    public static Image renderFrame(Image image, int n2) {
        if (image == null || n2 < 0 || n2 >= FRAME_WIDTH.length) {
            return image;
        }
        try {
            int n3 = image.getWidth();
            int n4 = image.getHeight();
            if (n3 != 540 || n4 != 304) {
                return image;
            }
            int[] nArray = new int[n3 * n4];
            image.getRGB(nArray, 0, n3, 0, 0, n3, n4);
            int n5 = FRAME_WIDTH[n2] * 3 - ORIGIN_X[n2] * 6;
            int n6 = FRAME_HEIGHT[n2] * 3 - ORIGIN_Y[n2] * 6;
            int n7 = (n4 * 540 + 210) / 420;
            int[] nArray2 = new int[540 * n7];
            for (int i = 0; i < n7; ++i) {
                int n8 = i * 420 / 540 - n6;
                int n9 = i * 540;
                for (int j = 0; j < 540; ++j) {
                    int n10 = 60 + j * 420 / 540 - n5;
                    int n11 = -16777216;
                    if (n10 >= 0 && n10 < n3 && n8 >= 0 && n8 < n4) {
                        n11 |= nArray[n8 * n3 + n10] & 0xFFFFFF;
                    }
                    nArray2[n9 + j] = n11;
                }
            }
            return Image.createRGBImage((int[])nArray2, (int)540, (int)n7, (boolean)true);
        }
        catch (Throwable throwable) {
            return image;
        }
    }
}

