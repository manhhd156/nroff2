/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.a.H;
import a.a.e_0;
import a.a.h_0;
import a.a.j_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.aE;
import a.ai_0;
import a.am;
import a.bK;
import a.bW;
import a.bl_0;
import patch.ActivationRecycleFix;
import patch.CL;
import patch.ShopItemFactory;

public final class RC
implements aE {
    public static final RC INSTANCE = new RC();
    private static final int BROKEN_CAPSULE = 1634;
    private static final int ACTIVATION_CAPSULE = 1655;
    private static final int RECYCLE_ORE = 1656;
    private static final int RECYCLE_ORE_COST = 3;
    private static final int GEM_COST = 500;
    private static boolean recyclePending;
    private static boolean recycleCombineMode;
    private static boolean capsulePending;
    private static boolean capsuleCombineMode;
    private static boolean destroyMode;

    private RC() {
    }

    private static H player() {
        try {
            r_0 r_02 = r_0.a();
            return r_02 == null ? null : r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean empty(w_0 w_02) {
        return w_02 == null || w_02.av();
    }

    private static boolean hasActivationOption(w_0 w_02) {
        if (w_02 != null && !RC.empty(w_02)) {
            w_02.fU();
            if (w_02.cE != null) {
                int n2 = w_02.xk;
                if (n2 < 0) {
                    n2 = 0;
                }
                if (n2 > w_02.cE.length) {
                    n2 = w_02.cE.length;
                }
                for (int i = 0; i < n2; ++i) {
                    int n3 = w_02.cE[i];
                    if (n3 >= 127 && n3 <= 144) {
                        return true;
                    }
                    if (n3 >= 237 && n3 <= 240) {
                        return true;
                    }
                    if (n3 < 255 || n3 > 265) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private static String itemName(w_0 w_02) {
        Object object;
        try {
            object = bW.a((short)w_02.cG);
            if (object != null && ((bK)object).hE != null) {
                return ((bK)object).hE;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        object = new StringBuffer("Trang b\u1ecb #");
        ((StringBuffer)object).append(w_02.cG);
        return ((StringBuffer)object).toString();
    }

    private static int countItem(H h, int n2) {
        if (h == null || h.e == null) {
            return 0;
        }
        long l2 = 0L;
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (RC.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0 || (l2 += (long)w_02.xh) <= Integer.MAX_VALUE) continue;
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }

    private static int findEmpty(H h) {
        if (h == null || h.e == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            if (!RC.empty(h.e[i])) continue;
            return i;
        }
        return -1;
    }

    private static int findStack(H h, int n2) {
        if (h == null || h.e == null) {
            return -1;
        }
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (RC.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0) continue;
            return i;
        }
        return -1;
    }

    private static boolean canAdd(H h, int n2) {
        return RC.findStack(h, n2) >= 0 || RC.findEmpty(h) >= 0;
    }

    private static boolean addStack(H h, int n2, int n3) {
        if (h == null || h.e == null || n3 <= 0) {
            return false;
        }
        int n4 = RC.findStack(h, n2);
        if (n4 >= 0) {
            long l2 = (long)h.e[n4].xh + (long)n3;
            h.e[n4].xh = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
            return true;
        }
        int n5 = RC.findEmpty(h);
        if (n5 < 0) {
            return false;
        }
        h.e[n5] = w_0.b(n2, n3, -1, 0);
        return true;
    }

    private static void consumeN(H h, int n2, int n3) {
        if (h == null || h.e == null || n3 <= 0) {
            return;
        }
        for (int i = 0; i < h.e.length && n3 > 0; ++i) {
            w_0 w_02 = h.e[i];
            if (RC.empty(w_02) || w_02.cG != n2 || w_02.xh <= 0) continue;
            int n4 = w_02.xh < n3 ? w_02.xh : n3;
            w_02.xh -= n4;
            n3 -= n4;
            if (w_02.xh > 0) continue;
            w_02.clear();
        }
    }

    private static void save(H h) {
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

    private static int activationIndexFrom(H h, int n2) {
        if (h == null || h.e == null) {
            return -1;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        for (int i = n2; i < h.e.length; ++i) {
            if (!ActivationRecycleFix.hasActivationOption(h.e[i])) continue;
            return i;
        }
        return -1;
    }

    private static String slotLabel(int n2) {
        StringBuffer stringBuffer = new StringBuffer("\u00d4 ");
        stringBuffer.append(n2 + 1);
        return stringBuffer.toString();
    }

    private static void showDecomposeList(int n2) {
        H h = RC.player();
        if (h == null || h.e == null) {
            return;
        }
        int n3 = RC.activationIndexFrom(h, n2);
        if (n3 < 0) {
            if (n2 > 0) {
                RC.showDecomposeList(0);
                return;
            }
            e_0.B("Kh\u00f4ng c\u00f3 trang b\u1ecb K\u00edch ho\u1ea1t trong h\u00e0nh trang \u0111\u1ec3 ph\u00e2n r\u00e3.");
            return;
        }
        int n4 = RC.activationIndexFrom(h, n3 + 1);
        int n5 = n4 < 0 ? -1 : RC.activationIndexFrom(h, n4 + 1);
        StringBuffer stringBuffer = new StringBuffer("Ch\u1ecdn trang b\u1ecb K\u00edch ho\u1ea1t mu\u1ed1n ph\u00e2n r\u00e3:\n1. ");
        stringBuffer.append(RC.itemName(h.e[n3]));
        stringBuffer.append(" (");
        stringBuffer.append(RC.slotLabel(n3));
        stringBuffer.append(")");
        if (n4 >= 0) {
            stringBuffer.append("\n2. ");
            stringBuffer.append(RC.itemName(h.e[n4]));
            stringBuffer.append(" (");
            stringBuffer.append(RC.slotLabel(n4));
            stringBuffer.append(")");
        }
        bl_0 bl_02 = new bl_0("Ch\u1ecdn 1", INSTANCE, 2, new Integer(n3));
        bl_0 bl_03 = n4 >= 0 ? new bl_0("Ch\u1ecdn 2", INSTANCE, 2, new Integer(n4)) : null;
        bl_0 bl_04 = n5 >= 0 ? new bl_0("Trang ti\u1ebfp", INSTANCE, 5, new Integer(n4 + 1)) : new bl_0("H\u1ee7y", INSTANCE, 5, null);
        RC.showThree(stringBuffer.toString(), bl_02, bl_03, bl_04);
    }

    private static void showThree(String string, bl_0 bl_02, bl_0 bl_03, bl_0 bl_04) {
        ai_0.var_a_ah_0_a.a(string, bl_02, bl_03, bl_04);
        ai_0.var_a_ah_0_a.dp();
    }

    private static void showDecompose(int n2) {
        H h = RC.player();
        if (h == null || h.e == null || n2 < 0 || n2 >= h.e.length || !ActivationRecycleFix.hasActivationOption(h.e[n2])) {
            RC.openDecompose();
            return;
        }
        w_0 w_02 = h.e[n2];
        StringBuffer stringBuffer = new StringBuffer("Ph\u00e2n r\u00e3 ");
        stringBuffer.append(RC.itemName(w_02));
        stringBuffer.append(" (");
        stringBuffer.append(RC.slotLabel(n2));
        stringBuffer.append(")?\nNh\u1eadn: 1 Kho\u00e1ng t\u00e1i ch\u1ebf.");
        String string = stringBuffer.toString();
        bl_0 bl_02 = new bl_0("Ph\u00e2n r\u00e3", INSTANCE, 1, new Integer(n2));
        bl_0 bl_03 = new bl_0("H\u1ee7y", INSTANCE, 5, null);
        ai_0.b(string, bl_02, bl_03);
    }

    private static void decompose(int n2) {
        H h = RC.player();
        if (h == null || h.e == null || n2 < 0 || n2 >= h.e.length) {
            return;
        }
        w_0 w_02 = h.e[n2];
        if (!ActivationRecycleFix.hasActivationOption(w_02)) {
            e_0.B("Trang b\u1ecb kh\u00f4ng c\u00f2n h\u1ee3p l\u1ec7 \u0111\u1ec3 ph\u00e2n r\u00e3.");
            return;
        }
        String string = RC.itemName(w_02);
        w_02.clear();
        if (!RC.addStack(h, 1656, 1)) {
            e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y.");
            return;
        }
        RC.save(h);
        StringBuffer stringBuffer = new StringBuffer("\u0110\u00e3 ph\u00e2n r\u00e3 ");
        stringBuffer.append(string);
        stringBuffer.append(" v\u00e0 nh\u1eadn 1 Kho\u00e1ng t\u00e1i ch\u1ebf.");
        e_0.B(stringBuffer.toString());
    }

    public static void openRecycle() {
        capsulePending = true;
        j_0.ap(501);
    }

    private static void recycle() {
        H h = RC.player();
        if (h == null) {
            return;
        }
        if (RC.countItem(h, 1656) < 3) {
            e_0.B("C\u1ea7n 3 Kho\u00e1ng t\u00e1i ch\u1ebf.");
            return;
        }
        if (RC.countItem(h, 1634) < 1) {
            e_0.B("C\u1ea7n 1 Capsule V\u1ee1.");
            return;
        }
        if (h.xv < 500) {
            e_0.B("C\u1ea7n 500 ng\u1ecdc \u0111\u1ec3 t\u00e1i t\u1ea1o.");
            return;
        }
        if (!RC.canAdd(h, 1655)) {
            e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y.");
            return;
        }
        RC.consumeN(h, 1656, 3);
        RC.consumeN(h, 1634, 1);
        h.xv -= 500;
        if (!RC.addStack(h, 1655, 1)) {
            e_0.B("Kh\u00f4ng th\u1ec3 t\u1ea1o Capsule K\u00edch ho\u1ea1t.");
            return;
        }
        RC.save(h);
        e_0.B("T\u00e1i t\u1ea1o th\u00e0nh c\u00f4ng 1 Capsule K\u00edch ho\u1ea1t 1 m\u00f3n t\u1ef1 ch\u1ecdn.");
    }

    public static void openActivationCapsule(H h, w_0 w_02) {
        block5: {
            block7: {
                block6: {
                    if (h == null || w_02 == null) break block5;
                    if (w_02.cG != 1655) break block6;
                    destroyMode = false;
                    break block7;
                }
                if (w_02.cG != 2000) break block5;
                destroyMode = true;
            }
            if (w_02.xh > 0) {
                O o = new O("Capsule K\u00edch ho\u1ea1t");
                o.b(new bl_0("Ch\u1ecdn \u00e1o", INSTANCE, 10, new Integer(0)));
                o.b(new bl_0("Ch\u1ecdn qu\u1ea7n", INSTANCE, 10, new Integer(1)));
                o.b(new bl_0("Ch\u1ecdn g\u0103ng", INSTANCE, 10, new Integer(2)));
                o.b(new bl_0("Ch\u1ecdn gi\u00e0y", INSTANCE, 10, new Integer(3)));
                o.b(new bl_0("Ch\u1ecdn rada", INSTANCE, 10, new Integer(4)));
                o.b(new bl_0("\u0110\u00f3ng", INSTANCE, 99, null));
                if (ai_0.var_a_aD_a != null) {
                    ai_0.var_a_aD_a.a(o);
                }
            }
        }
    }

    private static String categoryName(int n2) {
        switch (n2) {
            case 0: {
                return "\u00c1o";
            }
            case 1: {
                return "Qu\u1ea7n";
            }
            case 2: {
                return "G\u0103ng";
            }
            case 3: {
                return "Gi\u00e0y";
            }
        }
        return "Rada";
    }

    private static void showCategory(int n2) {
        if (n2 < 0 || n2 > 4) {
            n2 = 0;
        }
        String string = RC.categoryName(n2);
        StringBuffer stringBuffer = new StringBuffer("Ch\u1ecdn ");
        stringBuffer.append(string);
        bl_0 bl_02 = new bl_0(stringBuffer.toString(), INSTANCE, 10, new Integer(n2));
        bl_0 bl_03 = new bl_0("\u0110\u1ed3 ti\u1ebfp", INSTANCE, 11, new Integer(n2));
        bl_0 bl_04 = new bl_0("H\u1ee7y", INSTANCE, 12, null);
        StringBuffer stringBuffer2 = new StringBuffer("Capsule K\u00edch ho\u1ea1t\nCh\u1ecdn lo\u1ea1i trang b\u1ecb mu\u1ed1n nh\u1eadn: ");
        stringBuffer2.append(string);
        stringBuffer2.append(".\nTrang b\u1ecb trong lo\u1ea1i \u0111\u00e3 ch\u1ecdn s\u1ebd \u0111\u01b0\u1ee3c l\u1ea5y ng\u1eabu nhi\u00ean t\u1eeb shop \u0111\u00fang h\u00e0nh tinh; Set K\u00edch Ho\u1ea1t c\u0169ng ch\u1ec9 thu\u1ed9c h\u00e0nh tinh \u0111\u00f3.");
        RC.showThree(stringBuffer2.toString(), bl_02, bl_03, bl_04);
        bl_02.tH = ai_0.jZ / 2 - 110;
        bl_03.tH = ai_0.jZ / 2 - 30;
        bl_04.tH = ai_0.jZ / 2 + 50;
    }

    private static int effectOptionForSet(int n2) {
        switch (n2) {
            case 127: {
                return 139;
            }
            case 128: {
                return 140;
            }
            case 129: {
                return 141;
            }
            case 130: {
                return 142;
            }
            case 131: {
                return 143;
            }
            case 132: {
                return 144;
            }
            case 133: {
                return 136;
            }
            case 134: {
                return 137;
            }
            case 135: {
                return 138;
            }
        }
        return -1;
    }

    private static int[] shopPool(int n2, int n3) {
        if (n2 < 0 || n2 > 2) {
            n2 = 0;
        }
        if (n3 < 0 || n3 > 4) {
            n3 = 0;
        }
        if (n2 == 0) {
            switch (n3) {
                case 0: {
                    return new int[]{0, 33, 3, 34, 136, 137, 138, 139, 230, 231, 232, 233};
                }
                case 1: {
                    return new int[]{6, 35, 9, 36, 140, 141, 142, 143, 242, 243, 244, 245};
                }
                case 2: {
                    return new int[]{21, 24, 37, 38, 144, 145, 146, 147, 254, 255, 256, 257};
                }
                case 3: {
                    return new int[]{27, 30, 39, 40, 148, 149, 150, 151, 266, 267, 268, 269};
                }
            }
            return new int[]{12, 57, 58, 59, 184, 185, 186, 187, 278, 279, 280, 281};
        }
        if (n2 == 1) {
            switch (n3) {
                case 0: {
                    return new int[]{1, 41, 4, 42, 152, 153, 154, 155, 234, 235, 236, 237};
                }
                case 1: {
                    return new int[]{7, 43, 10, 44, 156, 157, 158, 159, 246, 247, 248, 249};
                }
                case 2: {
                    return new int[]{22, 46, 25, 45, 160, 161, 162, 163, 258, 259, 260, 261};
                }
                case 3: {
                    return new int[]{28, 47, 31, 48, 164, 165, 166, 167, 270, 271, 272, 273};
                }
            }
            return new int[]{12, 57, 58, 59, 184, 185, 186, 187, 278, 279, 280, 281};
        }
        switch (n3) {
            case 0: {
                return new int[]{2, 49, 5, 50, 168, 169, 170, 171, 238, 239, 240, 241};
            }
            case 1: {
                return new int[]{8, 51, 11, 52, 172, 173, 174, 175, 250, 251, 252, 253};
            }
            case 2: {
                return new int[]{23, 53, 26, 54, 176, 177, 178, 179, 262, 263, 264, 265};
            }
            case 3: {
                return new int[]{29, 55, 32, 56, 180, 181, 182, 183, 274, 275, 276, 277};
            }
        }
        return new int[]{12, 57, 58, 59, 184, 185, 186, 187, 278, 279, 280, 281};
    }

    private static int randomShopItemForCategory(int n2, int n3) {
        int[] nArray = RC.shopPool(n2, n3);
        if (nArray == null || nArray.length == 0) {
            return 12;
        }
        return nArray[h_0.w(nArray.length)];
    }

    private static boolean capsuleWillFreeSlot(H h) {
        if (h == null || h.e == null) {
            return false;
        }
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (RC.empty(w_02) || w_02.cG != 1655 || w_02.xh != 1) continue;
            return true;
        }
        return false;
    }

    private static void openRandomActivation(int n2) {
        if (destroyMode) {
            destroyMode = false;
            RC.openRandomDestroyActivation(n2);
            return;
        }
        H h = RC.player();
        if (h == null) {
            return;
        }
        if (RC.countItem(h, 1655) < 1) {
            e_0.B("B\u1ea1n kh\u00f4ng c\u00f2n Capsule K\u00edch ho\u1ea1t.");
            return;
        }
        if (RC.findEmpty(h) < 0 && !RC.capsuleWillFreeSlot(h)) {
            e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y.");
            return;
        }
        byte by2 = h.aX;
        if (by2 < 0 || by2 > 2) {
            by2 = 0;
        }
        int n3 = w_0.randomSetForRace(by2);
        int n4 = w_0.primaryEffectForSet(n3);
        int n5 = RC.randomShopItemForCategory(by2, n2);
        RC.consumeN(h, 1655, 1);
        int n6 = RC.findEmpty(h);
        if (n6 < 0) {
            e_0.B("Kh\u00f4ng t\u00ecm th\u1ea5y \u00f4 tr\u1ed1ng sau khi m\u1edf Capsule.");
            return;
        }
        w_0 w_02 = ShopItemFactory.b(n5, 1, n3, 0);
        if (n4 >= 0) {
            w_02.v(n4, 0);
        }
        w_0.ensureActivationOptions(w_02);
        w_02.fU();
        h.e[n6] = w_02;
        RC.save(h);
        StringBuffer stringBuffer = new StringBuffer("B\u1ea1n nh\u1eadn \u0111\u01b0\u1ee3c ");
        stringBuffer.append(RC.itemName(w_02));
        stringBuffer.append(" - Set K\u00edch Ho\u1ea1t ng\u1eabu nhi\u00ean.");
        e_0.B(stringBuffer.toString());
    }

    public void a(int n2, Object object) {
        if (n2 == 20) {
            if (RC.recycleFromCombine()) {
                capsulePending = true;
                j_0.ap(501);
            }
            return;
        }
        if (n2 == 12) {
            ai_0.cy();
            return;
        }
        if (n2 == 4) {
            ai_0.var_a_ak_0_a = null;
            RC.syncRecycleCombineMode(-1);
            am.a_am_a().al();
            return;
        }
        if (n2 == 1) {
            if (object instanceof Integer) {
                RC.decompose((Integer)object);
            }
        } else if (n2 == 2) {
            if (object instanceof Integer) {
                RC.showDecompose((Integer)object);
            }
        } else if (n2 == 5) {
            int n3 = object instanceof Integer ? (Integer)object : 0;
            RC.showDecomposeList(n3);
        } else if (n2 == 3) {
            RC.recycle();
        } else if (n2 == 10) {
            if (object instanceof Integer) {
                RC.openRandomActivation((Integer)object);
            }
        } else if (n2 == 11) {
            int n4 = object instanceof Integer ? (Integer)object : 0;
            RC.showCategory((n4 + 1) % 5);
        }
    }

    public static void openDecompose() {
        capsulePending = false;
        recyclePending = true;
        j_0.ap(501);
    }

    public static void syncRecycleCombineMode(int n2) {
        if (n2 == 501) {
            if (capsulePending) {
                capsuleCombineMode = true;
                recycleCombineMode = false;
                capsulePending = false;
                recyclePending = false;
            } else if (recyclePending) {
                recycleCombineMode = true;
                capsuleCombineMode = false;
                recyclePending = false;
            } else {
                recycleCombineMode = false;
                capsuleCombineMode = false;
            }
        } else {
            recycleCombineMode = false;
            capsuleCombineMode = false;
            capsulePending = false;
            recyclePending = false;
        }
    }

    public static boolean isRecycleCombineMode() {
        return recycleCombineMode || capsuleCombineMode;
    }

    public static boolean isActivationItem(w_0 w_02) {
        return ActivationRecycleFix.hasActivationOption(w_02);
    }

    public static String recycleItemName(w_0 w_02) {
        return RC.itemName(w_02);
    }

    public static boolean decomposeFromCombine(int n2) {
        H h = RC.player();
        if (h != null && h.e != null && n2 >= 0 && n2 < h.e.length && ActivationRecycleFix.hasActivationOption(h.e[n2])) {
            RC.decompose(n2);
            return true;
        }
        e_0.B("Trang b\u1ecb kh\u00f4ng c\u00f2n h\u1ee3p l\u1ec7 \u0111\u1ec3 ph\u00e2n r\u00e3.");
        return false;
    }

    public static boolean isCapsuleCombineMode() {
        return capsuleCombineMode;
    }

    public static String validateCapsuleSelection(H h, int[] nArray) {
        if (h == null) {
            return "Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n v\u1eadt.";
        }
        if (nArray == null) {
            return "H\u00e3y \u0111\u1eb7t 3 Kho\u00e1ng t\u00e1i ch\u1ebf v\u00e0 1 Capsule V\u1ee1 v\u00e0o \u00f4 ch\u1ebf t\u1ea1o.";
        }
        if (nArray.length != 2) {
            return "C\u1ea7n \u0111\u00fang 2 lo\u1ea1i nguy\u00ean li\u1ec7u: Kho\u00e1ng t\u00e1i ch\u1ebf v\u00e0 Capsule V\u1ee1.";
        }
        int n2 = 0;
        int n3 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            w_0 w_02 = h.e[nArray[i]];
            if (w_02 == null) {
                return "Nguy\u00ean li\u1ec7u kh\u00f4ng h\u1ee3p l\u1ec7.";
            }
            if (w_02.av()) {
                return "Nguy\u00ean li\u1ec7u kh\u00f4ng h\u1ee3p l\u1ec7.";
            }
            if (w_02.cG != 1656) {
                if (w_02.cG != 1634) {
                    return "Ch\u1ec9 \u0111\u01b0\u1ee3c \u0111\u1eb7t Kho\u00e1ng t\u00e1i ch\u1ebf v\u00e0 Capsule V\u1ee1.";
                }
            } else {
                n2 = w_02.xh;
                continue;
            }
            n3 = w_02.xh;
        }
        if (n2 < 3) {
            return "C\u1ea7n \u00edt nh\u1ea5t 3 Kho\u00e1ng t\u00e1i ch\u1ebf trong stack \u0111\u00e3 ch\u1ecdn.";
        }
        if (n3 < 1) {
            return "C\u1ea7n 1 Capsule V\u1ee1.";
        }
        if (h.xv < 500) {
            return "C\u1ea7n 500 ng\u1ecdc \u0111\u1ec3 t\u00e1i t\u1ea1o.";
        }
        if (!RC.canAdd(h, 1655)) {
            return "H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y.";
        }
        return null;
    }

    public static void confirmCapsuleFromCombine(int[] nArray) {
        H h = RC.player();
        String string = RC.validateCapsuleSelection(h, nArray);
        if (string != null) {
            e_0.B(string);
            return;
        }
        ai_0.b("T\u00e1i t\u1ea1o Capsule K\u00edch ho\u1ea1t?\nC\u1ea7n: 3 Kho\u00e1ng t\u00e1i ch\u1ebf + 1 Capsule V\u1ee1 + 500 ng\u1ecdc.\nNh\u1eadn: 1 Capsule K\u00edch ho\u1ea1t.", new bl_0("N\u00e2ng c\u1ea5p", INSTANCE, 20, null), new bl_0("H\u1ee7y", INSTANCE, 12, null));
    }

    public static boolean recycleFromCombine() {
        H h = RC.player();
        if (h == null) {
            return false;
        }
        if (RC.countItem(h, 1656) < 3) {
            e_0.B("C\u1ea7n 3 Kho\u00e1ng t\u00e1i ch\u1ebf.");
            return false;
        }
        if (RC.countItem(h, 1634) < 1) {
            e_0.B("C\u1ea7n 1 Capsule V\u1ee1.");
            return false;
        }
        if (h.xv < 500) {
            e_0.B("C\u1ea7n 500 ng\u1ecdc \u0111\u1ec3 t\u00e1i t\u1ea1o.");
            return false;
        }
        RC.recycle();
        return true;
    }

    public static String capsuleGuide() {
        return "Ch\u1ecdn 3 Kho\u00e1ng t\u00e1i ch\u1ebf\nCh\u1ecdn 1 Capsule V\u1ee1\nSau \u0111\u00f3 ch\u1ecdn 'N\u00e2ng c\u1ea5p'";
    }

    public static String capsuleIntro() {
        return "\u0110\u1eb7t nguy\u00ean li\u1ec7u v\u00e0o \u0111\u00e2y\n3 Kho\u00e1ng t\u00e1i ch\u1ebf + 1 Capsule V\u1ee1\n500 ng\u1ecdc \u2192 1 Capsule K\u00edch ho\u1ea1t";
    }

    private static int destroyItemForCategory(int n2, int n3) {
        if (n2 < 0 || n2 > 2) {
            n2 = 0;
        }
        if (n3 == 4) {
            return 656;
        }
        switch (n3) {
            default: {
                return 650 + n2 * 2;
            }
            case 1: {
                return 651 + n2 * 2;
            }
            case 2: {
                return 657 + n2 * 2;
            }
            case 3: 
        }
        return 658 + n2 * 2;
    }

    private static int destroySetForRace(int n2) {
        int[] nArray;
        if (n2 != 1) {
            nArray = n2 != 2 ? new int[]{127, 128, 129, 245} : new int[]{133, 134, 135, 241, 259};
        }
        nArray = new int[]{130, 131, 132, 237};
        return nArray[h_0.w(nArray.length)];
    }

    private static void openRandomDestroyActivation(int n2) {
        H h = RC.player();
        if (h == null) {
            return;
        }
        int n3 = RC.countItem(h, 2000);
        if (n3 < 1) {
            e_0.B("B\u1ea1n kh\u00f4ng c\u00f2n Capsule H\u1ee7y Di\u1ec7t.");
            return;
        }
        if (RC.findEmpty(h) < 0 && n3 != 1) {
            e_0.B("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y.");
            return;
        }
        byte by2 = h.aX;
        if (by2 < 0 || by2 > 2) {
            by2 = 0;
        }
        int n4 = RC.destroySetForRace(by2);
        int n5 = w_0.primaryEffectForSet(n4);
        int n6 = RC.destroyItemForCategory(by2, n2);
        w_0 w_02 = ShopItemFactory.b(n6, 1, n4, 0);
        if (w_02 == null) {
            e_0.B("Kh\u00f4ng th\u1ec3 t\u1ea1o trang b\u1ecb H\u1ee7y Di\u1ec7t.");
            return;
        }
        if (n5 >= 0) {
            w_02.v(n5, 0);
        }
        w_0.ensureActivationOptions(w_02);
        CL.randomizeDestroyStatsAtPurchase(11, 650, w_02);
        w_02.fU();
        RC.consumeN(h, 2000, 1);
        int n7 = RC.findEmpty(h);
        if (n7 < 0) {
            e_0.B("Kh\u00f4ng t\u00ecm th\u1ea5y \u00f4 tr\u1ed1ng sau khi m\u1edf Capsule.");
            return;
        }
        h.e[n7] = w_02;
        RC.save(h);
        StringBuffer stringBuffer = new StringBuffer("B\u1ea1n nh\u1eadn \u0111\u01b0\u1ee3c ");
        stringBuffer.append(RC.itemName(w_02));
        stringBuffer.append(" - H\u1ee7y Di\u1ec7t + Set K\u00edch Ho\u1ea1t theo h\u00e0nh tinh.");
        e_0.B(stringBuffer.toString());
    }
}

