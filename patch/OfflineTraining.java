/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.DH23Access;
import patch.KarinLadder;
import patch.OfflineTrainingNativeClock;
import patch.PlayerScope;
import patch.Store;
import patch.TrainingBridge;

public final class OfflineTraining {
    private static final String SCOPE = "karin_training_scope_v1";
    private static final String KEY = "karin_train1";
    private static final int VERSION = 1;
    private static boolean loaded;
    private static boolean stateLoaded;
    private static long stateSeenAt;
    private static int stableMap;
    private static long stableMapSince;
    private static long savedAt;
    private static int savedMap;
    private static boolean registered;
    private static int registeredMap;
    private static boolean online;
    private static int onlineMap;
    private static int onlineRate;
    private static long nextOnline;
    private static String pendingMessage;
    private static long pendingMessageAt;

    private OfflineTraining() {
    }

    public static boolean isTrainingMap(int n2) {
        return n2 >= 45 && n2 <= 50 && n2 != 47;
    }

    private static int rateForLevel() {
        int n2 = 0;
        try {
            n2 = KarinLadder.level();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n2 <= 0) {
            return 20;
        }
        if (n2 == 1) {
            return 40;
        }
        if (n2 == 2) {
            return 80;
        }
        if (n2 == 3) {
            return 160;
        }
        if (n2 == 4) {
            return 320;
        }
        if (n2 == 5) {
            return 640;
        }
        return 1280;
    }

    private static void clearRuntime() {
        online = false;
        onlineMap = -1;
        onlineRate = 0;
        nextOnline = 0L;
        stableMap = -9999;
        stableMapSince = 0L;
        pendingMessage = null;
        pendingMessageAt = 0L;
    }

    private static void loadState() {
        savedAt = 0L;
        savedMap = -1;
        registered = false;
        registeredMap = -1;
        try {
            byte[] byArray = Store.read(PlayerScope.key(KEY));
            if (byArray == null || byArray.length == 0) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readUnsignedByte() != 1) {
                return;
            }
            savedAt = dataInputStream.readLong();
            savedMap = dataInputStream.readInt();
            registered = dataInputStream.readBoolean();
            registeredMap = dataInputStream.readInt();
        }
        catch (Throwable throwable) {
            savedAt = 0L;
            savedMap = -1;
            registered = false;
            registeredMap = -1;
        }
    }

    private static void saveState() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeLong(savedAt);
            dataOutputStream.writeInt(savedMap);
            dataOutputStream.writeBoolean(registered);
            dataOutputStream.writeInt(registeredMap);
            dataOutputStream.flush();
            Store.write(PlayerScope.key(KEY), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void nativeSavePoint() {
        try {
            boolean bl2 = false;
            try {
                bl2 = PlayerScope.changed(SCOPE);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (bl2) {
                loaded = false;
                stateLoaded = false;
                stateSeenAt = 0L;
                OfflineTraining.clearRuntime();
                return;
            }
            if (!loaded || !stateLoaded) {
                return;
            }
            Object object = TrainingBridge.player();
            if (object == null) {
                return;
            }
            String string = TrainingBridge.name(object);
            if (string == null || string.length() == 0) {
                return;
            }
            savedAt = OfflineTrainingNativeClock.nowMillis();
            savedMap = TrainingBridge.map();
            OfflineTraining.saveState();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long award(Object object, long l2, boolean bl2) {
        if (object == null || l2 <= 0L) {
            return 0L;
        }
        try {
            long l3 = TrainingBridge.add(object, l2, l2);
            if (l3 > 0L) {
                TrainingBridge.sync(object, bl2);
                if (!bl2) {
                    TrainingBridge.showGain(l3);
                }
            }
            return l3;
        }
        catch (Throwable throwable) {
            return -1L;
        }
    }

    private static void queueMessage(String string, long l2) {
        if (string == null || string.length() == 0) {
            return;
        }
        pendingMessage = string;
        pendingMessageAt = l2 + 1200L;
    }

    private static boolean processOffline(Object object, long l2) {
        int n2;
        if (savedAt <= 0L || savedAt > l2) {
            return true;
        }
        long l3 = l2 - savedAt;
        long l4 = l3 / 1000L;
        if (l4 <= 60L) {
            return true;
        }
        if (l4 > 86400L) {
            l4 = 86400L;
        }
        boolean bl2 = false;
        boolean bl3 = OfflineTraining.isTrainingMap(savedMap);
        if (!bl3 && registered && OfflineTraining.isTrainingMap(registeredMap) && l4 > 1800L) {
            n2 = TrainingBridge.gems(object);
            if (n2 > 1) {
                TrainingBridge.setGems(object, n2 - 1);
                bl2 = true;
                bl3 = true;
            } else {
                registered = false;
                registeredMap = -1;
                OfflineTraining.queueMessage("B\u1ea1n kh\u00f4ng \u0111\u1ee7 ng\u1ecdc, \u0111\u0103ng k\u00fd luy\u1ec7n t\u1eadp t\u1ef1 \u0111\u1ed9ng \u0111\u00e3 b\u1ecb h\u1ee7y", l2);
            }
        }
        if (!bl3) {
            return true;
        }
        n2 = OfflineTraining.rateForLevel();
        long l5 = (long)n2 * l4 / 60L;
        if (l5 <= 0L) {
            return true;
        }
        long l6 = OfflineTraining.award(object, l5, true);
        if (l6 < 0L) {
            if (bl2) {
                int n3 = TrainingBridge.gems(object);
                TrainingBridge.setGems(object, n3 + 1);
            }
            return false;
        }
        if (l6 > 0L) {
            StringBuffer stringBuffer = new StringBuffer("B\u1ea1n t\u0103ng \u0111\u01b0\u1ee3c ");
            stringBuffer.append(l6).append(" s\u1ee9c m\u1ea1nh v\u00e0 ").append(l6).append(" ti\u1ec1m n\u0103ng trong ");
            stringBuffer.append(l4 / 60L).append(" ph\u00fat t\u1eadp luy\u1ec7n Offline");
            if (bl2) {
                stringBuffer.append(", -1 ng\u1ecdc");
            }
            OfflineTraining.queueMessage(stringBuffer.toString(), l2);
        } else {
            StringBuffer stringBuffer = new StringBuffer("\u0110\u00e3 t\u00ednh ");
            stringBuffer.append(l4 / 60L).append(" ph\u00fat t\u1eadp luy\u1ec7n Offline nh\u01b0ng kh\u00f4ng th\u1ec3 t\u0103ng th\u00eam TNSM do gi\u1edbi h\u1ea1n hi\u1ec7n t\u1ea1i");
            if (bl2) {
                stringBuffer.append(", -1 ng\u1ecdc");
            }
            OfflineTraining.queueMessage(stringBuffer.toString(), l2);
            TrainingBridge.sync(object, true);
        }
        return true;
    }

    private static boolean ensureLoaded() {
        int n2;
        Object object = TrainingBridge.player();
        if (object == null) {
            return false;
        }
        String string = TrainingBridge.name(object);
        if (string == null || string.length() == 0) {
            return false;
        }
        boolean bl2 = false;
        try {
            bl2 = PlayerScope.changed(SCOPE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (bl2) {
            loaded = false;
            stateLoaded = false;
            stateSeenAt = 0L;
            OfflineTraining.clearRuntime();
        }
        long l2 = OfflineTrainingNativeClock.nowMillis();
        if (!stateLoaded) {
            OfflineTraining.clearRuntime();
            OfflineTraining.loadState();
            stateLoaded = true;
            stateSeenAt = l2;
        }
        if ((n2 = TrainingBridge.map()) != stableMap) {
            stableMap = n2;
            stableMapSince = l2;
        }
        if (!TrainingBridge.ready()) {
            return false;
        }
        if (l2 - stateSeenAt < 1000L) {
            return false;
        }
        if (l2 - stableMapSince < 500L) {
            return false;
        }
        if (!loaded) {
            if (!OfflineTraining.processOffline(object, l2)) {
                return false;
            }
            savedAt = l2;
            savedMap = n2;
            OfflineTraining.saveState();
            loaded = true;
        }
        return true;
    }

    public static void tick() {
        try {
            if (!OfflineTraining.ensureLoaded()) {
                return;
            }
            long l2 = OfflineTrainingNativeClock.nowMillis();
            int n2 = TrainingBridge.map();
            Object object = TrainingBridge.player();
            if (object == null) {
                return;
            }
            if (pendingMessage != null && l2 >= pendingMessageAt && TrainingBridge.ready()) {
                DH23Access.message(pendingMessage);
                pendingMessage = null;
                pendingMessageAt = 0L;
            }
            if (online) {
                if (n2 != onlineMap || !OfflineTraining.isTrainingMap(n2)) {
                    online = false;
                    onlineMap = -1;
                    onlineRate = 0;
                    nextOnline = 0L;
                } else if (l2 >= nextOnline) {
                    long l3 = onlineRate / 6;
                    if (l3 < 1L) {
                        l3 = 1L;
                    }
                    OfflineTraining.award(object, l3, false);
                    nextOnline = l2 + 10000L;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean registerAvailable(int n2, int n3, int n4) {
        if (n2 == 43 && n3 == 50 && n4 >= 6) {
            return true;
        }
        if (n2 == 18 && n3 == 46) {
            return true;
        }
        if (n2 == 19 && n3 == 45 && n4 >= 2) {
            return true;
        }
        return n2 == 20 && n3 == 48 && n4 >= 4;
    }

    private static int trainingRateForChoice(int n2, int n3, int n4, int n5, boolean bl2) {
        if (n2 == 43 && n3 == 50 && n5 >= 6 && n4 == 1) {
            return 1280;
        }
        if (n2 == 18 && n3 == 46) {
            if (bl2 && n4 == 2) {
                return 20;
            }
            if (!bl2 && n5 == 0 && n4 == 1) {
                return 40;
            }
            if (!bl2 && n5 == 1 && n4 == 1) {
                return 20;
            }
            if (!bl2 && n5 >= 2 && n4 == 1) {
                return 40;
            }
            if (!bl2 && n5 >= 2 && n4 == 2) {
                return 20;
            }
        }
        if (n2 == 19 && n3 == 45) {
            if (n5 == 2 && n4 == 1) {
                return 80;
            }
            if (n5 == 3 && n4 == 1) {
                return 160;
            }
            if (n5 >= 4 && n4 == 1) {
                return 80;
            }
            if (n5 >= 4 && n4 == 2) {
                return 160;
            }
        }
        if (n2 == 20 && n3 == 48) {
            if (n5 == 4 && n4 == 1) {
                return 320;
            }
            if (n5 == 5 && n4 == 1) {
                return 640;
            }
            if (n5 >= 6 && n4 == 1) {
                return 320;
            }
            if (n5 >= 6 && n4 == 2) {
                return 640;
            }
        }
        return 0;
    }

    public static boolean handleNpcSelect(int n2, int n3, int n4) {
        try {
            if (!OfflineTraining.ensureLoaded()) {
                return false;
            }
            int n5 = KarinLadder.level();
            if (n4 == 0 && OfflineTraining.registerAvailable(n2, n3, n5)) {
                if (registered) {
                    registered = false;
                    registeredMap = -1;
                    DH23Access.message("\u0110\u00e3 h\u1ee7y \u0111\u0103ng k\u00fd t\u1eadp t\u1ef1 \u0111\u1ed9ng. Mu\u1ed1n t\u1eadp Offline h\u00e3y t\u1ef1 \u0111\u1ebfn khu luy\u1ec7n t\u1eadp tr\u01b0\u1edbc khi tho\u00e1t game.");
                } else {
                    registered = true;
                    registeredMap = n3;
                    DH23Access.message("\u0110\u00e3 \u0111\u0103ng k\u00fd t\u1eadp t\u1ef1 \u0111\u1ed9ng. Offline qu\u00e1 30 ph\u00fat s\u1ebd nh\u1eadn TNSM theo t\u1ed1c \u0111\u1ed9 " + OfflineTraining.rateForLevel() + "/ph\u00fat v\u00e0 t\u1ed1n 1 ng\u1ecdc m\u1ed7i l\u1ea7n.");
                }
                savedAt = OfflineTrainingNativeClock.nowMillis();
                savedMap = TrainingBridge.map();
                OfflineTraining.saveState();
                TrainingBridge.sync(TrainingBridge.player(), true);
                return true;
            }
            boolean bl2 = false;
            try {
                bl2 = KarinLadder.storyKarinActive();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            int n6 = OfflineTraining.trainingRateForChoice(n2, n3, n4, n5, bl2);
            if (n6 > 0) {
                online = true;
                onlineMap = n3;
                onlineRate = n6;
                nextOnline = OfflineTrainingNativeClock.nowMillis() + 10000L;
                DH23Access.message("B\u1eaft \u0111\u1ea7u luy\u1ec7n t\u1eadp: +" + n6 + " s\u1ee9c m\u1ea1nh v\u00e0 ti\u1ec1m n\u0103ng m\u1ed7i ph\u00fat. R\u1eddi map s\u1ebd d\u1eebng luy\u1ec7n online.");
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    static {
        stableMap = -9999;
        savedMap = -1;
        registeredMap = -1;
        onlineMap = -1;
    }
}

