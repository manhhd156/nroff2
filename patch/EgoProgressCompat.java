/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;

public final class EgoProgressCompat {
    private EgoProgressCompat() {
    }

    public static boolean validProgress(byte[] byArray) {
        if (byArray == null || byArray.length < 6) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1129270352 || dataInputStream.readUnsignedByte() != 1) {
                return false;
            }
            int n2 = dataInputStream.readUnsignedByte();
            return n2 >= 21 && n2 <= 25 && byArray.length == 6 + 2 * n2;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static int readUnsignedShortOrZero(DataInputStream dataInputStream) throws IOException {
        return dataInputStream != null && dataInputStream.available() >= 2 ? dataInputStream.readUnsignedShort() : 0;
    }
}

