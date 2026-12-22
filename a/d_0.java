/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.a.ah;
import a.aA;
import a.aE;
import a.aG;
import a.aZ;
import a.aa_0;
import a.af;
import a.ai_0;
import a.am;
import a.ao_0;
import a.aq_0;
import a.at_0;
import a.bP;
import a.bd_0;
import a.bj_0;
import a.bl_0;
import a.bp_0;
import a.bv_0;
import a.c_0;
import a.q_0;
import a.u_0;
import a.x;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

/*
 * Renamed from a.d
 */
public final class d_0
extends bj_0
implements aE {
    public int bw = 100;
    public int bx;
    public int by;
    public String[] var_java_lang_String_arr_b;
    public int p;
    public int var_int_q;
    public int P;
    public int bz;
    public bv_0 var_a_bv_0_b;
    private static long x;
    private static long var_long_o;
    private int bA;
    private String[] var_java_lang_String_arr_c;
    public bl_0 var_a_bl_0_c;
    public bl_0 d;
    public bl_0 e;
    public static d_0 var_a_d_0_b;
    public static d_0 var_a_d_0_c;
    private static String var_java_lang_String_q;
    private static bv_0 var_a_bv_0_c;
    public byte var_byte_q = 0;
    public byte r = 0;
    public static x var_a_x_a;
    private static boolean ar;
    private int bB;
    private static int bC;
    private int bD;
    public boolean[] var_boolean_arr_a = new boolean[20];
    public static int bE;
    private int bF = 0;
    private int bG = 0;
    private int bH = 0;
    private Image var_javax_microedition_lcdui_Image_o;
    public int bI;
    public boolean as = false;
    public static int bJ;
    private int bK = 0;
    private int bL = 0;

    static {
        bE = 7;
    }

    public static void a(String string, bv_0 bv_02) {
        var_java_lang_String_q = string;
        var_a_bv_0_c = bv_02;
        if (var_a_d_0_b == null) {
            d_0.b(var_java_lang_String_q, 100000, var_a_bv_0_c);
            var_java_lang_String_q = null;
            var_a_bv_0_c = null;
        }
    }

    public static void void_a(String string, int n2, bv_0 bv_02) {
        String[] stringArray = new String[]{string};
        if (bv_02.y != 5 && am.var_a_R_a.bj) {
            am.var_a_R_a.bk = false;
        }
        c_0.var_boolean_G = true;
        var_a_d_0_c = d_0.a_d_0_a(stringArray[0], 100000, bv_02);
        d_0.a_d_0_a(stringArray[0], 100000, bv_02).bI = 5;
        d_0.var_a_d_0_c.p = ai_0.jZ / 2 - d_0.var_a_d_0_c.bw / 2 - 1;
        d_0.var_a_d_0_c.var_int_q = ai_0.ka - 20 - d_0.var_a_d_0_c.P;
        d_0.var_a_d_0_c.bA = 0;
        d_0.var_a_d_0_c.var_java_lang_String_arr_c = stringArray;
        var_a_x_a = new x();
        int n3 = d_0.var_a_d_0_c.var_java_lang_String_arr_b.length;
        var_a_x_a.a(n3, 12, d_0.var_a_d_0_c.p, d_0.var_a_d_0_c.var_int_q - d_0.var_a_d_0_c.bI + 12, d_0.var_a_d_0_c.bw + 2, d_0.var_a_d_0_c.P - 25, true, 1);
        aZ.a();
        ah.s(13, 50);
    }

    public static void b(String string, int n2, bv_0 bv_02) {
        u_0.c("chat= " + string);
        String[] stringArray = u_0.a(string, "\n", 0);
        c_0.var_boolean_G = true;
        var_a_d_0_b = d_0.a_d_0_a(stringArray[0], 100000, bv_02);
        d_0.a_d_0_a(stringArray[0], 100000, bv_02).bA = 0;
        d_0.var_a_d_0_b.var_java_lang_String_arr_c = stringArray;
        String string2 = aA.cl;
        if (stringArray.length == 1) {
            string2 = aA.cj;
        }
        d_0.var_a_d_0_b.var_a_bl_0_c = new bl_0(string2, var_a_d_0_b, 8000, null);
        d_0.var_a_d_0_b.var_a_bl_0_c.tH = ai_0.jZ / 2 - 35;
        d_0.var_a_d_0_b.var_a_bl_0_c.tI = ai_0.ka - 35;
        aZ.a();
        ah.s(13, 50);
    }

    public static d_0 a_d_0_a(String string, int n2, bv_0 bv_02) {
        u_0.c("ADD POP");
        u_0.c(c_0.a_c_0_a().var_a_bv_0_a != null ? "!null" : "null");
        bC = 10;
        d_0 d_02 = new d_0();
        new d_0().bw = ai_0.jZ - 30 - (ai_0.var_a_aD_a.ew ? ai_0.var_a_aD_a.nF : 0);
        if (d_02.bw > 320) {
            d_02.bw = 320;
        }
        if (string.length() < 10) {
            d_02.bw = 64;
        }
        if (ai_0.jZ == 128) {
            d_02.bw = 128;
        }
        d_02.var_java_lang_String_arr_b = bP.p.a(string, d_02.bw - 10);
        d_02.bx = n2;
        d_02.var_a_bv_0_b = bv_02;
        c_0.var_a_d_0_a = d_02;
        d_02.P = 15 - d_02.by + d_02.var_java_lang_String_arr_b.length * 12 + 10;
        if (d_02.P > ai_0.ka - 80) {
            d_02.P = ai_0.ka - 80;
        }
        bj_0.as.b(d_02);
        ar = false;
        if (bv_02 != null && bv_02.y == 5) {
            ar = true;
            am.var_a_R_a.a("", 1);
        }
        x = var_long_o = af.a();
        return d_02;
    }

    public static d_0 a(String string, int n2, bv_0 bv_02, int n3) {
        u_0.c("ADD POP");
        u_0.c(c_0.a_c_0_a().var_a_bv_0_a != null ? "!null" : "null");
        bC = 10;
        d_0 d_02 = new d_0();
        new d_0().bw = ai_0.jZ - 30 - (ai_0.var_a_aD_a.ew ? ai_0.var_a_aD_a.nF : 0);
        if (d_02.bw > 320) {
            d_02.bw = 320;
        }
        if (string.length() < 10) {
            d_02.bw = 64;
        }
        if (ai_0.jZ == 128) {
            d_02.bw = 128;
        }
        d_02.var_java_lang_String_arr_b = bP.p.a(string, d_02.bw - 10);
        d_02.bx = 100000;
        d_02.var_a_bv_0_b = bv_02;
        d_02.bB = 5820;
        c_0.var_a_d_0_a = d_02;
        d_02.P = 15 - d_02.by + d_02.var_java_lang_String_arr_b.length * 12 + 10;
        if (d_02.P > ai_0.ka - 80) {
            d_02.P = ai_0.ka - 80;
        }
        bj_0.as.b(d_02);
        ar = false;
        if (bv_02 != null && bv_02.y == 5) {
            ar = true;
            am.var_a_R_a.a("", 1);
        }
        d_02.P += 15;
        x = var_long_o = af.a();
        return d_02;
    }

    public final void d() {
        if (var_a_x_a != null) {
            am.var_a_R_a.bk = false;
            var_a_x_a.az();
        } else {
            am.var_a_R_a.bk = true;
        }
        if (ai_0.var_a_aD_a.ew) {
            this.bI = 0;
            this.p = ai_0.jZ / 2 - this.bw / 2 - 1;
            this.var_int_q = ai_0.var_a_aD_a.nG - this.P;
        } else {
            this.bI = 0;
            if (am.a_am_a().O == null && am.a_am_a().M == null && am.a_am_a().N == null && this.var_a_bl_0_c == null && this.d == null) {
                this.p = ai_0.jZ / 2 - this.bw / 2 - 1;
                this.var_int_q = ai_0.ka - 5 - this.P;
            } else {
                this.bI = 5;
                this.p = ai_0.jZ / 2 - this.bw / 2 - 1;
                this.var_int_q = ai_0.ka - 20 - this.P;
            }
        }
        if (this.bx > 0) {
            --this.bx;
        }
        if (bC > 0) {
            --bC;
        } else {
            am.var_a_R_a.b.fJ = 0;
            int n2 = 0;
            while (n2 < am.var_a_R_a.b.w.size()) {
                if (((ao_0)am.var_a_R_a.b.w.elementAt((int)n2)).mT != 70) {
                    ((ao_0)am.var_a_R_a.b.w.elementAt((int)n2)).mT = 10;
                }
                ++n2;
            }
        }
        if (this.by > 1) {
            --this.by;
        }
        if (this.var_a_bv_0_b != null && c_0.var_a_d_0_a != null && c_0.var_a_d_0_a != this || this.var_a_bv_0_b != null && c_0.var_a_d_0_a == null || this.bx <= 0) {
            bj_0.au.a(this);
            bj_0.as.a(this);
        }
    }

    public final void k(q_0 q_02) {
        if (!am.a_am_a().dI || !am.a_am_a().dE) {
            ai_0.am(q_02);
            int n2 = this.p;
            int n3 = this.var_int_q;
            int n4 = this.bw + 2;
            int n5 = this.P;
            if (n2 > 0 && n3 > 0 || ai_0.var_a_aa_0_a.br) {
                int n6;
                Object object;
                int n7;
                if (this.var_a_bv_0_b != null) {
                    n7 = ai_0.jW % 10 > 2 ? 0 : 1;
                    aq_0.b(q_02, this.var_a_bv_0_b.W, this.p + 14, this.var_int_q + n7, 0, bp_0.sc);
                }
                if (this.bB != 0) {
                    n7 = ai_0.jW % 10 > 2 ? 0 : 1;
                    aq_0.b(q_02, this.bB, this.p + n4 / 2, this.var_int_q + this.P - 15 + n7, 0, bp_0.se);
                }
                at_0.a(q_02, n2, n3, n4, n5, 0xFFFFFF, false);
                if (var_a_x_a != null) {
                    q_02.f(n2, n3, n4, n5 - 16);
                    q_02.e(0, -d_0.var_a_x_a.dW);
                }
                n7 = 0;
                int n8 = 0;
                if (this.as) {
                    n7 = q_02.i();
                    n8 = q_02.j();
                    q_02.f(n2, n3 + 1, n4, n5 - 17);
                    q_02.e(0, -bJ);
                }
                int n9 = -1;
                int n10 = 0;
                while (n10 < this.var_java_lang_String_arr_b.length) {
                    if (this.var_java_lang_String_arr_b[n10].startsWith("--")) {
                        q_02.p(0);
                        q_02.e(n2 + 10, this.var_int_q + this.by + n10 * 12 + 6, n4 - 20, 1);
                    } else {
                        int n11;
                        String[] stringArray;
                        object = bP.k;
                        n6 = 2;
                        String string = this.var_java_lang_String_arr_b[n10];
                        if (this.var_java_lang_String_arr_b[n10].startsWith("|")) {
                            stringArray = u_0.a(this.var_java_lang_String_arr_b[n10], "|", 0);
                            if (stringArray.length == 3) {
                                string = stringArray[2];
                            }
                            if (stringArray.length == 4) {
                                string = stringArray[3];
                                n6 = Integer.parseInt(stringArray[2]);
                            }
                            n9 = n11 = Integer.parseInt(stringArray[1]);
                        } else {
                            n11 = n9;
                        }
                        switch (n11) {
                            case -1: {
                                object = bP.k;
                                break;
                            }
                            case 0: {
                                object = bP.f;
                                break;
                            }
                            case 1: {
                                object = bP.h;
                                break;
                            }
                            case 2: {
                                object = bP.b;
                                break;
                            }
                            case 3: {
                                object = bP.p;
                                break;
                            }
                            case 4: {
                                object = bP.r;
                                break;
                            }
                            case 5: {
                                object = bP.var_a_bP_q;
                            }
                            default: {
                                break;
                            }
                            case 7: {
                                object = bP.a;
                                break;
                            }
                            case 8: {
                                object = bP.d;
                                break;
                            }
                            case 9: {
                                object = bP.d;
                            }
                        }
                        if (this.var_java_lang_String_arr_b[n10].startsWith("<")) {
                            stringArray = u_0.a(u_0.a(this.var_java_lang_String_arr_b[n10], "<", 0)[1], ">", 1);
                            if (this.bD == 0) {
                                this.bD = Integer.parseInt(stringArray[1]);
                            } else {
                                x = af.a();
                                if (x - var_long_o >= 1000L) {
                                    var_long_o = x;
                                    --this.bD;
                                }
                            }
                            string = String.valueOf(this.bD) + " " + stringArray[2];
                            ((bP)object).a(q_02, string, this.p + this.bw / 2, this.var_int_q + this.by + n10 * 12 - this.bI + 12, n6);
                        } else {
                            if (n6 == 2) {
                                ((bP)object).a(q_02, string, this.p + this.bw / 2, this.var_int_q + this.by + n10 * 12 - this.bI + 12, n6);
                            }
                            if (n6 == 1) {
                                ((bP)object).a(q_02, string, this.p + this.bw - 5, this.var_int_q + this.by + n10 * 12 - this.bI + 12, n6);
                            }
                        }
                    }
                    ++n10;
                }
                if (this.as) {
                    ai_0.am(q_02);
                    q_02.e(n7, n8);
                }
                if (this.r > 4) {
                    this.bG = (this.r + 1) / 2;
                    this.bF = this.r - this.bG;
                    int[] nArray = new int[this.r];
                    object = new int[this.r];
                    n6 = 0;
                    while (n6 < this.bG) {
                        q_02.a(aa_0.var_javax_microedition_lcdui_Image_ac, n2 + n4 / 2 - this.bG * 20 / 2 + n6 * 20 + q_0.a(aa_0.var_javax_microedition_lcdui_Image_ac), n3 + n5 - 17, 3);
                        nArray[n6] = n2 + n4 / 2 - this.bG * 20 / 2 + n6 * 20 + q_0.a(aa_0.var_javax_microedition_lcdui_Image_ac);
                        object[n6] = n3 + n5 - 17;
                        ++n6;
                    }
                    n6 = 0;
                    while (n6 < this.bF) {
                        q_02.a(aa_0.var_javax_microedition_lcdui_Image_ac, n2 + n4 / 2 - this.bF * 20 / 2 + n6 * 20 + q_0.a(aa_0.var_javax_microedition_lcdui_Image_ac), n3 + n5 - 8, 3);
                        nArray[this.bG + n6] = n2 + n4 / 2 - this.bF * 20 / 2 + n6 * 20 + q_0.a(aa_0.var_javax_microedition_lcdui_Image_ac);
                        object[this.bG + n6] = n3 + n5 - 8;
                        ++n6;
                    }
                    u_0.b(String.valueOf(this.r) + "maxStarSlot");
                    if (this.r >= 7) {
                        n6 = 7;
                        while (n6 < this.r) {
                            if (this.var_boolean_arr_a[n6]) {
                                q_02.a(aa_0.var_javax_microedition_lcdui_Image_ae, nArray[n6], (int)object[n6], 3);
                            }
                            ++n6;
                        }
                    }
                    if (this.var_byte_q > 0) {
                        this.var_javax_microedition_lcdui_Image_o = aa_0.var_javax_microedition_lcdui_Image_ab;
                        if (this.var_byte_q >= this.bG) {
                            this.bH = this.var_byte_q - this.bG;
                            n6 = 0;
                            while (n6 < this.bG) {
                                q_02.a(this.var_javax_microedition_lcdui_Image_o, n2 + n4 / 2 - this.bG * 20 / 2 + n6 * 20 + q_0.a(this.var_javax_microedition_lcdui_Image_o), n3 + n5 - 17, 3);
                                ++n6;
                            }
                            n6 = 0;
                            while (n6 < this.bH) {
                                if (n6 + this.bG >= bE) {
                                    this.var_javax_microedition_lcdui_Image_o = aa_0.var_javax_microedition_lcdui_Image_ad;
                                    if (n6 + this.bG == 9) {
                                        this.var_javax_microedition_lcdui_Image_o = aa_0.star10;
                                    }
                                }
                                q_02.a(this.var_javax_microedition_lcdui_Image_o, n2 + n4 / 2 - this.bF * 20 / 2 + n6 * 20 + q_0.a(this.var_javax_microedition_lcdui_Image_o), n3 + n5 - 8, 3);
                                ++n6;
                            }
                        } else {
                            n6 = 0;
                            while (n6 < this.var_byte_q) {
                                q_02.a(this.var_javax_microedition_lcdui_Image_o, n2 + n4 / 2 - this.bG * 20 / 2 + n6 * 20 + q_0.a(this.var_javax_microedition_lcdui_Image_o), n3 + n5 - 17, 3);
                                ++n6;
                            }
                        }
                    }
                } else {
                    n10 = 0;
                    while (n10 < this.r) {
                        q_02.a(aa_0.var_javax_microedition_lcdui_Image_ac, n2 + n4 / 2 - this.r * 20 / 2 + n10 * 20 + q_0.a(aa_0.var_javax_microedition_lcdui_Image_ac), n3 + n5 - 13, 3);
                        ++n10;
                    }
                    if (this.var_byte_q > 0) {
                        n10 = 0;
                        while (n10 < this.var_byte_q) {
                            q_02.a(aa_0.var_javax_microedition_lcdui_Image_ab, n2 + n4 / 2 - this.r * 20 / 2 + n10 * 20 + q_0.a(aa_0.var_javax_microedition_lcdui_Image_ab), n3 + n5 - 13, 3);
                            ++n10;
                        }
                    }
                }
                q_02.e(-q_02.i(), -q_02.j());
                q_02.f(0, 0, ai_0.jZ, ai_0.ka);
                if (this.var_a_bl_0_c != null) {
                    bd_0.a(q_02, null, this.var_a_bl_0_c, null);
                }
                if (this.d != null) {
                    bd_0.a(q_02, this.d, null, this.e);
                }
            }
        }
    }

    public final void a(q_0 q_02, int n2) {
        int n3 = this.p;
        int n4 = this.var_int_q;
        int n5 = this.bw;
        int n6 = q_02.i();
        int n7 = q_02.j();
        q_02.e(0, -n2);
        if (n3 > 0 && n4 > 0 || ai_0.var_a_aa_0_a.br) {
            n2 = -1;
            int n8 = 0;
            while (n8 < this.var_java_lang_String_arr_b.length) {
                if (this.var_java_lang_String_arr_b[n8].startsWith("--")) {
                    q_02.p(0xFFFFFF);
                    q_02.e(n3 + 10, this.var_int_q + this.by + n8 * 12 - 6, n5 - 20, 1);
                } else {
                    int n9;
                    String[] stringArray;
                    bP bP2 = bP.s;
                    int n10 = 2;
                    String string = this.var_java_lang_String_arr_b[n8];
                    if (this.var_java_lang_String_arr_b[n8].startsWith("|")) {
                        stringArray = u_0.a(this.var_java_lang_String_arr_b[n8], "|", 0);
                        if (stringArray.length == 3) {
                            string = stringArray[2];
                        }
                        if (stringArray.length == 4) {
                            string = stringArray[3];
                            n10 = Integer.parseInt(stringArray[2]);
                        }
                        n2 = n9 = Integer.parseInt(stringArray[1]);
                    } else {
                        n9 = n2;
                    }
                    switch (n9) {
                        case -1: {
                            bP2 = bP.s;
                            break;
                        }
                        case 0: {
                            bP2 = bP.c;
                            break;
                        }
                        case 1: {
                            bP2 = bP.h;
                            break;
                        }
                        case 2: {
                            bP2 = bP.a;
                        }
                    }
                    if (this.var_java_lang_String_arr_b[n8].startsWith("<")) {
                        stringArray = u_0.a(u_0.a(this.var_java_lang_String_arr_b[n8], "<", 0)[1], ">", 1);
                        if (this.bD == 0) {
                            this.bD = Integer.parseInt(stringArray[1]);
                        } else {
                            x = af.a();
                            if (x - var_long_o >= 1000L) {
                                var_long_o = x;
                                --this.bD;
                            }
                        }
                        string = String.valueOf(this.bD) + " " + stringArray[2];
                        bP2.a(q_02, string, this.p + this.bw / 2, this.var_int_q + this.by + n8 * 12 - this.bI, n10);
                    } else {
                        if (n10 == 2) {
                            bP2.a(q_02, string, this.p + this.bw / 2, this.var_int_q + this.by + n8 * 12 - this.bI, n10);
                        }
                        if (n10 == 1) {
                            bP2.a(q_02, string, this.p + this.bw - 5, this.var_int_q + this.by + n8 * 12 - this.bI, n10);
                        }
                    }
                }
                ++n8;
            }
            ai_0.am(q_02);
            q_02.e(n6, n7);
        }
    }

    private void c(int n2) {
        if ((bJ += n2 * 12) < 0) {
            bJ = 0;
        }
        if (bJ > this.bz) {
            bJ = this.bz;
        }
    }

    public final void ak() {
        if (this.as) {
            if (ai_0.var_boolean_arr_d[8]) {
                ai_0.var_boolean_arr_d[8] = false;
                this.c(1);
            }
            if (ai_0.var_boolean_arr_d[2]) {
                ai_0.var_boolean_arr_d[2] = false;
                this.c(-1);
            }
            if (ai_0.a(this.p, 0, this.bw + 2, this.P)) {
                if (ai_0.cp) {
                    if (this.bL == 0) {
                        this.bL = ai_0.jR;
                    }
                    this.bK = this.bL - ai_0.jR;
                    if (this.bK != 0) {
                        bJ += this.bK;
                        this.bL = ai_0.jR;
                    }
                    if (bJ < 0) {
                        bJ = 0;
                    }
                    if (bJ > this.bz) {
                        bJ = this.bz;
                    }
                } else {
                    this.bL = 0;
                    this.bL = 0;
                }
            }
        }
        if (var_a_x_a != null) {
            if (ai_0.cj) {
                var_a_x_a.a();
            }
            if (ai_0.var_boolean_arr_f[2]) {
                d_0.var_a_x_a.dU -= 12;
                if (d_0.var_a_x_a.dU < 0) {
                    d_0.var_a_x_a.dU = 0;
                }
            }
            if (ai_0.var_boolean_arr_f[8]) {
                ai_0.var_boolean_arr_d[8] = false;
                d_0.var_a_x_a.dU += 12;
                if (d_0.var_a_x_a.dU > d_0.var_a_x_a.eg) {
                    d_0.var_a_x_a.dU = d_0.var_a_x_a.eg;
                }
            }
        }
        if (ai_0.var_boolean_arr_d[5] || aG.a(ai_0.var_a_aG_a.N)) {
            ai_0.var_boolean_arr_d[5] = false;
            aG.nY = -1;
            if (this.var_a_bl_0_c != null) {
                this.var_a_bl_0_c.eY();
            } else if (this.d != null) {
                this.d.eY();
            } else if (this.e != null) {
                this.e.eY();
            }
        }
        if (var_a_x_a == null || !d_0.var_a_x_a.aV) {
            if (this.d != null && (ai_0.var_boolean_arr_d[12] || ai_0.var_boolean_arr_d[5] || aG.a(this.d))) {
                ai_0.var_boolean_arr_d[12] = false;
                ai_0.var_boolean_arr_d[5] = false;
                ai_0.cn = false;
                ai_0.co = false;
                this.d.eY();
                aG.nY = -1;
            }
            if (this.e != null && (ai_0.var_boolean_arr_d[13] || aG.a(this.e))) {
                ai_0.var_boolean_arr_d[13] = false;
                ai_0.cn = false;
                ai_0.co = false;
                this.e.eY();
                aG.nY = -1;
            }
        }
    }

    public final void a(int n2, Object object) {
        if (n2 == 1000) {
            try {
                GameMidlet.var_main_GameMidlet_a.platformRequest((String)object);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            GameMidlet.var_main_GameMidlet_a.notifyDestroyed();
            ai_0.cy();
        }
        if (n2 == 1001) {
            var_a_x_a = null;
            c_0.var_a_d_0_a = null;
            var_a_d_0_c = null;
            am.var_a_R_a.bk = true;
            c_0.var_boolean_G = false;
            if (ar) {
                am.var_a_R_a.b.fJ = 0;
                am.var_a_R_a.b.a.mT = 10;
            }
        }
        if (n2 == 8000) {
            if (bC > 0) {
                return;
            }
            int n3 = d_0.var_a_d_0_b.bA;
            if (++n3 >= d_0.var_a_d_0_b.var_java_lang_String_arr_c.length) {
                bj_0.as.a(var_a_d_0_b);
                bj_0.au.a(var_a_d_0_b);
                c_0.var_a_d_0_a = null;
                var_a_d_0_b = null;
                am.var_a_R_a.bk = true;
                c_0.var_boolean_G = false;
                if (var_java_lang_String_q != null) {
                    d_0.b(var_java_lang_String_q, 100000, var_a_bv_0_c);
                    var_java_lang_String_q = null;
                    var_a_bv_0_c = null;
                    return;
                }
                if (ar) {
                    am.var_a_R_a.b.fJ = 0;
                    int n4 = 0;
                    while (n4 < am.var_a_R_a.b.w.size()) {
                        if (((ao_0)am.var_a_R_a.b.w.elementAt((int)n4)).mT == 10000000) {
                            ((ao_0)am.var_a_R_a.b.w.elementAt((int)n4)).mT = 10;
                        }
                        ++n4;
                    }
                }
                return;
            }
            bj_0.as.a(var_a_d_0_b);
            bj_0.au.a(var_a_d_0_b);
            d_0 d_02 = d_0.a_d_0_a(d_0.var_a_d_0_b.var_java_lang_String_arr_c[n3], d_0.var_a_d_0_b.bx, d_0.var_a_d_0_b.var_a_bv_0_b);
            d_0.a_d_0_a(d_0.var_a_d_0_b.var_java_lang_String_arr_c[n3], d_0.var_a_d_0_b.bx, d_0.var_a_d_0_b.var_a_bv_0_b).bA = n3;
            d_02.var_java_lang_String_arr_c = d_0.var_a_d_0_b.var_java_lang_String_arr_c;
            d_02.var_a_bl_0_c = d_0.var_a_d_0_b.var_a_bl_0_c;
            var_a_d_0_b = d_02;
        }
    }
}

