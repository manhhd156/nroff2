/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import patch.MasterEquipCompound;
import patch.TrainingOrder;

public final class BuffOrder {
    private BuffOrder() {
    }

    private static long baseContribution(long l2, int n2) {
        if (l2 <= 0L || n2 <= 0) {
            return 0L;
        }
        return l2 * (long)n2 / 100L;
    }

    private static long addPct(long l2, int n2) {
        if (l2 <= 0L || n2 <= 0) {
            return l2;
        }
        return l2 + l2 * (long)n2 / 100L;
    }

    public static long hpAdd(H h, int n2, int n3, int n4) {
        long l2 = BuffOrder.baseContribution(h.xx, n2);
        if (l2 <= 0L) {
            return 0L;
        }
        l2 = MasterEquipCompound.hp(l2, h, h.zzBuffHpPct);
        if (n3 > 0) {
            l2 = BuffOrder.addPct(l2, (n3 + 3) * 10);
        }
        if (n4 > 0) {
            l2 = BuffOrder.addPct(l2, (n4 + 3) * 10);
        }
        return l2;
    }

    public static long kiAdd(H h, int n2) {
        long l2 = BuffOrder.baseContribution(h.xy, n2);
        if (l2 <= 0L) {
            return 0L;
        }
        return MasterEquipCompound.ki(l2, h, h.zzBuffKiPct);
    }

    public static long damageAdd(H h, int n2, int n3) {
        long l2 = BuffOrder.baseContribution(TrainingOrder.effectiveAttackBase(h), n2);
        if (l2 <= 0L) {
            return 0L;
        }
        l2 = MasterEquipCompound.damage(l2, h, h.zzBuffDamPct);
        if (n3 > 0) {
            l2 = BuffOrder.addPct(l2, (n3 + 3) * 10);
        }
        return l2;
    }
}

