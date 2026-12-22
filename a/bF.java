/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.O;
import a.ai_0;
import a.am;
import a.aq;
import a.ba;
import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;

public final class bF {
    public int tn;
    public int to;
    public short ai;
    public int tp;
    public int tq;
    public int tr;
    public int ts;
    public byte aI;
    public int[] cc;
    public int[] cd;
    public static aq f = new aq("imgNew BgItem");
    public static O ap = new O("vKeyNews");
    public static O aq = new O("vKeyLast");
    public static byte[] t;
    private int tt = 0;
    private int tu = 0;
    private static int[] ce;

    static {
        ce = new int[]{79, 80, 81, 85, 86, 90, 91, 92, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108};
    }

    public static void eX() {
        f.clear();
        ap.aL();
        aq.aL();
    }

    public static boolean c(String string) {
        int n2 = 0;
        while (n2 < ap.size()) {
            if (((String)ap.elementAt(n2)).equals(string)) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    private boolean Y() {
        int n2 = 0;
        while (n2 < ce.length) {
            if (this.ai == ce[n2]) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    public final void aK(q_0 q_02) {
        if (!(c_0.var_boolean_H || this.ai == 279 && am.a_am_a().mI >= 110)) {
            int n2 = am.kZ;
            int n3 = am.la;
            Image image = (Image)f.get(String.valueOf(this.ai));
            if (image != null) {
                if (this.ai == 96) {
                    return;
                }
                if (this.aI == 4) {
                    this.tt = -n2 / 2 + 100;
                }
                if (this.ai == 28 && this.aI == 3) {
                    this.tt = -n2 / 3 + 200;
                }
                if ((this.ai == 67 || this.ai == 68 || this.ai == 69 || this.ai == 70) && this.aI == 3) {
                    this.tt = -n2 / 3 + 200;
                }
                if (this.Y() && this.aI < 4) {
                    this.tt = -(n2 >> 4) + 50;
                    this.tu = (n3 >> 5) - 15;
                }
                int n4 = this.tp + this.tr + this.tt;
                int n5 = this.tq + this.ts + this.tu;
                if (this.tp + this.tr + image.getWidth() + this.tt >= n2 && this.tp + this.tr + this.tt <= n2 + ai_0.jZ && this.tq + this.ts + this.tu + image.getHeight() >= n3 && this.tq + this.ts + this.tu <= n3 + ai_0.ka) {
                    q_02.a(image, 0, 0, q_0.a(image), q_0.b(image), this.to, this.tp + this.tr + this.tt, this.tq + this.ts + this.tu, 0);
                    if (this.ai == 11 && ba.pU != 122) {
                        q_02.f(n4, n5 + 24, 48, 14);
                        int n6 = 0;
                        while (n6 < 2) {
                            q_02.a(ba.bK, 0, (ai_0.jW % 8 >> 2) * 24, 24, 24, 0, n4 + n6 * 24, n5 + 24, 0);
                            ++n6;
                        }
                        q_02.f(am.kZ, am.la, am.kO, am.kP);
                    }
                }
                if (ba.V() && this.ai > 137 && this.ai != 156 && this.ai != 159 && this.ai != 157 && this.ai != 165 && this.ai != 167 && this.ai != 168 && this.ai != 169 && this.ai != 170 && this.ai != 238 && ba.pM - (this.tp + this.tr + this.tt) >= n2 && ba.pM - (this.tp + this.tr + this.tt + image.getWidth()) <= n2 + ai_0.jZ && this.tq + this.ts + this.tu + image.getHeight() >= n3 && this.tq + this.ts + this.tu <= n3 + ai_0.ka && (this.ai < 241 || this.ai >= 266)) {
                    q_02.a(image, 0, 0, q_0.a(image), q_0.b(image), 2, ba.pM - (this.tp + this.tr + this.tt) - q_0.a(image), this.tq + this.ts + this.tu, 0);
                }
            }
        }
    }
}

