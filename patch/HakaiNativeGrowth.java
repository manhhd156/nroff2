/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import javax.microedition.lcdui.Image;

public final class HakaiNativeGrowth {
    private static final int FRAMES = 6;
    private static final int STEPS = 28;
    private static final int START_MS = 67;
    private static final int GROW_MS = 467;
    private static final float NATIVE_ACTOR_SCALE = 3.8f;
    private static final int[] WIDTHS = new int[]{224, 233, 225, 226, 223, 223};
    private static final int[] HEIGHTS = new int[]{215, 211, 213, 215, 211, 213};
    private static final int[][] SOURCE_PIXELS = new int[6][];
    private static final int[] SOURCE_WIDTHS = new int[6];
    private static final int[] SOURCE_HEIGHTS = new int[6];
    private static final Image[][] CACHE = new Image[6][29];

    private HakaiNativeGrowth() {
    }

    private static int normalizedFrame(int n2) {
        int n3 = n2 % 6;
        return n3 < 0 ? n3 + 6 : n3;
    }

    private static int progress(long l2) {
        long l3 = l2 - 67L;
        if (l3 <= 0L) {
            return 0;
        }
        if (l3 >= 467L) {
            return 28;
        }
        return (int)((l3 * 28L + 233L) / 467L);
    }

    public static int widthForTest(int n2, int n3) {
        int n4 = HakaiNativeGrowth.normalizedFrame(n2);
        int n5 = Math.max(0, Math.min(28, n3));
        return Math.max(1, Math.round(((float)WIDTHS[n4] * 0.2f + 322.0f * (float)n5 / 28.0f) / 3.8f));
    }

    public static int heightForTest(int n2, int n3) {
        int n4 = HakaiNativeGrowth.normalizedFrame(n2);
        int n5 = Math.max(0, Math.min(28, n3));
        return Math.max(1, Math.round(((float)HEIGHTS[n4] * 0.2f + 298.66666f * (float)n5 / 28.0f) / 3.8f));
    }

    private static boolean ensureSource(int n2) {
        if (SOURCE_PIXELS[n2] != null) {
            return true;
        }
        try {
            String string = n2 < 10 ? "0" + n2 : String.valueOf(n2);
            Image image = Image.createImage((String)("/x1/ego_hakai/Orb_" + string + ".png"));
            int n3 = image.getWidth();
            int n4 = image.getHeight();
            if (n3 <= 0 || n4 <= 0) {
                return false;
            }
            int[] nArray = new int[n3 * n4];
            image.getRGB(nArray, 0, n3, 0, 0, n3, n4);
            HakaiNativeGrowth.SOURCE_WIDTHS[n2] = n3;
            HakaiNativeGrowth.SOURCE_HEIGHTS[n2] = n4;
            HakaiNativeGrowth.SOURCE_PIXELS[n2] = nArray;
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static Image load(int n2, int n3, Image image) {
        int n4;
        int n5 = HakaiNativeGrowth.normalizedFrame(n2);
        Image image2 = CACHE[n5][n4 = Math.max(0, Math.min(28, n3))];
        if (image2 != null) {
            return image2;
        }
        if (!HakaiNativeGrowth.ensureSource(n5)) {
            return image;
        }
        int n6 = HakaiNativeGrowth.widthForTest(n5, n4);
        int n7 = HakaiNativeGrowth.heightForTest(n5, n4);
        int n8 = SOURCE_WIDTHS[n5];
        int n9 = SOURCE_HEIGHTS[n5];
        int[] nArray = SOURCE_PIXELS[n5];
        int[] nArray2 = new int[n6 * n7];
        for (int i = 0; i < n7; ++i) {
            int n10 = i * n9 / n7;
            int n11 = i * n6;
            int n12 = n10 * n8;
            for (int j = 0; j < n6; ++j) {
                nArray2[n11 + j] = nArray[n12 + j * n8 / n6];
            }
        }
        try {
            Image image3;
            HakaiNativeGrowth.CACHE[n5][n4] = image3 = Image.createRGBImage((int[])nArray2, (int)n6, (int)n7, (boolean)true);
            return image3;
        }
        catch (Throwable throwable) {
            return image;
        }
    }

    public static synchronized Image charge(Image image, int n2, long l2) {
        return HakaiNativeGrowth.load(n2, HakaiNativeGrowth.progress(l2), image);
    }

    public static synchronized Image assist(Image image, int n2, int n3) {
        return n3 != 0 ? image : HakaiNativeGrowth.load(n2, 28, image);
    }
}

