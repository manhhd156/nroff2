/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.bK;
import a.bW;

public final class MuiItemNative {
    private static boolean registering;

    private MuiItemNative() {
    }

    public static void ensureTemplate() {
        if (registering) {
            return;
        }
        try {
            Object v = bW.g.get(new Short(2149));
            if (v != null) {
                return;
            }
            registering = true;
            bK bK2 = new bK(2149, 5, 3, "Goku Ultra Instinct (MUI)", "C\u1ea3i trang Goku B\u1ea3n N\u0103ng V\u00f4 C\u1ef1c ho\u00e0n thi\u1ec7n.", 0, 0, 17631, 2290, false);
            bW.a(bK2);
        }
        catch (Throwable throwable) {
        }
        finally {
            registering = false;
        }
    }
}

