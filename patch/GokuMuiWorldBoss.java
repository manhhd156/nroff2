/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Enumeration;
import java.util.Hashtable;
import patch.BGAccess;
import patch.BeastSaveKeyBridge;
import patch.DH23Access;
import patch.GokuMuiAnimSave;
import patch.GokuMuiCombatStats;
import patch.GokuMuiRegistry;
import patch.GokuMuiZoneFallback;
import patch.GokuUiBossBridge;
import patch.OfflineZone;
import patch.PlayerScope;
import patch.WorldBossBadgeRegistry;
import patch.WorldBossNativeClock;

public final class GokuMuiWorldBoss {
    public static final int BOSS_ID = -30119;
    public static final int MAP_ID = 211;
    public static final long MAX_HP = 5000000000L;
    public static final long ARMOR = 8000L;
    public static final int HEAD = 2290;
    public static final int BODY = 2291;
    public static final int LEG = 2292;
    private static final long RESPAWN_MS = 1800000L;
    private static final long SAVE_INTERVAL_MS = 3000L;
    private static final int MAGIC = 1195526193;
    private static final int VERSION = 1;
    private static final String BASE_KEY = "gohan_beast_world_boss_v1";
    private static boolean registered;
    private static boolean loaded;
    private static boolean initialized;
    private static boolean alive;
    private static volatile int zoneId;
    private static long respawnAt;
    private static long savedHp;
    private static long lastSaveAt;
    private static long nextSpawnTryAt;
    private static c_0 bossActor;
    private static String scopeKey;

    private GokuMuiWorldBoss() {
    }

    public static boolean isBossId(int n2) {
        return n2 == -30119;
    }

    public static boolean isBossActor(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        try {
            return DH23Access.z(c_02) == -30119;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized void tick() {
        try {
            GokuMuiWorldBoss.ensureRegistered();
            GokuMuiWorldBoss.ensureLoaded();
            if (DH23Access.player() == null) {
                return;
            }
            long l2 = WorldBossNativeClock.nowMillis();
            if (!initialized) {
                if (l2 >= nextSpawnTryAt && !GokuMuiWorldBoss.spawnFresh(true)) {
                    nextSpawnTryAt = l2 + 10000L;
                }
                return;
            }
            if (!alive) {
                if (respawnAt > 0L && l2 >= respawnAt && l2 >= nextSpawnTryAt && !GokuMuiWorldBoss.spawnFresh(true)) {
                    nextSpawnTryAt = l2 + 10000L;
                }
                return;
            }
            c_0 c_02 = GokuMuiWorldBoss.findBossActor();
            GokuUiBossBridge.observeActor(c_02);
            if (c_02 != null) {
                GokuMuiWorldBoss.maintainActor(c_02);
                long l3 = DH23Access.hp(c_02);
                if (l3 > 0L && l3 <= 5000000000L && l3 != savedHp) {
                    savedHp = l3;
                    GokuMuiWorldBoss.saveIfDue(true);
                }
            } else {
                bossActor = null;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized int allowed(int n2, int n3) {
        if (n2 != -30119) {
            return -1;
        }
        try {
            GokuMuiWorldBoss.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!alive || n3 != 211 || zoneId < 0) {
            return 0;
        }
        try {
            return OfflineZone.current() == zoneId ? 1 : 0;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static long adjustDamage(long l2, int n2, c_0 c_02) {
        if (n2 == -30119) {
            return GokuMuiCombatStats.rollDamage();
        }
        return l2;
    }

    public static long adjustIncomingDamage(long l2, c_0 c_02) {
        if (l2 > 0L && GokuMuiWorldBoss.isBossActor(c_02)) {
            GokuMuiWorldBoss.setArmor(c_02, 8000L);
            return GokuMuiCombatStats.reduceDamage(l2, c_02);
        }
        return l2;
    }

    public static synchronized void onAnyBossDead(c_0 c_02) {
        if (!GokuMuiWorldBoss.isBossActor(c_02)) {
            return;
        }
        if (!alive) {
            return;
        }
        alive = false;
        GokuMuiAnimSave.onDead();
        GokuUiBossBridge.onDeadLoot(c_02);
        savedHp = 0L;
        bossActor = null;
        respawnAt = WorldBossNativeClock.nowMillis() + 1800000L;
        GokuMuiWorldBoss.saveIfDue(true);
        try {
            BGAccess.announce("Goku Matered UI \u0111\u00e3 b\u1ecb ti\u00eau di\u1ec7t. S\u1ebd t\u00e1i xu\u1ea5t hi\u1ec7n sau 30 ph\u00fat.");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static String append(String string) {
        if (string == null) {
            string = "";
        }
        try {
            GokuMuiWorldBoss.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        String string2 = alive && zoneId >= 0 ? "\u0110\u1ea5u Tr\u01b0\u1eddng S\u1ee9c M\u1ea1nh" : (respawnAt > 0L ? "h\u1ed3i sinh sau " + GokuMuiWorldBoss.remain(respawnAt) : "ch\u01b0a xu\u1ea5t hi\u1ec7n");
        return GokuUiBossBridge.appendStatus(string + "\nGoku Matered UI - " + string2);
    }

    public static int headPart(String string) {
        return string != null && string.startsWith("Goku Matered UI") ? 2290 : 0;
    }

    public static int currentZone() {
        return zoneId;
    }

    public static synchronized boolean isAlive() {
        return alive;
    }

    public static synchronized long respawnAt() {
        return respawnAt;
    }

    public static synchronized int reserveOtherBossZone(int n2, int n3) {
        if (!alive || zoneId < 0 || n2 != 211 || n3 != zoneId) {
            return n3;
        }
        int n4 = n3 + 1;
        for (int i = 0; i < 8; ++i) {
            int n5 = n4 + i & 7;
            if (n5 == zoneId) continue;
            return n5;
        }
        return n3;
    }

    private static boolean spawnFresh(boolean bl2) {
        GokuMuiAnimSave.onFresh();
        int n2 = 0;
        if (n2 < 0) {
            return false;
        }
        initialized = true;
        alive = true;
        zoneId = n2;
        respawnAt = 0L;
        savedHp = 5000000000L;
        bossActor = null;
        nextSpawnTryAt = 0L;
        GokuMuiWorldBoss.saveIfDue(true);
        if (bl2) {
            try {
                BGAccess.announce("Goku Matered UI \u0111\u00e3 xu\u1ea5t hi\u1ec7n t\u1ea1i \u0110\u1ea5u Tr\u01b0\u1eddng S\u1ee9c M\u1ea1nh.");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return true;
    }

    private static int chooseFreeZone() {
        int n2;
        boolean[] blArray;
        block8: {
            blArray = new boolean[8];
            blArray[0] = true;
            GokuMuiWorldBoss.markOtherBossZones(blArray);
            try {
                if (OfflineZone.currentMap() != 211) break block8;
                int n3 = OfflineZone.current();
                O o = am.U;
                if (o == null || n3 < 1 || n3 > 7) break block8;
                n2 = o.size();
                for (int i = 0; i < n2; ++i) {
                    c_0 c_02;
                    Object e2 = o.elementAt(i);
                    if (!(e2 instanceof c_0) || GokuMuiWorldBoss.isBossActor(c_02 = (c_0)e2) || !WorldBossBadgeRegistry.isWorldBossActor(c_02)) continue;
                    blArray[n3] = true;
                    break;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        int[] nArray = new int[7];
        int n4 = 0;
        for (n2 = 1; n2 <= 7; ++n2) {
            if (blArray[n2]) continue;
            nArray[n4++] = n2;
        }
        if (n4 == 0) {
            return GokuMuiZoneFallback.choose();
        }
        n2 = 0;
        try {
            n2 = BGAccess.random(n4);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n2 < 0) {
            n2 = -n2;
        }
        return nArray[n2 % n4];
    }

    private static void markOtherBossZones(boolean[] blArray) {
        try {
            Class<?> clazz = Class.forName("patch.OfflineZone");
            Method method = clazz.getDeclaredMethod("ensureBossZonesLoaded", new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
            Field field = clazz.getDeclaredField("bossZones");
            field.setAccessible(true);
            Hashtable hashtable = (Hashtable)field.get(null);
            if (hashtable == null) {
                return;
            }
            Enumeration enumeration = hashtable.keys();
            while (enumeration.hasMoreElements()) {
                int n2;
                Object v;
                int n3;
                String string;
                int n4;
                Object k2 = enumeration.nextElement();
                if (!(k2 instanceof String) || (n4 = (string = (String)k2).lastIndexOf(58)) < 0 || n4 + 1 >= string.length()) continue;
                try {
                    n3 = Integer.parseInt(string.substring(n4 + 1));
                }
                catch (Throwable throwable) {
                    continue;
                }
                if (n3 != 211 || !((v = hashtable.get(string)) instanceof Integer) || (n2 = ((Integer)v).intValue()) < 1 || n2 > 7) continue;
                blArray[n2] = true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static c_0 findBossActor() {
        try {
            O o = am.U;
            if (o == null) {
                return null;
            }
            int n2 = o.size();
            for (int i = 0; i < n2; ++i) {
                c_0 c_02;
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof c_0) || !GokuMuiWorldBoss.isBossActor(c_02 = (c_0)e2) || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void maintainActor(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        if (bossActor != c_02) {
            bossActor = c_02;
            long l2 = savedHp;
            if (l2 <= 0L || l2 > 5000000000L) {
                l2 = 5000000000L;
            }
            try {
                DH23Access.setMaxHp(c_02, 5000000000L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                DH23Access.setT(c_02, 5000000000L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                DH23Access.setHp(c_02, l2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        try {
            DH23Access.setHead(c_02, 2290);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            DH23Access.setBody(c_02, 2291);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            DH23Access.setLeg(c_02, 2292);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            GokuMuiWorldBoss.setArmor(c_02, 8000L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setArmor(c_0 c_02, long l2) {
        if (c_02 == null) {
            return;
        }
        try {
            Field field = c_02.getClass().getDeclaredField("g");
            if (field.getType() == Long.TYPE) {
                field.setAccessible(true);
                field.setLong(c_02, l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensureRegistered() {
        registered = GokuMuiRegistry.registryContainsMui();
        if (registered) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.a.d");
            Class[] classArray = new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE};
            Method method = clazz.getDeclaredMethod("a", classArray);
            method.setAccessible(true);
            Object[] objectArray = new Object[]{-9997, -9997, -30119, 0, 211, 2, "Goku Matered UI", 2290, 2291, 2292, 5000000000L, 300000, 211};
            method.invoke(null, objectArray);
            registered = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void ensureLoaded() {
        String string;
        try {
            string = PlayerScope.key("goku_mui_world_boss_v1");
        }
        catch (Throwable throwable) {
            string = "goku_mui_world_boss_v1";
        }
        if (loaded && string.equals(scopeKey)) {
            return;
        }
        loaded = true;
        scopeKey = string;
        initialized = false;
        alive = false;
        zoneId = -1;
        respawnAt = 0L;
        savedHp = 5000000000L;
        bossActor = null;
        lastSaveAt = 0L;
        nextSpawnTryAt = 0L;
        try {
            byte[] byArray = BeastSaveKeyBridge.read(string);
            if (byArray == null || byArray.length < 30) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1195526193) {
                return;
            }
            int n2 = dataInputStream.readInt();
            if (n2 != 1 && n2 != 2) {
                return;
            }
            initialized = dataInputStream.readBoolean();
            alive = dataInputStream.readBoolean();
            zoneId = dataInputStream.readInt();
            respawnAt = dataInputStream.readLong();
            savedHp = dataInputStream.readLong();
            if (n2 == 1 && alive && savedHp > 0L) {
                savedHp += 1000000000L;
            }
            if (false < true || zoneId > 7) {
                zoneId = 0;
            }
            if (savedHp < 0L || savedHp > 5000000000L) {
                savedHp = 5000000000L;
            }
            if (alive && zoneId < 0) {
                initialized = false;
                alive = false;
                savedHp = 5000000000L;
                respawnAt = 0L;
            }
            if (n2 != 1) return;
        }
        catch (Throwable throwable) {
            initialized = false;
            alive = false;
            zoneId = -1;
            respawnAt = 0L;
            savedHp = 5000000000L;
        }
        GokuMuiWorldBoss.saveIfDue(true);
        return;
    }

    private static void saveIfDue(boolean bl2) {
        long l2 = WorldBossNativeClock.nowMillis();
        if (!bl2 && l2 - lastSaveAt < 3000L) {
            return;
        }
        lastSaveAt = l2;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1195526193);
            dataOutputStream.writeInt(2);
            dataOutputStream.writeBoolean(initialized);
            dataOutputStream.writeBoolean(alive);
            dataOutputStream.writeInt(zoneId);
            dataOutputStream.writeLong(respawnAt);
            dataOutputStream.writeLong(savedHp);
            dataOutputStream.flush();
            String string = scopeKey != null ? scopeKey : "goku_mui_world_boss_v1";
            BeastSaveKeyBridge.write(string, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static String remain(long l2) {
        long l3 = l2 - WorldBossNativeClock.nowMillis();
        if (l3 < 0L) {
            l3 = 0L;
        }
        long l4 = l3 / 1000L;
        long l5 = l4 / 60L;
        l4 %= 60L;
        long l6 = l5 / 60L;
        l5 %= 60L;
        StringBuffer stringBuffer = new StringBuffer();
        if (l6 > 0L) {
            stringBuffer.append(l6).append('h').append(' ');
        }
        if (l5 > 0L || l6 > 0L) {
            stringBuffer.append(l5).append('m').append(' ');
        }
        stringBuffer.append(l4).append('s');
        return stringBuffer.toString();
    }

    static {
        zoneId = -1;
        savedHp = 5000000000L;
    }

    public static synchronized void onActorDamaged(c_0 c_02) {
        try {
            if (GokuMuiWorldBoss.isBossActor(c_02)) {
                long l2;
                GokuMuiWorldBoss.ensureLoaded();
                if (initialized && alive && (l2 = DH23Access.hp(c_02)) > 0L && l2 <= 5000000000L && l2 != savedHp) {
                    savedHp = l2;
                    GokuMuiWorldBoss.saveIfDue(true);
                }
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public static synchronized void checkpoint() {
        GokuMuiAnimSave.checkpoint();
        try {
            GokuMuiWorldBoss.ensureLoaded();
            if (initialized) {
                if (alive) {
                    c_0 c_02 = GokuMuiWorldBoss.findBossActor();
                    if (c_02 == null) {
                        c_02 = bossActor;
                    }
                    if (c_02 != null) {
                        GokuMuiWorldBoss.onActorDamaged(c_02);
                    }
                }
                GokuMuiWorldBoss.saveIfDue(true);
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }
}

