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
import java.io.InputStream;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.GokuMuiCombatStats;
import patch.GokuUiBossBridge;
import patch.GokuUiFlight;
import patch.GokuUiHeavyCombat;
import patch.GokuUiLightCombat;
import patch.GokuUiMediumCombat;
import patch.GokuUiUltimateCinema;
import patch.GokuUiUltimateClock;
import patch.GokuUiZIntro;
import patch.SpecialPatchHooks;

public final class GokuUiUltimateCombat {
    private static final String[] NAMES = new String[]{"UltimateAttack2", "UltimateAttack2_Pt2", "UltimateAttack2_Pt3", "UltimateAttack2_Pt4", "UltimateAttack2_Pt5", "UltimateAttack2_Pt6", "UltimateAttack2_Final"};
    private static final int[] FPS = new int[]{15, 15, 15, 15, 15, 15, 12};
    private static final int[][] W = new int[][]{{30, 32, 38, 47, 56, 89, 91, 97, 91, 89, 91, 89, 91, 89, 94, 72, 56, 77}, {141, 136}, {148, 143}, {148, 148, 295, 255, 199, 199}, {44, 43, 34, 43, 50, 57, 55, 52, 35, 33, 33, 31, 31, 31, 37, 38, 47, 55, 52, 31, 32, 39}, {593, 592}, {441, 337, 146, 29, 37, 27, 27}};
    private static final int[][] H = new int[][]{{54, 56, 58, 65, 74, 83, 83, 83, 83, 83, 83, 83, 83, 83, 94, 96, 75, 61}, {71, 72}, {67, 72}, {67, 73, 55, 51, 3, 3}, {49, 43, 48, 51, 58, 122, 133, 149, 50, 51, 51, 46, 46, 46, 46, 46, 48, 47, 48, 46, 49, 50}, {507, 509}, {349, 257, 120, 44, 40, 51, 56}};
    private static final int[][] PX = new int[][]{{13, 14, 17, 21, 27, 45, 46, 47, 46, 45, 46, 45, 46, 45, 46, 36, 25, 36}, {105, 102}, {105, 100}, {105, 104, 236, 204, 159, 159}, {19, 19, 18, 18, 16, 16, 18, 21, 21, 19, 19, 15, 15, 15, 21, 22, 31, 39, 36, 15, 16, 20}, {36, 35}, {52, 61, 19, 12, 11, 10, 14}};
    private static final int[][] PY = new int[][]{{54, 55, 57, 64, 70, 76, 74, 76, 74, 76, 74, 76, 74, 76, 86, 87, 65, 50}, {60, 64}, {60, 64}, {60, 65, 49, 47, 19, 19}, {49, 43, 48, 51, 58, 122, 133, 149, 50, 51, 51, 46, 46, 46, 46, 46, 46, 46, 48, 46, 49, 50}, {463, 463}, {328, 229, 120, 44, 40, 51, 56}};
    private static final Image[][] CACHE = new Image[][]{new Image[18], new Image[2], new Image[2], new Image[6], new Image[22], new Image[2], new Image[7]};
    private static final Image[] TELE = new Image[4];
    private static final Image[] BACKUP = new Image[9];
    private static final String ROOT = "/x1/gokuui_z/ultimate2/frames/";
    private static final int TELE_STAGE = 0;
    private static final int BACKUP_STAGE = 8;
    private static final int TELE_TO_BEAM_STAGE = 9;
    private static final int PT5_PUNCH_DISTANCE = 22;
    private static final int PT6_BEAM_DISTANCE = 72;
    private static c_0 boss;
    private static c_0 target;
    private static int stage;
    private static int frame;
    private static int face;
    private static long nextFrameAt;
    private static long lastTick;
    private static long beamNextAt;
    private static boolean caught;
    private static boolean firstPassDone;
    private static boolean secondLift;
    private static boolean backupDone;
    private static boolean cut8;
    private static boolean cut19;
    private static int strikeStartX;
    private static int strikeTargetX;
    private static int strikeTargetY;
    private static int strikeEndX;
    private static int playerLockX;
    private static int playerLockY;
    private static int playerOriginalFootY;
    private static int ultimateStartingFootY;
    private static long lastStun;
    private static int beamTicks;
    private static final int[] DUR;
    private static byte[][] MASK;
    private static int[] MW;
    private static int[] MH;

    private GokuUiUltimateCombat() {
    }

    public static boolean active() {
        return stage >= 0;
    }

    public static void reset() {
        if (caught) {
            GokuUiUltimateCombat.release();
        }
        boss = null;
        target = null;
        stage = -1;
        frame = -1;
        firstPassDone = false;
        GokuUiUltimateCinema.reset();
        GokuUiUltimateClock.finish();
    }

    private static int dx(c_0 c_02) {
        return DH23Access.x(c_02);
    }

    private static int dy(c_0 c_02) {
        return DH23Access.ypos(c_02);
    }

    private static boolean living() {
        return boss != null && target != null && boss != target && DH23Access.hp(boss) > 0L && DH23Access.hp(target) > 0L;
    }

    private static void pos(c_0 c_02, int n2, int n3) {
        GokuUiBossBridge.put(c_02, n2, n3);
    }

    private static void placePlayer(int n2, int n3) {
        if (target == null) {
            return;
        }
        GokuUiBossBridge.put(target, n2, n3);
    }

    private static long until(c_0 c_02) {
        try {
            Field field = c_02.getClass().getDeclaredField("blackRoseStunUntil");
            field.setAccessible(true);
            return field.getLong(c_02);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static void stun(c_0 c_02, long l2) {
        try {
            Field field = c_02.getClass().getDeclaredField("blackRoseStunUntil");
            field.setAccessible(true);
            field.setLong(c_02, l2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void maintain() {
        if (!GokuUiUltimateCombat.shouldMaintainLivingTarget() || target == null) {
            return;
        }
        GokuUiUltimateCombat.placePlayer(playerLockX, playerLockY);
        GokuUiUltimateCombat.stun(target, System.currentTimeMillis() + 4000L);
    }

    private static void capture() {
        if (caught || !GokuUiUltimateCombat.living()) {
            return;
        }
        caught = true;
        lastStun = GokuUiUltimateCombat.until(target);
        playerLockX = GokuUiUltimateCombat.dx(target);
        playerOriginalFootY = GokuUiUltimateCombat.dy(target);
        playerLockY = playerOriginalFootY - 55;
        GokuUiUltimateCombat.maintain();
    }

    private static void release() {
        if (!caught) {
            return;
        }
        caught = false;
        if (target != null) {
            GokuUiUltimateCombat.stun(target, Math.max(lastStun, System.currentTimeMillis()));
        }
    }

    private static int sign(int n2) {
        return n2 < 0 ? -1 : 1;
    }

    private static boolean lightAtBoundary() {
        try {
            Field field = GokuUiLightCombat.class.getDeclaredField("cycle");
            field.setAccessible(true);
            return field.getInt(null) == 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean canStart(c_0 c_02, c_0 c_03) {
        return c_02 != null && c_03 != null && c_02 != c_03 && DH23Access.hp(c_02) > 0L && DH23Access.hp(c_03) > 0L && GokuUiUltimateClock.ready() && GokuUiZIntro.introCompleted() && !GokuUiZIntro.isLocked() && GokuUiFlight.modeForTest() == 0 && GokuUiLightCombat.activeKindForTest() < 0 && GokuUiUltimateCombat.lightAtBoundary() && !GokuUiMediumCombat.ownsTurn() && !GokuUiHeavyCombat.ownsTurn() && !SpecialPatchHooks.ownsTurn();
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (stage < 0) {
            if (!GokuUiUltimateCombat.canStart(c_02, c_03) || !GokuUiUltimateClock.begin(c_02, l2)) {
                return false;
            }
            boss = c_02;
            target = c_03;
            caught = false;
            lastStun = 0L;
            ultimateStartingFootY = GokuUiUltimateCombat.dy(c_02);
            playerOriginalFootY = GokuUiUltimateCombat.dy(c_03);
            strikeStartX = 0;
            cut8 = false;
            cut19 = false;
            secondLift = false;
            backupDone = false;
            GokuUiUltimateCombat.enter(0, l2);
            return true;
        }
        if (c_02 != boss || !GokuUiBossBridge.hasActor()) {
            GokuUiUltimateCombat.reset();
            return true;
        }
        GokuUiUltimateCombat.maintain();
        if (GokuUiUltimateCinema.active()) {
            if (GokuUiUltimateCinema.step(l2)) {
                lastTick = l2;
                return true;
            }
            nextFrameAt = l2;
            lastTick = l2;
            return true;
        }
        if (l2 >= nextFrameAt) {
            if (stage == 5 && frame == 8 && !cut8) {
                cut8 = true;
                GokuUiUltimateCinema.start(1, face, l2);
                return true;
            }
            if (stage == 5 && frame == 19 && !cut19) {
                cut19 = true;
                GokuUiUltimateCinema.start(2, face, l2);
                return true;
            }
            int n2 = GokuUiUltimateCombat.num();
            if (frame + 1 < n2) {
                ++frame;
                nextFrameAt = l2 + (long)GokuUiUltimateCombat.duration();
                GokuUiUltimateCombat.onFrame(l2);
            } else {
                GokuUiUltimateCombat.finishStage(l2);
            }
        }
        if (stage >= 0 && stage <= 4) {
            GokuUiUltimateCombat.flyPast(l2);
        }
        if (stage == 6) {
            GokuUiUltimateCombat.beamTick(l2);
        }
        GokuUiUltimateCombat.maintain();
        lastTick = l2;
        return true;
    }

    private static int num() {
        return stage == 0 || stage == 9 ? 4 : (stage == 8 ? 9 : CACHE[stage - 1].length);
    }

    private static int duration() {
        return stage == 0 || stage == 8 || stage == 9 ? 67 : DUR[stage - 1];
    }

    private static void enter(int n2, long l2) {
        stage = n2;
        frame = 0;
        nextFrameAt = l2 + (long)GokuUiUltimateCombat.duration();
        GokuUiUltimateCombat.onFrame(l2);
    }

    private static void onFrame(long l2) {
        int n2;
        int n3;
        if (stage == 0 && frame == 3) {
            int n4;
            n3 = GokuUiUltimateCombat.dx(target);
            int n5 = n3 + (n4 = (n2 = GokuUiUltimateCombat.dx(boss)) >= n3 ? 1 : -1) * 200;
            if (n5 < 28 || n5 > 932) {
                n5 = n3 - n4 * 200;
            }
            n5 = Math.max(28, Math.min(932, n5));
            GokuUiUltimateCombat.pos(boss, n5, GokuUiUltimateCombat.dy(boss));
            face = GokuUiUltimateCombat.sign(n3 - GokuUiUltimateCombat.dx(boss));
        }
        if (stage == 1 && frame == 17) {
            strikeStartX = GokuUiUltimateCombat.dx(boss);
            strikeTargetX = GokuUiUltimateCombat.dx(target);
            strikeTargetY = GokuUiUltimateCombat.dy(target);
            strikeEndX = Math.max(28, Math.min(932, strikeTargetX + face * 72));
        }
        if (stage == 9 && frame == 3) {
            GokuUiUltimateCombat.teleportPt5ToDistance(72);
        }
        if (stage == 8 && frame == 8) {
            n3 = GokuUiUltimateCombat.dx(target);
            n2 = GokuUiUltimateCombat.dy(target);
            GokuUiUltimateCombat.pos(boss, n3 + (GokuUiUltimateCombat.dx(boss) >= n3 ? 18 : -18), n2);
            face = GokuUiUltimateCombat.sign(n3 - GokuUiUltimateCombat.dx(boss));
            GokuUiUltimateCombat.capture();
        }
        if (stage == 5) {
            if (frame == 0) {
                GokuUiUltimateCombat.teleportPt5ToGround();
            }
            if (frame == 6 && caught && !secondLift) {
                secondLift = true;
                playerLockY -= 15;
                GokuUiUltimateCombat.maintain();
            }
        }
        if (stage == 6 && frame == 0) {
            beamTicks = 0;
            beamNextAt = l2 + 100L;
        }
    }

    private static void finishStage(long l2) {
        if (stage == 0) {
            GokuUiUltimateCombat.enter(1, l2);
            return;
        }
        if (stage == 1) {
            GokuUiUltimateCombat.enter(2, l2);
            return;
        }
        if (stage == 2) {
            GokuUiUltimateCombat.enter(3, l2);
            return;
        }
        if (stage == 3) {
            GokuUiUltimateCombat.enter(4, l2);
            return;
        }
        if (stage == 4) {
            if (!caught && !backupDone) {
                backupDone = true;
                GokuUiUltimateCombat.enter(8, l2);
                return;
            }
            GokuUiUltimateCombat.enter(5, l2);
            return;
        }
        if (stage == 8) {
            GokuUiUltimateCombat.enter(5, l2);
            return;
        }
        if (stage == 5) {
            GokuUiUltimateCombat.enter(9, l2);
            return;
        }
        if (stage == 9) {
            GokuUiUltimateCombat.enter(6, l2);
            return;
        }
        if (stage == 6) {
            GokuUiUltimateCombat.enter(7, l2);
            return;
        }
        if (stage == 7) {
            c_0 c_02 = boss;
            GokuUiUltimateCombat.release();
            boss = null;
            target = null;
            stage = -1;
            frame = -1;
            GokuUiUltimateClock.finish();
            if (c_02 != null && !GokuUiLightCombat.groundReady(c_02)) {
                GokuUiFlight.forceGroundLightLanding(c_02, l2);
            }
            return;
        }
    }

    private static void flyPast(long l2) {
        if (stage < 1 || stage > 4) {
            return;
        }
        if (stage == 1 && frame < 17) {
            return;
        }
        int n2 = stage == 1 ? 0 : (stage == 2 ? frame + 1 : (stage == 3 ? 3 + frame : 5 + Math.min(frame, 1)));
        float f = Math.min(1.0f, (float)(n2 + 1) / 7.0f);
        int n3 = strikeStartX + Math.round((float)(strikeEndX - strikeStartX) * f);
        int n4 = GokuUiUltimateCombat.dy(boss);
        int n5 = GokuUiUltimateCombat.dx(boss);
        GokuUiUltimateCombat.pos(boss, n3, n4);
        if (!caught) {
            int n6 = GokuUiUltimateCombat.dx(target);
            int n7 = GokuUiUltimateCombat.dy(target);
            if (Math.min(n5, n3) - 23 <= n6 && n6 <= Math.max(n5, n3) + 23 && Math.abs(n4 - n7) <= 54) {
                GokuUiUltimateCombat.capture();
            }
        }
    }

    private static boolean tileSolid(int n2, int n3) {
        if (n2 < 0 || n3 < 0 || n2 >= ba.pM || n3 >= ba.pN) {
            return true;
        }
        try {
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static boolean standingSpace(int n2, int n3) {
        for (int i = -8; i <= 8; i += 8) {
            for (int j = 4; j <= 60; j += 8) {
                if (!GokuUiUltimateCombat.tileSolid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return true;
    }

    private static int naturalFloor(int n2, int n3) {
        int n4 = Math.max(70, n3 - 70);
        int n5 = Math.min(ba.pN - 2, n3 + 96);
        for (int i = n4; i <= n5; ++i) {
            if (!GokuUiUltimateCombat.tileSolid(n2, i + 1) || GokuUiUltimateCombat.tileSolid(n2, i) || !GokuUiUltimateCombat.standingSpace(n2, i)) continue;
            return i;
        }
        return -1;
    }

    private static void teleportPt5ToGround() {
        GokuUiUltimateCombat.teleportPt5ToDistance(22);
    }

    private static void teleportPt5ToDistance(int n2) {
        int n3;
        int n4;
        int n5;
        if (boss == null || target == null) {
            return;
        }
        int n6 = caught ? playerLockX : GokuUiUltimateCombat.dx(target);
        int n7 = n6 + (n5 = GokuUiUltimateCombat.dx(boss) >= n6 ? 1 : -1) * n2;
        if (n7 < 28 || n7 > 932) {
            n7 = n6 - n5 * n2;
        }
        if ((n4 = GokuUiUltimateCombat.naturalFloor(n7 = Math.max(28, Math.min(932, n7)), n3 = caught ? playerOriginalFootY : GokuUiUltimateCombat.dy(target))) < 0) {
            block0: for (int i = 8; i <= 48 && n4 < 0; i += 8) {
                for (int j = -1; j <= 1; j += 2) {
                    int n8 = Math.max(28, Math.min(932, n7 + j * i));
                    int n9 = GokuUiUltimateCombat.naturalFloor(n8, n3);
                    if (n9 < 0) continue;
                    n7 = n8;
                    n4 = n9;
                    continue block0;
                }
            }
        }
        if (n4 < 0) {
            n4 = ultimateStartingFootY;
        }
        GokuUiUltimateCombat.pos(boss, n7, n4);
        face = GokuUiUltimateCombat.sign(n6 - n7);
    }

    private static byte[] mask(int n2) {
        if (MASK[n2] != null) {
            return MASK[n2];
        }
        try {
            int n3;
            int n4;
            InputStream inputStream = GokuUiUltimateCombat.class.getResourceAsStream("/x1/gokuui_z/ultimate2/mask" + n2 + ".bin");
            if (inputStream == null) {
                return null;
            }
            byte[] byArray = new byte[MW[n2] * MH[n2]];
            for (n3 = 0; n3 < byArray.length && (n4 = inputStream.read(byArray, n3, byArray.length - n3)) > 0; n3 += n4) {
            }
            inputStream.close();
            if (n3 == byArray.length) {
                GokuUiUltimateCombat.MASK[n2] = byArray;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return MASK[n2];
    }

    private static boolean beamOverlaps() {
        if (!GokuUiUltimateCombat.living()) {
            return false;
        }
        int n2 = Math.max(0, Math.min(1, frame));
        int n3 = W[5][n2];
        int n4 = H[5][n2];
        int n5 = PX[5][n2];
        int n6 = PY[5][n2];
        int n7 = GokuUiUltimateCombat.dx(boss);
        int n8 = GokuUiUltimateCombat.dy(boss);
        int n9 = GokuUiUltimateCombat.dx(target);
        int n10 = GokuUiUltimateCombat.dy(target);
        int n11 = n7 - (face > 0 ? n5 : n3 - n5);
        int n12 = n8 - n6;
        byte[] byArray = GokuUiUltimateCombat.mask(n2);
        if (byArray == null) {
            return false;
        }
        for (int i = n10 - 36; i <= n10 + 7; i += 7) {
            for (int j = n9 - 15; j <= n9 + 15; j += 6) {
                int n13 = face > 0 ? j - n11 : n3 - 1 - (j - n11);
                int n14 = i - n12;
                if (n13 < 0 || n14 < 0 || n13 >= n3 || n14 >= n4 || byArray[n14 / 4 * MW[n2] + n13 / 4] == 0) continue;
                return true;
            }
        }
        return false;
    }

    private static void beamTick(long l2) {
        if (stage != 6) {
            return;
        }
        while (beamNextAt <= l2 && beamTicks < 10) {
            ++beamTicks;
            if (GokuUiUltimateCombat.beamOverlaps() && DH23Access.hp(target) > 0L) {
                GokuMuiCombatStats.hit(target, 10L);
            }
            beamNextAt += 100L;
        }
    }

    private static Image image(int n2, int n3) {
        try {
            if (n2 == 0 || n2 == 9) {
                if (TELE[n3] == null) {
                    GokuUiUltimateCombat.TELE[n3] = Image.createImage((String)("/x1/gokuui_z/special3/tele_prespecial_0" + n3 + ".png"));
                }
                return TELE[n3];
            }
            if (n2 == 8) {
                if (BACKUP[n3] == null) {
                    GokuUiUltimateCombat.BACKUP[n3] = Image.createImage((String)("/x1/gokuui_z/move/Teletransporte_Chao_0" + (n3 + 1) + ".png"));
                }
                return BACKUP[n3];
            }
            if (CACHE[n2 - 1][n3] == null) {
                GokuUiUltimateCombat.CACHE[n2 - 1][n3] = Image.createImage((String)(ROOT + NAMES[n2 - 1] + "/" + (n3 < 10 ? "0" : "") + n3 + ".png"));
            }
            return CACHE[n2 - 1][n3];
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (stage < 0 || c_02 != boss || q_02 == null) {
            return false;
        }
        Image image = GokuUiUltimateCombat.image(stage, Math.max(0, frame));
        if (image == null) {
            return true;
        }
        try {
            int n2;
            int n3;
            int n4;
            int n5;
            if (stage == 0 || stage == 8 || stage == 9) {
                n5 = image.getWidth();
                n4 = image.getHeight();
                n3 = n5 / 2;
                n2 = n4;
            } else {
                n5 = W[stage - 1][frame];
                n4 = H[stage - 1][frame];
                n3 = PX[stage - 1][frame];
                n2 = PY[stage - 1][frame];
            }
            int n6 = GokuUiUltimateCombat.dx(boss) - (face > 0 ? n3 : n5 - n3);
            int n7 = GokuUiUltimateCombat.dy(boss) - n2;
            q_02.a(image, 0, 0, n5, n4, face > 0 ? 0 : 2, n6, n7, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    static {
        stage = -1;
        frame = -1;
        face = 1;
        DUR = new int[]{67, 67, 67, 67, 67, 500, 84};
        MASK = new byte[2][];
        MW = new int[]{149, 148};
        MH = new int[]{127, 128};
    }

    private static boolean shouldMaintainLivingTarget() {
        return caught && target != null && DH23Access.hp(target) > 0L;
    }
}

