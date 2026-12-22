/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.O;
import a.af;
import a.ai_0;
import a.am;
import a.aq_0;
import a.ba;
import a.bt_0;
import a.q_0;
import a.u_0;
import javax.microedition.lcdui.Image;

public final class G {
    public static O t = new O("vBG Effect");
    private int[] var_int_arr_O;
    private int[] var_int_arr_P;
    private int[] var_int_arr_Q;
    private int[] var_int_arr_R;
    private static int[] var_int_arr_S;
    private int eX;
    private int eY;
    private int eZ;
    private int fa;
    private int fb;
    private int fc;
    private int fd;
    private int fe;
    private int ff;
    private boolean be;
    private static Image G;
    private static Image H;
    private static Image I;
    private static Image J;
    private static Image K;
    private static Image L;
    private static Image M;
    private static Image N;
    private int[] var_int_arr_T;
    private int fg;
    public int fh;
    private boolean[] b;
    private int[] var_int_arr_U;
    private int[] V;
    private boolean[] c;
    private int fi;
    private int fj;
    private static int fk;
    private static Image var_javax_microedition_lcdui_Image_O;
    private static Image var_javax_microedition_lcdui_Image_P;
    private static Image var_javax_microedition_lcdui_Image_Q;
    private static Image var_javax_microedition_lcdui_Image_R;
    public static short B;
    private static Image var_javax_microedition_lcdui_Image_S;
    public static boolean bf;
    private static boolean bg;
    public static int fl;
    private static Image var_javax_microedition_lcdui_Image_T;
    private static Image var_javax_microedition_lcdui_Image_U;
    private static int fm;
    private static int fn;
    public static int fo;
    private static int fp;
    private int[] W;
    private int[] X;

    static {
        fk = 16;
        var_javax_microedition_lcdui_Image_O = af.b("/mainImage/myTexture2dwater1.png");
        var_javax_microedition_lcdui_Image_P = af.b("/mainImage/myTexture2dwater2.png");
        var_javax_microedition_lcdui_Image_S = null;
    }

    public static void aC() {
        ba.qg = 0;
    }

    public static boolean u() {
        int n2 = 0;
        while (n2 < t.size()) {
            G g = (G)t.elementAt(n2);
            if (g.fh == 0 || g.fh == 12) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    private G(int n2) {
        int[] nArray = new int[6];
        nArray[1] = 1;
        nArray[2] = 2;
        nArray[3] = 1;
        this.W = nArray;
        this.fh = n2;
        switch (this.fh) {
            case 0: 
            case 12: {
                if (G == null) {
                    G = af.javax_microedition_lcdui_Image_a("/bg/mua.png");
                }
                if (H == null) {
                    H = af.javax_microedition_lcdui_Image_a("/bg/mua1.png");
                }
                if (I == null) {
                    I = af.javax_microedition_lcdui_Image_a("/bg/mua2.png");
                }
                this.fg = u_0.b(ai_0.jZ / 3, ai_0.jZ / 2);
                this.var_int_arr_O = new int[this.fg];
                this.var_int_arr_P = new int[this.fg];
                this.var_int_arr_Q = new int[this.fg];
                this.var_int_arr_R = new int[this.fg];
                this.var_int_arr_T = new int[this.fg];
                this.V = new int[this.fg];
                this.var_int_arr_U = new int[this.fg];
                this.b = new boolean[this.fg];
                this.c = new boolean[this.fg];
                int n3 = 0;
                while (n3 < this.fg) {
                    this.var_int_arr_P[n3] = u_0.b(-10, ai_0.ka + 100) + am.la;
                    this.var_int_arr_O[n3] = u_0.b(-10, ai_0.jZ + 300) + am.kZ;
                    this.V[n3] = u_0.b(0, 1);
                    this.var_int_arr_Q[n3] = -12;
                    this.var_int_arr_R[n3] = 12;
                    this.var_int_arr_T[n3] = u_0.b(1, 3);
                    this.b[n3] = false;
                    if (this.var_int_arr_T[n3] == 2 && n3 % 2 == 0) {
                        this.b[n3] = true;
                    }
                    this.c[n3] = false;
                    this.var_int_arr_U[n3] = u_0.b(1, 2);
                    ++n3;
                }
                return;
            }
            case 1: 
            case 2: 
            case 5: 
            case 6: 
            case 7: 
            case 11: 
            case 15: {
                if (this.fh == 1) {
                    K = af.javax_microedition_lcdui_Image_a("/bg/lacay.png");
                    fk = 10;
                }
                if (this.fh == 2) {
                    K = af.javax_microedition_lcdui_Image_a("/bg/lacay2.png");
                    fk = 18;
                }
                if (this.fh == 5) {
                    K = af.javax_microedition_lcdui_Image_a("/bg/lacay3.png");
                    fk = 14;
                }
                if (this.fh == 6) {
                    K = af.javax_microedition_lcdui_Image_a("/bg/lacay4.png");
                    fk = 14;
                }
                if (this.fh == 7) {
                    K = af.javax_microedition_lcdui_Image_a("/bg/lacay5.png");
                    fk = 12;
                }
                if (this.fh == 11) {
                    K = af.javax_microedition_lcdui_Image_a("/bg/tuyet.png");
                }
                if (this.fh == 15) {
                    if (aq_0.a[11120] == null) {
                        aq_0.B(11120);
                    }
                    fk = 16;
                }
                this.fg = u_0.b(15, 25);
                if (this.fh == 11) {
                    this.fg = 100;
                }
                this.var_int_arr_O = new int[this.fg];
                this.var_int_arr_P = new int[this.fg];
                this.var_int_arr_Q = new int[this.fg];
                this.var_int_arr_R = new int[this.fg];
                this.V = new int[this.fg];
                this.var_int_arr_U = new int[this.fg];
                this.c = new boolean[this.fg];
                int n4 = 0;
                while (n4 < this.fg) {
                    this.var_int_arr_O[n4] = u_0.b(-10, ba.pM + 10);
                    this.var_int_arr_P[n4] = u_0.b(0, ba.pN);
                    this.var_int_arr_U[n4] = u_0.b(0, 1);
                    this.V[n4] = u_0.b(0, 1);
                    this.var_int_arr_Q[n4] = u_0.b(-3, 3);
                    this.var_int_arr_R[n4] = u_0.b(1, 4);
                    if (this.fh == 11) {
                        this.var_int_arr_U[n4] = u_0.b(0, 2);
                        this.var_int_arr_Q[n4] = u_0.j(u_0.b(1, 3));
                        this.var_int_arr_R[n4] = u_0.j(u_0.b(1, 3));
                    }
                    if (this.fh == 15) {
                        this.var_int_arr_U[n4] = u_0.b(0, 2);
                        this.var_int_arr_Q[n4] = u_0.j(u_0.b(1, 3));
                        this.var_int_arr_R[n4] = u_0.j(u_0.b(1, 3));
                    }
                    ++n4;
                }
                return;
            }
            case 3: {
                ai_0.cv = true;
                return;
            }
            case 4: {
                this.fg = u_0.b(5, 10);
                if (J == null) {
                    J = af.javax_microedition_lcdui_Image_a("/bg/sao.png");
                }
                this.var_int_arr_O = new int[this.fg];
                this.var_int_arr_P = new int[this.fg];
                this.var_int_arr_U = new int[this.fg];
                this.V = new int[this.fg];
                this.X = new int[this.fg];
                int n5 = 0;
                while (n5 < this.fg) {
                    this.var_int_arr_O[n5] = u_0.b(0, ai_0.jZ);
                    this.var_int_arr_P[n5] = u_0.b(0, 50);
                    this.X[n5] = n5 % 2 == 0 ? 0 : (n5 % 3 == 0 ? 1 : (n5 % 4 == 0 ? 2 : 3));
                    this.V[n5] = u_0.b(0, 10);
                    ++n5;
                }
                return;
            }
            case 8: {
                this.fe = u_0.b(100, 300);
                if (L == null) {
                    L = af.javax_microedition_lcdui_Image_a("/bg/ship.png");
                }
                if (M == null) {
                    M = af.javax_microedition_lcdui_Image_a("/bg/fire1.png");
                }
                if (N == null) {
                    N = af.javax_microedition_lcdui_Image_a("/bg/fire2.png");
                }
                this.be = false;
                this.aE();
                return;
            }
            case 9: {
                if (var_javax_microedition_lcdui_Image_Q == null) {
                    var_javax_microedition_lcdui_Image_Q = af.javax_microedition_lcdui_Image_a("/bg/cham-tron1.png");
                }
                if (var_javax_microedition_lcdui_Image_R == null) {
                    var_javax_microedition_lcdui_Image_R = af.javax_microedition_lcdui_Image_a("/bg/cham-tron2.png");
                }
                this.eX = 20;
                this.var_int_arr_O = new int[this.eX];
                this.var_int_arr_P = new int[this.eX];
                var_int_arr_S = new int[this.eX];
                this.var_int_arr_Q = new int[this.eX];
                int n6 = 0;
                while (n6 < this.eX) {
                    this.var_int_arr_O[n6] = u_0.j(u_0.b(0, ai_0.jZ));
                    this.var_int_arr_P[n6] = u_0.j(u_0.b(10, 80));
                    a.G.var_int_arr_S[n6] = u_0.j(u_0.b(1, 3));
                    this.var_int_arr_Q[n6] = var_int_arr_S[n6];
                    ++n6;
                }
                return;
            }
            case 10: {
                this.eX = 30;
                this.var_int_arr_O = new int[this.eX];
                this.var_int_arr_P = new int[this.eX];
                var_int_arr_S = new int[this.eX];
                this.var_int_arr_Q = new int[this.eX];
                n2 = 0;
                int n7 = 0;
                while (n7 < this.eX) {
                    this.var_int_arr_O[n7] = u_0.j(u_0.b(0, ai_0.jZ)) + am.kZ;
                    if (++n2 > this.eX / 2) {
                        this.var_int_arr_P[n7] = u_0.j(u_0.b(20, 60));
                        a.G.var_int_arr_S[n7] = 10;
                    } else {
                        this.var_int_arr_P[n7] = u_0.j(u_0.b(0, 20));
                        a.G.var_int_arr_S[n7] = 7;
                    }
                    this.var_int_arr_Q[n7] = var_int_arr_S[n7] / 2 - 2;
                    ++n7;
                }
                return;
            }
            case 13: {
                if (u_0.j(u_0.b(0, 2)) != 0) break;
                bg = u_0.j(u_0.b(0, 2)) == 0;
                fl = u_0.j(u_0.b(2, 5));
                a.G.aD();
                return;
            }
            case 14: {
                if (u_0.j(u_0.b(0, 2)) != 0) break;
                bf = true;
                a.G.aD();
            }
        }
    }

    private static void aD() {
        if (af.jK == 1) {
            var_javax_microedition_lcdui_Image_T = null;
            var_javax_microedition_lcdui_Image_U = null;
        } else if (ai_0.cg) {
            var_javax_microedition_lcdui_Image_T = null;
            var_javax_microedition_lcdui_Image_U = null;
        } else {
            if (fl > 0) {
                if (var_javax_microedition_lcdui_Image_T == null) {
                    var_javax_microedition_lcdui_Image_T = af.b("/bg/fog1.png");
                    fm = var_javax_microedition_lcdui_Image_T.getWidth();
                }
            } else {
                var_javax_microedition_lcdui_Image_T = null;
            }
            if (!bf) {
                var_javax_microedition_lcdui_Image_U = null;
            } else {
                if (var_javax_microedition_lcdui_Image_U == null) {
                    var_javax_microedition_lcdui_Image_U = af.b("/bg/fog0.png");
                }
                fp = 287;
            }
        }
    }

    private static void q(q_0 q_02) {
        if (af.jK != 1 && !ai_0.cg && fl != 0 && var_javax_microedition_lcdui_Image_T != null) {
            int n2 = 0;
            while (n2 < fl) {
                q_02.a(var_javax_microedition_lcdui_Image_T, (float)ai_0.aC[n2], (float)ai_0.aD[n2], 3);
                ++n2;
            }
        }
    }

    public static void r(q_0 q_02) {
        if (af.jK != 1 && !ai_0.cg && bf && var_javax_microedition_lcdui_Image_U != null) {
            int n2 = fn;
            while (n2 < ba.pM) {
                if (n2 >= am.kZ - fp) {
                    q_02.a(var_javax_microedition_lcdui_Image_U, (float)n2, (float)fo, 0);
                }
                n2 += fp;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private void aE() {
        block5: {
            block6: {
                block4: {
                    var1_1 = am.kZ;
                    var2_2 = am.la;
                    this.fa = u_0.b(1, 3);
                    this.be = false;
                    this.ff = u_0.b(3, 5);
                    if (this.fa != 1) break block4;
                    this.eY = -50;
                    this.eZ = u_0.b(var2_2, ai_0.ka - 100 + var2_2);
                    var3_3 = this;
                    var4_4 = 0;
                    break block5;
                }
                if (this.fa != 2) break block6;
                this.eY = ba.pM + 50;
                this.eZ = u_0.b(var2_2, ai_0.ka - 100 + var2_2);
                var3_3 = this;
                ** GOTO lbl-1000
            }
            if (this.fa == 3) {
                this.eY = u_0.b(var1_1 + 50, ai_0.jZ - 50 + var1_1);
                this.eZ = -50;
                var1_1 = u_0.b(0, 2);
                this.fb = var1_1 == 0 ? 0 : 2;
                return;
            }
            if (this.fa != 4) {
                return;
            }
            this.eY = u_0.b(var1_1 + 50, ai_0.jZ - 50 + var1_1);
            this.eZ = ba.pN + 50;
            var1_1 = u_0.b(0, 2);
            var3_3 = this;
            if (var1_1 == 0) {
                var4_4 = 0;
            } else lbl-1000:
            // 2 sources

            {
                var4_4 = 2;
            }
        }
        var3_3.fb = var4_4;
    }

    public static void m(int n2) {
        if (!ai_0.cg) {
            G g = new G(n2);
            t.b(g);
        }
    }

    public static void d(int n2, int n3) {
        G g = new G(10);
        new G(10).fj = n2;
        g.fi = n3;
        t.b(g);
    }

    public static void s(q_0 q_02) {
        int n2 = 0;
        while (n2 < t.size()) {
            G g = (G)t.elementAt(n2);
            q_0 q_03 = q_02;
            G g2 = g;
            if (g.fh == 10) {
                q_02.p(g2.fj);
                int n3 = 0;
                while (n3 < g2.eX) {
                    q_03.a(n3 < g2.eX / 2 ? var_javax_microedition_lcdui_Image_P : var_javax_microedition_lcdui_Image_O, g2.var_int_arr_O[n3], g2.var_int_arr_P[n3] + g2.fi, 0);
                    ++n3;
                }
                if (B != 0 && var_javax_microedition_lcdui_Image_S == null) {
                    var_javax_microedition_lcdui_Image_S = aq_0.a[a.G.B].V;
                }
                if (var_javax_microedition_lcdui_Image_S != null) {
                    n3 = 0;
                    while (n3 < g2.eX / 2) {
                        q_03.a(var_javax_microedition_lcdui_Image_S, g2.var_int_arr_O[n3], g2.var_int_arr_P[n3] + g2.fi, 0);
                        ++n3;
                    }
                }
            }
            ++n2;
        }
    }

    public static void t(q_0 q_02) {
        int n2 = 0;
        while (n2 < t.size()) {
            G g = (G)t.elementAt(n2);
            switch (g.fh) {
                case 8: {
                    int n3;
                    q_02.a(L, 0, 0, L.getWidth(), L.getHeight(), g.fb, g.eY, g.eZ, 3);
                    if (g.fa != 1 && g.fa != 2) {
                        n3 = g.fb == 0 ? 11 : -11;
                        q_02.a(N, 0, g.fc * 18, 8, 18, g.fb, g.eY + n3, g.eZ + 22, 3);
                        break;
                    }
                    n3 = g.fb == 0 ? -25 : 25;
                    q_02.a(M, 0, g.fc << 3, 20, 8, g.fb, g.eY + n3, g.eZ + 5, 3);
                    break;
                }
                case 13: {
                    if (!bg) break;
                    a.G.q(q_02);
                }
            }
            ++n2;
        }
    }

    public static void u(q_0 q_02) {
        int n2 = 0;
        while (n2 < t.size()) {
            G g = (G)t.elementAt(n2);
            q_0 q_03 = q_02;
            G g2 = g;
            try {
                switch (g2.fh) {
                    case 0: 
                    case 12: {
                        int n3 = 0;
                        while (n3 < g2.fg) {
                            if (g2.var_int_arr_T[n3] == 2 && g2.var_int_arr_O[n3] >= am.kZ && g2.var_int_arr_O[n3] <= ai_0.jZ + am.kZ && g2.var_int_arr_P[n3] >= am.la && g2.var_int_arr_P[n3] <= ai_0.ka + am.la) {
                                if (g2.c[n3]) {
                                    q_03.a(G, 0, 10 * g2.var_int_arr_U[n3], 13, 10, 0, g2.var_int_arr_O[n3], g2.var_int_arr_P[n3] - 10, 0);
                                } else {
                                    q_03.a(H, g2.var_int_arr_O[n3], g2.var_int_arr_P[n3], 0);
                                }
                            }
                            ++n3;
                        }
                        break;
                    }
                    case 1: 
                    case 2: 
                    case 5: 
                    case 6: 
                    case 7: 
                    case 11: 
                    case 15: {
                        if (g2.fh == 15) {
                            if (aq_0.a[11120] != null && aq_0.a[11120].V != null) {
                                K = aq_0.a[11120].V;
                            }
                            if (K == null) break;
                        }
                        Image image = K;
                        if (g2.fh == 11) {
                            fk = 5;
                        }
                        try {
                            int n4 = 0;
                            while (n4 < g2.fg) {
                                if (n4 % 3 == 0 && g2.var_int_arr_O[n4] >= am.kZ && g2.var_int_arr_O[n4] <= ai_0.jZ + am.kZ && g2.var_int_arr_P[n4] >= am.la && g2.var_int_arr_P[n4] <= ai_0.ka + am.la && image != null) {
                                    q_03.a(image, 0, fk * g2.var_int_arr_U[n4], image.getWidth(), fk, 0, g2.var_int_arr_O[n4], g2.var_int_arr_P[n4], 0);
                                }
                                ++n4;
                            }
                            break;
                        }
                        catch (Exception exception) {}
                    }
                    default: {
                        break;
                    }
                    case 13: {
                        if (!bg) {
                            a.G.q(q_03);
                        }
                        break;
                    }
                }
            }
            catch (Exception exception) {}
            ++n2;
        }
    }

    public static void v(q_0 q_02) {
        int n2 = 0;
        while (n2 < t.size()) {
            int n3;
            G g = (G)t.elementAt(n2);
            q_0 q_03 = q_02;
            G g2 = g;
            q_02.e(-q_02.i(), -q_02.j());
            if (g2.fh == 4) {
                n3 = 0;
                while (n3 < g2.fg) {
                    q_03.a(J, 0, 16 * g2.var_int_arr_U[n3], 16, 16, 0, g2.var_int_arr_O[n3], g2.var_int_arr_P[n3], 0);
                    ++n3;
                }
            }
            if (g2.fh == 9) {
                q_03.p(0xFFFFFF);
                n3 = 0;
                while (n3 < g2.eX) {
                    q_03.a(var_int_arr_S[n3] == 1 ? var_javax_microedition_lcdui_Image_Q : var_javax_microedition_lcdui_Image_R, g2.var_int_arr_O[n3], g2.var_int_arr_P[n3], 3);
                    ++n3;
                }
            }
            ++n2;
        }
    }

    public static void w(q_0 q_02) {
        int n2 = 0;
        while (n2 < t.size()) {
            G g = (G)t.elementAt(n2);
            q_0 q_03 = q_02;
            G g2 = g;
            switch (g.fh) {
                case 0: {
                    q_02.p(10742731);
                    int n3 = 0;
                    while (n3 < g2.fg) {
                        if (g2.var_int_arr_T[n3] != 2 && g2.var_int_arr_O[n3] >= am.kZ && g2.var_int_arr_O[n3] <= ai_0.jZ + am.kZ && g2.var_int_arr_P[n3] >= am.la && g2.var_int_arr_P[n3] <= ai_0.ka + am.la) {
                            q_03.a(I, g2.var_int_arr_O[n3], g2.var_int_arr_P[n3], 0);
                        }
                        ++n3;
                    }
                    break;
                }
                case 1: 
                case 2: 
                case 5: 
                case 6: 
                case 7: 
                case 11: 
                case 15: {
                    if (g2.fh == 15) {
                        if (aq_0.a[11120] != null && aq_0.a[11120].V != null) {
                            K = aq_0.a[11120].V;
                        }
                        if (K == null) break;
                    }
                    Image image = K;
                    q_03 = q_02;
                    if (g2.fh == 11) {
                        fk = 5;
                    }
                    try {
                        int n4 = 0;
                        while (n4 < g2.fg) {
                            if (n4 % 3 != 0 && g2.var_int_arr_O[n4] >= am.kZ && g2.var_int_arr_O[n4] <= ai_0.jZ + am.kZ && g2.var_int_arr_P[n4] >= am.la && g2.var_int_arr_P[n4] <= ai_0.ka + am.la && image != null) {
                                q_03.a(image, 0, fk * g2.var_int_arr_U[n4], image.getWidth(), fk, 0, g2.var_int_arr_O[n4], g2.var_int_arr_P[n4], 0);
                            }
                            ++n4;
                        }
                        break;
                    }
                    catch (Exception exception) {}
                }
            }
            ++n2;
        }
    }

    public static void aF() {
        int n2 = 0;
        while (n2 < t.size()) {
            G g = (G)t.elementAt(n2);
            try {
                switch (g.fh) {
                    case 0: 
                    case 12: {
                        int n3 = 0;
                        while (n3 < g.fg) {
                            if (n3 % 3 != 0 && g.fh != 12 && ba.c(g.var_int_arr_O[n3], g.var_int_arr_P[n3] - ai_0.ko, 2)) {
                                g.c[n3] = true;
                            }
                            if (n3 % 3 == 0 && g.var_int_arr_P[n3] > ai_0.ka + am.la) {
                                g.var_int_arr_O[n3] = u_0.b(-10, ai_0.jZ + 300) + am.kZ;
                                g.var_int_arr_P[n3] = u_0.b(-100, 0) + am.la;
                            }
                            if (!g.c[n3]) {
                                g.var_int_arr_P[n3] = g.var_int_arr_P[n3] + g.var_int_arr_R[n3];
                                g.var_int_arr_O[n3] = g.var_int_arr_O[n3] + g.var_int_arr_Q[n3];
                            }
                            if (g.c[n3]) {
                                int n4 = n3;
                                g.V[n4] = g.V[n4] + 1;
                                if (g.V[n3] > 2) {
                                    int n5 = n3;
                                    g.var_int_arr_U[n5] = g.var_int_arr_U[n5] + 1;
                                    g.V[n3] = 0;
                                    if (g.var_int_arr_U[n3] > 1) {
                                        g.var_int_arr_U[n3] = 0;
                                        g.c[n3] = false;
                                        g.var_int_arr_O[n3] = u_0.b(-10, ai_0.jZ + 300) + am.kZ;
                                        g.var_int_arr_P[n3] = u_0.b(-100, 0) + am.la;
                                    }
                                }
                            }
                            ++n3;
                        }
                        break;
                    }
                    case 1: 
                    case 2: 
                    case 5: 
                    case 6: 
                    case 7: 
                    case 11: 
                    case 15: {
                        int n6;
                        int n3 = 0;
                        while (n3 < g.fg) {
                            if (n3 % 3 != 0 && ba.c(g.var_int_arr_O[n3], g.var_int_arr_P[n3] + (ba.pO == 15 ? 10 : 0), 2)) {
                                g.c[n3] = true;
                            }
                            if (n3 % 3 == 0 && g.var_int_arr_P[n3] > ba.pN) {
                                g.var_int_arr_O[n3] = u_0.b(-10, ba.pM + 50);
                                g.var_int_arr_P[n3] = u_0.b(-50, 0);
                            }
                            if (g.c[n3]) {
                                int n7 = n3;
                                g.V[n7] = g.V[n7] + 1;
                                if (g.V[n3] == 100) {
                                    g.V[n3] = 0;
                                    g.var_int_arr_O[n3] = u_0.b(-10, ba.pM + 50);
                                    g.var_int_arr_P[n3] = u_0.b(-50, 0);
                                    g.c[n3] = false;
                                }
                            } else {
                                n6 = 0;
                                while (n6 < bt_0.ao.size()) {
                                    bt_0 bt_02 = (bt_0)bt_0.ao.elementAt(n6);
                                    if (bt_02 != null && bt_02.fK && g.var_int_arr_O[n3] < bt_02.sA + 80 && g.var_int_arr_O[n3] > bt_02.sA - 80 && g.var_int_arr_P[n3] < bt_02.sB + 80 && g.var_int_arr_P[n3] > bt_02.sB - 80) {
                                        g.var_int_arr_O[n3] = g.var_int_arr_O[n3] + (g.var_int_arr_O[n3] < bt_02.sA ? -10 : 10);
                                    }
                                    ++n6;
                                }
                                g.var_int_arr_P[n3] = g.var_int_arr_P[n3] + g.var_int_arr_R[n3];
                                g.var_int_arr_O[n3] = g.var_int_arr_O[n3] + g.var_int_arr_Q[n3];
                                int n8 = n3;
                                g.V[n8] = g.V[n8] + 1;
                                if (g.V[n3] > (g.fh != 2 ? 2 : 4)) {
                                    if (g.fh != 11 && g.fh != 15) {
                                        int n9 = n3;
                                        g.var_int_arr_U[n9] = g.var_int_arr_U[n9] + 1;
                                    }
                                    g.V[n3] = 0;
                                    if (g.var_int_arr_U[n3] > 3) {
                                        g.var_int_arr_U[n3] = 0;
                                    }
                                }
                            }
                            ++n3;
                        }
                    }
                    default: {
                        break;
                    }
                    case 4: {
                        int n3 = 0;
                        while (n3 < g.fg) {
                            int n10 = n3;
                            g.V[n10] = g.V[n10] + 1;
                            if (g.V[n3] > 10) {
                                int n11 = n3;
                                g.X[n11] = g.X[n11] + 1;
                                g.V[n3] = 0;
                                if (g.X[n3] > 5) {
                                    g.X[n3] = 0;
                                }
                                g.var_int_arr_U[n3] = g.W[g.X[n3]];
                            }
                            ++n3;
                        }
                        break;
                    }
                    case 8: {
                        ++g.fd;
                        if (g.fd == 3) {
                            g.fd = 0;
                            ++g.fc;
                            if (g.fc > 1) {
                                g.fc = 0;
                            }
                        }
                        if (ai_0.jW % g.fe == 0) {
                            g.be = true;
                        }
                        if (g.be) {
                            if (g.fa == 1) {
                                g.eY += g.ff;
                                if (g.eY > ba.pM + 50) {
                                    g.aE();
                                }
                            } else if (g.fa == 2) {
                                g.eY -= g.ff;
                                if (g.eY < -50) {
                                    g.aE();
                                }
                            } else if (g.fa == 3) {
                                g.eZ += g.ff;
                                if (g.eZ > ba.pN + 50) {
                                    g.aE();
                                }
                            } else if (g.fa == 4) {
                                g.eZ -= g.ff;
                                if (g.eZ < -50) {
                                    g.aE();
                                }
                            }
                        }
                        break;
                    }
                    case 9: {
                        int n3 = 0;
                        while (n3 < g.eX) {
                            g.var_int_arr_O[n3] = g.var_int_arr_O[n3] - g.var_int_arr_Q[n3];
                            if (g.var_int_arr_O[n3] < -g.var_int_arr_Q[n3]) {
                                a.G.var_int_arr_S[n3] = u_0.j(u_0.b(1, 3));
                                g.var_int_arr_Q[n3] = var_int_arr_S[n3];
                                g.var_int_arr_O[n3] = ai_0.jZ + g.var_int_arr_Q[n3];
                            }
                            ++n3;
                        }
                        break;
                    }
                    case 10: {
                        int n3 = 0;
                        while (n3 < g.eX) {
                            g.var_int_arr_O[n3] = g.var_int_arr_O[n3] - g.var_int_arr_Q[n3];
                            if (g.var_int_arr_O[n3] < -g.var_int_arr_Q[n3] + am.kZ) {
                                g.var_int_arr_O[n3] = ai_0.jZ + g.var_int_arr_Q[n3] + am.kZ;
                            }
                            ++n3;
                        }
                        break;
                    }
                    case 13: {
                        int n6;
                        int n3;
                        if (af.jK != 1 && !ai_0.cg && fl > 0) {
                            n3 = ai_0.var_a_aG_a == am.a_am_a() ? ba.pM : am.kZ + ai_0.jZ;
                            n6 = 0;
                            while (n6 < fl) {
                                int n12 = n6 + 1;
                                ai_0.aC[n6] = ai_0.aC[n6] - n12;
                                if (ai_0.aC[n6] < -fm) {
                                    ai_0.aC[n6] = n3 + 100;
                                }
                                ++n6;
                            }
                        }
                        break;
                    }
                    case 14: {
                        if (af.jK != 1 && !ai_0.cg && bf && --fn < -fp) {
                            fn = 0;
                        }
                        break;
                    }
                }
            }
            catch (Exception exception) {}
            ++n2;
        }
    }
}

