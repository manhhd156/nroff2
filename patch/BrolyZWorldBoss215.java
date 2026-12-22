/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.ba;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BrolyZBossLoot515;
import patch.BrolyZChase215;
import patch.BrolyZCycle215;
import patch.BrolyZDeathSafety499;
import patch.BrolyZIntro215;
import patch.BrolyZPersistence215;
import patch.BrolyZReaction215;
import patch.DH23Access;

public final class BrolyZWorldBoss215 {
    public static final int BOSS_ID = -30215;
    public static final int MAP_ID = 215;
    private static final long HP = 10000000000L;
    private static final int SPAWN_X = 1100;
    private static final int SPAWN_Y_HINT = 528;
    private static final long RESPAWN_MS = 1800000L;
    private static final int HEAD = 291;
    private static final int BODY = 292;
    private static final int LEG = 293;
    private static volatile c_0 actor;
    private static Object descriptor;
    private static boolean registered;
    private static long lastRegistration;
    private static long lastSpawnTry;
    private static long missingSince;
    private static boolean missingReported;
    private static Field anchorX;
    private static Field anchorY;

    private BrolyZWorldBoss215() {
    }

    public static boolean isBossActor(c_0 c_02) {
        return c_02 != null && DH23Access.z(c_02) == -30215;
    }

    public static boolean allowNativeOnMap(int n2) {
        return n2 == 215 && ba.pU == 215 && !BrolyZWorldBoss215.isWaitingRespawn() && BrolyZIntro215.isFinished();
    }

    public static boolean hasActor() {
        c_0 c_02 = actor;
        return c_02 != null && BrolyZWorldBoss215.isBossActor(c_02) && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L && BrolyZWorldBoss215.contains(c_02);
    }

    public static c_0 actorForHud() {
        return BrolyZWorldBoss215.hasActor() ? actor : null;
    }

    public static boolean isWaitingRespawn() {
        return BrolyZCycle215.isWaitingRespawn();
    }

    public static synchronized void onBossDead(c_0 c_02) {
        if (!BrolyZWorldBoss215.isBossActor(c_02)) {
            BrolyZDeathSafety499.cleanup(c_02);
            return;
        }
        if (BrolyZPersistence215.onDefeated(BrolyZPersistence215.currentTimeMillis(), 1800000L)) {
            BrolyZBossLoot515.onBossDead(c_02);
            BrolyZIntro215.onBossDefeated();
        }
        BrolyZDeathSafety499.cleanup(c_02);
    }

    private static boolean contains(c_0 c_02) {
        O o = am.U;
        if (o == null) {
            return false;
        }
        for (int i = 0; i < o.size(); ++i) {
            if (o.elementAt(i) != c_02) continue;
            return true;
        }
        return false;
    }

    private static c_0 find() {
        O o = am.U;
        if (o == null) {
            return null;
        }
        for (int i = 0; i < o.size(); ++i) {
            c_0 c_02;
            Object e2 = o.elementAt(i);
            if (!(e2 instanceof c_0) || !BrolyZWorldBoss215.isBossActor(c_02 = (c_0)e2) || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) continue;
            return c_02;
        }
        return null;
    }

    private static void removeOnlyBrolyZ() {
        O o = am.U;
        if (o == null) {
            return;
        }
        for (int i = o.size() - 1; i >= 0; --i) {
            Object e2 = o.elementAt(i);
            if (!(e2 instanceof c_0) || !BrolyZWorldBoss215.isBossActor((c_0)e2)) continue;
            o.o(i);
        }
    }

    private static Field typedField(String string, Class clazz) {
        try {
            Field[] fieldArray = c_0.class.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != clazz) continue;
                field.setAccessible(true);
                return field;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static Field field(Class clazz, String string) throws Exception {
        Field field = clazz.getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static boolean ensureRegistered() {
        try {
            Object object;
            Object object2;
            Class<?> clazz = Class.forName("a.a.d");
            Object[] objectArray = (Object[])BrolyZWorldBoss215.field(clazz, "a").get(null);
            int n2 = BrolyZWorldBoss215.field(clazz, "vG").getInt(null);
            if (objectArray == null || n2 < 0 || n2 > objectArray.length) {
                return false;
            }
            Object object3 = null;
            for (int i = 0; i < n2; ++i) {
                object2 = objectArray[i];
                if (object2 == null || BrolyZWorldBoss215.field(object2.getClass(), "vN").getInt(object2) != -30215) continue;
                object3 = object2;
                break;
            }
            if (object3 == null) {
                if (n2 == objectArray.length) {
                    return false;
                }
                Class<Integer> clazz2 = Integer.TYPE;
                object2 = clazz.getDeclaredMethod("a", clazz2, clazz2, clazz2, clazz2, clazz2, clazz2, String.class, clazz2, clazz2, clazz2, Long.TYPE, clazz2, clazz2);
                ((Method)object2).setAccessible(true);
                ((Method)object2).invoke(null, -9998, -9998, -30215, 0, 215, 2, "Broly Z", 291, 292, 293, 10000000000L, 1, 1100);
                objectArray = (Object[])BrolyZWorldBoss215.field(clazz, "a").get(null);
                n2 = BrolyZWorldBoss215.field(clazz, "vG").getInt(null);
                for (int i = 0; i < n2; ++i) {
                    object = objectArray[i];
                    if (object == null || BrolyZWorldBoss215.field(object.getClass(), "vN").getInt(object) != -30215) continue;
                    object3 = object;
                    break;
                }
            }
            if (object3 == null) {
                return false;
            }
            try {
                Class<?> clazz3 = Class.forName("a.a.r");
                object2 = clazz3.getDeclaredMethod("a", new Class[0]);
                ((Method)object2).setAccessible(true);
                Object object4 = ((Method)object2).invoke(null, new Object[0]);
                object = BrolyZWorldBoss215.field(clazz3, "b").get(object4);
                if (object != null) {
                    int n3 = BrolyZWorldBoss215.field(object.getClass(), "yk").getInt(object);
                    short s = BrolyZWorldBoss215.field(object.getClass(), "an").getShort(object);
                    BrolyZWorldBoss215.field(object3.getClass(), "vL").setInt(object3, n3);
                    BrolyZWorldBoss215.field(object3.getClass(), "vM").setInt(object3, s);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            BrolyZWorldBoss215.field(object3.getClass(), "B").setLong(object3, 10000000000L);
            BrolyZWorldBoss215.field(object3.getClass(), "vR").setInt(object3, 1);
            descriptor = object3;
            return true;
        }
        catch (Throwable throwable) {
            descriptor = null;
            return false;
        }
    }

    private static c_0 spawnRegistered() {
        if (!registered || descriptor == null || am.U == null || DH23Access.player() == null) {
            return null;
        }
        try {
            Class<?> clazz = Class.forName("a.a.d");
            Method method = clazz.getDeclaredMethod("c", descriptor.getClass());
            method.setAccessible(true);
            method.invoke(null, descriptor);
            return BrolyZWorldBoss215.find();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void syncNativeFeet(c_0 c_02, int n2, int n3, int n4) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        DH23Access.setDir(c_02, n4);
        try {
            if (anchorX == null) {
                anchorX = BrolyZWorldBoss215.typedField("g", Integer.TYPE);
            }
            if (anchorY == null) {
                anchorY = BrolyZWorldBoss215.typedField("h", Integer.TYPE);
            }
            if (anchorX != null) {
                anchorX.setInt(c_02, n2);
            }
            if (anchorY != null) {
                anchorY.setInt(c_02, n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void tick() {
        c_0 c_02;
        long l2 = BrolyZPersistence215.currentTimeMillis();
        if (ba.pU != 215) {
            actor = null;
            BrolyZReaction215.reset();
            missingSince = 0L;
            missingReported = false;
            return;
        }
        BrolyZIntro215.update();
        if (actor != null && BrolyZWorldBoss215.isBossActor(actor) && DH23Access.hp(actor) <= 0L) {
            BrolyZWorldBoss215.onBossDead(actor);
        }
        if (BrolyZWorldBoss215.isWaitingRespawn()) {
            BrolyZWorldBoss215.removeOnlyBrolyZ();
            actor = null;
            BrolyZReaction215.reset();
            return;
        }
        if (!BrolyZIntro215.isFinished()) {
            BrolyZWorldBoss215.removeOnlyBrolyZ();
            actor = null;
            BrolyZReaction215.reset();
            missingSince = 0L;
            missingReported = false;
            return;
        }
        if (!(actor != null && registered && descriptor != null || lastRegistration != 0L && l2 - lastRegistration < 1500L)) {
            lastRegistration = l2;
            registered = BrolyZWorldBoss215.ensureRegistered();
        }
        if ((c_02 = BrolyZWorldBoss215.find()) == null && registered && (lastSpawnTry == 0L || l2 - lastSpawnTry >= 1000L)) {
            lastSpawnTry = l2;
            c_02 = BrolyZWorldBoss215.spawnRegistered();
        }
        if (c_02 == null) {
            actor = null;
            BrolyZReaction215.reset();
            if (missingSince == 0L) {
                missingSince = l2;
            }
            if (!missingReported && l2 - missingSince >= 3500L) {
                missingReported = true;
                try {
                    DH23Access.message(registered ? "Broly Z: ch\u01b0a t\u1ea1o \u0111\u01b0\u1ee3c th\u1ef1c th\u1ec3 native" : "Broly Z: l\u1ed7i \u0111\u0103ng k\u00fd boss native");
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            return;
        }
        missingSince = 0L;
        missingReported = false;
        if (actor != c_02) {
            actor = c_02;
            BrolyZReaction215.reset();
            DH23Access.setName(c_02, "Broly Z");
            DH23Access.setMaxHp(c_02, 10000000000L);
            DH23Access.setT(c_02, 10000000000L);
            DH23Access.setHead(c_02, 291);
            DH23Access.setBody(c_02, 292);
            DH23Access.setLeg(c_02, 293);
        }
        BrolyZPersistence215.tick(c_02);
        BrolyZWorldBoss215.syncNativeFeet(c_02, BrolyZChase215.x(c_02), BrolyZChase215.y(c_02), BrolyZChase215.direction(c_02));
    }

    public static boolean renderBoss(c_0 c_02, q_0 q_02) {
        if (ba.pU != 215 || !BrolyZWorldBoss215.isBossActor(c_02)) {
            return false;
        }
        if (q_02 != null && c_02 == actor && BrolyZIntro215.isFinished()) {
            BrolyZWorldBoss215.syncNativeFeet(c_02, BrolyZChase215.x(c_02), BrolyZChase215.y(c_02), BrolyZChase215.direction(c_02));
            BrolyZReaction215.render(q_02, c_02);
        }
        return true;
    }
}

