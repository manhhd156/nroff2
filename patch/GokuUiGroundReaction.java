/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.GokuUiBossBridge;
import patch.GokuUiHeavyCombat;
import patch.GokuUiLightCombat;
import patch.GokuUiMediumCombat;
import patch.GokuUiSpecialCombat;
import patch.GokuUiUltimateCombat;
import patch.GokuUiZIntro;

public final class GokuUiGroundReaction {
    private static c_0 owner;
    private static c_0 attacker;
    private static boolean active;
    private static int pose;
    private static long enteredAt;
    private static long pausedAt;
    private static long lastNativeHit;
    private static int quietTicks;
    private static int initialAction;
    private static int facing;
    private static c_0 observedBoss;
    private static long observedHp;
    private static final Image[] SPRITES;
    private static final String[] PATH;
    private static final int[] WIDTH;
    private static final int[] HEIGHT;
    private static final int[] PIVOT_X;

    private GokuUiGroundReaction() {
    }

    private static boolean eligible(c_0 c_02) {
        if (c_02 == null || !GokuUiBossBridge.isBossActor(c_02)) {
            return false;
        }
        if (DH23Access.hp(c_02) <= 0L || !GokuUiLightCombat.groundReady(c_02) || GokuUiUltimateCombat.active() || GokuUiSpecialCombat.ownsTurn() || GokuUiZIntro.isLocked()) {
            return false;
        }
        if (GokuUiLightCombat.activeKindForTest() >= 0) {
            return true;
        }
        if (GokuUiMediumCombat.ownsTurn() && GokuUiMediumCombat.activeMoveForTest() >= 0) {
            return true;
        }
        return GokuUiHeavyCombat.ownsTurn() && GokuUiHeavyCombat.activeMoveForTest() >= 0;
    }

    private static boolean beginReaction(c_0 c_02, long l2) {
        if (!GokuUiGroundReaction.eligible(c_02)) {
            return false;
        }
        c_0 c_03 = DH23Access.player();
        if (c_03 == null || c_03 == c_02 || DH23Access.hp(c_03) <= 0L) {
            return false;
        }
        owner = c_02;
        attacker = c_03;
        int n2 = DH23Access.random(10);
        if (n2 < 0) {
            n2 = -n2;
        }
        pose = (n2 %= 10) == 0 ? 0 : (n2 <= 5 ? 1 : 2);
        pausedAt = lastNativeHit = l2;
        enteredAt = lastNativeHit;
        initialAction = c_03.gokuUiCombatAnim();
        facing = DH23Access.x(c_03) >= DH23Access.x(c_02) ? 1 : -1;
        quietTicks = 0;
        active = true;
        return true;
    }

    public static boolean nativeIncoming(c_0 c_02, long l2, long l3) {
        if (l2 <= 0L && l3 <= 0L) {
            return false;
        }
        long l4 = System.currentTimeMillis();
        if (active && c_02 == owner) {
            lastNativeHit = l4;
            quietTicks = 0;
            return pose == 0;
        }
        if (!GokuUiGroundReaction.beginReaction(c_02, l4)) {
            return false;
        }
        observedBoss = c_02;
        observedHp = DH23Access.hp(c_02);
        return pose == 0;
    }

    public static void observeHp(c_0 c_02, long l2) {
        if (c_02 == null || !GokuUiBossBridge.isBossActor(c_02)) {
            return;
        }
        long l3 = DH23Access.hp(c_02);
        if (observedBoss != c_02) {
            observedBoss = c_02;
            observedHp = l3;
            return;
        }
        if (observedHp < 0L) {
            observedHp = l3;
            return;
        }
        if (l3 < observedHp && l3 > 0L) {
            if (active && owner == c_02) {
                lastNativeHit = l2;
                quietTicks = 0;
            } else {
                GokuUiGroundReaction.beginReaction(c_02, l2);
            }
            if (active && owner == c_02 && pose == 0) {
                DH23Access.setHp(c_02, observedHp);
                l3 = observedHp;
            }
        }
        observedHp = l3;
    }

    private static void finish(long l2) {
        long l3 = l2 - pausedAt;
        active = false;
        if (l3 < 0L) {
            l3 = 0L;
        }
        if (l3 > 0L) {
            GokuUiLightCombat.groundReactionShift(l3);
            GokuUiMediumCombat.groundReactionShift(l3);
            GokuUiHeavyCombat.groundReactionShift(l3);
        }
        attacker = null;
        owner = null;
    }

    public static boolean interceptTick(c_0 c_02, c_0 c_03, long l2) {
        boolean bl2;
        if (!active) {
            return false;
        }
        if (owner != c_02 || attacker == null || DH23Access.hp(c_02) <= 0L || DH23Access.hp(attacker) <= 0L) {
            GokuUiGroundReaction.finish(l2);
            return false;
        }
        if (l2 > lastNativeHit) {
            ++quietTicks;
        }
        long l3 = l2 - enteredAt;
        long l4 = l2 - lastNativeHit;
        int n2 = attacker.gokuUiCombatAnim();
        boolean bl3 = n2 != initialAction;
        boolean bl4 = bl2 = n2 == 0 || n2 == 1 || n2 == 23;
        if (l3 >= 180L && l4 >= 180L && (bl3 || bl2) || l3 >= 1800L) {
            GokuUiGroundReaction.finish(l2);
            return true;
        }
        return true;
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (!active || c_02 == null || q_02 == null || c_02 != owner) {
            return false;
        }
        try {
            Image image = SPRITES[pose];
            if (image == null) {
                GokuUiGroundReaction.SPRITES[GokuUiGroundReaction.pose] = image = Image.createImage((String)PATH[pose]);
            }
            int n2 = WIDTH[pose];
            int n3 = HEIGHT[pose];
            int n4 = DH23Access.x(c_02) - (facing < 0 ? n2 - PIVOT_X[pose] : PIVOT_X[pose]);
            int n5 = DH23Access.ypos(c_02) - n3;
            q_02.a(image, 0, 0, n2, n3, facing < 0 ? 2 : 0, n4, n5, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void reset() {
        active = false;
        owner = null;
        attacker = null;
        pausedAt = 0L;
        quietTicks = 0;
        observedBoss = null;
        observedHp = -1L;
    }

    public static int poseForTest() {
        return active ? pose : -1;
    }

    static {
        observedHp = -1L;
        SPRITES = new Image[3];
        PATH = new String[]{"/x1/gokuui_z/reaction/Defesa_Chao.png", "/x1/gokuui_z/reaction/Dano_Chao1.png", "/x1/gokuui_z/reaction/Dano_Chao2.png"};
        WIDTH = new int[]{29, 39, 34};
        HEIGHT = new int[]{55, 52, 50};
        PIVOT_X = new int[]{14, 23, 12};
    }
}

