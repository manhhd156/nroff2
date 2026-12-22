/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.w_0;
import a.c_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.BGAccess;
import patch.BGState;
import patch.BlackWhiteGreenDrop;
import patch.DH23Access;
import patch.DT;
import patch.LegendQuest;
import patch.PlayerScope;
import patch.RoseGreenDrop;
import patch.Store;
import patch.WorldBossNativeClock;

public final class BG {
    public static final int BLACK = -30101;
    public static final int SUPER = -30102;
    public static final int WHITE = -30103;
    private static final long RESPAWN_MS = 600000L;
    private static final String STATE_KEY = "black_goku_chain_v1";
    private static final int MAGIC = 1111968561;
    private static final int[] MAPS = new int[]{92, 93, 94, 96, 97, 98};
    private static final int WHITE_MAP = 209;
    private static final long WHITE_RESPAWN_MS = 1200000L;
    private static final String WHITE_STATE_KEY = "black_goku_white_v1";
    private static final int WHITE_MAGIC = 1111967281;
    private static int stage;
    private static int mapId;
    private static long respawnAt;
    private static boolean initialized;
    private static boolean whiteAlive;
    private static long whiteRespawnAt;
    private static boolean whiteInitialized;
    private static final int[][] SKILLS;

    private BG() {
    }

    public static int[][] skills() {
        return SKILLS;
    }

    public static boolean isBoss(int n2) {
        return n2 == -30101 || n2 == -30102 || n2 == -30103;
    }

    private static boolean playerReady() {
        try {
            return BGAccess.playerReady();
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int randomMap() {
        try {
            return MAPS[BGAccess.random(MAPS.length)];
        }
        catch (Throwable throwable) {
            return 92;
        }
    }

    private static boolean validMap(int n2) {
        for (int i = 0; i < MAPS.length; ++i) {
            if (MAPS[i] != n2) continue;
            return true;
        }
        return false;
    }

    private static String mapName(int n2) {
        switch (n2) {
            case 92: {
                return "Th\u00e0nh ph\u1ed1 ph\u00eda \u0111\u00f4ng";
            }
            case 93: {
                return "Th\u00e0nh ph\u1ed1 ph\u00eda nam";
            }
            case 94: {
                return "\u0110\u1ea3o Bal\u00ea";
            }
            case 96: {
                return "Cao nguy\u00ean";
            }
            case 97: {
                return "Th\u00e0nh ph\u1ed1 ph\u00eda b\u1eafc";
            }
            case 98: {
                return "Ng\u1ecdn n\u00fai ph\u00eda b\u1eafc";
            }
        }
        StringBuffer stringBuffer = new StringBuffer("map ");
        stringBuffer.append(n2);
        return stringBuffer.toString();
    }

    private static String bossName() {
        return stage == 2 ? "Super Black Goku" : "Black Goku";
    }

    private static void announce() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(BG.bossName()).append(" \u0111\u00e3 xu\u1ea5t hi\u1ec7n \u1edf ").append(BG.mapName(mapId));
            BGAccess.announce(stringBuffer.toString());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void announceWhite() {
        try {
            BGAccess.announce("Black Goku SSJ White \u0111\u00e3 xu\u1ea5t hi\u1ec7n \u1edf \u0110\u1ea1i l\u1ed9 giao chi\u1ebfn");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void saveState() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1111968561);
            dataOutputStream.writeInt(stage);
            dataOutputStream.writeInt(mapId);
            dataOutputStream.writeLong(respawnAt);
            dataOutputStream.flush();
            Store.write(BGState.key(), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean loadState() {
        try {
            byte[] byArray = Store.read(BGState.key());
            if (byArray == null || byArray.length < 20) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1111968561) {
                return false;
            }
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            if (n2 < 0 || n2 > 2 || !BG.validMap(n3)) {
                return false;
            }
            if (n2 != 0) {
                l2 = 0L;
            }
            stage = n2;
            mapId = n3;
            respawnAt = l2;
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void saveWhiteState() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1111967281);
            dataOutputStream.writeBoolean(whiteAlive);
            dataOutputStream.writeLong(whiteRespawnAt);
            dataOutputStream.flush();
            Store.write(PlayerScope.key("black_goku_white_v2"), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean loadWhiteState() {
        try {
            byte[] byArray = Store.read(PlayerScope.key("black_goku_white_v2"));
            if (byArray == null || byArray.length < 13) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1111967281) {
                return false;
            }
            whiteAlive = dataInputStream.readBoolean();
            whiteRespawnAt = dataInputStream.readLong();
            if (whiteAlive) {
                whiteRespawnAt = 0L;
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void start(boolean bl2) {
        stage = 1;
        mapId = BG.randomMap();
        respawnAt = 0L;
        BG.saveState();
        if (bl2) {
            BG.announce();
        }
    }

    private static void startWhite(boolean bl2) {
        whiteAlive = true;
        whiteRespawnAt = 0L;
        BG.saveWhiteState();
        if (bl2) {
            BG.announceWhite();
        }
    }

    public static synchronized void tick() {
        BG.scopeWhite();
        if (BGState.changed()) {
            stage = 0;
            mapId = 0;
            respawnAt = 0L;
            initialized = false;
        }
        if (!BG.playerReady()) {
            return;
        }
        long l2 = WorldBossNativeClock.nowMillis();
        if (!initialized) {
            initialized = true;
            if (!BG.loadState()) {
                BG.start(true);
            } else if (stage == 1 || stage == 2) {
                BG.announce();
            }
        } else if (stage == 0 && l2 >= respawnAt) {
            BG.start(true);
        }
        if (!whiteInitialized) {
            whiteInitialized = true;
            if (!BG.loadWhiteState()) {
                BG.startWhite(true);
            } else if (whiteAlive) {
                BG.announceWhite();
            }
        } else if (!whiteAlive && l2 >= whiteRespawnAt) {
            BG.startWhite(true);
        }
    }

    public static synchronized int allowed(int n2, int n3) {
        BG.scopeWhite();
        if (BGState.changed()) {
            stage = 0;
            mapId = 0;
            respawnAt = 0L;
            initialized = false;
        }
        if (!BG.playerReady() && BG.isBoss(n2)) {
            return 0;
        }
        if (n2 == -30103) {
            if (!whiteInitialized) {
                return 0;
            }
            return whiteAlive && n3 == 209 ? 1 : 0;
        }
        if (n2 != -30101 && n2 != -30102) {
            return -1;
        }
        if (!initialized) {
            return 0;
        }
        if (n3 != mapId) {
            return 0;
        }
        if (n2 == -30101) {
            return stage == 1 ? 1 : 0;
        }
        return stage == 2 ? 1 : 0;
    }

    private static int randomLarge(int n2) {
        if (n2 <= 1) {
            return 0;
        }
        long l2 = BGAccess.random(32768);
        long l3 = BGAccess.random(32768);
        return (int)((l2 << 15 | l3) % (long)n2);
    }

    public static long adjustDamage(int n2, long l2) {
        try {
            if (n2 == -30101) {
                return 500000L + (long)BG.randomLarge(500001);
            }
            if (n2 == -30102) {
                return 600000L + (long)BG.randomLarge(900001);
            }
            if (n2 == -30103) {
                return 800000L + (long)BG.randomLarge(700001);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return l2;
    }

    private static m anchor(c_0 c_02) {
        m m2 = new m();
        m2.cp = DH23Access.x(c_02);
        m2.cq = DH23Access.ypos(c_02);
        m2.cI = 1;
        return m2;
    }

    private static void attract(int n2) {
        if (n2 >= 0) {
            try {
                DT.autoAttract(n2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static int godTier() {
        int n2 = BGAccess.random(100);
        if (n2 < 70) {
            return 1;
        }
        if (n2 < 95) {
            return 2;
        }
        return 3;
    }

    private static int dropGodShoe(m m2) {
        int n2 = BGAccess.random(3);
        int n3 = n2 == 0 ? 563 : (n2 == 1 ? 565 : 567);
        int n4 = 100 + BGAccess.random(15);
        int[] nArray = new int[6];
        int[] nArray2 = new int[6];
        int n5 = 0;
        int n6 = n3 == 563 ? 48000 : (n3 == 565 ? 50000 : 46000);
        int n7 = n6 * n4 / 100;
        nArray[n5] = 23;
        nArray2[n5++] = n7 / 1000;
        nArray[n5] = 28;
        nArray2[n5++] = n3 == 567 ? n7 * 150 / 1000 : n7 / 20;
        if (n4 > 100) {
            nArray[n5] = 206;
            nArray2[n5++] = n4 - 100;
        }
        if (BGAccess.random(100) < 30 && BGAccess.random(100) < 70) {
            nArray[n5] = BGAccess.random(2) == 0 ? 86 : 87;
            nArray2[n5++] = 0;
        }
        nArray[n5] = 21;
        nArray2[n5++] = 15 + BGAccess.random(2);
        nArray[n5] = 107;
        nArray2[n5++] = BG.godTier();
        int[] nArray3 = new int[n5];
        int[] nArray4 = new int[n5];
        for (int i = 0; i < n5; ++i) {
            nArray3[i] = nArray[i];
            nArray4[i] = nArray2[i];
        }
        return BGAccess.dropOptions(m2, n3, 1, nArray3, nArray4);
    }

    private static int randBetween(int n2, int n3) {
        return n2 + BGAccess.random(n3 - n2 + 1);
    }

    private static int dropWhiteCostume(m m2) {
        int[] nArray = new int[]{50, 77, 103, 106, 47, 14, 5};
        int[] nArray2 = new int[]{BG.randBetween(30, 100), BG.randBetween(30, 100), BG.randBetween(30, 100), 0, 50, 20, BG.randBetween(10, 30)};
        return BGAccess.dropOptions(m2, 904, 1, nArray, nArray2);
    }

    private static void dropChainLoot(c_0 c_02) {
        try {
            m m2 = BG.anchor(c_02);
            BG.attract(BGAccess.drop5(m2, 1070, 10, -1, 0));
            BG.attract(w_0.drop5WithGold(m2, 190, 20000000, 0, 0));
            if (LegendQuest.allowTimeRingFromBoss(c_02) && w_0.rollDrop(100, 30)) {
                BG.attract(BGAccess.drop5(m2, 992, 1, -1, 0));
            }
            if (w_0.rollDrop(100, 50)) {
                BG.attract(BG.dropGodShoe(m2));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void dropWhiteLoot(c_0 c_02) {
        BlackWhiteGreenDrop.tryDrop(c_02);
        try {
            m m2 = BG.anchor(c_02);
            BG.attract(BGAccess.drop5(m2, 1070, 15, -1, 0));
            BG.attract(BGAccess.drop5(m2, 14, 1, -1, 0));
            if (w_0.rollDrop(100, 80)) {
                BG.attract(BG.dropWhiteCostume(m2));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean onDead(c_0 c_02) {
        int n2;
        BG.scopeWhite();
        if (BGState.changed()) {
            stage = 0;
            mapId = 0;
            respawnAt = 0L;
            initialized = false;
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
        if (n2 == -30103) {
            if (whiteAlive) {
                BG.dropWhiteLoot(c_02);
                whiteAlive = false;
                whiteRespawnAt = WorldBossNativeClock.nowMillis() + 1200000L;
                BG.saveWhiteState();
            }
            return true;
        }
        if (n2 == -30101) {
            if (stage == 1) {
                BG.dropChainLoot(c_02);
                stage = 2;
                respawnAt = 0L;
                BG.saveState();
                BG.announce();
            }
            return true;
        }
        if (n2 == -30102) {
            if (stage == 2) {
                c_0 c_03 = c_02;
                RoseGreenDrop.tryDrop(c_03);
                BG.dropChainLoot(c_03);
                stage = 0;
                respawnAt = WorldBossNativeClock.nowMillis() + 600000L;
                BG.saveState();
            }
            return true;
        }
        return false;
    }

    private static String remain(long l2) {
        long l3 = l2 - WorldBossNativeClock.nowMillis();
        if (l3 <= 0L) {
            return "s\u1eafp xu\u1ea5t hi\u1ec7n";
        }
        long l4 = (l3 + 999L) / 1000L;
        long l5 = l4 / 60L;
        long l6 = l4 % 60L;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(l5).append(':');
        if (l6 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l6);
        return stringBuffer.toString();
    }

    public static synchronized String statusLine() {
        BG.scopeWhite();
        if (BGState.changed()) {
            stage = 0;
            mapId = 0;
            respawnAt = 0L;
            initialized = false;
        }
        if (!BG.playerReady()) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (stage == 1) {
            stringBuffer.append("\nBlack Goku - ").append(BG.mapName(mapId));
        } else if (stage == 2) {
            stringBuffer.append("\nSuper Black Goku - ").append(BG.mapName(mapId));
        } else {
            stringBuffer.append("\nBlack Goku - h\u1ed3i sinh sau ").append(BG.remain(respawnAt));
        }
        if (whiteAlive) {
            stringBuffer.append("\nBlack Goku SSJ White - \u0110\u1ea1i l\u1ed9 giao chi\u1ebfn");
        } else {
            stringBuffer.append("\nBlack Goku SSJ White - h\u1ed3i sinh sau ").append(BG.remain(whiteRespawnAt));
        }
        return stringBuffer.toString();
    }

    public static synchronized int currentStage() {
        if (BGState.changed()) {
            stage = 0;
            mapId = 0;
            respawnAt = 0L;
            initialized = false;
        }
        return stage;
    }

    public static synchronized int currentMap() {
        if (BGState.changed()) {
            stage = 0;
            mapId = 0;
            respawnAt = 0L;
            initialized = false;
        }
        return mapId;
    }

    public static synchronized long respawnAt() {
        if (BGState.changed()) {
            stage = 0;
            mapId = 0;
            respawnAt = 0L;
            initialized = false;
        }
        return respawnAt;
    }

    public static synchronized boolean whiteAlive() {
        BG.scopeWhite();
        return whiteAlive;
    }

    public static synchronized long whiteRespawnAt() {
        BG.scopeWhite();
        return whiteRespawnAt;
    }

    static {
        mapId = 92;
        SKILLS = new int[][]{{0, 7, 850, 100}, {1, 7, 1300, 100}};
    }

    private static void scopeWhite() {
        if (PlayerScope.changed("boss_black_white")) {
            whiteAlive = false;
            whiteRespawnAt = 0L;
            whiteInitialized = false;
        }
    }

    public static synchronized void debugClearTime() {
        BG.scopeWhite();
        if (!initialized) {
            initialized = true;
            BG.loadState();
        }
        if (!whiteInitialized) {
            whiteInitialized = true;
            BG.loadWhiteState();
        }
        respawnAt = 0L;
        whiteRespawnAt = 0L;
        BG.saveState();
        BG.saveWhiteState();
    }
}

