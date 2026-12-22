/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.c_0;
import java.util.IdentityHashMap;
import patch.DH23Access;
import patch.DH23NativeBridge;
import patch.KKR23Exact;
import patch.KKRDH23;

public final class DH23BossCombat {
    private static final IdentityHashMap<c_0, State> STATE = new IdentityHashMap();
    private static final long DECISION_MS = 320L;

    private DH23BossCombat() {
    }

    public static boolean owns(c_0 c_02) {
        try {
            return c_02 != null && KKRDH23.isRuntimeActive() && KKR23Exact.isTournamentBossId(DH23Access.z(c_02));
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized void tick(c_0 c_02, long l2) {
        if (!KKRDH23.isRuntimeActive() || KKRDH23.isPreparingState()) {
            if (!KKRDH23.isRuntimeActive()) {
                STATE.clear();
            }
            return;
        }
        c_0 c_03 = DH23BossCombat.resolveTarget(c_02);
        if (!DH23BossCombat.alive(c_03)) {
            return;
        }
        try {
            O o = am.U;
            if (o == null) {
                return;
            }
            for (int i = 0; i < o.size(); ++i) {
                c_0 c_04;
                Object e2 = o.elementAt(i);
                if (!(e2 instanceof c_0) || !DH23BossCombat.alive(c_04 = (c_0)e2) || DH23Access.hp(c_04) <= 0L || !DH23BossCombat.owns(c_04)) continue;
                DH23BossCombat.act(c_04, c_03, l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static c_0 resolveTarget(c_0 c_02) {
        try {
            c_0 c_03 = DH23Access.player();
            if (DH23BossCombat.alive(c_03)) {
                return c_03;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return DH23BossCombat.alive(c_02) ? c_02 : null;
    }

    private static void act(c_0 c_02, c_0 c_03, long l2) {
        try {
            int n2;
            State state = STATE.get(c_02);
            if (state == null) {
                state = new State();
                STATE.put(c_02, state);
            }
            if (state.lastDecision != 0L && l2 - state.lastDecision < 320L) {
                return;
            }
            state.lastDecision = l2;
            int n3 = DH23NativeBridge.actorClass(c_02);
            if (n3 < 0) {
                return;
            }
            int[][] nArray = DH23NativeBridge.skills(n3);
            long[] lArray = DH23NativeBridge.cooldowns(n3);
            if (nArray == null || lArray == null || nArray.length == 0) {
                return;
            }
            int n4 = DH23Access.x(c_03) - DH23Access.x(c_02);
            long l3 = (long)n4 * (long)n4 + (long)(n2 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02)) * (long)n2;
            int n5 = DH23BossCombat.chooseReady(nArray, lArray, l2, l3, state.lastSkill);
            if (n5 < 0) {
                int n6 = DH23BossCombat.chooseAnyReady(nArray, lArray, l2, state.lastSkill);
                if (n6 >= 0) {
                    DH23NativeBridge.move(c_02, DH23Access.x(c_03), DH23Access.ypos(c_03));
                }
                return;
            }
            int[] nArray2 = nArray[n5];
            if (nArray2 == null || nArray2.length < 3) {
                return;
            }
            lArray[n5] = l2;
            state.lastSkill = nArray2[0];
            DH23NativeBridge.attack(c_02, n3, c_03, nArray2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int chooseReady(int[][] nArray, long[] lArray, long l2, long l3, int n2) {
        int n3 = -1;
        long l4 = Long.MIN_VALUE;
        int n4 = Math.min(nArray.length, lArray.length);
        for (int i = 0; i < n4; ++i) {
            int n5;
            long l5;
            int[] nArray2 = nArray[i];
            if (nArray2 == null || nArray2.length < 3 || l2 < lArray[i] + DH23BossCombat.effectiveCooldown(nArray2[2]) || l3 > (l5 = (long)(n5 = DH23BossCombat.range(nArray2[0])) * (long)n5)) continue;
            long l6 = 1000000L - Math.abs(l5 - l3);
            if (nArray2[0] != n2) {
                l6 += 500000L;
            }
            if ((l6 += Math.max(0L, 60000L - DH23BossCombat.effectiveCooldown(nArray2[2]))) <= l4) continue;
            l4 = l6;
            n3 = i;
        }
        return n3;
    }

    private static int chooseAnyReady(int[][] nArray, long[] lArray, long l2, int n2) {
        int n3 = -1;
        int n4 = Math.min(nArray.length, lArray.length);
        for (int i = 0; i < n4; ++i) {
            int[] nArray2 = nArray[i];
            if (nArray2 == null || nArray2.length < 3 || l2 < lArray[i] + DH23BossCombat.effectiveCooldown(nArray2[2])) continue;
            if (nArray2[0] != n2) {
                return i;
            }
            n3 = i;
        }
        return n3;
    }

    private static long effectiveCooldown(int n2) {
        return Math.max(320L, Math.max(0L, (long)n2) * 85L / 100L);
    }

    private static int range(int n2) {
        try {
            return Math.max(60, DH23NativeBridge.range(n2));
        }
        catch (Throwable throwable) {
            return 160;
        }
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02);
    }

    private static final class State {
        long lastDecision;
        int lastSkill = -1;

        private State() {
        }
    }
}

