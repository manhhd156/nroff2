/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import java.lang.reflect.Field;
import patch.BillVegetaUltraEgoBoss;
import patch.DH23Access;
import patch.EgoAirDive;
import patch.EgoAirMedium;
import patch.EgoCombatSelector;
import patch.EgoControlPause;
import patch.EgoFlight;
import patch.EgoHeavyCombat;
import patch.EgoIntro;
import patch.EgoLightCombat;
import patch.EgoMediumCombat;
import patch.EgoStoneCombat;
import patch.OfflineZone;

public final class EgoChaseMotion {
    public static final int IDLE = 0;
    public static final int DASH_START = 1;
    public static final int DASH = 2;
    public static final int WALK = 3;
    private static final int BOSS_ID = -30402;
    private static final int MAP = 212;
    private static final int STOP_DISTANCE = 18;
    private static final int RESTART_DISTANCE = 24;
    private static final int PLAYER_ESCAPE_DISTANCE = 12;
    private static final long ESCAPE_CONFIRM_MS = 120L;
    private static final int DASH_DISTANCE = 112;
    private static final int MAX_VERTICAL_DIFFERENCE = 65;
    private static final int DASH_START_MS = 234;
    private static final int WALK_SPEED = 310;
    private static final int DASH_SPEED = 310;
    private static Field bossActor;
    private static c_0 armed;
    private static int phase;
    private static int direction;
    private static long phaseStart;
    private static long lastTick;
    private static long travelCarry;
    private static boolean hasControlledPosition;
    private static int controlledX;
    private static int controlledY;
    private static long observedHp;
    private static long lastHitAt;
    private static final int HIT_RECOVERY_MS = 220;
    private static boolean closeHold;
    private static int closePlayerX;
    private static long escapeSince;

    private EgoChaseMotion() {
    }

    private static boolean inArena() {
        try {
            return ba.pU == 212 && OfflineZone.current() == 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static c_0 liveActor() {
        try {
            if (bossActor == null) {
                bossActor = BillVegetaUltraEgoBoss.class.getDeclaredField("actor");
                bossActor.setAccessible(true);
            }
            return (c_0)bossActor.get(null);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void clear() {
        EgoCombatSelector.reset();
        EgoHeavyCombat.reset();
        EgoAirDive.reset();
        EgoAirMedium.reset();
        armed = null;
        phase = 0;
        travelCarry = 0L;
        lastTick = 0L;
        phaseStart = 0L;
        hasControlledPosition = false;
        controlledY = 0;
        controlledX = 0;
        observedHp = 0L;
        lastHitAt = 0L;
        closeHold = false;
        closePlayerX = 0;
        escapeSince = 0L;
        EgoFlight.reset();
        EgoLightCombat.reset();
        EgoMediumCombat.reset();
        EgoControlPause.clear();
    }

    public static synchronized void arm(c_0 c_02) {
        if (c_02 == null || !EgoChaseMotion.inArena()) {
            return;
        }
        try {
            if (DH23Access.z(c_02) != -30402 || DH23Access.hp(c_02) <= 0L) {
                return;
            }
            if (EgoIntro.playing()) {
                return;
            }
            if (armed == c_02) {
                return;
            }
            armed = c_02;
            phase = 0;
            phaseStart = lastTick = System.currentTimeMillis();
            travelCarry = 0L;
            hasControlledPosition = true;
            controlledX = DH23Access.x(c_02);
            controlledY = DH23Access.ypos(c_02);
            observedHp = DH23Access.hp(c_02);
            lastHitAt = 0L;
            closeHold = false;
            closePlayerX = 0;
            escapeSince = 0L;
            EgoFlight.reset();
            EgoLightCombat.reset();
            EgoCombatSelector.reset();
            EgoMediumCombat.reset();
            c_0 c_03 = DH23Access.player();
            if (c_03 != null) {
                direction = DH23Access.x(c_03) < DH23Access.x(c_02) ? -1 : 1;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void stabilize(c_0 c_02) {
        if (c_02 == null || c_02 != armed || !hasControlledPosition) {
            return;
        }
        if (!EgoChaseMotion.inArena() || EgoIntro.playing()) {
            return;
        }
        try {
            if (DH23Access.x(c_02) != controlledX || DH23Access.ypos(c_02) != controlledY) {
                EgoFlight.put(c_02, controlledX, controlledY);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void rememberPosition(c_0 c_02) {
        if (c_02 == null || c_02 != armed) {
            return;
        }
        controlledX = DH23Access.x(c_02);
        controlledY = DH23Access.ypos(c_02);
        hasControlledPosition = true;
    }

    public static synchronized int phase(c_0 c_02) {
        return c_02 != null && c_02 == armed ? phase : 0;
    }

    public static synchronized int direction(c_0 c_02) {
        return direction < 0 ? -1 : 1;
    }

    public static synchronized long phaseElapsed(c_0 c_02) {
        return c_02 == armed ? Math.max(0L, System.currentTimeMillis() - phaseStart) : 0L;
    }

    private static void switchPhase(int n2, long l2) {
        if (phase != n2) {
            phase = n2;
            phaseStart = l2;
            travelCarry = 0L;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static synchronized void cc$afterTick() {
        EgoStoneCombat.worldTick();
        if (!EgoChaseMotion.inArena()) {
            EgoChaseMotion.clear();
            return;
        }
        c_0 c_02 = EgoChaseMotion.liveActor();
        if (c_02 == null || c_02 != armed) {
            if (c_02 == null || c_02 != armed) {
                EgoChaseMotion.clear();
            }
            return;
        }
        try {
            int n2;
            int n3;
            if (DH23Access.z(c_02) != -30402 || DH23Access.hp(c_02) <= 0L) {
                EgoChaseMotion.clear();
                return;
            }
            EgoChaseMotion.stabilize(c_02);
            long l2 = DH23Access.hp(c_02);
            long l3 = System.currentTimeMillis();
            if (observedHp > l2 && l2 > 0L) {
                lastHitAt = l3;
            }
            observedHp = l2;
            if (EgoIntro.playing()) {
                EgoFlight.reset();
                long l4 = System.currentTimeMillis();
                EgoChaseMotion.switchPhase(0, l4);
                lastTick = l4;
                return;
            }
            long l5 = System.currentTimeMillis();
            long l6 = l5 - lastTick;
            lastTick = l5;
            if (l6 <= 0L || l6 > 100L) {
                l6 = 50L;
            }
            c_0 c_03 = DH23Access.player();
            if (EgoHeavyCombat.active(c_02) && EgoHeavyCombat.tick(c_02, c_03, l5)) {
                EgoChaseMotion.switchPhase(0, l5);
                EgoChaseMotion.rememberPosition(c_02);
                return;
            }
            if (EgoMediumCombat.active(c_02) && EgoMediumCombat.tick(c_02, c_03, l5)) {
                EgoChaseMotion.switchPhase(0, l5);
                return;
            }
            if (EgoLightCombat.active(c_02) && EgoLightCombat.tick(c_02, c_03, l5) & EgoLightCombat.active(c_02)) {
                EgoChaseMotion.switchPhase(0, l5);
                return;
            }
            if (EgoFlight.tick(c_02, c_03, l5, l6)) {
                if (EgoFlight.modeForTest() == 4) {
                    EgoCombatSelector.begin(c_02, c_03, l5, true);
                }
                EgoChaseMotion.switchPhase(0, l5);
                return;
            }
            if (c_03 == null || DH23Access.hp(c_03) <= 0L) {
                EgoChaseMotion.switchPhase(0, l5);
                return;
            }
            int n4 = DH23Access.x(c_02);
            int n5 = DH23Access.ypos(c_02);
            int n6 = DH23Access.x(c_03);
            int n7 = DH23Access.ypos(c_03);
            int n8 = n6 - n4;
            int n9 = Math.abs(n8);
            if (phase == 0 && n9 <= 30 && Math.abs(n7 - n5) <= 36) {
                EgoCombatSelector.begin(c_02, c_03, l5, false);
                if (EgoLightCombat.active(c_02)) {
                    EgoChaseMotion.switchPhase(0, l5);
                    return;
                }
            }
            if (n9 <= 18 && Math.abs(n7 - n5) <= 65) {
                if (!closeHold) {
                    closeHold = true;
                    closePlayerX = n6;
                }
                escapeSince = 0L;
                EgoChaseMotion.switchPhase(0, l5);
                return;
            }
            if (Math.abs(n7 - n5) > 65) {
                EgoChaseMotion.switchPhase(0, l5);
                return;
            }
            if (phase == 0) {
                if (n9 > 60) {
                    closeHold = false;
                    escapeSince = 0L;
                }
                if (closeHold) {
                    if (n9 < 24 || Math.abs(n6 - closePlayerX) < 12) {
                        escapeSince = 0L;
                        return;
                    }
                    if (escapeSince == 0L) {
                        escapeSince = l5;
                        return;
                    }
                    if (l5 - escapeSince < 120L) {
                        return;
                    }
                }
                if (lastHitAt != 0L && l5 - lastHitAt < 220L) {
                    return;
                }
                closeHold = false;
                escapeSince = 0L;
                if (n8 != 0) {
                    direction = n8 > 0 ? 1 : -1;
                }
                EgoChaseMotion.switchPhase(1, l5);
            } else if (n8 != 0) {
                int n10 = direction = n8 > 0 ? 1 : -1;
            }
            if (phase == 1) {
                if (l5 - phaseStart < 234L) {
                    return;
                }
                EgoChaseMotion.switchPhase(2, l5);
            }
            int n11 = phase == 2 ? 310 : 310;
            int n12 = (int)((travelCarry += l6 * (long)n11) / 1000L);
            travelCarry %= 1000L;
            if (n12 <= 0) {
                return;
            }
            if (n12 > 32) {
                n12 = 32;
            }
            if (n12 > (n3 = n9 - 18)) {
                n12 = n3;
            }
            int n13 = n4 + direction * n12;
            int n14 = n2 = ba.pM > 0 ? ba.pM : 1920;
            if (n13 < 30) {
                n13 = 30;
            }
            if (n13 > n2 - 30) {
                n13 = n2 - 30;
            }
            if (n13 != n4 && EgoChaseMotion.blocked(n13, n5)) {
                if (!EgoFlight.tryObstacle(c_02, c_03, l5)) {
                    EgoChaseMotion.switchPhase(0, l5);
                }
                return;
            }
            EgoFlight.put(c_02, n13, n5);
        }
        catch (Throwable throwable) {
        }
        finally {
            EgoChaseMotion.rememberPosition(c_02);
        }
    }

    private static boolean blocked(int n2, int n3) {
        try {
            return ba.c(n2, n3 - 16, 2) || ba.c(n2, n3 - 35, 2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static {
        direction = 1;
    }

    public static synchronized void afterTick() {
        c_0 c_02 = EgoChaseMotion.liveActor();
        EgoControlPause.bind(c_02);
        if (EgoControlPause.intercept(c_02)) {
            EgoChaseMotion.stabilize(c_02);
            return;
        }
        EgoChaseMotion.cc$afterTick();
    }
}

