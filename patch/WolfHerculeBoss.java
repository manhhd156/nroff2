/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.bk_0;
import a.c_0;
import a.m;
import a.x_0;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BGAccess;
import patch.BadgeSystem;
import patch.DH23Access;
import patch.GemDailyLimit;
import patch.TailSaveSync;
import patch.WorldBossNativeClock;

public final class WolfHerculeBoss {
    public static final int BOSS_ID = -30117;
    private static final long RESPAWN_MS = 900000L;
    private static final long BOSS_HP = 100000L;
    private static final int HEAD = 394;
    private static final int BODY = 395;
    private static final int LEG = 396;
    private static final int[] MAPS = new int[]{1, 2, 3, 4, 5, 6, 27, 28, 29, 30, 8, 9, 10, 11, 12, 13, 31, 32, 33, 34, 15, 17, 18, 19, 35, 36, 37, 38};
    private static final String[] NAMES = new String[]{"\u0110\u1ed3i hoa c\u00fac", "Thung l\u0169ng tre", "R\u1eebng n\u1ea5m", "R\u1eebng x\u01b0\u01a1ng", "\u0110\u1ea3o Kam\u00ea", "\u0110\u00f4ng Karin", "R\u1eebng Bamboo", "R\u1eebng d\u01b0\u01a1ng x\u1ec9", "Nam Kam\u00ea", "\u0110\u1ea3o Bul\u00f4ng", "\u0110\u1ed3i n\u1ea5m t\u00edm", "Th\u1ecb tr\u1ea5n Moori", "Thung l\u0169ng Nam\u1ebfc", "Thung l\u0169ng Maima", "V\u1ef1c Maima", "\u0110\u1ea3o Guru", "N\u00fai hoa v\u00e0ng", "N\u00fai hoa t\u00edm", "Nam Guru", "\u0110\u00f4ng Nam Guru", "\u0110\u1ed3i hoang", "R\u1eebng nguy\u00ean sinh", "R\u1eebng th\u00f4ng Xayda", "Th\u00e0nh ph\u1ed1 Vegeta", "R\u1eebng c\u1ecd", "R\u1eebng \u0111\u00e1", "Thung l\u0169ng \u0111en", "B\u1edd v\u1ef1c \u0111en"};
    private static boolean registered;
    private static boolean initialized;
    private static boolean alive;
    private static int mapId;
    private static int lastMap;
    private static long respawnAt;
    private static c_0 bossActor;
    private static boolean loaded;
    private static final String SAVE_KEY = "wolf_hercule_world_boss_v1";
    private static final int SAVE_MAGIC = 1464814662;
    private static final int BONE_ID = 460;
    private static final int COUPON_ID = 459;
    private static final int GEM_GROUND_ID = 77;
    private static final int WOLF_ID = -30117;
    private static final long CHAT_DELAY_MS = 850L;
    private static boolean active;
    private static int boneSlot;
    private static int boneX;
    private static int boneY;
    private static int mapAtThrow;
    private static int stage;
    private static long stageAt;
    private static c_0 wolf;

    private WolfHerculeBoss() {
    }

    public static synchronized void tick() {
        WolfHerculeBoss.boneTick();
        WolfHerculeBoss.ensureRegistered();
        WolfHerculeBoss.ensureLoaded();
        try {
            if (DH23Access.player() == null) {
                return;
            }
        }
        catch (Throwable throwable) {
            return;
        }
        long l2 = WorldBossNativeClock.nowMillis();
        if (!initialized) {
            initialized = true;
            WolfHerculeBoss.spawnNew();
            return;
        }
        if (!alive && respawnAt > 0L && l2 >= respawnAt) {
            WolfHerculeBoss.spawnNew();
        }
        WolfHerculeBoss.maintainBossActor();
    }

    private static void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            String string = x_0.b(SAVE_KEY);
            if (string == null || string.length() == 0) {
                return;
            }
            String[] stringArray = string.split("\\|");
            if (stringArray.length < 6 || !"WOLF1".equals(stringArray[0])) {
                return;
            }
            initialized = "1".equals(stringArray[1]);
            alive = "1".equals(stringArray[2]);
            mapId = Integer.parseInt(stringArray[3]);
            lastMap = Integer.parseInt(stringArray[4]);
            respawnAt = Long.parseLong(stringArray[5]);
            bossActor = null;
        }
        catch (Throwable throwable) {
            initialized = false;
            alive = false;
            mapId = -1;
            lastMap = -1;
            respawnAt = 0L;
            bossActor = null;
        }
    }

    private static void saveState() {
        try {
            String string = new StringBuilder().append("WOLF1|").append(initialized ? "1" : "0").append("|").append(alive ? "1" : "0").append("|").append(mapId).append("|").append(lastMap).append("|").append(respawnAt).toString();
            x_0.a(SAVE_KEY, string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensureRegistered() {
        if (registered) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.a.d");
            Class[] classArray = new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE};
            Method method = clazz.getDeclaredMethod("a", classArray);
            method.setAccessible(true);
            Object[] objectArray = new Object[]{-9997, -9997, -30117, 0, 0, 2, "S\u00f3i H\u1eb9c Quyn", 394, 395, 396, 100000L, 1000, 435};
            method.invoke(null, objectArray);
            registered = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized int allowed(int n2, int n3) {
        if (n2 != -30117) {
            return -1;
        }
        WolfHerculeBoss.tick();
        return alive && n3 == mapId ? 1 : 0;
    }

    public static synchronized boolean onDead(c_0 c_02) {
        if (!WolfHerculeBoss.isBossActor(c_02)) {
            return false;
        }
        if (alive) {
            alive = false;
            bossActor = null;
            lastMap = mapId;
            respawnAt = WorldBossNativeClock.nowMillis() + 900000L;
            WolfHerculeBoss.saveState();
            WolfHerculeBoss.announce("S\u00f3i H\u1eb9c Quyn \u0111\u00e3 b\u1ecb h\u1ea1. Boss m\u1edbi s\u1ebd xu\u1ea5t hi\u1ec7n sau 15 ph\u00fat.");
        }
        return true;
    }

    public static boolean isBossActor(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        try {
            return DH23Access.z(c_02) == -30117;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static long damageToPlayer() {
        return 1000L;
    }

    public static long incomingDamage() {
        return 10000L;
    }

    private static void maintainBossActor() {
        c_0 c_02 = WolfHerculeBoss.findBossActor();
        if (c_02 == null) {
            return;
        }
        if (bossActor != c_02) {
            bossActor = c_02;
            try {
                DH23Access.setMaxHp(c_02, 100000L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                DH23Access.setT(c_02, 100000L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                DH23Access.setHp(c_02, 100000L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        try {
            DH23Access.setHead(c_02, 394);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            DH23Access.setBody(c_02, 395);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            DH23Access.setLeg(c_02, 396);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static c_0 findBossActor() {
        try {
            if (am.U == null) {
                return null;
            }
            int n2 = am.U.size();
            for (int i = 0; i < n2; ++i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || DH23Access.z(c_02 = (c_0)e2) != -30117 || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void spawnNew() {
        int n2;
        mapId = n2 = WolfHerculeBoss.chooseMap(lastMap);
        alive = true;
        respawnAt = 0L;
        bossActor = null;
        WolfHerculeBoss.saveState();
        WolfHerculeBoss.announce(new StringBuilder().append("S\u00f3i H\u1eb9c Quyn \u0111\u00e3 xu\u1ea5t hi\u1ec7n t\u1ea1i ").append(WolfHerculeBoss.mapName(n2)).append(".").toString());
    }

    private static int chooseMap(int n2) {
        int n3 = MAPS.length;
        if (n3 == 0) {
            return 1;
        }
        int n4 = WolfHerculeBoss.positiveRandom(n3);
        for (int i = 0; i < n3; ++i) {
            int n5 = MAPS[(n4 + i) % n3];
            if (n5 == n2) continue;
            return n5;
        }
        return MAPS[n4 % n3];
    }

    private static int positiveRandom(int n2) {
        if (n2 <= 0) {
            return 0;
        }
        int n3 = 0;
        try {
            n3 = BGAccess.random(n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n3 < 0) {
            n3 = -n3;
        }
        return n3 % n2;
    }

    private static String mapName(int n2) {
        for (int i = 0; i < MAPS.length && i < NAMES.length; ++i) {
            if (MAPS[i] != n2) continue;
            return NAMES[i];
        }
        return new StringBuilder().append("map").append(n2).toString();
    }

    private static void announce(String string) {
        try {
            BGAccess.announce(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static String append(String string) {
        String string2;
        if (string == null) {
            string = "";
        }
        try {
            WolfHerculeBoss.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            string2 = alive ? WolfHerculeBoss.mapName(mapId) : (respawnAt > 0L ? new StringBuilder().append("h\u1ed3i sinh sau ").append(WolfHerculeBoss.remain(respawnAt)).toString() : "ch\u01b0a xu\u1ea5t hi\u1ec7n");
        }
        catch (Throwable throwable) {
            string2 = "ch\u01b0a xu\u1ea5t hi\u1ec7n";
        }
        return new StringBuilder().append(string).append("\nS\u00f3i H\u1eb9c Quyn - ").append(string2).toString();
    }

    public static int headPart(String string) {
        return string != null && string.startsWith("S\u00f3i H\u1eb9c Quyn") ? 394 : 0;
    }

    private static String remain(long l2) {
        long l3 = l2 - WorldBossNativeClock.nowMillis();
        if (l3 < 0L) {
            l3 = 0L;
        }
        long l4 = (l3 + 999L) / 1000L;
        long l5 = l4 / 60L;
        return l5 > 0L ? new StringBuilder().append(l5).append("p").append(l4).append("s").toString() : new StringBuilder().append(l4 %= 60L).append("s").toString();
    }

    public static synchronized int currentMap() {
        return mapId;
    }

    public static synchronized long respawnAt() {
        return respawnAt;
    }

    public static synchronized boolean isAlive() {
        return alive;
    }

    static {
        mapId = -1;
        lastMap = -1;
        boneSlot = -1;
        mapAtThrow = -1;
    }

    public static synchronized boolean use(Object object, Object object2) {
        if (object2 == null) {
            return false;
        }
        if (WolfHerculeBoss.itemId(object2) != 460) {
            return false;
        }
        try {
            if (active) {
                WolfHerculeBoss.toast("\u0110\u00e3 c\u00f3 m\u1ed9t c\u1ee5c x\u01b0\u01a1ng \u1edf tr\u00ean \u0111\u1ea5t");
                return true;
            }
            c_0 c_02 = WolfHerculeBoss.findWolf();
            if (c_02 == null || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) {
                WolfHerculeBoss.toast("Ch\u1ec9 c\u00f3 th\u1ec3 d\u00f9ng C\u1ee5c x\u01b0\u01a1ng khi \u1edf c\u00f9ng map v\u1edbi S\u00f3i H\u1eb9c Quyn");
                return true;
            }
            c_0 c_03 = DH23Access.player();
            if (c_03 == null) {
                WolfHerculeBoss.toast("Kh\u00f4ng th\u1ec3 n\u00e9m C\u1ee5c x\u01b0\u01a1ng l\u00fac n\u00e0y");
                return true;
            }
            m m2 = new m();
            m2.cp = DH23Access.x(c_03);
            m2.cq = DH23Access.ypos(c_03);
            m2.cI = 1;
            int n2 = BGAccess.drop5(m2, 460, 1, -1, 0);
            if (n2 < 0) {
                WolfHerculeBoss.toast("Kh\u00f4ng th\u1ec3 n\u00e9m C\u1ee5c x\u01b0\u01a1ng \u1edf v\u1ecb tr\u00ed n\u00e0y");
                return true;
            }
            active = true;
            boneSlot = n2;
            boneX = DH23Access.x(c_03);
            boneY = DH23Access.ypos(c_03);
            mapAtThrow = ba.pU;
            stage = 0;
            stageAt = WorldBossNativeClock.nowMillis();
            wolf = c_02;
            WolfHerculeBoss.consumeOne(object, object2);
            return true;
        }
        catch (Throwable throwable) {
            WolfHerculeBoss.clearState(false);
            try {
                WolfHerculeBoss.toast("Kh\u00f4ng th\u1ec3 s\u1eed d\u1ee5ng C\u1ee5c x\u01b0\u01a1ng l\u00fac n\u00e0y");
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
            return true;
        }
    }

    public static synchronized boolean blockPickup(int n2) {
        return active && n2 >= 0 && n2 == boneSlot;
    }

    public static synchronized void boneTick() {
        if (!active) {
            return;
        }
        try {
            if (ba.pU != mapAtThrow) {
                WolfHerculeBoss.removeBoneGround();
                WolfHerculeBoss.clearState(false);
                return;
            }
            c_0 c_02 = wolf;
            if (c_02 == null || !WolfHerculeBoss.isWolf(c_02) || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) {
                wolf = c_02 = WolfHerculeBoss.findWolf();
            }
            if (c_02 == null) {
                WolfHerculeBoss.removeBoneGround();
                WolfHerculeBoss.clearState(false);
                return;
            }
            long l2 = WorldBossNativeClock.nowMillis();
            if (stage == 0) {
                WolfHerculeBoss.moveTowardBone(c_02);
                if (WolfHerculeBoss.nearBone(c_02)) {
                    WolfHerculeBoss.removeBoneGround();
                    try {
                        c_02.a("C\u1ee5c x\u01b0\u01a1ng ngon qu\u00e1");
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    stage = 1;
                    stageAt = l2;
                }
                return;
            }
            if (stage == 1 && l2 - stageAt >= 850L) {
                int n2 = DH23Access.x(c_02);
                int n3 = DH23Access.ypos(c_02);
                WolfHerculeBoss.feedDisappear(c_02);
                BadgeSystem.onWolfSatisfied();
                int n4 = 441 + DH23Access.random(7);
                WolfHerculeBoss.dropAt(n4, 1, n2, n3);
                int n5 = 30 + DH23Access.random(21);
                WolfHerculeBoss.dropAt(77, n5, n2 + 12, n3);
                if (DH23Access.random(100) < 5) {
                    WolfHerculeBoss.couponAt(n2 - 12, n3);
                }
                WolfHerculeBoss.clearState(false);
            }
        }
        catch (Throwable throwable) {
            try {
                WolfHerculeBoss.removeBoneGround();
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
            WolfHerculeBoss.clearState(false);
        }
    }

    private static boolean isWolf(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        try {
            return DH23Access.z(c_02) == -30117;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static c_0 findWolf() {
        try {
            if (am.U == null) {
                return null;
            }
            for (int i = 0; i < am.U.size(); ++i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || !WolfHerculeBoss.isWolf(c_02 = (c_0)e2) || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void moveTowardBone(c_0 c_02) {
        int n2;
        int n3 = DH23Access.x(c_02);
        int n4 = DH23Access.ypos(c_02);
        int n5 = boneX - n3;
        int n6 = boneY - n4;
        if (n5 != 0) {
            DH23Access.setDir(c_02, n5 < 0 ? -1 : 1);
            n2 = Math.min(9, Math.abs(n5));
            DH23Access.setX(c_02, n3 += n5 < 0 ? -n2 : n2);
        }
        if (Math.abs(n6) > 3) {
            n2 = Math.min(5, Math.abs(n6));
            DH23Access.setY(c_02, n4 += n6 < 0 ? -n2 : n2);
        }
    }

    private static boolean nearBone(c_0 c_02) {
        return Math.abs(DH23Access.x(c_02) - boneX) <= 14 && Math.abs(DH23Access.ypos(c_02) - boneY) <= 18;
    }

    private static int itemId(Object object) {
        try {
            Field field = object.getClass().getField("cG");
            return field.getInt(object);
        }
        catch (Throwable throwable) {
            return Integer.MIN_VALUE;
        }
    }

    private static void consumeOne(Object object, Object object2) {
        AnnotatedElement annotatedElement;
        try {
            annotatedElement = object2.getClass().getField("xh");
            int n2 = ((Field)annotatedElement).getInt(object2);
            if (n2 <= 1) {
                Method method = object2.getClass().getMethod("clear", new Class[0]);
                method.invoke(object2, new Object[0]);
            } else {
                ((Field)annotatedElement).setInt(object2, n2 - 1);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            TailSaveSync.commitObject(object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            annotatedElement = Class.forName("a.a.r");
            Object object3 = ((Class)annotatedElement).getMethod("a", new Class[0]).invoke(null, new Object[0]);
            ((Class)annotatedElement).getMethod("fL", new Class[0]).invoke(object3, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void toast(String string) {
        try {
            Class<?> clazz = Class.forName("a.a.E");
            clazz.getMethod("B", String.class).invoke(null, string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int dropAt(int n2, int n3, int n4, int n5) {
        try {
            Class<?> clazz = Class.forName("a.a.h");
            Method method = clazz.getMethod("tm$cdrdDropAt", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            return (Integer)method.invoke(null, n2, n3, n4, n5);
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static int couponAt(int n2, int n3) {
        try {
            Class<?> clazz = Class.forName("a.a.h");
            Method method = clazz.getMethod("tm$cdrdCouponAt", Integer.TYPE, Integer.TYPE);
            return (Integer)method.invoke(null, n2, n3);
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static void removeBoneGround() {
        Object object;
        int n2 = boneSlot;
        if (n2 < 0) {
            return;
        }
        try {
            if (am.V != null) {
                for (int i = am.V.size() - 1; i >= 0; --i) {
                    object = am.V.elementAt(i);
                    if (!(object instanceof bk_0) || ((bk_0)object).qW != n2) continue;
                    am.V.o(i);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            Class<?> clazz = Class.forName("a.a.h");
            object = clazz.getDeclaredMethod("an", Integer.TYPE);
            ((Method)object).setAccessible(true);
            ((Method)object).invoke(null, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            GemDailyLimit.onGroundRemoved(n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        boneSlot = -1;
    }

    private static void removeWolfActor(c_0 c_02) {
        try {
            if (am.U == null) {
                return;
            }
            for (int i = am.U.size() - 1; i >= 0; --i) {
                Object e2 = am.U.elementAt(i);
                if (e2 != c_02 && (!(e2 instanceof c_0) || !WolfHerculeBoss.isWolf((c_0)e2))) continue;
                am.U.o(i);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void feedDisappear(c_0 c_02) {
        long l2 = WorldBossNativeClock.nowMillis();
        int n2 = ba.pU;
        WolfHerculeBoss.removeWolfActor(c_02);
        try {
            DH23Access.setAlive(c_02, false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            Class<?> clazz = Class.forName("patch.WolfHerculeBoss");
            Field field = clazz.getDeclaredField("alive");
            Field field2 = clazz.getDeclaredField("bossActor");
            Field field3 = clazz.getDeclaredField("mapId");
            Field field4 = clazz.getDeclaredField("lastMap");
            Field field5 = clazz.getDeclaredField("respawnAt");
            field.setAccessible(true);
            field2.setAccessible(true);
            field3.setAccessible(true);
            field4.setAccessible(true);
            field5.setAccessible(true);
            int n3 = field3.getInt(null);
            if (n3 < 0) {
                n3 = n2;
            }
            field.setBoolean(null, false);
            field2.set(null, null);
            field4.setInt(null, n3);
            field5.setLong(null, l2 + 900000L);
            Method method = clazz.getDeclaredMethod("saveState", new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void clearState(boolean bl2) {
        if (bl2) {
            try {
                WolfHerculeBoss.removeBoneGround();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        active = false;
        boneSlot = -1;
        boneY = 0;
        boneX = 0;
        mapAtThrow = -1;
        stage = 0;
        stageAt = 0L;
        wolf = null;
    }
}

