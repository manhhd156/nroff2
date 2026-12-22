/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.zip.CRC32;
import patch.BillVegetaUltraEgoBoss;
import patch.BossStateStorage;
import patch.DH23Access;
import patch.EgoIntro;
import patch.OfflineZone;
import patch.PlayerScope;
import patch.Store;

public final class EgoAnimSave {
    private static final String BASE = "vego1_anim";
    private static final int MAGIC = 1447380815;
    private static final int VERSION = 1;
    private static final int PAYLOAD_MAGIC = 1162297649;
    private static final int MIN_RECORD = 53;
    private static final int MAX_PAYLOAD = 65000;
    private static final long INTERVAL = 850L;
    private static final int MAX_FIELDS = 1200;
    private static final int MAX_ARRAY = 64;
    private static final String[] TYPES = new String[]{"patch.EgoChaseMotion", "patch.EgoFlight", "patch.EgoLightCombat", "patch.EgoMediumCombat", "patch.EgoAirMedium", "patch.EgoAirDive", "patch.EgoHeavyCombat", "patch.EgoCombatSelector", "patch.EgoDragonLightHit", "patch.EgoAirHeavySelector", "patch.EgoKiSelector", "patch.EgoSpecialCombat", "patch.EgoSparkingCombat", "patch.EgoAbsorbCombat", "patch.EgoAgachadoCombo", "patch.EgoBlindnessCombat", "patch.EgoBlindnessCinema", "patch.EgoBlindnessTeleport", "patch.EgoEnergyFlashCombat", "patch.EgoGrabCombat", "patch.EgoHakaiBall", "patch.EgoHakaiFinish", "patch.EgoHeadImpact", "patch.EgoStoneCombat", "patch.EgoThirstLeve", "patch.EgoThirstMux", "patch.EgoThirstBaixoLeve", "patch.EgoThirstFrenteLeve", "patch.EgoThirstMedio", "patch.EgoThirstBaixoMedio", "patch.EgoThirstPesada", "patch.EgoThirstSpecial", "patch.EgoThirstFinisher", "patch.EgoHakaiUltimate", "patch.EgoUltimateFinishing", "patch.EgoControlPause", "patch.EgoGroundReaction"};
    private static String key;
    private static boolean loaded;
    private static byte[] snapshot;
    private static long savedAt;
    private static long lastWrite;
    private static c_0 attached;
    private static Field actorField;
    private static Field activeField;

    private EgoAnimSave() {
    }

    private static String playerKey() {
        try {
            return PlayerScope.key(BASE);
        }
        catch (Throwable throwable) {
            return "vego1_anim_none";
        }
    }

    private static String backupKey(String string) {
        return string.length() <= 27 ? string + "_b" : "bs_" + Integer.toHexString(string.hashCode()) + "_b";
    }

    private static byte[] validSnapshot(byte[] byArray) {
        try {
            if (byArray == null || byArray.length < 53 || byArray.length > 65128) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1447380815 || dataInputStream.readInt() != 1) {
                return null;
            }
            long l2 = dataInputStream.readLong();
            boolean bl2 = dataInputStream.readBoolean();
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            if (!bl2 || n2 < 6 || n2 > 65000 || n2 > dataInputStream.available()) {
                return null;
            }
            byte[] byArray2 = new byte[n2];
            dataInputStream.readFully(byArray2);
            CRC32 cRC32 = new CRC32();
            cRC32.update(byArray2);
            if ((int)cRC32.getValue() != n3 || l2 <= 0L) {
                return null;
            }
            savedAt = l2;
            return byArray2;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean tombstone(byte[] byArray) {
        try {
            if (byArray == null || byArray.length < 53) {
                return false;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            return dataInputStream.readInt() == 1447380815 && dataInputStream.readInt() == 1 && dataInputStream.readLong() > 0L && !dataInputStream.readBoolean() && dataInputStream.readInt() == 0 && dataInputStream.readInt() == 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static synchronized void load() {
        String string = EgoAnimSave.playerKey();
        if (loaded && string.equals(key)) {
            return;
        }
        key = string;
        loaded = true;
        snapshot = null;
        savedAt = 0L;
        lastWrite = 0L;
        attached = null;
        byte[] byArray = null;
        try {
            byArray = BossStateStorage.read(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        byte[] byArray2 = EgoAnimSave.validSnapshot(byArray);
        if (byArray2 == null && !EgoAnimSave.tombstone(byArray)) {
            try {
                byArray2 = EgoAnimSave.validSnapshot(Store.read(EgoAnimSave.backupKey(string)));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        snapshot = byArray2;
        if (byArray2 == null) {
            savedAt = 0L;
        }
    }

    private static synchronized void write(boolean bl2) {
        if (key == null) {
            return;
        }
        try {
            byte[] byArray = (byte[])(bl2 ? snapshot : null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1447380815);
            dataOutputStream.writeInt(1);
            dataOutputStream.writeLong(bl2 ? savedAt : System.currentTimeMillis());
            dataOutputStream.writeBoolean(byArray != null && byArray.length > 0);
            dataOutputStream.writeInt(byArray == null ? 0 : byArray.length);
            CRC32 cRC32 = new CRC32();
            if (byArray != null) {
                cRC32.update(byArray);
            }
            dataOutputStream.writeInt((int)cRC32.getValue());
            if (byArray != null) {
                dataOutputStream.write(byArray);
            }
            while (byteArrayOutputStream.size() < 53) {
                dataOutputStream.writeByte(0);
            }
            dataOutputStream.flush();
            BossStateStorage.write(key, byteArrayOutputStream.toByteArray());
            lastWrite = System.currentTimeMillis();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Field field(Class<?> clazz, String string) throws Exception {
        Field field = clazz.getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static Field[] sortedFields(Class<?> clazz) {
        Field[] fieldArray = clazz.getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            for (int j = i + 1; j < fieldArray.length; ++j) {
                if (fieldArray[i].getName().compareTo(fieldArray[j].getName()) <= 0) continue;
                Field field = fieldArray[i];
                fieldArray[i] = fieldArray[j];
                fieldArray[j] = field;
            }
        }
        return fieldArray;
    }

    private static boolean runtimeArray(Field field) {
        String string = field.getName();
        return string.equals("dueAt") || string.equals("chargeBag") || string.equals("stones") || string.equals("SHOTS") || string.equals("BLASTS");
    }

    private static int tag(Class<?> clazz) {
        if (clazz == Integer.TYPE) {
            return 1;
        }
        if (clazz == Long.TYPE) {
            return 2;
        }
        if (clazz == Boolean.TYPE) {
            return 3;
        }
        if (clazz == Float.TYPE) {
            return 4;
        }
        if (clazz == Double.TYPE) {
            return 5;
        }
        if (clazz == Short.TYPE) {
            return 6;
        }
        if (clazz == Byte.TYPE) {
            return 7;
        }
        if (clazz == int[].class) {
            return 8;
        }
        if (clazz == long[].class) {
            return 9;
        }
        if (clazz == boolean[].class) {
            return 10;
        }
        if (clazz == float[].class) {
            return 11;
        }
        if (clazz.isArray() && clazz.getComponentType().getName().startsWith("patch.Ego")) {
            return 20;
        }
        return 0;
    }

    private static boolean eligible(Field field) {
        int n2 = field.getModifiers();
        int n3 = EgoAnimSave.tag(field.getType());
        return Modifier.isStatic(n2) && n3 != 0 && (!Modifier.isFinal(n2) || n3 >= 8 && EgoAnimSave.runtimeArray(field));
    }

    private static boolean clock(String string) {
        String string2 = string.toLowerCase();
        if (string2.indexOf("carry") >= 0 || string2.indexOf("duration") >= 0 || string2.indexOf("accum") >= 0 || string2.indexOf("elapsed") >= 0 || string2.indexOf("offset") >= 0 || string2.indexOf("count") >= 0) {
            return false;
        }
        return string2.endsWith("at") || string2.endsWith("since") || string2.endsWith("start") || string2.indexOf("started") >= 0 || string2.indexOf("begin") >= 0 || string2.indexOf("began") >= 0 || string2.indexOf("until") >= 0 || string2.indexOf("expire") >= 0 || string2.indexOf("next") >= 0 || string2.indexOf("last") >= 0 || string2.indexOf("cooldown") >= 0 || string2.indexOf("tick") >= 0 || string2.indexOf("stun") >= 0 || string2.indexOf("paused") >= 0 || string2.equals("now");
    }

    private static void writeValue(DataOutputStream dataOutputStream, Object object, Field field, int n2) throws Exception {
        switch (n2) {
            case 1: {
                dataOutputStream.writeInt(field.getInt(object));
                break;
            }
            case 2: {
                dataOutputStream.writeLong(field.getLong(object));
                break;
            }
            case 3: {
                dataOutputStream.writeBoolean(field.getBoolean(object));
                break;
            }
            case 4: {
                dataOutputStream.writeFloat(field.getFloat(object));
                break;
            }
            case 5: {
                dataOutputStream.writeDouble(field.getDouble(object));
                break;
            }
            case 6: {
                dataOutputStream.writeShort(field.getShort(object));
                break;
            }
            case 7: {
                dataOutputStream.writeByte(field.getByte(object));
                break;
            }
            case 8: 
            case 9: 
            case 10: 
            case 11: {
                int n3;
                Object object2 = field.get(object);
                int n4 = n3 = object2 == null ? 0 : Array.getLength(object2);
                if (n3 > 64) {
                    throw new IllegalStateException("Long runtime array");
                }
                dataOutputStream.writeByte(n3);
                for (int i = 0; i < n3; ++i) {
                    if (n2 == 8) {
                        dataOutputStream.writeInt(Array.getInt(object2, i));
                        continue;
                    }
                    if (n2 == 9) {
                        dataOutputStream.writeLong(Array.getLong(object2, i));
                        continue;
                    }
                    if (n2 == 10) {
                        dataOutputStream.writeBoolean(Array.getBoolean(object2, i));
                        continue;
                    }
                    dataOutputStream.writeFloat(Array.getFloat(object2, i));
                }
                break;
            }
            case 20: {
                int n5;
                Object object3 = field.get(object);
                int n6 = n5 = object3 == null ? 0 : Array.getLength(object3);
                if (n5 > 64) {
                    throw new IllegalStateException("Long objects array");
                }
                dataOutputStream.writeByte(n5);
                for (int i = 0; i < n5; ++i) {
                    Object object4 = Array.get(object3, i);
                    dataOutputStream.writeBoolean(object4 != null);
                    if (object4 == null) continue;
                    Field[] fieldArray = EgoAnimSave.sortedFields(object4.getClass());
                    int n7 = 0;
                    for (Field field2 : fieldArray) {
                        if (Modifier.isStatic(field2.getModifiers()) || EgoAnimSave.tag(field2.getType()) <= 0 || EgoAnimSave.tag(field2.getType()) >= 8) continue;
                        ++n7;
                    }
                    if (n7 > 20) {
                        throw new IllegalStateException("Long object");
                    }
                    dataOutputStream.writeByte(n7);
                    for (Field field2 : fieldArray) {
                        int n8 = EgoAnimSave.tag(field2.getType());
                        if (Modifier.isStatic(field2.getModifiers()) || n8 == 0 || n8 >= 8) continue;
                        field2.setAccessible(true);
                        dataOutputStream.writeUTF(field2.getName());
                        dataOutputStream.writeByte(n8);
                        EgoAnimSave.writeValue(dataOutputStream, object4, field2, n8);
                    }
                }
                break;
            }
            default: {
                throw new IllegalStateException("Invalid type");
            }
        }
    }

    private static void readValue(DataInputStream dataInputStream, Object object, Field field, int n2, long l2, boolean bl2) throws Exception {
        switch (n2) {
            case 1: {
                int n3 = dataInputStream.readInt();
                if (!bl2) break;
                field.setInt(object, n3);
                break;
            }
            case 2: {
                long l3 = dataInputStream.readLong();
                if (l3 > 0L && EgoAnimSave.clock(field.getName())) {
                    l3 += l2;
                }
                if (!bl2) break;
                field.setLong(object, l3);
                break;
            }
            case 3: {
                boolean bl3 = dataInputStream.readBoolean();
                if (!bl2) break;
                field.setBoolean(object, bl3);
                break;
            }
            case 4: {
                float f = dataInputStream.readFloat();
                if (!bl2) break;
                field.setFloat(object, f);
                break;
            }
            case 5: {
                double d2 = dataInputStream.readDouble();
                if (!bl2) break;
                field.setDouble(object, d2);
                break;
            }
            case 6: {
                short s = dataInputStream.readShort();
                if (!bl2) break;
                field.setShort(object, s);
                break;
            }
            case 7: {
                byte by2 = dataInputStream.readByte();
                if (!bl2) break;
                field.setByte(object, by2);
                break;
            }
            case 8: 
            case 9: 
            case 10: 
            case 11: {
                int n4 = dataInputStream.readUnsignedByte();
                Object object2 = field.get(object);
                if (n4 > 64 || object2 == null || Array.getLength(object2) != n4) {
                    throw new IllegalStateException("Unexpected runtime array size");
                }
                for (int i = 0; i < n4; ++i) {
                    if (n2 == 8) {
                        int n5 = dataInputStream.readInt();
                        if (!bl2) continue;
                        Array.setInt(object2, i, n5);
                        continue;
                    }
                    if (n2 == 9) {
                        long l4 = dataInputStream.readLong();
                        if (l4 > 0L && EgoAnimSave.clock(field.getName())) {
                            l4 += l2;
                        }
                        if (!bl2) continue;
                        Array.setLong(object2, i, l4);
                        continue;
                    }
                    if (n2 == 10) {
                        boolean bl4 = dataInputStream.readBoolean();
                        if (!bl2) continue;
                        Array.setBoolean(object2, i, bl4);
                        continue;
                    }
                    float f = dataInputStream.readFloat();
                    if (!bl2) continue;
                    Array.setFloat(object2, i, f);
                }
                break;
            }
            case 20: {
                int n6 = dataInputStream.readUnsignedByte();
                Object object3 = field.get(object);
                if (n6 > 64 || object3 == null || Array.getLength(object3) != n6) {
                    throw new IllegalStateException("Unexpected effect array size");
                }
                for (int i = 0; i < n6; ++i) {
                    int n7;
                    if (!dataInputStream.readBoolean()) {
                        if (!bl2) continue;
                        Array.set(object3, i, null);
                        continue;
                    }
                    Object object4 = Array.get(object3, i);
                    if (object4 == null && bl2) {
                        Constructor<?> constructor = field.getType().getComponentType().getDeclaredConstructor(new Class[0]);
                        constructor.setAccessible(true);
                        object4 = constructor.newInstance(new Object[0]);
                        Array.set(object3, i, object4);
                    }
                    if ((n7 = dataInputStream.readUnsignedByte()) > 20) {
                        throw new IllegalStateException("Long effect item");
                    }
                    for (int j = 0; j < n7; ++j) {
                        String string = dataInputStream.readUTF();
                        int n8 = dataInputStream.readUnsignedByte();
                        Field field2 = EgoAnimSave.field(field.getType().getComponentType(), string);
                        if (Modifier.isStatic(field2.getModifiers()) || EgoAnimSave.tag(field2.getType()) != n8 || n8 == 0 || n8 >= 8) {
                            throw new IllegalStateException("Changed effect field");
                        }
                        EgoAnimSave.readValue(dataInputStream, object4, field2, n8, l2, bl2);
                    }
                }
                break;
            }
            default: {
                throw new IllegalStateException("Unknown snapshot type");
            }
        }
    }

    private static byte[] serialize(String[] stringArray) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1162297649);
            dataOutputStream.writeShort(stringArray.length);
            int n2 = 0;
            for (int i = 0; i < stringArray.length; ++i) {
                Class<?> clazz = Class.forName(stringArray[i]);
                for (Field field : EgoAnimSave.sortedFields(clazz)) {
                    if (!EgoAnimSave.eligible(field)) continue;
                    if (++n2 > 1200) {
                        throw new IllegalStateException("Too many fields");
                    }
                    field.setAccessible(true);
                    int n3 = EgoAnimSave.tag(field.getType());
                    dataOutputStream.writeByte(i);
                    dataOutputStream.writeUTF(field.getName());
                    dataOutputStream.writeByte(n3);
                    EgoAnimSave.writeValue(dataOutputStream, null, field, n3);
                    if (byteArrayOutputStream.size() <= 65000) continue;
                    return null;
                }
            }
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean restore(byte[] byArray, String[] stringArray, c_0 c_02, c_0 c_03, long l2, boolean bl2) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1162297649 || dataInputStream.readUnsignedShort() != stringArray.length) {
                return false;
            }
            int n2 = 0;
            while (dataInputStream.available() > 0) {
                if (++n2 > 1200) {
                    return false;
                }
                int n3 = dataInputStream.readUnsignedByte();
                if (n3 >= stringArray.length) {
                    return false;
                }
                String string = dataInputStream.readUTF();
                int n4 = dataInputStream.readUnsignedByte();
                Field object = EgoAnimSave.field(Class.forName(stringArray[n3]), string);
                if (!EgoAnimSave.eligible(object) || EgoAnimSave.tag(object.getType()) != n4) {
                    return false;
                }
                EgoAnimSave.readValue(dataInputStream, null, object, n4, l2, bl2);
            }
            if (bl2) {
                for (String string : stringArray) {
                    for (Field field : EgoAnimSave.sortedFields(Class.forName(string))) {
                        if (!Modifier.isStatic(field.getModifiers()) || field.getType() != c_0.class) continue;
                        field.setAccessible(true);
                        String string2 = field.getName().toLowerCase();
                        boolean bl3 = string2.indexOf("player") >= 0 || string2.indexOf("target") >= 0 || string2.indexOf("victim") >= 0 || string2.indexOf("caught") >= 0 || string2.indexOf("launched") >= 0 || string2.indexOf("stunned") >= 0;
                        field.set(null, bl3 ? c_03 : c_02);
                    }
                }
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static c_0 liveActor() {
        try {
            if (actorField == null) {
                actorField = EgoAnimSave.field(BillVegetaUltraEgoBoss.class, "actor");
            }
            if (activeField == null) {
                activeField = EgoAnimSave.field(BillVegetaUltraEgoBoss.class, "active");
            }
            if (!activeField.getBoolean(null)) {
                return null;
            }
            Object object = actorField.get(null);
            return object instanceof c_0 ? (c_0)object : null;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean onMap() {
        try {
            return ba.pU == 212 && OfflineZone.current() == 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static synchronized void checkpoint(boolean bl2) {
        if (attached == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (!bl2 && l2 - lastWrite < 850L) {
            return;
        }
        byte[] byArray = EgoAnimSave.serialize(TYPES);
        if (byArray == null || byArray.length == 0 || byArray.length > 65000) {
            return;
        }
        snapshot = byArray;
        savedAt = l2;
        EgoAnimSave.write(true);
    }

    public static synchronized void beforeTick() {
        if (DH23Access.player() == null) {
            return;
        }
        EgoAnimSave.load();
        if (!EgoAnimSave.onMap() && attached != null) {
            EgoAnimSave.checkpoint(true);
            attached = null;
        }
    }

    public static synchronized void afterTick() {
        try {
            if (!EgoAnimSave.onMap() || DH23Access.player() == null) {
                return;
            }
            EgoAnimSave.load();
            c_0 c_02 = EgoAnimSave.liveActor();
            if (c_02 == null || DH23Access.hp(c_02) <= 0L || EgoIntro.playing()) {
                return;
            }
            if (attached != c_02) {
                attached = c_02;
                if (snapshot != null && savedAt > 0L) {
                    long l2 = Math.max(0L, System.currentTimeMillis() - savedAt);
                    boolean bl2 = EgoAnimSave.restore(snapshot, TYPES, c_02, DH23Access.player(), l2, false);
                    if (bl2) {
                        bl2 = EgoAnimSave.restore(snapshot, TYPES, c_02, DH23Access.player(), l2, true);
                    }
                    if (!bl2) {
                        snapshot = null;
                        savedAt = 0L;
                    }
                }
            }
            EgoAnimSave.checkpoint(false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void onDead(c_0 c_02) {
        try {
            if (c_02 == null || DH23Access.z(c_02) != -30402) {
                return;
            }
            EgoAnimSave.load();
            attached = null;
            snapshot = null;
            savedAt = 0L;
            EgoAnimSave.write(false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

