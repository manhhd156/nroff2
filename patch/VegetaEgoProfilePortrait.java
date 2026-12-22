/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.KKRBridge;

public final class VegetaEgoProfilePortrait {
    private static boolean triedEgo;
    private static boolean triedGoku;
    private static boolean triedMui;
    private static Image egoPortrait;
    private static Image gokuPortrait;
    private static Image muiPortrait;

    private VegetaEgoProfilePortrait() {
    }

    private static boolean render(q_0 q_02, int n2, int n3, int n4) {
        if (q_02 == null) {
            return false;
        }
        try {
            Image image = null;
            if (n4 == 2) {
                if (!triedMui) {
                    triedMui = true;
                    try {
                        muiPortrait = Image.createImage((String)"/x1/portraits/goku_mui_17632.png");
                    }
                    catch (Throwable throwable) {
                        muiPortrait = null;
                    }
                }
                image = muiPortrait;
            } else if (n4 == 1) {
                if (!triedGoku) {
                    triedGoku = true;
                    try {
                        gokuPortrait = Image.createImage((String)"/x1/portraits/goku_ui_sign_16977.png");
                    }
                    catch (Throwable throwable) {
                        gokuPortrait = null;
                    }
                }
                image = gokuPortrait;
            } else {
                if (!triedEgo) {
                    triedEgo = true;
                    try {
                        egoPortrait = Image.createImage((String)"/x1/portraits/vegeta_ego_25141.png");
                    }
                    catch (Throwable throwable) {
                        egoPortrait = null;
                    }
                }
                image = egoPortrait;
            }
            if (image == null) {
                return false;
            }
            q_02.a(image, n2 - 34, n3 - 60, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean drawForParts(int[] nArray, q_0 q_02, int n2, int n3) {
        try {
            if (nArray == null || nArray.length < 3) {
                return false;
            }
            if (nArray[0] == 2102 && nArray[1] == 2103 && nArray[2] == 2104) {
                return VegetaEgoProfilePortrait.render(q_02, n2, n3, 0);
            }
            if (nArray[0] == 2202 && nArray[1] == 2203 && nArray[2] == 2204) {
                return VegetaEgoProfilePortrait.render(q_02, n2, n3, 1);
            }
            if (nArray[0] == 2290 && nArray[1] == 2291 && nArray[2] == 2292) {
                return VegetaEgoProfilePortrait.render(q_02, n2, n3, 2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    public static void draw(c_0 c_02, q_0 q_02, int n2, int n3, int n4, int n5, boolean bl2) {
        try {
            if (c_02 != null) {
                int n6 = KKRBridge.charHead(c_02);
                int n7 = KKRBridge.charBody(c_02);
                int n8 = KKRBridge.charLeg(c_02);
                if ((n6 == 2102 || n7 == 2103 && n8 == 2104) && VegetaEgoProfilePortrait.render(q_02, n2, n3, 0)) {
                    return;
                }
                if ((n6 == 2202 || n7 == 2203 && n8 == 2204) && VegetaEgoProfilePortrait.render(q_02, n2, n3, 1)) {
                    return;
                }
                if ((n6 == 2290 || n7 == 2291 && n8 == 2292) && VegetaEgoProfilePortrait.render(q_02, n2, n3, 2)) {
                    return;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (c_02 != null) {
            c_02.a(q_02, n2, n3, n4, n5, bl2);
        }
    }
}

