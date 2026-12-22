/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;

public final class GokuMuiHeadFrames {
    private static final short[] IDLE_IDS = new short[]{17600, 17601, 17602};
    private static final short[] RUN_IDS = new short[]{17603, 17604, 17605};
    private static final byte[] IDLE_DY = new byte[]{0, 2, -1};
    private static final byte[] RUN_DY = new byte[]{0, 0, -1};

    private GokuMuiHeadFrames() {
    }

    private static int phase(int n2) {
        if (n2 >= 0 && n2 <= 2) {
            return n2;
        }
        if (n2 >= 3 && n2 <= 6) {
            switch (n2) {
                case 3: {
                    return 0;
                }
                case 4: {
                    return 1;
                }
                case 5: {
                    return 2;
                }
            }
            return 1;
        }
        if (n2 >= 7 && n2 <= 32) {
            return (n2 - 7) % 3;
        }
        return 0;
    }

    private static Object[] getAzArray() throws Exception {
        Class<?> clazz = Class.forName("a.am");
        Field[] fieldArray = clazz.getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            Class<?> clazz2;
            Field field = fieldArray[i];
            Class<?> clazz3 = field.getType();
            if (!clazz3.isArray() || (clazz2 = clazz3.getComponentType()) == null || !"a.az".equals(clazz2.getName())) continue;
            field.setAccessible(true);
            Object object = field.get(null);
            if (!(object instanceof Object[])) continue;
            return (Object[])object;
        }
        return null;
    }

    private static Object[] getAtArray(Object object) throws Exception {
        Field[] fieldArray = object.getClass().getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            Class<?> clazz;
            Field field = fieldArray[i];
            Class<?> clazz2 = field.getType();
            if (!clazz2.isArray() || (clazz = clazz2.getComponentType()) == null || !"a.at".equals(clazz.getName())) continue;
            field.setAccessible(true);
            Object object2 = field.get(object);
            if (!(object2 instanceof Object[])) continue;
            return (Object[])object2;
        }
        return null;
    }

    private static void put(Object object, short s, byte by2, byte by3) throws Exception {
        Class<?> clazz = object.getClass();
        Field field = clazz.getDeclaredField("J");
        Field field2 = clazz.getDeclaredField("aq");
        Field field3 = clazz.getDeclaredField("ar");
        field.setAccessible(true);
        field2.setAccessible(true);
        field3.setAccessible(true);
        field.setShort(object, s);
        field2.setByte(object, by2);
        field3.setByte(object, by3);
    }

    public static void beforeDraw(c_0 c_02, int n2) {
        try {
            if (c_02 == null || c_02.aB != 2290) {
                return;
            }
            Object[] objectArray = GokuMuiHeadFrames.getAzArray();
            if (objectArray == null || objectArray.length <= 2290 || objectArray[2290] == null) {
                return;
            }
            Object[] objectArray2 = GokuMuiHeadFrames.getAtArray(objectArray[2290]);
            if (objectArray2 == null || objectArray2.length < 2) {
                return;
            }
            int n3 = GokuMuiHeadFrames.phase(n2);
            if (objectArray2[0] != null) {
                GokuMuiHeadFrames.put(objectArray2[0], IDLE_IDS[n3], (byte)-5, (byte)(-24 + IDLE_DY[n3]));
            }
            if (objectArray2[1] != null) {
                GokuMuiHeadFrames.put(objectArray2[1], RUN_IDS[n3], (byte)-6, (byte)(-24 + RUN_DY[n3]));
            }
            if (objectArray2.length > 2 && objectArray2[2] != null) {
                GokuMuiHeadFrames.put(objectArray2[2], IDLE_IDS[n3], (byte)-5, (byte)(-24 + IDLE_DY[n3]));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void beforeDraw(c_0 c_02) {
        GokuMuiHeadFrames.beforeDraw(c_02, 0);
    }

    public static int frameId(boolean bl2, int n2) {
        int n3 = n2 / 6 % 3;
        if (n3 < 0) {
            n3 += 3;
        }
        return bl2 ? RUN_IDS[n3] : IDLE_IDS[n3];
    }
}

