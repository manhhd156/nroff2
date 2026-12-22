/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.af;
import a.bP;
import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.BadgeNativeEffect;
import patch.BadgeSystem;
import patch.KKRBridge;

public final class BadgeRender {
    private static int cachedEffect = Integer.MIN_VALUE;
    private static int cachedFrame = -1;
    private static int cachedScale = -1;
    private static Image cachedImage;

    private BadgeRender() {
    }

    private static boolean supported(int n2) {
        switch (n2) {
            case 218: 
            case 219: 
            case 220: 
            case 221: 
            case 222: 
            case 223: 
            case 224: 
            case 225: 
            case 226: 
            case 228: 
            case 247: 
            case 253: 
            case 256: {
                return true;
            }
        }
        return false;
    }

    private static int frameCount(int n2) {
        switch (n2) {
            case 226: {
                return 8;
            }
            case 247: {
                return 4;
            }
            case 253: {
                return 6;
            }
            case 256: {
                return 6;
            }
        }
        return 1;
    }

    private static int frameDelay(int n2) {
        switch (n2) {
            case 253: {
                return 145;
            }
            case 256: {
                return 135;
            }
        }
        return 130;
    }

    private static Image load(int n2, int n3) {
        int n4 = q_0.fT;
        if (n4 < 1 || n4 > 4) {
            n4 = 1;
        }
        if (n2 == cachedEffect && n3 == cachedFrame && n4 == cachedScale) {
            return cachedImage;
        }
        cachedEffect = n2;
        cachedFrame = n3;
        cachedScale = n4;
        cachedImage = null;
        try {
            cachedImage = BadgeRender.frameCount(n2) > 1 ? af.c("/badge_anim/" + n2 + "/" + n3 + ".png") : af.c("/badge_titles/" + n2 + ".png");
        }
        catch (Throwable throwable) {
            cachedImage = null;
        }
        return cachedImage;
    }

    public static void draw(c_0 c_02, q_0 q_02, int n2) {
        try {
            Image image;
            if (c_02 == null || q_02 == null || c_02 != KKRBridge.playerChar()) {
                return;
            }
            try {
                if (BadgeSystem.activeEffectForRender() == 229) {
                    BadgeNativeEffect.sync(229, c_02);
                    return;
                }
                BadgeNativeEffect.clearIfNeeded();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            int n3 = BadgeSystem.activeEffectForRender();
            if (!BadgeRender.supported(n3)) {
                return;
            }
            int n4 = 8;
            try {
                if (bP.k != null) {
                    n4 = bP.k.z();
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            int n5 = KKRBridge.charX(c_02);
            int n6 = KKRBridge.charY(c_02) - n2 - n4 - 3;
            int n7 = BadgeRender.frameCount(n3);
            int n8 = 0;
            if (n7 > 1) {
                n8 = (int)(System.currentTimeMillis() / (long)BadgeRender.frameDelay(n3) % (long)n7);
            }
            if ((image = BadgeRender.load(n3, n8)) == null) {
                return;
            }
            q_02.a(image, n5, n6, 33);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

