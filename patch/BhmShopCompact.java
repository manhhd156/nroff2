/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BookSystem;
import patch.DH23;

public final class BhmShopCompact {
    private static boolean submenu;
    private static boolean compactRootActive;
    private static boolean ready;
    private static Class menuClass;
    private static Field menuText;
    private static Field menuLabels;
    private static Field menuActions;
    private static Field menuData;
    private static Constructor menuCtor;

    private BhmShopCompact() {
    }

    private static synchronized boolean init() {
        if (ready) {
            return true;
        }
        try {
            menuClass = Class.forName("a.a.a.C$a");
            menuText = menuClass.getField("hY");
            menuLabels = menuClass.getField("aH");
            menuActions = menuClass.getField("df");
            menuData = menuClass.getField("dg");
            Class<?> clazz = Class.forName("java.lang.String");
            Class<?> clazz2 = Class.forName("[Ljava.lang.String;");
            Class<?> clazz3 = Class.forName("[I");
            menuCtor = menuClass.getConstructor(clazz, clazz2, clazz3, clazz3);
            ready = true;
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static Object appendHatMitBookMenu(Object object, int n2, int n3) {
        compactRootActive = false;
        if (n2 == 21 && n3 == 84) {
            submenu = false;
            Object object2 = BhmShopCompact.compactSupermarket(object);
            if (object2 != object) {
                compactRootActive = true;
            }
            object = object2;
        }
        return BookSystem.appendHatMitBookMenu(object, n2, n3);
    }

    private static Object compactSupermarket(Object object) {
        if (object == null || !BhmShopCompact.init()) {
            return object;
        }
        try {
            String string = (String)menuText.get(object);
            String[] stringArray = (String[])menuLabels.get(object);
            int[] nArray = (int[])menuActions.get(object);
            int[] nArray2 = (int[])menuData.get(object);
            if (stringArray == null || nArray == null || nArray2 == null) {
                return object;
            }
            int n2 = stringArray.length;
            if (n2 < 3 || nArray.length != n2 || nArray2.length != n2) {
                return object;
            }
            if (nArray[0] != 1 || nArray2[0] != 6 || nArray[1] != 1 || nArray2[1] != 7 || nArray[2] != 1 || nArray2[2] != 8) {
                return object;
            }
            String[] stringArray2 = new String[n2 - 2];
            int[] nArray3 = new int[n2 - 2];
            int[] nArray4 = new int[n2 - 2];
            stringArray2[0] = "C\u1eeda h\u00e0ng b\u00f9a";
            nArray3[0] = 0;
            nArray4[0] = 0;
            if (n2 > 3) {
                System.arraycopy(stringArray, 3, stringArray2, 1, n2 - 3);
                System.arraycopy(nArray, 3, nArray3, 1, n2 - 3);
                System.arraycopy(nArray2, 3, nArray4, 1, n2 - 3);
            }
            return menuCtor.newInstance(string, stringArray2, nArray3, nArray4);
        }
        catch (Throwable throwable) {
            return object;
        }
    }

    public static boolean menuHandleSelect(int n2, int n3, int n4) {
        if (n2 == 21 && n3 == 84) {
            if (submenu) {
                submenu = false;
                if (n4 >= 0 && n4 <= 2) {
                    BhmShopCompact.openCharmShop(6 + n4);
                }
                return true;
            }
            if (compactRootActive && n4 == 0) {
                submenu = true;
                BhmShopCompact.showCharmSubmenu();
                return true;
            }
        }
        return DH23.menuHandleSelect(n2, n3, n4);
    }

    private static void showCharmSubmenu() {
        try {
            Class<?> clazz = Class.forName("a.am");
            Class<?> clazz2 = Class.forName("a.bV");
            Method method = clazz.getMethod("a", Short.TYPE);
            Object object = method.invoke(null, (short)21);
            if (object == null) {
                submenu = false;
                return;
            }
            Method method2 = clazz.getMethod("a", Class.forName("[Ljava.lang.String;"), clazz2);
            method2.invoke(null, new String[]{"B\u00f9a 1 gi\u1edd", "B\u00f9a 8 gi\u1edd", "B\u00f9a 1 th\u00e1ng"}, object);
            Class<?> clazz3 = Class.forName("patch.KKRBridge");
            Method method3 = clazz3.getMethod("npcMenuText", Class.forName("java.lang.String"), clazz2);
            method3.invoke(null, "C\u1eeda h\u00e0ng b\u00f9a", object);
        }
        catch (Throwable throwable) {
            submenu = false;
        }
    }

    private static void openCharmShop(int n2) {
        try {
            Class<?> clazz = Class.forName("a.a.O");
            Method method = clazz.getMethod("ap", Integer.TYPE);
            method.invoke(null, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

