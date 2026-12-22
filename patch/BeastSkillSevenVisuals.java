/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.q_0;
import javax.microedition.lcdui.Image;

public final class BeastSkillSevenVisuals {
    private static final int FLASH_FRAMES = 6;
    private static final int FLASH_FPS = 15;
    private static final Image[] SCREEN_FLASH = new Image[6];
    private static int screenWidth = -1;
    private static int screenHeight = -1;
    private static long flashStart = -1L;
    private static int lastFlashFrame = -1;

    private BeastSkillSevenVisuals() {
    }

    public static int direction(int n2, int n3) {
        return n2 >= n3 ? 1 : -1;
    }

    public static int cinematicDirection(int n2) {
        return -n2;
    }

    public static synchronized Image opacity70IfThird(Image image, int n2, int n3) {
        return image;
    }

    private static Image screenFlash(int n2, int n3, int n4) {
        if (screenWidth != n3 || screenHeight != n4) {
            for (int i = 0; i < SCREEN_FLASH.length; ++i) {
                BeastSkillSevenVisuals.SCREEN_FLASH[i] = null;
            }
            screenWidth = n3;
            screenHeight = n4;
        }
        if (SCREEN_FLASH[n2] != null) {
            return SCREEN_FLASH[n2];
        }
        Image image = Image.createImage((String)("/x1/beast_intro/skill7/effects/Background_Flash/frame_00" + n2 + ".png"));
        int n5 = image.getWidth();
        int n6 = image.getHeight();
        int[] nArray = new int[n5 * n6];
        image.getRGB(nArray, 0, n5, 0, 0, n5, n6);
        int[] nArray2 = new int[n3 * n4];
        for (int i = 0; i < n4; ++i) {
            int n7 = i * n6 / n4 * n5;
            int n8 = i * n3;
            for (int j = 0; j < n3; ++j) {
                int n9 = nArray[n7 + j * n5 / n3];
                nArray2[n8 + j] = 0xFF000000 | n9 & 0xFFFFFF;
            }
        }
        BeastSkillSevenVisuals.SCREEN_FLASH[n2] = Image.createRGBImage((int[])nArray2, (int)n3, (int)n4, (boolean)true);
        return SCREEN_FLASH[n2];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static synchronized void drawFlash(q_0 q_02, int n2, int n3, long l2, int n4, int n5) {
        block13: {
            int n6;
            if (n2 != 7 || n3 < 7) {
                if (n2 <= 7) {
                    flashStart = -1L;
                    lastFlashFrame = -1;
                }
                return;
            }
            if (flashStart < 0L || n3 < lastFlashFrame) {
                flashStart = l2;
            }
            lastFlashFrame = n3;
            long l3 = l2 - flashStart;
            if (l3 < 0L) {
                l3 = 0L;
            }
            if ((n6 = (int)(l3 * 15L / 1000L)) >= 6) {
                return;
            }
            try {
                int n7 = ai_0.jZ;
                int n8 = ai_0.ka;
                if (n7 <= 0 || n8 <= 0 || (long)n7 * (long)n8 > 2000000L) {
                    return;
                }
                Image image = BeastSkillSevenVisuals.screenFlash(n6, n7, n8);
                if (image == null) break block13;
                int n9 = q_02.i();
                int n10 = q_02.j();
                if (n9 != 0 || n10 != 0) {
                    q_02.e(-n9, -n10);
                }
                try {
                    q_02.a(image, n7 / 2, n8 / 2, 3);
                }
                finally {
                    if (n9 != 0 || n10 != 0) {
                        q_02.e(n9, n10);
                    }
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }
}

