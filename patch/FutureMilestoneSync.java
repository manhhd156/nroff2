/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.r_0;
import a.c_0;
import patch.PowerLimit;

public final class FutureMilestoneSync {
    private FutureMilestoneSync() {
    }

    public static void tick() {
        PowerLimit.tick();
        FutureMilestoneSync.sync();
    }

    public static void sync() {
        try {
            c_0 c_02;
            r_0 r_02 = r_0.a();
            if (r_02 == null || r_02.var_a_a_H_b == null) {
                return;
            }
            H h = r_02.var_a_a_H_b;
            try {
                c_02 = c_0.a_c_0_a();
                if (c_02 != null) {
                    c_02.var_long_a = h.bT;
                    c_02.void_m();
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                if (h.gN && (c_02 = c_0.a_c_0_b()) != null) {
                    c_02.var_long_a = h.cj;
                    c_02.void_m();
                }
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

