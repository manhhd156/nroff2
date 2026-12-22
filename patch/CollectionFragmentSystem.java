/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.I;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.Random;
import patch.BrolyZFragment504;
import patch.CollectionActorSession;
import patch.CollectionCardBonus;
import patch.CollectionScopeStore;

public final class CollectionFragmentSystem {
    private static final int MAGIC = 1129270352;
    private static final int VERSION = 1;
    private static final int TRACKED = 19;
    private static final int PER_LEVEL = 100;
    private static final int MAX_TOTAL = 300;
    private static final String GLOBAL_KEY = "collection_progress_global_v1";
    private static final int[] totals = new int[25];
    private static final Random RNG = new Random();
    private static boolean loaded;
    private static boolean hadPersistentData;
    private static final String[] NAMES;

    private CollectionFragmentSystem() {
    }

    private static int clampTotal(int n2) {
        if (n2 < 0) {
            return 0;
        }
        if (n2 > 300) {
            return 300;
        }
        return n2;
    }

    private static int levelOfTotal(int n2) {
        if (n2 >= 300) {
            return 3;
        }
        if (n2 >= 200) {
            return 2;
        }
        if (n2 >= 100) {
            return 1;
        }
        return 0;
    }

    private static int barProgressOfTotal(int n2) {
        if (n2 >= 300) {
            return 100;
        }
        return n2 % 100;
    }

    private static synchronized void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        byte[] byArray = CollectionScopeStore.a(GLOBAL_KEY);
        if (byArray == null || byArray.length == 0) {
            return;
        }
        try {
            int n2;
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1129270352) {
                return;
            }
            int n3 = dataInputStream.readUnsignedByte();
            if (n3 != 1) {
                return;
            }
            int n4 = dataInputStream.readUnsignedByte();
            int n5 = n4 < 25 ? n4 : 25;
            for (n2 = 0; n2 < n5; ++n2) {
                CollectionFragmentSystem.totals[n2] = CollectionFragmentSystem.clampTotal(dataInputStream.readUnsignedShort());
            }
            for (n2 = n5; n2 < n4; ++n2) {
                dataInputStream.readUnsignedShort();
            }
            hadPersistentData = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static synchronized void saveGlobal() {
        CollectionFragmentSystem.ensureLoaded();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1129270352);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeByte(25);
            for (int i = 0; i < 25; ++i) {
                dataOutputStream.writeShort(CollectionFragmentSystem.clampTotal(totals[i]));
            }
            dataOutputStream.flush();
            CollectionScopeStore.a(GLOBAL_KEY, byteArrayOutputStream.toByteArray());
            hadPersistentData = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void syncIntoOffline() {
        CollectionFragmentSystem.ensureLoaded();
        try {
            Class<?> clazz = Class.forName("patch.CollectionOffline");
            Field field = clazz.getDeclaredField("levels");
            Field field2 = clazz.getDeclaredField("fragments");
            field.setAccessible(true);
            field2.setAccessible(true);
            byte[] byArray = (byte[])field.get(null);
            int[] nArray = (int[])field2.get(null);
            if (byArray == null || nArray == null) {
                return;
            }
            int n2 = Math.min(21, Math.min(byArray.length, nArray.length));
            for (int i = 0; i < n2; ++i) {
                int n3 = totals[i];
                byArray[i] = (byte)CollectionFragmentSystem.levelOfTotal(n3);
                nArray[i] = CollectionFragmentSystem.barProgressOfTotal(n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void applyCard(I i, int n2) {
        if (i == null || n2 < 0 || n2 >= 25) {
            return;
        }
        CollectionFragmentSystem.ensureLoaded();
        int n3 = totals[n2];
        int n4 = CollectionFragmentSystem.levelOfTotal(n3);
        int n5 = CollectionFragmentSystem.barProgressOfTotal(n3);
        i.H = (byte)n4;
        i.a((byte)n5, (byte)100);
        if (n2 == 18) {
            i.ft = n4 >= 3 ? 14249 : (n4 >= 2 ? 14248 : 14247);
        }
    }

    private static int fragmentIndex(int n2) {
        if (n2 == 2151) {
            return 23;
        }
        if (n2 == 2150) {
            return 22;
        }
        if (n2 == 2147) {
            return 21;
        }
        if (n2 == 2101) {
            return 20;
        }
        if (n2 == 2100) {
            return 19;
        }
        if (n2 >= 828 && n2 <= 842) {
            return n2 - 828;
        }
        if (n2 == 859) {
            return 15;
        }
        if (n2 == 956) {
            return 16;
        }
        if (n2 == 1204) {
            return 17;
        }
        if (n2 == 1791 || n2 == 1792 || n2 == 1793) {
            return 18;
        }
        return BrolyZFragment504.fragmentOrMinus1(n2);
    }

    private static boolean isCorrectOozaruFragment(int n2, int n3) {
        if (n3 < 100) {
            return n2 == 1791;
        }
        if (n3 < 200) {
            return n2 == 1792;
        }
        if (n3 < 300) {
            return n2 == 1793;
        }
        return false;
    }

    private static int getIntField(Object object, String string, int n2) {
        if (object == null) {
            return n2;
        }
        try {
            Field field = object.getClass().getField(string);
            return field.getInt(object);
        }
        catch (Throwable throwable) {
            try {
                Field field = object.getClass().getDeclaredField(string);
                field.setAccessible(true);
                return field.getInt(object);
            }
            catch (Throwable throwable2) {
                return n2;
            }
        }
    }

    private static void setIntField(Object object, String string, int n2) {
        if (object == null) {
            return;
        }
        try {
            Field field;
            try {
                field = object.getClass().getField(string);
            }
            catch (Throwable throwable) {
                field = object.getClass().getDeclaredField(string);
                field.setAccessible(true);
            }
            field.setInt(object, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean isEmptyItem(Object object) {
        if (object == null) {
            return true;
        }
        try {
            Method method = object.getClass().getMethod("av", new Class[0]);
            Object object2 = method.invoke(object, new Object[0]);
            return object2 instanceof Boolean && (Boolean)object2 != false;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void notifyText(String string) {
        try {
            Class<?> clazz = Class.forName("a.a.E");
            Method method = clazz.getMethod("B", String.class);
            method.invoke(null, string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void consumeOne(Object object, Object object2) {
        Object object3;
        GenericDeclaration genericDeclaration;
        GenericDeclaration genericDeclaration2;
        int n2 = CollectionFragmentSystem.getIntField(object2, "xh", 1);
        if (n2 > 1) {
            CollectionFragmentSystem.setIntField(object2, "xh", n2 - 1);
        } else {
            try {
                genericDeclaration2 = object2.getClass().getMethod("clear", new Class[0]);
                ((Method)genericDeclaration2).invoke(object2, new Object[0]);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        try {
            genericDeclaration2 = Class.forName("a.a.H");
            genericDeclaration = Class.forName("a.a.x");
            object3 = ((Class)genericDeclaration).getMethod("b", new Class[]{genericDeclaration2, Boolean.TYPE});
            ((Method)object3).invoke(null, object, Boolean.TRUE);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            genericDeclaration2 = Class.forName("a.a.r");
            genericDeclaration = ((Class)genericDeclaration2).getMethod("a", new Class[0]);
            object3 = ((Method)genericDeclaration).invoke(null, new Object[0]);
            if (object3 != null) {
                Method method = ((Class)genericDeclaration2).getMethod("fL", new Class[0]);
                method.invoke(object3, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void mirrorCurrentProfile() {
        try {
            Class<?> clazz = Class.forName("patch.CollectionOffline");
            Method method = clazz.getDeclaredMethod("save", new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean use(Object object, Object object2) {
        if (object == null || object2 == null || CollectionFragmentSystem.isEmptyItem(object2)) {
            CollectionCardBonus.refreshPlayerStats();
            return false;
        }
        int n2 = CollectionFragmentSystem.getIntField(object2, "cG", -1);
        int n3 = CollectionFragmentSystem.fragmentIndex(n2);
        if (n3 < 0 || n3 >= 25) {
            CollectionCardBonus.refreshPlayerStats();
            return false;
        }
        CollectionFragmentSystem.ensureLoaded();
        int n4 = totals[n3];
        if (n4 >= 300) {
            CollectionFragmentSystem.notifyText(NAMES[n3] + " \u0111\u00e3 \u0111\u1ea1t c\u1ea5p s\u01b0u t\u1ea7m t\u1ed1i \u0111a Lv.3");
            CollectionCardBonus.refreshPlayerStats();
            return true;
        }
        if (n3 == 18 && !CollectionFragmentSystem.isCorrectOozaruFragment(n2, n4)) {
            int n5;
            int n6 = n4 < 100 ? 1791 : (n5 = n4 < 200 ? 1792 : 1793);
            int n7 = n4 < 100 ? 1 : (n4 < 200 ? 2 : 3);
            CollectionFragmentSystem.notifyText("C\u1ea7n \u0111\u00fang m\u1ea3nh Oozaru Lv." + n7 + " (ID " + n5 + ")");
            CollectionCardBonus.refreshPlayerStats();
            return true;
        }
        CollectionFragmentSystem.totals[n3] = n4 + 1;
        CollectionFragmentSystem.consumeOne(object, object2);
        CollectionFragmentSystem.saveGlobal();
        CollectionFragmentSystem.syncIntoOffline();
        CollectionFragmentSystem.mirrorCurrentProfile();
        int n8 = totals[n3];
        int n9 = CollectionFragmentSystem.levelOfTotal(n8);
        int n10 = CollectionFragmentSystem.barProgressOfTotal(n8);
        if (n8 == 100 || n8 == 200 || n8 == 300) {
            CollectionFragmentSystem.notifyText(NAMES[n3] + " \u0111\u00e3 l\u00ean Lv." + n9);
        } else {
            CollectionFragmentSystem.notifyText(NAMES[n3] + " - ti\u1ebfn \u0111\u1ed9 Lv." + (n9 + 1) + ": " + n10 + "/100");
        }
        CollectionCardBonus.refreshPlayerStats();
        return true;
    }

    private static boolean needsFragment(int n2) {
        int n3 = CollectionFragmentSystem.fragmentIndex(n2);
        if (n3 < 0 || n3 >= 25) {
            return false;
        }
        return totals[n3] < 300;
    }

    public static int[] rollWheelFragmentOrNull(int n2) {
        CollectionFragmentSystem.ensureLoaded();
        int n3 = RNG.nextInt(10000);
        if (n3 < 500) {
            int[] nArray = new int[12];
            int n4 = 0;
            for (int i = 828; i <= 839; ++i) {
                if (!CollectionFragmentSystem.needsFragment(i)) continue;
                nArray[n4++] = i;
            }
            if (n4 > 0) {
                return new int[]{nArray[RNG.nextInt(n4)], 1};
            }
            return null;
        }
        int n5 = (n3 - 500) / 50;
        if (n3 >= 500 && n3 < 850) {
            int n6;
            switch (n5) {
                case 0: {
                    n6 = 840;
                    break;
                }
                case 1: {
                    n6 = 841;
                    break;
                }
                case 2: {
                    n6 = 842;
                    break;
                }
                case 3: {
                    n6 = 859;
                    break;
                }
                case 4: {
                    n6 = 956;
                    break;
                }
                case 5: {
                    n6 = 1204;
                    break;
                }
                case 6: {
                    n6 = CollectionFragmentSystem.currentOozaruFragment();
                    break;
                }
                default: {
                    n6 = -1;
                }
            }
            if (n6 > 0 && CollectionFragmentSystem.needsFragment(n6)) {
                return new int[]{n6, 1};
            }
        }
        return null;
    }

    public static int[] rollLuckyWheelSpecialOrNull() {
        return CollectionFragmentSystem.rollWheelFragmentOrNull(0);
    }

    private static int currentOozaruFragment() {
        int n2 = totals[18];
        if (n2 < 100) {
            return 1791;
        }
        if (n2 < 200) {
            return 1792;
        }
        if (n2 < 300) {
            return 1793;
        }
        return -1;
    }

    public static int totalUsed(int n2) {
        CollectionActorSession.syncAndFragmentEnsure();
        return n2 >= 0 && n2 < 25 ? totals[n2] : 0;
    }

    public static int level(int n2) {
        return CollectionFragmentSystem.levelOfTotal(CollectionFragmentSystem.totalUsed(n2));
    }

    static {
        String[] stringArray = new String[25];
        stringArray[0] = "Kh\u1ee7ng long";
        stringArray[1] = "L\u1ee3n l\u00f2i";
        stringArray[2] = "Qu\u1ef7 \u0111\u1ea5t";
        stringArray[3] = "Kh\u1ee7ng long m\u1eb9";
        stringArray[4] = "L\u1ee3n l\u00f2i m\u1eb9";
        stringArray[5] = "Qu\u1ef7 \u0111\u1ea5t m\u1eb9";
        stringArray[6] = "Th\u1eb1n l\u1eb1n bay";
        stringArray[7] = "Phi long";
        stringArray[8] = "Qu\u1ef7 bay";
        stringArray[9] = "L\u00ednh \u0111\u1ed9c nh\u00e3n";
        stringArray[10] = "L\u00ednh \u0111\u1ed9c nh\u00e3n";
        stringArray[11] = "S\u00f3i x\u00e1m";
        stringArray[12] = "Trung \u00fay Tr\u1eafng";
        stringArray[13] = "Ninja \u00e1o T\u00edm";
        stringArray[14] = "Trung \u00fay Xanh L\u01a1";
        stringArray[15] = "\u0110\u1ed9c Nh\u00e3n";
        stringArray[16] = "\u0110\u1ed9i tr\u01b0\u1edfng V\u00e0ng";
        stringArray[17] = "R\u1ed3ng th\u1ea7n Namec";
        stringArray[18] = "Oozaru";
        NAMES = stringArray;
        CollectionFragmentSystem.NAMES[19] = "Black Goku Rose";
        CollectionFragmentSystem.NAMES[20] = "Gohan Beast";
        CollectionFragmentSystem.NAMES[21] = "Vegeta Ultra Ego";
        CollectionFragmentSystem.NAMES[22] = "Goku Mastered UI";
        CollectionFragmentSystem.NAMES[23] = "Broly DBS";
        CollectionFragmentSystem.NAMES[24] = "Broly Z";
    }
}

