/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.k_0;
import a.a.w_0;

public final class StarterCostume {
    private StarterCostume() {
    }

    public static boolean saveNew(H h) {
        StarterCostume.grant(h);
        return k_0.i(h);
    }

    private static void grant(H h) {
        w_0 w_02;
        int n2;
        if (h == null || h.e == null) {
            return;
        }
        for (n2 = 0; n2 < h.e.length; ++n2) {
            w_02 = h.e[n2];
            if (w_02 == null || w_02.cG != 285 || w_02.xh <= 0) continue;
            return;
        }
        for (n2 = 0; n2 < h.e.length; ++n2) {
            w_02 = h.e[n2];
            if (w_02 != null && !w_02.av()) continue;
            w_0 w_03 = w_0.b(285, 1, -1, 0);
            w_03.v(0, 500);
            w_03.v(6, 500);
            w_03.v(7, 500);
            w_03.v(101, 30);
            h.e[n2] = w_03;
            return;
        }
    }
}

