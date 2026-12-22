/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.d_0;
import a.a.r_0;
import a.a.x;
import a.ba;
import a.m;
import a.u_0;

public final class SuperMobCycle {
    private static int mapId = -1;
    private static int kills;
    private static boolean armed;
    private static int activeSlot;

    static {
        activeSlot = -1;
    }

    private SuperMobCycle() {
    }

    private static boolean excluded(int n2) {
        return n2 >= 53 && n2 <= 62 || n2 >= 135 && n2 <= 138 || n2 >= 141 && n2 <= 144;
    }

    public static void resetZone() {
        mapId = ba.pU;
        kills = 0;
        armed = false;
        activeSlot = -1;
    }

    private static void sync() {
        if (mapId != ba.pU) {
            SuperMobCycle.resetZone();
        }
    }

    private static boolean eligible(m m2) {
        return m2 != null && !SuperMobCycle.excluded(ba.pU) && !d_0.c(m2) && !m2.p() && m2.var_long_C >= 3000L && m2.cG != 0 && m2.cG != 76 && m2.cG != 103 && m2.cG != 117;
    }

    private static boolean ourSuper(m m2) {
        if (m2 != null) {
            SuperMobCycle.sync();
            if (activeSlot != -1 && (m2.cF & 0xFF) == activeSlot) {
                return true;
            }
        }
        return false;
    }

    public static void onMobDefeated(m m2) {
        if (m2 != null) {
            SuperMobCycle.sync();
            if (!SuperMobCycle.excluded(ba.pU)) {
                if (SuperMobCycle.ourSuper(m2)) {
                    m2.var_byte_v = 0;
                    m2.cK = 0;
                    activeSlot = -1;
                    kills = 0;
                    armed = false;
                } else if (activeSlot == -1 && !armed && SuperMobCycle.eligible(m2) && ++kills >= 5) {
                    kills = 5;
                    armed = true;
                }
            }
        }
    }

    public static void onRespawn(m m2) {
        if (m2 != null) {
            SuperMobCycle.sync();
            if (armed && activeSlot == -1 && SuperMobCycle.eligible(m2)) {
                activeSlot = m2.cF & 0xFF;
                armed = false;
                m2.var_byte_v = 1;
                m2.cK = u_0.b(0, 3);
            }
        }
    }

    public static long adjustOutgoingDamage(m m2, long l2) {
        if (SuperMobCycle.ourSuper(m2)) {
            if (!SuperMobCycle.heroicCharmActive()) {
                return l2 * 2L;
            }
            return l2;
        }
        return l2;
    }

    public static long adjustIncomingDamage(m m2, long l2) {
        if (SuperMobCycle.ourSuper(m2) && l2 > 0L) {
            if (l2 <= 1L) {
                return 1L;
            }
            long l3 = l2 / 2L;
            if (l3 <= 0L) {
                l3 = 1L;
            }
            return l3;
        }
        return l2;
    }

    public static int getKillCount() {
        return kills;
    }

    public static boolean isArmed() {
        return armed;
    }

    public static int getActiveSlot() {
        return activeSlot;
    }

    private static boolean heroicCharmActive() {
        return x.boolean_h(r_0.a().var_a_a_H_b, 216);
    }
}

