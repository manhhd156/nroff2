/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.G;
import a.O;
import a.af;
import a.ai_0;
import a.am;
import a.at_0;
import a.bF;
import a.c_0;
import a.i_0;
import a.m;
import a.q_0;
import a.x_0;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import main.GameMidlet;
import patch.TM;

public final class ba {
    public static int pK;
    public static int pL;
    public static int pM;
    public static int pN;
    public static int pO;
    private static int pP;
    public static int[] bB;
    public static int[] bC;
    private static Image[] k;
    private static Image bI;
    private static Image bJ;
    public static Image bK;
    private static Image bL;
    private static Image bM;
    public static byte aA;
    private static int pQ;
    private static int pR;
    private static int pS;
    private static int pT;
    public static boolean fl;
    public static String hp;
    public static int pU;
    public static int pV;
    public static int pW;
    public static int pX;
    public static int pY;
    public static int pZ;
    public static byte aB;
    public static byte aC;
    public static O var_a_O_aj;
    public static O ak;
    public static O al;
    public static String[] var_java_lang_String_arr_aj;
    public static Image bN;
    private static int[] bD;
    public static int[][] m;
    public static int[][][] b;
    public static Image bO;
    public static int qa;
    public static int qb;
    public static int qc;
    public static int qd;
    public static int qe;
    public static int qf;
    public static int qg;

    static {
        pP = -1;
        aA = (byte)24;
        fl = false;
        hp = "";
        pV = -1;
        pZ = -1;
        aC = (byte)-1;
        var_a_O_aj = new O("vGO");
        ak = new O("vItemBg");
        al = new O("vCurrItem");
        bN = af.b("/mainImage/myTexture2dbong.png");
        bD = new int[]{21, 22, 23, 39, 40, 41};
        bO = af.b("/bg/light.png");
        qg = 0;
        new O("vObject");
        int[] nArray = new int[]{21, 22, 23, 24, 25, 26};
        int[] nArray2 = new int[3];
        nArray2[1] = 7;
        nArray2[2] = 14;
        int[] nArray3 = new int[]{5257738, 8807192};
    }

    public static boolean Q() {
        if (pU == 186) {
            return true;
        }
        return pU == 51 || pU == 103 || pU == 112 || pU == 113 || pU == 129 || pU == 130;
    }

    public static boolean R() {
        return pU == 39 || pU == 40 || pU == 41;
    }

    public static boolean S() {
        return am.var_a_bm_0_a != null && pU == am.var_a_bm_0_a.ad;
    }

    public static bF a(int n2) {
        int n3 = 0;
        while (n3 < ak.size()) {
            bF bF2 = (bF)ak.elementAt(n3);
            if (bF2.tn == n2) {
                return bF2;
            }
            ++n3;
        }
        return null;
    }

    public static boolean T() {
        int n2 = 0;
        while (n2 < bD.length) {
            if (pU == bD[n2]) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    public static boolean h(int n2) {
        if (n2 != 156 && n2 != 330 && n2 != 345 && n2 != 334) {
            if (pU != 54 && pU != 55 && pU != 56 && pU != 57 && pU != 58 && pU != 59 && pU != 103) {
                int n3 = 0;
                int n4 = 0;
                while (n4 < al.size()) {
                    if (((bF)ba.al.elementAt((int)n4)).tn == n2) {
                        ++n3;
                    }
                    ++n4;
                }
                return n3 > 2;
            }
            return false;
        }
        return false;
    }

    public static final void ez() {
        if (bI == null) {
            bI = af.javax_microedition_lcdui_Image_a("/tWater/wtf.png");
        }
        if (bJ == null) {
            bJ = af.javax_microedition_lcdui_Image_a("/tWater/twtf.png");
        }
        if (bK == null) {
            bK = af.javax_microedition_lcdui_Image_a("/tWater/wts.png");
        }
        if (bL == null) {
            bL = af.javax_microedition_lcdui_Image_a("/tWater/wtsN.png");
        }
        if (bM == null) {
            bM = af.javax_microedition_lcdui_Image_a("/tWater/wtsN2.png");
        }
        System.gc();
    }

    public static void ac(int n2) {
        pN = pL * aA;
        pM = pK * aA;
        --n2;
        try {
            int n3 = 0;
            while (n3 < pK * pL) {
                int n4 = 0;
                while (n4 < m[n2].length) {
                    int[] nArray = b[n2][n4];
                    int n5 = m[n2][n4];
                    int[] nArray2 = nArray;
                    int n6 = n3;
                    int n7 = 0;
                    while (n7 < nArray2.length) {
                        if (bB[n6] == nArray2[n7]) {
                            ba.bC[n6] = bC[n6] | n5;
                            break;
                        }
                        ++n7;
                    }
                    ++n4;
                }
                ++n3;
            }
        }
        catch (Exception exception) {
            System.out.println("Error Load Map");
            exception.printStackTrace();
            GameMidlet.var_main_GameMidlet_a.a();
        }
    }

    public static boolean U() {
        return pU == 45 || pU == 46 || pU == 48;
    }

    public static boolean V() {
        if (pU == 186) {
            return true;
        }
        return fl || pU == 45 || pU == 46 || pU == 48 || pU == 51 || pU == 52 || pU == 103 || pU == 112 || pU == 113 || pU == 115 || pU == 117 || pU == 118 || pU == 119 || pU == 120 || pU == 121 || pU == 125 || pU == 129 || pU == 130;
    }

    private static void h(q_0 q_02, int n2, int n3, int n4) {
        try {
            if (k == null) {
                return;
            }
            if (k.length != 1) {
                q_02.a(k[n2], n3 * aA, n4 * aA, 0);
                return;
            }
            q_02.a(k[0], 0, n2 * aA, aA, aA, 0, n3 * aA, n4 * aA, 0);
        }
        catch (Exception exception) {}
    }

    private static void e(q_0 q_02, int n2, int n3, int n4, int n5) {
        try {
            if (k != null) {
                if (k.length == 1) {
                    q_02.a(k[0], 0, n2 * 24, 24, 24, 0, n3, n4, 0);
                } else {
                    q_02.a(k[n2], n3, n4, 0);
                }
            }
        }
        catch (Exception exception) {}
    }

    public static final void aC(q_0 q_02) {
        try {
            int n2;
            int n3;
            if (c_0.var_boolean_H) {
                return;
            }
            am.a_am_a();
            am.b(q_02, 1);
            int n4 = am.lj;
            while (n4 < am.ll) {
                n3 = am.lk;
                while (n3 < am.lm) {
                    if (n4 != 0 && n4 != pK - 1) {
                        n2 = bB[n3 * pK + n4] - 1;
                        if ((ba.g(n4, n3) & 0x100) != 256) {
                            if ((ba.g(n4, n3) & 0x20) == 32) {
                                q_02.a(bI, 0, 24 * (ai_0.jW % 8 >> 1), 24, 24, 0, n4 * aA, n3 * aA, 0);
                            } else if ((ba.g(n4, n3) & 0x80) == 128) {
                                q_02.a(bJ, 0, 24 * (ai_0.jW % 8 >> 1), 24, 24, 0, n4 * aA, n3 * aA, 0);
                            } else if (pO != 13 || n2 == -1) {
                                if (pO == 2 && (ba.g(n4, n3) & 0x200) == 512 && n2 != -1) {
                                    ba.e(q_02, n2, n4 * aA, n3 * aA, 24);
                                    ba.e(q_02, n2, n4 * aA, n3 * aA + 1, 24);
                                }
                                if ((ba.g(n4, n3) & 0x10) == 16) {
                                    pQ = n4 * aA - am.kZ;
                                    pR = pQ - am.kQ;
                                    pT = (aA - 2) * pR / aA;
                                    pS = pT + am.kQ;
                                    ba.e(q_02, n2, pS + am.kZ, n3 * aA, 24);
                                } else if ((ba.g(n4, n3) & 0x200) == 512) {
                                    if (n2 != -1) {
                                        ba.e(q_02, n2, n4 * aA, n3 * aA, 24);
                                        ba.e(q_02, n2, n4 * aA, n3 * aA + 1, 24);
                                    }
                                } else if (n2 != -1) {
                                    ba.h(q_02, n2, n4, n3);
                                }
                            }
                        }
                    }
                    ++n3;
                }
                ++n4;
            }
            if (am.kZ < 24) {
                n4 = am.lk;
                while (n4 < am.lm) {
                    n3 = bB[n4 * pK + 1] - 1;
                    if (n3 != -1) {
                        ba.h(q_02, n3, 0, n4);
                    }
                    ++n4;
                }
            }
            if (am.kZ > am.lh) {
                n4 = pK - 2;
                n3 = am.lk;
                while (n3 < am.lm) {
                    n2 = bB[n3 * pK + n4] - 1;
                    if (n2 != -1) {
                        ba.h(q_02, n2, n4 + 1, n3);
                    }
                    ++n3;
                }
                return;
            }
        }
        catch (Exception exception) {}
    }

    private static boolean W() {
        return pU != 54 && pU != 55 && pU != 56 && pU != 57 && pU != 138 && pU != 167;
    }

    public static final void aD(q_0 q_02) {
        if (!ai_0.cg) {
            try {
                int n2 = am.lj;
                while (n2 < am.ll) {
                    int n3 = am.lk;
                    while (n3 < am.lm) {
                        if ((ba.g(n2, n3) & 0x40) == 64) {
                            Image image = pO == 5 ? bL : (pO == 8 ? bM : bK);
                            if (!ba.W()) {
                                q_02.a(image, 0, 0, 24, 24, 0, n2 * aA, n3 * aA - 1, 0);
                                q_02.a(image, 0, 0, 24, 24, 0, n2 * aA, n3 * aA - 3, 0);
                            }
                            q_02.a(image, 0, (ai_0.jW % 8 >> 2) * 24, 24, 24, 0, n2 * aA, n3 * aA - 12, 0);
                            if (qg == 0 && ba.W()) {
                                qg = n3 * aA - 12;
                                int n4 = 0xFFFFFF;
                                if (ai_0.kn == 2) {
                                    n4 = 10871287;
                                } else if (ai_0.kn == 4) {
                                    n4 = 8111470;
                                } else if (ai_0.kn == 7) {
                                    n4 = 5693125;
                                } else if (ai_0.kn == 19) {
                                    n4 = 0xFF0000;
                                }
                                G.d(n4, qg + 15);
                            }
                        }
                        ++n3;
                    }
                    ++n2;
                }
                G.s(q_02);
            }
            catch (Exception exception) {}
        }
        TM.drawTrap(q_02);
    }

    public static synchronized void ad(int n2) throws IOException {
        InputStream inputStream;
        var_a_O_aj.aL();
        al.aL();
        a.m.var_a_O_j.aL();
        a.m.var_a_O_k.aL();
        at_0.ai.aL();
        if (n2 == 186) {
            n2 = 113;
        }
        if ((inputStream = i_0.a("/mymap/" + n2)) == null) {
            inputStream = i_0.a("/map/tile_map_data/" + n2);
        }
        if (inputStream == null) {
            throw new IOException("Missing offline tile map " + n2);
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        pK = (char)dataInputStream.read();
        pL = (char)dataInputStream.read();
        bB = new int[pK * pL];
        int n3 = 0;
        while (n3 < pK * pL) {
            ba.bB[n3] = (char)dataInputStream.read();
            ++n3;
        }
        bC = new int[bB.length];
        try {
            dataInputStream.close();
        }
        catch (Exception exception) {}
    }

    public static final int g(int n2, int n3) {
        try {
            return bC[n3 * pK + n2];
        }
        catch (Exception exception) {
            return 1000;
        }
    }

    public static final int h(int n2, int n3) {
        try {
            return bC[n3 / aA * pK + n2 / aA];
        }
        catch (Exception exception) {
            return 1000;
        }
    }

    public static final boolean c(int n2, int n3, int n4) {
        try {
            return (bC[n3 / aA * pK + n2 / aA] & n4) == n4;
        }
        catch (Exception exception) {
            return false;
        }
    }

    public static final void d(int n2, int n3, int n4) {
        ba.bC[n3 / ba.aA * ba.pK + n2 / ba.aA] = bC[n3 / aA * pK + n2 / aA] | 0x200;
    }

    public static final void e(int n2, int n3, int n4) {
        ba.bC[n3 / ba.aA * ba.pK + n2 / ba.aA] = bC[n3 / aA * pK + n2 / aA] & 0xFFFFFDFF;
    }

    public static final int n(int n2) {
        return n2 / aA * aA;
    }

    public static final int o(int n2) {
        return n2 / aA * aA;
    }

    public static void eA() {
        System.gc();
        if (pP != pO) {
            if (af.jK != 5 && af.jK != 3 && af.jK != 8) {
                if (af.javax_microedition_lcdui_Image_a("/t/" + pO + "$1.png") != null) {
                    x_0.d("x" + q_0.fT + "t" + pO);
                    k = new Image[100];
                    int n2 = 0;
                    while (n2 < k.length) {
                        ba.k[n2] = af.javax_microedition_lcdui_Image_a("/t/" + pO + "$" + (n2 + 1) + ".png");
                        ++n2;
                    }
                } else {
                    Image image = af.javax_microedition_lcdui_Image_a("/t/" + pO + ".png");
                    if (image != null) {
                        Image[] imageArray = new Image[1];
                        k = imageArray;
                        imageArray[0] = image;
                    }
                }
            } else if (q_0.fT == 1) {
                Image[] imageArray = new Image[1];
                k = imageArray;
                imageArray[0] = af.c("/t/" + pO + ".png");
            } else {
                k = new Image[100];
                int n3 = 0;
                while (n3 < k.length) {
                    ba.k[n3] = af.c("/t/" + pO + "/" + (n3 + 1) + ".png");
                    ++n3;
                }
            }
            pP = pO;
        }
    }
}

