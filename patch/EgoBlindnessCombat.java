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
import patch.EgoBlindnessCinema;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;
import patch.EgoStoneCombat;

public final class EgoBlindnessCombat {
    public static final int SLOT = 13;
    public static final int SHOT_DISTANCE = 100;
    public static final int SHOT_SPEED = 20;
    public static final long STUN_MS = 3000L;
    private static final int[] PX = new int[]{15, 19, 21, 18, 14, 24, 33, 32, 13, 13};
    private static final int[] PY = new int[]{46, 47, 47, 47, 47, 47, 46, 46, 46, 46};
    private static final int[] DUR = new int[]{67, 67, 67, 67, 67, 67, 67, 67, 67, 67};
    private static final int[] EFFECT_X = new int[]{5, 13, 21, 24, 26, 26, 18};
    private static final int[] EFFECT_Y = new int[]{7, 14, 24, 22, 26, 23, 20};
    private static final Image[] SHOT_IMAGES = new Image[4];
    private static final Image[] SHOT_FINAL = new Image[1];
    private static final Image[] STUN_IMAGES = new Image[7];
    private static final Image[] HIT_IMAGES = new Image[4];
    private static final Image[][] CINEMA = new Image[][]{new Image[6], new Image[3], new Image[8]};
    private static final String[] CINEMA_NAMES = new String[]{"VegetaEgo_Blindness_Pt1", "VegetaEgo_Blindness_Pt2", "VegetaEgo_Blindness_Final"};
    private static c_0 owner;
    private static c_0 target;
    private static long started;
    private static long shotTick;
    private static long hitAt;
    private static long shotEndAt;
    private static int direction;
    private static float shotX;
    private static int shotY;
    private static int shotOriginX;
    private static boolean shotActive;
    private static Field nativeStun;

    private EgoBlindnessCombat() {
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        if (stringArray.length <= 13 || nArray.length <= 13 || nArray2.length <= 13 || nArray3.length <= 13 || nArray4.length <= 13) {
            throw new IllegalStateException("Ego blindness needs fourteen move slots");
        }
        stringArray[13] = "AttackBlindness";
        nArray[13] = 10;
        nArray2[13] = PX;
        nArray3[13] = PY;
        nArray4[13] = DUR;
    }

    public static synchronized void onFrameEnd(c_0 c_02, c_0 c_03, int n2, int n3, long l2) {
        if (EgoLightCombat.currentMoveForTest() != 13 || c_02 == null || c_03 == null) {
            return;
        }
        if (n3 != 5) {
            return;
        }
        owner = c_02;
        target = c_03;
        started = l2;
        hitAt = -1L;
        direction = n2 < 0 ? -1 : 1;
        shotOriginX = DH23Access.x(c_02) + direction * 23;
        shotX = shotOriginX;
        shotY = DH23Access.ypos(c_02) - 25;
        shotTick = l2;
        shotEndAt = 0L;
        shotActive = true;
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        if (!shotActive || c_02 != owner || target != c_03 || c_03 == null) {
            return;
        }
        long l4 = l2 - shotTick;
        if (l4 <= 0L) {
            return;
        }
        if (l4 > 1000L) {
            l4 = 1000L;
        }
        shotTick = l2;
        float f = shotX;
        float f2 = shotOriginX + direction * 100;
        shotX += (float)((long)(direction * 20) * l4) / 1000.0f;
        if (direction > 0 && shotX > f2 || direction < 0 && shotX < f2) {
            shotX = f2;
        }
        int n3 = DH23Access.x(c_03);
        int n4 = DH23Access.ypos(c_03) - 26;
        float f3 = Math.min(f, shotX) - 12.0f;
        float f4 = Math.max(f, shotX) + 12.0f;
        if (DH23Access.hp(c_03) > 0L && (float)n3 >= f3 && (float)n3 <= f4 && Math.abs(n4 - shotY) <= 25) {
            shotActive = false;
            hitAt = l2;
            shotEndAt = l2 + 270L;
            DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
            EgoBlindnessCombat.applyStun(c_03, l2 + 3000L);
        } else if (shotX == f2) {
            shotActive = false;
            shotEndAt = 0L;
        }
    }

    private static void applyStun(c_0 c_02, long l2) {
        try {
            if (nativeStun == null) {
                nativeStun = c_0.class.getDeclaredField("blackRoseStunUntil");
                nativeStun.setAccessible(true);
            }
            if (nativeStun.getLong(c_02) < l2) {
                nativeStun.setLong(c_02, l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Image image(Image[] imageArray, int n2, String string) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            try {
                String string2 = n2 < 10 ? "00" + n2 : (n2 < 100 ? "0" + n2 : "" + n2);
                imageArray[n2] = Image.createImage((String)("/x1/ego_blind/" + string + "_" + string2 + ".png"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return imageArray[n2];
    }

    public static synchronized void drawShot(c_0 c_02, q_0 q_02) {
        EgoStoneCombat.paintRocks(c_02, q_02);
        if (c_02 == null || q_02 == null || c_02 != owner) {
            return;
        }
        try {
            int n2;
            Image image;
            EgoBlindnessCombat.tick(c_02, target, System.currentTimeMillis(), 0, 0L);
            long l2 = System.currentTimeMillis();
            if (shotActive && (image = EgoBlindnessCombat.image(SHOT_IMAGES, n2 = (int)((l2 - started) * 15L / 1000L) % SHOT_IMAGES.length, "Blindness_Shot_Pt1")) != null) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), direction < 0 ? 2 : 0, Math.round(shotX) - image.getWidth() / 2, shotY - image.getHeight() / 2, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void drawTarget(c_0 c_02, q_0 q_02) {
        if (c_02 == null || q_02 == null || c_02 != target || hitAt < 0L) {
            return;
        }
        long l2 = System.currentTimeMillis();
        long l3 = l2 - hitAt;
        if (l3 < 0L) {
            return;
        }
        try {
            int n2;
            int n3;
            Image image;
            int n4;
            Image image2;
            int n5 = DH23Access.x(c_02);
            int n6 = DH23Access.ypos(c_02) - 32;
            if (l2 < shotEndAt) {
                Image image3 = EgoBlindnessCombat.image(SHOT_FINAL, 0, "Blindness_Shot_Final");
                if (image3 != null && l3 < 67L) {
                    q_02.a(image3, 0, 0, image3.getWidth(), image3.getHeight(), 0, n5 - image3.getWidth() / 2, n6 - image3.getHeight() / 2, 20);
                }
                if ((image2 = EgoBlindnessCombat.image(HIT_IMAGES, n4 = (int)(l3 * 15L / 1000L), "Hit_VegetaEgo4")) != null) {
                    q_02.a(image2, 0, 0, image2.getWidth(), image2.getHeight(), 0, n5 - image2.getWidth() / 2, n6 - image2.getHeight() / 2, 20);
                }
            }
            if (l3 < 3000L && DH23Access.hp(c_02) > 0L && (image = EgoBlindnessCombat.image(STUN_IMAGES, n3 = (int)(l3 * 17L / 1000L % 7L), "Blindness_Shot_Atordoamento_Effect")) != null) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 0, n5 - EFFECT_X[n3], n6 - EFFECT_Y[n3], 20);
            }
            if (l3 < 400L) {
                n2 = 0;
                n4 = (int)(l3 * 15L / 1000L);
            } else if (l3 < 600L) {
                n2 = 1;
                n4 = (int)((l3 - 400L) * 15L / 1000L) % 3;
            } else if (l3 < 1045L) {
                n2 = 2;
                n4 = (int)((l3 - 600L) * 18L / 1000L);
            } else {
                return;
            }
            image2 = EgoBlindnessCombat.image(CINEMA[n2], n4, CINEMA_NAMES[n2]);
            if (image2 != null) {
                EgoBlindnessCinema.skipWorldCinema(q_02, image2, 0, 0, image2.getWidth(), image2.getHeight(), 0, n5 - image2.getWidth() / 2, n6 - image2.getHeight() / 2, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean shotActiveForTest() {
        return shotActive;
    }

    public static synchronized long hitAtForTest() {
        return hitAt;
    }

    public static synchronized int shotOriginForTest() {
        return shotOriginX;
    }

    public static synchronized float shotXForTest() {
        return shotX;
    }

    static {
        hitAt = -1L;
    }
}

