/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 */
package patch;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import javax.microedition.rms.RecordStore;
import patch.CollectionSaveBridge;
import patch.EgoProgressCompat;
import patch.Save25Compat509;

public final class CollectionSessionStore {
    private static final String STORE = "nro_col_session_v1";
    private static final int MAGIC = 1129532978;
    private static final int BLOB_MAGIC = 1129270352;
    private static final int CARDS = 21;
    private static boolean initialized;
    private static boolean active;
    private static byte[] progress;
    private static byte[] offline;
    private static byte[] last;

    private CollectionSessionStore() {
    }

    private static byte[] copy(byte[] byArray) {
        if (byArray == null) {
            return null;
        }
        byte[] byArray2 = new byte[byArray.length];
        System.arraycopy(byArray, 0, byArray2, 0, byArray.length);
        return byArray2;
    }

    private static byte[] readBytes(DataInputStream dataInputStream, int n2) throws IOException {
        int n3 = dataInputStream.readInt();
        if (n3 < 0 || n3 > n2) {
            throw new IOException("invalid collection snapshot");
        }
        byte[] byArray = new byte[n3];
        dataInputStream.readFully(byArray);
        return byArray;
    }

    private static void writeBytes(DataOutputStream dataOutputStream, byte[] byArray) throws IOException {
        dataOutputStream.writeInt(byArray.length);
        dataOutputStream.write(byArray);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)STORE, (boolean)false);
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(recordStore.getRecord(1)));
            if (dataInputStream.readInt() != 1129532978) {
                return;
            }
            byte[] byArray = CollectionSessionStore.readBytes(dataInputStream, 512);
            byte[] byArray2 = CollectionSessionStore.readBytes(dataInputStream, 512);
            byte[] byArray3 = CollectionSessionStore.readBytes(dataInputStream, 8);
            if (CollectionSessionStore.validProgress(byArray) && CollectionSessionStore.validOffline(byArray2) && byArray3.length == 1) {
                progress = Save25Compat509.upgradeProgress(byArray);
                offline = byArray2;
                last = byArray3;
                active = true;
            }
        }
        catch (Throwable throwable) {
        }
        finally {
            try {
                if (recordStore != null) {
                    recordStore.closeRecordStore();
                }
            }
            catch (Throwable throwable) {}
        }
    }

    private static boolean validProgress(byte[] byArray) {
        return EgoProgressCompat.validProgress(byArray);
    }

    private static boolean validOffline(byte[] byArray) {
        if (byArray == null || byArray.length != 170) {
            return false;
        }
        return (byArray[0] & 0xFF) == 3 && (byArray[1] & 0xFF) == 21;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void persist() {
        if (!(active && CollectionSessionStore.validProgress(progress) && CollectionSessionStore.validOffline(offline) && last != null && last.length == 1)) {
            return;
        }
        RecordStore recordStore = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1129532978);
            CollectionSessionStore.writeBytes(dataOutputStream, progress);
            CollectionSessionStore.writeBytes(dataOutputStream, offline);
            CollectionSessionStore.writeBytes(dataOutputStream, last);
            dataOutputStream.flush();
            byte[] byArray = byteArrayOutputStream.toByteArray();
            recordStore = RecordStore.openRecordStore((String)STORE, (boolean)true);
            if (recordStore.getNumRecords() > 0) {
                recordStore.setRecord(1, byArray, 0, byArray.length);
            } else {
                recordStore.addRecord(byArray, 0, byArray.length);
            }
        }
        catch (Throwable throwable) {
        }
        finally {
            try {
                if (recordStore != null) {
                    recordStore.closeRecordStore();
                }
            }
            catch (Throwable throwable) {}
        }
    }

    public static synchronized boolean handles(String string) {
        CollectionSessionStore.init();
        return active && string != null && (string.startsWith("collection_progress_v2_") || string.startsWith("col1_") || string.startsWith("col_last_"));
    }

    public static synchronized byte[] read(String string) {
        CollectionSessionStore.init();
        if (!active || string == null) {
            return null;
        }
        if (string.startsWith("collection_progress_v2_")) {
            return CollectionSessionStore.copy(progress);
        }
        if (string.startsWith("col1_")) {
            return CollectionSessionStore.copy(offline);
        }
        if (string.startsWith("col_last_")) {
            return CollectionSessionStore.copy(last);
        }
        return null;
    }

    public static synchronized void write(String string, byte[] byArray) {
        CollectionSessionStore.init();
        if (!active || string == null || byArray == null) {
            return;
        }
        if (string.startsWith("collection_progress_v2_")) {
            if (!CollectionSessionStore.validProgress(byArray)) {
                return;
            }
            progress = Save25Compat509.upgradeProgress(CollectionSessionStore.copy(byArray));
        } else if (string.startsWith("col1_")) {
            if (!CollectionSessionStore.validOffline(byArray)) {
                return;
            }
            offline = CollectionSessionStore.copy(byArray);
        } else if (string.startsWith("col_last_")) {
            if (byArray.length != 1) {
                return;
            }
            last = CollectionSessionStore.copy(byArray);
        } else {
            return;
        }
        CollectionSessionStore.persist();
    }

    private static byte[] progressFor(int[] nArray) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeInt(1129270352);
        dataOutputStream.writeByte(1);
        dataOutputStream.writeByte(25);
        for (int i = 0; i < 25; ++i) {
            dataOutputStream.writeShort(nArray[i]);
        }
        dataOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    private static byte[] offlineFor(int[] nArray, byte[] byArray) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeByte(3);
        dataOutputStream.writeByte(21);
        for (int i = 0; i < 21; ++i) {
            int n2 = nArray[i];
            int n3 = n2 >= 300 ? 3 : n2 / 100;
            dataOutputStream.writeShort(i + 1);
            dataOutputStream.writeByte(n3);
            dataOutputStream.writeByte(n3 > 0 && byArray[i] != 0 ? 1 : 0);
            dataOutputStream.writeInt(n2 >= 300 ? 100 : n2 % 100);
        }
        dataOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    public static synchronized void activate(byte[] byArray) {
        Object object;
        int[] nArray = new int[25];
        byte[] byArray2 = new byte[21];
        int n2 = -1;
        if (byArray != null && CollectionSaveBridge.validBlob(byArray)) {
            try {
                object = new DataInputStream(new ByteArrayInputStream(byArray));
                if (((DataInputStream)object).readInt() == 1129270352) {
                    int n3;
                    int n4;
                    int n5 = ((DataInputStream)object).readUnsignedByte();
                    int n6 = ((DataInputStream)object).readUnsignedByte();
                    for (n4 = 0; n4 < n6; ++n4) {
                        n3 = ((DataInputStream)object).readUnsignedShort();
                        if (n4 >= 25) continue;
                        nArray[n4] = n3 > 300 ? 300 : n3;
                    }
                    if (n5 == 2 && ((FilterInputStream)object).available() > 0) {
                        n4 = ((DataInputStream)object).readUnsignedByte();
                        for (n3 = 0; n3 < n4; ++n3) {
                            int n7 = ((DataInputStream)object).readUnsignedByte();
                            if (n3 >= 21) continue;
                            byArray2[n3] = (byte)(n7 != 0 ? 1 : 0);
                        }
                        if (((FilterInputStream)object).available() > 0 && (n3 = ((DataInputStream)object).readUnsignedByte()) < 21 && nArray[n3] >= 100 && byArray2[n3] != 0) {
                            n2 = n3;
                        }
                    }
                }
            }
            catch (Throwable throwable) {
                nArray = new int[25];
                byArray2 = new byte[21];
                n2 = -1;
            }
        }
        try {
            Save25Compat509.preserveMissing25(byArray, nArray);
            object = CollectionSessionStore.progressFor(nArray);
            byte[] byArray3 = CollectionSessionStore.offlineFor(nArray, byArray2);
            byte[] byArray4 = new byte[]{(byte)n2};
            progress = (byte[])object;
            offline = byArray3;
            last = byArray4;
            active = true;
            initialized = true;
            CollectionSessionStore.persist();
        }
        catch (Throwable throwable) {
            progress = null;
            offline = null;
            last = null;
            active = false;
            initialized = true;
        }
        Save25Compat509.restoreSpecialFromBlob(byArray);
    }

    public static synchronized byte[] exportBlob() {
        CollectionSessionStore.init();
        if (!active) {
            return null;
        }
        if (!CollectionSessionStore.validProgress(progress) || !CollectionSessionStore.validOffline(offline) || last == null || last.length != 1) {
            return null;
        }
        try {
            int n2;
            int n3;
            int[] nArray = new int[25];
            byte[] byArray = new byte[21];
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(progress));
            dataInputStream.readInt();
            dataInputStream.readUnsignedByte();
            dataInputStream.readUnsignedByte();
            for (int i = 0; i < 25; ++i) {
                nArray[i] = EgoProgressCompat.readUnsignedShortOrZero(dataInputStream);
            }
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(offline));
            dataInputStream2.readUnsignedByte();
            int n4 = dataInputStream2.readUnsignedByte();
            for (n3 = 0; n3 < n4; ++n3) {
                int n5 = dataInputStream2.readUnsignedShort();
                int n6 = dataInputStream2.readUnsignedByte();
                n2 = dataInputStream2.readUnsignedByte();
                dataInputStream2.readInt();
                if (n5 < 1 || n5 > 21 || n6 <= 0 || nArray[n5 - 1] < 100 || n2 == 0) continue;
                byArray[n5 - 1] = 1;
            }
            byArray = Save25Compat509.expandEquipped(byArray);
            n3 = last[0] & 0xFF;
            if (n3 >= 21 || byArray[n3] == 0) {
                n3 = 255;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1129270352);
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(25);
            for (n2 = 0; n2 < 25; ++n2) {
                dataOutputStream.writeShort(nArray[n2]);
            }
            dataOutputStream.writeByte(25);
            for (n2 = 0; n2 < 25; ++n2) {
                dataOutputStream.writeByte(byArray[n2]);
            }
            dataOutputStream.writeByte(n3);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable) {
            return null;
        }
    }
}

