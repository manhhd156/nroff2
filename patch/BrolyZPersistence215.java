/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import patch.BrolyZBattleStats215;
import patch.BrolyZChase215;
import patch.BrolyZCycle215;
import patch.BrolyZDeathSafety499;
import patch.BrolyZKiEnergy215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.Store;

public final class BrolyZPersistence215 {
    private static final int MAP = 215;
    private static final long MAX_HP = 10000000000L;
    private static final int MAGIC = 1113215793;
    private static final int VERSION = 1;
    private static final long SAVE_PERIOD_MS = 1000L;
    private static final int ARRIVAL_X = 970;
    private static final int ARRIVAL_Y = 552;
    private static final String[][] FIELDS = new String[][]{{"BrolyZLight215", "completedGroundLights"}, {"BrolyZLight215", "completedAirLights"}, {"BrolyZMedium215", "observedGroundLights"}, {"BrolyZMedium215", "observedAirLights"}, {"BrolyZHeavy215", "lastObservedLights"}, {"BrolyZHeavy215", "lightStreak"}, {"BrolyZAerialBaixo215", "observedAirLights"}, {"BrolyZAerialHeavy215", "observedLights"}, {"BrolyZSpecial215", "consumedLightCount"}, {"BrolyZSpecial215", "nextReadyAt"}, {"BrolyZAerialSpecial215", "consumedLights"}, {"BrolyZAerialSpecial215", "nextReadyAt"}, {"BrolyZEraserBlow215", "consumedLights"}, {"BrolyZEraserBlow215", "nextReadyAt"}, {"BrolyZEraserCannon215", "consumedLights"}, {"BrolyZEraserCannon215", "readyAt"}, {"BrolyZGiganticClaw215", "consumedLights"}, {"BrolyZGiganticClaw215", "readyAt"}, {"BrolyZGiganticStrike215", "consumedLights"}, {"BrolyZGiganticStrike215", "readyAt"}, {"BrolyZLariatExpress215", "consumedGroundLights"}, {"BrolyZLariatExpress215", "consumedAirLights"}, {"BrolyZLariatExpress215", "readyAt"}, {"BrolyZShellPowered215", "consumedLights"}, {"BrolyZShellPowered215", "readyAt"}, {"BrolyZUltimateMeteor215", "consumedLights"}, {"BrolyZUltimateMeteor215", "readyAt"}, {"BrolyZSparking215", "cooldownUntil"}, {"BrolyZSparking215", "guaranteedAt"}, {"BrolyZKiCharge215", "retryAfter"}, {"BrolyZMedium215", "groundStreak"}, {"BrolyZMedium215", "airStreak"}, {"BrolyZSpecialChoice215", "consumedLights"}, {"BrolyZSpecialChoice215", "nextReadyAt"}};
    private static final Field[] F = new Field[FIELDS.length];
    private static boolean fieldsDone;
    private static Field chaseTracked;
    private static Field chaseFeetX;
    private static Field chaseFeetY;
    private static Field chaseFacing;
    private static Field chaseState;
    private static Field chaseAt;
    private static Field chaseLastAt;
    private static Field chaseLastGroundY;
    private static Field chaseGroundedSince;
    private static Field chasePendingAirSince;
    private static Field chaseMovementRemainder;
    private static Field chaseDashKiRemainder;
    private static Field chaseDescentFloorY;
    private static Field currentKi;
    private static Field defenseStage;
    private static Field defenseActor;
    private static Object specialChooser;
    private static String owner;
    private static String key;
    private static boolean known;
    private static long hp;
    private static int x;
    private static int y;
    private static int dir;
    private static int ki;
    private static int stage;
    private static long[] saved;
    private static long lastWritten;
    private static c_0 actor;
    private static boolean restored;

    private BrolyZPersistence215() {
    }

    private static Field field(Class clazz, String string) {
        try {
            Field field = clazz.getDeclaredField(string);
            field.setAccessible(true);
            return field;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void prepare() {
        if (fieldsDone) {
            return;
        }
        fieldsDone = true;
        for (int i = 0; i < F.length; ++i) {
            try {
                BrolyZPersistence215.F[i] = BrolyZPersistence215.field(Class.forName("patch." + FIELDS[i][0]), FIELDS[i][1]);
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        Class<BrolyZChase215> clazz = BrolyZChase215.class;
        chaseTracked = BrolyZPersistence215.field(clazz, "tracked");
        chaseFeetX = BrolyZPersistence215.field(clazz, "feetX");
        chaseFeetY = BrolyZPersistence215.field(clazz, "feetY");
        chaseFacing = BrolyZPersistence215.field(clazz, "facing");
        chaseState = BrolyZPersistence215.field(clazz, "state");
        chaseAt = BrolyZPersistence215.field(clazz, "stateAt");
        chaseLastAt = BrolyZPersistence215.field(clazz, "lastAt");
        chaseLastGroundY = BrolyZPersistence215.field(clazz, "lastGroundY");
        chaseGroundedSince = BrolyZPersistence215.field(clazz, "groundedSince");
        chasePendingAirSince = BrolyZPersistence215.field(clazz, "pendingAirSince");
        chaseMovementRemainder = BrolyZPersistence215.field(clazz, "movementRemainder");
        chaseDashKiRemainder = BrolyZPersistence215.field(clazz, "dashKiRemainder");
        chaseDescentFloorY = BrolyZPersistence215.field(clazz, "descentFloorY");
        currentKi = BrolyZPersistence215.field(BrolyZKiEnergy215.class, "current");
        defenseStage = BrolyZPersistence215.field(BrolyZBattleStats215.class, "highestStage");
        defenseActor = BrolyZPersistence215.field(BrolyZBattleStats215.class, "stageActor");
        try {
            Field field = BrolyZPersistence215.field(BrolyZChase215.class, "SPECIAL_CHOOSER");
            if (field != null) {
                specialChooser = field.get(null);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long number(Field field) {
        if (field == null) {
            return 0L;
        }
        try {
            Object object;
            Class<?> clazz = field.getType();
            Object object2 = object = Modifier.isStatic(field.getModifiers()) ? null : specialChooser;
            if (!Modifier.isStatic(field.getModifiers()) && object == null) {
                return 0L;
            }
            if (clazz == Long.TYPE) {
                return field.getLong(object);
            }
            if (clazz == Integer.TYPE) {
                return field.getInt(object);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return 0L;
    }

    private static void put(Field field, long l2) {
        if (field == null) {
            return;
        }
        try {
            Object object;
            Class<?> clazz = field.getType();
            Object object2 = object = Modifier.isStatic(field.getModifiers()) ? null : specialChooser;
            if (!Modifier.isStatic(field.getModifiers()) && object == null) {
                return;
            }
            if (clazz == Long.TYPE) {
                field.setLong(object, l2);
            } else if (clazz == Integer.TYPE) {
                field.setInt(object, (int)Math.max(Integer.MIN_VALUE, Math.min(Integer.MAX_VALUE, l2)));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensureScope() {
        String string;
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string = "current";
        }
        if (string == null) {
            string = "current";
        }
        if (string.equals(owner)) {
            return;
        }
        owner = string;
        key = "brzstate215_" + Integer.toHexString(string.hashCode());
        actor = null;
        restored = false;
        known = false;
        hp = 10000000000L;
        x = 1100;
        y = 528;
        dir = 1;
        ki = 100;
        stage = 0;
        saved = new long[FIELDS.length];
        lastWritten = 0L;
        try {
            byte[] byArray = Store.read(key);
            if (byArray == null) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1113215793 || dataInputStream.readInt() != 1) {
                return;
            }
            boolean bl2 = dataInputStream.readBoolean();
            long l2 = dataInputStream.readLong();
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readInt();
            int n5 = dataInputStream.readInt();
            int n6 = dataInputStream.readInt();
            int n7 = dataInputStream.readInt();
            if (!bl2 || l2 <= 0L || l2 > 10000000000L || n2 < 24 || n2 > 1896 || n3 < 20 || n3 > 710 || n4 != 1 && n4 != -1 || n5 < 0 || n5 > 700 || n6 < 0 || n6 > 9 || n7 != FIELDS.length || dataInputStream.available() != n7 * 8) {
                return;
            }
            long[] lArray = new long[n7];
            for (int i = 0; i < n7; ++i) {
                lArray[i] = dataInputStream.readLong();
            }
            known = true;
            hp = l2;
            x = n2;
            y = n3;
            dir = n4;
            ki = n5;
            stage = n6;
            saved = lArray;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void save() {
        if (key == null) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(300);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1113215793);
            dataOutputStream.writeInt(1);
            dataOutputStream.writeBoolean(known);
            dataOutputStream.writeLong(hp);
            dataOutputStream.writeInt(x);
            dataOutputStream.writeInt(y);
            dataOutputStream.writeInt(dir);
            dataOutputStream.writeInt(ki);
            dataOutputStream.writeInt(stage);
            dataOutputStream.writeInt(saved.length);
            for (int i = 0; i < saved.length; ++i) {
                dataOutputStream.writeLong(saved[i]);
            }
            dataOutputStream.flush();
            Store.write(key, byteArrayOutputStream.toByteArray());
            lastWritten = System.currentTimeMillis();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void snapshot(c_0 c_02, boolean bl2) {
        if (c_02 == null || !BrolyZWorldBoss215.isBossActor(c_02)) {
            return;
        }
        if (BrolyZCycle215.isWaitingRespawn()) {
            return;
        }
        long l2 = DH23Access.hp(c_02);
        if (l2 <= 0L) {
            return;
        }
        long l3 = System.currentTimeMillis();
        if (!bl2 && l3 - lastWritten < 1000L) {
            return;
        }
        BrolyZPersistence215.prepare();
        hp = Math.min(l2, 10000000000L);
        x = BrolyZChase215.x(c_02);
        y = BrolyZChase215.y(c_02);
        dir = BrolyZChase215.direction(c_02) < 0 ? -1 : 1;
        x = Math.max(32, Math.min(1888, x));
        y = Math.max(24, Math.min(690, y));
        ki = (int)Math.max(0L, Math.min(700L, BrolyZPersistence215.number(currentKi)));
        stage = (int)Math.max(0L, Math.min(9L, BrolyZPersistence215.number(defenseStage)));
        for (int i = 0; i < saved.length; ++i) {
            BrolyZPersistence215.saved[i] = BrolyZPersistence215.number(F[i]);
        }
        known = true;
        BrolyZPersistence215.save();
    }

    private static void restore(c_0 c_02) {
        if (!known || BrolyZCycle215.isWaitingRespawn()) {
            return;
        }
        BrolyZPersistence215.prepare();
        try {
            int n2;
            int n3;
            DH23Access.setHp(c_02, hp);
            if (chaseTracked != null) {
                chaseTracked.set(null, c_02);
            }
            if ((n3 = BrolyZChase215.groundAt(n2 = Math.max(32, Math.min(1888, x)), 528)) < 24 || n3 > 690) {
                n3 = Math.max(24, Math.min(690, y));
            }
            BrolyZPersistence215.put(chaseFeetX, n2);
            BrolyZPersistence215.put(chaseFeetY, n3);
            BrolyZPersistence215.put(chaseFacing, dir);
            BrolyZPersistence215.put(chaseState, 0L);
            long l2 = System.currentTimeMillis();
            BrolyZPersistence215.put(chaseAt, l2);
            BrolyZPersistence215.put(chaseLastAt, l2);
            BrolyZPersistence215.put(chaseLastGroundY, n3);
            BrolyZPersistence215.put(chaseGroundedSince, l2);
            BrolyZPersistence215.put(chasePendingAirSince, 0L);
            BrolyZPersistence215.put(chaseMovementRemainder, 0L);
            BrolyZPersistence215.put(chaseDashKiRemainder, 0L);
            BrolyZPersistence215.put(chaseDescentFloorY, n3);
            DH23Access.setX(c_02, n2);
            DH23Access.setY(c_02, n3);
            DH23Access.setDir(c_02, dir);
            BrolyZPersistence215.put(currentKi, ki);
            for (int i = 0; i < saved.length; ++i) {
                long l3 = saved[i];
                l3 = FIELDS[i][1].endsWith("At") || FIELDS[i][1].endsWith("Until") || FIELDS[i][1].endsWith("After") ? Math.max(0L, Math.min(l3, l2 + 3600000L)) : Math.max(0L, Math.min(l3, 1000000L));
                BrolyZPersistence215.put(F[i], l3);
            }
            BrolyZPersistence215.put(defenseStage, stage);
            if (defenseActor != null) {
                defenseActor.set(null, c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void tick(c_0 c_02) {
        BrolyZPersistence215.ensureScope();
        if (c_02 == null || !BrolyZWorldBoss215.isBossActor(c_02)) {
            BrolyZBattleStats215.tick(c_02);
            return;
        }
        if (actor != c_02) {
            if (actor != null) {
                BrolyZPersistence215.snapshot(actor, true);
            }
            actor = c_02;
            restored = false;
            BrolyZDeathSafety499.resetTransient();
            BrolyZBattleStats215.tick(c_02);
            if (known) {
                BrolyZPersistence215.restore(c_02);
            } else {
                BrolyZPersistence215.prepare();
                BrolyZPersistence215.put(defenseStage, 0L);
                try {
                    if (defenseActor != null) {
                        defenseActor.set(null, c_02);
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            restored = true;
            BrolyZPersistence215.snapshot(c_02, true);
        } else {
            BrolyZBattleStats215.tick(c_02);
            BrolyZPersistence215.snapshot(c_02, false);
        }
    }

    public static synchronized long currentTimeMillis() {
        long l2 = System.currentTimeMillis();
        if (ba.pU != 215 && actor != null) {
            BrolyZPersistence215.snapshot(actor, true);
            BrolyZDeathSafety499.resetTransient();
            actor = null;
            restored = false;
        }
        return l2;
    }

    public static synchronized void onActorDamaged(c_0 c_02) {
        if (c_02 == null || !BrolyZWorldBoss215.isBossActor(c_02)) {
            return;
        }
        BrolyZPersistence215.ensureScope();
        if (DH23Access.hp(c_02) <= 0L) {
            BrolyZWorldBoss215.onBossDead(c_02);
            return;
        }
        if (actor == c_02) {
            BrolyZPersistence215.snapshot(c_02, true);
        }
    }

    public static synchronized void flush() {
        BrolyZPersistence215.ensureScope();
        c_0 c_02 = actor;
        if (c_02 != null) {
            if (DH23Access.hp(c_02) <= 0L) {
                BrolyZWorldBoss215.onBossDead(c_02);
            } else {
                BrolyZPersistence215.snapshot(c_02, true);
            }
        }
    }

    public static synchronized boolean onDefeated(long l2, long l3) {
        boolean bl2 = BrolyZCycle215.onDefeated(l2, l3);
        if (bl2) {
            BrolyZPersistence215.ensureScope();
            actor = null;
            restored = false;
            known = false;
            hp = 10000000000L;
            x = 1100;
            y = 528;
            dir = 1;
            ki = 100;
            stage = 0;
            saved = new long[FIELDS.length];
            BrolyZPersistence215.save();
        }
        return bl2;
    }

    public static synchronized void capsuleTravel(int n2, int n3, int n4) {
        if (ba.pU == 215 && n2 != 215 && actor != null) {
            BrolyZPersistence215.snapshot(actor, true);
        }
        if (n2 == 215) {
            n3 = 970;
            n4 = 552;
        }
        KKRBridge.capsuleTravel(n2, n3, n4);
    }

    static {
        saved = new long[FIELDS.length];
    }
}

