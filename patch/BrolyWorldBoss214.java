/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.ba;
import a.c_0;
import a.q_0;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import patch.BrolyBattleStats395;
import patch.BrolyBossLoot400;
import patch.BrolyChase214;
import patch.BrolyFirstBind350;
import patch.BrolyHeavyFx214;
import patch.BrolyHp214;
import patch.BrolyIntro214;
import patch.BrolyKiEnergy214;
import patch.BrolyLightReaction392;
import patch.BrolyMediumFx214;
import patch.BrolySparking214;
import patch.BrolyState393;
import patch.DH23Access;

public final class BrolyWorldBoss214 {
    public static final int BOSS_ID = -30214;
    public static final int MAP_ID = 214;
    private static final long INITIAL_HP = 10000000000L;
    private static final int INITIAL_DAMAGE = 1;
    private static final int X = 1100;
    private static final int Y = 528;
    private static final long RESPAWN_MS = 1800000L;
    private static final int HEAD = 291;
    private static final int BODY = 292;
    private static final int LEG = 293;
    private static boolean registered;
    private static volatile boolean everSpawned;
    private static volatile boolean defeated;
    private static volatile long respawnAt;
    private static volatile c_0 actor;
    private static long lastAttempt;
    private static long lastSpawnAttempt;
    private static Object nativeTemplate;

    private BrolyWorldBoss214() {
    }

    public static boolean isBossActor(c_0 c_02) {
        return c_02 != null && DH23Access.z(c_02) == -30214;
    }

    public static boolean hasActor() {
        return actor != null && BrolyWorldBoss214.isBossActor(actor) && DH23Access.alive(actor) && DH23Access.hp(actor) > 0L;
    }

    public static c_0 actorForHud() {
        c_0 c_02 = actor;
        return c_02 != null && BrolyWorldBoss214.isBossActor(c_02) && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L ? c_02 : null;
    }

    public static boolean hasEverSpawned() {
        return everSpawned;
    }

    public static boolean isDefeated() {
        return defeated;
    }

    public static boolean isWaitingRespawn() {
        BrolyState393.beforeTick();
        return defeated && System.currentTimeMillis() < respawnAt;
    }

    public static int displayX() {
        c_0 c_02 = actor;
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L ? DH23Access.x(c_02) : 1100;
    }

    public static int displayY() {
        c_0 c_02 = actor;
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L ? DH23Access.ypos(c_02) : 528;
    }

    private static c_0 find() {
        O o = am.U;
        if (o == null) {
            return null;
        }
        for (int i = 0; i < o.size(); ++i) {
            Object e2 = o.elementAt(i);
            if (!(e2 instanceof c_0) || !BrolyWorldBoss214.isBossActor((c_0)e2) || !DH23Access.alive((c_0)e2) || DH23Access.hp((c_0)e2) <= 0L) continue;
            return (c_0)e2;
        }
        return null;
    }

    private static void hideUnexpectedNativeRespawn() {
        O o = am.U;
        if (o == null) {
            return;
        }
        for (int i = o.size() - 1; i >= 0; --i) {
            Object e2 = o.elementAt(i);
            if (!(e2 instanceof c_0) || !BrolyWorldBoss214.isBossActor((c_0)e2)) continue;
            o.o(i);
        }
    }

    private static Field field(Class<?> clazz, String string) throws Exception {
        Field field = clazz.getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static Object findDescriptor(Object[] objectArray, int n2) throws Exception {
        for (int i = 0; i < n2 && i < objectArray.length; ++i) {
            Object object = objectArray[i];
            if (object == null || BrolyWorldBoss214.field(object.getClass(), "vN").getInt(object) != -30214) continue;
            return object;
        }
        return null;
    }

    private static void bindPlayer(Object object) {
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Method method = clazz.getDeclaredMethod("a", new Class[0]);
            method.setAccessible(true);
            Object object2 = method.invoke(null, new Object[0]);
            if (object2 == null) {
                return;
            }
            Object object3 = BrolyWorldBoss214.field(clazz, "b").get(object2);
            if (object3 == null) {
                return;
            }
            int n2 = BrolyWorldBoss214.field(object3.getClass(), "yk").getInt(object3);
            short s = BrolyWorldBoss214.field(object3.getClass(), "an").getShort(object3);
            BrolyWorldBoss214.field(object.getClass(), "vL").setInt(object, n2);
            BrolyWorldBoss214.field(object.getClass(), "vM").setInt(object, s);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean ensureRegistered() {
        try {
            Class[] classArray;
            Class<?> clazz = Class.forName("a.a.d");
            Object[] objectArray = (Object[])BrolyWorldBoss214.field(clazz, "a").get(null);
            int n2 = BrolyWorldBoss214.field(clazz, "vG").getInt(null);
            if (objectArray == null) {
                return false;
            }
            if (BrolyWorldBoss214.findDescriptor(objectArray, n2) == null) {
                Object object;
                if (n2 >= objectArray.length) {
                    int n3 = Math.max(n2 + 16, objectArray.length + 16);
                    object = Array.newInstance(objectArray.getClass().getComponentType(), n3);
                    System.arraycopy(objectArray, 0, object, 0, objectArray.length);
                    BrolyWorldBoss214.field(clazz, "a").set(null, object);
                    objectArray = (Object[])object;
                }
                classArray = new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE};
                object = clazz.getDeclaredMethod("a", classArray);
                ((Method)object).setAccessible(true);
                ((Method)object).invoke(null, -9997, -9997, -30214, 0, 214, 2, "Broly DBS", 291, 292, 293, 10000000000L, 1, 300000);
                objectArray = (Object[])BrolyWorldBoss214.field(clazz, "a").get(null);
                n2 = BrolyWorldBoss214.field(clazz, "vG").getInt(null);
            }
            if ((classArray = BrolyWorldBoss214.findDescriptor(objectArray, n2)) != null) {
                nativeTemplate = classArray;
                BrolyWorldBoss214.bindPlayer(classArray);
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static boolean spawnNativeBase() {
        if (nativeTemplate == null || DH23Access.player() == null || am.U == null) {
            return false;
        }
        try {
            Class<?> clazz = Class.forName("a.a.d");
            Method method = clazz.getDeclaredMethod("c", nativeTemplate.getClass());
            method.setAccessible(true);
            method.invoke(null, nativeTemplate);
            return BrolyWorldBoss214.find() != null;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void anchor(c_0 c_02) {
        try {
            for (Field field : c_0.class.getDeclaredFields()) {
                if (field.getType() != Integer.TYPE || Modifier.isStatic(field.getModifiers()) || !"g".equals(field.getName()) && !"h".equals(field.getName())) continue;
                field.setAccessible(true);
                field.setInt(c_02, "g".equals(field.getName()) ? 1100 : 528);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void tick() {
        c_0 c_02;
        BrolyState393.beforeTick();
        long l2 = System.currentTimeMillis();
        if (lastAttempt == 0L || l2 - lastAttempt >= 2500L) {
            lastAttempt = l2;
            registered = BrolyWorldBoss214.ensureRegistered();
        }
        if (ba.pU != 214) {
            actor = null;
            BrolyLightReaction392.resetOrChase();
            BrolyState393.afterTick();
            return;
        }
        if (actor != null && BrolyWorldBoss214.isBossActor(actor) && DH23Access.hp(actor) <= 0L) {
            defeated = true;
            respawnAt = l2 + 1800000L;
            BrolyBossLoot400.onBossDead(actor);
            BrolyState393.onDeath();
            actor = null;
            BrolyIntro214.onBossDefeated();
            BrolyHp214.onBossDefeated();
            BrolyKiEnergy214.onBossDefeated();
        }
        if (defeated && l2 < respawnAt) {
            BrolyWorldBoss214.hideUnexpectedNativeRespawn();
            actor = null;
            BrolyLightReaction392.resetOrChase();
            BrolyState393.afterTick();
            return;
        }
        if (defeated) {
            defeated = false;
            everSpawned = false;
            lastSpawnAttempt = 0L;
        }
        if ((c_02 = BrolyWorldBoss214.find()) == null && registered && BrolyIntro214.isFinished() && (lastSpawnAttempt == 0L || l2 - lastSpawnAttempt >= 3000L)) {
            lastSpawnAttempt = l2;
            if (BrolyWorldBoss214.spawnNativeBase()) {
                c_02 = BrolyWorldBoss214.find();
            }
        }
        if (c_02 == null) {
            actor = null;
            BrolyLightReaction392.resetOrChase();
            BrolyState393.afterTick();
            return;
        }
        if (actor != c_02) {
            actor = c_02;
            everSpawned = true;
            DH23Access.setMaxHp(c_02, 10000000000L);
            DH23Access.setT(c_02, 10000000000L);
            BrolyHp214.onActorSpawn(c_02);
            BrolyBattleStats395.initializeArmor(c_02);
            if (DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_02) > 10000000000L) {
                DH23Access.setHp(c_02, 10000000000L);
            }
            DH23Access.setName(c_02, "Broly DBS");
            DH23Access.setHead(c_02, 291);
            DH23Access.setBody(c_02, 292);
            DH23Access.setLeg(c_02, 293);
            BrolyFirstBind350.preserveOrInitialize(c_02);
            BrolyState393.onActorBound(actor);
        }
        BrolyLightReaction392.tickOrChase(c_02);
        BrolyHp214.onTick(c_02);
        BrolyState393.afterTick();
    }

    public static boolean renderBoss(c_0 c_02, q_0 q_02) {
        if (ba.pU != 214 || !BrolyWorldBoss214.isBossActor(c_02)) {
            return false;
        }
        if (q_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L) {
            if (!BrolyLightReaction392.renderOrChase(q_02, c_02)) {
                BrolyIntro214.drawActor(q_02, DH23Access.x(c_02), DH23Access.ypos(c_02), BrolyChase214.direction(c_02));
            }
            BrolySparking214.renderAura(q_02, c_02);
            BrolyMediumFx214.render(q_02);
            BrolyHeavyFx214.render(q_02);
        }
        return true;
    }
}

