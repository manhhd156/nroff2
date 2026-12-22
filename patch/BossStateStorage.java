/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.Store;

public final class BossStateStorage {
    private BossStateStorage() {
    }

    private static boolean isBossKey(String string) {
        return string != null && (string.startsWith("goku_mui_world_boss_v1") || string.startsWith("goku_mui_animation_v3") || string.startsWith("vego1_") || string.startsWith("gbwb1_") || string.startsWith("gohan_beast_world_boss_v1"));
    }

    private static int int32(byte[] byArray, int n2) {
        return (byArray[n2] & 0xFF) << 24 | (byArray[n2 + 1] & 0xFF) << 16 | (byArray[n2 + 2] & 0xFF) << 8 | byArray[n2 + 3] & 0xFF;
    }

    private static boolean valid(String string, byte[] byArray) {
        if (byArray == null || byArray.length < 30) {
            return false;
        }
        if (!BossStateStorage.isBossKey(string)) {
            return true;
        }
        int n2 = BossStateStorage.int32(byArray, 0);
        int n3 = BossStateStorage.int32(byArray, 4);
        if (string.startsWith("goku_mui_animation_v3")) {
            return n2 == 1297434931 && n3 == 3 && byArray.length >= 71;
        }
        if (string.startsWith("vego1_")) {
            return n2 == 1447380815 && n3 == 1 && byArray.length >= 53;
        }
        if (string.startsWith("goku_mui_world_boss_v1")) {
            return n2 == 1195526193 && (n3 == 1 || n3 == 2);
        }
        return n2 == 1195526193 && n3 == 1;
    }

    private static String backupKey(String string) {
        return string.length() <= 27 ? string + "_b" : "bs_" + Integer.toHexString(string.hashCode()) + "_b";
    }

    public static synchronized byte[] read(String string) {
        byte[] byArray = Store.read(string);
        if (!BossStateStorage.isBossKey(string)) {
            return byArray;
        }
        if (BossStateStorage.valid(string, byArray)) {
            return byArray;
        }
        byte[] byArray2 = Store.read(BossStateStorage.backupKey(string));
        if (BossStateStorage.valid(string, byArray2)) {
            Store.write(string, byArray2);
            return byArray2;
        }
        return byArray;
    }

    public static synchronized void write(String string, byte[] byArray) {
        Store.write(string, byArray);
        if (BossStateStorage.isBossKey(string) && BossStateStorage.valid(string, byArray)) {
            Store.write(BossStateStorage.backupKey(string), byArray);
        }
    }
}

