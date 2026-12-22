/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.O;
import a.a.ah;
import a.a.o_0;
import a.a.r_0;
import a.aA;
import a.aE;
import a.aG;
import a.aX;
import a.aY;
import a.aZ;
import a.af;
import a.ai_0;
import a.am;
import a.at_0;
import a.bP;
import a.ba;
import a.bc_0;
import a.bj;
import a.bj_0;
import a.bl_0;
import a.d_0;
import a.q_0;
import a.x_0;
import a.y_0;
import javax.microedition.lcdui.Image;
import main.GameMidlet;
import patch.ServerGameClock;

/*
 * Renamed from a.au
 */
public final class au_0
extends aG
implements aE {
    public bj e;
    public bj f;
    public static boolean el = false;
    private int nb;
    private int nc;
    private int nd;
    private int ne;
    private boolean em = false;
    private boolean en = false;
    private bl_0 B;
    private bl_0 C;
    private bl_0 D;
    private bl_0 E;
    private bl_0 F;
    private bl_0 G;
    public static boolean eo;
    public static boolean ep;
    public static boolean eq;
    public static boolean er;
    public static boolean es;
    public static String am;
    public static Image bx;
    public static short K;
    public static long ar;
    public static long as;
    private int nf;
    private bl_0 H;
    private int ng;
    private int nh = ai_0.kc - 30;
    private int ni;
    private int nj = -1;
    public boolean et = false;
    private int nk = 2;
    private int nl = 0;
    private int nm = -40;
    private int nn = 1;
    private bl_0 I;

    static {
        int[] nArray = new int[5];
        nArray[1] = 8;
        nArray[2] = 2;
        nArray[3] = 6;
        nArray[4] = 9;
    }

    public final void al() {
        aZ.a();
        ah.iN();
        this.e.fw = true;
        this.f.fw = false;
        if (ai_0.cj) {
            this.e.fw = false;
        }
        ai_0.x(0);
        this.M = new bl_0(aA.cA, this, 101, null);
        super.al();
    }

    public au_0() {
        int n2;
        byte by2 = (byte)(ServerGameClock.nowMillis() % 9L);
        ba.pX = by2;
        if (by2 == 5 || ba.pX == 6) {
            ba.pX = 4;
        }
        a.am.l(-1, -1);
        a.am.kZ = 100;
        a.am.la = 200;
        this.ne = ai_0.ka > 200 ? ai_0.kc - 80 : ai_0.kc - 65;
        this.nd = -50;
        this.nc = n2 = ai_0.jZ >= 200 ? 160 : 140;
        this.nf = ai_0.kc - aG.nV - 5;
        if (ai_0.ka <= 160) {
            this.nf = 20;
        }
        this.e = new bj();
        this.e.qy = ai_0.kc - aG.nV - 9;
        this.e.qz = this.nc;
        this.e.qA = aG.nV + 2;
        this.e.fw = true;
        this.e.ag(0);
        this.e.hv = String.valueOf(aA.var_byte_au == 2 ? "" : String.valueOf(aA.bv) + "/") + aA.bw;
        this.f = new bj();
        this.f.qy = ai_0.kc - 4;
        this.f.ag(2);
        this.f.qz = this.nc;
        this.f.qA = aG.nV + 2;
        this.nf += 35;
        this.em = true;
        n2 = x_0.int_a(x_0.P);
        if (n2 == 1) {
            this.em = true;
        } else if (n2 == 2) {
            this.em = false;
        }
        this.e.t(x_0.b(x_0.N));
        this.f.t(x_0.b(x_0.O));
        this.e.t(null);
        this.f.t(null);
        if (this.I == null) {
            this.I = new bl_0("G\u1ecdi hotline", this, 13, null);
            this.I.tH = ai_0.jZ - 75;
            this.I.tI = af.jK == 1 && !ai_0.cj ? ai_0.ka - 20 : 8;
        }
        this.nb = 0;
        this.B = new bl_0(ai_0.jZ > 200 ? aA.bJ : aA.bK, ai_0.var_a_ai_0_b, 888393, null);
        new bl_0(aA.ct, this, 2001, null);
        this.D = new bl_0(aA.bL, this, 2002, null);
        this.F = new bl_0(aA.cv, this, 10021, null);
        this.G = new bl_0(aA.cA, this, 101, null);
        this.M = this.E = new bl_0(aA.ci, this, 2003, null);
        if (ai_0.cj) {
            this.B.tH = ai_0.jZ / 2 + 8;
            this.E.tH = ai_0.jZ / 2 - aG.nW - 8;
            if (ai_0.ka >= 200) {
                this.B.tI = this.nh + 110;
                this.E.tI = this.nh + 110;
            }
            this.F.tH = ai_0.jZ / 2 + 3;
            this.F.tI = this.nh + 110;
            this.D.tH = ai_0.jZ / 2 - 84;
            this.D.tI = this.E.tI;
            this.G.tH = 2;
            this.G.tI = ai_0.ka - aG.nX;
        }
        this.ni = 170;
        int n3 = 184;
        if (184 >= ai_0.jZ) {
            n3 = 152;
        }
        this.ng = ai_0.jZ / 2 - n3 / 2;
        this.nh = ai_0.kc - 30;
        this.e.qx = this.ng + 10;
        this.e.qy = this.nh + 20;
        this.H = new bl_0(aA.cs, this, 2008, null);
        this.H.tH = ai_0.jZ / 2 - 84;
        this.H.tI = this.B.tI;
        this.C = new bl_0(aA.bp, this, 1003, null);
        this.C.tH = ai_0.jZ / 2 + 3;
        this.C.tI = this.B.tI;
        this.N = this.H;
        this.M = this.C;
    }

    public final void df() {
        if (r_0.a().au()) {
            o_0.fJ();
        } else {
            bc_0.a().al();
        }
    }

    public final void dg() {
        if (this.em) {
            x_0.b(x_0.P, 1);
            x_0.a(x_0.N, this.e.d().toLowerCase().trim());
            x_0.a(x_0.O, this.f.d().toLowerCase().trim());
        } else {
            x_0.b(x_0.P, 2);
            x_0.a(x_0.N, "");
            x_0.a(x_0.O, "");
        }
    }

    public final void void_d() {
        if (K > 0) {
            ai_0.cz();
            as = ServerGameClock.nowMillis();
            if (as - ar >= 1000L) {
                if ((K = (short)(K - 1)) == 0) {
                    ai_0.var_a_au_0_a.df();
                }
                ar = as;
            }
        }
        if (this.et && !this.en) {
            this.e.hv = String.valueOf(aA.var_byte_au == 2 ? "" : String.valueOf(aA.bv) + "/") + aA.bw;
            this.f.hv = aA.bq;
            this.e.fB = false;
            this.f.fB = false;
            this.e.eI();
            this.f.eI();
        } else {
            this.e.hv = String.valueOf(aA.var_byte_au == 2 ? "" : String.valueOf(aA.bv) + "/") + aA.bw;
            this.f.hv = aA.bq;
            this.e.eI();
            this.f.eI();
        }
        int n2 = 0;
        while (n2 < bj_0.as.size()) {
            ((bj_0)bj_0.as.elementAt(n2)).d();
            ++n2;
        }
        if (!(!eo || ep || es || eq || er)) {
            eo = false;
            System.gc();
            aY.a().em();
        }
        if (++a.am.kZ > ai_0.jZ * 3 + 100) {
            a.am.kZ = 100;
        }
        if (d_0.var_a_d_0_b == null) {
            if (this.ne != this.nd) {
                this.nd += this.ne - this.nd >> 1;
            }
            if (this.nl >= 0) {
                this.nm += this.nn * this.nl;
                this.nl += this.nn * this.nk;
                if (this.nl <= 0) {
                    this.nn = -this.nn;
                }
                if (this.nm > 0) {
                    this.nn = -this.nn;
                    this.nl -= 2 * this.nk;
                }
            }
            if (this.nj >= 0 && ai_0.jW % 100 == 0) {
                ++this.nj;
                if (this.nj >= aA.O.length) {
                    this.nj = 0;
                }
                if (ai_0.var_a_ak_0_a == ai_0.var_a_ah_0_a && ai_0.var_a_ah_0_a.eE) {
                    ai_0.var_a_ah_0_a.k(aA.O[this.nj]);
                }
            }
            if (this.et && !this.en) {
                this.e.fB = false;
                this.f.fB = false;
                this.e.eI();
                this.f.eI();
            } else {
                this.e.hv = String.valueOf(aA.var_byte_au == 2 ? "" : String.valueOf(aA.bv) + "/") + aA.bw;
                this.f.hv = aA.bq;
                this.e.eI();
                this.f.eI();
            }
            if (ai_0.cj) {
                if (this.en) {
                    this.N = this.D;
                    this.M = this.F;
                } else {
                    this.N = this.H;
                    this.M = this.C;
                }
                if (this.G != null && this.G.Z()) {
                    this.G.eY();
                    return;
                }
            } else {
                if (this.en) {
                    this.N = this.D;
                    this.M = this.F;
                    return;
                }
                this.N = this.H;
                this.M = this.C;
            }
        }
    }

    public final void j(int n2) {
        if (this.e.fw) {
            this.e.i(n2);
        } else if (this.f.fw) {
            this.f.i(n2);
        }
        super.j(n2);
    }

    public final void a(q_0 q_02) {
        ai_0.aq(q_02);
        int n2 = this.e.qy - 50;
        if (ai_0.ka <= 220) {
            n2 += 5;
        }
        bP.s.a(q_02, "v2.4.3", ai_0.jZ - 2, 17, 1, bP.o);
        if (af.jK == 1 && !ai_0.cj) {
            bP.s.a(q_02, aX.hl, ai_0.jZ - 2, ai_0.ka - 15, 1, bP.o);
        } else {
            bP.s.a(q_02, aX.hl, ai_0.jZ - 2, 2, 1, bP.o);
        }
        if (ai_0.var_a_ak_0_a == null) {
            int n3 = ai_0.jZ >= 200 ? 180 : 160;
            at_0.a(q_02, this.ng, this.nh - 10, n3, 105, -1, true);
            if (ai_0.ka > 160 && bx != null) {
                q_02.a(bx, ai_0.kb, n2, 3);
            }
            int n4 = 184;
            if (184 >= ai_0.jZ) {
                n4 = 152;
            }
            this.ng = ai_0.jZ / 2 - n4 / 2;
            this.e.qx = this.ng + 10;
            this.e.qy = this.nh + 20;
            this.f.qx = this.ng + 10;
            this.f.qy = this.nh + 55;
            this.e.aE(q_02);
            this.f.aE(q_02);
            if (ai_0.jZ < 176) {
                bP.g.a(q_02, String.valueOf(aA.bx) + ":", this.e.qx - 35, this.e.qy + 7, 0);
                bP.g.a(q_02, String.valueOf(aA.by) + ":", this.f.qx - 35, this.f.qy + 7, 0);
                bP.g.a(q_02, String.valueOf(aA.bV) + ": " + am, ai_0.jZ / 2, this.f.qy + 32, 2);
            }
        }
        super.a(q_02);
        this.G.aL(q_02);
    }

    public final void ak() {
        if (ai_0.cj && this.I != null && this.I.Z()) {
            this.I.eY();
        }
        if (!el) {
            if (!ai_0.cj) {
                this.O = this.e.fw ? this.e.Y : this.f.Y;
            }
            if (ai_0.var_boolean_arr_d[2]) {
                --this.nb;
                if (this.nb < 0) {
                    this.nb = 1;
                }
            } else if (ai_0.var_boolean_arr_d[8]) {
                ++this.nb;
                if (this.nb > 1) {
                    this.nb = 1;
                }
            }
            if (ai_0.var_boolean_arr_d[2] || ai_0.var_boolean_arr_d[8]) {
                ai_0.cw();
                if (!this.et || this.en) {
                    if (this.nb == 1) {
                        this.e.fw = false;
                        this.f.fw = true;
                    } else if (this.nb == 0) {
                        this.e.fw = true;
                        this.f.fw = false;
                    } else {
                        this.e.fw = false;
                        this.f.fw = false;
                    }
                }
            }
            if (ai_0.cj) {
                if (this.en) {
                    this.N = this.D;
                    this.M = this.F;
                } else {
                    this.N = this.H;
                    this.M = this.C;
                }
            } else if (this.en) {
                this.N = this.D;
                this.M = this.F;
            } else {
                this.N = this.H;
                this.M = this.C;
            }
            if (ai_0.co && (!this.et || this.en)) {
                if (ai_0.a(this.e.qx, this.e.qy, this.e.qz, this.e.qA)) {
                    this.nb = 0;
                } else if (ai_0.a(this.f.qx, this.f.qy, this.f.qz, this.f.qA)) {
                    this.nb = 1;
                }
            }
            super.ak();
            ai_0.cw();
        }
    }

    public final void a(int n2, Object object) {
        switch (n2) {
            case 13: {
                switch (af.jK) {
                    case 1: {
                        af.cq();
                        return;
                    }
                    default: {
                        return;
                    }
                    case 3: 
                    case 5: {
                        return;
                    }
                    case 6: 
                }
                return;
            }
            case 101: {
                ai_0.var_a_aX_a.al();
                return;
            }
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
                this.en = false;
                return;
            }
            case 1002: {
                ai_0.cz();
                String string = x_0.b("userAo" + aX.pw);
                if (string != null && !string.equals("")) {
                    ai_0.var_a_au_0_a.et = true;
                    ai_0.cs();
                    aY.a().dX();
                    aY.a().a(string, "", "2.4.3", (byte)1);
                    return;
                }
                aY.a().r("");
                return;
            }
            case 1003: {
                ai_0.f(aA.bz);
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
                if (this.em) {
                    this.em = false;
                    return;
                }
                this.em = true;
                return;
            }
            case 2002: {
                au_0 au_02 = this;
                if (this.e.d().equals("")) {
                    ai_0.f(aA.bh);
                    break;
                }
                this.e.d().toCharArray();
                if (this.f.d().equals("")) {
                    ai_0.f(aA.bi);
                    break;
                }
                if (this.e.d().length() >= 5) {
                    boolean bl2;
                    object = null;
                    if (aA.var_byte_au == 2) {
                        if (this.e.d().indexOf("@") == -1 || this.e.d().indexOf(".") == -1) {
                            object = aA.bl;
                        }
                        bl2 = false;
                    } else {
                        try {
                            Long.parseLong(au_02.e.d());
                            if (au_02.e.d().length() < 8 || au_02.e.d().length() > 12 || !au_02.e.d().startsWith("0") && !au_02.e.d().startsWith("84")) {
                                object = aA.bk;
                            }
                            bl2 = true;
                        }
                        catch (Exception exception) {
                            if (this.e.d().indexOf("@") == -1 || this.e.d().indexOf(".") == -1) {
                                object = aA.bl;
                            }
                            bl2 = false;
                        }
                    }
                    if (object != null) {
                        ai_0.f((String)object);
                    } else {
                        ai_0.var_a_ah_0_a.a(String.valueOf(aA.bu) + (bl2 ? String.valueOf(aA.bv) + ": " : String.valueOf(aA.bw) + ": ") + this.e.d() + "\n" + aA.bq + ": " + this.f.d(), new bl_0(aA.cu, this, 4000, null), null, new bl_0(aA.co, ai_0.var_a_ai_0_b, 8882, null));
                    }
                    ai_0.var_a_ak_0_a = ai_0.var_a_ah_0_a;
                    return;
                }
                ai_0.f(aA.bj);
                break;
            }
            case 2003: {
                O o = new O("vMenu Login");
                o.b(new bl_0(aA.bm, this, 2004, null));
                if (!this.et) {
                    o.b(new bl_0(aA.bn, this, 1004, null));
                }
                o.b(new bl_0(aA.bp, this, 1003, null));
                o.b(new bl_0(aA.bU, this, 1005, null));
                if (x_0.int_a("lowGraphic") == 1) {
                    o.b(new bl_0(aA.cV, this, 10041, null));
                } else {
                    o.b(new bl_0(aA.cW, this, 10042, null));
                }
                o.b(new bl_0(aA.cp, ai_0.var_a_ai_0_b, 8885, null));
                ai_0.var_a_aD_a.a(o);
                return;
            }
            case 2004: {
                this.di();
                return;
            }
            case 2008: {
                x_0.a(x_0.N, this.e.d().trim());
                x_0.a(x_0.O, this.f.d().trim());
                if (aX.fh) {
                    ai_0.var_a_aX_a.al();
                    return;
                }
                ai_0.var_a_aX_a.dS();
                return;
            }
            case 4000: {
                object = this.e.d();
                ai_0.g(aA.bP);
                ai_0.cs();
                ai_0.g(aA.aW);
                aY aY2 = aY.a();
                String string = this.f.d();
                String string2 = x_0.b(String.valueOf(x_0.M) + aX.pw);
                x_0.b("passAo");
                aY2.a((String)object, string, string2, "2.4.3");
                x_0.a("acc", (String)object);
                x_0.a(x_0.O, this.f.d());
                break;
            }
            case 10021: {
                this.dh();
                return;
            }
            case 10041: {
                x_0.b("lowGraphic", 0);
                ai_0.a(aA.dF, 8885, null);
                return;
            }
            case 10042: {
                x_0.b("lowGraphic", 1);
                ai_0.a(aA.dF, 8885, null);
                return;
            }
        }
    }

    private void dh() {
        if (this.et) {
            this.df();
        } else {
            this.en = false;
            this.f.fw = false;
            this.e.fw = true;
            this.M = this.E;
        }
    }

    public final void di() {
        ai_0.cy();
        ai_0.f(aA.gE);
        this.en = true;
        this.f.fw = false;
        this.e.fw = true;
    }

    public static void dj() {
        af.a();
        if (ai_0.var_a_au_0_a.et) {
            ai_0.b(aA.gD, new bl_0(aA.cn, ai_0.var_a_aa_0_a, 10019, null), new bl_0(aA.co, ai_0.var_a_aa_0_a, 10020, null));
        } else {
            y_0.bq = false;
            ai_0.cv();
        }
    }
}

