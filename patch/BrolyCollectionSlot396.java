/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.H;
import a.I;
import a.O;
import a.c_0;
import a.p;
import patch.BrolyCollection397;
import patch.BrolyZCollection500;
import patch.CollectionFragmentSystem;

public final class BrolyCollectionSlot396 {
    public static final int CARD_ID = 24;

    private BrolyCollectionSlot396() {
    }

    public static void publish(p p2, O o, int n2, int n3) {
        if (o != null) {
            try {
                if (I.a(o, 24) == null) {
                    I i = new I();
                    i.fr = 24;
                    i.fs = 24;
                    i.ft = 291;
                    i.z = "Broly DBS";
                    i.A = "Broly DBS - chi\u1ebfn binh Saiyan cu\u1ed3ng n\u1ed9 tr\u00ean h\u00e0nh tinh Vampa.\nTh\u1ebb s\u01b0u t\u1ea7m \u0111ang ch\u1edd m\u1edf kh\u00f3a. M\u1ea3nh s\u01b0u t\u1ea7m v\u00e0 ch\u1ec9 s\u1ed1 s\u1ebd \u0111\u01b0\u1ee3c b\u1ed5 sung sau.";
                    i.D = (byte)5;
                    i.E = 0;
                    i.F = 0;
                    i.H = 0;
                    i.I = 0;
                    i.a = new H[0];
                    c_0 c_02 = new c_0();
                    c_02.aB = 291;
                    c_02.aD = 292;
                    c_02.aC = 293;
                    c_02.aE = -1;
                    i.G = 1;
                    i.k = c_02;
                    I i2 = i;
                    CollectionFragmentSystem.applyCard(i2, 23);
                    BrolyCollection397.configure(i2);
                    i2.aG();
                    o.b(i);
                    n2 += Math.min(i.H, 1);
                    ++n3;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        BrolyZCollection500.publish(p2, o, n2, n3);
    }
}

