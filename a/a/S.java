/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.U;
import a.a.aa;
import a.a.r_0;
import a.a.t_0;
import a.a.x_0;
import a.am;
import a.ba;
import a.bt_0;
import a.c_0;
import patch.BeastExitGuard;
import patch.MapLoadRaceGuard;

public final class S {
    private static final long cx = 6000L;
    private static int zQ = -1;
    private static int zR;
    private static int zS;
    private static boolean gV;
    private static boolean gW;
    private static int zT;

    private S() {
    }

    public static synchronized void i(int n2, int n3, int n4) {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || gV) {
            return;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h != null && (n2 != 5 || ba.pU != 164)) {
            boolean bl2 = BeastExitGuard.allowCapsule(x_0.k(h, n2), n2, ba.pU);
            if (n2 == 154 && ba.pU == 211) {
                bl2 = true;
            }
            if (!bl2) {
                System.out.println(">>>> OFFLINE SPACESHIP: map " + n2 + " rejected by task gate before departure (task=" + h.yk + ":" + h.an + ")");
                return;
            }
        }
        zQ = n2;
        zR = n3;
        zS = n4;
        gV = true;
        gW = S.aF();
        int n5 = ++zT;
        MapLoadRaceGuard.arm(n2, n5);
        c_0.var_boolean_F = false;
        am.a_am_a().N = null;
        am.lo = 500;
        bt_0.a(new bt_0(c_02.var_int_p, c_02.var_int_q, c_02.aB, c_02.var_int_x, 0, true, gW ? 3 : c_02.var_int_D));
        System.out.println(">>>> OFFLINE SPACESHIP: departure from (" + c_02.var_int_p + "," + c_02.var_int_q + ") to map " + n2 + " (" + n3 + "," + n4 + ")" + (gW ? " tennis" : ""));
        try {
            new Thread(new t_0(n5)).start();
        }
        catch (Exception exception) {
            System.out.println(">>>> OFFLINE SPACESHIP: could not start departure watchdog");
        }
    }

    public static synchronized void d() {
        if (!gV || !c_0.var_boolean_F) {
            return;
        }
        S.f(zT, false);
    }

    private static synchronized void f(int n2, boolean bl2) {
        if (!gV || n2 != zT) {
            return;
        }
        if (bl2) {
            System.out.println(">>>> OFFLINE SPACESHIP: native departure timeout, continue local MAP_INFO");
        }
        gV = false;
        c_0 c_02 = c_0.a_c_0_a();
        int n3 = zQ;
        int n4 = zR;
        int n5 = zS;
        boolean bl3 = gW;
        if (c_02 == null) {
            return;
        }
        if (!MapLoadRaceGuard.allowFinish(n3, n2, bl2)) {
            return;
        }
        aa.a(n3, n4, n5, new U(c_02, bl3, n3));
    }

    private static boolean aF() {
        H h = r_0.a().var_a_a_H_b;
        return h != null && h.gK;
    }

    static void g(int n2, boolean bl2) {
        S.f(n2, bl2);
    }
}

