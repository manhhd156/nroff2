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
import patch.BrolyZAerialBaixo215;
import patch.BrolyZChase215;
import patch.BrolyZDamage215;
import patch.BrolyZIntro215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;

public final class BrolyZAerialHeavy215 {
    private static final int MAP = 215;
    public static final int BAIXO = 0;
    public static final int AEREO = 1;
    public static final int VAR = 2;
    private static final int MAIN = 0;
    private static final int VAR_PT1 = 1;
    private static final int VAR_PT2 = 2;
    private static final int VAR_FINAL = 3;
    private static final String[] ANIM = new String[]{"Attack_Heavy_Aereo", "Attack_Heavy_Aereo_Var_Pt1", "Attack_Heavy_Aereo_Var_Pt2", "Attack_Heavy_Aereo_Var_Final"};
    private static final int[] FPS = new int[]{17, 15, 15, 15};
    private static final int[] COUNT = new int[]{8, 2, 2, 6};
    private static final int[][] HOLD = new int[][]{{1, 1, 1, 1, 1, 1, 1, 1}, {1, 1}, {1, 1}, {5, 1, 1, 1, 1, 1}};
    private static final int[][] OX = new int[][]{{20, 19, 23, 28, 31, 23, 22, 17}, {28, 27}, {31, 31}, {31, 29, 28, 17, 28, 25}};
    private static final int[][] OY = new int[][]{{69, 67, 63, 60, 61, 62, 64, 64}, {60, 55}, {55, 55}, {55, 67, 61, 64, 62, 66}};
    private static final Image[][] FRAMES = new Image[4][];
    private static final String[] FX = new String[]{"Hit3", "Queda"};
    private static final int[] FX_FPS = new int[]{18, 17};
    private static final int[] FX_COUNT = new int[]{6, 6};
    private static final int[][] FX_OX = new int[][]{{31, 36, 37, 45, 47, 48}, {59, 59, 59, 59, 59, 59}};
    private static final int[][] FX_OY = new int[][]{{30, 36, 40, 47, 49, 52}, {28, 28, 28, 28, 28, 28}};
    private static final Image[][] FX_IMAGES = new Image[2][];
    private static final int FX_SLOTS = 6;
    private static final int[] fxKind = new int[6];
    private static final int[] fxX = new int[6];
    private static final int[] fxY = new int[6];
    private static final int[] fxFace = new int[6];
    private static final long[] fxAt = new long[6];
    private static int fxCursor;
    private static c_0 owner;
    private static c_0 victim;
    private static int phase;
    private static int frame;
    private static int variant;
    private static int lastVariant;
    private static int face;
    private static int bossX;
    private static int bossY;
    private static int startX;
    private static int startY;
    private static long started;
    private static long sequenceStarted;
    private static int pt2Cycles;
    private static boolean hitDone;
    private static int fromX;
    private static int fromY;
    private static int toX;
    private static int toY;
    private static int collisionFloor;
    private static long impactAt;
    private static long arcDuration;
    private static long priorStun;
    private static int observedLights;
    private static int airStreak;
    private static int pending;
    private static int randomState;
    private static Field nativeX;
    private static Field nativeY;
    private static Field stunUntil;

    private BrolyZAerialHeavy215() {
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    public static synchronized void observeAirLightCount(int n2) {
        if (n2 < observedLights) {
            observedLights = n2;
            airStreak = 0;
            pending = 0;
        }
        while (observedLights < n2) {
            ++observedLights;
            if (++airStreak < 6) continue;
            airStreak = 0;
            pending = 1;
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
            if (nativeX == null) {
                nativeX = BrolyZAerialHeavy215.intField("g");
            }
            if (nativeY == null) {
                nativeY = BrolyZAerialHeavy215.intField("h");
            }
            if (nativeX != null) {
                nativeX.setInt(c_02, n2);
            }
            if (nativeY != null) {
                nativeY.setInt(c_02, n3);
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
            Field field = BrolyZAerialHeavy215.stunField();
            if (field != null) {
                field.setLong(victim, Math.max(field.getLong(victim), l2 + 180L));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void release(long l2) {
        if (victim != null) {
            try {
                Field field = BrolyZAerialHeavy215.stunField();
                if (field != null) {
                    field.setLong(victim, Math.max(priorStun, l2));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        victim = null;
    }

    public static synchronized void reset() {
        BrolyZAerialHeavy215.release(System.currentTimeMillis());
        owner = null;
        phase = -1;
        frame = -1;
        variant = -1;
        lastVariant = -1;
        pending = 0;
        observedLights = 0;
        airStreak = 0;
        hitDone = false;
        pt2Cycles = 0;
        for (int i = 0; i < 6; ++i) {
            BrolyZAerialHeavy215.fxAt[i] = 0L;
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
        for (int i = 0; i < COUNT[n2]; ++i) {
            if (l2 >= (long)BrolyZAerialHeavy215.timeOf(n2, i + 1)) continue;
            return i;
        }
        return COUNT[n2];
    }

    private static int clampX(int n2) {
        return Math.max(34, Math.min(Math.max(34, ba.pM - 34), n2));
    }

    private static double smooth(double d2) {
        d2 = Math.max(0.0, Math.min(1.0, d2));
        return d2 * d2 * (3.0 - 2.0 * d2);
    }

    private static void emit(int n2, int n3, int n4, long l2) {
        int n5 = fxCursor++ % 6;
        BrolyZAerialHeavy215.fxKind[n5] = n2;
        BrolyZAerialHeavy215.fxX[n5] = n3;
        BrolyZAerialHeavy215.fxY[n5] = n4;
        BrolyZAerialHeavy215.fxFace[n5] = face;
        BrolyZAerialHeavy215.fxAt[n5] = l2;
    }

    public static int chooseForTest(int n2, int n3, int n4) {
        int[] nArray;
        if (n3 == 0) {
            int[] nArray2 = new int[3];
            nArray2[0] = 5;
            nArray2[1] = 2;
            nArray = nArray2;
            nArray2[2] = 2;
        } else if (n3 == 1) {
            int[] nArray3 = new int[3];
            nArray3[0] = 2;
            nArray3[1] = 5;
            nArray = nArray3;
            nArray3[2] = 3;
        } else {
            int[] nArray4 = new int[3];
            nArray4[0] = 2;
            nArray4[1] = 3;
            nArray = nArray4;
            nArray4[2] = 5;
        }
        int[] nArray5 = nArray;
        if (n2 >= 0 && n2 <= 2) {
            nArray5[n2] = 0;
        }
        int n5 = nArray5[0] + nArray5[1] + nArray5[2];
        int n6 = (n4 & Integer.MAX_VALUE) % n5;
        for (int i = 0; i < nArray5.length; ++i) {
            if (n6 < nArray5[i]) {
                return i;
            }
            n6 -= nArray5[i];
        }
        return 2;
    }

    private static void enter(int n2, long l2) {
        phase = n2;
        frame = -1;
        started = l2;
    }

    private static void start(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, int n5) {
        owner = c_02;
        startX = bossX = n2;
        startY = bossY = n3;
        int n6 = DH23Access.x(c_03) - n2;
        face = n6 < 0 ? -1 : (n6 > 0 ? 1 : n4);
        variant = n5;
        lastVariant = n5;
        pending = 0;
        pt2Cycles = 0;
        hitDone = false;
        sequenceStarted = l2;
        victim = null;
        BrolyZAerialHeavy215.enter(n5 == 1 ? 0 : 1, l2);
    }

    private static void approach(c_0 c_02, c_0 c_03, long l2) {
        double d2;
        if (!BrolyZAerialHeavy215.alive(c_03) || hitDone) {
            return;
        }
        int n2 = DH23Access.x(c_03) - face * 24;
        int n3 = DH23Access.ypos(c_03) + 3;
        if (variant == 1) {
            d2 = (double)(l2 - sequenceStarted) / (double)Math.max(1, BrolyZAerialHeavy215.timeOf(0, 4));
        } else {
            int n4 = BrolyZAerialHeavy215.timeOf(1, 2) + 2 * BrolyZAerialHeavy215.timeOf(2, 2);
            d2 = (double)(l2 - sequenceStarted) / (double)Math.max(1, n4);
        }
        double d3 = BrolyZAerialHeavy215.smooth(d2);
        int n5 = startX + (int)Math.round((double)(n2 - startX) * d3);
        int n6 = startY + (int)Math.round((double)(n3 - startY) * d3);
        BrolyZChase215.setAerialAttackFeet(c_02, n5, n6);
        bossX = BrolyZChase215.x(c_02);
        bossY = BrolyZChase215.y(c_02);
    }

    private static void strike(c_0 c_02, long l2) {
        if (hitDone) {
            return;
        }
        hitDone = true;
        if (!BrolyZAerialHeavy215.alive(c_02)) {
            return;
        }
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        if (Math.abs(n2 - bossX) > 51 || Math.abs(n3 - bossY) > 52 || (n2 - bossX) * face < -12) {
            return;
        }
        victim = c_02;
        fromX = n2;
        fromY = n3;
        toX = BrolyZAerialHeavy215.clampX(n2 + face * 100);
        collisionFloor = BrolyZChase215.floorBelowAerialAttack(toX, n3);
        toY = collisionFloor >= n3 && collisionFloor - n3 <= 42 ? collisionFloor : (collisionFloor >= n3 ? Math.min(n3 + 24, collisionFloor) : n3);
        impactAt = l2;
        arcDuration = variant == 1 ? (long)(BrolyZAerialHeavy215.timeOf(0, 8) - BrolyZAerialHeavy215.timeOf(0, 4)) : (long)(BrolyZAerialHeavy215.timeOf(3, 6) - BrolyZAerialHeavy215.timeOf(3, 0));
        try {
            Field field = BrolyZAerialHeavy215.stunField();
            priorStun = field == null ? 0L : field.getLong(victim);
        }
        catch (Throwable throwable) {
            priorStun = 0L;
        }
        BrolyZAerialHeavy215.stun(l2);
        if (variant == 2) {
            BrolyZDamage215.heavy(c_02);
        } else {
            BrolyZDamage215.heavy(c_02);
        }
        BrolyZKiEnergy215.physicalContact();
        BrolyZAerialHeavy215.emit(0, n2, n3 - 24, l2);
    }

    private static void updateArc(long l2) {
        if (victim == null) {
            return;
        }
        if (!BrolyZAerialHeavy215.alive(victim)) {
            BrolyZAerialHeavy215.release(l2);
            return;
        }
        double d2 = Math.max(0.0, Math.min(1.0, (double)(l2 - impactAt) / (double)Math.max(1L, arcDuration)));
        double d3 = BrolyZAerialHeavy215.smooth(d2);
        int n2 = fromX + (int)Math.round((double)(toX - fromX) * d3);
        int n3 = fromY + (int)Math.round((double)(toY - fromY) * d3 - 96.0 * d2 * (1.0 - d2));
        BrolyZAerialHeavy215.stun(l2);
        BrolyZAerialHeavy215.position(victim, n2, n3);
        if (d2 >= 1.0) {
            BrolyZAerialHeavy215.position(victim, toX, toY);
            if (toY == collisionFloor) {
                BrolyZAerialHeavy215.emit(1, toX, toY, l2);
            }
            BrolyZAerialHeavy215.release(l2);
        }
    }

    private static void onFrame(c_0 c_02, int n2, long l2) {
        if (phase == 0 && n2 == 4) {
            BrolyZAerialHeavy215.strike(c_02, l2);
        } else if (phase == 3 && n2 == 0) {
            BrolyZAerialHeavy215.strike(c_02, l2);
        }
    }

    private static void finish(long l2) {
        BrolyZAerialHeavy215.release(l2);
        phase = -1;
        frame = -1;
        variant = -1;
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, boolean bl2, boolean bl3) {
        int n5;
        int n6;
        if (!(ba.pU == 215 && BrolyZWorldBoss215.isBossActor(c_02) && BrolyZAerialHeavy215.alive(c_02) && BrolyZIntro215.isFinished())) {
            BrolyZAerialHeavy215.reset();
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyZAerialHeavy215.reset();
        }
        if (phase >= 0) {
            if (!BrolyZAerialHeavy215.alive(c_03) || victim != null && victim != c_03) {
                BrolyZAerialHeavy215.finish(l2);
                return false;
            }
            BrolyZAerialHeavy215.approach(c_02, c_03, l2);
            int n7 = phase;
            int n8 = BrolyZAerialHeavy215.frameAt(n7, l2 - started);
            while (frame < n8 && frame < COUNT[n7] - 1) {
                BrolyZAerialHeavy215.onFrame(c_03, ++frame, l2);
            }
            BrolyZAerialHeavy215.updateArc(l2);
            if (n8 >= COUNT[n7]) {
                if (n7 == 1) {
                    BrolyZAerialHeavy215.enter(2, l2);
                } else if (n7 == 2 && ++pt2Cycles < 2) {
                    BrolyZAerialHeavy215.enter(2, l2);
                } else if (n7 == 2) {
                    BrolyZAerialHeavy215.enter(3, l2);
                } else if (victim == null) {
                    BrolyZAerialHeavy215.finish(l2);
                }
            }
            return phase >= 0;
        }
        if (pending == 0 || !bl2 || !bl3 || !BrolyZAerialHeavy215.alive(c_03) || BrolyZAerialBaixo215.activeFor(c_02)) {
            return false;
        }
        int n9 = DH23Access.x(c_03) - n2;
        int n10 = DH23Access.ypos(c_03) - n3;
        if (Math.abs(n9) > 55 || Math.abs(n10) > 58) {
            return false;
        }
        int n11 = BrolyZChase215.floorBelowAerialAttack(DH23Access.x(c_03), DH23Access.ypos(c_03)) - DH23Access.ypos(c_03);
        if (n11 < 45) {
            return false;
        }
        int n12 = n10 > 18 ? 0 : (Math.abs(n9) <= 26 ? 2 : 1);
        randomState ^= randomState << 13;
        randomState ^= randomState >>> 17;
        if ((n6 = BrolyZAerialHeavy215.chooseForTest(lastVariant, n12, n5 = (randomState ^= randomState << 5) & Integer.MAX_VALUE)) == 0) {
            if (!BrolyZAerialBaixo215.startSelected(c_02, c_03, l2, n2, n3, n4)) {
                return false;
            }
            pending = 0;
            lastVariant = 0;
        } else {
            BrolyZAerialHeavy215.start(c_02, c_03, l2, n2, n3, n4, n6);
        }
        return true;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && owner == c_02 && phase >= 0;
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
                imageArray[n2][n4] = Image.createImage((String)BrolyZAerialHeavy215.path(string, string2, n4));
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
        if (q_02 == null || !BrolyZAerialHeavy215.activeFor(c_02)) {
            return false;
        }
        int n2 = Math.max(0, Math.min(COUNT[phase] - 1, frame));
        Image image = BrolyZAerialHeavy215.load(FRAMES, phase, COUNT[phase], "player", ANIM[phase], n2);
        BrolyZAerialHeavy215.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), OX[phase][n2], OY[phase][n2], face);
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02) {
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        long l2 = System.currentTimeMillis();
        for (int i = 0; i < 6; ++i) {
            if (fxAt[i] == 0L) continue;
            int n2 = fxKind[i];
            int n3 = (int)((l2 - fxAt[i]) * (long)FX_FPS[n2] / 1000L);
            if (n3 < 0 || n3 >= FX_COUNT[n2]) {
                BrolyZAerialHeavy215.fxAt[i] = 0L;
                continue;
            }
            Image image = BrolyZAerialHeavy215.load(FX_IMAGES, n2, FX_COUNT[n2], "effects", FX[n2], n3);
            BrolyZAerialHeavy215.draw(q_02, image, fxX[i], fxY[i], FX_OX[n2][n3], FX_OY[n2][n3], fxFace[i]);
        }
    }

    public static int frameCountForTest(int n2) {
        return COUNT[n2];
    }

    public static int frameAtForTest(int n2, long l2) {
        return BrolyZAerialHeavy215.frameAt(n2, l2);
    }

    public static int timeOfForTest(int n2, int n3) {
        return BrolyZAerialHeavy215.timeOf(n2, n3);
    }

    public static synchronized int pendingForTest() {
        return pending;
    }

    public static synchronized int lastVariantForTest() {
        return lastVariant;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    public static int knockbackForTest() {
        return 100;
    }

    static {
        phase = -1;
        frame = -1;
        variant = -1;
        lastVariant = -1;
        face = 1;
        randomState = (int)System.currentTimeMillis();
    }
}

