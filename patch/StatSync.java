/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.w_0;
import a.c_0;
import java.lang.reflect.Field;
import patch.AtomicSetBonus;
import patch.KKRBridge;
import patch.PorataCraft;
import patch.SatelliteSystem;
import patch.ServerGameClock;

public final class StatSync {
    private static final int OPT_CRIT_DMG = 5;
    private static final int OPT_REDUCTION = 94;
    private static final int OPT_CHAMPA_SET = 255;
    private static final int ROSE_COSTUME = 1731;
    private static final int PINK_SCYTHE = 1702;

    private StatSync() {
    }

    public static int syncAndReduction(H h) {
        int n2 = StatSync.totalCritChance(h);
        int n3 = StatSync.satInt(StatSync.totalCritDamage(h));
        int n4 = StatSync.satInt(StatSync.totalDamageReduction(h));
        c_0 c_02 = KKRBridge.playerChar();
        StatSync.setIntField(c_02, "I", n2);
        StatSync.setIntField(c_02, "bh", n3);
        StatSync.setIntField(c_02, "bg", n4);
        return n4;
    }

    private static int totalCritChance(H h) {
        if (h == null) {
            return 0;
        }
        int n2 = w_0.applyKaioPlayerCritChance(h, h.xE);
        if (n2 < 0) {
            return 0;
        }
        return n2 > 100 ? 100 : n2;
    }

    private static long totalCritDamage(H h) {
        long l2;
        long l3;
        if (h == null) {
            return 0L;
        }
        long l4 = StatSync.sumOption(h.d, 5);
        int n2 = PorataCraft.addCritDamage(h, 0);
        if (n2 > 0) {
            l4 = StatSync.safeAdd(l4, n2);
        }
        if (w_0.countEquippedNail(h) >= 2) {
            l4 = StatSync.safeAdd(l4, 50L);
        }
        if (StatSync.countOptionFirstFive(h.d, 255) >= 5) {
            l4 = StatSync.safeAdd(l4, 50L);
        }
        if ((l3 = AtomicSetBonus.applyCritDamage(h, l2 = 10000L)) > l2) {
            l4 = StatSync.safeAdd(l4, (l3 - l2) / 100L);
        }
        if (StatSync.hasTemplate(h.d, 1731) && StatSync.hasTemplate(h.d, 1702)) {
            l4 = StatSync.safeAdd(l4, 5L);
        }
        return l4 < 0L ? 0L : l4;
    }

    private static long totalDamageReduction(H h) {
        if (h == null) {
            return 0L;
        }
        long l2 = StatSync.sumOption(h.d, 94);
        if (h.ce > ServerGameClock.nowMillis()) {
            l2 = StatSync.safeAdd(l2, 50L);
        }
        try {
            long l3;
            long l4;
            c_0 c_02 = KKRBridge.playerChar();
            if (c_02 != null && (l4 = SatelliteSystem.reduceIncoming(c_02, l3 = 10000L)) >= 0L && l4 < l3) {
                l2 = StatSync.safeAdd(l2, (l3 - l4) * 100L / l3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return l2 < 0L ? 0L : l2;
    }

    private static long sumOption(w_0[] w_0Array, int n2) {
        if (w_0Array == null) {
            return 0L;
        }
        long l2 = 0L;
        for (int i = 0; i < w_0Array.length; ++i) {
            w_0 w_02 = w_0Array[i];
            if (w_02 == null || w_02.av()) continue;
            w_02.fU();
            if (w_02.cE == null || w_02.cF == null) continue;
            int n3 = w_02.xk;
            if (n3 > w_02.cE.length) {
                n3 = w_02.cE.length;
            }
            if (n3 > w_02.cF.length) {
                n3 = w_02.cF.length;
            }
            for (int j = 0; j < n3; ++j) {
                if (w_02.cE[j] != n2 || w_02.cF[j] <= 0) continue;
                l2 = StatSync.safeAdd(l2, w_02.cF[j]);
            }
        }
        return l2;
    }

    private static int countOptionFirstFive(w_0[] w_0Array, int n2) {
        if (w_0Array == null) {
            return 0;
        }
        int n3 = 0;
        int n4 = w_0Array.length < 5 ? w_0Array.length : 5;
        for (int i = 0; i < n4; ++i) {
            if (!StatSync.hasOption(w_0Array[i], n2)) continue;
            ++n3;
        }
        return n3;
    }

    private static boolean hasOption(w_0 w_02, int n2) {
        if (w_02 == null || w_02.av()) {
            return false;
        }
        w_02.fU();
        if (w_02.cE == null) {
            return false;
        }
        int n3 = w_02.xk;
        if (n3 > w_02.cE.length) {
            n3 = w_02.cE.length;
        }
        for (int i = 0; i < n3; ++i) {
            if (w_02.cE[i] != n2) continue;
            return true;
        }
        return false;
    }

    private static boolean hasTemplate(w_0[] w_0Array, int n2) {
        if (w_0Array == null) {
            return false;
        }
        for (int i = 0; i < w_0Array.length; ++i) {
            w_0 w_02 = w_0Array[i];
            if (w_02 == null || w_02.av() || w_02.cG != n2) continue;
            return true;
        }
        return false;
    }

    private static void setIntField(Object object, String string, int n2) {
        if (object == null) {
            return;
        }
        try {
            Field[] fieldArray = object.getClass().getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != Integer.TYPE) continue;
                field.setInt(object, n2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long safeAdd(long l2, long l3) {
        if (l3 > 0L && l2 > Long.MAX_VALUE - l3) {
            return Long.MAX_VALUE;
        }
        if (l3 < 0L && l2 < Long.MIN_VALUE - l3) {
            return Long.MIN_VALUE;
        }
        return l2 + l3;
    }

    private static int satInt(long l2) {
        if (l2 <= 0L) {
            return 0;
        }
        if (l2 >= Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }
}

