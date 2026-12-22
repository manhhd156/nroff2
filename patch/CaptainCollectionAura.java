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
import patch.AuraConfig;
import patch.CollectionAuraState;
import patch.CollectionCardBonus;
import patch.CollectionRuntimeGuard;
import patch.EgoAuraGate;
import patch.KKRBridge;
import patch.RoseBossAura;
import patch.ServerGameClock;

public final class CaptainCollectionAura {
    private static final int CAPTAIN_INDEX = 16;
    private static final int PORUNGA_INDEX = 17;
    private static final int OOZARU_INDEX = 18;
    private static final int EGO_INDEX = 21;
    private static final int EGO_BACK_W = 122;
    private static final int EGO_BACK_FRAME_H = 124;
    private static final int EGO_BACK_HALF_W = 61;
    private static final int EGO_BACK_FRAMES = 28;
    private static Image captainBack;
    private static Image captainFoot;
    private static Image porungaBack;
    private static Image oozaruLv1Back;
    private static Image oozaruLv2Back;
    private static Image oozaruLv2Foot;
    private static Image oozaruLv3Back;
    private static Image oozaruLv3Foot;
    private static Image egoFoot;
    private static Image egoBack;
    private static boolean egoTried;
    private static boolean imageTried;

    private CaptainCollectionAura() {
    }

    private static boolean isMainPlayer(c_0 c_02) {
        try {
            return c_02 != null && c_02 == KKRBridge.playerChar();
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int selectedAuraIndex(c_0 c_02) {
        if (!CaptainCollectionAura.isMainPlayer(c_02)) {
            return -1;
        }
        try {
            if (EgoAuraGate.active()) {
                return 21;
            }
            int n2 = CollectionCardBonus.lastEquippedIndex();
            if (n2 != 16 && n2 != 17 && n2 != 18 && n2 != 21) {
                return -1;
            }
            if (CollectionAuraState.eligibleAuraLevel(n2) <= 0) {
                return -1;
            }
            return n2;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    public static boolean captainActive(c_0 c_02) {
        return CaptainCollectionAura.selectedAuraIndex(c_02) == 16;
    }

    public static boolean porungaActive(c_0 c_02) {
        return CaptainCollectionAura.selectedAuraIndex(c_02) == 17;
    }

    public static boolean oozaruActive(c_0 c_02) {
        return CaptainCollectionAura.selectedAuraIndex(c_02) == 18;
    }

    public static boolean activeFor(c_0 c_02) {
        return CaptainCollectionAura.selectedAuraIndex(c_02) >= 0;
    }

    private static int oozaruLevel(c_0 c_02) {
        try {
            return CaptainCollectionAura.oozaruActive(c_02) ? CollectionAuraState.eligibleAuraLevel(18) : 0;
        }
        catch (Throwable throwable) {
            return 0;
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

    private static void ensureImages() {
        if (!egoTried) {
            egoTried = true;
            try {
                egoFoot = Image.createImage((String)"/x1/collection_aura/aura_4_0.png");
            }
            catch (Throwable throwable) {
                egoFoot = null;
            }
            try {
                egoBack = Image.createImage((String)"/x1/collection_aura/aura_4_1.png");
            }
            catch (Throwable throwable) {
                egoBack = null;
            }
        }
        if (imageTried || CollectionRuntimeGuard.skipCaptainImage()) {
            return;
        }
        imageTried = true;
        try {
            captainBack = Image.createImage((String)"/x1/collection_aura/aura_0_0.png");
        }
        catch (Throwable throwable) {
            captainBack = null;
        }
        try {
            captainFoot = Image.createImage((String)"/x1/collection_aura/aura_0_1.png");
        }
        catch (Throwable throwable) {
            captainFoot = null;
        }
        try {
            porungaBack = Image.createImage((String)"/x1/collection_aura/aura_1_0.png");
        }
        catch (Throwable throwable) {
            porungaBack = null;
        }
        try {
            oozaruLv1Back = Image.createImage((String)"/x1/collection_aura/aura_2_0.png");
        }
        catch (Throwable throwable) {
            oozaruLv1Back = null;
        }
        try {
            oozaruLv2Back = Image.createImage((String)"/x1/collection_aura/aura_2_1.png");
        }
        catch (Throwable throwable) {
            oozaruLv2Back = null;
        }
        try {
            oozaruLv2Foot = Image.createImage((String)"/x1/collection_aura/aura_2_2.png");
        }
        catch (Throwable throwable) {
            oozaruLv2Foot = null;
        }
        try {
            oozaruLv3Back = Image.createImage((String)"/x1/collection_aura/aura_2_3.png");
        }
        catch (Throwable throwable) {
            oozaruLv3Back = null;
        }
        try {
            oozaruLv3Foot = Image.createImage((String)"/x1/collection_aura/aura_2_4.png");
        }
        catch (Throwable throwable) {
            oozaruLv3Foot = null;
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

    public static void drawBehind(c_0 c_02, q_0 q_02) {
        int n2 = CaptainCollectionAura.selectedAuraIndex(c_02);
        if (n2 < 0 || q_02 == null) {
            return;
        }
        if (!CollectionAuraState.visible(c_02, n2)) {
            return;
        }
        CaptainCollectionAura.ensureImages();
        Graphics graphics = CaptainCollectionAura.graphics(q_02);
        if (graphics == null) {
            return;
        }
        try {
            int n3 = KKRBridge.charX(c_02);
            int n4 = KKRBridge.charY(c_02);
            if (n2 == 17) {
                if (porungaBack == null) {
                    return;
                }
                int n5 = ai_0.jW / 3 & 3;
                graphics.drawRegion(porungaBack, 0, n5 * 96, 78, 96, 0, n3 - 36, n4 - 96, 20);
                return;
            }
            if (n2 == 16) {
                if (captainBack == null) {
                    return;
                }
                int n6 = ai_0.jW / 3 & 3;
                graphics.drawRegion(captainBack, 0, n6 * 80, 80, 80, 0, n3 - 40, n4 - 84, 20);
                return;
            }
            if (n2 == 18) {
                Image image;
                int n7 = CaptainCollectionAura.oozaruLevel(c_02);
                int n8 = (ai_0.jW / 3 % 8 + 8) % 8;
                Image image2 = n7 <= 1 ? oozaruLv1Back : (image = n7 == 2 ? oozaruLv2Back : oozaruLv3Back);
                if (image != null) {
                    graphics.drawRegion(image, 0, n8 * 124, 122, 124, 0, n3 - 61, n4 - 124, 20);
                }
                return;
            }
            if (n2 == 21) {
                if (egoBack == null) {
                    return;
                }
                int n9 = (int)(CaptainCollectionAura.now() / 95L % 28L);
                graphics.drawRegion(egoBack, 0, n9 * 124, 122, 124, 0, n3 - 61, n4 - 124, 20);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void drawFrontFoot(c_0 c_02, Graphics graphics, int n2) {
        if (c_02 == null || graphics == null) {
            return;
        }
        try {
            int n3 = KKRBridge.charX(c_02);
            int n4 = KKRBridge.charY(c_02);
            if (n2 == 16) {
                if (captainFoot == null) {
                    return;
                }
                int n5 = ai_0.jW / 3 & 3;
                graphics.drawRegion(captainFoot, 0, n5 * 32, 32, 32, 0, n3 - 16, n4 - 27, 20);
                return;
            }
            if (n2 == 18) {
                Image image;
                int n6 = CaptainCollectionAura.oozaruLevel(c_02);
                if (n6 < 2) {
                    return;
                }
                int n7 = (ai_0.jW / 3 % 8 + 8) % 8;
                Image image2 = image = n6 == 2 ? oozaruLv2Foot : oozaruLv3Foot;
                if (image != null) {
                    graphics.drawRegion(image, 0, n7 * 124, 122, 124, 0, n3 - 61, n4 - 119, 20);
                }
                return;
            }
            if (n2 == 21) {
                if (egoFoot == null) {
                    return;
                }
                int n8 = (ai_0.jW / 3 % 24 + 24) % 24;
                graphics.drawRegion(egoFoot, 0, n8 * 40, 80, 40, 0, n3 - 40, n4 - 32, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static int a(c_0 c_02, int n2) {
        return AuraConfig.int_a(c_02, n2);
    }

    public static long renderPower(c_0 c_02) {
        return AuraConfig.renderPower(c_02);
    }

    public static void paint(c_0 c_02, q_0 q_02, int n2, int n3, int n4) {
        int n5 = CaptainCollectionAura.selectedAuraIndex(c_02);
        if (n5 >= 0) {
            if (!CollectionAuraState.visible(c_02, n5)) {
                return;
            }
            CaptainCollectionAura.ensureImages();
            CaptainCollectionAura.drawFrontFoot(c_02, CaptainCollectionAura.graphics(q_02), n5);
            return;
        }
        RoseBossAura.paint(c_02, q_02, n2, n3, n4);
    }
}

