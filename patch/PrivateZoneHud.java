/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.bE;
import a.ba;
import patch.PrivateZone;

public final class PrivateZoneHud {
    private static final byte HUD_ID = -105;
    private static bE hud;

    private PrivateZoneHud() {
    }

    private static int seconds(long l2) {
        if (l2 <= 0L) {
            return 0;
        }
        long l3 = (l2 + 999L) / 1000L;
        return l3 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l3;
    }

    private static void removeObject(bE bE2) {
        if (bE2 == null) {
            return;
        }
        try {
            if (am.var_a_O_aa != null) {
                am.var_a_O_aa.a(bE2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void remove() {
        PrivateZoneHud.removeObject(hud);
        hud = null;
    }

    private static boolean attached() {
        try {
            return hud != null && am.var_a_O_aa != null && am.var_a_O_aa.contains(hud);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void removeOldPrivateZoneSlot() {
        try {
            if (am.var_a_O_aa == null) {
                return;
            }
            bE bE2 = bE.b(1);
            if (bE2 != null) {
                am.var_a_O_aa.a(bE2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void tick() {
        try {
            if (ba.pU != 164) {
                PrivateZoneHud.remove();
                return;
            }
            long l2 = PrivateZone.remaining();
            if (l2 <= 0L) {
                PrivateZoneHud.remove();
                return;
            }
            if (am.var_a_O_aa == null) {
                return;
            }
            PrivateZoneHud.removeOldPrivateZoneSlot();
            int n2 = PrivateZoneHud.seconds(l2);
            if (!PrivateZoneHud.attached()) {
                hud = new bE();
                hud.a((byte)-105, "Map ri\u00eang t\u01b0:", n2);
                am.var_a_O_aa.b(hud);
                return;
            }
            int n3 = PrivateZoneHud.hud.tj * 60 + PrivateZoneHud.hud.ti;
            int n4 = n3 - n2;
            if (n4 < 0) {
                n4 = -n4;
            }
            if (n4 > 2) {
                hud.a((byte)-105, "Map ri\u00eang t\u01b0:", n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

