/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aA;
import a.aE;
import a.aG;
import a.aX;
import a.aY;
import a.ai_0;
import a.al_0;
import a.am;
import a.aq_0;
import a.at_0;
import a.au_0;
import a.az_0;
import a.bP;
import a.bl_0;
import a.c_0;
import a.q_0;
import a.u_0;

public final class e
extends aG
implements aE {
    private bl_0[] var_a_bl_0_arr_a;
    public static al_0[] var_a_al_0_arr_a;
    private int S;
    private int[] i = new int[]{ai_0.jZ / 2 - 100, ai_0.jZ / 2 - 100};
    private int bM = 0;
    private int[] j = new int[2];
    private int[] k = new int[]{ai_0.jZ / 2 - 150, ai_0.ka / 2 - 100, 300, 200};
    private int bN = -35;
    private int bO = -35;

    public final void al() {
        aX.fb = false;
        c_0.var_boolean_H = false;
        au_0.el = false;
        aX.fe = false;
        am.a_am_a().cF();
        super.al();
    }

    public final void void_d() {
        this.S = ai_0.jW % 10 > 2 ? 1 : 0;
        int n2 = 0;
        while (n2 < this.var_a_bl_0_arr_a.length) {
            if (this.var_a_bl_0_arr_a[n2].Z()) {
                this.var_a_bl_0_arr_a[n2].eY();
            }
            ++n2;
        }
        n2 = 0;
        while (n2 < this.i.length) {
            if (ai_0.a(this.i[n2] + this.bO, this.j[n2] + this.bN, this.k[2], 60) && ai_0.cm) {
                this.bM = n2;
                break;
            }
            ++n2;
        }
        super.void_d();
    }

    public final void a(q_0 q_02) {
        ai_0.aq(q_02);
        try {
            int n2;
            at_0.a(q_02, this.k[0] - 10, this.k[1], this.k[2] + 20, this.k[3], 0xFFFFFF, true);
            if (this.var_a_bl_0_arr_a != null) {
                n2 = 0;
                while (n2 < this.var_a_bl_0_arr_a.length) {
                    this.var_a_bl_0_arr_a[n2].aL(q_02);
                    ++n2;
                }
            }
            if (var_a_al_0_arr_a != null) {
                n2 = 0;
                while (n2 < var_a_al_0_arr_a.length) {
                    at_0.a(q_02, this.i[n2] - 20, this.j[n2] + this.bN, this.k[2], 60, 0xFFFFFF, false);
                    az_0 az_02 = am.var_a_az_0_arr_a[e.var_a_al_0_arr_a[n2].T];
                    az_0 az_03 = am.var_a_az_0_arr_a[e.var_a_al_0_arr_a[n2].V];
                    az_0 az_04 = am.var_a_az_0_arr_a[e.var_a_al_0_arr_a[n2].U];
                    aq_0.b(q_02, az_02.a[c_0.var_int_arr_arr_arr_a[this.S][0][0]].J, this.i[n2] + c_0.var_int_arr_arr_arr_a[this.S][0][1] + az_02.a[c_0.var_int_arr_arr_arr_a[this.S][0][0]].aq, this.j[n2] - c_0.var_int_arr_arr_arr_a[this.S][0][2] + az_02.a[c_0.var_int_arr_arr_arr_a[this.S][0][0]].ar, 0, 0);
                    aq_0.b(q_02, az_03.a[c_0.var_int_arr_arr_arr_a[this.S][1][0]].J, this.i[n2] + c_0.var_int_arr_arr_arr_a[this.S][1][1] + az_03.a[c_0.var_int_arr_arr_arr_a[this.S][1][0]].aq, this.j[n2] - c_0.var_int_arr_arr_arr_a[this.S][1][2] + az_03.a[c_0.var_int_arr_arr_arr_a[this.S][1][0]].ar, 0, 0);
                    aq_0.b(q_02, az_04.a[c_0.var_int_arr_arr_arr_a[this.S][2][0]].J, this.i[n2] + c_0.var_int_arr_arr_arr_a[this.S][2][1] + az_04.a[c_0.var_int_arr_arr_arr_a[this.S][2][0]].aq, this.j[n2] - c_0.var_int_arr_arr_arr_a[this.S][2][2] + az_04.a[c_0.var_int_arr_arr_arr_a[this.S][2][0]].ar, 0, 0);
                    if (this.bM == n2) {
                        bP.d.a(q_02, e.var_a_al_0_arr_a[n2].ha, this.i[n2] + this.k[2] - 25, this.j[n2] + this.bN, 1);
                        bP.d.a(q_02, String.valueOf(aA.dX) + " " + u_0.c(e.var_a_al_0_arr_a[n2].aA), this.i[n2] + this.k[2] - 25, this.j[n2] + this.bN + bP.d.z(), 1);
                    } else {
                        bP.f.a(q_02, e.var_a_al_0_arr_a[n2].ha, this.i[n2] + this.k[2] - 25, this.j[n2] + this.bN, 1);
                        bP.f.a(q_02, String.valueOf(aA.dX) + " " + u_0.c(e.var_a_al_0_arr_a[n2].aA), this.i[n2] + this.k[2] - 25, this.j[n2] + this.bN + bP.f.z(), 1);
                    }
                    ++n2;
                }
            }
        }
        catch (Exception exception) {}
        super.a(q_02);
    }

    public final void b(byte n2) {
        this.i = new int[n2];
        this.j = new int[n2];
        int n3 = 0;
        while (n3 < n2) {
            this.i[n3] = this.k[0] + 20;
            this.j[n3] = n3 * 70 + this.k[1] + 50;
            ++n3;
        }
        this.var_a_bl_0_arr_a = new bl_0[2];
        this.var_a_bl_0_arr_a[1] = new bl_0("V\u00e0o game", this, 1, null, this.k[0] + this.k[2] - 80 - 80, this.k[1] + this.k[3] - 30);
        this.var_a_bl_0_arr_a[0] = new bl_0("Tr\u1edd ra", this, 2, null, this.k[0] + this.k[2] - 80, this.k[1] + this.k[3] - 30);
    }

    public final void a(int n2, Object object) {
        switch (n2) {
            case 1: {
                if (this.bM == -1) break;
                ai_0.cz();
                aY.a().W(e.var_a_al_0_arr_a[this.bM].ol);
                return;
            }
            case 2: {
                ai_0.cv();
            }
        }
    }
}

