/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.EgoFlight;
import patch.EgoHakaiFinish;
import patch.EgoHakaiUltimate;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;
import patch.HakaiAssistStun;
import patch.HakaiNativeGrowth;
import patch.HakaiNativePivot;

public final class EgoHakaiBall {
    public static final int SLOT = 16;
    private static final int ORB_COUNT = 6;
    private static final int FADE_MS = 354;
    private static final int BULLET_SPEED = 320;
    private static final int MAX_FLIGHT_MS = 1100;
    private static final int TELE_FRAMES = 4;
    private static final int TELE_DISTANCE = 150;
    private static final int STUN_MS = 2000;
    private static final int DIAGONAL_MS = 180;
    private static final int CHARGE_FRAME6_MS = 67;
    private static final int CHARGE_FRAME7_MS = 467;
    private static final int SPAWN_OFFSET_X = 14;
    private static final int SPAWN_OFFSET_Y = 51;
    private static final int CHARGE_DRIFT_X = 11;
    private static final int CHARGE_DRIFT_Y = 22;
    private static final int SUMMON_END = 9;
    private static final int RELEASE_END = 13;
    private static final int[] DURATIONS = new int[]{56, 56, 56, 56, 67, 67, 67, 67, 67, 133, 67, 467, 200, 133, 67, 1100, 67, 67};
    private static final int[] PIVOT_X = new int[]{13, 14, 16, 11, 16, 14, 14, 14, 14, 14, 15, 15, 15, 14, 14, 14, 13, 14};
    private static final int[] PIVOT_Y = new int[]{47, 51, 54, 62, 48, 51, 50, 50, 50, 52, 49, 49, 49, 47, 46, 45, 45, 45};
    private static final Image[][] ORBS = new Image[3][6];
    private static final Image[] FADES = new Image[6];
    private static c_0 owner;
    private static c_0 target;
    private static int face;
    private static int previousX;
    private static int previousY;
    private static int teleX;
    private static int teleY;
    private static int orbBaseX;
    private static int orbBaseY;
    private static int orbX;
    private static int orbY;
    private static int shotX;
    private static int shotY;
    private static int horizontalY;
    private static long createdAt;
    private static long firedAt;
    private static long impactAt;
    private static long latestTime;
    private static int stage;
    private static boolean launched;
    private static boolean summoned;
    private static boolean damageApplied;
    private static int shownFrame;
    private static Field stunField;

    private EgoHakaiBall() {
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        if (stringArray.length <= 16 || nArray.length <= 16 || nArray2.length <= 16 || nArray3.length <= 16 || nArray4.length <= 16) {
            throw new IllegalStateException("HakaiBall requires slot 16");
        }
        stringArray[16] = "HakaiBall";
        nArray[16] = DURATIONS.length;
        nArray2[16] = PIVOT_X;
        nArray3[16] = PIVOT_Y;
        nArray4[16] = DURATIONS;
    }

    public static synchronized void reset() {
        owner = null;
        target = null;
        stage = 0;
        launched = false;
        summoned = false;
        damageApplied = false;
        shownFrame = 0;
    }

    public static synchronized void beginIfSelected(c_0 c_02, c_0 c_03, long l2) {
        EgoHakaiBall.reset();
        EgoHakaiFinish.reset();
        if (c_02 == null || c_03 == null || EgoLightCombat.currentMoveForTest() != 16 && EgoLightCombat.currentMoveForTest() != 17) {
            return;
        }
        owner = c_02;
        target = c_03;
        previousX = DH23Access.x(c_02);
        previousY = DH23Access.ypos(c_02);
        face = DH23Access.x(c_03) >= previousX ? 1 : -1;
        teleX = DH23Access.x(c_03) - face * 150;
        int n2 = EgoFlight.groundAt(teleX, previousY - 70);
        teleY = n2 >= 0 ? n2 : previousY;
        latestTime = l2;
        try {
            long l3;
            if (stunField == null) {
                stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunField.setAccessible(true);
            }
            if ((l3 = stunField.getLong(c_03)) < l2 + 2000L) {
                stunField.setLong(c_03, l2 + 2000L);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        HakaiAssistStun.begin(c_03, l2);
    }

    private static void summon(long l2) {
        if (owner == null || stage != 0 || summoned) {
            return;
        }
        summoned = true;
        createdAt = l2;
        latestTime = l2;
        stage = 1;
        launched = false;
        orbBaseX = DH23Access.x(owner) + 14 * face;
        orbBaseY = DH23Access.ypos(owner) - 51;
        orbX = orbBaseX;
        orbY = orbBaseY;
    }

    private static void launch(long l2) {
        if (owner == null || target == null || stage != 1 || launched) {
            return;
        }
        launched = true;
        firedAt = l2;
        shotX = orbX;
        shotY = orbY;
        horizontalY = Math.max(shotY + 24, DH23Access.ypos(target) - 24);
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static boolean sweptHit(int n2, int n3, int n4, int n5) {
        if (target == null || DH23Access.hp(target) <= 0L) {
            return false;
        }
        int n6 = DH23Access.x(target);
        int n7 = DH23Access.ypos(target) - 24;
        int n8 = Math.min(n2, n4) - 18;
        int n9 = Math.max(n2, n4) + 18;
        if (n6 < n8 || n6 > n9) {
            return false;
        }
        return EgoHakaiBall.abs(n7 - n5) <= 31 || EgoHakaiBall.abs(n7 - n3) <= 31;
    }

    private static void disappear(long l2) {
        if (stage != 1) {
            return;
        }
        stage = 2;
        impactAt = l2;
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        HakaiAssistStun.refreshBall(c_03, l2);
        if (n2 != 16 && n2 != 17 || c_02 != owner || c_03 != target) {
            return;
        }
        latestTime = l2;
        if (DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L) {
            EgoHakaiBall.reset();
            return;
        }
        int n3 = EgoLightCombat.currentFrameForTest();
        int n4 = (int)Math.max(0L, l2 - l3);
        if (n4 < 112) {
            EgoFlight.put(owner, previousX, previousY);
        } else if (n4 < 224) {
            EgoFlight.put(owner, teleX, teleY);
        }
        if (n3 >= 10 && !summoned) {
            EgoHakaiBall.summon(l2);
        }
        if (n3 >= 14 && stage == 1 && !launched) {
            EgoHakaiBall.launch(l2);
        }
        shownFrame = n3;
        if (stage == 1 && !launched) {
            int n5 = n3 - 4;
            int n6 = n5 < 7 ? 0 : (n5 == 7 ? (int)Math.min(467L, Math.max(0L, l2 - createdAt - 67L)) : 467);
            int n7 = 14 + 17 * n6 / 467;
            int n8 = 51 + 34 * n6 / 467;
            orbX = DH23Access.x(owner) + n7 * face;
            orbY = DH23Access.ypos(owner) - n8;
            return;
        }
        if (stage == 1) {
            int n9 = orbX;
            int n10 = orbY;
            long l4 = Math.max(0L, l2 - firedAt);
            int n11 = (int)(l4 * 320L / 1000L);
            orbX = shotX + face * n11;
            orbY = l4 < 180L ? shotY + (horizontalY - shotY) * (int)l4 / 180 : horizontalY;
            if (!damageApplied && EgoHakaiBall.sweptHit(n9, n10, orbX, orbY)) {
                damageApplied = true;
                DH23Access.damage(target, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
                EgoHakaiFinish.onImpact(c_02, c_03, l2);
                EgoHakaiBall.disappear(l2);
            } else if (l4 >= 1100L || n11 >= 270) {
                EgoHakaiBall.disappear(l2);
            }
        } else if (stage == 2 && l2 - impactAt >= 354L) {
            stage = 0;
        }
    }

    public static synchronized void onFrameEnd(c_0 c_02, c_0 c_03, int n2, int n3, long l2) {
        if (c_02 != owner || c_03 != target) {
            return;
        }
        if (n3 == 9) {
            EgoHakaiBall.summon(l2);
        }
        if (n3 == 13) {
            EgoHakaiBall.launch(l2);
        }
    }

    public static synchronized int faceForMove(int n2, int n3) {
        if ((n3 == 16 || n3 == 17) && owner != null) {
            int n4 = EgoLightCombat.currentFrameForTest();
            if (n4 >= 10 && n4 <= 12) {
                return -face;
            }
            return face;
        }
        return n2;
    }

    private static String suffix(int n2) {
        return n2 < 10 ? "0" + n2 : Integer.toString(n2);
    }

    private static Image loadOrb(int n2, int n3) {
        if (ORBS[n2][n3] == null) {
            String string = n2 == 0 ? "OrbSmall" : (n2 == 1 ? "OrbMid" : "Orb");
            try {
                EgoHakaiBall.ORBS[n2][n3] = EgoHakaiFinish.scaleHakaiImage(Image.createImage((String)("/x1/ego_hakai/" + string + "_" + EgoHakaiBall.suffix(n3) + ".png")));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return ORBS[n2][n3];
    }

    private static Image loadFade(int n2) {
        if (FADES[n2] == null) {
            try {
                EgoHakaiBall.FADES[n2] = EgoHakaiFinish.scaleHakaiImage(Image.createImage((String)("/x1/ego_hakai/Disappear_" + EgoHakaiBall.suffix(n2) + ".png")));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return FADES[n2];
    }

    public static synchronized void paintOrb(q_0 q_02) {
        int n2;
        Image image;
        int n3;
        int n4;
        if (owner == null || q_02 == null || stage == 0) {
            EgoHakaiUltimate.paintOrb(q_02);
            return;
        }
        if (stage == 2) {
            n4 = (int)((latestTime - impactAt) / 59L);
            n3 = n4;
            if (n3 >= 6) {
                EgoHakaiUltimate.paintOrb(q_02);
                return;
            }
            image = EgoHakaiBall.loadFade(Math.max(0, n3));
        } else {
            n3 = n4 = (int)((latestTime - createdAt) / 67L) % 6;
            n2 = shownFrame - 4;
            int n5 = (int)Math.max(0L, latestTime - createdAt - 67L);
            int n6 = n2 < 7 ? 0 : (n2 == 7 ? (n5 < 110 ? 0 : (n5 < 285 ? 1 : 2)) : 2);
            image = HakaiNativeGrowth.charge(EgoHakaiBall.loadOrb(EgoHakaiFinish.chargeOrbVariant(n6), Math.max(0, n3)), n4, latestTime - createdAt);
        }
        if (image == null) {
            EgoHakaiUltimate.paintOrb(q_02);
            return;
        }
        try {
            n3 = image.getWidth();
            n2 = image.getHeight();
            HakaiNativePivot.drawNormal(q_02, image, 0, 0, n3, n2, 0, orbX - n3 / 2, orbY - n2 / 2, 20, n4, stage);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        EgoHakaiUltimate.paintOrb(q_02);
    }

    public static synchronized int projectileStageForTest() {
        return stage;
    }

    public static synchronized int projectileXForTest() {
        return orbX;
    }

    public static synchronized int projectileYForTest() {
        return orbY;
    }

    public static synchronized int directionForTest() {
        return face;
    }
}

