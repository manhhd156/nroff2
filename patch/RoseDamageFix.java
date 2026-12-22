/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.p_0;
import patch.BGAccess;

public final class RoseDamageFix {
    private RoseDamageFix() {
    }

    public static long roseDamage() {
        int n2 = BGAccess.random(32768);
        int n3 = BGAccess.random(32768);
        long l2 = (long)n2 << 15 | (long)n3;
        long l3 = 300000L + l2 % 500001L;
        return p_0.d(l3);
    }
}

