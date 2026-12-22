/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.h_0;
import a.a.k_0;
import a.a.l;
import a.a.v_0;
import a.a.w_0;
import a.c_0;
import patch.EnergyBottleStack;

public final class NewDisciple {
    private static final int ENERGY_BOTTLE = 1795;
    private static final int KILIS_OPTION = 250;
    private static final int REQUIRED_KILIS = 3000;
    private static final long REQUIRED_MABU_POWER = 80000000000L;
    private static final long START_POWER = 40000000000L;
    private static final long SKILL5_POWER = 60000000000L;

    private NewDisciple() {
    }

    public static boolean isNew(H h) {
        if (h == null) {
            return false;
        }
        byte by2 = h.aZ;
        return by2 >= 2 && by2 <= 4;
    }

    public static boolean validateType(H h) {
        if (h == null) {
            return false;
        }
        byte by2 = h.aZ;
        if (by2 < 0 || by2 > 4) {
            return false;
        }
        if (by2 == 2) {
            h.hQ = "Ubu";
            h.ba = 0;
        } else if (by2 == 3) {
            h.hQ = "Kid Jiren";
            h.ba = 1;
        } else if (by2 == 4) {
            h.hQ = "Kid Beer";
            h.ba = (byte)2;
        }
        NewDisciple.adjustEquipmentArray(h);
        return true;
    }

    public static void adjustEquipmentArray(H h) {
    }

    public static int slotForType(int n2) {
        if (n2 >= 0 && n2 <= 5) {
            return n2;
        }
        if (n2 == 32) {
            return 6;
        }
        if (n2 == 11) {
            return 7;
        }
        if (n2 == 23 || n2 == 24) {
            return 8;
        }
        if (n2 == 27) {
            return 9;
        }
        return -1;
    }

    private static int kilis(w_0 w_02) {
        if (w_02 == null) {
            return 0;
        }
        w_02.fU();
        if (w_02.cE == null || w_02.cF == null) {
            return 0;
        }
        int n2 = w_02.xk;
        if (n2 > w_02.cE.length) {
            n2 = w_02.cE.length;
        }
        if (n2 > w_02.cF.length) {
            n2 = w_02.cF.length;
        }
        for (int i = 0; i < n2; ++i) {
            if (w_02.cE[i] != 250) continue;
            return w_02.cF[i];
        }
        return 0;
    }

    public static boolean use(H h, w_0 w_02) {
        if (w_02 == null || w_02.av() || w_02.cG != 1795) {
            return false;
        }
        if (h == null || !h.gN || h.aZ != 1) {
            e_0.B("C\u1ea7n c\u00f3 \u0111\u1ec7 t\u1eed Mab\u01b0 \u0111\u1ec3 s\u1eed d\u1ee5ng B\u00ecnh h\u00fat n\u0103ng l\u01b0\u1ee3ng.");
            return true;
        }
        if (h.cj < 80000000000L) {
            e_0.B("\u0110\u1ec7 t\u1eed Mab\u01b0 c\u1ea7n \u0111\u1ea1t \u00edt nh\u1ea5t 80 t\u1ef7 s\u1ee9c m\u1ea1nh.");
            return true;
        }
        if (NewDisciple.kilis(w_02) < 3000) {
            e_0.B("B\u00ecnh h\u00fat n\u0103ng l\u01b0\u1ee3ng c\u1ea7n \u0111\u1ee7 3000 Kilis.");
            return true;
        }
        int n2 = 2 + h_0.w(3);
        int n3 = n2 - 2;
        l.zzNewDiscipleCreate(h, n2, n3);
        NewDisciple.configure(h, n2, n3);
        EnergyBottleStack.consumeOne(w_02);
        v_0.m(h);
        k_0.i(h);
        l.zzNewDiscipleRefresh(h);
        e_0.B(new StringBuilder().append("\u0110\u1ec7 t\u1eed c\u1ee7a b\u1ea1n \u0111\u00e3 ti\u1ebfn h\u00f3a th\u00e0nh ").append(h.hQ).append("!").toString());
        return true;
    }

    public static void configure(H h, int n2, int n3) {
        h.gN = true;
        h.aZ = (byte)n2;
        h.ba = (byte)n3;
        h.bb = 0;
        h.hQ = n2 == 2 ? "Ubu" : (n2 == 3 ? "Kid Jiren" : "Kid Beer");
        h.cj = 40000000000L;
        h.ck = 0L;
        h.yq = 400000;
        h.yr = 400000;
        h.ys = 20000;
        h.yt = 1000;
        h.yu = 8;
        h.yv = h.yq;
        h.yw = h.yr;
        h.yx = 1000;
        h.yy = 1000;
        for (int i = 0; i < h.cV.length; ++i) {
            h.cV[i] = -1;
            h.cW[i] = 0;
        }
        h.cV[0] = n3 == 0 ? 0 : (n3 == 1 ? 14 : 28);
        h.cW[0] = 1;
        if (h.cV.length > 1) {
            h.cV[1] = NewDisciple.randomSkill2();
            h.cW[1] = 1;
        }
        if (h.cV.length > 2) {
            h.cV[2] = NewDisciple.randomSkill3();
            h.cW[2] = 1;
        }
        if (h.cV.length > 3) {
            h.cV[3] = NewDisciple.randomSkill4();
            h.cW[3] = 1;
        }
        NewDisciple.adjustEquipmentArray(h);
    }

    private static int randomSkill2() {
        int n2 = h_0.w(100);
        return n2 < 33 ? 7 : (n2 < 66 ? 21 : 35);
    }

    private static int randomSkill3() {
        int n2 = h_0.w(100);
        return n2 < 30 ? 42 : (n2 < 70 ? 56 : 63);
    }

    private static int randomSkill4() {
        int n2 = h_0.w(100);
        return n2 < 10 ? 91 : (n2 < 80 ? 84 : 121);
    }

    public static boolean unlockSkill5(H h) {
        if (!NewDisciple.isNew(h) || h.cj < 60000000000L || h.cV == null || h.cW == null || h.cV.length <= 4 || h.cW.length <= 4 || h.cV[4] >= 0) {
            return false;
        }
        int n2 = h_0.w(3);
        h.cV[4] = n2 == 0 ? 156 : (n2 == 1 ? 166 : 176);
        h.cW[4] = 1;
        k_0.i(h);
        e_0.B("\u0110\u1ec7 t\u1eed \u0111\u00e3 m\u1edf kh\u00f3a k\u1ef9 n\u0103ng th\u1ee9 5.");
        return true;
    }

    public static boolean applyBaseAppearance(H h, c_0 c_02) {
        if (h == null || c_02 == null) {
            return false;
        }
        if (h.aZ == 2) {
            c_02.aB = 946;
            c_02.aD = 947;
            c_02.aC = 948;
            return true;
        }
        if (h.aZ == 3) {
            c_02.aB = 876;
            c_02.aD = 877;
            c_02.aC = 878;
            return true;
        }
        if (h.aZ == 4) {
            c_02.aB = 1422;
            c_02.aD = 1423;
            c_02.aC = 1424;
            return true;
        }
        return false;
    }

    public static short avatarForUi(H h) {
        if (h == null) {
            return 303;
        }
        if (h.aZ == 2) {
            return 8617;
        }
        if (h.aZ == 1) {
            return 297;
        }
        if (h.ba == 0) {
            return 304;
        }
        if (h.ba == 1) {
            return 305;
        }
        return 303;
    }

    public static String lockedSkillText(H h, int n2) {
        if (n2 == 1) {
            return "C\u1ea7n \u0111\u1ea1t s\u1ee9c m\u1ea1nh 150tr \u0111\u1ec3 m\u1edf";
        }
        if (n2 == 2) {
            return "C\u1ea7n \u0111\u1ea1t s\u1ee9c m\u1ea1nh 1t\u1ef75 \u0111\u1ec3 m\u1edf";
        }
        if (n2 == 3) {
            return "C\u1ea7n \u0111\u1ea1t s\u1ee9c m\u1ea1nh 20t\u1ef7 \u0111\u1ec3 m\u1edf";
        }
        if (n2 == 4 && NewDisciple.isNew(h)) {
            return "C\u1ea7n \u0111\u1ea1t s\u1ee9c m\u1ea1nh 60t\u1ef7 \u0111\u1ec3 m\u1edf";
        }
        return "Kh\u00f4ng th\u1ec3 m\u1edf k\u1ef9 n\u0103ng n\u00e0y";
    }
}

