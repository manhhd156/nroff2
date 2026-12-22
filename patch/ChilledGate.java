/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.W;
import a.a.e_0;
import a.a.r_0;
import patch.ChilledLock;
import patch.PlantInvasionQuest;

public final class ChilledGate {
    private ChilledGate() {
    }

    private static H player() {
        try {
            r_0 r_02 = r_0.a();
            return r_02 == null ? null : r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void sync(H h) {
        if (h == null) {
            return;
        }
        try {
            W.N(h);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            r_0 r_02 = r_0.a();
            if (r_02 != null) {
                r_02.fL();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean gate(int n2, int n3, H h) {
        return h != null && h.yk == 30 && h.an == 5 && n2 == 70 && n3 == 160;
    }

    public static boolean onNpcOpen(int n2, int n3) {
        H h = ChilledGate.player();
        if (ChilledGate.gate(n2, n3, h)) {
            if (h.ao <= 0) {
                h.ao = 1;
                ChilledGate.sync(h);
                ChilledLock.unlockFinalChain();
            }
            try {
                e_0.B("Bardock: Chilled \u0111ang ti\u1ebfn \u0111\u1ebfn L\u00e0ng Plant nguy\u00ean th\u1ee7y. H\u00e3y chu\u1ea9n b\u1ecb chi\u1ebfn \u0111\u1ea5u!");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return true;
        }
        return PlantInvasionQuest.onNpcOpen(n2, n3);
    }

    public static boolean onNpcSelect(int n2, int n3, int n4) {
        H h = ChilledGate.player();
        if (ChilledGate.gate(n2, n3, h)) {
            return true;
        }
        return PlantInvasionQuest.onNpcSelect(n2, n3, n4);
    }
}

