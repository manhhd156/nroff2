/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.r_0;
import a.c_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.BGAccess;
import patch.DH23Access;
import patch.DT;
import patch.PlantInvasionQuest;
import patch.PlayerScope;
import patch.Store;
import patch.WorldBossNativeClock;

public final class CH {
    public static final int CHILL1 = -30201;
    public static final int CHILL2 = -30202;
    private static final long RESPAWN_MS = 1200000L;
    private static final String STATE_KEY = "chill_chain_v1";
    private static final int MAGIC = 1128815665;
    private static final int MAP_ID = 163;
    private static int stage;
    private static long respawnAt;
    private static boolean initialized;
    private static final int[][] SKILLS;

    private CH() {
    }

    public static int[][] skills() {
        return SKILLS;
    }

    public static boolean isBoss(int n2) {
        return n2 == -30201 || n2 == -30202;
    }

    private static boolean playerReady() {
        H h;
        r_0 r_02 = r_0.a();
        return r_02 != null && (h = r_02.var_a_a_H_b) != null && h.yk >= 30;
    }

    private static void announce(String string) {
        try {
            BGAccess.announce(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void announceStage() {
        if (stage == 1) {
            CH.announce("Chilled \u0111\u00e3 xu\u1ea5t hi\u1ec7n \u1edf map cu\u1ed1i H\u00e0nh tinh Th\u1ef1c V\u1eadt");
        } else if (stage == 2) {
            CH.announce("Chilled c\u1ea5p 2 \u0111\u00e3 xu\u1ea5t hi\u1ec7n \u1edf map cu\u1ed1i H\u00e0nh tinh Th\u1ef1c V\u1eadt");
        }
    }

    private static void saveState() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1128815665);
            dataOutputStream.writeInt(stage);
            dataOutputStream.writeLong(respawnAt);
            dataOutputStream.flush();
            Store.write(PlayerScope.key("chill_chain_v2"), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean loadState() {
        try {
            byte[] byArray = Store.read(PlayerScope.key("chill_chain_v2"));
            if (byArray == null || byArray.length < 16) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1128815665) {
                return false;
            }
            int n2 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            if (n2 < 0 || n2 > 2) {
                return false;
            }
            if (n2 != 0) {
                l2 = 0L;
            }
            stage = n2;
            respawnAt = l2;
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void start(boolean bl2) {
        stage = 1;
        respawnAt = 0L;
        CH.saveState();
        if (bl2) {
            CH.announceStage();
        }
    }

    public static synchronized void tick() {
        CH.scopeSync();
        if (!CH.playerReady()) {
            return;
        }
        long l2 = WorldBossNativeClock.nowMillis();
        if (!initialized) {
            initialized = true;
            if (!CH.loadState()) {
                CH.start(true);
                return;
            }
            if (stage == 1 || stage == 2) {
                CH.announceStage();
                return;
            }
        }
        if (stage == 0 && l2 >= respawnAt) {
            CH.start(true);
        }
    }

    public static synchronized int allowed(int n2, int n3) {
        CH.scopeSync();
        if (!CH.isBoss(n2)) {
            return -1;
        }
        if (!initialized) {
            return 0;
        }
        if (n3 != 163) {
            return 0;
        }
        if (n2 == -30201) {
            return stage == 1 ? 1 : 0;
        }
        return stage == 2 ? 1 : 0;
    }

    private static m anchor(c_0 c_02) {
        m m2 = new m();
        m2.cp = DH23Access.x(c_02);
        m2.cq = DH23Access.ypos(c_02);
        m2.cI = 1;
        return m2;
    }

    private static void attract(int n2) {
        if (n2 < 0) {
            return;
        }
        try {
            DT.autoAttract(n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int randBetween(int n2, int n3) {
        return n2 + BGAccess.random(n3 - n2 + 1);
    }

    private static void dropCommon(m m2) {
        CH.attract(BGAccess.drop5(m2, 1070, 20, -1, 0));
    }

    private static void dropChill2Costume(m m2) {
        int[] nArray = new int[]{50, 95, 96, 101, 106, 100};
        int[] nArray2 = new int[]{CH.randBetween(10, 50), 10, 10, CH.randBetween(10, 50), 0, CH.randBetween(20, 50)};
        CH.attract(BGAccess.dropOptions(m2, 986, 1, nArray, nArray2));
    }

    public static synchronized boolean onDead(c_0 c_02) {
        CH.scopeSync();
        if (c_02 == null) {
            return false;
        }
        int n2 = DH23Access.z(c_02);
        if (!CH.isBoss(n2)) {
            return false;
        }
        m m2 = CH.anchor(c_02);
        if (n2 == -30201) {
            if (stage == 1) {
                CH.dropCommon(m2);
                stage = 2;
                respawnAt = 0L;
                CH.saveState();
                CH.announceStage();
            }
            PlantInvasionQuest.onBossDead(n2);
            return true;
        }
        if (stage == 2) {
            CH.dropCommon(m2);
            CH.attract(BGAccess.drop5(m2, 15, 1, -1, 0));
            CH.dropChill2Costume(m2);
            stage = 0;
            respawnAt = WorldBossNativeClock.nowMillis() + 1200000L;
            CH.saveState();
        }
        PlantInvasionQuest.onBossDead(n2);
        return true;
    }

    public static long adjustDamage(int n2, long l2) {
        if (n2 == -30201) {
            return CH.randBetween(600000, 1500000);
        }
        if (n2 == -30202) {
            return CH.randBetween(800000, 1600000);
        }
        return l2;
    }

    public static synchronized int currentStage() {
        CH.scopeSync();
        return stage;
    }

    public static synchronized int currentMap() {
        CH.scopeSync();
        return 163;
    }

    public static synchronized long respawnAt() {
        CH.scopeSync();
        return respawnAt;
    }

    static {
        SKILLS = new int[][]{{0, 7, 850, 100}, {1, 7, 1300, 100}};
    }

    private static void scopeSync() {
        if (PlayerScope.changed("boss_chilled")) {
            stage = 0;
            respawnAt = 0L;
            initialized = false;
        }
    }

    public static synchronized void forceStage(int n2) {
        CH.scopeSync();
        if (n2 >= 0 && n2 <= 2) {
            stage = n2;
            respawnAt = 0L;
            initialized = true;
            CH.saveState();
            if (n2 == 1 || n2 == 2) {
                CH.announceStage();
            }
        }
    }

    public static synchronized void debugClearTime() {
        CH.scopeSync();
        if (!initialized) {
            initialized = true;
            CH.loadState();
        }
        respawnAt = 0L;
        CH.saveState();
    }
}

