/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.c_0;
import patch.DH23Access;
import patch.KKRCombatFix;
import patch.KKRDH23;

public final class PocolloPhase2 {
    private static c_0 lastBoss;
    private static boolean phase2;

    private PocolloPhase2() {
    }

    private static void reset() {
        lastBoss = null;
        phase2 = false;
    }

    private static void bind(c_0 c_02) {
        if (c_02 != lastBoss) {
            lastBoss = c_02;
            phase2 = false;
        }
    }

    private static c_0 findBoss() {
        try {
            if (am.U == null) {
                return null;
            }
            for (int i = am.U.size() - 1; i >= 0; --i) {
                c_0 c_02;
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0) || DH23Access.z(c_02 = (c_0)e2) != -92 || !DH23Access.alive(c_02)) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void applyParts(c_0 c_02) {
        DH23Access.setHeadA(c_02, 1285);
        DH23Access.setHead(c_02, 1285);
        DH23Access.setBody(c_02, 1286);
        DH23Access.setLeg(c_02, 1287);
    }

    private static void transform(c_0 c_02) {
        if (c_02 == null || phase2) {
            return;
        }
        PocolloPhase2.bind(c_02);
        phase2 = true;
        PocolloPhase2.applyParts(c_02);
        long l2 = DH23Access.maxHp(c_02);
        if (l2 > 0L) {
            DH23Access.setHp(c_02, l2);
            DH23Access.setT(c_02, l2);
        }
        DH23Access.setAlive(c_02, true);
        DH23Access.setW(c_02, 0);
        try {
            KKRCombatFix.setByteField(c_02, "e", (byte)3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void tick() {
        try {
            if (!KKRDH23.isRuntimeActive() || ba.pU != 186 || KKRCombatFix.nativeBossId() != -92) {
                PocolloPhase2.reset();
                return;
            }
            c_0 c_02 = PocolloPhase2.findBoss();
            if (c_02 == null) {
                return;
            }
            PocolloPhase2.bind(c_02);
            if (phase2) {
                PocolloPhase2.applyParts(c_02);
                return;
            }
            long l2 = DH23Access.maxHp(c_02);
            long l3 = DH23Access.hp(c_02);
            if (l2 > 0L && l3 > 0L && l3 <= l2 / 2L) {
                PocolloPhase2.transform(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean interceptDeath(c_0 c_02) {
        try {
            if (c_02 == null || !KKRDH23.isRuntimeActive() || ba.pU != 186) {
                return false;
            }
            if (KKRCombatFix.nativeBossId() != -92 || DH23Access.z(c_02) != -92) {
                return false;
            }
            PocolloPhase2.bind(c_02);
            if (!phase2) {
                PocolloPhase2.transform(c_02);
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }
}

