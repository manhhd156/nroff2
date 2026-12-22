/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ai_0;
import a.ba;
import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.GokuMuiAnimSave;
import patch.GokuMuiWorldBoss;
import patch.GokuUiCinematicScale;
import patch.OfflineZone;

public final class GokuUiZIntro {
    private static final int MAP = 42;
    private static final int ZONE = 0;
    private static final long PRELUDE_MS = 1200L;
    private static final long CAMERA_SETTLE_MS = 900L;
    private static final int MAP_WIDTH = 1440;
    private static final int SPAWN_DISTANCE = 150;
    private static final int EDGE_MARGIN = 62;
    private static final int FALL_HEIGHT = 180;
    private static final int PT2_START_CLEARANCE = 38;
    private static final int FALL_GRAVITY = 210;
    private static int groundY;
    private static int fallStartY;
    private static long pt2StartedAt;
    private static long lastSearchAt;
    private static boolean groundResolved;
    private static volatile int worldLoads;
    private static int observedWorldLoads;
    private static final int RATE = 15;
    private static final int PT2_COUNT = 55;
    private static final long PT2_OPEN_BEGIN = 1200L;
    private static final int PT2_OPEN_FRAMES = 18;
    private static final long PT2_OPEN_MS = 1200L;
    private static final long GALAXY_BEGIN = 2400L;
    private static final long GALAXY_MS = 2500L;
    private static final long PT2_STAGE_BEGIN = 4900L;
    private static final long PT2_STAGE_MS = 2467L;
    private static final long PT2_STAGE_END = 7367L;
    private static final long EYE_BEGIN = 7367L;
    private static final long EYE_MS = 2500L;
    private static final long CINEMATIC_END = 9867L;
    private static int scopeMap;
    private static int scopeZone;
    private static int worldX;
    private static int worldY;
    private static int spriteScreenX;
    private static int spriteScreenY;
    private static long startedAt;
    private static Image intro1;
    private static Image intro2;
    private static Image idle;
    private static Image cinematicFrame;
    private static String cinematicFramePath;
    private static Image nativeRaysFrame;
    private static int nativeRaysIndex;
    private static boolean loadAttempted;

    private static boolean solid(int n2, int n3) {
        if (n2 < 0 || n3 < 0 || n2 >= ba.pM || n3 >= ba.pN) {
            return false;
        }
        try {
            return ba.c(n2, n3, 2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean validFloor(int n2, int n3, int n4) {
        if (n3 < n4 * 3 || n3 > ba.pN - n4) {
            return false;
        }
        int n5 = Math.max(7, n4 / 3);
        if (!(GokuUiZIntro.solid(n2, n3 + n4 / 2) && GokuUiZIntro.solid(n2 - n5, n3 + n4 / 2) && GokuUiZIntro.solid(n2 + n5, n3 + n4 / 2))) {
            return false;
        }
        int[] nArray = new int[]{n4 / 2, n4, n4 * 2, n4 * 3};
        for (int i = 0; i < nArray.length; ++i) {
            int n6 = n3 - nArray[i];
            if (!GokuUiZIntro.solid(n2, n6) && !GokuUiZIntro.solid(n2 - n5, n6) && !GokuUiZIntro.solid(n2 + n5, n6)) continue;
            return false;
        }
        return true;
    }

    private static int clearFallHeight(int n2, int n3, int n4) {
        int n5 = Math.max(7, n4 / 3);
        int n6 = n4 * 3;
        for (int i = n4 * 4; !(i > 180 || n3 - i < 0 || GokuUiZIntro.solid(n2, n3 - i) || GokuUiZIntro.solid(n2 - n5, n3 - i) || GokuUiZIntro.solid(n2 + n5, n3 - i)); i += Math.max(6, n4 / 2)) {
            n6 = i;
        }
        return n6;
    }

    private static boolean findLanding(int n2, int n3) {
        int n4 = ba.aA & 0xFF;
        int n5 = ba.pM;
        int n6 = ba.pN;
        if (n4 < 8 || n4 > 64 || n5 <= 2 * n4 || n6 <= 5 * n4 || ba.pL <= 0) {
            return false;
        }
        int n7 = GokuUiZIntro.chooseSpawnX(n2);
        int[] nArray = new int[]{0, -24, 24, -48, 48, -72, 72, -96, 96};
        int n8 = -1;
        int n9 = -1;
        int n10 = 0;
        int n11 = Integer.MAX_VALUE;
        int[] nArray2 = new int[]{n7, GokuUiZIntro.chooseSpawnX(n2 <= 480 ? 960 : 0)};
        nArray2[1] = n2 + (n7 >= n2 ? -150 : 150);
        for (int i = 0; i < 2; ++i) {
            int n12 = nArray2[i];
            for (int j = 0; j < nArray.length; ++j) {
                int n13 = n12 + nArray[j];
                if ((n13 = n13 / n4 * n4 + n4 / 2) < 62 || n13 > n5 - 62) continue;
                for (int i2 = 2; i2 < ba.pL - 1; ++i2) {
                    int n14;
                    int n15;
                    int n16 = i2 * n4;
                    if (!GokuUiZIntro.validFloor(n13, n16, n4) || (n15 = GokuUiZIntro.clearFallHeight(n13, n16, n4)) < 38 + n4 * 2 || (n14 = Math.abs(n16 - n3) * 9 + Math.abs(n13 - n12) * 4 + i * 850) >= n11) continue;
                    n11 = n14;
                    n8 = n13;
                    n9 = n16;
                    n10 = n15;
                }
            }
        }
        if (n8 < 0) {
            return false;
        }
        worldX = n8;
        groundY = n9;
        worldY = n9;
        fallStartY = groundY - n10;
        groundResolved = true;
        return true;
    }

    private static long timeline(long l2) {
        if (startedAt == 0L) {
            return -1L;
        }
        if (pt2StartedAt != 0L) {
            return 1200L + Math.max(0L, l2 - pt2StartedAt);
        }
        return Math.max(-1L, l2 - startedAt);
    }

    private static int fallingY(long l2) {
        long l3 = l2 - startedAt;
        if (l3 < 0L) {
            return fallStartY;
        }
        long l4 = Math.min(l3, 20000L);
        long l5 = 210L * l4 * l4 / 2000000L;
        int n2 = fallStartY + (int)Math.min(l5, (long)groundY - (long)fallStartY);
        if (n2 >= groundY - 38) {
            pt2StartedAt = l2;
            return groundY - 38;
        }
        return n2;
    }

    private static int pt2FootY(long l2) {
        long l3;
        long l4 = Math.max(0L, l2 - 1200L);
        if (l4 >= (l3 = 800L)) {
            return groundY;
        }
        long l5 = l3 - l4;
        return groundY - (int)(38L * l5 * l5 / (l3 * l3));
    }

    private GokuUiZIntro() {
    }

    public static void onWorldLoaded() {
        ++worldLoads;
    }

    private static boolean validSpawn(int n2) {
        return n2 >= 62 && n2 <= 898;
    }

    private static int chooseSpawnX(int n2) {
        boolean bl2 = n2 <= 480;
        int n3 = n2 + (bl2 ? 150 : -150);
        int n4 = n2 + (bl2 ? -150 : 150);
        if (GokuUiZIntro.validSpawn(n3)) {
            return n3;
        }
        if (GokuUiZIntro.validSpawn(n4)) {
            return n4;
        }
        if (n3 < 62) {
            return 62;
        }
        if (n3 > 898) {
            return 898;
        }
        return n3;
    }

    public static boolean isLocked() {
        if (GokuMuiAnimSave.completed()) {
            return false;
        }
        return scopeMap == 211 && scopeZone == 0 && groundResolved && GokuUiZIntro.timeline(System.currentTimeMillis()) < 9867L;
    }

    private static boolean introCompletedCore() {
        return scopeMap == 211 && scopeZone == 0 && groundResolved && pt2StartedAt != 0L && GokuUiZIntro.timeline(System.currentTimeMillis()) >= 9867L;
    }

    public static int spawnX() {
        return worldX;
    }

    public static int spawnY() {
        return worldY;
    }

    /*
     * Unable to fully structure code
     */
    public static void render(c_0 var0, q_0 var1_1) {
        block23: {
            block24: {
                block22: {
                    block21: {
                        block20: {
                            block19: {
                                block18: {
                                    if (!GokuMuiWorldBoss.isAlive()) {
                                        GokuMuiAnimSave.captureIntro();
                                        return;
                                    }
                                    GokuMuiAnimSave.beforeIntroRender();
                                    if (GokuMuiAnimSave.completed()) {
                                        GokuMuiAnimSave.captureIntro();
                                        return;
                                    }
                                    if (var1_1 != null && var0 != null && var0 == c_0.a_c_0_a()) break block18;
                                    GokuMuiAnimSave.captureIntro();
                                    return;
                                }
                                var2_2 = OfflineZone.currentMap();
                                var3_4 = OfflineZone.current();
                                if (var2_2 != GokuUiZIntro.scopeMap || var3_4 != GokuUiZIntro.scopeZone || GokuUiZIntro.worldLoads != GokuUiZIntro.observedWorldLoads) {
                                    GokuUiZIntro.scopeMap = var2_2;
                                    GokuUiZIntro.scopeZone = var3_4;
                                    GokuUiZIntro.observedWorldLoads = GokuUiZIntro.worldLoads;
                                    GokuUiZIntro.startedAt = 0L;
                                    GokuUiZIntro.pt2StartedAt = 0L;
                                    GokuUiZIntro.groundResolved = false;
                                    GokuUiZIntro.lastSearchAt = 0L;
                                    GokuUiZIntro.cinematicFrame = null;
                                    GokuUiZIntro.cinematicFramePath = null;
                                    GokuUiZIntro.nativeRaysFrame = null;
                                    GokuUiZIntro.nativeRaysIndex = -1;
                                }
                                if (var2_2 == 211 && var3_4 == 0) break block19;
                                GokuMuiAnimSave.captureIntro();
                                return;
                            }
                            if (GokuUiZIntro.groundResolved) ** GOTO lbl47
                            var4_5 = System.currentTimeMillis();
                            if (var4_5 - GokuUiZIntro.lastSearchAt >= 250L) break block20;
                            GokuMuiAnimSave.captureIntro();
                            return;
                        }
                        GokuUiZIntro.lastSearchAt = var4_5;
                        if (GokuUiZIntro.findLanding(var0.var_int_p, var0.var_int_q)) break block21;
                        GokuMuiAnimSave.captureIntro();
                        return;
                    }
                    GokuUiZIntro.startedAt = var4_5 + 900L;
lbl47:
                    // 2 sources

                    if (!GokuUiZIntro.loadAttempted) {
                        GokuUiZIntro.loadAttempted = true;
                        GokuUiZIntro.intro1 = Image.createImage((String)"/x1/gokuui_z/Intro_Pt1.png");
                        GokuUiZIntro.intro2 = Image.createImage((String)"/x1/gokuui_z/Intro_Pt2.png");
                        GokuUiZIntro.idle = Image.createImage((String)"/x1/gokuui_z/Parado.png");
                    }
                    if ((var6_6 = GokuUiZIntro.timeline(var4_5 = System.currentTimeMillis())) >= 0L) break block22;
                    GokuMuiAnimSave.captureIntro();
                    return;
                }
                var11_7 = GokuUiZIntro.groundY;
                GokuUiZIntro.spriteScreenX = GokuUiZIntro.worldX - 50 + var1_1.i();
                GokuUiZIntro.spriteScreenY = GokuUiZIntro.groundY - 90 + var1_1.j();
                if (GokuUiZIntro.pt2StartedAt == 0L) {
                    var11_7 = GokuUiZIntro.fallingY(var4_5);
                    if (GokuUiZIntro.pt2StartedAt == 0L) {
                        var12_8 = GokuUiZIntro.intro1;
                        var8_9 = (int)(var6_6 * 15L / 1000L % 2L);
                        var9_12 = var8_9 * 100;
                        var10_13 = 0;
                    } else {
                        var12_8 = GokuUiZIntro.intro2;
                        var8_10 = false;
                        var9_12 = 0;
                        var10_13 = 0;
                    }
                    break block23;
                }
                if (var6_6 < 2400L) {
                    var12_8 = GokuUiZIntro.intro2;
                    var8_11 = (int)((var6_6 - 1200L) * 15L / 1000L);
                    if (var8_11 >= 18) {
                        var8_11 = 17;
                    }
                    var9_12 = var8_11 % 10 * 100;
                    var10_13 = var8_11 / 10 * 100;
                    var11_7 = GokuUiZIntro.pt2FootY(var6_6);
                    break block23;
                }
                if (var6_6 >= 9867L) break block24;
                GokuMuiAnimSave.captureIntro();
                return;
            }
            GokuMuiAnimSave.captureIntro();
            return;
        }
        try {
            if (var12_8 != null) {
                var1_1.a(var12_8, var9_12, var10_13, 100, 100, 0, GokuUiZIntro.worldX - 50, var11_7 - 90, 20);
            }
        }
        catch (Throwable var2_3) {
            // empty catch block
        }
        GokuMuiAnimSave.captureIntro();
    }

    private static Image loadCinematic(String string) {
        if (string.equals(cinematicFramePath) && cinematicFrame != null) {
            return cinematicFrame;
        }
        cinematicFrame = null;
        cinematicFramePath = string;
        try {
            cinematicFrame = GokuUiCinematicScale.load(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return cinematicFrame;
    }

    private static Image loadNativeRays(int n2) {
        if (n2 == nativeRaysIndex && nativeRaysFrame != null) {
            return nativeRaysFrame;
        }
        nativeRaysFrame = null;
        nativeRaysIndex = n2;
        try {
            String string = "/x1/gokuui_z/cinematic90/rays_" + (n2 < 10 ? "0" : "") + n2 + ".png";
            nativeRaysFrame = Image.createImage((String)string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return nativeRaysFrame;
    }

    public static void paintTop(q_0 q_02) {
        if (GokuMuiAnimSave.completed()) {
            return;
        }
        try {
            String string;
            Image image;
            long l2;
            long l3;
            int n2;
            String string2;
            if (q_02 == null || startedAt == 0L || scopeMap != 211 || scopeZone != 0) {
                return;
            }
            if (!groundResolved || pt2StartedAt == 0L) {
                return;
            }
            long l4 = GokuUiZIntro.timeline(System.currentTimeMillis());
            if (l4 < 2400L || l4 >= 9867L) {
                return;
            }
            int n3 = 0;
            boolean bl2 = false;
            if (l4 < 4900L) {
                string2 = "galaxy_";
                n2 = 14;
                l3 = 2400L;
                l2 = 2500L;
            } else if (l4 < 7367L) {
                bl2 = true;
                string2 = "stage_";
                n2 = 5;
                l3 = 4900L;
                l2 = 2467L;
                n3 = (int)((l4 - 4900L) * 12L / 1000L % (long)n2);
            } else {
                string2 = "eye_";
                n2 = 15;
                l3 = 7367L;
                l2 = 2500L;
            }
            if (!bl2) {
                n3 = (int)((l4 - l3) * (long)n2 / l2);
            }
            if (n3 < 0) {
                n3 = 0;
            }
            if (n3 >= n2) {
                n3 = n2 - 1;
            }
            if ((image = GokuUiZIntro.loadCinematic(string = "/x1/gokuui_z/cinematic90/" + string2 + (n3 < 10 ? "0" : "") + n3 + ".png")) == null) {
                return;
            }
            int n4 = q_02.i();
            int n5 = q_02.j();
            if (n4 != 0 || n5 != 0) {
                q_02.e(-n4, -n5);
            }
            int n6 = ai_0.jZ;
            int n7 = ai_0.ka;
            q_02.f(0, 0, n6, n7);
            q_02.p(bl2 ? 0xFFFFFF : 0);
            q_02.e(0, 0, n6, n7);
            q_02.a(image, n6 / 2, n7 / 2, 3);
            if (bl2 && intro2 != null) {
                int n8;
                int n9 = spriteScreenX + 50;
                int n10 = spriteScreenY + 58;
                int n11 = (int)((l4 - 4900L) * 15L / 1000L % 10L);
                Image image2 = GokuUiZIntro.loadNativeRays(n11);
                if (image2 != null) {
                    q_02.a(image2, n9, n10, 3);
                }
                if ((n8 = 18 + (int)((l4 - 4900L) * 15L / 1000L)) >= 55) {
                    n8 = 54;
                }
                q_02.a(intro2, n8 % 10 * 100, n8 / 10 * 100, 100, 100, 0, spriteScreenX, spriteScreenY, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        pt2StartedAt = 0L;
        lastSearchAt = 0L;
        groundResolved = false;
        worldLoads = 0;
        observedWorldLoads = -1;
        scopeMap = -10000;
        scopeZone = -10000;
        startedAt = 0L;
        nativeRaysIndex = -1;
    }

    public static boolean introCompleted() {
        if (GokuMuiAnimSave.completed()) {
            return true;
        }
        boolean bl2 = GokuUiZIntro.introCompletedCore();
        if (bl2) {
            GokuMuiAnimSave.markCompleted();
        }
        return bl2;
    }
}

