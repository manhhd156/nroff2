/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.H;
import a.a.r_0;
import a.aK;
import a.ab;
import a.ai_0;
import a.aq_0;
import a.bP;
import a.q_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.MasterCostumeOwnership;
import patch.MidAutumnUniques;
import patch.ServerGameClock;

public final class MasterCostumeBonus {
    private static final int ITEM_KAME = 710;
    private static final int ITEM_JACKY = 711;
    private static final long COOLDOWN = 60000L;
    private static long readyAt;
    private static aK boostedSkill;
    private static long boostedCastStamp;
    private static long boostedCastUntil;
    private static int boostedMultiplier;
    private static int hudIcon;

    private MasterCostumeBonus() {
    }

    private static Field fld(Class<?> clazz, String string) throws Exception {
        Field field = clazz.getField(string);
        field.setAccessible(true);
        return field;
    }

    private static int gi(Object object, String string) throws Exception {
        return MasterCostumeBonus.fld(object.getClass(), string).getInt(object);
    }

    private static void si(Object object, String string, int n2) throws Exception {
        MasterCostumeBonus.fld(object.getClass(), string).setInt(object, n2);
    }

    private static Object go(Object object, String string) throws Exception {
        return MasterCostumeBonus.fld(object.getClass(), string).get(object);
    }

    public static void ensureOptions(Object object) {
        if (object == null) {
            return;
        }
        try {
            int[] nArray;
            int n2 = MasterCostumeBonus.gi(object, "cG");
            if (n2 != 710 && n2 != 711) {
                return;
            }
            int[] nArray2 = (int[])MasterCostumeBonus.go(object, "cE");
            int[] nArray3 = (int[])MasterCostumeBonus.go(object, "cF");
            MasterCostumeBonus.si(object, "xk", 0);
            MasterCostumeBonus.si(object, "xi", -1);
            MasterCostumeBonus.si(object, "xj", 0);
            for (int i = 0; i < nArray2.length; ++i) {
                nArray2[i] = -1;
                nArray3[i] = 0;
            }
            int[] nArray4 = new int[]{50, 77, 103, 159, 160};
            if (n2 == 710) {
                int[] nArray5 = new int[5];
                nArray5[0] = 22;
                nArray5[1] = 20;
                nArray5[2] = 20;
                nArray5[3] = 3;
                nArray = nArray5;
                nArray5[4] = 35;
            } else {
                int[] nArray6 = new int[5];
                nArray6[0] = 23;
                nArray6[1] = 21;
                nArray6[2] = 21;
                nArray6[3] = 4;
                nArray = nArray6;
                nArray6[4] = 50;
            }
            int[] nArray7 = nArray;
            Method method = object.getClass().getMethod("v", Integer.TYPE, Integer.TYPE);
            for (int i = 0; i < nArray4.length; ++i) {
                method.invoke(object, nArray4[i], nArray7[i]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void configurePreview(ab ab2, int n2) {
        MidAutumnUniques.configure(ab2, n2);
        if (ab2 == null || n2 != 710 && n2 != 711) {
            return;
        }
        ab2.b = n2 == 710 ? new H[]{new H(50, 22), new H(77, 20), new H(103, 20), new H(159, 3), new H(160, 35)} : new H[]{new H(50, 23), new H(77, 21), new H(103, 21), new H(159, 4), new H(160, 50)};
    }

    private static int option159(Object object) {
        if (object == null) {
            return 0;
        }
        try {
            Object[] objectArray = (Object[])MasterCostumeBonus.go(object, "d");
            if (objectArray == null) {
                return 0;
            }
            int n2 = 0;
            for (Object object2 : objectArray) {
                int n3;
                if (object2 == null || (n3 = MasterCostumeBonus.gi(object2, "cG")) < 0) continue;
                if (n3 == 710 || n3 == 711) {
                    MasterCostumeBonus.ensureOptions(object2);
                }
                int n4 = MasterCostumeBonus.gi(object2, "xk");
                int[] nArray = (int[])MasterCostumeBonus.go(object2, "cE");
                int[] nArray2 = (int[])MasterCostumeBonus.go(object2, "cF");
                for (int i = 0; i < n4 && i < nArray.length; ++i) {
                    if (nArray[i] != 159 || nArray2[i] <= n2) continue;
                    n2 = nArray2[i];
                }
            }
            return n2;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static boolean skill2(aK aK2) {
        if (aK2 == null || aK2.a == null) {
            return false;
        }
        byte by2 = aK2.a.K;
        return by2 == 1 || by2 == 3 || by2 == 5;
    }

    private static long mulSat(long l2, int n2) {
        if (l2 <= 0L || n2 <= 1) {
            return l2;
        }
        if (l2 > Long.MAX_VALUE / (long)n2) {
            return Long.MAX_VALUE;
        }
        return l2 * (long)n2;
    }

    private static void startBoost(aK aK2, int n2, long l2) {
        boostedSkill = aK2;
        boostedCastStamp = aK2.az;
        boostedCastUntil = l2 + 10000L;
        boostedMultiplier = n2;
        readyAt = l2 + 60000L;
        hudIcon = aK2 != null && aK2.a != null && aK2.a.gG > 0 ? aK2.a.gG : 540;
    }

    public static synchronized void onSkillCast(aK aK2) {
        if (!MasterCostumeBonus.skill2(aK2)) {
            return;
        }
        int n2 = MasterCostumeBonus.option159(MasterCostumeBonus.currentPlayer());
        if (n2 < 2) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        if (l2 < readyAt) {
            return;
        }
        MasterCostumeBonus.startBoost(aK2, n2, l2);
    }

    private static boolean hasInInventory(Object object, int n2) {
        if (object == null) {
            return false;
        }
        try {
            String[] stringArray = new String[]{"d", "e", "f"};
            for (int i = 0; i < stringArray.length; ++i) {
                Object[] objectArray = (Object[])MasterCostumeBonus.go(object, stringArray[i]);
                if (objectArray == null) continue;
                for (int j = 0; j < objectArray.length; ++j) {
                    Object object2 = objectArray[j];
                    if (object2 == null || MasterCostumeBonus.gi(object2, "cG") != n2) continue;
                    return true;
                }
            }
        }
        finally {
            return false;
        }
    }

    private static void message(String string) {
        try {
            Class<?> clazz = Class.forName("a.a.E");
            Method method = clazz.getMethod("B", String.class);
            method.invoke(null, string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean canBuy(int n2, Object object) {
        if (n2 != 711) {
            return true;
        }
        if (MasterCostumeOwnership.hasKame(object)) {
            return true;
        }
        MasterCostumeBonus.message("C\u1ea7n \u0111\u00e3 s\u1edf h\u1eefu C\u1ea3i trang Quy l\u00e3o Kam\u00ea \u0111\u1ec3 mua Jacky Chun.");
        return false;
    }

    public static String[] filterPurchaseRow(String[] stringArray, int n2) {
        if (stringArray == null) {
            return null;
        }
        return MasterCostumeBonus.canBuy(n2, MasterCostumeBonus.currentPlayer()) ? stringArray : null;
    }

    private static Object currentPlayer() {
        r_0 r_02 = r_0.a();
        if (r_02 == null) {
            return null;
        }
        return r_02.var_a_a_H_b;
    }

    private static String timeText(long l2) {
        long l3 = (l2 + 999L) / 1000L;
        if (l3 < 0L) {
            l3 = 0L;
        }
        return l3 + "s";
    }

    public static void drawHud(q_0 q_02) {
        if (q_02 == null) {
            return;
        }
        long l2 = readyAt - ServerGameClock.nowMillis();
        if (l2 <= 0L || readyAt == 0L) {
            return;
        }
        try {
            int n2 = hudIcon > 0 ? hudIcon : 540;
            int n3 = ai_0.jZ - 104;
            int n4 = 55;
            if (n3 < 16) {
                n3 = 16;
            }
            aq_0.b(q_02, n2, n3, n4, 0, 3);
            bP.c.a(q_02, MasterCostumeBonus.timeText(l2), n3, n4 + 15, 2, bP.f);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        boostedCastStamp = Long.MIN_VALUE;
    }
}

