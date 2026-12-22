/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public final class Store {
    private static Method readMethod;
    private static Method writeMethod;
    private static boolean resolved;

    private Store() {
    }

    private static boolean bossKey(String string) {
        if (string == null) {
            return false;
        }
        return string.startsWith("world_boss_runtime_v1") || string.startsWith("rabbit_world_boss_trio_v1") || string.startsWith("black_goku_chain_v2") || string.startsWith("black_goku_white_v2") || string.startsWith("frost_chain_v2") || string.startsWith("cooler_chain_v3") || string.startsWith("gold_cooler_v2") || string.startsWith("chill_chain_v2") || string.startsWith("cdrd_v1") || string.startsWith("tori_bot_roam_v2") || string.startsWith("ptcd_v2") || string.startsWith("goku_mui_world_boss_v1") || string.startsWith("goku_mui_animation_v3");
    }

    private static String compact(String string) {
        if (!(string != null && string.startsWith("whis_ladder_level_v1") || string != null && string.length() > 30 && Store.bossKey(string))) {
            return string;
        }
        int n2 = string.hashCode();
        int n3 = 324508639;
        for (int i = 0; i < string.length(); ++i) {
            n3 = n3 * 131 + string.charAt(i);
        }
        return "bp_" + Integer.toHexString(n2) + "_" + Integer.toHexString(n3);
    }

    private static synchronized void resolve() {
        if (resolved) {
            return;
        }
        resolved = true;
        try {
            Class<?> clazz = Class.forName("a.X");
            Method[] methodArray = clazz.getDeclaredMethods();
            for (int i = 0; i < methodArray.length; ++i) {
                Method method = methodArray[i];
                if (!"a".equals(method.getName()) || !Modifier.isStatic(method.getModifiers())) continue;
                Class<?>[] classArray = method.getParameterTypes();
                if (classArray.length == 1 && classArray[0] == String.class && method.getReturnType() == byte[].class) {
                    readMethod = method;
                    try {
                        method.setAccessible(true);
                    }
                    catch (Throwable throwable) {}
                    continue;
                }
                if (classArray.length != 2 || classArray[0] != String.class || classArray[1] != byte[].class || method.getReturnType() != Void.TYPE) continue;
                writeMethod = method;
                try {
                    method.setAccessible(true);
                    continue;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static byte[] rawRead(String string) {
        try {
            Store.resolve();
            if (readMethod == null) {
                return null;
            }
            Object object = readMethod.invoke(null, string);
            return object instanceof byte[] ? (byte[])object : null;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void rawWrite(String string, byte[] byArray) {
        try {
            Store.resolve();
            if (writeMethod != null) {
                writeMethod.invoke(null, string, byArray);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static byte[] read(String string) {
        Object object;
        Object object2;
        if (string != null && string.startsWith("whis_ladder_level_v1")) {
            object2 = Store.compact(string);
            object = Store.rawRead((String)object2);
            if (object != null) {
                return object;
            }
            object = Store.rawRead(string);
            if (object != null) {
                Store.rawWrite((String)object2, (byte[])object);
                return object;
            }
        }
        if ((object2 = Store.rawRead(string)) != null) {
            return object2;
        }
        object = Store.compact(string);
        if (object == null || ((String)object).equals(string)) {
            return null;
        }
        return Store.rawRead((String)object);
    }

    public static void write(String string, byte[] byArray) {
        String string2 = Store.compact(string);
        Store.rawWrite(string2, byArray);
    }
}

