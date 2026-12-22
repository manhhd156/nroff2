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
import patch.DH23Access;
import patch.EgoAirDive;
import patch.EgoAirMedium;
import patch.EgoChaseMotion;
import patch.EgoControlPause;
import patch.EgoFlight;
import patch.EgoHeavyCombat;
import patch.EgoLightCombat;
import patch.EgoMediumCombat;

public final class EgoIntroIdle {
    private static final Image[] idle = new Image[4];
    private static final Image[] start = new Image[7];
    private static final Image[] dash = new Image[4];
    private static Image walk;
    private static boolean walkTried;
    private static final int[] IDLE_PX;
    private static final int[] IDLE_PY;
    private static final int[] START_PX;
    private static final int[] START_PY;
    private static final int[] DASH_PX;
    private static final int[] DASH_PY;
    private static EgoIntroIdle self;

    private EgoIntroIdle() {
    }

    private static Image load(Image[] imageArray, int n2, String string, int n3) {
        if (imageArray[n2] == null) {
            try {
                String string2 = n3 == 2 ? (n2 < 10 ? "0" + n2 : "" + n2) : (n2 < 10 ? "00" + n2 : (n2 < 100 ? "0" + n2 : "" + n2));
                imageArray[n2] = Image.createImage((String)(string + string2 + ".png"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return imageArray[n2];
    }

    private static synchronized void cc$paint(c_0 c_02, q_0 q_02) {
        if (c_02 == null || q_02 == null) {
            return;
        }
        try {
            int n2;
            int n3;
            Image image;
            long l2;
            EgoChaseMotion.arm(c_02);
            EgoChaseMotion.stabilize(c_02);
            if (EgoHeavyCombat.render(c_02, q_02)) {
                return;
            }
            if (EgoMediumCombat.render(c_02, q_02)) {
                return;
            }
            if (EgoLightCombat.render(c_02, q_02)) {
                return;
            }
            if (EgoAirDive.render(c_02, q_02)) {
                return;
            }
            if (EgoAirMedium.render(c_02, q_02)) {
                return;
            }
            if (EgoFlight.render(c_02, q_02)) {
                return;
            }
            boolean bl2 = EgoFlight.showingDash(c_02);
            int n4 = bl2 ? EgoFlight.dashPhase(c_02) : EgoChaseMotion.phase(c_02);
            long l3 = l2 = bl2 ? EgoFlight.dashElapsed(c_02) : EgoChaseMotion.phaseElapsed(c_02);
            if (n4 == 1) {
                int n5 = (int)(l2 / 34L);
                if (n5 > 6) {
                    n5 = 6;
                }
                image = EgoIntroIdle.load(start, n5, "/x1/ego_chase/Dash_Start_", 3);
                n3 = START_PX[n5];
                n2 = START_PY[n5];
            } else if (n4 == 2) {
                int n6 = (int)(l2 / 67L % 4L);
                image = EgoIntroIdle.load(dash, n6, "/x1/ego_chase/Dash_", 3);
                n3 = DASH_PX[n6];
                n2 = DASH_PY[n6];
            } else if (n4 == 3) {
                if (!walkTried) {
                    walkTried = true;
                    try {
                        walk = Image.createImage((String)"/x1/ego_chase/MovimentoParaFrente_000.png");
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                image = walk;
                n3 = 16;
                n2 = 42;
            } else {
                int n7 = (int)(System.currentTimeMillis() / 250L % 4L);
                if (n7 < 0) {
                    n7 += 4;
                }
                image = EgoIntroIdle.load(idle, n7, "/x1/ego_intro/idle/Parado_", 2);
                n3 = IDLE_PX[n7];
                n2 = IDLE_PY[n7];
            }
            if (image == null) {
                return;
            }
            int n8 = image.getWidth();
            int n9 = image.getHeight();
            int n10 = bl2 ? EgoFlight.direction() : EgoChaseMotion.direction(c_02);
            int n11 = DH23Access.x(c_02);
            int n12 = DH23Access.ypos(c_02);
            int n13 = n10 < 0 ? n8 - n3 : n3;
            q_02.a(image, 0, 0, n8, n9, n10 < 0 ? 2 : 0, n11 - n13, n12 - n2, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        IDLE_PX = new int[]{13, 13, 14, 13};
        IDLE_PY = new int[]{47, 47, 45, 46};
        START_PX = new int[]{41, 47, 59, 61, 41, 42, 38};
        START_PY = new int[]{59, 69, 85, 81, 59, 57, 58};
        DASH_PX = new int[]{133, 115, 118, 136};
        DASH_PY = new int[]{77, 77, 73, 72};
    }

    public static synchronized void paint(c_0 c_02, q_0 q_02) {
        if (EgoControlPause.render(c_02, q_02)) {
            return;
        }
        EgoIntroIdle.cc$paint(c_02, q_02);
    }
}

