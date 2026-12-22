/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.W;
import a.a.A;
import a.a.F;
import a.a.J;
import a.a.O;
import a.a.V;
import a.a.aJ;
import a.a.e;
import a.a.e_0;
import a.a.f_0;
import a.a.g_0;
import a.a.h_0;
import a.a.j_0;
import a.a.l;
import a.a.m;
import a.a.p_0;
import a.a.t;
import a.a.u_0;
import a.a.x;
import a.aK;
import a.av_0;
import a.c_0;
import patch.ClanHollywoodBean;
import patch.ClanHollywoodBot;
import patch.KKRBDKB;
import patch.KKRClan;
import patch.WukongMountain;

/*
 * Renamed from a.a.a
 */
public final class a_0 {
    private static final String[] as = new String[8];
    private static int uy;

    private a_0() {
    }

    public static void s(av_0 arg0) {
        if (arg0 == null) {
            return;
        }
        byte by2 = arg0.as;
        if (by2 == -105 && WukongMountain.handleNativeEntry()) {
            V.aG(by2);
            return;
        }
        if (by2 == 69 && KKRBDKB.handleShipExit()) {
            V.aG(by2);
            return;
        }
        String string = a_0.e(by2);
        byte[] byArray = arg0.byte_arr_a();
        if (ClanHollywoodBean.handleAction(by2, byArray)) {
            V.aG(by2);
            return;
        }
        if (ClanHollywoodBot.handleAction(by2, byArray)) {
            V.aG(by2);
            return;
        }
        if (by2 == -91 && aJ.b(byArray)) {
            V.aG(by2);
            return;
        }
        if (KKRClan.handleAction(by2, byArray)) {
            V.aG(by2);
            return;
        }
        if (by2 == -105 && KKRBDKB.handleNativeEntry()) {
            V.aG(by2);
            return;
        }
        try {
            if (h_0.a((int)by2, byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: COMBAT/LOOT (" + by2 + ")");
                return;
            }
            if (by2 == 34 && h_0.e(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: SELECT_SKILL (34)");
                return;
            }
            if (by2 == -113 && h_0.f(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: SKILL_SHORTCUT (-113)");
                return;
            }
            if (by2 == -45 && p_0.y(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: SKILL_EFFECT (-45)");
                return;
            }
            if (by2 == 33 && F.s(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: NPC_OPEN (33)");
                return;
            }
            if (by2 == 112 && u_0.n(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: INTRINSIC_MENU (112)");
                return;
            }
            if (by2 == 32 && m.m(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: SHENRON_MENU (32)");
                return;
            }
            if (by2 == 32 && u_0.m(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: INTRINSIC_SELECT (32)");
                return;
            }
            if (by2 == 32 && F.m(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: NPC_SELECT (32)");
                return;
            }
            if (by2 == -34 && A.h(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: MAGIC_TREE (-34)");
                return;
            }
            if (by2 == -107 && l.j(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: DISCIPLE_INFO (-107)");
                return;
            }
            if (by2 == -108 && l.k(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: DISCIPLE_STATUS (-108)");
                return;
            }
            if (by2 == 125 && l.l(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: FUSION_ACK (125)");
                return;
            }
            if (by2 == 44 && l.i(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: MAP_CHAT (44)");
                return;
            }
            if (by2 == -81 && j_0.h(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: COMBINE (-81)");
                return;
            }
            if (by2 == 6 && O.x(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: ITEM_BUY (6)");
                return;
            }
            if (by2 == 7 && x.q(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: ITEM_SALE (7)");
                return;
            }
            if (by2 == -43 && x.p(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: ITEM_USE/THROW (-43)");
                return;
            }
            if (by2 == -40 && g_0.c(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: CHEST_MOVE (-40)");
                return;
            }
            if (by2 == -30 && x.r(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: POINT_UPGRADE (-30)");
                return;
            }
            if (by2 == -125 && J.b(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: POINT_INPUT (-125)");
                KKRBDKB.afterLevelInput();
                return;
            }
            if (by2 == -125 && f_0.b(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: CHEAT_INPUT (-125)");
                return;
            }
            if (by2 == -91 && e.a(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: CAPSULE_MAP_SELECT (-91)");
                return;
            }
            if (by2 == 66 && t.h(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: IMAGE_BY_NAME (66)");
                return;
            }
            if (by2 == 11 && a.a.c_0.h(byArray)) {
                System.out.println(">> OFFLINE ACTION LOCAL: MOB_DATA (11)");
                return;
            }
            if (a_0.l(by2)) {
                System.out.println(">> OFFLINE ACTION LOCAL: " + a_0.f(by2) + " (" + by2 + ")");
                return;
            }
            System.out.println(">> OFFLINE ACTION PENDING: " + a_0.f(by2) + " (" + by2 + ") -> " + string);
            a_0.y(string);
        }
        finally {
            V.aG(by2);
        }
    }

    private static boolean l(int n2) {
        return n2 == -39 || n2 == -38 || n2 == -63 || n2 == -87 || n2 == -92 || n2 == -77 || n2 == -66 || n2 == 11;
    }

    private static String e(int n2) {
        switch (n2) {
            case -105: 
            case -91: 
            case -34: 
            case -33: 
            case -23: {
                return "World";
            }
            case -60: 
            case -59: 
            case -20: 
            case -18: 
            case -16: 
            case -15: 
            case -4: 
            case 54: 
            case 67: {
                return "Combat";
            }
            case 22: 
            case 27: 
            case 32: 
            case 33: 
            case 38: 
            case 88: {
                return "NPC";
            }
            case -43: 
            case -40: 
            case -36: 
            case -35: 
            case -30: 
            case 6: 
            case 7: 
            case 40: {
                return "Inventory/Task";
            }
            case 41: 
            case 43: 
            case 96: 
            case 97: 
            case 98: {
                return "Task";
            }
            case -81: 
            case 14: {
                return "Upgrade";
            }
            case -58: 
            case -57: 
            case -56: 
            case -55: 
            case -54: 
            case -53: 
            case -52: 
            case -51: 
            case -50: 
            case -49: 
            case -47: 
            case 21: 
            case 44: 
            case 53: 
            case 75: 
            case 76: 
            case 77: 
            case 78: 
            case 79: 
            case 80: 
            case 91: 
            case 92: {
                return "Online-only";
            }
        }
        return "System";
    }

    private static String f(int n2) {
        switch (n2) {
            case -23: {
                return "MAP_CHANGE";
            }
            case -20: {
                return "ITEMMAP_PICK";
            }
            case -4: {
                return "PLAYER_ATTACK_MOB";
            }
            case 54: {
                return "PLAYER_ATTACK_NPC";
            }
            case 67: {
                return "PLAYER_ATTACK";
            }
            case -60: {
                return "PLAYER_ATTACK_PLAYER";
            }
            case -43: {
                return "USE_ITEM";
            }
            case -40: {
                return "MOVE_ITEM";
            }
            case -30: {
                return "SUB_COMMAND";
            }
            case 6: {
                return "ITEM_BUY";
            }
            case 7: {
                return "ITEM_SALE";
            }
            case 22: {
                return "MENU";
            }
            case 33: {
                return "OPEN_UI_MENU";
            }
            case 40: {
                return "TASK_GET";
            }
            case 41: {
                return "TASK_NEXT";
            }
            case 43: {
                return "TASK_UPDATE";
            }
            case -39: {
                return "FINISH_LOADMAP";
            }
            case -63: {
                return "GET_BAG";
            }
            case 13: {
                return "CLIENT_OK";
            }
            case 14: {
                return "CLIENT_OK_INMAP";
            }
        }
        return "CMD";
    }

    private static void y(String string) {
        W w;
        aK aK2;
        c_0 c_02;
        if ((string.equals("Combat") || string.equals("Online-only") || string.equals("System")) && (c_02 = c_0.a_c_0_a()) != null && (aK2 = c_02.var_a_aK_a) != null && (w = aK2.a) != null && w.K >= 24 && w.K <= 26) {
            return;
        }
        int n2 = 0;
        while (n2 < uy) {
            if (as[n2].equals(string)) {
                return;
            }
            ++n2;
        }
        if (uy < as.length) {
            a_0.as[a_0.uy++] = string;
        }
        e_0.B("Offline: " + string + " \u0111ang \u0111\u01b0\u1ee3c ho\u00e0n thi\u1ec7n");
    }
}

