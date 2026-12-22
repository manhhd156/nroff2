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

public final class BrolyZAerialBaixo215 {
    private static final int MAP = 215;
    private static final int TELE_UP = 0;
    private static final int BAIXO = 1;
    private static final int TELE_DOWN = 2;
    private static final int[] FPS = new int[]{18, 17, 18};
    private static final int[] COUNT = new int[]{4, 8, 4};
    private static final String[] NAMES = new String[]{"Teletransporte_Chao", "Attack_Heavy_Aereo_Baixo", "Teletransporte_Chao"};
    private static final int[][] HOLD = new int[][]{{1, 1, 1, 1}, {1, 2, 1, 1, 1, 1, 2, 1}, {1, 1, 1, 1}};
    private static final int[][] OX = new int[][]{{24, 24, 22, 17}, {28, 26, 28, 30, 34, 32, 31, 28}, {24, 24, 22, 17}};
    private static final int[][] OY = new int[][]{{68, 68, 57, 58}, {62, 61, 61, 74, 94, 75, 74, 76}, {68, 68, 57, 58}};
    private static final Image[][] FRAMES = new Image[3][];
    private static final int AIR_LIGHTS_PER_HEAVY = 6;
    private static final int ABOVE_TARGET = 90;
    private static final int CONTACT_ABOVE = 28;
    private static final int RETURN_DISTANCE = 28;
    private static final String[] FX = new String[]{"Hit3", "Queda", "Rochas"};
    private static final int[] FX_FPS = new int[]{18, 17, 18};
    private static final int[] FX_COUNT = new int[]{6, 6, 18};
    private static final int[][] FX_OX = new int[][]{{31, 36, 37, 45, 47, 48}, {59, 59, 59, 59, 59, 59}, {20, 21, 18, 19, 17, 19, 22, 24, 27, 24, 25, 21, 18, 18, 15, 13, 34, 34}};
    private static final int[][] FX_OY = new int[][]{{30, 36, 40, 47, 49, 52}, {28, 28, 28, 28, 28, 28}, {7, 16, 19, 26, 33, 43, 50, 50, 53, 53, 48, 44, 40, 37, 35, 33, 72, 72}};
    private static final Image[][] FX_FRAMES = new Image[3][];
    private static final int FX_SLOTS = 8;
    private static final int[] fxType = new int[8];
    private static final int[] fxX = new int[8];
    private static final int[] fxY = new int[8];
    private static final int[] fxFace = new int[8];
    private static final long[] fxAt = new long[8];
    private static int fxCursor;
    private static c_0 owner;
    private static c_0 victim;
    private static int phase;
    private static int frame;
    private static int bossX;
    private static int bossY;
    private static int face;
    private static long started;
    private static int observedAirLights;
    private static int airStreak;
    private static int pending;
    private static boolean upMoved;
    private static boolean downMoved;
    private static boolean hitChecked;
    private static boolean landed;
    private static int fallX;
    private static int fallFromY;
    private static int floorY;
    private static long impactAt;
    private static int kickFromX;
    private static int kickFromY;
    private static long previousStun;
    private static Field nativeX;
    private static Field nativeY;
    private static Field stunUntil;

    private BrolyZAerialBaixo215() {
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    public static synchronized void observeAirLightCount(int n2) {
        if (n2 < observedAirLights) {
            observedAirLights = n2;
            airStreak = 0;
            pending = 0;
        }
        while (observedAirLights < n2) {
            ++observedAirLights;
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
                nativeX = BrolyZAerialBaixo215.intField("g");
            }
            if (nativeY == null) {
                nativeY = BrolyZAerialBaixo215.intField("h");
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
            Field field = BrolyZAerialBaixo215.stunField();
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
                Field field = BrolyZAerialBaixo215.stunField();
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
        BrolyZAerialBaixo215.release(System.currentTimeMillis());
        owner = null;
        phase = -1;
        frame = -1;
        started = 0L;
        face = 1;
        observedAirLights = 0;
        airStreak = 0;
        pending = 0;
        upMoved = false;
        downMoved = false;
        hitChecked = false;
        landed = false;
        impactAt = 0L;
        for (int i = 0; i < 8; ++i) {
            BrolyZAerialBaixo215.fxAt[i] = 0L;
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
            if (l2 >= (long)BrolyZAerialBaixo215.timeOf(n2, i + 1)) continue;
            return i;
        }
        return COUNT[n2];
    }

    private static void emit(int n2, int n3, int n4, long l2) {
        int n5 = fxCursor++ % 8;
        BrolyZAerialBaixo215.fxType[n5] = n2;
        BrolyZAerialBaixo215.fxX[n5] = n3;
        BrolyZAerialBaixo215.fxY[n5] = n4;
        BrolyZAerialBaixo215.fxFace[n5] = face;
        BrolyZAerialBaixo215.fxAt[n5] = l2;
    }

    private static void setBoss(c_0 c_02, int n2, int n3) {
        BrolyZChase215.setAerialAttackFeet(c_02, n2, n3);
        bossX = BrolyZChase215.x(c_02);
        bossY = BrolyZChase215.y(c_02);
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4) {
        owner = c_02;
        bossX = n2;
        bossY = n3;
        int n5 = DH23Access.x(c_03) - n2;
        face = n5 == 0 ? n4 : (n5 > 0 ? 1 : -1);
        phase = 0;
        frame = -1;
        started = l2;
        pending = 0;
        upMoved = false;
        downMoved = false;
        hitChecked = false;
        landed = false;
        victim = null;
    }

    public static synchronized boolean startSelected(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4) {
        if (!(phase < 0 && ba.pU == 215 && BrolyZAerialBaixo215.alive(c_02) && BrolyZAerialBaixo215.alive(c_03) && BrolyZWorldBoss215.isBossActor(c_02) && BrolyZIntro215.isFinished())) {
            return false;
        }
        int n5 = DH23Access.x(c_03) - n2;
        int n6 = DH23Access.ypos(c_03) - n3;
        if (Math.abs(n5) > 55 || Math.abs(n6) > 58) {
            return false;
        }
        if (BrolyZChase215.floorBelowAerialAttack(DH23Access.x(c_03), DH23Access.ypos(c_03)) - DH23Access.ypos(c_03) < 45) {
            return false;
        }
        if (!BrolyZKiEnergy215.spend(2 * BrolyZKiEnergy215.teleportCost())) {
            return false;
        }
        BrolyZAerialBaixo215.begin(c_02, c_03, l2, n2, n3, n4);
        return true;
    }

    private static void teleportUp(c_0 c_02, c_0 c_03) {
        if (upMoved) {
            return;
        }
        upMoved = true;
        if (!BrolyZAerialBaixo215.alive(c_03)) {
            return;
        }
        int n2 = DH23Access.x(c_03);
        int n3 = Math.max(75, DH23Access.ypos(c_03) - 90);
        BrolyZAerialBaixo215.setBoss(c_02, n2, n3);
    }

    private static void beginKick(long l2) {
        phase = 1;
        frame = -1;
        started = l2;
        kickFromX = bossX;
        kickFromY = bossY;
    }

    private static void approach(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        int n3 = BrolyZAerialBaixo215.timeOf(1, 2);
        double d2 = (double)(l2 - started - (long)n3) / (double)((n2 = BrolyZAerialBaixo215.timeOf(1, 4)) - n3);
        if (d2 < 0.0) {
            d2 = 0.0;
        }
        if (d2 > 1.0) {
            d2 = 1.0;
        }
        double d3 = d2 * d2 * (3.0 - 2.0 * d2);
        int n4 = DH23Access.x(c_03);
        int n5 = DH23Access.ypos(c_03) - 28;
        BrolyZAerialBaixo215.setBoss(c_02, kickFromX + (int)Math.round((double)(n4 - kickFromX) * d3), kickFromY + (int)Math.round((double)(n5 - kickFromY) * d3));
    }

    private static void strike(c_0 c_02, long l2) {
        if (hitChecked) {
            return;
        }
        hitChecked = true;
        if (!BrolyZAerialBaixo215.alive(c_02)) {
            return;
        }
        int n2 = DH23Access.x(c_02) - bossX;
        int n3 = DH23Access.ypos(c_02) - bossY;
        if (Math.abs(n2) > 44 || n3 < -15 || n3 > 69) {
            return;
        }
        victim = c_02;
        fallX = DH23Access.x(c_02);
        floorY = BrolyZChase215.floorBelowAerialAttack(fallX, fallFromY = DH23Access.ypos(c_02));
        if (floorY < fallFromY) {
            floorY = fallFromY;
        }
        try {
            Field field = BrolyZAerialBaixo215.stunField();
            previousStun = field == null ? 0L : field.getLong(victim);
        }
        catch (Throwable throwable) {
            previousStun = 0L;
        }
        impactAt = started + (long)BrolyZAerialBaixo215.timeOf(1, 4);
        BrolyZAerialBaixo215.stun(l2);
        BrolyZDamage215.heavy(c_02);
        BrolyZKiEnergy215.physicalContact();
        BrolyZAerialBaixo215.emit(0, fallX, fallFromY - 25, l2);
    }

    private static int fallPosition(int n2, int n3, double d2) {
        double d3 = Math.max(0.0, Math.min(1.0, d2));
        return n2 + (int)Math.round((double)(n3 - n2) * d3 * d3);
    }

    private static void updateFall(long l2) {
        if (victim == null || landed) {
            return;
        }
        if (!BrolyZAerialBaixo215.alive(victim)) {
            BrolyZAerialBaixo215.release(l2);
            landed = true;
            return;
        }
        long l3 = BrolyZAerialBaixo215.timeOf(1, COUNT[1]) - BrolyZAerialBaixo215.timeOf(1, 4);
        double d2 = Math.max(0.0, Math.min(1.0, (double)(l2 - impactAt) / (double)l3));
        int n2 = BrolyZAerialBaixo215.fallPosition(fallFromY, floorY, d2);
        BrolyZAerialBaixo215.stun(l2);
        BrolyZAerialBaixo215.position(victim, fallX, n2);
        if (d2 >= 1.0) {
            BrolyZAerialBaixo215.position(victim, fallX, floorY);
            landed = true;
            BrolyZAerialBaixo215.emit(1, fallX, floorY, l2);
            BrolyZAerialBaixo215.emit(2, fallX, floorY, l2);
        }
    }

    private static void beginReturnTeleport(long l2) {
        phase = 2;
        frame = -1;
        started = l2;
        downMoved = false;
    }

    private static void teleportDown(c_0 c_02, c_0 c_03) {
        if (downMoved) {
            return;
        }
        downMoved = true;
        int n2 = BrolyZAerialBaixo215.alive(c_03) ? DH23Access.x(c_03) : bossX;
        int n3 = landed && victim != null ? floorY : BrolyZChase215.floorBelowAerialAttack(n2, bossY);
        int n4 = n2 - face * 28;
        int n5 = BrolyZChase215.floorBelowAerialAttack(n4, n3);
        BrolyZAerialBaixo215.setBoss(c_02, n4, n5);
    }

    private static void finish(c_0 c_02, long l2) {
        BrolyZAerialBaixo215.release(l2);
        phase = -1;
        frame = -1;
        BrolyZChase215.endAerialAttackOnGround(c_02, l2);
    }

    private static void onFrame(c_0 c_02, c_0 c_03, int n2, long l2) {
        if (phase == 0 && n2 == 2) {
            BrolyZAerialBaixo215.teleportUp(c_02, c_03);
        }
        if (phase == 1 && n2 == 4) {
            BrolyZAerialBaixo215.strike(c_03, l2);
        }
        if (phase == 2 && n2 == 2) {
            BrolyZAerialBaixo215.teleportDown(c_02, c_03);
        }
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, boolean bl2, boolean bl3) {
        if (!(ba.pU == 215 && BrolyZWorldBoss215.isBossActor(c_02) && BrolyZAerialBaixo215.alive(c_02) && BrolyZIntro215.isFinished())) {
            BrolyZAerialBaixo215.reset();
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyZAerialBaixo215.reset();
        }
        if (phase >= 0) {
            if (!BrolyZAerialBaixo215.alive(c_03) || victim != null && victim != c_03) {
                BrolyZAerialBaixo215.finish(c_02, l2);
                return false;
            }
            if (phase == 1) {
                BrolyZAerialBaixo215.approach(c_02, c_03, l2);
            }
            int n5 = phase;
            int n6 = BrolyZAerialBaixo215.frameAt(n5, l2 - started);
            while (frame < n6 && frame < COUNT[n5] - 1) {
                BrolyZAerialBaixo215.onFrame(c_02, c_03, ++frame, l2);
                if (n5 == phase) continue;
            }
            if (phase == 1) {
                BrolyZAerialBaixo215.updateFall(l2);
            }
            if (victim != null && landed) {
                BrolyZAerialBaixo215.stun(l2);
                BrolyZAerialBaixo215.position(victim, fallX, floorY);
            }
            if (n5 == 0 && phase == 0 && n6 >= COUNT[0]) {
                BrolyZAerialBaixo215.beginKick(l2);
            } else if (n5 == 1 && phase == 1 && n6 >= COUNT[1] && (victim == null || landed)) {
                BrolyZAerialBaixo215.beginReturnTeleport(l2);
            } else if (n5 == 2 && phase == 2 && n6 >= COUNT[2]) {
                BrolyZAerialBaixo215.finish(c_02, l2);
            }
            return phase >= 0;
        }
        if (!(bl2 && bl3 && pending != 0 && BrolyZAerialBaixo215.alive(c_03))) {
            return false;
        }
        int n7 = DH23Access.x(c_03) - n2;
        int n8 = DH23Access.ypos(c_03) - n3;
        if (Math.abs(n7) > 55 || Math.abs(n8) > 58) {
            return false;
        }
        if (BrolyZChase215.floorBelowAerialAttack(DH23Access.x(c_03), DH23Access.ypos(c_03)) - DH23Access.ypos(c_03) < 45) {
            return false;
        }
        if (!BrolyZKiEnergy215.spend(2 * BrolyZKiEnergy215.teleportCost())) {
            return false;
        }
        BrolyZAerialBaixo215.begin(c_02, c_03, l2, n2, n3, n4);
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
                imageArray[n2][n4] = Image.createImage((String)BrolyZAerialBaixo215.path(string, string2, n4));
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
        if (q_02 == null || !BrolyZAerialBaixo215.activeFor(c_02)) {
            return false;
        }
        int n2 = Math.max(0, Math.min(COUNT[phase] - 1, frame));
        Image image = BrolyZAerialBaixo215.load(FRAMES, phase, COUNT[phase], "player", NAMES[phase], n2);
        BrolyZAerialBaixo215.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), OX[phase][n2], OY[phase][n2], face);
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02) {
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        long l2 = System.currentTimeMillis();
        for (int i = 0; i < 8; ++i) {
            if (fxAt[i] == 0L) continue;
            int n2 = fxType[i];
            int n3 = (int)((l2 - fxAt[i]) * (long)FX_FPS[n2] / 1000L);
            if (n3 < 0 || n3 >= FX_COUNT[n2]) {
                BrolyZAerialBaixo215.fxAt[i] = 0L;
                continue;
            }
            Image image = BrolyZAerialBaixo215.load(FX_FRAMES, n2, FX_COUNT[n2], "effects", FX[n2], n3);
            BrolyZAerialBaixo215.draw(q_02, image, fxX[i], fxY[i], FX_OX[n2][n3], FX_OY[n2][n3], fxFace[i]);
        }
    }

    public static int frameAtForTest(int n2, long l2) {
        return BrolyZAerialBaixo215.frameAt(n2, l2);
    }

    public static int timeOfForTest(int n2, int n3) {
        return BrolyZAerialBaixo215.timeOf(n2, n3);
    }

    public static int frameCountForTest(int n2) {
        return COUNT[n2];
    }

    public static synchronized int pendingForTest() {
        return pending;
    }

    public static int airLightThresholdForTest() {
        return 6;
    }

    public static int fallYForTest(int n2, int n3, double d2) {
        return BrolyZAerialBaixo215.fallPosition(n2, n3, d2);
    }

    static {
        phase = -1;
        frame = -1;
        face = 1;
    }
}

