/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.am;
import a.ao_0;
import a.aq_0;
import a.bl_0;
import a.bp_0;
import a.c_0;
import a.d_0;
import a.h_0;
import a.m_0;
import a.q_0;
import a.u_0;
import patch.ServerGameClock;

public final class R {
    public int[][] g = new int[3][];
    public m_0 b = new m_0();
    private int fU;
    private int fV;
    private int fW;
    private int fX;
    public int fY;
    private int fZ;
    private int ga;
    private int gb;
    public int gc;
    private int gd;
    private int ge;
    public boolean bj;
    public boolean bk = true;
    public int gf;
    public int gg;
    public bl_0 j;

    public R() {
        int n2 = 0;
        while (n2 < this.g.length) {
            this.g[n2] = new int[3];
            ++n2;
        }
    }

    public final void B(q_0 q_02) {
        if (!(this.equals(am.var_a_R_b) && am.a_am_a().K() || this.equals(am.var_a_R_b) && am.a_am_a().var_a_B_a != null || !am.dO || ai_0.var_a_aG_a != am.a_am_a() && ai_0.var_a_aG_a != h_0.a_h_0_a() || d_0.var_a_d_0_c != null || !this.bk || c_0.var_boolean_F || ai_0.var_a_aa_0_a.br && this.equals(am.var_a_R_b))) {
            q_02.e(-q_02.i(), -q_02.j());
            q_02.f(0, 0, ai_0.jZ, ai_0.ka);
            if (this.b != null) {
                this.b.e(q_02, this.gc, this.fY, this.fU);
            }
            if (this.b.a != null && this.b.a.p == null && this.g != null) {
                aq_0.b(q_02, this.g[c_0.a_c_0_a().var_int_D][this.fV], this.gc, this.fY + 3 + (ai_0.jW % 10 > 5 ? 1 : 0), this.fU == 1 ? 0 : 2, bp_0.se);
            }
            q_02.e(-q_02.i(), -q_02.j());
        }
    }

    public final void aP() {
        if (this.b != null && this.b.w != null && this.b.w.size() == 0 && this.fY != -40) {
            --this.b.fK;
            if (this.b.fK <= 0) {
                this.fY = -40;
                this.b.fJ = 0;
                this.b.w.aL();
                this.b.j = null;
                this.b.fK = 200;
            }
        }
        if ((!this.equals(am.var_a_R_b) || am.a_am_a().var_a_B_a == null) && this.bk) {
            if (this.fY != this.fX) {
                this.ga = this.fX - this.fY << 2;
                this.fZ += this.ga;
                this.fY += this.fZ >> 4;
                this.fZ &= 0xF;
            }
            if (this.gc != this.gb) {
                this.ge = this.gb - this.gc << 2;
                this.gd += this.ge;
                this.gc += this.gd >> 4;
                this.gd &= 0xF;
            }
            ++this.fW;
            if (this.fW == 5) {
                this.fW = 0;
                this.fV = this.fV == 0 ? 1 : 0;
            }
            if (this.b != null && (this.b == null || this.b.a != null)) {
                if (!this.bj) {
                    if (this.gf > 0) {
                        --this.gf;
                        if (this.gf == 0) {
                            ai_0.var_a_aa_0_a.bh();
                            ai_0.var_a_aa_0_a.bq();
                        }
                    }
                    if (ai_0.jW % 3 == 0) {
                        if (c_0.a_c_0_a().var_int_x == 1) {
                            this.gb = c_0.a_c_0_a().var_int_p - 20 - am.kZ;
                        }
                        if (c_0.a_c_0_a().var_int_x == -1) {
                            this.gb = c_0.a_c_0_a().var_int_p + 20 - am.kZ;
                        }
                        if (this.gb <= 24) {
                            this.gb += this.b.fF / 2;
                        }
                        if (this.gb >= ai_0.jZ - 24) {
                            this.gb -= this.b.fF / 2;
                        }
                        this.fX = c_0.a_c_0_a().var_int_q - 40 - am.la;
                        if (this.b.j != null && this.fX < (this.b.j.length + 1) * 12 + 10) {
                            this.fX = (this.b.j.length + 1) * 12 + 10;
                        }
                        if (this.b.a.p != null) {
                            if (ai_0.jZ - 50 > 155 + this.b.fO) {
                                this.gb = ai_0.jZ - 60 - this.b.fO / 2;
                                this.fX = this.b.fP + 10;
                            } else {
                                this.gb = ai_0.jZ - 20 - this.b.fO / 2;
                                this.fX = 45 + this.b.fP;
                                if (ai_0.jZ > ai_0.ka || ai_0.jZ < 220) {
                                    this.gb = ai_0.jZ - 20 - this.b.fO / 2;
                                    this.fX = this.b.fP + 10;
                                }
                            }
                        }
                    }
                    this.fU = this.gc > c_0.a_c_0_a().var_int_p - am.kZ ? -1 : 1;
                }
                if (this.b.a != null) {
                    if (this.b.w.size() > 1) {
                        if (this.b.a.mU == 0) {
                            ++this.b.fJ;
                            if (this.b.fJ >= this.b.a.mT) {
                                ao_0 ao_02;
                                this.b.fJ = 0;
                                this.b.w.o(0);
                                this.b.a = ao_02 = (ao_0)this.b.w.firstElement();
                                this.b.aK();
                                return;
                            }
                        } else {
                            this.b.a.aq = ServerGameClock.nowMillis();
                            if (this.b.a.aq - this.b.a.ap >= 1000L) {
                                this.b.a.ap = ServerGameClock.nowMillis();
                                --this.b.a.mU;
                            }
                            if (this.b.a.mU == 0) {
                                ao_0 ao_03;
                                this.b.w.o(0);
                                if (this.b.w.size() == 0) {
                                    return;
                                }
                                this.b.a = ao_03 = (ao_0)this.b.w.firstElement();
                                this.b.aK();
                                return;
                            }
                        }
                    } else if (this.b.w.size() == 1) {
                        if (this.b.a.mU == 0) {
                            ++this.b.fJ;
                            if (this.b.fJ >= this.b.a.mT) {
                                this.bj = true;
                            }
                            if (this.b.fJ == this.b.a.mT) {
                                this.fX = -40;
                                this.gb = c_0.a_c_0_a().var_int_p - am.kZ + (c_0.a_c_0_a().var_int_x == 1 ? -20 : 20);
                            }
                            if (this.b.fJ >= this.b.a.mT + 20) {
                                this.b.fJ = 0;
                                this.b.w.aL();
                                this.b.j = null;
                                this.b.fK = 200;
                                return;
                            }
                        } else {
                            this.b.a.aq = ServerGameClock.nowMillis();
                            if (this.b.a.aq - this.b.a.ap >= 1000L) {
                                this.b.a.ap = ServerGameClock.nowMillis();
                                --this.b.a.mU;
                            }
                            if (this.b.a.mU == 0) {
                                this.bj = true;
                                this.fX = -40;
                                this.gb = c_0.a_c_0_a().var_int_p - am.kZ + (c_0.a_c_0_a().var_int_x == 1 ? -20 : 20);
                                this.b.fJ = 0;
                                this.b.w.aL();
                                this.b.j = null;
                                this.j = null;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void a(String string, c_0 c_02, boolean bl2) {
        this.gg = c_02.var_int_y;
        this.b.a(string, 3, c_02, bl2);
        this.bj = false;
    }

    public final void a(String string, int n2) {
        string = u_0.a(string);
        if (this.b.w.size() <= 0 || !string.equals(((ao_0)this.b.w.lastElement()).ak)) {
            if (this.b.w.size() > 10) {
                int n3 = 0;
                while (n3 < 5) {
                    this.b.w.o(0);
                    ++n3;
                }
            }
            this.b.a(string, n2, null, false);
            if (this.b.w.size() == 1) {
                this.fY = 0;
                this.gc = c_0.a_c_0_a().var_int_p - am.kZ + (c_0.a_c_0_a().var_int_x == 1 ? -20 : 20);
            }
            this.bj = false;
        }
    }
}

