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
import a.c_0;
import a.g_0;
import a.m;
import a.q_0;
import a.u_0;
import javax.microedition.lcdui.Image;

public final class br
extends m
implements aV {
    private static Image bX = af.b("/mainImage/shadowBig.png");
    public int sj;
    public int sk;
    private int sl;
    private int sm;
    private boolean fE = true;
    private int sn;
    private int so;
    private c_0[] var_a_c_0_arr_e;
    private long[] var_long_arr_e;
    private byte aH;
    private int sp;
    private int sq = -1;
    private int sr = -1;
    private int ss = -1;
    private int[][] o;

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

    public br(int n2, short s, short s2, int n3, long l2, long l3) {
        byte[] byArray = new byte[]{-1, 1};
        int[][] nArrayArray = new int[17][];
        int[] nArray = new int[8];
        nArray[4] = 1;
        nArray[5] = 1;
        nArray[6] = 1;
        nArray[7] = 1;
        nArrayArray[0] = nArray;
        int[] nArray2 = new int[8];
        nArray2[4] = 1;
        nArray2[5] = 1;
        nArray2[6] = 1;
        nArray2[7] = 1;
        nArrayArray[1] = nArray2;
        int[] nArray3 = new int[8];
        nArray3[4] = 1;
        nArray3[5] = 1;
        nArray3[6] = 1;
        nArray3[7] = 1;
        nArrayArray[2] = nArray3;
        int[] nArray4 = new int[8];
        nArray4[4] = 1;
        nArray4[5] = 1;
        nArray4[6] = 1;
        nArray4[7] = 1;
        nArrayArray[3] = nArray4;
        int[] nArray5 = new int[8];
        nArray5[4] = 1;
        nArray5[5] = 1;
        nArray5[6] = 1;
        nArray5[7] = 1;
        nArrayArray[4] = nArray5;
        int[] nArray6 = new int[8];
        nArray6[4] = 1;
        nArray6[5] = 1;
        nArray6[6] = 1;
        nArray6[7] = 1;
        nArrayArray[5] = nArray6;
        int[] nArray7 = new int[8];
        nArray7[4] = 1;
        nArray7[5] = 1;
        nArray7[6] = 1;
        nArray7[7] = 1;
        nArrayArray[6] = nArray7;
        int[] nArray8 = new int[8];
        nArray8[4] = 1;
        nArray8[5] = 1;
        nArray8[6] = 1;
        nArray8[7] = 1;
        nArrayArray[7] = nArray8;
        int[] nArray9 = new int[8];
        nArray9[4] = 1;
        nArray9[5] = 1;
        nArray9[6] = 1;
        nArray9[7] = 1;
        nArrayArray[8] = nArray9;
        int[] nArray10 = new int[8];
        nArray10[4] = 1;
        nArray10[5] = 1;
        nArray10[6] = 1;
        nArray10[7] = 1;
        nArrayArray[9] = nArray10;
        int[] nArray11 = new int[8];
        nArray11[4] = 1;
        nArray11[5] = 1;
        nArray11[6] = 1;
        nArray11[7] = 1;
        nArrayArray[10] = nArray11;
        int[] nArray12 = new int[8];
        nArray12[4] = 1;
        nArray12[5] = 1;
        nArray12[6] = 1;
        nArray12[7] = 1;
        nArrayArray[11] = nArray12;
        int[] nArray13 = new int[8];
        nArray13[4] = 1;
        nArray13[5] = 1;
        nArray13[6] = 1;
        nArray13[7] = 1;
        nArrayArray[12] = nArray13;
        int[] nArray14 = new int[8];
        nArray14[4] = 1;
        nArray14[5] = 1;
        nArray14[6] = 1;
        nArray14[7] = 1;
        nArrayArray[13] = nArray14;
        int[] nArray15 = new int[8];
        nArray15[4] = 1;
        nArray15[5] = 1;
        nArray15[6] = 1;
        nArray15[7] = 1;
        nArrayArray[14] = nArray15;
        int[] nArray16 = new int[8];
        nArray16[4] = 1;
        nArray16[5] = 1;
        nArray16[6] = 1;
        nArray16[7] = 1;
        nArrayArray[15] = nArray16;
        int[] nArray17 = new int[8];
        nArray17[4] = 1;
        nArray17[5] = 1;
        nArray17[6] = 1;
        nArray17[7] = 1;
        nArrayArray[16] = nArray17;
        this.o = nArrayArray;
        this.cF = n2;
        this.cp = this.cC = s + 20;
        short s3 = s2;
        this.cD = s3;
        this.cq = s3;
        this.sj = this.cp;
        this.sk = this.cq;
        this.var_long_C = l3;
        this.var_long_B = l2;
        this.cG = n3;
        this.aW = 100;
        this.aq();
        if (m.var_a_A_arr_a[this.cG].d == null) {
            aY.a().K(this.cG);
        }
        this.cy = 2;
        this.o = null;
    }

    public final void a(int[] nArray) {
        ++this.sn;
        if (this.sn > nArray.length - 1) {
            this.sn = 0;
        }
        this.so = nArray[this.sn];
    }

    public final void void_c() {
    }

    public final void void_d() {
        if (this.o == null && m.var_a_A_arr_a[this.cG].d != null) {
            this.ar();
        }
        if (this.o != null && this.boolean_c()) {
            br br2 = this;
            int n2 = 0;
            this.sl = this.cp;
            if (ba.c(this.cp, this.cq, 2)) {
                this.sm = this.cq;
            } else {
                this.sm = this.cq;
                while (n2 < 30) {
                    ++n2;
                    br2.sm += 24;
                    if (!ba.c(br2.sl, br2.sm, 2)) continue;
                    if (br2.sm % 24 == 0) break;
                    br2.sm -= br2.sm % 24;
                    break;
                }
            }
            switch (this.cy) {
                case 0: 
                case 1: {
                    ++this.sn;
                    if (this.sn > this.o[13].length - 1) {
                        this.sn = this.o[13].length - 1;
                    }
                    this.so = this.o[13][this.sn];
                    if (this.cp == this.sj && this.cq == this.sk) break;
                    this.cp += (this.sj - this.cp) / 4;
                    this.cq += (this.sk - this.cq) / 4;
                    break;
                }
                case 2: {
                    this.a(this.o[0]);
                    if (this.cp != this.sj || this.cq != this.sk) {
                        this.cp += (this.sj - this.cp) / 4;
                        this.cq += (this.sk - this.cq) / 4;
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
                    super.void_d();
                    return;
                }
            }
        }
    }

    public final void a(c_0 c_02) {
        this.var_a_c_0_f = c_02;
        this.cz = 0;
        this.cA = 0;
        this.cy = 3;
        this.sn = 0;
        int n2 = c_02.var_int_p;
        int n3 = c_02.var_int_q;
        if (u_0.j(n2 - this.cp) < this.cl << 1 && u_0.j(n3 - this.cq) < this.cm << 1) {
            this.cp = this.cp < n2 ? n2 - this.cl : n2 + this.cl;
            this.cB = 0;
        } else {
            this.cB = 1;
        }
    }

    public final void ap() {
        this.cy = 4;
    }

    public final void a(c_0[] c_0Array, long[] lArray, byte by2, byte by3) {
        this.var_a_c_0_arr_e = c_0Array;
        this.var_long_arr_e = lArray;
        this.aH = by2;
        this.cw = by3;
        this.cy = 3;
        if (this.cp != this.sj || this.cq != this.sk) {
            this.cp += (this.sj - this.cp) / 4;
            this.cq += (this.sk - this.cq) / 4;
        }
    }

    public final void f() {
        if (this.sn == this.o[this.aH + 1].length - 1) {
            this.cy = 2;
        }
        this.a(this.o[this.aH + 1]);
        if (this.sn == this.o[15][this.aH - 1]) {
            int n2 = 0;
            while (n2 < this.var_a_c_0_arr_e.length) {
                this.var_a_c_0_arr_e[n2].a(this.var_long_arr_e[n2], 0L, false, false);
                ax_0.h(this.o[16][this.aH - 1], this.var_a_c_0_arr_e[n2].var_int_p, this.var_a_c_0_arr_e[n2].var_int_q, 1);
                ++n2;
            }
        }
    }

    public final void g() {
        this.a(this.o[1]);
        byte by2 = m.var_a_A_arr_a[this.cG].x;
        int n2 = m.var_a_A_arr_a[this.cG].x;
        if (u_0.j(this.cp - this.sj) < by2) {
            n2 = u_0.j(this.cp - this.sj);
        }
        this.cp += this.cp < this.sj ? n2 : -n2;
        this.cq = this.sk;
        if (this.cp < this.sj) {
            this.cw = 1;
        } else if (this.cp > this.sj) {
            this.cw = -1;
        }
        if (u_0.j(this.cp - this.sj) <= 1) {
            this.cp = this.sj;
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
        if (m.var_a_A_arr_a[this.cG].d != null && !this.M) {
            if (this.aq) {
                if (!this.aD) {
                    m.var_a_A_arr_a[this.cG].d.c(q_02, this.so, this.bu, this.bv, this.cw == 1 ? 0 : 1, 2);
                } else {
                    aq_0.b(q_02, this.t, this.bu, this.bv, this.cw == 1 ? 0 : 2, 33);
                }
            } else {
                int n2;
                if (this.fE) {
                    n2 = ba.aA;
                    if ((ba.pU < 114 || ba.pU > 120) && ba.pU != 127 && ba.pU != 128) {
                        if (ba.c(this.sl + n2 / 2, this.sm + 1, 4)) {
                            q_02.f(this.sl / n2 * n2, (this.sm - 30) / n2 * n2, n2, 100);
                        } else if (ba.g((this.sl - n2 / 2) / n2, (this.sm + 1) / n2) == 0) {
                            q_02.f(this.sl / n2 * n2, (this.sm - 30) / n2 * n2, 100, 100);
                        } else if (ba.g((this.sl + n2 / 2) / n2, (this.sm + 1) / n2) == 0) {
                            q_02.f(this.sl / n2 * n2, (this.sm - 30) / n2 * n2, n2, 100);
                        } else if (ba.c(this.sl - n2 / 2, this.sm + 1, 8)) {
                            q_02.f(this.sl / 24 * n2, (this.sm - 30) / n2 * n2, n2, 100);
                        }
                    }
                    q_02.a(bX, this.sl, this.sm - 5, 3);
                    q_02.f(am.kZ, am.la - ai_0.ko, am.kO, am.kP + 2 * ai_0.ko);
                }
                q_02.e(0, ai_0.ko);
                if (!this.aD) {
                    if (this.ss == -1) {
                        this.ss = this.cq;
                    }
                    if (ba.c(this.cp + 33, this.cq, 4)) {
                        this.sr = ba.o(this.cp + 33) - 33;
                        this.sq = ba.o(this.cp + 33);
                        if (this.cp > this.sr && this.cp < this.sq && this.sq != -1) {
                            this.cp = this.sr;
                        }
                    }
                    if (this.cq < this.ss && this.ss != -1) {
                        this.ss = this.cq;
                        this.cp += 33;
                    }
                    if (this.cq > this.ss) {
                        this.ss = this.cq;
                        this.cp -= 33;
                    }
                    m.var_a_A_arr_a[this.cG].d.c(q_02, this.so, this.cp, this.cq, this.cw == 1 ? 0 : 1, 2);
                } else {
                    aq_0.b(q_02, this.t, this.cp, this.cq - 9, this.cw == 1 ? 0 : 2, 33);
                }
                q_02.e(0, -ai_0.ko);
                if (this.var_long_B > 0L) {
                    int n3;
                    n2 = q_0.a(this.var_javax_microedition_lcdui_Image_n);
                    int n4 = q_0.b(this.var_javax_microedition_lcdui_Image_n);
                    int n5 = n2;
                    int n6 = this.cp - n2;
                    int n7 = this.cq - this.cm - 5;
                    int n8 = n3 = (n2 << 1) * this.cL / 100;
                    if (this.cM >= this.cL) {
                        int n9;
                        if (ai_0.jW % 6 > 3) {
                            int n10 = this.sp;
                            n9 = n10;
                            this.sp = n10 + 1;
                        } else {
                            n9 = this.sp;
                        }
                        n8 = n2 * (this.cM -= n9) / 100;
                        if (this.cM <= 0) {
                            this.cM = 0;
                        }
                        if (this.cM < this.cL) {
                            this.cM = this.cL;
                        }
                        if (this.sp >= 3) {
                            this.sp = 3;
                        }
                    }
                    if (n3 > n2) {
                        if ((n3 -= n2) <= 0) {
                            n3 = 0;
                        }
                    } else {
                        n5 = n3;
                        n3 = 0;
                    }
                    q_02.a(am.var_javax_microedition_lcdui_Image_bl, n6, n7, 20);
                    q_02.a(am.var_javax_microedition_lcdui_Image_bl, n6 + n2, n7, 20);
                    q_02.p(0xFFFFFF);
                    q_02.e(n6, n7, n8, 2);
                    q_02.a(this.var_javax_microedition_lcdui_Image_n, 0, 0, n5, n4, 0, n6, n7, 20);
                    q_02.a(this.var_javax_microedition_lcdui_Image_n, 0, 0, n3, n4, 0, n6 + n2, n7, 20);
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
        this.sn = 0;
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
        return this.cq;
    }

    public final int int_c() {
        return this.cm;
    }

    public final int int_d() {
        return this.cl;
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

    public final void c(short s, short s2) {
        if (s2 != -1) {
            if (u_0.a(this.cp, this.cq, this.sj, this.sk) > 100) {
                this.cp = s;
                this.cq = s2;
                this.cy = 2;
            } else {
                this.sj = s;
                this.sk = s2;
                this.cy = 5;
            }
        } else {
            this.sj = s;
            this.cy = 5;
        }
    }

    public final void ar() {
        try {
            this.o = (int[][])g_0.b.get(String.valueOf(this.cG));
            this.cl = m.var_a_A_arr_a[this.cG].d.sh;
            this.cm = m.var_a_A_arr_a[this.cG].d.si;
        }
        catch (Exception exception) {}
    }

    public final void eR() {
        this.cy = 0;
    }
}

