/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.BrolyZCard505;
import patch.CollectionAuraState;
import patch.CollectionFragmentSystem;
import patch.CollectionRuleR412;
import patch.KKRBridge;
import patch.ServerGameClock;

public final class BrolyZAura510 {
    private static final int INDEX = 24;
    private static final int W = 112;
    private static final int FRAME_H = 132;
    private static final int FRAMES = 4;
    private static Image back;
    private static boolean tried;

    private BrolyZAura510() {
    }

    public static int adjustIndex(int n2, int n3) {
        return n2 == 25 ? 24 : n3;
    }

    public static boolean adjustEquipped(int n2, boolean bl2) {
        return n2 == 24 ? BrolyZCard505.equipped() : bl2;
    }

    public static void migrateIfMissing(int[] nArray, int n2) {
        try {
            if (!BrolyZCard505.equipped() || nArray == null) {
                return;
            }
            int n3 = Math.min(n2, nArray.length);
            for (int i = 0; i < n3; ++i) {
                if (nArray[i] != 24) continue;
                return;
            }
            CollectionRuleR412.afterToggle(1, 25, true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void drawBehind(c_0 c_02, q_0 q_02) {
        try {
            int n2;
            if (c_02 == null || q_02 == null || q_02.a == null) {
                return;
            }
            if (c_02 != KKRBridge.playerChar()) {
                return;
            }
            if (!BrolyZCard505.equipped()) {
                return;
            }
            if (CollectionFragmentSystem.level(24) <= 0) {
                return;
            }
            if (!CollectionAuraState.visible(c_02, 24)) {
                return;
            }
            if (!tried) {
                tried = true;
                back = Image.createImage((String)"/x1/collection_aura/broly_z_back.png");
            }
            if (back == null || back.getWidth() != 112 || back.getHeight() != 528) {
                return;
            }
            long l2 = ServerGameClock.nowMillis();
            if (l2 <= 0L) {
                l2 = System.currentTimeMillis();
            }
            if ((n2 = (int)(l2 / 160L % 4L)) < 0) {
                n2 += 4;
            }
            int n3 = KKRBridge.charX(c_02) - 56;
            int n4 = KKRBridge.charY(c_02) - 152;
            q_02.a.drawRegion(back, 0, n2 * 132, 112, 132, 0, n3, n4, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

