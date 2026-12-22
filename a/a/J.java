/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.O;
import a.U;
import a.a.e_0;
import a.a.f_0;
import a.a.x;
import a.aE;
import a.ai_0;
import a.bj;
import a.bl_0;
import a.h_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import patch.CDRDInputBridge;
import patch.ServerGameClock;

public final class J
implements aE {
    private static final J a = new J();
    private static int yz = -1;
    private static long cn;

    private J() {
    }

    public static void b(O o, int n2) {
        if (o == null || n2 < 0 || n2 > 3) {
            return;
        }
        o.b(new bl_0("Nh\u1eadp s\u1ed1\nmu\u1ed1n c\u1ed9ng", a, n2 + 1, null));
    }

    public void a(int n2, Object object) {
        int n3 = n2 - 1;
        if (n3 < 0 || n3 > 3) {
            return;
        }
        f_0.ft();
        yz = n3;
        cn = ServerGameClock.nowMillis();
        ai_0.var_a_aD_a.ew = false;
        ai_0.var_a_aa_0_a.br = false;
        U u = U.a();
        u.a(1, J.l(n3));
        bj bj2 = u.var_a_bj_arr_a[0];
        bj2.hv = n3 < 2 ? "T\u1ef1 l\u00e0m tr\u00f2n v\u1ec1 b\u1ed9i s\u1ed1 20 g\u1ea7n nh\u1ea5t" : "Ch\u1ec9 nh\u1eadp s\u1ed1 nguy\u00ean d\u01b0\u01a1ng";
        bj2.ag(1);
        bj2.af(10);
    }

    public static boolean tm$input(byte[] byArray) {
        long l2;
        int n2;
        block9: {
            String string;
            block8: {
                DataInputStream dataInputStream;
                block7: {
                    if (yz < 0) {
                        return false;
                    }
                    if (ServerGameClock.nowMillis() - cn > 120000L) {
                        J.gh();
                        return false;
                    }
                    n2 = yz;
                    J.gh();
                    dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                    if (dataInputStream.readUnsignedByte() == 1) break block7;
                    J.z("D\u1eef li\u1ec7u nh\u1eadp kh\u00f4ng h\u1ee3p l\u1ec7");
                    return true;
                }
                string = dataInputStream.readUTF();
                if (dataInputStream.available() == 0) break block8;
                J.z("D\u1eef li\u1ec7u nh\u1eadp c\u00f3 k\u00fd t\u1ef1 th\u1eeba");
                return true;
            }
            l2 = J.b(string);
            if (l2 > 0L) break block9;
            J.z("S\u1ed1 ch\u1ec9 s\u1ed1 mu\u1ed1n c\u1ed9ng ph\u1ea3i l\u1edbn h\u01a1n 0");
            return true;
        }
        try {
            x.b(n2, l2);
        }
        catch (Exception exception) {
            J.z("Ch\u1ec9 \u0111\u01b0\u1ee3c nh\u1eadp s\u1ed1 nguy\u00ean t\u1eeb 1 \u0111\u1ebfn 2147483647");
        }
        return true;
    }

    private static long b(String string) throws Exception {
        if (string == null || string.length() == 0 || string.length() > 10) {
            throw new Exception();
        }
        long l2 = 0L;
        int n2 = 0;
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            if (c2 < '0' || c2 > '9') {
                throw new Exception();
            }
            if ((l2 = l2 * 10L + (long)(c2 - 48)) > Integer.MAX_VALUE) {
                throw new Exception();
            }
            ++n2;
        }
        return l2;
    }

    private static String l(int n2) {
        if (n2 == 0) {
            return "Nh\u1eadp HP g\u1ed1c mu\u1ed1n c\u1ed9ng";
        }
        if (n2 == 1) {
            return "Nh\u1eadp KI g\u1ed1c mu\u1ed1n c\u1ed9ng";
        }
        if (n2 == 2) {
            return "Nh\u1eadp s\u1ee9c \u0111\u00e1nh g\u1ed1c mu\u1ed1n c\u1ed9ng";
        }
        return "Nh\u1eadp gi\u00e1p g\u1ed1c mu\u1ed1n c\u1ed9ng";
    }

    public static void gh() {
        yz = -1;
        cn = 0L;
    }

    private static void z(String string) {
        e_0.B(string);
    }

    public static boolean b(byte[] byArray) {
        if (h_0.handleInput(byArray)) {
            return true;
        }
        if (CDRDInputBridge.handleInput(byArray)) {
            return true;
        }
        return J.tm$input(byArray);
    }

    public static void tmPrompt(String string, String string2) {
        f_0.ft();
        J.gh();
        ai_0.var_a_aD_a.ew = false;
        ai_0.var_a_aa_0_a.br = false;
        U u = U.a();
        u.a(1, string);
        bj bj2 = u.var_a_bj_arr_a[0];
        bj2.hv = string2;
        bj2.ag(1);
        bj2.af(10);
    }
}

