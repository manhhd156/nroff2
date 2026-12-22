/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;

public final class InventoryCompact {
    private InventoryCompact() {
    }

    public static void compact(H h) {
        if (h == null) {
            return;
        }
        if (h.e == null) {
            return;
        }
        int n2 = 0;
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (w_02 == null || w_02.av()) continue;
            if (i != n2) {
                w_0 w_03 = h.e[n2];
                h.e[n2] = w_02;
                h.e[i] = w_03;
            }
            ++n2;
        }
    }
}

