/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.O;
import a.aA;
import a.aE;
import a.aG;
import a.aX;
import a.aZ;
import a.aa_0;
import a.af;
import a.ai_0;
import a.am;
import a.am_0;
import a.at_0;
import a.aw_0;
import a.bP;
import a.ba;
import a.bl_0;
import a.m;
import a.q_0;
import a.u_0;
import a.x_0;
import javax.microedition.lcdui.Image;
import patch.ServerGameClock;

/*
 * Renamed from a.Y
 */
public final class y_0
extends aG
implements aE {
    private int gH = 0;
    private O x = new O("");
    private bl_0 k;
    private int gI;
    private int gJ;
    private int gK;
    private int gL;
    private int gM;
    private bl_0 l;
    private bl_0 var_a_bl_0_m;
    private static String Q = "area_select";
    private boolean bn;
    public boolean bo;
    private am_0 a;
    private byte L = 0;
    private byte M = 0;
    private byte N = 0;
    private bl_0 var_a_bl_0_n;
    private boolean bp;
    private int gN;
    private int gO;
    private int gP;
    private int gQ;
    private int gR;
    private int gS;
    private int gT;
    private int gU;
    private int gV;
    private int gW;
    private int gX;
    private int gY;
    private int gZ;
    private int ha;
    private int hb;
    private int hc;
    private int hd;
    private int he;
    private int hf;
    private int hg;
    private int hh;
    private int hi;
    private int hj;
    private int hk;
    private int hl;
    private int hm;
    private int hn;
    private int ho = 15;
    private String[] var_java_lang_String_arr_m;
    private String[] var_java_lang_String_arr_n;
    private String[] o;
    private String R;
    private static Image[] b;
    public static boolean bq;

    public final void al() {
        aZ.a();
        super.al();
        if (b == null) {
            b = new Image[3];
            int n2 = 0;
            while (n2 < b.length) {
                y_0.b[n2] = af.b("/iconHead_" + n2 + ".png");
                ++n2;
            }
        }
        this.gH = aX.pw;
        this.gL = 1;
        this.gM = 1;
        if (ai_0.cj) {
            if (x_0.byte_arr_a(Q) == null) {
                this.bn = true;
                this.var_a_bl_0_n = new bl_0(aA.cs, this, 999, null);
                this.var_a_bl_0_n.tH = ai_0.kb - 38;
                this.var_a_bl_0_n.tI = ai_0.kc + 50;
                this.x = new O("");
                this.x.b(this.var_a_bl_0_n);
                this.hh = ai_0.kc - 30;
                this.hi = 70;
                this.hj = 20;
            } else {
                this.bn = false;
                this.aU();
                this.f(this.L, this.N);
            }
        }
        if (!this.bo && !this.bn) {
            this.l = new bl_0(this.var_java_lang_String_arr_m[0], this, 98, null);
            this.l.tH = 0;
            this.l.tI = 0;
            this.var_a_bl_0_m = new bl_0(this.var_java_lang_String_arr_m[1], this, 97, null);
            this.var_a_bl_0_m.tH = 50;
            this.var_a_bl_0_m.tI = 0;
            this.x = new O("");
            this.x.b(this.l);
            this.x.b(this.var_a_bl_0_m);
            this.aR();
        }
    }

    public y_0() {
        String[] stringArray = new String[]{"Ti\u1ebfng Vi\u1ec7t", "English", "Indo"};
        this.var_java_lang_String_arr_m = new String[]{"VI\u1ec6T NAM", "GLOBAL"};
        this.var_java_lang_String_arr_n = new String[]{"M\u00e1y ch\u1ee7 ti\u00eau chu\u1ea9n", "M\u00e1y ch\u1ee7 Super"};
        this.o = new String[]{"M\u00e1y ch\u1ee7 ti\u00eau chu\u1ea9n:\nTi\u1ebfn tr\u00ecnh game b\u00ecnh th\u01b0\u1eddng.", "M\u00e1y ch\u1ee7 Super:\n -Kh\u00f4ng th\u1ec3 giao d\u1ecbch v\u00e0ng.\n x3 S\u1ee9c m\u1ea1nh\n x3 Ti\u1ec1m n\u0103ng\n x3 V\u00e0ng\n x3 V\u1eadt ph\u1ea9m kh\u00e1c"};
        this.R = "Ch\u1ec9 hi\u1ec7n th\u1ecb m\u00e1y ch\u1ee7 \u0111\u00e3 ch\u01a1i.";
        byte by2 = (byte)(ServerGameClock.nowMillis() % 9L);
        ba.pX = by2;
        if (by2 == 5 || ba.pX == 6) {
            ba.pX = 4;
        }
        am.l(-1, -1);
        am.kZ = 100;
        am.la = 200;
    }

    private void aR() {
        this.gH = aX.pw;
        this.gK = 5;
        this.gI = 90;
        this.gJ = aG.nX;
        this.gL = 2;
        if (this.x.size() > 2) {
            this.gL = ai_0.jZ / (this.gI + this.gK);
        }
        this.gM = this.x.size() / this.gL + (this.x.size() % this.gL == 0 ? 0 : 1);
        int n2 = 0;
        while (n2 < this.x.size()) {
            bl_0 bl_02 = (bl_0)this.x.elementAt(n2);
            if (bl_02 != null) {
                int n3 = ai_0.kb - this.gL * (this.gI + this.gK) / 2;
                int n4 = ai_0.kc - this.gM * (this.gJ + this.gK) / 2;
                bl_02.tH = n3 += n2 % this.gL * (this.gI + this.gK);
                bl_02.tI = n4 += n2 / this.gL * (this.gJ + this.gK);
                bl_02.tJ = this.gI;
            }
            ++n2;
        }
    }

    public final void void_d() {
        if (++am.kZ > ai_0.jZ * 3 + 100) {
            am.kZ = 100;
        }
        if (!this.bo) {
            int n2 = 0;
            while (n2 < this.x.size()) {
                bl_0 bl_02 = (bl_0)this.x.elementAt(n2);
                if (!ai_0.cj) {
                    if (n2 == this.gH) {
                        bl_02.gb = ai_0.jW % 10 < 4;
                        ((aG)this).N = this.k = new bl_0(aA.cw, this, bl_02.tG, null);
                    } else {
                        bl_02.gb = false;
                    }
                } else if (bl_02 != null && bl_02.Z()) {
                    u_0.c("sellllect      " + this.gH + "   " + bl_02.hG);
                    bl_02.eY();
                }
                ++n2;
            }
        }
        this.aS();
        this.aT();
        aX.dL();
    }

    public final void a(q_0 q_02) {
        ai_0.aq(q_02);
        if (this.bn) {
            if (this.bn) {
                this.f(q_02, ai_0.kb - this.hi / 2, this.hh);
                this.var_a_bl_0_n.aL(q_02);
            }
        } else if (this.bo) {
            q_0 q_03 = q_02;
            y_0 y_02 = this;
            if (this.bo) {
                int n2;
                q_02.p(14601141);
                q_02.e(this.gN, this.gO, this.gP, this.gQ);
                at_0.a(q_02, this.gR - 50, this.gS, 100, 20, 0, true);
                bP.f.a(q_02, aA.bo, this.gR, this.gS + 5, 2);
                int n3 = 0;
                while (n3 < y_02.hk) {
                    n2 = y_02.ha + n3 * (y_02.hc + 5);
                    at_0.a(q_03, y_02.gZ, n2, y_02.hb, y_02.hc, y_02.N == n3 ? 1 : 0, true);
                    bP.f.a(q_03, y_02.var_java_lang_String_arr_n[n3], y_02.gZ + y_02.hb / 2, n2 + 5, 2);
                    ++n3;
                }
                q_03.p(10254674);
                q_03.e(y_02.hd, y_02.he, y_02.hf, y_02.hg);
                String[] stringArray = bP.k.a(y_02.o[y_02.N], y_02.hf - 10);
                n2 = 0;
                while (n2 < stringArray.length) {
                    bP.s.a(q_03, stringArray[n2], y_02.hd + 5, y_02.he + 5 + n2 * 11, 0);
                    ++n2;
                }
                n2 = y_02.hd;
                int n4 = y_02.he + y_02.hg + 2;
                q_03.p(0xFFFFFF);
                q_03.e(n2, n4, y_02.hl, y_02.hl);
                if (bq) {
                    q_03.p(3329330);
                    q_03.e(n2 + 1, n4 + 1, y_02.hl - 2, y_02.hl - 2);
                }
                bP.f.a(q_03, y_02.R, n2 + y_02.hl + 2, n4, 0);
                y_02.f(q_03, 10, y_02.hh);
                q_03.p(10254674);
                q_03.e(y_02.gT, y_02.gU, y_02.gV, y_02.gW);
                q_03.f(y_02.gT, y_02.gU, y_02.gV, y_02.gW);
                q_03.e(0, -y_02.a.os);
                int n5 = 0;
                while (n5 < y_02.x.size()) {
                    bl_0 bl_02 = (bl_0)y_02.x.elementAt(n5);
                    if (bl_02 != null) {
                        bl_02.aL(q_03);
                        if (bl_02.gd && ai_0.jW % 10 > 1) {
                            q_03.a(aa_0.var_javax_microedition_lcdui_Image_af, bl_02.tH + 60, bl_02.tI, 0);
                        }
                    }
                    ++n5;
                }
                ai_0.am(q_03);
            }
        } else {
            int n6 = 0;
            while (n6 < this.x.size()) {
                if (this.x.elementAt(n6) != null) {
                    ((bl_0)this.x.elementAt(n6)).aL(q_02);
                }
                ++n6;
            }
        }
        super.a(q_02);
    }

    public final void ak() {
        super.ak();
        int n2 = this.gH % this.gL;
        int n3 = this.gH / this.gL;
        if (ai_0.var_boolean_arr_d[4]) {
            if (n2 > 0) {
                --this.gH;
            }
            ai_0.var_boolean_arr_d[4] = false;
        } else if (ai_0.var_boolean_arr_d[6]) {
            if (n2 < this.gL - 1) {
                ++this.gH;
            }
            ai_0.var_boolean_arr_d[6] = false;
        } else if (ai_0.var_boolean_arr_d[2]) {
            if (n3 > 0) {
                this.gH -= this.gL;
            }
            ai_0.var_boolean_arr_d[2] = false;
        } else if (ai_0.var_boolean_arr_d[8]) {
            System.out.println("-----------vo mainSelect: " + this.gH);
            if (n3 < this.gM - 1) {
                this.gH += this.gL;
            }
            ai_0.var_boolean_arr_d[8] = false;
        }
        if (this.gH < 0) {
            this.gH = 0;
        }
        if (this.gH >= this.x.size()) {
            this.gH = this.x.size() - 1;
        }
        if (ai_0.var_boolean_arr_d[5]) {
            ((bl_0)this.x.elementAt(n2)).eY();
            ai_0.var_boolean_arr_d[5] = false;
        }
        ai_0.cw();
    }

    public final void a(int n2, Object object) {
        u_0.c("perform trong ServerScr:" + n2);
        switch (n2) {
            case 97: {
                if (!this.bo) {
                    this.x.aL();
                    int n3 = 0;
                    while (n3 < aX.ah.length) {
                        if (aX.m[n3] != 0) {
                            this.x.b(new bl_0(aX.ah[n3], this, n3 + 100, null));
                        }
                        ++n3;
                    }
                    this.aR();
                    return;
                }
                return;
            }
            case 98: {
                if (!this.bo) {
                    this.x.aL();
                    int n4 = 0;
                    while (n4 < aX.ah.length) {
                        if (aX.m[n4] == 0) {
                            this.x.b(new bl_0(aX.ah[n4], this, n4 + 100, null));
                        }
                        ++n4;
                    }
                    this.aR();
                    return;
                }
                return;
            }
            case 99: {
                aw_0.a().dF();
                aX.b(this.gH, false);
                break;
            }
            case 999: {
                byte[] byArray = new byte[2];
                byte[] byArray2 = byArray;
                byArray[0] = this.L;
                byArray2[1] = this.M;
                x_0.a(Q, byArray2);
                this.f(this.L, 0);
                return;
            }
            default: {
                aw_0.a().dG();
                aX.b(n2 - 100, true);
                aX.dT();
                if (ai_0.var_a_aX_a != null) break;
                ai_0.var_a_aX_a = new aX();
            }
        }
        ai_0.var_a_aX_a.dR();
        ai_0.var_a_aX_a.al();
    }

    private void f(int n2, int n3) {
        this.bn = false;
        if (af.jK != 1) {
            this.bo = true;
        }
        this.hl = 10;
        this.gP = ai_0.jZ / 3 << 1;
        this.gQ = ai_0.ka / 3 << 1;
        this.gN = (ai_0.jZ - this.gP) / 2;
        this.gO = (ai_0.ka - this.gQ) / 2 + 20;
        this.gR = ai_0.jZ / 2;
        this.gS = this.gO - 30;
        this.gV = this.gP / 3 << 1;
        this.hb = this.gP - this.gV - 15;
        if (this.hb < 80) {
            this.hb = 80;
            this.gV = this.gP - this.hb - 15;
        }
        this.gW = this.gQ - 10 - this.hl;
        this.gT = this.gN + this.gP - this.gV - 5;
        this.gU = this.gO + 5;
        this.gZ = this.gN + 5;
        this.ha = this.gO + 5;
        this.hc = 20;
        this.hd = this.gN + 5;
        this.he = this.gO + this.var_java_lang_String_arr_n.length * (this.hc + 5) + 5;
        this.hf = this.hb;
        this.hg = this.gQ - (5 + this.var_java_lang_String_arr_n.length * (this.hc + 5) + 5) - this.hl;
        this.hh = 10;
        this.hi = 70;
        this.hj = 20;
        this.b((byte)n2, (byte)n3);
    }

    private void b(byte by2, byte by3) {
        bl_0 bl_02;
        int n2;
        this.x.aL();
        this.hk = 1;
        this.L = by2;
        aA.g(by2);
        int n3 = 0;
        while (n3 < aX.ah.length) {
            if (by2 == 1) {
                if (aX.m[n3] != 0 && aX.o[n3] == 1) {
                    this.hk = 2;
                }
            } else if (aX.o[n3] == 1) {
                this.hk = 2;
            }
            ++n3;
        }
        if (by3 > (byte)(this.hk - 1)) {
            by3 = (byte)(this.hk - 1);
        }
        this.N = by3;
        n3 = 0;
        while (n3 < aX.ah.length) {
            if (by2 == 1) {
                if (aX.m[n3] != 0) {
                    if (aX.o[n3] == 1) {
                        this.hk = 2;
                    }
                    if (aX.o[n3] == by3) {
                        n2 = -1;
                        if (aX.n != null && n3 < aX.n.length) {
                            n2 = aX.n[n3];
                        }
                        if (!bq || n2 != -1) {
                            bl_02 = new bl_0(aX.ah[n3], this, n3 + 100, null);
                            boolean bl2 = new bl_0(aX.ah[n3], this, n3 + 100, null).gd = aX.p[n3] == 1;
                            if (n2 >= 0) {
                                bl_02.cc = b[n2];
                            }
                            this.x.b(bl_02);
                        }
                    }
                }
            } else {
                if (aX.o[n3] == 1) {
                    this.hk = 2;
                }
                if (aX.m[n3] == 0 && aX.o[n3] == by3) {
                    n2 = -1;
                    if (aX.n != null && n3 < aX.n.length) {
                        n2 = aX.n[n3];
                    }
                    if (!bq || n2 != -1) {
                        bl_02 = new bl_0(aX.ah[n3], this, n3 + 100, null);
                        boolean bl3 = new bl_0(aX.ah[n3], this, n3 + 100, null).gd = aX.p[n3] == 1;
                        if (n2 >= 0) {
                            bl_02.cc = b[n2];
                        }
                        this.x.b(bl_02);
                    }
                }
            }
            ++n3;
        }
        y_0 y_02 = this;
        n2 = 0;
        while (n2 < y_02.x.size() - 1) {
            bl_02 = (bl_0)y_02.x.elementAt(n2);
            int n4 = n2 + 1;
            while (n4 < y_02.x.size()) {
                bl_0 bl_03 = (bl_0)y_02.x.elementAt(n4);
                if (bl_03.gd && !bl_02.gd) {
                    bl_0 bl_04 = bl_02;
                    bl_02 = bl_03;
                    y_02.x.setElementAt(bl_03, n2);
                    y_02.x.setElementAt(bl_04, n4);
                }
                ++n4;
            }
            ++n2;
        }
        y_0 y_03 = this;
        this.gH = aX.pw;
        this.gK = 5;
        this.gI = 76;
        this.gJ = aG.nX;
        this.gL = 1;
        by3 = (byte)(this.gT + this.gV / 2 + 3);
        this.gY = this.gU + 5;
        this.gL = this.gV / (this.gI + this.gK);
        if (this.gL <= 0) {
            this.gL = 1;
        }
        this.gM = this.x.size() / this.gL + (this.x.size() % this.gL == 0 ? 0 : 1);
        this.gX = by3 - this.gL * (this.gI + this.gK) / 2;
        int n5 = 0;
        while (n5 < y_03.x.size()) {
            bl_0 bl_05 = (bl_0)y_03.x.elementAt(n5);
            if (bl_05 != null) {
                int n6 = y_03.gX + n5 % y_03.gL * (y_03.gI + y_03.gK);
                int n7 = y_03.gY + n5 / y_03.gL * (y_03.gJ + y_03.gK);
                bl_05.tH = n6;
                bl_05.tI = n7;
                bl_05.tJ = y_03.gI;
            }
            ++n5;
        }
        y_03.a = new am_0(y_03.gT, y_03.gU, y_03.gV, y_03.gW, 0, 0, 0, true);
        n5 = y_03.gM * (y_03.gJ + y_03.gK) - y_03.gW;
        am_0 am_02 = y_03.a;
        if (n5 < 0) {
            n5 = 0;
        }
        am_02.ot = n5;
        if (am_02.os > am_02.ot) {
            am_02.os = am_02.ot;
        }
        if (am_02.or > am_02.ot) {
            am_02.or = am_02.ot;
        }
        am_0 cfr_ignored_0 = y_03.a;
        y_03.a.or = 0;
    }

    private void f(q_0 q_02, int n2, int n3) {
        this.hm = n2 -= 5;
        at_0.a(q_02, n2, n3, this.hi, this.hj, 0, true);
        bP.f.a(q_02, this.var_java_lang_String_arr_m[this.L], n2 + (this.hi - 10) / 2, n3 + 5, 2);
        q_02.a(a.m.r, 0, 30, 9, 6, 0, n2 + this.hi - 10, n3 + 14, 33);
        if (this.bp) {
            this.hn = n3 + this.hj + 5;
            q_02.p(10254674);
            q_02.e(n2, this.hn, this.hi, this.var_java_lang_String_arr_m.length * this.ho + 1);
            int n4 = 0;
            while (n4 < this.var_java_lang_String_arr_m.length) {
                bP.s.a(q_02, this.var_java_lang_String_arr_m[n4], n2 + this.hi / 2, this.hn + n4 * this.ho + 2, 2);
                if (this.L == n4) {
                    q_02.p(15591444);
                    q_02.d(n2 + 2, this.hn + n4 * this.ho + 1, this.hi - 4, this.ho - 2);
                }
                ++n4;
            }
        }
    }

    private void aS() {
        if (this.bo) {
            int n2;
            int n3;
            int n4 = 0;
            if (this.a != null) {
                this.a.dr();
                if (ai_0.b(this.gT, 0, this.gV, ai_0.ka)) {
                    this.a.dq();
                }
                n4 = this.a.os;
            }
            if (ai_0.b(this.gT, this.gU, this.gV, this.gW)) {
                n3 = (ai_0.jQ - this.gX) / (this.gI + this.gK) + (ai_0.jR - this.gY + n4) / (this.gJ + this.gK) * this.gL;
                n2 = this.x.size();
                if (n3 >= 0 && n3 < n2) {
                    this.gH = n3;
                    int n5 = 0;
                    while (n5 < this.x.size()) {
                        bl_0 bl_02 = (bl_0)this.x.elementAt(n5);
                        if (bl_02 != null) {
                            if (n5 == this.gH) {
                                if (bl_02.e(0, n4)) {
                                    bl_02.eY();
                                }
                            } else {
                                bl_02.gb = false;
                            }
                        }
                        ++n5;
                    }
                }
            }
            if (ai_0.b(this.hd - 2, this.he + this.hg, this.hl + 4, this.hl + 4) && ai_0.co) {
                bq = !bq;
                this.b(this.L, this.N);
            }
            if (this.hk != 1) {
                n3 = 0;
                while (n3 < this.hk) {
                    n2 = this.ha + n3 * (this.hc + 5);
                    if (ai_0.a(this.gZ, n2, this.hb, this.hc) && ai_0.cm) {
                        this.b(this.L, (byte)n3);
                        return;
                    }
                    ++n3;
                }
            }
        }
    }

    private void aT() {
        if (ai_0.b(this.hm, this.hh, this.hi, this.hj) && ai_0.co) {
            this.bp = !this.bp;
            ai_0.co = false;
        }
        if (this.bp) {
            int n2 = 0;
            while (n2 < this.var_java_lang_String_arr_m.length) {
                int n3 = this.hn + n2 * this.ho;
                if (ai_0.a(this.hm, n3, this.hi, this.ho) && ai_0.cm) {
                    if (this.bn) {
                        this.L = (byte)n2;
                    } else {
                        this.f(n2, this.N);
                    }
                    this.bp = false;
                    return;
                }
                ++n2;
            }
        }
    }

    private void aU() {
        byte[] byArray = x_0.byte_arr_a(Q);
        try {
            this.L = byArray[0];
            this.M = byArray[1];
        }
        catch (Exception exception) {
            this.M = 0;
            this.L = 0;
        }
    }
}

