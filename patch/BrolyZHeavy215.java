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

public final class BrolyZHeavy215 {
    private static final int MAP = 215;
    private static final int TELE = 0;
    private static final int NORMAL = 1;
    private static final int CROUCH = 2;
    private static final int[] FPS = new int[]{18, 17, 17};
    private static final String[] NAMES = new String[]{"Teletransporte_Chao", "Attack_Heavy", "Attack_Heavy_Agachado"};
    private static final int[] VISIBLE = new int[]{4, 8, 8};
    private static final int[][] HOLD = new int[][]{{1, 1, 1, 1}, {1, 1, 2, 2, 3, 1, 1, 1}, {1, 2, 2, 1, 2, 1, 1, 1}};
    private static final int[][] OX = new int[][]{{24, 24, 22, 17}, {17, 17, 17, 22, 21, 21, 20, 29}, {32, 30, 31, 41, 41, 42, 34, 32}};
    private static final int[][] OY = new int[][]{{68, 68, 57, 58}, {69, 65, 64, 61, 63, 71, 70, 77}, {56, 59, 60, 77, 77, 65, 61, 56}};
    private static final Image[][] FRAMES = new Image[3][];
    private static final int TELE_DISTANCE = 100;
    private static final int CONTACT_GAP = 44;
    private static final int KNOCK_DISTANCE = 100;
    private static final int ARC_HEIGHT = 35;
    private static final long ARC_MS = 353L;
    private static final String[] FX_NAME = new String[]{"Animation5", "Hit3", "Baixo"};
    private static final int[] FX_FPS = new int[]{20, 18, 25};
    private static final int[] FX_LENGTH = new int[]{10, 6, 9};
    private static final int[][] FX_OX = new int[][]{{1, 0, 0, 1, 0, -1, -2, -3, -5, -10}, {31, 36, 37, 45, 47, 48}, {42, 60, 67, 68, 64, 62, 64, 65, 61}};
    private static final int[][] FX_OY = new int[][]{{7, 10, 11, 26, 29, 31, 7, 7, 5, 4}, {30, 36, 40, 47, 49, 52}, {53, 60, 66, 72, 74, 77, 76, 77, 74}};
    private static final Image[][] FX_IMAGES = new Image[3][];
    private static final int FX_SLOTS = 8;
    private static final int[] fxType = new int[8];
    private static final int[] fxX = new int[8];
    private static final int[] fxY = new int[8];
    private static final int[] fxFace = new int[8];
    private static final long[] fxTime = new long[8];
    private static int fxCursor;
    private static c_0 owner;
    private static c_0 victim;
    private static int move;
    private static int frame;
    private static int face;
    private static int bossX;
    private static int bossY;
    private static long started;
    private static boolean teleMoved;
    private static int teleDestination;
    private static int dashFrom;
    private static int dashTo;
    private static boolean hitDone;
    private static int lastObservedLights;
    private static int lightStreak;
    private static int queued;
    private static int nextGroundVariant;
    private static long impactAt;
    private static int victimFromX;
    private static int victimFromY;
    private static int landingX;
    private static int landingY;
    private static long previousStun;
    private static Field nativeAnchorX;
    private static Field nativeAnchorY;
    private static Field stunUntil;

    private BrolyZHeavy215() {
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    private static int clampX(int n2) {
        return Math.max(34, Math.min(Math.max(34, ba.pM - 34), n2));
    }

    public static synchronized void observeGroundLightCount(int n2) {
        if (n2 < lastObservedLights) {
            lastObservedLights = n2;
            lightStreak = 0;
            queued = 0;
        }
        while (lastObservedLights < n2) {
            ++lastObservedLights;
            if (++lightStreak < 8) continue;
            lightStreak = 0;
            if (queued >= 2) continue;
            ++queued;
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
            if (nativeAnchorX == null) {
                nativeAnchorX = BrolyZHeavy215.intField("g");
            }
            if (nativeAnchorY == null) {
                nativeAnchorY = BrolyZHeavy215.intField("h");
            }
            if (nativeAnchorX != null) {
                nativeAnchorX.setInt(c_02, n2);
            }
            if (nativeAnchorY != null) {
                nativeAnchorY.setInt(c_02, n3);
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
            Field field = BrolyZHeavy215.stunField();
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
                Field field = BrolyZHeavy215.stunField();
                if (field != null) {
                    field.setLong(victim, Math.max(l2, previousStun));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        victim = null;
    }

    public static synchronized void reset() {
        BrolyZHeavy215.release(System.currentTimeMillis());
        owner = null;
        move = -1;
        frame = -1;
        face = 1;
        started = 0L;
        teleMoved = false;
        hitDone = false;
        lastObservedLights = 0;
        lightStreak = 0;
        queued = 0;
        nextGroundVariant = 1;
        impactAt = 0L;
        for (int i = 0; i < 8; ++i) {
            BrolyZHeavy215.fxTime[i] = 0L;
        }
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
            if (l2 >= (long)BrolyZHeavy215.timeOf(n2, i + 1)) continue;
            return i;
        }
        return VISIBLE[n2];
    }

    private static void emit(int n2, int n3, int n4, long l2) {
        int n5 = fxCursor++ % 8;
        BrolyZHeavy215.fxType[n5] = n2;
        BrolyZHeavy215.fxX[n5] = n3;
        BrolyZHeavy215.fxY[n5] = n4;
        BrolyZHeavy215.fxFace[n5] = face;
        BrolyZHeavy215.fxTime[n5] = l2;
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4) {
        owner = c_02;
        bossX = n2;
        bossY = n3;
        int n5 = DH23Access.x(c_03) - n2;
        face = n5 > 0 ? 1 : (n5 < 0 ? -1 : n4);
        int n6 = nextGroundVariant;
        nextGroundVariant = n6 == 1 ? 2 : 1;
        --queued;
        teleMoved = false;
        hitDone = false;
        victim = null;
        impactAt = 0L;
        frame = -1;
        started = l2;
        if (n6 == 1) {
            move = 0;
            teleDestination = BrolyZHeavy215.clampX(DH23Access.x(c_03) - face * 100);
        } else {
            move = 2;
        }
    }

    private static void finish(long l2) {
        BrolyZHeavy215.release(l2);
        move = -1;
        frame = -1;
    }

    private static void teleport(c_0 c_02, c_0 c_03) {
        if (teleMoved) {
            return;
        }
        teleMoved = true;
        if (BrolyZHeavy215.alive(c_03)) {
            teleDestination = BrolyZHeavy215.clampX(DH23Access.x(c_03) - face * 100);
        }
        bossX = teleDestination;
        BrolyZChase215.setAttackFeetX(c_02, bossX);
    }

    private static void beginPunch(c_0 c_02, c_0 c_03, long l2) {
        move = 1;
        started = l2;
        frame = -1;
        dashFrom = bossX;
        dashTo = BrolyZHeavy215.clampX(DH23Access.x(c_03) - face * 44);
    }

    private static void updatePunchX(c_0 c_02, long l2) {
        double d2;
        int n2;
        int n3;
        int n4 = BrolyZHeavy215.timeOf(1, 2);
        double d3 = (double)(l2 - started - (long)n4) / (double)((n3 = BrolyZHeavy215.timeOf(1, 4)) - n4);
        if (d3 < 0.0) {
            d3 = 0.0;
        }
        if (d3 > 1.0) {
            d3 = 1.0;
        }
        if ((n2 = BrolyZHeavy215.clampX(dashFrom + (int)Math.round((double)(dashTo - dashFrom) * (d2 = d3 * d3 * (3.0 - 2.0 * d3))))) != bossX) {
            bossX = n2;
            BrolyZChase215.setAttackFeetX(c_02, bossX);
        }
    }

    private static void strike(c_0 c_02, long l2) {
        int n2;
        if (hitDone || !BrolyZHeavy215.alive(c_02)) {
            return;
        }
        hitDone = true;
        int n3 = DH23Access.x(c_02) - bossX;
        int n4 = DH23Access.ypos(c_02) - bossY;
        int n5 = n2 = move == 1 ? 68 : 61;
        if (Math.abs(n3) > n2 || Math.abs(n4) > 57 || n3 * face < -12) {
            return;
        }
        victim = c_02;
        victimFromX = DH23Access.x(c_02);
        victimFromY = DH23Access.ypos(c_02);
        landingX = BrolyZHeavy215.clampX(victimFromX + face * 100);
        landingY = BrolyZChase215.groundAt(landingX, bossY);
        if (landingY < bossY - 24 || landingY > ba.pN - 20) {
            landingY = bossY;
        }
        try {
            Field field = BrolyZHeavy215.stunField();
            previousStun = field == null ? 0L : field.getLong(victim);
        }
        catch (Throwable throwable) {
            previousStun = 0L;
        }
        impactAt = started + (long)BrolyZHeavy215.timeOf(move, move == 1 ? 4 : 3);
        BrolyZHeavy215.stun(l2);
        BrolyZDamage215.heavy(c_02);
        BrolyZKiEnergy215.physicalContact();
        BrolyZHeavy215.emit(move == 1 ? 1 : 2, victimFromX, victimFromY - (move == 1 ? 29 : 22), l2);
    }

    private static void updateKnockback(long l2) {
        if (victim == null) {
            return;
        }
        if (!BrolyZHeavy215.alive(victim)) {
            BrolyZHeavy215.release(l2);
            return;
        }
        double d2 = Math.max(0.0, Math.min(1.0, (double)(l2 - impactAt) / 353.0));
        double d3 = 4.0 * d2 * (1.0 - d2);
        int n2 = victimFromX + (int)Math.round((double)(landingX - victimFromX) * d2);
        int n3 = victimFromY + (int)Math.round((double)(landingY - victimFromY) * d2 - 35.0 * d3);
        BrolyZHeavy215.stun(l2);
        BrolyZHeavy215.position(victim, n2, n3);
        if (d2 >= 1.0) {
            BrolyZHeavy215.position(victim, landingX, landingY);
            BrolyZHeavy215.emit(0, landingX, landingY, l2);
            BrolyZHeavy215.release(l2);
        }
    }

    private static void onFrame(c_0 c_02, c_0 c_03, int n2, long l2) {
        if (move == 0 && n2 == 2) {
            BrolyZHeavy215.teleport(c_02, c_03);
        }
        if (move == 2 && n2 == 1) {
            BrolyZHeavy215.emit(0, bossX - face * 17, bossY, l2);
        }
        if (move == 2 && n2 == 3) {
            BrolyZHeavy215.strike(c_03, l2);
        }
        if (move == 1 && n2 == 4) {
            BrolyZHeavy215.strike(c_03, l2);
        }
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, boolean bl2) {
        if (!(ba.pU == 215 && BrolyZWorldBoss215.isBossActor(c_02) && BrolyZHeavy215.alive(c_02) && BrolyZIntro215.isFinished())) {
            BrolyZHeavy215.reset();
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyZHeavy215.reset();
        }
        if (move >= 0) {
            if (!BrolyZHeavy215.alive(c_03) || victim != null && victim != c_03) {
                BrolyZHeavy215.finish(l2);
                return false;
            }
            if (move == 1) {
                BrolyZHeavy215.updatePunchX(c_02, l2);
            }
            int n5 = move;
            int n6 = BrolyZHeavy215.frameAt(n5, l2 - started);
            while (frame < n6 && frame < VISIBLE[n5] - 1) {
                BrolyZHeavy215.onFrame(c_02, c_03, ++frame, l2);
                if (move == n5) continue;
            }
            if (n5 == 0 && move == 0 && n6 >= VISIBLE[0]) {
                BrolyZHeavy215.beginPunch(c_02, c_03, l2);
            }
            BrolyZHeavy215.updateKnockback(l2);
            if (move != 0 && BrolyZHeavy215.frameAt(move, l2 - started) >= VISIBLE[move] && victim == null) {
                BrolyZHeavy215.finish(l2);
            }
            return move >= 0;
        }
        if (!bl2 && queued > 0 && BrolyZHeavy215.alive(c_03)) {
            int n7 = DH23Access.x(c_03) - n2;
            int n8 = DH23Access.ypos(c_03) - n3;
            if (Math.abs(n7) <= 55 && Math.abs(n8) <= 57 && n7 * n4 >= -12) {
                if (nextGroundVariant == 1 && !BrolyZKiEnergy215.spend(BrolyZKiEnergy215.teleportCost())) {
                    return false;
                }
                BrolyZHeavy215.begin(c_02, c_03, l2, n2, n3, n4);
                return true;
            }
        }
        return false;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && owner == c_02 && move >= 0;
    }

    private static String path(String string, String string2, int n2) {
        return "/brolyz215/" + string + "/" + string2 + "/frame_" + (n2 < 10 ? "00" : "0") + n2 + ".png";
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
                imageArray[n2][n4] = Image.createImage((String)BrolyZHeavy215.path(string, string2, n4));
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
        if (q_02 == null || !BrolyZHeavy215.activeFor(c_02)) {
            return false;
        }
        int n2 = Math.max(0, Math.min(VISIBLE[move] - 1, frame));
        Image image = BrolyZHeavy215.load(FRAMES, move, VISIBLE[move], "player", NAMES[move], n2);
        BrolyZHeavy215.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), OX[move][n2], OY[move][n2], face);
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02) {
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        long l2 = System.currentTimeMillis();
        for (int i = 0; i < 8; ++i) {
            if (fxTime[i] <= 0L) continue;
            int n2 = fxType[i];
            int n3 = (int)((l2 - fxTime[i]) * (long)FX_FPS[n2] / 1000L);
            if (n3 < 0 || n3 >= FX_LENGTH[n2]) {
                BrolyZHeavy215.fxTime[i] = 0L;
                continue;
            }
            Image image = BrolyZHeavy215.load(FX_IMAGES, n2, FX_LENGTH[n2], "effects", FX_NAME[n2], n3);
            BrolyZHeavy215.draw(q_02, image, fxX[i], fxY[i], FX_OX[n2][n3], FX_OY[n2][n3], fxFace[i]);
        }
    }

    public static int frameAtForTest(int n2, long l2) {
        return BrolyZHeavy215.frameAt(n2, l2);
    }

    public static int frameCountForTest(int n2) {
        return VISIBLE[n2];
    }

    public static int timeOfForTest(int n2, int n3) {
        return BrolyZHeavy215.timeOf(n2, n3);
    }

    public static synchronized int pendingForTest() {
        return queued;
    }

    public static synchronized int nextVariantForTest() {
        return nextGroundVariant;
    }

    public static int knockDistanceForTest() {
        return 100;
    }

    public static long arcDurationForTest() {
        return 353L;
    }

    static {
        move = -1;
        frame = -1;
        face = 1;
    }
}

