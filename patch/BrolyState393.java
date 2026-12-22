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
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BrolyWorldBoss214;
import patch.DH23Access;
import patch.PlayerScope;
import patch.Store;

public final class BrolyState393 {
    private static final int MAGIC = 1112683321;
    private static final int VERSION = 1;
    private static final long POSITION_WRITE_MS = 1000L;
    private static final String[] CLASSES = new String[]{"patch.BrolyLight214", "patch.BrolyLight214", "patch.BrolyLight214", "patch.BrolyLight214", "patch.BrolyFlight214", "patch.BrolyFlight214", "patch.BrolyFlight214", "patch.BrolyMedium214", "patch.BrolyMedium214", "patch.BrolyMedium214", "patch.BrolyHeavy214", "patch.BrolyHeavy214", "patch.BrolyHeavy214", "patch.BrolySpecial214", "patch.BrolySpecial214", "patch.BrolySpecial214", "patch.BrolyGiganticCharge362", "patch.BrolyGiganticCharge362", "patch.BrolyGiganticFury363", "patch.BrolyGiganticFury363", "patch.BrolyGiganticHeave369", "patch.BrolyGiganticHeave369", "patch.BrolyGiganticImpact374", "patch.BrolyGiganticImpact374", "patch.BrolyMeteorShower381", "patch.BrolyMeteorShower381", "patch.BrolyRagingQuake386", "patch.BrolyRagingQuake386", "patch.BrolySparking214", "patch.BrolySparking214", "patch.BrolyUltimate389", "patch.BrolyUltimate389"};
    private static final String[] FIELDS = new String[]{"completedCount", "previous", "repeated", "restUntil", "completedAirLights", "completedAirTotal", "airLightRestUntil", "lightStreak", "nextVariant", "restUntil", "lightStreak", "nextVariant", "restUntil", "cooldownUntil", "lightsAtLastSpecial", "lightsAtLastEraser", "cooldownUntil", "lightsAtLastUse", "cooldownUntil", "lightsAtLastUse", "cooldownUntil", "lightAtLastUse", "cooldownUntil", "lightLastUse", "cooldownUntil", "lightAtLastUse", "cooldownUntil", "lightsAtLastUse", "cooldownUntil", "lightsAtLastUse", "cooldownUntil", "lightsAtLastUse"};
    private static final String[] RESET_CLASSES = new String[]{"patch.BrolyLight214", "patch.BrolyMedium214", "patch.BrolyHeavy214", "patch.BrolyFlight214", "patch.BrolySpecial214", "patch.BrolyGiganticCharge362", "patch.BrolyGiganticFury363", "patch.BrolyGiganticHeave369", "patch.BrolyGiganticImpact374", "patch.BrolyMeteorShower381", "patch.BrolyRagingQuake386", "patch.BrolySparking214", "patch.BrolyUltimate389"};
    private static Field[] skillFields;
    private static Field defeatedField;
    private static Field respawnField;
    private static Field everSpawnedField;
    private static Field actorAnchorX;
    private static Field actorAnchorY;
    private static String owner;
    private static String key;
    private static boolean known;
    private static boolean defeated;
    private static boolean everSpawned;
    private static boolean validPosition;
    private static boolean hasSkillRecord;
    private static boolean worldRestored;
    private static long respawnAt;
    private static int x;
    private static int y;
    private static long[] skillValues;
    private static long lastWritten;
    private static c_0 boundActor;

    private BrolyState393() {
    }

    private static Field field(String string, String string2) throws Exception {
        Field field = Class.forName(string).getDeclaredField(string2);
        field.setAccessible(true);
        return field;
    }

    private static void prepareWorld() throws Exception {
        if (defeatedField == null) {
            defeatedField = BrolyState393.field("patch.BrolyWorldBoss214", "defeated");
            respawnField = BrolyState393.field("patch.BrolyWorldBoss214", "respawnAt");
            everSpawnedField = BrolyState393.field("patch.BrolyWorldBoss214", "everSpawned");
        }
    }

    private static void prepareSkills() {
        if (skillFields != null) {
            return;
        }
        Field[] fieldArray = new Field[FIELDS.length];
        for (int i = 0; i < fieldArray.length; ++i) {
            try {
                fieldArray[i] = BrolyState393.field(CLASSES[i], FIELDS[i]);
                continue;
            }
            catch (Throwable throwable) {
                fieldArray[i] = null;
            }
        }
        skillFields = fieldArray;
    }

    private static long readNumber(Field field) {
        if (field == null) {
            return 0L;
        }
        try {
            if (field.getType() == Long.TYPE) {
                return field.getLong(null);
            }
            return field.getInt(null);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static void writeNumber(Field field, long l2) {
        if (field == null) {
            return;
        }
        try {
            if (field.getType() == Long.TYPE) {
                field.setLong(null, l2);
            } else {
                field.setInt(null, (int)l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void loadScope() {
        String string;
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string = "none";
        }
        if (string == null) {
            string = "none";
        }
        if (string.equals(owner)) {
            return;
        }
        owner = string;
        key = "brlystate_" + Integer.toHexString(string.hashCode());
        known = false;
        defeated = false;
        everSpawned = false;
        validPosition = false;
        hasSkillRecord = false;
        worldRestored = false;
        respawnAt = 0L;
        x = 0;
        y = 0;
        boundActor = null;
        lastWritten = 0L;
        skillValues = new long[FIELDS.length];
        try {
            byte[] byArray = Store.read(key);
            if (byArray == null) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1112683321 || dataInputStream.readInt() != 1) {
                return;
            }
            boolean bl2 = dataInputStream.readBoolean();
            boolean bl3 = dataInputStream.readBoolean();
            boolean bl4 = dataInputStream.readBoolean();
            boolean bl5 = dataInputStream.readBoolean();
            long l2 = dataInputStream.readLong();
            int n2 = dataInputStream.readInt();
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readInt();
            if (n4 != FIELDS.length || dataInputStream.available() != n4 * 8) {
                return;
            }
            long[] lArray = new long[n4];
            for (int i = 0; i < n4; ++i) {
                lArray[i] = dataInputStream.readLong();
            }
            if (!bl2 || l2 < 0L || n2 < 0 || n2 > 1920 || n3 < 0 || n3 > 720) {
                return;
            }
            known = true;
            defeated = bl3;
            everSpawned = bl4;
            validPosition = bl5;
            respawnAt = l2;
            x = n2;
            y = n3;
            skillValues = lArray;
            hasSkillRecord = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void save() {
        if (key == null) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(40 + FIELDS.length * 8);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1112683321);
            dataOutputStream.writeInt(1);
            dataOutputStream.writeBoolean(known);
            dataOutputStream.writeBoolean(defeated);
            dataOutputStream.writeBoolean(everSpawned);
            dataOutputStream.writeBoolean(validPosition);
            dataOutputStream.writeLong(respawnAt);
            dataOutputStream.writeInt(x);
            dataOutputStream.writeInt(y);
            dataOutputStream.writeInt(FIELDS.length);
            for (int i = 0; i < skillValues.length; ++i) {
                dataOutputStream.writeLong(skillValues[i]);
            }
            dataOutputStream.flush();
            Store.write(key, byteArrayOutputStream.toByteArray());
            lastWritten = System.currentTimeMillis();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void beforeTick() {
        BrolyState393.loadScope();
        if (worldRestored) {
            return;
        }
        worldRestored = true;
        try {
            BrolyState393.prepareWorld();
            defeatedField.setBoolean(null, defeated);
            respawnField.setLong(null, respawnAt);
            everSpawnedField.setBoolean(null, everSpawned);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void onActorBound(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        BrolyState393.beforeTick();
        if (boundActor == c_02) {
            return;
        }
        boundActor = c_02;
        if (hasSkillRecord && !defeated) {
            BrolyState393.prepareSkills();
            for (int i = 0; i < skillFields.length; ++i) {
                BrolyState393.writeNumber(skillFields[i], skillValues[i]);
            }
        }
        if (validPosition && !defeated) {
            try {
                DH23Access.setX(c_02, x);
                DH23Access.setY(c_02, y);
                if (actorAnchorX == null) {
                    actorAnchorX = BrolyState393.field("a.c", "g");
                }
                if (actorAnchorY == null) {
                    actorAnchorY = BrolyState393.field("a.c", "h");
                }
                actorAnchorX.setInt(c_02, x);
                actorAnchorY.setInt(c_02, y);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static synchronized void onDeath() {
        BrolyState393.beforeTick();
        known = true;
        defeated = true;
        validPosition = false;
        boundActor = null;
        try {
            BrolyState393.prepareWorld();
            respawnAt = respawnField.getLong(null);
            everSpawned = everSpawnedField.getBoolean(null);
        }
        catch (Throwable throwable) {
            respawnAt = System.currentTimeMillis() + 1800000L;
        }
        for (int i = 0; i < RESET_CLASSES.length; ++i) {
            try {
                Method method = Class.forName(RESET_CLASSES[i]).getMethod("reset", new Class[0]);
                method.invoke(null, new Object[0]);
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        skillValues = new long[FIELDS.length];
        hasSkillRecord = true;
        BrolyState393.save();
    }

    public static synchronized void onNativeDamage(c_0 c_02) {
        if (c_02 == null || DH23Access.hp(c_02) > 0L) {
            return;
        }
        BrolyState393.beforeTick();
        if (defeated) {
            return;
        }
        known = true;
        defeated = true;
        everSpawned = true;
        respawnAt = System.currentTimeMillis() + 1800000L;
        validPosition = false;
        skillValues = new long[FIELDS.length];
        hasSkillRecord = true;
        BrolyState393.save();
    }

    public static synchronized void afterTick() {
        int n2;
        BrolyState393.beforeTick();
        if (ba.pU != 214) {
            return;
        }
        boolean bl2 = !known;
        boolean bl3 = false;
        known = true;
        try {
            BrolyState393.prepareWorld();
            boolean bl4 = defeatedField.getBoolean(null);
            long l2 = respawnField.getLong(null);
            n2 = everSpawnedField.getBoolean(null);
            if (bl4 != defeated || l2 != respawnAt || n2 != everSpawned) {
                bl2 = true;
            }
            defeated = bl4;
            respawnAt = l2;
            everSpawned = n2;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        c_0 c_02 = BrolyWorldBoss214.actorForHud();
        if (c_02 != null && !defeated) {
            if (c_02 != boundActor) {
                BrolyState393.onActorBound(c_02);
            }
            int n3 = DH23Access.x(c_02);
            int n4 = DH23Access.ypos(c_02);
            if (n3 >= 0 && n3 <= 1920 && n4 >= 0 && n4 <= 720) {
                if (!validPosition || n3 != x || n4 != y) {
                    bl3 = true;
                }
                x = n3;
                y = n4;
                validPosition = true;
            }
            BrolyState393.prepareSkills();
            for (n2 = 0; n2 < skillFields.length; ++n2) {
                long l3;
                if (skillFields[n2] == null || (l3 = BrolyState393.readNumber(skillFields[n2])) == skillValues[n2]) continue;
                BrolyState393.skillValues[n2] = l3;
                bl2 = true;
            }
            hasSkillRecord = true;
        }
        if (bl2 || bl3 && System.currentTimeMillis() - lastWritten >= 1000L) {
            BrolyState393.save();
        }
    }

    static {
        skillValues = new long[FIELDS.length];
    }
}

