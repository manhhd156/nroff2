/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.r_0;
import a.am;
import a.ba;
import a.c_0;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import patch.DH23Access;
import patch.DH23BossCombat;
import patch.DH23Referee;
import patch.KKRCombatFix;
import patch.KKRDH23;
import patch.PocolloPhase2;
import patch.ServerGameClock;

/*
 * This class specifies class file version 47.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class KKR23Exact {
    private static final int[] MAIN_IDS = new int[]{-77, -78, -79, -80, -81, -82, -83, -84, -85, -86, -87, -92};
    private static final int[] CLONE_IDS = new int[]{-88, -89, -90, -91};
    private static final String[] EXACT_NAMES = new String[]{"S\u00f3i h\u1eafc quyn", "\u1ede d\u01a1", "Xinbat\u00f4", "Cha pa", "Pon put", "Chan x\u01b0", "T\u00e0u P\u1ea3y P\u1ea3y", "Yamcha", "Jacky Chun", "Thi\u00ean Xin H\u0103ng", "Liu Liu", "P\u00f4C\u00f4L\u00f4"};
    private static final String GUIDE = "\u0110\u1ea1i h\u1ed9i quy t\u1ee5 nhi\u1ec1u cao th\u1ee7 nh\u01b0 l\u00e0 Jacky Chun, Thi\u00ean Xin H\u0103ng, T\u00e0u B\u1ea3y B\u1ea3y... Ph\u1ea7n th\u01b0\u1edfng l\u00e0 1 r\u01b0\u01a1ng g\u1ed7 ch\u1ee9a nhi\u1ec1u v\u1eadt ph\u1ea9m gi\u00e1 tr\u1ecb.\nKhi h\u1ea1 \u0111\u01b0\u1ee3c 1 \u0111\u1ed1i th\u1ee7, ph\u1ea7n th\u01b0\u1edfng s\u1ebd n\u00e2ng l\u00ean 1 c\u1ea5p.\nR\u01b0\u01a1ng c\u00e0ng cao c\u1ea5p, v\u1eadt ph\u1ea9m trong \u0111\u00f3 c\u00e0ng gi\u00e1 tr\u1ecb h\u01a1n.";
    private static final String MENU_HEADER = "\u0110\u1ea1i h\u1ed9i v\u00f5 thu\u1eadt l\u1ea7n th\u1ee9 23\nDi\u1ec5n ra b\u1ea5t k\u1ec3 ng\u00e0y \u0111\u00eam, ng\u00e0y ngh\u1ec9, ng\u00e0y l\u1ec5\nPh\u1ea7n th\u01b0\u1edfng v\u00f4 c\u00f9ng qu\u00fd gi\u00e1\nNhanh ch\u00f3ng tham gia n\u00e0o";
    private static final Class<?> OWNER = KKRDH23.class;
    private static boolean pendingClaim;
    private static int specialRound;
    private static long fightStartedAt;
    private static long mainBossSpawnAt;
    private static long chanLastSuccess;
    private static long chanReleaseAt;
    private static long tienLastSplit;
    private static long cloneWindowUntil;
    private static Object[] cloneDescriptors;

    private KKR23Exact() {
    }

    private static Field fld(String string) throws Exception {
        Field field = OWNER.getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static int gi(String string) {
        try {
            return KKR23Exact.fld(string).getInt(null);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static long gl(String string) {
        try {
            return KKR23Exact.fld(string).getLong(null);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static boolean gb(String string) {
        try {
            return KKR23Exact.fld(string).getBoolean(null);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void si(String string, int n2) {
        try {
            KKR23Exact.fld(string).setInt(null, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void sl(String string, long l2) {
        try {
            KKR23Exact.fld(string).setLong(null, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void sb(String string, boolean bl2) {
        try {
            KKR23Exact.fld(string).setBoolean(null, bl2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object call(String string, Class<?>[] classArray, Object ... objectArray) {
        try {
            Method method = OWNER.getDeclaredMethod(string, classArray);
            method.setAccessible(true);
            return method.invoke(null, objectArray);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void callVoid(String string, Class<?>[] classArray, Object ... objectArray) {
        KKR23Exact.call(string, classArray, objectArray);
    }

    public static int[][] skills() {
        return new int[][]{{1, 7, 5000, 450}, {4, 7, 1000, 160}};
    }

    private static String fmt(long l2) {
        try {
            Class<?> clazz = Class.forName("a.u");
            Method method = clazz.getMethod("c", Long.TYPE);
            Object object = method.invoke(null, l2);
            if (object != null) {
                return String.valueOf(object);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return String.valueOf(l2);
    }

    private static void syncNames() {
        try {
            Field field = KKR23Exact.fld("NAMES");
            String[] stringArray = (String[])field.get(null);
            if (stringArray != null) {
                for (int i = 0; i < stringArray.length && i < EXACT_NAMES.length; ++i) {
                    stringArray[i] = EXACT_NAMES[i];
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static String opponentName() {
        KKR23Exact.syncNames();
        int n2 = KKR23Exact.gi("round");
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 >= EXACT_NAMES.length) {
            n2 = EXACT_NAMES.length - 1;
        }
        return EXACT_NAMES[n2];
    }

    public static void showGuide() {
        try {
            Class<?> clazz = Class.forName("a.a.Z");
            Method method = clazz.getMethod("c", Integer.TYPE, String.class);
            method.invoke(null, 23, GUIDE);
        }
        catch (Throwable throwable) {
            DH23Access.message(GUIDE);
        }
    }

    public static Object menuBuildObject() {
        int[] nArray;
        int[] nArray2;
        String[] stringArray;
        KKR23Exact.callVoid("load", new Class[0], new Object[0]);
        KKR23Exact.syncNames();
        int n2 = KKR23Exact.gi("rewardLevel");
        int n3 = KKR23Exact.gi("gemCost");
        long l2 = KKR23Exact.gl("goldCost");
        String string = "Thi \u0111\u1ea5u\n" + KKR23Exact.fmt(n3) + " ng\u1ecdc";
        String string2 = "Thi \u0111\u1ea5u\n" + KKR23Exact.fmt(l2) + " v\u00e0ng";
        if (n2 > 0) {
            stringArray = new String[]{"H\u01b0\u1edbng\nd\u1eabn\nth\u00eam", string, string2, "Nh\u1eadn\nth\u01b0\u1edfng\nR\u01b0\u01a1ng C\u1ea5p\n" + n2, "V\u1ec1\n\u0110\u1ea1i H\u1ed9i\nV\u00f5 Thu\u1eadt", "T\u1eeb ch\u1ed1i"};
            nArray2 = new int[]{5, 5, 5, 5, 5, 0};
            nArray = new int[]{0, 0, 0, 0, 0, 0};
        } else {
            stringArray = new String[]{"H\u01b0\u1edbng\nd\u1eabn\nth\u00eam", string, string2, "V\u1ec1\n\u0110\u1ea1i H\u1ed9i\nV\u00f5 Thu\u1eadt", "T\u1eeb ch\u1ed1i"};
            nArray2 = new int[]{5, 5, 5, 5, 0};
            nArray = new int[]{0, 0, 0, 0, 0};
        }
        try {
            Class<?> clazz = Class.forName("a.a.a.C$a");
            Constructor<?> constructor = clazz.getConstructor(String.class, String[].class, int[].class, int[].class);
            return constructor.newInstance(MENU_HEADER, stringArray, nArray2, nArray);
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    public static void handleMenu(int n2) {
        KKR23Exact.callVoid("load", new Class[0], new Object[0]);
        if (pendingClaim) {
            pendingClaim = false;
            if (n2 == 0) {
                KKR23Exact.callVoid("claimChest", new Class[0], new Object[0]);
            }
            return;
        }
        if (n2 == 0) {
            KKR23Exact.showGuide();
            return;
        }
        if (n2 == 1) {
            KKR23Exact.start(true);
            return;
        }
        if (n2 == 2) {
            KKR23Exact.start(false);
            return;
        }
        int n3 = KKR23Exact.gi("rewardLevel");
        if (n3 > 0) {
            if (n2 == 3) {
                KKR23Exact.showClaimConfirm(n3);
                return;
            }
            if (n2 == 4) {
                KKR23Exact.callVoid("leave", new Class[0], new Object[0]);
                return;
            }
        } else if (n2 == 3) {
            KKR23Exact.callVoid("leave", new Class[0], new Object[0]);
        }
    }

    private static Object findNpc23() {
        try {
            if (am.var_a_O_Y == null) {
                return null;
            }
            Class<?> clazz = Class.forName("a.bV");
            Class<?> clazz2 = Class.forName("a.o");
            for (int i = 0; i < am.var_a_O_Y.size(); ++i) {
                Object e2 = am.var_a_O_Y.elementAt(i);
                if (e2 == null || !clazz.isInstance(e2)) continue;
                Object object = null;
                Object object2 = clazz.getDeclaredFields();
                int n2 = ((Field[])object2).length;
                for (int j = 0; j < n2; ++j) {
                    Field field = object2[j];
                    if (Modifier.isStatic(field.getModifiers()) || field.getType() != clazz2) continue;
                    field.setAccessible(true);
                    object = field.get(e2);
                    break;
                }
                if (object == null || ((Field)(object2 = clazz2.getField("cU"))).getInt(object) != 23) continue;
                return e2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void showClaimConfirm(int n2) {
        String string = "Ph\u1ea7n th\u01b0\u1edfng c\u1ee7a b\u1ea1n \u0111ang \u1edf c\u1ea5p" + n2 + " / 12\nM\u1ed7i ng\u00e0y ch\u1ec9 \u0111\u01b0\u1ee3c nh\u1eadn ph\u1ea7n th\u01b0\u1edfng 1 l\u1ea7n\nB\u1ea1n c\u00f3 ch\u1eafc s\u1ebd nh\u1eadn ph\u1ea7n th\u01b0\u1edfng ngay b\u00e2y gi\u1edd?";
        Object object = KKR23Exact.findNpc23();
        if (object == null) {
            KKR23Exact.callVoid("claimChest", new Class[0], new Object[0]);
            return;
        }
        try {
            pendingClaim = true;
            Class<?> clazz = Class.forName("a.bV");
            Class<?> clazz2 = Class.forName("a.am");
            Method method = clazz2.getMethod("a", String[].class, clazz);
            method.invoke(null, new String[]{"OK", "T\u1eeb ch\u1ed1i"}, object);
            Class<?> clazz3 = Class.forName("a.d");
            Method method2 = null;
            for (Method method3 : clazz3.getDeclaredMethods()) {
                Class<?>[] classArray = method3.getParameterTypes();
                if (!Modifier.isStatic(method3.getModifiers()) || !method3.getName().equals("a") || classArray.length != 3 || classArray[0] != String.class || classArray[1] != Integer.TYPE || classArray[2] != clazz) continue;
                if (method3.getReturnType().getName().equals("a.d")) {
                    method2 = method3;
                    break;
                }
                if (method2 != null) continue;
                method2 = method3;
            }
            if (method2 == null) {
                throw new NoSuchMethodException();
            }
            method2.setAccessible(true);
            method2.invoke(null, string, 100000, object);
        }
        catch (Throwable throwable) {
            pendingClaim = false;
            DH23Access.message(string);
        }
    }

    private static Object getPlayerData() {
        r_0 r_02 = r_0.a();
        if (r_02 == null) {
            return null;
        }
        return r_02.var_a_a_H_b;
    }

    private static void refreshPlayerData() {
        r_0 r_02 = r_0.a();
        if (r_02 != null) {
            r_02.fL();
            return;
        }
    }

    public static void start(boolean bl2) {
        KKR23Exact.callVoid("load", new Class[0], new Object[0]);
        KKR23Exact.syncNames();
        KKR23Exact.callVoid("clearLegacyHud", new Class[0], new Object[0]);
        if (ba.pU != 186) {
            DH23Access.message("H\u00e3y \u0111\u1ebfn \u0111\u1ea1i h\u1ed9i v\u00f5 thu\u1eadt l\u1ea7n th\u1ee9 23.");
            return;
        }
        if (KKR23Exact.gb("active")) {
            return;
        }
        Object object = KKR23Exact.getPlayerData();
        if (object == null) {
            return;
        }
        int n2 = KKR23Exact.gi("rewardLevel");
        if (n2 >= 12) {
            DH23Access.message("B\u1ea1n \u0111\u00e3 v\u00f4 \u0111\u1ecbch gi\u1ea3i. Vui l\u00f2ng ch\u1edd \u0111\u1ebfn ng\u00e0y mai");
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.a.H");
            Object object2 = KKR23Exact.call("hasChest", new Class[]{clazz}, object);
            if (Boolean.TRUE.equals(object2)) {
                DH23Access.message("H\u00e3y m\u1edf r\u01b0\u01a1ng b\u00e1u v\u1eadt tr\u01b0\u1edbc");
                return;
            }
            Field field = clazz.getField("xv");
            Field field2 = clazz.getField("bS");
            int n3 = field.getInt(object);
            int n4 = KKR23Exact.gi("gemCost");
            long l2 = field2.getLong(object);
            long l3 = KKR23Exact.gl("goldCost");
            if (bl2) {
                if (n3 < n4) {
                    DH23Access.message("B\u1ea1n kh\u00f4ng \u0111\u1ee7 ng\u1ecdc, c\u00f2n thi\u1ebfu " + KKR23Exact.fmt((long)n4 - (long)n3) + " ng\u1ecdc n\u1eefa");
                    return;
                }
                field.setInt(object, n3 - n4);
            } else {
                if (l2 < l3) {
                    DH23Access.message("B\u1ea1n kh\u00f4ng \u0111\u1ee7 v\u00e0ng, c\u00f2n thi\u1ebfu " + KKR23Exact.fmt(l3 - l2) + " v\u00e0ng n\u1eefa");
                    return;
                }
                field2.setLong(object, l2 - l3);
            }
            long l4 = ServerGameClock.nowMillis();
            KKR23Exact.sl("lastAttempt", l4);
            if (l3 <= 0x3FFFFFFFFFFFFFFFL) {
                KKR23Exact.sl("goldCost", l3 * 2L);
            }
            if (n4 <= 0x7FFFFFFD) {
                KKR23Exact.si("gemCost", n4 + 2);
            }
            KKR23Exact.si("round", n2);
            KKR23Exact.sb("active", true);
            KKR23Exact.callVoid("save", new Class[0], new Object[0]);
            KKR23Exact.refreshPlayerData();
            KKRDH23.startRound(ServerGameClock.nowMillis());
            DH23Access.message("S\u1ed1 th\u1ee9 t\u1ef1 c\u1ee7a ng\u01b0\u01a1i l\u00e0 1 chu\u1ea9n b\u1ecb thi \u0111\u1ea5u nh\u00e9.");
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    private static void end(boolean bl2, String string) {
        KKR23Exact.clearSpecialState();
        KKR23Exact.callVoid("end", new Class[]{Boolean.TYPE, String.class}, bl2, string);
    }

    public static void tick() {
        PocolloPhase2.tick();
        KKR23Exact.syncNames();
        if (!KKRDH23.isRuntimeActive()) {
            if (cloneWindowUntil != 0L || specialRound != -999) {
                KKR23Exact.clearSpecialState();
            }
            return;
        }
        if (ba.pU != 186) {
            KKR23Exact.end(false, null);
            return;
        }
        c_0 c_02 = DH23Access.player();
        if (c_02 == null) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        if (DH23Access.hp(c_02) <= 0L) {
            KKR23Exact.end(false, "Thua r\u1ed3i");
            return;
        }
        int n2 = Math.max(0, KKRDH23.getOpponent() - 1);
        if (n2 != specialRound) {
            KKR23Exact.resetSpecialForRound(n2);
        }
        if (KKRDH23.isPreparingState()) {
            int n3;
            DH23Referee.ensure();
            long l3 = KKRDH23.getPrepareUntilState();
            int n4 = (int)((l3 - l2 + 999L) / 1000L);
            if (n4 < 0) {
                n4 = 0;
            }
            if (n4 != (n3 = KKR23Exact.gi("lastCountdown"))) {
                KKR23Exact.si("lastCountdown", n4);
                if (n4 == 11) {
                    String string = DH23Access.name(c_02);
                    if (string == null) {
                        string = "";
                    }
                    KKR23Exact.npcSay("Tr\u1eadn \u0111\u1ea5u gi\u1eefa " + string + " vs " + KKRDH23.getOpponentName() + " s\u1eafp di\u1ec5n ra");
                } else if (n4 == 7) {
                    KKR23Exact.npcSay("Xin qu\u00fd v\u1ecb kh\u00e1n gi\u1ea3 cho 1 tr\u00e0ng ph\u00e1o tay c\u1ed5 v\u0169 cho 2 \u0111\u1ea5u th\u1ee7 n\u00e0o");
                } else if (n4 == 4) {
                    KKR23Exact.npcSay("M\u1ecdi ng\u01b0\u1eddi h\u00e3y \u1ed5n \u0111\u1ecbnh ch\u1ed7 ng\u1ed3i, tr\u1eadn \u0111\u1ea5u s\u1ebd b\u1eaft \u0111\u1ea7u sau 3 gi\u00e2y n\u1eefa");
                } else if (n4 == 3) {
                    KKR23Exact.npcSay("Tr\u1eadn \u0111\u1ea5u b\u1eaft \u0111\u1ea7u");
                } else if (n4 == 2) {
                    KKR23Exact.sayActor(c_02, "OK");
                }
            }
            if (l2 < l3) {
                return;
            }
            KKR23Exact.sb("preparing", false);
            KKRCombatFix.setByteField(c_02, "e", (byte)3);
            DH23Referee.remove();
            KKR23Exact.activateMainBoss();
            fightStartedAt = l3;
            chanLastSuccess = 0L;
            tienLastSplit = mainBossSpawnAt > 0L ? mainBossSpawnAt : l3 - 13000L;
            return;
        }
        if (l2 >= KKR23Exact.gl("fightUntil")) {
            KKR23Exact.end(false, "H\u1ebft th\u1eddi gian thi \u0111\u1ea5u");
            return;
        }
        int n5 = DH23Access.ypos(c_02);
        int n6 = DH23Access.x(c_02);
        if (n5 > 264 && (n6 <= 150 || n6 >= 630)) {
            KKR23Exact.end(false, "\u0110\u1ed1i th\u1ee7 \u0111\u00e3 r\u01a1i kh\u1ecfi v\u00f5 \u0111\u00e0i");
            return;
        }
        DH23BossCombat.tick(c_02, l2);
        KKR23Exact.tickSpecial(c_02, l2, n2);
    }

    private static void sayActor(c_0 c_02, String string) {
        try {
            Class.forName("a.c").getMethod("a", String.class).invoke(c_02, string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void releasePlayerStun(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            for (Method method : Class.forName("a.c").getMethods()) {
                if (!method.getName().equals("k") || method.getParameterTypes().length != 0 || method.getReturnType() != Void.TYPE) continue;
                method.invoke(c_02, new Object[0]);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void activateMainBoss() {
        try {
            if (am.U == null) {
                return;
            }
            int n2 = KKRCombatFix.nativeBossId();
            for (int i = 0; i < am.U.size(); ++i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || DH23Access.z(c_02 = (c_0)e2) != n2) continue;
                KKRCombatFix.setByteField(c_02, "e", (byte)3);
                DH23Access.setAlive(c_02, true);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void resetSpecialForRound(int n2) {
        KKR23Exact.releaseChan();
        KKR23Exact.removeTienClones();
        cloneWindowUntil = 0L;
        specialRound = n2;
        fightStartedAt = 0L;
        chanLastSuccess = 0L;
        chanReleaseAt = 0L;
        tienLastSplit = 0L;
    }

    private static void clearSpecialState() {
        DH23Referee.remove();
        KKR23Exact.releaseChan();
        KKR23Exact.removeTienClones();
        cloneWindowUntil = 0L;
        specialRound = -999;
        fightStartedAt = 0L;
        mainBossSpawnAt = 0L;
        chanLastSuccess = 0L;
        chanReleaseAt = 0L;
        tienLastSplit = 0L;
    }

    private static void releaseChan() {
        if (chanReleaseAt == 0L) {
            return;
        }
        KKR23Exact.releasePlayerStun(DH23Access.player());
        chanReleaseAt = 0L;
    }

    private static c_0 currentBoss(int n2) {
        try {
            if (am.U == null) {
                return null;
            }
            for (int i = am.U.size() - 1; i >= 0; --i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || DH23Access.z(c_02 = (c_0)e2) != n2 || !DH23Access.alive(c_02)) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void tickSpecial(c_0 c_02, long l2, int n2) {
        int n3 = MAIN_IDS[Math.max(0, Math.min(MAIN_IDS.length - 1, n2))];
        if (chanReleaseAt > 0L && l2 >= chanReleaseAt) {
            KKR23Exact.releaseChan();
        }
        if (n3 == -82) {
            long l3;
            if (fightStartedAt <= 0L) {
                fightStartedAt = l2;
            }
            long l4 = l3 = mainBossSpawnAt > 0L ? mainBossSpawnAt : fightStartedAt - 13000L;
            if (l2 >= l3 + 10000L && (chanLastSuccess <= 0L || l2 >= chanLastSuccess + 10000L) && DH23Access.random(5) == 0) {
                int n4 = 1 + DH23Access.random(10);
                chanLastSuccess = l2;
                chanReleaseAt = l2 + (long)n4 * 1000L;
                DH23Access.setAi(c_02, true);
                c_0 c_03 = KKR23Exact.currentBoss(-82);
                if (c_03 != null) {
                    KKR23Exact.sayActor(c_03, DH23Access.random(2) == 0 ? "\u0110\u1ee9ng h\u00ecnh" : "Nh\u1ea5t d\u01b0\u01a1ng ch\u1ec9");
                }
            }
        } else if (n3 == -86) {
            if (fightStartedAt <= 0L) {
                fightStartedAt = l2;
            }
            if (tienLastSplit <= 0L) {
                long l5 = tienLastSplit = mainBossSpawnAt > 0L ? mainBossSpawnAt : fightStartedAt - 13000L;
            }
            if (cloneWindowUntil > 0L && l2 >= cloneWindowUntil) {
                KKR23Exact.removeTienClones();
                cloneWindowUntil = 0L;
            }
            if (l2 >= tienLastSplit + 30000L) {
                tienLastSplit = l2;
                cloneWindowUntil = l2 + 10000L;
                KKR23Exact.spawnTienClones();
                System.out.println(">>>> OFFLINE DHVT23: Thi\u00ean xin h\u0103ng ph\u00e2n th\u00e2n x4, live=10s");
            }
        } else if (cloneWindowUntil > 0L) {
            KKR23Exact.removeTienClones();
            cloneWindowUntil = 0L;
        }
    }

    public static boolean cloneWindowActive() {
        return cloneWindowUntil > ServerGameClock.nowMillis();
    }

    public static boolean isTournamentBossId(int n2) {
        for (int n3 : MAIN_IDS) {
            if (n3 != n2) continue;
            return true;
        }
        for (int n3 : CLONE_IDS) {
            if (n3 != n2) continue;
            return true;
        }
        return false;
    }

    public static c_0 tournamentTarget(c_0 c_02) {
        if (c_02 == null || DH23Access.hp(c_02) <= 0L) {
            return null;
        }
        try {
            Field field = null;
            for (Field field2 : c_02.getClass().getDeclaredFields()) {
                if (!field2.getName().equals("w") || field2.getType() != Integer.TYPE) continue;
                field = field2;
                break;
            }
            if (field != null) {
                field.setAccessible(true);
                if (field.getInt(c_02) == 5) {
                    return null;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return c_02;
    }

    public static int tournamentBossAllowed(int n2, int n3) {
        if (!KKR23Exact.isTournamentBossId(n2)) {
            return -1;
        }
        if (n3 != 186 || !KKRDH23.isRuntimeActive()) {
            return 0;
        }
        if (n2 >= -91 && n2 <= -88) {
            return KKRCombatFix.nativeBossId() == -86 && KKR23Exact.cloneWindowActive() ? 1 : 0;
        }
        return n2 == KKRCombatFix.nativeBossId() ? 1 : 0;
    }

    private static Object descriptorFor(int n2) throws Exception {
        Class<?> clazz = Class.forName("a.a.d");
        Method method = clazz.getDeclaredMethod("fm", new Class[0]);
        method.setAccessible(true);
        method.invoke(null, new Object[0]);
        Field field = clazz.getDeclaredField("a");
        field.setAccessible(true);
        Object object = field.get(null);
        int n3 = Array.getLength(object);
        for (int i = 0; i < n3; ++i) {
            Object object2 = Array.get(object, i);
            if (object2 == null) continue;
            Field field2 = object2.getClass().getDeclaredField("vN");
            field2.setAccessible(true);
            if (field2.getInt(object2) != n2) continue;
            return object2;
        }
        return null;
    }

    private static void applySkills(Object object) throws Exception {
        if (object == null) {
            return;
        }
        Field field = object.getClass().getDeclaredField("F");
        field.setAccessible(true);
        field.set(object, new int[][]{{1, 7, 5000, 450}, {4, 7, 1000, 160}});
        Field field2 = object.getClass().getDeclaredField("h");
        field2.setAccessible(true);
        field2.set(object, new long[2]);
    }

    private static void applyMainIdentity(Object object, int n2) {
        if (object == null) {
            return;
        }
        try {
            int n3 = -1;
            for (int i = 0; i < MAIN_IDS.length; ++i) {
                if (MAIN_IDS[i] != n2) continue;
                n3 = i;
                break;
            }
            if (n3 < 0) {
                return;
            }
            Field field = object.getClass().getDeclaredField("r");
            field.setAccessible(true);
            field.set(object, EXACT_NAMES[n3]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean spawnDescriptor(Object object) throws Exception {
        Class<?> clazz = Class.forName("a.a.d");
        for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray = method.getParameterTypes();
            if (!method.getName().equals("c") || classArray.length != 1 || !classArray[0].getName().equals("a.a.d$a")) continue;
            method.setAccessible(true);
            method.invoke(null, object);
            return true;
        }
        return false;
    }

    public static boolean spawnMainBoss() {
        try {
            int n2 = KKRCombatFix.nativeBossId();
            Object object = KKR23Exact.descriptorFor(n2);
            if (object == null) {
                return false;
            }
            KKR23Exact.applyMainIdentity(object, n2);
            KKR23Exact.applySkills(object);
            boolean bl2 = KKR23Exact.spawnDescriptor(object);
            if (bl2) {
                mainBossSpawnAt = ServerGameClock.nowMillis();
            }
            return bl2;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return false;
        }
    }

    public static boolean onBossDeadRouter(c_0 c_02) {
        if (PocolloPhase2.interceptDeath(c_02)) {
            return true;
        }
        if (!KKRDH23.isRuntimeActive() || c_02 == null || ba.pU != 186 || DH23Access.z(c_02) != KKRCombatFix.nativeBossId()) {
            return false;
        }
        if (KKRDH23.isPreparingState()) {
            return true;
        }
        int n2 = KKR23Exact.gi("round") + 1;
        KKR23Exact.si("round", n2);
        if (KKR23Exact.gi("rewardLevel") < n2) {
            KKR23Exact.si("rewardLevel", n2);
        }
        KKR23Exact.callVoid("save", new Class[0], new Object[0]);
        try {
            KKRCombatFix.removeKKRBoss();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n2 >= 12) {
            String string;
            c_0 c_03 = DH23Access.player();
            String string2 = string = c_03 == null ? "" : DH23Access.name(c_03);
            if (string == null) {
                string = "";
            }
            KKR23Exact.end(true, "Ch\u00fac m\u1eebng " + string + " v\u1eeba v\u00f4 \u0111\u1ecbch gi\u1ea3i");
            return true;
        }
        KKRDH23.startRound(ServerGameClock.nowMillis());
        return true;
    }

    public static void spawnTienClones() {
        KKR23Exact.removeTienCloneDescriptorsOnly();
        try {
            Class<?> clazz = Class.forName("a.a.d");
            Method method = clazz.getDeclaredMethod("fm", new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
            Field field = clazz.getDeclaredField("a");
            field.setAccessible(true);
            Field field2 = clazz.getDeclaredField("vG");
            field2.setAccessible(true);
            Object object = field.get(null);
            int n2 = field2.getInt(null);
            Class<?> clazz2 = object.getClass().getComponentType();
            if (n2 + 4 > Array.getLength(object)) {
                throw new IllegalStateException("DHVT23 descriptor table full");
            }
            Constructor<?> constructor = clazz2.getDeclaredConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE);
            constructor.setAccessible(true);
            cloneDescriptors = new Object[4];
            Field field3 = clazz2.getDeclaredField("vK");
            field3.setAccessible(true);
            for (int i = 0; i < 4; ++i) {
                Object obj = constructor.newInstance(-1, -1, CLONE_IDS[i], 0, 186, 0, "Thi\u00ean Xin H\u0103ng", 368, 369, 370, 20000000L, 5000, 435);
                KKR23Exact.applySkills(obj);
                field3.setInt(obj, n2);
                Array.set(object, n2, obj);
                ++n2;
                KKR23Exact.cloneDescriptors[i] = obj;
            }
            field2.setInt(null, n2);
            for (Object object2 : cloneDescriptors) {
                KKR23Exact.spawnDescriptor(object2);
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void removeTienClones() {
        try {
            if (am.U != null) {
                for (int i = am.U.size() - 1; i >= 0; --i) {
                    int n2;
                    Object e2 = am.U.elementAt(i);
                    if (!(e2 instanceof c_0) || (n2 = DH23Access.z((c_0)e2)) < -91 || n2 > -88) continue;
                    am.U.a(e2);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        KKR23Exact.removeTienCloneDescriptorsOnly();
    }

    private static void removeTienCloneDescriptorsOnly() {
        try {
            Class<?> clazz = Class.forName("a.a.d");
            Field field = clazz.getDeclaredField("a");
            field.setAccessible(true);
            Field field2 = clazz.getDeclaredField("vG");
            field2.setAccessible(true);
            Object object = field.get(null);
            if (object == null) {
                return;
            }
            int n2 = field2.getInt(null);
            while (n2 > 0) {
                Object object2 = Array.get(object, n2 - 1);
                if (object2 == null) {
                    --n2;
                    continue;
                }
                Field field3 = object2.getClass().getDeclaredField("vN");
                field3.setAccessible(true);
                int n3 = field3.getInt(object2);
                if (n3 < -91 || n3 > -88) break;
                Array.set(object, n2 - 1, null);
                --n2;
            }
            field2.setInt(null, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        cloneDescriptors = null;
    }

    static {
        specialRound = -999;
    }

    private static void npcSay(String string) {
        DH23Referee.say(string);
    }
}

