/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.c_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BGAccess;
import patch.DH23Access;
import patch.FutureBlackChain;
import patch.NamekSquadChiselDrop;
import patch.Notice;
import patch.OfflineZone;
import patch.PlayerScope;
import patch.Store;
import patch.WorldBossBalance;
import patch.WorldBossNativeClock;

public final class NamekSquadWorldChain {
    public static final int NUMBER4 = -30210;
    public static final int NUMBER3 = -30211;
    public static final int NUMBER2 = -30212;
    public static final int NUMBER1 = -30213;
    public static final int CAPTAIN = -30214;
    private static final int[] IDS = new int[]{-30210, -30211, -30212, -30213, -30214};
    private static final String[] NAMES = new String[]{"S\u1ed1 4", "S\u1ed1 3", "S\u1ed1 2", "S\u1ed1 1", "Ti\u1ec3u \u0111\u1ed9i tr\u01b0\u1edfng"};
    private static final int[] HEAD = new int[]{168, 174, 171, 177, 180};
    private static final int[] BODY = new int[]{169, 175, 172, 178, 181};
    private static final int[] LEG = new int[]{170, 176, 173, 179, 182};
    private static final long[] HP = new long[]{1000000L, 2000000L, 4000000L, 8000000L, 10000000L};
    private static final int[] SPAWN_X = new int[]{680, 720, 760, 800, 840};
    private static final int[] COSTUME = new int[]{429, 430, 431, 432, 433};
    private static final int[] MAPS;
    private static final int[] OPTION_IDS;
    private static final long RESPAWN_MS = 1800000L;
    private static final String STATE_KEY = "nksq2";
    private static final int MAGIC = 1314084658;
    private static int stage;
    private static int mapId;
    private static int zoneId;
    private static long respawnAt;
    private static boolean initialized;
    private static String scopeKey;
    private static boolean registered;
    private static long nextRegistryCheck;
    private static Method registerMethod;
    private static Field registryField;
    private static Field idField;
    private static Field mapField;
    private static Field armorField;

    private NamekSquadWorldChain() {
    }

    public static boolean isBossId(int n2) {
        return NamekSquadWorldChain.index(n2) >= 0;
    }

    private static int index(int n2) {
        if (n2 == -30214 && ba.pU == 214) {
            return -1;
        }
        for (int i = 0; i < IDS.length; ++i) {
            if (IDS[i] != n2) continue;
            return i;
        }
        return -1;
    }

    private static void scopeSync() {
        String string;
        try {
            string = PlayerScope.key(STATE_KEY);
        }
        catch (Throwable throwable) {
            string = STATE_KEY;
        }
        if (scopeKey == null || !scopeKey.equals(string)) {
            scopeKey = string;
            initialized = false;
            stage = 0;
            mapId = 10;
            zoneId = 0;
            respawnAt = 0L;
        }
    }

    private static boolean playerReady() {
        try {
            return DH23Access.player() != null;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int random(int n2) {
        if (n2 <= 0) {
            return 0;
        }
        try {
            int n3 = BGAccess.random(n2);
            if (n3 < 0) {
                n3 = -n3;
            }
            return n3 % n2;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static int randomMap() {
        return MAPS[NamekSquadWorldChain.random(MAPS.length)];
    }

    private static String mapName(int n2) {
        switch (n2) {
            case 10: {
                return "Thung l\u0169ng Namec";
            }
            case 11: {
                return "Thung l\u0169ng Maima";
            }
            case 12: {
                return "V\u1ef1c Maima";
            }
            case 13: {
                return "\u0110\u1ea3o Guru";
            }
            case 31: {
                return "N\u00fai hoa v\u00e0ng";
            }
            case 32: {
                return "N\u00fai hoa t\u00edm";
            }
            case 33: {
                return "Nam Guru";
            }
            case 34: {
                return "\u0110\u00f4ng Nam Guru";
            }
        }
        return "h\u00e0nh tinh Namec";
    }

    private static void announceSpawn() {
        try {
            Notice.boss(new StringBuilder().append("Ti\u1ec3u \u0111\u1ed9i s\u00e1t th\u1ee7 \u0111\u00e3 xu\u1ea5t hi\u1ec7n t\u1ea1i ").append(NamekSquadWorldChain.mapName(mapId)).toString());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void announceActive() {
    }

    private static void saveState() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1314084658);
            dataOutputStream.writeInt(stage);
            dataOutputStream.writeInt(mapId);
            dataOutputStream.writeInt(zoneId);
            dataOutputStream.writeLong(respawnAt);
            dataOutputStream.flush();
            Store.write(PlayerScope.key(STATE_KEY), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean validMap(int n2) {
        for (int i = 0; i < MAPS.length; ++i) {
            if (MAPS[i] != n2) continue;
            return true;
        }
        return false;
    }

    private static boolean loadState() {
        try {
            byte[] byArray = Store.read(PlayerScope.key(STATE_KEY));
            if (byArray == null || byArray.length < 24) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1314084658) {
                return false;
            }
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            if (n2 < 0 || n2 > 5 || !NamekSquadWorldChain.validMap(n3) || n4 < 0 || n4 >= 8) {
                return false;
            }
            stage = n2;
            mapId = n3;
            zoneId = n4;
            respawnAt = l2;
            if (stage <= 4) {
                respawnAt = 0L;
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void startCycle(boolean bl2) {
        stage = 0;
        mapId = NamekSquadWorldChain.randomMap();
        zoneId = NamekSquadWorldChain.random(8);
        respawnAt = 0L;
        NamekSquadWorldChain.syncDefinitionMap();
        NamekSquadWorldChain.saveState();
        if (bl2) {
            NamekSquadWorldChain.announceSpawn();
        }
    }

    private static void resolveRegistryReflection() throws Exception {
        if (registerMethod == null) {
            Class<?> clazz = Class.forName("a.a.d");
            Class[] classArray = new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE};
            registerMethod = clazz.getDeclaredMethod("a", classArray);
            registerMethod.setAccessible(true);
            registryField = clazz.getDeclaredField("a");
            registryField.setAccessible(true);
            Class<?> clazz2 = Class.forName("a.a.d$a");
            idField = clazz2.getDeclaredField("vN");
            idField.setAccessible(true);
            mapField = clazz2.getDeclaredField("vP");
            mapField.setAccessible(true);
        }
    }

    private static Object findDefinition(int n2) {
        try {
            NamekSquadWorldChain.resolveRegistryReflection();
            Object[] objectArray = (Object[])registryField.get(null);
            if (objectArray == null) {
                return null;
            }
            for (int i = 0; i < objectArray.length; ++i) {
                Object object = objectArray[i];
                if (object == null || idField.getInt(object) != n2) continue;
                return object;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void registerOne(int n2) {
        try {
            NamekSquadWorldChain.resolveRegistryReflection();
            registerMethod.invoke(null, -9999, -9999, IDS[n2], 0, mapId, 2, NAMES[n2], HEAD[n2], BODY[n2], LEG[n2], HP[n2], 50000, SPAWN_X[n2]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensureRegistered(long l2) {
        int n2;
        if (registered && l2 < nextRegistryCheck) {
            return;
        }
        nextRegistryCheck = l2 + 750L;
        boolean bl2 = true;
        for (n2 = 0; n2 < IDS.length; ++n2) {
            if (NamekSquadWorldChain.findDefinition(IDS[n2]) != null) continue;
            bl2 = false;
            NamekSquadWorldChain.registerOne(n2);
        }
        registered = true;
        for (n2 = 0; n2 < IDS.length; ++n2) {
            if (NamekSquadWorldChain.findDefinition(IDS[n2]) != null) continue;
            registered = false;
        }
        if (registered) {
            NamekSquadWorldChain.syncDefinitionMap();
        }
    }

    private static void syncDefinitionMap() {
        for (int i = 0; i < IDS.length; ++i) {
            try {
                Object object = NamekSquadWorldChain.findDefinition(IDS[i]);
                if (object == null) continue;
                mapField.setInt(object, mapId);
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void ensureInitialized() {
        if (PlayerScope.id().equals("none")) {
            return;
        }
        NamekSquadWorldChain.scopeSync();
        if (initialized) {
            return;
        }
        initialized = true;
        if (!NamekSquadWorldChain.loadState()) {
            NamekSquadWorldChain.startCycle(true);
        } else {
            NamekSquadWorldChain.syncDefinitionMap();
        }
    }

    public static synchronized void tick() {
        long l2;
        NamekSquadWorldChain.scopeSync();
        try {
            l2 = WorldBossNativeClock.nowMillis();
        }
        catch (Throwable throwable) {
            l2 = System.currentTimeMillis();
        }
        NamekSquadWorldChain.ensureRegistered(l2);
        if (!NamekSquadWorldChain.playerReady()) {
            return;
        }
        NamekSquadWorldChain.ensureInitialized();
        if (stage == 5 && respawnAt > 0L && l2 >= respawnAt) {
            NamekSquadWorldChain.startCycle(true);
        }
        NamekSquadWorldChain.setArmorOnPresentBosses();
    }

    public static synchronized int allowed(int n2, int n3) {
        int n4;
        block6: {
            n4 = NamekSquadWorldChain.index(n2);
            if (n4 < 0) {
                return -1;
            }
            NamekSquadWorldChain.ensureInitialized();
            if (stage < 0 || stage > 4) {
                return 0;
            }
            if (n3 != mapId) {
                return 0;
            }
            try {
                if (OfflineZone.current() != zoneId) {
                    return 0;
                }
            }
            catch (Throwable throwable) {
                if (zoneId == 0) break block6;
                return 0;
            }
        }
        return n4 >= stage ? 1 : 0;
    }

    public static synchronized boolean dormant(c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return false;
        }
        try {
            n2 = NamekSquadWorldChain.index(DH23Access.z(c_02));
        }
        catch (Throwable throwable) {
            return false;
        }
        if (n2 < 0) {
            return false;
        }
        NamekSquadWorldChain.ensureInitialized();
        return stage >= 0 && stage <= 4 && n2 > stage;
    }

    public static synchronized boolean blockIncomingDamage(c_0 c_02) {
        return NamekSquadWorldChain.dormant(c_02);
    }

    public static synchronized boolean nativeEligible(boolean bl2, c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return bl2;
        }
        try {
            n2 = NamekSquadWorldChain.index(DH23Access.z(c_02));
        }
        catch (Throwable throwable) {
            return bl2;
        }
        if (n2 < 0) {
            return bl2;
        }
        NamekSquadWorldChain.ensureInitialized();
        return bl2 && stage >= 0 && stage <= 4 && n2 == stage;
    }

    public static long adjustDamage(long l2, int n2) {
        if (!NamekSquadWorldChain.isBossId(n2)) {
            return l2;
        }
        return 10000L + (long)NamekSquadWorldChain.random(40001);
    }

    private static void setArmor(c_0 c_02, long l2) {
        if (c_02 == null) {
            return;
        }
        try {
            if (armorField == null) {
                armorField = c_02.getClass().getDeclaredField("g");
                armorField.setAccessible(true);
            }
            armorField.setLong(c_02, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static long adjustIncomingDamage(long l2, c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return l2;
        }
        try {
            n2 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return l2;
        }
        if (!NamekSquadWorldChain.isBossId(n2)) {
            return l2;
        }
        if (NamekSquadWorldChain.dormant(c_02)) {
            return 0L;
        }
        NamekSquadWorldChain.setArmor(c_02, 400L);
        long l3 = l2 - 400L;
        return l3 > 0L ? l3 : 1L;
    }

    private static void setArmorOnPresentBosses() {
        try {
            if (am.U == null) {
                return;
            }
            for (int i = 0; i < am.U.size(); ++i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || !NamekSquadWorldChain.isBossId(DH23Access.z(c_02 = (c_0)e2))) continue;
                NamekSquadWorldChain.setArmor(c_02, 400L);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static m anchor(c_0 c_02, int n2) {
        m m2 = new m();
        m2.cp = DH23Access.x(c_02) + n2;
        m2.cq = DH23Access.ypos(c_02);
        m2.cI = 1;
        return m2;
    }

    private static void dropLoot(c_0 c_02, int n2) {
        NamekSquadChiselDrop.tryDrop(c_02, n2);
        if (c_02 == null || n2 < 0 || n2 >= COSTUME.length) {
            return;
        }
        try {
            int n3 = OPTION_IDS[NamekSquadWorldChain.random(OPTION_IDS.length)];
            int n4 = 5 + NamekSquadWorldChain.random(6);
            BGAccess.dropOptions(NamekSquadWorldChain.anchor(c_02, -12), COSTUME[n2], 1, new int[]{n3}, new int[]{n4});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BGAccess.drop5(NamekSquadWorldChain.anchor(c_02, 0), 1070, 1, -1, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BGAccess.drop5(NamekSquadWorldChain.anchor(c_02, 12), 77, 10 + NamekSquadWorldChain.random(21), -1, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean onDead(c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return false;
        }
        try {
            n2 = NamekSquadWorldChain.index(DH23Access.z(c_02));
        }
        catch (Throwable throwable) {
            return false;
        }
        if (n2 < 0) {
            return false;
        }
        NamekSquadWorldChain.ensureInitialized();
        if (stage >= 0 && stage <= 4 && n2 == stage) {
            NamekSquadWorldChain.dropLoot(c_02, n2);
            if (++stage <= 4) {
                respawnAt = 0L;
                NamekSquadWorldChain.saveState();
                NamekSquadWorldChain.announceActive();
            } else {
                long l2;
                try {
                    l2 = WorldBossNativeClock.nowMillis();
                }
                catch (Throwable throwable) {
                    l2 = System.currentTimeMillis();
                }
                respawnAt = l2 + 1800000L;
                NamekSquadWorldChain.saveState();
                try {
                    Notice.boss("");
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        return true;
    }

    public static boolean dormantOrFuture(c_0 c_02) {
        if (NamekSquadWorldChain.dormant(c_02)) {
            return true;
        }
        try {
            return FutureBlackChain.dormantBlack(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean blockIncomingCombined(c_0 c_02) {
        if (NamekSquadWorldChain.dormant(c_02)) {
            return true;
        }
        try {
            return FutureBlackChain.blockIncomingDamage(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean nativeEligibleCombined(boolean bl2, c_0 c_02) {
        boolean bl3 = bl2;
        try {
            bl3 = FutureBlackChain.nativeEligible(bl2, c_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return NamekSquadWorldChain.nativeEligible(bl3, c_02);
    }

    public static long adjustDamageCombined(long l2, int n2) {
        long l3 = l2;
        try {
            l3 = FutureBlackChain.adjustDamage(l2, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return NamekSquadWorldChain.adjustDamage(l3, n2);
    }

    public static long adjustIncomingDamageCombined(long l2, c_0 c_02) {
        int n2 = 0;
        try {
            n2 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (NamekSquadWorldChain.isBossId(n2)) {
            return NamekSquadWorldChain.adjustIncomingDamage(l2, c_02);
        }
        try {
            return WorldBossBalance.adjustIncomingDamage(l2, c_02);
        }
        catch (Throwable throwable) {
            return l2;
        }
    }

    public static boolean allowedResultCombined(boolean bl2, int n2, int n3) {
        int n4 = NamekSquadWorldChain.allowed(n2, n3);
        if (n4 != -1) {
            return n4 != 0;
        }
        try {
            return FutureBlackChain.allowedResult(bl2, n2, n3);
        }
        catch (Throwable throwable) {
            return bl2;
        }
    }

    public static boolean onDeadOrOther(c_0 c_02) {
        int n2 = 0;
        try {
            n2 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (NamekSquadWorldChain.isBossId(n2)) {
            return NamekSquadWorldChain.onDead(c_02);
        }
        try {
            return FutureBlackChain.onDeadOrRabbit(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void tickCombined() {
        NamekSquadWorldChain.tick();
        try {
            FutureBlackChain.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized int currentStage() {
        NamekSquadWorldChain.ensureInitialized();
        return stage;
    }

    public static synchronized int currentMap() {
        NamekSquadWorldChain.ensureInitialized();
        return mapId;
    }

    public static synchronized long respawnAt() {
        NamekSquadWorldChain.ensureInitialized();
        return respawnAt;
    }

    static {
        int[] nArray = new int[7];
        nArray[0] = 10;
        nArray[1] = 11;
        nArray[2] = 12;
        nArray[3] = 31;
        nArray[4] = 32;
        nArray[5] = 33;
        nArray[6] = 34;
        MAPS = nArray;
        OPTION_IDS = new int[]{77, 50, 103, 14};
        mapId = 10;
    }

    public static synchronized String statusLine() {
        NamekSquadWorldChain.ensureInitialized();
        StringBuffer stringBuffer = new StringBuffer("Ti\u1ec3u \u0111\u1ed9i s\u00e1t th\u1ee7\nS\u1ed1 4 - ");
        if (stage <= 4) {
            stringBuffer.append(NamekSquadWorldChain.mapName(mapId));
        } else {
            long l2 = respawnAt - WorldBossNativeClock.nowMillis();
            if (l2 > 0L) {
                stringBuffer.append("xu\u1ea5t hi\u1ec7n l\u1ea1i sau ").append((l2 + 59999L) / 60000L).append(" ph\u00fat");
            } else {
                stringBuffer.append("s\u1eafp xu\u1ea5t hi\u1ec7n");
            }
        }
        return stringBuffer.toString();
    }
}

