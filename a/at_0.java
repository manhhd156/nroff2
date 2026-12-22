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
import a.as_0;
import a.bP;
import a.ba;
import a.bl_0;
import a.c_0;
import a.d_0;
import a.q_0;
import javax.microedition.lcdui.Image;

/*
 * Renamed from a.aT
 */
public final class at_0 {
    public static O ai = new O("vPopups");
    public int ph = 100;
    private int pi;
    public String[] ag;
    public int pj;
    public int pk;
    public int pl;
    public int pm;
    public boolean eR = false;
    private int pn = 0;
    private int po;
    public bl_0 V;
    public boolean eS = true;
    public boolean eT = false;
    private static Image bE;
    private static Image bF;
    private static Image bG;
    private static Image bH;

    public static void dA() {
        if (bE == null) {
            bE = af.b("/mainImage/myTexture2dbd3.png");
        }
        if (bG == null) {
            bG = af.b("/mainImage/myTexture2dimgPopup.png");
        }
        if (bH == null) {
            bH = af.b("/mainImage/myTexture2dimgPopup2.png");
        }
        if (bF == null && af.jK == 1) {
            bF = af.b("/mainImage/portal.png");
        }
    }

    public at_0(String string, int n2, int n3) {
        if (string.length() < 10) {
            this.ph = 60;
        }
        if (ai_0.jZ == 128) {
            this.ph = 128;
        }
        this.ag = bP.f.a(string, this.ph - 10);
        this.pi = 7;
        this.pj = n2 - this.ph / 2 - 1;
        this.pk = n3 - 15 + this.pi - this.ag.length * 12 - 10;
        this.pl = this.ph + 2;
        this.pm = (this.ag.length + 1) * 12 + 1;
        while (this.pl % 10 != 0) {
            ++this.pl;
        }
        while (this.pm % 10 != 0) {
            ++this.pm;
        }
        if (n2 >= 0 && n2 <= 24) {
            this.pj = this.pj + this.pl / 2 + 30;
        }
        if (n2 <= ba.pK * 24 && n2 >= ba.pK * 24 - 24) {
            this.pj -= this.pl / 2 + 6;
        }
        while (this.pj <= 30) {
            this.pj += 2;
        }
        while (this.pj + this.pl >= ba.pK * 24 - 30) {
            this.pj -= 2;
        }
    }

    public final void a(String[] stringArray, int n2, int n3) {
        this.ph = 0;
        int n4 = 0;
        while (n4 < stringArray.length) {
            if (this.ph < bP.f.b(stringArray[n4])) {
                this.ph = bP.f.b(stringArray[n4]);
            }
            ++n4;
        }
        this.ph += 20;
        this.ag = stringArray;
        this.pi = 7;
        this.pj = n2 - this.ph / 2 - 1;
        this.pk = n3 - 15 + this.pi - this.ag.length * 12 - 10;
        this.pl = this.ph + 2;
        this.pm = (this.ag.length + 1) * 12 + 1;
        while (this.pl % 10 != 0) {
            ++this.pl;
        }
        while (this.pm % 10 != 0) {
            ++this.pm;
        }
        if (n2 >= 0 && n2 <= 24) {
            this.pj = this.pj + this.pl / 2 + 30;
        }
        if (n2 <= ba.pK * 24 && n2 >= ba.pK * 24 - 24) {
            this.pj -= this.pl / 2 + 6;
        }
        while (this.pj <= 30) {
            this.pj += 2;
        }
        while (this.pj + this.pl >= ba.pK * 24 - 30) {
            this.pj -= 2;
        }
    }

    public static void a(at_0 at_02) {
        ai.b(at_02);
    }

    public static void a(q_0 q_02, int n2, int n3, int n4, int n5, int n6, boolean bl2) {
        if (!bl2) {
            q_02.p(0);
            q_02.e(n2 + 6, n3, n4 - 14 + 1, n5);
            q_02.e(n2, n3 + 6, n4, n5 - 12 + 1);
            q_02.p(n6);
            q_02.e(n2 + 6, n3 + 1, n4 - 12, n5 - 2);
            q_02.e(n2 + 1, n3 + 6, n4 - 2, n5 - 12);
            q_02.a(bE, 0, 0, 7, 6, 0, n2, n3, 0);
            q_02.a(bE, 0, 0, 7, 6, 2, n2 + n4 - 7, n3, 0);
            q_02.a(bE, 0, 0, 7, 6, 6, n2, n3 + n5 - 7, 0);
            q_02.a(bE, 0, 0, 7, 6, 3, n2 + n4 - 7, n3 + n5 - 6, 0);
        } else {
            Image image = n6 == 1 ? bH : bG;
            q_02.a(image, 0, 0, 10, 10, 0, n2, n3, 0);
            q_02.a(image, 0, 20, 10, 10, 0, n2 + n4 - 10, n3, 0);
            q_02.a(image, 0, 50, 10, 10, 0, n2, n3 + n5 - 10, 0);
            q_02.a(image, 0, 70, 10, 10, 0, n2 + n4 - 10, n3 + n5 - 10, 0);
            int n7 = (n4 - 20) % 10 == 0 ? (n4 - 20) / 10 : (n4 - 20) / 10 + 1;
            int n8 = (n5 - 20) % 10 == 0 ? (n5 - 20) / 10 : (n5 - 20) / 10 + 1;
            int n9 = 0;
            while (n9 < n7) {
                q_02.a(image, 0, 10, 10, 10, 0, n2 + 10 + n9 * 10, n3, 0);
                ++n9;
            }
            n9 = 0;
            while (n9 < n8) {
                q_02.a(image, 0, 30, 10, 10, 0, n2, n3 + 10 + n9 * 10, 0);
                ++n9;
            }
            n9 = 0;
            while (n9 < n7) {
                q_02.a(image, 0, 60, 10, 10, 0, n2 + 10 + n9 * 10, n3 + n5 - 10, 0);
                ++n9;
            }
            n9 = 0;
            while (n9 < n8) {
                q_02.a(image, 0, 40, 10, 10, 0, n2 + n4 - 10, n3 + 10 + n9 * 10, 0);
                ++n9;
            }
            q_02.p(n6 == 1 ? 12052656 : 16770503);
            q_02.e(n2 + 10, n3 + 10, n4 - 20, n5 - 20);
        }
    }

    public final void C(int n2) {
        this.po = 10;
    }

    public static void az(q_0 q_02) {
        int n2 = 0;
        while (n2 < ai.size()) {
            at_0 at_02 = (at_0)ai.elementAt(n2);
            q_0 q_03 = q_02;
            at_0 at_03 = at_02;
            if (at_02.eS && at_03.ag != null && d_0.var_a_d_0_b == null && !at_03.eT) {
                int n3;
                int n4;
                if (af.jK == 1) {
                    n4 = at_03.pj;
                    n3 = at_03.pk - ai_0.ko;
                    q_02.f(n4, n3, at_03.pl, at_03.pm);
                    q_02.a(bF, n4, n3, 0);
                    if (at_03.pl > 70) {
                        q_02.a(bF, n4 + 70, n3, 0);
                    }
                    if (at_03.pm > 30) {
                        q_02.a(bF, n4, n3 + 30, 0);
                        if (at_03.pl > 70) {
                            q_02.a(bF, n4 + 70, n3 + 30, 0);
                        }
                    }
                    q_02.f(am.kZ, am.la, ai_0.jZ, ai_0.ka);
                } else {
                    n4 = at_03.pk - ai_0.ko;
                    n3 = at_03.po != 0 ? 1 : 0;
                    int n5 = at_03.pm;
                    int n6 = at_03.pl;
                    int n7 = n4;
                    int n8 = at_03.pj;
                    if (n3 != 0) {
                        q_02.a(n8, n7, n6, n5, 0xFFFFFF);
                    } else {
                        q_02.a(n8, n7, n6, n5, 0);
                    }
                }
                n4 = 0;
                while (n4 < at_03.ag.length) {
                    (at_03.po == 0 ? bP.c : bP.g).a(q_03, at_03.ag[n4], at_03.pj + at_03.pl / 2, at_03.pk + (at_03.pm / 2 - at_03.ag.length * 12 / 2) + n4 * 12 - ai_0.ko, 2);
                    ++n4;
                }
            }
            ++n2;
        }
    }

    public static void dB() {
        int n2 = 0;
        while (n2 < ai.size()) {
            at_0 at_02 = (at_0)ai.elementAt(n2);
            if (c_0.a_c_0_a().var_a_q_a != null && c_0.a_c_0_a().var_a_q_a.u == 0) {
                at_02.eT = at_02.pj + at_02.pl < am.kZ || at_02.pj > ai_0.jZ + am.kZ || at_02.pk + at_02.pm < am.la || at_02.pk > ai_0.ka + am.la;
            }
            if (c_0.a_c_0_a().var_a_q_a == null || c_0.a_c_0_a().var_a_q_a != null && c_0.a_c_0_a().var_a_q_a.u != 0) {
                at_02.eT = at_02.pj + at_02.pl / 2 < c_0.a_c_0_a().var_int_p - 100 || at_02.pj + at_02.pl / 2 > c_0.a_c_0_a().var_int_p + 100 || at_02.pk + at_02.pm < am.la || at_02.pk > ai_0.ka + am.la;
            }
            if (at_02.po > 0) {
                --at_02.po;
                if (at_02.po == 0 && at_02.V != null) {
                    at_02.V.eY();
                }
            }
            if (at_02.eR) {
                if (c_0.a_c_0_a().var_a_q_a != null) {
                    if (c_0.a_c_0_a().var_a_q_a.u == 0) {
                        if (c_0.a_c_0_a().var_a_q_a.dr == 0) {
                            at_02.eS = false;
                        }
                        if (c_0.a_c_0_a().var_a_q_a.dr == 1) {
                            at_02.eS = true;
                        }
                        if (c_0.a_c_0_a().var_a_q_a.dr > 1 && c_0.a_c_0_a().var_a_q_a.dr < 6) {
                            at_02.eS = false;
                        }
                    } else if (!at_02.eS) {
                        ++at_02.pn;
                        if (at_02.pn == 50) {
                            at_02.eS = true;
                        }
                    }
                } else if (!at_02.eS) {
                    as_0.eh = false;
                    ++at_02.pn;
                    if (at_02.pn == 50) {
                        at_02.eS = true;
                        as_0.eh = true;
                    }
                }
            }
            ++n2;
        }
    }
}

