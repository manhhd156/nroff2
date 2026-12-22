/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.w_0;
import patch.BGAccess;

public final class WhiteCostumeFix {
    private WhiteCostumeFix() {
    }

    public static w_0 onPickup(w_0 w_02, int n2, int n3) {
        if (w_02 != null && n2 == 904 && n3 >= 0) {
            int n4 = 0;
            int n5 = w_02.xk;
            if (n5 > w_02.cE.length) {
                n5 = w_02.cE.length;
            }
            for (int i = 0; i < n5; ++i) {
                int n6 = w_02.cE[i];
                if (n6 == 50) {
                    n4 |= 1;
                    continue;
                }
                if (n6 == 77) {
                    n4 |= 2;
                    continue;
                }
                if (n6 == 103) {
                    n4 |= 4;
                    continue;
                }
                if (n6 == 106) {
                    n4 |= 8;
                    continue;
                }
                if (n6 == 47) {
                    n4 |= 0x10;
                    continue;
                }
                if (n6 == 14) {
                    n4 |= 0x20;
                    continue;
                }
                if (n6 != 5) continue;
                n4 |= 0x40;
            }
            if ((n4 & 0x3F) == 63 && (n4 & 0x40) == 0) {
                w_02.v(5, 10 + BGAccess.random(21));
            }
        }
        return w_02;
    }
}

