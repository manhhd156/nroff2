/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class RabbitCostumeAura {
    private static final int RADIUS = 700;
    private static final int OPT_BEAUTIFUL = 117;
    private static final int OPT_CUTE = 196;

    private RabbitCostumeAura() {
    }

    public static int applyDiscipleAttack(int n2) {
        if (n2 <= 0) {
            return n2;
        }
        try {
            Object object = RabbitCostumeAura.currentPlayer();
            if (object == null || !RabbitCostumeAura.discipleNearOrFused(object)) {
                return n2;
            }
            int n3 = RabbitCostumeAura.optionValue((Object[])RabbitCostumeAura.field(object, "d").get(object), 117);
            return RabbitCostumeAura.addPercentInt(n2, n3);
        }
        catch (Throwable throwable) {
            return n2;
        }
    }

    public static long applyMasterAttack(long l2, Object object) {
        if (l2 <= 0L || object == null) {
            return l2;
        }
        try {
            int n2 = RabbitCostumeAura.optionValue((Object[])RabbitCostumeAura.field(object, "d").get(object), 196);
            if (n2 <= 0 || !RabbitCostumeAura.discipleNearOrFused(object) || !RabbitCostumeAura.discipleWearsRabbit(object)) {
                return l2;
            }
            int n3 = n2;
            if (n3 > 18) {
                n3 = 18;
            }
            return RabbitCostumeAura.addPercentLong(l2, n3);
        }
        catch (Throwable throwable) {
            return l2;
        }
    }

    private static Object currentPlayer() throws Exception {
        Class<?> clazz = Class.forName("a.a.r");
        Method method = clazz.getMethod("a", new Class[0]);
        Object object = method.invoke(null, new Object[0]);
        if (object == null) {
            return null;
        }
        return RabbitCostumeAura.field(object, "b").get(object);
    }

    private static boolean discipleNearOrFused(Object object) {
        try {
            int n2;
            if (!RabbitCostumeAura.field(object, "gN").getBoolean(object) || RabbitCostumeAura.field(object, "yv").getInt(object) <= 0) {
                return false;
            }
            if (RabbitCostumeAura.field(object, "bc").getByte(object) != 0) {
                return true;
            }
            Class<?> clazz = Class.forName("a.a.l");
            Object object2 = clazz.getMethod("f", new Class[0]).invoke(null, new Object[0]);
            if (object2 == null) {
                return false;
            }
            int n3 = RabbitCostumeAura.field(object2, "p").getInt(object2) - RabbitCostumeAura.field(object, "cp").getInt(object);
            long l2 = (long)n3 * (long)n3 + (long)(n2 = RabbitCostumeAura.field(object2, "q").getInt(object2) - RabbitCostumeAura.field(object, "cq").getInt(object)) * (long)n2;
            return l2 <= 490000L;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean discipleWearsRabbit(Object object) {
        try {
            Object[] objectArray = (Object[])RabbitCostumeAura.field(object, "b").get(object);
            if (objectArray == null) {
                return false;
            }
            for (int i = 0; i < objectArray.length; ++i) {
                Object object2 = objectArray[i];
                if (object2 == null || RabbitCostumeAura.itemEmpty(object2)) continue;
                RabbitCostumeAura.normalize(object2);
                if (!RabbitCostumeAura.isRabbitCostume(RabbitCostumeAura.field(object2, "cG").getInt(object2))) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static boolean isRabbitCostume(int n2) {
        return n2 == 452 || n2 == 463 || n2 == 464 || n2 == 1041 || n2 == 1042 || n2 == 1043;
    }

    private static int optionValue(Object[] objectArray, int n2) {
        if (objectArray == null) {
            return 0;
        }
        int n3 = 0;
        for (int i = 0; i < objectArray.length; ++i) {
            Object object = objectArray[i];
            if (object == null || RabbitCostumeAura.itemEmpty(object)) continue;
            RabbitCostumeAura.normalize(object);
            try {
                int[] nArray = (int[])RabbitCostumeAura.field(object, "cE").get(object);
                int[] nArray2 = (int[])RabbitCostumeAura.field(object, "cF").get(object);
                if (nArray == null || nArray2 == null) continue;
                int n4 = RabbitCostumeAura.field(object, "xk").getInt(object);
                if (n4 < 0) {
                    n4 = 0;
                }
                if (n4 > nArray.length) {
                    n4 = nArray.length;
                }
                if (n4 > nArray2.length) {
                    n4 = nArray2.length;
                }
                for (int j = 0; j < n4; ++j) {
                    if (nArray[j] != n2) continue;
                    n3 += nArray2[j];
                }
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return n3;
    }

    private static boolean itemEmpty(Object object) {
        try {
            Method method = object.getClass().getMethod("av", new Class[0]);
            Object object2 = method.invoke(object, new Object[0]);
            return object2 instanceof Boolean && (Boolean)object2 != false;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void normalize(Object object) {
        try {
            object.getClass().getMethod("fU", new Class[0]).invoke(object, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Field field(Object object, String string) throws Exception {
        return object.getClass().getField(string);
    }

    private static int addPercentInt(int n2, int n3) {
        if (n3 <= 0 || n2 <= 0) {
            return n2;
        }
        long l2 = RabbitCostumeAura.addPercentLong(n2, n3);
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    private static long addPercentLong(long l2, int n2) {
        if (n2 <= 0 || l2 <= 0L) {
            return l2;
        }
        long l3 = l2 / 100L;
        long l4 = l2 % 100L;
        long l5 = n2;
        if (l3 > Long.MAX_VALUE / l5) {
            return Long.MAX_VALUE;
        }
        long l6 = l3 * l5 + l4 * l5 / 100L;
        if (l6 > Long.MAX_VALUE - l2) {
            return Long.MAX_VALUE;
        }
        return l2 + l6;
    }
}

