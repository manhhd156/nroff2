/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.ba;
import a.bv_0;
import a.c_0;
import a.o_0;
import patch.ServerGameClock;

public final class PorungaPraise {
    private static bv_0 npc;
    private static long until;

    private static void cleanup() {
        O o;
        bv_0 bv_02 = npc;
        if (bv_02 != null && (o = am.var_a_O_Y) != null) {
            for (int i = 0; i < o.size(); ++i) {
                if (o.elementAt(i) != bv_02) continue;
                o.o(i);
                break;
            }
        }
        npc = null;
        until = 0L;
    }

    public static void start() {
        bv_0 bv_02;
        PorungaPraise.cleanup();
        if (ba.pU == 7 && (bv_02 = am.a((short)8)) != null) {
            o_0 o_02 = null;
            Object object = bv_0.var_a_o_0_arr_a;
            if (object != null) {
                Object object2;
                int n2;
                for (n2 = 0; n2 < ((o_0[])object).length; ++n2) {
                    object2 = object[n2];
                    if (object2 == null || ((o_0)object2).cU != 19) continue;
                    o_02 = object2;
                    break;
                }
                if (o_02 != null) {
                    object = new o_0();
                    object.cU = o_02.cU;
                    object.r = "Th\u01b0\u1ee3ng \u0110\u1ebf \u0110\u1ee9c Ti\u1ec7p";
                    object.cV = o_02.cV;
                    object.cW = o_02.cW;
                    object.cX = o_02.cX;
                    object.b = o_02.b;
                    n2 = bv_02.var_int_p + 48;
                    if (ba.pM >= 80 && n2 > ba.pM - 24) {
                        n2 = bv_02.var_int_p - 48;
                    }
                    if (am.var_a_O_Y != null) {
                        object2 = new bv_0(-1, 0, n2, bv_02.var_int_q, 0, 0);
                        ((bv_0)object2).var_a_o_0_a = object;
                        am.var_a_O_Y.b(object2);
                        npc = object2;
                        until = ServerGameClock.nowMillis() + (long)3000;
                        ((c_0)object2).a("L\u00e0m t\u1ed1t l\u1eafm t\u00ean nh\u00f3c!");
                    }
                }
            }
        }
    }

    public static void tick() {
        if (npc != null) {
            if (ba.pU != 7) {
                PorungaPraise.cleanup();
                return;
            }
            if (ServerGameClock.nowMillis() >= until) {
                PorungaPraise.cleanup();
            }
        }
    }
}

