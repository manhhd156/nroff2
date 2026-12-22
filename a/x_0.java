/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 *  javax.microedition.rms.RecordStoreException
 *  javax.microedition.rms.RecordStoreNotFoundException
 */
package a;

import a.aX;
import a.u_0;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;

/*
 * Renamed from a.X
 */
public final class x_0 {
    public static String J = "ResVersion";
    public static String K = "clienttype";
    public static String L = "lastZoomlevel";
    public static String M = "userAo";
    public static String N = "acc";
    public static String O = "pass";
    public static String P = "check";

    public static void a(String string, byte[] byArray) {
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)("vj" + string), (boolean)true);
            if (recordStore.getNumRecords() > 0) {
                recordStore.setRecord(1, byArray, 0, byArray.length);
            } else {
                recordStore.addRecord(byArray, 0, byArray.length);
            }
            recordStore.closeRecordStore();
        }
        catch (Exception exception) {
            u_0.c("bi loi save -------------------------" + string);
        }
    }

    public static void d(String string) {
        int n2 = 0;
        while (n2 < RecordStore.listRecordStores().length) {
            if (RecordStore.listRecordStores().equals(string)) {
                try {
                    RecordStore.deleteRecordStore((String)string);
                }
                catch (RecordStoreNotFoundException recordStoreNotFoundException) {
                    recordStoreNotFoundException.printStackTrace();
                }
                catch (RecordStoreException recordStoreException) {
                    recordStoreException.printStackTrace();
                }
            }
            ++n2;
        }
    }

    public static void aQ() {
        u_0.c("CLEAR ALL");
        try {
            String[] stringArray = RecordStore.listRecordStores();
            if (stringArray != null) {
                int n2 = 0;
                while (n2 < stringArray.length) {
                    if (stringArray[n2] != null && stringArray[n2] != "2.4.3" && stringArray[n2] != aX.hn && stringArray[n2] != N && stringArray[n2] != O && stringArray[n2] != P) {
                        RecordStore.deleteRecordStore((String)stringArray[n2]);
                    }
                    ++n2;
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static byte[] byte_arr_a(String string) {
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)("vj" + string), (boolean)false);
            byte[] byArray = recordStore.getRecord(1);
            recordStore.closeRecordStore();
            return byArray;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static void b(String string, int n2) {
        try {
            x_0.a(string, new byte[]{(byte)n2});
        }
        catch (Exception exception) {}
    }

    public static void a(String string, String string2) {
        try {
            x_0.a(string, string2.getBytes("UTF-8"));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static String b(String string) {
        byte[] byArray = x_0.byte_arr_a(string);
        if (byArray == null) {
            return null;
        }
        try {
            return new String(byArray, "UTF-8");
        }
        catch (Exception exception) {
            return new String(byArray);
        }
    }

    public static int int_a(String string) {
        byte[] byArray = x_0.byte_arr_a(string);
        return byArray == null ? -1 : byArray[0];
    }
}

