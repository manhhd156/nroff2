/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.CDRD;
import patch.TM;

public final class CDRDInputBridge {
    private CDRDInputBridge() {
    }

    public static boolean handleInput(byte[] byArray) {
        try {
            if (CDRD.handleInput(byArray)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return TM.handleInput(byArray);
    }
}

