/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.PlayerScope;
import patch.Store;

public final class BrolyKiEnergy214 {
    private static final int MAX_KI = 700;
    private static final int INITIAL_KI = 100;
    private static int ki = 100;
    private static String owner;
    private static String key;

    private BrolyKiEnergy214() {
    }

    private static void load() {
        String string;
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string = "none";
        }
        if (string == null) {
            string = "none";
        }
        if (string.equals(owner)) {
            return;
        }
        owner = string;
        key = "brlyki_" + Integer.toHexString(string.hashCode());
        ki = 100;
        try {
            int n2;
            byte[] byArray = Store.read(key);
            if (byArray != null && byArray.length == 8 && byArray[0] == 66 && byArray[1] == 75 && byArray[2] == 73 && byArray[3] == 49 && (n2 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF) >= 0 && n2 <= 700) {
                ki = n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void save() {
        if (key == null) {
            return;
        }
        try {
            Store.write(key, new byte[]{66, 75, 73, 49, (byte)(ki >>> 24), (byte)(ki >>> 16), (byte)(ki >>> 8), (byte)ki});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized int currentKi() {
        BrolyKiEnergy214.load();
        return ki;
    }

    public static int maximumKi() {
        return 700;
    }

    public static synchronized boolean spend(int n2) {
        BrolyKiEnergy214.load();
        if (n2 < 0 || n2 > ki) {
            return false;
        }
        if (n2 > 0) {
            ki -= n2;
            BrolyKiEnergy214.save();
        }
        return true;
    }

    public static synchronized void gain(int n2) {
        BrolyKiEnergy214.load();
        if (n2 <= 0) {
            return;
        }
        ki += Math.min(n2, 700 - ki);
        BrolyKiEnergy214.save();
    }

    public static synchronized void onBossDefeated() {
        BrolyKiEnergy214.load();
        ki = 100;
        BrolyKiEnergy214.save();
    }
}

