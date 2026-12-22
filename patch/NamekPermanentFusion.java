/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.r_0;
import a.a.x;
import a.am;
import a.av_0;
import a.c_0;
import a.g_0;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

public final class NamekPermanentFusion {
    private NamekPermanentFusion() {
    }

    public static boolean tryHandle(byte[] byArray) {
        if (byArray == null || byArray.length == 0 || (byArray[0] & 0xFF) != 5) {
            return false;
        }
        try {
            H h = r_0.a().var_a_a_H_b;
            if (h == null) {
                return true;
            }
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 == null || c_02.var_int_D != 1) {
                e_0.B("Ch\u1ec9 h\u00e0nh tinh Namec m\u1edbi c\u00f3 th\u1ec3 h\u1ee3p th\u1ec3 v\u0129nh vi\u1ec5n");
                return true;
            }
            if (h.bc != 0) {
                e_0.B("Kh\u00f4ng th\u1ec3 th\u1ef1c hi\u1ec7n khi \u0111ang h\u1ee3p th\u1ec3");
                return true;
            }
            if (!h.gN || h.yv <= 0) {
                e_0.B("Y\u00eau c\u1ea7u ph\u1ea3i c\u00f3 \u0111\u1ec7 t\u1eed v\u00e0 \u0111\u1ec7 t\u1eed c\u00f2n s\u1ed1ng");
                return true;
            }
            long l2 = h.cj;
            if (l2 < 0L) {
                l2 = 0L;
            }
            NamekPermanentFusion.playPotaraEffect(c_02.var_int_y);
            if (l2 > 0L) {
                long l3 = h.bU;
                h.bU = Long.MAX_VALUE - l3 < l2 ? Long.MAX_VALUE : l3 + l2;
            }
            try {
                c_0 c_03 = c_0.a_c_0_b();
                if (c_03 != null && am.U != null) {
                    am.U.a(c_03);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            h.gf();
            x.b(h, true);
            r_0.a().fL();
            e_0.B("H\u1ee3p th\u1ec3 v\u0129nh vi\u1ec5n th\u00e0nh c\u00f4ng\nS\u1ee9c m\u1ea1nh \u0111\u1ec7 t\u1eed \u0111\u00e3 chuy\u1ec3n th\u00e0nh ti\u1ec1m n\u0103ng");
            return true;
        }
        catch (Throwable throwable) {
            try {
                e_0.B("Kh\u00f4ng th\u1ec3 h\u1ee3p th\u1ec3 v\u0129nh vi\u1ec5n");
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
            return true;
        }
    }

    private static void playPotaraEffect(int n2) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(6);
            dataOutputStream.writeInt(n2);
            dataOutputStream.flush();
            g_0.a().b(new av_0(125, byteArrayOutputStream.toByteArray()));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

