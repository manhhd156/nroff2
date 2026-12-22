/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.MonkeyTailBuff;
import patch.PorungaTnsm;

public final class BuffHudChain {
    private BuffHudChain() {
    }

    public static void syncHud() {
        PorungaTnsm.syncHud();
        MonkeyTailBuff.syncHud();
    }
}

