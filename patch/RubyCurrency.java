/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.k_0;
import a.a.r_0;
import a.c_0;

public final class RubyCurrency {
    private RubyCurrency() {
    }

    public static H player() {
        r_0 r_02 = r_0.a();
        if (r_02 == null) {
            return null;
        }
        return r_02.var_a_a_H_b;
    }

    private static int normalized(H h) {
        if (h == null) {
            return 0;
        }
        int n2 = h.xw;
        if (n2 < 0) {
            n2 = 0;
            h.xw = 0;
        }
        return n2;
    }

    private static void setUi(int n2) {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null) {
            c_02.var_int_V = n2;
        }
    }

    public static int amount() {
        int n2;
        H h = RubyCurrency.player();
        if (h != null) {
            int n3 = RubyCurrency.normalized(h);
            RubyCurrency.setUi(n3);
            return n3;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null && (n2 = c_02.var_int_V) >= 0) {
            return n2;
        }
        return 0;
    }

    public static void syncObject(Object object) {
        H h = object instanceof H ? (H)object : RubyCurrency.player();
        if (h != null) {
            RubyCurrency.setUi(RubyCurrency.normalized(h));
        }
    }

    public static void commitObject(Object object) {
        H h = object instanceof H ? (H)object : RubyCurrency.player();
        if (h != null) {
            RubyCurrency.setUi(RubyCurrency.normalized(h));
            k_0.i(h);
        }
    }
}

