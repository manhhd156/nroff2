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

public final class EgoThirstFrenteLeve {
    public static final int SLOT = 23;
    private static final int PT1_END_MS = 134;
    private static final int FLIGHT_MS = 354;
    private static final int FLIGHT_END_MS = 488;
    private static final int TOTAL_MS = 821;
    private static final int FLIGHT_DISTANCE = 200;
    private static final int PLAYER_AHEAD = 38;
    private static final int HEAD_AHEAD = 26;
    private static final int START_GAP = 39;
    private static final int[] PX = new int[]{22, 64, 96, 97, 96, 96, 97, 96, 78, 81, 19, 11};
    private static final int[] PY = new int[]{55, 51, 52, 51, 51, 52, 51, 51, 50, 49, 28, 49};
    private static final int[] DUR = new int[]{67, 67, 59, 59, 59, 59, 59, 59, 67, 67, 133, 66};
    private static c_0 owner;
    private static c_0 target;
    private static c_0 carried;
    private static int direction;
    private static int initialX;
    private static int initialY;
    private static int approachX;
    private static int flightX;
    private static int lastX;
    private static int carriedY;
    private static boolean active;
    private static boolean damaged;
    private static Field stunField;
    private static long originalStun;
    private static long appliedStun;

    private EgoThirstFrenteLeve() {
    }

    public static String[] expandNames(String[] stringArray) {
        if (stringArray.length >= 24) {
            return stringArray;
        }
        String[] stringArray2 = new String[24];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    public static int[] expandCounts(int[] nArray) {
        if (nArray.length >= 24) {
            return nArray;
        }
        int[] nArray2 = new int[24];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static int[][] expandInts(int[][] nArray) {
        if (nArray.length >= 24) {
            return nArray;
        }
        int[][] nArrayArray = new int[24][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return nArrayArray;
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        if (imageArray.length >= 24) {
            return imageArray;
        }
        Image[][] imageArrayArray = new Image[24][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return imageArrayArray;
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[23] = "ThirstFrente";
        nArray[23] = DUR.length;
        nArray2[23] = PX;
        nArray3[23] = PY;
        nArray4[23] = DUR;
    }

    private static int clampX(int n2) {
        return Math.max(30, Math.min(1890, n2));
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    private static Field stunUntil() throws Exception {
        if (stunField == null) {
            stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
            stunField.setAccessible(true);
        }
        return stunField;
    }

    private static void release() {
        if (carried != null && appliedStun != 0L) {
            try {
                Field field = EgoThirstFrenteLeve.stunUntil();
                if (field.getLong(carried) == appliedStun) {
                    field.setLong(carried, originalStun);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        carried = null;
        appliedStun = 0L;
        originalStun = 0L;
    }

    private static void reset() {
        EgoThirstFrenteLeve.release();
        active = false;
        owner = null;
        target = null;
    }

    public static synchronized void onStarted(c_0 c_02) {
        if (c_02 == null || EgoLightCombat.currentMoveForTest() != 23) {
            if (active) {
                EgoThirstFrenteLeve.reset();
            }
            return;
        }
        EgoThirstFrenteLeve.reset();
        owner = c_02;
        target = DH23Access.player();
        initialX = DH23Access.x(c_02);
        initialY = DH23Access.ypos(c_02);
        direction = target == null || DH23Access.x(target) >= initialX ? 1 : -1;
        int n2 = target == null ? initialX + direction * 75 : DH23Access.x(target);
        flightX = approachX = EgoThirstFrenteLeve.clampX(n2 - direction * 39);
        lastX = initialX;
        active = true;
        damaged = false;
    }

    public static synchronized int faceForMove(int n2, int n3) {
        return active && n3 == 23 ? direction : n2;
    }

    public static int travelledAt(long l2) {
        if (l2 <= 134L) {
            return 0;
        }
        long l3 = Math.min(354L, l2 - 134L);
        return (int)((200L * l3 + 177L) / 354L);
    }

    private static boolean headSweptAcross(int n2, int n3, int n4) {
        int n5 = n2 + direction * 26;
        int n6 = n3 + direction * 26;
        int n7 = Math.min(n5, n6) - 18;
        int n8 = Math.max(n5, n6) + 24;
        return n4 >= n7 && n4 <= n8;
    }

    private static void beginCarry(c_0 c_02, long l2, long l3, int n2) {
        if (damaged || !EgoThirstFrenteLeve.alive(c_02)) {
            return;
        }
        damaged = true;
        try {
            DH23Access.damage(c_02, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!EgoThirstFrenteLeve.alive(c_02)) {
            return;
        }
        carried = c_02;
        carriedY = DH23Access.ypos(c_02);
        try {
            Field field = EgoThirstFrenteLeve.stunUntil();
            originalStun = field.getLong(c_02);
            long l4 = l2 + Math.max(0L, 488L - l3) + 80L;
            appliedStun = Math.max(originalStun, l4);
            if (appliedStun == originalStun) {
                appliedStun = 0L;
            } else {
                field.setLong(c_02, appliedStun);
            }
        }
        catch (Throwable throwable) {
            appliedStun = 0L;
        }
        EgoFlight.put(c_02, EgoThirstFrenteLeve.clampX(n2 + direction * 38), carriedY);
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        if (!active || c_02 != owner || n2 != 23) {
            if (active) {
                EgoThirstFrenteLeve.reset();
            }
            return;
        }
        if (!EgoThirstFrenteLeve.alive(c_02)) {
            EgoThirstFrenteLeve.reset();
            return;
        }
        long l4 = Math.max(0L, l2 - l3);
        if (l4 >= 821L) {
            flightX = EgoThirstFrenteLeve.clampX(approachX + direction * 200);
            EgoFlight.put(c_02, flightX, initialY);
            if (carried != null && EgoThirstFrenteLeve.alive(carried)) {
                EgoFlight.put(carried, EgoThirstFrenteLeve.clampX(flightX + direction * 38), carriedY);
            }
            EgoThirstFrenteLeve.reset();
            return;
        }
        if (l4 < 134L) {
            int n3 = initialX + (int)((long)(approachX - initialX) * l4 / 134L);
            EgoFlight.put(c_02, EgoThirstFrenteLeve.clampX(n3), initialY);
            lastX = EgoThirstFrenteLeve.clampX(n3);
            return;
        }
        if (l4 < 488L) {
            c_0 c_04;
            int n4 = EgoThirstFrenteLeve.clampX(approachX + direction * EgoThirstFrenteLeve.travelledAt(l4));
            EgoFlight.put(c_02, n4, initialY);
            c_0 c_05 = c_04 = c_03 != null ? c_03 : target;
            if (carried == null && !damaged && EgoThirstFrenteLeve.alive(c_04) && Math.abs(DH23Access.ypos(c_04) - initialY) <= 63 && EgoThirstFrenteLeve.headSweptAcross(lastX, n4, DH23Access.x(c_04))) {
                EgoThirstFrenteLeve.beginCarry(c_04, l2, l4, n4);
            } else if (carried != null) {
                if (EgoThirstFrenteLeve.alive(carried)) {
                    EgoFlight.put(carried, EgoThirstFrenteLeve.clampX(n4 + direction * 38), carriedY);
                } else {
                    EgoThirstFrenteLeve.release();
                }
            }
            lastX = n4;
            return;
        }
        flightX = EgoThirstFrenteLeve.clampX(approachX + direction * 200);
        EgoFlight.put(c_02, flightX, initialY);
        if (carried != null) {
            if (EgoThirstFrenteLeve.alive(carried)) {
                EgoFlight.put(carried, EgoThirstFrenteLeve.clampX(flightX + direction * 38), carriedY);
            }
            EgoThirstFrenteLeve.release();
        }
    }

    public static int frameCountForTest() {
        return DUR.length;
    }

    public static int pt1EndForTest() {
        return 134;
    }

    public static int flightEndForTest() {
        return 488;
    }

    public static int totalForTest() {
        return 821;
    }
}

