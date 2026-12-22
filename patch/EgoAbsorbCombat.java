/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.DH23Access;
import patch.EgoLightCombat;
import patch.GokuMuiCardBonus;

public final class EgoAbsorbCombat {
    private static final int ABSORB_SLOT = 11;
    private static final int PT1 = 3;
    private static final int PT2 = 3;
    private static final int IMPACT = 51;
    private static final int FINAL = 3;
    private static final int IMPACT_START = 6;
    private static final int FINAL_START = 57;
    private static final int TOTAL = 60;
    private static final int BEFORE_FINAL_MS = 3378;
    private static c_0 owner;
    private static int hits;
    private static boolean finishRequested;

    private EgoAbsorbCombat() {
    }

    public static synchronized void begin(c_0 c_02) {
        owner = c_02;
        hits = 0;
        finishRequested = false;
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        int n2;
        if (stringArray.length < 12 || nArray.length < 12 || nArray2.length < 12 || nArray3.length < 12 || nArray4.length < 12 || !"Sparking".equals(stringArray[10]) || nArray[10] != 8) {
            throw new IllegalStateException("Unexpected Ego r113 animation layout");
        }
        int[] nArray5 = new int[60];
        int[] nArray6 = new int[60];
        int[] nArray7 = new int[60];
        int[] nArray8 = new int[]{13, 13, 15};
        int[] nArray9 = new int[]{47, 48, 48};
        int[] nArray10 = new int[]{15, 15, 15};
        int[] nArray11 = new int[]{48, 48, 48};
        int[] nArray12 = new int[]{16, 17, 18, 21, 15};
        int[] nArray13 = new int[]{49, 51, 56, 57, 48};
        int[] nArray14 = new int[]{15, 13, 13};
        int[] nArray15 = new int[]{48, 48, 47};
        for (n2 = 0; n2 < 3; ++n2) {
            nArray5[n2] = nArray8[n2];
            nArray6[n2] = nArray9[n2];
            nArray7[n2] = 59;
        }
        for (n2 = 0; n2 < 3; ++n2) {
            nArray5[3 + n2] = nArray10[n2];
            nArray6[3 + n2] = nArray11[n2];
            nArray7[3 + n2] = 67;
        }
        for (n2 = 0; n2 < 51; ++n2) {
            nArray5[6 + n2] = nArray12[n2 % 5];
            nArray6[6 + n2] = nArray13[n2 % 5];
            nArray7[6 + n2] = n2 == 50 ? 50 : 59;
        }
        for (n2 = 0; n2 < 3; ++n2) {
            nArray5[57 + n2] = nArray14[n2];
            nArray6[57 + n2] = nArray15[n2];
            nArray7[57 + n2] = 67;
        }
        stringArray[11] = "AbsorbDamage";
        nArray[11] = 60;
        nArray2[11] = nArray5;
        nArray3[11] = nArray6;
        nArray4[11] = nArray7;
    }

    public static boolean absorbOrDodge(c_0 c_02, long l2, long l3) {
        if (EgoAbsorbCombat.absorbIncoming(c_02, l2, l3)) {
            return true;
        }
        return GokuMuiCardBonus.dodgeIncoming(c_02, l2, l3);
    }

    public static synchronized boolean absorbIncoming(c_0 c_02, long l2, long l3) {
        long l4;
        long l5;
        if (c_02 == null || c_02 != owner || hits >= 5 || EgoLightCombat.currentMoveForTest() != 11) {
            return false;
        }
        int n2 = EgoLightCombat.currentFrameForTest();
        if (n2 < 6 || n2 >= 57) {
            return false;
        }
        long l6 = l5 = l2 > 0L ? l2 : l3;
        if (l5 <= 0L) {
            return false;
        }
        long l7 = DH23Access.hp(c_02);
        if (l7 < (l4 = DH23Access.maxHp(c_02))) {
            long l8 = l4 - l7;
            long l9 = l5 < l8 ? l5 : l8;
            DH23Access.setHp(c_02, l7 + l9);
        }
        if (++hits >= 5) {
            finishRequested = true;
        }
        return true;
    }

    public static synchronized long adjustStart(c_0 c_02, int n2, long l2, long l3) {
        if (n2 != 11 || owner != c_02 || !finishRequested) {
            return l2;
        }
        finishRequested = false;
        return l3 - 3378L;
    }

    public static synchronized int absorbedHitsForTest() {
        return hits;
    }

    public static int finalStartsAtForTest() {
        return 57;
    }

    public static int impactStartsAtForTest() {
        return 6;
    }

    public static int impactDurationForTest() {
        return 3000;
    }
}

