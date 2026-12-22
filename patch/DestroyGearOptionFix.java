/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.w_0;

public final class DestroyGearOptionFix {
    private DestroyGearOptionFix() {
    }

    private static boolean isDestroyItem(int n2) {
        return n2 >= 650 && n2 <= 662;
    }

    private static boolean isBaseSetMarker(int n2) {
        return n2 >= 127 && n2 <= 135 || n2 == 233 || n2 == 237 || n2 == 241 || n2 == 245 || n2 == 255 || n2 == 259;
    }

    private static int familyOf(int n2) {
        if (n2 >= 127 && n2 <= 135) {
            return n2;
        }
        switch (n2) {
            case 136: {
                return 133;
            }
            case 137: {
                return 134;
            }
            case 138: {
                return 135;
            }
            case 139: {
                return 127;
            }
            case 140: {
                return 128;
            }
            case 141: {
                return 129;
            }
            case 142: {
                return 130;
            }
            case 143: {
                return 131;
            }
            case 144: {
                return 132;
            }
            case 233: 
            case 234: {
                return 233;
            }
            case 237: 
            case 238: 
            case 239: 
            case 240: {
                return 237;
            }
            case 241: 
            case 242: 
            case 243: 
            case 244: {
                return 241;
            }
            case 245: 
            case 246: 
            case 247: 
            case 248: {
                return 245;
            }
            case 255: 
            case 256: 
            case 257: 
            case 258: {
                return 255;
            }
            case 259: 
            case 260: 
            case 261: 
            case 262: {
                return 259;
            }
        }
        return -1;
    }

    private static boolean isInjectedMilestone(int n2) {
        return n2 == 272 || n2 == 273 || n2 == 274 || n2 == 275 || n2 == 263 || n2 == 264 || n2 == 265;
    }

    private static boolean seenBefore(int[] nArray, int n2, int n3) {
        for (int i = 0; i < n2; ++i) {
            if (nArray[i] != n3) continue;
            return true;
        }
        return false;
    }

    private static boolean contains(int[] nArray, int n2, int n3) {
        for (int i = 0; i < n2; ++i) {
            if (nArray[i] != n3) continue;
            return true;
        }
        return false;
    }

    public static void sanitize(w_0 w_02) {
        int n2;
        int n3;
        int n4;
        int n5;
        if (w_02 == null || !DestroyGearOptionFix.isDestroyItem(w_02.cG) || w_02.cE == null || w_02.cF == null) {
            return;
        }
        int n6 = w_02.xk;
        if (n6 < 0) {
            n6 = 0;
        }
        if (n6 > w_02.cE.length) {
            n6 = w_02.cE.length;
        }
        if (n6 > w_02.cF.length) {
            n6 = w_02.cF.length;
        }
        if (n6 <= 0) {
            return;
        }
        int n7 = -1;
        for (n5 = 0; n5 < n6; ++n5) {
            n4 = w_02.cE[n5];
            if (!DestroyGearOptionFix.isBaseSetMarker(n4)) continue;
            n7 = n4;
            break;
        }
        n5 = -1;
        for (n4 = 0; n4 < n6; ++n4) {
            if (w_02.cE[n4] != 102) continue;
            n5 = n4;
            break;
        }
        n4 = 0;
        for (n3 = 0; n3 < n6; ++n3) {
            boolean bl2;
            n2 = w_02.cE[n3];
            if (n2 < 0 || DestroyGearOptionFix.isInjectedMilestone(n2)) continue;
            int n8 = DestroyGearOptionFix.familyOf(n2);
            if (n7 != -1 && n8 != -1 && n8 != n7) continue;
            boolean bl3 = bl2 = n5 >= 0 && n3 >= n5;
            if (!bl2 && DestroyGearOptionFix.seenBefore(w_02.cE, n4, n2)) continue;
            if (n4 != n3) {
                w_02.cE[n4] = n2;
                w_02.cF[n4] = w_02.cF[n3];
            }
            ++n4;
        }
        if (n7 == 135 && !DestroyGearOptionFix.contains(w_02.cE, n4, 138) && n4 < w_02.cE.length && n4 < w_02.cF.length) {
            n3 = n4;
            for (n2 = 0; n2 < n4; ++n2) {
                if (w_02.cE[n2] != 102) continue;
                n3 = n2;
                break;
            }
            if (n3 < n4) {
                for (n2 = n4; n2 > n3; --n2) {
                    w_02.cE[n2] = w_02.cE[n2 - 1];
                    w_02.cF[n2] = w_02.cF[n2 - 1];
                }
            }
            w_02.cE[n3] = 138;
            w_02.cF[n3] = 0;
            ++n4;
        }
        for (n3 = n4; n3 < w_02.cE.length; ++n3) {
            w_02.cE[n3] = -1;
            if (n3 >= w_02.cF.length) continue;
            w_02.cF[n3] = 0;
        }
        w_02.xk = n4;
        if (n4 > 0) {
            w_02.xi = w_02.cE[0];
            w_02.xj = w_02.cF[0];
        } else {
            w_02.xi = -1;
            w_02.xj = 0;
        }
    }
}

