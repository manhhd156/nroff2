/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.r_0;

public final class GiftPlayerResolver {
    private GiftPlayerResolver() {
    }

    public static Object current() {
        try {
            r_0 r_02 = r_0.a();
            if (r_02 == null) {
                return null;
            }
            H h = r_02.var_a_a_H_b;
            if (h != null) {
                return h;
            }
            r_02.fK();
            return r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }
}

