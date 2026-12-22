/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.c_0;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.DH23Access;
import patch.KKR23Exact;
import patch.KKRDH23;

public final class KKRCombatFix {
    private static final int[] BOSS_ID = new int[]{-77, -78, -79, -80, -81, -82, -83, -84, -85, -86, -87, -92};
    private static c_0 kkrBoss;

    private KKRCombatFix() {
    }

    private static Field field(Object object, String string, Class clazz) throws Exception {
        if (object == null) {
            return null;
        }
        for (Class<?> clazz2 = object.getClass(); clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            Field[] fieldArray = clazz2.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!field.getName().equals(string) || field.getType() != clazz) continue;
                field.setAccessible(true);
                return field;
            }
        }
        return null;
    }

    private static void putLong(Object object, String string, long l2) {
        try {
            Field field = KKRCombatFix.field(object, string, Long.TYPE);
            if (field != null) {
                field.setLong(object, l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long getLong(Object object, String string) {
        try {
            Field field = KKRCombatFix.field(object, string, Long.TYPE);
            return field == null ? 0L : field.getLong(object);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static void putBool(Object object, String string, boolean bl2) {
        try {
            Field field = KKRCombatFix.field(object, string, Boolean.TYPE);
            if (field != null) {
                field.setBoolean(object, bl2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void putObj(Object object, String string, Class clazz, Object object2) {
        try {
            Field field = KKRCombatFix.field(object, string, clazz);
            if (field != null) {
                field.set(object, object2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setByteRaw(Object object, String string, byte by2) {
        try {
            Field field = KKRCombatFix.field(object, string, Byte.TYPE);
            if (field != null) {
                field.setByte(object, by2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int bossRound() {
        int n2 = 0;
        try {
            n2 = KKRDH23.getOpponent() - 1;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 > 11) {
            n2 = 11;
        }
        return n2;
    }

    public static int nativeBossId() {
        return BOSS_ID[KKRCombatFix.bossRound()];
    }

    public static boolean isTournamentBossId(int n2) {
        return KKR23Exact.isTournamentBossId(n2);
    }

    public static boolean isCurrentBoss(c_0 c_02) {
        return c_02 != null && DH23Access.z(c_02) == KKRCombatFix.nativeBossId() && KKRCombatFix.getCIndex(c_02) >= 0;
    }

    private static int getCIndex(c_0 c_02) {
        try {
            Field field = KKRCombatFix.field(c_02, "C", Integer.TYPE);
            return field == null ? -1 : field.getInt(c_02);
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    public static int tournamentBossAllowed(int n2, int n3) {
        return KKR23Exact.tournamentBossAllowed(n2, n3);
    }

    public static void prepareNativeTournamentBoss(c_0 c_02) {
        if (c_02 == null || !KKRCombatFix.isTournamentBossId(DH23Access.z(c_02))) {
            return;
        }
        KKRCombatFix.setByteRaw(c_02, "e", (byte)3);
        DH23Access.setX(c_02, 435);
        DH23Access.setY(c_02, 264);
        DH23Access.setAs(c_02, 264);
        DH23Access.setAlive(c_02, true);
        if (DH23Access.z(c_02) == KKRCombatFix.nativeBossId()) {
            kkrBoss = c_02;
        }
    }

    private static void ensureDescriptorTable() {
        try {
            Class<?> clazz = Class.forName("a.a.d");
            Method method = clazz.getDeclaredMethod("fm", new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object descriptorFor(int n2) {
        try {
            int n3;
            Class<?> clazz = Class.forName("a.a.d");
            Field[] fieldArray = clazz.getDeclaredFields();
            Object object = null;
            for (n3 = 0; n3 < fieldArray.length; ++n3) {
                Class<?> clazz2 = fieldArray[n3].getType();
                if (!clazz2.isArray() || clazz2.getComponentType() == null || !"a.a.d$a".equals(clazz2.getComponentType().getName())) continue;
                fieldArray[n3].setAccessible(true);
                object = fieldArray[n3].get(null);
                break;
            }
            if (object == null) {
                return null;
            }
            n3 = Array.getLength(object);
            for (int i = 0; i < n3; ++i) {
                Field field;
                Object object2 = Array.get(object, i);
                if (object2 == null || (field = KKRCombatFix.field(object2, "vN", Integer.TYPE)) == null || field.getInt(object2) != n2) continue;
                return object2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static boolean spawnDescriptor(Object object) {
        if (object == null) {
            return false;
        }
        try {
            Class<?> clazz = Class.forName("a.a.d");
            Method[] methodArray = clazz.getDeclaredMethods();
            for (int i = 0; i < methodArray.length; ++i) {
                Method method = methodArray[i];
                Class<?>[] classArray = method.getParameterTypes();
                if (!method.getName().equals("c") || classArray.length != 1 || !"a.a.d$a".equals(classArray[0].getName())) continue;
                method.setAccessible(true);
                method.invoke(null, object);
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static c_0 findBot() {
        if (kkrBoss != null && DH23Access.alive(kkrBoss) && KKRCombatFix.isCurrentBoss(kkrBoss)) {
            return kkrBoss;
        }
        try {
            if (am.U == null) {
                return null;
            }
            int n2 = KKRCombatFix.nativeBossId();
            for (int i = am.U.size() - 1; i >= 0; --i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || DH23Access.z(c_02 = (c_0)e2) != n2 || KKRCombatFix.getCIndex(c_02) < 0 || !DH23Access.alive(c_02)) continue;
                kkrBoss = c_02;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void resetCooldowns(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            Field[] fieldArray = c_02.getClass().getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Object object;
                Field field = fieldArray[i];
                field.setAccessible(true);
                Class<?> clazz = field.getType();
                if (clazz.isArray() && clazz.getComponentType() != null && "a.aK".equals(clazz.getComponentType().getName())) {
                    object = field.get(c_02);
                    if (object == null) continue;
                    int n2 = Array.getLength(object);
                    for (int j = 0; j < n2; ++j) {
                        Object object2 = Array.get(object, j);
                        if (object2 == null) continue;
                        KKRCombatFix.putLong(object2, "az", 0L);
                    }
                    continue;
                }
                if (!"a.aK".equals(clazz.getName()) || (object = field.get(c_02)) == null) continue;
                KKRCombatFix.putLong(object, "az", 0L);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void restoreResources(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        long l2 = KKRCombatFix.getLong(c_02, "d");
        long l3 = KKRCombatFix.getLong(c_02, "e");
        if (l2 > 0L) {
            KKRCombatFix.putLong(c_02, "c", l2);
            KKRCombatFix.putLong(c_02, "t", l2);
        }
        if (l3 > 0L) {
            KKRCombatFix.putLong(c_02, "b", l3);
        }
        KKRCombatFix.putBool(c_02, "ab", false);
        DH23Access.setAlive(c_02, true);
    }

    private static void movePlayer(c_0 c_02, int n2, int n3) {
        Field field;
        if (c_02 == null) {
            return;
        }
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        DH23Access.setAs(c_02, n3);
        try {
            field = KKRCombatFix.field(c_02, "g", Integer.TYPE);
            if (field != null) {
                field.setInt(c_02, n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            field = KKRCombatFix.field(c_02, "h", Integer.TYPE);
            if (field != null) {
                field.setInt(c_02, n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            field = KKRCombatFix.field(c_02, "r", Integer.TYPE);
            if (field != null) {
                field.setInt(c_02, 0);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            field = KKRCombatFix.field(c_02, "s", Integer.TYPE);
            if (field != null) {
                field.setInt(c_02, 0);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void restoreRound(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        KKRCombatFix.restoreResources(c_02);
        KKRCombatFix.resetCooldowns(c_02);
        KKRCombatFix.movePlayer(c_02, 335, 264);
        KKRCombatFix.setByteRaw(c_02, "e", (byte)0);
        KKRCombatFix.putObj(c_02, "a", c_0.class, null);
    }

    public static long hpAndPrep(c_0 c_02) {
        return DH23Access.hp(c_02);
    }

    private static void beginFight(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        KKRCombatFix.restoreResources(c_02);
        KKRCombatFix.resetCooldowns(c_02);
        KKRCombatFix.movePlayer(c_02, 335, 264);
        KKRCombatFix.setByteRaw(c_02, "e", (byte)3);
        c_0 c_03 = KKRCombatFix.findBot();
        if (c_03 != null) {
            KKRCombatFix.putObj(c_02, "a", c_0.class, c_03);
        }
        try {
            Class<?> clazz = Class.forName("a.am");
            Object object = null;
            Method[] methodArray = clazz.getDeclaredMethods();
            for (int i = 0; i < methodArray.length; ++i) {
                Method method = methodArray[i];
                if (!method.getName().equals("a") || method.getParameterTypes().length != 0 || method.getReturnType() != clazz) continue;
                method.setAccessible(true);
                object = method.invoke(null, new Object[0]);
                break;
            }
            if (object != null) {
                Method method = clazz.getMethod("cZ", new Class[0]);
                method.invoke(object, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean spawnKKRBoss() {
        return KKR23Exact.spawnMainBoss();
    }

    public static void removeKKRBoss() {
        try {
            if (am.U != null) {
                for (int i = am.U.size() - 1; i >= 0; --i) {
                    c_0 c_02;
                    Object e2 = am.U.elementAt(i);
                    if (!(e2 instanceof c_0) || !KKRCombatFix.isTournamentBossId(DH23Access.z(c_02 = (c_0)e2))) continue;
                    am.U.a(c_02);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        kkrBoss = null;
    }

    public static void setByteField(Object object, String string, byte by2) {
        c_0 c_02;
        if (object == null || string == null) {
            return;
        }
        if (object instanceof c_0 && "e".equals(string) && KKRCombatFix.isTournamentBossId(DH23Access.z((c_0)object))) {
            KKRCombatFix.setByteRaw(object, string, (byte)3);
            return;
        }
        KKRCombatFix.setByteRaw(object, string, by2);
        if (by2 == 3 && "e".equals(string) && object instanceof c_0 && KKRDH23.isRuntimeActive() && object == (c_02 = DH23Access.player())) {
            KKRCombatFix.beginFight((c_0)object);
        }
    }
}

