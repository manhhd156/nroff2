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
import patch.BeastBossLoot;
import patch.BeastIntro;
import patch.BeastIntroStage;
import patch.BeastKiEnergy;
import patch.BeastSaveKeyBridge;
import patch.BossNativeStatusBridge;
import patch.DH23Access;
import patch.GohanBeastActorPlacement;
import patch.GohanBeastSpawnRecovery;
import patch.GohanBeastZoneFallback;
import patch.OfflineZone;
import patch.PlayerScope;
import patch.WorldBossBadgeRegistry;
import patch.WorldBossNativeClock;

public final class GohanBeastWorldBoss {
    public static final int BOSS_ID = -30118;
    public static final int MAP_ID = 213;
    public static final long MAX_HP = 8000000000L;
    public static final long ARMOR = 15000L;
    public static final int HEAD = 1697;
    public static final int BODY = 1700;
    public static final int LEG = 1701;
    private static final long RESPAWN_MS = 1800000L;
    private static final long SAVE_INTERVAL_MS = 3000L;
    private static final int MAGIC = 1195526193;
    private static final int VERSION = 1;
    private static final String BASE_KEY = "gohan_beast_world_boss_v1";
    private static boolean registered;
    private static boolean loaded;
    private static boolean initialized;
    private static boolean alive;
    private static int zoneId;
    private static long respawnAt;
    private static long savedHp;
    private static long lastSaveAt;
    private static long nextSpawnTryAt;
    private static c_0 bossActor;
    private static String scopeKey;

    private GohanBeastWorldBoss() {
    }

    public static boolean isBossId(int n2) {
        return n2 == -30118;
    }

    public static boolean isBossActor(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        try {
            return DH23Access.z(c_02) == -30118;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized void tick() {
        try {
            GohanBeastWorldBoss.ensureRegistered();
            GohanBeastWorldBoss.ensureLoaded();
            if (DH23Access.player() == null) {
                return;
            }
            long l2 = WorldBossNativeClock.nowMillis();
            if (!initialized) {
                if (l2 >= nextSpawnTryAt && !GohanBeastWorldBoss.spawnFresh(true)) {
                    nextSpawnTryAt = l2 + 10000L;
                }
                return;
            }
            if (!alive) {
                if (respawnAt > 0L && l2 >= respawnAt && l2 >= nextSpawnTryAt && !GohanBeastWorldBoss.spawnFresh(true)) {
                    nextSpawnTryAt = l2 + 10000L;
                }
                return;
            }
            c_0 c_02 = GohanBeastWorldBoss.findBossActor();
            GohanBeastActorPlacement.observeActor(c_02);
            if (c_02 != null) {
                GohanBeastWorldBoss.maintainActor(c_02);
                long l3 = DH23Access.hp(c_02);
                if (l3 > 0L && l3 <= 8000000000L && l3 != savedHp) {
                    savedHp = l3;
                    GohanBeastWorldBoss.saveIfDue(false);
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
        if (n2 != -30118) {
            return -1;
        }
        try {
            GohanBeastWorldBoss.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!alive || n3 != 213 || zoneId < 0) {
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
        if (n2 != -30118) {
            return BeastKiEnergy.onOutgoing(l2, n2);
        }
        int n3 = 0;
        try {
            n3 = BGAccess.random(300001);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n3 < 0) {
            n3 = -n3;
        }
        return BeastKiEnergy.onOutgoing(200000L + (long)(n3 %= 300001), n2);
    }

    public static long adjustIncomingDamage(long l2, c_0 c_02) {
        int n2;
        long l3;
        int n3;
        long l4;
        if (l2 <= 0L || !GohanBeastWorldBoss.isBossActor(c_02)) {
            return BeastKiEnergy.reduceIncoming(l2, c_02);
        }
        try {
            GohanBeastWorldBoss.setArmor(c_02, 15000L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        long l5 = l2 - 15000L;
        if (l5 < 1L) {
            l5 = 1L;
        }
        long l6 = 8000000000L;
        try {
            l4 = DH23Access.hp(c_02);
            if (l4 >= 0L && l4 <= 8000000000L) {
                l6 = l4;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        l4 = 8000000000L - l6;
        if (l4 < 0L) {
            l4 = 0L;
        }
        if ((n3 = (int)(l4 / 1600000000L)) < 0) {
            n3 = 0;
        }
        if (n3 > 4) {
            n3 = 4;
        }
        return BeastKiEnergy.reduceIncoming((l3 = l5 * (100L - (long)(n2 = n3 * 20)) / 100L) < 1L ? 1L : l3, c_02);
    }

    public static synchronized void onAnyBossDead(c_0 c_02) {
        BeastIntro.onDead(c_02);
        if (!GohanBeastWorldBoss.isBossActor(c_02)) {
            return;
        }
        if (!alive) {
            return;
        }
        alive = false;
        BeastBossLoot.onBossDead(c_02);
        savedHp = 0L;
        bossActor = null;
        respawnAt = WorldBossNativeClock.nowMillis() + 1800000L;
        GohanBeastWorldBoss.saveIfDue(true);
        try {
            BGAccess.announce("Gohan Beast \u0111\u00e3 b\u1ecb ti\u00eau di\u1ec7t. S\u1ebd t\u00e1i xu\u1ea5t hi\u1ec7n sau 30 ph\u00fat.");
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
            GohanBeastWorldBoss.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        String string2 = alive && zoneId >= 0 ? "C\u0103n c\u1ee9 b\u00ed m\u1eadt" : (respawnAt > 0L ? "h\u1ed3i sinh sau " + GohanBeastWorldBoss.remain(respawnAt) : "ch\u01b0a xu\u1ea5t hi\u1ec7n");
        return BossNativeStatusBridge.append(string + "\nGohan Beast - " + string2);
    }

    public static int headPart(String string) {
        return string != null && string.startsWith("Gohan Beast") ? 1697 : 0;
    }

    public static synchronized int currentZone() {
        return zoneId;
    }

    public static synchronized boolean isAlive() {
        return alive;
    }

    public static synchronized long respawnAt() {
        return respawnAt;
    }

    public static synchronized int reserveOtherBossZone(int n2, int n3) {
        if (!alive || zoneId <= 0 || n2 != 27 || n3 != zoneId) {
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
        int n2 = 0;
        if (n2 < 0) {
            return false;
        }
        initialized = true;
        alive = true;
        zoneId = n2;
        respawnAt = 0L;
        savedHp = 8000000000L;
        bossActor = null;
        nextSpawnTryAt = 0L;
        GohanBeastWorldBoss.saveIfDue(true);
        if (bl2) {
            try {
                BGAccess.announce("Gohan Beast \u0111\u00e3 xu\u1ea5t hi\u1ec7n t\u1ea1i C\u0103n c\u1ee9 b\u00ed m\u1eadt.");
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
            GohanBeastWorldBoss.markOtherBossZones(blArray);
            try {
                if (OfflineZone.currentMap() != 27) break block8;
                int n3 = OfflineZone.current();
                O o = am.U;
                if (o == null || n3 < 1 || n3 > 7) break block8;
                n2 = o.size();
                for (int i = 0; i < n2; ++i) {
                    c_0 c_02;
                    Object e2 = o.elementAt(i);
                    if (!(e2 instanceof c_0) || GohanBeastWorldBoss.isBossActor(c_02 = (c_0)e2) || !WorldBossBadgeRegistry.isWorldBossActor(c_02)) continue;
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
            return GohanBeastZoneFallback.choose();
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
                if (n3 != 27 || !((v = hashtable.get(string)) instanceof Integer) || (n2 = ((Integer)v).intValue()) < 1 || n2 > 7) continue;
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
                if (!(e2 instanceof c_0) || !GohanBeastWorldBoss.isBossActor(c_02 = (c_0)e2) || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) continue;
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
            BeastIntroStage.anchor(c_02);
            BeastIntro.observe(c_02);
            return;
        }
        if (bossActor != c_02) {
            bossActor = c_02;
            long l2 = savedHp;
            if (l2 <= 0L || l2 > 8000000000L) {
                l2 = 8000000000L;
            }
            try {
                DH23Access.setMaxHp(c_02, 8000000000L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                DH23Access.setT(c_02, 8000000000L);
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
            DH23Access.setHead(c_02, 1697);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            DH23Access.setBody(c_02, 1700);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            DH23Access.setLeg(c_02, 1701);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            GohanBeastWorldBoss.setArmor(c_02, 15000L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        BeastIntroStage.anchor(c_02);
        BeastIntro.observe(c_02);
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
        registered = GohanBeastSpawnRecovery.registryContainsBeast();
        if (registered) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.a.d");
            Class[] classArray = new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE};
            Method method = clazz.getDeclaredMethod("a", classArray);
            method.setAccessible(true);
            Object[] objectArray = new Object[]{-9997, -9997, -30118, 0, 213, 2, "Gohan Beast", 1697, 1700, 1701, 8000000000L, 500000, 600};
            method.invoke(null, objectArray);
            registered = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensureLoaded() {
        String string;
        try {
            string = PlayerScope.key(BASE_KEY);
        }
        catch (Throwable throwable) {
            string = BASE_KEY;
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
        savedHp = 8000000000L;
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
            if (dataInputStream.readInt() != 1) {
                return;
            }
            initialized = dataInputStream.readBoolean();
            alive = dataInputStream.readBoolean();
            zoneId = dataInputStream.readInt();
            zoneId = 0;
            respawnAt = dataInputStream.readLong();
            savedHp = dataInputStream.readLong();
            if (zoneId < 0 || zoneId > 7) {
                zoneId = -1;
            }
            if (savedHp < 0L || savedHp > 8000000000L) {
                savedHp = 8000000000L;
            }
            if (alive && zoneId < 0) {
                initialized = false;
                alive = false;
                savedHp = 8000000000L;
                respawnAt = 0L;
            }
        }
        catch (Throwable throwable) {
            initialized = false;
            alive = false;
            zoneId = -1;
            respawnAt = 0L;
            savedHp = 8000000000L;
        }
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
            dataOutputStream.writeInt(1);
            dataOutputStream.writeBoolean(initialized);
            dataOutputStream.writeBoolean(alive);
            dataOutputStream.writeInt(zoneId);
            dataOutputStream.writeLong(respawnAt);
            dataOutputStream.writeLong(savedHp);
            dataOutputStream.flush();
            String string = scopeKey != null ? scopeKey : BASE_KEY;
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
        savedHp = 8000000000L;
    }

    public static long rollBaseDamage() {
        return 200000L + (long)(Math.random() * 300001.0);
    }
}

