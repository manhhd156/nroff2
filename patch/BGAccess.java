/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.h_0;
import a.a.r_0;
import a.m;
import patch.Notice;

public final class BGAccess {
    private BGAccess() {
    }

    public static boolean playerReady() {
        H h;
        r_0 r_02 = r_0.a();
        return r_02 != null && (h = r_02.var_a_a_H_b) != null && (h.yk > 28 || h.yk == 28 && h.an >= 7);
    }

    public static int random(int n2) {
        return h_0.w(n2);
    }

    public static void announce(String string) {
        Notice.boss(string);
    }

    public static int drop5(m m2, int n2, int n3, int n4, int n5) {
        return h_0.tm$drop5(m2, n2, n3, n4, n5);
    }

    public static int dropOptions(m m2, int n2, int n3, int[] nArray, int[] nArray2) {
        return h_0.a(m2, n2, n3, nArray, nArray2);
    }
}

