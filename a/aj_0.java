/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.am;
import a.c_0;
import a.q_0;
import a.u_0;

/*
 * Renamed from a.aj
 */
public final class aj_0 {
    private int kw;
    private int kx;
    private int ky;
    private int kz;
    private int kA;
    private int kB;
    private int kC = 28;
    private int kD;
    private int kE;
    private int kF;
    private int kG;
    private int kH;
    private int kI;
    private int kJ;
    private int kK;
    private int kL;
    public int kM;
    private int kN;
    private boolean cC = false;
    public boolean cD;
    public boolean cE;
    public boolean cF;

    public aj_0() {
        if (ai_0.jZ < 300) {
            this.cD = true;
            this.cE = false;
            this.cF = false;
        }
        if (ai_0.jZ >= 300 && ai_0.jZ <= 380) {
            this.cD = false;
            this.cE = true;
            this.cF = false;
        }
        if (ai_0.jZ > 380) {
            this.cD = false;
            this.cE = false;
            this.cF = true;
        }
        this.kK = 0;
        this.kM = 80;
        this.kL = ai_0.ka >> 1;
        this.kN = this.cF ? ai_0.ka : ai_0.ka - 80;
    }

    public final void cE() {
        try {
            if (am.lz == 0) {
                return;
            }
            if (!ai_0.cm || ai_0.co) {
                this.kw = 45;
                this.ky = 45;
                this.kz = !this.cF ? (this.kx = ai_0.ka - 90) : (this.kx = ai_0.ka - 45);
                this.cC = false;
                ai_0.cx();
                return;
            }
            this.kE = ai_0.jS;
            this.kF = ai_0.jT;
            if (this.kE >= 0 && this.kE <= this.kM && this.kF >= this.kL && this.kF <= this.kN) {
                if (!this.cC) {
                    this.kw = this.ky = this.kE;
                    this.kx = this.kz = this.kF;
                }
                this.cC = true;
                ai_0.joystickOwnedTouchPatch = true;
                this.kG = ai_0.jQ - this.kw;
                this.kH = ai_0.jR - this.kx;
                this.kI = u_0.e(this.kG, 2) + u_0.e(this.kH, 2);
                this.kD = u_0.i(this.kI);
                if (u_0.j(this.kG) > 4 || u_0.j(this.kH) > 4) {
                    this.kJ = u_0.a(this.kG, this.kH);
                    if (!ai_0.a(this.kw - this.kC, this.kx - this.kC, 2 * this.kC, 2 * this.kC)) {
                        if (this.kD != 0) {
                            this.kz = this.kH * this.kC / this.kD;
                            this.ky = this.kG * this.kC / this.kD;
                            this.ky += this.kw;
                            this.kz += this.kx;
                            if (!u_0.a(this.kw - this.kC, this.kx - this.kC, 2 * this.kC, 2 * this.kC, this.ky, this.kz)) {
                                this.ky = this.kA;
                                this.kz = this.kB;
                            } else {
                                this.kA = this.ky;
                                this.kB = this.kz;
                            }
                        } else {
                            this.ky = this.kA;
                            this.kz = this.kB;
                        }
                    } else {
                        this.ky = ai_0.jQ;
                        this.kz = ai_0.jR;
                    }
                    ai_0.cx();
                    if (!this.g(2)) {
                        ai_0.cx();
                        return;
                    }
                    if (this.kJ <= 360 && this.kJ >= 340 || this.kJ >= 0 && this.kJ <= 20) {
                        ai_0.var_boolean_arr_f[6] = true;
                        ai_0.var_boolean_arr_d[6] = true;
                        return;
                    }
                    if (this.kJ > 40 && this.kJ < 70) {
                        ai_0.var_boolean_arr_f[6] = true;
                        ai_0.var_boolean_arr_d[6] = true;
                        return;
                    }
                    if (this.kJ >= 70 && this.kJ <= 110) {
                        ai_0.var_boolean_arr_f[8] = true;
                        ai_0.var_boolean_arr_d[8] = true;
                        return;
                    }
                    if (this.kJ > 110 && this.kJ < 120) {
                        ai_0.var_boolean_arr_f[4] = true;
                        ai_0.var_boolean_arr_d[4] = true;
                        return;
                    }
                    if (this.kJ >= 120 && this.kJ <= 200) {
                        ai_0.var_boolean_arr_f[4] = true;
                        ai_0.var_boolean_arr_d[4] = true;
                        return;
                    }
                    if (this.kJ > 200 && this.kJ < 250) {
                        ai_0.var_boolean_arr_f[2] = true;
                        ai_0.var_boolean_arr_d[2] = true;
                        ai_0.var_boolean_arr_f[4] = true;
                        ai_0.var_boolean_arr_d[4] = true;
                        return;
                    }
                    if (this.kJ >= 250 && this.kJ <= 290) {
                        ai_0.var_boolean_arr_f[2] = true;
                        ai_0.var_boolean_arr_d[2] = true;
                        return;
                    }
                    if (this.kJ > 290 && this.kJ < 340) {
                        ai_0.var_boolean_arr_f[2] = true;
                        ai_0.var_boolean_arr_d[2] = true;
                        ai_0.var_boolean_arr_f[6] = true;
                        ai_0.var_boolean_arr_d[6] = true;
                        return;
                    }
                }
            }
        }
        catch (Exception exception) {}
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(int n2) {
        if (am.lz == 0) {
            return false;
        }
        if (c_0.a_c_0_a().var_int_w == 3) {
            return true;
        }
        try {
            int n3 = 2;
            while (true) {
                if (n3 <= 0) {
                    return true;
                }
                int n4 = ai_0.var_a_aJ_arr_a[n3].ob - ai_0.var_a_aJ_arr_a[n3 - 1].ob;
                int n5 = ai_0.var_a_aJ_arr_a[n3].oc - ai_0.var_a_aJ_arr_a[n3 - 1].oc;
                if (u_0.j(n4) > n2 && u_0.j(n5) > n2) {
                    return false;
                }
                --n3;
            }
        }
        catch (Exception exception) {}
        return true;
    }

    public final void ar(q_0 q_02) {
        if (am.lz != 0) {
            q_02.a(am.var_javax_microedition_lcdui_Image_ba, this.kw, this.kx, 3);
            q_02.a(am.var_javax_microedition_lcdui_Image_bb, this.ky, this.kz, 3);
        }
    }

    public final boolean C() {
        return am.lz == 0 ? false : this.cC;
    }

    public final boolean D() {
        block3: {
            try {
                if (am.lz != 0) break block3;
                return false;
            }
            catch (Exception exception) {
                return false;
            }
        }
        return ai_0.jQ >= this.kK && ai_0.jQ <= this.kM && ai_0.jR >= this.kL && ai_0.jR <= this.kN || ai_0.jQ >= ai_0.jZ - 50;
    }

    public final void forceReleasePatch() {
        this.kw = 45;
        this.ky = 45;
        this.kz = !this.cF ? (this.kx = ai_0.ka - 90) : (this.kx = ai_0.ka - 45);
        this.cC = false;
        ai_0.cx();
    }
}

