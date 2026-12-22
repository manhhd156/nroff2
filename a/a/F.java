/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a.a.a.C
 */
package a.a;

import a.a.A;
import a.a.H;
import a.a.O;
import a.a.S;
import a.a.Z;
import a.a.a.B;
import a.a.a.C;
import a.a.a.c_0;
import a.a.a.d_0;
import a.a.aa;
import a.a.b_0;
import a.a.e;
import a.a.e_0;
import a.a.g_0;
import a.a.j_0;
import a.a.p_0;
import a.a.r_0;
import a.a.x_0;
import a.a.z_0;
import a.am;
import a.ay_0;
import a.ba;
import a.bv_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import patch.BhmShopCompact;
import patch.BillVegetaUltraEgoBoss;
import patch.CL;
import patch.ChilledGate;
import patch.DH23;
import patch.DT;
import patch.DailyQuest;
import patch.DeathArena;
import patch.EgoCerealGate;
import patch.GiftCodeSystem;
import patch.GodWheel;
import patch.KaioTravel;
import patch.LegendQuest;
import patch.NamekCycle;
import patch.PT;
import patch.PowerLimit;
import patch.RC;
import patch.WhisLadder;
import patch.WukongMountain;
import patch.YardratLogic;

public final class F {
    private static int xt = -1;

    private F() {
    }

    public static boolean s(byte[] byArray) {
        bv_0 bv_02;
        c_0.a a2;
        int n2;
        block30: {
            block29: {
                block28: {
                    Object object;
                    block27: {
                        block26: {
                            block25: {
                                block24: {
                                    block23: {
                                        if (DeathArena.onNpcOpenPacket(byArray)) {
                                            return true;
                                        }
                                        if (NamekCycle.onNpcOpenPacket(byArray)) {
                                            return true;
                                        }
                                        try {
                                            n2 = new DataInputStream(new ByteArrayInputStream(byArray)).readUnsignedShort();
                                            if (WukongMountain.onNpcOpen(n2, ba.pU)) {
                                                return true;
                                            }
                                            if (ChilledGate.onNpcOpen(n2, ba.pU)) {
                                                return true;
                                            }
                                            if (LegendQuest.onNpcOpen(n2, ba.pU)) {
                                                return true;
                                            }
                                            if (n2 == 47 && ba.pU == 156 && (object = am.a((short)47)) != null) {
                                                am.a(new String[]{"Tr\u1edf v\u1ec1\nL\u00e3nh \u0111\u1ecba Bang H\u1ed9i"}, (bv_0)object);
                                                a.d_0.a_d_0_a("Ta s\u1ebd \u0111\u01b0a ng\u01b0\u01a1i v\u1ec1", 100000, (bv_0)object);
                                                return true;
                                            }
                                            if (n2 == 10 && ba.pU == 153 && (object = am.a((short)10)) != null) {
                                                am.a(new String[]{"Tr\u1edf v\u1ec1\n\u0110\u1ea3o Kame"}, (bv_0)object);
                                                a.d_0.a_d_0_a("Ta c\u00f3 th\u1ec3 \u0111\u01b0a ch\u00e1u tr\u1edf v\u1ec1 \u0110\u1ea3o Kame.", 100000, (bv_0)object);
                                                return true;
                                            }
                                            KaioTravel.onOpen(n2, ba.pU);
                                            if (DT.handleNpcOpen(n2)) {
                                                return true;
                                            }
                                            if (n2 != 3) break block23;
                                            g_0.fr();
                                            return true;
                                        }
                                        catch (Exception exception) {
                                            System.out.println(">> OFFLINE NPC: unreadable NPC request");
                                            return false;
                                        }
                                    }
                                    if (n2 != 4) break block24;
                                    A.fr();
                                    return true;
                                }
                                if (n2 == 50) {
                                    xt = 50;
                                    aa.gR();
                                    return z_0.boolean_a(F.a(50));
                                }
                                if (n2 != 26) break block25;
                                if (b_0.ac()) {
                                    object = F.a(26);
                                    xt = 26;
                                    am.a(new String[]{"Bi\u1ebfn v\u1ec1", "T\u1eeb ch\u1ed1i"}, (bv_0)object);
                                    a.d_0.a_d_0_a("Ng\u01b0\u01a1i \u0111\u00e3 v\u01b0\u1ee3t qua Doanh tr\u1ea1i \u0110\u1ed9c Nh\u00e3n.", 100000, (bv_0)object);
                                } else {
                                    b_0.fl();
                                }
                                return true;
                            }
                            if (!x_0.P(n2)) break block26;
                            return true;
                        }
                        if (n2 != 16) break block27;
                        int n3 = C.aa((int)16);
                        if (n3 >= 0) {
                            O.ap(n3);
                        } else {
                            Z.c(16, "Hi\u1ec7n ch\u01b0a c\u00f3 m\u1eb7t h\u00e0ng offline.");
                        }
                        return true;
                    }
                    object = r_0.a().var_a_a_H_b;
                    a2 = C.a((int)n2, (int)ba.pU, (H)object);
                    if (a2 != null) break block28;
                    return true;
                }
                if (a2.aH != null) break block29;
                Z.c(n2, a2.hY);
                return true;
            }
            bv_02 = F.a(n2);
            if (bv_02 != null) break block30;
            Z.c(n2, a2.hY);
            return true;
        }
        xt = n2;
        am.a(a2.aH, bv_02);
        a.d_0.a_d_0_a(a2.hY, 100000, bv_02);
        return true;
    }

    public static boolean m0(byte[] byArray) {
        c_0.a a2;
        int n2;
        int n3;
        block52: {
            H h;
            block51: {
                block50: {
                    block53: {
                        block55: {
                            block56: {
                                block54: {
                                    block49: {
                                        if (EgoCerealGate.onPacket(byArray)) {
                                            return true;
                                        }
                                        if (WhisLadder.onNpcSelectPacket(byArray)) {
                                            return true;
                                        }
                                        if (YardratLogic.onNpcSelectPacket(byArray)) {
                                            return true;
                                        }
                                        if (NamekCycle.onNpcSelectPacket(byArray)) {
                                            return true;
                                        }
                                        try {
                                            byte[] arg0;
                                            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(arg0));
                                            n3 = dataInputStream.readUnsignedShort();
                                            n2 = dataInputStream.readUnsignedByte();
                                            BillVegetaUltraEgoBoss.onNpcSelect(n3, ba.pU, n2);
                                            if (WukongMountain.onNpcSelect(n3, ba.pU, n2)) {
                                                return true;
                                            }
                                            if (PowerLimit.onNpcSelect(n3, ba.pU, n2)) {
                                                return true;
                                            }
                                            if (GodWheel.onNpcSelect(n3, ba.pU, n2)) {
                                                return true;
                                            }
                                            if (BhmShopCompact.menuHandleSelect(n3, ba.pU, n2)) {
                                                return true;
                                            }
                                            if (ChilledGate.onNpcSelect(n3, ba.pU, n2)) {
                                                return true;
                                            }
                                            if (LegendQuest.onNpcSelect(n3, ba.pU, n2)) {
                                                return true;
                                            }
                                            if (n3 == 47 && ba.pU == 153 && n2 == 2) {
                                                aa.d(156, 60, 816);
                                                return true;
                                            }
                                            if (n3 == 47 && ba.pU == 156 && n2 == 0) {
                                                aa.d(153, 300, 432);
                                                return true;
                                            }
                                            if (n3 == 10 && ba.pU == 153) {
                                                if (n2 == 0) {
                                                    aa.d(5, 1000, 5);
                                                }
                                                return true;
                                            }
                                            if (KaioTravel.handle(n3, ba.pU, n2)) {
                                                return true;
                                            }
                                            if (n3 == xt) break block49;
                                            return false;
                                        }
                                        catch (Exception exception) {
                                            return false;
                                        }
                                    }
                                    if (n3 != 62 || ba.pU != 140) break block53;
                                    if (n2 != 0) break block54;
                                    PT.showGuide();
                                    break block55;
                                }
                                if (n2 != 1) break block56;
                                if (PT.startChallenge() && !a.a.d_0.startPotageClone()) {
                                    PT.spawnFailed();
                                }
                                break block55;
                            }
                            if (n2 != 2) break block53;
                        }
                        return true;
                    }
                    if (n3 == 55 && ba.pU == 48) {
                        if (n2 == 2) {
                            CL.exchangeFood();
                            return true;
                        }
                        if (n2 == 3) {
                            CL.openDestroyShop();
                            return true;
                        }
                    }
                    if (n3 == 50) {
                        return z_0.a(n2, F.a(50));
                    }
                    if (n3 != 26) break block50;
                    if (n2 == 0) {
                        return b_0.ad();
                    }
                    return true;
                }
                h = r_0.a().var_a_a_H_b;
                if (h != null) break block51;
                return false;
            }
            a2 = C.a((int)n3, (int)ba.pU, (H)h);
            if (a2 != null && a2.aH != null && n2 < a2.aH.length) break block52;
            return false;
        }
        if (n3 == 21 && ba.pU == 5) {
            if (n2 == 3) {
                RC.openDecompose();
                return true;
            }
            if (n2 == 4) {
                RC.openRecycle();
                return true;
            }
        }
        switch (a2.df[n2]) {
            case 1: {
                if (a2.dg[n2] >= 0) {
                    O.ap(a2.dg[n2]);
                    break;
                }
                e_0.B("Ch\u1ee9c n\u0103ng n\u00e0y ch\u01b0a c\u00f3 trong b\u1ea3n offline");
                break;
            }
            case 2: {
                O.gn();
                break;
            }
            case 3: {
                F.at(a2.dg[n2]);
                break;
            }
            case 4: {
                ay_0.offlineWarpOrDirect(a2.dg[n2], 200, 336, n3);
                break;
            }
            case 5: {
                if (GiftCodeSystem.tryHandle(n3, ba.pU, n2)) break;
                DailyQuest.handleOfflineAction(n3, ba.pU, n2);
                break;
            }
            case 6: {
                a.a.d_0.boolean_r(a2.dg[n2]);
                break;
            }
            case 7: {
                Z.c(n3, "20 n\u0103m tr\u01b0\u1edbc b\u1ecdn Android s\u00e1t th\u1ee7 \u0111\u00e3 \u0111\u00e1nh b\u1ea1i nh\u00f3m b\u1ea3o v\u1ec7 tr\u00e1i \u0111\u1ea5t c\u1ee7a S\u00f4ngoku v\u00e0 Ca\u0111\u00edc, P\u00f4c\u00f4l\u00f4 ...\nRi\u00eang S\u00f4ngoku v\u00ec b\u1ec7nh tim n\u00ean \u0111\u00e3 ch\u1ebft tr\u01b0\u1edbc \u0111\u00f3 n\u00ean kh\u00f4ng th\u1ec3 tham gia tr\u1eadn \u0111\u00e1nh...\nT\u1eeb \u0111\u00f3 \u0111\u1ebfn nay b\u1ecdn ch\u00fang t\u00e0n ph\u00e1 Tr\u00e1i \u0110\u1ea5t kh\u00f4ng h\u1ec1 th\u01b0\u01a1ng ti\u1ebfc\nCh\u00e1u v\u00e0 m\u1eb9 may m\u1eafn s\u1ed1ng s\u00f3t nh\u1edd l\u1ea9n tr\u1ed1n t\u1ea1i t\u1ea7ng h\u1ea7m c\u1ee7a c\u00f4ng ty Capsule...\nCh\u00e1u tuy c\u0169ng l\u00e0 si\u00eau xayda nh\u01b0ng c\u0169ng kh\u00f4ng th\u1ec3 l\u00e0m g\u00ec \u0111\u01b0\u1ee3c b\u1ecdn Android s\u00e1t th\u1ee7...\nCh\u1ec9 c\u00f3 S\u00f4ngoku m\u1edbi c\u00f3 th\u1ec3 \u0111\u00e1nh b\u1ea1i b\u1ecdn ch\u00fang\nm\u1eb9 ch\u00e1u \u0111\u00e3 ch\u1ebf t\u1ea1o th\u00e0nh c\u00f4ng c\u1ed7 m\u00e1y th\u1eddi gian\nv\u00e0 ch\u00e1u quay v\u1ec1 qu\u00e1 kh\u1ee9 \u0111\u1ec3 c\u1ee9u S\u00f4ngoku...\nB\u1ec7nh c\u1ee7a G\u00f4ku \u1edf qu\u00e1 kh\u1ee9 l\u00e0 nan y, nh\u01b0ng v\u1edbi tr\u00ecnh \u0111\u1ed9 y h\u1ecdc t\u01b0\u01a1ng lai ch\u1ec9 c\u1ea7n u\u1ed1ng thu\u1ed1c l\u00e0 kh\u1ecfi...\nH\u00e3y \u0111i theo ch\u00e1u \u0111\u1ebfn t\u01b0\u01a1ng lai gi\u00fap nh\u00f3m c\u1ee7a G\u00f4ku \u0111\u00e1nh b\u1ea1i b\u1ecdn Android s\u00e1t th\u1ee7\nKhi n\u00e0o ch\u00fa c\u1ea7n s\u1ef1 gi\u00fap \u0111\u1ee1 c\u1ee7a ch\u00e1u h\u00e3y \u0111\u1ebfn \u0111\u00e2y nh\u00e9");
                break;
            }
            case 8: {
                Z.c(n3, "\u0110\u00e2y l\u00e0 c\u0103n c\u1ee9 c\u1ee7a Babi\u0111\u00e2y, n\u01a1i s\u1ee9c m\u1ea1nh c\u1ee7a m\u1ecdi ng\u01b0\u1eddi \u0111\u1ec1u b\u1ecb phong \u1ea5n.\nH\u00e3y \u0111\u00e1nh b\u1ea1i boss 10 l\u1ea7n \u1edf m\u1ed7i t\u1ea7ng \u0111\u1ec3 ho\u00e0n th\u00e0nh m\u1ee5c ti\u00eau.\nSau \u0111\u00f3 n\u00f3i chuy\u1ec7n v\u1edbi \u00d4sin v\u00e0 ch\u1ecdn xu\u1ed1ng t\u1ea7ng d\u01b0\u1edbi.\nT\u1ea1i ph\u00f2ng ch\u1ec9 huy, phong \u1ea5n s\u1ebd gi\u1ea3i ph\u00f3ng Mab\u01b0.\nH\u1ea1 Mab\u01b0 10 l\u1ea7n r\u1ed3i tr\u1edf v\u1ec1 \u0110\u1ea1i h\u1ed9i v\u00f5 thu\u1eadt b\u00e1o c\u00e1o v\u1edbi \u00d4sin.");
                break;
            }
            case 9: {
                p_0.go();
                break;
            }
            case 10: {
                p_0.gp();
                break;
            }
            case 11: {
                j_0.ap(a2.dg[n2]);
                break;
            }
            case 12: {
                DT.enterFromGuard();
                break;
            }
        }
        return true;
    }

    private static bv_0 a(int n2) {
        int n3 = 0;
        while (n3 < am.var_a_O_Y.size()) {
            bv_0 bv_02 = (bv_0)am.var_a_O_Y.elementAt(n3);
            if (bv_02 != null && bv_02.var_a_o_0_a != null && bv_02.var_a_o_0_a.cU == n2) {
                return bv_02;
            }
            ++n3;
        }
        String[] stringArray = d_0.a(B.u, n2);
        int n4 = stringArray == null || stringArray.length < 6 ? 0 : d_0.b(stringArray[5], 0);
        return new bv_0(n2, 0, -100, 100, n2, n4);
    }

    private static void at(int n2) {
        int arg0;
        if (n2 == 165) {
            S.i(n2, e.v(n2), 5);
            return;
        }
        if (n2 == 80 || n2 == 131) {
            S.i(n2, 870, 5);
            return;
        }
        if (arg0 == 68) {
            S.i(arg0, 90, 5);
        } else if (arg0 == 109) {
            S.i(arg0, 295, 5);
        } else if (arg0 == 19) {
            S.i(arg0, 1100, 5);
        } else if (arg0 >= 21 && (arg0 <= 26 || arg0 == 84)) {
            S.i(arg0, e.v(arg0), 5);
        } else {
            aa.d(arg0, 200, 336);
        }
    }

    public static boolean m(byte[] byArray) {
        return DH23.handleNpcPacket(byArray);
    }

    public static int energyMapPos(int n2) {
        return e.v(n2);
    }
}

