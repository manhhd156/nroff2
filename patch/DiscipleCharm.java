/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.x;

public final class DiscipleCharm {
    private DiscipleCharm() {
    }

    public static long applyMobDamage(H h, long l2) {
        if (h != null && x.h(h) && l2 > 0L) {
            if (l2 > 0x3FFFFFFFFFFFFFFFL) {
                return Long.MAX_VALUE;
            }
            return l2 * 2L;
        }
        return l2;
    }
}

