/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.DH23Access;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;

public final class EgoDragonLightHit {
    private EgoDragonLightHit() {
    }

    public static int mapChoice(int n2) {
        return n2 == 3 ? 6 : (n2 == 4 ? 7 : n2);
    }

    public static void hit(c_0 c_02, c_0 c_03, int n2, int n3) {
        boolean bl2;
        if (c_02 == null || c_03 == null) {
            return;
        }
        int n4 = EgoLightCombat.currentMoveForTest();
        boolean bl3 = bl2 = n4 == 6 && (n3 == 3 || n3 == 4) || n4 == 7 && n3 == 1 || n4 == 8 && (n3 == 4 || n3 == 5 || n3 == 6);
        if (!bl2) {
            return;
        }
        try {
            if (DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L) {
                return;
            }
            int n5 = DH23Access.x(c_03) - DH23Access.x(c_02);
            int n6 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
            if (Math.abs(n5) > 50 || Math.abs(n6) > 46 || n5 * n2 < -8) {
                return;
            }
            DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

