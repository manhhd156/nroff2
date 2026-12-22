/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.bK;
import a.bW;
import patch.BrolyZFragment504;

public final class BrolyDbsFragmentItem399 {
    public static final short ITEM_ID = 2151;
    public static final short ICON_ID = 17641;
    private static boolean registering;

    private BrolyDbsFragmentItem399() {
    }

    public static void onTemplateAdded(bK bK2) {
        if (bK2 == null) {
            return;
        }
        int n2 = bK2.aj & 0xFFFF;
        if (n2 == 1204 || n2 == 2150) {
            BrolyDbsFragmentItem399.ensureTemplate();
            BrolyZFragment504.ensureTemplate();
        }
    }

    public static synchronized void ensureTemplate() {
        if (registering) {
            return;
        }
        try {
            if (bW.g.get((short)2151) != null) {
                return;
            }
            bK bK2 = (bK)bW.g.get((short)1204);
            if (bK2 == null) {
                bK2 = (bK)bW.g.get((short)2150);
            }
            if (bK2 == null) {
                return;
            }
            registering = true;
            try {
                bK bK3 = new bK(2151, bK2.aK, bK2.aL, "M\u1ea3nh Broly DBS", "S\u1eed d\u1ee5ng \u0111\u1ec3 t\u0103ng 1 \u0111i\u1ec3m ti\u1ebfn \u0111\u1ed9 s\u01b0u t\u1ea7m Broly DBS trong S\u1ed5 s\u01b0u t\u1ea7m (100 \u0111i\u1ec3m/c\u1ea5p, t\u1ed1i \u0111a c\u1ea5p 3).", 0, bK2.tF, 17641, bK2.al, bK2.fY);
                bW.a(bK3);
            }
            finally {
                registering = false;
            }
        }
        catch (Throwable throwable) {
            registering = false;
        }
    }
}

