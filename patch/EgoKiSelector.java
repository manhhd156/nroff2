/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.DH23Access;
import patch.EgoAbsorbCombat;
import patch.EgoLightCombat;
import patch.EgoStoneCombat;

public final class EgoKiSelector {
    private static final int GRAB_AFTER_LIGHTS = 21;
    private static final int CHARGE_AFTER_LIGHTS = 15;
    private static final int HAKAI_FINISH = 0;
    private static final int GRAB = 1;
    private static final int ENERGY = 2;
    private static final int ABSORB = 3;
    private static final int BLINDNESS = 4;
    private static final int CHARGE = 5;
    private static final int[] THRESHOLDS = new int[]{28, 21, 30, 20, 25, 15};
    private static final int[] MOVES = new int[]{17, 15, 14, 11, 13, -1};
    private static final int[] dueAt = new int[]{-1, -1, -1, -1, -1, -1};
    private static final int[] chargeBag = new int[]{9, 10, 12, 16};
    private static c_0 owner;
    private static int lightCount;
    private static int grabLightCount;
    private static int absorbLightCount;
    private static int blindnessLightCount;
    private static int energyLightCount;
    private static int hakaiLightCount;
    private static int nextHakaiAt;
    private static int nextChargeAt;
    private static int lightOrdinal;
    private static int chargeBagIndex;

    private EgoKiSelector() {
    }

    private static void shuffleChargeBag() {
        for (int i = chargeBag.length - 1; i > 0; --i) {
            int n2 = DH23Access.random(i + 1);
            int n3 = chargeBag[i];
            EgoKiSelector.chargeBag[i] = chargeBag[n2];
            EgoKiSelector.chargeBag[n2] = n3;
        }
    }

    private static void ownerCheck(c_0 c_02) {
        if (owner == c_02) {
            return;
        }
        owner = c_02;
        lightCount = 0;
        grabLightCount = 0;
        absorbLightCount = 0;
        blindnessLightCount = 0;
        energyLightCount = 0;
        hakaiLightCount = 0;
        nextHakaiAt = 28;
        nextChargeAt = 15;
        lightOrdinal = 0;
        chargeBagIndex = 0;
        for (int i = 0; i < dueAt.length; ++i) {
            EgoKiSelector.dueAt[i] = -1;
        }
        EgoKiSelector.shuffleChargeBag();
    }

    private static void latchDue() {
        int[] nArray = new int[]{hakaiLightCount, grabLightCount, energyLightCount, absorbLightCount, blindnessLightCount, lightCount};
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] < THRESHOLDS[i] || dueAt[i] >= 0) continue;
            EgoKiSelector.dueAt[i] = lightOrdinal;
        }
    }

    private static void consume(int n2) {
        EgoKiSelector.dueAt[n2] = -1;
        switch (n2) {
            case 0: {
                hakaiLightCount = 0;
                nextHakaiAt = 28;
                break;
            }
            case 1: {
                grabLightCount = 0;
                break;
            }
            case 2: {
                energyLightCount = 0;
                break;
            }
            case 3: {
                absorbLightCount = 0;
                break;
            }
            case 4: {
                blindnessLightCount = 0;
                break;
            }
            case 5: {
                lightCount = 0;
                nextChargeAt = 15;
                if (++chargeBagIndex != chargeBag.length) break;
                chargeBagIndex = 0;
                EgoKiSelector.shuffleChargeBag();
                break;
            }
        }
    }

    public static synchronized int maybeCharge(c_0 c_02, int n2) {
        EgoKiSelector.ownerCheck(c_02);
        int n3 = -1;
        int n4 = Integer.MAX_VALUE;
        for (int i = 0; i < dueAt.length; ++i) {
            if (dueAt[i] < 0 || dueAt[i] >= n4) continue;
            n4 = dueAt[i];
            n3 = i;
        }
        if (n3 < 0) {
            return n2;
        }
        return n3 == 5 ? chargeBag[chargeBagIndex] : MOVES[n3];
    }

    public static synchronized int onStarted(c_0 c_02, int n2) {
        EgoStoneCombat.onMoveStarted(c_02);
        EgoKiSelector.ownerCheck(c_02);
        int n3 = EgoLightCombat.currentMoveForTest();
        switch (n3) {
            case 30: {
                return n2 - 1;
            }
            case 17: {
                EgoKiSelector.consume(0);
                return n2 - 1;
            }
            case 15: {
                EgoKiSelector.consume(1);
                return n2 - 1;
            }
            case 14: {
                EgoKiSelector.consume(2);
                return n2 - 1;
            }
            case 11: {
                EgoKiSelector.consume(3);
                EgoAbsorbCombat.begin(c_02);
                return n2 - 1;
            }
            case 13: {
                EgoKiSelector.consume(4);
                return n2 - 1;
            }
            case 9: 
            case 10: 
            case 12: 
            case 16: {
                EgoKiSelector.consume(5);
                return n2 - 1;
            }
            case 0: 
            case 1: 
            case 2: 
            case 6: 
            case 7: {
                ++lightOrdinal;
                ++lightCount;
                ++grabLightCount;
                ++absorbLightCount;
                ++blindnessLightCount;
                ++energyLightCount;
                ++hakaiLightCount;
                EgoKiSelector.latchDue();
                return n2;
            }
        }
        return n2;
    }

    public static synchronized int countedLightsForTest() {
        return lightCount;
    }

    public static synchronized int countedGrabLightsForTest() {
        return grabLightCount;
    }

    public static synchronized int countedAbsorbLightsForTest() {
        return absorbLightCount;
    }

    public static synchronized int countedBlindnessLightsForTest() {
        return blindnessLightCount;
    }

    public static synchronized int nextAtForTest() {
        return nextChargeAt;
    }

    public static synchronized int countedHakaiLightsForTest() {
        return hakaiLightCount;
    }

    static {
        nextHakaiAt = 28;
        nextChargeAt = 15;
    }
}

