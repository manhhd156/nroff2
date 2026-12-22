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
import a.aY;
import a.af;
import a.ai_0;
import a.am;
import a.aq_0;
import a.au_0;
import a.aw_0;
import a.az_0;
import a.bF;
import a.bP;
import a.bS;
import a.ba;
import a.bd_0;
import a.bj;
import a.bl_0;
import a.bp_0;
import a.c_0;
import a.i_0;
import a.q_0;
import a.u_0;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import patch.CollectionNewGameReset;

/*
 * Renamed from a.bC
 */
public final class bc_0
extends aG
implements aE {
    public static bc_0 a;
    public static boolean fQ;
    private bl_0 ac;
    private static bj q;
    private static int sX;
    private static int sY;
    private static int sZ;
    private static int[][] p;
    private static int[] bZ;
    private static int[] ca;
    private int[] cb;
    private int ta;
    private int tb;
    private int tc;
    private int td;
    private int te;

    static {
        fQ = false;
        p = new int[][]{{64, 30, 31}, {9, 29, 32}, {6, 27, 28}};
        bZ = new int[]{2, 13, 8};
        ca = new int[]{1, 12, 7};
    }

    public static bc_0 a() {
        if (a == null) {
            a = new bc_0();
        }
        return a;
    }

    private static void g(byte[] byArray) throws IOException {
        int n2 = 0;
        while (n2 < byArray.length) {
            InputStream inputStream = i_0.a("/mymap/" + byArray[n2]);
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            bS.cl[n2] = (char)dataInputStream.read();
            bS.cm[n2] = (char)dataInputStream.read();
            bS.r[n2] = new int[dataInputStream.available()];
            int n3 = 0;
            while (n3 < bS.cl[n2] * bS.cm[n2]) {
                bS.r[n2][n3] = dataInputStream.read();
                ++n3;
            }
            bS.s[n2] = new int[bS.r[n2].length];
            ++n2;
        }
    }

    public final void al() {
        au_0.el = false;
        ai_0.var_a_aD_a.ew = false;
        ai_0.cy();
        super.al();
        sX = u_0.b(0, 3);
        sY = u_0.b(0, 3);
        this.eV();
        c_0.var_boolean_H = false;
        if (q != null) {
            bc_0.q.hv = aA.bI;
        }
        this.ac = null;
    }

    private void eV() {
        ba.bB = new int[bS.r[sX].length];
        int n2 = 0;
        while (n2 < bS.r[sX].length) {
            ba.bB[n2] = bS.r[sX][n2];
            ++n2;
        }
        ba.bC = bS.s[sX];
        ba.pN = bS.co[sX];
        ba.pM = bS.cn[sX];
        ba.pO = bS.cn[sX];
        ba.pK = bS.cl[sX];
        ba.pL = bS.cm[sX];
        ba.pO = this.cb[sX] + 1;
        ba.eA();
        ai_0.x(this.cb[sX]);
        am.l(this.ta, this.tb);
    }

    public bc_0() {
        int[] nArray = new int[3];
        nArray[1] = 4;
        nArray[2] = 8;
        this.cb = nArray;
        this.ta = 168;
        this.tb = 350;
        this.tc = 45;
        if (ai_0.var_a_au_0_a == null) {
            ai_0.var_a_au_0_a = new au_0();
        }
        try {
            if (!ai_0.cg) {
                byte[] byArray = new byte[]{39, 40, 41};
                if (!ai_0.cg) {
                    try {
                        int n2 = 0;
                        while (n2 < byArray.length) {
                            InputStream inputStream = i_0.a("/mymap/mapTable" + byArray[n2]);
                            DataInputStream dataInputStream = new DataInputStream(inputStream);
                            int n3 = dataInputStream.readShort();
                            bS.a[n2] = new O("MapTemplate.vCurrItem[a] ");
                            int n4 = 0;
                            while (n4 < n3) {
                                short s = dataInputStream.readShort();
                                short s2 = dataInputStream.readShort();
                                short s3 = dataInputStream.readShort();
                                if (ba.a(s) != null) {
                                    bF bF2 = ba.a(s);
                                    bF bF3 = new bF();
                                    new bF().tn = s;
                                    bF3.ai = bF2.ai;
                                    bF3.tr = bF2.tr;
                                    bF3.ts = bF2.ts;
                                    bF3.tp = s2 * ba.aA;
                                    bF3.tq = s3 * ba.aA;
                                    bF3.aI = bF2.aI;
                                    bS.a[n2].b(bF3);
                                    if (!bF.f.containsKey(String.valueOf(bF3.ai))) {
                                        Image image;
                                        try {
                                            image = af.b("/mapBackGround/" + bF3.ai + ".png");
                                            bF.f.put(String.valueOf(bF3.ai), image);
                                        }
                                        catch (Exception exception) {
                                            image = af.c("/mapBackGround/" + bF3.ai + ".png");
                                            if (image == null) {
                                                image = Image.createRGBImage((int[])new int[]{-2013265920}, (int)1, (int)1, (boolean)true);
                                                aY.a().f(bF3.ai);
                                            }
                                            bF.f.put(String.valueOf(bF3.ai), image);
                                        }
                                        bF.aq.b(String.valueOf(bF3.ai));
                                    }
                                    if (!bF.c(String.valueOf(bF3.ai))) {
                                        bF.ap.b(String.valueOf(bF3.ai));
                                    }
                                }
                                ++n4;
                            }
                            ++n2;
                        }
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
            }
            bc_0.g(new byte[]{39, 40, 41});
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (ai_0.jZ <= 200) {
            am.p(128, 100);
            am.mx = (ai_0.jZ - 128) / 2;
            am.mw = 10;
            this.tb += 15;
            this.tc -= 15;
        }
        sX = 1;
        q = new bj();
        new bj().qz = ai_0.var_a_au_0_a.e.qz;
        if (ai_0.jZ < 200) {
            bc_0.q.qz = 60;
        }
        bc_0.q.qA = 26;
        if (ai_0.jZ < 200) {
            bc_0.q.qx = am.mx + 45;
            bc_0.q.qy = am.mw + 12;
        } else {
            bc_0.q.qx = ai_0.jZ / 2 - bc_0.q.qz / 2;
            bc_0.q.qy = 35;
        }
        if (!ai_0.cj) {
            bc_0.q.fw = true;
        }
        q.ag(0);
        bc_0.q.hv = aA.bI;
        if (q.d().equals("@")) {
            q.t(ai_0.var_a_au_0_a.e.d().substring(0, ai_0.var_a_au_0_a.e.d().indexOf("@")));
        }
        sX = 1;
        sY = 0;
        this.N = new bl_0(aA.cz, this, 8000, null);
        this.M = new bl_0(aA.cA, this, 8001, null);
        if (!ai_0.cj) {
            this.O = bc_0.q.Y;
        }
    }

    public final void j(int n2) {
        q.i(n2);
    }

    public final void void_d() {
        ++this.td;
        if (this.td > 30) {
            this.td = 0;
        }
        this.te = this.td % 15 < 5 ? 0 : 1;
        q.eI();
        if (this.ac != null && this.ac.Z()) {
            this.ac.eY();
        }
        if (sZ != 0) {
            bc_0.q.fw = false;
        }
    }

    public final void ak() {
        if (ai_0.var_boolean_arr_d[2] && --sZ < 0) {
            sZ = aA.H.length - 1;
        }
        if (ai_0.var_boolean_arr_d[8] && ++sZ >= aA.H.length) {
            sZ = 0;
        }
        if (sZ == 0) {
            if (!ai_0.cj) {
                this.O = bc_0.q.Y;
            }
            q.eI();
        }
        if (sZ == 1) {
            if (ai_0.var_boolean_arr_d[4]) {
                if (--sX < 0) {
                    sX = aA.I.length - 1;
                }
                this.eV();
            }
            if (ai_0.var_boolean_arr_d[6]) {
                if (++sX > aA.I.length - 1) {
                    sX = 0;
                }
                this.eV();
            }
            this.O = null;
        }
        if (sZ == 2) {
            if (ai_0.var_boolean_arr_d[4] && --sY < 0) {
                sY = aA.r[0].length - 1;
            }
            if (ai_0.var_boolean_arr_d[6] && ++sY > aA.r[0].length - 1) {
                sY = 0;
            }
            this.O = null;
        }
        if (ai_0.co) {
            int n2;
            int n3 = 110;
            int n4 = 60;
            if (ai_0.jZ > ai_0.ka) {
                n3 = 100;
                n4 = 40;
            }
            if (ai_0.a(ai_0.jZ / 2 - 117, 15, 234, 80)) {
                sZ = 0;
                bc_0.q.fw = true;
            }
            if (ai_0.a(ai_0.jZ / 2 - 117, n3 - 30, 234, n4 + 5)) {
                sZ = 1;
                n2 = sX;
                sX = (ai_0.jQ - (ai_0.jZ / 2 - 117)) / 78;
                if (sX < 0) {
                    sX = 0;
                }
                if (sX > aA.I.length - 1) {
                    sX = aA.I.length - 1;
                }
                if (n2 != sX) {
                    this.eV();
                }
            }
            if (ai_0.a(ai_0.jZ / 2 - 117, n3 - 30 + n4 + 5, 234, 65)) {
                sZ = 2;
                n2 = sY;
                sY = (ai_0.jQ - (ai_0.jZ / 2 - 117)) / 78;
                if (sY < 0) {
                    sY = 0;
                }
                if (sY > aA.r[0].length - 1) {
                    sY = aA.r[0].length - 1;
                }
                if (n2 != sZ) {
                    this.eV();
                }
            }
        }
        super.ak();
        ai_0.cx();
        ai_0.cw();
    }

    public final void a(q_0 q_02) {
        if (!c_0.var_boolean_H) {
            int n2;
            int n3;
            ai_0.aq(q_02);
            q_02.e(-am.kZ, -am.la);
            if (!ai_0.cg) {
                n3 = 0;
                while (n3 < bS.a[sX].size()) {
                    bF bF2 = (bF)bS.a[sX].elementAt(n3);
                    if (bF2.ai != -1 && bF2.aI == 1) {
                        bF2.aK(q_02);
                    }
                    ++n3;
                }
            }
            ba.aC(q_02);
            n3 = 30;
            if (ai_0.jZ == 128) {
                n3 = 20;
            }
            int n4 = p[sX][sY];
            int n5 = bZ[sX];
            int n6 = ca[sX];
            q_02.a(ba.bN, this.ta, this.tb + this.tc, 3);
            az_0 az_02 = am.var_a_az_0_arr_a[n4];
            az_0 az_03 = am.var_a_az_0_arr_a[n5];
            az_0 az_04 = am.var_a_az_0_arr_a[n6];
            aq_0.b(q_02, az_02.a[c_0.var_int_arr_arr_arr_a[this.te][0][0]].J, this.ta + c_0.var_int_arr_arr_arr_a[this.te][0][1] + az_02.a[c_0.var_int_arr_arr_arr_a[this.te][0][0]].aq, this.tb - c_0.var_int_arr_arr_arr_a[this.te][0][2] + az_02.a[c_0.var_int_arr_arr_arr_a[this.te][0][0]].ar + this.tc, 0, 0);
            aq_0.b(q_02, az_03.a[c_0.var_int_arr_arr_arr_a[this.te][1][0]].J, this.ta + c_0.var_int_arr_arr_arr_a[this.te][1][1] + az_03.a[c_0.var_int_arr_arr_arr_a[this.te][1][0]].aq, this.tb - c_0.var_int_arr_arr_arr_a[this.te][1][2] + az_03.a[c_0.var_int_arr_arr_arr_a[this.te][1][0]].ar + this.tc, 0, 0);
            aq_0.b(q_02, az_04.a[c_0.var_int_arr_arr_arr_a[this.te][2][0]].J, this.ta + c_0.var_int_arr_arr_arr_a[this.te][2][1] + az_04.a[c_0.var_int_arr_arr_arr_a[this.te][2][0]].aq, this.tb - c_0.var_int_arr_arr_arr_a[this.te][2][2] + az_04.a[c_0.var_int_arr_arr_arr_a[this.te][2][0]].ar + this.tc, 0, 0);
            if (!ai_0.cg) {
                n2 = 0;
                while (n2 < bS.a[sX].size()) {
                    bF bF3 = (bF)bS.a[sX].elementAt(n2);
                    if (bF3.ai != -1 && bF3.aI == 3) {
                        bF3.aK(q_02);
                    }
                    ++n2;
                }
            }
            q_02.e(-q_02.i(), -q_02.j());
            if (ai_0.jZ < 200) {
                bd_0.b(am.mx, am.mw, am.my, am.mz, q_02);
                aq_0.b(q_02, az_02.a[c_0.var_int_arr_arr_arr_a[0][0][0]].J, ai_0.jZ / 2 + c_0.var_int_arr_arr_arr_a[0][0][1] + az_02.a[c_0.var_int_arr_arr_arr_a[0][0][0]].aq, am.mw + 30 + n3 * 3 - c_0.var_int_arr_arr_arr_a[0][0][2] + az_02.a[c_0.var_int_arr_arr_arr_a[0][0][0]].ar + this.tc, 0, 0);
                aq_0.b(q_02, az_03.a[c_0.var_int_arr_arr_arr_a[0][1][0]].J, ai_0.jZ / 2 + c_0.var_int_arr_arr_arr_a[0][1][1] + az_03.a[c_0.var_int_arr_arr_arr_a[0][1][0]].aq, am.mw + 30 + n3 * 3 - c_0.var_int_arr_arr_arr_a[0][1][2] + az_03.a[c_0.var_int_arr_arr_arr_a[0][1][0]].ar + this.tc, 0, 0);
                aq_0.b(q_02, az_04.a[c_0.var_int_arr_arr_arr_a[0][2][0]].J, ai_0.jZ / 2 + c_0.var_int_arr_arr_arr_a[0][2][1] + az_04.a[c_0.var_int_arr_arr_arr_a[0][2][0]].aq, am.mw + 30 + n3 * 3 - c_0.var_int_arr_arr_arr_a[0][2][2] + az_04.a[c_0.var_int_arr_arr_arr_a[0][2][0]].ar + this.tc, 0, 0);
                n2 = 0;
                while (n2 < aA.H.length) {
                    if (sZ == n2) {
                        q_02.a(am.var_javax_microedition_lcdui_Image_bs, 0, 0, 13, 16, 2, am.mx + 10 + (ai_0.jW % 7 > 3 ? 1 : 0), am.mw + 35 + n2 * n3, bp_0.se);
                        q_02.a(am.var_javax_microedition_lcdui_Image_bs, 0, 0, 13, 16, 0, am.mx + am.my - 10 - (ai_0.jW % 7 > 3 ? 1 : 0), am.mw + 35 + n2 * n3, bp_0.se);
                    }
                    bP.f.a(q_02, aA.H[n2], am.mx + 20, am.mw + 30 + n2 * n3, 0);
                    ++n2;
                }
                bP.f.a(q_02, aA.I[sX], am.mx + 70, am.mw + 30 + n3 * 1, 0);
                bP.f.a(q_02, aA.r[sX][sY], am.mx + 55, am.mw + 30 + n3 * 2, 0);
            } else {
                n2 = 110;
                int n7 = 60;
                if (ai_0.jZ > ai_0.ka) {
                    n2 = 100;
                    n7 = 45;
                }
                int n8 = 0;
                while (n8 < 3) {
                    if (n8 != sX) {
                        q_02.a(am.var_javax_microedition_lcdui_Image_aW, ai_0.jZ / 2 - 78 + n8 * 78, n2, 3);
                    } else {
                        if (sZ == 1) {
                            q_02.a(am.var_javax_microedition_lcdui_Image_bs, 0, 0, 13, 16, 4, ai_0.jZ / 2 - 78 + n8 * 78, n2 - 20 + (ai_0.jW % 7 > 3 ? 1 : 0), bp_0.se);
                        }
                        q_02.a(am.var_javax_microedition_lcdui_Image_aX, ai_0.jZ / 2 - 78 + n8 * 78, n2, 3);
                    }
                    bP.f.a(q_02, aA.I[n8], ai_0.jZ / 2 - 78 + n8 * 78, n2 - 5, 2);
                    ++n8;
                }
                n8 = 0;
                while (n8 < 3) {
                    if (n8 != sY) {
                        q_02.a(am.var_javax_microedition_lcdui_Image_aW, ai_0.jZ / 2 - 78 + n8 * 78, n2 + n7, 3);
                    } else {
                        if (sZ == 2) {
                            q_02.a(am.var_javax_microedition_lcdui_Image_bs, 0, 0, 13, 16, 4, ai_0.jZ / 2 - 78 + n8 * 78, n2 + n7 - 20 + (ai_0.jW % 7 > 3 ? 1 : 0), bp_0.se);
                        }
                        q_02.a(am.var_javax_microedition_lcdui_Image_aX, ai_0.jZ / 2 - 78 + n8 * 78, n2 + n7, 3);
                    }
                    bP.f.a(q_02, aA.r[sX][n8], ai_0.jZ / 2 - 78 + n8 * 78, n2 + n7 - 5, 2);
                    ++n8;
                }
                if (sZ == 0) {
                    q_02.a(am.var_javax_microedition_lcdui_Image_bs, 0, 0, 13, 16, 4, ai_0.jZ / 2, 20 + (ai_0.jW % 7 > 3 ? 1 : 0), bp_0.se);
                }
            }
            q.aE(q_02);
            q_02.f(0, 0, ai_0.jZ, ai_0.ka);
            if (this.ac != null) {
                this.ac.aL(q_02);
            }
            super.a(q_02);
        }
    }

    public final void a(int n2, Object object) {
        switch (n2) {
            case 8000: {
                if (q.d().equals("")) {
                    ai_0.f(aA.bE);
                    return;
                }
                if (q.d().length() < 5) {
                    ai_0.f(aA.bF);
                    return;
                }
                if (q.d().length() > 15) {
                    ai_0.f(aA.bG);
                    return;
                }
                CollectionNewGameReset.beforeCreate();
                aY.a().b(q.d(), sX, p[sX][sY]);
                return;
            }
            case 8001: {
                if (ai_0.var_a_au_0_a.et) {
                    ai_0.b(aA.gD, new bl_0(aA.cn, this, 10019, null), new bl_0(aA.co, this, 10020, null));
                    return;
                }
                aw_0.a().dG();
                ai_0.var_a_aX_a.al();
                return;
            }
            case 10018: {
                return;
            }
            default: {
                return;
            }
            case 10019: {
                aw_0.a().dG();
                ai_0.cy();
                ai_0.var_a_aX_a.al();
                return;
            }
            case 10020: 
        }
        ai_0.cy();
    }
}

