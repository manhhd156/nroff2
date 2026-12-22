/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Vector;
import patch.MidAutumnLimit;
import patch.ServerGameClock;

public final class MidAutumnBuff {
    private static long lastTick = 0L;
    private static int lastMask = 0;

    private MidAutumnBuff() {
    }

    private static Field fld(Class clazz, String string, Class clazz2) throws Exception {
        Field[] fieldArray = clazz.getFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            if (!fieldArray[i].getName().equals(string) || fieldArray[i].getType() != clazz2) continue;
            return fieldArray[i];
        }
        throw new NoSuchFieldException(string);
    }

    private static int gi(Object object, String string) throws Exception {
        return MidAutumnBuff.fld(object.getClass(), string, Integer.TYPE).getInt(object);
    }

    private static long gl(Object object, String string) throws Exception {
        return MidAutumnBuff.fld(object.getClass(), string, Long.TYPE).getLong(object);
    }

    private static void si(Object object, String string, int n2) throws Exception {
        MidAutumnBuff.fld(object.getClass(), string, Integer.TYPE).setInt(object, n2);
    }

    private static void sl(Object object, String string, long l2) throws Exception {
        MidAutumnBuff.fld(object.getClass(), string, Long.TYPE).setLong(object, l2);
    }

    private static int[] gia(Object object, String string) throws Exception {
        return (int[])MidAutumnBuff.fld(object.getClass(), string, int[].class).get(object);
    }

    private static long[] gla(Object object, String string) throws Exception {
        return (long[])MidAutumnBuff.fld(object.getClass(), string, long[].class).get(object);
    }

    private static boolean cake(int n2) {
        return n2 == 1308 || n2 == 1306 || n2 == 1307 || n2 == 465 || n2 == 466 || n2 == 472 || n2 == 473 || n2 == 1313;
    }

    private static int duration(int n2) {
        if (n2 == 1308 || n2 == 1306 || n2 == 1307 || n2 == 1313) {
            return 1200000;
        }
        if (n2 == 465) {
            return 3600000;
        }
        if (n2 == 466) {
            return 5400000;
        }
        if (n2 == 472) {
            return 0x6DDD00;
        }
        if (n2 == 473) {
            return 9000000;
        }
        return 0;
    }

    private static int icon(int n2) {
        if (n2 == 1308) {
            return 11677;
        }
        if (n2 == 1306) {
            return 11675;
        }
        if (n2 == 1307) {
            return 11676;
        }
        if (n2 == 465) {
            return 4042;
        }
        if (n2 == 466) {
            return 4043;
        }
        if (n2 == 472) {
            return 4125;
        }
        if (n2 == 473) {
            return 4126;
        }
        if (n2 == 1313) {
            return 11715;
        }
        return 0;
    }

    private static int atk(int n2) {
        if (n2 == 1308) {
            return 15;
        }
        if (n2 == 1306) {
            return 5;
        }
        if (n2 == 1307) {
            return 10;
        }
        if (n2 == 465) {
            return 10;
        }
        if (n2 == 466) {
            return 15;
        }
        if (n2 == 472) {
            return 20;
        }
        if (n2 == 473) {
            return 25;
        }
        return 0;
    }

    private static int crit(int n2) {
        if (n2 == 1307) {
            return 10;
        }
        if (n2 == 465) {
            return 10;
        }
        if (n2 == 466) {
            return 15;
        }
        if (n2 == 472) {
            return 20;
        }
        if (n2 == 473) {
            return 25;
        }
        return 0;
    }

    private static int remain(Object object, int n2) {
        try {
            int[] nArray = MidAutumnBuff.gia(object, "cS");
            int[] nArray2 = MidAutumnBuff.gia(object, "cT");
            int[] nArray3 = MidAutumnBuff.gia(object, "cU");
            long[] lArray = MidAutumnBuff.gla(object, "p");
            long l2 = ServerGameClock.nowMillis();
            for (int i = 0; i < nArray.length; ++i) {
                if (nArray[i] != n2) continue;
                long l3 = lArray[i] + (long)nArray3[i] - l2;
                if (l3 <= 0L) {
                    nArray[i] = -1;
                    nArray2[i] = 0;
                    lArray[i] = 0L;
                    nArray3[i] = 0;
                    return 0;
                }
                long l4 = (l3 + 999L) / 1000L;
                return l4 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l4;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return 0;
    }

    public static boolean active(Object object, int n2) {
        return object != null && MidAutumnBuff.remain(object, n2) > 0;
    }

    private static boolean start(Object object, int n2) {
        try {
            int[] nArray = MidAutumnBuff.gia(object, "cS");
            int[] nArray2 = MidAutumnBuff.gia(object, "cT");
            int[] nArray3 = MidAutumnBuff.gia(object, "cU");
            long[] lArray = MidAutumnBuff.gla(object, "p");
            long l2 = ServerGameClock.nowMillis();
            int n3 = -1;
            int n4 = -1;
            for (int i = 0; i < nArray.length; ++i) {
                if (nArray[i] == n2) {
                    n3 = i;
                    break;
                }
                if (n4 >= 0 || nArray[i] >= 0 && lArray[i] + (long)nArray3[i] > l2) continue;
                n4 = i;
            }
            if (n3 < 0) {
                n3 = n4;
            }
            if (n3 < 0) {
                return false;
            }
            nArray[n3] = n2;
            nArray2[n3] = 0;
            lArray[n3] = l2;
            nArray3[n3] = MidAutumnBuff.duration(n2);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void invokeX(String string, Object object) {
        try {
            Class<?> clazz = Class.forName("a.a.x");
            Class<?> clazz2 = Class.forName("a.a.H");
            Method method = clazz.getMethod(string, clazz2);
            method.invoke(null, object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void save(Object object) {
        try {
            Class<?> clazz = Class.forName("a.a.x");
            Class<?> clazz2 = Class.forName("a.a.H");
            Method method = clazz.getMethod("b", clazz2, Boolean.TYPE);
            method.invoke(null, object, Boolean.FALSE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void toast(String string) {
        try {
            Class<?> clazz = Class.forName("a.a.E");
            Method method = clazz.getMethod("B", String.class);
            method.invoke(null, string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean use(Object object, Object object2) {
        try {
            if (object == null || object2 == null) {
                return false;
            }
            int n2 = MidAutumnBuff.gi(object2, "cG");
            if (!MidAutumnBuff.cake(n2)) {
                return false;
            }
            Object object3 = object;
            int n3 = n2;
            if (!MidAutumnLimit.canUse(object3, n3)) {
                MidAutumnBuff.toast("Ch\u1ec9 c\u00f3 th\u1ec3 d\u00f9ng t\u1ed1i \u0111a 2 b\u00e1nh Trung Thu c\u00f9ng l\u00fac.");
                return true;
            }
            if (!MidAutumnBuff.start(object3, n3)) {
                MidAutumnBuff.toast("Kh\u00f4ng c\u00f2n \u00f4 hi\u1ec7u \u1ee9ng tr\u1ed1ng");
                return true;
            }
            int n4 = MidAutumnBuff.gi(object2, "xh");
            if (n4 <= 1) {
                object2.getClass().getMethod("clear", new Class[0]).invoke(object2, new Object[0]);
            } else {
                MidAutumnBuff.si(object2, "xh", n4 - 1);
            }
            MidAutumnBuff.save(object);
            MidAutumnBuff.invokeX("p", object);
            MidAutumnLimit.syncHud(object);
            MidAutumnBuff.toast("\u0110\u00e3 d\u00f9ng b\u00e1nh Trung Thu");
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static Vector effectVector() {
        try {
            Class<?> clazz = Class.forName("a.c");
            Field[] fieldArray = clazz.getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                if (!fieldArray[i].getName().equals("a") || fieldArray[i].getType() != Vector.class) continue;
                return (Vector)fieldArray[i].get(null);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static Object effect(int n2) {
        try {
            Class<?> clazz = Class.forName("a.bE");
            Method[] methodArray = clazz.getMethods();
            for (int i = 0; i < methodArray.length; ++i) {
                if (!methodArray[i].getName().equals("a") || !Modifier.isStatic(methodArray[i].getModifiers()) || methodArray[i].getParameterTypes().length != 1 || methodArray[i].getParameterTypes()[0] != Integer.TYPE || methodArray[i].getReturnType() != clazz) continue;
                return methodArray[i].invoke(null, n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    public static void syncHud(Object object) {
        int[] nArray = new int[]{1308, 1306, 1307, 465, 466, 472, 473, 1313};
        Vector vector = MidAutumnBuff.effectVector();
        if (vector == null) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.bE");
            Constructor<?> constructor = clazz.getConstructor(Short.TYPE, Integer.TYPE);
            Method method = clazz.getMethod("c", Integer.TYPE, Boolean.TYPE);
            Field field = MidAutumnBuff.fld(clazz, "tj", Integer.TYPE);
            Field field2 = MidAutumnBuff.fld(clazz, "ti", Integer.TYPE);
            for (int i = 0; i < nArray.length; ++i) {
                int n2 = MidAutumnBuff.remain(object, nArray[i]);
                int n3 = MidAutumnBuff.icon(nArray[i]);
                Object object2 = MidAutumnBuff.effect(n3);
                if (n2 <= 0) {
                    if (object2 == null) continue;
                    vector.removeElement(object2);
                    continue;
                }
                if (object2 == null) {
                    vector.addElement(constructor.newInstance((short)n3, n2));
                    continue;
                }
                int n4 = field.getInt(object2) * 60 + field2.getInt(object2);
                if (Math.abs(n4 - n2) <= 2) continue;
                method.invoke(object2, n2, Boolean.FALSE);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int scale(int n2, int n3) {
        long l2 = (long)n2 * (100L + (long)n3) / 100L;
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (l2 < 1L) {
            return 1;
        }
        return (int)l2;
    }

    public static void applyStats(Object object) {
        try {
            int n2;
            if (object == null) {
                return;
            }
            int n3 = 0;
            int n4 = 0;
            int[] nArray = new int[]{1308, 1306, 1307, 465, 466, 472, 473};
            for (n2 = 0; n2 < nArray.length; ++n2) {
                if (!MidAutumnBuff.active(object, nArray[n2])) continue;
                n3 += MidAutumnBuff.atk(nArray[n2]);
                n4 += MidAutumnBuff.crit(nArray[n2]);
            }
            if (n3 > 0) {
                MidAutumnBuff.si(object, "vR", MidAutumnBuff.scale(MidAutumnBuff.gi(object, "vR"), n3));
            }
            if (n4 > 0) {
                n2 = MidAutumnBuff.gi(object, "xE") + n4;
                if (n2 > 100) {
                    n2 = 100;
                }
                MidAutumnBuff.si(object, "xE", n2);
            }
            if (MidAutumnBuff.active(object, 1313)) {
                MidAutumnBuff.si(object, "xH", MidAutumnBuff.scale(MidAutumnBuff.gi(object, "xH"), 20));
                MidAutumnBuff.si(object, "xI", MidAutumnBuff.scale(MidAutumnBuff.gi(object, "xI"), 20));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object currentH() {
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Method[] methodArray = clazz.getMethods();
            Object object = null;
            for (int i = 0; i < methodArray.length; ++i) {
                if (!methodArray[i].getName().equals("a") || !Modifier.isStatic(methodArray[i].getModifiers()) || methodArray[i].getParameterTypes().length != 0 || methodArray[i].getReturnType() != clazz) continue;
                object = methodArray[i].invoke(null, new Object[0]);
                break;
            }
            if (object == null) {
                return null;
            }
            Field[] fieldArray = clazz.getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                if (!fieldArray[i].getName().equals("b") || !fieldArray[i].getType().getName().equals("a.a.H")) continue;
                return fieldArray[i].get(object);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static int mask(Object object) {
        int[] nArray = new int[]{1308, 1306, 1307, 465, 466, 472, 473, 1313};
        int n2 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            if (!MidAutumnBuff.active(object, nArray[i])) continue;
            n2 |= 1 << i;
        }
        return n2;
    }

    public static void tick() {
        long l2 = ServerGameClock.nowMillis();
        if (l2 - lastTick < 500L) {
            return;
        }
        lastTick = l2;
        Object object = MidAutumnBuff.currentH();
        if (object == null) {
            return;
        }
        int n2 = MidAutumnBuff.mask(object);
        if (n2 != lastMask) {
            lastMask = n2;
            MidAutumnBuff.invokeX("p", object);
            MidAutumnLimit.syncHud(object);
        }
    }

    private static Object player() {
        try {
            Class<?> clazz = Class.forName("patch.KKRBridge");
            Method method = clazz.getMethod("playerChar", new Class[0]);
            return method.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void heal(Object object, long l2, long l3) {
        try {
            Object object2 = MidAutumnBuff.player();
            if (object2 != null) {
                long l4 = MidAutumnBuff.gl(object2, "c");
                long l5 = MidAutumnBuff.gl(object2, "d");
                long l6 = MidAutumnBuff.gl(object2, "b");
                long l7 = MidAutumnBuff.gl(object2, "e");
                if ((l4 += l2) > l5) {
                    l4 = l5;
                }
                if ((l6 += l3) > l7) {
                    l6 = l7;
                }
                MidAutumnBuff.sl(object2, "c", l4);
                MidAutumnBuff.sl(object2, "b", l6);
                MidAutumnBuff.si(object, "xF", l4 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l4);
                MidAutumnBuff.si(object, "xG", l6 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l6);
            } else {
                long l8 = (long)MidAutumnBuff.gi(object, "xF") + l2;
                long l9 = (long)MidAutumnBuff.gi(object, "xG") + l3;
                int n2 = MidAutumnBuff.gi(object, "xH");
                int n3 = MidAutumnBuff.gi(object, "xI");
                if (l8 > (long)n2) {
                    l8 = n2;
                }
                if (l9 > (long)n3) {
                    l9 = n3;
                }
                MidAutumnBuff.si(object, "xF", (int)l8);
                MidAutumnBuff.si(object, "xG", (int)l9);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void regen30s(Object object) {
        if (object == null || !MidAutumnBuff.active(object, 1308)) {
            return;
        }
        try {
            Object object2 = MidAutumnBuff.player();
            long l2 = object2 != null ? MidAutumnBuff.gl(object2, "d") : (long)MidAutumnBuff.gi(object, "xH");
            long l3 = object2 != null ? MidAutumnBuff.gl(object2, "e") : (long)MidAutumnBuff.gi(object, "xI");
            MidAutumnBuff.heal(object, l2 / 10L, l3 / 10L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void leech(Object object, long l2) {
        if (object == null || l2 <= 0L) {
            return;
        }
        int n2 = 0;
        if (MidAutumnBuff.active(object, 1306)) {
            n2 += 30;
        }
        if (MidAutumnBuff.active(object, 1307)) {
            n2 += 50;
        }
        if (n2 <= 0) {
            return;
        }
        long l3 = l2 * (long)n2 / 100L;
        MidAutumnBuff.heal(object, l3, l3);
    }
}

