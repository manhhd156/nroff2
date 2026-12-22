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

public final class EgoThirstBaixoMedio {
    public static final int SLOT = 25;
    private static final int FRAME_MS = 67;
    private static final int HIT_AT_MS = 201;
    private static final int HEAD_CONTACT_MS = 134;
    private static final int PASS_END_MS = 469;
    private static final int TOTAL_MS = 670;
    private static final int LAUNCH_MS = 300;
    private static final int LAUNCH_DISTANCE = 100;
    private static final int HEAD_PUSH_DISTANCE = 50;
    private static final int HEAD_AHEAD = 38;
    private static final int LAUNCH_HEIGHT = 22;
    private static final int DASH_START_MS = 67;
    private static final int MAX_APPROACH = 190;
    private static final int PASS_DISTANCE = 105;
    private static final int FIST_FORWARD = 28;
    private static final int HIT_RADIUS_X = 44;
    private static final int HIT_RADIUS_Y = 55;
    private static final int[] PX = new int[]{12, 64, 86, 123, 127, 108, 113, 12, 13};
    private static final int[] PY = new int[]{43, 42, 43, 44, 47, 55, 43, 39, 42};
    private static final int[] DUR = new int[]{67, 67, 67, 67, 67, 67, 67, 67, 134};
    private static c_0 owner;
    private static c_0 target;
    private static c_0 carried;
    private static c_0 launched;
    private static c_0 heldTarget;
    private static int facing;
    private static int startX;
    private static int startY;
    private static int contactX;
    private static int impactX;
    private static int endX;
    private static int carriedFromX;
    private static int carriedY;
    private static long carrySinceMs;
    private static int lastEgoX;
    private static int knockFromX;
    private static int knockToX;
    private static int knockY;
    private static long originalStun;
    private static long appliedStun;
    private static Field stunUntilField;
    private static boolean active;
    private static boolean hitChecked;

    private EgoThirstBaixoMedio() {
    }

    public static String[] expandNames(String[] stringArray) {
        if (stringArray.length > 25) {
            return stringArray;
        }
        String[] stringArray2 = new String[26];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    public static int[] expandCounts(int[] nArray) {
        if (nArray.length > 25) {
            return nArray;
        }
        int[] nArray2 = new int[26];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static int[][] expandInts(int[][] nArray) {
        if (nArray.length > 25) {
            return nArray;
        }
        int[][] nArrayArray = new int[26][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return nArrayArray;
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        if (imageArray.length > 25) {
            return imageArray;
        }
        Image[][] imageArrayArray = new Image[26][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return imageArrayArray;
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[25] = "ThirstBaixoMedio";
        nArray[25] = DUR.length;
        nArray2[25] = PX;
        nArray3[25] = PY;
        nArray4[25] = DUR;
    }

    private static int clampX(int n2) {
        return Math.max(30, Math.min(1890, n2));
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
        if (heldTarget != null && appliedStun != 0L) {
            try {
                Field field = EgoThirstBaixoMedio.stunField();
                if (field.getLong(heldTarget) == appliedStun) {
                    field.setLong(heldTarget, originalStun);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        carried = null;
        launched = null;
        heldTarget = null;
        originalStun = 0L;
        appliedStun = 0L;
    }

    private static void hold(c_0 c_02, long l2) {
        if (!EgoThirstBaixoMedio.alive(c_02)) {
            return;
        }
        try {
            long l3;
            Field field = EgoThirstBaixoMedio.stunField();
            if (heldTarget != c_02) {
                EgoThirstBaixoMedio.release();
                heldTarget = c_02;
                originalStun = field.getLong(c_02);
            }
            if ((l3 = Math.max(originalStun, l2)) > originalStun) {
                appliedStun = l3;
                field.setLong(c_02, appliedStun);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void clear() {
        EgoThirstBaixoMedio.release();
        owner = null;
        target = null;
        active = false;
    }

    public static synchronized void onStarted(c_0 c_02) {
        if (c_02 == null || EgoLightCombat.currentMoveForTest() != 25) {
            if (active) {
                EgoThirstBaixoMedio.clear();
            }
            return;
        }
        EgoThirstBaixoMedio.clear();
        owner = c_02;
        target = DH23Access.player();
        startX = DH23Access.x(c_02);
        startY = DH23Access.ypos(c_02);
        facing = target == null || DH23Access.x(target) >= startX ? 1 : -1;
        int n2 = target == null ? startX + facing * 160 : DH23Access.x(target) - facing * 38;
        int n3 = Math.max(0, Math.min(190, (n2 - startX) * facing));
        contactX = EgoThirstBaixoMedio.clampX(startX + facing * n3);
        impactX = EgoThirstBaixoMedio.clampX(contactX + facing * 50);
        endX = EgoThirstBaixoMedio.clampX(impactX + facing * 105);
        lastEgoX = startX;
        hitChecked = false;
        active = true;
    }

    public static synchronized int faceForMove(int n2, int n3) {
        return active && n3 == 25 ? facing : n2;
    }

    public static int headPushAt(long l2) {
        long l3 = Math.max(0L, Math.min(67L, l2 - 134L));
        return (int)((50L * l3 + 33L) / 67L);
    }

    private static int activeHeadPushAt(long l2) {
        long l3 = Math.max(1L, 201L - carrySinceMs);
        long l4 = Math.max(0L, Math.min(l3, l2 - carrySinceMs));
        return (int)((50L * l4 + l3 / 2L) / l3);
    }

    public static int launchTravelAt(long l2) {
        long l3 = Math.max(0L, Math.min(300L, l2));
        return (int)((100L * l3 + 150L) / 300L);
    }

    private static boolean sweptHeadContact(c_0 c_02, int n2) {
        if (!EgoThirstBaixoMedio.alive(c_02) || Math.abs(DH23Access.ypos(c_02) - startY) > 55) {
            return false;
        }
        int n3 = lastEgoX + facing * 38;
        int n4 = n2 + facing * 38;
        int n5 = DH23Access.x(c_02);
        return n5 >= Math.min(n3, n4) - 12 && n5 <= Math.max(n3, n4) + 12;
    }

    private static void pushWithHead(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        if (carried == null && EgoThirstBaixoMedio.sweptHeadContact(c_03, n2)) {
            EgoThirstBaixoMedio.hold(c_03, l2 + (201L - l3) + 300L + 90L);
            carried = c_03;
            carriedFromX = DH23Access.x(c_03);
            carriedY = DH23Access.ypos(c_03);
            carrySinceMs = l3;
        }
        if (carried != null) {
            if (!EgoThirstBaixoMedio.alive(carried)) {
                EgoThirstBaixoMedio.release();
                return;
            }
            int n3 = EgoThirstBaixoMedio.clampX(carriedFromX + facing * EgoThirstBaixoMedio.activeHeadPushAt(l3));
            EgoFlight.put(c_02, EgoThirstBaixoMedio.clampX(n3 - facing * 38), startY);
            EgoFlight.put(carried, n3, carriedY);
        }
    }

    private static void finishHeadPush(c_0 c_02) {
        if (carried == null) {
            return;
        }
        if (!EgoThirstBaixoMedio.alive(carried)) {
            EgoThirstBaixoMedio.release();
            return;
        }
        int n2 = EgoThirstBaixoMedio.clampX(carriedFromX + facing * 50);
        EgoFlight.put(carried, n2, carriedY);
        impactX = EgoThirstBaixoMedio.clampX(n2 - facing * 38);
        endX = EgoThirstBaixoMedio.clampX(impactX + facing * 105);
        EgoFlight.put(c_02, impactX, startY);
        carried = null;
    }

    private static void tryPunch(c_0 c_02, long l2) {
        if (hitChecked) {
            return;
        }
        hitChecked = true;
        if (!EgoThirstBaixoMedio.alive(c_02)) {
            return;
        }
        int n2 = impactX + facing * 28;
        if (Math.abs(DH23Access.x(c_02) - n2) > 44 || Math.abs(DH23Access.ypos(c_02) - startY) > 55) {
            EgoThirstBaixoMedio.release();
            return;
        }
        try {
            DH23Access.damage(c_02, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!EgoThirstBaixoMedio.alive(c_02)) {
            return;
        }
        launched = c_02;
        knockFromX = DH23Access.x(c_02);
        knockToX = EgoThirstBaixoMedio.clampX(knockFromX + facing * 100);
        knockY = DH23Access.ypos(c_02);
        EgoThirstBaixoMedio.hold(c_02, l2 + 300L + 90L);
    }

    private static void moveLaunched(long l2) {
        if (launched == null) {
            return;
        }
        if (!EgoThirstBaixoMedio.alive(launched)) {
            EgoThirstBaixoMedio.release();
            return;
        }
        long l3 = Math.max(0L, Math.min(300L, l2 - 201L));
        int n2 = knockFromX + (int)((long)(knockToX - knockFromX) * l3 / 300L);
        long l4 = 88L * l3 * (300L - l3) / 90000L;
        EgoFlight.put(launched, EgoThirstBaixoMedio.clampX(n2), knockY - (int)l4);
        if (l3 >= 300L) {
            EgoThirstBaixoMedio.release();
        }
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        c_0 c_04;
        long l4;
        int n3;
        if (!active || c_02 != owner || n2 != 25) {
            if (active) {
                EgoThirstBaixoMedio.clear();
            }
            return;
        }
        if (!EgoThirstBaixoMedio.alive(c_02)) {
            EgoThirstBaixoMedio.clear();
            return;
        }
        long l5 = Math.max(0L, l2 - l3);
        if (l5 <= 67L) {
            n3 = startX;
        } else if (l5 < 134L) {
            l4 = l5 - 67L;
            n3 = startX + (int)((long)(contactX - startX) * l4 / 67L);
        } else if (l5 < 201L) {
            l4 = l5 - 134L;
            n3 = contactX + (int)((long)(impactX - contactX) * l4 / 67L);
        } else if (l5 < 469L) {
            l4 = l5 - 201L;
            n3 = impactX + (int)((long)(endX - impactX) * l4 / 268L);
        } else {
            n3 = endX;
        }
        EgoFlight.put(c_02, EgoThirstBaixoMedio.clampX(n3), startY);
        c_0 c_05 = c_04 = c_03 != null ? c_03 : target;
        if (l5 >= 67L && l5 < 201L) {
            EgoThirstBaixoMedio.pushWithHead(c_02, c_04, l2, l5, n3);
        }
        lastEgoX = DH23Access.x(c_02);
        if (l5 >= 201L) {
            if (!hitChecked) {
                EgoThirstBaixoMedio.finishHeadPush(c_02);
            }
            EgoThirstBaixoMedio.tryPunch(c_04, l2);
            EgoThirstBaixoMedio.moveLaunched(l5);
        }
        if (l5 >= 670L) {
            EgoThirstBaixoMedio.clear();
        }
    }

    public static int frameCountForTest() {
        return DUR.length;
    }

    public static int hitAtForTest() {
        return 201;
    }

    public static int totalForTest() {
        return 670;
    }
}

