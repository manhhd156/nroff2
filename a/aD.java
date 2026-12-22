/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.O;
import a.aA;
import a.aG;
import a.aU;
import a.aZ;
import a.af;
import a.ai_0;
import a.am;
import a.bP;
import a.bd_0;
import a.bj_0;
import a.bl_0;
import a.c_0;
import a.d_0;
import a.q_0;
import a.u_0;
import javax.microedition.lcdui.Image;

public final class aD {
    public boolean ew;
    private O ae;
    public int nE;
    public int nF;
    public int nG;
    private int nH;
    private int nI;
    private static int[] by;
    private static int nJ;
    private static int nK;
    private static int nL;
    private static int nM;
    private bl_0 J = new bl_0(aA.cw, 0);
    private bl_0 K = new bl_0(aA.cj, 0, ai_0.jZ - 71, ai_0.ka - aG.nX + 1);
    private bl_0 L = null;
    private static Image bA;
    private static Image bB;
    private boolean ex;
    public int nN;
    private int nO;
    private int nP;
    private int nQ;
    private int[] bz = new int[3];
    private boolean ey;
    private boolean ez;
    private int nR;
    private int nS;
    private boolean eA;
    private boolean eB;
    private int nT;
    private int nU;
    private boolean eC;
    private boolean[] g;

    static {
        bA = af.b("/mainImage/myTexture2dbtMenu1.png");
        bB = af.b("/mainImage/myTexture2dbtMenu2.png");
    }

    public final void a(O o, int n2) {
        this.a(o);
        this.ex = true;
    }

    public final void b(O o, int n2, int n3) {
        this.a(o);
        this.nF = n2;
        this.nG = n3;
        while (this.nG + this.nI > ai_0.ka) {
            this.nG -= 2;
        }
    }

    public final void a(O o) {
        if (!this.ew) {
            this.eC = false;
            this.eA = false;
            this.eB = false;
            this.nN = 0;
            if (o.size() == 1) {
                this.nE = 0;
                bl_0 bl_02 = (bl_0)o.elementAt(0);
                if (bl_02 != null && bl_02.hG.equals(aA.dx)) {
                    bl_02.eY();
                    this.ew = false;
                    aU.dC();
                    return;
                }
            }
            aZ.a();
            this.g = new boolean[o.size()];
            int n2 = 0;
            while (n2 < this.g.length) {
                this.g[n2] = false;
                ++n2;
            }
            this.ex = false;
            d_0.var_a_d_0_b = null;
            bj_0.as.aL();
            bj_0.au.aL();
            aU.dE();
            if (o.size() != 0) {
                this.ae = o;
                this.nH = 60;
                this.nI = 60;
                n2 = 0;
                while (n2 < o.size()) {
                    bl_0 bl_03 = (bl_0)o.elementAt(n2);
                    ((bl_0)o.elementAt(n2)).ga = false;
                    bP.n.b(bl_03.hG);
                    bl_03.ar = bP.n.a(bl_03.hG, this.nH - 10);
                    ++n2;
                }
                by = new int[o.size()];
                this.nF = (ai_0.jZ - o.size() * this.nH) / 2;
                if (this.nF <= 0) {
                    this.nF = 1;
                }
                this.nG = ai_0.ka - this.nI - (bd_0.tg + 1) - 1;
                if (ai_0.cj) {
                    this.nG -= 3;
                }
                this.nG += 27;
                n2 = 0;
                while (n2 < by.length) {
                    aD.by[n2] = ai_0.ka;
                    ++n2;
                }
                this.ew = true;
                this.nE = 0;
                nL = this.ae.size() * this.nH - ai_0.jZ;
                if (nL < 0) {
                    nL = 0;
                }
                nJ = 0;
                nK = 0;
                nM = 50;
                this.nO = o.size() * this.nH - 1;
                if (this.nO > ai_0.jZ - 2) {
                    this.nO = ai_0.jZ - 2;
                }
                if (ai_0.cj) {
                    this.nE = -1;
                }
            }
        }
    }

    private boolean O() {
        return !this.eC && by[by.length - 1] > this.nG || this.eC && by[by.length - 1] < ai_0.ka;
    }

    public final void dm() {
        if (!(am.a_am_a().dI && am.a_am_a().dE || !this.ew || this.O())) {
            int n2 = 0;
            if (ai_0.var_boolean_arr_d[2] || ai_0.var_boolean_arr_d[4]) {
                n2 = 1;
                --this.nE;
                if (this.nE < 0) {
                    this.nE = this.ae.size() - 1;
                }
            } else if (ai_0.var_boolean_arr_d[8] || ai_0.var_boolean_arr_d[6]) {
                n2 = 1;
                ++this.nE;
                if (this.nE > this.ae.size() - 1) {
                    this.nE = 0;
                }
            } else if (ai_0.var_boolean_arr_d[5]) {
                this.nR = 2;
            } else if (ai_0.var_boolean_arr_d[12] && !am.a_am_a().J()) {
                if (this.O()) {
                    return;
                }
                if (this.J.tG <= 0) {
                    this.nR = 2;
                }
                aZ.a();
            } else if (!am.a_am_a().J() && !this.ex && (ai_0.var_boolean_arr_d[13] || aG.a(this.K))) {
                if (this.O()) {
                    return;
                }
                if (!this.eB) {
                    this.eB = true;
                }
                this.eC = true;
                aZ.a();
            }
            if (n2 > 0) {
                nJ = this.nE * this.nH + this.nH - ai_0.jZ / 2;
                if (nJ > nL) {
                    nJ = nL;
                }
                if (nJ < 0) {
                    nJ = 0;
                }
                if (this.nE == this.ae.size() - 1 || this.nE == 0) {
                    nK = nJ;
                }
            }
            n2 = 1;
            if (ai_0.var_a_aa_0_a.var_a_d_0_e != null && ai_0.var_a_aa_0_a.var_a_d_0_e.as) {
                if (!ai_0.a(ai_0.var_a_aa_0_a.var_a_d_0_e.p, 0, ai_0.var_a_aa_0_a.var_a_d_0_e.bw + 2, ai_0.var_a_aa_0_a.var_a_d_0_e.P)) {
                    n2 = 1;
                } else {
                    n2 = 0;
                    ai_0.var_a_aa_0_a.var_a_d_0_e.ak();
                }
            }
            if (!(this.ex || !ai_0.co || ai_0.b(this.nF, this.nG, this.nO, this.nI) || this.ey || am.a_am_a().J() || n2 <= 0)) {
                if (!this.O()) {
                    this.nQ = 0;
                    this.nP = 0;
                    this.ey = false;
                    ai_0.cD();
                    this.eC = true;
                    this.eB = true;
                    aZ.a();
                }
            } else {
                int n3;
                if (ai_0.cm) {
                    if (!this.ey && ai_0.b(this.nF, this.nG, this.nO, this.nI)) {
                        n3 = 0;
                        while (n3 < this.bz.length) {
                            this.bz[0] = ai_0.jQ;
                            ++n3;
                        }
                        this.nQ = ai_0.jQ;
                        this.ey = true;
                        this.ez = this.nS != 0;
                        this.nS = 0;
                    } else if (this.ey) {
                        ++this.nP;
                        if (this.nP > 5 && this.nQ == ai_0.jQ && !this.ez) {
                            this.nQ = -1000;
                            this.nE = (nJ + ai_0.jQ - this.nF) / this.nH;
                        }
                        if ((n2 = ai_0.jQ - this.bz[0]) != 0 && this.nE != -1) {
                            this.nE = -1;
                        }
                        n3 = this.bz.length - 1;
                        while (n3 > 0) {
                            this.bz[n3] = this.bz[n3 - 1];
                            --n3;
                        }
                        this.bz[0] = ai_0.jQ;
                        if ((nJ -= n2) < 0) {
                            nJ = 0;
                        }
                        if (nJ > nL) {
                            nJ = nL;
                        }
                        if (nK < 0 || nK > nL) {
                            n2 /= 2;
                        }
                        nK -= n2;
                    }
                }
                if (ai_0.co && this.ey) {
                    n2 = ai_0.jQ - this.bz[0];
                    ai_0.co = false;
                    if (u_0.j(n2) < 20 && u_0.j(ai_0.jQ - this.nQ) < 20 && !this.ez) {
                        this.nS = 0;
                        nJ = nK;
                        this.nQ = -1000;
                        this.nE = (nJ + ai_0.jQ - this.nF) / this.nH;
                        this.nP = 0;
                        this.nR = 10;
                    } else if (this.nE != -1 && this.nP > 5) {
                        this.nP = 0;
                        this.nR = 1;
                    } else if (this.nE == -1 && !this.ez) {
                        if (nK < 0) {
                            nJ = 0;
                        } else if (nK > nL) {
                            nJ = nL;
                        } else {
                            n3 = ai_0.jQ - this.bz[0] + (this.bz[0] - this.bz[1]) + (this.bz[1] - this.bz[2]);
                            int n4 = n3 > 10 ? 10 : (n3 < -10 ? -10 : 0);
                            this.nS = -n4 * 100;
                        }
                    }
                    this.ey = false;
                    this.nP = 0;
                    ai_0.co = false;
                }
                ai_0.cw();
                ai_0.cx();
            }
        }
    }

    public final void ax(q_0 q_02) {
        if (!am.a_am_a().dI || !am.a_am_a().dE) {
            q_02.e(-q_02.i(), -q_02.j());
            q_02.e(-nK, 0);
            int n2 = 0;
            while (n2 < this.ae.size()) {
                if (n2 == this.nE) {
                    q_02.a(bB, this.nF + n2 * this.nH + 1, by[n2] + 1, 0);
                } else {
                    q_02.a(bA, this.nF + n2 * this.nH + 1, by[n2] + 1, 0);
                }
                bl_0 bl_02 = (bl_0)this.ae.elementAt(n2);
                String[] stringArray = bl_02.ar;
                if (bl_02.ar == null) {
                    stringArray = new String[]{((bl_0)this.ae.elementAt((int)n2)).hG};
                }
                int n3 = by[n2] + (this.nI - stringArray.length * 14) / 2 + 1;
                int n4 = 0;
                while (n4 < stringArray.length) {
                    if (n2 == this.nE) {
                        bP.g.a(q_02, stringArray[n4], this.nF + n2 * this.nH + this.nH / 2, n3 + n4 * 14, 2);
                    } else if (bl_02.fZ) {
                        bP.a.a(q_02, stringArray[n4], this.nF + n2 * this.nH + this.nH / 2, n3 + n4 * 14, 2);
                    } else {
                        bP.f.a(q_02, stringArray[n4], this.nF + n2 * this.nH + this.nH / 2, n3 + n4 * 14, 2);
                    }
                    ++n4;
                }
                ++n2;
            }
            q_02.e(-q_02.i(), -q_02.j());
        }
    }

    public final void dn() {
        if (this.nS != 0 && !this.ey) {
            if ((nJ += this.nS / 100) < 0) {
                nJ = 0;
            } else if (nJ > nL) {
                nJ = nL;
            } else {
                nK = nJ;
            }
            this.nS = this.nS * 9 / 10;
            if (this.nS < 100 && this.nS > -100) {
                this.nS = 0;
            }
        }
        if (nK != nJ && !this.ey) {
            this.nT = nJ - nK << 2;
            this.nU += this.nT;
            nK += this.nU >> 4;
            this.nU &= 0xF;
        }
        if (!this.eC) {
            ++this.nN;
            int n2 = 0;
            while (n2 < by.length) {
                if (by[n2] > this.nG) {
                    int n3 = by[n2] - this.nG >> 1;
                    if (n3 <= 0) {
                        n3 = 1;
                    }
                    if (this.nN > n2) {
                        aD.by[n2] = by[n2] - n3;
                    }
                }
                ++n2;
            }
            if (by[by.length - 1] <= this.nG) {
                this.nN = 0;
            }
        } else {
            ++this.nN;
            int n4 = 0;
            while (n4 < by.length) {
                if (by[n4] < ai_0.ka) {
                    int n5 = (ai_0.ka - by[n4] >> 1) + 2;
                    if (n5 <= 0) {
                        n5 = 1;
                    }
                    if (this.nN > n4) {
                        aD.by[n4] = by[n4] + n5;
                    }
                }
                ++n4;
            }
            if (by[by.length - 1] >= ai_0.ka) {
                this.nN = 0;
                this.eC = false;
                this.ew = false;
                aU.dE();
                if (this.eB) {
                    ai_0.var_a_aa_0_a.var_a_d_0_e = null;
                    c_0.var_a_d_0_a = null;
                    if (ai_0.var_a_aa_0_b != null && ai_0.var_a_aa_0_b.var_a_d_0_e != null) {
                        ai_0.var_a_aa_0_b.var_a_d_0_e = null;
                    }
                } else if (this.eA) {
                    bl_0 bl_02;
                    ai_0.var_a_aa_0_a.var_a_d_0_e = null;
                    if (ai_0.var_a_aa_0_b != null && ai_0.var_a_aa_0_b.var_a_d_0_e != null) {
                        ai_0.var_a_aa_0_b.var_a_d_0_e = null;
                    }
                    if (this.nE >= 0 && (bl_02 = (bl_0)this.ae.elementAt(this.nE)) != null) {
                        aZ.a();
                        bl_02.eY();
                    }
                }
            }
        }
        if (nM != 0 && (nM >>= 1) < 0) {
            nM = 0;
        }
        if (!this.O() && this.nR > 0) {
            --this.nR;
            if (this.nR == 0) {
                bl_0 bl_03;
                if (this.nE >= 0 && !this.g[this.nE]) {
                    this.eC = true;
                    this.eA = true;
                    ai_0.var_a_aa_0_a.var_a_d_0_e = null;
                    return;
                }
                aU.dE();
                if (this.nE >= 0 && (bl_03 = (bl_0)this.ae.elementAt(this.nE)) != null) {
                    bl_03.eY();
                }
            }
        }
    }
}

