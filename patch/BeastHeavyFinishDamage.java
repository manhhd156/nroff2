/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.DH23Access;
import patch.GohanBeastWorldBoss;

public final class BeastHeavyFinishDamage {
    private BeastHeavyFinishDamage() {
    }

    public static void apply(Object object) {
        if (!(object instanceof c_0)) {
            return;
        }
        try {
            c_0 c_02 = (c_0)object;
            if (DH23Access.hp(c_02) > 0L) {
                DH23Access.damage(c_02, GohanBeastWorldBoss.rollBaseDamage());
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

