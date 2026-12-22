/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.aa;
import a.ba;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import patch.DH23Access;
import patch.EgoIntroView;

public final class EgoCerealGate {
    private EgoCerealGate() {
    }

    public static boolean onPacket(byte[] byArray) {
        try {
            if (byArray == null || byArray.length < 3) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = dataInputStream.readUnsignedShort();
            int n3 = dataInputStream.readUnsignedByte();
            if (n2 != 55 || ba.pU != 154 || n3 != 2) {
                return false;
            }
            boolean bl2 = aa.d(212, EgoIntroView.entryX(), 504);
            if (!bl2) {
                DH23Access.message("Kh\u00f4ng th\u1ec3 \u0111\u1ebfn H\u00e0nh tinh Cereal l\u00fac n\u00e0y.");
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}

