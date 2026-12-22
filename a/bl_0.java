/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.aA;
import a.aE;
import a.aG;
import a.aZ;
import a.af;
import a.ai_0;
import a.am;
import a.bP;
import a.bk_0;
import a.q_0;
import javax.microedition.lcdui.Image;

/*
 * Renamed from a.bL
 */
public final class bl_0 {
    public boolean fZ = false;
    public String hG;
    public String[] ar;
    public aE var_a_aE_a;
    public int tG;
    public boolean ga = true;
    public Image ca;
    public Image cb;
    public Image cc;
    public int tH = 0;
    public int tI = 0;
    public int tJ = aG.nW;
    public int tK = aG.nX;
    public boolean gb = false;
    public Object var_java_lang_Object_a;
    public String hH = "";
    private static Image cd = af.b("/mainImage/btn0left.png");
    private static Image ce = af.b("/mainImage/btn0mid.png");
    private static Image cf = af.b("/mainImage/btn0right.png");
    private static Image cg = af.b("/mainImage/btn1left.png");
    private static Image ch = af.b("/mainImage/btn1mid.png");
    private static Image ci = af.b("/mainImage/btn1right.png");
    public boolean gc;
    public boolean gd;

    public bl_0(String string, aE aE2, int n2, Object object, int n3, int n4) {
        this.hG = string;
        this.tG = n2;
        this.var_a_aE_a = aE2;
        this.var_java_lang_Object_a = null;
        this.tH = n3;
        this.tI = n4;
    }

    public bl_0(String string, aE aE2, int n2, Object object) {
        this.hG = string;
        this.tG = n2;
        this.var_a_aE_a = aE2;
        this.var_java_lang_Object_a = object;
    }

    public bl_0(String string, int n2, Object object) {
        this.hG = string;
        this.tG = n2;
        this.var_java_lang_Object_a = object;
    }

    public bl_0(String string, int n2) {
        this.hG = string;
        this.tG = n2;
    }

    public bl_0(String string, int n2, int n3, int n4) {
        this.hG = string;
        this.tG = 0;
        this.tH = n3;
        this.tI = n4;
    }

    public final void eY() {
        ai_0.cD();
        if (this.ga && (this.hG != null && !this.hG.equals("") && !this.hG.equals(aA.dx) || this.ca != null)) {
            aZ.a();
        }
        if (this.tG > 0) {
            if (this.var_a_aE_a != null) {
                this.var_a_aE_a.a(this.tG, this.var_java_lang_Object_a);
                return;
            }
            am.a_am_a().b(this.tG, this.var_java_lang_Object_a);
        }
    }

    public final void eZ() {
        this.tJ = 160;
    }

    public final void aL(q_0 q_02) {
        if (this.ca != null) {
            q_02.a(this.ca, this.tH, this.tI, 0);
            if (this.gb) {
                if (this.cb == null) {
                    if (this.gc) {
                        q_02.a(bk_0.bS, this.tH + 8, this.tI + 8, 3);
                    } else {
                        q_02.a(bk_0.bS, this.tH - (this.ca.equals(am.aH) ? 10 : 0), this.tI, 0);
                    }
                } else {
                    q_02.a(this.cb, this.tH, this.tI, 0);
                }
            }
            if (this.hG != "" && this.hG != null) {
                if (!this.gb) {
                    bP.f.a(q_02, this.hG, this.tH + q_0.a(this.ca) / 2, this.tI + q_0.b(this.ca) / 2 - 5, 2);
                    return;
                }
                bP.g.a(q_02, this.hG, this.tH + q_0.a(this.ca) / 2, this.tI + q_0.b(this.ca) / 2 - 5, 2);
            }
        } else {
            if (this.hG != "") {
                if (!this.gb) {
                    bl_0.a(cd, ce, cf, this.tH, this.tI, this.tJ, q_02);
                } else {
                    bl_0.a(cg, ch, ci, this.tH, this.tI, this.tJ, q_02);
                }
            }
            int n2 = 0;
            int n3 = this.tH + this.tJ / 2;
            if (this.cc != null) {
                n2 = this.cc.getWidth();
                n3 = this.tH + n2;
                if (!this.gb) {
                    q_02.a(this.cc, this.tH, this.tI, 0);
                } else {
                    q_02.a(this.cc, this.tH, this.tI + 1, 0);
                }
            }
            if (!this.gb) {
                bP.f.a(q_02, this.hG, n3, this.tI + 7, n2 == 0 ? 2 : 0);
            } else {
                bP.g.a(q_02, this.hG, n3, this.tI + 7, n2 == 0 ? 2 : 0);
            }
        }
    }

    private static void a(Image image, Image image2, Image image3, int n2, int n3, int n4, q_0 q_02) {
        int n5 = 10;
        while (n5 <= n4 - 20) {
            q_02.a(image2, n2 + n5, n3, 0);
            n5 += 10;
        }
        n5 = n4 % 10;
        if (n5 > 0) {
            q_02.a(image2, 0, 0, n5, 24, 0, n2 + n4 - 10 - n5, n3, 0);
        }
        q_02.a(image, n2, n3, 0);
        q_02.a(image3, n2 + n4 - 10, n3, 0);
    }

    public final boolean Z() {
        this.gb = false;
        if (ai_0.a(this.tH, this.tI, this.tJ, this.tK)) {
            if (ai_0.cm) {
                this.gb = true;
            }
            if (ai_0.co) {
                return true;
            }
        }
        return false;
    }

    public final boolean e(int n2, int n3) {
        this.gb = false;
        if (ai_0.a(this.tH, this.tI - n3, this.tJ, this.tK)) {
            if (ai_0.cm) {
                this.gb = true;
            }
            if (ai_0.co) {
                return true;
            }
        }
        return false;
    }
}

