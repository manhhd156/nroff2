/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.ba;
import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.EgoIntroView;
import patch.OfflineZone;
import patch.PlayerScope;
import patch.Store;

public final class EgoIntro {
    private static final int MAP = 212;
    private static final int BOSS = -30402;
    private static final long MAX_HP = 10000000000L;
    private static final String ROOT = "/x1/ego_intro/";
    private static final String[] PARTS = new String[]{"Intro_Pt1", "Intro_Pt2", "Intro_Pt3", "Intro_Pt4", "Intro_Pt5", "cinematic", "Intro_Pt6", "Intro_Final"};
    private static final int[] COUNTS = new int[]{2, 3, 2, 5, 3, 49, 0, 0};
    private static final int[] MS = new int[]{200, 67, 100, 59, 59, 83, 59, 167};
    private static final int[][] PX = new int[][]{{16, 16}, {16, 16, 17}, {17, 17}, {28, 44, 42, 54, 80}, {88, 88, 87}, {75, 82, 74, 66, 62, 66, 54, 53, 59, 17, 17, 16, 17, 17, 16, 17, 17, 16, 17, 17, 17, 17, 20, 17, 17, 12, 12, 12}, {34, 34, 34, 34}};
    private static final int[][] PY = new int[][]{{48, 47}, {47, 47, 47}, {47, 47}, {58, 87, 102, 135, 140}, {187, 190, 192}, {155, 166, 169, 170, 152, 141, 125, 102, 99, 56, 53, 55, 56, 53, 55, 56, 53, 55, 56, 53, 55, 56, 53, 55, 56, 54, 57, 50}, {105, 105, 104, 105}};
    private static final int[] START = new int[8];
    private static long total;
    private static boolean running;
    private static long started;
    private static c_0 subject;
    private static int fx;
    private static int fy;
    private static String scope;
    private static String saveKey;
    private static int state;
    private static int cacheStage;
    private static int cacheFrame;
    private static Image cached;

    private EgoIntro() {
    }

    private static long now() {
        return System.currentTimeMillis();
    }

    private static void cacheReset() {
        cached = null;
        cacheStage = -1;
        cacheFrame = -1;
    }

    private static String player() {
        try {
            return PlayerScope.id();
        }
        catch (Throwable throwable) {
            return "default";
        }
    }

    private static void load() {
        String string = EgoIntro.player();
        if (string == null) {
            string = "default";
        }
        if (string.equals(scope)) {
            return;
        }
        scope = string;
        saveKey = "egoi_" + Integer.toHexString(string.hashCode());
        running = false;
        subject = null;
        state = 0;
        EgoIntro.cacheReset();
        try {
            byte[] byArray = Store.read(saveKey);
            if (byArray != null && byArray.length == 5 && byArray[0] == 69 && byArray[1] == 71 && byArray[2] == 79 && byArray[3] == 73) {
                state = byArray[4] == 1 ? 1 : 0;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void write() {
        if (saveKey == null) {
            return;
        }
        try {
            Store.write(saveKey, new byte[]{69, 71, 79, 73, (byte)state});
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void onDead(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        try {
            if (DH23Access.z(c_02) != -30402) {
                return;
            }
        }
        catch (Throwable throwable) {
            return;
        }
        EgoIntro.load();
        running = false;
        subject = null;
        state = 0;
        EgoIntro.cacheReset();
        EgoIntro.write();
    }

    private static boolean validWorld() {
        try {
            return ba.pU == 212 && OfflineZone.current() == 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void advance() {
        if (!running) {
            return;
        }
        if (!EgoIntro.validWorld() || subject == null) {
            running = false;
            subject = null;
            EgoIntro.cacheReset();
            return;
        }
        if (EgoIntro.now() - started >= total) {
            running = false;
            subject = null;
            EgoIntro.cacheReset();
        }
    }

    private static int[] moment() {
        long l2 = EgoIntro.now() - started;
        if (l2 < 0L) {
            l2 = 0L;
        }
        if (l2 >= total) {
            return new int[]{7, 3};
        }
        for (int i = 0; i < 8; ++i) {
            long l3 = COUNTS[i] * MS[i];
            if (l2 < l3) {
                return new int[]{i, (int)(l2 / (long)MS[i])};
            }
            l2 -= l3;
        }
        return new int[]{7, 3};
    }

    public static synchronized boolean playing() {
        EgoIntro.advance();
        return running;
    }

    public static synchronized boolean renderBoss(c_0 c_02, q_0 q_02) {
        if (c_02 == null || q_02 == null) {
            return false;
        }
        try {
            if (DH23Access.z(c_02) != -30402 || !EgoIntro.validWorld() || DH23Access.hp(c_02) <= 0L) {
                return false;
            }
            EgoIntro.load();
            if (!running && state == 0) {
                if (DH23Access.hp(c_02) < 0L) {
                    state = 1;
                    EgoIntro.write();
                    return false;
                }
                subject = c_02;
                started = EgoIntro.now();
                fx = DH23Access.x(c_02);
                fy = DH23Access.ypos(c_02);
                running = true;
                state = 1;
                EgoIntro.write();
                EgoIntroView.onIntroStart(c_02);
            }
            EgoIntro.advance();
            if (!running || subject != c_02) {
                return false;
            }
            DH23Access.setX(c_02, fx);
            DH23Access.setY(c_02, fy);
            int[] nArray = EgoIntro.moment();
            int n2 = nArray[0];
            int n3 = nArray[1];
            if (n2 == 5) {
                return true;
            }
            Image image = EgoIntro.frame(n2, n3);
            if (image == null) {
                return true;
            }
            int n4 = n2 <= 4 ? n2 : n2 - 1;
            int n5 = PX[n4][n3];
            int n6 = PY[n4][n3];
            int n7 = image.getWidth();
            int n8 = image.getHeight();
            int n9 = 1;
            try {
                c_0 c_03 = DH23Access.player();
                if (c_03 != null && DH23Access.x(c_03) < fx) {
                    n9 = -1;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            int n10 = n9 < 0 ? 2 : 0;
            int n11 = fx - (n9 < 0 ? n7 - n5 : n5);
            q_02.a(image, 0, 0, n7, n8, n10, n11, fy - n6, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static Image frame(int n2, int n3) {
        if (cacheStage == n2 && cacheFrame == n3) {
            return cached;
        }
        EgoIntro.cacheReset();
        cacheStage = n2;
        cacheFrame = n3;
        String string = n2 == 5 ? "/x1/ego_intro/cinematic/frame_" + EgoIntro.two(n3) + ".png" : "/x1/ego_intro/frames/" + PARTS[n2] + "_" + EgoIntro.two(n3) + ".png";
        try {
            cached = Image.createImage((String)string);
        }
        catch (Throwable throwable) {
            cached = null;
        }
        return cached;
    }

    private static String two(int n2) {
        return n2 < 10 ? "0" + n2 : String.valueOf(n2);
    }

    public static synchronized void paintTop(q_0 q_02) {
        if (q_02 == null) {
            return;
        }
        EgoIntro.advance();
        if (!running) {
            return;
        }
        int[] nArray = EgoIntro.moment();
        if (nArray[0] != 5) {
            return;
        }
        try {
            Image image = EgoIntro.frame(5, nArray[1]);
            if (image == null) {
                return;
            }
            int n2 = q_02.i();
            int n3 = q_02.j();
            if (n2 != 0 || n3 != 0) {
                q_02.e(-n2, -n3);
            }
            int n4 = ai_0.jZ;
            int n5 = ai_0.ka;
            q_02.f(0, 0, n4, n5);
            q_02.p(0);
            q_02.e(0, 0, n4, n5);
            q_02.a(image, n4 / 2, n5 / 2, 3);
            if (n2 != 0 || n3 != 0) {
                q_02.e(n2, n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        cacheStage = -1;
        cacheFrame = -1;
        for (int i = 0; i < 8; ++i) {
            EgoIntro.START[i] = (int)total;
            total += (long)(COUNTS[i] * MS[i]);
        }
    }
}

