/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.DiscipleCapBoost;

public final class DiscipleCapGuard {
    private static final int[] BLOCK = new int[13];

    private DiscipleCapGuard() {
    }

    private static int[] safe(int[] nArray) {
        if (nArray == null || nArray.length == 0) {
            return BLOCK;
        }
        int n2 = -1;
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] > 0) continue;
            n2 = i;
            break;
        }
        if (n2 < 0) {
            return nArray;
        }
        int[] nArray2 = (int[])nArray.clone();
        for (int i = n2; i < nArray2.length; ++i) {
            if (nArray2[i] > 0) continue;
            nArray2[i] = Integer.MAX_VALUE;
        }
        return nArray2;
    }

    public static int[] hpki() {
        return DiscipleCapGuard.safe(DiscipleCapBoost.HPKI);
    }

    public static int[] dame() {
        return DiscipleCapGuard.safe(DiscipleCapBoost.DAME);
    }

    public static int[] armor() {
        return DiscipleCapGuard.safe(DiscipleCapBoost.ARMOR);
    }

    public static int[] crit() {
        return DiscipleCapGuard.safe(DiscipleCapBoost.CRIT);
    }

    static {
        for (int i = 0; i < BLOCK.length; ++i) {
            DiscipleCapGuard.BLOCK[i] = Integer.MAX_VALUE;
        }
    }
}

