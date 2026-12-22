/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
package a;

import a.D;
import a.G;
import a.J;
import a.O;
import a.a.ah;
import a.aA;
import a.aD;
import a.aE;
import a.aG;
import a.aJ;
import a.aN;
import a.aU;
import a.aX;
import a.aY;
import a.aZ;
import a.aa_0;
import a.ab;
import a.ad_0;
import a.af;
import a.ah_0;
import a.ak_0;
import a.am;
import a.aq;
import a.aq_0;
import a.as_0;
import a.at_0;
import a.au_0;
import a.aw_0;
import a.bN;
import a.bP;
import a.ba;
import a.bb_0;
import a.bc_0;
import a.bd_0;
import a.bh_0;
import a.bj_0;
import a.bk_0;
import a.bl_0;
import a.bp_0;
import a.bw_0;
import a.c_0;
import a.d_0;
import a.g_0;
import a.h_0;
import a.l_0;
import a.p_0;
import a.q_0;
import a.u_0;
import a.w_0;
import a.x_0;
import a.y_0;
import java.util.Random;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;
import patch.BlackRoseFinisherSupport;
import patch.BlackRoseIntroSupport;
import patch.BookSystem;
import patch.EgoIntroTopMux;
import patch.GodWheel;
import patch.GokuUiCinematicBridge;
import patch.JoystickMenuTouchFix;
import patch.PcHotkeys;
import patch.WorldChatFix;

/*
 * Renamed from a.ai
 */
public final class ai_0
extends bN
implements aE {
    public static boolean cg = false;
    public static long var_long_P;
    public static boolean ch;
    public static volatile boolean ci;
    public static boolean cj;
    public static boolean ck;
    public static boolean cl;
    public static ai_0 var_a_ai_0_b;
    public static boolean[] var_boolean_arr_d;
    private static boolean[] var_boolean_arr_e;
    public static boolean[] var_boolean_arr_f;
    public static boolean cm;
    public static boolean cn;
    public static boolean co;
    public static boolean cp;
    public static boolean cq;
    public static int jQ;
    public static int jR;
    public static int jS;
    public static int jT;
    public static int jU;
    public static int jV;
    public static aJ[] var_a_aJ_arr_a;
    public static int jW;
    public static int jX;
    private static int jY;
    public static boolean cr;
    public static boolean cs;
    private static long var_long_Q;
    private static long R;
    public static int jZ;
    public static int ka;
    public static int kb;
    public static int kc;
    public static aG var_a_aG_a;
    public static aD var_a_aD_a;
    public static aa_0 var_a_aa_0_a;
    public static aa_0 var_a_aa_0_b;
    public static au_0 var_a_au_0_a;
    public static aN var_a_aN_a;
    public static ak_0 var_a_ak_0_a;
    public static ah_0 var_a_ah_0_a;
    public static bd_0 var_a_bd_0_a;
    public static Image[] c;
    public static int kd;
    private static int ke;
    public static int[] aA;
    public static int[] aB;
    private q_0 var_a_q_0_a = new q_0();
    public static Image[] var_javax_microedition_lcdui_Image_arr_d;
    public static Image[] var_javax_microedition_lcdui_Image_arr_e;
    public static aq var_a_aq_d;
    public static O M;
    private static O N;
    private static O O;
    public static O var_a_O_P;
    public static boolean ct;
    public static int kf;
    public static long S;
    private static int kg;
    private int kh;
    private static boolean cu;
    private static Image as;
    private static Image at;
    public static Image[] var_javax_microedition_lcdui_Image_arr_f;
    private static Image[] g;
    public static int[] aC;
    public static int[] aD;
    private static int ki;
    private static int kj;
    private static int kk;
    private static int kl;
    private static int[] aE;
    private static int[] aF;
    private static int[] aG;
    public static boolean cv;
    private static boolean cw;
    private static int km;
    public static int kn;
    public static int ko;
    private static int[] aH;
    public static int[] aI;
    private static int[] aJ;
    private static int kp;
    private static int[] aK;
    private static Image au;
    private static Image av;
    private static boolean cx;
    private static long T;
    public static int kq;
    public static Image aw;
    private static int kr;
    private static int ks;
    private long U = System.currentTimeMillis() + 1000L;
    private long V = System.currentTimeMillis() + 1000L;
    private static String ab;
    private static int kt;
    private static O var_a_O_Q;
    private int ku = 12;
    public static boolean cy;
    private int[] aL;
    private int[] aM;
    private int[] aN;
    private static int[] aO;
    private static Image[] h;
    private static Image ax;
    private static Image[][] var_javax_microedition_lcdui_Image_arr_arr_a;
    public static boolean cz;
    public static aX var_a_aX_a;
    public static y_0 var_a_y_0_a;
    public static a.ah var_a_ah_a;
    public static boolean cA;
    private boolean cB;
    private static long W;
    private static int kv;
    public static boolean joystickOwnedTouchPatch;
    public static boolean characterMenuTouchPatch;

    static {
        var_long_P = 0L;
        ch = true;
        cj = false;
        var_boolean_arr_d = new boolean[15];
        var_boolean_arr_e = new boolean[15];
        var_boolean_arr_f = new boolean[15];
        var_a_aJ_arr_a = new aJ[4];
        ke = 0;
        var_javax_microedition_lcdui_Image_arr_d = new Image[7];
        var_javax_microedition_lcdui_Image_arr_e = new Image[7];
        var_a_aq_d = new aq("");
        M = new O("");
        kf = -1;
        kg = -1;
        kn = -1;
        aH = new int[5];
        kp = 0;
        aK = new int[]{1, 4, 11};
        T = 0L;
        kr = 0;
        kt = jZ - 60;
        var_a_O_Q = new O("");
        cy = false;
        cz = true;
        kv = 15;
        new Object();
        (new int[1])[0] = -1;
        new O("vFlyText");
        var_javax_microedition_lcdui_Image_arr_f = new Image[3];
        g = new Image[3];
        new Random();
    }

    public ai_0() {
        int n2;
        int n3;
        jZ = this.x();
        ka = this.y();
        int n4 = x_0.int_a("lowGraphic");
        if (n4 != 0 && n4 != 1) {
            n4 = 1;
            x_0.b("lowGraphic", n4);
        }
        aa_0.ia = n4;
        cg = n4 == 1;
        a.aG.nV = bP.t.z() + 8;
        var_a_aD_a = new aD();
        var_a_aa_0_a = new aa_0();
        new O("vCurrPopup");
        kb = jZ / 2;
        kc = ka / 2;
        if (this.hasPointerEvents()) {
            cj = true;
            if (jZ >= 240) {
                ck = true;
            }
            if (jZ < 320) {
                cl = true;
            }
        }
        var_a_ah_0_a = new ah_0();
        if (ka <= 160) {
            bd_0.tg = 15;
            a.aG.nX = 17;
        }
        var_a_ai_0_b = this;
        System.gc();
        var_a_bd_0_a = new bd_0();
        if (!cg) {
            if (var_javax_microedition_lcdui_Image_arr_arr_a == null) {
                var_javax_microedition_lcdui_Image_arr_arr_a = new Image[2][5];
                n3 = 0;
                while (n3 < 2) {
                    n2 = 0;
                    while (n2 < 5) {
                        ai_0.var_javax_microedition_lcdui_Image_arr_arr_a[n3][n2] = af.b("/e/d" + n3 + n2 + ".png");
                        ++n2;
                    }
                    ++n3;
                }
            }
            this.aL = new int[2];
            this.aM = new int[2];
            this.aN = new int[2];
            this.aN[1] = -1;
            this.aN[0] = -1;
        }
        ai_0.cA();
        ax = af.b("/mainImage/myTexture2df.png");
        n3 = x_0.int_a(x_0.K);
        if (n3 != -1) {
            af.jK = n3;
        }
        if (af.jK == 7 && (x_0.b("fake") == null || x_0.b("fake") == "")) {
            ax = af.b("/mainImage/wait.png");
        }
        N = new O("vDebugUpdate");
        O = new O("vDeBugPait");
        var_a_O_P = new O("vDebugSesion");
        n2 = 0;
        while (n2 < 3) {
            String string = "/mainImage/myTexture2dbd" + n2 + ".png";
            ai_0.var_javax_microedition_lcdui_Image_arr_f[n2] = af.b(string);
            if (var_javax_microedition_lcdui_Image_arr_f[n2] == null) {
                System.out.println("LOAD FAIL: " + string);
            }
            ++n2;
        }
        q_0.a(var_javax_microedition_lcdui_Image_arr_f[0]);
        q_0.b(var_javax_microedition_lcdui_Image_arr_f[0]);
        q_0.a(var_javax_microedition_lcdui_Image_arr_f[1]);
        q_0.b(var_javax_microedition_lcdui_Image_arr_f[1]);
        am.dW = x_0.int_a("serverchat") != 1;
        c_0.var_boolean_am = x_0.int_a("isPaintAura") == 1;
        c_0.var_boolean_an = x_0.int_a("isPaintAura2") == 1;
        u_0.aw();
        aq_0.dw();
        at_0.dA();
        aa_0.id = 176;
        if (176 > jZ) {
            aa_0.id = jZ;
        }
        aw = af.b("/mainImage/18+.png");
        n2 = 0;
        while (n2 < 7) {
            ai_0.var_javax_microedition_lcdui_Image_arr_d[n2] = af.b("/effectdata/blue/" + n2 + ".png");
            ai_0.var_javax_microedition_lcdui_Image_arr_e[n2] = af.b("/effectdata/violet/" + n2 + ".png");
            ++n2;
        }
        var_a_aX_a = new aX();
        var_a_y_0_a = new y_0();
        var_a_au_0_a = new au_0();
        var_a_ah_a = new a.ah();
    }

    public static ai_0 a() {
        return var_a_ai_0_b;
    }

    public static void cs() {
        if (!aw_0.a().P()) {
            aw_0.a().c(GameMidlet.var_java_lang_String_a, GameMidlet.var_int_a);
        }
    }

    public static void ct() {
        if (!aw_0.b().P()) {
            u_0.c("IP2= " + GameMidlet.var_java_lang_String_b + " PORT 2= " + GameMidlet.var_int_b);
            aw_0.b().c(GameMidlet.var_java_lang_String_b, GameMidlet.var_int_b);
        }
    }

    public static void am(q_0 q_02) {
        q_02.e(-q_02.i(), -q_02.j());
        q_02.f(0, 0, jZ, ka);
    }

    public static void an(q_0 q_02) {
        q_02.e(-q_02.i(), -q_02.j());
        q_02.e(0, 0);
        q_02.f(0, 0, jZ, ka);
        q_02.e(-am.kZ, -am.la);
    }

    public final void cu() {
        block139: {
            int n2;
            block138: {
                block140: {
                    BookSystem.tickDurability();
                    if (kf == 1 && S < af.a()) {
                        S = af.a();
                        kf = -1;
                        c_0.var_boolean_H = false;
                        var_a_ak_0_a = null;
                        aU.dE();
                        af.j(true);
                    }
                    if (kf == 2 && S < af.a() && jW % 2 == 0 && var_a_aG_a != null) {
                        if (var_a_aG_a == am.a_am_a()) {
                            if (c_0.var_boolean_H) {
                                c_0.var_boolean_H = false;
                            }
                            if (aX.fe) {
                                aX.fe = false;
                            }
                        }
                        if (aq_0.ah.size() > 0) {
                            J j = (J)aq_0.ah.elementAt(0);
                            aY.a().S(j.fv);
                            aq_0.ah.o(0);
                        }
                        D.s.size();
                    }
                    if (af.a() > this.U) {
                        this.U += 1000L;
                        kr = 0;
                    }
                    ++kr;
                    if (M.size() > 0 && ab == null) {
                        ab = (String)M.elementAt(0);
                        kt = jZ - 60;
                        kg = -1;
                        M.o(0);
                    }
                    if (jW % 5 == 0) {
                        var_long_P = af.a();
                    }
                    if (af.a() > this.V) {
                        this.V += 1000L;
                        ks = 0;
                    }
                    ++ks;
                    N.aL();
                    long l2 = System.currentTimeMillis();
                    if (am.dS) {
                        u_0.ax();
                    }
                    if (l2 - var_long_Q >= 780L && !cr) {
                        var_long_Q = l2;
                        cr = true;
                    } else {
                        cr = false;
                    }
                    if (l2 - R >= 7800L && !cs) {
                        R = l2;
                        cs = true;
                    } else {
                        cs = false;
                    }
                    if (jX > 0) {
                        --jX;
                    }
                    if (++jW > 10000) {
                        if (System.currentTimeMillis() - T > 20000L && var_a_aG_a == var_a_au_0_a) {
                            GameMidlet.var_main_GameMidlet_a.a();
                        }
                        jW = 0;
                    }
                    if (var_a_aG_a == null) break block139;
                    if (d_0.var_a_d_0_c != null) {
                        d_0.var_a_d_0_c.d();
                        d_0.var_a_d_0_c.ak();
                    } else if (d_0.var_a_d_0_b != null) {
                        d_0.var_a_d_0_b.d();
                        d_0.var_a_d_0_b.ak();
                    } else if (var_a_ak_0_a != null) {
                        var_a_ak_0_a.co();
                    } else if (ai_0.var_a_aD_a.ew) {
                        var_a_aD_a.dn();
                        var_a_aD_a.dm();
                    } else if (ai_0.var_a_aa_0_a.br) {
                        var_a_aa_0_a.bK();
                        if (ai_0.b(ai_0.var_a_aa_0_a.hC, 0, ai_0.var_a_aa_0_a.hE, ai_0.var_a_aa_0_a.hF)) {
                            ct = false;
                        }
                        if (var_a_aa_0_b != null && ai_0.var_a_aa_0_b.br) {
                            var_a_aa_0_b.bK();
                            if (ai_0.b(ai_0.var_a_aa_0_b.hC, 0, ai_0.var_a_aa_0_b.hE, ai_0.var_a_aa_0_b.hF)) {
                                ct = true;
                            }
                        }
                        if (var_a_aa_0_b != null) {
                            if (ct) {
                                var_a_aa_0_b.bs();
                            } else {
                                var_a_aa_0_a.bs();
                            }
                        } else {
                            var_a_aa_0_a.bs();
                        }
                        if (ai_0.var_a_aa_0_a.var_a_bw_0_b != null && ai_0.var_a_aa_0_a.var_a_bw_0_b.fO) {
                            var_a_aa_0_a.br();
                        } else if (var_a_aa_0_b != null && ai_0.var_a_aa_0_b.var_a_bw_0_b != null && ai_0.var_a_aa_0_b.var_a_bw_0_b.fO) {
                            var_a_aa_0_b.br();
                        } else if (!(ai_0.b(ai_0.var_a_aa_0_a.hC, 0, ai_0.var_a_aa_0_a.hE, ai_0.var_a_aa_0_a.hF) && var_a_aa_0_b != null || var_a_aa_0_b == null)) {
                            if (var_a_aa_0_b != null && ai_0.var_a_aa_0_b.br && ai_0.b(ai_0.var_a_aa_0_b.hC, 0, ai_0.var_a_aa_0_b.hE, ai_0.var_a_aa_0_b.hF)) {
                                var_a_aa_0_b.bs();
                            }
                        } else {
                            var_a_aa_0_a.bs();
                        }
                        if (ai_0.b(ai_0.var_a_aa_0_a.hC + ai_0.var_a_aa_0_a.hE, 0, jZ - (ai_0.var_a_aa_0_a.hE << 1), ai_0.var_a_aa_0_a.hF) && co && ai_0.var_a_aa_0_a.bQ) {
                            var_a_aa_0_a.bJ();
                        }
                    }
                    if (!ci) {
                        var_a_aG_a.void_d();
                    }
                    if (!ai_0.var_a_aa_0_a.br && d_0.var_a_d_0_c == null) {
                        var_a_aG_a.ak();
                    }
                    if (c_0.a_c_0_a().var_a_q_a == null || var_a_aG_a != am.var_a_am_a) break block140;
                    n2 = c_0.a_c_0_a().var_a_q_a.u;
                    int n3 = c_0.a_c_0_a().var_a_q_a.dr;
                    as_0.ei = false;
                    as_0.na = 0;
                    as_0.mY = 0;
                    as_0.eh = true;
                    as_0.ek = true;
                    if (ai_0.var_a_aD_a.ew && n2 > 0) {
                        as_0.eh = false;
                    }
                    switch (n2) {
                        case 0: {
                            if (d_0.var_a_d_0_b == null && c_0.a_c_0_a().var_int_w != 14) {
                                if (n3 == 0 && ba.var_a_O_aj.size() != 0) {
                                    as_0.mW = ((bb_0)ba.var_a_O_aj.elementAt((int)0)).X - 100;
                                    as_0.mX = ((bb_0)ba.var_a_O_aj.elementAt((int)0)).Y + 40;
                                    as_0.ei = true;
                                }
                                if (n3 == 1) {
                                    as_0.A(0);
                                }
                                if (n3 == 2) {
                                    as_0.dd();
                                }
                                if (n3 == 3) {
                                    if (!ai_0.var_a_aa_0_a.br) {
                                        as_0.dd();
                                    } else if (ai_0.var_a_aa_0_a.hY == 0) {
                                        if (ai_0.var_a_aa_0_a.var_a_d_0_e == null) {
                                            as_0.mW = ai_0.var_a_aa_0_a.ig + ai_0.var_a_aa_0_a.ii / 2;
                                            as_0.mX = ai_0.var_a_aa_0_a.ih + 20;
                                        } else if (ai_0.var_a_aD_a.nN != 0) {
                                            as_0.mW = ai_0.var_a_aa_0_a.ig + 25;
                                            as_0.mX = ai_0.var_a_aa_0_a.ih + 60;
                                        }
                                    } else if (ai_0.var_a_aa_0_a.hY == 1) {
                                        as_0.mW = ai_0.var_a_aa_0_a.hZ + 10;
                                        as_0.mX = 65;
                                    }
                                }
                                if (n3 == 4) {
                                    if (ai_0.var_a_aa_0_a.br) {
                                        as_0.mW = ai_0.var_a_aa_0_a.var_a_bl_0_p.tH + 5;
                                        as_0.mX = ai_0.var_a_aa_0_a.var_a_bl_0_p.tI + 5;
                                    } else if (ai_0.var_a_aD_a.ew) {
                                        as_0.mW = jZ / 2;
                                        as_0.mX = ka - 20;
                                    } else {
                                        as_0.dd();
                                    }
                                }
                                if (n3 == 5) {
                                    as_0.dd();
                                }
                            } else {
                                as_0.mW = jZ / 2;
                                as_0.mX = ka - 15;
                            }
                            break block138;
                        }
                        case 1: {
                            if (d_0.var_a_d_0_b == null && c_0.a_c_0_a().var_int_w != 14) {
                                if (n3 == 0) {
                                    if (ba.T()) {
                                        as_0.A(0);
                                    } else {
                                        as_0.de();
                                    }
                                }
                                if (n3 == 1) {
                                    if (!ba.T()) {
                                        as_0.A(1);
                                    } else {
                                        as_0.dd();
                                    }
                                }
                            } else {
                                as_0.mW = jZ / 2;
                                as_0.mX = ka - 15;
                            }
                            break block138;
                        }
                        case 2: {
                            if (d_0.var_a_d_0_b != null || c_0.a_c_0_a().var_int_w == 14) {
                                as_0.mW = jZ / 2;
                                as_0.mX = ka - 15;
                            } else {
                                if (n3 == 0) {
                                    if (!ba.T()) {
                                        as_0.ee = true;
                                    }
                                    if (!ai_0.var_a_aa_0_a.br) {
                                        if (!as_0.ee) {
                                            as_0.mW = am.a_am_a().z.tH;
                                            as_0.mX = am.a_am_a().z.tI + 13;
                                            as_0.na = 1;
                                        } else {
                                            if (am.s() == ba.pU) {
                                                if (!as_0.N()) {
                                                    as_0.de();
                                                }
                                            } else {
                                                as_0.A(0);
                                            }
                                            if (as_0.ee) {
                                                as_0.ef = true;
                                            }
                                        }
                                    } else if (!as_0.ee) {
                                        if (ai_0.var_a_aa_0_a.hY == 0) {
                                            int n4 = ka > 300 ? 15 : 10;
                                            as_0.mW = ai_0.var_a_aa_0_a.ig + ai_0.var_a_aa_0_a.ii / 2;
                                            as_0.mX = ai_0.var_a_aa_0_a.ih + ai_0.var_a_aa_0_a.ij - n4;
                                        } else {
                                            as_0.mW = ai_0.var_a_aa_0_a.hZ + 10;
                                            as_0.mX = 65;
                                        }
                                    } else if (!as_0.ef) {
                                        as_0.mW = ai_0.var_a_aa_0_a.var_a_bl_0_p.tH + 5;
                                        as_0.mX = ai_0.var_a_aa_0_a.var_a_bl_0_p.tI + 5;
                                    } else {
                                        as_0.eh = false;
                                    }
                                    if (c_0.a_c_0_a().var_long_b <= 0L) {
                                        as_0.mW = am.mm + 5;
                                        as_0.mX = am.mn + 13;
                                        as_0.ei = false;
                                    }
                                }
                                if (n3 == 1) break;
                            }
                            break block138;
                        }
                        case 3: {
                            if (d_0.var_a_d_0_b == null && c_0.a_c_0_a().var_int_w != 14) {
                                if (n3 == 0) {
                                    if (!ai_0.var_a_aa_0_a.br) {
                                        if (!as_0.eg) {
                                            as_0.mW = am.a_am_a().z.tH;
                                            as_0.mX = am.a_am_a().z.tI + 13;
                                            as_0.na = 1;
                                        } else {
                                            if (am.s() == ba.pU) {
                                                if (!as_0.N()) {
                                                    as_0.de();
                                                }
                                            } else {
                                                as_0.A(0);
                                            }
                                            if (as_0.ee) {
                                                as_0.ef = true;
                                            }
                                        }
                                    } else if (!as_0.eg) {
                                        as_0.mW = ai_0.var_a_aa_0_a.ig + 10 + 108 - 18;
                                        as_0.mX = 65;
                                    } else if (!as_0.ef) {
                                        as_0.mW = ai_0.var_a_aa_0_a.var_a_bl_0_p.tH + 5;
                                        as_0.mX = ai_0.var_a_aa_0_a.var_a_bl_0_p.tI + 5;
                                    } else {
                                        as_0.eh = false;
                                    }
                                    if (c_0.a_c_0_a().var_long_b <= 0L) {
                                        as_0.mW = am.mm + 5;
                                        as_0.mX = am.mn + 13;
                                        as_0.ei = false;
                                    }
                                } else {
                                    as_0.eh = false;
                                    as_0.ek = false;
                                }
                            } else {
                                as_0.mW = jZ / 2;
                                as_0.mX = ka - 15;
                            }
                            break block138;
                        }
                        default: {
                            if (c_0.a_c_0_a().var_a_q_a.u == 9 && c_0.a_c_0_a().var_a_q_a.dr == 2) {
                                int n5 = 0;
                                while (n5 < at_0.ai.size()) {
                                    at_0 at_02 = (at_0)at_0.ai.elementAt(n5);
                                    if (at_02.pk <= 24) {
                                        as_0.mW = at_02.pj + at_02.ph / 2;
                                        as_0.mX = at_02.pk + 30;
                                        as_0.ei = true;
                                        as_0.eh = false;
                                        as_0.ek = true;
                                        break block138;
                                    }
                                    ++n5;
                                }
                            }
                            as_0.eh = false;
                            as_0.ek = false;
                            break block138;
                        }
                    }
                }
                as_0.eh = false;
                as_0.ek = false;
            }
            int n6 = n2 = as_0.na == 0 ? 2 : -2;
            if (!as_0.ed) {
                as_0.ej = false;
                if (++as_0.mZ == 50) {
                    as_0.mZ = 0;
                    as_0.ed = true;
                }
            } else {
                ++as_0.mZ;
                if (as_0.mY == 0) {
                    if (as_0.mZ == 2) {
                        as_0.mW += n2 * 2;
                        as_0.mX -= 4;
                        as_0.ej = true;
                    }
                    if (as_0.mZ == 4) {
                        as_0.mW -= n2 * 2;
                        as_0.mX += 4;
                        as_0.ed = false;
                        as_0.ej = false;
                        as_0.mZ = 0;
                    }
                    if (as_0.mZ > 4) {
                        as_0.ed = false;
                    }
                }
                if (as_0.mY == 1) {
                    if (as_0.mZ == 2) {
                        if (cj) {
                            am.a(a.aA.dB, as_0.mW, as_0.mX + 10, 0, 20, 7);
                        }
                        as_0.ej = true;
                        as_0.mW += n2 * 2;
                        as_0.mX -= 4;
                    }
                    if (as_0.mZ == 4) {
                        as_0.ej = false;
                        as_0.mW -= n2;
                        as_0.mX += 2;
                    }
                    if (as_0.mZ == 6) {
                        as_0.ej = true;
                        as_0.mW += n2;
                        as_0.mX -= 2;
                    }
                    if (as_0.mZ == 8) {
                        as_0.ej = false;
                        as_0.mW -= n2;
                        as_0.mX += 2;
                    }
                    if (as_0.mZ == 10) {
                        as_0.mW -= n2;
                        as_0.mX += 2;
                        as_0.ed = false;
                        as_0.mZ = 0;
                    }
                }
            }
            aZ.a();
        }
        System.currentTimeMillis();
        aU.dD();
        if (this.cB) {
            this.cB = false;
            ai_0.cv();
        }
        if (var_a_aG_a != null && var_a_aG_a instanceof am && (kt += kg << 1) - aa_0.var_javax_microedition_lcdui_Image_af.getWidth() <= 60) {
            kg = 0;
            ++this.kh;
            if (this.kh > 150) {
                this.kh = 0;
                ab = null;
            }
        }
        if (var_a_aG_a != null && var_a_aG_a.equals(am.a_am_a())) {
            if (am.var_a_R_a != null) {
                am.var_a_R_a.aP();
            }
            if (am.var_a_R_b != null) {
                am.var_a_R_b.aP();
            }
        }
        cq = false;
    }

    public static void cv() {
        try {
            c_0.var_boolean_H = false;
            c_0.var_boolean_F = false;
            aZ.a();
            ah.iN();
            au_0.el = false;
            ba.pY = 0;
            ba.pZ = 0;
            c_0.void_n();
            am.cO();
            am.cG();
            aU.dE();
            am.var_a_R_a.b.aI();
            am.var_a_R_b.b.aI();
            am.var_a_R_b.j = null;
            d_0.var_a_d_0_b = null;
            g_0.au = false;
            am.l(-1, -1);
            am.var_a_O_aa.aL();
            am.kZ = 100;
            ai_0.var_a_aa_0_a.hY = 0;
            ai_0.var_a_aa_0_a.im = cj ? -1 : 0;
            var_a_aa_0_a.aV();
            var_a_aa_0_b = null;
            am.dO = true;
            bh_0.am.aL();
            am.R.aL();
            am.S.aL();
            am.T.aL();
            ba.al.aL();
            G.t.aL();
            l_0.v.aL();
            D.r.aL();
            ai_0.var_a_aD_a.ew = false;
            ai_0.var_a_aa_0_a.br = false;
            ai_0.var_a_aa_0_a.var_a_O_y.aL();
            if (ai_0.var_a_aa_0_a.var_a_t_a != null) {
                ai_0.var_a_aa_0_a.var_a_t_a.aQ = false;
            }
            aw_0.a().dG();
            aw_0.b().dG();
        }
        catch (Exception exception) {}
        aX.fi = true;
        aX.pA = -1;
        aX.fh = true;
        if (aX.pw == -1) {
            var_a_y_0_a.al();
        } else {
            if (var_a_aX_a == null) {
                var_a_aX_a = new aX();
            }
            var_a_aX_a.al();
        }
    }

    private static void b(q_0 q_02, int n2, int n3, int n4, int n5, int n6, int n7) {
        q_02.p(n2);
        n2 = am.la;
        if (am.la > ka) {
            n2 = ka;
        }
        q_02.e(0, n4 - (n7 != 0 ? n2 >> n7 : 0), n5, n6 + (n7 != 0 ? n2 >> n7 : 0));
    }

    private static void d(q_0 q_02, int n2, int n3, int n4, int n5) {
        block22: {
            try {
                int n6;
                int n7 = n2 - 1;
                if (n7 == c.length - 1 && (am.a_am_a().dF || am.a_am_a().dT)) {
                    q_02.p(am.a_am_a().lQ);
                    q_02.e(0, 0, jZ, ka);
                    if (kn == 2 || kn == 4 || kn == 7) {
                        ai_0.ao(q_02);
                        ai_0.ap(q_02);
                    }
                    if (am.a_am_a().dT && !cg) {
                        w_0.n(q_02);
                    }
                    return;
                }
                if (c == null || c[n7] == null) break block22;
                if (aF[n7] != 0) {
                    ai_0.aF[n7] = aF[n7] + aG[n7];
                }
                int n8 = am.la;
                if (am.la > ka) {
                    n8 = ka;
                }
                if (aE[n7] != 0) {
                    n6 = -((am.kZ + aF[n7] >> aE[n7]) % aA[n7]);
                    while (n6 < am.kO) {
                        q_02.a(c[n7], n6, aH[n7] - (n3 > 0 ? n8 >> n3 : 0), 0);
                        n6 += aA[n7];
                    }
                } else {
                    n6 = 0;
                    while (n6 < am.kO) {
                        q_02.a(c[n7], n6, aH[n7] - (n3 > 0 ? n8 >> n3 : 0), 0);
                        n6 += aA[n7];
                    }
                }
                if (n4 != -1) {
                    if (n7 == kp - 1) {
                        ai_0.b(q_02, n4, 0, -(n8 >> n3), am.kO, aH[n7], n3);
                    } else {
                        ai_0.b(q_02, n4, 0, aH[n7 - 1] + aB[n7 - 1], am.kO, aH[n7] - (aH[n7 - 1] + aB[n7 - 1]), n3);
                    }
                }
                if (n5 != -1) {
                    if (n7 == 0) {
                        ai_0.b(q_02, n5, 0, aH[n7] + aB[n7], am.kO, am.kP - (aH[n7] + aB[n7]), n3);
                    } else {
                        ai_0.b(q_02, n5, 0, aH[n7] + aB[n7], am.kO, aH[n7 - 1] - (aH[n7] + aB[n7]) + 80, n3);
                    }
                }
                if (var_a_aG_a == am.var_a_am_a) {
                    if (n2 == 1 && kn == 11 && ba.pY == 0) {
                        q_02.a(at, -(am.kZ >> aE[0]) + 400, aH[0] + 30 - (n8 >> 2), bp_0.sb);
                    }
                    if (n2 == 1 && kn == 13) {
                        q_02.a(c[1], -(am.kZ >> aE[0]) + ba.pK * 24 / 4, aH[0] - (n8 >> 3) + 30, 0);
                        q_02.a(c[1], 0, 0, aA[1], aB[1], 2, -(am.kZ >> aE[0]) + ba.pK * 24 / 4 + aA[1], aH[0] - (n8 >> 3) + 30, 0);
                    }
                    if (n2 == 3 && ba.pU == 1) {
                        n6 = 0;
                        while (n6 < ba.pN / q_0.b(au)) {
                            q_02.a(au, -(am.kZ >> aE[2]) + 300, n6 * q_0.b(au) - (n8 >> 3), 0);
                            ++n6;
                        }
                    }
                }
                n6 = -(am.kZ + aF[n7] >> aE[n7]);
                l_0.d(q_02, n6, aH[n7] + aB[n7] - (n8 >> n3), n7);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    private static void ao(q_0 q_02) {
        if (as != null) {
            q_02.a(as, ki, kj, 0);
        }
        if (cv) {
            if (jW % 200 == 0) {
                cw = true;
            }
            if (cw) {
                if (++km == 10) {
                    km = 0;
                    cw = false;
                }
                if (km % 2 == 0) {
                    q_02.p(0xFFFFFF);
                    q_02.e(0, 0, jZ, ka);
                }
            }
        }
    }

    private static void ap(q_0 q_02) {
        if (at != null) {
            q_02.a(at, kk, kl, 0);
        }
    }

    public static void aq(q_0 q_02) {
        if (!cx) {
            q_02.p(0);
            q_02.e(0, 0, jZ, ka);
        }
        if (!c_0.var_boolean_H) {
            int n2 = am.kO;
            q_02.e(-q_02.i(), -q_02.j());
            q_02.p(0);
            q_02.e(0, 0, jZ, ka);
            try {
                if (cu && !cg) {
                    if (var_a_aG_a == am.a_am_a()) {
                        if (ba.pU != 172 && (ba.pU == 137 || ba.pU == 115 || ba.pU == 117 || ba.pU == 118 || ba.pU == 120 || ba.fl)) {
                            q_02.p(0);
                            q_02.e(0, 0, jZ, ka);
                            return;
                        }
                        if (ba.pU == 138) {
                            q_02.p(0x676767);
                            q_02.e(0, 0, jZ, ka);
                            return;
                        }
                    }
                    if (kn == 0) {
                        ai_0.d(q_02, 4, 6, aI[3], aJ[3]);
                        ai_0.d(q_02, 3, 4, -1, aJ[2]);
                        ai_0.d(q_02, 2, 3, -1, aJ[1]);
                        ai_0.d(q_02, 1, 2, -1, aJ[0]);
                        return;
                    }
                    if (kn == 1) {
                        ai_0.d(q_02, 4, 6, -1, -1);
                        ai_0.d(q_02, 3, 3, -1, -1);
                        ai_0.b(q_02, aI[2], 0, -(am.la >> 5), n2, aH[2], 5);
                        ai_0.b(q_02, aJ[2], 0, aH[2] + aB[2] - (am.la >> 3), n2, 70, 3);
                        ai_0.d(q_02, 2, 2, -1, -1);
                        ai_0.d(q_02, 1, 1, -1, aJ[0]);
                        return;
                    }
                    if (kn == 2) {
                        ai_0.d(q_02, 5, 10, aI[4], aJ[4]);
                        ai_0.d(q_02, 4, 8, -1, aI[2]);
                        ai_0.d(q_02, 3, 5, -1, aJ[2]);
                        ai_0.d(q_02, 2, 2, -1, aJ[1]);
                        ai_0.d(q_02, 1, 1, -1, aJ[0]);
                        return;
                    }
                    if (kn == 3) {
                        int n3 = am.la - (325 - am.kT);
                        q_02.e(0, -n3);
                        ai_0.b(q_02, !am.a_am_a().dF && !am.a_am_a().dT ? aI[2] : am.a_am_a().lQ, 0, n3 - (am.la >> 3), n2, aH[2] - n3 + (am.la >> 3) + 100, 2);
                        ai_0.d(q_02, 3, 2, -1, aJ[2]);
                        ai_0.d(q_02, 2, 0, -1, -1);
                        ai_0.d(q_02, 1, 0, -1, aJ[0]);
                        q_02.e(0, -q_02.j());
                        return;
                    }
                    if (kn == 4) {
                        ai_0.d(q_02, 4, 7, aI[3], -1);
                        ai_0.d(q_02, 3, 3, -1, q_0.fT > 1 ? aJ[2] : aI[1]);
                        ai_0.d(q_02, 2, 2, aI[1], aJ[1]);
                        ai_0.d(q_02, 1, 1, -1, aJ[0]);
                        return;
                    }
                    if (kn == 5) {
                        ai_0.d(q_02, 4, 15, aI[3], -1);
                        ai_0.ao(q_02);
                        q_02.e(100, 10);
                        ai_0.ao(q_02);
                        q_02.e(-100, -10);
                        ai_0.ap(q_02);
                        ai_0.d(q_02, 3, 10, -1, -1);
                        ai_0.d(q_02, 2, 6, -1, -1);
                        ai_0.d(q_02, 1, 4, -1, -1);
                        q_02.e(0, 27);
                        ai_0.d(q_02, 1, 2, -1, -1);
                        q_02.e(0, 20);
                        ai_0.d(q_02, 1, 2, -1, aJ[0]);
                        q_02.e(-q_02.i(), -q_02.j());
                        return;
                    }
                    if (kn == 6) {
                        ai_0.d(q_02, 5, 10, aI[4], aJ[4]);
                        ai_0.ao(q_02);
                        ai_0.ap(q_02);
                        q_02.e(60, 40);
                        ai_0.ap(q_02);
                        q_02.e(-60, -40);
                        ai_0.d(q_02, 4, 7, -1, aJ[3]);
                        G.v(q_02);
                        ai_0.d(q_02, 3, 4, -1, -1);
                        ai_0.d(q_02, 2, 3, -1, aJ[1]);
                        ai_0.d(q_02, 1, 2, -1, aJ[0]);
                        return;
                    }
                    if (kn == 7) {
                        ai_0.d(q_02, 4, 6, aI[3], aJ[3]);
                        ai_0.d(q_02, 3, 5, -1, -1);
                        ai_0.d(q_02, 2, 4, -1, -1);
                        ai_0.d(q_02, 1, 3, -1, aJ[0]);
                        return;
                    }
                    if (kn != 8) {
                        if (kn == 9) {
                            ai_0.d(q_02, 4, 8, aI[3], aJ[3]);
                            ai_0.ao(q_02);
                            ai_0.ap(q_02);
                            q_02.e(-80, 20);
                            ai_0.ap(q_02);
                            q_02.e(80, -20);
                            G.v(q_02);
                            ai_0.d(q_02, 3, 5, -1, -1);
                            ai_0.d(q_02, 2, 3, -1, -1);
                            ai_0.d(q_02, 1, 2, -1, aJ[0]);
                            return;
                        }
                        if (kn == 10) {
                            int n4 = am.la - (380 - am.kT);
                            q_02.e(0, -n4);
                            ai_0.b(q_02, am.a_am_a().dF ? am.a_am_a().lQ : aI[1], 0, n4 - (am.la >> 2), n2, aH[1] - n4 + (am.la >> 2) + 100, 2);
                            ai_0.d(q_02, 2, 2, -1, aJ[1]);
                            ai_0.ao(q_02);
                            ai_0.ap(q_02);
                            ai_0.d(q_02, 1, 0, -1, -1);
                            q_02.e(0, -q_02.j());
                            return;
                        }
                        if (kn == 11) {
                            ai_0.d(q_02, 3, 6, aI[2], aJ[2]);
                            ai_0.ao(q_02);
                            ai_0.d(q_02, 2, 3, -1, aJ[1]);
                            ai_0.d(q_02, 1, 2, -1, aJ[0]);
                            return;
                        }
                        if (kn == 12) {
                            q_02.p(9161471);
                            q_02.e(0, 0, jZ, ka);
                            ai_0.d(q_02, 3, 4, -1, 0xDBFFFF);
                            ai_0.d(q_02, 2, 3, -1, 0xDBFFFF);
                            ai_0.d(q_02, 1, 2, -1, 0xDBFFFF);
                            return;
                        }
                        if (kn == 13) {
                            q_02.p(0xE8F8F8);
                            q_02.e(0, 0, jZ, ka);
                            ai_0.d(q_02, 1, 5, -1, 0xE8F8F8);
                            return;
                        }
                        if (kn == 15) {
                            q_02.p(0x282848);
                            q_02.e(0, 0, jZ, ka);
                            ai_0.d(q_02, 2, 3, -1, aJ[1]);
                            ai_0.d(q_02, 1, 2, -1, aJ[0]);
                            return;
                        }
                        if (kn != 16) {
                            if (kn == 19) {
                                ai_0.d(q_02, 5, 10, aI[4], aJ[4]);
                                ai_0.d(q_02, 4, 8, -1, aI[2]);
                                ai_0.d(q_02, 3, 5, -1, aJ[2]);
                                ai_0.d(q_02, 2, 2, -1, aJ[1]);
                                ai_0.d(q_02, 1, 1, -1, aJ[0]);
                                return;
                            }
                            ai_0.b(q_02, aJ[3], 0, aH[3] + aB[3], am.kO, aH[2] + aB[2], 6);
                            ai_0.d(q_02, 4, 6, aI[3], aJ[3]);
                            ai_0.ao(q_02);
                            ai_0.d(q_02, 3, 4, -1, aJ[2]);
                            ai_0.d(q_02, 2, 3, -1, aJ[1]);
                            ai_0.d(q_02, 1, 2, -1, aJ[0]);
                            return;
                        }
                        ai_0.d(q_02, 4, 6, aI[3], aJ[3]);
                        int n5 = 0;
                        while (n5 < g.length) {
                            q_02.a(g[n5], aC[n5], aD[n5], 33);
                            ++n5;
                        }
                        ai_0.d(q_02, 3, 4, -1, aJ[2]);
                        ai_0.d(q_02, 2, 3, -1, aJ[1]);
                        ai_0.d(q_02, 1, 2, -1, aJ[0]);
                        return;
                    }
                    ai_0.d(q_02, 4, 8, aI[3], aJ[3]);
                    ai_0.ao(q_02);
                    ai_0.ap(q_02);
                    ai_0.d(q_02, 3, 4, -1, aJ[2]);
                    ai_0.d(q_02, 2, 2, -1, aJ[1]);
                    if ((ba.pU < 92 || ba.pU > 96) && ba.pU != 51 && ba.pU != 52 || var_a_aG_a == var_a_au_0_a) {
                        ai_0.d(q_02, 1, 1, -1, aJ[0]);
                        return;
                    }
                } else {
                    q_02.p(2315859);
                    q_02.e(0, 0, jZ, ka);
                    if (av != null) {
                        int n6 = -((am.kZ >> 2) % q_0.a(av));
                        while (n6 < am.kO) {
                            q_02.a(av, n6, (am.la >> 3) + ka / 2 - 50, 0);
                            n6 += q_0.a(av);
                        }
                        q_02.p(5084791);
                        q_02.e(0, (am.la >> 3) + ka / 2 - 50 + q_0.b(av), n2, ka);
                        return;
                    }
                }
            }
            catch (Exception exception) {
                q_02.p(0);
                q_02.e(0, 0, jZ, ka);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void w(int var0) {
        block23: {
            try {
                var1_1 = am.kT;
                switch (var0) {
                    case 0: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] + 70;
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] + 20;
                        ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] + 30;
                        ai_0.aH[3] = ai_0.aH[2] - ai_0.aB[3] + 50;
                        return;
                    }
                    case 1: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] + 120;
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] + 40;
                        ai_0.aH[2] = ai_0.aH[1] - 90;
                        ai_0.aH[3] = ai_0.aH[2] - 25;
                        return;
                    }
                    case 2: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] + 150;
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] - 60;
                        ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] - 40;
                        ai_0.aH[3] = ai_0.aH[2] - ai_0.aB[3] - 10;
                        ai_0.aH[4] = ai_0.aH[3] - ai_0.aB[4];
                        return;
                    }
                    case 3: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] + 10;
                        ai_0.aH[1] = ai_0.aH[0] + 80;
                        ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] - 10;
                        return;
                    }
                    case 4: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] + 130;
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1];
                        ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] - 20;
                        ai_0.aH[3] = ai_0.aH[1] - ai_0.aB[2] - 80;
                        return;
                    }
                    case 5: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] + 40;
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] + 10;
                        ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] + 15;
                        ai_0.aH[3] = ai_0.aH[2] - ai_0.aB[3] + 50;
                        return;
                    }
                    case 6: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] + 100;
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] - 30;
                        ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] + 10;
                        ai_0.aH[3] = ai_0.aH[2] - ai_0.aB[3] + 15;
                        ai_0.aH[4] = ai_0.aH[3] - ai_0.aB[4] + 15;
                        return;
                    }
                    case 7: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] + 20;
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] + 15;
                        ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] + 20;
                        ai_0.aH[3] = ai_0.aH[1] - ai_0.aB[2] - 10;
                        return;
                    }
                    case 8: {
                        ai_0.aH[0] = var1_1 - 103 + 150;
                        if (ba.pU == 103) {
                            ai_0.aH[0] = ai_0.aH[0] - 100;
                        }
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] - 10;
                        ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] + 40;
                        ai_0.aH[3] = ai_0.aH[2] - ai_0.aB[3] + 10;
                        return;
                    }
                    case 9: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] + 100;
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] + 22;
                        ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] + 50;
                        ai_0.aH[3] = ai_0.aH[2] - ai_0.aB[3];
                        return;
                    }
                    case 10: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] - 45;
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] - 10;
                        return;
                    }
                    case 11: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] + 60;
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] + 5;
                        ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] - 15;
                        return;
                    }
                    case 12: {
                        ai_0.aH[0] = var1_1 + 40;
                        ai_0.aH[1] = ai_0.aH[0] - 40;
                        ai_0.aH[2] = ai_0.aH[1] - 40;
                        return;
                    }
                    case 13: {
                        ai_0.aH[0] = var1_1 - 80;
                        ai_0.aH[1] = ai_0.aH[0];
                        return;
                    }
                    default: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] + 75;
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] + 50;
                        ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] + 50;
                        ai_0.aH[3] = ai_0.aH[2] - ai_0.aB[3] + 90;
                        return;
                    }
                    case 15: {
                        ai_0.aH[0] = var1_1 - 20;
                        ai_0.aH[1] = ai_0.aH[0] - 80;
                        return;
                    }
                    case 16: {
                        ai_0.aH[0] = var1_1 - ai_0.aB[0] + 75;
                        ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] + 50;
                        ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] + 50;
                        ai_0.aH[3] = ai_0.aH[2] - ai_0.aB[3] + 90;
                        return;
                    }
                    case 19: 
                }
                ai_0.aH[0] = var1_1 - ai_0.aB[0] + 150;
                ai_0.aH[1] = ai_0.aH[0] - ai_0.aB[1] - 60;
                ai_0.aH[2] = ai_0.aH[1] - ai_0.aB[2] - 40;
                ai_0.aH[3] = ai_0.aH[2] - ai_0.aB[3] - 10;
                ai_0.aH[4] = ai_0.aH[3] - ai_0.aB[4];
                break block23;
            }
            catch (Exception v0) {
                var1_2 = 0;
                ** while (var1_2 < ai_0.aH.length)
            }
lbl-1000:
            // 1 sources

            {
                ai_0.aH[var1_2] = 1;
                ++var1_2;
                continue;
            }
        }
    }

    public static void x(int n2) {
        try {
            Object object;
            Object object2;
            cx = true;
            G.fo = kn == 12 ? ba.pN - 100 : ba.pN - 160;
            u_0.c("load bg id= " + n2 + "map ID= " + ba.pU);
            G.aC();
            ai_0.y(n2);
            if (ba.pV == n2 && ba.pZ == ba.pY || n2 == -1) {
                return;
            }
            ko = 12;
            ba.pV = (byte)n2;
            ba.pZ = (byte)ba.pY;
            aE = new int[]{1, 2, 3, 7, 8};
            aF = new int[5];
            aG = new int[5];
            kn = n2;
            cv = false;
            c = null;
            as = null;
            au = null;
            switch (kn) {
                case 0: {
                    au = af.javax_microedition_lcdui_Image_a("/bg/caycot.png");
                    aE = new int[]{1, 3, 5, 7};
                    kp = 4;
                    if (ba.pY != 2) break;
                    ko = 8;
                    break;
                }
                case 1: {
                    ko = 7;
                    kp = 4;
                    break;
                }
                case 2: {
                    int[] nArray = new int[5];
                    nArray[2] = 1;
                    aF = nArray;
                    int[] nArray2 = new int[5];
                    nArray2[2] = 2;
                    aG = nArray2;
                    kp = 5;
                    break;
                }
                case 3: {
                    kp = 3;
                    break;
                }
                case 4: {
                    G.m(3);
                    int[] nArray = new int[5];
                    nArray[1] = 1;
                    aF = nArray;
                    int[] nArray3 = new int[5];
                    nArray3[1] = 1;
                    aG = nArray3;
                    kp = 4;
                    break;
                }
                case 5: {
                    kp = 4;
                    break;
                }
                case 6: {
                    int[] nArray = new int[5];
                    nArray[0] = 1;
                    aF = nArray;
                    int[] nArray4 = new int[5];
                    nArray4[0] = 2;
                    aG = nArray4;
                    kp = 5;
                    break;
                }
                case 7: {
                    kp = 4;
                    break;
                }
                case 8: {
                    ko = 8;
                    kp = 4;
                    break;
                }
                case 9: {
                    G.m(9);
                    kp = 4;
                    break;
                }
                case 10: {
                    kp = 2;
                    break;
                }
                case 11: {
                    ko = 7;
                    ai_0.aE[2] = 0;
                    kp = 3;
                    break;
                }
                case 12: {
                    int[] nArray = new int[5];
                    nArray[0] = 1;
                    nArray[1] = 1;
                    aF = nArray;
                    int[] nArray5 = new int[5];
                    nArray5[0] = 2;
                    nArray5[1] = 1;
                    aG = nArray5;
                    kp = 3;
                    break;
                }
                case 13: {
                    kp = 2;
                    break;
                }
                default: {
                    aE = new int[]{1, 3, 5, 7};
                    kp = 4;
                    break;
                }
                case 15: {
                    u_0.c("HELL");
                    kp = 2;
                    break;
                }
                case 16: {
                    aE = new int[]{1, 3, 5, 7};
                    kp = 4;
                    break;
                }
                case 19: {
                    int[] nArray = new int[5];
                    nArray[1] = 2;
                    nArray[2] = 1;
                    aF = nArray;
                    int[] nArray6 = new int[5];
                    nArray6[1] = 2;
                    nArray6[2] = 1;
                    aG = nArray6;
                    kp = 5;
                }
            }
            if (n2 <= 16) {
                kd = bp_0.bX[kn];
            } else {
                try {
                    String string = "/bg/b" + kn + 3 + ".png";
                    if (ba.pY != 0) {
                        string = "/bg/b" + kn + 3 + "-" + ba.pY + ".png";
                    }
                    object2 = new int[1];
                    object = af.javax_microedition_lcdui_Image_a(string);
                    object.getRGB(object2, 0, 1, q_0.c(object) / 2, 0, 1, 1);
                    kd = object2[0];
                }
                catch (Exception exception) {
                    kd = bp_0.bX[bp_0.bX.length - 1];
                }
            }
            aI = new int[bp_0.bX.length];
            aJ = new int[bp_0.bX.length];
            int n3 = 0;
            while (n3 < bp_0.bX.length) {
                ai_0.aI[n3] = bp_0.bX[n3];
                ai_0.aJ[n3] = bp_0.bX[n3];
                ++n3;
            }
            if (cg) {
                av = af.javax_microedition_lcdui_Image_a("/bg/b63.png");
                return;
            }
            c = new Image[kp];
            aA = new int[kp];
            aB = new int[kp];
            aJ = new int[kp];
            aI = new int[kp];
            if (ba.pY == 100) {
                ai_0.c[0] = af.javax_microedition_lcdui_Image_a("/bg/b100.png");
                ai_0.c[1] = af.javax_microedition_lcdui_Image_a("/bg/b100.png");
                ai_0.c[2] = af.javax_microedition_lcdui_Image_a("/bg/b82-1.png");
                ai_0.c[3] = af.javax_microedition_lcdui_Image_a("/bg/b93.png");
                n3 = 0;
                while (n3 < kp) {
                    if (c[n3] != null) {
                        object2 = new int[1];
                        c[n3].getRGB(object2, 0, 1, q_0.c(c[n3]) / 2, 0, 1, 1);
                        ai_0.aI[n3] = object2[0];
                        object2 = new int[1];
                        c[n3].getRGB(object2, 0, 1, q_0.c(c[n3]) / 2, q_0.d(c[n3]) - 1, 1, 1);
                        ai_0.aJ[n3] = object2[0];
                        ai_0.aA[n3] = q_0.a(c[n3]);
                        ai_0.aB[n3] = q_0.b(c[n3]);
                    } else if (kp > 1) {
                        ai_0.c[n3] = af.javax_microedition_lcdui_Image_a("/bg/b" + kn + "0.png");
                        ai_0.aA[n3] = q_0.a(c[n3]);
                        ai_0.aB[n3] = q_0.b(c[n3]);
                    }
                    ++n3;
                }
            } else {
                n3 = 0;
                while (n3 < kp) {
                    object2 = "/bg/b" + kn + n3 + ".png";
                    if (ba.pY != 0) {
                        object2 = "/bg/b" + kn + n3 + "-" + ba.pY + ".png";
                    }
                    ai_0.c[n3] = af.javax_microedition_lcdui_Image_a((String)object2);
                    if (c[n3] != null) {
                        object = new int[1];
                        c[n3].getRGB((int[])object, 0, 1, q_0.c(c[n3]) / 2, 0, 1, 1);
                        ai_0.aI[n3] = (int)object[0];
                        object = new int[1];
                        c[n3].getRGB((int[])object, 0, 1, q_0.c(c[n3]) / 2, q_0.d(c[n3]) - 1, 1, 1);
                        ai_0.aJ[n3] = (int)object[0];
                        ai_0.aA[n3] = q_0.a(c[n3]);
                        ai_0.aB[n3] = q_0.b(c[n3]);
                    } else if (kp > 1) {
                        ai_0.c[n3] = af.javax_microedition_lcdui_Image_a("/bg/b" + kn + "0.png");
                        ai_0.aA[n3] = q_0.a(c[n3]);
                        ai_0.aB[n3] = q_0.b(c[n3]);
                    }
                    ++n3;
                }
            }
            ai_0.w(kn);
            u_0.c("5");
            aC = new int[]{am.kO / 2 - 40, am.kO / 2 + 40, am.kO / 2 - 100, am.kO / 2 - 80, am.kO / 2 - 120};
            aD = new int[]{130, 100, 150, 140, 80};
            g = null;
            if (kn != 0) {
                if (kn == 2) {
                    as = af.javax_microedition_lcdui_Image_a("/bg/sun0.png");
                    ki = am.kO / 2 + 50;
                    kj = aH[4] - 40;
                    ba.bK = af.javax_microedition_lcdui_Image_a("/tWater/wts");
                } else if (kn == 19) {
                    ba.bK = af.javax_microedition_lcdui_Image_a("/tWater/water_flow_32");
                } else if (kn == 4) {
                    as = af.javax_microedition_lcdui_Image_a("/bg/sun2.png");
                    ki = am.kO / 2 + 30;
                    kj = aH[3];
                } else if (kn == 7) {
                    as = af.javax_microedition_lcdui_Image_a("/bg/sun3" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    at = af.javax_microedition_lcdui_Image_a("/bg/sun4" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    ki = am.kO - am.kO / 3;
                    kj = aH[3] - 80;
                    kk = ki - 100;
                    kl = aH[3] - 30;
                } else if (kn == 6) {
                    as = af.javax_microedition_lcdui_Image_a("/bg/sun5" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    at = af.javax_microedition_lcdui_Image_a("/bg/sun6" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    ki = am.kO - am.kO / 3;
                    kj = aH[4];
                    kk = ki - 100;
                    kl = aH[4] + 20;
                } else if (n2 == 5) {
                    as = af.javax_microedition_lcdui_Image_a("/bg/sun8" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    at = af.javax_microedition_lcdui_Image_a("/bg/sun7" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    ki = am.kO / 2 - 50;
                    kj = aH[3] + 20;
                    kk = am.kO / 2 + 20;
                    kl = aH[3] - 30;
                } else if (kn == 8 && ba.pU < 90) {
                    as = af.javax_microedition_lcdui_Image_a("/bg/sun9" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    at = af.javax_microedition_lcdui_Image_a("/bg/sun10" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    ki = am.kO / 2 - 30;
                    kj = aH[3] + 60;
                    kk = am.kO / 2 + 20;
                    kl = aH[3] + 10;
                } else if (n2 == 9) {
                    as = af.javax_microedition_lcdui_Image_a("/bg/sun11" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    at = af.javax_microedition_lcdui_Image_a("/bg/sun12" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    ki = am.kO - am.kO / 3;
                    kj = aH[4] + 20;
                    kk = ki - 80;
                    kl = aH[4] + 40;
                } else if (n2 == 10) {
                    as = af.javax_microedition_lcdui_Image_a("/bg/sun13" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    at = af.javax_microedition_lcdui_Image_a("/bg/sun14" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    ki = am.kO - am.kO / 3;
                    kj = aH[1] - 30;
                    kk = ki - 80;
                    kl = aH[1];
                } else if (n2 == 11) {
                    as = af.javax_microedition_lcdui_Image_a("/bg/sun15" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    at = af.javax_microedition_lcdui_Image_a("/bg/b113" + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    ki = am.kO / 2 - 30;
                    kj = aH[2] - 30;
                } else if (n2 == 12) {
                    aD = new int[]{200, 170, 220, 150, 250};
                } else if (n2 == 16) {
                    aC = new int[]{90, 170, 250, 320, 400, 450, 500};
                    aD = new int[]{aH[2] + 5, aH[2] - 20, aH[2] - 50, aH[2] - 30, aH[2] - 50, aH[2], aH[2] - 40};
                    g = new Image[7];
                    n3 = 0;
                    while (n3 < g.length) {
                        int n4 = 160;
                        if (n3 == 1 || n3 == 3) {
                            n4 = 161;
                        }
                        ai_0.g[n3] = af.javax_microedition_lcdui_Image_a("/bg/sun" + n4 + ".png");
                        ++n3;
                    }
                } else if (n2 == 19) {
                    int[] nArray = new int[5];
                    nArray[1] = 2;
                    nArray[2] = 1;
                    aF = nArray;
                    int[] nArray7 = new int[5];
                    nArray7[1] = 2;
                    nArray7[2] = 1;
                    aG = nArray7;
                    kp = 5;
                } else {
                    as = null;
                    at = null;
                    as = af.javax_microedition_lcdui_Image_a("/bg/sun" + n2 + (ba.pY == 0 ? "" : "-" + ba.pY) + ".png");
                    if (af.javax_microedition_lcdui_Image_a("/tWater/water_flow_" + n2) != null) {
                        ba.bK = af.javax_microedition_lcdui_Image_a("/tWater/water_flow_" + n2);
                    }
                    ki = am.kO - am.kO / 3;
                    kj = aH[2] - 30;
                }
            }
            cu = false;
            cu = true;
            return;
        }
        catch (Exception exception) {
            cx = false;
            return;
        }
    }

    private static void y(int n2) {
        int n3 = 0;
        while (n3 < aK.length) {
            if (n2 == aK[n3] && u_0.b(0, 4) < 3) {
                G.m(0);
                return;
            }
            ++n3;
        }
    }

    public final void keyPressed(int n2) {
        if (PcHotkeys.keyPressed(n2)) {
            return;
        }
        if (GodWheel.keyPressed(n2)) {
            return;
        }
        T = System.currentTimeMillis();
        if (n2 >= 48 && n2 <= 57 || n2 >= 65 && n2 <= 122 || n2 == 10 || n2 == 8 || n2 == 13 || n2 == 32 || n2 == 31) {
            kq = n2;
        }
        if (var_a_ak_0_a != null) {
            var_a_ak_0_a.v(n2);
            kq = 0;
        } else {
            var_a_aG_a.j(n2);
            switch (n2) {
                case -39: 
                case -2: {
                    if (var_a_aG_a instanceof am || var_a_aG_a instanceof h_0) {
                        c_0.a_c_0_a();
                    }
                    ai_0.var_boolean_arr_f[8] = true;
                    ai_0.var_boolean_arr_d[8] = true;
                    return;
                }
                case -38: 
                case -1: {
                    if (var_a_aG_a instanceof am || var_a_aG_a instanceof h_0) {
                        c_0.a_c_0_a();
                    }
                    ai_0.var_boolean_arr_f[2] = true;
                    ai_0.var_boolean_arr_d[2] = true;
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
                    if (var_a_aG_a instanceof am || var_a_aG_a instanceof h_0) {
                        c_0.a_c_0_a();
                    }
                    ai_0.var_boolean_arr_f[5] = true;
                    ai_0.var_boolean_arr_d[5] = true;
                    return;
                }
                case -4: {
                    if (var_a_aG_a instanceof am || var_a_aG_a instanceof h_0) {
                        c_0.a_c_0_a();
                    }
                    ai_0.var_boolean_arr_f[6] = true;
                    ai_0.var_boolean_arr_d[6] = true;
                    return;
                }
                case -3: {
                    if (var_a_aG_a instanceof am || var_a_aG_a instanceof h_0) {
                        c_0.a_c_0_a();
                    }
                    ai_0.var_boolean_arr_f[4] = true;
                    ai_0.var_boolean_arr_d[4] = true;
                    return;
                }
                case 35: {
                    ai_0.var_boolean_arr_f[11] = true;
                    ai_0.var_boolean_arr_d[11] = true;
                    return;
                }
                case 42: {
                    ai_0.var_boolean_arr_f[10] = true;
                    ai_0.var_boolean_arr_d[10] = true;
                    return;
                }
                case 48: {
                    ai_0.var_boolean_arr_f[0] = true;
                    ai_0.var_boolean_arr_d[0] = true;
                    return;
                }
                case 49: {
                    if (var_a_aG_a == h_0.var_a_h_0_a || var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                        ai_0.var_boolean_arr_f[1] = true;
                        ai_0.var_boolean_arr_d[1] = true;
                    }
                    return;
                }
                case 50: {
                    if (var_a_aG_a == h_0.var_a_h_0_a || var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                        ai_0.var_boolean_arr_f[2] = true;
                        ai_0.var_boolean_arr_d[2] = true;
                    }
                    return;
                }
                case 51: {
                    if (var_a_aG_a == h_0.var_a_h_0_a || var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                        ai_0.var_boolean_arr_f[3] = true;
                        ai_0.var_boolean_arr_d[3] = true;
                    }
                    return;
                }
                case 52: {
                    if (var_a_aG_a == h_0.var_a_h_0_a || var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                        ai_0.var_boolean_arr_f[4] = true;
                        ai_0.var_boolean_arr_d[4] = true;
                    }
                    return;
                }
                case 53: {
                    if (var_a_aG_a == h_0.var_a_h_0_a || var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                        ai_0.var_boolean_arr_f[5] = true;
                        ai_0.var_boolean_arr_d[5] = true;
                    }
                }
                default: {
                    return;
                }
                case 54: {
                    if (var_a_aG_a == h_0.var_a_h_0_a || var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                        ai_0.var_boolean_arr_f[6] = true;
                        ai_0.var_boolean_arr_d[6] = true;
                    }
                    return;
                }
                case 55: {
                    ai_0.var_boolean_arr_f[7] = true;
                    ai_0.var_boolean_arr_d[7] = true;
                    return;
                }
                case 56: {
                    if (var_a_aG_a == h_0.var_a_h_0_a || var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                        ai_0.var_boolean_arr_f[8] = true;
                        ai_0.var_boolean_arr_d[8] = true;
                    }
                    return;
                }
                case 57: 
            }
            ai_0.var_boolean_arr_f[9] = true;
            ai_0.var_boolean_arr_d[9] = true;
        }
    }

    public final void keyReleased(int n2) {
        if (PcHotkeys.keyReleased(n2)) {
            return;
        }
        if (GodWheel.isActive()) {
            return;
        }
        kq = 0;
        switch (n2) {
            case -39: 
            case -2: {
                ai_0.var_boolean_arr_f[8] = false;
                return;
            }
            case -38: 
            case -1: {
                ai_0.var_boolean_arr_f[2] = false;
                return;
            }
            case -22: 
            case -7: {
                ai_0.var_boolean_arr_f[13] = false;
                ai_0.var_boolean_arr_e[13] = true;
                return;
            }
            case -21: 
            case -6: {
                ai_0.var_boolean_arr_f[12] = false;
                ai_0.var_boolean_arr_e[12] = true;
                return;
            }
            case -5: 
            case 10: {
                ai_0.var_boolean_arr_f[5] = false;
                ai_0.var_boolean_arr_e[5] = true;
                return;
            }
            case -4: {
                ai_0.var_boolean_arr_f[6] = false;
                return;
            }
            case -3: {
                ai_0.var_boolean_arr_f[4] = false;
                return;
            }
            case 35: {
                ai_0.var_boolean_arr_f[11] = false;
                ai_0.var_boolean_arr_e[11] = true;
                return;
            }
            case 42: {
                ai_0.var_boolean_arr_f[10] = false;
                ai_0.var_boolean_arr_e[10] = true;
                return;
            }
            case 48: {
                ai_0.var_boolean_arr_f[0] = false;
                ai_0.var_boolean_arr_e[0] = true;
                return;
            }
            case 49: {
                if (var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                    ai_0.var_boolean_arr_f[1] = false;
                    ai_0.var_boolean_arr_e[1] = true;
                }
                return;
            }
            case 50: {
                if (var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                    ai_0.var_boolean_arr_f[2] = false;
                    ai_0.var_boolean_arr_e[2] = true;
                }
                return;
            }
            case 51: {
                if (var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                    ai_0.var_boolean_arr_f[3] = false;
                    ai_0.var_boolean_arr_e[3] = true;
                }
                return;
            }
            case 52: {
                if (var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                    ai_0.var_boolean_arr_f[4] = false;
                    ai_0.var_boolean_arr_e[4] = true;
                }
                return;
            }
            case 53: {
                if (var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                    ai_0.var_boolean_arr_f[5] = false;
                    ai_0.var_boolean_arr_e[5] = true;
                }
            }
            default: {
                return;
            }
            case 54: {
                if (var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                    ai_0.var_boolean_arr_f[6] = false;
                    ai_0.var_boolean_arr_e[6] = true;
                }
                return;
            }
            case 55: {
                ai_0.var_boolean_arr_f[7] = false;
                ai_0.var_boolean_arr_e[7] = true;
                return;
            }
            case 56: {
                if (var_a_aG_a == am.var_a_am_a && ch && !bw_0.a().fO) {
                    ai_0.var_boolean_arr_f[8] = false;
                    ai_0.var_boolean_arr_e[8] = true;
                }
                return;
            }
            case 57: 
        }
        ai_0.var_boolean_arr_f[9] = false;
        ai_0.var_boolean_arr_e[9] = true;
    }

    public final void h(int n2, int n3) {
        if (GodWheel.pointer(n2, n3)) {
            return;
        }
        cq = false;
        if (u_0.j(n2 - jU) >= 10 || u_0.j(n3 - jV) >= 10) {
            cn = false;
            cm = true;
            cp = true;
        }
        jQ = n2;
        jR = n3;
        if (++ke > 3) {
            ke = 0;
        }
        ai_0.var_a_aJ_arr_a[ai_0.ke] = new aJ(n2, n3);
    }

    public final void i(int n2, int n3) {
        if (joystickOwnedTouchPatch && am.var_a_aj_0_a != null) {
            am.var_a_aj_0_a.forceReleasePatch();
        }
        joystickOwnedTouchPatch = false;
        characterMenuTouchPatch = false;
        if (GodWheel.pointer(n2, n3)) {
            return;
        }
        cq = false;
        co = false;
        cy = true;
        cm = true;
        cn = false;
        cp = false;
        T = System.currentTimeMillis();
        jS = n2;
        jT = n3;
        jU = n2;
        jV = n3;
        jQ = n2;
        jR = n3;
    }

    public final void j(int n2, int n3) {
        if (JoystickMenuTouchFix.shouldConsumeJoystickEvent()) {
            if (am.var_a_aj_0_a != null) {
                am.var_a_aj_0_a.forceReleasePatch();
            }
            characterMenuTouchPatch = false;
            if (!cp) {
                cq = true;
            }
            cm = false;
            co = true;
            cp = false;
            cn = true;
            a.aG.nY = -1;
            jQ = n2;
            jR = n3;
            return;
        }
        if (GodWheel.pointer(n2, n3)) {
            cm = false;
            co = false;
            cn = false;
            cp = false;
            cq = false;
            cy = false;
            a.aG.nY = -1;
            joystickOwnedTouchPatch = false;
            characterMenuTouchPatch = false;
            return;
        }
        if (!cp) {
            cq = true;
        }
        cm = false;
        co = true;
        cp = false;
        cn = true;
        a.aG.nY = -1;
        jQ = n2;
        jR = n3;
        joystickOwnedTouchPatch = false;
        characterMenuTouchPatch = false;
    }

    public static boolean a(int n2, int n3, int n4, int n5) {
        return !cm && !co ? false : jQ >= n2 && jQ <= n2 + n4 && jR >= n3 && jR <= n3 + n5;
    }

    public static void cw() {
        int n2 = 0;
        while (n2 < var_boolean_arr_d.length) {
            ai_0.var_boolean_arr_d[n2] = false;
            ++n2;
        }
        co = false;
    }

    public static void cx() {
        int n2 = 0;
        while (n2 < var_boolean_arr_f.length) {
            ai_0.var_boolean_arr_f[n2] = false;
            ++n2;
        }
    }

    public final void paint(Graphics graphics) {
        this.var_a_q_0_a.a = graphics;
        O.aL();
        if (var_a_aG_a != null) {
            var_a_aG_a.a(this.var_a_q_0_a);
        }
        this.var_a_q_0_a.e(-this.var_a_q_0_a.i(), -this.var_a_q_0_a.j());
        this.var_a_q_0_a.f(0, 0, jZ, ka);
        if (ai_0.var_a_aa_0_a.br) {
            var_a_aa_0_a.D(this.var_a_q_0_a);
            if (var_a_aa_0_b != null && ai_0.var_a_aa_0_b.br) {
                var_a_aa_0_b.D(this.var_a_q_0_a);
            }
            if (ai_0.var_a_aa_0_a.var_a_bw_0_b != null && ai_0.var_a_aa_0_a.var_a_bw_0_b.fO) {
                ai_0.var_a_aa_0_a.var_a_bw_0_b.aJ(this.var_a_q_0_a);
            }
            if (var_a_aa_0_b != null && ai_0.var_a_aa_0_b.var_a_bw_0_b != null && ai_0.var_a_aa_0_b.var_a_bw_0_b.fO) {
                ai_0.var_a_aa_0_b.var_a_bw_0_b.aJ(this.var_a_q_0_a);
            }
        }
        if (am.dS) {
            u_0.m(this.var_a_q_0_a);
        }
        aU.aA(this.var_a_q_0_a);
        if (var_a_ak_0_a != null) {
            var_a_ak_0_a.ak(this.var_a_q_0_a);
        } else if (ai_0.var_a_aD_a.ew) {
            ai_0.am(this.var_a_q_0_a);
            var_a_aD_a.ax(this.var_a_q_0_a);
        }
        am.var_a_R_a.B(this.var_a_q_0_a);
        am.var_a_R_b.B(this.var_a_q_0_a);
        if (am.a_am_a().var_a_B_a != null) {
            am.a_am_a().var_a_B_a.o(this.var_a_q_0_a);
        }
        if (d_0.var_a_d_0_b != null) {
            d_0.var_a_d_0_b.k(this.var_a_q_0_a);
        }
        q_0 q_02 = this.var_a_q_0_a;
        if (d_0.var_a_d_0_c == null && !c_0.a_c_0_a().var_boolean_i && !c_0.a_c_0_a().var_boolean_h) {
            q_0 q_03 = q_02;
            try {
                if (as_0.ek && (as_0.mW <= am.kZ || as_0.mW >= am.kZ + am.kO || as_0.mX <= am.la || as_0.mX >= am.la + am.kP) && jW % 10 >= 5 && d_0.var_a_d_0_b == null && d_0.var_a_d_0_c == null && !ai_0.var_a_aa_0_a.br && as_0.ei) {
                    int n2 = as_0.mW - c_0.a_c_0_a().var_int_p;
                    int n3 = as_0.mX - c_0.a_c_0_a().var_int_q;
                    int n4 = 0;
                    int n5 = 0;
                    int n6 = 0;
                    if (n2 > 0 && n3 >= 0) {
                        if (u_0.j(n2) >= u_0.j(n3)) {
                            n4 = am.kO - 10;
                            n5 = am.kP / 2 + 30;
                            if (cj) {
                                n5 = am.kP / 2 + 10;
                            }
                            n6 = 0;
                        } else {
                            n4 = am.kO / 2;
                            n5 = am.kP - 10;
                            n6 = 5;
                        }
                    } else if (n2 >= 0 && n3 < 0) {
                        if (u_0.j(n2) >= u_0.j(n3)) {
                            n4 = am.kO - 10;
                            n5 = am.kP / 2 + 30;
                            if (cj) {
                                n5 = am.kP / 2 + 10;
                            }
                            n6 = 0;
                        } else {
                            n4 = am.kO / 2;
                            n5 = 10;
                            n6 = 6;
                        }
                    }
                    if (n2 < 0 && n3 >= 0) {
                        if (u_0.j(n2) >= u_0.j(n3)) {
                            n4 = 10;
                            n5 = am.kP / 2 + 30;
                            if (cj) {
                                n5 = am.kP / 2 + 10;
                            }
                            n6 = 3;
                        } else {
                            n4 = am.kO / 2;
                            n5 = am.kP - 10;
                            n6 = 5;
                        }
                    } else if (n2 <= 0 && n3 < 0) {
                        if (u_0.j(n2) >= u_0.j(n3)) {
                            n4 = 10;
                            n5 = am.kP / 2 + 30;
                            if (cj) {
                                n5 = am.kP / 2 + 10;
                            }
                            n6 = 3;
                        } else {
                            n4 = am.kO / 2;
                            n5 = 10;
                            n6 = 6;
                        }
                    }
                    am.au(q_03);
                    q_03.a(am.var_javax_microedition_lcdui_Image_bs, 0, 0, 13, 16, n6, n4, n5, bp_0.se);
                }
            }
            catch (Exception exception) {}
            if (!(ai_0.var_a_aD_a.nN != 0 || !as_0.eh || d_0.var_a_x_a != null || c_0.var_boolean_F || var_a_aG_a != am.a_am_a() || ai_0.var_a_aa_0_a.br && ai_0.var_a_aa_0_a.hP != 0)) {
                if (as_0.ei) {
                    q_02.e(-am.kZ, -am.la);
                }
                if (as_0.na == 0) {
                    q_02.a(aa_0.var_javax_microedition_lcdui_Image_Z, as_0.mW - 15, as_0.mX, 0);
                }
                if (as_0.na == 1) {
                    q_02.a(aa_0.var_javax_microedition_lcdui_Image_Z, 0, 0, 14, 16, 2, as_0.mW + 15, as_0.mX, bp_0.sa);
                }
                if (as_0.ej) {
                    q_02.a(bk_0.bS, as_0.mW, as_0.mX, 3);
                }
                q_02.e(-q_02.i(), -q_02.j());
            }
        }
        if (d_0.var_a_d_0_c != null) {
            d_0.var_a_d_0_c.k(this.var_a_q_0_a);
        }
        GodWheel.paintBeamBehind(graphics);
        int n7 = 0;
        while (n7 < bj_0.as.size()) {
            bj_0 bj_02 = (bj_0)bj_0.as.elementAt(n7);
            if (bj_02 instanceof d_0 && !bj_02.equals(d_0.var_a_d_0_b) && !bj_02.equals(d_0.var_a_d_0_c)) {
                bj_02.k(this.var_a_q_0_a);
            }
            ++n7;
        }
        if (var_a_ak_0_a != null) {
            var_a_ak_0_a.ak(this.var_a_q_0_a);
        }
        if (c_0.var_boolean_H || au_0.el || aX.fe || a.ah.cf) {
            q_0 q_04 = this.var_a_q_0_a;
            String string = "";
            ai_0.am(q_04);
            q_04.p(0);
            q_04.e(0, 0, jZ, ka);
            q_04.a(au_0.bx, jZ / 2, ka / 2 - 24, bp_0.sb);
            ai_0.a(kb, ka / 2 + 24, q_04);
            bP.c.a(q_04, String.valueOf(a.aA.bO) + (au_0.K > 0 ? " " + au_0.K + "s" : string), jZ / 2, ka / 2, 2);
            if (kv > 0 && au_0.K <= 0 && af.a() - W >= 1000L) {
                if (--kv == 0) {
                    kv = 15;
                }
                W = af.a();
            }
        }
        ai_0.am(this.var_a_q_0_a);
        l_0.A(this.var_a_q_0_a);
        if (cA && !ci) {
            if (var_a_aG_a == var_a_au_0_a || var_a_aG_a == var_a_aX_a || var_a_aG_a == var_a_y_0_a) {
                this.var_a_q_0_a.a(aw, 5, 5, 0);
            }
            if (var_a_aG_a == bc_0.a) {
                this.var_a_q_0_a.a(aw, kb, 5, 0);
            }
        }
        int n8 = 0;
        while (n8 < var_a_O_Q.size()) {
            String string = (String)var_a_O_Q.elementAt(n8);
            bP.a.a(this.var_a_q_0_a, string, jZ, ka - this.ku - n8 * this.ku, 1);
            bP.c.a(this.var_a_q_0_a, string, jZ - 1, ka - this.ku - n8 * this.ku - 1, 1);
            ++n8;
        }
        ai_0.am(this.var_a_q_0_a);
        n8 = ka / 4;
        if (var_a_aG_a != null && var_a_aG_a instanceof am && ab != null) {
            this.var_a_q_0_a.f(60, n8, jZ - 120, bP.s.z() + 2);
            bP.o.a(this.var_a_q_0_a, ab, kt, n8 + 1, 0);
            bP.n.a(this.var_a_q_0_a, ab, kt, n8, 0);
            this.var_a_q_0_a.f(0, 0, jZ, ka);
        }
        GodWheel.paint(graphics);
        BlackRoseIntroSupport.paintTop(this.var_a_q_0_a);
        BlackRoseFinisherSupport.paintTop(this.var_a_q_0_a);
        h_0.paint(this.var_a_q_0_a);
        EgoIntroTopMux.paintTop(this.var_a_q_0_a);
        GokuUiCinematicBridge.paintTop(this.var_a_q_0_a);
    }

    public static void cy() {
        var_a_ak_0_a = null;
        aU.dE();
    }

    public static void f(String string) {
        var_a_ah_0_a.a(string, null, new bl_0(a.aA.cs, var_a_ai_0_b, 8882, null), null);
        var_a_ak_0_a = var_a_ah_0_a;
    }

    public static void g(String string) {
        var_a_ah_0_a.a(string, null, new bl_0(a.aA.cv, var_a_ai_0_b, 8882, null), null);
        var_a_ak_0_a = var_a_ah_0_a;
        ai_0.var_a_ah_0_a.eE = true;
    }

    public static void h(String string) {
        var_a_ah_0_a.a(string, null, new bl_0(a.aA.cv, var_a_ai_0_b, 8882, null), null);
        var_a_ak_0_a = var_a_ah_0_a;
        ai_0.var_a_ah_0_a.eE = true;
    }

    public static void cz() {
        c_0.var_boolean_H = true;
    }

    public static void a(String string, int n2, Object object) {
        var_a_ah_0_a.a(string, null, new bl_0(a.aA.cs, var_a_ai_0_b, n2, null), null);
        var_a_ah_0_a.dp();
    }

    public static void b(String string, bl_0 bl_02, bl_0 bl_03) {
        var_a_ah_0_a.a(string, bl_02, null, bl_03);
        var_a_ah_0_a.dp();
    }

    public final void k(int n2, int n3) {
    }

    public final boolean a(int n2, int n3, int n4) {
        if (cg) {
            return false;
        }
        int n5 = n2 = n2 == 1 ? 0 : 1;
        if (this.aN[n2] != -1) {
            return false;
        }
        this.aN[n2] = 0;
        this.aL[n2] = n3;
        this.aM[n2] = n4;
        return true;
    }

    private static void cA() {
        if (!cg) {
            h = new Image[3];
            int n2 = 0;
            while (n2 < 3) {
                ai_0.h[n2] = af.b("/e/w" + n2 + ".png");
                ++n2;
            }
            int[] nArray = new int[2];
            aO = nArray;
            ai_0.aO[1] = -1;
            nArray[0] = -1;
        }
    }

    public final void cB() {
        if (!cg) {
            try {
                int n2 = 0;
                while (n2 < 2) {
                    if (this.aN[n2] != -1) {
                        int n3 = n2;
                        this.aN[n3] = this.aN[n3] + 1;
                        if (this.aN[n2] >= 5) {
                            this.aN[n2] = -1;
                        }
                        if (n2 == 0) {
                            int n4 = n2;
                            this.aL[n4] = this.aL[n4] - 1;
                        } else {
                            int n5 = n2;
                            this.aL[n5] = this.aL[n5] + 1;
                        }
                        int n6 = n2;
                        this.aM[n6] = this.aM[n6] - 1;
                    }
                    ++n2;
                }
            }
            catch (Exception exception) {}
        }
    }

    public static boolean a(int n2, int n3) {
        if (n2 < am.kZ) {
            return false;
        }
        if (n2 > am.kZ + am.kO) {
            return false;
        }
        return n3 < am.la ? false : n3 <= am.la + am.kP + 30;
    }

    public static void a(int n2, int n3, q_0 q_02) {
        int n4 = jY % (af.jK == 7 ? 8 : 9);
        if (++jY == 1000) {
            jY = 0;
        }
        q_02.a(ax, 0, n4 << 4, 16, 16, 0, n2, n3, 3);
    }

    public final void cC() {
        this.cB = true;
    }

    public static boolean b(int n2, int n3, int n4, int n5) {
        return !cm && !co ? false : jQ >= n2 && jQ <= n2 + n4 && jR >= n3 && jR <= n3 + n5;
    }

    public final void a(int n2, Object object) {
        if (n2 == 100003) {
            WorldChatFix.open();
            return;
        }
        switch (n2) {
            case 999: {
                var_a_ak_0_a = null;
                aU.dE();
                return;
            }
            case 8881: {
                String string = (String)object;
                try {
                    GameMidlet.var_main_GameMidlet_a.platformRequest(string);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                var_a_ak_0_a = null;
                return;
            }
            case 8882: {
                aU.dE();
                var_a_ak_0_a = null;
                aX.fi = false;
                return;
            }
            case 8884: {
                var_a_ak_0_a = null;
                aU.dE();
                if (var_a_y_0_a == null) {
                    var_a_y_0_a = new y_0();
                }
                var_a_y_0_a.al();
                return;
            }
            case 8885: {
                GameMidlet.var_main_GameMidlet_a.a();
                return;
            }
            case 8886: {
                var_a_ak_0_a = null;
                aU.dE();
                String string = (String)object;
                aY.a().o(string);
                return;
            }
            case 8887: {
                var_a_ak_0_a = null;
                aU.dE();
                aY.a().P(n2);
                return;
            }
            case 8888: {
                aY.a().Q(n2);
                var_a_ak_0_a = null;
                aU.dE();
                return;
            }
            case 8889: {
                String string = (String)object;
                var_a_ak_0_a = null;
                aU.dE();
                aY.a().p(string);
                return;
            }
            case 9000: {
                var_a_ak_0_a = null;
                aU.dE();
                p_0.X = null;
                aq_0.dv();
                System.gc();
                aX.ff = true;
                aX.fh = true;
                am.a_am_a().cP();
                if (var_a_aG_a == var_a_au_0_a) break;
                var_a_aX_a.dO();
                return;
            }
            case 9999: {
                var_a_ak_0_a = null;
                aU.dE();
                ai_0.cs();
                aY.a().dX();
                var_a_au_0_a.df();
                return;
            }
            case 10000: {
                var_a_ak_0_a = null;
                aU.dE();
                return;
            }
            case 10001: {
                var_a_ak_0_a = null;
                aU.dE();
                return;
            }
            case 88810: {
                var_a_ak_0_a = null;
                aU.dE();
                aY.a().N(n2);
                return;
            }
            case 88811: {
                var_a_ak_0_a = null;
                aU.dE();
                aY.a().ed();
                return;
            }
            case 88814: {
                ab[] abArray = (ab[])object;
                var_a_ak_0_a = null;
                aU.dE();
                aY.a().a(abArray);
                return;
            }
            case 88815: {
                return;
            }
            case 88817: {
                d_0.a_d_0_a("", 1, c_0.a_c_0_a().var_a_bv_0_a);
                aY.a().c(c_0.a_c_0_a().var_a_bv_0_a.var_a_o_0_a.cU, ai_0.var_a_aD_a.nE, 0);
                return;
            }
            case 88818: {
                short s = 0;
                aY.a().a(s, null.c.d());
                var_a_ak_0_a = null;
                aU.dE();
                return;
            }
            case 88819: {
                short s = 0;
                aY.a().e(s);
                return;
            }
            case 88820: {
                String[] stringArray = (String[])object;
                if (c_0.a_c_0_a().var_a_bv_0_a == null) {
                    return;
                }
                object = new Integer(ai_0.var_a_aD_a.nE);
                if (stringArray.length <= 1) {
                    int n3 = 0;
                    d_0.a_d_0_a("", 1, c_0.a_c_0_a().var_a_bv_0_a);
                    aY.a().c(c_0.a_c_0_a().var_a_bv_0_a.var_a_o_0_a.cU, n3, 0);
                    return;
                }
                O o = new O("vSub");
                int n4 = 0;
                while (n4 < stringArray.length - 1) {
                    o.b(new bl_0(stringArray[n4 + 1], var_a_ai_0_b, 88821, object));
                    ++n4;
                }
                var_a_aD_a.a(o);
                return;
            }
            case 88821: {
                d_0.a_d_0_a("", 1, c_0.a_c_0_a().var_a_bv_0_a);
                int n5 = 0;
                aY.a().c(c_0.a_c_0_a().var_a_bv_0_a.var_a_o_0_a.cU, n5, ai_0.var_a_aD_a.nE);
                return;
            }
            case 88822: {
                d_0.a_d_0_a("", 1, c_0.a_c_0_a().var_a_bv_0_a);
                aY.a().c(c_0.a_c_0_a().var_a_bv_0_a.var_a_o_0_a.cU, ai_0.var_a_aD_a.nE, 0);
                return;
            }
            case 88823: {
                ai_0.f(a.aA.aX);
                return;
            }
            case 88824: {
                ai_0.f(a.aA.aY);
                return;
            }
            case 88825: {
                ai_0.h(a.aA.aZ);
                return;
            }
            case 88826: {
                ai_0.h(a.aA.ba);
                return;
            }
            case 88827: {
                ai_0.f(a.aA.bb);
                return;
            }
            case 88828: {
                ai_0.f(a.aA.bc);
                return;
            }
            case 88829: {
                String string = null.c.d();
                if (string.equals("")) {
                    return;
                }
                int n6 = 0;
                aY.a().e(string, n6);
                aU.dC();
                return;
            }
            case 88836: {
                ad_0 ad_02 = new ad_0();
                ad_02.c.af(6);
                ad_02.a(a.aA.bf, new bl_0(a.aA.cu, var_a_ai_0_b, 888361, null), 1);
            }
            case 88837: {
                String string = null.c.d();
                var_a_ak_0_a = null;
                aU.dE();
                try {
                    aY.a().V(Integer.parseInt(string.trim()));
                    return;
                }
                catch (Exception exception) {
                    return;
                }
            }
            case 88839: {
                String string = null.c.d();
                var_a_ak_0_a = null;
                aU.dE();
                if (string.length() >= 6 && !string.equals("")) {
                    try {
                        String string2 = a.aA.bt;
                        var_a_ah_0_a.a(string2, new bl_0(a.aA.cn, var_a_ai_0_b, 888391, string), new bl_0("", var_a_ai_0_b, 888391, string), new bl_0(a.aA.co, var_a_ai_0_b, 8882, null));
                        var_a_ah_0_a.dp();
                        return;
                    }
                    catch (Exception exception) {
                        ai_0.f(a.aA.be);
                        return;
                    }
                }
                ai_0.f(a.aA.bd);
                return;
            }
            case 100001: {
                aY.a().d((byte)0, (byte)-1);
                aU.dC();
                return;
            }
            case 100002: {
                if (var_a_au_0_a == null) {
                    var_a_au_0_a = new au_0();
                }
                au_0.dj();
                return;
            }
            case 100003: {
                return;
            }
            case 100004: {
                return;
            }
            case 100005: {
                if (c_0.a_c_0_a().var_int_w == 14) {
                    ai_0.f(a.aA.fh);
                    return;
                }
                aY.a().ec();
                return;
            }
            case 100006: {
                af.k(true);
                return;
            }
            case 100016: {
                aX.b(17, false);
                ai_0.cv();
                aX.fe = true;
                var_a_ak_0_a = null;
                aU.dE();
                break;
            }
            case 101024: {
                var_a_ak_0_a = null;
                aU.dE();
                return;
            }
            case 101025: {
                var_a_ak_0_a = null;
                aU.dE();
                if (aX.fh) {
                    var_a_aX_a.al();
                    return;
                }
                var_a_aX_a.dS();
                return;
            }
            case 101026: {
                af.k(true);
                return;
            }
            case 888361: {
                String string = null.c.d();
                var_a_ak_0_a = null;
                aU.dE();
                if (string.length() >= 6 && !string.equals("")) {
                    try {
                        aY.a().T(Integer.parseInt(string));
                        return;
                    }
                    catch (Exception exception) {
                        ai_0.f(a.aA.be);
                        return;
                    }
                }
                ai_0.f(a.aA.bd);
                return;
            }
            case 888391: {
                String string = (String)object;
                var_a_ak_0_a = null;
                aU.dE();
                aY.a().U(Integer.parseInt(string));
                return;
            }
            case 888392: {
                aY.a().c(4, ai_0.var_a_aD_a.nE, 0);
                return;
            }
            case 888393: {
                var_a_au_0_a.df();
                return;
            }
            case 888394: {
                var_a_ak_0_a = null;
                aU.dE();
                return;
            }
            case 888395: {
                if (!var_a_aG_a.equals(p_0.a) && !var_a_aG_a.equals(var_a_aX_a)) {
                    var_a_au_0_a.al();
                } else {
                    var_a_aX_a.al();
                }
                var_a_ak_0_a = null;
                aU.dE();
                return;
            }
            case 888396: {
                var_a_ak_0_a = null;
                aU.dE();
                return;
            }
            case 888397: {
                var_a_ak_0_a = null;
                aU.dE();
                return;
            }
        }
    }

    public static void cD() {
        cn = false;
        cm = false;
        cy = false;
        co = false;
        cq = false;
        am.a_am_a().var_long_aa = 0L;
        am.a_am_a().dx = false;
    }
}

