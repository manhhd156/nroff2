/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.bv_0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.KKRBridge;
import patch.KKRCombatFix;
import patch.KKRDH23;
import patch.KKRSuperLeagueExact;
import patch.KKRTierCup;
import patch.ServerGameClock;
import patch.TierCupNativeClock;
import patch.TierCupPopup;

public final class KKRTierCupMenuFix {
    private static final String[] DIV = new String[]{"Nhi \u0111\u1ed3ng", "Si\u00eau c\u1ea5p 1", "Si\u00eau c\u1ea5p 2", "Si\u00eau c\u1ea5p 3", "Ngo\u1ea1i h\u1ea1ng"};
    private static final int[] GEM = new int[]{2, 4, 6, 8, 0};
    private static int menuMode = 0;
    private static int confirmCup = -1;

    private KKRTierCupMenuFix() {
    }

    public static Object menuRoute(int n2, int n3, Object object) {
        if (n2 != 23 || n3 != 52) {
            return null;
        }
        menuMode = 0;
        confirmCup = -1;
        try {
            if (KKRTierCupMenuFix.getBool("registered")) {
                int n4 = KKRTierCupMenuFix.safeDivision();
                long l2 = KKRTierCupMenuFix.getLong("registerUntil") - ServerGameClock.nowMillis();
                long l3 = l2 <= 0L ? 0L : (l2 + 999L) / 1000L;
                String string = "B\u1ea1n \u0111\u00e3 \u0111\u0103ng k\u00fd gi\u1ea3i " + DIV[n4] + "\nTr\u1eadn \u0111\u1ea5u b\u1eaft \u0111\u1ea7u sau " + l3 + " gi\u00e2y";
                return KKRTierCupMenuFix.menu(string, new String[]{"Danh s\u00e1ch\nth\u00ed sinh", "H\u1ee7y\n\u0111\u0103ng k\u00fd", "Gi\u1ea3i\nSi\u00eau H\u1ea1ng", "\u0110\u1ea1i H\u1ed9i\nV\u00f5 Thu\u1eadt\nL\u1ea7n th\u1ee9\n23", "\u0110\u00f3ng"});
            }
            if (KKRTierCupMenuFix.getBool("active")) {
                int n5 = KKRTierCupMenuFix.safeDivision();
                return KKRTierCupMenuFix.menu("Gi\u1ea3i " + DIV[n5] + " \u0111ang di\u1ec5n ra.", new String[]{"\u0110\u00f3ng"});
            }
            int n6 = KKRTierCupMenuFix.currentCup();
            if (n6 >= 0) {
                String string = "Ch\u00e0o m\u1eebng b\u1ea1n \u0111\u1ebfn v\u1edbi \u0111\u1ea1i h\u1ed9i v\u00f5 thu\u1eadt\nGi\u1ea3i " + DIV[n6] + " \u0111ang di\u1ec5n ra. Sau khi \u0111\u0103ng k\u00fd, h\u00e3y c\u00f3 m\u1eb7t t\u1ea1i \u0111\u00e2y sau 30 gi\u00e2y \u0111\u1ec3 v\u00e0o thi \u0111\u1ea5u";
                return KKRTierCupMenuFix.menu(string, new String[]{"Th\u00f4ng tin\nChi ti\u1ebft", "\u0110\u0103ng k\u00fd\ngi\u1ea3i \u0111\u1ea5u", "Gi\u1ea3i\nSi\u00eau H\u1ea1ng", "\u0110\u1ea1i H\u1ed9i\nV\u00f5 Thu\u1eadt\nL\u1ea7n th\u1ee9\n23", "\u0110\u00f3ng"});
            }
            String string = "Hi\u1ec7n ch\u01b0a c\u00f3 gi\u1ea3i \u0111\u1ea5u th\u01b0\u1eddng. Gi\u1ea3i ti\u1ebfp theo b\u1eaft \u0111\u1ea7u l\u00fac " + KKRTierCupMenuFix.nextHour() + "h.";
            return KKRTierCupMenuFix.menu(string, new String[]{"Th\u00f4ng tin\nChi ti\u1ebft", "Gi\u1ea3i\nSi\u00eau H\u1ea1ng", "\u0110\u1ea1i H\u1ed9i\nV\u00f5 Thu\u1eadt\nL\u1ea7n th\u1ee9\n23", "\u0110\u00f3ng"});
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static boolean menuHandleSelect(int n2, int n3, int n4) {
        int n5 = TierCupPopup.intercept(n2, n3, n4);
        if (n5 != -1) {
            return n5 != 0;
        }
        if (n2 != 23 || n3 != 52) {
            return false;
        }
        try {
            if (menuMode == 1) {
                n5 = confirmCup;
                menuMode = 0;
                confirmCup = -1;
                if (n4 == 0) {
                    int n6 = KKRTierCupMenuFix.currentCup();
                    if (n5 < 0 || n6 != n5) {
                        KKRBridge.msg("Gi\u1ea3i \u0111\u1ea5u hi\u1ec7n t\u1ea1i \u0111\u00e3 thay \u0111\u1ed5i, vui l\u00f2ng \u0111\u0103ng k\u00fd l\u1ea1i.");
                        return true;
                    }
                    KKRTierCupMenuFix.clearOtherTournamentRuntimes();
                    KKRTierCupMenuFix.callTierPrivate("register", new Class[]{Integer.TYPE}, new Object[]{n5});
                }
                return true;
            }
            if (KKRTierCupMenuFix.getBool("registered")) {
                if (n4 == 0) {
                    KKRTierCupMenuFix.callTierPrivate("showEntrants", new Class[0], new Object[0]);
                } else if (n4 == 1) {
                    KKRTierCupMenuFix.callTierPrivate("cancelRegistration", new Class[]{String.class, Boolean.TYPE}, new Object[]{"B\u1ea1n \u0111\u00e3 h\u1ee7y \u0111\u0103ng k\u00fd th\u00e0nh c\u00f4ng.", Boolean.FALSE});
                } else if (n4 == 2) {
                    KKRTierCupMenuFix.enterSuperLeague();
                } else if (n4 == 3) {
                    KKRTierCupMenuFix.enterDH23();
                }
                return true;
            }
            if (KKRTierCupMenuFix.getBool("active")) {
                return true;
            }
            n5 = KKRTierCupMenuFix.currentCup();
            if (n5 >= 0) {
                if (n4 == 0) {
                    KKRTierCupMenuFix.showInfo();
                } else if (n4 == 1) {
                    KKRTierCupMenuFix.showConfirm(n5);
                } else if (n4 == 2) {
                    KKRTierCupMenuFix.enterSuperLeague();
                } else if (n4 == 3) {
                    KKRTierCupMenuFix.enterDH23();
                }
                return true;
            }
            if (n4 == 0) {
                KKRTierCupMenuFix.showInfo();
            } else if (n4 == 1) {
                KKRTierCupMenuFix.enterSuperLeague();
            } else if (n4 == 2) {
                KKRTierCupMenuFix.enterDH23();
            }
            return true;
        }
        catch (Throwable throwable) {
            KKRBridge.msg("Kh\u00f4ng th\u1ec3 m\u1edf \u0111\u0103ng k\u00fd gi\u1ea3i \u0111\u1ea5u.");
            return true;
        }
    }

    private static void showConfirm(int n2) {
        menuMode = 1;
        confirmCup = n2;
        String string = "Hi\u1ec7n \u0111ang c\u00f3 gi\u1ea3i \u0111\u1ea5u " + DIV[n2] + ", b\u1ea1n c\u00f3 mu\u1ed1n \u0111\u0103ng k\u00fd kh\u00f4ng?";
        String[] stringArray = new String[]{KKRTierCupMenuFix.feeLabel(n2), "T\u1eeb ch\u1ed1i"};
        try {
            bv_0 bv_02 = am.a((short)23);
            if (bv_02 != null) {
                am.a(stringArray, bv_02);
                KKRBridge.npcMenuText(string, bv_02);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        KKRBridge.msg(string + "\n" + KKRTierCupMenuFix.feeLabel(n2));
    }

    private static String feeLabel(int n2) {
        if (n2 == 4) {
            return "Ngo\u1ea1i h\u1ea1ng\n(10k v\u00e0ng)";
        }
        return DIV[n2] + "\n(" + GEM[n2] + " ng\u1ecdc)";
    }

    private static int currentCup() {
        int n2 = TierCupNativeClock.now().get(11);
        switch (n2) {
            case 8: 
            case 14: 
            case 18: {
                return 0;
            }
            case 9: 
            case 13: 
            case 19: {
                return 1;
            }
            case 10: 
            case 15: 
            case 20: {
                return 2;
            }
            case 11: 
            case 16: 
            case 21: {
                return 3;
            }
            case 12: 
            case 17: 
            case 22: 
            case 23: {
                return 4;
            }
        }
        return -1;
    }

    private static int nextHour() {
        int n2 = TierCupNativeClock.now().get(11) + 1;
        if (n2 > 23 || n2 < 8) {
            return 8;
        }
        return n2;
    }

    private static int safeDivision() {
        try {
            int n2 = KKRTierCupMenuFix.getInt("division");
            return n2 >= 0 && n2 < DIV.length ? n2 : 0;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static Object menu(String string, String[] stringArray) throws Exception {
        Class<?> clazz = Class.forName("a.a.a.C$a");
        Constructor<?> constructor = clazz.getConstructor(String.class, String[].class, int[].class, int[].class);
        return constructor.newInstance(string, stringArray, new int[stringArray.length], new int[stringArray.length]);
    }

    private static Field tierField(String string) throws Exception {
        Field field = KKRTierCup.class.getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static boolean getBool(String string) throws Exception {
        return KKRTierCupMenuFix.tierField(string).getBoolean(null);
    }

    private static int getInt(String string) throws Exception {
        return KKRTierCupMenuFix.tierField(string).getInt(null);
    }

    private static long getLong(String string) throws Exception {
        return KKRTierCupMenuFix.tierField(string).getLong(null);
    }

    private static Object callTierPrivate(String string, Class<?>[] classArray, Object[] objectArray) throws Exception {
        Method method = KKRTierCup.class.getDeclaredMethod(string, classArray);
        method.setAccessible(true);
        return method.invoke(null, objectArray);
    }

    private static void clearOtherTournamentRuntimes() {
        try {
            KKRSuperLeagueExact.reset(true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            Method method = KKRDH23.class.getDeclaredMethod("resetFight", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(null, Boolean.TRUE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            KKRCombatFix.removeKKRBoss();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void enterSuperLeague() {
        try {
            KKRSuperLeagueExact.reset(true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        KKRBridge.teleport(113, 384, 360);
    }

    private static void enterDH23() {
        try {
            Method method = KKRDH23.class.getDeclaredMethod("enter", new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            KKRBridge.teleport(186, 335, 360);
        }
    }

    private static void showInfo() {
        TierCupPopup.showInfo();
    }
}

