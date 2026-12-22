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
import patch.EgoFlight;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;
import patch.EgoThirstMux;
import patch.OfflineZone;

public final class EgoStoneCombat {
    public static final int SUMMON = 19;
    public static final int DETONATE = 20;
    private static final int ROCKS = 7;
    private static final int MIN_GAP = 30;
    private static final int MAX_GAP = 50;
    private static final int MIN_LEAD = 60;
    private static final int MAX_LEAD = 180;
    private static final int TELE_FRAME_MS = 70;
    private static final int SUMMON_FRAME_MS = 59;
    private static final int DETONATE_FRAME_MS = 63;
    private static final int SUMMON_SPAWN_MS = 811;
    private static final int DETONATE_TRIGGER_MS = 532;
    private static final int UP_FRAME_MS = 59;
    private static final int EXPLODE_FRAME_MS = 59;
    private static final int FINISH_FRAME_MS = 59;
    private static final int MAX_ROCK_LIFETIME_MS = 60000;
    private static final int[] SUMMON_X = new int[]{13, 14, 16, 11, 14, 14, 14, 14, 22, 22, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14};
    private static final int[] SUMMON_Y = new int[]{47, 51, 54, 62, 47, 46, 45, 45, 46, 46, 44, 42, 35, 35, 35, 35, 35, 35, 35, 35, 35, 44, 47};
    private static final int[] DETONATE_X = new int[]{13, 14, 16, 11, 14, 14, 14, 14, 14, 14, 14, 14, 14};
    private static final int[] DETONATE_Y = new int[]{47, 51, 54, 62, 47, 46, 45, 45, 47, 47, 47, 47, 47};
    private static final int[] UP_X = new int[]{19, 20, 18, 22, 23, 15, 17};
    private static final int[] UP_Y = new int[]{8, 18, 30, 43, 48, 38, 46};
    private static final int[] FLOAT_X = new int[]{18, 18, 18};
    private static final int[] FLOAT_Y = new int[]{50, 51, 52};
    private static final int[] FINISH_X = new int[]{20, 24, 25, 19, 17, 19, 19, 17, -9};
    private static final int[] FINISH_Y = new int[]{51, 49, 46, 43, 38, 36, 29, 26, 23};
    private static final int[] EXPLODE_X = new int[]{19, 18, 23, 28, 31, 35, 37};
    private static final int[] EXPLODE_Y = new int[]{55, 52, 55, 67, 72, 80, 81};
    private static final int UP = 0;
    private static final int FLOATING = 1;
    private static final int EXPLODING = 2;
    private static final int FINISHING = 3;
    private static final int GONE = 4;
    private static final String[] ROCK_NAMES = new String[]{"Up", "Floating", "Explosion", "Finish"};
    private static final int[] ROCK_FPS = new int[]{17, 6, 17, 17};
    private static final int[][] ROCK_X = new int[][]{UP_X, FLOAT_X, EXPLODE_X, FINISH_X};
    private static final int[][] ROCK_Y = new int[][]{UP_Y, FLOAT_Y, EXPLODE_Y, FINISH_Y};
    private static final Image[][] ROCK_IMAGES = new Image[][]{new Image[7], new Image[3], new Image[7], new Image[9]};
    private static final Stone[] stones = new Stone[7];
    private static c_0 boss;
    private static c_0 target;
    private static int lightCount;
    private static int headLightCount;
    private static int cycle;
    private static int lastMove;
    private static int oldX;
    private static int oldY;
    private static int teleX;
    private static int teleY;
    private static int castFace;
    private static int aimX;
    private static int aimY;
    private static boolean spawned;
    private static boolean triggered;
    private static int waveSerial;
    private static c_0 lastSeenPlayer;
    private static int previousPlayerX;
    private static int previousPlayerY;
    private static long previousPlayerAt;

    private EgoStoneCombat() {
    }

    private static int[] stretch(int[] nArray) {
        int[] nArray2 = new int[Math.max(21, nArray.length)];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static String[] expandNames$native(String[] stringArray) {
        String[] stringArray2 = new String[Math.max(21, stringArray.length)];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    public static int[] expandCounts$native(int[] nArray) {
        return EgoStoneCombat.stretch(nArray);
    }

    public static int[][] expandInts$native(int[][] nArray) {
        int[][] nArrayArray = new int[Math.max(21, nArray.length)][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return nArrayArray;
    }

    public static Image[][] expandImages$native(Image[][] imageArray) {
        Image[][] imageArrayArray = new Image[Math.max(21, imageArray.length)][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return imageArrayArray;
    }

    public static void addSlots$native(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[19] = "Special_Stones";
        nArray[19] = SUMMON_X.length;
        nArray2[19] = SUMMON_X;
        nArray3[19] = SUMMON_Y;
        int[] nArray5 = new int[SUMMON_X.length];
        for (int i = 0; i < nArray5.length; ++i) {
            nArray5[i] = i < 4 ? 70 : 59;
        }
        nArray4[19] = nArray5;
        stringArray[20] = "Special_Stones_Explosion";
        nArray[20] = DETONATE_X.length;
        nArray2[20] = DETONATE_X;
        nArray3[20] = DETONATE_Y;
        int[] nArray6 = new int[DETONATE_X.length];
        for (int i = 0; i < nArray6.length; ++i) {
            nArray6[i] = i < 4 ? 70 : 63;
        }
        nArray4[20] = nArray6;
    }

    private static boolean isLight(int n2) {
        return n2 == 0 || n2 == 1 || n2 == 2 || n2 == 6 || n2 == 7;
    }

    public static synchronized boolean headImpactDue(int n2) {
        if (!EgoStoneCombat.isLight(n2)) {
            return false;
        }
        if (++headLightCount < 12) {
            return false;
        }
        headLightCount = 0;
        return true;
    }

    private static boolean isArena() {
        try {
            return ba.pU == 212 && OfflineZone.current() == 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void clear() {
        boss = null;
        target = null;
        lightCount = 0;
        headLightCount = 0;
        cycle = 0;
        lastMove = -1;
        spawned = false;
        triggered = false;
        lastSeenPlayer = null;
        previousPlayerAt = 0L;
        for (int i = 0; i < stones.length; ++i) {
            EgoStoneCombat.stones[i].state = 4;
        }
    }

    private static int activeStoneCount() {
        int n2 = 0;
        for (int i = 0; i < stones.length; ++i) {
            int n3 = EgoStoneCombat.stones[i].state;
            if (n3 != 0 && n3 != 1) continue;
            ++n2;
        }
        return n2;
    }

    public static synchronized int overrideChosenMove$native(int n2) {
        if (boss == null || !EgoStoneCombat.isArena() || DH23Access.hp(boss) <= 0L) {
            return n2;
        }
        if (cycle == 1 && lightCount >= 5) {
            if (EgoStoneCombat.activeStoneCount() > 0) {
                return 20;
            }
            cycle = 0;
            lightCount = 0;
        }
        if (cycle == 0 && lightCount >= 3) {
            return 19;
        }
        return n2;
    }

    public static synchronized void onMoveStarted$native(c_0 c_02) {
        int n2;
        int n3;
        if (c_02 == null) {
            return;
        }
        if (boss != c_02) {
            EgoStoneCombat.clear();
            boss = c_02;
        }
        lastMove = n3 = EgoLightCombat.currentMoveForTest();
        if (EgoStoneCombat.isLight(n3)) {
            ++lightCount;
            return;
        }
        if (n3 != 19 && n3 != 20) {
            return;
        }
        target = DH23Access.player();
        if (target == null) {
            return;
        }
        oldX = DH23Access.x(c_02);
        oldY = DH23Access.ypos(c_02);
        aimX = DH23Access.x(target);
        aimY = DH23Access.ypos(target);
        int n4 = n3 == 20 ? 100 : 185;
        teleX = aimX >= n4 + 25 ? aimX - n4 : aimX + n4;
        teleX = Math.max(30, Math.min(1890, teleX));
        int n5 = castFace = aimX < teleX ? -1 : 1;
        if (n3 == 19) {
            n2 = 480;
            if (castFace > 0 && teleX + n2 > 1885) {
                teleX = 1885 - n2;
            } else if (castFace < 0 && teleX - n2 < 35) {
                teleX = 35 + n2;
            }
        }
        teleY = (n2 = EgoFlight.groundAt(teleX, Math.max(70, oldY - 25))) >= 0 ? n2 : oldY;
        spawned = false;
        triggered = false;
        lightCount = 0;
        cycle = n3 == 19 ? 1 : 0;
    }

    private static void spawnStones(long l2) {
        if (boss == null || spawned) {
            return;
        }
        spawned = true;
        int n2 = target != null && DH23Access.hp(target) > 0L ? DH23Access.ypos(target) : aimY;
        int n3 = DH23Access.x(boss);
        int n4 = 60 + DH23Access.random(121);
        int n5 = -1;
        for (int i = 0; i < 7; ++i) {
            Stone stone = stones[i];
            stone.x = n3 + castFace * n4;
            int n6 = EgoFlight.groundAt(stone.x, Math.max(n2, 70));
            if (n6 < 0) {
                n6 = EgoFlight.groundAt(stone.x, Math.max(oldY, 70));
            }
            stone.y = n6 >= 0 ? n6 : Math.max(n2, oldY);
            stone.state = 0;
            stone.born = l2;
            stone.phaseStart = l2;
            stone.damaged = false;
            stone.waveId = 0;
            if (i >= 6) continue;
            int n7 = 30 + DH23Access.random(21);
            if (n7 == n5) {
                n7 = n7 == 50 ? n7 - 1 : n7 + 1;
            }
            n4 += n7;
            n5 = n7;
        }
    }

    private static void explode(Stone stone, long l2, int n2) {
        if (stone.state != 0 && stone.state != 1) {
            return;
        }
        stone.state = 2;
        stone.phaseStart = l2;
        stone.waveId = n2;
        stone.damaged = false;
    }

    private static void detonateAll(long l2) {
        int n2 = ++waveSerial;
        for (int i = 0; i < stones.length; ++i) {
            if (EgoStoneCombat.stones[i].state != 1) continue;
            EgoStoneCombat.explode(stones[i], l2, n2);
        }
    }

    public static synchronized void castTick$native(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        if (c_02 == null || c_02 != boss || DH23Access.hp(boss) <= 0L) {
            return;
        }
        if (n2 != 19 && n2 != 20) {
            return;
        }
        long l4 = Math.max(0L, l2 - l3);
        if (l4 < 140L) {
            DH23Access.setX(boss, oldX);
            DH23Access.setY(boss, oldY);
        } else {
            DH23Access.setX(boss, teleX);
            DH23Access.setY(boss, teleY);
        }
        if (n2 == 19) {
            if (!spawned && l4 >= 811L) {
                EgoStoneCombat.spawnStones(l2);
            }
        } else if (!triggered && l4 >= 532L) {
            triggered = true;
            EgoStoneCombat.detonateAll(l2);
        }
    }

    public static synchronized int faceForMove$native(int n2, int n3) {
        if (n3 != 19 && n3 != 20) {
            return n2;
        }
        return castFace;
    }

    private static boolean sweptWithin(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        int n11 = Math.min(n4, n6);
        int n12 = Math.max(n4, n6);
        if (n2 < n11 - n8 || n2 > n12 + n8) {
            return false;
        }
        if (n4 == n6) {
            return n7 >= n3 - n9 && n7 <= n3 + n10;
        }
        int n13 = Math.max(n11, Math.min(n12, n2));
        int n14 = n5 + (int)((long)(n7 - n5) * (long)(n13 - n4) / (long)(n6 - n4));
        return n14 >= n3 - n9 && n14 <= n3 + n10;
    }

    private static boolean playerWithin(Stone stone, c_0 c_02, long l2, int n2, int n3, int n4) {
        int n5 = DH23Access.x(c_02);
        int n6 = DH23Access.ypos(c_02);
        if (Math.abs(n5 - stone.x) <= n2 && n6 >= stone.y - n3 && n6 <= stone.y + n4) {
            return true;
        }
        long l3 = l2 - previousPlayerAt;
        if (lastSeenPlayer != c_02 || previousPlayerAt == 0L || l3 < 0L || l3 > 250L || Math.abs(n5 - previousPlayerX) > 200 || Math.abs(n6 - previousPlayerY) > 100) {
            return false;
        }
        return EgoStoneCombat.sweptWithin(stone.x, stone.y, previousPlayerX, previousPlayerY, n5, n6, n2, n3, n4);
    }

    private static void updateOne(Stone stone, c_0 c_02, long l2) {
        if (stone.state == 4) {
            return;
        }
        long l3 = l2 - stone.phaseStart;
        if (stone.state == 0 && l3 >= 413L) {
            stone.state = 1;
            stone.phaseStart += 413L;
        }
        if (stone.state == 1) {
            if (l2 - stone.born > 60000L) {
                stone.state = 3;
                stone.phaseStart = l2;
            } else if (c_02 != null && DH23Access.hp(c_02) > 0L && EgoStoneCombat.playerWithin(stone, c_02, l2, 23, 57, 12)) {
                EgoStoneCombat.explode(stone, l2, ++waveSerial);
            }
        }
        if (stone.state == 2) {
            if (c_02 != null && DH23Access.hp(c_02) > 0L && !stone.damaged && l2 - stone.phaseStart < 354L && EgoStoneCombat.playerWithin(stone, c_02, l2, 37, 86, 14)) {
                DH23Access.damage(c_02, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
                stone.damaged = true;
            }
            if (l2 - stone.phaseStart >= 413L) {
                stone.state = 4;
            }
        } else if (stone.state == 3 && l2 - stone.phaseStart >= 531L) {
            stone.state = 4;
        }
    }

    public static synchronized void worldTick() {
        if (!EgoStoneCombat.isArena() || boss == null || DH23Access.hp(boss) <= 0L) {
            if (boss != null) {
                EgoStoneCombat.clear();
            }
            return;
        }
        c_0 c_02 = DH23Access.player();
        long l2 = System.currentTimeMillis();
        for (int i = 0; i < stones.length; ++i) {
            EgoStoneCombat.updateOne(stones[i], c_02, l2);
        }
        if (c_02 != null && DH23Access.hp(c_02) > 0L) {
            lastSeenPlayer = c_02;
            previousPlayerX = DH23Access.x(c_02);
            previousPlayerY = DH23Access.ypos(c_02);
            previousPlayerAt = l2;
        } else {
            lastSeenPlayer = null;
            previousPlayerAt = 0L;
        }
    }

    private static Image rockImage(int n2, int n3) {
        if (n3 < 0 || n3 >= ROCK_IMAGES[n2].length) {
            return null;
        }
        if (ROCK_IMAGES[n2][n3] == null) {
            String string = n3 < 10 ? "0" + n3 : "" + n3;
            try {
                EgoStoneCombat.ROCK_IMAGES[n2][n3] = Image.createImage((String)("/x1/ego_stone/" + ROCK_NAMES[n2] + "_" + string + ".png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return ROCK_IMAGES[n2][n3];
    }

    public static synchronized void paintRocks(c_0 c_02, q_0 q_02) {
        if (c_02 == null || c_02 != boss || q_02 == null || !EgoStoneCombat.isArena()) {
            return;
        }
        long l2 = System.currentTimeMillis();
        for (int i = 0; i < stones.length; ++i) {
            Stone stone = stones[i];
            if (stone.state == 4) continue;
            int n2 = stone.state;
            long l3 = Math.max(0L, l2 - stone.phaseStart);
            int n3 = (int)(l3 * (long)ROCK_FPS[n2] / 1000L);
            n3 = n2 == 1 ? (n3 %= ROCK_X[n2].length) : Math.min(n3, ROCK_X[n2].length - 1);
            Image image = EgoStoneCombat.rockImage(n2, n3);
            if (image == null) continue;
            try {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 0, stone.x - ROCK_X[n2][n3], stone.y - ROCK_Y[n2][n3], 20);
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static synchronized int stoneCountForTest() {
        return EgoStoneCombat.activeStoneCount();
    }

    public static synchronized int cycleForTest() {
        return cycle;
    }

    public static synchronized int summonAfterLightsForTest() {
        return 3;
    }

    public static synchronized int detonateAfterLightsForTest() {
        return 5;
    }

    static {
        lastMove = -1;
        for (int i = 0; i < stones.length; ++i) {
            EgoStoneCombat.stones[i] = new Stone();
        }
    }

    public static String[] expandNames(String[] stringArray) {
        return EgoThirstMux.expandNames(EgoStoneCombat.expandNames$native(stringArray));
    }

    public static int[] expandCounts(int[] nArray) {
        return EgoThirstMux.expandCounts(EgoStoneCombat.expandCounts$native(nArray));
    }

    public static int[][] expandInts(int[][] nArray) {
        return EgoThirstMux.expandInts(EgoStoneCombat.expandInts$native(nArray));
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        return EgoThirstMux.expandImages(EgoStoneCombat.expandImages$native(imageArray));
    }

    public static void addSlots(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        EgoStoneCombat.addSlots$native(stringArray, nArray, nArray2, nArray3, nArray4);
        EgoThirstMux.addSlot(stringArray, nArray, nArray2, nArray3, nArray4);
    }

    public static synchronized int overrideChosenMove(int n2) {
        return EgoThirstMux.maybeChoose(EgoStoneCombat.overrideChosenMove$native(n2));
    }

    public static synchronized void onMoveStarted(c_0 c_02) {
        EgoStoneCombat.onMoveStarted$native(c_02);
        EgoThirstMux.onStarted(c_02);
    }

    public static synchronized void castTick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        EgoStoneCombat.castTick$native(c_02, c_03, l2, n2, l3);
        EgoThirstMux.tick(c_02, c_03, l2, n2, l3);
    }

    public static synchronized int faceForMove(int n2, int n3) {
        return EgoThirstMux.faceForMove(EgoStoneCombat.faceForMove$native(n2, n3), n3);
    }

    private static final class Stone {
        int x;
        int y;
        int state = 4;
        long born;
        long phaseStart;
        int waveId;
        boolean damaged;

        private Stone() {
        }
    }
}

