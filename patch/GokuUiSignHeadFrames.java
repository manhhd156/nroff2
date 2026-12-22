/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.at;
import a.az_0;
import a.c_0;

public final class GokuUiSignHeadFrames {
    private static final short[] IDLE_IDS = new short[]{16945, 16946, 16947};
    private static final short[] RUN_IDS = new short[]{16948, 16949, 16950};
    private static final byte[] IDLE_DY = new byte[]{0, 2, -1};
    private static final byte[] RUN_DY = new byte[]{0, 0, -1};

    private GokuUiSignHeadFrames() {
    }

    private static int phase(int n2) {
        if (n2 >= 0 && n2 <= 2) {
            return n2;
        }
        if (n2 >= 3 && n2 <= 6) {
            switch (n2) {
                case 3: {
                    return 0;
                }
                case 4: {
                    return 1;
                }
                case 5: {
                    return 2;
                }
            }
            return 1;
        }
        if (n2 >= 7 && n2 <= 32) {
            return (n2 - 7) % 3;
        }
        return 0;
    }

    public static void beforeDraw(c_0 c_02, int n2) {
        if (c_02 == null || c_02.aB != 2202) {
            return;
        }
        az_0[] az_0Array = am.var_a_az_0_arr_a;
        if (az_0Array == null || az_0Array.length <= 2202 || az_0Array[2202] == null) {
            return;
        }
        at[] atArray = az_0Array[2202].a;
        if (atArray == null || atArray.length < 2) {
            return;
        }
        int n3 = GokuUiSignHeadFrames.phase(n2);
        if (atArray[0] != null) {
            atArray[0].J = IDLE_IDS[n3];
            atArray[0].aq = (byte)-5;
            atArray[0].ar = (byte)(-22 + IDLE_DY[n3]);
        }
        if (atArray[1] != null) {
            atArray[1].J = RUN_IDS[n3];
            atArray[1].aq = (byte)-6;
            atArray[1].ar = (byte)(-22 + RUN_DY[n3]);
        }
        if (atArray.length > 2 && atArray[2] != null) {
            atArray[2].J = IDLE_IDS[n3];
            atArray[2].aq = (byte)-5;
            atArray[2].ar = (byte)(-22 + IDLE_DY[n3]);
        }
    }

    public static void beforeDraw(c_0 c_02) {
        GokuUiSignHeadFrames.beforeDraw(c_02, 0);
    }

    public static int frameId(boolean bl2, int n2) {
        int n3 = n2 / 6 % 3;
        if (n3 < 0) {
            n3 += 3;
        }
        return bl2 ? RUN_IDS[n3] : IDLE_IDS[n3];
    }
}

