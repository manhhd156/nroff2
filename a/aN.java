/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.O;
import a.aA;
import a.aE;
import a.aG;
import a.aX;
import a.aY;
import a.aZ;
import a.ai_0;
import a.am;
import a.at_0;
import a.aw_0;
import a.bP;
import a.ba;
import a.bj;
import a.bj_0;
import a.bl_0;
import a.d_0;
import a.q_0;
import a.x_0;
import main.GameMidlet;
import patch.ServerGameClock;

public final class aN
extends aG
implements aE {
    private bj g;
    private bj h;
    private bj i;
    private bj j;
    private bj k;
    private bj l;
    private bj m;
    private bj n;
    private bj o;
    private static boolean eI = false;
    private int oz;
    private int oA;
    private int oB;
    private boolean eJ = false;
    private boolean eK = false;
    private bl_0 P;
    private bl_0 Q;
    private bl_0 R;
    private bl_0 S;
    private bl_0 T;
    private int oC;
    private bl_0 U;
    private int oD;
    private int oE = 130;
    private int oF;
    private int oG = -1;
    private boolean eL = false;
    private int oH = 2;
    private int oI = 0;
    private int oJ = -40;
    private int oK = 1;

    static {
        int[] nArray = new int[5];
        nArray[1] = 8;
        nArray[2] = 2;
        nArray[3] = 6;
        nArray[4] = 9;
    }

    public final void al() {
        System.out.println("Res switch");
        aZ.a();
        this.g.fw = true;
        this.h.fw = false;
        if (ai_0.cj) {
            this.g.fw = false;
        }
        super.al();
    }

    public aN(byte by2) {
        byte by3 = (byte)(ServerGameClock.nowMillis() % 9L);
        ba.pX = by3;
        if (by3 == 5 || ba.pX == 6) {
            ba.pX = 4;
        }
        am.l(-1, -1);
        am.kZ = 100;
        am.la = 200;
        this.oB = ai_0.ka > 200 ? ai_0.kc - 80 : ai_0.kc - 65;
        this.oA = -50;
        this.oC = ai_0.kc - aG.nV - 5;
        if (ai_0.ka <= 160) {
            this.oC = 20;
        }
        this.o = new bj();
        this.o.ag(1);
        this.o.qz = 220;
        this.o.qA = aG.nV + 2;
        this.o.hv = "S\u1ed1 \u0111i\u1ec7n tho\u1ea1i";
        if (by2 == 1) {
            this.o.t("01234567890");
        }
        this.g = new bj();
        this.g.qz = 220;
        this.g.qA = aG.nV + 2;
        this.g.fw = true;
        this.g.hv = "H\u1ecd v\u00e0 t\u00ean";
        if (by2 == 1) {
            this.g.t("Nguy\u1ec5n V\u0103n A");
        }
        this.g.ag(0);
        this.h = new bj();
        this.h.ag(1);
        this.h.qz = 70;
        this.h.qA = aG.nV + 2;
        this.h.hv = "Ng\u00e0y sinh";
        if (by2 == 1) {
            this.h.t("01");
        }
        this.i = new bj();
        this.i.ag(1);
        this.i.qz = 70;
        this.i.qA = aG.nV + 2;
        this.i.hv = "Th\u00e1ng sinh";
        if (by2 == 1) {
            this.i.t("01");
        }
        this.j = new bj();
        this.j.ag(1);
        this.j.qz = 70;
        this.j.qA = aG.nV + 2;
        this.j.hv = "N\u0103m sinh";
        if (by2 == 1) {
            this.j.t("1980");
        }
        this.k = new bj();
        this.k.ag(0);
        this.k.qz = 220;
        this.k.qA = aG.nV + 2;
        this.k.hv = "\u0110\u1ecba ch\u1ec9 \u0111\u0103ng k\u00fd th\u01b0\u1eddng tr\u00fa";
        if (by2 == 1) {
            this.k.t("123 \u0111\u01b0\u1eddng s\u1ed1 1, Qu\u1eadn 1, TP.HCM");
        }
        this.l = new bj();
        this.l.ag(1);
        this.l.qz = 220;
        this.l.qA = aG.nV + 2;
        this.l.hv = "S\u1ed1 Ch\u1ee9ng minh nh\u00e2n d\u00e2n ho\u1eb7c s\u1ed1 h\u1ed9 chi\u1ebfu";
        if (by2 == 1) {
            this.l.t("123456789");
        }
        this.m = new bj();
        this.m.ag(0);
        this.m.qz = 220;
        this.m.qA = aG.nV + 2;
        this.m.hv = "Ng\u00e0y c\u1ea5p";
        if (by2 == 1) {
            this.m.t("01/01/1990");
        }
        this.n = new bj();
        this.n.ag(0);
        this.n.qz = 220;
        this.n.qA = aG.nV + 2;
        this.n.hv = "N\u01a1i c\u1ea5p";
        if (by2 == 1) {
            this.n.t("TP.HCM");
        }
        this.oC += 35;
        this.eJ = true;
        this.oz = 0;
        this.P = new bl_0(ai_0.jZ > 200 ? aA.bJ : aA.bK, ai_0.var_a_ai_0_b, 888393, null);
        new bl_0(aA.ct, this, 2001, null);
        this.R = new bl_0(aA.bL, this, 2002, null);
        this.T = new bl_0(aA.cv, this, 10021, null);
        this.M = this.S = new bl_0(aA.ci, this, 2003, null);
        if (ai_0.cj) {
            this.P.tH = ai_0.jZ / 2 - 100;
            this.S.tH = ai_0.jZ / 2 - aG.nW - 8;
            if (ai_0.ka >= 200) {
                this.P.tI = ai_0.ka / 2 - 40;
                this.S.tI = this.oE + 110;
            }
            this.T.tH = ai_0.jZ / 2 + 3;
            this.T.tI = this.oE + 110;
            this.R.tH = ai_0.jZ / 2 - 84;
            this.R.tI = this.S.tI;
        }
        this.oF = 170;
        by2 = (byte)-72;
        if (184 >= ai_0.jZ) {
            by2 = (byte)-104;
        }
        this.oD = ai_0.jZ / 2 - by2 / 2;
        this.oE = 5;
        this.g.qx = this.oD + 10;
        this.g.qy = this.oE + 20;
        this.U = new bl_0(aA.cs, this, 2008, null);
        this.U.tH = 260;
        this.U.tI = ai_0.ka - 60;
        this.Q = new bl_0("Tho\u00e1t", this, 1003, null);
        this.Q.tH = 260;
        this.Q.tI = ai_0.ka - 30;
        this.U.tH = ai_0.jZ / 2 - 80;
        this.Q.tH = ai_0.jZ / 2 + 10;
        this.Q.tI = this.U.tI = ai_0.ka - 25;
        this.N = this.U;
        this.M = this.Q;
    }

    public final void void_d() {
        this.g.eI();
        this.o.eI();
        this.h.eI();
        this.i.eI();
        this.j.eI();
        int n2 = 0;
        while (n2 < bj_0.as.size()) {
            ((bj_0)bj_0.as.elementAt(n2)).d();
            ++n2;
        }
        if (++am.kZ > ai_0.jZ * 3 + 100) {
            am.kZ = 100;
        }
        if (d_0.var_a_d_0_b == null) {
            if (this.oB != this.oA) {
                this.oA += this.oB - this.oA >> 1;
            }
            if (this.oI >= 0) {
                this.oJ += this.oK * this.oI;
                this.oI += this.oK * this.oH;
                if (this.oI <= 0) {
                    this.oK = -this.oK;
                }
                if (this.oJ > 0) {
                    this.oK = -this.oK;
                    this.oI -= 2 * this.oH;
                }
            }
            if (this.oG >= 0 && ai_0.jW % 100 == 0) {
                ++this.oG;
                if (this.oG >= aA.O.length) {
                    this.oG = 0;
                }
                if (ai_0.var_a_ak_0_a == ai_0.var_a_ah_0_a && ai_0.var_a_ah_0_a.eE) {
                    ai_0.var_a_ah_0_a.k(aA.O[this.oG]);
                }
            }
            if (ai_0.cj) {
                if (this.eK) {
                    this.N = this.R;
                    this.M = this.T;
                } else {
                    this.N = this.U;
                    this.M = this.Q;
                }
            } else if (this.eK) {
                this.N = this.R;
                this.M = this.T;
            } else {
                this.N = this.U;
                this.M = this.Q;
            }
        }
    }

    public final void j(int n2) {
        if (this.g.fw) {
            this.g.i(n2);
        } else if (this.h.fw) {
            this.h.i(n2);
        }
        super.j(n2);
    }

    public final void a(q_0 q_02) {
        ai_0.aq(q_02);
        if (d_0.var_a_d_0_b == null && d_0.var_a_d_0_c == null) {
            if (ai_0.var_a_ak_0_a == null) {
                this.oD = ai_0.kb - 120;
                this.oE = (ai_0.ka - 110) / 2;
                at_0.a(q_02, this.oD, this.oE, 240, 110, -1, true);
                this.g.qx = this.oD + 10;
                this.g.qy = this.oE + 15;
                this.o.qx = this.g.qx;
                this.o.qy = this.g.qy + 30;
                this.h.qx = this.oD + 10;
                this.h.qy = this.o.qy + 30;
                this.i.qx = this.h.qx + 75;
                this.i.qy = this.h.qy;
                this.j.qx = this.i.qx + 75;
                this.j.qy = this.i.qy;
                bP.i.a(q_02, "C\u1eadp nh\u1eadt th\u00f4ng tin", ai_0.kb, this.oE + 2, 2);
                this.g.aE(q_02);
                this.o.aE(q_02);
                this.h.aE(q_02);
                this.i.aE(q_02);
                this.j.aE(q_02);
            }
            ai_0.am(q_02);
            String string = "2.4.3";
            q_02.p(ai_0.kd);
            q_02.e(ai_0.jZ - 40, 4, 36, 11);
            bP.o.a(q_02, string, ai_0.jZ - 22, 4, 2);
            q_02.a(ai_0.aw, 10, 10, 0);
            super.a(q_02);
        }
    }

    public final void ak() {
        if (!ai_0.cj) {
            this.O = this.g.fw ? this.g.Y : this.h.Y;
        }
        if (ai_0.var_boolean_arr_d[2]) {
            --this.oz;
            if (this.oz < 0) {
                this.oz = 1;
            }
        } else if (ai_0.var_boolean_arr_d[8]) {
            ++this.oz;
            if (this.oz > 1) {
                this.oz = 1;
            }
        }
        if (ai_0.var_boolean_arr_d[2] || ai_0.var_boolean_arr_d[8]) {
            ai_0.cw();
            if (this.oz == 1) {
                this.g.fw = false;
                this.h.fw = true;
            } else if (this.oz == 0) {
                this.g.fw = true;
                this.h.fw = false;
            } else {
                this.g.fw = false;
                this.h.fw = false;
            }
        }
        if (ai_0.cj) {
            if (this.eK) {
                this.N = this.R;
                this.M = this.T;
            } else {
                this.N = this.U;
                this.M = this.Q;
            }
        } else if (this.eK) {
            this.N = this.R;
            this.M = this.T;
        } else {
            this.N = this.U;
            this.M = this.Q;
        }
        if (ai_0.co) {
            if (ai_0.a(this.g.qx, this.g.qy, this.g.qz, this.g.qA)) {
                this.oz = 0;
            } else if (ai_0.a(this.h.qx, this.h.qy, this.h.qz, this.h.qA)) {
                this.oz = 1;
            }
        }
        super.ak();
        ai_0.cw();
    }

    public final void a(int n2, Object object) {
        switch (n2) {
            case 1000: {
                try {
                    GameMidlet.var_main_GameMidlet_a.platformRequest((String)object);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                ai_0.cy();
                return;
            }
            case 1001: {
                ai_0.cy();
                this.eK = false;
                return;
            }
            case 1002: {
                return;
            }
            case 1003: {
                ai_0.var_a_aX_a.al();
                aw_0.a().dG();
                return;
            }
            case 1004: {
                aX.dJ();
                ai_0.var_a_aX_a.al();
                return;
            }
            case 1005: {
                try {
                    GameMidlet.var_main_GameMidlet_a.platformRequest("http://ngocrongonline.com");
                    return;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return;
                }
            }
            case 2000: {
                return;
            }
            case 2001: {
                if (this.eJ) {
                    this.eJ = false;
                    return;
                }
                this.eJ = true;
                return;
            }
            case 2002: {
                aN aN2 = this;
                if (this.g.d().equals("")) {
                    ai_0.f(aA.bh);
                    break;
                }
                this.g.d().toCharArray();
                if (this.h.d().equals("")) {
                    ai_0.f(aA.bi);
                    break;
                }
                if (this.g.d().length() >= 5) {
                    boolean bl2;
                    String string = null;
                    if (aA.var_byte_au == 2) {
                        if (this.g.d().indexOf("@") == -1 || this.g.d().indexOf(".") == -1) {
                            string = aA.bl;
                        }
                        bl2 = false;
                    } else {
                        try {
                            Long.parseLong(aN2.g.d());
                            if (aN2.g.d().length() < 8 || aN2.g.d().length() > 12 || !aN2.g.d().startsWith("0") && !aN2.g.d().startsWith("84")) {
                                string = aA.bk;
                            }
                            bl2 = true;
                        }
                        catch (Exception exception) {
                            if (this.g.d().indexOf("@") == -1 || this.g.d().indexOf(".") == -1) {
                                string = aA.bl;
                            }
                            bl2 = false;
                        }
                    }
                    if (string != null) {
                        ai_0.f(string);
                    } else {
                        ai_0.var_a_ah_0_a.a(String.valueOf(aA.bu) + (bl2 ? String.valueOf(aA.bv) + ": " : String.valueOf(aA.bw) + ": ") + this.g.d() + "\n" + aA.bq + ": " + this.h.d(), new bl_0(aA.cu, this, 4000, null), null, new bl_0(aA.co, ai_0.var_a_ai_0_b, 8882, null));
                    }
                    ai_0.var_a_ak_0_a = ai_0.var_a_ah_0_a;
                    return;
                }
                ai_0.f(aA.bj);
                break;
            }
            case 2003: {
                object = new O("vMenu Login");
                object.equals(new bl_0(aA.bm, this, 2004, null));
                ((O)object).b(new bl_0(aA.bn, this, 1004, null));
                ((O)object).b(new bl_0(aA.bp, this, 1003, null));
                ((O)object).b(new bl_0(aA.bU, this, 1005, null));
                if (x_0.int_a("lowGraphic") == 1) {
                    ((O)object).b(new bl_0(aA.cV, this, 10041, null));
                } else {
                    ((O)object).b(new bl_0(aA.cW, this, 10042, null));
                }
                ((O)object).b(new bl_0(aA.cp, ai_0.var_a_ai_0_b, 8885, null));
                ai_0.var_a_aD_a.a((O)object);
                return;
            }
            case 2004: {
                ai_0.cy();
                ai_0.f(aA.gE);
                this.eK = true;
                this.h.fw = false;
                this.g.fw = true;
                return;
            }
            case 2008: {
                if (this.h.d().equals("") || this.i.d().equals("") || this.j.d().equals("") || this.o.d().equals("") || this.g.d().equals("")) {
                    ai_0.f("Vui l\u00f2ng \u0111i\u1ec1n \u0111\u1ea7y \u0111\u1ee7 th\u00f4ng tin");
                    return;
                }
                ai_0.f(aA.bO);
                aY.a().a(this.h.d(), this.i.d(), this.j.d(), "", "", "", "", this.o.d(), this.g.d());
            }
            default: {
                break;
            }
            case 10021: {
                this.eK = false;
                this.h.fw = false;
                this.g.fw = true;
                this.M = this.S;
                return;
            }
            case 10041: {
                return;
            }
            case 10042: {
                return;
            }
        }
    }
}

