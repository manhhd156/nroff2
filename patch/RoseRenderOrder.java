/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.q_0;
import patch.BlackRoseBoss;

public final class RoseRenderOrder {
    private RoseRenderOrder() {
    }

    public static boolean deferFull(c_0 c_02, q_0 q_02) {
        return c_02 != null && q_02 != null && BlackRoseBoss.hasRoseCostume(c_02);
    }
}

