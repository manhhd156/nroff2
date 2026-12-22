/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.a.c_0;
import a.a.r_0;
import a.a.w_0;
import a.am;
import a.ba;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Calendar;
import patch.DH23Access;
import patch.DH23Travel;
import patch.KKR23Exact;
import patch.KKRBridge;
import patch.KKRChestNativeSync;
import patch.KKRCombatFix;
import patch.PlayerScope;
import patch.ServerGameClock;

public final class KKRDH23 {
    private static final String[] NAMES = new String[]{"S\u00f3i h\u1eafc quyn", "\u1ede d\u01a1", "Xinbat\u00f4", "Cha pa", "Pon put", "Chan x\u01b0", "T\u00e0u P\u1ea3y P\u1ea3y", "Yamcha", "Jacky Chun", "Thi\u00ean Xin H\u0103ng", "Liu Liu", "P\u00edc"};
    private static final long[] HP = new long[]{10000L, 25000L, 50000L, 100000L, 250000L, 500000L, 2000000L, 5000000L, 25000000L, 75000000L, 150000000L, 400000000L};
    private static final int[] HEAD = new int[]{394, 400, 359, 362, 365, 371, 92, 374, 356, 368, 397, 29};
    private static final int[] BODY = new int[]{395, 401, 360, 363, 366, 372, 93, 375, 357, 369, 398, 67};
    private static final int[] LEG = new int[]{396, 402, 361, 364, 367, 373, 94, 376, 358, 370, 399, 68};
    private static boolean loaded;
    private static String loadedKey;
    private static int rewardLevel;
    private static long goldCost;
    private static int gemCost;
    private static long lastAttempt;
    private static long lastReward;
    private static boolean active;
    private static boolean preparing;
    private static long prepareUntil;
    private static long fightUntil;
    private static int round;
    private static int lastCountdown;
    private static long nextChanTry;
    private static long chanReleaseAt;
    private static long nextTienSplit;
    private static long tienClonesUntil;
    private static long nextCloneHit;
    private static final c_0[] tienClones;

    private KKRDH23() {
    }

    private static String key() {
        return PlayerScope.key("kkr_dh23_v1");
    }

    private static long now() {
        return ServerGameClock.nowMillis();
    }

    private static boolean newDay(long l2, long l3) {
        if (l2 <= 0L) {
            return true;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTimeInMillis(l2);
        calendar2.setTimeInMillis(l3);
        return calendar.get(1) != calendar2.get(1) || calendar.get(6) != calendar2.get(6);
    }

    private static void load() {
        try {
            if (PlayerScope.changed("kkr_dh23_scope")) {
                loaded = false;
                loadedKey = null;
                KKRDH23.resetFight(true);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        String string = KKRDH23.key();
        if (loaded && string.equals(loadedKey)) {
            return;
        }
        loaded = true;
        loadedKey = string;
        rewardLevel = 0;
        goldCost = 50000L;
        gemCost = 2;
        lastAttempt = 0L;
        lastReward = 0L;
        try {
            byte[] byArray = KKRBridge.rmsRead(string);
            if (byArray != null) {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                if (dataInputStream.available() >= 4) {
                    rewardLevel = dataInputStream.readInt();
                }
                if (dataInputStream.available() >= 8) {
                    goldCost = dataInputStream.readLong();
                }
                if (dataInputStream.available() >= 4) {
                    gemCost = dataInputStream.readInt();
                }
                if (dataInputStream.available() >= 8) {
                    lastAttempt = dataInputStream.readLong();
                }
                if (dataInputStream.available() >= 8) {
                    lastReward = dataInputStream.readLong();
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (rewardLevel < 0) {
            rewardLevel = 0;
        }
        if (rewardLevel > 12) {
            rewardLevel = 12;
        }
        if (goldCost < 50000L) {
            goldCost = 50000L;
        }
        if (gemCost < 2) {
            gemCost = 2;
        }
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(rewardLevel);
            dataOutputStream.writeLong(goldCost);
            dataOutputStream.writeInt(gemCost);
            dataOutputStream.writeLong(lastAttempt);
            dataOutputStream.writeLong(lastReward);
            dataOutputStream.flush();
            KKRBridge.rmsWrite(KKRDH23.key(), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static int getRewardLevel() {
        KKRDH23.load();
        return rewardLevel;
    }

    public static int getOpponent() {
        return Math.max(1, Math.min(12, round + 1));
    }

    public static String getOpponentName() {
        return KKR23Exact.opponentName();
    }

    public static boolean isRuntimeActive() {
        return active && ba.pU == 186;
    }

    public static boolean isBotActive() {
        return active;
    }

    public static boolean isPreparingState() {
        return KKRDH23.isRuntimeActive() && preparing;
    }

    public static long getPrepareUntilState() {
        return prepareUntil;
    }

    public static boolean pauseBossAI() {
        return KKRDH23.isPreparingState();
    }

    public static boolean blockPlayerAttack(c_0 c_02) {
        return KKRDH23.isPreparingState();
    }

    public static boolean blockBossDamage(int n2) {
        return KKRDH23.isPreparingState();
    }

    public static int head(c_0 c_02) {
        return HEAD[Math.max(0, Math.min(11, round))];
    }

    public static int body(c_0 c_02) {
        return BODY[Math.max(0, Math.min(11, round))];
    }

    public static int leg(c_0 c_02) {
        return LEG[Math.max(0, Math.min(11, round))];
    }

    public static int[][] skills() {
        return KKR23Exact.skills();
    }

    public static boolean handleNpcPacket(byte[] byArray) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = dataInputStream.readUnsignedShort();
            int n3 = dataInputStream.readUnsignedByte();
            if (n2 == 23 && ba.pU == -1) {
                if (n3 == 0) {
                    KKRDH23.showSchedule();
                    return true;
                }
                if (n3 == 2) {
                    KKRDH23.enter();
                    return true;
                }
                return false;
            }
            if (n2 == 23 && ba.pU == 186) {
                KKRDH23.handleMenu(n3);
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    public static boolean menuHandleSelect(int n2, int n3, int n4) {
        if (n2 == 23 && n3 == 52) {
            if (n4 == 0) {
                KKRDH23.showSchedule();
                return true;
            }
            if (n4 == 2) {
                KKRDH23.enter();
                return true;
            }
            return false;
        }
        if (n2 == 23 && n3 == 186) {
            KKRDH23.handleMenu(n4);
            return true;
        }
        return false;
    }

    public static c_0.a menuRoute(int n2, int n3, H h) {
        if (n2 == 23 && n3 == 186) {
            return KKRDH23.menuBuild();
        }
        return null;
    }

    private static void showSchedule() {
        DH23Access.message("L\u1ecbch thi \u0111\u1ea5u trong ng\u00e0y\nGi\u1ea3i Nhi \u0110\u1ed3ng: 8,14,18h\nGi\u1ea3i Si\u00eau c\u1ea5p 1: 9,13,19h\nGi\u1ea3i Si\u00eau C\u1ea5p 2: 10,15,20h\nGi\u1ea3i Si\u00eau c\u1ea5p 3: 11,16,21h\nGi\u1ea3i Ngo\u1ea1i h\u1ea1ng: 12,17,22,23h");
    }

    private static void clearLegacyHud() {
        try {
            Class<?> clazz = Class.forName("a.am");
            Class<?> clazz2 = Class.forName("a.bm");
            Field[] fieldArray = clazz.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                if (!Modifier.isStatic(fieldArray[i].getModifiers()) || fieldArray[i].getType() != clazz2) continue;
                fieldArray[i].setAccessible(true);
                fieldArray[i].set(null, null);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void enter() {
        KKRDH23.load();
        KKRDH23.resetFight(true);
        KKRDH23.clearLegacyHud();
        DH23Travel.teleport(186, 335, 360);
    }

    public static void showGuide() {
        KKR23Exact.showGuide();
    }

    private static c_0.a menuBuild() {
        return (c_0.a)KKR23Exact.menuBuildObject();
    }

    private static void handleMenu(int n2) {
        KKR23Exact.handleMenu(n2);
    }

    private static void leave() {
        KKRDH23.resetFight(true);
        KKRDH23.clearLegacyHud();
        DH23Travel.teleport(52, 335, 336);
    }

    private static boolean hasChest(H h) {
        return KKRDH23.hasItem(h == null ? null : h.e, 570) || KKRDH23.hasItem(h == null ? null : h.f, 570);
    }

    private static boolean hasItem(w_0[] w_0Array, int n2) {
        if (w_0Array == null) {
            return false;
        }
        for (int i = 0; i < w_0Array.length; ++i) {
            w_0 w_02 = w_0Array[i];
            if (w_02 == null || w_02.av() || w_02.cG != n2) continue;
            return true;
        }
        return false;
    }

    private static int emptySlot(w_0[] w_0Array) {
        if (w_0Array == null) {
            return -1;
        }
        for (int i = 0; i < w_0Array.length; ++i) {
            w_0 w_02 = w_0Array[i];
            if (w_02 != null && !w_02.av()) continue;
            return i;
        }
        return -1;
    }

    private static H player() {
        try {
            r_0 r_02 = r_0.a();
            return r_02 == null ? null : r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void start(boolean bl2) {
        KKR23Exact.start(bl2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void startRound(long l2) {
        if (!active) {
            return;
        }
        try {
            KKRCombatFix.removeKKRBoss();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        c_0 c_02 = DH23Access.player();
        if (c_02 == null) {
            KKRDH23.end(false, null);
            return;
        }
        int n2 = Math.max(0, Math.min(11, round));
        KKRDH23.move(c_02, 335, 264);
        KKRCombatFix.restoreRound(c_02);
        KKRCombatFix.setByteField(c_02, "e", (byte)0);
        KKRDH23.setObjField(c_02, "a", null);
        long l3 = DH23Access.maxHp(c_02);
        long l4 = DH23Access.attack(c_02);
        try {
            if (!KKRCombatFix.spawnKKRBoss()) {
                KKRDH23.end(false, "Kh\u00f4ng th\u1ec3 t\u1ea1o \u0111\u1ed1i th\u1ee7.");
                return;
            }
        }
        finally {
            KKRDH23.setLongField(c_02, "d", l3);
            KKRDH23.setLongField(c_02, "f", l4);
        }
        c_0 c_03 = KKRDH23.findBot();
        if (c_03 == null) {
            KKRDH23.end(false, "Kh\u00f4ng th\u1ec3 t\u1ea1o \u0111\u1ed1i th\u1ee7.");
            return;
        }
        DH23Access.setName(c_03, NAMES[n2]);
        DH23Access.setHp(c_03, HP[n2]);
        DH23Access.setMaxHp(c_03, HP[n2]);
        DH23Access.setT(c_03, HP[n2]);
        DH23Access.setAlive(c_03, true);
        KKRDH23.move(c_03, 435, 264);
        KKRDH23.setLongField(c_03, "b", HP[n2]);
        KKRDH23.setLongField(c_03, "e", HP[n2]);
        KKRDH23.setLongField(c_03, "f", 5000L);
        KKRDH23.setIntField(c_03, "B", 5000);
        KKRCombatFix.setByteField(c_03, "e", (byte)0);
        KKRDH23.clearTienClones();
        KKRDH23.releaseChan(c_02);
        preparing = true;
        prepareUntil = l2 + 13000L;
        fightUntil = prepareUntil + 181000L;
        lastCountdown = -1;
        nextChanTry = prepareUntil + 10000L;
        chanReleaseAt = 0L;
        nextTienSplit = prepareUntil + 30000L;
        tienClonesUntil = 0L;
        nextCloneHit = 0L;
    }

    private static void restore(c_0 c_02) {
        long l2 = DH23Access.maxHp(c_02);
        if (l2 > 0L) {
            DH23Access.setHp(c_02, l2);
            DH23Access.setT(c_02, l2);
        }
    }

    private static void move(c_0 c_02, int n2, int n3) {
        if (c_02 == null) {
            return;
        }
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        DH23Access.setAs(c_02, n3);
        KKRDH23.setIntField(c_02, "g", n2);
        KKRDH23.setIntField(c_02, "h", n3);
    }

    private static c_0 findBot() {
        try {
            if (am.U == null) {
                return null;
            }
            for (int i = am.U.size() - 1; i >= 0; --i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || DH23Access.z(c_02 = (c_0)e2) != KKRCombatFix.nativeBossId() || !DH23Access.alive(c_02)) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    public static void tick() {
        KKR23Exact.tick();
    }

    private static void tickSpecial(c_0 c_02, long l2) {
    }

    private static void releaseChan(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            DH23Access.setAi(c_02, false);
            DH23Access.setI(c_02, false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void spawnTienClones(long l2) {
    }

    private static void tickTienClones(c_0 c_02, long l2) {
    }

    private static void removeTienClone(int n2) {
        c_0 c_02 = tienClones[n2];
        if (c_02 != null) {
            try {
                DH23Access.setAlive(c_02, false);
                DH23Access.setHp(c_02, 0L);
                if (am.U != null) {
                    am.U.a(c_02);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            KKRDH23.tienClones[n2] = null;
        }
    }

    private static void clearTienClones() {
        for (int i = 0; i < tienClones.length; ++i) {
            KKRDH23.removeTienClone(i);
        }
        tienClonesUntil = 0L;
        nextCloneHit = 0L;
    }

    public static boolean onBossDeadRouter(c_0 c_02) {
        return KKR23Exact.onBossDeadRouter(c_02);
    }

    public static void loseCurrent(String string) {
        if (active) {
            KKRDH23.end(false, string);
        }
    }

    private static void end(boolean bl2, String string) {
        c_0 c_02 = DH23Access.player();
        KKRDH23.releaseChan(c_02);
        KKRDH23.clearTienClones();
        active = false;
        preparing = false;
        prepareUntil = 0L;
        fightUntil = 0L;
        lastCountdown = -1;
        try {
            KKRCombatFix.removeKKRBoss();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        c_0 c_03 = DH23Access.player();
        if (c_03 != null) {
            KKRDH23.move(c_03, 200 + KKRBridge.random(301), 360);
            KKRCombatFix.setByteField(c_03, "e", (byte)0);
        }
        if (string != null) {
            DH23Access.message(string);
        }
    }

    private static void resetFight(boolean bl2) {
        KKRDH23.releaseChan(DH23Access.player());
        KKRDH23.clearTienClones();
        active = false;
        preparing = false;
        prepareUntil = 0L;
        fightUntil = 0L;
        lastCountdown = -1;
        if (bl2) {
            try {
                KKRCombatFix.removeKKRBoss();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void claimChest() {
        KKRDH23.load();
        if (rewardLevel <= 0) {
            return;
        }
        H h = KKRDH23.player();
        if (h == null || h.e == null) {
            return;
        }
        long l2 = KKRDH23.now();
        if (lastReward > 0L && !KKRDH23.newDay(lastReward, l2)) {
            DH23Access.message("H\u00e3y ch\u1edd \u0111\u1ebfn ng\u00e0y mai");
            return;
        }
        if (KKRDH23.hasChest(h)) {
            DH23Access.message("H\u00e3y m\u1edf r\u01b0\u01a1ng b\u00e1u v\u1eadt tr\u01b0\u1edbc");
            return;
        }
        int n2 = KKRDH23.emptySlot(h.e);
        if (n2 < 0) {
            DH23Access.message("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y, c\u1ea7n m\u1ed9t \u00f4 tr\u1ed1ng \u0111\u1ec3 nh\u1eadn v\u1eadt ph\u1ea9m");
            return;
        }
        w_0 w_02 = w_0.b(570, 1, -1, 0);
        if (w_02 == null) {
            return;
        }
        w_02.v(72, rewardLevel);
        h.e[n2] = w_02;
        rewardLevel = 0;
        goldCost = 50000L;
        gemCost = 2;
        lastReward = l2;
        KKRDH23.save();
        try {
            KKRChestNativeSync.sync(h);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        DH23Access.message("B\u1ea1n \u0111\u00e3 nh\u1eadn R\u01b0\u01a1ng G\u1ed7.");
    }

    public static synchronized void debugClearTime() {
        KKRDH23.load();
        lastAttempt = 0L;
        lastReward = 0L;
        KKRDH23.save();
    }

    private static void setLongField(Object object, String string, long l2) {
        try {
            Field field = KKRDH23.find(object, string, Long.TYPE);
            if (field != null) {
                field.setAccessible(true);
                field.setLong(object, l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setIntField(Object object, String string, int n2) {
        try {
            Field field = KKRDH23.find(object, string, Integer.TYPE);
            if (field != null) {
                field.setAccessible(true);
                field.setInt(object, n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setByteField(Object object, String string, byte by2) {
        try {
            Field field = KKRDH23.find(object, string, Byte.TYPE);
            if (field != null) {
                field.setAccessible(true);
                field.setByte(object, by2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setObjField(Object object, String string, Object object2) {
        try {
            if (object == null) {
                return;
            }
            Field[] fieldArray = object.getClass().getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                if (!fieldArray[i].getName().equals(string) || fieldArray[i].getType().isPrimitive()) continue;
                fieldArray[i].setAccessible(true);
                fieldArray[i].set(object, object2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Field find(Object object, String string, Class clazz) {
        if (object == null) {
            return null;
        }
        Field[] fieldArray = object.getClass().getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            if (!fieldArray[i].getName().equals(string) || fieldArray[i].getType() != clazz) continue;
            return fieldArray[i];
        }
        return null;
    }

    static {
        goldCost = 50000L;
        gemCost = 2;
        lastCountdown = -1;
        tienClones = new c_0[4];
    }
}

