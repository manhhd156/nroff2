/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.O;
import a.aA;
import a.aE;
import a.af;
import a.ai_0;
import a.am;
import a.ao_0;
import a.at_0;
import a.bP;
import a.bj;
import a.bl_0;
import a.bw_0;
import a.c_0;
import a.q_0;
import a.r_0;
import a.u_0;
import javax.microedition.lcdui.Image;

/*
 * Renamed from a.M
 */
public final class m_0
implements aE {
    public O w = new O("infoWaitToShow");
    public ao_0 a;
    public int fF = 100;
    private int fG;
    public String[] j;
    private int fH;
    private int fI;
    private boolean bh = false;
    private static Image W = af.b("/mainImage/myTexture2dgocnhon.png");
    public int fJ;
    public int fK;
    private int fL;
    public int fM;
    public int fN;
    public int fO;
    public int fP;

    public final void aI() {
        this.j = null;
        this.w.aL();
    }

    public final void e(q_0 q_02, int n2, int n3, int n4) {
        if (this.w.size() != 0) {
            q_02.e(n2, n3);
            if (this.j != null && this.j.length != 0 && this.fL != 1) {
                int n5;
                int n6 = n5 = q_0.fT == 1 ? 0 : 10;
                if (this.a.p == null) {
                    at_0.a(q_02, this.fM, this.fN, this.fO, this.fP, 0xFFFFFF, false);
                } else {
                    af.f(q_02, this.fM - 23, this.fN - n5 / 2, this.fO + 15);
                }
                if (this.a.p == null) {
                    q_02.a(W, 0, 0, 9, 8, n4 == 1 ? 0 : 2, this.fH - 3 + (n4 == 1 ? -15 : 20), this.fI - 20 + this.fG + 2, 17);
                }
                n4 = -1;
                int n7 = 0;
                while (n7 < this.j.length) {
                    int n8;
                    bP bP2 = bP.k;
                    String string = this.j[n7];
                    if (this.j[n7].startsWith("|")) {
                        String[] stringArray = u_0.a(this.j[n7], "|", 0);
                        if (stringArray.length == 3) {
                            string = stringArray[2];
                        }
                        if (stringArray.length == 4) {
                            string = stringArray[3];
                            Integer.parseInt(stringArray[2]);
                        }
                        n4 = n8 = Integer.parseInt(stringArray[1]);
                    } else {
                        n8 = n4;
                    }
                    switch (n8) {
                        case -1: {
                            bP2 = bP.k;
                            break;
                        }
                        case 0: {
                            bP2 = bP.f;
                            break;
                        }
                        case 1: {
                            bP2 = bP.h;
                            break;
                        }
                        case 2: {
                            bP2 = bP.b;
                            break;
                        }
                        case 3: {
                            bP2 = bP.p;
                            break;
                        }
                        case 4: {
                            bP2 = bP.r;
                            break;
                        }
                        case 5: {
                            bP2 = bP.var_a_bP_q;
                        }
                        default: {
                            break;
                        }
                        case 7: {
                            bP2 = bP.a;
                        }
                    }
                    if (this.a.p == null) {
                        bP2.a(q_02, string, this.fH, this.fI - 15 + this.fG + n7 * 12 - this.j.length * 12 - 9, 2);
                    } else {
                        n8 = this.fM - 23;
                        int n9 = this.fN - n5 / 2;
                        int n10 = af.jK == 1 ? this.fO + 28 : this.fO + 25;
                        int n11 = this.fP + (ai_0.cj ? 0 : 14) + n5;
                        q_02.p(0x442211);
                        q_02.e(n8, n9 + n11, n10, 2);
                        n10 = this.a.mU * n10 / this.a.mV;
                        if (n10 < 0) {
                            n10 = 0;
                        }
                        q_02.p(43758);
                        q_02.e(n8, n9 + n11, n10, 2);
                        if (this.a.mU == 0) {
                            return;
                        }
                        this.a.p.a(q_02, this.fM + 5, this.fN + this.fP / 2, 0);
                        if (q_0.fT == 1) {
                            (this.a.eb ? bP.J : bP.M).a(q_02, this.a.p.var_java_lang_String_h, this.fM + 12, this.fN + 3, 0);
                        } else {
                            (this.a.eb ? bP.J : bP.M).a(q_02, this.a.p.var_java_lang_String_h, this.fM + 12, this.fN - 3, 0);
                        }
                        if (!ai_0.cj) {
                            if (!bj.fy) {
                                bP.K.a(q_02, "Nh\u1ea5n # \u0111\u1ec3 chat", this.fM + this.fO / 2 + 10, this.fN + this.fP, 2);
                            } else {
                                bP.K.a(q_02, "Nh\u1ea5n Y \u0111\u1ec3 chat", this.fM + this.fO / 2 + 10, this.fN + this.fP, 2);
                            }
                        }
                        if (q_0.fT == 1) {
                            r_0.a(q_02, string, this.fM + 14, this.fN + this.fP / 2 + 2, this.fO - 16, this.fP, bP.L);
                        } else {
                            String[] stringArray = bP.L.a(string, 120);
                            int n12 = 0;
                            while (n12 < stringArray.length) {
                                bP.L.a(q_02, stringArray[n12], this.fM + 12, this.fN + 12 + n12 * 12 - 3, 0);
                                ++n12;
                            }
                            ai_0.am(q_02);
                        }
                    }
                    ++n7;
                }
            }
            q_02.e(-n2, -n3);
        }
    }

    public final void aJ() {
        if (this.w.size() != 0 && this.a.mU == 0) {
            ++this.fJ;
            if (this.fJ >= this.a.mT) {
                ao_0 ao_02;
                this.fJ = 0;
                this.w.o(0);
                if (this.w.size() == 0) {
                    return;
                }
                this.a = ao_02 = (ao_0)this.w.firstElement();
                this.aK();
            }
        }
    }

    public final void aK() {
        int n2;
        this.fF = 100;
        if (ai_0.jZ == 128) {
            this.fF = 128;
        }
        if (this.a.p != null) {
            this.j = new String[]{this.a.ak};
            n2 = q_0.fT == 1 ? this.j.length : bP.L.a(this.a.ak, 120).length;
        } else {
            this.j = bP.k.a(this.a.ak, this.fF - 10);
            n2 = this.j.length;
        }
        this.fG = 7;
        this.fM = this.fH - this.fF / 2 - 1;
        this.fN = this.fI - 15 + this.fG - n2 * 12 - 15;
        this.fO = this.fF + 2 + (this.a.p != null ? 30 : 0);
        this.fP = (n2 + 1) * 12 + 1 + (this.a.p != null ? 5 : 0);
    }

    public final void a(String string, int n2, c_0 c_02, boolean bl2) {
        this.fL = n2;
        if (this.w.size() > 10) {
            this.w.o(0);
        }
        if (this.w.size() > 0) {
            string.equals(((ao_0)this.w.lastElement()).ak);
        }
        ao_0 ao_02 = new ao_0(string);
        if (this.fL == 0) {
            ao_02.mT = string.length();
        }
        if (ao_02.mT < 70) {
            ao_02.mT = 70;
        }
        if (this.fL == 1) {
            ao_02.mT = 10000000;
        }
        if (this.fL == 3) {
            ao_02.mT = 300;
            ao_02.ap = af.a();
            ao_02.mU = string.length();
            if (ao_02.mU < 15) {
                ao_02.mU = 15;
            }
            if (ao_02.mU > 100) {
                ao_02.mU = 100;
            }
            ao_02.mV = ao_02.mU;
        }
        if (c_02 != null) {
            ao_02.p = c_02;
            ao_02.eb = bl2;
            ai_0.var_a_aa_0_a.a(ao_02);
            if (ai_0.cj && ai_0.var_a_aa_0_a.bJ) {
                am.var_a_R_b.j = new bl_0(aA.cq, this, 1000, ao_02);
            }
        }
        if (c_02 != null && ai_0.var_a_aa_0_a.bJ || c_02 == null) {
            this.w.b(ao_02);
        }
        if (this.w.size() == 1) {
            this.a = (ao_0)this.w.firstElement();
            this.aK();
        }
        if (ai_0.cj && c_02 != null && ai_0.var_a_aa_0_a.bJ && ai_0.jZ - 50 > 155 + this.fO) {
            am.var_a_R_b.j.tH = ai_0.jZ - this.fO - 50;
            am.var_a_R_b.j.tI = 35;
        }
    }

    public final void a(int n2, Object object) {
        if (n2 == 1000) {
            bw_0 bw_02 = bw_0.a();
            am.a_am_a();
            bw_02.w(aA.dJ);
        }
    }
}

