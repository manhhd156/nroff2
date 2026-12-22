/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.w_0;
import a.am;
import a.bE;
import a.ba;
import a.c_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.BG;
import patch.CDRDNativeClock;
import patch.GroundAttract;
import patch.KKRBridge;
import patch.KKRClan;
import patch.PlayerScope;
import patch.Store;

public final class CDRD {
    private static final int MAGIC = 1128550980;
    private static final int VERSION = 2;
    private static final long DURATION = 1800000L;
    private static final long COOLDOWN = 0x6DDD00L;
    private static final int FIRST_MAP = 141;
    private static final int LAST_MAP = 144;
    private static final int EXIT_MAP = 5;
    private static final int EXIT_X = 732;
    private static final int EXIT_Y = 360;
    private static boolean loaded;
    private static String loadedKey;
    private static boolean active;
    private static int level;
    private static long startAt;
    private static long endAt;
    private static long cooldownUntil;
    private static int clearMask;
    private static long dead141;
    private static long dead142;
    private static long dead143;
    private static int phase;
    private static int bossStage;
    private static long bossHp;
    private static boolean won;
    private static long exitAt;
    private static int lastMap;
    private static boolean pendingInput;
    private static long inputAt;
    private static boolean exitPending;
    private static long lastExitAttempt;
    private static long lastRmsSnapshot;
    private static long nextBossSpawn;
    private static int lastWarnSecond;
    private static m bossMob;
    private static bE hud;
    private static int hudSeconds;
    private static int hudMode;
    private static boolean savePending;
    private static String saveName;
    private static boolean pActive;
    private static int pLevel;
    private static long pStartAt;
    private static long pEndAt;
    private static long pCooldownUntil;
    private static int pClearMask;
    private static long pDead141;
    private static long pDead142;
    private static long pDead143;
    private static int pPhase;
    private static int pBossStage;
    private static long pBossHp;
    private static boolean pWon;
    private static long pExitAt;
    private static int pLastMap;

    private CDRD() {
    }

    private static String key() {
        try {
            return PlayerScope.key("cdrd_v1");
        }
        catch (Throwable throwable) {
            return "cdrd_v1_none";
        }
    }

    public static boolean isMap(int n2) {
        return n2 >= 141 && n2 <= 144;
    }

    private static int bit(int n2) {
        if (n2 < 141 || n2 > 143) {
            return 0;
        }
        return 1 << n2 - 141;
    }

    private static long deadMaskFor(int n2) {
        if (n2 == 141) {
            return dead141;
        }
        if (n2 == 142) {
            return dead142;
        }
        if (n2 == 143) {
            return dead143;
        }
        return 0L;
    }

    private static void setDeadMaskFor(int n2, long l2) {
        if (n2 == 141) {
            dead141 = l2;
        } else if (n2 == 142) {
            dead142 = l2;
        } else if (n2 == 143) {
            dead143 = l2;
        }
    }

    private static Object player() {
        try {
            return KKRBridge.player();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static String playerName(Object object) {
        try {
            return KKRBridge.playerName(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void msg(String string) {
        try {
            KKRBridge.msg(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void clearRuntime() {
        active = false;
        level = 0;
        startAt = 0L;
        endAt = 0L;
        cooldownUntil = 0L;
        clearMask = 0;
        dead143 = 0L;
        dead142 = 0L;
        dead141 = 0L;
        phase = 0;
        bossStage = 0;
        bossHp = 0L;
        won = false;
        exitAt = 0L;
        lastMap = 0;
        pendingInput = false;
        inputAt = 0L;
        exitPending = false;
        lastExitAttempt = 0L;
        lastRmsSnapshot = 0L;
        nextBossSpawn = 0L;
        lastWarnSecond = -1;
        bossMob = null;
        CDRD.removeHud();
    }

    private static void copyPendingToRuntime() {
        active = pActive;
        level = pLevel;
        startAt = pStartAt;
        endAt = pEndAt;
        cooldownUntil = pCooldownUntil;
        clearMask = pClearMask & 7;
        dead141 = pDead141;
        dead142 = pDead142;
        dead143 = pDead143;
        phase = pPhase;
        bossStage = pBossStage;
        bossHp = pBossHp;
        won = pWon;
        exitAt = pExitAt;
        lastMap = pLastMap;
        pendingInput = false;
        exitPending = false;
        bossMob = null;
        nextBossSpawn = 0L;
        CDRD.normalizeTime(CDRDNativeClock.nowMillis());
    }

    private static void clearPending() {
        savePending = false;
        saveName = null;
        pActive = false;
        pLevel = 0;
        pCooldownUntil = 0L;
        pEndAt = 0L;
        pStartAt = 0L;
        pClearMask = 0;
        pDead143 = 0L;
        pDead142 = 0L;
        pDead141 = 0L;
        pBossStage = 0;
        pPhase = 0;
        pBossHp = 0L;
        pWon = false;
        pExitAt = 0L;
        pLastMap = 0;
    }

    private static void scopeSync() {
        Object object;
        String string;
        Object object2 = CDRD.player();
        if (object2 == null) {
            return;
        }
        String string2 = CDRD.key();
        if (savePending && (string = CDRD.playerName(object = CDRD.player())) != null && (saveName == null || saveName.equals(string))) {
            loaded = true;
            loadedKey = string2;
            CDRD.clearRuntime();
            CDRD.copyPendingToRuntime();
            CDRD.clearPending();
            CDRD.persistRms();
            return;
        }
        boolean bl2 = false;
        try {
            bl2 = PlayerScope.changed("cdrd_runtime");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!loaded || loadedKey == null || !loadedKey.equals(string2) || bl2) {
            loadedKey = string2;
            CDRD.loadRms();
        }
    }

    private static void loadRms() {
        loaded = true;
        CDRD.clearRuntime();
        try {
            byte[] byArray = Store.read(CDRD.key());
            if (byArray == null || byArray.length < 16) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1128550980) {
                return;
            }
            int n2 = dataInputStream.readInt();
            if (n2 < 1 || n2 > 2) {
                return;
            }
            active = dataInputStream.readBoolean();
            level = dataInputStream.readInt();
            startAt = dataInputStream.readLong();
            endAt = dataInputStream.readLong();
            cooldownUntil = dataInputStream.readLong();
            clearMask = dataInputStream.readInt() & 7;
            dead141 = dataInputStream.readLong();
            dead142 = dataInputStream.readLong();
            dead143 = dataInputStream.readLong();
            phase = dataInputStream.readInt();
            bossStage = dataInputStream.readInt();
            bossHp = dataInputStream.readLong();
            won = dataInputStream.readBoolean();
            exitAt = dataInputStream.readLong();
            lastMap = dataInputStream.readInt();
            CDRD.normalizeTime(CDRDNativeClock.nowMillis());
        }
        catch (Throwable throwable) {
            CDRD.clearRuntime();
        }
    }

    private static byte[] encodeState() throws Exception {
        CDRD.snapshotLiveBoss();
        CDRD.normalizeTime(CDRDNativeClock.nowMillis());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeInt(1128550980);
        dataOutputStream.writeInt(2);
        dataOutputStream.writeBoolean(active);
        dataOutputStream.writeInt(level);
        dataOutputStream.writeLong(startAt);
        dataOutputStream.writeLong(endAt);
        dataOutputStream.writeLong(cooldownUntil);
        dataOutputStream.writeInt(clearMask & 7);
        dataOutputStream.writeLong(dead141);
        dataOutputStream.writeLong(dead142);
        dataOutputStream.writeLong(dead143);
        dataOutputStream.writeInt(phase);
        dataOutputStream.writeInt(bossStage);
        dataOutputStream.writeLong(bossHp);
        dataOutputStream.writeBoolean(won);
        dataOutputStream.writeLong(exitAt);
        dataOutputStream.writeInt(lastMap);
        dataOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    private static void persistRms() {
        try {
            Store.write(CDRD.key(), CDRD.encodeState());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void persist(boolean bl2) {
        CDRD.persistRms();
        if (bl2) {
            try {
                KKRBridge.savePlayer();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static void writePlayerSave(Object object, DataOutputStream dataOutputStream) {
        if (dataOutputStream == null) {
            return;
        }
        try {
            CDRD.scopeSync();
            byte[] byArray = CDRD.encodeState();
            dataOutputStream.writeInt(1128550980);
            dataOutputStream.writeInt(2);
            dataOutputStream.writeInt(byArray.length);
            dataOutputStream.write(byArray);
        }
        catch (Throwable throwable) {
            try {
                dataOutputStream.writeInt(1128550980);
                dataOutputStream.writeInt(2);
                dataOutputStream.writeInt(0);
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    public static void readPlayerSave(Object object, DataInputStream dataInputStream) {
        if (object == null || dataInputStream == null) {
            return;
        }
        try {
            if (dataInputStream.available() < 12) {
                return;
            }
            dataInputStream.mark(16);
            int n2 = dataInputStream.readInt();
            if (n2 != 1128550980) {
                dataInputStream.reset();
                return;
            }
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readInt();
            if (n3 < 1 || n3 > 2 || n4 <= 0 || n4 > 2048 || dataInputStream.available() < n4) {
                if (n4 > 0 && n4 <= dataInputStream.available()) {
                    dataInputStream.skipBytes(n4);
                }
                return;
            }
            byte[] byArray = new byte[n4];
            dataInputStream.readFully(byArray);
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream2.readInt() != 1128550980) {
                return;
            }
            int n5 = dataInputStream2.readInt();
            if (n5 < 1 || n5 > 2) {
                return;
            }
            pActive = dataInputStream2.readBoolean();
            pLevel = dataInputStream2.readInt();
            pStartAt = dataInputStream2.readLong();
            pEndAt = dataInputStream2.readLong();
            pCooldownUntil = dataInputStream2.readLong();
            pClearMask = dataInputStream2.readInt() & 7;
            pDead141 = dataInputStream2.readLong();
            pDead142 = dataInputStream2.readLong();
            pDead143 = dataInputStream2.readLong();
            pPhase = dataInputStream2.readInt();
            pBossStage = dataInputStream2.readInt();
            pBossHp = dataInputStream2.readLong();
            pWon = dataInputStream2.readBoolean();
            pExitAt = dataInputStream2.readLong();
            pLastMap = dataInputStream2.readInt();
            saveName = CDRD.playerName(object);
            savePending = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void normalizeTime(long l2) {
        if (active && !won && endAt > 0L && l2 >= endAt) {
            long l3 = endAt;
            active = false;
            if (cooldownUntil < l3 + 0x6DDD00L) {
                cooldownUntil = l3 + 0x6DDD00L;
            }
            exitAt = l3;
            bossMob = null;
        }
        if (active && won && exitAt > 0L && l2 >= exitAt) {
            active = false;
            bossMob = null;
        }
        if (cooldownUntil > 0L && l2 >= cooldownUntil && !active) {
            cooldownUntil = 0L;
        }
    }

    public static void openEntry() {
        CDRD.scopeSync();
        long l2 = CDRDNativeClock.nowMillis();
        CDRD.normalizeTime(l2);
        if (!KKRClan.hasClan()) {
            CDRD.msg("Con ph\u1ea3i c\u00f3 bang h\u1ed9i m\u1edbi c\u00f3 th\u1ec3 v\u00e0o Con \u0111\u01b0\u1eddng r\u1eafn \u0111\u1ed9c");
            return;
        }
        if (active) {
            if (!won && l2 < endAt) {
                int n2 = lastMap >= 141 && lastMap <= 144 ? lastMap : 143;
                CDRD.msg("Ti\u1ebfp t\u1ee5c phi\u00ean Con \u0111\u01b0\u1eddng r\u1eafn \u0111\u1ed9c c\u1ea5p " + level);
                try {
                    KKRBridge.capsuleTravel(n2, CDRD.entryX(n2), 5);
                }
                catch (Throwable throwable) {
                    KKRBridge.teleport(n2, CDRD.entryX(n2), CDRD.entryY(n2));
                }
                return;
            }
            if (won && exitAt > l2) {
                CDRD.msg("Phi\u00ean \u0111\u00e3 ho\u00e0n th\u00e0nh, h\u00e3y ch\u1edd t\u00e0u \u0111\u01b0a ra ngo\u00e0i");
                return;
            }
        }
        if (cooldownUntil > l2) {
            CDRD.msg("Con \u0111\u01b0\u1eddng r\u1eafn \u0111\u1ed9c \u0111ang h\u1ed3i, c\u00f2n " + CDRD.formatTime(cooldownUntil - l2));
            CDRD.syncHud(l2);
            return;
        }
        pendingInput = true;
        inputAt = l2;
        try {
            KKRBridge.prompt("C\u1ea5p \u0111\u1ed9", "H\u00e3y ch\u1ecdn c\u1ea5p \u0111\u1ed9 t\u1eeb 1-110");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean handleInput(byte[] byArray) {
        CDRD.scopeSync();
        if (!pendingInput) {
            return false;
        }
        long l2 = CDRDNativeClock.nowMillis();
        if (l2 - inputAt > 120000L) {
            pendingInput = false;
            return false;
        }
        pendingInput = false;
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readUnsignedByte() != 1) {
                CDRD.msg("C\u1ea5p \u0111\u1ed9 Con \u0111\u01b0\u1eddng r\u1eafn \u0111\u1ed9c kh\u00f4ng h\u1ee3p l\u1ec7");
                return true;
            }
            int n2 = Integer.parseInt(dataInputStream.readUTF().trim());
            if (n2 < 1 || n2 > 110) {
                CDRD.msg("H\u00e3y ch\u1ecdn c\u1ea5p \u0111\u1ed9 t\u1eeb 1 \u0111\u1ebfn 110");
                return true;
            }
            CDRD.startNew(n2);
        }
        catch (Throwable throwable) {
            CDRD.msg("Ch\u1ec9 nh\u1eadp s\u1ed1 nguy\u00ean t\u1eeb 1 \u0111\u1ebfn 110");
        }
        return true;
    }

    private static void startNew(int n2) {
        if (!KKRClan.hasClan()) {
            CDRD.msg("Con ph\u1ea3i c\u00f3 bang h\u1ed9i m\u1edbi c\u00f3 th\u1ec3 v\u00e0o Con \u0111\u01b0\u1eddng r\u1eafn \u0111\u1ed9c");
            return;
        }
        long l2 = CDRDNativeClock.nowMillis();
        CDRD.normalizeTime(l2);
        if (cooldownUntil > l2 || active) {
            CDRD.openEntry();
            return;
        }
        active = true;
        level = n2;
        startAt = l2;
        endAt = l2 + 1800000L;
        cooldownUntil = 0L;
        clearMask = 0;
        dead143 = 0L;
        dead142 = 0L;
        dead141 = 0L;
        phase = 0;
        bossStage = 0;
        bossHp = 0L;
        won = false;
        exitAt = 0L;
        lastMap = 143;
        exitPending = false;
        bossMob = null;
        nextBossSpawn = 0L;
        CDRD.persist(true);
        CDRD.msg("B\u1eaft \u0111\u1ea7u Con \u0111\u01b0\u1eddng r\u1eafn \u0111\u1ed9c c\u1ea5p " + n2 + " - th\u1eddi gian 30 ph\u00fat");
        try {
            KKRBridge.capsuleTravel(143, 780, 5);
        }
        catch (Throwable throwable) {
            KKRBridge.teleport(143, 780, 336);
        }
    }

    private static int entryX(int n2) {
        if (n2 == 143) {
            return 780;
        }
        if (n2 == 144) {
            return 200;
        }
        return 600;
    }

    private static int entryY(int n2) {
        if (n2 == 144) {
            return 312;
        }
        return 336;
    }

    public static void tick() {
        CDRD.scopeSync();
        long l2 = CDRDNativeClock.nowMillis();
        int n2 = CDRD.currentMap();
        if (CDRD.isMap(n2)) {
            lastMap = n2;
        }
        boolean bl2 = active;
        long l3 = cooldownUntil;
        CDRD.normalizeTime(l2);
        if (bl2 != active || l3 != cooldownUntil) {
            CDRD.persist(bl2 != active);
        }
        if (CDRD.isMap(n2)) {
            if (!active) {
                CDRD.requestExit(l2);
            } else if (!won && l2 >= endAt) {
                CDRD.timeout(l2);
                CDRD.requestExit(l2);
            } else if (won && exitAt > 0L && l2 >= exitAt) {
                active = false;
                CDRD.persist(true);
                CDRD.requestExit(l2);
            } else if (n2 == 144 && phase >= 3 && !won) {
                CDRD.snapshotLiveBoss();
                CDRD.spawnBossIfNeeded(l2);
                if (l2 - lastRmsSnapshot >= 3000L) {
                    lastRmsSnapshot = l2;
                    CDRD.persistRms();
                }
            }
        } else {
            exitPending = false;
        }
        CDRD.syncLastMinuteWarning(l2);
        CDRD.syncHud(l2);
    }

    private static void syncLastMinuteWarning(long l2) {
        long l3 = 0L;
        if (active && won && exitAt > l2) {
            l3 = exitAt;
        } else if (active && !won && endAt > l2 && endAt - l2 <= 60000L) {
            l3 = endAt;
        }
        if (l3 <= l2) {
            lastWarnSecond = -1;
            return;
        }
        int n2 = (int)((l3 - l2 + 999L) / 1000L);
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 == lastWarnSecond) {
            return;
        }
        if (n2 == 60 || n2 == 50 || n2 == 40 || n2 == 30 || n2 == 20 || n2 == 10 || n2 <= 5) {
            lastWarnSecond = n2;
            CDRD.msg("Tr\u1eadn chi\u1ebfn v\u1edbi ng\u01b0\u1eddi Xayda s\u1ebd k\u1ebft th\u00fac sau " + n2 + " gi\u00e2y n\u1eefa");
        }
    }

    private static void timeout(long l2) {
        if (!active || won) {
            return;
        }
        long l3 = endAt > 0L ? endAt : l2;
        active = false;
        if (cooldownUntil < l3 + 0x6DDD00L) {
            cooldownUntil = l3 + 0x6DDD00L;
        }
        exitAt = l3;
        bossMob = null;
        CDRD.persist(true);
        CDRD.msg("\u0110\u00e3 h\u1ebft 30 ph\u00fat Con \u0111\u01b0\u1eddng r\u1eafn \u0111\u1ed9c. T\u00e0u capsule s\u1ebd \u0111\u01b0a con ra ngo\u00e0i.");
    }

    private static void requestExit(long l2) {
        if (exitPending && l2 - lastExitAttempt < 5000L) {
            return;
        }
        exitPending = true;
        lastExitAttempt = l2;
        CDRD.removeHud();
        try {
            KKRBridge.capsuleTravel(5, 732, 5);
        }
        catch (Throwable throwable) {
            try {
                KKRBridge.teleport(5, 732, 360);
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    public static void onMapLoaded(int n2) {
        CDRD.scopeSync();
        long l2 = CDRDNativeClock.nowMillis();
        if (!CDRD.isMap(n2)) {
            exitPending = false;
            return;
        }
        lastMap = n2;
        CDRD.normalizeTime(l2);
        if (!active) {
            CDRD.persist(false);
            CDRD.requestExit(l2);
            return;
        }
        if (!won && l2 >= endAt) {
            CDRD.timeout(l2);
            CDRD.requestExit(l2);
            return;
        }
        if (won && exitAt > 0L && l2 >= exitAt) {
            active = false;
            CDRD.persist(true);
            CDRD.requestExit(l2);
            return;
        }
        exitPending = false;
        if (n2 >= 141 && n2 <= 143) {
            CDRD.restoreDeadMobs(n2);
        }
        if (n2 == 144) {
            if (phase < 4) {
                phase = 4;
            }
            CDRD.purgeAllMobs();
            bossMob = null;
            nextBossSpawn = l2 + 300L;
        }
        CDRD.persist(false);
        CDRD.syncHud(l2);
    }

    private static void restoreDeadMobs(int n2) {
        try {
            if (am.var_a_O_X == null) {
                return;
            }
            if ((clearMask & CDRD.bit(n2)) != 0) {
                CDRD.purgeAllMobs();
                return;
            }
            long l2 = CDRD.deadMaskFor(n2);
            for (int i = am.var_a_O_X.size() - 1; i >= 0; --i) {
                int n3;
                Object e2 = am.var_a_O_X.elementAt(i);
                if (!(e2 instanceof m) || (n3 = CDRD.mobSlot((m)e2)) < 0 || n3 >= 64 || (l2 & 1L << n3) == 0L) continue;
                am.var_a_O_X.o(i);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void purgeAllMobs() {
        try {
            if (am.var_a_O_X == null) {
                return;
            }
            for (int i = am.var_a_O_X.size() - 1; i >= 0; --i) {
                am.var_a_O_X.o(i);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void scaleMob(m m2) {
        CDRD.scopeSync();
        if (m2 == null || !active || won) {
            return;
        }
        int n2 = CDRD.currentMap();
        if (n2 < 141 || n2 > 143) {
            return;
        }
        int n3 = CDRD.mobSlot(m2);
        if (n3 >= 0 && n3 < 64 && (CDRD.deadMaskFor(n2) & 1L << n3) != 0L) {
            return;
        }
        int n4 = 1;
        try {
            n4 = m2.cG;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n4 <= 0) {
            n4 = 1;
        }
        boolean bl2 = n3 == 5;
        long l2 = CDRD.safeMul(level, bl2 ? 1000L : 100L);
        l2 = CDRD.safeMul(l2, n4);
        if (bl2) {
            l2 = CDRD.safeMul(l2, 12L);
        }
        long l3 = CDRD.safeMul(level, bl2 ? 100L : 10L);
        l3 = CDRD.safeMul(l3, n4);
        if (bl2) {
            l3 = CDRD.safeMul(l3, 12L);
        }
        try {
            KKRBridge.setMobHp(m2, l2 < 1L ? 1L : l2);
            m2.D = l3 < 1L ? 1L : l3;
            m2.var_byte_v = (byte)(bl2 ? 1 : 0);
            m2.aq();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long safeMul(long l2, long l3) {
        if (l2 <= 0L || l3 <= 0L) {
            return 1L;
        }
        if (l2 > Long.MAX_VALUE / l3) {
            return Long.MAX_VALUE;
        }
        return l2 * l3;
    }

    public static long adjustMobDamage(m m2, long l2) {
        if (m2 == null) {
            return l2;
        }
        CDRD.scopeSync();
        int n2 = CDRD.currentMap();
        if (active && CDRD.isMap(n2)) {
            try {
                if (m2.D > 0L) {
                    return m2.D;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return l2;
    }

    public static boolean preventRespawn(m m2) {
        if (m2 == null) {
            return false;
        }
        CDRD.scopeSync();
        return CDRD.isMap(CDRD.currentMap()) && (active || exitPending);
    }

    public static void onMobDefeated(m m2) {
        if (m2 == null) {
            return;
        }
        CDRD.scopeSync();
        int n2 = CDRD.currentMap();
        if (!CDRD.isMap(n2)) {
            return;
        }
        if (n2 == 144) {
            return;
        }
        if (!active || won || n2 < 141 || n2 > 143) {
            return;
        }
        CDRD.dropAngelRingMob(m2);
        int n3 = CDRD.mobSlot(m2);
        if (n3 >= 0 && n3 < 64) {
            long l2 = CDRD.deadMaskFor(n2) | 1L << n3;
            CDRD.setDeadMaskFor(n2, l2);
        }
        if (CDRD.countLivingMobs() <= 0 && ((clearMask |= CDRD.bit(n2)) & 7) == 7) {
            CDRD.msg("\u0110\u00e3 h\u1ea1 h\u1ebft \u0111\u1ed1i th\u1ee7, h\u00e3y t\u00ecm Th\u01b0\u1ee3ng \u0110\u1ebf");
        }
        CDRD.persist(true);
    }

    private static int mobIndex(m m2) {
        try {
            return am.var_a_O_X == null ? -1 : am.var_a_O_X.indexOf(m2);
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static int mobSlot(m m2) {
        if (m2 == null) {
            return -1;
        }
        try {
            int n2 = m2.cF;
            if (n2 >= 0 && n2 < 64) {
                return n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return CDRD.mobIndex(m2);
    }

    private static int countLivingMobs() {
        int n2 = 0;
        try {
            if (am.var_a_O_X == null) {
                return 0;
            }
            for (int i = 0; i < am.var_a_O_X.size(); ++i) {
                long l2;
                m m2;
                int n3;
                Object e2 = am.var_a_O_X.elementAt(i);
                if (!(e2 instanceof m) || (n3 = CDRD.mobSlot(m2 = (m)e2)) >= 0 && n3 < 64 && ((l2 = CDRD.deadMaskFor(CDRD.currentMap())) & 1L << n3) != 0L || KKRBridge.mobHp(m2) <= 0L || m2.aJ) continue;
                ++n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n2;
    }

    public static boolean canTravelToPersist(int n2) {
        CDRD.scopeSync();
        int n3 = CDRD.currentMap();
        boolean bl2 = CDRD.isMap(n3);
        boolean bl3 = CDRD.isMap(n2);
        if (!bl2 && !bl3) {
            return true;
        }
        if (bl3 && !active) {
            CDRD.msg("Con \u0111\u01b0\u1eddng r\u1eafn \u0111\u1ed9c ch\u01b0a c\u00f3 phi\u00ean ho\u1ea1t \u0111\u1ed9ng");
            return false;
        }
        if (n3 >= 141 && n3 <= 143 && n2 >= 141 && n2 <= 143) {
            if ((clearMask & CDRD.bit(n2)) != 0) {
                return true;
            }
            if (CDRD.countLivingMobs() > 0) {
                CDRD.msg("Ch\u01b0a h\u1ea1 h\u1ebft \u0111\u1ed1i th\u1ee7");
                return false;
            }
            CDRD.persist(true);
            if (((clearMask |= CDRD.bit(n3)) & 7) == 7) {
                CDRD.msg("\u0110\u00e3 h\u1ea1 h\u1ebft \u0111\u1ed1i th\u1ee7, h\u00e3y t\u00ecm Th\u01b0\u1ee3ng \u0110\u1ebf");
            }
            return true;
        }
        if (n2 == 144) {
            if ((clearMask & 7) != 7 || phase < 3) {
                CDRD.msg("H\u00e3y ho\u00e0n th\u00e0nh 3 khu v\u00e0 g\u1eb7p Th\u01b0\u1ee3ng \u0110\u1ebf, Th\u1ea7n M\u00e8o Karin tr\u01b0\u1edbc");
                return false;
            }
            return true;
        }
        return true;
    }

    private static int currentMap() {
        try {
            return ba.pU;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    public static boolean handlesNpcMenu(int n2, int n3) {
        CDRD.scopeSync();
        CDRD.normalizeTime(CDRDNativeClock.nowMillis());
        if (!active || won) {
            return false;
        }
        if (n2 == 19 && n3 == 141 && (clearMask & 7) == 7) {
            return true;
        }
        if (n2 == 19 && n3 == 45 && phase == 1) {
            return true;
        }
        return n2 == 18 && n3 == 46 && (phase == 2 || phase == 3);
    }

    public static String npcText(int n2, int n3) {
        if (n2 == 19 && n3 == 141) {
            return "H\u00e3y n\u1eafm l\u1ea5y tay ta mau!";
        }
        if (n2 == 19 && n3 == 45) {
            return "H\u00e3y xu\u1ed1ng g\u1eb7p th\u1ea7n m\u00e8o Karin";
        }
        if (n2 == 18 && n3 == 46) {
            if (phase >= 3) {
                return "H\u00e3y mau bay xu\u1ed1ng ch\u00e2n th\u00e1p Karin";
            }
            return "C\u1ea7m l\u1ea5y hai h\u1ea1t \u0111\u1eadu cu\u1ed1i c\u00f9ng c\u1ee7a ta \u0111\u00e2y\nC\u1ed1 gi\u1eef m\u00ecnh nh\u00e9!";
        }
        return "";
    }

    public static String[] npcLabels(int n2, int n3) {
        if (n2 == 19 && n3 == 141) {
            return new String[]{"V\u1ec1\nTh\u1ea7n \u0110i\u1ec7n"};
        }
        if (n2 == 19 && n3 == 45) {
            return new String[]{"OK"};
        }
        if (n2 == 18 && n3 == 46) {
            if (phase >= 3) {
                return new String[]{"OK"};
            }
            return new String[]{"C\u1ea3m \u01a1n\ns\u01b0 ph\u1ee5"};
        }
        return new String[0];
    }

    public static int[] npcActions(int n2, int n3) {
        String[] stringArray = CDRD.npcLabels(n2, n3);
        int[] nArray = new int[stringArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            nArray[i] = 5;
        }
        return nArray;
    }

    public static int[] npcData(int n2, int n3) {
        return new int[CDRD.npcLabels(n2, n3).length];
    }

    public static boolean handleNpcSelect(int n2, int n3, int n4) {
        CDRD.scopeSync();
        CDRD.normalizeTime(CDRDNativeClock.nowMillis());
        if (!CDRD.handlesNpcMenu(n2, n3)) {
            return false;
        }
        if (n4 != 0) {
            return true;
        }
        if (n2 == 19 && n3 == 141) {
            phase = 1;
            lastMap = 45;
            CDRD.persist(true);
            try {
                KKRBridge.capsuleTravel(45, 295, 5);
            }
            catch (Throwable throwable) {
                try {
                    KKRBridge.teleport(45, 295, 408);
                }
                catch (Throwable throwable2) {
                    // empty catch block
                }
            }
            CDRD.msg("H\u00e3y xu\u1ed1ng g\u1eb7p th\u1ea7n m\u00e8o Karin");
            return true;
        }
        if (n2 == 19 && n3 == 45) {
            phase = 2;
            CDRD.persist(true);
            CDRD.msg("H\u00e3y xu\u1ed1ng g\u1eb7p th\u1ea7n m\u00e8o Karin");
            return true;
        }
        if (n2 == 18 && n3 == 46) {
            if (phase < 3) {
                try {
                    KKRBridge.cdrdFullRestore();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                phase = 3;
                CDRD.persist(true);
            }
            CDRD.msg("H\u00e3y mau bay xu\u1ed1ng ch\u00e2n th\u00e1p Karin");
            return true;
        }
        return true;
    }

    public static boolean tryKarinGate(int n2) {
        CDRD.scopeSync();
        long l2 = CDRDNativeClock.nowMillis();
        CDRD.normalizeTime(l2);
        if (!active || won) {
            return false;
        }
        if ((clearMask & 7) != 7 || phase < 3) {
            return false;
        }
        if (CDRD.currentMap() != 47 || n2 != 1) {
            return false;
        }
        phase = 4;
        lastMap = 144;
        bossStage = Math.max(0, bossStage);
        CDRD.persist(true);
        int n3 = 200 + KKRBridge.random(201);
        try {
            KKRBridge.teleport(144, n3, 312);
        }
        catch (Throwable throwable) {
            return false;
        }
        return true;
    }

    private static String bossName(int n2) {
        if (n2 >= 0 && n2 <= 5) {
            return "S\u1ed1 " + (n2 + 1);
        }
        if (n2 == 6) {
            return "Na\u0111\u00edc";
        }
        if (n2 == 7) {
            return "Ca\u0111\u00edch";
        }
        return "";
    }

    private static int bossX(int n2) {
        if (n2 >= 0 && n2 <= 5) {
            return 435 + n2 * 15;
        }
        if (n2 == 6) {
            return 470;
        }
        return 490;
    }

    private static int bossY(int n2) {
        if (n2 >= 0 && n2 <= 5) {
            return 342;
        }
        return 312;
    }

    private static long bossMaxHp(int n2) {
        long l2 = Math.min(2000000L * (long)level, 2000000000L);
        if (n2 <= 5) {
            return 500000L + l2;
        }
        long l3 = Math.min(l2 * 5L, 2000000000L);
        if (n2 == 6) {
            return 500000L + l3;
        }
        long l4 = Math.min(l3 * 10L, 2000000000L);
        return 500000L + l4;
    }

    private static long bossDamage(int n2) {
        long l2 = Math.min(200000L * (long)level, 200000000L);
        if (n2 <= 5) {
            return 10000L + l2;
        }
        long l3 = Math.min(l2 * 5L, 200000000L);
        if (n2 == 6) {
            return 10000L + l3;
        }
        long l4 = Math.min(l3 * 10L, 200000000L);
        return 10000L + l4;
    }

    private static int bossTemplate(int n2) {
        if (n2 <= 5) {
            return 24;
        }
        if (n2 == 6) {
            return 25;
        }
        return 26;
    }

    private static void spawnBossIfNeeded(long l2) {
        if (active && !won && CDRD.currentMap() == 144 && phase >= 4 && bossStage < 8) {
            CDRD.purgeAllMobs();
        }
    }

    private static m findBossByName() {
        try {
            if (am.var_a_O_X == null) {
                return null;
            }
            String string = CDRD.bossName(bossStage);
            for (int i = 0; i < am.var_a_O_X.size(); ++i) {
                Object e2 = am.var_a_O_X.elementAt(i);
                if (!(e2 instanceof m)) continue;
                m m2 = (m)e2;
                if (!string.equals(m2.s) || KKRBridge.mobHp(m2) <= 0L) continue;
                return m2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static boolean isCurrentBoss(m m2) {
        if (m2 == null || CDRD.currentMap() != 144 || phase < 3 || bossStage >= 8) {
            return false;
        }
        if (m2 == bossMob) {
            return true;
        }
        try {
            return CDRD.bossName(bossStage).equals(m2.s);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void snapshotLiveBoss() {
        if (!active || won || CDRD.currentMap() != 144 || bossStage >= 8) {
            return;
        }
        int n2 = CDRD.currentBossId();
        try {
            if (am.U == null) {
                return;
            }
            for (int i = 0; i < am.U.size(); ++i) {
                long l2;
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || KKRBridge.charBossId(c_02 = (c_0)e2) != n2 || (l2 = KKRBridge.charHp(c_02)) <= 0L) continue;
                bossHp = l2;
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void onBossMobDead(m m2) {
        if (!active || won || bossStage >= 8) {
            return;
        }
        int n2 = bossStage;
        int n3 = 600;
        int n4 = 336;
        try {
            n3 = m2.cp;
            n4 = m2.cq;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        ++bossStage;
        bossHp = 0L;
        bossMob = null;
        nextBossSpawn = CDRDNativeClock.nowMillis() + (n2 >= 5 ? 600L : 450L);
        if (n2 == 7) {
            if (w_0.rollDrop(100, 50)) {
                try {
                    KKRBridge.cdrdDropCoupon(m2);
                }
                catch (Throwable throwable) {
                    try {
                        GroundAttract.cdrd(KKRBridge.dropGroundAt(m2, 459, 1, n3, n4));
                    }
                    catch (Throwable throwable2) {
                        // empty catch block
                    }
                }
            }
            won = true;
            long l2 = CDRDNativeClock.nowMillis();
            exitAt = l2 + 60000L;
            cooldownUntil = l2 + 0x6DDD00L;
            CDRD.msg("\u0110\u00e3 \u0111\u00e1nh b\u1ea1i Ca\u0111\u00edch! T\u00e0u capsule s\u1ebd \u0111\u01b0a con ra ngo\u00e0i sau 60 gi\u00e2y.");
        }
        CDRD.persist(true);
    }

    private static int stageForBossId(int n2) {
        if (n2 <= -6001 && n2 >= -6006) {
            return -6001 - n2;
        }
        if (n2 == -6010) {
            return 6;
        }
        if (n2 == -6011) {
            return 7;
        }
        return -1;
    }

    public static boolean isFinalBossId(int n2) {
        return CDRD.stageForBossId(n2) >= 0;
    }

    public static int currentBossId() {
        if (bossStage >= 0 && bossStage <= 5) {
            return -6001 - bossStage;
        }
        if (bossStage == 6) {
            return -6010;
        }
        if (bossStage == 7) {
            return -6011;
        }
        return 0;
    }

    public static boolean bossActorAllowed(int n2) {
        CDRD.scopeSync();
        long l2 = CDRDNativeClock.nowMillis();
        CDRD.normalizeTime(l2);
        int n3 = CDRD.stageForBossId(n2);
        return n3 >= 0 && active && !won && CDRD.currentMap() == 144 && phase >= 4 && bossStage == n3 && bossStage < 8 && l2 >= nextBossSpawn;
    }

    public static long bossActorHp(int n2) {
        CDRD.scopeSync();
        int n3 = CDRD.stageForBossId(n2);
        if (n3 < 0) {
            return 1L;
        }
        if (n3 == bossStage && bossHp > 0L) {
            return bossHp;
        }
        return CDRD.bossMaxHp(n3);
    }

    public static int bossActorDamage(int n2) {
        CDRD.scopeSync();
        int n3 = CDRD.stageForBossId(n2);
        if (n3 < 0) {
            return 1;
        }
        long l2 = CDRD.bossDamage(n3);
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public static int bossActorY(int n2) {
        int n3 = CDRD.stageForBossId(n2);
        return n3 >= 0 && n3 <= 5 ? 342 : 312;
    }

    public static boolean onBossActorDead(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        int n2 = KKRBridge.charBossId(c_02);
        if (!CDRD.isFinalBossId(n2)) {
            return false;
        }
        CDRD.scopeSync();
        if (!active || won || CDRD.currentMap() != 144) {
            return false;
        }
        int n3 = CDRD.stageForBossId(n2);
        if (n3 != bossStage) {
            return true;
        }
        int n4 = KKRBridge.charX(c_02);
        int n5 = KKRBridge.charY(c_02);
        if (n3 <= 6) {
            try {
                KKRBridge.cdrdDropAt(19, 1, n4, n5);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        CDRD.dropThreeStarFinal(n3, n4, n5);
        ++bossStage;
        bossHp = 0L;
        bossMob = null;
        nextBossSpawn = CDRDNativeClock.nowMillis() + (n3 >= 5 ? 600L : 450L);
        if (n3 == 7) {
            if (w_0.rollDrop(100, 50)) {
                try {
                    KKRBridge.cdrdDropCouponAt(n4, n5);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            won = true;
            long l2 = CDRDNativeClock.nowMillis();
            exitAt = l2 + 60000L;
            cooldownUntil = l2 + 0x6DDD00L;
            CDRD.msg("\u0110\u00e3 \u0111\u00e1nh b\u1ea1i Ca\u0111\u00edch! T\u00e0u capsule s\u1ebd \u0111\u01b0a con ra ngo\u00e0i sau 60 gi\u00e2y.");
        }
        CDRD.persist(true);
        return true;
    }

    private static boolean attached(bE bE2) {
        try {
            return bE2 != null && am.var_a_O_aa != null && am.var_a_O_aa.contains(bE2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void removeHud() {
        try {
            if (hud != null && am.var_a_O_aa != null) {
                am.var_a_O_aa.a(hud);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        hud = null;
        hudSeconds = -1;
        hudMode = -1;
    }

    private static void syncHud(long l2) {
        long l3 = 0L;
        int n2 = 0;
        String string = null;
        if (active) {
            if (won && exitAt > l2) {
                l3 = exitAt;
                n2 = 2;
                string = "CDRD - r\u1eddi map:";
            } else if (!won && endAt > l2) {
                l3 = endAt;
                n2 = 1;
                string = "Con \u0111\u01b0\u1eddng r\u1eafn \u0111\u1ed9c:";
            }
        } else if (cooldownUntil > l2) {
            l3 = cooldownUntil;
            n2 = 3;
            string = "CDRD h\u1ed3i:";
        }
        if (l3 <= l2 || string == null) {
            CDRD.removeHud();
            return;
        }
        int n3 = (int)((l3 - l2 + 999L) / 1000L);
        if (n3 < 0) {
            n3 = 0;
        }
        if (hud != null && CDRD.attached(hud) && hudMode == n2 && hudSeconds == n3) {
            return;
        }
        CDRD.removeHud();
        try {
            bE bE2 = new bE();
            bE2.a((byte)1, string, n3);
            if (am.var_a_O_aa != null) {
                am.var_a_O_aa.b(bE2);
            }
            hud = bE2;
            hudMode = n2;
            hudSeconds = n3;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static String formatTime(long l2) {
        if (l2 < 0L) {
            l2 = 0L;
        }
        long l3 = (l2 + 999L) / 1000L;
        long l4 = l3 / 3600L;
        long l5 = l3 % 3600L / 60L;
        long l6 = l3 % 60L;
        StringBuffer stringBuffer = new StringBuffer();
        if (l4 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l4).append(':');
        if (l5 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l5).append(':');
        if (l6 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l6);
        return stringBuffer.toString();
    }

    public static int getLevel() {
        CDRD.scopeSync();
        return level;
    }

    public static int getClearMask() {
        CDRD.scopeSync();
        return clearMask;
    }

    public static int getBossStage() {
        CDRD.scopeSync();
        return bossStage;
    }

    public static long getCooldownUntil() {
        CDRD.scopeSync();
        return cooldownUntil;
    }

    public static void debugClearTime() {
        CDRD.scopeSync();
        cooldownUntil = 0L;
        CDRD.persist(false);
        try {
            BG.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        lastWarnSecond = -1;
        hudSeconds = -1;
        hudMode = -1;
    }

    private static void dropAngelRingMob(m m2) {
        try {
            if (m2 != null) {
                int n2 = KKRBridge.random(3) + 1;
                KKRBridge.cdrdDropAt(1069, n2, m2.cp, m2.cq);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void dropThreeStarFinal(int n2, int n3, int n4) {
        try {
            if (n2 >= 6 && n2 <= 7 && w_0.rollDrop(100, 40)) {
                KKRBridge.cdrdDropAt(16, 1, n3, n4);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

