/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.w_0;
import patch.PiccoloSetBonus;

public final class GreenDragonItems {
    public static final int BALL_1 = 2074;
    public static final int BALL_2 = 2075;
    public static final int BALL_3 = 2076;
    public static final int BALL_4 = 2077;
    public static final int BALL_5 = 2078;
    public static final int BALL_6 = 2079;
    public static final int BALL_7 = 2080;
    public static final int BOX = 2081;
    public static final int FINAL_DAMAGE_OPTION = 276;

    private GreenDragonItems() {
    }

    public static boolean isGreenBallId(int n2) {
        return n2 >= 2074 && n2 <= 2080;
    }

    public static int optionIdForItem(int n2) {
        switch (n2) {
            case 2074: {
                return 276;
            }
            case 2075: {
                return 50;
            }
            case 2076: {
                return 77;
            }
            case 2077: {
                return 103;
            }
            case 2078: {
                return 14;
            }
            case 2079: {
                return 94;
            }
            case 2080: {
                return 266;
            }
        }
        return -1;
    }

    public static int minValueForItem(int n2) {
        switch (n2) {
            case 2074: {
                return 1;
            }
            case 2075: {
                return 3;
            }
            case 2076: {
                return 5;
            }
            case 2077: {
                return 15;
            }
            case 2078: {
                return 1;
            }
            case 2079: {
                return 3;
            }
            case 2080: {
                return 5;
            }
        }
        return 0;
    }

    public static int maxValueForItem(int n2) {
        switch (n2) {
            case 2074: {
                return 3;
            }
            case 2075: {
                return 10;
            }
            case 2076: {
                return 20;
            }
            case 2077: {
                return 20;
            }
            case 2078: {
                return 5;
            }
            case 2079: {
                return 10;
            }
            case 2080: {
                return 10;
            }
        }
        return 0;
    }

    public static void ensureItemOptions(Object object) {
        PiccoloSetBonus.ensureItemOptions(object);
        GreenDragonItems.stripRolledGreenBallOptions(object);
    }

    public static void refreshOptions(Object object) {
        PiccoloSetBonus.refreshOptions(object);
        GreenDragonItems.stripRolledGreenBallOptions(object);
    }

    private static void stripRolledGreenBallOptions(Object object) {
        if (!(object instanceof w_0)) {
            return;
        }
        w_0 w_02 = (w_0)object;
        if (!GreenDragonItems.isGreenBallId(w_02.cG)) {
            return;
        }
        if (w_02.cE != null && w_02.cF != null) {
            int n2 = w_02.cE.length < w_02.cF.length ? w_02.cE.length : w_02.cF.length;
            for (int i = 0; i < n2; ++i) {
                w_02.cE[i] = -1;
                w_02.cF[i] = 0;
            }
        }
        w_02.xi = -1;
        w_02.xj = 0;
        w_02.xk = 0;
    }
}

