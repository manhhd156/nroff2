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
import javax.microedition.lcdui.Image;
import patch.BrolyZChase215;
import patch.BrolyZDamage215;
import patch.BrolyZIntro215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;

public final class BrolyZMedium215 {
    private static final int MAP = 215;
    private static final int NORMAL = 0;
    private static final int CROUCH = 1;
    private static final int AIR = 2;
    private static final int FPS = 17;
    private static final long REST_MS = 0L;
    private static final long ARC_MS = 353L;
    private static final int ARC_HEIGHT = 30;
    private static final String[] NAMES = new String[]{"Attack_Medium", "Attack_Medium_Agachado", "Attack_Medium_Aereo"};
    private static final int[] VISIBLE = new int[]{11, 10, 8};
    private static final int[][] HOLDS = new int[][]{{1, 1, 2, 1, 1, 1, 1, 2, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1}};
    private static final int[][] OX = new int[][]{{18, 16, 31, 30, 30, 30, 23, 18, 27, 18, 29, 29}, {33, 28, 33, 42, 54, 40, 39, 39, 35, 28, 25}, {30, 22, 22, 27, 27, 22, 20, 28, 24}};
    private static final int[][] OY = new int[][]{{69, 67, 70, 76, 76, 76, 70, 52, 65, 69, 77, 77}, {50, 61, 55, 67, 74, 70, 66, 66, 56, 56, 51}, {67, 72, 72, 61, 61, 64, 69, 65, 71}};
    private static final Image[][] FRAMES = new Image[3][];
    private static final String[] FX_NAMES = new String[]{"Medium_Animation2_Jogador", "Animation5", "Medium_Animation3", "Hit3"};
    private static final int[] FX_FPS = new int[]{24, 20, 24, 18};
    private static final int[] FX_COUNTS = new int[]{16, 10, 20, 6};
    private static final int[][] FX_OX = new int[][]{{110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110}, {1, 0, 0, 1, 0, -1, -2, -3, -5, -10}, {27, 28, 50, 57, 65, 70, 71, 72, 74, 68, 76, 80, 87, 91, 97, 103, 108, 118, 122, 127}, {31, 36, 37, 45, 47, 48}};
    private static final int[][] FX_OY = new int[][]{{47, 47, 47, 47, 47, 47, 47, 47, 47, 47, 47, 47, 47, 47, 47, 47}, {7, 10, 11, 26, 29, 31, 7, 7, 5, 4}, {11, 11, 17, 24, 37, 45, 45, 47, 50, 19, 13, 13, 14, 14, 12, 12, 8, 8, 4, 4}, {30, 36, 40, 47, 49, 52}};
    private static final Image[][] FX_IMAGES = new Image[4][];
    private static final int FX_SLOTS = 8;
    private static final int[] fxKind = new int[8];
    private static final int[] fxX = new int[8];
    private static final int[] fxY = new int[8];
    private static final int[] fxFace = new int[8];
    private static final long[] fxAt = new long[8];
    private static int fxCursor;
    private static c_0 owner;
    private static c_0 victim;
    private static int move;
    private static int frame;
    private static int face;
    private static int bossX;
    private static int bossY;
    private static long started;
    private static long restUntil;
    private static boolean hitDone;
    private static int observedGroundLights;
    private static int observedAirLights;
    private static int groundStreak;
    private static int airStreak;
    private static int queuedGround;
    private static int queuedAir;
    private static int nextGroundVariant;
    private static long impactAt;
    private static int fromX;
    private static int fromY;
    private static int landingX;
    private static int landingY;
    private static long previousStun;
    private static Field anchorX;
    private static Field anchorY;
    private static Field stunUntil;

    private BrolyZMedium215() {
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    public static synchronized void observeGroundLightCount(int n2) {
        if (n2 < observedGroundLights) {
            observedGroundLights = n2;
            groundStreak = 0;
            queuedGround = 0;
        }
        while (observedGroundLights < n2) {
            ++observedGroundLights;
            if (++groundStreak < 5) continue;
            groundStreak = 0;
            if (queuedGround >= 2) continue;
            ++queuedGround;
        }
    }

    public static synchronized void observeAirLightCount(int n2) {
        if (n2 < observedAirLights) {
            observedAirLights = n2;
            airStreak = 0;
            queuedAir = 0;
        }
        while (observedAirLights < n2) {
            ++observedAirLights;
            if (++airStreak < 5) continue;
            airStreak = 0;
            if (queuedAir >= 2) continue;
            ++queuedAir;
        }
    }

    private static Field intField(String string) {
        try {
            Field field = c_0.class.getDeclaredField(string);
            if (field.getType() != Integer.TYPE) {
                return null;
            }
            field.setAccessible(true);
            return field;
        }
        catch (Throwable throwable) {
            return null;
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

    private static void position(c_0 c_02, int n2, int n3) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        try {
            if (anchorX == null) {
                anchorX = BrolyZMedium215.intField("g");
            }
            if (anchorY == null) {
                anchorY = BrolyZMedium215.intField("h");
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
            Field field = BrolyZMedium215.stunField();
            if (field != null) {
                field.setLong(victim, Math.max(field.getLong(victim), l2 + 230L));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void release(long l2) {
        if (victim != null) {
            try {
                Field field = BrolyZMedium215.stunField();
                if (field != null) {
                    field.setLong(victim, Math.max(l2, previousStun));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            victim = null;
        }
    }

    public static synchronized void reset() {
        BrolyZMedium215.release(System.currentTimeMillis());
        owner = null;
        move = -1;
        frame = -1;
        face = 1;
        started = 0L;
        restUntil = 0L;
        hitDone = false;
        observedGroundLights = 0;
        observedAirLights = 0;
        groundStreak = 0;
        airStreak = 0;
        queuedGround = 0;
        queuedAir = 0;
        nextGroundVariant = 0;
        impactAt = 0L;
        for (int i = 0; i < 8; ++i) {
            BrolyZMedium215.fxAt[i] = 0L;
        }
    }

    private static int timeOf(int n2, int n3) {
        int n4 = 0;
        for (int i = 0; i < n3 && i < HOLDS[n2].length; ++i) {
            n4 += HOLDS[n2][i];
        }
        return n4 * 1000 / 17;
    }

    private static int frameAt(int n2, long l2) {
        if (l2 < 0L) {
            return 0;
        }
        for (int i = 0; i < VISIBLE[n2]; ++i) {
            if (l2 >= (long)BrolyZMedium215.timeOf(n2, i + 1)) continue;
            return i;
        }
        return VISIBLE[n2];
    }

    private static void emit(int n2, int n3, int n4, int n5, long l2) {
        int n6 = fxCursor++ % 8;
        BrolyZMedium215.fxKind[n6] = n2;
        BrolyZMedium215.fxX[n6] = n3;
        BrolyZMedium215.fxY[n6] = n4;
        BrolyZMedium215.fxFace[n6] = n5;
        BrolyZMedium215.fxAt[n6] = l2;
    }

    private static int clampX(int n2) {
        return Math.max(34, Math.min(Math.max(34, ba.pM - 34), n2));
    }

    private static int mirroredX(int n2) {
        return bossX + face * n2 - (face < 0 ? 1 : 0);
    }

    private static void start(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, boolean bl2) {
        owner = c_02;
        bossX = n2;
        bossY = n3;
        int n5 = DH23Access.x(c_03) - n2;
        int n6 = n5 < 0 ? -1 : (face = n5 > 0 ? 1 : n4);
        if (bl2) {
            move = 2;
            --queuedAir;
        } else {
            move = nextGroundVariant;
            nextGroundVariant = (nextGroundVariant + 1) % 2;
            --queuedGround;
        }
        started = l2;
        frame = -1;
        hitDone = false;
        impactAt = 0L;
        victim = null;
    }

    private static void finish(long l2) {
        BrolyZMedium215.release(l2);
        move = -1;
        frame = -1;
        restUntil = l2 + 0L;
    }

    private static boolean inRange(c_0 c_02, int n2, int n3) {
        if (!BrolyZMedium215.alive(c_02)) {
            return false;
        }
        int n4 = DH23Access.x(c_02) - bossX;
        int n5 = DH23Access.ypos(c_02) - bossY;
        return Math.abs(n4) <= n2 && Math.abs(n5) <= n3 && n4 * face >= -12;
    }

    private static void hit(c_0 c_02, int n2, int n3, long l2) {
        if (hitDone || !BrolyZMedium215.inRange(c_02, n2, n3)) {
            return;
        }
        hitDone = true;
        BrolyZDamage215.medium(c_02);
        BrolyZKiEnergy215.physicalContact();
        if (move == 2) {
            BrolyZMedium215.emit(3, DH23Access.x(c_02), DH23Access.ypos(c_02) - 26, face, l2);
        } else if (move == 1) {
            victim = c_02;
            fromX = DH23Access.x(c_02);
            fromY = DH23Access.ypos(c_02);
            landingX = BrolyZMedium215.clampX(fromX + face * 50);
            landingY = BrolyZChase215.groundAt(landingX, bossY);
            if (landingY < bossY - 24 || landingY > ba.pN - 20) {
                landingY = bossY;
            }
            impactAt = started + (long)BrolyZMedium215.timeOf(1, 4);
            try {
                Field field = BrolyZMedium215.stunField();
                previousStun = field == null ? 0L : field.getLong(victim);
            }
            catch (Throwable throwable) {
                previousStun = 0L;
            }
            BrolyZMedium215.stun(l2);
            BrolyZMedium215.emit(2, fromX, fromY, face, l2);
        }
    }

    private static void updateArc(long l2) {
        if (victim == null) {
            return;
        }
        if (!BrolyZMedium215.alive(victim)) {
            BrolyZMedium215.release(l2);
            return;
        }
        double d2 = Math.min(1.0, Math.max(0.0, (double)(l2 - impactAt) / 353.0));
        double d3 = 4.0 * d2 * (1.0 - d2);
        int n2 = fromX + (int)Math.round((double)(landingX - fromX) * d2);
        int n3 = fromY + (int)Math.round((double)(landingY - fromY) * d2 - d3 * 30.0);
        BrolyZMedium215.stun(l2);
        BrolyZMedium215.position(victim, n2, n3);
        if (d2 >= 1.0) {
            BrolyZMedium215.position(victim, landingX, landingY);
            BrolyZMedium215.emit(1, landingX, landingY, face, l2);
            BrolyZMedium215.release(l2);
        }
    }

    private static void onFrame(int n2, c_0 c_02, long l2) {
        if (move == 0) {
            if (n2 == 3) {
                BrolyZMedium215.emit(0, BrolyZMedium215.mirroredX(-29), bossY - 2, face, l2);
            }
            if (n2 >= 3 && n2 <= 5) {
                BrolyZMedium215.hit(c_02, 63, 67, l2);
            }
            if (n2 == 7) {
                BrolyZMedium215.emit(1, BrolyZMedium215.mirroredX(37), bossY, face, l2);
            }
        } else if (move == 1) {
            if (n2 == 4) {
                BrolyZMedium215.hit(c_02, 70, 57, l2);
            }
        } else if (move == 2 && n2 == 3) {
            BrolyZMedium215.hit(c_02, 47, 48, l2);
        }
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, boolean bl2, boolean bl3) {
        if (!(ba.pU == 215 && BrolyZWorldBoss215.isBossActor(c_02) && BrolyZMedium215.alive(c_02) && BrolyZIntro215.isFinished())) {
            BrolyZMedium215.reset();
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyZMedium215.reset();
        }
        if (move >= 0) {
            if (!BrolyZMedium215.alive(c_03) || victim != null && victim != c_03) {
                BrolyZMedium215.finish(l2);
                return false;
            }
            int n5 = BrolyZMedium215.frameAt(move, l2 - started);
            while (frame < n5 && frame < VISIBLE[move] - 1) {
                BrolyZMedium215.onFrame(++frame, c_03, l2);
            }
            BrolyZMedium215.updateArc(l2);
            if (n5 >= VISIBLE[move] && victim == null) {
                BrolyZMedium215.finish(l2);
            }
            return move >= 0;
        }
        if (!BrolyZMedium215.alive(c_03) || l2 < restUntil) {
            return false;
        }
        int n6 = DH23Access.x(c_03) - n2;
        int n7 = DH23Access.ypos(c_03) - n3;
        if (bl2) {
            if (bl3 && queuedAir > 0 && Math.abs(n6) <= 45 && Math.abs(n7) <= 48 && n6 * n4 >= -8) {
                BrolyZMedium215.start(c_02, c_03, l2, n2, n3, n4, true);
                return true;
            }
        } else if (queuedGround > 0 && Math.abs(n6) <= 43 && Math.abs(n7) <= 57 && n6 * n4 >= -8) {
            BrolyZMedium215.start(c_02, c_03, l2, n2, n3, n4, false);
            return true;
        }
        return false;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && owner == c_02 && move >= 0;
    }

    private static String framePath(String string, String string2, int n2) {
        return "/brolyz215/" + string + "/" + string2 + "/frame_" + (n2 < 10 ? "00" : "0") + n2 + ".png";
    }

    private static Image image(Image[][] imageArray, int n2, int n3, String string, String string2, int n4) {
        if (n4 < 0 || n4 >= n3) {
            return null;
        }
        if (imageArray[n2] == null) {
            imageArray[n2] = new Image[n3];
        }
        if (imageArray[n2][n4] == null) {
            try {
                imageArray[n2][n4] = Image.createImage((String)BrolyZMedium215.framePath(string, string2, n4));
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
        if (q_02 == null || !BrolyZMedium215.activeFor(c_02)) {
            return false;
        }
        int n2 = Math.max(0, Math.min(VISIBLE[move] - 1, frame));
        Image image = BrolyZMedium215.image(FRAMES, move, HOLDS[move].length, "player", NAMES[move], n2);
        BrolyZMedium215.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), OX[move][n2], OY[move][n2], face);
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02) {
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        long l2 = System.currentTimeMillis();
        for (int i = 0; i < 8; ++i) {
            if (fxAt[i] <= 0L) continue;
            int n2 = fxKind[i];
            int n3 = (int)((l2 - fxAt[i]) * (long)FX_FPS[n2] / 1000L);
            if (n3 < 0 || n3 >= FX_COUNTS[n2]) {
                BrolyZMedium215.fxAt[i] = 0L;
                continue;
            }
            Image image = BrolyZMedium215.image(FX_IMAGES, n2, FX_COUNTS[n2], "effects", FX_NAMES[n2], n3);
            BrolyZMedium215.draw(q_02, image, fxX[i], fxY[i], FX_OX[n2][n3], FX_OY[n2][n3], fxFace[i]);
        }
    }

    public static synchronized int activeMoveForTest() {
        return move;
    }

    public static synchronized int pendingGroundForTest() {
        return queuedGround;
    }

    public static synchronized int pendingAirForTest() {
        return queuedAir;
    }

    public static synchronized int nextGroundVariantForTest() {
        return nextGroundVariant;
    }

    public static int visibleCountForTest(int n2) {
        return VISIBLE[n2];
    }

    public static int frameForElapsedForTest(int n2, long l2) {
        return BrolyZMedium215.frameAt(n2, l2);
    }

    static {
        move = -1;
        frame = -1;
        face = 1;
    }
}

