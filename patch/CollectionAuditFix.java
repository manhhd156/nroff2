/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.H;
import a.bu_0;
import patch.CollectionFragmentSystem;
import patch.GokuMuiCardBonus;

public final class CollectionAuditFix {
    private CollectionAuditFix() {
    }

    public static int muiEquippedDodgeTier() {
        try {
            if (!GokuMuiCardBonus.equipped()) {
                return 0;
            }
            int n2 = CollectionFragmentSystem.level(22);
            return n2 < 0 ? 0 : (n2 > 3 ? 3 : n2);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static H[] roseOptions() {
        H[] hArray = new H[6];
        hArray[0] = CollectionAuditFix.option(204, 10, 0);
        bu_0 bu_02 = new bu_0();
        bu_02.ui = 204;
        bu_02.hL = "S\u00e1t th\u01b0\u01a1ng l\u00ean Boss +#%";
        hArray[0].a = bu_02;
        hArray[1] = CollectionAuditFix.option(50, 4, 1);
        hArray[2] = CollectionAuditFix.option(14, 5, 2);
        hArray[3] = CollectionAuditFix.option(50, 6, 3);
        hArray[4] = CollectionAuditFix.option(14, 3, 3);
        hArray[5] = CollectionAuditFix.option(103, 8, 3);
        return hArray;
    }

    private static H option(int n2, int n3, int n4) {
        H h = new H(n2, n3);
        h.C = (byte)n4;
        return h;
    }
}

