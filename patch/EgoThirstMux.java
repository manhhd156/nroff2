/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import java.util.Random;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.EgoBlindnessCombat;
import patch.EgoHakaiUltimate;
import patch.EgoLightCombat;
import patch.EgoThirstBaixoLeve;
import patch.EgoThirstBaixoMedio;
import patch.EgoThirstFinisher;
import patch.EgoThirstFrenteLeve;
import patch.EgoThirstLeve;
import patch.EgoThirstMedio;
import patch.EgoThirstPesada;
import patch.EgoThirstSpecial;
import patch.EgoUltimateFinishing;

public final class EgoThirstMux {
    private static final boolean HAKAI_TEST_AFTER_ONE_LIGHT = true;
    private static final Random RANDOM = new Random();
    private static int sharedStartMs;
    private static int stoneDetonationMs;
    private static int selectedBranch;
    private static boolean waitingToBranch;
    private static c_0 branchOwner;
    private static c_0 stoneOwner;
    private static boolean stoneDetonating;
    private static boolean stoneFinished;
    private static boolean thirstPrepared;
    private static long lastBlindnessHit;
    private static c_0 hakaiTestOwner;
    private static boolean hakaiTestLightSeen;
    private static boolean hakaiTestUsed;
    private static Field moveField;
    private static Field moveStartField;
    private static Field currentFrameField;
    private static Field finishedFrameField;
    private static int hakaiTestLightCount;

    private EgoThirstMux() {
    }

    public static String[] expandNames(String[] stringArray) {
        return EgoUltimateFinishing.expandNames(EgoHakaiUltimate.expandNames(EgoThirstFinisher.expandNames(EgoThirstSpecial.expandNames(EgoThirstPesada.expandNames(EgoThirstBaixoMedio.expandNames(EgoThirstMedio.expandNames(EgoThirstFrenteLeve.expandNames(EgoThirstBaixoLeve.expandNames(EgoThirstLeve.expandNames(stringArray))))))))));
    }

    public static int[] expandCounts(int[] nArray) {
        return EgoUltimateFinishing.expandCounts(EgoHakaiUltimate.expandCounts(EgoThirstFinisher.expandCounts(EgoThirstSpecial.expandCounts(EgoThirstPesada.expandCounts(EgoThirstBaixoMedio.expandCounts(EgoThirstMedio.expandCounts(EgoThirstFrenteLeve.expandCounts(EgoThirstBaixoLeve.expandCounts(EgoThirstLeve.expandCounts(nArray))))))))));
    }

    public static int[][] expandInts(int[][] nArray) {
        return EgoUltimateFinishing.expandInts(EgoHakaiUltimate.expandInts(EgoThirstFinisher.expandInts(EgoThirstSpecial.expandInts(EgoThirstPesada.expandInts(EgoThirstBaixoMedio.expandInts(EgoThirstMedio.expandInts(EgoThirstFrenteLeve.expandInts(EgoThirstBaixoLeve.expandInts(EgoThirstLeve.expandInts(nArray))))))))));
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        return EgoUltimateFinishing.expandImages(EgoHakaiUltimate.expandImages(EgoThirstFinisher.expandImages(EgoThirstSpecial.expandImages(EgoThirstPesada.expandImages(EgoThirstBaixoMedio.expandImages(EgoThirstMedio.expandImages(EgoThirstFrenteLeve.expandImages(EgoThirstBaixoLeve.expandImages(EgoThirstLeve.expandImages(imageArray))))))))));
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        int n2;
        EgoThirstLeve.addSlot(stringArray, nArray, nArray2, nArray3, nArray4);
        EgoThirstBaixoLeve.addSlot(stringArray, nArray, nArray2, nArray3, nArray4);
        EgoThirstFrenteLeve.addSlot(stringArray, nArray, nArray2, nArray3, nArray4);
        EgoThirstMedio.addSlot(stringArray, nArray, nArray2, nArray3, nArray4);
        EgoThirstBaixoMedio.addSlot(stringArray, nArray, nArray2, nArray3, nArray4);
        EgoThirstPesada.addSlot(stringArray, nArray, nArray2, nArray3, nArray4);
        EgoThirstSpecial.addSlot(stringArray, nArray, nArray2, nArray3, nArray4);
        EgoThirstFinisher.addSlot(stringArray, nArray, nArray2, nArray3, nArray4);
        EgoHakaiUltimate.addSlot(stringArray, nArray, nArray2, nArray3, nArray4);
        sharedStartMs = 0;
        for (n2 = 0; n2 < 33 && n2 < nArray4[21].length; ++n2) {
            sharedStartMs += nArray4[21][n2];
        }
        stoneDetonationMs = 0;
        if (nArray4.length > 20 && nArray4[20] != null) {
            for (n2 = 0; n2 < nArray4[20].length; ++n2) {
                stoneDetonationMs += nArray4[20][n2];
            }
        }
        EgoUltimateFinishing.addSlot(stringArray, nArray, nArray2, nArray3, nArray4);
    }

    public static synchronized int maybeChoose(int n2) {
        if (hakaiTestLightSeen && !hakaiTestUsed && hakaiTestOwner != null && DH23Access.hp(hakaiTestOwner) > 0L && n2 != 19 && n2 != 20) {
            return EgoUltimateFinishing.maybeChoose(29);
        }
        if (n2 != 13 && n2 != 19 && n2 != 20 && stoneOwner != null && EgoHakaiUltimate.pendingFor(stoneOwner, System.currentTimeMillis())) {
            return EgoUltimateFinishing.maybeChoose(29);
        }
        if (n2 != 19 && n2 != 20 && stoneFinished && stoneOwner != null && DH23Access.hp(stoneOwner) > 0L) {
            if (!thirstPrepared) {
                selectedBranch = RANDOM.nextInt(100) < 20 ? 29 : 22 + RANDOM.nextInt(7);
                thirstPrepared = true;
            }
            return EgoUltimateFinishing.maybeChoose(21);
        }
        return EgoUltimateFinishing.maybeChoose(n2);
    }

    public static synchronized void onStarted(c_0 c_02) {
        int n2 = EgoLightCombat.currentMoveForTest();
        EgoThirstMux.trackLightForHakaiTest(c_02, n2);
        if (n2 == 29) {
            if (true) {
                hakaiTestUsed = true;
                hakaiTestLightCount = 0;
                hakaiTestLightSeen = false;
                hakaiTestUsed = false;
            }
        }
        if (c_02 != stoneOwner) {
            stoneOwner = c_02;
            stoneDetonating = false;
            stoneFinished = false;
            thirstPrepared = false;
        }
        if (n2 == 19) {
            stoneDetonating = false;
            stoneFinished = false;
            thirstPrepared = false;
        } else if (n2 == 20) {
            stoneDetonating = true;
            stoneFinished = false;
            thirstPrepared = false;
        } else if (n2 == 21 && thirstPrepared) {
            stoneDetonating = false;
            stoneFinished = false;
            thirstPrepared = false;
        }
        waitingToBranch = c_02 != null && n2 == 21 && selectedBranch != 21;
        c_0 c_03 = branchOwner = waitingToBranch ? c_02 : null;
        if (!waitingToBranch) {
            selectedBranch = 21;
        }
        EgoThirstLeve.onStarted(c_02);
        EgoThirstBaixoLeve.onStarted(c_02);
        EgoThirstFrenteLeve.onStarted(c_02);
        EgoThirstMedio.onStarted(c_02);
        EgoThirstBaixoMedio.onStarted(c_02);
        EgoThirstPesada.onStarted(c_02);
        EgoThirstSpecial.onStarted(c_02);
        EgoThirstFinisher.onStarted(c_02);
        EgoHakaiUltimate.onStarted(c_02);
        EgoUltimateFinishing.onStarted(c_02);
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        long l4 = EgoBlindnessCombat.hitAtForTest();
        if (c_02 != stoneOwner) {
            lastBlindnessHit = l4;
        }
        if (l4 > 0L && l4 != lastBlindnessHit && c_02 != null && c_03 != null) {
            lastBlindnessHit = l4;
            if (RANDOM.nextInt(100) < 20) {
                EgoHakaiUltimate.reserveBlindness(c_02, c_03, l2);
            }
        }
        EgoHakaiUltimate.tick(c_02, c_03, l2, n2, l3);
        if (n2 == 20 && stoneDetonating && stoneOwner == c_02 && stoneDetonationMs > 0 && l2 - l3 >= (long)stoneDetonationMs) {
            stoneFinished = true;
        }
        if (waitingToBranch) {
            if (c_02 == null || c_02 != branchOwner || n2 != 21) {
                waitingToBranch = false;
                branchOwner = null;
            } else if (sharedStartMs > 0 && l2 - l3 >= (long)sharedStartMs) {
                waitingToBranch = false;
                branchOwner = null;
                int n3 = selectedBranch;
                selectedBranch = 21;
                if (EgoThirstMux.switchToBranch(c_02, l2, n3)) {
                    EgoThirstMux.dispatch(c_02, c_03, l2, n3, l2);
                    EgoUltimateFinishing.tick(c_02, c_03, l2, n2, l3);
                    return;
                }
            }
        }
        EgoThirstLeve.tick(c_02, c_03, l2, n2, l3);
        if (n2 >= 22 && n2 <= 29) {
            EgoThirstMux.dispatch(c_02, c_03, l2, n2, l3);
        }
        EgoUltimateFinishing.tick(c_02, c_03, l2, n2, l3);
    }

    private static void dispatch(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        switch (n2) {
            case 22: {
                EgoThirstBaixoLeve.tick(c_02, c_03, l2, n2, l3);
                break;
            }
            case 23: {
                EgoThirstFrenteLeve.tick(c_02, c_03, l2, n2, l3);
                break;
            }
            case 24: {
                EgoThirstMedio.tick(c_02, c_03, l2, n2, l3);
                break;
            }
            case 25: {
                EgoThirstBaixoMedio.tick(c_02, c_03, l2, n2, l3);
                break;
            }
            case 26: {
                EgoThirstPesada.tick(c_02, c_03, l2, n2, l3);
                break;
            }
            case 27: {
                EgoThirstSpecial.tick(c_02, c_03, l2, n2, l3);
                break;
            }
            case 28: {
                EgoThirstFinisher.tick(c_02, c_03, l2, n2, l3);
                break;
            }
            case 29: {
                break;
            }
        }
    }

    private static boolean switchToBranch(c_0 c_02, long l2, int n2) {
        if (moveField == null) {
            Class<EgoLightCombat> clazz = EgoLightCombat.class;
            moveField = clazz.getDeclaredField("move");
            moveStartField = clazz.getDeclaredField("moveStart");
            currentFrameField = clazz.getDeclaredField("currentFrame");
            finishedFrameField = clazz.getDeclaredField("lastFinishedFrame");
            moveField.setAccessible(true);
            moveStartField.setAccessible(true);
            currentFrameField.setAccessible(true);
            finishedFrameField.setAccessible(true);
        }
        if (moveField.getInt(null) != 21) {
            return false;
        }
        long l3 = moveStartField.getLong(null);
        int n3 = currentFrameField.getInt(null);
        int n4 = finishedFrameField.getInt(null);
        try {
            moveField.setInt(null, n2);
            moveStartField.setLong(null, l2);
            currentFrameField.setInt(null, 0);
            finishedFrameField.setInt(null, -1);
            switch (n2) {
                case 22: {
                    EgoThirstBaixoLeve.onStarted(c_02);
                    break;
                }
                case 23: {
                    EgoThirstFrenteLeve.onStarted(c_02);
                    break;
                }
                case 24: {
                    EgoThirstMedio.onStarted(c_02);
                    break;
                }
                case 25: {
                    EgoThirstBaixoMedio.onStarted(c_02);
                    break;
                }
                case 26: {
                    EgoThirstPesada.onStarted(c_02);
                    break;
                }
                case 27: {
                    EgoThirstSpecial.onStarted(c_02);
                    break;
                }
                case 28: {
                    EgoThirstFinisher.onStarted(c_02);
                    break;
                }
                case 29: {
                    if (true) {
                        hakaiTestUsed = true;
                        hakaiTestLightCount = 0;
                        hakaiTestLightSeen = false;
                        hakaiTestUsed = false;
                    }
                    EgoHakaiUltimate.onStarted(c_02);
                    break;
                }
                default: {
                    return false;
                }
            }
            return true;
        }
        catch (Throwable throwable) {
            try {
                moveField.setInt(null, 21);
                moveStartField.setLong(null, l3);
                currentFrameField.setInt(null, n3);
                finishedFrameField.setInt(null, n4);
                return false;
            }
            catch (Throwable throwable2) {
                return false;
            }
        }
    }

    public static synchronized int faceForMove(int n2, int n3) {
        n2 = EgoThirstLeve.faceForMove(n2, n3);
        n2 = EgoThirstBaixoLeve.faceForMove(n2, n3);
        n2 = EgoThirstFrenteLeve.faceForMove(n2, n3);
        n2 = EgoThirstMedio.faceForMove(n2, n3);
        n2 = EgoThirstBaixoMedio.faceForMove(n2, n3);
        n2 = EgoThirstPesada.faceForMove(n2, n3);
        n2 = EgoThirstSpecial.faceForMove(n2, n3);
        return EgoUltimateFinishing.faceForMove(EgoHakaiUltimate.faceForMove(EgoThirstFinisher.faceForMove(n2, n3), n3), n3);
    }

    private static void trackLightForHakaiTest(c_0 c_02, int n2) {
        if (c_02 == null) {
            return;
        }
        if (hakaiTestOwner != c_02) {
            hakaiTestOwner = c_02;
            hakaiTestLightSeen = false;
            hakaiTestUsed = false;
            hakaiTestLightCount = 0;
        }
        if (!(hakaiTestUsed || n2 != 0 && n2 != 1 && n2 != 2 && n2 != 6 && n2 != 7)) {
            hakaiTestLightSeen = Math.min(++hakaiTestLightCount / 35, 1);
        }
    }

    static {
        selectedBranch = 21;
        lastBlindnessHit = -1L;
    }
}

