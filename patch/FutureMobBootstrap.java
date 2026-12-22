/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.A;
import a.m;

public final class FutureMobBootstrap {
    private FutureMobBootstrap() {
    }

    private static void fmSetMob(int n2, int n3, String string, long l2, int n4, int n5, int n6, int n7) {
        if (m.var_a_A_arr_a[n2] == null) {
            m.var_a_A_arr_a[n2] = new A();
        }
        A a2 = m.var_a_A_arr_a[n2];
        a2.y = (byte)n3;
        a2.v = string;
        a2.H = l2;
        a2.w = (byte)n4;
        a2.x = (byte)n5;
        a2.z = (byte)n6;
        a2.A = (byte)n7;
    }

    private static void install() {
        if (m.var_a_A_arr_a == null || m.var_a_A_arr_a.length < 139) {
            A[] aArray = new A[139];
            if (m.var_a_A_arr_a != null) {
                System.arraycopy(m.var_a_A_arr_a, 0, aArray, 0, m.var_a_A_arr_a.length);
            }
            m.var_a_A_arr_a = aArray;
        }
        FutureMobBootstrap.fmSetMob(119, 1, "Robot tu\u1ea7n tra h\u1ecfng", 5000000L, 100, 2, 25, 5);
        FutureMobBootstrap.fmSetMob(120, 4, "Drone trinh s\u00e1t h\u1ecfng", 3000000L, 120, 3, 13, 5);
        FutureMobBootstrap.fmSetMob(121, 1, "Robot c\u1eadn chi\u1ebfn ph\u1ebf li\u1ec7u", 7000000L, 90, 3, 25, 7);
        FutureMobBootstrap.fmSetMob(122, 4, "Drone c\u1ea3m t\u1eed", 2500000L, 140, 4, 13, 8);
        FutureMobBootstrap.fmSetMob(123, 1, "Turret di \u0111\u1ed9ng", 8000000L, 60, 1, 47, 8);
        FutureMobBootstrap.fmSetMob(124, 1, "Robot ph\u00f2ng v\u1ec7 Capsule", 10000000L, 110, 2, 43, 8);
        FutureMobBootstrap.fmSetMob(125, 4, "Drone b\u1ea3o v\u1ec7 Capsule", 6000000L, 130, 3, 43, 7);
        FutureMobBootstrap.fmSetMob(126, 1, "B\u00f3ng th\u1ea7n kh\u00ed", 12000000L, 100, 3, 47, 9);
        FutureMobBootstrap.fmSetMob(127, 4, "B\u00f3ng th\u1ea7n kh\u00ed bay", 8000000L, 140, 3, 47, 9);
        FutureMobBootstrap.fmSetMob(128, 1, "Ph\u00e2n th\u00e2n Black", 8000000L, 33, 2, 43, 5);
        FutureMobBootstrap.fmSetMob(129, 4, "Ph\u00e2n th\u00e2n Black bay", 5000000L, 33, 2, 43, 5);
        FutureMobBootstrap.fmSetMob(130, 1, "M\u1ea3nh th\u1ea7n kh\u00ed Zamasu", 8000000L, 100, 3, 43, 7);
        FutureMobBootstrap.fmSetMob(131, 4, "Th\u1ea7n kh\u00ed Zamasu b\u1ea5t \u1ed5n", 5000000L, 140, 4, 47, 9);
        FutureMobBootstrap.fmSetMob(132, 1, "Turret di \u0111\u1ed9ng", 8000000L, 110, 3, 48, 8);
        FutureMobBootstrap.fmSetMob(133, 4, "Drone trinh s\u00e1t", 5000000L, 135, 4, 44, 10);
        FutureMobBootstrap.fmSetMob(134, 4, "Con m\u1eaft th\u1ea7n kh\u00ed", 5000000L, 125, 4, 46, 11);
        FutureMobBootstrap.fmSetMob(135, 1, "Robot ph\u00f2ng v\u1ec7 Capsule Mk-II", 10000000L, 115, 3, 43, 8);
        FutureMobBootstrap.fmSetMob(136, 4, "Drone Capsule Sentinel", 6000000L, 135, 4, 43, 8);
        FutureMobBootstrap.fmSetMob(137, 1, "B\u00f3ng th\u1ea7n kh\u00ed Zamasu", 12000000L, 105, 3, 47, 9);
        FutureMobBootstrap.fmSetMob(138, 4, "B\u00f3ng th\u1ea7n kh\u00ed Zamasu bay", 8000000L, 145, 4, 47, 10);
    }

    public static synchronized void ensure() {
        if (m.var_a_A_arr_a != null && m.var_a_A_arr_a.length >= 139 && m.var_a_A_arr_a[119] != null) {
            return;
        }
        FutureMobBootstrap.install();
    }
}

