/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.ba;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Field;
import java.util.Enumeration;
import java.util.Hashtable;
import patch.BossSpawnGroundResolver;
import patch.DH23Access;
import patch.GalaxyWarriorChain;
import patch.NamekSquadWorldChain;
import patch.OfflineZone;
import patch.PlayerScope;
import patch.RabbitWorldBoss;
import patch.Store;
import patch.WorldBossNativeClock;

public final class BossPersistence {
    private static final int MAGIC = 1112560433;
    private static final int VERSION = 1;
    private static final String BASE_KEY = "world_boss_runtime_v1";
    private static final long WRITE_INTERVAL = 400L;
    private static final int[] IDS = new int[]{-30001, -30002, -30003, -30010, -30011, -30012, -30101, -30102, -30103, -30110, -30111, -30112, -30113, -30201, -30202, -30117};
    private static final Hashtable states = new Hashtable();
    private static final Hashtable refs = new Hashtable();
    private static String activeKey;
    private static boolean loaded;
    private static boolean dirty;
    private static long lastWriteAt;
    private static int lastMapSeen;
    private static boolean rabbitPresent;
    private static boolean rabbitAlive;
    private static int rabbitMap;
    private static int rabbitLastMap;
    private static long rabbitRespawnAt;
    private static boolean rabbitRestored;

    private BossPersistence() {
    }

    private static boolean tracked(int n2) {
        if (n2 == -30114 || n2 == -30115 || n2 == -30116) {
            return true;
        }
        try {
            int n3 = n2;
            if (GalaxyWarriorChain.trackedAfter(NamekSquadWorldChain.isBossId(n3), n3)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        for (int i = 0; i < IDS.length; ++i) {
            if (IDS[i] != n2) continue;
            return true;
        }
        return false;
    }

    private static Integer key(int n2) {
        return n2;
    }

    private static int currentMap() {
        try {
            return ba.pU;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static long now() {
        try {
            return WorldBossNativeClock.nowMillis();
        }
        catch (Throwable throwable) {
            return System.currentTimeMillis();
        }
    }

    private static void ensureScope() {
        String string;
        try {
            string = PlayerScope.key(BASE_KEY);
        }
        catch (Throwable throwable) {
            string = BASE_KEY;
        }
        if (activeKey == null || !activeKey.equals(string)) {
            activeKey = string;
            states.clear();
            refs.clear();
            loaded = false;
            dirty = false;
            lastWriteAt = 0L;
            lastMapSeen = Integer.MIN_VALUE;
            rabbitPresent = false;
            rabbitAlive = false;
            rabbitMap = -1;
            rabbitLastMap = -1;
            rabbitRespawnAt = 0L;
            rabbitRestored = false;
        }
        if (!loaded) {
            BossPersistence.load();
        }
    }

    private static void load() {
        loaded = true;
        byte[] byArray = null;
        try {
            byArray = Store.read(activeKey);
        }
        catch (Throwable throwable) {
            byArray = null;
        }
        if (byArray == null || byArray.length < 12) {
            return;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1112560433) {
                return;
            }
            int n2 = dataInputStream.readInt();
            if (n2 != 1) {
                return;
            }
            rabbitPresent = dataInputStream.readBoolean();
            rabbitAlive = dataInputStream.readBoolean();
            rabbitMap = dataInputStream.readInt();
            rabbitLastMap = dataInputStream.readInt();
            rabbitRespawnAt = dataInputStream.readLong();
            int n3 = dataInputStream.readInt();
            if (n3 < 0 || n3 > 64) {
                return;
            }
            for (int i = 0; i < n3; ++i) {
                S s = new S();
                s.id = dataInputStream.readInt();
                s.map = dataInputStream.readInt();
                s.hp = dataInputStream.readLong();
                s.maxHp = dataInputStream.readLong();
                s.x = dataInputStream.readInt();
                s.y = dataInputStream.readInt();
                s.dead = dataInputStream.readBoolean();
                s.savedAt = dataInputStream.readLong();
                if (!BossPersistence.tracked(s.id)) continue;
                states.put(BossPersistence.key(s.id), s);
            }
        }
        catch (Throwable throwable) {
            states.clear();
            rabbitPresent = false;
        }
    }

    private static void saveNow() {
        if (!loaded || activeKey == null) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1112560433);
            dataOutputStream.writeInt(1);
            dataOutputStream.writeBoolean(rabbitPresent);
            dataOutputStream.writeBoolean(rabbitAlive);
            dataOutputStream.writeInt(rabbitMap);
            dataOutputStream.writeInt(rabbitLastMap);
            dataOutputStream.writeLong(rabbitRespawnAt);
            dataOutputStream.writeInt(states.size());
            Enumeration enumeration = states.elements();
            while (enumeration.hasMoreElements()) {
                S s = (S)enumeration.nextElement();
                dataOutputStream.writeInt(s.id);
                dataOutputStream.writeInt(s.map);
                dataOutputStream.writeLong(s.hp);
                dataOutputStream.writeLong(s.maxHp);
                dataOutputStream.writeInt(s.x);
                dataOutputStream.writeInt(s.y);
                dataOutputStream.writeBoolean(s.dead);
                dataOutputStream.writeLong(s.savedAt);
            }
            dataOutputStream.flush();
            Store.write(activeKey, byteArrayOutputStream.toByteArray());
            dirty = false;
            lastWriteAt = BossPersistence.now();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void saveIfDue(boolean bl2) {
        if (!dirty) {
            return;
        }
        long l2 = BossPersistence.now();
        if (bl2 || l2 - lastWriteAt >= 400L) {
            BossPersistence.saveNow();
        }
    }

    public static synchronized void oz$preTick0() {
        try {
            BossPersistence.ensureScope();
            if (!rabbitRestored) {
                rabbitRestored = true;
                BossPersistence.restoreRabbitController();
            }
            int n2 = BossPersistence.currentMap();
            if (lastMapSeen != Integer.MIN_VALUE && n2 != lastMapSeen) {
                BossPersistence.saveIfDue(true);
                refs.clear();
            }
            lastMapSeen = n2;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void preTick() {
        try {
            OfflineZone.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        BossPersistence.oz$preTick0();
    }

    public static synchronized void tick() {
        try {
            BossSpawnGroundResolver.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BossPersistence.ensureScope();
            BossPersistence.syncRabbitController();
            BossPersistence.scanActors();
            BossPersistence.saveIfDue(false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void scanActors() {
        try {
            O o = am.U;
            if (o == null) {
                return;
            }
            int n2 = BossPersistence.currentMap();
            boolean bl2 = false;
            for (int i = 0; i < o.size(); ++i) {
                int n3;
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof c_0)) continue;
                c_0 c_02 = (c_0)e2;
                try {
                    n3 = DH23Access.z(c_02);
                }
                catch (Throwable throwable) {
                    continue;
                }
                if (!BossPersistence.tracked(n3)) continue;
                Integer n4 = BossPersistence.key(n3);
                Object v = refs.get(n4);
                S s = (S)states.get(n4);
                if (v != c_02) {
                    if (s != null && !s.dead && s.hp > 0L && s.map == n2) {
                        BossPersistence.restoreActor(c_02, s);
                    } else {
                        s = BossPersistence.capture(c_02, n2, s);
                        states.put(n4, s);
                        dirty = true;
                        bl2 = true;
                    }
                    refs.put(n4, c_02);
                    continue;
                }
                long l2 = s == null ? Long.MIN_VALUE : s.hp;
                boolean bl3 = s != null && s.dead;
                int n5 = s == null ? Integer.MIN_VALUE : s.map;
                s = BossPersistence.capture(c_02, n2, s);
                if (states.get(n4) == null) {
                    states.put(n4, s);
                }
                if (l2 == s.hp && bl3 == s.dead && n5 == s.map) continue;
                bl2 = true;
            }
            if (bl2 && dirty) {
                BossPersistence.saveNow();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void restoreActor(c_0 c_02, S s) {
        try {
            long l2 = s.maxHp > 0L ? s.maxHp : DH23Access.maxHp(c_02);
            long l3 = s.hp;
            if (l2 > 0L && l3 > l2) {
                l3 = l2;
            }
            if (l3 < 1L) {
                l3 = 1L;
            }
            if (l2 > 0L) {
                DH23Access.setMaxHp(c_02, l2);
            }
            DH23Access.setT(c_02, l3);
            DH23Access.setHp(c_02, l3);
            DH23Access.setX(c_02, s.x);
            DH23Access.setY(c_02, s.y);
            DH23Access.setAlive(c_02, true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static S capture(c_0 c_02, int n2, S s) {
        if (s == null) {
            s = new S();
        }
        try {
            boolean bl2;
            int n3 = DH23Access.z(c_02);
            long l2 = DH23Access.hp(c_02);
            long l3 = DH23Access.maxHp(c_02);
            int n4 = DH23Access.x(c_02);
            int n5 = DH23Access.ypos(c_02);
            boolean bl3 = bl2 = !DH23Access.alive(c_02) || l2 <= 0L;
            if (s.id != n3 || s.map != n2 || s.hp != l2 || s.maxHp != l3 || s.x != n4 || s.y != n5 || s.dead != bl2) {
                s.id = n3;
                s.map = n2;
                s.hp = l2;
                s.maxHp = l3;
                s.x = n4;
                s.y = n5;
                s.dead = bl2;
                s.savedAt = BossPersistence.now();
                dirty = true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return s;
    }

    public static synchronized void onActorDamaged(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            int n2 = DH23Access.z(c_02);
            if (!BossPersistence.tracked(n2)) {
                return;
            }
            BossPersistence.ensureScope();
            Integer n3 = BossPersistence.key(n2);
            S s = (S)states.get(n3);
            s = BossPersistence.capture(c_02, BossPersistence.currentMap(), s);
            states.put(n3, s);
            refs.put(n3, c_02);
            BossPersistence.saveIfDue(true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void onBossDead(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            int n2 = DH23Access.z(c_02);
            if (!BossPersistence.tracked(n2)) {
                return;
            }
            BossPersistence.ensureScope();
            Integer n3 = BossPersistence.key(n2);
            S s = (S)states.get(n3);
            if (s == null) {
                s = new S();
            }
            s.id = n2;
            s.map = BossPersistence.currentMap();
            s.hp = 0L;
            try {
                s.maxHp = DH23Access.maxHp(c_02);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                s.x = DH23Access.x(c_02);
                s.y = DH23Access.ypos(c_02);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            s.dead = true;
            s.savedAt = BossPersistence.now();
            states.put(n3, s);
            refs.remove(n3);
            dirty = true;
            if (n2 == -30110) {
                int n4;
                rabbitPresent = true;
                rabbitAlive = false;
                try {
                    n4 = RabbitWorldBoss.currentMap();
                }
                catch (Throwable throwable) {
                    n4 = BossPersistence.currentMap();
                }
                rabbitMap = n4;
                rabbitLastMap = n4;
                rabbitRespawnAt = BossPersistence.now() + 300000L;
            }
            BossPersistence.saveIfDue(true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void syncRabbitController() {
        try {
            boolean bl2 = RabbitWorldBoss.isAlive();
            int n2 = RabbitWorldBoss.currentMap();
            long l2 = RabbitWorldBoss.respawnAt();
            if (!rabbitPresent || rabbitAlive != bl2 || rabbitMap != n2 || rabbitRespawnAt != l2) {
                rabbitPresent = true;
                rabbitAlive = bl2;
                rabbitMap = n2;
                rabbitLastMap = n2;
                rabbitRespawnAt = l2;
                dirty = true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void restoreRabbitController() {
        if (!rabbitPresent) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("patch.RabbitWorldBoss");
            BossPersistence.setStatic(clazz, "initialized", Boolean.TRUE);
            BossPersistence.setStatic(clazz, "alive", rabbitAlive ? Boolean.TRUE : Boolean.FALSE);
            BossPersistence.setStatic(clazz, "mapId", rabbitMap);
            BossPersistence.setStatic(clazz, "lastMap", rabbitLastMap);
            BossPersistence.setStatic(clazz, "respawnAt", rabbitRespawnAt);
            BossPersistence.setStatic(clazz, "bossActor", null);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setStatic(Class clazz, String string, Object object) throws Exception {
        Field field = clazz.getDeclaredField(string);
        field.setAccessible(true);
        field.set(null, object);
    }

    public static synchronized void flush() {
        try {
            BossPersistence.ensureScope();
            BossPersistence.scanActors();
            BossPersistence.saveIfDue(true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        lastMapSeen = Integer.MIN_VALUE;
        rabbitMap = -1;
        rabbitLastMap = -1;
    }

    static final class S {
        int id;
        int map;
        long hp;
        long maxHp;
        int x;
        int y;
        boolean dead;
        long savedAt;

        S() {
        }
    }
}

