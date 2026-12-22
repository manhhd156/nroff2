/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.r_0;
import a.a.x;
import a.am;
import a.ba;
import a.c_0;
import java.util.Random;
import patch.PowerLimit;

public final class FutureDeathPenalty {
    private static final Random RNG = new Random();
    private static boolean playerDeadLatch;
    private static boolean discipleDeadLatch;
    private static boolean discipleWasAlive;

    private FutureDeathPenalty() {
    }

    public static c_0 playerAndTick() {
        c_0 c_02 = null;
        try {
            c_02 = c_0.a_c_0_a();
        }
        catch (Throwable throwable) {
            return null;
        }
        try {
            FutureDeathPenalty.observePlayer(c_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            FutureDeathPenalty.observeDisciple();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return c_02;
    }

    private static void observePlayer(c_0 c_02) {
        long l2;
        if (c_02 == null) {
            return;
        }
        if (c_02.var_long_c > 0L) {
            playerDeadLatch = false;
            return;
        }
        if (playerDeadLatch) {
            return;
        }
        playerDeadLatch = true;
        if (!FutureDeathPenalty.isFutureMap(FutureDeathPenalty.currentMap())) {
            return;
        }
        H h = FutureDeathPenalty.playerData();
        if (h == null) {
            return;
        }
        PowerLimit.ensure(h);
        long l3 = h.bT;
        if (l3 <= 0L) {
            return;
        }
        int n2 = FutureDeathPenalty.randomRate();
        long l4 = FutureDeathPenalty.lossFor(l3, n2);
        h.bT = l2 = l3 - l4;
        c_02.var_long_a = l2;
        c_02.void_m();
        FutureDeathPenalty.save(h);
        FutureDeathPenalty.serverChat("B\u1ea1n \u0111\u00e3 m\u1ea5t " + FutureDeathPenalty.pct(n2) + "% s\u1ee9c m\u1ea1nh (" + l4 + ") khi g\u1ee5c ng\u00e3 t\u1ea1i T\u01b0\u01a1ng lai.");
    }

    private static void observeDisciple() {
        long l2;
        c_0 c_02;
        H h = FutureDeathPenalty.playerData();
        if (h == null || !h.gN) {
            return;
        }
        try {
            c_02 = c_0.a_c_0_b();
        }
        catch (Throwable throwable) {
            return;
        }
        if (c_02 == null) {
            return;
        }
        boolean bl2 = FutureDeathPenalty.discipleIsActive(c_02);
        if (c_02.var_long_c > 0L) {
            if (bl2) {
                discipleWasAlive = true;
                discipleDeadLatch = false;
            }
            return;
        }
        if (!discipleWasAlive || discipleDeadLatch) {
            return;
        }
        discipleDeadLatch = true;
        discipleWasAlive = false;
        if (!FutureDeathPenalty.isFutureMap(FutureDeathPenalty.currentMap())) {
            return;
        }
        PowerLimit.ensure(h);
        long l3 = h.cj;
        if (l3 <= 0L) {
            return;
        }
        int n2 = FutureDeathPenalty.randomRate();
        long l4 = FutureDeathPenalty.lossFor(l3, n2);
        h.cj = l2 = l3 - l4;
        c_02.var_long_a = l2;
        c_02.void_m();
        FutureDeathPenalty.save(h);
        FutureDeathPenalty.serverChat("\u0110\u1ec7 t\u1eed \u0111\u00e3 m\u1ea5t " + FutureDeathPenalty.pct(n2) + "% s\u1ee9c m\u1ea1nh (" + l4 + ") khi g\u1ee5c ng\u00e3 t\u1ea1i T\u01b0\u01a1ng lai.");
    }

    private static boolean discipleIsActive(c_0 c_02) {
        try {
            return am.U != null && am.U.contains(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static H playerData() {
        try {
            r_0 r_02 = r_0.a();
            return r_02 == null ? null : r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static int currentMap() {
        try {
            return ba.pU;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static void save(H h) {
        try {
            x.b(h, true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void serverChat(String string) {
        try {
            if (am.var_a_am_a != null) {
                am.var_a_am_a.i(string);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int randomRate() {
        int n2 = FutureDeathPenalty.currentMap();
        if (n2 >= 201 && n2 <= 208) {
            return 10 + RNG.nextInt(41);
        }
        return 50 + RNG.nextInt(51);
    }

    private static long lossFor(long l2, int n2) {
        long l3 = FutureDeathPenalty.scaledTenThousand(l2, n2);
        if (l3 < 1L) {
            l3 = 1L;
        }
        if (l3 > l2) {
            l3 = l2;
        }
        return l3;
    }

    private static String pct(int n2) {
        return n2 == 100 ? "1.00" : "0." + n2;
    }

    private static long scaledTenThousand(long l2, int n2) {
        long l3 = l2 / 10000L;
        long l4 = l2 % 10000L;
        return l3 * (long)n2 + l4 * (long)n2 / 10000L;
    }

    private static boolean isFutureMap(int n2) {
        if (n2 >= 201 && n2 <= 208) {
            return true;
        }
        switch (n2) {
            case 92: 
            case 93: 
            case 94: 
            case 96: 
            case 97: 
            case 98: 
            case 99: 
            case 100: 
            case 102: {
                return true;
            }
        }
        return false;
    }
}

