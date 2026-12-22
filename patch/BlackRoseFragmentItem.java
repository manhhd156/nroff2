/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.bK;
import a.bW;

public final class BlackRoseFragmentItem {
    public static final int ITEM_ID = 2100;
    public static final int ICON_ID = 17246;
    public static final int CARD_INDEX = 19;
    private static final int SOURCE_FRAGMENT_ID = 1204;

    private BlackRoseFragmentItem() {
    }

    public static void onTemplateAdded(bK bK2) {
        if (bK2 == null || (bK2.aj & 0xFFFF) != 1204) {
            return;
        }
        short s = 2100;
        if (bW.a(s) != null) {
            return;
        }
        bK bK3 = new bK(s, bK2.aK, bK2.aL, "M\u1ea3nh Black Goku Rose", "D\u00f9ng \u0111\u1ec3 t\u0103ng ti\u1ebfn \u0111\u1ed9 s\u01b0u t\u1ea7m Black Goku Rose.", 0, bK2.tF, 17246, bK2.al, bK2.fY);
        bW.g.put(new Short(s), bK3);
        short s2 = 2101;
        if (bW.a(s2) == null) {
            bK bK4 = new bK(s2, bK2.aK, bK2.aL, "M\u1ea3nh Gohan Beast", "D\u00f9ng \u0111\u1ec3 t\u0103ng ti\u1ebfn \u0111\u1ed9 s\u01b0u t\u1ea7m Gohan Beast.", 0, bK2.tF, 17248, bK2.al, bK2.fY);
            bW.g.put(new Short(s2), bK4);
        }
    }
}

