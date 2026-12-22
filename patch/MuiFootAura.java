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
import patch.CollectionFragmentSystem;
import patch.GokuMuiCardBonus;
import patch.KKRBridge;
import patch.ServerGameClock;

public final class MuiFootAura {
    private static Image sheet;
    private static boolean loaded;

    private MuiFootAura() {
    }

    public static void paint(c_0 c_02, q_0 q_02) {
        try {
            long l2;
            if (c_02 == null || q_02 == null || q_02.a == null) {
                return;
            }
            if (c_02 != KKRBridge.playerChar()) {
                return;
            }
            if (!GokuMuiCardBonus.equipped()) {
                return;
            }
            if (CollectionFragmentSystem.level(22) <= 0) {
                return;
            }
            if (!CollectionAuraState.visible(c_02, 22)) {
                return;
            }
            if (!loaded) {
                loaded = true;
                try {
                    sheet = Image.createImage((String)"/x1/collection_aura/aura_5_1.png");
                }
                catch (Throwable throwable) {
                    sheet = null;
                }
            }
            if (sheet == null) {
                return;
            }
            try {
                l2 = ServerGameClock.nowMillis();
            }
            catch (Throwable throwable) {
                l2 = System.currentTimeMillis();
            }
            int n2 = (int)(l2 / 110L % 4L);
            if (n2 < 0) {
                n2 += 4;
            }
            Graphics graphics = q_02.a;
            graphics.drawRegion(sheet, 0, n2 * 124, 90, 124, 0, KKRBridge.charX(c_02) - 45, KKRBridge.charY(c_02) - 122, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

