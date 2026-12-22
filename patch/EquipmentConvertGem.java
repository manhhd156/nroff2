/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import patch.EquipmentConvert;

public final class EquipmentConvertGem {
    private static int mode;
    private static final int GEM_MODE = 995;
    private static final int GOLD_MODE = 994;
    private static final int SUCCESS_RATE = 70;
    private static final Random RNG;

    private EquipmentConvertGem() {
    }

    public static boolean onOpen(int n2) {
        mode = n2;
        return n2 == 994 || n2 == 995;
    }

    public static boolean isGem() {
        return mode == 995;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static String validate(Object object, int[] nArray) {
        if (object == null) {
            return "D\u1eef li\u1ec7u nh\u00e2n v\u1eadt kh\u00f4ng h\u1ee3p l\u1ec7";
        }
        long l2 = EquipmentConvertGem.getLong(object, "bS", 0L);
        String string = null;
        try {
            EquipmentConvertGem.setLong(object, "bS", Long.MAX_VALUE);
            Object object2 = EquipmentConvertGem.invokeEC("validate", new Object[]{object, nArray});
            if (object2 != null) {
                string = String.valueOf(object2);
            }
        }
        catch (Throwable throwable) {
            String string2 = "Kh\u00f4ng th\u1ec3 ki\u1ec3m tra chuy\u1ec3n h\u00f3a";
            return string2;
        }
        finally {
            EquipmentConvertGem.setLong(object, "bS", l2);
        }
        if (string != null) {
            return string;
        }
        int n2 = EquipmentConvertGem.gemCost(object, nArray);
        if (n2 <= 0) {
            return "Chi ph\u00ed chuy\u1ec3n h\u00f3a kh\u00f4ng h\u1ee3p l\u1ec7";
        }
        int n3 = EquipmentConvertGem.getInt(object, "xv", 0);
        if (n3 < n2) {
            return "Kh\u00f4ng \u0111\u1ee7 ng\u1ecdc \u0111\u1ec3 th\u1ef1c hi\u1ec7n (c\u1ea7n " + n2 + ")";
        }
        return null;
    }

    public static String confirmText(Object object, int[] nArray) {
        try {
            Object object2 = EquipmentConvertGem.getItem(object, nArray[0]);
            Object object3 = EquipmentConvertGem.getItem(object, nArray[1]);
            int n2 = EquipmentConvertGem.tier(EquipmentConvertGem.getInt(object2, "cG", 0));
            int n3 = EquipmentConvertGem.tier(EquipmentConvertGem.getInt(object3, "cG", 0));
            int n4 = EquipmentConvertGem.itemOption(object2, 72);
            int n5 = EquipmentConvertGem.itemOption(object2, 102);
            int n6 = EquipmentConvertGem.gemCost(object, nArray);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Trang b\u1ecb g\u1ed1c: ").append(EquipmentConvertGem.itemName(object2)).append(" (Tier ").append(n2).append(")\n");
            stringBuffer.append("Trang b\u1ecb \u0111\u00edch: ").append(EquipmentConvertGem.itemName(object3)).append(" (Tier ").append(n3).append(")\n");
            stringBuffer.append("Sau khi chuy\u1ec3n h\u00f3a: +").append(n4).append(" / ").append(n5).append(" sao\n");
            stringBuffer.append("T\u1ec9 l\u1ec7 th\u00e0nh c\u00f4ng: ").append(70).append("%\n");
            stringBuffer.append("C\u1ea7n: ").append(n6).append(" ng\u1ecdc\n");
            stringBuffer.append("Th\u1ea5t b\u1ea1i ch\u1ec9 m\u1ea5t ng\u1ecdc");
            return stringBuffer.toString();
        }
        catch (Throwable throwable) {
            return "Kh\u00f4ng th\u1ec3 \u0111\u1ecdc d\u1eef li\u1ec7u chuy\u1ec3n h\u00f3a";
        }
    }

    public static boolean execute(Object object, int[] nArray) {
        String string = EquipmentConvertGem.validate(object, nArray);
        if (string != null) {
            return false;
        }
        try {
            Object object2 = EquipmentConvertGem.getItem(object, nArray[0]);
            Object object3 = EquipmentConvertGem.getItem(object, nArray[1]);
            int n2 = EquipmentConvertGem.gemCost(object, nArray);
            Object object4 = EquipmentConvertGem.invokeEC("merge", new Object[]{object2, object3});
            if (object4 == null) {
                return false;
            }
            int n3 = EquipmentConvertGem.getInt(object, "xv", 0);
            if (n3 < n2) {
                return false;
            }
            EquipmentConvertGem.setInt(object, "xv", n3 - n2);
            if (RNG.nextInt(100) >= 70) {
                EquipmentConvertGem.refresh(object);
                return false;
            }
            EquipmentConvertGem.invokeByName(object2, "clear", new Object[0]);
            Object object5 = EquipmentConvertGem.field(object, "e").get(object);
            Array.set(object5, nArray[1], object4);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static int successRate() {
        return 70;
    }

    private static int gemCost(Object object, int[] nArray) {
        try {
            Object object2 = EquipmentConvertGem.getItem(object, nArray[0]);
            Object object3 = EquipmentConvertGem.getItem(object, nArray[1]);
            int n2 = EquipmentConvertGem.tier(EquipmentConvertGem.getInt(object2, "cG", 0));
            int n3 = EquipmentConvertGem.tier(EquipmentConvertGem.getInt(object3, "cG", 0));
            int n4 = EquipmentConvertGem.itemOption(object2, 72);
            int n5 = EquipmentConvertGem.itemOption(object2, 102);
            Object object4 = EquipmentConvertGem.invokeEC("cost", new Object[]{new Integer(n2), new Integer(n3), new Integer(n4), new Integer(n5)});
            long l2 = (Long)object4;
            if (l2 <= 0L) {
                return 0;
            }
            long l3 = (l2 + 999999L) / 1000000L;
            if (l3 < 1L) {
                l3 = 1L;
            }
            if (l3 > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            return (int)l3;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static Object getItem(Object object, int n2) throws Exception {
        Object object2 = EquipmentConvertGem.field(object, "e").get(object);
        if (object2 == null || n2 < 0 || n2 >= Array.getLength(object2)) {
            return null;
        }
        return Array.get(object2, n2);
    }

    private static int itemOption(Object object, int n2) throws Exception {
        Object object2 = EquipmentConvertGem.invokeByName(object, "L", new Object[]{new Integer(n2)});
        return (Integer)object2;
    }

    private static int tier(int n2) throws Exception {
        Object object = EquipmentConvertGem.invokeEC("tier", new Object[]{new Integer(n2)});
        return (Integer)object;
    }

    private static String itemName(Object object) throws Exception {
        Object object2 = EquipmentConvertGem.invokeEC("name", new Object[]{object});
        return object2 == null ? "Trang b\u1ecb" : String.valueOf(object2);
    }

    private static void refresh(Object object) {
        try {
            EquipmentConvertGem.invokeEC("refresh", new Object[]{object});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object invokeEC(String string, Object[] objectArray) throws Exception {
        Method[] methodArray = EquipmentConvert.class.getDeclaredMethods();
        for (int i = 0; i < methodArray.length; ++i) {
            Method method = methodArray[i];
            if (!method.getName().equals(string) || method.getParameterTypes().length != objectArray.length) continue;
            method.setAccessible(true);
            try {
                return method.invoke(null, objectArray);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
        }
        throw new NoSuchMethodException(string);
    }

    private static Object invokeByName(Object object, String string, Object[] objectArray) throws Exception {
        Method method;
        int n2;
        Method[] methodArray = object.getClass().getMethods();
        for (n2 = 0; n2 < methodArray.length; ++n2) {
            method = methodArray[n2];
            if (!method.getName().equals(string) || method.getParameterTypes().length != objectArray.length) continue;
            try {
                return method.invoke(object, objectArray);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
        }
        methodArray = object.getClass().getDeclaredMethods();
        for (n2 = 0; n2 < methodArray.length; ++n2) {
            method = methodArray[n2];
            if (!method.getName().equals(string) || method.getParameterTypes().length != objectArray.length) continue;
            method.setAccessible(true);
            try {
                return method.invoke(object, objectArray);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
        }
        throw new NoSuchMethodException(string);
    }

    private static Field field(Object object, String string) throws Exception {
        for (Class<?> clazz = object.getClass(); clazz != null; clazz = clazz.getSuperclass()) {
            try {
                Field field = clazz.getDeclaredField(string);
                field.setAccessible(true);
                return field;
            }
            catch (NoSuchFieldException noSuchFieldException) {
                continue;
            }
        }
        throw new NoSuchFieldException(string);
    }

    private static int getInt(Object object, String string, int n2) {
        try {
            return EquipmentConvertGem.field(object, string).getInt(object);
        }
        catch (Throwable throwable) {
            return n2;
        }
    }

    private static long getLong(Object object, String string, long l2) {
        try {
            return EquipmentConvertGem.field(object, string).getLong(object);
        }
        catch (Throwable throwable) {
            return l2;
        }
    }

    private static void setInt(Object object, String string, int n2) {
        try {
            EquipmentConvertGem.field(object, string).setInt(object, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setLong(Object object, String string, long l2) {
        try {
            EquipmentConvertGem.field(object, string).setLong(object, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        RNG = new Random();
    }
}

