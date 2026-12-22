/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.W;
import a.a.H;
import a.a.p_0;
import a.a.r_0;
import a.aK;
import a.bH;
import a.c_0;
import patch.EarthSkillFactory;
import patch.GodWheelSky;
import patch.Skill9TempFactory;

public final class Skill9Native {
    private static aK oldSkill;
    private static aK activeSkill;
    private static H oldHolder;
    private static long oldKi;
    private static int oldAb;
    private static int oldYg;
    private static long oldAz;
    private static boolean oldEF;
    private static int oldDir;
    private static boolean active;

    private Skill9Native() {
    }

    public static void start() {
        aK aK2;
        W w;
        W[] wArray;
        bH bH2;
        Skill9Native.finish();
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null && (bH2 = c_02.var_a_bH_a) != null && (wArray = bH2.a) != null && wArray.length >= 9 && (w = wArray[8]) != null && ((aK2 = c_02.a(w)) != null || (aK2 = Skill9TempFactory.make(w)) != null)) {
            if ((aK2 = EarthSkillFactory.make(aK2)) == null) {
                return;
            }
            w = aK2.a;
            oldSkill = c_02.var_a_aK_a;
            activeSkill = aK2;
            oldKi = c_02.var_long_b;
            oldAb = c_02.var_int_ab;
            oldDir = c_02.var_int_x;
            oldAz = aK2.az;
            oldEF = aK2.eF;
            r_0 r_02 = r_0.a();
            oldHolder = r_02 != null ? r_02.var_a_a_H_b : null;
            if (oldHolder != null) {
                oldYg = Skill9Native.oldHolder.yg;
            }
            active = true;
            aK2.az = 0L;
            aK2.eF = false;
            c_02.var_a_aK_a = aK2;
            c_02.var_int_x = -1;
            byte by2 = w.K;
            w.K = (byte)24;
            GodWheelSky.start();
            boolean bl2 = p_0.godWheelSkill9(aK2, 0, 408);
            w.K = by2;
            c_02.var_long_b = oldKi;
            c_02.var_int_ab = oldAb;
            if (oldHolder != null) {
                Skill9Native.oldHolder.yg = oldYg;
            }
            if (!bl2) {
                c_0.P();
                c_02.var_long_b = oldKi;
                c_02.var_int_ab = oldAb;
            }
        }
    }

    public static void finish() {
        GodWheelSky.finish();
        p_0.godWheelCancelSkill9();
        if (active) {
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 != null) {
                c_02.var_long_b = oldKi;
                c_02.var_int_ab = oldAb;
                c_02.var_a_aK_a = oldSkill;
                c_02.var_int_x = oldDir;
            }
            if (oldHolder != null) {
                Skill9Native.oldHolder.yg = oldYg;
            }
            if (activeSkill != null) {
                Skill9Native.activeSkill.az = oldAz;
                Skill9Native.activeSkill.eF = oldEF;
            }
            active = false;
            oldSkill = null;
            activeSkill = null;
            oldHolder = null;
        }
    }
}

