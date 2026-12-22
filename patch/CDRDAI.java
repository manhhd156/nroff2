/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.c_0;
import patch.CDRD;
import patch.CDRDActorLongE;
import patch.KKRBridge;
import patch.NamekSquadWorldChain;
import patch.ServerGameClock;

public final class CDRDAI {
    private static c_0 actor;
    private static int actorId;
    private static boolean exploding;
    private static long explodeAt;
    private static long nextRollAt;
    private static boolean healing;
    private static long healUntil;
    private static long nextHealAt;
    private static int healTicks;
    private static boolean transforming;
    private static long transformAt;
    private static boolean transformed;
    private static c_0 specialTarget;
    private static long specialClearAt;

    private CDRDAI() {
    }

    private static boolean finalMap() {
        try {
            return ba.pU == 144;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean saib(int n2) {
        return n2 <= -6001 && n2 >= -6006;
    }

    private static void resetFor(c_0 c_02, int n2, long l2) {
        actor = c_02;
        actorId = n2;
        exploding = false;
        explodeAt = 0L;
        nextRollAt = l2 + 10000L;
        healing = false;
        healUntil = 0L;
        nextHealAt = 0L;
        healTicks = 0;
        transforming = false;
        transformAt = 0L;
        transformed = n2 == -6011 && c_02 != null && c_02.var_byte_n == 1;
        specialTarget = null;
        specialClearAt = 0L;
    }

    private static c_0 find(int n2) {
        try {
            if (am.U == null) {
                return null;
            }
            for (int i = 0; i < am.U.size(); ++i) {
                Object e2 = am.U.elementAt(i);
                if (!(e2 instanceof c_0)) continue;
                c_0 c_02 = (c_0)e2;
                if (c_02.var_int_z != n2 || !c_02.var_boolean_k || c_02.var_long_c <= 0L) continue;
                return c_02;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    public static long adjustIncomingDamage(long l2, c_0 c_02) {
        long l3;
        block12: {
            l3 = l2;
            try {
                l3 = NamekSquadWorldChain.adjustIncomingDamageCombined(l2, c_02);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                if (c_02 == null || !CDRDAI.finalMap() || !CDRDAI.saib(c_02.var_int_z) || c_02.var_long_c <= 0L) {
                    return l3;
                }
                long l4 = ServerGameClock.nowMillis();
                if (actor != c_02 || actorId != c_02.var_int_z) {
                    CDRDAI.resetFor(c_02, c_02.var_int_z, l4);
                }
                if (exploding || l3 < c_02.var_long_c) break block12;
                long l5 = c_02.var_long_c;
                if (l5 > 1L) {
                    try {
                        KKRBridge.damageChar(c_02, l5 - 1L);
                    }
                    catch (Throwable throwable) {
                        c_02.var_long_c = 1L;
                        c_02.var_long_t = 1L;
                    }
                } else {
                    c_02.var_long_c = 1L;
                    c_02.var_long_t = 1L;
                }
                exploding = true;
                explodeAt = l4 + 2500L;
                try {
                    c_02.var_boolean_w = true;
                    c_02.b(true);
                    c_02.var_int_ac = 2000;
                    c_02.var_long_m = l4;
                    c_02.a("He he he");
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                return 0L;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return l3;
    }

    private static void finishExplosion(c_0 c_02) {
        try {
            long l2;
            c_0 c_03 = c_0.a_c_0_a();
            if (c_03 != null && c_03.var_long_c > 0L) {
                l2 = c_02.var_long_d * 100L;
                if (l2 < 1L) {
                    l2 = 1L;
                }
                try {
                    c_03.a(l2, 0L, false, false);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            c_02.var_boolean_w = false;
            l2 = c_02.var_long_c;
            if (l2 < 1L) {
                l2 = 1L;
            }
            try {
                c_02.a(l2, 0L, false, false);
            }
            catch (Throwable throwable) {
                c_02.var_long_c = 0L;
                c_02.var_long_t = 0L;
            }
            try {
                CDRD.onBossActorDead(c_02);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            c_02.var_long_c = 0L;
            c_02.var_long_t = 0L;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        exploding = false;
        explodeAt = 0L;
    }

    private static void tickNadic(c_0 c_02, long l2) {
        if (healing) {
            if (l2 >= healUntil || healTicks >= 10 || c_02.var_long_c >= c_02.var_long_d) {
                healing = false;
                c_02.var_boolean_w = false;
                return;
            }
            if (l2 >= nextHealAt + 1000L) {
                long l3;
                nextHealAt = l2;
                ++healTicks;
                long l4 = c_02.var_long_d * 8L / 100L;
                if (l4 < 1L) {
                    l4 = 1L;
                }
                if ((l3 = c_02.var_long_c + l4) > c_02.var_long_d) {
                    l3 = c_02.var_long_d;
                }
                c_02.var_long_c = l3;
                c_02.var_long_t = l3;
            }
            return;
        }
        if (l2 >= nextRollAt) {
            nextRollAt = l2 + 10000L;
            int n2 = 1;
            try {
                n2 = KKRBridge.random(20);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (n2 == 0) {
                healing = true;
                healUntil = l2 + 10000L;
                nextHealAt = l2 - 1000L;
                healTicks = 0;
                c_02.var_boolean_w = true;
                try {
                    c_02.a("\u1ed0p la...Xay da da!");
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
    }

    private static void completeTransform(c_0 c_02) {
        try {
            long l2 = c_02.var_long_d * 2L;
            if (l2 > 2000000000L) {
                l2 = 2000000000L;
            }
            if (l2 < 1L) {
                l2 = 1L;
            }
            c_02.var_long_d = l2;
            c_02.var_long_c = l2;
            c_02.var_long_t = l2;
            c_02.var_long_b = l2;
            CDRDActorLongE.set(c_02, l2);
            c_02.var_byte_n = 1;
            c_02.var_boolean_w = false;
            c_02.var_byte_e = (byte)5;
            try {
                c_02.a("Th\u1ebf n\u00e0o? Mi \u0111\u00e3 th\u1ea5y ph\u00e9p bi\u1ebfn h\u00ecnh c\u1ee7a ng\u01b0\u1eddi Xayda r\u1ed3i ch\u1ee9?");
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        transformed = true;
        transforming = false;
        transformAt = 0L;
    }

    private static void tickCadic(c_0 c_02, long l2) {
        if (specialTarget != null && specialClearAt > 0L && l2 >= specialClearAt) {
            try {
                specialTarget.void_k();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            specialTarget = null;
            specialClearAt = 0L;
        }
        if (transforming) {
            if (l2 >= transformAt) {
                CDRDAI.completeTransform(c_02);
            }
            return;
        }
        if (!transformed && c_02.var_long_c > 0L && c_02.var_long_c < c_02.var_long_d / 2L) {
            transforming = true;
            transformAt = l2 + 2000L;
            c_02.var_byte_e = 0;
            c_02.var_boolean_w = true;
            try {
                c_02.a("Ha ha ha, ha ha ha");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return;
        }
        if (l2 >= nextRollAt) {
            nextRollAt = l2 + 10000L;
            int n2 = 1;
            try {
                n2 = KKRBridge.random(20);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (n2 == 0) {
                c_0 c_03 = null;
                try {
                    c_03 = c_0.a_c_0_a();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                if (c_03 != null) {
                    c_03.var_boolean_ai = true;
                    specialTarget = c_03;
                    specialClearAt = l2 + 5000L;
                    try {
                        c_02.a("Tuy\u1ec7t chi\u00eau h\u1ee7y di\u1ec7t c\u1ee7a m\u00f4n ph\u00e1i Xayda");
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
            }
        }
    }

    public static void tick() {
        try {
            long l2 = ServerGameClock.nowMillis();
            if (!CDRDAI.finalMap()) {
                if (specialTarget != null) {
                    try {
                        specialTarget.void_k();
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                actor = null;
                actorId = 0;
                specialTarget = null;
                specialClearAt = 0L;
                return;
            }
            int n2 = CDRD.currentBossId();
            if (!CDRDAI.saib(n2) && n2 != -6010 && n2 != -6011) {
                return;
            }
            c_0 c_02 = CDRDAI.find(n2);
            if (c_02 == null) {
                return;
            }
            if (actor != c_02 || actorId != n2) {
                CDRDAI.resetFor(c_02, n2, l2);
            }
            if (CDRDAI.saib(n2)) {
                if (exploding && l2 >= explodeAt) {
                    CDRDAI.finishExplosion(c_02);
                }
                return;
            }
            if (n2 == -6010) {
                CDRDAI.tickNadic(c_02, l2);
            } else if (n2 == -6011) {
                CDRDAI.tickCadic(c_02, l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

