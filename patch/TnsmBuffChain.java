/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.MonkeyTailBuff;
import patch.PorungaTnsm;

public final class TnsmBuffChain {
    private TnsmBuffChain() {
    }

    public static long apply(long l2) {
        l2 = PorungaTnsm.apply(l2);
        return MonkeyTailBuff.apply(l2);
    }

    public static long applyDisciple(long l2) {
        l2 = PorungaTnsm.applyDisciple(l2);
        return MonkeyTailBuff.applyDisciple(l2);
    }
}

