/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;

public final class StaminaBootstrap {
    private static Object active;
    private static boolean pending;

    private StaminaBootstrap() {
    }

    private static Field fld(Object object, String string) throws Exception {
        return object.getClass().getField(string);
    }

    private static int get(Object object, String string) throws Exception {
        return StaminaBootstrap.fld(object, string).getInt(object);
    }

    private static void put(Object object, String string, int n2) throws Exception {
        StaminaBootstrap.fld(object, string).setInt(object, n2);
    }

    private static void norm(Object object) throws Exception {
        int n2;
        int n3 = StaminaBootstrap.get(object, "yh");
        if (n3 <= 1) {
            n3 = 1200;
        }
        if (n3 > Short.MAX_VALUE) {
            n3 = Short.MAX_VALUE;
        }
        if ((n2 = StaminaBootstrap.get(object, "yg")) <= 1 || n2 > n3) {
            n2 = n3;
        }
        StaminaBootstrap.put(object, "yh", n3);
        StaminaBootstrap.put(object, "yg", n2);
    }

    private static void sync(Object object, Object object2) throws Exception {
        StaminaBootstrap.norm(object);
        if (object2 != null) {
            int n2 = StaminaBootstrap.get(object, "yh");
            int n3 = StaminaBootstrap.get(object, "yg");
            Field field = StaminaBootstrap.fld(object2, "j");
            field.setShort(object2, (short)n2);
            StaminaBootstrap.put(object2, "ab", n3);
        }
    }

    public static void onEnter(Object object) {
        if (object == null) {
            return;
        }
        active = object;
        pending = true;
        try {
            StaminaBootstrap.norm(object);
        }
        catch (Throwable throwable) {
            System.out.println("STAMINA init: " + throwable);
        }
    }

    public static void onImport(Object object) {
        StaminaBootstrap.onEnter(object);
    }

    public static void onNew(Object object) {
        if (object == null) {
            return;
        }
        active = object;
        pending = true;
        try {
            StaminaBootstrap.put(object, "yh", 1200);
            StaminaBootstrap.put(object, "yg", 1200);
        }
        catch (Throwable throwable) {
            System.out.println("STAMINA new: " + throwable);
        }
    }

    public static void afterLoaded(Object object, Object object2) {
        if (object == null) {
            return;
        }
        try {
            StaminaBootstrap.sync(object, object2);
        }
        catch (Throwable throwable) {
            System.out.println("STAMINA load: " + throwable);
        }
        if (object == active) {
            pending = false;
        }
    }

    public static void onNativeRefresh(Object object, Object object2) {
        if (!pending || object != active) {
            return;
        }
        try {
            StaminaBootstrap.sync(object, object2);
        }
        catch (Throwable throwable) {
            System.out.println("STAMINA sync: " + throwable);
        }
        pending = false;
    }
}

