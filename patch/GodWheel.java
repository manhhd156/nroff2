/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
package patch;

import a.H;
import a.O;
import a.a.e_0;
import a.a.r_0;
import a.a.v_0;
import a.a.w_0;
import a.a.x;
import a.a.y;
import a.aA;
import a.aE;
import a.aa_0;
import a.ab;
import a.ah_0;
import a.ai_0;
import a.am;
import a.aq_0;
import a.bK;
import a.bP;
import a.bW;
import a.bl_0;
import a.bp_0;
import a.c_0;
import a.q_0;
import a.x_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Random;
import javax.microedition.lcdui.Graphics;
import patch.CollectionFragmentAllWheels;
import patch.GodWheelCapsule;
import patch.GodWheelFix;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.SideShopHandler;
import patch.Skill9Access;
import patch.Skill9Native;

public final class GodWheel
implements aE {
    public static final GodWheel INSTANCE = new GodWheel();
    private static final int NPC_GOD = 19;
    private static final int MAP_GOD = 45;
    private static final int TICKET_NORMAL = 820;
    private static final int TICKET_VIP = 821;
    private static final long GOLD_PER_BALL = 5000000L;
    private static final int GEM_PER_BALL = 4;
    private static final int MAX_CHEST = 128;
    private static final int IDLE = 0;
    private static final int SPIN = 1;
    private static final int SELECT = 2;
    private static final int BEAM = 3;
    private static final int RESULT = 4;
    private static int state = 0;
    private static int mode = 0;
    private static long stateAt;
    private static int phase;
    private static boolean[] picked;
    private static long[] pickedAt;
    private static int screenW;
    private static int screenH;
    private static int[] bx;
    private static int[] by;
    public static int[] chestId;
    public static int[] chestQty;
    public static int chestN;
    private static String chestKey;
    private static boolean chestLoaded;
    private static int chestPage;
    private static final Random RNG;
    private static String resultText;
    private static int lastMode;
    private static boolean oldSkillHud;
    private static boolean hudSaved;
    private static int originPlayerX;
    private static int originPlayerY;
    private static boolean playerMoved;
    private static int[] pickOrder;
    private static int pickedTotal;
    private static final int[] CX;
    private static final int[] CY;
    private static boolean behindPass;
    private static boolean chestUiActive;
    private static String oldChestTake;
    private static String oldChestAll;
    private static String oldChestDrop;
    private static int[] resultId;
    private static int[] resultQty;
    private static int resultN;
    private static boolean oldChatHud;
    private static boolean sideShopOpen;
    private static ab[] sideShopItems;
    private static int[] sideShopIndex;
    private static Random wlR;
    private static int[] wlNormal;
    private static int[] wlVip;
    private static int[] wlAll;
    private static int[] wlMaxHp;
    private static int[] wlMaxKi;
    private static int[] wlMaxDmg;

    private GodWheel() {
    }

    private static a.a.H player() {
        try {
            r_0 r_02 = r_0.a();
            return r_02 == null ? null : r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static void savePlayer(a.a.H h) {
        try {
            x.b(h, true);
            r_0 r_02 = r_0.a();
            if (r_02 != null) {
                r_02.fL();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean empty(w_0 w_02) {
        return w_02 == null || w_02.av();
    }

    private static int countItem(a.a.H h, int n2) {
        if (h == null || h.e == null) {
            return 0;
        }
        long l2 = 0L;
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (GodWheel.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0) continue;
            l2 += (long)w_02.xh;
        }
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    private static void consume(a.a.H h, int n2, int n3) {
        if (h == null || h.e == null || n3 <= 0) {
            return;
        }
        for (int i = 0; i < h.e.length && n3 > 0; ++i) {
            w_0 w_02 = h.e[i];
            if (GodWheel.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0) continue;
            int n4 = w_02.xh < n3 ? w_02.xh : n3;
            w_02.xh -= n4;
            n3 -= n4;
            if (w_02.xh > 0) continue;
            w_02.clear();
        }
    }

    private static int findStack(a.a.H h, int n2) {
        if (h == null || h.e == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (GodWheel.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0) continue;
            return i;
        }
        return -1;
    }

    private static int findEmpty(a.a.H h) {
        if (h == null || h.e == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            if (!GodWheel.empty(h.e[i])) continue;
            return i;
        }
        return -1;
    }

    public static boolean addInv(a.a.H h, int n2, int n3) {
        return GodWheel.wlAddInventory(h, n2, n3);
    }

    private static String itemName(int n2) {
        try {
            bK bK2 = bW.a((short)n2);
            if (bK2 != null && bK2.hE != null && bK2.hE.length() > 0) {
                return bK2.hE;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return "V\u1eadt ph\u1ea9m #" + n2;
    }

    private static void show3(String string, bl_0 bl_02, bl_0 bl_03, bl_0 bl_04) {
        try {
            ah_0 ah_02 = ai_0.var_a_ah_0_a;
            if (ah_02 != null) {
                ah_02.a(string, bl_02, bl_03, bl_04);
                ah_02.dp();
            } else {
                e_0.B(string);
            }
        }
        catch (Throwable throwable) {
            e_0.B(string);
        }
    }

    private static bl_0 btn(String string, int n2, Object object) {
        return new bl_0(string, INSTANCE, n2, object);
    }

    private static void closeDialog() {
        try {
            ai_0.cy();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean onNpcSelect(int n2, int n3, int n4) {
        if (n2 == 19 && n3 == 45 && n4 == 4) {
            GodWheel.openMenu();
            return true;
        }
        return false;
    }

    public static void openMenu() {
        sideShopOpen = false;
        ai_0.var_a_aa_0_b = null;
        GodWheel.syncChest();
        O o = new O("V\u00f2ng quay may m\u1eafn");
        o.b(new bl_0("V\u00f2ng quay th\u01b0\u1eddng", INSTANCE, 1, null));
        o.b(new bl_0("V\u00f2ng quay VIP", INSTANCE, 2, null));
        o.b(new bl_0("V\u00f2ng quay Capsule", INSTANCE, 5, null));
        o.b(new bl_0("R\u01b0\u01a1ng ph\u1ee5", INSTANCE, 3, null));
        o.b(new bl_0("X\u00f3a h\u1ebft R\u01b0\u01a1ng ph\u1ee5", INSTANCE, 4, null));
        o.b(new bl_0("\u0110\u00f3ng", INSTANCE, 98, null));
        if (ai_0.var_a_aD_a != null) {
            ai_0.var_a_aD_a.a(o);
        }
    }

    private static void hideNormalSkillHud() {
        try {
            if (!hudSaved) {
                oldSkillHud = am.cQ;
                oldChatHud = am.dW;
                hudSaved = true;
            }
            am.cQ = false;
            am.dW = false;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void restoreNormalSkillHud() {
        try {
            if (hudSaved) {
                am.cQ = oldSkillHud;
                am.dW = oldChatHud;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        hudSaved = false;
    }

    private static void start(int n2) {
        GodWheel.closeDialog();
        mode = n2;
        lastMode = n2;
        for (int i = 0; i < 7; ++i) {
            GodWheel.picked[i] = false;
            GodWheel.pickedAt[i] = 0L;
            GodWheel.pickOrder[i] = -1;
        }
        pickedTotal = 0;
        phase = 0;
        GodWheel.movePlayerForWheel();
        GodWheel.hideNormalSkillHud();
        state = 1;
        stateAt = ServerGameClock.nowMillis();
    }

    public static boolean isActive() {
        return state != 0;
    }

    public static void tick() {
        if (state == 0) {
            return;
        }
        GodWheel.hideNormalSkillHud();
        long l2 = ServerGameClock.nowMillis();
        if (state == 1) {
            phase = (int)((l2 - stateAt) / 70L);
            if (l2 - stateAt >= 2100L) {
                state = 2;
                stateAt = l2;
                phase = 0;
            }
        } else if (state == 3 && l2 - stateAt >= 3400L) {
            Skill9Native.finish();
            state = 4;
            stateAt = l2;
        } else if (state == 4 && l2 - stateAt >= 3000L) {
            state = 0;
            stateAt = 0L;
            GodWheel.restorePlayerPosition();
            GodWheel.restoreNormalSkillHud();
        }
    }

    private static int pickedCount() {
        int n2 = 0;
        for (int i = 0; i < 7; ++i) {
            if (!picked[i]) continue;
            ++n2;
        }
        return n2;
    }

    private static boolean charge(int n2) {
        if (mode == 3) {
            return GodWheelCapsule.chargeCapsule(n2);
        }
        a.a.H h = GodWheel.player();
        if (h == null || n2 <= 0) {
            return false;
        }
        int n3 = mode == 1 ? 820 : 821;
        int n4 = GodWheel.countItem(h, n3);
        int n5 = n4 < n2 ? n4 : n2;
        int n6 = n2 - n5;
        if (mode == 1) {
            long l2 = 100000L * (long)n6;
            if (h.bS < l2) {
                e_0.B("Kh\u00f4ng \u0111\u1ee7 V\u00e9 quay ng\u1ecdc \u0111en ho\u1eb7c v\u00e0ng. C\u1ea7n th\u00eam " + l2 + " v\u00e0ng.");
                return false;
            }
            GodWheel.consume(h, n3, n5);
            h.bS -= l2;
        } else {
            int n7 = 100 * n6;
            if (h.xv < n7) {
                e_0.B("Kh\u00f4ng \u0111\u1ee7 V\u00e9 quay ng\u1ecdc v\u00e0ng ho\u1eb7c ng\u1ecdc. C\u1ea7n th\u00eam " + n7 + " ng\u1ecdc.");
                return false;
            }
            GodWheel.consume(h, n3, n5);
            h.xv -= n7;
        }
        GodWheel.savePlayer(h);
        return true;
    }

    private static void fire() {
        int n2 = GodWheel.pickedCount();
        if (n2 <= 0) {
            return;
        }
        if (!GodWheel.charge(n2)) {
            return;
        }
        GodWheel.finishRoll();
        Skill9Native.start();
        state = 3;
        stateAt = ServerGameClock.nowMillis();
    }

    private static void cancel() {
        Skill9Native.finish();
        state = 0;
        for (int i = 0; i < 7; ++i) {
            GodWheel.picked[i] = false;
            GodWheel.pickedAt[i] = 0L;
            GodWheel.pickOrder[i] = -1;
        }
        pickedTotal = 0;
        GodWheel.restorePlayerPosition();
        GodWheel.restoreNormalSkillHud();
        GodWheel.openMenu();
    }

    public static boolean pointer(int n2, int n3) {
        if (state == 0) {
            return false;
        }
        if (n2 >= screenW - 64 && n3 >= screenH - 64) {
            GodWheel.cancel();
            return true;
        }
        if (state == 2 && n2 <= 64 && n3 >= screenH - 64 && GodWheel.pickedCount() > 0) {
            GodWheel.fire();
            return true;
        }
        if (state == 2) {
            for (int i = 0; i < 7; ++i) {
                int n4;
                int n5;
                if (picked[i] || (n5 = n2 - bx[i]) * n5 + (n4 = n3 - by[i]) * n4 > 484) continue;
                GodWheel.picked[i] = true;
                GodWheel.pickedAt[i] = ServerGameClock.nowMillis();
                ++pickedTotal;
                return true;
            }
        }
        return true;
    }

    public static boolean keyPressed(int n2) {
        if (state == 0) {
            return false;
        }
        if (state == 2 && (n2 == -5 || n2 == 5 || n2 == 10 || n2 == 32) && GodWheel.pickedCount() > 0) {
            GodWheel.fire();
        }
        if (n2 == -7 || n2 == 27) {
            GodWheel.cancel();
        }
        return true;
    }

    private static void movePlayerForWheel() {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return;
        }
        originPlayerX = c_02.var_int_p;
        originPlayerY = c_02.var_int_q;
        playerMoved = true;
        c_02.var_int_p = 490;
        c_02.var_int_q = 408;
    }

    private static void restorePlayerPosition() {
        try {
            if (!playerMoved) {
                return;
            }
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 != null) {
                c_02.var_int_p = originPlayerX;
                c_02.var_int_q = originPlayerY;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        playerMoved = false;
    }

    private static int dropCenterX() {
        return 362 - am.kZ;
    }

    private static int dropXForIndex(int n2) {
        int[] nArray = new int[]{0, -8, 8, -16, 16, -24, 24};
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 >= nArray.length) {
            n2 = nArray.length - 1;
        }
        return GodWheel.dropCenterX() + nArray[n2];
    }

    private static int dropYForIndex(int n2, int n3) {
        int[] nArray = new int[]{0, 1, 1, 2, 2, 3, 3};
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 >= nArray.length) {
            n2 = nArray.length - 1;
        }
        return n3 - nArray[n2];
    }

    private static int groundY() {
        return 408 - am.la;
    }

    private static int circleRadius(int n2) {
        return 58;
    }

    private static int circleCenterX() {
        return 362 - am.kZ;
    }

    private static int circleCenterY(int n2) {
        return 325 - am.la;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void paint(Graphics graphics) {
        block16: {
            int n2;
            int n3;
            int n4;
            int n5;
            int n6;
            int n7;
            int n8;
            int n9;
            block18: {
                long l2;
                block17: {
                    if (state == 0 || graphics == null) {
                        return;
                    }
                    try {
                        screenW = graphics.getClipWidth();
                        screenH = graphics.getClipHeight();
                        if (state == 1) {
                            GodWheel.drawSkill9(graphics, 0, 0, false);
                        }
                        n9 = GodWheel.circleCenterX();
                        n8 = GodWheel.groundY();
                        n7 = GodWheel.circleRadius(n8);
                        n6 = GodWheel.circleCenterY(n7);
                        l2 = ServerGameClock.nowMillis();
                        if (state == 1) {
                            for (int i = 0; i < 7; ++i) {
                                int n10 = (phase + i * 4) % 28;
                                int n11 = n9 + CX[n10] * n7 / 1000;
                                int n12 = n6 + CY[n10] * n7 / 1000;
                                GodWheel.drawBall(graphics, n11, n12, i + 1, false);
                            }
                            break block16;
                        }
                        if (state == 2) {
                            break block17;
                        }
                        if (state == 3) {
                            n5 = (int)(l2 - stateAt);
                            break block18;
                        }
                        if (state != 4) {
                            // empty if block
                        }
                        break block16;
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    break block16;
                }
                for (int i = 0; i < 7; ++i) {
                    int n13 = i * 4;
                    int n14 = n9 + CX[n13] * n7 / 1000;
                    int n15 = n6 + CY[n13] * n7 / 1000;
                    if (picked[i]) {
                        long l3 = l2 - pickedAt[i];
                        if (l3 < 0L) {
                            l3 = 0L;
                        }
                        if (l3 > 360L) {
                            l3 = 360L;
                        }
                        int n16 = GodWheel.dropXForIndex(pickOrder[i]);
                        int n17 = GodWheel.dropYForIndex(pickOrder[i], n8);
                        GodWheel.bx[i] = n14 + (int)((long)(n16 - n14) * l3 / 360L);
                        GodWheel.by[i] = n15 + (int)((long)(n17 - n15) * l3 / 360L);
                        GodWheel.drawBall(graphics, bx[i], by[i], i + 1, true);
                        continue;
                    }
                    GodWheel.bx[i] = n14;
                    GodWheel.by[i] = n15;
                    GodWheel.drawBall(graphics, bx[i], by[i], i + 1, false);
                }
                GodWheel.drawSkill9(graphics, screenW - 38, screenH - 38, GodWheel.pickedCount() > 0);
                break block16;
            }
            for (n4 = 0; n4 < 7; ++n4) {
                n3 = n4 * 4;
                n2 = n9 + CX[n3] * n7 / 1000;
                int n18 = n6 + CY[n3] * n7 / 1000;
                if (picked[n4]) {
                    GodWheel.drawBall(graphics, GodWheel.dropXForIndex(pickOrder[n4]), GodWheel.dropYForIndex(pickOrder[n4], n8), n4 + 1, true);
                    continue;
                }
                int n19 = n4 % 2 == 0 ? 1 : -1;
                int n20 = n2 + n19 * n5 / 3;
                int n21 = n18 - (n4 % 3 + 1) * n5 / 14;
                GodWheel.drawBall(graphics, n20, n21, n4 + 1, false);
            }
            n4 = n8;
            n3 = n5 * 2;
            if (n3 > screenW + 120) {
                n3 = screenW + 120;
            }
            n2 = -20;
            n3 = 0;
            graphics.setColor(10348799);
            graphics.fillRect(n2, n4 - 13, n3, 26);
            graphics.setColor(0xFFFFFF);
            graphics.fillRect(n2, n4 - 7, n3, 14);
            graphics.setColor(4833279);
            graphics.drawLine(n2, n4 - 16, n2 + n3, n4 - 16);
            graphics.drawLine(n2, n4 + 16, n2 + n3, n4 + 16);
            GodWheel.drawSkill9(graphics, screenW - 38, screenH - 38, false);
        }
        GodWheel.paintWheelHud(graphics);
    }

    private static void drawSkill9(Graphics graphics, int n2, int n3, boolean bl2) {
        q_0 q_02 = new q_0();
        q_02.a = graphics;
        q_02.a(bl2 ? am.aL : am.aK, 16, screenH - 46, 0);
        int n4 = Skill9Access.icon();
        if (n4 >= 0) {
            aq_0.b(q_02, n4, 30, screenH - 32, 0, bp_0.se);
        }
        q_02.a(am.aK, screenW - 44, screenH - 46, 0);
        graphics.setColor(8005135);
        graphics.drawLine(screenW - 38, screenH - 39, screenW - 24, screenH - 25);
        graphics.drawLine(screenW - 38, screenH - 25, screenW - 24, screenH - 39);
        graphics.drawLine(screenW - 37, screenH - 39, screenW - 23, screenH - 25);
        graphics.drawLine(screenW - 37, screenH - 25, screenW - 23, screenH - 39);
        graphics.drawLine(screenW - 36, screenH - 39, screenW - 22, screenH - 25);
        graphics.drawLine(screenW - 36, screenH - 25, screenW - 22, screenH - 39);
        graphics.setColor(15755816);
        graphics.drawLine(screenW - 36, screenH - 38, screenW - 24, screenH - 26);
        graphics.drawLine(screenW - 36, screenH - 26, screenW - 24, screenH - 38);
    }

    private static void drawBall(Graphics graphics, int n2, int n3, int n4, boolean bl2) {
        if (state == 3 && !behindPass) {
            return;
        }
        bl2 = false;
        try {
            bK bK2 = bW.a((short)(13 + n4));
            if (bK2 != null) {
                q_0 q_02 = new q_0();
                q_02.a = graphics;
                aq_0.b(q_02, bK2.ak, n2, n3, 0, 3);
                if (bl2) {
                    graphics.setColor(16766784);
                    graphics.drawArc(n2 - 11, n3 - 11, 22, 22, 0, 360);
                    graphics.drawArc(n2 - 10, n3 - 10, 20, 20, 0, 360);
                }
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        graphics.setColor(bl2 ? 16766784 : 16751906);
        graphics.fillArc(n2 - 9, n3 - 9, 18, 18, 0, 360);
        graphics.setColor(12138014);
        graphics.drawArc(n2 - 9, n3 - 9, 18, 18, 0, 360);
        graphics.setColor(8196616);
        graphics.drawString(String.valueOf(n4), n2, n3 - 6, 17);
    }

    private static void finishRoll() {
        int n2;
        GodWheel.syncChest();
        resultN = n2 = GodWheel.pickedCount();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < n2; ++i) {
            int[] nArray = GodWheel.rollOne(mode);
            GodWheel.resultId[i] = nArray[0];
            GodWheel.resultQty[i] = nArray[1];
            GodWheelFix.addChest(nArray[0], nArray[1]);
            if (i > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(GodWheel.itemName(nArray[0])).append(" x").append(nArray[1]);
        }
        resultText = stringBuffer.toString();
        GodWheel.saveChest();
    }

    private static int[] rollOne(int n2) {
        return CollectionFragmentAllWheels.rollOne(n2);
    }

    private static void openResult() {
        GodWheel.syncChest();
        String string = "Ch\u00fac m\u1eebng!\n" + resultText + "\nPh\u1ea7n th\u01b0\u1edfng \u0111\u00e3 v\u00e0o R\u01b0\u01a1ng ph\u1ee5.";
        GodWheel.show3(string, GodWheel.btn("R\u01b0\u01a1ng ph\u1ee5", 3, null), GodWheel.btn("Quay ti\u1ebfp", lastMode == 3 ? 5 : (lastMode == 1 ? 1 : 2), null), GodWheel.btn("\u0110\u00f3ng", 99, null));
    }

    private static String key() {
        try {
            return PlayerScope.key("godwheel_chest_v1");
        }
        catch (Throwable throwable) {
            return "godwheel_chest_v1";
        }
    }

    public static void syncChest() {
        if (PlayerScope.changed("fs2_wheel_chest")) {
            chestLoaded = false;
            chestKey = null;
        }
        String string = GodWheel.key();
        if (chestLoaded && string.equals(chestKey)) {
            return;
        }
        chestKey = string;
        chestLoaded = true;
        chestN = 0;
        GodWheel.loadChest();
    }

    private static void loadChest() {
        try {
            byte[] byArray = x_0.byte_arr_a(chestKey);
            if (byArray == null) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = dataInputStream.readUnsignedByte();
            if (n2 != 1) {
                return;
            }
            int n3 = dataInputStream.readUnsignedShort();
            if (n3 > 128) {
                n3 = 128;
            }
            for (int i = 0; i < n3; ++i) {
                GodWheel.chestId[i] = dataInputStream.readInt();
                GodWheel.chestQty[i] = dataInputStream.readInt();
            }
            chestN = n3;
        }
        catch (Throwable throwable) {
            chestN = 0;
        }
    }

    public static void saveChest() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeShort(chestN);
            for (int i = 0; i < chestN; ++i) {
                dataOutputStream.writeInt(chestId[i]);
                dataOutputStream.writeInt(chestQty[i]);
            }
            dataOutputStream.flush();
            x_0.a(chestKey, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void addChest(int n2, int n3) {
        if (n3 <= 0) {
            return;
        }
        if (chestN >= 128) {
            for (int i = 0; i < chestN; ++i) {
                if (chestId[i] != n2) {
                    continue;
                }
                GodWheel.chestQty[i] = chestQty[i] + n3;
                return;
            }
        } else {
            GodWheel.chestId[GodWheel.chestN] = n2;
            GodWheel.chestQty[GodWheel.chestN] = n3;
            ++chestN;
        }
    }

    public static void removeChest(int n2) {
        if (n2 < 0 || n2 >= chestN) {
            return;
        }
        for (int i = n2; i < chestN - 1; ++i) {
            GodWheel.chestId[i] = chestId[i + 1];
            GodWheel.chestQty[i] = chestQty[i + 1];
        }
        --chestN;
        GodWheel.saveChest();
    }

    public void a(int n2, Object object) {
        if (n2 == 5) {
            GodWheel.start(3);
            return;
        }
        if (n2 == 1) {
            GodWheel.start(1);
            return;
        }
        if (n2 == 2) {
            GodWheel.start(2);
            return;
        }
        if (n2 == 3) {
            GodWheel.openSideShop();
            return;
        }
        if (n2 == 4) {
            GodWheel.clearSideShop();
            return;
        }
        if (n2 == 98) {
            GodWheel.closeDialog();
            return;
        }
        if (n2 == 99) {
            GodWheel.closeDialog();
            return;
        }
    }

    static {
        picked = new boolean[7];
        pickedAt = new long[7];
        screenW = 240;
        screenH = 320;
        bx = new int[7];
        by = new int[7];
        chestId = new int[128];
        chestQty = new int[128];
        RNG = new Random();
        resultText = "";
        lastMode = 1;
        pickOrder = new int[7];
        CX = new int[]{0, 223, 434, 623, 782, 901, 975, 1000, 975, 901, 782, 623, 434, 223, 0, -223, -434, -623, -782, -901, -975, -1000, -975, -901, -782, -623, -434, -223};
        CY = new int[]{-1000, -975, -901, -782, -623, -434, -223, 0, 223, 434, 623, 782, 901, 975, 1000, 975, 901, 782, 623, 434, 223, 0, -223, -434, -623, -782, -901, -975};
        resultId = new int[7];
        resultQty = new int[7];
        resultN = 0;
        wlR = new Random();
        wlNormal = new int[]{1731, 1732, 1553, 1693, 1632, 1741, 1742, 1743, 1476, 1657, 1667, 1503, 1504, 1744, 1745, 1746, 1587, 1590, 1557};
        wlVip = new int[]{1669, 1670, 1675, 1679, 1680, 1751, 1502, 1539, 1531, 1562, 1574, 1577, 1687, 1688, 1689, 1467, 1722, 1681, 1702, 1713, 1735, 1603, 1733, 1734, 1724, 1711, 1550, 1551, 1573, 1631, 1458, 1609, 1613, 1039, 1040, 1046, 1107, 1114, 1188, 1202, 1203, 1207, 1224, 1225, 1226, 1243, 1244, 1256, 1318, 1347, 1414, 1435, 1452, 1482, 1497, 1564, 1568, 1596, 1597, 1611, 1620, 1621, 1622, 1629, 1630, 1633, 1654, 1668, 1682, 1683, 1686, 1712, 1714, 1727, 1729, 1748, 78, 467, 468, 469, 470, 471, 740, 741, 745, 766, 767, 768, 769, 770, 771, 772, 773, 774, 775, 776, 777, 778, 779, 780, 781, 782, 783, 784, 785, 786, 787, 788, 789, 790, 791, 792, 793, 794, 800, 801, 802, 803, 804, 805, 814, 815, 816, 817, 822, 823, 852, 865, 954, 955, 966, 982, 983, 994, 995, 996, 997, 998, 999, 1000, 1001, 1007, 1013, 1021, 1022, 1023, 1024, 1025, 1026, 1027, 1028, 1030, 1031, 1047, 1100, 1108, 1109, 1110, 1111, 1112, 1113, 1128, 1129, 1130, 1137, 1138, 1139, 1140, 1142, 1149, 1158, 1159, 1160, 1161, 1162, 1163, 1164, 1185, 1186, 1197, 1206, 1213, 1223, 1230, 1231, 1254, 1301, 1303, 1344, 1358, 1359, 1360, 1361, 1386, 1456, 1478, 1479, 1515, 1519, 1520, 1572, 1617, 1618, 1619, 1623, 1624, 1626, 1694, 1699, 1706, 1721, 1772, 1773, 1806, 346, 347, 348, 349, 350, 351, 396, 532, 733, 734, 735, 743, 744, 746, 795, 849, 897, 920, 1092, 1131, 1144, 1172, 1252, 1253, 1272, 1273, 1345, 1346, 1363, 1443, 1455, 1465, 1466, 1468, 1477, 1487, 1513, 1534, 1541, 1554, 1555, 1563, 1578, 1625, 1676, 1677, 1678, 1704, 1749};
        wlAll = new int[]{1731, 1732, 1553, 1693, 1632, 1741, 1742, 1743, 1476, 1657, 1667, 1503, 1504, 1744, 1745, 1746, 1587, 1590, 1557, 1669, 1670, 1675, 1679, 1680, 1751, 1502, 1539, 1531, 1562, 1574, 1577, 1687, 1688, 1689, 1467, 1722, 1681, 1702, 1713, 1735, 1603, 1733, 1734, 1724, 1711, 1550, 1551, 1573, 1631, 1458, 1609, 1613, 1039, 1040, 1046, 1107, 1114, 1188, 1202, 1203, 1207, 1224, 1225, 1226, 1243, 1244, 1256, 1318, 1347, 1414, 1435, 1452, 1482, 1497, 1564, 1568, 1596, 1597, 1611, 1620, 1621, 1622, 1629, 1630, 1633, 1654, 1668, 1682, 1683, 1686, 1712, 1714, 1727, 1729, 1748, 78, 467, 468, 469, 470, 471, 740, 741, 745, 766, 767, 768, 769, 770, 771, 772, 773, 774, 775, 776, 777, 778, 779, 780, 781, 782, 783, 784, 785, 786, 787, 788, 789, 790, 791, 792, 793, 794, 800, 801, 802, 803, 804, 805, 814, 815, 816, 817, 822, 823, 852, 865, 954, 955, 966, 982, 983, 994, 995, 996, 997, 998, 999, 1000, 1001, 1007, 1013, 1021, 1022, 1023, 1024, 1025, 1026, 1027, 1028, 1030, 1031, 1047, 1100, 1108, 1109, 1110, 1111, 1112, 1113, 1128, 1129, 1130, 1137, 1138, 1139, 1140, 1142, 1149, 1158, 1159, 1160, 1161, 1162, 1163, 1164, 1185, 1186, 1197, 1206, 1213, 1223, 1230, 1231, 1254, 1301, 1303, 1344, 1358, 1359, 1360, 1361, 1386, 1456, 1478, 1479, 1515, 1519, 1520, 1572, 1617, 1618, 1619, 1623, 1624, 1626, 1694, 1699, 1706, 1721, 1772, 1773, 1806, 346, 347, 348, 349, 350, 351, 396, 532, 733, 734, 735, 743, 744, 746, 795, 849, 897, 920, 1092, 1131, 1144, 1172, 1252, 1253, 1272, 1273, 1345, 1346, 1363, 1443, 1455, 1465, 1466, 1468, 1477, 1487, 1513, 1534, 1541, 1554, 1555, 1563, 1578, 1625, 1676, 1677, 1678, 1704, 1749};
        wlMaxHp = new int[]{30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 15, 10, 5, 5, 5, 5, 8, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 10, 15, 15, 10, 10, 15, 15, 10, 15, 10, 15, 15, 10, 10, 10, 10, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 5, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 18, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 10, 15, 15, 10, 15, 15, 15, 15, 15, 15, 10};
        wlMaxKi = new int[]{30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 15, 10, 5, 5, 5, 5, 8, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 10, 15, 15, 10, 10, 15, 15, 10, 18, 10, 15, 15, 10, 10, 10, 10, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 5, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 10, 15, 15, 10, 15, 15, 15, 15, 15, 15, 10};
        wlMaxDmg = new int[]{30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 18, 10, 5, 5, 5, 5, 8, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 10, 15, 15, 10, 10, 15, 15, 10, 15, 10, 15, 15, 10, 10, 10, 10, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 5, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 10, 15, 15, 10, 15, 15, 15, 15, 15, 15, 10};
    }

    public static void paintBeamBehind(Graphics graphics) {
        if (state == 3 && graphics != null) {
            screenW = graphics.getClipWidth();
            screenH = graphics.getClipHeight();
            behindPass = true;
            int n2 = GodWheel.circleCenterX();
            int n3 = GodWheel.groundY();
            int n4 = GodWheel.circleRadius(n3);
            int n5 = GodWheel.circleCenterY(n4);
            int n6 = (int)(ServerGameClock.nowMillis() - stateAt);
            for (int i = 0; i < 7; ++i) {
                int n7 = i * 4;
                int n8 = n2 + CX[n7] * n4 / 1000;
                int n9 = n5 + CY[n7] * n4 / 1000;
                if (picked[i]) {
                    GodWheel.drawRewardFlight(graphics, i, GodWheel.dropXForIndex(pickOrder[i]), GodWheel.dropYForIndex(pickOrder[i], n3), n6);
                    continue;
                }
                int n10 = i % 2 == 0 ? 1 : -1;
                int n11 = n8 + n10 * n6 / 3;
                int n12 = n9 - (i % 3 + 1) * n6 / 14;
                GodWheel.drawBall(graphics, n11, n12, i + 1, false);
            }
            behindPass = false;
            return;
        }
        behindPass = false;
    }

    private static void drawItemIcon(Graphics graphics, int n2, int n3, int n4) {
        try {
            bK bK2 = bW.a((short)n2);
            if (bK2 != null && bK2.ak != -1) {
                q_0 q_02 = new q_0();
                q_02.a = graphics;
                aq_0.b(q_02, bK2.ak, n3, n4, 0, 3);
            } else {
                graphics.setColor(16766720);
                graphics.fillArc(n3 - 7, n4 - 7, 14, 14, 0, 360);
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    private static void paintWheelHud(Graphics graphics) {
        try {
            String string;
            a.a.H h = GodWheel.player();
            if (h == null) {
                return;
            }
            int n2 = graphics.getClipWidth();
            q_0 q_02 = new q_0();
            q_02.a = graphics;
            c_0 c_02 = c_0.a_c_0_a();
            int n3 = n2 - 240;
            q_02.p(13524492);
            q_02.e(n3, 0, 240, 15);
            q_02.a(aa_0.var_javax_microedition_lcdui_Image_ag, n3 + 11, 8, 3);
            q_02.a(aa_0.var_javax_microedition_lcdui_Image_ai, n3 + 90, 7, 3);
            q_02.a(aa_0.var_javax_microedition_lcdui_Image_aj, n3 + 150, 8, 3);
            if (c_02 != null) {
                bP.n.a(q_02, c_02.var_java_lang_String_e, n3 + 24, 2, 0, bP.o);
                bP.n.a(q_02, c_02.var_java_lang_String_f, n3 + 100, 2, 0, bP.o);
                bP.n.a(q_02, c_02.var_java_lang_String_g, n3 + 160, 2, 0, bP.o);
            }
            int n4 = mode == 1 ? 820 : 821;
            q_02.a(aa_0.var_javax_microedition_lcdui_Image_ah, n3 + 200, 8, 3);
            int n5 = GodWheel.countItem(h, n4);
            bP.n.a(q_02, String.valueOf(n5), n3 + 210, 2, 0, bP.o);
            int n6 = GodWheel.pickedCount();
            int n7 = n6 > n5 ? n5 : n6;
            int n8 = n6 - n7;
            int n9 = n2 - 140;
            q_02.p(11837316);
            q_02.e(n9, 15, 140, 15);
            if (mode == 1) {
                q_02.a(aa_0.var_javax_microedition_lcdui_Image_ag, n9 + 21, 23, 3);
                StringBuffer stringBuffer = new StringBuffer("-").append(n8 * 100);
                if (n8 != 0) {
                    stringBuffer = stringBuffer.append("k");
                }
                string = stringBuffer.toString();
            } else {
                q_02.a(aa_0.var_javax_microedition_lcdui_Image_aj, n9 + 21, 22, 3);
                q_02.a(aa_0.var_javax_microedition_lcdui_Image_ai, n9 + 18, 22, 3);
                string = "-" + n8 * 100;
            }
            bP.p.a(q_02, string, n9 + 30, 17, 0, bP.o);
            q_02.a(aa_0.var_javax_microedition_lcdui_Image_ah, n9 + 80, 22, 3);
            bP.p.a(q_02, "-" + n7, n9 + 90, 17, 0, bP.o);
            if (state == 4 && resultN > 0) {
                int n10 = resultN * 22 + 8;
                int n11 = (n2 - n10) / 2;
                graphics.setColor(13025999);
                graphics.fillRect(n11, 58, n10, 36);
                graphics.setColor(0x646464);
                graphics.drawRect(n11, 58, n10, 36);
                for (int i = 0; i < resultN; ++i) {
                    int n12 = n11 + 15 + i * 22;
                    GodWheel.drawItemIcon(graphics, resultId[i], n12, 76);
                    int n13 = resultQty[i];
                }
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void drawRewardFlight(Graphics graphics, int n2, int n3, int n4, int n5) {
        int n6 = pickOrder[n2];
        if (n6 >= 0 && n6 < resultN) {
            int n7 = 2000 + (GodWheel.dropCenterX() + 24 - n3) * 4;
            if (n7 < 2000) {
                n7 = 2000;
            }
            if (n7 > 2250) {
                n7 = 2250;
            }
            if (n5 >= n7) {
                int n8 = n5 - n7;
                if (n8 >= 900) return;
                int n9 = 490 - am.kZ;
                int n10 = 378 - am.la;
                int n11 = n3 + (n9 - n3) * n8 / 900;
                int n12 = n4 + (n10 - n4) * n8 / 900;
                int n13 = n8 * (900 - n8) / 12000;
                GodWheel.drawItemIcon(graphics, resultId[n6], n11, n12 - n13);
                return;
            }
        }
        GodWheel.drawBall(graphics, n3, n4, n2 + 1, true);
    }

    public static boolean isSideShopActive() {
        return sideShopOpen && sideShopItems != null && c_0.a_c_0_a().var_a_ab_arr_arr_a != null && c_0.a_c_0_a().var_a_ab_arr_arr_a.length != 0 && c_0.a_c_0_a().var_a_ab_arr_arr_a[0] == sideShopItems;
    }

    public static String sideDropLabel() {
        if (GodWheel.isSideShopActive()) {
            return "B\u1ecf";
        }
        return aA.ck;
    }

    private static ab makeSideShopItem(int n2) {
        bK bK2 = bW.a((short)n2);
        if (bK2 == null) {
            return null;
        }
        ab ab2 = new ab();
        ab2.a = bK2;
        ab2.jk = 99;
        ab2.jo = 0;
        ab2.jq = 0;
        ab2.M = 0L;
        ab2.b = new H[0];
        if (bK2.aK == 5) {
            ab2.g(y.a(n2), y.b(n2), y.c(n2), -1);
        }
        return ab2;
    }

    public static void openSideShop() {
        int n2;
        GodWheel.syncChest();
        y.fI();
        r_0 r_02 = r_0.a();
        if (r_02 != null && r_02.var_a_a_H_b != null) {
            v_0.n(r_02.var_a_a_H_b);
        }
        int n3 = 0;
        for (n2 = 0; n2 < chestN; ++n2) {
            if (bW.a((short)chestId[n2]) == null) continue;
            ++n3;
        }
        sideShopItems = new ab[n3];
        sideShopIndex = new int[n3];
        int n4 = 0;
        for (n2 = 0; n2 < chestN; ++n2) {
            ab ab2 = GodWheelFix.makeSideShopItem(chestId[n2]);
            if (ab2 != null) {
                ab2.jk = chestQty[n2];
                ab2.jj = n4;
            }
            if (ab2 == null) continue;
            GodWheel.sideShopItems[n4] = ab2;
            GodWheel.sideShopIndex[n4] = n2;
            ++n4;
        }
        c_0.a_c_0_a().var_a_ab_arr_arr_a = new ab[][]{sideShopItems};
        if (ai_0.var_a_aa_0_a == null) {
            return;
        }
        if (ai_0.jZ > aa_0.id * 2) {
            ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e = new String[1][];
            ai_0.var_a_aa_0_b = new aa_0();
            ai_0.var_a_aa_0_b.var_java_lang_String_arr_arr_arr_a[7] = new String[][]{{""}};
            ai_0.var_a_aa_0_b.bb();
            ai_0.var_a_aa_0_b.bq();
        } else {
            ai_0.var_a_aa_0_b = null;
            ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e = new String[2][];
            ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[1] = aA.Q;
        }
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e[0] = new String[]{"R\u01b0\u01a1ng ph\u1ee5", ""};
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_arr_a[1] = ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_e;
        aa_0.var_java_lang_String_W = "R\u01b0\u01a1ng ph\u1ee5";
        sideShopOpen = true;
        ai_0.var_a_aa_0_a.r(4);
        ai_0.var_a_aa_0_a.bq();
    }

    private static int findSideIndex(Object object) {
        if (object instanceof ab) {
            for (int i = 0; i < sideShopItems.length; ++i) {
                if (sideShopItems[i] != object) continue;
                return sideShopIndex[i];
            }
        }
        return -1;
    }

    private static void claimSideSlot(int n2) {
        a.a.H h;
        if (n2 >= 0 && n2 < chestN && (h = r_0.a().var_a_a_H_b) != null) {
            int n3 = chestId[n2];
            int n4 = chestQty[n2];
            if (!GodWheelCapsule.addInv(h, n3, n4)) {
                e_0.B("H\u00e0nh trang kh\u00f4ng \u0111\u1ee7 ch\u1ed7.");
            } else {
                GodWheel.savePlayer(h);
                GodWheelFix.removeChest(n2);
                e_0.B("b\u1ea1n \u0111\u00e3 nh\u1eadn " + GodWheel.itemName(n3));
                GodWheel.openSideShop();
            }
        }
    }

    private static void claimSideAll(int n2) {
        if (n2 >= 0 && n2 < chestN) {
            int n3;
            int n4 = chestId[n2];
            long l2 = 0L;
            for (n3 = 0; n3 < chestN; ++n3) {
                if (chestId[n3] != n4) continue;
                l2 += (long)chestQty[n3];
            }
            a.a.H h = r_0.a().var_a_a_H_b;
            if (h != null) {
                if (!GodWheelCapsule.addInv(h, n4, l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2)) {
                    e_0.B("H\u00e0nh trang kh\u00f4ng \u0111\u1ee7 ch\u1ed7.");
                } else {
                    for (n3 = chestN - 1; n3 >= 0; --n3) {
                        if (chestId[n3] != n4) continue;
                        GodWheelFix.removeChest(n3);
                    }
                    GodWheel.savePlayer(h);
                    GodWheel.saveChest();
                    e_0.B("b\u1ea1n \u0111\u00e3 nh\u1eadn " + GodWheel.itemName(n4));
                    GodWheel.openSideShop();
                }
            }
        }
    }

    private static void dropSideSlot(int n2) {
        if (n2 >= 0 && n2 < chestN) {
            GodWheelFix.removeChest(n2);
            GodWheel.openSideShop();
        }
    }

    public static boolean handleSideShopAction(int n2, Object object) {
        block0: {
            int n3;
            block3: {
                block2: {
                    block1: {
                        if (!GodWheel.isSideShopActive() || n2 != 30001 && n2 != 30002 && n2 != 30003 || (n3 = GodWheel.findSideIndex(object)) < 0) break block0;
                        if (n2 == 30001) break block1;
                        if (n2 == 30002) break block2;
                        break block3;
                    }
                    GodWheel.claimSideSlot(n3);
                    return true;
                }
                GodWheel.dropSideSlot(n3);
                return true;
            }
            GodWheel.claimSideAll(n3);
            return true;
        }
        return false;
    }

    public static void clearSideShop() {
        GodWheel.syncChest();
        if (chestN == 0) {
            e_0.B("R\u01b0\u01a1ng ph\u1ee5 \u0111ang tr\u1ed1ng.");
            GodWheel.openMenu();
            return;
        }
        chestN = 0;
        GodWheel.saveChest();
        sideShopOpen = false;
        e_0.B("\u0110\u00e3 x\u00f3a to\u00e0n b\u1ed9 R\u01b0\u01a1ng ph\u1ee5.");
        GodWheel.openMenu();
    }

    public static void onSideShopPanelClosed(aa_0 aa_02) {
        if (sideShopOpen && aa_02 == ai_0.var_a_aa_0_a) {
            sideShopOpen = false;
            sideShopItems = null;
            sideShopIndex = null;
        }
    }

    public static aE sideCommandHandler(aE aE2) {
        if (GodWheel.isSideShopActive()) {
            return SideShopHandler.INSTANCE;
        }
        return aE2;
    }

    private static int[] wlRollOne(int n2) {
        int[] nArray;
        int[] nArray2 = nArray = n2 == 1 ? wlNormal : wlVip;
        if (nArray.length == 0) {
            return new int[]{987, 1};
        }
        return new int[]{nArray[wlR.nextInt(nArray.length)], 1};
    }

    private static int wlIndexOf(int n2) {
        for (int i = 0; i < wlAll.length; ++i) {
            if (wlAll[i] != n2) continue;
            return i;
        }
        return -1;
    }

    private static boolean wlEmpty(w_0 w_02) {
        return w_02 == null || w_02.av();
    }

    private static int wlFreeCount(a.a.H h) {
        if (h == null || h.e == null) {
            return 0;
        }
        int n2 = 0;
        for (int i = 0; i < h.e.length; ++i) {
            if (!GodWheel.wlEmpty(h.e[i])) continue;
            ++n2;
        }
        return n2;
    }

    private static int wlFirstFree(a.a.H h) {
        if (h == null || h.e == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            if (!GodWheel.wlEmpty(h.e[i])) continue;
            return i;
        }
        return -1;
    }

    private static int wlRnd(int n2) {
        if (n2 <= 1) {
            return 1;
        }
        return 1 + wlR.nextInt(n2);
    }

    private static w_0 wlBuildReward(int n2, int n3) {
        w_0 w_02 = w_0.b(n2, 1, -1, 0);
        if (w_02 == null) {
            return null;
        }
        w_02.v(77, GodWheel.wlRnd(wlMaxHp[n3]));
        w_02.v(103, GodWheel.wlRnd(wlMaxKi[n3]));
        w_02.v(50, GodWheel.wlRnd(wlMaxDmg[n3]));
        if (wlR.nextInt(100) >= 5) {
            w_02.v(185, 1 + wlR.nextInt(3));
        }
        return w_02;
    }

    private static boolean wlLegacyAdd(a.a.H h, int n2, int n3) {
        int n4;
        if (n3 <= 0) {
            return true;
        }
        if (h == null || h.e == null) {
            return false;
        }
        for (n4 = 0; n4 < h.e.length; ++n4) {
            w_0 w_02 = h.e[n4];
            if (GodWheel.wlEmpty(w_02) || w_02.cG != n2 || w_02.xh <= 0) continue;
            long l2 = (long)w_02.xh + (long)n3;
            w_02.xh = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
            return true;
        }
        n4 = GodWheel.wlFirstFree(h);
        if (n4 < 0) {
            return false;
        }
        h.e[n4] = w_0.b(n2, n3, -1, 0);
        return h.e[n4] != null;
    }

    private static boolean wlAddInventory(a.a.H h, int n2, int n3) {
        if (n3 <= 0) {
            return true;
        }
        int n4 = GodWheel.wlIndexOf(n2);
        if (n4 < 0) {
            return GodWheel.wlLegacyAdd(h, n2, n3);
        }
        if (GodWheel.wlFreeCount(h) < n3) {
            return false;
        }
        for (int i = 0; i < n3; ++i) {
            int n5 = GodWheel.wlFirstFree(h);
            if (n5 < 0) {
                return false;
            }
            w_0 w_02 = GodWheel.wlBuildReward(n2, n4);
            if (w_02 == null) {
                return false;
            }
            h.e[n5] = w_02;
        }
        return true;
    }
}

