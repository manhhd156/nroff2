/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BrolyBattleStats395;
import patch.DH23Access;
import patch.GiantApeBoss;
import patch.GohanBeastWorldBoss;
import patch.RabbitWorldBossHub;
import patch.RoamingMiniBoss;
import patch.WolfHerculeBoss;

public final class WorldBossBalance {
    private static final int[] IDS = new int[]{-30003, -30002, -30001, -30010, -30011, -30012, -30103, -30102, -30101, -30202, -30201};
    private static final int[] ARMOR = new int[IDS.length];
    private static final int[] REDUCE = new int[IDS.length];

    private WorldBossBalance() {
    }

    private static int index(int n2) {
        for (int i = 0; i < IDS.length; ++i) {
            if (IDS[i] != n2) continue;
            return i;
        }
        return -1;
    }

    private static boolean eligible(int n2) {
        return WorldBossBalance.index(n2) >= 0;
    }

    public static long adjustDamage(long l2, int n2, c_0 c_02) {
        l2 = GohanBeastWorldBoss.adjustDamage(l2, n2, c_02);
        if (RoamingMiniBoss.isMiniId(n2)) {
            return RoamingMiniBoss.adjustDamage(l2, n2, c_02);
        }
        if (n2 == -30117) {
            return 1000L;
        }
        if (n2 == -30116) {
            return GiantApeBoss.damageToPlayer(c_02);
        }
        if (RabbitWorldBossHub.isRabbitId(n2)) {
            return RabbitWorldBossHub.adjustDamage(l2, n2, c_02);
        }
        if (!WorldBossBalance.eligible(n2)) {
            return l2;
        }
        long l3 = 0L;
        try {
            c_0 c_03 = DH23Access.player();
            if (c_03 != null) {
                l3 = DH23Access.maxHp(c_03);
            }
            if (l3 <= 0L && c_02 != null) {
                l3 = DH23Access.maxHp(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (l3 <= 0L) {
            return l2;
        }
        int n3 = 1000 + WorldBossBalance.rnd(501);
        long l4 = l3 * (long)n3 / 10000L;
        return l4 > 0L ? l4 : 1L;
    }

    public static long adjustIncomingDamage(long l2, c_0 c_02) {
        int n2;
        l2 = BrolyBattleStats395.adjustIncoming(l2, c_02);
        l2 = GohanBeastWorldBoss.adjustIncomingDamage(l2, c_02);
        if (RoamingMiniBoss.isMiniActor(c_02)) {
            return RoamingMiniBoss.adjustIncomingDamage(l2, c_02);
        }
        if (WolfHerculeBoss.isBossActor(c_02)) {
            return 10000L;
        }
        if (l2 > 0L && GiantApeBoss.isBossActor(c_02)) {
            return 1L;
        }
        if (RabbitWorldBossHub.isRabbitActor(c_02)) {
            return RabbitWorldBossHub.adjustIncomingDamage(l2, c_02);
        }
        if (l2 <= 0L || c_02 == null) {
            return l2;
        }
        try {
            n2 = WorldBossBalance.index(DH23Access.z(c_02));
        }
        catch (Throwable throwable) {
            return l2;
        }
        if (n2 < 0) {
            return l2;
        }
        if (ARMOR[n2] <= 0) {
            WorldBossBalance.ARMOR[n2] = 100 + WorldBossBalance.rnd(101);
            WorldBossBalance.REDUCE[n2] = 5 + WorldBossBalance.rnd(6);
        }
        WorldBossBalance.setArmor(c_02, ARMOR[n2]);
        long l3 = l2 - (long)ARMOR[n2];
        if (l3 < 1L) {
            l3 = 1L;
        }
        return (l3 = l3 * (100L - (long)REDUCE[n2]) / 100L) < 1L ? 1L : l3;
    }

    private static int rnd(int n2) {
        if (n2 <= 0) {
            return 0;
        }
        try {
            Class<?> clazz = Class.forName("a.a.h");
            Method method = clazz.getDeclaredMethod("w", Integer.TYPE);
            method.setAccessible(true);
            Object object = method.invoke(null, n2);
            if (object instanceof Integer) {
                int n3 = (Integer)object;
                if (n3 == Integer.MIN_VALUE) {
                    n3 = 0;
                }
                if (n3 < 0) {
                    n3 = -n3;
                }
                return n3 % n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return 0;
    }

    private static void setArmor(c_0 c_02, long l2) {
        try {
            Field[] fieldArray = c_02.getClass().getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"g".equals(field.getName()) || field.getType() != Long.TYPE) continue;
                field.setAccessible(true);
                field.setLong(c_02, l2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void resetDefense(c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return;
        }
        try {
            n2 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return;
        }
        int n3 = WorldBossBalance.index(n2);
        if (n3 >= 0) {
            WorldBossBalance.ARMOR[n3] = 0;
            WorldBossBalance.REDUCE[n3] = 0;
        }
    }
}

