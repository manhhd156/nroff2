/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.aa;
import a.a.r_0;
import a.a.u_0;
import a.a.w_0;
import a.m;
import patch.PlantDrop;
import patch.PorataCraft;
import patch.TM;

public final class GTLFix {
    private static int discipleMobId;
    private static boolean discipleAttackActive;

    private GTLFix() {
    }

    private static int level(int n2) {
        block4: {
            block3: {
                block2: {
                    block1: {
                        if (n2 == 529 || n2 == 534) break block1;
                        if (n2 == 530 || n2 == 535) break block2;
                        if (n2 == 531 || n2 == 536) break block3;
                        if (n2 != 1716 && n2 != 1869) {
                            return 0;
                        }
                        break block4;
                    }
                    return 10;
                }
                return 20;
            }
            return 30;
        }
        return 40;
    }

    private static boolean valid(w_0 w_02) {
        return w_02 != null && !w_02.av() && GTLFix.level(w_02.cG) > 0;
    }

    private static int remaining(w_0 w_02) {
        if (GTLFix.valid(w_02)) {
            w_02.fU();
            for (int i = 0; i < w_02.xk; ++i) {
                if (w_02.cE[i] != 9) continue;
                return w_02.cF[i];
            }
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
            if (GTLFix.remaining(w_02) <= 0 || (n3 = GTLFix.level(w_02.cG)) <= n2) continue;
            n2 = n3;
        }
        return n2;
    }

    public static int getUnequippedBonus(H h) {
        if (h == null) {
            return 0;
        }
        if (h.d == null) {
            return 0;
        }
        if (h.d.length <= 6) {
            return 0;
        }
        w_0 w_02 = h.d[6];
        if (!GTLFix.valid(w_02)) {
            return 0;
        }
        return GTLFix.level(w_02.cG);
    }

    private static int criticalBonus(H h) {
        if (h == null) {
            return 0;
        }
        if (h.d == null) {
            return 0;
        }
        int n2 = 0;
        for (int i = 0; i < h.d.length; ++i) {
            w_0 w_02 = h.d[i];
            if (w_02 == null || w_02.av()) continue;
            w_02.fU();
            for (int j = 0; j < w_02.xk; ++j) {
                if (w_02.cE[j] != 5 || w_02.cF[j] <= 0) continue;
                n2 += w_02.cF[j];
            }
        }
        return PorataCraft.addCritDamage(h, n2);
    }

    public static long applyCriticalBonus(H h, long l2) {
        int n2 = GTLFix.criticalBonus(h);
        if (n2 > 0 && l2 > 0L) {
            return l2 + l2 * (long)n2 / 100L;
        }
        return l2;
    }

    private static boolean hasTraining155(H h) {
        if (h == null) {
            return false;
        }
        if (h.b == null) {
            return false;
        }
        for (int i = 0; i < h.b.length; ++i) {
            w_0 w_02 = h.b[i];
            if (w_02 == null || w_02.av()) continue;
            w_02.fU();
            for (int j = 0; j < w_02.xk; ++j) {
                if (w_02.cE[j] != 155) continue;
                return true;
            }
        }
        return false;
    }

    private static long addPct(long l2, int n2) {
        if (l2 <= 0L) {
            return l2;
        }
        if (n2 == 0) {
            return l2;
        }
        if (n2 < 0) {
            long l3 = l2 * (long)(-n2) / 100L;
            if (l3 >= l2) {
                return 0L;
            }
            return l2 - l3;
        }
        if (Long.MAX_VALUE / (long)n2 < l2) {
            return Long.MAX_VALUE;
        }
        long l4 = l2 * (long)n2 / 100L;
        if (l2 > Long.MAX_VALUE - l4) {
            return Long.MAX_VALUE;
        }
        return l2 + l4;
    }

    public static long applyDiscipleReward(H h, long l2) {
        if (h == null) {
            return l2;
        }
        if (l2 <= 0L) {
            return l2;
        }
        if (h.b == null) {
            return l2;
        }
        boolean bl2 = false;
        for (int i = 0; i < h.b.length; ++i) {
            w_0 w_02 = h.b[i];
            if (w_02 == null || w_02.av()) continue;
            w_02.fU();
            for (int j = 0; j < w_02.xk; ++j) {
                int n2 = w_02.cE[j];
                if (n2 == 155) {
                    bl2 = true;
                    continue;
                }
                if (n2 != 88 && n2 != 101 && n2 != 160) continue;
                l2 = GTLFix.addPct(l2, w_02.cF[j]);
            }
        }
        if (bl2) {
            if (l2 > 0x3FFFFFFFFFFFFFFFL) {
                return Long.MAX_VALUE;
            }
            return l2 * 2L;
        }
        return l2;
    }

    public static boolean discipleHit(int n2, int n3, boolean bl2) {
        discipleMobId = n2;
        discipleAttackActive = true;
        boolean bl3 = aa.b(n2, n3, bl2);
        discipleAttackActive = false;
        return bl3;
    }

    public static int scaleGoldQty(m m2, int n2, int n3) {
        int n4 = TM.scaleGoldQty(m2, n2, n3);
        n4 = u_0.applyGoldIntrinsic(n2, n4);
        n4 = PorataCraft.applyGoldBonusCurrentPlayer(n2, n4);
        n4 = PlantDrop.scaleGold(m2, n2, n4);
        if (!discipleAttackActive) {
            return n4;
        }
        if (m2 == null) {
            return n4;
        }
        if (m2.cF != discipleMobId) {
            return n4;
        }
        if (n2 < 188) {
            return n4;
        }
        if (n2 > 190) {
            return n4;
        }
        H h = r_0.a().var_a_a_H_b;
        if (!GTLFix.hasTraining155(h)) {
            return n4;
        }
        if (n4 > 0x3FFFFFFF) {
            return Integer.MAX_VALUE;
        }
        return n4 * 2;
    }
}

