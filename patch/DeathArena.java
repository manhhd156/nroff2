/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.W;
import a.aK;
import a.am;
import a.bH;
import a.ba;
import a.bo_0;
import a.bv_0;
import a.c_0;
import a.d_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Calendar;
import java.util.Random;
import java.util.TimeZone;
import patch.DH23Access;
import patch.DH23Chest;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.Store;

public final class DeathArena {
    private static final int MAP_HOME = 5;
    private static final int MAP_ARENA = 112;
    private static final int[] BOSS_ID = new int[]{-93, -94, -95, -96, -97};
    private static final String[] BOSS_NAME = new String[]{"\u0110racula", "Ng\u01b0\u1eddi v\u00f4 h\u00ecnh", "B\u00f4ng B\u0103ng", "Vua Qu\u1ef7 Sa t\u0103ng", "Th\u1ecf \u0111\u1ea7u B\u1ea1c"};
    private static final int[] HEAD = new int[]{353, 377, 350, 344, 347};
    private static final int[] BODY = new int[]{354, 378, 351, 345, 348};
    private static final int[] LEG = new int[]{355, 379, 352, 346, 349};
    private static final int[] HIT = new int[]{1000, 1000, 2000, 2000, 3000};
    private static final int[] HP_PCT = new int[]{111, 112, 113, 114, 115};
    private static final long PREP_MS = 5000L;
    private static final long FIGHT_MS = 181000L;
    private static final int PLAYER_X = 401;
    private static final int FLOOR_Y = 336;
    private static final int BOSS_X = 535;
    private static final String STATE_NAME = "death_arena_v1";
    private static final int MAGIC = 1447318356;
    private static final int VERSION = 5;
    private static final Random RNG = new Random();
    private static String loadedKey;
    private static int fee;
    private static long lastParticipate;
    private static long record;
    private static boolean rewardPending;
    private static boolean active;
    private static int round;
    private static long prepUntil;
    private static long fightStart;
    private static long fightUntil;
    private static long totalFightSeconds;
    private static long nextAttack;
    private static long specialLast;
    private static long specialUntil;
    private static long deathChecksAt;
    private static long arenaHp;
    private static long arenaMaxHp;
    private static long arenaKi;
    private static long arenaMaxKi;
    private static int lastCountdown;
    private static c_0 boss;
    private static boolean roundActorSeen;
    private static long lastNativeRefresh;
    private static final Object[] nativeProfiles;
    private static final int[] nativeProfileIndex;
    private static final int[][] KKR_ARENA_SKILLS;
    private static int npcId;
    private static int menuMode;
    private static boolean pendingArenaMenu;
    private static long openMenuAt;

    private DeathArena() {
    }

    public static boolean onNpcOpenPacket(byte[] byArray) {
        if (byArray == null || byArray.length < 2 || ba.pU != 112) {
            return false;
        }
        try {
            int n2;
            npcId = n2 = (byArray[0] & 0xFF) << 8 | byArray[1] & 0xFF;
            pendingArenaMenu = false;
            menuMode = 0;
            DeathArena.loadState();
            DeathArena.resetDailyIfNeeded();
            DeathArena.showArenaMenu();
            return true;
        }
        catch (Throwable throwable) {
            menuMode = 0;
            return false;
        }
    }

    public static boolean onNpcSelect(int n2, int n3, int n4) {
        try {
            DeathArena.loadState();
            DeathArena.resetDailyIfNeeded();
            if (n3 == 5 && n4 == 2 && n2 == 21) {
                arenaMaxKi = 0L;
                arenaKi = 0L;
                arenaMaxHp = 0L;
                arenaHp = 0L;
                DeathArena.snapshotPlayerVitals(DeathArena.mainPlayer());
                npcId = -1;
                menuMode = 0;
                pendingArenaMenu = false;
                if (!DeathArena.travel(112, 100 + RNG.nextInt(201), 408)) {
                    DeathArena.say("Kh\u00f4ng th\u1ec3 v\u00e0o V\u00f5 \u0111\u00e0i Sinh t\u1eed l\u00fac n\u00e0y.");
                }
                return true;
            }
            if (n3 != 112) {
                return false;
            }
            if (menuMode == 2) {
                int n5 = menuMode;
                menuMode = 0;
                if (n5 == 2 && n4 == 0) {
                    DeathArena.claimReward();
                }
                return true;
            }
            if (menuMode == 1) {
                menuMode = 0;
                if (n4 == 0) {
                    DeathArena.showRecord();
                } else if (n4 == 1) {
                    DeathArena.start();
                } else if (n4 == 3) {
                    DeathArena.leaveArena();
                }
                return true;
            }
            if (active) {
                DeathArena.say("Tr\u1eadn \u0111\u1ea5u \u0111ang di\u1ec5n ra.");
                return true;
            }
            return false;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void tick() {
        try {
            DeathArena.loadState();
            DeathArena.resetDailyIfNeeded();
            DeathArena.ensureNativeProfiles();
            long l2 = System.currentTimeMillis();
            if (!active) {
                return;
            }
            if (ba.pU != 112) {
                DeathArena.finish(false, "B\u1ea1n \u0111\u00e3 r\u1eddi v\u00f5 \u0111\u00e0i");
                return;
            }
            c_0 c_02 = DeathArena.mainPlayer();
            if (c_02 == null) {
                return;
            }
            DeathArena.syncNativeBoss();
            if (boss == null && !roundActorSeen && l2 - lastNativeRefresh >= 350L) {
                lastNativeRefresh = l2;
                DeathArena.forceNativeBossSpawn();
                DeathArena.syncNativeBoss();
            }
            if (l2 < prepUntil) {
                DeathArena.clearPrepTargets(c_02);
                DeathArena.countdown(l2);
                return;
            }
            if (fightStart == 0L) {
                fightStart = l2;
                deathChecksAt = l2;
                fightUntil = prepUntil + 181000L;
                DeathArena.setByte(c_02, "e", (byte)3);
                lastCountdown = -1;
                DeathArena.say("B\u1eaft \u0111\u1ea7u!");
                return;
            }
            if (!DH23Access.alive(c_02)) {
                DeathArena.finish(false, "B\u1ea1n \u0111\u00e3 thua, h\u1eb9n g\u1eb7p l\u1ea1i \u1edf gi\u1ea3i sau");
                return;
            }
            if (l2 >= fightUntil) {
                DeathArena.finish(false, "B\u1ea1n \u0111\u00e3 thua, h\u1eb9n g\u1eb7p l\u1ea1i \u1edf gi\u1ea3i sau");
                return;
            }
            int n2 = DH23Access.ypos(c_02);
            int n3 = DH23Access.x(c_02);
            if (n2 > 336 && (n3 <= 322 || n3 >= 614)) {
                DeathArena.finish(false, "B\u1ea1n \u0111\u00e3 thua, h\u1eb9n g\u1eb7p l\u1ea1i \u1edf gi\u1ea3i sau");
                return;
            }
            DeathArena.syncNativeBoss();
            if (boss == null) {
                if (roundActorSeen) {
                    DeathArena.bossDefeated(l2);
                }
                return;
            }
            if (DeathArena.getLong(boss, "c", 0L) <= 0L || !DeathArena.getBool(boss, "k", true)) {
                DeathArena.bossDefeated(l2);
                return;
            }
            DeathArena.runNativeArenaSpecials(c_02, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean isActive() {
        return active;
    }

    public static boolean isArenaActor(c_0 c_02) {
        if (!active || c_02 == null || ba.pU != 112 || round < 0 || round >= BOSS_ID.length) {
            return false;
        }
        return DeathArena.getInt(c_02, "z", 0) == BOSS_ID[round];
    }

    public static boolean blockPrepDamage(c_0 c_02) {
        try {
            return active && fightStart == 0L && ba.pU == 112 && DeathArena.isArenaActor(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void clearPrepTargets(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            DeathArena.setObject(c_02, "a", c_0.class, null);
            DeathArena.setObject(c_02, "b", c_0[].class, null);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean skipNativeActor(boolean bl2, c_0 c_02) {
        if (bl2) {
            return true;
        }
        if (!DeathArena.isArenaActor(c_02)) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        if (fightStart == 0L || l2 < prepUntil) {
            return true;
        }
        return round == 1 && specialUntil > l2;
    }

    public static boolean filterNativeBossAllowed(boolean bl2, int n2, int n3) {
        int n4 = DeathArena.arenaIndex(n2);
        if (n4 < 0) {
            return bl2;
        }
        return active && ba.pU == 112 && n3 == 112 && round == n4;
    }

    private static void start() {
        int n2;
        if (active || ba.pU != 112) {
            return;
        }
        DeathArena.loadState();
        DeathArena.resetDailyIfNeeded();
        if (rewardPending) {
            DeathArena.say("H\u00e3y nh\u1eadn ph\u1ea7n th\u01b0\u1edfng tr\u01b0\u1edbc.");
            DeathArena.showArenaMenu();
            return;
        }
        Object object = DeathArena.playerData();
        if (object == null) {
            return;
        }
        int n3 = n2 = fee < 1 ? 1 : fee;
        if (DeathArena.getInt(object, "xv", 0) < n2) {
            DeathArena.say("B\u1ea1n kh\u00f4ng c\u00f3 \u0111\u1ee7 ng\u1ecdc!");
            return;
        }
        DeathArena.setInt(object, "xv", DeathArena.getInt(object, "xv", 0) - n2);
        fee = fee < Integer.MAX_VALUE ? n2 + 1 : Integer.MAX_VALUE;
        lastParticipate = System.currentTimeMillis();
        DeathArena.saveState();
        DeathArena.savePlayer();
        c_0 c_02 = DeathArena.mainPlayer();
        if (arenaMaxHp <= 0L || arenaMaxKi <= 0L) {
            DeathArena.snapshotPlayerVitals(c_02);
        }
        DeathArena.normalizePlayerAtArenaStart(c_02);
        DeathArena.snapshotPlayerVitals(c_02);
        DeathArena.ensureNativeProfiles();
        active = true;
        round = 0;
        totalFightSeconds = 0L;
        boss = null;
        roundActorSeen = false;
        DeathArena.positionPlayer(401, 336);
        DeathArena.beginRound(System.currentTimeMillis());
        DeathArena.say("S\u1ed1 th\u1ee9 t\u1ef1 c\u1ee7a ng\u01b0\u01a1i l\u00e0 1, chu\u1ea9n b\u1ecb thi \u0111\u1ea5u nh\u00e9.");
    }

    private static void beginRound(long l2) {
        if (!active || round < 0 || round >= BOSS_ID.length) {
            return;
        }
        if (round > 0) {
            DeathArena.snapshotPlayerVitals(DeathArena.mainPlayer());
        }
        boss = null;
        roundActorSeen = false;
        DeathArena.positionPlayer(401, 336);
        prepUntil = l2 + 5000L;
        fightStart = 0L;
        fightUntil = prepUntil + 181000L;
        nextAttack = 0L;
        specialLast = 0L;
        specialUntil = 0L;
        deathChecksAt = 0L;
        lastCountdown = -1;
        DeathArena.ensureNativeProfiles();
        DeathArena.forceNativeBossSpawn();
        DeathArena.syncNativeBoss();
    }

    private static c_0 spawnBoss(int n2) {
        c_0 c_02 = new c_0();
        long l2 = 1L;
        c_0 c_03 = DeathArena.mainPlayer();
        if (c_03 != null) {
            l2 = Math.max(1L, DeathArena.getLong(c_03, "d", 1L));
        }
        long l3 = DeathArena.scalePercent(l2, HP_PCT[n2]);
        int n3 = BOSS_ID[n2];
        DeathArena.setInt(c_02, "y", n3);
        DeathArena.setInt(c_02, "z", n3);
        DeathArena.setBool(c_02, "k", true);
        DeathArena.setString(c_02, "h", BOSS_NAME[n2]);
        DeathArena.setInt(c_02, "D", 4);
        DeathArena.setInt(c_02, "aB", HEAD[n2]);
        DeathArena.setInt(c_02, "aA", HEAD[n2]);
        DeathArena.setInt(c_02, "aD", BODY[n2]);
        DeathArena.setInt(c_02, "aC", LEG[n2]);
        DeathArena.setInt(c_02, "aE", -1);
        DeathArena.setLong(c_02, "c", l3);
        DeathArena.setLong(c_02, "d", l3);
        DeathArena.setLong(c_02, "t", l3);
        DeathArena.setLong(c_02, "b", l3);
        DeathArena.setLong(c_02, "e", l3);
        DeathArena.setLong(c_02, "f", HIT[n2]);
        DeathArena.setByte(c_02, "e", (byte)0);
        DeathArena.setInt(c_02, "B", HIT[n2]);
        DeathArena.setInt(c_02, "g", 535);
        DeathArena.setInt(c_02, "h", 336);
        DeathArena.setInt(c_02, "W", 1);
        DeathArena.setInt(c_02, "J", 0);
        DeathArena.setInt(c_02, "H", 10);
        DeathArena.setInt(c_02, "p", 535);
        DeathArena.setInt(c_02, "q", 336);
        DeathArena.setInt(c_02, "x", -1);
        DeathArena.setInt(c_02, "C", -1);
        DeathArena.setBool(c_02, "f", true);
        try {
            c_02.b(535, 336, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            O o = am.U;
            if (o != null) {
                o.b(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return c_02;
    }

    private static void bossDefeated(long l2) {
        if (!active) {
            return;
        }
        long l3 = 0L;
        if (fightStart > 0L) {
            l3 = (l2 - fightStart) / 1000L;
            if (l3 > 180L) {
                l3 = 180L;
            }
            if (l3 > 0L) {
                totalFightSeconds += l3;
            }
        }
        boss = null;
        roundActorSeen = false;
        if (++round >= BOSS_ID.length) {
            if (record <= 0L || totalFightSeconds < record) {
                record = totalFightSeconds;
            }
            DeathArena.finish(true, "\u0110\u00e2y l\u00e0 ph\u1ea7n th\u01b0\u1edfng cho con.");
        } else {
            DeathArena.say("Kh\u00e1 l\u1eafm, chu\u1ea9n b\u1ecb \u0111\u00e1nh ti\u1ebfp n\u00e0o");
            DeathArena.beginRound(l2);
        }
    }

    private static void finish(boolean bl2, String string) {
        if (!active) {
            return;
        }
        active = false;
        deathChecksAt = 0L;
        specialUntil = 0L;
        specialLast = 0L;
        nextAttack = 0L;
        fightUntil = 0L;
        fightStart = 0L;
        prepUntil = 0L;
        lastCountdown = -1;
        boss = null;
        roundActorSeen = false;
        if (bl2) {
            rewardPending = true;
        }
        DeathArena.saveState();
        DeathArena.savePlayer();
        DeathArena.refreshNativeBossManager();
        DeathArena.positionPlayer(100 + RNG.nextInt(101), 408);
        DeathArena.say(string);
    }

    private static void runNativeArenaSpecials(c_0 c_02, long l2) {
        c_0 c_03 = boss;
        if (c_03 == null || fightStart <= 0L) {
            return;
        }
        if (round == 1) {
            int n2;
            int n3;
            if (specialUntil > 0L && l2 >= specialUntil) {
                specialUntil = 0L;
                n3 = DeathArena.getInt(c_02, "p", 401);
                n2 = DeathArena.getInt(c_02, "q", 336);
                int n4 = 20 + RNG.nextInt(181);
                if (RNG.nextBoolean()) {
                    n4 = -n4;
                }
                try {
                    c_03.b(n3 + n4, n2, 1);
                }
                catch (Throwable throwable) {
                    DeathArena.setInt(c_03, "p", n3 + n4);
                    DeathArena.setInt(c_03, "q", n2);
                }
            }
            if (specialLast == 0L) {
                specialLast = fightStart;
            }
            if (specialUntil == 0L && l2 >= specialLast + 15000L) {
                specialLast = l2;
                specialUntil = l2 + 5000L;
                n3 = DeathArena.getInt(c_02, "p", 401);
                n2 = 20 + RNG.nextInt(181);
                if (RNG.nextBoolean()) {
                    n2 = -n2;
                }
                try {
                    c_03.b(n3 + n2, 10000, 1);
                }
                catch (Throwable throwable) {
                    DeathArena.setInt(c_03, "p", n3 + n2);
                    DeathArena.setInt(c_03, "q", 10000);
                }
            }
            return;
        }
        if (round == 0) {
            if (specialLast == 0L) {
                specialLast = fightStart;
            }
            if (l2 >= specialLast + 15000L) {
                long l3;
                specialLast = l2;
                long l4 = DeathArena.getLong(c_03, "c", 0L);
                if (l4 > (l3 = Math.max(1L, DeathArena.getLong(c_03, "d", 1L))) / 30L) {
                    long l5 = Math.max(1L, DeathArena.getLong(c_02, "d", 1L));
                    long l6 = Math.max(1L, l5 / 10L);
                    long l7 = Math.min(l3, l4 + l6);
                    DeathArena.setLong(c_03, "c", l7);
                    long l8 = DeathArena.getLong(c_02, "c", 0L);
                    DeathArena.setLong(c_02, "c", Math.max(0L, l8 - l6));
                    try {
                        c_02.a(l6, 0L, false, false);
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    try {
                        c_03.a("M\u00e1u ngon qu\u00e1 hehe");
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
            }
        }
    }

    private static void normalizePlayerAtArenaStart(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            if (arenaMaxHp > 0L) {
                DeathArena.setLong(c_02, "d", arenaMaxHp);
            }
            if (arenaMaxKi > 0L) {
                DeathArena.setLong(c_02, "e", arenaMaxKi);
            }
            c_02.Z();
            long l2 = DH23Access.hp(c_02);
            long l3 = DH23Access.maxHp(c_02);
            if (l3 > 0L) {
                arenaMaxHp = l3;
            }
            if (l2 > 0L) {
                arenaHp = l2;
            }
            long l4 = DeathArena.getLong(c_02, "b", 0L);
            long l5 = DeathArena.getLong(c_02, "e", 0L);
            if (l5 > 0L) {
                arenaMaxKi = l5;
            }
            if (l4 > 0L) {
                arenaKi = l4;
            }
            DeathArena.setByte(c_02, "e", (byte)0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void applyArenaDamage(c_0 c_02, long l2) {
        if (c_02 == null || l2 <= 0L) {
            return;
        }
        try {
            long l3 = DH23Access.hp(c_02);
            long l4 = DH23Access.maxHp(c_02);
            if (l3 <= 0L && l4 > 0L) {
                DH23Access.setHp(c_02, l4);
                l3 = l4;
                DH23Access.setW(c_02, 1);
                DeathArena.setByte(c_02, "e", (byte)0);
            }
            DH23Access.damage(c_02, l2);
            long l5 = DH23Access.hp(c_02);
            if (l3 > l2 && l5 <= 0L) {
                l5 = Math.max(1L, l3 - l2);
                DH23Access.setHp(c_02, l5);
                DH23Access.setW(c_02, 1);
                DeathArena.setByte(c_02, "e", (byte)0);
            }
            if (l4 > 0L) {
                arenaMaxHp = l4;
            }
            if (l5 > 0L) {
                arenaHp = l5;
            }
            long l6 = DeathArena.getLong(c_02, "b", 0L);
            long l7 = DeathArena.getLong(c_02, "e", 0L);
            if (l6 > 0L) {
                arenaKi = l6;
            }
            if (l7 > 0L) {
                arenaMaxKi = l7;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void nativeAttackAnimation(c_0 c_02, c_0 c_03) {
        try {
            DeathArena.setObject(c_02, "a", c_0.class, c_03);
            DeathArena.setObject(c_02, "b", c_0[].class, new c_0[]{c_03});
            bH[] bHArray = (bH[])DeathArena.getStatic(am.class, "a", bH[].class);
            bo_0[] bo_0Array = (bo_0[])DeathArena.getStatic(am.class, "a", bo_0[].class);
            if (bHArray == null || bo_0Array == null) {
                return;
            }
            for (int i = 0; i < bHArray.length; ++i) {
                bH bH2 = bHArray[i];
                if (bH2 == null || bH2.a == null) continue;
                for (int j = 0; j < bH2.a.length; ++j) {
                    W w = bH2.a[j];
                    if (w == null || w.K != 4 || w.b == null) continue;
                    for (int i2 = 0; i2 < w.b.length; ++i2) {
                        short s;
                        aK aK2 = w.b[i2];
                        if (aK2 == null || aK2.og != 1 || (s = aK2.Q) < 0 || s >= bo_0Array.length || bo_0Array[s] == null) continue;
                        DeathArena.setInt(c_02, "X", 4);
                        DeathArena.invokeActorAnimation(c_02, bo_0Array[s]);
                        return;
                    }
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int arenaIndex(int n2) {
        for (int i = 0; i < BOSS_ID.length; ++i) {
            if (BOSS_ID[i] != n2) continue;
            return i;
        }
        return -1;
    }

    private static void ensureNativeProfiles() {
        try {
            Class<?> clazz = Class.forName("a.a.d");
            Method method = clazz.getDeclaredMethod("fm", new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
            Field field = clazz.getDeclaredField("a");
            field.setAccessible(true);
            Field field2 = clazz.getDeclaredField("vG");
            field2.setAccessible(true);
            Object object = field.get(null);
            int n2 = field2.getInt(null);
            int n3 = Array.getLength(object);
            Class<?> clazz2 = Class.forName("a.a.d$a");
            Field field3 = clazz2.getDeclaredField("vN");
            field3.setAccessible(true);
            Field field4 = clazz2.getDeclaredField("vK");
            field4.setAccessible(true);
            Field field5 = clazz2.getDeclaredField("B");
            field5.setAccessible(true);
            Field field6 = clazz2.getDeclaredField("vR");
            field6.setAccessible(true);
            Field field7 = clazz2.getDeclaredField("F");
            field7.setAccessible(true);
            Field field8 = clazz2.getDeclaredField("h");
            field8.setAccessible(true);
            for (int i = 0; i < BOSS_ID.length; ++i) {
                Object object2 = null;
                int n4 = -1;
                for (int j = 0; j < n2; ++j) {
                    Object object3 = Array.get(object, j);
                    if (object3 == null || field3.getInt(object3) != BOSS_ID[i]) continue;
                    object2 = object3;
                    n4 = j;
                    break;
                }
                if (object2 == null && n2 < n3) {
                    Constructor<?> constructor = clazz2.getDeclaredConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE);
                    constructor.setAccessible(true);
                    object2 = constructor.newInstance(-1, -1, BOSS_ID[i], 0, 112, 2, BOSS_NAME[i], HEAD[i], BODY[i], LEG[i], 1L, HIT[i], 523);
                    n4 = n2;
                    field4.setInt(object2, n4);
                    Array.set(object, n2, object2);
                    field2.setInt(null, ++n2);
                }
                if (object2 == null) continue;
                DeathArena.nativeProfiles[i] = object2;
                DeathArena.nativeProfileIndex[i] = n4;
                long l2 = Math.max(1L, arenaMaxHp > 0L ? arenaMaxHp : DeathArena.getLong(DeathArena.mainPlayer(), "d", 1L));
                field5.setLong(object2, DeathArena.scalePercent(l2, HP_PCT[i]));
                field6.setInt(object2, HIT[i]);
                int[][] nArrayArray = new int[KKR_ARENA_SKILLS.length][];
                for (int j = 0; j < nArrayArray.length; ++j) {
                    nArrayArray[j] = new int[KKR_ARENA_SKILLS[j].length];
                    System.arraycopy(KKR_ARENA_SKILLS[j], 0, nArrayArray[j], 0, KKR_ARENA_SKILLS[j].length);
                }
                field7.set(object2, nArrayArray);
                field8.set(object2, new long[nArrayArray.length]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void forceNativeBossSpawn() {
        if (!active || ba.pU != 112 || round < 0 || round >= BOSS_ID.length) {
            return;
        }
        try {
            AccessibleObject accessibleObject;
            DeathArena.ensureNativeProfiles();
            DeathArena.syncNativeBoss();
            if (boss != null) {
                return;
            }
            Object object = nativeProfiles[round];
            if (object == null) {
                return;
            }
            Class<?> clazz = Class.forName("a.a.d");
            Class<?> clazz2 = Class.forName("a.a.d$a");
            try {
                accessibleObject = clazz2.getDeclaredField("cp");
                ((Field)accessibleObject).setAccessible(true);
                ((Field)accessibleObject).setInt(object, 535);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            accessibleObject = clazz.getDeclaredMethod("c", clazz2);
            ((Method)accessibleObject).setAccessible(true);
            ((Method)accessibleObject).invoke(null, object);
            DeathArena.syncNativeBoss();
            if (boss != null) {
                DeathArena.positionArenaBoss(boss, 535, 336);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void positionArenaBoss(c_0 c_02, int n2, int n3) {
        if (c_02 == null) {
            return;
        }
        try {
            DeathArena.setInt(c_02, "p", n2);
            DeathArena.setInt(c_02, "q", n3);
            DeathArena.setInt(c_02, "g", n2);
            DeathArena.setInt(c_02, "h", n3);
            DeathArena.setInt(c_02, "ar", n2);
            DeathArena.setInt(c_02, "as", n3);
            DeathArena.setInt(c_02, "r", 0);
            DeathArena.setInt(c_02, "s", 0);
            DeathArena.setInt(c_02, "w", 1);
            DeathArena.setBool(c_02, "k", true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void refreshNativeBossManager() {
        try {
            DeathArena.ensureNativeProfiles();
            Class<?> clazz = Class.forName("a.a.d");
            Method method = clazz.getDeclaredMethod("fn", new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void syncNativeBoss() {
        if (!active || round < 0 || round >= BOSS_ID.length) {
            boss = null;
            return;
        }
        int n2 = BOSS_ID[round];
        try {
            O o = am.U;
            if (o == null) {
                boss = null;
                return;
            }
            for (int i = 0; i < o.size(); ++i) {
                c_0 c_02;
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof c_0) || DeathArena.getInt(c_02 = (c_0)e2, "z", 0) != n2 || DeathArena.getInt(c_02, "C", -1) < 0) continue;
                boss = c_02;
                roundActorSeen = true;
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        boss = null;
    }

    private static void countdown(long l2) {
        int n2 = (int)((prepUntil - l2 + 999L) / 1000L);
        if (n2 == lastCountdown) {
            return;
        }
        lastCountdown = n2;
        if (n2 == 5 && round > 0) {
            DeathArena.say("Kh\u00e1 l\u1eafm, chu\u1ea9n b\u1ecb \u0111\u00e1nh ti\u1ebfp n\u00e0o");
        } else if (n2 == 3) {
            DeathArena.say("S\u1eb5n s\u00e0ng ch\u01b0a?");
        } else if (n2 == 1) {
            DeathArena.say("Chu\u1ea9n b\u1ecb!");
        }
    }

    private static void showArenaMenu() {
        DeathArena.loadState();
        DeathArena.resetDailyIfNeeded();
        bv_0 bv_02 = DeathArena.npc();
        if (bv_02 == null) {
            return;
        }
        if (rewardPending) {
            menuMode = 2;
            am.a(new String[]{"1 v\u1ec7 tinh\nng\u1eabu nhi\u00ean"}, bv_02);
            DeathArena.showDialog("\u0110\u00e2y l\u00e0 ph\u1ea7n th\u01b0\u1edfng cho con.", bv_02);
            return;
        }
        menuMode = 1;
        String string = "\u0110\u1ed3ng \u00fd\n" + (fee < 1 ? 1 : fee) + " ng\u1ecdc";
        am.a(new String[]{"Top 100", string, "T\u1eeb ch\u1ed1i", "V\u1ec1\n\u0110\u1ea3o r\u00f9a"}, bv_02);
        DeathArena.showDialog("Ng\u01b0\u01a1i mu\u1ed1n \u0111\u0103ng k\u00fd thi \u0111\u1ea5u v\u00f5 \u0111\u00e0i?\nNhi\u1ec1u ph\u1ea7n th\u01b0\u1edfng gi\u00e1 tr\u1ecb \u0111ang \u0111\u1ee3i ng\u01b0\u01a1i \u0111\u00f3", bv_02);
    }

    private static void showRecord() {
        String string;
        bv_0 bv_02 = DeathArena.npc();
        String string2 = string = record > 0L ? "K\u1ef7 l\u1ee5c V\u00f5 \u0111\u00e0i Sinh t\u1eed c\u1ee7a b\u1ea1n: " + record + " gi\u00e2y" : "B\u1ea1n ch\u01b0a c\u00f3 k\u1ef7 l\u1ee5c V\u00f5 \u0111\u00e0i Sinh t\u1eed.";
        if (bv_02 != null) {
            DeathArena.showDialog(string, bv_02);
        } else {
            DeathArena.say(string);
        }
    }

    private static void claimReward() {
        DeathArena.loadState();
        if (!rewardPending) {
            return;
        }
        Object object = DeathArena.playerData();
        if (object == null || DeathArena.getObjectArray(object, "e") == null) {
            return;
        }
        int n2 = 342 + RNG.nextInt(4);
        Object object2 = DeathArena.makeItem(n2, 1);
        if (object2 == null || !DeathArena.addItem(object, object2)) {
            DeathArena.say("H\u00e0nh trang kh\u00f4ng c\u00f2n ch\u1ed7 tr\u1ed1ng, kh\u00f4ng th\u1ec3 nh\u1eadn th\u00eam.");
            return;
        }
        rewardPending = false;
        DeathArena.saveState();
        try {
            Class<?> clazz = Class.forName("a.a.H");
            Method method = DH23Chest.class.getMethod("saveAndRefresh", clazz);
            method.invoke(null, object);
        }
        catch (Throwable throwable) {
            DeathArena.invokeNoArg(object, "gf");
            DeathArena.savePlayer();
        }
        DeathArena.say("B\u1ea1n nh\u1eadn \u0111\u01b0\u1ee3c 1 v\u1ec7 tinh ng\u1eabu nhi\u00ean.");
    }

    private static boolean addItem(Object object, Object object2) {
        Object object3;
        int n2;
        Object[] objectArray = DeathArena.getObjectArray(object, "e");
        if (objectArray == null || object2 == null) {
            return false;
        }
        int n3 = DeathArena.getInt(object2, "cG", -1);
        int n4 = Math.max(1, DeathArena.getInt(object2, "xh", 1));
        for (n2 = 0; n2 < objectArray.length; ++n2) {
            object3 = objectArray[n2];
            if (object3 == null || DeathArena.getInt(object3, "cG", -1) != n3 || DeathArena.getInt(object3, "xh", 0) <= 0 || !DeathArena.sameOptions(object3, object2)) continue;
            long l2 = (long)DeathArena.getInt(object3, "xh", 0) + (long)n4;
            DeathArena.setInt(object3, "xh", l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2);
            return true;
        }
        for (n2 = 0; n2 < objectArray.length; ++n2) {
            object3 = objectArray[n2];
            if (object3 != null && DeathArena.getInt(object3, "cG", -1) >= 0 && DeathArena.getInt(object3, "xh", 0) > 0) continue;
            objectArray[n2] = object2;
            return true;
        }
        return false;
    }

    private static boolean sameOptions(Object object, Object object2) {
        try {
            int n2;
            int[] nArray = (int[])DeathArena.field(object.getClass(), "cE", int[].class).get(object);
            int[] nArray2 = (int[])DeathArena.field(object2.getClass(), "cE", int[].class).get(object2);
            int[] nArray3 = (int[])DeathArena.field(object.getClass(), "cF", int[].class).get(object);
            int[] nArray4 = (int[])DeathArena.field(object2.getClass(), "cF", int[].class).get(object2);
            if (DeathArena.getInt(object, "cG", -1) != DeathArena.getInt(object2, "cG", -1) || nArray == null || nArray2 == null || nArray3 == null || nArray4 == null || nArray.length != nArray2.length || nArray3.length != nArray4.length) {
                return false;
            }
            for (n2 = 0; n2 < nArray.length; ++n2) {
                if (nArray[n2] == nArray2[n2]) continue;
                return false;
            }
            for (n2 = 0; n2 < nArray3.length; ++n2) {
                if (nArray3[n2] == nArray4[n2]) continue;
                return false;
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void leaveArena() {
        menuMode = 0;
        pendingArenaMenu = false;
        if (active) {
            DeathArena.finish(false, "B\u1ea1n \u0111\u00e3 r\u1eddi v\u00f5 \u0111\u00e0i");
        }
        KKRBridge.capsuleTravel(5, 1156, 5);
    }

    private static void snapshotPlayerVitals(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            long l2 = DeathArena.getLong(c_02, "c", 0L);
            long l3 = DeathArena.getLong(c_02, "d", 0L);
            long l4 = DeathArena.getLong(c_02, "b", 0L);
            long l5 = DeathArena.getLong(c_02, "e", 0L);
            if (l3 > 0L) {
                arenaMaxHp = l3;
            }
            if (l5 > 0L) {
                arenaMaxKi = l5;
            }
            if (l2 > 0L) {
                arenaHp = l2;
            }
            if (l4 > 0L) {
                arenaKi = l4;
            }
            if (arenaMaxHp > 0L && arenaHp > arenaMaxHp) {
                arenaHp = arenaMaxHp;
            }
            if (arenaMaxKi > 0L && arenaKi > arenaMaxKi) {
                arenaKi = arenaMaxKi;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void restorePlayerVitalsFromSnapshot(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            long l2;
            if (arenaMaxHp > 0L) {
                DeathArena.setLong(c_02, "d", arenaMaxHp);
            }
            if (arenaMaxKi > 0L) {
                DeathArena.setLong(c_02, "e", arenaMaxKi);
            }
            long l3 = arenaHp > 0L ? arenaHp : arenaMaxHp;
            long l4 = l2 = arenaKi > 0L ? arenaKi : arenaMaxKi;
            if (l3 > 0L) {
                if (arenaMaxHp > 0L && l3 > arenaMaxHp) {
                    l3 = arenaMaxHp;
                }
                DeathArena.setLong(c_02, "c", l3);
            }
            if (l2 > 0L) {
                if (arenaMaxKi > 0L && l2 > arenaMaxKi) {
                    l2 = arenaMaxKi;
                }
                DeathArena.setLong(c_02, "b", l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void repairPlayerVitals(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            long l2;
            long l3 = DeathArena.getLong(c_02, "c", 0L);
            long l4 = DeathArena.getLong(c_02, "d", 0L);
            long l5 = DeathArena.getLong(c_02, "b", 0L);
            long l6 = DeathArena.getLong(c_02, "e", 0L);
            if (l4 <= 0L && arenaMaxHp > 0L) {
                l4 = arenaMaxHp;
                DeathArena.setLong(c_02, "d", l4);
            }
            if (l6 <= 0L && arenaMaxKi > 0L) {
                l6 = arenaMaxKi;
                DeathArena.setLong(c_02, "e", l6);
            }
            if (l3 <= 0L) {
                long l7 = arenaHp > 0L ? arenaHp : (l2 = l4 > 0L ? l4 : arenaMaxHp);
                if (l2 > 0L) {
                    if (l4 > 0L && l2 > l4) {
                        l2 = l4;
                    }
                    DeathArena.setLong(c_02, "c", l2);
                }
            }
            if (l5 <= 0L) {
                long l8 = arenaKi > 0L ? arenaKi : (l2 = l6 > 0L ? l6 : arenaMaxKi);
                if (l2 > 0L) {
                    if (l6 > 0L && l2 > l6) {
                        l2 = l6;
                    }
                    DeathArena.setLong(c_02, "b", l2);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void repairPlayerForArena(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            DeathArena.restorePlayerVitalsFromSnapshot(c_02);
            if (DeathArena.getInt(c_02, "w", 1) == 5) {
                DeathArena.setInt(c_02, "w", 1);
            }
            if (DeathArena.getBool(c_02, "ab", false)) {
                DeathArena.setBool(c_02, "ab", false);
            }
            DeathArena.setByte(c_02, "e", (byte)0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void positionPlayer(int n2, int n3) {
        try {
            c_0 c_02 = DeathArena.mainPlayer();
            if (c_02 != null) {
                DeathArena.setInt(c_02, "p", n2);
                DeathArena.setInt(c_02, "q", n3);
                DeathArena.setInt(c_02, "g", n2);
                DeathArena.setInt(c_02, "h", n3);
                DeathArena.setInt(c_02, "ar", n2);
                DeathArena.setInt(c_02, "as", n3);
                DeathArena.setInt(c_02, "r", 0);
                DeathArena.setInt(c_02, "s", 0);
                DeathArena.setObject(c_02, "a", DeathArena.bTClass(), null);
                DeathArena.setInt(c_02, "w", 1);
                Object object = DeathArena.playerData();
                if (object != null) {
                    DeathArena.setInt(object, "cp", n2);
                    DeathArena.setInt(object, "cq", n3);
                }
                DeathArena.setByte(c_02, "e", (byte)0);
                DeathArena.setObject(c_02, "a", c_0.class, null);
                DeathArena.setObject(c_02, "b", c_0[].class, null);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Class bTClass() {
        try {
            return Class.forName("a.bT");
        }
        catch (Throwable throwable) {
            return Object.class;
        }
    }

    private static void removeBoss() {
        c_0 c_02 = boss;
        boss = null;
        if (c_02 == null) {
            return;
        }
        try {
            if (am.U != null) {
                am.U.removeElement(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static bv_0 npc() {
        try {
            bv_0 bv_02;
            if (npcId >= 0 && (bv_02 = am.a((short)npcId)) != null) {
                return bv_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void say(String string) {
        c_0 c_02;
        try {
            c_02 = DeathArena.npc();
            if (c_02 != null && ba.pU == 112) {
                c_02.a(string);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            c_02 = DeathArena.mainPlayer();
            if (c_02 != null) {
                c_02.a(string);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object playerData() {
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Method method = DeathArena.findMethod(clazz, "a", new Class[0], clazz, true);
            Object object = method.invoke(null, new Object[0]);
            return object == null ? null : DeathArena.field(clazz, "b", Class.forName("a.a.H")).get(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void savePlayer() {
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Method method = DeathArena.findMethod(clazz, "a", new Class[0], clazz, true);
            Object object = method.invoke(null, new Object[0]);
            if (object != null) {
                Method method2 = DeathArena.findMethod(clazz, "fL", new Class[0], Void.TYPE, false);
                method2.invoke(object, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void loadState() {
        String string;
        try {
            string = PlayerScope.key(STATE_NAME);
        }
        catch (Throwable throwable) {
            string = STATE_NAME;
        }
        if (string != null && string.equals(loadedKey)) {
            return;
        }
        loadedKey = string;
        fee = 1;
        lastParticipate = 0L;
        record = 0L;
        rewardPending = false;
        active = false;
        round = 0;
        DeathArena.removeBoss();
        menuMode = 0;
        pendingArenaMenu = false;
        try {
            byte[] byArray = Store.read(string);
            if (byArray == null || byArray.length < 8) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1447318356) {
                return;
            }
            int n2 = dataInputStream.readInt();
            if (n2 < 1) {
                return;
            }
            fee = Math.max(1, dataInputStream.readInt());
            lastParticipate = Math.max(0L, dataInputStream.readLong());
            record = Math.max(0L, dataInputStream.readLong());
            rewardPending = dataInputStream.readBoolean();
            if (n2 < 5) {
                fee = 1;
                DeathArena.saveState();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void saveState() {
        if (loadedKey == null) {
            DeathArena.loadState();
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1447318356);
            dataOutputStream.writeInt(5);
            dataOutputStream.writeInt(Math.max(1, fee));
            dataOutputStream.writeLong(Math.max(0L, lastParticipate));
            dataOutputStream.writeLong(Math.max(0L, record));
            dataOutputStream.writeBoolean(rewardPending);
            dataOutputStream.flush();
            Store.write(loadedKey, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void resetDailyIfNeeded() {
        if (lastParticipate <= 0L) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (!DeathArena.sameDay(lastParticipate, l2)) {
            fee = 1;
            rewardPending = false;
            lastParticipate = 0L;
            DeathArena.saveState();
        }
    }

    private static boolean sameDay(long l2, long l3) {
        TimeZone timeZone;
        try {
            timeZone = TimeZone.getTimeZone("Asia/Ho_Chi_Minh");
        }
        catch (Throwable throwable) {
            timeZone = TimeZone.getDefault();
        }
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(l2);
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTimeInMillis(l3);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    private static long scalePercent(long l2, int n2) {
        if (l2 <= 0L) {
            return 1L;
        }
        long l3 = l2 / 100L;
        long l4 = l2 % 100L;
        if (l3 > Long.MAX_VALUE / (long)n2) {
            return Long.MAX_VALUE;
        }
        long l5 = l3 * (long)n2;
        long l6 = l4 * (long)n2 / 100L;
        if (Long.MAX_VALUE - l5 < l6) {
            return Long.MAX_VALUE;
        }
        return Math.max(1L, l5 += l6);
    }

    private static Field field(Class clazz, String string, Class clazz2) throws Exception {
        int n2;
        Field[] fieldArray = clazz.getFields();
        for (n2 = 0; n2 < fieldArray.length; ++n2) {
            if (!fieldArray[n2].getName().equals(string) || fieldArray[n2].getType() != clazz2) continue;
            return fieldArray[n2];
        }
        fieldArray = clazz.getDeclaredFields();
        for (n2 = 0; n2 < fieldArray.length; ++n2) {
            if (!fieldArray[n2].getName().equals(string) || fieldArray[n2].getType() != clazz2) continue;
            fieldArray[n2].setAccessible(true);
            return fieldArray[n2];
        }
        throw new NoSuchFieldException(clazz.getName() + "." + string + ":" + clazz2.getName());
    }

    private static Object getStatic(Class clazz, String string, Class clazz2) throws Exception {
        return DeathArena.field(clazz, string, clazz2).get(null);
    }

    private static int getInt(Object object, String string, int n2) {
        try {
            return DeathArena.field(object.getClass(), string, Integer.TYPE).getInt(object);
        }
        catch (Throwable throwable) {
            return n2;
        }
    }

    private static long getLong(Object object, String string, long l2) {
        try {
            return DeathArena.field(object.getClass(), string, Long.TYPE).getLong(object);
        }
        catch (Throwable throwable) {
            return l2;
        }
    }

    private static boolean getBool(Object object, String string, boolean bl2) {
        try {
            return DeathArena.field(object.getClass(), string, Boolean.TYPE).getBoolean(object);
        }
        catch (Throwable throwable) {
            return bl2;
        }
    }

    private static void setInt(Object object, String string, int n2) {
        try {
            DeathArena.field(object.getClass(), string, Integer.TYPE).setInt(object, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setLong(Object object, String string, long l2) {
        try {
            DeathArena.field(object.getClass(), string, Long.TYPE).setLong(object, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setByte(Object object, String string, byte by2) {
        try {
            DeathArena.field(object.getClass(), string, Byte.TYPE).setByte(object, by2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setBool(Object object, String string, boolean bl2) {
        try {
            DeathArena.field(object.getClass(), string, Boolean.TYPE).setBoolean(object, bl2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setString(Object object, String string, String string2) {
        try {
            DeathArena.field(object.getClass(), string, String.class).set(object, string2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setObject(Object object, String string, Class clazz, Object object2) {
        try {
            DeathArena.field(object.getClass(), string, clazz).set(object, object2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static c_0 mainPlayer() {
        try {
            Method method = DeathArena.findMethod(c_0.class, "a", new Class[0], c_0.class, true);
            return (c_0)method.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean travel(int n2, int n3, int n4) {
        try {
            Class<?> clazz = Class.forName("a.a.aa");
            Method method = DeathArena.findMethod(clazz, "d", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE}, Boolean.TYPE, true);
            Object object = method.invoke(null, new Integer(n2), new Integer(n3), new Integer(n4));
            return object instanceof Boolean && (Boolean)object != false;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static Object makeItem(int n2, int n3) {
        try {
            Class<?> clazz = Class.forName("a.a.w");
            Method method = DeathArena.findMethod(clazz, "b", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE}, clazz, true);
            return method.invoke(null, new Integer(n2), new Integer(n3), new Integer(-1), new Integer(0));
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static Object[] getObjectArray(Object object, String string) {
        if (object == null) {
            return null;
        }
        try {
            return (Object[])DeathArena.field(object.getClass(), string, Class.forName("[La.a.w;")).get(object);
        }
        catch (Throwable throwable) {
            try {
                Field[] fieldArray = object.getClass().getFields();
                for (int i = 0; i < fieldArray.length; ++i) {
                    if (!fieldArray[i].getName().equals(string) || !fieldArray[i].getType().isArray()) continue;
                    return (Object[])fieldArray[i].get(object);
                }
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
            return null;
        }
    }

    private static void invokeNoArg(Object object, String string) {
        if (object == null) {
            return;
        }
        try {
            Method method = DeathArena.findMethod(object.getClass(), string, new Class[0], Void.TYPE, false);
            method.invoke(object, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void showDialog(String string, bv_0 bv_02) {
        if (bv_02 == null) {
            DeathArena.say(string);
            return;
        }
        try {
            Method[] methodArray = d_0.class.getMethods();
            for (int i = 0; i < methodArray.length; ++i) {
                Class<?>[] classArray = methodArray[i].getParameterTypes();
                if (!methodArray[i].getName().equals("a") || !Modifier.isStatic(methodArray[i].getModifiers()) || classArray.length != 3 || classArray[0] != String.class || classArray[1] != Integer.TYPE || classArray[2] != bv_0.class) continue;
                methodArray[i].invoke(null, string, new Integer(100000), bv_02);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            bv_02.a(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void invokeActorAnimation(c_0 c_02, bo_0 bo_02) {
        try {
            Method[] methodArray = c_0.class.getMethods();
            for (int i = 0; i < methodArray.length; ++i) {
                Class<?>[] classArray = methodArray[i].getParameterTypes();
                if (!methodArray[i].getName().equals("a") || classArray.length != 2 || classArray[0] != bo_0.class || classArray[1] != Integer.TYPE || methodArray[i].getReturnType() != Void.TYPE) continue;
                methodArray[i].invoke(c_02, bo_02, new Integer(0));
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Method findMethod(Class clazz, String string, Class[] classArray, Class clazz2, boolean bl2) throws Exception {
        int n2;
        boolean bl3;
        Class<?>[] classArray2;
        Method method;
        int n3;
        Method[] methodArray = clazz.getMethods();
        for (n3 = 0; n3 < methodArray.length; ++n3) {
            method = methodArray[n3];
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || bl2 != Modifier.isStatic(method.getModifiers()) || (classArray2 = method.getParameterTypes()).length != classArray.length) continue;
            bl3 = true;
            for (n2 = 0; n2 < classArray2.length; ++n2) {
                if (classArray2[n2] == classArray[n2]) continue;
                bl3 = false;
                break;
            }
            if (!bl3) continue;
            return method;
        }
        methodArray = clazz.getDeclaredMethods();
        for (n3 = 0; n3 < methodArray.length; ++n3) {
            method = methodArray[n3];
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || bl2 != Modifier.isStatic(method.getModifiers()) || (classArray2 = method.getParameterTypes()).length != classArray.length) continue;
            bl3 = true;
            for (n2 = 0; n2 < classArray2.length; ++n2) {
                if (classArray2[n2] == classArray[n2]) continue;
                bl3 = false;
                break;
            }
            if (!bl3) continue;
            method.setAccessible(true);
            return method;
        }
        throw new NoSuchMethodException(clazz.getName() + "." + string);
    }

    static {
        lastCountdown = -1;
        nativeProfiles = new Object[5];
        nativeProfileIndex = new int[]{-1, -1, -1, -1, -1};
        KKR_ARENA_SKILLS = new int[][]{{0, 1, 100, 100}, {0, 2, 200, 110}, {0, 3, 300, 120}, {0, 7, 700, 160}, {1, 1, 1000, 150}, {1, 2, 1200, 200}, {1, 5, 1500, 350}, {1, 7, 1700, 450}, {4, 1, 100, 110}};
        npcId = -1;
    }
}

