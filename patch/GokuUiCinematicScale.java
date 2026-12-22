/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import javax.microedition.lcdui.Image;

public final class GokuUiCinematicScale {
    private GokuUiCinematicScale() {
    }

    public static Image load(String string) {
        Image image = Image.createImage((String)string);
        if (image == null) {
            return null;
        }
        int n2 = image.getWidth();
        int n3 = image.getHeight();
        if (n2 != 612 || n3 != 344) {
            return image;
        }
        try {
            int[] nArray = new int[n2 * n3];
            image.getRGB(nArray, 0, n2, 0, 0, n2, n3);
            int[] nArray2 = new int[164160];
            for (int i = 0; i < 304; ++i) {
                int n4 = i * n3 / 304;
                int n5 = n4 * n2;
                int n6 = i * 540;
                for (int j = 0; j < 540; ++j) {
                    int n7 = j * n2 / 540;
                    nArray2[n6 + j] = nArray[n5 + n7];
                }
            }
            return Image.createRGBImage((int[])nArray2, (int)540, (int)304, (boolean)true);
        }
        catch (Throwable throwable) {
            return image;
        }
    }
}

