/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.af;
import a.ba;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.BrolyIntro214;
import patch.BrolyZIntro215;
import patch.NewPlanetVegeta215;

public final class BrolyBackground {
    private static Image ice;
    private static boolean warned;

    private BrolyBackground() {
    }

    public static void draw(q_0 q_02) {
        block5: {
            NewPlanetVegeta215.draw(q_02);
            BrolyZIntro215.drawPlaceholderWorld(q_02);
            if (ba.pU != 214 || q_02 == null) {
                return;
            }
            if (ice == null && (ice = af.c("/mapBackGround/594.png")) == null) {
                try {
                    ice = Image.createImage((String)"/x1/mapBackGround/594.png");
                }
                catch (Throwable throwable) {
                    if (warned) break block5;
                    System.err.println("[Map214] Failed to load background /x1/mapBackGround/594.png: " + throwable);
                    warned = true;
                }
            }
        }
        if (ice != null) {
            q_02.a(ice, 0, -24, 20);
        }
        BrolyIntro214.drawWorld(q_02);
    }
}

