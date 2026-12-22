/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.aE;
import a.aG;
import a.ai_0;
import a.at_0;
import a.bP;
import a.bd_0;
import a.bg;
import a.bl_0;
import a.q_0;
import a.x;
import patch.AuraConfig;

public final class AuraPicker
implements aE {
    private static final int vM = 1;
    private static final int vN = 2;
    private static final int vO = 24;
    private static final int vP = 55;
    private static AuraPicker a;
    private final int vQ;
    private final int vR;
    private final int vS = 170;
    private final int vT = 170;
    private final int vU;
    private final int vV;
    private final x f = new x();
    private final bl_0 ad;
    private final bl_0 ae;
    private int vW;

    private AuraPicker(int n2) {
        this.vQ = ai_0.jZ / 2 - 85;
        int n3 = ai_0.ka / 2 - 85;
        this.vR = ai_0.ka < 240 ? n3 - 10 : n3;
        this.vU = n2;
        this.vV = this.vU - 9 + 1;
        int n4 = AuraConfig.selected();
        if (n4 < 9 || n4 > this.vU) {
            n4 = this.vU;
        }
        this.vW = n4 - 9;
        this.f.a(this.vV, 24, this.vQ, this.vR + 55, 170, 115, true, 1);
        this.f.k(this.vW * this.f.el);
        this.ad = new bl_0("Ch\u1ecdn", this, 1, null);
        this.ae = new bl_0("\u0110\u00f3ng", this, 2, null);
        if (ai_0.cj) {
            this.ad.tH = this.vQ;
            this.ad.tI = this.vR + 170 + 5;
            this.ae.tH = this.vQ + 170 - 68;
            this.ae.tI = this.vR + 170 + 5;
        }
    }

    static void ap(int n2) {
        a = new AuraPicker(n2);
        for (n2 = 0; n2 < ai_0.var_boolean_arr_d.length; ++n2) {
            ai_0.var_boolean_arr_d[n2] = false;
        }
        for (n2 = 0; n2 < ai_0.var_boolean_arr_f.length; ++n2) {
            ai_0.var_boolean_arr_f[n2] = false;
        }
        ai_0.co = false;
    }

    public static boolean ae() {
        return a != null;
    }

    public static void fZ() {
        if (a != null) {
            AuraPicker.a.f.az();
        }
    }

    public static void ga() {
        AuraPicker auraPicker = a;
        if (auraPicker == null) {
            return;
        }
        if (ai_0.var_boolean_arr_d[12] || aG.a(auraPicker.ad)) {
            ai_0.var_boolean_arr_d[12] = false;
            auraPicker.ad.eY();
            AuraPicker.gb();
            return;
        }
        if (ai_0.var_boolean_arr_d[13] || aG.a(auraPicker.ae)) {
            ai_0.var_boolean_arr_d[13] = false;
            auraPicker.ae.eY();
            AuraPicker.gb();
            return;
        }
        if (ai_0.cj) {
            bg bg2 = auraPicker.f.a();
            if (bg2.fp && bg2.qi >= 0 && bg2.qi < auraPicker.vV) {
                auraPicker.vW = bg2.qi;
            }
        }
        if (ai_0.var_boolean_arr_d[2]) {
            ai_0.var_boolean_arr_d[2] = false;
            --auraPicker.vW;
            if (auraPicker.vW < 0) {
                auraPicker.vW = auraPicker.vV - 1;
            }
            auraPicker.f.k(auraPicker.vW * auraPicker.f.el);
        }
        if (ai_0.var_boolean_arr_d[8]) {
            ai_0.var_boolean_arr_d[8] = false;
            ++auraPicker.vW;
            if (auraPicker.vW >= auraPicker.vV) {
                auraPicker.vW = 0;
            }
            auraPicker.f.k(auraPicker.vW * auraPicker.f.el);
        }
        AuraPicker.gb();
    }

    private static void gb() {
        int n2;
        for (n2 = 0; n2 < ai_0.var_boolean_arr_d.length; ++n2) {
            ai_0.var_boolean_arr_d[n2] = false;
        }
        for (n2 = 0; n2 < ai_0.var_boolean_arr_f.length; ++n2) {
            ai_0.var_boolean_arr_f[n2] = false;
        }
        ai_0.co = false;
    }

    public static void aQ(q_0 q_02) {
        AuraPicker auraPicker = a;
        if (auraPicker == null) {
            return;
        }
        int n2 = q_02.i();
        int n3 = q_02.j();
        q_02.e(-n2, -n3);
        auraPicker.a(q_02);
        q_02.e(-q_02.i(), -q_02.j());
        q_02.e(n2, n3);
    }

    private void a(q_0 q_02) {
        at_0.a(q_02, this.vQ, this.vR - 17, 170, 187, -1, true);
        bP.f.a(q_02, "CH\u1eccN H\u00c0O QUANG", this.vQ + 85, this.vR - 7, 2);
        int n2 = 9 + this.vW;
        AuraConfig.i(q_02, this.vQ + 85, this.vR + 48, n2);
        int n3 = this.vR + 55;
        int n4 = 105;
        q_02.f(this.vQ + 1, n3, 168, n4);
        q_02.e(0, -this.f.dW);
        int n5 = 0;
        while (n5 < this.vV) {
            int n6 = n3 + n5 * 24;
            bP bP2 = n5 == this.vW ? bP.var_a_bP_q : bP.o;
            bP2.a(q_02, AuraConfig.h(9 + n5), this.vQ + 10, n6 + 6, 0);
            ++n5;
        }
        q_02.e(0, -q_02.j());
        q_02.f(0, 0, ai_0.jZ, ai_0.ka);
        bd_0.a(q_02, this.ad, null, this.ae);
    }

    public void a(int n2, Object object) {
        if (n2 == 1) {
            int n3 = 9 + this.vW;
            if (AuraConfig.o(n3)) {
                AuraPicker.gc();
            }
            return;
        }
        if (n2 == 2) {
            AuraPicker.gc();
        }
    }

    static void gc() {
        a = null;
    }
}

