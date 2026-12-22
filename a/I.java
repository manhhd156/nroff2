/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.H;
import a.O;
import a.aA;
import a.aJ;
import a.ai_0;
import a.bP;
import a.c_0;
import a.d_0;
import a.m;
import a.p;
import a.q_0;
import a.u_0;

public final class I {
    public byte D;
    public byte E;
    public byte F;
    public byte G;
    public int fr;
    public int fs;
    public int ft;
    public String z;
    public String A;
    public byte H;
    public byte I;
    public c_0 k;
    public m e;
    public H[] a;
    int[] Y;
    int fu;
    long L;
    public d_0 d;
    private O u;

    public I() {
        int[] nArray = new int[10];
        nArray[5] = 1;
        nArray[6] = 1;
        nArray[7] = 1;
        nArray[8] = 1;
        nArray[9] = 1;
        this.Y = nArray;
        this.fu = 0;
        this.u = new O("");
    }

    public final void a(byte by2, byte by3) {
        this.E = by2;
        this.F = by3;
    }

    public final void d(byte by2) {
        this.H = by2;
        this.aG();
    }

    public final void e(byte by2) {
        this.I = by2;
        this.aG();
    }

    public static I a(O o, int n2) {
        if (o != null) {
            int n3 = 0;
            while (n3 < o.size()) {
                I i = (I)o.elementAt(n3);
                if (i != null && i.fr == n2) {
                    return i;
                }
                ++n3;
            }
        }
        return null;
    }

    public final void aG() {
        this.d = new d_0();
        String string = "";
        string = String.valueOf(string) + "\n|6|" + this.A;
        string = String.valueOf(string) + "\n--";
        if (this.a != null) {
            int n2 = 0;
            while (true) {
                int n3 = 0;
                int n4 = 0;
                while (n4 < this.a.length) {
                    if (!this.a[n4].b().equals("") && n2 == this.a[n4].C) {
                        ++n3;
                        break;
                    }
                    ++n4;
                }
                if (n3 == 0) break;
                string = n2 == 0 ? String.valueOf(string) + "\n|6|2|--" + aA.var_java_lang_String_au + "--" : String.valueOf(string) + "\n|6|2|--" + aA.at + " Lv." + n2 + "--";
                n4 = 0;
                while (n4 < this.a.length) {
                    String string2 = this.a[n4].b();
                    if (!string2.equals("") && n2 == this.a[n4].C) {
                        String string3 = "1";
                        if (this.H == 0) {
                            string3 = "2";
                        } else if (this.a[n4].C != 0) {
                            if (this.I == 0) {
                                string3 = "2";
                            } else if (this.H < this.a[n4].C) {
                                string3 = "2";
                            }
                        }
                        string = String.valueOf(string) + "\n|" + string3 + "|1|" + string2;
                    }
                    ++n4;
                }
                if (n3 == 0) continue;
                ++n2;
            }
        }
        d_0 d_02 = this.d;
        this.d.bw = p.dg;
        d_02.p = p.de;
        d_02.var_java_lang_String_arr_b = bP.k.a(string, d_02.bw - 8);
        d_02.bx = 10000000;
        d_02.var_a_bv_0_b = null;
        d_02.P = d_02.var_java_lang_String_arr_b.length * 12;
        d_02.var_int_q = p.df;
        d_02.bI = 10;
        d_02.bz = d_02.P - p.dh;
        if (d_02.bz < 0) {
            d_02.bz = 0;
        }
    }

    public final void d(q_0 q_02, int n2, int n3) {
        int n4;
        I i = this;
        if (this.E == this.F && this.u.size() == 0) {
            n4 = u_0.b(1, 5);
            int n5 = 0;
            while (n5 < n4) {
                aJ aJ2 = new aJ();
                new aJ().ob = u_0.b(5, 25);
                aJ2.oc = u_0.b(5, 25);
                aJ2.oe = n5 * u_0.b(0, 8);
                aJ2.of = 0;
                aJ2.od = -1;
                i.u.b(aJ2);
                ++n5;
            }
        }
        n4 = 0;
        while (n4 < this.u.size()) {
            aJ aJ3 = (aJ)this.u.elementAt(n4);
            if (aJ3 != null) {
                if (aJ3.of < aJ3.oe) {
                    ++aJ3.of;
                }
                if (aJ3.of >= aJ3.oe) {
                    aJ3.od = ai_0.jW / 3 % (p.b.tN + 1);
                    if (aJ3.od >= p.b.tN) {
                        this.u.o(n4);
                        --n4;
                    } else {
                        p.b.a(aJ3.od, n2 + aJ3.ob, n3 + aJ3.oc, 0, 3, q_02);
                    }
                }
            }
            ++n4;
        }
    }
}

