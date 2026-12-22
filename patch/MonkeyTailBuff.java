/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Vector;
import patch.LuckLoot;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.Store;
import patch.TailSaveSync;

public final class MonkeyTailBuff {
    private static final int ITEM_ID = 1045;
    private static final long DURATION = 1200000L;
    private static boolean loaded;
    private static String loadedKey;
    private static long until;

    private MonkeyTailBuff() {
    }

    private static void ensure() {
        if (PlayerScope.changed("monkey_tail_buff_scope_v1")) {
            loaded = false;
            loadedKey = null;
            until = 0L;
        }
        String string = PlayerScope.key("monkey_tail_buff_v1");
        if (loaded && loadedKey != null && loadedKey.equals(string)) {
            return;
        }
        loaded = true;
        loadedKey = string;
        until = 0L;
        try {
            byte[] byArray = Store.read(string);
            if (byArray != null && byArray.length > 0) {
                until = Long.parseLong(new String(byArray));
            }
        }
        catch (Throwable throwable) {
            until = 0L;
        }
    }

    private static void save() {
        if (loadedKey == null) {
            return;
        }
        try {
            Store.write(loadedKey, String.valueOf(until).getBytes());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void start() {
        MonkeyTailBuff.ensure();
        until = ServerGameClock.nowMillis() + 1200000L;
        MonkeyTailBuff.save();
        MonkeyTailBuff.syncHud();
    }

    public static long remainingMillis() {
        MonkeyTailBuff.ensure();
        long l2 = until - ServerGameClock.nowMillis();
        return l2 > 0L ? l2 : 0L;
    }

    public static boolean active() {
        MonkeyTailBuff.ensure();
        long l2 = ServerGameClock.nowMillis();
        if (until > l2) {
            return true;
        }
        if (until != 0L) {
            until = 0L;
            MonkeyTailBuff.save();
        }
        return false;
    }

    private static long triple(long l2) {
        if (l2 <= 0L) {
            return l2;
        }
        if (l2 > 0x2AAAAAAAAAAAAAAAL) {
            return Long.MAX_VALUE;
        }
        return l2 * 3L;
    }

    public static long apply(long l2) {
        return MonkeyTailBuff.active() ? MonkeyTailBuff.triple(l2) : l2;
    }

    public static long applyDisciple(long l2) {
        return MonkeyTailBuff.active() ? MonkeyTailBuff.triple(l2) : l2;
    }

    private static Field publicField(Class clazz, String string, Class clazz2) throws Exception {
        Field[] fieldArray = clazz.getFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            if (!fieldArray[i].getName().equals(string) || fieldArray[i].getType() != clazz2) continue;
            return fieldArray[i];
        }
        throw new NoSuchFieldException(string);
    }

    private static int getInt(Object object, String string) throws Exception {
        return MonkeyTailBuff.publicField(object.getClass(), string, Integer.TYPE).getInt(object);
    }

    private static void setInt(Object object, String string, int n2) throws Exception {
        MonkeyTailBuff.publicField(object.getClass(), string, Integer.TYPE).setInt(object, n2);
    }

    private static int iconId() {
        try {
            Field field;
            int n2;
            Class<?> clazz = Class.forName("a.bW");
            Method method = clazz.getMethod("a", Short.TYPE);
            Object object = method.invoke(null, (short)1045);
            if (object != null && (n2 = (field = MonkeyTailBuff.publicField(object.getClass(), "ak", Short.TYPE)).getShort(object) & 0xFFFF) > 0) {
                return n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return 1045;
    }

    private static Vector effectVector() {
        try {
            Class<?> clazz = Class.forName("a.c");
            Field[] fieldArray = clazz.getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!field.getName().equals("a") || field.getType() != Vector.class || !Modifier.isStatic(field.getModifiers())) continue;
                return (Vector)field.get(null);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static Object effect(int n2) {
        try {
            Class<?> clazz = Class.forName("a.bE");
            Method method = clazz.getMethod("a", Integer.TYPE);
            return method.invoke(null, n2);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void syncOne(int n2, long l2) {
        try {
            int n3;
            long l3 = l2 - ServerGameClock.nowMillis();
            Vector vector = MonkeyTailBuff.effectVector();
            if (vector == null) {
                return;
            }
            Object object = MonkeyTailBuff.effect(n2);
            if (l3 <= 0L) {
                if (object != null) {
                    vector.removeElement(object);
                }
                return;
            }
            long l4 = (l3 + 999L) / 1000L;
            int n4 = l4 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l4;
            Class<?> clazz = Class.forName("a.bE");
            if (object == null) {
                Constructor<?> constructor = clazz.getConstructor(Short.TYPE, Integer.TYPE);
                vector.addElement(constructor.newInstance((short)n2, n4));
                return;
            }
            int n5 = MonkeyTailBuff.publicField(clazz, "tj", Integer.TYPE).getInt(object);
            int n6 = n5 * 60 + (n3 = MonkeyTailBuff.publicField(clazz, "ti", Integer.TYPE).getInt(object));
            if (Math.abs(n6 - n4) > 2) {
                Method method = clazz.getMethod("c", Integer.TYPE, Boolean.TYPE);
                method.invoke(object, n4, Boolean.FALSE);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void syncHud() {
        MonkeyTailBuff.ensure();
        long l2 = ServerGameClock.nowMillis();
        if (until <= l2 && until != 0L) {
            until = 0L;
            MonkeyTailBuff.save();
        }
        MonkeyTailBuff.syncOne(MonkeyTailBuff.iconId(), until);
    }

    private static void saveCharacter(Object object) {
        TailSaveSync.commitObject(object);
    }

    private static void refreshInventory() {
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Method method = clazz.getMethod("a", new Class[0]);
            Object object = method.invoke(null, new Object[0]);
            if (object != null) {
                clazz.getMethod("fL", new Class[0]).invoke(object, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void toast(String string) {
        try {
            Class<?> clazz = Class.forName("a.a.E");
            clazz.getMethod("B", String.class).invoke(null, string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static int tryMobRubyLoot() {
        if (!MonkeyTailBuff.active()) {
            return 0;
        }
        try {
            if (!LuckLoot.roll(100, 2)) {
                return 0;
            }
            int n2 = 1 + (Math.random() < 0.5 ? 0 : 1);
            Object object = MonkeyTailBuff.currentPlayer();
            if (object == null) {
                return 0;
            }
            Field field = MonkeyTailBuff.publicField(object.getClass(), "xw", Integer.TYPE);
            int n3 = field.getInt(object);
            long l2 = (long)n3 + (long)n2;
            if (l2 > Integer.MAX_VALUE) {
                l2 = Integer.MAX_VALUE;
            }
            if (l2 < 0L) {
                l2 = 0L;
            }
            field.setInt(object, (int)l2);
            MonkeyTailBuff.syncRubyUi(object);
            MonkeyTailBuff.saveCharacter(object);
            MonkeyTailBuff.toast("\u0110u\u00f4i kh\u1ec9: nh\u1eadn " + n2 + " H\u1ed3ng ng\u1ecdc t\u1eeb qu\u00e1i");
            return n2;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static Object currentPlayer() {
        try {
            Class<?> clazz = Class.forName("a.a.r");
            Object object = clazz.getMethod("a", new Class[0]).invoke(null, new Object[0]);
            if (object == null) {
                return null;
            }
            return clazz.getField("b").get(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void syncRubyUi(Object object) {
        TailSaveSync.syncObject(object);
    }

    public static boolean consume(Object object, Object object2) {
        if (object == null || object2 == null) {
            return false;
        }
        try {
            int n2 = MonkeyTailBuff.getInt(object2, "cG");
            if (n2 != 1045) {
                return false;
            }
            int n3 = MonkeyTailBuff.getInt(object2, "xh");
            if (n3 <= 0) {
                return true;
            }
            if (n3 <= 1) {
                object2.getClass().getMethod("clear", new Class[0]).invoke(object2, new Object[0]);
            } else {
                MonkeyTailBuff.setInt(object2, "xh", n3 - 1);
            }
            MonkeyTailBuff.start();
            MonkeyTailBuff.saveCharacter(object);
            MonkeyTailBuff.refreshInventory();
            MonkeyTailBuff.toast("\u0110\u00e3 d\u00f9ng \u0110u\u00f4i kh\u1ec9: x3 ti\u1ec1m n\u0103ng s\u1ee9c m\u1ea1nh cho b\u1ea1n v\u00e0 \u0111\u1ec7 t\u1eed trong 20 ph\u00fat");
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}

