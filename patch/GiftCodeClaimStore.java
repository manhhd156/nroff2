/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 */
package patch;

import javax.microedition.rms.RecordStore;
import patch.CollectionSessionStore;

public final class GiftCodeClaimStore {
    private GiftCodeClaimStore() {
    }

    private static String storeName(String string) {
        if (string == null) {
            string = "none";
        }
        int n2 = string.hashCode();
        int n3 = 324508639;
        for (int i = 0; i < string.length(); ++i) {
            n3 = n3 * 131 + string.charAt(i);
        }
        return "gc_" + Integer.toHexString(n2) + "_" + Integer.toHexString(n3);
    }

    public static byte[] a(String string) {
        if (CollectionSessionStore.handles(string)) {
            return CollectionSessionStore.read(string);
        }
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)GiftCodeClaimStore.storeName(string), (boolean)false);
            byte[] byArray = recordStore.getRecord(1);
            recordStore.closeRecordStore();
            return byArray;
        }
        catch (Throwable throwable) {
            try {
                if (recordStore != null) {
                    recordStore.closeRecordStore();
                }
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
            return null;
        }
    }

    public static void a(String string, byte[] byArray) {
        if (CollectionSessionStore.handles(string)) {
            CollectionSessionStore.write(string, byArray);
            return;
        }
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)GiftCodeClaimStore.storeName(string), (boolean)true);
            if (recordStore.getNumRecords() > 0) {
                recordStore.setRecord(1, byArray, 0, byArray.length);
            } else {
                recordStore.addRecord(byArray, 0, byArray.length);
            }
            recordStore.closeRecordStore();
        }
        catch (Throwable throwable) {
            try {
                if (recordStore != null) {
                    recordStore.closeRecordStore();
                }
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }
}

