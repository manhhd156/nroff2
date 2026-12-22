/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.C;
import a.O;
import a.aU;
import a.ai_0;
import a.c_0;
import a.k_0;
import a.u_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.ClanFlags;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.ServerGameClock;

public final class KKRClan {
    private static final int MAGIC = 1262701618;
    private static boolean loaded;
    private static String loadedKey;
    private static boolean exists;
    private static String name;
    private static String slogan;
    private static int flag;
    private static int createdAt;
    private static long lastNativeSync;

    private KKRClan() {
    }

    private static String key() {
        return PlayerScope.key("kkr_clan_v2");
    }

    private static Object player() {
        return KKRBridge.player();
    }

    private static void msg(String string) {
        KKRBridge.msg(string);
    }

    private static void reset() {
        exists = false;
        name = "";
        slogan = "";
        flag = 0;
        createdAt = 0;
        lastNativeSync = 0L;
    }

    private static void scopeSync() {
        String string = KKRClan.key();
        if (!loaded || !string.equals(loadedKey) || PlayerScope.changed("kkr_clan_runtime")) {
            loadedKey = string;
            KKRClan.loadNoSync();
        }
        KKRClan.syncNative();
    }

    private static void scopeSyncNoRecurse() {
        String string = KKRClan.key();
        if (!loaded || !string.equals(loadedKey)) {
            loadedKey = string;
            KKRClan.loadNoSync();
        }
    }

    private static void load() {
        KKRClan.loadNoSync();
        KKRClan.syncNative();
    }

    private static void loadNoSync() {
        loaded = true;
        KKRClan.reset();
        try {
            byte[] byArray = KKRBridge.rmsRead(KKRClan.key());
            if (byArray == null || byArray.length < 5) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1262701618) {
                return;
            }
            exists = dataInputStream.readBoolean();
            if (!exists) {
                return;
            }
            name = dataInputStream.readUTF();
            slogan = dataInputStream.readUTF();
            flag = dataInputStream.readInt();
            createdAt = dataInputStream.readInt();
        }
        catch (Throwable throwable) {
            KKRClan.reset();
        }
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1262701618);
            dataOutputStream.writeBoolean(exists);
            if (exists) {
                dataOutputStream.writeUTF(name == null ? "" : name);
                dataOutputStream.writeUTF(slogan == null ? "" : slogan);
                dataOutputStream.writeInt(flag);
                dataOutputStream.writeInt(createdAt);
            }
            dataOutputStream.flush();
            KKRBridge.rmsWrite(KKRClan.key(), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        KKRClan.syncNative();
    }

    public static boolean hasClan() {
        KKRClan.scopeSync();
        return exists;
    }

    private static String cleanName(String string) {
        if (string == null) {
            return "";
        }
        return string.replace('\n', ' ').replace('\r', ' ').trim();
    }

    private static int goldCost(int n2) {
        if (n2 >= 0 && n2 <= 8) {
            return 10000;
        }
        if (n2 >= 9 && n2 <= 18) {
            return 50000;
        }
        if (n2 >= 23 && n2 <= 27) {
            return 100000;
        }
        if (n2 == 37 || n2 == 38 || n2 == 69 || n2 == 70 || n2 == 71 || n2 == 77 || n2 == 78 || n2 == 79) {
            return 1000000000;
        }
        return -1;
    }

    private static int gemCost(int n2) {
        if (n2 >= 32 && n2 <= 36) {
            return 50;
        }
        if (n2 == 19) {
            return 200;
        }
        if (n2 == 22) {
            return 300;
        }
        if (n2 == 21) {
            return 400;
        }
        if (n2 == 20) {
            return 500;
        }
        if (n2 == 29) {
            return 600;
        }
        return -1;
    }

    private static boolean validFlag(int n2) {
        return KKRClan.goldCost(n2) > 0 || KKRClan.gemCost(n2) > 0;
    }

    private static boolean payFlag(int n2) {
        Object object = KKRClan.player();
        if (object == null) {
            return false;
        }
        int n3 = KKRClan.goldCost(n2);
        int n4 = KKRClan.gemCost(n2);
        if (n3 > 0 && KKRBridge.playerGold(object) < (long)n3) {
            KKRClan.msg("B\u1ea1n kh\u00f4ng \u0111\u1ee7 v\u00e0ng, c\u00f2n thi\u1ebfu " + u_0.c((long)n3 - KKRBridge.playerGold(object)) + " v\u00e0ng");
            return false;
        }
        if (n4 > 0 && KKRBridge.playerGem(object) < n4) {
            KKRClan.msg("B\u1ea1n kh\u00f4ng \u0111\u1ee7 ng\u1ecdc, c\u00f2n thi\u1ebfu " + (n4 - KKRBridge.playerGem(object)) + " ng\u1ecdc");
            return false;
        }
        if (n3 > 0) {
            KKRBridge.setPlayerGold(object, KKRBridge.playerGold(object) - (long)n3);
        }
        if (n4 > 0) {
            KKRBridge.setPlayerGem(object, KKRBridge.playerGem(object) - n4);
        }
        return true;
    }

    private static void create(int n2, String string) {
        KKRClan.scopeSyncNoRecurse();
        if (exists) {
            KKRClan.msg("B\u1ea1n \u0111\u00e3 c\u00f3 bang h\u1ed9i.");
            KKRClan.syncNative();
            KKRClan.refreshNativeClanScreen();
            return;
        }
        if ((string = KKRClan.cleanName(string)).length() == 0) {
            KKRClan.msg("T\u00ean bang h\u1ed9i kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng.");
            return;
        }
        if (string.length() > 30) {
            KKRClan.msg("T\u00ean bang h\u1ed9i kh\u00f4ng \u0111\u01b0\u1ee3c qu\u00e1 30 k\u00fd t\u1ef1");
            return;
        }
        if (!KKRClan.validFlag(n2)) {
            KKRClan.msg("C\u1edd bang h\u1ed9i kh\u00f4ng h\u1ee3p l\u1ec7.");
            return;
        }
        if (!KKRClan.payFlag(n2)) {
            return;
        }
        exists = true;
        name = string;
        slogan = "";
        flag = n2;
        long l2 = ServerGameClock.nowMillis() / 1000L;
        createdAt = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
        KKRClan.save();
        try {
            KKRBridge.savePlayer();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        KKRClan.refreshNativeClanScreen();
        KKRClan.msg("Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 t\u1ea1o bang th\u00e0nh c\u00f4ng.");
    }

    private static void update(int n2, String string) {
        KKRClan.scopeSyncNoRecurse();
        if (!exists) {
            return;
        }
        if (string == null) {
            string = "";
        }
        if (string.length() > 0) {
            if (string.length() > 250) {
                string = string.substring(0, 250);
            }
            slogan = string;
        } else {
            if (n2 == flag) {
                return;
            }
            if (!KKRClan.validFlag(n2)) {
                KKRClan.msg("C\u1edd bang h\u1ed9i kh\u00f4ng h\u1ee3p l\u1ec7.");
                return;
            }
            if (!KKRClan.payFlag(n2)) {
                return;
            }
            flag = n2;
        }
        KKRClan.save();
        try {
            KKRBridge.savePlayer();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        KKRClan.refreshNativeClanScreen();
    }

    public static boolean handleAction(int n2, byte[] byArray) {
        KKRClan.scopeSync();
        if (n2 != -46) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n3 = dataInputStream.readUnsignedByte();
            if (n3 == 1 || n3 == 3) {
                try {
                    ClanFlags.ensure();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                KKRClan.syncNative();
                KKRClan.refreshNativeClanScreen();
                return true;
            }
            if (n3 == 2) {
                KKRClan.create(dataInputStream.readUnsignedShort(), dataInputStream.readUTF());
                return true;
            }
            if (n3 == 4) {
                KKRClan.update(dataInputStream.readUnsignedShort(), dataInputStream.readUTF());
                return true;
            }
        }
        catch (Throwable throwable) {
            return true;
        }
        return false;
    }

    private static C member(int n2, int n3, int n4, int n5, String string, byte by2, long l2, int n6) {
        return KKRBridge.makeMember(n2, n3, n4, n5, string, by2, l2, n6);
    }

    public static void syncNative() {
        Object object;
        c_0 c_02;
        KKRClan.scopeSyncNoRecurse();
        try {
            c_02 = KKRBridge.playerChar();
        }
        catch (Throwable throwable) {
            return;
        }
        if (c_02 == null) {
            return;
        }
        if (!exists) {
            try {
                KKRBridge.clearClan(c_02);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                KKRBridge.setClanList(new O("offline clan members"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            lastNativeSync = ServerGameClock.nowMillis();
            return;
        }
        try {
            ClanFlags.ensure();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            object = new k_0();
            ((k_0)object).fy = 1;
            ((k_0)object).B = name == null ? "" : name;
            ((k_0)object).C = slogan == null ? "" : slogan;
            ((k_0)object).fz = flag;
            ((k_0)object).fA = createdAt;
            ((k_0)object).D = u_0.c(KKRBridge.charPower(c_02));
            ((k_0)object).E = KKRBridge.charName(c_02);
            ((k_0)object).fB = 1;
            ((k_0)object).fC = 11;
            ((k_0)object).fE = 0;
            ((k_0)object).fD = 1;
            KKRBridge.setClan(c_02, (k_0)object, flag);
        }
        catch (Throwable throwable) {
            return;
        }
        try {
            object = new O("offline clan members");
            ((O)object).b(KKRClan.member(KKRBridge.charId(c_02), KKRBridge.charHead(c_02), KKRBridge.charBody(c_02), KKRBridge.charLeg(c_02), KKRBridge.charName(c_02), (byte)0, KKRBridge.charPower(c_02), createdAt));
            KKRBridge.setClanList((O)object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        lastNativeSync = ServerGameClock.nowMillis();
    }

    private static void refreshNativeClanScreen() {
        try {
            Field[] fieldArray = ai_0.class.getFields();
            Object object = null;
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"a".equals(field.getName()) || !"a.aa".equals(field.getType().getName())) continue;
                object = field.get(null);
                break;
            }
            if (object != null) {
                Method method = object.getClass().getMethod("bz", new Class[0]);
                method.invoke(object, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            aU.dE();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void tick() {
        KKRClan.scopeSync();
    }

    static {
        loadedKey = "";
        name = "";
        slogan = "";
    }
}

