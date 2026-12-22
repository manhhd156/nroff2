/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import patch.DH23Access;

public final class BrolyTeleStep351 {
    private static final int LEFT = 40;
    private static final int RIGHT = 1880;
    private static final int STEP = 100;

    private BrolyTeleStep351() {
    }

    public static void step(c_0 c_02, int n2) {
        int n3;
        if (c_02 == null) {
            return;
        }
        int n4 = DH23Access.x(c_02);
        int n5 = n4 + (n3 = n2 < 0 ? 100 : -100);
        if (n5 < 40 || n5 > 1880) {
            int n6 = n4 - n3;
            n5 = n6 >= 40 && n6 <= 1880 ? n6 : Math.max(40, Math.min(1880, n5));
        }
        DH23Access.setX(c_02, n5);
        try {
            for (Field field : c_0.class.getDeclaredFields()) {
                if (field.getType() != Integer.TYPE || Modifier.isStatic(field.getModifiers()) || !field.getName().equals("g")) continue;
                field.setAccessible(true);
                field.setInt(c_02, n5);
                break;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

