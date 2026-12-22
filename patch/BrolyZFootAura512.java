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
import patch.KKRBridge;
import patch.ServerGameClock;

public final class BrolyZFootAura512 {
    private static final int INDEX = 24;
    private static final int W = 90;
    private static final int FRAME_H = 40;
    private static final int FRAMES = 4;
    private static Image foot;
    private static boolean tried;

    private BrolyZFootAura512() {
    }

    public static void drawFoot(c_0 c_02, q_0 q_02) {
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
                foot = Image.createImage((String)"/x1/collection_aura/broly_z_foot.png");
            }
            if (foot == null || foot.getWidth() != 90 || foot.getHeight() != 160) {
                return;
            }
            long l2 = ServerGameClock.nowMillis();
            if (l2 <= 0L) {
                l2 = System.currentTimeMillis();
            }
            if ((n2 = (int)(l2 / 120L % 4L)) < 0) {
                n2 += 4;
            }
            int n3 = KKRBridge.charX(c_02) - 45;
            int n4 = KKRBridge.charY(c_02) - 36;
            q_02.a.drawRegion(foot, 0, n2 * 40, 90, 40, 0, n3, n4, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

