/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.O;
import a.a.W;
import a.a.e_0;
import a.a.r_0;
import a.ab;
import a.am;
import a.ba;
import a.bv_0;
import a.d_0;
import a.m;

public final class PlantInvasionQuest {
    private static final int TASK = 30;
    private static final int BARDock = 70;
    private static final int BERRY = 71;
    private static final int TOBI = 81;
    private static final int CABIRA = 80;
    private static final int OINTMENT = 1016;
    private static final int SHOP_BERRY = 37;
    private static final int CHILLED = -30201;
    private static final int CHILLED_2 = -30202;

    private PlantInvasionQuest() {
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

    public static String[] main() {
        return new String[]{"30", "Ch\u1ea1m tr\u00e1n ng\u01b0\u1eddi ngo\u00e0i h\u00e0nh tinh", "T\u00ecm n\u01a1i phi thuy\u1ec1n l\u1ea1 v\u1eeba \u0111\u00e1p\nGiao chi\u1ebfn v\u1edbi t\u00ean tr\u00f9m\nQuay v\u1ec1 hang g\u1eb7p Berry g\u1ea5p\nD\u00f9ng thu\u1ed1c m\u1ee1 tr\u1ecb th\u01b0\u01a1ng\nH\u1ea1 20.000 Tobi, Cabira \u1edf R\u1eebng nguy\u00ean th\u1ee7y\nH\u1ea1 Chilled\nH\u1ea1 Chilled c\u1ea5p 2\nH\u1ea1 Chilled b\u1ea5t k\u1ef3 100 l\u1ea7n\nB\u00e1o cho Bardock\nB\u1ea3o v\u1ec7 h\u00e0nh tinh th\u1ef1c v\u1eadt, h\u1ea1 nh\u1eefng k\u1ebb x\u00e2m l\u01b0\u1ee3c.\n- Th\u01b0\u1edfng 10.000.000 s\u1ee9c m\u1ea1nh\n- Th\u01b0\u1edfng 10.000.000 ti\u1ec1m n\u0103ng"};
    }

    public static String[][] steps() {
        return new String[][]{{"30", "T\u00ecm n\u01a1i phi thuy\u1ec1n l\u1ea1 v\u1eeba \u0111\u00e1p", "1", "T\u00ecm n\u01a1i phi thuy\u1ec1n l\u1ea1 v\u1eeba \u0111\u00e1p t\u1ea1i L\u00e0ng Plant nguy\u00ean th\u1ee7y", "-1", "163", "135"}, {"30", "Giao chi\u1ebfn v\u1edbi t\u00ean tr\u00f9m", "1", "T\u1ea5n c\u00f4ng Chilled m\u1ed9t l\u1ea7n", "-1", "163", "136"}, {"30", "Quay v\u1ec1 hang g\u1eb7p Berry g\u1ea5p", "1", "Quay v\u1ec1 Khu hang \u0111\u1ed9ng v\u00e0 g\u1eb7p Berry", "71", "160", "137"}, {"30", "D\u00f9ng thu\u1ed1c m\u1ee1 tr\u1ecb th\u01b0\u01a1ng", "1", "Mua Thu\u1ed1c m\u1ee1 t\u1eeb Berry v\u00e0 s\u1eed d\u1ee5ng", "71", "160", "138"}, {"30", "H\u1ea1 20.000 Tobi, Cabira \u1edf R\u1eebng nguy\u00ean th\u1ee7y", "20000", "H\u1ea1 t\u1ed5ng c\u1ed9ng 20.000 Tobi v\u00e0 Cabira t\u1ea1i R\u1eebng nguy\u00ean th\u1ee7y", "-1", "162", "139"}, {"30", "H\u1ea1 Chilled", "1", "H\u1ea1 Chilled t\u1ea1i L\u00e0ng Plant nguy\u00ean th\u1ee7y", "-1", "163", "140"}, {"30", "H\u1ea1 Chilled c\u1ea5p 2", "1", "H\u1ea1 Chilled c\u1ea5p 2 t\u1ea1i L\u00e0ng Plant nguy\u00ean th\u1ee7y", "-1", "163", "141"}, {"30", "H\u1ea1 Chilled b\u1ea5t k\u1ef3 100 l\u1ea7n", "100", "H\u1ea1 Chilled ho\u1eb7c Chilled c\u1ea5p 2 t\u1ed5ng c\u1ed9ng 100 l\u1ea7n", "-1", "163", "142"}, {"30", "B\u00e1o cho Bardock", "1", "Quay v\u1ec1 Khu hang \u0111\u1ed9ng v\u00e0 b\u00e1o cho Bardock", "70", "160", "143"}};
    }

    private static void sync(H h) {
        if (h == null) {
            return;
        }
        try {
            W.N(h);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            r_0 r_02 = r_0.a();
            if (r_02 != null) {
                r_02.fL();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setStep(H h, int n2) {
        if (h == null) {
            return;
        }
        h.an = (short)n2;
        h.ao = 0;
        PlantInvasionQuest.sync(h);
        try {
            String[][] stringArray = PlantInvasionQuest.steps();
            if (n2 >= 0 && n2 < stringArray.length) {
                e_0.B("Nhi\u1ec7m v\u1ee5 ti\u1ebfp theo: " + stringArray[n2][1]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void show(int n2, String string, String[] stringArray) {
        try {
            bv_0 bv_02 = am.a((short)n2);
            if (bv_02 == null) {
                return;
            }
            am.a(stringArray, bv_02);
            d_0.a(string, bv_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean shopUnlocked(H h) {
        if (h == null) {
            return false;
        }
        return h.yk > 30 || h.yk == 30 && h.an >= 2;
    }

    public static boolean onNpcOpen(int n2, int n3) {
        H h = PlantInvasionQuest.player();
        if (h == null) {
            return false;
        }
        if (n2 == 71 && n3 == 160 && PlantInvasionQuest.shopUnlocked(h)) {
            if (h.yk == 30 && h.an == 2) {
                PlantInvasionQuest.show(n2, "Bardock \u0111ang b\u1ecb th\u01b0\u01a1ng. Em c\u00f3 Thu\u1ed1c m\u1ee1, h\u00e3y d\u00f9ng n\u00f3 tr\u1ecb th\u01b0\u01a1ng tr\u01b0\u1edbc khi ti\u1ebfp t\u1ee5c.", new String[]{"C\u1eeda h\u00e0ng", "\u0110\u00f3ng"});
            } else {
                PlantInvasionQuest.show(n2, "Em c\u00f3 Thu\u1ed1c m\u1ee1. Anh c\u1ea7n th\u00ec c\u1ee9 l\u1ea5y nh\u00e9!", new String[]{"C\u1eeda h\u00e0ng", "\u0110\u00f3ng"});
            }
            return true;
        }
        if (h.yk == 30 && n2 == 70 && n3 == 160 && h.an == 8) {
            PlantInvasionQuest.show(n2, "C\u1eadu \u0111\u00e3 b\u1ea3o v\u1ec7 \u0111\u01b0\u1ee3c n\u01a1i n\u00e0y. C\u1ea3m \u01a1n c\u1eadu \u0111\u00e3 gi\u00fap ta v\u00e0 Berry.", new String[]{"OK"});
            return true;
        }
        return false;
    }

    public static boolean onNpcSelect(int n2, int n3, int n4) {
        H h = PlantInvasionQuest.player();
        if (h == null) {
            return false;
        }
        if (n2 == 71 && n3 == 160 && PlantInvasionQuest.shopUnlocked(h)) {
            if (n4 == 0) {
                if (h.yk == 30 && h.an == 2) {
                    PlantInvasionQuest.setStep(h, 3);
                }
                try {
                    O.ap(37);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            return true;
        }
        if (h.yk == 30 && n2 == 70 && n3 == 160 && h.an == 8) {
            if (n4 == 0) {
                PlantInvasionQuest.finish(h);
            }
            return true;
        }
        return false;
    }

    public static void onMapEntered(int n2) {
        H h = PlantInvasionQuest.player();
        if (h == null || h.yk != 30) {
            return;
        }
        if (h.an == 0 && n2 == 163) {
            PlantInvasionQuest.setStep(h, 1);
            try {
                e_0.B("\u0110\u00e3 t\u00ecm th\u1ea5y n\u01a1i phi thuy\u1ec1n l\u1ea1 v\u1eeba \u0111\u00e1p. H\u00e3y giao chi\u1ebfn v\u1edbi Chilled.");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static void onBossHit(int n2) {
        H h = PlantInvasionQuest.player();
        if (h == null || h.yk != 30 || h.an != 1) {
            return;
        }
        if (n2 == -30201) {
            PlantInvasionQuest.setStep(h, 2);
            try {
                e_0.B("\u0110\u00e3 ch\u1ea1m tr\u00e1n Chilled. H\u00e3y quay v\u1ec1 hang g\u1eb7p Berry g\u1ea5p.");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static void onItemUse(ab ab2) {
    }

    public static void onMobDefeated(m m2) {
        H h = PlantInvasionQuest.player();
        if (h == null || h.yk != 30 || h.an != 4 || m2 == null) {
            return;
        }
        if (ba.pU != 162) {
            return;
        }
        int n2 = m2.cG;
        if (n2 != 81 && n2 != 80) {
            return;
        }
        int n3 = h.ao;
        if (n3 < 0) {
            n3 = 0;
        }
        if (++n3 >= 20000) {
            h.ao = (short)20000;
            PlantInvasionQuest.sync(h);
            PlantInvasionQuest.setStep(h, 5);
        } else {
            h.ao = (short)n3;
            PlantInvasionQuest.sync(h);
        }
    }

    public static void onBossDead(int n2) {
        H h = PlantInvasionQuest.player();
        if (h == null || h.yk != 30) {
            return;
        }
        short s = h.an;
        if (s == 5 && n2 == -30201) {
            PlantInvasionQuest.setStep(h, 6);
            return;
        }
        if (s == 6 && n2 == -30202) {
            PlantInvasionQuest.setStep(h, 7);
            return;
        }
        if (s == 7 && (n2 == -30201 || n2 == -30202)) {
            int n3 = h.ao;
            if (n3 < 0) {
                n3 = 0;
            }
            if (++n3 >= 100) {
                h.ao = (short)100;
                PlantInvasionQuest.sync(h);
                PlantInvasionQuest.setStep(h, 8);
            } else {
                h.ao = (short)n3;
                PlantInvasionQuest.sync(h);
            }
        }
    }

    private static void finish(H h) {
        if (h == null) {
            return;
        }
        h.bT += 10000000L;
        h.bU += 10000000L;
        h.yk = 31;
        h.an = 0;
        h.ao = 0;
        PlantInvasionQuest.sync(h);
        try {
            e_0.B("Ho\u00e0n th\u00e0nh Ch\u1ea1m tr\u00e1n ng\u01b0\u1eddi ngo\u00e0i h\u00e0nh tinh. Nh\u1eadn 10.000.000 s\u1ee9c m\u1ea1nh v\u00e0 10.000.000 ti\u1ec1m n\u0103ng.");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void onShopPurchase(int n2, int n3) {
        H h;
        if (n2 == 37 && n3 == 1016 && (h = PlantInvasionQuest.player()) != null && h.yk == 30 && h.an == 3) {
            h.ao = 1;
            PlantInvasionQuest.sync(h);
            e_0.B("\u0110\u00e3 mua Thu\u1ed1c m\u1ee1. H\u00e3y m\u1edf h\u00e0nh trang v\u00e0 s\u1eed d\u1ee5ng thu\u1ed1c \u0111\u1ec3 ti\u1ebfp t\u1ee5c nhi\u1ec7m v\u1ee5.");
        }
    }

    public static void onOintmentUsed() {
        H h = PlantInvasionQuest.player();
        if (h != null && h.yk == 30 && h.an == 3) {
            PlantInvasionQuest.setStep(h, 4);
            e_0.B("\u0110\u00e3 d\u00f9ng Thu\u1ed1c m\u1ee1 tr\u1ecb th\u01b0\u01a1ng. H\u00e3y t\u1edbi R\u1eebng nguy\u00ean th\u1ee7y.");
        }
    }
}

