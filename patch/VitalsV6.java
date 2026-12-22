/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.c_0;

public final class VitalsV6 {
    private VitalsV6() {
    }

    public static long[] capture(Object object) {
        H h;
        long l2 = 0L;
        long l3 = 0L;
        long l4 = 0L;
        long l5 = 0L;
        boolean bl2 = false;
        try {
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 != null) {
                l2 = c_02.var_long_c;
                l3 = c_02.var_long_b;
                l4 = c_02.var_long_d;
                l5 = c_02.var_long_e;
                bl2 = true;
            }
        }
        catch (Throwable throwable) {}
        if (!bl2 && object instanceof H) {
            h = (H)object;
            l2 = h.xF;
            l3 = h.xG;
        }
        if (object instanceof H) {
            h = (H)object;
            if (l4 <= 0L && (l4 = (long)h.xH) <= 0L) {
                l4 = h.xx;
            }
            if (l5 <= 0L && (l5 = (long)h.xI) <= 0L) {
                l5 = h.xy;
            }
        }
        if (l4 <= 0L) {
            l4 = l2 > 0L ? l2 : 1L;
        }
        if (l5 <= 0L) {
            l5 = l3 > 0L ? l3 : 1L;
        }
        if (l2 < 0L) {
            l2 = 0L;
        }
        if (l3 < 0L) {
            l3 = 0L;
        }
        if (l2 > l4) {
            l2 = l4;
        }
        if (l3 > l5) {
            l3 = l5;
        }
        long[] lArray = new long[]{l2, l3, l4, l5};
        return lArray;
    }

    public static void apply(long l2, long l3, long l4, long l5) {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null) {
            if (l4 <= 0L && (l4 = c_02.var_long_d) <= 0L) {
                l4 = 1L;
            }
            if (l5 <= 0L && (l5 = c_02.var_long_e) <= 0L) {
                l5 = 1L;
            }
            if (l2 < 0L) {
                l2 = 0L;
            }
            if (l3 < 0L) {
                l3 = 0L;
            }
            if (l2 > l4) {
                l2 = l4;
            }
            if (l3 > l5) {
                l3 = l5;
            }
            c_02.var_long_d = l4;
            c_02.var_long_e = l5;
            c_02.var_long_c = l2;
            c_02.var_long_b = l3;
        }
    }
}

