/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.d_0;
import a.a.h_0;
import a.a.r_0;
import a.aK;
import a.bK;
import a.bW;
import a.ba;
import a.c_0;
import a.m;
import java.lang.reflect.Method;
import patch.AtomicSetBonus;
import patch.BeanPack;
import patch.BrolyCollection397;
import patch.CollectionCardBonus;
import patch.DBFix;
import patch.DestroyGearOptionFix;
import patch.GTLFix;
import patch.GreenDragonBonus;
import patch.LuckLoot;
import patch.MasterCostumeBonus;
import patch.MidAutumnItemOptionX;
import patch.PrivateZone;
import patch.RoseScytheBonus;
import patch.SetBonusBridge;
import patch.TenshinAvatar;
import patch.ToriStackFix;
import patch.VegetaDiscipleSet;
import patch.VegetaEgoCollectionBonus;

/*
 * Renamed from a.a.w
 */
public final class w_0 {
    public static final int xg = 16;
    public int cG = -1;
    public int xh = 0;
    public int xi = -1;
    public int xj = 0;
    public int xk = 0;
    public final int[] cE = new int[32];
    public final int[] cF = new int[32];

    public w_0() {
        int n2 = 0;
        while (n2 < 32) {
            this.cE[n2] = -1;
            ++n2;
        }
    }

    public static w_0 a() {
        return new w_0();
    }

    public static w_0 b(int n2, int n3, int n4, int n5) {
        w_0 w_02 = new w_0();
        w_02.cG = n2;
        w_02.xh = n3;
        w_02.xi = n4;
        w_02.xj = n5;
        if (n4 >= 0) {
            w_02.v(n4, n5);
        }
        if (n2 == 921) {
            w_02.v(77, 20);
            w_02.v(103, 20);
            w_02.v(147, 20);
        } else if (n2 == 1819) {
            w_02.v(77, 50);
            w_02.v(103, 50);
            w_02.v(147, 50);
        }
        if (n2 == 1693) {
            w_02.v(77, 25);
            w_02.v(103, 25);
            w_02.v(147, 35);
            w_02.v(14, 25);
            w_02.v(106, 0);
        }
        w_0 w_03 = w_02;
        SetBonusBridge.ensureItemOptions(w_03);
        MidAutumnItemOptionX.mid$options(w_03);
        return w_03;
    }

    public boolean av() {
        return this.cG < 0 || this.xh <= 0;
    }

    public void clear() {
        this.cG = -1;
        this.xh = 0;
        this.xi = -1;
        this.xj = 0;
        this.xk = 0;
        int n2 = 0;
        while (n2 < 32) {
            this.cE[n2] = -1;
            this.cF[n2] = 0;
            ++n2;
        }
    }

    public void v(int n2, int n3) {
        if (ToriStackFix.noOptions(this.cG)) {
            return;
        }
        this.zzOriginalV(n2, n3);
    }

    public void fU() {
        if (ToriStackFix.noOptions(this.cG)) {
            this.xi = -1;
            this.xj = 0;
            this.xk = 0;
            ToriStackFix.clearOptionArrays(this.cG, this.cE, this.cF);
            MidAutumnItemOptionX.mid$options(this);
            DestroyGearOptionFix.sanitize(this);
            return;
        }
        SetBonusBridge.refreshOptions(this);
        MidAutumnItemOptionX.mid$options(this);
        DestroyGearOptionFix.sanitize(this);
    }

    public int L(int n2) {
        this.fU();
        int n3 = 0;
        int n4 = 0;
        while (n4 < this.xk) {
            if (this.cE[n4] == n2) {
                n3 += this.cF[n4];
            }
            ++n4;
        }
        return n3;
    }

    public boolean aw() {
        if (ToriStackFix.forceStack(this.cG)) {
            return true;
        }
        if (!this.av() && this.cG == 1016) {
            return true;
        }
        if (this.av()) {
            return false;
        }
        bK bK2 = bW.a((short)this.cG);
        return bK2 != null && bK2.fY;
    }

    public w_0 b() {
        w_0 w_02 = new w_0();
        w_02.cG = this.cG;
        w_02.xh = this.xh;
        this.fU();
        int n2 = 0;
        while (n2 < this.xk) {
            w_02.v(this.cE[n2], this.cF[n2]);
            ++n2;
        }
        return w_02;
    }

    private void fV() {
        int n2 = -1;
        block0: for (int i = 0; i < this.xk; ++i) {
            int n3 = this.cE[i];
            if (n3 < 127 || n3 > 135) {
                continue;
            }
            n2 = n3;
            int n4 = n2 <= 132 ? n2 + 12 : n2 + 3;
            for (i = 0; i < this.xk; ++i) {
                if (this.cE[i] == n4) break block0;
            }
            this.v(n4, 0);
            break;
        }
    }

    private void skhBase() {
        block0: for (int i = 0; i < this.xk; ++i) {
            int n2;
            int n3;
            block10: {
                block9: {
                    block8: {
                        block7: {
                            block6: {
                                block5: {
                                    block4: {
                                        int n4 = this.cE[i];
                                        if (n4 < 127 || n4 > 135) {
                                            continue;
                                        }
                                        bK bK2 = bW.a((short)this.cG);
                                        if (bK2 == null) break;
                                        byte by2 = bK2.aK;
                                        if (by2 == 0) break block4;
                                        if (by2 == 1) break block5;
                                        if (by2 == 2) break block6;
                                        if (by2 == 3) break block7;
                                        if (by2 == 4) break block8;
                                        if (by2 != 6) {
                                            break;
                                        }
                                        break block9;
                                    }
                                    n3 = 47;
                                    n2 = 2;
                                    break block10;
                                }
                                n3 = 6;
                                n2 = 30;
                                break block10;
                            }
                            n3 = 0;
                            n2 = 6;
                            break block10;
                        }
                        n3 = 7;
                        n2 = 20;
                        break block10;
                    }
                    n3 = 14;
                    n2 = 1;
                    break block10;
                }
                n3 = 2;
                n2 = 1;
            }
            for (i = 0; i < this.xk; ++i) {
                if (this.cE[i] == n3) break block0;
            }
            this.v(n3, n2);
            break;
        }
    }

    private static int effectOptionForSet(int n2) {
        if (n2 == 259) {
            return 260;
        }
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
            case 233: {
                return 234;
            }
            case 237: {
                return 238;
            }
            case 241: {
                return 242;
            }
            case 245: {
                return 246;
            }
            case 255: {
                return 256;
            }
        }
        return -1;
    }

    private static boolean itemHasSetOption(w_0 w_02, int n2, int n3) {
        if (w_02 == null || w_02.av()) {
            return false;
        }
        int n4 = w_02.xk;
        if (n4 < 0) {
            n4 = 0;
        }
        if (w_02.cE == null) {
            return false;
        }
        if (n4 > w_02.cE.length) {
            n4 = w_02.cE.length;
        }
        for (int i = 0; i < n4; ++i) {
            int n5 = w_02.cE[i];
            if (n5 != n2 && n5 != n3) continue;
            return true;
        }
        return false;
    }

    private static boolean hasOption(w_0 w_02, int n2) {
        if (w_02 == null || w_02.av()) {
            return false;
        }
        if (w_02.cE == null) {
            return false;
        }
        int n3 = w_02.xk;
        if (n3 < 0) {
            n3 = 0;
        }
        if (n3 > w_02.cE.length) {
            n3 = w_02.cE.length;
        }
        for (int i = 0; i < n3; ++i) {
            if (w_02.cE[i] != n2) continue;
            return true;
        }
        return false;
    }

    public static boolean hasFullSet(H h, int n2) {
        if (h == null || h.d == null || h.d.length < 5) {
            return false;
        }
        int n3 = w_0.effectOptionForSet(n2);
        if (n3 < 0) {
            return false;
        }
        for (int i = 0; i < 5; ++i) {
            if (w_0.itemHasSetOption(h.d[i], n2, n3)) continue;
            return false;
        }
        return true;
    }

    public static boolean hasFullSetDisciple(H h, int n2) {
        if (h == null || h.b == null || h.b.length < 5) {
            return false;
        }
        int n3 = w_0.effectOptionForSet(n2);
        if (n3 < 0) {
            return false;
        }
        for (int i = 0; i < 5; ++i) {
            if (w_0.itemHasSetOption(h.b[i], n2, n3)) continue;
            return false;
        }
        return true;
    }

    private static long mulDivSat(long l2, long l3, long l4) {
        if (l2 <= 0L || l3 <= 0L || l4 <= 0L) {
            return l2;
        }
        if (l2 > Long.MAX_VALUE / l3) {
            return Long.MAX_VALUE;
        }
        return l2 * l3 / l4;
    }

    private static long addPercent(long l2, int n2) {
        if (l2 <= 0L || n2 <= 0) {
            return l2;
        }
        long l3 = l2 / 100L * (long)n2 + l2 % 100L * (long)n2 / 100L;
        if (Long.MAX_VALUE - l2 < l3) {
            return Long.MAX_VALUE;
        }
        return l2 + l3;
    }

    private static boolean isMasenko(aK aK2) {
        return aK2 != null && aK2.a != null && aK2.a.K == 3;
    }

    public static long applyOutgoingDamage(H h, long l2, aK aK2) {
        long l3 = l2;
        if (h != null && aK2 != null && aK2.a != null && l3 > 0L) {
            byte by2 = aK2.a.K;
            boolean bl2 = false;
            if (by2 == 10) {
                bl2 = w_0.hasFullSet(h, 128);
            } else if (by2 == 1) {
                bl2 = w_0.hasFullSet(h, 129);
            } else if (by2 == 11) {
                bl2 = w_0.hasFullSet(h, 130);
            } else if (by2 == 17) {
                bl2 = w_0.hasFullSet(h, 131);
            } else if (by2 == 4) {
                bl2 = w_0.hasFullSet(h, 133);
            }
            if (bl2) {
                l3 = by2 == 10 ? w_0.mulDivSat(l3, 2L, 1L) : (by2 == 17 ? w_0.mulDivSat(l3, 3L, 2L) : w_0.mulDivSat(l3, 2L, 1L));
            }
            if (w_0.isMasenko(aK2) && w_0.countEquippedNail(h) >= 5) {
                l3 = w_0.addPercent(l3, 100);
            }
        }
        if (w_0.isKaiokenKaio(aK2) && w_0.countKaio(h, false) >= 5) {
            l3 = w_0.mulDivSat(l3, 7L, 4L);
        }
        long l4 = l3;
        long l5 = GreenDragonBonus.applyAtomicDamage(h, l4, aK2);
        return BrolyCollection397.rageDamage(VegetaEgoCollectionBonus.applyBeastKameDamage(l5, aK2), h, aK2);
    }

    public static int applyTdhsDuration(H h, int n2) {
        if (n2 > 0 && w_0.hasFullSet(h, 127)) {
            if (n2 > 0x3FFFFFFF) {
                return Integer.MAX_VALUE;
            }
            return n2 * 2;
        }
        return n2;
    }

    public static int applyEggDiscipleDamage(H h, int n2) {
        if (n2 > 0 && w_0.hasFullSet(h, 132)) {
            if (n2 > 0x3FFFFFFF) {
                return Integer.MAX_VALUE;
            }
            return n2 * 2;
        }
        return n2;
    }

    public static void keepEggDiscipleImmortal(H h, m m2) {
        if (h == null || m2 == null || !w_0.hasFullSet(h, 132) || !m2.aJ) {
            return;
        }
        long l2 = m2.var_long_C;
        if (l2 < 1L) {
            l2 = 1L;
        }
        m2.var_long_B = l2;
    }

    public static void applyNappaHp(H h) {
        long l2;
        if (h != null && (l2 = (long)h.xH) >= 1L) {
            if (w_0.hasFullSet(h, 135)) {
                l2 = w_0.mulDivSat(l2, 2L, 1L);
            }
            if (w_0.countCadicM(h, false) >= 2) {
                l2 = w_0.mulDivSat(l2, 6L, 5L);
            }
            if (l2 > Integer.MAX_VALUE) {
                l2 = Integer.MAX_VALUE;
            }
            h.xH = (int)l2;
        }
    }

    public static long applyDiscipleOutgoingDamage(H h, long l2, aK aK2) {
        long l3 = l2;
        if (h != null && aK2 != null && aK2.a != null && l3 > 0L) {
            byte by2 = aK2.a.K;
            int n2 = 0;
            int n3 = 1;
            int n4 = 1;
            if (by2 == 10) {
                n2 = 128;
                n3 = 2;
                n4 = 1;
            } else if (by2 == 1) {
                n2 = 129;
                n3 = 2;
            } else if (by2 == 11) {
                n2 = 130;
                n3 = 2;
            } else if (by2 == 17) {
                n2 = 131;
                n3 = 3;
                n4 = 2;
            } else if (by2 == 4) {
                n2 = 133;
                n3 = 2;
            }
            if (n2 != 0 && w_0.hasFullSetDisciple(h, n2)) {
                l3 = w_0.mulDivSat(l3, n3, n4);
            }
            if (w_0.isMasenko(aK2) && w_0.countEquippedDiscipleNail(h) >= 5) {
                l3 = w_0.addPercent(l3, 100);
            }
        }
        if (w_0.isKaiokenKaio(aK2) && w_0.countKaio(h, true) >= 5) {
            l3 = w_0.mulDivSat(l3, 7L, 4L);
        }
        long l4 = l3 = w_0.applyCadicDiscipleExplosionDamage(h, l3, aK2);
        return VegetaDiscipleSet.applyAtomicDamage(h, l4, aK2);
    }

    public static int applyDiscipleHp(H h, int n2) {
        if (n2 > 0) {
            long l2 = n2;
            if (w_0.hasFullSetDisciple(h, 135)) {
                l2 = w_0.mulDivSat(l2, 2L, 1L);
            }
            if (w_0.countCadicM(h, true) >= 2) {
                l2 = w_0.mulDivSat(l2, 6L, 5L);
            }
            if (l2 > Integer.MAX_VALUE) {
                l2 = Integer.MAX_VALUE;
            }
            return (int)l2;
        }
        return n2;
    }

    public static int applyDiscipleTdhsDuration(H h, int n2) {
        if (n2 > 0 && w_0.hasFullSetDisciple(h, 127)) {
            if (n2 > 0x3FFFFFFF) {
                return Integer.MAX_VALUE;
            }
            return n2 * 2;
        }
        return n2;
    }

    public static long applyDiscipleMonkeyEnd(H h, long l2, long l3) {
        if (l3 <= l2 || !w_0.hasFullSetDisciple(h, 134)) {
            return l3;
        }
        long l4 = l3 - l2;
        if (l4 > (Long.MAX_VALUE - l2) / 5L) {
            return Long.MAX_VALUE;
        }
        return l2 + l4 * 5L;
    }

    public static int applyDiscipleEggSpawn(H h, int n2, m m2) {
        if (w_0.hasFullSetDisciple(h, 132)) {
            if (m2 != null && m2.aJ) {
                long l2 = m2.var_long_B = m2.var_long_C > 0L ? m2.var_long_C : 1L;
            }
            if (n2 <= 0) {
                return n2;
            }
            if (n2 > 0x3FFFFFFF) {
                return Integer.MAX_VALUE;
            }
            return n2 * 2;
        }
        return n2;
    }

    public static void keepDiscipleEggImmortal(H h, m m2) {
        if (h == null || m2 == null || !m2.aJ || !w_0.hasFullSetDisciple(h, 132)) {
            return;
        }
        m2.var_long_B = m2.var_long_C > 0L ? m2.var_long_C : 1L;
    }

    public static int primaryEffectForSet(int n2) {
        return w_0.effectOptionForSet(n2);
    }

    private static void ensure(w_0 w_02, int n2, int n3) {
        if (w_02 != null && !w_0.hasOption(w_02, n2)) {
            w_02.v(n2, n3);
        }
    }

    private static void ensureBase(w_0 w_02) {
        if (w_02 == null) {
            return;
        }
        bK bK2 = bW.a((short)w_02.cG);
        if (bK2 == null) {
            return;
        }
        switch (bK2.aK) {
            case 0: {
                w_0.ensure(w_02, 47, 2);
                break;
            }
            case 1: {
                w_0.ensure(w_02, 6, 30);
                break;
            }
            case 2: {
                w_0.ensure(w_02, 0, 6);
                break;
            }
            case 3: {
                w_0.ensure(w_02, 7, 20);
                break;
            }
            case 4: {
                w_0.ensure(w_02, 14, 1);
                break;
            }
            case 5: {
                break;
            }
            case 6: {
                w_0.ensure(w_02, 2, 1);
                break;
            }
        }
    }

    public static void ensureNailOptions(w_0 w_02) {
        if (w_02 == null) {
            if (w_0.hasOption(w_02, 259)) {
                w_0.ensure(w_02, 260, 0);
                w_0.ensure(w_02, 261, 0);
                w_0.ensure(w_02, 262, 0);
                w_0.ensureBase(w_02);
            }
            return;
        }
        if (w_0.hasOption(w_02, 237)) {
            w_0.ensure(w_02, 238, 0);
            w_0.ensure(w_02, 239, 0);
            w_0.ensure(w_02, 240, 0);
            w_0.ensureBase(w_02);
        }
        if (w_0.hasOption(w_02, 233)) {
            w_0.ensure(w_02, 234, 0);
            w_0.ensureBase(w_02);
        }
        if (w_0.hasOption(w_02, 245)) {
            w_0.ensure(w_02, 246, 0);
            w_0.ensure(w_02, 247, 0);
            w_0.ensure(w_02, 248, 0);
            w_0.ensureBase(w_02);
        }
        if (w_0.hasOption(w_02, 241)) {
            w_0.ensure(w_02, 242, 0);
            w_0.ensure(w_02, 243, 0);
            w_0.ensure(w_02, 244, 0);
            w_0.ensureBase(w_02);
        }
        if (w_0.hasOption(w_02, 255)) {
            w_0.ensure(w_02, 256, 0);
            w_0.ensure(w_02, 257, 0);
            w_0.ensure(w_02, 258, 0);
            w_0.ensureBase(w_02);
        }
        if (w_0.hasOption(w_02, 259)) {
            w_0.ensure(w_02, 260, 0);
            w_0.ensure(w_02, 261, 0);
            w_0.ensure(w_02, 262, 0);
            w_0.ensureBase(w_02);
        }
    }

    public static void ensureActivationOptions(Object object) {
        if (object instanceof w_0) {
            SetBonusBridge.ensureActivationOptions((w_0)object);
        }
    }

    private static void addBaseDrop(int n2, int n3) {
        bK bK2 = bW.a((short)n3);
        if (bK2 == null) {
            return;
        }
        switch (bK2.aK) {
            case 0: {
                h_0.skhAdd(n2, 47, 2);
                break;
            }
            case 1: {
                h_0.skhAdd(n2, 6, 30);
                break;
            }
            case 2: {
                h_0.skhAdd(n2, 0, 6);
                break;
            }
            case 3: {
                h_0.skhAdd(n2, 7, 20);
                break;
            }
            case 4: {
                h_0.skhAdd(n2, 14, 1);
                break;
            }
            case 5: {
                break;
            }
            case 6: {
                h_0.skhAdd(n2, 2, 1);
                break;
            }
        }
    }

    public static void addExtraDropOptions(int n2, int n3, int n4) {
        if (n3 == 237) {
            h_0.skhAdd(n2, 239, 0);
            h_0.skhAdd(n2, 240, 0);
            w_0.addBaseDrop(n2, n4);
        } else if (n3 == 233) {
            w_0.addBaseDrop(n2, n4);
        }
        if (n3 == 245) {
            h_0.skhAdd(n2, 247, 0);
            h_0.skhAdd(n2, 248, 0);
            w_0.addBaseDrop(n2, n4);
        }
        if (n3 == 241) {
            h_0.skhAdd(n2, 243, 0);
            h_0.skhAdd(n2, 244, 0);
            w_0.addBaseDrop(n2, n4);
        }
        if (n3 == 255) {
            h_0.skhAdd(n2, 257, 0);
            h_0.skhAdd(n2, 258, 0);
            w_0.addBaseDrop(n2, n4);
        }
        if (n3 == 259) {
            h_0.skhAdd(n2, 261, 0);
            h_0.skhAdd(n2, 262, 0);
            w_0.addBaseDrop(n2, n4);
        }
    }

    public static int countEquipped() {
        try {
            H h;
            r_0 r_02 = r_0.a();
            H h2 = h = r_02 == null ? null : r_02.var_a_a_H_b;
            if (h == null || h.d == null) {
                return 0;
            }
            int n2 = h.d.length < 5 ? h.d.length : 5;
            int n3 = 0;
            for (int i = 0; i < n2; ++i) {
                if (!w_0.hasOption(h.d[i], 233)) continue;
                ++n3;
            }
            return n3;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static boolean active() {
        return w_0.countEquipped() >= 5;
    }

    public static boolean rollDrop(int n2, int n3) {
        return w_0.rollDropStacked(n2, n3, n3);
    }

    public static boolean rollDropOne(int n2) {
        return w_0.rollDropStacked(n2, 1, 1);
    }

    public static int rollDropMask(int n2, int n3) {
        return w_0.rollDrop(n2, n3) ? -1 : 0;
    }

    public static boolean rollActivation(int n2, int n3) {
        if (PrivateZone.allowActivationPowerBypass()) {
            return w_0.rollDropStacked(n2, 10, n3);
        }
        if (r_0.a().var_a_a_H_b.bT >= 15000000L) {
            return false;
        }
        return w_0.rollDropStacked(n2, 10, n3);
    }

    public static boolean rollDropStacked(int n2, int n3, int n4) {
        return LuckLoot.rollStacked(n2, n3, n4, w_0.active());
    }

    public static int treasureRoll90(int n2) {
        if (n2 <= 0) {
            return 0;
        }
        if (w_0.active() && n2 == 100) {
            return h_0.w(90);
        }
        return h_0.w(n2);
    }

    public static int bdkbScaledChance(int n2, int n3) {
        if (n2 <= 0) {
            return 0;
        }
        if (n3 < 1) {
            n3 = 1;
        }
        long l2 = (long)n2 + (long)n2 * (long)(n3 - 1) / 109L;
        if (w_0.active()) {
            l2 += l2 * 150L / 100L;
        }
        if (l2 > 10000L) {
            l2 = 10000L;
        }
        if (l2 < 0L) {
            l2 = 0L;
        }
        return (int)l2;
    }

    private static int addGoldBonus(int n2, int n3, int n4) {
        if (n2 < 188 || n2 > 190 || n3 <= 0 || n4 <= 0 || !w_0.active()) {
            return n4;
        }
        long l2 = (long)n4 + (long)n3 * 30L / 100L;
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public static int scaleGoldQty(m m2, int n2, int n3) {
        int n4 = GTLFix.scaleGoldQty(m2, n2, n3);
        return w_0.addGoldBonus(n2, n3, n4);
    }

    public static int drop5WithGold(m m2, int n2, int n3, int n4, int n5) {
        return h_0.a(m2, n2, n3, n4, n5);
    }

    public static int countEquippedNail(H h) {
        if (h == null || h.d == null) {
            return 0;
        }
        int n2 = h.d.length > 5 ? 5 : h.d.length;
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            if (!w_0.hasOption(h.d[i], 237)) continue;
            ++n3;
        }
        return n3;
    }

    public static long applyCriticalBonus(H h, long l2) {
        long l3 = GTLFix.applyCriticalBonus(h, l2);
        int n2 = 0;
        if (l2 > 0L) {
            if (w_0.countEquippedNail(h) >= 2) {
                n2 += 50;
            }
            if (w_0.countChampa(h, false) >= 5) {
                n2 += 50;
            }
            if (n2 != 0) {
                long l4 = w_0.addPercent(l2, n2) - l2;
                if (Long.MAX_VALUE - l3 < l4) {
                    l2 = Long.MAX_VALUE;
                    return VegetaEgoCollectionBonus.applyBeastCriticalDamage(RoseScytheBonus.applyCritDamage(h, l2));
                }
                l3 += l4;
            }
        }
        l2 = l3;
        return VegetaEgoCollectionBonus.applyBeastCriticalDamage(RoseScytheBonus.applyCritDamage(h, l2));
    }

    public static int combineCooldownPct(int n2, H h, aK aK2) {
        int n3;
        int n4;
        if (!w_0.isMasenko(aK2)) {
            return n2;
        }
        int n5 = w_0.countEquippedNail(h);
        int n6 = n5 >= 5 ? 65 : (n4 = n5 >= 4 ? 50 : 0);
        if (n4 == 0) {
            return n2;
        }
        int n7 = n2;
        if (n7 < 0) {
            n7 = 0;
        }
        if (n7 > 95) {
            n7 = 95;
        }
        return (n3 = n7 + n4 - n7 * n4 / 100) > 95 ? 95 : n3;
    }

    public static int countEquippedDiscipleNail(H h) {
        if (h == null || h.b == null) {
            return 0;
        }
        int n2 = h.b.length > 5 ? 5 : h.b.length;
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            if (!w_0.hasOption(h.b[i], 237)) continue;
            ++n3;
        }
        return n3;
    }

    public static long applyDiscipleCriticalBonus(H h, long l2, boolean bl2) {
        if (bl2 && l2 > 0L) {
            int n2 = 0;
            if (w_0.countEquippedDiscipleNail(h) >= 2) {
                n2 += 50;
            }
            if (w_0.countChampa(h, true) >= 5) {
                n2 += 50;
            }
            if (n2 != 0) {
                return w_0.addPercent(l2, n2);
            }
        }
        return l2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int applyDiscipleCooldownMillis(int n2, H h, aK aK2) {
        if (n2 <= 0) {
            return n2;
        }
        int n3 = n2;
        if (w_0.isMasenko(aK2)) {
            int n4 = w_0.countEquippedDiscipleNail(h);
            if (n4 >= 5) {
                n3 = (int)((long)n2 * (long)35 / (long)100);
                if (n3 >= 400) return n3;
                return 400;
            }
            if (n4 >= 4) {
                n3 = (int)((long)n2 * (long)50 / (long)100);
                if (n3 >= 500) return n3;
                return 500;
            }
        }
        if (n3 >= 350) return n3;
        return 350;
    }

    private static boolean xBool(String string, H h, int n2) {
        try {
            Method[] methodArray = Class.forName("a.a.x").getDeclaredMethods();
            for (int i = 0; i < methodArray.length; ++i) {
                Class<?>[] classArray;
                Method method = methodArray[i];
                if (!method.getName().equals(string) || method.getReturnType() != Boolean.TYPE || (classArray = method.getParameterTypes()).length != 2 || !classArray[0].getName().equals("a.a.H") || classArray[1] != Integer.TYPE) continue;
                method.setAccessible(true);
                Object object = method.invoke(null, h, n2);
                return object != null && (Boolean)object != false;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    public static void maybeDropLevel1Activation(m m2) {
        w_0.maybeDropMabuEgg(m2);
        int n2 = ba.pU;
        int n3 = PrivateZone.activationRace();
        if (n3 < 0) {
            if (n2 >= 1 && n2 <= 3) {
                n3 = 0;
            } else if (n2 >= 8 && n2 <= 10) {
                n3 = 1;
            } else if (n2 >= 15 && n2 <= 17) {
                n3 = 2;
            } else {
                return;
            }
            if (m2.var_long_C != 200L && m2.var_long_C != 500L && m2.var_long_C != 600L) {
                return;
            }
        }
        int n4 = 10;
        if (w_0.xBool("g", r_0.a().var_a_a_H_b, 1635)) {
            n4 = 12;
        }
        if (!w_0.rollActivation(10000, n4)) {
            return;
        }
        int n5 = h_0.w(5);
        int n6 = n5 == 1 ? 6 + n3 : (n5 == 2 ? 21 + n3 : (n5 == 3 ? 27 + n3 : (n5 == 4 ? 12 : n3)));
        int n7 = w_0.randomSetForRace(n3);
        int n8 = w_0.primaryEffectForSet(n7);
        int n9 = h_0.a(m2, n6, 1, n7, 0);
        h_0.skhAdd(n9, n8, 0);
        w_0.addExtraDropOptions(n9, n7, n6);
        if (w_0.xBool("h", r_0.a().var_a_a_H_b, 219)) {
            h_0.d(n9, false);
        }
    }

    private static void maybeDropMabuEgg(m m2) {
        if (m2 != null && m2.cG == 70 && w_0.rollDrop(100, 5)) {
            int n2 = h_0.a(m2, 568, 1);
            if (w_0.xBool("h", r_0.a().var_a_a_H_b, 219)) {
                h_0.d(n2, false);
            }
        }
    }

    private static int countKaio(H h, boolean bl2) {
        w_0[] w_0Array;
        if (h == null) {
            return 0;
        }
        w_0[] w_0Array2 = w_0Array = bl2 ? h.b : h.d;
        if (w_0Array == null) {
            return 0;
        }
        int n2 = w_0Array.length;
        if (n2 > 5) {
            n2 = 5;
        }
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            if (!w_0.hasOption(w_0Array[i], 245)) continue;
            ++n3;
        }
        return n3;
    }

    private static boolean isKaiokenKaio(aK aK2) {
        return aK2 != null && aK2.a != null && aK2.a.K == 9;
    }

    public static int applyKaioPlayerCritChance(H h, int n2) {
        if (w_0.countKaio(h, false) >= 2) {
            n2 += 50;
        }
        if (n2 < 0) {
            n2 = 0;
            return AtomicSetBonus.applyCritChance(h, n2);
        }
        if (n2 > 100) {
            n2 = 100;
            return AtomicSetBonus.applyCritChance(h, n2);
        }
        return AtomicSetBonus.applyCritChance(h, n2);
    }

    public static int applyKaioDiscipleCritChance(H h, int n2) {
        if (w_0.countKaio(h, true) >= 2) {
            n2 += 50;
        }
        if (n2 < 0) {
            return VegetaDiscipleSet.applyCritChance(h, 0);
        }
        if (n2 > 100) {
            return VegetaDiscipleSet.applyCritChance(h, 100);
        }
        return VegetaDiscipleSet.applyCritChance(h, n2);
    }

    public static long scaleKaioPlayerCost(long l2, H h, aK aK2) {
        block4: {
            int n2;
            block6: {
                int n3;
                block5: {
                    if (l2 <= 0L || !w_0.isKaiokenKaio(aK2)) break block4;
                    n3 = w_0.countKaio(h, false);
                    if (n3 < 5) break block5;
                    n2 = 30;
                    break block6;
                }
                if (n3 < 4) break block4;
                n2 = 70;
            }
            long l3 = w_0.mulDivSat(l2, n2, 100L);
            if (l3 < 1L) {
                return 1L;
            }
            return l3;
        }
        return l2;
    }

    public static int scaleKaioDiscipleCost(int n2, H h, aK aK2) {
        block4: {
            int n3;
            block6: {
                int n4;
                block5: {
                    if (n2 <= 0 || !w_0.isKaiokenKaio(aK2)) break block4;
                    n4 = w_0.countKaio(h, true);
                    if (n4 < 5) break block5;
                    n3 = 30;
                    break block6;
                }
                if (n4 < 4) break block4;
                n3 = 70;
            }
            int n5 = n2 * n3 / 100;
            if (n5 <= 0) {
                return 1;
            }
            return n5;
        }
        return n2;
    }

    private static int countCadicM(H h, boolean bl2) {
        w_0[] w_0Array;
        if (h == null) {
            return 0;
        }
        w_0[] w_0Array2 = w_0Array = bl2 ? h.b : h.d;
        if (w_0Array == null) {
            return 0;
        }
        int n2 = w_0Array.length;
        if (n2 > 5) {
            n2 = 5;
        }
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            if (!w_0.hasOption(w_0Array[i], 241)) continue;
            ++n3;
        }
        return n3;
    }

    private static boolean isCadicExplosion(aK aK2) {
        return aK2 != null && aK2.a != null && aK2.a.K == 14;
    }

    public static int scaleCadicPlayerExplosionRange(int n2) {
        r_0 r_02;
        if (n2 > 0 && (r_02 = r_0.a()) != null && w_0.countCadicM(r_02.var_a_a_H_b, false) >= 2) {
            long l2 = w_0.mulDivSat(n2, 5L, 4L);
            if (l2 > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            return (int)l2;
        }
        return n2;
    }

    public static long scaleCadicPlayerExplosionDamage(long l2) {
        r_0 r_02;
        if (l2 > 0L && (r_02 = r_0.a()) != null) {
            int n2 = w_0.countCadicM(r_02.var_a_a_H_b, false);
            if (n2 >= 5) {
                return w_0.mulDivSat(l2, 2L, 1L);
            }
            if (n2 >= 4) {
                return w_0.mulDivSat(l2, 7L, 5L);
            }
        }
        return l2;
    }

    public static long applyCadicDiscipleExplosionDamage(H h, long l2, aK aK2) {
        if (l2 > 0L && w_0.isCadicExplosion(aK2)) {
            int n2 = w_0.countCadicM(h, true);
            if (n2 >= 5) {
                return w_0.mulDivSat(l2, 2L, 1L);
            }
            if (n2 >= 4) {
                return w_0.mulDivSat(l2, 7L, 5L);
            }
        }
        return l2;
    }

    public static int scaleCadicDiscipleExplosionRange(int n2, aK aK2) {
        r_0 r_02;
        if (n2 > 0 && w_0.isCadicExplosion(aK2) && (r_02 = r_0.a()) != null && w_0.countCadicM(r_02.var_a_a_H_b, true) >= 2) {
            return n2 * 5 / 4;
        }
        return n2;
    }

    private static int countChampa(H h, boolean bl2) {
        w_0[] w_0Array;
        if (h == null) {
            return 0;
        }
        w_0[] w_0Array2 = w_0Array = bl2 ? h.b : h.d;
        if (w_0Array == null) {
            return 0;
        }
        int n2 = w_0Array.length;
        if (n2 > 5) {
            n2 = 5;
        }
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            if (!w_0.hasOption(w_0Array[i], 255)) continue;
            ++n3;
        }
        return n3;
    }

    private static boolean isChampaBoss(c_0 c_02) {
        return d_0.d(c_02);
    }

    private static long applyChampaBoss0(H h, long l2, c_0 c_02, boolean bl2) {
        int n2;
        if (l2 > 0L && w_0.isChampaBoss(c_02) && (n2 = w_0.countChampa(h, bl2)) >= 2) {
            int n3 = n2 < 5 ? (n2 < 4 ? 125 : 150) : 200;
            return w_0.mulDivSat(l2, n3, 100L);
        }
        return l2;
    }

    public static long applyChampaPlayerBossDamage(H h, long l2, c_0 c_02) {
        return CollectionCardBonus.applyBlackRoseBossDamage(w_0.applyChampaBoss0(h, l2, c_02, false), c_02);
    }

    public static long applyChampaDiscipleBossDamage(H h, long l2, c_0 c_02) {
        return w_0.applyChampaBoss0(h, l2, c_02, true);
    }

    public static int randomSetForRace(int n2) {
        int n3 = h_0.w(4000);
        if (n3 < 20) {
            return 255;
        }
        if (n3 < 60) {
            return 233;
        }
        int n4 = h_0.w(n2 == 2 ? 5 : 4);
        if (n2 == 0) {
            if (n4 == 0) {
                return 127;
            }
            if (n4 == 1) {
                return 128;
            }
            if (n4 == 2) {
                return 129;
            }
            return 245;
        }
        if (n2 == 1) {
            if (n4 == 0) {
                return 130;
            }
            if (n4 == 1) {
                return 131;
            }
            if (n4 == 2) {
                return 132;
            }
            return 237;
        }
        if (n4 == 0) {
            return 133;
        }
        if (n4 == 1) {
            return 134;
        }
        if (n4 == 2) {
            return 135;
        }
        if (n4 == 3) {
            return 241;
        }
        return 259;
    }

    public void zzOriginalV(int n2, int n3) {
        if (n2 < 0 || this.xk >= 32) {
            return;
        }
        this.cE[this.xk] = n2;
        this.cF[this.xk] = n3;
        ++this.xk;
        if (this.xi < 0) {
            this.xi = n2;
            this.xj = n3;
        }
    }

    public void zzOriginalFU() {
        MasterCostumeBonus.ensureOptions(this);
        w_0.ensureNailOptions(this);
        TenshinAvatar.ensureOptions(this);
        if (this.cG == 74 || this.cG == 191 || this.cG == 192) {
            this.clear();
            return;
        }
        if (BeanPack.sanitize(this)) {
            return;
        }
        if (DBFix.cleanIfDragon(this)) {
            return;
        }
        if (this.xk <= 0 && this.xi >= 0) {
            this.v(this.xi, this.xj);
        }
        if (this.xk > 0) {
            this.xi = this.cE[0];
            this.xj = this.cF[0];
        }
        this.fV();
        this.skhBase();
        int n2 = this.cG;
        if (this.xk == 0) {
            if (n2 == 441) {
                this.v(95, 5);
                return;
            }
            if (n2 == 442) {
                this.v(96, 5);
                return;
            }
            if (n2 == 443) {
                this.v(97, 5);
                return;
            }
            if (n2 == 444) {
                this.v(98, 5);
                return;
            }
            if (n2 == 445) {
                this.v(99, 5);
                return;
            }
            if (n2 == 446) {
                this.v(100, 5);
                return;
            }
            if (n2 == 447) {
                this.v(101, 5);
                return;
            }
        }
    }

    private static boolean mid$has(w_0 w_02, int n2) {
        for (int i = 0; i < w_02.xk && i < 32; ++i) {
            if (w_02.cE[i] != n2) {
                continue;
            }
            return true;
        }
        return false;
    }

    private static void mid$add(w_0 w_02, int n2, int n3) {
        if (!w_0.mid$has(w_02, n2)) {
            w_02.v(n2, n3);
        }
    }

    private static void mid$options(w_0 w_02) {
        block0: {
            block8: {
                block7: {
                    block6: {
                        block5: {
                            block4: {
                                block3: {
                                    block2: {
                                        block1: {
                                            if (w_02 == null) break block0;
                                            if (w_02.cG == 1308) break block1;
                                            if (w_02.cG == 1306) break block2;
                                            if (w_02.cG == 1307) break block3;
                                            if (w_02.cG == 465) break block4;
                                            if (w_02.cG == 466) break block5;
                                            if (w_02.cG == 472) break block6;
                                            if (w_02.cG == 473) break block7;
                                            if (w_02.cG == 1313) break block8;
                                            break block0;
                                        }
                                        w_0.mid$add(w_02, 147, 15);
                                        w_0.mid$add(w_02, 267, 10);
                                        w_0.mid$add(w_02, 9, 20);
                                        break block0;
                                    }
                                    w_0.mid$add(w_02, 147, 5);
                                    w_0.mid$add(w_02, 266, 30);
                                    w_0.mid$add(w_02, 9, 20);
                                    break block0;
                                }
                                w_0.mid$add(w_02, 147, 10);
                                w_0.mid$add(w_02, 192, 10);
                                w_0.mid$add(w_02, 266, 50);
                                w_0.mid$add(w_02, 9, 20);
                                break block0;
                            }
                            w_0.mid$add(w_02, 147, 10);
                            w_0.mid$add(w_02, 192, 10);
                            w_0.mid$add(w_02, 9, 60);
                            break block0;
                        }
                        w_0.mid$add(w_02, 147, 15);
                        w_0.mid$add(w_02, 192, 15);
                        w_0.mid$add(w_02, 9, 90);
                        break block0;
                    }
                    w_0.mid$add(w_02, 147, 20);
                    w_0.mid$add(w_02, 192, 20);
                    w_0.mid$add(w_02, 9, 120);
                    break block0;
                }
                w_0.mid$add(w_02, 147, 25);
                w_0.mid$add(w_02, 192, 25);
                w_0.mid$add(w_02, 9, 150);
                break block0;
            }
            w_0.mid$add(w_02, 77, 20);
            w_0.mid$add(w_02, 103, 20);
            w_0.mid$add(w_02, 9, 20);
        }
    }
}

