/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.DH23Access;
import patch.EgoBossLoot;
import patch.EgoIntroSaveMux;
import patch.EgoIntroTickMux;
import patch.OfflineZone;

public final class BillVegetaUltraEgoBoss {
    public static final int BOSS_ID = -30402;
    public static final int MAP = 154;
    public static final long HP = 10000000000L;
    public static final long ARMOR = 5000L;
    private static final long HP_STEP = 500000000L;
    private static boolean active;
    private static int zone;
    private static c_0 actor;
    private static long remaining;
    private static int lastStage;
    private static boolean placed;
    private static long lastRegistryCheckAt;
    private static final long SHIELD_DURATION_MS = 30000L;
    private static final long SHIELD_PERIOD_MS = 90000L;
    private static final long SHIELD_INITIAL_DELAY_MS = 4000L;
    private static long shieldEndsAt;
    private static long nextShieldAt;
    private static Field shieldFlagField;

    private BillVegetaUltraEgoBoss() {
    }

    private static synchronized boolean oz$onNpcSelect(int n2, int n3, int n4) {
        if (n2 != 55 || n3 != 154 || n4 != 2) {
            return false;
        }
        if (active && remaining > 0L) {
            DH23Access.message("Vegeta Ultra Ego \u0111ang ch\u1edd th\u00e1ch \u0111\u1ea5u!");
            return true;
        }
        if (DH23Access.player() == null) {
            return true;
        }
        int n5 = OfflineZone.current();
        if (n5 < 0) {
            return true;
        }
        zone = n5;
        active = true;
        placed = false;
        actor = null;
        remaining = 10000000000L;
        lastStage = -1;
        shieldEndsAt = 0L;
        nextShieldAt = 0L;
        BillVegetaUltraEgoBoss.ensureRegistered();
        lastRegistryCheckAt = System.currentTimeMillis();
        DH23Access.message("Vegeta Ultra Ego \u0111\u00e3 nh\u1eadn l\u1eddi th\u00e1ch \u0111\u1ea5u!");
        return true;
    }

    public static synchronized int allowed(int n2, int n3) {
        if (n2 != -30402) {
            return -1;
        }
        if (!active || n3 != 212 || ba.pU != 212) {
            return 0;
        }
        return OfflineZone.current() == zone ? 1 : 0;
    }

    public static synchronized boolean filterAllowed(boolean bl2, int n2, int n3) {
        int n4 = BillVegetaUltraEgoBoss.allowed(n2, n3);
        return n4 < 0 ? bl2 : n4 == 1;
    }

    private static synchronized void oz$tick() {
        c_0 c_02;
        c_0 c_03;
        long l2;
        if (!active) {
            return;
        }
        if (ba.pU != 212 || OfflineZone.current() != zone) {
            if (actor != null) {
                BillVegetaUltraEgoBoss.setNativeShield(actor, false);
            }
            BillVegetaUltraEgoBoss.resetShield();
            active = false;
            actor = null;
            placed = false;
            return;
        }
        if (actor == null && (l2 = System.currentTimeMillis()) - lastRegistryCheckAt >= 2000L) {
            lastRegistryCheckAt = l2;
            BillVegetaUltraEgoBoss.ensureRegistered();
        }
        if ((c_03 = BillVegetaUltraEgoBoss.find()) == null) {
            if (actor != null) {
                BillVegetaUltraEgoBoss.setNativeShield(actor, false);
            }
            actor = null;
            BillVegetaUltraEgoBoss.resetShield();
            return;
        }
        if (actor != c_03) {
            if (actor != null) {
                BillVegetaUltraEgoBoss.setNativeShield(actor, false);
            }
            actor = c_03;
            BillVegetaUltraEgoBoss.resetShield();
            nextShieldAt = System.currentTimeMillis() + 4000L;
            placed = false;
            DH23Access.setMaxHp(c_03, 10000000000L);
            DH23Access.setT(c_03, 10000000000L);
            DH23Access.setHp(c_03, remaining > 0L ? remaining : 10000000000L);
            DH23Access.setName(c_03, "Vegeta Ultra Ego");
            DH23Access.setHead(c_03, 2102);
            DH23Access.setBody(c_03, 2103);
            DH23Access.setLeg(c_03, 2104);
            BillVegetaUltraEgoBoss.setArmor(c_03);
        }
        if (!placed && (c_02 = DH23Access.player()) != null) {
            int n2 = DH23Access.x(c_02);
            int n3 = DH23Access.ypos(c_02);
            int n4 = n2 < 450 ? 75 : -75;
            DH23Access.setX(c_03, Math.max(40, n2 + n4));
            DH23Access.setY(c_03, n3);
            DH23Access.setDir(c_03, n4 > 0 ? -1 : 1);
            placed = true;
        }
        long l3 = System.currentTimeMillis();
        if (nextShieldAt > 0L && l3 >= nextShieldAt && DH23Access.hp(c_03) > 0L) {
            shieldEndsAt = l3 + 30000L;
            nextShieldAt = l3 + 90000L;
        }
        BillVegetaUltraEgoBoss.setNativeShield(c_03, shieldEndsAt > l3 && DH23Access.hp(c_03) > 0L);
        long l4 = DH23Access.hp(c_03);
        if (l4 >= 0L && l4 <= 10000000000L) {
            remaining = l4;
            int n5 = BillVegetaUltraEgoBoss.stageFor(l4);
            if (n5 != lastStage) {
                lastStage = n5;
            }
            if (l4 == 0L) {
                BillVegetaUltraEgoBoss.setNativeShield(c_03, false);
                BillVegetaUltraEgoBoss.resetShield();
                active = false;
            }
        }
    }

    private static int stageFor(long l2) {
        long l3 = 10000000000L - Math.max(0L, Math.min(10000000000L, l2));
        return (int)Math.min(9L, l3 / 500000000L);
    }

    public static synchronized long adjustIncomingDamage(long l2, c_0 c_02) {
        if (l2 <= 0L || !active || c_02 == null || DH23Access.z(c_02) != -30402) {
            return l2;
        }
        BillVegetaUltraEgoBoss.setArmor(c_02);
        long l3 = DH23Access.hp(c_02);
        if (l3 >= 0L && l3 <= 10000000000L) {
            remaining = l3;
        }
        long l4 = Math.max(1L, l2 - 5000L);
        int n2 = BillVegetaUltraEgoBoss.stageFor(remaining);
        for (int i = 0; i < n2; ++i) {
            l4 = Math.max(1L, l4 * 85L / 100L);
        }
        if (c_02 == actor && shieldEndsAt > System.currentTimeMillis()) {
            l4 = Math.max(1L, l4 * 0L / 100L);
        }
        return Math.max(1L, l4);
    }

    public static long adjustOutgoingDamage(long l2, int n2) {
        if (n2 != -30402) {
            return l2;
        }
        return 200000L + 10000L * ((10000000000L - Math.max(0L, Math.min(10000000000L, remaining))) / 100000000L);
    }

    private static synchronized void oz$onDead(c_0 c_02) {
        if (c_02 != null && DH23Access.z(c_02) == -30402) {
            BillVegetaUltraEgoBoss.setNativeShield(c_02, false);
            BillVegetaUltraEgoBoss.resetShield();
            active = false;
            remaining = 0L;
            actor = null;
            placed = false;
            zone = -1;
        }
    }

    private static void resetShield() {
        shieldEndsAt = 0L;
        nextShieldAt = 0L;
    }

    private static Field nativeShieldFlag() {
        if (shieldFlagField != null) {
            return shieldFlagField;
        }
        try {
            Field[] fieldArray = c_0.class.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"ad".equals(field.getName()) || field.getType() != Boolean.TYPE) continue;
                field.setAccessible(true);
                shieldFlagField = field;
                break;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return shieldFlagField;
    }

    private static void setNativeShield(c_0 c_02, boolean bl2) {
        if (c_02 == null) {
            return;
        }
        try {
            Field field = BillVegetaUltraEgoBoss.nativeShieldFlag();
            if (field == null) {
                return;
            }
            if (field.getBoolean(c_02) == bl2) {
                return;
            }
            c_02.ac();
            if (bl2) {
                field.setBoolean(c_02, true);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static c_0 find() {
        try {
            O o = am.U;
            if (o == null) {
                return null;
            }
            int n2 = o.size();
            for (int i = 0; i < n2; ++i) {
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof c_0) || DH23Access.z((c_0)e2) != -30402) continue;
                return (c_0)e2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void setArmor(c_0 c_02) {
        try {
            Field[] fieldArray = c_0.class.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"g".equals(field.getName()) || field.getType() != Long.TYPE) continue;
                field.setAccessible(true);
                field.setLong(c_02, 5000L);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensureRegistered() {
        try {
            Object[] objectArray;
            Object object;
            Class<?> clazz = Class.forName("a.a.d");
            Method method = clazz.getDeclaredMethod("fm", new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
            Field field = clazz.getDeclaredField("a");
            field.setAccessible(true);
            Object[] objectArray2 = (Object[])field.get(null);
            if (objectArray2 == null) {
                return;
            }
            Object object2 = null;
            for (int i = 0; i < objectArray2.length; ++i) {
                object = objectArray2[i];
                if (object == null) continue;
                objectArray = object.getClass().getDeclaredField("vN");
                objectArray.setAccessible(true);
                if (objectArray.getInt(object) != -30402) continue;
                object2 = object;
                break;
            }
            if (object2 == null) {
                Class[] classArray = new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE};
                object = clazz.getDeclaredMethod("a", classArray);
                ((Method)object).setAccessible(true);
                objectArray = new Object[]{-9999, -9999, -30402, 0, 212, 2, "Vegeta Ultra Ego", 2102, 2103, 2104, 10000000000L, 200000, 212};
                ((Method)object).invoke(null, objectArray);
                objectArray2 = (Object[])field.get(null);
                for (int i = 0; i < objectArray2.length; ++i) {
                    Object object3 = objectArray2[i];
                    if (object3 == null) continue;
                    Field field2 = object3.getClass().getDeclaredField("vN");
                    field2.setAccessible(true);
                    if (field2.getInt(object3) != -30402) continue;
                    object2 = object3;
                    break;
                }
            }
            if (object2 != null) {
                Field field3 = object2.getClass().getDeclaredField("F");
                field3.setAccessible(true);
                object = new int[][]{{1, 7, 900, 100}, {3, 7, 1300, 100}, {0, 7, 850, 100}};
                field3.set(object2, object);
                objectArray = object2.getClass().getDeclaredField("h");
                objectArray.setAccessible(true);
                Object object4 = objectArray.get(object2);
                if (!(object4 instanceof long[]) || ((long[])object4).length != ((Object)object).length) {
                    objectArray.set(object2, new long[((Object)object).length]);
                }
            }
        }
        catch (Throwable throwable) {
            System.out.println("Bill Ultra Ego registration: " + throwable);
        }
    }

    static {
        zone = -1;
        remaining = 10000000000L;
        lastStage = -1;
    }

    public static synchronized void tick() {
        if (EgoIntroTickMux.beforeTick()) {
            return;
        }
        BillVegetaUltraEgoBoss.oz$tick();
        EgoIntroSaveMux.afterTick();
    }

    public static synchronized boolean onNpcSelect(int n2, int n3, int n4) {
        return false;
    }

    public static synchronized void onDead(c_0 c_02) {
        BillVegetaUltraEgoBoss.oz$onDead(c_02);
        EgoBossLoot.onBossDead(c_02);
        EgoIntroSaveMux.onDead(c_02);
    }
}

