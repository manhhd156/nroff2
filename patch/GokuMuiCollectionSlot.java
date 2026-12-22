/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.H;
import a.I;
import a.O;
import a.c_0;
import a.p;
import patch.BrolyCollectionSlot396;
import patch.CollectionFragmentSystem;
import patch.GokuMuiCardBonus;

public final class GokuMuiCollectionSlot {
    private static final int CARD_ID = 23;

    private GokuMuiCollectionSlot() {
    }

    public static void publish(p p2, O o, int n2, int n3) {
        if (o == null) {
            BrolyCollectionSlot396.publish(p2, o, n2, n3);
            return;
        }
        try {
            if (I.a(o, 23) == null) {
                I i = new I();
                i.fr = 23;
                i.fs = 23;
                i.ft = 17640;
                i.z = "Goku Mastered UI";
                i.A = "Goku \u0111\u1ea1t \u0111\u1ebfn B\u1ea3n N\u0103ng V\u00f4 C\u1ef1c Ho\u00e0n Thi\u1ec7n, \u0111\u1ed1i \u0111\u1ea7u t\u1ea1i \u0110\u1ea5u Tr\u01b0\u1eddng S\u1ee9c M\u1ea1nh.\nTh\u1ebb s\u01b0u t\u1ea7m ch\u01b0a m\u1edf kh\u00f3a. M\u1ea3nh s\u01b0u t\u1ea7m v\u00e0 ch\u1ec9 s\u1ed1 s\u1ebd \u0111\u01b0\u1ee3c b\u1ed5 sung sau.";
                i.D = (byte)5;
                i.E = 0;
                i.F = 0;
                i.H = 0;
                i.I = 0;
                i.a = new H[0];
                c_0 c_02 = new c_0();
                c_02.aB = 2290;
                c_02.aD = 2291;
                c_02.aC = 2292;
                c_02.aE = -1;
                i.G = 1;
                i.k = c_02;
                CollectionFragmentSystem.applyCard(i, 22);
                GokuMuiCardBonus.configure(i);
                i.aG();
                o.b(i);
                n2 += Math.min(i.H, 1);
                ++n3;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        BrolyCollectionSlot396.publish(p2, o, n2, n3);
    }
}

