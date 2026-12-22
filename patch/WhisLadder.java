/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.a.H;
import a.a.x;
import a.am;
import a.az_0;
import a.ba;
import a.bv_0;
import a.c_0;
import a.o_0;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import patch.BeastExitGuard;
import patch.BillCerealExitNpc;
import patch.BillVegetaUltraEgoBoss;
import patch.DH23Access;
import patch.KKRBridge;
import patch.KarinBridge;
import patch.KarinCombatBridge;
import patch.NpcSelectRT;
import patch.OfflineZone;
import patch.PlayerScope;
import patch.Store;
import patch.WhisMenuAdapter;
import patch.WhisReturnNpc;

public final class WhisLadder {
    private static final int NPC = 56;
    private static final int MAP = 154;
    private static final int BOSS = -30556;
    private static final String SCOPE = "whis_ladder_scope_v1";
    private static final String SAVE = "whis_ladder_level_v1";
    private static int next = 1;
    private static boolean loaded;
    private static c_0 opponent;
    private static int fighting;
    private static int fightZone;
    private static long lastAttack;
    private static long lastMove;
    private static long nf$lastAnim;
    private static int nf$pose;
    private static bv_0 hiddenWhisNpc;
    private static O hiddenWhisOwner;
    private static int hiddenWhisIndex;

    private WhisLadder() {
    }

    private static void load() {
        if (!loaded || PlayerScope.changed(SCOPE)) {
            WhisLadder.clear(false);
            loaded = true;
            next = 1;
            try {
                byte[] byArray = Store.read(PlayerScope.key(SAVE));
                if (byArray != null && byArray.length >= 1) {
                    next = byArray[0] & 0xFF;
                }
            }
            catch (Throwable throwable) {
                next = 1;
            }
            if (next < 1 || next > 101) {
                next = 1;
            }
        }
    }

    private static void save() {
        try {
            String string = PlayerScope.key(SAVE);
            Store.write(string, new byte[]{(byte)next});
            byte[] byArray = Store.read(string);
            if (byArray == null || byArray.length != 1 || (byArray[0] & 0xFF) != next) {
                DH23Access.message("Khong the luu cap Whis: kiem tra bo nho emulator");
            }
            return;
        }
        catch (Throwable throwable) {
            DH23Access.message("Khong the luu cap Whis: kiem tra bo nho emulator");
            return;
        }
    }

    public static synchronized int nextLevel() {
        WhisLadder.load();
        return next > 100 ? 100 : next;
    }

    public static long hpAt(int n2) {
        if (n2 < 1) {
            n2 = 1;
        }
        if (n2 > 100) {
            n2 = 100;
        }
        if (n2 == 1) {
            return 550000L;
        }
        long l2 = n2 - 1;
        long l3 = 550000L + 499450000L * l2 * l2 / 9801L;
        long l4 = l3 < 4000000L ? 50000L : (l3 < 100000000L ? 500000L : 5000000L);
        return (l3 + l4 / 2L) / l4 * l4;
    }

    public static long attackAt(int n2) {
        if (n2 < 1) {
            n2 = 1;
        }
        if (n2 > 100) {
            n2 = 100;
        }
        return 10000L + 1000L * (long)(n2 - 1);
    }

    public static synchronized String label() {
        WhisLadder.load();
        return next > 100 ? "[LV:100 MAX]" : "[LV:" + next + "]";
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean onNpcSelectPacket(byte[] byArray) {
        if (WhisMenuAdapter.handleLearnPacket(byArray)) {
            return true;
        }
        if (byArray != null && byArray.length >= 3) {
            int n2 = (byArray[0] & 0xFF) << 8 | byArray[1] & 0xFF;
            int n3 = byArray[2] & 0xFF;
            if (n2 == 56 && ba.pU == 154 && n3 == 3) {
                Class<WhisLadder> clazz = WhisLadder.class;
                synchronized (WhisLadder.class) {
                    WhisLadder.start();
                    // ** MonitorExit[var3_3] (shouldn't be in output)
                    return true;
                }
            }
        }
        return NpcSelectRT.onNpcSelectPacket(byArray);
    }

    private static void start() {
        WhisLadder.nativeStart();
    }

    private static void clear(boolean bl2) {
        WhisLadder.restoreWhisNpc();
        c_0 c_02 = opponent;
        opponent = null;
        fighting = 0;
        fightZone = -1;
        lastAttack = 0L;
        lastMove = 0L;
        try {
            if (c_02 != null && am.U != null) {
                am.U.removeElement(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (bl2) {
            DH23Access.message("Tran Whis ket thuc. Cap thach dau giu nguyen.");
        }
    }

    private static void win() {
        int n2 = fighting;
        if (n2 == 0) {
            return;
        }
        WhisLadder.clear(false);
        if (next == n2 && next <= 100) {
            ++next;
            WhisLadder.save();
            if (n2 == 100) {
                WhisLadder.refreshLv100Reward();
                DH23Access.message("Da thang Whis LV100: +3% HP, +3% KI, +3% suc danh vinh vien!");
            }
        }
        if (next > 100) {
            DH23Access.message("Da hoan thanh thach dau Whis LV100!");
        } else {
            DH23Access.message("Thang Whis LV" + n2 + "! Mo khoa [LV:" + next + "]");
        }
    }

    public static synchronized void onDeadAndEgo(c_0 c_02) {
        BillVegetaUltraEgoBoss.onDead(c_02);
        if (opponent != null && c_02 == opponent) {
            WhisLadder.win();
        }
    }

    public static void tickAndEgo() {
        BillCerealExitNpc.tick();
        BeastExitGuard.tick();
        WhisReturnNpc.tick();
        BillVegetaUltraEgoBoss.tick();
        try {
            WhisLadder.tick();
            WhisMenuAdapter.processLearnUiOpen();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void tick() {
        WhisLadder.nativeTick();
    }

    static {
        fighting = 0;
        fightZone = -1;
    }

    public static int armorAt(int n2) {
        if (n2 <= 1) {
            return 0;
        }
        if (n2 > 100) {
            n2 = 100;
        }
        return 100 + (n2 - 2) * 10;
    }

    private static void ensureNativeBoss() {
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
                if (objectArray.getInt(object) != -30556) continue;
                object2 = object;
                break;
            }
            if (object2 == null) {
                Class[] classArray = new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE};
                object = clazz.getDeclaredMethod("a", classArray);
                ((Method)object).setAccessible(true);
                objectArray = new Object[]{-9999, -9999, -30556, 0, 154, 2, "Whis", 838, 839, 840, 500000000L, 10000, 154};
                ((Method)object).invoke(null, objectArray);
                objectArray2 = (Object[])field.get(null);
                for (int i = 0; i < objectArray2.length; ++i) {
                    Object object3 = objectArray2[i];
                    if (object3 == null) continue;
                    Field field2 = object3.getClass().getDeclaredField("vN");
                    field2.setAccessible(true);
                    if (field2.getInt(object3) != -30556) continue;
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
            System.out.println("Whis registration:" + throwable);
        }
    }

    public static boolean filterNativeBossAllowed(boolean bl2, int n2, int n3) {
        if (n2 == -30556) {
            return n3 == 154 && opponent != null && fighting != 0 && OfflineZone.current() == fightZone;
        }
        return BillVegetaUltraEgoBoss.filterAllowed(bl2, n2, n3);
    }

    private static void animateNativeSprite(c_0 c_02) {
        if (c_02 != null) {
            int n2 = (int)(System.currentTimeMillis() / 340L) & 1;
            DH23Access.setHead(c_02, 838 + 0);
            DH23Access.setHeadA(c_02, 838 + 0);
            DH23Access.setBody(c_02, 839 + 0);
            DH23Access.setLeg(c_02, 840 + 0);
        }
    }

    private static Field nf$ladderField(String string) throws Exception {
        Field field = WhisLadder.class.getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static void nf$setInt(String string, int n2) throws Exception {
        WhisLadder.nf$ladderField(string).setInt(null, n2);
    }

    private static int nf$getInt(String string) throws Exception {
        return WhisLadder.nf$ladderField(string).getInt(null);
    }

    private static void nf$setObject(String string, Object object) throws Exception {
        WhisLadder.nf$ladderField(string).set(null, object);
    }

    private static c_0 nf$getOpponent() throws Exception {
        return (c_0)WhisLadder.nf$ladderField("opponent").get(null);
    }

    private static void nf$ladderCall(String string, boolean bl2) throws Exception {
        Method method = WhisLadder.class.getDeclaredMethod(string, Boolean.TYPE);
        method.setAccessible(true);
        method.invoke(null, bl2);
    }

    private static void nf$ladderWin() throws Exception {
        Method method = WhisLadder.class.getDeclaredMethod("win", new Class[0]);
        method.setAccessible(true);
        method.invoke(null, new Object[0]);
    }

    private static Object nf$descriptor() throws Exception {
        Class<?> clazz = Class.forName("a.a.d");
        Method method = WhisLadder.class.getDeclaredMethod("ensureNativeBoss", new Class[0]);
        method.setAccessible(true);
        method.invoke(null, new Object[0]);
        Field field = clazz.getDeclaredField("a");
        field.setAccessible(true);
        Object[] objectArray = (Object[])field.get(null);
        if (objectArray == null) {
            throw new IllegalStateException("Boss descriptor table missing");
        }
        for (int i = 0; i < objectArray.length; ++i) {
            Object object = objectArray[i];
            if (object == null) continue;
            Field field2 = object.getClass().getDeclaredField("vN");
            field2.setAccessible(true);
            if (field2.getInt(object) != -30556) continue;
            return object;
        }
        throw new IllegalStateException("Whis descriptor not registered");
    }

    private static void nf$putLong(Object object, String string, long l2) throws Exception {
        Field field = object.getClass().getDeclaredField(string);
        field.setAccessible(true);
        field.setLong(object, l2);
    }

    private static void nf$putInt(Object object, String string, int n2) throws Exception {
        Field field = object.getClass().getDeclaredField(string);
        field.setAccessible(true);
        field.setInt(object, n2);
    }

    private static void nf$putActorLong(c_0 c_02, String string, long l2) throws Exception {
        Field field = c_02.getClass().getDeclaredField(string);
        Field[] fieldArray = c_02.getClass().getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            if (!fieldArray[i].getName().equals(string) || fieldArray[i].getType() != Long.TYPE) continue;
            field = fieldArray[i];
            break;
        }
        field.setAccessible(true);
        field.setLong(c_02, l2);
    }

    private static void nf$putActorInt(c_0 c_02, String string, int n2) throws Exception {
        Field[] fieldArray = c_02.getClass().getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            if (!fieldArray[i].getName().equals(string) || fieldArray[i].getType() != Integer.TYPE) continue;
            fieldArray[i].setAccessible(true);
            fieldArray[i].setInt(c_02, n2);
            return;
        }
        throw new NoSuchFieldException(string);
    }

    private static c_0 nf$locate() {
        try {
            if (am.U == null) {
                return null;
            }
            for (int i = am.U.size() - 1; i >= 0; --i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || DH23Access.z(c_02 = (c_0)e2) != -30556 || DH23Access.hp(c_02) <= 0L) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static int nf$ground(int n2) {
        int n3 = ba.aA > 0 ? ba.aA : 24;
        int n4 = ba.pN;
        int n5 = n2;
        if (n5 < n3) {
            n5 = n3;
        }
        if (n5 > ba.pM - n3) {
            n5 = ba.pM - n3;
        }
        if (n4 < n3 * 4) {
            return -1;
        }
        for (int i = (n4 / n3 - 2) * n3; i >= n3 * 2; i -= n3) {
            int n6 = i - n3 / 2;
            int n7 = i + n3 / 2;
            if (n7 >= n4 || n6 < 0) continue;
            try {
                if (!ba.c(n5, n7, 2) || ba.c(n5, n6, 2) || ba.c(n5 - n3 / 3, n6, 2) || ba.c(n5 + n3 / 3, n6, 2)) continue;
                return i;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return -1;
    }

    private static void nf$move(c_0 c_02, int n2, int n3) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        DH23Access.setAs(c_02, n3);
        KarinBridge.setRenderX(c_02, n2);
        KarinBridge.setRenderY(c_02, n3);
    }

    private static void nf$message(String string) {
        try {
            DH23Access.message(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void nativeStart() {
        c_0 c_02 = null;
        boolean bl2 = false;
        try {
            int n2 = WhisLadder.nextLevel();
            if (WhisLadder.nf$getInt("next") > 100) {
                WhisLadder.nf$message("Da hoan thanh thach dau Whis LV100!");
                return;
            }
            if (WhisLadder.nf$getInt("fighting") != 0) {
                WhisLadder.nf$message("Dang thach dau Whis");
                return;
            }
            if (ba.pU != 154) {
                WhisLadder.nf$message("Can den hanh tinh Bill");
                return;
            }
            c_0 c_03 = DH23Access.player();
            if (c_03 == null || DH23Access.hp(c_03) <= 0L) {
                return;
            }
            int n3 = WhisLadder.nf$ground(350);
            int n4 = WhisLadder.nf$ground(480);
            if (n3 < 0 || n4 < 0) {
                WhisLadder.nf$message("Khong tim thay nen dau Whis");
                return;
            }
            int n5 = OfflineZone.current();
            Object object = WhisLadder.nf$descriptor();
            WhisLadder.nf$putLong(object, "B", WhisLadder.hpAt(n2));
            WhisLadder.nf$putInt(object, "vR", (int)WhisLadder.attackAt(n2));
            WhisLadder.nf$putInt(object, "cp", 480);
            WhisLadder.nf$setInt("fightZone", n5);
            WhisLadder.nf$setInt("fighting", n2);
            bl2 = true;
            Class<?> clazz = Class.forName("a.a.d");
            Method method = clazz.getDeclaredMethod("c", object.getClass());
            method.setAccessible(true);
            method.invoke(null, object);
            c_02 = WhisLadder.nf$locate();
            if (c_02 == null) {
                throw new IllegalStateException("Whis native actor not found");
            }
            DH23Access.setName(c_02, "Whis [LV:" + n2 + "]");
            long l2 = WhisLadder.hpAt(n2);
            DH23Access.setHp(c_02, l2);
            DH23Access.setMaxHp(c_02, l2);
            DH23Access.setT(c_02, l2);
            WhisLadder.nf$putActorLong(c_02, "b", l2);
            WhisLadder.nf$putActorLong(c_02, "e", l2);
            WhisLadder.nf$putActorLong(c_02, "f", WhisLadder.attackAt(n2));
            WhisLadder.nf$putActorLong(c_02, "g", WhisLadder.armorAt(n2));
            WhisLadder.nf$putActorInt(c_02, "B", (int)WhisLadder.attackAt(n2));
            WhisLadder.nf$move(c_02, 480, n4);
            DH23Access.setDir(c_02, -1);
            WhisLadder.nf$setObject("opponent", c_02);
            WhisLadder.hideWhisNpc();
            c_03.var_a_bv_0_a = null;
            KarinCombatBridge.forceTarget(c_03, c_02);
            WhisLadder.nf$move(c_03, 350, n3);
            nf$pose = 0;
            nf$lastAnim = 0L;
            WhisLadder.nf$message("Bat dau thach dau Whis LV" + n2 + " - HP " + l2);
        }
        catch (Throwable throwable) {
            Throwable throwable2;
            if (bl2) {
                try {
                    WhisLadder.nf$ladderCall("clear", false);
                }
                catch (Throwable throwable3) {
                    try {
                        WhisLadder.nf$setInt("fighting", 0);
                        WhisLadder.nf$setObject("opponent", null);
                    }
                    catch (Throwable throwable4) {
                        // empty catch block
                    }
                }
            }
            if (c_02 != null) {
                try {
                    am.U.removeElement(c_02);
                }
                catch (Throwable throwable5) {
                    // empty catch block
                }
            }
            String string = throwable.getClass().getName();
            if (throwable instanceof InvocationTargetException && (throwable2 = ((InvocationTargetException)throwable).getTargetException()) != null) {
                string = throwable2.getClass().getName();
            }
            WhisLadder.nf$message("Whis native spawn loi: " + string);
        }
    }

    public static synchronized void nativeTick() {
        try {
            if (WhisLadder.nf$getInt("fighting") == 0) {
                return;
            }
            if (ba.pU != 154 || OfflineZone.current() != WhisLadder.nf$getInt("fightZone")) {
                WhisLadder.nf$ladderCall("clear", false);
                return;
            }
            c_0 c_02 = DH23Access.player();
            c_0 c_03 = WhisLadder.nf$getOpponent();
            if (c_02 != null && c_03 != null && c_02.var_a_c_0_a != c_03) {
                KarinCombatBridge.forceTarget(c_02, c_03);
            }
            if (c_02 == null || c_03 == null) {
                WhisLadder.nf$ladderCall("clear", false);
                return;
            }
            if (DH23Access.hp(c_03) <= 0L || !DH23Access.alive(c_03)) {
                WhisLadder.nf$ladderWin();
                return;
            }
            if (DH23Access.hp(c_02) <= 0L || !DH23Access.alive(c_02)) {
                WhisLadder.nf$ladderCall("clear", true);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static az_0[] getPartTable() {
        return am.var_a_az_0_arr_a;
    }

    private static void setPartTable(az_0[] az_0Array) {
        am.var_a_az_0_arr_a = az_0Array;
    }

    private static void hideWhisNpc() {
        o_0 o_02;
        o_0[] o_0Array;
        O o;
        if (hiddenWhisNpc == null && (o = am.var_a_O_Y) != null && (o_0Array = bv_0.var_a_o_0_arr_a) != null && o_0Array.length > 56 && (o_02 = o_0Array[56]) != null) {
            for (int i = 0; i < o.size(); ++i) {
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof bv_0)) continue;
                bv_0 bv_02 = (bv_0)e2;
                if (bv_02.var_a_o_0_a != o_02) continue;
                hiddenWhisNpc = bv_02;
                hiddenWhisOwner = o;
                hiddenWhisIndex = i;
                o.removeElement(bv_02);
                break;
            }
        }
    }

    private static void restoreWhisNpc() {
        bv_0 bv_02 = hiddenWhisNpc;
        O o = hiddenWhisOwner;
        hiddenWhisNpc = null;
        hiddenWhisOwner = null;
        c_0 c_02 = DH23Access.player();
        if (c_02 != null && c_02.var_a_c_0_a == opponent) {
            c_02.var_a_c_0_a = null;
        }
        if (bv_02 != null && o != null && ba.pU == 154 && am.var_a_O_Y == o && !o.contains(bv_02)) {
            int n2 = hiddenWhisIndex;
            if (n2 < 0) {
                n2 = 0;
            }
            if (n2 > o.size()) {
                n2 = o.size();
            }
            o.insertElementAt(bv_02, n2);
        }
    }

    public static synchronized boolean completedLv100() {
        WhisLadder.load();
        return next > 100;
    }

    private static void refreshLv100Reward() {
        try {
            Object object = KKRBridge.player();
            if (object instanceof H) {
                x.b((H)object, true);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

