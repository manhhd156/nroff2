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

public final class EgoThirstPesada {
    public static final int SLOT = 26;
    private static final int FRAME_MS = 67;
    private static final int CATCH_AT_MS = 134;
    private static final int PT2_AT_MS = 268;
    private static final int FINAL_AT_MS = 670;
    private static final int THROW_MS = 402;
    private static final int TOTAL_MS = 1139;
    private static final int THROW_DISTANCE = 100;
    private static final int THROW_CURVE_HEIGHT = 24;
    private static final int LIFT_HEIGHT = 85;
    private static final int LIFT_DISTANCE = 48;
    private static final int MAX_RUSH = 220;
    private static final int HAND_X = 18;
    private static final int HAND_Y = -16;
    private static final int CATCH_RADIUS_X = 43;
    private static final int CATCH_RADIUS_Y = 57;
    private static final int[] PX = new int[]{11, 19, 24, 10, 24, 10, 9, 9, 27, 24, 26, 16, 26, 14, 14, 25, 17};
    private static final int[] PY = new int[]{45, 41, 50, 49, 50, 50, 50, 50, 42, 37, 77, 86, 96, 68, 70, 34, 45};
    private static final int[] DUR = new int[]{67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67};
    private static c_0 owner;
    private static c_0 target;
    private static c_0 caughtTarget;
    private static int direction;
    private static int initialX;
    private static int initialY;
    private static int originalPlayerX;
    private static int originalPlayerY;
    private static int contactX;
    private static int carriedX;
    private static int carriedY;
    private static int egoGroundX;
    private static int egoGroundY;
    private static int throwStartX;
    private static int throwStartY;
    private static int throwEndX;
    private static int throwEndY;
    private static boolean active;
    private static boolean catchChecked;
    private static boolean thrown;
    private static boolean landed;
    private static long originalStun;
    private static long appliedStun;
    private static Field stunField;

    private EgoThirstPesada() {
    }

    public static String[] expandNames(String[] stringArray) {
        if (stringArray.length > 26) {
            return stringArray;
        }
        String[] stringArray2 = new String[27];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    public static int[] expandCounts(int[] nArray) {
        if (nArray.length > 26) {
            return nArray;
        }
        int[] nArray2 = new int[27];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static int[][] expandInts(int[][] nArray) {
        if (nArray.length > 26) {
            return nArray;
        }
        int[][] nArrayArray = new int[27][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return nArrayArray;
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        if (imageArray.length > 26) {
            return imageArray;
        }
        Image[][] imageArrayArray = new Image[27][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return imageArrayArray;
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[26] = "ThirstPesada";
        nArray[26] = DUR.length;
        nArray2[26] = PX;
        nArray3[26] = PY;
        nArray4[26] = DUR;
    }

    private static int clampX(int n2) {
        return Math.max(30, Math.min(1890, n2));
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    private static Field getStunField() throws Exception {
        if (stunField == null) {
            stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
            stunField.setAccessible(true);
        }
        return stunField;
    }

    private static void keepStunned(long l2) {
        if (caughtTarget == null || landed || !EgoThirstPesada.alive(caughtTarget)) {
            return;
        }
        try {
            long l3;
            Field field = EgoThirstPesada.getStunField();
            long l4 = field.getLong(caughtTarget);
            if (l4 != appliedStun && l4 > appliedStun) {
                originalStun = Math.max(originalStun, l4);
            }
            if ((l3 = Math.max(originalStun, l2 + 750L)) > l4) {
                field.setLong(caughtTarget, l3);
                appliedStun = l3;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void releaseStun() {
        if (caughtTarget != null && appliedStun != 0L) {
            try {
                Field field = EgoThirstPesada.getStunField();
                if (field.getLong(caughtTarget) == appliedStun) {
                    field.setLong(caughtTarget, Math.max(originalStun, 0L));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        originalStun = 0L;
        appliedStun = 0L;
    }

    private static void clear() {
        EgoThirstPesada.releaseStun();
        owner = null;
        target = null;
        caughtTarget = null;
        active = false;
        thrown = false;
    }

    public static synchronized void onStarted(c_0 c_02) {
        if (c_02 == null || EgoLightCombat.currentMoveForTest() != 26) {
            if (active) {
                EgoThirstPesada.clear();
            }
            return;
        }
        EgoThirstPesada.clear();
        owner = c_02;
        target = DH23Access.player();
        initialX = DH23Access.x(c_02);
        initialY = DH23Access.ypos(c_02);
        direction = target == null || DH23Access.x(target) >= initialX ? 1 : -1;
        int n2 = target == null ? initialX + direction * 160 : DH23Access.x(target) - direction * 18;
        int n3 = Math.max(0, Math.min(220, (n2 - initialX) * direction));
        contactX = EgoThirstPesada.clampX(initialX + direction * n3);
        catchChecked = false;
        landed = false;
        active = true;
    }

    public static synchronized int faceForMove(int n2, int n3) {
        return active && n3 == 26 ? direction : n2;
    }

    private static int groundAt(int n2, int n3) {
        try {
            return EgoFlight.groundAt(n2, Math.max(68, n3));
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static void findWalkableGround(int n2, int n3, int n4, int n5, boolean bl2) {
        int n6 = EgoThirstPesada.clampX(n2);
        int n7 = EgoThirstPesada.groundAt(n6, n3);
        if (n7 < 0) {
            for (int i = 10; i <= 80 && n7 < 0; i += 10) {
                int n8 = EgoThirstPesada.clampX(n6 + direction * i);
                n7 = EgoThirstPesada.groundAt(n8, n3);
                if (n7 >= 0) {
                    n6 = n8;
                    break;
                }
                int n9 = EgoThirstPesada.clampX(n6 - direction * i);
                n7 = EgoThirstPesada.groundAt(n9, n3);
                if (n7 < 0) continue;
                n6 = n9;
                break;
            }
        }
        if (n7 < 0) {
            n6 = EgoThirstPesada.clampX(n4);
            n7 = EgoThirstPesada.groundAt(n6, Math.max(68, n5 - 100));
        }
        if (bl2) {
            egoGroundX = n6;
            egoGroundY = n7 >= 0 ? n7 : n5;
        } else {
            throwEndX = n6;
            throwEndY = n7 >= 0 ? n7 : n5;
        }
    }

    private static void tryCatch(c_0 c_02, long l2) {
        if (catchChecked) {
            return;
        }
        catchChecked = true;
        if (!EgoThirstPesada.alive(c_02)) {
            return;
        }
        int n2 = contactX + direction * 18;
        if (Math.abs(DH23Access.x(c_02) - n2) > 43 || Math.abs(DH23Access.ypos(c_02) - initialY) > 57) {
            return;
        }
        try {
            DH23Access.damage(c_02, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!EgoThirstPesada.alive(c_02)) {
            return;
        }
        caughtTarget = c_02;
        originalPlayerX = DH23Access.x(c_02);
        originalPlayerY = DH23Access.ypos(c_02);
        try {
            originalStun = EgoThirstPesada.getStunField().getLong(c_02);
        }
        catch (Throwable throwable) {
            originalStun = 0L;
        }
        appliedStun = 0L;
        EgoThirstPesada.keepStunned(l2);
    }

    private static void carry(int n2, int n3, long l2) {
        if (caughtTarget == null || !EgoThirstPesada.alive(caughtTarget)) {
            return;
        }
        EgoThirstPesada.keepStunned(l2);
        EgoFlight.put(caughtTarget, EgoThirstPesada.clampX(n2 + direction * 18), n3 + -16);
    }

    private static void beginThrow(long l2) {
        if (thrown || caughtTarget == null || !EgoThirstPesada.alive(caughtTarget)) {
            return;
        }
        thrown = true;
        throwStartX = DH23Access.x(caughtTarget);
        throwStartY = DH23Access.ypos(caughtTarget);
        int n2 = Math.max(68, Math.min(originalPlayerY, throwStartY) - 12);
        EgoThirstPesada.findWalkableGround(EgoThirstPesada.clampX(throwStartX + direction * 100), n2, originalPlayerX, originalPlayerY, false);
        EgoThirstPesada.findWalkableGround(carriedX, Math.max(68, carriedY - 20), initialX, initialY, true);
        EgoThirstPesada.keepStunned(l2);
    }

    public static int throwXAt(int n2, int n3, long l2) {
        long l3 = Math.max(0L, Math.min(402L, l2));
        return n2 + (int)((long)(n3 - n2) * l3 / 402L);
    }

    public static int throwYAt(int n2, int n3, long l2) {
        long l3 = Math.max(0L, Math.min(402L, l2));
        long l4 = 161604L;
        long l5 = (long)(n3 - n2) * l3 * l3 / l4;
        long l6 = 96L * l3 * (402L - l3) / l4;
        return n2 + (int)l5 - (int)l6;
    }

    private static void throwTowardFloor(long l2, long l3) {
        if (caughtTarget == null || !EgoThirstPesada.alive(caughtTarget)) {
            EgoThirstPesada.releaseStun();
            return;
        }
        long l4 = Math.max(0L, Math.min(402L, l2 - 670L));
        EgoFlight.put(caughtTarget, EgoThirstPesada.throwXAt(throwStartX, throwEndX, l4), EgoThirstPesada.throwYAt(throwStartY, throwEndY, l4));
        if (l4 >= 402L) {
            EgoFlight.put(caughtTarget, throwEndX, throwEndY);
            landed = true;
            EgoThirstPesada.releaseStun();
        } else {
            EgoThirstPesada.keepStunned(l3);
        }
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        c_0 c_04;
        if (!active || c_02 != owner || n2 != 26) {
            if (active) {
                EgoThirstPesada.clear();
            }
            return;
        }
        if (!EgoThirstPesada.alive(c_02)) {
            EgoThirstPesada.clear();
            return;
        }
        long l4 = Math.max(0L, l2 - l3);
        c_0 c_05 = c_04 = c_03 != null ? c_03 : target;
        if (!catchChecked && l4 >= 134L) {
            if (l4 <= 268L) {
                EgoThirstPesada.tryCatch(c_04, l2);
            } else {
                catchChecked = true;
            }
        }
        if (l4 < 268L) {
            int n3 = contactX;
            if (l4 < 134L) {
                n3 = l4 <= 67L ? initialX : initialX + (int)((long)(contactX - initialX) * (l4 - 67L) / 67L);
            }
            EgoFlight.put(c_02, EgoThirstPesada.clampX(n3), initialY);
            if (caughtTarget != null) {
                EgoThirstPesada.carry(n3, initialY, l2);
            }
        } else if (l4 < 670L) {
            long l5 = l4 - 268L;
            int n4 = contactX + direction * (int)(48L * l5 / 402L);
            int n5 = initialY - (int)(85L * l5 / 402L);
            carriedX = EgoThirstPesada.clampX(n4);
            carriedY = n5;
            EgoFlight.put(c_02, carriedX, carriedY);
            if (caughtTarget != null) {
                EgoThirstPesada.carry(carriedX, carriedY, l2);
            }
        } else {
            if (!thrown && caughtTarget != null) {
                carriedX = EgoThirstPesada.clampX(contactX + direction * 48);
                carriedY = initialY - 85;
                EgoFlight.put(c_02, carriedX, carriedY);
                EgoThirstPesada.carry(carriedX, carriedY, l2);
                EgoThirstPesada.beginThrow(l2);
            }
            if (caughtTarget == null) {
                EgoFlight.put(c_02, contactX, initialY);
            } else {
                long l6 = Math.max(0L, Math.min(469L, l4 - 670L));
                long l7 = 469L;
                int n6 = carriedX + (int)((long)(egoGroundX - carriedX) * l6 / l7);
                int n7 = carriedY + (int)((long)(egoGroundY - carriedY) * l6 / l7);
                EgoFlight.put(c_02, EgoThirstPesada.clampX(n6), n7);
                if (!landed) {
                    EgoThirstPesada.throwTowardFloor(l4, l2);
                }
            }
        }
        if (l4 >= 1139L) {
            EgoThirstPesada.clear();
        }
    }

    public static int catchAtForTest() {
        return 134;
    }

    public static int finalAtForTest() {
        return 670;
    }

    public static int throwDurationForTest() {
        return 402;
    }

    public static int totalForTest() {
        return 1139;
    }
}

