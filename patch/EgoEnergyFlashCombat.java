/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;

public final class EgoEnergyFlashCombat {
    public static final int SLOT = 14;
    private static final int TELE_FRAME_MS = 56;
    private static final int TELE_FRAMES = 4;
    private static final int TELE_MS = 224;
    private static final int TELE_SWITCH_MS = 112;
    private static final int TICK_MS = 200;
    private static final int PT1_FRAMES = 24;
    private static final int PT1_MS = 1416;
    private static final int PT2_FRAMES = 3;
    private static final int PT3_FRAMES = 3;
    private static final int FINAL_FRAMES = 5;
    private static final int BEAM_FIRST = 24;
    private static final int BEAM_END = 30;
    private static final int CAST_MS = 2089;
    private static final int[] ENERGY_MS = new int[]{59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 67, 67, 67, 59, 59, 59, 59, 59, 56, 56, 56, 56};
    private static final int[] ENERGY_PX = new int[]{11, 10, 10, 13, 17, 20, 17, 20, 20, 25, 17, 16, 28, 23, 35, 36, 27, 42, 31, 20, 20, 23, 20, 20, 8, 8, 8, 8, 8, 8, 8, 8, 8, 7, 11, 13, 14, 16, 11};
    private static final int[] ENERGY_PY = new int[]{49, 50, 50, 50, 48, 51, 48, 51, 50, 50, 52, 52, 55, 55, 55, 66, 55, 77, 64, 59, 59, 58, 59, 59, 47, 45, 46, 47, 45, 46, 49, 58, 60, 47, 49, 47, 51, 54, 62};
    private static final int[] TELE_PX = new int[]{13, 14, 16, 11};
    private static final int[] TELE_PY = new int[]{47, 51, 54, 62};
    private static final Image[] ENERGY = new Image[ENERGY_MS.length];
    private static final Image[] TELE = new Image[4];
    private static final int[][] HIT_PIXELS = new int[ENERGY_MS.length][];
    private static c_0 owner;
    private static c_0 target;
    private static long started;
    private static long lastDamageAt;
    private static int oldX;
    private static int oldY;
    private static int newX;
    private static int newY;
    private static int returnX;
    private static int returnY;
    private static int returnFace;
    private static boolean returnPrepared;
    private static int face;
    private static int[] darkStrip;
    private static int darkWidth;

    private EgoEnergyFlashCombat() {
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[14] = "Special_EnergyFlash_Pt1";
        nArray[14] = ENERGY_MS.length;
        nArray2[14] = ENERGY_PX;
        nArray3[14] = ENERGY_PY;
        nArray4[14] = ENERGY_MS;
    }

    public static synchronized void reset() {
        owner = null;
        target = null;
        started = 0L;
        lastDamageAt = -1L;
        returnPrepared = false;
    }

    public static synchronized void beginIfSelected(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        if (c_02 == null || c_03 == null || EgoLightCombat.currentMoveForTest() != 14) {
            return;
        }
        owner = c_02;
        target = c_03;
        started = l2;
        lastDamageAt = -1L;
        returnPrepared = false;
        oldX = DH23Access.x(c_02);
        oldY = DH23Access.ypos(c_02);
        int n3 = oldX <= (n2 = DH23Access.x(c_03)) ? -1 : 1;
        int n4 = n2 + n3 * 100;
        if (n4 < 16 || n4 > 1904) {
            n3 = -n3;
            n4 = n2 + n3 * 100;
        }
        newX = Math.max(16, Math.min(1904, n4));
        newY = Math.max(20, DH23Access.ypos(c_03) - 50);
        returnFace = face = newX < n2 ? 1 : -1;
    }

    public static synchronized long beforeTick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        int n3;
        if (n2 != 14 || owner != c_02 || target != c_03 || c_02 == null || c_03 == null) {
            return l3;
        }
        if (DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L) {
            EgoEnergyFlashCombat.reset();
            return l3;
        }
        long l4 = Math.max(0L, l2 - started);
        if (l4 < 112L) {
            DH23Access.setX(c_02, oldX);
            DH23Access.setY(c_02, oldY);
        } else if (l4 >= 2313L) {
            if (!returnPrepared) {
                int n4 = newX <= (n3 = DH23Access.x(c_03)) ? -1 : 1;
                int n5 = n3 + n4 * 18;
                if (n5 < 16 || n5 > 1904) {
                    n5 = n3 - n4 * 18;
                }
                returnX = Math.max(16, Math.min(1904, n5));
                returnY = DH23Access.ypos(c_03);
                returnFace = returnX < n3 ? 1 : -1;
                returnPrepared = true;
            }
            if (l4 < 2425L) {
                DH23Access.setX(c_02, newX);
                DH23Access.setY(c_02, newY);
            } else {
                DH23Access.setX(c_02, returnX);
                DH23Access.setY(c_02, returnY);
            }
        } else {
            DH23Access.setX(c_02, newX);
            DH23Access.setY(c_02, newY);
        }
        if (l4 >= 224L && l4 < 2313L) {
            n3 = EgoEnergyFlashCombat.energyFrame(l4 - 224L);
            if (n3 >= 24 && n3 < 30 && EgoEnergyFlashCombat.hitByBeam(c_03, n3)) {
                if (lastDamageAt < 0L || l2 - lastDamageAt >= 200L) {
                    DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
                    lastDamageAt = l2;
                }
            } else {
                lastDamageAt = -1L;
            }
        } else {
            lastDamageAt = -1L;
        }
        return started + 224L;
    }

    private static int energyLength() {
        int n2 = 0;
        for (int n3 : ENERGY_MS) {
            n2 += n3;
        }
        return n2;
    }

    private static int energyFrame(long l2) {
        int n2 = 0;
        for (int i = 0; i < ENERGY_MS.length; ++i) {
            if (l2 >= (long)(n2 += ENERGY_MS[i])) continue;
            return i;
        }
        return ENERGY_MS.length - 1;
    }

    private static Image image(int n2, boolean bl2) {
        int n3;
        String string;
        Image[] imageArray;
        Image[] imageArray2 = imageArray = bl2 ? TELE : ENERGY;
        if (imageArray[n2] != null) {
            return imageArray[n2];
        }
        if (bl2) {
            string = "AgachadoCombo";
            n3 = n2;
        } else if (n2 < 24) {
            string = "Special_EnergyFlash_Pt1";
            n3 = n2;
        } else if (n2 < 27) {
            string = "Special_EnergyFlash_Pt2";
            n3 = n2 - 24;
        } else if (n2 < 30) {
            string = "Special_EnergyFlash_Pt3";
            n3 = n2 - 24 - 3;
        } else if (n2 < 35) {
            string = "Special_EnergyFlash_Final";
            n3 = n2 - 30;
        } else {
            string = "AgachadoCombo";
            n3 = n2 - 30 - 5;
        }
        String string2 = n3 < 10 ? "00" + n3 : (n3 < 100 ? "0" + n3 : "" + n3);
        try {
            String string3 = bl2 || n2 >= 35 ? "/x1/ego_light/" : "/x1/ego_energy/";
            imageArray[n2] = Image.createImage((String)(string3 + string + "_" + string2 + ".png"));
        }
        catch (Throwable throwable) {
            return null;
        }
        return imageArray[n2];
    }

    private static int[] pixels(int n2, Image image) {
        if (image == null) {
            return null;
        }
        if (HIT_PIXELS[n2] != null) {
            return HIT_PIXELS[n2];
        }
        int n3 = image.getWidth();
        int n4 = image.getHeight();
        if (n3 <= 0 || n4 <= 0) {
            return null;
        }
        try {
            int[] nArray = new int[n3 * n4];
            image.getRGB(nArray, 0, n3, 0, 0, n3, n4);
            EgoEnergyFlashCombat.HIT_PIXELS[n2] = nArray;
            return nArray;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean hitByBeam(c_0 c_02, int n2) {
        Image image = EgoEnergyFlashCombat.image(n2, false);
        int[] nArray = EgoEnergyFlashCombat.pixels(n2, image);
        if (image == null || nArray == null) {
            return false;
        }
        int n3 = image.getWidth();
        int n4 = image.getHeight();
        int n5 = face > 0 ? newX - ENERGY_PX[n2] : newX - (n3 - ENERGY_PX[n2]);
        int n6 = newY - ENERGY_PY[n2];
        int n7 = DH23Access.x(c_02);
        int n8 = DH23Access.ypos(c_02);
        for (int i = n7 - 11; i <= n7 + 11; i += 4) {
            int n9 = i - n5;
            if (face < 0) {
                n9 = n3 - 1 - n9;
            }
            if (n9 < 42 || n9 >= n3) continue;
            for (int j = n8 - 46; j <= n8 - 5; j += 4) {
                int n10;
                int n11 = j - n6;
                if (n11 < 0 || n11 >= n4 || ((n10 = nArray[n11 * n3 + n9]) >>> 24 & 0xFF) < 100) continue;
                int n12 = n10 >>> 16 & 0xFF;
                int n13 = n10 >>> 8 & 0xFF;
                if (n12 < 170 || n13 < 130) continue;
                return true;
            }
        }
        return false;
    }

    public static synchronized boolean render(c_0 c_02, q_0 q_02) {
        int n2;
        int n3;
        boolean bl2;
        if (owner != c_02 || owner == null || q_02 == null || EgoLightCombat.currentMoveForTest() != 14) {
            return false;
        }
        long l2 = Math.max(0L, System.currentTimeMillis() - started);
        boolean bl3 = l2 < 224L;
        boolean bl4 = l2 >= 2313L;
        boolean bl5 = bl2 = bl3 || bl4;
        int n4 = bl3 ? (int)Math.min(3L, l2 / 56L) : (bl4 ? (int)Math.min(3L, (l2 - 224L - 2089L) / 56L) : EgoEnergyFlashCombat.energyFrame(l2 - 224L));
        Image image = EgoEnergyFlashCombat.image(n4, bl2);
        if (image == null) {
            return true;
        }
        int n5 = bl2 ? TELE_PX[n4] : ENERGY_PX[n4];
        int n6 = n3 = bl2 ? TELE_PY[n4] : ENERGY_PY[n4];
        int n7 = bl3 && l2 < 112L ? oldX : (n2 = bl4 && l2 >= 2425L ? returnX : newX);
        int n8 = bl3 && l2 < 112L ? oldY : (bl4 && l2 >= 2425L ? returnY : newY);
        int n9 = image.getWidth();
        int n10 = image.getHeight();
        int n11 = bl4 ? returnFace : face;
        int n12 = n11 < 0 ? n9 - n5 : n5;
        try {
            if (!bl2 && l2 < 1640L) {
                EgoEnergyFlashCombat.paintBlackBehindBoss(q_02);
            }
            q_02.a(image, 0, 0, n9, n10, n11 < 0 ? 2 : 0, n2 - n12, n8 - n3, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    private static void paintBlackBehindBoss(q_0 q_02) {
        Graphics graphics = q_02.a;
        if (graphics == null) {
            return;
        }
        int n2 = Math.max(1, q_0.fT);
        int n3 = ai_0.jZ * n2;
        int n4 = ai_0.ka * n2;
        if (n3 <= 0 || n4 <= 0 || n3 > 4096 || n4 > 4096) {
            return;
        }
        int n5 = graphics.getTranslateX();
        int n6 = graphics.getTranslateY();
        int n7 = graphics.getClipX();
        int n8 = graphics.getClipY();
        int n9 = graphics.getClipWidth();
        int n10 = graphics.getClipHeight();
        try {
            int n11;
            if (darkWidth != n3 || darkStrip == null) {
                darkWidth = n3;
                darkStrip = new int[n3 * 24];
                for (n11 = 0; n11 < darkStrip.length; ++n11) {
                    EgoEnergyFlashCombat.darkStrip[n11] = -16777216;
                }
            }
            graphics.translate(-n5, -n6);
            graphics.setClip(0, 0, n3, n4);
            for (n11 = 0; n11 < n4; n11 += 24) {
                graphics.drawRGB(darkStrip, 0, n3, 0, n11, n3, Math.min(24, n4 - n11), true);
            }
            graphics.translate(n5, n6);
            graphics.setClip(n7, n8, n9, n10);
        }
        catch (Throwable throwable) {
            try {
                int n12 = graphics.getTranslateX();
                int n13 = graphics.getTranslateY();
                graphics.translate(n5 - n12, n6 - n13);
                graphics.setClip(n7, n8, n9, n10);
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    public static void paintTop(q_0 q_02) {
    }

    public static synchronized int faceForTest() {
        return face;
    }

    public static synchronized int destinationXForTest() {
        return newX;
    }

    public static synchronized int destinationYForTest() {
        return newY;
    }

    public static synchronized long lastDamageAtForTest() {
        return lastDamageAt;
    }

    public static int teleportDurationForTest() {
        return 224;
    }

    public static int energyDurationForTest() {
        return EgoEnergyFlashCombat.energyLength();
    }

    public static int blackDurationForTest() {
        return 1416;
    }

    public static int returnStartForTest() {
        return 2313;
    }

    static {
        face = 1;
    }
}

