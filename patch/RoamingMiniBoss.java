/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.DH23Access;
import patch.OfflineZone;
import patch.RoamingMiniBossMapGuard;
import patch.WorldBossNativeClock;

public final class RoamingMiniBoss {
    public static final int THIEF_ID = -30365;
    public static final int ODO_ID = -30366;
    private static final long ROLL_DELAY = 30000L;
    private static final long LIFE_MS = 300000L;
    private static final long THIEF_STEAL_CD = 500L;
    private static final long STOLEN_CAP = 10000000000L;
    private static final long ODO_REGEN_CD = 30000L;
    private static final long THIEF_HP = 100L;
    private static final long ODO_HP = 500000L;
    private static final int[][] THIEF_SKILLS = new int[][]{{6, 3, 50000, 100}};
    private static final int[][] ODO_SKILLS = new int[][]{{8, 1, 30000, 100}};
    private static boolean registered;
    private static int thiefTemplateIndex;
    private static int odoTemplateIndex;
    private static int contextMap;
    private static int contextZone;
    private static long contextEnteredAt;
    private static boolean contextRolled;
    private static boolean active;
    private static int activeId;
    private static int spawnMap;
    private static int spawnZone;
    private static long spawnedAt;
    private static long expiresAt;
    private static long storedHp;
    private static c_0 bossActor;
    private static int serial;
    private static long stolenGold;
    private static long lastStealAt;
    private static long lastSmellAt;
    private static int nextSmellDelay;
    private static long lastRegenAt;

    private RoamingMiniBoss() {
    }

    public static synchronized void tick() {
        c_0 c_02;
        RoamingMiniBoss.ensureRegistered();
        try {
            c_02 = DH23Access.player();
        }
        catch (Throwable throwable) {
            return;
        }
        if (c_02 == null) {
            return;
        }
        long l2 = WorldBossNativeClock.nowMillis();
        int n2 = RoamingMiniBoss.currentMap();
        int n3 = RoamingMiniBoss.currentZone();
        if (n2 < 0 || n3 < 0) {
            return;
        }
        if (n2 != contextMap || n3 != contextZone) {
            RoamingMiniBoss.rememberLoadedHp();
            contextMap = n2;
            contextZone = n3;
            contextEnteredAt = l2;
            contextRolled = false;
            bossActor = null;
        }
        if (active) {
            if (l2 >= expiresAt) {
                RoamingMiniBoss.expireWithoutReward();
                return;
            }
            if (n2 == spawnMap && n3 == spawnZone) {
                RoamingMiniBoss.maintainActor();
                if (bossActor != null) {
                    if (activeId == -30365) {
                        RoamingMiniBoss.thiefTick(c_02, l2);
                    } else if (activeId == -30366) {
                        RoamingMiniBoss.odoTick(c_02, l2);
                    }
                }
            }
            return;
        }
        if (!contextRolled && l2 - contextEnteredAt >= 30000L) {
            contextRolled = true;
            if (RoamingMiniBossMapGuard.guardedRoll(100) < 5) {
                RoamingMiniBoss.spawn(RoamingMiniBoss.activeChoice(), n2, n3, l2);
            }
        }
    }

    public static synchronized int allowed(int n2, int n3) {
        if (!RoamingMiniBoss.isMiniId(n2)) {
            return -1;
        }
        RoamingMiniBoss.tick();
        if (!active || activeId != n2 || spawnMap != n3) {
            return 0;
        }
        return RoamingMiniBoss.currentMap() == spawnMap && RoamingMiniBoss.currentZone() == spawnZone ? 1 : 0;
    }

    public static synchronized boolean onDead(c_0 c_02) {
        if (!RoamingMiniBoss.isMiniActor(c_02)) {
            return false;
        }
        if (!active || c_02 == null || RoamingMiniBoss.safeId(c_02) != activeId) {
            return true;
        }
        int n2 = activeId;
        active = false;
        bossActor = null;
        storedHp = 0L;
        expiresAt = 0L;
        try {
            if (n2 == -30365) {
                RoamingMiniBoss.thiefReward(c_02);
            } else if (n2 == -30366) {
                RoamingMiniBoss.odoReward(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static boolean isMiniId(int n2) {
        return n2 == -30365 || n2 == -30366;
    }

    public static boolean isMiniActor(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        try {
            return RoamingMiniBoss.isMiniId(DH23Access.z(c_02));
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static long adjustIncomingDamage(long l2, c_0 c_02) {
        if (l2 <= 0L || c_02 == null) {
            return l2;
        }
        int n2 = RoamingMiniBoss.safeId(c_02);
        if (n2 == -30365) {
            return 1L;
        }
        if (n2 == -30366) {
            return 50000L;
        }
        return l2;
    }

    public static long adjustDamage(long l2, int n2, c_0 c_02) {
        if (n2 == -30365) {
            return 1L;
        }
        if (n2 == -30366) {
            return 1000L;
        }
        return l2;
    }

    private static void spawn(int n2, int n3, int n4, long l2) {
        active = true;
        activeId = n2;
        spawnMap = n3;
        spawnZone = n4;
        spawnedAt = l2;
        expiresAt = l2 + 300000L;
        storedHp = n2 == -30365 ? 100L : 500000L;
        bossActor = null;
        serial = 1 + RoamingMiniBoss.positiveRandom(49);
        stolenGold = 0L;
        lastStealAt = 0L;
        lastSmellAt = l2;
        nextSmellDelay = 3000 + RoamingMiniBoss.positiveRandom(2001);
        lastRegenAt = l2;
    }

    private static int activeChoice() {
        return RoamingMiniBoss.positiveRandom(2) == 0 ? -30365 : -30366;
    }

    private static void maintainActor() {
        long l2;
        c_0 c_02 = RoamingMiniBoss.findActiveActor();
        if (c_02 == null) {
            bossActor = null;
            return;
        }
        if (c_02 != bossActor) {
            long l3;
            bossActor = c_02;
            l2 = activeId == -30365 ? 100L : 500000L;
            long l4 = l3 = storedHp > 0L ? storedHp : l2;
            if (l3 > l2) {
                l3 = l2;
            }
            if (l3 < 1L) {
                l3 = 1L;
            }
            try {
                DH23Access.setMaxHp(c_02, l2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                DH23Access.setT(c_02, l2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                DH23Access.setHp(c_02, l3);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                if (activeId == -30365) {
                    DH23Access.setHead(c_02, 201);
                    DH23Access.setBody(c_02, 202);
                    DH23Access.setLeg(c_02, 203);
                    DH23Access.setName(c_02, "\u0102n Tr\u1ed9m " + serial);
                } else {
                    DH23Access.setHead(c_02, 400);
                    DH23Access.setBody(c_02, 401);
                    DH23Access.setLeg(c_02, 402);
                    DH23Access.setName(c_02, "\u1ede D\u01a1 " + serial);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        try {
            l2 = DH23Access.hp(c_02);
            if (l2 > 0L) {
                storedHp = l2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void rememberLoadedHp() {
        if (!active || bossActor == null) {
            return;
        }
        try {
            long l2 = DH23Access.hp(bossActor);
            if (l2 > 0L) {
                storedHp = l2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static c_0 findActiveActor() {
        if (!active || am.U == null) {
            return null;
        }
        try {
            int n2 = am.U.size();
            for (int i = 0; i < n2; ++i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || RoamingMiniBoss.safeId(c_02 = (c_0)e2) != activeId || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void thiefTick(c_0 c_02, long l2) {
        long l3;
        if (bossActor == null || stolenGold >= 10000000000L) {
            return;
        }
        if (l2 - lastStealAt < 500L) {
            return;
        }
        if (!RoamingMiniBoss.within(bossActor, c_02, 40)) {
            return;
        }
        Object object = RoamingMiniBoss.currentSave();
        if (object == null) {
            return;
        }
        long l4 = RoamingMiniBoss.getLongField(object, "bS", 0L);
        if (l4 >= 1000000000L) {
            l3 = 4000L + (long)RoamingMiniBoss.positiveRandom(1001);
        } else if (l4 >= 2000000L) {
            l3 = 200000L + (long)RoamingMiniBoss.positiveRandom(800001);
        } else if (l4 >= 1000000L) {
            l3 = 1000L + (long)RoamingMiniBoss.positiveRandom(1001);
        } else {
            return;
        }
        long l5 = 10000000000L - stolenGold;
        if (l3 > l4) {
            l3 = l4;
        }
        if (l3 > l5) {
            l3 = l5;
        }
        if (l3 <= 0L) {
            return;
        }
        long l6 = l4 - l3;
        RoamingMiniBoss.setLongField(object, "bS", l6);
        stolenGold += l3;
        lastStealAt = l2;
        RoamingMiniBoss.syncGold(object, c_02, l6);
        try {
            bossActor.a("Haha \u0111\u00e3 tr\u1ed9m \u0111\u01b0\u1ee3c " + RoamingMiniBoss.money(stolenGold) + " V\u00e0ng");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void odoTick(c_0 c_02, long l2) {
        long l3;
        long l4;
        if (bossActor == null) {
            return;
        }
        if (l2 - lastSmellAt >= (long)nextSmellDelay) {
            lastSmellAt = l2;
            nextSmellDelay = 3000 + RoamingMiniBoss.positiveRandom(2001);
            if (RoamingMiniBoss.within(bossActor, c_02, 200)) {
                try {
                    l4 = DH23Access.maxHp(c_02);
                    l3 = DH23Access.hp(c_02);
                    long l5 = l4 * 10L / 100L;
                    if (l5 >= l3) {
                        l5 = l3 - 1L;
                    }
                    if (l5 > 0L) {
                        DH23Access.damage(c_02, l5);
                    }
                    bossActor.a("B\u00f9m B\u00f9m");
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        if (l2 - lastRegenAt >= 30000L) {
            lastRegenAt = l2;
            try {
                l4 = 500000L;
                l3 = DH23Access.hp(bossActor);
                int n2 = 10 + RoamingMiniBoss.positiveRandom(11);
                long l6 = l4 * (long)n2 / 100L;
                long l7 = l3 + l6;
                if (l7 > l4) {
                    l7 = l4;
                }
                if (l7 > 0L) {
                    DH23Access.setHp(bossActor, l7);
                    storedHp = l7;
                }
                bossActor.a("M\u00f9i C\u1ee7a C\u00e1c Ng\u01b0\u01a1i Th\u01a1m Qu\u00e1!! HAHA");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void thiefReward(c_0 c_02) {
        int n2 = RoamingMiniBoss.safeX(c_02);
        int n3 = RoamingMiniBoss.safeY(c_02);
        if (stolenGold > 0L) {
            long l2 = stolenGold * 8L / 10L;
            long l3 = l2 / 5L;
            if (l3 > Integer.MAX_VALUE) {
                l3 = Integer.MAX_VALUE;
            }
            for (int i = 0; i < 5; ++i) {
                RoamingMiniBoss.safeDrop(190, (int)l3, n2 + i * 3, n3);
            }
            RoamingMiniBoss.safeDrop(1591, 1, n2 - 8, n3);
            RoamingMiniBoss.safeDrop(1594, 1, n2 + 8, n3);
        }
    }

    private static void odoReward(c_0 c_02) {
        int n2 = RoamingMiniBoss.safeX(c_02);
        int n3 = RoamingMiniBoss.safeY(c_02);
        RoamingMiniBoss.safeDrop(441 + DH23Access.random(7), 1, n2 - 8, n3);
        RoamingMiniBoss.safeDrop(441 + DH23Access.random(7), 1, n2 + 8, n3);
    }

    private static void expireWithoutReward() {
        active = false;
        storedHp = 0L;
        expiresAt = 0L;
        c_0 c_02 = bossActor != null ? bossActor : RoamingMiniBoss.findAnyMiniActor();
        bossActor = null;
        if (c_02 != null) {
            RoamingMiniBoss.removeActor(c_02);
        }
    }

    private static c_0 findAnyMiniActor() {
        if (am.U == null) {
            return null;
        }
        try {
            for (int i = 0; i < am.U.size(); ++i) {
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || !RoamingMiniBoss.isMiniActor((c_0)e2)) continue;
                return (c_0)e2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void removeActor(c_0 c_02) {
        try {
            DH23Access.setAlive(c_02, false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            O o = am.U;
            if (o == null) {
                return;
            }
            for (int i = o.size() - 1; i >= 0; --i) {
                Object e2 = o.elementAt(i);
                if (e2 != c_02 && (!(e2 instanceof c_0) || !RoamingMiniBoss.isMiniActor((c_0)e2))) continue;
                o.o(i);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean within(c_0 c_02, c_0 c_03, int n2) {
        if (c_02 == null || c_03 == null) {
            return false;
        }
        try {
            long l2 = (long)DH23Access.x(c_02) - (long)DH23Access.x(c_03);
            long l3 = (long)DH23Access.ypos(c_02) - (long)DH23Access.ypos(c_03);
            return l2 * l2 + l3 * l3 <= (long)n2 * (long)n2;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static Object currentSave() {
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Method method = clazz.getDeclaredMethod("a", new Class[0]);
            method.setAccessible(true);
            Object object = method.invoke(null, new Object[0]);
            if (object == null) {
                return null;
            }
            Field field = clazz.getField("b");
            return field.get(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void syncGold(Object object, c_0 c_02, long l2) {
        try {
            if (c_02 != null) {
                RoamingMiniBoss.setTypedField(c_02, "l", Long.TYPE, l2);
                RoamingMiniBoss.setTypedField(c_02, "e", String.class, String.valueOf(l2));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            Class<?> clazz = Class.forName("a.a.K");
            Method[] methodArray = clazz.getDeclaredMethods();
            for (int i = 0; i < methodArray.length; ++i) {
                Class<?>[] classArray;
                Method method = methodArray[i];
                if (!"i".equals(method.getName()) || (classArray = method.getParameterTypes()).length != 1 || !classArray[0].isInstance(object)) continue;
                method.setAccessible(true);
                method.invoke(null, object);
                break;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long getLongField(Object object, String string, long l2) {
        if (object == null) {
            return l2;
        }
        try {
            for (Class<?> clazz = object.getClass(); clazz != null; clazz = clazz.getSuperclass()) {
                Field[] fieldArray = clazz.getDeclaredFields();
                for (int i = 0; i < fieldArray.length; ++i) {
                    Field field = fieldArray[i];
                    if (!string.equals(field.getName()) || field.getType() != Long.TYPE) continue;
                    field.setAccessible(true);
                    return field.getLong(object);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return l2;
    }

    private static void setLongField(Object object, String string, long l2) {
        if (object == null) {
            return;
        }
        try {
            for (Class<?> clazz = object.getClass(); clazz != null; clazz = clazz.getSuperclass()) {
                Field[] fieldArray = clazz.getDeclaredFields();
                for (int i = 0; i < fieldArray.length; ++i) {
                    Field field = fieldArray[i];
                    if (!string.equals(field.getName()) || field.getType() != Long.TYPE) continue;
                    field.setAccessible(true);
                    field.setLong(object, l2);
                    return;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setTypedField(Object object, String string, Class<?> clazz, Object object2) {
        if (object == null) {
            return;
        }
        try {
            for (Class<?> clazz2 = object.getClass(); clazz2 != null; clazz2 = clazz2.getSuperclass()) {
                Field[] fieldArray = clazz2.getDeclaredFields();
                for (int i = 0; i < fieldArray.length; ++i) {
                    Field field = fieldArray[i];
                    if (!string.equals(field.getName()) || field.getType() != clazz) continue;
                    field.setAccessible(true);
                    field.set(object, object2);
                    return;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static String money(long l2) {
        try {
            Class<?> clazz = Class.forName("a.af");
            Method method = clazz.getDeclaredMethod("d", Long.TYPE);
            method.setAccessible(true);
            Object object = method.invoke(null, l2);
            if (object != null) {
                return String.valueOf(object);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return String.valueOf(l2);
    }

    private static void safeDrop(int n2, int n3, int n4, int n5) {
        if (n3 <= 0) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.a.h");
            Method method = clazz.getDeclaredMethod("tm$cdrdDropAt", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            method.setAccessible(true);
            method.invoke(null, n2, n3, n4, n5);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int safeX(c_0 c_02) {
        try {
            return DH23Access.x(c_02);
        }
        catch (Throwable throwable) {
            return 100;
        }
    }

    private static int safeY(c_0 c_02) {
        try {
            return DH23Access.ypos(c_02);
        }
        catch (Throwable throwable) {
            return 100;
        }
    }

    private static int safeId(c_0 c_02) {
        try {
            return DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static int currentMap() {
        try {
            return ba.pU;
        }
        catch (Throwable throwable) {
            try {
                return OfflineZone.currentMap();
            }
            catch (Throwable throwable2) {
                return -1;
            }
        }
    }

    private static int currentZone() {
        try {
            return OfflineZone.current();
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static int positiveRandom(int n2) {
        int n3;
        if (n2 <= 1) {
            return 0;
        }
        try {
            n3 = DH23Access.random(n2);
        }
        catch (Throwable throwable) {
            n3 = 0;
        }
        if (n3 == Integer.MIN_VALUE) {
            n3 = 0;
        }
        if (n3 < 0) {
            n3 = -n3;
        }
        return n3 % n2;
    }

    private static void ensureRegistered() {
        if (registered) {
            return;
        }
        try {
            thiefTemplateIndex = RoamingMiniBoss.configureTemplate(-30365, THIEF_SKILLS);
            if (thiefTemplateIndex < 0) {
                RoamingMiniBoss.registerTemplate(-30365, "\u0102n Tr\u1ed9m", 201, 202, 203, 100L, 1, 435);
                thiefTemplateIndex = RoamingMiniBoss.configureTemplate(-30365, THIEF_SKILLS);
            }
            if ((odoTemplateIndex = RoamingMiniBoss.configureTemplate(-30366, ODO_SKILLS)) < 0) {
                RoamingMiniBoss.registerTemplate(-30366, "\u1ede D\u01a1", 400, 401, 402, 500000L, 1000, 435);
                odoTemplateIndex = RoamingMiniBoss.configureTemplate(-30366, ODO_SKILLS);
            }
            registered = thiefTemplateIndex >= 0 && odoTemplateIndex >= 0;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void registerTemplate(int n2, String string, int n3, int n4, int n5, long l2, int n6, int n7) throws Exception {
        Class<?> clazz = Class.forName("a.a.d");
        Class[] classArray = new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE};
        Method method = clazz.getDeclaredMethod("a", classArray);
        method.setAccessible(true);
        Object[] objectArray = new Object[]{-9999, -9999, n2, 0, 0, 2, string, n3, n4, n5, l2, n6, n7};
        method.invoke(null, objectArray);
    }

    private static int configureTemplate(int n2, int[][] nArray) throws Exception {
        Class<?> clazz = Class.forName("a.a.d");
        Field field = clazz.getDeclaredField("a");
        field.setAccessible(true);
        Object[] objectArray = (Object[])field.get(null);
        if (objectArray == null) {
            return -1;
        }
        for (int i = 0; i < objectArray.length; ++i) {
            Object object = objectArray[i];
            if (object == null) continue;
            Class<?> clazz2 = object.getClass();
            Field field2 = clazz2.getDeclaredField("vN");
            field2.setAccessible(true);
            if (field2.getInt(object) != n2) continue;
            Field field3 = clazz2.getDeclaredField("F");
            Field field4 = clazz2.getDeclaredField("h");
            Field field5 = clazz2.getDeclaredField("vK");
            field3.setAccessible(true);
            field4.setAccessible(true);
            field5.setAccessible(true);
            field3.set(object, nArray);
            field4.set(object, new long[nArray.length]);
            return field5.getInt(object);
        }
        return -1;
    }

    static {
        thiefTemplateIndex = -1;
        odoTemplateIndex = -1;
        contextMap = Integer.MIN_VALUE;
        contextZone = Integer.MIN_VALUE;
        spawnMap = -1;
        spawnZone = -1;
    }
}

