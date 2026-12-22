/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.bE;
import a.ba;
import a.c_0;
import a.m;
import a.q_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.DTNativeClock;
import patch.KKRBridge;
import patch.KKRClan;
import patch.NativeTimerSync;
import patch.PlayerScope;

public final class DT {
    private static final int MAGIC = 0x44544353;
    private static final int MAX_HUNT = 128;
    private static int phase;
    private static long clearEndAt;
    private static long huntEndAt;
    private static long cooldownEndAt;
    private static int roomMask;
    private static int bossMask;
    private static int cloneCount;
    private static boolean allRoomsNotified;
    private static int lastBossId;
    private static boolean allowTreasureMap611;
    private static String loadedKey;
    private static int huntCount;
    private static final int[] huntMap;
    private static final int[] huntItem;
    private static final int[] huntX;
    private static final int[] huntY;
    private static final boolean[] huntTaken;
    private static final int[] baseline;
    private static long expiredEjectAt;

    private DT() {
    }

    private static Object player() {
        try {
            return KKRBridge.player();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static String key() {
        try {
            return PlayerScope.key("dt_kkr_v3");
        }
        catch (Throwable throwable) {
            return "dt_kkr_v3";
        }
    }

    private static void resetState() {
        int n2;
        phase = 0;
        clearEndAt = 0L;
        huntEndAt = 0L;
        cooldownEndAt = 0L;
        roomMask = 0;
        bossMask = 0;
        cloneCount = 0;
        allRoomsNotified = false;
        lastBossId = -1;
        allowTreasureMap611 = false;
        huntCount = 0;
        for (n2 = 0; n2 < 128; ++n2) {
            DT.huntMap[n2] = 0;
            DT.huntItem[n2] = 0;
            DT.huntX[n2] = -1;
            DT.huntY[n2] = -1;
            DT.huntTaken[n2] = false;
        }
        for (n2 = 0; n2 < 7; ++n2) {
            DT.baseline[n2] = 0;
        }
    }

    private static void ensureLoaded() {
        if (PlayerScope.changed("fs2_dt")) {
            loadedKey = null;
        }
        String string = DT.key();
        if (loadedKey != null && loadedKey.equals(string)) {
            return;
        }
        loadedKey = string;
        DT.resetState();
        try {
            int n2;
            byte[] byArray = KKRBridge.rmsRead(string);
            if (byArray == null || byArray.length < 45) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 0x44544353) {
                return;
            }
            phase = dataInputStream.readInt();
            clearEndAt = dataInputStream.readLong();
            huntEndAt = dataInputStream.readLong();
            cooldownEndAt = dataInputStream.readLong();
            roomMask = dataInputStream.readInt() & 0x3FF;
            bossMask = dataInputStream.readInt() & 0x3FFF;
            cloneCount = dataInputStream.readInt();
            allRoomsNotified = dataInputStream.readBoolean();
            huntCount = dataInputStream.readInt();
            if (huntCount < 0) {
                huntCount = 0;
            }
            if (huntCount > 128) {
                huntCount = 128;
            }
            for (n2 = 0; n2 < 7; ++n2) {
                DT.baseline[n2] = dataInputStream.readInt();
            }
            for (n2 = 0; n2 < huntCount; ++n2) {
                DT.huntMap[n2] = dataInputStream.readUnsignedByte();
                DT.huntItem[n2] = dataInputStream.readUnsignedShort();
                DT.huntX[n2] = dataInputStream.readShort();
                DT.huntY[n2] = dataInputStream.readShort();
                DT.huntTaken[n2] = dataInputStream.readBoolean();
            }
        }
        catch (Throwable throwable) {
            DT.resetState();
        }
    }

    private static void save() {
        try {
            int n2;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(0x44544353);
            dataOutputStream.writeInt(phase);
            dataOutputStream.writeLong(clearEndAt);
            dataOutputStream.writeLong(huntEndAt);
            dataOutputStream.writeLong(cooldownEndAt);
            dataOutputStream.writeInt(roomMask);
            dataOutputStream.writeInt(bossMask);
            dataOutputStream.writeInt(cloneCount);
            dataOutputStream.writeBoolean(allRoomsNotified);
            dataOutputStream.writeInt(huntCount);
            for (n2 = 0; n2 < 7; ++n2) {
                dataOutputStream.writeInt(baseline[n2]);
            }
            for (n2 = 0; n2 < huntCount; ++n2) {
                dataOutputStream.writeByte(huntMap[n2]);
                dataOutputStream.writeShort(huntItem[n2]);
                dataOutputStream.writeShort(huntX[n2]);
                dataOutputStream.writeShort(huntY[n2]);
                dataOutputStream.writeBoolean(huntTaken[n2]);
            }
            dataOutputStream.flush();
            KKRBridge.rmsWrite(DT.key(), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean isCampMap(int n2) {
        return n2 >= 53 && n2 <= 62;
    }

    private static int roomBit(int n2) {
        return DT.isCampMap(n2) ? 1 << n2 - 53 : 0;
    }

    private static boolean roomCleared(int n2) {
        int n3 = DT.roomBit(n2);
        return n3 != 0 && (roomMask & n3) != 0;
    }

    private static void markRoom(int n2) {
        int n3 = DT.roomBit(n2);
        if (n3 == 0 || (roomMask & n3) != 0) {
            return;
        }
        roomMask |= n3;
        DT.save();
    }

    private static void msg(String string) {
        try {
            KKRBridge.msg(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static String fmt(long l2) {
        if (l2 < 0L) {
            l2 = 0L;
        }
        long l3 = l2 / 1000L;
        long l4 = l3 / 3600L;
        long l5 = l3 % 3600L / 60L;
        long l6 = l3 % 60L;
        StringBuffer stringBuffer = new StringBuffer();
        if (l4 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l4);
        stringBuffer.append(':');
        if (l5 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l5);
        stringBuffer.append(':');
        if (l6 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l6);
        return stringBuffer.toString();
    }

    private static void removeNativeHud() {
        try {
            bE bE2 = bE.b(0);
            if (bE2 != null && am.var_a_O_aa != null) {
                am.var_a_O_aa.a(bE2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void updateNativeHud() {
        NativeTimerSync.syncDT();
    }

    private static void purgeMobs() {
        try {
            if (am.var_a_O_X == null) {
                return;
            }
            for (int i = am.var_a_O_X.size() - 1; i >= 0; --i) {
                am.var_a_O_X.o(i);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int homeMap() {
        try {
            return KKRBridge.campHomeMap();
        }
        catch (Throwable throwable) {
            return 21;
        }
    }

    private static void shipOut() {
        expiredEjectAt = DTNativeClock.nowMillis();
        try {
            if (DT.isCampMap(ba.pU)) {
                KKRBridge.campShipHome();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void endNoCooldown(String string) {
        phase = 0;
        clearEndAt = 0L;
        huntEndAt = 0L;
        roomMask = 0;
        bossMask = 0;
        cloneCount = 0;
        huntCount = 0;
        allRoomsNotified = false;
        lastBossId = -1;
        DT.save();
        DT.removeNativeHud();
        if (string != null) {
            DT.msg(string);
        }
        try {
            KKRBridge.campResetRuntime();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        DT.shipOut();
    }

    private static void endWithCooldown(String string, boolean bl2) {
        phase = 0;
        clearEndAt = 0L;
        huntEndAt = 0L;
        roomMask = 0;
        bossMask = 0;
        cloneCount = 0;
        huntCount = 0;
        allRoomsNotified = false;
        lastBossId = -1;
        cooldownEndAt = DTNativeClock.nowMillis() + 5400000L;
        DT.save();
        DT.removeNativeHud();
        if (string != null) {
            DT.msg(string);
        }
        try {
            KKRBridge.campResetRuntime();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (bl2) {
            DT.shipOut();
        }
    }

    private static void expire() {
        long l2 = DTNativeClock.nowMillis();
        if (cooldownEndAt > 0L && cooldownEndAt <= l2) {
            cooldownEndAt = 0L;
            DT.save();
        }
        if (phase == 1 && clearEndAt > 0L && clearEndAt <= l2) {
            DT.endNoCooldown("\u0110\u00e3 h\u1ebft 30 ph\u00fat \u1edf Doanh tr\u1ea1i \u0110\u1ed9c Nh\u00e3n.");
            return;
        }
        if (phase == 2 && huntEndAt > 0L && huntEndAt <= l2) {
            long l3 = huntEndAt;
            DT.endWithCooldown("\u0110\u00e3 h\u1ebft 5 ph\u00fat t\u00ecm Ng\u1ecdc R\u1ed3ng.", true);
            long l4 = l3 + 5400000L;
            cooldownEndAt = l4 <= l2 ? 0L : l4;
            DT.save();
            return;
        }
    }

    public static boolean handleNpcOpen(int n2) {
        DT.ensureLoaded();
        DT.expire();
        if (n2 == 25 && ba.pU == 27 && cooldownEndAt > DTNativeClock.nowMillis()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Ch\u01b0a th\u1ec3 v\u00e0o Doanh tr\u1ea1i. Th\u1eddi gian c\u00f2n l\u1ea1i: ");
            stringBuffer.append(DT.fmt(cooldownEndAt - DTNativeClock.nowMillis()));
            DT.msg(stringBuffer.toString());
            return true;
        }
        if (n2 == 26 && ba.pU == 57) {
            if (phase == 1 && roomMask == 1023) {
                DT.startHunt();
            }
            return false;
        }
        return false;
    }

    public static void enterFromGuard() {
        DT.ensureLoaded();
        DT.expire();
        long l2 = DTNativeClock.nowMillis();
        if (!KKRClan.hasClan()) {
            DT.msg("Con ph\u1ea3i c\u00f3 bang h\u1ed9i ta m\u1edbi c\u00f3 th\u1ec3 cho con \u0111i.");
            return;
        }
        if (cooldownEndAt > l2) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Ch\u01b0a th\u1ec3 v\u00e0o Doanh tr\u1ea1i. Th\u1eddi gian c\u00f2n l\u1ea1i: ");
            stringBuffer.append(DT.fmt(cooldownEndAt - l2));
            DT.msg(stringBuffer.toString());
            return;
        }
        if (phase == 1 && clearEndAt > l2) {
            try {
                KKRBridge.campEnterRuntime();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            DT.updateNativeHud();
            return;
        }
        if (phase == 2 && huntEndAt > l2) {
            try {
                KKRBridge.campEnterRuntime();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            DT.updateNativeHud();
            return;
        }
        phase = 1;
        clearEndAt = l2 + 1800000L;
        huntEndAt = 0L;
        roomMask = 0;
        bossMask = 0;
        cloneCount = 0;
        allRoomsNotified = false;
        lastBossId = -1;
        allowTreasureMap611 = false;
        huntCount = 0;
        DT.save();
        try {
            KKRBridge.campEnterRuntime();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        DT.msg("B\u1ea1n c\u00f3 30 ph\u00fat \u0111\u1ec3 d\u1ecdn s\u1ea1ch Doanh tr\u1ea1i.");
        DT.updateNativeHud();
    }

    public static boolean isHuntActive() {
        DT.ensureLoaded();
        return phase == 2 && huntEndAt > DTNativeClock.nowMillis();
    }

    public static boolean allowCampTravel(int n2) {
        DT.ensureLoaded();
        DT.expire();
        if (!DT.isCampMap(n2)) {
            return false;
        }
        if (phase == 0) {
            return false;
        }
        int n3 = ba.pU;
        if (phase == 2) {
            return true;
        }
        if (!DT.isCampMap(n3)) {
            return n2 == 53;
        }
        if (DT.roomCleared(n3)) {
            return true;
        }
        try {
            if (KKRBridge.campAllDead()) {
                DT.markRoom(n3);
                if (roomMask == 1023 && !allRoomsNotified) {
                    allRoomsNotified = true;
                    DT.save();
                    DT.msg("Mau \u0111i t\u00ecm \u0110\u1ed9c Nh\u00e3n");
                }
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        DT.msg("H\u00e3y ti\u00eau di\u1ec7t h\u1ebft qu\u00e1i v\u00e0 boss trong khu v\u1ef1c");
        return false;
    }

    public static void afterCampMapLoad(int n2) {
        DT.ensureLoaded();
        DT.expire();
        DT.guardExpiredMap();
        if (!DT.isCampMap(n2) || phase == 0) {
            return;
        }
        if (phase == 1) {
            if (DT.roomCleared(n2)) {
                DT.purgeMobs();
            }
        } else if (phase == 2) {
            DT.assignHuntPositions(n2);
            DT.purgeMobs();
            DT.spawnHuntForMap(n2);
        }
        DT.updateNativeHud();
    }

    private static int huntCountForRoll(int n2) {
        if (n2 < 80) {
            return 1;
        }
        if (n2 < 140) {
            return 2;
        }
        if (n2 < 180) {
            return 3;
        }
        if (n2 < 192) {
            return 4;
        }
        if (n2 < 197) {
            return 5;
        }
        if (n2 < 199) {
            return 6;
        }
        return 7;
    }

    private static void generateHunt() {
        int n2;
        int n3 = 53 + KKRBridge.random(10);
        int n4 = 53;
        for (huntCount = 0; n4 <= 62 && huntCount < 128; ++huntCount) {
            n2 = n4 == n3 ? 16 : 18 + KKRBridge.random(3);
            DT.huntMap[DT.huntCount] = n4++;
            DT.huntItem[DT.huntCount] = n2;
            DT.huntX[DT.huntCount] = -1;
            DT.huntY[DT.huntCount] = -1;
            DT.huntTaken[DT.huntCount] = false;
        }
        for (n2 = 14; n2 <= 20; ++n2) {
            DT.baseline[n2 - 14] = DT.countItem(n2);
        }
    }

    private static void startHunt() {
        if (phase == 2) {
            return;
        }
        phase = 2;
        huntEndAt = DTNativeClock.nowMillis() + 300000L;
        DT.generateHunt();
        DT.save();
        DT.msg("Tr\u1ea1i \u0110\u1ed9c Nh\u00e3n \u0111\u00e3 b\u1ecb ti\u00eau di\u1ec7t, b\u1ea1n c\u00f3 5 ph\u00fat \u0111\u1ec3 t\u00ecm Ng\u1ecdc R\u1ed3ng tr\u01b0\u1edbc khi phi thuy\u1ec1n \u0111\u1ebfn \u0111\u00f3n.");
        DT.afterCampMapLoad(ba.pU);
    }

    private static void assignHuntPositions(int n2) {
        int n3;
        int n4 = 0;
        for (n3 = 0; n3 < huntCount; ++n3) {
            if (huntMap[n3] != n2 || huntX[n3] >= 0) continue;
            ++n4;
        }
        if (n4 == 0) {
            return;
        }
        int n5 = 0;
        try {
            if (am.var_a_O_X != null) {
                n5 = am.var_a_O_X.size();
            }
        }
        catch (Throwable throwable) {
            n5 = 0;
        }
        c_0 c_02 = null;
        try {
            c_02 = KKRBridge.playerChar();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        int n6 = c_02 == null ? 200 : KKRBridge.charX(c_02);
        int n7 = c_02 == null ? 200 : KKRBridge.charY(c_02);
        int n8 = 0;
        for (n3 = 0; n3 < huntCount; ++n3) {
            if (huntMap[n3] != n2 || huntX[n3] >= 0) continue;
            int n9 = n6 + (n8 % 5 - 2) * 32;
            int n10 = n7;
            if (n5 > 0) {
                try {
                    Object e2 = am.var_a_O_X.elementAt(n8 % n5);
                    if (e2 instanceof m) {
                        m m2 = (m)e2;
                        n9 = m2.cp + (n8 % 3 - 1) * 12;
                        n10 = m2.cq;
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            DT.huntX[n3] = n9;
            DT.huntY[n3] = n10;
            ++n8;
        }
        DT.save();
    }

    private static void refreshTakenFromBag() {
        if (phase != 2) {
            return;
        }
        for (int i = 14; i <= 20; ++i) {
            int n2 = DT.countItem(i) - baseline[i - 14];
            if (n2 <= 0) continue;
            int n3 = 0;
            for (int j = 0; j < huntCount; ++j) {
                if (huntItem[j] != i) continue;
                if (n3 < n2) {
                    DT.huntTaken[j] = true;
                }
                ++n3;
            }
        }
    }

    private static void spawnHuntForMap(int n2) {
        DT.refreshTakenFromBag();
        for (int i = 0; i < huntCount; ++i) {
            if (huntMap[i] != n2 || huntTaken[i] || huntX[i] < 0) continue;
            try {
                m m2 = new m();
                m2.cp = huntX[i];
                m2.cq = huntY[i];
                m2.cI = 1;
                KKRBridge.dropGroundAt(m2, huntItem[i], 1, huntX[i], huntY[i]);
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static int countItem(int n2) {
        try {
            return KKRBridge.countItem(n2);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static void tick() {
        if (DT.player() == null) {
            return;
        }
        DT.ensureLoaded();
        DT.expire();
        DT.guardExpiredMap();
        if (phase == 0) {
            return;
        }
        if (phase == 1 && DT.isCampMap(ba.pU) && !DT.roomCleared(ba.pU)) {
            try {
                if (KKRBridge.campAllDead()) {
                    DT.markRoom(ba.pU);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (phase == 1 && roomMask == 1023 && !allRoomsNotified) {
            allRoomsNotified = true;
            DT.save();
            DT.msg("Mau \u0111i t\u00ecm \u0110\u1ed9c Nh\u00e3n");
        }
        if (phase == 2) {
            if (DT.isCampMap(ba.pU)) {
                DT.purgeMobs();
            }
            DT.refreshTakenFromBag();
            DT.save();
        }
        DT.updateNativeHud();
    }

    public static void drawHud(q_0 q_02) {
    }

    public static void autoAttract(int n2) {
        try {
            KKRBridge.campAutoAttract(n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void dropCampMobGold(m m2) {
        DT.ensureLoaded();
        if (m2 == null || phase == 0 || !DT.isCampMap(ba.pU)) {
            return;
        }
        int n2 = 10000 + KKRBridge.random(90001);
        DT.dropAt(188, n2, m2.cp, m2.cq);
    }

    public static synchronized void debugClearTime() {
        DT.ensureLoaded();
        cooldownEndAt = 0L;
        DT.save();
    }

    private static int bossIndex(int n2) {
        switch (n2) {
            case -10003: {
                return 0;
            }
            case -10004: {
                return 1;
            }
            case -10005: {
                return 2;
            }
            case -10006: {
                return 3;
            }
            case -10007: {
                return 4;
            }
            case -10008: {
                return 5;
            }
            case -10009: {
                return 6;
            }
            case -100010: {
                return 7;
            }
            case -100011: {
                return 8;
            }
            case -100012: {
                return 9;
            }
            case -100013: {
                return 10;
            }
            case -100014: {
                return 11;
            }
            case -100015: {
                return 12;
            }
            case -100016: {
                return 13;
            }
        }
        return -1;
    }

    private static int bossMap(int n2) {
        if (n2 == -10003) {
            return 59;
        }
        if (n2 == -10004) {
            return 62;
        }
        if (n2 == -10005) {
            return 55;
        }
        if (n2 >= -100012 && n2 <= -10006) {
            return 54;
        }
        if (n2 >= -100016 && n2 <= -100013) {
            return 57;
        }
        return -1;
    }

    public static boolean isCampBossDefeated(int n2) {
        DT.ensureLoaded();
        int n3 = DT.bossIndex(n2);
        return n3 >= 0 && (bossMask & 1 << n3) != 0;
    }

    public static boolean canSpawnCampBoss(int n2, int n3) {
        DT.ensureLoaded();
        if (phase == 0 || DT.bossMap(n2) != n3) {
            return false;
        }
        int n4 = DT.bossIndex(n2);
        if (n4 < 0 || (bossMask & 1 << n4) != 0) {
            return false;
        }
        return n4 < 4 || n4 > 9 || n4 - 4 < cloneCount;
    }

    public static void activateNinjaClones() {
        DT.ensureLoaded();
        if (cloneCount > 0) {
            return;
        }
        if (KKRBridge.random(5) < 4) {
            cloneCount = 4;
            if (KKRBridge.random(2) == 0) {
                cloneCount = 6;
            }
        }
        DT.save();
    }

    public static void setCloneCount(int n2) {
        DT.ensureLoaded();
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 > 6) {
            n2 = 6;
        }
        cloneCount = n2;
        DT.save();
    }

    public static void noteCampBossDefeated(int n2) {
        DT.ensureLoaded();
        int n3 = DT.bossIndex(n2);
        if (n3 >= 0) {
            bossMask |= 1 << n3;
            lastBossId = n2;
            DT.save();
        }
    }

    private static void dropAt(int n2, int n3, int n4, int n5) {
        try {
            m m2 = new m();
            m2.cp = n4;
            m2.cq = n5;
            m2.cI = 1;
            int n6 = KKRBridge.dropGroundAt(m2, n2, n3, n4, n5);
            if (n6 >= 0) {
                DT.autoAttract(n6);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean allowCampGroundItem(int n2) {
        DT.ensureLoaded();
        if (n2 != 611) {
            return true;
        }
        if (!DT.isCampMap(ba.pU)) {
            return true;
        }
        return allowTreasureMap611;
    }

    public static void dropKKRBossLoot(int n2, int n3) {
        DT.ensureLoaded();
        int n4 = lastBossId;
        lastBossId = -1;
        if (n4 == -1 || phase == 0 || !DT.isCampMap(ba.pU)) {
            return;
        }
        int n5 = 10000 + KKRBridge.random(90001);
        DT.dropAt(188, n5, n2 - 10, n3);
        int n6 = KKRBridge.random(100);
        int n7 = n6 < 30 ? 17 : 18 + KKRBridge.random(3);
        DT.dropAt(n7, 1, n2, n3);
        if (n4 == -10004) {
            allowTreasureMap611 = true;
            DT.dropAt(611, 1, n2 + 10, n3);
            allowTreasureMap611 = false;
        }
    }

    public static void finishHuntByChoice() {
        DT.ensureLoaded();
        if (phase == 2) {
            DT.endWithCooldown(null, true);
        }
    }

    static {
        lastBossId = -1;
        huntMap = new int[128];
        huntItem = new int[128];
        huntX = new int[128];
        huntY = new int[128];
        huntTaken = new boolean[128];
        baseline = new int[7];
    }

    public static int nativePhase() {
        DT.ensureLoaded();
        return phase;
    }

    public static long nativeClearEndAt() {
        DT.ensureLoaded();
        return clearEndAt;
    }

    public static long nativeHuntEndAt() {
        DT.ensureLoaded();
        return huntEndAt;
    }

    private static void guardExpiredMap() {
        long l2;
        if (phase == 0 && DT.isCampMap(ba.pU) && (l2 = DTNativeClock.nowMillis()) - expiredEjectAt >= 3000L) {
            expiredEjectAt = l2;
            DT.shipOut();
        }
    }
}

