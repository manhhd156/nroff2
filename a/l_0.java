/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.D;
import a.O;
import a.q_0;

/*
 * Renamed from a.L
 */
public final class l_0 {
    public static O v = new O("vEff");

    public static void b(D d2) {
        v.b(d2);
    }

    public static void n(int n2) {
        if (l_0.b(n2) != null) {
            v.a(l_0.b(n2));
        }
    }

    private static D b(int n2) {
        int n3 = 0;
        while (n3 < v.size()) {
            D d2 = (D)v.elementAt(n3);
            if (d2.eA == n2) {
                return d2;
            }
            ++n3;
        }
        return null;
    }

    public static void d(q_0 q_02, int n2, int n3, int n4) {
        int n5 = 0;
        while (n5 < v.size()) {
            if (((D)l_0.v.elementAt((int)n5)).eL == -n4) {
                ((D)v.elementAt(n5)).c(q_02, n2, n3);
            }
            ++n5;
        }
    }

    public static void x(q_0 q_02) {
        int n2 = 0;
        while (n2 < v.size()) {
            if (((D)l_0.v.elementAt((int)n2)).eL == 1) {
                ((D)v.elementAt(n2)).p(q_02);
            }
            ++n2;
        }
    }

    public static void y(q_0 q_02) {
        int n2 = 0;
        while (n2 < v.size()) {
            if (((D)l_0.v.elementAt((int)n2)).eL == 2) {
                ((D)v.elementAt(n2)).p(q_02);
            }
            ++n2;
        }
    }

    public static void z(q_0 q_02) {
        int n2 = 0;
        while (n2 < v.size()) {
            if (((D)l_0.v.elementAt((int)n2)).eL == 3) {
                ((D)v.elementAt(n2)).p(q_02);
            }
            ++n2;
        }
    }

    public static void A(q_0 q_02) {
        int n2 = 0;
        while (n2 < v.size()) {
            if (((D)l_0.v.elementAt((int)n2)).eL == 4) {
                ((D)v.elementAt(n2)).p(q_02);
            }
            ++n2;
        }
    }

    public static void aH() {
        int n2 = 0;
        while (n2 < v.size()) {
            ((D)v.elementAt(n2)).aB();
            ++n2;
        }
    }
}

