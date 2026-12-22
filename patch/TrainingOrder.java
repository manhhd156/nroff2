/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;
import patch.TrainingArmorOwner;

public final class TrainingOrder {
    private TrainingOrder() {
    }

    private static int wornPenalty(int n2) {
        if (n2 == 529 || n2 == 534) {
            return 10;
        }
        if (n2 == 530 || n2 == 535) {
            return 20;
        }
        if (n2 == 531 || n2 == 536) {
            return 30;
        }
        if (n2 == 1716) {
            return 40;
        }
        if (n2 == 1869) {
            return 40;
        }
        return 0;
    }

    private static int unequippedBonus(int n2) {
        if (n2 == 529 || n2 == 534) {
            return 10;
        }
        if (n2 == 530 || n2 == 535) {
            return 20;
        }
        if (n2 == 531 || n2 == 536) {
            return 30;
        }
        if (n2 == 1716) {
            return 40;
        }
        if (n2 == 1869) {
            return 50;
        }
        return 0;
    }

    private static boolean valid(w_0 w_02) {
        return w_02 != null && !w_02.av() && TrainingOrder.unequippedBonus(w_02.cG) > 0;
    }

    private static int remaining(w_0 w_02) {
        if (!TrainingOrder.valid(w_02)) {
            return 0;
        }
        w_02.fU();
        for (int i = 0; i < w_02.xk; ++i) {
            if (w_02.cE[i] != 9) continue;
            return w_02.cF[i];
        }
        return 0;
    }

    private static int best(w_0[] w_0Array) {
        if (w_0Array == null) {
            return 0;
        }
        int n2 = 0;
        for (int i = 0; i < w_0Array.length; ++i) {
            int n3;
            w_0 w_02 = w_0Array[i];
            if (TrainingOrder.remaining(w_02) <= 0 || (n3 = TrainingOrder.unequippedBonus(w_02.cG)) <= n2) continue;
            n2 = n3;
        }
        return n2;
    }

    public static int percent(H h) {
        int n2;
        w_0 w_02;
        if (h == null) {
            return 0;
        }
        if (h.d != null && h.d.length > 6 && (w_02 = h.d[6]) != null && !w_02.av() && (n2 = TrainingOrder.wornPenalty(w_02.cG)) > 0) {
            return -n2;
        }
        int n3 = TrainingOrder.best(h.e);
        return n3 >= (n2 = TrainingOrder.best(h.f)) ? n3 : n2;
    }

    public static long effectiveAttackBase(H h) {
        if (h == null) {
            return 0L;
        }
        long l2 = h.xz;
        int n2 = TrainingOrder.percent(h);
        if (n2 == 0) {
            return l2;
        }
        long l3 = l2 + l2 * (long)n2 / 100L;
        return l3 < 0L ? 0L : l3;
    }

    public static long attackBaseDelta(H h) {
        if (h == null) {
            long l2 = 0L;
            return TrainingArmorOwner.filterDelta(h, l2);
        }
        long l3 = TrainingOrder.effectiveAttackBase(h) - (long)h.xz;
        return TrainingArmorOwner.filterDelta(h, l3);
    }
}

