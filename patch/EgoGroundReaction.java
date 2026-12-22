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
import patch.BeastReaction;
import patch.DH23Access;
import patch.EgoControlPause;
import patch.EgoHeavyCombat;
import patch.EgoIntro;
import patch.EgoLightCombat;
import patch.EgoMediumCombat;
import patch.OfflineZone;

public final class EgoGroundReaction {
    private static final String[] PATH = new String[]{"/x1/ego_reaction/Defesa_Chao.png", "/x1/ego_reaction/Dano_Chao1.png", "/x1/ego_reaction/Dano_Chao2.png"};
    private static final int[] WIDTH = new int[]{30, 37, 32};
    private static final int[] HEIGHT = new int[]{45, 44, 45};
    private static final int[] PIVOT_X = new int[]{12, 21, 12};
    private static final Image[] IMAGES = new Image[3];
    private static final long REACTION_MIN_MS = 180L;
    private static final long REACTION_MAX_MS = 1800L;
    private static c_0 owner;
    private static c_0 attacker;
    private static boolean active;
    private static int pose;
    private static int facing;
    private static int initialAction;
    private static long beganAt;
    private static long pausedAt;
    private static long lastNativeHit;
    private static c_0 observedBoss;
    private static long observedHp;

    private EgoGroundReaction() {
    }

    private static boolean isEgo(c_0 c_02) {
        return c_02 != null && ba.pU == 212 && OfflineZone.current() == 0 && DH23Access.z(c_02) == -30402 && DH23Access.hp(c_02) > 0L;
    }

    private static boolean eligible(c_0 c_02) {
        if (!EgoGroundReaction.isEgo(c_02) || EgoIntro.playing() || EgoControlPause.isPaused(c_02)) {
            return false;
        }
        if (EgoLightCombat.active(c_02)) {
            return EgoLightCombat.currentMoveForTest() != 5;
        }
        return EgoMediumCombat.active(c_02) || EgoHeavyCombat.active(c_02);
    }

    private static int choosePose(int n2) {
        int n3 = n2 % 10;
        if (n3 < 0) {
            n3 += 10;
        }
        return n3 == 0 ? 0 : (n3 <= 5 ? 1 : 2);
    }

    private static boolean begin(c_0 c_02, long l2) {
        if (!EgoGroundReaction.eligible(c_02)) {
            return false;
        }
        c_0 c_03 = DH23Access.player();
        if (c_03 == null || c_03 == c_02 || DH23Access.hp(c_03) <= 0L) {
            return false;
        }
        owner = c_02;
        attacker = c_03;
        pose = EgoGroundReaction.choosePose(DH23Access.random(10));
        facing = DH23Access.x(c_03) >= DH23Access.x(c_02) ? 1 : -1;
        initialAction = c_03.gokuUiCombatAnim();
        beganAt = l2;
        pausedAt = l2;
        lastNativeHit = l2;
        active = true;
        return true;
    }

    public static synchronized boolean nativeIncoming(c_0 c_02, long l2, long l3) {
        try {
            if (c_02 != null && DH23Access.z(c_02) == -30118) {
                return BeastReaction.nativeIncoming(c_02, l2, l3);
            }
            if (l2 <= 0L && l3 <= 0L) {
                return false;
            }
            long l4 = System.currentTimeMillis();
            if (active && c_02 == owner) {
                lastNativeHit = l4;
                return pose == 0;
            }
            if (!EgoGroundReaction.begin(c_02, l4)) {
                return false;
            }
            observedBoss = c_02;
            observedHp = DH23Access.hp(c_02);
            return pose == 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized void observeHp(c_0 c_02, long l2) {
        try {
            if (!EgoGroundReaction.isEgo(c_02)) {
                return;
            }
            long l3 = DH23Access.hp(c_02);
            if (observedBoss != c_02) {
                observedBoss = c_02;
                observedHp = l3;
                return;
            }
            if (observedHp >= 0L && l3 < observedHp && l3 > 0L) {
                if (active && owner == c_02) {
                    lastNativeHit = l2;
                } else {
                    EgoGroundReaction.begin(c_02, l2);
                }
                if (active && owner == c_02 && pose == 0) {
                    DH23Access.setHp(c_02, observedHp);
                    l3 = observedHp;
                }
            }
            observedHp = l3;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void syncHp(c_0 c_02) {
        try {
            if (EgoGroundReaction.isEgo(c_02)) {
                observedBoss = c_02;
                observedHp = DH23Access.hp(c_02);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void finish(long l2) {
        long l3 = l2 - pausedAt;
        active = false;
        owner = null;
        attacker = null;
        pausedAt = 0L;
        beganAt = 0L;
        if (l3 > 0L) {
            EgoControlPause.shiftReactionTimers(l3);
        }
    }

    public static synchronized void finishForControl(long l2) {
        if (active) {
            EgoGroundReaction.finish(l2);
        }
    }

    public static synchronized boolean interceptTick(c_0 c_02, c_0 c_03, long l2) {
        if (!active) {
            return false;
        }
        try {
            if (c_02 != owner || c_03 != attacker || !EgoGroundReaction.isEgo(c_02) || DH23Access.hp(c_03) <= 0L) {
                EgoGroundReaction.finish(l2);
                return false;
            }
            long l3 = l2 - beganAt;
            long l4 = l2 - lastNativeHit;
            int n2 = c_03.gokuUiCombatAnim();
            boolean bl2 = n2 != initialAction || n2 == 0 || n2 == 1 || n2 == 23;
            boolean bl3 = bl2;
            if (l3 >= 1800L || l3 >= 180L && l4 >= 180L && bl2) {
                EgoGroundReaction.finish(l2);
                return true;
            }
            return true;
        }
        catch (Throwable throwable) {
            EgoGroundReaction.finish(l2);
            return false;
        }
    }

    public static synchronized boolean render(c_0 c_02, q_0 q_02) {
        if (!active || c_02 != owner || q_02 == null) {
            return false;
        }
        try {
            Image image = IMAGES[pose];
            if (image == null) {
                EgoGroundReaction.IMAGES[EgoGroundReaction.pose] = image = Image.createImage((String)PATH[pose]);
            }
            int n2 = WIDTH[pose];
            int n3 = HEIGHT[pose];
            int n4 = PIVOT_X[pose];
            int n5 = DH23Access.x(c_02) - (facing < 0 ? n2 - n4 : n4);
            int n6 = DH23Access.ypos(c_02) - n3 + 1;
            q_02.a(image, 0, 0, n2, n3, facing < 0 ? 2 : 0, n5, n6, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized int poseForTest() {
        return active ? pose : -1;
    }

    public static synchronized void reset() {
        active = false;
        owner = null;
        attacker = null;
        beganAt = 0L;
        pausedAt = 0L;
        lastNativeHit = 0L;
        observedBoss = null;
        observedHp = -1L;
    }

    static {
        observedHp = -1L;
    }
}

