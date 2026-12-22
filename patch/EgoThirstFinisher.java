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

public final class EgoThirstFinisher {
    public static final int SLOT = 28;
    private static final int PT1_END = 603;
    private static final int PT2_END = 1005;
    private static final int PT3_END = 1182;
    private static final int PT4_END = 1517;
    private static final int FINAL_END = 2522;
    private static final int PT1_HIT = 335;
    private static final int PT3_HIT = 1123;
    private static final int FINAL_HIT = 1986;
    private static final int LAUNCH_UP_MS = 268;
    private static final int PT4_GROUND_AT = 1316;
    private static final int PT4_DIVE_MS = 134;
    private static final int THROW_MS = 450;
    private static final int FLOOR_GAP = 34;
    private static final int AIR_HEIGHT = 70;
    private static final int KICK_DIAGONAL = 24;
    private static final int DIVE_PUSH = 30;
    private static final int[] PX = new int[]{17, 14, 9, 17, 17, 18, 20, 20, 14, 17, 14, 9, 15, 23, 43, 102, 103, 102, 110, 115, 31, 28, 29, 13, 12, 12, 13, 12, 12, 60, 67, 78, 35, 29, 23, 14, 14, 14};
    private static final int[] PY = new int[]{56, 57, 59, 50, 50, 52, 52, 55, 48, 56, 57, 59, 49, 49, 47, 69, 72, 70, 76, 84, 39, 36, 35, 54, 54, 54, 51, 51, 50, 106, 148, 150, 143, 151, 47, 47, 47, 47};
    private static final int[] DUR = new int[]{67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 59, 59, 59, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67};
    private static c_0 owner;
    private static c_0 target;
    private static c_0 caught;
    private static int direction;
    private static int originalX;
    private static int originalY;
    private static int nearX;
    private static int targetGroundY;
    private static int targetGroundX;
    private static int airborneX;
    private static int airborneY;
    private static int pt2X;
    private static int pt2Y;
    private static int launchFromX;
    private static int groundX;
    private static int groundY;
    private static int throwFromX;
    private static int throwFromY;
    private static int throwToX;
    private static int throwToY;
    private static boolean active;
    private static boolean firstHitChecked;
    private static boolean secondHitChecked;
    private static boolean finalHitChecked;
    private static boolean pt2Placed;
    private static boolean thrown;
    private static boolean landed;
    private static long priorStun;
    private static long ownedStun;
    private static Field stunField;

    private EgoThirstFinisher() {
    }

    public static String[] expandNames(String[] stringArray) {
        if (stringArray.length > 28) {
            return stringArray;
        }
        String[] stringArray2 = new String[29];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    public static int[] expandCounts(int[] nArray) {
        if (nArray.length > 28) {
            return nArray;
        }
        int[] nArray2 = new int[29];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static int[][] expandInts(int[][] nArray) {
        if (nArray.length > 28) {
            return nArray;
        }
        int[][] nArrayArray = new int[29][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return nArrayArray;
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        if (imageArray.length > 28) {
            return imageArray;
        }
        Image[][] imageArrayArray = new Image[29][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return imageArrayArray;
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[28] = "ThirstFinisher";
        nArray[28] = DUR.length;
        nArray2[28] = PX;
        nArray3[28] = PY;
        nArray4[28] = DUR;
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

    private static void keepStunned(long l2) {
        if (!EgoThirstFinisher.alive(caught) || landed) {
            return;
        }
        try {
            long l3;
            Field field = EgoThirstFinisher.stunField();
            long l4 = field.getLong(caught);
            if (l4 > ownedStun) {
                priorStun = Math.max(priorStun, l4);
            }
            if ((l3 = Math.max(priorStun, l2 + 700L)) > l4) {
                field.setLong(caught, l3);
                ownedStun = l3;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void releaseStun() {
        if (caught != null && ownedStun > 0L) {
            try {
                Field field = EgoThirstFinisher.stunField();
                if (field.getLong(caught) == ownedStun) {
                    field.setLong(caught, Math.max(0L, priorStun));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        priorStun = 0L;
        ownedStun = 0L;
    }

    private static void clear() {
        EgoThirstFinisher.releaseStun();
        owner = null;
        target = null;
        caught = null;
        active = false;
        finalHitChecked = false;
        secondHitChecked = false;
        firstHitChecked = false;
        landed = false;
        thrown = false;
        pt2Placed = false;
    }

    public static synchronized void onStarted(c_0 c_02) {
        if (c_02 == null || EgoLightCombat.currentMoveForTest() != 28) {
            if (active) {
                EgoThirstFinisher.clear();
            }
            return;
        }
        EgoThirstFinisher.clear();
        owner = c_02;
        target = DH23Access.player();
        originalX = DH23Access.x(c_02);
        originalY = DH23Access.ypos(c_02);
        direction = target == null || DH23Access.x(target) >= originalX ? 1 : -1;
        nearX = target == null ? originalX : EgoThirstFinisher.clampX(DH23Access.x(target) - 26 * direction);
        targetGroundX = target == null ? originalX : DH23Access.x(target);
        targetGroundY = target == null ? originalY : DH23Access.ypos(target);
        groundX = targetGroundX;
        groundY = EgoThirstFinisher.walkableGround(groundX, targetGroundY);
        launchFromX = targetGroundX;
        airborneX = EgoThirstFinisher.clampX(targetGroundX + direction * 24);
        airborneY = groundY - 70;
        pt2X = nearX;
        pt2Y = groundY - 70 - 22;
        active = true;
    }

    private static int walkableGround(int n2, int n3) {
        try {
            int n4 = EgoFlight.groundAt(EgoThirstFinisher.clampX(n2), Math.max(68, n3 - 18));
            if (n4 >= 0) {
                return n4;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n3;
    }

    private static int linear(int n2, int n3, long l2, long l3) {
        l2 = Math.max(0L, Math.min(l3, l2));
        return n2 + (int)((long)(n3 - n2) * l2 / l3);
    }

    private static void position(c_0 c_02, int n2, int n3) {
        if (c_02 != null) {
            EgoFlight.put(c_02, EgoThirstFinisher.clampX(n2), n3);
        }
    }

    private static void damage(c_0 c_02) {
        try {
            DH23Access.damage(c_02, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void grabAfterFirstHit(c_0 c_02, long l2) {
        if (firstHitChecked) {
            return;
        }
        firstHitChecked = true;
        if (!EgoThirstFinisher.alive(c_02)) {
            return;
        }
        int n2 = nearX + 26 * direction;
        if (Math.abs(DH23Access.x(c_02) - n2) > 45 || Math.abs(DH23Access.ypos(c_02) - originalY) > 60) {
            return;
        }
        EgoThirstFinisher.damage(c_02);
        if (!EgoThirstFinisher.alive(c_02)) {
            return;
        }
        caught = c_02;
        targetGroundX = DH23Access.x(c_02);
        targetGroundY = EgoThirstFinisher.walkableGround(targetGroundX, DH23Access.ypos(c_02));
        launchFromX = targetGroundX;
        airborneX = EgoThirstFinisher.clampX(targetGroundX + direction * 24);
        airborneY = targetGroundY - 70;
        groundX = EgoThirstFinisher.clampX(airborneX + direction * 30);
        groundY = EgoThirstFinisher.walkableGround(groundX, targetGroundY);
        EgoThirstFinisher.keepStunned(l2);
    }

    private static void setupPt2(c_0 c_02) {
        if (pt2Placed) {
            return;
        }
        pt2Placed = true;
        if (EgoThirstFinisher.alive(caught)) {
            pt2X = EgoThirstFinisher.clampX(DH23Access.x(caught) - direction * 40);
            pt2Y = DH23Access.ypos(caught) - 26;
        } else if (EgoThirstFinisher.alive(c_02)) {
            pt2X = EgoThirstFinisher.clampX(DH23Access.x(c_02) - direction * 40);
            pt2Y = DH23Access.ypos(c_02) - 48;
        } else {
            pt2X = EgoThirstFinisher.clampX(targetGroundX - direction * 40);
            pt2Y = groundY - 165;
        }
    }

    private static void hitPt3(c_0 c_02, long l2) {
        if (secondHitChecked) {
            return;
        }
        secondHitChecked = true;
        c_0 c_03 = caught;
        if (!EgoThirstFinisher.alive(c_03)) {
            return;
        }
        int n2 = DH23Access.x(c_03);
        int n3 = DH23Access.ypos(c_03);
        if (Math.abs(n2 - (pt2X + direction * 39)) > 58 || Math.abs(n3 - (pt2Y + 24)) > 64) {
            return;
        }
        EgoThirstFinisher.damage(c_03);
        if (!EgoThirstFinisher.alive(c_03)) {
            return;
        }
        airborneX = DH23Access.x(caught);
        airborneY = DH23Access.ypos(caught);
        groundX = EgoThirstFinisher.clampX(airborneX + direction * 30);
        groundY = EgoThirstFinisher.walkableGround(groundX, targetGroundY);
        EgoThirstFinisher.keepStunned(l2);
    }

    private static void hitFinal(c_0 c_02, long l2) {
        int n2;
        c_0 c_03;
        if (finalHitChecked) {
            return;
        }
        finalHitChecked = true;
        c_0 c_04 = c_03 = EgoThirstFinisher.alive(caught) ? caught : c_02;
        if (!EgoThirstFinisher.alive(c_03)) {
            return;
        }
        int n3 = DH23Access.x(c_03);
        int n4 = DH23Access.ypos(c_03);
        int n5 = DH23Access.x(owner);
        int n6 = DH23Access.ypos(owner);
        if (Math.abs(n3 - n5) > 48 || n4 < n6 - 155 || n4 > n6 - 25) {
            return;
        }
        EgoThirstFinisher.damage(c_03);
        if (!EgoThirstFinisher.alive(c_03)) {
            EgoThirstFinisher.releaseStun();
            return;
        }
        if (caught == null) {
            caught = c_03;
        }
        thrown = true;
        landed = false;
        throwFromX = n3;
        throwFromY = n4;
        int n7 = n2 = EgoThirstFinisher.clampX(n3 + direction * 150);
        int n8 = -1;
        try {
            n8 = EgoFlight.groundAt(n2, Math.max(68, n4 - 15));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        for (int i = 10; i <= 80 && n8 < 0; i += 10) {
            int n9 = EgoThirstFinisher.clampX(n2 - direction * i);
            try {
                int n10 = EgoFlight.groundAt(n9, Math.max(68, n4 - 15));
                if (n10 < 0) continue;
                n7 = n9;
                n8 = n10;
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        throwToX = n7;
        throwToY = n8 >= 0 ? n8 : EgoThirstFinisher.walkableGround(n5, groundY);
        EgoThirstFinisher.keepStunned(l2);
    }

    public static int throwXAt(int n2, int n3, long l2) {
        return EgoThirstFinisher.linear(n2, n3, l2, 450L);
    }

    public static int throwYAt(int n2, int n3, long l2) {
        long l3 = Math.max(0L, Math.min(450L, l2));
        long l4 = 202500L;
        return n2 + (int)((long)(n3 - n2) * l3 * l3 / l4) - (int)(280L * l3 * (450L - l3) / l4);
    }

    private static void moveThrow(long l2, long l3) {
        if (!EgoThirstFinisher.alive(caught)) {
            EgoThirstFinisher.releaseStun();
            return;
        }
        long l4 = l2 - 1986L;
        if (l4 >= 450L) {
            EgoThirstFinisher.position(caught, throwToX, throwToY);
            landed = true;
            EgoThirstFinisher.releaseStun();
            return;
        }
        EgoThirstFinisher.keepStunned(l3);
        EgoThirstFinisher.position(caught, EgoThirstFinisher.throwXAt(throwFromX, throwToX, l4), EgoThirstFinisher.throwYAt(throwFromY, throwToY, l4));
    }

    public static synchronized int faceForMove(int n2, int n3) {
        return n3 == 28 && active ? direction : n2;
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        c_0 c_04;
        if (!active || c_02 != owner || n2 != 28) {
            if (active) {
                EgoThirstFinisher.clear();
            }
            return;
        }
        if (!EgoThirstFinisher.alive(c_02)) {
            EgoThirstFinisher.clear();
            return;
        }
        long l4 = Math.max(0L, l2 - l3);
        c_0 c_05 = c_04 = c_03 != null ? c_03 : target;
        if (l4 >= 335L && !firstHitChecked) {
            EgoThirstFinisher.grabAfterFirstHit(c_04, l2);
        }
        if (l4 >= 1005L && !pt2Placed) {
            EgoThirstFinisher.setupPt2(c_04);
        }
        if (l4 >= 1123L && !secondHitChecked) {
            EgoThirstFinisher.hitPt3(c_04, l2);
        }
        if (l4 < 603L) {
            int n3;
            int n4 = l4 < 134L ? originalX : nearX;
            int n5 = n3 = l4 < 134L ? originalY : targetGroundY;
            if (l4 >= 335L) {
                EgoThirstFinisher.grabAfterFirstHit(c_04, l2);
                long l5 = Math.min(268L, l4 - 335L);
                n3 = targetGroundY - 37 - (int)(20L * l5 / 268L);
                if (EgoThirstFinisher.alive(caught)) {
                    EgoThirstFinisher.keepStunned(l2);
                    EgoThirstFinisher.position(caught, EgoThirstFinisher.linear(launchFromX, airborneX, l5, 268L), EgoThirstFinisher.linear(targetGroundY, airborneY, l5, 268L));
                }
            }
            EgoThirstFinisher.position(c_02, n4, n3);
        } else if (l4 < 1005L) {
            EgoThirstFinisher.setupPt2(c_04);
            long l6 = l4 - 603L;
            if (l6 < 134L) {
                EgoThirstFinisher.position(c_02, nearX, targetGroundY - 57);
            } else {
                EgoThirstFinisher.position(c_02, pt2X, pt2Y);
            }
            if (EgoThirstFinisher.alive(caught)) {
                EgoThirstFinisher.keepStunned(l2);
                EgoThirstFinisher.position(caught, airborneX, airborneY);
            }
        } else if (l4 < 1182L) {
            long l7 = l4 - 1005L;
            EgoThirstFinisher.position(c_02, EgoThirstFinisher.linear(pt2X, pt2X + direction * 39, l7, 118L), EgoThirstFinisher.linear(pt2Y, pt2Y + 24, l7, 118L));
            if (l4 >= 1123L) {
                EgoThirstFinisher.hitPt3(c_04, l2);
            }
            if (EgoThirstFinisher.alive(caught)) {
                EgoThirstFinisher.keepStunned(l2);
                EgoThirstFinisher.position(caught, airborneX, airborneY);
            }
        } else if (l4 < 1517L) {
            long l8 = l4 - 1182L;
            long l9 = Math.min(134L, l8);
            EgoThirstFinisher.position(c_02, EgoThirstFinisher.linear(pt2X + direction * 39, groundX, l9, 134L), EgoThirstFinisher.linear(pt2Y + 24, groundY, l9, 134L));
            if (EgoThirstFinisher.alive(caught)) {
                EgoThirstFinisher.keepStunned(l2);
                EgoThirstFinisher.position(caught, EgoThirstFinisher.linear(airborneX, groundX, l9, 134L), EgoThirstFinisher.linear(airborneY, groundY - 34, l9, 134L));
            }
        } else {
            if (EgoThirstFinisher.alive(caught) && !thrown) {
                groundX = EgoThirstFinisher.clampX(DH23Access.x(caught));
            }
            groundY = EgoThirstFinisher.walkableGround(groundX, groundY);
            EgoThirstFinisher.position(c_02, groundX, groundY);
            if (EgoThirstFinisher.alive(caught) && !thrown) {
                EgoThirstFinisher.keepStunned(l2);
                EgoThirstFinisher.position(caught, groundX, groundY - 34);
            }
            if (l4 >= 1986L) {
                EgoThirstFinisher.hitFinal(c_04, l2);
            }
            if (thrown && !landed) {
                EgoThirstFinisher.moveThrow(l4, l2);
            }
        }
        if (l4 >= 2522L) {
            EgoThirstFinisher.clear();
        }
    }

    public static int pt1HitAtForTest() {
        return 335;
    }

    public static int pt3HitAtForTest() {
        return 1123;
    }

    public static int finalHitAtForTest() {
        return 1986;
    }

    public static int pt4EndForTest() {
        return 1517;
    }

    public static int pt4GroundAtForTest() {
        return 1316;
    }

    public static int finalGripGapForTest() {
        return 34;
    }

    public static int pt1LiftForTest() {
        return 70;
    }

    public static int finalEndForTest() {
        return 2522;
    }

    public static int throwMsForTest() {
        return 450;
    }

    public static int frameCountForTest() {
        return DUR.length;
    }
}

