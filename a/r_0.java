/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.ai_0;
import a.bP;
import a.q_0;

/*
 * Renamed from a.r
 */
public final class r_0 {
    private static int cu;
    private static int ds;
    private static int dt;
    private static boolean aP;
    private static String t;

    static {
        t = "";
    }

    public static void au() {
        cu = 0;
        ds = 0;
        aP = false;
    }

    public static void a(q_0 q_02, String string, int n2, int n3, int n4, int n5, bP bP2) {
        if (dt != bP2.b(string) || !t.equals(string)) {
            t = string;
            cu = 0;
            dt = bP2.b(string);
            aP = false;
            ds = 0;
        }
        q_02.f(n2, n3, n4, n5);
        if (dt > n4) {
            bP2.a(q_02, string, n2 - cu, n3, 0);
        } else {
            bP2.a(q_02, string, n2 + n4 / 2, n3, 2);
        }
        ai_0.am(q_02);
        if (dt > n4) {
            if (!aP) {
                if (++ds > 50 && ++cu >= dt) {
                    ds = 0;
                    cu = -n4 + 30;
                    aP = true;
                    return;
                }
            } else {
                if (cu < 0) {
                    int n6 = n4 + cu >> 1;
                    cu += n6;
                }
                if (cu > 0) {
                    cu = 0;
                }
                if (cu == 0 && ++ds == 50) {
                    ds = 0;
                    aP = false;
                }
            }
        }
    }
}

