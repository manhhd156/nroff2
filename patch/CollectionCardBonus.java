/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.I;
import a.a.d_0;
import a.aK;
import a.c_0;
import a.p;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Vector;
import patch.BrolyZCard505;
import patch.CollectionActorSession;
import patch.CollectionFragmentSystem;
import patch.CollectionPowerGuard;
import patch.CollectionRuntimeGuard;
import patch.EgoAuraGate;
import patch.GiftCodeClaimStore;
import patch.PlayerScope;

public final class CollectionCardBonus {
    private static final int COUNT = 20;
    private static final String LAST_KEY_PREFIX = "col_last_";
    private static boolean bound;
    private static Method ensureLoaded;
    private static Field equippedField;
    private static byte[] beforeEq;
    private static long[] order;
    private static long orderSeq;
    private static boolean lastLoaded;
    private static int lastUsed;
    private static Class statsClass;
    private static Method statsManagerGet;
    private static Field statsManagerPlayer;
    private static Method recalcMethod;
    private static Field stMaxHp;
    private static Field stMaxKi;
    private static Field stDamage;
    private static Field stArmor;
    private static Field stCrit;
    private static Field stReduce;
    private static Field stSpeed;
    private static Field stCurHp;
    private static Field stCurKi;
    private static Field stHpRegen30;
    private static Field stKiRegen30;
    private static Field panelMainList;
    private static Field panelFilteredList;

    private CollectionCardBonus() {
    }

    private static void bind() {
        Class<?> clazz;
        if (CollectionRuntimeGuard.skipBoundInit()) {
            return;
        }
        bound = true;
        try {
            clazz = Class.forName("patch.CollectionOffline");
            ensureLoaded = clazz.getDeclaredMethod("ensureLoaded", new Class[0]);
            ensureLoaded.setAccessible(true);
            equippedField = clazz.getDeclaredField("equipped");
            equippedField.setAccessible(true);
        }
        catch (Throwable throwable) {
            ensureLoaded = null;
            equippedField = null;
        }
        try {
            statsClass = Class.forName("a.a.H");
            clazz = Class.forName("a.a.r");
            statsManagerGet = clazz.getDeclaredMethod("a", new Class[0]);
            statsManagerGet.setAccessible(true);
            statsManagerPlayer = clazz.getDeclaredField("b");
            statsManagerPlayer.setAccessible(true);
            Class<?> clazz2 = Class.forName("a.a.x");
            recalcMethod = clazz2.getDeclaredMethod("p", statsClass);
            recalcMethod.setAccessible(true);
            stMaxHp = statsClass.getDeclaredField("xH");
            stMaxHp.setAccessible(true);
            stMaxKi = statsClass.getDeclaredField("xI");
            stMaxKi.setAccessible(true);
            stDamage = statsClass.getDeclaredField("vR");
            stDamage.setAccessible(true);
            stArmor = statsClass.getDeclaredField("xD");
            stArmor.setAccessible(true);
            stCrit = statsClass.getDeclaredField("xE");
            stCrit.setAccessible(true);
            stReduce = statsClass.getDeclaredField("xK");
            stReduce.setAccessible(true);
            stHpRegen30 = statsClass.getDeclaredField("xL");
            stHpRegen30.setAccessible(true);
            stKiRegen30 = statsClass.getDeclaredField("xM");
            stKiRegen30.setAccessible(true);
            stSpeed = statsClass.getDeclaredField("ye");
            stSpeed.setAccessible(true);
            stCurHp = statsClass.getDeclaredField("xF");
            stCurHp.setAccessible(true);
            stCurKi = statsClass.getDeclaredField("xG");
            stCurKi.setAccessible(true);
        }
        catch (Throwable throwable) {
            statsClass = null;
            statsManagerGet = null;
            statsManagerPlayer = null;
            recalcMethod = null;
            stCurKi = null;
            stCurHp = null;
            stSpeed = null;
            stReduce = null;
            stCrit = null;
            stArmor = null;
            stDamage = null;
            stMaxKi = null;
            stMaxHp = null;
            stKiRegen30 = null;
            stHpRegen30 = null;
        }
        try {
            panelMainList = p.class.getDeclaredField("m");
            panelMainList.setAccessible(true);
            panelFilteredList = p.class.getDeclaredField("n");
            panelFilteredList.setAccessible(true);
        }
        catch (Throwable throwable) {
            panelMainList = null;
            panelFilteredList = null;
        }
    }

    private static byte[] equipped() {
        try {
            CollectionActorSession.syncAndBindBonus();
            if (ensureLoaded == null || equippedField == null) {
                return null;
            }
            ensureLoaded.invoke(null, new Object[0]);
            return (byte[])equippedField.get(null);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static String lastKey() {
        String string = "none";
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (string == null) {
            string = "none";
        }
        return LAST_KEY_PREFIX + Integer.toHexString(string.hashCode());
    }

    private static void loadLast() {
        if (lastLoaded) {
            return;
        }
        lastLoaded = true;
        try {
            byte[] byArray = GiftCodeClaimStore.a(CollectionCardBonus.lastKey());
            if (byArray != null && byArray.length > 0) {
                int n2 = byArray[0] & 0xFF;
                lastUsed = n2 == 255 ? -1 : n2;
            }
        }
        catch (Throwable throwable) {
            lastUsed = -1;
        }
    }

    private static void saveLast() {
        try {
            GiftCodeClaimStore.a(CollectionCardBonus.lastKey(), new byte[]{(byte)(lastUsed < 0 ? 255 : lastUsed)});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void beforeHandle() {
        byte[] byArray = CollectionCardBonus.equipped();
        if (byArray == null) {
            beforeEq = null;
            return;
        }
        int n2 = byArray.length < 21 ? byArray.length : 21;
        beforeEq = new byte[n2];
        System.arraycopy(byArray, 0, beforeEq, 0, n2);
        CollectionCardBonus.loadLast();
    }

    public static void afterHandle() {
        int n2;
        byte[] byArray = CollectionCardBonus.equipped();
        if (byArray == null || beforeEq == null) {
            return;
        }
        int n3 = byArray.length < beforeEq.length ? byArray.length : beforeEq.length;
        boolean bl2 = false;
        for (int i = 0; i < n3; ++i) {
            int n4 = beforeEq[i] != 0 ? 1 : 0;
            int n5 = n2 = byArray[i] != 0 ? 1 : 0;
            if (n4 != n2) {
                bl2 = true;
            }
            if (n4 != 0 || n2 == 0) continue;
            CollectionCardBonus.order[i] = ++orderSeq;
            lastUsed = i;
            CollectionCardBonus.saveLast();
            EgoAuraGate.onCollectionCardUsed();
        }
        if (lastUsed >= 0 && (lastUsed >= byArray.length || byArray[lastUsed] == 0)) {
            long l2 = -1L;
            n2 = -1;
            for (int i = 0; i < n3; ++i) {
                if (byArray[i] == 0 || order[i] <= l2) continue;
                l2 = order[i];
                n2 = i;
            }
            lastUsed = n2;
            CollectionCardBonus.saveLast();
        }
        beforeEq = null;
        if (bl2) {
            CollectionCardBonus.refreshPlayerStats();
            CollectionCardBonus.refreshOpenPanel(byArray);
        }
    }

    public static int lastEquippedIndex() {
        CollectionCardBonus.loadLast();
        byte[] byArray = CollectionCardBonus.equipped();
        if (byArray == null) {
            return -1;
        }
        if (lastUsed >= 0 && lastUsed < byArray.length && byArray[lastUsed] != 0) {
            return lastUsed;
        }
        int n2 = -1;
        for (int i = 0; i < byArray.length && i < 21; ++i) {
            if (byArray[i] == 0) continue;
            n2 = i;
        }
        if (n2 >= 0) {
            lastUsed = n2;
            CollectionCardBonus.saveLast();
        }
        return n2;
    }

    private static boolean activeTier(int n2, int n3) {
        int n4;
        try {
            n4 = CollectionFragmentSystem.level(n2);
        }
        catch (Throwable throwable) {
            return false;
        }
        if (n4 <= 0) {
            return false;
        }
        if (n3 == 0) {
            return true;
        }
        byte[] byArray = CollectionCardBonus.equipped();
        return byArray != null && n2 < byArray.length && byArray[n2] != 0 && n4 >= n3;
    }

    private static int sumOption(int n2) {
        int n3 = 0;
        if (n2 == 6) {
            if (CollectionCardBonus.activeTier(0, 0)) {
                n3 += 10;
            }
            if (CollectionCardBonus.activeTier(0, 1)) {
                n3 += 15;
            }
            if (CollectionCardBonus.activeTier(0, 2)) {
                n3 += 25;
            }
        }
        if (n2 == 7) {
            if (CollectionCardBonus.activeTier(1, 0)) {
                n3 += 10;
            }
            if (CollectionCardBonus.activeTier(1, 1)) {
                n3 += 15;
            }
            if (CollectionCardBonus.activeTier(1, 2)) {
                n3 += 25;
            }
        }
        if (n2 == 0) {
            if (CollectionCardBonus.activeTier(2, 0)) {
                ++n3;
            }
            if (CollectionCardBonus.activeTier(2, 1)) {
                n3 += 3;
            }
            if (CollectionCardBonus.activeTier(2, 2)) {
                n3 += 5;
            }
        }
        if (n2 == 6) {
            if (CollectionCardBonus.activeTier(3, 0)) {
                n3 += 15;
            }
            if (CollectionCardBonus.activeTier(3, 1)) {
                n3 += 25;
            }
            if (CollectionCardBonus.activeTier(3, 2)) {
                n3 += 50;
            }
        }
        if (n2 == 7) {
            if (CollectionCardBonus.activeTier(4, 0)) {
                n3 += 15;
            }
            if (CollectionCardBonus.activeTier(4, 1)) {
                n3 += 25;
            }
            if (CollectionCardBonus.activeTier(4, 2)) {
                n3 += 50;
            }
        }
        if (n2 == 0) {
            if (CollectionCardBonus.activeTier(5, 0)) {
                n3 += 3;
            }
            if (CollectionCardBonus.activeTier(5, 1)) {
                n3 += 5;
            }
            if (CollectionCardBonus.activeTier(5, 2)) {
                n3 += 7;
            }
        }
        if (n2 == 27) {
            if (CollectionCardBonus.activeTier(6, 0)) {
                ++n3;
            }
            if (CollectionCardBonus.activeTier(6, 1)) {
                n3 += 3;
            }
            if (CollectionCardBonus.activeTier(6, 2)) {
                n3 += 5;
            }
        }
        if (n2 == 28) {
            if (CollectionCardBonus.activeTier(7, 0)) {
                ++n3;
            }
            if (CollectionCardBonus.activeTier(7, 1)) {
                n3 += 3;
            }
            if (CollectionCardBonus.activeTier(7, 2)) {
                n3 += 5;
            }
        }
        if (n2 == 47) {
            if (CollectionCardBonus.activeTier(8, 0)) {
                n3 += 5;
            }
            if (CollectionCardBonus.activeTier(8, 1)) {
                n3 += 10;
            }
            if (CollectionCardBonus.activeTier(8, 2)) {
                n3 += 15;
            }
        }
        if (n2 == 7 && CollectionCardBonus.activeTier(9, 0)) {
            n3 += 30;
        }
        if (n2 == 0 && CollectionCardBonus.activeTier(9, 1)) {
            n3 += 5;
        }
        if (n2 == 6 && CollectionCardBonus.activeTier(9, 2)) {
            n3 += 50;
        }
        if (n2 == 6 && CollectionCardBonus.activeTier(10, 0)) {
            n3 += 30;
        }
        if (n2 == 7 && CollectionCardBonus.activeTier(10, 1)) {
            n3 += 50;
        }
        if (n2 == 0 && CollectionCardBonus.activeTier(10, 2)) {
            n3 += 5;
        }
        if (n2 == 0 && CollectionCardBonus.activeTier(11, 0)) {
            n3 += 5;
        }
        if (n2 == 7 && CollectionCardBonus.activeTier(11, 1)) {
            n3 += 30;
        }
        if (n2 == 6 && CollectionCardBonus.activeTier(11, 2)) {
            n3 += 50;
        }
        if (n2 == 47 && CollectionCardBonus.activeTier(12, 0)) {
            n3 += 15;
        }
        if (n2 == 0 && CollectionCardBonus.activeTier(12, 1)) {
            n3 += 15;
        }
        if (n2 == 47 && CollectionCardBonus.activeTier(12, 2)) {
            n3 += 50;
        }
        if (n2 == 7 && CollectionCardBonus.activeTier(13, 0)) {
            n3 += 100;
        }
        if (n2 == 114 && CollectionCardBonus.activeTier(13, 1)) {
            ++n3;
        }
        if (n2 == 114 && CollectionCardBonus.activeTier(13, 2)) {
            ++n3;
        }
        if (n2 == 6 && CollectionCardBonus.activeTier(14, 0)) {
            n3 += 100;
        }
        if (n2 == 0 && CollectionCardBonus.activeTier(14, 1)) {
            n3 += 20;
        }
        if (n2 == 0 && CollectionCardBonus.activeTier(14, 2)) {
            n3 += 20;
        }
        if (n2 == 175) {
            if (CollectionCardBonus.activeTier(15, 0)) {
                n3 += 5;
            }
            if (CollectionCardBonus.activeTier(15, 1)) {
                n3 += 8;
            }
            if (CollectionCardBonus.activeTier(15, 2)) {
                n3 += 11;
            }
        }
        if (n2 == 50) {
            if (CollectionCardBonus.activeTier(16, 0)) {
                ++n3;
            }
            if (CollectionCardBonus.activeTier(16, 1)) {
                n3 += 2;
            }
            if (CollectionCardBonus.activeTier(16, 2)) {
                n3 += 3;
            }
        }
        if (n2 == 77 && CollectionCardBonus.activeTier(17, 0)) {
            ++n3;
        }
        if (n2 == 14 && CollectionCardBonus.activeTier(17, 1)) {
            ++n3;
        }
        if (n2 == 14 && CollectionCardBonus.activeTier(17, 2)) {
            n3 += 2;
        }
        if (n2 == 50 && CollectionCardBonus.activeTier(18, 0)) {
            ++n3;
        }
        if (n2 == 50 && CollectionCardBonus.activeTier(18, 1)) {
            n3 += 4;
        }
        if (n2 == 14 && CollectionCardBonus.activeTier(18, 2)) {
            n3 += 5;
        }
        if (n2 == 77 && CollectionCardBonus.activeTier(18, 3)) {
            n3 += 10;
        }
        if (n2 == 103 && CollectionCardBonus.activeTier(18, 3)) {
            n3 += 5;
        }
        if (n2 == 94 && CollectionCardBonus.activeTier(18, 3)) {
            n3 += 3;
        }
        return (n3 += CollectionCardBonus.blackRoseSum(n2)) + BrolyZCard505.bonusForOption(n2);
    }

    private static Object currentStats() {
        try {
            CollectionCardBonus.bind();
            if (statsManagerGet == null || statsManagerPlayer == null) {
                return null;
            }
            Object object = statsManagerGet.invoke(null, new Object[0]);
            return object == null ? null : statsManagerPlayer.get(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static int gi(Field field, Object object) throws Exception {
        return field == null ? 0 : field.getInt(object);
    }

    private static void si(Field field, Object object, int n2) throws Exception {
        if (field != null) {
            field.setInt(object, n2);
        }
    }

    private static int satAdd(int n2, int n3) {
        long l2 = (long)n2 + (long)n3;
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (l2 < Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        return (int)l2;
    }

    private static int addPctInt(int n2, int n3) {
        long l2 = n2;
        if ((l2 += l2 * (long)n3 / 100L) > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (l2 < 0L) {
            return 0;
        }
        return (int)l2;
    }

    public static void applyPostStats(Object object) {
        try {
            if (object == null || object != CollectionCardBonus.currentStats()) {
                return;
            }
            int n2 = CollectionCardBonus.sumOption(6);
            int n3 = CollectionCardBonus.sumOption(77);
            int n4 = CollectionCardBonus.sumOption(7);
            int n5 = CollectionCardBonus.sumOption(103);
            int n6 = CollectionCardBonus.sumOption(0);
            int n7 = CollectionCardBonus.sumOption(50);
            int n8 = CollectionCardBonus.sumOption(47);
            int n9 = CollectionCardBonus.sumOption(14);
            int n10 = CollectionCardBonus.sumOption(94);
            int n11 = CollectionCardBonus.sumOption(114);
            int n12 = CollectionCardBonus.sumOption(126);
            int n13 = CollectionCardBonus.sumOption(125);
            CollectionCardBonus.si(stMaxHp, object, CollectionCardBonus.addPctInt(CollectionCardBonus.satAdd(CollectionCardBonus.gi(stMaxHp, object), n2), n3));
            CollectionCardBonus.si(stMaxKi, object, CollectionCardBonus.addPctInt(CollectionCardBonus.satAdd(CollectionCardBonus.gi(stMaxKi, object), n4), n5));
            CollectionCardBonus.si(stDamage, object, CollectionCardBonus.addPctInt(CollectionCardBonus.satAdd(CollectionCardBonus.gi(stDamage, object), n6), n7));
            CollectionCardBonus.si(stArmor, object, CollectionCardBonus.satAdd(CollectionCardBonus.gi(stArmor, object), n8));
            int n14 = CollectionCardBonus.gi(stCrit, object) + n9;
            if (n14 > 100) {
                n14 = 100;
            }
            if (n14 < 0) {
                n14 = 0;
            }
            CollectionCardBonus.si(stCrit, object, n14);
            int n15 = CollectionCardBonus.gi(stReduce, object) + n10;
            if (n15 > 86) {
                n15 = 86;
            }
            if (n15 < 0) {
                n15 = 0;
            }
            CollectionCardBonus.si(stReduce, object, n15);
            int n16 = CollectionCardBonus.gi(stHpRegen30, object) + n12;
            if (n16 > 100) {
                n16 = 100;
            }
            if (n16 < 0) {
                n16 = 0;
            }
            CollectionCardBonus.si(stHpRegen30, object, n16);
            int n17 = CollectionCardBonus.gi(stKiRegen30, object) + n13;
            if (n17 > 100) {
                n17 = 100;
            }
            if (n17 < 0) {
                n17 = 0;
            }
            CollectionCardBonus.si(stKiRegen30, object, n17);
            if (n11 != 0) {
                int n18 = CollectionCardBonus.addPctInt(CollectionCardBonus.gi(stSpeed, object), n11);
                if (n18 < 1) {
                    n18 = 1;
                }
                if (n18 > 127) {
                    n18 = 127;
                }
                CollectionCardBonus.si(stSpeed, object, n18);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static int blindReductionPct() {
        return CollectionCardBonus.sumOption(175);
    }

    public static void regen30s(Object object) {
    }

    public static void refreshPlayerStats() {
        try {
            Object object = CollectionCardBonus.currentStats();
            if (object != null && recalcMethod != null) {
                CollectionPowerGuard.invokeFullRefresh(recalcMethod, null, new Object[]{object});
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void refreshVector(Object object, byte[] byArray) {
        if (!(object instanceof Vector) || byArray == null) {
            return;
        }
        try {
            Vector vector = (Vector)object;
            for (int i = 0; i < vector.size(); ++i) {
                Object e2 = vector.elementAt(i);
                if (!(e2 instanceof I)) continue;
                I i2 = (I)e2;
                int n2 = i2.fs - 1;
                if (n2 < 0 || n2 >= 21 || n2 >= byArray.length) continue;
                int n3 = 0;
                try {
                    n3 = CollectionFragmentSystem.level(n2);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                i2.H = (byte)n3;
                i2.I = byArray[n2];
                try {
                    CollectionFragmentSystem.applyCard(i2, n2);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                try {
                    i2.aG();
                    continue;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void refreshOpenPanel(byte[] byArray) {
        try {
            CollectionCardBonus.bind();
            if (panelMainList != null) {
                CollectionCardBonus.refreshVector(panelMainList.get(null), byArray);
            }
            if (panelFilteredList != null) {
                CollectionCardBonus.refreshVector(panelFilteredList.get(null), byArray);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        order = new long[21];
        lastUsed = -1;
    }

    private static int blackRoseSum(int n2) {
        int n3 = 0;
        if (n2 == 50) {
            if (CollectionCardBonus.activeTier(19, 1)) {
                n3 += 4;
            }
            if (CollectionCardBonus.activeTier(19, 3)) {
                n3 += 6;
            }
        } else if (n2 == 14) {
            if (CollectionCardBonus.activeTier(19, 2)) {
                n3 += 5;
            }
            if (CollectionCardBonus.activeTier(19, 3)) {
                n3 += 3;
            }
        } else if (n2 == 103 && CollectionCardBonus.activeTier(19, 3)) {
            n3 += 8;
        }
        if (n2 == 50) {
            if (CollectionCardBonus.activeTier(20, 3)) {
                n3 += 5;
            }
            if (CollectionCardBonus.activeTier(20, 2)) {
                n3 += 4;
            }
            if (CollectionCardBonus.activeTier(20, 1)) {
                n3 += 2;
            }
        }
        return n3;
    }

    public static long applyBlackRoseBossDamage(long l2, c_0 c_02) {
        if (l2 <= 0L || !d_0.d(c_02) || !CollectionCardBonus.activeTier(19, 0)) {
            return l2;
        }
        long l3 = l2 / 10L;
        if (Long.MAX_VALUE - l3 < l2) {
            return Long.MAX_VALUE;
        }
        return l2 + l3;
    }

    public static long applyBeastCriticalDamage(long l2) {
        if (l2 > 0L && CollectionCardBonus.activeTier(20, 3)) {
            return CollectionCardBonus.addPercentLong(l2, 4);
        }
        return l2;
    }

    private static long addPercentLong(long l2, int n2) {
        long l3 = l2 + l2 * (long)n2 / 100L;
        if (l3 < l2) {
            return Long.MAX_VALUE;
        }
        return l3;
    }

    private static boolean isBeastKame(aK aK2) {
        String string;
        return aK2 != null && ((string = aK2.gZ) != null || aK2.a != null && ((string = aK2.a.H) != null || (string = aK2.a.I) != null)) && string.toLowerCase().indexOf("kame") >= 0;
    }

    private static boolean beastLowHp() {
        Object object = CollectionCardBonus.currentStats();
        if (object != null) {
            int n2 = CollectionCardBonus.gi(stCurHp, object);
            int n3 = CollectionCardBonus.gi(stMaxHp, object);
            if (n3 > 0 && (long)n2 * 2L <= (long)n3) {
                return true;
            }
        }
        return false;
    }

    public static long applyBeastKameDamage(long l2, aK aK2) {
        if (l2 > 0L && CollectionCardBonus.isBeastKame(aK2)) {
            int n2 = 0;
            if (CollectionCardBonus.activeTier(20, 0) && CollectionCardBonus.beastLowHp()) {
                n2 += 8;
            }
            if (CollectionCardBonus.activeTier(20, 3)) {
                n2 += 8;
            }
            if (n2 > 0) {
                return CollectionCardBonus.addPercentLong(l2, n2);
            }
        }
        return l2;
    }
}

