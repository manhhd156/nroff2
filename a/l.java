/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.D;
import a.af;
import a.ai_0;
import a.am;
import a.bq_0;
import a.c_0;
import a.l_0;
import a.q_0;
import a.u_0;

public final class l
extends c_0 {
    private static bq_0 var_a_bq_0_b;
    private static bq_0 var_a_bq_0_c;
    private int j = 0;
    private int ct;
    private boolean aC;
    private D var_a_D_c;
    private c_0 var_a_c_0_e;
    private int var_int_e;
    private int f;
    private c_0[] a;
    private long[] var_long_arr_b;
    private int cu;
    private int[] t;
    private int[] var_int_arr_u;
    private int[] v;
    private int[] w;
    private int[][] var_int_arr_arr_c;
    private byte var_byte_u;
    private int k;
    private int cv;

    public final void f(int n2) {
        this.var_a_D_c = new D(105, this.var_int_p, this.var_int_q + 20, 2, 1, -1);
        l_0.b(this.var_a_D_c);
        this.var_a_c_0_e = n2 == c_0.a_c_0_a().var_int_y ? c_0.a_c_0_a() : a.am.a_c_0_a(n2);
    }

    public final void a(int[] nArray) {
        if (this.var_byte_u == 0) {
            if (this.j == 11) {
                this.aC = true;
                l_0.b(new D(19, this.var_int_p, this.var_int_q + 20, 2, 1, -1));
            }
            if (this.j >= nArray.length - 1) {
                this.var_byte_u = (byte)2;
                return;
            }
        }
        if (this.var_byte_u == 1 && this.j == nArray.length - 1) {
            this.var_byte_u = (byte)3;
            this.var_int_q -= 15;
        } else {
            ++this.j;
            if (this.j > nArray.length - 1) {
                this.j = 0;
            }
            this.k = nArray[this.j];
        }
    }

    public l() {
        int[] nArray = new int[30];
        nArray[2] = 1;
        nArray[3] = 1;
        nArray[4] = 2;
        nArray[5] = 2;
        nArray[6] = 3;
        nArray[7] = 3;
        nArray[8] = 4;
        nArray[9] = 4;
        nArray[10] = 5;
        nArray[11] = 5;
        nArray[12] = 5;
        nArray[13] = 5;
        nArray[14] = 5;
        nArray[15] = 5;
        nArray[16] = 5;
        nArray[17] = 5;
        nArray[18] = 5;
        nArray[19] = 5;
        nArray[20] = 5;
        nArray[21] = 5;
        nArray[22] = 5;
        nArray[23] = 5;
        nArray[24] = 5;
        nArray[25] = 5;
        nArray[26] = 5;
        nArray[27] = 5;
        nArray[28] = 5;
        nArray[29] = 5;
        this.t = nArray;
        int[] nArray2 = new int[15];
        nArray2[2] = 6;
        nArray2[3] = 6;
        nArray2[4] = 7;
        nArray2[5] = 7;
        nArray2[6] = 8;
        nArray2[7] = 8;
        nArray2[8] = 9;
        nArray2[9] = 9;
        nArray2[10] = 9;
        nArray2[11] = 9;
        nArray2[12] = 9;
        nArray2[13] = 10;
        nArray2[14] = 10;
        this.var_int_arr_u = nArray2;
        int[] nArray3 = new int[26];
        nArray3[2] = 1;
        nArray3[3] = 1;
        nArray3[4] = 2;
        nArray3[5] = 2;
        nArray3[6] = 3;
        nArray3[7] = 3;
        nArray3[8] = 4;
        nArray3[9] = 4;
        nArray3[10] = 5;
        nArray3[11] = 5;
        nArray3[12] = 6;
        nArray3[13] = 6;
        nArray3[14] = 7;
        nArray3[15] = 7;
        nArray3[16] = 8;
        nArray3[17] = 8;
        nArray3[18] = 9;
        nArray3[19] = 9;
        nArray3[20] = 10;
        nArray3[21] = 10;
        nArray3[22] = 11;
        nArray3[23] = 11;
        nArray3[24] = 12;
        nArray3[25] = 12;
        this.v = nArray3;
        this.w = new int[]{13, 13, 14, 14, 15, 15, 16, 16};
        this.var_int_arr_arr_c = new int[][]{this.t, this.var_int_arr_u, this.v, this.w};
        this.var_byte_u = (byte)-1;
        var_a_bq_0_b = null;
        var_a_bq_0_b = new bq_0();
        String string = "/x" + q_0.fT + "/effectdata/" + 102 + "/data";
        try {
            var_a_bq_0_b.v(string);
            a.l.var_a_bq_0_b.bW = af.c("/effectdata/102/img.png");
        }
        catch (Exception exception) {}
        var_a_bq_0_c = null;
        var_a_bq_0_c = new bq_0();
        string = "/x" + q_0.fT + "/effectdata/" + 103 + "/data";
        try {
            var_a_bq_0_c.v(string);
            a.l.var_a_bq_0_c.bW = af.c("/effectdata/103/img.png");
        }
        catch (Exception exception) {}
    }

    public final void a(byte by2, short s, short s2, c_0[] c_0Array, long[] lArray) {
        this.var_byte_u = by2;
        this.var_int_e = s;
        this.f = s2;
        this.ct = this.var_int_x;
        this.var_int_x = this.var_int_e > this.var_int_p ? 1 : -1;
        this.a = c_0Array;
        this.var_long_arr_b = lArray;
    }

    public final void void_d() {
        if (this.var_a_c_0_e != null) {
            if (this.var_a_D_c.eE >= 30) {
                this.var_a_D_c.eG += (this.var_int_p - this.var_a_D_c.eG) / 4;
                this.var_a_D_c.eH += (this.var_int_q - this.var_a_D_c.eH) / 4;
                this.var_a_c_0_e.var_int_p = this.var_a_D_c.eG;
                this.var_a_c_0_e.var_int_q = this.var_a_D_c.eH;
                this.var_a_c_0_e.var_boolean_T = true;
            } else {
                this.var_a_D_c.eN = this.var_a_D_c.eG > this.var_a_c_0_e.var_int_p ? 1 : 0;
                this.var_a_D_c.eG += (this.var_a_c_0_e.var_int_p - this.var_a_D_c.eG) / 3;
                this.var_a_D_c.eH += (this.var_a_c_0_e.var_int_q - this.var_a_D_c.eH) / 3;
            }
        }
        if (this.var_byte_u == -1) {
            super.void_d();
        } else {
            if (this.var_byte_u == 0 && this.aC && ai_0.jW % 2 == 0) {
                this.cu += this.var_int_e > this.var_int_p ? 30 : -30;
                D d2 = new D(103, this.var_int_p + this.cu, this.var_int_q + 20, 2, 1, -1);
                new D(103, this.var_int_p + this.cu, this.var_int_q + 20, 2, 1, -1).eN = this.var_int_e > this.var_int_p ? 0 : 1;
                l_0.b(d2);
                if (this.var_int_x == 1 && this.var_int_p + this.cu >= this.var_int_e || this.var_int_x == -1 && this.var_int_p + this.cu <= this.var_int_e) {
                    this.aC = false;
                    this.var_byte_u = (byte)-1;
                    this.cu = 0;
                    this.j = 0;
                    this.var_int_x = this.ct;
                    int n2 = 0;
                    while (n2 < this.a.length) {
                        this.a[n2].a(this.var_long_arr_b[n2], 0L, false, false);
                        ++n2;
                    }
                }
            }
            if (this.var_byte_u == 3) {
                this.var_int_e = this.a[this.cv].var_int_p;
                this.f = this.a[this.cv].var_int_q;
                this.var_int_p += (this.var_int_e - this.var_int_p) / 3;
                this.var_int_q += (this.f - this.var_int_q) / 3;
                if (ai_0.jW % 5 == 0) {
                    l_0.b(new D(19, this.var_int_p, this.var_int_q, 2, 1, -1));
                }
                if (u_0.j(this.var_int_p - this.var_int_e) <= 20 && u_0.j(this.var_int_q - this.f) <= 20) {
                    this.var_int_p = this.var_int_e;
                    this.var_int_q = this.f;
                    this.a[this.cv].a(this.var_long_arr_b[this.cv], 0L, false, false);
                    ++this.cv;
                    if (this.cv == this.a.length) {
                        this.var_byte_u = (byte)-1;
                        this.cv = 0;
                    }
                }
            }
        }
    }

    public final void c(q_0 q_02) {
        if (this.var_byte_u == -1) {
            super.c(q_02);
        } else {
            this.f(q_02);
            q_02.e(0, ai_0.ko);
            this.a(this.var_int_arr_arr_c[this.var_byte_u]);
            if (this.var_byte_u != 0 && this.var_byte_u != 1) {
                var_a_bq_0_c.c(q_02, this.k, this.var_int_p, this.var_int_q + this.aw, this.var_int_x == 1 ? 0 : 1, 2);
            } else {
                var_a_bq_0_b.c(q_02, this.k, this.var_int_p, this.var_int_q + this.aw, this.var_int_x == 1 ? 0 : 1, 2);
            }
            q_02.e(0, -ai_0.ko);
        }
    }
}

