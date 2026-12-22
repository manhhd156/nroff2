/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.I;
import a.O;
import a.a.ah;
import a.aG;
import a.aU;
import a.aY;
import a.aZ;
import a.af;
import a.ai_0;
import a.am;
import a.bM;
import a.bP;
import a.bp_0;
import a.bw_0;
import a.m;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.BrolyZCollection500;
import patch.CollectionPortrait503;

public final class p
extends aG {
    private static p var_a_p_a;
    private static boolean aO;
    private static bM k;
    private static bM l;
    public static bM b;
    private static Image s;
    private static Image t;
    private static Image u;
    private static Image v;
    private static Image w;
    private static Image x;
    private static Image y;
    private static Image z;
    private static Image A;
    private static Image var_javax_microedition_lcdui_Image_B;
    private static Image var_javax_microedition_lcdui_Image_C;
    private static Image var_javax_microedition_lcdui_Image_D;
    private static Image var_javax_microedition_lcdui_Image_E;
    private static Image F;
    private static Image[] var_javax_microedition_lcdui_Image_arr_a;
    private static int cY;
    private static int cZ;
    private static int da;
    private static int db;
    private static int dc;
    private static int dd;
    public static int de;
    public static int df;
    public static int dg;
    private static int bJ;
    public static int dh;
    private static int di;
    private static int[] var_int_arr_B;
    private static int[] var_int_arr_C;
    private static int[][] e;
    private static int[][] f;
    private static int[] var_int_arr_D;
    private int dj;
    private int[] var_int_arr_E;
    private int dk;
    private int dl;
    private int dm = 0;
    public static O m;
    public static O n;
    private static int dn;
    private I var_a_I_a;
    private int bK = 0;
    private int bL = 0;
    private int cfr_renamed_0;
    private int dp;
    private int dq;

    static {
        var_int_arr_B = new int[0];
        var_int_arr_C = new int[0];
        int[] nArray = new int[5];
        nArray[0] = -2;
        nArray[1] = -1;
        nArray[3] = 1;
        nArray[4] = 2;
        var_int_arr_D = nArray;
    }

    public static p a() {
        if (var_a_p_a == null) {
            var_a_p_a = new p();
        }
        return var_a_p_a;
    }

    public p() {
        aO = true;
        Image image = af.b("/radar/17.png");
        Image image2 = af.b("/radar/3.png");
        Image image3 = af.b("/radar/23.png");
        k = new bM(image, 28, 28);
        l = new bM(image2, 30, 30);
        b = new bM(image3, 11, 11);
        s = af.b("/radar/0.png");
        u = af.b("/radar/1.png");
        v = af.b("/radar/2.png");
        t = af.b("/radar/17.png");
        w = af.b("/radar/4.png");
        x = af.b("/radar/5.png");
        y = af.b("/radar/6.png");
        var_javax_microedition_lcdui_Image_arr_a = new Image[7];
        int n2 = 0;
        while (n2 < 7) {
            p.var_javax_microedition_lcdui_Image_arr_a[n2] = af.b("/radar/" + (n2 + 7) + ".png");
            ++n2;
        }
        z = af.b("/radar/14.png");
        A = af.b("/radar/15.png");
        var_javax_microedition_lcdui_Image_B = af.b("/radar/16.png");
        t = af.b("/radar/18.png");
        var_javax_microedition_lcdui_Image_D = af.b("/radar/19.png");
        var_javax_microedition_lcdui_Image_E = af.b("/radar/20.png");
        F = af.b("/radar/21.png");
        var_javax_microedition_lcdui_Image_C = af.b("/radar/22.png");
        da = 200;
        db = 219;
        cY = ai_0.kb - (da + 40) / 2;
        cZ = ai_0.kc - db / 2;
        de = cY + da - 81;
        df = cZ + 29;
        dg = 120;
        dh = 80;
        e = new int[][]{{cY + 34, cZ + db - 42}, {cY + da / 2 - w.getWidth() / 2, cZ + db / 2 + 33}, {cY + da - 41, cZ + db - 42}};
        f = new int[][]{{cY + 25, cZ + db - 82}, {cY + 57, cZ + db - 62}, {cY + da / 2 - 14, cZ + db - 102}, {cY + da - 57 - 28, cZ + db - 62}, {cY + da - 25 - 28, cZ + db - 82}};
        this.var_int_arr_E = new int[2];
        this.dj = 0;
        dc = cY + 73;
        dd = cZ + db / 2 + 5;
        di = cZ + db - 22;
        var_int_arr_B = new int[]{cY + da / 2 - 8 - 80, cY + da / 2 - 8, cY + da / 2 - 8 + 80};
        var_int_arr_C = new int[3];
        this.dp = df + 10 + 70;
        this.dq = 0;
        m = new O("");
        n = new O("");
        this.dk = 1;
        this.dl = 2;
    }

    public final void a(O o, int n2, int n3) {
        bJ = 0;
        m = o;
        dn = n2;
        this.dk = 1;
        this.dm = 2;
        this.at();
        aO = true;
        p.as();
        this.dl = aO ? o.size() / 5 + (o.size() % 5 > 0 ? 1 : 0) : n.size() / 5 + (n.size() % 5 > 0 ? 1 : 0);
    }

    public static void c(int n2, int n3) {
        dn = n2;
    }

    public static void as() {
        n = new O("");
        int n2 = 0;
        while (n2 < m.size()) {
            I i = (I)m.elementAt(n2);
            if (i != null && i.I == 1) {
                n.b(i);
            }
            ++n2;
        }
    }

    private void at() {
        bJ = 0;
        O o = n;
        if (aO) {
            o = m;
        }
        int n2 = (this.dk - 1) * 5;
        int n3 = n2 + 5;
        int n4 = n2;
        while (n4 < n3) {
            if (n4 >= o.size()) {
                p.var_int_arr_D[n4 - n2] = -1;
            } else {
                I i = (I)o.elementAt(n4);
                if (i != null) {
                    p.var_int_arr_D[n4 - n2] = i.fr;
                }
            }
            ++n4;
        }
        aZ.a();
        ah.s(29, 50);
    }

    public final void void_d() {
        try {
            if (dh < 80 && (dh += 4) > 80) {
                dh = 80;
            }
            this.var_a_I_a = I.a(n, var_int_arr_D[this.dm]);
            if (aO) {
                this.var_a_I_a = I.a(m, var_int_arr_D[this.dm]);
            }
            am.a_am_a().void_d();
            if (ai_0.jW % 10 < 6) {
                if (ai_0.jW % 2 == 0) {
                    --this.dj;
                }
            } else {
                this.dj = 0;
            }
            if (this.var_a_I_a != null) {
                int n2 = this.var_a_I_a.E * 100 / this.var_a_I_a.F;
                this.dq = n2 * var_javax_microedition_lcdui_Image_D.getHeight() / 100;
                n2 = dn * 100 / m.size();
                this.cfr_renamed_0 = n2 * F.getWidth() / 100;
                return;
            }
        }
        catch (Exception exception) {
            System.out.println("-upd-radaScr-null: " + exception.toString());
        }
    }

    public final void ak() {
        if (!aU.eV) {
            if (ai_0.cj && !bw_0.a().fO && !ai_0.var_a_aD_a.ew) {
                p p2 = this;
                if (!ai_0.cn) {
                    p.var_int_arr_C[0] = 0;
                    p.var_int_arr_C[1] = 0;
                    p.var_int_arr_C[2] = 0;
                    this.var_int_arr_E[0] = 0;
                    this.var_int_arr_E[1] = 0;
                } else {
                    int n2 = 0;
                    while (n2 < 5) {
                        if (ai_0.a(f[n2][0], f[n2][1], 30, 30) && ai_0.cn && ai_0.co && n2 != p2.dm) {
                            p2.dm = n2;
                            p2.at();
                        }
                        ++n2;
                    }
                    if (ai_0.a(e[0][0] - 5, e[0][1] - 5, 20, 20)) {
                        if (ai_0.cm) {
                            p2.var_int_arr_E[0] = 1;
                        }
                        if (ai_0.cn && ai_0.co) {
                            p2.h(0);
                            p2.var_int_arr_E[0] = 0;
                        }
                    }
                    if (ai_0.a(e[2][0] - 5, e[2][1] - 5, 20, 20)) {
                        if (ai_0.cm) {
                            p2.var_int_arr_E[1] = 1;
                        }
                        if (ai_0.cn && ai_0.co) {
                            p2.h(1);
                            p2.var_int_arr_E[1] = 0;
                        }
                    }
                    n2 = 0;
                    while (n2 < var_int_arr_B.length) {
                        if (ai_0.a(var_int_arr_B[n2] - 5, di - 5, 20, 20)) {
                            if (ai_0.cm) {
                                p.var_int_arr_C[n2] = 1;
                            }
                            if (ai_0.cn && ai_0.co) {
                                p2.g(n2);
                                p.var_int_arr_C[n2] = 0;
                            }
                        }
                        ++n2;
                    }
                }
                if (ai_0.a(de, 0, dg, df + dh)) {
                    if (ai_0.cp) {
                        if (p2.bL == 0) {
                            p2.bL = ai_0.jR;
                        }
                        p2.bK = p2.bL - ai_0.jR;
                        if (p2.bK != 0) {
                            bJ += p2.bK;
                            p2.bL = ai_0.jR;
                        }
                        if (bJ < 0) {
                            bJ = 0;
                        }
                        if (bJ > p2.var_a_I_a.d.bz) {
                            bJ = p2.var_a_I_a.d.bz;
                        }
                    } else {
                        p2.bL = 0;
                        p2.bL = 0;
                    }
                }
            }
            if (ai_0.var_boolean_arr_d[8]) {
                ai_0.var_boolean_arr_d[8] = false;
                this.c(1);
            }
            if (ai_0.var_boolean_arr_d[2]) {
                ai_0.var_boolean_arr_d[2] = false;
                this.c(-1);
            }
            if (ai_0.var_boolean_arr_d[4]) {
                ai_0.var_boolean_arr_d[4] = false;
                this.i(1);
            }
            if (ai_0.var_boolean_arr_d[6]) {
                ai_0.var_boolean_arr_d[6] = false;
                this.i(0);
            }
            if (ai_0.var_boolean_arr_d[12]) {
                ai_0.var_boolean_arr_d[12] = false;
                this.g(0);
            }
            if (ai_0.var_boolean_arr_d[5]) {
                ai_0.var_boolean_arr_d[5] = false;
                this.g(1);
            }
            if (ai_0.var_boolean_arr_d[13]) {
                this.g(2);
            }
            ai_0.cw();
        }
    }

    private void g(int n2) {
        if (n2 == 0) {
            aO = !aO;
            this.dk = 1;
            this.dm = 0;
            this.dl = aO ? m.size() / 5 + (m.size() % 5 > 0 ? 1 : 0) : n.size() / 5 + (n.size() % 5 > 0 ? 1 : 0);
            this.at();
            dh = 0;
        } else if (n2 == 1) {
            if (this.var_a_I_a != null) {
                aY.a().r(1, this.var_a_I_a.fr);
            }
        } else if (n2 == 2) {
            am.a_am_a().al();
        }
        aZ.a();
        ah.s(28, 50);
    }

    private void h(int n2) {
        this.dl = aO ? m.size() / 5 + (m.size() % 5 > 0 ? 1 : 0) : n.size() / 5 + (n.size() % 5 > 0 ? 1 : 0);
        int n3 = this.dk;
        if (n2 == 0) {
            if (this.dk == 1) {
                return;
            }
            if (--n3 <= 0) {
                n3 = 1;
            }
        } else {
            if (this.dk == this.dl) {
                return;
            }
            if (++n3 > this.dl) {
                n3 = this.dl;
            }
        }
        if (n3 != this.dk) {
            this.dk = n3;
            this.at();
        }
    }

    private void c(int n2) {
        if ((bJ += n2 * 12) < 0) {
            bJ = 0;
        }
        if (bJ > this.var_a_I_a.d.bz) {
            bJ = this.var_a_I_a.d.bz;
        }
    }

    private void i(int n2) {
        int n3 = this.dm;
        int n4 = this.dk;
        n3 = n2 == 0 ? ++n3 : --n3;
        if (n3 >= var_int_arr_D.length) {
            if (this.dk < this.dl) {
                n3 = 0;
                ++n4;
            } else {
                n3 = var_int_arr_D.length - 1;
            }
        }
        if (n3 < 0) {
            if (this.dk > 1) {
                n3 = var_int_arr_D.length - 1;
                --n4;
            } else {
                n3 = 0;
            }
        }
        if (n3 != this.dm) {
            this.dm = n3;
            bJ = 0;
            dh = 0;
        }
        if (n4 != this.dk) {
            this.dk = n4;
            this.at();
        }
    }

    public final void a(q_0 q_02) {
        try {
            int n2;
            int n3;
            am.a_am_a().a(q_02);
            q_02.e(-am.kZ, -am.la);
            q_02.e(0, ai_0.ko);
            am.au(q_02);
            q_02.a(s, cY, cZ, 0);
            q_02.a(var_javax_microedition_lcdui_Image_E, cY + da / 2 - af.e(var_javax_microedition_lcdui_Image_E) / 2, cZ - af.f(var_javax_microedition_lcdui_Image_E) / 2 - 2, 0);
            q_02.f(cY + da / 2 - af.e(var_javax_microedition_lcdui_Image_E) / 2 + 13, cZ - af.f(var_javax_microedition_lcdui_Image_E) / 2 + 3, this.cfr_renamed_0, af.f(var_javax_microedition_lcdui_Image_E));
            q_02.a(F, cY + da / 2 - af.e(var_javax_microedition_lcdui_Image_E) / 2 + 13, cZ - af.f(var_javax_microedition_lcdui_Image_E) / 2 + 3, 0);
            am.au(q_02);
            q_02.a(var_javax_microedition_lcdui_Image_B, var_int_arr_B[0], di + var_int_arr_C[0], 0);
            q_02.a(y, var_int_arr_B[1], di + var_int_arr_C[1], 0);
            q_02.a(A, var_int_arr_B[2], di + var_int_arr_C[2], 0);
            if (aO) {
                q_02.a(z, 0, 0, 17, 17, 0, var_int_arr_B[1], di + var_int_arr_C[1], 0);
            } else {
                q_02.a(z, 0, 0, 17, 17, 1, var_int_arr_B[1], di + var_int_arr_C[1], 0);
            }
            if (this.var_a_I_a != null) {
                q_02.f(cY + 30, cZ + 13, da - 60, db / 2);
                n3 = dd;
                n2 = dc;
                I i = this.var_a_I_a;
                ++this.var_a_I_a.fu;
                if (i.fu > i.Y.length - 1) {
                    i.fu = 0;
                }
                if (!BrolyZCollection500.drawCard(i, q_02, n2, n3)) {
                    if (i.G == 0) {
                        if (a.m.var_a_A_arr_a[i.e.cG] != null) {
                            if (a.m.var_a_A_arr_a[i.e.cG].d != null) {
                                a.m.var_a_A_arr_a[i.e.cG].d.c(q_02, i.Y[i.fu], n2, n3, 0, 0);
                            } else if (i.L - ai_0.var_long_P < 0L) {
                                i.L = ai_0.var_long_P + 1500L;
                                i.e.ao();
                            }
                        }
                    } else if (i.k != null) {
                        i.k.a(q_02, n2, n3, 1, i.Y[i.fu], true);
                    }
                }
                am.au(q_02);
                bP.d.a(q_02, String.valueOf(this.var_a_I_a.H > 0 ? "Lv." + this.var_a_I_a.H + " " : "") + this.var_a_I_a.z, cY + da / 2, cZ + 15, 2);
                bP.s.a(q_02, "no." + this.var_a_I_a.fs, cY + 30, df - 2, 0);
                q_02.a(var_javax_microedition_lcdui_Image_C, cY + 36, df + 10, 0);
                q_02.f(cY + 36, this.dp - this.dq, 7, this.dq);
                q_02.a(var_javax_microedition_lcdui_Image_D, cY + 36, df + 10, 0);
                am.au(q_02);
                q_02.a(var_javax_microedition_lcdui_Image_arr_a[this.var_a_I_a.D], cY + 39 - 5 + 14, df + 12, 0);
            }
            q_02.f(de, df, dg + 5, dh + 8);
            if (this.var_a_I_a != null) {
                q_02.a(t, de, df, 0);
            }
            am.au(q_02);
            q_02.f(de, df + 1, dg, dh + 5);
            if (this.var_a_I_a != null && this.var_a_I_a.d != null && this.var_a_I_a.d.var_java_lang_String_arr_b != null) {
                this.var_a_I_a.d.a(q_02, bJ);
            }
            am.au(q_02);
            if (!aO && n.size() > 5 || aO) {
                if (this.dk > 1) {
                    q_02.a(u, e[0][0], e[0][1] + this.var_int_arr_E[0], 0);
                }
                if (this.dk < this.dl) {
                    q_02.a(v, e[2][0], e[2][1] + this.var_int_arr_E[1], 0);
                }
            }
            n3 = 0;
            while (n3 < var_int_arr_D.length) {
                n2 = 0;
                int n4 = 0;
                int n5 = 0;
                if (n3 == this.dm) {
                    n2 = this.dj;
                    n4 = -10;
                    n5 = 1;
                    q_02.a(w, f[n3][0] + 10, f[n3][1] + this.dj + 29 + -10, 0);
                }
                I i = I.a(n, var_int_arr_D[n3]);
                if (aO) {
                    i = I.a(m, var_int_arr_D[n3]);
                }
                if (i != null) {
                    k.a(i.D, f[n3][0], f[n3][1] + n2 + n4, 0, 0, q_02);
                    CollectionPortrait503.drawSlot(q_02, i.ft, f[n3][0] + 14, f[n3][1] + 14 + n2 + n4, 0, bp_0.se, i);
                    i.d(q_02, f[n3][0], f[n3][1] + n2 + n4);
                    if (i.H == 0) {
                        q_02.a(x, f[n3][0], f[n3][1] + n2 + n4, 0);
                    }
                    if (n3 == this.dm) {
                        k.a(7, f[n3][0], f[n3][1] + n2 + n4, 0, 0, q_02);
                    }
                    if (i.I == 1) {
                        k.a(8, f[n3][0], f[n3][1] + n2 + n4, 0, 0, q_02);
                    }
                } else {
                    l.a(n5, f[n3][0] - 1, f[n3][1] - 1 + n2 + n4, 0, 0, q_02);
                }
                ++n3;
            }
        }
        catch (Exception exception) {
            System.out.println("-paint-radaScr-null: " + exception.toString());
        }
    }

    public final void al() {
        am.cH = true;
        super.al();
    }
}

