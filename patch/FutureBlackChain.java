/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.BGAccess;
import patch.BGState;
import patch.BlackRoseIntroSupport;
import patch.DH23Access;
import patch.FutureBlackChainV918;
import patch.RabbitWorldBossHub;
import patch.ServerGameClock;
import patch.Store;

public final class FutureBlackChain {
    public static final int ROSE = -30111;
    public static final int ZAMASU = -30112;
    public static final int BLACK = -30113;
    public static final int OLD_SUPER_BLACK = -30102;
    public static final int MAP = 210;
    private static final int MAGIC = 1178747697;
    private static final int WAIT = 0;
    private static final int PAIR = 1;
    private static final int BLACK_ACTIVE = 2;
    private static final int ROSE_ACTIVE = 3;
    private static int stage;
    private static boolean pending;
    private static boolean initialized;
    private static String activeKey;
    private static long lastTauntAt;
    private static int tauntIndex;
    private static final String[] TAUNTS;

    private FutureBlackChain() {
    }

    private static String key() {
        try {
            return BGState.key() + "_future_black_chain_v1";
        }
        catch (Throwable throwable) {
            return "future_black_chain_v1_none";
        }
    }

    private static void ensureScope() {
        String string = FutureBlackChain.key();
        if (activeKey == null || !activeKey.equals(string)) {
            activeKey = string;
            initialized = false;
            stage = 0;
            pending = false;
            lastTauntAt = 0L;
            tauntIndex = 0;
        }
    }

    private static void ensureLoaded() {
        FutureBlackChain.ensureScope();
        if (initialized) {
            return;
        }
        initialized = true;
        if (!FutureBlackChain.load()) {
            stage = 0;
            pending = false;
        }
    }

    private static boolean load() {
        try {
            byte[] byArray = Store.read(activeKey);
            if (byArray == null || byArray.length < 9) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1178747697) {
                return false;
            }
            int n2 = dataInputStream.readInt();
            boolean bl2 = dataInputStream.readBoolean();
            if (n2 < 0 || n2 > 3) {
                return false;
            }
            stage = n2;
            pending = bl2;
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1178747697);
            dataOutputStream.writeInt(stage);
            dataOutputStream.writeBoolean(pending);
            dataOutputStream.flush();
            Store.write(activeKey, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void announce(String string) {
        try {
            BGAccess.announce(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int id(c_0 c_02) {
        try {
            return DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static c_0 find(int n2) {
        try {
            if (am.U == null) {
                return null;
            }
            for (int i = 0; i < am.U.size(); ++i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || FutureBlackChain.id(c_02 = (c_0)e2) != n2) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void triggerFromOldSuper() {
        FutureBlackChain.ensureLoaded();
        if (stage == 0) {
            stage = 1;
            pending = false;
            lastTauntAt = 0L;
            tauntIndex = 0;
            FutureBlackChain.save();
            FutureBlackChain.announce("Zamasu v\u00e0 Black Goku \u0111\u00e3 xu\u1ea5t hi\u1ec7n \u1edf \u0110\u1ea1i l\u1ed9 Zamasu");
        } else {
            pending = true;
            FutureBlackChain.save();
        }
    }

    public static synchronized boolean onDeadOrRabbit(c_0 c_02) {
        FutureBlackChainV918.onBossDead(c_02);
        FutureBlackChain.ensureLoaded();
        int n2 = FutureBlackChain.id(c_02);
        if (n2 == -30102) {
            FutureBlackChain.triggerFromOldSuper();
            try {
                return RabbitWorldBossHub.onDead(c_02);
            }
            catch (Throwable throwable) {
                return false;
            }
        }
        if (n2 == -30112) {
            if (stage == 1) {
                stage = 2;
                lastTauntAt = 0L;
                FutureBlackChain.save();
                FutureBlackChain.announce("Zamasu \u0111\u00e3 b\u1ecb ti\u00eau di\u1ec7t. Black Goku b\u1eaft \u0111\u1ea7u chi\u1ebfn \u0111\u1ea5u!");
                try {
                    c_0 c_03 = FutureBlackChain.find(-30113);
                    if (c_03 != null) {
                        c_03.a("Cu\u1ed1i c\u00f9ng c\u0169ng \u0111\u1ebfn l\u01b0\u1ee3t ta.");
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            return true;
        }
        if (n2 == -30113) {
            if (stage == 2) {
                stage = 3;
                FutureBlackChain.save();
                FutureBlackChain.announce("Black Goku \u0111\u00e3 b\u1ecb ti\u00eau di\u1ec7t. Black Goku Rose \u0111\u00e3 xu\u1ea5t hi\u1ec7n \u1edf \u0110\u1ea1i l\u1ed9 Zamasu");
            }
            return true;
        }
        if (n2 == -30111) {
            if (stage == 3) {
                if (pending) {
                    stage = 1;
                    pending = false;
                    lastTauntAt = 0L;
                    tauntIndex = 0;
                    FutureBlackChain.announce("Black Goku Rose \u0111\u00e3 b\u1ecb ti\u00eau di\u1ec7t. M\u1ed9t chu\u1ed7i Zamasu - Black Goku m\u1edbi \u0111\u00e3 \u0111\u01b0\u1ee3c m\u1edf.");
                } else {
                    stage = 0;
                    FutureBlackChain.announce("Black Goku Rose \u0111\u00e3 b\u1ecb ti\u00eau di\u1ec7t. Chu\u1ed7i m\u1edbi \u0111\u00e3 kh\u00f3a cho \u0111\u1ebfn khi Super Black Goku b\u1ecb h\u1ea1 l\u1ea7n n\u1eefa.");
                }
                FutureBlackChain.save();
            }
            return true;
        }
        try {
            return RabbitWorldBossHub.onDead(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized boolean allowedResult(boolean bl2, int n2, int n3) {
        FutureBlackChain.ensureLoaded();
        if (n2 == -30112) {
            return n3 == 210 && stage == 1;
        }
        if (n2 == -30113) {
            return n3 == 210 && (stage == 1 || stage == 2);
        }
        if (n2 == -30111) {
            return n3 == 210 && stage == 3;
        }
        return bl2;
    }

    public static synchronized boolean nativeEligible(boolean bl2, c_0 c_02) {
        return FutureBlackChainV918.nativeEligible(bl2, c_02);
    }

    public static synchronized void tick() {
        FutureBlackChain.ensureLoaded();
        if (stage != 1 && stage != 2) {
            return;
        }
        c_0 c_02 = FutureBlackChain.find(-30113);
        if (c_02 == null) {
            return;
        }
        if (stage == 1) {
            try {
                c_0 c_03 = FutureBlackChain.find(-30112);
                if (c_03 != null) {
                    FutureBlackChainV918.ignoreSetX(c_03, 820);
                    FutureBlackChainV918.ignoreSetDir(c_03, 1);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                FutureBlackChainV918.ignoreSetX(c_02, 900);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                FutureBlackChainV918.ignoreSetDir(c_02, -1);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            long l2 = ServerGameClock.nowMillis();
            if (lastTauntAt == 0L || l2 - lastTauntAt >= 7000L) {
                lastTauntAt = l2;
                try {
                    c_02.a(TAUNTS[tauntIndex % TAUNTS.length]);
                    ++tauntIndex;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
    }

    public static long adjustDamage(long l2, int n2) {
        if (n2 == -30112 || n2 == -30113) {
            return 400000L + (long)BGAccess.random(1001) * 200L;
        }
        return l2;
    }

    public static long roseDamage() {
        return FutureBlackChainV918.roseDamage();
    }

    public static synchronized boolean blockIncomingDamage(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        FutureBlackChain.ensureLoaded();
        int n2 = FutureBlackChain.id(c_02);
        if (n2 == -30113) {
            return stage != 2;
        }
        if (n2 == -30112) {
            return stage != 1;
        }
        if (n2 == -30111) {
            return stage != 3;
        }
        return false;
    }

    public static boolean blockOrIntro(c_0 c_02) {
        if (FutureBlackChain.blockIncomingDamage(c_02)) {
            return true;
        }
        try {
            return BlackRoseIntroSupport.isActive(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized boolean dormantBlack(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        FutureBlackChain.ensureLoaded();
        return FutureBlackChain.id(c_02) == -30113 && stage == 1;
    }

    public static synchronized int currentStage() {
        FutureBlackChain.ensureLoaded();
        return stage;
    }

    public static synchronized String statusLine() {
        FutureBlackChain.ensureLoaded();
        if (stage == 1) {
            return "\nZamasu + Black Goku - \u0110\u1ea1i l\u1ed9 Zamasu";
        }
        if (stage == 2) {
            return "\nBlack Goku - \u0110\u1ea1i l\u1ed9 Zamasu";
        }
        if (stage == 3) {
            return "\nBlack Goku Rose - \u0110\u1ea1i l\u1ed9 Zamasu";
        }
        return "\nZamasu -> Black Goku -> Rose - kh\u00f3a, ch\u1edd Super Black Goku b\u1ecb h\u1ea1";
    }

    public static int headPartForStatus(int n2, String string) {
        try {
            if (string != null && string.startsWith("Zamasu")) {
                return 903;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n2;
    }

    static {
        TAUNTS = new String[]{"C\u00e1c ng\u01b0\u01a1i ch\u1ec9 c\u00f3 v\u1eady th\u00f4i sao?", "Zamasu, c\u1ee9 \u0111\u1ec3 ch\u00fang v\u00f9ng v\u1eaby th\u00eam m\u1ed9t ch\u00fat.", "\u0110\u1eebng v\u1ed9i. Khi \u0111\u1ebfn l\u01b0\u1ee3t ta, c\u00e1c ng\u01b0\u01a1i s\u1ebd hi\u1ec3u tuy\u1ec7t v\u1ecdng.", "M\u1ed9t th\u1ebf gi\u1edbi c\u1ee7a lo\u00e0i ng\u01b0\u1eddi th\u1eadt qu\u00e1 y\u1ebfu \u1edbt."};
    }
}

