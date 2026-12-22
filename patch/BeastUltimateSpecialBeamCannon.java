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
import patch.BeastIntro;
import patch.BeastUltimateHitKill;
import patch.DH23Access;
import patch.UltimateChoiceGate;

public final class BeastUltimateSpecialBeamCannon {
    private static final String ROOT = "/x1/beast_intro/ultimate_sbc/";
    private static final String FULLSCREEN_ROOT = "/x1/beast_intro/ultimate_sbc/fullscreen/";
    private static final String[] ANIMS = new String[]{"Teletransporte_Chao", "UltimateAttack_SpecialBeamCannon_Pt1", "UltimateAttack_SpecialBeamCannon_Pt2", "UltimateAttack_SpecialBeamCannon_Pt3", "UltimateAttack_SpecialBeamCannon_Pt4", "UltimateAttack_SpecialBeamCannon_Pt5", "UltimateAttack_SpecialBeamCannon_Pt6", "DestructFinish", "UltimateAttack_SpecialBeamCannon_Final"};
    private static final int[] COUNT = new int[]{4, 13, 3, 1, 32, 3, 3, 1, 10};
    private static final long[] DURATION = new long[]{267L, 867L, 200L, 2200L, 2134L, 200L, 850L, 3350L, 667L};
    private static final int[][] ORIGIN_X = new int[9][];
    private static final int[][] ORIGIN_Y = new int[9][];
    private static c_0 boss;
    private static c_0 target;
    private static int phase;
    private static int frame;
    private static int face;
    private static int targetX;
    private static int targetY;
    private static int originalX;
    private static int originalY;
    private static boolean testReady;
    private static boolean hitDone;
    private static long phaseAt;
    private static Field stunField;
    private static final String[] CACHE_KEYS;
    private static final Image[] CACHE_IMAGES;
    private static int cacheIndex;

    private BeastUltimateSpecialBeamCannon() {
    }

    public static synchronized void noteTestLight() {
    }

    public static synchronized boolean activeFor(Object object) {
        return phase >= 0 && object == boss;
    }

    public static synchronized boolean isActive() {
        return phase >= 0;
    }

    public static synchronized int phaseForTest() {
        return phase;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized boolean readyForTest() {
        return testReady;
    }

    public static synchronized void reset() {
        BeastUltimateSpecialBeamCannon.releaseStun();
        boss = null;
        target = null;
        phase = -1;
        frame = 0;
        testReady = false;
        hitDone = false;
    }

    private static boolean start(c_0 c_02, c_0 c_03, long l2) {
        if (!(UltimateChoiceGate.chooseSbc(c_02, c_03, l2) && phase < 0 && c_02 != null && c_03 != null && ba.pU == 213 && DH23Access.alive(c_02) && DH23Access.alive(c_03) && BeastIntro.readyForChase(c_02) && !BeastUltimateHitKill.isActive())) {
            return false;
        }
        int n2 = DH23Access.x(c_03) - DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_03) - DH23Access.ypos(c_02);
        boss = c_02;
        target = c_03;
        targetX = DH23Access.x(c_03);
        targetY = DH23Access.ypos(c_03);
        originalX = DH23Access.x(c_02);
        originalY = DH23Access.ypos(c_02);
        face = n2 < 0 ? -1 : 1;
        hitDone = false;
        testReady = false;
        BeastUltimateSpecialBeamCannon.enter(0, l2);
        BeastUltimateSpecialBeamCannon.pulseStun(l2);
        return true;
    }

    private static void enter(int n2, long l2) {
        phase = n2;
        frame = 0;
        phaseAt = l2;
    }

    private static void pulseStun(long l2) {
        if (target == null || !DH23Access.alive(target)) {
            return;
        }
        try {
            if (stunField == null) {
                stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunField.setAccessible(true);
            }
            target.blackRoseSpecialStunPulse();
            long l3 = stunField.getLong(target);
            if (l3 < l2 + 700L) {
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

    private static void releaseStun() {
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

    private static long damageAmount() {
        long l2 = DH23Access.maxHp(target);
        if (l2 > 0x3FFFFFFFFFFFFFFFL) {
            return Long.MAX_VALUE;
        }
        return Math.max(2000000000L, Math.max(0L, l2) * 2L);
    }

    private static void tick(long l2) {
        if (phase < 0) {
            return;
        }
        if (boss == null || target == null || !DH23Access.alive(boss) || ba.pU != 213) {
            BeastUltimateSpecialBeamCannon.reset();
            return;
        }
        if (DH23Access.alive(target) && phase <= 7) {
            BeastUltimateSpecialBeamCannon.pulseStun(l2);
        }
        for (int i = 0; i < 9 && phase >= 0; ++i) {
            long l3 = Math.max(0L, l2 - phaseAt);
            if (phase == 0) {
                frame = Math.min(3, (int)(l3 * 15L / 1000L));
                if (frame >= 2) {
                    DH23Access.setX(boss, Math.max(25, Math.min(1900, targetX - face * 150)));
                    DH23Access.setY(boss, originalY);
                }
            } else {
                frame = phase == 3 ? 0 : (phase == 6 ? (int)(l3 * 15L / 1000L) % 3 : (phase == 7 ? 0 : Math.min(COUNT[phase] - 1, (int)(l3 * 15L / 1000L))));
            }
            if (phase == 6 && !hitDone && l3 >= 200L) {
                hitDone = true;
                if (DH23Access.alive(target)) {
                    DH23Access.damage(target, BeastUltimateSpecialBeamCannon.damageAmount());
                }
            }
            if (l3 < DURATION[phase]) break;
            long l4 = phaseAt + DURATION[phase];
            if (phase == 8) {
                BeastUltimateSpecialBeamCannon.reset();
                break;
            }
            BeastUltimateSpecialBeamCannon.enter(phase + 1, l4);
        }
    }

    public static synchronized boolean renderOrStart(Object object, Object object2) {
        if (phase >= 0) {
            if (object != boss) {
                return false;
            }
            BeastUltimateSpecialBeamCannon.tick(System.currentTimeMillis());
            if (phase >= 0) {
                BeastUltimateSpecialBeamCannon.renderActor(object2);
            }
            return true;
        }
        if (!(object instanceof c_0)) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        if (!BeastUltimateSpecialBeamCannon.start((c_0)object, DH23Access.player(), l2)) {
            return false;
        }
        BeastUltimateSpecialBeamCannon.renderActor(object2);
        return true;
    }

    private static String framePath(String string, int n2) {
        return ROOT + string + "/frame_" + (n2 < 10 ? "00" : (n2 < 100 ? "0" : "")) + n2 + ".png";
    }

    private static Image load(String string) throws Exception {
        for (int i = 0; i < CACHE_KEYS.length; ++i) {
            if (!string.equals(CACHE_KEYS[i])) continue;
            return CACHE_IMAGES[i];
        }
        Image image = Image.createImage((String)string);
        BeastUltimateSpecialBeamCannon.CACHE_KEYS[BeastUltimateSpecialBeamCannon.cacheIndex] = string;
        BeastUltimateSpecialBeamCannon.CACHE_IMAGES[BeastUltimateSpecialBeamCannon.cacheIndex] = image;
        cacheIndex = (cacheIndex + 1) % CACHE_KEYS.length;
        return image;
    }

    private static void drawAt(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6) {
        if (image == null) {
            return;
        }
        int n7 = n2 - (n6 < 0 ? image.getWidth() - n4 : n4);
        int n8 = n3 - n5;
        q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), n6 < 0 ? 2 : 0, n7, n8, 20);
    }

    private static void renderActor(Object object) {
        if (!(object instanceof q_0) || phase < 0 || phase == 7) {
            return;
        }
        try {
            q_0 q_02 = (q_0)object;
            if (phase == 3 || phase == 4 && frame >= 16) {
                BeastUltimateSpecialBeamCannon.paintCinematic(q_02);
                return;
            }
            if (phase == 0) {
                Image image = BeastUltimateSpecialBeamCannon.load("/x1/beast_intro/special/Teletransporte_Chao/frame_00" + frame + ".png");
                BeastUltimateSpecialBeamCannon.drawAt(q_02, image, DH23Access.x(boss), DH23Access.ypos(boss), image.getWidth() / 2, image.getHeight(), face);
                return;
            }
            Image image = BeastUltimateSpecialBeamCannon.load(BeastUltimateSpecialBeamCannon.framePath(ANIMS[phase], frame));
            int n2 = ORIGIN_X[phase][frame];
            int n3 = ORIGIN_Y[phase][frame];
            BeastUltimateSpecialBeamCannon.drawAt(q_02, image, DH23Access.x(boss), DH23Access.ypos(boss), n2, n3, face);
            if (phase == 4 && frame >= 24) {
                BeastUltimateSpecialBeamCannon.drawDust(q_02, "Animation4", Math.min(10, frame - 24));
            }
            if (phase == 5) {
                BeastUltimateSpecialBeamCannon.drawDust(q_02, "Animation11", Math.min(9, frame * 3));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void drawDust(q_0 q_02, String string, int n2) throws Exception {
        Image image = BeastUltimateSpecialBeamCannon.load(BeastUltimateSpecialBeamCannon.framePath(string, n2));
        BeastUltimateSpecialBeamCannon.drawAt(q_02, image, DH23Access.x(boss) + face * 40, DH23Access.ypos(boss), image.getWidth() / 2, image.getHeight(), face);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void paintCinematic(Object object) {
        boolean bl2;
        if (phase < 0) return;
        if (!(object instanceof q_0)) {
            return;
        }
        BeastUltimateSpecialBeamCannon.tick(System.currentTimeMillis());
        boolean bl3 = phase == 3;
        boolean bl4 = phase == 4 && frame >= 16 && frame <= 31;
        boolean bl5 = bl2 = phase == 7;
        if (!(bl3 || bl4 || bl2)) {
            return;
        }
        q_0 q_02 = (q_0)object;
        int n2 = q_02.i();
        int n3 = q_02.j();
        try {
            int n4;
            String string;
            if (n2 != 0 || n3 != 0) {
                q_02.e(-n2, -n3);
            }
            int n5 = ai_0.jZ;
            int n6 = ai_0.ka;
            if (n5 <= 0) return;
            if (n6 <= 0) {
                return;
            }
            q_02.f(0, 0, n5, n6);
            if (bl2) {
                BeastUltimateHitKill.sbcPlanet(q_02, Math.max(0L, System.currentTimeMillis() - phaseAt));
                return;
            }
            String string2 = string = bl3 ? "GohanBeast_Ultimate_Pt2" : "UltimateAttack_SpecialBeamCannon_Pt4";
            if (bl3) {
                long l2 = Math.max(0L, System.currentTimeMillis() - phaseAt);
                n4 = Math.min(32, (int)(l2 * 33L / 2200L));
            } else {
                n4 = frame;
            }
            String string3 = (n4 < 10 ? "00" : (n4 < 100 ? "0" : "")) + n4 + ".png";
            Image image = null;
            try {
                image = BeastUltimateSpecialBeamCannon.load(FULLSCREEN_ROOT + string + "/frame_" + string3);
            }
            catch (Throwable throwable) {
                try {
                    image = BeastUltimateSpecialBeamCannon.load(BeastUltimateSpecialBeamCannon.framePath(string, n4));
                }
                catch (Throwable throwable2) {
                    // empty catch block
                }
            }
            if (image == null) {
                return;
            }
            Image image2 = image;
            if (image.getWidth() != n5 || image.getHeight() != n6) {
                try {
                    image2 = BeastUltimateHitKill.sbcScale(image, n5, n6);
                }
                catch (Throwable throwable) {
                    image2 = image;
                }
            }
            q_02.a(image2, 0, 0, image2.getWidth(), image2.getHeight(), BeastUltimateSpecialBeamCannon.pt4FullscreenTransform(), (n5 - image2.getWidth()) / 2, (n6 - image2.getHeight()) / 2, 20);
            return;
        }
        catch (Throwable throwable) {
            return;
        }
        finally {
            if (n2 != 0 || n3 != 0) {
                try {
                    q_02.e(n2, n3);
                }
                catch (Throwable throwable) {}
            }
        }
    }

    static {
        phase = -1;
        face = 1;
        CACHE_KEYS = new String[3];
        CACHE_IMAGES = new Image[3];
        BeastUltimateSpecialBeamCannon.ORIGIN_X[0] = new int[]{0, 0, 0, 0};
        BeastUltimateSpecialBeamCannon.ORIGIN_Y[0] = new int[]{0, 0, 0, 0};
        BeastUltimateSpecialBeamCannon.ORIGIN_X[1] = new int[]{19, 14, 25, 55, 59, 94, 97, 94, 108, 100, 56, 57, 69};
        BeastUltimateSpecialBeamCannon.ORIGIN_Y[1] = new int[]{62, 56, 119, 132, 132, 132, 132, 132, 132, 132, 132, 108, 107};
        BeastUltimateSpecialBeamCannon.ORIGIN_X[2] = new int[]{63, 57, 64};
        BeastUltimateSpecialBeamCannon.ORIGIN_Y[2] = new int[]{123, 125, 130};
        BeastUltimateSpecialBeamCannon.ORIGIN_X[3] = new int[]{67};
        BeastUltimateSpecialBeamCannon.ORIGIN_Y[3] = new int[]{116};
        BeastUltimateSpecialBeamCannon.ORIGIN_X[4] = new int[]{58, 58, 65, 58, 58, 65, 58, 58, 65, 58, 58, 65, 58, 58, 65, 58, 43, 60, 58, 58, 65, 58, 58, 65, 58, 45, 28, 26, 25, 28, 26, 25};
        BeastUltimateSpecialBeamCannon.ORIGIN_Y[4] = new int[]{100, 105, 104, 100, 105, 104, 100, 105, 104, 100, 105, 104, 100, 105, 104, 100, 87, 97, 100, 105, 104, 100, 105, 104, 116, 116, 116, 116, 116, 116, 116, 116};
        BeastUltimateSpecialBeamCannon.ORIGIN_X[5] = new int[]{96, 105, 104};
        BeastUltimateSpecialBeamCannon.ORIGIN_Y[5] = new int[]{98, 108, 103};
        BeastUltimateSpecialBeamCannon.ORIGIN_X[6] = new int[]{96, 105, 104};
        BeastUltimateSpecialBeamCannon.ORIGIN_Y[6] = new int[]{98, 108, 103};
        BeastUltimateSpecialBeamCannon.ORIGIN_X[7] = new int[]{0};
        BeastUltimateSpecialBeamCannon.ORIGIN_Y[7] = new int[]{0};
        BeastUltimateSpecialBeamCannon.ORIGIN_X[8] = new int[]{106, 116, 17, 17, 17, 17, 17, 18, 19, 20};
        BeastUltimateSpecialBeamCannon.ORIGIN_Y[8] = new int[]{103, 105, 69, 72, 58, 58, 58, 59, 60, 61};
    }

    private static int pt4FullscreenTransform() {
        return ((phase ^ 4) - 1 >>> 31 & face >> 31) << 1;
    }
}

