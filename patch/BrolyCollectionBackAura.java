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
import patch.BrolyCollection397;
import patch.BrolyZAura510;
import patch.CollectionAuraState;
import patch.KKRBridge;
import patch.ServerGameClock;

public final class BrolyCollectionBackAura {
    private static final int BACK_W = 96;
    private static final int BACK_H = 110;
    private static final int FOOT_W = 90;
    private static final int FOOT_H = 124;
    private static Image backSheet;
    private static Image footSheet;
    private static boolean backAttempted;
    private static boolean footAttempted;

    private BrolyCollectionBackAura() {
    }

    public static void drawBehind(c_0 c_02, q_0 q_02) {
        BrolyZAura510.drawBehind(c_02, q_02);
        try {
            int n2;
            if (c_02 == null || c_02 != KKRBridge.playerChar()) {
                return;
            }
            if (!BrolyCollection397.unlocked() || !BrolyCollection397.equipped()) {
                return;
            }
            if (!CollectionAuraState.visible(c_02, 23)) {
                return;
            }
            if (q_02 == null || q_02.a == null) {
                return;
            }
            if (!backAttempted) {
                backAttempted = true;
                try {
                    backSheet = Image.createImage((String)"/x1/collection_aura/broly_back.png");
                }
                catch (Throwable throwable) {
                    backSheet = null;
                }
            }
            if (!footAttempted) {
                footAttempted = true;
                try {
                    footSheet = Image.createImage((String)"/x1/collection_aura/broly_foot.png");
                }
                catch (Throwable throwable) {
                    footSheet = null;
                }
            }
            if (backSheet == null && footSheet == null) {
                return;
            }
            long l2 = ServerGameClock.nowMillis();
            if (l2 <= 0L) {
                l2 = System.currentTimeMillis();
            }
            Graphics graphics = q_02.a;
            int n3 = KKRBridge.charX(c_02);
            int n4 = KKRBridge.charY(c_02);
            if (backSheet != null) {
                n2 = (int)(l2 / 150L % 5L);
                if (n2 < 0) {
                    n2 += 5;
                }
                graphics.drawRegion(backSheet, 0, n2 * 110, 96, 110, 0, n3 - 48, n4 - 110, 20);
            }
            if (footSheet != null) {
                n2 = (int)(l2 / 120L % 5L);
                if (n2 < 0) {
                    n2 += 5;
                }
                graphics.drawRegion(footSheet, 0, n2 * 124, 90, 124, 0, n3 - 45, n4 - 110, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

