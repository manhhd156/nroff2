/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.aE;
import a.bl_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Calendar;
import java.util.Random;
import patch.DailyQuestBridge;
import patch.MonkeyTailBuff;
import patch.PlayerScope;
import patch.RubyCurrency;
import patch.ServerGameClock;
import patch.Store;

public final class DailyQuest
implements aE {
    public static final DailyQuest INSTANCE = new DailyQuest();
    private static final int NPC_OX = 17;
    private static final int MAP_KARIN = 47;
    private static final int MAP_MARKET = 84;
    private static final int DAILY_LIMIT = 10;
    private static final int GOLD_TASK = 58;
    private static final int SAVE_MAGIC = 1146171697;
    private static final Random RNG = new Random();
    private static final int[] MOB_IDS = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 16, 17, 18, 13, 14, 15, 31, 32, 33, 19, 20, 21, 25, 26, 27, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69};
    private static final String[] NAMES = new String[]{"kh\u1ee7ng long", "l\u1ee3n l\u00f2i", "qu\u1ef7 \u0111\u1ea5t", "kh\u1ee7ng long m\u1eb9", "l\u1ee3n l\u00f2i m\u1eb9", "qu\u1ef7 \u0111\u1ea5t m\u1eb9", "th\u1eb1n l\u1eb1n bay", "phi long", "qu\u1ef7 bay", "th\u1eb1n l\u1eb1n m\u1eb9", "phi long m\u1eb9", "qu\u1ef7 bay m\u1eb9", "heo r\u1eebng", "heo da xanh", "heo xayda", "\u1ed1c m\u01b0\u1ee3n h\u1ed3n", "\u1ed1c s\u00ean", "heo xayda m\u1eb9", "kh\u1ee7ng t\u1eb7c", "qu\u1ef7 \u0111\u1ea7u to", "qu\u1ef7 \u0111\u1ecba ng\u1ee5c", "heo r\u1eebng m\u1eb9", "heo xanh m\u1eb9", "alien", "Tambourine", "Drum", "Akkuman", "Nappa", "Soldier", "Appule", "Raspberry", "th\u1eb1n l\u1eb1n xanh", "qu\u1ef7 \u0111\u1ea7u nh\u1ecdn", "qu\u1ef7 \u0111\u1ea7u v\u00e0ng", "qu\u1ef7 da t\u00edm", "qu\u1ef7 gi\u00e0", "c\u00e1 s\u1ea5u", "d\u01a1i da xanh", "qu\u1ef7 chim", "l\u00ednh \u0111\u1ea7u tr\u1ecdc", "l\u00ednh tai d\u00e0i", "l\u00ednh v\u0169 tr\u1ee5", "kh\u1ec9 l\u00f4ng \u0111en", "kh\u1ec9 gi\u00e1p s\u1eaft", "kh\u1ec9 l\u00f4ng \u0111\u1ecf", "kh\u1ec9 l\u00f4ng v\u00e0ng", "X\u00ean con c\u1ea5p 1", "X\u00ean con c\u1ea5p 2", "X\u00ean con c\u1ea5p 3", "X\u00ean con c\u1ea5p 4", "X\u00ean con c\u1ea5p 5", "X\u00ean con c\u1ea5p 6", "X\u00ean con c\u1ea5p 7", "X\u00ean con c\u1ea5p 8", "Tai t\u00edm", "Abo", "Kado", "Da xanh", "v\u00e0ng"};
    private static boolean loaded;
    private static String loadedKey;
    private static int task;
    private static int difficulty;
    private static int progress;
    private static int target;
    private static int remaining;
    private static int dayKey;

    private DailyQuest() {
    }

    public static boolean onNpcSelect(int n2, int n3, int n4) {
        if (n2 != 17 || n3 != 47 && n3 != 84 || n4 != 0) {
            return false;
        }
        DailyQuest.open();
        return true;
    }

    public static void handleOfflineAction(int n2, int n3, int n4) {
        if (!DailyQuest.onNpcSelect(n2, n3, n4)) {
            DailyQuest.message("Ch\u1ee9c n\u0103ng n\u00e0y ch\u01b0a c\u00f3 trong b\u1ea3n offline");
        }
    }

    public static void open() {
        DailyQuest.sync();
        DailyQuest.resetDayIfNeeded();
        if (task < 0) {
            String string = "T\u00f4i c\u00f3 v\u00e0i nhi\u1ec7m v\u1ee5 theo c\u1ea5p b\u1eadc. S\u1ee9c c\u1eadu c\u00f3 th\u1ec3 l\u00e0m \u0111\u01b0\u1ee3c c\u00e1i n\u00e0o?\nC\u00f2n " + remaining + "/" + 10 + " l\u01b0\u1ee3t nh\u1eadn h\u00f4m nay.\nTh\u01b0\u1edfng H\u1ed3ng ng\u1ecdc: D\u1ec5 30-45, B\u00ecnh th\u01b0\u1eddng 60-90, Kh\u00f3 120-150.";
            DailyQuest.showNpcMenu(string, new bl_0[]{DailyQuest.btn("D\u1ec5", 1), DailyQuest.btn("B\u00ecnh th\u01b0\u1eddng", 2), DailyQuest.btn("Kh\u00f3", 3), DailyQuest.btn("T\u1eeb ch\u1ed1i", 98)});
            return;
        }
        String string = "Nhi\u1ec7m v\u1ee5 hi\u1ec7n t\u1ea1i:\n" + DailyQuest.statusText();
        DailyQuest.showNpcMenu(string, new bl_0[]{DailyQuest.btn("Tr\u1ea3 nhi\u1ec7m v\u1ee5", 10), DailyQuest.btn("H\u1ee7y nhi\u1ec7m v\u1ee5", 11), DailyQuest.btn("T\u1eeb ch\u1ed1i", 98)});
    }

    @Override
    public void a(int n2, Object object) {
        if (n2 >= 1 && n2 <= 3) {
            DailyQuest.closeNpcUi();
            DailyQuest.closeDialog();
            DailyQuest.accept(n2 - 1);
            return;
        }
        if (n2 == 10) {
            DailyQuest.claim();
            DailyQuest.closeNpcUi();
            DailyQuest.closeDialog();
            return;
        }
        if (n2 == 11) {
            DailyQuest.closeNpcUi();
            DailyQuest.closeDialog();
            DailyQuest.cancel();
            return;
        }
        if (n2 == 98) {
            DailyQuest.closeNpcUi();
            DailyQuest.closeDialog();
        }
    }

    private static void accept(int n2) {
        DailyQuest.sync();
        DailyQuest.resetDayIfNeeded();
        if (task >= 0) {
            DailyQuest.message("B\u1ea1n \u0111ang c\u00f3 m\u1ed9t nhi\u1ec7m v\u1ee5 h\u00e0ng ng\u00e0y. H\u00e3y ho\u00e0n th\u00e0nh ho\u1eb7c h\u1ee7y nhi\u1ec7m v\u1ee5 \u0111\u00f3 tr\u01b0\u1edbc.");
            return;
        }
        if (remaining <= 0) {
            DailyQuest.message("H\u00f4m nay b\u1ea1n \u0111\u00e3 d\u00f9ng h\u1ebft 10 l\u01b0\u1ee3t nh\u1eadn nhi\u1ec7m v\u1ee5 h\u00e0ng ng\u00e0y.");
            return;
        }
        Object object = DailyQuestBridge.player();
        int n3 = DailyQuest.chooseTask(object);
        difficulty = n2;
        task = n3;
        progress = 0;
        target = DailyQuest.rollTarget(n3, n2);
        DailyQuest.save();
        DailyQuest.message("\u0110\u00e3 nh\u1eadn nhi\u1ec7m v\u1ee5 " + DailyQuest.diffName(n2) + ":\n" + DailyQuest.taskText() + "\nC\u00f2n " + --remaining + " l\u01b0\u1ee3t h\u00f4m nay.");
    }

    private static void cancel() {
        DailyQuest.sync();
        if (task < 0) {
            DailyQuest.message("B\u1ea1n ch\u01b0a c\u00f3 nhi\u1ec7m v\u1ee5 h\u00e0ng ng\u00e0y.");
            return;
        }
        task = -1;
        difficulty = 0;
        progress = 0;
        target = 0;
        DailyQuest.save();
        DailyQuest.message("\u0110\u00e3 h\u1ee7y nhi\u1ec7m v\u1ee5. L\u01b0\u1ee3t nh\u1eadn \u0111\u00e3 d\u00f9ng s\u1ebd kh\u00f4ng \u0111\u01b0\u1ee3c ho\u00e0n l\u1ea1i.");
    }

    private static void claim() {
        int n2;
        DailyQuest.sync();
        DailyQuest.resetDayIfNeeded();
        if (task < 0 || progress < target) {
            DailyQuest.message("Nhi\u1ec7m v\u1ee5 ch\u01b0a ho\u00e0n th\u00e0nh.");
            return;
        }
        Object object = DailyQuestBridge.player();
        if (object == null) {
            DailyQuest.message("Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt hi\u1ec7n t\u1ea1i.");
            return;
        }
        int n3 = difficulty == 0 ? 5000 : (n2 = difficulty == 1 ? 20000 : 50000);
        int n4 = difficulty == 0 ? 10 : (difficulty == 1 ? 20 : 30);
        int n5 = DailyQuest.rubyReward(difficulty);
        long l2 = DailyQuest.getLongField(object, "bS", 0L);
        long l3 = l2 + (long)n2;
        if (l3 < l2) {
            l3 = Long.MAX_VALUE;
        }
        DailyQuest.setLongField(object, "bS", l3);
        int n6 = DailyQuest.safeAddInt(DailyQuest.getIntField(object, "xv", 0), n4);
        int n7 = DailyQuest.safeAddInt(DailyQuest.getIntField(object, "xw", 0), n5);
        DailyQuest.setIntField(object, "xv", n6);
        DailyQuest.setIntField(object, "xw", n7);
        DailyQuest.syncCurrencyUi(object);
        DailyQuest.savePlayer(object);
        task = -1;
        progress = 0;
        target = 0;
        int n8 = difficulty;
        difficulty = 0;
        DailyQuest.save();
        DailyQuest.message("Ho\u00e0n th\u00e0nh nhi\u1ec7m v\u1ee5 " + DailyQuest.diffName(n8) + "!\nNh\u1eadn " + n2 + " v\u00e0ng, " + n4 + " ng\u1ecdc v\u00e0 " + n5 + " H\u1ed3ng ng\u1ecdc.");
    }

    public static void onMobDefeated(m m2) {
        int n2;
        if (m2 == null) {
            return;
        }
        try {
            MonkeyTailBuff.tryMobRubyLoot();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        DailyQuest.sync();
        DailyQuest.resetDayIfNeeded();
        if (task < 0 || task >= MOB_IDS.length || progress >= target) {
            return;
        }
        try {
            n2 = m2.cG;
        }
        catch (Throwable throwable) {
            return;
        }
        if (n2 != MOB_IDS[task]) {
            return;
        }
        if (++progress > target) {
            progress = target;
        }
        DailyQuest.save();
        if (progress >= target) {
            DailyQuest.completedNotice();
        }
    }

    public static void onPickup(int n2, int n3) {
        if (n2 == 9) {
            DailyQuest.onGoldPicked(n3);
        }
    }

    public static void onGoldPicked(int n2) {
        if (n2 <= 0) {
            return;
        }
        DailyQuest.sync();
        DailyQuest.resetDayIfNeeded();
        if (task != 58 || progress >= target) {
            return;
        }
        long l2 = (long)progress + (long)n2;
        progress = l2 >= (long)target ? target : (int)l2;
        DailyQuest.save();
        if (progress >= target) {
            DailyQuest.completedNotice();
        }
    }

    private static void completedNotice() {
        DailyQuest.message("Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 ho\u00e0n th\u00e0nh nhi\u1ec7m v\u1ee5 h\u00e0ng ng\u00e0y. H\u00e3y quay v\u1ec1 B\u00f2 M\u1ed9ng \u0111\u1ec3 tr\u1ea3 nhi\u1ec7m v\u1ee5.");
    }

    private static int chooseTask(Object object) {
        int n2;
        int n3 = n2 = object == null ? 0 : DailyQuest.getIntField(object, "yk", 0);
        int n4 = n2 < 4 ? 11 : (n2 < 8 ? 23 : (n2 < 12 ? 30 : (n2 < 18 ? 41 : (n2 < 24 ? 45 : 57))));
        if (RNG.nextInt(6) == 0) {
            return 58;
        }
        return RNG.nextInt(n4 + 1);
    }

    private static int rollTarget(int n2, int n3) {
        int n4 = n2 == 58 ? (n3 == 0 ? DailyQuest.between(1000, 3000) : (n3 == 1 ? DailyQuest.between(3000, 20000) : DailyQuest.between(20000, 100000))) : (n2 <= 23 ? (n3 == 0 ? DailyQuest.between(1, 20) : (n3 == 1 ? DailyQuest.between(20, 100) : DailyQuest.between(100, 500))) : (n3 == 0 ? DailyQuest.between(1, 5) : (n3 == 1 ? DailyQuest.between(5, 20) : DailyQuest.between(20, 100))));
        if (n4 > 0x3FFFFFFF) {
            return Integer.MAX_VALUE;
        }
        return n4 * 2;
    }

    private static int rubyReward(int n2) {
        if (n2 == 0) {
            return DailyQuest.between(30, 45);
        }
        if (n2 == 1) {
            return DailyQuest.between(60, 90);
        }
        return DailyQuest.between(120, 150);
    }

    private static int between(int n2, int n3) {
        if (n3 <= n2) {
            return n2;
        }
        return n2 + RNG.nextInt(n3 - n2 + 1);
    }

    private static String taskText() {
        if (task == 58) {
            return "Nh\u1eb7t " + target + " v\u00e0ng (" + progress + "/" + target + ")";
        }
        String string = task >= 0 && task < NAMES.length ? NAMES[task] : "m\u1ee5c ti\u00eau #" + task;
        return "Ti\u00eau di\u1ec7t " + target + " " + string + " (" + progress + "/" + target + ")";
    }

    private static String statusText() {
        return "Nhi\u1ec7m v\u1ee5 " + DailyQuest.diffName(difficulty) + "\n" + DailyQuest.taskText() + "\nC\u00f2n " + remaining + "/" + 10 + " l\u01b0\u1ee3t nh\u1eadn h\u00f4m nay.\nTh\u01b0\u1edfng: " + DailyQuest.rewardText(difficulty);
    }

    private static String rewardText(int n2) {
        if (n2 == 0) {
            return "5.000 v\u00e0ng + 10 ng\u1ecdc + 30-45 H\u1ed3ng ng\u1ecdc";
        }
        if (n2 == 1) {
            return "20.000 v\u00e0ng + 20 ng\u1ecdc + 60-90 H\u1ed3ng ng\u1ecdc";
        }
        return "50.000 v\u00e0ng + 30 ng\u1ecdc + 120-150 H\u1ed3ng ng\u1ecdc";
    }

    private static String diffName(int n2) {
        return n2 == 0 ? "D\u1ec5" : (n2 == 1 ? "B\u00ecnh th\u01b0\u1eddng" : "Kh\u00f3");
    }

    private static Object player() {
        return DailyQuestBridge.player();
    }

    private static int getIntField(Object object, String string, int n2) {
        try {
            return object.getClass().getField(string).getInt(object);
        }
        catch (Throwable throwable) {
            return n2;
        }
    }

    private static long getLongField(Object object, String string, long l2) {
        try {
            return object.getClass().getField(string).getLong(object);
        }
        catch (Throwable throwable) {
            return l2;
        }
    }

    private static void setIntField(Object object, String string, int n2) {
        try {
            object.getClass().getField(string).setInt(object, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setLongField(Object object, String string, long l2) {
        try {
            object.getClass().getField(string).setLong(object, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int safeAddInt(int n2, int n3) {
        long l2 = (long)n2 + (long)n3;
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (l2 < 0L) {
            return 0;
        }
        return (int)l2;
    }

    private static void syncCurrencyUi(Object object) {
        RubyCurrency.syncObject(object);
    }

    private static void savePlayer(Object object) {
        if (object == null) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("a.a.H");
            Class<?> clazz2 = Class.forName("a.a.K");
            clazz2.getMethod("i", clazz).invoke(null, object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static bl_0 btn(String string, int n2) {
        return new bl_0(string, INSTANCE, n2, null);
    }

    private static void showNpcMenu(String string, bl_0[] bl_0Array) {
        try {
            Object object;
            Object object2;
            GenericDeclaration[] genericDeclarationArray;
            GenericDeclaration genericDeclaration;
            O o = new O("");
            for (int i = 0; i < bl_0Array.length; ++i) {
                if (bl_0Array[i] == null) continue;
                o.b(bl_0Array[i]);
            }
            Class<?> clazz = Class.forName("a.ai");
            Object object3 = null;
            Field[] fieldArray = clazz.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!Modifier.isStatic(field.getModifiers()) || !"a.aD".equals(field.getType().getName())) continue;
                field.setAccessible(true);
                object3 = field.get(null);
                if (object3 != null) break;
            }
            if (object3 == null) {
                throw new IllegalStateException("NPC menu screen not found");
            }
            Method[] methodArray = object3.getClass().getMethods();
            boolean bl2 = false;
            for (int i = 0; i < methodArray.length; ++i) {
                genericDeclaration = methodArray[i];
                genericDeclarationArray = ((Method)genericDeclaration).getParameterTypes();
                if (!"a".equals(((Method)genericDeclaration).getName()) || genericDeclarationArray.length != 1 || !"a.O".equals(((Class)genericDeclarationArray[0]).getName())) continue;
                ((Method)genericDeclaration).invoke(object3, o);
                bl2 = true;
                break;
            }
            if (!bl2) {
                throw new IllegalStateException("NPC menu method not found");
            }
            Object object4 = null;
            genericDeclaration = Class.forName("a.c");
            genericDeclarationArray = ((Class)genericDeclaration).getMethods();
            for (int i = 0; !(i >= genericDeclarationArray.length || Modifier.isStatic(((Method)(object2 = genericDeclarationArray[i])).getModifiers()) && ((Method)object2).getParameterTypes().length == 0 && "a.c".equals(((Method)object2).getReturnType().getName()) && (object4 = ((Method)object2).invoke(null, new Object[0])) != null); ++i) {
            }
            Object object5 = null;
            if (object4 != null) {
                object2 = ((Class)genericDeclaration).getFields();
                for (int i = 0; i < ((Object)object2).length; ++i) {
                    Object object6 = object2[i];
                    if (!"a.bV".equals(((Field)object6).getType().getName()) || (object = ((Field)object6).get(object4)) == null) continue;
                    object5 = object;
                    break;
                }
            }
            object2 = Class.forName("a.d");
            Method[] methodArray2 = ((Class)object2).getDeclaredMethods();
            for (int i = 0; i < methodArray2.length; ++i) {
                object = methodArray2[i];
                Class<?>[] classArray = ((Method)object).getParameterTypes();
                if (!Modifier.isStatic(((Method)object).getModifiers()) || !"a".equals(((Method)object).getName()) || classArray.length != 3 || classArray[0] != String.class || classArray[1] != Integer.TYPE || !"a.bV".equals(classArray[2].getName()) || !"a.d".equals(((Method)object).getReturnType().getName())) continue;
                ((Method)object).setAccessible(true);
                ((Method)object).invoke(null, string, 100000, object5);
                return;
            }
            DailyQuest.message(string);
            return;
        }
        catch (Throwable throwable) {
            try {
                O o = new O("");
                for (int i = 0; i < bl_0Array.length; ++i) {
                    if (bl_0Array[i] == null) continue;
                    o.b(bl_0Array[i]);
                }
                Class<?> clazz = Class.forName("a.ai");
                Field[] fieldArray = clazz.getDeclaredFields();
                for (int i = 0; i < fieldArray.length; ++i) {
                    Field field = fieldArray[i];
                    if (!Modifier.isStatic(field.getModifiers()) || !"a.aD".equals(field.getType().getName())) continue;
                    field.setAccessible(true);
                    Object object = field.get(null);
                    if (object == null) continue;
                    Method[] methodArray = object.getClass().getMethods();
                    for (int j = 0; j < methodArray.length; ++j) {
                        Class<?>[] classArray = methodArray[j].getParameterTypes();
                        if (!"a".equals(methodArray[j].getName()) || classArray.length != 1 || !"a.O".equals(classArray[0].getName())) continue;
                        methodArray[j].invoke(object, o);
                        DailyQuest.message(string);
                        return;
                    }
                }
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
            DailyQuest.message(string);
            return;
        }
    }

    private static void closeNpcUi() {
        Object object;
        Field field;
        Field[] fieldArray;
        Class<?> clazz;
        try {
            clazz = Class.forName("a.ai");
            fieldArray = clazz.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                field = fieldArray[i];
                if (!Modifier.isStatic(field.getModifiers())) continue;
                if ("a.aD".equals(field.getType().getName())) {
                    field.setAccessible(true);
                    object = field.get(null);
                    if (object == null) continue;
                    try {
                        object.getClass().getField("ew").setBoolean(object, false);
                    }
                    catch (Throwable throwable) {}
                    continue;
                }
                if (!"a.aa".equals(field.getType().getName())) continue;
                field.setAccessible(true);
                object = field.get(null);
                if (object == null) continue;
                Field[] fieldArray2 = object.getClass().getFields();
                for (int j = 0; j < fieldArray2.length; ++j) {
                    Object object2;
                    Field field2 = fieldArray2[j];
                    if (!"a.d".equals(field2.getType().getName()) || (object2 = field2.get(object)) == null) continue;
                    try {
                        object2.getClass().getMethod("ak", new Class[0]).invoke(object2, new Object[0]);
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    try {
                        field2.set(object, null);
                        continue;
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
            }
            try {
                clazz.getField("co").setBoolean(null, false);
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            clazz = Class.forName("a.c");
            fieldArray = clazz.getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                field = fieldArray[i];
                if (!Modifier.isStatic(field.getModifiers()) || !"a.d".equals(field.getType().getName()) || (object = field.get(null)) == null) continue;
                try {
                    object.getClass().getMethod("ak", new Class[0]).invoke(object, new Object[0]);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                try {
                    field.set(null, null);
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

    private static void closeDialog() {
        try {
            Class.forName("a.ai").getMethod("cy", new Class[0]).invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void message(String string) {
        try {
            Class.forName("a.a.E").getMethod("B", String.class).invoke(null, string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int currentDayKey() {
        try {
            Calendar calendar = ServerGameClock.calendarVN();
            return calendar.get(1) * 1000 + calendar.get(6);
        }
        catch (Throwable throwable) {
            return (int)(ServerGameClock.nowMillis() / 86400000L);
        }
    }

    private static String saveKey() {
        try {
            return PlayerScope.key("daily_quest_v1");
        }
        catch (Throwable throwable) {
            return "daily_quest_v1";
        }
    }

    private static synchronized void sync() {
        String string = DailyQuest.saveKey();
        if (loaded && string.equals(loadedKey)) {
            return;
        }
        loaded = true;
        loadedKey = string;
        task = -1;
        difficulty = 0;
        progress = 0;
        target = 0;
        remaining = 10;
        dayKey = DailyQuest.currentDayKey();
        try {
            byte[] byArray = Store.read(string);
            if (byArray == null || byArray.length == 0) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1146171697) {
                return;
            }
            task = dataInputStream.readInt();
            difficulty = dataInputStream.readInt();
            progress = dataInputStream.readInt();
            target = dataInputStream.readInt();
            remaining = dataInputStream.readInt();
            dayKey = dataInputStream.readInt();
            DailyQuest.sanitize();
        }
        catch (Throwable throwable) {
            task = -1;
            difficulty = 0;
            progress = 0;
            target = 0;
            remaining = 10;
            dayKey = DailyQuest.currentDayKey();
        }
    }

    private static void sanitize() {
        if (task < -1 || task > 58) {
            task = -1;
        }
        if (difficulty < 0 || difficulty > 2) {
            difficulty = 0;
        }
        if (progress < 0) {
            progress = 0;
        }
        if (target < 0) {
            target = 0;
        }
        if (task < 0) {
            progress = 0;
            target = 0;
        }
        if (task >= 0 && target <= 0) {
            target = DailyQuest.rollTarget(task, difficulty);
        }
        if (progress > target && target > 0) {
            progress = target;
        }
        if (remaining < 0) {
            remaining = 0;
        }
        if (remaining > 10) {
            remaining = 10;
        }
        if (dayKey <= 0) {
            dayKey = DailyQuest.currentDayKey();
        }
    }

    private static void resetDayIfNeeded() {
        int n2 = DailyQuest.currentDayKey();
        if (dayKey == n2) {
            return;
        }
        dayKey = n2;
        remaining = 10;
        DailyQuest.save();
    }

    private static synchronized void save() {
        DailyQuest.sync();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1146171697);
            dataOutputStream.writeInt(task);
            dataOutputStream.writeInt(difficulty);
            dataOutputStream.writeInt(progress);
            dataOutputStream.writeInt(target);
            dataOutputStream.writeInt(remaining);
            dataOutputStream.writeInt(dayKey);
            dataOutputStream.flush();
            Store.write(loadedKey == null ? DailyQuest.saveKey() : loadedKey, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        task = -1;
        remaining = 10;
    }
}

