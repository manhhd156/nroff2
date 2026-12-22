/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aq;
import a.bK;
import patch.BlackRoseFragmentItem;
import patch.BrolyDbsFragmentItem399;
import patch.GokuMuiFragmentItem;
import patch.MuiItemNative;

public final class bW {
    public static aq g = new aq("item template");

    public static void a(bK bK2) {
        g.put(new Short(bK2.aj), bK2);
        BlackRoseFragmentItem.onTemplateAdded(bK2);
        GokuMuiFragmentItem.onTemplateAdded(bK2);
        BrolyDbsFragmentItem399.onTemplateAdded(bK2);
    }

    public static bK a(short s) {
        if (s == 2151) {
            BrolyDbsFragmentItem399.ensureTemplate();
        }
        if (s == 2150) {
            GokuMuiFragmentItem.ensureTemplate();
        }
        if (s == 2149) {
            MuiItemNative.ensureTemplate();
        }
        return (bK)g.get(new Short(s));
    }
}

