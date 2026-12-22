/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.bK;
import a.bW;

public final class GokuMuiFragmentItem {
    public static final short ITEM_ID = 2150;
    public static final short ICON_ID = 17640;
    private static boolean registering;

    private GokuMuiFragmentItem() {
    }

    public static boolean validProgress23(byte[] byArray) {
        if (byArray == null || byArray.length != 52) {
            return false;
        }
        int n2 = (byArray[0] & 0xFF) << 24 | (byArray[1] & 0xFF) << 16 | (byArray[2] & 0xFF) << 8 | byArray[3] & 0xFF;
        return n2 == 1129270352 && (byArray[4] & 0xFF) == 1 && (byArray[5] & 0xFF) == 23;
    }

    public static void onTemplateAdded(bK bK2) {
        if (bK2 != null && (bK2.aj & 0xFFFF) == 1204) {
            GokuMuiFragmentItem.ensureTemplate();
        }
    }

    public static synchronized void ensureTemplate() {
        if (registering) {
            return;
        }
        try {
            if (bW.g.get(new Short(2150)) != null) {
                return;
            }
            bK bK2 = (bK)bW.g.get(new Short(1204));
            if (bK2 == null) {
                return;
            }
            registering = true;
            bK bK3 = new bK(2150, bK2.aK, bK2.aL, "M\u1ea3nh Goku Mastered UI", "S\u1eed d\u1ee5ng \u0111\u1ec3 t\u0103ng 1 \u0111i\u1ec3m ti\u1ebfn \u0111\u1ed9 s\u01b0u t\u1ea7m Goku Mastered UI trong S\u1ed5 s\u01b0u t\u1ea7m (100 \u0111i\u1ec3m/c\u1ea5p, t\u1ed1i \u0111a c\u1ea5p 3).", 0, bK2.tF, 17640, bK2.al, bK2.fY);
            bW.a(bK3);
        }
        catch (Throwable throwable) {
        }
        finally {
            registering = false;
        }
    }
}

