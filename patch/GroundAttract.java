/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.h_0;
import a.a.r_0;
import a.a.x;

public final class GroundAttract {
    private GroundAttract() {
    }

    private static boolean active() {
        r_0 r_02 = r_0.a();
        if (r_02 != null && r_02.var_a_a_H_b != null) {
            return x.boolean_h(r_02.var_a_a_H_b, 219);
        }
        return false;
    }

    private static int pick(int n2) {
        if (n2 >= 0 && GroundAttract.active()) {
            h_0.d(n2, false);
        }
        return n2;
    }

    public static int yardrat(int n2) {
        return GroundAttract.pick(n2);
    }

    public static int cdrd(int n2) {
        return GroundAttract.pick(n2);
    }
}

