/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.ba;
import a.q_0;
import java.io.DataInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import patch.BrolyUltimate389;
import patch.BrolyWorldBoss214;
import patch.PlayerScope;
import patch.Store;

public final class BrolyIntro214 {
    private static final int MAP = 214;
    private static final int SCREEN_W = 540;
    private static final int SCREEN_H = 304;
    private static final int BROLY_X = 1100;
    private static final int WORLD_RENDER_OFFSET_Y = 34;
    private static final int GROUND_Y = 538;
    private static final int ARRIVAL_WAIT_MS = 1600;
    private static final int[] FRAME_COUNTS = new int[]{19, 17, 4, 6, 42, 11, 3, 17, 9, 9, 12};
    private static final int[] STAGE_FPS = new int[]{15, 13, 10, 13, 17, 13, 15, 13, 14, 13, 10};
    private static final int[] STAGE_MS = new int[]{1267, 1308, 400, 462, 2471, 847, 200, 1308, 643, 693, 2400};
    private static final String[] CINEMA = new String[]{null, "BrolyDbs_Intro_Pt1", "BrolyDbs_Intro_Pt2", "BrolyDbs_Intro_Pt2_Final", null, "BrolyDbs_Intro_Pt3", null, "RochasDeDestruicao_2", "BrolyDbs_Intro_Pt4", "BrolyDbs_Intro_Pt5", "BrolyDbs_Intro_Final"};
    private static final String[] PLAYER = new String[]{"Intro_Pt1", "Intro_Pt2", "Intro_Pt3", "Intro_Final", "Parado"};
    private static final int[] PLAYER_COUNTS = new int[]{19, 42, 3, 8, 6};
    private static int[][] originX;
    private static int[][] originY;
    private static boolean inMap;
    private static boolean started;
    private static boolean finished;
    private static long enteredAt;
    private static long stageAt;
    private static int stage;
    private static String owner;
    private static String saveKey;
    private static String sourceKey;
    private static Image sourceCache;
    private static String screenKey;
    private static Image screenCache;
    private static String effectScreenKey;
    private static Image effectScreenCache;
    private static int[] snowyBackdrop;

    private BrolyIntro214() {
    }

    private static int frame(long l2, int n2, int n3) {
        return (int)Math.min((long)(n3 - 1), Math.max(0L, l2 * (long)n2 / 1000L));
    }

    private static String three(int n2) {
        String string = Integer.toString(n2);
        return n2 < 10 ? "00" + string : (n2 < 100 ? "0" + string : string);
    }

    private static Image original(String string) {
        if (string.equals(sourceKey)) {
            return sourceCache;
        }
        sourceKey = string;
        try {
            sourceCache = Image.createImage((String)string);
        }
        catch (Throwable throwable) {
            sourceCache = null;
        }
        return sourceCache;
    }

    private static Image playerFrame(int n2, int n3) {
        if (n2 < 0 || n2 >= PLAYER.length) {
            return null;
        }
        return BrolyIntro214.original("/broly214/player/" + PLAYER[n2] + "/frame_" + BrolyIntro214.three(n3) + ".png");
    }

    private static String cinematicPath(int n2, int n3) {
        return "/broly214/cinema/" + CINEMA[n2] + "/frame_" + BrolyIntro214.three(n3) + ".png";
    }

    private static int[] pixels(Image image) {
        int n2 = image.getWidth();
        int n3 = image.getHeight();
        int[] nArray = new int[n2 * n3];
        image.getRGB(nArray, 0, n2, 0, 0, n2, n3);
        return nArray;
    }

    private static Image fitScreen(Image image) {
        int n2 = image.getWidth();
        int n3 = image.getHeight();
        if (n2 < 1 || n3 < 1) {
            return null;
        }
        int[] nArray = BrolyIntro214.pixels(image);
        int[] nArray2 = new int[164160];
        for (int i = 0; i < 304; ++i) {
            int n4 = i * n3 / 304;
            for (int j = 0; j < 540; ++j) {
                nArray2[i * 540 + j] = nArray[n4 * n2 + j * n2 / 540];
            }
        }
        return Image.createRGBImage((int[])nArray2, (int)540, (int)304, (boolean)true);
    }

    private static Image fullPlayer(Image image, int n2) {
        Object object;
        if (snowyBackdrop == null) {
            snowyBackdrop = new int[164160];
            for (int i = 0; i < snowyBackdrop.length; ++i) {
                BrolyIntro214.snowyBackdrop[i] = -14273989;
            }
            try {
                object = Image.createImage((String)"/x1/mapBackGround/594.png");
                if (object != null && object.getWidth() >= 540 && object.getHeight() >= 304) {
                    object.getRGB(snowyBackdrop, 0, 540, (object.getWidth() - 540) / 2, (object.getHeight() - 304) / 2, 540, 304);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        object = (int[])snowyBackdrop.clone();
        int[] nArray = BrolyIntro214.pixels(image);
        int n3 = image.getWidth();
        int n4 = image.getHeight();
        int n5 = 4;
        int n6 = BrolyIntro214.origin(1, n2, true, n3 / 2);
        int n7 = BrolyIntro214.origin(1, n2, false, n4);
        int n8 = 270 - n5 * n6;
        int n9 = 280 - n5 * n7;
        for (int i = 0; i < n4; ++i) {
            for (int j = 0; j < n3; ++j) {
                int n10 = nArray[i * n3 + j];
                int n11 = n10 >>> 24 & 0xFF;
                if (n11 == 0) continue;
                for (int i2 = 0; i2 < n5; ++i2) {
                    int n12 = n9 + i * n5 + i2;
                    if (n12 < 0 || n12 >= 304) continue;
                    for (int i3 = 0; i3 < n5; ++i3) {
                        int n13 = n8 + j * n5 + i3;
                        if (n13 < 0 || n13 >= 540) continue;
                        int n14 = n12 * 540 + n13;
                        if (n11 == 255) {
                            object[n14] = 0xFF000000 | n10 & 0xFFFFFF;
                            continue;
                        }
                        int n15 = object[n14];
                        int n16 = (n10 & 0xFF00FF) * n11 + (n15 & 0xFF00FF) * (255 - n11) >>> 8 & 0xFF00FF;
                        int n17 = (n10 & 0xFF00) * n11 + (n15 & 0xFF00) * (255 - n11) >>> 8 & 0xFF00;
                        object[n14] = 0xFF000000 | n16 | n17;
                    }
                }
            }
        }
        return Image.createRGBImage((int[])object, (int)540, (int)304, (boolean)false);
    }

    private static Image fullscreen(String string, boolean bl2, int n2) {
        if (string.equals(screenKey)) {
            return screenCache;
        }
        screenKey = string;
        screenCache = null;
        try {
            Image image = BrolyIntro214.original(string);
            if (image != null) {
                screenCache = bl2 ? BrolyIntro214.fullPlayer(image, n2) : BrolyIntro214.fitScreen(image);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return screenCache;
    }

    private static Image fullscreenEffect(String string) {
        if (string.equals(effectScreenKey)) {
            return effectScreenCache;
        }
        effectScreenKey = string;
        effectScreenCache = null;
        try {
            Image image = BrolyIntro214.original(string);
            if (image != null) {
                effectScreenCache = BrolyIntro214.fitScreen(image);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return effectScreenCache;
    }

    private static void initOrigins() {
        if (originX != null) {
            return;
        }
        originX = new int[PLAYER.length][];
        originY = new int[PLAYER.length][];
        try {
            int n2;
            InputStream inputStream = BrolyIntro214.class.getResourceAsStream("/broly214/anchors.bin");
            if (inputStream == null) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            for (int i = 0; i < PLAYER.length && (n2 = dataInputStream.readUnsignedShort()) == PLAYER_COUNTS[i]; ++i) {
                BrolyIntro214.originX[i] = new int[n2];
                BrolyIntro214.originY[i] = new int[n2];
                for (int j = 0; j < n2; ++j) {
                    BrolyIntro214.originX[i][j] = dataInputStream.readUnsignedShort();
                    BrolyIntro214.originY[i][j] = dataInputStream.readUnsignedShort();
                }
            }
            dataInputStream.close();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int origin(int n2, int n3, boolean bl2, int n4) {
        BrolyIntro214.initOrigins();
        int[][] nArray = bl2 ? originX : originY;
        return nArray != null && nArray[n2] != null && n3 < nArray[n2].length ? nArray[n2][n3] : n4;
    }

    private static void loadPlayer(String string) {
        if (string.equals(owner)) {
            return;
        }
        owner = string;
        saveKey = "brlyi_" + Integer.toHexString(string.hashCode());
        started = false;
        finished = false;
        stage = -1;
        inMap = false;
        try {
            byte[] byArray = Store.read(saveKey);
            if (byArray != null && byArray.length == 5 && byArray[0] == 66 && byArray[1] == 82 && byArray[2] == 73 && byArray[3] == 49 && byArray[4] == 1) {
                finished = true;
                stage = STAGE_MS.length;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void savePlayed(boolean bl2) {
        if (saveKey == null) {
            return;
        }
        try {
            Store.write(saveKey, new byte[]{66, 82, 73, 49, (byte)(bl2 ? 1 : 0)});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void onBossDefeated() {
        try {
            String string = PlayerScope.id();
            if (string != null) {
                BrolyIntro214.loadPlayer(string);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        started = false;
        finished = false;
        inMap = false;
        stage = -1;
        BrolyIntro214.savePlayed(false);
    }

    private static void update() {
        String string;
        long l2 = System.currentTimeMillis();
        if (ba.pU != 214) {
            inMap = false;
            return;
        }
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string = "current";
        }
        if (string == null) {
            string = "current";
        }
        BrolyIntro214.loadPlayer(string);
        if (BrolyWorldBoss214.isWaitingRespawn()) {
            inMap = false;
            return;
        }
        if (!inMap) {
            inMap = true;
            enteredAt = l2;
            if (started && !finished) {
                finished = true;
                stage = STAGE_MS.length;
            }
        }
        if (!started && !finished && l2 - enteredAt >= 1600L) {
            started = true;
            stage = 0;
            stageAt = l2;
            BrolyIntro214.savePlayed(true);
        }
        while (started && !finished && stage >= 0 && stage < STAGE_MS.length && l2 - stageAt >= (long)STAGE_MS[stage]) {
            stageAt += (long)STAGE_MS[stage];
            if (++stage < STAGE_MS.length) continue;
            finished = true;
            stage = STAGE_MS.length;
        }
    }

    public static synchronized boolean isFinished() {
        BrolyIntro214.update();
        return ba.pU == 214 && finished;
    }

    private static void worldFrame(q_0 q_02, String string, int n2, int n3, int n4, int n5) {
        try {
            Image image = BrolyIntro214.original(string);
            if (image == null) {
                return;
            }
            int n6 = n2 >= 0 ? BrolyIntro214.origin(n2, n3, true, image.getWidth() / 2) : image.getWidth() / 2;
            int n7 = n2 >= 0 ? BrolyIntro214.origin(n2, n3, false, image.getHeight()) : image.getHeight();
            q_02.a(image, n4 - n6, n5 - n7, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void drawWorld(q_0 q_02) {
        if (q_02 == null || ba.pU != 214) {
            return;
        }
        BrolyIntro214.update();
        long l2 = System.currentTimeMillis() - stageAt;
        if (stage == 0) {
            int n2 = BrolyIntro214.frame(l2, 15, PLAYER_COUNTS[0]);
            BrolyIntro214.worldFrame(q_02, "/broly214/player/Intro_Pt1/frame_" + BrolyIntro214.three(n2) + ".png", 0, n2, 1100, 538);
        } else if (stage == 6) {
            int n3 = BrolyIntro214.frame(l2, 15, PLAYER_COUNTS[2]);
            BrolyIntro214.worldFrame(q_02, "/broly214/player/Intro_Pt3/frame_" + BrolyIntro214.three(n3) + ".png", 2, n3, 1100, 538);
            if (n3 >= 1) {
                BrolyIntro214.worldFrame(q_02, "/broly214/effect/Efeito6/frame_" + BrolyIntro214.three(Math.min(4, (int)(l2 / 70L))) + ".png", -1, 0, 1100, 538);
                BrolyIntro214.worldFrame(q_02, "/broly214/effect/Default/frame_" + BrolyIntro214.three(Math.min(3, (int)(l2 / 70L))) + ".png", -1, 0, 1100, 538);
            }
        } else if (stage == 7) {
            int n4 = (int)(l2 * 15L / 1000L % (long)PLAYER_COUNTS[3]);
            BrolyIntro214.worldFrame(q_02, "/broly214/player/Intro_Final/frame_" + BrolyIntro214.three(n4) + ".png", 3, n4, 1100, 538);
        } else if (stage == 8) {
            BrolyIntro214.worldFrame(q_02, "/broly214/effect/Efeito4/frame_000.png", -1, 0, 1100, 538);
        }
    }

    public static synchronized void drawActor(q_0 q_02, int n2, int n3) {
        BrolyIntro214.drawActor(q_02, n2, n3, 1);
    }

    public static synchronized void drawActor(q_0 q_02, int n2, int n3, int n4) {
        if (q_02 == null || ba.pU != 214 || !finished) {
            return;
        }
        int n5 = (int)(System.currentTimeMillis() / 250L % (long)PLAYER_COUNTS[4]);
        if (n4 >= 0) {
            BrolyIntro214.worldFrame(q_02, "/broly214/player/Parado/frame_" + BrolyIntro214.three(n5) + ".png", 4, n5, n2, n3);
            return;
        }
        try {
            Image image = BrolyIntro214.playerFrame(4, n5);
            if (image == null) {
                return;
            }
            int n6 = image.getWidth();
            int n7 = BrolyIntro214.origin(4, n5, true, n6 / 2);
            int n8 = BrolyIntro214.origin(4, n5, false, image.getHeight());
            q_02.a(image, 0, 0, n6, image.getHeight(), 2, n2 - (n6 - n7), n3 - n8, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void paintTop(q_0 q_02) {
        boolean bl2;
        BrolyUltimate389.paintTop(q_02);
        if (q_02 == null || ba.pU != 214) {
            return;
        }
        BrolyIntro214.update();
        if (stage < 0 || stage >= STAGE_MS.length || stage == 0) {
            return;
        }
        long l2 = System.currentTimeMillis() - stageAt;
        int n2 = BrolyIntro214.frame(l2, STAGE_FPS[stage], FRAME_COUNTS[stage]);
        if (stage == 10) {
            n2 = (int)(l2 * (long)STAGE_FPS[stage] / 1000L % (long)FRAME_COUNTS[stage]);
        }
        boolean bl3 = bl2 = stage == 4;
        String string = stage == 6 ? null : (bl2 ? "/broly214/player/Intro_Pt2/frame_" + BrolyIntro214.three(n2) + ".png" : BrolyIntro214.cinematicPath(stage, n2));
        try {
            int n3;
            int n4;
            Image image = string == null ? null : BrolyIntro214.fullscreen(string, bl2, n2);
            Image image2 = null;
            if (stage == 6 || stage == 7) {
                long l3;
                long l4 = l3 = stage == 6 ? l2 - 67L : (long)STAGE_MS[6] - 67L + l2;
                if (l3 >= 0L && l3 < 667L) {
                    n4 = BrolyIntro214.frame(l3, 15, 10);
                    image2 = BrolyIntro214.fullscreenEffect("/broly214/effect/Animation4/frame_" + BrolyIntro214.three(n4) + ".png");
                }
            }
            if (image == null && image2 == null) {
                return;
            }
            int n5 = q_02.i();
            int n6 = q_02.j();
            n4 = ai_0.jZ > 0 ? ai_0.jZ : 540;
            int n7 = n3 = ai_0.ka > 0 ? ai_0.ka : 304;
            if (n5 != 0 || n6 != 0) {
                q_02.e(-n5, -n6);
            }
            q_02.f(0, 0, n4, n3);
            if (image2 != null) {
                q_02.a(image2, n4 / 2, n3 / 2, 3);
            }
            if (image != null) {
                q_02.a(image, n4 / 2, n3 / 2, 3);
            }
            if (n5 != 0 || n6 != 0) {
                q_02.e(n5, n6);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        stage = -1;
    }
}

