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
import patch.BrolyLightReaction392;
import patch.BrolyZChase215;
import patch.BrolyZIntro215;
import patch.BrolyZKiCharge215;
import patch.BrolyZLight215;
import patch.BrolyZShellPowered215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;

public final class BrolyZReaction215 {
    private static final int MAP = 215;
    private static final long MIN_MS = 180L;
    private static final long AFTER_HIT_MS = 180L;
    private static final long MAX_MS = 1800L;
    private static final String[] NAMES = new String[]{"Dano_Chao1", "Dano_Chao2", "Dano_Aereo1", "Dano_Aereo2", "Dano_Aereo3", "Dano_Aereo4", "Defesa_Chao", "Defesa_Agachado", "Defesa_Ar"};
    private static final int[] PIVOT_X = new int[]{30, 27, 26, 23, 30, 24, 23, 25, 26};
    private static final int[] PIVOT_Y = new int[]{60, 71, 67, 65, 67, 66, 71, 55, 66};
    private static final Image[] FRAMES = new Image[NAMES.length];
    private static final Random RNG = new Random();
    private static c_0 owner;
    private static boolean active;
    private static int pose;
    private static int face;
    private static long startedAt;
    private static long lastHitAt;
    private static long pausedSince;
    private static Field lightStarted;
    private static Field lightRestUntil;
    private static Field chaseStateAt;
    private static Field chaseLastAt;
    private static boolean fieldsReady;

    private BrolyZReaction215() {
    }

    private static boolean valid(c_0 c_02) {
        return c_02 != null && ba.pU == 215 && BrolyZWorldBoss215.isBossActor(c_02) && DH23Access.alive(c_02) && BrolyZIntro215.isFinished();
    }

    private static int eligibleMove(c_0 c_02) {
        if (!BrolyZReaction215.valid(c_02) || !BrolyZLight215.activeFor(c_02)) {
            return -1;
        }
        if (BrolyZLight215.holdingForTest()) {
            return -1;
        }
        if (BrolyZKiCharge215.activeFor(c_02)) {
            return -1;
        }
        if (BrolyZShellPowered215.blocksDamage(c_02)) {
            return -1;
        }
        int n2 = BrolyZLight215.activeMoveForTest();
        if (n2 >= 0 && n2 <= 2) {
            return n2;
        }
        if (n2 == 4 || n2 == 5) {
            return n2;
        }
        return -1;
    }

    private static boolean guarding() {
        return pose >= 6;
    }

    private static void begin(c_0 c_02, int n2, long l2) {
        int n3 = RNG.nextInt(10);
        pose = n3 == 0 ? (n2 == 5 ? 8 : (n2 == 4 ? 7 : 6)) : (n2 == 5 ? 2 + RNG.nextInt(4) : RNG.nextInt(2));
        owner = c_02;
        active = true;
        face = BrolyZChase215.direction(c_02) < 0 ? -1 : 1;
        lastHitAt = pausedSince = l2;
        startedAt = pausedSince;
    }

    public static synchronized boolean nativeIncomingOrEgo(c_0 c_02, long l2, long l3) {
        int n2 = BrolyZReaction215.eligibleMove(c_02);
        if (n2 >= 0 && (l2 > 0L || l3 > 0L)) {
            long l4 = System.currentTimeMillis();
            if (!active || owner != c_02) {
                BrolyZReaction215.begin(c_02, n2, l4);
            } else {
                lastHitAt = l4;
            }
            return BrolyZReaction215.guarding();
        }
        return BrolyLightReaction392.nativeIncomingOrEgo(c_02, l2, l3);
    }

    private static Field staticLongField(Class clazz, String string) {
        try {
            Field field = clazz.getDeclaredField(string);
            if (field.getType() != Long.TYPE) {
                return null;
            }
            field.setAccessible(true);
            return field;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void ensureFields() {
        if (fieldsReady) {
            return;
        }
        fieldsReady = true;
        lightStarted = BrolyZReaction215.staticLongField(BrolyZLight215.class, "started");
        lightRestUntil = BrolyZReaction215.staticLongField(BrolyZLight215.class, "restUntil");
        chaseStateAt = BrolyZReaction215.staticLongField(BrolyZChase215.class, "stateAt");
        chaseLastAt = BrolyZReaction215.staticLongField(BrolyZChase215.class, "lastAt");
    }

    private static void shift(Field field, long l2) {
        if (field == null || l2 <= 0L) {
            return;
        }
        try {
            long l3 = field.getLong(null);
            if (l3 > 0L) {
                field.setLong(null, l3 + l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void resume(long l2) {
        long l3 = Math.max(0L, l2 - pausedSince);
        if (l3 > 0L) {
            BrolyZReaction215.ensureFields();
            BrolyZReaction215.shift(lightStarted, l3);
            BrolyZReaction215.shift(lightRestUntil, l3);
            BrolyZReaction215.shift(chaseStateAt, l3);
            if (chaseLastAt != null) {
                try {
                    chaseLastAt.setLong(null, l2);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        BrolyZReaction215.clear();
    }

    private static void clear() {
        active = false;
        owner = null;
        pose = 0;
        pausedSince = 0L;
        lastHitAt = 0L;
        startedAt = 0L;
    }

    public static synchronized void tick(c_0 c_02) {
        if (active && owner == c_02) {
            long l2 = System.currentTimeMillis();
            if (!BrolyZReaction215.valid(c_02) || !BrolyZLight215.activeFor(c_02)) {
                BrolyZReaction215.resume(l2);
                if (BrolyZReaction215.valid(c_02)) {
                    BrolyZChase215.tick(c_02);
                }
                return;
            }
            long l3 = Math.max(0L, l2 - startedAt);
            long l4 = Math.max(0L, l2 - lastHitAt);
            if (l3 < 1800L && (l3 < 180L || l4 < 180L)) {
                return;
            }
            BrolyZReaction215.resume(l2);
        }
        BrolyZChase215.tick(c_02);
    }

    private static Image image(int n2) {
        if (n2 < 0 || n2 >= FRAMES.length) {
            return null;
        }
        if (FRAMES[n2] == null) {
            try {
                BrolyZReaction215.FRAMES[n2] = Image.createImage((String)("/brolyz215/reaction/" + NAMES[n2] + "/frame_000.png"));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return FRAMES[n2];
    }

    private static boolean draw(q_0 q_02, c_0 c_02) {
        Image image = BrolyZReaction215.image(pose);
        if (image == null) {
            return false;
        }
        try {
            int n2 = BrolyZChase215.x(c_02);
            int n3 = BrolyZChase215.y(c_02);
            int n4 = PIVOT_X[pose];
            int n5 = PIVOT_Y[pose];
            if (face < 0) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n2 - image.getWidth() + n4, n3 - n5, 20);
            } else {
                q_02.a(image, n2 - n4, n3 - n5, 20);
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        if (active && owner == c_02 && BrolyZReaction215.valid(c_02) && q_02 != null && BrolyZReaction215.draw(q_02, c_02)) {
            return true;
        }
        return BrolyZChase215.render(q_02, c_02);
    }

    public static synchronized void reset() {
        BrolyZReaction215.clear();
        BrolyZChase215.reset();
    }

    public static synchronized boolean activeForTest() {
        return active;
    }

    public static synchronized int poseForTest() {
        return active ? pose : -1;
    }
}

