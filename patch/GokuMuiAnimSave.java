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
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import patch.BeastSaveKeyBridge;
import patch.DH23Access;
import patch.GokuMuiWorldBoss;
import patch.GokuUiBossBridge;
import patch.GokuUiZIntro;
import patch.OfflineZone;
import patch.PlayerScope;

public final class GokuMuiAnimSave {
    private static final int MAGIC = 1297434931;
    private static final int VERSION = 3;
    private static final int LIMIT = 700;
    private static final long INTERVAL = 850L;
    private static final String[] TYPES = new String[]{"patch.GokuUiBossBridge", "patch.GokuUiFlight", "patch.GokuUiLightCombat", "patch.GokuUiMediumCombat", "patch.GokuUiHeavyCombat", "patch.GokuUiSpecialCombat", "patch.GokuUiSparkingCombat", "patch.GokuUiAltSpecial", "patch.GokuUiThirdSpecial", "patch.GokuUiKameCombat", "patch.GokuUiSecretCombat", "patch.GokuUiGuidingCombat", "patch.GokuUiGodlyCombat", "patch.GokuUiUltimateCombat", "patch.GokuUiUltimateClock", "patch.GokuUiGroundReaction"};
    private static String key;
    private static boolean loaded;
    private static boolean introDone;
    private static byte[] snapshot;
    private static long savedAt;
    private static long lastWrite;
    private static Object attached;
    private static int cachedX;
    private static int cachedY;
    private static boolean havePosition;
    private static boolean introProgress;
    private static long introStarted;
    private static long introPt2Started;
    private static int introGroundY;
    private static int introFallStartY;
    private static int introWorldX;
    private static int introWorldY;
    private static long introLastSavedAt;

    private GokuMuiAnimSave() {
    }

    private static String playerKey() {
        try {
            return PlayerScope.key("goku_mui_animation_v3");
        }
        catch (Throwable throwable) {
            return "goku_mui_animation_v3";
        }
    }

    private static void load() {
        String string = GokuMuiAnimSave.playerKey();
        if (loaded && string.equals(key)) {
            return;
        }
        key = string;
        loaded = true;
        introDone = false;
        snapshot = null;
        savedAt = 0L;
        lastWrite = 0L;
        attached = null;
        havePosition = false;
        introProgress = false;
        try {
            byte[] byArray = BeastSaveKeyBridge.read(string);
            if (byArray == null || byArray.length < 22 || byArray.length > 100000) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1297434931 || dataInputStream.readInt() != 3) {
                return;
            }
            boolean bl2 = dataInputStream.readBoolean();
            long l2 = dataInputStream.readLong();
            boolean bl3 = dataInputStream.readBoolean();
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readInt();
            if (n4 < 0 || n4 > 80000 || n4 > dataInputStream.available()) {
                return;
            }
            byte[] byArray2 = new byte[n4];
            dataInputStream.readFully(byArray2);
            introDone = bl2;
            savedAt = l2;
            havePosition = bl3;
            cachedX = n2;
            cachedY = n3;
            snapshot = n4 == 0 ? null : byArray2;
            introProgress = dataInputStream.readBoolean();
            introStarted = dataInputStream.readLong();
            introPt2Started = dataInputStream.readLong();
            introGroundY = dataInputStream.readInt();
            introFallStartY = dataInputStream.readInt();
            introWorldX = dataInputStream.readInt();
            introWorldY = dataInputStream.readInt();
            introLastSavedAt = dataInputStream.readLong();
        }
        catch (Throwable throwable) {
            introDone = false;
            snapshot = null;
            havePosition = false;
        }
    }

    private static void write() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1297434931);
            dataOutputStream.writeInt(3);
            dataOutputStream.writeBoolean(introDone);
            dataOutputStream.writeLong(savedAt);
            dataOutputStream.writeBoolean(havePosition);
            dataOutputStream.writeInt(cachedX);
            dataOutputStream.writeInt(cachedY);
            dataOutputStream.writeInt(snapshot == null ? 0 : snapshot.length);
            if (snapshot != null) {
                dataOutputStream.write(snapshot);
            }
            dataOutputStream.writeBoolean(introProgress);
            dataOutputStream.writeLong(introStarted);
            dataOutputStream.writeLong(introPt2Started);
            dataOutputStream.writeInt(introGroundY);
            dataOutputStream.writeInt(introFallStartY);
            dataOutputStream.writeInt(introWorldX);
            dataOutputStream.writeInt(introWorldY);
            dataOutputStream.writeLong(introLastSavedAt);
            dataOutputStream.flush();
            BeastSaveKeyBridge.write(key, byteArrayOutputStream.toByteArray());
            lastWrite = System.currentTimeMillis();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void onFresh() {
        GokuMuiAnimSave.load();
        introDone = false;
        snapshot = null;
        havePosition = false;
        introProgress = false;
        attached = null;
        savedAt = 0L;
        try {
            Class<GokuUiZIntro> clazz = GokuUiZIntro.class;
            GokuMuiAnimSave.setInt(clazz, "scopeMap", -1);
            GokuMuiAnimSave.setInt(clazz, "scopeZone", -1);
            GokuMuiAnimSave.setBool(clazz, "groundResolved", false);
            GokuMuiAnimSave.setLong(clazz, "startedAt", 0L);
            GokuMuiAnimSave.setLong(clazz, "pt2StartedAt", 0L);
            GokuMuiAnimSave.setInt(clazz, "observedWorldLoads", -1);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        GokuMuiAnimSave.write();
    }

    public static synchronized void onDead() {
        GokuMuiAnimSave.onFresh();
    }

    private static void migrateFromDurableHp() {
        if (introDone || introProgress) {
            return;
        }
        try {
            if (!GokuMuiWorldBoss.isAlive()) {
                return;
            }
            Field field = GokuMuiAnimSave.findField(GokuMuiWorldBoss.class, "savedHp");
            if (field == null) {
                return;
            }
            long l2 = field.getLong(null);
            if (l2 > 0L && l2 < 5000000000L) {
                introDone = true;
                savedAt = 0L;
                snapshot = null;
                havePosition = false;
                GokuMuiAnimSave.write();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean completed() {
        GokuMuiAnimSave.load();
        GokuMuiAnimSave.migrateFromDurableHp();
        try {
            return introDone && GokuMuiWorldBoss.isAlive() && ba.pU == 211 && OfflineZone.current() == 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized boolean keepNativeLocation(c_0 c_02) {
        if (c_02 == null || !GokuMuiAnimSave.completed()) {
            return false;
        }
        try {
            int n2 = DH23Access.x(c_02);
            int n3 = DH23Access.ypos(c_02);
            if (n2 < 48 || n2 > 1872 || n3 < 40 || n3 > 610) {
                GokuUiBossBridge.put(c_02, 600, 425);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static synchronized void markCompleted() {
        GokuMuiAnimSave.load();
        if (!introDone && GokuMuiWorldBoss.isAlive()) {
            introDone = true;
            GokuMuiAnimSave.capture(true);
        }
    }

    public static synchronized void beforeIntroRender() {
        GokuMuiAnimSave.load();
        if (introDone || !introProgress) {
            return;
        }
        try {
            if (ba.pU != 211 || OfflineZone.current() != 0 || !GokuMuiWorldBoss.isAlive()) {
                return;
            }
            Class<GokuUiZIntro> clazz = GokuUiZIntro.class;
            int n2 = GokuMuiAnimSave.getInt(clazz, "worldLoads");
            if (GokuMuiAnimSave.getInt(clazz, "scopeMap") == 211 && GokuMuiAnimSave.getInt(clazz, "scopeZone") == 0 && GokuMuiAnimSave.getInt(clazz, "observedWorldLoads") == n2 && GokuMuiAnimSave.getBool(clazz, "groundResolved")) {
                return;
            }
            long l2 = System.currentTimeMillis() - introLastSavedAt;
            if (l2 < 0L) {
                l2 = 0L;
            }
            GokuMuiAnimSave.setInt(clazz, "scopeMap", 211);
            GokuMuiAnimSave.setInt(clazz, "scopeZone", 0);
            GokuMuiAnimSave.setInt(clazz, "observedWorldLoads", n2);
            GokuMuiAnimSave.setBool(clazz, "groundResolved", true);
            GokuMuiAnimSave.setLong(clazz, "startedAt", introStarted > 0L ? introStarted + l2 : 0L);
            GokuMuiAnimSave.setLong(clazz, "pt2StartedAt", introPt2Started > 0L ? introPt2Started + l2 : 0L);
            GokuMuiAnimSave.setInt(clazz, "groundY", introGroundY);
            GokuMuiAnimSave.setInt(clazz, "fallStartY", introFallStartY);
            GokuMuiAnimSave.setInt(clazz, "worldX", introWorldX);
            GokuMuiAnimSave.setInt(clazz, "worldY", introWorldY);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int getInt(Class clazz, String string) throws Exception {
        return GokuMuiAnimSave.findField(clazz, string).getInt(null);
    }

    private static long getLong(Class clazz, String string) throws Exception {
        return GokuMuiAnimSave.findField(clazz, string).getLong(null);
    }

    private static boolean getBool(Class clazz, String string) throws Exception {
        return GokuMuiAnimSave.findField(clazz, string).getBoolean(null);
    }

    private static void setInt(Class clazz, String string, int n2) throws Exception {
        GokuMuiAnimSave.findField(clazz, string).setInt(null, n2);
    }

    private static void setLong(Class clazz, String string, long l2) throws Exception {
        GokuMuiAnimSave.findField(clazz, string).setLong(null, l2);
    }

    private static void setBool(Class clazz, String string, boolean bl2) throws Exception {
        GokuMuiAnimSave.findField(clazz, string).setBoolean(null, bl2);
    }

    public static synchronized void captureIntro() {
        GokuMuiAnimSave.captureIntroCore(false);
    }

    private static void captureIntroCore(boolean bl2) {
        GokuMuiAnimSave.load();
        if (introDone || !GokuMuiWorldBoss.isAlive()) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (!bl2 && l2 - lastWrite < 850L) {
            return;
        }
        try {
            if (ba.pU != 211 || OfflineZone.current() != 0) {
                return;
            }
            Class<GokuUiZIntro> clazz = GokuUiZIntro.class;
            if (!GokuMuiAnimSave.getBool(clazz, "groundResolved")) {
                return;
            }
            introStarted = GokuMuiAnimSave.getLong(clazz, "startedAt");
            if (introStarted <= 0L) {
                return;
            }
            introPt2Started = GokuMuiAnimSave.getLong(clazz, "pt2StartedAt");
            introGroundY = GokuMuiAnimSave.getInt(clazz, "groundY");
            introFallStartY = GokuMuiAnimSave.getInt(clazz, "fallStartY");
            introWorldX = GokuMuiAnimSave.getInt(clazz, "worldX");
            introWorldY = GokuMuiAnimSave.getInt(clazz, "worldY");
            introProgress = true;
            introLastSavedAt = l2;
            GokuMuiAnimSave.write();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean clock(String string) {
        String string2 = string.toLowerCase();
        if (string2.indexOf("carry") >= 0 || string2.indexOf("accum") >= 0 || string2.indexOf("ticks") >= 0 || string2.indexOf("duration") >= 0) {
            return false;
        }
        return string2.indexOf("at") >= 0 || string2.indexOf("since") >= 0 || string2.indexOf("time") >= 0 || string2.indexOf("until") >= 0 || string2.indexOf("next") >= 0 || string2.indexOf("paused") >= 0 || string2.indexOf("last") >= 0 || string2.indexOf("firstwave") >= 0;
    }

    private static byte tag(Class clazz) {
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
        return 0;
    }

    private static boolean runtimeArray(Field field) {
        String string = field.getName();
        return string.equals("bx") || string.equals("by") || string.equals("fired") || string.equals("hit") || string.equals("burstX") || string.equals("burstY") || string.equals("burstAt") || string.equals("waveStarted") || string.equals("wavePauseAt");
    }

    private static void valueOut(DataOutputStream dataOutputStream, Field field, byte by2) throws Exception {
        if (by2 == 1) {
            dataOutputStream.writeInt(field.getInt(null));
        } else if (by2 == 2) {
            dataOutputStream.writeLong(field.getLong(null));
        } else if (by2 == 3) {
            dataOutputStream.writeBoolean(field.getBoolean(null));
        } else if (by2 == 4) {
            dataOutputStream.writeFloat(field.getFloat(null));
        } else if (by2 == 5) {
            dataOutputStream.writeDouble(field.getDouble(null));
        } else if (by2 == 6) {
            dataOutputStream.writeShort(field.getShort(null));
        } else if (by2 == 7) {
            dataOutputStream.writeByte(field.getByte(null));
        } else if (by2 >= 8) {
            int n2;
            Object object = field.get(null);
            int n3 = n2 = object == null ? 0 : Array.getLength(object);
            if (n2 > 24) {
                n2 = 24;
            }
            dataOutputStream.writeByte(n2);
            for (int i = 0; i < n2; ++i) {
                if (by2 == 8) {
                    dataOutputStream.writeInt(Array.getInt(object, i));
                    continue;
                }
                if (by2 == 9) {
                    dataOutputStream.writeLong(Array.getLong(object, i));
                    continue;
                }
                if (by2 == 10) {
                    dataOutputStream.writeBoolean(Array.getBoolean(object, i));
                    continue;
                }
                if (by2 != 11) continue;
                dataOutputStream.writeFloat(Array.getFloat(object, i));
            }
        }
    }

    private static void valueIn(DataInputStream dataInputStream, Field field, byte by2, long l2) throws Exception {
        if (by2 == 1) {
            field.setInt(null, dataInputStream.readInt());
        } else if (by2 == 2) {
            long l3 = dataInputStream.readLong();
            if (l3 > 0L && GokuMuiAnimSave.clock(field.getName())) {
                l3 += l2;
            }
            field.setLong(null, l3);
        } else if (by2 == 3) {
            field.setBoolean(null, dataInputStream.readBoolean());
        } else if (by2 == 4) {
            field.setFloat(null, dataInputStream.readFloat());
        } else if (by2 == 5) {
            field.setDouble(null, dataInputStream.readDouble());
        } else if (by2 == 6) {
            field.setShort(null, dataInputStream.readShort());
        } else if (by2 == 7) {
            field.setByte(null, dataInputStream.readByte());
        } else if (by2 >= 8) {
            Object object = field.get(null);
            int n2 = dataInputStream.readUnsignedByte();
            for (int i = 0; i < n2; ++i) {
                if (by2 == 8) {
                    int n3 = dataInputStream.readInt();
                    if (object == null || i >= Array.getLength(object)) continue;
                    Array.setInt(object, i, n3);
                    continue;
                }
                if (by2 == 9) {
                    long l4 = dataInputStream.readLong();
                    if (l4 > 0L && GokuMuiAnimSave.clock(field.getName())) {
                        l4 += l2;
                    }
                    if (object == null || i >= Array.getLength(object)) continue;
                    Array.setLong(object, i, l4);
                    continue;
                }
                if (by2 == 10) {
                    boolean bl2 = dataInputStream.readBoolean();
                    if (object == null || i >= Array.getLength(object)) continue;
                    Array.setBoolean(object, i, bl2);
                    continue;
                }
                if (by2 != 11) continue;
                float f = dataInputStream.readFloat();
                if (object == null || i >= Array.getLength(object)) continue;
                Array.setFloat(object, i, f);
            }
        }
    }

    private static byte[] serialize() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            int n2 = 0;
            block2: for (int i = 0; i < TYPES.length; ++i) {
                Class<?> clazz = Class.forName(TYPES[i]);
                Field[] fieldArray = clazz.getDeclaredFields();
                for (int j = 0; j < fieldArray.length; ++j) {
                    Field field = fieldArray[j];
                    int n3 = field.getModifiers();
                    byte by2 = GokuMuiAnimSave.tag(field.getType());
                    if (!Modifier.isStatic(n3) || by2 == 0 || Modifier.isFinal(n3) && (by2 < 8 || !GokuMuiAnimSave.runtimeArray(field))) continue;
                    field.setAccessible(true);
                    dataOutputStream.writeByte(i);
                    dataOutputStream.writeUTF(field.getName());
                    dataOutputStream.writeByte(by2);
                    GokuMuiAnimSave.valueOut(dataOutputStream, field, by2);
                    if (++n2 >= 700) continue block2;
                }
            }
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static Field findField(Class clazz, String string) {
        try {
            Field field = clazz.getDeclaredField(string);
            field.setAccessible(true);
            return field;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean restore(byte[] byArray, c_0 c_02, long l2) {
        try {
            Object object;
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            long l3 = System.currentTimeMillis() - l2;
            if (l3 < 0L) {
                l3 = 0L;
            }
            int n2 = 0;
            while (dataInputStream.available() > 0 && n2++ < 700) {
                int n3 = dataInputStream.readUnsignedByte();
                String string = dataInputStream.readUTF();
                byte by2 = dataInputStream.readByte();
                if (n3 >= TYPES.length) {
                    return false;
                }
                object = Class.forName(TYPES[n3]);
                Field field = GokuMuiAnimSave.findField((Class)object, string);
                if (field == null || GokuMuiAnimSave.tag(field.getType()) != by2) {
                    return false;
                }
                GokuMuiAnimSave.valueIn(dataInputStream, field, by2, l3);
            }
            c_0 c_03 = null;
            try {
                c_03 = DH23Access.player();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            for (int i = 0; i < TYPES.length; ++i) {
                Class<?> clazz = Class.forName(TYPES[i]);
                object = clazz.getDeclaredFields();
                for (int j = 0; j < ((Field[])object).length; ++j) {
                    Field field = object[j];
                    if (!Modifier.isStatic(field.getModifiers())) continue;
                    String string = field.getName().toLowerCase();
                    if (c_0.class.isAssignableFrom(field.getType())) {
                        field.setAccessible(true);
                        field.set(null, string.equals("target") || string.equals("attacker") || string.equals("stunned") || string.equals("impacttarget") ? c_03 : c_02);
                        continue;
                    }
                    if (field.getType() != Object.class || !clazz.getName().equals("patch.GokuUiUltimateClock") || !string.equals("actor")) continue;
                    field.setAccessible(true);
                    field.set(null, c_02);
                }
            }
            Field field = GokuMuiAnimSave.findField(GokuUiBossBridge.class, "placed");
            if (field != null) {
                field.setBoolean(null, true);
            }
            if (havePosition && cachedX >= 48 && cachedX <= 1872 && cachedY >= 40 && cachedY <= 610) {
                GokuUiBossBridge.put(c_02, cachedX, cachedY);
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized void onAttach(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        GokuMuiAnimSave.load();
        GokuMuiAnimSave.migrateFromDurableHp();
        if (!(introDone && GokuMuiWorldBoss.isAlive() && GokuUiBossBridge.ready())) {
            return;
        }
        if (attached == c_02) {
            return;
        }
        attached = c_02;
        if (snapshot != null && snapshot.length > 0 && savedAt > 0L && !GokuMuiAnimSave.restore(snapshot, c_02, savedAt)) {
            snapshot = null;
            havePosition = false;
            savedAt = 0L;
            GokuMuiAnimSave.write();
        }
    }

    public static synchronized void capture(boolean bl2) {
        block9: {
            GokuMuiAnimSave.load();
            if (!introDone) {
                return;
            }
            long l2 = System.currentTimeMillis();
            if (!bl2 && l2 - lastWrite < 850L) {
                return;
            }
            try {
                if (ba.pU != 211 || OfflineZone.current() != 0) {
                    if (bl2) {
                        GokuMuiAnimSave.write();
                    }
                    return;
                }
                Object object = attached;
                if (object instanceof c_0 && DH23Access.hp((c_0)object) > 0L) {
                    c_0 c_02 = (c_0)object;
                    byte[] byArray = GokuMuiAnimSave.serialize();
                    if (byArray != null) {
                        snapshot = byArray;
                        cachedX = DH23Access.x(c_02);
                        cachedY = DH23Access.ypos(c_02);
                        havePosition = true;
                        savedAt = l2;
                    }
                }
                if (bl2 || snapshot != null || introDone) {
                    GokuMuiAnimSave.write();
                }
            }
            catch (Throwable throwable) {
                if (!bl2) break block9;
                GokuMuiAnimSave.write();
            }
        }
    }

    public static synchronized void checkpoint() {
        if (!introDone) {
            GokuMuiAnimSave.captureIntroCore(true);
        } else {
            GokuMuiAnimSave.capture(true);
        }
    }
}

