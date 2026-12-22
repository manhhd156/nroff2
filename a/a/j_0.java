/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.O;
import a.a.H;
import a.a.I;
import a.a.e_0;
import a.a.r_0;
import a.a.v_0;
import a.a.w_0;
import a.a.x;
import a.a.y;
import a.aE;
import a.af;
import a.ai_0;
import a.am;
import a.av_0;
import a.bK;
import a.bW;
import a.bl_0;
import a.c_0;
import a.g_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.BadgeSystem;
import patch.BookCraftOpenGuard;
import patch.BookModeBridge;
import patch.BookSystem;
import patch.DestroyCrystalOptionFix;
import patch.EquipmentConvert;
import patch.GreenDragonSlot;
import patch.ModeState;
import patch.ModernGearUpgradeFix;
import patch.RC;
import patch.SafeUpgrade;
import patch.ServerGameClock;

/*
 * Renamed from a.a.j
 */
public final class j_0
implements aE {
    public static final int wr = 500;
    public static final int ws = 501;
    public static final int wt = 510;
    public static final int wu = 512;
    public static final int wv = 513;
    public static final int ww = 590;
    private static final j_0 var_a_a_j_0_a;
    private static int wx;
    private static int[] cA;
    private static w_0[] var_a_a_w_0_arr_a;
    private static boolean gw;
    private static boolean gx;
    private static long bl;
    private static int wp;
    private static final int wy = 1;
    private static final int wz = 2;
    private static final int wA = 10;
    private static final int wB = 11;
    private static int[] cB;
    private static int[] cC;

    static {
        var_a_a_j_0_a = new j_0();
        cA = new int[0];
        var_a_a_w_0_arr_a = new w_0[0];
        wp = 1821285621;
        cB = new int[]{3, 7, 11, 17, 23, 35, 50, 70};
        cC = new int[]{10000, 70000, 300000, 1500000, 7000000, 23000000, 100000000, 250000000};
    }

    private j_0() {
    }

    public static void ap$legacy(int n2) {
        if (n2 == 591) {
            O o = new O("Chuy\u1ec3n ho\u00e1 trang b\u1ecb");
            o.b(new bl_0("Chuy\u1ec3n ho\u00e1\nV\u00e0ng", var_a_a_j_0_a, 12, null));
            o.b(new bl_0("Chuy\u1ec3n ho\u00e1\nNg\u1ecdc", var_a_a_j_0_a, 13, null));
            ai_0.var_a_aD_a.a(o);
            return;
        }
        if (EquipmentConvert.onOpenMode(n2)) {
            return;
        }
        ModeState.set(n2);
        RC.syncRecycleCombineMode(n2);
        BookCraftOpenGuard.safeInit();
        if (gw) {
            e_0.B("H\u00e3y ch\u1edd ho\u00e0n t\u1ea5t c\u01b0\u1eddng ho\u00e1");
            return;
        }
        if (n2 == 590) {
            O o = new O("offline combine mode");
            o.b(new bl_0("\u00c9p sao\ntrang b\u1ecb", var_a_a_j_0_a, 10, null));
            o.b(new bl_0("Pha l\u00ea h\u00f3a\ntrang b\u1ecb", var_a_a_j_0_a, 11, null));
            ai_0.var_a_aD_a.a(o);
            return;
        }
        wx = n2;
        cA = new int[0];
        var_a_a_w_0_arr_a = new w_0[0];
        j_0.a(0, j_0.g(wx), j_0.h(wx));
    }

    public static boolean h(byte[] byArray) {
        y.fI();
        if (gw) {
            return true;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            dataInputStream.readUnsignedByte();
            int n2 = dataInputStream.readUnsignedByte();
            int[] nArray = new int[n2];
            int n3 = 0;
            while (n3 < n2) {
                nArray[n3] = dataInputStream.readUnsignedByte();
                ++n3;
            }
            j_0.b(nArray);
        }
        catch (Exception exception) {
            e_0.B("D\u1eef li\u1ec7u gh\u00e9p \u0111\u1ed3 kh\u00f4ng h\u1ee3p l\u1ec7");
        }
        return true;
    }

    public void a$legacy(int n2, Object object) {
        if (n2 == 12) {
            j_0.ap(994);
            return;
        }
        if (n2 == 13) {
            j_0.ap(995);
            return;
        }
        if (n2 == 2 && RC.isRecycleCombineMode()) {
            ai_0.var_a_ak_0_a = null;
            cA = new int[0];
            var_a_a_w_0_arr_a = new w_0[0];
            RC.syncRecycleCombineMode(-1);
            am.a_am_a().al();
            return;
        }
        if (n2 == 10) {
            j_0.ap(500);
            return;
        }
        if (n2 == 11) {
            j_0.ap(501);
            return;
        }
        if (n2 == 2) {
            ai_0.var_a_ak_0_a = null;
            return;
        }
        if (n2 == 1) {
            ai_0.var_a_ak_0_a = null;
            j_0.fy();
        }
    }

    private static void b(int[] nArray) {
        if (RC.isCapsuleCombineMode()) {
            RC.confirmCapsuleFromCombine(nArray);
            return;
        }
        if (BookModeBridge.isCraftMode(wx)) {
            H h = r_0.a().var_a_a_H_b;
            if (h == null) {
                return;
            }
            String string = BookModeBridge.validate(h, nArray);
            if (string != null) {
                j_0.showCenteredCraftError(string);
                return;
            }
            cA = nArray;
            String string2 = BookModeBridge.confirmText(h, nArray);
            ai_0.b(string2, new bl_0("X\u00e1c nh\u1eadn", var_a_a_j_0_a, 1, null), new bl_0("\u0110\u00f3ng", var_a_a_j_0_a, 2, null));
            return;
        }
        if (RC.isRecycleCombineMode()) {
            H h = r_0.a().var_a_a_H_b;
            if (h == null) {
                return;
            }
            String string = j_0.java_lang_String_a(h, nArray);
            if (string != null) {
                e_0.B(string);
                return;
            }
            cA = nArray;
            var_a_a_w_0_arr_a = new w_0[nArray.length];
            int n2 = 0;
            while (n2 < nArray.length) {
                j_0.var_a_a_w_0_arr_a[n2] = j_0.a_a_w_0_a(h, nArray[n2]);
                ++n2;
            }
            String string3 = j_0.java_lang_String_b(h, nArray);
            ai_0.b(string3, new bl_0("Ph\u00e2n r\u00e3", var_a_a_j_0_a, 1, null), new bl_0("H\u1ee7y", var_a_a_j_0_a, 2, null));
            return;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        String string = j_0.java_lang_String_a(h, nArray);
        if (string != null) {
            e_0.B(string);
            return;
        }
        cA = nArray;
        var_a_a_w_0_arr_a = new w_0[nArray.length];
        int n3 = 0;
        while (n3 < nArray.length) {
            j_0.var_a_a_w_0_arr_a[n3] = j_0.a_a_w_0_a(h, nArray[n3]);
            ++n3;
        }
        String string4 = j_0.java_lang_String_b(h, nArray);
        ai_0.b(string4, new bl_0(EquipmentConvert.actionLabel(), var_a_a_j_0_a, 1, null), new bl_0("T\u1eeb ch\u1ed1i", var_a_a_j_0_a, 2, null));
    }

    private static void fy() {
        if (EquipmentConvert.isActive()) {
            EquipmentConvert.executeHook(r_0.a().var_a_a_H_b, cA);
            return;
        }
        if (BookModeBridge.isCraftMode(wx)) {
            BookModeBridge.execute(r_0.a().var_a_a_H_b, cA);
            return;
        }
        if (RC.isRecycleCombineMode()) {
            H h = r_0.a().var_a_a_H_b;
            if (h == null) {
                return;
            }
            String string = j_0.java_lang_String_a(h, cA);
            if (string != null) {
                e_0.B(string);
                return;
            }
            if (RC.decomposeFromCombine(cA[0])) {
                cA = new int[0];
                var_a_a_w_0_arr_a = new w_0[0];
            }
            return;
        }
        if (gw) {
            return;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        String string = j_0.java_lang_String_a(h, cA);
        if (string != null) {
            e_0.B(string);
            return;
        }
        boolean bl2 = false;
        if (wx == 510) {
            bl2 = j_0.boolean_a(h, cA);
        } else if (wx == 501) {
            bl2 = j_0.boolean_a(h, cA[0]);
        } else if (wx == 500) {
            bl2 = j_0.boolean_b(h, cA);
        } else if (wx == 512) {
            bl2 = j_0.c(h, cA);
        } else if (wx == 513) {
            bl2 = j_0.b(h, cA[0]);
        }
        j_0.o(bl2);
        gx = bl2;
        bl = ServerGameClock.nowMillis();
        gw = true;
        System.out.println(">>>> OFFLINE COMBINE: animation started success=" + bl2);
    }

    public static void d() {
        if (!gw) {
            return;
        }
        long l2 = ServerGameClock.nowMillis() - bl;
        if (l2 < 250L) {
            return;
        }
        if (ai_0.var_a_aa_0_a.var_byte_V != -1 && l2 < 15000L) {
            return;
        }
        gw = false;
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        v_0.n(h);
        x.p(h);
        I.C(h);
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_long_l = h.bS;
        c_02.var_java_lang_String_e = String.valueOf(h.bS);
        c_02.var_int_U = h.xv;
        c_02.var_java_lang_String_f = af.d(h.xv);
        r_0.a().fL();
        j_0.c(j_0.a(h));
        e_0.B(gx ? "Ch\u00fac m\u1eebng con nh\u00e9" : "L\u1ea7n n\u00e0y xui th\u00f4i, \u0111\u1eadp ti\u1ebfp \u0111i!");
        System.out.println(">>>> OFFLINE COMBINE: animation finalized success=" + gx);
    }

    private static String java_lang_String_a(H h, int[] nArray) {
        String string = GreenDragonSlot.validateStarSlotEnhancement(h, nArray);
        if (string != null) {
            return string;
        }
        if (EquipmentConvert.isActive()) {
            return EquipmentConvert.validateHook(h, nArray);
        }
        if (RC.isCapsuleCombineMode()) {
            return RC.validateCapsuleSelection(h, nArray);
        }
        if (BookModeBridge.isCraftMode(wx)) {
            return BookModeBridge.validate(h, nArray);
        }
        if (RC.isRecycleCombineMode()) {
            if (nArray.length != 1) {
                return "H\u00e3y ch\u1ecdn \u0111\u00fang 1 trang b\u1ecb K\u00edch Ho\u1ea1t \u0111\u1ec3 ph\u00e2n r\u00e3";
            }
            if (!RC.isActivationItem(j_0.a_a_w_0_a(h, nArray[0]))) {
                return "Ch\u1ec9 c\u00f3 th\u1ec3 ph\u00e2n r\u00e3 trang b\u1ecb c\u00f3 Set K\u00edch Ho\u1ea1t";
            }
            return null;
        }
        if (wx == 501) {
            if (nArray.length != 1) {
                return "H\u00e3y ch\u1ecdn 1 v\u1eadt ph\u1ea9m \u0111\u1ec3 pha l\u00ea h\u00f3a";
            }
            w_0 w_02 = j_0.a_a_w_0_a(h, nArray[0]);
            if (!j_0.boolean_a(w_02)) {
                return "V\u1eadt ph\u1ea9m n\u00e0y kh\u00f4ng th\u1ec3 \u0111\u1ee5c l\u1ed7";
            }
            int n2 = w_02.L(107);
            if (n2 >= 10) {
                return "V\u1eadt ph\u1ea9m \u0111\u00e3 \u0111\u1ea1t t\u1ed1i \u0111a sao pha l\u00ea";
            }
            int n3 = j_0.D(n2);
            int n4 = j_0.E(n2);
            if (h.bS < (long)n3) {
                return "Kh\u00f4ng \u0111\u1ee7 v\u00e0ng \u0111\u1ec3 th\u1ef1c hi\u1ec7n";
            }
            if (h.xv < n4) {
                return "Kh\u00f4ng \u0111\u1ee7 ng\u1ecdc \u0111\u1ec3 th\u1ef1c hi\u1ec7n";
            }
            return null;
        }
        if (wx == 500) {
            int n5;
            if (nArray.length != 2) {
                return "C\u1ea7n 1 trang b\u1ecb c\u00f3 l\u1ed7 sao pha l\u00ea v\u00e0 1 lo\u1ea1i \u0111\u00e1 pha l\u00ea \u0111\u1ec3 \u00e9p v\u00e0o";
            }
            w_0 w_03 = null;
            w_0 w_04 = null;
            int n6 = 0;
            while (n6 < nArray.length) {
                w_0 w_05 = j_0.a_a_w_0_a(h, nArray[n6]);
                if (j_0.boolean_a(w_05)) {
                    w_03 = w_05;
                } else if (j_0.boolean_b(w_05)) {
                    w_04 = w_05;
                }
                ++n6;
            }
            if (w_03 == null || w_04 == null) {
                return "C\u1ea7n 1 trang b\u1ecb c\u00f3 l\u1ed7 sao pha l\u00ea v\u00e0 1 lo\u1ea1i \u0111\u00e1 pha l\u00ea \u0111\u1ec3 \u00e9p v\u00e0o";
            }
            if (GreenDragonSlot.optionIdForCombine(w_04) < 0 || GreenDragonSlot.previewValueForCombine(w_04) <= 0) {
                return "Sao pha l\u00ea kh\u00f4ng c\u00f3 ch\u1ec9 s\u1ed1 h\u1ee3p l\u1ec7";
            }
            n6 = w_03.L(102);
            if (n6 >= (n5 = w_03.L(107))) {
                return "Kh\u00f4ng th\u1ec3 \u00e9p sao cao h\u01a1n l\u1ed7";
            }
            if (n5 > 10) {
                return "L\u1ed7 sao t\u1ed1i \u0111a l\u00e0 10";
            }
            if (h.xv < j_0.G(n6)) {
                return "Kh\u00f4ng \u0111\u1ee7 ng\u1ecdc \u0111\u1ec3 th\u1ef1c hi\u1ec7n";
            }
            return null;
        }
        if (wx == 510) {
            int n7;
            if (nArray.length < 2 || nArray.length > 3) {
                return "H\u00e3y ch\u1ecdn 1 trang b\u1ecb, 1 lo\u1ea1i \u0111\u00e1 n\u00e2ng c\u1ea5p v\u00e0 c\u00f3 th\u1ec3 th\u00eam \u0110\u00e1 b\u1ea3o v\u1ec7";
            }
            w_0 w_06 = null;
            w_0 w_07 = null;
            w_0 w_08 = null;
            int n8 = 0;
            while (n8 < nArray.length) {
                w_0 w_09 = j_0.a_a_w_0_a(h, nArray[n8]);
                n7 = j_0.int_a(w_09);
                if (n7 >= 0 && n7 < 5) {
                    w_06 = w_09;
                } else if (w_09 != null && w_09.cG == 987) {
                    w_08 = w_09;
                } else if (n7 == 14) {
                    w_07 = w_09;
                }
                ++n8;
            }
            if (w_06 == null || w_07 == null || !j_0.b(w_06, w_07)) {
                return "H\u00e3y ch\u1ecdn 1 trang b\u1ecb, 1 lo\u1ea1i \u0111\u00e1 n\u00e2ng c\u1ea5p v\u00e0 c\u00f3 th\u1ec3 th\u00eam \u0110\u00e1 b\u1ea3o v\u1ec7";
            }
            if (nArray.length == 3 && w_08 == null) {
                return "Thi\u1ebfu \u0111\u00e1 b\u1ea3o v\u1ec7";
            }
            n8 = w_06.L(72);
            if (n8 >= 8) {
                return "Trang b\u1ecb c\u1ee7a ng\u01b0\u01a1i \u0111\u00e3 \u0111\u1ea1t c\u1ea5p t\u1ed1i \u0111a";
            }
            int n9 = j_0.A(n8);
            n7 = j_0.B(n8);
            if (w_07.xh < n9) {
                return "C\u00f2n thi\u1ebfu " + (n9 - w_07.xh) + " " + j_0.java_lang_String_a(w_07);
            }
            if (w_08 != null && w_08.xh < 1) {
                return "Thi\u1ebfu \u0111\u00e1 b\u1ea3o v\u1ec7";
            }
            if (h.bS < (long)n7) {
                return "Kh\u00f4ng \u0111\u1ee7 v\u00e0ng \u0111\u1ec3 th\u1ef1c hi\u1ec7n";
            }
            return null;
        }
        if (wx == 512) {
            w_0 w_010;
            if (nArray.length != 2) {
                return "C\u1ea7n \u0111\u1eb7t \u0111\u00fang 2 v\u1eadt ph\u1ea9m";
            }
            w_0 w_011 = j_0.a_a_w_0_a(h, nArray[0]);
            w_0 w_012 = j_0.a_a_w_0_a(h, nArray[1]);
            w_0 w_013 = w_011 != null && w_011.cG == 225 ? w_011 : w_012;
            w_0 w_014 = w_010 = w_011 != null && w_011.cG == 226 ? w_011 : w_012;
            if (w_013 == null || w_013.cG != 225 || w_010 == null || w_010.cG != 226) {
                return "Nguy\u00ean li\u1ec7u kh\u00f4ng h\u1ee3p l\u1ec7";
            }
            if (w_013.xh < 10 || w_010.xh < 1) {
                return "Kh\u00f4ng \u0111\u1ee7 nguy\u00ean li\u1ec7u \u0111\u1ec3 th\u1ef1c hi\u1ec7n";
            }
            if (h.bS < 10000000L) {
                return "Kh\u00f4ng \u0111\u1ee7 v\u00e0ng \u0111\u1ec3 th\u1ef1c hi\u1ec7n";
            }
            return null;
        }
        if (wx == 513) {
            if (nArray.length != 1) {
                return "C\u1ea7n 7 vi\u00ean ng\u1ecdc r\u1ed3ng 2 sao tr\u1edf l\u00ean";
            }
            w_0 w_015 = j_0.a_a_w_0_a(h, nArray[0]);
            if (w_015 == null || w_015.cG <= 14 || w_015.cG > 20 || w_015.xh < 7) {
                return "C\u1ea7n 7 vi\u00ean ng\u1ecdc r\u1ed3ng 2 sao tr\u1edf l\u00ean";
            }
            if (!j_0.a(h.e)) {
                return "H\u00e0nh trang c\u1ea7n \u00edt nh\u1ea5t 1 ch\u1ed7 tr\u1ed1ng";
            }
            return null;
        }
        return "Ch\u01b0a ch\u1ecdn ch\u1ee9c n\u0103ng n\u00e2ng c\u1ea5p";
    }

    private static String java_lang_String_b(H h, int[] nArray) {
        if (EquipmentConvert.isActive()) {
            return EquipmentConvert.confirmHook(h, nArray);
        }
        if (BookModeBridge.isCraftMode(wx)) {
            return BookModeBridge.confirmText(h, nArray);
        }
        if (RC.isRecycleCombineMode()) {
            w_0 w_02 = j_0.a_a_w_0_a(h, nArray[0]);
            return "Ph\u00e2n r\u00e3 " + RC.recycleItemName(w_02) + "?\nNh\u1eadn: 1 Kho\u00e1ng t\u00e1i ch\u1ebf.";
        }
        if (wx == 501) {
            w_0 w_03 = j_0.a_a_w_0_a(h, nArray[0]);
            int n2 = w_03.L(107);
            return String.valueOf(j_0.java_lang_String_a(w_03)) + "\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: " + j_0.F(n2) + "%\nC\u1ea7n " + j_0.D(n2) + " v\u00e0ng\nC\u1ea7n " + j_0.E(n2) + " ng\u1ecdc";
        }
        if (wx == 500) {
            w_0 w_04 = j_0.boolean_a(j_0.a_a_w_0_a(h, nArray[0])) ? j_0.a_a_w_0_a(h, nArray[0]) : j_0.a_a_w_0_a(h, nArray[1]);
            w_0 w_05 = j_0.boolean_b(j_0.a_a_w_0_a(h, nArray[0])) ? j_0.a_a_w_0_a(h, nArray[0]) : j_0.a_a_w_0_a(h, nArray[1]);
            int n3 = w_04.L(102);
            return String.valueOf(j_0.java_lang_String_a(w_04)) + "\n\u00c9p sao th\u1ee9 " + (n3 + 1) + "\n|7|" + j_0.java_lang_String_b(w_05) + "\n|1|C\u1ea7n " + j_0.G(n3) + " ng\u1ecdc";
        }
        if (wx == 512) {
            return "C\u1ea7n 10 M\u1ea3nh \u0111\u00e1 v\u1ee5n\nC\u1ea7n 1 B\u00ecnh n\u01b0\u1edbc ph\u00e9p\nC\u1ea7n 10.000.000 v\u00e0ng";
        }
        if (wx == 513) {
            w_0 w_06 = j_0.a_a_w_0_a(h, nArray[0]);
            return "Bi\u1ebfn 7 " + j_0.java_lang_String_a(w_06) + " th\u00e0nh\n1 vi\u00ean " + j_0.i(w_06.cG - 1);
        }
        w_0 w_07 = null;
        int n4 = 0;
        while (n4 < nArray.length) {
            if (j_0.int_a(j_0.a_a_w_0_a(h, nArray[n4])) >= 0 && j_0.int_a(j_0.a_a_w_0_a(h, nArray[n4])) < 5) {
                w_07 = j_0.a_a_w_0_a(h, nArray[n4]);
            }
            ++n4;
        }
        n4 = w_07.L(72);
        return "Hi\u1ec7n t\u1ea1i " + j_0.java_lang_String_a(w_07) + " (+" + n4 + ")\nSau khi n\u00e2ng c\u1ea5p (+" + (n4 + 1) + ")\n\u0110\u00e1 b\u1ea3o v\u1ec7 987: ch\u1ed1ng r\u1edbt c\u1ea5p \u1edf +2, +4, +6\nT\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: " + j_0.C(n4) + "%\nC\u1ea7n " + j_0.A(n4) + " \u0111\u00e1\nC\u1ea7n " + j_0.B(n4) + " v\u00e0ng";
    }

    private static boolean boolean_a(H h, int[] nArray) {
        int n2;
        w_0 w_02 = null;
        w_0 w_03 = null;
        w_0 w_04 = null;
        int n3 = 0;
        while (n3 < nArray.length) {
            w_0 w_05 = j_0.a_a_w_0_a(h, nArray[n3]);
            n2 = j_0.int_a(w_05);
            if (n2 >= 0 && n2 < 5) {
                w_02 = w_05;
            } else if (w_05.cG == 987) {
                w_04 = w_05;
            } else if (n2 == 14) {
                w_03 = w_05;
            }
            ++n3;
        }
        n3 = w_02.L(72);
        h.bS -= (long)j_0.B(n3);
        boolean bl2 = j_0.a(j_0.C(n3));
        n2 = j_0.int_b(w_02);
        int n4 = j_0.int_a(w_02, 27);
        if (n4 < 0) {
            n4 = j_0.int_a(w_02, 28);
        }
        n4 = ModernGearUpgradeFix.filterSecondary(w_02, n4, n2);
        if (bl2) {
            if (n2 >= 0) {
                int n5 = n2;
                w_02.cF[n5] = w_02.cF[n5] + j_0.y(w_02.cF[n2]);
            }
            if (n4 >= 0) {
                int n6 = n4;
                w_02.cF[n6] = w_02.cF[n6] + j_0.y(w_02.cF[n4]);
            }
            j_0.a(w_02, 72, n3 + 1);
        } else if ((n3 == 2 || n3 == 4 || n3 == 6) && w_04 == null) {
            if (n2 >= 0) {
                int n7 = n2;
                w_02.cF[n7] = w_02.cF[n7] - j_0.z(w_02.cF[n2]);
            }
            if (n4 >= 0) {
                int n8 = n4;
                w_02.cF[n8] = w_02.cF[n8] - j_0.z(w_02.cF[n4]);
            }
            j_0.a(w_02, 72, n3 - 1);
            j_0.a(w_02, 209, w_02.L(209) + 1);
        }
        j_0.void_a(w_03, j_0.A(n3));
        SafeUpgrade.consumeGuard(w_04, n3);
        BadgeSystem.onUpgradeResult(bl2, n3);
        return bl2;
    }

    private static boolean boolean_a(H h, int n2) {
        w_0 w_02 = j_0.a_a_w_0_a(h, n2);
        int n3 = w_02.L(107);
        h.bS -= (long)j_0.D(n3);
        h.xv -= j_0.E(n3);
        boolean bl2 = j_0.a(j_0.F(n3));
        if (bl2) {
            j_0.a(w_02, 107, n3 + 1);
        }
        return bl2;
    }

    private static boolean boolean_b(H h, int[] nArray) {
        int n2;
        w_0 w_02 = null;
        w_0 w_03 = null;
        int n3 = 0;
        while (n3 < nArray.length) {
            w_0 w_04 = j_0.a_a_w_0_a(h, nArray[n3]);
            if (j_0.boolean_a(w_04)) {
                w_02 = w_04;
            } else if (j_0.boolean_b(w_04)) {
                w_03 = w_04;
            }
            ++n3;
        }
        n3 = w_02.L(102);
        h.xv -= j_0.G(n3);
        int n4 = GreenDragonSlot.optionIdForCombine(w_03);
        if (!DestroyCrystalOptionFix.applyIfDestroy(w_02, n4, n2 = GreenDragonSlot.rollValueForCombine(w_03), n3 + 1)) {
            if (n3 + 1 == 8 || n3 + 1 >= 9) {
                w_02.v(n4, n2);
            } else {
                j_0.a(w_02, n4, w_02.L(n4) + n2);
            }
        }
        j_0.a(w_02, 102, n3 + 1);
        j_0.void_a(w_03, 1);
        return true;
    }

    private static boolean c(H h, int[] nArray) {
        w_0 w_02 = j_0.a_a_w_0_a(h, nArray[0]);
        w_0 w_03 = j_0.a_a_w_0_a(h, nArray[1]);
        w_0 w_04 = w_02.cG == 225 ? w_02 : w_03;
        w_0 w_05 = w_02.cG == 226 ? w_02 : w_03;
        h.bS -= 10000000L;
        j_0.void_a(w_04, 10);
        j_0.void_a(w_05, 1);
        j_0.a(h, 220 + j_0.w(5), 1);
        return true;
    }

    private static boolean b(H h, int n2) {
        w_0 w_02 = j_0.a_a_w_0_a(h, n2);
        int n3 = w_02.cG - 1;
        j_0.void_a(w_02, 7);
        j_0.a(h, n3, 1);
        return true;
    }

    private static void a(int n2, String string, String string2) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(n2);
            dataOutputStream.writeUTF(string);
            dataOutputStream.writeUTF(string2);
            dataOutputStream.flush();
            g_0.a().b(new av_0(-81, byteArrayOutputStream.toByteArray()));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static void o(boolean bl2) {
        try {
            g_0.a().b(new av_0(-81, new byte[]{(byte)(bl2 ? 2 : 3)}));
        }
        catch (Exception exception) {}
    }

    private static void c(int[] nArray) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeByte(nArray.length);
            int n2 = 0;
            while (n2 < nArray.length) {
                dataOutputStream.writeByte(nArray[n2]);
                ++n2;
            }
            dataOutputStream.flush();
            g_0.a().b(new av_0(-81, byteArrayOutputStream.toByteArray()));
        }
        catch (Exception exception) {}
    }

    private static int[] a(H h) {
        int n2 = 0;
        int n3 = cA.length < var_a_a_w_0_arr_a.length ? cA.length : var_a_a_w_0_arr_a.length;
        int n4 = 0;
        while (n4 < n3) {
            w_0 w_02 = j_0.a_a_w_0_a(h, cA[n4]);
            if (w_02 == var_a_a_w_0_arr_a[n4] && w_02 != null && !w_02.av()) {
                ++n2;
            }
            ++n4;
        }
        int[] nArray = new int[n2];
        int n5 = 0;
        int n6 = 0;
        while (n6 < n3) {
            w_0 w_03 = j_0.a_a_w_0_a(h, cA[n6]);
            if (w_03 == var_a_a_w_0_arr_a[n6] && w_03 != null && !w_03.av()) {
                nArray[n5++] = cA[n6];
            }
            ++n6;
        }
        return nArray;
    }

    private static String g(int n2) {
        String string = EquipmentConvert.guideFor(n2);
        if (string != null) {
            return string;
        }
        if (RC.isCapsuleCombineMode()) {
            return RC.capsuleGuide();
        }
        if (BookModeBridge.isCraftMode(n2)) {
            return BookModeBridge.guide();
        }
        if (RC.isRecycleCombineMode()) {
            return "Ch\u1ecdn 1 trang b\u1ecb K\u00edch Ho\u1ea1t trong h\u00e0nh trang\n\u0110\u1eb7t v\u00e0o \u00f4 t\u00e1i ch\u1ebf\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p' \u0111\u1ec3 x\u00e1c nh\u1eadn ph\u00e2n r\u00e3";
        }
        if (n2 == 500) {
            return "Ch\u1ecdn trang b\u1ecb c\u00f3 \u00f4 \u0111\u1eb7t sao pha l\u00ea\nCh\u1ecdn lo\u1ea1i sao pha l\u00ea\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
        }
        if (n2 == 501) {
            return "Ch\u1ecdn trang b\u1ecb\n(\u00c1o, qu\u1ea7n, g\u0103ng, gi\u00e0y ho\u1eb7c ra\u0111a)\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
        }
        if (n2 == 512) {
            return "Ch\u1ecdn 10 m\u1ea3nh \u0111\u00e1 v\u1ee5n\nCh\u1ecdn 1 b\u00ecnh n\u01b0\u1edbc ph\u00e9p\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
        }
        if (n2 == 513) {
            return "Ch\u1ecdn 7 vi\u00ean ng\u1ecdc c\u00f9ng sao\nSau \u0111\u00f3 ch\u1ecdn 'L\u00e0m ph\u00e9p'";
        }
        return "V\u00e0o h\u00e0nh trang\nCh\u1ecdn trang b\u1ecb\nCh\u1ecdn lo\u1ea1i \u0111\u00e1 \u0111\u1ec3 n\u00e2ng c\u1ea5p\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
    }

    private static String h(int n2) {
        String string = EquipmentConvert.introFor(n2);
        if (string != null) {
            return string;
        }
        if (RC.isCapsuleCombineMode()) {
            return RC.capsuleIntro();
        }
        if (BookModeBridge.isCraftMode(n2)) {
            return BookModeBridge.intro();
        }
        if (RC.isRecycleCombineMode()) {
            return "\u0110\u1eb7t trang b\u1ecb K\u00edch Ho\u1ea1t v\u00e0o \u0111\u00e2y\nTa s\u1ebd ph\u00e2n r\u00e3 n\u00f3 th\u00e0nh\n1 Kho\u00e1ng t\u00e1i ch\u1ebf";
        }
        if (n2 == 500) {
            return "Ta s\u1ebd ph\u00f9 ph\u00e9p\ncho trang b\u1ecb c\u1ee7a ng\u01b0\u01a1i\ntr\u1edf l\u00ean m\u1ea1nh m\u1ebd";
        }
        if (n2 == 501) {
            return "Ta s\u1ebd ph\u00f9 ph\u00e9p\ncho trang b\u1ecb c\u1ee7a ng\u01b0\u01a1i\ntr\u1edf th\u00e0nh trang b\u1ecb pha l\u00ea";
        }
        if (n2 == 512) {
            return "Ta s\u1ebd ph\u00f9 ph\u00e9p\ncho 10 m\u1ea3nh \u0111\u00e1 v\u1ee5n\ntr\u1edf th\u00e0nh 1 \u0111\u00e1 n\u00e2ng c\u1ea5p";
        }
        if (n2 == 513) {
            return "Ta s\u1ebd ph\u00f9 ph\u00e9p\ncho 7 vi\u00ean Ng\u1ecdc R\u1ed3ng\nth\u00e0nh 1 vi\u00ean c\u1ea5p cao";
        }
        return "Ta s\u1ebd ph\u00f9 ph\u00e9p cho trang b\u1ecb c\u1ee7a ng\u01b0\u01a1i tr\u1edf l\u00ean m\u1ea1nh m\u1ebd";
    }

    private static w_0 a_a_w_0_a(H h, int n2) {
        return n2 < 0 || n2 >= h.e.length ? null : h.e[n2];
    }

    private static int int_a(w_0 w_02) {
        if (w_02 == null || w_02.av()) {
            return -1;
        }
        bK bK2 = bW.a((short)w_02.cG);
        return bK2 == null ? -1 : (int)bK2.aK;
    }

    private static String java_lang_String_a(w_0 w_02) {
        bK bK2 = w_02 == null ? null : bW.a((short)w_02.cG);
        return bK2 == null ? "V\u1eadt ph\u1ea9m" : bK2.hE;
    }

    private static String i(int n2) {
        bK bK2 = bW.a((short)n2);
        return bK2 == null ? "V\u1eadt ph\u1ea9m" : bK2.hE;
    }

    private static boolean boolean_a(w_0 w_02) {
        int n2 = j_0.int_a(w_02);
        return n2 >= 0 && n2 < 5 || n2 == 32;
    }

    private static boolean boolean_b(w_0 w_02) {
        if (w_02 == null || w_02.av()) {
            return false;
        }
        if (w_02.cG >= 14 && w_02.cG <= 20) {
            return true;
        }
        return j_0.int_a(w_02) == 30;
    }

    private static boolean b(w_0 w_02, w_0 w_03) {
        int n2 = j_0.int_a(w_02);
        int n3 = w_03.cG;
        return n2 == 0 && n3 == 223 || n2 == 1 && n3 == 222 || n2 == 2 && n3 == 224 || n2 == 3 && n3 == 221 || n2 == 4 && n3 == 220;
    }

    private static int int_a(w_0 w_02, int n2) {
        w_02.fU();
        int n3 = 0;
        while (n3 < w_02.xk) {
            if (w_02.cE[n3] == n2) {
                return n3;
            }
            ++n3;
        }
        return -1;
    }

    private static int int_b(w_0 w_02) {
        int[] nArray = new int[7];
        nArray[0] = 47;
        nArray[1] = 6;
        nArray[3] = 7;
        nArray[4] = 14;
        nArray[5] = 22;
        nArray[6] = 23;
        int[] nArray2 = nArray;
        int n2 = 0;
        while (n2 < nArray2.length) {
            int n3 = j_0.int_a(w_02, nArray2[n2]);
            if (n3 >= 0) {
                return n3;
            }
            ++n2;
        }
        return -1;
    }

    private static void a(w_0 w_02, int n2, int n3) {
        int n4 = j_0.int_a(w_02, n2);
        if (n4 >= 0) {
            w_02.cF[n4] = n3;
        } else {
            w_02.v(n2, n3);
        }
        w_02.fU();
    }

    private static void void_a(w_0 w_02, int n2) {
        w_02.xh -= n2;
        if (w_02.xh <= 0) {
            w_02.clear();
        }
    }

    private static boolean a(w_0[] w_0Array) {
        int n2 = 0;
        while (n2 < w_0Array.length) {
            if (w_0Array[n2] == null || w_0Array[n2].av()) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    private static void a(H h, int n2, int n3) {
        w_0 w_02 = new w_0();
        w_02.cG = n2;
        w_02.xh = n3;
        int n4 = a.a.g_0.a(h.e, w_02);
        if (n4 < 0) {
            return;
        }
        if (h.e[n4] != null && !h.e[n4].av()) {
            h.e[n4].xh += n3;
        } else {
            h.e[n4] = w_02;
        }
    }

    private static int A(int n2) {
        return cB[n2];
    }

    private static int B(int n2) {
        return cC[n2] << 3;
    }

    private static int C(int n2) {
        int n3 = 90 - n2 * 40 / 6;
        return (n3 /= 3) < 16 ? 16 : n3;
    }

    private static int D(int n2) {
        switch (n2) {
            case 0: {
                return 1000000;
            }
            case 1: {
                return 5000000;
            }
            case 2: {
                return 10000000;
            }
            case 3: {
                return 25000000;
            }
            case 4: {
                return 50000000;
            }
            case 5: {
                return 100000000;
            }
            case 6: {
                return 250000000;
            }
            case 7: {
                return 500000000;
            }
            case 8: {
                return 1000000000;
            }
            case 9: {
                return 2000000000;
            }
        }
        return 0;
    }

    private static int E(int n2) {
        return n2 + 1;
    }

    private static int F(int n2) {
        int n3 = j_0.sr(n2);
        return n3 < 0 ? 0 : n3;
    }

    private static int G$slotLegacy(int n2) {
        switch (n2) {
            case 0: {
                return 1;
            }
            case 1: {
                return 2;
            }
            case 2: {
                return 5;
            }
            case 3: {
                return 10;
            }
            case 4: {
                return 25;
            }
            case 5: {
                return 50;
            }
            case 6: {
                return 100;
            }
            case 7: 
            case 8: {
                return 10;
            }
        }
        return 0;
    }

    public static int c(w_0 w_02) {
        if (w_02 == null) {
            return -1;
        }
        w_02.fU();
        if (j_0.int_a(w_02) == 30 && w_02.xk > 0 && w_02.cE[0] >= 0) {
            return w_02.cE[0];
        }
        int n2 = w_02.cG;
        if (n2 == 14) {
            return 108;
        }
        if (n2 == 15) {
            return 94;
        }
        if (n2 == 16) {
            return 50;
        }
        if (n2 == 17) {
            return 81;
        }
        if (n2 == 18) {
            return 80;
        }
        if (n2 == 19) {
            return 103;
        }
        if (n2 == 20) {
            return 77;
        }
        if (n2 == 441 || n2 == 1416 || n2 == 1426) {
            return 95;
        }
        if (n2 == 442 || n2 == 1417 || n2 == 1427) {
            return 96;
        }
        if (n2 == 443 || n2 == 1418 || n2 == 1428) {
            return 97;
        }
        if (n2 == 444 || n2 == 1419 || n2 == 1429) {
            return 98;
        }
        if (n2 == 445 || n2 == 1420 || n2 == 1430) {
            return 99;
        }
        if (n2 == 446 || n2 == 1421 || n2 == 1431) {
            return 100;
        }
        if (n2 == 447 || n2 == 1422 || n2 == 1432) {
            return 101;
        }
        if (n2 == 1433) {
            return 153;
        }
        if (n2 == 1434) {
            return 160;
        }
        return -1;
    }

    public static int d(w_0 w_02) {
        if (w_02 == null) {
            return 0;
        }
        w_02.fU();
        if (j_0.int_a(w_02) == 30 && w_02.xk > 0 && w_02.cE[0] >= 0) {
            return w_02.cF[0];
        }
        int n2 = w_02.cG;
        if (n2 == 14 || n2 == 15) {
            return 2;
        }
        if (n2 == 16) {
            return 3;
        }
        return j_0.c(w_02) >= 0 ? 5 : 0;
    }

    static void void_a(w_0 w_02) {
        if (w_02 == null) {
            return;
        }
        int n2 = j_0.c(w_02);
        int n3 = j_0.d(w_02);
        if (j_0.int_a(w_02) == 30 && w_02.xk == 0 && n2 >= 0 && n3 > 0) {
            w_02.v(n2, n3);
        }
    }

    static int H(int n2) {
        w_0 w_02 = w_0.b(n2, 1, -1, 0);
        return j_0.c(w_02);
    }

    static int I(int n2) {
        w_0 w_02 = w_0.b(n2, 1, -1, 0);
        return j_0.d(w_02);
    }

    private static String java_lang_String_b(w_0 w_02) {
        int n2 = j_0.c(w_02);
        int n3 = j_0.d(w_02);
        if (n2 >= 0 && am.a_am_a().var_a_bu_0_arr_a != null && n2 < am.a_am_a().var_a_bu_0_arr_a.length && am.a_am_a().var_a_bu_0_arr_a[n2] != null) {
            String string = am.a_am_a().var_a_bu_0_arr_a[n2].hL;
            int n4 = string.indexOf(35);
            if (n4 >= 0) {
                return String.valueOf(string.substring(0, n4)) + n3 + string.substring(n4 + 1);
            }
            return String.valueOf(string) + " " + n3;
        }
        return "Ch\u1ec9 s\u1ed1 sao pha l\u00ea";
    }

    private static boolean a(double d2) {
        int n2 = ((wp = wp * 1103515245 + 12345) >>> 1 & Integer.MAX_VALUE) % 1000;
        return (double)n2 < d2 * 10.0;
    }

    private static int w(int n2) {
        wp = wp * 1103515245 + 12345;
        int n3 = wp >>> 1 & Integer.MAX_VALUE;
        return n2 <= 1 ? 0 : n3 % n2;
    }

    private static int sr(int n2) {
        switch (n2) {
            case 0: {
                return 90;
            }
            case 1: {
                return 80;
            }
            case 2: {
                return 70;
            }
            case 3: {
                return 60;
            }
            case 4: {
                return 40;
            }
            case 5: {
                return 30;
            }
            case 6: {
                return 10;
            }
            case 7: {
                return 10;
            }
            case 8: {
                return 10;
            }
            case 9: {
                return 5;
            }
        }
        return 0;
    }

    public static void refreshPorataCraftUI() {
        cA = new int[0];
        var_a_a_w_0_arr_a = new w_0[0];
        j_0.c(cA);
    }

    private static void showCenteredCraftError(String string) {
        ai_0.var_a_ah_0_a.a(string, null, new bl_0("\u0110\u00f3ng", var_a_a_j_0_a, 2, null), null);
        ai_0.var_a_ah_0_a.dp();
    }

    public static void ap(int n2) {
        if (BookSystem.openHatMitMenuIf590(n2)) {
            return;
        }
        if (n2 == 590) {
            O o = new O("Ch\u1ee9c n\u0103ng Pha l\u00ea");
            o.b(new bl_0("G\u1ee1 ng\u1ecdc \u0111\u00e3\nkh\u1ea3m", var_a_a_j_0_a, 30, null));
            o.b(new bl_0("\u00c9p sao\ntrang b\u1ecb", var_a_a_j_0_a, 31, null));
            o.b(new bl_0("Pha l\u00ea h\u00f3a\ntrang b\u1ecb", var_a_a_j_0_a, 32, null));
            o.b(new bl_0("N\u00e2ng c\u1ea5p\nSao pha l\u00ea", var_a_a_j_0_a, 33, null));
            o.b(new bl_0("\u0110\u00e1nh b\u00f3ng\nSao pha l\u00ea", var_a_a_j_0_a, 34, null));
            o.b(new bl_0("C\u01b0\u1eddng h\u00f3a\nL\u1ed7 sao\npha l\u00ea", var_a_a_j_0_a, 35, null));
            o.b(new bl_0("T\u1ea1o \u0111\u00e1\nHematite", var_a_a_j_0_a, 36, null));
            ai_0.var_a_aD_a.a(o);
            return;
        }
        j_0.ap$legacy(n2);
    }

    public void a(int n2, Object object) {
        switch (n2) {
            case 31: {
                j_0.ap(500);
                return;
            }
            case 32: {
                j_0.ap(501);
                return;
            }
            case 33: {
                j_0.ap(524);
                return;
            }
            case 36: {
                j_0.ap(523);
                return;
            }
            default: {
                this.a$legacy(n2, object);
                return;
            }
            case 35: {
                j_0.ap(525);
                return;
            }
            case 34: {
                j_0.ap(526);
                return;
            }
            case 30: 
        }
        j_0.ap(527);
    }

    private static int G(int n2) {
        if (n2 == 9) {
            return 10;
        }
        return j_0.G$slotLegacy(n2);
    }

    private static int y(int n2) {
        long l2;
        if (n2 >= Integer.MAX_VALUE) {
            return 0;
        }
        long l3 = (long)n2 * 10L / 100L;
        if (l3 < 1L) {
            l3 = 1L;
        }
        if (l3 > (l2 = Integer.MAX_VALUE - (long)n2)) {
            return (int)l2;
        }
        return (int)l3;
    }

    private static int z(int n2) {
        long l2 = (long)n2 * 11L / 100L;
        if (l2 < 1L) {
            return 1;
        }
        if (l2 > (long)n2) {
            return n2;
        }
        return (int)l2;
    }
}

