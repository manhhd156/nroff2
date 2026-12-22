/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import patch.BeastExitGuard;
import patch.KKRBridge;

public final class BeastSecretBase {
    private static final int BAMBOO_MAP = 27;
    private static final int GUARD_NPC = 25;
    private static final int SECRET_MAP = 213;

    private BeastSecretBase() {
    }

    public static void installMap(String[][] stringArray) {
        if (stringArray == null) {
            return;
        }
        String[] stringArray2 = null;
        int n2 = -1;
        for (int i = 0; i < stringArray.length; ++i) {
            String[] stringArray3 = stringArray[i];
            if (stringArray3 == null) {
                if (n2 != -1 || i < 170) continue;
                n2 = i;
                continue;
            }
            if (stringArray3.length == 0) continue;
            if ("213".equals(stringArray3[0])) {
                return;
            }
            if (!"212".equals(stringArray3[0])) continue;
            stringArray2 = stringArray3;
        }
        if (stringArray2 == null || n2 < 0) {
            return;
        }
        String[] stringArray4 = new String[stringArray2.length];
        System.arraycopy(stringArray2, 0, stringArray4, 0, stringArray2.length);
        stringArray4[0] = "213";
        stringArray4[1] = "C\u0103n c\u1ee9 b\u00ed m\u1eadt";
        stringArray[n2] = stringArray4;
    }

    public static Object extend(Object object, int n2, int n3) {
        if (object == null || n2 != 25 || n3 != 27) {
            return object;
        }
        try {
            int n4;
            Class<?> clazz = Class.forName("a.a.a.C$a");
            Field field = clazz.getField("aH");
            Field field2 = clazz.getField("df");
            Field field3 = clazz.getField("dg");
            String[] stringArray = (String[])field.get(object);
            int[] nArray = (int[])field2.get(object);
            int[] nArray2 = (int[])field3.get(object);
            if (stringArray == null || nArray == null || nArray2 == null) {
                return object;
            }
            int n5 = stringArray.length;
            if (n5 < 2 || nArray.length != n5 || nArray2.length != n5) {
                return object;
            }
            for (n4 = 0; n4 < n5; ++n4) {
                if (stringArray[n4] == null || stringArray[n4].indexOf("C\u0103n c\u1ee9") < 0) continue;
                return object;
            }
            n4 = n5 - 1;
            String[] stringArray2 = new String[n5 + 1];
            int[] nArray3 = new int[n5 + 1];
            int[] nArray4 = new int[n5 + 1];
            System.arraycopy(stringArray, 0, stringArray2, 0, n4);
            System.arraycopy(nArray, 0, nArray3, 0, n4);
            System.arraycopy(nArray2, 0, nArray4, 0, n4);
            stringArray2[n4] = "C\u0103n c\u1ee9\nb\u00ed m\u1eadt";
            nArray3[n4] = 5;
            nArray4[n4] = 0;
            System.arraycopy(stringArray, n4, stringArray2, n4 + 1, n5 - n4);
            System.arraycopy(nArray, n4, nArray3, n4 + 1, n5 - n4);
            System.arraycopy(nArray2, n4, nArray4, n4 + 1, n5 - n4);
            Constructor<?> constructor = clazz.getConstructor(String.class, String[].class, int[].class, int[].class);
            String string = (String)clazz.getField("hY").get(object);
            return constructor.newInstance(string, stringArray2, nArray3, nArray4);
        }
        catch (Throwable throwable) {
            return object;
        }
    }

    public static boolean onPacket(byte[] byArray, int n2) {
        if (byArray == null || byArray.length < 3 || n2 != 27) {
            return false;
        }
        int n3 = (byArray[0] & 0xFF) << 8 | byArray[1] & 0xFF;
        if (n3 != 25) {
            return false;
        }
        if ((byArray[2] & 0xFF) != 1) {
            return false;
        }
        if (!BeastSecretBase.gatedTravel(213, 480, 504)) {
            BeastSecretBase.warnTravelFailure();
        }
        return true;
    }

    private static void warnTravelFailure() {
        try {
            Class<?> clazz = Class.forName("a.a.E");
            clazz.getMethod("B", String.class).invoke(null, "Kh\u00f4ng th\u1ec3 v\u00e0o C\u0103n c\u1ee9 b\u00ed m\u1eadt l\u00fac n\u00e0y.");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean gatedTravel(int n2, int n3, int n4) {
        Object object = KKRBridge.player();
        if (object == null || KKRBridge.playerPower(object) <= 80000000000L) {
            KKRBridge.msg("C\u1ed1 g\u1eafng t\u0103ng s\u1ee9c m\u1ea1nh l\u00ean 80 t\u1ef7 \u0111i");
            return true;
        }
        BeastExitGuard.captureEntry();
        return KKRBridge.teleport(n2, n3, n4);
    }
}

