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
import patch.CC;
import patch.CR;
import patch.DH23Access;
import patch.DT;
import patch.Notice;
import patch.PlayerScope;
import patch.Store;

public final class GC {
    public static final int GOLD_COOLER = -30010;
    private static final long RESPAWN_MS = 600000L;
    private static final String STATE_KEY = "gold_cooler_v1";
    private static final int MAGIC = 1195592753;
    private static int stage;
    private static int mapId;
    private static long respawnAt;
    private static boolean initialized;
    private static final int[][] SKILLS;

    private GC() {
    }

    public static int[][] skills() {
        return SKILLS;
    }

    public static boolean isGold(int n2) {
        return n2 == -30010;
    }

    private static boolean playerReady() {
        try {
            return r_0.a() != null && r_0.a().var_a_a_H_b != null;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int rawRandomMap() {
        return 105 + h_0.w(6);
    }

    private static int chooseMap() {
        int n2 = 0;
        int n3 = -1;
        try {
            n2 = CR.currentStage();
            n3 = CR.currentMap();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        int n4 = GC.rawRandomMap();
        if (n2 > 0) {
            for (int i = 0; i < 12 && n4 == n3; ++i) {
                n4 = GC.rawRandomMap();
            }
            if (n4 == n3) {
                n4 = 105 + (n4 - 105 + 1) % 6;
            }
        }
        return n4;
    }

    public static synchronized int avoidForFrost(int n2) {
        return CC.avoidForFrost(n2);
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
            Notice.boss(new StringBuilder().append("Cooler V\u00e0ng \u0111\u00e3 xu\u1ea5t hi\u1ec7n \u1edf map ").append(GC.mapName(mapId)).toString());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void saveState() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1195592753);
            dataOutputStream.writeInt(stage);
            dataOutputStream.writeInt(mapId);
            dataOutputStream.writeLong(respawnAt);
            dataOutputStream.flush();
            Store.write(PlayerScope.key("gold_cooler_v2"), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean loadState() {
        try {
            byte[] byArray = Store.read(PlayerScope.key("gold_cooler_v2"));
            if (byArray == null || byArray.length < 20) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1195592753) {
                return false;
            }
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            if (n2 < 0 || n2 > 1) {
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

    private static void start(boolean bl2) {
        stage = 1;
        mapId = GC.chooseMap();
        respawnAt = 0L;
        GC.saveState();
        if (bl2) {
            GC.announce();
        }
    }

    private static boolean overlapsFrost() {
        try {
            return stage == 1 && CR.currentStage() > 0 && CR.currentMap() == mapId;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized void tick() {
    }

    public static synchronized int allowed(int n2, int n3) {
        return -1;
    }

    public static synchronized boolean onDead(c_0 c_02) {
        if (c_02 != null && GC.isGold(DH23Access.z(c_02)) && CC.finishGold()) {
            GC.dropLoot(c_02);
            return true;
        }
        return false;
    }

    public static long adjustDamage(int n2, long l2, c_0 c_02) {
        if (!GC.isGold(n2) || c_02 == null) {
            return l2;
        }
        try {
            if (c_02 != DH23Access.player()) {
                return l2;
            }
        }
        catch (Throwable throwable) {
            return l2;
        }
        long l3 = DH23Access.maxHp(c_02);
        if (l3 <= 0L) {
            return l2;
        }
        long l4 = l3 / 20L;
        if (l4 < 0L) {
            l4 = 0L;
        }
        if (Long.MAX_VALUE - l2 < l4) {
            return Long.MAX_VALUE;
        }
        return l2 + l4;
    }

    public static synchronized int currentStage() {
        if (CC.currentStage() == 3) {
            return 1;
        }
        return 0;
    }

    public static synchronized int currentMap() {
        return CC.currentMap();
    }

    public static synchronized long respawnAt() {
        return CC.respawnAt();
    }

    static {
        mapId = 105;
        SKILLS = new int[][]{{0, 7, 850, 100}, {1, 7, 1300, 100}, {2, 7, 850, 100}, {3, 7, 1300, 100}, {4, 7, 850, 100}, {5, 7, 1300, 100}, {6, 7, 25000, 100}};
    }

    private static void dropLoot(c_0 c_02) {
        try {
            m m2 = new m();
            m2.cp = DH23Access.x(c_02);
            m2.cq = DH23Access.ypos(c_02);
            m2.cI = 1;
            int n2 = h_0.w(100);
            int n3 = n2 < 50 ? 5 : (n2 < 90 ? 7 : 10);
            int n4 = h_0.tm$drop5(m2, 1070, n3, -1, 0);
            if (n4 >= 0) {
                DT.autoAttract(n4);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void scopeSync() {
        if (PlayerScope.changed("boss_gold_cooler")) {
            stage = 0;
            mapId = 0;
            respawnAt = 0L;
            initialized = false;
        }
    }

    public static synchronized void debugClearTime() {
        CC.debugClearTime();
    }
}

