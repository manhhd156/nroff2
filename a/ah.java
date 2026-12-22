/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.J;
import a.O;
import a.aA;
import a.aE;
import a.aG;
import a.aX;
import a.aY;
import a.af;
import a.ai_0;
import a.am;
import a.aq_0;
import a.aw_0;
import a.bF;
import a.bP;
import a.bS;
import a.ba;
import a.bl_0;
import a.c_0;
import a.g_0;
import a.i_0;
import a.q_0;
import a.y_0;
import java.io.DataInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

public final class ah
extends aG
implements aE {
    public static boolean cf;
    private c_0 n;
    private int jL;
    private int jM;
    private int jN;
    private int jO = 45;
    private bl_0 q;
    private int[] ay;
    private int[] az;
    private int jP;

    private static void a(byte[] byArray) {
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

    public ah() {
        int[] nArray = new int[3];
        nArray[1] = 4;
        nArray[2] = 8;
        this.ay = nArray;
        int[] nArray2 = new int[10];
        nArray2[5] = 1;
        nArray2[6] = 1;
        nArray2[7] = 1;
        nArray2[8] = 1;
        nArray2[9] = 1;
        this.az = nArray2;
        this.jP = 0;
        try {
            if (!ai_0.cg) {
                byte[] byArray = new byte[]{39, 40, 41};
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
            ah.a(new byte[]{39, 40, 41});
        }
        catch (Exception exception) {}
        this.jM = 168;
        this.jN = 350;
        aq_0.a = new J[32000];
        aq_0.k = new byte[32000];
        aq_0.W = (short)32000;
    }

    public final void g(c_0 c_02) {
        this.n = new c_0();
        this.jL = this.n.var_int_D = c_02.var_int_D;
        this.n.aB = c_02.aB;
        this.n.aA = c_02.aA;
        this.n.aD = c_02.aD;
        this.n.aC = c_02.aC;
        this.n.aE = c_02.aE;
        this.n.var_java_lang_String_h = c_02.var_java_lang_String_h;
        this.al();
    }

    public final void al() {
        ai_0.var_a_aD_a.ew = false;
        ai_0.cy();
        am.a_am_a().cF();
        super.al();
        ah ah2 = this;
        ba.bB = new int[bS.r[this.jL].length];
        int n2 = 0;
        while (n2 < bS.r[ah2.jL].length) {
            ba.bB[n2] = bS.r[ah2.jL][n2];
            ++n2;
        }
        ba.bC = bS.s[ah2.jL];
        ba.pN = bS.co[ah2.jL];
        ba.pM = bS.cn[ah2.jL];
        ba.pO = bS.cn[ah2.jL];
        ba.pK = bS.cl[ah2.jL];
        ba.pL = bS.cm[ah2.jL];
        ba.pO = ah2.ay[ah2.jL] + 1;
        ba.eA();
        ai_0.x(ah2.ay[ah2.jL]);
        am.l(ah2.jM, ah2.jN);
        c_0.var_boolean_H = false;
        this.N = new bl_0(aA.cw, this, 100, null);
        this.M = new bl_0(aA.cA, this, 101, null);
        this.q = new bl_0(aX.ah[aX.pw], this, 102, null);
        this.q.tH = 1;
        this.q.tI = 3;
    }

    public final void a(q_0 q_02) {
        if (g_0.av && !cf && !c_0.var_boolean_H) {
            ai_0.aq(q_02);
            q_02.e(-am.kZ, -am.la);
            int n2 = 0;
            while (n2 < bS.a[this.jL].size()) {
                bF bF2 = (bF)bS.a[this.jL].elementAt(n2);
                if (bF2.ai != -1 && bF2.aI == 1) {
                    bF2.aK(q_02);
                }
                ++n2;
            }
            ba.aC(q_02);
            q_02.a(ba.bN, am.kZ + ai_0.kb, this.jN + this.jO + 1, 3);
            if (this.n != null) {
                this.n.a(q_02, am.kZ + ai_0.kb, this.jN + this.jO, 1, this.az[this.jP], true);
                bP.d.a(q_02, this.n.var_java_lang_String_h, am.kZ + ai_0.kb, this.jN - 15, 2, bP.I);
            }
            q_02.f(0, 0, ai_0.jZ, ai_0.ka);
            super.a(q_02);
            this.q.aL(q_02);
        }
    }

    public final void void_d() {
        super.void_d();
        if (!aw_0.a().P()) {
            cf = true;
            ++this.jP;
            if (this.jP > 50) {
                aX.dT();
                this.jP = 0;
            }
        } else {
            cf = false;
            ++this.jP;
            if (this.jP > this.az.length - 1) {
                this.jP = 0;
            }
            if (this.q != null && this.q.Z()) {
                this.q.eY();
            }
        }
    }

    public final void a(int n2, Object object) {
        switch (n2) {
            case 100: {
                aX.dU();
                return;
            }
            case 101: {
                ai_0.var_a_aX_a.al();
                return;
            }
            case 102: {
                aX.b(-1, true);
                y_0.bq = false;
                ai_0.var_a_y_0_a.al();
            }
        }
    }
}

