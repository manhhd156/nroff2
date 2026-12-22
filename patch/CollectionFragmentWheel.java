/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.CollectionFragmentSystem;
import patch.WheelVipPatch;

public final class CollectionFragmentWheel {
    private CollectionFragmentWheel() {
    }

    public static int[] rollOne(int n2) {
        int[] nArray = CollectionFragmentSystem.rollWheelFragmentOrNull(n2);
        if (nArray != null) {
            return nArray;
        }
        return WheelVipPatch.rollOne(n2);
    }
}

