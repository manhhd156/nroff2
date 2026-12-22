/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import patch.PowerLimit;

public final class DiscipleCapBoost {
    public static final int[] HPKI = new int[13];
    public static final int[] DAME = new int[13];
    public static final int[] ARMOR = new int[13];
    public static final int[] CRIT = new int[13];
    private static final int[] BH = new int[]{220000, 240000, 300000, 350000, 400000, 450000, 500000, 525000, 550000, 575000, 600000, 625000, 650000};
    private static final int[] BD = new int[]{11000, 12000, 15000, 18000, 20000, 22000, 24000, 24500, 25000, 26000, 28000, 30000, 32000};
    private static final int[] BA = new int[]{550, 600, 700, 800, 1000, 1200, 1400, 1500, 1600, 1700, 1800, 1900, 2000};
    private static final int[] BC = new int[]{4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16};

    private DiscipleCapBoost() {
    }

    private static int s(int n2, int n3) {
        long l2 = (long)n2 * (long)n3 / 100L;
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public static void sync(H h) {
        int n2 = 100;
        if (h != null) {
            if (h.aZ == 1) {
                n2 = 120;
            } else if (h.aZ >= 2 && h.aZ <= 4) {
                n2 = 156;
            }
        }
        for (int i = 0; i < 13; ++i) {
            DiscipleCapBoost.HPKI[i] = DiscipleCapBoost.s(BH[i], n2);
            DiscipleCapBoost.DAME[i] = DiscipleCapBoost.s(BD[i], n2);
            DiscipleCapBoost.ARMOR[i] = DiscipleCapBoost.s(BA[i], n2);
            DiscipleCapBoost.CRIT[i] = DiscipleCapBoost.s(BC[i], n2);
        }
        PowerLimit.ensure(h);
    }
}

