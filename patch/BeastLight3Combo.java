/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import patch.BeastKnockback;
import patch.EgoFlight;

public final class BeastLight3Combo {
    private static final long LIGHT3_HIT_OFFSET_MS = 236L;
    private static final int ACERTOU_DISTANCE = 18;

    private BeastLight3Combo() {
    }

    private static int get(Object object, String string) {
        if (object == null) {
            return 0;
        }
        try {
            return object.getClass().getField(string).getInt(object);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static void onLight3Hit(Object object, Object object2, int n2, long l2) {
        BeastKnockback.startAt(object2, n2, l2 + 236L);
    }

    public static void enterAcertou(Object object, Object object2, int n2, long l2) {
        BeastKnockback.tickAt(l2);
        if (object == null || object2 == null) {
            return;
        }
        int n3 = BeastLight3Combo.get(object2, "p");
        int n4 = n3 - (n2 < 0 ? -18 : 18);
        int n5 = ba.pM;
        int n6 = n5 > 80 ? Math.max(34, Math.min(n5 - 34, n4)) : n4;
        int n7 = BeastLight3Combo.get(object, "q");
        try {
            EgoFlight.put((c_0)object, n6, n7);
        }
        catch (Throwable throwable) {
            try {
                object.getClass().getField("p").setInt(object, n6);
                object.getClass().getField("g").setInt(object, n6);
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }
}

