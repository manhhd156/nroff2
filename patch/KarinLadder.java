/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.bv_0;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import patch.DH23Access;
import patch.KarinBridge;
import patch.KarinCombatBridge;
import patch.KarinQuestBridge;
import patch.KarinStoryQuest;
import patch.OfflineTraining;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.Store;

public final class KarinLadder {
    private static final String SCOPE = "karin_ladder_scope_v2";
    private static final String KEY = "karin_lad2";
    private static final String OLD_KEY = "karin_ladder_v1";
    private static final String STORY_KEY = "karin_qdone2";
    private static int level;
    private static boolean loaded;
    private static c_0 bot;
    private static int activeStage;
    private static boolean storyChallenge;
    private static long challengeStart;
    private static long nextMove;
    private static long nextAttack;
    private static long nextJump;
    private static long lastGateMessage;
    private static bv_0 hiddenNpc;
    private static int hiddenNpcW;
    private static int hiddenNpcStage;
    private static final int[] MAP;
    private static final int[] BOSS_ID;
    private static final String[] NAME;
    private static final int[] HEAD;
    private static final int[] BODY;
    private static final int[] LEG;
    private static final int[] TYPE;
    private static final long[] HP;
    private static final long[] DAMAGE;
    private static final int[] X;
    private static final int[] Y;

    private KarinLadder() {
    }

    private static void syncScope() {
        block8: {
            try {
                if (!loaded || PlayerScope.changed(SCOPE)) {
                    KarinLadder.cleanupChallenge(false);
                    loaded = true;
                    level = 0;
                    byte[] byArray = Store.read(PlayerScope.key(KEY));
                    if (byArray != null && byArray.length > 0) {
                        level = byArray[0] & 0xFF;
                    } else {
                        byte[] byArray2 = Store.read(PlayerScope.key(OLD_KEY));
                        if (byArray2 != null && byArray2.length > 0) {
                            int n2 = byArray2[0] & 0xFF;
                            level = n2 == 1 ? 0 : n2;
                        }
                        KarinLadder.save();
                    }
                    if (level < 0) {
                        level = 0;
                    }
                    if (level > 6) {
                        level = 6;
                    }
                }
            }
            catch (Throwable throwable) {
                loaded = true;
                if (level >= 0 && level <= 6) break block8;
                level = 0;
            }
        }
    }

    private static void save() {
        try {
            Store.write(PlayerScope.key(KEY), new byte[]{(byte)level});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static int level() {
        KarinLadder.syncScope();
        return level;
    }

    private static boolean storyKarinDone() {
        try {
            byte[] byArray = Store.read(PlayerScope.key(STORY_KEY));
            return byArray != null && byArray.length > 0 && byArray[0] != 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void markStoryKarinDone() {
        try {
            Store.write(PlayerScope.key(STORY_KEY), new byte[]{1});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void repairSkippedStoryKarin() {
    }

    public static boolean storyKarinActive() {
        try {
            Object object = KarinQuestBridge.player();
            return object != null && KarinQuestBridge.task(object) == 10 && KarinQuestBridge.step(object) == 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean canTravel(int n2, int n3) {
        Object object;
        KarinLadder.syncScope();
        if (n3 == 111 && (object = KarinQuestBridge.player()) != null && KarinQuestBridge.power(object) > 1500000L) {
            long l2 = ServerGameClock.nowMillis();
            if (l2 - lastGateMessage >= 1500L) {
                lastGateMessage = l2;
                DH23Access.message("S\u1ee9c m\u1ea1nh ph\u1ea3i d\u01b0\u1edbi 1,5 tri\u1ec7u m\u1edbi v\u00e0o \u0111\u01b0\u1ee3c");
            }
            return false;
        }
        int n4 = 0;
        String string = null;
        if (n2 == 46 && n3 == 45) {
            n4 = 2;
            string = "H\u00e3y th\u00e1ch \u0111\u1ea5u Yajir\u00f4 r\u1ed3i Th\u1ea7n M\u00e8o tr\u01b0\u1edbc khi l\u00ean Th\u1ea7n \u0110i\u1ec7n";
        } else if (n2 == 45 && n3 == 48) {
            n4 = 4;
            string = "H\u00e3y th\u00e1ch \u0111\u1ea5u h\u1ebft c\u00e1c \u0111\u1ed1i th\u1ee7 t\u1ea1i Th\u1ea7n \u0110i\u1ec7n tr\u01b0\u1edbc";
        } else if (n2 == 48 && n3 == 50) {
            n4 = 6;
            string = "H\u00e3y th\u00e1ch \u0111\u1ea5u h\u1ebft c\u00e1c \u0111\u1ed1i th\u1ee7 t\u1ea1i H\u00e0nh Tinh Kaio tr\u01b0\u1edbc";
        }
        if (n4 != 0 && level < n4) {
            long l3 = ServerGameClock.nowMillis();
            if (l3 - lastGateMessage >= 2200L) {
                lastGateMessage = l3;
                DH23Access.message(string);
            }
            return false;
        }
        return true;
    }

    public static boolean onNpcSelectPacket(byte[] byArray) {
        if (byArray == null || byArray.length < 3) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = dataInputStream.readUnsignedShort();
            int n3 = dataInputStream.readUnsignedByte();
            return KarinLadder.onNpcSelect(n2, ba.pU, n3);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean onNpcSelect(int n2, int n3, int n4) {
        if (OfflineTraining.handleNpcSelect(n2, n3, n4)) {
            return true;
        }
        KarinLadder.syncScope();
        if (activeStage >= 0 && (n2 == 18 && n3 == 46 || n2 == 19 && n3 == 45 || n2 == 20 && n3 == 48)) {
            DH23Access.message("H\u00e3y ho\u00e0n th\u00e0nh tr\u1eadn th\u00e1ch \u0111\u1ea5u hi\u1ec7n t\u1ea1i tr\u01b0\u1edbc");
            return true;
        }
        if (n2 == 18 && n3 == 46) {
            if (KarinLadder.storyKarinActive()) {
                if (n4 == 3) {
                    return KarinLadder.startChallenge(1, true);
                }
            }
            if (level == 0 && n4 == 2) {
                return KarinLadder.startChallenge(0, false);
            }
            if (level == 1 && n4 == 2) {
                return KarinLadder.startChallenge(1, false);
            }
            return false;
        }
        if (n2 == 19 && n3 == 45) {
            if (level == 2 && n4 == 2) {
                return KarinLadder.startChallenge(2, false);
            }
            if (level == 3 && n4 == 2) {
                return KarinLadder.startChallenge(3, false);
            }
            if (level >= 4 && n4 == 3) {
                KarinBridge.travel(48, 200, 336);
                return true;
            }
            return false;
        }
        if (n2 == 20 && n3 == 48) {
            if (level == 4 && n4 == 2) {
                return KarinLadder.startChallenge(4, false);
            }
            if (level == 5 && n4 == 2) {
                return KarinLadder.startChallenge(5, false);
            }
            return false;
        }
        return false;
    }

    private static boolean startChallenge(int n2, boolean bl2) {
        block10: {
            block8: {
                block9: {
                    KarinLadder.syncScope();
                    if (n2 < 0 || n2 > 5) {
                        return true;
                    }
                    if (activeStage >= 0) {
                        DH23Access.message("H\u00e3y ho\u00e0n th\u00e0nh tr\u1eadn th\u00e1ch \u0111\u1ea5u hi\u1ec7n t\u1ea1i tr\u01b0\u1edbc");
                        return true;
                    }
                    if (!bl2) break block8;
                    if (n2 != 1) break block9;
                    if (KarinLadder.storyKarinActive()) break block10;
                }
                DH23Access.message("Ch\u01b0a \u0111\u1ebfn l\u00fac th\u00e1ch \u0111\u1ea5u Th\u1ea7n M\u00e8o trong nhi\u1ec7m v\u1ee5");
                return true;
            }
            if (n2 == 0 && !KarinStoryQuest.canStartYajiroChallenge()) {
                DH23Access.message("H\u00e3y ho\u00e0n th\u00e0nh th\u1eed th\u00e1ch Th\u1ea7n M\u00e8o trong nhi\u1ec7m v\u1ee5 tr\u01b0\u1edbc");
                return true;
            }
            if (level != n2) {
                DH23Access.message("H\u00e3y ho\u00e0n th\u00e0nh c\u00e1c \u0111\u1ed1i th\u1ee7 theo \u0111\u00fang th\u1ee9 t\u1ef1");
                return true;
            }
        }
        activeStage = n2;
        storyChallenge = bl2;
        challengeStart = ServerGameClock.nowMillis();
        nextMove = 0L;
        nextAttack = 0L;
        nextJump = 0L;
        bot = null;
        KarinLadder.hideChallengeNpc(n2);
        if (n2 == 3) {
            DH23Access.message("Th\u01b0\u1ee3ng \u0110\u1ebf \u0111ang ch\u1edd con trong Ph\u00f2ng t\u1eadp th\u1eddi gian");
            KarinBridge.travel(49, X[n2], Y[n2]);
        } else {
            KarinLadder.spawn(n2);
        }
        return true;
    }

    private static void spawn(int n2) {
        if (n2 < 0 || n2 > 5 || bot != null) {
            return;
        }
        try {
            c_0 c_02 = new c_0();
            DH23Access.setId(c_02, BOSS_ID[n2]);
            DH23Access.setZ(c_02, BOSS_ID[n2]);
            DH23Access.setAlive(c_02, true);
            DH23Access.setName(c_02, NAME[n2]);
            DH23Access.setD(c_02, TYPE[n2]);
            DH23Access.setHead(c_02, HEAD[n2]);
            DH23Access.setHeadA(c_02, HEAD[n2]);
            DH23Access.setBody(c_02, BODY[n2]);
            DH23Access.setLeg(c_02, LEG[n2]);
            DH23Access.setAE(c_02, -1);
            DH23Access.setHp(c_02, HP[n2]);
            DH23Access.setMaxHp(c_02, HP[n2]);
            DH23Access.setT(c_02, HP[n2]);
            KarinBridge.initNative(c_02, HP[n2], DAMAGE[n2], X[n2], Y[n2]);
            DH23Access.setW(c_02, 1);
            DH23Access.setJ(c_02, 0);
            DH23Access.setH(c_02, 10);
            KarinCombatBridge.configure(c_02);
            DH23Access.setX(c_02, X[n2]);
            DH23Access.setY(c_02, Y[n2]);
            KarinBridge.setRenderX(c_02, X[n2]);
            KarinBridge.setRenderY(c_02, Y[n2]);
            DH23Access.setDir(c_02, 1);
            DH23Access.setF(c_02, true);
            am.U.b(c_02);
            bot = c_02;
            DH23Access.message(new StringBuilder().append("B\u1eaft \u0111\u1ea7u th\u00e1ch \u0111\u1ea5u v\u1edbi ").append(NAME[n2]).toString());
        }
        catch (Throwable throwable) {
            KarinLadder.cleanupChallenge(false);
            DH23Access.message("Kh\u00f4ng th\u1ec3 b\u1eaft \u0111\u1ea7u tr\u1eadn th\u00e1ch \u0111\u1ea5u");
        }
    }

    private static void win() {
        int n2 = activeStage;
        if (n2 < 0 || n2 > 5) {
            return;
        }
        boolean bl2 = storyChallenge;
        KarinLadder.cleanupBot();
        if (bl2 && n2 == 1) {
            KarinLadder.markStoryKarinDone();
            KarinStoryQuest.onLadderWin(0);
        } else {
            if (level == n2) {
                if (++level > 6) {
                    level = 6;
                }
                KarinLadder.save();
            }
            KarinStoryQuest.onLadderWin(n2);
        }
        KarinLadder.restoreChallengeNpc(n2);
        activeStage = -1;
        storyChallenge = false;
        challengeStart = 0L;
        if (bl2) {
            DH23Access.message("\u0110\u00e3 \u0111\u00e1nh th\u1eafng Th\u1ea7n M\u00e8o. Ti\u1ebfn tr\u00ecnh leo th\u00e1p th\u01b0\u1eddng b\u1eaft \u0111\u1ea7u t\u1eeb Yajir\u00f4.");
        } else {
            DH23Access.message(new StringBuilder().append("\u0110\u00e3 chi\u1ebfn th\u1eafng ").append(NAME[n2]).append(" - ti\u1ebfn tr\u00ecnh leo th\u00e1p: ").append(level).append("/6").toString());
        }
        if (n2 == 3) {
            try {
                KarinBridge.travel(45, 348, 408);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void cleanupBot() {
        try {
            if (bot != null) {
                am.U.removeElement(bot);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        bot = null;
    }

    private static void cleanupChallenge(boolean bl2) {
        KarinLadder.cleanupBot();
        if (bl2 && activeStage >= 0) {
            DH23Access.message("Tr\u1eadn th\u00e1ch \u0111\u1ea5u \u0111\u00e3 k\u1ebft th\u00fac");
        }
        if (activeStage >= 0) {
            KarinLadder.restoreChallengeNpc(activeStage);
        }
        activeStage = -1;
        storyChallenge = false;
        challengeStart = 0L;
        nextMove = 0L;
        nextAttack = 0L;
        nextJump = 0L;
    }

    public static boolean isActiveChallengeEntity(c_0 c_02) {
        return c_02 != null && activeStage >= 0 && bot == c_02;
    }

    public static void tick() {
        KarinLadder.syncScope();
        if (activeStage < 0) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        int n2 = ba.pU;
        int n3 = MAP[activeStage];
        if (n2 != n3) {
            if (bot == null && l2 - challengeStart < 2500L) {
                return;
            }
            KarinLadder.cleanupChallenge(false);
            return;
        }
        if (bot == null) {
            KarinLadder.spawn(activeStage);
            if (bot == null) {
                return;
            }
        }
        if (DH23Access.hp(bot) <= 0L || !DH23Access.alive(bot)) {
            KarinLadder.win();
            return;
        }
        c_0 c_02 = DH23Access.player();
        if (c_02 == null) {
            return;
        }
        int n4 = DH23Access.x(c_02);
        int n5 = DH23Access.ypos(c_02);
        int n6 = DH23Access.x(bot);
        int n7 = DH23Access.ypos(bot);
        int n8 = n4 - n6;
        int n9 = n8 < 0 ? -n8 : n8;
        int n10 = n5 - n7;
        int n11 = n10 < 0 ? -n10 : n10;
        KarinCombatBridge.forceTarget(c_02, bot);
        if (l2 >= nextJump && n9 <= 170) {
            int n12 = (l2 / 650L & 1L) == 0L ? -42 : 42;
            int n13 = 30 + (int)(l2 / 170L % 17L);
            int n14 = n12 < 0 ? -1 : 1;
            bot.b(n4 + n12, n5 - n13, 1);
            DH23Access.setDir(bot, n14);
            nextMove = l2 + 260L;
            nextJump = l2 + 1180L + l2 % 360L;
        } else if (l2 >= nextMove) {
            if (n9 > 42 || n11 > 38) {
                int n15;
                int n16 = n8 >= 0 ? 1 : -1;
                int n17 = n4 - n16 * 32;
                int n18 = n17 - n6;
                int n19 = n15 = n18 < 0 ? -n18 : n18;
                if (n15 > 85) {
                    n17 = n6 + (n18 > 0 ? 80 : -80);
                }
                bot.b(n17, n5, 0);
                DH23Access.setDir(bot, n16);
                nextMove = l2 + 300L;
            } else {
                int n20 = (l2 / 760L & 1L) == 0L ? -30 : 30;
                bot.b(n4 + n20, n5, 1);
                nextMove = l2 + 560L;
            }
        }
        if (n9 <= 95 && n11 <= 85 && l2 >= nextAttack) {
            KarinCombatBridge.attack(bot, c_02);
            DH23Access.damage(c_02, DAMAGE[activeStage]);
            nextAttack = l2 + 820L;
        }
    }

    private static int npcTemplateForStage(int n2) {
        switch (n2) {
            case 1: {
                return 18;
            }
            case 3: {
                return 19;
            }
            case 5: {
                return 20;
            }
        }
        return -1;
    }

    public static void ensureKarinStoryStage() {
        KarinLadder.syncScope();
        try {
            Object object = KarinQuestBridge.player();
            if (object != null && KarinQuestBridge.task(object) == 10 && KarinQuestBridge.step(object) == 0) {
                KarinLadder.cleanupChallenge(false);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        activeStage = -1;
        hiddenNpcStage = -1;
        MAP = new int[]{46, 46, 45, 49, 48, 48};
        BOSS_ID = new int[]{-358, -357, -359, -360, -361, -362};
        NAME = new String[]{"Yajir\u00f4", "Karin", "Mr.P\u00f4P\u00f4", "Th\u01b0\u1ee3ng \u0110\u1ebf", "Kh\u1ec9 Bubbles", "Th\u1ea7n V\u0169 Tr\u1ee5"};
        HEAD = new int[]{77, 89, 83, 86, 95, 98};
        BODY = new int[]{78, 90, 84, 87, 96, 99};
        LEG = new int[]{79, 91, 85, 88, 97, 100};
        TYPE = new int[]{2, 2, 0, 2, 0, 2};
        HP = new long[]{1100L, 500L, 5100L, 1000L, 30000L, 45000L};
        DAMAGE = new long[]{1100L, 500L, 1100L, 10000L, 30000L, 45000L};
        X = new int[]{320, 420, 295, 408, 420, 420};
        Y = new int[]{408, 408, 408, 436, 408, 240};
    }

    private static void hideChallengeNpc(int n2) {
        int n3;
        if (hiddenNpc != null) {
            KarinLadder.restoreChallengeNpc(hiddenNpcStage);
        }
        if ((n3 = KarinLadder.npcTemplateForStage(n2)) >= 0 && am.var_a_O_Y != null) {
            for (int i = am.var_a_O_Y.size() - 1; i >= 0; --i) {
                bv_0 bv_02 = (bv_0)am.var_a_O_Y.elementAt(i);
                if (bv_02 == null || bv_02.var_a_o_0_a == null || bv_02.var_a_o_0_a.cU != n3) continue;
                hiddenNpc = bv_02;
                hiddenNpcW = bv_02.var_int_w;
                hiddenNpcStage = n2;
                bv_02.gg = true;
                bv_02.var_int_w = 15;
                c_0 c_02 = c_0.a_c_0_a();
                if (c_02 != null && c_02.var_a_bv_0_a == bv_02) {
                    c_02.var_a_bv_0_a = null;
                }
                am.var_a_O_Y.o(i);
                break;
            }
        }
    }

    private static void restoreChallengeNpc(int n2) {
        bv_0 bv_02 = hiddenNpc;
        if (bv_02 != null && n2 == hiddenNpcStage) {
            bv_02.gg = false;
            bv_02.var_int_w = hiddenNpcW;
            if (ba.pU == MAP[n2] && am.var_a_O_Y != null && !am.var_a_O_Y.contains(bv_02)) {
                am.var_a_O_Y.b(bv_02);
            }
            hiddenNpc = null;
            hiddenNpcStage = -1;
            hiddenNpcW = 0;
        }
    }
}

