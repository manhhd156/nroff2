/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aG;
import a.ai_0;
import a.bd_0;
import a.bl_0;
import a.q_0;

/*
 * Renamed from a.ak
 */
public abstract class ak_0 {
    public bl_0 r;
    public bl_0 s;
    public bl_0 t;

    public void ak(q_0 q_02) {
        q_02.e(-q_02.i(), -q_02.j());
        q_02.f(0, 0, ai_0.jZ, ai_0.ka);
        bd_0.a(q_02, this.r, this.s, this.t);
    }

    public void v(int n2) {
        switch (n2) {
            case -39: 
            case -2: {
                ai_0.var_boolean_arr_f[8] = true;
                ai_0.var_boolean_arr_d[8] = true;
                return;
            }
            case -38: 
            case -1: {
                ai_0.var_boolean_arr_f[2] = true;
                ai_0.var_boolean_arr_d[2] = true;
                return;
            }
            case -27: {
                return;
            }
            case -22: 
            case -7: {
                ai_0.var_boolean_arr_f[13] = true;
                ai_0.var_boolean_arr_d[13] = true;
                return;
            }
            case -21: 
            case -6: {
                ai_0.var_boolean_arr_f[12] = true;
                ai_0.var_boolean_arr_d[12] = true;
                return;
            }
            case -5: 
            case 10: {
                ai_0.var_boolean_arr_f[5] = true;
                ai_0.var_boolean_arr_d[5] = true;
                return;
            }
        }
    }

    public void co() {
        if (this.s != null && (ai_0.var_boolean_arr_d[5] || aG.a(this.s))) {
            ai_0.var_boolean_arr_d[5] = false;
            ai_0.cn = false;
            aG.nY = -1;
            ai_0.co = false;
            if (this.s != null) {
                this.s.eY();
            }
            aG.nY = -1;
        }
        if (this.r != null && (ai_0.var_boolean_arr_d[12] || aG.a(this.r))) {
            ai_0.var_boolean_arr_d[12] = false;
            ai_0.cn = false;
            aG.nY = -1;
            ai_0.co = false;
            if (this.r != null) {
                this.r.eY();
            }
            aG.nY = -1;
        }
        if (this.t != null && (ai_0.var_boolean_arr_d[13] || aG.a(this.t))) {
            ai_0.var_boolean_arr_d[13] = false;
            ai_0.cn = false;
            ai_0.co = false;
            aG.nY = -1;
            if (this.t != null) {
                this.t.eY();
            }
            aG.nY = -1;
        }
        ai_0.cw();
        ai_0.cx();
    }
}

