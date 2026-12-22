/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.H;
import a.I;
import a.O;
import a.bu_0;
import a.c_0;
import a.p;
import patch.CollectionFragmentSystem;
import patch.GokuMuiCollectionSlot;
import patch.VegetaEgoCollectionBonus;

public final class VegetaEgoCollectionSlot {
    private VegetaEgoCollectionSlot() {
    }

    public static void publish(p p2, O o, int n2, int n3) {
        try {
            if (o != null && I.a(o, 22) == null) {
                I i = new I();
                i.fr = 22;
                i.fs = 22;
                i.ft = 17501;
                i.z = "Vegeta Ultra Ego";
                i.A = "Vegeta v\u1eadn d\u1ee5ng s\u1ee9c m\u1ea1nh Th\u1ea7n H\u1ee7y Di\u1ec7t h\u1ecdc t\u1eeb Beerus v\u00e0 th\u1ee9c t\u1ec9nh Ultra Ego tr\u00ean h\u00e0nh tinh Cereal. C\u00e0ng b\u1ecb d\u1ed3n \u00e9p, b\u1ea3n n\u0103ng chi\u1ebfn \u0111\u1ea5u c\u00e0ng m\u00e3nh li\u1ec7t.";
                i.D = (byte)5;
                i.E = 0;
                i.F = 0;
                i.H = 0;
                i.I = 0;
                i.a = new H[7];
                H h = new H(77, 5);
                h.C = 0;
                h.a = new bu_0();
                h.a.hL = "Nh\u1eadn #% s\u1ee9c \u0111\u00e1nh khi HP d\u01b0\u1edbi 30%";
                i.a[0] = h;
                for (int j = 0; j < 3; ++j) {
                    H h2 = new H(77, j == 0 ? 3 : (j == 1 ? 6 : 10));
                    h2.C = (byte)(j + 1);
                    i.a[1 + j * 2] = h2;
                    H h3 = new H(94, (j + 1) * 2);
                    h3.C = (byte)(j + 1);
                    i.a[2 + j * 2] = h3;
                }
                c_0 c_02 = new c_0();
                c_02.aB = 2102;
                c_02.aD = 2103;
                c_02.aC = 2104;
                c_02.aE = -1;
                i.G = 1;
                i.k = c_02;
                CollectionFragmentSystem.applyCard(i, 21);
                i.I = (byte)(VegetaEgoCollectionBonus.equipped() ? 1 : 0);
                i.aG();
                if (i.H > 0) {
                    ++n2;
                }
                o.b(i);
                ++n3;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        GokuMuiCollectionSlot.publish(p2, o, n2, n3);
    }
}

