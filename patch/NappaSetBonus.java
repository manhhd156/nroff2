/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.l;
import a.a.x;
import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class NappaSetBonus {
    public static final int SET_NAPPA = 135;
    public static final int OLD_EFFECT = 138;
    public static final int EFFECT_2 = 263;
    public static final int EFFECT_4 = 264;
    public static final int EFFECT_5 = 265;

    private NappaSetBonus() {
    }

    private static Field fld(Object object, String string) throws Exception {
        Field field = object.getClass().getField(string);
        field.setAccessible(true);
        return field;
    }

    private static boolean hasOption(Object object, int n2) {
        if (object == null) {
            return false;
        }
        try {
            int[] nArray = (int[])NappaSetBonus.fld(object, "cE").get(object);
            int n3 = NappaSetBonus.fld(object, "xk").getInt(object);
            if (nArray == null) {
                return false;
            }
            if (n3 < 0) {
                n3 = 0;
            }
            if (n3 > nArray.length) {
                n3 = nArray.length;
            }
            for (int i = 0; i < n3; ++i) {
                if (nArray[i] != n2) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static void removeOption(Object object, int n2) {
        if (object == null) {
            return;
        }
        try {
            Field field = NappaSetBonus.fld(object, "xk");
            int[] nArray = (int[])NappaSetBonus.fld(object, "cE").get(object);
            int[] nArray2 = (int[])NappaSetBonus.fld(object, "cF").get(object);
            if (nArray == null || nArray2 == null) {
                return;
            }
            int n3 = field.getInt(object);
            if (n3 < 0) {
                n3 = 0;
            }
            if (n3 > nArray.length) {
                n3 = nArray.length;
            }
            int n4 = 0;
            while (n4 < n3) {
                if (nArray[n4] == n2) {
                    for (int i = n4; i < n3 - 1; ++i) {
                        nArray[i] = nArray[i + 1];
                        nArray2[i] = nArray2[i + 1];
                    }
                    nArray[n3 - 1] = -1;
                    nArray2[n3 - 1] = 0;
                    field.setInt(object, --n3);
                    continue;
                }
                ++n4;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensureOne(Object object, int n2) {
        if (object == null || NappaSetBonus.hasOption(object, n2)) {
            return;
        }
        try {
            Method method = object.getClass().getMethod("v", Integer.TYPE, Integer.TYPE);
            method.invoke(object, n2, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensureNappaOptions(Object object) {
        if (object == null || !NappaSetBonus.hasOption(object, 135)) {
            return;
        }
        NappaSetBonus.removeOption(object, 138);
        NappaSetBonus.ensureOne(object, 263);
        NappaSetBonus.ensureOne(object, 264);
        NappaSetBonus.ensureOne(object, 265);
    }

    private static void invokeStaticItemMethod(String string, String string2, Object object) {
        if (object == null) {
            return;
        }
        try {
            Class<?> clazz = Class.forName(string);
            Method method = clazz.getMethod(string2, object.getClass());
            method.invoke(null, object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void ensureItemOptions(Object object) {
        NappaSetBonus.invokeStaticItemMethod("patch.TenshinAvatar", "ensureOptions", object);
        NappaSetBonus.ensureNappaOptions(object);
    }

    public static void ensureActivationOptions(Object object) {
        NappaSetBonus.invokeStaticItemMethod("a.a.w", "ensureNailOptions", object);
        NappaSetBonus.ensureNappaOptions(object);
    }

    public static void refreshOptions(Object object) {
        if (object == null) {
            return;
        }
        try {
            Method method = object.getClass().getMethod("zzOriginalFU", new Class[0]);
            method.invoke(object, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        NappaSetBonus.ensureNappaOptions(object);
    }

    private static int countSet(Object object) {
        if (object == null) {
            return 0;
        }
        try {
            Object[] objectArray = (Object[])object;
            int n2 = objectArray.length < 5 ? objectArray.length : 5;
            int n3 = 0;
            for (int i = 0; i < n2; ++i) {
                if (!NappaSetBonus.hasOption(objectArray[i], 135)) continue;
                ++n3;
            }
            return n3;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static int equipmentCount(Object object, String string) {
        if (object == null) {
            return 0;
        }
        try {
            return NappaSetBonus.countSet(NappaSetBonus.fld(object, string).get(object));
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static long clampHp(long l2) {
        if (l2 < 1L) {
            return 1L;
        }
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return l2;
    }

    private static int reflectionForCount(int n2) {
        if (n2 >= 5) {
            return 80;
        }
        if (n2 >= 4) {
            return 50;
        }
        if (n2 >= 2) {
            return 20;
        }
        return 0;
    }

    private static void addReflection(Object object, int n2) {
        if (object == null || n2 <= 0) {
            return;
        }
        try {
            Field field = NappaSetBonus.fld(object, "xP");
            long l2 = (long)field.getInt(object) + (long)n2;
            field.setInt(object, l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void callOriginalPlayerHp(Object object) {
        if (object == null) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.a.w");
            Method method = clazz.getMethod("applyNappaHp", object.getClass());
            method.invoke(null, object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void applyNappaHp(Object object) {
        if (object == null) {
            return;
        }
        int n2 = NappaSetBonus.equipmentCount(object, "d");
        NappaSetBonus.callOriginalPlayerHp(object);
        try {
            Field field = NappaSetBonus.fld(object, "xH");
            long l2 = field.getInt(object);
            if (n2 >= 5) {
                l2 = NappaSetBonus.clampHp(l2 * 3L / 2L);
            } else if (n2 >= 4) {
                l2 = NappaSetBonus.clampHp(l2 * 2L);
            } else if (n2 >= 2) {
                l2 = NappaSetBonus.clampHp(l2 * 3L / 2L);
            }
            field.setInt(object, (int)l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        NappaSetBonus.addReflection(object, NappaSetBonus.reflectionForCount(n2));
    }

    private static int callOriginalDiscipleHp(Object object, int n2) {
        if (object == null) {
            return n2;
        }
        try {
            Class<?> clazz = Class.forName("a.a.w");
            Method method = clazz.getMethod("applyDiscipleHp", object.getClass(), Integer.TYPE);
            Object object2 = method.invoke(null, object, n2);
            return (Integer)object2;
        }
        catch (Throwable throwable) {
            return n2;
        }
    }

    public static int applyDiscipleHp(Object object, int n2) {
        if (object == null || n2 <= 0) {
            return n2;
        }
        int n3 = NappaSetBonus.equipmentCount(object, "b");
        long l2 = NappaSetBonus.callOriginalDiscipleHp(object, n2);
        if (n3 >= 5) {
            l2 = NappaSetBonus.clampHp(l2 * 3L / 2L);
        } else if (n3 >= 4) {
            l2 = NappaSetBonus.clampHp(l2 * 2L);
        } else if (n3 >= 2) {
            l2 = NappaSetBonus.clampHp(l2 * 3L / 2L);
        }
        return (int)l2;
    }

    public static long reflectionForTarget(Object object, Object object2, long l2) {
        c_0 c_02 = l.f();
        if (c_02 != null && object2 == c_02) {
            int n2;
            if (l2 <= 0L || (n2 = NappaSetBonus.reflectionForCount(NappaSetBonus.equipmentCount(object, "b"))) <= 0) {
                return 0L;
            }
            return l2 / 100L * (long)n2 + l2 % 100L * (long)n2 / 100L;
        }
        return x.long_c((H)object, l2);
    }
}

