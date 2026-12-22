/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;

public final class TierCupNativeSaiyanTransform {
    private static final int[] APE_HEAD = new int[]{192, 195, 196, 199, 197, 200, 198};
    private static final Map<Object, State> ACTIVE = new IdentityHashMap<Object, State>();

    private TierCupNativeSaiyanTransform() {
    }

    public static synchronized void begin(Object object, int n2, long l2) {
        if (object == null || ACTIVE.containsKey(object)) {
            return;
        }
        if (n2 < 1) {
            n2 = 1;
        }
        if (n2 > 7) {
            n2 = 7;
        }
        try {
            State state = new State();
            state.actor = object;
            state.level = n2;
            state.phase = 0;
            state.until = l2 + 2000L;
            TierCupNativeSaiyanTransform.setBool(object, "aa", true);
            TierCupNativeSaiyanTransform.setByte(object, "n", (byte)0);
            ACTIVE.put(object, state);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean blocksCombat(Object object, long l2) {
        State state = ACTIVE.get(object);
        return state != null && state.phase == 0 && l2 < state.until;
    }

    public static synchronized boolean isActive(Object object) {
        return object != null && ACTIVE.containsKey(object);
    }

    public static synchronized boolean isApe(Object object) {
        State state = ACTIVE.get(object);
        return state != null && state.phase == 1;
    }

    public static synchronized void tick(long l2) {
        Iterator<Map.Entry<Object, State>> iterator = ACTIVE.entrySet().iterator();
        while (iterator.hasNext()) {
            State state = iterator.next().getValue();
            try {
                if (state == null || state.actor == null) {
                    iterator.remove();
                    continue;
                }
                if (l2 < state.until) {
                    if (state.phase != 1) continue;
                    TierCupNativeSaiyanTransform.setByte(state.actor, "n", (byte)1);
                    TierCupNativeSaiyanTransform.setBool(state.actor, "aa", false);
                    continue;
                }
                if (state.phase == 0) {
                    state.head = TierCupNativeSaiyanTransform.getInt(state.actor, "aB", -1);
                    state.body = TierCupNativeSaiyanTransform.getInt(state.actor, "aD", -1);
                    state.leg = TierCupNativeSaiyanTransform.getInt(state.actor, "aC", -1);
                    TierCupNativeSaiyanTransform.setInt(state.actor, "aB", APE_HEAD[state.level - 1]);
                    TierCupNativeSaiyanTransform.setInt(state.actor, "aD", 193);
                    TierCupNativeSaiyanTransform.setInt(state.actor, "aC", 194);
                    TierCupNativeSaiyanTransform.setBool(state.actor, "aa", false);
                    TierCupNativeSaiyanTransform.setByte(state.actor, "n", (byte)1);
                    state.phase = 1;
                    state.until = l2 + (long)(state.level + 5) * 10000L;
                    continue;
                }
                TierCupNativeSaiyanTransform.restore(state);
                iterator.remove();
            }
            catch (Throwable throwable) {
                try {
                    TierCupNativeSaiyanTransform.restore(state);
                }
                catch (Throwable throwable2) {
                    // empty catch block
                }
                iterator.remove();
            }
        }
    }

    public static synchronized void cancel(Object object) {
        State state = ACTIVE.remove(object);
        if (state != null) {
            try {
                TierCupNativeSaiyanTransform.restore(state);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void restore(State state) throws Exception {
        if (state == null || state.actor == null) {
            return;
        }
        if (state.head >= 0) {
            TierCupNativeSaiyanTransform.setInt(state.actor, "aB", state.head);
        }
        if (state.body >= 0) {
            TierCupNativeSaiyanTransform.setInt(state.actor, "aD", state.body);
        }
        if (state.leg >= 0) {
            TierCupNativeSaiyanTransform.setInt(state.actor, "aC", state.leg);
        }
        TierCupNativeSaiyanTransform.setByte(state.actor, "n", (byte)0);
        TierCupNativeSaiyanTransform.setBool(state.actor, "aa", false);
    }

    private static int getInt(Object object, String string, int n2) throws Exception {
        Field field = TierCupNativeSaiyanTransform.field(object.getClass(), string, Integer.TYPE);
        return field == null ? n2 : field.getInt(object);
    }

    private static void setInt(Object object, String string, int n2) throws Exception {
        Field field = TierCupNativeSaiyanTransform.field(object.getClass(), string, Integer.TYPE);
        if (field != null) {
            field.setInt(object, n2);
        }
    }

    private static void setBool(Object object, String string, boolean bl2) throws Exception {
        Field field = TierCupNativeSaiyanTransform.field(object.getClass(), string, Boolean.TYPE);
        if (field != null) {
            field.setBoolean(object, bl2);
        }
    }

    private static void setByte(Object object, String string, byte by2) throws Exception {
        Field field = TierCupNativeSaiyanTransform.field(object.getClass(), string, Byte.TYPE);
        if (field != null) {
            field.setByte(object, by2);
        }
    }

    private static Field field(Class<?> clazz, String string, Class<?> clazz2) {
        for (Class<?> clazz3 = clazz; clazz3 != null; clazz3 = clazz3.getSuperclass()) {
            Field[] fieldArray = clazz3.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!field.getName().equals(string) || field.getType() != clazz2) continue;
                try {
                    field.setAccessible(true);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                return field;
            }
        }
        return null;
    }

    private static final class State {
        Object actor;
        int level;
        int phase;
        int head = -1;
        int body = -1;
        int leg = -1;
        long until;

        private State() {
        }
    }
}

