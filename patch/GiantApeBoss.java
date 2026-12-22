/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.c_0;
import a.m;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BGAccess;
import patch.DH23Access;
import patch.WorldBossNativeClock;

public final class GiantApeBoss {
    public static final int BOSS_ID = -30116;
    private static final long RESPAWN_MS = 2400000L;
    private static final long BOSS_HP = 100L;
    private static final int HEAD = 198;
    private static final int BODY = 193;
    private static final int LEG = 194;
    private static final int TAIL_ITEM = 1045;
    private static final int[] MAPS = new int[]{0, 1, 2, 3, 4, 5, 6, 27, 28, 29, 30, 7, 8, 9, 10, 11, 12, 13, 31, 32, 33, 34, 14, 15, 16, 17, 18, 19, 35, 36, 37, 38};
    private static final String[] NAMES = new String[]{"L\u00e0ng Aru", "\u0110\u1ed3i hoa c\u00fac", "Thung l\u0169ng tre", "R\u1eebng n\u1ea5m", "R\u1eebng x\u01b0\u01a1ng", "\u0110\u1ea3o Kam\u00ea", "\u0110\u00f4ng Karin", "R\u1eebng Bamboo", "R\u1eebng d\u01b0\u01a1ng x\u1ec9", "Nam Kam\u00ea", "\u0110\u1ea3o Bul\u00f4ng", "L\u00e0ng Mori", "\u0110\u1ed3i n\u1ea5m t\u00edm", "Th\u1ecb tr\u1ea5n Moori", "Thung l\u0169ng Namec", "Thung l\u0169ng Maima", "V\u1ef1c Maima", "\u0110\u1ea3o Guru", "N\u00fai hoa v\u00e0ng", "N\u00fai hoa t\u00edm", "Nam Guru", "\u0110\u00f4ng Nam Guru", "L\u00e0ng Kakarot", "\u0110\u1ed3i hoang", "L\u00e0ng Plant", "R\u1eebng nguy\u00ean sinh", "R\u1eebng th\u00f4ng Xayda", "Th\u00e0nh ph\u1ed1 Vegeta", "R\u1eebng c\u1ecd", "R\u1eebng \u0111\u00e1", "Thung l\u0169ng \u0111en", "B\u1edd v\u1ef1c \u0111en"};
    private static boolean registered;
    private static boolean initialized;
    private static boolean alive;
    private static int mapId;
    private static int lastMap;
    private static long respawnAt;
    private static c_0 bossActor;

    private GiantApeBoss() {
    }

    public static synchronized void tick() {
        GiantApeBoss.ensureRegistered();
        try {
            if (DH23Access.player() == null) {
                return;
            }
        }
        catch (Throwable throwable) {
            return;
        }
        if (alive && mapId == 5) {
            GiantApeBoss.spawnNew();
            return;
        }
        long l2 = WorldBossNativeClock.nowMillis();
        if (!initialized) {
            initialized = true;
            GiantApeBoss.spawnNew();
            return;
        }
        if (!alive && respawnAt > 0L && l2 >= respawnAt) {
            GiantApeBoss.spawnNew();
        }
        GiantApeBoss.maintainBossActor();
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
            Object[] objectArray = new Object[]{-9998, -9998, -30116, 0, 0, 2, "Kh\u1ec9 \u0110\u1ed9t", 198, 193, 194, 100L, 1000000, 700};
            method.invoke(null, objectArray);
            registered = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized int allowed(int n2, int n3) {
        if (n2 != -30116) {
            return -1;
        }
        GiantApeBoss.tick();
        return alive && n3 == mapId ? 1 : 0;
    }

    public static synchronized boolean onDead(c_0 c_02) {
        if (!GiantApeBoss.isBossActor(c_02)) {
            return false;
        }
        if (alive) {
            try {
                m m2 = new m();
                m2.cp = DH23Access.x(c_02);
                m2.cq = DH23Access.ypos(c_02);
                m2.cI = 1;
                int n2 = 1 + GiantApeBoss.positiveRandom(2);
                BGAccess.drop5(m2, 1045, n2, -1, 0);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            alive = false;
            bossActor = null;
            lastMap = mapId;
            respawnAt = WorldBossNativeClock.nowMillis() + 2400000L;
            GiantApeBoss.announce("Kh\u1ec9 \u0110\u1ed9t \u0111\u00e3 b\u1ecb ti\u00eau di\u1ec7t. Boss m\u1edbi s\u1ebd xu\u1ea5t hi\u1ec7n sau 40 ph\u00fat.");
        }
        return true;
    }

    public static boolean isBossActor(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        try {
            return DH23Access.z(c_02) == -30116;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static long damageToPlayer(c_0 c_02) {
        long l2 = 0L;
        try {
            if (c_02 != null) {
                l2 = DH23Access.maxHp(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (l2 <= 0L) {
            return 1L;
        }
        long l3 = l2 * 3L / 100L;
        return l3 > 0L ? l3 : 1L;
    }

    private static void maintainBossActor() {
        c_0 c_02 = GiantApeBoss.findBossActor();
        if (c_02 == null) {
            return;
        }
        if (bossActor != c_02) {
            bossActor = c_02;
            try {
                DH23Access.setMaxHp(c_02, 100L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                DH23Access.setT(c_02, 100L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                DH23Access.setHp(c_02, 100L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        try {
            DH23Access.setHead(c_02, 198);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            DH23Access.setBody(c_02, 193);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            DH23Access.setLeg(c_02, 194);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        GiantApeBoss.setTransformFlag(c_02);
    }

    private static c_0 findBossActor() {
        try {
            if (am.U == null) {
                return null;
            }
            for (int i = 0; i < am.U.size(); ++i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || DH23Access.z(c_02 = (c_0)e2) != -30116 || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void setTransformFlag(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            Field[] fieldArray = c_02.getClass().getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"n".equals(field.getName()) || field.getType() != Integer.TYPE) continue;
                field.setAccessible(true);
                field.setInt(c_02, 1);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void spawnNew() {
        int n2;
        mapId = n2 = GiantApeBoss.chooseMap(lastMap);
        alive = true;
        respawnAt = 0L;
        bossActor = null;
        GiantApeBoss.announce("Kh\u1ec9 \u0110\u1ed9t \u0111\u00e3 xu\u1ea5t hi\u1ec7n t\u1ea1i " + GiantApeBoss.mapName(n2) + ".");
    }

    private static int chooseMap(int n2) {
        int n3 = MAPS.length;
        if (n3 == 0) {
            return 0;
        }
        int n4 = GiantApeBoss.positiveRandom(n3);
        for (int i = 0; i < n3; ++i) {
            int n5 = MAPS[(n4 + i) % n3];
            if (n5 == 5 || n5 == n2) continue;
            return n5;
        }
        int n6 = MAPS[n4 % n3];
        if (n6 == 5) {
            n6 = 0;
        }
        return n6;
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
        return "map " + n2;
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
            GiantApeBoss.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            string2 = alive ? GiantApeBoss.mapName(mapId) : (respawnAt > 0L ? "h\u1ed3i sinh sau " + GiantApeBoss.remain(respawnAt) : "ch\u01b0a xu\u1ea5t hi\u1ec7n");
        }
        catch (Throwable throwable) {
            string2 = "ch\u01b0a xu\u1ea5t hi\u1ec7n";
        }
        return string + "\nKh\u1ec9 \u0110\u1ed9t - " + string2;
    }

    public static int headPart(String string) {
        if (string == null) {
            return 0;
        }
        return string.startsWith("Kh\u1ec9 \u0110\u1ed9t") ? 198 : 0;
    }

    private static String remain(long l2) {
        long l3 = l2 - WorldBossNativeClock.nowMillis();
        if (l3 < 0L) {
            l3 = 0L;
        }
        long l4 = (l3 + 999L) / 1000L;
        long l5 = l4 / 60L;
        l4 %= 60L;
        if (l5 > 0L) {
            return l5 + "p " + l4 + "s";
        }
        return l4 + "s";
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
    }
}

