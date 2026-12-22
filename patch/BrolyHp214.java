/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import patch.BrolyState393;
import patch.BrolyWorldBoss214;
import patch.DH23Access;
import patch.PlayerScope;
import patch.Store;

public final class BrolyHp214 {
    private static final int BROLY_ID = -30214;
    private static final long MAX_HP = 10000000000L;
    private static final long BROKEN_NATIVE_HP = 10000000L;
    private static final byte[] MAGIC = new byte[]{66, 72, 80, 50};
    private static final byte[] OLD_MAGIC = new byte[]{66, 72, 80, 49};
    private static String owner;
    private static String key;
    private static long savedHp;
    private static boolean dirty;
    private static long lastWrite;
    private static c_0 boundActor;
    private static Field targetableField;

    private BrolyHp214() {
    }

    private static void load() {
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
        if (dirty) {
            BrolyHp214.save();
        }
        owner = string;
        key = "brlyhp_" + Integer.toHexString(string.hashCode());
        savedHp = 10000000000L;
        dirty = false;
        lastWrite = 0L;
        boundActor = null;
        try {
            int n2;
            byte[] byArray = Store.read(key);
            if (byArray == null || byArray.length != 12) {
                return;
            }
            boolean bl2 = true;
            for (n2 = 0; n2 < 4; ++n2) {
                if (byArray[n2] == OLD_MAGIC[n2]) continue;
                bl2 = false;
            }
            if (!bl2) {
                for (n2 = 0; n2 < 4; ++n2) {
                    if (byArray[n2] == MAGIC[n2]) continue;
                    return;
                }
            }
            long l2 = 0L;
            for (int i = 4; i < 12; ++i) {
                l2 = l2 << 8 | (long)byArray[i] & 0xFFL;
            }
            if (l2 > 0L && l2 <= 10000000000L) {
                if (bl2 && l2 <= 10000000L) {
                    savedHp = 10000000000L;
                    dirty = true;
                    BrolyHp214.save();
                } else {
                    savedHp = l2;
                }
            }
        }
        catch (Throwable throwable) {
            savedHp = 10000000000L;
        }
    }

    private static void save() {
        if (key == null) {
            return;
        }
        try {
            int n2;
            byte[] byArray = new byte[12];
            for (n2 = 0; n2 < 4; ++n2) {
                byArray[n2] = MAGIC[n2];
            }
            for (n2 = 0; n2 < 8; ++n2) {
                byArray[4 + n2] = (byte)(savedHp >>> 56 - 8 * n2);
            }
            Store.write(key, byArray);
            dirty = false;
            lastWrite = System.currentTimeMillis();
        }
        catch (Throwable throwable) {
            dirty = true;
        }
    }

    private static boolean broly(c_0 c_02) {
        return c_02 != null && DH23Access.z(c_02) == -30214;
    }

    private static void ensureTargetable(c_0 c_02) {
        try {
            if (targetableField == null) {
                Field[] fieldArray = c_02.getClass().getDeclaredFields();
                for (int i = 0; i < fieldArray.length; ++i) {
                    if (!"k".equals(fieldArray[i].getName()) || fieldArray[i].getType() != Boolean.TYPE) continue;
                    fieldArray[i].setAccessible(true);
                    targetableField = fieldArray[i];
                    break;
                }
            }
            if (targetableField != null) {
                targetableField.setBoolean(c_02, true);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void onActorSpawn(c_0 c_02) {
        if (!BrolyHp214.broly(c_02)) {
            return;
        }
        BrolyHp214.load();
        if (c_02 == boundActor) {
            return;
        }
        boundActor = c_02;
        try {
            Field field = BrolyWorldBoss214.class.getDeclaredField("nativeTemplate");
            field.setAccessible(true);
            Object object = field.get(null);
            if (object != null) {
                Field field2 = object.getClass().getDeclaredField("B");
                field2.setAccessible(true);
                field2.setLong(object, 10000000000L);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        DH23Access.setMaxHp(c_02, 10000000000L);
        DH23Access.setT(c_02, 10000000000L);
        DH23Access.setHp(c_02, savedHp);
        BrolyHp214.ensureTargetable(c_02);
    }

    public static synchronized void onActorDamaged(c_0 c_02) {
        if (!BrolyHp214.broly(c_02)) {
            return;
        }
        BrolyHp214.load();
        if (boundActor != c_02) {
            return;
        }
        long l2 = DH23Access.hp(c_02);
        if (l2 < 0L) {
            l2 = 0L;
        }
        if (l2 > 10000000000L) {
            l2 = 10000000000L;
        }
        if (l2 == savedHp) {
            return;
        }
        savedHp = l2;
        dirty = true;
        BrolyState393.onNativeDamage(c_02);
        BrolyHp214.save();
    }

    public static synchronized void onTick(c_0 c_02) {
        if (!BrolyHp214.broly(c_02)) {
            return;
        }
        BrolyHp214.load();
        if (boundActor != c_02) {
            return;
        }
        BrolyHp214.ensureTargetable(c_02);
        long l2 = DH23Access.hp(c_02);
        if (l2 == 10000000L && savedHp > 10000000L) {
            DH23Access.setHp(c_02, savedHp);
            l2 = savedHp;
        }
        if (l2 < 0L) {
            l2 = 0L;
        }
        if (l2 > 10000000000L) {
            l2 = 10000000000L;
        }
        if (l2 != savedHp) {
            savedHp = l2;
            dirty = true;
        }
        if (dirty && System.currentTimeMillis() - lastWrite >= 750L) {
            BrolyHp214.save();
        }
    }

    public static synchronized void onBossDefeated() {
        BrolyHp214.load();
        savedHp = 10000000000L;
        boundActor = null;
        dirty = true;
        BrolyHp214.save();
    }

    static {
        savedHp = 10000000000L;
    }
}

