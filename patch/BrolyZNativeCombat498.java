/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BossStateDamageBridge;
import patch.BrolyZBattleStats215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;

public final class BrolyZNativeCombat498 {
    private static boolean reflecting;
    private static boolean scanned;
    private static Method session;
    private static Method dodge;
    private static Method absorbKi;
    private static Method reducePercent;
    private static Method reduceOption;
    private static Method hasOption;
    private static Method globalMitigation;
    private static Method calculateReflect;
    private static Method nativeMobHit;
    private static Field playerStats;
    private static Field nativeArmor;

    private BrolyZNativeCombat498() {
    }

    public static void damage(c_0 c_02, long l2) {
        BrolyZNativeCombat498.damageInternal(c_02, l2, false);
    }

    public static void damageRanged(c_0 c_02, long l2) {
        BrolyZNativeCombat498.damageInternal(c_02, l2, true);
    }

    private static Method pick(Class clazz, String string, Class clazz2, Class[] classArray) {
        Method[] methodArray = clazz.getDeclaredMethods();
        for (int i = 0; i < methodArray.length; ++i) {
            Class<?>[] classArray2;
            Method method = methodArray[i];
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != classArray.length) continue;
            boolean bl2 = true;
            for (int j = 0; j < classArray2.length; ++j) {
                if (classArray2[j] == classArray[j]) continue;
                bl2 = false;
                break;
            }
            if (!bl2) continue;
            method.setAccessible(true);
            return method;
        }
        throw new IllegalStateException("Missing native method: " + clazz.getName() + "." + string);
    }

    private static synchronized void init() {
        if (scanned) {
            return;
        }
        scanned = true;
        try {
            Class<?> clazz = Class.forName("a.a.H");
            Class<?> clazz2 = Class.forName("a.a.r");
            Class<?> clazz3 = Class.forName("a.a.x");
            Class<?> clazz4 = Class.forName("a.a.P");
            Class<?> clazz5 = Class.forName("a.a.d");
            Class[] classArray = new Class[]{clazz, Long.TYPE};
            session = BrolyZNativeCombat498.pick(clazz2, "a", clazz2, new Class[0]);
            Field[] fieldArray = clazz2.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                if (!fieldArray[i].getName().equals("b") || fieldArray[i].getType() != clazz) continue;
                playerStats = fieldArray[i];
                playerStats.setAccessible(true);
                break;
            }
            if (playerStats == null) {
                throw new IllegalStateException("Missing player stats field");
            }
            dodge = BrolyZNativeCombat498.pick(Class.forName("patch.KakarotSetBonus"), "dodgeForTarget", Boolean.TYPE, new Class[]{clazz, c_0.class});
            absorbKi = BrolyZNativeCombat498.pick(clazz3, "b", Boolean.TYPE, classArray);
            reducePercent = BrolyZNativeCombat498.pick(clazz3, "b", Long.TYPE, classArray);
            reduceOption = BrolyZNativeCombat498.pick(clazz3, "e", Long.TYPE, classArray);
            hasOption = BrolyZNativeCombat498.pick(clazz3, "h", Boolean.TYPE, new Class[]{clazz, Integer.TYPE});
            calculateReflect = BrolyZNativeCombat498.pick(clazz3, "c", Long.TYPE, classArray);
            globalMitigation = BrolyZNativeCombat498.pick(clazz4, "d", Long.TYPE, new Class[]{Long.TYPE});
            nativeMobHit = BrolyZNativeCombat498.pick(clazz5, "a", Boolean.TYPE, new Class[]{Integer.TYPE, Long.TYPE, Boolean.TYPE});
            Field[] fieldArray2 = c_0.class.getDeclaredFields();
            for (int i = 0; i < fieldArray2.length; ++i) {
                Field field = fieldArray2[i];
                if (!field.getName().equals("g") || field.getType() != Long.TYPE) continue;
                field.setAccessible(true);
                nativeArmor = field;
                break;
            }
        }
        catch (Throwable throwable) {
            session = null;
        }
    }

    private static Object stats() {
        try {
            BrolyZNativeCombat498.init();
            if (session == null || playerStats == null) {
                return null;
            }
            Object object = session.invoke(null, new Object[0]);
            return object == null ? null : playerStats.get(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean bool(Method method, Object[] objectArray) throws Exception {
        return (Boolean)method.invoke(null, objectArray);
    }

    private static long value(Method method, Object[] objectArray) throws Exception {
        return (Long)method.invoke(null, objectArray);
    }

    private static boolean option(Object object, int n2) throws Exception {
        return BrolyZNativeCombat498.bool(hasOption, new Object[]{object, new Integer(n2)});
    }

    private static void damageInternal(c_0 c_02, long l2, boolean bl2) {
        long l3;
        long l4;
        if (c_02 == null || l2 <= 0L || !DH23Access.alive(c_02)) {
            return;
        }
        if (ba.pU != 215 || !BrolyZWorldBoss215.hasActor() || c_02 != DH23Access.player()) {
            DH23Access.damage(c_02, l2);
            return;
        }
        Object object = BrolyZNativeCombat498.stats();
        if (object == null) {
            DH23Access.damage(c_02, l2);
            return;
        }
        long l5 = l2;
        try {
            if (BrolyZNativeCombat498.bool(dodge, new Object[]{object, c_02})) {
                return;
            }
            if (bl2 && BrolyZNativeCombat498.bool(absorbKi, new Object[]{object, new Long(l2)})) {
                return;
            }
            l5 = BrolyZNativeCombat498.value(reducePercent, new Object[]{object, new Long(l5)});
            if (nativeArmor != null) {
                l5 -= nativeArmor.getLong(c_02);
            }
            l5 = BrolyZNativeCombat498.value(reduceOption, new Object[]{object, new Long(l5)});
            if (BrolyZNativeCombat498.option(object, 638)) {
                l5 /= 10L;
            }
            if (BrolyZNativeCombat498.option(object, 215)) {
                l5 /= 2L;
            }
            l5 = BrolyZNativeCombat498.value(globalMitigation, new Object[]{new Long(Math.max(1L, l5))});
        }
        catch (Throwable throwable) {
            l5 = l2;
        }
        if (l5 < 1L) {
            l5 = 1L;
        }
        if ((l4 = DH23Access.hp(c_02)) <= 0L) {
            return;
        }
        try {
            if (BrolyZNativeCombat498.option(object, 217) && l5 >= l4 && l4 > 1L) {
                l5 = l4 - 1L;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (l5 <= 0L) {
            return;
        }
        DH23Access.damage(c_02, l5);
        long l6 = DH23Access.hp(c_02);
        long l7 = l3 = l4 > l6 ? l4 - l6 : 0L;
        if (l3 > 0L) {
            BrolyZNativeCombat498.reflect(object, l3);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static synchronized void reflect(Object object, long l2) {
        long l3;
        if (reflecting || l2 <= 0L) {
            return;
        }
        c_0 c_02 = BrolyZWorldBoss215.actorForHud();
        if (c_02 == null || !BrolyZWorldBoss215.isBossActor(c_02) || !DH23Access.alive(c_02)) {
            return;
        }
        try {
            l3 = BrolyZNativeCombat498.value(calculateReflect, new Object[]{object, new Long(l2)});
        }
        catch (Throwable throwable) {
            return;
        }
        if (l3 <= 0L) {
            return;
        }
        reflecting = true;
        try {
            long l4;
            boolean bl2 = false;
            try {
                bl2 = BrolyZNativeCombat498.bool(nativeMobHit, new Object[]{new Integer(DH23Access.id(c_02)), new Long(l3), Boolean.FALSE});
            }
            catch (Throwable throwable) {
                bl2 = false;
            }
            if (!bl2 && DH23Access.alive(c_02) && (l4 = BrolyZBattleStats215.reduceIncoming(l3, c_02)) > 0L) {
                DH23Access.damage(c_02, l4);
                BossStateDamageBridge.onActorDamaged(c_02);
                if (DH23Access.hp(c_02) <= 0L) {
                    BrolyZWorldBoss215.onBossDead(c_02);
                }
            }
        }
        finally {
            reflecting = false;
        }
    }
}

