/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.TierCupIdentity;
import patch.TierCupNativeCombat;

public final class TierCupNativeBootstrap {
    private TierCupNativeBootstrap() {
    }

    public static void bind(c_0 c_02, c_0 c_03, int n2, long l2, long l3, int n3, int n4, String string, int n5, int n6, int n7) {
        TierCupNativeCombat.reset();
        TierCupIdentity.ensureEquipment(c_02, n2);
    }
}

