/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.aV;
import a.aY;
import a.af;
import a.ai_0;
import a.am;
import a.aq_0;
import a.ax_0;
import a.ba;
import a.bq_0;
import a.c_0;
import a.m;
import a.q_0;
import a.u_0;
import javax.microedition.lcdui.Image;

/*
 * Renamed from a.b
 */
public final class b_0
extends m
implements aV {
    private static Image var_javax_microedition_lcdui_Image_a;
    private static bq_0 var_a_bq_0_a;
    public int var_int_e;
    public int var_int_f;
    private int g;
    private int h;
    private boolean var_boolean_e;
    private int i;
    private boolean var_boolean_f = true;
    private int j;
    private int k;
    private c_0[] var_a_c_0_arr_a;
    private long[] var_long_arr_a;
    private byte var_byte_a;
    private int[] var_int_arr_a;
    private int[] b;
    private int[] c;
    private int[] d;

    static {
        var_javax_microedition_lcdui_Image_a = af.b("/mainImage/shadowBig.png");
        af.b("/mainImage/myTexture2dmobHP.png");
    }

    public final void a(short s) {
        this.aD = true;
        this.t = s;
    }

    public final void void_b() {
        this.aD = false;
    }

    public b_0(int n2, short s, short s2, int n3, long l2, long l3) {
        int[] nArray = new int[12];
        nArray[6] = 1;
        nArray[7] = 1;
        nArray[8] = 1;
        nArray[9] = 1;
        nArray[10] = 1;
        nArray[11] = 1;
        this.var_int_arr_a = nArray;
        int[] nArray2 = new int[12];
        nArray2[3] = 2;
        nArray2[4] = 2;
        nArray2[5] = 2;
        nArray2[6] = 3;
        nArray2[7] = 3;
        nArray2[8] = 3;
        nArray2[9] = 4;
        nArray2[10] = 4;
        nArray2[11] = 4;
        this.b = nArray2;
        int[] nArray3 = new int[12];
        nArray3[3] = 4;
        nArray3[4] = 4;
        nArray3[5] = 4;
        nArray3[6] = 5;
        nArray3[7] = 5;
        nArray3[8] = 5;
        nArray3[9] = 6;
        nArray3[10] = 6;
        nArray3[11] = 6;
        this.c = nArray3;
        int[] nArray4 = new int[17];
        nArray4[3] = 7;
        nArray4[4] = 7;
        nArray4[5] = 7;
        nArray4[6] = 8;
        nArray4[7] = 8;
        nArray4[8] = 8;
        nArray4[9] = 9;
        nArray4[10] = 9;
        nArray4[11] = 9;
        nArray4[12] = 10;
        nArray4[13] = 10;
        nArray4[14] = 10;
        nArray4[15] = 11;
        nArray4[16] = 11;
        this.d = nArray4;
        int[] nArray5 = new int[]{1, 1, 7, 7};
        byte[] byArray = new byte[]{-1, 1};
        this.cF = n2;
        this.cp = s + 20;
        this.cq = s2;
        this.var_int_e = this.cp;
        this.var_int_f = this.cq;
        this.var_long_C = l3;
        this.var_long_B = l2;
        this.cG = 71;
        this.aW = 100;
        this.aq();
        var_a_bq_0_a = null;
        var_a_bq_0_a = new bq_0();
        String string = "/x" + q_0.fT + "/effectdata/" + 108 + "/data";
        try {
            var_a_bq_0_a.v(string);
            b_0.var_a_bq_0_a.bW = af.c("/effectdata/108/img.png");
        }
        catch (Exception exception) {
            aY.a().K(this.cG);
        }
        this.cl = b_0.var_a_bq_0_a.sh;
        this.cm = b_0.var_a_bq_0_a.si;
        this.cy = 2;
    }

    public final void a(int[] nArray) {
        ++this.j;
        if (this.j > nArray.length - 1) {
            this.j = 0;
        }
        this.k = nArray[this.j];
    }

    public final void void_c() {
    }

    public final void void_d() {
        if (this.boolean_c()) {
            b_0 b_02 = this;
            byte by2 = ba.aA;
            this.g = this.cp;
            this.i = 0;
            if (this.h > 0 && !ba.c(this.g, this.h, 2)) {
                if (ba.g(this.g / by2, this.h / by2) == 0) {
                    this.var_boolean_e = true;
                } else if (ba.g(this.g / by2, this.h / by2) != 0 && !ba.c(this.g, this.h, 2)) {
                    this.g = this.cp;
                    this.h = this.cq;
                    this.var_boolean_e = false;
                }
                while (b_02.var_boolean_e && b_02.i < 10) {
                    ++b_02.i;
                    b_02.h += 24;
                    if (!ba.c(b_02.g, b_02.h, 2)) continue;
                    if (b_02.h % 24 == 0) break;
                    b_02.h -= b_02.h % 24;
                    break;
                }
            }
            switch (this.cy) {
                case 0: 
                case 1: {
                    this.a(this.var_int_arr_a);
                    if (ai_0.jW % 5 == 0) {
                        ax_0.h(167, u_0.b(this.cp - 20, this.cp + 20), u_0.b(this.cq - 40 + 20, this.cq - 40 + 40), 1);
                    }
                    if (this.cp == this.var_int_e && this.cq == this.var_int_f) break;
                    this.cp += (this.var_int_e - this.cp) / 4;
                    this.cq += (this.var_int_f - this.cq) / 4;
                    break;
                }
                case 2: {
                    this.a(this.var_int_arr_a);
                    if (this.cp != this.var_int_e || this.cq != this.var_int_f) {
                        this.cp += (this.var_int_e - this.cp) / 4;
                        this.cq += (this.var_int_f - this.cq) / 4;
                    }
                    return;
                }
                case 3: {
                    this.f();
                    return;
                }
                default: {
                    break;
                }
                case 5: {
                    this.cE = 0;
                    this.g();
                    return;
                }
                case 6: {
                    this.cE = 0;
                    ++this.cz;
                    this.cq += this.cz;
                    if (this.cq < this.cD) break;
                    this.cq = this.cD;
                    this.cz = 0;
                    this.cy = 5;
                    return;
                }
                case 7: {
                    return;
                }
            }
        }
    }

    public final void void_e() {
    }

    public final void a(c_0 c_02) {
        this.var_a_c_0_f = c_02;
        this.cz = 0;
        this.cA = 0;
        this.cy = 3;
        this.j = 0;
        this.cw = c_02.var_int_p > this.cp ? 1 : -1;
        int n2 = c_02.var_int_p;
        int n3 = c_02.var_int_q;
        if (u_0.j(n2 - this.cp) < this.cl << 1 && u_0.j(n3 - this.cq) < this.cm << 1) {
            this.cp = this.cp < n2 ? n2 - this.cl : n2 + this.cl;
            this.cB = 0;
        } else {
            this.cB = 1;
        }
    }

    final boolean boolean_a() {
        return this.cG >= 58 && this.cG <= 65 || this.cG == 67 || this.cG == 68;
    }

    public final void a(c_0[] c_0Array, long[] lArray, byte by2) {
        this.var_a_c_0_arr_a = c_0Array;
        this.var_long_arr_a = lArray;
        this.var_byte_a = by2;
        this.cy = 3;
    }

    public final void f() {
        int n2;
        if (this.var_byte_a == 3) {
            if (this.j == this.c.length - 1) {
                this.cy = 2;
            }
            this.cw = this.cp < this.var_a_c_0_arr_a[0].var_int_p ? 1 : -1;
            this.a(this.c);
            this.cp += (this.var_a_c_0_arr_a[0].var_int_p - this.cp) / 4;
            this.cq += (this.var_a_c_0_arr_a[0].var_int_q - this.cq) / 4;
            this.var_int_e = this.cp;
            if (this.j == 8) {
                n2 = 0;
                while (n2 < this.var_a_c_0_arr_a.length) {
                    this.var_a_c_0_arr_a[n2].a(this.var_long_arr_a[n2], 0L, false, false);
                    ax_0.h(102, this.var_a_c_0_arr_a[n2].var_int_p, this.var_a_c_0_arr_a[n2].var_int_q, 1);
                    ++n2;
                }
            }
        }
        if (this.var_byte_a == 4) {
            if (this.j == this.d.length - 1) {
                this.cy = 2;
            }
            this.cw = this.cp < this.var_a_c_0_arr_a[0].var_int_p ? 1 : -1;
            this.a(this.d);
            if (this.j == 8) {
                n2 = 0;
                while (n2 < this.var_a_c_0_arr_a.length) {
                    this.var_a_c_0_arr_a[n2].a(this.var_long_arr_a[n2], 0L, false, false);
                    ax_0.h(102, this.var_a_c_0_arr_a[n2].var_int_p, this.var_a_c_0_arr_a[n2].var_int_q, 1);
                    ++n2;
                }
            }
        }
    }

    public final void g() {
        this.a(this.b);
        this.cp += this.cp < this.var_int_e ? 2 : -2;
        this.cq = this.var_int_f;
        int n2 = this.cw = this.cp < this.var_int_e ? 1 : -1;
        if (u_0.j(this.cp - this.var_int_e) <= 1) {
            this.cp = this.var_int_e;
            this.cy = 2;
        }
    }

    public final boolean boolean_b() {
        if (this.cp < am.kZ) {
            return false;
        }
        if (this.cp > am.kZ + am.kO) {
            return false;
        }
        if (this.cq < am.la) {
            return false;
        }
        return this.cq > am.la + am.kP + 30 ? false : this.cy != 0;
    }

    public final boolean boolean_c() {
        return this.cy != 0;
    }

    public final boolean boolean_d() {
        return this.aI || this.var_byte_v > 0;
    }

    public final void a(q_0 q_02) {
        if (var_a_bq_0_a != null && !this.M) {
            if (this.aq) {
                if (!this.aD) {
                    var_a_bq_0_a.c(q_02, this.k, this.bu, this.bv, this.cw == 1 ? 0 : 1, 2);
                } else {
                    aq_0.b(q_02, this.t, this.bu, this.bv, this.cw == 1 ? 0 : 2, 33);
                }
            } else {
                if (this.var_boolean_f && this.cy != 0) {
                    q_02.a(var_javax_microedition_lcdui_Image_a, this.g, this.cD, 3);
                    q_02.f(am.kZ, am.la - ai_0.ko, am.kO, am.kP + 2 * ai_0.ko);
                }
                q_02.e(0, ai_0.ko);
                if (!this.aD) {
                    var_a_bq_0_a.c(q_02, this.k, this.cp, this.cq, this.cw == 1 ? 0 : 1, 2);
                } else {
                    aq_0.b(q_02, this.t, this.cp, this.cq - 9, this.cw == 1 ? 0 : 2, 33);
                }
                q_02.e(0, -ai_0.ko);
                int n2 = q_0.a(this.var_javax_microedition_lcdui_Image_n);
                int n3 = q_0.b(this.var_javax_microedition_lcdui_Image_n);
                int n4 = n2;
                int n5 = this.cp - n2;
                int n6 = this.cq - this.cm - 5;
                int n7 = (n2 << 1) * this.cL / 100;
                if (n7 > n2) {
                    if ((n7 -= n2) <= 0) {
                        n7 = 0;
                    }
                } else {
                    n4 = n7;
                    n7 = 0;
                }
                q_02.a(am.var_javax_microedition_lcdui_Image_bl, n5, n6, 20);
                q_02.a(am.var_javax_microedition_lcdui_Image_bl, n5 + n2, n6, 20);
                q_02.a(this.var_javax_microedition_lcdui_Image_n, 0, 0, n4, n3, 0, n5, n6, 20);
                q_02.a(this.var_javax_microedition_lcdui_Image_n, 0, 0, n7, n3, 0, n5 + n2, n6, 20);
            }
        }
    }

    public final void h() {
        this.var_long_B = 0L;
        this.var_long_B = 0L;
        this.cy = 1;
        this.cz = -3;
        this.cA = -this.cw;
        this.cB = 0;
    }

    public final void a(m m2) {
        this.var_a_c_0_f = null;
        this.cz = 0;
        this.cA = 0;
        this.cy = 3;
        this.j = 0;
        this.cw = m2.cp > this.cp ? 1 : -1;
        int n2 = m2.cp;
        int n3 = m2.cq;
        if (u_0.j(n2 - this.cp) < this.cl << 1 && u_0.j(n3 - this.cq) < this.cm << 1) {
            this.cp = this.cp < n2 ? n2 - this.cl : n2 + this.cl;
            this.cB = 0;
        } else {
            this.cB = 1;
        }
    }

    public final int int_a() {
        return this.cp;
    }

    public final int int_b() {
        return this.cq - 40;
    }

    public final int int_c() {
        return 40;
    }

    public final int int_d() {
        return 40;
    }

    public final void void_i() {
        if (this.cy == 5) {
            this.cy = 2;
            this.cB = 0;
            this.cA = 0;
            this.cz = 0;
        }
    }

    public final boolean boolean_e() {
        return this.cy == 0 || this.cy == 1;
    }

    public final void j() {
        if (this.bi != 0) {
            this.bi = 0;
        }
    }

    public final void k() {
    }

    public final void l() {
    }

    public final void b(short s) {
        this.var_int_e = s;
        this.cy = 5;
    }
}

