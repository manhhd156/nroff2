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

public final class EgoThirstMedio {
    public static final int SLOT = 24;
    private static final int PT1_MS = 268;
    private static final int PT2_MS = 472;
    private static final int ARC_END_MS = 740;
    private static final int FINAL_WINDUP_MS = 472;
    private static final int KICK_AT_MS = 1212;
    private static final int KNOCK_MS = 295;
    private static final int TOTAL_MS = 1507;
    private static final int ARC_HEIGHT = 55;
    private static final int FOOT_FORWARD = 32;
    private static final int HIT_RADIUS_X = 42;
    private static final int HIT_RADIUS_Y = 60;
    private static final int KNOCK_DISTANCE = 200;
    private static final int KNOCK_HEIGHT = 30;
    private static final int[] PX = new int[]{14, 17, 29, 31, 34, 34, 34, 35, 34, 34, 34, 35, 39, 35, 18, 15, 19, 25, 24, 24, 24, 14};
    private static final int[] PY = new int[]{45, 45, 56, 58, 63, 63, 63, 63, 63, 63, 63, 63, 61, 57, 41, 46, 41, 44, 48, 48, 43, 50};
    private static final int[] DUR = new int[]{67, 67, 67, 67, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 236, 59, 59, 59, 59, 59};
    private static c_0 owner;
    private static c_0 target;
    private static c_0 thrown;
    private static int direction;
    private static int startX;
    private static int startY;
    private static int aimX;
    private static int landingX;
    private static int throwFromX;
    private static int throwToX;
    private static int throwY;
    private static long lastTick;
    private static boolean active;
    private static boolean arcFinished;
    private static boolean hitChecked;
    private static Field stunUntilField;
    private static long oldStun;
    private static long ownStun;

    private EgoThirstMedio() {
    }

    public static String[] expandNames(String[] stringArray) {
        if (stringArray.length > 24) {
            return stringArray;
        }
        String[] stringArray2 = new String[25];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    public static int[] expandCounts(int[] nArray) {
        if (nArray.length > 24) {
            return nArray;
        }
        int[] nArray2 = new int[25];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static int[][] expandInts(int[][] nArray) {
        if (nArray.length > 24) {
            return nArray;
        }
        int[][] nArrayArray = new int[25][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return nArrayArray;
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        if (imageArray.length > 24) {
            return imageArray;
        }
        Image[][] imageArrayArray = new Image[25][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return imageArrayArray;
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[24] = "ThirstMedio";
        nArray[24] = DUR.length;
        nArray2[24] = PX;
        nArray3[24] = PY;
        nArray4[24] = DUR;
    }

    private static int clampX(int n2) {
        return Math.max(30, Math.min(1890, n2));
    }

    private static int within(int n2, int n3) {
        return Math.max(-n3, Math.min(n3, n2));
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    private static Field stunField() throws Exception {
        if (stunUntilField == null) {
            stunUntilField = c_0.class.getDeclaredField("blackRoseStunUntil");
            stunUntilField.setAccessible(true);
        }
        return stunUntilField;
    }

    private static void release() {
        if (thrown != null && ownStun != 0L) {
            try {
                Field field = EgoThirstMedio.stunField();
                if (field.getLong(thrown) == ownStun) {
                    field.setLong(thrown, oldStun);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        thrown = null;
        oldStun = 0L;
        ownStun = 0L;
    }

    private static void clear() {
        EgoThirstMedio.release();
        owner = null;
        target = null;
        active = false;
    }

    public static synchronized void onStarted(c_0 c_02) {
        if (c_02 == null || EgoLightCombat.currentMoveForTest() != 24) {
            if (active) {
                EgoThirstMedio.clear();
            }
            return;
        }
        EgoThirstMedio.clear();
        owner = c_02;
        target = DH23Access.player();
        startX = DH23Access.x(c_02);
        startY = DH23Access.ypos(c_02);
        direction = target == null || DH23Access.x(target) >= startX ? 1 : -1;
        int n2 = target == null ? startX + direction * 130 : DH23Access.x(target);
        aimX = EgoThirstMedio.clampX(n2 - direction * 32);
        landingX = startX;
        lastTick = 0L;
        hitChecked = false;
        arcFinished = false;
        active = true;
    }

    public static synchronized int faceForMove(int n2, int n3) {
        return active && n3 == 24 ? direction : n2;
    }

    public static int arcHeightAt(long l2) {
        if (l2 <= 0L || l2 >= 740L) {
            return 0;
        }
        long l3 = l2;
        return (int)(220L * l3 * (740L - l3) / 547600L);
    }

    public static int knockTravelAt(long l2) {
        long l3 = Math.max(0L, Math.min(295L, l2));
        return (int)((200L * l3 + 147L) / 295L);
    }

    private static void followAim(c_0 c_02, long l2) {
        if (!EgoThirstMedio.alive(c_02)) {
            return;
        }
        int n2 = EgoThirstMedio.clampX(DH23Access.x(c_02) - direction * 32);
        if (lastTick == 0L) {
            lastTick = l2;
            return;
        }
        long l3 = Math.max(0L, Math.min(100L, l2 - lastTick));
        int n3 = Math.max(1, (int)(780L * l3 / 1000L));
        aimX = EgoThirstMedio.clampX(aimX + EgoThirstMedio.within(n2 - aimX, n3));
        lastTick = l2;
    }

    private static void checkKick(c_0 c_02, long l2) {
        if (hitChecked) {
            return;
        }
        hitChecked = true;
        if (!EgoThirstMedio.alive(c_02)) {
            return;
        }
        int n2 = landingX + direction * 32;
        if (Math.abs(DH23Access.x(c_02) - n2) > 42 || Math.abs(DH23Access.ypos(c_02) - startY) > 60) {
            return;
        }
        try {
            DH23Access.damage(c_02, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!EgoThirstMedio.alive(c_02)) {
            return;
        }
        thrown = c_02;
        throwFromX = DH23Access.x(c_02);
        throwToX = EgoThirstMedio.clampX(throwFromX + direction * 200);
        throwY = DH23Access.ypos(c_02);
        try {
            Field field = EgoThirstMedio.stunField();
            oldStun = field.getLong(c_02);
            long l3 = Math.max(oldStun, l2 + 295L + 80L);
            long l4 = ownStun = l3 > oldStun ? l3 : 0L;
            if (ownStun != 0L) {
                field.setLong(c_02, ownStun);
            }
        }
        catch (Throwable throwable) {
            ownStun = 0L;
        }
    }

    private static void moveThrown(long l2) {
        if (thrown == null) {
            return;
        }
        if (!EgoThirstMedio.alive(thrown)) {
            EgoThirstMedio.release();
            return;
        }
        long l3 = Math.min(295L, Math.max(0L, l2 - 1212L));
        int n2 = throwFromX + (int)((long)(throwToX - throwFromX) * l3 / 295L);
        long l4 = 120L * l3 * (295L - l3) / 87025L;
        EgoFlight.put(thrown, EgoThirstMedio.clampX(n2), throwY - (int)l4);
        if (l3 >= 295L) {
            EgoThirstMedio.release();
        }
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        c_0 c_04;
        if (!active || c_02 != owner || n2 != 24) {
            if (active) {
                EgoThirstMedio.clear();
            }
            return;
        }
        if (!EgoThirstMedio.alive(c_02)) {
            EgoThirstMedio.clear();
            return;
        }
        long l4 = Math.max(0L, l2 - l3);
        c_0 c_05 = c_04 = c_03 != null ? c_03 : target;
        if (l4 < 740L) {
            EgoThirstMedio.followAim(c_04, l2);
            long l5 = l4;
            long l6 = l5 * l5 * (2220L - 2L * l5);
            long l7 = 405224000L;
            int n3 = startX + (int)((long)(aimX - startX) * l6 / l7);
            landingX = EgoThirstMedio.clampX(n3);
            EgoFlight.put(c_02, landingX, startY - EgoThirstMedio.arcHeightAt(l4));
            return;
        }
        if (!arcFinished) {
            landingX = aimX;
            arcFinished = true;
        }
        EgoFlight.put(c_02, landingX, startY);
        if (l4 >= 1212L) {
            EgoThirstMedio.checkKick(c_04, l2);
            EgoThirstMedio.moveThrown(l4);
        }
        if (l4 >= 1507L) {
            EgoThirstMedio.clear();
        }
    }

    public static int frameCountForTest() {
        return DUR.length;
    }

    public static int kickAtForTest() {
        return 1212;
    }

    public static int totalForTest() {
        return 1507;
    }
}

