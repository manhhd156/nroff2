/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.EgoFlight;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;

public final class EgoThirstBaixoLeve {
    public static final int SLOT = 22;
    private static final int FPS_FRAME_MS = 59;
    private static final int P1_FRAMES = 4;
    private static final int P2_FRAMES = 8;
    private static final int FINAL_FRAMES = 10;
    private static final int FRAME_COUNT = 22;
    private static final int DASH_BEGIN = 177;
    private static final int DASH_COLLISION_BEGIN = 295;
    private static final int FINAL_BEGIN = 708;
    private static final int FINAL_IMPACT = 1003;
    private static final int FINAL_END = 1298;
    private static final int ARC_HEIGHT = 55;
    private static final int APPROACH_LIMIT = 55;
    private static final int DASH_SPEED = 850;
    private static final int COLLISION_FORWARD = 48;
    private static final int COLLISION_VERTICAL = 62;
    private static final int[] PIVOT_X = new int[]{14, 17, 29, 31, 34, 34, 34, 35, 34, 34, 34, 35, 33, 31, 12, 15, 13, 11, 15, 22, 8, 10};
    private static final int[] PIVOT_Y = new int[]{45, 45, 56, 58, 63, 63, 63, 63, 63, 63, 63, 63, 61, 57, 51, 47, 47, 46, 47, 52, 47, 49};
    private static final int[] FRAME_MS = new int[22];
    private static c_0 owner;
    private static c_0 target;
    private static boolean active;
    private static boolean finalStarted;
    private static boolean damageDone;
    private static int face;
    private static int startX;
    private static int startY;
    private static int riseX;
    private static int lastX;
    private static int lastY;
    private static int finalX;
    private static int finalY;
    private static int finalAimX;
    private static int finalAimY;
    private static long lastTick;
    private static Field moveStartField;
    private static Field stunField;
    private static long previousStun;
    private static long ourStun;
    private static c_0 stunnedPlayer;

    private EgoThirstBaixoLeve() {
    }

    public static String[] expandNames(String[] stringArray) {
        if (stringArray.length >= 23) {
            return stringArray;
        }
        String[] stringArray2 = new String[23];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    public static int[] expandCounts(int[] nArray) {
        if (nArray.length >= 23) {
            return nArray;
        }
        int[] nArray2 = new int[23];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static int[][] expandInts(int[][] nArray) {
        if (nArray.length >= 23) {
            return nArray;
        }
        int[][] nArrayArray = new int[23][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return nArrayArray;
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        if (imageArray.length >= 23) {
            return imageArray;
        }
        Image[][] imageArrayArray = new Image[23][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return imageArrayArray;
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[22] = "ThirstBaixo";
        nArray[22] = 22;
        nArray2[22] = PIVOT_X;
        nArray3[22] = PIVOT_Y;
        nArray4[22] = FRAME_MS;
    }

    private static int clampX(int n2) {
        return Math.max(30, Math.min(1890, n2));
    }

    private static int clampStep(int n2, int n3) {
        return Math.max(-n3, Math.min(n3, n2));
    }

    private static void unlockPlayer() {
        if (stunnedPlayer != null && ourStun != 0L) {
            try {
                Field field = EgoThirstBaixoLeve.stunField();
                if (field.getLong(stunnedPlayer) == ourStun) {
                    field.setLong(stunnedPlayer, previousStun);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        ourStun = 0L;
        stunnedPlayer = null;
    }

    private static Field stunField() throws Exception {
        if (stunField == null) {
            stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
            stunField.setAccessible(true);
        }
        return stunField;
    }

    private static void lockPlayer(c_0 c_02, long l2) {
        EgoThirstBaixoLeve.unlockPlayer();
        if (c_02 == null || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        try {
            Field field = EgoThirstBaixoLeve.stunField();
            previousStun = field.getLong(c_02);
            ourStun = Math.max(previousStun, l2 + 620L);
            field.setLong(c_02, ourStun);
            stunnedPlayer = c_02;
        }
        catch (Throwable throwable) {
            ourStun = 0L;
            stunnedPlayer = null;
        }
    }

    private static void clear() {
        EgoThirstBaixoLeve.unlockPlayer();
        active = false;
        finalStarted = false;
        target = null;
    }

    public static synchronized void onStarted(c_0 c_02) {
        if (EgoLightCombat.currentMoveForTest() != 22 || c_02 == null) {
            if (active) {
                EgoThirstBaixoLeve.clear();
            }
            return;
        }
        EgoThirstBaixoLeve.clear();
        owner = c_02;
        target = DH23Access.player();
        active = true;
        damageDone = false;
        startX = lastX = DH23Access.x(c_02);
        startY = lastY = DH23Access.ypos(c_02);
        lastTick = 0L;
        face = target == null || DH23Access.x(target) >= startX ? 1 : -1;
        int n2 = target == null ? startX + face * 60 : DH23Access.x(target);
        int n3 = EgoThirstBaixoLeve.clampStep(n2 - face * 15 - startX, 55);
        riseX = EgoThirstBaixoLeve.clampX(startX + n3);
    }

    public static synchronized int faceForMove(int n2, int n3) {
        return n3 == 22 && active ? face : n2;
    }

    private static void place(c_0 c_02, int n2, int n3) {
        n2 = EgoThirstBaixoLeve.clampX(n2);
        EgoFlight.put(c_02, n2, n3);
        lastX = n2;
        lastY = n3;
    }

    private static int arcY(long l2) {
        long l3 = Math.max(0L, Math.min(708L, l2));
        long l4 = 220L * l3 * (708L - l3) / 501264L;
        return startY - (int)l4;
    }

    private static boolean closeOnSweep(c_0 c_02, int n2, int n3, int n4, int n5) {
        int n6 = DH23Access.x(c_02);
        int n7 = DH23Access.ypos(c_02);
        int n8 = Math.max(Math.abs(n4 - n2), Math.abs(n5 - n3));
        int n9 = Math.max(1, Math.min(40, n8 / 6 + 1));
        for (int i = 0; i <= n9; ++i) {
            int n10 = n2 + (n4 - n2) * i / n9;
            int n11 = n3 + (n5 - n3) * i / n9;
            int n12 = (n6 - n10) * face;
            if (n12 < -8 || n12 > 48 || Math.abs(n7 - n11) > 62) continue;
            return true;
        }
        return false;
    }

    private static Field startField() throws Exception {
        if (moveStartField == null) {
            moveStartField = EgoLightCombat.class.getDeclaredField("moveStart");
            moveStartField.setAccessible(true);
        }
        return moveStartField;
    }

    private static void enterFinal(c_0 c_02, c_0 c_03, long l2) {
        finalStarted = true;
        finalX = DH23Access.x(c_02);
        finalY = DH23Access.ypos(c_02);
        finalAimX = EgoThirstBaixoLeve.clampX(DH23Access.x(c_03) - face * 16);
        finalAimY = DH23Access.ypos(c_03);
        EgoThirstBaixoLeve.lockPlayer(c_03, l2);
        try {
            EgoThirstBaixoLeve.startField().setLong(null, l2 - 708L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void performFinal(c_0 c_02, c_0 c_03, long l2) {
        long l3 = Math.max(0L, l2 - 708L);
        int n2 = 295;
        int n3 = (int)Math.min((long)n2, l3);
        int n4 = finalX + (finalAimX - finalX) * n3 / n2;
        int n5 = finalY + (finalAimY - finalY) * n3 / n2;
        EgoThirstBaixoLeve.place(c_02, n4, n5);
        if (!damageDone && l3 >= (long)n2) {
            damageDone = true;
            if (c_03 != null && DH23Access.alive(c_03) && DH23Access.hp(c_03) > 0L && Math.abs(DH23Access.x(c_03) - n4) <= 62 && Math.abs(DH23Access.ypos(c_03) - n5) <= 66) {
                try {
                    DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            EgoThirstBaixoLeve.unlockPlayer();
        }
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        c_0 c_04;
        if (!active || c_02 != owner || n2 != 22) {
            if (active) {
                EgoThirstBaixoLeve.clear();
            }
            return;
        }
        if (DH23Access.hp(c_02) <= 0L) {
            EgoThirstBaixoLeve.clear();
            return;
        }
        c_0 c_05 = c_04 = c_03 != null ? c_03 : target;
        if (!(c_04 == null || DH23Access.alive(c_04) && DH23Access.hp(c_04) > 0L)) {
            EgoThirstBaixoLeve.unlockPlayer();
        }
        long l4 = Math.max(0L, l2 - l3);
        if (finalStarted) {
            EgoThirstBaixoLeve.performFinal(c_02, c_04, l4);
            if (l4 >= 1298L) {
                EgoThirstBaixoLeve.clear();
            }
            return;
        }
        int n3 = lastX;
        int n4 = lastY;
        int n5 = n3;
        if (l4 < 177L) {
            n5 = startX + (riseX - startX) * (int)l4 / 177;
        } else if (c_04 != null && DH23Access.hp(c_04) > 0L) {
            long l5 = lastTick == 0L ? 59L : Math.max(1L, Math.min(150L, l2 - lastTick));
            int n6 = Math.max(2, (int)(850L * l5 / 1000L));
            int n7 = DH23Access.x(c_04) - face * 16;
            n5 = n3 + EgoThirstBaixoLeve.clampStep(n7 - n3, n6);
        }
        int n8 = EgoThirstBaixoLeve.arcY(l4);
        EgoThirstBaixoLeve.place(c_02, n5, n8);
        lastTick = l2;
        if (c_04 != null && DH23Access.hp(c_04) > 0L && DH23Access.alive(c_04) && l4 >= 295L && l4 < 708L && EgoThirstBaixoLeve.closeOnSweep(c_04, n3, n4, n5, n8)) {
            EgoThirstBaixoLeve.enterFinal(c_02, c_04, l2);
            return;
        }
        if (l4 >= 708L) {
            EgoThirstBaixoLeve.place(c_02, n5, startY);
            EgoThirstBaixoLeve.clear();
            EgoLightCombat.reset();
        }
    }

    public static int frameCountForTest() {
        return 22;
    }

    public static int dashFrameForTest() {
        return 3;
    }

    public static int arcHeightForTest() {
        return 55;
    }

    public static int finalImpactForTest() {
        return 1003;
    }

    static {
        for (int i = 0; i < 22; ++i) {
            EgoThirstBaixoLeve.FRAME_MS[i] = 59;
        }
    }
}

