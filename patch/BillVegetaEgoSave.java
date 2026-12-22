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
import patch.BillVegetaUltraEgoBoss;
import patch.BossStateStorage;
import patch.DH23Access;
import patch.OfflineZone;
import patch.PlayerScope;
import patch.WorldBossNativeClock;

public final class BillVegetaEgoSave {
    private static final String BASE = "vego1";
    private static final int MAGIC = 1447380815;
    private static final int VERSION = 1;
    private static final long MAX_HP = 10000000000L;
    private static final long RESPAWN_MS = 1800000L;
    private static final int MAP = 154;
    private static final int BOSS = -30402;
    private static String currentKey;
    private static boolean known;
    private static boolean alive;
    private static int zone;
    private static long hp;
    private static long respawnAt;
    private static int x;
    private static int y;
    private static long shieldEndsAt;
    private static long nextShieldAt;
    private static long lastWritten;
    private static boolean dirty;
    private static boolean restorePending;
    private static Field activeField;
    private static Field zoneField;
    private static Field remainingField;
    private static Field actorField;
    private static Field placedField;
    private static Field lastRegistryField;
    private static Field shieldEndsField;
    private static Field nextShieldField;

    private BillVegetaEgoSave() {
    }

    private static Field field(String string) throws Exception {
        Field field = BillVegetaUltraEgoBoss.class.getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static void fields() throws Exception {
        if (activeField != null) {
            return;
        }
        activeField = BillVegetaEgoSave.field("active");
        zoneField = BillVegetaEgoSave.field("zone");
        remainingField = BillVegetaEgoSave.field("remaining");
        actorField = BillVegetaEgoSave.field("actor");
        placedField = BillVegetaEgoSave.field("placed");
        lastRegistryField = BillVegetaEgoSave.field("lastRegistryCheckAt");
        shieldEndsField = BillVegetaEgoSave.field("shieldEndsAt");
        nextShieldField = BillVegetaEgoSave.field("nextShieldAt");
    }

    private static long now() {
        try {
            return WorldBossNativeClock.nowMillis();
        }
        catch (Throwable throwable) {
            return System.currentTimeMillis();
        }
    }

    private static String key() {
        try {
            return PlayerScope.key(BASE);
        }
        catch (Throwable throwable) {
            return BASE;
        }
    }

    private static void clear() {
        known = false;
        alive = false;
        zone = -1;
        hp = 10000000000L;
        respawnAt = 0L;
        x = -1;
        y = -1;
        shieldEndsAt = 0L;
        nextShieldAt = 0L;
        lastWritten = 0L;
        dirty = false;
        restorePending = false;
    }

    private static void load() {
        String string = BillVegetaEgoSave.key();
        if (string.equals(currentKey)) {
            return;
        }
        if (currentKey != null && dirty) {
            BillVegetaEgoSave.save(true);
        }
        currentKey = string;
        BillVegetaEgoSave.clear();
        try {
            BillVegetaEgoSave.fields();
            activeField.setBoolean(null, false);
            actorField.set(null, null);
            placedField.setBoolean(null, false);
            zoneField.setInt(null, -1);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            byte[] byArray = BossStateStorage.read(string);
            if (byArray == null || byArray.length < 43) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1447380815 || dataInputStream.readInt() != 1) {
                return;
            }
            boolean bl2 = dataInputStream.readBoolean();
            int n2 = dataInputStream.readInt();
            long l2 = dataInputStream.readLong();
            long l3 = dataInputStream.readLong();
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readInt();
            long l4 = dataInputStream.readLong();
            long l5 = dataInputStream.readLong();
            dataInputStream.close();
            if (bl2 && (n2 < 0 || n2 > 100 || l2 <= 0L || l2 > 10000000000L)) {
                return;
            }
            known = true;
            alive = bl2;
            zone = bl2 ? n2 : -1;
            hp = bl2 ? l2 : 0L;
            respawnAt = bl2 ? 0L : Math.max(0L, l3);
            x = n3;
            y = n4;
            shieldEndsAt = l4;
            nextShieldAt = l5;
        }
        catch (Throwable throwable) {
            BillVegetaEgoSave.clear();
        }
    }

    private static void save(boolean bl2) {
        if (currentKey == null || !known) {
            return;
        }
        long l2 = BillVegetaEgoSave.now();
        if (!(bl2 || dirty && l2 - lastWritten >= 3000L)) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1447380815);
            dataOutputStream.writeInt(1);
            dataOutputStream.writeBoolean(alive);
            dataOutputStream.writeInt(zone);
            dataOutputStream.writeLong(hp);
            dataOutputStream.writeLong(respawnAt);
            dataOutputStream.writeInt(x);
            dataOutputStream.writeInt(y);
            dataOutputStream.writeLong(shieldEndsAt);
            dataOutputStream.writeLong(nextShieldAt);
            dataOutputStream.flush();
            BossStateStorage.write(currentKey, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            lastWritten = l2;
            dirty = false;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean selected(int n2, int n3, int n4) {
        return n2 == 55 && n3 == 154 && n4 == 2;
    }

    private static boolean liveFields() {
        try {
            BillVegetaEgoSave.fields();
            return activeField.getBoolean(null);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void restoreFields() {
        if (!alive) {
            return;
        }
        try {
            BillVegetaEgoSave.fields();
            if (!activeField.getBoolean(null) || zoneField.getInt(null) != zone) {
                activeField.setBoolean(null, true);
                zoneField.setInt(null, zone);
                remainingField.setLong(null, hp);
                actorField.set(null, null);
                placedField.setBoolean(null, false);
                lastRegistryField.setLong(null, 0L);
                shieldEndsField.setLong(null, shieldEndsAt);
                nextShieldField.setLong(null, nextShieldAt);
                restorePending = true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean beforeChallenge(int n2, int n3, int n4) {
        if (!BillVegetaEgoSave.selected(n2, n3, n4)) {
            return false;
        }
        if (DH23Access.player() == null) {
            return false;
        }
        BillVegetaEgoSave.load();
        long l2 = BillVegetaEgoSave.now();
        if (!alive && respawnAt > l2) {
            long l3 = (respawnAt - l2 + 999L) / 1000L;
            DH23Access.message("Vegeta Ultra Ego h\u1ed3i sinh sau " + l3 / 60L + " ph\u00fat " + l3 % 60L + " gi\u00e2y.");
            return true;
        }
        if (alive) {
            BillVegetaEgoSave.restoreFields();
        }
        return false;
    }

    public static synchronized void afterChallenge(int n2, int n3, int n4, boolean bl2) {
        if (!BillVegetaEgoSave.selected(n2, n3, n4) || !bl2 || DH23Access.player() == null) {
            return;
        }
        BillVegetaEgoSave.load();
        if (alive) {
            return;
        }
        if (!BillVegetaEgoSave.liveFields()) {
            return;
        }
        try {
            BillVegetaEgoSave.fields();
            int n5 = zoneField.getInt(null);
            long l2 = remainingField.getLong(null);
            if (n5 < 0 || l2 <= 0L) {
                return;
            }
            known = true;
            alive = true;
            zone = n5;
            hp = Math.min(10000000000L, l2);
            respawnAt = 0L;
            y = -1;
            x = -1;
            shieldEndsAt = 0L;
            nextShieldAt = 0L;
            dirty = true;
            BillVegetaEgoSave.save(true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean beforeTick() {
        if (DH23Access.player() == null) {
            return true;
        }
        BillVegetaEgoSave.load();
        if (!alive) {
            return true;
        }
        if (ba.pU != 212 || OfflineZone.current() != zone) {
            if (dirty) {
                BillVegetaEgoSave.save(true);
            }
            return true;
        }
        BillVegetaEgoSave.restoreFields();
        return false;
    }

    public static synchronized void afterTick() {
        if (!alive || !known) {
            return;
        }
        try {
            BillVegetaEgoSave.fields();
            if (!activeField.getBoolean(null)) {
                if (remainingField.getLong(null) <= 0L) {
                    BillVegetaEgoSave.markDead();
                }
                return;
            }
            Object object = actorField.get(null);
            long l2 = remainingField.getLong(null);
            if (object instanceof c_0) {
                long l3;
                c_0 c_02 = (c_0)object;
                if (restorePending) {
                    if (x >= 0 && y >= 0) {
                        DH23Access.setX(c_02, x);
                        DH23Access.setY(c_02, y);
                    }
                    shieldEndsField.setLong(null, shieldEndsAt);
                    nextShieldField.setLong(null, nextShieldAt);
                    restorePending = false;
                }
                if ((l3 = DH23Access.hp(c_02)) >= 0L && l3 <= 10000000000L) {
                    l2 = l3;
                }
                int n2 = DH23Access.x(c_02);
                int n3 = DH23Access.ypos(c_02);
                if (n2 != x || n3 != y) {
                    x = n2;
                    y = n3;
                    dirty = true;
                }
            }
            if (l2 <= 0L) {
                BillVegetaEgoSave.markDead();
                return;
            }
            if (l2 <= 10000000000L && l2 != hp) {
                hp = l2;
                dirty = true;
            }
            long l4 = shieldEndsField.getLong(null);
            long l5 = nextShieldField.getLong(null);
            if (l4 != shieldEndsAt || l5 != nextShieldAt) {
                shieldEndsAt = l4;
                nextShieldAt = l5;
                dirty = true;
            }
            BillVegetaEgoSave.save(false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void markDead() {
        if (known && !alive) {
            return;
        }
        known = true;
        alive = false;
        hp = 0L;
        zone = -1;
        y = -1;
        x = -1;
        nextShieldAt = 0L;
        shieldEndsAt = 0L;
        respawnAt = BillVegetaEgoSave.now() + 1800000L;
        dirty = true;
        BillVegetaEgoSave.save(true);
    }

    public static synchronized void onDead(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            if (DH23Access.z(c_02) != -30402) {
                return;
            }
        }
        catch (Throwable throwable) {
            return;
        }
        if (DH23Access.player() == null) {
            return;
        }
        BillVegetaEgoSave.load();
        BillVegetaEgoSave.markDead();
    }

    public static synchronized void flush() {
        if (DH23Access.player() != null) {
            BillVegetaEgoSave.load();
            BillVegetaEgoSave.save(true);
        }
    }

    static {
        zone = -1;
        hp = 10000000000L;
        x = -1;
        y = -1;
    }
}

