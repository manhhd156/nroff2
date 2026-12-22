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
import patch.BrolyFlight214;
import patch.BrolyFuryDust380;
import patch.BrolyFuryLanding365;
import patch.BrolyHeavy214;
import patch.BrolyHeavyFx214;
import patch.BrolyHeavyVictim214;
import patch.BrolyIntro214;
import patch.BrolyKiCharge214;
import patch.BrolyKnockback214;
import patch.BrolyLight214;
import patch.BrolyMedium214;
import patch.BrolyMediumFx214;
import patch.BrolySparking214;
import patch.BrolySpecial214;
import patch.BrolyWorldBoss214;
import patch.DH23Access;

public final class BrolyChase214 {
    private static final int MAP = 214;
    private static final int IDLE = 0;
    private static final int DASH_START = 1;
    private static final int DASH = 2;
    private static final int STOP_DISTANCE = 24;
    private static final int RESTART_DISTANCE = 34;
    private static final long DASH_START_MS = 234L;
    private static final int DASH_SPEED = 310;
    private static final int[][] ORIGIN_X = new int[][]{{27, 32, 37, 35}, {49, 49}};
    private static final int[][] ORIGIN_Y = new int[][]{{55, 55, 56, 46}, {57, 60}};
    private static final String[] ANIMATIONS = new String[]{"Dash_Start", "Dash"};
    private static c_0 tracked;
    private static int state;
    private static int facing;
    private static long stateSince;
    private static long lastTick;
    private static String cachedPath;
    private static Image cachedFrame;
    private static Field groundXField;

    private BrolyChase214() {
    }

    public static synchronized void reset() {
        BrolySparking214.resetMux();
        BrolyFuryLanding365.reset();
        BrolyFuryDust380.reset();
        BrolyKiCharge214.reset();
        BrolyFlight214.reset();
        BrolyLight214.reset();
        BrolyMedium214.reset();
        BrolyKnockback214.reset();
        BrolyMediumFx214.reset();
        BrolyHeavy214.reset();
        BrolyHeavyVictim214.reset();
        BrolyHeavyFx214.reset();
        tracked = null;
        state = 0;
        facing = -1;
        stateSince = 0L;
        lastTick = 0L;
    }

    private static void enter(int n2, long l2) {
        if (state != n2) {
            state = n2;
            stateSince = l2;
        }
    }

    private static void syncNativeGroundX(c_0 c_02, int n2) {
        try {
            if (groundXField == null) {
                for (Field field : c_0.class.getDeclaredFields()) {
                    if (!"g".equals(field.getName()) || field.getType() != Integer.TYPE) continue;
                    field.setAccessible(true);
                    groundXField = field;
                    break;
                }
            }
            if (groundXField != null) {
                groundXField.setInt(c_02, n2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void tick(c_0 c_02) {
        c_0 c_03;
        BrolySpecial214.projectileTick(c_02);
        if (!(ba.pU == 214 && c_02 != null && BrolyWorldBoss214.isBossActor(c_02) && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L && BrolyIntro214.isFinished())) {
            BrolyChase214.reset();
            return;
        }
        long l2 = System.currentTimeMillis();
        BrolyKnockback214.tick(l2);
        BrolyHeavyVictim214.tick(l2);
        BrolyFuryLanding365.tick(l2);
        BrolyMedium214.observeLightCount(BrolyLight214.completedCountForTest());
        BrolyHeavy214.observeLightCount(BrolyLight214.completedCountForTest());
        if (tracked != c_02) {
            tracked = c_02;
            state = 0;
            stateSince = l2;
            lastTick = l2;
        }
        long l3 = l2 - lastTick;
        lastTick = l2;
        if (l3 < 0L) {
            l3 = 0L;
        }
        if (l3 > 100L) {
            l3 = 100L;
        }
        if ((c_03 = DH23Access.player()) == c_02 || c_03 != null && (!DH23Access.alive(c_03) || DH23Access.hp(c_03) <= 0L)) {
            c_03 = null;
        }
        if (c_03 == null) {
            BrolyHeavy214.tick(c_02, null, l2, facing);
            BrolyMedium214.tick(c_02, null, l2, facing);
            BrolyLight214.tick(c_02, null, l2, facing);
            BrolySparking214.flightMux(c_02, null, l2, l3, facing);
            BrolyChase214.enter(0, l2);
            return;
        }
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.x(c_03) - n2;
        int n4 = Math.abs(n3);
        if (n3 != 0) {
            int n5 = facing = n3 < 0 ? -1 : 1;
        }
        if (BrolyLight214.activeFor(c_02) && BrolyLight214.tick(c_02, c_03, l2, facing)) {
            BrolyChase214.enter(0, l2);
            return;
        }
        if (BrolyHeavy214.activeFor(c_02) && BrolyHeavy214.tick(c_02, c_03, l2, facing)) {
            BrolyChase214.enter(0, l2);
            return;
        }
        if (BrolyMedium214.activeFor(c_02) && BrolyMedium214.tick(c_02, c_03, l2, facing)) {
            BrolyChase214.enter(0, l2);
            return;
        }
        if (BrolySparking214.flightMux(c_02, c_03, l2, l3, facing)) {
            BrolyChase214.enter(0, l2);
            return;
        }
        if (BrolyHeavyVictim214.busy()) {
            BrolyChase214.enter(0, l2);
            return;
        }
        BrolyMedium214.observeLightCount(BrolyLight214.completedCountForTest());
        BrolyHeavy214.observeLightCount(BrolyLight214.completedCountForTest());
        if (BrolyHeavy214.tick(c_02, c_03, l2, facing)) {
            BrolyChase214.enter(0, l2);
            return;
        }
        if (BrolyMedium214.tick(c_02, c_03, l2, facing)) {
            BrolyChase214.enter(0, l2);
            return;
        }
        if (BrolyLight214.tick(c_02, c_03, l2, facing)) {
            BrolyChase214.enter(0, l2);
            return;
        }
        if (n4 <= 24) {
            BrolyChase214.enter(0, l2);
        } else if (state == 0 && n4 >= 34) {
            BrolyChase214.enter(1, l2);
        } else if (state == 1 && l2 - stateSince >= 234L) {
            BrolyChase214.enter(2, l2);
        }
        if (state != 0 && n4 > 24 && l3 > 0L) {
            int n6 = (int)Math.max(1L, 310L * l3 / 1000L);
            if ((n6 = Math.min(n6, n4 - 24)) > 0) {
                int n7 = n2 + facing * n6;
                DH23Access.setX(c_02, n7);
                BrolyChase214.syncNativeGroundX(c_02, n7);
            }
        }
    }

    private static String framePath(int n2, int n3) {
        String string = n3 < 10 ? "00" + n3 : "0" + n3;
        return "/broly214/player/" + ANIMATIONS[n2] + "/frame_" + string + ".png";
    }

    private static Image image(String string) {
        if (!string.equals(cachedPath)) {
            cachedPath = string;
            try {
                cachedFrame = Image.createImage((String)string);
            }
            catch (Throwable throwable) {
                cachedFrame = null;
            }
        }
        return cachedFrame;
    }

    public static synchronized int direction(c_0 c_02) {
        return c_02 != null && c_02 == tracked ? facing : 1;
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        int n2;
        BrolySparking214.renderProjectilesMux(q_02, c_02);
        BrolyFuryLanding365.renderEffects(q_02);
        BrolyFuryDust380.render(q_02);
        if (q_02 == null || c_02 == null || c_02 != tracked) {
            return false;
        }
        if (BrolyHeavy214.render(q_02, c_02)) {
            return true;
        }
        if (BrolyMedium214.render(q_02, c_02)) {
            return true;
        }
        if (BrolyLight214.render(q_02, c_02)) {
            return true;
        }
        if (BrolySparking214.renderFlightMux(q_02, c_02, facing)) {
            return true;
        }
        if (state == 0) {
            return false;
        }
        long l2 = Math.max(0L, System.currentTimeMillis() - stateSince);
        int n3 = state == 1 ? 0 : 1;
        Image image = BrolyChase214.image(BrolyChase214.framePath(n3, n2 = n3 == 0 ? (int)Math.min(3L, l2 * 18L / 1000L) : (int)(l2 * 15L / 1000L % 2L)));
        if (image == null) {
            return false;
        }
        int n4 = image.getWidth();
        int n5 = image.getHeight();
        int n6 = ORIGIN_X[n3][n2];
        int n7 = ORIGIN_Y[n3][n2];
        int n8 = DH23Access.x(c_02);
        int n9 = DH23Access.ypos(c_02);
        try {
            if (facing < 0) {
                q_02.a(image, 0, 0, n4, n5, 2, n8 - (n4 - n6), n9 - n7, 20);
            } else {
                q_02.a(image, n8 - n6, n9 - n7, 20);
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static {
        facing = -1;
    }
}

