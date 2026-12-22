/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BeastChase;
import patch.BeastIntro;

public final class BeastIntroStage {
    public static final int MAP = 213;
    public static final int X = 600;
    public static final int Y = 504;
    private static final int BOSS = -30118;
    private static int resolvedGround = Integer.MIN_VALUE;

    private BeastIntroStage() {
    }

    private static int id(Object object) {
        if (object == null) {
            return 0;
        }
        try {
            return object.getClass().getField("z").getInt(object);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static boolean skipNativeAI(boolean bl2, Object object) {
        return bl2 || BeastIntroStage.id(object) == -30118;
    }

    public static void anchor(Object object) {
        if (BeastIntroStage.id(object) != -30118) {
            return;
        }
        if (BeastIntro.readyForChase(object)) {
            BeastChase.tick(object);
            return;
        }
        try {
            Class<?> clazz = object.getClass();
            int n2 = BeastIntroStage.floorAtSpawn();
            BeastIntroStage.put(clazz, object, "p", 600);
            BeastIntroStage.put(clazz, object, "q", n2);
            BeastIntroStage.put(clazz, object, "g", 600);
            BeastIntroStage.put(clazz, object, "h", n2);
            BeastIntro.focusCamera(object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int floorAtSpawn() {
        if (resolvedGround != Integer.MIN_VALUE) {
            return resolvedGround;
        }
        try {
            Class<?> clazz = Class.forName("a.ba");
            if (clazz.getField("pU").getInt(null) != 213) {
                return 504;
            }
            int n2 = clazz.getField("pN").getInt(null);
            int n3 = clazz.getField("aA").getByte(null) & 0xFF;
            if (n3 <= 0) {
                n3 = 24;
            }
            if (n2 < n3 * 3) {
                return 504;
            }
            Method method = clazz.getMethod("c", Integer.TYPE, Integer.TYPE, Integer.TYPE);
            int n4 = -1;
            int n5 = Integer.MAX_VALUE;
            for (int i = n3; i < n2 - n3; i += n3) {
                int n6;
                int n7 = Math.max(2, n3 / 2);
                boolean bl2 = (Boolean)method.invoke(null, 600, i + n7, 2);
                boolean bl3 = (Boolean)method.invoke(null, 600, i - n7, 2);
                if (!bl2 || bl3) continue;
                boolean bl4 = (Boolean)method.invoke(null, 592, i - n7, 2);
                boolean bl5 = (Boolean)method.invoke(null, 608, i - n7, 2);
                if (bl4 || bl5 || (n6 = Math.abs(i - 504)) >= n5) continue;
                n4 = i;
                n5 = n6;
            }
            if (n4 >= 0) {
                resolvedGround = n4;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return resolvedGround == Integer.MIN_VALUE ? 504 : resolvedGround;
    }

    private static void put(Class<?> clazz, Object object, String string, int n2) throws Exception {
        Field field = clazz.getField(string);
        field.setInt(object, n2);
    }
}

