/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ai_0;
import a.am;
import a.at;
import a.az_0;
import a.c_0;
import patch.GokuMuiHeadFrames;
import patch.GokuUiSignHeadFrames;

public final class VegetaEgoHeadFrames {
    private static final short[] IDLE_IDS = new short[]{17253, 17254, 17255};
    private static final short[] RUN_IDS = new short[]{17256, 17257, 17258};
    private static final byte IDLE_X = -12;
    private static final byte IDLE_Y = -29;
    private static final byte RUN_X = -14;
    private static final byte RUN_Y = -30;

    private VegetaEgoHeadFrames() {
    }

    public static void beforeDraw(c_0 c_02) {
        if (c_02 == null || c_02.aB != 2102) {
            return;
        }
        az_0[] az_0Array = am.var_a_az_0_arr_a;
        if (az_0Array == null || az_0Array.length <= 2102) {
            return;
        }
        az_0 az_02 = az_0Array[2102];
        if (az_02 == null || az_02.a == null) {
            return;
        }
        boolean bl2 = c_02.var_int_w == 2;
        int n2 = ai_0.jW / 6 % 3;
        if (n2 < 0) {
            n2 += 3;
        }
        short s = bl2 ? RUN_IDS[n2] : IDLE_IDS[n2];
        int n3 = bl2 ? -14 : -12;
        int n4 = bl2 ? -30 : -29;
        for (int i = 0; i < 3 && i < az_02.a.length; ++i) {
            at at2 = az_02.a[i];
            if (at2 == null) continue;
            at2.J = s;
            at2.aq = (byte)n3;
            at2.ar = (byte)n4;
        }
    }

    public static int frameId(boolean bl2, int n2) {
        int n3 = n2 / 6 % 3;
        if (n3 < 0) {
            n3 += 3;
        }
        return bl2 ? RUN_IDS[n3] : IDLE_IDS[n3];
    }

    public static void beforeDraw(c_0 c_02, int n2) {
        VegetaEgoHeadFrames.beforeDraw(c_02);
        GokuUiSignHeadFrames.beforeDraw(c_02, n2);
        GokuMuiHeadFrames.beforeDraw(c_02, n2);
    }
}

