/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.R;
import a.c_0;
import java.lang.reflect.Field;
import patch.KKRBridge;
import patch.Notice;

public final class NativeWorldChat {
    private static final String HOLLYWOOD_NAME = "Mr. Hollywood";
    private static final String WORLD_PREFIX = "[Th\u1ebf gi\u1edbi]";

    private NativeWorldChat() {
    }

    private static Field fieldByNameType(Class clazz, String string, String string2) throws Exception {
        Field[] fieldArray = clazz.getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            Field field = fieldArray[i];
            if (!string.equals(field.getName()) || !string2.equals(field.getType().getName())) continue;
            field.setAccessible(true);
            return field;
        }
        throw new NoSuchFieldException(string + ":" + string2);
    }

    private static R worldChatView() {
        try {
            Class<?> clazz = Class.forName("a.am");
            Object object = NativeWorldChat.fieldByNameType(clazz, "b", "a.R").get(null);
            if (object instanceof R) {
                return (R)object;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static String detailSafe(String string) {
        String string2 = string == null ? "" : string;
        return string2.startsWith("|0|") ? string2 : "|0|" + string2;
    }

    private static String stripSenderPrefix(String string, String string2) {
        String string3;
        String string4;
        String string5 = string4 = string == null ? "" : string;
        if (string2 == null) {
            string2 = "";
        }
        if (string4.startsWith(string3 = "[Th\u1ebf gi\u1edbi] " + string2 + ":")) {
            return string4.substring(string3.length());
        }
        String string6 = WORLD_PREFIX + string2 + ":";
        if (string4.startsWith(string6)) {
            return string4.substring(string6.length());
        }
        if (string4.startsWith(WORLD_PREFIX)) {
            String string7 = string4.substring(WORLD_PREFIX.length());
            while (string7.startsWith(" ")) {
                string7 = string7.substring(1);
            }
            String string8 = string2 + ":";
            if (string7.startsWith(string8)) {
                return string7.substring(string8.length());
            }
        }
        return string4;
    }

    private static c_0 hollywoodActor() {
        c_0 c_02 = new c_0();
        c_02.var_java_lang_String_h = HOLLYWOOD_NAME;
        c_02.aA = -1;
        c_02.aB = 1627;
        c_02.aD = 1628;
        c_02.aC = 1629;
        c_02.aE = -1;
        c_02.var_int_y = -39177;
        return c_02;
    }

    private static c_0 playerActorSnapshot() {
        try {
            c_0 c_02 = KKRBridge.playerChar();
            if (c_02 == null) {
                return null;
            }
            c_0 c_03 = new c_0();
            String string = null;
            try {
                string = KKRBridge.playerName(KKRBridge.player());
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            c_03.var_java_lang_String_h = string != null ? string : c_02.var_java_lang_String_h;
            c_03.aA = -1;
            c_03.aB = c_02.aB;
            c_03.aD = c_02.aD;
            c_03.aC = c_02.aC;
            c_03.aE = c_02.aE;
            c_03.var_int_y = c_02.var_int_y;
            return c_03;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void post(String string, c_0 c_02) {
        try {
            R r = NativeWorldChat.worldChatView();
            if (r != null && c_02 != null) {
                r.a(NativeWorldChat.detailSafe(string), c_02, true);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            Notice.push(string == null ? "" : string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void hollywoodFormatted(String string) {
        NativeWorldChat.post(NativeWorldChat.stripSenderPrefix(string, HOLLYWOOD_NAME), NativeWorldChat.hollywoodActor());
    }

    public static void playerFormatted(String string) {
        String string2 = "";
        try {
            String string3 = KKRBridge.playerName(KKRBridge.player());
            if (string3 != null) {
                string2 = string3;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        NativeWorldChat.post(NativeWorldChat.stripSenderPrefix(string, string2), NativeWorldChat.playerActorSnapshot());
    }
}

