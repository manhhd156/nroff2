/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ai_0;
import a.bP;
import a.ba;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import patch.BeastHitKillHud;
import patch.BeastIntro;
import patch.BeastKiEnergy;
import patch.BeastSkillFourCombat;
import patch.BeastSkillSevenCombat;
import patch.DH23Access;
import patch.GohanBeastWorldBoss;
import patch.OfflineZone;

public final class BeastStatusHud {
    private static final int MAP = 213;
    private static final long MAX_HP = 4000000000L;
    private static final int WIDTH = 170;
    private static final int HP_Y = 23;
    private static final int KI_Y = 38;
    private static Field actorField;

    private BeastStatusHud() {
    }

    private static c_0 beast() {
        try {
            if (actorField == null) {
                actorField = GohanBeastWorldBoss.class.getDeclaredField("bossActor");
                actorField.setAccessible(true);
            }
            return (c_0)actorField.get(null);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static int clamp(int n2, int n3) {
        return Math.max(0, Math.min(n2, n3));
    }

    private static void block(q_0 q_02, int n2, int n3, int n4, int n5, int n6) {
        if (n4 > 0 && n5 > 0) {
            q_02.a(n2, n3, n4, n5, n6);
        }
    }

    private static void outline(q_0 q_02, int n2, int n3, int n4, int n5, int n6, int n7) {
        BeastStatusHud.block(q_02, n2, n3, n4, n5, n6);
        BeastStatusHud.block(q_02, n2 + 1, n3 + 1, n4 - 2, n5 - 2, n7);
    }

    private static void health(q_0 q_02, int n2, int n3, long l2) {
        int n4 = n3 - 6;
        BeastStatusHud.block(q_02, n2 - 2, 25, n3 + 4, 11, 1839144);
        BeastStatusHud.outline(q_02, n2 - 1, 23, n3 + 2, 12, 3545929, 11433676);
        BeastStatusHud.outline(q_02, n2 + 1, 25, n3 - 2, 8, 5451875, 1446431);
        BeastStatusHud.block(q_02, n2 - 4, 28, 3, 3, 5846636);
        BeastStatusHud.block(q_02, n2 + n3 + 1, 28, 3, 3, 5846636);
        long l3 = Math.max(0L, Math.min(8000000000L, l2));
        int n5 = (int)(l3 * (long)n4 / 8000000000L);
        if (n5 > 0) {
            BeastStatusHud.block(q_02, n2 + 3, 26, n5, 1, 0xFFFFFF);
            BeastStatusHud.block(q_02, n2 + 3, 27, n5, 2, 0xFAFAFF);
            BeastStatusHud.block(q_02, n2 + 3, 29, n5, 2, 14408427);
        }
        for (int i = 1; i < 9; ++i) {
            int n6 = n2 + 3 + n4 * i / 9;
            BeastStatusHud.block(q_02, n6, 26, 1, 5, 7033982);
        }
        BeastStatusHud.block(q_02, n2 + 2, 25, n3 - 4, 1, 14395120);
    }

    private static void energy(q_0 q_02, int n2, int n3, int n4, int n5) {
        BeastStatusHud.outline(q_02, n2, 38, n3, 8, 8378350, 597037);
        int n6 = n2 + 2;
        int n7 = n2 + n3 - 2;
        int n8 = n7 - n6;
        int n9 = BeastStatusHud.clamp(n5 <= 0 ? 0 : n4 * n8 / n5, n8);
        BeastStatusHud.block(q_02, n6, 40, n8, 4, 733250);
        if (n9 > 0) {
            BeastStatusHud.block(q_02, n6, 40, n9, 1, 0xD3FFFF);
            BeastStatusHud.block(q_02, n6, 41, n9, 2, 3657708);
            BeastStatusHud.block(q_02, n6, 43, n9, 1, 817832);
        }
        for (int i = 1; i < 7; ++i) {
            int n10 = n6 + n8 * i / 7;
            BeastStatusHud.block(q_02, n10, 40, 1, 4, 598317);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void paintTop(q_0 q_02) {
        BeastSkillSevenCombat.renderForeground(q_02);
        BeastSkillFourCombat.renderForeground(q_02);
        if (q_02 == null) {
            return;
        }
        try {
            if (ba.pU != 213 || !GohanBeastWorldBoss.isAlive() || GohanBeastWorldBoss.currentZone() != OfflineZone.current()) {
                return;
            }
            c_0 c_02 = BeastStatusHud.beast();
            if (c_02 == null || !DH23Access.alive(c_02) || !BeastIntro.readyForChase(c_02)) {
                return;
            }
            int n2 = ai_0.jZ;
            if (n2 <= 0) {
                return;
            }
            int n3 = Math.min(170, Math.max(65, n2 - 24));
            int n4 = q_02.i();
            int n5 = q_02.j();
            if (n4 != 0 || n5 != 0) {
                q_02.e(-n4, -n5);
            }
            try {
                int n6 = (n2 - n3) / 2;
                BeastStatusHud.health(q_02, n6, n3, DH23Access.hp(c_02));
                int n7 = BeastKiEnergy.maximumKi();
                int n8 = BeastKiEnergy.currentKi();
                int n9 = n3 - n3 / 2;
                int n10 = n6 + n3 / 2;
                BeastStatusHud.energy(q_02, n10 + 35, n9 - 35, n8, n7);
                BeastHitKillHud.paint(q_02, n10 + 35);
                if (bP.c != null) {
                    bP.c.a(q_02, "GOHAN BEAST", n2 / 2, 7, 2);
                }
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

