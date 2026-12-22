/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.BGAccess;
import patch.BeastItemExpiry93;
import patch.DH23Access;
import patch.GiantApeBoss;
import patch.GohanBeastWorldBoss;
import patch.RabbitTrioPersistence;
import patch.RabbitWorldBoss;
import patch.RabbitWorldBoss2;
import patch.RabbitWorldBoss3;
import patch.RoamingMiniBoss;
import patch.WolfHerculeBoss;

public final class RabbitWorldBossHub {
    public static final int BOSS_1 = -30110;
    public static final int BOSS_2 = -30114;
    public static final int BOSS_3 = -30115;
    private static final int[] MAPS = new int[]{0, 1, 2, 3, 4, 5, 6, 27, 28, 29, 30, 7, 8, 9, 10, 11, 12, 31, 32, 33, 34, 13, 14, 15, 16, 17, 18, 35, 36, 37, 38, 19};

    private RabbitWorldBossHub() {
    }

    public static void tick() {
        BeastItemExpiry93.tick();
        GohanBeastWorldBoss.tick();
        try {
            WolfHerculeBoss.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            RoamingMiniBoss.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (DH23Access.player() == null) {
                return;
            }
        }
        catch (Throwable throwable) {
            return;
        }
        try {
            RabbitTrioPersistence.ensureLoaded();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            RabbitWorldBoss.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            RabbitWorldBoss2.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            RabbitWorldBoss3.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            GiantApeBoss.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            RabbitTrioPersistence.syncAndSave();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean isRabbitId(int n2) {
        return n2 == -30110 || n2 == -30114 || n2 == -30115;
    }

    public static boolean isRabbitActor(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        try {
            return RabbitWorldBossHub.isRabbitId(DH23Access.z(c_02));
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static int allowed(int n2, int n3) {
        int n4 = GohanBeastWorldBoss.allowed(n2, n3);
        if (n4 != -1) {
            return n4;
        }
        int n5 = RoamingMiniBoss.allowed(n2, n3);
        if (n5 != -1) {
            return n5;
        }
        if (n2 == -30117) {
            return WolfHerculeBoss.allowed(n2, n3);
        }
        if (n2 == -30110) {
            return RabbitWorldBoss.allowed(n2, n3);
        }
        if (n2 == -30114) {
            return RabbitWorldBoss2.allowed(n2, n3);
        }
        if (n2 == -30115) {
            return RabbitWorldBoss3.allowed(n2, n3);
        }
        if (n2 == -30116) {
            return GiantApeBoss.allowed(n2, n3);
        }
        return -1;
    }

    public static boolean isTdhsImmune(c_0 c_02) {
        return RabbitWorldBossHub.isRabbitActor(c_02);
    }

    public static boolean onDead(c_0 c_02) {
        int n2;
        if (GohanBeastWorldBoss.isBossActor(c_02)) {
            GohanBeastWorldBoss.onAnyBossDead(c_02);
            return true;
        }
        try {
            if (RoamingMiniBoss.isMiniActor(c_02)) {
                return RoamingMiniBoss.onDead(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (WolfHerculeBoss.isBossActor(c_02)) {
                return WolfHerculeBoss.onDead(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (c_02 == null) {
            return false;
        }
        try {
            n2 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
        boolean bl2 = false;
        try {
            if (n2 == -30110) {
                bl2 = RabbitWorldBoss.onDead(c_02);
            } else if (n2 == -30114) {
                bl2 = RabbitWorldBoss2.onDead(c_02);
            } else if (n2 == -30115) {
                bl2 = RabbitWorldBoss3.onDead(c_02);
            } else if (n2 == -30116) {
                bl2 = GiantApeBoss.onDead(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (bl2) {
            try {
                RabbitTrioPersistence.syncAndSave();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return bl2;
    }

    public static String append(String string) {
        try {
            string = RabbitWorldBoss.append(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            string = RabbitWorldBoss2.append(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            string = RabbitWorldBoss3.append(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            string = GiantApeBoss.append(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return GohanBeastWorldBoss.append(WolfHerculeBoss.append(string));
    }

    public static int headPart(String string) {
        int n2 = GohanBeastWorldBoss.headPart(string);
        if (n2 != 0) {
            return n2;
        }
        int n3 = WolfHerculeBoss.headPart(string);
        if (n3 != 0) {
            return n3;
        }
        try {
            n3 = RabbitWorldBoss.headPart(string);
        }
        catch (Throwable throwable) {
            n3 = 0;
        }
        if (n3 != 0) {
            return n3;
        }
        try {
            n3 = RabbitWorldBoss2.headPart(string);
        }
        catch (Throwable throwable) {
            n3 = 0;
        }
        if (n3 != 0) {
            return n3;
        }
        try {
            n3 = RabbitWorldBoss3.headPart(string);
        }
        catch (Throwable throwable) {
            n3 = 0;
        }
        if (n3 != 0) {
            return n3;
        }
        try {
            n3 = GiantApeBoss.headPart(string);
        }
        catch (Throwable throwable) {
            n3 = 0;
        }
        return n3;
    }

    public static int chooseMap(int n2, int n3) {
        int n4;
        int n5;
        int n6 = -1;
        int n7 = -1;
        int n8 = -1;
        try {
            if (n2 != -30110 && RabbitWorldBoss.isAlive()) {
                n6 = RabbitWorldBoss.currentMap();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (n2 != -30114 && RabbitWorldBoss2.isAlive()) {
                n7 = RabbitWorldBoss2.currentMap();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (n2 != -30115 && RabbitWorldBoss3.isAlive()) {
                n8 = RabbitWorldBoss3.currentMap();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        int n9 = MAPS.length;
        int n10 = 0;
        try {
            n10 = BGAccess.random(n9);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n10 < 0) {
            n10 = -n10;
        }
        if (n9 > 0) {
            n10 %= n9;
        }
        for (n5 = 0; n5 < n9; ++n5) {
            n4 = MAPS[(n10 + n5) % n9];
            if (n4 == 5 || n4 == n3 || n4 == n6 || n4 == n7 || n4 == n8) continue;
            return n4;
        }
        for (n5 = 0; n5 < n9; ++n5) {
            n4 = MAPS[(n10 + n5) % n9];
            if (n4 == 5 || n4 == n6 || n4 == n7 || n4 == n8) continue;
            return n4;
        }
        if (n9 == 0) {
            return 0;
        }
        n5 = MAPS[n10];
        return n5 == 5 ? 0 : n5;
    }

    public static long adjustDamage(long l2, int n2, c_0 c_02) {
        if (!RabbitWorldBossHub.isRabbitId(n2)) {
            return l2;
        }
        try {
            if (n2 == -30110) {
                RabbitWorldBoss.onBossHitPlayer(c_02);
            } else if (n2 == -30114) {
                RabbitWorldBoss2.onBossHitPlayer(c_02);
            } else if (n2 == -30115) {
                RabbitWorldBoss3.onBossHitPlayer(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        long l3 = 0L;
        try {
            if (c_02 != null) {
                l3 = DH23Access.maxHp(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (l3 > 0L) {
            long l4 = l3 * 5L / 100L;
            return l4 > 0L ? l4 : 1L;
        }
        return l2 > 0L ? l2 : 1L;
    }

    public static long adjustIncomingDamage(long l2, c_0 c_02) {
        if (l2 <= 0L || !RabbitWorldBossHub.isRabbitActor(c_02)) {
            return l2;
        }
        return 10000L;
    }
}

