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

public final class EgoThirstLeve {
    public static final int SLOT = 21;
    public static final int HIT_FRAME = 41;
    private static final int AFTER_LIGHTS = 1;
    private static final int TELE_DISTANCE = 170;
    private static final int PUNCH_DISTANCE = 38;
    private static final int FIST_FORWARD = 36;
    private static final int FIST_RADIUS_X = 20;
    private static final int FIST_RADIUS_Y = 28;
    private static final int KNOCK_DISTANCE = 100;
    private static final int KNOCK_MS = 180;
    private static final int[] TELE_X;
    private static final int[] TELE_Y;
    private static final int[] TELE_MS;
    private static final int[] OLD_X;
    private static final int[] OLD_Y;
    private static final int[] OLD_MS;
    private static final int[] X;
    private static final int[] Y;
    private static final int[] MS;
    private static final int TELE_AWAY_AT;
    private static final int TELE_BACK_AT;
    private static final int HIT_START;
    private static final int HIT_END;
    private static c_0 owner;
    private static c_0 target;
    private static int lightCount;
    private static boolean due;
    private static boolean hit;
    private static boolean awayDone;
    private static boolean backDone;
    private static int face;
    private static int awayX;
    private static int backX;
    private static int egoY;
    private static int knockFromX;
    private static int knockToX;
    private static int knockY;
    private static long knockAt;
    private static long priorStun;
    private static long ownedStun;
    private static boolean throwing;
    private static Field stunUntil;

    private EgoThirstLeve() {
    }

    public static String[] expandNames(String[] stringArray) {
        if (stringArray.length > 21) {
            return stringArray;
        }
        String[] stringArray2 = new String[22];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    public static int[] expandCounts(int[] nArray) {
        if (nArray.length > 21) {
            return nArray;
        }
        int[] nArray2 = new int[22];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static int[][] expandInts(int[][] nArray) {
        if (nArray.length > 21) {
            return nArray;
        }
        int[][] nArrayArray = new int[22][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return nArrayArray;
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        if (imageArray.length > 21) {
            return imageArray;
        }
        Image[][] imageArrayArray = new Image[22][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return imageArrayArray;
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[21] = "ThirstLeve";
        nArray[21] = MS.length;
        nArray2[21] = X;
        nArray3[21] = Y;
        nArray4[21] = MS;
    }

    private static boolean light(int n2) {
        return n2 == 0 || n2 == 1 || n2 == 2 || n2 == 6 || n2 == 7;
    }

    private static int clamp(int n2) {
        return Math.max(30, Math.min(1890, n2));
    }

    public static synchronized int maybeChoose(int n2) {
        if (owner != null && due && EgoThirstLeve.light(n2) && DH23Access.hp(owner) > 0L) {
            due = false;
            return 21;
        }
        return n2;
    }

    public static synchronized void onStarted(c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return;
        }
        if (owner != c_02) {
            EgoThirstLeve.unlock();
            owner = c_02;
            lightCount = 0;
            due = false;
            hit = false;
        }
        if (EgoThirstLeve.light(n2 = EgoLightCombat.currentMoveForTest())) {
            if (++lightCount >= 1) {
                due = true;
            }
        } else if (n2 == 21) {
            EgoThirstLeve.unlock();
            lightCount = 0;
            due = false;
            hit = false;
            awayDone = false;
            backDone = false;
            throwing = false;
            target = DH23Access.player();
            egoY = DH23Access.ypos(c_02);
            if (target != null) {
                int n3;
                int n4 = DH23Access.x(target);
                int n5 = DH23Access.x(c_02);
                int n6 = n3 = n5 <= n4 ? -1 : 1;
                if (n4 + n3 * 170 < 30 || n4 + n3 * 170 > 1890) {
                    n3 = -n3;
                }
                face = n4 >= (awayX = EgoThirstLeve.clamp(n4 + n3 * 170)) ? 1 : -1;
            } else {
                awayX = DH23Access.x(c_02);
                face = 1;
            }
        }
    }

    private static Field stunField() throws Exception {
        if (stunUntil == null) {
            stunUntil = c_0.class.getDeclaredField("blackRoseStunUntil");
            stunUntil.setAccessible(true);
        }
        return stunUntil;
    }

    private static void lock(long l2) {
        try {
            Field field = EgoThirstLeve.stunField();
            priorStun = field.getLong(target);
            ownedStun = l2 + 180L;
            field.setLong(target, Math.max(priorStun, ownedStun));
        }
        catch (Throwable throwable) {
            ownedStun = 0L;
        }
    }

    private static void unlock() {
        if (target != null && ownedStun > 0L) {
            try {
                Field field = EgoThirstLeve.stunField();
                if (field.getLong(target) == ownedStun) {
                    field.setLong(target, priorStun);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        ownedStun = 0L;
        throwing = false;
        target = null;
    }

    public static synchronized int faceForMove(int n2, int n3) {
        return n3 == 21 ? face : n2;
    }

    private static void teleportBack(c_0 c_02, c_0 c_03) {
        int n2 = DH23Access.x(c_03);
        int n3 = n2 - face * 38;
        if (n3 < 30 || n3 > 1890) {
            n3 = n2 + face * 38;
        }
        face = n2 >= (backX = EgoThirstLeve.clamp(n3)) ? 1 : -1;
        EgoFlight.put(c_02, backX, egoY);
    }

    private static void tryHit(c_0 c_02, c_0 c_03, long l2) {
        if (!DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        int n2 = DH23Access.x(c_03);
        int n3 = DH23Access.ypos(c_03);
        int n4 = DH23Access.x(c_02);
        int n5 = DH23Access.ypos(c_02);
        int n6 = (n2 - n4) * face;
        int n7 = n4 + face * 36;
        int n8 = n5 - 26;
        int n9 = n3 - 30;
        if (n6 < 16 || n6 > 56 || Math.abs(n2 - n7) > 20 || Math.abs(n9 - n8) > 28) {
            return;
        }
        hit = true;
        try {
            DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (DH23Access.hp(c_03) <= 0L || !DH23Access.alive(c_03)) {
            return;
        }
        knockFromX = n2;
        knockToX = EgoThirstLeve.clamp(n2 + face * 100);
        knockY = n3;
        knockAt = l2;
        throwing = true;
        EgoThirstLeve.lock(l2);
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        c_0 c_04;
        if (n2 != 21 || c_02 != owner) {
            if (throwing) {
                EgoThirstLeve.unlock();
            }
            return;
        }
        if (!awayDone && l2 - l3 >= (long)TELE_AWAY_AT) {
            awayDone = true;
            EgoFlight.put(c_02, awayX, egoY);
        }
        if (!backDone && l2 - l3 >= (long)TELE_BACK_AT) {
            backDone = true;
            c_0 c_05 = c_04 = c_03 != null ? c_03 : target;
            if (c_04 != null) {
                EgoThirstLeve.teleportBack(c_02, c_04);
            }
        }
        c_0 c_06 = c_04 = c_03 != null ? c_03 : target;
        if (c_04 == null) {
            return;
        }
        long l4 = l2 - l3;
        if (!hit && l4 >= (long)HIT_START && l4 < (long)HIT_END) {
            EgoThirstLeve.tryHit(c_02, c_04, l2);
        }
        if (throwing) {
            if (!DH23Access.alive(c_04) || DH23Access.hp(c_04) <= 0L) {
                EgoThirstLeve.unlock();
            } else {
                long l5 = Math.max(0L, l2 - knockAt);
                if (l5 >= 180L) {
                    EgoFlight.put(c_04, knockToX, knockY);
                    EgoThirstLeve.unlock();
                } else {
                    int n3 = knockFromX + (int)((long)(knockToX - knockFromX) * l5 / 180L);
                    EgoFlight.put(c_04, n3, knockY);
                }
            }
        }
    }

    public static int frameCountForTest() {
        return MS.length;
    }

    public static int awayTimeForTest() {
        return TELE_AWAY_AT;
    }

    public static int backTimeForTest() {
        return TELE_BACK_AT;
    }

    public static int hitStartForTest() {
        return HIT_START;
    }

    public static int hitEndForTest() {
        return HIT_END;
    }

    static {
        int n2;
        int n3;
        TELE_X = new int[]{13, 14, 16, 11};
        TELE_Y = new int[]{47, 51, 54, 62};
        TELE_MS = new int[]{56, 56, 56, 56};
        OLD_X = new int[]{12, 13, 12, 18, 29, 47, 51, 60, 71, 73, 37, 45, 45, 43, 37, 45, 45, 43, 37, 45, 45, 43, 35, 39, 14, 10, 11, 11, 11, 8, 25, 17, 17, 50, 50, 67, 73, 11, 11, 14, 14, 11, 12, 13};
        OLD_Y = new int[]{57, 49, 52, 52, 55, 55, 69, 67, 69, 75, 69, 67, 68, 75, 69, 67, 68, 75, 69, 67, 68, 75, 63, 61, 50, 46, 49, 49, 47, 46, 44, 39, 38, 51, 51, 54, 52, 42, 47, 47, 46, 47, 48, 47};
        OLD_MS = new int[]{59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 70, 70, 70, 67, 133, 67, 67, 200, 67, 67, 67, 67, 67, 67, 200, 67, 133, 67};
        X = new int[52];
        Y = new int[52];
        MS = new int[52];
        for (n3 = 0; n3 < 4; ++n3) {
            EgoThirstLeve.X[n3] = TELE_X[n3];
            EgoThirstLeve.Y[n3] = TELE_Y[n3];
            EgoThirstLeve.MS[n3] = TELE_MS[n3];
            EgoThirstLeve.X[n3 + 33] = TELE_X[n3];
            EgoThirstLeve.Y[n3 + 33] = TELE_Y[n3];
            EgoThirstLeve.MS[n3 + 33] = TELE_MS[n3];
        }
        for (n3 = 0; n3 < OLD_X.length; ++n3) {
            n2 = n3 < 29 ? n3 + 4 : n3 + 8;
            EgoThirstLeve.X[n2] = OLD_X[n3];
            EgoThirstLeve.Y[n2] = OLD_Y[n3];
            EgoThirstLeve.MS[n2] = OLD_MS[n3];
        }
        TELE_AWAY_AT = TELE_MS[0] + TELE_MS[1];
        n3 = 0;
        for (n2 = 0; n2 < 33; ++n2) {
            n3 += MS[n2];
        }
        TELE_BACK_AT = n3 + TELE_MS[0] + TELE_MS[1];
        n2 = 0;
        for (int i = 0; i < 41; ++i) {
            n2 += MS[i];
        }
        HIT_START = n2;
        HIT_END = n2 + MS[41];
    }
}

