/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.d_0;
import a.c_0;

public final class DH23NativeBridge {
    private DH23NativeBridge() {
    }

    public static int[][] skills(int n2) {
        return d_0.dh23$skills(n2);
    }

    public static long[] cooldowns(int n2) {
        return d_0.dh23$cooldowns(n2);
    }

    public static int range(int n2) {
        return d_0.dh23$range(n2);
    }

    public static int actorClass(c_0 c_02) {
        return c_02.var_int_C;
    }

    public static void move(c_0 c_02, int n2, int n3) {
        d_0.dh23$move(c_02, n2, n3);
    }

    public static void attack(c_0 c_02, int n2, c_0 c_03, int[] nArray) {
        d_0.dh23$attack(c_02, n2, c_03, nArray);
    }
}

