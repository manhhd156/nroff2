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
import patch.EgoFlight;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;

public final class EgoAirMedium {
    private static final int FRAMES = 13;
    private static final int[] PX = new int[]{13, 12, 9, 9, 9, 9, 9, 9, 9, 9, 14, 13, 11};
    private static final int[] PY = new int[]{51, 52, 46, 46, 46, 46, 46, 46, 46, 46, 50, 51, 47};
    private static final int[] MS = new int[]{59, 59, 59, 35, 35, 35, 35, 59, 59, 59, 59, 59, 59};
    private static final Image[] IMAGES = new Image[13];
    private static c_0 owner;
    private static int facing;
    private static int currentFrame;
    private static int lastCompleted;
    private static long started;

    private EgoAirMedium() {
    }

    public static synchronized void reset() {
        owner = null;
        currentFrame = 0;
        lastCompleted = -1;
        started = 0L;
    }

    public static synchronized boolean active(c_0 c_02) {
        return c_02 != null && owner == c_02;
    }

    public static synchronized int frameForTest() {
        return currentFrame;
    }

    public static synchronized void onLightFinish(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || owner != null) {
            return;
        }
        if (EgoLightCombat.currentMoveForTest() != 5 || EgoFlight.modeForTest() == 0) {
            return;
        }
        if (DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        owner = c_02;
        int n2 = DH23Access.x(c_03) - DH23Access.x(c_02);
        facing = n2 == 0 ? (EgoFlight.direction() < 0 ? -1 : 1) : (n2 < 0 ? -1 : 1);
        started = l2;
        currentFrame = 0;
        lastCompleted = -1;
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (owner == null) {
            return false;
        }
        if (owner != c_02 || c_02 == null || DH23Access.hp(c_02) <= 0L) {
            EgoAirMedium.reset();
            return false;
        }
        if (c_03 == null || DH23Access.hp(c_03) <= 0L) {
            EgoAirMedium.reset();
            return false;
        }
        long l3 = l2 - started;
        if (l3 < 0L) {
            l3 = 0L;
        }
        int n2 = 0;
        int n3 = 12;
        for (int i = 0; i < 13; ++i) {
            if (l3 >= (long)(n2 += MS[i]) && i > lastCompleted) {
                if (i >= 4 && i <= 6) {
                    int n4 = DH23Access.x(c_03) - DH23Access.x(c_02);
                    int n5 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
                    if (EgoAirMedium.abs(n4) <= 60 && EgoAirMedium.abs(n5) <= 58 && n4 * facing >= -8) {
                        DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
                    }
                }
                lastCompleted = i;
            }
            if (l3 >= (long)n2) continue;
            n3 = i;
            break;
        }
        currentFrame = n3;
        if (l3 >= (long)n2 && n3 == 12) {
            EgoAirMedium.reset();
            return false;
        }
        return true;
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static Image image(int n2) {
        if (IMAGES[n2] == null) {
            try {
                String string = n2 < 10 ? "00" + n2 : "0" + n2;
                EgoAirMedium.IMAGES[n2] = Image.createImage((String)("/x1/ego_medium_air/Attack_Medium_Aereo_" + string + ".png"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return IMAGES[n2];
    }

    public static synchronized boolean render(c_0 c_02, q_0 q_02) {
        if (!EgoAirMedium.active(c_02) || q_02 == null) {
            return false;
        }
        Image image = EgoAirMedium.image(currentFrame);
        if (image != null) {
            try {
                int n2 = image.getWidth();
                int n3 = image.getHeight();
                int n4 = facing < 0 ? n2 - PX[currentFrame] : PX[currentFrame];
                q_02.a(image, 0, 0, n2, n3, facing < 0 ? 2 : 0, DH23Access.x(c_02) - n4, DH23Access.ypos(c_02) - PY[currentFrame], 20);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return true;
    }

    static {
        facing = 1;
        lastCompleted = -1;
    }
}

