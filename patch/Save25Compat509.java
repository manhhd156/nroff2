/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.BrolyCollection397;
import patch.BrolyZCard505;
import patch.CollectionCardBonus;
import patch.CollectionSaveBridge;
import patch.CollectionScopeStore;
import patch.EgoProgressCompat;
import patch.GiftCodeClaimStore;
import patch.GokuMuiCardBonus;
import patch.PlayerScope;
import patch.VegetaEgoCollectionBonus;

public final class Save25Compat509 {
    private static final int MAGIC = 1129270352;
    private static final int COUNT = 25;
    private static final String[] SPECIAL_KEYS = new String[]{"ego_collection_equipped_v1", "goku_mui_collection_equipped_v1", "broly_dbs_collection_equipped_v1", "broly_z_collection_equipped_v1"};

    private Save25Compat509() {
    }

    private static int legacy25() {
        try {
            int n2;
            byte[] byArray = CollectionScopeStore.a("collection_progress_global_v1");
            if (!EgoProgressCompat.validProgress(byArray)) {
                return 0;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1129270352 || dataInputStream.readUnsignedByte() != 1) {
                return 0;
            }
            int n3 = dataInputStream.readUnsignedByte();
            if (n3 < 25) {
                return 0;
            }
            for (n2 = 0; n2 < 24; ++n2) {
                dataInputStream.readUnsignedShort();
            }
            n2 = dataInputStream.readUnsignedShort();
            return n2 < 0 ? 0 : (n2 > 300 ? 300 : n2);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static void preserveMissing25(byte[] byArray, int[] nArray) {
        try {
            if (byArray == null || nArray == null || nArray.length < 25 || !CollectionSaveBridge.validBlob(byArray)) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1129270352) {
                return;
            }
            dataInputStream.readUnsignedByte();
            if (dataInputStream.readUnsignedByte() < 25) {
                nArray[24] = Save25Compat509.legacy25();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static byte[] upgradeProgress(byte[] byArray) {
        try {
            if (!EgoProgressCompat.validProgress(byArray)) {
                return byArray;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readUnsignedByte();
            int n4 = dataInputStream.readUnsignedByte();
            if (n4 >= 25) {
                return byArray;
            }
            int[] nArray = new int[25];
            for (int i = 0; i < n4; ++i) {
                nArray[i] = dataInputStream.readUnsignedShort();
            }
            nArray[24] = Save25Compat509.legacy25();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(n2);
            dataOutputStream.writeByte(n3);
            dataOutputStream.writeByte(25);
            for (int i = 0; i < 25; ++i) {
                dataOutputStream.writeShort(nArray[i]);
            }
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable) {
            return byArray;
        }
    }

    public static byte[] expandEquipped(byte[] byArray) {
        byte[] byArray2 = new byte[25];
        if (byArray != null) {
            System.arraycopy(byArray, 0, byArray2, 0, Math.min(21, byArray.length));
        }
        try {
            byArray2[21] = (byte)(VegetaEgoCollectionBonus.equipped() ? 1 : 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            byArray2[22] = (byte)(GokuMuiCardBonus.equipped() ? 1 : 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            byArray2[23] = (byte)(BrolyCollection397.equipped() ? 1 : 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            byArray2[24] = (byte)(BrolyZCard505.equipped() ? 1 : 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return byArray2;
    }

    public static void restoreSpecialFromBlob(byte[] byArray) {
        if (byArray == null || !CollectionSaveBridge.validBlob(byArray)) {
            return;
        }
        try {
            int n2;
            int n3;
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1129270352 || dataInputStream.readUnsignedByte() != 2) {
                return;
            }
            int n4 = dataInputStream.readUnsignedByte();
            int[] nArray = new int[25];
            for (n3 = 0; n3 < n4; ++n3) {
                int n5 = dataInputStream.readUnsignedShort();
                if (n3 >= 25) continue;
                nArray[n3] = Math.min(n5, 300);
            }
            n3 = dataInputStream.readUnsignedByte();
            if (n3 < 25 || dataInputStream.available() < n3 + 1) {
                return;
            }
            int[] nArray2 = new int[25];
            for (n2 = 0; n2 < n3; ++n2) {
                int by2 = dataInputStream.readUnsignedByte();
                if (n2 >= 25) continue;
                nArray2[n2] = by2 != 0 ? 1 : 0;
            }
            for (n2 = 21; n2 < 25; ++n2) {
                byte by2 = (byte)(nArray[n2] >= 100 && nArray2[n2] != 0 ? 1 : 0);
                GiftCodeClaimStore.a(PlayerScope.key(SPECIAL_KEYS[n2 - 21]), new byte[]{by2});
            }
            try {
                CollectionCardBonus.refreshPlayerStats();
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

