/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Hashtable;
import patch.BillVegetaEgoSave;
import patch.BillVegetaUltraEgoBoss;
import patch.DH23Access;
import patch.OfflineZone;
import patch.WorldBossNativeClock;

public final class EgoCerealAuto {
    private static final int MAP = 212;
    private static final int ZONE = 0;
    private static final long MAX_HP = 10000000000L;
    private static final Class STATE = BillVegetaEgoSave.class;
    private static final Hashtable fieldCache = new Hashtable();
    private static long lastRegistrationCheckAt;

    private EgoCerealAuto() {
    }

    private static Field stateField(String string) throws Exception {
        Field field = (Field)fieldCache.get(string);
        if (field == null) {
            field = STATE.getDeclaredField(string);
            field.setAccessible(true);
            fieldCache.put(string, field);
        }
        return field;
    }

    private static void writeSavedState(boolean bl2) throws Exception {
        EgoCerealAuto.stateField("known").setBoolean(null, true);
        EgoCerealAuto.stateField("alive").setBoolean(null, true);
        EgoCerealAuto.stateField("zone").setInt(null, 0);
        if (bl2) {
            EgoCerealAuto.stateField("hp").setLong(null, 10000000000L);
            EgoCerealAuto.stateField("respawnAt").setLong(null, 0L);
            EgoCerealAuto.stateField("x").setInt(null, -1);
            EgoCerealAuto.stateField("y").setInt(null, -1);
            EgoCerealAuto.stateField("shieldEndsAt").setLong(null, 0L);
            EgoCerealAuto.stateField("nextShieldAt").setLong(null, 0L);
        }
        EgoCerealAuto.stateField("restorePending").setBoolean(null, true);
        EgoCerealAuto.stateField("dirty").setBoolean(null, true);
        Method method = STATE.getDeclaredMethod("save", Boolean.TYPE);
        method.setAccessible(true);
        method.invoke(null, Boolean.TRUE);
    }

    private static void ensureNativeTemplate() {
        long l2 = System.currentTimeMillis();
        if (lastRegistrationCheckAt != 0L && l2 - lastRegistrationCheckAt >= 0L && l2 - lastRegistrationCheckAt < 2500L) {
            return;
        }
        lastRegistrationCheckAt = l2;
        try {
            Method method = BillVegetaUltraEgoBoss.class.getDeclaredMethod("ensureRegistered", new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void hideOutsideCerealZero() {
        try {
            Class<BillVegetaUltraEgoBoss> clazz = BillVegetaUltraEgoBoss.class;
            Field field = clazz.getDeclaredField("active");
            field.setAccessible(true);
            if (field.getBoolean(null)) {
                field.setBoolean(null, false);
                Field field2 = clazz.getDeclaredField("actor");
                field2.setAccessible(true);
                field2.set(null, null);
                Field field3 = clazz.getDeclaredField("placed");
                field3.setAccessible(true);
                field3.setBoolean(null, false);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean beforeTick() {
        boolean bl2 = BillVegetaEgoSave.beforeTick();
        try {
            if (DH23Access.player() == null) {
                return true;
            }
            EgoCerealAuto.ensureNativeTemplate();
            boolean bl3 = EgoCerealAuto.stateField("known").getBoolean(null);
            boolean bl4 = EgoCerealAuto.stateField("alive").getBoolean(null);
            int n2 = EgoCerealAuto.stateField("zone").getInt(null);
            long l2 = EgoCerealAuto.stateField("respawnAt").getLong(null);
            if (bl4 && n2 != 0) {
                EgoCerealAuto.writeSavedState(false);
                bl2 = BillVegetaEgoSave.beforeTick();
            }
            if (ba.pU != 212 || OfflineZone.current() != 0) {
                EgoCerealAuto.hideOutsideCerealZero();
                return true;
            }
            if (!bl3 || !bl4) {
                long l3 = WorldBossNativeClock.nowMillis();
                if (bl3 && l2 > l3) {
                    return true;
                }
                EgoCerealAuto.writeSavedState(true);
                bl2 = BillVegetaEgoSave.beforeTick();
            }
            return bl2;
        }
        catch (Throwable throwable) {
            return bl2;
        }
    }
}

