/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.O;
import a.a.ah;
import a.aV;
import a.af;
import a.ai_0;
import a.am;
import a.ap_0;
import a.bM;
import a.ba;
import a.bs_0;
import a.c_0;
import a.q_0;
import a.u_0;
import javax.microedition.lcdui.Image;

/*
 * Renamed from a.bn
 */
public final class bn_0 {
    private O an = new O("EffectEnd VecEffEnd");
    private bM var_a_bM_q;
    private byte[] var_byte_arr_q = new byte[10];
    private byte[] r = new byte[10];
    private int rp = 0;
    private int rq = 0;
    private int rr = 0;
    private int rs = 0;
    private int rt;
    private int ru;
    private int rv;
    private int rw;
    private int rx;
    private int ry;
    private int rz;
    private int rA;
    private int rB;
    public int rC;
    private int rD;
    private int rE;
    private int rF;
    private int rG;
    private int rH;
    private int rI;
    private int rJ;
    private int rK;
    private int rL;
    private int rM;
    private int rN;
    private int rO;
    private short af;
    private long aL;
    public boolean fC;
    private boolean fD;
    private c_0 s;
    private ap_0[] var_a_ap_0_arr_a;
    private ap_0 b;
    public static short[][] d;
    private int rP;
    private int rQ;
    private int rR;
    private int rS;
    private int rT;
    private int[] bS;
    private int[] bT;
    private int[] bU;
    private int[] bV;
    private static int[][] n;
    private int[] bW;
    private int rU;
    private int rV;
    private int rW;
    private bM[] var_a_bM_arr_a;

    static {
        short[][] sArrayArray = new short[29][];
        sArrayArray[0] = new short[]{68, 264, 4};
        sArrayArray[1] = new short[]{30, 120, 4};
        sArrayArray[2] = new short[]{66, 280, 4};
        short[] sArray = new short[3];
        sArray[2] = 1;
        sArrayArray[3] = sArray;
        sArrayArray[4] = new short[]{111, 68, 2};
        sArrayArray[5] = new short[]{90, 68, 2};
        sArrayArray[6] = new short[]{125, 68, 2};
        sArrayArray[7] = new short[]{47, 282, 6};
        sArrayArray[8] = new short[]{10, 40, 4};
        sArrayArray[9] = new short[]{92, 525, 7};
        sArrayArray[10] = new short[]{62, 372, 6};
        sArrayArray[11] = new short[]{80, 352, 4};
        sArrayArray[12] = new short[]{80, 352, 4};
        sArrayArray[13] = new short[]{80, 352, 4};
        sArrayArray[14] = new short[]{72, 240, 3};
        sArrayArray[15] = new short[]{20, 42, 3};
        sArrayArray[16] = new short[]{65, 160, 4};
        sArrayArray[17] = new short[]{50, 300, 6};
        sArrayArray[18] = new short[]{84, 168, 2};
        sArrayArray[19] = new short[]{90, 540, 6};
        sArrayArray[20] = new short[]{180, 900, 6};
        sArrayArray[21] = new short[]{62, 186, 3};
        sArrayArray[22] = new short[]{34, 80, 4};
        sArrayArray[23] = new short[]{140, 560, 4};
        sArrayArray[24] = new short[]{64, 600, 6};
        sArrayArray[25] = new short[]{36, 200, 5};
        sArrayArray[26] = new short[]{35, 200, 5};
        sArrayArray[27] = new short[]{50, 250, 5};
        sArrayArray[28] = new short[]{50, 240, 6};
        d = sArrayArray;
        n = new int[][]{{16310304, 16298056, 0xFFFFFF}, {7045120, 12643960, 0xFFFFFF}, {2407423, 11987199, 0xFFFFFF}};
    }

    public static Image a(int n2) {
        if (n2 < 0) {
            return null;
        }
        String string = "/e/e_" + n2 + ".png";
        Image image = null;
        try {
            image = a.af.b(string);
        }
        catch (Exception exception) {}
        return image;
    }

    public bn_0(int n2, int n3, int n4, c_0 c_02, ap_0 ap_02, int n5, short s, short s2) {
        byte[] byArray = new byte[24];
        byArray[0] = 12;
        byArray[1] = 11;
        byArray[2] = 10;
        byArray[3] = 9;
        byArray[4] = 8;
        byArray[5] = 7;
        byArray[6] = 6;
        byArray[7] = 5;
        byArray[8] = 4;
        byArray[9] = 3;
        byArray[10] = 2;
        byArray[11] = 1;
        byArray[13] = 23;
        byArray[14] = 22;
        byArray[15] = 21;
        byArray[16] = 20;
        byArray[17] = 19;
        byArray[18] = 18;
        byArray[19] = 17;
        byArray[20] = 16;
        byArray[21] = 15;
        byArray[22] = 14;
        byArray[23] = 13;
        byte[] byArray2 = new byte[24];
        byArray2[2] = 2;
        byArray2[3] = 1;
        byArray2[4] = 1;
        byArray2[5] = 2;
        byArray2[8] = 2;
        byArray2[9] = 1;
        byArray2[10] = 1;
        byArray2[11] = 2;
        byArray2[14] = 2;
        byArray2[15] = 1;
        byArray2[16] = 1;
        byArray2[17] = 2;
        byArray2[20] = 2;
        byArray2[21] = 1;
        byArray2[22] = 1;
        byArray2[23] = 2;
        byte[] byArray3 = new byte[24];
        byArray3[0] = 2;
        byArray3[1] = 2;
        byArray3[2] = 3;
        byArray3[3] = 3;
        byArray3[4] = 3;
        byArray3[5] = 4;
        byArray3[6] = 5;
        byArray3[7] = 5;
        byArray3[8] = 5;
        byArray3[9] = 5;
        byArray3[10] = 5;
        byArray3[11] = 1;
        byArray3[17] = 7;
        byArray3[18] = 6;
        byArray3[19] = 6;
        byArray3[20] = 6;
        byArray3[21] = 6;
        byArray3[22] = 6;
        byArray3[23] = 2;
        this.rU = 0;
        this.rD = 0;
        this.rN = 0;
        this.rq = n2;
        this.rr = n3;
        this.rp = n4;
        this.s = c_02;
        if (c_02.d(1265)) {
            this.s.var_int_p = this.rq == 21 || this.rq == 22 || this.rq == 23 ? (this.s.var_int_p += 10 * this.s.var_int_x) : (this.rq != 18 && this.rq != 19 && this.rq != 20 ? (this.s.var_int_p += 15 * this.s.var_int_x) : (this.s.var_int_p += -15 * this.s.var_int_x));
        }
        this.rw = this.s.var_int_p;
        this.rx = this.s.var_int_q;
        this.rA = this.s.var_int_x;
        this.rB = this.rA == -1 ? 2 : 0;
        this.b = ap_02;
        this.rC = n5;
        this.aL = a.af.a();
        this.af = s;
        this.rs = s2;
        this.fD = false;
        this.fC = false;
        this.rv = 4;
        this.eQ();
        this.eL();
    }

    public bn_0(int n2, int n3, int n4, int n5, int n6, int n7, int n8, short s, ap_0[] ap_0Array) {
        byte[] byArray = new byte[24];
        byArray[0] = 12;
        byArray[1] = 11;
        byArray[2] = 10;
        byArray[3] = 9;
        byArray[4] = 8;
        byArray[5] = 7;
        byArray[6] = 6;
        byArray[7] = 5;
        byArray[8] = 4;
        byArray[9] = 3;
        byArray[10] = 2;
        byArray[11] = 1;
        byArray[13] = 23;
        byArray[14] = 22;
        byArray[15] = 21;
        byArray[16] = 20;
        byArray[17] = 19;
        byArray[18] = 18;
        byArray[19] = 17;
        byArray[20] = 16;
        byArray[21] = 15;
        byArray[22] = 14;
        byArray[23] = 13;
        byte[] byArray2 = new byte[24];
        byArray2[2] = 2;
        byArray2[3] = 1;
        byArray2[4] = 1;
        byArray2[5] = 2;
        byArray2[8] = 2;
        byArray2[9] = 1;
        byArray2[10] = 1;
        byArray2[11] = 2;
        byArray2[14] = 2;
        byArray2[15] = 1;
        byArray2[16] = 1;
        byArray2[17] = 2;
        byArray2[20] = 2;
        byArray2[21] = 1;
        byArray2[22] = 1;
        byArray2[23] = 2;
        byte[] byArray3 = new byte[24];
        byArray3[0] = 2;
        byArray3[1] = 2;
        byArray3[2] = 3;
        byArray3[3] = 3;
        byArray3[4] = 3;
        byArray3[5] = 4;
        byArray3[6] = 5;
        byArray3[7] = 5;
        byArray3[8] = 5;
        byArray3[9] = 5;
        byArray3[10] = 5;
        byArray3[11] = 1;
        byArray3[17] = 7;
        byArray3[18] = 6;
        byArray3[19] = 6;
        byArray3[20] = 6;
        byArray3[21] = 6;
        byArray3[22] = 6;
        byArray3[23] = 2;
        this.rU = 0;
        this.rD = 0;
        this.rN = 0;
        this.rq = n2;
        this.rr = n3;
        this.rp = n4;
        this.rw = n5;
        this.rx = n6;
        this.rC = n7;
        this.rA = n8;
        this.rB = n8 == -1 ? 2 : 0;
        this.aL = a.af.a();
        this.af = s;
        this.fD = false;
        this.fC = false;
        this.rv = 4;
        if (ap_0Array != null) {
            this.var_a_ap_0_arr_a = new ap_0[ap_0Array.length];
            int n9 = 0;
            while (n9 < this.var_a_ap_0_arr_a.length) {
                this.var_a_ap_0_arr_a[n9] = ap_0Array[n9];
                ++n9;
            }
        }
        this.eQ();
        this.eL();
    }

    private void eL() {
        try {
            int n2 = this.rx;
            try {
                u_0.g(3);
            }
            catch (Exception exception) {
                u_0.b("ERR setSoundSkill_END: " + exception.toString());
            }
            switch (this.rq) {
                case 0: 
                case 1: 
                case 2: {
                    n2 = this.rq;
                    switch (n2) {
                        case 0: {
                            this.var_a_bM_q = new bM(4);
                            break;
                        }
                        case 1: {
                            this.var_a_bM_q = new bM(5);
                            break;
                        }
                        case 2: {
                            this.var_a_bM_q = new bM(6);
                        }
                    }
                    this.rt = 100;
                    this.rK = ai_0.ka / 3 + 10;
                    this.rG = 10;
                    this.rI = 0;
                    this.fD = false;
                    return;
                }
                case 3: {
                    this.eN();
                    return;
                }
                case 9: {
                    this.rU = this.rr;
                    this.rH = this.rw * 1000;
                    this.rI = this.rx * 1000;
                    this.rt = u_0.b(4, 6);
                    this.rL = 5;
                    this.rV = 10;
                    this.rW = 20;
                    this.j(this.rL, this.rV, this.rW, 0);
                    return;
                }
                case 10: 
                case 11: {
                    this.eP();
                }
                default: {
                    return;
                }
                case 16: 
                case 17: {
                    if (this.rq == 17) {
                        this.rw += this.rA == 0 ? 0 : -this.var_a_bM_arr_a[0].tL;
                        this.rx -= this.var_a_bM_arr_a[0].tM / 2;
                    }
                    return;
                }
                case 18: 
                case 19: 
                case 20: {
                    this.var_byte_arr_q = null;
                    this.rv = 3;
                    if (this.rq == 18) {
                        if (this.rr == 0) {
                            byte[] byArray = new byte[9];
                            byArray[3] = 1;
                            byArray[4] = 1;
                            byArray[5] = 1;
                            byArray[6] = 2;
                            byArray[7] = 2;
                            byArray[8] = 2;
                            this.var_byte_arr_q = byArray;
                            break;
                        }
                        this.var_byte_arr_q = new byte[]{3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6};
                    }
                    return;
                }
                case 21: 
                case 22: 
                case 23: {
                    if (this.s != null) {
                        if (this.rq == 21) {
                            this.rw = this.s.var_int_p - 3 * this.s.var_int_x;
                            this.rx = this.s.var_int_q;
                            ah.s(31, 50);
                            break;
                        }
                        if (this.rq == 22) {
                            this.rw = this.s.var_int_p + 20 * this.s.var_int_x;
                            this.rx = this.s.var_int_q - 4;
                            ah.s(38, 50);
                            break;
                        }
                        if (this.rq == 23) {
                            this.rw = this.s.var_int_p;
                            this.rx = this.s.var_int_q - 50;
                            ah.s(37, 50);
                            break;
                        }
                        this.rw = this.s.var_int_p;
                        this.rx = this.s.var_int_q;
                    }
                    return;
                }
                case 24: {
                    this.ry = this.var_a_bM_arr_a[0].tL;
                    this.rz = this.var_a_bM_arr_a[0].tM;
                    this.rL = u_0.j(this.rw - this.b.oU);
                    byte[] byArray = new byte[6];
                    byArray[3] = 1;
                    byArray[4] = 1;
                    byArray[5] = 1;
                    this.var_byte_arr_q = byArray;
                    this.fD = false;
                    ah.s(32, 50);
                    return;
                }
                case 25: {
                    this.eO();
                    return;
                }
                case 26: {
                    byte[] byArray = new byte[9];
                    byArray[3] = 1;
                    byArray[4] = 1;
                    byArray[5] = 1;
                    byArray[6] = 2;
                    byArray[7] = 2;
                    byArray[8] = 2;
                    this.var_byte_arr_q = byArray;
                    this.fD = false;
                    this.ru = 10;
                    this.rH = this.rw;
                    this.rI = this.rx + 12;
                    this.rO = 25;
                    this.rK = 19;
                    if (this.rr == 1) {
                        this.rK = 21;
                    } else if (this.rr == 2) {
                        this.rK = 31;
                    }
                    this.rz = this.var_a_bM_arr_a[1].tM + 50 - this.rK;
                    this.rG = 1;
                    this.rJ = 1;
                    this.rx = this.rI - this.rz;
                    this.rP = 90;
                    this.rL = 1;
                    this.rR = 25;
                    this.rQ = 25;
                    this.rT = 1;
                    if (this.var_a_ap_0_arr_a != null && this.var_a_ap_0_arr_a.length > 0) {
                        this.rT = this.var_a_ap_0_arr_a.length;
                    }
                    this.rS = 360 / this.rT;
                    this.bS = new int[this.rT];
                    this.bT = new int[this.rT];
                    this.bU = new int[this.rT];
                    this.bV = new int[this.rT];
                    am.a(16, 0, this.rp, this.rH, this.rI, 1, 0, (short)-1, null);
                    ah.s(35, 50);
                    return;
                }
            }
        }
        catch (Exception exception) {
            u_0.b("ERR create_Effect: " + exception.toString());
            this.fC = true;
        }
    }

    public final void eM() {
        try {
            ++this.rD;
            switch (this.rq) {
                case 0: 
                case 1: 
                case 2: {
                    this.rw = ai_0.kb;
                    this.rx = this.rI;
                    if (this.rD > this.rt) {
                        this.fC = true;
                    }
                    ++this.rG;
                    if (this.rG > 15) {
                        this.rG = 15;
                    }
                    if (this.rI + this.rG >= this.rK) {
                        this.rI = this.rK;
                        if (!this.fD) {
                            this.fD = true;
                            if (this.rr != -1) {
                                am.a(this.rr, 0, 0, this.rw, this.rx, this.rC, 0, (short)-1, null);
                            }
                        }
                        return;
                    }
                    this.rI += this.rG;
                    break;
                }
                case 3: {
                    bn_0 bn_02 = this;
                    int n2 = 0;
                    while (n2 < bn_02.an.size()) {
                        ap_0 ap_02 = (ap_0)bn_02.an.elementAt(n2);
                        ap_02.du();
                        if (ap_02.pb == ap_02.pc) {
                            ah.s(30, 50);
                        }
                        if (ap_02.pb - ap_02.pc > ap_02.o.tN * 3 - 1) {
                            ap_02.pb = 0;
                            if (bn_02.rr == 0) {
                                ap_02.pc = u_0.g(10);
                                int n3 = 1;
                                if (n2 % 2 == 0) {
                                    n3 = -1;
                                }
                                ap_02.oU = bn_02.rw + u_0.g(d[5][0] / 2) * n3;
                                ap_02.oV = bn_02.rx - u_0.g(d[5][1] / 2);
                            }
                        }
                        ++n2;
                    }
                    if (bn_02.rD >= bn_02.rt) {
                        bn_02.fC = true;
                    }
                    return;
                }
                case 9: {
                    bn_0 bn_03 = this;
                    int n4 = 0;
                    while (n4 < bn_03.an.size()) {
                        bs_0 bs_02;
                        bs_0 bs_03 = bs_02 = (bs_0)bn_03.an.elementAt(n4);
                        bs_0 bs_04 = bs_02;
                        bs_04.st += bs_03.sx;
                        bs_03.sv += bs_03.sx;
                        bs_03.su += bs_03.sy;
                        bs_03.sw += bs_03.sy;
                        ++bs_03.sz;
                        if (bn_03.rD >= bn_03.rt) {
                            bn_03.an.a(bs_02);
                            --n4;
                        }
                        ++n4;
                    }
                    if (bn_03.rD >= bn_03.rt) {
                        if (ai_0.var_long_P - bn_03.aL >= (long)bn_03.af) {
                            bn_03.an.aL();
                            bn_03.fC = true;
                            break;
                        }
                        bn_03.rt = u_0.b(4, 6);
                        bn_03.rD = 0;
                        bn_03.j(bn_03.rL, bn_03.rV, bn_03.rW, 0);
                    }
                    return;
                }
                case 10: 
                case 11: {
                    bn_0 bn_04 = this;
                    int n5 = 0;
                    while (n5 < bn_04.an.size()) {
                        ap_0 ap_03 = (ap_0)bn_04.an.elementAt(n5);
                        ap_03.du();
                        if (ap_03.oV < bn_04.rM) {
                            bn_04.an.o(n5);
                            --n5;
                        }
                        ++n5;
                    }
                    if (bn_04.rD >= bn_04.rt) {
                        bn_04.fC = true;
                    }
                }
                default: {
                    return;
                }
                case 16: 
                case 17: {
                    if (this.af > 0) {
                        if (ai_0.var_long_P - this.aL >= (long)this.af) {
                            this.fC = true;
                            break;
                        }
                    } else if (this.rD >= this.var_a_bM_arr_a[0].tN * this.rv) {
                        this.fC = true;
                    }
                    return;
                }
                case 18: 
                case 19: 
                case 20: {
                    if (this.s != null) {
                        this.rw = this.s.var_int_p;
                        this.rx = this.s.var_int_q + 13;
                    }
                    if (this.af > 0) {
                        if (ai_0.var_long_P - this.aL >= (long)this.af) {
                            this.fC = true;
                            break;
                        }
                    } else if (this.var_byte_arr_q != null) {
                        if (this.rD > this.var_byte_arr_q.length) {
                            this.fC = true;
                            break;
                        }
                    } else if (this.rD >= this.var_a_bM_arr_a[0].tN * this.rv) {
                        this.fC = true;
                    }
                    return;
                }
                case 21: 
                case 22: 
                case 23: {
                    if (this.s != null) {
                        if (this.rq == 21) {
                            this.rw = this.s.var_int_p - 3 * this.s.var_int_x;
                            this.rx = this.s.var_int_q;
                        } else if (this.rq == 22) {
                            this.rw = this.s.var_int_p + 20 * this.s.var_int_x;
                            this.rx = this.s.var_int_q - 4;
                        } else if (this.rq == 23) {
                            this.rw = this.s.var_int_p;
                            this.rx = this.s.var_int_q - 50;
                        } else {
                            this.rw = this.s.var_int_p;
                            this.rx = this.s.var_int_q;
                        }
                    }
                    if (this.af > 0) {
                        if (ai_0.var_long_P - this.aL >= (long)this.af) {
                            this.fC = true;
                            break;
                        }
                    } else if (this.rD >= this.var_a_bM_arr_a[0].tN * this.rv) {
                        this.fC = true;
                    }
                    return;
                }
                case 24: {
                    ++this.rF;
                    this.ry += 20;
                    if (this.ry > this.rL) {
                        this.ry = this.rL;
                    }
                    this.rw = this.s.var_int_p + 10;
                    this.rx = this.s.var_int_q - 3;
                    if (this.rA == -1) {
                        this.rw = this.s.var_int_p - this.ry - 10;
                    }
                    if (!this.fD && ai_0.var_long_P - this.aL >= (long)this.af) {
                        this.rD = 0;
                        this.var_byte_arr_q = new byte[]{2, 2, 2, 3, 3, 3};
                        this.fD = true;
                    }
                    if (this.rD > this.var_byte_arr_q.length - 1) {
                        if (this.fD) {
                            this.fC = true;
                            break;
                        }
                        this.rD = 0;
                    }
                    return;
                }
                case 25: {
                    bn_0 bn_05 = this;
                    int n6 = 0;
                    int n7 = 0;
                    while (n7 < bn_05.an.size()) {
                        ap_0 ap_04 = (ap_0)bn_05.an.elementAt(n7);
                        if (!ap_04.eP && ai_0.var_long_P - bn_05.aL >= (long)(n7 * bn_05.ru)) {
                            ap_04.eP = true;
                            am.a(17, 0, bn_05.rp, bn_05.s.var_int_p, bn_05.s.var_int_q - 3, 2, bn_05.rB, (short)-1, null);
                            ah.s(n7 == bn_05.an.size() - 1 ? 34 : 33, 50);
                            bn_05.an.size();
                        }
                        if (ap_04.eP && !ap_04.eO) {
                            ++ap_04.pb;
                            if (!ap_04.eQ) {
                                if (ap_04.pb < 10 && n7 == bn_05.an.size() - 1 && bn_05.s != null && !ba.c(bn_05.s.var_int_p - (bn_05.s.var_int_Q + 1) * bn_05.s.var_int_x, bn_05.s.var_int_q, bn_05.s.var_int_x == 1 ? 8 : 4)) {
                                    bn_05.s.var_int_p -= bn_05.s.var_int_x;
                                }
                                int n8 = ap_04.pa;
                                int n9 = ap_04.oZ;
                                int n10 = n9 - ap_04.oU;
                                int n11 = n8 - ap_04.oV;
                                if (n10 > 1) {
                                    n10 = u_0.a(n10, n11);
                                    ap_04.pd = ap_04.m(n10);
                                }
                                if (u_0.j(ap_04.oX) > 0 && u_0.j(ap_04.oU - n9) >= u_0.j(ap_04.oX)) {
                                    ap_04.oU += ap_04.oX;
                                } else {
                                    ap_04.oU = n9;
                                    ap_04.oX = 0;
                                }
                                if (u_0.j(ap_04.oY) > 0 && u_0.j(ap_04.oV - n8) >= u_0.j(ap_04.oY)) {
                                    ap_04.oV += ap_04.oY;
                                } else {
                                    ap_04.oV = n8;
                                    ap_04.oY = 0;
                                }
                                if (ap_04.oU == ap_04.oZ) {
                                    ap_04.eQ = true;
                                    ap_04.pb = 0;
                                }
                            }
                            if (ap_04.eQ && ap_04.pb >= bn_05.rv * ap_04.p.tN) {
                                ap_04.eO = true;
                            }
                        }
                        if (ap_04.eO) {
                            ++n6;
                        }
                        ++n7;
                    }
                    if (n6 == bn_05.an.size()) {
                        bn_05.fC = true;
                    }
                    return;
                }
                case 26: {
                    if (this.rN == 0) {
                        if (this.rD == 3) {
                            ah.s(36, 50);
                        }
                        ++this.rE;
                        if (this.rE > this.var_byte_arr_q.length - 1) {
                            this.rE = this.var_byte_arr_q.length - 1;
                        }
                        if (this.rD == this.ru + 4) {
                            am.a(16, 1, this.rp, this.rw, this.rx, 3, 0, (short)2945, null);
                        }
                        if (this.rD > this.ru + 4) {
                            --this.rP;
                            if (this.rP < 0) {
                                this.rP = 0;
                                this.rD = 0;
                                this.rF = 0;
                                byte[] byArray = new byte[22];
                                byArray[0] = 1;
                                byArray[1] = 1;
                                byArray[6] = 1;
                                byArray[7] = 1;
                                byArray[8] = 1;
                                byArray[9] = 1;
                                byArray[13] = 1;
                                byArray[14] = 1;
                                byArray[15] = 1;
                                byArray[18] = 1;
                                byArray[19] = 1;
                                byArray[20] = 1;
                                byArray[21] = 2;
                                this.r = byArray;
                                bn_0 bn_06 = this;
                                if (this.var_a_ap_0_arr_a != null) {
                                    int n12 = 0;
                                    while (n12 < bn_06.var_a_ap_0_arr_a.length) {
                                        if (bn_06.var_a_ap_0_arr_a[n12] != null) {
                                            aV aV2;
                                            if (bn_06.var_a_ap_0_arr_a[n12].av == 0) {
                                                aV2 = am.a_m_a(bn_06.var_a_ap_0_arr_a[n12].pe);
                                                if (aV2 != null) {
                                                    aV2.M = true;
                                                }
                                            } else {
                                                aV2 = c_0.a_c_0_a().var_int_y == bn_06.var_a_ap_0_arr_a[n12].pe ? c_0.a_c_0_a() : am.a_c_0_a(bn_06.var_a_ap_0_arr_a[n12].pe);
                                                if (aV2 != null) {
                                                    ((c_0)aV2).var_boolean_M = true;
                                                }
                                            }
                                        }
                                        ++n12;
                                    }
                                }
                                this.rN = 1;
                            } else {
                                if (this.rL < 40) {
                                    this.rL += 2;
                                }
                                this.rQ = this.rR;
                                this.rQ -= this.rL;
                                if (this.rQ >= 360) {
                                    this.rQ -= 360;
                                }
                                if (this.rQ < 0) {
                                    this.rQ += 360;
                                }
                                this.rR = this.rQ;
                                bn_0 bn_07 = this;
                                int n13 = 0;
                                while (n13 < bn_07.bT.length) {
                                    if (bn_07.rQ >= 360) {
                                        bn_07.rQ -= 360;
                                    }
                                    if (bn_07.rQ < 0) {
                                        bn_07.rQ += 360;
                                    }
                                    bn_07.bT[n13] = u_0.j(bn_07.rP * u_0.d(bn_07.rQ) / 1024);
                                    bn_07.bS[n13] = u_0.j(bn_07.rP * u_0.e(bn_07.rQ) / 1024);
                                    if (bn_07.rQ < 90) {
                                        bn_07.bU[n13] = bn_07.rw + bn_07.bS[n13];
                                        bn_07.bV[n13] = bn_07.rx - bn_07.bT[n13];
                                    } else if (bn_07.rQ >= 90 && bn_07.rQ < 180) {
                                        bn_07.bU[n13] = bn_07.rw - bn_07.bS[n13];
                                        bn_07.bV[n13] = bn_07.rx - bn_07.bT[n13];
                                    } else if (bn_07.rQ >= 180 && bn_07.rQ < 270) {
                                        bn_07.bU[n13] = bn_07.rw - bn_07.bS[n13];
                                        bn_07.bV[n13] = bn_07.rx + bn_07.bT[n13];
                                    } else {
                                        bn_07.bU[n13] = bn_07.rw + bn_07.bS[n13];
                                        bn_07.bV[n13] = bn_07.rx + bn_07.bT[n13];
                                    }
                                    bn_07.rQ -= bn_07.rS;
                                    ++n13;
                                }
                                this.m(true);
                            }
                            return;
                        }
                    } else if (this.rN == 1) {
                        ++this.rF;
                        if (this.rF > this.r.length - 1) {
                            this.rF = this.r.length - 1;
                            if (ai_0.jW % 2 == 0) {
                                ++this.rJ;
                            }
                            this.rG += this.rJ;
                            if (this.rG >= this.rz - this.var_a_bM_arr_a[0].tM - this.rO + this.rK) {
                                this.rG = this.rz - this.var_a_bM_arr_a[0].tM - this.rO + this.rK;
                                this.rD = 0;
                                this.rF = 0;
                                this.rN = 2;
                                this.r = new byte[]{3, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5};
                                return;
                            }
                        }
                    } else if (this.rN == 2) {
                        ++this.rF;
                        if (this.rF > this.r.length - 1) {
                            this.rN = 3;
                            this.rE = 0;
                            byte[] byArray = new byte[17];
                            byArray[0] = 2;
                            byArray[1] = 2;
                            byArray[2] = 1;
                            byArray[3] = 1;
                            byArray[6] = 3;
                            byArray[7] = 3;
                            byArray[8] = 3;
                            byArray[12] = 4;
                            byArray[13] = 4;
                            byArray[14] = 4;
                            this.var_byte_arr_q = byArray;
                            return;
                        }
                    } else if (this.rN == 3) {
                        ++this.rE;
                        if (this.rE == 3) {
                            ah.s(36, 50);
                        }
                        if (this.rE > this.var_byte_arr_q.length - 1) {
                            this.rE = 0;
                            this.rN = 4;
                            byte[] byArray = new byte[51];
                            byArray[17] = 3;
                            byArray[18] = 3;
                            byArray[19] = 3;
                            byArray[23] = 4;
                            byArray[24] = 4;
                            byArray[25] = 4;
                            byArray[45] = 3;
                            byArray[46] = 3;
                            byArray[49] = 4;
                            byArray[50] = 4;
                            this.var_byte_arr_q = byArray;
                            return;
                        }
                    } else {
                        ++this.rE;
                        if (this.rE > this.var_byte_arr_q.length - 1) {
                            this.rE = 0;
                        }
                        if (ai_0.var_long_P - this.aL >= (long)this.af) {
                            am.a(16, 0, this.rp, this.rH, this.rI, 1, 0, (short)-1, null);
                            this.m(false);
                            this.fC = true;
                        }
                    }
                    return;
                }
            }
        }
        catch (Exception exception) {
            u_0.b("ERR update: " + exception.toString());
            this.fC = true;
        }
    }

    public final void aG(q_0 q_02) {
        try {
            if (this.fC || this.rD < 0) {
                return;
            }
            switch (this.rq) {
                case 0: 
                case 1: 
                case 2: {
                    if (this.var_a_bM_q != null) {
                        this.var_a_bM_q.a(this.rD / 5 % this.var_a_bM_q.tN, this.rw, this.rx, 0, 33, q_02);
                    }
                    return;
                }
                case 3: {
                    q_0 q_03 = q_02;
                    bn_0 bn_02 = this;
                    int n2 = 0;
                    while (n2 < bn_02.an.size()) {
                        ap_0 ap_02 = (ap_0)bn_02.an.elementAt(n2);
                        if (ap_02.pb - ap_02.pc >= 0 && ap_02.o != null) {
                            ap_02.o.a((ap_02.pb - ap_02.pc) / 3 % ap_02.o.tN, ap_02.oU, ap_02.oV, 0, 3, q_03);
                        }
                        ++n2;
                    }
                    return;
                }
                case 9: {
                    q_0 q_04 = q_02;
                    bn_0 bn_03 = this;
                    int n3 = 0;
                    while (n3 < bn_03.an.size()) {
                        bs_0 bs_02 = (bs_0)bn_03.an.elementAt(n3);
                        if (bs_02 != null) {
                            int n4 = 0;
                            if (n3 / 2 < bn_03.bW.length) {
                                n4 = bn_03.bW[n3 / 2];
                            }
                            q_04.p(n4);
                            q_04.b(bs_02.st / 1000, bs_02.su / 1000, bs_02.sv / 1000, bs_02.sw / 1000);
                            if (bs_02.fF) {
                                q_04.b(bs_02.st / 1000 + 1, bs_02.su / 1000, bs_02.sv / 1000 + 1, bs_02.sw / 1000);
                            }
                        }
                        ++n3;
                    }
                    return;
                }
                case 10: 
                case 11: {
                    q_0 q_05 = q_02;
                    bn_0 bn_04 = this;
                    int n5 = 0;
                    while (n5 < bn_04.an.size()) {
                        ap_0 ap_03 = (ap_0)bn_04.an.elementAt(n5);
                        if (bn_04.var_a_bM_q != null) {
                            bn_04.var_a_bM_q.a(ap_03.pd, ap_03.oU, ap_03.oV, 0, 3, q_05);
                        }
                        ++n5;
                    }
                }
                default: {
                    return;
                }
                case 16: {
                    if (this.rr == 0) {
                        this.d(q_02, 33);
                        return;
                    }
                    this.d(q_02, 3);
                    return;
                }
                case 17: {
                    this.d(q_02, 0);
                    return;
                }
                case 18: 
                case 19: 
                case 20: {
                    if (this.var_a_bM_arr_a[0] != null) {
                        if (this.var_byte_arr_q != null) {
                            this.var_a_bM_arr_a[0].a(this.var_byte_arr_q[this.rD % this.var_byte_arr_q.length], this.rw, this.rx, this.rB, 33, q_02);
                            break;
                        }
                        this.var_a_bM_arr_a[0].a(this.rD / this.rv % this.var_a_bM_arr_a[0].tN, this.rw, this.rx, this.rB, 33, q_02);
                    }
                    return;
                }
                case 21: 
                case 22: 
                case 23: {
                    if (this.var_a_bM_arr_a[0] != null) {
                        this.var_a_bM_arr_a[0].a(this.rD / this.rv % this.var_a_bM_arr_a[0].tN, this.rw, this.rx, this.rB, 3, q_02);
                    }
                    return;
                }
                case 24: {
                    if (this.var_a_bM_arr_a != null) {
                        q_02.f(this.rw, this.rx - this.rz / 2, this.ry, this.rz);
                        bM bM2 = this.var_a_bM_arr_a[0];
                        bM bM3 = this.var_a_bM_arr_a[1];
                        bM bM4 = this.var_a_bM_arr_a[2];
                        byte by2 = this.var_byte_arr_q[this.rD];
                        int n6 = this.rL;
                        int n7 = this.rx;
                        int n8 = this.rw;
                        byte by3 = by2;
                        bM bM5 = bM4;
                        bM bM6 = bM3;
                        bM bM7 = bM2;
                        q_0 q_06 = q_02;
                        int n9 = n6;
                        boolean bl2 = false;
                        if (bM7 != null && bM5 != null) {
                            bl2 = true;
                            n9 = n6 - (bM7.tL + bM5.tL);
                        }
                        if (n9 > 0) {
                            int n10 = n9 / bM6.tL;
                            if (n9 % bM6.tL > 0) {
                                ++n10;
                            }
                            if (this.rA == -1) {
                                int n11 = 0;
                                while (n11 < n10) {
                                    int n12 = n11 == n10 - 1 ? (bl2 ? n8 + bM5.tL : n8 + n6 - bM6.tL) : (bl2 ? n8 + bM5.tL + bM6.tL + n11 * bM6.tL : n8 + n11 * bM6.tL);
                                    bM6.a(by3, n12, n7 - bM6.tM / 2, 2, 0, q_06);
                                    ++n11;
                                }
                            } else {
                                int n13 = 0;
                                while (n13 < n10) {
                                    int n14 = n13 == n10 - 1 ? (bl2 ? n8 + n6 - (bM6.tL + bM5.tL) : n8 + n6 - bM6.tL) : (bl2 ? n8 + n13 * bM6.tL + bM7.tL : n8 + n13 * bM6.tL);
                                    bM6.a(by3, n14, n7 - bM6.tM / 2, 0, 0, q_06);
                                    ++n13;
                                }
                            }
                        }
                        if (this.rA == -1) {
                            if (bM7 != null) {
                                bM7.a(by3, n8 + n6 - bM7.tL, n7 - bM7.tM / 2, 2, 0, q_06);
                            }
                            if (bM5 != null) {
                                bM5.a(by3, n8, n7 - bM5.tM / 2, 2, 0, q_06);
                            }
                        } else {
                            if (bM7 != null) {
                                bM7.a(by3, n8, n7 - bM7.tM / 2, 0, 0, q_06);
                            }
                            if (bM5 != null) {
                                bM5.a(by3, n8 + n6 - bM5.tL - 1, n7 - bM5.tM / 2, 0, 0, q_06);
                            }
                        }
                        ai_0.an(q_02);
                        if (this.rA == -1 && this.var_a_bM_arr_a[0] != null) {
                            this.var_a_bM_arr_a[0].a(this.var_byte_arr_q[this.rD], this.rw + this.ry - this.var_a_bM_arr_a[0].tL, this.rx - this.var_a_bM_arr_a[0].tM / 2 - 1, 2, 0, q_02);
                        }
                    }
                    return;
                }
                case 25: {
                    q_0 q_07 = q_02;
                    bn_0 bn_05 = this;
                    int n15 = 0;
                    while (n15 < bn_05.an.size()) {
                        ap_0 ap_04 = (ap_0)bn_05.an.elementAt(n15);
                        if (ap_04.eP && !ap_04.eO) {
                            if (!ap_04.eQ) {
                                ap_04.a(q_07, ap_04.o, 3, false);
                            }
                            if (ap_04.eQ) {
                                ap_04.p.a(ap_04.pb / bn_05.rv % ap_04.p.tN, ap_04.oU, ap_04.oV, bn_05.rB, 3, q_07);
                            }
                        }
                        ++n15;
                    }
                    return;
                }
                case 26: {
                    if (this.var_a_bM_arr_a != null) {
                        if (this.var_byte_arr_q != null) {
                            this.var_a_bM_arr_a[0].a(this.var_byte_arr_q[this.rE], this.rH, this.rI, 0, 33, q_02);
                        }
                        if (this.rN == 1 || this.rN == 2) {
                            int n16 = 33;
                            int n17 = this.rO;
                            if (this.r[this.rF] == 0 || this.r[this.rF] == 1) {
                                n16 = 3;
                                n17 = 0;
                            }
                            this.var_a_bM_arr_a[1].a(this.r[this.rF], this.rw, this.rx + n17 + this.rG, 0, n16, q_02);
                        }
                    }
                    return;
                }
            }
        }
        catch (Exception exception) {
            u_0.b(exception.toString());
            this.fC = true;
        }
    }

    private void eN() {
        int n2 = u_0.b(3, 5);
        this.rt = 90;
        int n3 = 0;
        while (n3 < n2) {
            ap_0 ap_02 = new ap_0();
            new ap_0().oU = this.rw + u_0.h(4);
            ap_02.oV = this.rx + u_0.h(5);
            if (this.rr == 0) {
                ap_02.pc = u_0.g(10);
                int n4 = 1;
                if (n3 % 2 == 0) {
                    n4 = -1;
                }
                ap_02.oU = this.rw + u_0.g(d[5][0] / 2) * n4;
                ap_02.oV = this.rx - u_0.g(d[5][1] / 2);
                ap_02.o = new bM(7);
            }
            this.an.b(ap_02);
            ++n3;
        }
    }

    private void eO() {
        this.rw = this.s.var_int_p + 20 * this.s.var_int_x;
        this.ru = this.af / 15;
        if (this.b != null) {
            int n2 = 0;
            while (n2 < 15) {
                int n3;
                ap_0 ap_02 = new ap_0();
                new ap_0().o = this.var_a_bM_arr_a[0];
                ap_02.p = this.var_a_bM_arr_a[2];
                ap_02.oU = this.rw;
                ap_02.oV = this.rx;
                if (this.b != null) {
                    ap_02.oZ = this.b.oU;
                    ap_02.pa = this.b.oV;
                    if (this.rs > 0) {
                        ap_02.oZ += u_0.c(0, this.rs);
                        ap_02.pa += u_0.c(0, this.rs);
                    }
                }
                this.rL = u_0.b(9, 12);
                if (n2 == 14) {
                    ap_02.o = this.var_a_bM_arr_a[1];
                    ap_02.p = this.var_a_bM_arr_a[3];
                    ap_02.oZ = this.b.oU;
                    ap_02.pa = this.b.oV;
                    this.rL = 9;
                }
                ap_02.eP = false;
                ap_02.eQ = false;
                ap_02.eO = false;
                ap_02.oW = n3 = this.rL;
                n3 = ap_02.oZ - ap_02.oU;
                int n4 = ap_02.pa - ap_02.oV;
                int n5 = u_0.a(n3, n4);
                ap_02.pd = ap_02.m(n5);
                int n6 = u_0.d(n3, n4) / ap_02.oW;
                if (n6 == 0) {
                    n6 = 1;
                }
                n5 = n3 / n6;
                int n7 = n4 / n6;
                if (n5 == 0 && n3 < n6) {
                    int n8 = n5 = n3 < 0 ? -1 : 1;
                }
                if (n7 == 0 && n4 < n6) {
                    int n9 = n7 = n4 < 0 ? -1 : 1;
                }
                if (u_0.j(n5) > u_0.j(n3)) {
                    n5 = n3;
                }
                if (u_0.j(n7) > u_0.j(n4)) {
                    n7 = n4;
                }
                ap_02.oX = n5;
                ap_02.oY = n7;
                this.an.b(ap_02);
                ++n2;
            }
        } else {
            this.fC = true;
        }
    }

    private void j(int n2, int n3, int n4, int n5) {
        if (this.rD == -1) {
            this.an.aL();
        }
        this.bW = new int[4];
        if (n4 <= n3) {
            n4 = n3 + 1;
        }
        int n6 = 0;
        while (n6 < 4) {
            this.bW[n6] = u_0.g(2) == 0 ? n[this.rU][u_0.g(3)] : n[this.rU][2];
            ++n6;
        }
        n6 = 0;
        while (n6 < 4) {
            bs_0 bs_02 = new bs_0();
            int n7 = 45 + n6 * 45 - 5;
            int n8 = 5 + n6 * 45;
            if (n7 <= n8) {
                n7 = n8 + 1;
            }
            int n9 = u_0.b(n3, n4);
            int n10 = u_0.b(n2, n2 + 3);
            n8 = u_0.b(n8, n7);
            n7 = u_0.b(13, 23);
            boolean bl2 = u_0.g(4) == 0;
            n8 = u_0.f(n8 % 360);
            bs_02.a(this.rH - u_0.d(n8) * (n9 + n7), this.rI - u_0.e(n8) * (n9 + n7), this.rH - u_0.d(n8) * n7, this.rI - u_0.e(n8) * n7, u_0.d(n8) * n10, u_0.e(n8) * n10, bl2);
            this.an.b(bs_02);
            bs_02 = new bs_0();
            n8 = u_0.f((n8 + 180 + u_0.c(2, 5)) % 360);
            bs_02.a(this.rH - u_0.d(n8) * (n9 + n7), this.rI - u_0.e(n8) * (n9 + n7), this.rH - u_0.d(n8) * n7, this.rI - u_0.e(n8) * n7, u_0.d(n8) * n10, u_0.e(n8) * n10, bl2);
            this.an.b(bs_02);
            ++n6;
        }
    }

    private void eP() {
        this.var_a_bM_q = new bM(8);
        this.rt = u_0.b(23, 27);
        int n2 = u_0.b(1, 3);
        this.rM = this.rx - 40;
        int n3 = 0;
        while (n3 < n2) {
            ap_0 ap_02 = new ap_0();
            new ap_0().oU = this.rw + u_0.c(0, 20);
            ap_02.oV = this.rx + u_0.h(7);
            ap_02.pd = this.rq == 10 ? u_0.b(0, this.var_a_bM_q.tN - 2) : (this.rq == 11 ? u_0.b(2, this.var_a_bM_q.tN) : u_0.b(0, this.var_a_bM_q.tN));
            u_0.g(2);
            ap_02.oY = -u_0.b(1, 4);
            this.an.b(ap_02);
            ++n3;
        }
    }

    private void m(boolean bl2) {
        if (this.var_a_ap_0_arr_a != null) {
            int n2 = 0;
            while (n2 < this.var_a_ap_0_arr_a.length) {
                if (this.var_a_ap_0_arr_a[n2] != null) {
                    aV aV2;
                    if (this.var_a_ap_0_arr_a[n2].av == 0) {
                        aV2 = am.a_m_a(this.var_a_ap_0_arr_a[n2].pe);
                        if (aV2 != null) {
                            aV2.aq = bl2;
                            aV2.M = false;
                            aV2.bu = this.bU[n2];
                            aV2.bv = this.bV[n2];
                        }
                    } else {
                        aV2 = c_0.a_c_0_a().var_int_y == this.var_a_ap_0_arr_a[n2].pe ? c_0.a_c_0_a() : am.a_c_0_a(this.var_a_ap_0_arr_a[n2].pe);
                        if (aV2 != null) {
                            ((c_0)aV2).var_boolean_aq = bl2;
                            ((c_0)aV2).var_boolean_M = false;
                            ((c_0)aV2).bu = this.bU[n2];
                            ((c_0)aV2).bv = this.bV[n2];
                        }
                    }
                }
                ++n2;
            }
        }
    }

    private void eQ() {
        int n2;
        int n3 = 0;
        int[] nArray = null;
        int[] nArray2 = null;
        switch (this.rq) {
            case 16: {
                n3 = 26;
                if (this.rr == 0) {
                    nArray = new int[]{7};
                    nArray2 = new int[]{28};
                }
                if (this.rr != 1) break;
                nArray = new int[]{2};
                nArray2 = new int[]{23};
                break;
            }
            case 17: {
                n3 = 25;
                nArray = new int[]{2};
                nArray2 = new int[]{16};
                break;
            }
            case 18: {
                n3 = 24;
                nArray = new int[1];
                nArray2 = new int[]{9};
                break;
            }
            case 19: {
                n3 = 25;
                nArray = new int[1];
                nArray2 = new int[]{14};
                break;
            }
            case 20: {
                n3 = 26;
                nArray = new int[1];
                nArray2 = new int[]{21};
                break;
            }
            case 21: {
                n3 = 24;
                nArray = new int[]{1};
                nArray2 = new int[]{10};
                break;
            }
            case 22: {
                n3 = 25;
                nArray = new int[]{1};
                nArray2 = new int[]{15};
                break;
            }
            case 23: {
                n3 = 26;
                nArray = new int[]{1};
                nArray2 = new int[]{22};
                break;
            }
            case 24: {
                n3 = 24;
                nArray = new int[]{2, 3, 4};
                nArray2 = new int[]{11, 12, 13};
                break;
            }
            case 25: {
                n3 = 25;
                nArray = new int[]{3, 4, 5, 6};
                nArray2 = new int[]{17, 18, 19, 20};
                break;
            }
            case 26: {
                n3 = 26;
                n2 = 0;
                int n4 = 0;
                if (this.rr == 0) {
                    n2 = 4;
                    n4 = 25;
                } else if (this.rr == 1) {
                    n2 = 5;
                    n4 = 26;
                } else if (this.rr == 2) {
                    n2 = 6;
                    n4 = 27;
                }
                nArray = new int[]{n2, 3};
                nArray2 = new int[]{n4, 24};
            }
        }
        if (nArray != null && nArray2 != null) {
            this.var_a_bM_arr_a = new bM[nArray.length];
            n2 = 0;
            while (n2 < nArray.length) {
                bM bM2 = a.af.a_bM_a("Skills_" + n3 + "_" + this.rp + "_" + nArray[n2]);
                if (bM2 == null) {
                    bM2 = new bM(nArray2[n2]);
                }
                if (bM2 != null) {
                    this.var_a_bM_arr_a[n2] = bM2;
                }
                ++n2;
            }
        }
    }

    private void d(q_0 q_02, int n2) {
        this.var_a_bM_arr_a[0].a(this.rD / this.rv % this.var_a_bM_arr_a[0].tN, this.rw, this.rx, this.rA, n2, q_02);
    }
}

