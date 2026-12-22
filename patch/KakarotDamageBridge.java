/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;
import a.aK;
import patch.EgoHpRageBonus;
import patch.KakarotSetBonus;
import patch.PiccoloSetBonus;

public final class KakarotDamageBridge {
    public static int applyKaioPlayerCritChance(H h, int n2) {
        return PiccoloSetBonus.applyKaioPlayerCritChance(h, n2);
    }

    public static long applyOutgoingDamage(H h, long l2, aK aK2) {
        long l3 = PiccoloSetBonus.applyOutgoingDamage(h, l2, aK2);
        l3 = KakarotSetBonus.applyOutgoingDamage(h, l3, aK2);
        return EgoHpRageBonus.apply(h, l3);
    }

    public static long applyDiscipleOutgoingDamage(H h, long l2, aK aK2) {
        long l3 = w_0.applyDiscipleOutgoingDamage(h, l2, aK2);
        return KakarotSetBonus.applyDiscipleOutgoingDamage(h, l3, aK2);
    }

    public static int applyDiscipleCritChance(H h, int n2) {
        return w_0.applyKaioDiscipleCritChance(h, n2);
    }
}

