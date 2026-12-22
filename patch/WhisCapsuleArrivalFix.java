/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import patch.BeastExitGuard;
import patch.BrolyReturn401;
import patch.CapsuleLanding215;

public final class WhisCapsuleArrivalFix {
    private WhisCapsuleArrivalFix() {
    }

    public static int gateY(c_0 c_02) {
        if (BeastExitGuard.arrivalYOverride()) {
            return CapsuleLanding215.gateY(10, ba.pU);
        }
        if (c_02 == null) {
            return CapsuleLanding215.gateY(10000, ba.pU);
        }
        int n2 = ba.pU;
        if (n2 == 154 || n2 == 214) {
            return CapsuleLanding215.gateY(10, ba.pU);
        }
        return CapsuleLanding215.gateY(BrolyReturn401.arrivalGateY(c_02), ba.pU);
    }
}

