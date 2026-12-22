/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import patch.DH23Access;
import patch.EgoFlight;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;

public final class EgoSpecialCombat {
    private static final int CHARGE_FRAMES = 36;
    private static final int SPECIAL_FRAMES = 17;
    private static final int[] WIDTH = new int[]{29, 36, 45, 40, 44, 47, 61, 72, 88, 122, 181, 370, 370, 375, 376, 379, 30};
    private static final int[] HEIGHT = new int[]{47, 46, 46, 47, 49, 55, 44, 53, 76, 78, 89, 43, 44, 43, 44, 44, 46};
    private static final int[] PX = new int[]{14, 13, 13, 13, 22, 25, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 13};
    private static final int[] PY = new int[]{47, 46, 46, 46, 49, 55, 44, 51, 60, 63, 63, 43, 44, 43, 44, 44, 46};
    private static final byte[][] GOLD_MASK = new byte[17][];
    private static c_0 activeBoss;
    private static boolean initialHit;
    private static boolean beamHit;
    private static boolean aimed;
    private static Field nativeStun;

    private EgoSpecialCombat() {
    }

    public static void extendFrames(int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        if (nArray.length < 10 || nArray[9] != 36 || nArray2[9].length != 36 || nArray3[9].length != 36 || nArray4[9].length != 36) {
            throw new IllegalStateException("Unexpected r111 Ego charge timeline");
        }
        int n2 = 53;
        int[] nArray5 = new int[n2];
        int[] nArray6 = new int[n2];
        int[] nArray7 = new int[n2];
        System.arraycopy(nArray2[9], 0, nArray5, 0, 36);
        System.arraycopy(nArray3[9], 0, nArray6, 0, 36);
        System.arraycopy(nArray4[9], 0, nArray7, 0, 36);
        for (int i = 0; i < 17; ++i) {
            nArray5[36 + i] = PX[i];
            nArray6[36 + i] = PY[i];
            nArray7[36 + i] = 50;
        }
        nArray[9] = n2;
        nArray2[9] = nArray5;
        nArray3[9] = nArray6;
        nArray4[9] = nArray7;
    }

    public static int maxCombatDistance(int n2) {
        if (n2 >= 21) {
            return 900;
        }
        if (n2 == 21) {
            return 900;
        }
        if (n2 == 19 || n2 == 20) {
            return 900;
        }
        if (n2 == 18) {
            return 400;
        }
        if (n2 == 17) {
            return 400;
        }
        if (n2 == 16) {
            return 400;
        }
        if (n2 == 15) {
            return 400;
        }
        if (n2 == 14) {
            return 400;
        }
        return n2 == 9 ? 410 : (n2 == 13 ? 135 : 90);
    }

    public static void onFrameEnd(c_0 c_02, c_0 c_03, int n2, int n3, long l2) {
        int n4;
        if (EgoLightCombat.currentMoveForTest() != 9) {
            return;
        }
        if (n3 == 35) {
            activeBoss = c_02;
            initialHit = false;
            beamHit = false;
            aimed = false;
        }
        if (n3 != 42 || c_02 == null || c_03 == null || activeBoss != c_02 || initialHit || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        if (!EgoSpecialCombat.energyTouches(c_02, c_03, n2, 6)) {
            return;
        }
        initialHit = true;
        DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        if (DH23Access.hp(c_03) <= 0L) {
            return;
        }
        int n5 = DH23Access.x(c_03);
        int n6 = n5 + (n2 >= 0 ? 50 : -50);
        int n7 = EgoFlight.groundAt(n6, (n4 = DH23Access.ypos(c_03)) - 12);
        if (n7 >= 0 && Math.abs(n7 - n4) <= 18) {
            EgoFlight.put(c_03, n6, n4);
        }
        EgoSpecialCombat.applyStun(c_03, l2 + 300L);
    }

    public static int aimAtPlayer(c_0 c_02, c_0 c_03, int n2, int n3) {
        if (EgoLightCombat.currentMoveForTest() != 9) {
            return n2;
        }
        if (n3 == 36 && !aimed && c_02 != null && c_03 != null) {
            aimed = true;
            int n4 = DH23Access.x(c_03) - DH23Access.x(c_02);
            return n4 < 0 ? -1 : (n4 > 0 ? 1 : n2);
        }
        return n2;
    }

    public static void onBeamTick(c_0 c_02, c_0 c_03, int n2, int n3) {
        if (EgoLightCombat.currentMoveForTest() != 9) {
            return;
        }
        int n4 = n3 - 36;
        if (c_02 == null || c_03 == null || activeBoss != c_02 || beamHit || n4 < 7 || n4 > 15 || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        if (EgoSpecialCombat.energyTouches(c_02, c_03, n2, n4)) {
            beamHit = true;
            DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        }
    }

    private static boolean energyTouches(c_0 c_02, c_0 c_03, int n2, int n3) {
        byte[] byArray = EgoSpecialCombat.mask(n3);
        if (byArray == null) {
            return false;
        }
        int n4 = WIDTH[n3];
        int n5 = HEIGHT[n3];
        int n6 = DH23Access.x(c_02);
        int n7 = DH23Access.ypos(c_02);
        int n8 = DH23Access.x(c_03);
        int n9 = DH23Access.ypos(c_03);
        int n10 = n6 - (n2 >= 0 ? PX[n3] : n4 - PX[n3]);
        int n11 = n7 - PY[n3];
        int n12 = Math.max(n10, n8 - 13);
        int n13 = Math.min(n10 + n4 - 1, n8 + 13);
        int n14 = Math.max(n11, n9 - 49);
        int n15 = Math.min(n11 + n5 - 1, n9 - 4);
        if (n12 > n13 || n14 > n15) {
            return false;
        }
        for (int i = n14; i <= n15; ++i) {
            int n16 = i - n11;
            for (int j = n12; j <= n13; ++j) {
                int n17 = n2 >= 0 ? j - n10 : n4 - 1 - (j - n10);
                int n18 = n16 * n4 + n17;
                if ((byArray[n18 >> 3] & 1 << (n18 & 7)) == 0) continue;
                return true;
            }
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private static byte[] mask(int var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[TRYBLOCK]], but top level block is 20[FORLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static void applyStun(c_0 c_02, long l2) {
        try {
            long l3;
            if (nativeStun == null) {
                nativeStun = c_0.class.getDeclaredField("blackRoseStunUntil");
                nativeStun.setAccessible(true);
            }
            if (l2 > (l3 = nativeStun.getLong(c_02))) {
                nativeStun.setLong(c_02, l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static int specialFrameCountForTest() {
        return 17;
    }
}

