/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.D;
import a.O;
import a.a.ah;
import a.aA;
import a.aE;
import a.aG;
import a.aU;
import a.aY;
import a.aZ;
import a.aa_0;
import a.af;
import a.ai_0;
import a.am;
import a.aq_0;
import a.bE;
import a.bM;
import a.bP;
import a.bQ;
import a.ba;
import a.bd_0;
import a.bj_0;
import a.bl_0;
import a.bp_0;
import a.bw_0;
import a.c_0;
import a.d_0;
import a.e_0;
import a.l_0;
import a.q_0;
import a.u_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import javax.microedition.lcdui.Image;
import patch.GiftCodeInput;
import patch.GiftPlayerResolver;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.Store;

/*
 * Renamed from a.h
 */
public final class h_0
extends aG
implements aE {
    public static h_0 var_a_h_0_a;
    private e_0[] var_a_e_0_arr_a;
    byte var_byte_s = 0;
    private byte t;
    private int bS;
    private int bT;
    private int bU;
    private int bV;
    private int bW;
    private int bX;
    private int var_int_f;
    private int bY;
    int bZ;
    private int ca;
    private int cb;
    private int cc;
    private int cd;
    private int ce;
    private int cf;
    private int cg;
    private int ch = 0;
    private int ci = 0;
    private int k;
    private int cj;
    private int[] l;
    private int[] m;
    private int[] n;
    private int[] o;
    private short[] var_short_arr_f;
    private long y;
    private long z;
    private boolean aw;
    private boolean ax;
    private boolean ay;
    private short var_short_s;
    private static int ck;
    private static int[] var_int_arr_p;
    private static bM i;
    private static bM j;
    private static Image var_javax_microedition_lcdui_Image_p;
    private static Image q;
    public static boolean az;
    public static boolean aA;
    private byte[] e = new byte[]{19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 20};
    private byte[] var_byte_arr_f;
    private static final int CMD_GOLD = 9701;
    private static final int CMD_GEM = 9702;
    private static final int CMD_PICK_BASE = 9710;
    private static final int CMD_CANCEL = 9720;
    private static final int CMD_CLOSE = 9721;
    private static final long ROUND_MS = 60000L;
    private static final String STORE_BASE = "debt_minigame_v1";
    private static String loadedKey;
    private static boolean loaded;
    private static boolean active;
    private static int currency;
    private static long bet;
    private static int choice;
    private static long deadline;
    private static boolean inputPending;
    private static int inputCurrency;
    private static long pendingAmount;
    private static d_0 debtDialogue;
    private static bE debtHud;
    private static int debtLossStreak;
    private static String jackpotLoadedKey;
    private static boolean jackpotLoaded;
    private static int jackpotWins;
    private static long jackpotGoldSpent;
    private static long jackpotGemSpent;
    private static boolean jackpotAnnounced;

    static {
        az = false;
        aA = false;
    }

    public h_0() {
        byte[] byArray = new byte[12];
        byArray[3] = 1;
        byArray[4] = 1;
        byArray[5] = 1;
        byArray[6] = 2;
        byArray[7] = 2;
        byArray[8] = 2;
        byArray[9] = 3;
        byArray[10] = 3;
        byArray[11] = 3;
        this.var_byte_arr_f = byArray;
        int[] nArray = new int[3];
        var_int_arr_p = nArray;
        nArray[0] = 16;
        ck = ai_0.ka - 41;
        h_0.var_int_arr_p[1] = ai_0.jZ - 40;
        h_0.var_int_arr_p[2] = (var_int_arr_p[0] + var_int_arr_p[1]) / 2;
        Image image = af.b("/e/e_1.png");
        i = new bM(image, 30, 30);
        image = af.b("/e/e_0.png");
        j = new bM(image, 68, 65);
        image = af.b("/e/e_2.png");
        new bM(image, 66, 70);
        q = af.b("/e/nut2.png");
        var_javax_microedition_lcdui_Image_p = af.b("/e/nut3.png");
        this.cd = 230;
        this.cb = ai_0.kb - this.cd / 2;
        this.ce = 40;
        this.cc = -this.ce;
    }

    public static h_0 a_h_0_a() {
        if (var_a_h_0_a == null) {
            var_a_h_0_a = new h_0();
        }
        return var_a_h_0_a;
    }

    public final void a(short[] sArray, byte by2, int n2, short s) {
        if (sArray != null && sArray.length > 0) {
            int n3;
            this.var_int_f = c_0.a_c_0_a().var_int_q - 10;
            this.bS = ai_0.kc / 3 + 10;
            if (this.bS > 50) {
                this.bS = 50;
            }
            this.bT = 360;
            am.kZ = am.lh / 2;
            this.bU = am.la + ai_0.kc / 3 + 30;
            this.bX = 175;
            this.bV = 0;
            this.bW = 360 / this.bX;
            this.l = new int[this.bX];
            this.m = new int[this.bX];
            this.n = new int[this.bX];
            this.o = new int[this.bX];
            h_0 h_02 = this;
            if (!ai_0.cg) {
                n3 = 0;
                while (n3 < h_02.m.length) {
                    h_02.m[n3] = u_0.j(h_02.bS * u_0.d(h_02.bV) / 1024);
                    h_02.l[n3] = u_0.j(h_02.bS * u_0.e(h_02.bV) / 1024);
                    if (h_02.bV < 90) {
                        h_02.n[n3] = h_02.bT + h_02.l[n3];
                        h_02.o[n3] = h_02.bU - h_02.m[n3];
                    } else if (h_02.bV >= 90 && h_02.bV < 180) {
                        h_02.n[n3] = h_02.bT - h_02.l[n3];
                        h_02.o[n3] = h_02.bU - h_02.m[n3];
                    } else if (h_02.bV >= 180 && h_02.bV < 270) {
                        h_02.n[n3] = h_02.bT - h_02.l[n3];
                        h_02.o[n3] = h_02.bU + h_02.m[n3];
                    } else {
                        h_02.n[n3] = h_02.bT + h_02.l[n3];
                        h_02.o[n3] = h_02.bU + h_02.m[n3];
                    }
                    h_02.bV += h_02.bW;
                    ++n3;
                }
            }
            this.var_a_e_0_arr_a = new e_0[sArray.length];
            n3 = 0;
            while (n3 < this.var_a_e_0_arr_a.length) {
                this.var_a_e_0_arr_a[n3] = new e_0();
                this.var_a_e_0_arr_a[n3].eW = sArray[n3];
                this.var_a_e_0_arr_a[n3].eS = n3 * 25;
                this.var_a_e_0_arr_a[n3].eR = -999;
                this.var_a_e_0_arr_a[n3].eU = u_0.b(2, 5);
                this.var_a_e_0_arr_a[n3].eV = u_0.b(-1, 2);
                e_0 e_02 = this.var_a_e_0_arr_a[n3];
                this.var_a_e_0_arr_a[n3].j = new c_0();
                e_02.j.var_int_y = u_0.b(-999, -800);
                e_02.j.aB = -1;
                e_02.j.aD = -1;
                e_02.j.aC = -1;
                e_02.j.aE = -1;
                e_02.j.var_java_lang_String_h = "";
                e_02.j.var_long_d = 20L;
                e_02.j.var_long_c = 20L;
                ++n3;
            }
            this.ax = false;
            this.aw = false;
            this.ay = false;
            this.y = ai_0.var_long_P + (long)u_0.b(1000, 2000);
            this.var_byte_s = 0;
            this.bY = -1;
            this.bZ = -1;
            this.t = by2;
            this.cf = n2;
            this.cg = 0;
            c_0.a_c_0_a().b(470, 408, 1);
            c_0.a_c_0_a().var_int_x = -1;
            c_0.a_c_0_a().var_int_w = 1;
            this.ch = 0;
            this.ci = 0;
            this.k = 0;
            this.cj = 0;
            this.cc = -this.ce;
            this.var_short_s = s;
            this.ca = 0;
            this.am();
            this.al();
            aZ.a();
            ah.s(22, 50);
        }
    }

    public void a(int n2, Object object) {
        if (n2 == 9701) {
            h_0.openAmountInput(1);
            return;
        }
        if (n2 == 9702) {
            h_0.openAmountInput(2);
            return;
        }
        if (n2 >= 9711 && n2 <= 9716) {
            h_0.startRound(n2 - 9710);
            return;
        }
        if (n2 == 9720) {
            h_0.cancelRound();
            return;
        }
        if (n2 == 9721) {
            return;
        }
    }

    public final void void_d() {
        try {
            int n2;
            this.cg = this.cf * this.b();
            this.am();
            am.a_am_a().void_d();
            if (this.y - ai_0.var_long_P > 0L) {
                int n3 = 0;
                while (n3 < this.var_a_e_0_arr_a.length) {
                    this.var_a_e_0_arr_a[n3].eS += 2;
                    if (this.var_a_e_0_arr_a[n3].eS >= this.bX) {
                        this.var_a_e_0_arr_a[n3].eS = 0;
                    }
                    this.var_a_e_0_arr_a[n3].eO = this.n[this.var_a_e_0_arr_a[n3].eS];
                    this.var_a_e_0_arr_a[n3].eP = this.o[this.var_a_e_0_arr_a[n3].eS];
                    ++n3;
                }
                return;
            }
            if (this.var_byte_s == 0) {
                this.var_byte_s = 1;
            }
            if (this.var_byte_s == 1) {
                n2 = 0;
                while (n2 < this.var_a_e_0_arr_a.length) {
                    if (this.var_a_e_0_arr_a[n2].eR != -999 && !this.var_a_e_0_arr_a[n2].bc) {
                        if (this.var_a_e_0_arr_a[n2].eP < this.var_a_e_0_arr_a[n2].eR) {
                            if (this.var_a_e_0_arr_a[n2].eT < 0) {
                                this.var_a_e_0_arr_a[n2].eT = 0;
                            }
                            this.var_a_e_0_arr_a[n2].eP = this.var_a_e_0_arr_a[n2].eP + this.var_a_e_0_arr_a[n2].eT > this.var_a_e_0_arr_a[n2].eR ? this.var_a_e_0_arr_a[n2].eR : (this.var_a_e_0_arr_a[n2].eP += this.var_a_e_0_arr_a[n2].eT);
                            ++this.var_a_e_0_arr_a[n2].eT;
                        } else {
                            if (this.var_a_e_0_arr_a[n2].eT > 0) {
                                this.var_a_e_0_arr_a[n2].eT = 0;
                            }
                            this.var_a_e_0_arr_a[n2].eP += this.var_a_e_0_arr_a[n2].eT;
                            --this.var_a_e_0_arr_a[n2].eT;
                        }
                        if (this.var_a_e_0_arr_a[n2].eP == this.var_a_e_0_arr_a[n2].eR) {
                            l_0.b(new D(19, this.var_a_e_0_arr_a[n2].eO - 5, this.var_a_e_0_arr_a[n2].eP + 25, 2, 1, -1));
                            aZ.a();
                            ah.s(1, 10);
                            this.var_a_e_0_arr_a[n2].bc = true;
                            if (!this.ax) {
                                this.ax = true;
                            }
                        }
                    }
                    ++n2;
                }
            }
            if (this.var_byte_s == 2) {
                n2 = 0;
                while (n2 < this.var_a_e_0_arr_a.length) {
                    if (!this.var_a_e_0_arr_a[n2].bc) {
                        if (this.var_a_e_0_arr_a[n2].eP > -10) {
                            if (this.var_a_e_0_arr_a[n2].eT > 0) {
                                this.var_a_e_0_arr_a[n2].eT = 0;
                            }
                            this.var_a_e_0_arr_a[n2].eP += this.var_a_e_0_arr_a[n2].eT;
                            --this.var_a_e_0_arr_a[n2].eT;
                            this.var_a_e_0_arr_a[n2].eO += this.var_a_e_0_arr_a[n2].eU * this.var_a_e_0_arr_a[n2].eV;
                            this.var_a_e_0_arr_a[n2].eU -= 3;
                        }
                        if (this.var_a_e_0_arr_a[n2].eP == -10) {
                            this.var_a_e_0_arr_a[n2].bb = false;
                        }
                    }
                    ++n2;
                }
                ++this.ch;
                if (this.ch > this.e.length - 1) {
                    this.ch = this.e.length - 1;
                    this.aw = true;
                    aZ.a();
                    if (!this.ay && this.z - ai_0.var_long_P < 0L) {
                        aY.a().e((byte)2, (byte)(this.byte_a() + this.b()));
                        this.ay = true;
                    }
                }
                c_0.a_c_0_a().var_int_S = this.e[this.ch];
                ++this.ci;
                if (this.ci > 5) {
                    this.ci = 0;
                }
                this.k = this.var_byte_arr_f[this.ci];
            }
            if (this.var_byte_s == 3) {
                if (this.ci <= 5) {
                    this.ci = 5;
                }
                ++this.ci;
                if (this.ci > this.var_byte_arr_f.length - 1) {
                    this.ci = this.var_byte_arr_f.length - 1;
                    this.var_byte_s = (byte)4;
                    this.aw = false;
                    n2 = 0;
                    int n4 = 0;
                    while (n4 < this.var_a_e_0_arr_a.length) {
                        if (this.var_a_e_0_arr_a[n4].bc && !this.var_a_e_0_arr_a[n4].bd) {
                            this.var_a_e_0_arr_a[n4].eW = this.var_short_arr_f[n2];
                            this.var_a_e_0_arr_a[n4].bd = true;
                            ++n2;
                        }
                        ++n4;
                    }
                }
                this.k = this.var_byte_arr_f[this.ci];
            }
            if (this.var_byte_s == 4) {
                n2 = 0;
                while (n2 < this.var_a_e_0_arr_a.length) {
                    if (this.var_a_e_0_arr_a[n2].bb) {
                        this.var_a_e_0_arr_a[n2].eQ = c_0.a_c_0_a().var_int_p;
                    }
                    ++n2;
                }
                this.var_byte_s = (byte)5;
            }
            if (this.var_byte_s == 5) {
                ++this.cj;
                if (this.cc < ai_0.kc / 3) {
                    this.cc = this.cc + this.cj > ai_0.kc / 3 ? ai_0.kc / 3 : (this.cc += this.cj);
                }
                n2 = 0;
                while (n2 < this.var_a_e_0_arr_a.length) {
                    if (this.var_a_e_0_arr_a[n2].bb) {
                        if (this.var_a_e_0_arr_a[n2].eO < this.var_a_e_0_arr_a[n2].eQ) {
                            if (this.var_a_e_0_arr_a[n2].eU < 0) {
                                this.var_a_e_0_arr_a[n2].eU = 0;
                            }
                            this.var_a_e_0_arr_a[n2].eO = this.var_a_e_0_arr_a[n2].eO + this.var_a_e_0_arr_a[n2].eU > this.var_a_e_0_arr_a[n2].eQ ? this.var_a_e_0_arr_a[n2].eQ : (this.var_a_e_0_arr_a[n2].eO += this.var_a_e_0_arr_a[n2].eU);
                            ++this.var_a_e_0_arr_a[n2].eU;
                        } else {
                            if (this.var_a_e_0_arr_a[n2].eU > 0) {
                                this.var_a_e_0_arr_a[n2].eU = 0;
                            }
                            this.var_a_e_0_arr_a[n2].eO += this.var_a_e_0_arr_a[n2].eU;
                            --this.var_a_e_0_arr_a[n2].eU;
                        }
                        if (this.var_a_e_0_arr_a[n2].eO == this.var_a_e_0_arr_a[n2].eQ) {
                            this.var_a_e_0_arr_a[n2].bb = false;
                        }
                    }
                    ++n2;
                }
                return;
            }
        }
        catch (Exception exception) {
            System.out.println("-upd--null: " + exception.toString());
        }
    }

    public final void ak() {
        if (!aU.eV) {
            if (ai_0.cj && !bw_0.a().fO && !ai_0.var_a_aD_a.ew) {
                int n2;
                h_0 h_02 = this;
                if (this.var_byte_s == 1 && ai_0.cn) {
                    n2 = 0;
                    while (n2 < h_02.var_a_e_0_arr_a.length) {
                        if (ai_0.a(h_02.var_a_e_0_arr_a[n2].eO - 20 - am.kZ, h_02.var_a_e_0_arr_a[n2].eP - 10 - am.la, 30, 30) && ai_0.cn && ai_0.co) {
                            h_02.d(n2);
                        }
                        ++n2;
                    }
                }
                if (ai_0.cn) {
                    n2 = 0;
                    while (n2 < var_int_arr_p.length) {
                        if (ai_0.a(var_int_arr_p[n2], ck, 36, 36) && ai_0.cn && ai_0.co) {
                            if (az && n2 != 2) break;
                            h_02.e(n2);
                        }
                        ++n2;
                    }
                }
            }
            if (az && !ai_0.var_boolean_arr_d[0]) {
                ai_0.cx();
                ai_0.cw();
            }
            if (ai_0.var_boolean_arr_d[0]) {
                this.e(2);
            }
            int n3 = 1;
            while (n3 < 8) {
                if (ai_0.var_boolean_arr_d[n3]) {
                    ai_0.var_boolean_arr_d[n3] = false;
                    this.d(n3 - 1);
                }
                ++n3;
            }
            if (ai_0.var_boolean_arr_d[12]) {
                ai_0.var_boolean_arr_d[12] = false;
                this.e(0);
            }
            if (ai_0.var_boolean_arr_d[13]) {
                ai_0.var_boolean_arr_d[13] = false;
                this.e(1);
            }
            ai_0.cw();
        }
    }

    private void d(int n2) {
        if (!this.var_a_e_0_arr_a[n2].bc) {
            long l2;
            aZ.a();
            ah.s(0, 30);
            long l3 = l2 = this.t == 0 ? c_0.a_c_0_a().var_long_l : (long)c_0.a_c_0_a().int_h();
            if (this.byte_a() >= this.ca && l2 < (long)(this.cg + this.cf)) {
                String string = String.valueOf(a.aA.aw) + " " + (this.t == 0 ? a.aA.cD : a.aA.cE);
                am.var_a_R_a.a(string, 0);
            } else {
                this.bY = n2;
                this.var_a_e_0_arr_a[this.bY].eR = this.var_int_f + u_0.b(-3, 3);
            }
        }
    }

    private void e(int n2) {
        this.bZ = n2;
        if (this.bZ == 2) {
            if (az = !az) {
                new Thread(new bQ(this)).start();
            } else {
                aA = true;
            }
        } else if (n2 == 0) {
            if (this.var_byte_s < 2) {
                if (this.byte_a() + this.b() > 0) {
                    this.var_byte_s = (byte)2;
                    aZ.a();
                    ah.s(23, 20);
                    c_0.a_c_0_a().void_a(am.var_a_bo_0_arr_a[13], 0);
                    this.z = ai_0.var_long_P + (long)u_0.b(2000, 3000);
                    return;
                }
            } else if (this.cc == ai_0.kc / 3) {
                aY.a().e(this.t, (byte)0);
                return;
            }
        } else {
            if (az) {
                this.an();
            }
            am.a_am_a().dF = false;
            am.a_am_a().al();
        }
    }

    public final void a(q_0 q_02) {
        try {
            int n2;
            am.a_am_a().a(q_02);
            q_02.e(-am.kZ, -am.la);
            q_02.e(0, ai_0.ko);
            int n3 = 0;
            while (n3 < this.var_a_e_0_arr_a.length) {
                if (this.var_a_e_0_arr_a[n3].bb && this.var_a_e_0_arr_a[n3].eP > this.var_a_e_0_arr_a[n3].eR - 20) {
                    q_02.a(ba.bN, this.var_a_e_0_arr_a[n3].eO, this.var_a_e_0_arr_a[n3].eR + 7, 3);
                }
                ++n3;
            }
            n3 = 0;
            while (n3 < this.var_a_e_0_arr_a.length) {
                if (this.var_a_e_0_arr_a[n3].bb) {
                    aq_0.b(q_02, this.var_a_e_0_arr_a[n3].eW, this.var_a_e_0_arr_a[n3].eO, this.var_a_e_0_arr_a[n3].eP, 0, 3);
                }
                ++n3;
            }
            if (this.aw) {
                if (i != null) {
                    n3 = c_0.a_c_0_a().var_int_p - h_0.i.tL - 28;
                    n2 = 0;
                    while (n2 < ai_0.jZ / h_0.i.tL + 1) {
                        i.a(this.k, n3 - n2 * (h_0.i.tL - 1), c_0.a_c_0_a().var_int_q - h_0.i.tM / 2 - 12 + 2, 0, 0, q_02);
                        ++n2;
                    }
                }
                if (j != null) {
                    n3 = c_0.a_c_0_a().var_int_p - h_0.j.tL - 10;
                    j.a(this.k, n3 - 5, c_0.a_c_0_a().var_int_q - h_0.j.tM / 2 - 12, 0, 0, q_02);
                }
            }
            am.au(q_02);
            n3 = ai_0.jZ - 240;
            q_02.p(13524492);
            q_02.e(n3, 0, 240, 15);
            q_02.a(aa_0.var_javax_microedition_lcdui_Image_ag, n3 + 11, 8, 3);
            q_02.a(aa_0.var_javax_microedition_lcdui_Image_ai, n3 + 90, 7, 3);
            bP.n.a(q_02, c_0.a_c_0_a().var_java_lang_String_e, n3 + 24, 2, 0, bP.o);
            bP.n.a(q_02, c_0.a_c_0_a().var_java_lang_String_f, n3 + 100, 2, 0, bP.o);
            q_02.a(aa_0.var_javax_microedition_lcdui_Image_aj, n3 + 150, 8, 3);
            bP.n.a(q_02, c_0.a_c_0_a().var_java_lang_String_g, n3 + 160, 2, 0, bP.o);
            q_02.a(aa_0.var_javax_microedition_lcdui_Image_ah, n3 + 200, 8, 3);
            bP.n.a(q_02, String.valueOf(this.ca), n3 + 210, 2, 0, bP.o);
            if (this.var_byte_s < 4) {
                n3 = ai_0.jZ - 140;
                q_02.p(11837316);
                q_02.e(n3, 15, 140, 15);
                if (this.t == 0) {
                    q_02.a(aa_0.var_javax_microedition_lcdui_Image_ag, n3 + 21, 23, 3);
                } else {
                    q_02.a(aa_0.var_javax_microedition_lcdui_Image_aj, n3 + 21, 22, 3);
                    q_02.a(aa_0.var_javax_microedition_lcdui_Image_ai, n3 + 18, 22, 3);
                }
                bP.p.a(q_02, "-" + this.cg, n3 + 30, 17, 0, bP.o);
                q_02.a(aa_0.var_javax_microedition_lcdui_Image_ah, n3 + 80, 22, 3);
                bP.p.a(q_02, "-" + this.byte_a(), n3 + 90, 17, 0, bP.o);
            }
            q_02.a(am.aK, var_int_arr_p[0], ck, 0);
            if (this.bZ == 0) {
                q_02.a(am.aL, var_int_arr_p[0], ck, 0);
            }
            if (this.var_byte_s < 3) {
                aq_0.b(q_02, 540, var_int_arr_p[0] + 14, ck + 14, 0, bp_0.se);
            } else {
                q_02.a(q, var_int_arr_p[0] + 14 - 10, ck + 14 - 10, 0);
            }
            q_02.a(am.aK, var_int_arr_p[1], ck, 0);
            if (this.bZ == 1) {
                q_02.a(am.aL, var_int_arr_p[1], ck, 0);
            }
            q_02.a(var_javax_microedition_lcdui_Image_p, var_int_arr_p[1] + 14 - 10, ck + 14 - 10, 0);
            if (this.var_byte_s > 3) {
                bd_0.c(this.cb, this.cc, this.cd, this.ce, q_02);
                n2 = ai_0.kb - this.var_short_arr_f.length * 30 / 2;
                int n4 = 0;
                while (n4 < this.var_short_arr_f.length) {
                    aq_0.b(q_02, this.var_short_arr_f[n4], n2 + 5 + n4 * 30, this.cc + 10, 0, 0);
                    ++n4;
                }
            }
            if (az) {
                q_02.a(am.aL, (var_int_arr_p[0] + var_int_arr_p[1]) / 2, ck, 0);
            } else {
                q_02.a(am.aK, (var_int_arr_p[0] + var_int_arr_p[1]) / 2, ck, 0);
            }
            aq_0.b(q_02, 4387, (var_int_arr_p[0] + var_int_arr_p[1]) / 2 + 14, ck + 14, 0, bp_0.se);
        }
        catch (Exception exception) {
            System.out.println("-paint--null: " + exception.toString());
        }
    }

    public final void a(short[] sArray) {
        this.var_byte_s = (byte)3;
        this.var_short_arr_f = sArray;
    }

    public final void al() {
        am.cH = true;
        am.a_am_a().dF = true;
        super.al();
    }

    private byte byte_a() {
        byte by2 = 0;
        int n2 = 0;
        while (n2 < this.var_a_e_0_arr_a.length) {
            if (this.var_a_e_0_arr_a[n2].bc) {
                by2 = (byte)(by2 + 1);
            }
            ++n2;
        }
        if (by2 > this.ca) {
            by2 = (byte)this.ca;
        }
        return by2;
    }

    private byte b() {
        byte by2 = 0;
        int n2 = 0;
        while (n2 < this.var_a_e_0_arr_a.length) {
            if (this.var_a_e_0_arr_a[n2].bc) {
                by2 = (byte)(by2 + 1);
            }
            ++n2;
        }
        if ((by2 = (byte)(by2 - this.byte_a())) <= 0) {
            by2 = 0;
        }
        return by2;
    }

    private void am() {
        int n2 = 0;
        while (n2 < c_0.a_c_0_a().var_a_ab_arr_a.length) {
            if (c_0.a_c_0_a().var_a_ab_arr_a[n2] != null && c_0.a_c_0_a().var_a_ab_arr_a[n2].a.aj == this.var_short_s) {
                this.ca = c_0.a_c_0_a().var_a_ab_arr_a[n2].jk;
                return;
            }
            ++n2;
        }
    }

    public final void an() {
        az = false;
        this.bZ = -1;
        aA = false;
    }

    static void a(h_0 h_02, int n2) {
        h_02.d(n2);
    }

    static void a(h_0 h_02) {
        if (h_02.var_byte_s < 2) {
            if (h_02.byte_a() + h_02.b() > 0) {
                h_02.var_byte_s = (byte)2;
                aZ.a();
                ah.s(23, 20);
                c_0.a_c_0_a().void_a(am.var_a_bo_0_arr_a[13], 0);
                h_02.z = ai_0.var_long_P + (long)u_0.b(2000, 3000);
                return;
            }
        } else if (h_02.cc == ai_0.kc / 3) {
            aY.a().e(h_02.t, (byte)0);
        }
    }

    private static Object player() {
        try {
            return GiftPlayerResolver.current();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static long getGold(Object object) throws Exception {
        return object.getClass().getField("bS").getLong(object);
    }

    private static void setGold(Object object, long l2) throws Exception {
        object.getClass().getField("bS").setLong(object, l2);
    }

    private static int getGem(Object object) throws Exception {
        return object.getClass().getField("xv").getInt(object);
    }

    private static void setGem(Object object, int n2) throws Exception {
        object.getClass().getField("xv").setInt(object, n2);
    }

    private static String stateKey() {
        try {
            return PlayerScope.key(STORE_BASE);
        }
        catch (Throwable throwable) {
            return STORE_BASE;
        }
    }

    private static synchronized void ensureLoaded() {
        String string = h_0.stateKey();
        if (loaded && string != null && string.equals(loadedKey)) {
            return;
        }
        loaded = true;
        loadedKey = string;
        h_0.clearStateMemory();
        try {
            byte[] byArray = Store.read(string);
            if (byArray == null || byArray.length < 20) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readUnsignedByte() != 1) {
                return;
            }
            active = dataInputStream.readBoolean();
            currency = dataInputStream.readUnsignedByte();
            bet = dataInputStream.readLong();
            choice = dataInputStream.readUnsignedByte();
            deadline = dataInputStream.readLong();
            if (!active || currency != 1 && currency != 2 || bet <= 0L || choice < 1 || choice > 6 || deadline <= 0L) {
                h_0.clearStateMemory();
            }
        }
        catch (Throwable throwable) {
            h_0.clearStateMemory();
        }
    }

    private static void clearStateMemory() {
        active = false;
        currency = 0;
        bet = 0L;
        choice = 0;
        deadline = 0L;
    }

    private static synchronized void persist() {
        try {
            String string;
            loadedKey = string = h_0.stateKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeBoolean(active);
            dataOutputStream.writeByte(currency);
            dataOutputStream.writeLong(bet);
            dataOutputStream.writeByte(choice);
            dataOutputStream.writeLong(deadline);
            dataOutputStream.flush();
            Store.write(string, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static synchronized void clearPersisted() {
        h_0.clearStateMemory();
        try {
            Store.write(h_0.stateKey(), new byte[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void saveAndRefresh(Object object) {
        Object object2;
        GenericDeclaration genericDeclaration;
        Class<?> clazz;
        if (object == null) {
            return;
        }
        try {
            clazz = Class.forName("a.a.H");
            genericDeclaration = Class.forName("a.a.x");
            object2 = ((Class)genericDeclaration).getMethod("b", clazz, Boolean.TYPE);
            ((Method)object2).invoke(null, object, Boolean.TRUE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            clazz = Class.forName("a.a.r");
            genericDeclaration = clazz.getMethod("a", new Class[0]);
            object2 = ((Method)genericDeclaration).invoke(null, new Object[0]);
            if (object2 != null) {
                clazz.getMethod("fL", new Class[0]).invoke(object2, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void message(String string) {
        try {
            ai_0.f(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void open() {
        h_0.ensureLoaded();
        if (active) {
            if (ServerGameClock.nowMillis() >= deadline) {
                h_0.resolveNow();
                return;
            }
            h_0.showWaitingMenu();
            return;
        }
        O o = new O("Ch\u00e0o m\u1eebng \u0111\u1ebfn v\u1edbi v\u1ee1 n\u1ee3, b\u1ea1n mu\u1ed1n \u0111\u1eb7t c\u01b0\u1ee3c b\u1eb1ng g\u00ec?");
        o.b(new bl_0("B\u1eb1ng v\u00e0ng", h_0.a_h_0_a(), 9701, null));
        o.b(new bl_0("B\u1eb1ng ng\u1ecdc", h_0.a_h_0_a(), 9702, null));
        ai_0.var_a_aD_a.a(o);
        h_0.showDebtDialogue("Ch\u00e0o m\u1eebng \u0111\u1ebfn v\u1edbi v\u1ee1 n\u1ee3, b\u1ea1n mu\u1ed1n \u0111\u1eb7t c\u01b0\u1ee3c b\u1eb1ng g\u00ec?");
    }

    private static void openAmountInput(int n2) {
        if (active) {
            h_0.showWaitingMenu();
            return;
        }
        inputCurrency = n2;
        inputPending = true;
        pendingAmount = 0L;
        String string = n2 == 1 ? "Nh\u1eadp s\u1ed1 v\u00e0ng mu\u1ed1n c\u01b0\u1ee3c" : "Nh\u1eadp s\u1ed1 ng\u1ecdc mu\u1ed1n c\u01b0\u1ee3c";
        try {
            Class<?> clazz = Class.forName("a.a.J");
            Class<?> clazz2 = Class.forName("java.lang.String");
            clazz.getMethod("tmPrompt", clazz2, clazz2).invoke(null, string, "Nh\u1eadp s\u1ed1 l\u01b0\u1ee3ng");
        }
        catch (Throwable throwable) {
            inputPending = false;
            h_0.message("Kh\u00f4ng th\u1ec3 m\u1edf \u00f4 nh\u1eadp s\u1ed1 l\u01b0\u1ee3ng.");
        }
    }

    public static synchronized boolean handleInput(byte[] byArray) {
        if (!inputPending) {
            try {
                return GiftCodeInput.handleInput(byArray);
            }
            catch (Throwable throwable) {
                return false;
            }
        }
        inputPending = false;
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readUnsignedByte() != 1) {
                h_0.message("D\u1eef li\u1ec7u nh\u1eadp kh\u00f4ng h\u1ee3p l\u1ec7.");
                return true;
            }
            String string = dataInputStream.readUTF();
            if (dataInputStream.available() != 0) {
                h_0.message("D\u1eef li\u1ec7u nh\u1eadp kh\u00f4ng h\u1ee3p l\u1ec7.");
                return true;
            }
            long l2 = h_0.parsePositiveLong(string);
            Object object = h_0.player();
            if (object == null) {
                h_0.message("Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt hi\u1ec7n t\u1ea1i.");
                return true;
            }
            if (inputCurrency == 1) {
                if (l2 > h_0.getGold(object)) {
                    h_0.message("B\u1ea1n kh\u00f4ng \u0111\u1ee7 v\u00e0ng \u0111\u1ec3 \u0111\u1eb7t c\u01b0\u1ee3c.");
                    return true;
                }
            } else if (inputCurrency == 2) {
                if (l2 > Integer.MAX_VALUE || l2 > (long)h_0.getGem(object)) {
                    h_0.message("B\u1ea1n kh\u00f4ng \u0111\u1ee7 ng\u1ecdc \u0111\u1ec3 \u0111\u1eb7t c\u01b0\u1ee3c.");
                    return true;
                }
            } else {
                h_0.message("Lo\u1ea1i t\u00e0i nguy\u00ean kh\u00f4ng h\u1ee3p l\u1ec7.");
                return true;
            }
            pendingAmount = l2;
            h_0.showNumberMenu();
            return true;
        }
        catch (Throwable throwable) {
            h_0.message("Ch\u1ec9 \u0111\u01b0\u1ee3c nh\u1eadp s\u1ed1 nguy\u00ean l\u1edbn h\u01a1n 0.");
            return true;
        }
    }

    private static long parsePositiveLong(String string) throws Exception {
        if (string == null) {
            throw new Exception();
        }
        if ((string = string.trim()).length() == 0 || string.length() > 18) {
            throw new Exception();
        }
        long l2 = 0L;
        for (int i = 0; i < string.length(); ++i) {
            char c2 = string.charAt(i);
            if (c2 < '0' || c2 > '9') {
                throw new Exception();
            }
            int n2 = c2 - 48;
            if (l2 > (Long.MAX_VALUE - (long)n2) / 10L) {
                throw new Exception();
            }
            l2 = l2 * 10L + (long)n2;
        }
        if (l2 <= 0L) {
            throw new Exception();
        }
        return l2;
    }

    private static void showNumberMenu() {
        if (pendingAmount > 0L && (inputCurrency == 1 || inputCurrency == 2)) {
            O o = new O("H\u00e3y ch\u1ecdn 1 trong 6 s\u1ed1");
            for (int i = 1; i <= 6; ++i) {
                o.b(new bl_0(String.valueOf(i), h_0.a_h_0_a(), 9710 + i, null));
            }
            ai_0.var_a_aD_a.a(o);
            h_0.showDebtDialogue("H\u00e3y ch\u1ecdn 1 trong 6 s\u1ed1");
            return;
        }
    }

    private static boolean deductBet(Object object, int n2, long l2) {
        try {
            if (object == null || l2 <= 0L) {
                return false;
            }
            if (n2 == 1) {
                long l3 = h_0.getGold(object);
                if (l3 < l2) {
                    return false;
                }
                h_0.setGold(object, l3 - l2);
                return true;
            }
            if (n2 == 2) {
                if (l2 > Integer.MAX_VALUE) {
                    return false;
                }
                int n3 = h_0.getGem(object);
                if (n3 < (int)l2) {
                    return false;
                }
                h_0.setGem(object, n3 - (int)l2);
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static synchronized void startRound(int n2) {
        if (active) {
            h_0.showWaitingMenu();
            return;
        }
        if (n2 < 1 || n2 > 6 || pendingAmount <= 0L || inputCurrency != 1 && inputCurrency != 2) {
            h_0.message("C\u01b0\u1ee3c kh\u00f4ng h\u1ee3p l\u1ec7.");
            return;
        }
        Object object = h_0.player();
        if (object == null) {
            h_0.message("Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt hi\u1ec7n t\u1ea1i.");
            return;
        }
        int n3 = inputCurrency;
        long l2 = pendingAmount;
        if (!h_0.deductBet(object, n3, l2)) {
            h_0.message(n3 == 1 ? "B\u1ea1n kh\u00f4ng \u0111\u1ee7 v\u00e0ng \u0111\u1ec3 \u0111\u1eb7t c\u01b0\u1ee3c." : "B\u1ea1n kh\u00f4ng \u0111\u1ee7 ng\u1ecdc \u0111\u1ec3 \u0111\u1eb7t c\u01b0\u1ee3c.");
            return;
        }
        currency = n3;
        bet = l2;
        choice = n2;
        deadline = ServerGameClock.nowMillis() + 60000L;
        active = true;
        pendingAmount = 0L;
        inputCurrency = 0;
        h_0.persist();
        h_0.saveAndRefresh(object);
        h_0.message(new StringBuilder().append("\u0110\u00e3 \u0111\u1eb7t c\u01b0\u1ee3c s\u1ed1 ").append(n2).append(". Mr. Hollywood s\u1ebd \u0111\u01b0a ra k\u1ebft qu\u1ea3 sau 60 gi\u00e2y.").toString());
    }

    private static long remainingMillis() {
        long l2 = deadline - ServerGameClock.nowMillis();
        return l2 < 0L ? 0L : l2;
    }

    private static String clockText() {
        long l2 = (h_0.remainingMillis() + 999L) / 1000L;
        if (l2 > 60L) {
            l2 = 60L;
        }
        String string = l2 < 10L ? new StringBuilder().append("0").append(l2).toString() : String.valueOf(l2);
        return new StringBuilder().append("V\u1ee1 n\u1ee3 00:").append(string).toString();
    }

    private static void showWaitingMenu() {
        O o = new O("Mr. Hollywood \u0111ang \u0111\u01b0a ra 1 con s\u1ed1");
        o.b(new bl_0("H\u1ee7y c\u01b0\u1ee3c", h_0.a_h_0_a(), 9720, null));
        o.b(new bl_0("\u0110\u00f3ng", h_0.a_h_0_a(), 9721, null));
        ai_0.var_a_aD_a.a(o);
        h_0.showDebtDialogue("Mr. Hollywood \u0111ang \u0111\u01b0a ra 1 con s\u1ed1");
    }

    private static void refund(Object object) {
        try {
            if (object == null || bet <= 0L) {
                return;
            }
            if (currency == 1) {
                h_0.setGold(object, h_0.safeAddLong(h_0.getGold(object), bet));
            } else if (currency == 2) {
                h_0.setGem(object, h_0.safeAddInt(h_0.getGem(object), bet));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static synchronized void cancelRound() {
        h_0.ensureLoaded();
        if (!active) {
            return;
        }
        if (ServerGameClock.nowMillis() >= deadline) {
            h_0.resolveNow();
            return;
        }
        Object object = h_0.player();
        if (object == null) {
            h_0.message("Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt hi\u1ec7n t\u1ea1i.");
            return;
        }
        h_0.refund(object);
        h_0.clearPersisted();
        h_0.saveAndRefresh(object);
        h_0.message("\u0110\u00e3 h\u1ee7y c\u01b0\u1ee3c v\u00e0 ho\u00e0n l\u1ea1i to\u00e0n b\u1ed9 t\u00e0i nguy\u00ean.");
    }

    private static long payout(long l2) {
        if (l2 <= 0L) {
            return 0L;
        }
        if (l2 > 485440633518672410L) {
            return Long.MAX_VALUE;
        }
        return l2 * 19L / 10L;
    }

    private static long safeAddLong(long l2, long l3) {
        if (l3 > 0L && l2 > Long.MAX_VALUE - l3) {
            return Long.MAX_VALUE;
        }
        long l4 = l2 + l3;
        return l4 < 0L ? Long.MAX_VALUE : l4;
    }

    private static int safeAddInt(int n2, long l2) {
        long l3 = (long)n2 + l2;
        if (l3 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (l3 < 0L) {
            return 0;
        }
        return (int)l3;
    }

    private static synchronized void resolveNow() {
        int n2;
        boolean bl2;
        h_0.ensureLoaded();
        if (!active) {
            return;
        }
        Object object = h_0.player();
        if (object == null) {
            return;
        }
        boolean bl3 = bl2 = u_0.b(0, 9) == 0;
        int n3 = bl2 ? choice : ((n2 = u_0.b(1, 5)) >= choice ? n2 + 1 : n2);
        long l2 = 0L;
        try {
            if (bl2) {
                l2 = h_0.payout(bet);
                if (currency == 1) {
                    h_0.setGold(object, h_0.safeAddLong(h_0.getGold(object), l2));
                } else if (currency == 2) {
                    h_0.setGem(object, h_0.safeAddInt(h_0.getGem(object), l2));
                }
            }
        }
        catch (Throwable throwable) {
            return;
        }
        int n4 = currency;
        long l3 = bet;
        int n5 = choice;
        h_0.jackpotRecord(bl2, n4, l3);
        h_0.clearPersisted();
        h_0.saveAndRefresh(object);
        if (bl2) {
            h_0.serverChat(new StringBuilder().append("Mr. Hollywood \u0111\u01b0a ra s\u1ed1 ").append(n3).append(". B\u1ea1n \u0111\u00e3 ch\u1ecdn \u0111\u00fang s\u1ed1 ").append(n5).append(" v\u00e0 nh\u1eadn x1.9: ").append(l2).append(n4 == 1 ? " v\u00e0ng." : " ng\u1ecdc.").toString());
        } else {
            h_0.serverChat(new StringBuilder().append("Mr. Hollywood \u0111\u01b0a ra s\u1ed1 ").append(n3).append(". B\u1ea1n \u0111\u00e3 ch\u1ecdn s\u1ed1 ").append(n5).append(" v\u00e0 m\u1ea5t ").append(l3).append(n4 == 1 ? " v\u00e0ng." : " ng\u1ecdc.").toString());
        }
        h_0.worldChatResult(bl2);
    }

    public static synchronized void tick() {
        if (!(debtDialogue == null || ai_0.var_a_aD_a != null && ai_0.var_a_aD_a.ew)) {
            h_0.clearDebtDialogue();
        }
        h_0.ensureLoaded();
        if (active && ServerGameClock.nowMillis() >= deadline) {
            h_0.resolveNow();
        }
        h_0.syncDebtHud();
    }

    public static synchronized void paint(q_0 q_02) {
    }

    private static void showDebtDialogue(String string) {
        h_0.clearDebtDialogue();
        debtDialogue = d_0.a_d_0_a(string, 100000, null);
    }

    private static void serverChat(String string) {
        am am2 = am.var_a_am_a;
        if (am2 != null) {
            am2.i(string);
        } else {
            ai_0.f(string);
        }
    }

    private static void clearDebtDialogue() {
        if (debtDialogue != null) {
            bj_0.as.a(debtDialogue);
            bj_0.au.a(debtDialogue);
            if (c_0.var_a_d_0_a == debtDialogue) {
                c_0.var_a_d_0_a = null;
            }
            debtDialogue = null;
        }
    }

    private static void removeDebtHud() {
        if (debtHud != null) {
            if (am.var_a_O_aa != null) {
                am.var_a_O_aa.a(debtHud);
            }
            debtHud = null;
        }
    }

    private static void syncDebtHud() {
        h_0.ensureLoaded();
        if (!active) {
            h_0.removeDebtHud();
        } else if (am.var_a_O_aa != null) {
            int n2 = (int)((h_0.remainingMillis() + 999L) / 1000L);
            if (n2 < 0) {
                n2 = 0;
            }
            if (n2 > 60) {
                n2 = 60;
            }
            if (debtHud == null) {
                debtHud = new bE();
            }
            if (!am.var_a_O_aa.contains(debtHud)) {
                am.var_a_O_aa.b(debtHud);
            }
            if (h_0.debtHud.tj * 60 + h_0.debtHud.ti != n2) {
                debtHud.a((byte)-110, "V\u1ee1 n\u1ee3: ", n2);
            }
        }
    }

    private static void worldChatResult(boolean bl2) {
        String string;
        if (bl2) {
            debtLossStreak = 0;
            string = "|0|U\u1ea7y, l\u00e0m tay n\u1eefa g\u1ea5p \u0111\u00f4i \u0111i";
        } else {
            if (debtLossStreak < 4) {
                ++debtLossStreak;
            }
            string = debtLossStreak == 1 ? "|0|ti\u1ebfp t\u1ee5c \u0111i, b\u1ea1n s\u1ee3 \u00e0" : (debtLossStreak == 2 ? "|0|th\u00f4i \u0111\u1ee7 r\u1ed3i, d\u1eebng l\u1ea1i \u0111i" : (debtLossStreak == 3 ? "|0|b\u1ecf \u0111i, nh\u00e0 c\u00f2n ba m\u1eb9 gi\u00e0" : "|0|l\u1ea1y b\u1ed1"));
        }
        if (am.var_a_R_b != null) {
            c_0 c_02 = new c_0();
            c_02.var_java_lang_String_h = "Mr. Hollywood";
            c_02.aA = -1;
            c_02.aB = 1627;
            c_02.aC = 1629;
            c_02.aD = 1628;
            c_02.var_int_y = -39177;
            am.var_a_R_b.a(string, c_02, true);
        }
    }

    private static String jackpotStateKey() {
        try {
            return PlayerScope.key("debt_jackpot_progress_v1");
        }
        catch (Throwable throwable) {
            return "debt_jackpot_progress_v1";
        }
    }

    private static void jackpotResetMemory() {
        jackpotWins = 0;
        jackpotGoldSpent = 0L;
        jackpotGemSpent = 0L;
        jackpotAnnounced = false;
    }

    private static synchronized void jackpotEnsureLoaded() {
        String string = h_0.jackpotStateKey();
        if (jackpotLoaded && string != null && string.equals(jackpotLoadedKey)) {
            return;
        }
        jackpotLoaded = true;
        jackpotLoadedKey = string;
        h_0.jackpotResetMemory();
        try {
            byte[] byArray = Store.read(string);
            if (byArray == null || byArray.length < 22) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readUnsignedByte() != 1) {
                return;
            }
            jackpotWins = dataInputStream.readInt();
            jackpotGoldSpent = dataInputStream.readLong();
            jackpotGemSpent = dataInputStream.readLong();
            jackpotAnnounced = dataInputStream.readBoolean();
            if (jackpotWins < 0) {
                jackpotWins = 0;
            }
            if (jackpotGoldSpent < 0L) {
                jackpotGoldSpent = 0L;
            }
            if (jackpotGemSpent < 0L) {
                jackpotGemSpent = 0L;
            }
        }
        catch (Throwable throwable) {
            h_0.jackpotResetMemory();
        }
    }

    private static synchronized void jackpotPersist() {
        try {
            String string;
            jackpotLoadedKey = string = h_0.jackpotStateKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeInt(jackpotWins);
            dataOutputStream.writeLong(jackpotGoldSpent);
            dataOutputStream.writeLong(jackpotGemSpent);
            dataOutputStream.writeBoolean(jackpotAnnounced);
            dataOutputStream.flush();
            Store.write(string, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long jackpotSafeAdd(long l2, long l3) {
        if (l3 <= 0L) {
            return l2;
        }
        if (l2 > Long.MAX_VALUE - l3) {
            return Long.MAX_VALUE;
        }
        return l2 + l3;
    }

    private static boolean jackpotQualifiedNoLoad() {
        return jackpotWins >= 3 && jackpotGoldSpent >= 20000000000L && jackpotGemSpent >= 100000L;
    }

    public static synchronized boolean jackpotEligible() {
        h_0.jackpotEnsureLoaded();
        return h_0.jackpotQualifiedNoLoad();
    }

    private static synchronized void jackpotRecord(boolean bl2, int n2, long l2) {
        boolean bl3;
        boolean bl4;
        h_0.jackpotEnsureLoaded();
        if (l2 > 0L) {
            if (n2 == 1) {
                jackpotGoldSpent = h_0.jackpotSafeAdd(jackpotGoldSpent, l2);
            } else if (n2 == 2) {
                jackpotGemSpent = h_0.jackpotSafeAdd(jackpotGemSpent, l2);
            }
        }
        if (bl2 && jackpotWins < Integer.MAX_VALUE) {
            ++jackpotWins;
        }
        boolean bl5 = bl4 = (bl3 = h_0.jackpotQualifiedNoLoad()) && !jackpotAnnounced;
        if (bl4) {
            jackpotAnnounced = true;
        }
        h_0.jackpotPersist();
        if (bl4) {
            h_0.jackpotWorldChat();
        }
    }

    private static void jackpotWorldChat() {
        if (am.var_a_R_b != null) {
            c_0 c_02 = new c_0();
            c_02.var_java_lang_String_h = "Mr. Hollywood";
            c_02.aA = -1;
            c_02.aB = 1627;
            c_02.aD = 1628;
            c_02.aC = 1629;
            c_02.var_int_y = -39177;
            am.var_a_R_b.a("|0|B\u1ea1n \u0111\u00e3 \u0111\u1ee7 \u0111i\u1ec1u ki\u1ec7n. Giftcode: jackpot", c_02, true);
        }
    }
}

