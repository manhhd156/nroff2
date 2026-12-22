/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.aa;
import a.am;
import a.bv_0;
import a.d_0;
import patch.KKRBridge;

public final class KaioTravel {
    private static int state;

    private KaioTravel() {
    }

    public static void onOpen(int n2, int n3) {
        state = 0;
    }

    public static boolean handle(int n2, int n3, int n4) {
        block1: {
            block5: {
                block4: {
                    block3: {
                        block2: {
                            if (n2 != 20 || n3 != 48) break block1;
                            if (state != 0) break block2;
                            if (n4 == 3) {
                                state = 1;
                                KaioTravel.show();
                                return true;
                            }
                            break block1;
                        }
                        state = 0;
                        if (n4 == 0) break block3;
                        if (n4 == 1) break block4;
                        break block5;
                    }
                    aa.d(50, 200, 336);
                    return true;
                }
                KKRBridge.capsuleTravel(45, 295, 5);
                return true;
            }
            return true;
        }
        return false;
    }

    private static void show() {
        bv_0 bv_02 = KaioTravel.findNpc(20);
        if (bv_02 != null) {
            am.a(new String[]{"\u0110\u1ebfn\nTh\u00e1nh \u0111\u1ecba\nKaio", "Tr\u1edf v\u1ec1\nTh\u1ea7n \u0111i\u1ec7n"}, bv_02);
            d_0.a_d_0_a("Con mu\u1ed1n \u0111i \u0111\u00e2u?", 100000, bv_02);
        }
    }

    private static bv_0 findNpc(int n2) {
        for (int i = 0; i < am.var_a_O_Y.size(); ++i) {
            bv_0 bv_02 = (bv_0)am.var_a_O_Y.elementAt(i);
            if (bv_02 == null || bv_02.var_a_o_0_a == null || bv_02.var_a_o_0_a.cU != n2) continue;
            return bv_02;
        }
        return null;
    }
}

