/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.O;
import a.aA;
import a.aE;
import a.aY;
import a.ai_0;
import a.aq_0;
import a.at_0;
import a.bP;
import a.bd_0;
import a.bl_0;
import a.c_0;
import a.f_0;
import a.q_0;
import a.x;

public final class t
implements aE {
    int dz;
    private int dA;
    int dB;
    private int dC;
    bl_0 f;
    bl_0 g;
    private int dD = 24;
    public int dE = 0;
    private int dF = 50;
    public static x b;
    public int dG;
    public int dH;
    public int dI;
    public int dJ;
    public boolean aQ;
    public boolean aR;
    public String u;
    private O o = new O("vItems");
    int dK;
    int dL;

    public final void g(boolean bl2) {
        c_0.a_c_0_a();
        this.aQ = true;
        this.aR = false;
        if (this.aR) {
            this.dB = 170;
            this.dC = 118;
            this.dz = ai_0.jZ / 2 - this.dB / 2;
            this.dA = ai_0.ka / 2 - this.dC / 2;
        } else {
            this.dB = 170;
            this.dC = 170;
            this.dz = ai_0.jZ / 2 - this.dB / 2;
            this.dA = ai_0.ka / 2 - this.dC / 2;
            if (ai_0.ka < 240) {
                this.dA -= 10;
            }
        }
        this.dH = this.dz;
        this.dG = 0;
        this.dE = f_0.h.size();
        if (ai_0.cj) {
            this.f.tH = this.dz;
            this.f.tI = this.dA + this.dC + 5;
            this.g.tH = this.dz + this.dB - 68;
            this.g.tI = this.dA + this.dC + 5;
        }
        b = new x();
        b.a(this.dE, this.dD, this.dz, this.dA + this.dF, this.dB, this.dC - this.dF, true, 1);
    }

    private void av() {
        this.dG = this.dz + this.dB;
    }

    public t() {
        this.f = new bl_0(aA.cw, this, 1, null);
        this.g = new bl_0(aA.cj, this, 2, null);
    }

    public final void l(q_0 q_02) {
        q_02.e(-this.dH, 0);
        at_0.a(q_02, this.dz, this.dA - 17, this.dB, this.dC + 17, -1, true);
        bP.f.a(q_02, aA.ej, this.dz + this.dB / 2, this.dA - 7, 2);
        if (this.dL >= 0 && this.dL <= f_0.h.size() - 1) {
            f_0 f_02 = (f_0)f_0.h.elementAt(this.dL);
            if (f_02.e != null) {
                c_0.a_c_0_a().a(q_02, f_02.e, ai_0.jZ / 2, this.dA + 45, 1, false);
            }
        }
        c_0.a_c_0_a().a(q_02, ai_0.jZ / 2, this.dA + 45, 1, c_0.a_c_0_a().var_int_S, false);
        q_02.f(this.dz, this.dA + this.dF, this.dB, this.dC - this.dF - 10);
        if (b != null) {
            q_02.e(0, -t.b.dW);
        }
        int n2 = 0;
        while (n2 < this.dE) {
            int n3 = this.dz + 10;
            int n4 = this.dA + n2 * this.dD + this.dF;
            if (n4 + this.dD - (b != null ? t.b.dW : 0) >= this.dA + this.dF && n4 - (b != null ? t.b.dW : 0) <= this.dA + this.dF + this.dC) {
                f_0 f_03 = (f_0)f_0.h.elementAt(n2);
                bP bP2 = bP.o;
                if (n2 == this.dL) {
                    bP2 = bP.var_a_bP_q;
                }
                if (f_03.r != null) {
                    bP2.a(q_02, f_03.r, n3 + 20, n4, 0);
                }
                if (f_03.bQ > 0) {
                    bP2.a(q_02, String.valueOf(f_03.bQ) + " " + aA.cD, n3 + this.dB - 20, n4, 1);
                } else if (f_03.bR > 0) {
                    bP2.a(q_02, String.valueOf(f_03.bR) + " " + aA.cE, n3 + this.dB - 20, n4, 1);
                }
                if (f_03.e != null) {
                    aq_0.b(q_02, f_03.e[0], n3, n4, 0, 0);
                }
            }
            ++n2;
        }
        q_02.e(0, -q_02.j());
        q_02.f(0, 0, ai_0.jZ, ai_0.ka);
        bd_0.a(q_02, this.f, null, this.g);
    }

    public final void a(int n2, Object object) {
        if (n2 == 2) {
            this.av();
        }
        if (n2 == 1 && !this.aR && this.dL >= 0) {
            this.av();
            if (c_0.a_c_0_a().var_a_k_0_a == null) {
                aY.a().a((byte)2, ((f_0)f_0.h.elementAt((int)this.dL)).bP, this.u);
                return;
            }
            aY.a().a((byte)4, ((f_0)f_0.h.elementAt((int)this.dL)).bP, "");
        }
    }
}

