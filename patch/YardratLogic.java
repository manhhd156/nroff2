/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.a.y;
import a.bW;
import a.c_0;

public final class YardratLogic {
    private YardratLogic() {
    }

    /*
     * Enabled aggressive block sorting
     */
    public static boolean onNpcSelectPacket(byte[] data) {
        w_0 w_02;
        block21: {
            block20: {
                if (data == null || data.length < 3) break block20;
                int n2 = (data[0] & 0xFF) << 8 | data[1] & 0xFF;
                int n3 = data[2] & 0xFF;
                if (n2 == 61 && n3 == 0) break block21;
            }
            return false;
        }
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return true;
        }
        w_0[] w_0Array = h.e;
        if (w_0Array == null) {
            return true;
        }
        int n4 = -1;
        int n5 = -1;
        int n6 = 0;
        while (n6 < w_0Array.length) {
            w_02 = w_0Array[n6];
            if (w_02 == null || w_02.av()) {
                if (n5 < 0) {
                    n5 = n6;
                }
            } else if (n4 < 0 && w_02.cG == 590 && w_02.L(31) >= 9999) {
                n4 = n6;
            }
            ++n6;
        }
        if (n4 < 0) {
            e_0.B("B\u1ea1n c\u1ea7n 9.999 B\u00ed k\u00edp Yardrat");
            return true;
        }
        if (n5 < 0) {
            e_0.B("H\u00e0nh trang kh\u00f4ng \u0111\u1ee7 ch\u1ed7 tr\u1ed1ng");
            return true;
        }
        n6 = h.aX & 0xFF;
        if (n6 > 2) {
            n6 = 0;
        }
        w_0 w_03 = w_0.b(592 + n6, 1, -1, 0);
        y.fI();
        if (bW.a((short)(592 + n6)) == null) {
            e_0.B("Kh\u00f4ng t\u1ea3i \u0111\u01b0\u1ee3c d\u1eef li\u1ec7u c\u1ea3i trang Yardrat. B\u00ed k\u00edp ch\u01b0a b\u1ecb tr\u1eeb.");
            return true;
        }
        w_03.v(47, 400);
        w_03.v(97, 10);
        w_03.v(14, 15);
        w_03.v(147, 30);
        w_03.v(108, 10);
        w_03.fU();
        w_0Array[n5] = w_03;
        w_02 = w_0Array[n4];
        int n7 = w_02.L(31) - 9999;
        if (n7 <= 0) {
            w_02.clear();
        } else {
            int n8 = 0;
            while (n8 < w_02.cE.length) {
                if (w_02.cE[n8] == 31) {
                    w_02.cF[n8] = n7;
                    break;
                }
                ++n8;
            }
        }
        x.b(h, true);
        r_0.a().fL();
        e_0.B("B\u1ea1n nh\u1eadn \u0111\u01b0\u1ee3c v\u00f5 ph\u1ee5c c\u1ee7a ng\u01b0\u1eddi Yardrat");
        return true;
    }

    public static void onBossDead(c_0 c_02) {
    }
}

