/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.h_0;
import a.a.w_0;
import patch.GoldenCrystalBridge;
import patch.GreenDragonItems;
import patch.ModeState;

public final class GreenDragonSlot {
    private GreenDragonSlot() {
    }

    public static String validateStarSlotEnhancement(H h, int[] nArray) {
        String string = GreenDragonSlot.validateGreenRestriction(h, nArray);
        if (string != null) {
            return string;
        }
        return ModeState.validateStarSlotEnhancement(h, nArray);
    }

    private static String validateGreenRestriction(H h, int[] nArray) {
        if (ModeState.get() != 500 || h == null || h.e == null || nArray == null || nArray.length != 2) {
            return null;
        }
        w_0 w_02 = GreenDragonSlot.at(h, nArray[0]);
        w_0 w_03 = GreenDragonSlot.at(h, nArray[1]);
        if (w_02 == null || w_03 == null) {
            return null;
        }
        w_0 w_04 = null;
        w_0 w_05 = null;
        if (w_02.L(107) > 0) {
            w_04 = w_02;
            w_05 = w_03;
        }
        if (w_03.L(107) > 0) {
            if (w_04 != null && w_04 != w_03) {
                return null;
            }
            w_04 = w_03;
            w_05 = w_02;
        }
        if (w_04 == null || w_05 == null) {
            return null;
        }
        int n2 = w_04.L(102);
        if (n2 < 0 || n2 >= 10) {
            return null;
        }
        int n3 = n2 + 1;
        boolean bl2 = GreenDragonItems.isGreenBallId(w_05.cG);
        if (n3 == 10 && !bl2) {
            return "O sao pha le thu 10 chi ep duoc Ngoc rong xanh.";
        }
        if (n3 != 10 && bl2) {
            return "Ngoc rong xanh chi co the ep vao o sao pha le thu 10.";
        }
        if (n3 == 10) {
            int n4;
            int n5 = n4 = w_04.cE.length < w_04.cF.length ? w_04.cE.length : w_04.cF.length;
            if (w_04.xk >= n4) {
                return "Trang bi da day dong chi so, khong the luu rieng Sao pha le thu 10.";
            }
        }
        return null;
    }

    public static int optionIdForCombine(w_0 w_02) {
        if (w_02 != null && GreenDragonItems.isGreenBallId(w_02.cG)) {
            return GreenDragonItems.optionIdForItem(w_02.cG);
        }
        return GoldenCrystalBridge.optionIdForCombine(w_02);
    }

    public static int previewValueForCombine(w_0 w_02) {
        if (w_02 != null && GreenDragonItems.isGreenBallId(w_02.cG)) {
            return GreenDragonItems.minValueForItem(w_02.cG);
        }
        return GoldenCrystalBridge.previewValueForCombine(w_02);
    }

    public static int rollValueForCombine(w_0 w_02) {
        if (w_02 != null && GreenDragonItems.isGreenBallId(w_02.cG)) {
            int n2 = GreenDragonItems.minValueForItem(w_02.cG);
            int n3 = GreenDragonItems.maxValueForItem(w_02.cG);
            int n4 = n3 - n2 + 1;
            return n2 + (n4 > 1 ? h_0.w(n4) : 0);
        }
        return GoldenCrystalBridge.rollValueForCombine(w_02);
    }

    private static w_0 at(H h, int n2) {
        if (h == null || h.e == null || n2 < 0 || n2 >= h.e.length) {
            return null;
        }
        return h.e[n2];
    }
}

