/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.BossStateStorage;

public final class BeastSaveKeyBridge {
    private static final String PREFIX = "gohan_beast_world_boss_v1";

    private BeastSaveKeyBridge() {
    }

    private static String key(String string) {
        if (string != null && string.startsWith(PREFIX)) {
            return "gbwb1" + string.substring(PREFIX.length());
        }
        return string;
    }

    public static byte[] read(String string) {
        String string2 = BeastSaveKeyBridge.key(string);
        byte[] byArray = BossStateStorage.read(string2);
        if (byArray == null && !string2.equals(string) && (byArray = BossStateStorage.read(string)) != null) {
            BossStateStorage.write(string2, byArray);
        }
        return byArray;
    }

    public static void write(String string, byte[] byArray) {
        BossStateStorage.write(BeastSaveKeyBridge.key(string), byArray);
    }
}

