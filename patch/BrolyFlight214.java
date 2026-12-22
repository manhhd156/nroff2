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
import patch.BrolyBattleStats395;
import patch.BrolyHeavy214;
import patch.BrolyLightKiOnHit353;
import patch.BrolyMedium214;
import patch.DH23Access;

public final class BrolyFlight214 {
    private static final int MAP = 214;
    private static final int OFF = 0;
    private static final int TAKEOFF = 1;
    private static final int START = 2;
    private static final int DASH = 3;
    private static final int HOVER = 4;
    private static final int DESCEND = 5;
    private static final int LAND = 6;
    private static final int AIR_LIGHT = 7;
    private static final int UP_SPEED = 215;
    private static final int DASH_SPEED = 310;
    private static final int DOWN_SPEED = 225;
    private static final long TAKEOFF_MS = 612L;
    private static final long START_MS = 234L;
    private static final long LAND_MS = 336L;
    private static final long AIR_LIGHT_REST_MS = 160L;
    private static final int AIR_LIGHT_FPS = 17;
    private static final int[] AIR_LIGHT_TIMING = new int[]{1, 1, 1, 2, 1};
    private static final String[] ANIMATIONS = new String[]{"Dragon_Rush_Pt4", "Dash_Start", "Dash", "Pulando", "Attack_Light_Aereo", "Attack_Medium_Aereo", "Attack_Heavy_Aereo"};
    private static final int[][] PIVOT_X = new int[][]{{20, 25, 31, 36, 40, 42, 31, 37, 38, 39, 31}, {27, 32, 37, 35}, {49, 49}, {21, 21, 20, 16}, {26, 29, 21, 18, 20}, {20, 23, 31, 31, 20}, {22, 27, 19, 19, 19}};
    private static final int[][] PIVOT_Y = new int[][]{{57, 57, 57, 74, 113, 124, 120, 120, 120, 120, 43}, {55, 55, 56, 46}, {57, 60}, {68, 60, 55, 72}, {51, 57, 55, 55, 60}, {55, 65, 57, 57, 60}, {57, 55, 37, 30, 30}};
    private static c_0 owner;
    private static int mode;
    private static int face;
    private static long modeSince;
    private static long airborneSince;
    private static long playerGroundedSince;
    private static int safeGroundY;
    private static boolean crossingObstacle;
    private static int obstacleGoalX;
    private static long airLightRestUntil;
    private static boolean airLightHit;
    private static int airAttackVariant;
    private static int completedAirLights;
    private static int completedAirTotal;
    private static Field anchorX;
    private static Field anchorY;
    private static String cachedPath;
    private static Image cachedImage;

    private BrolyFlight214() {
    }

    public static synchronized void reset() {
        owner = null;
        mode = 0;
        modeSince = 0L;
        airborneSince = 0L;
        playerGroundedSince = 0L;
        crossingObstacle = false;
        obstacleGoalX = 0;
        airLightRestUntil = 0L;
        airLightHit = false;
        airAttackVariant = 0;
        completedAirLights = 0;
        completedAirTotal = 0;
    }

    private static void enter(int n2, long l2) {
        if (mode != n2) {
            mode = n2;
            modeSince = l2;
        }
    }

    private static void position(c_0 c_02, int n2, int n3) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        try {
            if (anchorX == null || anchorY == null) {
                for (Field field : c_0.class.getDeclaredFields()) {
                    if (field.getType() != Integer.TYPE) continue;
                    if ("g".equals(field.getName())) {
                        field.setAccessible(true);
                        anchorX = field;
                        continue;
                    }
                    if (!"h".equals(field.getName())) continue;
                    field.setAccessible(true);
                    anchorY = field;
                }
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
                if (!BrolyFlight214.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return true;
    }

    private static int groundGap(c_0 c_02) {
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        for (int i = n3 + 9; i < ba.pN - 72; i += 3) {
            if (!BrolyFlight214.solid(n2, i) && (!BrolyFlight214.solid(n2 - 5, i) || !BrolyFlight214.solid(n2 + 5, i))) continue;
            return i - n3;
        }
        return ba.pN - 72 - n3 + 100;
    }

    private static boolean playerAirborne(c_0 c_02, long l2) {
        int n2 = DH23Access.ypos(c_02);
        if (n2 < 72 || n2 > ba.pN - 100) {
            airborneSince = 0L;
            return false;
        }
        int n3 = BrolyFlight214.groundGap(c_02);
        if (n3 < 45) {
            airborneSince = 0L;
            return false;
        }
        if (airborneSince == 0L) {
            airborneSince = l2;
        }
        return l2 - airborneSince >= (n3 >= 75 ? 700L : 1100L);
    }

    private static void launch(c_0 c_02, int n2, long l2, boolean bl2) {
        owner = c_02;
        face = n2;
        safeGroundY = DH23Access.ypos(c_02);
        crossingObstacle = bl2;
        obstacleGoalX = DH23Access.x(c_02) + n2 * 155;
        playerGroundedSince = 0L;
        BrolyFlight214.enter(1, l2);
    }

    private static int step(int n2, long l2) {
        return l2 <= 0L ? 0 : (int)Math.max(1L, (long)n2 * l2 / 1000L);
    }

    private static int airLightFrame(long l2) {
        long l3 = 0L;
        for (int i = 0; i < AIR_LIGHT_TIMING.length; ++i) {
            if (l2 >= (l3 += (long)AIR_LIGHT_TIMING[i] * 1000L / 17L)) continue;
            return i;
        }
        return AIR_LIGHT_TIMING.length;
    }

    private static void hitAirLight(c_0 c_02, c_0 c_03, long l2) {
        if (airLightHit) {
            return;
        }
        airLightHit = true;
        if (c_03 == null || !DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        if (airAttackVariant == 1) {
            BrolyMedium214.onAerialHit(c_02, c_03, face, l2);
            return;
        }
        if (airAttackVariant == 2) {
            BrolyHeavy214.onAerialHit(c_02, c_03, face, l2);
            return;
        }
        int n2 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        if (Math.abs(n2) > 47 || Math.abs(n3) > 55 || n2 * face < -8) {
            return;
        }
        BrolyBattleStats395.airLight(c_03, 1L);
        BrolyLightKiOnHit353.onAerialHit();
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && owner == c_02 && mode != 0;
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        boolean bl2;
        int n3;
        if (ba.pU != 214 || c_02 == null) {
            BrolyFlight214.reset();
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyFlight214.reset();
        }
        int n4 = DH23Access.x(c_02);
        int n5 = DH23Access.ypos(c_02);
        int n6 = c_03 == null ? n4 : DH23Access.x(c_03);
        int n7 = n3 = c_03 == null ? safeGroundY : DH23Access.ypos(c_03);
        if (mode == 0) {
            boolean bl3;
            if (c_03 == null) {
                return false;
            }
            boolean bl4 = bl3 = Math.abs(n6 - n4) > 65 && !BrolyFlight214.clear(n4 + n2 * 23, n5) && BrolyFlight214.clear(n4, n5 - 8);
            if (bl3 || BrolyFlight214.playerAirborne(c_03, l2) && BrolyFlight214.clear(n4, n5 - 3)) {
                BrolyFlight214.launch(c_02, n2, l2, bl3);
                return true;
            }
            return false;
        }
        if (c_03 == null) {
            crossingObstacle = false;
            if (mode != 5 && mode != 6) {
                BrolyFlight214.enter(5, l2);
            }
        } else if (BrolyFlight214.groundGap(c_03) < 45) {
            if (playerGroundedSince == 0L) {
                playerGroundedSince = l2;
            }
        } else {
            playerGroundedSince = 0L;
        }
        boolean bl5 = bl2 = !crossingObstacle && playerGroundedSince != 0L && l2 - playerGroundedSince >= 250L;
        if (mode != 7) {
            face = n2;
        }
        if (mode == 7) {
            long l4 = Math.max(0L, l2 - modeSince);
            if (!airLightHit && BrolyFlight214.airLightFrame(l4) >= 2) {
                BrolyFlight214.hitAirLight(c_02, c_03, l2);
            }
            if (BrolyFlight214.airLightFrame(l4) >= AIR_LIGHT_TIMING.length) {
                if (airAttackVariant == 0) {
                    ++completedAirLights;
                    ++completedAirTotal;
                }
                airLightRestUntil = l2 + 160L;
                if (c_03 == null || bl2) {
                    BrolyFlight214.enter(5, l2);
                } else if (Math.abs(n6 - n4) > 65 || Math.abs(n3 - n5) > 38) {
                    BrolyFlight214.enter(Math.abs(n6 - n4) >= 112 ? 2 : 3, l2);
                } else {
                    BrolyFlight214.enter(4, l2);
                }
            }
            return true;
        }
        if (mode == 1) {
            int n8 = BrolyFlight214.step(215, l3);
            if (n8 > 0 && BrolyFlight214.clear(n4, n5 - n8)) {
                BrolyFlight214.position(c_02, n4, n5 - n8);
            }
            if (l2 - modeSince >= 612L) {
                BrolyFlight214.enter(BrolyFlight214.clear(DH23Access.x(c_02), DH23Access.ypos(c_02)) ? 2 : 5, l2);
            }
            return true;
        }
        if (mode == 2) {
            if (bl2) {
                BrolyFlight214.enter(5, l2);
            } else if (l2 - modeSince >= 234L) {
                BrolyFlight214.enter(3, l2);
            }
            return true;
        }
        if (mode == 3) {
            if (bl2) {
                BrolyFlight214.enter(5, l2);
                return true;
            }
            int n9 = n6 - n4;
            int n10 = n3 - n5;
            if (Math.abs(n9) <= 40 && Math.abs(n10) <= 28) {
                if (crossingObstacle) {
                    crossingObstacle = false;
                }
                BrolyFlight214.enter(4, l2);
                return true;
            }
            int n11 = BrolyFlight214.step(310, l3);
            double d2 = Math.sqrt((double)n9 * (double)n9 + (double)n10 * (double)n10);
            if (n11 > 0 && d2 > 0.0) {
                int n12;
                int n13 = n4 + (int)Math.round((double)(n11 * n9) / d2);
                if (BrolyFlight214.clear(n13, n12 = n5 + (int)Math.round((double)(n11 * n10) / d2))) {
                    BrolyFlight214.position(c_02, n13, n12);
                } else if (BrolyFlight214.clear(n4, n5 - n11)) {
                    BrolyFlight214.position(c_02, n4, n5 - n11);
                } else if (BrolyFlight214.clear(n13, n5)) {
                    BrolyFlight214.position(c_02, n13, n5);
                }
            }
            if (crossingObstacle && face * (DH23Access.x(c_02) - obstacleGoalX) >= -40) {
                crossingObstacle = false;
            }
            return true;
        }
        if (mode == 4) {
            if (bl2) {
                BrolyFlight214.enter(5, l2);
            } else if (Math.abs(n6 - n4) > 65 || Math.abs(n3 - n5) > 38) {
                BrolyFlight214.enter(Math.abs(n6 - n4) >= 112 ? 2 : 3, l2);
            } else if (c_03 != null && l2 >= airLightRestUntil && Math.abs(n6 - n4) <= 45 && Math.abs(n3 - n5) <= 48 && DH23Access.hp(c_03) > 0L) {
                airLightHit = false;
                int n14 = completedAirTotal >= 8 ? 2 : (airAttackVariant = completedAirLights >= 5 ? 1 : 0);
                if (airAttackVariant == 1) {
                    completedAirLights = 0;
                }
                if (airAttackVariant == 2) {
                    completedAirTotal = 0;
                }
                face = n6 < n4 ? -1 : (n6 > n4 ? 1 : n2);
                BrolyFlight214.enter(7, l2);
            }
            return true;
        }
        if (mode == 5) {
            int n15 = BrolyFlight214.step(225, l3);
            int n16 = Math.min(safeGroundY, n5 + n15);
            if (n16 >= safeGroundY) {
                BrolyFlight214.position(c_02, n4, safeGroundY);
                BrolyFlight214.enter(6, l2);
            } else if (n15 > 0 && BrolyFlight214.clear(n4, n16)) {
                BrolyFlight214.position(c_02, n4, n16);
            } else {
                BrolyFlight214.position(c_02, n4, safeGroundY);
                BrolyFlight214.enter(6, l2);
            }
            return true;
        }
        if (mode == 6) {
            if (l2 - modeSince >= 336L) {
                BrolyFlight214.position(c_02, n4, safeGroundY);
                BrolyFlight214.reset();
                return false;
            }
            return true;
        }
        return false;
    }

    private static String path(int n2, int n3) {
        String string = n3 < 10 ? "00" + n3 : "0" + n3;
        return "/broly214/player/" + ANIMATIONS[n2] + "/frame_" + string + ".png";
    }

    private static Image image(String string) {
        if (!string.equals(cachedPath)) {
            cachedPath = string;
            try {
                cachedImage = Image.createImage((String)string);
            }
            catch (Throwable throwable) {
                cachedImage = null;
            }
        }
        return cachedImage;
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02, int n2) {
        int n3;
        int n4;
        if (q_02 == null || c_02 == null || c_02 != owner || mode == 0) {
            return false;
        }
        long l2 = Math.max(0L, System.currentTimeMillis() - modeSince);
        if (mode == 1) {
            n4 = 0;
            n3 = (int)Math.min(10L, l2 * 18L / 1000L);
        } else if (mode == 2) {
            n4 = 1;
            n3 = (int)Math.min(3L, l2 * 18L / 1000L);
        } else if (mode == 3) {
            n4 = 2;
            n3 = (int)(l2 * 15L / 1000L % 2L);
        } else if (mode == 7) {
            n4 = airAttackVariant == 2 ? 6 : (airAttackVariant == 1 ? 5 : 4);
            n3 = Math.min(AIR_LIGHT_TIMING.length - 1, BrolyFlight214.airLightFrame(l2));
        } else {
            n4 = 3;
            n3 = mode == 5 ? 3 : (mode == 6 ? 3 - (int)Math.min(3L, l2 * 4L / 336L) : 1);
        }
        Image image = BrolyFlight214.image(BrolyFlight214.path(n4, n3));
        if (image == null) {
            return false;
        }
        int n5 = image.getWidth();
        int n6 = PIVOT_X[n4][n3];
        int n7 = PIVOT_Y[n4][n3];
        int n8 = DH23Access.x(c_02);
        int n9 = DH23Access.ypos(c_02);
        try {
            int n10;
            int n11 = n10 = mode == 7 ? face : n2;
            if (n10 < 0) {
                q_02.a(image, 0, 0, n5, image.getHeight(), 2, n8 - (n5 - n6), n9 - n7, 20);
            } else {
                q_02.a(image, n8 - n6, n9 - n7, 20);
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized int modeForTest() {
        return mode;
    }

    public static synchronized boolean airLightHitForTest() {
        return airLightHit;
    }

    public static synchronized int safeGroundYForHeavy() {
        return safeGroundY;
    }

    static {
        face = 1;
    }
}

