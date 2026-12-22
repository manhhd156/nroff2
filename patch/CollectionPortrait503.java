/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.I;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.BrolyZCollection500;

public final class CollectionPortrait503 {
    private static final int FIRST_ID = 20;
    private static final int LAST_ID = 25;
    private static final Image[] portraits = new Image[6];
    private static final boolean[] attempted = new boolean[6];

    private CollectionPortrait503() {
    }

    private static Image portrait(int n2) {
        int n3 = n2 - 20;
        if (n3 < 0 || n3 >= portraits.length) {
            return null;
        }
        if (!attempted[n3]) {
            CollectionPortrait503.attempted[n3] = true;
            try {
                CollectionPortrait503.portraits[n3] = Image.createImage((String)("/x1/collection_portraits503/icon_" + n2 + ".png"));
            }
            catch (Throwable throwable) {
                CollectionPortrait503.portraits[n3] = null;
            }
        }
        return portraits[n3];
    }

    public static void drawSlot(q_0 q_02, int n2, int n3, int n4, int n5, int n6, I i) {
        if (i != null && q_02 != null && q_02.a != null) {
            try {
                Image image = CollectionPortrait503.portrait(i.fr);
                if (image != null) {
                    q_02.a.drawImage(image, n3, n4, 3);
                    return;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        BrolyZCollection500.drawSlot(q_02, n2, n3, n4, n5, n6);
    }
}

