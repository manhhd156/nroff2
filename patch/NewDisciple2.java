/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.NewDisciple2SkillReset;

public final class NewDisciple2 {
    public static final int ITEM_ID = 2143;
    private static final int CAP_LEVEL_40B = 4;
    private static final long CAP_40B = 39999999999L;

    private NewDisciple2() {
    }

    public static String[][] itemRows(String[][] stringArray) {
        int n2;
        if (stringArray == null) {
            return null;
        }
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            if (stringArray[n2] == null || stringArray[n2].length <= 0 || !"2143".equals(stringArray[n2][0])) continue;
            return stringArray;
        }
        n2 = stringArray.length;
        String[] stringArray2 = null;
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i] == null || stringArray[i].length <= 0 || !"401".equals(stringArray[i][0])) continue;
            n2 = i + 1;
            stringArray2 = stringArray[i];
            break;
        }
        String[][] stringArray3 = new String[stringArray.length + 1][];
        System.arraycopy(stringArray, 0, stringArray3, 0, n2);
        String[] stringArray4 = stringArray2 != null && stringArray2.length >= 15 ? (String[])stringArray2.clone() : new String[15];
        stringArray4[0] = "2143";
        stringArray4[1] = "27";
        stringArray4[2] = "3";
        stringArray4[3] = "\u0110\u1ed5i \u0111\u1ec7 t\u1eed 2";
        stringArray4[4] = "Ng\u1eabu nhi\u00ean \u0111\u1ed5i \u0111\u1ec7 t\u1eed th\u00e0nh Ubu, Kid Jiren ho\u1eb7c Kid Beer. S\u1ee9c m\u1ea1nh t\u1ed1i \u0111a 40 t\u1ef7.";
        stringArray4[5] = "1";
        stringArray4[6] = "737";
        stringArray4[7] = "-1";
        stringArray4[8] = "1";
        stringArray4[9] = "0";
        stringArray4[10] = "0";
        stringArray4[11] = "50000";
        stringArray4[12] = "-1";
        stringArray4[13] = "-1";
        stringArray4[14] = "-1";
        stringArray3[n2] = stringArray4;
        System.arraycopy(stringArray, n2, stringArray3, n2 + 1, stringArray.length - n2);
        return stringArray3;
    }

    public static String[][] shopRows(String[][] stringArray) {
        String[] stringArray2;
        String[] stringArray3;
        int n2;
        if (stringArray == null) {
            return null;
        }
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            if (stringArray[n2] == null || stringArray[n2].length <= 2 || !"2143".equals(stringArray[n2][2])) continue;
            return stringArray;
        }
        n2 = stringArray.length;
        int n3 = 0;
        String[] stringArray4 = null;
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray3 = stringArray[i];
            if (stringArray3 == null) continue;
            try {
                if (stringArray3.length > 0) {
                    n3 = Math.max(n3, Integer.parseInt(stringArray3[0]));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (stringArray3.length <= 2 || !"17".equals(stringArray3[1]) || !"401".equals(stringArray3[2])) continue;
            n2 = i + 1;
            stringArray4 = stringArray3;
        }
        String[][] stringArray5 = new String[stringArray.length + 1][];
        System.arraycopy(stringArray, 0, stringArray5, 0, n2);
        if (stringArray4 != null) {
            stringArray2 = (String[])stringArray4.clone();
        } else {
            String[] stringArray6 = new String[9];
            stringArray6[0] = String.valueOf(n3 + 1);
            stringArray6[1] = "17";
            stringArray6[2] = "2143";
            stringArray6[3] = "0";
            stringArray6[4] = "1";
            stringArray6[5] = "1";
            stringArray6[6] = "50000";
            stringArray6[7] = "0";
            stringArray2 = stringArray6;
            stringArray6[8] = "2026-09-18 22:00:00";
        }
        stringArray3 = stringArray2;
        if (stringArray3.length >= 7) {
            stringArray3[0] = String.valueOf(n3 + 1);
            stringArray3[1] = "17";
            stringArray3[2] = "2143";
            stringArray3[6] = "50000";
        }
        stringArray5[n2] = stringArray3;
        System.arraycopy(stringArray, n2, stringArray5, n2 + 1, stringArray.length - n2);
        return stringArray5;
    }

    public static boolean isItem(Object object) {
        try {
            return object != null && NewDisciple2.intField(object, "cG") == 2143;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean isSpecialIndex(int n2) {
        try {
            Object object = Class.forName("a.a.r").getMethod("a", new Class[0]).invoke(null, new Object[0]);
            Object object2 = NewDisciple2.field(object, "b").get(object);
            if (object2 == null) {
                return false;
            }
            Object[] objectArray = (Object[])NewDisciple2.field(object2, "c").get(object2);
            return n2 >= 0 && n2 < objectArray.length && NewDisciple2.isItem(objectArray[n2]);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean tryUseAtIndex(int n2, int n3) {
        if (n2 != 0) {
            return false;
        }
        try {
            Object object = Class.forName("a.a.r").getMethod("a", new Class[0]).invoke(null, new Object[0]);
            Object object2 = NewDisciple2.field(object, "b").get(object);
            if (object2 == null) {
                return false;
            }
            Object[] objectArray = (Object[])NewDisciple2.field(object2, "c").get(object2);
            if (n3 < 0 || n3 >= objectArray.length || !NewDisciple2.isItem(objectArray[n3])) {
                return false;
            }
            NewDisciple2.use(object2, objectArray[n3]);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean use(Object object, Object object2) {
        try {
            if (object2 == null || NewDisciple2.intField(object2, "cG") != 2143) {
                return false;
            }
            if (object == null || !NewDisciple2.boolField(object, "gN")) {
                NewDisciple2.msg("B\u1ea1n c\u1ea7n c\u00f3 \u0111\u1ec7 t\u1eed \u0111\u1ec3 s\u1eed d\u1ee5ng v\u1eadt ph\u1ea9m n\u00e0y");
                return true;
            }
            if (((H)object).aZ < 2 || ((H)object).aZ > 4) {
                NewDisciple2.msg("V\u1eadt ph\u1ea9m \u0110\u1ed5i \u0111\u1ec7 t\u1eed 2 ch\u1ec9 d\u00f9ng \u0111\u01b0\u1ee3c khi \u0111\u1ec7 t\u1eed hi\u1ec7n t\u1ea1i c\u00f3 Az 2, 3 ho\u1eb7c 4");
                return true;
            }
            NewDisciple2.callStatic("patch.PowerLimit", "ensure", new Class[]{Class.forName("a.a.H")}, new Object[]{object});
            NewDisciple2.setPowerTier40();
            int n2 = 2 + (Integer)NewDisciple2.callStatic("a.a.h", "w", new Class[]{Integer.TYPE}, new Object[]{3});
            NewDisciple2.setByte(object, "aZ", (byte)n2);
            NewDisciple2.callStatic("patch.NewDisciple", "validateType", new Class[]{Class.forName("a.a.H")}, new Object[]{object});
            NewDisciple2SkillReset.reset(object);
            NewDisciple2.callStatic("patch.DiscipleCapBoost", "sync", new Class[]{Class.forName("a.a.H")}, new Object[]{object});
            NewDisciple2.setLong(object, "cj", 39999999999L);
            NewDisciple2.setLong(object, "ck", 0L);
            Class<?> clazz = Class.forName("patch.DiscipleCapBoost");
            int n3 = ((int[])clazz.getField("HPKI").get(null))[4];
            int n4 = ((int[])clazz.getField("DAME").get(null))[4];
            int n5 = ((int[])clazz.getField("ARMOR").get(null))[4];
            int n6 = ((int[])clazz.getField("CRIT").get(null))[4];
            NewDisciple2.setInt(object, "yq", n3);
            NewDisciple2.setInt(object, "yr", n3);
            NewDisciple2.setInt(object, "ys", n4);
            NewDisciple2.setInt(object, "yt", n5);
            NewDisciple2.setInt(object, "yu", n6);
            NewDisciple2.setInt(object, "yv", n3);
            NewDisciple2.setInt(object, "yw", n3);
            NewDisciple2.callStatic("patch.PowerLimit", "enforce", new Class[]{Class.forName("a.a.H")}, new Object[]{object});
            NewDisciple2.callStatic("a.a.v", "m", new Class[]{Class.forName("a.a.H")}, new Object[]{object});
            NewDisciple2.callStatic("a.a.K", "i", new Class[]{Class.forName("a.a.H")}, new Object[]{object});
            NewDisciple2.callStatic("a.a.l", "zzNewDiscipleRefresh", new Class[]{Class.forName("a.a.H")}, new Object[]{object});
            int n7 = NewDisciple2.intField(object2, "xh") - 1;
            NewDisciple2.setInt(object2, "xh", n7);
            if (n7 <= 0) {
                object2.getClass().getMethod("clear", new Class[0]).invoke(object2, new Object[0]);
            }
            NewDisciple2.saveAndRefresh(object);
            NewDisciple2.msg("\u0110\u00e3 \u0111\u1ed5i \u0111\u1ec7 t\u1eed th\u00e0nh " + String.valueOf(NewDisciple2.field(object, "hQ").get(object)));
            return true;
        }
        catch (Throwable throwable) {
            NewDisciple2.msg("Kh\u00f4ng th\u1ec3 \u0111\u1ed5i \u0111\u1ec7 t\u1eed");
            return true;
        }
    }

    private static void saveAndRefresh(Object object) {
        try {
            NewDisciple2.callStatic("patch.DH23Chest", "saveAndRefresh", new Class[]{Class.forName("a.a.H")}, new Object[]{object});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setPowerTier40() {
        try {
            Class<?> clazz = Class.forName("patch.PowerLimit");
            Field field = clazz.getDeclaredField("discipleLevel");
            field.setAccessible(true);
            field.setInt(null, 4);
            Field field2 = clazz.getDeclaredField("discipleEnd");
            field2.setAccessible(true);
            field2.setLong(null, 0L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object callStatic(String string, String string2, Class[] classArray, Object[] objectArray) throws Exception {
        Method method = Class.forName(string).getMethod(string2, classArray);
        return method.invoke(null, objectArray);
    }

    private static Field field(Object object, String string) throws Exception {
        Field field = object.getClass().getField(string);
        field.setAccessible(true);
        return field;
    }

    private static int intField(Object object, String string) throws Exception {
        return NewDisciple2.field(object, string).getInt(object);
    }

    private static boolean boolField(Object object, String string) throws Exception {
        return NewDisciple2.field(object, string).getBoolean(object);
    }

    private static void setInt(Object object, String string, int n2) throws Exception {
        NewDisciple2.field(object, string).setInt(object, n2);
    }

    private static void setByte(Object object, String string, byte by2) throws Exception {
        NewDisciple2.field(object, string).setByte(object, by2);
    }

    private static void setLong(Object object, String string, long l2) throws Exception {
        NewDisciple2.field(object, string).setLong(object, l2);
    }

    private static void msg(String string) {
        try {
            NewDisciple2.callStatic("a.a.E", "B", new Class[]{String.class}, new Object[]{string});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

