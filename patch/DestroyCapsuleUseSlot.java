/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.bK;
import patch.PetSlotRegistry;

public final class DestroyCapsuleUseSlot {
    private static final int ACTIVATION_CAPSULE = 1655;
    private static final int DESTROY_CAPSULE = 2000;

    private DestroyCapsuleUseSlot() {
    }

    public static int slotFor(bK bK2, int n2) {
        if (n2 == 1655 || n2 == 2000) {
            return 7;
        }
        return PetSlotRegistry.slotFor(bK2, n2);
    }
}

