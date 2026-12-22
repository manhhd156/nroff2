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
import patch.CR;
import patch.DH23Access;
import patch.DT;
import patch.Notice;
import patch.PlayerScope;
import patch.Store;
import patch.WorldBossNativeClock;

public final class CC {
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

    private CC() {
    }

    public static int[][] skills() {
        return SKILLS;
    }

    public static boolean isCooler(int n2) {
        return n2 == -30011 || n2 == -30012;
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
        int n2;
        block1: {
            int n3 = -1;
            int n4 = 0;
            n4 = CR.currentStage();
            n3 = CR.currentMap();
            int n5 = 0;
            do {
                n2 = 105 + h_0.w(6);
                if (n4 <= 0 || n2 != n3) break block1;
            } while (++n5 < 12);
            n2 = 105 + (n2 - 105 + 1) % 6;
        }
        return n2;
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
        block5: {
            String string;
            block3: {
                block4: {
                    block2: {
                        if (stage != 1) break block2;
                        string = "Cooler 1 \u0111\u00e3 xu\u1ea5t hi\u1ec7n \u1edf map ";
                        break block3;
                    }
                    if (stage != 2) break block4;
                    string = "Cooler 2 \u0111\u00e3 xu\u1ea5t hi\u1ec7n \u1edf map ";
                    break block3;
                }
                if (stage != 3) break block5;
                string = "Cooler V\u00e0ng \u0111\u00e3 xu\u1ea5t hi\u1ec7n \u1edf map ";
            }
            Notice.boss(string + CC.mapName(mapId));
        }
    }

    private static void saveState() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1129270866);
            dataOutputStream.writeInt(stage);
            dataOutputStream.writeInt(mapId);
            dataOutputStream.writeLong(respawnAt);
            dataOutputStream.flush();
            Store.write(PlayerScope.key("cooler_chain_v3"), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean loadState() {
        try {
            byte[] byArray = Store.read(PlayerScope.key("cooler_chain_v3"));
            if (byArray == null || byArray.length < 20) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1129270866) {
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
        mapId = CC.randomMap();
        respawnAt = 0L;
        CC.saveState();
        if (bl2) {
            CC.announce();
        }
    }

    public static synchronized void tick() {
        CC.scopeSync();
        if (!CC.playerReady()) {
            return;
        }
        long l2 = WorldBossNativeClock.nowMillis();
        if (!initialized) {
            initialized = true;
            if (!CC.loadState()) {
                CC.startFrost1(true);
                return;
            }
            if (stage == 1 || stage == 2 || stage == 3) {
                CC.announce();
                return;
            }
        }
        if (stage == 0 && l2 >= respawnAt) {
            CC.startFrost1(true);
        }
    }

    public static synchronized int allowed(int n2, int n3) {
        block7: {
            int n4;
            block5: {
                block6: {
                    block4: {
                        CC.scopeSync();
                        if (n2 != -30011) break block4;
                        n4 = 1;
                        break block5;
                    }
                    if (n2 != -30012) break block6;
                    n4 = 2;
                    break block5;
                }
                if (n2 != -30010) break block7;
                n4 = 3;
            }
            if (!initialized || n3 != mapId || stage != n4) {
                return 0;
            }
            return 1;
        }
        return -1;
    }

    private static m dropAnchor(c_0 c_02) {
        m m2 = new m();
        m2.cp = DH23Access.x(c_02);
        m2.cq = DH23Access.ypos(c_02);
        m2.cI = 1;
        return m2;
    }

    private static void dropLoot(c_0 c_02) {
        int n2;
        int n3;
        m m2 = CC.dropAnchor(c_02);
        int n4 = h_0.tm$drop5(m2, 1070, n3 = h_0.w(5) + 1, -1, 0);
        if (n4 >= 0) {
            DT.autoAttract(n4);
        }
        int n5 = h_0.w(13);
        switch (n5) {
            case 0: {
                n2 = 233;
                break;
            }
            case 1: {
                n2 = 245;
                break;
            }
            case 2: {
                n2 = 257;
                break;
            }
            case 3: {
                n2 = 269;
                break;
            }
            case 4: {
                n2 = 237;
                break;
            }
            case 5: {
                n2 = 249;
                break;
            }
            case 6: {
                n2 = 261;
                break;
            }
            case 7: {
                n2 = 273;
                break;
            }
            case 8: {
                n2 = 241;
                break;
            }
            case 9: {
                n2 = 253;
                break;
            }
            case 10: {
                n2 = 265;
                break;
            }
            case 11: {
                n2 = 277;
                break;
            }
            case 12: {
                n2 = 281;
                break;
            }
            default: {
                n2 = 281;
            }
        }
        int n6 = 4 + h_0.w(3);
        int n7 = h_0.a(m2, n2, 1, 107, n6);
        if (n7 >= 0) {
            DT.autoAttract(n7);
        }
    }

    public static synchronized boolean onDead(c_0 c_02) {
        CC.scopeSync();
        if (c_02 != null) {
            int n2 = DH23Access.z(c_02);
            if (n2 == -30011) {
                if (stage == 1) {
                    CC.dropLoot(c_02);
                    stage = 2;
                    respawnAt = 0L;
                    CC.saveState();
                    CC.announce();
                    return true;
                }
            } else if (n2 == -30012 && stage == 2) {
                CC.dropLoot(c_02);
                stage = 3;
                respawnAt = 0L;
                CC.saveState();
                CC.announce();
                return true;
            }
        }
        return false;
    }

    public static synchronized int currentStage() {
        CC.scopeSync();
        return stage;
    }

    public static synchronized int currentMap() {
        CC.scopeSync();
        return mapId;
    }

    public static synchronized long respawnAt() {
        CC.scopeSync();
        return respawnAt;
    }

    static {
        mapId = 105;
        SKILLS = new int[][]{{0, 7, 850, 100}, {1, 7, 1300, 100}};
    }

    private static void scopeSync() {
        if (PlayerScope.changed("boss_cooler12")) {
            stage = 0;
            mapId = 0;
            respawnAt = 0L;
            initialized = false;
        }
    }

    public static synchronized void debugClearTime() {
        CC.scopeSync();
        if (!initialized) {
            initialized = true;
            CC.loadState();
        }
        respawnAt = 0L;
        CC.saveState();
    }

    public static synchronized int avoidForFrost(int n2) {
        CC.scopeSync();
        if (stage > 0 && n2 == mapId) {
            return 105 + (n2 - 105 + 1) % 6;
        }
        return n2;
    }

    public static synchronized boolean finishGold() {
        CC.scopeSync();
        if (stage == 3) {
            stage = 0;
            respawnAt = WorldBossNativeClock.nowMillis() + 600000L;
            CC.saveState();
            return true;
        }
        return false;
    }
}

