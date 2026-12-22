/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import patch.CollectionSaveBridge;
import patch.CollectionSessionStore;
import patch.SaveV6ExtrasBase;

public final class SaveV6Extras {
    private static byte[] pendingCollector;

    private SaveV6Extras() {
    }

    public static void clearPending() {
        pendingCollector = null;
        SaveV6ExtrasBase.clearPending();
    }

    public static void write(Object object, DataOutputStream dataOutputStream) throws Exception {
        SaveV6ExtrasBase.write(object, dataOutputStream);
        byte[] byArray = CollectionSessionStore.handles("collection_progress_v2_") ? CollectionSessionStore.exportBlob() : CollectionSaveBridge.captureBlob();
        dataOutputStream.writeInt(1129270355);
        dataOutputStream.writeByte(1);
        if (byArray == null) {
            dataOutputStream.writeInt(-1);
        } else {
            if (byArray.length > 4096) {
                throw new IOException("Collector save block too large");
            }
            dataOutputStream.writeInt(byArray.length);
            dataOutputStream.write(byArray);
        }
    }

    public static void read(Object object, DataInputStream dataInputStream) throws Exception {
        pendingCollector = null;
        SaveV6ExtrasBase.read(object, dataInputStream);
        if (dataInputStream.available() < 9) {
            return;
        }
        try {
            if (dataInputStream.readInt() != 1129270355) {
                return;
            }
            if (dataInputStream.readUnsignedByte() != 1) {
                return;
            }
            int n2 = dataInputStream.readInt();
            if (n2 < 0 || n2 > 4096 || n2 > dataInputStream.available()) {
                return;
            }
            byte[] byArray = new byte[n2];
            dataInputStream.readFully(byArray);
            if (CollectionSaveBridge.validBlob(byArray)) {
                pendingCollector = byArray;
            }
        }
        catch (Throwable throwable) {
            pendingCollector = null;
        }
    }

    public static void prepareCommit(Object object) {
        SaveV6ExtrasBase.prepareCommit(object);
    }

    public static void finishCommit(Object object) {
        SaveV6ExtrasBase.finishCommit(object);
        byte[] byArray = pendingCollector;
        pendingCollector = null;
        CollectionSessionStore.activate(byArray);
    }

    public static void applyRuntimeVitals() {
        SaveV6ExtrasBase.applyRuntimeVitals();
    }
}

