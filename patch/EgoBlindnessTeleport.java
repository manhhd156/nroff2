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
import patch.EgoLightCombat;

public final class EgoBlindnessTeleport {
    private static final int FRAME_MS = 56;
    private static final int TELE_FRAMES = 4;
    private static final int SWITCH_MS = 112;
    private static final int TOTAL_MS = 224;
    private static final int DISTANCE = 100;
    private static final int LEFT = 16;
    private static final int RIGHT = 1904;
    private static final int[] PX = new int[]{13, 14, 16, 11};
    private static final int[] PY = new int[]{47, 51, 54, 62};
    private static final Image[] TELE_IMAGES = new Image[4];
    private static c_0 owner;
    private static c_0 target;
    private static long start;
    private static int oldX;
    private static int oldY;
    private static int newX;
    private static int face;
    private static boolean active;
    private static boolean arrived;
    private static boolean keepFace;

    private EgoBlindnessTeleport() {
    }

    public static synchronized void reset() {
        owner = null;
        target = null;
        start = 0L;
        active = false;
        arrived = false;
        keepFace = false;
    }

    public static synchronized void beginIfSelected(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || EgoLightCombat.currentMoveForTest() != 13) {
            return;
        }
        owner = c_02;
        target = c_03;
        start = l2;
        oldX = DH23Access.x(c_02);
        oldY = DH23Access.ypos(c_02);
        active = true;
        arrived = false;
        keepFace = true;
        EgoBlindnessTeleport.chooseDestination(c_03);
    }

    private static int clamp(int n2) {
        if (n2 < 16) {
            return 16;
        }
        return n2 > 1904 ? 1904 : n2;
    }

    private static void chooseDestination(c_0 c_02) {
        int n2;
        int n3 = DH23Access.x(c_02);
        int n4 = n2 = oldX <= n3 ? -1 : 1;
        if (n3 + n2 * 100 < 16 || n3 + n2 * 100 > 1904) {
            n2 = -n2;
        }
        face = (newX = EgoBlindnessTeleport.clamp(n3 + n2 * 100)) <= n3 ? 1 : -1;
    }

    public static synchronized long beforeTick(c_0 c_02, c_0 c_03, long l2, long l3) {
        if (!active || owner != c_02 || EgoLightCombat.currentMoveForTest() != 13) {
            return l3;
        }
        if (c_03 == null || c_03 != target || DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L) {
            EgoBlindnessTeleport.reset();
            return l3;
        }
        long l4 = l2 - start;
        if (l4 < 0L) {
            l4 = 0L;
        }
        if (l4 < 112L) {
            DH23Access.setX(c_02, oldX);
            DH23Access.setY(c_02, oldY);
        } else if (!arrived) {
            EgoBlindnessTeleport.chooseDestination(c_03);
            DH23Access.setX(c_02, newX);
            DH23Access.setY(c_02, oldY);
            arrived = true;
        }
        if (l4 >= 224L) {
            active = false;
        }
        return l2;
    }

    public static synchronized int faceForMove(int n2) {
        if (keepFace && EgoLightCombat.currentMoveForTest() == 13) {
            return face;
        }
        return n2;
    }

    public static synchronized boolean isActiveForTest() {
        return active;
    }

    public static synchronized int destinationForTest() {
        return newX;
    }

    public static synchronized int faceForTest() {
        return face;
    }

    private static Image getImage(int n2) {
        if (TELE_IMAGES[n2] == null) {
            try {
                String string = n2 < 10 ? "00" + n2 : "0" + n2;
                EgoBlindnessTeleport.TELE_IMAGES[n2] = Image.createImage((String)("/x1/ego_heavy/Teletransporte_Chao_" + string + ".png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return TELE_IMAGES[n2];
    }

    public static synchronized boolean render(c_0 c_02, q_0 q_02) {
        if (!active || owner != c_02 || q_02 == null) {
            return false;
        }
        try {
            long l2 = System.currentTimeMillis() - start;
            int n2 = (int)Math.max(0L, Math.min(3L, l2 / 56L));
            Image image = EgoBlindnessTeleport.getImage(n2);
            if (image != null) {
                int n3 = face >= 0 ? PX[n2] : image.getWidth() - PX[n2];
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), face >= 0 ? 0 : 2, DH23Access.x(c_02) - n3, DH23Access.ypos(c_02) - PY[n2], 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    static {
        face = 1;
    }
}

