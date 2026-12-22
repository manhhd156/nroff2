/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.BillVegetaUltraEgoBoss;
import patch.BrolyZKiCharge215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;
import patch.EgoIntro;

public final class EgoIntroDamageMux {
    private EgoIntroDamageMux() {
    }

    public static long adjustOutgoingDamage(long l2, int n2) {
        if (n2 == -30402 && EgoIntro.playing()) {
            return 0L;
        }
        return BillVegetaUltraEgoBoss.adjustOutgoingDamage(l2, n2);
    }

    public static long adjustIncomingDamage(long l2, c_0 c_02) {
        try {
            if (c_02 != null && EgoIntro.playing() && DH23Access.z(c_02) == -30402) {
                return 0L;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        long l3 = BillVegetaUltraEgoBoss.adjustIncomingDamage(l2, c_02);
        if (c_02 != null && BrolyZWorldBoss215.isBossActor(c_02)) {
            return BrolyZKiCharge215.reduceIncoming(l3, c_02);
        }
        return l3;
    }
}

