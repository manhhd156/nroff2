/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a.a.d
 */
package a.a;

import a.O;
import a.W;
import a.a.H;
import a.a.RimReward;
import a.a.aa;
import a.a.b_0;
import a.a.c;
import a.a.d;
import a.a.e_0;
import a.a.f_0;
import a.a.l;
import a.a.p_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.a.x_0;
import a.aK;
import a.am;
import a.bH;
import a.ba;
import a.bo_0;
import a.c_0;
import a.h_0;
import a.m;
import patch.BG;
import patch.BadgeSystem;
import patch.BeastIntroStage;
import patch.BlackRoseBoss;
import patch.BossPersistence;
import patch.BossStateDamageBridge;
import patch.BrolyZWorldBoss215;
import patch.Buff2BossDrop;
import patch.CC;
import patch.CDRD;
import patch.CDRDAI;
import patch.CR;
import patch.ChilledLock;
import patch.CollectionOptionRuntime;
import patch.DH23;
import patch.DH23BossCombat;
import patch.DT;
import patch.DeathArena;
import patch.EgoIntroDamageMux;
import patch.EgoIntroNativeMux;
import patch.FutureDeathPenalty;
import patch.GC;
import patch.GalaxyWarriorChain;
import patch.GodWheelFix;
import patch.GohanBeastWorldBoss;
import patch.GokuUiBossBridge;
import patch.GroundAttract;
import patch.KKR23Exact;
import patch.KKRBDKB;
import patch.KKRBridge;
import patch.KKRCombatFix;
import patch.KKRSuperLeagueExact;
import patch.KKRTierCup;
import patch.KakarotSetBonus;
import patch.KarinLadder;
import patch.KarinStoryQuest;
import patch.LuckLoot;
import patch.NamekSquadWorldChain;
import patch.NappaSetBonus;
import patch.Notice;
import patch.OfflineFlag;
import patch.OfflineZone;
import patch.PT;
import patch.PlantInvasionQuest;
import patch.RabbitWorldBossHub;
import patch.RoamingMiniBadge;
import patch.RoamingMiniBoss;
import patch.ServerGameClock;
import patch.SuperLeagueBotSpecial;
import patch.SuperLeagueCombat;
import patch.SuperLeagueVariety;
import patch.TM;
import patch.TauPayPayTraining;
import patch.TierCupNativeBotSpecial;
import patch.WhisLadder;
import patch.WorldBossBalance;
import patch.WorldBossDeathBridge;
import patch.YardratLogic;

/*
 * Renamed from a.a.d
 */
public final class d_0 {
    private static final int uQ = 0;
    private static final int uR = 1;
    private static final int uS = 2;
    private static final int uT = 3;
    private static final int uU = 4;
    private static final int uV = 5;
    private static final int uW = 6;
    private static final int uX = 17;
    private static final int[][] t;
    private static final int[][] u;
    private static final int[][] var_int_arr_arr_v;
    private static final int[][] w;
    private static final int[][] x;
    private static final int[][] y;
    private static final int[][] z;
    private static final int[][] A;
    private static final int[][] B;
    private static final int[][] C;
    private static final int[][] D;
    private static final int[][] E;
    public static final int uY = -1822;
    public static final int uZ = -82282;
    public static final int va = -20;
    public static final int vb = -21;
    public static final int vc = -22;
    public static final int vd = -23;
    public static final int ve = -24;
    public static final int vf = -25;
    public static final int vg = -26;
    public static final int vh = -27;
    public static final int vi = -28;
    public static final int vj = -30;
    public static final int vk = -31;
    public static final int vl = -32;
    public static final int vm = -33;
    public static final int vn = -34;
    public static final int vo = -35;
    public static final int vp = -36;
    public static final int vq = -37;
    public static final int vr = -100;
    public static final int vs = -101;
    public static final int vt = -102;
    public static final int vu = -103;
    public static final int vv = -104;
    public static final int vw = -105;
    public static final int vx = -106;
    public static final int vy = -107;
    public static final int vz = -108;
    public static final int vA = -233;
    public static final int vB = -234;
    public static final int vC = -235;
    public static final int vD = -236;
    public static final int vE = -237;
    public static final int vF = -238;
    private static final long aS = 50000000L;
    private static final int[] cs;
    private static final byte[] var_byte_arr_v;
    private static final long[] g;
    private static final a[] a;
    private static int vG;
    private static int vH;
    private static boolean gk;
    private static long aT;
    private static int vI;
    private static int vJ;
    private static long aU;
    private static long aV;
    private static long tauPayPayRespawn;

    static {
        int[][] nArrayArray = new int[9][];
        int[] nArray = new int[4];
        nArray[1] = 1;
        nArray[2] = 1000;
        nArray[3] = 100;
        nArrayArray[0] = nArray;
        int[] nArray2 = new int[4];
        nArray2[1] = 2;
        nArray2[2] = 2000;
        nArray2[3] = 110;
        nArrayArray[1] = nArray2;
        int[] nArray3 = new int[4];
        nArray3[1] = 3;
        nArray3[2] = 3000;
        nArray3[3] = 120;
        nArrayArray[2] = nArray3;
        int[] nArray4 = new int[4];
        nArray4[1] = 7;
        nArray4[2] = 7000;
        nArray4[3] = 160;
        nArrayArray[3] = nArray4;
        nArrayArray[4] = new int[]{5, 1, 1000, 110};
        nArrayArray[5] = new int[]{5, 2, 1200, 140};
        nArrayArray[6] = new int[]{5, 4, 1500, 200};
        nArrayArray[7] = new int[]{5, 5, 1700, 230};
        nArrayArray[8] = new int[]{4, 1, 1000, 110};
        t = nArrayArray;
        int[][] nArrayArray2 = new int[13][];
        int[] nArray5 = new int[4];
        nArray5[1] = 1;
        nArray5[2] = 1000;
        nArray5[3] = 100;
        nArrayArray2[0] = nArray5;
        int[] nArray6 = new int[4];
        nArray6[1] = 2;
        nArray6[2] = 2000;
        nArray6[3] = 110;
        nArrayArray2[1] = nArray6;
        int[] nArray7 = new int[4];
        nArray7[1] = 3;
        nArray7[2] = 3000;
        nArray7[3] = 120;
        nArrayArray2[2] = nArray7;
        int[] nArray8 = new int[4];
        nArray8[1] = 7;
        nArray8[2] = 7000;
        nArray8[3] = 160;
        nArrayArray2[3] = nArray8;
        nArrayArray2[4] = new int[]{5, 1, 1000, 110};
        nArrayArray2[5] = new int[]{5, 2, 1200, 140};
        nArrayArray2[6] = new int[]{5, 4, 1500, 200};
        nArrayArray2[7] = new int[]{5, 5, 1700, 230};
        nArrayArray2[8] = new int[]{3, 1, 1000, 100};
        nArrayArray2[9] = new int[]{3, 2, 1200, 110};
        nArrayArray2[10] = new int[]{3, 4, 1500, 130};
        nArrayArray2[11] = new int[]{3, 5, 1700, 140};
        nArrayArray2[12] = new int[]{4, 1, 1000, 110};
        u = nArrayArray2;
        int[][] nArrayArray3 = new int[9][];
        int[] nArray9 = new int[4];
        nArray9[1] = 1;
        nArray9[2] = 100;
        nArray9[3] = 100;
        nArrayArray3[0] = nArray9;
        int[] nArray10 = new int[4];
        nArray10[1] = 2;
        nArray10[2] = 200;
        nArray10[3] = 110;
        nArrayArray3[1] = nArray10;
        int[] nArray11 = new int[4];
        nArray11[1] = 3;
        nArray11[2] = 300;
        nArray11[3] = 120;
        nArrayArray3[2] = nArray11;
        int[] nArray12 = new int[4];
        nArray12[1] = 7;
        nArray12[2] = 700;
        nArray12[3] = 160;
        nArrayArray3[3] = nArray12;
        nArrayArray3[4] = new int[]{1, 1, 1000, 150};
        nArrayArray3[5] = new int[]{1, 2, 1200, 200};
        nArrayArray3[6] = new int[]{1, 5, 1500, 350};
        nArrayArray3[7] = new int[]{1, 7, 1700, 450};
        nArrayArray3[8] = new int[]{4, 1, 100, 110};
        var_int_arr_arr_v = nArrayArray3;
        w = new int[][]{{2, 1, 520, 95}, {2, 2, 500, 105}, {2, 3, 480, 115}, {2, 4, 460, 125}, {2, 5, 440, 135}, {2, 6, 420, 145}, {2, 7, 400, 155}, {1, 2, 1500, 200}, {1, 1, 1000, 150}, {1, 5, 1500, 350}, {1, 7, 1700, 450}};
        int[][] nArrayArray4 = new int[14][];
        nArrayArray4[0] = new int[]{2, 3, 450, 115};
        nArrayArray4[1] = new int[]{2, 6, 400, 145};
        int[] nArray13 = new int[4];
        nArray13[1] = 7;
        nArray13[2] = 650;
        nArray13[3] = 160;
        nArrayArray4[2] = nArray13;
        int[] nArray14 = new int[4];
        nArray14[1] = 1;
        nArray14[2] = 500;
        nArray14[3] = 100;
        nArrayArray4[3] = nArray14;
        nArrayArray4[4] = new int[]{4, 5, 480, 150};
        nArrayArray4[5] = new int[]{1, 7, 2000, 450};
        nArrayArray4[6] = new int[]{5, 6, 1800, 260};
        nArrayArray4[7] = new int[]{3, 4, 1500, 130};
        nArrayArray4[8] = new int[]{1, 2, 1000, 200};
        nArrayArray4[9] = new int[]{3, 1, 1000, 100};
        nArrayArray4[10] = new int[]{5, 2, 1800, 140};
        nArrayArray4[11] = new int[]{5, 3, 1800, 170};
        nArrayArray4[12] = new int[]{3, 3, 1000, 120};
        nArrayArray4[13] = new int[]{1, 4, 1000, 300};
        x = nArrayArray4;
        int[][] nArrayArray5 = new int[15][];
        nArrayArray5[0] = new int[]{2, 3, 450, 115};
        nArrayArray5[1] = new int[]{2, 6, 400, 145};
        int[] nArray15 = new int[4];
        nArray15[1] = 7;
        nArray15[2] = 650;
        nArray15[3] = 160;
        nArrayArray5[2] = nArray15;
        int[] nArray16 = new int[4];
        nArray16[1] = 1;
        nArray16[2] = 500;
        nArray16[3] = 100;
        nArrayArray5[3] = nArray16;
        nArrayArray5[4] = new int[]{4, 5, 480, 150};
        nArrayArray5[5] = new int[]{1, 7, 2000, 450};
        nArrayArray5[6] = new int[]{1, 6, 1800, 400};
        nArrayArray5[7] = new int[]{1, 4, 1500, 300};
        nArrayArray5[8] = new int[]{1, 2, 1000, 200};
        nArrayArray5[9] = new int[]{5, 3, 1200, 170};
        nArrayArray5[10] = new int[]{5, 5, 1700, 230};
        nArrayArray5[11] = new int[]{5, 7, 2000, 290};
        nArrayArray5[12] = new int[]{3, 1, 800, 100};
        nArrayArray5[13] = new int[]{3, 5, 1300, 140};
        nArrayArray5[14] = new int[]{3, 6, 1500, 150};
        y = nArrayArray5;
        int[][] nArrayArray6 = new int[15][];
        nArrayArray6[0] = new int[]{2, 3, 450, 115};
        nArrayArray6[1] = new int[]{2, 6, 400, 145};
        int[] nArray17 = new int[4];
        nArray17[1] = 7;
        nArray17[2] = 650;
        nArray17[3] = 160;
        nArrayArray6[2] = nArray17;
        int[] nArray18 = new int[4];
        nArray18[1] = 1;
        nArray18[2] = 500;
        nArray18[3] = 100;
        nArrayArray6[3] = nArray18;
        nArrayArray6[4] = new int[]{4, 5, 480, 150};
        nArrayArray6[5] = new int[]{1, 7, 2000, 450};
        nArrayArray6[6] = new int[]{1, 6, 1800, 400};
        nArrayArray6[7] = new int[]{1, 4, 1500, 300};
        nArrayArray6[8] = new int[]{1, 2, 1000, 200};
        nArrayArray6[9] = new int[]{5, 3, 1200, 170};
        nArrayArray6[10] = new int[]{5, 5, 1700, 230};
        nArrayArray6[11] = new int[]{5, 7, 2000, 290};
        nArrayArray6[12] = new int[]{3, 1, 800, 100};
        nArrayArray6[13] = new int[]{3, 5, 1300, 140};
        nArrayArray6[14] = new int[]{3, 6, 1500, 150};
        z = nArrayArray6;
        A = new int[][]{{2, 1, 520, 95}, {2, 2, 500, 105}, {2, 3, 480, 115}, {2, 4, 460, 125}, {2, 5, 440, 135}, {2, 6, 420, 145}, {2, 7, 400, 155}};
        B = new int[][]{{2, 1, 520, 95}, {2, 2, 500, 105}, {2, 3, 480, 115}, {2, 4, 460, 125}, {2, 5, 440, 135}, {2, 6, 420, 145}, {2, 7, 400, 155}, {1, 2, 1500, 200}};
        int[][] nArrayArray7 = new int[9][];
        int[] nArray19 = new int[4];
        nArray19[1] = 1;
        nArray19[2] = 100;
        nArray19[3] = 100;
        nArrayArray7[0] = nArray19;
        int[] nArray20 = new int[4];
        nArray20[1] = 2;
        nArray20[2] = 300;
        nArray20[3] = 110;
        nArrayArray7[1] = nArray20;
        int[] nArray21 = new int[4];
        nArray21[1] = 3;
        nArray21[2] = 500;
        nArray21[3] = 120;
        nArrayArray7[2] = nArray21;
        nArrayArray7[3] = new int[]{2, 1, 100, 95};
        nArrayArray7[4] = new int[]{2, 2, 300, 105};
        nArrayArray7[5] = new int[]{2, 3, 500, 115};
        nArrayArray7[6] = new int[]{4, 1, 100, 110};
        nArrayArray7[7] = new int[]{3, 1, 100, 100};
        nArrayArray7[8] = new int[]{3, 2, 100, 110};
        C = nArrayArray7;
        int[][] nArrayArray8 = new int[6][];
        int[] nArray22 = new int[4];
        nArray22[1] = 1;
        nArray22[2] = 100;
        nArray22[3] = 100;
        nArrayArray8[0] = nArray22;
        nArrayArray8[1] = new int[]{1, 1, 1000, 150};
        nArrayArray8[2] = new int[]{1, 2, 1200, 200};
        nArrayArray8[3] = new int[]{1, 5, 1500, 350};
        nArrayArray8[4] = new int[]{1, 7, 1700, 450};
        nArrayArray8[5] = new int[]{4, 1, 100, 110};
        D = nArrayArray8;
        int[][] nArrayArray9 = new int[9][];
        int[] nArray23 = new int[4];
        nArray23[1] = 1;
        nArray23[2] = 100;
        nArray23[3] = 100;
        nArrayArray9[0] = nArray23;
        int[] nArray24 = new int[4];
        nArray24[1] = 2;
        nArray24[2] = 200;
        nArray24[3] = 110;
        nArrayArray9[1] = nArray24;
        int[] nArray25 = new int[4];
        nArray25[1] = 3;
        nArray25[2] = 300;
        nArray25[3] = 120;
        nArrayArray9[2] = nArray25;
        int[] nArray26 = new int[4];
        nArray26[1] = 7;
        nArray26[2] = 700;
        nArray26[3] = 160;
        nArrayArray9[3] = nArray26;
        nArrayArray9[4] = new int[]{1, 1, 1000, 150};
        nArrayArray9[5] = new int[]{1, 2, 1200, 200};
        nArrayArray9[6] = new int[]{1, 5, 1500, 350};
        nArrayArray9[7] = new int[]{1, 7, 1700, 450};
        nArrayArray9[8] = new int[]{4, 1, 100, 110};
        E = nArrayArray9;
        cs = new int[]{6, 13, 20, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38};
        var_byte_arr_v = new byte[cs.length];
        g = new long[cs.length];
        a = new a[224];
        vH = -1;
        vJ = -1;
        d_0.a(-9998, -9998, -30114, 0, 0, 2, "Th\u1ecf \u0110\u1ea1i ca 2", 403, 404, 405, 1000000000L, 1000000, 700);
        d_0.a(-9998, -9998, -30115, 0, 0, 2, "Th\u1ecf \u0110\u1ea1i ca 3", 403, 404, 405, 1000000000L, 1000000, 700);
    }

    private d_0() {
    }

    public static void fi() {
        int n2 = 0;
        while (n2 < a.length) {
            d_0.a[n2] = null;
            ++n2;
        }
        vG = 0;
        vH = -1;
        gk = false;
        aT = 0L;
        vI = 0;
        vJ = -1;
        aU = 0L;
        aV = 0L;
        n2 = 0;
        while (n2 < var_byte_arr_v.length) {
            d_0.var_byte_arr_v[n2] = 0;
            d_0.g[n2] = 0L;
            ++n2;
        }
    }

    private static void fm() {
        if (gk) {
            return;
        }
        gk = true;
        d_0.a(9, 1, -309, 0, 47, 2, "T\u00e0u P\u1ea3y P\u1ea3y", 92, 93, 94, 10000L, 1000, 775);
        d_0.a(10, 1, -309, 0, 47, 2, "T\u00e0u P\u1ea3y P\u1ea3y", 92, 93, 94, 1000L, 500, 775);
        d_0.a(-1, -1, -308, 0, 111, 0, "T\u00e0u P\u1ea3y P\u1ea3y", 338, 339, 340, 10000L, 100, 0);
        d_0.a(19, 0, -20, 0, 68, 2, "Kuku", 159, 160, 161, 500000L, 30000, 760);
        d_0.a(19, 1, -21, 0, 63, 2, "M\u1eadp \u0110\u1ea7u \u0110inh", 165, 166, 167, 1000000L, 40000, 760);
        d_0.a(19, 2, -22, 0, 74, 2, "Rambo", 162, 163, 164, 1500000L, 50000, 760);
        d_0.a(20, 1, -23, 0, 79, 2, "S\u1ed1 4", 168, 169, 170, 25000000L, 50000, 680);
        d_0.a(20, 2, -24, 0, 79, 2, "S\u1ed1 3", 174, 175, 176, 30000000L, 50000, 720);
        d_0.a(20, 3, -25, 0, 79, 2, "S\u1ed1 2", 171, 172, 173, 30500000L, 50000, 760);
        d_0.a(20, 4, -26, 0, 79, 2, "S\u1ed1 1", 177, 178, 179, 40000000L, 50000, 800);
        d_0.a(20, 5, -27, 0, 79, 2, "Ti\u1ec3u \u0111\u1ed9i tr\u01b0\u1edfng", 180, 181, 182, 50000000L, 50000, 840);
        d_0.a(21, 1, -28, 0, 80, 2, "Fide \u0111\u1ea1i ca 1", 183, 184, 185, 10000000L, 100000, 800);
        d_0.a(21, 2, -28, 1, 80, 2, "Fide \u0111\u1ea1i ca 2", 186, 187, 188, 20000000L, 100000, 800);
        d_0.a(21, 3, -28, 2, 80, 2, "Fide \u0111\u1ea1i ca 3", 189, 190, 191, 30000000L, 100000, 800);
        d_0.a(23, 1, -30, 0, 93, 0, "Android 19", 249, 250, 251, 1000000L, 200000, 700);
        d_0.a(23, 2, -31, 0, 93, 0, "Dr.K\u00f4r\u00ea", 255, 256, 257, 100000000L, 200000, 760);
        d_0.a(24, 1, -34, 0, 104, 0, "Android 15", 261, 262, 263, 180000000L, 240000, 650);
        d_0.a(24, 2, -33, 0, 104, 0, "Android 14", 246, 247, 248, 220000000L, 270000, 730);
        d_0.a(24, 3, -32, 0, 104, 0, "Android 13", 252, 253, 254, 260000000L, 300000, 810);
        d_0.a(25, 1, -36, 0, 97, 0, "P\u00f3c", 240, 241, 242, 300000000L, 320000, 700);
        d_0.a(25, 2, -35, 0, 97, 0, "P\u00edc", 237, 238, 239, 340000000L, 350000, 760);
        d_0.a(25, 3, -37, 0, 97, 0, "King Kong", 243, 244, 245, 400000000L, 400000, 820);
        d_0.a(26, 1, -100, 0, 100, 2, "X\u00ean B\u1ecd Hung c\u1ea5p 1", 228, 229, 230, 460000000L, 450000, 720);
        d_0.a(26, 2, -100, 1, 100, 2, "X\u00ean B\u1ecd Hung c\u1ea5p 2", 231, 232, 233, 550000000L, 520000, 760);
        d_0.a(26, 3, -100, 2, 100, 2, "X\u00ean B\u1ecd Hung ho\u00e0n thi\u1ec7n", 234, 235, 236, 680000000L, 650000, 800);
        int n2 = 0;
        while (n2 < 7) {
            d_0.a(27, 3, -102 - n2, 0, 103, 2, "X\u00ean con " + (n2 + 1), 264, 265, 266, 400000000L, 420000, 430 + n2 * 100);
            ++n2;
        }
        d_0.a(27, 4, -101, 1, 103, 2, "Si\u00eau B\u1ecd Hung", 234, 235, 236, 820000000L, 750000, 800);
        d_0.a(28, 1, -233, 0, 114, 2, "Drabura", 418, 419, 420, 700000000L, 650000, 720);
        d_0.a(28, 2, -234, 0, 115, 2, "Pui Pui", 451, 452, 453, 620000000L, 560000, 720);
        d_0.a(28, 3, -238, 0, 117, 2, "Pui Pui", 451, 452, 453, 700000000L, 620000, 720);
        d_0.a(28, 4, -235, 0, 118, 2, "Yac\u00f4n", 415, 416, 417, 780000000L, 700000, 720);
        d_0.a(28, 5, -237, 0, 119, 2, "Drabura", 418, 419, 420, 920000000L, 850000, 720);
        d_0.a(28, 6, -236, 0, 120, 2, "Mab\u01b0", 297, 298, 299, 1200000000L, 1050000, 720);
        n2 = 0;
        while (n2 < cs.length) {
            d_0.a(n2, (byte)0, -1822, 291, 292, 293);
            d_0.a(n2, (byte)1, -82282, 294, 295, 296);
            ++n2;
        }
        d_0.a(-10003, 59, "Trung u\u00fd Tr\u1eafng", 141, 142, 143, 900);
        d_0.a(-10004, 62, "Trung u\u00fd Xanh L\u01a1", 135, 136, 137, 1210);
        d_0.a(-10005, 55, "Trung u\u00fd Th\u00e9p", 129, 130, 131, 900);
        d_0.a(-10006, 54, "Ninja \u00e1o t\u00edm", 123, 124, 125, 190);
        d_0.a(-10007, 54, "Ninja \u00e1o t\u00edm", 123, 124, 125, 70);
        d_0.a(-10008, 54, "Ninja \u00e1o t\u00edm", 123, 124, 125, 130);
        d_0.a(-10009, 54, "Ninja \u00e1o t\u00edm", 123, 124, 125, 190);
        d_0.a(-100010, 54, "Ninja \u00e1o t\u00edm", 123, 124, 125, 250);
        d_0.a(-100011, 54, "Ninja \u00e1o t\u00edm", 123, 124, 125, 310);
        d_0.a(-100012, 54, "Ninja \u00e1o t\u00edm", 123, 124, 125, 370);
        d_0.a(-100013, 57, "R\u00f4b\u1ed1t V\u1ec7 S\u0129", 138, 139, 140, 350);
        d_0.a(-100014, 57, "R\u00f4b\u1ed1t V\u1ec7 S\u0129", 138, 139, 140, 650);
        d_0.a(-100015, 57, "R\u00f4b\u1ed1t V\u1ec7 S\u0129", 138, 139, 140, 950);
        d_0.a(-100016, 57, "R\u00f4b\u1ed1t V\u1ec7 S\u0129", 138, 139, 140, 1250);
        d_0.a(-1, -1, -10004, 0, 137, 0, "Trung \u00fay Xanh L\u01a1", 135, 136, 137, 1L, 1, 1210);
        d_0.a(-9999, -9999, -20001, 0, 140, 0, "B\u1ea3n sao", 285, 286, 287, 1L, 1, 700);
        d_0.a(-9999, -9999, -30001, 0, 105, 2, "Frost 1", 493, 494, 495, 500000000L, 666666, 700);
        d_0.a(-9999, -9999, -30002, 0, 105, 2, "Frost 2", 496, 497, 498, 750000000L, 668151, 700);
        d_0.a(-9999, -9999, -30003, 0, 105, 2, "Frost 3", 499, 500, 501, 1000000000L, 890868, 700);
        d_0.a(-9999, -9999, -30010, 0, 105, 2, "Cooler V\u00e0ng", 709, 710, 711, 1000000000L, 666666, 700);
        d_0.a(-9999, -9999, -30101, 0, 92, 2, "Black Goku", 1627, 1628, 1629, 1000000000L, 1000000, 700);
        d_0.a(-9999, -9999, -30102, 0, 92, 2, "Super Black Goku", 553, 551, 552, 2000000000L, 1500000, 700);
        d_0.a(-9999, -9999, -30103, 0, 103, 2, "Black Goku SSJ White", 906, 904, 905, 2500000000L, 1500000, 700);
        d_0.a(-9999, -9999, -30201, 0, 163, 2, "Chilled", 1024, 1025, 1026, 1500000000L, 600000, 700);
        d_0.a(-9999, -9999, -30202, 0, 163, 2, "Chilled c\u1ea5p 2", 1021, 1022, 1023, 2500000000L, 800000, 700);
        d_0.a(-9999, -9999, -30011, 0, 105, 2, "Cooler 1", 317, 318, 319, 500000000L, 666666, 700);
        d_0.a(-9999, -9999, -30012, 0, 105, 2, "Cooler 2", 320, 321, 322, 750000000L, 668151, 700);
        d_0.a(-1, -1, -6200, 0, 131, 0, "T\u1eadp s\u1ef1-0", 526, 525, 524, 350000L, 10000, 170);
        d_0.a(-1, -1, -6201, 0, 131, 0, "T\u1eadp s\u1ef1-1", 526, 525, 524, 350000L, 10000, 376);
        d_0.a(-1, -1, -6202, 0, 131, 0, "T\u1eadp s\u1ef1-2", 526, 525, 524, 350000L, 10000, 582);
        d_0.a(-1, -1, -6203, 0, 131, 0, "T\u1eadp s\u1ef1-3", 526, 525, 524, 350000L, 10000, 787);
        d_0.a(-1, -1, -6204, 0, 131, 0, "T\u1eadp s\u1ef1-4", 526, 525, 524, 350000L, 10000, 993);
        d_0.a(-1, -1, -6205, 0, 131, 0, "T\u00e2n binh-5", 527, 525, 524, 450000L, 10000, 1199);
        d_0.a(-1, -1, -6206, 0, 132, 0, "T\u00e2n binh-0", 527, 525, 524, 450000L, 10000, 170);
        d_0.a(-1, -1, -6207, 0, 132, 0, "T\u00e2n binh-1", 527, 525, 524, 450000L, 10000, 376);
        d_0.a(-1, -1, -6208, 0, 132, 0, "T\u00e2n binh-2", 527, 525, 524, 450000L, 10000, 582);
        d_0.a(-1, -1, -6209, 0, 132, 0, "T\u00e2n binh-3", 527, 525, 524, 450000L, 10000, 787);
        d_0.a(-1, -1, -6210, 0, 132, 0, "T\u00e2n binh-4", 527, 525, 524, 450000L, 10000, 993);
        d_0.a(-1, -1, -6211, 0, 132, 0, "Chi\u1ebfn binh-5", 528, 525, 524, 500000L, 10000, 1199);
        d_0.a(-1, -1, -6212, 0, 133, 0, "Chi\u1ebfn binh-0", 528, 525, 524, 500000L, 10000, 170);
        d_0.a(-1, -1, -6213, 0, 133, 0, "Chi\u1ebfn binh-1", 528, 525, 524, 500000L, 10000, 376);
        d_0.a(-1, -1, -6214, 0, 133, 0, "Chi\u1ebfn binh-2", 528, 525, 524, 500000L, 10000, 582);
        d_0.a(-1, -1, -6215, 0, 133, 0, "Chi\u1ebfn binh-3", 528, 525, 524, 500000L, 10000, 787);
        d_0.a(-1, -1, -6216, 0, 133, 0, "Chi\u1ebfn binh-4", 528, 525, 524, 500000L, 10000, 993);
        d_0.a(-1, -1, -6217, 0, 133, 0, "\u0110\u1ed9i tr\u01b0\u1edfng-5", 529, 525, 524, 1000000L, 10000, 1199);
        d_0.a(-1, -1, -6001, 0, 144, 2, "S\u1ed1 1", 642, 643, 644, 1L, 1, 435);
        d_0.a(-1, -1, -6002, 0, 144, 2, "S\u1ed1 2", 642, 643, 644, 1L, 1, 450);
        d_0.a(-1, -1, -6003, 0, 144, 2, "S\u1ed1 3", 642, 643, 644, 1L, 1, 465);
        d_0.a(-1, -1, -6004, 0, 144, 2, "S\u1ed1 4", 642, 643, 644, 1L, 1, 480);
        d_0.a(-1, -1, -6005, 0, 144, 2, "S\u1ed1 5", 642, 643, 644, 1L, 1, 495);
        d_0.a(-1, -1, -6006, 0, 144, 2, "S\u1ed1 6", 642, 643, 644, 1L, 1, 510);
        d_0.a(-1, -1, -6010, 0, 144, 2, "Na\u0111\u00edc", 648, 649, 650, 1L, 1, 470);
        d_0.a(-1, -1, -6011, 0, 144, 2, "Ca\u0111\u00edch", 645, 646, 647, 1L, 1, 490);
        d_0.a(-9998, -9998, -30110, 0, 0, 2, "Th\u1ecf \u0111\u1ea1i ca", 403, 404, 405, 1000000000L, 1000000, 700);
        d_0.a(-9999, -9999, -30111, 0, 210, 2, "GOKU BLACK ROSE", 542, 523, 524, 8000000000L, 500000, 900);
        d_0.a(-9999, -9999, -30112, 0, 210, 2, "Zamasu", 903, 904, 905, 2000000000L, 500000, 820);
        d_0.a(-9999, -9999, -30113, 0, 210, 2, "Black Goku", 1627, 1628, 1629, 2000000000L, 500000, 900);
        d_0.a(-1, -1, -77, 0, 186, 0, "S\u00f3i h\u1eafc quyn", 394, 395, 396, 10000L, 5000, 435);
        d_0.a(-1, -1, -78, 0, 186, 0, "\u1ede d\u01a1", 400, 401, 402, 25000L, 5000, 435);
        d_0.a(-1, -1, -79, 0, 186, 0, "Xinbat\u00f4", 359, 360, 361, 50000L, 5000, 435);
        d_0.a(-1, -1, -80, 0, 186, 0, "Cha pa", 362, 363, 364, 100000L, 5000, 435);
        d_0.a(-1, -1, -81, 0, 186, 0, "Pon put", 365, 366, 367, 250000L, 5000, 435);
        d_0.a(-1, -1, -82, 0, 186, 0, "Chan x\u01b0", 371, 372, 373, 500000L, 5000, 435);
        d_0.a(-1, -1, -83, 0, 186, 0, "T\u00e0u P\u1ea3y P\u1ea3y", 92, 93, 94, 2000000L, 5000, 435);
        d_0.a(-1, -1, -84, 0, 186, 0, "Yamcha", 374, 375, 376, 5000000L, 5000, 435);
        d_0.a(-1, -1, -85, 0, 186, 0, "Jacky Chun", 356, 357, 358, 25000000L, 5000, 435);
        d_0.a(-1, -1, -86, 0, 186, 0, "Thi\u00ean Xin H\u0103ng", 368, 369, 370, 75000000L, 5000, 435);
        d_0.a(-1, -1, -87, 0, 186, 0, "Liu Liu", 397, 398, 399, 150000000L, 5000, 435);
        d_0.a(-1, -1, -92, 0, 186, 1, "P\u00edc", 29, 67, 68, 400000000L, 5000, 435);
    }

    private static void a(a a2) {
        if (CC.isCooler(a2.vN)) {
            a2.F = CC.skills();
            a2.h = new long[a2.F.length];
            return;
        }
        if (ChilledLock.isBoss(a2.vN)) {
            a2.F = ChilledLock.skills();
            a2.h = new long[a2.F.length];
            return;
        }
        if (BG.isBoss(a2.vN)) {
            a2.F = BG.skills();
            a2.h = new long[a2.F.length];
            return;
        }
        if (a2.vN == -30010) {
            a2.F = GC.skills();
            a2.h = new long[a2.F.length];
            return;
        }
        if (a2.vN == -30003) {
            a2.F = CR.skills();
            a2.h = new long[a2.F.length];
            return;
        }
        if (a2.vN == -30001 || a2.vN == -30002) {
            a2.F = CR.skills();
            a2.h = new long[a2.F.length];
            return;
        }
        if (a2.vN == -239) {
            a2.F = y;
            a2.h = new long[a2.F.length];
            return;
        }
        a2.F = a2.vN == -10003 ? A : (a2.vN == -10004 ? B : (a2.vN == -10005 ? C : (a2.vN == -10006 || a2.vN == -10007 || a2.vN == -10008 || a2.vN == -10009 || a2.vN == -100010 || a2.vN == -100011 || a2.vN == -100012 ? D : (a2.vN == -100013 || a2.vN == -100014 || a2.vN == -100015 || a2.vN == -100016 ? E : (a2.vN == -20 ? t : (a2.vN == -100 || a2.vN == -101 ? var_int_arr_arr_v : (a2.vN <= -102 && a2.vN >= -108 ? w : (a2.vN == -1822 ? x : (a2.vN == -82282 ? y : (a2.vN == -233 || a2.vN == -237 || a2.vN == -234 || a2.vN == -238 || a2.vN == -235 || a2.vN == -236 ? z : u))))))))));
        a2.h = new long[a2.F.length];
    }

    private static void a(int n2, int n3, int n4, int n5, int n6, int n7, String string, int n8, int n9, int n10, long l2, int n11, int n12) {
        if (vG >= a.length) {
            return;
        }
        a a2 = new a(n2, n3, n4, n5, n6, n7, string, n8, n9, n10, l2, n11, n12);
        if (n4 == -308) {
            a2.F = new int[][]{{1, 7, 5000}, {4, 7, 1000}};
            a2.h = new long[2];
        }
        a2.vK = vG;
        d_0.a[d_0.vG++] = a2;
    }

    private static void a(int n2, byte by2, int n3, int n4, int n5, int n6) {
        if (vG >= a.length) {
            return;
        }
        if (n2 != 1 && n2 != 2 && n2 != 5 && n2 != 9 && n2 != 13) {
            if (n2 == 0 && by2 == 1) {
            }
            a a2 = new a(-1, -1, n3, 0, cs[n2], 1, "", n4, n5, n6, 1L, 1, 0);
            a2.vK = vG;
            a2.vT = n2;
            a2.aN = by2;
            d_0.b(a2);
            d_0.a[d_0.vG++] = a2;
        }
    }

    private static void a(int n2, int n3, String string, int n4, int n5, int n6, int n7) {
        if (vG >= a.length) {
            return;
        }
        a a2 = new a(-1, -1, n2, 0, n3, 0, string, n4, n5, n6, 1L, 1, n7);
        a2.vK = vG;
        a2.gq = true;
        d_0.a[d_0.vG++] = a2;
    }

    private static void b(a a2) {
        if (a2 == null) {
            return;
        }
        if (a2.vN == -239) {
            a2.B = 1000000000L;
            a2.r = "RIMLL Thi\u00ean \u0110\u1ea1o";
        } else if (a2.vN == -1822) {
            a2.B = d_0.i(500, 100000);
            a2.r = "Broly" + d_0.i(10, 100);
            a2.gn = false;
            a2.go = false;
            a2.gp = false;
            a2.ba = 0L;
            a2.bb = 0L;
        } else {
            a2.B = d_0.i(1500000, 16070777);
            a2.r = "Super Broly" + d_0.i(10, 100);
            a2.aO = (byte)d_0.i(0, 2);
            a2.vU = d_0.i(40, 105) * 20;
            a2.vV = d_0.i(40, 105) * 20;
            a2.vW = d_0.i(20, 45);
        }
        a2.vR = (int)(a2.B / 100L);
        if (a2.vR < 1) {
            a2.vR = 1;
        }
        if (a2.vN == -239) {
            a2.vR = 100000;
        }
    }

    private static int i(int n2, int n3) {
        long l2 = (long)a.a.h_0.w(32768) << 15 | (long)a.a.h_0.w(32768);
        return n2 + (int)(l2 % ((long)n3 - (long)n2 + 1L));
    }

    public static void ak(int n2) {
        if (n2 == 111 && tauPayPayRespawn < ServerGameClock.nowMillis() + 10000L) {
            tauPayPayRespawn = ServerGameClock.nowMillis() + 10000L;
        }
        d_0.fm();
        d_0.fp();
        d_0.b(ServerGameClock.nowMillis());
        vH = n2;
        aT = d_0.o(n2) ? ServerGameClock.nowMillis() + 2200L : 0L;
        d_0.fo();
    }

    private static boolean o(int n2) {
        H h = r_0.a().var_a_a_H_b;
        boolean bl2 = n2 == 120 && h != null && h.yk == 28 && h.an == 6;
        try {
            am am2 = am.a_am_a();
            am2.mI = 0;
            am2.var_byte_al = (byte)(bl2 ? 100 : 0);
            am2.dV = bl2;
        }
        catch (Exception exception) {}
        return bl2;
    }

    public static void fn() {
        d_0.fm();
        aT = ServerGameClock.nowMillis() + 650L;
        d_0.fo();
    }

    public static void d0() {
        GokuUiBossBridge.tick();
        DeathArena.tick();
        BossPersistence.preTick();
        NamekSquadWorldChain.tickCombined();
        GalaxyWarriorChain.tick();
        GodWheelFix.tickAndExpire();
        ChilledLock.tick();
        BG.tick();
        RabbitWorldBossHub.tick();
        Notice.tick();
        h_0.tick();
        CR.tick();
        GC.tick();
        CC.tick();
        PT.tick();
        BossPersistence.tick();
        d_0.fm();
        WhisLadder.tickAndEgo();
        GohanBeastWorldBoss.tick();
        long l2 = ServerGameClock.nowMillis();
        d_0.a(l2);
        d_0.b(l2);
        d_0.fo();
        c_0 c_02 = FutureDeathPenalty.playerAndTick();
        d_0.c(l2);
        if (c_02 == null || c_02.var_long_c <= 0L || c_02.var_int_w == 5) {
            return;
        }
        int n2 = 0;
        while (n2 < am.U.size()) {
            block14: {
                c_0 c_03;
                a a2;
                c_0 c_04;
                block16: {
                    block15: {
                        c_04 = (c_0)am.U.elementAt(n2);
                        if (BeastIntroStage.skipNativeAI(EgoIntroNativeMux.skipNativeActor(DeathArena.skipNativeActor(DH23BossCombat.owns(c_04), c_04), c_04), c_04) || c_04.var_int_z == -30111) break block14;
                        c_0 c_05 = c_04;
                        boolean bl2 = d_0.d(c_04);
                        if (!GalaxyWarriorChain.nativeEligibleAfter(NamekSquadWorldChain.nativeEligibleCombined(bl2, c_05), c_05) || c_04.var_int_w == 5 || c_04.var_long_c <= 0L || !c_04.var_boolean_k || !p_0.g(c_04) || (a2 = d_0.a_a_d$a_a(c_04.var_int_C)) == null || a2.gp) break block14;
                        if (false) break block14;
                        d_0.void_b(c_04, a2, l2);
                        if (d_0.boolean_b(c_04, a2, l2) || a2.vN == -1822 && !d_0.a(c_04, a2, c_02, l2)) break block14;
                        d_0.void_a(c_04, a2, l2);
                        if (d_0.yr$range(c_04, a2, c_02, l2) || (c_03 = d_0.a(a2, c_04, c_02, l2)) == null) break block14;
                        if (a2.vN != -10005 || a2.gr) break block15;
                        if (c_03.var_int_p < 650) break block14;
                        a2.gr = true;
                    }
                    if (a2.vN != -10004 || a2.gr) break block16;
                    long l3 = (long)c_03.var_int_p - (long)c_04.var_int_p;
                    long l4 = (long)c_03.var_int_q - (long)c_04.var_int_q;
                    if (l3 * l3 + l4 * l4 > 250000L) break block14;
                    a2.gr = true;
                }
                if (a2.vN != -10003 || c_03.var_int_p >= 755 && c_03.var_int_p <= 1069) {
                    long l5;
                    boolean bl3 = a2.vN == -1822 || a2.vN == -82282;
                    long l6 = l5 = bl3 ? 400L : 500L;
                    if (l2 >= a2.aW + l5) {
                        a2.aW = l2;
                        if (!d_0.boolean_a(c_04, a2, l2)) {
                            int n3 = d_0.int_a(c_03.var_int_p - c_04.var_int_p);
                            int n4 = d_0.int_a(c_03.var_int_q - c_04.var_int_q);
                            c_04.var_int_x = (byte)(c_03.var_int_p >= c_04.var_int_p ? 1 : -1);
                            long l7 = (long)n3 * (long)n3 + (long)n4 * (long)n4;
                            int n5 = bl3 && l7 > 2500L && l7 <= 40000L ? d_0.a(a2.F) : a.a.h_0.w(a2.F.length);
                            int[] nArray = a2.F[n5];
                            int n6 = d_0.int_r(nArray[0]);
                            if (l7 > (long)n6 * (long)n6) {
                                d_0.a(c_04, c_03.var_int_p, c_03.var_int_q);
                            } else {
                                if (a.a.h_0.w(100) < 15) {
                                    boolean bl4 = d_0.p(nArray[0]);
                                    int n7 = bl4 ? 20 + a.a.h_0.w(61) : 10 + a.a.h_0.w(21);
                                    int n8 = c_03.var_int_p + (a.a.h_0.w(2) == 0 ? -n7 : n7);
                                    int n9 = a.a.h_0.w(2) == 0 ? c_03.var_int_q : c_03.var_int_q - a.a.h_0.w(51);
                                    d_0.a(c_04, n8, n9);
                                }
                                if (l2 >= a2.h[n5] + (long)nArray[2]) {
                                    a2.h[n5] = l2;
                                    if (c_03 == c_02) {
                                        d_0.b(c_04, a2, c_02, nArray);
                                    } else {
                                        d_0.a(c_04, a2, c_03, nArray);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ++n2;
        }
    }

    private static boolean boolean_a(c_0 c_02, a a2, long l2) {
        long l3;
        long l4;
        c_0 c_03;
        long l5;
        long l6;
        long l7;
        if (a2.vN != -10004 || a.a.h_0.w(20) >= 15) {
            return false;
        }
        int n2 = a.a.h_0.w(2) == 0 ? 3 : 7;
        long l8 = n2 == 3 ? 15000L : 30000L;
        long l9 = l7 = n2 == 3 ? a2.bc : a2.bd;
        if (l2 < l7 + l8) {
            return false;
        }
        if (n2 == 3) {
            a2.bc = l2;
        } else {
            a2.bd = l2;
        }
        d_0.b(c_02, 6, n2);
        int n3 = 120 + n2 * 30;
        long l10 = (long)n3 * (long)n3;
        int n4 = (n2 + 2) * 1000;
        c_0 c_04 = c_0.a_c_0_a();
        if (c_04 != null && (l6 = (long)c_04.var_int_p - (long)c_02.var_int_p) * l6 + (l5 = (long)c_04.var_int_q - (long)c_02.var_int_q) * l5 <= l10) {
            c_04.var_boolean_ai = true;
            c_04.var_boolean_v = true;
            CollectionOptionRuntime.setBlindDuration(c_04, n4 / 1000);
            CollectionOptionRuntime.setBlindStart(c_04, l2);
            c_04.var_boolean_I = true;
            am.a_am_a().dD = true;
            aU = l2 + (long)n4;
        }
        if ((c_03 = l.f()) != null && (l4 = (long)c_03.var_int_p - (long)c_02.var_int_p) * l4 + (l3 = (long)c_03.var_int_q - (long)c_02.var_int_q) * l3 <= l10) {
            c_03.var_boolean_ai = true;
            c_03.var_boolean_v = true;
            c_03.var_int_ac = n4 / 1000;
            CollectionOptionRuntime.setBlindDuration(c_03, n4 / 1000);
            CollectionOptionRuntime.setBlindStart(c_03, l2);
            aV = l2 + (long)n4;
        }
        System.out.println(">>>> OFFLINE DOANH TRAI: Trung u\u00fd Xanh L\u01a1 d\u00f9ng TDHS c\u1ea5p " + n2);
        return true;
    }

    private static void a(long l2) {
        c_0 c_02;
        if (aU > 0L && l2 >= aU) {
            c_02 = c_0.a_c_0_a();
            if (c_02 != null) {
                c_02.void_k();
            }
            aU = 0L;
        }
        if (aV > 0L && l2 >= aV) {
            c_02 = c_0.a_c_0_b();
            if (c_02 != null) {
                c_02.void_k();
            }
            aV = 0L;
        }
    }

    private static boolean a(c_0 c_02, a a2, c_0 c_03, long l2) {
        int n2;
        if (a2.gn) {
            return true;
        }
        int n3 = d_0.int_a(c_03.var_int_p - c_02.var_int_p);
        if ((long)n3 * (long)n3 + (long)(n2 = d_0.int_a(c_03.var_int_q - c_02.var_int_q)) * (long)n2 <= 10000L) {
            c_02.var_boolean_w = true;
            if (a2.ba == 0L) {
                a2.ba = l2;
                a2.go = true;
                d_0.a(c_02, "|-1|Tr\u00e1nh xa ta ra \u0111\u1eebng \u0111\u1ec3 ta n\u00f3ng!");
            }
            if (l2 - a2.ba >= 5000L) {
                a2.gn = true;
                c_02.var_boolean_w = false;
                d_0.a(c_02, "|-1|Ng\u01b0\u01a1i l\u00e0m ta t\u1ee9c gi\u1eadn r\u1ed3i \u0111\u00f3");
                return true;
            }
        } else {
            c_02.var_boolean_w = false;
            a2.ba = 0L;
            a2.go = false;
        }
        return false;
    }

    private static void a(a a2, c_0 c_02) {
        if (a2 == null || a2.vN != -1822 || a2.gn) {
            return;
        }
        a2.gn = true;
        a2.ba = 0L;
        a2.go = false;
        c_02.var_boolean_w = false;
        c_0 c_03 = c_0.a_c_0_a();
        String string = c_03 == null ? "" : c_03.var_java_lang_String_h;
        d_0.a(c_02, "|-1|Mi l\u00e0m ta n\u1ed5i gi\u1eadn r\u1ed3i " + string);
    }

    private static void a(c_0 c_02, int n2, int n3) {
        int n4 = 50 + a.a.h_0.w(51);
        int n5 = c_02.var_int_p + (n2 > c_02.var_int_p ? n4 : -n4);
        c_02.b(n5, n3, 0);
    }

    private static boolean p(int n2) {
        return n2 == 1 || n2 == 3 || n2 == 5;
    }

    private static int a(int[][] nArray) {
        int n2 = 0;
        int n3 = 0;
        while (n3 < nArray.length) {
            if (d_0.p(nArray[n3][0])) {
                ++n2;
            }
            ++n3;
        }
        if (n2 == 0) {
            return a.a.h_0.w(nArray.length);
        }
        n3 = a.a.h_0.w(n2);
        int n4 = 0;
        while (n4 < nArray.length) {
            if (d_0.p(nArray[n4][0]) && n3-- == 0) {
                return n4;
            }
            ++n4;
        }
        return 0;
    }

    private static int int_r(int n2) {
        return d_0.p(n2) ? 200 : 50;
    }

    private static boolean boolean_b(c_0 c_02, a a2, long l2) {
        if (a2.aw == null || a2.vS >= a2.aw.length) {
            return false;
        }
        if (l2 < a2.aX) {
            return true;
        }
        String string = a2.aw[a2.vS++];
        d_0.a(c_02, string);
        a2.aX = l2 + d_0.a(string);
        if (a2.vS >= a2.aw.length) {
            a2.aY = a2.aX + 2000L;
        }
        return true;
    }

    private static void void_a(c_0 c_02, a a2, long l2) {
        if (a2.vN == -239) {
            if (a2.vS == 0) {
                d_0.a(c_02, "mu\u1ed1n c\u01b0\u1edbp ng\u1ecdc r\u1ed3ng \u00e0 ?? M\u01a1 \u0111i");
                a2.vS = 1;
                return;
            }
            return;
        }
        if (l2 < a2.aY) {
            return;
        }
        String[] stringArray = c.b(a2.vN, a2.vO);
        if (stringArray.length == 0) {
            a2.aY = Long.MAX_VALUE;
            return;
        }
        String string = stringArray[a.a.h_0.w(stringArray.length)];
        d_0.a(c_02, string);
        a2.aY = l2 + 3000L + (long)a.a.h_0.w(17001);
    }

    private static void a(c_0 c_02, String string) {
        int n2;
        if (string == null || string.length() == 0) {
            return;
        }
        int n3 = -1;
        String string2 = string;
        if (string.charAt(0) == '|' && (n2 = string.indexOf(124, 1)) > 1) {
            try {
                n3 = Integer.parseInt(string.substring(1, n2));
            }
            catch (Exception exception) {}
            string2 = string.substring(n2 + 1);
        }
        if (n3 == -1) {
            c_02.a(string2);
        } else if (n3 == -2) {
            c_0.a_c_0_a().a(string2);
        }
        if (n3 == -1 || n3 == -2) {
            System.out.println(">>>> OFFLINE BOSS CHAT: " + (n3 == -1 ? c_02.var_java_lang_String_h : c_0.a_c_0_a().var_java_lang_String_h) + " -> " + string2);
        }
    }

    private static long a(String string) {
        int n2 = string == null ? 0 : string.length();
        long l2 = (long)n2 * 100L;
        if (l2 < 1000L) {
            l2 = 1000L;
        }
        if (l2 > 2000L) {
            l2 = 2000L;
        }
        return l2;
    }

    private static void fo() {
        Object object;
        d_0.handleRimBoss();
        H h = r_0.a().var_a_a_H_b;
        if (h == null) {
            return;
        }
        d_0.b(h);
        int n2 = am.U.size() - 1;
        while (n2 >= 0) {
            a a2;
            object = (c_0)am.U.elementAt(n2);
            if (!(!d_0.d((c_0)object) || d_0.a(d_0.a_a_d$a_a(((c_0)object).var_int_C), h, vH) && ((c_0)object).var_int_w != 5 && ((c_0)object).var_long_c > 0L && ((c_0)object).var_boolean_k || (a2 = d_0.a_a_d$a_a(((c_0)object).var_int_C)) != null && a2.gm && a2.v == object)) {
                d_0.d(a2);
                if (a2 != null && a2.vN == -1822 && !a2.gp) {
                    d_0.e(a2);
                }
                if (c_0.a_c_0_a().var_a_c_0_a == object) {
                    c_0.a_c_0_a().var_a_c_0_a = null;
                }
                am.U.o(n2);
            }
            --n2;
        }
        if (ServerGameClock.nowMillis() < aT) {
            return;
        }
        n2 = 0;
        while (n2 < vG) {
            object = a[n2];
            if (d_0.a((a)object, h, vH) && d_0.b(((a)object).vK) == null) {
                d_0.c((a)object);
            }
            ++n2;
        }
    }

    private static boolean dh$bossAllowed0(a a2, H h, int n2) {
        block16: {
            block18: {
                block20: {
                    block19: {
                        block17: {
                            if (a2 != null) {
                                boolean bl2 = KKRCombatFix.tournamentBossAllowed(a2.vN, n2);
                                if (!bl2) {
                                    return bl2;
                                }
                            }
                            if (a2 != null && CDRD.isFinalBossId(a2.vN)) {
                                if (n2 != 144) {
                                    return false;
                                }
                                if (!CDRD.bossActorAllowed(a2.vN)) {
                                    return false;
                                }
                                a2.B = CDRD.bossActorHp(a2.vN);
                                a2.vR = CDRD.bossActorDamage(a2.vN);
                                return true;
                            }
                            if (a2 == null) break block16;
                            if (a2.vN != -308) break block17;
                            if (n2 == 111 && a2.vP == 111 && ServerGameClock.nowMillis() >= tauPayPayRespawn) {
                                return true;
                            }
                            break block18;
                        }
                        if (a2.vN != -309) break block16;
                        if (n2 != 47 || a2.vP != 47 || h == null || a2.vM != 1) break block18;
                        if (a2.vL == 9) break block19;
                        if (a2.vL == 10) break block20;
                        break block18;
                    }
                    if (h.yk == 9 && (h.an == 1 || h.an == 2)) {
                        return true;
                    }
                    break block18;
                }
                if (h.yk == 10 && h.an == 1) {
                    return true;
                }
            }
            return false;
        }
        if (a2 != null && (a2.vN == -308 ? n2 == 111 && a2.vP == 111 : a2.vN == -309 && n2 == 47 && a2.vP == 47 && h != null && !(h.yk != 9 ? h.yk != 10 || h.an != 1 : h.an != 1 && h.an != 2))) {
            return true;
        }
        if (a2 != null && a2.vN <= -6200 && a2.vN >= -6217 && a2.vP == n2) {
            return true;
        }
        if (a2 != null && h != null && n2 == 140 && a2.vP == 140 && a2.vN == -20001 && PT.isActive()) {
            return true;
        }
        if (a2 != null && h != null && n2 == 137 && a2.vP == 137 && a2.vN == -10004 && TM.canSpawnTreasureBoss()) {
            return true;
        }
        if (a2 == null || h == null || a2.vP != n2) {
            return false;
        }
        if (a2.gq) {
            return b_0.g(a2.vN, n2);
        }
        if (a2.vT >= 0) {
            int n3 = a2.vT;
            return n3 < var_byte_arr_v.length && var_byte_arr_v[n3] == a2.aN && (a2.aN == 1 || ServerGameClock.nowMillis() >= g[n3]);
        }
        if (a2.vL != h.yk || a2.vM != h.an || !x_0.b(h, a2.vN, a2.vO)) {
            return false;
        }
        int n4 = d_0.s(a2.vN);
        return n4 < 0 || (vI & 1 << n4) == 0;
    }

    private static void b(H h) {
        if (h.yk != 27 || h.an != 3) {
            vI = 0;
            vJ = -1;
            return;
        }
        int n2 = h.ao;
        if (n2 < 0) {
            n2 = 0;
        } else if (n2 > 7) {
            n2 = 7;
        }
        if (vJ < 0 || vJ != n2) {
            vI = n2 == 0 ? 0 : (1 << n2) - 1;
            vJ = n2;
        }
    }

    private static int s(int n2) {
        return n2 <= -102 && n2 >= -108 ? -102 - n2 : -1;
    }

    private static void c(a a2) {
        int n2;
        if (a2.vN == -1822 && !a2.gp) {
            d_0.e(a2);
        }
        if (a2.gq) {
            a2.B = b_0.c();
            a2.vR = b_0.A();
            if (b_0.n(a2.vN)) {
                a2.B /= 10L;
                if (a2.B < 1L) {
                    a2.B = 1L;
                }
                a2.vR /= 10;
                if (a2.vR < 1) {
                    a2.vR = 1;
                }
            }
        }
        if (a2.vP == 137 && a2.vN == -10004 && TM.isActive()) {
            a2.B = TM.treasureBossHp();
            a2.vR = TM.treasureBossDamage();
        }
        c_0 c_02 = new c_0();
        c_02.var_int_y = -20000 - a2.vK;
        c_02.var_int_z = a2.vN;
        c_02.var_int_A = a2.vO;
        c_02.var_int_B = a2.vR;
        c_02.var_int_C = a2.vK;
        c_02.var_boolean_k = true;
        c_02.var_java_lang_String_h = a2.r;
        c_02.var_int_D = a2.vQ;
        c_02.aB = a2.aB;
        c_02.aA = a2.aB;
        c_02.aD = a2.aD;
        c_02.aC = a2.aC;
        c_02.aE = -1;
        c_02.var_long_c = a2.B;
        c_02.var_long_t = a2.B;
        c_02.var_long_d = a2.B;
        c_02.var_long_b = a2.B;
        c_02.var_long_e = a2.B;
        c_02.var_long_f = a2.vR;
        c_02.var_byte_e = (byte)5;
        c_02.var_int_w = 1;
        c_02.var_int_J = 0;
        c_02.var_int_H = 8;
        int n3 = a2.cp;
        if (a2.vT >= 0) {
            n2 = ba.pM;
            int n4 = n3 = n2 > 120 ? n2 / 2 : 60;
            if (n3 < 60) {
                n3 = 60;
            }
            if (n2 > 120 && n3 > n2 - 60) {
                n3 = n2 - 60;
            }
        }
        n2 = d_0.t(n3);
        if (a2.vN == -10004) {
            n2 = 384;
        } else if (a2.vN == -10006 || a2.vN == -10007 || a2.vN == -10008 || a2.vN == -10009 || a2.vN == -100010 || a2.vN == -100011 || a2.vN == -100012) {
            n2 = 312;
        }
        if (CDRD.isFinalBossId(a2.vN)) {
            n2 = CDRD.bossActorY(a2.vN);
        }
        c_02.var_int_p = n3;
        c_02.var_int_q = n2;
        c_02.var_int_g = c_02.var_int_p;
        c_02.var_int_h = c_02.var_int_q;
        c_02.var_int_x = (byte)(c_0.a_c_0_a().var_int_p >= c_02.var_int_p ? 1 : -1);
        c_02.var_boolean_f = true;
        a2.aW = 0L;
        int n5 = 0;
        while (n5 < a2.h.length) {
            a2.h[n5] = 0L;
            ++n5;
        }
        a2.aw = c.a(a2.vN, a2.vO);
        a2.vS = 0;
        a2.aX = ServerGameClock.nowMillis() + 700L;
        a2.aY = a2.aw.length == 0 ? ServerGameClock.nowMillis() + (a2.gq ? 5000L : 2500L) : Long.MAX_VALUE;
        a2.gm = false;
        a2.v = null;
        a2.gr = a2.vN != -10005 && a2.vN != -10004;
        a2.bc = 0L;
        a2.bd = 0L;
        if (a2.gp) {
            c_02.var_long_c = 1L;
            c_02.var_long_t = 1L;
            c_02.var_byte_e = 0;
            c_02.var_boolean_w = true;
        }
        c_0 c_03 = c_02;
        KKRCombatFix.prepareNativeTournamentBoss(c_03);
        GokuUiBossBridge.onNativeSpawn(c_02);
        am.U.b(c_03);
        if (a2.vN == -82282) {
            d_0.b(a2, c_02);
        }
        System.out.println(">>>> OFFLINE BOSS NATIVE: " + a2.r + " id=" + a2.vN + " level=" + a2.vO + " map=" + a2.vP + " hp=" + a2.B + " baseDamage=" + a2.vR + " zone=0");
    }

    private static void b(a a2, c_0 c_02) {
        d_0.d(a2);
        c_0 c_03 = new c_0();
        c_03.var_int_y = -30000 - a2.vK;
        c_03.var_java_lang_String_h = "$\u0110\u1ec7 t\u1eed";
        c_03.var_int_D = a2.aO;
        byte by2 = a2.aO;
        if (by2 == 0) {
            c_03.aB = 285;
            c_03.aD = 286;
            c_03.aC = 287;
        } else if (by2 == 1) {
            c_03.aB = 288;
            c_03.aD = 289;
            c_03.aC = 290;
        } else {
            c_03.aB = 282;
            c_03.aD = 283;
            c_03.aC = 284;
        }
        c_03.aA = c_03.aB;
        c_03.aE = -1;
        c_03.var_long_c = c_03.var_long_d = (long)a2.vU;
        c_03.var_long_b = c_03.var_long_e = (long)a2.vV;
        c_03.var_long_f = a2.vW;
        c_03.var_byte_e = 0;
        c_03.var_int_w = 1;
        c_03.var_int_H = 4;
        c_03.var_int_J = 1;
        c_03.var_byte_b = 0;
        c_03.var_boolean_f = true;
        c_03.var_int_p = c_02.var_int_p + (c_02.var_int_x == 1 ? -50 : 50);
        c_03.var_int_q = c_02.var_int_q;
        c_03.var_int_g = c_03.var_int_p;
        c_03.var_int_h = c_03.var_int_q;
        a2.w = c_03;
        a2.aZ = 0L;
        am.U.b(c_03);
        System.out.println(">>>> OFFLINE BOSS PET: master=" + a2.r + " gender=" + by2 + " zone=0");
    }

    private static void void_b(c_0 c_02, a a2, long l2) {
        int n2;
        c_0 c_03 = a2.w;
        if (a2.vN != -82282 || c_03 == null || c_03.var_int_w == 5) {
            return;
        }
        int n3 = c_03.var_int_p - c_02.var_int_p;
        if (n3 < 0) {
            n3 = -n3;
        }
        if ((n2 = c_03.var_int_q - c_02.var_int_q) < 0) {
            n2 = -n2;
        }
        if ((n3 >= 60 || n2 > 40) && l2 >= a2.aZ + 250L) {
            a2.aZ = l2;
            int n4 = c_03.var_int_p < c_02.var_int_p ? c_02.var_int_p - 50 : c_02.var_int_p + 50;
            c_03.var_int_x = (byte)(c_02.var_int_p >= c_03.var_int_p ? 1 : -1);
            c_03.b(n4, c_02.var_int_q, 0);
        }
    }

    private static void d(a a2) {
        if (a2 == null || a2.w == null) {
            return;
        }
        c_0 c_02 = a2.w;
        if (c_0.a_c_0_a().var_a_c_0_a == c_02) {
            c_0.a_c_0_a().var_a_c_0_a = null;
        }
        int n2 = am.U.size() - 1;
        while (n2 >= 0) {
            if (am.U.elementAt(n2) == c_02) {
                am.U.o(n2);
            }
            --n2;
        }
        a2.w = null;
    }

    private static int t(int n2) {
        try {
            int n3 = ba.aA;
            int n4 = ba.pN - n3;
            int n5 = n3;
            while (n5 <= n4) {
                if ((ba.h(n2, n5) & 2) == 2) {
                    return ba.o(n5);
                }
                n5 += n3;
            }
        }
        catch (Exception exception) {}
        c_0 c_02 = c_0.a_c_0_a();
        return c_02 == null ? 336 : c_02.var_int_q;
    }

    public static boolean a(int n2, long l2, boolean bl2) {
        return d_0.a(n2, TauPayPayTraining.onPlayerHit(n2, l2), bl2, (byte)1, -1);
    }

    public static boolean a(int n2, long l2, boolean bl2, int n3) {
        long l3 = TauPayPayTraining.onPlayerHit(n2, l2);
        if (OfflineFlag.handlePvpHit(n2, l3, bl2, n3)) {
            return true;
        }
        return d_0.a(n2, l3, bl2, (byte)1, n3);
    }

    public static boolean b(int n2, long l2, boolean bl2) {
        return d_0.a(n2, l2, bl2, (byte)2, -1);
    }

    public static boolean a(int n2, long l2) {
        return d_0.a(n2, l2 / 2L, false, (byte)3, -1);
    }

    private static boolean a(int n2, long l2, boolean bl2, byte by2, int n3) {
        boolean bl3;
        Object object;
        a a2;
        boolean bl4;
        c_0 c_02 = d_0.c(n2);
        if (c_02 != null) {
            if (SuperLeagueCombat.isSuperLeagueActor(c_02)) {
                l2 = SuperLeagueBotSpecial.adjustIncoming(c_02, l2);
            } else if (KKRTierCup.isTournamentActor(c_02)) {
                l2 = TierCupNativeBotSpecial.adjustIncoming(c_02, l2);
            }
        }
        if (NamekSquadWorldChain.dormantOrFuture(c_02)) {
            return true;
        }
        if (!SuperLeagueCombat.isSuperLeagueActor(c_02) && !KKRTierCup.isTournamentActor(c_02)) {
            l2 = KarinStoryQuest.reduceIncoming(c_02, l2);
        }
        l2 = EgoIntroDamageMux.adjustIncomingDamage(CDRDAI.adjustIncomingDamage(l2, c_02), c_02);
        if (c_02 == null) {
            return false;
        }
        if (!c_02.var_boolean_k || c_02.var_int_w == 5 || c_02.var_long_c <= 0L) {
            return true;
        }
        boolean bl5 = bl4 = by2 != 3 && f_0.ai();
        if (bl4) {
            l2 = c_02.var_long_c;
        }
        if (d_0.yr$damageKkr(a2 = d_0.a_a_d$a_a(c_02.var_int_C), c_02, l2, bl2, by2, bl4)) {
            return true;
        }
        if (a2 != null) {
            int n4 = a2.vN;
            PlantInvasionQuest.onBossHit(n4);
            if (ChilledLock.blockEncounterDamage(n4)) {
                return true;
            }
        }
        if (a2 != null && a2.gp) {
            return true;
        }
        if (a2 != null && by2 != 3) {
            a2.aM = by2;
            if (by2 == 1 && (object = r_0.a().var_a_a_H_b) != null && ((H)object).gI) {
                a2.gl = true;
            }
        }
        if (by2 != 3) {
            d_0.a(a2, c_02);
        }
        if (a2 != null && a2.gq && !bl4 && b_0.a(a2.vN, by2)) {
            c_02.var_long_k = 0L;
            c_02.var_boolean_n = false;
            c_02.a("X\u00ed h\u1ee5t");
            c_02.a(0L, 0L, false, false);
            BossStateDamageBridge.onActorDamaged(c_02);
            System.out.println(">>>> OFFLINE BOSS CHAT: " + c_02.var_java_lang_String_h + " -> X\u00ed h\u1ee5t");
            return true;
        }
        if (a2 != null && a2.gq && !bl4) {
            l2 = b_0.a(a2.vN, l2, by2, n3);
        }
        if (a2 != null && a2.gq && !bl4 && b_0.a(a2.vN, c_02.var_long_c, c_02.var_long_d)) {
            b_0.fk();
            c_02.var_long_k = 0L;
            c_02.var_boolean_n = false;
            c_02.a(0L, 0L, false, false);
            BossStateDamageBridge.onActorDamaged(c_02);
            return true;
        }
        if (a2 != null && a2.vT >= 0 && !bl4 && by2 != 3) {
            d_0.d(a2, c_02);
            if (a2.vN == -1822) {
                if (n3 == 1 || n3 == 3 || n3 == 5 || n3 == 17) {
                    l2 = 1L;
                    if (by2 == 1 && (object = c_0.a_c_0_a()) != null) {
                        ((c_0)object).a("Tr\u1eddi \u01a1i, ch\u01b0\u1edfng ho\u00e0n to\u00e0n v\u00f4 hi\u1ec7u l\u1ef1c v\u1edbi h\u1eafn..");
                    }
                } else if (n3 != 10 && n3 != 11 && n3 != 14) {
                    long l3 = c_02.var_long_d / 100L;
                    if (l3 < 1L) {
                        l3 = 1L;
                    }
                    if (l2 > l3) {
                        l2 = l3;
                    }
                }
            }
        }
        if (l2 < 0L) {
            l2 = 0L;
        }
        if (a2 != null && a2.vN == -1822 && l2 >= c_02.var_long_c) {
            long l4 = c_02.var_long_c > 1L ? c_02.var_long_c - 1L : 0L;
            c_02.var_boolean_n = false;
            c_02.var_long_k = l4;
            if (l4 > 0L) {
                c_02.a(l4, 0L, bl2, bl2);
                BossStateDamageBridge.onActorDamaged(c_02);
            }
            d_0.c(a2, c_02);
            return true;
        }
        c_02.var_boolean_n = bl3 = l2 >= c_02.var_long_c;
        c_02.var_long_k = l2;
        c_02.a(l2, 0L, bl2, bl2);
        BossStateDamageBridge.onActorDamaged(c_02);
        if (bl3) {
            if (a2 != null) {
                a2.gl = false;
            }
            d_0.h(c_02);
        }
        return true;
    }

    private static void c(a a2, c_0 c_02) {
        long l2 = ServerGameClock.nowMillis();
        a2.gp = true;
        a2.bb = l2 + 30000L;
        a2.gn = false;
        a2.ba = 0L;
        c_02.var_long_c = 1L;
        c_02.var_long_t = 1L;
        c_02.var_byte_e = 0;
        c_02.var_a_c_0_a = null;
        c_02.var_a_c_0_arr_b = null;
        c_02.var_boolean_w = true;
        d_0.g[a2.vT] = l2 + 600000L;
        System.out.println(">>>> OFFLINE BROLY: charging transform map=" + a2.vP + " delay=30s");
    }

    private static void b(long l2) {
        int n2 = 0;
        while (n2 < vG) {
            a a2 = a[n2];
            if (a2 != null && a2.vN == -1822 && a2.gp && l2 >= a2.bb) {
                a2.gp = false;
                a2.bb = 0L;
                c_0 c_02 = d_0.b(a2.vK);
                if (c_02 != null) {
                    c_02.var_boolean_w = false;
                    c_02.var_boolean_k = false;
                    c_02.var_a_c_0_a = null;
                    c_02.var_a_c_0_arr_b = null;
                }
                d_0.var_byte_arr_v[a2.vT] = 1;
                a a3 = d_0.a(a2.vT, (byte)1);
                if (a3 != null) {
                    a3.gl = a2.gl;
                }
                a2.gl = false;
                d_0.b(a3);
                aT = l2 + 100L;
                System.out.println(">>>> OFFLINE BROLY: transformed to Super Broly map=" + a2.vP);
            }
            ++n2;
        }
    }

    private static void d(a a2, c_0 c_02) {
        int n2;
        int n3 = n2 = a2.vN == -1822 ? 10 : 30;
        if (a.a.h_0.w(n2) != 0) {
            return;
        }
        long l2 = c_02.var_long_d;
        int n4 = a2.vN == -1822 ? d_0.i(10, 100) : d_0.i(80, 100);
        long l3 = l2 + l2 / (long)n4;
        if (l3 > 16070777L) {
            l3 = 16070777L;
        }
        c_02.var_long_d = l3;
        c_02.var_long_e = l3;
        a2.B = l3;
        a2.vR = (int)(l3 / 10L);
        if (a2.vR < 1) {
            a2.vR = 1;
        }
        c_02.var_long_f = a2.vR;
        c_02.var_int_B = a2.vR;
    }

    public static void oz$bossDead0(c_0 c_02) {
        WhisLadder.onDeadAndEgo(c_02);
        BadgeSystem.onBossDead(c_02);
        WorldBossDeathBridge.onBossDead(c_02);
        BlackRoseBoss.onAnyBossDead(c_02);
        WorldBossBalance.resetDefense(c_02);
        c_0 c_03 = c_02;
        if (GalaxyWarriorChain.onDeadAfter(NamekSquadWorldChain.onDeadOrOther(c_03), c_03)) {
            d_0.e(d_0.a_a_d$a_a(c_02.var_int_C), c_02);
            return;
        }
        Buff2BossDrop.onBossDead(c_02);
        if (CC.onDead(c_02)) {
            d_0.e(d_0.a_a_d$a_a(c_02.var_int_C), c_02);
            return;
        }
        if (ChilledLock.onDead(c_02)) {
            d_0.e(d_0.a_a_d$a_a(c_02.var_int_C), c_02);
            return;
        }
        if (BG.onDead(c_02)) {
            d_0.e(d_0.a_a_d$a_a(c_02.var_int_C), c_02);
            return;
        }
        if (GC.onDead(c_02)) {
            d_0.e(d_0.a_a_d$a_a(c_02.var_int_C), c_02);
            return;
        }
        if (CR.onDead(c_02)) {
            d_0.e(d_0.a_a_d$a_a(c_02.var_int_C), c_02);
            return;
        }
        if (c_02 != null && c_02.var_int_z == -20001) {
            PT.onCloneKilled(c_02);
            d_0.stopPotageClone();
            return;
        }
        if (!d_0.d(c_02) || !c_02.var_boolean_k) {
            return;
        }
        int n2 = c_02.var_int_z;
        int n3 = c_02.var_int_A;
        int n4 = d_0.s(n2);
        if (n4 >= 0) {
            vI |= 1 << n4;
        }
        a a2 = d_0.a_a_d$a_a(c_02.var_int_C);
        String[] stringArray = c.c(n2, n3);
        if (a2 != null && stringArray.length > 0) {
            a2.gm = true;
            a2.v = c_02;
            a2.aw = stringArray;
            a2.vS = 0;
            a2.aX = ServerGameClock.nowMillis();
            c_02.var_a_c_0_a = null;
            c_02.var_a_c_0_arr_b = null;
        } else {
            d_0.e(a2, c_02);
        }
    }

    private static void c(long l2) {
        int n2 = 0;
        while (n2 < vG) {
            a a2 = a[n2];
            if (a2 != null && a2.gm) {
                c_0 c_02 = a2.v;
                if (c_02 == null) {
                    d_0.e(a2, null);
                } else if (a2.vS < a2.aw.length) {
                    if (l2 >= a2.aX) {
                        String string = a2.aw[a2.vS++];
                        d_0.a(c_02, string);
                        a2.aX = l2 + d_0.a(string);
                    }
                } else if (l2 >= a2.aX) {
                    d_0.rimDropAndFinish(a2, c_02);
                }
            }
            ++n2;
        }
    }

    private static void fp() {
        int n2 = 0;
        while (n2 < vG) {
            a a2 = a[n2];
            if (a2 != null && a2.gm) {
                d_0.e(a2, a2.v);
            }
            ++n2;
        }
    }

    private static void e(a a2, c_0 c_02) {
        if (a2 != null && a2.vN == -308) {
            tauPayPayRespawn = ServerGameClock.nowMillis() + 60000L;
        }
        if (a2 == null) {
            return;
        }
        a2.gm = false;
        a2.v = null;
        a2.gl = false;
        if (c_02 != null) {
            c_02.var_boolean_k = false;
        }
        d_0.d(a2);
        long l2 = ServerGameClock.nowMillis();
        aT = l2 + 700L;
        if (CC.isCooler(a2.vN)) {
            return;
        }
        if (GC.isGold(a2.vN)) {
            return;
        }
        if (CR.isCooler(a2.vN)) {
            return;
        }
        if (BG.isBoss(a2.vN)) {
            return;
        }
        if (ChilledLock.isBoss(a2.vN)) {
            return;
        }
        if (a2.vT >= 0) {
            int n2 = a2.vT;
            if (a2.vN == -1822) {
                d_0.var_byte_arr_v[n2] = 1;
                d_0.g[n2] = l2 + 600000L;
                a a3 = d_0.a(n2, (byte)1);
                d_0.b(a3);
            } else {
                H h = r_0.a().var_a_a_H_b;
                if (h != null && !h.gN) {
                    l.an();
                }
                d_0.var_byte_arr_v[n2] = 0;
                a a4 = d_0.a(n2, (byte)0);
                d_0.b(a4);
            }
            return;
        }
        if (a2.gq) {
            b_0.aj(a2.vN);
            return;
        }
        x_0.z(a2.vN, a2.vO);
        if (a2.vN == -309) {
            KarinStoryQuest.afterTauKilled();
        }
        H h = r_0.a().var_a_a_H_b;
        if (d_0.s(a2.vN) >= 0 && h != null && h.yk == 27 && h.an == 3) {
            vJ = h.ao;
        }
    }

    private static a a(int n2, byte by2) {
        int n3 = 0;
        while (n3 < vG) {
            a a2 = a[n3];
            if (a2 != null && a2.vT == n2 && a2.aN == by2) {
                return a2;
            }
            ++n3;
        }
        return null;
    }

    static boolean ae() {
        int n2 = 0;
        while (n2 < vG) {
            a a2 = a[n2];
            if (a2 != null && a2.gl) {
                c_0 c_02 = d_0.b(a2.vK);
                if (a2.gp || c_02 != null && d_0.c(c_02)) {
                    return true;
                }
            }
            ++n2;
        }
        return false;
    }

    static void fq() {
        int n2 = 0;
        while (n2 < vG) {
            if (a[n2] != null) {
                d_0.a[n2].gl = false;
            }
            ++n2;
        }
    }

    public static boolean c(c_0 c_02) {
        return d_0.d(c_02) && c_02.var_boolean_k && c_02.var_int_w != 5 && c_02.var_long_c > 0L;
    }

    public static boolean af() {
        int n2 = 0;
        while (n2 < am.U.size()) {
            a a2;
            c_0 c_02 = (c_0)am.U.elementAt(n2);
            if (d_0.c(c_02) && (a2 = d_0.a_a_d$a_a(c_02.var_int_C)) != null && a2.gq) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    public static boolean q(int n2) {
        int n3 = 0;
        while (n3 < am.U.size()) {
            c_0 c_02 = (c_0)am.U.elementAt(n3);
            if (d_0.c(c_02) && c_02.var_int_z == n2) {
                return true;
            }
            ++n3;
        }
        return false;
    }

    public static c_0 a(int n2, int n3, int n4) {
        c_0 c_02 = null;
        long l2 = (long)n4 * (long)n4 + 1L;
        int n5 = 0;
        while (n5 < am.U.size()) {
            long l3;
            long l4;
            long l5;
            c_0 c_03 = (c_0)am.U.elementAt(n5);
            if (d_0.c(c_03) && (l5 = (l4 = (long)c_03.var_int_p - (long)n2) * l4 + (l3 = (long)c_03.var_int_q - (long)n3) * l3) <= l2) {
                l2 = l5;
                c_02 = c_03;
            }
            ++n5;
        }
        return c_02;
    }

    public static void i(c_0 c_02) {
        if (!d_0.c(c_02)) {
            return;
        }
        a a2 = d_0.a_a_d$a_a(c_02.var_int_C);
        if (a2 != null) {
            a2.aM = (byte)2;
        }
    }

    private static c_0 a(a a2, c_0 c_02, c_0 c_03, long l2) {
        boolean bl2;
        if (KKR23Exact.isTournamentBossId(a2.vN)) {
            return KKR23Exact.tournamentTarget(c_03);
        }
        if (a2.vN == -20001 && KKRSuperLeagueExact.isRuntimeActive() && c_03 != null) {
            a2.aM = 1;
            return c_03;
        }
        c_0 c_04 = l.f();
        boolean bl3 = c_04 != null && !l.boolean_a(l2);
        boolean bl4 = bl2 = c_03 != null && c_03.var_long_c > 0L && c_03.var_int_w != 5 && !a.a.x.boolean_c(r_0.a().var_a_a_H_b, l2);
        if (a2.aM == 2 && bl3) {
            return c_04;
        }
        if (a2.aM == 1 && bl2) {
            return c_03;
        }
        a2.aM = 0;
        if (!bl3) {
            return bl2 ? c_03 : null;
        }
        if (!bl2) {
            a2.aM = (byte)2;
            return c_04;
        }
        long l3 = (long)(c_04.var_int_p - c_02.var_int_p) * (long)(c_04.var_int_p - c_02.var_int_p) + (long)(c_04.var_int_q - c_02.var_int_q) * (long)(c_04.var_int_q - c_02.var_int_q);
        long l4 = (long)(c_03.var_int_p - c_02.var_int_p) * (long)(c_03.var_int_p - c_02.var_int_p) + (long)(c_03.var_int_q - c_02.var_int_q) * (long)(c_03.var_int_q - c_02.var_int_q);
        if (l3 < l4) {
            a2.aM = (byte)2;
            return c_04;
        }
        a2.aM = 1;
        return c_03;
    }

    private static void a(c_0 c_02, a a2, c_0 c_03, int[] nArray) {
        c_02.var_a_c_0_a = c_03;
        c_02.var_a_c_0_arr_b = new c_0[]{c_03};
        d_0.b(c_02, nArray[0], nArray[1]);
        int n2 = nArray[3];
        long l2 = (long)a2.vR * (long)n2 / 100L;
        l2 = p_0.skill$chocolateCharDamage(c_02, l2);
        l2 = l2 * (long)(95 + a.a.h_0.w(11)) / 100L;
        if (l2 < 1L) {
            l2 = 1L;
        }
        int n3 = a2.vN;
        long l3 = EgoIntroDamageMux.adjustOutgoingDamage(WorldBossBalance.adjustDamage(ChilledLock.adjustDamage(a2.vN, l2), a2.vN, c_03), a2.vN);
        l2 = GalaxyWarriorChain.adjustDamage(NamekSquadWorldChain.adjustDamageCombined(l3, n3), n3);
        l.b(null, l2);
        if (l.f() == null) {
            c_02.var_a_c_0_a = null;
            c_02.var_a_c_0_arr_b = null;
            a2.aM = 0;
        }
    }

    private static void b(c_0 c_02, a a2, c_0 c_03, int[] nArray) {
        boolean bl2;
        long l2;
        long l3;
        l.l(c_02);
        c_02.var_a_c_0_a = c_03;
        c_02.var_a_c_0_arr_b = new c_0[]{c_03};
        d_0.b(c_02, nArray[0], nArray[1]);
        boolean bl3 = d_0.p(nArray[0]);
        if (!bl3 && (l3 = (long)c_03.var_int_p - (long)c_02.var_int_p) * l3 + (l2 = (long)c_03.var_int_q - (long)c_02.var_int_q) * l2 > 2500L) {
            c_03.var_long_k = 0L;
            c_03.var_boolean_n = false;
            c_03.a(0L, 0L, false, false);
            return;
        }
        int n2 = nArray[3];
        if (a.a.h_0.aj()) {
            if (bl3) {
                c_03.var_long_k = 0L;
                c_03.var_boolean_n = false;
            }
            return;
        }
        H h = r_0.a().var_a_a_H_b;
        l2 = (long)a2.vR * (long)n2 / 100L;
        l2 = p_0.skill$chocolateCharDamage(c_02, l2);
        l2 = GC.adjustDamage(a2.vN, l2, c_03);
        l2 = BG.adjustDamage(a2.vN, l2);
        int n3 = a2.vN;
        long l4 = EgoIntroDamageMux.adjustOutgoingDamage(WorldBossBalance.adjustDamage(ChilledLock.adjustDamage(a2.vN, l2), a2.vN, c_03), a2.vN);
        l2 = GalaxyWarriorChain.adjustDamage(NamekSquadWorldChain.adjustDamageCombined(l4, n3), n3);
        if (bl3 && a.a.x.boolean_b(h, l2)) {
            c_03.var_long_k = 0L;
            c_03.var_boolean_n = false;
            return;
        }
        if (KakarotSetBonus.dodgeForTarget(h, c_03)) {
            c_03.var_long_k = 0L;
            c_03.var_boolean_n = false;
            if (!bl3) {
                c_03.a(0L, 0L, false, false);
            }
            return;
        }
        l2 = a.a.x.long_b(h, l2) - c_03.var_long_g;
        if ((l2 = a.a.x.long_e(h, l2)) < 1L) {
            l2 = 1L;
        }
        l2 = l2 * (long)(95 + a.a.h_0.w(11)) / 100L;
        l2 = p_0.d(l2);
        if (f_0.ah()) {
            if (bl3) {
                c_03.var_long_k = 0L;
                c_03.var_boolean_n = false;
            }
            return;
        }
        long l5 = l2 > c_03.var_long_c ? c_03.var_long_c : l2;
        c_03.var_boolean_n = bl2 = l2 >= c_03.var_long_c;
        c_03.var_long_k = l2;
        if (!bl3) {
            long l6 = c_03.var_long_c;
            c_03.a(l2, 0L, false, false);
            KarinStoryQuest.onTauDamagedPlayer(a2.vN, l6 - c_03.var_long_c);
            if (h != null) {
                h.xF = c_03.var_long_c > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)c_03.var_long_c;
            }
        }
        long l7 = NappaSetBonus.reflectionForTarget(h, c_03, l5);
        KarinStoryQuest.onTauDamagedPlayer(a2.vN, l7);
        if (l7 > 0L && d_0.a(c_02.var_int_y, l7, false)) {
            a.a.x.w(c_02.var_int_p, c_02.var_int_q);
        }
        if (!bl3 && c_03.var_long_c <= 0L) {
            c_02.var_a_c_0_a = null;
            c_02.var_a_c_0_arr_b = null;
            if (a2.vN == -1822) {
                d_0.e(a2);
            }
            a.a.h_0.j(c_03);
        }
    }

    public static void b(c_0 c_02, int n2, int n3) {
        try {
            bo_0[] bo_0Array = am.var_a_bo_0_arr_a;
            int n4 = d_0.j(n2, n3);
            if (bo_0Array == null || n4 < 0 || n4 >= bo_0Array.length || bo_0Array[n4] == null) {
                return;
            }
            if (c_02.var_a_bT_a != null) {
                c_02.a(c_02.var_int_p, c_02.var_int_q, 10);
                c_02.var_int_p = c_02.var_a_bT_a.uf;
                c_02.var_int_q = c_02.var_a_bT_a.ug;
            }
            int n5 = (ba.h(c_02.var_int_p, c_02.var_int_q) & 2) == 2 ? 0 : 1;
            c_02.var_int_X = n2;
            c_02.void_a(bo_0Array[n4], n5);
        }
        catch (Exception exception) {}
    }

    private static int j(int n2, int n3) {
        bH[] bHArray = am.var_a_bH_arr_a;
        if (bHArray != null) {
            int n4 = 0;
            while (n4 < bHArray.length) {
                bH bH2 = bHArray[n4];
                if (bH2 != null && bH2.a != null) {
                    int n5 = 0;
                    while (n5 < bH2.a.length) {
                        W w = bH2.a[n5];
                        if (w != null && w.K == n2 && w.b != null) {
                            int n6 = 0;
                            while (n6 < w.b.length) {
                                aK aK2 = w.b[n6];
                                if (aK2 != null && aK2.og == n3) {
                                    return aK2.Q;
                                }
                                ++n6;
                            }
                        }
                        ++n5;
                    }
                }
                ++n4;
            }
        }
        return n2;
    }

    private static void e(a a2) {
        if (a2 == null) {
            return;
        }
        a2.gn = false;
        a2.ba = 0L;
        a2.go = false;
    }

    public static boolean boolean_r(int n2) {
        d_0.fm();
        H h = r_0.a().var_a_a_H_b;
        a a2 = null;
        int n3 = 0;
        while (n3 < vG) {
            a a3 = a[n3];
            if (a3.vN == n2 && h != null && a3.vL == h.yk && a3.vM == h.an) {
                a2 = a3;
                break;
            }
            ++n3;
        }
        if (a2 == null) {
            e_0.B("Ch\u1ebft r\u1ed3i ba...");
            return true;
        }
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null) {
            h.bS = c_02.var_long_l;
        }
        if (h.bS < 50000000L) {
            e_0.B("Kh\u00f4ng \u0111\u1ee7 v\u00e0ng, c\u00f2n thi\u1ebfu " + (50000000L - h.bS) + " v\u00e0ng");
            return true;
        }
        h.bS -= 50000000L;
        if (c_02 != null) {
            c_02.var_long_l = h.bS;
            c_02.var_java_lang_String_e = String.valueOf(h.bS);
        }
        aa.d(a2.vP, a2.cp, 336);
        return true;
    }

    public static boolean ag() {
        d_0.fm();
        H h = r_0.a().var_a_a_H_b;
        a a2 = d_0.a(h);
        if (a2 == null) {
            e_0.B("B\u01b0\u1edbc nhi\u1ec7m v\u1ee5 hi\u1ec7n t\u1ea1i kh\u00f4ng y\u00eau c\u1ea7u ti\u00eau di\u1ec7t boss");
            return true;
        }
        e_0.B("\u0110ang \u0111\u1ebfn ch\u1ed7 " + a2.r);
        aa.d(a2.vP, a2.cp, 336);
        return true;
    }

    private static a a(H h) {
        if (h == null) {
            return null;
        }
        d_0.b(h);
        int n2 = 0;
        while (n2 < vG) {
            int n3;
            a a2 = a[n2];
            if (a2.vL == h.yk && a2.vM == h.an && ((n3 = d_0.s(a2.vN)) < 0 || (vI & 1 << n3) == 0)) {
                return a2;
            }
            ++n2;
        }
        return null;
    }

    public static int u(int n2) {
        d_0.fm();
        H h = r_0.a().var_a_a_H_b;
        int n3 = 0;
        while (n3 < vG) {
            a a2 = a[n3];
            if (a2.vN == n2 && h != null && a2.vL == h.yk && a2.vM == h.an) {
                return a2.vP;
            }
            ++n3;
        }
        return -1;
    }

    public static boolean d(c_0 c_02) {
        return c_02 != null && c_02.var_int_z != 0 && c_02.var_int_C >= 0;
    }

    private static c_0 b(int n2) {
        int n3 = 0;
        while (n3 < am.U.size()) {
            c_0 c_02 = (c_0)am.U.elementAt(n3);
            if (c_02 != null && c_02.var_int_C == n2) {
                return c_02;
            }
            ++n3;
        }
        return null;
    }

    private static c_0 c(int n2) {
        int n3 = 0;
        while (n3 < am.U.size()) {
            c_0 c_02 = (c_0)am.U.elementAt(n3);
            if (c_02 != null && c_02.var_int_y == n2) {
                c_0 c_03 = c_02;
                if (KKRTierCup.isTournamentActor(c_03)) {
                    return c_02;
                }
                if (SuperLeagueCombat.isSuperLeagueActor(c_03)) {
                    return c_02;
                }
                if (KarinLadder.isActiveChallengeEntity(c_03)) {
                    return c_02;
                }
                if (d_0.d(c_03)) {
                    return c_02;
                }
            }
            ++n3;
        }
        return null;
    }

    private static a a_a_d$a_a(int n2) {
        return n2 >= 0 && n2 < vG ? a[n2] : null;
    }

    private static int int_a(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    public static boolean c(m m2) {
        return false;
    }

    public static boolean d(m m2) {
        return true;
    }

    public static int a(m m2) {
        return 0;
    }

    public static long a(m m2, long l2) {
        return l2;
    }

    public static boolean e(m m2) {
        return false;
    }

    static void f(a a2) {
        d_0.a(a2);
    }

    private static void handleRimBoss() {
        O o = am.U;
        if (o != null) {
            for (int i = 0; i < o.size(); ++i) {
                c_0 c_02 = (c_0)o.elementAt(i);
                if (c_02 == null || c_02.var_int_C != -239) continue;
                if (c_02.var_long_c <= 0L) {
                    RimReward.process(d_0.a_a_d$a_a(37));
                    continue;
                }
                c_02.var_boolean_k = true;
            }
        }
    }

    private static void rimDropAndFinish(a a2, c_0 c_02) {
        int n2 = c_02.var_int_z;
        int n3 = n2 ^ 0xFFFFFF11;
        int n4 = -((-n3 | n3) >>> 31 ^ 1);
        m m2 = new m();
        m2.cp = c_02.var_int_p;
        m2.cq = c_02.var_int_q;
        m2.cI = 5;
        a.a.h_0.a(m2, 14 + a.a.h_0.w(7) & n4 | ~n4, 1);
        int n5 = w_0.rollDropMask(100, 10);
        int n6 = n4 & n5;
        a.a.h_0.a(m2, 651 + a.a.h_0.w(3) * 2 & n6 | ~n6, 1);
        d_0.e(a2, c_02);
    }

    private static void h(c_0 c_02) {
        RoamingMiniBadge.onDead(c_02);
        RoamingMiniBoss.onDead(c_02);
        if (NamekSquadWorldChain.dormantOrFuture(c_02)) {
            c_02.var_long_c = c_02.var_long_d;
            c_02.var_boolean_k = true;
            return;
        }
        String string = c_02.var_java_lang_String_h;
        int n2 = c_02.var_int_p;
        int n3 = c_02.var_int_q;
        d_0.tm$bossDead(c_02);
        TM.onBossKilled(string, n2, n3);
    }

    public static boolean startPotageClone() {
        c_0 c_02;
        d_0.fm();
        H h = r_0.a().var_a_a_H_b;
        if (h != null && (c_02 = c_0.a_c_0_a()) != null) {
            for (int i = 0; i < vG; ++i) {
                a a2 = a[i];
                if (a2 == null || a2.vN != -20001) {
                    continue;
                }
                a2.aB = DH23.head(c_02);
                a2.aD = DH23.body(c_02);
                a2.aC = DH23.leg(c_02);
                a2.F = DH23.skills();
                long l2 = c_02.var_long_d;
                if (l2 <= 0L) {
                    l2 = c_02.var_long_c;
                }
                if (l2 < 1L) {
                    l2 = 1L;
                }
                a2.B = l2;
                long l3 = c_02.var_long_f;
                if (l3 < 1L) {
                    l3 = 1L;
                }
                if (l3 > Integer.MAX_VALUE) {
                    l3 = Integer.MAX_VALUE;
                }
                a2.vR = (int)l3;
                a2.cp = c_02.var_int_p + 180;
                d_0.c(a2);
                c_0 c_03 = d_0.b(a2.vK);
                if (c_03 == null) break;
                c_03.var_java_lang_String_h = "B\u1ea3n sao";
                return true;
            }
        }
        return false;
    }

    public static void stopPotageClone() {
        d_0.fm();
        for (int i = 0; i < vG; ++i) {
            a a2 = a[i];
            if (a2 == null || a2.vN != -20001) {
                continue;
            }
            c_0 c_02 = d_0.b(a2.vK);
            if (c_02 != null) {
                c_02.var_boolean_k = false;
                c_02.var_long_c = 0L;
            }
            a2.gm = false;
            a2.v = null;
            a2.gl = false;
            break;
        }
    }

    public static void d() {
        DH23.tick();
        if (!DH23.pauseBossAI()) {
            d_0.d0();
        }
    }

    private static void tm$bossDead(c_0 c_02) {
        CDRD.onBossActorDead(c_02);
        YardratLogic.onBossDead(c_02);
        DT.noteCampBossDefeated(KKRBridge.charBossId(c_02));
        DH23.onBossDeadRouter(c_02);
        KKRBDKB.onAnyBossDead(c_02);
    }

    private static boolean oz$bossAllowed0(a a2, H h, int n2) {
        if (a2 != null && a2.vN == -30119) {
            return GokuUiBossBridge.allowed(n2);
        }
        if (a2 != null && a2.vN == -30118) {
            return GohanBeastWorldBoss.allowed(-30118, n2) == 1;
        }
        if (a2 != null) {
            if (a2.vN == -29999) {
                int n3 = n2;
                int n4 = d_0.futureChainId(a2);
                boolean bl2 = false;
                return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl2, n4, n3), n4, n3);
            }
            if (a2.r != null) {
                if ("SI\u00caU TH\u1ea6N XAIYAN".equalsIgnoreCase(a2.r)) {
                    int n5 = n2;
                    int n6 = d_0.futureChainId(a2);
                    boolean bl3 = false;
                    return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl3, n6, n5), n6, n5);
                }
                if ("SI\u00caU TH\u1ea6N XAYAN".equalsIgnoreCase(a2.r)) {
                    int n7 = n2;
                    int n8 = d_0.futureChainId(a2);
                    boolean bl4 = false;
                    return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl4, n8, n7), n8, n7);
                }
                if ("SI\u00caU TH\u1ea6N XAYDA".equalsIgnoreCase(a2.r)) {
                    int n9 = n2;
                    int n10 = d_0.futureChainId(a2);
                    boolean bl5 = false;
                    return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl5, n10, n9), n10, n9);
                }
                if ("SI\u00caU TH\u1ea6N SAIYAN".equalsIgnoreCase(a2.r)) {
                    int n11 = n2;
                    int n12 = d_0.futureChainId(a2);
                    boolean bl6 = false;
                    return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl6, n12, n11), n12, n11);
                }
            }
        }
        if (a2 != null && a2.vN == -30111) {
            if (n2 != 43) {
                int n13 = n2;
                int n14 = d_0.futureChainId(a2);
                boolean bl7 = false;
                return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl7, n14, n13), n14, n13);
            }
            int n15 = n2;
            int n16 = d_0.futureChainId(a2);
            boolean bl8 = true;
            return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl8, n16, n15), n16, n15);
        }
        if (a2 != null) {
            boolean bl2 = RabbitWorldBossHub.allowed(a2.vN, n2);
            if (!bl2) {
                int n17 = n2;
                int n18 = d_0.futureChainId(a2);
                boolean bl10 = bl2;
                return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl10, n18, n17), n18, n17);
            }
        }
        if (a2 != null) {
            boolean bl3 = CC.allowed(a2.vN, n2);
            if (!bl3) {
                int n19 = n2;
                int n20 = d_0.futureChainId(a2);
                boolean bl12 = bl3;
                return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl12, n20, n19), n20, n19);
            }
        }
        if (a2 != null) {
            boolean bl4 = ChilledLock.allowed(a2.vN, n2);
            if (!bl4) {
                int n21 = n2;
                int n22 = d_0.futureChainId(a2);
                boolean bl14 = bl4;
                return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl14, n22, n21), n22, n21);
            }
        }
        if (a2 != null) {
            boolean bl5 = BG.allowed(a2.vN, n2);
            if (!bl5) {
                int n23 = n2;
                int n24 = d_0.futureChainId(a2);
                boolean bl16 = bl5;
                return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl16, n24, n23), n24, n23);
            }
        }
        if (a2 != null) {
            boolean bl6 = GC.allowed(a2.vN, n2);
            if (!bl6) {
                int n25 = n2;
                int n26 = d_0.futureChainId(a2);
                boolean bl18 = bl6;
                return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl18, n26, n25), n26, n25);
            }
        }
        if (a2 != null) {
            boolean bl7 = CR.allowed(a2.vN, n2);
            if (!bl7) {
                int n27 = n2;
                int n28 = d_0.futureChainId(a2);
                boolean bl20 = bl7;
                return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl20, n28, n27), n28, n27);
            }
        }
        if (!false && a2 != null && a2.vN == -20001 && KKRSuperLeagueExact.isRuntimeActive()) {
            int n29 = n2;
            int n30 = d_0.futureChainId(a2);
            boolean bl21 = true;
            return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl21, n30, n29), n30, n29);
        }
        int n31 = n2;
        int n32 = d_0.futureChainId(a2);
        boolean bl22 = d_0.dh$bossAllowed0(a2, h, n2);
        return GalaxyWarriorChain.allowedAfter(NamekSquadWorldChain.allowedResultCombined(bl22, n32, n31), n32, n31);
    }

    private static boolean yr$near(c_0 c_02, c_0 c_03) {
        if (c_03 == null) {
            return false;
        }
        if (c_03.var_long_c <= 0L) {
            return false;
        }
        if (c_03.var_int_w == 5) {
            return false;
        }
        int n2 = c_03.var_int_p - c_02.var_int_p;
        int n3 = c_03.var_int_q - c_02.var_int_q;
        return (long)n2 * (long)n2 + (long)n3 * (long)n3 < 22500L;
    }

    private static int yr$y1(int n2) {
        if (n2 == 2) {
            return 432;
        }
        if (n2 == 8) {
            return 432;
        }
        if (n2 == 9) {
            return 432;
        }
        return 456;
    }

    private static int yr$y2(int n2) {
        if (n2 == 3) {
            return 408;
        }
        if (n2 == 9) {
            return 408;
        }
        if (n2 == 1) {
            return 432;
        }
        if (n2 == 7) {
            return 432;
        }
        if (n2 == 8) {
            return 432;
        }
        if (n2 == 11) {
            return 432;
        }
        return 456;
    }

    private static boolean yr$range(c_0 c_02, a a2, c_0 c_03, long l2) {
        int n2;
        if (c_02 != null && a2 != null && (n2 = a2.vN) <= -6200 && n2 >= -6217) {
            int n3;
            int n4;
            if (d_0.yr$near(c_02, c_03)) {
                return false;
            }
            c_0 c_04 = l.f();
            if (d_0.yr$near(c_02, c_04)) {
                return false;
            }
            c_02.var_a_c_0_a = null;
            c_02.var_a_c_0_arr_b = null;
            a2.aM = 0;
            if (l2 < a2.aW + 1500L) {
                return true;
            }
            int n5 = -6200 - n2;
            int n6 = n5 % 6;
            int n7 = 170 + 206 * n6;
            if (n6 >= 3) {
                --n7;
            }
            int n8 = n7 + 70;
            if (c_02.var_int_p <= n7) {
                n4 = n8;
                n3 = d_0.yr$y2(n5);
            } else if (c_02.var_int_p >= n8) {
                n4 = n7;
                n3 = d_0.yr$y1(n5);
            } else if (a.a.h_0.w(2) == 0) {
                n4 = n8;
                n3 = d_0.yr$y2(n5);
            } else {
                n4 = n7;
                n3 = d_0.yr$y1(n5);
            }
            int n9 = n4 > c_02.var_int_p ? 1 : -1;
            int n10 = c_02.var_int_p + n9 * (10 + a.a.h_0.w(6));
            if (n9 > 0) {
                if (n10 > n4) {
                    n10 = n4;
                }
            } else if (n10 < n4) {
                n10 = n4;
            }
            c_02.b(n10, n3, 0);
            a2.aW = l2;
            return true;
        }
        return false;
    }

    private static boolean yr$isKkr(int n2) {
        return n2 >= -6217 && n2 <= -6200;
    }

    private static int yr$dropDenomKkr(int n2) {
        int n3 = -6200 - n2;
        if (n3 <= 4) {
            return 5;
        }
        if (n3 <= 10) {
            return 4;
        }
        if (n3 <= 16) {
            return 3;
        }
        return 2;
    }

    private static int yr$regenMsKkr(int n2) {
        int n3 = -6200 - n2;
        if (n3 <= 4) {
            return 30000;
        }
        if (n3 <= 10) {
            return 25000;
        }
        if (n3 <= 16) {
            return 20000;
        }
        return 15000;
    }

    private static int[][] yr$mkSkills() {
        return KKRSuperLeagueExact.skills();
    }

    private static int yr$skillRangeKkr(int n2) {
        return SuperLeagueVariety.range(n2);
    }

    private static void yr$initKkr(a a2) {
        if (a2.yr$regenMs == 0) {
            int n2 = -6200 - a2.vN;
            a2.F = d_0.yr$mkSkills();
            a2.h = new long[8];
            a2.yr$regenMs = d_0.yr$regenMsKkr(a2.vN);
            a2.yr$dropDenom = d_0.yr$dropDenomKkr(a2.vN);
            a2.yr$x2 = a2.cp + 70;
            a2.yr$y1v = d_0.yr$y1(n2);
            a2.yr$y2v = d_0.yr$y2(n2);
        }
    }

    private static boolean yr$damageKkr(a a2, c_0 c_02, long l2, boolean bl2, byte by2, boolean bl3) {
        long l3;
        if (a2 == null || !d_0.yr$isKkr(a2.vN)) {
            return false;
        }
        if (!bl3 && by2 != 3 && a.a.h_0.w(100) < 10) {
            c_02.var_long_k = 0L;
            c_02.var_boolean_n = false;
            c_02.a("X\u00ed h\u1ee5t");
            c_02.a(0L, 0L, false, false);
            return true;
        }
        if (!bl3 && by2 != 3) {
            l3 = c_02.var_long_d / 100L;
            if (l3 < 1L) {
                l3 = 1L;
            }
            if (l2 > l3) {
                l2 = l3;
            }
        }
        if (l2 < 1L) {
            l2 = 1L;
        }
        if (l2 >= c_02.var_long_c) {
            l3 = c_02.var_long_c > 1L ? c_02.var_long_c - 1L : 0L;
            if (l3 > 0L) {
                c_02.var_long_k = l3;
                c_02.var_boolean_n = false;
                c_02.a(l3, 0L, bl2, bl2);
            }
            c_02.var_long_c = 1L;
            c_02.var_long_t = 1L;
            c_02.var_boolean_n = false;
            c_02.var_int_w = 1;
            int n2 = a2.yr$dropDenom;
            if (n2 <= 0) {
                n2 = d_0.yr$dropDenomKkr(a2.vN);
            }
            if (LuckLoot.roll(n2, 1)) {
                GroundAttract.yardrat(a.a.h_0.tm$dropBossOpt(590, 1, c_02.var_int_p + a.a.h_0.w(21) - 10, c_02.var_int_q, 31, 1));
            }
            return true;
        }
        c_02.var_boolean_n = false;
        c_02.var_long_k = l2;
        c_02.a(l2, 0L, bl2, bl2);
        return true;
    }

    private static int futureChainId(a a2) {
        if (a2 == null) {
            return 0;
        }
        return a2.vN;
    }

    private static boolean a(a a2, H h, int n2) {
        if (a2 != null && a2.vN == -30215) {
            return BrolyZWorldBoss215.allowNativeOnMap(n2);
        }
        if (a2 != null && a2.vN == -30214 && n2 == 214) {
            return true;
        }
        boolean bl2 = d_0.oz$bossAllowed0(a2, h, n2);
        return WhisLadder.filterNativeBossAllowed(DeathArena.filterNativeBossAllowed(OfflineZone.filterBossAllowed(bl2, d_0.futureChainId(a2), n2), a2.vN, n2), a2.vN, n2);
    }

    public static void tm$bossDead0(c_0 c_02) {
        WhisLadder.onDeadAndEgo(c_02);
        d_0.oz$bossDead0(c_02);
        OfflineZone.onBossDead(c_02);
    }

    public static /* synthetic */ int[][] dh23$skills(int n2) {
        return d_0.a_a_d$a_a((int)n2).F;
    }

    public static /* synthetic */ long[] dh23$cooldowns(int n2) {
        return d_0.a_a_d$a_a((int)n2).h;
    }

    public static /* synthetic */ int dh23$range(int n2) {
        return d_0.int_r(n2);
    }

    public static /* synthetic */ void dh23$move(c_0 c_02, int n2, int n3) {
        d_0.a(c_02, n2, n3);
    }

    public static /* synthetic */ void dh23$attack(c_0 c_02, int n2, c_0 c_03, int[] nArray) {
        d_0.b(c_02, d_0.a_a_d$a_a(n2), c_03, nArray);
    }

    public static int whisBossIndex() {
        d_0.fm();
        for (int i = 0; i < vG; ++i) {
            if (a[i] == null || d_0.a[i].vN != -30556) continue;
            return i;
        }
        return -1;
    }

    private static final class a {
        int vK;
        int vL;
        int vM;
        int vN;
        int vO;
        int vP;
        int vQ;
        int aB;
        int aD;
        int aC;
        int vR;
        long B;
        int cp;
        String r;
        long aW;
        byte aM;
        boolean gl;
        int[][] F;
        long[] h;
        String[] aw;
        int vS;
        long aX;
        long aY;
        boolean gm;
        c_0 v;
        int vT = -1;
        byte aN = (byte)-1;
        c_0 w;
        byte aO;
        int vU;
        int vV;
        int vW;
        long aZ;
        boolean gn;
        long ba;
        boolean go;
        boolean gp;
        long bb;
        boolean gq;
        boolean gr;
        long bc;
        long bd;
        long yr$tick;
        long yr$regen;
        long yr$patrol;
        int yr$regenMs;
        int yr$dropDenom;
        int yr$x2;
        int yr$y1v;
        int yr$y2v;

        a(int n2, int n3, int n4, int n5, int n6, int n7, String string, int n8, int n9, int n10, long l2, int n11, int n12) {
            this.vL = n2;
            this.vM = n3;
            this.vN = n4;
            this.vO = n5;
            this.vP = n6;
            this.vQ = n7;
            this.r = string;
            this.aB = n8;
            this.aD = n9;
            this.aC = n10;
            this.B = l2;
            this.vR = n11;
            this.cp = n12;
            d.f((a)this);
        }
    }
}

