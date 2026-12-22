/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.lang.reflect.Field;
import patch.GiantApeBoss;
import patch.PlayerScope;
import patch.RabbitWorldBoss2;
import patch.RabbitWorldBoss3;
import patch.Store;

public final class RabbitTrioPersistence {
    private static final int MAGIC = 1381253683;
    private static final int VERSION = 2;
    private static boolean loaded;
    private static String key;
    private static String lastSnapshot;

    private RabbitTrioPersistence() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void ensureLoaded() {
        String string;
        try {
            string = PlayerScope.key("rabbit_world_boss_trio_v1");
        }
        catch (Throwable throwable) {
            string = "rabbit_world_boss_trio_v1";
        }
        if (loaded && string.equals(key)) {
            return;
        }
        loaded = true;
        key = string;
        lastSnapshot = "";
        byte[] byArray = null;
        try {
            byArray = Store.read(key);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (byArray == null) return;
        if (byArray.length < 8) {
            return;
        }
        FilterInputStream filterInputStream = null;
        try {
            filterInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (((DataInputStream)filterInputStream).readInt() != 1381253683) {
                return;
            }
            int n2 = ((DataInputStream)filterInputStream).readInt();
            if (n2 != 1 && n2 != 2) {
                return;
            }
            RabbitTrioPersistence.readController((DataInputStream)filterInputStream, RabbitWorldBoss2.class);
            RabbitTrioPersistence.readController((DataInputStream)filterInputStream, RabbitWorldBoss3.class);
            if (n2 >= 2) {
                RabbitTrioPersistence.readController((DataInputStream)filterInputStream, GiantApeBoss.class);
            }
            lastSnapshot = RabbitTrioPersistence.snapshot();
            return;
        }
        catch (Throwable throwable) {
            return;
        }
        finally {
            if (filterInputStream != null) {
                try {
                    filterInputStream.close();
                }
                catch (Throwable throwable) {}
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static synchronized void syncAndSave() {
        RabbitTrioPersistence.ensureLoaded();
        String string = RabbitTrioPersistence.snapshot();
        if (string.equals(lastSnapshot)) {
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = null;
        try {
            dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1381253683);
            dataOutputStream.writeInt(2);
            RabbitTrioPersistence.writeController(dataOutputStream, RabbitWorldBoss2.class);
            RabbitTrioPersistence.writeController(dataOutputStream, RabbitWorldBoss3.class);
            RabbitTrioPersistence.writeController(dataOutputStream, GiantApeBoss.class);
            dataOutputStream.flush();
            Store.write(key, byteArrayOutputStream.toByteArray());
            lastSnapshot = string;
        }
        catch (Throwable throwable) {
        }
        finally {
            if (dataOutputStream != null) {
                try {
                    dataOutputStream.close();
                }
                catch (Throwable throwable) {}
            }
        }
    }

    private static void readController(DataInputStream dataInputStream, Class clazz) throws Exception {
        boolean bl2 = dataInputStream.readBoolean();
        boolean bl3 = dataInputStream.readBoolean();
        int n2 = dataInputStream.readInt();
        int n3 = dataInputStream.readInt();
        long l2 = dataInputStream.readLong();
        RabbitTrioPersistence.set(clazz, "initialized", bl2);
        RabbitTrioPersistence.set(clazz, "alive", bl3);
        RabbitTrioPersistence.set(clazz, "mapId", n2);
        RabbitTrioPersistence.set(clazz, "lastMap", n3);
        RabbitTrioPersistence.set(clazz, "respawnAt", l2);
        RabbitTrioPersistence.set(clazz, "bossActor", null);
    }

    private static void writeController(DataOutputStream dataOutputStream, Class clazz) throws Exception {
        dataOutputStream.writeBoolean(RabbitTrioPersistence.getBool(clazz, "initialized"));
        dataOutputStream.writeBoolean(RabbitTrioPersistence.getBool(clazz, "alive"));
        dataOutputStream.writeInt(RabbitTrioPersistence.getInt(clazz, "mapId"));
        dataOutputStream.writeInt(RabbitTrioPersistence.getInt(clazz, "lastMap"));
        dataOutputStream.writeLong(RabbitTrioPersistence.getLong(clazz, "respawnAt"));
    }

    private static String snapshot() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            RabbitTrioPersistence.appendSnapshot(stringBuffer, RabbitWorldBoss2.class);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            RabbitTrioPersistence.appendSnapshot(stringBuffer, RabbitWorldBoss3.class);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            RabbitTrioPersistence.appendSnapshot(stringBuffer, GiantApeBoss.class);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return stringBuffer.toString();
    }

    private static void appendSnapshot(StringBuffer stringBuffer, Class clazz) throws Exception {
        stringBuffer.append(RabbitTrioPersistence.getBool(clazz, "initialized") ? (char)'1' : '0').append('|');
        stringBuffer.append(RabbitTrioPersistence.getBool(clazz, "alive") ? (char)'1' : '0').append('|');
        stringBuffer.append(RabbitTrioPersistence.getInt(clazz, "mapId")).append('|');
        stringBuffer.append(RabbitTrioPersistence.getInt(clazz, "lastMap")).append('|');
        stringBuffer.append(RabbitTrioPersistence.getLong(clazz, "respawnAt")).append(';');
    }

    private static Field field(Class clazz, String string) throws Exception {
        Field field = clazz.getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static void set(Class clazz, String string, Object object) throws Exception {
        RabbitTrioPersistence.field(clazz, string).set(null, object);
    }

    private static boolean getBool(Class clazz, String string) throws Exception {
        return RabbitTrioPersistence.field(clazz, string).getBoolean(null);
    }

    private static int getInt(Class clazz, String string) throws Exception {
        return RabbitTrioPersistence.field(clazz, string).getInt(null);
    }

    private static long getLong(Class clazz, String string) throws Exception {
        return RabbitTrioPersistence.field(clazz, string).getLong(null);
    }
}

