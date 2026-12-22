/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public final class PcHotkeys {
    private static volatile int pendingSkill;
    private static volatile int pendingCommand;
    private static final boolean[] captured;
    private static Method skillUse;
    private static Field selectedSkill;
    private static boolean loggedError;
    private static final int[] EARRINGS_DESC;

    private PcHotkeys() {
    }

    private static boolean enabled() {
        return "true".equals(System.getProperty("ngocrong.pc.shortcuts"));
    }

    private static Class clazz(String string) throws ClassNotFoundException {
        return Class.forName(string, false, PcHotkeys.class.getClassLoader());
    }

    private static Field field(Class clazz, String string, String string2) throws Exception {
        Field[] fieldArray = clazz.getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            if (!fieldArray[i].getName().equals(string) || !fieldArray[i].getType().getName().equals(string2)) continue;
            fieldArray[i].setAccessible(true);
            return fieldArray[i];
        }
        throw new NoSuchFieldException(clazz.getName() + "." + string + ":" + string2);
    }

    private static Object staticField(String string, String string2, String string3) throws Exception {
        return PcHotkeys.field(PcHotkeys.clazz(string), string2, string3).get(null);
    }

    private static Object singleton(String string, String string2, String string3) throws Exception {
        Method[] methodArray = PcHotkeys.clazz(string).getDeclaredMethods();
        for (int i = 0; i < methodArray.length; ++i) {
            if (!methodArray[i].getName().equals(string2) || methodArray[i].getParameterTypes().length != 0 || !methodArray[i].getReturnType().getName().equals(string3) || !Modifier.isStatic(methodArray[i].getModifiers())) continue;
            methodArray[i].setAccessible(true);
            return methodArray[i].invoke(null, new Object[0]);
        }
        throw new NoSuchMethodException(string + "." + string2 + "():" + string3);
    }

    private static boolean inGameAndUnobstructed() {
        if (!PcHotkeys.enabled()) {
            return false;
        }
        try {
            if (!PcHotkeys.field(PcHotkeys.clazz("a.ai"), "ch", "boolean").getBoolean(null)) {
                return false;
            }
            Object object = PcHotkeys.staticField("a.ai", "a", "a.aG");
            if (object == null || !PcHotkeys.clazz("a.am").isInstance(object)) {
                return false;
            }
            Object object2 = PcHotkeys.singleton("a.bw", "a", "a.bw");
            if (object2 != null && PcHotkeys.field(PcHotkeys.clazz("a.bw"), "fO", "boolean").getBoolean(object2)) {
                return false;
            }
            Object object3 = PcHotkeys.staticField("a.ai", "a", "a.aa");
            if (object3 != null && PcHotkeys.field(PcHotkeys.clazz("a.aa"), "br", "boolean").getBoolean(object3)) {
                return false;
            }
            Object object4 = PcHotkeys.staticField("a.ai", "a", "a.ak");
            if (object4 != null) {
                return false;
            }
            Object object5 = PcHotkeys.staticField("a.ai", "a", "a.aD");
            return object5 == null || !PcHotkeys.field(PcHotkeys.clazz("a.aD"), "ew", "boolean").getBoolean(object5);
        }
        catch (Throwable throwable) {
            PcHotkeys.logOnce("shortcut check", throwable);
            return false;
        }
    }

    public static boolean keyPressed(int n2) {
        if (!PcHotkeys.inGameAndUnobstructed()) {
            return false;
        }
        try {
            if (Boolean.TRUE.equals(PcHotkeys.clazz("patch.GodWheel").getMethod("isActive", new Class[0]).invoke(null, new Object[0]))) {
                return false;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        int n3 = 0;
        if (n2 >= 49 && n2 <= 57) {
            pendingSkill = n2 - 48;
            n3 = 5;
        } else if (n2 == 9) {
            pendingCommand = 1;
            n3 = 1;
        } else if (n2 == 113 || n2 == 81) {
            pendingCommand = 2;
            n3 = 2;
        } else if (n2 == 114 || n2 == 82) {
            pendingCommand = 3;
            n3 = 3;
        } else if (n2 == 32) {
            pendingCommand = 4;
            n3 = 4;
        } else if (n2 == 107 || n2 == 75) {
            pendingCommand = 5;
            n3 = 7;
        } else if (n2 == 98 || n2 == 66) {
            pendingCommand = 6;
            n3 = 8;
        } else if (n2 == 99 || n2 == 67) {
            pendingCommand = 7;
            n3 = 9;
        } else if (n2 == 119 || n2 == 87) {
            pendingCommand = 8;
            n3 = 10;
        } else if (n2 == 100 || n2 == 68) {
            pendingCommand = 9;
            n3 = 11;
        } else if (n2 >= 97 && n2 <= 122 || n2 >= 65 && n2 <= 90 || n2 == 48) {
            n3 = 6;
        }
        if (n3 != 0) {
            PcHotkeys.captured[n2] = true;
            return true;
        }
        return false;
    }

    public static boolean keyReleased(int n2) {
        if (!PcHotkeys.enabled()) {
            return false;
        }
        if (n2 >= 0 && n2 < captured.length && captured[n2]) {
            PcHotkeys.captured[n2] = false;
            return true;
        }
        return false;
    }

    public static void tick() {
        if (!PcHotkeys.enabled()) {
            return;
        }
        int n2 = pendingSkill;
        int n3 = pendingCommand;
        if (n2 == 0 && n3 == 0) {
            return;
        }
        pendingSkill = 0;
        pendingCommand = 0;
        if (!PcHotkeys.inGameAndUnobstructed()) {
            return;
        }
        try {
            Object object = PcHotkeys.staticField("a.ai", "a", "a.aG");
            if (n2 > 0) {
                PcHotkeys.useSkill(object, n2);
            }
            if (n3 == 1) {
                PcHotkeys.nextTarget();
            } else if (n3 == 2) {
                Object object2 = PcHotkeys.staticField("a.ai", "a", "a.aa");
                if (object2 != null) {
                    object2.getClass().getMethod("bo", new Class[0]).invoke(object2, new Object[0]);
                    object2.getClass().getMethod("bq", new Class[0]).invoke(object2, new Object[0]);
                }
            } else if (n3 == 3) {
                Object object3 = PcHotkeys.singleton("a.bw", "a", "a.bw");
                object3.getClass().getMethod("w", String.class).invoke(object3, "");
            } else if (n3 == 4) {
                Method method = object.getClass().getDeclaredMethod("cT", new Class[0]);
                method.setAccessible(true);
                method.invoke(object, new Object[0]);
            } else if (n3 == 5) {
                PcHotkeys.clazz("patch.OfflineZone").getMethod("fill", new Class[0]).invoke(null, new Object[0]);
            } else if (n3 == 6) {
                PcHotkeys.useHighestEarring();
            } else if (n3 == 7) {
                PcHotkeys.useInventoryItem(521, "Kh\u00f4ng c\u00f3 v\u1eadt ph\u1ea9m T\u1ef1 \u0111\u1ed9ng luy\u1ec7n t\u1eadp trong h\u00e0nh trang.");
            } else if (n3 == 8) {
                PcHotkeys.clazz("patch.BN").getMethod("show", new Class[0]).invoke(null, new Object[0]);
            } else if (n3 == 9) {
                PcHotkeys.clazz("a.a.f").getMethod("fr", new Class[0]).invoke(null, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            PcHotkeys.logOnce("shortcut action", throwable);
        }
    }

    private static void useSkill(Object object, int n2) throws Exception {
        Object object2;
        Class clazz = PcHotkeys.clazz("a.aK");
        Object[] objectArray = (Object[])PcHotkeys.staticField("a.am", "c", "[La.aK;");
        if (objectArray == null || n2 <= 0 || n2 > objectArray.length) {
            return;
        }
        Object object3 = objectArray[n2 - 1];
        if (object3 == null) {
            return;
        }
        if (skillUse == null) {
            skillUse = object.getClass().getDeclaredMethod("a", clazz, Boolean.TYPE);
            skillUse.setAccessible(true);
            selectedSkill = PcHotkeys.field(object.getClass(), "b", "a.aK");
        }
        if ((object2 = selectedSkill.get(object)) != object3) {
            skillUse.invoke(object, object3, Boolean.TRUE);
            if (selectedSkill.get(object) != object3) {
                return;
            }
        }
        skillUse.invoke(object, object3, Boolean.TRUE);
    }

    private static void nextTarget() throws Exception {
        Object object = PcHotkeys.singleton("a.c", "a", "a.c");
        if (object != null) {
            Method method = object.getClass().getMethod("V", new Class[0]);
            method.invoke(object, new Object[0]);
        }
    }

    private static Object bag() throws Exception {
        Object object = PcHotkeys.singleton("a.a.r", "a", "a.a.r");
        if (object == null) {
            return null;
        }
        Object object2 = PcHotkeys.field(PcHotkeys.clazz("a.a.r"), "b", "a.a.H").get(object);
        return object2 == null ? null : PcHotkeys.field(PcHotkeys.clazz("a.a.H"), "e", "[La.a.w;").get(object2);
    }

    private static int findItem(Object object, int n2) throws Exception {
        if (!(object instanceof Object[])) {
            return -1;
        }
        Object[] objectArray = (Object[])object;
        for (int i = 0; i < objectArray.length; ++i) {
            Method method;
            Object object2 = objectArray[i];
            if (object2 == null || (Integer)PcHotkeys.field(PcHotkeys.clazz("a.a.w"), "cG", "int").get(object2) != n2 || PcHotkeys.field(PcHotkeys.clazz("a.a.w"), "xh", "int").getInt(object2) <= 0 || Boolean.TRUE.equals((method = PcHotkeys.clazz("a.a.w").getMethod("av", new Class[0])).invoke(object2, new Object[0]))) continue;
            return i;
        }
        return -1;
    }

    private static void useHighestEarring() throws Exception {
        Object object = PcHotkeys.bag();
        for (int i = 0; i < EARRINGS_DESC.length; ++i) {
            int n2 = PcHotkeys.findItem(object, EARRINGS_DESC[i]);
            if (n2 < 0) continue;
            PcHotkeys.triggerNativeBagUse(n2, EARRINGS_DESC[i]);
            return;
        }
        PcHotkeys.message("Kh\u00f4ng c\u00f3 b\u00f4ng tai trong h\u00e0nh trang.");
    }

    private static void useInventoryItem(int n2, String string) throws Exception {
        int n3 = PcHotkeys.findItem(PcHotkeys.bag(), n2);
        if (n3 < 0) {
            PcHotkeys.message(string);
            return;
        }
        PcHotkeys.triggerNativeBagUse(n3, n2);
    }

    private static void triggerNativeBagUse(int n2, int n3) throws Exception {
        byte[] byArray = n2 >= 0 && n2 < 128 ? new byte[]{0, 1, (byte)n2} : new byte[]{0, 1, -1, (byte)(n3 >> 8), (byte)n3};
        PcHotkeys.clazz("a.a.x").getMethod("p", byte[].class).invoke(null, new Object[]{byArray});
    }

    private static void message(String string) {
        try {
            PcHotkeys.clazz("a.a.E").getMethod("B", String.class).invoke(null, string);
        }
        catch (Throwable throwable) {
            System.err.println("[PC SHORTCUTS] " + string);
        }
    }

    private static void logOnce(String string, Throwable throwable) {
        if (!loggedError) {
            loggedError = true;
            System.err.println("[PC SHORTCUTS] " + string + " unavailable; native inputs preserved: " + throwable);
        }
    }

    static {
        captured = new boolean[128];
        EARRINGS_DESC = new int[]{1819, 921, 454};
    }
}

