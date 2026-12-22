/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import patch.CollectionAuraState;
import patch.CollectionCardBonus;
import patch.CollectionFragmentSystem;
import patch.CollectionRuntimeGuard;
import patch.EgoAuraGate;
import patch.KKRBridge;
import patch.ServerGameClock;

public final class BeastCollectionFootAura {
    private static final int BEAST_INDEX = 20;
    private static final int FRAMES = 8;
    private static final int FRAME_W = 122;
    private static final int FRAME_H = 124;
    private static Image aura;
    private static boolean tried;

    private BeastCollectionFootAura() {
    }

    private static boolean active(c_0 c_02) {
        if (EgoAuraGate.active()) {
            return false;
        }
        try {
            return c_02 != null && c_02 == KKRBridge.playerChar() && CollectionFragmentSystem.level(20) > 0 && CollectionCardBonus.lastEquippedIndex() == 20;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void ensureImage() {
        if (CollectionRuntimeGuard.skipBeastFootImage()) {
            return;
        }
        tried = true;
        try {
            aura = Image.createImage((String)"/x1/collection_aura/beast_foot.png");
        }
        catch (Throwable throwable) {
            aura = null;
        }
    }

    public static void drawInFront(c_0 c_02, q_0 q_02) {
        if (!BeastCollectionFootAura.active(c_02)) {
            return;
        }
        if (!CollectionAuraState.visible(c_02, 20)) {
            return;
        }
        BeastCollectionFootAura.ensureImage();
        if (aura == null || q_02 == null) {
            return;
        }
        try {
            Graphics graphics = q_02.a;
            if (graphics == null) {
                return;
            }
            int n2 = (int)(ServerGameClock.nowMillis() / 95L % 8L);
            if (n2 < 0) {
                n2 += 8;
            }
            int n3 = KKRBridge.charX(c_02);
            int n4 = KKRBridge.charY(c_02);
            graphics.drawRegion(aura, n2 * 122, 0, 122, 124, 0, n3 - 61, n4 - 109, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

