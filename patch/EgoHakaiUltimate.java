/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.EgoFlight;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;
import patch.EgoUltimateFinishing;
import patch.HakaiNativePivot;

public final class EgoHakaiUltimate {
    public static final int SLOT = 29;
    private static final int TELE_MS = 56;
    private static final int FRAME_MS = 67;
    private static final int CINE1_MS = 1231;
    private static final int CINE2_MS = 1583;
    private static final int ORB_MS = 67;
    private static final int FADE_MS = 59;
    private static final int BALL_SPEED = 700;
    private static final int TELE_DISTANCE = 230;
    private static final int BALL_RADIUS = 85;
    private static final int MAX_FLIGHT_MS = 2400;
    private static final int[] PX = new int[]{13, 14, 16, 11, 14, 12, 23, 24, 26, 27, 25, 24, 26, 27, 25, 26, 28, 46, 48, 47, 47, 61, 61, 68, 61, 61, 68, 61, 61, 68, 61, 61, 68, 61, 61, 68, 61, 61, 68, 61, 61, 68, 61, 61, 68, 62, 62, 70, 63, 63, 82, 99, 103, 70, 63, 63, 63, 73, 76, 12, 13};
    private static final int[] PY = new int[]{47, 51, 54, 62, 55, 46, 52, 66, 66, 66, 66, 66, 66, 66, 66, 66, 66, 66, 66, 64, 70, 96, 101, 100, 96, 101, 100, 96, 101, 100, 96, 101, 100, 96, 101, 100, 96, 101, 100, 96, 101, 100, 96, 101, 100, 96, 101, 114, 135, 165, 198, 225, 240, 101, 97, 102, 96, 109, 129, 47, 46};
    private static final int[] DUR = new int[61];
    private static final Image[] ORB = new Image[6];
    private static final Image[] FADE = new Image[6];
    private static final Image[][] CINEMA = new Image[2][];
    private static final int FIRST_CINEMA_AT;
    private static final int SECOND_CINEMA_AT;
    private static final int PT6_AT;
    private static final int FIRE_AT;
    private static c_0 owner;
    private static c_0 victim;
    private static int originalX;
    private static int originalY;
    private static int teleX;
    private static int teleY;
    private static int face;
    private static boolean casting;
    private static boolean reserved;
    private static boolean fired;
    private static long began;
    private static long lastNow;
    private static long reservedAt;
    private static int orbStage;
    private static int orbX;
    private static int orbY;
    private static int launchX;
    private static int launchY;
    private static int endX;
    private static int endY;
    private static long firedAt;
    private static long orbTick;
    private static long impactAt;
    private static int appliedHits;
    private static long savedStun;
    private static long ownedStun;
    private static Field stunField;

    private EgoHakaiUltimate() {
    }

    private static int until(int n2) {
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            n3 += DUR[i];
        }
        return n3;
    }

    private static int clampX(int n2) {
        return Math.max(30, Math.min(1890, n2));
    }

    private static boolean alive(c_0 c_02) {
        return c_02 != null && DH23Access.alive(c_02) && DH23Access.hp(c_02) > 0L;
    }

    public static String[] expandNames(String[] stringArray) {
        if (stringArray.length > 29) {
            return stringArray;
        }
        String[] stringArray2 = new String[30];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    public static int[] expandCounts(int[] nArray) {
        if (nArray.length > 29) {
            return nArray;
        }
        int[] nArray2 = new int[30];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static int[][] expandInts(int[][] nArray) {
        if (nArray.length > 29) {
            return nArray;
        }
        int[][] nArrayArray = new int[30][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return nArrayArray;
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        if (imageArray.length > 29) {
            return imageArray;
        }
        Image[][] imageArrayArray = new Image[30][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return imageArrayArray;
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[29] = "HakaiUltimate";
        nArray[29] = DUR.length;
        nArray2[29] = PX;
        nArray3[29] = PY;
        nArray4[29] = DUR;
    }

    private static Field stunField() throws Exception {
        if (stunField == null) {
            stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
            stunField.setAccessible(true);
        }
        return stunField;
    }

    private static void holdStun(long l2) {
        if (!EgoHakaiUltimate.alive(victim)) {
            return;
        }
        try {
            long l3;
            Field field = EgoHakaiUltimate.stunField();
            long l4 = field.getLong(victim);
            if (l4 > ownedStun) {
                savedStun = Math.max(savedStun, l4);
            }
            if ((l3 = Math.max(savedStun, l2 + 850L)) > l4) {
                field.setLong(victim, l3);
                ownedStun = l3;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void releaseStun() {
        if (victim != null && ownedStun > 0L) {
            try {
                Field field = EgoHakaiUltimate.stunField();
                if (field.getLong(victim) == ownedStun) {
                    field.setLong(victim, Math.max(0L, savedStun));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        ownedStun = 0L;
        savedStun = 0L;
    }

    public static synchronized void reserveBlindness(c_0 c_02, c_0 c_03, long l2) {
        if (!EgoHakaiUltimate.alive(c_02) || !EgoHakaiUltimate.alive(c_03)) {
            return;
        }
        if (reserved || casting || orbStage != 0) {
            return;
        }
        owner = c_02;
        victim = c_03;
        reserved = true;
        reservedAt = l2;
        EgoHakaiUltimate.holdStun(l2);
    }

    public static synchronized boolean pendingFor(c_0 c_02, long l2) {
        if (!reserved) {
            return false;
        }
        if (owner != c_02 || !EgoHakaiUltimate.alive(c_02) || !EgoHakaiUltimate.alive(victim) || l2 - reservedAt > 6000L) {
            reserved = false;
            if (!casting && orbStage == 0) {
                EgoHakaiUltimate.releaseStun();
            }
            return false;
        }
        return true;
    }

    public static synchronized void onStarted(c_0 c_02) {
        if (c_02 == null || EgoLightCombat.currentMoveForTest() != 29) {
            return;
        }
        if (orbStage != 0) {
            orbStage = 0;
            EgoHakaiUltimate.releaseStun();
        }
        casting = true;
        reserved = false;
        owner = c_02;
        victim = DH23Access.player();
        originalX = DH23Access.x(c_02);
        originalY = DH23Access.ypos(c_02);
        face = victim == null || DH23Access.x(victim) >= originalX ? 1 : -1;
        teleX = victim == null ? originalX : EgoHakaiUltimate.clampX(DH23Access.x(victim) - face * 230);
        int n2 = EgoFlight.groundAt(teleX, Math.max(68, originalY - 20));
        teleY = n2 >= 0 ? n2 : originalY;
        began = -1L;
        fired = false;
        orbStage = 0;
        appliedHits = 0;
    }

    public static synchronized int faceForMove(int n2, int n3) {
        return casting && n3 == 29 ? face : n2;
    }

    private static void launch(long l2) {
        if (fired) {
            return;
        }
        fired = true;
        orbStage = 1;
        orbX = launchX = teleX + face * 5;
        orbY = launchY = teleY - 155;
        int n2 = EgoHakaiUltimate.alive(victim) ? DH23Access.x(victim) : EgoHakaiUltimate.clampX(orbX + face * 500);
        int n3 = EgoHakaiUltimate.alive(victim) ? DH23Access.ypos(victim) - 30 : orbY;
        endX = n2;
        endY = n3;
        firedAt = orbTick = l2;
        appliedHits = 0;
    }

    private static void beginFade(long l2) {
        if (orbStage == 3 || orbStage == 0) {
            return;
        }
        orbStage = 3;
        impactAt = l2;
    }

    private static boolean touches() {
        int n2;
        if (!EgoHakaiUltimate.alive(victim)) {
            return false;
        }
        int n3 = DH23Access.x(victim) - orbX;
        return (long)n3 * (long)n3 + (long)(n2 = DH23Access.ypos(victim) - 30 - orbY) * (long)n2 <= 7225L;
    }

    private static void projectileTick(long l2) {
        long l3;
        if (orbStage == 0) {
            return;
        }
        if (orbStage == 4) {
            return;
        }
        if (orbStage == 1) {
            l3 = Math.max(0L, Math.min(150L, l2 - orbTick));
            orbTick = l2;
            long l4 = (long)endX - (long)launchX;
            long l5 = (long)endY - (long)launchY;
            double d2 = Math.sqrt((double)l4 * (double)l4 + (double)l5 * (double)l5);
            if (d2 < 1.0) {
                d2 = 1.0;
            }
            orbX += (int)Math.round((double)((long)(face * 700) * l3) / 1000.0 * (double)Math.abs(l4) / d2);
            orbY += (int)Math.round((double)(700L * l3) / 1000.0 * (double)l5 / d2);
            if (EgoHakaiUltimate.touches()) {
                orbStage = 2;
                impactAt = l2;
                appliedHits = 0;
            } else if (l2 - firedAt >= 2400L || orbX < 20 || orbX > 1900) {
                EgoHakaiUltimate.beginFade(l2);
            }
        }
        if (orbStage == 2) {
            l3 = Math.max(0L, l2 - impactAt);
            int n2 = Math.min(18, (int)(l3 / 67L) + 1);
            while (appliedHits < n2) {
                if (EgoHakaiUltimate.alive(victim)) {
                    try {
                        DH23Access.damage(victim, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                ++appliedHits;
            }
            if (appliedHits >= 18 && l3 >= 1206L) {
                EgoHakaiUltimate.beginFade(l2);
            }
        } else if (orbStage == 3 && l2 - impactAt >= 528L) {
            orbStage = 0;
        }
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        lastNow = l2;
        if (reserved) {
            EgoHakaiUltimate.pendingFor(c_02, l2);
        }
        if (casting && (!EgoHakaiUltimate.alive(owner) || owner != c_02)) {
            casting = false;
            orbStage = 0;
            reserved = false;
            EgoHakaiUltimate.releaseStun();
            return;
        }
        if (casting && n2 == 29 && c_02 == owner) {
            began = l3;
            long l4 = Math.max(0L, l2 - l3);
            EgoFlight.put(c_02, l4 < 112L ? originalX : teleX, l4 < 112L ? originalY : teleY);
            if (l4 >= (long)PT6_AT && !fired && orbStage == 0) {
                orbStage = 4;
                orbX = teleX + face * 5;
                orbY = teleY - 155;
            }
            if (l4 >= (long)FIRE_AT && !fired) {
                EgoHakaiUltimate.launch(l2);
            }
        } else if (casting && n2 != 29) {
            casting = false;
        }
        EgoHakaiUltimate.projectileTick(l2);
        if (reserved || casting || orbStage != 0) {
            EgoHakaiUltimate.holdStun(l2);
        } else if (ownedStun > 0L) {
            EgoHakaiUltimate.releaseStun();
        }
    }

    private static String three(int n2) {
        return (n2 < 10 ? "00" : (n2 < 100 ? "0" : "")) + n2;
    }

    private static Image resource(String string) {
        try {
            return Image.createImage((String)string);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static Image orbFrame(int n2, boolean bl2) {
        Image[] imageArray;
        n2 = Math.max(0, Math.min(5, n2));
        Image[] imageArray2 = imageArray = bl2 ? FADE : ORB;
        if (imageArray[n2] == null) {
            imageArray[n2] = EgoHakaiUltimate.resource("/x1/ego_ultimate/" + (bl2 ? "Fade" : "Orb") + "_" + EgoHakaiUltimate.three(n2) + ".png");
        }
        return imageArray[n2];
    }

    public static synchronized void paintOrb(q_0 q_02) {
        if (q_02 == null || orbStage == 0) {
            EgoUltimateFinishing.paintBullet(q_02);
            return;
        }
        long l2 = orbStage == 3 || orbStage == 2 ? lastNow - impactAt : (orbStage == 4 ? lastNow - began : lastNow - firedAt);
        int n2 = (int)Math.max(0L, l2 / (long)(orbStage == 3 ? 88 : 67));
        Image image = EgoHakaiUltimate.orbFrame(orbStage == 3 ? Math.min(5, n2) : n2 % 6, orbStage == 3);
        if (image == null) {
            EgoUltimateFinishing.paintBullet(q_02);
            return;
        }
        try {
            int n3 = image.getWidth();
            int n4 = image.getHeight();
            HakaiNativePivot.drawNormal(q_02, image, 0, 0, n3, n4, 0, orbX - n3 / 2, orbY - n4 / 2, 20, n2, orbStage);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        EgoUltimateFinishing.paintBullet(q_02);
    }

    private static Image cinemaFrame(int n2, int n3) {
        if (n2 < 0 || n2 >= CINEMA.length || n3 < 0 || n3 >= CINEMA[n2].length) {
            return null;
        }
        if (CINEMA[n2][n3] == null) {
            EgoHakaiUltimate.CINEMA[n2][n3] = EgoHakaiUltimate.resource("/x1/ego_ultimate_cinema/Pt" + (n2 + 1) + "_" + EgoHakaiUltimate.three(n3) + ".png");
        }
        return CINEMA[n2][n3];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static synchronized void paintTop(q_0 q_02) {
        if (q_02 == null) {
            return;
        }
        if (!casting || began < 0L) {
            return;
        }
        long l2 = lastNow - began;
        int n2 = -1;
        int n3 = -1;
        if (l2 >= (long)FIRST_CINEMA_AT && l2 < (long)(FIRST_CINEMA_AT + 1231)) {
            n2 = 0;
            n3 = (int)((l2 - (long)FIRST_CINEMA_AT) * 13L / 1000L);
        } else if (l2 >= (long)SECOND_CINEMA_AT && l2 < (long)(SECOND_CINEMA_AT + 1583)) {
            n2 = 1;
            n3 = (int)((l2 - (long)SECOND_CINEMA_AT) * 12L / 1000L);
        }
        if (n2 < 0) {
            return;
        }
        Image image = EgoHakaiUltimate.cinemaFrame(n2, n3);
        if (image == null) {
            return;
        }
        int n4 = 0;
        int n5 = 0;
        boolean bl2 = false;
        try {
            n4 = q_02.i();
            n5 = q_02.j();
            if (n4 != 0 || n5 != 0) {
                q_02.e(-n4, -n5);
                bl2 = true;
            }
            int n6 = ai_0.jZ;
            int n7 = ai_0.ka;
            q_02.f(0, 0, n6, n7);
            q_02.p(0);
            q_02.e(0, 0, n6, n7);
            q_02.a(image, n6 / 2, n7 / 2, 3);
        }
        catch (Throwable throwable) {
        }
        finally {
            if (bl2) {
                try {
                    q_02.e(n4, n5);
                }
                catch (Throwable throwable) {}
            }
        }
    }

    public static synchronized int speedForTest() {
        return 700;
    }

    public static synchronized int teleportForTest() {
        return 230;
    }

    public static int cinematicOneAtForTest() {
        return FIRST_CINEMA_AT;
    }

    public static int cinematicTwoAtForTest() {
        return SECOND_CINEMA_AT;
    }

    public static int fireAtForTest() {
        return FIRE_AT;
    }

    public static int frameCountForTest() {
        return DUR.length;
    }

    static {
        for (int i = 0; i < DUR.length; ++i) {
            EgoHakaiUltimate.DUR[i] = i < 4 ? 56 : 67;
        }
        DUR[14] = DUR[14] + 1231;
        DUR[55] = DUR[55] + 1583;
        FIRST_CINEMA_AT = EgoHakaiUltimate.until(15) - 1231;
        PT6_AT = EgoHakaiUltimate.until(53);
        SECOND_CINEMA_AT = EgoHakaiUltimate.until(56) - 1583;
        FIRE_AT = EgoHakaiUltimate.until(57);
        EgoHakaiUltimate.CINEMA[0] = new Image[16];
        EgoHakaiUltimate.CINEMA[1] = new Image[19];
        EgoHakaiUltimate.DUR[60] = 2400;
        FIRE_AT += 67;
    }
}

