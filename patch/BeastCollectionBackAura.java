/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import patch.BrolyCollectionBackAura;
import patch.CollectionAuraState;
import patch.CollectionCardBonus;
import patch.CollectionRuntimeGuard;
import patch.KKRBridge;

public final class BeastCollectionBackAura {
    private static final int[] BOB = new int[]{0, -1, -2, -1, 0, 1, 0, -1};
    private static final int FRAME_Y = 0;
    private static final int FRAME_H = 298;
    private static final int FRAME_W = 724;
    private static final int HALF_W = 362;
    private static final int BASE_Y_EXTRA = 0;
    private static Image back;
    private static boolean tried;

    private BeastCollectionBackAura() {
    }

    private static boolean active(c_0 c_02) {
        try {
            return c_02 != null && c_02 == KKRBridge.playerChar() && CollectionAuraState.beastBackLevel(20) > 0 && CollectionCardBonus.lastEquippedIndex() == 20;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void ensureImage() {
        if (CollectionRuntimeGuard.skipBeastBackImage()) {
            return;
        }
        tried = true;
        try {
            back = Image.createImage((String)"/x1/collection_aura/beast_back.png");
        }
        catch (Throwable throwable) {
            back = null;
        }
    }

    public static void drawBehind(c_0 c_02, q_0 q_02) {
        BrolyCollectionBackAura.drawBehind(c_02, q_02);
        try {
            if (!BeastCollectionBackAura.active(c_02)) {
                return;
            }
            if (!CollectionAuraState.visible(c_02, 20)) {
                return;
            }
            BeastCollectionBackAura.ensureImage();
            if (back == null || q_02 == null) {
                return;
            }
            Graphics graphics = q_02.a;
            if (graphics == null) {
                return;
            }
            int n2 = KKRBridge.charX(c_02);
            int n3 = KKRBridge.charY(c_02);
            int n4 = ai_0.jW / 3 & 7;
            int n5 = BOB[n4];
            graphics.drawRegion(back, 0, 0, 724, 298, 0, n2 - 362, n3 - 298 + 0 + n5, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

