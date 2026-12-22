/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.r_0;
import patch.PlayerScope;

public final class BGState {
    private static String activeKey;

    private BGState() {
    }

    public static String key() {
        r_0 r_02 = r_0.a();
        if (r_02 == null) {
            return "black_goku_chain_v2_none";
        }
        H h = r_02.var_a_a_H_b;
        if (h == null) {
            return "black_goku_chain_v2_none";
        }
        String string = h.r;
        if (string == null || string.length() == 0) {
            string = "noname";
        }
        StringBuffer stringBuffer = new StringBuffer("black_goku_chain_v2_");
        stringBuffer.append(string);
        stringBuffer.append('_');
        stringBuffer.append(h.aX);
        return stringBuffer.toString();
    }

    public static boolean changed() {
        if (PlayerScope.changed("fs2_bgstate")) {
            activeKey = null;
        }
        String string = BGState.key();
        if (activeKey == null || !activeKey.equals(string)) {
            activeKey = string;
            return true;
        }
        return false;
    }
}

