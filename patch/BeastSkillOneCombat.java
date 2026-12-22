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
import java.util.Random;
import javax.microedition.lcdui.Image;
import patch.BeastChase;
import patch.BeastControlPause;
import patch.BeastFlight;
import patch.BeastGroundHeavy;
import patch.BeastGroundMedium;
import patch.BeastHeavyMotion;
import patch.BeastHitKillCharge;
import patch.BeastKiCharge;
import patch.BeastKiEnergy;
import patch.BeastLight;
import patch.BeastReaction;
import patch.BeastSkillFourMux;
import patch.BeastSkillTwoCombat;
import patch.DH23Access;
import patch.GohanBeastWorldBoss;

public final class BeastSkillOneCombat {
    private static final int BOSS = -30118;
    private static final int READY_LIGHTS = 8;
    private static final long REUSE_MS = 10000L;
    private static final int MIN_START_KI = 150;
    private static final String ROOT = "/x1/beast_intro/skill1/";
    private static final String[] NAMES = new String[]{"Skill1_Variacao1", "Skill1_Variacao2"};
    private static final int[] FPS = new int[]{15, 17};
    private static final int[] COUNTS = new int[]{12, 28};
    private static final int[][] PIVOT_X = new int[][]{{20, 15, 17, 17, 17, 17, 17, 43, 45, 17, 13, 16}, {14, 22, 18, 18, 34, 33, 37, 41, 19, 24, 16, 33, 34, 37, 35, 17, 22, 16, 33, 34, 37, 57, 72, 78, 16, 14, 16, 14}};
    private static final int[][] PIVOT_Y = new int[][]{{52, 50, 55, 55, 52, 52, 52, 53, 53, 53, 53, 55}, {55, 57, 52, 52, 34, 32, 30, 55, 55, 55, 55, 50, 38, 32, 51, 58, 62, 51, 50, 38, 32, 53, 55, 53, 53, 53, 56, 55}};
    private static final Image[][] IMAGES = new Image[][]{new Image[12], new Image[28]};
    private static final Random RNG = new Random();
    private static c_0 owner;
    private static c_0 target;
    private static int variation;
    private static int frame;
    private static int previousFrame;
    private static int face;
    private static int lightProgress;
    private static long elapsed;
    private static long lastTick;
    private static long lastUsed;
    private static boolean connected;
    private static Field stunUntil;
    private static Field nativeRenderX;

    private BeastSkillOneCombat() {
    }

    public static synchronized void reset() {
        BeastSkillTwoCombat.reset();
        owner = null;
        target = null;
        variation = -1;
        frame = 0;
        previousFrame = -1;
        elapsed = 0L;
        lastTick = 0L;
        lightProgress = 0;
        connected = false;
        lastUsed = 0L;
        BeastSkillFourMux.reset();
    }

    private static void clearActive() {
        owner = null;
        target = null;
        variation = -1;
        frame = 0;
        previousFrame = -1;
        elapsed = 0L;
        lastTick = 0L;
        connected = false;
    }

    public static synchronized void onLightFinished() {
        if (lightProgress < 8) {
            ++lightProgress;
        }
        BeastSkillTwoCombat.onLightFinished();
        BeastSkillFourMux.onLightFinished();
    }

    public static synchronized boolean activeFor(Object object) {
        return variation >= 0 && owner == object;
    }

    public static boolean activeOrHeavy(Object object) {
        if (BeastSkillFourMux.activeFor(object)) {
            return true;
        }
        return BeastSkillOneCombat.activeFor(object) || BeastSkillTwoCombat.activeFor(object) || BeastGroundHeavy.activeFor(object);
    }

    public static boolean activeOrMedium(Object object) {
        if (BeastSkillFourMux.activeFor(object)) {
            return true;
        }
        return BeastSkillOneCombat.activeFor(object) || BeastSkillTwoCombat.activeFor(object) || BeastGroundMedium.activeFor(object);
    }

    public static synchronized boolean renderActiveOrHeavy(Object object, Object object2) {
        if (BeastControlPause.render(object, object2)) {
            return true;
        }
        if (BeastSkillFourMux.activeFor(object)) {
            return BeastSkillFourMux.renderActive(object2);
        }
        if (BeastSkillTwoCombat.activeFor(object)) {
            return BeastSkillTwoCombat.renderActive(object2);
        }
        if (BeastSkillOneCombat.activeFor(object)) {
            return BeastSkillOneCombat.renderActive(object2);
        }
        return BeastGroundHeavy.renderOrIdle(object, object2);
    }

    private static boolean canStart(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || DH23Access.z(c_02) != -30118 || c_03 == null || !DH23Access.alive(c_02) || !DH23Access.alive(c_03)) {
            return false;
        }
        if (lightProgress < 8 || l2 < lastUsed + 10000L) {
            return false;
        }
        if (BeastKiEnergy.currentKi() < 150 || BeastSkillTwoCombat.activeFor(c_02) || BeastGroundMedium.activeFor(c_02) || BeastGroundHeavy.activeFor(c_02) || BeastKiCharge.activeFor(c_02) || BeastHitKillCharge.activeFor(c_02) || BeastReaction.activeFor(c_02) || BeastHeavyMotion.active() || BeastFlight.modeForTest() != 0 || BeastLight.activeMoveForTest() >= 0) {
            return false;
        }
        return Math.abs(DH23Access.x(c_03) - DH23Access.x(c_02)) <= 100 && Math.abs(DH23Access.ypos(c_03) - DH23Access.ypos(c_02)) <= 65;
    }

    private static boolean start(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        if (!BeastSkillOneCombat.canStart(c_02, c_03, l2)) {
            return false;
        }
        int n3 = BeastKiEnergy.currentKi() >= 100 ? RNG.nextInt(2) : 0;
        int n4 = n2 = n3 == 0 ? 50 : 100;
        if (!BeastKiEnergy.spend(n2)) {
            return false;
        }
        owner = c_02;
        target = c_03;
        variation = n3;
        frame = 0;
        previousFrame = -1;
        face = DH23Access.x(c_03) < DH23Access.x(c_02) ? -1 : 1;
        connected = false;
        elapsed = 0L;
        lastTick = l2;
        lastUsed = l2;
        lightProgress = 0;
        BeastChase.reset();
        return true;
    }

    public static synchronized boolean renderOrLight(Object object, Object object2) {
        if (BeastControlPause.render(object, object2)) {
            return true;
        }
        if (object instanceof c_0 && BeastSkillFourMux.tryStart((c_0)object, DH23Access.player(), System.currentTimeMillis())) {
            return BeastSkillFourMux.renderActive(object2);
        }
        try {
            if (object instanceof c_0) {
                c_0 c_02 = (c_0)object;
                if (owner != null && owner != c_02) {
                    BeastSkillOneCombat.clearActive();
                }
                if (BeastSkillTwoCombat.tryStart(c_02, DH23Access.player(), System.currentTimeMillis())) {
                    return BeastSkillTwoCombat.renderActive(object2);
                }
                if (variation < 0) {
                    BeastSkillOneCombat.start(c_02, DH23Access.player(), System.currentTimeMillis());
                }
                if (BeastSkillOneCombat.activeFor(c_02)) {
                    return BeastSkillOneCombat.renderActive(object2);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return BeastLight.renderBoss(object, object2);
    }

    private static void setBossX(int n2) {
        if (owner == null) {
            return;
        }
        int n3 = n2;
        if (ba.pM > 85) {
            n3 = Math.max(35, Math.min(ba.pM - 35, n3));
        }
        DH23Access.setX(owner, n3);
        try {
            if (nativeRenderX == null) {
                for (Field field : c_0.class.getDeclaredFields()) {
                    if (!field.getName().equals("g") || field.getType() != Integer.TYPE) continue;
                    field.setAccessible(true);
                    nativeRenderX = field;
                    break;
                }
            }
            if (nativeRenderX != null) {
                nativeRenderX.setInt(owner, n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void follow(int n2) {
        if (target == null || owner == null) {
            return;
        }
        BeastSkillOneCombat.setBossX(DH23Access.x(target) - face * n2);
    }

    private static void approach(int n2, int n3) {
        if (target == null || owner == null) {
            return;
        }
        int n4 = DH23Access.x(target) - face * n3;
        int n5 = n4 - DH23Access.x(owner);
        BeastSkillOneCombat.setBossX(DH23Access.x(owner) + Math.max(-n2, Math.min(n2, n5)));
    }

    private static void holdStun(long l2) {
        if (!connected || target == null || !DH23Access.alive(target)) {
            return;
        }
        try {
            target.blackRoseSpecialStunPulse();
            if (stunUntil == null) {
                stunUntil = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunUntil.setAccessible(true);
            }
            stunUntil.setLong(target, Math.max(stunUntil.getLong(target), l2 + 220L));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void strike(int n2, int n3, long l2) {
        if (owner == null || target == null || !DH23Access.alive(target)) {
            return;
        }
        int n4 = DH23Access.x(target) - DH23Access.x(owner);
        if (Math.abs(n4) > n3 || Math.abs(DH23Access.ypos(target) - DH23Access.ypos(owner)) > 70 || face * n4 < -12) {
            return;
        }
        DH23Access.damage(target, GohanBeastWorldBoss.rollBaseDamage());
        connected = true;
        if (DH23Access.alive(target)) {
            BeastHeavyMotion.launch(target, face, n2, 0, 230, l2);
            BeastSkillOneCombat.holdStun(l2);
        }
    }

    private static void event(int n2, long l2) {
        if (variation == 0) {
            if (n2 == 2) {
                BeastSkillOneCombat.approach(35, 20);
            }
            if (n2 == 3) {
                BeastSkillOneCombat.strike(55, 70, l2);
            }
            if (n2 == 5 || n2 == 6) {
                BeastSkillOneCombat.approach(20, 24);
            }
            if (n2 == 7) {
                BeastSkillOneCombat.follow(20);
            }
            if (n2 == 8) {
                BeastSkillOneCombat.strike(65, 70, l2);
            }
            if (n2 == 9) {
                BeastSkillOneCombat.follow(26);
            }
        } else if (variation == 1) {
            if (n2 == 5 || n2 == 13 || n2 == 20) {
                BeastSkillOneCombat.follow(21);
            }
            if (n2 == 8) {
                BeastSkillOneCombat.strike(45, 65, l2);
            }
            if (n2 == 15) {
                BeastSkillOneCombat.strike(40, 65, l2);
            }
            if (n2 == 22) {
                BeastSkillOneCombat.strike(50, 75, l2);
            }
            if (n2 == 23) {
                BeastSkillOneCombat.follow(30);
            }
        }
    }

    private static boolean renderActive(Object object) {
        if (BeastControlPause.renderCurrent(object)) {
            return true;
        }
        if (owner == null || variation < 0 || !DH23Access.alive(owner)) {
            BeastSkillOneCombat.clearActive();
            return false;
        }
        long l2 = System.currentTimeMillis();
        long l3 = Math.max(0L, Math.min(100L, l2 - lastTick));
        lastTick = l2;
        int n2 = (int)Math.min((long)COUNTS[variation], (elapsed += l3) * (long)FPS[variation] / 1000L);
        for (int i = previousFrame + 1; i <= n2 && i < COUNTS[variation]; ++i) {
            BeastSkillOneCombat.event(i, l2);
        }
        previousFrame = n2;
        if (connected) {
            BeastSkillOneCombat.holdStun(l2);
        }
        if (n2 >= COUNTS[variation]) {
            BeastSkillOneCombat.clearActive();
            return false;
        }
        frame = n2;
        try {
            Image image = BeastSkillOneCombat.image(variation, n2);
            int n3 = image.getWidth();
            int n4 = image.getHeight();
            int n5 = PIVOT_X[variation][n2];
            int n6 = PIVOT_Y[variation][n2];
            int n7 = DH23Access.x(owner) - (face < 0 ? n3 - n5 : n5);
            int n8 = DH23Access.ypos(owner) - n6;
            ((q_0)object).a(image, 0, 0, n3, n4, face < 0 ? 2 : 0, n7, n8, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    private static Image image(int n2, int n3) throws Exception {
        if (IMAGES[n2][n3] == null) {
            String string = n3 < 10 ? "00" + n3 : "0" + n3;
            BeastSkillOneCombat.IMAGES[n2][n3] = Image.createImage((String)(ROOT + NAMES[n2] + "/frame_" + string + ".png"));
        }
        return IMAGES[n2][n3];
    }

    public static synchronized int activeVariationForTest() {
        return variation;
    }

    public static synchronized int currentFrameForTest() {
        return frame;
    }

    public static synchronized int pendingLightForTest() {
        return lightProgress;
    }

    static {
        variation = -1;
        face = 1;
    }
}

