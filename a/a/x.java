/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.D;
import a.W;
import a.a.A;
import a.a.FusionAppearance;
import a.a.H;
import a.a.I;
import a.a.O;
import a.a.V;
import a.a.d_0;
import a.a.e;
import a.a.e_0;
import a.a.g_0;
import a.a.h_0;
import a.a.l;
import a.a.p_0;
import a.a.q_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x_0;
import a.a.y;
import a.a.z_0;
import a.aK;
import a.ai_0;
import a.al;
import a.am;
import a.bE;
import a.bK;
import a.bW;
import a.ba;
import a.c_0;
import a.l_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import patch.BadgeTitleStatBonus;
import patch.BeanPack;
import patch.CL;
import patch.CollectionOptionRuntime;
import patch.DestroyCapsuleUseSlot;
import patch.FusionStatFix;
import patch.GTLFix;
import patch.GreenDragonLeech;
import patch.GreenDragonUseBridge;
import patch.MasterEquipCompound;
import patch.MidAutumnBuff;
import patch.MidAutumnUseBox;
import patch.MonkeyTailRouter;
import patch.NewDisciple;
import patch.NewDisciple2;
import patch.PassiveTNSM;
import patch.PetSlotRegistry;
import patch.PlantInvasionQuest;
import patch.PorataCraft;
import patch.PowerLimit;
import patch.PrivateZone;
import patch.RC;
import patch.SatelliteSystem;
import patch.ServerGameClock;
import patch.TrainingOrder;
import patch.WhisMenuAdapter;
import patch.WolfHerculeBoss;
import patch.WoodChestBadgeBridge;
import patch.WukongMountain;

public final class x {
    private static long bq;
    private static long br;
    private static long bK;
    private static long bL;
    private static long bM;
    private static H c;
    private static w_0 a;
    private static boolean gG;
    private static long bN;
    private static long bO;
    private static final int[] cG;
    private static final long bP = 28800000L;

    static {
        cG = new int[]{213, 214, 215, 216, 217, 218, 219, 522, 671, 672};
    }

    private x() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean o(byte[] byArray) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            byte by2 = dataInputStream.readByte();
            byte by3 = dataInputStream.readByte();
            H h = r_0.a().var_a_a_H_b;
            if (h == null) {
                return false;
            }
            boolean bl2 = x.d(h);
            switch (by2) {
                case 0: {
                    bl2 = x.boolean_e(h, by3);
                    if (!bl2) break;
                    x_0.gG();
                    break;
                }
                case 1: {
                    bl2 = x.a(h.e, h.f, (int)by3, "R\u01b0\u01a1ng \u0111\u1ed3 \u0111\u00e3 \u0111\u1ea7y");
                    break;
                }
                case 3: {
                    bl2 = x.a(h.d, h.f, (int)by3, "R\u01b0\u01a1ng \u0111\u1ed3 \u0111\u00e3 \u0111\u1ea7y");
                    break;
                }
                case 4: {
                    bl2 = x.boolean_f(h, by3);
                    break;
                }
                case 5: {
                    bl2 = x.a(h.d, h.e, (int)by3, "H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y");
                    break;
                }
                case 6: 
                case 7: {
                    return l.i(by2, by3);
                }
                default: {
                    return true;
                }
            }
            if (bl2) {
                x.b(h, true);
                if (by2 == 0 || by2 == 1 || by2 == 3) {
                    g_0.d(h);
                }
            }
            return true;
        }
        catch (Exception exception) {
            return true;
        }
    }

    public static boolean p(byte[] byArray) {
        block79: {
            bK bK2;
            w_0 w_02;
            H h;
            int n2;
            byte by2;
            block78: {
                block77: {
                    block76: {
                        block75: {
                            block74: {
                                block73: {
                                    block72: {
                                        block71: {
                                            block70: {
                                                block69: {
                                                    block68: {
                                                        block67: {
                                                            block66: {
                                                                block65: {
                                                                    block64: {
                                                                        block63: {
                                                                            block62: {
                                                                                block61: {
                                                                                    DataInputStream dataInputStream;
                                                                                    block60: {
                                                                                        byte by3;
                                                                                        block58: {
                                                                                            block59: {
                                                                                                block55: {
                                                                                                    w_0 w_03;
                                                                                                    block57: {
                                                                                                        block56: {
                                                                                                            block54: {
                                                                                                                try {
                                                                                                                    dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                                                                                                                    by3 = dataInputStream.readByte();
                                                                                                                    by2 = dataInputStream.readByte();
                                                                                                                    n2 = dataInputStream.readByte();
                                                                                                                    h = r_0.a().var_a_a_H_b;
                                                                                                                    if (h != null) break block54;
                                                                                                                    return false;
                                                                                                                }
                                                                                                                catch (Exception exception) {
                                                                                                                    return true;
                                                                                                                }
                                                                                                            }
                                                                                                            x.d(h);
                                                                                                            if (by3 != 1) break block55;
                                                                                                            if (!x.ax()) break block56;
                                                                                                            e_0.B("Kh\u00f4ng th\u1ec3 b\u1ecf v\u1eadt ph\u1ea9m \u1edf \u0111\u00e2y");
                                                                                                            return true;
                                                                                                        }
                                                                                                        w_03 = x.a_a_w_0_a(h, (int)by2, n2);
                                                                                                        if (w_03 != null) break block57;
                                                                                                        return true;
                                                                                                    }
                                                                                                    ai_0.var_a_aa_0_a.a((byte)1, "B\u1ea1n ch\u1eafc ch\u1eafn mu\u1ed1n v\u1ee9t " + x.java_lang_String_c(w_03) + "?", by2, (byte)n2);
                                                                                                    return true;
                                                                                                }
                                                                                                if (by3 != 2) break block58;
                                                                                                if (!x.ax()) break block59;
                                                                                                return true;
                                                                                            }
                                                                                            w_0 w_04 = x.a_a_w_0_a(h, (int)by2, n2);
                                                                                            if (w_04 != null) {
                                                                                                w_04.clear();
                                                                                                x.b(h, true);
                                                                                                e_0.B("\u0110\u00e3 b\u1ecf v\u1eadt ph\u1ea9m");
                                                                                            }
                                                                                            return true;
                                                                                        }
                                                                                        if (by3 == 0 || by3 == 3) break block60;
                                                                                        return true;
                                                                                    }
                                                                                    if (n2 < 0) {
                                                                                        short s = dataInputStream.readShort();
                                                                                        n2 = x.int_h(h, s);
                                                                                        by2 = 1;
                                                                                    }
                                                                                    if (GreenDragonUseBridge.use(h, w_02 = x.a_a_w_0_a(h, (int)by2, n2))) {
                                                                                        return true;
                                                                                    }
                                                                                    if (WolfHerculeBoss.use(h, w_02)) {
                                                                                        return true;
                                                                                    }
                                                                                    H h2 = h;
                                                                                    w_0 w_05 = w_02;
                                                                                    if (PrivateZone.use(h2, w_05)) {
                                                                                        return true;
                                                                                    }
                                                                                    if (MidAutumnUseBox.use(h2, w_05)) {
                                                                                        return true;
                                                                                    }
                                                                                    if (MonkeyTailRouter.use(h2, w_05)) {
                                                                                        return true;
                                                                                    }
                                                                                    if (NewDisciple2.use(h, w_02)) {
                                                                                        return true;
                                                                                    }
                                                                                    if (NewDisciple.use(h, w_02)) {
                                                                                        return true;
                                                                                    }
                                                                                    if (SatelliteSystem.use(h, w_02)) {
                                                                                        return true;
                                                                                    }
                                                                                    if (BeanPack.use(h, w_02)) {
                                                                                        x.b(h, false);
                                                                                        return true;
                                                                                    }
                                                                                    if (w_02 != null && w_02.cG == 1016) {
                                                                                        x.c(h, 1016, 600000);
                                                                                        x.u(h);
                                                                                        x.a(h, by2, n2, 1016);
                                                                                        x.p(h);
                                                                                        c_0 c_02 = c_0.a_c_0_a();
                                                                                        c_02.var_long_c = c_02.var_long_d;
                                                                                        c_02.var_long_b = c_02.var_long_e;
                                                                                        h.xF = h.xH;
                                                                                        h.xG = h.xI;
                                                                                        PlantInvasionQuest.onOintmentUsed();
                                                                                        e_0.B("Thu\u1ed1c m\u1ee1 Ipana c\u00f3 hi\u1ec7u l\u1ef1c trong 10 ph\u00fat: +10% s\u1ee9c \u0111\u00e1nh g\u1ed1c, h\u1ed3i ph\u1ee5c HP v\u00e0 KI.");
                                                                                        return true;
                                                                                    }
                                                                                    if (w_02 != null) break block61;
                                                                                    return true;
                                                                                }
                                                                                if (w_02.cG == 638) {
                                                                                    x.c(h, 638, 5400000);
                                                                                    x.u(h);
                                                                                    x.a(h, by2, n2, 638);
                                                                                    e_0.B("B\u00ecnh Commeson c\u00f3 hi\u1ec7u l\u1ef1c 90 ph\u00fat, gi\u1ea3m 90% s\u00e1t th\u01b0\u01a1ng t\u1eeb qu\u00e1i.");
                                                                                    return true;
                                                                                }
                                                                                bK2 = bW.a((short)w_02.cG);
                                                                                if (bK2 != null) break block62;
                                                                                return true;
                                                                            }
                                                                            if (CL.requiredPower(bK2) <= h.bT) break block63;
                                                                            e_0.B("S\u1ee9c m\u1ea1nh kh\u00f4ng \u0111\u1ee7 y\u00eau c\u1ea7u");
                                                                            return true;
                                                                        }
                                                                        if (w_02.cG >= 663 && w_02.cG <= 667) {
                                                                            CL.useFood(h, w_02);
                                                                            return true;
                                                                        }
                                                                        if (w_02.cG == 1635) {
                                                                            x.c(h, 1635, 1800000);
                                                                            x.u(h);
                                                                            x.a(h, by2, n2, 1635);
                                                                            e_0.B("C\u1ecf b\u1ed1n l\u00e1 c\u00f3 hi\u1ec7u l\u1ef1c trong 30 ph\u00fat, t\u0103ng 20% t\u1ec9 l\u1ec7 r\u01a1i SKH");
                                                                            return true;
                                                                        }
                                                                        if (w_02.cG < 14 || w_02.cG > 20) break block64;
                                                                        a.a.m.C(w_02.cG);
                                                                        return true;
                                                                    }
                                                                    if (w_02.cG != 193 && w_02.cG != 194) break block65;
                                                                    if (w_02.cG == 193) {
                                                                        --w_02.xh;
                                                                        if (w_02.xh <= 0) {
                                                                            w_02.clear();
                                                                        }
                                                                        x.b(h, false);
                                                                    }
                                                                    e.fr();
                                                                    return true;
                                                                }
                                                                if (w_02.cG != 379) break block66;
                                                                x.c(h, 379, 1800000);
                                                                --w_02.xh;
                                                                if (w_02.xh <= 0) {
                                                                    w_02.clear();
                                                                }
                                                                x.r(h);
                                                                x.b(h, false);
                                                                System.out.println(">>>> OFFLINE ITEM TIME: detector 379 active for 1800s");
                                                                e_0.B("M\u00e1y d\u00f2 Capsule c\u00f3 hi\u1ec7u l\u1ef1c trong 30 ph\u00fat");
                                                                return true;
                                                            }
                                                            if (w_02.cG != 380) break block67;
                                                            x.b(h, (int)by2, n2);
                                                            return true;
                                                        }
                                                        if (!x.D(w_02.cG)) break block68;
                                                        x.a(h, w_02, (int)by2, n2);
                                                        return true;
                                                    }
                                                    if (w_02.cG != 1628) break block69;
                                                    x.c(h, 1628, 1800000);
                                                    x.s(h);
                                                    x.a(h, by2, n2, 1628);
                                                    e_0.B("B\u00f9a x2 TN,SM \u0111\u1ec7 t\u1eed +30 ph\u00fat (t\u1ed1i \u0111a 300 ph\u00fat)");
                                                    return true;
                                                }
                                                if (w_02.cG != 521) break block70;
                                                x.v(h);
                                                return true;
                                            }
                                            if (w_02.cG != 454 && w_02.cG != 921 && w_02.cG != 1819) break block71;
                                            l.x(w_02.cG);
                                            return true;
                                        }
                                        if (w_02.cG != 400) break block72;
                                        e_0.B("H\u00e3y chat: ten con la [t\u00ean mu\u1ed1n \u0111\u1eb7t]");
                                        return true;
                                    }
                                    if (w_02.cG != 401) break block73;
                                    if (l.ao()) {
                                        x.a(h, by2, n2, 401);
                                    }
                                    return true;
                                }
                                if (w_02.cG != 402 && w_02.cG != 403 && w_02.cG != 404 && w_02.cG != 759) break block74;
                                if (l.A(w_02.cG)) {
                                    x.a(h, by2, n2, w_02.cG);
                                }
                                return true;
                            }
                            if (w_02.cG != 568) break block75;
                            if (z_0.ay()) {
                                x.a(h, by2, n2, 568);
                            }
                            return true;
                        }
                        if (w_02.cG != 1758 && w_02.cG != 1759 && w_02.cG != 1760) break block76;
                        if (l.B(w_02.cG)) {
                            x.a(h, by2, n2, w_02.cG);
                        }
                        return true;
                    }
                    if (bK2.aK != 6) break block77;
                    int n3 = A.g(w_02);
                    int n4 = A.T(w_02.cG) + 1;
                    c_0 c_03 = c_0.a_c_0_a();
                    c_03.var_long_c = Math.min(c_03.var_long_d, c_03.var_long_c + (long)n3);
                    c_03.var_long_b = Math.min(c_03.var_long_e, c_03.var_long_b + (long)n3);
                    l.u(n3, n4);
                    --w_02.xh;
                    if (w_02.xh <= 0) {
                        w_02.clear();
                    }
                    h.xF = (int)c_03.var_long_c;
                    h.xG = (int)c_03.var_long_b;
                    x.b(h, false);
                    return true;
                }
                if (bK2.aK != 7 && bK2.aK != 37) break block78;
                if (x.b(h, w_02)) {
                    if (w_02.xh <= 0) {
                        w_02.clear();
                    }
                    I.E(h);
                    x.b(h, false);
                }
                return true;
            }
            int n5 = DestroyCapsuleUseSlot.slotFor(bK2, w_02.cG);
            if (by2 == 0 || n5 < 0) break block79;
            if (x.boolean_f(h, n2)) {
                x.b(h, true);
            }
            return true;
        }
        e_0.B("V\u1eadt ph\u1ea9m n\u00e0y ch\u01b0a th\u1ec3 s\u1eed d\u1ee5ng");
        return true;
    }

    public static boolean q(byte[] byArray) {
        long l2;
        w_0 w_02;
        H h;
        block9: {
            short s;
            byte by2;
            byte by3;
            block8: {
                block7: {
                    block6: {
                        try {
                            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                            by3 = dataInputStream.readByte();
                            by2 = dataInputStream.readByte();
                            s = dataInputStream.readShort();
                            h = r_0.a().var_a_a_H_b;
                            if (h != null) break block6;
                            return false;
                        }
                        catch (Exception exception) {
                            return true;
                        }
                    }
                    if (O.aA()) break block7;
                    e_0.B("H\u00e3y m\u1edf c\u1eeda h\u00e0ng \u0111\u1ec3 b\u00e1n \u0111\u1ed3");
                    return true;
                }
                w_02 = x.a_a_w_0_a(h, (int)by2, s);
                if (w_02 != null) break block8;
                return true;
            }
            l2 = x.a(w_02);
            if (by3 != 0) break block9;
            String string = "B\u1ea1n c\u00f3 mu\u1ed1n b\u00e1n\nx" + w_02.xh + " " + x.java_lang_String_c(w_02) + "\nv\u1edbi gi\u00e1 l\u00e0 " + l2 + " v\u00e0ng?";
            ai_0.var_a_aa_0_a.a(by2, string, s);
            return true;
        }
        h.bS += l2;
        O.a(h, w_02);
        w_02.clear();
        x.b(h, true);
        e_0.B("\u0110\u00e3 b\u00e1n v\u1eadt ph\u1ea9m");
        return true;
    }

    public static boolean r(byte[] byArray) {
        int n2;
        int n3;
        block5: {
            DataInputStream dataInputStream;
            block4: {
                try {
                    dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                    if (dataInputStream.readUnsignedByte() == 16) break block4;
                    return false;
                }
                catch (Exception exception) {
                    System.out.println(">> OFFLINE POINT: failed " + exception.toString());
                    return true;
                }
            }
            n3 = dataInputStream.readUnsignedByte();
            n2 = dataInputStream.readUnsignedShort();
            if (n2 > 0) break block5;
            return true;
        }
        x.c(n3, (long)n2);
        return true;
    }

    public static boolean b(int n2, long l2) {
        if (l2 <= 0L || l2 > Integer.MAX_VALUE) {
            e_0.B("S\u1ed1 ch\u1ec9 s\u1ed1 mu\u1ed1n c\u1ed9ng kh\u00f4ng h\u1ee3p l\u1ec7");
            return false;
        }
        long l3 = l2;
        if (n2 == 0 || n2 == 1) {
            l3 = x.long_c(l2) / 20L;
        }
        return x.b(n2, l3, l2);
    }

    private static long long_c(long l2) {
        long l3 = l2 - l2 % 20L;
        if (l2 - l3 >= 10L) {
            l3 += 20L;
        }
        return l3 < 20L ? 20L : l3;
    }

    public static boolean c(int n2, long l2) {
        return x.b(n2, l2, -1L);
    }

    private static boolean b(int n2, long l2, long l3) {
        long l4;
        H h = r_0.a().var_a_a_H_b;
        if (!PowerLimit.canSelfUpgrade(h, n2, l2)) {
            return false;
        }
        if (h == null) {
            return false;
        }
        if (l2 <= 0L || l2 > Integer.MAX_VALUE) {
            e_0.B("S\u1ed1 l\u1ea7n n\u00e2ng kh\u00f4ng h\u1ee3p l\u1ec7");
            return false;
        }
        V.L(h);
        if (n2 == 0) {
            l4 = (Integer.MAX_VALUE - (long)h.xx) / 20L;
        } else if (n2 == 1) {
            l4 = (Integer.MAX_VALUE - (long)h.xy) / 20L;
        } else if (n2 == 2) {
            l4 = Integer.MAX_VALUE - (long)h.xz;
        } else if (n2 == 3) {
            l4 = Integer.MAX_VALUE - (long)h.xA;
        } else if (n2 == 4) {
            l4 = Integer.MAX_VALUE - (long)h.xB;
        } else {
            return false;
        }
        if (l4 < 1L) {
            e_0.B("Ch\u1ec9 s\u1ed1 \u0111\u00e3 \u0111\u1ea1t gi\u1edbi h\u1ea1n l\u01b0u tr\u1eef");
            return false;
        }
        if (l2 > l4) {
            e_0.B("S\u1ed1 l\u1ea7n n\u00e2ng v\u01b0\u1ee3t gi\u1edbi h\u1ea1n c\u1ee7a ch\u1ec9 s\u1ed1");
            return false;
        }
        long l5 = x.a(h, n2, l2);
        if (l5 < 0L) {
            e_0.B("S\u1ed1 l\u1ea7n n\u00e2ng qu\u00e1 l\u1edbn, kh\u00f4ng th\u1ec3 t\u00ednh chi ph\u00ed an to\u00e0n");
            return false;
        }
        if (!x.a(h, l5)) {
            return false;
        }
        if (n2 == 0) {
            h.xx += (int)(l2 * 20L);
        } else if (n2 == 1) {
            h.xy += (int)(l2 * 20L);
        } else if (n2 == 2) {
            h.xz += (int)l2;
        } else if (n2 == 3) {
            h.xA += (int)l2;
        } else {
            h.xB += (int)l2;
        }
        x.b(h, true);
        x_0.gI();
        r_0.a().fL();
        System.out.println(">> OFFLINE POINT: type=" + n2 + " points=" + l2 + " cost=" + l5 + " potential=" + h.bU);
        if (l3 > 0L) {
            long l6 = n2 == 0 || n2 == 1 ? l2 * 20L : l2;
            String string = l6 == l3 ? "" : " (l\u00e0m tr\u00f2n t\u1eeb " + l3 + ")";
            e_0.B("\u0110\u00e3 c\u1ed9ng " + l6 + " " + x.k(n2) + string + ", d\u00f9ng " + l5 + " ti\u1ec1m n\u0103ng");
        } else {
            e_0.B("\u0110\u00e3 n\u00e2ng " + l2 + " l\u1ea7n, d\u00f9ng " + l5 + " ti\u1ec1m n\u0103ng");
        }
        return true;
    }

    private static String k(int n2) {
        if (n2 == 0) {
            return "HP g\u1ed1c";
        }
        if (n2 == 1) {
            return "KI g\u1ed1c";
        }
        if (n2 == 2) {
            return "s\u1ee9c \u0111\u00e1nh g\u1ed1c";
        }
        if (n2 == 3) {
            return "gi\u00e1p g\u1ed1c";
        }
        return "ch\u00ed m\u1ea1ng g\u1ed1c";
    }

    private static long a(H h, int n2, long l2) {
        if (n2 == 0 || n2 == 1) {
            long l3 = n2 == 0 ? h.xx : h.xy;
            long l4 = 2L * (l3 + 1000L) + 20L * l2 - 20L;
            return x.b(l2, l4);
        }
        if (n2 == 2) {
            long l5 = x.b(l2, 2L * (long)h.xz + l2 - 1L);
            return x.c(l5, 100L);
        }
        if (n2 == 3) {
            long l6 = x.b(l2, 2L * ((long)h.xA + 5L) + l2 - 1L);
            return x.c(l6, 100000L);
        }
        long l7 = (long)h.xB + 1L;
        if (l7 <= 0L) {
            return -1L;
        }
        return x.c(x.c(20000000L, l7), l7);
    }

    private static long b(long l2, long l3) {
        if (l2 < 0L || l3 < 0L) {
            return -1L;
        }
        if ((l2 & 1L) == 0L) {
            l2 /= 2L;
        } else {
            l3 /= 2L;
        }
        return x.c(l2, l3);
    }

    private static long c(long l2, long l3) {
        if (l2 < 0L || l3 < 0L || l2 != 0L && l3 > Long.MAX_VALUE / l2) {
            return -1L;
        }
        return l2 * l3;
    }

    private static boolean a(H h, long l2) {
        if (l2 < 0L || h.bU < l2) {
            e_0.B("Kh\u00f4ng \u0111\u1ee7 ti\u1ec1m n\u0103ng");
            return false;
        }
        h.bU -= l2;
        return true;
    }

    private static boolean b(H h, w_0 w_02) {
        int n2;
        int[] nArray = x.a(w_02.cG);
        if (nArray == null) {
            e_0.B("Kh\u00f4ng nh\u1eadn di\u1ec7n \u0111\u01b0\u1ee3c s\u00e1ch k\u1ef9 n\u0103ng");
            return false;
        }
        q_0.fI();
        W w = null;
        if (am.var_a_bH_arr_a != null && h.aX >= 0 && h.aX < am.var_a_bH_arr_a.length) {
            W[] wArray = am.var_a_bH_arr_a[h.aX].a;
            n2 = 0;
            while (n2 < wArray.length) {
                if (wArray[n2] != null && wArray[n2].K == nArray[0]) {
                    w = wArray[n2];
                    break;
                }
                ++n2;
            }
        }
        if (w == null || nArray[1] < 1 || nArray[1] > w.b.length) {
            e_0.B("S\u00e1ch kh\u00f4ng ph\u00f9 h\u1ee3p v\u1edbi nh\u00e2n v\u1eadt");
            return false;
        }
        int n3 = -1;
        n2 = 0;
        int n4 = -1;
        int n5 = 0;
        while (n5 < h.cP.length) {
            if (h.cP[n5] < 0) {
                if (n4 < 0) {
                    n4 = n5;
                }
            } else {
                aK aK2 = al.a((short)h.cP[n5]);
                if (aK2 != null && aK2.a != null && aK2.a.K == nArray[0]) {
                    n3 = n5;
                    n2 = aK2.og;
                    if (h.cQ[n5] <= n2) break;
                    n2 = h.cQ[n5];
                    break;
                }
            }
            ++n5;
        }
        if (nArray[1] != n2 + 1) {
            e_0.B(n2 >= nArray[1] ? "K\u1ef9 n\u0103ng \u0111\u00e3 h\u1ecdc" : "H\u00e3y h\u1ecdc c\u1ea5p " + (n2 + 1) + " tr\u01b0\u1edbc");
            return false;
        }
        if (n3 < 0) {
            n3 = n4;
        }
        if (n3 < 0) {
            e_0.B("Kh\u00f4ng c\u00f2n \u00f4 k\u1ef9 n\u0103ng");
            return false;
        }
        aK aK3 = w.b[nArray[1] - 1];
        int n6 = h.cP[n3];
        h.cP[n3] = aK3.Q;
        h.cQ[n3] = aK3.og;
        h.cR[n3] = 0;
        if (h.yi == n6 || h.yi < 0) {
            h.yi = aK3.Q;
        }
        --w_02.xh;
        e_0.B("\u0110\u00e3 h\u1ecdc " + w.H + " c\u1ea5p " + nArray[1]);
        return true;
    }

    private static int[] a(int n2) {
        if (n2 >= 66 && n2 <= 72) {
            int[] nArray = new int[2];
            nArray[1] = n2 - 65;
            return nArray;
        }
        if (n2 >= 79 && n2 <= 84) {
            return new int[]{2, n2 - 78};
        }
        if (n2 == 86) {
            return new int[]{2, 7};
        }
        if (n2 >= 87 && n2 <= 93) {
            return new int[]{4, n2 - 86};
        }
        if (n2 >= 94 && n2 <= 100) {
            return new int[]{1, n2 - 93};
        }
        if (n2 >= 101 && n2 <= 107) {
            return new int[]{3, n2 - 100};
        }
        if (n2 >= 108 && n2 <= 114) {
            return new int[]{5, n2 - 107};
        }
        if (n2 >= 115 && n2 <= 121) {
            return new int[]{6, n2 - 114};
        }
        if (n2 >= 122 && n2 <= 128) {
            return new int[]{7, n2 - 121};
        }
        if (n2 >= 129 && n2 <= 135) {
            return new int[]{8, n2 - 128};
        }
        if (n2 >= 300 && n2 <= 306) {
            return new int[]{9, n2 - 299};
        }
        if (n2 >= 307 && n2 <= 313) {
            return new int[]{10, n2 - 306};
        }
        if (n2 >= 314 && n2 <= 320) {
            return new int[]{13, n2 - 313};
        }
        if (n2 >= 321 && n2 <= 327) {
            return new int[]{14, n2 - 320};
        }
        if (n2 >= 328 && n2 <= 334) {
            return new int[]{11, n2 - 327};
        }
        if (n2 >= 335 && n2 <= 341) {
            return new int[]{12, n2 - 334};
        }
        if (n2 >= 434 && n2 <= 440) {
            return new int[]{19, n2 - 433};
        }
        if (n2 >= 474 && n2 <= 480) {
            return new int[]{18, n2 - 473};
        }
        if (n2 >= 481 && n2 <= 487) {
            return new int[]{17, n2 - 480};
        }
        if (n2 >= 488 && n2 <= 494) {
            return new int[]{20, n2 - 487};
        }
        if (n2 >= 495 && n2 <= 501) {
            return new int[]{22, n2 - 494};
        }
        if (n2 >= 502 && n2 <= 508) {
            return new int[]{23, n2 - 501};
        }
        if (n2 >= 509 && n2 <= 515) {
            return new int[]{21, n2 - 508};
        }
        if (n2 == 1341) {
            return new int[]{24, 1};
        }
        if (n2 == 1342) {
            return new int[]{26, 1};
        }
        if (n2 == 1343) {
            return new int[]{25, 1};
        }
        return null;
    }

    private static boolean boolean_e(H h, int n2) {
        boolean bl2;
        int n3;
        w_0 w_02;
        w_0 w_03 = w_02 = x.a(h.f, n2);
        if (w_02 == null) {
            return false;
        }
        bK bK2 = bW.a((short)w_02.cG);
        int n4 = n3 = bK2 == null ? -1 : (int)bK2.aK;
        int n5 = n3 >= 0 && n3 <= 5 ? n3 : (n3 == 32 ? 6 : -1);
        boolean bl3 = bl2 = x.d(w_02) && h.bc == 0;
        if (bl2) {
            e_0.B("Ch\u1ec9 c\u00f3 th\u1ec3 s\u1eed d\u1ee5ng c\u1ea3i trang n\u00e0y khi h\u1ee3p th\u1ec3");
        }
        if (!bl2 && n5 >= 0 && (h.d[n5] == null || h.d[n5].av()) && x.a(h, bK2)) {
            h.d[n5] = w_02;
            h.f[n2] = w_0.a();
            return true;
        }
        return x.a(h.f, h.e, n2, "H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y");
    }

    private static boolean boolean_f(H h, int n2) {
        w_0 w_02 = x.a(h.e, n2);
        if (x.bookSkill9Blocked(h, w_02)) {
            return false;
        }
        if (w_02 != null && w_02.cG == 2000) {
            RC.openActivationCapsule(h, w_02);
            return false;
        }
        if (WukongMountain.playerEquipBlocked(w_02)) {
            e_0.B("Ch\u1ec9 \u0111\u1ec7 t\u1eed m\u1edbi c\u00f3 th\u1ec3 s\u1eed d\u1ee5ng c\u1ea3i trang n\u00e0y.");
            return false;
        }
        if (w_02 != null) {
            if (WoodChestBadgeBridge.open(h, w_02)) {
                return false;
            }
            if (w_02.cG == 1655) {
                RC.openActivationCapsule(h, w_02);
                return false;
            }
        }
        if (w_02 == null) {
            return false;
        }
        if (w_02.cG == 380) {
            e_0.B("H\u00e3y s\u1eed d\u1ee5ng v\u1eadt ph\u1ea9m");
            return false;
        }
        bK bK2 = bW.a((short)w_02.cG);
        if (bK2 == null || !x.a(h, bK2)) {
            return false;
        }
        if (x.d(w_02) && h.bc == 0) {
            e_0.B("Ch\u1ec9 c\u00f3 th\u1ec3 s\u1eed d\u1ee5ng c\u1ea3i trang n\u00e0y khi h\u1ee3p th\u1ec3");
            return false;
        }
        int n3 = PetSlotRegistry.slotFor(bK2, w_02.cG);
        if (n3 < 0) {
            e_0.B("Trang b\u1ecb kh\u00f4ng ph\u00f9 h\u1ee3p");
            return false;
        }
        if (!w_02.aw() && w_02.xh > 1) {
            w_0 w_03 = h.d[n3];
            if (w_03 != null && !w_03.av()) {
                int n4 = x.a(h.e);
                if (n4 < 0) {
                    e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y");
                    return false;
                }
                h.e[n4] = w_03;
            }
            w_0 w_04 = w_02.b();
            w_04.xh = 1;
            --w_02.xh;
            h.d[n3] = w_04;
            return true;
        }
        w_0 w_05 = h.d[n3];
        h.d[n3] = w_02;
        h.e[n2] = w_05 == null ? w_0.a() : w_05;
        return true;
    }

    private static boolean a(H h, bK bK2) {
        if (bK2.aL < 3 && bK2.aL != h.aX) {
            e_0.B("Trang b\u1ecb kh\u00f4ng ph\u00f9 h\u1ee3p");
            return false;
        }
        if (CL.requiredPower(bK2) > h.bT) {
            e_0.B("S\u1ee9c m\u1ea1nh kh\u00f4ng \u0111\u1ee7 y\u00eau c\u1ea7u");
            return false;
        }
        return true;
    }

    private static boolean a(w_0[] w_0Array, w_0[] w_0Array2, int n2, String string) {
        w_0 w_02 = x.a(w_0Array, n2);
        if (w_02 == null) {
            return false;
        }
        int n3 = g_0.a(w_0Array2, w_02);
        if (n3 < 0) {
            e_0.B(string);
            return false;
        }
        if (w_0Array2[n3] != null && !w_0Array2[n3].av()) {
            w_0Array2[n3].xh += w_02.xh;
        } else {
            w_0Array2[n3] = w_02;
        }
        w_0Array[n2] = w_0.a();
        return true;
    }

    public static boolean d(H h) {
        if (h == null) {
            return false;
        }
        y.fI();
        boolean bl2 = false;
        int n2 = 0;
        while (n2 < h.d.length) {
            w_0 w_02 = h.d[n2];
            if (w_02 != null && !w_02.av() && !w_02.aw() && w_02.xh > 1) {
                int n3 = w_02.xh - 1;
                w_02.xh = 1;
                while (n3 > 0) {
                    int n4 = x.a(h.e);
                    w_0[] w_0Array = h.e;
                    if (n4 < 0) {
                        n4 = x.a(h.f);
                        w_0Array = h.f;
                    }
                    if (n4 < 0) {
                        w_02.xh += n3;
                        break;
                    }
                    w_0 w_03 = w_02.b();
                    w_03.xh = 1;
                    w_0Array[n4] = w_03;
                    --n3;
                    bl2 = true;
                }
            }
            ++n2;
        }
        bl2 |= x.b(h.e);
        return bl2 |= x.b(h.f);
    }

    private static boolean b(w_0[] w_0Array) {
        boolean bl2 = false;
        int n2 = 0;
        while (n2 < w_0Array.length) {
            w_0 w_02 = w_0Array[n2];
            if (w_02 != null && !w_02.av() && !w_02.aw() && w_02.xh > 1) {
                int n3 = w_02.xh - 1;
                w_02.xh = 1;
                while (n3 > 0) {
                    int n4 = x.a(w_0Array);
                    if (n4 < 0) {
                        w_02.xh += n3;
                        break;
                    }
                    w_0 w_03 = w_02.b();
                    w_03.xh = 1;
                    w_0Array[n4] = w_03;
                    --n3;
                    bl2 = true;
                }
            }
            ++n2;
        }
        return bl2;
    }

    private static int a(w_0[] w_0Array) {
        int n2 = 0;
        while (n2 < w_0Array.length) {
            if (w_0Array[n2] == null || w_0Array[n2].av()) {
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    public static boolean e(H h) {
        if (h == null || h.d == null) {
            return false;
        }
        int n2 = 0;
        while (n2 < h.d.length) {
            w_0 w_02 = h.d[n2];
            if (w_02 != null && !w_02.av()) {
                w_02.fU();
                int n3 = 0;
                while (n3 < w_02.xk) {
                    if (w_02.cE[n3] == 106) {
                        return true;
                    }
                    ++n3;
                }
            }
            ++n2;
        }
        return false;
    }

    public static void b(H h, boolean bl2) {
        V.d(h, bl2);
    }

    public static void p(H h) {
        long l2;
        long l3;
        int n2;
        int n3;
        int n4;
        w_0 w_02;
        x.q(h);
        long l4 = h.xx;
        long l5 = h.xy;
        long l6 = h.xz;
        long l7 = h.xA;
        int n5 = h.xB;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        int n10 = 5;
        w_0 w_03 = x.a(h);
        if (w_03 != null) {
            a = w_03;
            gG = true;
            n9 += x.M(w_03.cG);
        } else if (gG && x.boolean_c(a) && x.f(a) > 0) {
            n8 += x.M(x.a.cG);
        }
        n9 = GTLFix.getUnequippedBonus(h);
        n8 = 0;
        n9 = 0;
        l6 += TrainingOrder.attackBaseDelta(h);
        h.xJ = 0;
        h.xK = 0;
        h.xL = 0;
        h.xM = 0;
        h.xN = 0;
        h.xO = 0;
        h.xP = 0;
        h.xQ = 0;
        h.xR = 0;
        h.xS = 0;
        h.xT = 0;
        h.xU = 0;
        h.xV = 0;
        h.xW = 0;
        h.xX = 0;
        h.xY = 0;
        h.xZ = 0;
        h.ya = 0;
        h.yb = 0;
        h.yc = 0;
        h.yd = 0;
        h.ye = 5;
        h.gI = false;
        h.gJ = false;
        int n11 = 0;
        while (n11 < h.d.length) {
            w_02 = h.d[n11];
            if (w_02 != null && !w_02.av()) {
                w_02.fU();
                if (!x.d(w_02) || h.bc != 0) {
                    n4 = 0;
                    while (n4 < w_02.xk) {
                        n3 = w_02.cE[n4];
                        n2 = w_02.cF[n4];
                        if (w_02.cG >= 618 && w_02.cG <= 626 && (n3 == 147 || n3 == 77 || n3 == 103)) {
                            n2 = 3;
                        }
                        switch (n3) {
                            case 0: {
                                l6 += (long)n2;
                                break;
                            }
                            case 2: {
                                l4 += (long)n2 * 1000L;
                                l5 += (long)n2 * 1000L;
                                break;
                            }
                            case 3: {
                                h.yd += n2;
                                break;
                            }
                            case 6: {
                                l4 += (long)n2;
                                break;
                            }
                            case 7: {
                                l5 += (long)n2;
                                break;
                            }
                            case 14: {
                                n5 += n2;
                                break;
                            }
                            case 8: {
                                h.xX += n2;
                                break;
                            }
                            case 19: {
                                h.xW += n2;
                                break;
                            }
                            case 24: {
                                break;
                            }
                            case 25: {
                                h.gJ = true;
                                break;
                            }
                            case 26: {
                                break;
                            }
                            case 22: {
                                l4 += (long)n2 * 1000L;
                                break;
                            }
                            case 23: {
                                l5 += (long)n2 * 1000L;
                                break;
                            }
                            case 47: {
                                l7 += (long)n2;
                                break;
                            }
                            case 48: {
                                l4 += (long)n2;
                                l5 += (long)n2;
                                break;
                            }
                            case 49: 
                            case 50: 
                            case 147: {
                                n8 += n2;
                                break;
                            }
                            case 77: {
                                n6 += n2;
                                break;
                            }
                            case 80: {
                                h.xL += n2;
                                break;
                            }
                            case 81: {
                                h.xM += n2;
                                break;
                            }
                            case 94: {
                                h.xK += n2;
                                break;
                            }
                            case 95: {
                                h.xN += n2;
                                break;
                            }
                            case 96: {
                                h.xO += n2;
                                break;
                            }
                            case 97: {
                                h.xP += n2;
                                break;
                            }
                            case 98: {
                                h.xQ += n2;
                                break;
                            }
                            case 99: {
                                h.xR += n2;
                                break;
                            }
                            case 100: {
                                h.xS += n2;
                                break;
                            }
                            case 101: {
                                h.xT += n2;
                                break;
                            }
                            case 103: {
                                n7 += n2;
                                break;
                            }
                            case 104: {
                                h.xY += n2;
                                break;
                            }
                            case 105: {
                                h.gI = true;
                                break;
                            }
                            case 108: {
                                h.xJ += n2;
                                break;
                            }
                            case 111: {
                                h.xJ += n2 + 50;
                                break;
                            }
                            case 114: {
                                n10 += n10 * n2 / 100;
                                break;
                            }
                            case 117: 
                            case 226: {
                                if (n2 <= h.xZ) break;
                                h.xZ = n2;
                                break;
                            }
                            case 155: {
                                n9 += 50;
                                h.xT += n2;
                                h.xS += n2;
                                break;
                            }
                            case 159: {
                                if (n2 <= h.yc) break;
                                h.yc = n2;
                                break;
                            }
                            case 162: {
                                h.ya += n2;
                                break;
                            }
                            case 153: {
                                h.xU += n2;
                                break;
                            }
                            case 160: {
                                h.xV += n2;
                                break;
                            }
                            case 173: {
                                h.yb += n2;
                                h.xL += n2;
                                h.xM += n2;
                            }
                        }
                        ++n4;
                    }
                }
            }
            ++n11;
        }
        int n12 = h.bc == 126 ? 921 : (n11 = h.bc == 126 ? 1819 : -1);
        if (n11 >= 0) {
            w_02 = null;
            n4 = 0;
            while (n4 < h.e.length) {
                if (h.e[n4] != null && !h.e[n4].av() && h.e[n4].cG == n11) {
                    w_02 = h.e[n4];
                    break;
                }
                ++n4;
            }
            if (w_02 != null) {
                w_02.fU();
                n4 = 0;
                while (n4 < w_02.xk) {
                    n3 = w_02.cE[n4];
                    n2 = w_02.cF[n4];
                    switch (n3) {
                        case 0: {
                            l6 += (long)n2;
                            break;
                        }
                        case 2: {
                            l4 += (long)n2 * 1000L;
                            l5 += (long)n2 * 1000L;
                            break;
                        }
                        case 6: {
                            l4 += (long)n2;
                            break;
                        }
                        case 7: {
                            l5 += (long)n2;
                            break;
                        }
                        case 14: {
                            n5 += n2;
                            break;
                        }
                        case 22: {
                            l4 += (long)n2 * 1000L;
                            break;
                        }
                        case 23: {
                            l5 += (long)n2 * 1000L;
                            break;
                        }
                        case 47: {
                            l7 += (long)n2;
                            break;
                        }
                        case 48: {
                            l4 += (long)n2;
                            l5 += (long)n2;
                            break;
                        }
                        case 49: 
                        case 50: 
                        case 147: {
                            n8 += n2;
                            break;
                        }
                        case 77: {
                            n6 += n2;
                            break;
                        }
                        case 80: {
                            h.xL += n2;
                            break;
                        }
                        case 81: {
                            h.xM += n2;
                            break;
                        }
                        case 94: {
                            h.xK += n2;
                            break;
                        }
                        case 95: {
                            h.xN += n2;
                            break;
                        }
                        case 96: {
                            h.xO += n2;
                            break;
                        }
                        case 97: {
                            h.xP += n2;
                            break;
                        }
                        case 98: {
                            h.xQ += n2;
                            break;
                        }
                        case 99: {
                            h.xR += n2;
                            break;
                        }
                        case 100: {
                            h.xS += n2;
                            break;
                        }
                        case 101: {
                            h.xT += n2;
                            break;
                        }
                        case 103: {
                            n7 += n2;
                            break;
                        }
                        case 108: {
                            h.xJ += n2;
                            break;
                        }
                        case 153: {
                            h.xU += n2;
                            break;
                        }
                        case 160: {
                            h.xV += n2;
                        }
                    }
                    ++n4;
                }
            }
        }
        h.zzBuffHpPct = n6;
        h.zzBuffKiPct = n7;
        h.zzBuffDamPct = n8;
        h.zzBuffReducePct = n9;
        l4 = MasterEquipCompound.hp(l4, h, n6);
        l5 = MasterEquipCompound.ki(l5, h, n7);
        l6 = MasterEquipCompound.damage(l6, h, n8);
        if (n9 > 0) {
            if (n9 > 100) {
                n9 = 100;
            }
            l6 -= l6 * (long)n9 / 100L;
        }
        if (h.bc != 0 && h.gN) {
            l4 += (long)FusionStatFix.hp(h);
            l5 += (long)FusionStatFix.ki(h);
            l6 += (long)FusionStatFix.damage(h);
        }
        h.xH = x.int_c(l4);
        h.xI = x.int_c(l5);
        h.vR = x.int_c(l6);
        h.xD = x.d(l7);
        h.xE = PorataCraft.addCrit(h, n5 > 100 ? 100 : n5);
        h.xJ = x.m(h.xJ, 90);
        h.xK = x.m(h.xK, 86);
        h.xL = x.m(h.xL, 100);
        h.xM = x.m(h.xM, 100);
        h.xN = x.m(h.xN, 100);
        h.xO = x.m(h.xO, 100);
        h.xP = h.xP;
        h.xQ = x.m(h.xQ, 100);
        h.xR = x.m(h.xR, 100);
        h.xU = x.m(h.xU, 100);
        h.xV = x.m(h.xV, 1000);
        h.xW = x.m(h.xW, 1000);
        h.xX = x.m(h.xX, 100);
        h.xY = x.m(h.xY, 100);
        h.xZ = x.m(h.xZ, 1000);
        h.ya = x.m(h.ya, 100);
        h.yb = x.m(h.yb, 100);
        h.yd = x.m(h.yd, 100);
        int n13 = n10 < 1 ? 1 : (h.ye = n10 > 127 ? 127 : n10);
        if (h.xN + h.xO + h.xP + h.xQ + h.xR + h.xS + h.xT + h.xU + h.xV > 0) {
            System.out.println(">>>> OFFLINE STAR STATS: hpAbsorb=" + h.xN + " kiAbsorb=" + h.xO + " reflect=" + h.xP + " energyPierce=" + h.xQ + " meleePierce=" + h.xR + " gold=" + h.xS + " smtn=" + h.xT + " deathExplosion=" + h.xU + " disciple=" + h.xV);
        }
        if ((long)h.xF > (l3 = p_0.long_h(h, ServerGameClock.nowMillis()))) {
            h.xF = x.b(l3);
        }
        if ((long)h.xG > (l2 = p_0.i(h, ServerGameClock.nowMillis()))) {
            h.xG = x.b(l2);
        }
        CL.applyFoodMaster(h);
        FusionStatFix.applyMasterHpSetAfterFusion(h);
        MidAutumnBuff.applyStats(h);
        BadgeTitleStatBonus.applyPostStats(h);
        GreenDragonLeech.applyNativeStats(h);
    }

    public static boolean f(H h) {
        return h != null && h.xJ > 0 && h_0.w(100) < h.xJ;
    }

    public static boolean boolean_b(H h, long l2) {
        if (h == null || l2 <= 0L || h.yd <= 0) {
            return false;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return false;
        }
        long l3 = l2 * (long)h.yd / 100L;
        if (l3 > 0L && c_02.var_long_b < c_02.var_long_e) {
            c_02.var_long_b += l3;
            if (c_02.var_long_b > c_02.var_long_e) {
                c_02.var_long_b = c_02.var_long_e;
            }
            h.xG = x.b(c_02.var_long_b);
        }
        System.out.println(">>>> OFFLINE COSTUME: absorbed beam damage=" + l2 + " ki=" + l3);
        return true;
    }

    public static int k(H h) {
        if (h == null) {
            return 5;
        }
        return h.ye > 0 ? h.ye : 5;
    }

    public static long long_b(H h, long l2) {
        if (h == null || l2 <= 0L || h.xK <= 0) {
            return l2;
        }
        return l2 - l2 / 100L * (long)h.xK;
    }

    public static void a(H h, long l2, int n2, int n3, boolean bl2) {
        long l3;
        long l4;
        if (h == null || l2 <= 0L) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return;
        }
        bK = ServerGameClock.nowMillis();
        int n4 = h.xN + (bl2 ? h.xY : 0);
        if (n4 > 100) {
            n4 = 100;
        }
        long l5 = l2 * (long)n4 / 100L;
        long l6 = l2 * (long)h.xO / 100L;
        long l7 = 0L;
        long l8 = 0L;
        if (l5 > 0L && c_02.var_long_c < c_02.var_long_d) {
            l4 = c_02.var_long_c;
            l3 = l5;
            c_02.var_long_c += l3;
            if (c_02.var_long_c > c_02.var_long_d) {
                c_02.var_long_c = c_02.var_long_d;
            }
            l7 = c_02.var_long_c - l4;
        }
        if (l6 > 0L && c_02.var_long_b < c_02.var_long_e) {
            l4 = c_02.var_long_b;
            l3 = l6;
            c_02.var_long_b += l3;
            if (c_02.var_long_b > c_02.var_long_e) {
                c_02.var_long_b = c_02.var_long_e;
            }
            l8 = c_02.var_long_b - l4;
        }
        if (l5 > 0L || l6 > 0L) {
            h.xF = x.b(c_02.var_long_c);
            h.xG = x.b(c_02.var_long_b);
            try {
                l_0.b(new D(37, n2, n3, 3, 1, -1));
            }
            catch (Exception exception) {}
            System.out.println(">>>> OFFLINE STAR ABSORB: damage=" + l2 + " hp=" + l7 + " ki=" + l8);
        }
    }

    public static void a(H h, long l2, int n2, int n3) {
        x.a(h, l2, n2, n3, false);
    }

    public static void void_e(H h, long l2) {
        c_0 c_02 = c_0.a_c_0_a();
        x.a(h, l2, c_02 == null ? 0 : c_02.var_int_p, c_02 == null ? 0 : c_02.var_int_q);
    }

    public static long a(H h, long l2, boolean bl2, int n2) {
        if (h == null || l2 <= 0L) {
            return l2;
        }
        bK = ServerGameClock.nowMillis();
        if (bl2 && h.xW > 0) {
            l2 += l2 * (long)h.xW / 100L;
        }
        if (h.xZ > 0 && h.gN && h.bc == 0 && h.bb != 3) {
            l2 += l2 * (long)h.xZ / 100L;
        }
        return l2 < 0L ? Long.MAX_VALUE : l2;
    }

    public static long b(H h, long l2, int n2) {
        if (h == null || l2 <= 0L || h.yc <= 1 || n2 != 1 && n2 != 3 && n2 != 5 || ServerGameClock.nowMillis() < bL + 60000L) {
            return l2;
        }
        l2 = l2 > Long.MAX_VALUE / (long)h.yc ? Long.MAX_VALUE : (l2 *= (long)h.yc);
        bL = ServerGameClock.nowMillis();
        System.out.println(">>>> OFFLINE COSTUME: x" + h.yc + " beam activated");
        return l2;
    }

    public static boolean boolean_c(H h, long l2) {
        if (h == null) {
            return false;
        }
        if (h.gI) {
            boolean bl2;
            boolean bl3 = bl2 = h_0.ae() || d_0.ae();
            if (!bl2 && l2 >= bK + 5000L) {
                return true;
            }
        }
        return h.gJ && l2 % 5000L < 1500L;
    }

    public static void f(H h, long l2) {
        long l3;
        if (h == null) {
            return;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_long_c <= 0L) {
            return;
        }
        c_02.var_boolean_u = false;
        if (h.ya > 0 && l2 >= bM + 1000L) {
            bM = l2;
            l3 = c_02.var_long_e * (long)h.ya / 100L;
            if (l3 < 1L) {
                l3 = 1L;
            }
            c_02.var_long_b += l3;
            if (c_02.var_long_b > c_02.var_long_e) {
                c_02.var_long_b = c_02.var_long_e;
            }
            h.xG = x.b(c_02.var_long_b);
        }
        if (h.xX <= 0 || l2 < br + 5000L) {
            return;
        }
        br = l2;
        l3 = 0L;
        int n2 = 0;
        while (n2 < am.var_a_O_X.size()) {
            m m2 = (m)am.var_a_O_X.elementAt(n2);
            if (m2 != null && m2.var_long_B > 1L && !m2.aJ && x.b(c_02.var_int_p, c_02.var_int_q, m2.cp, m2.cq) <= 200) {
                long l4 = m2.var_long_C * (long)h.xX / 100L;
                if (l4 < 1L) {
                    l4 = 1L;
                }
                if (l4 >= m2.var_long_B) {
                    l4 = m2.var_long_B - 1L;
                }
                if (l4 > Integer.MAX_VALUE) {
                    l4 = Integer.MAX_VALUE;
                }
                if (PassiveTNSM.hit(m2.cF, (int)l4, false, false)) {
                    l3 += l4;
                }
            }
            ++n2;
        }
        if (l3 > 0L) {
            c_02.var_long_c += l3;
            if (c_02.var_long_c > c_02.var_long_d) {
                c_02.var_long_c = c_02.var_long_d;
            }
            h.xF = x.b(c_02.var_long_c);
            try {
                l_0.b(new D(37, c_02.var_int_p, c_02.var_int_q, 3, 1, -1));
            }
            catch (Exception exception) {}
        }
    }

    public static void g(H h, long l2) {
        int n2;
        int n3;
        x.q(h);
        boolean bl2 = false;
        boolean bl3 = false;
        w_0 w_02 = x.a(h);
        if (w_02 != null) {
            a = w_02;
            gG = true;
        }
        if (l2 >= bN + 60000L) {
            if (w_02 != null) {
                if (bK > 0L && l2 <= bK + 30000L) {
                    n3 = x.N(w_02.cG);
                    n2 = x.e(w_02);
                    if (n2 >= 0 && w_02.cF[n2] < n3) {
                        int n4 = n2;
                        w_02.cF[n4] = w_02.cF[n4] + 1;
                        w_02.fU();
                        bl2 = true;
                    }
                }
            }
            bN = l2;
        }
        if (l2 >= bO + 60000L) {
            n3 = x.g(h);
            bl2 |= x.c(h.e);
            bl2 |= x.c(h.f);
            n2 = x.g(h) ? 1 : 0;
            if (n3 != n2) {
                bl3 = true;
            }
            bO = l2;
        }
        if (bl2) {
            V.d(h, bl3);
            r_0.a().fL();
        }
    }

    private static void q(H h) {
        if (c == h) {
            return;
        }
        c = h;
        a = null;
        gG = false;
        bN = 0L;
        bO = 0L;
    }

    private static w_0 a(H h) {
        if (h == null || h.d == null || h.d.length <= 6) {
            return null;
        }
        w_0 w_02 = h.d[6];
        return x.boolean_c(w_02) ? w_02 : null;
    }

    private static boolean boolean_c(w_0 w_02) {
        return w_02 != null && !w_02.av() && x.M(w_02.cG) > 0;
    }

    private static int M(int n2) {
        block5: {
            block4: {
                block3: {
                    block2: {
                        block1: {
                            if (n2 == 529 || n2 == 534) break block1;
                            if (n2 == 530 || n2 == 535) break block2;
                            if (n2 == 531 || n2 == 536) break block3;
                            if (n2 == 1716) break block4;
                            if (n2 != 1869) {
                                return 0;
                            }
                            break block5;
                        }
                        return 10;
                    }
                    return 20;
                }
                return 30;
            }
            return 40;
        }
        return 50;
    }

    private static int N(int n2) {
        return x.M(n2) > 0 ? 1000 : 0;
    }

    private static int e(w_0 w_02) {
        if (w_02 == null) {
            return -1;
        }
        w_02.fU();
        int n2 = 0;
        while (n2 < w_02.xk) {
            if (w_02.cE[n2] == 9) {
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    private static int f(w_0 w_02) {
        int n2 = x.e(w_02);
        return n2 < 0 ? 0 : w_02.cF[n2];
    }

    private static boolean g(H h) {
        return c == h && x.a(h) == null && gG && x.boolean_c(a) && x.f(a) > 0;
    }

    private static boolean c(w_0[] w_0Array) {
        if (w_0Array == null) {
            return false;
        }
        boolean bl2 = false;
        int n2 = 0;
        while (n2 < w_0Array.length) {
            int n3;
            w_0 w_02 = w_0Array[n2];
            if (x.boolean_c(w_02) && (n3 = x.e(w_02)) >= 0 && w_02.cF[n3] > 0) {
                int n4 = n3;
                w_02.cF[n4] = w_02.cF[n4] - 1;
                w_02.fU();
                bl2 = true;
            }
            ++n2;
        }
        return bl2;
    }

    private static int b(int n2, int n3, int n4, int n5) {
        int n6 = n2 - n4;
        int n7 = n3 - n5;
        return (int)Math.sqrt((long)n6 * (long)n6 + (long)n7 * (long)n7);
    }

    public static long long_c(H h, long l2) {
        MidAutumnBuff.leech(h, l2);
        if (h == null || l2 <= 0L || h.xP <= 0) {
            return 0L;
        }
        return l2 * (long)h.xP / 100L;
    }

    public static void w(int n2, int n3) {
        try {
            l_0.b(new D(36, n2, n3, 3, 1, -1));
        }
        catch (Exception exception) {}
    }

    public static int int_e(H h, int n2) {
        if (h == null || n2 <= 0 || h.xS <= 0) {
            return n2;
        }
        long l2 = (long)n2 + (long)n2 * (long)h.xS / 100L;
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public static long long_d(H h, long l2) {
        if (h == null || l2 <= 0L || h.xT <= 0) {
            return l2;
        }
        long l3 = l2 * (long)h.xT / 100L;
        return l2 > Long.MAX_VALUE - l3 ? Long.MAX_VALUE : l2 + l3;
    }

    public static void void_d(H h, long l2) {
        if (h == null || l2 < bq + 30000L) {
            return;
        }
        bq = l2;
        CollectionOptionRuntime.regen30s(h);
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null || c_02.var_long_c <= 0L) {
            return;
        }
        long l3 = c_02.var_long_d / 100L + c_02.var_long_d * (long)h.xL / 100L;
        long l4 = c_02.var_long_e / 100L + c_02.var_long_e * (long)h.xM / 100L;
        if (l3 < 1L) {
            l3 = 1L;
        }
        if (l4 < 1L) {
            l4 = 1L;
        }
        c_02.var_long_c += l3;
        if (c_02.var_long_c > c_02.var_long_d) {
            c_02.var_long_c = c_02.var_long_d;
        }
        c_02.var_long_b += l4;
        if (c_02.var_long_b > c_02.var_long_e) {
            c_02.var_long_b = c_02.var_long_e;
        }
        h.xF = (int)c_02.var_long_c;
        h.xG = (int)c_02.var_long_b;
    }

    private static int m(int n2, int n3) {
        return n2 < 0 ? 0 : (n2 > n3 ? n3 : n2);
    }

    private static int b(long l2) {
        return l2 < 0L ? 0 : (l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2);
    }

    private static void b(H h, int n2, int n3) {
        if (x.a(h.e) < 0) {
            e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y");
            return;
        }
        int[] nArray = new int[]{76, 188, 189, 190, 381, 382, 383, 384, 385};
        int n4 = nArray[h_0.w(nArray.length)];
        w_0 w_02 = x.a_a_w_0_a(h, n2, n3);
        if (w_02 == null || w_02.cG != 380) {
            return;
        }
        --w_02.xh;
        if (w_02.xh <= 0) {
            w_02.clear();
        }
        if (n4 == 76 || n4 == 188 || n4 == 189 || n4 == 190) {
            int n5 = 5000 + h_0.w(15001);
            h.bS += (long)n5;
            e_0.B("M\u1edf Capsule k\u00ec b\u00ed nh\u1eadn \u0111\u01b0\u1ee3c " + n5 + " v\u00e0ng");
        } else {
            w_0 w_03 = w_0.b(n4, 1, 73, 0);
            int n6 = g_0.a(h.e, w_03);
            if (n6 >= 0) {
                if (h.e[n6] != null && !h.e[n6].av()) {
                    ++h.e[n6].xh;
                } else {
                    h.e[n6] = w_03;
                }
            }
            e_0.B("M\u1edf Capsule k\u00ec b\u00ed nh\u1eadn \u0111\u01b0\u1ee3c " + x.java_lang_String_c(w_03));
        }
        x.b(h, false);
        r_0.a().fL();
    }

    private static boolean D(int n2) {
        return n2 >= 381 && n2 <= 385 || n2 >= 1150 && n2 <= 1153;
    }

    private static void a(H h, w_0 w_02, int n2, int n3) {
        int n4 = w_02.cG;
        int n5 = x.O(n4);
        if (n5 >= 0 && x.boolean_g(h, n5)) {
            e_0.B("Ch\u1ec9 c\u00f3 th\u1ec3 s\u1ef1 d\u1ee5ng c\u00f9ng l\u00fac 1 v\u1eadt ph\u1ea9m b\u1ed5 tr\u1ee3 c\u00f9ng lo\u1ea1i");
            return;
        }
        x.c(h, n4, 600000);
        w_0 w_03 = x.a_a_w_0_a(h, n2, n3);
        if (w_03 == null || w_03.cG != n4) {
            return;
        }
        --w_03.xh;
        if (w_03.xh <= 0) {
            w_03.clear();
        }
        x.b(h, false);
        x.u(h);
        r_0.a().fL();
    }

    private static int O(int n2) {
        switch (n2) {
            case 381: {
                return 1150;
            }
            case 382: {
                return 1152;
            }
            case 383: {
                return 1151;
            }
            case 384: {
                return 1153;
            }
            case 1150: {
                return 381;
            }
            case 1151: {
                return 383;
            }
            case 1152: {
                return 382;
            }
            case 1153: {
                return 384;
            }
        }
        return -1;
    }

    public static boolean boolean_g(H h, int n2) {
        if (h == null) {
            return false;
        }
        long l2 = ServerGameClock.nowMillis();
        int n3 = 0;
        while (n3 < h.cS.length) {
            if (h.cS[n3] == n2) {
                long l3 = h.p[n3] + (long)h.cU[n3];
                if (l3 > l2) {
                    return true;
                }
                h.cS[n3] = -1;
                h.cT[n3] = 0;
                h.p[n3] = 0L;
                h.cU[n3] = 0;
            }
            ++n3;
        }
        return false;
    }

    public static boolean h(H h) {
        return x.boolean_g(h, 1628);
    }

    public static int int_a(H h, int n2, int n3) {
        int n4 = x.boolean_g(h, n3) ? 120 : (x.boolean_g(h, n2) ? 100 : 0);
        if (n2 == 381 && n3 == 1150 && x.boolean_g(h, 1016)) {
            n4 += 10;
        }
        return n4;
    }

    public static long long_e(H h, long l2) {
        if (l2 <= 0L) {
            return l2;
        }
        if (x.boolean_g(h, 1153)) {
            return l2 - l2 * 60L / 100L;
        }
        if (x.boolean_g(h, 384)) {
            return l2 / 2L;
        }
        return l2;
    }

    private static void x2$timeBase(H h, int n2, int n3) {
        int n4 = -1;
        long l2 = ServerGameClock.nowMillis();
        int n5 = 0;
        while (n5 < h.cS.length) {
            if (h.cS[n5] == n2) {
                n4 = n5;
                break;
            }
            if (n4 < 0 && (h.cS[n5] < 0 || h.p[n5] + (long)h.cU[n5] <= l2)) {
                n4 = n5;
            }
            ++n5;
        }
        if (n4 < 0) {
            n4 = 0;
        }
        h.cS[n4] = n2;
        h.cT[n4] = 0;
        h.p[n4] = l2;
        h.cU[n4] = n3;
    }

    public static void r(H h) {
        bE bE2 = bE.a(2758);
        int n2 = x.int_f(h, 379);
        if (n2 <= 0) {
            if (bE2 != null) {
                c_0.var_java_util_Vector_a.removeElement(bE2);
            }
            return;
        }
        if (bE2 == null) {
            c_0.var_java_util_Vector_a.addElement(new bE(2758, n2));
            return;
        }
        int n3 = bE2.tj * 60 + bE2.ti;
        if (Math.abs(n3 - n2) > 2) {
            bE2.c(n2, false);
        }
    }

    public static void s(H h) {
        bE bE2 = bE.a(13540);
        int n2 = x.int_f(h, 1628);
        if (n2 <= 0) {
            if (bE2 != null) {
                c_0.var_java_util_Vector_a.removeElement(bE2);
            }
            return;
        }
        if (bE2 == null) {
            c_0.var_java_util_Vector_a.addElement(new bE(13540, n2));
            return;
        }
        int n3 = bE2.tj * 60 + bE2.ti;
        if (Math.abs(n3 - n2) > 2) {
            bE2.c(n2, false);
        }
    }

    public static void t(H h) {
        if (h == null) {
            return;
        }
        x.c(h, 1628, 1800000);
        x.s(h);
        e_0.B("B\u00f9a x2 TN,SM \u0111\u1ec7 t\u1eed +30 ph\u00fat (t\u1ed1i \u0111a 300 ph\u00fat)");
    }

    public static void u(H h) {
        x.d(h, 381, 2754);
        x.d(h, 382, 2755);
        x.d(h, 383, 2756);
        x.d(h, 384, 2757);
        x.d(h, 385, 2760);
        x.d(h, 1150, 10716);
        x.d(h, 1151, 10715);
        x.d(h, 1152, 10714);
        x.d(h, 1153, 10712);
        x.d(h, 1635, 13618);
        CL.syncFoodIcon(h);
        x.d(h, 638, 5829);
        x.d(h, 1016, 9068);
        MidAutumnBuff.syncHud(h);
    }

    private static void d(H h, int n2, int n3) {
        bE bE2 = bE.a(n3);
        int n4 = x.int_f(h, n2);
        if (n4 <= 0) {
            if (bE2 != null) {
                c_0.var_java_util_Vector_a.removeElement(bE2);
            }
            return;
        }
        if (bE2 == null) {
            c_0.var_java_util_Vector_a.addElement(new bE((short)n3, n4));
            return;
        }
        int n5 = bE2.tj * 60 + bE2.ti;
        if (Math.abs(n5 - n4) > 2) {
            bE2.c(n4, false);
        }
    }

    private static int int_f(H h, int n2) {
        if (h == null) {
            return 0;
        }
        long l2 = ServerGameClock.nowMillis();
        int n3 = 0;
        while (n3 < h.cS.length) {
            if (h.cS[n3] == n2) {
                long l3 = h.p[n3] + (long)h.cU[n3] - l2;
                if (l3 <= 0L) {
                    h.cS[n3] = -1;
                    h.cT[n3] = 0;
                    h.p[n3] = 0L;
                    h.cU[n3] = 0;
                    return 0;
                }
                long l4 = (l3 + 999L) / 1000L;
                return l4 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l4;
            }
            ++n3;
        }
        return 0;
    }

    private static void v(H h) {
        boolean bl2;
        am.dL = bl2 = !am.dL;
        h.gL = bl2;
        x.w(h);
        x.b(h, true);
        e_0.B(bl2 ? "\u0110\u00e3 b\u1eadt T\u1ef1 \u0111\u1ed9ng luy\u1ec7n t\u1eadp" : "\u0110\u00e3 t\u1eaft T\u1ef1 \u0111\u1ed9ng luy\u1ec7n t\u1eadp");
    }

    public static void w(H h) {
        boolean bl2 = am.dL;
        bE bE2 = bE.a(4387);
        if (bl2) {
            if (bE2 == null) {
                bE bE3 = new bE(4387, 0);
                bE3.x("--'");
                c_0.var_java_util_Vector_a.addElement(bE3);
            }
        } else if (bE2 != null) {
            c_0.var_java_util_Vector_a.removeElement(bE2);
        }
    }

    private static int P(int n2) {
        int n3 = 0;
        while (n3 < cG.length) {
            if (cG[n3] == n2) {
                return n3;
            }
            ++n3;
        }
        return -1;
    }

    private static int Q(int n2) {
        switch (n2) {
            case 213: 
            case 522: {
                return 1403;
            }
            case 214: {
                return 1404;
            }
            case 215: {
                return 1405;
            }
            case 216: 
            case 671: {
                return 1406;
            }
            case 217: 
            case 672: {
                return 1407;
            }
            case 218: {
                return 1408;
            }
            case 219: {
                return 1409;
            }
        }
        return -1;
    }

    private static long a(H h, int n2) {
        switch (n2) {
            case 213: {
                return h.bX;
            }
            case 214: {
                return h.bY;
            }
            case 215: {
                return h.bZ;
            }
            case 216: {
                return h.ca;
            }
            case 217: {
                return h.cb;
            }
            case 218: {
                return h.cc;
            }
            case 219: {
                return h.cd;
            }
            case 522: {
                return h.ce;
            }
            case 671: {
                return h.cf;
            }
            case 672: {
                return h.cg;
            }
        }
        return 0L;
    }

    public static boolean boolean_h(H h, int n2) {
        return h != null && x.a(h, n2) > ServerGameClock.nowMillis();
    }

    public static int int_g(H h, int n2) {
        return (int)((x.a(h, n2) - ServerGameClock.nowMillis()) / 60000L);
    }

    public static void e(H h, int n2, int n3) {
        if (h == null) {
            return;
        }
        int n4 = x.P(n2);
        if (n4 >= 0) {
            h.o[n4] = 0L;
        }
    }

    private static long b(H h, int n2, long l2) {
        long l3 = 0L;
        int n3 = 0;
        while (n3 < cG.length) {
            long l4;
            int n4 = cG[n3];
            if (x.Q(n4) == n2 && (l4 = x.a(h, n4)) > l2 && l4 - l2 <= 28800000L && l4 > l3) {
                l3 = l4;
            }
            ++n3;
        }
        return l3;
    }

    public static void x(H h) {
        bE bE2 = bE.a(1403);
        if (bE2 != null) {
            c_0.var_java_util_Vector_a.removeElement(bE2);
        }
        if ((bE2 = bE.a(1404)) != null) {
            c_0.var_java_util_Vector_a.removeElement(bE2);
        }
        if ((bE2 = bE.a(1405)) != null) {
            c_0.var_java_util_Vector_a.removeElement(bE2);
        }
        if ((bE2 = bE.a(1406)) != null) {
            c_0.var_java_util_Vector_a.removeElement(bE2);
        }
        if ((bE2 = bE.a(1407)) != null) {
            c_0.var_java_util_Vector_a.removeElement(bE2);
        }
        if ((bE2 = bE.a(1408)) != null) {
            c_0.var_java_util_Vector_a.removeElement(bE2);
        }
        if ((bE2 = bE.a(1409)) != null) {
            c_0.var_java_util_Vector_a.removeElement(bE2);
        }
    }

    public static int l(H h) {
        long l2 = ServerGameClock.nowMillis();
        int n2 = 1;
        if (h.bX > l2) {
            ++n2;
        }
        if (h.cf > l2) {
            n2 += 3;
        }
        if (h.cg > l2) {
            n2 += 8;
        }
        return n2;
    }

    public static void y(H h) {
        if (h == null) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        if (h.bX > 0L && h.bX <= l2) {
            h.bX = 0L;
        }
        if (h.bY > 0L && h.bY <= l2) {
            h.bY = 0L;
        }
        if (h.bZ > 0L && h.bZ <= l2) {
            h.bZ = 0L;
        }
        if (h.ca > 0L && h.ca <= l2) {
            h.ca = 0L;
        }
        if (h.cb > 0L && h.cb <= l2) {
            h.cb = 0L;
        }
        if (h.cc > 0L && h.cc <= l2) {
            h.cc = 0L;
        }
        if (h.cd > 0L && h.cd <= l2) {
            h.cd = 0L;
        }
        if (h.ce > 0L && h.ce <= l2) {
            h.ce = 0L;
        }
        if (h.cf > 0L && h.cf <= l2) {
            h.cf = 0L;
        }
        if (h.cg > 0L && h.cg <= l2) {
            h.cg = 0L;
        }
        int n2 = 0;
        while (n2 < h.o.length) {
            h.o[n2] = 0L;
            ++n2;
        }
        x.x(h);
        x.r(h);
        x.s(h);
        x.u(h);
    }

    private static void a(H h, int n2, int n3, int n4) {
        w_0 w_02 = x.a_a_w_0_a(h, n2, n3);
        if (w_02 == null || w_02.cG != n4) {
            int n5 = x.int_h(h, n4);
            w_0 w_03 = w_02 = n5 < 0 ? null : h.e[n5];
        }
        if (w_02 == null) {
            return;
        }
        --w_02.xh;
        if (w_02.xh <= 0) {
            w_02.clear();
        }
        x.b(h, false);
        r_0.a().fL();
    }

    static void b(c_0 c_02, H h) {
        c_02.aB = h.xu;
        c_02.L();
        int n2 = 0;
        while (n2 < h.d.length) {
            bK bK2;
            w_0 w_02 = h.d[n2];
            if (w_02 != null && !w_02.av() && (bK2 = bW.a((short)w_02.cG)) != null) {
                if (bK2.aK == 0) {
                    c_02.aD = bK2.al;
                } else if (bK2.aK == 1) {
                    c_02.aC = bK2.al;
                }
            }
            ++n2;
        }
        w_0 w_03 = h.d.length > 5 ? h.d[5] : null;
        boolean bl2 = x.d(w_03);
        if (w_03 != null && !w_03.av() && !bl2) {
            x.a(c_02, w_03);
        }
        FusionAppearance.a(c_02, h);
        if (bl2 && h.bc != 0) {
            x.a(c_02, w_03);
        }
        c_02.aA = a.a.a.e.Z(c_02.aB);
    }

    private static void a(c_0 c_02, w_0 w_02) {
        short s = y.a(w_02.cG);
        short s2 = y.b(w_02.cG);
        short s3 = y.c(w_02.cG);
        if (s != -1) {
            c_02.aB = s;
        }
        if (s2 != -1) {
            c_02.aD = s2;
        }
        if (s3 != -1) {
            c_02.aC = s3;
        }
    }

    static boolean d(w_0 w_02) {
        if (w_02 == null || w_02.av()) {
            return false;
        }
        w_02.fU();
        int n2 = 0;
        while (n2 < w_02.xk) {
            if (w_02.cE[n2] == 38) {
                return true;
            }
            ++n2;
        }
        n2 = w_02.cG;
        return n2 == 601 || n2 == 602 || n2 == 603 || n2 == 639 || n2 == 640 || n2 == 641 || n2 == 885 || n2 == 1566;
    }

    private static int R(int n2) {
        if (n2 >= 0 && n2 <= 5) {
            return n2;
        }
        if (n2 == 32) {
            return 6;
        }
        if (n2 == 27) {
            return 7;
        }
        if (n2 == 11) {
            return 8;
        }
        if (n2 == 23 || n2 == 24) {
            return 9;
        }
        if (n2 == 25) {
            return 10;
        }
        return -1;
    }

    private static w_0 a_a_w_0_a(H h, int n2, int n3) {
        return x.a(n2 == 0 ? h.d : h.e, n3);
    }

    private static w_0 a(w_0[] w_0Array, int n2) {
        return n2 >= 0 && n2 < w_0Array.length && w_0Array[n2] != null && !w_0Array[n2].av() ? w_0Array[n2] : null;
    }

    private static int int_h(H h, int n2) {
        int n3 = 0;
        while (n3 < h.e.length) {
            if (h.e[n3] != null && !h.e[n3].av() && h.e[n3].cG == n2) {
                return n3;
            }
            ++n3;
        }
        return -1;
    }

    private static String java_lang_String_c(w_0 w_02) {
        bK bK2 = bW.a((short)w_02.cG);
        return bK2 == null ? "v\u1eadt ph\u1ea9m" : bK2.hE;
    }

    private static long a(w_0 w_02) {
        long l2 = y.S(w_02.cG) / 4;
        if (l2 < 1L) {
            l2 = 1L;
        }
        return l2 * (long)w_02.xh;
    }

    private static boolean ax() {
        int n2 = ba.pU;
        return n2 >= 21 && n2 <= 23;
    }

    private static int int_c(long l2) {
        if ((l2 = FusionStatFix.applyPending(l2)) < 1L) {
            return 1;
        }
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }

    private static int d(long l2) {
        if (l2 < Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }

    private static void c(H h, int n2, int n3) {
        if (n2 == 1635) {
            CL.stackLuckyGrass(h);
            return;
        }
        if (n2 != 1628) {
            x.x2$timeBase(h, n2, n3);
            return;
        }
        int n4 = x.int_f(h, 1628);
        int n5 = n4 * 1000 + n3;
        if (n5 > 18000 * 1000) {
            n5 = 18000 * 1000;
        }
        x.x2$timeBase(h, n2, n5);
    }

    private static boolean bookSkill9Blocked(H h, w_0 w_02) {
        if (w_02 == null) {
            return false;
        }
        int n2 = w_02.cG;
        if (n2 != 1044 && n2 != 1211 && n2 != 1212 && n2 != 1278 && n2 != 1279 && n2 != 1280) {
            return false;
        }
        if (h != null && h.cP != null) {
            for (int i = 0; i < h.cP.length; ++i) {
                aK aK2;
                int n3 = h.cP[i];
                if (n3 < 0 || (aK2 = al.a((short)n3)) == null || aK2.a == null || aK2.a.gD != 9 || aK2.a.K != h.aX) continue;
                return false;
            }
        }
        if (WhisMenuAdapter.hasLearnedSkill9(h)) {
            return false;
        }
        e_0.B("B\u1ea1n c\u1ea7n h\u1ecdc tuy\u1ec7t k\u1ef9 t\u1ea1i Whis tr\u01b0\u1edbc khi s\u1eed d\u1ee5ng S\u00e1ch Tuy\u1ec7t K\u1ef9.");
        return true;
    }
}

