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
import patch.BrolyFlight214;
import patch.BrolyGiganticFury363;
import patch.BrolyHeavy214;
import patch.BrolyHeavyVictim214;
import patch.BrolyKiCharge214;
import patch.BrolyKnockback214;
import patch.BrolyLight214;
import patch.BrolyMedium214;
import patch.BrolyMeteorShower381;
import patch.BrolyRagingQuake386;
import patch.BrolySpecial214;
import patch.BrolyUltimate389;
import patch.DH23Access;

public final class BrolySparking214 {
    private static final int MAP = 214;
    private static final int LIGHTS_REQUIRED = 12;
    private static final long COOLDOWN_MS = 30000L;
    private static final long SPARKING_MS = 14000L;
    private static final long BURST_MS = 400L;
    private static final int FPS = 15;
    private static final int KNOCKBACK_PX = 100;
    private static final int[] BURST_X = new int[]{18, 17, 53, 59, 76, 80};
    private static final int[] BURST_Y = new int[]{68, 55, 85, 94, 114, 99};
    private static final Image[] BURST = new Image[6];
    private static final int[] AURA_X = new int[]{16, 16, 17, 16};
    private static final int[] AURA_Y = new int[]{47, 49, 48, 44};
    private static final Image[] AURA = new Image[4];
    private static c_0 owner;
    private static boolean bursting;
    private static long burstStartedAt;
    private static long auraUntil;
    private static long cooldownUntil;
    private static int lightsAtLastUse;
    private static int face;
    private static boolean burstChecked;
    private static int damageRemainder;

    private BrolySparking214() {
    }

    public static synchronized void reset() {
        owner = null;
        bursting = false;
        burstStartedAt = 0L;
        auraUntil = 0L;
        cooldownUntil = 0L;
        lightsAtLastUse = 0;
        face = 1;
        burstChecked = false;
        damageRemainder = 0;
    }

    public static void resetMux() {
        BrolyUltimate389.reset();
        BrolyRagingQuake386.reset();
        BrolyMeteorShower381.reset();
        BrolyGiganticFury363.resetWithChargeMux();
        BrolySparking214.reset();
        BrolySpecial214.reset();
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    public static synchronized boolean burstActiveFor(c_0 c_02) {
        return c_02 != null && c_02 == owner && bursting;
    }

    private static boolean buffActive(long l2) {
        return ba.pU == 214 && BrolySparking214.alive(owner) && auraUntil > l2;
    }

    public static synchronized boolean buffActiveForTest(long l2) {
        return BrolySparking214.buffActive(l2);
    }

    private static boolean hasHitbox(c_0 c_02, c_0 c_03) {
        if (!BrolySparking214.alive(c_03)) {
            return false;
        }
        int n2 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        return Math.abs(n2) <= 60 && n3 >= -90 && n3 <= 25;
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2, int n2, int n3) {
        owner = c_02;
        bursting = true;
        burstStartedAt = l2;
        auraUntil = l2 + 14000L;
        cooldownUntil = l2 + 30000L;
        lightsAtLastUse = n3;
        burstChecked = false;
        damageRemainder = 0;
        int n4 = DH23Access.x(c_03) - DH23Access.x(c_02);
        face = n4 == 0 ? (n2 < 0 ? -1 : 1) : (n4 < 0 ? -1 : 1);
    }

    private static void update(c_0 c_02, c_0 c_03, long l2) {
        if (!bursting) {
            return;
        }
        long l3 = Math.max(0L, l2 - burstStartedAt);
        if (!burstChecked && l3 >= 200L) {
            burstChecked = true;
            if (BrolySparking214.hasHitbox(c_02, c_03)) {
                int n2 = DH23Access.x(c_03) - DH23Access.x(c_02);
                int n3 = n2 == 0 ? face : (n2 < 0 ? -1 : 1);
                BrolyKnockback214.start(c_03, n3, 100, false, l2);
            }
        }
        if (l3 >= 400L) {
            bursting = false;
        }
    }

    private static boolean available(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (ba.pU != 214 || !BrolySparking214.alive(c_02) || !BrolySparking214.alive(c_03) || l2 < cooldownUntil || BrolySparking214.buffActive(l2) || n2 - lightsAtLastUse < 12 || BrolySpecial214.activeFor(c_02) || BrolyKiCharge214.activeFor(c_02) || BrolyFlight214.activeFor(c_02) || BrolyLight214.activeFor(c_02) || BrolyMedium214.activeFor(c_02) || BrolyHeavy214.activeFor(c_02) || BrolyHeavyVictim214.busy()) {
            return false;
        }
        return Math.abs(DH23Access.x(c_03) - DH23Access.x(c_02)) <= 55 && Math.abs(DH23Access.ypos(c_03) - DH23Access.ypos(c_02)) <= 35;
    }

    public static synchronized boolean flightMux(c_0 c_02, c_0 c_03, long l2, long l3, int n2) {
        if (BrolyUltimate389.flightMux(c_02, c_03, l2, l3, n2)) {
            return true;
        }
        if (BrolyRagingQuake386.flightMux(c_02, c_03, l2, l3, n2)) {
            return true;
        }
        if (BrolyMeteorShower381.flightMux(c_02, c_03, l2, l3, n2)) {
            return true;
        }
        if (BrolyGiganticFury363.flightWithChargeMux(c_02, c_03, l2, l3, n2)) {
            return true;
        }
        if (owner != null && (owner != c_02 || ba.pU != 214)) {
            BrolySparking214.reset();
        }
        if (BrolySparking214.burstActiveFor(c_02)) {
            if (!BrolySparking214.alive(c_02)) {
                BrolySparking214.reset();
                return false;
            }
            BrolySparking214.update(c_02, c_03, l2);
            return true;
        }
        int n3 = BrolyLight214.completedCountForTest();
        if (BrolySparking214.available(c_02, c_03, l2, n3)) {
            BrolySparking214.begin(c_02, c_03, l2, n2, n3);
            return true;
        }
        return BrolySpecial214.flightMux(c_02, c_03, l2, l3, n2);
    }

    private static Image load(Image[] imageArray, int n2, String string) {
        if (imageArray[n2] == null) {
            try {
                imageArray[n2] = Image.createImage((String)("/broly214/sparking/" + string + "/frame_00" + n2 + ".png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return imageArray[n2];
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, int n4, int n5, boolean bl2) {
        if (image == null) {
            return;
        }
        try {
            if (bl2) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n2 - (image.getWidth() - n4), n3 - n5, 20);
            } else {
                q_02.a(image, n2 - n4, n3 - n5, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean renderFlightMux(q_0 q_02, c_0 c_02, int n2) {
        int n3;
        Image image;
        if (BrolyUltimate389.render(q_02, c_02)) {
            return true;
        }
        if (BrolyRagingQuake386.render(q_02, c_02)) {
            return true;
        }
        if (BrolyMeteorShower381.render(q_02, c_02)) {
            return true;
        }
        if (BrolyGiganticFury363.renderWithChargeMux(q_02, c_02)) {
            return true;
        }
        if (q_02 != null && BrolySparking214.burstActiveFor(c_02) && (image = BrolySparking214.load(BURST, n3 = Math.min(5, (int)(Math.max(0L, System.currentTimeMillis() - burstStartedAt) * 15L / 1000L)), "burst")) != null) {
            BrolySparking214.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), BURST_X[n3], BURST_Y[n3], face < 0);
            return true;
        }
        return BrolySpecial214.renderFlightMux(q_02, c_02, n2);
    }

    public static synchronized void renderProjectilesMux(q_0 q_02, c_0 c_02) {
        BrolyRagingQuake386.renderEffects(q_02, c_02);
        BrolyMeteorShower381.renderProjectiles(q_02, c_02);
        BrolyGiganticFury363.renderEffectsWithChargeMux(q_02, c_02);
        BrolySpecial214.renderProjectiles(q_02, c_02);
    }

    public static synchronized void renderAura(q_0 q_02, c_0 c_02) {
        long l2 = System.currentTimeMillis();
        if (q_02 == null || c_02 == null || owner != c_02 || !BrolySparking214.buffActive(l2) || l2 < burstStartedAt + 400L) {
            return;
        }
        int n2 = (int)((l2 - (burstStartedAt + 400L)) * 7L / 1000L % 4L);
        Image image = BrolySparking214.load(AURA, n2, "aura");
        if (image != null) {
            BrolySparking214.draw(q_02, image, DH23Access.x(c_02), DH23Access.ypos(c_02), AURA_X[n2], AURA_Y[n2], false);
        }
    }

    public static synchronized void damage(c_0 c_02, long l2) {
        if (l2 <= 0L) {
            return;
        }
        long l3 = l2;
        if (BrolySparking214.buffActive(System.currentTimeMillis())) {
            long l4 = l2 * 20L + (long)damageRemainder;
            l3 += l4 / 100L;
            damageRemainder = (int)(l4 % 100L);
        }
        DH23Access.damage(c_02, l3);
    }

    public static synchronized long cooldownUntilForTest() {
        return cooldownUntil;
    }

    public static synchronized long auraUntilForTest() {
        return auraUntil;
    }

    public static synchronized int lightsAtLastUseForTest() {
        return lightsAtLastUse;
    }

    static {
        face = 1;
    }
}

