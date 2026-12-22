/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import patch.CollectionCardBonus;
import patch.CollectionFragmentSystem;
import patch.CollectionScopeStore;
import patch.Save25Compat509;

public final class CollectionSaveBridge {
    private static final int MAGIC = 1129270352;
    private static final int VERSION = 2;
    private static final int COUNT = 20;
    private static final int EQUIP_COUNT = 20;
    private static final String GLOBAL_KEY = "collection_progress_global_v1";

    private CollectionSaveBridge() {
    }

    private static void ensureOfflineLoaded() {
        try {
            Class<?> clazz = Class.forName("patch.CollectionOffline");
            Method method = clazz.getDeclaredMethod("ensureLoaded", new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static byte[] captureEquipped() {
        try {
            CollectionSaveBridge.ensureOfflineLoaded();
            Class<?> clazz = Class.forName("patch.CollectionOffline");
            Field field = clazz.getDeclaredField("equipped");
            field.setAccessible(true);
            byte[] byArray = (byte[])field.get(null);
            if (byArray == null) {
                return null;
            }
            byte[] byArray2 = new byte[21];
            int n2 = Math.min(byArray.length, byArray2.length);
            System.arraycopy(byArray, 0, byArray2, 0, n2);
            return byArray2;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static int captureLastUsed() {
        try {
            return CollectionCardBonus.lastEquippedIndex();
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    public static byte[] captureBlob() {
        try {
            int n2;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1129270352);
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(25);
            for (int i = 0; i < 25; ++i) {
                try {
                    n2 = CollectionFragmentSystem.totalUsed(i);
                }
                catch (Throwable throwable) {
                    n2 = 0;
                }
                if (n2 < 0) {
                    n2 = 0;
                }
                if (n2 > 300) {
                    n2 = 300;
                }
                dataOutputStream.writeShort(n2);
            }
            byte[] byArray = Save25Compat509.expandEquipped(CollectionSaveBridge.captureEquipped());
            dataOutputStream.writeByte(25);
            for (n2 = 0; n2 < 25; ++n2) {
                dataOutputStream.writeByte(byArray != null && n2 < byArray.length && byArray[n2] != 0 ? 1 : 0);
            }
            n2 = CollectionSaveBridge.captureLastUsed();
            if (n2 < 0 || n2 >= 21) {
                n2 = 255;
            }
            dataOutputStream.writeByte(n2);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static boolean validBlob(byte[] byArray) {
        if (byArray == null || byArray.length < 6) {
            return false;
        }
        try {
            int n2;
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1129270352) {
                return false;
            }
            int n3 = dataInputStream.readUnsignedByte();
            if (n3 != 1 && n3 != 2) {
                return false;
            }
            int n4 = dataInputStream.readUnsignedByte();
            if (n4 < 19) {
                return false;
            }
            for (n2 = 0; n2 < n4; ++n2) {
                if (dataInputStream.available() < 2) {
                    return false;
                }
                dataInputStream.readUnsignedShort();
            }
            if (n3 >= 2) {
                if (dataInputStream.available() < 1) {
                    return false;
                }
                n2 = dataInputStream.readUnsignedByte();
                if (n2 < 0 || n2 > 64) {
                    return false;
                }
                if (dataInputStream.available() < n2 + 1) {
                    return false;
                }
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static byte[] parseEquippedV2(byte[] byArray) {
        try {
            int n2;
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1129270352) {
                return null;
            }
            int n3 = dataInputStream.readUnsignedByte();
            int n4 = dataInputStream.readUnsignedByte();
            for (n2 = 0; n2 < n4; ++n2) {
                dataInputStream.readUnsignedShort();
            }
            if (n3 < 2 || dataInputStream.available() < 1) {
                return null;
            }
            n2 = dataInputStream.readUnsignedByte();
            if (n2 < 0 || n2 > 64 || dataInputStream.available() < n2 + 1) {
                return null;
            }
            byte[] byArray2 = new byte[25];
            for (int i = 0; i < n2; ++i) {
                int n5 = dataInputStream.readUnsignedByte();
                if (i >= byArray2.length) continue;
                byArray2[i] = (byte)(n5 != 0 ? 1 : 0);
            }
            return byArray2;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static int parseLastUsedV2(byte[] byArray) {
        try {
            int n2;
            int n3;
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1129270352) {
                return -1;
            }
            int n4 = dataInputStream.readUnsignedByte();
            int n5 = dataInputStream.readUnsignedByte();
            for (n3 = 0; n3 < n5; ++n3) {
                dataInputStream.readUnsignedShort();
            }
            if (n4 < 2 || dataInputStream.available() < 1) {
                return -1;
            }
            n3 = dataInputStream.readUnsignedByte();
            for (n2 = 0; n2 < n3; ++n2) {
                dataInputStream.readUnsignedByte();
            }
            if (dataInputStream.available() < 1) {
                return -1;
            }
            n2 = dataInputStream.readUnsignedByte();
            return n2 == 255 ? -1 : n2;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static void restoreEquipped(byte[] byArray, int n2) {
        if (byArray == null) {
            return;
        }
        try {
            int n3;
            CollectionSaveBridge.ensureOfflineLoaded();
            Class<?> clazz = Class.forName("patch.CollectionOffline");
            Field field = clazz.getDeclaredField("equipped");
            field.setAccessible(true);
            byte[] byArray2 = (byte[])field.get(null);
            if (byArray2 != null) {
                Arrays.fill(byArray2, (byte)0);
                int n4 = Math.min(byArray2.length, byArray.length);
                for (n3 = 0; n3 < n4; ++n3) {
                    byArray2[n3] = (byte)(byArray[n3] != 0 ? 1 : 0);
                }
            }
            try {
                Method method = clazz.getDeclaredMethod("save", new Class[0]);
                method.setAccessible(true);
                method.invoke(null, new Object[0]);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            int n5 = n2;
            if (n5 < 0 || n5 >= byArray.length || byArray[n5] == 0) {
                n5 = -1;
                for (n3 = 0; n3 < byArray.length; ++n3) {
                    if (byArray[n3] == 0) continue;
                    n5 = n3;
                }
            }
            try {
                AccessibleObject accessibleObject;
                Class<?> clazz2 = Class.forName("patch.CollectionCardBonus");
                Field field2 = clazz2.getDeclaredField("lastUsed");
                field2.setAccessible(true);
                field2.setInt(null, n5);
                try {
                    accessibleObject = clazz2.getDeclaredField("lastLoaded");
                    ((Field)accessibleObject).setAccessible(true);
                    ((Field)accessibleObject).setBoolean(null, true);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                try {
                    accessibleObject = clazz2.getDeclaredMethod("saveLast", new Class[0]);
                    ((Method)accessibleObject).setAccessible(true);
                    ((Method)accessibleObject).invoke(null, new Object[0]);
                }
                catch (Throwable throwable) {}
            }
            catch (Throwable throwable) {
                // empty catch block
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

    public static void applyBlob(byte[] byArray) {
        if (!CollectionSaveBridge.validBlob(byArray)) {
            return;
        }
        byte[] byArray2 = CollectionSaveBridge.parseEquippedV2(byArray);
        int n2 = CollectionSaveBridge.parseLastUsedV2(byArray);
        try {
            Object object;
            Class<?> clazz = Class.forName("patch.CollectionFragmentSystem");
            Field field = clazz.getDeclaredField("totals");
            field.setAccessible(true);
            int[] nArray = (int[])field.get(null);
            Arrays.fill(nArray, 0);
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            dataInputStream.readInt();
            dataInputStream.readUnsignedByte();
            int n3 = dataInputStream.readUnsignedByte();
            int n4 = Math.min(n3, Math.min(25, nArray.length));
            for (int i = 0; i < n3; ++i) {
                int n5 = dataInputStream.readUnsignedShort();
                if (i >= n4) continue;
                if (n5 < 0) {
                    n5 = 0;
                }
                if (n5 > 300) {
                    n5 = 300;
                }
                nArray[i] = n5;
            }
            try {
                Save25Compat509.preserveMissing25(byArray, nArray);
                object = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)object);
                dataOutputStream.writeInt(1129270352);
                dataOutputStream.writeByte(1);
                dataOutputStream.writeByte(25);
                for (int i = 0; i < 25; ++i) {
                    int n6;
                    int n7 = n6 = i < nArray.length ? nArray[i] : 0;
                    if (n6 < 0) {
                        n6 = 0;
                    }
                    if (n6 > 300) {
                        n6 = 300;
                    }
                    dataOutputStream.writeShort(n6);
                }
                dataOutputStream.flush();
                CollectionScopeStore.a(GLOBAL_KEY, ((ByteArrayOutputStream)object).toByteArray());
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                object = clazz.getDeclaredField("loaded");
                ((Field)object).setAccessible(true);
                ((Field)object).setBoolean(null, false);
                try {
                    Field field2 = clazz.getDeclaredField("hadPersistentData");
                    field2.setAccessible(true);
                    field2.setBoolean(null, false);
                }
                catch (Throwable throwable) {}
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                CollectionFragmentSystem.syncIntoOffline();
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        CollectionSaveBridge.restoreEquipped(byArray2, n2);
        Save25Compat509.restoreSpecialFromBlob(byArray);
    }

    public static void setAllTotalsForExport(int n2) {
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 > 300) {
            n2 = 300;
        }
        try {
            Class<?> clazz = Class.forName("patch.CollectionFragmentSystem");
            Field field = clazz.getDeclaredField("totals");
            field.setAccessible(true);
            int[] nArray = (int[])field.get(null);
            Arrays.fill(nArray, n2);
            Field field2 = clazz.getDeclaredField("loaded");
            field2.setAccessible(true);
            field2.setBoolean(null, true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

