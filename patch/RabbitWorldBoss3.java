/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.aq_0;
import a.bP;
import a.c_0;
import a.m;
import a.q_0;
import java.lang.reflect.Field;
import patch.BGAccess;
import patch.DH23Access;
import patch.RabbitWorldBossHub;
import patch.WorldBossNativeClock;

public final class RabbitWorldBoss3 {
    public static final int BOSS_ID = -30115;
    private static final long RESPAWN_MS = 300000L;
    private static final long BOSS_HP = 500000L;
    public static final int BOSS_ARMOR = 100;
    public static final long PLAYER_HIT_CAP = 10000L;
    private static final long CARROT_MS = 600000L;
    private static final int CARROT_CHANCE = 20;
    private static final int CARROT_ICON = 4083;
    private static final int CARROT_HEAD = 931;
    private static final int CARROT_BODY = 932;
    private static final int CARROT_LEG = 933;
    private static final int[] MAPS = new int[]{0, 1, 2, 3, 4, 5, 6, 27, 28, 29, 30, 7, 8, 9, 10, 11, 12, 13, 31, 32, 33, 34, 14, 15, 16, 17, 18, 19, 35, 36, 37, 38};
    private static final String[] NAMES = new String[]{"L\u00e0ng Aru", "\u0110\u1ed3i hoa c\u00fac", "Thung l\u0169ng tre", "R\u1eebng n\u1ea5m", "R\u1eebng x\u01b0\u01a1ng", "\u0110\u1ea3o Kam\u00ea", "\u0110\u00f4ng Karin", "R\u1eebng Bamboo", "R\u1eebng d\u01b0\u01a1ng x\u1ec9", "Nam Kam\u00ea", "\u0110\u1ea3o Bul\u00f4ng", "L\u00e0ng Mori", "\u0110\u1ed3i n\u1ea5m t\u00edm", "Th\u1ecb tr\u1ea5n Moori", "Thung l\u0169ng Nam\u1ebfc", "Thung l\u0169ng Maima", "V\u1ef1c Maima", "\u0110\u1ea3o Guru", "N\u00fai hoa v\u00e0ng", "N\u00fai hoa t\u00edm", "Nam Guru", "\u0110\u00f4ng Nam Guru", "L\u00e0ng Kakarot", "\u0110\u1ed3i hoang", "L\u00e0ng Plant", "R\u1eebng nguy\u00ean sinh", "R\u1eebng th\u00f4ng Xayda", "Th\u00e0nh ph\u1ed1 Vegeta", "R\u1eebng c\u1ecd", "R\u1eebng \u0111\u00e1", "Thung l\u0169ng \u0111en", "B\u1edd v\u1ef1c \u0111en"};
    private static boolean initialized;
    private static boolean alive;
    private static int mapId;
    private static int lastMap;
    private static long respawnAt;
    private static c_0 bossActor;
    private static long carrotUntil;
    private static long lastCarrotRollAt;
    private static c_0 carrotActor;
    private static int oldHead;
    private static int oldHeadA;
    private static int oldBody;
    private static int oldLeg;
    private static int oldAE;

    private RabbitWorldBoss3() {
    }

    public static synchronized void tick() {
        RabbitWorldBoss3.updateCarrotState();
        try {
            if (DH23Access.player() == null) {
                return;
            }
        }
        catch (Throwable throwable) {
            return;
        }
        if (alive && mapId == 5) {
            RabbitWorldBoss3.spawnNew();
            return;
        }
        long l2 = WorldBossNativeClock.nowMillis();
        if (!initialized) {
            initialized = true;
            RabbitWorldBoss3.spawnNew();
            return;
        }
        if (!alive && respawnAt > 0L && l2 >= respawnAt) {
            RabbitWorldBoss3.spawnNew();
        }
        RabbitWorldBoss3.maintainBossActor();
    }

    private static void maintainBossActor() {
        c_0 c_02 = RabbitWorldBoss3.findBossActor();
        if (c_02 == null) {
            return;
        }
        if (bossActor != c_02) {
            bossActor = c_02;
            try {
                DH23Access.setMaxHp(c_02, 500000L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                DH23Access.setT(c_02, 500000L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                DH23Access.setHp(c_02, 500000L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        try {
            DH23Access.setV(c_02, false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            DH23Access.setAd(c_02, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            DH23Access.setAc(c_02, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            DH23Access.setO(c_02, 0L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        RabbitWorldBoss3.setLongField(c_02, "g", 100L);
    }

    private static c_0 findBossActor() {
        try {
            if (am.U == null) {
                return null;
            }
            for (int i = 0; i < am.U.size(); ++i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || DH23Access.z(c_02 = (c_0)e2) != -30115 || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void setLongField(Object object, String string, long l2) {
        if (object == null) {
            return;
        }
        try {
            Field[] fieldArray = object.getClass().getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != Long.TYPE) continue;
                field.setAccessible(true);
                field.setLong(object, l2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean isTdhsImmune(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        try {
            return DH23Access.z(c_02) == -30115;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized int allowed(int n2, int n3) {
        if (n2 != -30115) {
            return -1;
        }
        RabbitWorldBoss3.tick();
        return alive && n3 == mapId ? 1 : 0;
    }

    public static synchronized boolean onDead(c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return false;
        }
        try {
            n2 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
        if (n2 != -30115) {
            return false;
        }
        if (alive) {
            try {
                m m2 = new m();
                m2.cp = DH23Access.x(c_02);
                m2.cq = DH23Access.ypos(c_02);
                m2.cI = 1;
                BGAccess.drop5(m2, 462, 10, -1, 0);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            alive = false;
            bossActor = null;
            lastMap = mapId;
            respawnAt = WorldBossNativeClock.nowMillis() + 300000L;
            RabbitWorldBoss3.announce("Th\u1ecf \u0111\u1ea1i ca \u0111\u00e3 b\u1ecb ti\u00eau di\u1ec7t. Boss m\u1edbi s\u1ebd xu\u1ea5t hi\u1ec7n sau 5 ph\u00fat.");
        }
        return true;
    }

    public static synchronized void onBossHitPlayer(c_0 c_02) {
        if (c_02 == null || carrotUntil > WorldBossNativeClock.nowMillis()) {
            return;
        }
        long l2 = WorldBossNativeClock.nowMillis();
        if (l2 - lastCarrotRollAt < 800L) {
            return;
        }
        lastCarrotRollAt = l2;
        int n2 = 99;
        try {
            n2 = BGAccess.random(100);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n2 < 0) {
            n2 = -n2;
        }
        if (n2 % 100 >= 20) {
            return;
        }
        RabbitWorldBoss3.beginCarrot(c_02, l2 + 600000L);
    }

    private static void beginCarrot(c_0 c_02, long l2) {
        if (c_02 == null) {
            return;
        }
        RabbitWorldBoss3.captureActor(c_02);
        carrotUntil = l2;
        RabbitWorldBoss3.applyCarrotParts(c_02);
        try {
            DH23Access.message("B\u1ea1n \u0111\u00e3 b\u1ecb Th\u1ecf \u0111\u1ea1i ca bi\u1ebfn th\u00e0nh C\u00e0 r\u1ed1t trong 10 ph\u00fat!");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void captureActor(c_0 c_02) {
        if (carrotActor == c_02) {
            return;
        }
        RabbitWorldBoss3.restoreCarrotActor();
        carrotActor = c_02;
        try {
            oldHead = DH23Access.head(c_02);
        }
        catch (Throwable throwable) {
            oldHead = c_02.aB;
        }
        try {
            oldBody = DH23Access.body(c_02);
        }
        catch (Throwable throwable) {
            oldBody = c_02.aD;
        }
        try {
            oldLeg = DH23Access.leg(c_02);
        }
        catch (Throwable throwable) {
            oldLeg = c_02.aC;
        }
        oldHeadA = c_02.aA;
        oldAE = c_02.aE;
    }

    private static void applyCarrotParts(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            DH23Access.setHead(c_02, 406);
        }
        catch (Throwable throwable) {
            c_02.aB = 406;
        }
        try {
            DH23Access.setHeadA(c_02, 406);
        }
        catch (Throwable throwable) {
            c_02.aA = 406;
        }
        try {
            DH23Access.setBody(c_02, 407);
        }
        catch (Throwable throwable) {
            c_02.aD = 407;
        }
        try {
            DH23Access.setLeg(c_02, 408);
        }
        catch (Throwable throwable) {
            c_02.aC = 408;
        }
        try {
            DH23Access.setAE(c_02, -1);
        }
        catch (Throwable throwable) {
            c_02.aE = -1;
        }
    }

    private static void updateCarrotState() {
        long l2 = WorldBossNativeClock.nowMillis();
        if (carrotUntil <= 0L) {
            return;
        }
        if (l2 >= carrotUntil) {
            carrotUntil = 0L;
            RabbitWorldBoss3.restoreCarrotActor();
            try {
                DH23Access.message("B\u1ea1n \u0111\u00e3 tr\u1edf l\u1ea1i h\u00ecnh d\u1ea1ng b\u00ecnh th\u01b0\u1eddng.");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return;
        }
        try {
            c_0 c_02 = DH23Access.player();
            if (c_02 != null) {
                RabbitWorldBoss3.captureActor(c_02);
                RabbitWorldBoss3.applyCarrotParts(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void restoreCarrotActor() {
        c_0 c_02 = carrotActor;
        if (c_02 == null) {
            return;
        }
        try {
            DH23Access.setHead(c_02, oldHead);
        }
        catch (Throwable throwable) {
            c_02.aB = oldHead;
        }
        try {
            DH23Access.setHeadA(c_02, oldHeadA);
        }
        catch (Throwable throwable) {
            c_02.aA = oldHeadA;
        }
        try {
            DH23Access.setBody(c_02, oldBody);
        }
        catch (Throwable throwable) {
            c_02.aD = oldBody;
        }
        try {
            DH23Access.setLeg(c_02, oldLeg);
        }
        catch (Throwable throwable) {
            c_02.aC = oldLeg;
        }
        try {
            DH23Access.setAE(c_02, oldAE);
        }
        catch (Throwable throwable) {
            c_02.aE = oldAE;
        }
        carrotActor = null;
    }

    public static synchronized boolean isCarrotActive() {
        return carrotUntil > WorldBossNativeClock.nowMillis();
    }

    public static synchronized long carrotUntil() {
        return carrotUntil;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void drawHud(q_0 q_02) {
        if (q_02 == null) {
            return;
        }
        Class<RabbitWorldBoss3> clazz = RabbitWorldBoss3.class;
        synchronized (RabbitWorldBoss3.class) {
            long l2 = carrotUntil;
            // ** MonitorExit[var3_1] (shouldn't be in output)
            long l3 = l2 - WorldBossNativeClock.nowMillis();
            if (l3 <= 0L) {
                return;
            }
            int n2 = (int)((l3 + 999L) / 1000L);
            int n3 = n2 / 60;
            int n4 = n2 % 60;
            String string = n3 + ":" + (n4 < 10 ? "0" : "") + n4;
            int n5 = 32;
            try {
                aq_0.b(q_02, 4083, n5, 55, 0, 3);
                bP.c.a(q_02, string, n5, 70, 2, bP.f);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return;
        }
    }

    private static void spawnNew() {
        int n2;
        mapId = n2 = RabbitWorldBoss3.chooseMap(lastMap);
        alive = true;
        respawnAt = 0L;
        bossActor = null;
        RabbitWorldBoss3.announce("Th\u1ecf \u0111\u1ea1i ca \u0111\u00e3 xu\u1ea5t hi\u1ec7n t\u1ea1i " + RabbitWorldBoss3.mapName(n2) + ".");
    }

    private static int chooseMap(int n2) {
        return RabbitWorldBossHub.chooseMap(-30115, n2);
    }

    private static String mapName(int n2) {
        for (int i = 0; i < MAPS.length; ++i) {
            if (MAPS[i] != n2) continue;
            return NAMES[i];
        }
        return "map " + n2;
    }

    private static void announce(String string) {
        if (string == null || string.length() == 0) {
            return;
        }
        try {
            Field[] fieldArray = am.class.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (field.getType() != am.class) continue;
                try {
                    field.setAccessible(true);
                    Object object = field.get(null);
                    if (!(object instanceof am)) continue;
                    ((am)object).i(string);
                    return;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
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
            RabbitWorldBoss3.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            long l2;
            string2 = RabbitWorldBoss3.isAlive() ? RabbitWorldBoss3.mapName(RabbitWorldBoss3.currentMap()) : ((l2 = RabbitWorldBoss3.respawnAt()) > 0L ? "h\u1ed3i sinh sau " + RabbitWorldBoss3.remain(l2) : "ch\u01b0a xu\u1ea5t hi\u1ec7n");
        }
        catch (Throwable throwable) {
            string2 = "ch\u01b0a xu\u1ea5t hi\u1ec7n";
        }
        return string + "\nTh\u1ecf \u0111\u1ea1i ca 3 - " + string2;
    }

    public static int headPart(String string) {
        return string != null && string.startsWith("Th\u1ecf \u0111\u1ea1i ca 3") ? 403 : 0;
    }

    private static String remain(long l2) {
        long l3 = l2 - WorldBossNativeClock.nowMillis();
        if (l3 <= 0L) {
            return "s\u1eafp xu\u1ea5t hi\u1ec7n";
        }
        long l4 = (l3 + 999L) / 1000L;
        long l5 = l4 / 60L;
        return l5 + ":" + ((l4 %= 60L) < 10L ? "0" : "") + l4;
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
        lastMap = -1;
    }
}

