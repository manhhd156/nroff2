/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ba;
import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.EgoChaseMotion;
import patch.EgoCombatSelector;
import patch.EgoFlight;
import patch.EgoIntro;
import patch.EgoIntroDamageMux;

public final class EgoMediumCombat {
    public static final int AGACHADO = 0;
    public static final int FRENTE = 1;
    public static final int FRENTE_FINAL = 2;
    public static final int MEDIUM = 3;
    private static final String[] NAMES = new String[]{"Attack_Medium_Agachado", "Attack_Medium_Frente", "Attack_Medium_Frente_Final", "Attack_Medium"};
    private static final int[] COUNT = new int[]{11, 9, 5, 7};
    private static final int[][] PX = new int[][]{{16, 17, 14, 13, 12, 13, 13, 13, 13, 13, 14}, {11, 13, 14, 14, 18, 18, 18, 18, 16}, {16, 12, 7, 21, 17}, {14, 7, 14, 15, 11, 10, 12}};
    private static final int[][] PY = new int[][]{{43, 42, 47, 52, 47, 39, 39, 36, 36, 36, 43}, {46, 48, 46, 42, 54, 55, 39, 33, 48}, {53, 55, 62, 54, 47}, {44, 42, 43, 42, 42, 47, 47}};
    private static final int[][] FRAME_MS = new int[][]{{59, 59, 59, 118, 59, 59, 59, 59, 59, 59, 59}, {59, 118, 59, 59, 59, 59, 59, 59, 59}, {67, 67, 67, 67, 67}, {59, 118, 118, 118, 59, 59, 59}};
    private static final Image[][] CACHE = new Image[4][];
    private static c_0 boss;
    private static c_0 victim;
    private static int move;
    private static int frame;
    private static int finished;
    private static int face;
    private static long started;
    private static boolean grabbed;
    private static boolean lockHeld;
    private static int playerX;
    private static int playerY;
    private static int egoStartX;
    private static int egoStartY;
    private static int airX;
    private static int airY;
    private static int groundX;
    private static int groundY;

    private EgoMediumCombat() {
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static int clamp(int n2, int n3, int n4) {
        return n2 < n3 ? n3 : (n2 > n4 ? n4 : n2);
    }

    public static synchronized boolean active(c_0 c_02) {
        return c_02 != null && boss == c_02 && move >= 0;
    }

    public static synchronized int moveForTest() {
        return move;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized boolean grabbedForTest() {
        return grabbed;
    }

    public static synchronized void reset() {
        EgoMediumCombat.release(true);
        boss = null;
        victim = null;
        move = -1;
        frame = 0;
        finished = -1;
        started = 0L;
        grabbed = false;
    }

    private static void release(boolean bl2) {
        if (victim != null && lockHeld) {
            try {
                if (bl2 && DH23Access.hp(victim) > 0L) {
                    EgoFlight.put(victim, playerX, playerY);
                }
                victim.blackRoseSpecialStunClear();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        lockHeld = false;
    }

    private static void stage(int n2, long l2) {
        move = n2;
        frame = 0;
        finished = -1;
        started = l2;
    }

    public static synchronized boolean begin(c_0 c_02, c_0 c_03, long l2) {
        if (EgoMediumCombat.active(c_02) || move >= 0 || c_02 == null || c_03 == null || EgoIntro.playing()) {
            return false;
        }
        if (DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L) {
            return false;
        }
        int n2 = DH23Access.x(c_03) - DH23Access.x(c_02);
        if (EgoMediumCombat.abs(n2) > 48 || EgoMediumCombat.abs(DH23Access.ypos(c_03) - DH23Access.ypos(c_02)) > 45) {
            return false;
        }
        boss = c_02;
        victim = c_03;
        face = n2 < 0 ? -1 : (n2 > 0 ? 1 : EgoChaseMotion.direction(c_02));
        egoStartX = DH23Access.x(c_02);
        egoStartY = DH23Access.ypos(c_02);
        groundX = egoStartX;
        groundY = egoStartY;
        playerX = DH23Access.x(c_03);
        playerY = DH23Access.ypos(c_03);
        airX = EgoMediumCombat.clamp(playerX - face * 18, 32, Math.max(32, ba.pM - 32));
        airY = playerY - 120;
        grabbed = false;
        lockHeld = false;
        EgoMediumCombat.stage(0, l2);
        return true;
    }

    private static int duration(int n2) {
        int n3 = 0;
        for (int n4 : FRAME_MS[n2]) {
            n3 += n4;
        }
        return n3;
    }

    private static int elapsedEnd(int n2, int n3) {
        int n4 = 0;
        for (int i = 0; i <= n3; ++i) {
            n4 += FRAME_MS[n2][i];
        }
        return n4;
    }

    private static int posLerp(int n2, int n3, int n4, int n5) {
        if (n5 <= 0) {
            return n3;
        }
        if (n4 < 0) {
            n4 = 0;
        }
        if (n4 > n5) {
            n4 = n5;
        }
        return n2 + (int)((long)(n3 - n2) * (long)n4 / (long)n5);
    }

    private static void placeBoss(int n2, int n3) {
        if (boss != null) {
            EgoFlight.put(boss, n2, n3);
        }
    }

    private static void liftAndStun() {
        if (victim == null || DH23Access.hp(victim) <= 0L) {
            return;
        }
        if (EgoMediumCombat.abs(DH23Access.x(victim) - DH23Access.x(boss)) > 58 || EgoMediumCombat.abs(DH23Access.ypos(victim) - DH23Access.ypos(boss)) > 55) {
            return;
        }
        playerX = DH23Access.x(victim);
        playerY = DH23Access.ypos(victim);
        airY = playerY - 120;
        airX = EgoMediumCombat.clamp(playerX - face * 18, 32, Math.max(32, ba.pM - 32));
        DH23Access.damage(victim, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        if (DH23Access.hp(victim) <= 0L) {
            return;
        }
        grabbed = true;
        lockHeld = true;
        groundX = airX;
        EgoFlight.put(victim, playerX, airY);
        victim.blackRoseSpecialStunPulse();
    }

    private static void damageOnFrame(int n2, int n3) {
        if (n2 == 0 && n3 == 6) {
            EgoMediumCombat.liftAndStun();
            return;
        }
        if (n2 == 1 && n3 == 4) {
            if (grabbed && victim != null) {
                if (DH23Access.hp(victim) > 0L) {
                    DH23Access.damage(victim, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
                }
                EgoMediumCombat.release(true);
            }
            return;
        }
        if (n2 == 3 && n3 == 3 && victim != null && DH23Access.hp(victim) > 0L) {
            int n4 = DH23Access.x(victim) - DH23Access.x(boss);
            int n5 = EgoMediumCombat.abs(DH23Access.ypos(victim) - DH23Access.ypos(boss));
            if (EgoMediumCombat.abs(n4) <= 62 && n5 <= 55 && n4 * face >= -12) {
                DH23Access.damage(victim, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
            }
        }
    }

    private static void holdTarget() {
        if (!lockHeld || victim == null) {
            return;
        }
        if (DH23Access.hp(victim) <= 0L) {
            EgoMediumCombat.release(false);
            return;
        }
        victim.blackRoseSpecialStunPulse();
        EgoFlight.put(victim, playerX, airY);
    }

    private static void updatePosition(long l2) {
        if (boss == null) {
            return;
        }
        if (move == 0) {
            EgoMediumCombat.placeBoss(egoStartX, egoStartY);
            return;
        }
        if (move == 1) {
            int n2 = EgoMediumCombat.elapsedEnd(1, 2);
            int n3 = (int)Math.min((long)n2, Math.max(0L, l2));
            EgoMediumCombat.placeBoss(EgoMediumCombat.posLerp(egoStartX, airX, n3, n2), EgoMediumCombat.posLerp(egoStartY, airY, n3, n2));
            return;
        }
        if (move == 2) {
            int n4 = EgoMediumCombat.elapsedEnd(2, 1);
            if (l2 <= (long)n4) {
                EgoMediumCombat.placeBoss(airX, airY);
                return;
            }
            int n5 = EgoMediumCombat.duration(2) - n4;
            int n6 = EgoMediumCombat.clamp((int)(l2 - (long)n4), 0, n5);
            EgoMediumCombat.placeBoss(EgoMediumCombat.posLerp(airX, groundX, n6, n5), EgoMediumCombat.posLerp(airY, groundY, n6, n5));
            return;
        }
        EgoMediumCombat.placeBoss(groundX, groundY);
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (!EgoMediumCombat.active(c_02)) {
            return false;
        }
        if (DH23Access.hp(c_02) <= 0L) {
            EgoMediumCombat.reset();
            return false;
        }
        if (victim != null && victim != c_03) {
            EgoMediumCombat.reset();
            return false;
        }
        if (victim != null && DH23Access.hp(victim) <= 0L) {
            EgoMediumCombat.release(false);
        }
        int n2 = 0;
        while (move >= 0 && n2++ < 5) {
            long l3 = Math.max(0L, l2 - started);
            int n3 = 0;
            int n4 = COUNT[move] - 1;
            for (int i = 0; i < COUNT[move]; ++i) {
                if (l3 >= (long)(n3 += FRAME_MS[move][i]) && i > finished) {
                    EgoMediumCombat.damageOnFrame(move, i);
                    finished = i;
                }
                if (l3 >= (long)n3) continue;
                n4 = i;
                break;
            }
            frame = n4;
            EgoMediumCombat.updatePosition(l3);
            EgoMediumCombat.holdTarget();
            if (l3 < (long)EgoMediumCombat.duration(move)) {
                return true;
            }
            long l4 = started + (long)EgoMediumCombat.duration(move);
            if (l2 - l4 > 140L) {
                l4 = l2;
            }
            if (move == 0) {
                EgoMediumCombat.stage(1, l4);
                continue;
            }
            if (move == 1) {
                EgoMediumCombat.stage(2, l4);
                continue;
            }
            if (move == 2) {
                EgoMediumCombat.stage(3, l4);
                continue;
            }
            EgoMediumCombat.placeBoss(groundX, groundY);
            EgoMediumCombat.release(true);
            boss = null;
            victim = null;
            move = -1;
            return EgoCombatSelector.skipAutomaticHeavy(c_02, c_03, l2);
        }
        return move >= 0;
    }

    private static Image load(int n2, int n3) {
        if (CACHE[n2] == null) {
            EgoMediumCombat.CACHE[n2] = new Image[COUNT[n2]];
        }
        if (CACHE[n2][n3] == null) {
            try {
                String string = n3 < 10 ? "00" + n3 : (n3 < 100 ? "0" + n3 : "" + n3);
                EgoMediumCombat.CACHE[n2][n3] = Image.createImage((String)("/x1/ego_medium/" + NAMES[n2] + "_" + string + ".png"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return CACHE[n2][n3];
    }

    public static synchronized boolean render(c_0 c_02, q_0 q_02) {
        if (!EgoMediumCombat.active(c_02) || q_02 == null) {
            return false;
        }
        Image image = EgoMediumCombat.load(move, frame);
        if (image != null) {
            try {
                int n2 = image.getWidth();
                int n3 = image.getHeight();
                int n4 = PX[move][frame];
                int n5 = PY[move][frame];
                q_02.a(image, 0, 0, n2, n3, face < 0 ? 2 : 0, DH23Access.x(c_02) - (face < 0 ? n2 - n4 : n4), DH23Access.ypos(c_02) - n5, 20);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return true;
    }

    static {
        move = -1;
        finished = -1;
        face = 1;
    }
}

