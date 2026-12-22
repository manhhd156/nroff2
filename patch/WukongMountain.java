/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.a.w_0;
import a.am;
import a.bE;
import a.ba;
import a.bv_0;
import a.c_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.DH23Access;
import patch.DT;
import patch.KKRBridge;
import patch.NativeTimerSync;
import patch.PlayerScope;
import patch.Store;
import patch.TA;
import patch.TB;
import patch.WMBridge;
import patch.WMMobHP;
import patch.WukongNativeClock;

public final class WukongMountain {
    private static final int NPC_GOKU = 48;
    private static final int NPC_MONK = 49;
    private static final int PEACH = 541;
    private static final int RIPE = 542;
    private static final int GIAI = 537;
    private static final int KHAI = 538;
    private static final int PHONG = 539;
    private static final int AN = 540;
    private static final long MOVE_MS = 480000L;
    private static final long SESSION_MS = 1800000L;
    private static final long COOLDOWN_MS = 0x6DDD00L;
    private static int roamMap = -1;
    private static int roamX = -1;
    private static int roamY = -1;
    private static int lastMap = -999;
    private static long nextMoveAt = 0L;
    private static boolean initialized = false;
    private static bv_0 roamNpc;
    private static bv_0 finalGoku;
    private static bv_0 finalMonk;
    private static int finalGokuX;
    private static int finalGokuY;
    private static bE mountainHud;
    private static long nextGokuChat;
    private static boolean entryPending;
    private static boolean ejectRequested;
    private static boolean active;
    private static long endAt;
    private static long cooldownEndAt;
    private static int returnMap;
    private static int returnX;
    private static int returnY;
    private static String loadedScope;

    private WukongMountain() {
    }

    private static boolean mountain(int n2) {
        return n2 >= 122 && n2 <= 124;
    }

    private static boolean roamEligible(int n2) {
        return n2 >= 0 && n2 <= 20;
    }

    private static String stateKey() {
        return PlayerScope.key("duong_tang_roam_ngu_hanh_v1");
    }

    private static String sessionKey() {
        return PlayerScope.key("ngu_hanh_session_v1");
    }

    private static Object player() {
        try {
            return KKRBridge.player();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static int random(int n2) {
        if (n2 <= 1) {
            return 0;
        }
        try {
            return DH23Access.random(n2);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static void scopeSync() {
        String string;
        if (PlayerScope.changed("fs2_wukong")) {
            loadedScope = null;
        }
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string = "none";
        }
        if (loadedScope != null && loadedScope.equals(string)) {
            return;
        }
        try {
            WukongMountain.removeHud();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        loadedScope = string;
        initialized = false;
        roamMap = -1;
        roamY = -1;
        roamX = -1;
        nextMoveAt = 0L;
        roamNpc = null;
        finalGoku = null;
        finalMonk = null;
        finalGokuY = -1;
        finalGokuX = -1;
        mountainHud = null;
        lastMap = -999;
        nextGokuChat = 0L;
        active = false;
        endAt = 0L;
        cooldownEndAt = 0L;
        entryPending = false;
        ejectRequested = false;
        WukongMountain.loadSession();
    }

    private static void saveRoam() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1146376753);
            dataOutputStream.writeInt(roamMap);
            dataOutputStream.writeInt(roamX);
            dataOutputStream.writeInt(roamY);
            dataOutputStream.writeLong(nextMoveAt);
            dataOutputStream.flush();
            Store.write(WukongMountain.stateKey(), byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean loadRoam() {
        try {
            byte[] byArray = Store.read(WukongMountain.stateKey());
            if (byArray == null || byArray.length < 24) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1146376753) {
                return false;
            }
            roamMap = dataInputStream.readInt();
            roamX = dataInputStream.readInt();
            roamY = dataInputStream.readInt();
            nextMoveAt = dataInputStream.readLong();
            dataInputStream.close();
            return WukongMountain.roamEligible(roamMap);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void saveSession() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1313297202);
            dataOutputStream.writeBoolean(active);
            dataOutputStream.writeLong(endAt);
            dataOutputStream.writeLong(cooldownEndAt);
            dataOutputStream.writeInt(returnMap);
            dataOutputStream.writeInt(returnX);
            dataOutputStream.writeInt(returnY);
            dataOutputStream.flush();
            Store.write(WukongMountain.sessionKey(), byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void loadSession() {
        try {
            byte[] byArray = Store.read(WukongMountain.sessionKey());
            if (byArray == null || byArray.length < 25) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = dataInputStream.readInt();
            if (n2 == 1313297202) {
                active = dataInputStream.readBoolean();
                endAt = dataInputStream.readLong();
                cooldownEndAt = dataInputStream.readLong();
                returnMap = dataInputStream.readInt();
                returnX = dataInputStream.readInt();
                returnY = dataInputStream.readInt();
            } else if (n2 == 1313297201) {
                active = dataInputStream.readBoolean();
                endAt = dataInputStream.readLong();
                cooldownEndAt = 0L;
                returnMap = dataInputStream.readInt();
                returnX = dataInputStream.readInt();
                returnY = dataInputStream.readInt();
            } else {
                dataInputStream.close();
                return;
            }
            dataInputStream.close();
            long l2 = WukongNativeClock.nowMillis();
            if (active && endAt > 0L && l2 >= endAt) {
                long l3 = endAt;
                active = false;
                endAt = 0L;
                cooldownEndAt = l3 + 0x6DDD00L;
                if (l2 >= cooldownEndAt) {
                    cooldownEndAt = 0L;
                }
                WukongMountain.saveSession();
            } else if (!active && cooldownEndAt > 0L && l2 >= cooldownEndAt) {
                cooldownEndAt = 0L;
                WukongMountain.saveSession();
            }
        }
        catch (Throwable throwable) {
            active = false;
            endAt = 0L;
            cooldownEndAt = 0L;
        }
    }

    private static int chooseRoamMap(int n2) {
        int n3;
        int n4 = -999;
        try {
            n4 = TB.currentMap();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        for (n3 = 0; n3 < 50; ++n3) {
            int n5 = WukongMountain.random(21);
            if (n5 == n2 || n5 == n4 || !WukongMountain.roamEligible(n5)) continue;
            return n5;
        }
        for (n3 = 0; n3 <= 20; ++n3) {
            if (n3 == n2 || n3 == n4) continue;
            return n3;
        }
        return n2 == 0 ? 1 : 0;
    }

    private static void moveNow(long l2) {
        WukongMountain.removeNpcObject(roamNpc);
        roamNpc = null;
        roamMap = WukongMountain.chooseRoamMap(roamMap);
        roamY = -1;
        roamX = -1;
        nextMoveAt = l2 + 480000L;
        WukongMountain.saveRoam();
    }

    private static int[] findMobFloor() {
        try {
            O o = am.var_a_O_X;
            if (o == null || o.size() == 0) {
                return null;
            }
            int n2 = ba.aA;
            if (n2 <= 0) {
                n2 = 24;
            }
            int n3 = ba.pM;
            int n4 = o.size();
            int n5 = WukongMountain.random(n4);
            for (int i = 0; i < n4; ++i) {
                int n6;
                Object e2 = o.elementAt((n5 + i) % n4);
                if (!(e2 instanceof m)) continue;
                m m2 = (m)e2;
                int n7 = m2.cp;
                int n8 = m2.cq;
                if (n7 <= 0 || n8 <= 0 || n7 >= n3 || n8 > ba.pN || !ba.c(n7, n8, 2)) continue;
                int n9 = WukongMountain.random(2) == 0 ? -1 : 1;
                for (n6 = 2; n6 <= 8; ++n6) {
                    for (int j = 0; j < 2; ++j) {
                        int n10;
                        int n11 = j == 0 ? n9 : -n9;
                        int n12 = n7 + n11 * n6 * n2;
                        if (n12 < n2 || n12 >= n3 - n2 || !ba.c(n12, n8, 2) || (n10 = ba.n(n8)) <= 0 || n10 > n2 && ba.c(n12, n10 - n2, 2)) continue;
                        return new int[]{n12, n10};
                    }
                }
                n6 = ba.n(n8);
                if (n6 <= 0) continue;
                return new int[]{n7, n6};
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void removeNpcObject(bv_0 bv_02) {
        try {
            if (bv_02 != null && am.var_a_O_Y != null) {
                am.var_a_O_Y.a(bv_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void removeDuplicateNpc(int n2, bv_0 bv_02) {
        try {
            if (am.var_a_O_Y == null) {
                return;
            }
            for (int i = am.var_a_O_Y.size() - 1; i >= 0; --i) {
                bv_0 bv_03;
                Object e2 = am.var_a_O_Y.elementAt(i);
                if (!(e2 instanceof bv_0) || (bv_03 = (bv_0)e2) == bv_02 || TA.npcId(bv_03) != n2) continue;
                am.var_a_O_Y.o(i);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void spawnRoam() {
        try {
            if (ba.pU != roamMap || am.var_a_O_Y == null) {
                return;
            }
            if (roamNpc != null && am.var_a_O_Y.contains(roamNpc)) {
                return;
            }
            int[] nArray = WukongMountain.findMobFloor();
            if (nArray == null) {
                return;
            }
            roamX = nArray[0];
            roamY = nArray[1];
            WukongMountain.saveRoam();
            roamNpc = new bv_0(49, 0, roamX, roamY, 49, 4544);
            am.var_a_O_Y.b(roamNpc);
            WukongMountain.removeDuplicateNpc(49, roamNpc);
        }
        catch (Throwable throwable) {
            roamNpc = null;
        }
    }

    private static void spawnFinalNpcs() {
        if (ba.pU == 122 && am.var_a_O_Y != null) {
            bv_0 bv_02 = am.a((short)48);
            bv_0 bv_03 = am.a((short)49);
            finalGoku = bv_02;
            finalMonk = bv_03;
            if (bv_02 != null) {
                bv_02.var_int_p = 979;
                bv_02.var_int_q = 418;
                finalGokuX = 979;
                finalGokuY = 418;
                WukongMountain.removeDuplicateNpc(48, bv_02);
            } else {
                finalGokuY = -1;
                finalGokuX = -1;
            }
            if (bv_03 != null) {
                bv_03.var_int_p = 1060;
                bv_03.var_int_q = 408;
                WukongMountain.removeDuplicateNpc(49, bv_03);
            }
        }
    }

    private static void removeHud() {
        try {
            if (mountainHud != null && am.var_a_O_aa != null) {
                am.var_a_O_aa.a(mountainHud);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        mountainHud = null;
    }

    private static void installHud() {
        NativeTimerSync.syncWukong();
    }

    private static String fmt(long l2) {
        if (l2 < 0L) {
            l2 = 0L;
        }
        long l3 = (l2 + 999L) / 1000L;
        long l4 = l3 / 3600L;
        long l5 = l3 % 3600L / 60L;
        long l6 = l3 % 60L;
        StringBuffer stringBuffer = new StringBuffer();
        if (l4 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l4).append(':');
        if (l5 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l5).append(':');
        if (l6 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l6);
        return stringBuffer.toString();
    }

    private static void flyOut() {
        int n2 = returnMap;
        if (n2 < 0 || n2 > 200) {
            n2 = 0;
        }
        try {
            KKRBridge.capsuleTravel(n2, returnX, 5);
        }
        catch (Throwable throwable) {
            try {
                KKRBridge.teleport(n2, returnX, returnY);
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    private static void expire() {
        long l2 = WukongNativeClock.nowMillis();
        long l3 = endAt > 0L ? endAt : l2;
        active = false;
        endAt = 0L;
        cooldownEndAt = l3 + 0x6DDD00L;
        if (l2 >= cooldownEndAt) {
            cooldownEndAt = 0L;
        }
        entryPending = false;
        WukongMountain.saveSession();
        WukongMountain.removeHud();
        finalMonk = null;
        finalGoku = null;
        finalGokuY = -1;
        finalGokuX = -1;
        if (WukongMountain.mountain(ba.pU)) {
            ejectRequested = true;
            KKRBridge.msg("\u0110\u00e3 h\u1ebft 30 ph\u00fat \u1edf Ng\u0169 H\u00e0nh S\u01a1n. C\u00f3 th\u1ec3 quay l\u1ea1i sau 2 gi\u1edd.");
            WukongMountain.flyOut();
        }
    }

    public static synchronized void tick() {
        block23: {
            WMMobHP.tick();
            try {
                int n2;
                WukongMountain.scopeSync();
                long l2 = WukongNativeClock.nowMillis();
                if (!initialized) {
                    initialized = true;
                    if (!WukongMountain.loadRoam()) {
                        roamMap = WukongMountain.chooseRoamMap(-1);
                        roamY = -1;
                        roamX = -1;
                        nextMoveAt = l2 + 480000L;
                        WukongMountain.saveRoam();
                    } else if (l2 >= nextMoveAt) {
                        WukongMountain.moveNow(l2);
                    }
                }
                int n3 = -999;
                try {
                    n3 = TB.currentMap();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                if (roamMap == n3) {
                    WukongMountain.moveNow(l2);
                }
                if (l2 >= nextMoveAt) {
                    WukongMountain.moveNow(l2);
                }
                if ((n2 = ba.pU) != lastMap) {
                    lastMap = n2;
                    roamNpc = null;
                    finalGoku = null;
                    finalMonk = null;
                    finalGokuY = -1;
                    finalGokuX = -1;
                    ejectRequested = false;
                }
                if (n2 == roamMap && WukongMountain.roamEligible(n2)) {
                    WukongMountain.spawnRoam();
                }
                if (active) {
                    if (l2 >= endAt) {
                        WukongMountain.expire();
                        return;
                    }
                    if (WukongMountain.mountain(n2)) {
                        WukongMountain.installHud();
                        if (n2 >= 125 && n2 <= 123) {
                            WukongMountain.removeDuplicateNpc(48, null);
                            WukongMountain.removeDuplicateNpc(49, null);
                        }
                        if (n2 != 122) break block23;
                        WukongMountain.spawnFinalNpcs();
                        if (finalGoku == null || l2 < nextGokuChat) break block23;
                        try {
                            finalGoku.a("Chu mi nga");
                        }
                        catch (Throwable throwable) {
                            // empty catch block
                        }
                        nextGokuChat = l2 + 6000L;
                        break block23;
                    }
                    WukongMountain.removeHud();
                    break block23;
                }
                if (WukongMountain.mountain(n2)) {
                    WukongMountain.removeHud();
                    if (n2 >= 125 && n2 <= 123) {
                        WukongMountain.removeDuplicateNpc(48, null);
                        WukongMountain.removeDuplicateNpc(49, null);
                    }
                    if (!ejectRequested) {
                        ejectRequested = true;
                        if (cooldownEndAt > l2) {
                            StringBuffer stringBuffer = new StringBuffer("Phi\u00ean Ng\u0169 H\u00e0nh S\u01a1n \u0111\u00e3 k\u1ebft th\u00fac. C\u00f2n ");
                            stringBuffer.append(WukongMountain.fmt(cooldownEndAt - l2));
                            stringBuffer.append(" \u0111\u1ec3 v\u00e0o l\u1ea1i.");
                            KKRBridge.msg(stringBuffer.toString());
                        } else {
                            KKRBridge.msg("Phi\u00ean Ng\u0169 H\u00e0nh S\u01a1n \u0111\u00e3 k\u1ebft th\u00fac.");
                        }
                        WukongMountain.flyOut();
                    }
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void show(int n2, String string, String[] stringArray) {
        try {
            bv_0 bv_02 = am.a((short)n2);
            if (bv_02 == null) {
                bv_0 bv_03 = n2 == 48 ? finalGoku : (bv_02 = ba.pU == 122 ? finalMonk : roamNpc);
            }
            if (bv_02 == null) {
                return;
            }
            am.a(stringArray, bv_02);
            KKRBridge.npcMenuText(string, bv_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean onNpcOpen(int n2, int n3) {
        WukongMountain.scopeSync();
        if (n2 == 49 && WukongMountain.roamEligible(n3) && n3 == roamMap) {
            WukongMountain.show(49, "A mi ph\u00f2 ph\u00f2, th\u00ed ch\u1ee7 h\u00e3y gi\u00fap gi\u1ea3i c\u1ee9u \u0111\u1ed3 \u0111\u1ec7 c\u1ee7a b\u1ea7n t\u0103ng \u0111ang b\u1ecb phong \u1ea5n t\u1ea1i ng\u0169 h\u00e0nh s\u01a1n", new String[]{"\u0110\u1ed3ng \u00fd", "Nhi\u1ec7m v\u1ee5 h\u1ed9 t\u1ed1ng", "T\u1eeb ch\u1ed1i", "Nh\u1eadn th\u01b0\u1edfng"});
            return true;
        }
        if (active && n3 == 122 && n2 == 48) {
            WukongMountain.show(48, "Chu mi nga", new String[]{"T\u1eb7ng qu\u1ea3 H\u1ed3ng \u0110\u00e0o", "T\u1eb7ng qu\u1ea3 H\u1ed3ng \u0110\u00e0o Ch\u00edn"});
            return true;
        }
        if (active && n3 == 122 && n2 == 49) {
            WukongMountain.show(49, "A mi ph\u00f2 ph\u00f2", new String[]{"Gi\u1ea3i phong \u1ea5n", "Ra kh\u1ecfi \u0111\u00e2y"});
            return true;
        }
        return false;
    }

    private static void startEntry() {
        Object object = WukongMountain.player();
        if (object == null) {
            return;
        }
        long l2 = WukongNativeClock.nowMillis();
        if (active && l2 >= endAt) {
            WukongMountain.expire();
            l2 = WukongNativeClock.nowMillis();
        }
        if (!active) {
            if (cooldownEndAt > 0L && l2 < cooldownEndAt) {
                StringBuffer stringBuffer = new StringBuffer("Ng\u0169 H\u00e0nh S\u01a1n c\u00f2n ");
                stringBuffer.append(WukongMountain.fmt(cooldownEndAt - l2));
                stringBuffer.append(" m\u1edbi c\u00f3 th\u1ec3 v\u00e0o l\u1ea1i.");
                KKRBridge.msg(stringBuffer.toString());
                return;
            }
            if (cooldownEndAt > 0L) {
                cooldownEndAt = 0L;
            }
            active = true;
            endAt = l2 + 1800000L;
            try {
                c_0 c_02 = KKRBridge.playerChar();
                returnX = c_02 != null ? KKRBridge.charX(c_02) : 100;
                returnY = c_02 != null ? KKRBridge.charY(c_02) : 300;
            }
            catch (Throwable throwable) {
                returnX = 100;
                returnY = 300;
            }
            returnMap = ba.pU;
            WukongMountain.saveSession();
        }
        entryPending = false;
        ejectRequested = false;
        try {
            KKRBridge.capsuleTravel(123, 120, 5);
        }
        catch (Throwable throwable) {
            KKRBridge.teleport(123, 120, 288);
        }
    }

    public static boolean handleNativeEntry() {
        return false;
    }

    public static boolean onNpcSelect(int n2, int n3, int n4) {
        WukongMountain.scopeSync();
        if (n2 == 49 && WukongMountain.roamEligible(n3) && n3 == roamMap) {
            if (n4 == 0) {
                WukongMountain.startEntry();
            }
            return true;
        }
        if (active && n3 == 122 && n2 == 48) {
            if (n4 == 0) {
                WukongMountain.giftPeach(false);
            } else if (n4 == 1) {
                WukongMountain.giftPeach(true);
            }
            return true;
        }
        if (active && n3 == 122 && n2 == 49) {
            if (n4 == 0) {
                WukongMountain.releaseSeal();
            }
            if (n4 == 1) {
                WukongMountain.flyOut();
            }
            return true;
        }
        return false;
    }

    private static int countItem(Object object, int n2) {
        try {
            return WMBridge.countItem(object, n2);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static boolean consume(Object object, int n2, int n3) {
        try {
            return WMBridge.consumeItem(object, n2, n3);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static m anchorMob() {
        try {
            if (am.var_a_O_X == null) {
                return null;
            }
            for (int i = 0; i < am.var_a_O_X.size(); ++i) {
                Object e2 = am.var_a_O_X.elementAt(i);
                if (!(e2 instanceof m)) continue;
                return (m)e2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void dropLetter(int n2) {
        try {
            int n3;
            m m2 = WukongMountain.anchorMob();
            if (m2 == null) {
                WMBridge.addSimpleItem(WukongMountain.player(), n2, 1);
                WMBridge.saveRefresh(WukongMountain.player());
                return;
            }
            int n4 = finalGokuX > 0 ? finalGokuX : m2.cp;
            int n5 = KKRBridge.dropGroundAt(m2, n2, 1, n4, n3 = finalGokuY > 0 ? finalGokuY : m2.cq);
            if (n5 >= 0) {
                DT.autoAttract(n5);
            }
        }
        catch (Throwable throwable) {
            WMBridge.addSimpleItem(WukongMountain.player(), n2, 1);
            WMBridge.saveRefresh(WukongMountain.player());
        }
    }

    private static void giftPeach(boolean bl2) {
        int n2;
        int n3;
        int n4;
        Object object = WukongMountain.player();
        int n5 = n4 = bl2 ? 542 : 541;
        if (object == null || WukongMountain.countItem(object, n4) < 1) {
            KKRBridge.msg(bl2 ? "B\u1ea1n kh\u00f4ng c\u00f3 Qu\u1ea3 H\u1ed3ng \u0110\u00e0o Ch\u00edn." : "B\u1ea1n kh\u00f4ng c\u00f3 Qu\u1ea3 H\u1ed3ng \u0110\u00e0o.");
            return;
        }
        if (!WukongMountain.consume(object, n4, 1)) {
            return;
        }
        int n6 = !bl2 ? ((n3 = WukongMountain.random(3)) == 0 ? 537 : (n3 == 1 ? 539 : 540)) : ((n2 = WukongMountain.random(100)) < 50 ? 538 : (n2 < 67 ? 537 : (n2 < 84 ? 539 : 540)));
        WMBridge.saveRefresh(object);
        WukongMountain.dropLetter(n6);
    }

    private static void releaseSeal() {
        Object object = WukongMountain.player();
        if (object == null) {
            return;
        }
        if (WukongMountain.countItem(object, 537) < 10 || WukongMountain.countItem(object, 538) < 10 || WukongMountain.countItem(object, 539) < 10 || WukongMountain.countItem(object, 540) < 10) {
            KKRBridge.msg("C\u1ea7n 10 Ch\u1eef Gi\u1ea3i, 10 Ch\u1eef Khai, 10 Ch\u1eef Phong v\u00e0 10 Ch\u1eef \u1ea4n.");
            return;
        }
        int n2 = WukongMountain.random(2) == 0 ? 547 : 548;
        int n3 = 30 + WukongMountain.random(21);
        int n4 = 30 + WukongMountain.random(21);
        int n5 = 30 + WukongMountain.random(21);
        int n6 = 50 + WukongMountain.random(51);
        if (!WMBridge.canAddItem(object)) {
            KKRBridge.msg("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y.");
            return;
        }
        if (!(WukongMountain.consume(object, 537, 10) && WukongMountain.consume(object, 538, 10) && WukongMountain.consume(object, 539, 10) && WukongMountain.consume(object, 540, 10))) {
            KKRBridge.msg("Kh\u00f4ng \u0111\u1ee7 ch\u1eef \u0111\u1ec3 gi\u1ea3i phong \u1ea5n.");
            return;
        }
        if (!WMBridge.addCostumeReward(object, n2, n3, n4, n5, n6)) {
            KKRBridge.msg("Kh\u00f4ng th\u1ec3 t\u1ea1o c\u1ea3i trang.");
            return;
        }
        WMBridge.saveRefresh(object);
        try {
            bv_0 bv_02 = am.a((short)49);
            if (bv_02 != null) {
                bv_02.a("Gi\u1ea3i khai phong \u1ea5n");
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        KKRBridge.msg("\u0110\u00e3 nh\u1eadn c\u1ea3i trang \u0111\u1ec7 t\u1eed.");
    }

    public static long capPlayerMobDamage(long l2) {
        if (WukongMountain.mountain(ba.pU) && WukongMountain.active() && l2 > 500000L) {
            return 500000L;
        }
        return l2;
    }

    public static int addPeachDrops(m m2, int[] nArray, int n2) {
        if (!WukongMountain.mountain(ba.pU) || !WukongMountain.active() || m2 == null || nArray == null) {
            return n2;
        }
        try {
            if (n2 < nArray.length && w_0.rollDrop(100, 30)) {
                nArray[n2++] = KKRBridge.dropGround(m2, 541, 1);
            }
            if (n2 < nArray.length && w_0.rollDrop(100, 15)) {
                nArray[n2++] = KKRBridge.dropGround(m2, 542, 1);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n2;
    }

    public static boolean playerEquipBlocked(Object object) {
        try {
            int n2 = WMBridge.itemId(object);
            return n2 == 547 || n2 == 548;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean active() {
        WukongMountain.scopeSync();
        return active && WukongNativeClock.nowMillis() < endAt;
    }

    public static long remaining() {
        WukongMountain.scopeSync();
        long l2 = endAt - WukongNativeClock.nowMillis();
        return l2 > 0L ? l2 : 0L;
    }

    public static long cooldownRemaining() {
        WukongMountain.scopeSync();
        long l2 = cooldownEndAt - WukongNativeClock.nowMillis();
        return l2 > 0L ? l2 : 0L;
    }

    public static int currentRoamMap() {
        WukongMountain.scopeSync();
        return roamMap;
    }

    static {
        finalGokuX = -1;
        finalGokuY = -1;
        nextGokuChat = 0L;
        entryPending = false;
        ejectRequested = false;
        active = false;
        endAt = 0L;
        cooldownEndAt = 0L;
        returnMap = 0;
        returnX = 100;
        returnY = 300;
        loadedScope = null;
    }

    public static void debugClearTime() {
        WukongMountain.scopeSync();
        cooldownEndAt = 0L;
        WukongMountain.saveSession();
    }
}

