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
import java.lang.reflect.Field;
import java.util.Random;
import javax.microedition.lcdui.Image;
import patch.BrolyZChase215;
import patch.BrolyZDamage215;
import patch.BrolyZIntro215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;

public final class BrolyZLight215 {
    private static final int MAP = 215;
    private static final int L1 = 0;
    private static final int L2 = 1;
    private static final int L3 = 2;
    private static final int CONNECTED = 3;
    private static final int LOW = 4;
    private static final int AIR = 5;
    private static final int RUSH2 = 6;
    private static final int RUSH3 = 7;
    private static final int[] GROUND_CHOICES = new int[]{0, 1, 2, 4, 6, 7};
    private static final int[] RECENT_GROUND = new int[]{-1, -1, -1};
    private static final long[] GROUND_LAST_USED = new long[8];
    private static final int[] GROUND_USE_COUNT = new int[8];
    private static final long GROUND_REUSE_MS = 1600L;
    private static final long REST_MS = 0L;
    private static final long AIR_REST_MS = 0L;
    private static final long ARC_MS = 520L;
    private static final int THROW_BEGIN_MS = 400;
    private static final int KICK_MS = 733;
    private static final long GRAB_ATTACH_MS = 85L;
    private static final int TOSS_LIFT_PX = 28;
    private static final long RUSH3_ARC_MS = 400L;
    private static final int RUSH3_RISE_PX = 65;
    private static final String[] NAMES = new String[]{"Attack_Light_1", "Attack_Light_2", "Attack_Light_3", "Attack_Light_3_Acertou", "Attack_Light_Agachado", "Attack_Light_Aereo", "Dragon_Rush_Pt2", "Dragon_Rush_Pt3"};
    private static final int[] FPS = new int[]{17, 17, 17, 15, 18, 17, 17, 17};
    private static final int[] VISIBLE = new int[]{5, 8, 5, 13, 3, 8, 7, 4};
    private static final int[][] HOLD = new int[][]{{1, 1, 1, 2, 1, 1}, {1, 1, 1, 2, 1, 1, 1, 1, 1}, {3, 1, 2, 1, 1, 1}, {2, 1, 2, 1, 1, 1, 2, 1, 1, 4, 1, 1, 1}, {1, 1, 2, 1}, {1, 1, 1, 1, 2, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1}, {2, 5, 1, 1}};
    private static final int[][] OX = new int[][]{{17, 17, 17, 17, 17, 29}, {29, 28, 33, 31, 27, 22, 17, 29, 29}, {18, 20, 19, 21, 18, 29}, {19, 18, 27, 27, 27, 28, 33, 35, 44, 44, 32, 28, 29}, {21, 21, 21, 22}, {21, 21, 23, 26, 26, 29, 27, 24}, {27, 21, 24, 30, 24, 39, 27}, {25, 35, 37, 16}};
    private static final int[][] OY = new int[][]{{70, 66, 66, 66, 70, 77}, {67, 62, 65, 68, 69, 66, 70, 77, 77}, {67, 63, 62, 67, 69, 77}, {61, 70, 68, 68, 68, 72, 69, 64, 64, 64, 69, 70, 77}, {57, 54, 54, 57}, {69, 71, 70, 76, 76, 66, 67, 71}, {66, 70, 76, 68, 60, 64, 63}, {60, 77, 65, 59}};
    private static final int GRAB_HAND_X = 47;
    private static final int GRAB_HAND_Y = -28;
    private static final int[] GRIP_X = new int[]{47, 34, 15, 15, 15};
    private static final int[] GRIP_Y = new int[]{-27, -45, -61, -61, -61};
    private static final int PLAYER_TORSO_TO_FEET = 22;
    private static final String[] FX_NAMES = new String[]{"Hit3", "Queda", "Animation5", "Baixo", "BrolyZ_Arm", "Hit1"};
    private static final int[] FX_FPS = new int[]{18, 17, 20, 25, 12, 17};
    private static final int[] FX_COUNT = new int[]{6, 6, 10, 9, 3, 6};
    private static final int[][] FX_OX = new int[][]{{31, 36, 37, 45, 47, 48}, {59, 59, 59, 59, 59, 59}, {1, 0, 0, 1, 0, -1, -2, -3, -5, -10}, {42, 60, 67, 68, 64, 62, 64, 65, 61}, {6, 6, 6}, {22, 28, 35, 39, 21, 23}};
    private static final int[][] FX_OY = new int[][]{{30, 36, 40, 47, 49, 52}, {28, 28, 28, 28, 28, 28}, {7, 10, 11, 26, 29, 31, 7, 7, 5, 4}, {53, 60, 66, 72, 74, 77, 76, 77, 74}, {5, 8, 28}, {22, 28, 35, 39, 23, 25}};
    private static final Image[][] IMAGES = new Image[8][];
    private static final Image[][] FX_IMAGES = new Image[6][];
    private static final Random RANDOM = new Random();
    private static final int FX_SLOTS = 10;
    private static final int[] fxType = new int[10];
    private static final int[] fxX = new int[10];
    private static final int[] fxY = new int[10];
    private static final long[] fxTime = new long[10];
    private static int fxCursor;
    private static c_0 owner;
    private static c_0 victim;
    private static int move;
    private static int frame;
    private static int face;
    private static int completedGroundLights;
    private static int completedAirLights;
    private static int bossX;
    private static int bossY;
    private static long started;
    private static long restUntil;
    private static boolean hitChecked;
    private static boolean lastWasAir;
    private static boolean caught;
    private static long grabbedAt;
    private static int grabbedFromX;
    private static int grabbedFromY;
    private static boolean kicked;
    private static boolean landed;
    private static int throwX;
    private static int throwY;
    private static int apexX;
    private static int apexY;
    private static int kickX;
    private static int kickY;
    private static int impactX;
    private static int impactY;
    private static long impactAt;
    private static long previousVictimStun;
    private static int rushVictimX;
    private static int rushVictimY;
    private static int rushLandingX;
    private static int rushLandingY;
    private static long rushImpactAt;
    private static boolean rushImpact;
    private static boolean rushLanded;
    private static Field anchorX;
    private static Field anchorY;
    private static Field stunUntil;

    private BrolyZLight215() {
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    private static int clamp(int n2) {
        return Math.max(34, Math.min(Math.max(34, ba.pM - 34), n2));
    }

    private static Field integerField(String string) {
        try {
            Field[] fieldArray = c_0.class.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                if (!string.equals(fieldArray[i].getName()) || fieldArray[i].getType() != Integer.TYPE) continue;
                fieldArray[i].setAccessible(true);
                return fieldArray[i];
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void position(c_0 c_02, int n2, int n3) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        try {
            if (anchorX == null) {
                anchorX = BrolyZLight215.integerField("g");
            }
            if (anchorY == null) {
                anchorY = BrolyZLight215.integerField("h");
            }
            if (anchorX != null) {
                anchorX.setInt(c_02, n2);
            }
            if (anchorY != null) {
                anchorY.setInt(c_02, n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Field stunField() {
        if (stunUntil == null) {
            try {
                stunUntil = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunUntil.setAccessible(true);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return stunUntil;
    }

    private static void stun(long l2) {
        if (victim == null) {
            return;
        }
        try {
            victim.blackRoseSpecialStunPulse();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            Field field = BrolyZLight215.stunField();
            if (field != null) {
                field.setLong(victim, Math.max(field.getLong(victim), l2 + 230L));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void release(long l2) {
        if (victim == null) {
            return;
        }
        try {
            Field field = BrolyZLight215.stunField();
            if (field != null) {
                field.setLong(victim, Math.max(l2, previousVictimStun));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        victim = null;
        caught = false;
    }

    public static synchronized void reset() {
        int n2;
        BrolyZLight215.release(System.currentTimeMillis());
        owner = null;
        move = -1;
        frame = -1;
        face = 1;
        for (n2 = 0; n2 < RECENT_GROUND.length; ++n2) {
            BrolyZLight215.RECENT_GROUND[n2] = -1;
        }
        for (n2 = 0; n2 < GROUND_LAST_USED.length; ++n2) {
            BrolyZLight215.GROUND_LAST_USED[n2] = 0L;
            BrolyZLight215.GROUND_USE_COUNT[n2] = 0;
        }
        completedGroundLights = 0;
        completedAirLights = 0;
        started = 0L;
        restUntil = 0L;
        hitChecked = false;
        grabbedAt = 0L;
        lastWasAir = false;
        kicked = false;
        landed = false;
        rushImpact = false;
        rushLanded = false;
        rushImpactAt = 0L;
        for (n2 = 0; n2 < 10; ++n2) {
            BrolyZLight215.fxTime[n2] = 0L;
        }
    }

    private static int chooseGround(long l2) {
        int n2;
        int n3 = -1;
        for (n2 = 0; n2 < 2 && n3 < 0; ++n2) {
            int n4 = Integer.MAX_VALUE;
            int n5 = 0;
            for (int i = 0; i < GROUND_CHOICES.length; ++i) {
                int n6;
                int n7 = GROUND_CHOICES[i];
                boolean bl2 = false;
                for (n6 = 0; n6 < RECENT_GROUND.length; ++n6) {
                    if (RECENT_GROUND[n6] != n7) continue;
                    bl2 = true;
                    break;
                }
                if (bl2 || n2 == 0 && GROUND_LAST_USED[n7] > 0L && l2 - GROUND_LAST_USED[n7] < 1600L) continue;
                n6 = GROUND_USE_COUNT[n7];
                if (n6 < n4) {
                    n4 = n6;
                    n3 = n7;
                    n5 = 1;
                    continue;
                }
                if (n6 != n4 || RANDOM.nextInt(++n5) != 0) continue;
                n3 = n7;
            }
        }
        if (n3 < 0) {
            n3 = 0;
        }
        for (n2 = RECENT_GROUND.length - 1; n2 > 0; --n2) {
            BrolyZLight215.RECENT_GROUND[n2] = RECENT_GROUND[n2 - 1];
        }
        BrolyZLight215.RECENT_GROUND[0] = n3;
        BrolyZLight215.GROUND_LAST_USED[n3] = l2;
        int n8 = n3;
        GROUND_USE_COUNT[n8] = GROUND_USE_COUNT[n8] + 1;
        return n3;
    }

    private static int timeOf(int n2, int n3) {
        int n4 = 0;
        for (int i = 0; i < n3 && i < HOLD[n2].length; ++i) {
            n4 += HOLD[n2][i];
        }
        return n4 * 1000 / FPS[n2];
    }

    private static int frameAt(int n2, long l2) {
        if (l2 < 0L) {
            return 0;
        }
        for (int i = 0; i < VISIBLE[n2]; ++i) {
            if (l2 >= (long)BrolyZLight215.timeOf(n2, i + 1)) continue;
            return i;
        }
        return VISIBLE[n2];
    }

    private static void emit(int n2, int n3, int n4, long l2) {
        int n5 = fxCursor++ % 10;
        BrolyZLight215.fxType[n5] = n2;
        BrolyZLight215.fxX[n5] = n3;
        BrolyZLight215.fxY[n5] = n4;
        BrolyZLight215.fxTime[n5] = l2;
    }

    private static void start(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, boolean bl2) {
        owner = c_02;
        bossX = n2;
        bossY = n3;
        int n5 = DH23Access.x(c_03) - n2;
        face = n5 > 0 ? 1 : (n5 < 0 ? -1 : n4);
        move = bl2 ? 5 : BrolyZLight215.chooseGround(l2);
        lastWasAir = bl2;
        started = l2;
        frame = -1;
        hitChecked = false;
        grabbedAt = 0L;
        caught = false;
        kicked = false;
        landed = false;
        rushImpact = false;
        rushLanded = false;
        victim = null;
    }

    private static void finish(long l2) {
        if (move >= 0) {
            if (lastWasAir) {
                ++completedAirLights;
            } else {
                ++completedGroundLights;
            }
        }
        BrolyZLight215.release(l2);
        move = -1;
        frame = -1;
        restUntil = l2 + (lastWasAir ? 0L : 0L);
    }

    private static void captureVictim(c_0 c_02) {
        victim = c_02;
        try {
            Field field = BrolyZLight215.stunField();
            previousVictimStun = field == null ? 0L : field.getLong(c_02);
        }
        catch (Throwable throwable) {
            previousVictimStun = 0L;
        }
    }

    private static void rush2Contact(c_0 c_02, long l2) {
        if (!BrolyZLight215.alive(c_02) || victim != null && victim != c_02) {
            return;
        }
        if (victim == null) {
            int n2 = DH23Access.x(c_02) - bossX;
            int n3 = DH23Access.ypos(c_02) - bossY;
            if (Math.abs(n2) > 60 || Math.abs(n3) > 59 || n2 * face < -8) {
                return;
            }
            BrolyZLight215.captureVictim(c_02);
            rushVictimX = DH23Access.x(c_02);
            rushVictimY = DH23Access.ypos(c_02);
        }
        BrolyZLight215.stun(l2);
        BrolyZDamage215.light(c_02);
        BrolyZKiEnergy215.physicalContact();
        BrolyZLight215.emit(5, rushVictimX, rushVictimY - 27, l2);
    }

    private static void rush3Contact(c_0 c_02, long l2) {
        if (rushImpact || !BrolyZLight215.alive(c_02)) {
            return;
        }
        int n2 = DH23Access.x(c_02) - bossX;
        int n3 = DH23Access.ypos(c_02) - bossY;
        if (Math.abs(n2) > 61 || Math.abs(n3) > 59 || n2 * face < -8) {
            return;
        }
        BrolyZLight215.captureVictim(c_02);
        rushVictimX = DH23Access.x(c_02);
        rushVictimY = DH23Access.ypos(c_02);
        rushLandingX = BrolyZLight215.clamp(rushVictimX + face * 50);
        rushLandingY = BrolyZChase215.groundAt(rushLandingX, bossY);
        if (rushLandingY < 20 || rushLandingY > ba.pN - 20) {
            rushLandingY = bossY;
        }
        rushImpactAt = started + (long)BrolyZLight215.timeOf(7, 1);
        rushImpact = true;
        rushLanded = false;
        BrolyZDamage215.light(c_02);
        BrolyZKiEnergy215.physicalContact();
        BrolyZLight215.emit(0, rushVictimX, rushVictimY - 30, l2);
        BrolyZLight215.stun(l2);
    }

    private static void applyHit(c_0 c_02, int n2, long l2) {
        int n3;
        if (hitChecked || !BrolyZLight215.alive(c_02)) {
            return;
        }
        hitChecked = true;
        int n4 = DH23Access.x(c_02) - bossX;
        int n5 = DH23Access.ypos(c_02) - bossY;
        int n6 = n2 == 1 ? 59 : (n2 == 5 ? 47 : (n2 == 2 ? 45 : 52));
        int n7 = n3 = n2 == 5 ? 48 : 57;
        if (Math.abs(n4) > n6 || Math.abs(n5) > n3 || n4 * face < -8) {
            return;
        }
        if (n2 == 2) {
            BrolyZLight215.captureVictim(c_02);
            caught = true;
            grabbedAt = l2;
            grabbedFromX = DH23Access.x(c_02);
            grabbedFromY = DH23Access.ypos(c_02);
            BrolyZLight215.stun(l2);
            BrolyZKiEnergy215.physicalContact();
            int n8 = BrolyZLight215.mirroredPointX(47);
            int n9 = bossY + -28;
            BrolyZLight215.emit(2, n8, n9, l2);
            return;
        }
        BrolyZDamage215.light(c_02);
        BrolyZKiEnergy215.physicalContact();
        BrolyZLight215.emit(0, DH23Access.x(c_02), DH23Access.ypos(c_02) - 28, l2);
        if (n2 == 1) {
            BrolyZLight215.emit(1, bossX + face * 40, bossY, l2);
        }
    }

    private static void followHand(int n2, int n3, long l2) {
        if (!caught || !BrolyZLight215.alive(victim)) {
            return;
        }
        BrolyZLight215.stun(l2);
        BrolyZLight215.position(victim, n2, n3);
    }

    private static double between(double d2) {
        if (d2 <= 0.0) {
            return 0.0;
        }
        if (d2 >= 1.0) {
            return 1.0;
        }
        return d2 * d2 * (3.0 - 2.0 * d2);
    }

    private static int mirroredPointX(int n2) {
        return bossX + face * n2 - (face < 0 ? 1 : 0);
    }

    private static int gripAtX(long l2) {
        int n2 = BrolyZLight215.frameAt(3, l2);
        if (n2 >= GRIP_X.length) {
            n2 = GRIP_X.length - 1;
        }
        int n3 = GRIP_X[n2];
        if (n2 + 1 < GRIP_X.length) {
            int n4 = BrolyZLight215.timeOf(3, n2);
            int n5 = BrolyZLight215.timeOf(3, n2 + 1);
            double d2 = BrolyZLight215.between((double)(l2 - (long)n4) / (double)Math.max(1, n5 - n4));
            n3 += (int)Math.round((double)(GRIP_X[n2 + 1] - n3) * d2);
        }
        return BrolyZLight215.mirroredPointX(n3);
    }

    private static int gripAtY(long l2) {
        int n2 = BrolyZLight215.frameAt(3, l2);
        if (n2 >= GRIP_Y.length) {
            n2 = GRIP_Y.length - 1;
        }
        int n3 = GRIP_Y[n2];
        if (n2 + 1 < GRIP_Y.length) {
            int n4 = BrolyZLight215.timeOf(3, n2);
            int n5 = BrolyZLight215.timeOf(3, n2 + 1);
            double d2 = BrolyZLight215.between((double)(l2 - (long)n4) / (double)Math.max(1, n5 - n4));
            n3 += (int)Math.round((double)(GRIP_Y[n2 + 1] - n3) * d2);
        }
        return bossY + n3 + 22;
    }

    private static int rushArcX(double d2) {
        return rushVictimX + (int)Math.round((double)(rushLandingX - rushVictimX) * d2);
    }

    private static int rushArcY(double d2) {
        double d3 = 4.0 * d2 * (1.0 - d2);
        return rushVictimY + (int)Math.round((double)(rushLandingY - rushVictimY) * d2 - 65.0 * d3);
    }

    private static void holdVictim(long l2) {
        if (move == 6 && victim != null && BrolyZLight215.alive(victim)) {
            BrolyZLight215.stun(l2);
            BrolyZLight215.position(victim, rushVictimX, rushVictimY);
            return;
        }
        if (move == 7 && rushImpact && !rushLanded && victim != null && BrolyZLight215.alive(victim)) {
            double d2 = Math.max(0.0, Math.min(1.0, (double)(l2 - rushImpactAt) / 400.0));
            int n2 = BrolyZLight215.rushArcX(d2);
            int n3 = BrolyZLight215.rushArcY(d2);
            BrolyZLight215.stun(l2);
            BrolyZLight215.position(victim, n2, n3);
            if (d2 >= 1.0) {
                rushLanded = true;
                BrolyZLight215.position(victim, rushLandingX, rushLandingY);
                BrolyZLight215.emit(1, rushLandingX, rushLandingY, l2);
                BrolyZLight215.release(l2);
            }
            return;
        }
        if (!caught || !BrolyZLight215.alive(victim)) {
            return;
        }
        if (move == 2) {
            double d3 = BrolyZLight215.between((double)(l2 - grabbedAt) / 85.0);
            int n4 = BrolyZLight215.mirroredPointX(47);
            int n5 = bossY + -28 + 22;
            int n6 = grabbedFromX + (int)Math.round((double)(n4 - grabbedFromX) * d3);
            int n7 = grabbedFromY + (int)Math.round((double)(n5 - grabbedFromY) * d3);
            BrolyZLight215.followHand(n6, n7, l2);
            return;
        }
        if (move != 3) {
            return;
        }
        long l3 = Math.max(0L, l2 - started);
        if (l3 < 400L) {
            BrolyZLight215.followHand(BrolyZLight215.gripAtX(l3), BrolyZLight215.gripAtY(l3), l2);
            return;
        }
        if (l3 < 733L) {
            double d4 = Math.min(1.0, Math.max(0.0, (double)(l3 - 400L) / 333.0));
            double d5 = BrolyZLight215.between(d4);
            double d6 = 4.0 * d4 * (1.0 - d4) * 28.0;
            int n8 = throwX + (int)Math.round((double)(apexX - throwX) * d5);
            int n9 = throwY + (int)Math.round((double)(apexY - throwY) * d5 - d6);
            BrolyZLight215.followHand(n8, n9, l2);
            return;
        }
        if (!kicked) {
            kickX = apexX;
            kickY = apexY;
            impactX = BrolyZLight215.clamp(kickX + face * 50);
            impactY = BrolyZChase215.groundAt(impactX, bossY);
            if (impactY < bossY - 24 || impactY > ba.pN - 20) {
                impactY = bossY;
            }
            impactAt = started + 733L;
            kicked = true;
            BrolyZLight215.position(victim, kickX, kickY);
            BrolyZLight215.emit(3, kickX, kickY - 21, l2);
            BrolyZDamage215.light(victim);
        }
        double d7 = Math.min(1.0, (double)(l2 - impactAt) / 520.0);
        double d8 = 4.0 * d7 * (1.0 - d7);
        int n10 = kickX + (int)Math.round((double)(impactX - kickX) * d7);
        int n11 = kickY + (int)Math.round((double)(impactY - kickY) * d7 - d8 * 30.0);
        BrolyZLight215.followHand(n10, n11, l2);
        if (d7 >= 1.0 && !landed) {
            landed = true;
            BrolyZLight215.position(victim, impactX, impactY);
            BrolyZLight215.emit(1, impactX, impactY, l2);
            BrolyZLight215.emit(2, impactX, impactY, l2);
            BrolyZLight215.release(l2);
        }
    }

    private static void onFrame(int n2, c_0 c_02, long l2) {
        if (move == 6 && (n2 == 0 || n2 == 2 || n2 == 4 || n2 == 6)) {
            BrolyZLight215.rush2Contact(c_02, l2);
        }
        if (move == 7 && n2 == 1) {
            BrolyZLight215.rush3Contact(c_02, l2);
        }
        if (move == 0 && n2 == 2) {
            BrolyZLight215.applyHit(c_02, 0, l2);
        }
        if (move == 1 && n2 == 3) {
            BrolyZLight215.applyHit(c_02, 1, l2);
        }
        if (move == 2 && n2 == 2) {
            BrolyZLight215.applyHit(c_02, 2, l2);
        }
        if (move == 4 && n2 == 1) {
            BrolyZLight215.applyHit(c_02, 4, l2);
        }
        if (move == 5 && n2 == 3) {
            BrolyZLight215.applyHit(c_02, 5, l2);
        }
        if (move == 2 && n2 == 4 && caught) {
            move = 3;
            started = l2;
            frame = -1;
            throwX = BrolyZLight215.mirroredPointX(GRIP_X[4]);
            throwY = bossY + GRIP_Y[4] + 22;
            apexX = BrolyZLight215.mirroredPointX(10);
            apexY = bossY - 64 + 22;
        }
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, boolean bl2, boolean bl3) {
        if (!(ba.pU == 215 && BrolyZWorldBoss215.isBossActor(c_02) && BrolyZLight215.alive(c_02) && BrolyZIntro215.isFinished())) {
            BrolyZLight215.reset();
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyZLight215.reset();
        }
        if (move >= 0) {
            if (!BrolyZLight215.alive(c_03) || victim != null && victim != c_03) {
                BrolyZLight215.finish(l2);
                return false;
            }
            int n5 = move;
            int n6 = BrolyZLight215.frameAt(n5, l2 - started);
            while (frame < n6 && frame < VISIBLE[move] - 1) {
                BrolyZLight215.onFrame(++frame, c_03, l2);
                if (move == n5) continue;
            }
            BrolyZLight215.holdVictim(l2);
            if (BrolyZLight215.frameAt(move, l2 - started) >= VISIBLE[move]) {
                boolean bl4;
                boolean bl5 = move != 3 || !caught || landed;
                boolean bl6 = bl4 = move != 7 || !rushImpact || rushLanded;
                if (bl5 && bl4) {
                    BrolyZLight215.finish(l2);
                }
            }
            return move >= 0;
        }
        if (!BrolyZLight215.alive(c_03) || l2 < restUntil) {
            return false;
        }
        int n7 = DH23Access.x(c_03) - n2;
        int n8 = DH23Access.ypos(c_03) - n3;
        if (bl2) {
            if (bl3 && Math.abs(n7) <= 45 && Math.abs(n8) <= 48 && n7 * n4 >= -8) {
                BrolyZLight215.start(c_02, c_03, l2, n2, n3, n4, true);
                return true;
            }
        } else if (Math.abs(n7) <= 30 && Math.abs(n8) <= 57) {
            BrolyZLight215.start(c_02, c_03, l2, n2, n3, n4, false);
            return true;
        }
        return false;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && owner == c_02 && move >= 0;
    }

    private static String path(String string, String string2, int n2) {
        String string3 = n2 < 10 ? "00" + n2 : "0" + n2;
        return "/brolyz215/" + string + "/" + string2 + "/frame_" + string3 + ".png";
    }

    private static Image load(Image[][] imageArray, int n2, int n3, String string, String string2, int n4) {
        if (n4 < 0 || n4 >= n3) {
            return null;
        }
        if (imageArray[n2] == null) {
            imageArray[n2] = new Image[n3];
        }
        if (imageArray[n2][n4] == null) {
            try {
                imageArray[n2][n4] = Image.createImage((String)BrolyZLight215.path(string, string2, n4));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return imageArray[n2][n4];
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6) {
        if (image == null) {
            return;
        }
        try {
            if (n6 < 0) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n2 - image.getWidth() + n4, n3 - n5, 20);
            } else {
                q_02.a(image, n2 - n4, n3 - n5, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        if (!BrolyZLight215.activeFor(c_02) || q_02 == null) {
            return false;
        }
        int n2 = Math.max(0, Math.min(VISIBLE[move] - 1, frame));
        Image image = BrolyZLight215.load(IMAGES, move, HOLD[move].length, "player", NAMES[move], n2);
        BrolyZLight215.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), OX[move][n2], OY[move][n2], face);
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02) {
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        long l2 = System.currentTimeMillis();
        for (int i = 0; i < 10; ++i) {
            if (fxTime[i] <= 0L) continue;
            int n2 = fxType[i];
            int n3 = (int)((l2 - fxTime[i]) * (long)FX_FPS[n2] / 1000L);
            if (n3 < 0 || n3 >= FX_COUNT[n2]) {
                BrolyZLight215.fxTime[i] = 0L;
                continue;
            }
            Image image = BrolyZLight215.load(FX_IMAGES, n2, FX_COUNT[n2], "effects", FX_NAMES[n2], n3);
            BrolyZLight215.draw(q_02, image, fxX[i], fxY[i], FX_OX[n2][n3], FX_OY[n2][n3], n2 == 4 ? face : 1);
        }
    }

    public static synchronized int activeMoveForTest() {
        return move;
    }

    public static synchronized int currentFrameForTest() {
        return frame;
    }

    public static int visibleCountForTest(int n2) {
        return VISIBLE[n2];
    }

    public static int nominalFrameForTest(int n2, long l2) {
        return BrolyZLight215.frameAt(n2, l2);
    }

    public static synchronized boolean holdingForTest() {
        return caught;
    }

    public static synchronized int completedGroundLightsForMedium() {
        return completedGroundLights;
    }

    public static synchronized int completedAirLightsForMedium() {
        return completedAirLights;
    }

    static {
        move = -1;
        frame = -1;
        face = 1;
    }
}

