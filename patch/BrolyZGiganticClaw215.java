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
import patch.DH23Access;

public final class BrolyZGiganticClaw215 {
    private static final int MAP = 215;
    private static final int REQUIRED_LIGHTS = 16;
    private static final long COOLDOWN_MS = 35000L;
    private static final int REQUIRED_KI = 100;
    private static final int COST_KI = 75;
    private static final int START = 0;
    private static final int ACERTOU = 1;
    private static final int PLAYER_TORSO_TO_FEET = 14;
    private static final int DASH_CONTACT_X = 40;
    private static final long KNOCKBACK_MS = 420L;
    private static final int KNOCKBACK_X = 100;
    private static final int KNOCKBACK_RISE = 36;
    private static final int[] START_OX = new int[]{18, 18, 18, 18, 18, 23, 18, 18, 18, 18, 18, 18, 21};
    private static final int[] START_OY = new int[]{71, 70, 69, 69, 70, 72, 81, 70, 56, 56, 58, 65, 70};
    private static final int[] HIT_OX = new int[]{28, 26, 24, 20, 31, 30, 30, 31, 18, 49, 52, 66, 18, 21};
    private static final int[] HIT_OY = new int[]{63, 66, 71, 71, 61, 61, 59, 58, 63, 68, 76, 76, 65, 70};
    private static final int[] HAND_X = new int[]{36, 35, 42, 42, 30, 26, 26, 26, 21, 46};
    private static final int[] HAND_Y = new int[]{-26, -39, -42, -45, -29, -29, -29, -29, -33, -21};
    private static final int[] EFFECT_OX = new int[]{9, 12, 9, 8, -4};
    private static final int[] EFFECT_OY = new int[]{50, 60, 62, 59, 56};
    private static final int[] DUST_START_OX = new int[]{27, 28, 50, 57, 65, 70, 71, 72, 74, 68, 76, 80, 87, 91, 97, 103, 108, 118, 122, 127};
    private static final int[] DUST_START_OY = new int[]{11, 11, 17, 24, 37, 45, 45, 47, 50, 19, 13, 13, 14, 14, 12, 12, 8, 8, 4, 4};
    private static final int[] DUST_FINISH_OX = new int[]{20, 22, 22, 23, 33, 33, 34, 34, 35, 25, 25, 22, 18, 19, 16, 17, 16, 15};
    private static final int[] DUST_FINISH_OY = new int[]{25, 41, 58, 61, 61, 64, 69, 72, 74, 70, 70, 46, 41, 43, 46, 48, 48, 45};
    private static final int[] HIT3_OX = new int[]{31, 36, 37, 45, 47, 48};
    private static final int[] HIT3_OY = new int[]{30, 36, 40, 47, 49, 52};
    private static final Image[] startImages = new Image[13];
    private static final Image[] acertouImages = new Image[14];
    private static final Image[] effectImages = new Image[5];
    private static final Image[] dustStartImages = new Image[20];
    private static final Image[] dustFinishImages = new Image[18];
    private static final Image[] hitImages = new Image[6];
    private static c_0 owner;
    private static c_0 victim;
    private static boolean active;
    private static int phase;
    private static int frame;
    private static int direction;
    private static int bossX;
    private static int bossY;
    private static long nextFrameAt;
    private static long readyAt;
    private static int consumedLights;
    private static long previousStun;
    private static boolean damageApplied;
    private static Field anchorX;
    private static Field anchorY;
    private static Field stunUntil;
    private static long dustStartAt;
    private static int dustStartX;
    private static int dustStartY;
    private static int dustStartFace;
    private static long dustFinishAt;
    private static int dustFinishX;
    private static int dustFinishY;
    private static int dustFinishFace;
    private static long hitAt;
    private static int hitX;
    private static int hitY;
    private static int hitFace;
    private static long effectAt;
    private static long effectReleaseAt;
    private static int effectX;
    private static int effectY;
    private static int effectFace;
    private static long launchedAt;
    private static int launchX;
    private static int launchY;
    private static int landingX;
    private static int landingY;

    private BrolyZGiganticClaw215() {
    }

    public static int requiredLightsForTest() {
        return 16;
    }

    public static long cooldownForTest() {
        return 35000L;
    }

    public static int startFramesForTest() {
        return startImages.length;
    }

    public static int hitFramesForTest() {
        return acertouImages.length;
    }

    public static int frameHoldForTest(int n2) {
        return n2 == 3 || n2 == 9 ? 5 : 1;
    }

    private static int clamp(int n2) {
        return Math.max(55, Math.min(1865, n2));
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

    private static Field stunField() {
        if (stunUntil == null) {
            stunUntil = BrolyZGiganticClaw215.field("blackRoseStunUntil", Long.TYPE);
        }
        return stunUntil;
    }

    private static void position(c_0 c_02, int n2, int n3) {
        if (c_02 == null) {
            return;
        }
        n2 = BrolyZGiganticClaw215.clamp(n2);
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        if (anchorX == null) {
            anchorX = BrolyZGiganticClaw215.field("g", Integer.TYPE);
        }
        if (anchorY == null) {
            anchorY = BrolyZGiganticClaw215.field("h", Integer.TYPE);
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
        try {
            Field field = BrolyZGiganticClaw215.stunField();
            if (field != null) {
                field.setLong(victim, Math.max(field.getLong(victim), l2 + 230L));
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
            Field field = BrolyZGiganticClaw215.stunField();
            if (field != null) {
                field.setLong(victim, Math.max(l2, previousStun));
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
        if (launchedAt > 0L) {
            BrolyZGiganticClaw215.position(victim, landingX, landingY);
        } else {
            int n2 = DH23Access.x(victim);
            BrolyZGiganticClaw215.position(victim, n2, BrolyZChase215.groundAt(n2, bossY));
        }
    }

    public static synchronized void reset() {
        BrolyZGiganticClaw215.landHeldVictim();
        BrolyZGiganticClaw215.release(System.currentTimeMillis());
        owner = null;
        active = false;
        phase = 0;
        frame = 0;
        nextFrameAt = 0L;
        readyAt = 0L;
        consumedLights = 0;
        effectAt = 0L;
        hitAt = 0L;
        dustFinishAt = 0L;
        dustStartAt = 0L;
        damageApplied = false;
        launchedAt = 0L;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return active && owner != null && c_02 == owner && ba.pU == 215;
    }

    public static synchronized boolean readyFor(c_0 c_02, c_0 c_03, int n2, long l2, boolean bl2, int n3) {
        if (ba.pU != 215 || c_02 == null || c_03 == null || bl2 || active) {
            return false;
        }
        if (!DH23Access.alive(c_02) || !DH23Access.alive(c_03)) {
            return false;
        }
        if (BrolyZKiEnergy215.currentKi() < 100) {
            return false;
        }
        if (n2 < consumedLights) {
            consumedLights = n2;
        }
        return n2 >= consumedLights + 16 && l2 >= readyAt;
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, int n5, boolean bl2) {
        if (!BrolyZGiganticClaw215.readyFor(c_02, c_03, n5, l2, bl2, 0)) {
            return false;
        }
        if (!BrolyZKiEnergy215.spend(75)) {
            return false;
        }
        owner = c_02;
        victim = null;
        active = true;
        phase = 0;
        frame = 0;
        int n6 = direction = DH23Access.x(c_03) < n2 ? -1 : 1;
        if (DH23Access.x(c_03) == n2) {
            direction = n4 < 0 ? -1 : 1;
        }
        bossX = BrolyZGiganticClaw215.clamp(n2);
        bossY = n3;
        nextFrameAt = l2 + 59L;
        consumedLights = n5;
        readyAt = l2 + 35000L;
        damageApplied = false;
        launchedAt = 0L;
        BrolyZChase215.setSpecialFacing(owner, direction);
        return true;
    }

    private static long frameDuration() {
        if (phase == 0) {
            return 59L;
        }
        if (frame == 3 || frame == 9) {
            return 295L;
        }
        return frame >= 4 && frame <= 8 ? 67L : 59L;
    }

    private static void moveDash(c_0 c_02) {
        if (c_02 == null || !DH23Access.alive(c_02)) {
            return;
        }
        int n2 = DH23Access.x(c_02) - direction * 40 - bossX;
        bossX = BrolyZGiganticClaw215.clamp(bossX + Math.max(-65, Math.min(65, n2)));
        BrolyZChase215.setAttackFeetX(owner, bossX);
        BrolyZChase215.setSpecialFacing(owner, direction);
    }

    private static boolean canGrab(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && Math.abs(DH23Access.x(c_02) - BrolyZGiganticClaw215.handX(0)) <= 34 && Math.abs(DH23Access.ypos(c_02) - BrolyZGiganticClaw215.handFeetY(0)) <= 55;
    }

    private static int handX(int n2) {
        return bossX + direction * HAND_X[n2] - (direction < 0 ? 1 : 0);
    }

    private static int handY(int n2) {
        return bossY + HAND_Y[n2];
    }

    private static int handFeetY(int n2) {
        return BrolyZGiganticClaw215.handY(n2) + 14;
    }

    private static void grab(c_0 c_02, long l2) {
        victim = c_02;
        previousStun = 0L;
        try {
            Field field = BrolyZGiganticClaw215.stunField();
            if (field != null) {
                previousStun = field.getLong(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        phase = 1;
        frame = 0;
        nextFrameAt = l2 + BrolyZGiganticClaw215.frameDuration();
        BrolyZGiganticClaw215.moveVictim(0, l2);
        hitAt = l2;
        hitX = BrolyZGiganticClaw215.handX(0);
        hitY = BrolyZGiganticClaw215.handY(0);
        hitFace = direction;
        BrolyZGiganticClaw215.stun(l2);
    }

    private static void moveVictim(int n2, long l2) {
        if (victim == null || n2 < 0 || n2 >= 9) {
            return;
        }
        BrolyZGiganticClaw215.position(victim, BrolyZGiganticClaw215.handX(n2), BrolyZGiganticClaw215.handFeetY(n2));
        BrolyZGiganticClaw215.stun(l2);
    }

    private static void finisher(long l2) {
        if (damageApplied || victim == null) {
            return;
        }
        damageApplied = true;
        launchX = BrolyZGiganticClaw215.handX(9);
        launchY = BrolyZGiganticClaw215.handFeetY(9);
        BrolyZGiganticClaw215.position(victim, launchX, launchY);
        BrolyZDamage215.giganticClaw(victim);
        landingX = BrolyZGiganticClaw215.clamp(launchX + direction * 100);
        landingY = BrolyZChase215.groundAt(landingX, bossY);
        launchedAt = l2;
        effectAt = l2;
        effectReleaseAt = l2 + 295L;
        effectX = BrolyZGiganticClaw215.handX(9);
        effectY = BrolyZGiganticClaw215.handY(9);
        effectFace = direction;
        dustFinishAt = l2;
        dustFinishX = BrolyZGiganticClaw215.handX(9);
        dustFinishY = BrolyZChase215.groundAt(dustFinishX, bossY);
        dustFinishFace = direction;
    }

    private static void updateKnockback(long l2) {
        if (victim == null || launchedAt <= 0L) {
            return;
        }
        double d2 = Math.max(0.0, Math.min(1.0, (double)(l2 - launchedAt) / 420.0));
        int n2 = launchX + (int)Math.round((double)(landingX - launchX) * d2);
        int n3 = (int)Math.round((double)launchY + (double)(landingY - launchY) * d2 - 144.0 * d2 * (1.0 - d2));
        BrolyZGiganticClaw215.position(victim, n2, n3);
        BrolyZGiganticClaw215.stun(l2);
        if (d2 >= 1.0) {
            BrolyZGiganticClaw215.release(l2);
        }
    }

    private static void finish(long l2) {
        BrolyZGiganticClaw215.landHeldVictim();
        BrolyZGiganticClaw215.release(l2);
        owner = null;
        active = false;
    }

    public static synchronized boolean tickActive(c_0 c_02, c_0 c_03, long l2) {
        if (!BrolyZGiganticClaw215.activeFor(c_02)) {
            return false;
        }
        if (!DH23Access.alive(c_02) || ba.pU != 215) {
            BrolyZGiganticClaw215.finish(l2);
            return false;
        }
        int n2 = 0;
        while (active && l2 >= nextFrameAt && n2++ < 40) {
            long l3 = nextFrameAt;
            ++frame;
            if (phase == 0) {
                if (frame == 5) {
                    int n3 = bossX;
                    BrolyZGiganticClaw215.moveDash(c_03);
                    dustStartAt = l3;
                    dustStartX = n3;
                    dustStartY = bossY;
                    dustStartFace = direction;
                }
                if (frame == 6) {
                    BrolyZGiganticClaw215.moveDash(c_03);
                    if (BrolyZGiganticClaw215.canGrab(c_03)) {
                        BrolyZGiganticClaw215.grab(c_03, l3);
                        continue;
                    }
                }
                if (frame >= 13) {
                    BrolyZGiganticClaw215.finish(l3);
                    break;
                }
            } else {
                if (victim == null || !DH23Access.alive(victim)) {
                    BrolyZGiganticClaw215.finish(l3);
                    break;
                }
                if (frame == 9) {
                    BrolyZGiganticClaw215.finisher(l3);
                }
                if (frame >= 14) {
                    BrolyZGiganticClaw215.finish(l3);
                    break;
                }
                if (frame < 9) {
                    BrolyZGiganticClaw215.moveVictim(frame, l3);
                }
            }
            nextFrameAt = l3 + BrolyZGiganticClaw215.frameDuration();
        }
        if (active && phase == 1 && victim != null) {
            if (launchedAt > 0L) {
                BrolyZGiganticClaw215.updateKnockback(l2);
            } else {
                BrolyZGiganticClaw215.moveVictim(frame, l2);
            }
        }
        return active;
    }

    private static String path(String string, int n2) {
        return "/brolyz215/giganticclaw/" + string + "/frame_" + (n2 < 10 ? "00" : "0") + n2 + ".png";
    }

    private static Image load(Image[] imageArray, String string, int n2) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            try {
                imageArray[n2] = Image.createImage((String)BrolyZGiganticClaw215.path(string, n2));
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
        if (q_02 == null || !BrolyZGiganticClaw215.activeFor(c_02)) {
            return false;
        }
        if (phase == 0) {
            BrolyZGiganticClaw215.draw(q_02, BrolyZGiganticClaw215.load(startImages, "Start", frame), bossX, bossY, START_OX[frame], START_OY[frame], direction);
        } else {
            BrolyZGiganticClaw215.draw(q_02, BrolyZGiganticClaw215.load(acertouImages, "Acertou", frame), bossX, bossY, HIT_OX[frame], HIT_OY[frame], direction);
        }
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02) {
        int n2;
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (dustStartAt > 0L && l2 - dustStartAt < 834L && (n2 = (int)((l2 - dustStartAt) * 24L / 1000L)) < dustStartImages.length) {
            BrolyZGiganticClaw215.draw(q_02, BrolyZGiganticClaw215.load(dustStartImages, "DustStart", n2), dustStartX, dustStartY, DUST_START_OX[n2], DUST_START_OY[n2], dustStartFace);
        }
        if (hitAt > 0L && l2 - hitAt < 335L && (n2 = (int)((l2 - hitAt) * 18L / 1000L)) < hitImages.length) {
            BrolyZGiganticClaw215.draw(q_02, BrolyZGiganticClaw215.load(hitImages, "Hit3", n2), hitX, hitY, HIT3_OX[n2], HIT3_OY[n2], hitFace);
        }
        if (effectAt > 0L && l2 >= effectAt && l2 < effectReleaseAt + 295L) {
            int n3 = n2 = l2 < effectReleaseAt ? 0 : (int)((l2 - effectReleaseAt) * 17L / 1000L);
            if (n2 < effectImages.length) {
                BrolyZGiganticClaw215.draw(q_02, BrolyZGiganticClaw215.load(effectImages, "ClawEffect", n2), effectX, effectY, EFFECT_OX[n2], EFFECT_OY[n2], effectFace);
            }
        }
        if (dustFinishAt > 0L && l2 - dustFinishAt < 1060L && (n2 = (int)((l2 - dustFinishAt) * 17L / 1000L)) < dustFinishImages.length) {
            BrolyZGiganticClaw215.draw(q_02, BrolyZGiganticClaw215.load(dustFinishImages, "DustFinish", n2), dustFinishX, dustFinishY, DUST_FINISH_OX[n2], DUST_FINISH_OY[n2], dustFinishFace);
        }
    }
}

