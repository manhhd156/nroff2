/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.O;
import a.aY;
import a.aq;

/*
 * Renamed from a.f
 */
public final class f_0 {
    public int bP;
    public String r;
    public short[] e;
    public int bQ;
    public int bR;
    public static O h = new O("vClanImage");
    public static aq a = new aq("h id images");

    public static void a(f_0 f_02) {
        aY.a().i((byte)f_02.bP);
        h.b(f_02);
    }

    public static f_0 a(short s) {
        int n2 = 0;
        while (n2 < h.size()) {
            f_0 f_02 = (f_0)h.elementAt(n2);
            if (f_02.bP == s) {
                return f_02;
            }
            ++n2;
        }
        return null;
    }

    public static boolean e(int n2) {
        int n3 = 0;
        while (n3 < h.size()) {
            if (((f_0)f_0.h.elementAt((int)n3)).bP == n2) {
                return true;
            }
            ++n3;
        }
        return false;
    }
}

