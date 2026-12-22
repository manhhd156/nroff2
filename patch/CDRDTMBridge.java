/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.m;
import patch.BDKBGateFix;
import patch.CDRD;
import patch.CDRDAI;
import patch.IR;
import patch.SuperMobCycle;

public final class CDRDTMBridge {
    private CDRDTMBridge() {
    }

    private static boolean cdrdMap() {
        int n2 = ba.pU;
        return n2 >= 141 && n2 <= 144;
    }

    public static long adjustTreasureMobDamage(m m2, long l2) {
        long l3;
        long l4 = IR.adjustTreasureMobDamage(m2, l2);
        if (!CDRDTMBridge.cdrdMap()) {
            long l5 = l4;
            return SuperMobCycle.adjustOutgoingDamage(m2, l5);
        }
        try {
            l3 = CDRD.adjustMobDamage(m2, l4);
        }
        catch (Throwable throwable) {
            long l6 = l4;
            return SuperMobCycle.adjustOutgoingDamage(m2, l6);
        }
        return SuperMobCycle.adjustOutgoingDamage(m2, l3);
    }

    public static boolean preventRespawn(m m2) {
        if (CDRDTMBridge.cdrdMap()) {
            try {
                if (CDRD.preventRespawn(m2)) {
                    return true;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return IR.preventRespawn(m2);
    }

    public static void onMobDefeated(m m2) {
        IR.onMobDefeated(m2);
        if (!CDRDTMBridge.cdrdMap()) {
            return;
        }
        try {
            CDRD.onMobDefeated(m2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void tick() {
        IR.tick();
        BDKBGateFix.tick();
        if (!CDRDTMBridge.cdrdMap()) {
            return;
        }
        try {
            CDRD.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            CDRDAI.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

