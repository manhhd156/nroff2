/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.O;
import a.U;
import a.a.H;
import a.a.J;
import a.a.V;
import a.a.a.y_0;
import a.a.d_0;
import a.a.e_0;
import a.a.l;
import a.a.r_0;
import a.a.x_0;
import a.aE;
import a.af;
import a.ai_0;
import a.bj;
import a.bl_0;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import patch.DH23Chest;

/*
 * Renamed from a.a.f
 */
public final class f_0
implements aE {
    private static final f_0 a = new f_0();
    private static final int vZ = 1;
    private static final int wa = 2;
    private static final int wb = 3;
    private static final int wc = 4;
    private static final int wd = 5;
    private static final int we = 6;
    private static final int wf = 7;
    private static final int wg = 8;
    private static final int wh = 9;
    private static final int wi = 10;
    private static final int wj = 11;
    private static final int wk = 100;
    private static final int wl = 1000;
    private static final long be = 200000000000L;
    private static final long bf = Integer.MAX_VALUE;
    private static int wm;
    private static boolean gu;
    private static boolean gv;

    private f_0() {
    }

    public static void fr() {
        J.gh();
        wm = 0;
        O o = new O("offline cheat");
        o.b(new bl_0("C\u1ed9ng TNSM", a, 1, null));
        o.b(new bl_0("C\u1ed9ng TNSM \u0111\u1ec7 t\u1eed", a, 11, null));
        o.b(new bl_0("Ch\u1ecdn nhi\u1ec7m v\u1ee5", a, 2, null));
        o.b(new bl_0("Skip b\u01b0\u1edbc\nhi\u1ec7n t\u1ea1i", a, 8, null));
        o.b(new bl_0("T\u00ecm boss\nnhi\u1ec7m v\u1ee5", a, 5, null));
        o.b(new bl_0("B\u1ea5t t\u1eed: " + (gu ? "B\u1eacT" : "T\u1eaeT"), a, 6, null));
        o.b(new bl_0("One hit\nmob/boss: " + (gv ? "B\u1eacT" : "T\u1eaeT"), a, 7, null));
        o.b(new bl_0("Th\u00eam v\u00e0ng", a, 3, null));
        o.b(new bl_0("Th\u00eam ng\u1ecdc", a, 4, null));
        o.b(new bl_0("Nh\u1eadn \u0111\u1ec7 t\u1eed", a, 9, null));
        o.b(new bl_0("V\u1eadt ph\u1ea9m\nc\u01b0\u1eddng ho\u00e1", a, 10, null));
        o.b(new bl_0("CSKH", a, 12, null));
        ai_0.var_a_aD_a.a(o);
    }

    public void a(int n2, Object object) {
        if (n2 == 2) {
            f_0.fs();
            return;
        }
        if (n2 >= 100 && n2 < 103) {
            f_0.al(n2 - 100);
            return;
        }
        if (n2 >= 1000 && n2 <= 1029) {
            x_0.Q(n2 - 1000);
            return;
        }
        if (n2 == 5) {
            d_0.ag();
            return;
        }
        if (n2 == 8) {
            x_0.aH();
            return;
        }
        if (n2 == 6) {
            gu = !gu;
            e_0.B("B\u1ea5t t\u1eed test \u0111\u00e3 " + (gu ? "b\u1eadt" : "t\u1eaft"));
            return;
        }
        if (n2 == 7) {
            gv = !gv;
            e_0.B("One hit mob/boss \u0111\u00e3 " + (gv ? "b\u1eadt" : "t\u1eaft"));
            return;
        }
        if (n2 == 9) {
            l.an();
            return;
        }
        if (n2 == 10) {
            a.a.O.gl();
            return;
        }
        if (n2 == 12) {
            DH23Chest.addStack(r_0.a().var_a_a_H_b, 1655, 99);
            DH23Chest.saveAndRefresh(r_0.a().var_a_a_H_b);
            return;
        }
        if (n2 == 1 || n2 == 11 || n2 == 3 || n2 == 4) {
            J.gh();
            wm = n2;
            String string = n2 == 1 ? "Nh\u1eadp s\u1ee9c m\u1ea1nh v\u00e0 ti\u1ec1m n\u0103ng mu\u1ed1n c\u1ed9ng" : (n2 == 11 ? "Nh\u1eadp TNSM mu\u1ed1n c\u1ed9ng cho \u0111\u1ec7 t\u1eed" : (n2 == 3 ? "Nh\u1eadp s\u1ed1 v\u00e0ng mu\u1ed1n th\u00eam" : "Nh\u1eadp s\u1ed1 ng\u1ecdc mu\u1ed1n th\u00eam"));
            U u = U.a();
            u.a(1, string);
            bj bj2 = u.var_a_bj_arr_a[0];
            bj2.hv = "S\u1ed1 l\u01b0\u1ee3ng";
            bj2.ag(1);
            bj2.af(n2 == 1 || n2 == 11 ? 13 : (n2 == 3 ? 12 : (n2 == 4 ? 10 : 19)));
        }
    }

    private static void fs() {
        O o = new O("offline cheat task pages");
        o.b(new bl_0("Nhi\u1ec7m v\u1ee5 0-9", a, 100, null));
        o.b(new bl_0("Nhi\u1ec7m v\u1ee5 10-19", a, 101, null));
        o.b(new bl_0("Nhi\u1ec7m v\u1ee5 20-29", a, 102, null));
        ai_0.var_a_aD_a.a(o);
    }

    private static void al(int n2) {
        int n3 = n2 * 10;
        int n4 = n3 + 9;
        if (n4 > 29) {
            n4 = 29;
        }
        O o = new O("offline cheat tasks");
        H h = r_0.a().var_a_a_H_b;
        int n5 = n3;
        while (n5 <= n4) {
            String[] stringArray = y_0.f(n5);
            if (stringArray != null) {
                String string = h == null ? stringArray[1] : x_0.a(h, stringArray[1]);
                o.b(new bl_0("NV " + n5 + "\n" + string, a, 1000 + n5, null));
            }
            ++n5;
        }
        ai_0.var_a_aD_a.a(o);
    }

    public static boolean ah() {
        return gu;
    }

    public static boolean ai() {
        return gv;
    }

    public static void ft() {
        wm = 0;
    }

    public static void fu() {
        wm = 0;
        gu = false;
        gv = false;
    }

    public static boolean b(byte[] byArray) {
        H h;
        long l2;
        int n2;
        block15: {
            block14: {
                DataInputStream dataInputStream;
                block13: {
                    if (wm == 0) {
                        return false;
                    }
                    n2 = wm;
                    wm = 0;
                    dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                    if (dataInputStream.readUnsignedByte() == 1) break block13;
                    f_0.z("D\u1eef li\u1ec7u nh\u1eadp kh\u00f4ng h\u1ee3p l\u1ec7");
                    return true;
                }
                String string = dataInputStream.readUTF();
                l2 = f_0.b(string);
                if (l2 > 0L) break block14;
                f_0.z("S\u1ed1 l\u01b0\u1ee3ng ph\u1ea3i l\u1edbn h\u01a1n 0");
                return true;
            }
            h = r_0.a().var_a_a_H_b;
            if (h != null) break block15;
            return true;
        }
        try {
            if (n2 == 1) {
                f_0.a(h, l2);
            } else if (n2 == 11) {
                l.f(l2);
            } else if (n2 == 3) {
                f_0.b(h, l2);
            } else if (n2 == 4) {
                f_0.c(h, l2);
            }
        }
        catch (Exception exception) {
            f_0.z("S\u1ed1 nh\u1eadp kh\u00f4ng h\u1ee3p l\u1ec7 ho\u1eb7c v\u01b0\u1ee3t gi\u1edbi h\u1ea1n long");
        }
        return true;
    }

    private static long b(String string) throws Exception {
        if (string == null) {
            throw new Exception();
        }
        if (string.length() == 0 || string.length() > 19) {
            throw new Exception();
        }
        long l2 = 0L;
        int n2 = 0;
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            if (c2 < '0' || c2 > '9') {
                throw new Exception();
            }
            int n3 = c2 - 48;
            if (l2 > (Long.MAX_VALUE - (long)n3) / 10L) {
                throw new Exception();
            }
            l2 = l2 * 10L + (long)n3;
            ++n2;
        }
        return l2;
    }

    private static void a(H h, long l2) {
        V.L(h);
        long l3 = V.a(h, l2, l2);
        if (l3 <= 0L) {
            e_0.B("S\u1ee9c m\u1ea1nh \u0111\u00e3 \u0111\u1ea1t t\u1ed1i \u0111a 1.000 t\u1ef7");
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_long_a = h.bT;
        c_02.var_long_i = h.bU;
        c_02.void_m();
        x_0.gJ();
        r_0.a().fL();
        e_0.B("\u0110\u00e3 c\u1ed9ng " + l3 + " s\u1ee9c m\u1ea1nh v\u00e0 ti\u1ec1m n\u0103ng" + (l3 < l2 ? " (\u0111\u1ea1t t\u1ed1i \u0111a 1.000 t\u1ef7)" : ""));
    }

    private static void b(H h, long l2) {
        if (l2 > 200000000000L - h.bS) {
            f_0.z("T\u1ed5ng v\u00e0ng kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t 200.000.000.000");
            return;
        }
        h.bS += l2;
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_long_l = h.bS;
        c_02.var_java_lang_String_e = String.valueOf(h.bS);
        e_0.B("\u0110\u00e3 th\u00eam " + l2 + " v\u00e0ng");
    }

    private static void c(H h, long l2) {
        if (l2 > Integer.MAX_VALUE - (long)h.xv) {
            f_0.z("T\u1ed5ng ng\u1ecdc kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t 2.147.483.647");
            return;
        }
        h.xv += (int)l2;
        c_0 c_02 = c_0.a_c_0_a();
        c_02.var_int_U = h.xv;
        c_02.var_java_lang_String_f = af.d(h.xv);
        e_0.B("\u0110\u00e3 th\u00eam " + l2 + " ng\u1ecdc");
    }

    private static void z(String string) {
        e_0.B(string);
    }
}

