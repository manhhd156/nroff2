/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Image
 *  javax.microedition.lcdui.TextBox
 *  javax.microedition.midlet.MIDlet
 */
package a;

import a.aA;
import a.aE;
import a.af;
import a.ag_0;
import a.ai_0;
import a.bP;
import a.bl_0;
import a.q_0;
import a.x_0;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextBox;
import javax.microedition.midlet.MIDlet;
import main.GameMidlet;

public final class bj
implements aE {
    public int qx;
    public int qy;
    public int qz;
    public int qA;
    public boolean fw;
    private boolean fx = false;
    private static int qB = 2;
    private static final int[] bN = new int[]{18, 14, 11, 9, 6, 4, 2};
    private static int qC = 0;
    private static String[] ap = new String[]{" 0", ".,@?!_1\"/$-():*+<=>;%&~#%^&*{}[];'/1", "abc2\u00e1\u00e0\u1ea3\u00e3\u1ea1\u00e2\u1ea5\u1ea7\u1ea9\u1eab\u1ead\u0103\u1eaf\u1eb1\u1eb3\u1eb5\u1eb72", "def3\u0111\u00e9\u00e8\u1ebb\u1ebd\u1eb9\u00ea\u1ebf\u1ec1\u1ec3\u1ec5\u1ec73", "ghi4\u00ed\u00ec\u1ec9\u0129\u1ecb4", "jkl5", "mno6\u00f3\u00f2\u1ecf\u00f5\u1ecd\u00f4\u1ed1\u1ed3\u1ed5\u1ed7\u1ed9\u01a1\u1edb\u1edd\u1edf\u1ee1\u1ee36", "pqrs7", "tuv8\u00fa\u00f9\u1ee7\u0169\u1ee5\u01b0\u1ee9\u1eeb\u1eed\u1eef\u1ef18", "wxyz9\u00fd\u1ef3\u1ef7\u1ef9\u1ef59", "*", "#"};
    private static String[] aq = new String[]{"0", "1", "abc2", "def3", "ghi4", "jkl5", "mno6", "pqrs7", "tuv8", "wxyz9", "0", "0"};
    public String hr = "";
    private String hs = "";
    private String ht = "";
    private String hu = "";
    private int qD = 0;
    private int qE = 0;
    private int qF = 500;
    private int qG = 0;
    private int qH = -1984;
    private int qI = 0;
    private int qJ = 0;
    private int qK = 10;
    private int qL = 0;
    public static boolean fy;
    private static int qM;
    private int qN = 0;
    private static int qO;
    public boolean fz;
    public String hv = "";
    public bl_0 Y;
    private static Image bQ;
    private boolean fA = true;
    public boolean fB = true;
    private static Image bR;

    static {
        qO = 11;
        bQ = af.b("/mainImage/myTexture2der.png");
        bR = af.b("/mainImage/myTexture2dtf.png");
        String[] stringArray = new String[]{"abc", "Abc", "ABC", "123"};
        int[][] nArrayArray = new int[][]{{32, 48}, {49, 69}, {50, 84}, {51, 85}, {52, 68}, {53, 71}, {54, 74}, {55, 67}, {56, 66}, {57, 77}, {42, 128}, {35, 137}, {33, 113}, {63, 97}, {64, 121, 122}, {46, 111}, {44, 108}};
    }

    public final void eE() {
        TextBox textBox = new TextBox(this.hv, "", this.qF, 0);
        textBox.addCommand(new Command(aA.cs, 4, 0));
        textBox.addCommand(new Command(aA.cv, 3, 0));
        textBox.setCommandListener((CommandListener)new ag_0(this, textBox));
        try {
            if (this.qL == 2) {
                textBox.setConstraints(65536);
            } else if (this.qL == 1) {
                textBox.setConstraints(2);
            } else {
                textBox.setConstraints(0);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        textBox.setString(this.hs);
        textBox.setMaxSize(this.qF);
        Display.getDisplay((MIDlet)GameMidlet.var_main_GameMidlet_a).setCurrent((Displayable)textBox);
    }

    public bj() {
        qC = bP.t.z() + 1;
        this.Y = new bl_0(aA.ck, this, 1000, null);
        qM = 0;
        if (x_0.int_a("qwerty") == 1) {
            fy = true;
        }
    }

    public final void eF() {
        if (this.qD > 0 && this.hs.length() > 0) {
            this.hs = String.valueOf(this.hs.substring(0, this.qD - 1)) + this.hs.substring(this.qD, this.hs.length());
            --this.qD;
            this.eG();
            this.eH();
        }
    }

    private void eG() {
        this.hu = this.qL == 2 ? this.ht : this.hs;
        if (this.qG < 0 && bP.t.b(this.hu) + this.qG < this.qz - 6 - 13) {
            this.qG = this.qz - 10 - bP.t.b(this.hu);
        }
        if (this.qG + bP.t.b(this.hu.substring(0, this.qD)) <= 0) {
            this.qG = -bP.t.b(this.hu.substring(0, this.qD));
            this.qG += 40;
        } else if (this.qG + bP.t.b(this.hu.substring(0, this.qD)) >= this.qz - 22) {
            this.qG = this.qz - 10 - bP.t.b(this.hu.substring(0, this.qD)) - 12;
        }
        if (this.qG > 0) {
            this.qG = 0;
        }
    }

    private void ae(int n2) {
        if (n2 == 432) {
            n2 = 119;
        }
        if ((this.qL != 2 && this.qL != 3 || n2 >= 48 && n2 <= 57 || n2 >= 65 && n2 <= 90 || n2 >= 97 && n2 <= 122) && this.hs.length() < this.qF) {
            String string = String.valueOf(this.hs.substring(0, this.qD)) + (char)n2;
            if (this.qD < this.hs.length()) {
                string = String.valueOf(string) + this.hs.substring(this.qD, this.hs.length());
            }
            this.hs = string;
            ++this.qD;
            this.eH();
            this.eG();
        }
    }

    public final boolean i(int n2) {
        if (n2 != 8 && n2 != -8 && n2 != 204) {
            if (n2 >= 65 && n2 <= 122 && !fy) {
                fy = true;
                qM = 0;
                x_0.b("qwerty", 1);
            }
            if (fy) {
                if (n2 == 45) {
                    if (n2 == this.qH && this.qI < bN[qB]) {
                        this.hu = this.hs = String.valueOf(this.hs.substring(0, this.qD - 1)) + '_';
                        this.eH();
                        this.eG();
                        this.qH = -1984;
                        return false;
                    }
                    this.qH = 45;
                }
                if (n2 >= 32) {
                    this.ae(n2);
                    return false;
                }
            }
            if (n2 == qO) {
                ++this.qN;
                if (this.qN > 3) {
                    this.qN = 0;
                }
                this.qI = 1;
                this.qH = n2;
                return false;
            }
            if (n2 == 42) {
                n2 = 58;
            }
            if (n2 == 35) {
                n2 = 59;
            }
            if (n2 < 48 || n2 > 59) {
                this.qJ = 0;
                this.qH = -1984;
                if (n2 == 14) {
                    if (this.qD > 0) {
                        --this.qD;
                        this.eG();
                        this.qK = 10;
                        return false;
                    }
                } else if (n2 == 15) {
                    if (this.qD < this.hs.length()) {
                        ++this.qD;
                        this.eG();
                        this.qK = 10;
                        return false;
                    }
                } else {
                    if (n2 == 19) {
                        this.eF();
                        return false;
                    }
                    this.qH = n2;
                }
            } else if (this.qL == 0 || this.qL == 2 || this.qL == 3) {
                String[] stringArray = this.qL != 2 && this.qL != 3 ? ap : aq;
                if (n2 == this.qH) {
                    this.qJ = (this.qJ + 1) % stringArray[n2 - 48].length();
                    char c2 = stringArray[n2 - 48].charAt(this.qJ);
                    c2 = this.qN == 0 ? Character.toLowerCase(c2) : (this.qN == 1 ? Character.toUpperCase(c2) : (this.qN == 2 ? Character.toUpperCase(c2) : stringArray[n2 - 48].charAt(stringArray[n2 - 48].length() - 1)));
                    String string = String.valueOf(this.hs.substring(0, this.qD - 1)) + c2;
                    if (this.qD < this.hs.length()) {
                        string = String.valueOf(string) + this.hs.substring(this.qD, this.hs.length());
                    }
                    this.hs = string;
                    this.qI = bN[qB];
                    this.eH();
                } else if (this.hs.length() < this.qF) {
                    if (this.qN == 1 && this.qH != -1984) {
                        this.qN = 0;
                    }
                    this.qJ = 0;
                    char c3 = stringArray[n2 - 48].charAt(this.qJ);
                    c3 = this.qN == 0 ? Character.toLowerCase(c3) : (this.qN == 1 ? Character.toUpperCase(c3) : (this.qN == 2 ? Character.toUpperCase(c3) : stringArray[n2 - 48].charAt(stringArray[n2 - 48].length() - 1)));
                    String string = String.valueOf(this.hs.substring(0, this.qD)) + c3;
                    if (this.qD < this.hs.length()) {
                        string = String.valueOf(string) + this.hs.substring(this.qD, this.hs.length());
                    }
                    this.hs = string;
                    this.qI = bN[qB];
                    ++this.qD;
                    this.eH();
                    this.eG();
                }
                this.qH = n2;
            } else if (this.qL == 1) {
                this.ae(n2);
                this.qI = 1;
            }
            return true;
        }
        this.eF();
        return true;
    }

    public final void aE(q_0 q_02) {
        if (this.fA) {
            q_02.f(0, 0, ai_0.jZ, ai_0.ka);
        }
        boolean bl2 = this.fw;
        this.hu = this.qL == 2 ? this.ht : this.hs;
        int n2 = this.qx;
        int n3 = this.qy - 1;
        int n4 = this.qz;
        int n5 = this.qA;
        int n6 = 6 + this.qG + this.qx;
        int n7 = this.qy + (this.qA - bP.t.z()) / 2;
        String string = this.hv;
        String string2 = this.hu;
        int n8 = n7;
        int n9 = n6;
        int n10 = n5;
        int n11 = n4;
        int n12 = n3;
        int n13 = n2;
        q_0 q_03 = q_02;
        q_02.p(0);
        if (bl2) {
            q_02.a(bR, 0, 81, 29, 27, 0, n13, n12, 0);
            q_02.a(bR, 0, 135, 29, 27, 0, n13 + n11 - 29, n12, 0);
            q_02.a(bR, 0, 108, 29, 27, 0, n13 + n11 - 58, n12, 0);
            int n14 = 0;
            while (n14 < (n11 - 58) / 29) {
                q_03.a(bR, 0, 108, 29, 27, 0, n13 + 29 + n14 * 29, n12, 0);
                ++n14;
            }
        } else {
            q_02.a(bR, 0, 0, 29, 27, 0, n13, n12, 0);
            q_02.a(bR, 0, 54, 29, 27, 0, n13 + n11 - 29, n12, 0);
            q_02.a(bR, 0, 27, 29, 27, 0, n13 + n11 - 58, n12, 0);
            int n15 = 0;
            while (n15 < (n11 - 58) / 29) {
                q_03.a(bR, 0, 27, 29, 27, 0, n13 + 29 + n15 * 29, n12, 0);
                ++n15;
            }
        }
        q_03.f(n13 + 3, n12 + 1, n11 - 4, n10);
        if (string2 != null && !string2.equals("")) {
            bP.t.a(q_03, string2, n9, n8, 0);
        } else if (string != null) {
            if (bl2) {
                bP.i.a(q_03, string, n9, n8 + 2, 0);
            } else {
                bP.j.a(q_03, string, n9, n8 + 2, 0);
            }
        }
        q_02.p(0);
        if (this.fw && this.fB) {
            if (this.qI == 0 && (this.qK > 0 || this.qE / 5 % 2 == 0)) {
                q_02.p(7999781);
                q_02.e(7 + this.qG + this.qx + bP.t.b(this.hu.substring(0, this.qD)) - 1, this.qy + (this.qA - qC) / 2 + 1, 1, qC);
            }
            ai_0.am(q_02);
            if (this.hs != null && this.hs.length() > 0 && ai_0.cj && bl2) {
                q_02.a(bQ, this.qx + this.qz - 13, this.qy + this.qA / 2 + 1, 3);
            }
        }
    }

    private void eH() {
        if (this.qL == 2) {
            this.ht = "";
            int n2 = 0;
            while (n2 < this.hs.length()) {
                this.ht = String.valueOf(this.ht) + "*";
                ++n2;
            }
            if (this.qI > 0 && this.qD > 0) {
                this.ht = String.valueOf(this.ht.substring(0, this.qD - 1)) + this.hs.charAt(this.qD - 1) + this.ht.substring(this.qD, this.ht.length());
            }
        }
    }

    public final void eI() {
        this.fB = true;
        ++this.qE;
        if (this.qI > 0) {
            --this.qI;
            if (this.qI == 0) {
                this.qJ = 0;
                if (this.qN == 1 && this.qH != qO) {
                    this.qN = 0;
                }
                this.qH = -1984;
                this.eH();
            }
        }
        if (this.qK > 0) {
            --this.qK;
        }
        if (ai_0.co) {
            if (ai_0.a(this.qx + this.qz - 20, this.qy, 40, this.qA)) {
                this.hs = "";
                this.qD = 0;
                this.eG();
                this.eH();
                this.fw = true;
                return;
            }
            if (ai_0.a(this.qx, this.qy, this.qz, this.qA)) {
                this.eE();
                return;
            }
            this.fw = false;
        }
    }

    public final String d() {
        return this.hs;
    }

    public final void t(String string) {
        if (string != null) {
            this.qH = -1984;
            this.qI = 0;
            this.qJ = 0;
            this.hs = string;
            this.hu = string;
            this.eH();
            this.qD = string.length();
            this.eG();
        }
    }

    public final void af(int n2) {
        this.qF = n2;
    }

    public final void ag(int n2) {
        int n3;
        this.qL = n2;
        this.qF = n3 = 500;
    }

    public final void a(int n2, Object object) {
        switch (n2) {
            case 1000: {
                this.eF();
            }
        }
    }
}

