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
 * Renamed from a.bG
 */
public final class bg_0
extends m
implements aV {
    private static Image bZ = af.b("/mainImage/shadowBig.png");
    private static bq_0 var_a_bq_0_f;
    public int tv;
    public int tw;
    private int tx;
    private int ty;
    private boolean fU;
    private int tz;
    private boolean fV = true;
    private int tA;
    private int tB;
    private boolean fW;
    private int tC;
    private int tD;
    private c_0[] var_a_c_0_arr_f;
    private long[] var_long_arr_f;
    private byte aJ;
    private int[] cf;
    private int[] cg;
    private int[] ch;
    private int[] ci;
    private int[] cj;
    private boolean fX;

    static {
        af.b("/mainImage/myTexture2dmobHP.png");
    }

    public final void a(short s) {
        this.aD = true;
        this.t = s;
    }

    public final void void_b() {
        this.aD = false;
    }

    public bg_0(int n2, short s, short s2, int n3, long l2, long l3) {
        int[] nArray = new int[12];
        nArray[6] = 1;
        nArray[7] = 1;
        nArray[8] = 1;
        nArray[9] = 1;
        nArray[10] = 1;
        nArray[11] = 1;
        this.cf = nArray;
        int[] nArray2 = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 2, 2, 2};
        int[] nArray3 = new int[]{1, 1, 2, 2, 3, 3, 2};
        int[] nArray4 = new int[12];
        nArray4[3] = 7;
        nArray4[4] = 7;
        nArray4[5] = 7;
        nArray4[6] = 8;
        nArray4[7] = 8;
        nArray4[8] = 8;
        nArray4[9] = 9;
        nArray4[10] = 9;
        nArray4[11] = 9;
        this.cg = nArray4;
        int[] nArray5 = new int[12];
        nArray5[3] = 10;
        nArray5[4] = 10;
        nArray5[5] = 10;
        nArray5[6] = 11;
        nArray5[7] = 11;
        nArray5[8] = 11;
        nArray5[9] = 12;
        nArray5[10] = 12;
        nArray5[11] = 12;
        this.ch = nArray5;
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
        this.ci = new int[]{4, 4, 4, 5, 5, 5, 6, 6, 6, 6, 6, 6, 3, 3, 3, 2, 2, 2, 1, 1, 1};
        this.cj = new int[]{6, 6, 6, 3, 3, 3, 2, 2, 2, 1, 1, 1};
        byte[] byArray = new byte[]{-1, 1};
        this.cF = n2;
        this.tv = this.cp = s + 20;
        short s3 = s2;
        this.cq = s3;
        this.tw = s3;
        this.cD = s2;
        this.var_long_B = l2;
        this.var_long_C = l3;
        this.cG = 72;
        this.aW = 100;
        this.aq();
        var_a_bq_0_f = null;
        var_a_bq_0_f = new bq_0();
        String string = "/x" + q_0.fT + "/effectdata/" + 109 + "/data";
        try {
            var_a_bq_0_f.v(string);
            bg_0.var_a_bq_0_f.bW = af.c("/effectdata/109/img.png");
        }
        catch (Exception exception) {
            aY.a().K(this.cG);
        }
        this.cl = bg_0.var_a_bq_0_f.sh;
        this.cm = bg_0.var_a_bq_0_f.si;
        this.cy = 2;
    }

    public final void a(int[] nArray) {
        ++this.tA;
        if (this.tA > nArray.length - 1) {
            this.tA = 0;
        }
        this.tB = nArray[this.tA];
    }

    public final void void_c() {
    }

    public final void void_d() {
        if (this.boolean_c()) {
            bg_0 bg_02 = this;
            byte by2 = ba.aA;
            this.tx = this.cp;
            this.tz = 0;
            if (this.ty > 0 && !ba.c(this.tx, this.ty, 2)) {
                if (ba.g(this.tx / by2, this.ty / by2) == 0) {
                    this.fU = true;
                } else if (ba.g(this.tx / by2, this.ty / by2) != 0 && !ba.c(this.tx, this.ty, 2)) {
                    this.tx = this.cp;
                    this.ty = this.cq;
                    this.fU = false;
                }
                while (bg_02.fU && bg_02.tz < 10) {
                    ++bg_02.tz;
                    bg_02.ty += 24;
                    if (!ba.c(bg_02.tx, bg_02.ty, 2)) continue;
                    if (bg_02.ty % 24 == 0) break;
                    bg_02.ty -= bg_02.ty % 24;
                    break;
                }
            }
            switch (this.cy) {
                case 0: 
                case 1: {
                    this.a(this.cf);
                    if (ai_0.jW % 5 == 0) {
                        ax_0.h(167, u_0.b(this.cp - 25, this.cp + 25), u_0.b(this.cq - 50 + 20, this.cq - 50 + 40), 1);
                    }
                    if (this.cp == this.tv && this.cq == this.tw) break;
                    this.cp += (this.tv - this.cp) / 4;
                    this.cq += (this.tw - this.cq) / 4;
                    break;
                }
                case 2: {
                    this.a(this.cf);
                    if (this.cp != this.tv || this.cq != this.tw) {
                        this.cp += (this.tv - this.cp) / 4;
                        this.cq += (this.tw - this.cq) / 4;
                    }
                    return;
                }
                case 3: {
                    this.f();
                    return;
                }
                case 4: {
                    this.cE = 0;
                    if (this.fW) {
                        this.cp = this.tv;
                        this.tC += 2;
                        this.cq += this.tC;
                        this.a(this.cj);
                        if (this.cq > this.cD) {
                            this.cq = this.cD;
                            this.fW = false;
                            this.tC = 0;
                            this.cy = 2;
                            am.mf = 10;
                            this.fX = true;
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
        this.tA = 0;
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

    public final void c(c_0[] c_0Array, long[] lArray, byte by2) {
        this.cy = 3;
        this.var_a_c_0_arr_f = c_0Array;
        this.var_long_arr_f = lArray;
        this.aJ = by2;
        this.tA = 0;
    }

    public final void f() {
        int n2;
        if (this.aJ == 0) {
            if (this.tA == this.cg.length - 1) {
                this.cy = 2;
            }
            this.cw = this.cp < this.var_a_c_0_arr_f[0].var_int_p ? 1 : -1;
            this.a(this.cg);
            this.cp += (this.var_a_c_0_arr_f[0].var_int_p - this.cp) / 4;
            this.cq += (this.var_a_c_0_arr_f[0].var_int_q - this.cq) / 4;
            this.tv = this.cp;
            if (this.tA == 8) {
                n2 = 0;
                while (n2 < this.var_a_c_0_arr_f.length) {
                    this.var_a_c_0_arr_f[n2].a(this.var_long_arr_f[n2], 0L, false, false);
                    ax_0.h(102, this.var_a_c_0_arr_f[n2].var_int_p, this.var_a_c_0_arr_f[n2].var_int_q, 1);
                    ++n2;
                }
            }
        }
        if (this.aJ == 1) {
            if (this.tA == this.ch.length - 1) {
                this.cy = 2;
            }
            this.cw = this.cp < this.var_a_c_0_arr_f[0].var_int_p ? 1 : -1;
            this.a(this.ch);
            if (this.tA == 8) {
                n2 = 0;
                while (n2 < this.var_a_c_0_arr_f.length) {
                    a.n.a(this.cp + (this.cw == 1 ? 45 : -45), this.cq - 25, true, this.var_long_arr_f[n2], 0L, this.var_a_c_0_arr_f[n2], 24);
                    ++n2;
                }
            }
        }
        if (this.aJ == 2) {
            if (this.tA == this.ci.length - 1) {
                this.cy = 2;
            }
            this.cw = this.cp < this.var_a_c_0_arr_f[0].var_int_p ? 1 : -1;
            this.a(this.ci);
            this.cp += (this.var_a_c_0_arr_f[0].var_int_p - this.cp) / 4;
            this.tv = this.cp;
            this.tw = this.cq;
            if (this.tA == 12) {
                n2 = 0;
                while (n2 < this.var_a_c_0_arr_f.length) {
                    this.var_a_c_0_arr_f[n2].a(this.var_long_arr_f[n2], 0L, false, false);
                    ax_0.h(102, this.var_a_c_0_arr_f[n2].var_int_p, this.var_a_c_0_arr_f[n2].var_int_q, 1);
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
        if (var_a_bq_0_f != null && !this.M) {
            if (this.aq) {
                if (!this.aD) {
                    var_a_bq_0_f.c(q_02, this.tB, this.bu, this.bv, this.cw == 1 ? 0 : 1, 2);
                } else {
                    aq_0.b(q_02, this.t, this.bu, this.bv, this.cw == 1 ? 0 : 2, 33);
                }
            } else {
                if (this.fV && this.cy != 0) {
                    q_02.a(bZ, this.tx, this.cD, 3);
                    q_02.f(am.kZ, am.la - ai_0.ko, am.kO, am.kP + 2 * ai_0.ko);
                }
                q_02.e(0, ai_0.ko);
                if (!this.aD) {
                    var_a_bq_0_f.c(q_02, this.tB, this.cp, this.cq, this.cw == 1 ? 0 : 1, 2);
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
                if (this.fX) {
                    ++this.tD;
                    l_0.b(new D(this.aJ == 2 ? 19 : 22, this.cp + this.tD * 50, this.cq + 25, 2, 1, -1));
                    l_0.b(new D(this.aJ == 2 ? 19 : 22, this.cp - this.tD * 50, this.cq + 25, 2, 1, -1));
                    if (this.tD == 50) {
                        this.tD = 0;
                        this.fX = false;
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
        this.tA = 0;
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
        return this.cq - 50;
    }

    public final int int_c() {
        return 40;
    }

    public final int int_d() {
        return 50;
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

