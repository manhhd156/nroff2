/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.r_0;
import java.util.Hashtable;

public final class PlayerScope {
    private static Hashtable active = new Hashtable();

    private PlayerScope() {
    }

    public static String id() {
        r_0 r_02 = r_0.a();
        if (r_02 == null) {
            return "none";
        }
        H h = r_02.var_a_a_H_b;
        if (h == null) {
            return "none";
        }
        String string = h.r;
        if (string == null || string.length() == 0) {
            string = "noname";
        }
        StringBuffer stringBuffer = new StringBuffer(Integer.toHexString(string.hashCode()));
        stringBuffer.append('_');
        stringBuffer.append(h.aX);
        return stringBuffer.toString();
    }

    public static String key(String string) {
        StringBuffer stringBuffer = new StringBuffer(string);
        stringBuffer.append('_').append(PlayerScope.id());
        return stringBuffer.toString();
    }

    public static synchronized boolean changed(String string) {
        String string2 = PlayerScope.id();
        String string3 = (String)active.get(string);
        if (string3 == null || !string3.equals(string2)) {
            active.put(string, string2);
            return true;
        }
        return false;
    }

    public static synchronized void resetAll() {
        active.clear();
    }
}

