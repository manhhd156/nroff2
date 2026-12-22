/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.util.Random;
import patch.CollectionFragmentSystem;
import patch.GodWheelCapsule;

public final class CollectionFragmentAllWheels {
    private static final Random RNG = new Random();
    private static final int HEMATITE_ID = 1423;

    private CollectionFragmentAllWheels() {
    }

    public static int[] rollOne(int n2) {
        int[] nArray;
        if (RNG.nextInt(100) < 10) {
            return new int[]{1423, 1};
        }
        if (n2 == 3 && (nArray = CollectionFragmentSystem.rollWheelFragmentOrNull(n2)) != null) {
            return nArray;
        }
        return GodWheelCapsule.rollOne(n2);
    }
}

