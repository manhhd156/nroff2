/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.O;
import a.aY;
import a.af;
import a.bq_0;
import a.c_0;
import a.i_0;
import a.l_0;
import a.q_0;
import a.u_0;
import java.io.InputStream;

public final class D {
    public int eA;
    public int eB;
    public int eC;
    public int eD;
    private boolean aY;
    private c_0 i;
    public int eE;
    private int eF;
    public int eG;
    public int eH;
    private int eI;
    private int eJ;
    private int eK;
    private boolean aZ = true;
    public int eL;
    public int eM = 0;
    public static O p = new O("vEffData");
    public int eN = 0;
    public long var_long_K = 0L;
    private static O q = new O("vLastEff");
    public static O r = new O("vNewEff");
    public static O s = new O("vdowloadEff");
    private int[] J;
    private int[] var_int_arr_K;
    private int[] L;
    private int[] M;
    private int[] N;
    private boolean ba;
    private short[] j;

    public static void d(c_0 c_02) {
        int n2 = 0;
        while (n2 < 1799) {
            c_02.b(0, n2 + 201);
            ++n2;
        }
        if (c_02.aE >= 201 && c_02.aE < 2000) {
            D d2 = new D(c_02.aE, c_02, 2, -1, 10, 1);
            new D(c_02.aE, c_02, 2, -1, 10, 1).eB = 5;
            c_02.a(d2);
        }
    }

    private static void l(int n2) {
        int n3 = 0;
        while (n3 < p.size()) {
            bq_0 bq_02 = (bq_0)p.elementAt(n3);
            if (bq_02.sf == n2) {
                p.a(bq_02);
                return;
            }
            ++n3;
        }
    }

    public static bq_0 a(int n2) {
        int n3 = 0;
        while (n3 < p.size()) {
            bq_0 bq_02 = (bq_0)p.elementAt(n3);
            if (bq_02.sf == n2) {
                return bq_02;
            }
            ++n3;
        }
        return null;
    }

    public D() {
        int[] nArray = new int[10];
        nArray[5] = 1;
        nArray[6] = 1;
        nArray[7] = 1;
        nArray[8] = 1;
        nArray[9] = 1;
        this.J = nArray;
        this.var_int_arr_K = new int[]{2, 2, 2, 2, 2, 3, 3, 3, 3, 3};
        this.L = new int[]{4, 4, 4, 4, 4, 5, 5, 5, 5, 5};
        this.M = new int[]{6, 6, 6, 6, 6, 7, 7, 7, 7, 7};
        this.N = new int[]{8, 8, 8, 8, 8, 9, 9, 9, 9, 9};
        this.ba = false;
    }

    public D(int n2, c_0 c_02, int n3, int n4, int n5, byte by2) {
        int[] nArray = new int[10];
        nArray[5] = 1;
        nArray[6] = 1;
        nArray[7] = 1;
        nArray[8] = 1;
        nArray[9] = 1;
        this.J = nArray;
        this.var_int_arr_K = new int[]{2, 2, 2, 2, 2, 3, 3, 3, 3, 3};
        this.L = new int[]{4, 4, 4, 4, 4, 5, 5, 5, 5, 5};
        this.M = new int[]{6, 6, 6, 6, 6, 7, 7, 7, 7, 7};
        this.N = new int[]{8, 8, 8, 8, 8, 9, 9, 9, 9, 9};
        this.ba = false;
        this.i = c_02;
        this.eA = n2;
        this.eL = n3;
        this.eI = n4;
        this.eJ = n5;
        this.eM = by2;
        if (D.a(n2) == null) {
            bq_0 bq_02 = new bq_0();
            new bq_0().sf = n2;
            if (n2 >= 42 && n2 <= 46) {
                n2 = 106;
            }
            String string = "/x" + q_0.fT + "/effectdata/" + n2 + "/data";
            InputStream inputStream = null;
            try {
                inputStream = i_0.a(string);
            }
            catch (Exception exception) {}
            if (inputStream == null) {
                a.aY.a().d((short)n2);
            } else {
                if (n2 > 100 && n2 < 200) {
                    bq_02.v(string);
                } else {
                    bq_02.u(string);
                }
                bq_02.bW = af.b("/effectdata/" + n2 + "/img.png");
            }
            p.b(bq_02);
        }
        this.eC = -1;
        this.eD = -1;
        this.eN = -1;
        this.eB = 4;
        if (n2 == 78) {
            this.eB = 5;
        }
    }

    public D(int n2, int n3, int n4, int n5, int n6, int n7) {
        int[] nArray = new int[10];
        nArray[5] = 1;
        nArray[6] = 1;
        nArray[7] = 1;
        nArray[8] = 1;
        nArray[9] = 1;
        this.J = nArray;
        this.var_int_arr_K = new int[]{2, 2, 2, 2, 2, 3, 3, 3, 3, 3};
        this.L = new int[]{4, 4, 4, 4, 4, 5, 5, 5, 5, 5};
        this.M = new int[]{6, 6, 6, 6, 6, 7, 7, 7, 7, 7};
        this.N = new int[]{8, 8, 8, 8, 8, 9, 9, 9, 9, 9};
        this.ba = false;
        this.eG = n3;
        this.eH = n4;
        this.eA = n2;
        this.eL = n5;
        this.eI = n6;
        this.eJ = n7;
        if (D.a(n2) == null) {
            bq_0 bq_02 = new bq_0();
            new bq_0().sf = n2;
            if (n2 >= 42 && n2 <= 46) {
                n2 = 106;
            }
            String string = "/x" + q_0.fT + "/effectdata/" + n2 + "/data";
            InputStream inputStream = null;
            try {
                inputStream = i_0.a(string);
            }
            catch (Exception exception) {}
            if (inputStream == null) {
                a.aY.a().d((short)n2);
            } else {
                if (n2 > 100 && n2 < 200) {
                    bq_02.v(string);
                } else {
                    bq_02.u(string);
                }
                bq_02.bW = af.b("/effectdata/" + n2 + "/img.png");
            }
            p.b(bq_02);
            if (q.size() > 20) {
                D.l(Integer.parseInt((String)q.elementAt(0)));
                q.o(0);
            }
            q.b(String.valueOf(this.eA));
        }
        this.eC = -1;
        this.eD = -1;
        this.eB = n2 == 78 ? 5 : 1;
        if (!D.b(String.valueOf(this.eA))) {
            r.b(String.valueOf(this.eA));
        }
    }

    private static boolean b(String string) {
        int n2 = 0;
        while (n2 < r.size()) {
            if (((String)r.elementAt(n2)).equals(string)) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    private boolean t() {
        return this.aZ;
    }

    public final void c(q_0 q_02, int n2, int n3) {
        if (this.t() && D.a((int)this.eA).bW != null) {
            D.a(this.eA).c(q_02, this.eF, this.eG + n2, this.eH + n3, this.eN, this.eL);
        }
    }

    public final void p(q_0 q_02) {
        if (this.t() && D.a(this.eA) != null && D.a((int)this.eA).bW != null) {
            try {
                D.a(this.eA).c(q_02, this.eF, this.eG, this.eH, this.eN, this.eL);
                return;
            }
            catch (Exception exception) {
                u_0.c("Effect " + this.eA + " err at frame " + this.eF + " vitri " + this.eG + "_" + this.eH + "   " + this.eL);
                exception.printStackTrace();
            }
        }
    }

    public final void aB() {
        try {
            if (this.eA >= 42 && this.eA <= 46) {
                if (this.eA == 42) {
                    this.eF = this.J[this.eE];
                }
                if (this.eA == 43) {
                    this.eF = this.var_int_arr_K[this.eE];
                }
                if (this.eA == 44) {
                    this.eF = this.L[this.eE];
                }
                if (this.eA == 45) {
                    this.eF = this.M[this.eE];
                }
                if (this.eA == 46) {
                    this.eF = this.N[this.eE];
                }
                ++this.eE;
                if (this.eE > this.J.length - 1) {
                    this.eE = 0;
                }
                return;
            }
            if (D.a(this.eA) == null) {
                return;
            }
            if (D.a((int)this.eA).bW == null) {
                return;
            }
            if (this.eB == 5) {
                bq_0 bq_02 = D.a(this.eA);
                int n2 = this.i.var_int_w;
                bq_0 bq_03 = bq_02;
                if (n2 >= bq_03.e.length) {
                    n2 = 0;
                }
                this.j = bq_03.e[n2] == null ? new short[1] : bq_03.e[n2];
            } else {
                this.j = D.a((int)this.eA).q;
            }
            if (this.j != null) {
                if (!this.ba) {
                    this.ba = true;
                    int n3 = this.j.length - 1;
                    if (n3 > 0 && this.eB != 1) {
                        this.eE = u_0.b(0, n3);
                    }
                    if (this.eB == 0) {
                        this.eE = u_0.b(this.eC, this.eD);
                    }
                }
                switch (this.eB) {
                    case 0: {
                        if (u_0.a(this.eG - 50, this.eH - 50, 100, 100, c_0.a_c_0_a().var_int_p, c_0.a_c_0_a().var_int_q) && this.eE > this.eC && this.eE < this.eD) {
                            if (this.eE < this.eD) {
                                this.eE = this.eD;
                            }
                            this.aY = true;
                        }
                        if (!this.aY) {
                            ++this.eE;
                            if (this.eE != this.eD) break;
                            this.eE = this.eC;
                            break;
                        }
                        if (this.eE >= this.j.length) break;
                        ++this.eE;
                        break;
                    }
                    case 1: 
                    case 3: {
                        if (this.eE >= this.j.length) break;
                        ++this.eE;
                        break;
                    }
                    case 2: {
                        if (this.eE < this.j.length) {
                            ++this.eE;
                        }
                        ++this.eK;
                        if (this.eK != this.eJ) break;
                        this.eK = 0;
                        this.eN = u_0.b(0, 2);
                        break;
                    }
                    case 4: {
                        this.eG = this.i.var_int_p;
                        this.eH = this.i.var_int_q;
                        if (this.eE >= this.j.length) break;
                        ++this.eE;
                        break;
                    }
                    case 5: {
                        this.eN = this.i.var_int_x == 1 ? 0 : 1;
                        this.eG = this.i.var_int_x == 1 ? this.i.var_int_p - 15 : this.i.var_int_p + 15;
                        this.eH = this.i.var_byte_n == 0 ? this.i.var_int_q - 25 : this.i.var_int_q - 35;
                        if (this.eE >= this.j.length) break;
                        ++this.eE;
                    }
                }
                if (this.eE <= this.j.length - 1) {
                    this.eF = this.j[this.eE];
                }
            }
            if (this.eE < this.j.length - 1) {
                this.aZ = true;
                return;
            }
            if (this.eB == 0 || this.eB == 3) {
                this.aZ = false;
            }
            if (this.eJ == -1) {
                l_0.v.a(this);
            }
            if (this.eB == 2) {
                this.eE = 0;
                return;
            }
            if (this.eB == 1 && this.eI == 1) {
                this.aZ = false;
            }
            if (this.eB == 4 || this.eB == 5) {
                if (this.eI == -1) {
                    this.eE = 0;
                    return;
                }
                ++this.eK;
                if (this.eK == this.eJ) {
                    this.eK = 0;
                    --this.eI;
                    this.eE = 0;
                    if (this.eI == 0) {
                        this.i.b(0, this.eA);
                    }
                }
                return;
            }
            this.aY = false;
            if (this.eI == -1) {
                ++this.eK;
                this.eE = 0;
                if (this.eK == this.eJ) {
                    this.eK = 0;
                    if (this.eJ > 1) {
                        this.eN = u_0.b(0, 2);
                        return;
                    }
                }
            } else {
                ++this.eK;
                this.eE = 0;
                if (this.eK == this.eJ) {
                    this.eK = 0;
                    --this.eI;
                    if (this.eI == 0) {
                        l_0.v.a(this);
                        return;
                    }
                }
            }
        }
        catch (Exception exception) {
            System.out.println("err  Effect.update: " + this.eA + "  " + this.eB);
            exception.printStackTrace();
            l_0.v.a(this);
        }
    }
}

