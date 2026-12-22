/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.ba;
import a.bv_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Method;
import patch.DH23Access;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.Store;
import patch.TA;

public final class TB {
    private static final int NPC_ID = 74;
    private static final int AVATAR = 10477;
    private static final long MOVE_MS = 480000L;
    private static final String STATE_KEY = "tori_bot_roam_v2";
    private static final int MAGIC = 1413632561;
    private static boolean initialized;
    private static int mapId;
    private static int x;
    private static int y;
    private static long nextMoveAt;
    private static int lastLoadedMap;
    private static bv_0 activeNpc;
    private static int noticePendingMap;
    private static final int CALICH_NPC_ID = 38;
    private static final int CALICH_AVATAR = 1364;
    private static final long CALICH_MOVE_MS = 480000L;
    private static final String CALICH_STATE_KEY = "calich_roam_v1";
    private static final int CALICH_MAGIC = 1128352843;
    private static boolean calichInitialized;
    private static int calichMapId;
    private static int calichX;
    private static int calichY;
    private static long calichNextMoveAt;
    private static bv_0 calichActiveNpc;

    private TB() {
    }

    private static int randomMapOtherThan(int n2) {
        int n3 = n2;
        int n4 = 0;
        while (n3 == n2 && n4++ < 16) {
            n3 = DH23Access.random(3) * 7 + DH23Access.random(7);
        }
        if (n3 == n2) {
            n3 = (n2 + 1) % 21;
        }
        return n3;
    }

    private static int randomCalichMapOtherThan(int n2) {
        int n3 = n2;
        int n4 = 0;
        while (n3 == n2 && n4++ < 16) {
            n3 = 27 + DH23Access.random(3);
        }
        if (n3 == n2) {
            n3 = n2 < 27 || n2 > 29 ? 27 : 27 + (n2 - 27 + 1) % 3;
        }
        return n3;
    }

    private static void saveState() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1413632561);
            dataOutputStream.writeInt(mapId);
            dataOutputStream.writeInt(x);
            dataOutputStream.writeInt(y);
            dataOutputStream.writeLong(nextMoveAt);
            dataOutputStream.flush();
            Store.write(PlayerScope.key(STATE_KEY), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean loadState() {
        try {
            byte[] byArray = Store.read(PlayerScope.key(STATE_KEY));
            if (byArray == null || byArray.length < 24) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1413632561) {
                return false;
            }
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            if (n2 < 0 || n2 > 20 || l2 <= 0L) {
                return false;
            }
            mapId = n2;
            x = n3;
            y = n4;
            nextMoveAt = l2;
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void saveCalichState() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1128352843);
            dataOutputStream.writeInt(calichMapId);
            dataOutputStream.writeInt(calichX);
            dataOutputStream.writeInt(calichY);
            dataOutputStream.writeLong(calichNextMoveAt);
            dataOutputStream.flush();
            Store.write(PlayerScope.key(CALICH_STATE_KEY), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean loadCalichState() {
        try {
            byte[] byArray = Store.read(PlayerScope.key(CALICH_STATE_KEY));
            if (byArray == null || byArray.length < 24) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1128352843) {
                return false;
            }
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            if (n2 < 27 || n2 > 29 || l2 <= 0L) {
                return false;
            }
            calichMapId = n2;
            calichX = n3;
            calichY = n4;
            calichNextMoveAt = l2;
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void moveNow(long l2) {
        mapId = TB.randomMapOtherThan(mapId);
        x = -1;
        y = -1;
        nextMoveAt = l2 + 480000L;
        activeNpc = null;
        TB.saveState();
    }

    private static void moveCalichNow(long l2) {
        calichMapId = TB.randomCalichMapOtherThan(calichMapId);
        calichX = -1;
        calichY = -1;
        calichNextMoveAt = l2 + 480000L;
        calichActiveNpc = null;
        TB.saveCalichState();
    }

    private static boolean npcIdIs(bv_0 bv_02, int n2) {
        try {
            return TA.npcId(bv_02) == n2;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean isTori(bv_0 bv_02) {
        return TB.npcIdIs(bv_02, 74);
    }

    private static boolean isCalich(bv_0 bv_02) {
        return TB.npcIdIs(bv_02, 38);
    }

    private static void removeToriStaticCopies(boolean bl2) {
        try {
            O o = am.var_a_O_Y;
            if (o == null) {
                return;
            }
            for (int i = o.size() - 1; i >= 0; --i) {
                bv_0 bv_02;
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof bv_0) || !TB.isTori(bv_02 = (bv_0)e2) || bl2 && bv_02 == activeNpc) continue;
                o.o(i);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void removeCalichStaticCopies(boolean bl2) {
        try {
            O o = am.var_a_O_Y;
            if (o == null) {
                return;
            }
            for (int i = o.size() - 1; i >= 0; --i) {
                bv_0 bv_02;
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof bv_0) || !TB.isCalich(bv_02 = (bv_0)e2) || bl2 && bv_02 == calichActiveNpc) continue;
                o.o(i);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean validPosition(int n2, int n3) {
        try {
            if (n2 < 0 || n3 < 0 || n2 >= ba.pM || n3 > ba.pN) {
                return false;
            }
            if (!ba.c(n2, n3, 2)) {
                return false;
            }
            O o = am.var_a_O_X;
            if (o == null || o.size() == 0) {
                return false;
            }
            int n4 = ba.aA;
            if (n4 <= 0) {
                n4 = 24;
            }
            for (int i = 0; i < o.size(); ++i) {
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof m)) continue;
                m m2 = (m)e2;
                int n5 = m2.cq;
                if (n5 <= 0 || Math.abs(n5 - n3) > n4) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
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
            int n5 = DH23Access.random(n4);
            for (int i = 0; i < n4; ++i) {
                int n6;
                Object e2 = o.elementAt((n5 + i) % n4);
                if (!(e2 instanceof m)) continue;
                m m2 = (m)e2;
                int n7 = m2.cp;
                int n8 = m2.cq;
                if (n7 <= 0 || n8 <= 0 || n7 >= n3 || n8 > ba.pN || !ba.c(n7, n8, 2)) continue;
                int n9 = DH23Access.random(2) == 0 ? -1 : 1;
                for (n6 = 2; n6 <= 8; ++n6) {
                    for (int j = 0; j < 2; ++j) {
                        int n10;
                        int n11 = j == 0 ? n9 : -n9;
                        int n12 = n7 + n11 * n6 * n2;
                        if (n12 < n2 || n12 >= n3 - n2 || !ba.c(n12, n8, 2) || (n10 = ba.n(n8)) > n2 && ba.c(n12, n10 - n2, 2)) continue;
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

    private static void spawnToriIfNeeded() {
        try {
            if (ba.pU != mapId || am.var_a_O_Y == null) {
                return;
            }
            if (activeNpc != null && am.var_a_O_Y.contains(activeNpc)) {
                return;
            }
            if (!TB.validPosition(x, y)) {
                int[] nArray = TB.findMobFloor();
                if (nArray == null) {
                    return;
                }
                x = nArray[0];
                y = nArray[1];
                TB.saveState();
            }
            activeNpc = new bv_0(74, 0, x, y, 74, 10477);
            am.var_a_O_Y.b(activeNpc);
        }
        catch (Throwable throwable) {
            activeNpc = null;
        }
    }

    private static void spawnCalichIfNeeded() {
        try {
            if (ba.pU != calichMapId || am.var_a_O_Y == null) {
                return;
            }
            if (calichActiveNpc != null && am.var_a_O_Y.contains(calichActiveNpc)) {
                return;
            }
            if (!TB.validPosition(calichX, calichY)) {
                int[] nArray = TB.findMobFloor();
                if (nArray == null) {
                    return;
                }
                calichX = nArray[0];
                calichY = nArray[1];
                TB.saveCalichState();
            }
            calichActiveNpc = new bv_0(38, 0, calichX, calichY, 38, 1364);
            am.var_a_O_Y.b(calichActiveNpc);
        }
        catch (Throwable throwable) {
            calichActiveNpc = null;
        }
    }

    private static void showToriNotice() {
        try {
            Class<?> clazz = Class.forName("a.a.E");
            Method method = clazz.getMethod("B", String.class);
            method.invoke(null, "H\u1eafn ta l\u00e0 ai?");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void tick() {
        TB.scopeSync();
        TB.scopeSyncCalich();
        try {
            boolean bl2;
            int n2;
            long l2 = ServerGameClock.nowMillis();
            if (!initialized) {
                initialized = true;
                if (!TB.loadState()) {
                    mapId = TB.randomMapOtherThan(-1);
                    y = -1;
                    x = -1;
                    nextMoveAt = l2 + 480000L;
                    TB.saveState();
                } else if (l2 >= nextMoveAt) {
                    TB.moveNow(l2);
                }
            }
            if (!calichInitialized) {
                calichInitialized = true;
                if (!TB.loadCalichState()) {
                    calichMapId = TB.randomCalichMapOtherThan(-1);
                    calichY = -1;
                    calichX = -1;
                    calichNextMoveAt = l2 + 480000L;
                    TB.saveCalichState();
                } else if (l2 >= calichNextMoveAt) {
                    TB.moveCalichNow(l2);
                }
            }
            if (l2 >= nextMoveAt) {
                TB.moveNow(l2);
            }
            if (l2 >= calichNextMoveAt) {
                TB.moveCalichNow(l2);
            }
            if ((n2 = ba.pU) != lastLoadedMap) {
                lastLoadedMap = n2;
                activeNpc = null;
                calichActiveNpc = null;
                noticePendingMap = n2 == mapId ? n2 : -1;
            }
            boolean bl3 = n2 == mapId && activeNpc != null && am.var_a_O_Y != null && am.var_a_O_Y.contains(activeNpc);
            TB.removeToriStaticCopies(bl3);
            if (!bl3) {
                activeNpc = null;
            }
            boolean bl4 = bl2 = n2 == calichMapId && calichActiveNpc != null && am.var_a_O_Y != null && am.var_a_O_Y.contains(calichActiveNpc);
            if (n2 == 27) {
                TB.removeCalichStaticCopies(bl2);
            }
            if (n2 == mapId) {
                TB.spawnToriIfNeeded();
                if (noticePendingMap == n2 && activeNpc != null && am.var_a_O_Y != null && am.var_a_O_Y.contains(activeNpc)) {
                    TB.showToriNotice();
                    noticePendingMap = -1;
                }
            } else {
                noticePendingMap = -1;
            }
            if (n2 == calichMapId) {
                TB.spawnCalichIfNeeded();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static int currentMap() {
        TB.scopeSync();
        return mapId;
    }

    public static long nextMoveAt() {
        TB.scopeSync();
        return nextMoveAt;
    }

    private static void scopeSync() {
        if (PlayerScope.changed("boss_tori")) {
            initialized = false;
            mapId = -1;
            x = -1;
            y = -1;
            nextMoveAt = 0L;
            lastLoadedMap = -999;
            activeNpc = null;
            noticePendingMap = -1;
        }
    }

    private static void scopeSyncCalich() {
        if (PlayerScope.changed("npc_calich_roam")) {
            calichInitialized = false;
            calichMapId = -1;
            calichX = -1;
            calichY = -1;
            calichNextMoveAt = 0L;
            calichActiveNpc = null;
        }
    }

    static {
        mapId = -1;
        x = -1;
        y = -1;
        lastLoadedMap = -999;
        noticePendingMap = -1;
        calichMapId = -1;
        calichX = -1;
        calichY = -1;
    }
}

