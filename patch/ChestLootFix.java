/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;
import patch.DH23Chest;
import patch.ShopItemFactory;

public final class ChestLootFix {
    private ChestLootFix() {
    }

    public static w_0 makeGear(int n2, int n3, int n4, int n5) {
        return ShopItemFactory.b(n2, n3, -1, 0);
    }

    public static void maybeAddCapsule(H h, int n2) {
        if (h != null) {
            if (n2 >= 7 && n2 <= 12) {
                int n3 = 1 << n2 - 7;
                DH23Chest.addStack(h, 1068, n3);
            }
            if (n2 >= 10 && n2 <= 12) {
                DH23Chest.addStack(h, 1655, 1);
            }
        }
    }

    public static int extraSlots(int n2) {
        int n3 = 0;
        if (n2 >= 7 && n2 <= 12) {
            ++n3;
        }
        if (n2 >= 10 && n2 <= 12) {
            ++n3;
        }
        return n3;
    }
}

