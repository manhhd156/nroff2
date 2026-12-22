/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.ba;
import a.bv_0;
import a.c_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.DH23Access;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.Store;
import patch.TA;

public final class MyuuRoam {
    private static final int NPC_ID = 83;
    private static final int AVATAR = 12097;
    private static final long MOVE_MS = 480000L;
    private static final String STATE_KEY = "myuu_roam_xayda_v1";
    private static final int MAGIC = 1297700145;
    private static final int[] MAPS = new int[]{14, 15, 16, 17, 18, 19, 20};
    private static boolean initialized;
    private static int mapId;
    private static int x;
    private static int y;
    private static long nextMoveAt;
    private static int lastLoadedMap;
    private static bv_0 activeNpc;

    private MyuuRoam() {
    }

    private static void scopeSync() {
        if (PlayerScope.changed("npc_myuu_roam")) {
            initialized = false;
            mapId = -1;
            x = -1;
            y = -1;
            nextMoveAt = 0L;
            lastLoadedMap = -999;
            activeNpc = null;
        }
    }

    private static int randomMapOtherThan(int n2) {
        int n3;
        int n4;
        if (MAPS.length <= 1) {
            return MAPS[0];
        }
        int n5 = n2;
        for (n4 = 0; n4 < 16 && n5 == n2; ++n4) {
            n3 = DH23Access.random(MAPS.length);
            if (n3 < 0) {
                n3 = -n3;
            }
            n5 = MAPS[n3 %= MAPS.length];
        }
        if (n5 == n2) {
            n4 = 0;
            for (n3 = 0; n3 < MAPS.length; ++n3) {
                if (MAPS[n3] != n2) continue;
                n4 = n3;
                break;
            }
            n5 = MAPS[(n4 + 1) % MAPS.length];
        }
        return n5;
    }

    private static void saveState() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1297700145);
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
            if (dataInputStream.readInt() != 1297700145) {
                return false;
            }
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            if (!MyuuRoam.validMap(n2) || l2 <= 0L) {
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

    private static void moveNow(long l2) {
        mapId = MyuuRoam.randomMapOtherThan(mapId);
        x = -1;
        y = -1;
        nextMoveAt = l2 + 480000L;
        activeNpc = null;
        MyuuRoam.saveState();
    }

    private static boolean validPosition(int n2, int n3) {
        try {
            if (n2 < 0 || n3 < 0 || n2 >= ba.pM || n3 > ba.pN) {
                return false;
            }
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int[] findMobFloor() {
        try {
            int n2;
            int n3;
            O o = am.var_a_O_X;
            if (o == null || o.size() == 0) {
                return null;
            }
            int n4 = ba.aA;
            if (n4 <= 0) {
                n4 = 24;
            }
            if ((n3 = DH23Access.random(n2 = o.size())) < 0) {
                n3 = -n3;
            }
            if (n2 > 0) {
                n3 %= n2;
            }
            for (int i = 0; i < n2; ++i) {
                Object e2 = o.elementAt((n3 + i) % n2);
                if (!(e2 instanceof m)) continue;
                m m2 = (m)e2;
                int n5 = m2.cp;
                int n6 = m2.cq;
                if (n5 <= 0 || n6 <= 0 || n5 >= ba.pM || n6 > ba.pN || !ba.c(n5, n6, 2)) continue;
                int n7 = ba.n(n6);
                if (n7 > 0) {
                    return new int[]{n5, n7};
                }
                return new int[]{n5, n6};
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static int[] findPlayerFloor() {
        try {
            int n2;
            c_0 c_02 = DH23Access.player();
            if (c_02 == null) {
                return null;
            }
            int n3 = DH23Access.x(c_02);
            int n4 = DH23Access.ypos(c_02);
            int n5 = ba.aA;
            if (n5 <= 0) {
                n5 = 24;
            }
            int n6 = DH23Access.random(2) == 0 ? -1 : 1;
            int[] nArray = new int[]{4, 6, 8, 2, 10, 12};
            for (n2 = 0; n2 < nArray.length; ++n2) {
                int n7;
                int n8 = n3 + n6 * nArray[n2] * n5;
                if (n8 < n5) {
                    n8 = n5;
                }
                if (n8 >= ba.pM - n5) {
                    n8 = ba.pM - n5 - 1;
                }
                if ((n7 = ba.n(n4)) <= 0) {
                    n7 = n4;
                }
                if (MyuuRoam.validPosition(n8, n7)) {
                    return new int[]{n8, n7};
                }
                n6 = -n6;
            }
            n2 = ba.n(n4);
            if (n2 <= 0) {
                n2 = n4;
            }
            if (MyuuRoam.validPosition(n3, n2)) {
                return new int[]{n3, n2};
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static boolean isMyuu(bv_0 bv_02) {
        try {
            return bv_02 != null && TA.npcId(bv_02) == 83;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void removeExtraCopies(boolean bl2) {
        try {
            O o = am.var_a_O_Y;
            if (o == null) {
                return;
            }
            for (int i = o.size() - 1; i >= 0; --i) {
                bv_0 bv_02;
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof bv_0) || !MyuuRoam.isMyuu(bv_02 = (bv_0)e2) || bl2 && bv_02 == activeNpc) continue;
                o.o(i);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void spawnIfNeeded() {
        try {
            if (ba.pU != mapId || am.var_a_O_Y == null) {
                return;
            }
            if (activeNpc != null && am.var_a_O_Y.contains(activeNpc)) {
                return;
            }
            if (!MyuuRoam.validPosition(x, y)) {
                int[] nArray = MyuuRoam.findMobFloor();
                if (nArray == null) {
                    nArray = MyuuRoam.findPlayerFloor();
                }
                if (nArray == null) {
                    return;
                }
                x = nArray[0];
                y = nArray[1];
                MyuuRoam.saveState();
            }
            activeNpc = new bv_0(83, 0, x, y, 83, 12097);
            am.var_a_O_Y.b(activeNpc);
            MyuuRoam.removeExtraCopies(true);
        }
        catch (Throwable throwable) {
            activeNpc = null;
        }
    }

    public static synchronized void tick() {
        int n2;
        MyuuRoam.scopeSync();
        long l2 = ServerGameClock.nowMillis();
        if (!initialized) {
            initialized = true;
            if (!MyuuRoam.loadState()) {
                mapId = MyuuRoam.randomMapOtherThan(-1);
                x = -1;
                y = -1;
                nextMoveAt = l2 + 480000L;
                MyuuRoam.saveState();
            } else if (l2 >= nextMoveAt) {
                MyuuRoam.moveNow(l2);
            }
        }
        if (l2 >= nextMoveAt) {
            MyuuRoam.moveNow(l2);
        }
        if ((n2 = ba.pU) != lastLoadedMap) {
            lastLoadedMap = n2;
            activeNpc = null;
            MyuuRoam.removeExtraCopies(false);
        }
        MyuuRoam.spawnIfNeeded();
    }

    public static int currentMap() {
        MyuuRoam.scopeSync();
        return mapId;
    }

    public static long nextMoveAt() {
        MyuuRoam.scopeSync();
        return nextMoveAt;
    }

    static {
        mapId = -1;
        x = -1;
        y = -1;
        lastLoadedMap = -999;
    }
}

