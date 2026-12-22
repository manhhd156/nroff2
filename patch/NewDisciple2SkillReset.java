/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class NewDisciple2SkillReset {
    private NewDisciple2SkillReset() {
    }

    public static void reset(Object object) {
        if (object == null) {
            return;
        }
        try {
            int n2;
            Class<?> clazz = object.getClass();
            Field field = clazz.getField("cV");
            Field field2 = clazz.getField("cW");
            Field field3 = clazz.getField("ba");
            int[] nArray = (int[])field.get(object);
            int[] nArray2 = (int[])field2.get(object);
            if (nArray == null || nArray2 == null) {
                return;
            }
            int n3 = nArray.length < nArray2.length ? nArray.length : nArray2.length;
            for (int i = 0; i < n3; ++i) {
                nArray[i] = -1;
                nArray2[i] = 0;
            }
            byte by2 = (Byte)field3.get(object);
            if (n3 > 0) {
                nArray[0] = by2 == 0 ? 0 : (by2 == 1 ? 14 : 28);
                nArray2[0] = 1;
            }
            if (n3 > 1) {
                n2 = NewDisciple2SkillReset.rnd100();
                nArray[1] = n2 < 33 ? 7 : (n2 < 66 ? 21 : 35);
                nArray2[1] = 1;
            }
            if (n3 > 2) {
                n2 = NewDisciple2SkillReset.rnd100();
                nArray[2] = n2 < 30 ? 42 : (n2 < 70 ? 56 : 63);
                nArray2[2] = 1;
            }
            if (n3 > 3) {
                n2 = NewDisciple2SkillReset.rnd100();
                nArray[3] = n2 < 10 ? 91 : (n2 < 80 ? 84 : 121);
                nArray2[3] = 1;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int rnd100() {
        try {
            Class<?> clazz = Class.forName("a.a.h");
            Method method = clazz.getMethod("w", Integer.TYPE);
            Object object = method.invoke(null, 100);
            return (Integer)object;
        }
        catch (Throwable throwable) {
            long l2 = System.currentTimeMillis();
            int n2 = (int)(l2 % 100L);
            return n2 < 0 ? -n2 : n2;
        }
    }
}

