/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;
import a.c_0;

public final class GreenDragonLeech {
    private GreenDragonLeech() {
    }

    public static void onConfirmedHit(H h, long l2, c_0 c_02) {
    }

    public static void onMobHit(c_0 c_02, long l2) {
    }

    public static void applyNativeStats(H h) {
        if (h == null || h.d == null) {
            return;
        }
        int n2 = 0;
        for (int i = 0; i < h.d.length; ++i) {
            w_0 w_02 = h.d[i];
            if (w_02 == null || w_02.av() || w_02.cE == null || w_02.cF == null) continue;
            int n3 = w_02.xk;
            if (n3 > w_02.cE.length) {
                n3 = w_02.cE.length;
            }
            if (n3 > w_02.cF.length) {
                n3 = w_02.cF.length;
            }
            for (int j = 0; j < n3; ++j) {
                if (w_02.cE[j] != 266 || w_02.cF[j] <= 0 || (n2 += w_02.cF[j]) < 100) continue;
                n2 = 100;
                break;
            }
            if (n2 == 100) break;
        }
        if (n2 == 0) {
            return;
        }
        h.xN = Math.min(100, Math.max(0, h.xN) + n2);
        h.xO = Math.min(100, Math.max(0, h.xO) + n2);
    }
}

