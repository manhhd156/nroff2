/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.bK;
import a.bW;

public final class BrolyZFragment504 {
    public static final short ITEM_ID = 2152;
    public static final short ICON_ID = 17642;
    private static boolean registering;

    private BrolyZFragment504() {
    }

    public static synchronized void ensureTemplate() {
        if (registering) {
            return;
        }
        try {
            if (bW.a((short)2152) != null) {
                return;
            }
            bK bK2 = bW.a((short)2151);
            if (bK2 == null) {
                bK2 = bW.a((short)1204);
            }
            if (bK2 == null) {
                return;
            }
            registering = true;
            bK bK3 = new bK(2152, bK2.aK, bK2.aL, "M\u1ea3nh Broly Z", "S\u1eed d\u1ee5ng \u0111\u1ec3 t\u0103ng 1 \u0111i\u1ec3m ti\u1ebfn \u0111\u1ed9 s\u01b0u t\u1ea7m Broly Z trong S\u1ed5 s\u01b0u t\u1ea7m (100 \u0111i\u1ec3m/c\u1ea5p, t\u1ed1i \u0111a c\u1ea5p 3).", 0, bK2.tF, 17642, bK2.al, bK2.fY);
            bW.a(bK3);
        }
        catch (Throwable throwable) {
        }
        finally {
            registering = false;
        }
    }

    public static int fragmentOrMinus1(int n2) {
        return n2 == 2152 ? 24 : -1;
    }
}

