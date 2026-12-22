/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.GreenDragonItems;
import patch.KakarotSetBonus;
import patch.PiccoloSetBonus;

public final class SetBonusBridge {
    private SetBonusBridge() {
    }

    public static void ensureItemOptions(Object object) {
        GreenDragonItems.ensureItemOptions(object);
        KakarotSetBonus.ensureItemOptions(object);
    }

    public static void ensureActivationOptions(Object object) {
        PiccoloSetBonus.ensureActivationOptions(object);
        KakarotSetBonus.ensureActivationOptions(object);
    }

    public static void refreshOptions(Object object) {
        GreenDragonItems.refreshOptions(object);
        KakarotSetBonus.refreshOptions(object);
    }

    public static void applyNappaHp(Object object) {
        PiccoloSetBonus.applyNappaHp(object);
        KakarotSetBonus.applyStats(object);
    }
}

