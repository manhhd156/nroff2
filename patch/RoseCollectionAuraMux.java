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
import patch.BrolyZFootAura512;
import patch.CaptainCollectionAura;
import patch.CollectionAuraState;
import patch.CollectionCardBonus;
import patch.CollectionFragmentSystem;
import patch.CollectionRuleR412;
import patch.EgoAuraGate;
import patch.GokuMuiCardBonus;
import patch.KKRBridge;
import patch.MuiFootAura;
import patch.ServerGameClock;

public final class RoseCollectionAuraMux {
    private static final int ROSE_INDEX = 19;
    private static final int MUI_INDEX = 22;
    private static final int[] BACK_Y = new int[]{0, 298, 581, 867, 1152, 1440, 1726};
    private static final int[] BACK_H = new int[]{298, 283, 286, 285, 288, 286, 298};
    private static final int MUI_FRAMES = 4;
    private static final int MUI_FRAME_W = 90;
    private static final int MUI_FRAME_H = 124;
    private static final int MUI_HALF_W = 45;
    private static Image roseBack;
    private static Image roseFoot;
    private static boolean imageTried;
    private static Image muiBack;
    private static boolean muiTried;

    private RoseCollectionAuraMux() {
    }

    private static boolean roseActive(c_0 c_02) {
        block5: {
            block4: {
                try {
                    if (!EgoAuraGate.active()) break block4;
                    return false & CollectionRuleR412.isAuraSelected(19);
                }
                catch (Throwable throwable) {
                    return false & CollectionRuleR412.isAuraSelected(19);
                }
            }
            if (c_02 != null && c_02 == KKRBridge.playerChar()) break block5;
            return false & CollectionRuleR412.isAuraSelected(19);
        }
        return (CollectionFragmentSystem.level(19) > 0 && CollectionCardBonus.lastEquippedIndex() == 19) & CollectionRuleR412.isAuraSelected(19);
    }

    private static boolean muiActive(c_0 c_02) {
        block5: {
            block4: {
                try {
                    if (c_02 != null && c_02 == KKRBridge.playerChar()) break block4;
                    return false & CollectionRuleR412.isAuraSelected(22);
                }
                catch (Throwable throwable) {
                    return false & CollectionRuleR412.isAuraSelected(22);
                }
            }
            if (GokuMuiCardBonus.equipped()) break block5;
            return false & CollectionRuleR412.isAuraSelected(22);
        }
        return CollectionFragmentSystem.level(22) > 0 & CollectionRuleR412.isAuraSelected(22);
    }

    private static void ensureImages() {
        if (!imageTried) {
            imageTried = true;
            try {
                roseBack = Image.createImage((String)"/x1/collection_aura/aura_3_0.png");
            }
            catch (Throwable throwable) {
                roseBack = null;
            }
            try {
                roseFoot = Image.createImage((String)"/x1/collection_aura/aura_3_1.png");
            }
            catch (Throwable throwable) {
                roseFoot = null;
            }
        }
        if (!muiTried) {
            muiTried = true;
            try {
                muiBack = Image.createImage((String)"/x1/collection_aura/aura_5_0.png");
            }
            catch (Throwable throwable) {
                muiBack = null;
            }
        }
    }

    private static long now() {
        try {
            return ServerGameClock.nowMillis();
        }
        catch (Throwable throwable) {
            return System.currentTimeMillis();
        }
    }

    private static Graphics graphics(q_0 q_02) {
        try {
            return q_02 == null ? null : q_02.a;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void drawBack(q_0 q_02, int n2, int n3) {
        RoseCollectionAuraMux.ensureImages();
        Graphics graphics = RoseCollectionAuraMux.graphics(q_02);
        if (graphics == null || roseBack == null) {
            return;
        }
        int n4 = (int)(RoseCollectionAuraMux.now() / 95L % 7L);
        try {
            graphics.drawRegion(roseBack, 0, BACK_Y[n4], 724, BACK_H[n4], 0, n2 - 362, n3 - BACK_H[n4], 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void drawFoot(q_0 q_02, int n2, int n3) {
        RoseCollectionAuraMux.ensureImages();
        Graphics graphics = RoseCollectionAuraMux.graphics(q_02);
        if (graphics == null || roseFoot == null) {
            return;
        }
        int n4 = (int)(RoseCollectionAuraMux.now() / 95L % 8L);
        try {
            graphics.drawRegion(roseFoot, 0, n4 * 124, 122, 124, 0, n2 - 61, n3 - 117, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void drawMuiBack(q_0 q_02, int n2, int n3) {
        RoseCollectionAuraMux.ensureImages();
        Graphics graphics = RoseCollectionAuraMux.graphics(q_02);
        if (graphics == null || muiBack == null) {
            return;
        }
        int n4 = (int)(RoseCollectionAuraMux.now() / 110L % 4L);
        if (n4 < 0) {
            n4 += 4;
        }
        try {
            graphics.drawRegion(muiBack, 0, n4 * 124, 90, 124, 0, n2 - 45, n3 - 124, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void drawBehind(c_0 c_02, q_0 q_02) {
        if (RoseCollectionAuraMux.muiActive(c_02)) {
            if (!CollectionAuraState.visible(c_02, 22)) {
                return;
            }
            RoseCollectionAuraMux.drawMuiBack(q_02, KKRBridge.charX(c_02), KKRBridge.charY(c_02));
            return;
        }
        if (!RoseCollectionAuraMux.roseActive(c_02)) {
            CaptainCollectionAura.drawBehind(c_02, q_02);
            return;
        }
        if (!CollectionAuraState.visible(c_02, 19)) {
            return;
        }
        RoseCollectionAuraMux.drawBack(q_02, KKRBridge.charX(c_02), KKRBridge.charY(c_02));
    }

    private static void paintOriginal(c_0 c_02, q_0 q_02, int n2, int n3, int n4) {
        if (RoseCollectionAuraMux.muiActive(c_02)) {
            if (!CollectionAuraState.visible(c_02, 22)) {
                return;
            }
            return;
        }
        if (!RoseCollectionAuraMux.roseActive(c_02)) {
            CaptainCollectionAura.paint(c_02, q_02, n2, n3, n4);
            return;
        }
        if (!CollectionAuraState.visible(c_02, 19)) {
            return;
        }
        RoseCollectionAuraMux.drawFoot(q_02, KKRBridge.charX(c_02), KKRBridge.charY(c_02));
    }

    public static void paint(c_0 c_02, q_0 q_02, int n2, int n3, int n4) {
        RoseCollectionAuraMux.paintOriginal(c_02, q_02, n2, n3, n4);
        MuiFootAura.paint(c_02, q_02);
        BrolyZFootAura512.drawFoot(c_02, q_02);
    }
}

