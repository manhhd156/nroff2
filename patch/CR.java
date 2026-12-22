/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.h_0;
import a.a.r_0;
import a.c_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import p.Gate;
import patch.CC;
import patch.DH23Access;
import patch.DT;
import patch.GC;
import patch.Notice;
import patch.PlayerScope;
import patch.Store;
import patch.WorldBossNativeClock;

public final class CR {
    public static final int FROST1 = -30001;
    public static final int FROST2 = -30002;
    public static final int FROST3 = -30003;
    private static final long RESPAWN_MS = 600000L;
    private static final String STATE_KEY = "cooler_chain_v1";
    private static final int MAGIC = 1129075249;
    private static int stage;
    private static int mapId;
    private static long respawnAt;
    private static boolean initialized;
    private static final int[][] SKILLS;

    private CR() {
    }

    public static int[][] skills() {
        return SKILLS;
    }

    public static boolean isCooler(int n2) {
        return n2 == -30001 || n2 == -30002 || n2 == -30003;
    }

    private static boolean playerReady() {
        try {
            return r_0.a() != null && r_0.a().var_a_a_H_b != null;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int randomMap() {
        return CC.avoidForFrost(GC.avoidForFrost(105 + h_0.w(6)));
    }

    private static String mapName(int n2) {
        switch (n2) {
            case 105: {
                return "C\u00e1nh \u0111\u1ed3ng tuy\u1ebft";
            }
            case 106: {
                return "R\u1eebng tuy\u1ebft";
            }
            case 107: {
                return "N\u00fai tuy\u1ebft";
            }
            case 108: {
                return "D\u00f2ng s\u00f4ng b\u0103ng";
            }
            case 109: {
                return "R\u1eebng b\u0103ng";
            }
            case 110: {
                return "Hang b\u0103ng";
            }
        }
        return new StringBuilder().append("map ").append(n2).toString();
    }

    private static void announce() {
        try {
            Notice.boss(new StringBuilder().append("Frost \u0111\u00e3 xu\u1ea5t hi\u1ec7n \u1edf map ").append(CR.mapName(mapId)).toString());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void saveState() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1129075249);
            dataOutputStream.writeInt(stage);
            dataOutputStream.writeInt(mapId);
            dataOutputStream.writeLong(respawnAt);
            dataOutputStream.flush();
            Store.write(PlayerScope.key("frost_chain_v2"), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean loadState() {
        try {
            byte[] byArray = Store.read(PlayerScope.key("frost_chain_v2"));
            if (byArray == null || byArray.length < 20) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1129075249) {
                return false;
            }
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            if (n2 < 0 || n2 > 3) {
                return false;
            }
            if (n3 < 105 || n3 > 110) {
                return false;
            }
            if (n2 != 0) {
                l2 = 0L;
            }
            stage = n2;
            mapId = n3;
            respawnAt = l2;
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void startFrost1(boolean bl2) {
        stage = 1;
        mapId = CR.randomMap();
        respawnAt = 0L;
        CR.saveState();
        if (bl2) {
            CR.announce();
        }
    }

    public static synchronized void tick() {
        CR.scopeSync();
        if (!CR.playerReady()) {
            return;
        }
        long l2 = WorldBossNativeClock.nowMillis();
        if (!initialized) {
            initialized = true;
            if (!CR.loadState()) {
                CR.startFrost1(true);
                return;
            }
            if (stage == 1 || stage == 2 || stage == 3) {
                CR.announce();
                return;
            }
        }
        if (stage == 0 && l2 >= respawnAt) {
            CR.startFrost1(true);
        }
    }

    public static synchronized int allowed(int n2, int n3) {
        CR.scopeSync();
        if (!CR.isCooler(n2)) {
            return -1;
        }
        if (!initialized) {
            return 0;
        }
        if (n3 != mapId) {
            return 0;
        }
        if (n2 == -30001) {
            return stage == 1 ? 1 : 0;
        }
        if (n2 == -30002) {
            return stage == 2 ? 1 : 0;
        }
        return stage == 3 ? 1 : 0;
    }

    private static m dropAnchor(c_0 c_02) {
        m m2 = new m();
        m2.cp = DH23Access.x(c_02);
        m2.cq = DH23Access.ypos(c_02);
        m2.cI = 1;
        return m2;
    }

    private static void dropLoot(c_0 c_02) {
        try {
            int n2;
            m m2 = CR.dropAnchor(c_02);
            int n3 = h_0.w(100);
            int n4 = n3 < 50 ? 1 : (n3 < 80 ? 2 : 3);
            int n5 = h_0.tm$drop5(m2, 1070, n4, -1, 0);
            if (n5 >= 0) {
                DT.autoAttract(n5);
            }
            if ((n2 = Gate.tm$dropGod(m2)) >= 0) {
                DT.autoAttract(n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean onDead(c_0 c_02) {
        CR.scopeSync();
        if (c_02 == null) {
            return false;
        }
        int n2 = DH23Access.z(c_02);
        if (!CR.isCooler(n2)) {
            return false;
        }
        if (n2 == -30001) {
            if (stage == 1) {
                CR.dropLoot(c_02);
                stage = 2;
                respawnAt = 0L;
                CR.saveState();
            }
            return true;
        }
        if (n2 == -30002) {
            if (stage == 2) {
                CR.dropLoot(c_02);
                stage = 3;
                respawnAt = 0L;
                CR.saveState();
            }
            return true;
        }
        if (stage == 3) {
            CR.dropLoot(c_02);
            stage = 0;
            respawnAt = WorldBossNativeClock.nowMillis() + 600000L;
            CR.saveState();
        }
        return true;
    }

    public static synchronized int currentStage() {
        CR.scopeSync();
        return stage;
    }

    public static synchronized int currentMap() {
        CR.scopeSync();
        return mapId;
    }

    public static synchronized long respawnAt() {
        CR.scopeSync();
        return respawnAt;
    }

    static {
        mapId = 105;
        SKILLS = new int[][]{{0, 7, 850, 100}, {1, 7, 1300, 100}};
    }

    private static void scopeSync() {
        if (PlayerScope.changed("boss_frost")) {
            stage = 0;
            mapId = 0;
            respawnAt = 0L;
            initialized = false;
        }
    }

    public static synchronized void debugClearTime() {
        CR.scopeSync();
        if (!initialized) {
            initialized = true;
            CR.loadState();
        }
        respawnAt = 0L;
        CR.saveState();
    }
}

