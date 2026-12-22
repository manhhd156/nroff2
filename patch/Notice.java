/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import patch.BadgeBridge;
import patch.KKRBridge;
import patch.MR;
import patch.PrivateZone;
import patch.ServerGameClock;
import patch.WMBridge;
import patch.WukongMountain;
import patch.YardratRoamTravel;

public final class Notice {
    private static boolean startupQueued;
    private static long nextLetterNormalizeAt;

    private Notice() {
    }

    public static void tick() {
        BadgeBridge.tick();
        try {
            MR.tick();
            WukongMountain.tick();
            PrivateZone.tick();
            YardratRoamTravel.tick();
            long l2 = ServerGameClock.nowMillis();
            if (l2 >= nextLetterNormalizeAt) {
                nextLetterNormalizeAt = l2 + 250L;
                WMBridge.normalizeLetterStacks(KKRBridge.player());
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (startupQueued) {
            return;
        }
        try {
            am am2 = am.a_am_a();
            if (am2 == null) {
                return;
            }
            startupQueued = true;
            Notice.push("[H\u1ec7 th\u1ed1ng] Ch\u00fac c\u00e1c b\u1ea1n ch\u01a1i game vui v\u1ebb - KKRxMRHxRILMMxQMINH");
            Notice.push("M\u1ecdi h\u00e0nh vi s\u1eed d\u1ee5ng file n\u00e0y v\u1edbi m\u1ee5c \u0111\u00edch th\u01b0\u01a1ng m\u1ea1i \u0111\u1ec1u l\u00e0 vi ph\u1ea1m ph\u00e1p lu\u1eadt");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void boss(String string) {
        if (string == null || string.length() == 0) {
            return;
        }
        Notice.push(string);
    }

    public static void push(String string) {
        try {
            am am2 = am.a_am_a();
            if (am2 == null) {
                return;
            }
            am.dW = true;
            am2.i(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

