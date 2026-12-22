/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.d_0;
import a.a.e_0;
import a.a.g_0;
import a.a.r_0;
import a.a.w_0;
import java.util.Random;

final class RimReward {
    private static final Random RNG = new Random();

    private RimReward() {
    }

    static void process(d_0.a a2) {
        {
            RimReward.award(a2);
        }
    }

    private static void award(d_0.a a2) {
        try {
            int[] nArray;
            int n2;
            r_0 r_02 = r_0.a();
            if (r_02 == null || r_02.var_a_a_H_b == null || r_02.var_a_a_H_b.e == null) {
                return;
            }
            H h = r_02.var_a_a_H_b;
            int n3 = 14 + RNG.nextInt(7);
            if (RimReward.addSafe(h, n3)) {
                e_0.B(new StringBuilder().append("Nh\u1eb7t \u0111\u01b0\u1ee3c Ng\u1ecdc R\u1ed3ng ").append(n3 - 13).append(" sao").toString());
            }
            if (RNG.nextInt(100) < 10 && RimReward.addSafe(h, n2 = (nArray = new int[]{556, 558, 560})[RNG.nextInt(nArray.length)])) {
                e_0.B("Nh\u1eb7t \u0111\u01b0\u1ee3c Qu\u1ea7n Th\u1ea7n Linh");
            }
            if (RNG.nextInt(100) < 50 && RimReward.addSafe(h, 987)) {
                e_0.B("Nh\u1eb7t \u0111\u01b0\u1ee3c \u0110\u00e1 B\u1ea3o V\u1ec7");
            }
            try {
                g_0.fr();
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean addSafe(H h, int n2) {
        try {
            w_0 w_02;
            int n3;
            if (h == null || h.e == null) {
                return false;
            }
            for (n3 = 0; n3 < h.e.length; ++n3) {
                w_02 = h.e[n3];
                if (w_02 == null || w_02.av() || w_02.cG != n2) continue;
                ++w_02.xh;
                return true;
            }
            for (n3 = 0; n3 < h.e.length; ++n3) {
                w_02 = h.e[n3];
                if (w_02 != null && !w_02.av()) continue;
                w_0 w_03 = w_0.b(n2, 1, -1, 0);
                if (w_03 == null) {
                    return false;
                }
                h.e[n3] = w_03;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }
}

