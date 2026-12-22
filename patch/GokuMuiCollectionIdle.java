/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.q_0;
import javax.microedition.lcdui.Image;
import patch.ServerGameClock;

public final class GokuMuiCollectionIdle {
    private static Image sheet;
    private static boolean attempted;

    private GokuMuiCollectionIdle() {
    }

    public static boolean draw(q_0 q_02, int n2, int n3) {
        if (q_02 == null || q_02.a == null) {
            return false;
        }
        if (!attempted) {
            attempted = true;
            try {
                sheet = Image.createImage((String)"/x1/gokuui_z/Parado.png");
                if (sheet.getWidth() != 400 || sheet.getHeight() != 100) {
                    sheet = null;
                }
            }
            catch (Throwable throwable) {
                sheet = null;
            }
        }
        if (sheet == null) {
            return false;
        }
        try {
            long l2;
            try {
                l2 = ServerGameClock.nowMillis();
            }
            catch (Throwable throwable) {
                l2 = System.currentTimeMillis();
            }
            int n4 = (int)(l2 / 180L % 4L);
            if (n4 < 0) {
                n4 += 4;
            }
            q_02.a.drawRegion(sheet, n4 * 100, 0, 100, 100, 0, n2 - 50, n3 - 90, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}

