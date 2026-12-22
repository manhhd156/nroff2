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
import javax.microedition.lcdui.Image;
import patch.BrolyZAerialBaixo215;
import patch.BrolyZAerialHeavy215;
import patch.BrolyZAerialSpecial215;
import patch.BrolyZChase215;
import patch.BrolyZEraserBlow215;
import patch.BrolyZEraserCannonBridge215;
import patch.BrolyZGiganticClaw215;
import patch.BrolyZGiganticStrike215;
import patch.BrolyZHeavy215;
import patch.BrolyZIntro215;
import patch.BrolyZKiCharge215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZLariatExpress215;
import patch.BrolyZLight215;
import patch.BrolyZMedium215;
import patch.BrolyZSparking215;
import patch.BrolyZSpecial215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;

public final class BrolyZShellPowered215 {
    private static final int MAP = 215;
    private static final int REQUIRED_LIGHTS = 10;
    private static final long COOLDOWN_MS = 30000L;
    private static final int KI_COST = 200;
    private static final long SHIELD_MS = 10000L;
    private static final int CENTER_BELOW_HEAD = 40;
    private static final int[] CAST_HOLDS = new int[]{1, 1, 2, 1, 1, 1, 1};
    private static final int[] CAST_OX = new int[]{28, 24, 21, 28, 28, 28, 28};
    private static final int[] CAST_OY = new int[]{77, 76, 77, 70, 70, 70, 70};
    private static final int[] RING_OX = new int[]{52, 53, 55, 57, 64, 64, 68, 74, 69, 72, 64, 69, 71, 45};
    private static final int[] RING_OY = new int[]{14, 17, 28, 28, 27, 25, 28, 31, 33, 34, 34, 35, 36, 38};
    private static final int[] START_OX = new int[]{52, 51, 51, 52, 51, 50, 52, 51, 49, 51, 51, 51, 51};
    private static final int[] START_OY = new int[]{52, 55, 56, 52, 58, 51, 52, 56, 49, 51, 51, 51, 51};
    private static final int[] FLASH_OX = new int[]{54, 56, 57, 58, 59, 61, 53, 63, 61, 63, 64, 65};
    private static final int[] FLASH_OY = new int[]{53, 55, 56, 57, 58, 60, 52, 56, 61, 63, 64, 65};
    private static final int[] LOOP_O = new int[]{51, 51, 51, 51, 51, 51};
    private static final int[] FINISH_O = new int[]{54, 56, 57, 59};
    private static final String[] FOLDERS = new String[]{"Cast", "GroundRing", "ShieldStart", "GreenFlash", "ShieldLoop", "ShieldFinish"};
    private static final Image[][] IMAGES = new Image[][]{new Image[7], new Image[14], new Image[13], new Image[12], new Image[6], new Image[4]};
    private static c_0 owner;
    private static long castAt;
    private static long shieldAt;
    private static long shieldUntil;
    private static long finishAt;
    private static long readyAt;
    private static int consumedLights;

    private BrolyZShellPowered215() {
    }

    public static int requiredLightsForTest() {
        return 10;
    }

    public static long cooldownForTest() {
        return 30000L;
    }

    public static int kiCostForTest() {
        return 200;
    }

    public static int durationForTest() {
        return 10000;
    }

    public static int castFramesForTest() {
        return CAST_HOLDS.length;
    }

    private static int elapsedFrame(long l2, int n2, int n3) {
        if (l2 < 0L) {
            return 0;
        }
        long l3 = l2 * (long)n2 / 1000L;
        return (int)Math.min((long)n3 - 1L, l3);
    }

    private static int castFrame(long l2) {
        long l3 = l2 <= 0L ? 0L : l2 * 17L / 1000L;
        for (int i = 0; i < CAST_HOLDS.length; ++i) {
            if (l3 < (long)CAST_HOLDS[i]) {
                return i;
            }
            l3 -= (long)CAST_HOLDS[i];
        }
        return CAST_HOLDS.length - 1;
    }

    private static long castLength() {
        return 470L;
    }

    private static long shellAppearsAt() {
        return 235L;
    }

    private static long finishLength() {
        return 235L;
    }

    private static boolean valid(c_0 c_02) {
        return c_02 != null && ba.pU == 215 && BrolyZWorldBoss215.isBossActor(c_02) && BrolyZIntro215.isFinished() && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    private static boolean competingMove(c_0 c_02) {
        return BrolyZLight215.activeFor(c_02) || BrolyZMedium215.activeFor(c_02) || BrolyZHeavy215.activeFor(c_02) || BrolyZAerialHeavy215.activeFor(c_02) || BrolyZAerialBaixo215.activeFor(c_02) || BrolyZSpecial215.activeFor(c_02) || BrolyZAerialSpecial215.activeFor(c_02) || BrolyZEraserBlow215.activeFor(c_02) || BrolyZEraserCannonBridge215.activeFor(c_02) || BrolyZGiganticClaw215.activeFor(c_02) || BrolyZGiganticStrike215.activeFor(c_02) || BrolyZLariatExpress215.activeFor(c_02) || BrolyZSparking215.posingFor(c_02) || BrolyZKiCharge215.activeFor(c_02);
    }

    public static synchronized void reset() {
        owner = null;
        readyAt = 0L;
        finishAt = 0L;
        shieldUntil = 0L;
        shieldAt = 0L;
        castAt = 0L;
        consumedLights = 0;
    }

    public static synchronized boolean blocksDamage(c_0 c_02) {
        return c_02 != null && c_02 == owner && BrolyZShellPowered215.valid(c_02) && shieldAt > 0L && System.currentTimeMillis() < shieldUntil;
    }

    public static synchronized boolean tick(c_0 c_02) {
        if (!BrolyZShellPowered215.valid(c_02)) {
            if (owner != null) {
                BrolyZShellPowered215.reset();
            }
            return false;
        }
        long l2 = System.currentTimeMillis();
        if (owner != null && owner != c_02) {
            BrolyZShellPowered215.reset();
        }
        if (castAt > 0L) {
            long l3 = l2 - castAt;
            if (shieldAt == 0L && l3 >= BrolyZShellPowered215.shellAppearsAt()) {
                shieldAt = l2;
                shieldUntil = l2 + 10000L;
            }
            if (l3 < BrolyZShellPowered215.castLength()) {
                return true;
            }
            castAt = 0L;
        }
        if (shieldAt > 0L && l2 >= shieldUntil) {
            shieldAt = 0L;
            finishAt = l2;
        }
        if (finishAt > 0L && l2 >= finishAt + BrolyZShellPowered215.finishLength()) {
            finishAt = 0L;
        }
        if (shieldAt > 0L || finishAt > 0L || l2 < readyAt) {
            return false;
        }
        c_0 c_03 = DH23Access.player();
        if (c_03 == null || c_03 == c_02 || !DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L) {
            return false;
        }
        int n2 = BrolyZLight215.completedGroundLightsForMedium() + BrolyZLight215.completedAirLightsForMedium();
        if (n2 < consumedLights) {
            consumedLights = n2;
        }
        if (n2 - consumedLights < 10 || BrolyZShellPowered215.competingMove(c_02)) {
            return false;
        }
        if (!BrolyZKiEnergy215.spend(200)) {
            return false;
        }
        owner = c_02;
        consumedLights = n2;
        readyAt = l2 + 30000L;
        castAt = l2;
        return true;
    }

    private static Image image(int n2, int n3) {
        Image[] imageArray = IMAGES[n2];
        if (n3 < 0 || n3 >= imageArray.length) {
            return null;
        }
        if (imageArray[n3] == null) {
            String string = "frame_" + (n3 < 10 ? "00" : (n3 < 100 ? "0" : "")) + n3;
            try {
                imageArray[n3] = Image.createImage((String)("/brolyz215/shellpowered/" + FOLDERS[n2] + "/" + string + ".png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return imageArray[n3];
    }

    private static void draw(q_0 q_02, int n2, int n3, int[] nArray, int[] nArray2, int n4, int n5, int n6) {
        if (q_02 == null || n3 < 0 || n3 >= nArray.length) {
            return;
        }
        Image image = BrolyZShellPowered215.image(n2, n3);
        if (image == null) {
            return;
        }
        try {
            if (n6 >= 0) {
                q_02.a(image, n4 - nArray[n3], n5 - nArray2[n3], 20);
            } else {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n4 - image.getWidth() + nArray[n3], n5 - nArray2[n3], 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void drawBack(q_0 q_02, c_0 c_02, long l2) {
        if (owner != c_02 || shieldAt == 0L) {
            return;
        }
        long l3 = l2 - shieldAt;
        if (l3 < 0L || l3 >= 705L) {
            return;
        }
        int n2 = BrolyZShellPowered215.elapsedFrame(l3, 17, 12);
        BrolyZShellPowered215.draw(q_02, 3, n2, FLASH_OX, FLASH_OY, BrolyZChase215.x(c_02), BrolyZChase215.y(c_02) - 40, BrolyZChase215.direction(c_02));
    }

    private static void drawFront(q_0 q_02, c_0 c_02, long l2) {
        long l3;
        if (owner != c_02 || q_02 == null) {
            return;
        }
        int n2 = BrolyZChase215.x(c_02);
        int n3 = BrolyZChase215.y(c_02) - 40;
        int n4 = BrolyZChase215.direction(c_02);
        if (shieldAt > 0L) {
            long l4 = l2 - shieldAt;
            if (l4 >= 0L) {
                if (l4 < 764L) {
                    BrolyZShellPowered215.draw(q_02, 2, BrolyZShellPowered215.elapsedFrame(l4, 17, 13), START_OX, START_OY, n2, n3, n4);
                } else {
                    int n5 = (int)((l4 - 764L) * 12L / 1000L % 6L);
                    BrolyZShellPowered215.draw(q_02, 4, n5, LOOP_O, LOOP_O, n2, n3, n4);
                }
                if (l4 < 823L) {
                    BrolyZShellPowered215.draw(q_02, 1, BrolyZShellPowered215.elapsedFrame(l4, 17, 14), RING_OX, RING_OY, n2, n3, n4);
                }
            }
        } else if (finishAt > 0L && (l3 = l2 - finishAt) >= 0L && l3 < BrolyZShellPowered215.finishLength()) {
            BrolyZShellPowered215.draw(q_02, 5, BrolyZShellPowered215.elapsedFrame(l3, 17, 4), FINISH_O, FINISH_O, n2, n3, n4);
        }
    }

    public static synchronized boolean renderCast(q_0 q_02, c_0 c_02) {
        if (q_02 == null || c_02 == null || owner != c_02 || castAt == 0L || !BrolyZShellPowered215.valid(c_02)) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        if (l2 - castAt >= BrolyZShellPowered215.castLength()) {
            return false;
        }
        BrolyZShellPowered215.drawBack(q_02, c_02, l2);
        int n2 = BrolyZShellPowered215.castFrame(l2 - castAt);
        BrolyZShellPowered215.draw(q_02, 0, n2, CAST_OX, CAST_OY, BrolyZChase215.x(c_02), BrolyZChase215.y(c_02), BrolyZChase215.direction(c_02));
        BrolyZShellPowered215.drawFront(q_02, c_02, l2);
        return true;
    }

    public static synchronized void renderBack(q_0 q_02, c_0 c_02) {
        if (q_02 != null && BrolyZShellPowered215.valid(c_02)) {
            BrolyZShellPowered215.drawBack(q_02, c_02, System.currentTimeMillis());
        }
    }

    public static synchronized void renderFront(q_0 q_02, c_0 c_02) {
        if (q_02 != null && BrolyZShellPowered215.valid(c_02)) {
            BrolyZShellPowered215.drawFront(q_02, c_02, System.currentTimeMillis());
        }
    }
}

