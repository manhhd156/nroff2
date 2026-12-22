/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.w_0;

public final class SafeUpgrade {
    private SafeUpgrade() {
    }

    public static void consumeGuard(w_0 w_02, int n2) {
        if (w_02 != null && w_02.cG == 987 && (n2 == 2 || n2 == 4 || n2 == 6)) {
            --w_02.xh;
            if (w_02.xh <= 0) {
                w_02.clear();
            }
        }
    }
}

