/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.Store;

public final class BeastIntroPersistence {
    private BeastIntroPersistence() {
    }

    public static boolean read(String string) {
        if (string == null) {
            return false;
        }
        try {
            byte[] byArray = Store.read(string);
            return byArray != null && byArray.length == 5 && byArray[0] == 66 && byArray[1] == 69 && byArray[2] == 65 && byArray[3] == 83 && byArray[4] == 1;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void write(String string, boolean bl2) {
        if (string == null) {
            return;
        }
        try {
            Store.write(string, new byte[]{66, 69, 65, 83, (byte)(bl2 ? 1 : 0)});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

