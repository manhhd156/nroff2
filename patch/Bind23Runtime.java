/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.IdentityHashMap;

public final class Bind23Runtime {
    private static final int BIND_VISUAL = 32;
    private static final long DEFAULT_MS = 5000L;
    private static final IdentityHashMap<Object, Session> BY_CASTER = new IdentityHashMap();
    private static Method localPlayerMethod;
    private static boolean localPlayerResolved;
    private static Field keyF;
    private static Field keyD;
    private static boolean keyFieldsResolved;

    private Bind23Runtime() {
    }

    public static synchronized void captureNativePlayerCast() {
        try {
            Object object = Bind23Runtime.localPlayer();
            if (object == null || !Bind23Runtime.getBool(object, "ac", false)) {
                return;
            }
            Object object2 = Bind23Runtime.getObject(object, "a", "a.aK");
            if (object2 == null) {
                return;
            }
            Object object3 = Bind23Runtime.getObject(object2, "a", "a.W");
            if (object3 == null || Bind23Runtime.getNumber(object3, "K", -1) != 23) {
                return;
            }
            Object object4 = Bind23Runtime.getObject(object, "d", "a.c");
            if (object4 == null) {
                object4 = Bind23Runtime.getObject(object, "c", "a.m");
            }
            if (object4 == null || Bind23Runtime.getInt(object4, "bi", 0) != 32) {
                return;
            }
            int n2 = Bind23Runtime.getInt(object2, "og", 1);
            long l2 = n2 > 0 ? (long)n2 * 5000L : 5000L;
            Bind23Runtime.begin(object, object4, Bind23Runtime.now() + l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void trackFixed(Object object, Object object2, int n2) {
        if (object == null || object2 == null) {
            return;
        }
        long l2 = n2 > 0 ? (long)n2 : 5000L;
        Bind23Runtime.begin(object, object2, Bind23Runtime.now() + l2);
    }

    public static synchronized void trackSpecial(Object object, Object object2, int n2, int n3, long l2) {
        if (n2 != 23 || object == null || object2 == null) {
            return;
        }
        long l3 = (long)(n3 > 0 ? n3 : 1) * 5000L;
        long l4 = l2 > 0L ? l2 : Bind23Runtime.now();
        Bind23Runtime.begin(object, object2, l4 + l3);
    }

    private static void begin(Object object, Object object2, long l2) {
        Session session;
        long l3 = Bind23Runtime.now();
        Bind23Runtime.tickInternal(l3);
        Session session2 = BY_CASTER.get(object2);
        if (session2 != null) {
            Bind23Runtime.finish(session2);
        }
        if ((session = BY_CASTER.get(object)) != null) {
            Bind23Runtime.finish(session);
        }
        Bind23Runtime.clearActorChannel(object2);
        Bind23Runtime.setInt(object2, "bi", 32);
        Session session3 = new Session(object, object2, Math.max(l2, l3 + 1L));
        BY_CASTER.put(object, session3);
        Bind23Runtime.enforce(session3);
    }

    public static synchronized void tick(long l2) {
        Bind23Runtime.tickInternal(l2 > 0L ? l2 : Bind23Runtime.now());
    }

    private static void tickInternal(long l2) {
        if (BY_CASTER.isEmpty()) {
            return;
        }
        Session[] sessionArray = BY_CASTER.values().toArray(new Session[BY_CASTER.size()]);
        for (int i = 0; i < sessionArray.length; ++i) {
            Session session = sessionArray[i];
            if (session == null || BY_CASTER.get(session.caster) != session) continue;
            if (l2 >= session.until || !Bind23Runtime.alive(session.caster) || !Bind23Runtime.alive(session.target)) {
                Bind23Runtime.finish(session);
                continue;
            }
            Bind23Runtime.enforce(session);
        }
    }

    private static void enforce(Session session) {
        if (session == null) {
            return;
        }
        Bind23Runtime.setInt(session.target, "bi", 32);
        Bind23Runtime.setBool(session.caster, "ac", true);
        if (Bind23Runtime.isClass(session.target, "a.c")) {
            Bind23Runtime.setObject(session.caster, "d", "a.c", session.target);
        } else if (Bind23Runtime.isClass(session.target, "a.m")) {
            Bind23Runtime.setObject(session.caster, "c", "a.m", session.target);
        }
    }

    private static void finish(Session session) {
        if (session == null) {
            return;
        }
        if (BY_CASTER.get(session.caster) == session) {
            BY_CASTER.remove(session.caster);
        }
        Object object = Bind23Runtime.getObject(session.caster, "d", "a.c");
        Object object2 = Bind23Runtime.getObject(session.caster, "c", "a.m");
        if (object == session.target || object2 == session.target) {
            Bind23Runtime.setBool(session.caster, "ac", false);
            if (object == session.target) {
                Bind23Runtime.setObject(session.caster, "d", "a.c", null);
            }
            if (object2 == session.target) {
                Bind23Runtime.setObject(session.caster, "c", "a.m", null);
            }
        }
        if (!Bind23Runtime.hasActiveTarget(session.target, Bind23Runtime.now())) {
            Bind23Runtime.setInt(session.target, "bi", 0);
        }
    }

    private static boolean hasActiveTarget(Object object, long l2) {
        if (object == null) {
            return false;
        }
        for (Session session : BY_CASTER.values()) {
            if (session == null || session.target != object || l2 >= session.until || !Bind23Runtime.alive(session.caster)) continue;
            return true;
        }
        return false;
    }

    public static synchronized void forceTargetRelease(Object object) {
        if (object == null) {
            return;
        }
        long l2 = Bind23Runtime.now();
        Bind23Runtime.tickInternal(l2);
        if (Bind23Runtime.hasActiveTarget(object, l2)) {
            Bind23Runtime.setInt(object, "bi", 32);
        } else {
            Bind23Runtime.setInt(object, "bi", 0);
        }
    }

    public static synchronized void onControlExpire(Object object, int n2) {
        if (n2 != 23) {
            return;
        }
        Bind23Runtime.forceTargetRelease(object);
    }

    public static synchronized void clearActor(Object object) {
        if (object == null || BY_CASTER.isEmpty()) {
            return;
        }
        Session[] sessionArray = BY_CASTER.values().toArray(new Session[BY_CASTER.size()]);
        for (int i = 0; i < sessionArray.length; ++i) {
            Session session = sessionArray[i];
            if (session == null || session.caster != object && session.target != object) continue;
            Bind23Runtime.finish(session);
        }
        Bind23Runtime.setInt(object, "bi", 0);
    }

    public static synchronized boolean blocksCaster(Object object, long l2) {
        long l3 = l2 > 0L ? l2 : Bind23Runtime.now();
        Bind23Runtime.tickInternal(l3);
        Session session = BY_CASTER.get(object);
        if (session == null || l3 >= session.until) {
            return false;
        }
        Bind23Runtime.enforce(session);
        return true;
    }

    public static synchronized void suppressLocalInputs() {
        try {
            Object object = Bind23Runtime.localPlayer();
            if (object == null || !Bind23Runtime.blocksCaster(object, Bind23Runtime.now())) {
                return;
            }
            Bind23Runtime.resolveKeyFields();
            Bind23Runtime.clearKeys(keyF);
            Bind23Runtime.clearKeys(keyD);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void clearKeys(Field field) {
        if (field == null) {
            return;
        }
        try {
            boolean[] blArray = (boolean[])field.get(null);
            if (blArray == null) {
                return;
            }
            int[] nArray = new int[]{1, 2, 3, 4, 5, 6};
            for (int i = 0; i < nArray.length; ++i) {
                if (nArray[i] >= blArray.length) continue;
                blArray[nArray[i]] = false;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void resolveKeyFields() {
        if (keyFieldsResolved) {
            return;
        }
        keyFieldsResolved = true;
        try {
            Class<?> clazz = Class.forName("a.ai");
            keyF = Bind23Runtime.field(clazz, "f", boolean[].class, null);
            keyD = Bind23Runtime.field(clazz, "d", boolean[].class, null);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object localPlayer() {
        try {
            if (!localPlayerResolved) {
                localPlayerResolved = true;
                Class<?> clazz = Class.forName("a.c");
                Method[] methodArray = clazz.getDeclaredMethods();
                for (int i = 0; i < methodArray.length; ++i) {
                    Method method = methodArray[i];
                    if (!"a".equals(method.getName()) || !Modifier.isStatic(method.getModifiers()) || method.getParameterTypes().length != 0 || method.getReturnType() != clazz) continue;
                    method.setAccessible(true);
                    localPlayerMethod = method;
                    break;
                }
            }
            return localPlayerMethod == null ? null : localPlayerMethod.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean alive(Object object) {
        if (object == null) {
            return false;
        }
        try {
            if (Bind23Runtime.isClass(object, "a.c")) {
                return Bind23Runtime.getLong(object, "c", 1L) > 0L;
            }
            if (Bind23Runtime.isClass(object, "a.m")) {
                return Bind23Runtime.getLong(object, "B", 1L) > 0L;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    private static void clearActorChannel(Object object) {
        if (object == null || !Bind23Runtime.isClass(object, "a.c")) {
            return;
        }
        Bind23Runtime.setBool(object, "ac", false);
        Bind23Runtime.setObject(object, "d", "a.c", null);
        Bind23Runtime.setObject(object, "c", "a.m", null);
    }

    private static boolean isClass(Object object, String string) {
        return object != null && string.equals(object.getClass().getName());
    }

    private static Field field(Class<?> clazz, String string, Class<?> clazz2, String string2) {
        try {
            Field[] fieldArray = clazz.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName())) continue;
                Class<?> clazz3 = field.getType();
                if (clazz2 != null && clazz3 != clazz2 || string2 != null && !string2.equals(clazz3.getName())) continue;
                field.setAccessible(true);
                return field;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static Object getObject(Object object, String string, String string2) {
        if (object == null) {
            return null;
        }
        try {
            Field field = Bind23Runtime.field(object.getClass(), string, null, string2);
            return field == null ? null : field.get(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void setObject(Object object, String string, String string2, Object object2) {
        if (object == null) {
            return;
        }
        try {
            Field field = Bind23Runtime.field(object.getClass(), string, null, string2);
            if (field != null) {
                field.set(object, object2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean getBool(Object object, String string, boolean bl2) {
        if (object == null) {
            return bl2;
        }
        try {
            Field field = Bind23Runtime.field(object.getClass(), string, Boolean.TYPE, null);
            return field == null ? bl2 : field.getBoolean(object);
        }
        catch (Throwable throwable) {
            return bl2;
        }
    }

    private static void setBool(Object object, String string, boolean bl2) {
        if (object == null) {
            return;
        }
        try {
            Field field = Bind23Runtime.field(object.getClass(), string, Boolean.TYPE, null);
            if (field != null) {
                field.setBoolean(object, bl2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int getInt(Object object, String string, int n2) {
        if (object == null) {
            return n2;
        }
        try {
            Field field = Bind23Runtime.field(object.getClass(), string, Integer.TYPE, null);
            return field == null ? n2 : field.getInt(object);
        }
        catch (Throwable throwable) {
            return n2;
        }
    }

    private static int getNumber(Object object, String string, int n2) {
        if (object == null) {
            return n2;
        }
        try {
            Field[] fieldArray = object.getClass().getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Class<?> clazz;
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || (clazz = field.getType()) != Byte.TYPE && clazz != Short.TYPE && clazz != Integer.TYPE) continue;
                field.setAccessible(true);
                if (clazz == Byte.TYPE) {
                    return field.getByte(object);
                }
                if (clazz == Short.TYPE) {
                    return field.getShort(object);
                }
                return field.getInt(object);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n2;
    }

    private static long getLong(Object object, String string, long l2) {
        if (object == null) {
            return l2;
        }
        try {
            Field field = Bind23Runtime.field(object.getClass(), string, Long.TYPE, null);
            return field == null ? l2 : field.getLong(object);
        }
        catch (Throwable throwable) {
            return l2;
        }
    }

    private static void setInt(Object object, String string, int n2) {
        if (object == null) {
            return;
        }
        try {
            Field field = Bind23Runtime.field(object.getClass(), string, Integer.TYPE, null);
            if (field != null) {
                field.setInt(object, n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long now() {
        return System.currentTimeMillis();
    }

    private static final class Session {
        final Object caster;
        final Object target;
        long until;

        Session(Object object, Object object2, long l2) {
            this.caster = object;
            this.target = object2;
            this.until = l2;
        }
    }
}

