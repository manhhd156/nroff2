/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.GiftCodeBridge;
import patch.ServerGameClock;

public final class GiftCodeInput {
    private static boolean pending;
    private static long inputAt;

    private GiftCodeInput() {
    }

    public static void open() {
        try {
            Class<?> clazz = Class.forName("a.a.J");
            Method method = clazz.getMethod("tmPrompt", String.class, String.class);
            method.invoke(null, "Nh\u1eadp m\u00e3 qu\u00e0 t\u1eb7ng", "Nh\u1eadp gift code");
            GiftCodeInput.configureTextField();
            pending = true;
            inputAt = ServerGameClock.nowMillis();
        }
        catch (Throwable throwable) {
            pending = false;
            inputAt = 0L;
            GiftCodeInput.msg("Kh\u00f4ng th\u1ec3 m\u1edf \u00f4 nh\u1eadp m\u00e3 qu\u00e0 t\u1eb7ng.");
        }
    }

    private static void configureTextField() {
        try {
            Class<?> clazz;
            Class<?> clazz2 = Class.forName("a.U");
            Object object = clazz2.getMethod("a", new Class[0]).invoke(null, new Object[0]);
            if (object == null) {
                return;
            }
            Field[] fieldArray = clazz2.getFields();
            Object object2 = null;
            for (int i = 0; i < fieldArray.length; ++i) {
                clazz = fieldArray[i].getType();
                if (!clazz.isArray() || !"a.bj".equals(clazz.getComponentType().getName())) continue;
                object2 = fieldArray[i].get(object);
                break;
            }
            if (object2 == null || Array.getLength(object2) == 0) {
                return;
            }
            Object object3 = Array.get(object2, 0);
            if (object3 == null) {
                return;
            }
            clazz = object3.getClass();
            try {
                clazz.getField("hv").set(object3, "Nh\u1eadp gift code");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                clazz.getMethod("ag", Integer.TYPE).invoke(object3, 0);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                clazz.getMethod("af", Integer.TYPE).invoke(object3, 24);
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean handleInput(byte[] byArray) {
        if (!pending) {
            return false;
        }
        if (ServerGameClock.nowMillis() - inputAt > 120000L) {
            pending = false;
            inputAt = 0L;
            return false;
        }
        pending = false;
        inputAt = 0L;
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readUnsignedByte() != 1) {
                GiftCodeInput.msg("D\u1eef li\u1ec7u m\u00e3 qu\u00e0 t\u1eb7ng kh\u00f4ng h\u1ee3p l\u1ec7.");
                return true;
            }
            String string = dataInputStream.readUTF();
            if (dataInputStream.available() != 0) {
                GiftCodeInput.msg("D\u1eef li\u1ec7u m\u00e3 qu\u00e0 t\u1eb7ng kh\u00f4ng h\u1ee3p l\u1ec7.");
                return true;
            }
            String string2 = GiftCodeBridge.redeem(string);
            if (string2 != null && string2.length() > 0) {
                GiftCodeInput.msg(string2);
            }
            return true;
        }
        catch (Throwable throwable) {
            GiftCodeInput.msg("Kh\u00f4ng th\u1ec3 x\u1eed l\u00fd m\u00e3 qu\u00e0 t\u1eb7ng.");
            return true;
        }
    }

    private static void msg(String string) {
        try {
            Class<?> clazz = Class.forName("a.a.E");
            clazz.getMethod("B", String.class).invoke(null, string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

