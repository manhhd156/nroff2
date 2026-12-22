/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.av_0;
import a.ba;
import a.c_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import patch.GohanBeastWorldBoss;
import patch.GokuMuiWorldBoss;
import patch.GokuUiZIntro;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.Store;

public final class OfflineZone {
    private static final int COUNT = 8;
    private static final int CAPACITY = 15;
    private static final int[] people = new int[8];
    private static int currentMap = Integer.MIN_VALUE;
    private static int currentZone = 0;
    private static int pendingMap = Integer.MIN_VALUE;
    private static int pendingZone = 0;
    private static boolean pendingZoneSwitch;
    private static int restoreTicks;
    private static final Hashtable mobStates;
    private static final int MOB_REC = 11;
    private static final Hashtable bossZones;
    private static boolean bossZonesLoaded;
    private static String bossStoreKey;
    private static final int BOSS_ZONE_MAGIC = 1331319345;

    private OfflineZone() {
    }

    private static int clampZone(int n2) {
        if (n2 < 0) {
            return 0;
        }
        if (n2 >= 8) {
            return 7;
        }
        return n2;
    }

    private static int colorState(int n2) {
        if (n2 > 11) {
            return 2;
        }
        if (n2 >= 7) {
            return 1;
        }
        return 0;
    }

    private static boolean canChangeZoneMap(int n2) {
        if (n2 == 21 || n2 == 22 || n2 == 23 || n2 == 102) {
            return false;
        }
        if (n2 == 45 || n2 == 46 || n2 == 47) {
            return false;
        }
        if (n2 == 48 || n2 == 50 || n2 == 116) {
            return false;
        }
        if (n2 == 51 || n2 == 113 || n2 == 186) {
            return false;
        }
        if (n2 >= 53 && n2 <= 63) {
            return false;
        }
        if (n2 >= 135 && n2 <= 138) {
            return false;
        }
        if (n2 >= 141 && n2 <= 143) {
            return false;
        }
        return n2 != 154;
    }

    private static String mapZoneKey(int n2, int n3) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(n2).append(':').append(n3);
        return stringBuffer.toString();
    }

    private static String bossKey(int n2, int n3) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(n2).append(':').append(n3);
        return stringBuffer.toString();
    }

    private static void rebuildOccupancy() {
        for (int i = 0; i < 8; ++i) {
            OfflineZone.people[i] = 0;
        }
        if (currentZone >= 0 && currentZone < 8) {
            OfflineZone.people[OfflineZone.currentZone] = 1;
        }
    }

    private static void initContext() {
        int n2;
        try {
            n2 = ba.pU;
        }
        catch (Throwable throwable) {
            n2 = 0;
        }
        if (currentMap == Integer.MIN_VALUE) {
            currentMap = n2;
            currentZone = 0;
            pendingMap = Integer.MIN_VALUE;
            pendingZone = 0;
            pendingZoneSwitch = false;
        } else if (n2 != currentMap && pendingMap == Integer.MIN_VALUE) {
            OfflineZone.captureMobState(currentMap, currentZone);
            currentMap = n2;
            currentZone = 0;
            restoreTicks = 6;
        }
        try {
            ba.pW = currentZone;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        OfflineZone.rebuildOccupancy();
    }

    public static synchronized void beforeTravel(int n2) {
        GokuMuiWorldBoss.checkpoint();
        OfflineZone.initContext();
        OfflineZone.captureMobState(currentMap, currentZone);
        pendingMap = n2;
        if (pendingZoneSwitch && n2 == currentMap) {
            return;
        }
        pendingZoneSwitch = false;
        pendingZone = n2 == currentMap ? currentZone : 0;
    }

    public static synchronized void onWorldLoaded() {
        int n2;
        GokuUiZIntro.onWorldLoaded();
        try {
            n2 = ba.pU;
        }
        catch (Throwable throwable) {
            n2 = currentMap;
        }
        if (pendingMap == n2) {
            currentZone = pendingZoneSwitch && n2 == currentMap ? OfflineZone.clampZone(pendingZone) : (n2 != currentMap ? 0 : OfflineZone.clampZone(pendingZone));
        } else if (n2 != currentMap) {
            currentZone = 0;
        }
        currentMap = n2;
        pendingMap = Integer.MIN_VALUE;
        pendingZoneSwitch = false;
        pendingZone = currentZone;
        try {
            ba.pW = currentZone;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        OfflineZone.rebuildOccupancy();
        restoreTicks = OfflineZone.restoreMobState(currentMap, currentZone) ? 0 : 8;
    }

    public static synchronized void tick() {
        OfflineZone.initContext();
        if (restoreTicks > 0) {
            restoreTicks = OfflineZone.restoreMobState(currentMap, currentZone) ? 0 : --restoreTicks;
        }
        try {
            ba.pW = currentZone;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void fill() {
        OfflineZone.tick();
        if (!OfflineZone.canChangeZoneMap(currentMap)) {
            KKRBridge.msg("Kh\u00f4ng th\u1ec3 \u0111\u1ed5i khu v\u1ef1c t\u1ea1i b\u1ea3n \u0111\u1ed3 n\u00e0y.");
            return;
        }
        OfflineZone.rebuildOccupancy();
        byte[] byArray = new byte[41];
        int n2 = 0;
        byArray[n2++] = 8;
        for (int i = 0; i < 8; ++i) {
            int n3 = people[i];
            if (n3 < 0) {
                n3 = 0;
            }
            if (n3 > 15) {
                n3 = 15;
            }
            byArray[n2++] = (byte)i;
            byArray[n2++] = (byte)OfflineZone.colorState(n3);
            byArray[n2++] = (byte)n3;
            byArray[n2++] = 15;
            byArray[n2++] = 0;
        }
        av_0 av_02 = new av_0(0, byArray);
        am am2 = am.ozGet();
        am2.o(av_02);
        av_02.dk();
    }

    public static synchronized void selectIndex(int n2) {
        GokuMuiWorldBoss.checkpoint();
        OfflineZone.initContext();
        if (!OfflineZone.canChangeZoneMap(currentMap)) {
            return;
        }
        int n3 = OfflineZone.clampZone(n2);
        if (n3 == currentZone) {
            return;
        }
        OfflineZone.captureMobState(currentMap, currentZone);
        pendingZoneSwitch = true;
        pendingMap = currentMap;
        pendingZone = n3;
        c_0 c_02 = KKRBridge.playerChar();
        if (c_02 != null) {
            boolean bl2 = KKRBridge.teleport(currentMap, KKRBridge.charX(c_02), KKRBridge.charY(c_02));
            if (!bl2) {
                pendingZoneSwitch = false;
                pendingMap = Integer.MIN_VALUE;
                pendingZone = currentZone;
            }
        } else {
            pendingZoneSwitch = false;
            pendingMap = Integer.MIN_VALUE;
        }
    }

    public static synchronized void saveSelect(String string, int n2) {
        int n3 = 0;
        if (string != null) {
            for (int i = 0; i < string.length(); ++i) {
                char c2 = string.charAt(i);
                if (c2 < '0' || c2 > '9') continue;
                n3 = n3 * 10 + (c2 - 48);
            }
        }
        OfflineZone.selectIndex(n3);
    }

    public static synchronized int current() {
        OfflineZone.tick();
        return currentZone;
    }

    public static synchronized int currentMap() {
        OfflineZone.tick();
        return currentMap;
    }

    private static boolean zonedBoss(int n2) {
        if (n2 == -1822 || n2 == -82282) {
            return true;
        }
        if (n2 >= -30003 && n2 <= -30001) {
            return true;
        }
        if (n2 == -30010) {
            return true;
        }
        if (n2 >= -30103 && n2 <= -30101) {
            return true;
        }
        if (n2 == -30110 || n2 == -30111 || n2 == -30112 || n2 == -30113) {
            return true;
        }
        if (n2 == -30114 || n2 == -30115 || n2 == -30116 || n2 == -30117) {
            return true;
        }
        return n2 == -30201 || n2 == -30202;
    }

    private static int bossRoot(int n2) {
        if (n2 == -1822 || n2 == -82282) {
            return -1822;
        }
        if (n2 >= -30003 && n2 <= -30001) {
            return -30001;
        }
        if (n2 == -30010) {
            return -30010;
        }
        if (n2 == -30101 || n2 == -30102) {
            return -30101;
        }
        if (n2 == -30103) {
            return -30103;
        }
        if (n2 == -30111 || n2 == -30112 || n2 == -30113) {
            return -30111;
        }
        if (n2 == -30201 || n2 == -30202) {
            return -30201;
        }
        return n2;
    }

    private static boolean terminalBoss(int n2) {
        if (n2 == -82282) {
            return true;
        }
        if (n2 == -30003) {
            return true;
        }
        if (n2 == -30010) {
            return true;
        }
        if (n2 == -30102 || n2 == -30103) {
            return true;
        }
        if (n2 == -30111) {
            return true;
        }
        if (n2 == -30110 || n2 == -30114 || n2 == -30115 || n2 == -30116 || n2 == -30117) {
            return true;
        }
        return n2 == -30202;
    }

    public static synchronized boolean filterBossAllowed(boolean bl2, int n2, int n3) {
        if (!bl2 || !OfflineZone.zonedBoss(n2)) {
            return bl2;
        }
        OfflineZone.initContext();
        int n4 = OfflineZone.bossZone(OfflineZone.bossRoot(n2), n3);
        return n3 == currentMap && n4 == currentZone;
    }

    public static synchronized int bossZoneFor(int n2, int n3) {
        if (!OfflineZone.zonedBoss(n2)) {
            return 0;
        }
        return OfflineZone.bossZone(OfflineZone.bossRoot(n2), n3);
    }

    private static int bossZone(int n2, int n3) {
        OfflineZone.ensureBossZonesLoaded();
        String string = OfflineZone.bossKey(n2, n3);
        Integer n4 = (Integer)bossZones.get(string);
        if (n4 != null) {
            return OfflineZone.clampZone(n4);
        }
        int n5 = 0;
        try {
            n5 = OfflineZone.clampZone(KKRBridge.random(8));
        }
        catch (Throwable throwable) {
            n5 = 0;
        }
        n5 = GohanBeastWorldBoss.reserveOtherBossZone(n3, n5);
        bossZones.put(string, n5);
        OfflineZone.saveBossZones();
        return n5;
    }

    public static synchronized void onBossDead(c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return;
        }
        try {
            n2 = KKRBridge.charBossId(c_02);
        }
        catch (Throwable throwable) {
            return;
        }
        if (!OfflineZone.zonedBoss(n2) || !OfflineZone.terminalBoss(n2)) {
            return;
        }
        OfflineZone.initContext();
        OfflineZone.ensureBossZonesLoaded();
        bossZones.remove(OfflineZone.bossKey(OfflineZone.bossRoot(n2), currentMap));
        OfflineZone.saveBossZones();
    }

    private static void ensureBossZonesLoaded() {
        String string;
        try {
            string = PlayerScope.key("offline_zone_boss_zone_v1");
        }
        catch (Throwable throwable) {
            string = "offline_zone_boss_zone_v1";
        }
        if (bossZonesLoaded && bossStoreKey != null && bossStoreKey.equals(string)) {
            return;
        }
        bossZones.clear();
        bossZonesLoaded = true;
        bossStoreKey = string;
        try {
            byte[] byArray = Store.read(string);
            if (byArray == null || byArray.length < 8) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1331319345) {
                return;
            }
            int n2 = dataInputStream.readInt();
            if (n2 < 0 || n2 > 256) {
                return;
            }
            for (int i = 0; i < n2; ++i) {
                String string2 = dataInputStream.readUTF();
                int n3 = OfflineZone.clampZone(dataInputStream.readInt());
                bossZones.put(string2, n3);
            }
        }
        catch (Throwable throwable) {
            bossZones.clear();
        }
    }

    private static void saveBossZones() {
        if (!bossZonesLoaded || bossStoreKey == null) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1331319345);
            dataOutputStream.writeInt(bossZones.size());
            Enumeration enumeration = bossZones.keys();
            while (enumeration.hasMoreElements()) {
                String string = (String)enumeration.nextElement();
                Integer n2 = (Integer)bossZones.get(string);
                dataOutputStream.writeUTF(string);
                dataOutputStream.writeInt(n2 == null ? 0 : OfflineZone.clampZone(n2));
            }
            dataOutputStream.flush();
            Store.write(bossStoreKey, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        mobStates = new Hashtable();
        bossZones = new Hashtable();
    }

    private static void captureMobState(int n2, int n3) {
        try {
            int n4;
            if (ba.pU != n2) {
                return;
            }
            O o = am.var_a_O_X;
            if (o == null) {
                return;
            }
            int n5 = o.size();
            int n6 = 0;
            for (n4 = 0; n4 < n5; ++n4) {
                if (!(o.elementAt(n4) instanceof m)) continue;
                ++n6;
            }
            long[] lArray = new long[1 + n6 * 11];
            lArray[0] = n6;
            int n7 = 1;
            for (n4 = 0; n4 < n5; ++n4) {
                Object e2 = o.elementAt(n4);
                if (!(e2 instanceof m)) continue;
                m m2 = (m)e2;
                lArray[n7++] = m2.cF;
                lArray[n7++] = m2.cG;
                lArray[n7++] = m2.cC;
                lArray[n7++] = m2.cD;
                lArray[n7++] = m2.var_long_B;
                lArray[n7++] = m2.var_long_C;
                lArray[n7++] = m2.cp;
                lArray[n7++] = m2.cq;
                lArray[n7++] = m2.o;
                lArray[n7++] = m2.D;
                lArray[n7++] = m2.E;
            }
            mobStates.put(OfflineZone.mapZoneKey(n2, n3), lArray);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean restoreMobState(int n2, int n3) {
        try {
            if (ba.pU != n2) {
                return false;
            }
            long[] lArray = (long[])mobStates.get(OfflineZone.mapZoneKey(n2, n3));
            if (lArray == null || lArray.length < 1) {
                return true;
            }
            O o = am.var_a_O_X;
            if (o == null || o.size() == 0) {
                return false;
            }
            int n4 = (int)lArray[0];
            int n5 = o.size();
            int n6 = 0;
            for (int i = 0; i < n5; ++i) {
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof m)) continue;
                m m2 = (m)e2;
                int n7 = OfflineZone.findMobRecord(lArray, n4, m2.cF, m2.cG, m2.cC, m2.cD, n6);
                ++n6;
                if (n7 < 0) continue;
                int n8 = 1 + n7 * 11;
                m2.var_long_B = lArray[n8 + 4];
                m2.var_long_C = lArray[n8 + 5];
                m2.cp = (int)lArray[n8 + 6];
                m2.cq = (int)lArray[n8 + 7];
                m2.o = lArray[n8 + 8];
                m2.D = lArray[n8 + 9];
                m2.E = lArray[n8 + 10];
                if (m2.var_long_C <= 0L) continue;
                m2.aq();
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int findMobRecord(long[] lArray, int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8;
        for (int i = 0; i < n2; ++i) {
            n8 = 1 + i * 11;
            if ((int)lArray[n8] != n3 || (int)lArray[n8 + 1] != n4 || (int)lArray[n8 + 2] != n5 || (int)lArray[n8 + 3] != n6) continue;
            return i;
        }
        if (n7 >= 0 && n7 < n2 && (int)lArray[(n8 = 1 + n7 * 11) + 2] == n5 && (int)lArray[n8 + 3] == n6) {
            return n7;
        }
        return -1;
    }
}

