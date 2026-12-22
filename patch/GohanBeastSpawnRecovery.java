/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Vector;
import patch.GohanBeastActorPlacement;
import patch.GohanBeastWorldBoss;
import patch.OfflineZone;
import patch.WorldBossNativeClock;

public final class GohanBeastSpawnRecovery {
    private static final int ID = -30118;
    private static final int MAP = 213;
    private static final long MISSING_MS = 1000L;
    private static final long RETRY_MS = 2000L;
    private static long missingSince;
    private static long lastTry;
    private static volatile String condition;
    private static Field arrayField;
    private static Field countField;
    private static Field idField;
    private static Object cachedEntry;
    private static int cachedIndex;

    private GohanBeastSpawnRecovery() {
    }

    private static Class registryClass() throws Exception {
        return Class.forName("a.a.d");
    }

    private static Object[] entries() throws Exception {
        if (arrayField == null) {
            arrayField = GohanBeastSpawnRecovery.registryClass().getDeclaredField("a");
            arrayField.setAccessible(true);
        }
        return (Object[])arrayField.get(null);
    }

    private static int count(Object[] objectArray) throws Exception {
        int n2;
        if (countField == null) {
            countField = GohanBeastSpawnRecovery.registryClass().getDeclaredField("vG");
            countField.setAccessible(true);
        }
        if ((n2 = countField.getInt(null)) < 0) {
            n2 = 0;
        }
        return Math.min(n2, objectArray.length);
    }

    private static int entryId(Object object) throws Exception {
        if (idField == null || idField.getDeclaringClass() != object.getClass()) {
            idField = object.getClass().getDeclaredField("vN");
            idField.setAccessible(true);
        }
        return idField.getInt(object);
    }

    private static void bindPlayer(Object object) {
        if (object == null) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Method method = clazz.getDeclaredMethod("a", new Class[0]);
            method.setAccessible(true);
            Object object2 = method.invoke(null, new Object[0]);
            if (object2 == null) {
                return;
            }
            Field field = clazz.getDeclaredField("b");
            field.setAccessible(true);
            Object object3 = field.get(object2);
            if (object3 == null) {
                return;
            }
            Field field2 = object3.getClass().getDeclaredField("yk");
            Field field3 = object3.getClass().getDeclaredField("an");
            field2.setAccessible(true);
            field3.setAccessible(true);
            int n2 = field2.getInt(object3);
            short s = field3.getShort(object3);
            Field field4 = object.getClass().getDeclaredField("vL");
            Field field5 = object.getClass().getDeclaredField("vM");
            field4.setAccessible(true);
            field5.setAccessible(true);
            if (field4.getInt(object) != n2) {
                field4.setInt(object, n2);
            }
            if (field5.getInt(object) != s) {
                field5.setInt(object, s);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object descriptor() throws Exception {
        Object[] objectArray = GohanBeastSpawnRecovery.entries();
        if (objectArray == null) {
            condition = "registry not initialized";
            return null;
        }
        int n2 = GohanBeastSpawnRecovery.count(objectArray);
        if (cachedEntry != null && cachedIndex >= 0 && cachedIndex < n2 && cachedEntry == objectArray[cachedIndex] && GohanBeastSpawnRecovery.entryId(cachedEntry) == -30118) {
            GohanBeastSpawnRecovery.bindPlayer(cachedEntry);
            condition = "registered";
            return cachedEntry;
        }
        cachedIndex = -1;
        cachedEntry = null;
        for (int i = 0; i < n2; ++i) {
            if (objectArray[i] == null || GohanBeastSpawnRecovery.entryId(objectArray[i]) != -30118) continue;
            cachedEntry = objectArray[i];
            cachedIndex = i;
            GohanBeastSpawnRecovery.bindPlayer(objectArray[i]);
            condition = "registered";
            return objectArray[i];
        }
        condition = n2 == objectArray.length ? "native boss registry full" : "not registered";
        return null;
    }

    public static synchronized boolean registryContainsBeast() {
        try {
            return GohanBeastSpawnRecovery.descriptor() != null;
        }
        catch (Throwable throwable) {
            condition = "registry inaccessible: " + throwable.getClass().getName();
            return false;
        }
    }

    private static boolean actorExists() throws Exception {
        Class<?> clazz = Class.forName("a.am");
        Field field = clazz.getField("U");
        Object object = field.get(null);
        if (object == null) {
            throw new IllegalStateException("actor list not ready");
        }
        if (!(object instanceof Vector)) {
            throw new IllegalStateException("actor list incompatible");
        }
        Vector vector = (Vector)object;
        for (int i = 0; i < vector.size(); ++i) {
            Object e2 = vector.elementAt(i);
            if (e2 == null || e2.getClass().getField("z").getInt(e2) != -30118) continue;
            return true;
        }
        return false;
    }

    public static synchronized void observeActor(Object object) {
        if (object != null) {
            missingSince = 0L;
            condition = "actor present";
            return;
        }
        try {
            if (!GohanBeastWorldBoss.isAlive() || GohanBeastWorldBoss.currentZone() < 0 || GohanBeastWorldBoss.currentZone() > 7 || OfflineZone.currentMap() != 213 || OfflineZone.current() != GohanBeastWorldBoss.currentZone()) {
                missingSince = 0L;
                return;
            }
            long l2 = WorldBossNativeClock.nowMillis();
            if (missingSince <= 0L || l2 < missingSince) {
                missingSince = l2;
                return;
            }
            if (l2 - missingSince < 1000L) {
                return;
            }
            if (lastTry > 0L && l2 >= lastTry && l2 - lastTry < 2000L) {
                return;
            }
            lastTry = l2;
            if (GohanBeastSpawnRecovery.actorExists()) {
                condition = "native actor present";
                missingSince = 0L;
                return;
            }
            Object object2 = GohanBeastSpawnRecovery.descriptor();
            if (object2 == null) {
                return;
            }
            Method method = GohanBeastSpawnRecovery.registryClass().getDeclaredMethod("c", object2.getClass());
            method.setAccessible(true);
            method.invoke(null, object2);
            if (GohanBeastSpawnRecovery.actorExists()) {
                condition = "actor restored";
                missingSince = 0L;
            } else {
                condition = "native spawn returned without actor";
            }
        }
        catch (Throwable throwable) {
            condition = "spawn failure: " + throwable.getClass().getName();
        }
    }

    public static synchronized String decorateStatus(String string) {
        try {
            if (GohanBeastWorldBoss.isAlive()) {
                int n2 = GohanBeastWorldBoss.currentZone();
                String string2 = " (khu " + n2 + ")";
                Object object = GohanBeastSpawnRecovery.descriptor();
                if (object == null) {
                    string2 = string2 + " [" + condition + "]";
                } else {
                    try {
                        int n3 = OfflineZone.currentMap();
                        int n4 = OfflineZone.current();
                        if (n3 == 213 && n4 == n2) {
                            string2 = string2 + (GohanBeastSpawnRecovery.actorExists() ? " [actor OK]" : " [actor missing: " + condition + "]");
                        }
                    }
                    catch (Throwable throwable) {
                        string2 = string2 + " [actor status: " + throwable.getClass().getName() + "]";
                    }
                }
                if (condition.startsWith("spawn failure")) {
                    string2 = string2 + " [" + condition + "]";
                }
                return GohanBeastActorPlacement.appendStatus(string + string2);
            }
        }
        finally {
            return GohanBeastActorPlacement.appendStatus(string);
        }
        {
        }
    }

    static {
        condition = "checking";
        cachedIndex = -1;
    }
}

