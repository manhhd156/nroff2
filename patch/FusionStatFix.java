/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.V;
import a.a.l;
import a.a.w_0;
import patch.CL;
import patch.NappaSetBonus;
import patch.PorataCraft;
import patch.SetBonusBridge;

public final class FusionStatFix {
    private static int pendingMabuTotals;
    private static int pendingPorataTotals;
    private static int pendingHpPct;
    private static int pendingKiPct;
    private static int pendingAtkPct;
    private static int pendingDiscipleHpContribution;

    private FusionStatFix() {
    }

    private static boolean hasOption(H h, int n2) {
        if (h == null || h.b == null) {
            return false;
        }
        for (int i = 0; i < h.b.length; ++i) {
            w_0 w_02 = h.b[i];
            if (w_02 == null || w_02.av()) continue;
            try {
                w_02.fU();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (w_02.cE == null) continue;
            int n3 = w_02.xk;
            if (n3 > w_02.cE.length) {
                n3 = w_02.cE.length;
            }
            for (int j = 0; j < n3; ++j) {
                if (w_02.cE[j] != n2) continue;
                return true;
            }
        }
        return false;
    }

    private static int clamp(long l2) {
        if (l2 < 1L) {
            return 1;
        }
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }

    public static int hp(H h) {
        pendingDiscipleHpContribution = 0;
        long l2 = l.int_f(h);
        if (h != null && V.O(h.vP) && !FusionStatFix.hasOption(h, 106)) {
            l2 /= 2L;
        }
        l2 = NappaSetBonus.applyDiscipleHp(h, FusionStatFix.clamp(l2));
        pendingMabuTotals = 0;
        if (h != null && h.gN && h.bc >= 8) {
            pendingHpPct = PorataCraft.fusionOption(h, 77);
            pendingKiPct = PorataCraft.fusionOption(h, 103);
            pendingAtkPct = PorataCraft.fusionOption(h, 50);
            pendingPorataTotals = 3;
        } else {
            pendingAtkPct = 0;
            pendingKiPct = 0;
            pendingHpPct = 0;
            pendingPorataTotals = 0;
        }
        pendingDiscipleHpContribution = FusionStatFix.clamp(l2);
        return pendingDiscipleHpContribution;
    }

    public static int ki(H h) {
        return FusionStatFix.clamp(l.int_g(h));
    }

    public static int damage(H h) {
        long l2 = l.int_h(h);
        if (h != null && V.O(h.vP) && !FusionStatFix.hasOption(h, 106)) {
            l2 /= 2L;
        }
        l2 = CL.boostDiscipleAttack(FusionStatFix.clamp(l2));
        return FusionStatFix.clamp(l2);
    }

    public static long applyPending(long l2) {
        pendingMabuTotals = 0;
        if (pendingPorataTotals > 0) {
            int n2 = pendingPorataTotals == 3 ? pendingHpPct : (pendingPorataTotals == 2 ? pendingKiPct : pendingAtkPct);
            --pendingPorataTotals;
            l2 = PorataCraft.addPct(l2, n2);
        }
        return l2;
    }

    public static void applyMasterHpSetAfterFusion(H h) {
        int n2 = pendingDiscipleHpContribution;
        pendingDiscipleHpContribution = 0;
        if (h != null) {
            if (h.bc != 0 && h.gN && n2 > 0) {
                int n3 = h.xH - n2;
                if (n3 <= 0) {
                    n3 = 1;
                }
                h.xH = n3;
                SetBonusBridge.applyNappaHp(h);
                long l2 = (long)h.xH + (long)n2;
                if (l2 > Integer.MAX_VALUE) {
                    l2 = Integer.MAX_VALUE;
                }
                h.xH = (int)l2;
            } else {
                SetBonusBridge.applyNappaHp(h);
            }
        }
    }
}

