/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.NamekCycle;

public final class NamekRepair {
    private static int bootDone;

    /*
     * Unable to fully structure code
     */
    public static void repair() {
        if (NamekCycle.phase == 0) {
            return;
        }
        var7 = false;
        var1_1 = NamekCycle.deliveredMask & 127;
        if (var1_1 != NamekCycle.deliveredMask) {
            NamekCycle.deliveredMask = var1_1;
            var7 = true;
        }
        if ((var2_2 = NamekCycle.carriedStar) == 0) ** GOTO lbl15
        if (var2_2 >= 1 && var2_2 <= 7 && (var1_1 & (var8_3 = 1 << var2_2 - 1)) == 0) {
            var9_4 = var1_1 | var8_3;
        } else {
            if (var2_2 != 0) {
                NamekCycle.carriedStar = 0;
                var7 = true;
            }
lbl15:
            // 4 sources

            var9_4 = var1_1;
        }
        if (NamekCycle.collectedMask != var9_4) {
            NamekCycle.collectedMask = var9_4;
            var7 = true;
        }
        if (NamekRepair.bootDone == 0) {
            NamekRepair.bootDone = 1;
            for (var0_5 = 0; var0_5 < 7; ++var0_5) {
                var1_1 = NamekCycle.stars[var0_5];
                if (var1_1 >= 1 && var1_1 <= 7 && ((NamekCycle.collectedMask & (var8_3 = 1 << var1_1 - 1)) != 0 || (NamekCycle.deliveredMask & var8_3) != 0)) continue;
                NamekCycle.xs[var0_5] = -1;
                NamekCycle.ys[var0_5] = -1;
                var7 = true;
            }
        }
        block1: for (var0_5 = 0; var0_5 < 7; ++var0_5) {
            var1_1 = NamekCycle.maps[var0_5];
            var3_6 = false;
            for (var2_2 = 0; var2_2 < NamekCycle.POOL.length; ++var2_2) {
                if (NamekCycle.POOL[var2_2] != var1_1) continue;
                var3_6 = true;
                break;
            }
            if (!var3_6) ** GOTO lbl39
            for (var2_2 = 0; var2_2 < var0_5; ++var2_2) {
                if (NamekCycle.maps[var2_2] != var1_1) {
                    continue;
                }
lbl39:
                // 4 sources

                for (var5_8 = 0; var5_8 < NamekCycle.POOL.length; ++var5_8) {
                    var4_7 = NamekCycle.POOL[var5_8];
                    var6_9 = false;
                    for (var2_2 = 0; var2_2 < 7; ++var2_2) {
                        if (var2_2 == var0_5 || NamekCycle.maps[var2_2] != var4_7) continue;
                        var6_9 = true;
                        break;
                    }
                    if (var6_9) continue;
                    NamekCycle.maps[var0_5] = var4_7;
                    NamekCycle.xs[var0_5] = -1;
                    NamekCycle.ys[var0_5] = -1;
                    var7 = true;
                    continue block1;
                }
            }
        }
        block6: for (var0_5 = 0; var0_5 < 7; ++var0_5) {
            var1_1 = NamekCycle.stars[var0_5];
            if (var1_1 < 1 || var1_1 > 7) ** GOTO lbl59
            for (var2_2 = 0; var2_2 < var0_5; ++var2_2) {
                if (NamekCycle.stars[var2_2] != var1_1) {
                    continue;
                }
lbl59:
                // 4 sources

                for (var4_7 = 1; var4_7 <= 7; ++var4_7) {
                    var6_9 = false;
                    for (var2_2 = 0; var2_2 < 7; ++var2_2) {
                        if (var2_2 == var0_5 || NamekCycle.stars[var2_2] != var4_7) continue;
                        var6_9 = true;
                        break;
                    }
                    if (var6_9) continue;
                    NamekCycle.stars[var0_5] = var4_7;
                    NamekCycle.xs[var0_5] = -1;
                    NamekCycle.ys[var0_5] = -1;
                    var7 = true;
                    continue block6;
                }
            }
        }
        if (var7) {
            NamekCycle.save();
        }
    }
}

