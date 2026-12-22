/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;
import patch.RabbitCostumeAura;

public final class MasterEquipCompound {
    private MasterEquipCompound() {
    }

    public static long hp(long l2, H h, int n2) {
        return MasterEquipCompound.apply(l2, h, n2, 0);
    }

    public static long ki(long l2, H h, int n2) {
        return MasterEquipCompound.apply(l2, h, n2, 1);
    }

    public static long damage(long l2, H h, int n2) {
        return RabbitCostumeAura.applyMasterAttack(MasterEquipCompound.apply(l2, h, n2, 2), h);
    }

    public static int adjustSpecialPct(int n2, int n3, int n4) {
        if (n2 >= 618 && n2 <= 626 && (n3 == 147 || n3 == 77 || n3 == 103)) {
            return 3;
        }
        return n4;
    }

    private static long apply(long l2, H h, int n2, int n3) {
        int n4;
        if (h == null || h.d == null) {
            return MasterEquipCompound.addPercent(l2, n2);
        }
        long l3 = l2;
        int n5 = 0;
        w_0[] w_0Array = h.d;
        for (n4 = 0; n4 < w_0Array.length; ++n4) {
            w_0 w_02 = w_0Array[n4];
            if (w_02 == null || w_02.av() || h.bc == 0 && MasterEquipCompound.isRestricted(w_02)) continue;
            int n6 = w_02.xk;
            if (n6 > w_02.cE.length) {
                n6 = w_02.cE.length;
            }
            if (n6 > w_02.cF.length) {
                n6 = w_02.cF.length;
            }
            for (int i = 0; i < n6; ++i) {
                boolean bl2;
                boolean bl3;
                int n7 = w_02.cE[i];
                int n8 = MasterEquipCompound.adjustSpecialPct(w_02.cG, n7, w_02.cF[i]);
                if (n3 == 0) {
                    bl3 = n7 == 77;
                    bl2 = bl3;
                } else if (n3 == 1) {
                    bl3 = n7 == 103;
                    bl2 = bl3;
                } else {
                    bl2 = n7 == 49 || n7 == 50 || n7 == 147;
                    boolean bl4 = bl3 = bl2 || n7 == 117;
                }
                if (bl2) {
                    n5 += n8;
                }
                if (!bl3) continue;
                l3 = MasterEquipCompound.addPercent(l3, n8);
            }
        }
        n4 = n2 - n5;
        if (n4 != 0) {
            l3 = MasterEquipCompound.addPercent(l3, n4);
        }
        return l3;
    }

    private static boolean isRestricted(w_0 w_02) {
        int n2;
        int n3 = w_02.xk;
        if (n3 > w_02.cE.length) {
            n3 = w_02.cE.length;
        }
        for (n2 = 0; n2 < n3; ++n2) {
            if (w_02.cE[n2] != 38) continue;
            return true;
        }
        n2 = w_02.cG;
        return n2 == 601 || n2 == 602 || n2 == 603 || n2 == 639 || n2 == 640 || n2 == 641 || n2 == 885 || n2 == 1566;
    }

    private static long addPercent(long l2, int n2) {
        if (n2 == 0 || l2 == 0L) {
            return l2;
        }
        if (n2 > 0) {
            long l3 = l2 / 100L;
            long l4 = l2 % 100L;
            long l5 = n2;
            if (l3 > Long.MAX_VALUE / l5) {
                return Long.MAX_VALUE;
            }
            long l6 = l3 * l5 + l4 * l5 / 100L;
            if (l6 > Long.MAX_VALUE - l2) {
                return Long.MAX_VALUE;
            }
            return l2 + l6;
        }
        return l2 + l2 * (long)n2 / 100L;
    }
}

