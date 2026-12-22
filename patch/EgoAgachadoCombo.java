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
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;

public final class EgoAgachadoCombo {
    public static final int SLOT = 12;
    private static final int[] PX = new int[]{13, 14, 16, 11, 133, 115, 118, 136, 27, 19, 20, 15, 13, 22, 26, 22, 24, 16, 26, 26, 26, 26, 26, 16};
    private static final int[] PY = new int[]{47, 51, 54, 62, 77, 77, 73, 72, 36, 45, 42, 47, 47, 48, 48, 48, 48, 48, 59, 57, 53, 49, 43, 48};
    private static final int[] DUR = new int[]{56, 56, 56, 56, 45, 45, 45, 45, 70, 70, 70, 70, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59, 59};
    private static final Image[] BALL_IMAGE = new Image[2];
    private static final Image[] EXPLOSION_IMAGE = new Image[12];
    private static final Shot[] SHOTS = new Shot[4];
    private static final Blast[] BLASTS = new Blast[4];
    private static c_0 owner;
    private static c_0 target;
    private static long comboStart;
    private static int direction;
    private static int teleX;
    private static int teleY;
    private static int startX;
    private static int lockedTargetY;
    private static boolean rushHit;
    private static Field stunField;

    private EgoAgachadoCombo() {
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        if (stringArray.length <= 12 || nArray.length <= 12 || nArray2.length <= 12 || nArray3.length <= 12 || nArray4.length <= 12) {
            throw new IllegalStateException("Ego combo arrays need 13 slots");
        }
        stringArray[12] = "AgachadoCombo";
        nArray[12] = PX.length;
        nArray2[12] = PX;
        nArray3[12] = PY;
        nArray4[12] = DUR;
    }

    public static synchronized long transition(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        if (c_02 == null || c_03 == null || n2 != 12) {
            return -1L;
        }
        if (owner == c_02 && comboStart == l3) {
            return -1L;
        }
        owner = c_02;
        target = c_03;
        comboStart = l3;
        int n3 = DH23Access.x(c_03) - DH23Access.x(c_02);
        direction = n3 == 0 ? 1 : (n3 < 0 ? -1 : 1);
        teleX = DH23Access.x(c_03) - direction * 40;
        teleY = DH23Access.ypos(c_02);
        startX = DH23Access.x(c_02);
        lockedTargetY = DH23Access.ypos(c_03);
        rushHit = false;
        for (int i = 0; i < 4; ++i) {
            EgoAgachadoCombo.SHOTS[i] = null;
            EgoAgachadoCombo.BLASTS[i] = null;
        }
        return -1L;
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        int n3;
        int n4;
        float f;
        if (n2 != 12 || c_02 != owner || c_03 != target) {
            return;
        }
        int n5 = (int)Math.max(0L, l2 - l3);
        if (n5 >= 112 && n5 < 224) {
            EgoFlight.put(c_02, teleX, teleY);
        } else if (n5 >= 224 && n5 < 404) {
            f = (float)(n5 - 224) / 180.0f;
            n4 = DH23Access.x(c_03) - direction * 13;
            EgoFlight.put(c_02, teleX + (int)((float)(n4 - teleX) * f), teleY);
        } else if (n5 >= 404 && n5 <= 550) {
            EgoFlight.put(c_02, DH23Access.x(c_03) - direction * 13, teleY);
        } else if (n5 >= 684 && n5 < 1392) {
            f = Math.min(1.0f, (float)(n5 - 684) / 130.0f);
            n4 = DH23Access.x(c_03) - direction * 13;
            int n6 = DH23Access.x(c_03) - direction * 65;
            EgoFlight.put(c_02, n4 + (int)((float)(n6 - n4) * f), teleY);
        }
        if (rushHit && n5 < 1350 && DH23Access.hp(c_03) > 0L && (n3 = DH23Access.ypos(c_03)) > lockedTargetY - 50) {
            EgoFlight.put(c_03, DH23Access.x(c_03), lockedTargetY - 50);
        }
        for (int i = 0; i < SHOTS.length; ++i) {
            Shot shot = SHOTS[i];
            if (shot == null || !shot.active) continue;
            long l4 = Math.max(0L, Math.min(100L, l2 - shot.lastTick));
            shot.lastTick = l2;
            float f2 = shot.x;
            float f3 = shot.y;
            shot.x += shot.vx * (float)l4 / 1000.0f;
            shot.y += shot.vy * (float)l4 / 1000.0f;
            float f4 = DH23Access.x(c_03);
            float f5 = DH23Access.ypos(c_03) - 27;
            float f6 = shot.x - f2;
            float f7 = shot.y - f3;
            float f8 = f6 * f6 + f7 * f7;
            float f9 = f8 < 0.01f ? 0.0f : ((f4 - f2) * f6 + (f5 - f3) * f7) / f8;
            f9 = Math.max(0.0f, Math.min(1.0f, f9));
            float f10 = f2 + f9 * f6;
            float f11 = f3 + f9 * f7;
            if (c_03 != null && DH23Access.hp(c_03) > 0L && Math.abs(f10 - f4) < 15.0f && Math.abs(f11 - f5) < 25.0f) {
                shot.active = false;
                DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
                Blast blast = new Blast();
                blast.x = DH23Access.x(c_03);
                blast.y = DH23Access.ypos(c_03) - 27;
                blast.at = l2;
                EgoAgachadoCombo.BLASTS[i] = blast;
            }
            if (l2 - comboStart <= 1700L) continue;
            shot.active = false;
        }
    }

    public static synchronized void onFrameEnd(c_0 c_02, c_0 c_03, int n2, int n3, long l2) {
        int n4;
        if (EgoLightCombat.currentMoveForTest() != 12 || c_02 != owner || c_03 != target) {
            return;
        }
        if (n3 == 9 && !rushHit && DH23Access.hp(c_03) > 0L && Math.abs(DH23Access.x(c_03) - DH23Access.x(c_02)) <= 54 && Math.abs(DH23Access.ypos(c_03) - DH23Access.ypos(c_02)) <= 52) {
            rushHit = true;
            lockedTargetY = DH23Access.ypos(c_03);
            DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
            if (DH23Access.hp(c_03) <= 0L) {
                return;
            }
            EgoFlight.put(c_03, DH23Access.x(c_03), lockedTargetY - 50);
            EgoAgachadoCombo.stun(c_03, l2 + 2000L);
        }
        if (n3 >= 18 && n3 <= 21 && SHOTS[n4 = n3 - 18] == null) {
            EgoAgachadoCombo.spawn(n4, c_02, c_03, l2);
        }
    }

    private static void spawn(int n2, c_0 c_02, c_0 c_03, long l2) {
        Shot shot = new Shot();
        shot.x = DH23Access.x(c_02) + direction * 25;
        shot.y = DH23Access.ypos(c_02) - 42;
        int n3 = DH23Access.x(c_03);
        int n4 = DH23Access.ypos(c_03) - 27;
        double d2 = (float)n3 - shot.x;
        double d3 = (float)n4 - shot.y;
        double d4 = Math.max(1.0, Math.sqrt(d2 * d2 + d3 * d3));
        shot.vx = (float)(800.0 * d2 / d4);
        shot.vy = (float)(800.0 * d3 / d4);
        shot.lastTick = l2;
        shot.active = true;
        EgoAgachadoCombo.SHOTS[n2] = shot;
    }

    private static void stun(c_0 c_02, long l2) {
        try {
            if (stunField == null) {
                stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
                stunField.setAccessible(true);
            }
            if (stunField.getLong(c_02) < l2) {
                stunField.setLong(c_02, l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Image load(Image[] imageArray, int n2, String string) {
        if (imageArray[n2] == null) {
            try {
                imageArray[n2] = Image.createImage((String)("/x1/ego_light/" + string + "_" + (n2 < 10 ? "00" : "0") + n2 + ".png"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return imageArray[n2];
    }

    public static synchronized void draw(c_0 c_02, q_0 q_02) {
        if (c_02 == null || c_02 != owner || q_02 == null) {
            return;
        }
        try {
            Object object;
            int n2;
            long l2 = System.currentTimeMillis();
            for (n2 = 0; n2 < SHOTS.length; ++n2) {
                Image image;
                object = SHOTS[n2];
                if (object == null || !((Shot)object).active || l2 - comboStart > 1700L || (image = EgoAgachadoCombo.load(BALL_IMAGE, n2 & 1, "Amarelo_2")) == null) continue;
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), direction < 0 ? 2 : 0, (int)((Shot)object).x - (direction > 0 ? 7 : image.getWidth() - 7), (int)((Shot)object).y - 13, 20);
            }
            for (n2 = 0; n2 < BLASTS.length; ++n2) {
                Image image;
                int n3;
                object = BLASTS[n2];
                if (object == null || (n3 = (int)((l2 - ((Blast)object).at) * 22L / 1000L)) < 0 || n3 >= 12 || (image = EgoAgachadoCombo.load(EXPLOSION_IMAGE, n3, "Explosao1")) == null) continue;
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 0, ((Blast)object).x - 45, ((Blast)object).y - 46, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        direction = 1;
    }

    private static final class Shot {
        float x;
        float y;
        float vx;
        float vy;
        long lastTick;
        boolean active;

        private Shot() {
        }
    }

    private static final class Blast {
        int x;
        int y;
        long at;

        private Blast() {
        }
    }
}

