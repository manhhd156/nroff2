/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.k_0;
import a.a.r_0;
import a.ai_0;
import a.am;
import a.aq_0;
import a.bP;
import a.bv_0;
import a.d_0;
import a.q_0;
import a.x_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.EffectAccess;
import patch.PlayerScope;
import patch.ServerGameClock;

public final class OsinKilisBuff {
    private static final long ADD_MS = 600000L;
    private static final long MAX_MS = 36000000L;
    private static final int COST_GEMS = 100;
    private static final int ICON_ID = 15359;
    private static boolean confirm;
    private static String loadedKey;
    private static long endAt;

    private OsinKilisBuff() {
    }

    private static H player() {
        r_0 r_02 = r_0.a();
        return r_02 == null ? null : r_02.var_a_a_H_b;
    }

    private static String key() {
        return PlayerScope.key("osin_kilis_buff_v1");
    }

    private static void ensureLoaded() {
        String string;
        if (PlayerScope.changed("fs2_osin_kilis_buff")) {
            loadedKey = null;
        }
        if ((string = OsinKilisBuff.key()).equals(loadedKey)) {
            return;
        }
        loadedKey = string;
        endAt = 0L;
        try {
            byte[] byArray = x_0.byte_arr_a(string);
            if (byArray == null || byArray.length < 8) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            endAt = dataInputStream.readLong();
            if (endAt < ServerGameClock.nowMillis()) {
                endAt = 0L;
            }
        }
        catch (Throwable throwable) {
            endAt = 0L;
        }
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeLong(endAt);
            dataOutputStream.flush();
            x_0.a(OsinKilisBuff.key(), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean isActive() {
        OsinKilisBuff.ensureLoaded();
        long l2 = ServerGameClock.nowMillis();
        if (endAt <= l2) {
            if (endAt != 0L) {
                endAt = 0L;
                OsinKilisBuff.save();
            }
            return false;
        }
        return true;
    }

    public static int kilisChancePercent() {
        return OsinKilisBuff.isActive() ? 2 : 1;
    }

    public static long getEndAt() {
        OsinKilisBuff.ensureLoaded();
        return endAt;
    }

    private static void showConfirm() {
        bv_0 bv_02 = am.a((short)44);
        if (bv_02 == null) {
            confirm = false;
            return;
        }
        String[] stringArray = new String[]{"\u0110\u1ed3ng \u00fd\n100 ng\u1ecdc", "T\u1eeb ch\u1ed1i"};
        am.a(stringArray, bv_02);
        d_0.a_d_0_a("Ta c\u00f3 th\u1ec3 l\u00e0m ph\u00e9p gi\u00fap ng\u01b0\u01a1i\nh\u00fat nhanh h\u01a1n g\u1ea5p \u0111\u00f4i n\u0103ng l\u01b0\u1ee3ng t\u00e0 \u00e1c\ntrong 10 ph\u00fat, t\u1ed1i \u0111a 600 ph\u00fat", 100000, bv_02);
    }

    private static void buy() {
        H h = OsinKilisBuff.player();
        if (h == null) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        OsinKilisBuff.ensureLoaded();
        long l3 = endAt > l2 ? endAt : l2;
        long l4 = l2 + 36000000L;
        if (l3 >= l4) {
            e_0.B("Th\u1eddi gian ph\u00e9p h\u1ed7 tr\u1ee3 \u0111\u00e3 \u0111\u1ea1t t\u1ed1i \u0111a 600 ph\u00fat.");
            return;
        }
        if (h.xv < 100) {
            e_0.B("B\u1ea1n kh\u00f4ng \u0111\u1ee7 100 ng\u1ecdc.");
            return;
        }
        h.xv -= 100;
        long l5 = l3 + 600000L;
        if (l5 > l4) {
            l5 = l4;
        }
        endAt = l5;
        OsinKilisBuff.save();
        try {
            r_0 r_02 = r_0.a();
            if (r_02 != null) {
                r_02.fL();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            k_0.i(h);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        e_0.B("\u0110\u00e3 nh\u1eadn ph\u00e9p h\u1ed7 tr\u1ee3 h\u00fat Kilis trong 10 ph\u00fat.");
    }

    public static boolean handleSelect(int arg0, int arg1, int arg2) {
        if (arg0 != 44 || arg1 != 165) {
            confirm = false;
            return false;
        }
        if (confirm) {
            confirm = false;
            if (arg2 == 0) {
                OsinKilisBuff.buy();
            }
            return true;
        }
        if (arg2 == 1) {
            confirm = true;
            OsinKilisBuff.showConfirm();
            return true;
        }
        return false;
    }

    private static String timerText(long arg0) {
        long l2 = (arg0 + 999L) / 1000L;
        long l3 = l2 / 60L;
        long l4 = l2 % 60L;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(l3);
        stringBuffer.append(':');
        if (l4 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l4);
        return stringBuffer.toString();
    }

    public static void drawHud(q_0 arg0) {
        if (arg0 == null || !OsinKilisBuff.isActive()) {
            return;
        }
        try {
            int n2 = 32 + EffectAccess.count() * 24;
            if (n2 > ai_0.jZ - 32) {
                n2 = ai_0.jZ - 32;
            }
            if (n2 < 16) {
                n2 = 16;
            }
            aq_0.b(arg0, 15410, n2, 55, 0, 3);
            long l2 = endAt - ServerGameClock.nowMillis();
            bP.c.a(arg0, OsinKilisBuff.timerText(l2), n2, 70, 2, bP.f);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

