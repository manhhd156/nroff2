/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.aa;
import a.a.e_0;
import a.ab;
import a.ai_0;
import patch.LegendQuest;

public final class TimeRing {
    private TimeRing() {
    }

    public static boolean tryUse(ab ab2) {
        if (ab2 != null && ab2.a != null && ab2.a.aj == 992) {
            LegendQuest.onTimeRingUsed();
            ai_0.cy();
            boolean bl2 = aa.d(160, 200, 336);
            if (!bl2) {
                e_0.B("Kh\u00f4ng th\u1ec3 \u0111\u1ebfn H\u00e0nh tinh Th\u1ef1c V\u1eadt l\u00fac n\u00e0y.");
            }
            return true;
        }
        return false;
    }
}

