/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.BadgeSystem;
import patch.BadgeUI;
import patch.KKRBridge;

public final class BadgeMissingDataGuard {
    private BadgeMissingDataGuard() {
    }

    private static int effectByOwnedRow(int n2) {
        if (n2 == 948) {
            return 240;
        }
        if (n2 == 949) {
            return 242;
        }
        if (n2 == 950) {
            return 243;
        }
        return -1;
    }

    public static boolean block(Object object) {
        try {
            int n2 = BadgeUI.rowKey(object);
            int n3 = BadgeMissingDataGuard.effectByOwnedRow(n2);
            if (n3 < 0) {
                return false;
            }
            if (BadgeSystem.activeEffectForRender() == n3) {
                return false;
            }
            KKRBridge.msg("Thi\u1ebfu data effect n\u00ean ch\u01b0a c\u00f3 render danh hi\u1ec7u n\u00e0y nh\u00e9");
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}

