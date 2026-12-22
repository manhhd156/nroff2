/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Method;
import patch.BeastControlPause;
import patch.BeastFlight;
import patch.BeastGroundHeavy;
import patch.BeastGroundRecovery;
import patch.BeastHeavyMotion;
import patch.BeastHitKillCharge;
import patch.BeastKiCharge;
import patch.BeastKnockback;
import patch.BeastLight;
import patch.BeastReaction;
import patch.BeastSkillOneCombat;
import patch.BeastSkillSevenCombat;
import patch.BeastSpecialCombat;
import patch.BeastUltimateHitKill;
import patch.BeastUltimateSpecialBeamCannon;

public final class BeastChase {
    public static final int IDLE = 0;
    public static final int START = 1;
    public static final int DASH = 2;
    private static final int SPEED = 310;
    private static final int CLOSE = 18;
    private static final int RESUME = 24;
    private static final int DASH_DISTANCE = 112;
    private static final long START_MS = 234L;
    private static Object current;
    private static int state;
    private static int facing;
    private static long stateAt;
    private static long movedAt;

    private BeastChase() {
    }

    private static int read(Object object, String string) {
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

    private static void write(Object object, String string, int n2) {
        if (object == null) {
            return;
        }
        try {
            object.getClass().getField(string).setInt(object, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Object player() {
        try {
            Class<?> clazz = Class.forName("patch.DH23Access");
            Method method = clazz.getMethod("player", new Class[0]);
            return method.invoke(null, new Object[0]);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void toState(int n2, long l2) {
        if (state != n2) {
            state = n2;
            stateAt = l2;
        }
    }

    public static synchronized void reset() {
        BeastControlPause.clear();
        current = null;
        state = 0;
        facing = 1;
        stateAt = 0L;
        movedAt = 0L;
        BeastFlight.reset();
        BeastUltimateHitKill.reset();
        BeastUltimateSpecialBeamCannon.reset();
    }

    public static synchronized void tick(Object object) {
        int n2;
        BeastControlPause.bind(object);
        if (BeastControlPause.blocked(object)) {
            return;
        }
        if (BeastUltimateSpecialBeamCannon.activeFor(object)) {
            return;
        }
        if (BeastUltimateHitKill.activeFor(object)) {
            return;
        }
        if (BeastSpecialCombat.activeFor(object)) {
            return;
        }
        if (BeastSkillSevenCombat.activeFor(object)) {
            BeastKnockback.tick();
            return;
        }
        if (object == null || BeastChase.read(object, "z") != -30118) {
            return;
        }
        BeastKnockback.tick();
        if (BeastReaction.activeFor(object)) {
            return;
        }
        BeastHeavyMotion.tick();
        if (BeastLight.activeMoveForTest() >= 0 || BeastKiCharge.activeFor(object) || BeastHitKillCharge.activeFor(object) && !BeastHitKillCharge.activeAir(object) || BeastSkillOneCombat.activeOrMedium(object) || BeastGroundHeavy.activeFor(object)) {
            return;
        }
        if (BeastGroundRecovery.beforeChase(object)) {
            current = null;
            state = 0;
            return;
        }
        if (BeastFlight.tick(object)) {
            current = null;
            state = 0;
            return;
        }
        Object object2 = BeastChase.player();
        if (object2 == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (current != object) {
            current = object;
            state = 0;
            stateAt = l2;
            movedAt = l2;
        }
        long l3 = l2 - movedAt;
        movedAt = l2;
        if (l3 < 0L) {
            l3 = 0L;
        }
        if (l3 > 100L) {
            l3 = 100L;
        }
        int n3 = BeastChase.read(object, "p");
        int n4 = BeastChase.read(object2, "p") - n3;
        int n5 = Math.abs(n4);
        if (n5 > 0) {
            int n6 = facing = n4 < 0 ? -1 : 1;
        }
        if (state == 0 && n5 >= 24) {
            BeastChase.toState(n5 >= 112 ? 1 : 2, l2);
        }
        if (state == 1 && l2 - stateAt >= 234L) {
            BeastChase.toState(2, l2);
        }
        if (state != 0) {
            if (n5 <= 18) {
                BeastChase.toState(0, l2);
            } else {
                if (BeastFlight.tryObstacle(object, object2)) {
                    current = null;
                    state = 0;
                    return;
                }
                n2 = (int)Math.max(1L, 310L * l3 / 1000L);
                n2 = Math.min(n2, n5 - 18);
                n3 += facing * n2;
            }
        }
        BeastChase.write(object, "p", n3);
        BeastChase.write(object, "g", n3);
        n2 = BeastChase.read(object, "q");
        BeastChase.write(object, "q", n2);
        BeastChase.write(object, "h", n2);
    }

    public static synchronized int phase(Object object) {
        return object == current ? state : 0;
    }

    public static synchronized long phaseElapsed(Object object) {
        return object == current && state != 0 ? Math.max(0L, System.currentTimeMillis() - stateAt) : 0L;
    }

    public static synchronized int direction(Object object) {
        return object == current ? facing : 1;
    }

    static {
        facing = 1;
    }
}

