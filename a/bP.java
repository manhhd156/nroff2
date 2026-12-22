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
import a.i_0;
import a.q_0;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

public final class bP {
    private int tO;
    private int tP;
    private Image ck;
    private String hI;
    private int[][] var_int_arr_arr_q;
    private static String hJ = " 0123456789+-*='_?.,<>/[]{}!@#$%^&*():a\u00e1\u00e0\u1ea3\u00e3\u1ea1\u00e2\u1ea5\u1ea7\u1ea9\u1eab\u1ead\u0103\u1eaf\u1eb1\u1eb3\u1eb5\u1eb7bcd\u0111e\u00e9\u00e8\u1ebb\u1ebd\u1eb9\u00ea\u1ebf\u1ec1\u1ec3\u1ec5\u1ec7fghi\u00ed\u00ec\u1ec9\u0129\u1ecbjklmno\u00f3\u00f2\u1ecf\u00f5\u1ecd\u00f4\u1ed1\u1ed3\u1ed5\u1ed7\u1ed9\u01a1\u1edb\u1edd\u1edf\u1ee1\u1ee3pqrstu\u00fa\u00f9\u1ee7\u0169\u1ee5\u01b0\u1ee9\u1eeb\u1eed\u1eef\u1ef1vxy\u00fd\u1ef3\u1ef7\u1ef9\u1ef5zwA\u00c1\u00c0\u1ea2\u00c3\u1ea0\u0102\u1eb0\u1eae\u1eb2\u1eb4\u1eb6\u00c2\u1ea4\u1ea6\u1ea8\u1eaa\u1eacBCD\u0110E\u00c9\u00c8\u1eba\u1ebc\u1eb8\u00ca\u1ebe\u1ec0\u1ec2\u1ec4\u1ec6FGHI\u00cd\u00cc\u1ec8\u0128\u1ecaJKLMNO\u00d3\u00d2\u1ece\u00d5\u1ecc\u00d4\u1ed0\u1ed2\u1ed4\u1ed6\u1ed8\u01a0\u1eda\u1edc\u1ede\u1ee0\u1ee2PQRSTU\u00da\u00d9\u1ee6\u0168\u1ee4\u01af\u1ee8\u1eea\u1eec\u1eee\u1ef0VXY\u00dd\u1ef2\u1ef6\u1ef8\u1ef4ZW";
    public static bP a = new bP(hJ, "/myfont/tahoma_7b_red.png", "/myfont/tahoma_7b", 0);
    public static bP b = new bP(hJ, "/myfont/tahoma_7b_blue.png", "/myfont/tahoma_7b", 0);
    public static bP c = new bP(hJ, "/myfont/tahoma_7b_white.png", "/myfont/tahoma_7b", 0);
    public static bP d = new bP(hJ, "/myfont/tahoma_7b_yellow.png", "/myfont/tahoma_7b", 0);
    public static bP e = new bP(hJ, "/myfont/tahoma_7b_yellow.png", "/myfont/tahoma_7b", 0);
    public static bP f = new bP(hJ, "/myfont/tahoma_7b_brown.png", "/myfont/tahoma_7b", 0);
    public static bP g = new bP(hJ, "/myfont/tahoma_7b_green2.png", "/myfont/tahoma_7b", 0);
    public static bP h = new bP(hJ, "/myfont/tahoma_7b_green.png", "/myfont/tahoma_7b", 0);
    public static bP i = new bP(hJ, "/myfont/tahoma_7b_focus.png", "/myfont/tahoma_7b", 0);
    public static bP j = new bP(hJ, "/myfont/tahoma_7b_unfocus.png", "/myfont/tahoma_7b", 0);
    public static bP k = new bP(hJ, "/myfont/tahoma_7.png", "/myfont/tahoma_7", 0);
    public static bP l = new bP(hJ, "/myfont/tahoma_7_blue1.png", "/myfont/tahoma_7", 0);
    public static bP m = new bP(hJ, "/myfont/tahoma_7_green2.png", "/myfont/tahoma_7", 0);
    public static bP n = new bP(hJ, "/myfont/tahoma_7_yellow.png", "/myfont/tahoma_7", 0);
    public static bP o = new bP(hJ, "/myfont/tahoma_7_grey.png", "/myfont/tahoma_7", 0);
    public static bP p = new bP(hJ, "/myfont/tahoma_7_red.png", "/myfont/tahoma_7", 0);
    public static bP var_a_bP_q;
    public static bP r;
    public static bP s;
    public static bP t;
    private static bP u;
    private static bP v;
    private static bP w;
    public static bP x;
    private static bP y;
    public static bP z;
    public static bP A;
    public static bP B;
    public static bP C;
    public static bP D;
    public static bP E;
    public static bP F;
    public static bP G;
    public static bP H;
    public static bP I;
    public static bP J;
    public static bP K;
    public static bP L;
    public static bP M;
    public static bP N;
    private String hK;

    static {
        var_a_bP_q = new bP(hJ, "/myfont/tahoma_7_blue.png", "/myfont/tahoma_7", 0);
        r = new bP(hJ, "/myfont/tahoma_7_green.png", "/myfont/tahoma_7", 0);
        s = new bP(hJ, "/myfont/tahoma_7_white.png", "/myfont/tahoma_7", 0);
        t = new bP(hJ, "/myfont/tahoma_8b.png", "/myfont/tahoma_8b", -1);
        u = new bP(" 0123456789+-", "/myfont/number_yellow.png", "/myfont/number", 0);
        v = new bP(" 0123456789+-", "/myfont/number_red.png", "/myfont/number", 0);
        w = new bP(" 0123456789+-", "/myfont/number_green.png", "/myfont/number", 0);
        x = new bP(" 0123456789+-", "/myfont/number_gray.png", "/myfont/number", 0);
        y = new bP(" 0123456789+-", "/myfont/number_orange.png", "/myfont/number", 0);
        z = v;
        A = c;
        B = u;
        C = w;
        D = y;
        E = l;
        F = p;
        G = n;
        H = r;
        I = o;
        J = n;
        K = g;
        L = s;
        M = h;
        N = l;
    }

    private bP(String string, String string2, String string3, int n2) {
        try {
            this.hI = string;
            this.tO = n2;
            this.hK = string2;
            FilterInputStream filterInputStream = null;
            this.ck = af.b(this.hK);
            try {
                filterInputStream = new DataInputStream(i_0.a(string3));
                this.var_int_arr_arr_q = new int[((DataInputStream)filterInputStream).readShort()][];
                int n3 = 0;
                while (n3 < this.var_int_arr_arr_q.length) {
                    int n4;
                    this.var_int_arr_arr_q[n3] = new int[4];
                    this.var_int_arr_arr_q[n3][0] = ((DataInputStream)filterInputStream).readShort();
                    this.var_int_arr_arr_q[n3][1] = ((DataInputStream)filterInputStream).readShort();
                    this.var_int_arr_arr_q[n3][2] = ((DataInputStream)filterInputStream).readShort();
                    this.var_int_arr_arr_q[n3][3] = ((DataInputStream)filterInputStream).readShort();
                    this.tP = n4 = this.var_int_arr_arr_q[n3][3];
                    ++n3;
                }
            }
            catch (Exception exception) {
                try {
                    filterInputStream.close();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("paht data:" + string2);
        }
    }

    public final int z() {
        return this.tP;
    }

    public final int b(String string) {
        int n2 = 0;
        int n3 = 0;
        while (n3 < string.length()) {
            int n4 = this.hI.indexOf(string.charAt(n3));
            if (n4 == -1) {
                n4 = 0;
            }
            n2 += this.var_int_arr_arr_q[n4][2] + this.tO;
            ++n3;
        }
        return n2;
    }

    public final void a(q_0 q_02, String string, int n2, int n3, int n4) {
        int n5 = string.length();
        n4 = n4 == 0 ? n2 : (n4 == 1 ? n2 - this.b(string) : n2 - (this.b(string) >> 1));
        int n6 = 0;
        while (n6 < n5) {
            n2 = this.hI.indexOf(string.charAt(n6));
            if (n2 == -1) {
                n2 = 0;
            }
            if (n2 >= 0) {
                q_02.a(this.ck, this.var_int_arr_arr_q[n2][0], this.var_int_arr_arr_q[n2][1], this.var_int_arr_arr_q[n2][2], this.var_int_arr_arr_q[n2][3], 0, n4, n3, 20);
            }
            n4 += this.var_int_arr_arr_q[n2][2] + this.tO;
            ++n6;
        }
    }

    public final void a(q_0 q_02, String string, int n2, int n3, int n4, bP bP2) {
        int n5 = string.length();
        n4 = n4 == 0 ? n2 : (n4 == 1 ? n2 - this.b(string) : n2 - (this.b(string) >> 1));
        int n6 = 0;
        while (n6 < n5) {
            n2 = this.hI.indexOf(string.charAt(n6));
            if (n2 == -1) {
                n2 = 0;
            }
            if (n2 >= 0) {
                if (!ai_0.cg) {
                    q_02.a(bP2.ck, this.var_int_arr_arr_q[n2][0], this.var_int_arr_arr_q[n2][1], this.var_int_arr_arr_q[n2][2], this.var_int_arr_arr_q[n2][3], 0, n4 + 1, n3, 20);
                    q_02.a(bP2.ck, this.var_int_arr_arr_q[n2][0], this.var_int_arr_arr_q[n2][1], this.var_int_arr_arr_q[n2][2], this.var_int_arr_arr_q[n2][3], 0, n4, n3 + 1, 20);
                }
                q_02.a(this.ck, this.var_int_arr_arr_q[n2][0], this.var_int_arr_arr_q[n2][1], this.var_int_arr_arr_q[n2][2], this.var_int_arr_arr_q[n2][3], 0, n4, n3, 20);
            }
            n4 += this.var_int_arr_arr_q[n2][2] + this.tO;
            ++n6;
        }
    }

    public final String[] a(String string, int n2) {
        int n3 = n2;
        String string2 = string;
        bP bP2 = this;
        O o = new O("vLine");
        String string3 = "";
        int n4 = 0;
        while (n4 < string2.length()) {
            if (string2.charAt(n4) != '\n' && string2.charAt(n4) != '\b') {
                if (bP2.b(string3 = String.valueOf(string3) + string2.charAt(n4)) > n3) {
                    int n5 = string3.length() - 1;
                    while (n5 >= 0 && string3.charAt(n5) != ' ') {
                        --n5;
                    }
                    if (n5 < 0) {
                        n5 = string3.length() - 1;
                    }
                    o.b(string3.substring(0, n5));
                    n4 = n4 - (string3.length() - n5) + 1;
                    string3 = "";
                }
                if (n4 == string2.length() - 1 && !string3.trim().equals("")) {
                    o.b(string3);
                }
            } else {
                o.b(string3);
                string3 = "";
            }
            ++n4;
        }
        O o2 = o;
        String[] stringArray = new String[o.size()];
        int n6 = 0;
        while (n6 < o2.size()) {
            stringArray[n6] = o2.elementAt(n6).toString();
            ++n6;
        }
        return stringArray;
    }

    public final void b(q_0 q_02, String string, int n2, int n3, int n4) {
        this.a(q_02, string, n2, n3, 2);
    }

    public final void b(q_0 q_02, String string, int n2, int n3, int n4, bP bP2) {
        this.a(q_02, string, n2, n3, n4, bP2);
    }
}

