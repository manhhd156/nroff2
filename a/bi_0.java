/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.D;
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
import a.l_0;
import a.m;
import a.n;
import a.q_0;
import a.u_0;
import javax.microedition.lcdui.Image;

/*
 * Renamed from a.bi
 */
public final class bi_0
extends m
implements aV {
    private static Image bP = af.b("/mainImage/shadowBig.png");
    private static bq_0 e;
    public int qp;
    public boolean fq;
    private int qq;
    private int qr;
    private boolean fr;
    private int qs;
    private boolean fs = true;
    private int qt;
    private int qu;
    private boolean ft;
    private boolean fu;
    private int qv;
    private int qw;
    private c_0[] var_a_c_0_arr_d;
    private long[] var_long_arr_d;
    private byte aF;
    private int[] bE;
    private int[] bF;
    private int[] bG;
    private int[] bH;
    private int[] bI;
    private int[] bJ;
    private int[] bK;
    private int[] bL;
    private int[] bM;
    private boolean fv;

    public final void ap() {
        e = null;
        e = new bq_0();
        String string = "/x" + q_0.fT + "/effectdata/" + 100 + "/data";
        try {
            e.v(string);
            bi_0.e.bW = af.c("/effectdata/100/img.png");
        }
        catch (Exception exception) {
            aY.a().K(this.cG);
        }
        this.cy = 2;
        this.cl = bi_0.e.sh;
        this.cm = bi_0.e.si;
    }

    public final void a(short s) {
        this.aD = true;
        this.t = s;
    }

    public final void void_b() {
        this.aD = false;
    }

    public bi_0(int n2, short s, short s2, int n3, long l2, long l3, int n4) {
        int[] nArray = new int[12];
        nArray[8] = 1;
        nArray[9] = 1;
        nArray[10] = 1;
        nArray[11] = 1;
        this.bE = nArray;
        this.bF = new int[]{37, 37, 37, 38, 38, 38, 39, 39, 40, 40, 40, 39, 39, 39, 38, 38, 38};
        int[] nArray2 = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 2, 2, 2};
        int[] nArray3 = new int[]{1, 1, 2, 2, 3, 3, 2};
        int[] nArray4 = new int[12];
        nArray4[2] = 34;
        nArray4[3] = 34;
        nArray4[4] = 35;
        nArray4[5] = 35;
        nArray4[6] = 36;
        nArray4[7] = 36;
        nArray4[8] = 2;
        nArray4[9] = 2;
        nArray4[10] = 1;
        nArray4[11] = 1;
        this.bG = nArray4;
        int[] nArray5 = new int[23];
        nArray5[3] = 4;
        nArray5[4] = 4;
        nArray5[5] = 6;
        nArray5[6] = 6;
        nArray5[7] = 9;
        nArray5[8] = 9;
        nArray5[9] = 10;
        nArray5[10] = 10;
        nArray5[11] = 13;
        nArray5[12] = 13;
        nArray5[13] = 15;
        nArray5[14] = 15;
        nArray5[15] = 17;
        nArray5[16] = 17;
        nArray5[17] = 19;
        nArray5[18] = 19;
        nArray5[19] = 21;
        nArray5[20] = 21;
        nArray5[21] = 23;
        nArray5[22] = 23;
        this.bH = nArray5;
        int[] nArray6 = new int[24];
        nArray6[2] = 1;
        nArray6[3] = 1;
        nArray6[4] = 4;
        nArray6[5] = 4;
        nArray6[6] = 6;
        nArray6[7] = 6;
        nArray6[8] = 8;
        nArray6[9] = 8;
        nArray6[10] = 25;
        nArray6[11] = 25;
        nArray6[12] = 26;
        nArray6[13] = 26;
        nArray6[14] = 28;
        nArray6[15] = 28;
        nArray6[16] = 30;
        nArray6[17] = 30;
        nArray6[18] = 32;
        nArray6[19] = 32;
        nArray6[20] = 2;
        nArray6[21] = 2;
        nArray6[22] = 1;
        nArray6[23] = 1;
        this.bI = nArray6;
        this.bJ = new int[]{37, 37, 5, 5, 7, 7, 11, 11, 14, 14, 16, 16, 18, 18, 20, 20, 22, 22, 24, 24};
        this.bK = new int[]{37, 37, 37, 38, 38, 5, 5, 7, 7, 11, 11, 27, 27, 29, 29, 31, 31, 33, 33, 38, 38};
        this.bL = new int[]{8, 8, 9, 9, 10, 10, 12, 12};
        int[] nArray7 = new int[24];
        nArray7[2] = 1;
        nArray7[3] = 1;
        nArray7[4] = 4;
        nArray7[5] = 4;
        nArray7[6] = 6;
        nArray7[7] = 6;
        nArray7[8] = 8;
        nArray7[9] = 8;
        nArray7[10] = 25;
        nArray7[11] = 25;
        nArray7[12] = 26;
        nArray7[13] = 26;
        nArray7[14] = 28;
        nArray7[15] = 28;
        nArray7[16] = 30;
        nArray7[17] = 30;
        nArray7[18] = 32;
        nArray7[19] = 32;
        nArray7[20] = 2;
        nArray7[21] = 2;
        nArray7[22] = 1;
        nArray7[23] = 1;
        this.bM = nArray7;
        byte[] byArray = new byte[]{-1, 1};
        this.cC = this.cp = s + 20;
        short s3 = s2;
        this.cq = s3;
        this.cD = s3;
        this.cF = n2;
        this.var_long_B = l2;
        this.var_long_C = l3;
        this.cG = 70;
        this.aW = 100;
        this.aq();
        if (n4 == 0) {
            e = null;
            e = new bq_0();
            String string = "/x" + q_0.fT + "/effectdata/" + 101 + "/data";
            try {
                e.v(string);
                bi_0.e.bW = af.c("/effectdata/101/img.png");
            }
            catch (Exception exception) {
                aY.a().K(this.cG);
            }
            this.cl = bi_0.e.sh;
            this.cm = bi_0.e.si;
        }
        if (n4 == 1) {
            this.ap();
        }
        if (n4 == 2) {
            this.ap();
            this.fq = true;
        }
        this.cy = 2;
    }

    public final void a(int[] nArray) {
        ++this.qt;
        if (this.qt > nArray.length - 1) {
            this.qt = 0;
        }
        this.qu = nArray[this.qt];
    }

    public final void void_c() {
    }

    public final void void_d() {
        if (this.boolean_c()) {
            bi_0 bi_02 = this;
            byte by2 = ba.aA;
            this.qq = this.cp;
            this.qs = 0;
            if (this.qr > 0 && !ba.c(this.qq, this.qr, 2)) {
                if (ba.g(this.qq / by2, this.qr / by2) == 0) {
                    this.fr = true;
                } else if (ba.g(this.qq / by2, this.qr / by2) != 0 && !ba.c(this.qq, this.qr, 2)) {
                    this.qq = this.cp;
                    this.qr = this.cq;
                    this.fr = false;
                }
                while (bi_02.fr && bi_02.qs < 10) {
                    ++bi_02.qs;
                    bi_02.qr += 24;
                    if (!ba.c(bi_02.qq, bi_02.qr, 2)) continue;
                    if (bi_02.qr % 24 == 0) break;
                    bi_02.qr -= bi_02.qr % 24;
                    break;
                }
            }
            switch (this.cy) {
                case 0: 
                case 1: {
                    this.a(this.fq ? this.bF : this.bE);
                    if (ai_0.jW % 5 == 0) {
                        ax_0.h(167, u_0.b(this.cp - 30, this.cp + 30), u_0.b(this.int_b() + 20, this.int_b() + 40), 1);
                    }
                    if (this.cp == this.cC && this.cq == this.cD) break;
                    this.cp += (this.cC - this.cp) / 4;
                    this.cq += (this.cD - this.cq) / 4;
                    break;
                }
                case 2: {
                    this.a(this.fq ? this.bF : this.bE);
                    if (this.cp != this.cC || this.cq != this.cD) {
                        this.cp += (this.cC - this.cp) / 4;
                        this.cq += (this.cD - this.cq) / 4;
                    }
                    return;
                }
                case 3: {
                    this.f();
                    return;
                }
                case 4: {
                    this.cE = 0;
                    if (this.ft) {
                        ++this.qv;
                        this.cq -= this.qv;
                        this.a(this.bL);
                        if (this.cq <= -500) {
                            this.ft = false;
                            this.fu = true;
                            this.qv = 0;
                        }
                    }
                    if (this.fu) {
                        this.cp = this.qp;
                        this.qv += 2;
                        this.cq += this.qv;
                        this.a(this.bM);
                        if (this.cq > this.cD) {
                            this.cq = this.cD;
                            this.fu = false;
                            this.qv = 0;
                            this.cy = 2;
                            am.mf = 10;
                            this.fv = true;
                        }
                    }
                    return;
                }
                case 5: {
                    this.cE = 0;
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
        this.qt = 0;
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

    public final void eD() {
        this.cy = 4;
        this.ft = true;
    }

    public final void b(c_0[] c_0Array, long[] lArray, byte by2) {
        this.var_a_c_0_arr_d = c_0Array;
        this.var_long_arr_d = lArray;
        this.aF = by2;
        this.qt = 0;
        if (by2 < 3) {
            this.cy = 3;
        }
        if (by2 == 3) {
            this.ft = true;
            this.cy = 4;
        }
        if (by2 == 4) {
            int n2 = 0;
            while (n2 < this.var_a_c_0_arr_d.length) {
                this.var_a_c_0_arr_d[n2].a(this.var_long_arr_d[n2], 0L, false, false);
                ++n2;
            }
        }
        if (by2 == 7) {
            this.cy = 3;
        }
    }

    public final void f() {
        int n2;
        if (this.aF == 7) {
            if (this.qt > 8) {
                this.qt = 8;
            }
            this.a(this.bG);
            if (ai_0.jW % 4 == 0) {
                ax_0.h(70, this.cp + (this.cw == 1 ? 15 : -15), this.cq - 40, 1);
            }
        }
        if (this.aF == 0) {
            if (this.qt == this.bG.length - 1) {
                this.cy = 2;
            }
            this.cw = this.cp < this.var_a_c_0_arr_d[0].var_int_p ? 1 : -1;
            this.a(this.bG);
            if (this.qt == 8) {
                n2 = 0;
                while (n2 < this.var_a_c_0_arr_d.length) {
                    a.n.a(this.cp + (this.cw == 1 ? 45 : -45), this.cq - 30, true, this.var_long_arr_d[n2], 0L, this.var_a_c_0_arr_d[n2], 24);
                    ++n2;
                }
            }
        }
        if (this.aF == 1) {
            if (this.qt == (this.fq ? this.bJ.length - 1 : this.bH.length - 1)) {
                this.cy = 2;
            }
            this.cw = this.cp < this.var_a_c_0_arr_d[0].var_int_p ? 1 : -1;
            this.a(this.fq ? this.bJ : this.bH);
            this.cp += (this.var_a_c_0_arr_d[0].var_int_p - this.cp) / 4;
            this.cq += (this.var_a_c_0_arr_d[0].var_int_q - this.cq) / 4;
            if (this.qt == 18) {
                n2 = 0;
                while (n2 < this.var_a_c_0_arr_d.length) {
                    this.var_a_c_0_arr_d[n2].a(this.var_long_arr_d[n2], 0L, false, false);
                    ax_0.h(102, this.var_a_c_0_arr_d[n2].var_int_p, this.var_a_c_0_arr_d[n2].var_int_q, 1);
                    ++n2;
                }
            }
        }
        if (this.aF == 2) {
            if (this.qt == (this.fq ? this.bK.length - 1 : this.bI.length - 1)) {
                this.cy = 2;
            }
            this.cw = this.cp < this.var_a_c_0_arr_d[0].var_int_p ? 1 : -1;
            this.a(this.fq ? this.bK : this.bI);
            if (this.qt == 13) {
                am.mf = 10;
                this.fv = true;
                n2 = 0;
                while (n2 < this.var_a_c_0_arr_d.length) {
                    this.var_a_c_0_arr_d[n2].a(this.var_long_arr_d[n2], 0L, false, false);
                    ++n2;
                }
            }
        }
    }

    public final void g() {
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
        if (e != null && !this.M) {
            if (this.aq) {
                if (!this.aD) {
                    e.c(q_02, this.qu, this.bu, this.bv, this.cw == 1 ? 0 : 1, 2);
                } else {
                    aq_0.b(q_02, this.t, this.bu, this.bv, this.cw == 1 ? 0 : 2, 33);
                }
            } else {
                if (this.fs && this.cy != 0) {
                    q_02.a(bP, this.qq, this.cD, 3);
                    q_02.f(am.kZ, am.la - ai_0.ko, am.kO, am.kP + 2 * ai_0.ko);
                }
                q_02.e(0, ai_0.ko);
                if (!this.aD) {
                    e.c(q_02, this.qu, this.cp, this.cq, this.cw == 1 ? 0 : 1, 2);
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
                if (this.fv) {
                    ++this.qw;
                    l_0.b(new D(this.aF == 2 ? 19 : 22, this.cp + this.qw * 50, this.cq + 25, 2, 1, -1));
                    l_0.b(new D(this.aF == 2 ? 19 : 22, this.cp - this.qw * 50, this.cq + 25, 2, 1, -1));
                    if (this.qw == 50) {
                        this.qw = 0;
                        this.fv = false;
                    }
                }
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
        this.qt = 0;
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
        return this.fq ? this.cq - 20 : this.cq - 60;
    }

    public final int int_c() {
        return 40;
    }

    public final int int_d() {
        return 60;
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
}

