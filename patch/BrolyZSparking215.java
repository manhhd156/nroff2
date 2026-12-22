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
import patch.BrolyZChase215;
import patch.DH23Access;

public final class BrolyZSparking215 {
    private static final int MAP = 215;
    private static final int FPS = 17;
    private static final int POSE_FRAMES = 8;
    private static final int AURA_FPS = 7;
    private static final int AURA_FRAMES = 4;
    private static final long NORMAL_MS = 14000L;
    private static final long CRITICAL_MS = 21000L;
    private static final long COOLDOWN_MS = 50000L;
    private static final int LIGHTS_BEFORE_FIRST = 6;
    private static final int LIGHTS_BEFORE_GUARANTEE = 10;
    private static final int SHOCK_REACH = 53;
    private static final long SHOCK_ARC_MS = 520L;
    private static final int[] POSE_OX = new int[]{20, 20, 50, 53, 57, 73, 66, 67};
    private static final int[] POSE_OY = new int[]{74, 68, 85, 91, 95, 110, 105, 101};
    private static final int[] AURA_OX = new int[]{16, 16, 17, 16};
    private static final int[] AURA_OY = new int[]{47, 49, 48, 44};
    private static final Image[] poseImages = new Image[8];
    private static final Image[] auraImages = new Image[4];
    private static final Random random = new Random();
    private static c_0 owner;
    private static c_0 victim;
    private static Field nativeX;
    private static Field nativeY;
    private static Field stunUntil;
    private static long oldStunUntil;
    private static int face;
    private static boolean posing;
    private static boolean buffActive;
    private static boolean burstDone;
    private static long poseAt;
    private static long buffAt;
    private static long buffDuration;
    private static long cooldownUntil;
    private static long maximumHp;
    private static long accountedHeal;
    private static int healPercent;
    private static int nextLightAttempt;
    private static int guaranteedAt;
    private static int launchFromX;
    private static int launchFromY;
    private static int launchToX;
    private static int launchToY;
    private static long launchAt;

    private BrolyZSparking215() {
    }

    private static Field integerField(String string) {
        try {
            Field field = c_0.class.getDeclaredField(string);
            if (field.getType() != Integer.TYPE) {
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
            try {
                stunUntil = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunUntil.setAccessible(true);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return stunUntil;
    }

    private static void positionVictim(c_0 c_02, int n2, int n3) {
        DH23Access.setX(c_02, n2);
        DH23Access.setY(c_02, n3);
        try {
            if (nativeX == null) {
                nativeX = BrolyZSparking215.integerField("g");
            }
            if (nativeY == null) {
                nativeY = BrolyZSparking215.integerField("h");
            }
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

    private static void stunVictim(long l2) {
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
            Field field = BrolyZSparking215.stunField();
            if (field != null) {
                field.setLong(victim, Math.max(field.getLong(victim), l2 + 230L));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void releaseVictim(long l2) {
        if (victim == null) {
            return;
        }
        try {
            Field field = BrolyZSparking215.stunField();
            if (field != null) {
                field.setLong(victim, Math.max(l2, oldStunUntil));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        victim = null;
    }

    public static synchronized void reset() {
        BrolyZSparking215.releaseVictim(System.currentTimeMillis());
        owner = null;
        posing = false;
        buffActive = false;
        burstDone = false;
        poseAt = 0L;
        buffAt = 0L;
        cooldownUntil = 0L;
        accountedHeal = 0L;
        maximumHp = 0L;
        nextLightAttempt = 6;
        guaranteedAt = 10;
    }

    public static synchronized boolean posingFor(c_0 c_02) {
        return c_02 != null && owner == c_02 && posing;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return c_02 != null && owner == c_02 && buffActive;
    }

    public static synchronized boolean damageBoostActive() {
        return owner != null && buffActive && ba.pU == 215 && DH23Access.alive(owner) && DH23Access.hp(owner) > 0L;
    }

    private static void begin(c_0 c_02, c_0 c_03, int n2, long l2) {
        int n3;
        owner = c_02;
        posing = true;
        buffActive = false;
        burstDone = false;
        poseAt = l2;
        accountedHeal = 0L;
        maximumHp = Math.max(1L, DH23Access.maxHp(c_02));
        boolean bl2 = DH23Access.hp(c_02) * 10L <= maximumHp * 3L;
        buffDuration = bl2 ? 21000L : 14000L;
        healPercent = bl2 ? 5 : 3;
        int n4 = n3 = c_03 == null ? DH23Access.x(c_02) : DH23Access.x(c_03);
        face = n3 != DH23Access.x(c_02) ? (n3 > DH23Access.x(c_02) ? 1 : -1) : n2;
    }

    static long scheduledHeal(long l2, int n2, long l3, long l4) {
        if (l2 <= 0L || l4 <= 0L || n2 <= 0) {
            return 0L;
        }
        long l5 = Math.max(0L, Math.min(l4, l3));
        if (l5 < l4) {
            l5 = l5 / 300L * 300L;
        }
        long l6 = l2 / 100L * (long)n2 + l2 % 100L * (long)n2 / 100L;
        return l6 / l4 * l5 + l6 % l4 * l5 / l4;
    }

    private static void heal(long l2) {
        long l3;
        if (!buffActive) {
            return;
        }
        long l4 = Math.max(0L, l2 - buffAt);
        long l5 = BrolyZSparking215.scheduledHeal(maximumHp, healPercent, l4, buffDuration);
        long l6 = Math.max(0L, l5 - accountedHeal);
        accountedHeal = l5;
        if (l6 > 0L && DH23Access.alive(owner) && (l3 = DH23Access.hp(owner)) > 0L) {
            long l7 = Math.max(0L, DH23Access.maxHp(owner));
            DH23Access.setHp(owner, Math.min(l7, l3 + l6));
        }
        if (l4 >= buffDuration) {
            buffActive = false;
            cooldownUntil = l2 + 50000L;
        }
    }

    private static int clampX(int n2) {
        return Math.max(34, Math.min(Math.max(34, ba.pM - 34), n2));
    }

    private static void burst(c_0 c_02, long l2) {
        burstDone = true;
        if (c_02 == null || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        int n2 = DH23Access.x(c_02) - DH23Access.x(owner);
        int n3 = DH23Access.ypos(c_02) - DH23Access.ypos(owner);
        if (Math.abs(n2) > 53 || Math.abs(n3) > 60) {
            return;
        }
        victim = c_02;
        try {
            Field field = BrolyZSparking215.stunField();
            oldStunUntil = field == null ? 0L : field.getLong(victim);
        }
        catch (Throwable throwable) {
            oldStunUntil = 0L;
        }
        launchFromX = DH23Access.x(c_02);
        launchFromY = DH23Access.ypos(c_02);
        int n4 = n2 != 0 ? (n2 > 0 ? 1 : -1) : face;
        launchToX = BrolyZSparking215.clampX(launchFromX + n4 * 50);
        launchToY = BrolyZChase215.groundAt(launchToX, DH23Access.ypos(owner));
        if (launchToY < 30 || launchToY > ba.pN - 20) {
            launchToY = DH23Access.ypos(owner);
        }
        launchAt = l2;
        BrolyZSparking215.stunVictim(l2);
    }

    private static void updateLaunch(long l2) {
        if (victim == null) {
            return;
        }
        if (!DH23Access.alive(victim) || DH23Access.hp(victim) <= 0L) {
            BrolyZSparking215.releaseVictim(l2);
            return;
        }
        double d2 = Math.min(1.0, Math.max(0.0, (double)(l2 - launchAt) / 520.0));
        double d3 = 4.0 * d2 * (1.0 - d2);
        int n2 = launchFromX + (int)Math.round((double)(launchToX - launchFromX) * d2);
        int n3 = launchFromY + (int)Math.round((double)(launchToY - launchFromY) * d2 - 32.0 * d3);
        BrolyZSparking215.stunVictim(l2);
        BrolyZSparking215.positionVictim(victim, n2, n3);
        if (d2 >= 1.0) {
            BrolyZSparking215.positionVictim(victim, launchToX, launchToY);
            BrolyZSparking215.releaseVictim(l2);
        }
    }

    public static synchronized boolean tickActive(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || owner == null) {
            return false;
        }
        if (c_02 != owner || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) {
            BrolyZSparking215.reset();
            return false;
        }
        BrolyZSparking215.updateLaunch(l2);
        if (!posing) {
            BrolyZSparking215.heal(l2);
            return false;
        }
        long l3 = Math.max(0L, l2 - poseAt);
        if (!burstDone && l3 * 17L / 1000L >= 3L) {
            BrolyZSparking215.burst(c_03, l2);
        }
        if (l3 * 17L / 1000L >= 8L) {
            posing = false;
            buffActive = true;
            buffAt = l2;
        }
        return true;
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, int n2, int n3, long l2) {
        if (c_02 == null || c_03 == null || ba.pU != 215 || posing || buffActive || l2 < cooldownUntil || n3 < nextLightAttempt) {
            return false;
        }
        nextLightAttempt = n3 + 1;
        if (n3 < guaranteedAt && random.nextInt(3) != 0) {
            return false;
        }
        BrolyZSparking215.begin(c_02, c_03, n2, l2);
        nextLightAttempt = n3 + 6;
        guaranteedAt = n3 + 10;
        return true;
    }

    static int minimumLightsForTest() {
        return 6;
    }

    static int guaranteedLightsForTest() {
        return 10;
    }

    static boolean guaranteedAtForTest(int n2, int n3) {
        return n2 >= n3;
    }

    private static Image image(boolean bl2, int n2) {
        Image[] imageArray;
        Image[] imageArray2 = imageArray = bl2 ? poseImages : auraImages;
        if (imageArray[n2] != null) {
            return imageArray[n2];
        }
        try {
            String string = n2 < 10 ? "00" + n2 : "0" + n2;
            imageArray[n2] = Image.createImage((String)("/brolyz215/sparking/" + (bl2 ? "pose" : "aura") + "/frame_" + string + ".png"));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return imageArray[n2];
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, c_0 c_02) {
        if (image == null) {
            return;
        }
        int n4 = DH23Access.x(c_02);
        int n5 = DH23Access.ypos(c_02);
        try {
            if (face < 0) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n4 - image.getWidth() + n2, n5 - n3, 20);
            } else {
                q_02.a(image, n4 - n2, n5 - n3, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void renderAura(q_0 q_02, c_0 c_02) {
        if (q_02 == null || c_02 == null || c_02 != owner || !posing && !buffActive) {
            return;
        }
        long l2 = posing ? Math.max(0L, System.currentTimeMillis() - poseAt) : Math.max(0L, System.currentTimeMillis() - buffAt);
        int n2 = (int)(l2 * 7L / 1000L % 4L);
        BrolyZSparking215.draw(q_02, BrolyZSparking215.image(false, n2), AURA_OX[n2], AURA_OY[n2], c_02);
    }

    public static synchronized boolean renderPose(q_0 q_02, c_0 c_02) {
        if (q_02 == null || !BrolyZSparking215.posingFor(c_02)) {
            return false;
        }
        long l2 = Math.max(0L, System.currentTimeMillis() - poseAt);
        int n2 = (int)Math.min(7L, l2 * 17L / 1000L);
        BrolyZSparking215.draw(q_02, BrolyZSparking215.image(true, n2), POSE_OX[n2], POSE_OY[n2], c_02);
        return true;
    }

    static int normalDurationForTest() {
        return 14000;
    }

    static int criticalDurationForTest() {
        return 21000;
    }

    static int cooldownForTest() {
        return 50000;
    }

    static {
        face = 1;
        nextLightAttempt = 6;
        guaranteedAt = 10;
    }
}

