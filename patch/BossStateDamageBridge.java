/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BillVegetaEgoSave;
import patch.BossPersistence;
import patch.BrolyHp214;
import patch.BrolyZPersistence215;
import patch.DH23Access;
import patch.GohanBeastWorldBoss;
import patch.GokuMuiWorldBoss;
import patch.WorldBossNativeClock;

public final class BossStateDamageBridge {
    private static long beastWriteAt;
    private static long egoWriteAt;

    private BossStateDamageBridge() {
    }

    public static synchronized void onActorDamaged(c_0 c_02) {
        int n2;
        BrolyZPersistence215.onActorDamaged(c_02);
        BrolyHp214.onActorDamaged(c_02);
        try {
            BossPersistence.onActorDamaged(c_02);
            GokuMuiWorldBoss.onActorDamaged(c_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (c_02 == null) {
            return;
        }
        try {
            n2 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return;
        }
        if (n2 != -30118 && n2 != -30402) {
            return;
        }
        long l2 = WorldBossNativeClock.nowMillis();
        if (n2 == -30118) {
            if (l2 - beastWriteAt < 1000L && l2 >= beastWriteAt) {
                return;
            }
            try {
                long l3 = DH23Access.hp(c_02);
                if (l3 > 0L && l3 <= 8000000000L && GohanBeastWorldBoss.isAlive()) {
                    Class<GohanBeastWorldBoss> clazz = GohanBeastWorldBoss.class;
                    Field field = clazz.getDeclaredField("savedHp");
                    field.setAccessible(true);
                    field.setLong(null, l3);
                    Method method = clazz.getDeclaredMethod("saveIfDue", Boolean.TYPE);
                    method.setAccessible(true);
                    method.invoke(null, Boolean.TRUE);
                    beastWriteAt = l2;
                }
            }
            catch (Throwable throwable) {}
        } else {
            if (l2 - egoWriteAt < 1000L && l2 >= egoWriteAt) {
                return;
            }
            try {
                BillVegetaEgoSave.afterTick();
                BillVegetaEgoSave.flush();
                egoWriteAt = l2;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }
}

