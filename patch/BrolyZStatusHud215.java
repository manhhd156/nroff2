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
import javax.microedition.lcdui.Image;
import patch.BrolyZIntro215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;
import patch.OfflineZone;

public final class BrolyZStatusHud215 {
    private static final long MAX_HP = 10000000000L;
    private static final int HUD_WIDTH = 210;
    private static final int TOP = 2;
    private static final int HP_OFFSET_X = 31;
    private static final int HP_OFFSET_Y = 16;
    private static final int HP_WIDTH = 163;
    private static final int HP_HEIGHT = 7;
    private static final int KI_OFFSET_X = 37;
    private static final int KI_OFFSET_Y = 31;
    private static final int KI_WIDTH = 129;
    private static final int KI_HEIGHT = 4;
    private static Image shenronFrame;

    private BrolyZStatusHud215() {
    }

    static int hpFill(long l2, int n2) {
        long l3 = Math.max(0L, Math.min(10000000000L, l2));
        return (int)(l3 * (long)n2 / 10000000000L);
    }

    static int kiFill(int n2, int n3, int n4) {
        return n3 <= 0 ? 0 : (int)((long)Math.max(0, Math.min(n3, n2)) * (long)n4 / (long)n3);
    }

    private static void rect(q_0 q_02, int n2, int n3, int n4, int n5, int n6) {
        if (n4 > 0 && n5 > 0) {
            q_02.a(n2, n3, n4, n5, n6);
        }
    }

    private static Image decoration() {
        if (shenronFrame == null) {
            try {
                shenronFrame = Image.createImage((String)"/brolyz215/hud/shenron_frame.png");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return shenronFrame;
    }

    private static void drawHp(q_0 q_02, int n2, int n3, long l2) {
        int n4 = n2 + 31;
        int n5 = n3 + 16;
        int n6 = BrolyZStatusHud215.hpFill(l2, 163);
        BrolyZStatusHud215.rect(q_02, n4, n5, 163, 7, 528395);
        if (n6 > 0) {
            BrolyZStatusHud215.rect(q_02, n4, n5, n6, 1, 13172622);
            BrolyZStatusHud215.rect(q_02, n4, n5 + 1, n6, 1, 8189282);
            BrolyZStatusHud215.rect(q_02, n4, n5 + 2, n6, 2, 3196985);
            BrolyZStatusHud215.rect(q_02, n4, n5 + 4, n6, 2, 1613617);
            BrolyZStatusHud215.rect(q_02, n4, n5 + 6, n6, 1, 680227);
            if (n6 > 4) {
                BrolyZStatusHud215.rect(q_02, n4 + n6 - 2, n5 + 1, 1, 4, 12517274);
            }
        }
        for (int i = 1; i < 9; ++i) {
            int n7 = n4 + 163 * i / 9;
            BrolyZStatusHud215.rect(q_02, n7, n5 + 1, 1, 6, 335119);
            BrolyZStatusHud215.rect(q_02, n7 + 1, n5 + 1, 1, 1, 14990690);
        }
    }

    private static void drawKi(q_0 q_02, int n2, int n3, int n4, int n5) {
        int n6 = n2 + 37;
        int n7 = n3 + 31;
        int n8 = BrolyZStatusHud215.kiFill(n4, n5, 129);
        BrolyZStatusHud215.rect(q_02, n6, n7, 129, 4, 463900);
        if (n8 > 0) {
            BrolyZStatusHud215.rect(q_02, n6, n7, n8, 1, 0xCCFFFF);
            BrolyZStatusHud215.rect(q_02, n6, n7 + 1, n8, 1, 6680053);
            BrolyZStatusHud215.rect(q_02, n6, n7 + 2, n8, 1, 1818334);
            BrolyZStatusHud215.rect(q_02, n6, n7 + 3, n8, 1, 555417);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void paintTop(q_0 q_02) {
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        try {
            if (OfflineZone.current() != 0 || !BrolyZIntro215.isFinished()) {
                return;
            }
            c_0 c_02 = BrolyZWorldBoss215.actorForHud();
            if (c_02 == null || !DH23Access.alive(c_02) || DH23Access.hp(c_02) <= 0L) {
                return;
            }
            int n2 = ai_0.jZ;
            if (n2 < 210 || ai_0.ka < 48) {
                return;
            }
            Image image = BrolyZStatusHud215.decoration();
            if (image == null) {
                return;
            }
            int n3 = (n2 - 210) / 2;
            int n4 = q_02.i();
            int n5 = q_02.j();
            try {
                if (n4 != 0 || n5 != 0) {
                    q_02.e(-n4, -n5);
                }
                BrolyZStatusHud215.drawHp(q_02, n3, 2, DH23Access.hp(c_02));
                BrolyZStatusHud215.drawKi(q_02, n3, 2, BrolyZKiEnergy215.currentKi(), BrolyZKiEnergy215.maximumKi());
                q_02.a(image, n3, 2, 20);
            }
            finally {
                if (n4 != 0 || n5 != 0) {
                    q_02.e(n4, n5);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

