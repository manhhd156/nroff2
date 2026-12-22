/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.A;
import a.D;
import a.O;
import a.a.B;
import a.a.r_0;
import a.aV;
import a.aY;
import a.aZ;
import a.af;
import a.ai_0;
import a.am;
import a.aq_0;
import a.ax_0;
import a.b_0;
import a.ba;
import a.bg_0;
import a.bi_0;
import a.bq_0;
import a.br;
import a.c_0;
import a.g_0;
import a.l_0;
import a.n;
import a.q_0;
import a.u_0;
import javax.microedition.lcdui.Image;
import patch.SatelliteSystem;
import patch.ServerGameClock;

public class m
implements aV {
    public static A[] var_a_A_arr_a;
    public String s;
    public int z;
    public int A;
    public int var_int_B;
    public int var_int_C = -1;
    public boolean var_boolean_k = true;
    boolean aD;
    short t;
    public boolean aE;
    public boolean var_boolean_v = false;
    public int ad;
    public long o;
    public int bi;
    public long var_long_B;
    public long var_long_C;
    public int cp;
    public int cq;
    public int cw = 1;
    private int cx = 1;
    public int cy;
    public int cz;
    public int cA;
    public int cB;
    public int cC;
    public int cD;
    public int cl;
    public int cm;
    public int cE;
    public int cF;
    public boolean aF;
    public boolean aG;
    public boolean aH;
    private boolean var_boolean_n;
    private O var_a_O_i = new O("vMobMove");
    public int cG;
    public c_0 var_a_c_0_f;
    public long D;
    public long E;
    public int cH;
    public int cI;
    public byte var_byte_v;
    public boolean aI;
    public boolean aJ;
    public static O var_a_O_j;
    public static O var_a_O_k;
    public boolean aq = false;
    public int bu;
    public int bv;
    public int var_int_g;
    public int h;
    private boolean var_boolean_e;
    private int var_int_i;
    private boolean var_boolean_f = true;
    private int var_int_j;
    private int var_int_k;
    public static Image r;
    private boolean N;
    private int av;
    private int cJ;
    private int ax;
    public int cK;
    public boolean aK = true;
    private int[] var_int_arr_a;
    private int[] var_int_arr_e;
    private int[] x;
    private int[] c;
    private int[] var_int_arr_d;
    private int[] y;
    public int aW;
    public int cL;
    public int cM;
    public Image var_javax_microedition_lcdui_Image_n;
    private int cN;
    public boolean M;
    public c_0 var_a_c_0_g;
    public boolean aL;
    private m var_a_m_d;
    private int cO;
    public boolean ai;
    public boolean ak;
    private int[][] var_int_arr_arr_d;
    private boolean aM;

    static {
        var_a_O_j = new O("lastMob");
        var_a_O_k = new O("newMob");
        r = af.b("/mainImage/myTexture2dmobHP.png");
    }

    public final boolean p() {
        return this instanceof b_0 || this instanceof bg_0 || this instanceof bi_0 || this instanceof br;
    }

    public m() {
        int[] nArray = new int[12];
        nArray[8] = 1;
        nArray[9] = 1;
        nArray[10] = 1;
        nArray[11] = 1;
        this.var_int_arr_a = nArray;
        this.var_int_arr_e = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 2, 2, 2};
        this.x = new int[]{1, 1, 2, 2, 3, 3, 2};
        this.c = new int[]{4, 5, 6};
        this.var_int_arr_d = new int[]{7, 8, 9};
        this.y = new int[1];
        this.aW = 24;
        this.cL = 100;
        this.cM = 100;
        this.cN = 0;
        this.M = false;
        byte[] byArray = new byte[]{-1, 1};
        this.aL = false;
        int[][] nArrayArray = new int[6][];
        int[] nArray2 = new int[8];
        nArray2[4] = 1;
        nArray2[5] = 1;
        nArray2[6] = 1;
        nArray2[7] = 1;
        nArrayArray[0] = nArray2;
        int[] nArray3 = new int[8];
        nArray3[4] = 1;
        nArray3[5] = 1;
        nArray3[6] = 1;
        nArray3[7] = 1;
        nArrayArray[1] = nArray3;
        int[] nArray4 = new int[8];
        nArray4[4] = 1;
        nArray4[5] = 1;
        nArray4[6] = 1;
        nArray4[7] = 1;
        nArrayArray[2] = nArray4;
        int[] nArray5 = new int[8];
        nArray5[4] = 1;
        nArray5[5] = 1;
        nArray5[6] = 1;
        nArray5[7] = 1;
        nArrayArray[3] = nArray5;
        int[] nArray6 = new int[8];
        nArray6[4] = 1;
        nArray6[5] = 1;
        nArray6[6] = 1;
        nArray6[7] = 1;
        nArrayArray[4] = nArray6;
        int[] nArray7 = new int[8];
        nArray7[4] = 1;
        nArray7[5] = 1;
        nArray7[6] = 1;
        nArray7[7] = 1;
        nArrayArray[5] = nArray7;
        this.var_int_arr_arr_d = nArrayArray;
        this.aM = true;
    }

    public final void ao() {
        if (m.var_a_A_arr_a[this.cG].d == null) {
            m.var_a_A_arr_a[this.cG].d = new bq_0();
            String string = "/Mob/" + this.cG;
            if (r_0.a().gk && a.a.B.a(this.cG, m.var_a_A_arr_a[this.cG].d)) {
                this.cl = m.var_a_A_arr_a[this.cG].d.sh;
                this.cm = m.var_a_A_arr_a[this.cG].d.si;
            } else if ("".getClass().getResourceAsStream(string) != null) {
                m.var_a_A_arr_a[this.cG].d.u(String.valueOf(string) + "/data");
                m.var_a_A_arr_a[this.cG].d.bW = af.b(String.valueOf(string) + "/img.png");
            } else {
                aY.a().K(this.cG);
            }
            if (var_a_O_j.size() > 15) {
                m.var_a_A_arr_a[Integer.parseInt((String)((String)m.var_a_O_j.elementAt((int)0)))].d = null;
                var_a_O_j.o(0);
            }
            var_a_O_j.b(String.valueOf(this.cG));
        } else {
            this.cl = m.var_a_A_arr_a[this.cG].d.sh;
            this.cm = m.var_a_A_arr_a[this.cG].d.si;
        }
    }

    public void a(short s) {
        this.aD = true;
        this.t = s;
    }

    public void void_b() {
        this.aD = false;
    }

    public m(int n2, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, int n3, int n4, long l2, byte by2, long l3, short s, short s2, byte by3, byte by4) {
        int[] nArray = new int[12];
        nArray[8] = 1;
        nArray[9] = 1;
        nArray[10] = 1;
        nArray[11] = 1;
        this.var_int_arr_a = nArray;
        this.var_int_arr_e = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 2, 2, 2};
        this.x = new int[]{1, 1, 2, 2, 3, 3, 2};
        this.c = new int[]{4, 5, 6};
        this.var_int_arr_d = new int[]{7, 8, 9};
        this.y = new int[1];
        this.aW = 24;
        this.cL = 100;
        this.cM = 100;
        this.cN = 0;
        this.M = false;
        byte[] byArray = new byte[]{-1, 1};
        this.aL = false;
        int[][] nArrayArray = new int[6][];
        int[] nArray2 = new int[8];
        nArray2[4] = 1;
        nArray2[5] = 1;
        nArray2[6] = 1;
        nArray2[7] = 1;
        nArrayArray[0] = nArray2;
        int[] nArray3 = new int[8];
        nArray3[4] = 1;
        nArray3[5] = 1;
        nArray3[6] = 1;
        nArray3[7] = 1;
        nArrayArray[1] = nArray3;
        int[] nArray4 = new int[8];
        nArray4[4] = 1;
        nArray4[5] = 1;
        nArray4[6] = 1;
        nArray4[7] = 1;
        nArrayArray[2] = nArray4;
        int[] nArray5 = new int[8];
        nArray5[4] = 1;
        nArray5[5] = 1;
        nArray5[6] = 1;
        nArray5[7] = 1;
        nArrayArray[3] = nArray5;
        int[] nArray6 = new int[8];
        nArray6[4] = 1;
        nArray6[5] = 1;
        nArray6[6] = 1;
        nArray6[7] = 1;
        nArrayArray[4] = nArray6;
        int[] nArray7 = new int[8];
        nArray7[4] = 1;
        nArray7[5] = 1;
        nArray7[6] = 1;
        nArray7[7] = 1;
        nArrayArray[5] = nArray7;
        this.var_int_arr_arr_d = nArrayArray;
        this.aM = true;
        this.aF = bl3;
        this.aG = bl5;
        this.aH = bl6;
        this.cH = n4;
        this.cF = n2;
        this.cG = n3;
        this.var_long_B = l2;
        short s3 = s;
        this.cp = s3;
        this.cC = s3;
        short s4 = s2;
        this.cq = s4;
        this.cD = s4;
        this.cy = by3;
        if (n3 != 70) {
            m.ap();
            this.ao();
        }
        if (!m.a(String.valueOf(n3))) {
            var_a_O_k.b(String.valueOf(n3));
        }
        this.var_long_C = l3;
        this.var_byte_v = by4;
        this.aq();
        this.var_boolean_n = false;
        this.var_int_g = s;
        this.h = s2;
        if (this.q()) {
            int[] nArray8 = new int[17];
            nArray8[5] = 1;
            nArray8[6] = 1;
            nArray8[7] = 1;
            nArray8[8] = 1;
            nArray8[9] = 1;
            nArray8[10] = 2;
            nArray8[11] = 2;
            nArray8[12] = 2;
            nArray8[13] = 2;
            nArray8[14] = 2;
            nArray8[15] = 2;
            nArray8[16] = 2;
            this.var_int_arr_a = nArray8;
            int[] nArray9 = new int[17];
            nArray9[5] = 1;
            nArray9[6] = 1;
            nArray9[7] = 1;
            nArray9[8] = 1;
            nArray9[9] = 1;
            nArray9[10] = 2;
            nArray9[11] = 2;
            nArray9[12] = 2;
            nArray9[13] = 2;
            nArray9[14] = 2;
            nArray9[15] = 2;
            nArray9[16] = 2;
            this.var_int_arr_e = nArray9;
            int[] nArray10 = new int[17];
            nArray10[5] = 1;
            nArray10[6] = 1;
            nArray10[7] = 1;
            nArray10[8] = 1;
            nArray10[9] = 1;
            nArray10[10] = 2;
            nArray10[11] = 2;
            nArray10[12] = 2;
            nArray10[13] = 2;
            nArray10[14] = 2;
            nArray10[15] = 2;
            nArray10[16] = 2;
            this.x = nArray10;
            this.c = new int[]{3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5};
            this.var_int_arr_d = new int[]{3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5};
        } else if (this.r()) {
            int[] nArray11 = new int[12];
            nArray11[8] = 1;
            nArray11[9] = 1;
            nArray11[10] = 1;
            nArray11[11] = 1;
            this.var_int_arr_a = nArray11;
            this.var_int_arr_e = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 1, 1, 1, 1, 3, 3, 3, 3};
            this.x = new int[]{1, 1, 2, 2, 1, 1, 3, 3};
            this.c = new int[]{4, 4, 4, 5, 5, 5, 6, 6, 6, 6, 6};
            this.var_int_arr_d = new int[]{7, 7, 7, 8, 8, 8, 9, 9, 9, 9, 9};
        } else if (this.boolean_a()) {
            int[] nArray12 = new int[12];
            nArray12[8] = 1;
            nArray12[9] = 1;
            nArray12[10] = 1;
            nArray12[11] = 1;
            this.var_int_arr_a = nArray12;
            this.var_int_arr_e = new int[]{2, 2, 3, 3, 2, 2, 4, 4, 2, 2, 3, 3, 2, 2, 4, 4};
            this.x = new int[]{2, 2, 3, 3, 2, 2, 4, 4};
            this.c = new int[]{5, 6, 7, 8, 9, 10, 11, 12};
            this.var_int_arr_d = new int[]{5, 12, 13, 14};
        } else {
            int[] nArray13 = new int[12];
            nArray13[8] = 1;
            nArray13[9] = 1;
            nArray13[10] = 1;
            nArray13[11] = 1;
            this.var_int_arr_a = nArray13;
            this.var_int_arr_e = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 2, 2, 2};
            this.x = new int[]{1, 1, 2, 2, 3, 3, 2};
            this.c = new int[]{4, 5, 6};
            this.var_int_arr_d = new int[]{7, 8, 9};
        }
        u_0.c("MOB ID= " + n2);
    }

    private static boolean a(String string) {
        int n2 = 0;
        while (n2 < var_a_O_k.size()) {
            if (((String)var_a_O_k.elementAt(n2)).equals(string)) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    private static void ap() {
        int n2 = 0;
        int n3 = 0;
        while (n3 < var_a_A_arr_a.length) {
            if (m.var_a_A_arr_a[n3].d != null) {
                ++n2;
            }
            ++n3;
        }
        if (n2 >= 10) {
            n3 = 0;
            while (n3 < var_a_A_arr_a.length) {
                if (m.var_a_A_arr_a[n3].d != null && n2 > 5) {
                    m.var_a_A_arr_a[n3].d = null;
                }
                ++n3;
            }
        }
    }

    public void a(int[] nArray) {
        if (this.var_int_j > nArray.length - 1) {
            this.var_int_j = 0;
        }
        this.var_int_k = nArray[this.var_int_j];
        ++this.var_int_j;
    }

    public void void_c() {
        if (this.cK == 0 && ai_0.jW % 25 == 0) {
            ax_0.a(114, this, 1);
        }
        if (this.cK == 1 && ai_0.jW % 4 == 0) {
            ax_0.a(132, this, 1);
        }
        if (this.cK == 2 && ai_0.jW % 7 == 0) {
            ax_0.a(131, this, 1);
        }
    }

    public void void_d() {
        if (!this.aq) {
            this.ar();
            if (this.ai && ai_0.jW % 5 == 0) {
                ax_0.h(113, this.cp, this.cq, 1);
            }
            if (this.ak && ai_0.jW % 10 == 0) {
                l_0.b(new D(41, this.cp, this.cq, 3, 1, 1));
            }
            if (!ai_0.cg && this.cy != 1 && this.cy != 0 && !ai_0.cg && ai_0.jW % (15 + (this.cF << 1)) == 0) {
                int n2 = 0;
                while (n2 < am.U.size()) {
                    c_0 c_02 = (c_0)am.U.elementAt(n2);
                    if (c_02 != null && c_02.var_boolean_Q && c_02.var_int_S == 32) {
                        c_0 c_03 = new c_0();
                        new c_0().var_int_p = c_02.var_int_p;
                        c_03.var_int_q = c_02.var_int_q - c_02.var_int_P;
                        if (c_02.var_int_D == 0) {
                            a.n.a(this.cp + this.cw * this.cl, this.cq, this.boolean_d(), -100L, -100L, c_03, 25);
                        }
                    }
                    ++n2;
                }
                if (c_0.a_c_0_a().var_boolean_Q && c_0.a_c_0_a().var_int_S == 32) {
                    c_0 c_04 = new c_0();
                    new c_0().var_int_p = c_0.a_c_0_a().var_int_p;
                    c_04.var_int_q = c_0.a_c_0_a().var_int_q - c_0.a_c_0_a().var_int_P;
                    if (c_0.a_c_0_a().var_int_D == 0) {
                        a.n.a(this.cp + this.cw * this.cl, this.cq, this.boolean_d(), -100L, -100L, c_04, 25);
                    }
                }
            }
            if (this.bi != 0 && ai_0.jW % 5 == 0) {
                l_0.b(new D(this.bi, this.cp, this.cq + 24, 3, 5, 1));
            }
            if (this.var_boolean_v) {
                long l2;
                if (ai_0.jW % 5 == 0) {
                    ax_0.h(113, this.cp, this.cq, 1);
                }
                if ((l2 = ServerGameClock.nowMillis()) - this.o >= 1000L) {
                    --this.ad;
                    this.o = l2;
                    if (this.ad < 0) {
                        this.var_boolean_v = false;
                        this.ad = 0;
                    }
                }
                this.var_int_k = this.s() ? this.y[ai_0.jW % this.y.length] : (this.q() ? this.c[ai_0.jW % this.c.length] : (this.r() ? (ai_0.jW % 20 > 5 ? 11 : 10) : (this.boolean_a() ? (ai_0.jW % 20 > 5 ? 1 : 15) : (ai_0.jW % 20 > 5 ? 11 : 10))));
            }
            if (this.boolean_c()) {
                if (this.var_boolean_f) {
                    m m2 = this;
                    byte by2 = ba.aA;
                    this.var_int_g = this.cp;
                    this.var_int_i = 0;
                    if (this.h > 0 && !ba.c(this.var_int_g, this.h, 2)) {
                        if (ba.g(this.var_int_g / by2, this.h / by2) == 0) {
                            this.var_boolean_e = true;
                        } else if (ba.g(this.var_int_g / by2, this.h / by2) != 0 && !ba.c(this.var_int_g, this.h, 2)) {
                            this.var_int_g = this.cp;
                            this.h = this.cq;
                            this.var_boolean_e = false;
                        }
                        while (m2.var_boolean_e && m2.var_int_i < 10) {
                            ++m2.var_int_i;
                            m2.h += 24;
                            if (!ba.c(m2.var_int_g, m2.h, 2)) continue;
                            if (m2.h % 24 == 0) break;
                            m2.h -= m2.h % 24;
                            break;
                        }
                    }
                }
                if (this.var_a_O_i != null || m.var_a_A_arr_a[this.cG].w == 0) {
                    if (this.cy != 3 && this.aK) {
                        if (this.var_a_c_0_f != null) {
                            this.var_a_c_0_f.a(this.D, this.E, false, true);
                        } else if (this.var_a_m_d != null) {
                            this.var_a_m_d.void_e();
                        }
                        this.aK = false;
                    }
                    if (this.var_byte_v > 0) {
                        this.void_c();
                    }
                    switch (this.cy) {
                        case 1: {
                            this.aF = false;
                            this.aG = false;
                            this.aH = false;
                            this.cq += this.cz;
                            if (ai_0.jW % 2 == 0) {
                                if (this.cA > 1) {
                                    --this.cA;
                                } else if (this.cA < -1) {
                                    ++this.cA;
                                }
                            }
                            this.cp += this.cA;
                            this.var_int_k = this.s() ? this.y[ai_0.jW % this.y.length] : (this.q() ? this.c[ai_0.jW % this.c.length] : (!this.r() && this.boolean_a() ? 15 : 11));
                            if (this.var_boolean_n) {
                                this.var_boolean_n = false;
                                if (this.aJ) {
                                    int n3 = 0;
                                    while (n3 < am.var_a_O_X.size()) {
                                        if (((m)am.var_a_O_X.elementAt((int)n3)).cF == this.cF) {
                                            am.var_a_O_X.o(n3);
                                        }
                                        ++n3;
                                    }
                                }
                                this.cz = 0;
                                this.cA = 0;
                                this.cq = 0;
                                this.cp = 0;
                                this.var_long_B = this.a_A_a().H;
                                this.cy = 0;
                                this.cE = 0;
                                return;
                            }
                            if ((ba.h(this.cp, this.cq) & 2) == 2) {
                                int n4 = this.cz = this.cz > 4 ? -4 : -this.cz;
                                if (this.cB == 0) {
                                    this.cB = 16;
                                }
                            } else {
                                ++this.cz;
                            }
                            if (this.cB <= 0) break;
                            --this.cB;
                            if (this.cB != 0) break;
                            this.var_boolean_n = true;
                            return;
                        }
                        case 2: {
                            if (this.bi != 0) {
                                return;
                            }
                            if (this.var_boolean_v) {
                                return;
                            }
                            if (this.ai) {
                                return;
                            }
                            if (this.ak) {
                                return;
                            }
                            this.cE = 0;
                            this.a(this.var_int_arr_a);
                            switch (m.var_a_A_arr_a[this.cG].y) {
                                case 0: 
                                case 1: 
                                case 2: 
                                case 3: {
                                    ++this.cz;
                                    if (this.cz <= 10 + this.cF % 10 || this.var_a_c_0_f != null && u_0.j(this.var_a_c_0_f.var_int_p - this.cp) <= 80 || this.var_a_m_d != null && u_0.j(this.var_a_m_d.cp - this.cp) <= 80) break;
                                    this.cy = 5;
                                    break;
                                }
                                case 4: 
                                case 5: {
                                    ++this.cz;
                                    if (this.cz <= this.cF % 3 || this.var_a_c_0_f != null && u_0.j(this.var_a_c_0_f.var_int_p - this.cp) <= 80 || this.var_a_m_d != null && u_0.j(this.var_a_m_d.cp - this.cp) <= 80) break;
                                    this.cy = 5;
                                }
                            }
                            if (this.var_a_c_0_f != null && ai_0.jW % (10 + this.cz % 20) == 0) {
                                this.cw = this.var_a_c_0_f.var_int_p > this.cp ? 1 : -1;
                            } else if (this.var_a_m_d != null && ai_0.jW % (10 + this.cz % 20) == 0) {
                                this.cw = this.var_a_m_d.cp > this.cp ? 1 : -1;
                            }
                            if (this.cO > 0) {
                                --this.cO;
                                this.cy = 2;
                            }
                            return;
                        }
                        case 3: {
                            if (this.bi != 0) {
                                return;
                            }
                            if (this.ai) {
                                return;
                            }
                            if (this.ak) {
                                return;
                            }
                            if (this.var_boolean_v) {
                                return;
                            }
                            this.f();
                            return;
                        }
                        case 4: {
                            if (this.bi != 0) {
                                return;
                            }
                            if (this.ai) {
                                return;
                            }
                            if (this.ak) {
                                return;
                            }
                            if (this.var_boolean_v) {
                                return;
                            }
                            this.cE = 0;
                            ++this.cz;
                            if (this.cz <= 40 + this.cF % 5) break;
                            this.cq -= 2;
                            this.cy = 5;
                            this.cz = 0;
                            return;
                        }
                        case 5: {
                            if (this.bi != 0) {
                                return;
                            }
                            if (this.ai) {
                                return;
                            }
                            if (this.ak) {
                                return;
                            }
                            if (this.var_boolean_v) {
                                if (m.var_a_A_arr_a[this.cG].y == 4) {
                                    ++this.ax;
                                    ++this.av;
                                    this.cJ += !this.N ? 1 : -1;
                                    if (this.av == 10) {
                                        this.av = 0;
                                        this.N = !this.N;
                                    }
                                }
                                return;
                            }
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
                            if (!this.aK && ai_0.jW % 4 == 0) {
                                this.var_int_k = this.s() ? this.y[ai_0.jW % this.y.length] : (this.q() ? this.c[ai_0.jW % this.c.length] : (this.r() ? (this.var_int_k != 10 ? 10 : 11) : (this.boolean_a() ? (this.var_int_k != 1 ? 1 : 15) : (this.var_int_k != 10 ? 10 : 11))));
                            }
                            --this.cE;
                            if (this.cE <= 0 && (this.s() || this.q() || this.r() && this.var_int_k == 11 || this.boolean_a() && this.var_int_k == 15 || this.cG < 58 && this.var_int_k == 11)) {
                                if (!(this.var_a_c_0_g != null && this.aL || this.var_long_B == 0L)) {
                                    this.cy = 5;
                                    if (this.var_a_c_0_g != null) {
                                        this.cw = -this.var_a_c_0_g.var_int_x;
                                        if (u_0.j(this.cp - this.var_a_c_0_g.var_int_p) < 24) {
                                            this.cy = 2;
                                        }
                                    }
                                    this.cB = 0;
                                    this.cA = 0;
                                    this.cz = 0;
                                    this.cE = 0;
                                } else {
                                    this.cy = 1;
                                    this.cA = this.var_a_c_0_g.var_int_x << 1;
                                    this.cz = -3;
                                    this.cB = 0;
                                }
                                this.var_a_c_0_g = null;
                                return;
                            }
                            if (m.var_a_A_arr_a[this.cG].y == 0 || this.var_a_c_0_g == null) break;
                            int n5 = -this.var_a_c_0_g.var_int_x << 1;
                            if (this.cp <= this.cC - m.var_a_A_arr_a[this.cG].w || this.cp >= this.cC + m.var_a_A_arr_a[this.cG].w) break;
                            this.cp -= n5;
                        }
                    }
                }
            }
        }
    }

    public void void_e() {
        if (this.var_long_B > 0L && this.cy != 3 && this.cy != 7) {
            this.cE = 4;
            this.cy = 7;
            if (this.a_A_a().y != 0 && u_0.j(this.cp - this.cC) < 30) {
                this.cp -= 10 * this.cw;
            }
        }
    }

    public static bi_0 a_bi_0_a() {
        int n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n2);
            if (m2 instanceof bi_0) {
                return (bi_0)m2;
            }
            ++n2;
        }
        return null;
    }

    public static bg_0 a_bg_0_a() {
        int n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n2);
            if (m2 instanceof bg_0) {
                return (bg_0)m2;
            }
            ++n2;
        }
        return null;
    }

    public static b_0 a_b_0_a() {
        int n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n2);
            if (m2 instanceof b_0) {
                return (b_0)m2;
            }
            ++n2;
        }
        return null;
    }

    public static br a(byte by2) {
        m m2 = (m)am.var_a_O_X.elementAt(by2);
        return m2 instanceof br ? (br)m2 : null;
    }

    public void c(c_0 c_02) {
        if (c_02 == null || this.var_a_c_0_f != c_02) {
            return;
        }
        this.var_a_c_0_f = null;
        this.var_a_m_d = null;
        this.aK = false;
        this.cz = 0;
        this.cA = 0;
        this.cB = 0;
        this.var_int_j = 0;
        this.cO = 0;
        if (this.var_long_B > 0L && this.cy == 3) {
            this.cy = 2;
        }
    }

    public void a(c_0 c_02) {
        if (!SatelliteSystem.allowMobTarget(this, c_02)) {
            return;
        }
        this.aK = true;
        this.var_a_m_d = null;
        this.var_a_c_0_f = c_02;
        this.cz = 0;
        this.cA = 0;
        this.cy = 3;
        this.var_int_j = 0;
        this.cw = c_02.var_int_p > this.cp ? 1 : -1;
        int n2 = c_02.var_int_p;
        int n3 = c_02.var_int_q;
        this.cB = u_0.j(n2 - this.cp) < this.cl << 1 && u_0.j(n3 - this.cq) < this.cm << 1 ? 0 : 1;
    }

    boolean boolean_a() {
        return this.cG >= 58 && this.cG <= 65 || this.cG == 67 || this.cG == 68;
    }

    private boolean q() {
        return this.cG == 76;
    }

    private boolean r() {
        return this.cG >= 73 && !this.q();
    }

    public void f() {
        int[] nArray;
        int[] nArray2 = nArray = this.cB == 0 ? this.c : this.var_int_arr_d;
        if (this.var_int_j < nArray.length) {
            this.a(nArray);
            if (this.cp >= am.kZ && this.cp <= am.kZ + ai_0.jZ && this.cB == 0 && ai_0.jW % 2 == 0) {
                aZ.a();
            }
        }
        if (this.cz == 0) {
            int n2;
            int n3 = this.var_a_c_0_f != null ? this.var_a_c_0_f.var_int_p : this.var_a_m_d.cp;
            int n4 = n2 = this.var_a_c_0_f != null ? this.var_a_c_0_f.var_int_q : this.var_a_m_d.cq;
            if (!this.r()) {
                if (this.cp > this.cC + m.var_a_A_arr_a[this.cG].w) {
                    this.cz = 1;
                }
                if (this.cp < this.cC - m.var_a_A_arr_a[this.cG].w) {
                    this.cz = 1;
                }
            }
            if (!(m.var_a_A_arr_a[this.cG].y != 4 && m.var_a_A_arr_a[this.cG].y != 5 || this.aF)) {
                this.cq += (n2 - this.cq) / 20;
            }
            ++this.cA;
            if (this.cA > nArray.length - 1 || this.cz == 1) {
                this.cz = 1;
                if (this.cB == 0) {
                    if (this.var_a_c_0_f != null) {
                        this.var_a_c_0_f.a(this.D, this.E, false, true);
                    } else {
                        this.var_a_m_d.void_e();
                    }
                    this.aK = false;
                } else {
                    if (this.var_a_c_0_f != null) {
                        a.n.a(this.cp + this.cw * this.cl, this.cq, this.boolean_d(), this.D, this.E, this.var_a_c_0_f, this.a_A_a().z);
                    } else {
                        c_0 c_02 = new c_0();
                        new c_0().var_int_p = this.var_a_m_d.cp;
                        c_02.var_int_q = this.var_a_m_d.cq;
                        c_02.var_int_y = -100;
                        a.n.a(this.cp + this.cw * this.cl, this.cq, this.boolean_d(), this.D, this.E, c_02, this.a_A_a().z);
                    }
                    this.aK = false;
                }
            }
            this.cw = this.cp < n3 ? 1 : -1;
        } else if (this.cz == 1 && this.var_int_j == nArray.length) {
            this.cy = 2;
            this.cz = 0;
            this.cA = 0;
            this.var_int_j = 0;
        }
        if (this.var_int_j == 5 && this.var_a_c_0_f != null && this.var_a_c_0_f.var_int_y == c_0.a_c_0_a().var_int_y) {
            if (this.cG == 88 && this.cB != 0) {
                am.mf = 2;
            }
            if (this.cG == 89) {
                am.mf = 2;
            }
        }
    }

    public void g() {
        try {
            if (this.aL) {
                this.cy = 1;
                this.cA = this.var_a_c_0_g.var_int_x << 3;
                this.cz = -5;
                this.cB = 0;
            }
            if (this.aG) {
                return;
            }
            if (this.aF || this.aH) {
                this.a(this.var_int_arr_a);
                return;
            }
            switch (m.var_a_A_arr_a[this.cG].y) {
                case 0: {
                    if (!this.q()) {
                        this.var_int_k = 0;
                        return;
                    }
                    this.var_int_k = this.var_int_arr_a[ai_0.jW % this.var_int_arr_a.length];
                    break;
                }
                case 1: 
                case 2: 
                case 3: {
                    byte by2 = m.var_a_A_arr_a[this.cG].x;
                    if (m.var_a_A_arr_a[this.cG].x == 1) {
                        if (ai_0.jW % 2 == 1) {
                            return;
                        }
                    } else if (by2 > 2) {
                        by2 = (byte)(by2 + this.cF % 2);
                    } else if (ai_0.jW % 2 == 1) {
                        by2 = (byte)(by2 - 1);
                    }
                    this.cp += by2 * this.cw;
                    if (this.cp > this.cC + m.var_a_A_arr_a[this.cG].w) {
                        this.cw = -1;
                    } else if (this.cp < this.cC - m.var_a_A_arr_a[this.cG].w) {
                        this.cw = 1;
                    }
                    if (u_0.j(this.cp - c_0.a_c_0_a().var_int_p) < 40 && u_0.j(this.cp - this.cC) < m.var_a_A_arr_a[this.cG].w) {
                        int n2 = this.cw = this.cp > c_0.a_c_0_a().var_int_p ? -1 : 1;
                        if (u_0.j(this.cp - c_0.a_c_0_a().var_int_p) < 20) {
                            this.cp -= this.cw * 10;
                        }
                        this.cy = 2;
                        this.cO = 20;
                    }
                    this.a(this.cl > 30 ? this.var_int_arr_e : this.x);
                    return;
                }
                case 4: {
                    byte by3 = m.var_a_A_arr_a[this.cG].x;
                    by3 = (byte)(m.var_a_A_arr_a[this.cG].x + this.cF % 2);
                    this.cp += by3 * this.cw;
                    if (ai_0.jW % 10 > 2) {
                        this.cq += by3 * this.cx;
                    }
                    if (this.cp > this.cC + m.var_a_A_arr_a[this.cG].w) {
                        this.cw = -1;
                        this.cy = 2;
                        this.cO = ai_0.jW % 20 + 20;
                        this.cz = 0;
                    } else if (this.cp < this.cC - m.var_a_A_arr_a[this.cG].w) {
                        this.cw = 1;
                        this.cy = 2;
                        this.cO = ai_0.jW % 20 + 20;
                        this.cz = 0;
                    }
                    if (this.cq > this.cD + 24) {
                        this.cx = -1;
                    } else if (this.cq < this.cD - (20 + ai_0.jW % 10)) {
                        this.cx = 1;
                    }
                    this.a(this.var_int_arr_e);
                    return;
                }
                case 5: {
                    byte by4 = m.var_a_A_arr_a[this.cG].x;
                    by4 = (byte)(m.var_a_A_arr_a[this.cG].x + this.cF % 2);
                    this.cp += by4 * this.cw;
                    by4 = (byte)(by4 + (ai_0.jW + this.cF) % 2);
                    if (ai_0.jW % 10 > 2) {
                        this.cq += by4 * this.cx;
                    }
                    if (this.cp > this.cC + m.var_a_A_arr_a[this.cG].w) {
                        this.cw = -1;
                        this.cy = 2;
                        this.cO = ai_0.jW % 20 + 20;
                        this.cz = 0;
                    } else if (this.cp < this.cC - m.var_a_A_arr_a[this.cG].w) {
                        this.cw = 1;
                        this.cy = 2;
                        this.cO = ai_0.jW % 20 + 20;
                        this.cz = 0;
                    }
                    if (this.cq > this.cD + 24) {
                        this.cx = -1;
                    } else if (this.cq < this.cD - (20 + ai_0.jW % 10)) {
                        this.cx = 1;
                    }
                    if (!ba.c(this.cp, this.cq, 2)) break;
                    if (ai_0.jW % 10 > 5) {
                        this.cq = ba.n(this.cq);
                        this.cy = 4;
                        this.cz = 0;
                        this.cx = -1;
                        return;
                    }
                    this.cx = -1;
                }
                default: {
                    return;
                }
            }
        }
        catch (Exception exception) {}
    }

    public final A a_A_a() {
        return var_a_A_arr_a[this.cG];
    }

    public boolean boolean_b() {
        if (this.cp < am.kZ) {
            return false;
        }
        if (this.cp > am.kZ + am.kO) {
            return false;
        }
        if (this.cq < am.la) {
            return false;
        }
        if (this.cq > am.la + am.kP + 30) {
            return false;
        }
        if (var_a_A_arr_a[this.cG] == null) {
            return false;
        }
        if (m.var_a_A_arr_a[this.cG].d == null) {
            return false;
        }
        return m.var_a_A_arr_a[this.cG].d.bW == null ? false : this.cy != 0;
    }

    public boolean boolean_c() {
        if (var_a_A_arr_a[this.cG] == null) {
            return false;
        }
        return m.var_a_A_arr_a[this.cG].d == null ? false : this.cy != 0;
    }

    public boolean boolean_d() {
        return this.aI || this.var_byte_v > 0;
    }

    public final void aq() {
        this.cL = (int)(this.var_long_B * 100L / this.var_long_C);
        if (this.cL >= 100) {
            this.cM = this.cL;
        }
        this.cN = 0;
        this.var_javax_microedition_lcdui_Image_n = this.cL < 30 ? am.var_javax_microedition_lcdui_Image_bj : (this.cL < 60 ? am.var_javax_microedition_lcdui_Image_bk : am.var_javax_microedition_lcdui_Image_bm);
    }

    public void a(q_0 q_02) {
        if (var_a_A_arr_a == null || this.cG < 0 || this.cG >= var_a_A_arr_a.length || var_a_A_arr_a[this.cG] == null || m.var_a_A_arr_a[this.cG].d == null || m.var_a_A_arr_a[this.cG].d.bW == null) {
            return;
        }
        if (!this.M) {
            if (this.aq) {
                if (!this.aD) {
                    m.var_a_A_arr_a[this.cG].d.c(q_02, this.var_int_k, this.bu, this.bv, this.cw == 1 ? 0 : 1, 2);
                } else {
                    aq_0.b(q_02, this.t, this.bu, this.bv, this.cw == 1 ? 0 : 2, 33);
                }
            } else {
                int n2;
                if (this.var_boolean_f && this.cy != 0) {
                    n2 = ba.aA;
                    if (ba.c(this.var_int_g + n2 / 2, this.h + 1, 4)) {
                        q_02.f(this.var_int_g / n2 * n2, (this.h - 30) / n2 * n2, n2, 100);
                    } else if (ba.g((this.var_int_g - n2 / 2) / n2, (this.h + 1) / n2) == 0) {
                        q_02.f(this.var_int_g / n2 * n2, (this.h - 30) / n2 * n2, 100, 100);
                    } else if (ba.g((this.var_int_g + n2 / 2) / n2, (this.h + 1) / n2) == 0) {
                        q_02.f(this.var_int_g / n2 * n2, (this.h - 30) / n2 * n2, n2, 100);
                    } else if (ba.c(this.var_int_g - n2 / 2, this.h + 1, 8)) {
                        q_02.f(this.var_int_g / 24 * n2, (this.h - 30) / n2 * n2, n2, 100);
                    }
                    q_02.a(ba.bN, this.var_int_g, this.h, 3);
                    q_02.f(am.kZ, am.la - ai_0.ko, am.kO, am.kP + 2 * ai_0.ko);
                }
                if (this.boolean_b() && (this.cy != 1 || this.cB <= 0 || ai_0.jW % 3 != 0)) {
                    q_02.e(0, ai_0.ko);
                    if (!this.aD) {
                        m.var_a_A_arr_a[this.cG].d.c(q_02, this.var_int_k, this.cp, this.cq + this.cJ, this.cw == 1 ? 0 : 1, 2);
                    } else {
                        aq_0.b(q_02, this.t, this.cp, this.cq + this.cJ - 9, this.cw == 1 ? 0 : 2, 33);
                    }
                    q_02.e(0, -ai_0.ko);
                    if (c_0.a_c_0_a().var_a_m_a != null && c_0.a_c_0_a().var_a_m_a.equals(this) && this.cy != 1 && this.var_long_B > 0L && this.var_javax_microedition_lcdui_Image_n != null) {
                        int n3;
                        n2 = q_0.a(this.var_javax_microedition_lcdui_Image_n);
                        int n4 = q_0.b(this.var_javax_microedition_lcdui_Image_n);
                        int n5 = n3 = n2 * this.cL / 100;
                        if (this.cM >= this.cL) {
                            int n6;
                            if (ai_0.jW % 6 > 3) {
                                int n7 = this.cN;
                                n6 = n7;
                                this.cN = n7 + 1;
                            } else {
                                n6 = this.cN;
                            }
                            n5 = n2 * (this.cM -= n6) / 100;
                            if (this.cM <= 0) {
                                this.cM = 0;
                            }
                            if (this.cM < this.cL) {
                                this.cM = this.cL;
                            }
                            if (this.cN >= 3) {
                                this.cN = 3;
                            }
                        }
                        q_02.a(am.var_javax_microedition_lcdui_Image_bl, this.cp - (n2 >> 1), this.cq - this.cm - 5, 20);
                        q_02.p(0xFFFFFF);
                        q_02.e(this.cp - (n2 >> 1), this.cq - this.cm - 5, n5, 2);
                        q_02.a(this.var_javax_microedition_lcdui_Image_n, 0, 0, n3, n4, 0, this.cp - (n2 >> 1), this.cq - this.cm - 5, 20);
                    }
                }
            }
        }
    }

    public void h() {
        this.var_long_B = 0L;
        this.aL = true;
        this.var_long_B = 0L;
        this.cy = 1;
        this.cz = -3;
        this.cA = -this.cw;
        this.cB = 0;
    }

    public void a(m m2) {
        this.var_a_m_d = m2;
        this.aK = true;
        this.var_a_c_0_f = null;
        this.cz = 0;
        this.cA = 0;
        this.cy = 3;
        this.var_int_j = 0;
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

    public int int_a() {
        return this.cp;
    }

    public int int_b() {
        return this.cq;
    }

    public int int_c() {
        return this.cm;
    }

    public int int_d() {
        return this.cl;
    }

    public void void_i() {
        if (this.cy == 5) {
            this.cy = 2;
            this.cB = 0;
            this.cA = 0;
            this.cz = 0;
            this.cO = 50;
        }
    }

    public boolean boolean_e() {
        return this.cy == 0 || this.cy == 1;
    }

    public void j() {
        if (this.bi != 0) {
            this.bi = 0;
        }
    }

    public void k() {
        this.ai = false;
    }

    public void l() {
        this.ak = false;
    }

    public void ar() {
        if (this.aM && this.s() && m.var_a_A_arr_a[this.cG].d != null) {
            this.var_int_arr_arr_d = (int[][])g_0.b.get(String.valueOf(this.cG));
            this.var_int_arr_a = this.var_int_arr_arr_d[0];
            this.var_int_arr_e = this.var_int_arr_arr_d[1];
            this.x = this.var_int_arr_arr_d[2];
            this.c = this.var_int_arr_arr_d[3];
            this.var_int_arr_d = this.var_int_arr_arr_d[4];
            this.y = this.var_int_arr_arr_d[5];
            this.aM = false;
        }
    }

    private boolean s() {
        return m.var_a_A_arr_a[this.cG].d != null && m.var_a_A_arr_a[this.cG].d.sg == 2;
    }
}

