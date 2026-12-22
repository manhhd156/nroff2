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

public final class EgoThirstSpecial {
    public static final int SLOT = 27;
    private static final int TELE_END = 224;
    private static final int FRENTE_BEGIN = 425;
    private static final int HIT_AT = 559;
    private static final int THROW_MS = 220;
    private static final int[] PX = new int[]{13, 14, 16, 11, 12, 10, 10, 10, 25, 40, 59, 65, 35, 11};
    private static final int[] PY = new int[]{47, 51, 54, 62, 50, 49, 49, 46, 57, 76, 84, 94, 72, 46};
    private static final int[] DUR = new int[]{56, 56, 56, 56, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67};
    private static c_0 owner;
    private static c_0 target;
    private static c_0 launched;
    private static int direction;
    private static int oldX;
    private static int oldY;
    private static int teleX;
    private static int teleY;
    private static int fromX;
    private static int fromY;
    private static int toX;
    private static int toY;
    private static boolean active;
    private static boolean hitChecked;
    private static boolean released;
    private static long priorStun;
    private static long ownedStun;
    private static Field stunField;

    private EgoThirstSpecial() {
    }

    public static String[] expandNames(String[] stringArray) {
        if (stringArray.length > 27) {
            return stringArray;
        }
        String[] stringArray2 = new String[28];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    public static int[] expandCounts(int[] nArray) {
        if (nArray.length > 27) {
            return nArray;
        }
        int[] nArray2 = new int[28];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static int[][] expandInts(int[][] nArray) {
        if (nArray.length > 27) {
            return nArray;
        }
        int[][] nArrayArray = new int[28][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return nArrayArray;
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        if (imageArray.length > 27) {
            return imageArray;
        }
        Image[][] imageArrayArray = new Image[28][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return imageArrayArray;
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[27] = "ThirstSpecial";
        nArray[27] = DUR.length;
        nArray2[27] = PX;
        nArray3[27] = PY;
        nArray4[27] = DUR;
    }

    private static int clampX(int n2) {
        return Math.max(30, Math.min(1890, n2));
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    private static Field stunField() throws Exception {
        if (stunField == null) {
            stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
            stunField.setAccessible(true);
        }
        return stunField;
    }

    private static void stun(long l2) {
        if (!EgoThirstSpecial.alive(launched)) {
            return;
        }
        try {
            long l3;
            Field field = EgoThirstSpecial.stunField();
            long l4 = field.getLong(launched);
            if (l4 > ownedStun) {
                priorStun = Math.max(priorStun, l4);
            }
            if ((l3 = Math.max(priorStun, l2 + 500L)) > l4) {
                field.setLong(launched, l3);
                ownedStun = l3;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void release() {
        if (!released && launched != null && ownedStun > 0L) {
            try {
                Field field = EgoThirstSpecial.stunField();
                if (field.getLong(launched) == ownedStun) {
                    field.setLong(launched, Math.max(0L, priorStun));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        released = true;
    }

    private static void clear() {
        EgoThirstSpecial.release();
        owner = null;
        target = null;
        launched = null;
        active = false;
        hitChecked = false;
        ownedStun = 0L;
        priorStun = 0L;
    }

    public static synchronized void onStarted(c_0 c_02) {
        if (c_02 == null || EgoLightCombat.currentMoveForTest() != 27) {
            if (active) {
                EgoThirstSpecial.clear();
            }
            return;
        }
        EgoThirstSpecial.clear();
        owner = c_02;
        target = DH23Access.player();
        oldX = DH23Access.x(c_02);
        oldY = DH23Access.ypos(c_02);
        direction = target == null || DH23Access.x(target) >= oldX ? 1 : -1;
        teleX = target == null ? oldX : EgoThirstSpecial.clampX(DH23Access.x(target) - 35 * direction);
        teleY = target == null ? oldY : DH23Access.ypos(target);
        active = true;
    }

    public static synchronized int faceForMove(int n2, int n3) {
        return n3 == 27 && active ? direction : n2;
    }

    private static void hit(c_0 c_02, long l2) {
        if (hitChecked) {
            return;
        }
        hitChecked = true;
        if (!EgoThirstSpecial.alive(c_02)) {
            return;
        }
        int n2 = teleX + direction * 26;
        if (Math.abs(DH23Access.x(c_02) - n2) > 44 || Math.abs(DH23Access.ypos(c_02) - teleY) > 56) {
            return;
        }
        try {
            DH23Access.damage(c_02, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!EgoThirstSpecial.alive(c_02)) {
            return;
        }
        launched = c_02;
        fromX = DH23Access.x(c_02);
        fromY = DH23Access.ypos(c_02);
        toX = EgoThirstSpecial.clampX(fromX + direction * 100);
        int n3 = EgoFlight.groundAt(toX, Math.max(68, fromY - 15));
        toY = n3 >= 0 ? n3 : fromY;
        ownedStun = 0L;
        priorStun = 0L;
        released = false;
        EgoThirstSpecial.stun(l2);
    }

    public static int throwXAt(int n2, int n3, long l2) {
        long l3 = Math.min(220L, Math.max(0L, l2));
        return n2 + (int)((long)(n3 - n2) * l3 / 220L);
    }

    public static int throwYAt(int n2, int n3, long l2) {
        long l3 = Math.min(220L, Math.max(0L, l2));
        long l4 = 48400L;
        return n2 + (int)((long)(n3 - n2) * l3 * l3 / l4) - (int)(208L * l3 * (220L - l3) / l4);
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        if (!active || c_02 != owner || n2 != 27) {
            if (active) {
                EgoThirstSpecial.clear();
            }
            return;
        }
        if (!EgoThirstSpecial.alive(c_02)) {
            EgoThirstSpecial.clear();
            return;
        }
        long l4 = Math.max(0L, l2 - l3);
        if (l4 < 112L) {
            EgoFlight.put(c_02, oldX, oldY);
        } else {
            EgoFlight.put(c_02, teleX, teleY);
        }
        if (l4 >= 559L) {
            EgoThirstSpecial.hit(c_03 != null ? c_03 : target, l2);
        }
        if (launched != null && !released) {
            if (!EgoThirstSpecial.alive(launched)) {
                EgoThirstSpecial.release();
                return;
            }
            long l5 = l4 - 559L;
            if (l5 >= 220L) {
                EgoFlight.put(launched, toX, toY);
                EgoThirstSpecial.release();
            } else {
                EgoThirstSpecial.stun(l2);
                EgoFlight.put(launched, EgoThirstSpecial.throwXAt(fromX, toX, l5), EgoThirstSpecial.throwYAt(fromY, toY, l5));
            }
        }
        if (l4 >= 894L) {
            EgoThirstSpecial.clear();
        }
    }

    public static int hitAtForTest() {
        return 559;
    }

    public static int frameCountForTest() {
        return DUR.length;
    }
}

