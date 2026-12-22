/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;
import patch.BadgeSystem;
import patch.DH23Chest;

public final class WoodChestBadgeBridge {
    private WoodChestBadgeBridge() {
    }

    public static boolean open(H h, w_0 w_02) {
        if (h == null || w_02 == null) {
            return DH23Chest.open(h, w_02);
        }
        int n2 = 0;
        int n3 = -1;
        int n4 = 0;
        try {
            n2 = w_02.xh;
            n3 = w_02.cG;
            n4 = w_02.L(72);
            if (n4 < 0) {
                n4 = 0;
            }
            if (n4 > 12) {
                n4 = 12;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        boolean bl2 = DH23Chest.open(h, w_02);
        if (bl2 && n3 == 570 && n2 > 0) {
            boolean bl3 = false;
            try {
                bl3 = w_02.cG != n3 || w_02.xh < n2;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (bl3) {
                try {
                    BadgeSystem.onWoodChestOpened(n4);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        return bl2;
    }
}

