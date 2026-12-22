/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.Z;
import a.a.e_0;
import a.a.l;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.ai_0;
import a.am;
import a.av_0;
import a.bK;
import a.bW;
import a.ba;
import a.bv_0;
import a.c_0;
import a.d_0;
import a.g_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.BadgeSystem;
import patch.ServerGameClock;

public final class m {
    private static final int wN = 24;
    private static final int wO = 0;
    private static final int wP = 1;
    private static final int wQ = 2;
    private static final int wR = 3;
    private static final int wS = 4;
    private static final int wT = 5;
    private static final int wU = 6;
    private static final int wy = 7;
    private static final long bF = 300000L;
    private static final String hM = "Ta s\u1ebd ban cho ng\u01b0\u1eddi 1 \u0111i\u1ec1u \u01b0\u1edbc, ng\u01b0\u01a1i c\u00f3 5 ph\u00fat, h\u00e3y suy ngh\u0129 th\u1eadt k\u1ef9 tr\u01b0\u1edbc khi quy\u1ebft \u0111\u1ecbnh";
    private static final String hN = "C\u00f3 3 c\u00e1ch g\u1ecdi r\u1ed3ng th\u1ea7n. G\u1ecdi t\u1eeb ng\u1ecdc 1 sao, g\u1ecdi t\u1eeb ng\u1ecdc 2 sao, ho\u1eb7c g\u1ecdi t\u1eeb ng\u1ecdc 3 sao\nC\u00e1c ng\u1ecdc 4 sao \u0111\u1ebfn 7 sao kh\u00f4ng th\u1ec3 g\u1ecdi r\u1ed3ng th\u1ea7n \u0111\u01b0\u1ee3c\n\u0110\u1ec3 g\u1ecdi r\u1ed3ng 1 sao c\u1ea7n ng\u1ecdc t\u1eeb 1 sao \u0111\u1ebfn 7 sao\n\u0110\u1ec3 g\u1ecdi r\u1ed3ng 2 sao c\u1ea7n ng\u1ecdc t\u1eeb 2 sao \u0111\u1ebfn 7 sao\n\u0110\u1ec3 g\u1ecdi r\u1ed3ng 3 sao c\u1ea7n ng\u1ecdc t\u1eeb 3 sao \u0111\u1ebfn 7 sao\n\u0110i\u1ec1u \u01b0\u1edbc r\u1ed3ng 3 sao: Capsule 3 sao, ho\u1eb7c 2 tri\u1ec7u s\u1ee9c m\u1ea1nh, ho\u1eb7c 200k v\u00e0ng\n\u0110i\u1ec1u \u01b0\u1edbc r\u1ed3ng 2 sao: Capsule 2 sao, ho\u1eb7c 20 tri\u1ec7u s\u1ee9c m\u1ea1nh, ho\u1eb7c 2 tri\u1ec7u v\u00e0ng\n\u0110i\u1ec1u \u01b0\u1edbc r\u1ed3ng 1 sao: Capsule 1 sao, ho\u1eb7c 200 tri\u1ec7u s\u1ee9c m\u1ea1nh, ho\u1eb7c 20 tri\u1ec7u v\u00e0ng, ho\u1eb7c \u0111\u1eb9p trai, ho\u1eb7c....\nNg\u1ecdc r\u1ed3ng s\u1ebd m\u1ea5t ngay khi g\u1ecdi r\u1ed3ng d\u00f9 b\u1ea1n c\u00f3 \u01b0\u1edbc hay kh\u00f4ng\nQu\u00e1 5 ph\u00fat n\u1ebfu kh\u00f4ng \u01b0\u1edbc r\u1ed3ng th\u1ea7n s\u1ebd bay m\u1ea5t";
    private static final String[] ay = new String[]{"Gi\u00e0u c\u00f3\n+30 T\u1ecfi\nV\u00e0ng", "G\u0103ng tay\n\u0111ang mang\nl\u00ean 1 c\u1ea5p", "Ch\u00ed m\u1ea1ng\nG\u1ed1c +2%", "Thay\nChi\u00eau 2-3\n\u0110\u1ec7 t\u1eed", "\u0110i\u1ec1u \u01b0\u1edbc\nkh\u00e1c"};
    private static final String[] az = new String[]{"C\u1ea3i trang\nBlack Goku\nSSJ White", "Gi\u00e0u c\u00f3\n+10K\nNg\u1ecdc", "+200 Tr\nS\u1ee9c m\u1ea1nh\nv\u00e0 ti\u1ec1m\nn\u0103ng", "G\u0103ng tay \u0111\u1ec7\n\u0111ang mang\nl\u00ean 1 c\u1ea5p", "\u0110i\u1ec1u \u01b0\u1edbc\nkh\u00e1c"};
    private static final String[] aA = new String[]{"Gi\u00e0u c\u00f3\n+2K\nNg\u1ecdc", "+20 Tr\nS\u1ee9c m\u1ea1nh\nv\u00e0 ti\u1ec1m n\u0103ng", "Gi\u00e0u c\u00f3\n+200 Tr\nV\u00e0ng"};
    private static final String[] aB = new String[]{"Gi\u00e0u c\u00f3\n+200\nNg\u1ecdc", "+2 Tr\nS\u1ee9c m\u1ea1nh\nv\u00e0 ti\u1ec1m n\u0103ng", "Gi\u00e0u c\u00f3\n+20 Tr\nV\u00e0ng"};
    private static int wV;
    private static int wW;
    private static int wX;
    private static int wY;
    private static boolean gi;
    private static long bG;
    private static bv_0 d;
    private static int wp;

    static {
        wp = (int)(ServerGameClock.nowMillis() ^ ServerGameClock.nowMillis() >>> 32);
    }

    private m() {
    }

    public static boolean C(int n2) {
        if (n2 < 14 || n2 > 20) {
            return false;
        }
        if (gi) {
            e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n");
            return true;
        }
        wW = n2 - 13;
        if (wW <= 3) {
            wV = 1;
            m.a("B\u1ea1n mu\u1ed1n g\u1ecdi r\u1ed3ng th\u1ea7n ?", new String[]{"H\u01b0\u1edbng\nd\u1eabn th\u00eam\n(m\u1edbi)", "G\u1ecdi\nR\u1ed3ng Th\u1ea7n\n" + wW + " Sao"});
        } else {
            wV = 2;
            m.a("B\u1ea1n ch\u1ec9 c\u00f3 th\u1ec3 g\u1ecdi r\u1ed3ng t\u1eeb ng\u1ecdc 3 sao, 2 sao, 1 sao", new String[]{"H\u01b0\u1edbng\nd\u1eabn th\u00eam\n(m\u1edbi)", "OK"});
        }
        return true;
    }

    public static boolean m(byte[] byArray) {
        String[] stringArray;
        int n2;
        block23: {
            block22: {
                block21: {
                    block20: {
                        block19: {
                            block18: {
                                block17: {
                                    if (wV == 0) {
                                        return false;
                                    }
                                    try {
                                        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                                        int n3 = dataInputStream.readUnsignedShort();
                                        n2 = dataInputStream.readUnsignedByte();
                                        if (n3 == 24) break block17;
                                        return false;
                                    }
                                    catch (Exception exception) {
                                        return true;
                                    }
                                }
                                if (wV != 2) break block18;
                                wV = 0;
                                if (n2 == 0) {
                                    e_0.B(hN);
                                }
                                return true;
                            }
                            if (wV != 1) break block19;
                            if (n2 == 0) {
                                wV = 0;
                                e_0.B(hN);
                            } else {
                                m.fD();
                            }
                            return true;
                        }
                        if (wV != 3 || n2 != ay.length - 1) break block20;
                        m.as(4);
                        return true;
                    }
                    if (wV != 4 || n2 != az.length - 1) break block21;
                    m.as(3);
                    return true;
                }
                if (wV != 7) break block22;
                if (n2 == 0) {
                    if (m.aq()) {
                        m.fG();
                    } else {
                        m.fF();
                    }
                } else {
                    m.fF();
                }
                return true;
            }
            stringArray = m.b(wV);
            if (stringArray != null && n2 >= 0 && n2 < stringArray.length) break block23;
            return true;
        }
        wX = wV;
        wY = n2;
        wV = 7;
        m.a("Ng\u01b0\u01a1i c\u00f3 ch\u1eafc mu\u1ed1n \u01b0\u1edbc?", new String[]{stringArray[n2], "T\u1eeb ch\u1ed1i"});
        return true;
    }

    public static void d() {
        if (gi && ServerGameClock.nowMillis() >= bG) {
            m.p(false);
        }
    }

    public static void au() {
        if (gi) {
            m.q(false);
        }
        gi = false;
        wV = 0;
        wX = 0;
        wY = -1;
        wW = 0;
        bG = 0L;
        d = null;
    }

    private static void fD() {
        int n2;
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            wV = 0;
            return;
        }
        if (ba.pU != 0 && ba.pU != 7 && ba.pU != 14) {
            wV = 0;
            e_0.B("Ch\u1ec9 \u0111\u01b0\u1ee3c g\u1ecdi r\u1ed3ng th\u1ea7n \u1edf ng\u00f4i l\u00e0ng tr\u01b0\u1edbc nh\u00e0");
            return;
        }
        int n3 = n2 = 13 + wW;
        while (n3 <= 20) {
            if (m.c(h, n3) < 0) {
                e_0.B("B\u1ea1n c\u00f2n thi\u1ebfu 1 vi\u00ean ng\u1ecdc r\u1ed3ng " + (n3 - 13) + " sao");
                m.fE();
                return;
            }
            ++n3;
        }
        n3 = n2;
        while (n3 <= 20) {
            m.b(h, m.c(h, n3));
            ++n3;
        }
        x.b(h, false);
        r_0.a().fL();
        gi = true;
        bG = ServerGameClock.nowMillis() + 300000L;
        m.q(true);
        m.as(wW == 1 ? 3 : (wW == 2 ? 5 : 6));
        System.out.println(">>>> OFFLINE SHENRON: summoned star=" + wW + " map=" + ba.pU);
    }

    private static void fE() {
        wV = 1;
        m.a("B\u1ea1n mu\u1ed1n g\u1ecdi r\u1ed3ng th\u1ea7n ?", new String[]{"H\u01b0\u1edbng\nd\u1eabn th\u00eam\n(m\u1edbi)", "G\u1ecdi\nR\u1ed3ng Th\u1ea7n\n" + wW + " Sao"});
    }

    private static void as(int n2) {
        if (!gi) {
            return;
        }
        wV = n2;
        m.a(hM, m.b(n2));
    }

    private static void fF() {
        m.as(wX);
    }

    private static String[] b(int n2) {
        if (n2 == 3) {
            return ay;
        }
        if (n2 == 4) {
            return az;
        }
        if (n2 == 5) {
            return aA;
        }
        if (n2 == 6) {
            return aB;
        }
        return null;
    }

    private static boolean aq() {
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return false;
        }
        if (wX == 3) {
            if (wY == 0) {
                h.bS += 30000000000L;
                return true;
            }
            if (wY == 1) {
                return m.a(h.d[2], false);
            }
            if (wY == 2) {
                if (h.xB < 9) {
                    h.xB += 2;
                    return true;
                }
                e_0.B("\u0110i\u1ec1u \u01b0\u1edbc n\u00e0y \u0111\u00e3 qu\u00e1 s\u1ee9c v\u1edbi ta, ta s\u1ebd cho ng\u01b0\u01a1i ch\u1ecdn l\u1ea1i");
                return false;
            }
            if (wY == 3) {
                return l.ap();
            }
        } else if (wX == 4) {
            if (wY == 0) {
                return m.b(h);
            }
            if (wY == 1) {
                h.xv += 10000;
                return true;
            }
            if (wY == 2) {
                m.fH();
                return false;
            }
            if (wY == 3) {
                if (!h.gN) {
                    e_0.B("Ng\u01b0\u01a1i \u0111\u00e2u c\u00f3 \u0111\u1ec7 t\u1eed");
                    return false;
                }
                if (!m.a(h.b[2], true)) {
                    return false;
                }
                l.void_g(h);
                return true;
            }
        } else if (wX == 5) {
            if (wY == 0) {
                h.xv += 2000;
                return true;
            }
            if (wY == 1) {
                m.fH();
                return false;
            }
            if (wY == 2) {
                h.bS += 200000000L;
                return true;
            }
        } else if (wX == 6) {
            if (wY == 0) {
                h.xv += 200;
                return true;
            }
            if (wY == 1) {
                m.fH();
                return false;
            }
            if (wY == 2) {
                h.bS += 20000000L;
                return true;
            }
        }
        return false;
    }

    private static boolean a(w_0 w_02, boolean bl2) {
        if (w_02 == null || w_02.av()) {
            e_0.B(bl2 ? "\u0110\u1ec7 ng\u01b0\u01a1i hi\u1ec7n t\u1ea1i c\u00f3 \u0111eo g\u0103ng \u0111\u00e2u" : "Ng\u01b0\u01a1i hi\u1ec7n t\u1ea1i c\u00f3 \u0111eo g\u0103ng \u0111\u00e2u");
            return false;
        }
        int n2 = w_02.L(72);
        if (n2 >= 7) {
            e_0.B(bl2 ? "G\u0103ng tay c\u1ee7a \u0111\u1ec7 ng\u01b0\u01a1i \u0111\u00e3 \u0111\u1ea1t c\u1ea5p t\u1ed1i \u0111a" : "G\u0103ng tay c\u1ee7a ng\u01b0\u01a1i \u0111\u00e3 \u0111\u1ea1t c\u1ea5p t\u1ed1i \u0111a");
            return false;
        }
        m.a(w_02, 72, n2 + 1);
        int n3 = m.a(w_02, 0);
        if (n3 >= 0) {
            int n4 = n3;
            w_02.cF[n4] = w_02.cF[n4] + w_02.cF[n3] * 10 / 100;
        }
        w_02.fU();
        return true;
    }

    private static boolean b(H h) {
        bK bK2 = bW.a((short)904);
        if (bK2 == null) {
            m.fH();
            return false;
        }
        w_0 w_02 = w_0.b(904, 1, -1, 0);
        w_02.v(50, m.w(71) + 30);
        w_02.v(77, m.w(71) + 30);
        w_02.v(103, m.w(71) + 30);
        w_02.v(106, 0);
        w_02.v(47, 50);
        w_02.v(14, 20);
        w_02.v(5, m.w(21) + 10);
        int n2 = a.a.g_0.a(h.e, w_02);
        if (n2 >= 0) {
            h.e[n2] = w_02;
            return true;
        }
        e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y");
        return false;
    }

    private static void fG() {
        BadgeSystem.onShenronSummoned(wW);
        H h = r_0.a().var_a_a_H_b;
        if (h != null) {
            x.b(h, true);
            r_0.a().fL();
        }
        System.out.println(">>>> OFFLINE SHENRON: wish menu=" + wX + " select=" + wY);
        m.p(true);
    }

    private static void p(boolean bl2) {
        if (ai_0.var_a_aD_a != null) {
            ai_0.var_a_aD_a.ew = false;
        }
        m.q(false);
        gi = false;
        wV = 0;
        bG = 0L;
        Z.D(bl2 ? "\u0110i\u1ec1u \u01b0\u1edbc c\u1ee7a ng\u01b0\u01a1i \u0111\u00e3 tr\u1edf th\u00e0nh s\u1ef1 th\u1eadt\nH\u1eb9n g\u1eb7p ng\u01b0\u01a1i l\u1ea7n sau, ta \u0111i ng\u1ee7 \u0111\u00e2y, b\u00e1i bai" : "Ta bu\u1ed3n ng\u1ee7 qu\u00e1 r\u1ed3i\nH\u1eb9n g\u1eb7p ng\u01b0\u01a1i l\u1ea7n sau, ta \u0111i \u0111\u00e2y, b\u00e1i bai");
    }

    private static void a(String string, String[] stringArray) {
        if (stringArray == null) {
            return;
        }
        bv_0 bv_02 = m.b();
        am.a(stringArray, bv_02);
        d_0.a_d_0_a(string, 100000, bv_02);
    }

    private static bv_0 b() {
        if (d != null) {
            return d;
        }
        int n2 = 0;
        try {
            int n3 = c_0.a_c_0_a().var_int_D;
            n2 = am.var_a_R_a.g[n3][2];
        }
        catch (Exception exception) {}
        d = new bv_0(24, 0, -100, 100, 24, n2);
        m.d.y = 24;
        m.d.W = n2;
        return d;
    }

    private static void q(boolean bl2) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(bl2 ? 0 : 1);
            if (bl2) {
                c_0 c_02 = c_0.a_c_0_a();
                dataOutputStream.writeShort(ba.pU);
                dataOutputStream.writeShort(0);
                dataOutputStream.writeByte(ba.pW);
                dataOutputStream.writeInt(c_02.var_int_y);
                dataOutputStream.writeUTF("");
                dataOutputStream.writeShort(c_02.var_int_p);
                dataOutputStream.writeShort(c_02.var_int_q);
                dataOutputStream.writeByte(0);
            }
            dataOutputStream.flush();
            g_0.a().b(new av_0(-83, byteArrayOutputStream.toByteArray()));
        }
        catch (Exception exception) {
            System.out.println(">> OFFLINE SHENRON: native effect failed");
        }
    }

    private static int c(H h, int n2) {
        int n3 = 0;
        while (n3 < h.e.length) {
            if (h.e[n3] != null && !h.e[n3].av() && h.e[n3].cG == n2) {
                return n3;
            }
            ++n3;
        }
        return -1;
    }

    private static void b(H h, int n2) {
        if (n2 < 0 || n2 >= h.e.length || h.e[n2] == null) {
            return;
        }
        --h.e[n2].xh;
        if (h.e[n2].xh <= 0) {
            h.e[n2].clear();
        }
    }

    private static int a(w_0 w_02, int n2) {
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

    private static void a(w_0 w_02, int n2, int n3) {
        int n4 = m.a(w_02, n2);
        if (n4 >= 0) {
            w_02.cF[n4] = n3;
        } else {
            w_02.v(n2, n3);
        }
        w_02.fU();
    }

    private static void fH() {
        e_0.B("Xin l\u1ed7i, \u0111i\u1ec1u \u01b0\u1edbc n\u00e0y kh\u00f3 qu\u00e1, ta kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n.");
    }

    private static int w(int n2) {
        wp ^= wp << 13;
        wp ^= wp >>> 17;
        wp ^= wp << 5;
        int n3 = wp & Integer.MAX_VALUE;
        return n2 <= 1 ? 0 : n3 % n2;
    }

    private static int k(int n2, int n3) {
        return n2 + m.w(n3 - n2 + 1);
    }
}

