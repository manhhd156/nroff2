/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Method;
import patch.BeastKiEnergy;
import patch.BeastLight;
import patch.GohanBeastWorldBoss;

public final class BeastCrouchLight {
    private BeastCrouchLight() {
    }

    private static int coord(Object object, String string) {
        if (object == null) {
            return 0;
        }
        try {
            return object.getClass().getField(string).getInt(object);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static long hp(Object object) {
        if (object == null) {
            return 0L;
        }
        try {
            return (Long)Class.forName("patch.DH23Access").getMethod("hp", object.getClass()).invoke(null, object);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    public static void hit(Object object, Object object2, int n2) {
        AnnotatedElement annotatedElement;
        if (n2 != 2 || BeastLight.activeMoveForTest() != 6 || BeastCrouchLight.hp(object) <= 0L || BeastCrouchLight.hp(object2) <= 0L) {
            return;
        }
        int n3 = BeastCrouchLight.coord(object2, "p") - BeastCrouchLight.coord(object, "p");
        int n4 = BeastCrouchLight.coord(object2, "q") - BeastCrouchLight.coord(object, "q");
        int n5 = 1;
        try {
            annotatedElement = BeastLight.class.getDeclaredField("direction");
            annotatedElement.setAccessible(true);
            n5 = annotatedElement.getInt(null);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (Math.abs(n3) > 55 || Math.abs(n4) > 45 || n3 * n5 < -8) {
            return;
        }
        try {
            annotatedElement = Class.forName("a.c");
            Method method = Class.forName("patch.DH23Access").getMethod("damage", new Class[]{annotatedElement, Long.TYPE});
            method.invoke(null, object2, GohanBeastWorldBoss.rollBaseDamage());
            BeastKiEnergy.gain(25);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

