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
import patch.DH23Access;
import patch.EgoFlight;

public final class BeastSkillTwoNearFix {
    private static final String ROOT = "/x1/beast_intro/skill2/effects/Gohan_Beast/";
    private static final int[] EFFECT_PX = new int[]{56, 59, 58, 61};
    private static final int[] EFFECT_PY = new int[]{83, 87, 83, 46};
    private static final Image[] EFFECT = new Image[4];
    private static long effectStarted;
    private static int effectX;
    private static int effectY;
    private static int effectFace;
    private static final int[] GRAB_X;
    private static final int[] GRAB_Y;
    private static final int[] SPIN_X;
    private static final int[] SPIN_Y;

    private BeastSkillTwoNearFix() {
    }

    public static synchronized void reset() {
        effectStarted = 0L;
    }

    private static int clampX(int n2) {
        int n3 = ba.pM > 85 ? ba.pM - 35 : 1920;
        return Math.max(35, Math.min(n3, n2));
    }

    private static void place(c_0 c_02, int n2, int n3) {
        EgoFlight.put(c_02, BeastSkillTwoNearFix.clampX(n2), Math.max(25, n3));
    }

    public static synchronized void anchor(long l2, c_0 c_02, c_0 c_03, int n2, int n3, int n4, int n5, boolean bl2) {
        int n6;
        int n7;
        if (!bl2 || c_02 == null || c_03 == null || !DH23Access.alive(c_03)) {
            return;
        }
        int n8 = DH23Access.x(c_02);
        if (n2 == 2 && n3 >= 0 && n3 < GRAB_X.length) {
            n7 = GRAB_X[n3];
            n6 = GRAB_Y[n3];
        } else if (n2 == 3 && n3 >= 0 && n3 < SPIN_X.length) {
            int n9 = (n3 + 1) % SPIN_X.length;
            long l3 = l2 * 15L % 1000L;
            n7 = SPIN_X[n3] + (int)((long)(SPIN_X[n9] - SPIN_X[n3]) * l3 / 1000L);
            n6 = SPIN_Y[n3] + (int)((long)(SPIN_Y[n9] - SPIN_Y[n3]) * l3 / 1000L);
        } else if (n2 == 4 && n3 == 0) {
            n7 = SPIN_X[0];
            n6 = SPIN_Y[0];
        } else {
            return;
        }
        BeastSkillTwoNearFix.place(c_03, n8 + n4 * n7, n5 - n6);
    }

    public static synchronized void onEvent(int n2, int n3, long l2, c_0 c_02, boolean bl2, int n4) {
        if (n2 != 4 || n3 != 1 || !bl2 || c_02 == null) {
            return;
        }
        effectStarted = l2;
        effectFace = n4;
        effectX = DH23Access.x(c_02) + (n4 < 0 ? 24 : -24);
        effectY = DH23Access.ypos(c_02) - 62;
    }

    private static Image image(int n2) throws Exception {
        if (EFFECT[n2] == null) {
            String string = n2 < 10 ? "00" + n2 : "0" + n2;
            BeastSkillTwoNearFix.EFFECT[n2] = Image.createImage((String)("/x1/beast_intro/skill2/effects/Gohan_Beast/frame_" + string + ".png"));
        }
        return EFFECT[n2];
    }

    public static synchronized void render(Object object) {
        if (effectStarted == 0L) {
            return;
        }
        long l2 = System.currentTimeMillis() - effectStarted;
        if (l2 < 0L || l2 >= 267L) {
            return;
        }
        int n2 = (int)Math.min(3L, l2 * 15L / 1000L);
        try {
            Image image = BeastSkillTwoNearFix.image(n2);
            int n3 = image.getWidth();
            int n4 = image.getHeight();
            int n5 = effectX - (effectFace < 0 ? n3 - EFFECT_PX[n2] : EFFECT_PX[n2]);
            int n6 = effectY - EFFECT_PY[n2];
            ((q_0)object).a(image, 0, 0, n3, n4, effectFace < 0 ? 2 : 0, n5, n6, 20);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static int[] spinAnchorForTest(int n2, long l2) {
        int n3 = (n2 + 1) % 4;
        long l3 = l2 * 15L % 1000L;
        return new int[]{SPIN_X[n2] + (int)((long)(SPIN_X[n3] - SPIN_X[n2]) * l3 / 1000L), SPIN_Y[n2] + (int)((long)(SPIN_Y[n3] - SPIN_Y[n2]) * l3 / 1000L)};
    }

    static {
        GRAB_X = new int[]{18, 16, 12, 7, 0};
        GRAB_Y = new int[]{32, 32, 31, 30, 30};
        SPIN_X = new int[]{0, 18, 2, -16};
        SPIN_Y = new int[]{30, 48, 72, 26};
    }
}

