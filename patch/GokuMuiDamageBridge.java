/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.p_0;
import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.DH23Access;
import patch.GokuMuiCombatStats;
import patch.GokuMuiContinueLife;

public final class GokuMuiDamageBridge {
    private static final int MUI_ID = -30119;
    private static final long ULTIMATE_MULTIPLIER = 10L;
    private static final int MAP_211 = 211;
    private static Method reflectMethod;
    private static Method reflectedHitMethod;
    private static Method rSingleton;
    private static Field rStats;
    private static Field reflectedStatPercent;

    private GokuMuiDamageBridge() {
    }

    public static long scaledDamage(long l2, long l3) {
        return l2 * (l3 == 10L ? 10L : 1L);
    }

    public static void hit(c_0 c_02, long l2) {
        long l3;
        long l4;
        if (!GokuMuiContinueLife.canHit(c_02)) {
            return;
        }
        if (c_02 == null) {
            return;
        }
        long l5 = GokuMuiCombatStats.rollDamage();
        long l6 = GokuMuiDamageBridge.scaledDamage(l5, l2);
        try {
            if (ba.pU == 211 && c_02 == DH23Access.player()) {
                l6 = p_0.d(l6);
            }
        }
        catch (Throwable throwable) {}
        long l7 = 0L;
        try {
            l7 = DH23Access.hp(c_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        DH23Access.damage(c_02, l6);
        if (l7 <= 0L) {
            return;
        }
        try {
            l4 = DH23Access.hp(c_02);
            l3 = l7 > l4 ? l7 - l4 : 0L;
        }
        catch (Throwable throwable) {
            return;
        }
        if (l3 <= 0L) {
            return;
        }
        try {
            if (ba.pU != 211) {
                return;
            }
            if (c_02 != DH23Access.player()) {
                return;
            }
            l4 = GokuMuiDamageBridge.nativeReflect(l3);
            if (l4 <= 0L) {
                return;
            }
            GokuMuiDamageBridge.nativeHit(l4);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long nativeReflect(long l2) throws Exception {
        Object object;
        Object object2;
        Object object3;
        if (rSingleton == null || rStats == null || reflectMethod == null) {
            object3 = Class.forName("a.a.r");
            object2 = Class.forName("a.a.H");
            object = Class.forName("a.a.x");
            Method method = ((Class)object3).getDeclaredMethod("a", new Class[0]);
            Field field = ((Class)object3).getDeclaredField("b");
            Method method2 = ((Class)object).getDeclaredMethod("c", new Class[]{object2, Long.TYPE});
            method.setAccessible(true);
            field.setAccessible(true);
            method2.setAccessible(true);
            rSingleton = method;
            rStats = field;
            reflectMethod = method2;
        }
        if ((object3 = rSingleton.invoke(null, new Object[0])) == null) {
            return 0L;
        }
        object2 = rStats.get(object3);
        if (object2 == null) {
            return 0L;
        }
        if (reflectedStatPercent == null) {
            reflectedStatPercent = object2.getClass().getDeclaredField("xP");
            reflectedStatPercent.setAccessible(true);
        }
        if (reflectedStatPercent.getInt(object2) <= 0) {
            return 0L;
        }
        object = reflectMethod.invoke(null, object2, l2);
        return object instanceof Long ? (Long)object : 0L;
    }

    private static void nativeHit(long l2) throws Exception {
        if (reflectedHitMethod == null) {
            Class<?> clazz = Class.forName("a.a.d");
            Method method = clazz.getDeclaredMethod("a", Integer.TYPE, Long.TYPE, Boolean.TYPE);
            method.setAccessible(true);
            reflectedHitMethod = method;
        }
        reflectedHitMethod.invoke(null, -30119, l2, Boolean.FALSE);
    }
}

