/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.aK;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.NappaSetBonus;

public final class PiccoloSetBonus {
    private static final int SET_PICCOLO = 130;
    private static final int EFFECT_5 = 142;
    private static final int EFFECT_2 = 272;
    private static final int EFFECT_4 = 273;

    private PiccoloSetBonus() {
    }

    private static Field field(Object object, String string) throws Exception {
        return object.getClass().getField(string);
    }

    private static boolean isCleared(Object object) {
        if (object == null) {
            return true;
        }
        try {
            Method method = object.getClass().getMethod("av", new Class[0]);
            Object object2 = method.invoke(object, new Object[0]);
            return object2 instanceof Boolean && (Boolean)object2 != false;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean hasOption(Object object, int n2) {
        if (object == null || PiccoloSetBonus.isCleared(object)) {
            return false;
        }
        try {
            Object object2 = PiccoloSetBonus.field(object, "cE").get(object);
            if (object2 == null || !object2.getClass().isArray()) {
                return false;
            }
            int n3 = Array.getLength(object2);
            int n4 = PiccoloSetBonus.field(object, "xk").getInt(object);
            if (n4 < 0) {
                n4 = 0;
            }
            if (n4 > n3) {
                n4 = n3;
            }
            for (int i = 0; i < n4; ++i) {
                if (Array.getInt(object2, i) != n2) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static void ensureOption(Object object, int n2) {
        if (object == null || PiccoloSetBonus.hasOption(object, n2)) {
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

    private static void removeOption(Object object, int n2) {
        if (object == null) {
            return;
        }
        try {
            Field field = PiccoloSetBonus.field(object, "xk");
            int[] nArray = (int[])PiccoloSetBonus.field(object, "cE").get(object);
            int[] nArray2 = (int[])PiccoloSetBonus.field(object, "cF").get(object);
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
                if (nArray[n4] != n2) {
                    ++n4;
                    continue;
                }
                for (int i = n4; i < n3 - 1; ++i) {
                    nArray[i] = nArray[i + 1];
                    nArray2[i] = nArray2[i + 1];
                }
                nArray[n3 - 1] = -1;
                nArray2[n3 - 1] = 0;
                field.setInt(object, --n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensurePiccoloOptions(Object object) {
        if (object == null || PiccoloSetBonus.isCleared(object)) {
            return;
        }
        if (!PiccoloSetBonus.hasOption(object, 130) && !PiccoloSetBonus.hasOption(object, 142)) {
            return;
        }
        PiccoloSetBonus.removeOption(object, 272);
        PiccoloSetBonus.removeOption(object, 273);
        PiccoloSetBonus.removeOption(object, 142);
        PiccoloSetBonus.ensureOption(object, 272);
        PiccoloSetBonus.ensureOption(object, 273);
        PiccoloSetBonus.ensureOption(object, 142);
    }

    public static void ensureItemOptions(Object object) {
        NappaSetBonus.ensureItemOptions(object);
        PiccoloSetBonus.ensurePiccoloOptions(object);
    }

    public static void ensureActivationOptions(Object object) {
        NappaSetBonus.ensureActivationOptions(object);
        PiccoloSetBonus.ensurePiccoloOptions(object);
    }

    public static void refreshOptions(Object object) {
        NappaSetBonus.refreshOptions(object);
        PiccoloSetBonus.ensurePiccoloOptions(object);
    }

    private static int pieces(Object object) {
        if (object == null) {
            return 0;
        }
        try {
            Object object2 = PiccoloSetBonus.field(object, "d").get(object);
            if (object2 == null || !object2.getClass().isArray()) {
                return 0;
            }
            int n2 = Math.min(5, Array.getLength(object2));
            int n3 = 0;
            for (int i = 0; i < n2; ++i) {
                Object object3 = Array.get(object2, i);
                if (!PiccoloSetBonus.hasOption(object3, 130) && !PiccoloSetBonus.hasOption(object3, 142)) continue;
                ++n3;
            }
            return n3;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static int scaleKi(int n2, int n3) {
        if (n2 <= 0) {
            return n2;
        }
        long l2 = n2;
        if (n3 >= 5) {
            l2 = l2 * 5L / 2L;
        } else if (n3 >= 4) {
            l2 *= 2L;
        } else if (n3 >= 2) {
            l2 = l2 * 7L / 4L;
        }
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public static void applyNappaHp(Object object) {
        NappaSetBonus.applyNappaHp(object);
        if (object == null) {
            return;
        }
        try {
            Field field = PiccoloSetBonus.field(object, "xI");
            field.setInt(object, PiccoloSetBonus.scaleKi(field.getInt(object), PiccoloSetBonus.pieces(object)));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean isMakankosappo(Object object) {
        if (object == null) {
            return false;
        }
        try {
            Object object2 = PiccoloSetBonus.field(object, "a").get(object);
            if (object2 == null) {
                return false;
            }
            return PiccoloSetBonus.field(object2, "K").getByte(object2) == 11;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static Object currentPlayerSkill() {
        try {
            Class<?> clazz = Class.forName("a.c");
            Method method = clazz.getMethod("a", new Class[0]);
            Object object = method.invoke(null, new Object[0]);
            if (object == null) {
                return null;
            }
            Field[] fieldArray = clazz.getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                if (!"a.aK".equals(fieldArray[i].getType().getName())) continue;
                return fieldArray[i].get(object);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static int originalPlayerCrit(Object object, int n2) {
        try {
            Class<?> clazz = Class.forName("a.a.w");
            Class<?> clazz2 = Class.forName("a.a.H");
            Method method = clazz.getMethod("applyKaioPlayerCritChance", clazz2, Integer.TYPE);
            Object object2 = method.invoke(null, object, n2);
            if (object2 instanceof Integer) {
                return (Integer)object2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n2;
    }

    public static int applyKaioPlayerCritChance(H h, int n2) {
        int n3 = PiccoloSetBonus.originalPlayerCrit(h, n2);
        if (PiccoloSetBonus.pieces(h) >= 5 && PiccoloSetBonus.isMakankosappo(PiccoloSetBonus.currentPlayerSkill())) {
            return 100;
        }
        return n3;
    }

    private static long originalOutgoing(Object object, long l2, Object object2) {
        try {
            Class<?> clazz = Class.forName("a.a.w");
            Class<?> clazz2 = Class.forName("a.a.H");
            Class<?> clazz3 = Class.forName("a.aK");
            Method method = clazz.getMethod("applyOutgoingDamage", clazz2, Long.TYPE, clazz3);
            Object object3 = method.invoke(null, object, l2, object2);
            if (object3 instanceof Long) {
                return (Long)object3;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return l2;
    }

    private static long mulFiveFour(long l2) {
        if (l2 <= 0L) {
            return l2;
        }
        long l3 = l2 / 4L;
        long l4 = l2 % 4L;
        if (l3 > 0x1999999999999999L) {
            return Long.MAX_VALUE;
        }
        long l5 = l3 * 5L;
        long l6 = l4 * 5L / 4L;
        if (Long.MAX_VALUE - l5 < l6) {
            return Long.MAX_VALUE;
        }
        return l5 + l6;
    }

    public static long applyOutgoingDamage(H h, long l2, aK aK2) {
        long l3 = PiccoloSetBonus.originalOutgoing(h, l2, aK2);
        if (l3 > 0L && PiccoloSetBonus.pieces(h) >= 5 && PiccoloSetBonus.isMakankosappo(aK2)) {
            l3 = PiccoloSetBonus.mulFiveFour(l3);
        }
        return l3;
    }
}

