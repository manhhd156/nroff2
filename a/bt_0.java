/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.D;
import a.O;
import a.aZ;
import a.af;
import a.ai_0;
import a.am;
import a.aq_0;
import a.ax_0;
import a.az_0;
import a.ba;
import a.bp_0;
import a.c_0;
import a.g_0;
import a.l_0;
import a.q_0;
import a.u_0;
import javax.microedition.lcdui.Image;
import patch.SoundHooks;

/*
 * Renamed from a.bt
 */
public final class bt_0 {
    public static O ao = new O("vTeleport");
    public int sA;
    public int sB;
    private int sC;
    private int sD;
    private boolean fG;
    private int sE;
    public int sF;
    private int sG;
    private int sH;
    private static Image[] l = new Image[5];
    private static Image bY;
    private boolean fH;
    private boolean fI;
    private boolean fJ = false;
    public boolean fK;
    private boolean fL;
    private int sI;
    private int sJ = 1;
    private int sK;
    private int sL;
    private boolean fM;
    private boolean fN;

    public bt_0(int n2, int n3, int n4, int n5, int n6, boolean bl2, int n7) {
        this.sA = n2;
        this.sB = 5;
        this.sE = n3;
        u_0.c("TELEPORT x= " + n2 + " y= " + n3 + " type= " + n6);
        this.sC = n4;
        this.sD = n6;
        this.fG = bl2;
        this.sG = n5;
        this.sH = n7;
        this.sI = 0;
        n3 = 0;
        while (n3 < 100) {
            ++n3;
            this.sE += 12;
            if (!ba.c(n2, this.sE, 2)) continue;
            if (this.sE % 24 == 0) break;
            this.sE -= this.sE % 24;
            break;
        }
        u_0.c("Y2= " + this.sE + "--------------------------------------------------------------");
        this.fI = true;
        this.fH = false;
        if (this.sH > 2) {
            this.sE += 4;
            if (l[3] == null) {
                bt_0.l[3] = af.c("/mainImage/myTexture2dmaybay4a.png");
            }
            if (l[4] == null) {
                bt_0.l[4] = af.c("/mainImage/myTexture2dmaybay4b.png");
            }
            if (bY == null) {
                bY = af.c("/mainImage/hole.png");
            }
        } else if (l[n7] == null) {
            bt_0.l[n7] = af.b("/mainImage/myTexture2dmaybay" + (n7 + 1) + ".png");
        }
        if (n2 > am.kZ && n2 < am.kZ + ai_0.jZ && this.sE > 100) {
            aZ.a();
            aZ.a();
            this.fJ = true;
            aZ.a();
            SoundHooks.airshipStart();
        }
    }

    public static void a(bt_0 bt_02) {
        ao.b(bt_02);
    }

    public final void aH(q_0 q_02) {
        if (this.sH > 2 && this.fM) {
            q_02.a(bY, this.sA, this.sE + 20, bp_0.sb);
        }
    }

    public final void aI(q_0 q_02) {
        if (!c_0.var_boolean_H && this.sA >= am.kZ && this.sA <= am.kZ + ai_0.jZ) {
            az_0 az_02 = am.var_a_az_0_arr_a[this.sC];
            int n2 = 0;
            int n3 = 0;
            if (this.sH == 0) {
                n2 = 15;
                n3 = 40;
            }
            if (this.sH == 1) {
                n2 = 7;
                n3 = 55;
            }
            if (this.sH == 2) {
                n2 = 18;
                n3 = 52;
            }
            if (this.fL && this.sH < 3) {
                aq_0.b(q_02, az_02.a[c_0.var_int_arr_arr_arr_a[0][0][0]].J, this.sA + (this.sG == 1 ? n2 : -n2), this.sB - n3, this.sG == 1 ? 0 : 2, bp_0.rZ);
            }
            if (this.sH < 3) {
                q_02.a(l[this.sH], 0, 0, q_0.a(l[this.sH]), q_0.b(l[this.sH]), this.sG == 1 ? 2 : 0, this.sA, this.sB, bp_0.sb);
            } else if (this.fI) {
                if (this.sI > 10) {
                    q_02.a(l[4], 0, 0, q_0.a(l[4]), q_0.b(l[4]), this.sG == 1 ? 2 : 0, this.sG == 1 ? this.sA - 11 : this.sA + 11, this.sB + 2, bp_0.sb);
                } else {
                    q_02.a(l[3], 0, 0, q_0.a(l[3]), q_0.b(l[3]), this.sG == 1 ? 2 : 0, this.sA, this.sB, bp_0.sb);
                }
            } else if (this.sI < 20) {
                q_02.a(l[4], 0, 0, q_0.a(l[4]), q_0.b(l[4]), this.sG == 1 ? 2 : 0, this.sG == 1 ? this.sA - 11 : this.sA + 11, this.sB + 2, bp_0.sb);
            } else {
                q_02.a(l[3], 0, 0, q_0.a(l[3]), q_0.b(l[3]), this.sG == 1 ? 2 : 0, this.sA, this.sB, bp_0.sb);
            }
        }
    }

    public final void eS() {
        if (this.sH > 2 && this.fK && this.sB != -80) {
            if (this.fI && this.sI == 0) {
                if (ai_0.jW % 3 == 0) {
                    ax_0.b(1, this.sA, this.sB, 1, 0);
                }
            } else if (this.fH && ai_0.jW % 3 == 0) {
                ax_0.b(1, this.sA, this.sB + 16, 1, 1);
            }
        }
        ++this.sK;
        if (this.sK > 3) {
            this.sK = 0;
        }
        if (this.fI) {
            this.fK = true;
            boolean bl2 = this.fL = this.sD != 0;
            if (this.sH < 3) {
                int n2 = this.sE - this.sB >> 3;
                if (n2 <= 0) {
                    n2 = 1;
                    this.fK = false;
                }
                this.sB += n2;
            } else {
                if (ai_0.jW % 2 == 0) {
                    ++this.sJ;
                }
                if (this.sE - this.sB < this.sJ) {
                    this.sB = this.sE;
                    this.fK = false;
                } else {
                    this.sB += this.sJ;
                }
            }
            if (this.fG && this.sD == 1 && c_0.a_c_0_a().var_boolean_h) {
                c_0.a_c_0_a().var_int_p = this.sA;
                c_0.a_c_0_a().var_int_q = this.sB - 30;
                c_0.a_c_0_a().var_int_w = 4;
                am.lf = this.sA - am.kQ;
                am.lg = this.sB - am.kT - 1;
                am.var_a_R_a.bk = false;
            }
            if (am.a_c_0_a(this.sF) != null && !this.fG && this.sD == 1 && am.a_c_0_a((int)this.sF).var_boolean_h) {
                am.a_c_0_a((int)this.sF).var_int_p = this.sA;
                am.a_c_0_a((int)this.sF).var_int_q = this.sB - 30;
                am.a_c_0_a((int)this.sF).var_int_w = 4;
            }
            if (u_0.j(this.sB - this.sE) < 50 && ba.c(this.sA, this.sB, 2)) {
                this.fM = true;
                if (this.sH < 3) {
                    aZ.a();
                    SoundHooks.airshipPause();
                    if (this.sB % 24 != 0) {
                        this.sB -= this.sB % 24;
                    }
                    ++this.sI;
                    if (this.sI > 10) {
                        this.sI = 0;
                        this.fI = false;
                        this.fH = true;
                        this.fK = false;
                    }
                    if (this.sD == 1) {
                        if (this.fG) {
                            c_0.a_c_0_a().var_boolean_h = false;
                        } else if (am.a_c_0_a(this.sF) != null) {
                            am.a_c_0_a((int)this.sF).var_boolean_h = false;
                        }
                        this.fL = false;
                    }
                } else {
                    this.sB = this.sE;
                    if (!this.fN) {
                        ax_0.b(92, this.sA + 4, this.sB + 14, 1, 0);
                        am.mf = 10;
                        this.fN = true;
                    }
                    ++this.sI;
                    if (this.sI > 30) {
                        this.sI = 0;
                        this.fI = false;
                        this.fH = true;
                        this.fK = false;
                    }
                    if (this.sD == 1) {
                        if (this.fG) {
                            c_0.a_c_0_a().var_boolean_h = false;
                        } else if (am.a_c_0_a(this.sF) != null) {
                            am.a_c_0_a((int)this.sF).var_boolean_h = false;
                        }
                        this.fL = false;
                    }
                }
            }
        } else if (this.fH) {
            ++this.sI;
            if (this.sI > 30) {
                int n3 = this.sE + 24 - this.sB >> 3;
                if (n3 > 30) {
                    n3 = 30;
                }
                this.sB -= n3;
                this.fK = true;
            } else {
                if (this.sI == 14 && this.fJ) {
                    aZ.a();
                    SoundHooks.airshipResume();
                }
                if (this.sI > 0 && this.sD == 0) {
                    if (this.fG) {
                        c_0.a_c_0_a().var_boolean_h = false;
                        if (c_0.a_c_0_a().var_int_w != 14) {
                            c_0.a_c_0_a().var_int_w = 3;
                        }
                        c_0.a_c_0_a().var_int_s = -3;
                    } else if (am.a_c_0_a(this.sF) != null) {
                        am.a_c_0_a((int)this.sF).var_boolean_h = false;
                        if (am.a_c_0_a((int)this.sF).var_int_w != 14) {
                            am.a_c_0_a((int)this.sF).var_int_w = 3;
                        }
                        am.a_c_0_a((int)this.sF).var_int_s = -3;
                    }
                    this.fL = false;
                }
                if (this.sI > 12 && this.sD == 0) {
                    if (this.fG) {
                        c_0.a_c_0_a().var_boolean_h = true;
                    } else if (am.a_c_0_a(this.sF) != null) {
                        am.a_c_0_a((int)this.sF).var_int_p = this.sA;
                        am.a_c_0_a((int)this.sF).var_int_q = this.sB;
                        am.a_c_0_a((int)this.sF).var_boolean_h = true;
                    }
                    this.fL = true;
                }
            }
            if (this.fG) {
                if (this.sD == 0) {
                    am.lf = this.sA - am.kQ;
                    am.lg = this.sB - am.kT - 1;
                }
                if (this.sD == 1) {
                    am.var_a_R_a.bk = true;
                }
            }
            if (this.sB <= -80) {
                if (this.fG && this.sD == 0) {
                    g_0.au = false;
                    c_0.var_boolean_F = true;
                }
                if (!this.fG && am.a_c_0_a(this.sF) != null && this.sD == 0) {
                    am.U.a(am.a_c_0_a(this.sF));
                }
                if (this.sH < 3) {
                    ao.a(this);
                } else {
                    this.sB = -80;
                    ++this.sL;
                    if (this.sL > 80) {
                        this.sL = 0;
                        ao.a(this);
                    }
                }
            }
        }
        if (this.fK && this.sH < 3 && u_0.j(this.sB - this.sE) <= 50 && ai_0.jW % 5 == 0) {
            l_0.b(new D(19, this.sA, this.sE + 20, 2, 1, -1));
        }
    }
}

