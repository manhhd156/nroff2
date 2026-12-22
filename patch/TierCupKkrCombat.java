/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.D;
import a.am;
import a.ax_0;
import a.c_0;
import a.l_0;
import a.m;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import patch.ServerGameClock;

public final class TierCupKkrCombat {
    private static Object desc;
    private static c_0 bot;
    private static Class<?> dc;
    private static Method move;
    private static Method attack;
    private static Method range;
    private static Field pf;
    private static Field cf;
    private static long lastDecision;
    private static long controlUntil;
    private static long utilityUntil;
    private static long shieldUntil;
    private static long regenUntil;
    private static long nextRegen;
    private static long apeChannelUntil;
    private static long apeUntil;
    private static long lastBean;
    private static c_0 controlTarget;
    private static int controlKind;
    private static long controlExpire;
    private static int lastSlot;
    private static int regenLevel;
    private static int apeLevel;
    private static int beans;
    private static int beanLevel;
    private static int oldHead;
    private static int oldBody;
    private static int oldLeg;
    private static m egg;
    private static long eggUntil;
    private static final long DECISION = 200L;
    private static final int[] BEAN;
    private static final int[] APE;
    private static final int[] EGGSPR;
    private static final int[] EGGHP;

    private TierCupKkrCombat() {
    }

    public static synchronized void bind(c_0 c_02, c_0 c_03, int n2, long l2, long l3, int n3, int n4, String string, int n5, int n6, int n7) {
        TierCupKkrCombat.unbind();
        bot = c_02;
        if (c_02 == null) {
            return;
        }
        try {
            n2 = Math.max(0, Math.min(2, n2));
            dc = Class.forName("a.a.d$a");
            Constructor<?> constructor = dc.getDeclaredConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE);
            constructor.setAccessible(true);
            desc = constructor.newInstance(-1, -1, -6201, 0, n4, 0, string == null ? "Doi thu" : string, n5, n6, n7, Math.max(1L, l2), TierCupKkrCombat.clamp(l3), n3);
            TierCupKkrCombat.setInt(c_02, "be", n2);
            TierCupKkrCombat.setInt(c_02, "bf", n2);
            int[][] nArray = TierCupKkrCombat.skills(n2);
            TierCupKkrCombat.setObj(desc, "F", nArray);
            TierCupKkrCombat.setObj(desc, "h", new long[nArray.length]);
            TierCupKkrCombat.setByte(desc, "aM", 1);
            TierCupKkrCombat.setInt(desc, "vR", TierCupKkrCombat.clamp(l3));
            TierCupKkrCombat.initNative();
            pf = TierCupKkrCombat.f(desc, "F");
            cf = TierCupKkrCombat.f(desc, "h");
            beans = TierCupKkrCombat.getByte(c_02, "bf", 0) == 2 ? 20 : 10;
            beanLevel = TierCupKkrCombat.beanLevel(Math.max(1L, TierCupKkrCombat.maxHp(c_02)));
        }
        catch (Throwable throwable) {
            desc = null;
        }
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || c_02 != bot || desc == null) {
            return false;
        }
        try {
            long l3;
            long l4;
            long l5;
            long[] lArray;
            if (!TierCupKkrCombat.alive(c_02) || !TierCupKkrCombat.alive(c_03) || TierCupKkrCombat.hp(c_02) <= 0L || TierCupKkrCombat.hp(c_03) <= 0L) {
                return false;
            }
            TierCupKkrCombat.tickStates(c_02, l2);
            if (apeChannelUntil > l2) {
                return true;
            }
            if (TierCupKkrCombat.useBean(c_02, l2)) {
                return true;
            }
            if (lastDecision != 0L && l2 - lastDecision < 200L) {
                return true;
            }
            lastDecision = l2;
            int[][] nArray = (int[][])pf.get(desc);
            int n2 = TierCupKkrCombat.choose(c_02, nArray, lArray = (long[])cf.get(desc), l2, l5 = (l4 = (long)TierCupKkrCombat.x(c_03) - (long)TierCupKkrCombat.x(c_02)) * l4 + (l3 = (long)TierCupKkrCombat.y(c_03) - (long)TierCupKkrCombat.y(c_02)) * l3);
            if (n2 < 0) {
                TierCupKkrCombat.approach(c_02, c_03, 70);
                return true;
            }
            int[] nArray2 = nArray[n2];
            int n3 = nArray2[0];
            int n4 = Math.max(1, nArray2[1]);
            Meta meta = TierCupKkrCombat.meta(n3, n4, nArray2.length > 2 ? nArray2[2] : 400);
            int n5 = TierCupKkrCombat.effRange(n3, nArray2);
            if (!TierCupKkrCombat.self(n3) && n5 > 0 && l5 > (long)n5 * (long)n5) {
                TierCupKkrCombat.approach(c_02, c_03, Math.max(36, n5 - 18));
                return true;
            }
            if (!TierCupKkrCombat.pay(c_02, meta)) {
                return true;
            }
            lArray[n2] = l2;
            lastSlot = n2;
            if (TierCupKkrCombat.control(n3)) {
                controlUntil = l2 + 1200L;
            }
            if (TierCupKkrCombat.utility(n3)) {
                utilityUntil = l2 + 4000L;
            }
            TierCupKkrCombat.setInt(desc, "vR", TierCupKkrCombat.clamp(Math.max(1L, TierCupKkrCombat.atk(c_02))));
            TierCupKkrCombat.special(c_02, c_03, n3, n4, l2);
            if (!TierCupKkrCombat.handled(n3)) {
                attack.invoke(null, c_02, desc, c_03, nArray2);
            }
            return true;
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    public static synchronized long adjustIncoming(c_0 c_02, long l2) {
        if (c_02 == bot && shieldUntil > ServerGameClock.nowMillis()) {
            return 1L;
        }
        return l2;
    }

    public static synchronized void unbind() {
        try {
            TierCupKkrCombat.restoreApe();
            TierCupKkrCombat.cleanupEgg();
            TierCupKkrCombat.expireControl();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        desc = null;
        bot = null;
        dc = null;
        range = null;
        attack = null;
        move = null;
        cf = null;
        pf = null;
        eggUntil = 0L;
        lastBean = 0L;
        apeUntil = 0L;
        apeChannelUntil = 0L;
        nextRegen = 0L;
        regenUntil = 0L;
        shieldUntil = 0L;
        utilityUntil = 0L;
        controlUntil = 0L;
        lastDecision = 0L;
        lastSlot = -1;
        beans = 0;
    }

    private static void tickStates(c_0 c_02, long l2) {
        if (shieldUntil > 0L && l2 >= shieldUntil) {
            try {
                c_02.ac();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            TierCupKkrCombat.setBool(c_02, "ad", false);
            shieldUntil = 0L;
        }
        if (egg != null && l2 >= eggUntil) {
            TierCupKkrCombat.cleanupEgg();
        }
        if (controlTarget != null && l2 >= controlExpire) {
            TierCupKkrCombat.expireControl();
        }
        if (apeChannelUntil > 0L && l2 >= apeChannelUntil) {
            int n2 = Math.max(1, Math.min(7, apeLevel));
            TierCupKkrCombat.setInt(c_02, "D", APE[n2 - 1]);
            TierCupKkrCombat.setInt(c_02, "E", 193);
            TierCupKkrCombat.setInt(c_02, "F", 194);
            TierCupKkrCombat.setBool(c_02, "aa", false);
            apeChannelUntil = 0L;
            apeUntil = l2 + (long)(n2 + 5) * 10000L;
        }
        if (apeUntil > 0L && l2 >= apeUntil) {
            TierCupKkrCombat.restoreApe();
        }
        if (regenUntil > 0L) {
            if (l2 >= regenUntil) {
                nextRegen = 0L;
                regenUntil = 0L;
                regenLevel = 0;
                TierCupKkrCombat.setBool(c_02, "w", false);
            } else {
                while (nextRegen > 0L && l2 >= nextRegen) {
                    long l3 = Math.max(1L, TierCupKkrCombat.maxHp(c_02));
                    long l4 = Math.max(1L, TierCupKkrCombat.maxKi(c_02));
                    int n3 = regenLevel + 3;
                    TierCupKkrCombat.setLong(c_02, "c", Math.min(l3, TierCupKkrCombat.hp(c_02) + Math.max(1L, l3 * (long)n3 / 100L)));
                    long l5 = Math.min(l4, TierCupKkrCombat.ki(c_02) + Math.max(1L, l4 * (long)n3 / 100L));
                    TierCupKkrCombat.setLong(c_02, "b", l5);
                    TierCupKkrCombat.syncPct(c_02, l5, l4);
                    nextRegen += 1000L;
                }
            }
        }
    }

    private static boolean useBean(c_0 c_02, long l2) {
        if (beans <= 0) {
            return false;
        }
        long l3 = Math.max(1L, TierCupKkrCombat.maxHp(c_02));
        long l4 = Math.max(1L, TierCupKkrCombat.maxKi(c_02));
        if (TierCupKkrCombat.hp(c_02) * 100L > l3 * 20L && TierCupKkrCombat.ki(c_02) * 100L > l4 * 10L) {
            return false;
        }
        if (lastBean != 0L && l2 - lastBean < 3000L) {
            return false;
        }
        lastBean = l2;
        --beans;
        long l5 = BEAN[Math.max(1, Math.min(10, beanLevel))];
        long l6 = Math.min(l3, TierCupKkrCombat.hp(c_02) + l5);
        long l7 = Math.min(l4, TierCupKkrCombat.ki(c_02) + l5);
        TierCupKkrCombat.setLong(c_02, "c", l6);
        TierCupKkrCombat.setLong(c_02, "b", l7);
        TierCupKkrCombat.syncPct(c_02, l7, l4);
        try {
            ax_0.a(11, c_02, 5);
            ax_0.a(104, c_02, 4);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    private static int choose(c_0 c_02, int[][] nArray, long[] lArray, long l2, long l3) throws Exception {
        int n2 = Math.min(nArray.length, lArray.length);
        int n3 = (lastSlot + 1 + n2) % n2;
        int n4 = -1;
        int n5 = -1;
        int n6 = -1;
        for (int i = 0; i < n2; ++i) {
            boolean bl2;
            int n7 = (n3 + i) % n2;
            int[] nArray2 = nArray[n7];
            if (nArray2 == null || nArray2.length < 2) continue;
            int n8 = nArray2[0];
            int n9 = Math.max(1, nArray2[1]);
            Meta meta = TierCupKkrCombat.meta(n8, n9, nArray2.length > 2 ? nArray2[2] : 400);
            if (lArray[n7] != 0L && l2 - lArray[n7] < Math.max(200L, meta.cd) || !TierCupKkrCombat.afford(c_02, meta) || !TierCupKkrCombat.allow(c_02, n8, l2)) continue;
            int n10 = TierCupKkrCombat.effRange(n8, nArray2);
            boolean bl3 = bl2 = TierCupKkrCombat.self(n8) || n10 <= 0 || l3 <= (long)n10 * (long)n10;
            if (!bl2) {
                if (n4 >= 0) continue;
                n4 = n7;
                continue;
            }
            if (TierCupKkrCombat.control(n8)) {
                if (l2 < controlUntil || n6 >= 0) continue;
                n6 = n7;
                continue;
            }
            if (TierCupKkrCombat.utility(n8)) {
                if (l2 < utilityUntil || n5 >= 0) continue;
                n5 = n7;
                continue;
            }
            return n7;
        }
        return n6 >= 0 ? n6 : (n5 >= 0 ? n5 : n4);
    }

    private static boolean allow(c_0 c_02, int n2, long l2) {
        if (n2 == 19) {
            return shieldUntil <= l2 && !TierCupKkrCombat.getBool(c_02, "ad", false);
        }
        if (n2 == 12) {
            return egg == null;
        }
        if (n2 == 13) {
            return apeChannelUntil <= 0L && apeUntil <= 0L;
        }
        if (n2 == 7) {
            return TierCupKkrCombat.hp(c_02) * 100L <= Math.max(1L, TierCupKkrCombat.maxHp(c_02)) * 50L;
        }
        if (n2 == 8) {
            return regenUntil <= l2;
        }
        return true;
    }

    private static void special(c_0 c_02, c_0 c_03, int n2, int n3, long l2) throws Exception {
        switch (n2) {
            case 6: {
                TierCupKkrCombat.setBool(c_03, "ai", true);
                TierCupKkrCombat.setBool(c_03, "v", true);
                TierCupKkrCombat.setInt(c_03, "ad", n3 + 2);
                TierCupKkrCombat.setInt(c_03, "ac", n3 + 2);
                TierCupKkrCombat.setLong(c_03, "o", l2);
                TierCupKkrCombat.setBool(c_03, "I", true);
                TierCupKkrCombat.setControl(c_03, 6, l2 + (long)(n3 + 2) * 1000L);
                break;
            }
            case 22: {
                TierCupKkrCombat.setBool(c_03, "ak", true);
                try {
                    l_0.b(new D(41, TierCupKkrCombat.x(c_03), TierCupKkrCombat.y(c_03), 3, 1, -1));
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                TierCupKkrCombat.setControl(c_03, 22, l2 + (long)(n3 + 4) * 1000L);
                break;
            }
            case 23: {
                TierCupKkrCombat.setInt(c_03, "bi", 32);
                TierCupKkrCombat.invokeB(c_02, c_03);
                TierCupKkrCombat.setControl(c_03, 23, l2 + (long)n3 * 5000L);
                break;
            }
            case 7: {
                TierCupKkrCombat.heal(c_02, (n3 + 9) * 5);
                break;
            }
            case 8: {
                regenLevel = Math.max(1, Math.min(7, n3));
                nextRegen = l2 + 1000L;
                regenUntil = l2 + 10000L;
                TierCupKkrCombat.setBool(c_02, "w", true);
                break;
            }
            case 12: {
                TierCupKkrCombat.spawnEgg(c_02, n3, l2);
                break;
            }
            case 13: {
                oldHead = TierCupKkrCombat.getInt(c_02, "D", 0);
                oldBody = TierCupKkrCombat.getInt(c_02, "E", 0);
                oldLeg = TierCupKkrCombat.getInt(c_02, "F", 0);
                apeLevel = n3;
                TierCupKkrCombat.setBool(c_02, "aa", true);
                apeChannelUntil = l2 + 2000L;
                break;
            }
            case 19: {
                try {
                    c_02.ac();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                TierCupKkrCombat.setBool(c_02, "ad", true);
                shieldUntil = l2 + (long)(n3 + 2) * 5000L;
                break;
            }
            case 21: {
                TierCupKkrCombat.setBool(c_02, "ah", true);
            }
        }
    }

    private static boolean handled(int n2) {
        return n2 == 6 || n2 == 7 || n2 == 8 || n2 == 12 || n2 == 13 || n2 == 19 || n2 == 22 || n2 == 23;
    }

    private static boolean self(int n2) {
        return n2 == 7 || n2 == 8 || n2 == 12 || n2 == 13 || n2 == 19 || n2 == 21;
    }

    private static boolean control(int n2) {
        return n2 == 6 || n2 == 22 || n2 == 23;
    }

    private static boolean utility(int n2) {
        return n2 == 9 || n2 == 12 || n2 == 13 || n2 == 17 || n2 == 20 || n2 == 19 || n2 == 21;
    }

    private static void spawnEgg(c_0 c_02, int n2, long l2) throws Exception {
        if (egg != null) {
            return;
        }
        n2 = Math.max(1, Math.min(7, n2));
        long l3 = Math.max(1L, TierCupKkrCombat.maxHp(c_02) * (long)EGGHP[n2 - 1] / 100L);
        egg = new m(TierCupKkrCombat.getInt(c_02, "y", 0), false, false, false, false, false, EGGSPR[n2 - 1], 1, l3, 0, l3, (short)TierCupKkrCombat.x(c_02), (short)TierCupKkrCombat.y(c_02), 4, 0);
        TierCupKkrCombat.egg.aJ = true;
        if (am.var_a_O_X != null) {
            am.var_a_O_X.b(egg);
        }
        eggUntil = l2 + (long)(n2 + 5) * 20000L;
        try {
            l_0.b(new D(18, TierCupKkrCombat.egg.cp, TierCupKkrCombat.egg.cq, 2, 10, -1));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setControl(c_0 c_02, int n2, long l2) {
        if (controlTarget != null && controlTarget != c_02) {
            TierCupKkrCombat.expireControl();
        }
        controlTarget = c_02;
        controlKind = n2;
        controlExpire = l2;
    }

    private static void expireControl() {
        if (controlTarget == null) {
            return;
        }
        try {
            if (controlKind == 6) {
                TierCupKkrCombat.setBool(controlTarget, "ai", false);
                TierCupKkrCombat.setBool(controlTarget, "v", false);
                TierCupKkrCombat.setBool(controlTarget, "I", false);
                TierCupKkrCombat.setInt(controlTarget, "ac", 0);
                TierCupKkrCombat.setInt(controlTarget, "ad", 0);
            } else if (controlKind == 22) {
                TierCupKkrCombat.setBool(controlTarget, "ak", false);
            } else if (controlKind == 23) {
                try {
                    controlTarget.ab();
                }
                catch (Throwable throwable) {
                    TierCupKkrCombat.setInt(controlTarget, "bi", 0);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        controlTarget = null;
        controlKind = 0;
        controlExpire = 0L;
    }

    private static void cleanupEgg() {
        if (egg == null) {
            return;
        }
        try {
            if (am.var_a_O_X != null) {
                am.var_a_O_X.removeElement(egg);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        egg = null;
        eggUntil = 0L;
    }

    private static void restoreApe() {
        if (bot != null && (apeUntil > 0L || apeChannelUntil > 0L)) {
            TierCupKkrCombat.setInt(bot, "D", oldHead);
            TierCupKkrCombat.setInt(bot, "E", oldBody);
            TierCupKkrCombat.setInt(bot, "F", oldLeg);
            TierCupKkrCombat.setBool(bot, "aa", false);
        }
        apeChannelUntil = 0L;
        apeUntil = 0L;
        apeLevel = 0;
    }

    private static void heal(c_0 c_02, int n2) {
        long l2 = Math.max(1L, TierCupKkrCombat.maxHp(c_02));
        TierCupKkrCombat.setLong(c_02, "c", Math.min(l2, TierCupKkrCombat.hp(c_02) + l2 * (long)n2 / 100L));
    }

    private static void invokeB(c_0 c_02, c_0 c_03) throws Exception {
        for (Method method : c_0.class.getDeclaredMethods()) {
            Class<?>[] classArray = method.getParameterTypes();
            if (!method.getName().equals("b") || classArray.length != 1 || classArray[0] != c_0.class || method.getReturnType() != Void.TYPE) continue;
            method.setAccessible(true);
            method.invoke(c_02, c_03);
            return;
        }
    }

    private static int effRange(int n2, int[] nArray) throws Exception {
        if (TierCupKkrCombat.self(n2)) {
            return 0;
        }
        if (nArray.length > 3 && nArray[3] > 0) {
            return nArray[3];
        }
        Object object = range.invoke(null, n2);
        return object instanceof Integer ? Math.max(60, (Integer)object) : 160;
    }

    private static void approach(c_0 c_02, c_0 c_03, int n2) throws Exception {
        int n3;
        int n4 = TierCupKkrCombat.x(c_02);
        int n5 = n3 + (n4 <= (n3 = TierCupKkrCombat.x(c_03)) ? -1 : 1) * Math.max(28, n2);
        if (Math.abs(n5 - n4) >= 18) {
            move.invoke(null, c_02, n5, TierCupKkrCombat.y(c_03));
        }
    }

    private static void initNative() throws Exception {
        Class<?> clazz = Class.forName("a.a.d");
        for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray = method.getParameterTypes();
            if (Modifier.isStatic(method.getModifiers()) && method.getName().equals("a") && classArray.length == 3 && classArray[0] == c_0.class && classArray[1] == Integer.TYPE && classArray[2] == Integer.TYPE && method.getReturnType() == Void.TYPE) {
                move = method;
            }
            if (Modifier.isStatic(method.getModifiers()) && method.getName().equals("b") && classArray.length == 4 && classArray[0] == c_0.class && classArray[1] == dc && classArray[2] == c_0.class && classArray[3] == int[].class && method.getReturnType() == Void.TYPE) {
                attack = method;
            }
            if (!Modifier.isStatic(method.getModifiers()) || !method.getName().equals("r") || classArray.length != 1 || classArray[0] != Integer.TYPE || method.getReturnType() != Integer.TYPE) continue;
            range = method;
        }
        move.setAccessible(true);
        attack.setAccessible(true);
        range.setAccessible(true);
    }

    private static int[][] skills(int n2) {
        if (n2 == 1) {
            return new int[][]{{2, 7, 1000, 150}, {3, 7, 2000, 180}, {7, 7, 30000, 0}, {11, 7, 5000, 210}, {12, 7, 30000, 0}, {19, 7, 30000, 0}, {17, 7, 5000, 190}, {26, 9, 30000, 0}};
        }
        if (n2 == 2) {
            return new int[][]{{4, 7, 1000, 150}, {5, 7, 2000, 185}, {8, 7, 30000, 0}, {13, 7, 30000, 0}, {23, 7, 30000, 0}, {19, 7, 30000, 0}, {21, 7, 10000, 0}, {25, 9, 5000, 200}};
        }
        return new int[][]{{0, 7, 1000, 150}, {1, 7, 2000, 180}, {6, 7, 30000, 0}, {20, 7, 30000, 120}, {22, 7, 30000, 0}, {19, 7, 30000, 0}, {9, 7, 10000, 175}, {10, 7, 30000, 240}};
    }

    private static Meta meta(int n2, int n3, int n4) {
        try {
            Class<?> clazz = Class.forName("a.am");
            for (Field field : clazz.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers()) || !field.getType().isArray() || !field.getType().getComponentType().getName().equals("a.bH")) continue;
                field.setAccessible(true);
                Object object = field.get(null);
                block3: for (int i = 0; i < Array.getLength(object); ++i) {
                    Object object2;
                    Object object3 = Array.get(object, i);
                    if (object3 == null || (object2 = TierCupKkrCombat.getObj(object3, "a")) == null || !object2.getClass().isArray()) continue;
                    for (int j = 0; j < Array.getLength(object2); ++j) {
                        Object object4 = Array.get(object2, j);
                        if (object4 == null || (TierCupKkrCombat.getByte(object4, "K", -1) & 0xFF) != (n2 & 0xFF)) continue;
                        int n5 = TierCupKkrCombat.getInt(object4, "gE", 0);
                        Object object5 = TierCupKkrCombat.getObj(object4, "b");
                        if (object5 == null || Array.getLength(object5) == 0) continue block3;
                        Object object6 = Array.get(object5, Math.max(0, Math.min(Array.getLength(object5) - 1, n3 - 1)));
                        long l2 = Math.max(0, TierCupKkrCombat.getInt(object6, "ok", 0));
                        long l3 = Math.max(400, TierCupKkrCombat.getInt(object6, "oh", n4));
                        long l4 = n5 == 1 ? Math.max(1L, TierCupKkrCombat.maxKi(bot)) * l2 / 100L : l2;
                        return new Meta(n5, l4, l3);
                    }
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return new Meta(0, Math.max(1L, TierCupKkrCombat.maxKi(bot) / 50L), Math.max(400, n4));
    }

    private static boolean afford(c_0 c_02, Meta meta) {
        return meta.mode == 2 ? TierCupKkrCombat.ki(c_02) > 0L : TierCupKkrCombat.ki(c_02) >= meta.cost;
    }

    private static boolean pay(c_0 c_02, Meta meta) {
        long l2;
        long l3 = TierCupKkrCombat.ki(c_02);
        long l4 = Math.max(1L, TierCupKkrCombat.maxKi(c_02));
        if (meta.mode == 2) {
            if (l3 <= 0L) {
                return false;
            }
            l2 = 0L;
        } else {
            if (l3 < meta.cost) {
                return false;
            }
            l2 = l3 - meta.cost;
        }
        TierCupKkrCombat.setLong(c_02, "b", l2);
        TierCupKkrCombat.syncPct(c_02, l2, l4);
        return true;
    }

    private static void syncPct(c_0 c_02, long l2, long l3) {
        TierCupKkrCombat.setInt(c_02, "bl", (int)Math.max(0L, Math.min(100L, l2 * 100L / l3)));
    }

    private static int beanLevel(long l2) {
        for (int i = 1; i <= 10; ++i) {
            if ((long)BEAN[i] < l2) continue;
            return i;
        }
        return 10;
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && TierCupKkrCombat.getInt(c_02, "w", 0) != 5;
    }

    private static long hp(c_0 c_02) {
        return TierCupKkrCombat.getLong(c_02, "c", 0L);
    }

    private static long maxHp(c_0 c_02) {
        return TierCupKkrCombat.getLong(c_02, "d", 1L);
    }

    private static long ki(c_0 c_02) {
        return TierCupKkrCombat.getLong(c_02, "b", 0L);
    }

    private static long maxKi(c_0 c_02) {
        return TierCupKkrCombat.getLong(c_02, "e", 1L);
    }

    private static long atk(c_0 c_02) {
        return TierCupKkrCombat.getLong(c_02, "f", 1L);
    }

    private static int x(c_0 c_02) {
        return TierCupKkrCombat.getInt(c_02, "p", 0);
    }

    private static int y(c_0 c_02) {
        return TierCupKkrCombat.getInt(c_02, "q", 0);
    }

    private static int clamp(long l2) {
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (l2 < Integer.MIN_VALUE ? Integer.MIN_VALUE : (int)l2);
    }

    private static Field f(Object object, String string) throws Exception {
        Field field = object.getClass().getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static Object getObj(Object object, String string) {
        try {
            return TierCupKkrCombat.f(object, string).get(object);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static int getByte(Object object, String string, int n2) {
        try {
            return TierCupKkrCombat.f(object, string).getByte(object);
        }
        catch (Throwable throwable) {
            return n2;
        }
    }

    private static int getInt(Object object, String string, int n2) {
        try {
            Field field = TierCupKkrCombat.f(object, string);
            return field.getType() == Integer.TYPE ? field.getInt(object) : (field.getType() == Byte.TYPE ? (int)field.getByte(object) : (int)field.getShort(object));
        }
        catch (Throwable throwable) {
            return n2;
        }
    }

    private static long getLong(Object object, String string, long l2) {
        try {
            Field field = TierCupKkrCombat.f(object, string);
            return field.getType() == Long.TYPE ? field.getLong(object) : (long)field.getInt(object);
        }
        catch (Throwable throwable) {
            return l2;
        }
    }

    private static boolean getBool(Object object, String string, boolean bl2) {
        try {
            return TierCupKkrCombat.f(object, string).getBoolean(object);
        }
        catch (Throwable throwable) {
            return bl2;
        }
    }

    private static void setLong(Object object, String string, long l2) {
        try {
            Field field = TierCupKkrCombat.f(object, string);
            if (field.getType() == Long.TYPE) {
                field.setLong(object, l2);
            } else {
                field.setInt(object, TierCupKkrCombat.clamp(l2));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setInt(Object object, String string, int n2) {
        try {
            Field field = TierCupKkrCombat.f(object, string);
            if (field.getType() == Integer.TYPE) {
                field.setInt(object, n2);
            } else if (field.getType() == Byte.TYPE) {
                field.setByte(object, (byte)n2);
            } else {
                field.setShort(object, (short)n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setBool(Object object, String string, boolean bl2) {
        try {
            TierCupKkrCombat.f(object, string).setBoolean(object, bl2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setByte(Object object, String string, int n2) throws Exception {
        TierCupKkrCombat.f(object, string).setByte(object, (byte)n2);
    }

    private static void setObj(Object object, String string, Object object2) throws Exception {
        TierCupKkrCombat.f(object, string).set(object, object2);
    }

    static {
        lastSlot = -1;
        BEAN = new int[]{0, 100, 500, 2000, 4000, 8000, 16000, 32000, 64000, 128000, 256000};
        APE = new int[]{192, 195, 196, 199, 197, 200, 198};
        EGGSPR = new int[]{8, 11, 32, 25, 43, 49, 50};
        EGGHP = new int[]{30, 40, 50, 60, 70, 80, 90};
    }

    private static final class Meta {
        int mode;
        long cost;
        long cd;

        Meta(int n2, long l2, long l3) {
            this.mode = n2;
            this.cost = l2;
            this.cd = l3;
        }
    }
}

