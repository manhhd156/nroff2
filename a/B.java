/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aA;
import a.aE;
import a.ai_0;
import a.am;
import a.at_0;
import a.bP;
import a.bj;
import a.bl_0;
import a.q_0;
import a.r_0;
import a.u_0;
import patch.ServerGameClock;

public final class B
implements aE {
    public bl_0 h;
    private bl_0 var_a_bl_0_i;
    private String[] var_java_lang_String_arr_i;
    private int eq;
    private int er;
    private int es = 120;
    private int et;
    private int eu;
    private long I;
    private long J;

    public final void a(String string, bl_0 bl_02, bl_0 bl_03) {
        this.var_java_lang_String_arr_i = new String[]{string};
        this.et = 29;
        this.h = bl_02;
        this.var_a_bl_0_i = bl_03;
        this.h.ca = this.var_a_bl_0_i.ca = am.var_javax_microedition_lcdui_Image_bp;
        this.h.cb = this.var_a_bl_0_i.cb = am.var_javax_microedition_lcdui_Image_bq;
        this.h.tJ = q_0.a(bl_02.ca);
        this.var_a_bl_0_i.tJ = q_0.a(bl_02.ca);
        this.h.tK = q_0.b(bl_02.ca);
        this.var_a_bl_0_i.tK = q_0.b(bl_02.ca);
        this.I = ServerGameClock.nowMillis();
        this.eu = this.var_java_lang_String_arr_i[0].length() / 3;
        if (this.eu < 15) {
            this.eu = 15;
        }
        r_0.au();
    }

    public final void o(q_0 q_02) {
        at_0.a(q_02, this.eq, this.er, this.es, this.et + (!ai_0.cj ? 10 : 0), 0xFFFFFF, false);
        if (this.var_java_lang_String_arr_i != null) {
            r_0.a(q_02, this.var_java_lang_String_arr_i[0], this.eq + 5, this.er + this.et / 2 - (ai_0.cj ? 4 : 6), this.es - 10, this.et, bP.k);
            if (ai_0.cj) {
                this.h.aL(q_02);
                bP.n.a(q_02, String.valueOf(this.eu), this.h.tH + this.h.tJ / 2, this.h.tI + this.h.tK + 5, 2, bP.o);
                return;
            }
            if (bj.fy) {
                bP.b.a(q_02, String.valueOf(aA.dD) + this.eu + ")", this.eq + this.es / 2, this.er + this.et, 2);
                return;
            }
            bP.b.a(q_02, String.valueOf(aA.dE) + this.eu + ")", this.eq + this.es / 2, this.er + this.et, 2);
        }
    }

    public final void aA() {
        if (this.var_java_lang_String_arr_i != null) {
            this.eq = ai_0.jZ - 5 - this.es;
            this.er = 45;
            if (ai_0.jZ - 50 > 155 + this.es) {
                this.eq = ai_0.jZ - 55 - this.es;
                this.er = 5;
            }
            this.h.tH = this.eq - 35;
            this.h.tI = this.er;
            this.J = ServerGameClock.nowMillis();
            u_0.c("curr - last= " + (this.J - this.I));
            if (this.J - this.I >= 1000L) {
                this.I = ServerGameClock.nowMillis();
                --this.eu;
            }
            if (this.eu == 0) {
                am.a_am_a().var_a_B_a = null;
            }
        }
    }

    public final void a(int n2, Object object) {
    }
}

