/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;
import patch.AtomicSetBonus;

public final class GreenDragonBonus {
    private GreenDragonBonus() {
    }

    public static long applyAtomicDamage(Object object, long l2, Object object2) {
        long l3 = AtomicSetBonus.applyAtomicDamage(object, l2, object2);
        if (!(object instanceof H) || l3 <= 0L) {
            return l3;
        }
        H h = (H)object;
        int n2 = GreenDragonBonus.optionOnEquipped(h, 276);
        if (n2 <= 0) {
            return l3;
        }
        long l4 = l3 / 100L;
        long l5 = l3 % 100L;
        if (l4 > Long.MAX_VALUE / (long)n2) {
            return Long.MAX_VALUE;
        }
        long l6 = l4 * (long)n2 + l5 * (long)n2 / 100L;
        if (Long.MAX_VALUE - l3 < l6) {
            return Long.MAX_VALUE;
        }
        return l3 + l6;
    }

    private static int optionOnEquipped(H h, int n2) {
        if (h == null || h.d == null) {
            return 0;
        }
        int n3 = h.d.length < 5 ? h.d.length : 5;
        int n4 = 0;
        for (int i = 0; i < n3; ++i) {
            int n5;
            w_0 w_02 = h.d[i];
            if (w_02 == null || (n5 = w_02.L(n2)) <= 0) continue;
            if (Integer.MAX_VALUE - n4 < n5) {
                return Integer.MAX_VALUE;
            }
            n4 += n5;
        }
        return n4;
    }
}

