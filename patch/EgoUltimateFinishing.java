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
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;

public final class EgoUltimateFinishing {
    public static final int SLOT = 30;
    private static final int FRAMES = 26;
    private static final int FRAME_MS = 67;
    private static final int LAUNCH_AT_MS = 1273;
    private static final int SPEED_PX_PER_S = 1400;
    private static final int SHOT_LIFETIME_MS = 1500;
    private static final int FLASH_FRAME_MS = 56;
    private static final int[] PX = new int[]{11, 11, 11, 11, 36, 36, 36, 36, 36, 36, 36, 36, 36, 36, 36, 13, 14, 14, 14, 13, 13, 13, 13, 11, 10, 12};
    private static final int[] PY = new int[]{56, 56, 56, 56, 56, 56, 56, 56, 56, 56, 56, 56, 56, 56, 56, 55, 55, 55, 55, 55, 55, 55, 55, 56, 53, 49};
    private static final int[] DUR = new int[]{67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67};
    private static final Image[] BULLET = new Image[2];
    private static final Image[] FLASH = new Image[5];
    private static c_0 owner;
    private static c_0 target;
    private static boolean casting;
    private static boolean launched;
    private static boolean bulletActive;
    private static boolean hit;
    private static int lightCount;
    private static int face;
    private static int shotX;
    private static int shotY;
    private static int previousX;
    private static int aimY;
    private static long launchedAt;
    private static long lastNow;

    private EgoUltimateFinishing() {
    }

    public static String[] expandNames(String[] stringArray) {
        if (stringArray.length > 30) {
            return stringArray;
        }
        String[] stringArray2 = new String[31];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    public static int[] expandCounts(int[] nArray) {
        if (nArray.length > 30) {
            return nArray;
        }
        int[] nArray2 = new int[31];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static int[][] expandInts(int[][] nArray) {
        if (nArray.length > 30) {
            return nArray;
        }
        int[][] nArrayArray = new int[31][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return nArrayArray;
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        if (imageArray.length > 30) {
            return imageArray;
        }
        Image[][] imageArrayArray = new Image[31][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return imageArrayArray;
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[30] = "UltimateFinishing";
        nArray[30] = 26;
        nArray2[30] = PX;
        nArray3[30] = PY;
        nArray4[30] = DUR;
    }

    private static boolean isLight(int n2) {
        return n2 == 0 || n2 == 1 || n2 == 2 || n2 == 6 || n2 == 7;
    }

    public static synchronized int maybeChoose(int n2) {
        if (lightCount < 13 || owner == null || DH23Access.hp(owner) <= 0L) {
            return n2;
        }
        if (n2 == 19 || n2 == 20 || n2 == 21 || n2 == 29 || n2 == 30) {
            return n2;
        }
        return 30;
    }

    public static synchronized void onStarted(c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return;
        }
        if (owner != c_02) {
            owner = c_02;
            lightCount = 0;
            casting = false;
            bulletActive = false;
        }
        if (EgoUltimateFinishing.isLight(n2 = EgoLightCombat.currentMoveForTest())) {
            ++lightCount;
        } else if (n2 == 30) {
            lightCount = 0;
            casting = true;
            launched = false;
            bulletActive = false;
            hit = false;
            target = DH23Access.player();
            face = target == null || DH23Access.x(target) >= DH23Access.x(c_02) ? 1 : -1;
        } else if (casting) {
            casting = false;
        }
    }

    public static synchronized int faceForMove(int n2, int n3) {
        return n3 == 30 && casting ? face : n2;
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static void fire(c_0 c_02, c_0 c_03, long l2) {
        if (launched || c_02 == null) {
            return;
        }
        launched = true;
        bulletActive = true;
        hit = false;
        target = c_03 != null ? c_03 : target;
        shotX = DH23Access.x(c_02) + face * 15;
        aimY = shotY = DH23Access.ypos(c_02) - 21;
        previousX = shotX;
        launchedAt = l2;
    }

    private static void updateShot(c_0 c_02, long l2) {
        c_0 c_03;
        if (!bulletActive) {
            return;
        }
        long l3 = Math.max(0L, l2 - launchedAt);
        if (l3 >= 1500L) {
            bulletActive = false;
            return;
        }
        int n2 = shotX + (int)((long)(face * 1400) * l3 / 1000L);
        c_0 c_04 = c_03 = c_02 != null ? c_02 : target;
        if (!hit && c_03 != null && DH23Access.hp(c_03) > 0L) {
            int n3 = DH23Access.x(c_03);
            int n4 = DH23Access.ypos(c_03) - 30;
            int n5 = Math.min(previousX, n2) - 16;
            int n6 = Math.max(previousX, n2) + 16;
            if (n3 >= n5 && n3 <= n6 && EgoUltimateFinishing.abs(n4 - aimY) <= 42) {
                hit = true;
                bulletActive = false;
                try {
                    DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        previousX = n2;
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        lastNow = l2;
        if (casting && c_02 == owner && n2 == 30) {
            long l4 = Math.max(0L, l2 - l3);
            if (l4 >= 1273L && !launched) {
                EgoUltimateFinishing.fire(c_02, c_03, l2);
            }
            if (l4 >= 1742L) {
                casting = false;
            }
        }
        EgoUltimateFinishing.updateShot(c_03, l2);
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

    private static Image image(Image[] imageArray, String string, int n2) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            try {
                imageArray[n2] = Image.createImage((String)("/x1/ego_light/" + string + "_" + EgoUltimateFinishing.three(n2) + ".png"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return imageArray[n2];
    }

    private static void paintImage(q_0 q_02, Image image, int n2, int n3, int n4, int n5, boolean bl2) {
        if (image == null || q_02 == null) {
            return;
        }
        try {
            int n6 = image.getWidth();
            int n7 = image.getHeight();
            int n8 = n4 - (bl2 ? n6 - n2 : n2);
            q_02.a(image, 0, 0, n6, n7, bl2 ? 2 : 0, n8, n5 - n3, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void paintBullet(q_0 q_02) {
        boolean bl2;
        if (q_02 == null || !launched || lastNow < launchedAt) {
            return;
        }
        long l2 = Math.max(0L, lastNow - launchedAt);
        boolean bl3 = bl2 = face < 0;
        if (l2 < (long)(56 * FLASH.length)) {
            int n2 = (int)(l2 / 56L);
            Image image = EgoUltimateFinishing.image(FLASH, "UltimateFinishingFlash", n2);
            EgoUltimateFinishing.paintImage(q_02, image, 12, 60, shotX, shotY, bl2);
        }
        if (bulletActive && l2 < 1500L) {
            Image image = EgoUltimateFinishing.image(BULLET, "UltimateFinishingBullet", (int)(l2 / 83L) % BULLET.length);
            int n3 = shotX + (int)((long)(face * 1400) * l2 / 1000L);
            EgoUltimateFinishing.paintImage(q_02, image, 21, 39, n3, shotY, bl2);
        }
    }

    public static int launchAtForTest() {
        return 1273;
    }

    public static int speedForTest() {
        return 1400;
    }

    public static int frameCountForTest() {
        return 26;
    }
}

