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
import patch.GokuMuiAnimSave;
import patch.GokuMuiControlPause;
import patch.GokuMuiWorldBoss;
import patch.GokuUiCloseRecovery;
import patch.GokuUiFlight;
import patch.GokuUiLightCombat;
import patch.GokuUiSpecialRecovery;
import patch.GokuUiStuckRecovery;
import patch.GokuUiTeleportHit;
import patch.GokuUiUltimateClock;
import patch.GokuUiZIntro;
import patch.MuiBossLoot;

public final class GokuUiBossBridge {
    public static final int ID = -30119;
    private static c_0 actor;
    private static boolean placed;
    private static Image idle;
    private static Image[] dashStart;
    private static Image[] dash;
    private static final int[] START_W;
    private static final int[] START_H;
    private static final int[] START_PX;
    private static final int[] START_PY;
    private static final int[] DASH_W;
    private static final int[] DASH_H;
    private static final int[] DASH_PX;
    private static final int[] DASH_PY;
    private static final int IDLE = 0;
    private static final int DASH_START = 1;
    private static final int DASHING = 2;
    private static final int JUMPING = 3;
    private static final int LANDING = 4;
    private static final int TELEPORT = 5;
    private static Image[] teleportImages;
    private static final int[] TP_W;
    private static final int[] TP_H;
    private static final int[] TP_PX;
    private static final int[] TP_PY;
    private static final long TP_TOTAL_MS = 500L;
    private static final long TP_WARP_MS = 222L;
    private static int tpTargetX;
    private static int tpTargetY;
    private static boolean tpWarped;
    private static long tpCooldownUntil;
    private static Image[] jumpImages;
    private static Image[] landImages;
    private static final int[] JUMP_W;
    private static final int[] JUMP_H;
    private static final int[] JUMP_PX;
    private static final int[] JUMP_PY;
    private static final int[] LAND_W;
    private static final int[] LAND_H;
    private static final int[] LAND_PX;
    private static final int[] LAND_PY;
    private static final int JUMP_SPEED_Y = 420;
    private static final int JUMP_SPEED_X = 310;
    private static final int DROP_STEP = 4;
    private static int jumpGoalX;
    private static int jumpGoalY;
    private static int jumpApexY;
    private static int jumpStage;
    private static int jumpLaunchX;
    private static int jumpSafeX;
    private static int jumpSafeY;
    private static boolean jumpNeedsLanding;
    private static long jumpTime;
    private static long jumpCarry;
    private static final int JUMP_BACKOFF = 0;
    private static final int JUMP_ASCEND = 1;
    private static final int JUMP_ACROSS = 2;
    private static final int JUMP_DESCEND = 3;
    private static int phase;
    private static int direction;
    private static long phaseTime;
    private static long lastTick;
    private static long blockedUntil;
    private static long travelAccumulator;
    private static final int STOP_DISTANCE = 40;
    private static final int RESTART_DISTANCE = 85;
    private static final int DASH_SPEED = 310;

    private GokuUiBossBridge() {
    }

    public static boolean ready() {
        return GokuUiZIntro.introCompleted();
    }

    public static boolean activated() {
        return GokuUiBossBridge.ready() || GokuMuiWorldBoss.isAlive();
    }

    public static boolean isBossActor(c_0 c_02) {
        try {
            return c_02 != null && DH23Access.z(c_02) == -30119;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void align(c_0 c_02) {
        if (GokuMuiAnimSave.keepNativeLocation(c_02)) {
            return;
        }
        if (c_02 == null || !GokuUiBossBridge.ready() || !GokuUiBossBridge.isBossActor(c_02) || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        int n2 = GokuUiZIntro.spawnX();
        int n3 = GokuUiZIntro.spawnY();
        c_02.var_int_p = n2;
        c_02.var_int_q = n3;
        c_02.var_int_g = n2;
        c_02.var_int_h = n3;
    }

    private static void attach(c_0 c_02) {
        if (!GokuUiBossBridge.isBossActor(c_02) || !GokuUiBossBridge.ready()) {
            GokuMuiAnimSave.onAttach(c_02);
            return;
        }
        if (actor != c_02) {
            actor = c_02;
            GokuUiFlight.reset();
            placed = false;
            phase = 0;
            phaseTime = 0L;
            lastTick = 0L;
            blockedUntil = 0L;
            travelAccumulator = 0L;
            jumpCarry = 0L;
            tpWarped = false;
            tpCooldownUntil = 0L;
        }
        if (!placed) {
            GokuUiBossBridge.align(c_02);
            DH23Access.setName(c_02, "Goku Matered UI");
            c_02.var_int_w = 1;
            placed = true;
        }
        GokuMuiAnimSave.onAttach(c_02);
        GokuMuiControlPause.bind(c_02);
    }

    public static void onNativeSpawn(c_0 c_02) {
        GokuUiUltimateClock.observe(c_02, System.currentTimeMillis());
        if (!GokuUiBossBridge.ready() || !GokuUiBossBridge.isBossActor(c_02)) {
            return;
        }
        try {
            GokuUiBossBridge.attach(c_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void observeActor(Object object) {
        if (!(object instanceof c_0)) {
            actor = null;
            placed = false;
            phase = 0;
            lastTick = 0L;
            return;
        }
        try {
            GokuUiBossBridge.attach((c_0)object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean skipNativeActor(boolean bl2, c_0 c_02) {
        if (GokuUiBossBridge.isBossActor(c_02)) {
            try {
                GokuUiBossBridge.attach(c_02);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return true;
        }
        return bl2;
    }

    public static void tick() {
        GokuMuiWorldBoss.tick();
        if (!GokuUiBossBridge.ready()) {
            GokuMuiAnimSave.capture(false);
            return;
        }
        try {
            GokuUiBossBridge.chaseTick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        GokuMuiAnimSave.capture(false);
    }

    public static boolean allowed(int n2) {
        if (n2 != 211 || !GokuUiBossBridge.ready()) {
            return false;
        }
        try {
            return GokuMuiWorldBoss.allowed(-30119, n2) == 1;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean hasActor() {
        try {
            return GokuUiBossBridge.ready() && GokuUiBossBridge.isBossActor(actor) && DH23Access.hp(actor) > 0L;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean renderBoss(c_0 c_02, q_0 q_02) {
        if (q_02 == null || !GokuUiBossBridge.isBossActor(c_02)) {
            return false;
        }
        if (!GokuUiBossBridge.ready() || DH23Access.hp(c_02) <= 0L) {
            return true;
        }
        try {
            GokuUiBossBridge.attach(c_02);
            if (GokuMuiControlPause.render(c_02, q_02)) {
                return true;
            }
            if (GokuUiLightCombat.render(c_02, q_02)) {
                return true;
            }
            if (GokuUiFlight.render(c_02, q_02)) {
                return true;
            }
            if (phase == 1) {
                long l2 = System.currentTimeMillis() - phaseTime;
                int n2 = (int)(l2 * 18L / 1000L);
                if (n2 < 0) {
                    n2 = 0;
                }
                if (n2 > 3) {
                    n2 = 3;
                }
                if (dashStart[n2] == null) {
                    GokuUiBossBridge.dashStart[n2] = Image.createImage((String)("/x1/gokuui_z/move/Dash_Start_0" + n2 + ".png"));
                }
                GokuUiBossBridge.drawMove(q_02, dashStart[n2], START_W[n2], START_H[n2], START_PX[n2], START_PY[n2], c_02);
            } else if (phase == 2) {
                int n3 = (int)((System.currentTimeMillis() - phaseTime) * 15L / 1000L % 2L);
                if (n3 < 0) {
                    n3 = 0;
                }
                if (dash[n3] == null) {
                    GokuUiBossBridge.dash[n3] = Image.createImage((String)("/x1/gokuui_z/move/Dash_0" + n3 + ".png"));
                }
                GokuUiBossBridge.drawMove(q_02, dash[n3], DASH_W[n3], DASH_H[n3], DASH_PX[n3], DASH_PY[n3] + 15, c_02);
            } else if (phase == 5) {
                int n4 = (int)((System.currentTimeMillis() - phaseTime) * 18L / 1000L);
                if (n4 < 0) {
                    n4 = 0;
                }
                if (n4 > 8) {
                    n4 = 8;
                }
                if (teleportImages[n4] == null) {
                    GokuUiBossBridge.teleportImages[n4] = Image.createImage((String)("/x1/gokuui_z/move/Teletransporte_Chao_0" + (n4 + 1) + ".png"));
                }
                GokuUiBossBridge.drawMove(q_02, teleportImages[n4], TP_W[n4], TP_H[n4], TP_PX[n4], TP_PY[n4], c_02);
            } else if (phase == 3) {
                int n5 = (int)((System.currentTimeMillis() - phaseTime) * 12L / 1000L);
                if (n5 < 0) {
                    n5 = 0;
                }
                if (n5 > 3) {
                    n5 = 3;
                }
                if (jumpImages[n5] == null) {
                    GokuUiBossBridge.jumpImages[n5] = Image.createImage((String)("/x1/gokuui_z/move/Pulando_0" + n5 + ".png"));
                }
                GokuUiBossBridge.drawMove(q_02, jumpImages[n5], JUMP_W[n5], JUMP_H[n5], JUMP_PX[n5], JUMP_PY[n5], c_02);
            } else if (phase == 4) {
                int n6 = (int)((System.currentTimeMillis() - phaseTime) * 8L / 1000L);
                if (n6 < 0) {
                    n6 = 0;
                }
                if (n6 > 1) {
                    n6 = 1;
                }
                if (landImages[n6] == null) {
                    GokuUiBossBridge.landImages[n6] = Image.createImage((String)("/x1/gokuui_z/move/CaidoAposPulo_0" + n6 + ".png"));
                }
                GokuUiBossBridge.drawMove(q_02, landImages[n6], LAND_W[n6], LAND_H[n6], LAND_PX[n6], LAND_PY[n6], c_02);
            } else {
                if (idle == null) {
                    idle = Image.createImage((String)"/x1/gokuui_z/Parado.png");
                }
                int n7 = (int)(System.currentTimeMillis() / 500L % 4L);
                q_02.a(idle, n7 * 100, 0, 100, 100, 0, c_02.var_int_p - 50, c_02.var_int_q - 90, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    private static void drawMove(q_0 q_02, Image image, int n2, int n3, int n4, int n5, c_0 c_02) {
        boolean bl2 = direction < 0;
        int n6 = c_02.var_int_p - (bl2 ? n2 - n4 : n4);
        q_02.a(image, 0, 0, n2, n3, bl2 ? 2 : 0, n6, c_02.var_int_q - n5, 20);
    }

    private static boolean solid(int n2, int n3) {
        try {
            if (n2 < 0 || n2 >= ba.pM || n3 < 0 || n3 >= ba.pN) {
                return true;
            }
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static boolean bodyClear(int n2, int n3) {
        for (int i = -8; i <= 8; i += 4) {
            for (int j = 1; j <= 65; j += 4) {
                if (!GokuUiBossBridge.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return true;
    }

    private static int tileSize() {
        try {
            int n2 = ba.aA & 0xFF;
            return n2 >= 8 && n2 <= 64 ? n2 : 24;
        }
        catch (Throwable throwable) {
            return 24;
        }
    }

    private static int floorAt(int n2, int n3, int n4, int n5) {
        int n6;
        int n7 = GokuUiBossBridge.tileSize();
        if (n7 == 0 || n2 < 55 || n2 > ba.pM - 55) {
            return -1;
        }
        int n8 = -1;
        int n9 = 999999;
        int n10 = (n3 - n4) / n7 - 1;
        int n11 = (n3 + n5) / n7 + 1;
        if (n10 < 3) {
            n10 = 3;
        }
        if (n11 > (n6 = ba.pN / n7 - 3)) {
            n11 = n6;
        }
        for (int i = n10; i <= n11; ++i) {
            int n12;
            int n13 = i * n7;
            if (n13 < n3 - n4 || n13 > n3 + n5 || !GokuUiBossBridge.solid(n2, n13 + n7 / 2) || !GokuUiBossBridge.solid(n2 + direction * 6, n13 + n7 / 2) || !GokuUiBossBridge.bodyClear(n2, n13) || (n12 = Math.abs(n13 - n3)) >= n9) continue;
            n9 = n12;
            n8 = n13;
        }
        return n8;
    }

    private static boolean clearRise(int n2, int n3, int n4) {
        if (n4 > n3) {
            return false;
        }
        for (int i = n3; i >= n4; i -= 3) {
            if (GokuUiBossBridge.bodyClear(n2, i)) continue;
            return false;
        }
        return GokuUiBossBridge.bodyClear(n2, n4);
    }

    private static boolean clearTraverse(int n2, int n3, int n4) {
        int n5 = n3 >= n2 ? 1 : -1;
        for (int i = n2; i != n3; i += n5) {
            if (GokuUiBossBridge.bodyClear(i, n4)) continue;
            return false;
        }
        return GokuUiBossBridge.bodyClear(n3, n4);
    }

    private static boolean clearLanding(int n2, int n3, int n4) {
        for (int i = n3; i <= n4; i += 3) {
            if (GokuUiBossBridge.bodyClear(n2, i)) continue;
            return false;
        }
        return GokuUiBossBridge.bodyClear(n2, n4);
    }

    private static boolean planJump(c_0 c_02, long l2, boolean bl2) {
        int n2;
        int n3 = GokuUiBossBridge.tileSize();
        int n4 = n3 * 12;
        int n5 = n3 * 16;
        int n6 = Math.max(4, n3 / 4);
        int n7 = n3 * 6;
        int n8 = n3 * 2;
        block0: for (int i = 0; i <= n8 && (n2 = c_02.var_int_p - direction * i) >= 60 && n2 <= ba.pM - 60; i += n6) {
            int n9;
            if (!GokuUiBossBridge.clearTraverse(c_02.var_int_p, n2, c_02.var_int_q) || i > 0 && ((n9 = GokuUiBossBridge.floorAt(n2, c_02.var_int_q, n3 / 2, n3 / 2)) < 0 || Math.abs(n9 - c_02.var_int_q) > n3 / 2)) continue;
            for (n9 = Math.max(n6, n3 / 2); n9 <= n7; n9 += n6) {
                boolean bl3;
                int n10 = n2 + direction * n9;
                if ((n10 - c_02.var_int_p) * direction < Math.max(12, n3 / 2)) continue;
                if (n10 < 60 || n10 > ba.pM - 60) continue block0;
                int n11 = GokuUiBossBridge.floorAt(n10, c_02.var_int_q, n4, n5);
                if (n11 < 0) continue;
                int n12 = n11 - c_02.var_int_q;
                boolean bl4 = n12 < -8;
                boolean bl5 = bl3 = n12 > n3 * 2;
                if (!bl2 ? !bl4 : !bl3) continue;
                if (!bl2 && -n12 > n3 * 2 || Math.abs(n10 - c_02.var_int_p) > n3 * 6) continue;
                int n13 = Math.min(c_02.var_int_q, n11) - Math.max(18, n3);
                int n14 = Math.max(70, c_02.var_int_q - n3 * 18);
                for (int j = n13; j >= n14 && j >= 70; j -= n6) {
                    if (!GokuUiBossBridge.clearRise(n2, c_02.var_int_q, j) || !GokuUiBossBridge.clearTraverse(n2, n10, j) || !GokuUiBossBridge.clearLanding(n10, j, n11)) continue;
                    jumpSafeX = c_02.var_int_p;
                    jumpSafeY = c_02.var_int_q;
                    jumpLaunchX = n2;
                    jumpGoalX = n10;
                    jumpGoalY = n11;
                    jumpApexY = j;
                    jumpStage = i > 0 ? 0 : 1;
                    jumpNeedsLanding = Math.abs(n12) > n3 * 2;
                    jumpTime = l2;
                    jumpCarry = 0L;
                    phase = 3;
                    phaseTime = l2;
                    travelAccumulator = 0L;
                    return true;
                }
            }
        }
        return false;
    }

    public static void put(c_0 c_02, int n2, int n3) {
        c_02.var_int_p = n2;
        c_02.var_int_g = n2;
        c_02.var_int_q = n3;
        c_02.var_int_h = n3;
    }

    private static void abortJump(c_0 c_02, long l2) {
        if (GokuUiBossBridge.bodyClear(jumpSafeX, jumpSafeY) && GokuUiBossBridge.floorAt(jumpSafeX, jumpSafeY, GokuUiBossBridge.tileSize() / 2, GokuUiBossBridge.tileSize() / 2) >= 0) {
            GokuUiBossBridge.put(c_02, jumpSafeX, jumpSafeY);
        } else {
            int n2 = GokuUiBossBridge.floorAt(c_02.var_int_p, c_02.var_int_q, GokuUiBossBridge.tileSize() * 2, GokuUiBossBridge.tileSize() * 2);
            if (n2 >= 0 && GokuUiBossBridge.bodyClear(c_02.var_int_p, n2)) {
                GokuUiBossBridge.put(c_02, c_02.var_int_p, n2);
            }
        }
        blockedUntil = l2 + 900L;
        GokuUiBossBridge.stop(l2);
    }

    private static void stop(long l2) {
        phase = 0;
        phaseTime = l2;
        lastTick = l2;
        travelAccumulator = 0L;
        jumpCarry = 0L;
    }

    private static void finishJump(c_0 c_02, long l2) {
        int n2 = GokuUiBossBridge.floorAt(jumpGoalX, jumpGoalY, 0, GokuUiBossBridge.tileSize() / 2);
        if (n2 < 0 || Math.abs(n2 - jumpGoalY) > GokuUiBossBridge.tileSize() / 2 || !GokuUiBossBridge.bodyClear(jumpGoalX, jumpGoalY)) {
            GokuUiBossBridge.abortJump(c_02, l2);
            return;
        }
        GokuUiBossBridge.put(c_02, jumpGoalX, jumpGoalY);
        if (jumpNeedsLanding) {
            phase = 4;
            phaseTime = l2;
        } else {
            phase = 2;
            phaseTime = l2;
        }
        jumpCarry = 0L;
        travelAccumulator = 0L;
    }

    private static void jumpTick(c_0 c_02, long l2, long l3) {
        if (phase != 3) {
            return;
        }
        if (l2 - jumpTime > 5000L) {
            GokuUiBossBridge.abortJump(c_02, l2);
            return;
        }
        int n2 = jumpStage == 2 ? 310 : 420;
        int n3 = (int)((jumpCarry += (long)n2 * l3) / 1000L);
        jumpCarry %= 1000L;
        if (n3 > 50) {
            n3 = 50;
        }
        for (int i = 0; i < n3; ++i) {
            int n4;
            if (jumpStage == 0) {
                if (c_02.var_int_p == jumpLaunchX) {
                    jumpStage = 1;
                    continue;
                }
                n4 = c_02.var_int_p - direction;
                if (!GokuUiBossBridge.bodyClear(n4, c_02.var_int_q)) {
                    GokuUiBossBridge.abortJump(c_02, l2);
                    return;
                }
                GokuUiBossBridge.put(c_02, n4, c_02.var_int_q);
                if (n4 != jumpLaunchX) continue;
                jumpStage = 1;
                continue;
            }
            if (jumpStage == 1) {
                if (c_02.var_int_q <= jumpApexY) {
                    jumpStage = 2;
                    continue;
                }
                n4 = c_02.var_int_q - 1;
                if (!GokuUiBossBridge.bodyClear(c_02.var_int_p, n4)) {
                    GokuUiBossBridge.abortJump(c_02, l2);
                    return;
                }
                GokuUiBossBridge.put(c_02, c_02.var_int_p, n4);
                if (n4 != jumpApexY) continue;
                jumpStage = 2;
                continue;
            }
            if (jumpStage == 2) {
                if (c_02.var_int_p == jumpGoalX) {
                    jumpStage = 3;
                    continue;
                }
                n4 = c_02.var_int_p + direction;
                if (!GokuUiBossBridge.bodyClear(n4, c_02.var_int_q)) {
                    GokuUiBossBridge.abortJump(c_02, l2);
                    return;
                }
                GokuUiBossBridge.put(c_02, n4, c_02.var_int_q);
                if (n4 != jumpGoalX) continue;
                jumpStage = 3;
                continue;
            }
            if (c_02.var_int_q >= jumpGoalY) {
                GokuUiBossBridge.finishJump(c_02, l2);
                return;
            }
            n4 = c_02.var_int_q + 1;
            if (!GokuUiBossBridge.bodyClear(c_02.var_int_p, n4)) {
                GokuUiBossBridge.abortJump(c_02, l2);
                return;
            }
            GokuUiBossBridge.put(c_02, c_02.var_int_p, n4);
            if (n4 != jumpGoalY) continue;
            GokuUiBossBridge.finishJump(c_02, l2);
            return;
        }
    }

    private static boolean highWallAhead(c_0 c_02, int n2) {
        int n3 = Math.max(12, n2);
        for (int i = 10; i <= n3; i += 4) {
            int n4 = c_02.var_int_p + direction * i;
            if (n4 < 60 || n4 > ba.pM - 60) {
                return false;
            }
            if (GokuUiBossBridge.bodyClear(n4, c_02.var_int_q)) continue;
            return true;
        }
        return false;
    }

    private static boolean deepEdgeAhead(c_0 c_02, int n2) {
        int n3 = c_02.var_int_p + direction * Math.max(12, n2 / 2);
        if (n3 < 60 || n3 > ba.pM - 60) {
            return false;
        }
        if (!GokuUiBossBridge.bodyClear(n3, c_02.var_int_q)) {
            return false;
        }
        int n4 = GokuUiBossBridge.floorAt(n3, c_02.var_int_q, Math.max(3, n2 / 4), n2 * 2);
        return n4 < 0;
    }

    private static int teleFloor(int n2, int n3, int n4) {
        if (n2 < 32 || n2 > ba.pM - 32) {
            return -1;
        }
        int n5 = n4 * 3;
        int n6 = ba.pN - n4 * 3 - 1;
        for (int i = 0; i <= n4 * 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                int n7;
                if (i == 0 && j == 1 || (n7 = n3 + (j == 0 ? i : -i)) < n5 || n7 > n6 || !GokuUiBossBridge.solid(n2 - 7, n7 + 2) || !GokuUiBossBridge.solid(n2 + 7, n7 + 2) || !GokuUiBossBridge.bodyClear(n2, n7)) continue;
                return n7;
            }
        }
        return -1;
    }

    private static boolean planTeleport(c_0 c_02, c_0 c_03, long l2, boolean bl2) {
        if (l2 < tpCooldownUntil || c_03 == null) {
            return false;
        }
        int n2 = GokuUiBossBridge.tileSize();
        if (!bl2 && c_03.var_int_q >= c_02.var_int_q - n2 * 2) {
            return false;
        }
        int n3 = c_03.var_int_p >= c_02.var_int_p ? -1 : 1;
        int[] nArray = new int[]{40, 32, 52, 24, 64, 76, 88, 104, 112, 16};
        for (int i = 0; i < 2; ++i) {
            int n4 = i == 0 ? n3 : -n3;
            for (int j = 0; j < nArray.length; ++j) {
                int n5 = c_03.var_int_p + n4 * nArray[j];
                for (int i2 = 0; i2 <= 12; i2 += 6) {
                    for (int i3 = -1; i3 <= 1; i3 += 2) {
                        int n6;
                        int n7;
                        if (i2 == 0 && i3 > 0 || (n7 = GokuUiBossBridge.teleFloor(n6 = n5 + i3 * i2, c_03.var_int_q, n2)) < 0 || !bl2 && n7 >= c_02.var_int_q - n2 * 2) continue;
                        tpTargetX = n6;
                        tpTargetY = n7;
                        tpWarped = false;
                        phase = 5;
                        phaseTime = l2;
                        travelAccumulator = 0L;
                        jumpCarry = 0L;
                        blockedUntil = 0L;
                        return true;
                    }
                }
            }
        }
        tpCooldownUntil = l2 + 750L;
        return false;
    }

    private static void teleportTick(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        long l3 = l2 - phaseTime;
        if (!tpWarped && l3 >= 222L) {
            n2 = GokuUiBossBridge.teleFloor(tpTargetX, tpTargetY, GokuUiBossBridge.tileSize());
            if (n2 < 0 || Math.abs(n2 - tpTargetY) > GokuUiBossBridge.tileSize() / 2) {
                tpCooldownUntil = l2 + 1100L;
                GokuUiBossBridge.stop(l2);
                return;
            }
            GokuUiBossBridge.put(c_02, tpTargetX, tpTargetY);
            tpWarped = true;
        }
        if (l3 >= 500L) {
            if (tpWarped) {
                GokuUiTeleportHit.hit(c_02, c_03, c_02.var_int_p, c_02.var_int_q, c_03.var_int_p, c_03.var_int_q);
                n2 = c_03.var_int_p - c_02.var_int_p;
                if (n2 != 0) {
                    direction = n2 > 0 ? 1 : -1;
                }
                phase = 2;
                phaseTime = l2;
                travelAccumulator = 0L;
                tpCooldownUntil = l2 + 500L;
            } else {
                tpCooldownUntil = l2 + 1000L;
                GokuUiBossBridge.stop(l2);
            }
        }
    }

    private static boolean tallWallAhead(c_0 c_02, int n2) {
        int n3;
        int n4 = Math.max(n2 * 2, 40);
        for (int i = 6; i <= n4 && (n3 = c_02.var_int_p + direction * i) >= 24 && n3 <= ba.pM - 24; i += 3) {
            if (GokuUiBossBridge.bodyClear(n3, c_02.var_int_q)) continue;
            return true;
        }
        return false;
    }

    private static boolean jumpForObstacle(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (c_03 != null && c_03.var_int_q < c_02.var_int_q - n2 * 2 && GokuUiBossBridge.tallWallAhead(c_02, n2)) {
            return GokuUiBossBridge.planTeleport(c_02, c_03, l2, false);
        }
        if (GokuUiBossBridge.highWallAhead(c_02, n2)) {
            if (c_03 != null && c_03.var_int_q < c_02.var_int_q - n2 * 2) {
                return false;
            }
            return GokuUiBossBridge.planJump(c_02, l2, false);
        }
        if (GokuUiBossBridge.deepEdgeAhead(c_02, n2)) {
            return GokuUiBossBridge.planJump(c_02, l2, true);
        }
        return false;
    }

    private static void chaseCore() {
        long l2;
        if (!GokuUiBossBridge.ready() || !GokuUiBossBridge.hasActor()) {
            return;
        }
        c_0 c_02 = actor;
        c_0 c_03 = c_0.a_c_0_a();
        if (c_02 == null || c_03 == null || c_02 == c_03) {
            return;
        }
        long l3 = System.currentTimeMillis();
        if (lastTick == 0L) {
            lastTick = l3;
        }
        if ((l2 = l3 - lastTick) < 0L) {
            l2 = 0L;
        }
        if (l2 > 100L) {
            l2 = 100L;
        }
        lastTick = l3;
        GokuUiSpecialRecovery.tick(c_02, c_03, l3);
        if (GokuUiLightCombat.tick(c_02, c_03, l3)) {
            return;
        }
        if (GokuUiFlight.tick(c_02, c_03, l3, l2)) {
            return;
        }
        if (GokuUiCloseRecovery.tick(c_02, c_03, l3)) {
            return;
        }
        if (GokuUiStuckRecovery.shouldTryVerticalTeleport(c_02, c_03, l3)) {
            if (GokuUiBossBridge.planTeleport(c_02, c_03, l3, true)) {
                return;
            }
            if (GokuUiStuckRecovery.rescueCloseVertical(c_02, c_03, l3)) {
                return;
            }
        }
        GokuUiStuckRecovery.observeGround(c_02, l3);
        int n2 = c_03.var_int_p - c_02.var_int_p;
        int n3 = Math.abs(n2);
        int n4 = Math.abs(c_03.var_int_q - c_02.var_int_q);
        if (phase == 5) {
            GokuUiBossBridge.teleportTick(c_02, c_03, l3);
            return;
        }
        int n5 = GokuUiBossBridge.tileSize();
        if (GokuUiBossBridge.tryHighGroundTeleport(c_02, c_03, l3, n5)) {
            return;
        }
        if (c_02.var_int_q >= ba.pN - n5 * 3 && c_03.var_int_q < c_02.var_int_q - n5 * 2) {
            if (GokuUiBossBridge.planTeleport(c_02, c_03, l3, true)) {
                return;
            }
            blockedUntil = l3 + 750L;
            GokuUiBossBridge.stop(l3);
            return;
        }
        if (phase == 3) {
            GokuUiBossBridge.jumpTick(c_02, l3, l2);
            return;
        }
        if (phase == 4) {
            if (l3 - phaseTime >= 250L) {
                phase = 2;
                phaseTime = l3;
            }
            return;
        }
        if (n4 > 480) {
            GokuUiBossBridge.stop(l3);
            return;
        }
        if (phase == 0) {
            if (l3 < blockedUntil) {
                return;
            }
            if (n3 <= 22 && n4 <= 24) {
                return;
            }
            if (n2 != 0) {
                int n6 = direction = n2 > 0 ? 1 : -1;
            }
            if (!(n3 > 22 || GokuUiBossBridge.tallWallAhead(c_02, n5) || GokuUiBossBridge.highWallAhead(c_02, n5) || GokuUiBossBridge.deepEdgeAhead(c_02, n5))) {
                return;
            }
            if (GokuUiBossBridge.jumpForObstacle(c_02, c_03, l3, n5)) {
                return;
            }
            phase = 1;
            phaseTime = l3;
            return;
        }
        if (phase == 1) {
            if (l3 - phaseTime >= 222L) {
                if (GokuUiBossBridge.jumpForObstacle(c_02, c_03, l3, n5)) {
                    return;
                }
                phase = 2;
                phaseTime = l3;
            }
            return;
        }
        if (phase != 2) {
            return;
        }
        if (n3 <= 18 && n4 <= 24) {
            GokuUiBossBridge.stop(l3);
            return;
        }
        if (n2 * direction < 0) {
            if (GokuUiBossBridge.jumpForObstacle(c_02, c_03, l3, n5)) {
                return;
            }
            GokuUiBossBridge.stop(l3);
            return;
        }
        if (GokuUiBossBridge.jumpForObstacle(c_02, c_03, l3, n5)) {
            return;
        }
        int n7 = (int)((travelAccumulator += 310L * l2) / 1000L);
        travelAccumulator %= 1000L;
        if (n7 > 32) {
            n7 = 32;
        }
        for (int i = 0; i < n7; ++i) {
            int n8;
            if (Math.abs(c_03.var_int_p - c_02.var_int_p) <= 18 && Math.abs(c_03.var_int_q - c_02.var_int_q) <= 24) {
                GokuUiBossBridge.stop(l3);
                break;
            }
            int n9 = c_02.var_int_p + direction;
            int n10 = GokuUiBossBridge.floorAt(n9, c_02.var_int_q, 4, n5 * 2);
            if (n10 < 0 || n10 < c_02.var_int_q - 4 || !GokuUiBossBridge.bodyClear(n9, Math.max(70, c_02.var_int_q))) {
                int n11;
                if (n10 < 0 && GokuUiBossBridge.bodyClear(n9, c_02.var_int_q) && (n11 = GokuUiBossBridge.floorAt(n8 = n9 + direction * Math.min(n5, 18), c_02.var_int_q, 4, n5 * 2)) >= c_02.var_int_q && n11 <= c_02.var_int_q + n5 * 2) {
                    GokuUiBossBridge.put(c_02, n9, c_02.var_int_q);
                    continue;
                }
                if (c_03.var_int_q < c_02.var_int_q - n5 * 2 && !GokuUiBossBridge.bodyClear(n9, c_02.var_int_q) && GokuUiBossBridge.planTeleport(c_02, c_03, l3, false) || GokuUiBossBridge.jumpForObstacle(c_02, c_03, l3, n5)) break;
                blockedUntil = l3 + 650L;
                GokuUiBossBridge.stop(l3);
                break;
            }
            n8 = c_02.var_int_q;
            if (n10 > c_02.var_int_q) {
                n8 = Math.min(n10, c_02.var_int_q + 4);
            } else if (n10 < c_02.var_int_q) {
                n8 = n10;
            }
            if (!GokuUiBossBridge.bodyClear(n9, n8)) {
                if (c_03.var_int_q < c_02.var_int_q - n5 * 2 && !GokuUiBossBridge.bodyClear(n9, c_02.var_int_q) && GokuUiBossBridge.planTeleport(c_02, c_03, l3, false) || GokuUiBossBridge.jumpForObstacle(c_02, c_03, l3, n5)) break;
                blockedUntil = l3 + 650L;
                GokuUiBossBridge.stop(l3);
                break;
            }
            GokuUiBossBridge.put(c_02, n9, n8);
        }
    }

    public static void onBossDead(c_0 c_02) {
        GokuMuiControlPause.clear();
        GokuUiLightCombat.reset();
        GokuUiFlight.reset();
        if (c_02 == null) {
            return;
        }
        try {
            if (GokuUiBossBridge.isBossActor(c_02)) {
                GokuMuiWorldBoss.onAnyBossDead(c_02);
                actor = null;
                placed = false;
                phase = 0;
                lastTick = 0L;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void onDeadLoot(c_0 c_02) {
        MuiBossLoot.onBossDead(c_02);
    }

    public static String appendStatus(String string) {
        return string;
    }

    static {
        dashStart = new Image[4];
        dash = new Image[2];
        START_W = new int[]{51, 62, 67, 63};
        START_H = new int[]{54, 60, 61, 60};
        START_PX = new int[]{23, 29, 34, 31};
        START_PY = new int[]{48, 50, 51, 47};
        DASH_W = new int[]{79, 77};
        DASH_H = new int[]{81, 87};
        DASH_PX = new int[]{60, 58};
        DASH_PY = new int[]{55, 58};
        teleportImages = new Image[9];
        TP_W = new int[]{27, 27, 23, 16, 41, 41, 63, 45, 37};
        TP_H = new int[]{56, 56, 71, 60, 49, 47, 46, 47, 47};
        TP_PX = new int[]{14, 14, 12, 8, 17, 17, 36, 21, 18};
        TP_PY = new int[]{56, 56, 71, 60, 54, 52, 51, 52, 52};
        jumpImages = new Image[4];
        landImages = new Image[2];
        JUMP_W = new int[]{30, 44, 28, 28};
        JUMP_H = new int[]{58, 47, 54, 60};
        JUMP_PX = new int[]{14, 21, 11, 10};
        JUMP_PY = new int[]{58, 47, 54, 59};
        LAND_W = new int[]{31, 37};
        LAND_H = new int[]{45, 43};
        LAND_PX = new int[]{15, 18};
        LAND_PY = new int[]{45, 43};
        jumpTime = 0L;
        jumpCarry = 0L;
        phase = 0;
        direction = 1;
        phaseTime = 0L;
        lastTick = 0L;
        blockedUntil = 0L;
        travelAccumulator = 0L;
    }

    private static boolean tryHighGroundTeleport(c_0 c_02, c_0 c_03, long l2, int n2) {
        int n3;
        if (phase != 3 && phase != 4 && phase != 5 && l2 >= tpCooldownUntil && (n3 = GokuUiBossBridge.teleFloor(c_03.var_int_p, c_03.var_int_q, n2)) >= 0 && Math.abs(n3 - c_03.var_int_q) <= Math.max(n2 / 2, 8)) {
            int n4;
            int n5 = GokuUiBossBridge.teleFloor(c_02.var_int_p, c_02.var_int_q, n2);
            if (n5 < 0) {
                n5 = c_02.var_int_q;
            }
            if (n5 - n3 >= n2 * 3 && (n4 = c_03.var_int_p) >= 32 && n4 <= ba.pM - 32 && GokuUiBossBridge.bodyClear(n4, n3)) {
                tpTargetX = n4;
                tpTargetY = n3;
                tpWarped = false;
                phase = 5;
                phaseTime = l2;
                travelAccumulator = 0L;
                jumpCarry = 0L;
                blockedUntil = 0L;
                return true;
            }
        }
        return false;
    }

    public static boolean canLightAttack() {
        return phase == 0 || phase == 2;
    }

    public static void combatStop(long l2) {
        GokuUiBossBridge.stop(l2);
    }

    private static void chaseTick() {
        if (GokuMuiControlPause.intercept(actor)) {
            return;
        }
        c_0 c_02 = actor;
        c_0 c_03 = c_0.a_c_0_a();
        if (c_02 != null && c_03 == null) {
            long l2 = System.currentTimeMillis();
            GokuUiLightCombat.onMissingTarget(c_02, l2);
            GokuUiFlight.emergencyLandingTick(c_02, l2, 50L);
            return;
        }
        GokuUiBossBridge.chaseCore();
    }
}

