/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.DH23Access;
import patch.EgoFlight;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;

public final class EgoSparkingCombat {
    private static final int FRAME_COUNT = 8;
    private static final int[] WIDTH = new int[]{27, 25, 103, 110, 117, 146, 136, 131};
    private static final int[] HEIGHT = new int[]{50, 54, 96, 108, 116, 148, 138, 130};
    private static final int[] PX = new int[]{11, 11, 49, 54, 58, 74, 69, 67};
    private static final int[] PY = new int[]{50, 54, 78, 82, 86, 101, 96, 90};
    private static final byte[][] MASK = new byte[8][];
    private static c_0 lastBoss;
    private static boolean frame3Hit;
    private static boolean frame4Hit;

    private EgoSparkingCombat() {
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        if (stringArray.length < 11 || nArray.length < 11 || nArray2.length < 11 || nArray3.length < 11 || nArray4.length < 11 || !"CarregandoKi".equals(stringArray[9]) || nArray[9] != 53) {
            throw new IllegalStateException("Unexpected Ego r112 animation layout");
        }
        stringArray[10] = "Sparking";
        nArray[10] = 8;
        nArray2[10] = (int[])PX.clone();
        nArray3[10] = (int[])PY.clone();
        nArray4[10] = new int[]{59, 59, 59, 59, 59, 59, 59, 59};
    }

    public static void onFrameEnd(c_0 c_02, c_0 c_03, int n2, int n3, long l2) {
        if (EgoLightCombat.currentMoveForTest() != 10 || c_02 == null) {
            return;
        }
        if (n3 == 0 || lastBoss != c_02) {
            lastBoss = c_02;
            frame3Hit = false;
            frame4Hit = false;
        }
        if (n3 != 3 && n3 != 4 || c_03 == null || DH23Access.hp(c_03) <= 0L || n3 == 3 && frame3Hit || n3 == 4 && frame4Hit) {
            return;
        }
        if (!EgoSparkingCombat.contact(c_02, c_03, n2, n3)) {
            return;
        }
        if (n3 == 3) {
            frame3Hit = true;
        } else {
            frame4Hit = true;
        }
        DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        if (n3 != 4 || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        int n4 = DH23Access.x(c_03);
        int n5 = DH23Access.ypos(c_03);
        int n6 = DH23Access.x(c_02);
        int n7 = n4 == n6 ? (n2 >= 0 ? 1 : -1) : (n4 > n6 ? 1 : -1);
        int n8 = n4 + n7 * 30;
        int n9 = EgoFlight.groundAt(n8, n5 - 12);
        if (n9 >= 0 && Math.abs(n9 - n5) <= 18) {
            EgoFlight.put(c_03, n8, n5);
        }
    }

    private static boolean contact(c_0 c_02, c_0 c_03, int n2, int n3) {
        byte[] byArray = EgoSparkingCombat.mask(n3);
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

    public static int frameCountForTest() {
        return 8;
    }
}

