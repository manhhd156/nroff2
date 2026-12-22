/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.bv_0;
import a.o_0;
import patch.DH23Access;
import patch.KKRDH23;

public final class DH23Referee {
    private static bv_0 referee;
    private static o_0 template;

    private DH23Referee() {
    }

    private static boolean attached() {
        if (referee != null && am.var_a_O_Y != null) {
            return am.var_a_O_Y.contains(referee);
        }
        return false;
    }

    public static void remove() {
        if (referee != null && am.var_a_O_Y != null) {
            am.var_a_O_Y.a(referee);
        }
        referee = null;
        template = null;
    }

    public static void ensure() {
        if (ba.pU == 186 && KKRDH23.isRuntimeActive() && KKRDH23.isPreparingState()) {
            if (!DH23Referee.attached()) {
                o_0 o_02;
                referee = null;
                if (am.var_a_O_Y != null && bv_0.var_a_o_0_arr_a != null && bv_0.var_a_o_0_arr_a.length > 22 && (o_02 = bv_0.var_a_o_0_arr_a[22]) != null) {
                    int n2 = 0;
                    for (int i = 0; i < am.var_a_O_Y.size(); ++i) {
                        Object e2 = am.var_a_O_Y.elementAt(i);
                        if (!(e2 instanceof bv_0)) continue;
                        bv_0 bv_02 = (bv_0)e2;
                        if (bv_02.var_a_o_0_a == null || bv_02.var_a_o_0_a.cU != 22) continue;
                        n2 = bv_02.var_int_W;
                        break;
                    }
                    o_0 o_03 = new o_0();
                    o_03.cU = 22;
                    o_03.r = "Tr\u1ecdng t\u00e0i TuanLong";
                    o_03.cV = o_02.cV;
                    o_03.cW = o_02.cW;
                    o_03.cX = o_02.cX;
                    o_03.b = o_02.b;
                    template = o_03;
                    bv_0 bv_03 = new bv_0(22, 0, 385, 264, 22, n2);
                    bv_03.var_a_o_0_a = o_03;
                    referee = bv_03;
                    am.var_a_O_Y.b(bv_03);
                }
            }
        } else {
            DH23Referee.remove();
        }
    }

    public static void say(String string) {
        DH23Referee.ensure();
        if (DH23Referee.attached()) {
            referee.a(string);
        } else {
            DH23Access.message(string);
        }
    }
}

