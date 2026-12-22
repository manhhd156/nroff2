/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.KKRSuperLeagueExact;
import patch.SuperLeagueBotSpecial;
import patch.SuperLeagueVariety;

public final class SuperLeagueActorRuntime {
    private static c_0 actor;
    private static int nextId;
    private static final int SPAWN_X = 434;
    private static final int SPAWN_Y = 264;

    private SuperLeagueActorRuntime() {
    }

    public static synchronized boolean spawn() {
        SuperLeagueActorRuntime.cleanup();
        try {
            if (am.U == null) {
                return false;
            }
            int n2 = SuperLeagueActorRuntime.requiredProfile();
            if (n2 < 1 || n2 > 99) {
                return false;
            }
            int n3 = n2 - 1;
            long l2 = SuperLeagueActorRuntime.requiredLongArray("HP", n3);
            long l3 = SuperLeagueActorRuntime.requiredLongArray("KI", n3);
            long l4 = SuperLeagueActorRuntime.requiredLongArray("ATK", n3);
            int n4 = SuperLeagueActorRuntime.requiredIntArray("ARMOR", n3);
            long l5 = SuperLeagueActorRuntime.requiredLongArray("POWER", n3);
            if (l2 <= 0L || l3 <= 0L || l4 <= 0L) {
                return false;
            }
            int n5 = SuperLeagueVariety.planet(n2);
            int n6 = KKRSuperLeagueExact.head();
            int n7 = KKRSuperLeagueExact.body();
            int n8 = KKRSuperLeagueExact.leg();
            c_0 c_02 = new c_0();
            SuperLeagueActorRuntime.wi(c_02, "y", SuperLeagueActorRuntime.allocateId());
            SuperLeagueActorRuntime.wi(c_02, "z", 0);
            SuperLeagueActorRuntime.wi(c_02, "C", -1);
            SuperLeagueActorRuntime.ws(c_02, "h", KKRSuperLeagueExact.opponentName());
            SuperLeagueActorRuntime.wi(c_02, "D", n5);
            SuperLeagueActorRuntime.wi(c_02, "aB", n6);
            c_02.L();
            SuperLeagueActorRuntime.wi(c_02, "aB", n6);
            SuperLeagueActorRuntime.wi(c_02, "aA", SuperLeagueActorRuntime.avatarForHead(n6));
            SuperLeagueActorRuntime.wi(c_02, "aD", n7);
            SuperLeagueActorRuntime.wi(c_02, "aC", n8);
            SuperLeagueActorRuntime.wi(c_02, "aE", -1);
            SuperLeagueActorRuntime.wi(c_02, "N", -2);
            SuperLeagueActorRuntime.wb(c_02, "e", 0);
            SuperLeagueActorRuntime.wi(c_02, "w", 1);
            SuperLeagueActorRuntime.wi(c_02, "H", 4);
            SuperLeagueActorRuntime.wi(c_02, "J", 0);
            SuperLeagueActorRuntime.wz(c_02, "f", true);
            SuperLeagueActorRuntime.wi(c_02, "bc", SuperLeagueActorRuntime.clampInt(l2));
            SuperLeagueActorRuntime.wi(c_02, "bd", SuperLeagueActorRuntime.clampInt(l3));
            SuperLeagueActorRuntime.wi(c_02, "bb", SuperLeagueActorRuntime.clampInt(l4));
            SuperLeagueActorRuntime.wi(c_02, "be", n5);
            SuperLeagueActorRuntime.wi(c_02, "bf", 0);
            SuperLeagueActorRuntime.wl(c_02, "d", l2);
            SuperLeagueActorRuntime.wl(c_02, "e", l3);
            SuperLeagueActorRuntime.wl(c_02, "f", l4);
            SuperLeagueActorRuntime.wl(c_02, "g", n4);
            SuperLeagueActorRuntime.wi(c_02, "I", 0);
            SuperLeagueActorRuntime.wl(c_02, "c", l2);
            SuperLeagueActorRuntime.wl(c_02, "b", l3);
            SuperLeagueActorRuntime.wi(c_02, "ab", 0);
            SuperLeagueActorRuntime.wl(c_02, "a", l5);
            SuperLeagueActorRuntime.wl(c_02, "i", l5);
            SuperLeagueActorRuntime.invokeVoid(c_02, "m");
            SuperLeagueActorRuntime.wl(c_02, "c", l2);
            SuperLeagueActorRuntime.wl(c_02, "d", l2);
            SuperLeagueActorRuntime.wl(c_02, "t", l2);
            SuperLeagueActorRuntime.wl(c_02, "b", l3);
            SuperLeagueActorRuntime.wl(c_02, "e", l3);
            SuperLeagueActorRuntime.wi(c_02, "bl", 100);
            SuperLeagueActorRuntime.wi(c_02, "B", SuperLeagueActorRuntime.clampInt(l4));
            SuperLeagueActorRuntime.wz(c_02, "k", true);
            SuperLeagueActorRuntime.wi(c_02, "x", -1);
            SuperLeagueActorRuntime.wi(c_02, "p", 434);
            SuperLeagueActorRuntime.wi(c_02, "q", 264);
            SuperLeagueActorRuntime.wi(c_02, "as", 264);
            SuperLeagueActorRuntime.wi(c_02, "g", 434);
            SuperLeagueActorRuntime.wi(c_02, "h", 264);
            am.U.b(c_02);
            actor = c_02;
            return true;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            SuperLeagueActorRuntime.cleanup();
            return false;
        }
    }

    public static synchronized c_0 find() {
        return actor;
    }

    public static synchronized boolean owns(c_0 c_02) {
        return c_02 != null && c_02 == actor;
    }

    public static synchronized int actorId() {
        return actor == null ? 0 : SuperLeagueActorRuntime.ri(actor, "y", 0);
    }

    public static synchronized boolean isActorId(int n2) {
        return actor != null && SuperLeagueActorRuntime.ri(actor, "y", Integer.MIN_VALUE) == n2;
    }

    public static synchronized void cleanup() {
        c_0 c_02 = actor;
        actor = null;
        if (c_02 == null) {
            return;
        }
        try {
            SuperLeagueBotSpecial.clear(c_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            SuperLeagueActorRuntime.wz(c_02, "k", false);
            SuperLeagueActorRuntime.wl(c_02, "c", 0L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (am.U != null) {
                am.U.a(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void syncKiHud(c_0 c_02) {
        long l2;
        long l3;
        if (c_02 == null) {
            return;
        }
        long l4 = Math.max(0L, SuperLeagueActorRuntime.rl(c_02, "b", 0L));
        long l5 = l3 = l4 >= (l2 = Math.max(1L, SuperLeagueActorRuntime.rl(c_02, "e", 1L))) ? 100L : l4 * 100L / l2;
        if (l3 < 0L) {
            l3 = 0L;
        }
        if (l3 > 100L) {
            l3 = 100L;
        }
        try {
            SuperLeagueActorRuntime.wi(c_02, "bl", (int)l3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int requiredProfile() throws Exception {
        Field field = KKRSuperLeagueExact.class.getDeclaredField("targetProfile");
        field.setAccessible(true);
        return field.getInt(null);
    }

    private static long requiredLongArray(String string, int n2) throws Exception {
        Object[] objectArray;
        Field field = KKRSuperLeagueExact.class.getDeclaredField(string);
        field.setAccessible(true);
        Object object = field.get(null);
        if (object instanceof long[]) {
            objectArray = (long[])object;
            if (n2 >= 0 && n2 < objectArray.length) {
                return objectArray[n2];
            }
        }
        if (object instanceof int[]) {
            objectArray = (int[])object;
            if (n2 >= 0 && n2 < objectArray.length) {
                return objectArray[n2];
            }
        }
        int n3 = n2;
        String string2 = string;
        throw new IllegalStateException(string2 + "[" + n3 + "]");
    }

    private static int requiredIntArray(String string, int n2) throws Exception {
        long l2 = SuperLeagueActorRuntime.requiredLongArray(string, n2);
        return SuperLeagueActorRuntime.clampInt(l2);
    }

    private static int clampInt(long l2) {
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (l2 < Integer.MIN_VALUE ? Integer.MIN_VALUE : (int)l2);
    }

    private static int allocateId() {
        int n2 = nextId;
        int n3 = 0;
        while (n3 < 100000) {
            if (n2 >= -1000000000) {
                n2 = -1500000000;
            }
            if (!SuperLeagueActorRuntime.idExists(n2)) {
                nextId = n2 - 1;
                return n2;
            }
            ++n3;
            --n2;
        }
        nextId = n2 - 1;
        return n2;
    }

    private static boolean idExists(int n2) {
        try {
            for (int i = 0; i < am.U.size(); ++i) {
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || SuperLeagueActorRuntime.ri(e2, "y", Integer.MIN_VALUE) != n2) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static int avatarForHead(int n2) {
        try {
            Class<?> clazz = Class.forName("a.a.a.e");
            Method method = clazz.getDeclaredMethod("Z", Integer.TYPE);
            method.setAccessible(true);
            Object object = method.invoke(null, n2);
            if (object instanceof Integer) {
                return (Integer)object;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n2;
    }

    private static Field tf(Object object, String string, Class clazz) throws Exception {
        for (Class<?> clazz2 = object.getClass(); clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            Field[] fieldArray = clazz2.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != clazz) continue;
                field.setAccessible(true);
                return field;
            }
        }
        String string2 = clazz.getName();
        String string3 = string;
        throw new NoSuchFieldException(string3 + ":" + string2);
    }

    private static long rl(Object object, String string, long l2) {
        try {
            return SuperLeagueActorRuntime.tf(object, string, Long.TYPE).getLong(object);
        }
        catch (Throwable throwable) {
            return l2;
        }
    }

    private static int ri(Object object, String string, int n2) {
        try {
            return SuperLeagueActorRuntime.tf(object, string, Integer.TYPE).getInt(object);
        }
        catch (Throwable throwable) {
            return n2;
        }
    }

    private static void wl(Object object, String string, long l2) throws Exception {
        SuperLeagueActorRuntime.tf(object, string, Long.TYPE).setLong(object, l2);
    }

    private static void wi(Object object, String string, int n2) throws Exception {
        SuperLeagueActorRuntime.tf(object, string, Integer.TYPE).setInt(object, n2);
    }

    private static void wb(Object object, String string, int n2) throws Exception {
        SuperLeagueActorRuntime.tf(object, string, Byte.TYPE).setByte(object, (byte)n2);
    }

    private static void wz(Object object, String string, boolean bl2) throws Exception {
        SuperLeagueActorRuntime.tf(object, string, Boolean.TYPE).setBoolean(object, bl2);
    }

    private static void ws(Object object, String string, String string2) throws Exception {
        SuperLeagueActorRuntime.tf(object, string, String.class).set(object, string2);
    }

    private static void invokeVoid(Object object, String string) throws Exception {
        Method[] methodArray = object.getClass().getDeclaredMethods();
        for (int i = 0; i < methodArray.length; ++i) {
            Method method = methodArray[i];
            if (!string.equals(method.getName()) || method.getParameterTypes().length != 0 || method.getReturnType() != Void.TYPE) continue;
            method.setAccessible(true);
            method.invoke(object, new Object[0]);
            return;
        }
        String string2 = string;
        throw new NoSuchMethodException(string2 + "()V");
    }

    static {
        nextId = -1500000000;
    }
}

