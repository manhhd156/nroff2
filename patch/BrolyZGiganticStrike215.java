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
import patch.BrolyZKiEnergy215;
import patch.BrolyZLight215;
import patch.DH23Access;

public final class BrolyZGiganticStrike215 {
    private static final int MAP = 215;
    private static final int REQUIRED_LIGHTS = 5;
    private static final long COOLDOWN_MS = 20000L;
    private static final int REQUIRED_KI = 100;
    private static final int COST_KI = 100;
    private static final int START = 0;
    private static final int ACERTOU = 1;
    private static final int[] START_HOLDS = new int[]{2, 1, 1, 1, 3, 1, 1};
    private static final int[] ACERTOU_HOLDS = new int[]{1, 1, 3, 1, 5, 1, 1, 1, 1};
    private static final int[] START_OX = new int[]{18, 21, 20, 20, 20, 22, 19};
    private static final int[] START_OY = new int[]{62, 72, 76, 79, 68, 73, 70};
    private static final int[] HIT_OX = new int[]{28, 28, 28, 33, 25, 25, 25, 24, 18};
    private static final int[] HIT_OY = new int[]{81, 81, 81, 61, 67, 67, 68, 65, 67};
    private static final int[] HAND_X = new int[]{-9, -9, -9, -22, 26, 27};
    private static final int[] HAND_Y = new int[]{-69, -69, -76, -49, 2, 4};
    private static final int PLAYER_TORSO_TO_FEET = 14;
    private static final int INITIAL_DASH_STEP = 65;
    private static final int FOLLOW_DASH_STEP = 56;
    private static final int MAX_START_GAP = 120;
    private static final int MAX_HAND_GAP_X = 28;
    private static final int MAX_HAND_GAP_Y = 60;
    private static final int START_HAND_FEET_OFFSET_Y = -58;
    private static final int MIN_AIR_DROP = 45;
    private static final long PULL_IN_MS = 75L;
    private static final long THROW_MS = 520L;
    private static final int THROW_HORIZONTAL = 85;
    private static final int[] QUEDA_OX = new int[]{59, 59, 59, 59, 59, 59};
    private static final int[] QUEDA_OY = new int[]{28, 28, 28, 28, 28, 28};
    private static final int[] ROCHAS_OX = new int[]{20, 21, 18, 19, 17, 19, 22, 24, 27, 24, 25, 21, 18, 18, 15, 13, 34, 34};
    private static final int[] ROCHAS_OY = new int[]{7, 16, 19, 26, 33, 43, 50, 50, 53, 53, 48, 44, 40, 37, 35, 33, 72, 72};
    private static final int[] BURST_OX = new int[]{155, 170, 206, 44, 46};
    private static final int[] BURST_OY = new int[]{92, 120, 141, 79, 85};
    private static final int[] IMPACT_OX = new int[]{41, 55, 61, 68, 70, 77, 88, 94, 100};
    private static final int[] IMPACT_OY = new int[]{19, 26, 31, 33, 37, 40, 43, 48, 45};
    private static final int[] SPEED_OX = new int[]{60, 61, 56};
    private static final int[] SPEED_OY = new int[]{14, 22, 24};
    private static final Image[] startImages = new Image[7];
    private static final Image[] acertouImages = new Image[9];
    private static final Image[] burstImages = new Image[5];
    private static final Image[] impactoImages = new Image[9];
    private static final Image[] speedImages = new Image[3];
    private static final Image[] quedaImages = new Image[6];
    private static final Image[] rochasImages = new Image[18];
    private static c_0 owner;
    private static c_0 victim;
    private static boolean active;
    private static int phase;
    private static int frame;
    private static int direction;
    private static int bossX;
    private static int bossY;
    private static int aerialOriginY;
    private static int lockedAimX;
    private static int consumedLights;
    private static long nextFrameAt;
    private static long frameStartedAt;
    private static long readyAt;
    private static long previousStun;
    private static Field anchorX;
    private static Field anchorY;
    private static Field stunUntil;
    private static int catchX;
    private static int catchY;
    private static long pullStartedAt;
    private static long launchedAt;
    private static int throwX;
    private static int throwY;
    private static int landingX;
    private static int landingY;
    private static long groundImpactAt;
    private static int groundImpactX;
    private static int groundImpactY;
    private static int groundImpactFace;
    private static boolean firstDamage;
    private static boolean secondDamage;
    private static long burstAt;
    private static int burstX;
    private static int burstY;
    private static int burstFace;
    private static long impactAt;
    private static int impactX;
    private static int impactY;
    private static int impactFace;
    private static long speedAt;
    private static int speedX;
    private static int speedY;
    private static int speedFace;

    private BrolyZGiganticStrike215() {
    }

    public static int requiredLightsForTest() {
        return 5;
    }

    public static long cooldownForTest() {
        return 20000L;
    }

    public static int startFramesForTest() {
        return startImages.length;
    }

    public static int hitFramesForTest() {
        return acertouImages.length;
    }

    public static int frameHoldForTest(boolean bl2, int n2) {
        int[] nArray = bl2 ? ACERTOU_HOLDS : START_HOLDS;
        return n2 >= 0 && n2 < nArray.length ? nArray[n2] : 0;
    }

    public static int phaseForTest() {
        return phase;
    }

    public static int frameForTest() {
        return frame;
    }

    public static int throwXForTest() {
        return throwX;
    }

    public static int throwYForTest() {
        return throwY;
    }

    public static long groundImpactAtForTest() {
        return groundImpactAt;
    }

    private static int clamp(int n2) {
        return Math.max(55, Math.min(1865, n2));
    }

    private static long holdMs() {
        int n2 = phase == 0 ? START_HOLDS[frame] : ACERTOU_HOLDS[frame];
        int n3 = phase == 0 ? 15 : 17;
        return Math.max(1L, Math.round((double)n2 * 1000.0 / (double)n3));
    }

    private static Field field(String string, Class<?> clazz) {
        try {
            Field field = c_0.class.getDeclaredField(string);
            if (field.getType() != clazz) {
                return null;
            }
            field.setAccessible(true);
            return field;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void position(c_0 c_02, int n2, int n3) {
        if (c_02 == null) {
            return;
        }
        n2 = BrolyZGiganticStrike215.clamp(n2);
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        if (anchorX == null) {
            anchorX = BrolyZGiganticStrike215.field("g", Integer.TYPE);
        }
        if (anchorY == null) {
            anchorY = BrolyZGiganticStrike215.field("h", Integer.TYPE);
        }
        try {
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
        if (stunUntil == null) {
            stunUntil = BrolyZGiganticStrike215.field("blackRoseStunUntil", Long.TYPE);
        }
        try {
            if (stunUntil != null) {
                stunUntil.setLong(victim, Math.max(stunUntil.getLong(victim), l2 + 230L));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void release(long l2) {
        if (victim == null) {
            return;
        }
        try {
            if (stunUntil != null) {
                stunUntil.setLong(victim, Math.max(l2, previousStun));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        victim = null;
        previousStun = 0L;
        launchedAt = 0L;
    }

    private static void landHeldVictim() {
        if (victim == null || !DH23Access.alive(victim)) {
            return;
        }
        int n2 = launchedAt > 0L ? landingX : DH23Access.x(victim);
        int n3 = DH23Access.ypos(victim);
        BrolyZGiganticStrike215.position(victim, n2, BrolyZChase215.floorBelowAerialAttack(n2, n3));
    }

    public static synchronized void reset() {
        BrolyZGiganticStrike215.landHeldVictim();
        BrolyZGiganticStrike215.release(System.currentTimeMillis());
        if (active && owner != null) {
            int n2 = BrolyZChase215.floorBelowAerialAttack(bossX, bossY);
            BrolyZChase215.setAerialAttackFeet(owner, bossX, n2);
            BrolyZChase215.endAerialAttackOnGround(owner, System.currentTimeMillis());
        }
        owner = null;
        active = false;
        phase = 0;
        frame = 0;
        nextFrameAt = 0L;
        readyAt = 0L;
        consumedLights = 0;
        secondDamage = false;
        firstDamage = false;
        groundImpactAt = 0L;
        speedAt = 0L;
        impactAt = 0L;
        burstAt = 0L;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return active && c_02 != null && c_02 == owner && ba.pU == 215;
    }

    public static synchronized boolean readyFor(c_0 c_02, c_0 c_03, int n2, long l2, boolean bl2, int n3) {
        if (ba.pU != 215 || c_02 == null || c_03 == null || !bl2 || active) {
            return false;
        }
        if (!DH23Access.alive(c_02) || !DH23Access.alive(c_03)) {
            return false;
        }
        if (BrolyZKiEnergy215.currentKi() < 100) {
            return false;
        }
        int n4 = BrolyZLight215.completedAirLightsForMedium();
        if (n4 < consumedLights) {
            consumedLights = n4;
        }
        return n4 >= consumedLights + 5 && l2 >= readyAt;
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, int n5, boolean bl2) {
        if (!BrolyZGiganticStrike215.readyFor(c_02, c_03, n5, l2, bl2, 0)) {
            return false;
        }
        if (Math.abs(DH23Access.x(c_03) - n2) > 120) {
            return false;
        }
        if (BrolyZChase215.floorBelowAerialAttack(n2, n3) - n3 < 45) {
            return false;
        }
        if (Math.abs(DH23Access.ypos(c_03) - (n3 + -58)) > 60) {
            return false;
        }
        if (!BrolyZKiEnergy215.spend(100)) {
            return false;
        }
        owner = c_02;
        victim = null;
        active = true;
        phase = 0;
        frame = 0;
        bossX = BrolyZGiganticStrike215.clamp(n2);
        aerialOriginY = n3;
        bossY = n3;
        int n6 = direction = DH23Access.x(c_03) < n2 ? -1 : 1;
        if (DH23Access.x(c_03) == n2) {
            direction = n4 < 0 ? -1 : 1;
        }
        int n7 = Math.abs(DH23Access.x(c_03) - n2);
        lockedAimX = BrolyZGiganticStrike215.clamp(n2 + direction * Math.max(0, n7 - 49));
        consumedLights = BrolyZLight215.completedAirLightsForMedium();
        readyAt = l2 + 20000L;
        frameStartedAt = l2;
        nextFrameAt = l2 + BrolyZGiganticStrike215.holdMs();
        secondDamage = false;
        firstDamage = false;
        launchedAt = 0L;
        pullStartedAt = 0L;
        groundImpactAt = 0L;
        BrolyZChase215.setSpecialFacing(owner, direction);
        return true;
    }

    private static void placeBoss(int n2, int n3) {
        bossX = BrolyZGiganticStrike215.clamp(n2);
        bossY = aerialOriginY - n3;
        BrolyZChase215.setAerialAttackFeet(owner, bossX, bossY);
        BrolyZChase215.setSpecialFacing(owner, direction);
    }

    private static void advanceLocked(int n2, int n3) {
        int n4 = direction * (lockedAimX - bossX);
        if (n4 <= 0) {
            BrolyZGiganticStrike215.placeBoss(bossX, n3);
            return;
        }
        BrolyZGiganticStrike215.placeBoss(bossX + direction * Math.min(n2, n4), n3);
    }

    private static void joinCapturedHand() {
        int n2 = catchX - direction * HAND_X[0] + (direction < 0 ? 1 : 0);
        int n3 = n2 - bossX;
        BrolyZGiganticStrike215.placeBoss(bossX + Math.max(-56, Math.min(56, n3)), 14);
    }

    private static int handX(int n2) {
        return bossX + direction * HAND_X[n2] - (direction < 0 ? 1 : 0);
    }

    private static int handY(int n2) {
        return bossY + HAND_Y[n2];
    }

    private static int handFeetY(int n2) {
        return BrolyZGiganticStrike215.handY(n2) + 14;
    }

    private static boolean inContact(c_0 c_02) {
        if (c_02 == null || !DH23Access.alive(c_02)) {
            return false;
        }
        int n2 = bossX + direction * 27 - (direction < 0 ? 1 : 0);
        int n3 = bossY - 64 + 14;
        return Math.abs(DH23Access.x(c_02) - n2) <= 28 && Math.abs(DH23Access.ypos(c_02) - n3) <= 60;
    }

    private static void contact(c_0 c_02, long l2) {
        if (victim != null || !BrolyZGiganticStrike215.inContact(c_02)) {
            return;
        }
        victim = c_02;
        catchX = DH23Access.x(c_02);
        catchY = DH23Access.ypos(c_02);
        previousStun = 0L;
        if (stunUntil == null) {
            stunUntil = BrolyZGiganticStrike215.field("blackRoseStunUntil", Long.TYPE);
        }
        try {
            if (stunUntil != null) {
                previousStun = stunUntil.getLong(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        BrolyZGiganticStrike215.stun(l2);
        if (!firstDamage) {
            firstDamage = true;
            BrolyZDamage215.strikeFirst(c_02);
        }
        burstAt = l2;
        burstX = bossX + direction * 27 - (direction < 0 ? 1 : 0);
        burstY = bossY - 64;
        burstFace = direction;
    }

    private static void beginAcertou(long l2) {
        phase = 1;
        frame = 0;
        frameStartedAt = l2;
        nextFrameAt = l2 + BrolyZGiganticStrike215.holdMs();
        pullStartedAt = l2;
        BrolyZGiganticStrike215.placeBoss(bossX, 14);
        BrolyZGiganticStrike215.stun(l2);
    }

    private static int interpolate(int n2, int n3, double d2) {
        return n2 + (int)Math.round((double)(n3 - n2) * d2);
    }

    private static void moveHeld(long l2) {
        if (victim == null || frame < 0 || frame > 3) {
            return;
        }
        int n2 = BrolyZGiganticStrike215.handX(frame);
        int n3 = BrolyZGiganticStrike215.handFeetY(frame);
        if (frame == 3) {
            double d2 = Math.max(0.0, Math.min(1.0, (double)(l2 - frameStartedAt) / (double)BrolyZGiganticStrike215.holdMs()));
            n2 = BrolyZGiganticStrike215.interpolate(n2, BrolyZGiganticStrike215.handX(4), d2);
            n3 = BrolyZGiganticStrike215.interpolate(n3, BrolyZGiganticStrike215.handFeetY(4), d2);
        } else if (pullStartedAt > 0L && l2 < pullStartedAt + 75L) {
            double d3 = Math.max(0.0, Math.min(1.0, (double)(l2 - pullStartedAt) / 75.0));
            n2 = BrolyZGiganticStrike215.interpolate(catchX, n2, d3);
            n3 = BrolyZGiganticStrike215.interpolate(catchY, n3, d3);
        }
        BrolyZGiganticStrike215.position(victim, n2, n3);
        BrolyZGiganticStrike215.stun(l2);
    }

    private static void throwVictim(long l2) {
        if (victim == null || launchedAt > 0L) {
            return;
        }
        BrolyZGiganticStrike215.placeBoss(bossX, 0);
        throwX = BrolyZGiganticStrike215.handX(4);
        throwY = Math.min(BrolyZGiganticStrike215.handFeetY(4), BrolyZChase215.floorBelowAerialAttack(throwX, BrolyZGiganticStrike215.handFeetY(4)));
        landingX = BrolyZGiganticStrike215.clamp(throwX + direction * 85);
        landingY = BrolyZChase215.floorBelowAerialAttack(landingX, throwY);
        BrolyZGiganticStrike215.position(victim, throwX, throwY);
        if (!secondDamage) {
            secondDamage = true;
            BrolyZDamage215.strikeFinisher(victim);
        }
        launchedAt = l2;
        impactAt = l2;
        impactX = bossX + direction * 26 - (direction < 0 ? 1 : 0);
        impactY = bossY + 2;
        impactFace = direction;
        BrolyZGiganticStrike215.stun(l2);
    }

    private static void updateThrow(long l2) {
        if (victim == null || launchedAt <= 0L) {
            return;
        }
        double d2 = Math.max(0.0, Math.min(1.0, (double)(l2 - launchedAt) / 520.0));
        int n2 = BrolyZGiganticStrike215.interpolate(throwX, landingX, d2);
        int n3 = (int)Math.round((double)throwY + (double)(landingY - throwY) * d2 * d2);
        int n4 = BrolyZChase215.floorBelowAerialAttack(n2, Math.min(n3, throwY));
        boolean bl2 = d2 >= 1.0 || n3 >= n4;
        BrolyZGiganticStrike215.position(victim, n2, bl2 ? n4 : Math.min(n3, n4));
        if (bl2) {
            groundImpactAt = l2;
            groundImpactX = n2;
            groundImpactY = n4;
            groundImpactFace = direction;
            BrolyZGiganticStrike215.release(l2);
        } else {
            BrolyZGiganticStrike215.stun(l2);
        }
    }

    private static void finish(long l2) {
        BrolyZGiganticStrike215.landHeldVictim();
        BrolyZGiganticStrike215.release(l2);
        if (owner != null) {
            BrolyZChase215.setAerialAttackFeet(owner, bossX, bossY);
            BrolyZChase215.resumeDescentAfterSpecial(owner, l2);
        }
        owner = null;
        active = false;
    }

    public static synchronized boolean tickActive(c_0 c_02, c_0 c_03, long l2) {
        if (!BrolyZGiganticStrike215.activeFor(c_02)) {
            return false;
        }
        if (!DH23Access.alive(c_02) || ba.pU != 215) {
            BrolyZGiganticStrike215.finish(l2);
            return false;
        }
        int n2 = 0;
        while (active && l2 >= nextFrameAt && n2++ < 40) {
            long l3 = nextFrameAt;
            ++frame;
            frameStartedAt = l3;
            if (phase == 0) {
                if (frame == 1) {
                    BrolyZGiganticStrike215.advanceLocked(65, 8);
                    BrolyZGiganticStrike215.contact(c_03, l3);
                } else if (frame == 2) {
                    if (victim != null) {
                        BrolyZGiganticStrike215.joinCapturedHand();
                    } else {
                        BrolyZGiganticStrike215.advanceLocked(56, 14);
                    }
                    if (victim != null) {
                        BrolyZGiganticStrike215.beginAcertou(l3);
                        continue;
                    }
                } else if (frame >= 3 && frame <= 4) {
                    BrolyZGiganticStrike215.placeBoss(bossX + direction * 18, frame == 3 ? 10 : 5);
                } else if (frame == 5) {
                    BrolyZGiganticStrike215.placeBoss(bossX, 2);
                } else if (frame == 6) {
                    BrolyZGiganticStrike215.placeBoss(bossX, 0);
                }
                if (frame >= startImages.length) {
                    BrolyZGiganticStrike215.finish(l3);
                    break;
                }
            } else {
                if (!(victim == null && launchedAt <= 0L && frame < 8 || victim == null || DH23Access.alive(victim))) {
                    BrolyZGiganticStrike215.release(l3);
                }
                if (frame == 4) {
                    BrolyZGiganticStrike215.throwVictim(l3);
                }
                if (frame == 5) {
                    speedAt = l3;
                    speedX = bossX + direction * 27 - (direction < 0 ? 1 : 0);
                    speedY = bossY + 4;
                    speedFace = direction;
                }
                if (frame >= acertouImages.length) {
                    if (launchedAt > 0L && victim != null && l3 - launchedAt < 520L) {
                        frame = acertouImages.length - 1;
                        nextFrameAt = l3 + 35L;
                        continue;
                    }
                    BrolyZGiganticStrike215.finish(l3);
                    break;
                }
            }
            nextFrameAt = l3 + BrolyZGiganticStrike215.holdMs();
        }
        if (active && phase == 1 && victim != null) {
            if (launchedAt > 0L) {
                BrolyZGiganticStrike215.updateThrow(l2);
            } else {
                BrolyZGiganticStrike215.moveHeld(l2);
            }
        } else if (active && phase == 0 && victim != null) {
            BrolyZGiganticStrike215.stun(l2);
        }
        return active;
    }

    private static String path(String string, int n2) {
        String string2 = n2 < 10 ? "00" + n2 : "0" + n2;
        return "/brolyz215/giganticstrike/" + string + "/frame_" + string2 + ".png";
    }

    private static Image load(Image[] imageArray, String string, int n2) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            try {
                imageArray[n2] = Image.createImage((String)BrolyZGiganticStrike215.path(string, n2));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return imageArray[n2];
    }

    private static Image loadGround(Image[] imageArray, String string, int n2) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            String string2 = n2 < 10 ? "00" + n2 : "0" + n2;
            try {
                imageArray[n2] = Image.createImage((String)("/brolyz215/effects/" + string + "/frame_" + string2 + ".png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return imageArray[n2];
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6) {
        if (q_02 == null || image == null) {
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
        if (q_02 == null || !BrolyZGiganticStrike215.activeFor(c_02)) {
            return false;
        }
        if (phase == 0) {
            BrolyZGiganticStrike215.draw(q_02, BrolyZGiganticStrike215.load(startImages, "Start", frame), bossX, bossY, START_OX[frame], START_OY[frame], direction);
        } else {
            BrolyZGiganticStrike215.draw(q_02, BrolyZGiganticStrike215.load(acertouImages, "Acertou", frame), bossX, bossY, HIT_OX[frame], HIT_OY[frame], direction);
        }
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02) {
        int n2;
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (burstAt > 0L && l2 - burstAt >= 0L && l2 - burstAt < 228L && (n2 = (int)((l2 - burstAt) * 22L / 1000L)) < burstImages.length) {
            BrolyZGiganticStrike215.draw(q_02, BrolyZGiganticStrike215.load(burstImages, "ImpactBurst", n2), burstX, burstY, BURST_OX[n2], BURST_OY[n2], burstFace);
        }
        if (impactAt > 0L && l2 - impactAt >= 0L && l2 - impactAt < 530L && (n2 = (int)((l2 - impactAt) * 17L / 1000L)) < impactoImages.length) {
            BrolyZGiganticStrike215.draw(q_02, BrolyZGiganticStrike215.load(impactoImages, "ImpactoContinuo", n2), impactX, impactY, IMPACT_OX[n2], IMPACT_OY[n2], impactFace);
        }
        if (speedAt > 0L && l2 - speedAt >= 0L && l2 - speedAt < 200L && (n2 = (int)((l2 - speedAt) * 15L / 1000L)) < speedImages.length) {
            BrolyZGiganticStrike215.draw(q_02, BrolyZGiganticStrike215.load(speedImages, "SpeedLines", n2), speedX, speedY, SPEED_OX[n2], SPEED_OY[n2], -speedFace);
        }
        if (groundImpactAt > 0L && l2 >= groundImpactAt && l2 - groundImpactAt < 1100L) {
            int n3;
            n2 = (int)(l2 - groundImpactAt);
            int n4 = n2 * 17 / 1000;
            if (n4 >= 0 && n4 < quedaImages.length) {
                BrolyZGiganticStrike215.draw(q_02, BrolyZGiganticStrike215.loadGround(quedaImages, "Queda", n4), groundImpactX, groundImpactY, QUEDA_OX[n4], QUEDA_OY[n4], groundImpactFace);
            }
            if ((n3 = n2 * 18 / 1000) >= 0 && n3 < rochasImages.length) {
                BrolyZGiganticStrike215.draw(q_02, BrolyZGiganticStrike215.loadGround(rochasImages, "Rochas", n3), groundImpactX, groundImpactY, ROCHAS_OX[n3], ROCHAS_OY[n3], groundImpactFace);
            }
        }
    }
}

