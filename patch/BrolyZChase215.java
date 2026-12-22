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
import java.util.Random;
import javax.microedition.lcdui.Image;
import patch.BrolyZAerialBaixo215;
import patch.BrolyZAerialHeavy215;
import patch.BrolyZAerialSpecial215;
import patch.BrolyZEraserCannonBridge215;
import patch.BrolyZHeavy215;
import patch.BrolyZIntro215;
import patch.BrolyZKiCharge215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZLight215;
import patch.BrolyZMedium215;
import patch.BrolyZShellPowered215;
import patch.BrolyZSparking215;
import patch.BrolyZSpecial215;
import patch.BrolyZSpecialChoice215;
import patch.BrolyZUltimateMeteor215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;

public final class BrolyZChase215 {
    private static final int MAP = 215;
    private static final int SPAWN_X = 1100;
    private static final int SPAWN_Y_HINT = 528;
    private static final int IDLE = 0;
    private static final int START = 1;
    private static final int DASH = 2;
    private static final int TAKEOFF = 3;
    private static final int AIR_START = 4;
    private static final int AIR_DASH = 5;
    private static final int HOVER = 6;
    private static final int DESCEND = 7;
    private static final int LAND = 8;
    private static final int STOP_DISTANCE = 18;
    private static final int START_DISTANCE = 24;
    private static final int SPEED = 310;
    private static final int UP_SPEED = 215;
    private static final int DOWN_SPEED = 225;
    private static final int AIR_STOP_DISTANCE = 40;
    private static final long TAKEOFF_MS = 667L;
    private static final long HOVER_MS = 450L;
    private static final long LAND_MS = 250L;
    private static final int FLOOR_VISUAL_OFFSET = 6;
    private static final long START_MS = 234L;
    private static final long MIN_DASH_MS = 70L;
    private static final int SPECIAL_REQUIRED_LIGHT_CHAINS = 8;
    private static final int SPECIAL_REQUIRED_KI = 100;
    private static final BrolyZSpecialChoice215 SPECIAL_CHOOSER = new BrolyZSpecialChoice215(new Random());
    private static final Random ERASER_RANDOM = new Random();
    private static int pendingEraserChoice = -1;
    private static final String[] ANIMS = new String[]{"Parado", "Dash_Start", "Dash", "Pulando", "CaidoAposPulo"};
    private static final int[][] ORIGIN_X = new int[][]{{28, 29, 29, 29}, {42, 48, 60, 62, 42, 43, 43}, {125, 107, 110, 128}, {27, 28, 24, 21}, {25, 25}};
    private static final int[][] ORIGIN_Y = new int[][]{{77, 77, 77, 77}, {67, 77, 93, 89, 67, 65, 66}, {88, 88, 84, 83}, {76, 62, 71, 78}, {51, 66}};
    private static c_0 tracked;
    private static int state;
    private static int facing;
    private static int feetX;
    private static int feetY;
    private static long stateAt;
    private static long lastAt;
    private static long movementRemainder;
    private static long dashKiRemainder;
    private static long pendingAirSince;
    private static long groundedSince;
    private static int lastGroundY;
    private static long nextFloorProbe;
    private static int descentFloorY;
    private static final String[] cachedPaths;
    private static final Image[] cachedFrames;
    private static int cacheCursor;
    private static int floorBlock;
    private static int floorHint;
    private static int floorResult;

    private BrolyZChase215() {
    }

    public static synchronized void resetBase() {
        BrolyZKiCharge215.reset();
        BrolyZKiEnergy215.reset();
        BrolyZSparking215.reset();
        BrolyZSpecial215.reset();
        BrolyZAerialSpecial215.reset();
        BrolyZEraserCannonBridge215.reset();
        BrolyZLight215.reset();
        BrolyZMedium215.reset();
        BrolyZHeavy215.reset();
        BrolyZAerialBaixo215.reset();
        BrolyZAerialHeavy215.reset();
        tracked = null;
        state = 0;
        facing = 1;
        feetX = 1100;
        feetY = 528;
        stateAt = 0L;
        lastAt = 0L;
        movementRemainder = 0L;
        dashKiRemainder = 0L;
        SPECIAL_CHOOSER.reset();
        pendingEraserChoice = -1;
        pendingAirSince = 0L;
        groundedSince = 0L;
        lastGroundY = 528;
        nextFloorProbe = 0L;
        descentFloorY = -1;
        floorBlock = Integer.MIN_VALUE;
    }

    public static boolean specialEligibleForTest(int n2, int n3, int n4, long l2, long l3, boolean bl2, int n5) {
        return (long)n2 - (long)n3 >= 8L && n4 >= 100 && l2 >= l3 && !bl2 && Math.abs(n5) <= 80;
    }

    static boolean chooseAerialSpecial(Random random) {
        return random.nextBoolean();
    }

    private static boolean solid(int n2, int n3) {
        try {
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized int groundAt(int n2, int n3) {
        int n4;
        if (ba.pU != 215 || ba.pN <= 0) {
            return n3;
        }
        int n5 = n2 / 12;
        if (n5 == floorBlock && Math.abs(n3 - floorHint) <= 16 && floorResult != Integer.MIN_VALUE) {
            return floorResult;
        }
        int n6 = n3 - 6;
        if (n6 > 1 && BrolyZChase215.solid(n2, n6) && !BrolyZChase215.solid(n2, n6 - 1)) {
            floorBlock = n5;
            floorHint = n3;
            floorResult = n3;
            return n3;
        }
        int n7 = ba.aA > 0 ? ba.aA : 24;
        int n8 = Math.max(2, n3 - 3 * n7);
        int n9 = Math.min(ba.pN - 2, n3 + 5 * n7);
        int n10 = Integer.MAX_VALUE;
        int n11 = Integer.MIN_VALUE;
        for (n4 = n8; n4 <= n9; ++n4) {
            if (!BrolyZChase215.solid(n2, n4) || BrolyZChase215.solid(n2, n4 - 1)) continue;
            if (n4 >= n3 - n7 / 2 && n4 < n10) {
                n10 = n4;
                continue;
            }
            if (n4 >= n3 - n7 / 2 || n4 <= n11) continue;
            n11 = n4;
        }
        n4 = n10 != Integer.MAX_VALUE ? n10 + 6 : (n11 != Integer.MIN_VALUE ? n11 + 6 : (n3 == 528 ? n3 + 6 : n3));
        floorBlock = n5;
        floorHint = n3;
        floorResult = n4;
        return n4;
    }

    private static void enter(int n2, long l2) {
        if (state != n2) {
            state = n2;
            stateAt = l2;
            movementRemainder = 0L;
            dashKiRemainder = 0L;
            if (n2 == 7) {
                descentFloorY = -1;
                nextFloorProbe = 0L;
            }
        }
    }

    private static boolean airborneState() {
        return state >= 3;
    }

    private static boolean playerGrounded(c_0 c_02) {
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        for (int i = 1; i <= 8; ++i) {
            if (!BrolyZChase215.solid(n2, n3 + i) && (!BrolyZChase215.solid(n2 - 5, n3 + i) || !BrolyZChase215.solid(n2 + 5, n3 + i))) continue;
            return true;
        }
        return false;
    }

    private static int playerGroundGap(c_0 c_02) {
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        for (int i = n3 + 9; i <= ba.pN - 72; i += 3) {
            if (!BrolyZChase215.solid(n2, i) && (!BrolyZChase215.solid(n2 - 5, i) || !BrolyZChase215.solid(n2 + 5, i))) continue;
            return i - n3;
        }
        return ba.pN - 72 - n3 + 100;
    }

    private static boolean sustainedAir(c_0 c_02, long l2) {
        if (c_02 == null || BrolyZChase215.playerGrounded(c_02)) {
            pendingAirSince = 0L;
            return false;
        }
        int n2 = BrolyZChase215.playerGroundGap(c_02);
        int n3 = DH23Access.ypos(c_02);
        if (n2 < 45 || n3 < 72 || n3 > ba.pN - 100) {
            pendingAirSince = 0L;
            return false;
        }
        if (pendingAirSince == 0L) {
            pendingAirSince = l2;
        }
        return l2 - pendingAirSince >= (n2 >= 75 ? 700L : 1100L);
    }

    private static boolean bodyClear(int n2, int n3) {
        if (n2 < 34 || n2 > ba.pM - 34 || n3 < 74 || n3 > ba.pN - 72) {
            return false;
        }
        for (int i = -8; i <= 8; i += 8) {
            for (int j = 3; j <= 63; j += 30) {
                if (!BrolyZChase215.solid(n2 + i, n3 - 6 - j)) continue;
                return false;
            }
        }
        return true;
    }

    private static boolean moveTo(int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7 = n2 - feetX;
        int n8 = n3 - feetY;
        double d2 = Math.sqrt((double)n7 * (double)n7 + (double)n8 * (double)n8);
        if (d2 < 0.5 || n4 <= 0) {
            return false;
        }
        int n9 = Math.min(n4, (int)Math.ceil(d2));
        double d3 = feetX;
        double d4 = feetY;
        boolean bl2 = false;
        for (int i = 0; i < n9 && BrolyZChase215.bodyClear(n6 = (int)Math.round(d3 += (double)n7 / d2), n5 = (int)Math.round(d4 += (double)n8 / d2)); ++i) {
            feetX = n6;
            feetY = n5;
            bl2 = true;
        }
        return bl2;
    }

    private static int airStep(int n2, long l2) {
        int n3 = (int)((movementRemainder += (long)n2 * l2) / 1000L);
        movementRemainder %= 1000L;
        return Math.min(32, Math.max(0, n3));
    }

    private static boolean payDashKi(long l2) {
        if (l2 <= 0L) {
            return true;
        }
        dashKiRemainder += l2;
        while (dashKiRemainder >= 100L) {
            if (!BrolyZKiEnergy215.spend(BrolyZKiEnergy215.dashCostPer100ms())) {
                dashKiRemainder = 0L;
                return false;
            }
            dashKiRemainder -= 100L;
        }
        return true;
    }

    private static int surfaceBelow(int n2, int n3) {
        int n4;
        for (int i = n4 = Math.max(72, n3 - 6 - 4); i <= ba.pN - 72; ++i) {
            if (!BrolyZChase215.solid(n2 - 6, i) || !BrolyZChase215.solid(n2 + 6, i) || BrolyZChase215.solid(n2, i - 1)) continue;
            return i + 6;
        }
        return -1;
    }

    private static void tickAir(c_0 c_02, boolean bl2, long l2, long l3) {
        boolean bl3;
        boolean bl4;
        if (bl2 && DH23Access.x(c_02) != feetX) {
            facing = DH23Access.x(c_02) > feetX ? 1 : -1;
        }
        boolean bl5 = bl4 = !bl2 || BrolyZChase215.playerGrounded(c_02);
        if (bl4) {
            if (groundedSince == 0L) {
                groundedSince = l2;
            }
        } else {
            groundedSince = 0L;
        }
        boolean bl6 = bl3 = !bl2 || groundedSince != 0L && l2 - groundedSince >= 250L;
        if (state == 3) {
            int n2 = BrolyZChase215.airStep(215, l3);
            if (n2 > 0 && !BrolyZChase215.moveTo(feetX, feetY - n2, n2)) {
                BrolyZChase215.enter(7, l2);
                return;
            }
            if (l2 - stateAt >= 667L) {
                BrolyZChase215.enter(bl3 ? 7 : 4, l2);
            }
            return;
        }
        if (state == 4) {
            if (bl3) {
                BrolyZChase215.enter(7, l2);
            } else if (l2 - stateAt >= 234L) {
                BrolyZChase215.enter(5, l2);
            }
            return;
        }
        if (state == 5 || state == 6) {
            int n3;
            if (bl3) {
                BrolyZChase215.enter(7, l2);
                return;
            }
            if (!bl2) {
                return;
            }
            int n4 = DH23Access.x(c_02) - feetX;
            if ((long)n4 * (long)n4 + (long)(n3 = DH23Access.ypos(c_02) - feetY) * (long)n3 <= 1600L) {
                BrolyZChase215.enter(6, l2);
                return;
            }
            if (state == 6) {
                if (l2 - stateAt >= 450L) {
                    BrolyZChase215.enter(4, l2);
                }
                return;
            }
            if (!BrolyZChase215.payDashKi(l3)) {
                BrolyZChase215.enter(6, l2);
                return;
            }
            int n5 = BrolyZChase215.airStep(310, l3);
            if (n5 > 0 && !BrolyZChase215.moveTo(DH23Access.x(c_02), DH23Access.ypos(c_02), n5)) {
                BrolyZChase215.enter(7, l2);
            }
            return;
        }
        if (state == 7) {
            int n6;
            if (l2 >= nextFloorProbe) {
                descentFloorY = BrolyZChase215.surfaceBelow(feetX, feetY);
                nextFloorProbe = l2 + 200L;
            }
            if (descentFloorY < 0) {
                int n7 = bl2 ? DH23Access.x(c_02) : 1100;
                int n8 = BrolyZChase215.airStep(200, l3);
                if (n8 > 0) {
                    BrolyZChase215.moveTo(n7, feetY, n8);
                }
                return;
            }
            int n9 = BrolyZChase215.airStep(225, l3);
            if (n9 > 0 && (n6 = Math.min(descentFloorY, feetY + n9)) > feetY && !BrolyZChase215.moveTo(feetX, n6, n6 - feetY)) {
                descentFloorY = feetY;
            }
            if (feetY >= descentFloorY - 1) {
                lastGroundY = feetY = descentFloorY;
                BrolyZChase215.enter(8, l2);
            }
            return;
        }
        if (state == 8 && l2 - stateAt >= 250L) {
            lastGroundY = feetY = BrolyZChase215.groundAt(feetX, lastGroundY);
            groundedSince = 0L;
            pendingAirSince = 0L;
            BrolyZChase215.enter(0, l2);
        }
    }

    public static synchronized void tickBase(c_0 c_02) {
        boolean bl2;
        int n2;
        c_0 c_03;
        if (!(ba.pU == 215 && c_02 != null && BrolyZWorldBoss215.isBossActor(c_02) && BrolyZIntro215.isFinished() && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L)) {
            BrolyZChase215.reset();
            return;
        }
        long l2 = System.currentTimeMillis();
        if (tracked != c_02) {
            BrolyZKiCharge215.reset();
            BrolyZKiEnergy215.reset();
            BrolyZSparking215.reset();
            BrolyZSpecial215.reset();
            BrolyZAerialSpecial215.reset();
            BrolyZEraserCannonBridge215.reset();
            SPECIAL_CHOOSER.reset();
            pendingEraserChoice = -1;
            tracked = c_02;
            feetX = 1100;
            feetY = BrolyZChase215.groundAt(1100, 528);
            facing = 1;
            state = 0;
            stateAt = l2;
            lastAt = l2;
            movementRemainder = 0L;
            dashKiRemainder = 0L;
            pendingAirSince = 0L;
            groundedSince = 0L;
            lastGroundY = feetY;
        }
        long l3 = l2 - lastAt;
        lastAt = l2;
        if (l3 < 0L) {
            l3 = 0L;
        }
        if (l3 > 100L) {
            l3 = 100L;
        }
        boolean bl3 = (c_03 = DH23Access.player()) != null && c_03 != c_02 && DH23Access.alive(c_03) && DH23Access.hp(c_03) > 0L;
        BrolyZSpecial215.updateProjectile(c_02, bl3 ? c_03 : null, l2);
        BrolyZAerialSpecial215.updateProjectile(c_02, bl3 ? c_03 : null, l2);
        BrolyZEraserCannonBridge215.updateProjectile(c_02, bl3 ? c_03 : null, l2);
        if (BrolyZEraserCannonBridge215.activeFor(c_02) && BrolyZEraserCannonBridge215.tickActive(c_02, bl3 ? c_03 : null, l2)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZSpecial215.activeFor(c_02) && BrolyZSpecial215.tickActive(c_02, l2)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZAerialSpecial215.activeFor(c_02) && BrolyZAerialSpecial215.tickActive(c_02, l2)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZSparking215.tickActive(c_02, bl3 ? c_03 : null, l2)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZKiCharge215.activeFor(c_02) && BrolyZKiCharge215.tick(c_02, c_03, l2, facing)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZAerialHeavy215.activeFor(c_02) && BrolyZAerialHeavy215.tick(c_02, c_03, l2, feetX, feetY, facing, BrolyZChase215.airborneState(), state == 6)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZAerialBaixo215.activeFor(c_02) && BrolyZAerialBaixo215.tick(c_02, c_03, l2, feetX, feetY, facing, BrolyZChase215.airborneState(), state == 6)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZHeavy215.activeFor(c_02) && BrolyZHeavy215.tick(c_02, c_03, l2, feetX, feetY, facing, BrolyZChase215.airborneState())) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZLight215.activeFor(c_02) && BrolyZLight215.tick(c_02, c_03, l2, feetX, feetY, facing, BrolyZChase215.airborneState(), state == 6)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZMedium215.activeFor(c_02) && BrolyZMedium215.tick(c_02, c_03, l2, feetX, feetY, facing, BrolyZChase215.airborneState(), state == 6)) {
            movementRemainder = 0L;
            return;
        }
        BrolyZMedium215.observeGroundLightCount(BrolyZLight215.completedGroundLightsForMedium());
        BrolyZMedium215.observeAirLightCount(BrolyZLight215.completedAirLightsForMedium());
        BrolyZHeavy215.observeGroundLightCount(BrolyZLight215.completedGroundLightsForMedium());
        BrolyZAerialHeavy215.observeAirLightCount(BrolyZLight215.completedAirLightsForMedium());
        int n3 = BrolyZLight215.completedGroundLightsForMedium() + BrolyZLight215.completedAirLightsForMedium();
        int n4 = n2 = bl3 ? SPECIAL_CHOOSER.offer(n3, BrolyZKiEnergy215.currentKi(), l2, BrolyZChase215.airborneState(), DH23Access.ypos(c_03) - feetY) : -1;
        if (n2 != -1) {
            boolean bl4 = bl2 = n2 == 1 ? BrolyZAerialSpecial215.tryStartSelected(c_02, c_03, l2, feetX, feetY, n3, BrolyZChase215.airborneState()) : BrolyZSpecial215.tryStartSelected(c_02, c_03, l2, feetX, feetY, facing, n3, BrolyZChase215.airborneState());
            if (bl2) {
                SPECIAL_CHOOSER.commit(n2, n3, l2);
                movementRemainder = 0L;
                return;
            }
        }
        boolean bl5 = bl2 = bl3 && BrolyZEraserCannonBridge215.readyFor(c_02, c_03, n3, l2, BrolyZChase215.airborneState(), feetY);
        if (bl2) {
            if (pendingEraserChoice < 0) {
                pendingEraserChoice = BrolyZEraserCannonBridge215.chooseRangedForTest(ERASER_RANDOM) ? 1 : 0;
            }
            if (BrolyZEraserCannonBridge215.tryStart(c_02, c_03, l2, feetX, feetY, facing, n3, BrolyZChase215.airborneState(), pendingEraserChoice == 1)) {
                pendingEraserChoice = -1;
                movementRemainder = 0L;
                return;
            }
        }
        if (bl3 && BrolyZSparking215.tryStart(c_02, c_03, facing, BrolyZLight215.completedGroundLightsForMedium() + BrolyZLight215.completedAirLightsForMedium(), l2)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZKiCharge215.tick(c_02, bl3 ? c_03 : null, l2, facing)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZAerialHeavy215.tick(c_02, c_03, l2, feetX, feetY, facing, BrolyZChase215.airborneState(), state == 6)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZHeavy215.tick(c_02, c_03, l2, feetX, feetY, facing, BrolyZChase215.airborneState())) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZMedium215.tick(c_02, c_03, l2, feetX, feetY, facing, BrolyZChase215.airborneState(), state == 6)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZLight215.tick(c_02, c_03, l2, feetX, feetY, facing, BrolyZChase215.airborneState(), state == 6)) {
            movementRemainder = 0L;
            return;
        }
        if (BrolyZChase215.airborneState()) {
            BrolyZChase215.tickAir(c_03, bl3, l2, l3);
            return;
        }
        if (bl3 && BrolyZChase215.sustainedAir(c_03, l2) && BrolyZChase215.bodyClear(feetX, feetY - 3)) {
            BrolyZChase215.enter(3, l2);
            groundedSince = 0L;
            return;
        }
        if (!bl3) {
            BrolyZChase215.enter(0, l2);
            movementRemainder = 0L;
            pendingAirSince = 0L;
            return;
        }
        int n5 = DH23Access.x(c_03) - feetX;
        int n6 = Math.abs(n5);
        if (n5 != 0) {
            int n7 = facing = n5 > 0 ? 1 : -1;
        }
        if (state == 0) {
            if (n6 >= 24) {
                BrolyZChase215.enter(1, l2);
            }
        } else if (state == 1 && l2 - stateAt >= 234L) {
            BrolyZChase215.enter(2, l2);
        }
        if (n6 <= 18 && (state == 0 || state == 2 && l2 - stateAt >= 70L)) {
            BrolyZChase215.enter(0, l2);
            movementRemainder = 0L;
            return;
        }
        if (state == 0 || n6 <= 18 || l3 <= 0L) {
            return;
        }
        if (state == 2 && !BrolyZChase215.payDashKi(l3)) {
            BrolyZChase215.enter(0, l2);
            return;
        }
        long l4 = 310L * l3 + movementRemainder;
        int n8 = (int)(l4 / 1000L);
        movementRemainder = l4 % 1000L;
        if ((n8 = Math.min(n8, n6 - 18)) <= 0) {
            return;
        }
        int n9 = 32;
        int n10 = Math.max(n9, ba.pM - n9);
        int n11 = Math.max(n9, Math.min(n10, feetX + facing * n8));
        if (n11 == feetX) {
            return;
        }
        feetX = n11;
    }

    public static synchronized int x(c_0 c_02) {
        return c_02 != null && c_02 == tracked ? feetX : 1100;
    }

    public static synchronized int y(c_0 c_02) {
        return c_02 != null && c_02 == tracked ? feetY : BrolyZChase215.groundAt(1100, 528);
    }

    public static synchronized int direction(c_0 c_02) {
        return c_02 != null && c_02 == tracked ? facing : 1;
    }

    public static synchronized void setAttackFeetX(c_0 c_02, int n2) {
        if (c_02 == null || c_02 != tracked) {
            return;
        }
        int n3 = 32;
        feetX = Math.max(n3, Math.min(Math.max(n3, ba.pM - n3), n2));
        movementRemainder = 0L;
    }

    public static synchronized void setAerialAttackFeet(c_0 c_02, int n2, int n3) {
        if (c_02 == null || c_02 != tracked) {
            return;
        }
        feetX = Math.max(34, Math.min(Math.max(34, ba.pM - 34), n2));
        feetY = Math.max(74, Math.min(Math.max(74, ba.pN - 72), n3));
        movementRemainder = 0L;
    }

    public static synchronized void setSpecialFacing(c_0 c_02, int n2) {
        if (c_02 == null || c_02 != tracked) {
            return;
        }
        facing = n2 < 0 ? -1 : 1;
    }

    public static synchronized void resumeDescentAfterSpecial(c_0 c_02, long l2) {
        if (c_02 == null || c_02 != tracked) {
            return;
        }
        nextFloorProbe = 0L;
        descentFloorY = -1;
        pendingAirSince = 0L;
        BrolyZChase215.enter(7, l2);
    }

    public static synchronized int floorBelowAerialAttack(int n2, int n3) {
        int n4 = BrolyZChase215.surfaceBelow(n2, n3);
        return n4 >= n3 ? n4 : BrolyZChase215.groundAt(n2, lastGroundY);
    }

    public static synchronized void endAerialAttackOnGround(c_0 c_02, long l2) {
        if (c_02 == null || c_02 != tracked) {
            return;
        }
        lastGroundY = feetY = BrolyZChase215.groundAt(feetX, feetY);
        pendingAirSince = 0L;
        groundedSince = l2;
        descentFloorY = -1;
        BrolyZChase215.enter(0, l2);
    }

    private static String framePath(int n2, int n3) {
        String string = n3 < 10 ? "00" + n3 : "0" + n3;
        return "/brolyz215/player/" + ANIMS[n2] + "/frame_" + string + ".png";
    }

    private static Image image(String string) {
        try {
            for (int i = 0; i < cachedPaths.length; ++i) {
                if (!string.equals(cachedPaths[i])) continue;
                return cachedFrames[i];
            }
            Image image = Image.createImage((String)string);
            BrolyZChase215.cachedPaths[BrolyZChase215.cacheCursor] = string;
            BrolyZChase215.cachedFrames[BrolyZChase215.cacheCursor] = image;
            cacheCursor = (cacheCursor + 1) % cachedPaths.length;
            return image;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static synchronized boolean renderBase(q_0 q_02, c_0 c_02) {
        int n2;
        if (q_02 == null || c_02 == null || c_02 != tracked) {
            return false;
        }
        if (BrolyZSparking215.renderPose(q_02, c_02)) {
            BrolyZSparking215.renderAura(q_02, c_02);
            BrolyZLight215.renderEffects(q_02);
            BrolyZMedium215.renderEffects(q_02);
            BrolyZHeavy215.renderEffects(q_02);
            BrolyZAerialBaixo215.renderEffects(q_02);
            BrolyZAerialHeavy215.renderEffects(q_02);
            BrolyZEraserCannonBridge215.renderEffects(q_02);
            return true;
        }
        if (BrolyZKiCharge215.render(q_02, c_02)) {
            BrolyZSparking215.renderAura(q_02, c_02);
            BrolyZLight215.renderEffects(q_02);
            BrolyZMedium215.renderEffects(q_02);
            BrolyZHeavy215.renderEffects(q_02);
            BrolyZAerialBaixo215.renderEffects(q_02);
            BrolyZAerialHeavy215.renderEffects(q_02);
            BrolyZEraserCannonBridge215.renderEffects(q_02);
            return true;
        }
        if (BrolyZSpecial215.render(q_02, c_02)) {
            BrolyZSparking215.renderAura(q_02, c_02);
            BrolyZLight215.renderEffects(q_02);
            BrolyZMedium215.renderEffects(q_02);
            BrolyZHeavy215.renderEffects(q_02);
            BrolyZAerialBaixo215.renderEffects(q_02);
            BrolyZAerialHeavy215.renderEffects(q_02);
            BrolyZEraserCannonBridge215.renderEffects(q_02);
            return true;
        }
        if (BrolyZEraserCannonBridge215.render(q_02, c_02)) {
            BrolyZSparking215.renderAura(q_02, c_02);
            BrolyZLight215.renderEffects(q_02);
            BrolyZMedium215.renderEffects(q_02);
            BrolyZHeavy215.renderEffects(q_02);
            BrolyZAerialBaixo215.renderEffects(q_02);
            BrolyZAerialHeavy215.renderEffects(q_02);
            BrolyZEraserCannonBridge215.renderEffects(q_02);
            return true;
        }
        if (BrolyZAerialSpecial215.render(q_02, c_02)) {
            BrolyZSparking215.renderAura(q_02, c_02);
            BrolyZLight215.renderEffects(q_02);
            BrolyZMedium215.renderEffects(q_02);
            BrolyZHeavy215.renderEffects(q_02);
            BrolyZAerialBaixo215.renderEffects(q_02);
            BrolyZAerialHeavy215.renderEffects(q_02);
            BrolyZEraserCannonBridge215.renderEffects(q_02);
            return true;
        }
        if (BrolyZAerialHeavy215.render(q_02, c_02)) {
            BrolyZSparking215.renderAura(q_02, c_02);
            BrolyZLight215.renderEffects(q_02);
            BrolyZMedium215.renderEffects(q_02);
            BrolyZHeavy215.renderEffects(q_02);
            BrolyZAerialBaixo215.renderEffects(q_02);
            BrolyZAerialHeavy215.renderEffects(q_02);
            BrolyZEraserCannonBridge215.renderEffects(q_02);
            return true;
        }
        if (BrolyZAerialBaixo215.render(q_02, c_02)) {
            BrolyZSparking215.renderAura(q_02, c_02);
            BrolyZLight215.renderEffects(q_02);
            BrolyZMedium215.renderEffects(q_02);
            BrolyZHeavy215.renderEffects(q_02);
            BrolyZAerialBaixo215.renderEffects(q_02);
            BrolyZAerialHeavy215.renderEffects(q_02);
            BrolyZEraserCannonBridge215.renderEffects(q_02);
            return true;
        }
        if (BrolyZHeavy215.render(q_02, c_02)) {
            BrolyZSparking215.renderAura(q_02, c_02);
            BrolyZLight215.renderEffects(q_02);
            BrolyZMedium215.renderEffects(q_02);
            BrolyZHeavy215.renderEffects(q_02);
            BrolyZAerialBaixo215.renderEffects(q_02);
            BrolyZAerialHeavy215.renderEffects(q_02);
            BrolyZEraserCannonBridge215.renderEffects(q_02);
            return true;
        }
        if (BrolyZMedium215.render(q_02, c_02)) {
            BrolyZSparking215.renderAura(q_02, c_02);
            BrolyZLight215.renderEffects(q_02);
            BrolyZMedium215.renderEffects(q_02);
            BrolyZHeavy215.renderEffects(q_02);
            BrolyZAerialBaixo215.renderEffects(q_02);
            BrolyZAerialHeavy215.renderEffects(q_02);
            BrolyZEraserCannonBridge215.renderEffects(q_02);
            return true;
        }
        if (BrolyZLight215.render(q_02, c_02)) {
            BrolyZSparking215.renderAura(q_02, c_02);
            BrolyZLight215.renderEffects(q_02);
            BrolyZMedium215.renderEffects(q_02);
            BrolyZHeavy215.renderEffects(q_02);
            BrolyZAerialBaixo215.renderEffects(q_02);
            BrolyZAerialHeavy215.renderEffects(q_02);
            BrolyZEraserCannonBridge215.renderEffects(q_02);
            return true;
        }
        int n3 = state;
        long l2 = Math.max(0L, System.currentTimeMillis() - stateAt);
        if (state == 0) {
            n2 = (int)(System.currentTimeMillis() * 4L / 1000L % 4L);
        } else if (state == 1 || state == 4) {
            n3 = 1;
            n2 = (int)Math.min(6L, l2 * 30L / 1000L);
        } else if (state == 2 || state == 5) {
            n3 = 2;
            n2 = (int)(l2 * 15L / 1000L % 4L);
        } else if (state == 8) {
            n3 = 4;
            n2 = (int)Math.min(1L, l2 * 8L / 1000L);
        } else {
            n3 = 3;
            long l3 = l2 * 12L / 1000L;
            n2 = state == 3 ? (int)Math.min(3L, Math.max(0L, l3 - 4L)) : 3;
        }
        Image image = BrolyZChase215.image(BrolyZChase215.framePath(n3, n2));
        if (image == null) {
            BrolyZSparking215.renderAura(q_02, c_02);
            BrolyZLight215.renderEffects(q_02);
            BrolyZMedium215.renderEffects(q_02);
            BrolyZHeavy215.renderEffects(q_02);
            BrolyZAerialBaixo215.renderEffects(q_02);
            BrolyZAerialHeavy215.renderEffects(q_02);
            BrolyZEraserCannonBridge215.renderEffects(q_02);
            return true;
        }
        int n4 = ORIGIN_X[n3][n2];
        int n5 = ORIGIN_Y[n3][n2];
        int n6 = DH23Access.x(c_02);
        int n7 = DH23Access.ypos(c_02);
        try {
            if (facing < 0) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n6 - image.getWidth() + n4, n7 - n5, 20);
            } else {
                q_02.a(image, n6 - n4, n7 - n5, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        BrolyZSparking215.renderAura(q_02, c_02);
        BrolyZLight215.renderEffects(q_02);
        BrolyZMedium215.renderEffects(q_02);
        BrolyZHeavy215.renderEffects(q_02);
        BrolyZAerialBaixo215.renderEffects(q_02);
        BrolyZAerialHeavy215.renderEffects(q_02);
        BrolyZEraserCannonBridge215.renderEffects(q_02);
        return true;
    }

    static {
        facing = 1;
        feetX = 1100;
        feetY = 528;
        lastGroundY = 528;
        descentFloorY = -1;
        cachedPaths = new String[16];
        cachedFrames = new Image[16];
        floorBlock = Integer.MIN_VALUE;
        floorHint = Integer.MIN_VALUE;
        floorResult = Integer.MIN_VALUE;
    }

    public static synchronized void resetPriorUltimate() {
        BrolyZShellPowered215.reset();
        BrolyZChase215.resetBase();
    }

    public static synchronized void tickPriorUltimate(c_0 c_02) {
        if (BrolyZShellPowered215.tick(c_02)) {
            return;
        }
        BrolyZChase215.tickBase(c_02);
    }

    public static synchronized boolean renderPriorUltimate(q_0 q_02, c_0 c_02) {
        if (BrolyZShellPowered215.renderCast(q_02, c_02)) {
            return true;
        }
        BrolyZShellPowered215.renderBack(q_02, c_02);
        boolean bl2 = BrolyZChase215.renderBase(q_02, c_02);
        BrolyZShellPowered215.renderFront(q_02, c_02);
        return bl2;
    }

    public static synchronized void reset() {
        BrolyZUltimateMeteor215.reset();
        BrolyZChase215.resetPriorUltimate();
    }

    public static synchronized void tick(c_0 c_02) {
        if (BrolyZUltimateMeteor215.tick(c_02)) {
            return;
        }
        BrolyZChase215.tickPriorUltimate(c_02);
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        if (BrolyZUltimateMeteor215.render(q_02, c_02)) {
            return true;
        }
        return BrolyZChase215.renderPriorUltimate(q_02, c_02);
    }
}

