/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.H;
import a.I;
import a.O;
import a.am;
import a.bu_0;
import a.c_0;
import a.m;
import a.p;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.BrolyCollection397;
import patch.BrolyZCard505;
import patch.CollectionActorSession;
import patch.CollectionAuditFix;
import patch.CollectionDisplayState;
import patch.CollectionFragmentSystem;
import patch.CollectionPowerGuard;
import patch.CollectionRuleR412;
import patch.GiftCodeClaimStore;
import patch.GokuMuiCardBonus;
import patch.PlayerScope;
import patch.VegetaEgoCollectionBonus;
import patch.VegetaEgoCollectionSlot;

public final class CollectionOffline {
    private static final int VERSION = 3;
    private static final int[] IDS = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21};
    private static final int[] FRAGMENT_IDS = new int[]{828, 829, 830, 831, 832, 833, 834, 835, 836, 837, 838, 839, 840, 841, 842, 859, 956, 1204, -1, -1, -1};
    private static final String[] NAMES = new String[]{"Kh\u1ee7ng long", "L\u1ee3n l\u00f2i", "Qu\u1ef7 \u0111\u1ea5t", "Kh\u1ee7ng long m\u1eb9", "L\u1ee3n l\u00f2i m\u1eb9", "Qu\u1ef7 \u0111\u1ea5t m\u1eb9", "Th\u1eb1n l\u1eb1n bay", "Phi long", "Qu\u1ef7 bay", "L\u00ednh \u0111\u1ed9c nh\u00e3n", "L\u00ednh \u0111\u1ed9c nh\u00e3n", "S\u00f3i x\u00e1m", "Trung \u00fay Tr\u1eafng", "Ninja \u00e1o T\u00edm", "Trung \u00fay Xanh L\u01a1", "\u0110\u1ed9c Nh\u00e3n", "\u0110\u1ed9i tr\u01b0\u1edfng V\u00e0ng", "R\u1ed3ng th\u1ea7n Namec", "Oozaru", "Black Goku Rose", "Gohan Beast"};
    private static final byte[] RANKS = new byte[]{0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 4, 5, 5, 5, 5};
    private static final int[] ICONS = new int[]{7467, 7468, 7469, 7470, 7471, 7472, 7473, 7474, 7475, 7476, 7477, 7478, 7480, 7481, 7479, 1568, 8935, 11048, 14247, 17246, 17247};
    private static final String[] DESCRIPTIONS = new String[]{"Hai chi tr\u01b0\u1edbc c\u1ee7a Kh\u1ee7ng long r\u1ea5t ng\u1eafn n\u00ean ch\u00fang kh\u00f4ng th\u1ec3 c\u1ea7m th\u1ee9c \u0103n \u0111\u01b0\u1ee3c", "L\u1ee3n l\u00f2i c\u00f3 s\u1edf th\u00edch m\u00e0i r\u0103ng nanh d\u01b0\u1edbi \u0111\u1ea5t, v\u00f4 t\u00ecnh t\u1ea1o ra nh\u1eefng r\u00e3nh \u0111\u1ea5t \u0111\u1ec3 ng\u01b0\u1eddi Namec tr\u1ed3ng tr\u1ecdt", "B\u1ea3n t\u00ednh c\u1ee7a Qu\u1ef7 \u0111\u1ea5t kh\u00e1 nh\u00fat nh\u00e1t, ch\u00fang th\u01b0\u1eddng n\u1ea5p v\u00e0o c\u00e2y khi g\u1eb7p ng\u01b0\u1eddi l\u1ea1", "Hai chi tr\u01b0\u1edbc c\u1ee7a Kh\u1ee7ng long r\u1ea5t ng\u1eafn n\u00ean ch\u00fang kh\u00f4ng th\u1ec3 c\u1ea7m th\u1ee9c \u0103n \u0111\u01b0\u1ee3c", "L\u1ee3n l\u00f2i c\u00f3 s\u1edf th\u00edch m\u00e0i r\u0103ng nanh d\u01b0\u1edbi \u0111\u1ea5t, v\u00f4 t\u00ecnh t\u1ea1o ra nh\u1eefng r\u00e3nh \u0111\u1ea5t \u0111\u1ec3 ng\u01b0\u1eddi Namec tr\u1ed3ng tr\u1ecdt", "B\u1ea3n t\u00ednh c\u1ee7a Qu\u1ef7 \u0111\u1ea5t kh\u00e1 nh\u00fat nh\u00e1t, ch\u00fang th\u01b0\u1eddng n\u1ea5p v\u00e0o c\u00e2y khi g\u1eb7p ng\u01b0\u1eddi l\u1ea1", "Th\u1eb1n l\u1eb1n bay d\u00f9ng c\u1eb7p m\u1ecf d\u00e0i v\u00e0 c\u1ee9ng \u0111\u1ec3 t\u1ea5n c\u00f4ng k\u1ebb th\u00f9, \u0111\u00f4i khi ch\u00fang v\u1eabn d\u00f9ng \u0111\u1ec3 g\u00f5 h\u1ea1t \u00f3c ch\u00f3 \u0111\u1ec3 \u0103n", "D\u00f9ng t\u1ed1c \u0111\u1ed9 c\u1ef1c nhanh \u0111\u1ec3 ti\u1ebfp c\u1eadn v\u00e0 h\u1ea1 g\u1ee5c m\u1ee5c ti\u00eau, Phi long c\u0169ng c\u00f3 s\u1edf th\u00edch h\u1ea3 h\u00ea l\u00e0 khi bay lu\u00f4n m\u1edf to mi\u1ec7ng \u0111\u1ec3 \u0111\u00f3n gi\u00f3", "S\u1edf tr\u01b0\u1eddng t\u1ea5n c\u00f4ng ch\u1edbp cho\u00e1ng k\u1ebb th\u00f9, nh\u01b0ng \u0111\u00e2u ai ng\u1edd Qu\u1ef7 bay l\u1ea1i c\u00f3 b\u1ec7nh s\u1ee3 \u0111\u1ed9 cao", "Ng\u01b0\u1eddi ta nu\u00f4i qu\u00e2n l\u00ednh d\u00f9ng trong 1 gi\u1edd, L\u00ednh \u0111\u1ed9c nh\u00e3n th\u1ecd kh\u00f4ng d\u00f9ng \u0111\u01b0\u1ee3c 5 ph\u00fat", "Ng\u01b0\u1eddi ta nu\u00f4i qu\u00e2n l\u00ednh d\u00f9ng trong 1 gi\u1edd, L\u00ednh \u0111\u1ed9c nh\u00e3n th\u1ecd kh\u00f4ng d\u00f9ng \u0111\u01b0\u1ee3c 5 ph\u00fat", "\u0110\u01b0\u1ee3c l\u00ednh \u0111\u1ed9c nh\u00e3n thu\u1ea7n h\u00f3a v\u00e0 ch\u00f3 gi\u1eef nh\u01b0 ch\u00f3 con, s\u1edf th\u00edch c\u1ee7a ch\u00fang l\u00e0 \u0111\u01b0\u1ee3c ch\u1ea3i tru\u1ed1t nh\u1ea5t b\u1ecdn", "Th\u00e2n h\u00ecnh h\u01a1i b\u00e9o so v\u1edbi ti\u00eau chu\u1ea9n chung, lu\u00f4n \u0111eo chi\u1ebfc kh\u0103n qu\u00e0ng \u0111\u1ecf, th\u01b0\u1eddng hay m\u01a1 m\u1ed9ng l\u00e0m th\u01a1", "Ninja v\u1edbi nhi\u1ec1u t\u00e0i n\u0103ng \u0111\u1ec3 tr\u1edf th\u00e0nh s\u00e1t th\u1ee7, nh\u01b0ng k\u0129 thu\u1eadt \u1ea9n th\u00e2n l\u1ea1i kh\u00f4ng c\u00f3, n\u00ean kh\u00f4ng th\u1ec3 tr\u1edf th\u00e0nh s\u00e1t th\u1ee7", "C\u00f3 si\u00eau n\u0103ng l\u1ef1c th\u00f4i mi\u00ean nh\u1eefng c\u00e1c k\u1ebb s\u1ee3 chu\u1ed9t", "\u0110\u1ea7u n\u00e3o c\u1ee7a Red Ribbon. B\u1ecb ch\u1ed9t m\u1ed9t m\u1eaft. L\u00fac nh\u1ecf b\u1ecb m\u1ecdi ng\u01b0\u1eddi ch\u00ea l\u00e0 'Th\u1eb1ng l\u00f9n'", "\u0110\u1ed9i tr\u01b0\u1edfng V\u00e0ng l\u00e0 m\u1ed9t con h\u1ed5 h\u00ecnh ng\u01b0\u1eddi ch\u1eafc n\u1ecbch c\u00f3 c\u01a1 th\u1ec3 \u0111\u01b0\u1ee3c bao ph\u1ee7 b\u1edfi b\u1ed9 l\u00f4ng m\u00e0u v\u00e0ng. Goku \u0111\u00e3 \u0111\u1ea5m h\u1eafn ra kh\u1ecfi m\u00e1y bay c\u1ee7a m\u00ecnh khi \u0111ang \u1edf gi\u1eefa kh\u00f4ng trung.", "R\u1ed3ng th\u1ea7n c\u1ee7a Nam\u1ebfc do tr\u01b0\u1edfng l\u00e3o h\u00e0nh tinh n\u00e0y t\u1ea1o ra. Kh\u00e1c v\u1edbi R\u1ed3ng thi\u00eang c\u1ee7a Tr\u00e1i \u0110\u1ea5t, R\u1ed3ng th\u1ea7n Nam\u1ebfc c\u00f3 th\u00e2n h\u00ecnh m\u00e0u xanh to l\u1edbn, \u0111\u1ed3 s\u1ed9 v\u00e0 \u0111\u00e1ng s\u1ee3 h\u01a1n.", "Oozaru l\u00e0 m\u1ed9t sinh v\u1eadt kh\u1ed5ng l\u1ed3, \u0111\u00f3 ch\u00ednh l\u00e0 h\u00ecnh d\u00e1ng c\u1ee7a ng\u01b0\u1eddi Xayda khi h\u1ecd nh\u00ecn th\u1ea5y tr\u0103ng tr\u00f2n v\u00e0 bi\u1ebfn \u0111\u1ed5i.", "Black Goku Rose l\u00e0 h\u00ecnh th\u00e1i H\u1eafc Th\u1ea7n c\u1ee7a Black Goku. S\u1ee9c m\u1ea1nh H\u1eafc H\u1ed3ng c\u1ee7a h\u1eafn c\u00e0ng b\u00f9ng ch\u00e1y d\u1eef d\u1ed9i khi d\u1ed3n k\u1ebb \u0111\u1ecbch v\u00e0o \u0111\u01b0\u1eddng c\u00f9ng.", ""};
    private static byte[] levels = new byte[IDS.length];
    private static byte[] equipped = new byte[IDS.length];
    private static int[] fragments = new int[IDS.length];
    private static boolean loaded = false;

    private CollectionOffline() {
    }

    public static synchronized boolean handle$rawR411(int n2, int n3) {
        if (BrolyZCard505.handle(n2, n3)) {
            return true;
        }
        if (BrolyCollection397.handle(n2, n3)) {
            return true;
        }
        if (GokuMuiCardBonus.handle(n2, n3)) {
            return true;
        }
        if (VegetaEgoCollectionBonus.handle(n2, n3)) {
            return true;
        }
        CollectionActorSession.syncAndBeforeHandle();
        CollectionOffline.ensureLoaded();
        CollectionFragmentSystem.syncIntoOffline();
        if (n2 == 0) {
            CollectionOffline.publishCatalog();
            CollectionPowerGuard.afterHandle();
            return true;
        }
        if (n2 == 1) {
            int n4 = CollectionOffline.indexOf(n3);
            if (n4 < 0 || levels[n4] <= 0) {
                CollectionPowerGuard.afterHandle();
                return true;
            }
            CollectionOffline.equipped[n4] = (byte)(equipped[n4] != 1 ? 1 : 0);
            CollectionOffline.save();
            CollectionOffline.publishCatalog();
            CollectionPowerGuard.afterHandle();
            return true;
        }
        CollectionPowerGuard.afterHandle();
        return true;
    }

    private static void publishCatalog() {
        p p2 = p.a();
        O o = new O("");
        int n2 = 0;
        for (int i = 0; i < IDS.length; ++i) {
            I i2 = CollectionOffline.makeCard(i);
            o.b(i2);
            if (i2.H <= 0) continue;
            ++n2;
        }
        VegetaEgoCollectionSlot.publish(p2, o, n2, IDS.length);
    }

    private static I makeCard(int n2) {
        I i = new I();
        i.fr = IDS[n2];
        i.fs = n2 + 1;
        i.ft = CollectionOffline.iconFor(n2);
        i.D = RANKS[n2];
        i.E = 0;
        i.F = 0;
        i.z = NAMES[n2];
        i.A = DESCRIPTIONS[n2];
        i.a = CollectionOffline.optionsFor(n2);
        CollectionOffline.setRenderer(i, n2);
        i.H = levels[n2];
        i.I = equipped[n2];
        i.a((byte)0, (byte)0);
        CollectionDisplayState.applyCard(i, n2);
        i.aG();
        return i;
    }

    private static int iconFor(int n2) {
        if (n2 == 18) {
            byte by2 = levels[n2];
            if (by2 >= 3) {
                return 14249;
            }
            if (by2 >= 2) {
                return 14248;
            }
            return 14247;
        }
        return ICONS[n2];
    }

    private static void setRenderer(I i, int n2) {
        if (n2 == 20) {
            CollectionOffline.setActor(i, 1697, 1700, 1701);
            return;
        }
        int n3 = -1;
        if (n2 >= 0 && n2 <= 8) {
            n3 = n2 + 1;
        } else if (n2 == 9) {
            n3 = 34;
        } else if (n2 == 10) {
            n3 = 35;
        } else if (n2 == 11) {
            n3 = 36;
        } else if (n2 == 18) {
            n3 = 54;
        }
        if (n3 >= 0) {
            i.G = 0;
            i.e = new m();
            i.e.cG = n3;
            return;
        }
        if (n2 == 20) {
            return;
        }
        switch (n2) {
            case 12: {
                CollectionOffline.setActor(i, 141, 142, 143);
                return;
            }
            case 13: {
                CollectionOffline.setActor(i, 123, 124, 125);
                return;
            }
            case 14: {
                CollectionOffline.setActor(i, 135, 136, 137);
                return;
            }
            case 15: {
                CollectionOffline.setActor(i, 144, 145, 146);
                return;
            }
            case 16: {
                CollectionOffline.setActor(i, 965, 966, 967);
                return;
            }
            case 17: {
                CollectionOffline.setActor(i, 103, 104, 105);
                return;
            }
            case 19: {
                CollectionOffline.setActor(i, 975, 976, 977);
                return;
            }
        }
        CollectionOffline.setActor(i, 101, 57, 66);
    }

    private static void setActor(I i, int n2, int n3, int n4) {
        c_0 c_02 = new c_0();
        c_02.aB = n2;
        c_02.aD = n3;
        c_02.aC = n4;
        c_02.aE = -1;
        i.G = 1;
        i.k = c_02;
    }

    private static H[] optionsFor(int n2) {
        if (n2 == 20) {
            CollectionOffline.ensureBeastOptions();
            H[] hArray = new H[]{CollectionOffline.opt(522, 8, 0), CollectionOffline.opt(50, 2, 1), CollectionOffline.opt(50, 4, 2), CollectionOffline.opt(50, 5, 3), CollectionOffline.opt(523, 4, 3), CollectionOffline.opt(524, 8, 3)};
            return hArray;
        }
        switch (n2) {
            case 0: {
                return CollectionOffline.opts(6, 10, 15, 25);
            }
            case 1: {
                return CollectionOffline.opts(7, 10, 15, 25);
            }
            case 2: {
                return CollectionOffline.opts(0, 1, 3, 5);
            }
            case 3: {
                return CollectionOffline.opts(6, 15, 25, 50);
            }
            case 4: {
                return CollectionOffline.opts(7, 15, 25, 50);
            }
            case 5: {
                return CollectionOffline.opts(0, 3, 5, 7);
            }
            case 6: {
                return CollectionOffline.opts(27, 1, 3, 5);
            }
            case 7: {
                return CollectionOffline.opts(28, 1, 3, 5);
            }
            case 8: {
                return CollectionOffline.opts(47, 5, 10, 15);
            }
            case 9: {
                return CollectionOffline.mixedOpts(7, 30, 0, 5, 6, 50);
            }
            case 10: {
                return CollectionOffline.mixedOpts(6, 30, 7, 50, 0, 5);
            }
            case 11: {
                return CollectionOffline.mixedOpts(0, 5, 7, 30, 6, 50);
            }
            case 12: {
                return CollectionOffline.mixedOpts(47, 15, 0, 15, 47, 50);
            }
            case 13: {
                return CollectionOffline.mixedOpts(7, 100, 114, 1, 114, 1);
            }
            case 14: {
                return CollectionOffline.mixedOpts(6, 100, 0, 20, 0, 20);
            }
            case 15: {
                return CollectionOffline.opts(175, 5, 8, 11);
            }
            case 16: {
                return CollectionOffline.opts(50, 1, 2, 3);
            }
            case 17: {
                return CollectionOffline.mixedOpts(77, 1, 14, 1, 14, 2);
            }
            case 18: {
                return CollectionOffline.oozaruOpts();
            }
            case 19: {
                return CollectionAuditFix.roseOptions();
            }
        }
        return null;
    }

    private static H[] opts(int n2, int n3, int n4, int n5) {
        H[] hArray = new H[]{CollectionOffline.opt(n2, n3, 0), CollectionOffline.opt(n2, n4, 1), CollectionOffline.opt(n2, n5, 2)};
        return hArray;
    }

    private static H[] mixedOpts(int n2, int n3, int n4, int n5, int n6, int n7) {
        H[] hArray = new H[]{CollectionOffline.opt(n2, n3, 0), CollectionOffline.opt(n4, n5, 1), CollectionOffline.opt(n6, n7, 2)};
        return hArray;
    }

    private static H[] oozaruOpts() {
        H[] hArray = new H[]{CollectionOffline.opt(50, 1, 0), CollectionOffline.opt(50, 4, 1), CollectionOffline.opt(14, 5, 2), CollectionOffline.opt(77, 10, 3), CollectionOffline.opt(103, 5, 3), CollectionOffline.opt(94, 3, 3)};
        return hArray;
    }

    private static H[] kidMonkeyOpts() {
        H[] hArray = new H[]{CollectionOffline.opt(204, 10, 0), CollectionOffline.opt(50, 4, 1), CollectionOffline.opt(14, 5, 2), CollectionOffline.opt(50, 6, 3), CollectionOffline.opt(103, 8, 3), CollectionOffline.opt(14, 3, 3)};
        return hArray;
    }

    private static H opt(int n2, int n3, int n4) {
        H h = new H(n2, n3);
        h.C = (byte)n4;
        return h;
    }

    private static int indexOf(int n2) {
        for (int i = 0; i < IDS.length; ++i) {
            if (IDS[i] != n2) continue;
            return i;
        }
        return -1;
    }

    private static String storeName() {
        String string;
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string = "";
        }
        return "col1_" + Integer.toHexString(string == null ? 0 : string.hashCode());
    }

    private static void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            byte[] byArray = GiftCodeClaimStore.a(CollectionOffline.storeName());
            if (byArray == null || byArray.length == 0) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = dataInputStream.readUnsignedByte();
            if (n2 != 3) {
                return;
            }
            int n3 = dataInputStream.readUnsignedByte();
            for (int i = 0; i < n3; ++i) {
                int n4 = dataInputStream.readUnsignedShort();
                byte by2 = dataInputStream.readByte();
                byte by3 = dataInputStream.readByte();
                int n5 = dataInputStream.readInt();
                int n6 = CollectionOffline.indexOf(n4);
                if (n6 < 0) continue;
                CollectionOffline.levels[n6] = by2;
                CollectionOffline.equipped[n6] = by3;
                CollectionOffline.fragments[n6] = n5;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(3);
            dataOutputStream.writeByte(IDS.length);
            for (int i = 0; i < IDS.length; ++i) {
                dataOutputStream.writeShort(IDS[i]);
                dataOutputStream.writeByte(levels[i]);
                dataOutputStream.writeByte(equipped[i]);
                dataOutputStream.writeInt(fragments[i]);
            }
            dataOutputStream.flush();
            GiftCodeClaimStore.a(CollectionOffline.storeName(), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        CollectionOffline.FRAGMENT_IDS[19] = 2100;
        CollectionOffline.DESCRIPTIONS[20] = "C\u01a1n th\u1ecbnh n\u1ed9 khi Piccolo g\u1eb7p nguy hi\u1ec3m \u0111\u00e3 \u0111\u00e1nh th\u1ee9c s\u1ee9c m\u1ea1nh Beast ng\u1ee7 s\u00e2u b\u00ean trong Gohan.";
        CollectionOffline.ICONS[20] = 17248;
        CollectionOffline.FRAGMENT_IDS[20] = 2101;
    }

    private static void setBeastOpt(int n2, String string) {
        block4: {
            am am2;
            block7: {
                bu_0[] bu_0Array;
                block6: {
                    block5: {
                        am2 = am.a_am_a();
                        if (am2 == null) break block4;
                        if (am2.var_a_bu_0_arr_a != null) break block5;
                        bu_0Array = new bu_0[525];
                        break block6;
                    }
                    if (am2.var_a_bu_0_arr_a.length >= 525) break block7;
                    bu_0Array = new bu_0[525];
                    System.arraycopy(am2.var_a_bu_0_arr_a, 0, bu_0Array, 0, am2.var_a_bu_0_arr_a.length);
                }
                am2.var_a_bu_0_arr_a = bu_0Array;
            }
            if (am2.var_a_bu_0_arr_a[n2] == null) {
                am2.var_a_bu_0_arr_a[n2] = new bu_0();
            }
            am2.var_a_bu_0_arr_a[n2].ui = n2;
            am2.var_a_bu_0_arr_a[n2].hL = string;
        }
    }

    private static void ensureBeastOptions() {
        CollectionOffline.setBeastOpt(522, "Khi HP d\u01b0\u1edbi 50%, s\u00e1t th\u01b0\u01a1ng Kamejoko +#%");
        CollectionOffline.setBeastOpt(523, "S\u00e1t th\u01b0\u01a1ng ch\u00ed m\u1ea1ng +#%");
        CollectionOffline.setBeastOpt(524, "S\u00e1t th\u01b0\u01a1ng Kamejoko +#%");
    }

    public static synchronized boolean handle(int n2, int n3) {
        return CollectionRuleR412.handleR412(n2, n3);
    }
}

