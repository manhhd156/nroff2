/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.q_0;
import javax.microedition.lcdui.Image;

public final class BeastSkillSixCinematicDraw {
    private BeastSkillSixCinematicDraw() {
    }

    public static void draw(q_0 q_02, Image image, int n2, int n3, int n4, int n5) {
        if (image == null) {
            return;
        }
        if (n5 < 0) {
            int n6 = image.getWidth();
            int n7 = image.getHeight();
            q_02.a(image, 0, 0, n6, n7, 2, n2 - n6 / 2, n3 - n7 / 2, 20);
        } else {
            q_02.a(image, n2, n3, n4);
        }
    }
}

