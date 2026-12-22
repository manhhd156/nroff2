/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.aG;
import a.af;
import a.ai_0;
import a.am;
import a.bP;
import a.bl_0;
import a.bp_0;
import a.q_0;
import javax.microedition.lcdui.Image;

/*
 * Renamed from a.bD
 */
public final class bd_0 {
    private static int tf = 15787715;
    private static Image[] m = new Image[6];
    public static int tg;
    private static int th;

    static {
        int n2 = 0;
        while (n2 < m.length) {
            bd_0.m[n2] = af.b("/mainImage/myTexture2dgoc" + (n2 + 1) + ".png");
            ++n2;
        }
        tg = 24;
        th = 0;
        af.b("/mainImage/myTexture2dcheck.png");
    }

    public bd_0() {
        int[] nArray = new int[]{15970400, -844109861, 0x225544, 16374659, 15906669, 12931125, 3108954};
    }

    public static void a(q_0 q_02, bl_0 bl_02, bl_0 bl_03, bl_0 bl_04) {
        bP bP2 = bP.f;
        if (bl_02 != null && (th = bP2.b(bl_02.hG)) > 0) {
            if (bl_02.tH >= 0 && bl_02.tI > 0) {
                bl_02.aL(q_02);
            } else {
                q_02.a(aG.nY == 0 ? am.var_javax_microedition_lcdui_Image_aX : am.var_javax_microedition_lcdui_Image_aW, 1, ai_0.ka - aG.nX - 1, 0);
                bP2.a(q_02, bl_02.hG, 35, ai_0.ka - aG.nX + 3 + 3, 2);
            }
        }
        if (bl_03 != null && (th = bP2.b(bl_03.hG)) > 0) {
            if (bl_03.tH > 0 && bl_03.tI > 0) {
                bl_03.aL(q_02);
            } else {
                q_02.a(aG.nY == 1 ? am.var_javax_microedition_lcdui_Image_aX : am.var_javax_microedition_lcdui_Image_aW, ai_0.kb - 35, ai_0.ka - aG.nX - 1, 0);
                bP2.a(q_02, bl_03.hG, ai_0.kb, ai_0.ka - aG.nX + 3 + 3, 2);
            }
        }
        if (bl_04 != null && (th = bP2.b(bl_04.hG)) > 0) {
            if (bl_04.tH > 0 && bl_04.tI > 0) {
                bl_04.aL(q_02);
                return;
            }
            q_02.a(aG.nY == 2 ? am.var_javax_microedition_lcdui_Image_aX : am.var_javax_microedition_lcdui_Image_aW, ai_0.jZ - 71, ai_0.ka - aG.nX - 1, 0);
            bP2.a(q_02, bl_04.hG, ai_0.jZ - 35, ai_0.ka - aG.nX + 3 + 3, 2);
        }
    }

    public final void a(q_0 q_02, int n2, int n3, int n4, int n5, String[] stringArray) {
        bd_0.b(n2, n3, n4, 69, q_02);
        n3 = n3 + 20 - bP.t.z();
        n5 = 0;
        int n6 = n3;
        while (n5 < stringArray.length) {
            bP.t.a(q_02, stringArray[n5], n2 + n4 / 2, n6, 2);
            ++n5;
            n6 += bP.t.z();
        }
    }

    public static void a(int n2, int n3, int n4, int n5, q_0 q_02) {
        q_02.p(9340251);
        q_02.d(n2 + 18, n3, (n4 - 36) / 2 - 32, n5);
        q_02.d(n2 + 18 + (n4 - 36) / 2 + 32, n3, (n4 - 36) / 2 - 22, n5);
        q_02.d(n2, n3 + 8, n4, n5 - 17);
        q_02.p(tf);
        q_02.e(n2 + 18, n3 + 3, (n4 - 36) / 2 - 32, n5 - 4);
        q_02.e(n2 + 18 + (n4 - 36) / 2 + 31, n3 + 3, (n4 - 38) / 2 - 22, n5 - 4);
        q_02.e(n2 + 1, n3 + 6, n4 - 1, n5 - 11);
        q_02.p(14667919);
        q_02.e(n2 + 18, n3 + 1, (n4 - 36) / 2 - 32, 2);
        q_02.e(n2 + 18 + (n4 - 36) / 2 + 32, n3 + 1, (n4 - 36) / 2 - 12, 2);
        q_02.e(n2 + 18, n3 + n5 - 2, (n4 - 36) / 2 - 31, 2);
        q_02.e(n2 + 18 + (n4 - 36) / 2 + 32, n3 + n5 - 2, (n4 - 36) / 2 - 31, 2);
        q_02.e(n2 + 1, n3 + 11, 2, n5 - 18);
        q_02.e(n2 + n4 - 2, n3 + 11, 2, n5 - 18);
        q_02.a(m[0], n2 - 3, n3 - 2, 20);
        q_02.a(m[2], n2 + n4 + 3, n3 - 2, bp_0.sa);
        q_02.a(m[1], n2 - 3, n3 + n5 + 3, bp_0.sc);
        q_02.a(m[3], n2 + n4 + 4, n3 + n5 + 2, bp_0.sd);
        q_02.a(m[4], n2 + n4 / 2, n3, bp_0.rZ);
        q_02.a(m[5], n2 + n4 / 2, n3 + n5 + 1, bp_0.sb);
    }

    public static void b(int n2, int n3, int n4, int n5, q_0 q_02) {
        q_02.p(13524492);
        q_02.d(n2 + 6, n3, n4 - 12, n5);
        q_02.d(n2, n3 + 6, n4, n5 - 12);
        q_02.d(n2 + 7, n3 + 1, n4 - 14, n5 - 2);
        q_02.d(n2 + 1, n3 + 7, n4 - 2, n5 - 14);
        q_02.p(14338484);
        q_02.e(n2 + 8, n3 + 2, n4 - 16, n5 - 3);
        q_02.e(n2 + 2, n3 + 8, n4 - 3, n5 - 14);
        q_02.a(ai_0.var_javax_microedition_lcdui_Image_arr_f[2], n2, n3, 20);
        q_02.a(ai_0.var_javax_microedition_lcdui_Image_arr_f[2], 0, 0, 16, 16, 2, n2 + n4 + 1, n3, bp_0.sa);
        q_02.a(ai_0.var_javax_microedition_lcdui_Image_arr_f[2], 0, 0, 16, 16, 1, n2, n3 + n5 + 1, bp_0.sc);
        q_02.a(ai_0.var_javax_microedition_lcdui_Image_arr_f[2], 0, 0, 16, 16, 3, n2 + n4 + 1, n3 + n5 + 1, bp_0.sd);
    }

    public static void c(int n2, int n3, int n4, int n5, q_0 q_02) {
        q_02.p(0x664400);
        q_02.e(n2, n3, n4, n5);
        q_02.p(14338484);
        q_02.e(n2 + 1, n3 + 1, n4 - 2, n5 - 2);
    }
}

