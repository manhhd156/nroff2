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
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.BrolyGiganticCharge362;
import patch.BrolyGiganticFury363;
import patch.BrolyGiganticHeave369;
import patch.BrolyGiganticImpact374;
import patch.BrolyHeavy214;
import patch.BrolyIntro214;
import patch.BrolyLight214;
import patch.BrolyMeteorShower381;
import patch.BrolyRagingQuake386;
import patch.BrolySparking214;
import patch.BrolySpecial214;
import patch.BrolyUltimate389Meta;
import patch.BrolyUltimate390Motion;
import patch.DH23Access;

public final class BrolyUltimate389 {
    private static final int MAP = 214;
    private static final int OFF = 0;
    private static final int TELE_NEAR = 1;
    private static final int TELE_AWAY = 2;
    private static final int PT1 = 3;
    private static final int MISS = 4;
    private static final int PT2 = 5;
    private static final int CINEMA = 6;
    private static final int PT3 = 7;
    private static final int FINAL = 8;
    private static final int[] META = new int[]{-1, 0, 0, 1, 2, 3, -1, 4, 5};
    private static final int[] COUNT = new int[]{4, 24, 6, 12, 16, 19};
    private static final int[] FPS = new int[]{18, 17, 17, 13, 15, 17};
    private static final String[] NAME = new String[]{"Teletransporte_Chao", "UltimateAttack_Pt1", "UltimateAttack_Errou", "UltimateAttack_Pt2", "UltimateAttack_Pt3", "UltimateAttack_Final"};
    private static final Image[][] FRAMES = new Image[][]{new Image[4], new Image[24], new Image[6], new Image[12], new Image[16], new Image[19]};
    private static final Image[] CINEMA_IMAGES = new Image[31];
    private static final long TEST_COOLDOWN_MS = 5000L;
    private static c_0 owner;
    private static c_0 target;
    private static int stage;
    private static int face;
    private static long stageAt;
    private static long cooldownUntil;
    private static int lightsAtLastUse;
    private static int nearX;
    private static int farX;
    private static int victimX;
    private static int victimY;
    private static boolean nearMoved;
    private static boolean farMoved;
    private static boolean dashMoved;
    private static boolean caught;
    private static boolean finalDamaged;
    private static boolean launched;
    private static long lastBeamDamage;
    private static Field stunField;
    private static int lastFrame;
    private static int lastStage;
    private static int[] rayPixels;
    private static int rayWidth;
    private static int rayHeight;
    private static int rayType;
    private static int rayFrame;
    private static final Image[] HIT_FX;
    private static final Image[] EXPLOSION_FX;
    private static final long[] FX_TIME;
    private static final int[] FX_X;
    private static final int[] FX_Y;
    private static final int[] FX_KIND;
    private static int fxCursor;
    private static int lastExplosionFrame;

    private BrolyUltimate389() {
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return owner == c_02 && stage != 0 && ba.pU == 214;
    }

    public static synchronized int stageForTest() {
        return stage;
    }

    public static synchronized int frameForTest() {
        return stage == 0 ? -1 : BrolyUltimate389.frameAt(stage, System.currentTimeMillis() - stageAt);
    }

    private static void unstun() {
        if (target == null) {
            return;
        }
        try {
            if (stunField == null) {
                stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunField.setAccessible(true);
            }
            stunField.setLong(target, 0L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void stun(long l2) {
        if (!BrolyUltimate389.alive(target)) {
            return;
        }
        try {
            long l3;
            target.blackRoseSpecialStunPulse();
            if (stunField == null) {
                stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunField.setAccessible(true);
            }
            if ((l3 = stunField.getLong(target)) < l2 + 700L) {
                stunField.setLong(target, l2 + 700L);
            }
        }
        catch (Throwable throwable) {
            try {
                target.blackRoseSpecialStunPulse();
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    private static void clear(boolean bl2) {
        BrolyUltimate390Motion.reset();
        BrolyUltimate389.unstun();
        owner = null;
        target = null;
        stage = 0;
        launched = false;
        finalDamaged = false;
        caught = false;
        dashMoved = false;
        farMoved = false;
        nearMoved = false;
        lastStage = -1;
        lastFrame = -1;
        rayPixels = null;
        rayFrame = -1;
        rayType = -1;
        lastExplosionFrame = -1;
        for (int i = 0; i < FX_TIME.length; ++i) {
            BrolyUltimate389.FX_TIME[i] = 0L;
        }
        if (bl2) {
            cooldownUntil = 0L;
            lightsAtLastUse = 0;
        }
    }

    public static synchronized void reset() {
        BrolyUltimate389.clear(true);
    }

    private static int clampX(int n2) {
        int n3 = ba.pM > 0 ? ba.pM : 1920;
        return Math.max(35, Math.min(n3 - 35, n2));
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2, int n2) {
        BrolyUltimate390Motion.reset();
        owner = c_02;
        target = c_03;
        victimX = DH23Access.x(c_03);
        victimY = DH23Access.ypos(c_03);
        int n3 = face = victimX >= DH23Access.x(c_02) ? 1 : -1;
        if (victimX == DH23Access.x(c_02)) {
            face = n2 < 0 ? -1 : 1;
        }
        nearX = BrolyUltimate389.clampX(victimX - face * 35);
        farX = BrolyUltimate389.clampX(victimX - face * 120);
        launched = false;
        finalDamaged = false;
        caught = false;
        dashMoved = false;
        farMoved = false;
        nearMoved = false;
        lastBeamDamage = 0L;
        stage = 1;
        stageAt = l2;
        cooldownUntil = l2 + 180000L;
        lightsAtLastUse = BrolyLight214.completedCountForTest();
        lastStage = -1;
        lastFrame = -1;
        lastExplosionFrame = -1;
    }

    private static boolean anotherAction(c_0 c_02) {
        return BrolyLight214.activeFor(c_02) || BrolyRagingQuake386.activeFor(c_02) || BrolyMeteorShower381.activeFor(c_02) || BrolyGiganticImpact374.activeFor(c_02) || BrolyGiganticHeave369.activeFor(c_02) || BrolyGiganticFury363.activeFor(c_02) || BrolyGiganticCharge362.activeFor(c_02) || BrolySpecial214.activeFor(c_02) || BrolySparking214.burstActiveFor(c_02) || BrolyHeavy214.activeFor(c_02);
    }

    public static synchronized boolean flightMux(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        if (ba.pU != 214 || !BrolyUltimate389.alive(c_02)) {
            if (owner != null) {
                BrolyUltimate389.clear(true);
            }
            return false;
        }
        if (owner != null && owner != c_02) {
            BrolyUltimate389.clear(true);
        }
        if (stage != 0) {
            BrolyUltimate389.tick(l2);
            return true;
        }
        int n3 = BrolyLight214.completedCountForTest();
        if (n3 < lightsAtLastUse) {
            lightsAtLastUse = n3;
        }
        if (!BrolyUltimate389.alive(c_03) || BrolyUltimate389.anotherAction(c_02) || n3 - lightsAtLastUse < 30 || l2 < cooldownUntil || !BrolyIntro214.isFinished()) {
            return false;
        }
        BrolyUltimate389.begin(c_02, c_03, l2, n2);
        return true;
    }

    private static long duration(int n2) {
        if (n2 == 6) {
            return 2066L;
        }
        int n3 = META[n2];
        long l2 = 0L;
        for (int i = 0; i < COUNT[n3]; ++i) {
            l2 += 1000L * (long)BrolyUltimate389Meta.HOLD[n3][i] / (long)FPS[n3];
        }
        return l2;
    }

    private static int frameAt(int n2, long l2) {
        if (n2 == 6) {
            return 13 + Math.min(30, (int)(Math.max(0L, l2) * 15L / 1000L));
        }
        int n3 = META[n2];
        long l3 = 0L;
        for (int i = 0; i < COUNT[n3]; ++i) {
            if (l2 >= (l3 += 1000L * (long)BrolyUltimate389Meta.HOLD[n3][i] / (long)FPS[n3])) continue;
            return i;
        }
        return COUNT[n3] - 1;
    }

    private static void enter(int n2, long l2) {
        stage = n2;
        stageAt = l2;
        lastStage = -1;
        lastFrame = -1;
        lastExplosionFrame = -1;
        rayFrame = -1;
        rayType = -1;
        rayPixels = null;
    }

    private static void position(c_0 c_02, int n2, int n3) {
        if (c_02 == null) {
            return;
        }
        try {
            DH23Access.setX(c_02, n2);
            DH23Access.setY(c_02, n3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void next(long l2) {
        if (stage == 1) {
            BrolyUltimate389.position(owner, nearX, DH23Access.ypos(target));
            BrolyUltimate389.stun(l2);
            BrolyUltimate389.enter(2, l2);
        } else if (stage == 2) {
            BrolyUltimate389.position(owner, farX, DH23Access.ypos(owner));
            BrolyUltimate389.enter(3, l2);
        } else if (stage == 3) {
            if (caught) {
                BrolyUltimate389.enter(5, l2);
            } else {
                BrolyUltimate389.enter(4, l2);
            }
        } else if (stage == 4) {
            BrolyUltimate389.clear(false);
        } else if (stage == 5) {
            BrolyUltimate390Motion.holdPosition(owner, farX, DH23Access.ypos(owner));
            BrolyUltimate389.enter(6, l2);
        } else if (stage == 6) {
            BrolyUltimate389.enter(7, l2);
        } else if (stage == 7) {
            BrolyUltimate389.enter(8, l2);
        } else if (stage == 8) {
            BrolyUltimate389.clear(false);
        }
    }

    private static long saturatedTwice(long l2) {
        return l2 > 0x3FFFFFFFFFFFFFFFL ? Long.MAX_VALUE : Math.max(0L, l2) * 2L;
    }

    private static long saturatedTimes(long l2, long l3) {
        return l2 > Long.MAX_VALUE / l3 ? Long.MAX_VALUE : Math.max(0L, l2) * l3;
    }

    private static long finisherDamage(c_0 c_02) {
        return Math.max(2000000000L, BrolyUltimate389.saturatedTwice(DH23Access.maxHp(c_02)));
    }

    private static void effect(int n2, int n3, int n4, long l2) {
        int n5 = fxCursor++ % FX_TIME.length;
        BrolyUltimate389.FX_KIND[n5] = n2;
        BrolyUltimate389.FX_X[n5] = n3;
        BrolyUltimate389.FX_Y[n5] = n4;
        BrolyUltimate389.FX_TIME[n5] = l2;
    }

    private static boolean greenPixel(int n2) {
        int n3 = n2 >>> 24 & 0xFF;
        int n4 = n2 >>> 16 & 0xFF;
        int n5 = n2 >>> 8 & 0xFF;
        int n6 = n2 & 0xFF;
        return n3 > 190 && n5 > 148 && n5 > n6 + 35 && (n5 > 200 || n4 > 175 && (double)n5 > (double)n4 * 0.78);
    }

    private static Image image(int n2, int n3) {
        if (n2 < 0 || n3 < 0 || n3 >= COUNT[n2]) {
            return null;
        }
        Image image = FRAMES[n2][n3];
        if (image != null) {
            return image;
        }
        try {
            String string = (n3 < 10 ? "00" : (n3 < 100 ? "0" : "")) + n3;
            BrolyUltimate389.FRAMES[n2][n3] = image = Image.createImage((String)("/broly214/ultimate/player/" + NAME[n2] + "/frame_" + string + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return image;
    }

    private static void rayCache(int n2, int n3) {
        if (rayType == n2 && rayFrame == n3) {
            return;
        }
        rayType = n2;
        rayFrame = n3;
        rayPixels = null;
        Image image = BrolyUltimate389.image(n2, n3);
        if (image == null) {
            return;
        }
        try {
            rayWidth = image.getWidth();
            rayHeight = image.getHeight();
            rayPixels = new int[rayWidth * rayHeight];
            image.getRGB(rayPixels, 0, rayWidth, 0, 0, rayWidth, rayHeight);
        }
        catch (Throwable throwable) {
            rayPixels = null;
        }
    }

    private static boolean beamTouches(int n2, int n3) {
        if (!BrolyUltimate389.alive(target) || owner == null) {
            return false;
        }
        BrolyUltimate389.rayCache(n2, n3);
        if (rayPixels == null) {
            return false;
        }
        int n4 = BrolyUltimate389Meta.OX[n2][n3];
        int n5 = BrolyUltimate389Meta.OY[n2][n3];
        int n6 = DH23Access.x(owner);
        int n7 = DH23Access.ypos(owner);
        int n8 = DH23Access.x(target);
        int n9 = DH23Access.ypos(target);
        for (int i = n9 - 62; i <= n9 - 2; i += 4) {
            int n10 = i - n7 + n5;
            if (n10 < 0 || n10 >= rayHeight) continue;
            for (int j = n8 - 18; j <= n8 + 18; j += 4) {
                int n11;
                if ((j - n6) * face < 35) continue;
                int n12 = n11 = face > 0 ? j - n6 + n4 : n6 + n4 - 1 - j;
                if (n11 < 0 || n11 >= rayWidth || !BrolyUltimate389.greenPixel(rayPixels[n10 * rayWidth + n11])) continue;
                return true;
            }
        }
        return false;
    }

    private static void beamDamage(int n2, int n3, long l2) {
        int n4 = META[n2];
        if (!BrolyUltimate389.beamTouches(n4, n3)) {
            return;
        }
        if (n2 == 7) {
            if (l2 - lastBeamDamage < 200L) {
                return;
            }
            lastBeamDamage = l2;
            long l3 = Math.max(1000000L, DH23Access.maxHp(target) / 20L);
            DH23Access.damage(target, l3);
            BrolyUltimate389.effect(0, DH23Access.x(target), DH23Access.ypos(target) - 34, l2);
        } else if (n2 == 8 && !finalDamaged) {
            finalDamaged = true;
            DH23Access.damage(target, BrolyUltimate389.finisherDamage(target));
            BrolyUltimate389.effect(0, DH23Access.x(target), DH23Access.ypos(target) - 34, l2);
            if (BrolyUltimate389.alive(target)) {
                long l4 = Math.max(2000000000L, BrolyUltimate389.saturatedTimes(DH23Access.maxHp(target), 200L));
                DH23Access.damage(target, l4);
            }
        }
    }

    private static void tick(long l2) {
        int n2;
        if (stage == 0 || owner == null) {
            BrolyUltimate390Motion.update(l2, owner, target, stage, caught, face);
            return;
        }
        if (ba.pU != 214 || !BrolyUltimate389.alive(owner)) {
            BrolyUltimate389.clear(false);
            BrolyUltimate390Motion.update(l2, owner, target, stage, caught, face);
            return;
        }
        if (stage >= 2 && stage <= 8) {
            BrolyUltimate389.stun(l2);
        }
        int n3 = 0;
        while (stage != 0 && l2 - stageAt >= BrolyUltimate389.duration(stage) && n3++ < 12) {
            n2 = stage;
            if (n2 == 3 && !dashMoved) {
                BrolyUltimate389.position(owner, BrolyUltimate389.clampX(victimX - face * 34), DH23Access.ypos(owner));
                dashMoved = true;
                caught = BrolyUltimate389.alive(target) && Math.abs(DH23Access.x(owner) - DH23Access.x(target)) <= 68;
            }
            BrolyUltimate389.next(stageAt + BrolyUltimate389.duration(n2));
        }
        if (stage == 0) {
            BrolyUltimate390Motion.update(l2, owner, target, stage, caught, face);
            return;
        }
        n2 = BrolyUltimate389.frameAt(stage, l2 - stageAt);
        if (stage == 1 && n2 >= 2 && !nearMoved) {
            BrolyUltimate389.position(owner, nearX, DH23Access.ypos(target));
            nearMoved = true;
            BrolyUltimate389.stun(l2);
        }
        if (stage == 2 && n2 >= 2 && !farMoved) {
            BrolyUltimate389.position(owner, farX, DH23Access.ypos(owner));
            farMoved = true;
        }
        if (stage == 3 && n2 >= 18) {
            int n4 = n2 == 18 ? 86 : (n2 == 19 ? 60 : 34);
            BrolyUltimate389.position(owner, BrolyUltimate389.clampX(victimX - face * n4), DH23Access.ypos(owner));
            dashMoved = true;
        }
        if (!(stage != 3 || n2 != 19 && n2 != 20 || caught)) {
            boolean bl2 = caught = BrolyUltimate389.alive(target) && Math.abs(DH23Access.x(owner) - DH23Access.x(target)) <= 68 && Math.abs(DH23Access.ypos(owner) - DH23Access.ypos(target)) <= 85;
        }
        if (stage == 7 || stage == 8) {
            BrolyUltimate389.beamDamage(stage, n2, l2);
        }
        if (stage == 8 && n2 <= 2 && lastExplosionFrame != n2) {
            lastExplosionFrame = n2;
            int[] nArray = new int[]{160, 270, 480};
            int[] nArray2 = new int[]{70, 100, 150};
            BrolyUltimate389.effect(1, DH23Access.x(target) + face * nArray[n2], DH23Access.ypos(target) - nArray2[n2], l2);
        }
        if (stage == 8 && n2 >= 18 && !launched) {
            launched = true;
            if (BrolyUltimate389.alive(target)) {
                BrolyUltimate390Motion.noFinalLift(target, DH23Access.ypos(target) - 50);
            }
        }
        BrolyUltimate390Motion.update(l2, owner, target, stage, caught, face);
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, int n4, int n5, boolean bl2) {
        if (q_02 == null || image == null) {
            return;
        }
        try {
            if (bl2) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n2 - image.getWidth() + n4, n3 - n5, 20);
            } else {
                q_02.a(image, n2 - n4, n3 - n5, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Image fxImage(int n2, int n3) {
        Image[] imageArray;
        Image[] imageArray2 = imageArray = n2 == 0 ? HIT_FX : EXPLOSION_FX;
        if (imageArray[n3] != null) {
            return imageArray[n3];
        }
        String string = n2 == 0 ? "/broly214/effects/t335/Hit3/" : "/broly214/ultimate/effect/Explosao4/";
        try {
            String string2 = (n3 < 10 ? "00" : "0") + n3;
            imageArray[n3] = Image.createImage((String)(string + "frame_" + string2 + ".png"));
            return imageArray[n3];
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void drawEffects(q_0 q_02, long l2) {
        for (int i = 0; i < FX_TIME.length; ++i) {
            Image image;
            int n2;
            long l3 = l2 - FX_TIME[i];
            if (FX_TIME[i] <= 0L || l3 < 0L || l3 > 600L) continue;
            int n3 = FX_KIND[i];
            int n4 = (int)(l3 * (long)(n3 == 0 ? 15 : 22) / 1000L);
            int n5 = n2 = n3 == 0 ? 6 : 12;
            if (n4 >= n2 || (image = BrolyUltimate389.fxImage(n3, n4)) == null) continue;
            BrolyUltimate389.draw(q_02, image, FX_X[i], FX_Y[i], image.getWidth() / 2, image.getHeight() / 2, false);
        }
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        if (!BrolyUltimate389.activeFor(c_02)) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        BrolyUltimate389.tick(l2);
        if (stage == 0) {
            return false;
        }
        if (stage == 6) {
            return true;
        }
        int n2 = META[stage];
        int n3 = BrolyUltimate389.frameAt(stage, l2 - stageAt);
        Image image = BrolyUltimate389.image(n2, n3);
        BrolyUltimate389.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), BrolyUltimate389Meta.OX[n2][n3], BrolyUltimate389Meta.OY[n2][n3], face < 0);
        BrolyUltimate389.drawEffects(q_02, l2);
        return true;
    }

    private static Image cinematic(int n2) {
        int n3 = n2 - 13;
        if (n3 < 0 || n3 >= CINEMA_IMAGES.length) {
            return null;
        }
        if (CINEMA_IMAGES[n3] != null) {
            return CINEMA_IMAGES[n3];
        }
        try {
            String string = (n2 < 10 ? "00" : "0") + n2;
            Image image = Image.createImage((String)("/broly214/ultimate/cinema/frame_" + string + ".png"));
            for (int i = 0; i < CINEMA_IMAGES.length; ++i) {
                if (i == n3) continue;
                BrolyUltimate389.CINEMA_IMAGES[i] = null;
            }
            BrolyUltimate389.CINEMA_IMAGES[n3] = image;
            return image;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static synchronized void paintTop(q_0 q_02) {
        if (q_02 == null || ba.pU != 214 || stage != 6) {
            return;
        }
        long l2 = System.currentTimeMillis();
        BrolyUltimate389.tick(l2);
        if (stage != 6) {
            return;
        }
        Image image = BrolyUltimate389.cinematic(BrolyUltimate389.frameAt(6, l2 - stageAt));
        if (image == null) {
            return;
        }
        try {
            int n2;
            int n3 = q_02.i();
            int n4 = q_02.j();
            int n5 = ai_0.jZ > 0 ? ai_0.jZ : 540;
            int n6 = n2 = ai_0.ka > 0 ? ai_0.ka : 304;
            if (n3 != 0 || n4 != 0) {
                q_02.e(-n3, -n4);
            }
            q_02.f(0, 0, n5, n2);
            q_02.a(image, n5 / 2, n2 / 2, 3);
            if (n3 != 0 || n4 != 0) {
                q_02.e(n3, n4);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        stage = 0;
        face = 1;
        lastFrame = -1;
        lastStage = -1;
        rayType = -1;
        rayFrame = -1;
        HIT_FX = new Image[6];
        EXPLOSION_FX = new Image[12];
        FX_TIME = new long[12];
        FX_X = new int[12];
        FX_Y = new int[12];
        FX_KIND = new int[12];
        lastExplosionFrame = -1;
    }
}

