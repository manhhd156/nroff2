/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.D;
import a.af;
import a.ai_0;
import a.am;
import a.at_0;
import a.bP;
import a.c_0;
import a.l_0;
import a.q_0;
import javax.microedition.lcdui.Image;

public final class V {
    private static Image Y = af.b("/mainImage/myTexture2dmobCapcha.png");
    private static int gr;
    private static int gs;
    private static int gt;
    private static int gu;
    private static int gv;
    private static int gw;
    private static int gx;
    private static int gy;
    public static boolean bl;
    private static int gz;
    private static int gA;
    private static int gB;
    private static int gC;
    public static boolean bm;

    static {
        gz = 0;
    }

    public static void e(q_0 q_02, int n2, int n3) {
        if (!bm) {
            if (ai_0.jW % 3 == 0) {
                if (c_0.a_c_0_a().var_int_x == 1) {
                    gv = n2 - 20 - am.kZ;
                }
                if (c_0.a_c_0_a().var_int_x == -1) {
                    gv = n2 + 20 - am.kZ;
                }
            }
            gr = c_0.a_c_0_a().var_int_q - 40 - am.la;
        } else {
            if (++gz == 5) {
                bm = false;
                gz = 0;
            }
            gv = n2 - am.kZ;
            gr = n3 - am.la;
        }
        gC = gw > n2 - am.kZ ? -1 : 1;
        q_02.a(am.var_javax_microedition_lcdui_Image_br, gw, gs - 40, 3);
        at_0.a(q_02, gw - 25, gs - 70, 50, 20, 0xFFFFFF, false);
        int n4 = gs - 65;
        bP.f.a(q_02, am.a_am_a().var_java_lang_String_ad, gw, n4, 2);
        if (bl) {
            bl = false;
            l_0.b(new D(18, gw + am.kZ, gs + am.la, 2, 10, -1));
            am.a_am_a().f = null;
            gv = -am.kZ;
            gr = -am.la;
        }
        q_02.a(Y, 0, gB * 40, 40, 40, gC == 1 ? 0 : 2, gw, gs + 3 + (ai_0.jW % 10 > 5 ? 1 : 0), 3);
        if (gs != gr) {
            gu = gr - gs << 2;
            gs += (gt += gu) >> 4;
            gt &= 0xF;
        }
        if (gw != gv) {
            gy = gv - gw << 2;
            gw += (gx += gy) >> 4;
            gx &= 0xF;
        }
        if (++gA == 5) {
            gA = 0;
            if (++gB > 2) {
                gB = 0;
            }
        }
    }
}

