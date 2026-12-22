/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BeastFlight;
import patch.BeastGroundHeavy;
import patch.BeastGroundMedium;
import patch.BeastHitKillCharge;
import patch.BeastKiCharge;
import patch.BeastLight;
import patch.BeastReaction;
import patch.BeastSkillFourMux;
import patch.BeastSkillSevenCombat;
import patch.BeastSparking;
import patch.BeastUltimateHitKill;
import patch.BossStateStorage;

public final class BeastKiEnergy {
    private static final int BOSS_ID = -30118;
    private static final int MAX_KI = 700;
    private static final int LOW_KI = 150;
    private static final int INITIAL_KI = 100;
    private static final int MAX_HITS = 8;
    private static final long START_MS = 250L;
    private static final long FINISH_BEGIN_MS = 2250L;
    private static final long FINISH_MS = 200L;
    private static final long CHARGE_LOOP_MS = 800L;
    private static final long CHARGE_TICK_MS = 100L;
    private static final long CHARGE_STEP_MS = 1500L;
    private static final long HIT_SEPARATION_MS = 120L;
    private static final long INTERRUPT_COOLDOWN_MS = 4000L;
    private static final long SAVE_INTERVAL_MS = 2000L;
    private static final int SAVE_MAGIC = 1195526193;
    private static int ki = 100;
    private static int hits;
    private static Object chargingOwner;
    private static long beganAt;
    private static long lastGainAt;
    private static long finishAt;
    private static long lastHitAt;
    private static long retryAfter;
    private static long lastSave;
    private static boolean finishing;
    private static boolean loaded;
    private static boolean dirty;
    private static String storageKey;
    private static Field originalBegun;
    private static Method playerMethod;
    private static Method introReady;

    private BeastKiEnergy() {
    }

    private static void put32(byte[] byArray, int n2, int n3) {
        byArray[n2] = (byte)(n3 >>> 24);
        byArray[n2 + 1] = (byte)(n3 >>> 16);
        byArray[n2 + 2] = (byte)(n3 >>> 8);
        byArray[n2 + 3] = (byte)n3;
    }

    private static int get32(byte[] byArray, int n2) {
        return (byArray[n2] & 0xFF) << 24 | (byArray[n2 + 1] & 0xFF) << 16 | (byArray[n2 + 2] & 0xFF) << 8 | byArray[n2 + 3] & 0xFF;
    }

    private static String key() {
        try {
            Field field = Class.forName("patch.GohanBeastWorldBoss").getDeclaredField("scopeKey");
            field.setAccessible(true);
            String string = (String)field.get(null);
            if (string != null && (string.startsWith("gbwb1_") || string.startsWith("gohan_beast_world_boss_v1")) && string.length() < 180) {
                return string + "_ki_v1";
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return "gbwb1_beast_ki_v1";
    }

    private static void ensureLoaded() {
        String string = BeastKiEnergy.key();
        if (loaded && string.equals(storageKey)) {
            return;
        }
        if (loaded && dirty) {
            BeastKiEnergy.saveNow();
        }
        storageKey = string;
        loaded = true;
        ki = 100;
        dirty = false;
        try {
            int n2;
            byte[] byArray = BossStateStorage.read(storageKey);
            if (byArray != null && byArray.length >= 32 && BeastKiEnergy.get32(byArray, 0) == 1195526193 && BeastKiEnergy.get32(byArray, 4) == 1 && (n2 = BeastKiEnergy.get32(byArray, 8)) >= 0 && n2 <= 700) {
                ki = n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void saveNow() {
        if (!loaded || !dirty || storageKey == null) {
            return;
        }
        try {
            byte[] byArray = new byte[32];
            BeastKiEnergy.put32(byArray, 0, 1195526193);
            BeastKiEnergy.put32(byArray, 4, 1);
            BeastKiEnergy.put32(byArray, 8, ki);
            BeastKiEnergy.put32(byArray, 12, 700);
            BossStateStorage.write(storageKey, byArray);
            dirty = false;
            lastSave = System.currentTimeMillis();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setKi(int n2) {
        int n3 = Math.max(0, Math.min(700, n2));
        if (n3 != ki) {
            ki = n3;
            dirty = true;
        }
        long l2 = System.currentTimeMillis();
        if (dirty && l2 - lastSave >= 2000L) {
            BeastKiEnergy.saveNow();
        }
    }

    public static synchronized int currentKi() {
        BeastKiEnergy.ensureLoaded();
        return ki;
    }

    public static synchronized int maximumKi() {
        return 700;
    }

    public static synchronized boolean spend(int n2) {
        BeastKiEnergy.ensureLoaded();
        if (n2 < 0 || ki < n2) {
            return false;
        }
        BeastKiEnergy.setKi(ki - n2);
        BeastKiEnergy.saveNow();
        return true;
    }

    public static synchronized void gain(int n2) {
        BeastKiEnergy.ensureLoaded();
        if (n2 > 0) {
            BeastKiEnergy.setKi(ki + n2);
        }
    }

    public static synchronized long onOutgoing(long l2, int n2) {
        if (n2 == -30118 && l2 > 0L) {
            BeastKiEnergy.gain(25);
        }
        return l2;
    }

    private static Object player() {
        try {
            if (playerMethod == null) {
                playerMethod = Class.forName("patch.DH23Access").getMethod("player", new Class[0]);
            }
            return playerMethod.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean canBegin(Object object, long l2) {
        if (BeastUltimateHitKill.activeFor(object)) {
            return false;
        }
        if (BeastSkillFourMux.activeFor(object)) {
            return false;
        }
        if (object == null || BeastKiEnergy.currentKi() >= BeastUltimateHitKill.chargeThreshold() || l2 < retryAfter) {
            return false;
        }
        try {
            if (BeastReaction.activeFor(object) || BeastGroundMedium.activeFor(object) || BeastGroundHeavy.activeFor(object) || BeastHitKillCharge.activeFor(object) || BeastLight.activeMoveForTest() >= 0 || BeastFlight.modeForTest() != 0) {
                return false;
            }
        }
        catch (Throwable throwable) {
            return false;
        }
        return true;
    }

    private static boolean start(Object object, Object object2, long l2) {
        if (!BeastKiEnergy.canBegin(object, l2)) {
            return false;
        }
        if (!BeastKiCharge.begin(object, object2, l2)) {
            return false;
        }
        chargingOwner = object;
        beganAt = l2;
        lastGainAt = l2 + 250L;
        finishAt = 0L;
        lastHitAt = 0L;
        hits = 0;
        finishing = false;
        return true;
    }

    public static synchronized boolean beginIfLow(Object object, Object object2, long l2) {
        return BeastKiEnergy.start(object, object2, l2);
    }

    public static synchronized boolean ensureActive(Object object) {
        if (BeastKiCharge.activeFor(object)) {
            return true;
        }
        long l2 = System.currentTimeMillis();
        if (BeastKiEnergy.canBegin(object, l2)) {
            return BeastKiEnergy.start(object, BeastKiEnergy.player(), l2);
        }
        return false;
    }

    private static void setOriginalStart(long l2) {
        try {
            if (originalBegun == null) {
                originalBegun = BeastKiCharge.class.getDeclaredField("begun");
                originalBegun.setAccessible(true);
            }
            originalBegun.setLong(null, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int chargeStage(long l2) {
        int n2 = (int)(Math.max(0L, l2) / 1500L);
        return Math.min(5, n2);
    }

    private static void finish(long l2, boolean bl2) {
        if (finishing) {
            return;
        }
        finishing = true;
        finishAt = l2;
        if (bl2) {
            retryAfter = l2 + 4000L;
        }
        BeastKiEnergy.saveNow();
    }

    public static synchronized void beforeTick(Object object, long l2) {
        if (BeastSparking.tick(object, l2)) {
            return;
        }
        if (object == null || object != chargingOwner || !BeastKiCharge.activeFor(object)) {
            return;
        }
        if (!finishing && l2 >= beganAt + 250L) {
            while (lastGainAt + 100L <= l2 && ki < 700) {
                int n2 = BeastKiEnergy.chargeStage((lastGainAt += 100L) - (beganAt + 250L));
                BeastKiEnergy.setKi(ki + 10 + n2 * 5);
            }
            if (ki >= 700) {
                BeastKiEnergy.finish(l2, false);
            }
        }
        if (finishing) {
            long l3 = Math.max(0L, Math.min(201L, l2 - finishAt));
            BeastKiEnergy.setOriginalStart(l2 - 2250L - l3);
        } else {
            long l4 = Math.max(0L, l2 - beganAt);
            long l5 = l4 < 250L ? l4 : 250L + (l4 - 250L) % 800L;
            BeastKiEnergy.setOriginalStart(l2 - l5);
        }
    }

    public static synchronized long reduceIncoming(long l2, Object object) {
        if (BeastSkillSevenCombat.absorbAndCounter(object, l2, 0L)) {
            return 0L;
        }
        if (l2 <= 0L || object == null || object != chargingOwner || finishing || !BeastKiCharge.activeFor(object)) {
            return l2;
        }
        long l3 = System.currentTimeMillis();
        if (lastHitAt == 0L || l3 - lastHitAt >= 120L) {
            lastHitAt = l3;
            if (++hits >= 8) {
                BeastKiEnergy.finish(l3, true);
            }
        }
        return Math.max(1L, (l2 + 99L) / 100L);
    }

    public static synchronized boolean allowReaction(Object object) {
        if (BeastSkillSevenCombat.activeFor(object)) {
            return false;
        }
        if (object != null && object == chargingOwner && !finishing && BeastKiCharge.activeFor(object)) {
            return false;
        }
        try {
            if (introReady == null) {
                introReady = Class.forName("patch.BeastIntro").getMethod("readyForChase", Object.class);
            }
            return Boolean.TRUE.equals(introReady.invoke(null, object));
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized int hitCountForTest() {
        return hits;
    }

    public static synchronized boolean finishingForTest() {
        return finishing;
    }

    public static synchronized void setKiForTest(int n2) {
        BeastKiEnergy.ensureLoaded();
        BeastKiEnergy.setKi(n2);
    }
}

