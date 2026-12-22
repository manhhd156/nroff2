/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.D;
import a.ai_0;
import a.am;
import a.aq_0;
import a.az_0;
import a.bP;
import a.ba;
import a.c_0;
import a.d_0;
import a.l_0;
import a.m;
import a.o_0;
import a.q;
import a.q_0;
import a.u_0;
import patch.ServerGameClock;

/*
 * Renamed from a.bV
 */
public class bv_0
extends c_0 {
    public o_0 var_a_o_0_a;
    public static o_0[] var_a_o_0_arr_a;
    public boolean gg;
    private int uk;
    private int ul;
    public static boolean gh;
    private static int um;
    public int[] cp;
    private int un;
    private long aP;
    private long aQ;
    public int uo;

    static {
        int[] nArray = new int[]{1, -1, 1, -1};
        int[] nArray2 = new int[]{1, -1, -1, 1};
    }

    public bv_0(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.var_boolean_f = true;
        this.var_int_W = n7;
        u_0.c("npc avatar= " + this.var_int_W);
        this.var_int_p = n4;
        this.var_int_q = n5;
        this.var_int_g = n4;
        this.var_int_h = n5;
        this.var_int_w = n3;
        if (n2 != -1) {
            this.var_a_o_0_a = var_a_o_0_arr_a[n6];
        }
        if (n6 == 23 || n6 == 42) {
            this.var_int_P = 45;
        }
        if (n6 == 51) {
            this.var_boolean_f = false;
            this.uk = n3;
            u_0.c("duaHau = " + n3);
        }
        if (this.var_a_o_0_a != null) {
            if (this.var_a_o_0_a.r == null) {
                this.var_a_o_0_a.r = "";
            }
            this.var_a_o_0_a.r = u_0.a(this.var_a_o_0_a.r);
        }
    }

    public final void c(byte by2, int n2) {
        this.uk = by2;
        this.aP = this.aQ = ServerGameClock.nowMillis();
        this.un = n2;
        u_0.c("in ra second= " + this.un);
    }

    public static void ff() {
        int n2 = 0;
        while (n2 < a.am.var_a_O_Y.size()) {
            bv_0 bv_02 = (bv_0)a.am.var_a_O_Y.elementAt(n2);
            ((bv_0)a.am.var_a_O_Y.elementAt(n2)).b = null;
            bv_02.aH = -1;
            ++n2;
        }
    }

    public void void_d() {
        block11: {
            block13: {
                block14: {
                    block12: {
                        if (this.var_a_o_0_a.cU == 51) {
                            this.aQ = ServerGameClock.nowMillis();
                            if (this.aQ - this.aP >= 1000L) {
                                --this.un;
                                this.aP = this.aQ;
                                if (this.un < 0) {
                                    this.un = 0;
                                }
                            }
                        }
                        if (this.var_boolean_f) {
                            this.T();
                        }
                        if (this.var_a_bv_b != null) break block11;
                        byte[] byArray = new byte[]{-1, 9, 9, 10, 10, 11, 11};
                        if (c_0.a_c_0_a().var_int_E >= 9 && c_0.a_c_0_a().var_int_E <= 10 && c_0.a_c_0_a().var_a_bH_a.tE > 0 && byArray[c_0.a_c_0_a().var_a_bH_a.tE] == this.var_a_o_0_a.cU) break block12;
                        a.am.a_am_a();
                        byte by2 = a.am.c();
                        if (c_0.a_c_0_a().var_a_q_a == null && by2 == this.var_a_o_0_a.cU) break block13;
                        if (c_0.a_c_0_a().var_a_q_a == null || by2 != this.var_a_o_0_a.cU) break block11;
                        int cfr_ignored_0 = c_0.a_c_0_a().var_a_q_a.dr;
                        int cfr_ignored_1 = c_0.a_c_0_a().var_a_q_a.f.length;
                        this.var_a_bv_b = a.am.var_a_bv_arr_a[98];
                        break block13;
                    }
                    if (c_0.a_c_0_a().var_a_q_a != null) break block14;
                    this.var_a_bv_b = a.am.var_a_bv_arr_a[57];
                    break block13;
                }
                if (c_0.a_c_0_a().var_a_q_a == null || c_0.a_c_0_a().var_a_q_a.dr + 1 != c_0.a_c_0_a().var_a_q_a.f.length) break block11;
                this.var_a_bv_b = a.am.var_a_bv_arr_a[62];
            }
            this.aH = 0;
        }
        super.void_d();
        if (ba.pU == 51) {
            this.var_int_x = this.var_int_p > c_0.a_c_0_a().var_int_p ? -1 : 1;
            if (this.var_a_o_0_a.cU % 2 == 0) {
                if (this.var_int_S == 1) {
                    this.var_int_S = 0;
                    return;
                }
                this.var_int_S = 1;
            }
        }
    }

    public void c(q_0 q_02) {
        if (!c_0.var_boolean_H && !this.gg && this.boolean_b() && this.var_int_w != 15) {
            if (this.var_byte_e != 0) {
                super.c(q_02);
            } else if (this.var_a_o_0_a != null) {
                if (this.var_a_o_0_a.cU != 4 && this.var_a_o_0_a.cU != 51 && this.var_a_o_0_a.cU != 50) {
                    q_02.a(ba.bN, this.var_int_p, this.var_int_q, 3);
                }
                if (this.var_a_o_0_a.cU == 3) {
                    aq_0.b(q_02, 265, this.var_int_p, this.var_int_q, 0, 33);
                    if (c_0.a_c_0_a().var_a_bv_0_a != null && c_0.a_c_0_a().var_a_bv_0_a.equals(this) && d_0.var_a_d_0_b == null) {
                        q_02.a(a.m.r, 0, 0, 9, 6, 0, this.var_int_p, this.var_int_q - this.var_int_P + 4, 33);
                    }
                    this.ul = 60;
                } else if (this.var_a_o_0_a.cU != 4) {
                    if (this.var_a_o_0_a.cU != 50 && this.var_a_o_0_a.cU != 51) {
                        if (this.var_a_o_0_a.cU == 6) {
                            aq_0.b(q_02, 545, this.var_int_p, this.var_int_q + 5, 0, 33);
                            if (c_0.a_c_0_a().var_a_bv_0_a != null && c_0.a_c_0_a().var_a_bv_0_a.equals(this) && d_0.var_a_d_0_b == null) {
                                q_02.a(a.m.r, 0, 0, 9, 6, 0, this.var_int_p, this.var_int_q - this.var_int_P - 9, 33);
                            }
                            bP.c.a(q_02, String.valueOf(ba.pW), this.var_int_p, this.var_int_q - this.var_int_P + 19 - bP.k.z(), 2);
                        } else {
                            int n2 = this.var_a_o_0_a.cV;
                            int n3 = this.var_a_o_0_a.cX;
                            int n4 = this.var_a_o_0_a.cW;
                            az_0 az_02 = a.am.var_a_az_0_arr_a[n2];
                            az_0 az_03 = a.am.var_a_az_0_arr_a[n3];
                            az_0 az_04 = a.am.var_a_az_0_arr_a[n4];
                            if (this.var_int_x == 1) {
                                aq_0.b(q_02, az_02.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][0][0]].J, this.var_int_p + c_0.var_int_arr_arr_arr_a[this.var_int_S][0][1] + az_02.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][0][0]].aq, this.var_int_q - c_0.var_int_arr_arr_arr_a[this.var_int_S][0][2] + az_02.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][0][0]].ar, 0, 0);
                                aq_0.b(q_02, az_03.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][1][0]].J, this.var_int_p + c_0.var_int_arr_arr_arr_a[this.var_int_S][1][1] + az_03.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][1][0]].aq, this.var_int_q - c_0.var_int_arr_arr_arr_a[this.var_int_S][1][2] + az_03.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][1][0]].ar, 0, 0);
                                aq_0.b(q_02, az_04.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][2][0]].J, this.var_int_p + c_0.var_int_arr_arr_arr_a[this.var_int_S][2][1] + az_04.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][2][0]].aq, this.var_int_q - c_0.var_int_arr_arr_arr_a[this.var_int_S][2][2] + az_04.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][2][0]].ar, 0, 0);
                            } else {
                                aq_0.b(q_02, az_02.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][0][0]].J, this.var_int_p - c_0.var_int_arr_arr_arr_a[this.var_int_S][0][1] - az_02.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][0][0]].aq, this.var_int_q - c_0.var_int_arr_arr_arr_a[this.var_int_S][0][2] + az_02.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][0][0]].ar, 2, 24);
                                aq_0.b(q_02, az_03.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][1][0]].J, this.var_int_p - c_0.var_int_arr_arr_arr_a[this.var_int_S][1][1] - az_03.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][1][0]].aq, this.var_int_q - c_0.var_int_arr_arr_arr_a[this.var_int_S][1][2] + az_03.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][1][0]].ar, 2, 24);
                                aq_0.b(q_02, az_04.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][2][0]].J, this.var_int_p - c_0.var_int_arr_arr_arr_a[this.var_int_S][2][1] - az_04.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][2][0]].aq, this.var_int_q - c_0.var_int_arr_arr_arr_a[this.var_int_S][2][2] + az_04.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][2][0]].ar, 2, 24);
                            }
                            if (ba.pU != 51) {
                                int n5 = 15;
                                if (this.var_a_o_0_a.cU == 47) {
                                    n5 = 47;
                                }
                                if (c_0.a_c_0_a().var_a_bv_0_a != null && c_0.a_c_0_a().var_a_bv_0_a.equals(this) && d_0.var_a_d_0_b == null) {
                                    int n6 = 0;
                                    int n7 = 0;
                                    if (c_0.a_c_0_a().var_a_bv_0_a.var_a_o_0_a.cU == 28 || c_0.a_c_0_a().var_a_bv_0_a.var_a_o_0_a.cU == 41) {
                                        n6 = 3;
                                        n7 = -12;
                                    }
                                    q_02.a(a.m.r, 0, 0, 9, 6, 0, this.var_int_p + n6, this.var_int_q - this.var_int_P - (n5 - 8) + n7, 33);
                                }
                            }
                            this.ul = 65;
                        }
                    } else if (this.cp != null) {
                        if (this.var_a_o_0_a.cU == 50 && gh) {
                            ++um;
                            if (ai_0.jW % 3 == 0) {
                                l_0.b(new D(19, this.var_int_p + u_0.b(-50, 50), this.var_int_q, 2, 1, -1));
                            }
                            if (ai_0.jW % 15 == 0) {
                                l_0.b(new D(18, this.var_int_p + u_0.b(-5, 5), this.var_int_q + u_0.b(-90, 0), 2, 1, -1));
                            }
                            if (um == 100) {
                                a.am.a_am_a().n(this.var_int_p, this.var_int_q);
                            }
                            if (um == 110) {
                                gh = false;
                                this.var_a_o_0_a.cU = 4;
                            }
                        }
                        int n8 = 0;
                        if (aq_0.a[this.cp[this.uk]] != null && aq_0.a[this.cp[this.uk]].V != null) {
                            n8 = q_0.b(aq_0.a[this.cp[this.uk]].V);
                        }
                        aq_0.b(q_02, this.cp[this.uk], this.var_int_p + u_0.b(-1, 1), this.var_int_q, 0, 33);
                        if (c_0.a_c_0_a().var_a_bv_0_a != null && c_0.a_c_0_a().var_a_bv_0_a.equals(this)) {
                            if (d_0.var_a_d_0_b == null) {
                                q_02.a(a.m.r, 0, 0, 9, 6, 0, this.var_int_p, this.var_int_q - this.var_int_P - 9 + 16 - n8, 33);
                            }
                            bP.c.a(q_02, a.q.b(this.un), this.var_int_p, this.var_int_q - this.var_int_P - 16 - bP.k.z() - 20 - n8 + 16, 2, bP.f);
                        } else {
                            bP.c.a(q_02, a.q.b(this.un), this.var_int_p, this.var_int_q - this.var_int_P - 8 - bP.k.z() - 20 - n8 + 16, 2, bP.f);
                        }
                    }
                }
                if (this.aH >= 0 && this.var_a_bv_b != null && this.var_byte_e == 0) {
                    aq_0.b(q_02, this.var_a_bv_b.a[this.aH].gk, this.var_int_p + this.var_a_bv_b.a[this.aH].gi, this.var_int_q + this.var_a_bv_b.a[this.aH].gj - this.ul, 0, 3);
                    if (ai_0.jW % 2 == 0) {
                        ++this.aH;
                        if (this.aH >= this.var_a_bv_b.a.length) {
                            this.aH = 0;
                        }
                    }
                }
            }
        }
    }

    public final void d(q_0 q_02) {
        if (!c_0.var_boolean_H && !this.gg && this.boolean_b() && this.var_int_w != 15 && this.var_a_o_0_a != null) {
            if (this.var_a_o_0_a.cU == 3) {
                if (c_0.a_c_0_a().var_a_bv_0_a != null && c_0.a_c_0_a().var_a_bv_0_a.equals(this)) {
                    bP.n.a(q_02, this.var_a_o_0_a.r, this.var_int_p, this.var_int_q - this.var_int_P - bP.k.z() - 5, 2, bP.o);
                } else {
                    bP.n.a(q_02, this.var_a_o_0_a.r, this.var_int_p, this.var_int_q - this.var_int_P - 3 - bP.k.z(), 2, bP.o);
                }
                this.ul = 60;
            } else if (this.var_a_o_0_a.cU != 4) {
                if (this.var_a_o_0_a.cU != 50 && this.var_a_o_0_a.cU != 51) {
                    if (this.var_a_o_0_a.cU == 6) {
                        if (c_0.a_c_0_a().var_a_bv_0_a != null && c_0.a_c_0_a().var_a_bv_0_a.equals(this)) {
                            bP.n.a(q_02, this.var_a_o_0_a.r, this.var_int_p, this.var_int_q - this.var_int_P - bP.k.z() - 16, 2, bP.o);
                            return;
                        }
                        bP.n.a(q_02, this.var_a_o_0_a.r, this.var_int_p, this.var_int_q - this.var_int_P - 8 - bP.k.z(), 2, bP.o);
                        return;
                    }
                    if (ba.pU != 51) {
                        int n2 = 15;
                        if (this.var_a_o_0_a.cU == 47) {
                            n2 = 47;
                        }
                        if (c_0.a_c_0_a().var_a_bv_0_a != null && c_0.a_c_0_a().var_a_bv_0_a.equals(this)) {
                            if (ba.pU != 113) {
                                int n3 = 0;
                                int n4 = 0;
                                if (c_0.a_c_0_a().var_a_bv_0_a.var_a_o_0_a.cU == 28 || c_0.a_c_0_a().var_a_bv_0_a.var_a_o_0_a.cU == 41) {
                                    n3 = 3;
                                    n4 = -12;
                                }
                                bP.n.a(q_02, this.var_a_o_0_a.r, this.var_int_p + n3, this.var_int_q - this.var_int_P - bP.k.z() - n2 + n4, 2, bP.o);
                            }
                        } else {
                            n2 = 8;
                            if (this.var_a_o_0_a.cU == 47) {
                                n2 = 40;
                            }
                            if (ba.pU != 113) {
                                int n5 = 0;
                                int n6 = 0;
                                if (this.var_a_o_0_a.cU == 28 || this.var_a_o_0_a.cU == 41) {
                                    n5 = 3;
                                    n6 = -12;
                                }
                                bP.n.a(q_02, this.var_a_o_0_a.r, this.var_int_p + n5, this.var_int_q - this.var_int_P - n2 - bP.k.z() + n6, 2, bP.o);
                            }
                        }
                    }
                    this.ul = 65;
                } else if (this.cp != null) {
                    int n7 = 0;
                    if (aq_0.a[this.cp[this.uk]] != null && aq_0.a[this.cp[this.uk]].V != null) {
                        n7 = q_0.b(aq_0.a[this.cp[this.uk]].V);
                    }
                    if (c_0.a_c_0_a().var_a_bv_0_a != null && c_0.a_c_0_a().var_a_bv_0_a.equals(this)) {
                        bP.n.a(q_02, this.var_a_o_0_a.r, this.var_int_p, this.var_int_q - this.var_int_P - bP.k.z() - n7, 2, bP.o);
                        return;
                    }
                    bP.n.a(q_02, this.var_a_o_0_a.r, this.var_int_p, this.var_int_q - this.var_int_P - 8 - bP.k.z() - n7 + 16, 2, bP.o);
                    return;
                }
            }
        }
    }

    public final void y() {
        this.var_int_w = 15;
        c_0.var_a_d_0_a = null;
    }
}

