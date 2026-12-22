/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ba;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.GokuMuiCombatStats;
import patch.GokuMuiContinueLife;
import patch.GokuUiBossBridge;
import patch.GokuUiFlight;
import patch.GokuUiLightCombat;

public final class GokuUiAltSpecial {
    private static final String[] NAMES = new String[]{"Special_AutonomousFist_Light", "Special_Agachado"};
    private static final int[][] W = new int[][]{{32, 65, 64}, {30, 31, 39, 45, 49, 54, 197, 296, 303, 291, 31}};
    private static final int[][] H = new int[][]{{52, 79, 73}, {56, 58, 58, 58, 58, 58, 97, 128, 132, 124, 58}};
    private static final int[][] PX = new int[][]{{13, 15, 15}, {12, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13}};
    private static final int[][] PY = new int[][]{{52, 64, 62}, {55, 57, 57, 57, 57, 57, 96, 127, 131, 123, 57}};
    private static final int[][] TICKS = new int[][]{{1, 2, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}};
    private static final int[] FPS = new int[]{15, 19};
    private static final Image[][] IMAGES = new Image[][]{new Image[3], new Image[11]};
    private static final byte[][] BMSK = new byte[11][];
    private static c_0 boss;
    private static int state;
    private static int frame;
    private static int face;
    private static long since;
    private static long stunUntil;
    private static c_0 stunned;
    private static boolean fistHit;
    private static boolean beamHit;
    private static int px;
    private static int py;
    private static Field nativeStun;

    private GokuUiAltSpecial() {
    }

    public static boolean active() {
        return state >= 0 && boss != null;
    }

    public static void reset() {
        boss = null;
        state = -1;
        frame = 0;
        since = 0L;
        stunUntil = 0L;
        stunned = null;
        fistHit = false;
        beamHit = false;
    }

    public static void arm(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || GokuMuiContinueLife.duringAttack(c_03) <= 0L || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        GokuUiAltSpecial.reset();
        boss = c_02;
        state = 0;
        since = l2;
        face = DH23Access.x(c_03) >= DH23Access.x(c_02) ? 1 : -1;
        px = DH23Access.x(c_02);
        py = DH23Access.ypos(c_02);
        GokuUiBossBridge.combatStop(l2);
    }

    private static boolean solid(int n2, int n3) {
        if (n2 < 0 || n3 < 0 || n2 >= ba.pM || n3 >= ba.pN) {
            return true;
        }
        try {
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static boolean clearBody(int n2, int n3) {
        for (int i = -7; i <= 7; i += 7) {
            for (int j = 3; j <= 40; j += 18) {
                if (!GokuUiAltSpecial.solid(n2 + i, n3 - j)) continue;
                return false;
            }
        }
        return !GokuUiAltSpecial.solid(n2, n3 - 2);
    }

    private static void nativeStunForOneSecond(c_0 c_02) {
        try {
            c_02.blackRoseSpecialStunPulse();
            if (nativeStun == null) {
                nativeStun = c_0.class.getDeclaredField("blackRoseStunUntil");
                nativeStun.setAccessible(true);
            }
            nativeStun.setLong(c_02, System.currentTimeMillis() + 1000L);
        }
        catch (Throwable throwable) {
            try {
                c_02.blackRoseSpecialStunPulse();
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    private static void hitFist(c_0 c_02, long l2) {
        if (fistHit) {
            return;
        }
        fistHit = true;
        if (c_02 == null || DH23Access.hp(c_02) <= 0L) {
            return;
        }
        if (Math.abs(DH23Access.x(c_02) - px) > 35 || Math.abs(DH23Access.ypos(c_02) - py) > 44) {
            return;
        }
        try {
            GokuMuiCombatStats.hit(c_02, 1L);
        }
        catch (Throwable throwable) {
            return;
        }
        if (DH23Access.hp(c_02) <= 0L) {
            return;
        }
        int n2 = DH23Access.x(c_02);
        int n3 = DH23Access.ypos(c_02);
        boolean bl2 = false;
        int[] nArray = new int[]{70, 60, 82, 50, 95, 42};
        block2: for (int i = 0; i < nArray.length && !bl2; ++i) {
            int n4 = px + face * nArray[i];
            for (int j = 48; j <= 84; j += 12) {
                int n5 = py - j;
                if (!GokuUiAltSpecial.clearBody(n4, n5)) continue;
                n2 = n4;
                n3 = n5;
                bl2 = true;
                continue block2;
            }
        }
        if (bl2) {
            DH23Access.setX(c_02, n2);
            DH23Access.setY(c_02, n3);
        }
        GokuUiAltSpecial.nativeStunForOneSecond(c_02);
        stunned = c_02;
        stunUntil = l2 + 1000L;
    }

    private static String resource(int n2, int n3, String string) {
        String string2 = NAMES[n2];
        return "/x1/gokuui_z/special/" + string2 + "_" + (n3 < 10 ? "0" : "") + n3 + string;
    }

    /*
     * Exception decompiling
     */
    private static byte[] mask(int var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[TRYBLOCK]], but top level block is 23[FORLOOP]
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

    private static void hitBeam(c_0 c_02) {
        if (beamHit || c_02 == null || DH23Access.hp(c_02) <= 0L || frame < 6 || frame > 8) {
            return;
        }
        byte[] byArray = GokuUiAltSpecial.mask(frame);
        if (byArray == null) {
            return;
        }
        int n2 = (byArray[0] & 0xFF) << 8 | byArray[1] & 0xFF;
        int n3 = (byArray[2] & 0xFF) << 8 | byArray[3] & 0xFF;
        int n4 = px - (face >= 0 ? PX[1][frame] : W[1][frame] - PX[1][frame]);
        int n5 = py - PY[1][frame];
        int n6 = DH23Access.x(c_02);
        int n7 = DH23Access.ypos(c_02);
        for (int i = n7 - 41; i <= n7 - 2; i += 4) {
            for (int j = n6 - 9; j <= n6 + 9; j += 3) {
                int n8;
                int n9 = j - n4;
                int n10 = i - n5;
                if (face < 0) {
                    n9 = W[1][frame] - 1 - n9;
                }
                if (n9 < 0 || n10 < 0 || n9 >= W[1][frame] || n10 >= H[1][frame] || (n8 = 4 + n10 / 4 * n2 + n9 / 4) < 4 || n8 >= byArray.length || byArray[n8] == 0) continue;
                beamHit = true;
                try {
                    GokuMuiCombatStats.hit(c_02, 1L);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                return;
            }
        }
    }

    private static void cancel(c_0 c_02, long l2) {
        GokuUiAltSpecial.reset();
        if (c_02 != null && !GokuUiLightCombat.groundReady(c_02)) {
            try {
                GokuUiFlight.forceGroundLightLanding(c_02, l2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static void onMissingTarget(c_0 c_02, long l2) {
        if (GokuUiAltSpecial.active() && c_02 == boss) {
            GokuUiAltSpecial.cancel(c_02, l2);
        }
    }

    public static boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (!GokuUiAltSpecial.active()) {
            return false;
        }
        if (c_02 != boss || c_03 == null || DH23Access.hp(c_02) <= 0L || GokuMuiContinueLife.duringAttack(c_03) <= 0L) {
            GokuUiAltSpecial.cancel(c_02, l2);
            return true;
        }
        int n2 = 0;
        while (n2++ < 3) {
            int n3;
            long l3 = l2 - since;
            if (l3 < 0L) {
                l3 = 0L;
            }
            int n4 = FPS[state];
            int n5 = state == 0 ? 4 : 11;
            long l4 = ((long)n5 * 1000L + (long)n4 - 1L) / (long)n4;
            if (state == 0 && !fistHit && l3 >= 200L) {
                GokuUiAltSpecial.hitFist(c_03, l2);
            }
            if (l3 >= l4) {
                if (state == 0) {
                    state = 1;
                    since += l4;
                    frame = 0;
                    continue;
                }
                GokuUiAltSpecial.cancelIfAirborne(c_02, l2);
                GokuUiAltSpecial.reset();
                return true;
            }
            int n6 = (int)(l3 * (long)n4 / 1000L);
            for (n3 = 0; n3 < TICKS[state].length - 1 && n6 >= TICKS[state][n3]; n6 -= TICKS[state][n3], ++n3) {
            }
            frame = n3;
            if (state == 1) {
                GokuUiAltSpecial.hitBeam(c_03);
            }
            GokuUiBossBridge.put(c_02, px, py);
            return true;
        }
        return true;
    }

    private static void cancelIfAirborne(c_0 c_02, long l2) {
        if (c_02 != null && !GokuUiLightCombat.groundReady(c_02)) {
            try {
                GokuUiFlight.forceGroundLightLanding(c_02, l2);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (!GokuUiAltSpecial.active() || c_02 != boss || q_02 == null) {
            return false;
        }
        try {
            Image image = IMAGES[state][frame];
            if (image == null) {
                GokuUiAltSpecial.IMAGES[GokuUiAltSpecial.state][GokuUiAltSpecial.frame] = image = Image.createImage((String)GokuUiAltSpecial.resource(state, frame, ".png"));
            }
            int n2 = W[state][frame];
            int n3 = H[state][frame];
            int n4 = DH23Access.x(c_02) - (face >= 0 ? PX[state][frame] : n2 - PX[state][frame]);
            int n5 = DH23Access.ypos(c_02) - PY[state][frame];
            q_02.a(image, 0, 0, n2, n3, face >= 0 ? 0 : 2, n4, n5, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static {
        state = -1;
    }
}

