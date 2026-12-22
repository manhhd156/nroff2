/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import patch.DH23Access;

public final class BrolyFirstBind350 {
    private static final int SPAWN_X = 1100;
    private static final int SPAWN_Y = 528;

    private BrolyFirstBind350() {
    }

    public static void preserveOrInitialize(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        int n4 = ba.pM;
        int n5 = ba.pN;
        if (n2 == 0 && n3 == 0 || n2 < 0 || n4 > 0 && n2 >= n4 || n3 < 0 || n5 > 0 && n3 >= n5) {
            n2 = 1100;
            n3 = 528;
        }
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        try {
            for (Field field : c_0.class.getDeclaredFields()) {
                String string;
                if (field.getType() != Integer.TYPE || Modifier.isStatic(field.getModifiers()) || !(string = field.getName()).equals("g") && !string.equals("h")) continue;
                field.setAccessible(true);
                field.setInt(c_02, string.equals("g") ? n2 : n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

