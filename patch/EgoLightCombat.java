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
import patch.EgoAbsorbCombat;
import patch.EgoAgachadoCombo;
import patch.EgoAirHeavySelector;
import patch.EgoBlindnessCombat;
import patch.EgoBlindnessTeleport;
import patch.EgoChaseMotion;
import patch.EgoCombatSelector;
import patch.EgoDragonLightHit;
import patch.EgoEnergyFlashCombat;
import patch.EgoGrabCombat;
import patch.EgoHakaiBall;
import patch.EgoHakaiFinish;
import patch.EgoHeadImpact;
import patch.EgoIntro;
import patch.EgoIntroDamageMux;
import patch.EgoSparkingCombat;
import patch.EgoSpecialCombat;
import patch.EgoStoneCombat;

public final class EgoLightCombat {
    private static final int L1 = 0;
    private static final int L2 = 1;
    private static final int L3 = 2;
    private static final int L3_HIT = 3;
    private static final int CROUCH = 4;
    private static final int AIR = 5;
    private static final String[] NAMES;
    private static final int[] COUNT;
    private static final int[][] PIVOT_X;
    private static final int[][] PIVOT_Y;
    private static final int[][] DURATIONS;
    private static final Image[][] IMAGES;
    private static c_0 owner;
    private static int move;
    private static int currentFrame;
    private static int lastFinishedFrame;
    private static int face;
    private static long moveStart;
    private static long cooldownUntil;
    private static boolean light3Hit;
    private static boolean air;

    private EgoLightCombat() {
    }

    public static synchronized void reset() {
        EgoHakaiFinish.reset();
        EgoHakaiBall.reset();
        EgoGrabCombat.reset();
        EgoBlindnessTeleport.reset();
        owner = null;
        move = -1;
        currentFrame = 0;
        lastFinishedFrame = -1;
        moveStart = 0L;
        cooldownUntil = 0L;
        air = false;
        light3Hit = false;
        EgoEnergyFlashCombat.reset();
        EgoHeadImpact.reset();
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    public static synchronized boolean active(c_0 c_02) {
        return c_02 != null && c_02 == owner && move >= 0;
    }

    public static synchronized int currentMoveForTest() {
        return move;
    }

    public static synchronized int currentFrameForTest() {
        return currentFrame;
    }

    public static synchronized void begin(c_0 c_02, c_0 c_03, long l2, boolean bl2) {
        if (c_02 == null || c_03 == null || move >= 0 || l2 < cooldownUntil) {
            return;
        }
        if (DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L || EgoIntro.playing()) {
            return;
        }
        int n2 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n3 = EgoLightCombat.abs(DH23Access.ypos(c_03) - DH23Access.ypos(c_02));
        if (EgoLightCombat.abs(n2) > (bl2 ? 45 : 30) || n3 > (bl2 ? 48 : 36)) {
            return;
        }
        owner = c_02;
        air = bl2;
        light3Hit = false;
        face = n2 == 0 ? EgoChaseMotion.direction(c_02) : (n2 < 0 ? -1 : 1);
        EgoLightCombat.next(EgoAirHeavySelector.mapStart(c_02, bl2 ? 5 : 0), l2);
        EgoBlindnessTeleport.beginIfSelected(c_02, c_03, l2);
        EgoEnergyFlashCombat.beginIfSelected(c_02, c_03, l2);
        EgoGrabCombat.beginIfSelected(c_02, c_03, l2);
        EgoHakaiBall.beginIfSelected(c_02, c_03, l2);
    }

    private static void next(int n2, long l2) {
        if (EgoCombatSelector.endStandaloneLight(n2, l2)) {
            return;
        }
        move = n2 = EgoCombatSelector.mapLightStart(n2);
        moveStart = l2;
        currentFrame = 0;
        lastFinishedFrame = -1;
    }

    private static int total(int n2) {
        int n3 = 0;
        for (int i = 0; i < DURATIONS[n2].length; ++i) {
            n3 += DURATIONS[n2][i];
        }
        return n3;
    }

    private static void stop(long l2) {
        EgoHakaiFinish.reset();
        EgoHakaiBall.reset();
        EgoGrabCombat.reset();
        EgoBlindnessTeleport.reset();
        move = -1;
        owner = null;
        air = false;
        lastFinishedFrame = -1;
        cooldownUntil = l2;
        EgoEnergyFlashCombat.reset();
        EgoHeadImpact.reset();
    }

    private static boolean targetInHitArea(c_0 c_02, int n2, int n3) {
        if (c_02 == null || DH23Access.hp(c_02) <= 0L || owner == null) {
            return false;
        }
        int n4 = DH23Access.x(c_02) - DH23Access.x(owner);
        return EgoLightCombat.abs(n4) <= n2 && EgoLightCombat.abs(DH23Access.ypos(c_02) - DH23Access.ypos(owner)) <= n3 && n4 * face >= -8;
    }

    private static void hit(c_0 c_02, int n2) {
        int n3;
        if (c_02 == null) {
            return;
        }
        int n4 = move == 0 ? 3 : (move == 1 ? 2 : (move == 2 ? 7 : (move == 3 ? 7 : (move == 4 ? 2 : (n3 = move == 5 ? 1 : -1)))));
        if (n2 != n3) {
            return;
        }
        int n5 = move == 2 || move == 3 ? 72 : 47;
        if (!EgoLightCombat.targetInHitArea(c_02, n5, air ? 55 : 45)) {
            return;
        }
        try {
            long l2 = 1L;
            if (l2 <= 0L) {
                return;
            }
            DH23Access.damage(c_02, EgoIntroDamageMux.adjustOutgoingDamage(l2, -30402));
            if (move == 2) {
                light3Hit = true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2) {
        long l3;
        EgoStoneCombat.castTick(c_02, c_03, l2, move, moveStart);
        moveStart = EgoBlindnessTeleport.beforeTick(c_02, c_03, l2, moveStart);
        face = EgoBlindnessTeleport.faceForMove(face);
        moveStart = EgoEnergyFlashCombat.beforeTick(c_02, c_03, l2, move, moveStart);
        EgoBlindnessCombat.tick(c_02, c_03, l2, move, moveStart);
        long l4 = EgoAgachadoCombo.transition(c_02, c_03, l2, move, moveStart);
        if (l4 >= 0L) {
            move = 12;
            moveStart = l4;
            currentFrame = 0;
            lastFinishedFrame = -1;
        }
        EgoAgachadoCombo.tick(c_02, c_03, l2, move, moveStart);
        EgoGrabCombat.tick(c_02, c_03, l2, move, moveStart);
        EgoHeadImpact.tick(c_02, c_03, l2, move, moveStart);
        EgoHakaiBall.tick(c_02, c_03, l2, move, moveStart);
        EgoHakaiFinish.tick(c_02, c_03, l2);
        moveStart = EgoHakaiFinish.holdMoveStart(c_02, l2, moveStart);
        EgoAirHeavySelector.cancelIfFar(c_02, c_03);
        moveStart = EgoAbsorbCombat.adjustStart(c_02, move, moveStart, l2);
        if (move < 0 || c_02 != owner) {
            return false;
        }
        if (DH23Access.hp(c_02) <= 0L) {
            EgoLightCombat.reset();
            return false;
        }
        if (c_03 != null && DH23Access.hp(c_03) > 0L && !air && EgoLightCombat.abs(DH23Access.x(c_03) - DH23Access.x(c_02)) > EgoSpecialCombat.maxCombatDistance(move)) {
            EgoAirHeavySelector.onFinish(c_02, c_03, l2);
            EgoLightCombat.stop(l2);
            return false;
        }
        int n2 = (int)Math.max(0L, Math.min(12000L, l2 - moveStart));
        int n3 = 0;
        int n4 = COUNT[move] - 1;
        for (int i = 0; i < COUNT[move]; ++i) {
            if (n2 >= (n3 += DURATIONS[move][i]) && i > lastFinishedFrame) {
                EgoLightCombat.hit(c_03, i);
                EgoDragonLightHit.hit(c_02, c_03, face, i);
                EgoSpecialCombat.onFrameEnd(c_02, c_03, face, i, l2);
                EgoSparkingCombat.onFrameEnd(c_02, c_03, face, i, l2);
                EgoAgachadoCombo.onFrameEnd(c_02, c_03, face, i, l2);
                EgoBlindnessCombat.onFrameEnd(c_02, c_03, face, i, l2);
                EgoGrabCombat.onFrameEnd(c_02, c_03, face, i, l2);
                EgoHeadImpact.onFrameEnd(c_02, c_03, face, i, l2);
                EgoHakaiBall.onFrameEnd(c_02, c_03, face, i, l2);
                if (EgoGrabCombat.shouldAbort() | EgoHeadImpact.shouldAbort()) {
                    EgoLightCombat.reset();
                    return false;
                }
                lastFinishedFrame = i;
            }
            if (n2 >= n3) continue;
            n4 = i;
            break;
        }
        currentFrame = n4;
        face = EgoSpecialCombat.aimAtPlayer(c_02, c_03, face, currentFrame);
        face = EgoHeadImpact.faceForMove(EgoGrabCombat.faceForMove(face, move, currentFrame), move, currentFrame);
        face = EgoStoneCombat.faceForMove(EgoHakaiBall.faceForMove(face, move), move);
        EgoSpecialCombat.onBeamTick(c_02, c_03, face, currentFrame);
        if (n2 < EgoLightCombat.total(move)) {
            return true;
        }
        long l5 = moveStart + (long)EgoLightCombat.total(move);
        long l6 = l3 = l2 >= l5 && l2 - l5 <= 120L ? l5 : l2;
        if (EgoHeadImpact.isTestLight(move)) {
            EgoLightCombat.next(18, l3);
            EgoHeadImpact.beginIfSelected(c_02, c_03, l2);
            return true;
        }
        if (move == 0) {
            EgoLightCombat.next(1, l3);
            EgoHakaiBall.beginIfSelected(c_02, c_03, l2);
            EgoHeadImpact.beginIfSelected(c_02, c_03, l2);
            return true;
        }
        if (move == 0) {
            EgoLightCombat.next(1, l3);
        } else if (move == 1) {
            EgoLightCombat.next(2, l3);
        } else if (move == 2) {
            EgoLightCombat.next(light3Hit ? 3 : 4, l3);
        } else if (move == 3) {
            EgoLightCombat.next(4, l3);
        } else {
            boolean bl2 = !air && EgoCombatSelector.skipAutomaticMedium(c_02, c_03, l3);
            EgoAirHeavySelector.onFinish(c_02, c_03, l2);
            EgoLightCombat.stop(l2);
            return bl2;
        }
        return true;
    }

    private static Image load(int n2, int n3) {
        if (IMAGES[n2] == null) {
            EgoLightCombat.IMAGES[n2] = new Image[COUNT[n2]];
        }
        if (IMAGES[n2][n3] == null) {
            try {
                String string = n3 < 10 ? "00" + n3 : (n3 < 100 ? "0" + n3 : "" + n3);
                EgoLightCombat.IMAGES[n2][n3] = Image.createImage((String)("/x1/ego_light/" + NAMES[n2] + "_" + string + ".png"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return IMAGES[n2][n3];
    }

    public static synchronized boolean render(c_0 c_02, q_0 q_02) {
        if (EgoHakaiFinish.render(c_02, q_02)) {
            return true;
        }
        if (EgoEnergyFlashCombat.render(c_02, q_02)) {
            return true;
        }
        if (EgoBlindnessTeleport.render(c_02, q_02)) {
            return true;
        }
        if (c_02 != owner || move < 0 || q_02 == null) {
            return false;
        }
        int n2 = currentFrame;
        if (n2 < 0 || n2 >= COUNT[move]) {
            n2 = 0;
        }
        Image image = EgoLightCombat.load(move, n2);
        if (image != null) {
            try {
                int n3 = image.getWidth();
                int n4 = image.getHeight();
                int n5 = PIVOT_X[move][n2];
                int n6 = PIVOT_Y[move][n2];
                int n7 = face < 0 ? n3 - n5 : n5;
                q_02.a(image, 0, 0, n3, n4, face < 0 ? 2 : 0, DH23Access.x(c_02) - n7, DH23Access.ypos(c_02) - n6, 20);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        EgoHakaiBall.paintOrb(q_02);
        return true;
    }

    static {
        String[] stringArray = new String[17];
        stringArray[0] = "Attack_Light_1";
        stringArray[1] = "Attack_Light_2";
        stringArray[2] = "Attack_Light_3";
        stringArray[3] = "Attack_Light_3_Acertou";
        stringArray[4] = "Attack_Light_Agachado";
        stringArray[5] = "Attack_Light_Aereo";
        stringArray[6] = "Dragon_Rush_Pt2";
        stringArray[7] = "Dragon_Rush_Pt3";
        stringArray[8] = "Attack_Heavy_Aereo";
        stringArray[9] = "CarregandoKi";
        NAMES = stringArray;
        int[] nArray = new int[17];
        nArray[0] = 6;
        nArray[1] = 5;
        nArray[2] = 10;
        nArray[3] = 13;
        nArray[4] = 4;
        nArray[5] = 6;
        nArray[6] = 7;
        nArray[7] = 4;
        nArray[8] = 8;
        nArray[9] = 36;
        COUNT = nArray;
        int[][] nArrayArray = new int[17][];
        nArrayArray[0] = new int[]{17, 17, 16, 16, 10, 11};
        nArrayArray[1] = new int[]{16, 17, 16, 11, 11};
        nArrayArray[2] = new int[]{13, 13, 13, 13, 13, 13, 13, 13, 13, 13};
        nArrayArray[3] = new int[]{13, 16, 10, 13, 13, 13, 13, 13, 13, 13, 13, 11, 11};
        nArrayArray[4] = new int[]{11, 8, 8, 8};
        nArrayArray[5] = new int[]{5, 16, 16, 16, 14, 11};
        nArrayArray[6] = new int[]{16, 6, 17, 18, 16, 16, 14};
        nArrayArray[7] = new int[]{27, 19, 20, 15};
        nArrayArray[8] = new int[]{12, 11, 16, 13, 13, 17, 19, 12};
        nArrayArray[9] = new int[]{16, 20, 33, 55, 56, 38, 48, 55, 56, 38, 48, 55, 56, 38, 48, 55, 56, 38, 48, 55, 56, 38, 48, 55, 56, 38, 48, 55, 56, 38, 48, 55, 56, 55, 57, 13};
        PIVOT_X = nArrayArray;
        int[][] nArrayArray2 = new int[17][];
        nArrayArray2[0] = new int[]{44, 44, 46, 47, 46, 47};
        nArrayArray2[1] = new int[]{44, 46, 46, 48, 47};
        nArrayArray2[2] = new int[]{47, 47, 47, 47, 47, 47, 47, 47, 47, 47};
        nArrayArray2[3] = new int[]{46, 46, 50, 47, 61, 73, 85, 87, 100, 103, 86, 49, 45};
        nArrayArray2[4] = new int[]{40, 41, 41, 42};
        nArrayArray2[5] = new int[]{46, 45, 45, 45, 47, 45};
        nArrayArray2[6] = new int[]{46, 47, 47, 46, 42, 43, 38};
        nArrayArray2[7] = new int[]{36, 45, 42, 47};
        nArrayArray2[8] = new int[]{47, 46, 44, 42, 36, 35, 35, 43};
        nArrayArray2[9] = new int[]{48, 50, 52, 88, 86, 89, 88, 88, 86, 89, 88, 88, 86, 89, 88, 88, 86, 89, 88, 88, 86, 89, 88, 88, 86, 89, 88, 88, 86, 89, 88, 88, 86, 81, 82, 47};
        PIVOT_Y = nArrayArray2;
        int[][] nArrayArray3 = new int[17][];
        nArrayArray3[0] = new int[]{59, 59, 59, 59, 59, 59};
        nArrayArray3[1] = new int[]{125, 62, 125, 62, 62};
        nArrayArray3[2] = new int[]{50, 50, 50, 50, 50, 50, 50, 50, 50, 50};
        nArrayArray3[3] = new int[]{56, 56, 56, 56, 56, 56, 56, 56, 56, 56, 56, 56, 56};
        nArrayArray3[4] = new int[]{59, 59, 59, 59};
        nArrayArray3[5] = new int[]{59, 59, 59, 29, 59, 59};
        nArrayArray3[6] = new int[]{59, 59, 59, 59, 59, 59, 59};
        nArrayArray3[7] = new int[]{118, 294, 59, 59};
        nArrayArray3[8] = new int[]{59, 59, 59, 59, 59, 59, 59, 59};
        nArrayArray3[9] = new int[]{77, 77, 77, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 100, 100, 100};
        DURATIONS = nArrayArray3;
        IMAGES = new Image[17][];
        move = -1;
        lastFinishedFrame = -1;
        face = 1;
        EgoSpecialCombat.extendFrames(COUNT, PIVOT_X, PIVOT_Y, DURATIONS);
        EgoSparkingCombat.addSlot(NAMES, COUNT, PIVOT_X, PIVOT_Y, DURATIONS);
        EgoAbsorbCombat.addSlot(NAMES, COUNT, PIVOT_X, PIVOT_Y, DURATIONS);
        EgoAgachadoCombo.addSlot(NAMES, COUNT, PIVOT_X, PIVOT_Y, DURATIONS);
        EgoBlindnessCombat.addSlot(NAMES, COUNT, PIVOT_X, PIVOT_Y, DURATIONS);
        EgoEnergyFlashCombat.addSlot(NAMES, COUNT, PIVOT_X, PIVOT_Y, DURATIONS);
        EgoGrabCombat.addSlot(NAMES, COUNT, PIVOT_X, PIVOT_Y, DURATIONS);
        EgoHakaiBall.addSlot(NAMES, COUNT, PIVOT_X, PIVOT_Y, DURATIONS);
        NAMES = EgoHeadImpact.expandNames(EgoHakaiFinish.expandNames(NAMES));
        COUNT = EgoHeadImpact.expandCounts(EgoHakaiFinish.expandCounts(COUNT));
        PIVOT_X = EgoHeadImpact.expandInts(EgoHakaiFinish.expandInts(PIVOT_X));
        PIVOT_Y = EgoHeadImpact.expandInts(EgoHakaiFinish.expandInts(PIVOT_Y));
        DURATIONS = EgoHeadImpact.expandInts(EgoHakaiFinish.expandInts(DURATIONS));
        IMAGES = EgoHeadImpact.expandImages(EgoHakaiFinish.expandImages(IMAGES));
        EgoHakaiFinish.addSlot(NAMES, COUNT, PIVOT_X, PIVOT_Y, DURATIONS);
        EgoHeadImpact.addSlot(NAMES, COUNT, PIVOT_X, PIVOT_Y, DURATIONS);
    }
}

