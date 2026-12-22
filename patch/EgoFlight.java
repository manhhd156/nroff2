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
import patch.DH23Access;
import patch.EgoAirDive;
import patch.EgoAirMedium;

public final class EgoFlight {
    public static final int OFF = 0;
    public static final int TAKEOFF = 1;
    public static final int START = 2;
    public static final int DASH = 3;
    public static final int HOVER = 4;
    public static final int DESCEND = 5;
    public static final int LAND = 6;
    public static final int DEAD_WAIT = 7;
    private static final int UP_SPEED = 215;
    private static final int DASH_SPEED = 310;
    private static final int DOWN_SPEED = 225;
    private static final int STOP = 40;
    private static final long TAKEOFF_MS = 612L;
    private static final long START_MS = 234L;
    private static final long LAND_MS = 336L;
    private static c_0 subject;
    private static int mode;
    private static int face;
    private static long modeSince;
    private static long lastTick;
    private static long pendingSince;
    private static long groundedSince;
    private static long carry;
    private static boolean obstacle;
    private static int lastSafeX;
    private static int lastSafeY;
    private static int obstacleGoalX;
    private static long obstacleStarted;
    private static final Image[] takeoff;
    private static final Image[] pulando;
    private static final int[] UP_PX;
    private static final int[] UP_PY;
    private static final int[] PATH_X;
    private static final int[] PATH_Y;
    private static int lastTakeoffFrame;
    private static final int[] JUMP_PX;
    private static final int[] JUMP_PY;
    private static Field nativeX;
    private static Field nativeY;

    private EgoFlight() {
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static int clamp(int n2, int n3, int n4) {
        return n2 < n3 ? n3 : (n2 > n4 ? n4 : n2);
    }

    private static void enter(int n2, long l2) {
        mode = n2;
        modeSince = l2;
        carry = 0L;
        if (n2 == 1) {
            lastTakeoffFrame = 0;
        }
    }

    public static synchronized void reset() {
        EgoAirDive.reset();
        subject = null;
        mode = 0;
        carry = 0L;
        groundedSince = 0L;
        pendingSince = 0L;
        lastTick = 0L;
        modeSince = 0L;
        obstacle = false;
        obstacleGoalX = 0;
        obstacleStarted = 0L;
        nativeX = null;
        nativeY = null;
        lastTakeoffFrame = 0;
    }

    public static synchronized int modeForTest() {
        return mode;
    }

    public static synchronized int direction() {
        return face;
    }

    private static boolean solid(int n2, int n3) {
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

    private static boolean clear(int n2, int n3) {
        if (n2 < 34 || n2 > ba.pM - 34 || n3 < 68 || n3 > ba.pN - 72) {
            return false;
        }
        for (int i = -8; i <= 8; i += 8) {
            for (int j = 3; j <= 63; j += 6) {
                if (!EgoFlight.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return true;
    }

    private static void cacheNativeCoordinates(c_0 c_02) {
        if (nativeX != null && nativeY != null) {
            return;
        }
        try {
            Field[] fieldArray = c_0.class.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (field.getType() != Integer.TYPE) continue;
                if ("g".equals(field.getName())) {
                    nativeX = field;
                    continue;
                }
                if (!"h".equals(field.getName())) continue;
                nativeY = field;
            }
            if (nativeX != null) {
                nativeX.setAccessible(true);
            }
            if (nativeY != null) {
                nativeY.setAccessible(true);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void put(c_0 c_02, int n2, int n3) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        try {
            EgoFlight.cacheNativeCoordinates(c_02);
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

    private static boolean grounded(c_0 c_02) {
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        for (int i = 1; i <= 8; ++i) {
            if (!EgoFlight.solid(n2, n3 + i) && (!EgoFlight.solid(n2 - 5, n3 + i) || !EgoFlight.solid(n2 + 5, n3 + i))) continue;
            return true;
        }
        return false;
    }

    private static int groundGap(c_0 c_02) {
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        for (int i = n3 + 9; i <= ba.pN - 72; i += 3) {
            if (!EgoFlight.solid(n2, i) && (!EgoFlight.solid(n2 - 5, i) || !EgoFlight.solid(n2 + 5, i))) continue;
            return i - n3;
        }
        return ba.pN - 72 - n3 + 100;
    }

    private static int groundBelow(int n2, int n3) {
        for (int i = n3; i <= ba.pN - 72; i += 2) {
            if (i < 68 || !EgoFlight.solid(n2 - 6, i + 2) || !EgoFlight.solid(n2 + 6, i + 2) || !EgoFlight.clear(n2, i)) continue;
            return i;
        }
        return -1;
    }

    private static boolean flying(c_0 c_02, long l2) {
        if (c_02 == null || DH23Access.hp(c_02) <= 0L || EgoFlight.grounded(c_02)) {
            pendingSince = 0L;
            return false;
        }
        int n2 = EgoFlight.groundGap(c_02);
        int n3 = DH23Access.ypos(c_02);
        if (n2 < 45 || n3 < 72 || n3 > ba.pN - 100) {
            pendingSince = 0L;
            return false;
        }
        if (pendingSince == 0L) {
            pendingSince = l2;
        }
        return l2 - pendingSince >= (n2 >= 75 ? 700L : 1100L);
    }

    private static int step(int n2, long l2) {
        l2 = EgoFlight.clamp((int)l2, 0, 100);
        int n3 = (int)((carry += (long)n2 * l2) / 1000L);
        carry %= 1000L;
        return EgoFlight.clamp(n3, 0, 32);
    }

    private static boolean moveTo(c_0 c_02, int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7;
        double d2;
        int n8 = DH23Access.x(c_02);
        double d3 = n2 - n8;
        double d4 = Math.sqrt(d3 * d3 + (d2 = (double)(n3 - (n7 = DH23Access.ypos(c_02)))) * d2);
        if (d4 < 0.5) {
            return false;
        }
        double d5 = n8;
        double d6 = n7;
        int n9 = n8;
        int n10 = n7;
        int n11 = Math.min(n4, (int)Math.ceil(d4));
        for (int i = 0; i < n11 && EgoFlight.clear(n6 = (int)Math.round(d5 += d3 / d4), n5 = (int)Math.round(d6 += d2 / d4)); ++i) {
            EgoFlight.put(c_02, n6, n5);
        }
        return DH23Access.x(c_02) != n9 || DH23Access.ypos(c_02) != n10;
    }

    private static void vertical(c_0 c_02, int n2, int n3) {
        int n4 = DH23Access.ypos(c_02);
        int n5 = n2 < n4 ? -1 : 1;
        for (int i = 0; i < n3 && n4 != n2; ++i) {
            int n6 = n4 + n5;
            if (n5 < 0 && n6 < n2) {
                n6 = n2;
            }
            if (n5 > 0 && n6 > n2) {
                n6 = n2;
            }
            if (!EgoFlight.clear(DH23Access.x(c_02), n6)) break;
            EgoFlight.put(c_02, DH23Access.x(c_02), n6);
            n4 = n6;
        }
    }

    public static synchronized boolean tryObstacle(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        if (mode != 0 || c_02 == null || c_03 == null || subject != null && subject != c_02) {
            return false;
        }
        if (!EgoFlight.grounded(c_02)) {
            return false;
        }
        int n3 = DH23Access.x(c_02);
        if (!EgoFlight.clear(n3, (n2 = DH23Access.ypos(c_02)) - 5) || !EgoFlight.clear(n3, n2 - 28)) {
            return false;
        }
        subject = c_02;
        face = DH23Access.x(c_03) < n3 ? -1 : 1;
        obstacle = true;
        lastSafeX = n3;
        lastSafeY = n2;
        obstacleGoalX = EgoFlight.clamp(n3 + face * 110, 34, Math.max(34, ba.pM - 34));
        obstacleStarted = l2;
        EgoFlight.enter(1, l2);
        lastTick = l2;
        return true;
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2, long l3) {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        if (EgoAirDive.tick(c_02, c_03, l2)) {
            lastTick = l2;
            return true;
        }
        if (EgoAirMedium.tick(c_02, c_03, l2)) {
            lastTick = l2;
            return true;
        }
        if (c_02 == null) {
            return false;
        }
        if (subject != null && subject != c_02) {
            EgoFlight.reset();
        }
        boolean bl5 = bl4 = c_03 != null && DH23Access.hp(c_03) > 0L;
        if (mode == 0) {
            if (!bl4 || !EgoFlight.flying(c_03, l2)) {
                return false;
            }
            if (!EgoFlight.clear(DH23Access.x(c_02), DH23Access.ypos(c_02) - 3)) {
                return false;
            }
            subject = c_02;
            obstacle = false;
            lastSafeX = DH23Access.x(c_02);
            lastSafeY = DH23Access.ypos(c_02);
            face = DH23Access.x(c_03) < lastSafeX ? -1 : 1;
            EgoFlight.enter(1, l2);
            lastTick = l2;
            return true;
        }
        if (subject != c_02) {
            EgoFlight.reset();
            return false;
        }
        if (l2 - lastTick > 2500L || l2 < lastTick) {
            l3 = 50L;
        }
        lastTick = l2;
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        if (!bl4) {
            groundedSince = 0L;
            if (mode == 6) {
                return true;
            }
            if (mode != 7) {
                EgoFlight.enter(7, l2);
            }
            return true;
        }
        int n4 = DH23Access.x(c_03);
        int n5 = DH23Access.ypos(c_03);
        if (n4 != n2) {
            int n6 = face = n4 < n2 ? -1 : 1;
        }
        if (bl3 = EgoFlight.grounded(c_03)) {
            if (groundedSince == 0L) {
                groundedSince = l2;
            }
        } else {
            groundedSince = 0L;
        }
        boolean bl6 = bl2 = !obstacle && groundedSince != 0L && l2 - groundedSince >= 250L;
        if (mode == 7) {
            if (obstacle || bl3) {
                EgoFlight.enter(5, l2);
            } else {
                EgoFlight.enter(2, l2);
            }
            return true;
        }
        if (mode == 1) {
            int n7;
            int n8 = (int)Math.min(10L, Math.max(0L, l2 - modeSince) * 18L / 1000L);
            int n9 = PATH_X[n8] - PATH_X[lastTakeoffFrame];
            int n10 = PATH_Y[n8] - PATH_Y[lastTakeoffFrame];
            if (n9 != 0 || n10 != 0) {
                n7 = (int)Math.ceil(Math.sqrt((double)n9 * (double)n9 + (double)n10 * (double)n10));
                EgoFlight.moveTo(c_02, DH23Access.x(c_02) + n9, DH23Access.ypos(c_02) + n10, n7);
            }
            lastTakeoffFrame = n8;
            n7 = EgoFlight.step(215, l3);
            if (n7 > 0) {
                EgoFlight.vertical(c_02, DH23Access.ypos(c_02) - n7, n7);
            }
            if (l2 - modeSince >= 612L) {
                if (!EgoFlight.clear(DH23Access.x(c_02), DH23Access.ypos(c_02))) {
                    EgoFlight.enter(5, l2);
                } else {
                    EgoFlight.enter(2, l2);
                }
            }
            return true;
        }
        if (mode == 2) {
            if (bl2) {
                EgoFlight.enter(5, l2);
                return true;
            }
            if (l2 - modeSince >= 234L) {
                EgoFlight.enter(3, l2);
            }
            return true;
        }
        if (mode == 3 || mode == 4) {
            if (bl2) {
                EgoFlight.enter(5, l2);
                return true;
            }
            if (obstacle) {
                if (EgoFlight.abs(obstacleGoalX - n2) < 12 || l2 - obstacleStarted > 3500L) {
                    EgoFlight.enter(5, l2);
                    return true;
                }
                int n11 = EgoFlight.step(310, l3);
                if (n11 > 0 && !EgoFlight.moveTo(c_02, obstacleGoalX, n3, n11)) {
                    int n12 = DH23Access.ypos(c_02);
                    EgoFlight.vertical(c_02, n12 - 12, 12);
                    if (n12 == DH23Access.ypos(c_02)) {
                        EgoFlight.enter(5, l2);
                    }
                }
                return true;
            }
            int n13 = n4 - n2;
            int n14 = n5 - n3;
            if (n13 * n13 + n14 * n14 <= 1600) {
                if (mode != 4) {
                    EgoFlight.enter(4, l2);
                }
                return true;
            }
            if (mode == 4) {
                if (l2 - modeSince < 450L) {
                    return true;
                }
                EgoFlight.enter(2, l2);
                return true;
            }
            int n15 = EgoFlight.step(310, l3);
            if (n15 > 0 && !EgoFlight.moveTo(c_02, n4, n5, n15)) {
                int n16 = DH23Access.ypos(c_02);
                EgoFlight.vertical(c_02, n16 - 12, 12);
                if (DH23Access.ypos(c_02) == n16) {
                    EgoFlight.enter(5, l2);
                }
            }
            return true;
        }
        if (mode == 5) {
            int n17;
            int n18 = EgoFlight.clamp(obstacle ? obstacleGoalX : n4, 34, Math.max(34, ba.pM - 34));
            if (EgoFlight.abs(n18 - n2) > 8 && (n17 = EgoFlight.step(200, l3)) > 0) {
                EgoFlight.moveTo(c_02, n18, n3, n17);
            }
            if ((n17 = EgoFlight.groundBelow(n2 = DH23Access.x(c_02), n3 = DH23Access.ypos(c_02))) < 0) {
                int[] nArray = new int[]{-16, 16, -32, 32, -64, 64};
                for (int i = 0; i < nArray.length; ++i) {
                    int n19 = EgoFlight.clamp(n2 + nArray[i], 34, Math.max(34, ba.pM - 34));
                    if (!EgoFlight.clear(n19, n3) || EgoFlight.groundBelow(n19, n3) < 0) continue;
                    EgoFlight.moveTo(c_02, n19, n3, EgoFlight.step(200, l3));
                    break;
                }
                if (obstacle && l2 - modeSince > 5000L && EgoFlight.clear(lastSafeX, lastSafeY)) {
                    EgoFlight.put(c_02, lastSafeX, lastSafeY);
                    EgoFlight.enter(6, l2);
                }
                return true;
            }
            int n20 = EgoFlight.step(225, l3);
            if (n20 > 0) {
                EgoFlight.vertical(c_02, n17, n20);
            }
            if (EgoFlight.abs(DH23Access.ypos(c_02) - n17) <= 1) {
                EgoFlight.put(c_02, DH23Access.x(c_02), n17);
                EgoFlight.enter(6, l2);
            }
            return true;
        }
        if (mode == 6) {
            if (l2 - modeSince >= 336L) {
                EgoFlight.reset();
                return false;
            }
            return true;
        }
        EgoFlight.reset();
        return false;
    }

    private static Image load(Image[] imageArray, int n2, String string) {
        if (imageArray[n2] != null) {
            return imageArray[n2];
        }
        try {
            String string2 = n2 < 10 ? "00" + n2 : "0" + n2;
            imageArray[n2] = Image.createImage((String)(string + string2 + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return imageArray[n2];
    }

    public static synchronized boolean render(c_0 c_02, q_0 q_02) {
        int n2;
        if (subject != c_02 || mode == 0 || c_02 == null || q_02 == null) {
            return false;
        }
        Image image = null;
        int n3 = 0;
        int n4 = 0;
        long l2 = Math.max(0L, System.currentTimeMillis() - modeSince);
        if (mode == 1) {
            n2 = (int)Math.min(10L, l2 * 18L / 1000L);
            image = EgoFlight.load(takeoff, n2, "/x1/ego_flight/Dragon_Rush_Pt4_");
            n3 = UP_PX[n2];
            n4 = UP_PY[n2];
        } else if (mode == 5 || mode == 6 || mode == 7 || mode == 4) {
            n2 = mode == 5 ? 3 : (mode == 7 || mode == 4 ? 1 : 3 - EgoFlight.clamp((int)(l2 / 84L), 0, 3));
            image = EgoFlight.load(pulando, n2, "/x1/ego_flight/Pulando_");
            n3 = JUMP_PX[n2];
            n4 = JUMP_PY[n2];
        } else {
            return false;
        }
        if (image == null) {
            return true;
        }
        n2 = image.getWidth();
        int n5 = image.getHeight();
        int n6 = face < 0 ? n2 - n3 : n3;
        try {
            q_02.a(image, 0, 0, n2, n5, face < 0 ? 2 : 0, DH23Access.x(c_02) - n6, DH23Access.ypos(c_02) - n4, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    public static synchronized boolean showingDash(c_0 c_02) {
        return subject == c_02 && (mode == 2 || mode == 3);
    }

    public static synchronized int dashPhase(c_0 c_02) {
        return subject == c_02 && mode == 2 ? 1 : 2;
    }

    public static synchronized long dashElapsed(c_0 c_02) {
        return subject == c_02 ? Math.max(0L, System.currentTimeMillis() - modeSince) : 0L;
    }

    static {
        face = 1;
        takeoff = new Image[11];
        pulando = new Image[4];
        UP_PX = new int[]{21, 26, 32, 63, 93, 124, 127, 149, 155, 158, 31};
        UP_PY = new int[]{54, 52, 51, 54, 54, 49, 46, 46, 46, 46, 46};
        PATH_X = new int[]{0, 0, 0, 19, 44, 73, 87, 103, 105, 106, 106};
        PATH_Y = new int[]{0, 0, 0, -26, -67, -83, -75, -73, -71, -71, -71};
        JUMP_PX = new int[]{12, 11, 11, 13};
        JUMP_PY = new int[]{57, 45, 49, 57};
    }

    public static int groundAt(int n2, int n3) {
        return EgoFlight.groundBelow(n2, n3);
    }

    public static synchronized void setDivePhase(int n2, long l2) {
        obstacle = false;
        EgoFlight.enter(n2, l2);
        lastTick = l2;
    }
}

