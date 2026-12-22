/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import patch.BlackRoseBoss;
import patch.BlackRoseIntroSupport;
import patch.ServerGameClock;

public final class RoseBossAura {
    private static Image aura;
    private static boolean tried;
    private static final int[][] FRAMES;
    private static boolean gateTrackInit;
    private static int gatePrevCostume;
    private static boolean gateWaitIntro;
    private static boolean gateIntroSeen;
    private static boolean gatePosInit;
    private static int gateLastX;
    private static long gateMoveUntil;

    private RoseBossAura() {
    }

    private static void ensure() {
        if (tried) {
            return;
        }
        tried = true;
        try {
            aura = Image.createImage((String)"/x1/blackrose/aura_365_GokuBlackAura_Effect3.png");
        }
        catch (Throwable throwable) {
            aura = null;
        }
    }

    private static void paintRawV40(c_0 c_02, q_0 q_02, int n2, int n3, int n4) {
        if (c_02 == null || q_02 == null || !BlackRoseBoss.hasRoseCostume(c_02)) {
            return;
        }
        RoseBossAura.ensure();
        if (aura == null || q_02.a == null) {
            return;
        }
        int n5 = (int)(ServerGameClock.nowMillis() / 63L % (long)FRAMES.length);
        RoseBossAura.draw(q_02.a, aura, FRAMES[n5], n2, n3, n4);
    }

    private static void draw(Graphics graphics, Image image, int[] nArray, int n2, int n3, int n4) {
        int n5;
        int n6 = nArray[0];
        int n7 = nArray[1];
        int n8 = nArray[2];
        int n9 = nArray[3];
        int n10 = nArray[4] * n8 / 10000;
        int n11 = nArray[5] * n9 / 10000;
        int n12 = 0;
        if (n4 < 0) {
            n12 = 2;
            n5 = n2 - (n8 - n10);
        } else {
            n5 = n2 - n10;
        }
        int n13 = n3 - n11;
        graphics.drawRegion(image, n6, n7, n8, n9, n12, n5, n13, 20);
    }

    public static void paint(c_0 c_02, q_0 q_02, int n2, int n3, int n4) {
        if (c_02 == null || q_02 == null) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        int n5 = BlackRoseBoss.costumeEquippedId(c_02);
        if (c_0.a_c_0_a() == c_02) {
            int n6;
            if (!gateTrackInit) {
                gateTrackInit = true;
                gatePrevCostume = n5;
            }
            if (n5 != gatePrevCostume) {
                if (gatePrevCostume == 1732 && n5 == 1731) {
                    gateWaitIntro = true;
                    gateIntroSeen = false;
                } else if (n5 != 1731) {
                    gateWaitIntro = false;
                    gateIntroSeen = false;
                }
                gatePrevCostume = n5;
            }
            if (!gatePosInit) {
                gatePosInit = true;
                gateLastX = n2;
            } else {
                n6 = n2 - gateLastX;
                if (n6 > 1 || n6 < -1) {
                    gateMoveUntil = l2 + 220L;
                }
            }
            gateLastX = n2;
            n6 = BlackRoseIntroSupport.isActive(c_02) ? 1 : 0;
            if (n6 != 0) {
                if (gateWaitIntro) {
                    gateIntroSeen = true;
                }
                return;
            }
            if (gateWaitIntro) {
                if (!gateIntroSeen) {
                    return;
                }
                gateWaitIntro = false;
                gateIntroSeen = false;
            }
        } else if (BlackRoseIntroSupport.isActive(c_02)) {
            return;
        }
        if (n5 != 1731) {
            return;
        }
        if (l2 < BlackRoseBoss.costumeMoveUntil) {
            return;
        }
        if (l2 < gateMoveUntil) {
            return;
        }
        if (!BlackRoseBoss.isRoseAuraIdle(c_02)) {
            return;
        }
        RoseBossAura.paintRawV40(c_02, q_02, n2, n3, n4);
    }

    static {
        FRAMES = new int[][]{{1, 1, 87, 103, 5172, 8447}, {89, 1, 86, 108, 5581, 8333}, {176, 1, 85, 104, 5412, 8365}};
    }
}

