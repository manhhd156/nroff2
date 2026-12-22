/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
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
import patch.Bind23Runtime;
import patch.DH23Access;
import patch.GalaxyWarriorChiselDrop;
import patch.Notice;
import patch.OfflineZone;
import patch.PlayerScope;
import patch.Store;
import patch.WorldBossNativeClock;

public final class GalaxyWarriorChain {
    public static final int BUJIN = -30220;
    public static final int KOGU = -30221;
    public static final int ZANGYA = -30222;
    public static final int BIDO = -30223;
    public static final int BOJACK = -30224;
    public static final int SUPER_BOJACK = -30225;
    private static final int[] IDS = new int[]{-30220, -30221, -30222, -30223, -30224, -30225};
    private static final String[] NAMES = new String[]{"Bujin", "Kogu", "Zangya", "Bido", "Bojack", "Super Bojack"};
    private static final int[] HEAD = new int[]{341, 329, 332, 335, 323, 326};
    private static final int[] BODY = new int[]{342, 330, 333, 336, 324, 327};
    private static final int[] LEG = new int[]{343, 331, 334, 337, 325, 328};
    private static final int[] COSTUME = new int[]{423, 424, 425, 426, 427, 428};
    private static final long[] HP = new long[]{2000000L, 2000000L, 2000000L, 2000000L, 5000000L, 10000000L};
    private static final int[] SPAWN_X = new int[]{300, 450, 600, 750, 900, 600};
    private static final int[] OPTION_IDS = new int[]{77, 50, 103, 14};
    private static final int[] EARTH_MAPS = new int[]{3, 4, 6, 27, 28, 29, 30};
    private static final String[] EARTH_NAMES = new String[]{"R\u1eebng n\u1ea5m", "R\u1eebng x\u01b0\u01a1ng", "\u0110\u00f4ng Karin", "R\u1eebng Bamboo", "R\u1eebng d\u01b0\u01a1ng x\u1ec9", "Nam Kame", "\u0110\u1ea3o Bulong"};
    private static final long RESPAWN_MS = 1800000L;
    private static final long BIND_CD_MS = 30000L;
    private static final int BIND_MS = 5000;
    private static final int MAGIC = 1196901169;
    private static final int VERSION = 1;
    private static final String STATE_KEY = "gwc1";
    private static int phase;
    private static int aliveMask;
    private static int groupMap;
    private static int groupZone;
    private static int superMap;
    private static int superZone;
    private static long respawnAt;
    private static long nextBindAt;
    private static boolean openingBindDone;
    private static boolean initialized;
    private static String scopeKey;
    private static boolean registered;
    private static long nextRegistryCheck;
    private static Method registerMethod;
    private static Field registryField;
    private static Field idField;
    private static Field mapField;
    private static Method nativeBindRegister;
    private static Method bossBindVisual;

    private GalaxyWarriorChain() {
    }

    public static boolean isBossId(int n2) {
        return GalaxyWarriorChain.index(n2) >= 0;
    }

    public static boolean trackedAfter(boolean bl2, int n2) {
        return bl2 || GalaxyWarriorChain.isBossId(n2);
    }

    public static int headPartForStatus(int n2, String string) {
        if (string == null) {
            return n2;
        }
        if (string.startsWith("Super Bojack")) {
            return 326;
        }
        if (string.startsWith("Bojack")) {
            return 323;
        }
        return n2;
    }

    private static int index(int n2) {
        for (int i = 0; i < IDS.length; ++i) {
            if (IDS[i] != n2) continue;
            return i;
        }
        return -1;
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
            int n4 = (int)(System.currentTimeMillis() & Integer.MAX_VALUE);
            return n4 % n2;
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
            phase = 0;
            aliveMask = 31;
            groupMap = 3;
            groupZone = 0;
            superMap = 4;
            superZone = 0;
            respawnAt = 0L;
            nextBindAt = 0L;
            openingBindDone = false;
        }
    }

    private static void saveState() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1196901169);
            dataOutputStream.writeInt(1);
            dataOutputStream.writeInt(phase);
            dataOutputStream.writeInt(aliveMask);
            dataOutputStream.writeInt(groupMap);
            dataOutputStream.writeInt(groupZone);
            dataOutputStream.writeInt(superMap);
            dataOutputStream.writeInt(superZone);
            dataOutputStream.writeLong(respawnAt);
            dataOutputStream.writeLong(nextBindAt);
            dataOutputStream.writeBoolean(openingBindDone);
            dataOutputStream.flush();
            Store.write(scopeKey, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean loadState() {
        try {
            byte[] byArray = Store.read(scopeKey);
            if (byArray == null || byArray.length < 40) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1196901169) {
                return false;
            }
            if (dataInputStream.readInt() != 1) {
                return false;
            }
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readInt();
            int n5 = dataInputStream.readInt();
            int n6 = dataInputStream.readInt();
            int n7 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            long l3 = dataInputStream.readLong();
            boolean bl2 = dataInputStream.readBoolean();
            if (n2 < 0 || n2 > 2) {
                return false;
            }
            if (!GalaxyWarriorChain.validMap(n4) || !GalaxyWarriorChain.validMap(n6)) {
                return false;
            }
            if (n5 < 0 || n5 > 7 || n7 < 0 || n7 > 7) {
                return false;
            }
            if (n3 < 0 || n3 > 31) {
                return false;
            }
            phase = n2;
            aliveMask = n3;
            groupMap = n4;
            groupZone = n5;
            superMap = n6;
            superZone = n7;
            respawnAt = l2;
            nextBindAt = l3;
            openingBindDone = bl2;
            if (phase == 0 && aliveMask == 0) {
                phase = 1;
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean validMap(int n2) {
        for (int i = 0; i < EARTH_MAPS.length; ++i) {
            if (EARTH_MAPS[i] != n2) continue;
            return true;
        }
        return false;
    }

    private static int randomMap() {
        return EARTH_MAPS[GalaxyWarriorChain.random(EARTH_MAPS.length)];
    }

    private static int randomDifferentMap(int n2) {
        if (EARTH_MAPS.length <= 1) {
            return EARTH_MAPS[0];
        }
        int n3 = GalaxyWarriorChain.random(EARTH_MAPS.length);
        for (int i = 0; i < EARTH_MAPS.length; ++i) {
            int n4 = EARTH_MAPS[(n3 + i) % EARTH_MAPS.length];
            if (n4 == n2) continue;
            return n4;
        }
        return EARTH_MAPS[n3];
    }

    private static String mapName(int n2) {
        for (int i = 0; i < EARTH_MAPS.length; ++i) {
            if (EARTH_MAPS[i] != n2) continue;
            return EARTH_NAMES[i];
        }
        return "Tr\u00e1i \u0110\u1ea5t";
    }

    private static void announceGroup() {
        try {
            Notice.boss("C\u00e1c Chi\u1ebfn binh Ng\u00e2n H\u00e0 \u0111\u00e3 xu\u1ea5t hi\u1ec7n t\u1ea1i " + GalaxyWarriorChain.mapName(groupMap) + ".");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void announceSuper() {
        try {
            Notice.boss("Super Bojack \u0111\u00e3 xu\u1ea5t hi\u1ec7n t\u1ea1i " + GalaxyWarriorChain.mapName(superMap) + ".");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void startGroup(boolean bl2) {
        phase = 0;
        aliveMask = 31;
        groupMap = GalaxyWarriorChain.randomMap();
        groupZone = GalaxyWarriorChain.random(8);
        superMap = GalaxyWarriorChain.randomDifferentMap(groupMap);
        superZone = GalaxyWarriorChain.random(8);
        respawnAt = 0L;
        nextBindAt = 0L;
        openingBindDone = false;
        GalaxyWarriorChain.syncDefinitionMap();
        GalaxyWarriorChain.saveState();
        if (bl2) {
            GalaxyWarriorChain.announceGroup();
        }
    }

    private static void startSuper() {
        phase = 1;
        superMap = GalaxyWarriorChain.randomDifferentMap(groupMap);
        superZone = GalaxyWarriorChain.random(8);
        nextBindAt = 0L;
        openingBindDone = true;
        respawnAt = 0L;
        GalaxyWarriorChain.syncDefinitionMap();
        GalaxyWarriorChain.saveState();
        GalaxyWarriorChain.announceSuper();
    }

    private static void finishChain() {
        phase = 2;
        aliveMask = 0;
        respawnAt = GalaxyWarriorChain.now() + 1800000L;
        nextBindAt = 0L;
        openingBindDone = true;
        GalaxyWarriorChain.syncDefinitionMap();
        GalaxyWarriorChain.saveState();
    }

    private static void ensureInitialized() {
        try {
            if ("none".equals(PlayerScope.id())) {
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        GalaxyWarriorChain.scopeSync();
        if (initialized) {
            return;
        }
        initialized = true;
        if (!GalaxyWarriorChain.loadState()) {
            GalaxyWarriorChain.startGroup(true);
        } else {
            GalaxyWarriorChain.syncDefinitionMap();
        }
    }

    private static void resolveRegistryReflection() throws Exception {
        if (registerMethod != null) {
            return;
        }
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

    private static Object findDefinition(int n2) {
        try {
            GalaxyWarriorChain.resolveRegistryReflection();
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

    private static int desiredMap(int n2) {
        if (n2 >= 0 && n2 < 5) {
            if (phase == 0 && (aliveMask & 1 << n2) != 0) {
                return groupMap;
            }
            return -9999;
        }
        if (n2 == 5) {
            return phase == 1 ? superMap : -9999;
        }
        return -9999;
    }

    private static void registerOne(int n2) {
        try {
            GalaxyWarriorChain.resolveRegistryReflection();
            Object[] objectArray = new Object[]{-9999, -9999, IDS[n2], 0, GalaxyWarriorChain.desiredMap(n2), 2, NAMES[n2], HEAD[n2], BODY[n2], LEG[n2], HP[n2], n2 == 5 ? 40000 : 20000, SPAWN_X[n2]};
            registerMethod.invoke(null, objectArray);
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
        for (n2 = 0; n2 < IDS.length; ++n2) {
            if (GalaxyWarriorChain.findDefinition(IDS[n2]) != null) continue;
            GalaxyWarriorChain.registerOne(n2);
        }
        registered = true;
        for (n2 = 0; n2 < IDS.length; ++n2) {
            if (GalaxyWarriorChain.findDefinition(IDS[n2]) != null) continue;
            registered = false;
        }
        if (registered) {
            GalaxyWarriorChain.syncDefinitionMap();
        }
    }

    private static void syncDefinitionMap() {
        try {
            for (int i = 0; i < IDS.length; ++i) {
                Object object = GalaxyWarriorChain.findDefinition(IDS[i]);
                if (object == null) continue;
                mapField.setInt(object, GalaxyWarriorChain.desiredMap(i));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int currentZone() {
        try {
            return OfflineZone.current();
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static boolean playerInGroupZone() {
        try {
            return ba.pU == groupMap && GalaxyWarriorChain.currentZone() == groupZone;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static c_0 findActor(int n2) {
        try {
            O o = am.U;
            if (o == null) {
                return null;
            }
            for (int i = 0; i < o.size(); ++i) {
                c_0 c_02;
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof c_0) || DH23Access.z(c_02 = (c_0)e2) != n2 || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static int aliveCount() {
        int n2 = 0;
        for (int i = 0; i < 5; ++i) {
            if ((aliveMask & 1 << i) == 0) continue;
            ++n2;
        }
        return n2;
    }

    private static int presentAliveCount() {
        int n2 = 0;
        for (int i = 0; i < 5; ++i) {
            if ((aliveMask & 1 << i) == 0 || GalaxyWarriorChain.findActor(IDS[i]) == null) continue;
            ++n2;
        }
        return n2;
    }

    private static void resolveNativeBind() {
        Method[] methodArray;
        if (nativeBindRegister == null) {
            try {
                methodArray = Class.forName("a.a.P");
                nativeBindRegister = methodArray.getDeclaredMethod("e", c_0.class, Integer.TYPE, Integer.TYPE);
                nativeBindRegister.setAccessible(true);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (bossBindVisual == null) {
            try {
                methodArray = c_0.class.getDeclaredMethods();
                for (int i = 0; i < methodArray.length; ++i) {
                    Method method = methodArray[i];
                    Class<?>[] classArray = method.getParameterTypes();
                    if (!"b".equals(method.getName()) || classArray.length != 1 || classArray[0] != c_0.class || method.getReturnType() != Void.TYPE) continue;
                    method.setAccessible(true);
                    bossBindVisual = method;
                    break;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void castBind(c_0 c_02, c_0 c_03) {
        if (c_02 == null || c_03 == null) {
            Bind23Runtime.trackFixed(c_02, c_03, 5000);
            return;
        }
        try {
            c_03.bi = 32;
            GalaxyWarriorChain.resolveNativeBind();
            if (bossBindVisual != null) {
                bossBindVisual.invoke(c_02, c_03);
            }
            if (nativeBindRegister != null) {
                nativeBindRegister.invoke(null, c_03, 23, 5000);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        Bind23Runtime.trackFixed(c_02, c_03, 5000);
    }

    private static void openingBind() {
        c_0 c_02;
        try {
            c_02 = DH23Access.player();
        }
        catch (Throwable throwable) {
            return;
        }
        if (c_02 == null) {
            return;
        }
        for (int i = 0; i < 5; ++i) {
            c_0 c_03;
            if ((aliveMask & 1 << i) == 0 || (c_03 = GalaxyWarriorChain.findActor(IDS[i])) == null) continue;
            GalaxyWarriorChain.castBind(c_03, c_02);
        }
    }

    private static void periodicBind() {
        int n2;
        c_0 c_02;
        int n3 = GalaxyWarriorChain.aliveCount();
        int n4 = n3 - 3;
        if (n4 <= 0) {
            return;
        }
        if (n4 > 2) {
            n4 = 2;
        }
        int n5 = 1;
        if (n4 >= 2 && GalaxyWarriorChain.random(2) == 1) {
            n5 = 2;
        }
        try {
            c_02 = DH23Access.player();
        }
        catch (Throwable throwable) {
            return;
        }
        if (c_02 == null) {
            return;
        }
        int[] nArray = new int[5];
        int n6 = 0;
        for (n2 = 0; n2 < 5; ++n2) {
            if ((aliveMask & 1 << n2) == 0 || GalaxyWarriorChain.findActor(IDS[n2]) == null) continue;
            nArray[n6++] = n2;
        }
        if (n6 == 0) {
            return;
        }
        if (n5 > n6) {
            n5 = n6;
        }
        for (n2 = 0; n2 < n5; ++n2) {
            int n7 = GalaxyWarriorChain.random(n6 - n2);
            int n8 = nArray[n7];
            nArray[n7] = nArray[n6 - n2 - 1];
            c_0 c_03 = GalaxyWarriorChain.findActor(IDS[n8]);
            if (c_03 == null) continue;
            GalaxyWarriorChain.castBind(c_03, c_02);
        }
    }

    private static void bindTick(long l2) {
        if (phase != 0 || aliveMask == 0 || !GalaxyWarriorChain.playerInGroupZone()) {
            return;
        }
        int n2 = GalaxyWarriorChain.aliveCount();
        if (n2 <= 0) {
            return;
        }
        if (!openingBindDone) {
            if (GalaxyWarriorChain.presentAliveCount() < n2) {
                return;
            }
            GalaxyWarriorChain.openingBind();
            openingBindDone = true;
            nextBindAt = l2 + 30000L;
            GalaxyWarriorChain.saveState();
            return;
        }
        if (nextBindAt <= 0L) {
            nextBindAt = l2 + 30000L;
        }
        if (l2 >= nextBindAt) {
            GalaxyWarriorChain.periodicBind();
            nextBindAt = l2 + 30000L;
            GalaxyWarriorChain.saveState();
        }
    }

    public static synchronized void tick() {
        GalaxyWarriorChain.scopeSync();
        long l2 = GalaxyWarriorChain.now();
        GalaxyWarriorChain.ensureRegistered(l2);
        try {
            if (DH23Access.player() == null) {
                return;
            }
        }
        catch (Throwable throwable) {
            return;
        }
        GalaxyWarriorChain.ensureInitialized();
        if (phase == 2 && respawnAt > 0L && l2 >= respawnAt) {
            GalaxyWarriorChain.startGroup(true);
        }
        GalaxyWarriorChain.bindTick(l2);
    }

    private static int groupIndex(int n2) {
        int n3 = GalaxyWarriorChain.index(n2);
        return n3 >= 0 && n3 < 5 ? n3 : -1;
    }

    public static synchronized boolean allowedFor(int n2, int n3) {
        int n4 = GalaxyWarriorChain.index(n2);
        if (n4 < 0) {
            return false;
        }
        GalaxyWarriorChain.ensureInitialized();
        int n5 = GalaxyWarriorChain.currentZone();
        if (n4 < 5) {
            return phase == 0 && (aliveMask & 1 << n4) != 0 && n3 == groupMap && n5 == groupZone;
        }
        return phase == 1 && n3 == superMap && n5 == superZone;
    }

    public static boolean allowedAfter(boolean bl2, int n2, int n3) {
        if (!GalaxyWarriorChain.isBossId(n2)) {
            return bl2;
        }
        return GalaxyWarriorChain.allowedFor(n2, n3);
    }

    public static boolean nativeEligibleAfter(boolean bl2, c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return bl2;
        }
        try {
            n2 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return bl2;
        }
        int n3 = GalaxyWarriorChain.index(n2);
        if (n3 < 0) {
            return bl2;
        }
        GalaxyWarriorChain.ensureInitialized();
        if (n3 < 5) {
            return phase == 0 && (aliveMask & 1 << n3) != 0;
        }
        return phase == 1;
    }

    public static long adjustDamage(long l2, int n2) {
        int n3 = GalaxyWarriorChain.index(n2);
        if (n3 < 0) {
            return l2;
        }
        if (n3 == 5) {
            return 20000L + (long)GalaxyWarriorChain.random(20001);
        }
        return 10000L + (long)GalaxyWarriorChain.random(10001);
    }

    private static m anchor(c_0 c_02, int n2) {
        m m2 = new m();
        m2.cp = DH23Access.x(c_02) + n2;
        m2.cq = DH23Access.ypos(c_02);
        m2.cI = 1;
        return m2;
    }

    private static void dropCostume(c_0 c_02, int n2) {
        int[] nArray = new int[OPTION_IDS.length];
        for (int i = 0; i < nArray.length; ++i) {
            nArray[i] = 5 + GalaxyWarriorChain.random(6);
        }
        try {
            BGAccess.dropOptions(GalaxyWarriorChain.anchor(c_02, -12), COSTUME[n2], 1, OPTION_IDS, nArray);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void dropRuby(c_0 c_02, int n2, int n3) {
        try {
            int n4 = n2 + GalaxyWarriorChain.random(n3 - n2 + 1);
            BGAccess.drop5(GalaxyWarriorChain.anchor(c_02, 12), 77, n4, -1, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void dropFragment(c_0 c_02) {
        try {
            BGAccess.drop5(GalaxyWarriorChain.anchor(c_02, 0), 1070, 1, -1, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void dropGroupLoot(c_0 c_02, int n2) {
        GalaxyWarriorChiselDrop.tryDrop(c_02, n2);
        GalaxyWarriorChain.dropCostume(c_02, n2);
        GalaxyWarriorChain.dropFragment(c_02);
        GalaxyWarriorChain.dropRuby(c_02, 10, 30);
    }

    private static void dropSuperLoot(c_0 c_02) {
        GalaxyWarriorChain.dropCostume(c_02, 5);
        GalaxyWarriorChain.dropRuby(c_02, 20, 30);
    }

    private static synchronized boolean onDead(c_0 c_02) {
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
        int n3 = GalaxyWarriorChain.index(n2);
        if (n3 < 0) {
            return false;
        }
        GalaxyWarriorChain.ensureInitialized();
        if (n3 < 5) {
            int n4 = 1 << n3;
            if (phase != 0 || (aliveMask & n4) == 0) {
                return true;
            }
            GalaxyWarriorChain.dropGroupLoot(c_02, n3);
            GalaxyWarriorChain.saveState();
            GalaxyWarriorChain.syncDefinitionMap();
            if ((aliveMask &= ~n4) == 0) {
                GalaxyWarriorChain.startSuper();
            }
            return true;
        }
        if (phase == 1) {
            GalaxyWarriorChain.dropSuperLoot(c_02);
            GalaxyWarriorChain.finishChain();
        }
        return true;
    }

    public static boolean onDeadAfter(boolean bl2, c_0 c_02) {
        int n2;
        try {
            n2 = c_02 == null ? 0 : DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return bl2;
        }
        if (!GalaxyWarriorChain.isBossId(n2)) {
            return bl2;
        }
        return GalaxyWarriorChain.onDead(c_02);
    }

    private static String remain(long l2) {
        long l3 = l2 - GalaxyWarriorChain.now();
        if (l3 < 0L) {
            l3 = 0L;
        }
        long l4 = (l3 + 999L) / 1000L;
        long l5 = l4 / 60L;
        l4 %= 60L;
        if (l5 > 0L) {
            return l5 + "p" + l4 + "s";
        }
        return l4 + "s";
    }

    public static synchronized String statusLine() {
        GalaxyWarriorChain.ensureInitialized();
        StringBuffer stringBuffer = new StringBuffer("Chi\u1ebfn binh Ng\u00e2n H\u00e0\nBojack - ");
        if (phase == 0) {
            stringBuffer.append(GalaxyWarriorChain.mapName(groupMap));
        } else if (phase == 1) {
            stringBuffer.append("\u0111\u00e3 b\u1ecb ti\u00eau di\u1ec7t");
        } else {
            stringBuffer.append("xu\u1ea5t hi\u1ec7n l\u1ea1i sau ").append(GalaxyWarriorChain.remain(respawnAt));
        }
        stringBuffer.append("\nSuper Bojack - ");
        if (phase == 1) {
            stringBuffer.append(GalaxyWarriorChain.mapName(superMap));
        } else if (phase == 0) {
            stringBuffer.append("ch\u1edd chu\u1ed7i");
        } else {
            stringBuffer.append("ch\u1edd chu\u1ed7i");
        }
        return stringBuffer.toString();
    }

    static {
        groupMap = 3;
        superMap = 4;
    }
}

