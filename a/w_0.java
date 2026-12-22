/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.i_0;
import a.j_0;
import a.q_0;
import a.u_0;
import java.util.Random;
import java.util.Vector;
import patch.ServerGameClock;

/*
 * Renamed from a.w
 */
public final class w_0 {
    private static Random d = new Random();
    private static Vector var_java_util_Vector_c;
    private static int dM;
    private static int dN;
    private static int dO;
    private static int dP;
    private static int dQ;
    private static int dR;
    private static int dS;
    private static float var_float_c;
    private static int[] var_int_arr_G;
    private static int[] H;
    private static boolean aU;
    private static long F;
    private static long var_long_G;

    static {
        var_java_util_Vector_c = new Vector();
        var_int_arr_G = new int[3];
        H = new int[3];
        aU = false;
        F = 0L;
        var_long_G = 150L;
    }

    public static void n(q_0 q_02) {
        if (aU) {
            w_0.H[2] = H[1];
            w_0.var_int_arr_G[2] = var_int_arr_G[1];
            w_0.H[1] = H[0];
            w_0.var_int_arr_G[1] = var_int_arr_G[0];
            w_0.H[0] = dN;
            w_0.var_int_arr_G[0] = dM;
            dM = (int)(Math.cos((double)dO * Math.PI / 180.0) * (double)dS * (double)dR) + dP;
            dN = (int)((double)dS * Math.sin((double)dO * Math.PI / 180.0) * (double)dR - (double)(0.0f * (float)dR * (float)dR / 2.0f));
            if (ServerGameClock.nowMillis() - F >= var_long_G) {
                ++dR;
                F = ServerGameClock.nowMillis();
            }
        }
        if (dR > 32 && aU) {
            aU = false;
            var_java_util_Vector_c.removeAllElements();
            var_java_util_Vector_c.addElement(new i_0(u_0.b(50, ai_0.jZ - 50), u_0.b(ai_0.ka - 100, ai_0.ka), 5, 72));
        }
        q_02.p(0);
        q_02.e(0, 0, 0, 0);
        q_02.p(0xFF0000);
        int n2 = 0;
        while (n2 < var_java_util_Vector_c.size()) {
            i_0 i_02 = (i_0)var_java_util_Vector_c.elementAt(n2);
            q_0 q_03 = q_02;
            i_0 i_03 = i_02;
            int n3 = 0;
            while (n3 < i_03.b.size()) {
                j_0 j_02 = (j_0)i_03.b.elementAt(n3);
                if (j_02.cq < -200) {
                    i_03.b.removeElementAt(n3);
                }
                q_0 q_04 = q_03;
                j_0 j_03 = j_02;
                j_0.c(q_03, j_02.cl - j_02.cp, j_02.cm - j_02.cq, j_02.cs);
                int n4 = 0;
                while (n4 < 2) {
                    j_0.c(q_04, j_03.cl - j_03.r[n4], j_03.cm - j_03.s[n4], j_03.cs);
                    ++n4;
                }
                if (j_03.aB && ServerGameClock.nowMillis() - j_03.o >= j_03.A) {
                    ++j_03.ay;
                    j_03.o = ServerGameClock.nowMillis();
                    j_03.r[1] = j_03.r[0];
                    j_03.s[1] = j_03.s[0];
                    j_03.r[0] = j_03.cp;
                    j_03.s[0] = j_03.cq;
                    j_03.cp = (int)(Math.cos((double)j_03.bV * Math.PI / 180.0) * (double)j_03.cn * (double)j_03.ay) + j_03.co;
                    j_03.cq = (int)((double)j_03.cn * Math.sin((double)j_03.bV * Math.PI / 180.0) * (double)j_03.ay - (double)(j_03.b * (float)j_03.ay * (float)j_03.ay / 2.0f)) + j_03.cr;
                }
                ++n3;
            }
            ++n2;
        }
        if (!aU) {
            n2 = -(Math.abs(d.nextInt() % 3) + 5);
            if (n2 == -5 && !aU) {
                dP = 0;
                dO = 80;
                aU = true;
                w_0.ay();
                return;
            }
            if (n2 == -7 && !aU) {
                dO = 60;
                dP = 0;
                aU = true;
                w_0.ay();
                return;
            }
            if (n2 == -6 && !aU) {
                dO = 120;
                dP = 0;
                aU = true;
                w_0.ay();
            }
        }
    }

    private static void ay() {
        dQ = 0;
        dS = 16;
        dR = 0;
        var_float_c = 0.0f;
        int n2 = 0;
        while (n2 < 3) {
            w_0.H[n2] = 0;
            w_0.var_int_arr_G[n2] = dP;
            ++n2;
        }
        aU = true;
    }
}

