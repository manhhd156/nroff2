/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.W;
import a.aK;
import a.am;
import a.ba;
import a.c_0;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.DH23Access;
import patch.KKRBridge;
import patch.KKRTierCupMenuFix;
import patch.ServerGameClock;
import patch.TierActorIO;
import patch.TierCupChampionState;
import patch.TierCupIdentity;
import patch.TierCupNativeBootstrap;
import patch.TierCupNativeCombat;
import patch.TierCupSlotState;
import patch.TournamentSelfDestructScope;

public final class KKRTierCup {
    private static final int LOBBY_MAP = 52;
    private static final int ARENA_MAP = 51;
    private static final long REGISTER_MS = 30000L;
    private static final long PREP_MS = 5000L;
    private static final long FIGHT_MS = 181000L;
    private static final long BETWEEN_MS = 4750L;
    private static final int ROUNDS = 4;
    private static final int BOT_Z_BASE = 900000000;
    private static final int TIER_ACTOR_Z_BASE = -23001;
    private static final String[] DIV = new String[]{"Nhi \u0111\u1ed3ng", "Si\u00eau c\u1ea5p 1", "Si\u00eau c\u1ea5p 2", "Si\u00eau c\u1ea5p 3", "Ngo\u1ea1i h\u1ea1ng"};
    private static final int[] GEM_FEE_REWARD = new int[]{2, 4, 6, 8, 0};
    private static final long[] GOLD_FEE_REWARD = new long[]{0L, 0L, 0L, 0L, 10000L};
    private static final long[] MIN_POWER = new long[]{2000L, 1500000L, 15000000L, 150000000L, 2000L};
    private static final long[] MAX_POWER = new long[]{1499999L, 14999999L, 149999999L, 1499999999L, 100000000000L};
    private static final int[] BOSS_IDS = new int[]{900000000, 900000001, 900000002, 900000003, 900000004, 900000005, 900000006, 900000007, 900000008, 900000009, 900000010, 900000011};
    private static final int[][] KKR_HEADS = new int[][]{{64, 30, 31}, {9, 29, 32}, {6, 27, 28}};
    private static final String[] EARTH_VN = new String[]{"An", "Anh", "Bao", "Binh", "Cuong", "Dai", "Danh", "Dat", "Duc", "Dung", "Duy", "Giang", "Hai", "Hao", "Hieu", "Hoang", "Hung", "Huy", "Khai", "Khang", "Khoa", "Khoi", "Lam", "Long", "Minh", "Nam", "Nghia", "Nhan", "Phong", "Phuc", "Quan", "Quang", "Son", "Tai", "Tam", "Thang", "Thanh", "Thien", "Thinh", "Tien", "Tri", "Trung", "Tuan", "Tung", "Viet", "Vu", "Ha", "Huong", "Lan", "Linh", "Mai", "Ngoc", "Thu", "Trang", "Vy", "Yen"};
    private static final String[] EARTH_EN = new String[]{"Aaron", "Adam", "Alan", "Alex", "Alice", "Andy", "Blake", "Brian", "Bruce", "Chris", "Clark", "Daniel", "David", "Dean", "Dylan", "Ethan", "Evan", "Felix", "Frank", "Grace", "Henry", "Jack", "James", "Jason", "John", "Kevin", "Leo", "Liam", "Logan", "Luke", "Mark", "Mason", "Max", "Noah", "Oliver", "Oscar", "Peter", "Ryan", "Sam", "Scott", "Sean", "Tony", "Victor", "Wendy", "Zoe"};
    private static final String[] NAMEK_NAMES = new String[]{"Guytar", "Banji", "Neris", "Lug", "Armon", "Piani", "Balalai", "Dolin", "Iren", "Amisen", "Lyre", "Orn", "Baritone", "Fiddel", "Trombon", "Lians", "Keyta", "Piyano", "Rombone", "Mollusc", "Banjo", "Ukulel", "Astropo", "Xophone", "Oozak", "Oboe", "Prano", "Vuvu"};
    private static final String[] SAIYAN_NAMES = new String[]{"Avoca", "Niun", "Yamma", "Pinrut", "Bage", "Escar", "Radis", "Rutaba", "Matiloto", "Sabi", "Potate", "Tabaga", "Pumkin", "Teeb", "Matoto", "Kail", "Negi", "Lattuce", "Ruco", "Olave", "Callion", "Gorlick", "Collar", "Mizuna", "Celeron", "Planta", "Cumber", "Leeck", "Dakon"};
    private static boolean registered;
    private static boolean active;
    private static boolean preparing;
    private static boolean between;
    private static int division;
    private static int round;
    private static long registerUntil;
    private static long prepareUntil;
    private static long fightUntil;
    private static long betweenUntil;
    private static int lastCountdown;
    private static int currentBossId;
    private static c_0 bot;
    private static long botMaxHp;
    private static String[] entrants;
    private static long[] entrantPower;
    private static int[] entrantPlanet;
    private static int[] entrantHead;
    private static int[] entrantId;
    private static long arenaEnterDeadline;
    private static long nextAiAt;
    private static long nextHitAt;
    private static long botAttack;
    private static int lastBotX;
    private static int stuckTicks;

    private KKRTierCup() {
    }

    public static boolean isRuntimeActive() {
        return registered || active;
    }

    public static boolean isBotActive() {
        return active && bot != null && DH23Access.alive(bot);
    }

    public static boolean isPreparing() {
        return active && preparing;
    }

    public static long prepareUntil() {
        return prepareUntil;
    }

    public static String opponentName() {
        int n2;
        if (entrants != null && round >= 0 && round < 4 && (n2 = KKRTierCup.opponentEntrantIndex(round)) >= 0 && n2 < entrants.length) {
            return entrants[n2];
        }
        return "\u0110\u1ed1i th\u1ee7";
    }

    public static boolean pauseBossAI() {
        return active;
    }

    public static boolean blockPlayerAttack(c_0 c_02) {
        return active && preparing && c_02 == bot;
    }

    public static boolean blockBossDamage(int n2) {
        return false;
    }

    private static int powerDivision(long l2) {
        for (int i = 0; i < 4; ++i) {
            if (l2 < MIN_POWER[i] || l2 > MAX_POWER[i]) continue;
            return i;
        }
        if (l2 >= MIN_POWER[4] && l2 <= MAX_POWER[4]) {
            return 4;
        }
        return -1;
    }

    public static Object menuRoute(int n2, int n3, Object object) {
        return KKRTierCupMenuFix.menuRoute(n2, n3, object);
    }

    public static boolean menuHandleSelect(int n2, int n3, int n4) {
        return KKRTierCupMenuFix.menuHandleSelect(n2, n3, n4);
    }

    private static void showInfo() {
        KKRBridge.msg("L\u1ecbch thi \u0111\u1ea5u trong ng\u00e0y\nNhi \u0111\u1ed3ng: 8h, 14h, 18h\nSi\u00eau c\u1ea5p 1: 9h, 13h, 19h\nSi\u00eau c\u1ea5p 2: 10h, 15h, 20h\nSi\u00eau c\u1ea5p 3: 11h, 16h, 21h\nNgo\u1ea1i h\u1ea1ng: 12h, 17h, 22h, 23h\n\nGi\u1ea3i th\u01b0\u1edfng khi th\u1eafng m\u1ed7i v\u00f2ng\nNhi \u0111\u1ed3ng: 2 ng\u1ecdc\nSi\u00eau c\u1ea5p 1: 4 ng\u1ecdc\nSi\u00eau c\u1ea5p 2: 6 ng\u1ecdc\nSi\u00eau c\u1ea5p 3: 8 ng\u1ecdc\nNgo\u1ea1i h\u1ea1ng: 10.000 v\u00e0ng\nV\u00f4 \u0111\u1ecbch: 50 ng\u1ecdc v\u00e0 5 vi\u00ean \u0111\u00e1 n\u00e2ng c\u1ea5p.\n\nL\u1ec7 ph\u00ed \u0111\u0103ng k\u00fd b\u1eb1ng \u0111\u00fang m\u1ee9c th\u01b0\u1edfng m\u1ed7i v\u00f2ng. Ngo\u1ea1i Ngo\u1ea1i h\u1ea1ng, s\u1ee9c m\u1ea1nh ph\u1ea3i \u0111\u00fang c\u1ea5p c\u1ee7a gi\u1ea3i \u0111ang di\u1ec5n ra. Sau khi \u0111\u0103ng k\u00fd h\u00e3y c\u00f3 m\u1eb7t t\u1ea1i \u0111\u00e2y sau 30 gi\u00e2y, \u0111\u1ebfn tr\u1ec5 s\u1ebd b\u1ecb lo\u1ea1i.");
    }

    private static void register(int n2) {
        if (!TierCupSlotState.allowRegister(n2)) {
            return;
        }
        if (false) {
            KKRBridge.msg("B\u1ea1n \u0111\u00e3 v\u00f4 \u0111\u1ecbch gi\u1ea3i tr\u01b0\u1edbc, vui l\u00f2ng \u0111\u1ee3i sang ng\u00e0y m\u1edbi.");
            return;
        }
        if (registered || active) {
            return;
        }
        if (KKRTierCup.currentMap() != 52) {
            KKRBridge.msg("H\u00e3y \u0111\u0103ng k\u00fd t\u1ea1i \u0110\u1ea1i h\u1ed9i v\u00f5 thu\u1eadt.");
            return;
        }
        if (n2 < 0 || n2 >= DIV.length) {
            return;
        }
        Object object = KKRBridge.player();
        if (object == null) {
            return;
        }
        long l2 = KKRBridge.playerPower(object);
        if (n2 != 4 && (l2 < MIN_POWER[n2] || l2 > MAX_POWER[n2])) {
            KKRBridge.msg(KKRTierCup.powerRequirement(l2));
            return;
        }
        if (n2 < 4) {
            int n3 = KKRBridge.playerGem(object);
            if (n3 < GEM_FEE_REWARD[n2]) {
                KKRBridge.msg("B\u1ea1n kh\u00f4ng \u0111\u1ee7 ng\u1ecdc");
                return;
            }
            KKRBridge.setPlayerGem(object, n3 - GEM_FEE_REWARD[n2]);
        } else {
            long l3 = KKRBridge.playerGold(object);
            if (l3 < GOLD_FEE_REWARD[n2]) {
                KKRBridge.msg("B\u1ea1n kh\u00f4ng \u0111\u1ee7 v\u00e0ng");
                return;
            }
            KKRBridge.setPlayerGold(object, l3 - GOLD_FEE_REWARD[n2]);
        }
        KKRTierCup.purgeTournamentActors(false);
        division = n2;
        round = 0;
        registered = true;
        active = false;
        preparing = false;
        between = false;
        registerUntil = ServerGameClock.nowMillis() + 30000L;
        betweenUntil = 0L;
        fightUntil = 0L;
        prepareUntil = 0L;
        lastCountdown = -1;
        bot = null;
        currentBossId = -1;
        KKRTierCup.buildEntrants(l2);
        TierCupIdentity.applyNames();
        KKRBridge.savePlayer();
        KKRBridge.msg("\u0110\u0103ng k\u00fd gi\u1ea3i " + DIV[n2] + " th\u00e0nh c\u00f4ng. H\u00e3y c\u00f3 m\u1eb7t t\u1ea1i \u0111\u00e2y sau 30 gi\u00e2y, \u0111\u1ebfn tr\u1ec5 s\u1ebd b\u1ecb lo\u1ea1i.");
    }

    private static String powerRequirement(long l2) {
        int n2 = KKRTierCup.powerDivision(l2);
        if (n2 >= 0 && n2 < 4) {
            return "S\u1ee9c m\u1ea1nh c\u1ee7a b\u1ea1n kh\u00f4ng \u0111\u00fang c\u1ea5p c\u1ee7a gi\u1ea3i \u0111ang di\u1ec5n ra.";
        }
        return "S\u1ee9c m\u1ea1nh c\u1ee7a b\u1ea1n kh\u00f4ng ph\u00f9 h\u1ee3p v\u1edbi gi\u1ea3i \u0111ang di\u1ec5n ra.";
    }

    private static void buildEntrants(long l2) {
        entrants = new String[16];
        entrantPower = new long[16];
        entrantPlanet = new int[16];
        entrantHead = new int[16];
        entrantId = new int[16];
        KKRTierCup.entrants[0] = KKRBridge.playerName(KKRBridge.player());
        KKRTierCup.entrantPower[0] = l2;
        KKRTierCup.entrantPlanet[0] = -1;
        KKRTierCup.entrantHead[0] = -1;
        KKRTierCup.entrantId[0] = -1;
        int n2 = (int)(l2 ^ l2 >>> 32) ^ division * 73244475;
        for (int i = 1; i < 16; ++i) {
            int n3 = KKRTierCup.mix(n2 ^ i * -1640531527);
            int n4 = KKRTierCup.positive(n3) % 3;
            int[] nArray = KKR_HEADS[n4];
            int n5 = nArray[KKRTierCup.positive(KKRTierCup.mix(n3 ^ 0x6D2B79F5)) % nArray.length];
            KKRTierCup.entrants[i] = KKRTierCup.uniqueGeneratedName(n4, n3, i);
            KKRTierCup.entrantPlanet[i] = n4;
            KKRTierCup.entrantHead[i] = n5;
            KKRTierCup.entrantId[i] = 940000 + KKRTierCup.positive(KKRTierCup.mix(n3 ^ 0x27D4EB2D)) % 50000;
            int n6 = 70 + KKRTierCup.positive(KKRTierCup.mix(n3 ^ 0x165667B1)) % 61;
            KKRTierCup.entrantPower[i] = Math.max(1L, KKRTierCup.safePercent(l2, n6));
        }
    }

    private static String uniqueGeneratedName(int n2, int n3, int n4) {
        String[] stringArray = n2 == 1 ? NAMEK_NAMES : (n2 == 2 ? SAIYAN_NAMES : ((n3 & 1) == 0 ? EARTH_VN : EARTH_EN));
        String string = stringArray[KKRTierCup.positive(KKRTierCup.mix(n3 ^ n4)) % stringArray.length];
        if (!KKRTierCup.nameAlreadyUsed(string)) {
            return string;
        }
        for (int i = 2; i < 100; ++i) {
            String string2 = string + i;
            if (KKRTierCup.nameAlreadyUsed(string2)) continue;
            return string2;
        }
        return "Bot" + (10000 + KKRTierCup.positive(n3) % 90000);
    }

    private static boolean nameAlreadyUsed(String string) {
        if (entrants == null || string == null) {
            return false;
        }
        for (int i = 0; i < entrants.length; ++i) {
            if (!string.equals(entrants[i])) continue;
            return true;
        }
        return false;
    }

    private static int mix(int n2) {
        n2 ^= n2 >>> 16;
        n2 *= 2146121005;
        n2 ^= n2 >>> 15;
        n2 *= -2073254261;
        n2 ^= n2 >>> 16;
        return n2;
    }

    private static int positive(int n2) {
        return n2 == Integer.MIN_VALUE ? 0 : (n2 < 0 ? -n2 : n2);
    }

    private static int opponentEntrantIndex(int n2) {
        int[] nArray = new int[]{1, 3, 7, 15};
        return nArray[Math.max(0, Math.min(3, n2))];
    }

    private static void showEntrants() {
        if (entrants == null) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("Gi\u1ea3i ").append(DIV[Math.max(0, division)]).append(" - 16 th\u00ed sinh");
        for (int i = 0; i < entrants.length; ++i) {
            stringBuilder.append('\n').append(i + 1).append('.').append(entrants[i]).append(" - ").append(KKRTierCup.fmtPower(entrantPower[i]));
        }
        KKRBridge.msg(stringBuilder.toString());
    }

    private static String fmtPower(long l2) {
        return String.valueOf(l2);
    }

    public static void tick() {
        if (active && between && KKRTierCup.currentMap() == 52) {
            if (ServerGameClock.nowMillis() >= betweenUntil) {
                between = false;
                preparing = true;
                prepareUntil = 0L;
                bot = null;
                currentBossId = -1;
                arenaEnterDeadline = ServerGameClock.nowMillis() + 6000L;
                KKRBridge.teleport(51, 328, 312);
                return;
            }
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        if (registered) {
            if (KKRTierCup.currentMap() == 52) {
                KKRTierCup.purgeTournamentActors(false);
            }
            if (KKRTierCup.currentMap() != 52) {
                KKRTierCup.cancelRegistration("B\u1ea1n r\u1eddi khu \u0111\u0103ng k\u00fd n\u00ean b\u1ecb h\u1ee7y su\u1ea5t thi \u0111\u1ea5u.", false);
                return;
            }
            int n2 = (int)Math.max(0L, (registerUntil - l2 + 999L) / 1000L);
            if ((n2 == 10 || n2 == 5 || n2 <= 3 && n2 > 0) && n2 != lastCountdown) {
                lastCountdown = n2;
                KKRBridge.msg("C\u00f2n " + n2 + " gi\u00e2y \u0111\u1ebfn tr\u1eadn \u0111\u1ea5u");
            }
            if (l2 >= registerUntil) {
                registered = false;
                active = true;
                preparing = true;
                between = false;
                bot = null;
                currentBossId = -1;
                KKRTierCup.purgeTournamentActors(false);
                arenaEnterDeadline = l2 + 6000L;
                prepareUntil = 0L;
                if (!KKRBridge.teleport(51, 328, 312)) {
                    KKRTierCup.finish(false, "Kh\u00f4ng th\u1ec3 v\u00e0o v\u00f5 \u0111\u00e0i");
                }
            }
            return;
        }
        if (!active) {
            KKRTierCup.isolateIdleMaps();
            return;
        }
        if (KKRTierCup.currentMap() != 51) {
            if (l2 > arenaEnterDeadline) {
                KKRTierCup.finish(false, "B\u1ea1n b\u1ecb x\u1eed thua v\u00ec \u0111\u00e3 r\u1eddi kh\u1ecfi tr\u1eadn \u0111\u1ea5u.");
            }
            return;
        }
        if (preparing && bot == null && prepareUntil == 0L) {
            KKRTierCup.purgeTournamentActors(false);
            if (!KKRTierCup.spawnTemporaryOpponent()) {
                KKRTierCup.finish(false, "Kh\u00f4ng th\u1ec3 t\u1ea1o \u0111\u1ed1i th\u1ee7 cho v\u00f2ng \u0111\u1ea5u.");
                return;
            }
            prepareUntil = l2 + 5000L;
            return;
        }
        c_0 c_02 = DH23Access.player();
        if (c_02 == null) {
            return;
        }
        if (between) {
            if (l2 >= betweenUntil) {
                between = false;
                preparing = true;
                prepareUntil = 0L;
                bot = null;
            }
            return;
        }
        if (preparing) {
            if (l2 >= prepareUntil) {
                preparing = false;
                fightUntil = l2 + 181000L;
                nextAiAt = l2;
                nextHitAt = l2 + 700L;
                KKRTierCup.startNativeDuel(c_02);
                KKRBridge.msg("B\u1eaft \u0111\u1ea7u v\u00f2ng " + (round + 1) + "/4!");
            }
            return;
        }
        if (!DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) {
            KKRTierCup.finish(false, "B\u1ea1n b\u1ecb x\u1eed thua v\u00ec ki\u1ec7t s\u1ee9c.");
            return;
        }
        int n3 = DH23Access.x(c_02);
        int n4 = DH23Access.ypos(c_02);
        if (n3 < 158 || n3 > 610 || n4 > 320) {
            KKRTierCup.finish(false, "B\u1ea1n b\u1ecb x\u1eed thua v\u00ec r\u01a1i \u0111\u00e0i.");
            return;
        }
        if (bot == null || !DH23Access.alive(bot) || DH23Access.hp(bot) <= 0L) {
            if (bot != null) {
                KKRTierCup.winRound();
            }
            return;
        }
        KKRTierCup.tickBotAI(c_02, l2);
        if (l2 >= fightUntil) {
            long l3;
            long l4 = DH23Access.hp(c_02);
            if (l4 > (l3 = DH23Access.hp(bot))) {
                KKRTierCup.winRound();
            } else {
                KKRTierCup.finish(false, "B\u1ea1n b\u1ecb x\u1eed thua do h\u1ebft th\u1eddi gian.");
            }
        }
    }

    private static boolean spawnTemporaryOpponent() {
        try {
            c_0 c_02 = DH23Access.player();
            if (c_02 == null) {
                return false;
            }
            int n2 = KKRTierCup.opponentEntrantIndex(round);
            if (entrants == null || entrantPlanet == null || entrantHead == null || entrantId == null || n2 < 0 || n2 >= entrants.length) {
                return false;
            }
            c_0 c_03 = new c_0();
            int n3 = entrantPlanet[n2];
            int n4 = entrantHead[n2];
            currentBossId = entrantId[n2];
            long l2 = Math.max(1000L, DH23Access.maxHp(c_02));
            long l3 = Math.max(100L, DH23Access.attack(c_02));
            int[] nArray = new int[]{80, 95, 110, 125};
            int[] nArray2 = new int[]{78, 88, 98, 108};
            long l4 = Math.max(1000L, KKRTierCup.safePercent(l2, nArray[round]));
            long l5 = Math.max(100L, KKRTierCup.safePercent(l3, nArray2[round]));
            botMaxHp = l4;
            botAttack = l5;
            DH23Access.setId(c_03, currentBossId);
            DH23Access.setZ(c_03, 0);
            DH23Access.setName(c_03, entrants[n2]);
            DH23Access.setD(c_03, n3);
            DH23Access.setHead(c_03, n4);
            DH23Access.setHeadA(c_03, n4);
            DH23Access.setAE(c_03, -1);
            try {
                c_03.L();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            DH23Access.setHead(c_03, n4);
            DH23Access.setHeadA(c_03, n4);
            DH23Access.setAE(c_03, -1);
            DH23Access.setHp(c_03, l4);
            DH23Access.setMaxHp(c_03, l4);
            DH23Access.setT(c_03, l4);
            TierActorIO.initNative(c_03, l4, l5, 443, 312);
            KKRTierCup.setLong(c_03, "f", l5);
            KKRTierCup.setLong(c_03, "b", l4);
            KKRTierCup.setLong(c_03, "d", l4);
            KKRTierCup.setLong(c_03, "e", l4);
            DH23Access.setW(c_03, 1);
            DH23Access.setH(c_03, 4);
            DH23Access.setJ(c_03, 0);
            DH23Access.setF(c_03, true);
            DH23Access.setDir(c_03, -1);
            DH23Access.setAlive(c_03, true);
            DH23Access.setX(c_03, 443);
            DH23Access.setY(c_03, 312);
            DH23Access.setAs(c_03, 312);
            KKRTierCup.setIntTyped(c_03, "g", 443);
            KKRTierCup.setIntTyped(c_03, "h", 312);
            KKRTierCup.setIntTyped(c_03, "N", -1);
            KKRTierCup.setShortTyped(c_03, "n", -1);
            KKRTierCup.setShortTyped(c_03, "o", -1);
            KKRTierCup.setByteTyped(c_03, "e", 0);
            int n5 = KKRTierCup.getByteTyped(c_02, "g", 0);
            KKRTierCup.setByteTyped(c_03, "g", n5 == 8 ? 0 : 8);
            am.U.b(c_03);
            bot = c_03;
            lastBotX = 443;
            stuckTicks = 0;
            TierCupNativeBootstrap.bind(c_03, c_02, n3, l4, l5, 443, 312, entrants[n2], DH23Access.head(c_03), DH23Access.body(c_03), DH23Access.leg(c_03));
            return true;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            KKRTierCup.cleanupBot();
            return false;
        }
    }

    private static void tickBotAI(c_0 c_02, long l2) {
        if (bot == null || c_02 == null) {
            return;
        }
        if (!DH23Access.alive(bot) || !DH23Access.alive(c_02) || DH23Access.hp(bot) <= 0L || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        int n2 = DH23Access.x(bot);
        int n3 = DH23Access.ypos(bot);
        if (n2 < 150 || n2 > 620 || n3 > 325) {
            DH23Access.setX(bot, 443);
            DH23Access.setY(bot, 312);
            DH23Access.setAs(bot, 312);
            TierActorIO.setRenderX(bot, 443);
            TierActorIO.setRenderY(bot, 312);
        }
        TierCupNativeCombat.tick(bot, c_02, l2);
    }

    private static long safePercent(long l2, int n2) {
        if (l2 <= 0L) {
            return 0L;
        }
        if (l2 > Long.MAX_VALUE / (long)Math.max(1, n2)) {
            return Long.MAX_VALUE;
        }
        return l2 * (long)n2 / 100L;
    }

    public static boolean onBossDead(c_0 c_02) {
        W w;
        aK aK2;
        c_0 c_03 = DH23Access.player();
        if (c_03 != null && c_03.var_boolean_q && (aK2 = c_03.var_a_aK_a) != null && (w = aK2.a) != null && TournamentSelfDestructScope.tierSkill(w) == 14) {
            KKRTierCup.finish(false, "B\ufffd\ufffd\ufffdn b\ufffd\ufffd\ufffd x\ufffd\ufffd\ufffd thua v\ufffd\ufffd s\ufffd\ufffd\ufffd d\ufffd\ufffd\ufffdng T\ufffd\ufffd\ufffd ph\ufffd\ufffdt n\ufffd\ufffd\ufffd.");
            return true;
        }
        if (active && c_02 != null && (c_02 == bot || DH23Access.id(c_02) == currentBossId)) {
            KKRTierCup.winRound();
            return true;
        }
        return false;
    }

    private static void winRound() {
        if (!active) {
            return;
        }
        KKRTierCup.cleanupBot();
        KKRTierCup.awardRound();
        if (++round >= 4) {
            KKRTierCup.awardChampion();
            KKRTierCup.finish(true, "Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 v\u00f4 \u0111\u1ecbch gi\u1ea3i " + DIV[Math.max(0, division)] + "!");
            return;
        }
        between = true;
        preparing = false;
        betweenUntil = ServerGameClock.nowMillis() + 4750L;
        KKRBridge.teleport(52, 250, 336);
        KKRBridge.msg("B\u1ea1n \u0111\u00e3 th\u1eafng v\u00f2ng n\u00e0y. Tr\u1eadn ti\u1ebfp theo s\u1eafp di\u1ec5n ra.");
    }

    private static void awardRound() {
        Object object = KKRBridge.player();
        if (object == null || division < 0) {
            return;
        }
        if (division < 4) {
            KKRBridge.setPlayerGem(object, KKRBridge.playerGem(object) + GEM_FEE_REWARD[division]);
        } else {
            KKRBridge.setPlayerGold(object, KKRBridge.playerGold(object) + GOLD_FEE_REWARD[division]);
        }
        long l2 = 10000L + (long)KKRBridge.random(990001);
        KKRBridge.setPlayerGold(object, KKRBridge.playerGold(object) + l2);
        KKRBridge.savePlayer();
    }

    private static void awardChampion() {
        TierCupChampionState.markChampionToday(division);
        Object object = KKRBridge.player();
        if (object == null) {
            return;
        }
        KKRBridge.setPlayerGem(object, KKRBridge.playerGem(object) + 50);
        int n2 = 0;
        for (int i = 220; i <= 224; ++i) {
            if (!KKRTierCup.giveItemReflect(object, i)) continue;
            ++n2;
        }
        KKRBridge.savePlayer();
        KKRBridge.msg("Ph\u1ea7n th\u01b0\u1edfng v\u00f4 \u0111\u1ecbch: 50 ng\u1ecdc v\u00e0 " + n2 + "/5 vi\u00ean \u0111\u00e1 n\u00e2ng c\u1ea5p.");
    }

    private static boolean giveItemReflect(Object object, int n2) {
        try {
            Object object2;
            Object object3;
            Field field = object.getClass().getField("e");
            Object object4 = field.get(object);
            if (object4 == null || !object4.getClass().isArray()) {
                return false;
            }
            int n3 = Array.getLength(object4);
            int n4 = -1;
            for (int i = 0; i < n3; ++i) {
                object3 = Array.get(object4, i);
                if (object3 == null) {
                    n4 = i;
                    break;
                }
                try {
                    object2 = object3.getClass().getMethod("av", new Class[0]);
                    if (!Boolean.TRUE.equals(((Method)object2).invoke(object3, new Object[0]))) continue;
                    n4 = i;
                    break;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            if (n4 < 0) {
                return false;
            }
            Class<?> clazz = Class.forName("a.a.w");
            object3 = clazz.getMethod("b", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            object2 = ((Method)object3).invoke(null, n2, 1, -1, 0);
            if (object2 == null) {
                return false;
            }
            Array.set(object4, n4, object2);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void lose(String string) {
        if (active || registered) {
            KKRTierCup.finish(false, string);
        }
    }

    private static void finish(boolean bl2, String string) {
        TierCupSlotState.markFinish(division, bl2, string);
        KKRTierCup.cleanupBot();
        KKRTierCup.purgeTournamentActors(false);
        registered = false;
        active = false;
        preparing = false;
        between = false;
        betweenUntil = 0L;
        fightUntil = 0L;
        prepareUntil = 0L;
        registerUntil = 0L;
        lastCountdown = -1;
        currentBossId = -1;
        arenaEnterDeadline = 0L;
        if (string != null) {
            KKRBridge.msg(string);
        }
        if (KKRTierCup.currentMap() == 51) {
            KKRBridge.teleport(52, 250, 336);
        }
    }

    private static void cancelRegistration(String string, boolean bl2) {
        Object object;
        if (bl2 && division >= 0 && (object = KKRBridge.player()) != null) {
            if (division < 4) {
                KKRBridge.setPlayerGem(object, KKRBridge.playerGem(object) + GEM_FEE_REWARD[division]);
            } else {
                KKRBridge.setPlayerGold(object, KKRBridge.playerGold(object) + GOLD_FEE_REWARD[division]);
            }
            KKRBridge.savePlayer();
        }
        registered = false;
        registerUntil = 0L;
        lastCountdown = -1;
        KKRTierCup.purgeTournamentActors(false);
        if (string != null) {
            KKRBridge.msg(string);
        }
    }

    private static void cleanupBot() {
        KKRTierCup.stopNativeDuel();
        TierCupNativeCombat.reset();
        try {
            if (bot != null && am.U != null) {
                am.U.a(bot);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        bot = null;
        currentBossId = -1;
        botMaxHp = 0L;
        botAttack = 0L;
        lastBotX = Integer.MIN_VALUE;
        stuckTicks = 0;
    }

    private static void startNativeDuel(c_0 c_02) {
        if (c_02 == null || bot == null) {
            return;
        }
        try {
            KKRTierCup.setByteTyped(c_02, "e", 3);
            KKRTierCup.setByteTyped(bot, "e", 3);
            KKRTierCup.setActorTarget(c_02, bot);
            KKRTierCup.setActorTarget(bot, c_02);
            KKRTierCup.startNativeHudTimer();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void startNativeHudTimer() {
        try {
            Object object = null;
            Field[] fieldArray = am.class.getFields();
            for (Field field : fieldArray) {
                if (!field.getName().equals("a") || field.getType() != am.class) continue;
                object = field.get(null);
                break;
            }
            if (object == null) {
                return;
            }
            Method method = object.getClass().getMethod("cZ", new Class[0]);
            method.invoke(object, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void stopNativeDuel() {
        try {
            c_0 c_02 = DH23Access.player();
            if (c_02 != null) {
                KKRTierCup.setByteTyped(c_02, "e", 0);
                KKRTierCup.clearActorTarget(c_02, bot);
            }
            if (bot != null) {
                KKRTierCup.setByteTyped(bot, "e", 0);
                KKRTierCup.clearActorTarget(bot, c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setActorTarget(Object object, c_0 c_02) {
        if (object == null) {
            return;
        }
        try {
            Field[] fieldArray;
            for (Field field : fieldArray = object.getClass().getFields()) {
                if (!field.getName().equals("a") || field.getType() != c_0.class) continue;
                field.set(object, c_02);
                return;
            }
            for (Field field : fieldArray = object.getClass().getDeclaredFields()) {
                if (!field.getName().equals("a") || field.getType() != c_0.class) continue;
                field.setAccessible(true);
                field.set(object, c_02);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void clearActorTarget(Object object, c_0 c_02) {
        if (object == null) {
            return;
        }
        try {
            Field[] fieldArray;
            for (Field field : fieldArray = object.getClass().getFields()) {
                if (!field.getName().equals("a") || field.getType() != c_0.class) continue;
                if (c_02 == null || field.get(object) == c_02) {
                    field.set(object, null);
                }
                return;
            }
            for (Field field : fieldArray = object.getClass().getDeclaredFields()) {
                if (!field.getName().equals("a") || field.getType() != c_0.class) continue;
                field.setAccessible(true);
                if (c_02 == null || field.get(object) == c_02) {
                    field.set(object, null);
                }
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void purgeTournamentActors(boolean bl2) {
        try {
            if (am.U == null) {
                return;
            }
            c_0 c_02 = DH23Access.player();
            for (int i = am.U.size() - 1; i >= 0; --i) {
                c_0 c_03;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || (c_03 = (c_0)e2) == c_02 || bl2 && c_03 == bot) continue;
                int n2 = DH23Access.z(c_03);
                int n3 = DH23Access.id(c_03);
                if (!KKRTierCup.isKnownTournamentId(n2) && !KKRTierCup.isTempTierId(n3)) continue;
                am.U.o(i);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean isKnownTournamentId(int n2) {
        if (n2 <= -77 && n2 >= -92) {
            return true;
        }
        if (n2 == -20001) {
            return true;
        }
        if (n2 <= -21001 && n2 >= -21012) {
            return true;
        }
        return n2 <= -23001 && n2 >= -23021;
    }

    private static boolean isTempTierId(int n2) {
        return n2 >= 900000000 && n2 <= 900000020;
    }

    private static int currentMap() {
        try {
            return ba.pU;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static void isolateIdleMaps() {
        int n2 = KKRTierCup.currentMap();
        if (n2 == 52 || n2 == 51) {
            KKRTierCup.purgeIds(true, true, true, true);
        } else if (n2 == 186) {
            KKRTierCup.purgeIds(false, true, true, true);
        } else if (n2 == 113) {
            KKRTierCup.purgeIds(true, false, true, true);
        }
    }

    private static void purgeIds(boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        try {
            if (am.U == null) {
                return;
            }
            c_0 c_02 = DH23Access.player();
            for (int i = am.U.size() - 1; i >= 0; --i) {
                c_0 c_03;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || (c_03 = (c_0)e2) == c_02 || c_03 == bot) continue;
                int n2 = DH23Access.z(c_03);
                int n3 = DH23Access.id(c_03);
                boolean bl6 = false;
                if (bl2 && n2 <= -77 && n2 >= -92) {
                    bl6 = true;
                }
                if (bl3 && n2 == -20001) {
                    bl6 = true;
                }
                if (bl4 && n2 <= -21001 && n2 >= -21012) {
                    bl6 = true;
                }
                if (bl5 && (KKRTierCup.isTempTierId(n3) || n2 <= -23001 && n2 >= -23021)) {
                    bl6 = true;
                }
                if (!bl6) continue;
                am.U.o(i);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setLong(Object object, String string, long l2) {
        if (object == null) {
            return;
        }
        try {
            Field[] fieldArray;
            for (Field field : fieldArray = object.getClass().getFields()) {
                if (!field.getName().equals(string) || field.getType() != Long.TYPE) continue;
                field.setLong(object, l2);
                return;
            }
            for (Field field : fieldArray = object.getClass().getDeclaredFields()) {
                if (!field.getName().equals(string) || field.getType() != Long.TYPE) continue;
                field.setAccessible(true);
                field.setLong(object, l2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setIntTyped(Object object, String string, int n2) {
        if (object == null) {
            return;
        }
        try {
            Field[] fieldArray;
            for (Field field : fieldArray = object.getClass().getFields()) {
                if (!field.getName().equals(string) || field.getType() != Integer.TYPE) continue;
                field.setInt(object, n2);
                return;
            }
            for (Field field : fieldArray = object.getClass().getDeclaredFields()) {
                if (!field.getName().equals(string) || field.getType() != Integer.TYPE) continue;
                field.setAccessible(true);
                field.setInt(object, n2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setShortTyped(Object object, String string, int n2) {
        if (object == null) {
            return;
        }
        try {
            Field[] fieldArray;
            for (Field field : fieldArray = object.getClass().getFields()) {
                if (!field.getName().equals(string) || field.getType() != Short.TYPE) continue;
                field.setShort(object, (short)n2);
                return;
            }
            for (Field field : fieldArray = object.getClass().getDeclaredFields()) {
                if (!field.getName().equals(string) || field.getType() != Short.TYPE) continue;
                field.setAccessible(true);
                field.setShort(object, (short)n2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setByteTyped(Object object, String string, int n2) {
        if (object == null) {
            return;
        }
        try {
            Field[] fieldArray;
            for (Field field : fieldArray = object.getClass().getFields()) {
                if (!field.getName().equals(string) || field.getType() != Byte.TYPE) continue;
                field.setByte(object, (byte)n2);
                return;
            }
            for (Field field : fieldArray = object.getClass().getDeclaredFields()) {
                if (!field.getName().equals(string) || field.getType() != Byte.TYPE) continue;
                field.setAccessible(true);
                field.setByte(object, (byte)n2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setBooleanTyped(Object object, String string, boolean bl2) {
        if (object == null) {
            return;
        }
        try {
            Field[] fieldArray;
            for (Field field : fieldArray = object.getClass().getFields()) {
                if (!field.getName().equals(string) || field.getType() != Boolean.TYPE) continue;
                field.setBoolean(object, bl2);
                return;
            }
            for (Field field : fieldArray = object.getClass().getDeclaredFields()) {
                if (!field.getName().equals(string) || field.getType() != Boolean.TYPE) continue;
                field.setAccessible(true);
                field.setBoolean(object, bl2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int getByteTyped(Object object, String string, int n2) {
        if (object == null) {
            return n2;
        }
        try {
            Field[] fieldArray;
            for (Field field : fieldArray = object.getClass().getFields()) {
                if (!field.getName().equals(string) || field.getType() != Byte.TYPE) continue;
                return field.getByte(object);
            }
            for (Field field : fieldArray = object.getClass().getDeclaredFields()) {
                if (!field.getName().equals(string) || field.getType() != Byte.TYPE) continue;
                field.setAccessible(true);
                return field.getByte(object);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n2;
    }

    static {
        division = -1;
        lastCountdown = -1;
        currentBossId = -1;
        lastBotX = Integer.MIN_VALUE;
    }

    public static boolean isTournamentActor(c_0 c_02) {
        return active && c_02 != null && bot == c_02;
    }
}

