/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.D;
import a.a.S;
import a.a.h_0;
import a.a.w_0;
import a.am;
import a.ay_0;
import a.bE;
import a.ba;
import a.c_0;
import a.l_0;
import a.m;
import a.q_0;
import a.x_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.BDKBLoot;
import patch.KKRBridge;
import patch.KKRClan;
import patch.PlayerScope;
import patch.ServerGameClock;

public final class KKRBDKB {
    private static final int MAGIC = 1262634033;
    private static final int SAVE_MAGIC = 0x42444B42;
    private static final int ITEM_MAP = 611;
    private static final int FIRST_MAP = 135;
    private static final int LAST_MAP = 138;
    private static final int EXIT_MAP = 5;
    private static final long DURATION = 1800000L;
    private static final long COLLAPSE_BEFORE = 1740000L;
    private static final long COLLAPSE_MS = 60000L;
    private static boolean loaded;
    private static String loadedKey;
    private static boolean active;
    private static boolean pendingInput;
    private static long inputAt;
    private static boolean entryPending;
    private static int level;
    private static long endAt;
    private static long startAt;
    private static int roomMask;
    private static boolean bossDefeated;
    private static boolean collapse;
    private static long collapseAt;
    private static long lastWarnAt;
    private static long trapLastHit;
    private static int trapCurrentFrame;
    private static int hudMap;
    private static boolean saveStatePending;
    private static String saveStateName;
    private static int saveStateLevel;
    private static long saveStateEndAt;
    private static int saveStateMask;
    private static boolean exitShipPending;
    private static long expiredEjectAt;

    private KKRBDKB() {
    }

    private static String key() {
        return PlayerScope.key("kkr_bdkb_v1");
    }

    private static boolean map(int n2) {
        return n2 >= 135 && n2 <= 138;
    }

    private static int bit(int n2) {
        return 1 << n2 - 135;
    }

    private static Object player() {
        return KKRBridge.player();
    }

    private static void msg(String string) {
        KKRBridge.msg(string);
    }

    private static void scopeSync() {
        String string = KKRBDKB.key();
        if (saveStatePending) {
            Object object = KKRBDKB.player();
            String string2 = null;
            try {
                if (object != null) {
                    string2 = KKRBridge.playerName(object);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (string2 != null && (saveStateName == null || saveStateName.equals(string2))) {
                loaded = true;
                loadedKey = string;
                KKRBDKB.clearRuntime();
                long l2 = ServerGameClock.nowMillis();
                if (saveStateLevel >= 1 && saveStateLevel <= 110 && saveStateEndAt > l2 && saveStateEndAt <= l2 + 1800000L + 60000L) {
                    level = saveStateLevel;
                    endAt = saveStateEndAt;
                    startAt = endAt - 1800000L;
                    roomMask = saveStateMask & 0xF;
                    active = true;
                    try {
                        ba.pW = level;
                    }
                    catch (Throwable throwable) {}
                } else {
                    try {
                        x_0.d(string);
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                saveStatePending = false;
                saveStateName = null;
                saveStateLevel = 0;
                saveStateEndAt = 0L;
                saveStateMask = 0;
                return;
            }
        }
        if (!loaded || !string.equals(loadedKey) || PlayerScope.changed("kkr_bdkb_runtime")) {
            loadedKey = string;
            KKRBDKB.load();
        }
    }

    private static void clearRuntime() {
        exitShipPending = false;
        active = false;
        pendingInput = false;
        entryPending = false;
        level = 0;
        endAt = 0L;
        startAt = 0L;
        roomMask = 0;
        bossDefeated = false;
        collapse = false;
        collapseAt = 0L;
        lastWarnAt = 0L;
        trapLastHit = 0L;
        trapCurrentFrame = 0;
        KKRBDKB.removeHud();
        hudMap = -1;
        try {
            ba.pW = 0;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void load() {
        loaded = true;
        KKRBDKB.clearRuntime();
        try {
            x_0.d(PlayerScope.key("tms_v2"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            byte[] byArray = KKRBridge.rmsRead(KKRBDKB.key());
            if (byArray == null || byArray.length < 20) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1262634033) {
                return;
            }
            int n2 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            int n3 = dataInputStream.readInt();
            long l3 = ServerGameClock.nowMillis();
            if (n2 < 1 || n2 > 110 || l2 <= l3 || l2 > l3 + 1800000L + 60000L) {
                KKRBDKB.clearPersist();
                return;
            }
            level = n2;
            endAt = l2;
            roomMask = n3 & 0xF;
            startAt = l2 - 1800000L;
            active = true;
            ba.pW = level;
        }
        catch (Throwable throwable) {
            KKRBDKB.clearRuntime();
        }
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1262634033);
            dataOutputStream.writeInt(level);
            dataOutputStream.writeLong(endAt);
            dataOutputStream.writeInt(roomMask & 0xF);
            dataOutputStream.flush();
            x_0.a(KKRBDKB.key(), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        KKRBridge.savePlayer();
    }

    public static void writePlayerSave(Object object, DataOutputStream dataOutputStream) {
        if (dataOutputStream == null) {
            return;
        }
        int n2 = 0;
        long l2 = 0L;
        int n3 = 0;
        try {
            boolean bl2 = false;
            Object object2 = KKRBDKB.player();
            if (object2 == object) {
                bl2 = true;
            } else if (object2 != null && object != null && KKRBridge.playerName(object) != null) {
                String string = KKRBridge.playerName(object2);
                bl2 = string != null && KKRBridge.playerName(object).equals(string);
            }
            long l3 = ServerGameClock.nowMillis();
            if (bl2 && active && level >= 1 && level <= 110 && endAt > l3) {
                n2 = level;
                l2 = endAt;
                n3 = roomMask & 0xF;
            } else if (object != null && saveStatePending && saveStateName != null && saveStateName.equals(KKRBridge.playerName(object)) && saveStateLevel >= 1 && saveStateLevel <= 110 && saveStateEndAt > l3) {
                n2 = saveStateLevel;
                l2 = saveStateEndAt;
                n3 = saveStateMask & 0xF;
            }
            dataOutputStream.writeInt(0x42444B42);
            dataOutputStream.writeInt(n2);
            dataOutputStream.writeLong(l2);
            dataOutputStream.writeInt(n3);
        }
        catch (Throwable throwable) {
            try {
                dataOutputStream.writeInt(0x42444B42);
                dataOutputStream.writeInt(0);
                dataOutputStream.writeLong(0L);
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
            if (dataInputStream.available() < 20) {
                return;
            }
            int n2 = dataInputStream.readInt();
            if (n2 != 0x42444B42) {
                return;
            }
            int n3 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            int n4 = dataInputStream.readInt();
            saveStatePending = true;
            saveStateName = KKRBridge.playerName(object);
            saveStateLevel = n3;
            saveStateEndAt = l2;
            saveStateMask = n4 & 0xF;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void clearPersist() {
        try {
            x_0.d(KKRBDKB.key());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void onMenuAction(int n2) {
        KKRBDKB.scopeSync();
        if (n2 == 1) {
            KKRBDKB.openLevelInput();
            return;
        }
        if (n2 == 2) {
            KKRBDKB.resumeSession();
            return;
        }
        if (n2 == 3) {
            try {
                KKRBridge.teleport(153, 300, 432);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return;
        }
    }

    private static void openLevelInput() {
        KKRBDKB.scopeSync();
        long l2 = ServerGameClock.nowMillis();
        if (active && endAt > l2) {
            if (KKRBDKB.map(ba.pU)) {
                KKRBDKB.msg("B\u1ea1n \u0111ang \u1edf trong hang kho b\u00e1u c\u1ea5p \u0111\u1ed9 " + level);
                return;
            }
            KKRBDKB.resumeSession();
            return;
        }
        if (!KKRClan.hasClan()) {
            KKRBDKB.msg("Con ph\u1ea3i c\u00f3 bang h\u1ed9i ta m\u1edbi c\u00f3 th\u1ec3 cho con \u0111i");
            return;
        }
        Object object = KKRBDKB.player();
        if (object == null) {
            return;
        }
        if (KKRBridge.playerPower(object) < 2000000000L) {
            KKRBDKB.msg("S\u1ee9c m\u1ea1nh c\u1ee7a con \u00edt nh\u1ea5t ph\u1ea3i \u0111\u1ea1t 2.000.000.000");
            return;
        }
        if (!KKRBridge.hasItem(object, 611)) {
            KKRBDKB.msg("Y\u00eau c\u1ea7u c\u00f3 b\u1ea3n \u0111\u1ed3 kho b\u00e1u");
            return;
        }
        try {
            KKRBridge.prompt("H\u00e3y ch\u1ecdn c\u1ea5p \u0111\u1ed9 hang kho b\u00e1u t\u1eeb 1-110", "Ch\u1ec9 nh\u1eadp s\u1ed1 nguy\u00ean t\u1eeb 1 \u0111\u1ebfn 110");
        }
        catch (Throwable throwable) {
            return;
        }
        pendingInput = true;
        inputAt = l2;
    }

    public static boolean handleInput(byte[] byArray) {
        KKRBDKB.scopeSync();
        if (!pendingInput) {
            return false;
        }
        if (ServerGameClock.nowMillis() - inputAt > 120000L) {
            pendingInput = false;
            return false;
        }
        pendingInput = false;
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readUnsignedByte() != 1) {
                KKRBDKB.msg("C\u1ea5p b\u1ea3n \u0111\u1ed3 kho b\u00e1u kh\u00f4ng h\u1ee3p l\u1ec7");
                return true;
            }
            int n2 = Integer.parseInt(dataInputStream.readUTF().trim());
            if (n2 < 1 || n2 > 110) {
                KKRBDKB.msg("H\u00e3y ch\u1ecdn c\u1ea5p \u0111\u1ed9 t\u1eeb 1 \u0111\u1ebfn 110");
                return true;
            }
            KKRBDKB.openNew(n2);
        }
        catch (Throwable throwable) {
            KKRBDKB.msg("Ch\u1ec9 nh\u1eadp s\u1ed1 nguy\u00ean t\u1eeb 1 \u0111\u1ebfn 110");
        }
        return true;
    }

    private static void openNew(int n2) {
        if (!KKRClan.hasClan()) {
            KKRBDKB.msg("Con ph\u1ea3i c\u00f3 bang h\u1ed9i ta m\u1edbi c\u00f3 th\u1ec3 cho con \u0111i");
            return;
        }
        Object object = KKRBDKB.player();
        if (object == null) {
            return;
        }
        if (KKRBridge.playerPower(object) < 2000000000L) {
            KKRBDKB.msg("S\u1ee9c m\u1ea1nh c\u1ee7a con \u00edt nh\u1ea5t ph\u1ea3i \u0111\u1ea1t 2.000.000.000");
            return;
        }
        if (!KKRBridge.consumeItem(object, 611)) {
            KKRBDKB.msg("Y\u00eau c\u1ea7u c\u00f3 b\u1ea3n \u0111\u1ed3 kho b\u00e1u");
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        level = n2;
        endAt = l2 + 1800000L;
        startAt = l2;
        roomMask = 0;
        active = true;
        bossDefeated = false;
        collapse = false;
        collapseAt = 0L;
        lastWarnAt = 0L;
        ba.pW = level;
        KKRBDKB.save();
    }

    public static boolean canContinue() {
        KKRBDKB.scopeSync();
        return active && endAt > ServerGameClock.nowMillis() && !KKRBDKB.map(ba.pU);
    }

    public static void resumeSession() {
        KKRBDKB.scopeSync();
        if (!KKRClan.hasClan()) {
            KKRBDKB.msg("Con ph\u1ea3i c\u00f3 bang h\u1ed9i ta m\u1edbi c\u00f3 th\u1ec3 cho con \u0111i");
            return;
        }
        if (!active || endAt <= ServerGameClock.nowMillis()) {
            KKRBDKB.clearPersist();
            KKRBDKB.clearRuntime();
            KKRBDKB.msg("Phi\u00ean b\u1ea3n \u0111\u1ed3 kho b\u00e1u \u0111\u00e3 k\u1ebft th\u00fac");
            return;
        }
        if (KKRBDKB.map(ba.pU)) {
            return;
        }
        KKRBDKB.startAnimation(true);
    }

    private static void startAnimation(boolean bl2) {
        try {
            ay_0 ay_02 = ay_0.a();
            ay_02.M = 0;
            ay_02.N = (short)5;
            ay_02.av = ay_02.au = ServerGameClock.nowMillis();
            ay_02.at = 1;
            entryPending = true;
            ay_02.al();
        }
        catch (Throwable throwable) {
            entryPending = true;
            KKRBDKB.handleNativeEntry();
        }
    }

    public static boolean handleNativeEntry() {
        KKRBDKB.scopeSync();
        if (!entryPending || !active) {
            return false;
        }
        entryPending = false;
        if (endAt <= ServerGameClock.nowMillis()) {
            KKRBDKB.msg("Phi\u00ean b\u1ea3n \u0111\u1ed3 kho b\u00e1u \u0111\u00e3 k\u1ebft th\u00fac");
            KKRBDKB.exitDungeon();
            return true;
        }
        try {
            boolean bl2 = KKRBridge.teleport(135, 35, 276);
            if (!bl2) {
                KKRBDKB.msg("Kh\u00f4ng th\u1ec3 v\u00e0o hang kho b\u00e1u");
            }
        }
        catch (Throwable throwable) {
            KKRBDKB.msg("Kh\u00f4ng th\u1ec3 v\u00e0o hang kho b\u00e1u");
        }
        return true;
    }

    public static void tick() {
        KKRBDKB.scopeSync();
        KKRBDKB.guardExpiredMap();
        KKRClan.tick();
        if (!active) {
            KKRBDKB.removeHud();
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        int n2 = ba.pU;
        if (KKRBDKB.map(n2)) {
            if (hudMap != n2) {
                KKRBDKB.installHud();
                hudMap = n2;
            }
        } else if (hudMap != -1) {
            KKRBDKB.removeHud();
            hudMap = -1;
        }
        if (KKRBDKB.map(n2)) {
            KKRBDKB.tickTrap(l2);
            if (KKRBDKB.roomCleared(n2)) {
                KKRBDKB.purgeClearedRoom();
            } else if (KKRBDKB.allDead(n2)) {
                KKRBDKB.markRoom(n2);
                KKRBDKB.purgeClearedRoom();
            }
        }
        if (!(collapse || l2 - startAt < 1740000L && roomMask != 15)) {
            collapse = true;
            collapseAt = l2;
            lastWarnAt = 0L;
        }
        if (collapse) {
            if (l2 - collapseAt >= 60000L) {
                KKRBDKB.exitDungeon();
                return;
            }
            if (KKRBDKB.map(n2) && (lastWarnAt == 0L || l2 - lastWarnAt >= 10000L)) {
                lastWarnAt = l2;
                long l3 = (60000L - (l2 - collapseAt) + 999L) / 1000L;
                if (l3 < 0L) {
                    l3 = 0L;
                }
                KKRBDKB.msg("C\u00e1i hang n\u00e0y s\u1eafp s\u1eadp r\u1ed3i, ch\u00fang ta ph\u1ea3i r\u1eddi kh\u1ecfi \u0111\u00e2y ngay " + l3 + " gi\u00e2y n\u1eefa");
            }
        }
        if (l2 >= endAt) {
            KKRBDKB.exitDungeon();
        }
    }

    private static void exitDungeon() {
        expiredEjectAt = ServerGameClock.nowMillis();
        if (!active) {
            return;
        }
        KKRBDKB.removeHud();
        hudMap = -1;
        if (KKRBDKB.map(ba.pU)) {
            if (exitShipPending) {
                return;
            }
            try {
                exitShipPending = true;
                S.i(5, 1120, 5);
                KKRBDKB.clearPersist();
                KKRBDKB.clearRuntime();
                KKRBridge.savePlayer();
                return;
            }
            catch (Throwable throwable) {
                exitShipPending = false;
                KKRBDKB.finishExitNow();
                return;
            }
        }
        KKRBDKB.finishExitNow();
    }

    private static void removeHud() {
        try {
            bE bE2 = bE.b(1);
            if (bE2 != null && am.var_a_O_aa != null) {
                am.var_a_O_aa.a(bE2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void installHud() {
        try {
            KKRBDKB.removeHud();
            long l2 = endAt - ServerGameClock.nowMillis();
            int n2 = l2 <= 0L ? 0 : (int)((l2 + 999L) / 1000L);
            bE bE2 = new bE();
            bE2.a((byte)1, "Hang kho b\u00e1u:", n2);
            if (am.var_a_O_aa != null) {
                am.var_a_O_aa.b(bE2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean roomCleared(int n2) {
        return (roomMask & KKRBDKB.bit(n2)) != 0;
    }

    private static void markRoom(int n2) {
        if (!KKRBDKB.map(n2)) {
            return;
        }
        roomMask |= KKRBDKB.bit(n2);
        KKRBDKB.save();
    }

    private static void purgeClearedRoom() {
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

    public static void onMapLoaded(int n2) {
        KKRBDKB.scopeSync();
        KKRBDKB.guardExpiredMap();
        if (!active || !KKRBDKB.map(n2)) {
            return;
        }
        if (KKRBDKB.roomCleared(n2)) {
            KKRBDKB.purgeClearedRoom();
        }
    }

    public static boolean canTravelTo(int n2) {
        KKRBDKB.scopeSync();
        if (!KKRBDKB.map(n2)) {
            return true;
        }
        if (!active) {
            KKRBDKB.msg("Hang kho b\u00e1u ch\u01b0a \u0111\u01b0\u1ee3c m\u1edf");
            return false;
        }
        int n3 = ba.pU;
        if (!KKRBDKB.map(n3)) {
            if (n2 != 135) {
                KKRBDKB.msg("Ph\u1ea3i b\u1eaft \u0111\u1ea7u t\u1eeb \u0110\u1ed9ng h\u1ea3i t\u1eb7c");
                return false;
            }
            return true;
        }
        if (!KKRBDKB.allDead(n3)) {
            KKRBDKB.msg("H\u00e3y ti\u00eau di\u1ec7t h\u1ebft qu\u00e1i v\u00e0 boss trong khu v\u1ef1c");
            return false;
        }
        KKRBDKB.markRoom(n3);
        return true;
    }

    public static boolean canTravelToPersist(int n2) {
        return KKRBDKB.canTravelTo(n2);
    }

    private static boolean allDead(int n2) {
        if (KKRBDKB.countLivingMobs() > 0) {
            return false;
        }
        return n2 != 137 || bossDefeated;
    }

    private static int countLivingMobs() {
        int n2 = 0;
        if (am.var_a_O_X != null) {
            for (int i = 0; i < am.var_a_O_X.size(); ++i) {
                m m2;
                Object e2 = am.var_a_O_X.elementAt(i);
                if (!(e2 instanceof m) || KKRBridge.mobHp(m2 = (m)e2) <= 0L || h_0.tmRespawnMarked(m2)) continue;
                ++n2;
            }
        }
        return n2;
    }

    public static int countAliveEnemies() {
        KKRBDKB.scopeSync();
        int n2 = KKRBDKB.countLivingMobs();
        if (active && ba.pU == 137 && !bossDefeated) {
            ++n2;
        }
        return n2;
    }

    public static void scaleMob(m m2) {
        KKRBDKB.scopeSync();
        if (m2 == null || !active || !KKRBDKB.map(ba.pU)) {
            return;
        }
        int n2 = ba.pU;
        if (KKRBDKB.roomCleared(n2)) {
            try {
                m2.h();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return;
        }
        int n3 = KKRBDKB.mobListIndex(m2);
        int n4 = KKRBDKB.coeff(n2, m2, n3);
        long l2 = (long)level * 9472L * (long)n4 * 2L + (long)level * 4263L * (long)m2.cG;
        if (m2.cG == 71 || m2.cG == 72) {
            l2 = KKRBDKB.safeMul(l2, 18L);
        }
        if (n4 == 9) {
            l2 = KKRBDKB.safeMul(l2, 10L);
        }
        if (l2 < 1L) {
            l2 = 1L;
        }
        KKRBridge.setMobHp(m2, l2);
        KKRBridge.setMobSpecial(m2, (byte)(KKRBDKB.special(n2, n3) ? 1 : 0));
        try {
            m2.aq();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int mobListIndex(m m2) {
        int n2;
        try {
            if (am.var_a_O_X != null) {
                for (n2 = 0; n2 < am.var_a_O_X.size(); ++n2) {
                    if (am.var_a_O_X.elementAt(n2) != m2) continue;
                    return n2;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return (n2 = (m2.cF & 0xFF) - 1) < 0 ? 0 : n2;
    }

    private static boolean special(int n2, int n3) {
        if (n2 == 135) {
            return n3 == 5 || n3 == 10;
        }
        if (n2 == 136 || n2 == 137) {
            return n3 == 5;
        }
        return false;
    }

    private static int coeff(int n2, m m2, int n3) {
        if (KKRBDKB.special(n2, n3)) {
            return 9;
        }
        int n4 = m2.cI;
        if ((m2.cG == 71 || m2.cG == 72) && n4 <= 0) {
            return 8;
        }
        return n4 > 0 ? n4 : 1;
    }

    public static long adjustTreasureMobDamage(m m2, long l2) {
        int n2;
        long l3;
        long l4;
        KKRBDKB.scopeSync();
        if (m2 == null || !active || !KKRBDKB.map(ba.pU)) {
            return l2;
        }
        int n3 = (m2.cF & 0xFF) - 1;
        if (n3 < 0) {
            n3 = 0;
        }
        if ((l4 = (l3 = (long)level * 1250L * (long)(n2 = KKRBDKB.coeff(ba.pU, m2, n3)) * 4L) / 100L) <= 0L) {
            return l3;
        }
        long l5 = 2L * l4 + 1L;
        int n4 = (int)(l5 > Integer.MAX_VALUE ? Integer.MAX_VALUE : l5);
        int n5 = 0;
        try {
            n5 = KKRBridge.random(n4);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        long l6 = l3 - l4 + (long)n5;
        return l6 < 1L ? 1L : l6;
    }

    public static boolean preventRespawn(m m2) {
        KKRBDKB.scopeSync();
        return active && KKRBDKB.map(ba.pU);
    }

    public static void onMobDefeated(m m2) {
        KKRBDKB.scopeSync();
        if (active && KKRBDKB.map(ba.pU) && KKRBDKB.allDead(ba.pU)) {
            KKRBDKB.markRoom(ba.pU);
        }
    }

    public static boolean canSpawnTreasureBoss() {
        KKRBDKB.scopeSync();
        return active && ba.pU == 137 && !KKRBDKB.roomCleared(137) && !bossDefeated;
    }

    public static long treasureBossHp() {
        KKRBDKB.scopeSync();
        return (long)(level > 0 ? level : 110) * 10000000L;
    }

    public static int treasureBossDamage() {
        long l2 = KKRBDKB.treasureBossHp() / 100L;
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public static void onAnyBossDead(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            int n2 = KKRBridge.charBossId(c_02);
            if ((n2 == -10004 || n2 == -10005 || n2 == -10006) && w_0.rollDrop(100, 30)) {
                m m2 = new m();
                m2.cp = KKRBridge.charX(c_02);
                m2.cq = KKRBridge.charY(c_02);
                m2.cI = 1;
                KKRBridge.dropGround(m2, 611, 1 + KKRBridge.random(2));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void onBossKilled(String string, int n2, int n3) {
        KKRBDKB.scopeSync();
        if (active && ba.pU == 137 && !bossDefeated && (string == null || string.toLowerCase().indexOf("xanh") >= 0)) {
            bossDefeated = true;
            BDKBLoot.onTreasureBossKilled(n2, n3);
            if (KKRBDKB.allDead(137)) {
                KKRBDKB.markRoom(137);
            }
        }
    }

    private static void tickTrap(long l2) {
        c_0 c_02;
        if (ba.pU != 135) {
            return;
        }
        if (l2 - trapLastHit < 1000L) {
            return;
        }
        try {
            c_02 = KKRBridge.playerChar();
        }
        catch (Throwable throwable) {
            return;
        }
        if (c_02 == null || KKRBridge.charHp(c_02) <= 0L) {
            return;
        }
        int n2 = KKRBridge.charX(c_02);
        int n3 = KKRBridge.charY(c_02);
        if (n2 < 260 || n2 > 1000 || n3 < 960 || n3 > 1032) {
            return;
        }
        trapLastHit = l2;
        long l3 = (long)level * 10000L;
        int n4 = 0;
        try {
            n4 = KKRBridge.random(21) - 10;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        long l4 = l3 + l3 * (long)n4 / 100L;
        if (l4 < 1L) {
            l4 = 1L;
        }
        try {
            KKRBridge.damageChar(c_02, l4);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            l_0.n(49);
            l_0.b(new D(49, n2 - 32, 1040, 2, 1, 1));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void drawTrap(q_0 q_02) {
    }

    public static int scaleGoldQty(m m2, int n2, int n3) {
        KKRBDKB.scopeSync();
        if (!active || !KKRBDKB.map(ba.pU) || n3 <= 0) {
            return n3;
        }
        long l2 = (long)n3 * 2L;
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public static long scaleRewardMobHp(long l2) {
        return l2;
    }

    public static int scaleRewardBase(int n2) {
        return n2;
    }

    public static void dropMobGold(m m2) {
    }

    public static int getLevel() {
        KKRBDKB.scopeSync();
        return level;
    }

    public static boolean isActive() {
        KKRBDKB.scopeSync();
        return active;
    }

    public static long remainingMillis() {
        KKRBDKB.scopeSync();
        long l2 = endAt - ServerGameClock.nowMillis();
        return l2 > 0L ? l2 : 0L;
    }

    private static long safeMul(long l2, long l3) {
        if (l2 <= 0L || l3 <= 0L) {
            return 0L;
        }
        if (l2 > Long.MAX_VALUE / l3) {
            return Long.MAX_VALUE;
        }
        return l2 * l3;
    }

    static {
        loadedKey = "";
        hudMap = -1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void finishExitNow() {
        if (KKRBDKB.map(ba.pU)) {
            try {
                KKRBridge.teleport(5, 1120, 5);
            }
            catch (Throwable throwable) {}
        }
        try {
            KKRBDKB.clearPersist();
            KKRBDKB.clearRuntime();
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public static boolean handleShipExit() {
        if (!exitShipPending) {
            return false;
        }
        exitShipPending = false;
        KKRBDKB.finishExitNow();
        return true;
    }

    public static void afterLevelInput() {
        long l2;
        KKRBDKB.scopeSync();
        if (active && !entryPending && !KKRBDKB.map(ba.pU) && (l2 = ServerGameClock.nowMillis() - startAt) >= 0L && l2 <= 5000L) {
            KKRBDKB.startAnimation(false);
        }
    }

    private static void guardExpiredMap() {
        long l2;
        if (!active && KKRBDKB.map(ba.pU) && (l2 = ServerGameClock.nowMillis()) - expiredEjectAt >= 3000L) {
            expiredEjectAt = l2;
            try {
                KKRBridge.capsuleTravel(5, 1120, 5);
            }
            catch (Throwable throwable) {
                KKRBridge.teleport(5, 1120, 5);
            }
        }
    }
}

