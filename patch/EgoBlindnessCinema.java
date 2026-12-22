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
import patch.EgoBlindnessCombat;
import patch.EgoHakaiUltimate;

public final class EgoBlindnessCinema {
    private static final int INTRO_WIDTH = 540;
    private static final int INTRO_HEIGHT = 304;
    private static final int TOTAL_MS = 1045;
    private static final String ROOT = "/x1/ego_blind/";
    private static final String[] ANIM = new String[]{"VegetaEgo_Blindness_Pt1", "VegetaEgo_Blindness_Pt2", "VegetaEgo_Blindness_Final"};
    private static int cachedPart = -1;
    private static int cachedFrame = -1;
    private static Image cachedImage;

    private EgoBlindnessCinema() {
    }

    public static void skipWorldCinema(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
    }

    private static String three(int n2) {
        if (n2 < 10) {
            return "00" + n2;
        }
        if (n2 < 100) {
            return "0" + n2;
        }
        return String.valueOf(n2);
    }

    private static Image frame(int n2, int n3) {
        if (n2 == cachedPart && n3 == cachedFrame) {
            return cachedImage;
        }
        cachedPart = n2;
        cachedFrame = n3;
        cachedImage = null;
        try {
            Image image = Image.createImage((String)(ROOT + ANIM[n2] + "_" + EgoBlindnessCinema.three(n3) + ".png"));
            int n4 = image.getWidth();
            int n5 = image.getHeight();
            if (n4 <= 0 || n5 <= 0) {
                return null;
            }
            int[] nArray = new int[n4 * n5];
            image.getRGB(nArray, 0, n4, 0, 0, n4, n5);
            int[] nArray2 = new int[164160];
            for (int i = 0; i < 304; ++i) {
                int n6 = i * n5 / 304 * n4;
                int n7 = i * 540;
                for (int j = 0; j < 540; ++j) {
                    nArray2[n7 + j] = nArray[n6 + j * n4 / 540];
                }
            }
            cachedImage = Image.createRGBImage((int[])nArray2, (int)540, (int)304, (boolean)true);
        }
        catch (Throwable throwable) {
            cachedImage = null;
        }
        return cachedImage;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static synchronized void paintTop(q_0 q_02) {
        int n2;
        int n3;
        if (q_02 == null) {
            EgoHakaiUltimate.paintTop(q_02);
            return;
        }
        long l2 = EgoBlindnessCombat.hitAtForTest();
        if (l2 < 0L) {
            EgoHakaiUltimate.paintTop(q_02);
            return;
        }
        long l3 = System.currentTimeMillis() - l2;
        if (l3 < 0L || l3 >= 1045L) {
            EgoHakaiUltimate.paintTop(q_02);
            return;
        }
        if (l3 < 400L) {
            n3 = 0;
            n2 = (int)(l3 * 15L / 1000L);
        } else if (l3 < 600L) {
            n3 = 1;
            n2 = (int)((l3 - 400L) * 15L / 1000L) % 3;
        } else {
            n3 = 2;
            n2 = (int)((l3 - 600L) * 18L / 1000L);
        }
        if (n2 < 0 || n2 >= (n3 == 0 ? 6 : (n3 == 1 ? 3 : 8))) {
            EgoHakaiUltimate.paintTop(q_02);
            return;
        }
        Image image = EgoBlindnessCinema.frame(n3, n2);
        if (image == null) {
            EgoHakaiUltimate.paintTop(q_02);
            return;
        }
        int n4 = 0;
        int n5 = 0;
        boolean bl2 = false;
        try {
            n4 = q_02.i();
            n5 = q_02.j();
            if (n4 != 0 || n5 != 0) {
                q_02.e(-n4, -n5);
                bl2 = true;
            }
            int n6 = ai_0.jZ;
            int n7 = ai_0.ka;
            q_02.f(0, 0, n6, n7);
            q_02.p(0);
            q_02.e(0, 0, n6, n7);
            q_02.a(image, n6 / 2, n7 / 2, 3);
        }
        catch (Throwable throwable) {
        }
        finally {
            if (bl2) {
                try {
                    q_02.e(n4, n5);
                }
                catch (Throwable throwable) {}
            }
        }
        EgoHakaiUltimate.paintTop(q_02);
    }
}

