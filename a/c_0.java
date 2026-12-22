/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a;

import a.D;
import a.F;
import a.H;
import a.J;
import a.O;
import a.S;
import a.W;
import a.Z;
import a.a.aa;
import a.a.ah;
import a.a.p_0;
import a.a.r_0;
import a.a.u_0;
import a.a.x;
import a.aA;
import a.aK;
import a.aO;
import a.aU;
import a.aV;
import a.aY;
import a.aZ;
import a.a_0;
import a.aa_0;
import a.ab;
import a.ae_0;
import a.af;
import a.ai_0;
import a.am;
import a.ap_0;
import a.aq_0;
import a.as_0;
import a.at_0;
import a.ax_0;
import a.az_0;
import a.bH;
import a.bK;
import a.bM;
import a.bP;
import a.bT;
import a.b_0;
import a.ba;
import a.ba_0;
import a.bb_0;
import a.bg_0;
import a.bi_0;
import a.bk_0;
import a.bl_0;
import a.bo_0;
import a.bp_0;
import a.bq_0;
import a.br_0;
import a.bv;
import a.bv_0;
import a.bx_0;
import a.d_0;
import a.f_0;
import a.k_0;
import a.l_0;
import a.m;
import a.m_0;
import a.q;
import a.q_0;
import a.x_0;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Image;
import patch.BackVisualRegistry;
import patch.BadgeRender;
import patch.BeastCollectionBackAura;
import patch.BeastCollectionFootAura;
import patch.Bind23Runtime;
import patch.BlackRoseBoss;
import patch.BrolyCollection397;
import patch.BrolyZCard505;
import patch.BrolyZReaction215;
import patch.CaptainCollectionAura;
import patch.DH23;
import patch.DeathArena;
import patch.EgoAbsorbCombat;
import patch.EgoBlindnessCombat;
import patch.EgoIntroAIBlock;
import patch.EgoIntroBossMux;
import patch.GokuMuiControlPause;
import patch.GokuUiGroundReaction;
import patch.GokuUiZIntro;
import patch.KarinStoryQuest;
import patch.MasterCostumeBonus;
import patch.NamekCycle;
import patch.NamekSquadWorldChain;
import patch.PetFollower;
import patch.RoamingMiniRender;
import patch.RoseAccessoryFix;
import patch.RoseCollectionAuraMux;
import patch.RoseLayerFix;
import patch.RoseRenderOrder;
import patch.RoseZAssistFx;
import patch.SatelliteSystem;
import patch.SkillBuffHud;
import patch.SoundHooks;
import patch.VegetaEgoHeadFrames;

/*
 * Renamed from a.c
 */
public class c_0
implements aV {
    public String var_java_lang_String_e;
    public String var_java_lang_String_f;
    public String var_java_lang_String_g;
    public boolean var_boolean_g;
    public boolean var_boolean_h;
    public boolean var_boolean_i;
    private int var_int_l;
    private int var_int_m;
    private int var_int_n;
    public boolean var_boolean_j;
    public br_0 var_a_br_0_a;
    public int var_int_o = 0;
    public static d_0 var_a_d_0_a;
    public long var_long_a;
    public m_0 var_a_m_0_a;
    public byte var_byte_b;
    public int var_int_p = 24;
    public int var_int_q = 24;
    public int var_int_r;
    public int var_int_s;
    public int var_int_t;
    private int var_int_u;
    public int var_int_v;
    public int var_int_w = 5;
    public int var_int_x = 1;
    public int var_int_y;
    public int var_int_z;
    public int var_int_A;
    public int var_int_B;
    public int var_int_C = -1;
    public boolean var_boolean_k;
    public int var_int_D;
    public int var_int_E;
    public int var_int_F;
    public int var_int_G;
    public int var_int_H = 4;
    public int var_int_I;
    public int var_int_J;
    private int var_int_K;
    public int var_int_L;
    public int var_int_M;
    public long var_long_b;
    public long var_long_c;
    public long var_long_d;
    public long var_long_e;
    public long var_long_f;
    public long var_long_g;
    public long var_long_h;
    public long var_long_i;
    public long var_long_j;
    public long var_long_k;
    public boolean var_boolean_l;
    public boolean var_boolean_m;
    public boolean var_boolean_n;
    public String var_java_lang_String_h = "";
    public int var_int_N;
    public k_0 var_a_k_0_a;
    public byte var_byte_c;
    public int var_int_O = 22;
    public int var_int_P = 32;
    public int var_int_Q = 11;
    private int var_int_R = 16;
    public bl_0 var_a_bl_0_a;
    public boolean var_boolean_o = true;
    public boolean var_boolean_p;
    public boolean var_boolean_q;
    public boolean var_boolean_r;
    private boolean var_boolean_s;
    public int var_int_S;
    private int var_int_j;
    public long var_long_l;
    public int var_int_T;
    public int var_int_U;
    public int var_int_V;
    public bH var_a_bH_a;
    public bl_0 var_a_bl_0_b;
    public O var_a_O_a = new O("vSkill");
    public O var_a_O_b = new O("vSkillFight");
    public O var_a_O_c = new O("vEff char");
    public aK var_a_aK_a;
    public q var_a_q_a;
    private boolean var_boolean_t = true;
    public a_0[] var_a_a_0_arr_a;
    public ab[] var_a_ab_arr_a;
    public ab[] var_a_ab_arr_b;
    public ab[] var_a_ab_arr_c;
    public aK[] var_a_aK_arr_a;
    public ab[][] var_a_ab_arr_arr_a;
    public String[][] var_java_lang_String_arr_arr_a;
    public short[][] var_short_arr_arr_a;
    public byte var_byte_d;
    public byte var_byte_e;
    public int var_int_W;
    public int var_int_X;
    public m var_a_m_a;
    public m var_a_m_b;
    public int var_int_Y;
    public bv_0 var_a_bv_0_a;
    public c_0 var_a_c_0_a;
    public bk_0 var_a_bk_0_a;
    public O var_a_O_d = new O("focus");
    public m[] var_a_m_arr_a;
    public c_0[] var_a_c_0_arr_b;
    public short[] var_short_arr_a;
    public int var_int_Z = -9999;
    public int var_int_aa = -9999;
    private byte var_byte_f;
    public boolean var_boolean_u;
    public boolean var_boolean_f = true;
    public O var_a_O_e = new O("taskOrders");
    public int var_int_ab;
    public static short[] var_short_arr_b;
    public static short[] var_short_arr_c;
    public String[] var_java_lang_String_arr_a;
    public String var_java_lang_String_i;
    private static Image var_javax_microedition_lcdui_Image_b;
    private static Image var_javax_microedition_lcdui_Image_c;
    public boolean var_boolean_v = false;
    public boolean var_boolean_w;
    public int var_int_ac;
    public int var_int_ad;
    public long var_long_m;
    private long var_long_n;
    public long var_long_o;
    public boolean var_boolean_x;
    public static Vector var_java_util_Vector_a;
    public static short var_short_a;
    public short var_short_b = 0;
    public boolean var_boolean_y;
    public boolean var_boolean_z;
    public boolean var_boolean_A;
    public boolean var_boolean_B;
    private static Image var_javax_microedition_lcdui_Image_d;
    private static Image var_javax_microedition_lcdui_Image_e;
    private static Image var_javax_microedition_lcdui_Image_f;
    private static Image var_javax_microedition_lcdui_Image_g;
    private static Image var_javax_microedition_lcdui_Image_h;
    private static Image var_javax_microedition_lcdui_Image_i;
    private static Image var_javax_microedition_lcdui_Image_j;
    private static Image var_javax_microedition_lcdui_Image_k;
    private static Image var_javax_microedition_lcdui_Image_l;
    private static Image var_javax_microedition_lcdui_Image_m;
    private byte[] var_byte_arr_a;
    private int var_int_ae;
    private int var_int_af;
    private int var_int_ag;
    private int var_int_ah;
    private int var_int_ai;
    private int var_int_aj;
    private int var_int_ak;
    private int var_int_al;
    private int var_int_am;
    private int var_int_an;
    private int var_int_ao;
    private boolean var_boolean_C;
    private boolean var_boolean_D;
    private boolean var_boolean_E;
    public byte var_byte_g;
    public int var_int_ap;
    public short var_short_c;
    public short var_short_d;
    public static final int[][][] var_int_arr_arr_arr_a;
    private static c_0 var_a_c_0_b;
    private static c_0 var_a_c_0_c;
    private int var_int_aq;
    public int ar;
    public int as;
    public O var_a_O_f;
    public static volatile boolean var_boolean_F;
    public static boolean var_boolean_G;
    public static volatile boolean var_boolean_H;
    public boolean var_boolean_I;
    String var_java_lang_String_j;
    short var_short_e;
    short var_short_f;
    short var_short_g;
    private long var_long_p;
    private long var_long_q;
    public boolean var_boolean_J;
    public bT var_a_bT_a;
    public int at;
    private D var_a_D_a;
    private D var_a_D_b;
    private int au;
    private boolean var_boolean_K;
    private boolean var_boolean_L;
    public boolean var_boolean_M;
    private boolean var_boolean_N;
    private int av;
    int aw;
    private int ax;
    private int ay;
    private int az;
    private int[] var_int_arr_e;
    private String var_java_lang_String_k;
    public int aA;
    public int aB;
    public int aC;
    public int aD;
    public int aE;
    public int aF;
    private int aG;
    public int aH;
    private bv var_a_bv_a;
    public bv var_a_bv_b;
    public int aI;
    private int aJ;
    private int aK;
    private int aL;
    private int aM;
    private int aN;
    private int aO;
    private int aP;
    private int aQ;
    private int aR;
    private bv var_a_bv_c;
    private bv var_a_bv_d;
    private bv var_a_bv_e;
    public bx_0 var_a_bx_0_a;
    public aO var_a_aO_a;
    public boolean var_boolean_O;
    public bo_0 var_a_bo_0_a;
    public bo_0 var_a_bo_0_b;
    private ba_0[] var_a_ba_0_arr_a;
    private int aS;
    private byte var_byte_h;
    public boolean var_boolean_P;
    public boolean var_boolean_Q;
    public boolean var_boolean_R;
    private int aT;
    private int aU;
    private boolean var_boolean_S;
    boolean var_boolean_T;
    private long var_long_r;
    private int aV;
    private boolean var_boolean_U;
    private boolean var_boolean_V;
    private int aW;
    private int aX;
    private Image var_javax_microedition_lcdui_Image_n;
    private boolean var_boolean_W;
    private boolean var_boolean_X;
    public int var_int_g;
    public int var_int_h;
    private int aY;
    private az_0 var_a_az_0_a;
    private az_0 var_a_az_0_b;
    private az_0 var_a_az_0_c;
    private int aZ;
    private int ba;
    public static boolean var_boolean_Y;
    private long var_long_s;
    private c_0 var_a_c_0_d;
    private m var_a_m_c;
    public short var_short_h;
    public short var_short_i;
    public int bb;
    public int bc;
    public int bd;
    public int be;
    public int bf;
    public int bg;
    public int bh;
    public byte var_byte_i;
    public byte var_byte_j;
    public byte var_byte_k;
    public byte var_byte_l;
    public byte var_byte_m;
    public short var_short_j;
    public short var_short_k;
    public byte var_byte_n;
    public boolean var_boolean_Z;
    public boolean var_boolean_aa;
    public boolean var_boolean_ab;
    public int bi;
    public boolean var_boolean_ac;
    public boolean var_boolean_ad;
    private boolean var_boolean_ae;
    private boolean var_boolean_af;
    private int bj;
    private short var_short_l;
    private short var_short_m;
    private byte var_byte_o;
    boolean var_boolean_ag;
    int bk;
    public boolean var_boolean_ah;
    public boolean var_boolean_ai;
    public boolean var_boolean_aj;
    public boolean var_boolean_ak;
    public boolean var_boolean_al;
    public int bl;
    public long var_long_t;
    private int bm;
    private int bn;
    private int bo;
    private int bp;
    private O var_a_O_g;
    private static bM var_a_bM_a;
    private int bq;
    private long var_long_u;
    private int[] var_int_arr_f;
    private int[] var_int_arr_g;
    private int[] var_int_arr_h;
    public static int[][] var_int_arr_arr_a;
    private int br;
    private String var_java_lang_String_l;
    public short var_short_n;
    public static boolean var_boolean_am;
    public static boolean var_boolean_an;
    private bM var_a_bM_b;
    private bM var_a_bM_c;
    private String var_java_lang_String_m;
    public short var_short_o;
    private bM var_a_bM_d;
    private bM var_a_bM_e;
    private bM var_a_bM_f;
    private bM var_a_bM_g;
    private String var_java_lang_String_n;
    private String var_java_lang_String_o;
    private String var_java_lang_String_p;
    public short var_short_p;
    private static int[][] var_int_arr_arr_b;
    public static short[] var_short_arr_d;
    public boolean var_boolean_ao;
    private boolean var_boolean_ap;
    private long var_long_v;
    private byte var_byte_p;
    private short var_short_q;
    private byte[] var_byte_arr_b;
    private byte[] var_byte_arr_c;
    private byte[] var_byte_arr_d;
    private int bs;
    private int bt;
    private ap_0 var_a_ap_0_a;
    private long var_long_w;
    public boolean var_boolean_aq;
    private short var_short_r;
    public int bu;
    public int bv;
    private bM var_a_bM_h;
    private long blackRoseStunUntil;

    static {
        var_javax_microedition_lcdui_Image_b = a.af.b("/mainImage/myTexture2dat-trai-dat.png");
        var_javax_microedition_lcdui_Image_c = a.af.b("/mainImage/myTexture2dmat-namek.png");
        var_java_util_Vector_a = new Vector();
        var_short_a = (short)30000;
        var_javax_microedition_lcdui_Image_d = a.af.b("/mainImage/myTexture2dthucuoi10.png");
        var_javax_microedition_lcdui_Image_e = a.af.b("/mainImage/myTexture2dthucuoi20.png");
        var_javax_microedition_lcdui_Image_f = a.af.b("/mainImage/myTexture2dthucuoi21.png");
        var_javax_microedition_lcdui_Image_g = a.af.b("/mainImage/myTexture2dthucuoi30.png");
        var_javax_microedition_lcdui_Image_h = a.af.b("/mainImage/myTexture2dthucuoi11.png");
        var_javax_microedition_lcdui_Image_i = a.af.b("/mainImage/myTexture2dthucuoi22.png");
        var_javax_microedition_lcdui_Image_j = a.af.b("/mainImage/myTexture2dthucuoi23.png");
        var_javax_microedition_lcdui_Image_k = a.af.b("/mainImage/myTexture2dthucuoi31.png");
        var_javax_microedition_lcdui_Image_l = a.af.b("/mainImage/myTexture2drong.png");
        var_javax_microedition_lcdui_Image_m = a.af.b("/mainImage/myTexture2dcanhrong.png");
        int[][][] nArrayArray = new int[33][][];
        int[][] nArrayArray2 = new int[4][];
        int[] nArray = new int[3];
        nArray[1] = -13;
        nArray[2] = 34;
        nArrayArray2[0] = nArray;
        nArrayArray2[1] = new int[]{1, -8, 10};
        nArrayArray2[2] = new int[]{1, -9, 16};
        nArrayArray2[3] = new int[]{1, -9, 45};
        nArrayArray[0] = nArrayArray2;
        int[][] nArrayArray3 = new int[4][];
        int[] nArray2 = new int[3];
        nArray2[1] = -13;
        nArray2[2] = 35;
        nArrayArray3[0] = nArray2;
        nArrayArray3[1] = new int[]{1, -8, 10};
        nArrayArray3[2] = new int[]{1, -9, 17};
        nArrayArray3[3] = new int[]{1, -9, 46};
        nArrayArray[1] = nArrayArray3;
        nArrayArray[2] = new int[][]{{1, -10, 33}, {2, -10, 11}, {2, -8, 16}, {1, -12, 49}};
        nArrayArray[3] = new int[][]{{1, -10, 32}, {3, -12, 10}, {3, -11, 15}, {1, -13, 47}};
        nArrayArray[4] = new int[][]{{1, -10, 34}, {4, -8, 11}, {4, -7, 17}, {1, -12, 47}};
        nArrayArray[5] = new int[][]{{1, -10, 34}, {5, -12, 11}, {5, -9, 17}, {1, -13, 49}};
        nArrayArray[6] = new int[][]{{1, -10, 33}, {6, -10, 10}, {6, -8, 16}, {1, -12, 47}};
        int[][] nArrayArray4 = new int[4][];
        int[] nArray3 = new int[3];
        nArray3[1] = -9;
        nArray3[2] = 36;
        nArrayArray4[0] = nArray3;
        nArrayArray4[1] = new int[]{7, -5, 17};
        nArrayArray4[2] = new int[]{7, -11, 25};
        nArrayArray4[3] = new int[]{1, -8, 49};
        nArrayArray[7] = nArrayArray4;
        int[][] nArrayArray5 = new int[4][];
        int[] nArray4 = new int[3];
        nArray4[1] = -7;
        nArray4[2] = 35;
        nArrayArray5[0] = nArray4;
        int[] nArray5 = new int[3];
        nArray5[1] = -18;
        nArray5[2] = 22;
        nArrayArray5[1] = nArray5;
        nArrayArray5[2] = new int[]{7, -10, 25};
        nArrayArray5[3] = new int[]{1, -7, 48};
        nArrayArray[8] = nArrayArray5;
        nArrayArray[9] = new int[][]{{1, -11, 35}, {10, -3, 25}, {12, -10, 26}, new int[3]};
        nArrayArray[10] = new int[][]{{1, -11, 37}, {11, -3, 25}, {12, -11, 27}, new int[3]};
        int[][] nArrayArray6 = new int[4][];
        int[] nArray6 = new int[3];
        nArray6[1] = -14;
        nArray6[2] = 34;
        nArrayArray6[0] = nArray6;
        nArrayArray6[1] = new int[]{12, -8, 21};
        nArrayArray6[2] = new int[]{9, -7, 31};
        nArrayArray6[3] = new int[3];
        nArrayArray[11] = nArrayArray6;
        int[][] nArrayArray7 = new int[4][];
        int[] nArray7 = new int[3];
        nArray7[1] = -12;
        nArray7[2] = 35;
        nArrayArray7[0] = nArray7;
        nArrayArray7[1] = new int[]{8, -5, 14};
        nArrayArray7[2] = new int[]{8, -15, 29};
        nArrayArray7[3] = new int[]{1, -9, 49};
        nArrayArray[12] = nArrayArray7;
        nArrayArray[13] = new int[][]{{1, -9, 34}, {9, -12, 9}, {10, -7, 19}, new int[3]};
        nArrayArray[14] = new int[][]{{1, -13, 34}, {9, -12, 9}, {11, -10, 19}, new int[3]};
        nArrayArray[15] = new int[][]{{1, -8, 32}, {9, -12, 9}, {2, -6, 15}, new int[3]};
        nArrayArray[16] = new int[][]{{1, -8, 32}, {9, -12, 9}, {13, -12, 16}, new int[3]};
        int[][] nArrayArray8 = new int[4][];
        int[] nArray8 = new int[3];
        nArray8[1] = -10;
        nArray8[2] = 31;
        nArrayArray8[0] = nArray8;
        nArrayArray8[1] = new int[]{9, -12, 9};
        nArrayArray8[2] = new int[]{7, -13, 20};
        nArrayArray8[3] = new int[3];
        nArrayArray[17] = nArrayArray8;
        int[][] nArrayArray9 = new int[4][];
        int[] nArray9 = new int[3];
        nArray9[1] = -11;
        nArray9[2] = 32;
        nArrayArray9[0] = nArray9;
        nArrayArray9[1] = new int[]{9, -12, 9};
        nArrayArray9[2] = new int[]{8, -15, 26};
        nArrayArray9[3] = new int[3];
        nArrayArray[18] = nArrayArray9;
        int[][] nArrayArray10 = new int[4][];
        int[] nArray10 = new int[3];
        nArray10[1] = -9;
        nArray10[2] = 33;
        nArrayArray10[0] = nArray10;
        nArrayArray10[1] = new int[]{9, -12, 9};
        nArrayArray10[2] = new int[]{14, -8, 18};
        nArrayArray10[3] = new int[3];
        nArrayArray[19] = nArrayArray10;
        int[][] nArrayArray11 = new int[4][];
        int[] nArray11 = new int[3];
        nArray11[1] = -11;
        nArray11[2] = 33;
        nArrayArray11[0] = nArray11;
        nArrayArray11[1] = new int[]{9, -12, 9};
        nArrayArray11[2] = new int[]{15, -6, 19};
        nArrayArray11[3] = new int[3];
        nArrayArray[20] = nArrayArray11;
        int[][] nArrayArray12 = new int[4][];
        int[] nArray12 = new int[3];
        nArray12[1] = -16;
        nArray12[2] = 31;
        nArrayArray12[0] = nArray12;
        nArrayArray12[1] = new int[]{9, -12, 9};
        nArrayArray12[2] = new int[]{9, -8, 28};
        nArrayArray12[3] = new int[3];
        nArrayArray[21] = nArrayArray12;
        int[][] nArrayArray13 = new int[4][];
        int[] nArray13 = new int[3];
        nArray13[1] = -14;
        nArray13[2] = 34;
        nArrayArray13[0] = nArray13;
        nArrayArray13[1] = new int[]{1, -8, 10};
        nArrayArray13[2] = new int[]{8, -16, 28};
        nArrayArray13[3] = new int[3];
        nArrayArray[22] = nArrayArray13;
        int[][] nArrayArray14 = new int[4][];
        int[] nArray14 = new int[3];
        nArray14[1] = -8;
        nArray14[2] = 36;
        nArrayArray14[0] = nArray14;
        nArrayArray14[1] = new int[]{7, -5, 17};
        int[] nArray15 = new int[3];
        nArray15[1] = -5;
        nArray15[2] = 25;
        nArrayArray14[2] = nArray15;
        nArrayArray14[3] = new int[3];
        nArrayArray[23] = nArrayArray14;
        int[][] nArrayArray15 = new int[4][];
        int[] nArray16 = new int[3];
        nArray16[1] = -9;
        nArray16[2] = 31;
        nArrayArray15[0] = nArray16;
        nArrayArray15[1] = new int[]{9, -12, 9};
        int[] nArray17 = new int[3];
        nArray17[1] = -6;
        nArray17[2] = 20;
        nArrayArray15[2] = nArray17;
        nArrayArray15[3] = new int[3];
        nArrayArray[24] = nArrayArray15;
        nArrayArray[25] = new int[][]{{2, -9, 36}, {13, -5, 17}, {16, -11, 25}, new int[3]};
        nArrayArray[26] = new int[][]{{1, -9, 34}, {8, -5, 13}, {10, -7, 19}, new int[3]};
        nArrayArray[27] = new int[][]{{1, -13, 34}, {8, -5, 13}, {11, -10, 19}, new int[3]};
        nArrayArray[28] = new int[][]{{1, -8, 32}, {8, -5, 13}, {2, -6, 15}, new int[3]};
        nArrayArray[29] = new int[][]{{1, -8, 32}, {8, -5, 13}, {13, -12, 16}, new int[3]};
        int[][] nArrayArray16 = new int[4][];
        int[] nArray18 = new int[3];
        nArray18[1] = -9;
        nArray18[2] = 33;
        nArrayArray16[0] = nArray18;
        nArrayArray16[1] = new int[]{8, -5, 13};
        nArrayArray16[2] = new int[]{14, -8, 18};
        nArrayArray16[3] = new int[3];
        nArrayArray[30] = nArrayArray16;
        int[][] nArrayArray17 = new int[4][];
        int[] nArray19 = new int[3];
        nArray19[1] = -11;
        nArray19[2] = 33;
        nArrayArray17[0] = nArray19;
        nArrayArray17[1] = new int[]{8, -5, 13};
        nArrayArray17[2] = new int[]{15, -6, 19};
        nArrayArray17[3] = new int[3];
        nArrayArray[31] = nArrayArray17;
        int[][] nArrayArray18 = new int[4][];
        int[] nArray20 = new int[3];
        nArray20[1] = -16;
        nArray20[2] = 32;
        nArrayArray18[0] = nArray20;
        nArrayArray18[1] = new int[]{8, -5, 13};
        nArrayArray18[2] = new int[]{9, -8, 29};
        nArrayArray18[3] = new int[3];
        nArrayArray[32] = nArrayArray18;
        var_int_arr_arr_arr_a = nArrayArray;
        var_boolean_Y = false;
        var_int_arr_arr_a = new int[][]{{542, 543}};
        var_boolean_am = true;
        var_boolean_an = true;
        int[][] nArrayArray19 = new int[32][];
        nArrayArray19[0] = new int[]{5, -7};
        nArrayArray19[1] = new int[]{5, -7};
        nArrayArray19[2] = new int[]{5, -8};
        nArrayArray19[3] = new int[]{5, -7};
        nArrayArray19[4] = new int[]{5, -6};
        nArrayArray19[5] = new int[]{5, -8};
        nArrayArray19[6] = new int[]{5, -7};
        int[] nArray21 = new int[2];
        nArray21[0] = 9;
        nArrayArray19[7] = nArray21;
        nArrayArray19[8] = new int[]{11, 1};
        int[] nArray22 = new int[2];
        nArray22[0] = 4;
        nArrayArray19[9] = nArray22;
        nArrayArray19[10] = new int[]{4, -1};
        nArrayArray19[11] = new int[]{4, 8};
        nArrayArray19[12] = new int[]{6, 5};
        nArrayArray19[13] = new int[]{6, -6};
        nArrayArray19[14] = new int[]{2, -5};
        nArrayArray19[15] = new int[]{7, -8};
        nArrayArray19[16] = new int[]{7, -6};
        int[] nArray23 = new int[2];
        nArray23[0] = 8;
        nArrayArray19[17] = nArray23;
        nArrayArray19[18] = new int[]{7, 5};
        nArrayArray19[19] = new int[]{9, -7};
        nArrayArray19[20] = new int[]{7, -3};
        nArrayArray19[21] = new int[]{2, 8};
        nArrayArray19[22] = new int[]{4, 5};
        nArrayArray19[23] = new int[]{10, -5};
        nArrayArray19[24] = new int[]{9, -5};
        nArrayArray19[25] = new int[]{9, -5};
        nArrayArray19[26] = new int[]{6, -6};
        nArrayArray19[27] = new int[]{2, -5};
        nArrayArray19[28] = new int[]{7, -8};
        nArrayArray19[29] = new int[]{7, -6};
        nArrayArray19[30] = new int[]{9, -7};
        nArrayArray19[31] = new int[]{7, -3};
        var_int_arr_arr_b = nArrayArray19;
        var_short_arr_d = new short[0];
        a.af.c("/mainImage/glass0.png");
        a.af.c("/mainImage/glass1.png");
        int[] nArray24 = new int[]{-2, -6, 22, 21, 19, 22, 10, -2, -2, 5, 19};
        int[] nArray25 = new int[]{9, 22, 25, 17, 26, 37, 36, 49, 50, 52, 36};
        String[][] stringArrayArray = new String[][]{{"1", "1", "chi\u00eau 1", "0"}, {"2", "2", "chi\u00eau 2", "5"}};
        int[][] nArrayArray20 = new int[10][];
        int[] nArray26 = new int[12];
        nArray26[0] = 1;
        nArray26[2] = 1;
        nArray26[3] = 1000;
        nArray26[4] = 40;
        nArray26[5] = 1;
        nArray26[7] = 20;
        nArrayArray20[0] = nArray26;
        int[] nArray27 = new int[12];
        nArray27[0] = 2;
        nArray27[1] = 1;
        nArray27[2] = 10;
        nArray27[3] = 1000;
        nArray27[4] = 100;
        nArray27[5] = 1;
        nArray27[7] = 40;
        nArrayArray20[1] = nArray27;
        int[] nArray28 = new int[12];
        nArray28[0] = 2;
        nArray28[1] = 2;
        nArray28[2] = 11;
        nArray28[3] = 800;
        nArray28[4] = 100;
        nArray28[5] = 1;
        nArray28[7] = 45;
        nArrayArray20[2] = nArray28;
        int[] nArray29 = new int[12];
        nArray29[0] = 2;
        nArray29[1] = 3;
        nArray29[2] = 12;
        nArray29[3] = 600;
        nArray29[4] = 100;
        nArray29[5] = 1;
        nArray29[7] = 50;
        nArrayArray20[3] = nArray29;
        int[] nArray30 = new int[12];
        nArray30[0] = 2;
        nArray30[1] = 4;
        nArray30[2] = 13;
        nArray30[3] = 500;
        nArray30[4] = 100;
        nArray30[5] = 1;
        nArray30[7] = 55;
        nArrayArray20[4] = nArray30;
        int[] nArray31 = new int[12];
        nArray31[0] = 3;
        nArray31[1] = 1;
        nArray31[2] = 14;
        nArray31[3] = 500;
        nArray31[4] = 100;
        nArray31[5] = 1;
        nArray31[7] = 60;
        nArrayArray20[5] = nArray31;
        int[] nArray32 = new int[12];
        nArray32[0] = 3;
        nArray32[1] = 2;
        nArray32[2] = 14;
        nArray32[3] = 500;
        nArray32[4] = 100;
        nArray32[5] = 1;
        nArray32[7] = 60;
        nArrayArray20[6] = nArray32;
        int[] nArray33 = new int[12];
        nArray33[0] = 3;
        nArray33[1] = 3;
        nArray33[2] = 14;
        nArray33[3] = 500;
        nArray33[4] = 100;
        nArray33[5] = 1;
        nArray33[7] = 60;
        nArrayArray20[7] = nArray33;
        int[] nArray34 = new int[12];
        nArray34[0] = 3;
        nArray34[1] = 4;
        nArray34[2] = 14;
        nArray34[3] = 500;
        nArray34[4] = 100;
        nArray34[5] = 1;
        nArray34[7] = 60;
        nArrayArray20[8] = nArray34;
        int[] nArray35 = new int[12];
        nArray35[0] = 3;
        nArray35[1] = 5;
        nArray35[2] = 14;
        nArray35[3] = 500;
        nArray35[4] = 100;
        nArray35[5] = 1;
        nArray35[7] = 60;
        nArrayArray20[9] = nArray35;
    }

    public final void void_m() {
        try {
            long l2 = 1L;
            long l3 = 0L;
            int n2 = 0;
            int n3 = a.am.var_long_arr_c.length - 1;
            while (n3 >= 0) {
                if (this.var_long_a >= a.am.var_long_arr_c[n3]) {
                    l2 = n3 == a.am.var_long_arr_c.length - 1 ? 40000000000L : a.am.var_long_arr_c[n3 + 1] - a.am.var_long_arr_c[n3];
                    l3 = this.var_long_a - a.am.var_long_arr_c[n3];
                    n2 = n3;
                    break;
                }
                --n3;
            }
            this.var_int_J = n2;
            this.var_long_h = (int)(l3 * 10000L / l2);
        }
        catch (Exception exception) {}
    }

    private int int_e() {
        return this.var_a_aK_a != null ? this.var_a_aK_a.oi : 0;
    }

    private int int_f() {
        return this.var_a_aK_a != null ? this.var_a_aK_a.oj : 0;
    }

    public static void a(boolean bl2) {
        q q2 = c_0.a_c_0_a().var_a_q_a;
        String string = q2.var_java_lang_String_arr_g[q2.dr];
        if (string != null && !string.equals("")) {
            if (string.startsWith("#")) {
                string = a.q.a(string, "#", "");
                bv_0 bv_02 = null;
                bv_02 = new bv_0(5, 0, -100, -100, 5, a.am.var_a_R_a.g[c_0.a_c_0_a().var_int_D][2]);
                bv_02.q = -100;
                new bv_0(5, 0, -100, -100, 5, a.am.var_a_R_a.g[c_0.a_c_0_a().var_int_D][2]).p = -100;
                bv_02.W = a.am.var_a_R_a.g[c_0.a_c_0_a().var_int_D][2];
                bv_02.y = 5;
                if (ai_0.var_a_aG_a == a.am.var_a_am_a) {
                    d_0.a(string, bv_02);
                }
            } else {
                a.am.var_a_R_a.a(string, 0);
            }
        }
        a.am.cQ = true;
        a.u_0.c("TASKx " + c_0.a_c_0_a().var_a_q_a.u);
        c_0.a_c_0_a().var_boolean_o = c_0.a_c_0_a().var_a_q_a.u > 2;
        a.am.a_am_a().M = null;
        if (q2.u == 0) {
            as_0.ee = false;
            as_0.eg = false;
            a.am.a_am_a().O = null;
            a.am.cQ = false;
            a.am.a_am_a().M = null;
            if (q2.dr < 4) {
                ae_0.bZ = false;
                a.am.md = -1;
            }
            if (q2.dr == 4) {
                a.am.md = 1;
                ae_0.bZ = true;
            }
            if (q2.dr >= 5) {
                a.am.a_am_a().O = a.am.a_am_a().u;
            }
        }
        if (q2.u == 1) {
            a.am.cQ = true;
        }
        if (q2.u > 0) {
            a.am.a_am_a().O = a.am.a_am_a().u;
            a.am.a_am_a().M = a.am.a_am_a().z;
        }
        aa_0.bH = q2.u >= 0;
        ai_0.var_a_aa_0_a.d = q2.u < 12 ? a.aA.n : a.aA.o;
        ai_0.var_a_aa_0_a.var_java_lang_String_arr_arr_arr_a[0] = ai_0.var_a_aa_0_a.d;
        if (c_0.var_a_c_0_b.var_a_q_a.u > 10) {
            x_0.a("fake", "aa");
        }
    }

    public final String java_lang_String_a() {
        c_0 c_02 = this;
        String string = String.valueOf(this.var_java_lang_String_arr_a[CaptainCollectionAura.a(c_02, c_02.var_int_J)]) + "+" + this.var_long_h / 100L + "." + this.var_long_h % 100L + "%";
        if (string.length() > 23 && string.indexOf("c\u1ea5p ") >= 0) {
            string = a.u_0.b(string, "c\u1ea5p ", "c");
        }
        return string;
    }

    public final int int_g() {
        if (this.aB == 2202) {
            return 16977;
        }
        if (this.aB == 2102) {
            return 25141;
        }
        int n2 = this.aB;
        int n3 = 0;
        while (n3 < var_short_arr_b.length) {
            if (n2 == var_short_arr_b[n3]) {
                return var_short_arr_c[n3];
            }
            ++n3;
        }
        return -1;
    }

    public final void a(String string, short s, short s2, short s3) {
        this.var_short_e = s;
        this.var_java_lang_String_j = string;
        this.var_short_f = s2;
        this.var_short_g = s3;
        a.u_0.c("sc= " + s3 + " max= " + s2);
        this.var_long_p = this.var_long_q = System.currentTimeMillis();
    }

    public final void a(String string) {
        if (this.var_a_m_0_a == null) {
            this.var_a_m_0_a = new m_0();
        }
        this.var_a_m_0_a.a(string, 0, null, false);
    }

    public c_0() {
        byte[] byArray = new byte[8];
        byArray[2] = 1;
        byArray[3] = 1;
        byArray[4] = 2;
        byArray[5] = 2;
        byArray[6] = 1;
        byArray[7] = 1;
        this.var_byte_arr_a = byArray;
        this.var_a_O_f = new O("vMovePoints");
        this.var_boolean_J = false;
        this.var_a_D_a = null;
        this.var_a_D_b = null;
        this.var_int_arr_e = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 2, 2, 2};
        this.var_java_lang_String_k = "mount_";
        this.aA = -1;
        this.aG = -1;
        this.aH = -1;
        this.var_a_bv_c = null;
        this.var_a_bv_d = null;
        this.var_a_bv_e = null;
        this.var_a_bx_0_a = null;
        this.var_a_aO_a = null;
        this.var_boolean_O = false;
        this.var_boolean_P = false;
        this.var_boolean_Q = false;
        this.var_boolean_R = false;
        this.aU = 0;
        this.var_long_r = 0L;
        this.aW = 24;
        this.aX = 24;
        this.aY = 0;
        this.aZ = 32;
        this.var_byte_l = 1;
        this.var_byte_m = 1;
        this.var_boolean_aa = false;
        this.var_boolean_ae = true;
        this.var_boolean_af = false;
        this.bj = 0;
        this.bl = 100;
        this.bm = -1;
        this.bn = -1;
        this.bo = -1;
        this.bp = -1;
        this.var_a_O_g = new O("vEff");
        this.bq = 0;
        int[] nArray = new int[34];
        nArray[0] = -1;
        nArray[1] = -1;
        nArray[2] = -1;
        nArray[3] = -1;
        nArray[6] = 1;
        nArray[7] = 1;
        nArray[10] = 1;
        nArray[11] = 1;
        nArray[14] = 1;
        nArray[15] = 1;
        nArray[18] = 1;
        nArray[19] = 1;
        nArray[22] = 1;
        nArray[23] = 1;
        nArray[26] = 1;
        nArray[27] = 1;
        nArray[30] = -1;
        nArray[31] = -1;
        nArray[32] = -1;
        nArray[33] = -1;
        this.var_int_arr_f = nArray;
        int[] nArray2 = new int[23];
        nArray2[0] = -1;
        nArray2[1] = -1;
        nArray2[2] = -1;
        nArray2[3] = -1;
        nArray2[6] = 1;
        nArray2[7] = 1;
        nArray2[8] = 1;
        nArray2[11] = 1;
        nArray2[12] = 1;
        nArray2[13] = 1;
        nArray2[16] = 1;
        nArray2[17] = 1;
        nArray2[18] = 1;
        nArray2[19] = -1;
        nArray2[20] = -1;
        nArray2[21] = -1;
        nArray2[22] = -1;
        this.var_int_arr_g = nArray2;
        int[] nArray3 = new int[30];
        nArray3[0] = -1;
        nArray3[1] = -1;
        nArray3[4] = 1;
        nArray3[5] = 1;
        nArray3[8] = 1;
        nArray3[9] = 1;
        nArray3[12] = 1;
        nArray3[13] = 1;
        nArray3[16] = 1;
        nArray3[17] = 1;
        nArray3[20] = 1;
        nArray3[21] = 1;
        nArray3[24] = 1;
        nArray3[25] = 1;
        nArray3[28] = -1;
        nArray3[29] = -1;
        this.var_int_arr_h = nArray3;
        this.br = 0;
        this.var_java_lang_String_l = "aura_";
        this.var_short_n = (short)-1;
        this.var_java_lang_String_m = "set_eff_";
        this.var_short_o = (short)-1;
        this.var_java_lang_String_n = "hat_sau_";
        this.var_java_lang_String_o = "hat_truoc_";
        this.var_java_lang_String_p = "ngang_";
        this.var_short_p = (short)-1;
        this.var_byte_p = 0;
        this.bs = 0;
        this.bt = 0;
        this.var_boolean_aq = false;
        this.var_a_bM_h = null;
        this.var_int_w = 6;
    }

    public static c_0 a_c_0_a() {
        if (var_a_c_0_b == null) {
            var_a_c_0_b = new c_0();
            new c_0().var_boolean_q = true;
            c_0.var_a_c_0_b.var_boolean_p = true;
        }
        return var_a_c_0_b;
    }

    public static c_0 a_c_0_b() {
        if (var_a_c_0_c == null) {
            var_a_c_0_c = new c_0();
            new c_0().var_boolean_q = false;
        }
        return var_a_c_0_c;
    }

    public static void void_n() {
        var_a_c_0_b = null;
    }

    public final void void_o() {
        try {
            ab ab2;
            O o = new O("items");
            int n2 = 0;
            while (n2 < this.var_a_ab_arr_b.length) {
                ab2 = this.var_a_ab_arr_b[n2];
                if (ab2 != null && ab2.a.fY && !ab2.bU) {
                    o.b(ab2);
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < o.size()) {
                ab2 = (ab)o.elementAt(n2);
                if (ab2 != null) {
                    int n3 = n2 + 1;
                    while (n3 < o.size()) {
                        ab ab3 = (ab)o.elementAt(n3);
                        if (ab3 != null && ab2.a.equals(ab3.a) && ab2.bT == ab3.bT) {
                            ab2.jk += ab3.jk;
                            this.var_a_ab_arr_b[ab3.jj] = null;
                            o.setElementAt(null, n3);
                        }
                        ++n3;
                    }
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < this.var_a_ab_arr_b.length) {
                if (this.var_a_ab_arr_b[n2] != null) {
                    int n4 = 0;
                    while (n4 <= n2) {
                        if (this.var_a_ab_arr_b[n4] == null) {
                            this.var_a_ab_arr_b[n4] = this.var_a_ab_arr_b[n2];
                            this.var_a_ab_arr_b[n4].jj = n4;
                            this.var_a_ab_arr_b[n2] = null;
                            break;
                        }
                        ++n4;
                    }
                }
                ++n2;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            a.u_0.c("Char.boxSort()");
        }
    }

    public final aK a(W w) {
        int n2 = 0;
        while (n2 < this.var_a_O_a.size()) {
            if (((aK)this.var_a_O_a.elementAt((int)n2)).a.K == w.K) {
                return (aK)this.var_a_O_a.elementAt(n2);
            }
            ++n2;
        }
        return null;
    }

    public final bb_0 a_bb_0_a() {
        q q2 = c_0.var_a_c_0_b.var_a_q_a;
        if (!r_0.a().gk && c_0.var_a_c_0_b.var_a_q_a != null && q2.u == 0 && q2.dr < 6) {
            return null;
        }
        int n2 = a.ba.var_a_O_aj.size();
        int n3 = 0;
        while (n3 < n2) {
            bb_0 bb_02 = (bb_0)a.ba.var_a_O_aj.elementAt(n3);
            if (at_0.ai.size() >= n2 && !((at_0)at_0.ai.elementAt((int)n3)).eS) {
                return null;
            }
            if (this.var_int_p >= bb_02.X && this.var_int_p <= bb_02.Z && this.var_int_q >= bb_02.Y && this.var_int_q <= bb_02.aa && bb_02.fm && bb_02.fn) {
                return bb_02;
            }
            ++n3;
        }
        return null;
    }

    public final bb_0 a_bb_0_b() {
        q q2 = c_0.var_a_c_0_b.var_a_q_a;
        if (!r_0.a().gk && c_0.var_a_c_0_b.var_a_q_a != null && q2.u == 0 && q2.dr < 6) {
            return null;
        }
        int n2 = a.ba.var_a_O_aj.size();
        int n3 = 0;
        while (n3 < n2) {
            bb_0 bb_02 = (bb_0)a.ba.var_a_O_aj.elementAt(n3);
            if (at_0.ai.size() >= n2 && !((at_0)at_0.ai.elementAt((int)n3)).eS) {
                return null;
            }
            if (this.var_int_p >= bb_02.X && this.var_int_p <= bb_02.Z && this.var_int_q >= bb_02.Y && this.var_int_q <= bb_02.aa && bb_02.fm && !bb_02.fn) {
                return bb_02;
            }
            ++n3;
        }
        return null;
    }

    private boolean boolean_f() {
        if (a.a.aa.e(a.ba.pU, this.var_int_p, this.var_int_q)) {
            return false;
        }
        if (a.ba.U() && this.var_int_q >= a.ba.pN - 48) {
            return true;
        }
        if (!this.var_boolean_h && !this.var_boolean_i) {
            int n2 = a.ba.var_a_O_aj.size();
            int n3 = 0;
            while (n3 < n2) {
                bb_0 bb_02 = (bb_0)a.ba.var_a_O_aj.elementAt(n3);
                if ((a.ba.pU == 47 || a.ba.U()) && this.var_int_q <= bb_02.Y + bb_02.aa && this.var_int_p > bb_02.X && this.var_int_p < bb_02.Z) {
                    return !a.ba.U() || this.var_byte_e == 0;
                }
                if (this.var_int_p >= bb_02.X && this.var_int_p <= bb_02.Z && this.var_int_q >= bb_02.Y && this.var_int_q <= bb_02.aa && !bb_02.fm) {
                    return true;
                }
                ++n3;
            }
            return false;
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void p() {
        boolean bl2;
        if (this.var_boolean_q && this.var_int_w == 10 && this.var_int_S == 8 && this.ax > 20 && ai_0.jW % 20 == 0) {
            a.aZ.a();
            a.a.ah.s(4, 20);
        }
        if (this.var_a_bo_0_a == null) return;
        if (this.a_Z_arr_a() == null) return;
        if (this.aI >= this.a_Z_arr_a().length) return;
        if (this.var_a_bo_0_a == null) return;
        if (this.var_a_bo_0_a.rX >= 0 && this.var_a_bo_0_a.rX <= 6) {
            bl2 = true;
        } else if (this.var_a_bo_0_a.rX >= 14 && this.var_a_bo_0_a.rX <= 20) {
            bl2 = true;
        } else if (this.var_a_bo_0_a.rX >= 28 && this.var_a_bo_0_a.rX <= 34) {
            bl2 = true;
        } else {
            if (this.var_a_bo_0_a.rX < 63) return;
            if (this.var_a_bo_0_a.rX > 69) return;
            bl2 = true;
        }
        if (!bl2) return;
        if (!this.var_boolean_q) {
            if (this.var_boolean_q) return;
            if (this.var_int_p < a.am.kZ) return;
            if (this.var_int_p > a.am.kZ + ai_0.jZ) return;
        }
        if (ai_0.jW % 5 != 0) return;
        if (this.var_int_S == 9 || this.var_int_S == 10 || this.var_int_S == 11) {
            a.aZ.a();
            SoundHooks.melee(true, this.var_boolean_q);
            return;
        }
        a.aZ.a();
        SoundHooks.melee(false, this.var_boolean_q);
    }

    /*
     * Unable to fully structure code
     */
    public void void_d() {
        block267: {
            block277: {
                block276: {
                    block275: {
                        block274: {
                            block273: {
                                block272: {
                                    block271: {
                                        block270: {
                                            block269: {
                                                block268: {
                                                    block266: {
                                                        if (EgoIntroAIBlock.nativeAIGate(this) > 0L && System.currentTimeMillis() < this.blackRoseStunUntil) {
                                                            this.var_int_r = 0;
                                                            this.var_int_s = 0;
                                                            this.var_int_S = 23;
                                                            return;
                                                        }
                                                        if (!this.var_boolean_aq) break block266;
                                                        this.var_int_S = 23;
                                                        this.var_short_r = (short)(this.var_short_r + 1);
                                                        if (this.var_short_r > 150) {
                                                            this.var_boolean_aq = false;
                                                        }
                                                        break block267;
                                                    }
                                                    this.var_short_r = 0;
                                                    if (this.var_boolean_M || this.var_boolean_T) break block267;
                                                    if (this.var_a_br_0_a != null) {
                                                        if (ai_0.jW % 3 == 0) {
                                                            if (c_0.a_c_0_a().var_int_x == 1) {
                                                                this.var_a_br_0_a.tX = this.var_int_p - 20;
                                                            }
                                                            if (c_0.a_c_0_a().var_int_x == -1) {
                                                                this.var_a_br_0_a.tX = this.var_int_p + 20;
                                                            }
                                                            this.var_a_br_0_a.tT = this.var_int_q - 40;
                                                            this.var_a_br_0_a.tR = this.var_a_br_0_a.tY > this.var_int_p ? -1 : 1;
                                                            if (this.var_a_br_0_a.tX < 100) {
                                                                this.var_a_br_0_a.tX = 100;
                                                            }
                                                            if (this.var_a_br_0_a.tX > a.ba.pM - 100) {
                                                                this.var_a_br_0_a.tX = a.ba.pM - 100;
                                                            }
                                                        }
                                                        var1_1 = this.var_a_br_0_a;
                                                        var2_14 = this.var_a_br_0_a;
                                                        if (this.var_a_br_0_a.tU != var2_14.tT) {
                                                            var2_14.tW = var2_14.tT - var2_14.tU << 2;
                                                            var2_14.tV += var2_14.tW;
                                                            var2_14.tU += var2_14.tV >> 4;
                                                            var2_14.tV &= 15;
                                                        }
                                                        if (var2_14.tY != var2_14.tX) {
                                                            var2_14.ua = var2_14.tX - var2_14.tY << 2;
                                                            var2_14.tZ += var2_14.ua;
                                                            var2_14.tY += var2_14.tZ >> 4;
                                                            var2_14.tZ &= 15;
                                                        }
                                                        if (ai_0.jW % 3 == 0) {
                                                            var1_1.tS = var1_1.ck[var1_1.ue];
                                                            ++var1_1.ue;
                                                        }
                                                        if (var1_1.ue >= var1_1.ck.length) {
                                                            var1_1.ue = 0;
                                                        }
                                                    }
                                                    if (!this.var_boolean_q && this.var_long_c <= 0L && this.var_int_N != -100 && this.var_int_w != 14 && this.var_int_w != 5) {
                                                        this.a((short)this.var_int_p, (short)this.var_int_q);
                                                    }
                                                    if (this.var_boolean_K) {
                                                        ++this.au;
                                                        if (this.au == 20) {
                                                            this.au = 0;
                                                            this.var_boolean_K = false;
                                                        }
                                                    } else if (this.var_long_t > this.var_long_c) {
                                                        var1_2 = this.var_long_t - this.var_long_c >> 1;
                                                        if (var1_2 < 1L) {
                                                            var1_2 = 1L;
                                                        }
                                                        this.var_long_t -= var1_2;
                                                    } else {
                                                        this.var_long_t = this.var_long_c;
                                                    }
                                                    if (this.var_short_g != 0) {
                                                        this.var_long_q = System.currentTimeMillis();
                                                        if (this.var_long_q - this.var_long_p >= 1000L) {
                                                            this.var_long_p = System.currentTimeMillis();
                                                            this.var_short_g = (short)(this.var_short_g - 1);
                                                        }
                                                    }
                                                    if (!this.var_boolean_ao) break block268;
                                                    if (ai_0.var_long_P > this.var_long_v || this.var_int_w == 14 || this.var_int_w == 5) {
                                                        this.var_long_v = 0L;
                                                        this.var_boolean_ao = false;
                                                    }
                                                    if (this.bt == 0) {
                                                        if (this.var_boolean_ap && this.bs < 20) {
                                                            this.var_int_s = -3;
                                                            this.var_int_q += this.var_int_s;
                                                        }
                                                        this.var_int_S = this.var_byte_arr_b.length == 1 ? this.var_byte_arr_b[0] : (this.bs > this.var_byte_arr_b.length - 1 ? this.var_byte_arr_b[this.var_byte_arr_b.length - 1] : this.var_byte_arr_b[this.bs]);
                                                    } else if (this.bt == 1) {
                                                        this.var_int_S = this.var_byte_arr_c[this.bs % this.var_byte_arr_c.length];
                                                        if (a.af.a() - this.var_long_w > 0L) {
                                                            this.a(2, (short)0, null, (short)0, (short)0, (byte)0, null, (byte)0);
                                                        }
                                                        if (this.bs % 5 == 0) {
                                                            a.am.mf = 5;
                                                        }
                                                        if (this.var_byte_p == 1 && this.bs < 10 && !a.ba.c(this.var_int_p - (this.var_int_Q + 1) * this.var_int_x, this.var_int_q, this.var_int_x == 1 ? 8 : 4)) {
                                                            this.var_int_p -= this.var_int_x;
                                                        }
                                                    } else if (this.bt == 2) {
                                                        this.var_int_S = this.var_byte_arr_d.length == 1 ? this.var_byte_arr_d[0] : (this.bs > this.var_byte_arr_d.length - 1 ? this.var_byte_arr_d[this.var_byte_arr_d.length - 1] : this.var_byte_arr_d[this.bs]);
                                                        if (this.var_boolean_ap) {
                                                            this.var_int_s = 0;
                                                            this.var_int_r = 0;
                                                            this.var_int_w = 4;
                                                        }
                                                        this.var_boolean_ao = false;
                                                    }
                                                    ++this.bs;
                                                    if (this.var_boolean_f) {
                                                        this.T();
                                                    }
                                                    break block267;
                                                }
                                                if (this.var_boolean_ak && ai_0.jW % 10 == 0) {
                                                    l_0.b(new D(41, this.var_int_p, this.var_int_q, 3, 1, 1));
                                                }
                                                if (this.var_boolean_ah) {
                                                    this.var_boolean_ah = false;
                                                    l_0.b(new D(39, this.var_int_p, this.var_int_q, 3, 3, 1));
                                                }
                                                if (this.var_boolean_ai && ai_0.jW % 5 == 0) {
                                                    ax_0.a(113, this, 1);
                                                }
                                                if (this.var_boolean_ad) {
                                                    var1_3 = this.aZ + 73;
                                                    if (ai_0.jW % 5 == 0) {
                                                        this.var_a_D_a = new D(33, this.var_int_p, var1_3, 3, 3, 1);
                                                    }
                                                    if (this.var_a_D_a != null) {
                                                        this.var_a_D_a.aB();
                                                        this.var_a_D_a.eG = this.var_int_p;
                                                        this.var_a_D_a.eH = var1_3;
                                                    }
                                                }
                                                if (this.var_boolean_ae) {
                                                    if (this.var_a_D_b == null && (var1_1 = (String)ai_0.var_a_aq_d.get(String.valueOf(this.var_int_y))) != null) {
                                                        var2_14 = a.u_0.a(var1_1.trim(), ",", 0);
                                                        var3_20 = Short.parseShort(var2_14[0]);
                                                        var4_21 = Short.parseShort(var2_14[1]);
                                                        this.var_a_D_b = new D(var3_20, this.var_int_p, this.aZ + 73, 1, -1, -1);
                                                        this.var_a_D_b.var_long_K = (long)(var4_21 * 1000) + a.af.a();
                                                    }
                                                    if (this.var_a_D_b != null) {
                                                        this.var_a_D_b.aB();
                                                        this.var_a_D_b.eG = this.var_int_p;
                                                        this.var_a_D_b.eH = this.aZ;
                                                        if (this.var_a_D_b.var_long_K <= a.af.a()) {
                                                            this.var_a_D_b = null;
                                                            ai_0.var_a_aq_d.remove(String.valueOf(this.var_int_y));
                                                        }
                                                    }
                                                }
                                                if (this.var_a_c_0_a != null && this.var_a_c_0_a.var_int_q < 0) {
                                                    this.var_a_c_0_a = null;
                                                }
                                                if (this.var_boolean_ag) {
                                                    ++this.bk;
                                                }
                                                if (this.var_boolean_j && ai_0.jW % 25 == 0) {
                                                    ax_0.a(114, this, 1);
                                                }
                                                if (!this.var_boolean_af) break block269;
                                                ++this.bj;
                                                if (this.bj == 1) {
                                                    this.bj = 0;
                                                    this.var_boolean_af = false;
                                                    this.var_int_p = this.var_short_l;
                                                    this.var_int_q = this.var_short_m;
                                                    this.var_int_v = 0;
                                                    this.var_int_u = 0;
                                                    this.var_int_t = 0;
                                                    a.u_0.c("set pox x= " + this.var_short_l + " y= " + this.var_short_m);
                                                    if (this.var_byte_o == 1) {
                                                        if (this.var_boolean_q) {
                                                            this.ar = this.var_int_p;
                                                            this.as = this.var_int_q;
                                                        }
                                                        this.var_a_bT_a = null;
                                                        this.var_boolean_aj = false;
                                                        ax_0.h(173, this.var_int_p, this.var_int_q, 1);
                                                    } else {
                                                        ax_0.h(60, this.var_int_p, this.var_int_q, 1);
                                                    }
                                                    if ((a.ba.h(this.var_int_p, this.var_int_q) & 2) == 2) {
                                                        this.var_int_w = 1;
                                                        return;
                                                    }
                                                    this.var_int_w = 4;
                                                }
                                                break block267;
                                            }
                                            this.p();
                                            if (this.var_boolean_al) break block267;
                                            if (!this.var_boolean_v) break block270;
                                            if (ai_0.jW % 5 == 0) {
                                                ax_0.h(113, this.var_int_p, this.var_int_q, 1);
                                            }
                                            this.var_int_S = 23;
                                            var1_4 = System.currentTimeMillis();
                                            if (var1_4 - this.var_long_o >= 1000L) {
                                                --this.var_int_ad;
                                                this.var_long_o = var1_4;
                                                if (this.var_int_ad < 0) {
                                                    this.var_boolean_v = false;
                                                    this.var_int_ac = 0;
                                                    if (this.var_boolean_q) {
                                                        c_0.a_c_0_a().var_boolean_I = false;
                                                        a.am.a_am_a().lL = 0;
                                                        a.am.a_am_a().dD = false;
                                                    }
                                                }
                                            }
                                            if (a.ba.g(this.var_int_p / a.ba.aA, this.var_int_q / a.ba.aA) == 0) {
                                                ++this.ax;
                                                ++this.av;
                                                this.aw += this.var_boolean_N == false ? 1 : -1;
                                                if (this.av == 10) {
                                                    this.av = 0;
                                                    this.var_boolean_N = this.var_boolean_N == false;
                                                }
                                            }
                                            break block267;
                                        }
                                        if (!this.var_boolean_aa) break block271;
                                        this.var_boolean_I = true;
                                        this.var_int_S = 17;
                                        if (ai_0.jW % 5 == 0) {
                                            ax_0.h(154, this.var_int_p, this.var_int_q - 10, 2);
                                        }
                                        if (ai_0.jW % 5 == 0) {
                                            ax_0.h(1, this.var_int_p, this.var_int_q + 10, 1);
                                        }
                                        ++this.aU;
                                        if (this.aU == 500) {
                                            this.var_boolean_aa = false;
                                            this.var_boolean_I = false;
                                        }
                                        break block267;
                                    }
                                    if (!this.var_boolean_R) break block272;
                                    ++this.aU;
                                    var1_5 = a.ba.c(c_0.a_c_0_a().var_int_p, c_0.a_c_0_a().var_int_q, 2) == false;
                                    this.q();
                                    this.t();
                                    this.var_short_arr_a = null;
                                    this.var_a_bT_a = null;
                                    this.var_int_S = 17;
                                    if (var1_5 && this.var_int_D != 2) {
                                        this.var_int_S = 12;
                                    }
                                    if (this.var_int_D == 2) {
                                        if (a.ba.pU == 170) {
                                            if (ai_0.jW % 2 == 0) {
                                                if (this.var_int_x == 1) {
                                                    ax_0.h(70, this.var_int_p - 18, this.var_int_q - this.var_int_P / 2 + 8, 1);
                                                    ax_0.h(70, this.var_int_p + 23, this.var_int_q - this.var_int_P / 2 + 15, 1);
                                                } else {
                                                    ax_0.h(70, this.var_int_p + 18, this.var_int_q - this.var_int_P / 2 + 8, 1);
                                                    ax_0.h(70, this.var_int_p - 23, this.var_int_q - this.var_int_P / 2 + 15, 1);
                                                }
                                            }
                                        } else {
                                            if (ai_0.jW % 3 == 0) {
                                                ax_0.h(154, this.var_int_p, this.var_int_q - this.var_int_P / 2 + 10, 1);
                                            }
                                            if (ai_0.jW % 5 == 0) {
                                                ax_0.h(114, this.var_int_p + a.u_0.b(-20, 20), this.var_int_q + a.u_0.b(-20, 20), 1);
                                            }
                                        }
                                    }
                                    if (this.var_int_D == 1 && ai_0.jW % 2 == 0) {
                                        if (this.var_int_x == 1) {
                                            ax_0.h(70, this.var_int_p - 18, this.var_int_q - this.var_int_P / 2 + 8, 1);
                                            ax_0.h(70, this.var_int_p + 23, this.var_int_q - this.var_int_P / 2 + 15, 1);
                                        } else {
                                            ax_0.h(70, this.var_int_p + 18, this.var_int_q - this.var_int_P / 2 + 8, 1);
                                            ax_0.h(70, this.var_int_p - 23, this.var_int_q - this.var_int_P / 2 + 15, 1);
                                        }
                                    }
                                    if (this.var_int_D == 0 && ai_0.jW % 2 == 0) {
                                        if (this.var_int_x == 1) {
                                            ax_0.h(70, this.var_int_p - 18, this.var_int_q - this.var_int_P / 2 + 8, 1);
                                            ax_0.h(70, this.var_int_p + 23, this.var_int_q - this.var_int_P / 2 + 15, 1);
                                        } else {
                                            ax_0.h(70, this.var_int_p + 18, this.var_int_q - this.var_int_P / 2 + 8, 1);
                                            ax_0.h(70, this.var_int_p - 23, this.var_int_q - this.var_int_P / 2 + 15, 1);
                                        }
                                    }
                                    this.var_long_n = System.currentTimeMillis();
                                    a.u_0.c("  7.5 gong namekLazer " + this.var_java_lang_String_h + "_" + this.var_int_D);
                                    if (this.var_long_n - this.var_long_m > (long)this.var_int_ac || this.var_long_n - this.var_long_m > 10000L) {
                                        a.u_0.c("<*> 8  namekLazer gong xong " + this.var_java_lang_String_h);
                                        RoseZAssistFx.release(this);
                                        this.R();
                                        this.var_boolean_R = false;
                                        if (this.var_boolean_q) {
                                            if (this.var_int_D == 2) {
                                                a.u_0.c("<*> 9 [me] xay da xong  " + c_0.a_c_0_a().var_a_aK_a.Q);
                                                if (c_0.a_c_0_a().var_a_aK_a.a.K == 14) {
                                                    p_0.f(c_0.a_c_0_a().var_a_aK_a);
                                                } else {
                                                    c_0.a_c_0_a().void_a(a.am.var_a_bo_0_arr_a[c_0.a_c_0_a().var_a_aK_a.Q], var1_5 == false ? 0 : 1);
                                                }
                                            }
                                            if (this.var_int_D == 1) {
                                                a.u_0.c("<*> 9 [me] namec xong " + c_0.a_c_0_a().var_a_aK_a.Q);
                                                this.var_boolean_O = true;
                                                c_0.a_c_0_a().void_a(a.am.var_a_bo_0_arr_a[c_0.a_c_0_a().var_a_aK_a.Q], var1_5 == false ? 0 : 1);
                                            }
                                            if (this.var_int_D == 0) {
                                                a.u_0.c("<*> 9 [me] namec xong " + c_0.a_c_0_a().var_a_aK_a.Q);
                                                c_0.a_c_0_a().void_a(a.am.var_a_bo_0_arr_a[c_0.a_c_0_a().var_a_aK_a.Q], var1_5 == false ? 0 : 1);
                                            }
                                            if (c_0.a_c_0_a().var_a_aK_a.Q >= 77 && c_0.a_c_0_a().var_a_aK_a.Q <= 83) {
                                                a.aY.a().j((byte)4);
                                            }
                                            var2_15 = c_0.a_c_0_a().var_a_aK_a.Q;
                                        } else {
                                            if (this.var_int_D == 2) {
                                                this.void_a(a.am.var_a_bo_0_arr_a[this.var_int_X], var1_5 == false ? 0 : 1);
                                                a.u_0.c("<*> 10 xay da xong 111   " + this.var_int_X);
                                            }
                                            if (this.var_int_D == 1) {
                                                this.void_a(a.am.var_a_bo_0_arr_a[this.var_int_X], var1_5 == false ? 0 : 1);
                                                a.u_0.c("<*> 10 C_NAMEC xong 222   " + this.var_int_X);
                                            }
                                            if (this.var_int_D == 0) {
                                                this.void_a(a.am.var_a_bo_0_arr_a[this.var_int_X], var1_5 == false ? 0 : 1);
                                                a.u_0.c("<*> 10  C_TRAIDAT xong 333   " + this.var_int_X);
                                            }
                                            var2_15 = this.var_int_X;
                                        }
                                        if (this.var_int_D == 2 && this.var_int_w != 14 && this.var_int_w != 5 && (var2_15 < 77 || var2_15 > 83)) {
                                            a.am.a_am_a().n(this.var_int_p, this.var_int_q);
                                        }
                                        a.u_0.c("<*> 11 Ho\u00e0n th\u00e0nh skill not focus -  STAND");
                                    }
                                    ++this.aU;
                                    if (this.aU == 500) {
                                        this.R();
                                    }
                                    break block267;
                                }
                                if (!this.var_boolean_Q) break block273;
                                this.q();
                                this.t();
                                this.var_short_arr_a = null;
                                this.var_a_bT_a = null;
                                ++this.aT;
                                if (a.ba.c(this.var_int_p, this.var_int_q - this.var_int_P, 8192)) {
                                    this.R();
                                } else {
                                    if (this.aT == 20) {
                                        this.var_long_m = System.currentTimeMillis();
                                    }
                                    a.u_0.c("<*> 11 g\u1ed3ng qua cau kinh khi  " + this.var_java_lang_String_h);
                                    if (this.aT <= 20) {
                                        if (this.var_int_w != 14) {
                                            this.var_int_w = 3;
                                        }
                                        this.var_int_s = -3;
                                        this.var_int_q += this.var_int_s;
                                        this.var_int_S = 7;
                                    } else {
                                        this.var_long_n = System.currentTimeMillis();
                                        if (this.var_long_n - this.var_long_m <= (long)this.var_int_ac && this.var_long_n - this.var_long_m <= 10000L) {
                                            this.var_int_S = 32;
                                            if (this.var_int_D == 0 && ai_0.jW % 3 == 0) {
                                                ax_0.h(153, this.var_int_p, this.var_int_q - this.var_int_P, 2);
                                            }
                                            if (a.ba.pU == 170 && (this.var_int_D == 2 || this.var_int_D == 1) && ai_0.jW % 3 == 0) {
                                                ax_0.h(153, this.var_int_p, this.var_int_q - this.var_int_P, 2);
                                            }
                                            ++this.aU;
                                            if (this.aU == 500) {
                                                this.R();
                                            }
                                        } else {
                                            a.u_0.c("<*> 12 k\u1ebft th\u00fac skill  qua cau kinh khi \tFLY " + this.var_java_lang_String_h);
                                            this.var_boolean_Q = false;
                                            if (this.var_boolean_q) {
                                                this.var_boolean_O = true;
                                                var1_6 = a.ba.c(c_0.a_c_0_a().var_int_p, c_0.a_c_0_a().var_int_q, 2);
                                                this.var_boolean_P = true;
                                                this.void_a(a.am.var_a_bo_0_arr_a[c_0.a_c_0_a().var_a_aK_a.Q], var1_6 != false ? 0 : 1);
                                            } else if (a.ba.pU == 170) {
                                                this.var_boolean_O = true;
                                                this.var_boolean_P = true;
                                                var1_7 = a.ba.c(this.var_int_p, this.var_int_q, 2);
                                                this.void_a(a.am.var_a_bo_0_arr_a[this.var_int_X], var1_7 != false ? 0 : 1);
                                            }
                                        }
                                    }
                                }
                                break block267;
                            }
                            if (this.var_boolean_q && ai_0.cj) {
                                if (this.var_a_c_0_a != null && this.var_a_c_0_a.var_int_y >= 0 && this.var_a_c_0_a.var_int_p > 100 && this.var_a_c_0_a.var_int_p < a.ba.pM - 100 && this.a_bb_0_b() == null && this.a_bb_0_a() == null && !this.boolean_l() && a.ba.pU != 51 && a.ba.pU != 52 && ai_0.var_a_aa_0_a.var_a_O_C.size() > 0 && a.am.a_am_a().var_a_B_a == null) {
                                    var1_8 = Math.abs(this.var_int_p - this.var_a_c_0_a.var_int_p);
                                    var2_16 = Math.abs(this.var_int_q - this.var_a_c_0_a.var_int_q);
                                    if (var1_8 < 60 && var2_16 < 40) {
                                        if (this.var_a_bl_0_a == null) {
                                            this.var_a_bl_0_a = new bl_0(a.aA.ci, 11111);
                                            this.var_a_bl_0_a.ga = false;
                                        }
                                        this.var_a_bl_0_a.tH = this.var_a_c_0_a.var_int_p - a.am.kZ;
                                        this.var_a_bl_0_a.tI = this.var_a_c_0_a.var_int_q - this.var_a_c_0_a.var_int_P - 30 - a.am.la;
                                    } else {
                                        this.var_a_bl_0_a = null;
                                    }
                                } else {
                                    this.var_a_bl_0_a = null;
                                }
                            }
                            if (this.var_boolean_f) {
                                this.T();
                            }
                            if (this.var_boolean_h) break block267;
                            if (this.var_a_m_0_a != null) {
                                this.var_a_m_0_a.aJ();
                            }
                            if (this.var_int_n > 0) {
                                --this.var_int_n;
                            }
                            if (this.var_byte_f > 0 && ai_0.jW % 2 == 0) {
                                this.var_byte_f = (byte)(this.var_byte_f - 1);
                                if (this.var_byte_f == 30 || this.var_byte_f == 60) {
                                    this.var_byte_f = 0;
                                }
                            }
                            this.t();
                            if (this.var_a_m_b != null) {
                                if (this.var_int_Y != 0) {
                                    --this.var_int_Y;
                                }
                                if (this.var_int_Y == 0) {
                                    this.var_a_m_b.cC = this.var_int_x == 1 ? this.var_int_p - 30 : this.var_int_p + 30;
                                    this.var_a_m_b.cD = this.var_int_q - 60;
                                    var1_9 = this.var_a_m_b.cC - this.var_a_m_b.cp;
                                    var2_17 = this.var_a_m_b.cD - this.var_a_m_b.cq;
                                    this.var_a_m_b.cp += var1_9 / 4;
                                    this.var_a_m_b.cq += var2_17 / 4;
                                    this.var_a_m_b.cw = this.var_int_x;
                                }
                            }
                            if (this.var_a_bx_0_a != null) {
                                this.var_a_bx_0_a.fg();
                            }
                            if (this.var_a_aO_a != null) {
                                this.var_a_aO_a.ds();
                            }
                            this.q();
                            if (this.bi == 0) break block274;
                            if (ai_0.jW % 5 == 0) {
                                l_0.b(new D(32, this.var_int_p, this.var_int_q + 24, 3, 5, 1));
                            }
                            break block267;
                        }
                        if (this.var_boolean_ai || this.var_boolean_ak) break block267;
                        if (!this.var_boolean_ac) break block275;
                        if (this.var_a_c_0_d != null && (this.var_a_c_0_d.var_int_w == 14 || this.var_a_c_0_d.var_int_w == 5)) {
                            this.ab();
                        }
                        if (this.var_a_m_c != null && this.var_a_m_c.cy == 1) {
                            this.ab();
                        }
                        if (this.var_boolean_q && this.var_int_w == 2 && this.var_a_bT_a != null) {
                            this.var_boolean_ac = false;
                            this.var_a_c_0_d = null;
                            this.var_a_m_c = null;
                        }
                        this.var_int_S = a.ba.c(this.var_int_p, this.var_int_q, 2) ? 16 : 31;
                        break block267;
                    }
                    if (this.var_long_c > 0L) {
                        var1_10 = 0;
                        while (var1_10 < this.var_a_O_c.size()) {
                            var2_18 = (F)this.var_a_O_c.elementAt(var1_10);
                            if (ai_0.cr) {
                                this.var_long_c += (long)var2_18.A;
                                this.var_long_b += (long)var2_18.A;
                            }
                            ++var1_10;
                        }
                        if (this.var_int_L > 0 && ai_0.cs) {
                            this.var_long_c += (long)this.var_int_L;
                        }
                        if (this.var_int_M > 0 && ai_0.cs) {
                            this.var_long_b += (long)this.var_int_M;
                        }
                        if (this.var_long_c > this.var_long_d) {
                            this.var_long_c = this.var_long_d;
                        }
                        if (this.var_long_b > this.var_long_e) {
                            this.var_long_b = this.var_long_e;
                        }
                    }
                    if (this.var_boolean_p) {
                        a.am.lf = this.var_int_p - a.am.kQ;
                        a.am.lg = this.var_int_q - a.am.kT - 1;
                        if (!ai_0.ck) {
                            a.am.lf += a.am.kY * this.var_int_x;
                        }
                    }
                    this.var_int_j = (this.var_int_j + 1) % 100;
                    if (!this.var_boolean_q) break block276;
                    if (this.var_a_c_0_a != null && !a.am.U.contains(this.var_a_c_0_a)) {
                        this.var_a_c_0_a = null;
                    }
                    if (this.var_int_p < 10) {
                        this.var_int_r = 0;
                        this.var_int_p = 10;
                    } else if (this.var_int_p > a.ba.pM - 10) {
                        this.var_int_p = a.ba.pM - 10;
                        this.var_int_r = 0;
                    }
                    if (!c_0.var_boolean_F && this.boolean_f()) {
                        a.aY.a().eb();
                        if (a.a.aa.aI()) {
                            return;
                        }
                        if (a.ba.R()) {
                            a.aY.a().el();
                            c_0.var_boolean_F = true;
                        } else {
                            a.aY.a().ea();
                        }
                        c_0.var_boolean_G = true;
                        c_0.var_boolean_F = true;
                        ai_0.cx();
                        ai_0.cw();
                        a.aU.dC();
                        return;
                    }
                    if (this.var_int_w != 4 && a.u_0.j(this.var_int_p - this.ar) + a.u_0.j(this.var_int_q - this.as) >= 70 && this.var_int_q - this.as <= 0 && this.var_boolean_q) {
                        a.aY.a().eb();
                    }
                    if (this.var_boolean_I) {
                        this.var_a_bT_a = null;
                    }
                    if (this.var_a_bT_a != null) {
                        if (c_0.int_a(this.var_int_p - this.var_a_bT_a.uf) <= 16 && c_0.int_a(this.var_int_q - this.var_a_bT_a.ug) <= 16) {
                            this.var_int_p = (this.var_a_bT_a.uf + this.var_int_p) / 2;
                            this.var_int_q = this.var_a_bT_a.ug;
                            this.var_a_bT_a = null;
                            a.am.var_a_am_a.dA = false;
                            this.r();
                            this.var_int_s = 0;
                            this.var_int_r = 0;
                            if ((a.ba.h(this.var_int_p, this.var_int_q) & 2) == 2) {
                                this.var_int_w = 1;
                            } else {
                                this.E();
                                this.K();
                            }
                            a.aY.a().eb();
                        } else {
                            v0 = this.var_int_x = this.var_a_bT_a.uf > this.var_int_p ? 1 : -1;
                            if (a.ba.c(this.var_int_p, this.var_int_q, 2)) {
                                this.var_int_w = 2;
                                if (this.var_a_bT_a != null) {
                                    v1 = this;
                                    this.var_int_r = NamekCycle.speed(v1, v1.var_int_H) * this.var_int_x;
                                    this.var_int_s = 0;
                                }
                                if (c_0.int_a(this.var_int_p - this.var_a_bT_a.uf) <= 10) {
                                    if (this.var_a_bT_a.ug > this.var_int_q) {
                                        if (this.var_a_bT_a.ug > this.var_int_q) {
                                            var1_11 = false;
                                            var2_19 = this.var_int_x == 1 ? 1 : -1;
                                            var3_20 = 0;
                                            while (var3_20 < 2) {
                                                if (a.ba.c(this.var_a_bT_a.uf + this.var_int_Q * var2_19, this.var_int_q + this.var_int_R * var3_20, 2)) {
                                                    var1_11 = true;
                                                    break;
                                                }
                                                ++var3_20;
                                            }
                                            if (var1_11) {
                                                this.var_a_bT_a = null;
                                                a.am.var_a_am_a.dA = false;
                                                this.var_int_w = 1;
                                                this.var_int_s = 0;
                                                this.var_int_r = 0;
                                                this.r();
                                            } else {
                                                a.aZ.a();
                                                a.a.ah.s(1, 20);
                                                this.var_int_p = this.var_a_bT_a.uf;
                                                this.var_int_w = 10;
                                                this.var_int_s = -5;
                                                this.var_int_r = 0;
                                                a.u_0.c("Jum lun");
                                            }
                                        }
                                    } else {
                                        a.aZ.a();
                                        a.a.ah.s(1, 20);
                                        this.var_int_p = this.var_a_bT_a.uf;
                                        this.var_int_w = 10;
                                        this.var_int_s = -5;
                                        this.var_int_r = 0;
                                    }
                                }
                                if (this.var_int_x == 1) {
                                    if (a.ba.c(this.var_int_p + this.var_int_Q, this.var_int_q - this.var_int_R, 4)) {
                                        v2 = this;
                                        this.var_int_r = NamekCycle.speed(v2, v2.var_int_H) * this.var_int_x;
                                        this.var_int_w = 10;
                                        this.var_int_s = -5;
                                    }
                                } else if (a.ba.c(this.var_int_p - this.var_int_Q - 1, this.var_int_q - this.var_int_R, 8)) {
                                    v3 = this;
                                    this.var_int_r = NamekCycle.speed(v3, v3.var_int_H) * this.var_int_x;
                                    this.var_int_w = 10;
                                    this.var_int_s = -5;
                                }
                            } else {
                                if (this.var_a_bT_a.ug < this.var_int_q + 10) {
                                    this.var_int_w = 10;
                                    this.var_int_s = -5;
                                    if (c_0.int_a(this.var_int_q - this.var_a_bT_a.ug) <= 10) {
                                        this.var_int_q = this.var_a_bT_a.ug;
                                        this.var_int_s = 0;
                                    }
                                    if (c_0.int_a(this.var_int_p - this.var_a_bT_a.uf) <= 10) {
                                        this.var_int_r = 0;
                                    } else {
                                        v4 = this;
                                        this.var_int_r = NamekCycle.speed(v4, v4.var_int_H) * this.var_int_x;
                                    }
                                } else if (a.ba.c(this.var_int_p, this.var_int_q, 2)) {
                                    this.var_a_bT_a = null;
                                    a.am.var_a_am_a.dA = false;
                                    this.var_int_w = 1;
                                    this.var_int_s = 0;
                                    this.var_int_r = 0;
                                    this.r();
                                } else {
                                    if (this.var_int_w == 10 || this.var_int_w == 2) {
                                        this.var_int_s = 0;
                                    }
                                    this.var_int_w = 4;
                                }
                                if (this.var_a_bT_a.ug > this.var_int_q) {
                                    if (this.var_int_x == 1) {
                                        if (a.ba.c(this.var_int_p + this.var_int_Q, this.var_int_q - this.var_int_R, 4)) {
                                            this.var_int_s = 0;
                                            this.var_int_r = 0;
                                            this.var_int_w = 4;
                                            this.var_a_bT_a = null;
                                            a.am.var_a_am_a.dA = false;
                                            this.r();
                                        }
                                    } else if (a.ba.c(this.var_int_p - this.var_int_Q - 1, this.var_int_q - this.var_int_R, 8)) {
                                        this.var_int_s = 0;
                                        this.var_int_r = 0;
                                        this.var_int_w = 4;
                                        this.var_a_bT_a = null;
                                        a.am.var_a_am_a.dA = false;
                                        this.r();
                                    }
                                }
                            }
                        }
                    }
                    this.U();
                    break block277;
                }
                this.s();
                if (this.var_int_w != 1 && this.var_int_w != 6) break block277;
                var1_12 = false;
                if (this.var_a_bT_a == null) ** GOTO lbl-1000
                if (c_0.int_a(this.var_a_bT_a.uf - this.var_int_p) < 17 && c_0.int_a(this.var_a_bT_a.ug - this.var_int_q) < 25) {
                    this.var_int_p = this.var_a_bT_a.uf;
                    this.var_int_q = this.var_a_bT_a.ug;
                    this.var_a_bT_a = null;
                    if ((a.ba.h(this.var_int_p, this.var_int_q) & 2) == 2) {
                        this.var_int_w = 1;
                        this.var_int_v = 0;
                        ai_0.a().a(-1, this.var_int_p - -8, this.var_int_q);
                        ai_0.a().a(1, this.var_int_p - 8, this.var_int_q);
                    } else {
                        this.var_int_w = 4;
                        this.var_int_s = 0;
                        this.var_int_t = 0;
                    }
                    var1_12 = true;
                } else if (this.ba != 10 && this.var_int_S != 8 || this.var_a_O_f.size() <= 0) {
                    if (this.var_int_q == this.var_a_bT_a.ug) {
                        if (this.var_int_p != this.var_a_bT_a.uf) {
                            this.var_int_p = (this.var_int_p + this.var_a_bT_a.uf) / 2;
                            this.var_int_S = ai_0.jW % 5 + 2;
                        }
                    } else if (this.var_int_q < this.var_a_bT_a.ug) {
                        this.var_int_S = 12;
                        this.var_int_p = (this.var_int_p + this.var_a_bT_a.uf) / 2;
                        if (this.var_int_s < 0) {
                            this.var_int_s = 0;
                        }
                        this.var_int_q += this.var_int_s;
                        if ((a.ba.h(this.var_int_p, this.var_int_q) & 2) == 2) {
                            ai_0.a().a(-1, this.var_int_p - -8, this.var_int_q);
                            ai_0.a().a(1, this.var_int_p - 8, this.var_int_q);
                        }
                        ++this.var_int_s;
                        if (this.var_int_s > 16) {
                            this.var_int_q = (this.var_int_q + this.var_a_bT_a.ug) / 2;
                        }
                    } else {
                        this.var_int_S = 7;
                        this.var_int_p = (this.var_int_p + this.var_a_bT_a.uf) / 2;
                        this.var_int_q = (this.var_int_q + this.var_a_bT_a.ug) / 2;
                    }
                } else lbl-1000:
                // 2 sources

                {
                    var1_12 = true;
                }
                if (var1_12 && this.var_a_O_f.size() > 0) {
                    this.var_a_bT_a = (bT)this.var_a_O_f.firstElement();
                    this.var_a_O_f.o(0);
                    if (this.var_a_bT_a.uh == 2) {
                        if ((a.ba.h(this.var_int_p, this.var_int_q + 12) & 2) != 2) {
                            this.var_int_w = 10;
                            this.var_int_t = 0;
                            this.var_int_u = 0;
                            this.var_int_r = -(this.var_int_p - this.var_a_bT_a.uf) / 10;
                            this.var_int_s = -(this.var_int_q - this.var_a_bT_a.ug) / 10;
                            if (this.var_int_p - this.var_a_bT_a.uf > 0) {
                                this.var_int_x = -1;
                            } else if (this.var_int_p - this.var_a_bT_a.uf < 0) {
                                this.var_int_x = 1;
                            }
                        } else {
                            this.var_int_w = 2;
                            if (this.var_int_p - this.var_a_bT_a.uf > 0) {
                                this.var_int_x = -1;
                            } else if (this.var_int_p - this.var_a_bT_a.uf < 0) {
                                this.var_int_x = 1;
                            }
                            v5 = this;
                            this.var_int_r = NamekCycle.speed(v5, v5.var_int_H) * this.var_int_x;
                            this.var_int_s = 0;
                        }
                    } else if (this.var_a_bT_a.uh == 3) {
                        if ((a.ba.h(this.var_int_p, this.var_int_q + 23) & 2) != 2) {
                            this.var_int_w = 10;
                            this.var_int_t = 0;
                            this.var_int_u = 0;
                            this.var_int_r = -(this.var_int_p - this.var_a_bT_a.uf) / 10;
                            this.var_int_s = -(this.var_int_q - this.var_a_bT_a.ug) / 10;
                            if (this.var_int_p - this.var_a_bT_a.uf > 0) {
                                this.var_int_x = -1;
                            } else if (this.var_int_p - this.var_a_bT_a.uf < 0) {
                                this.var_int_x = 1;
                            }
                        } else {
                            this.var_int_w = 3;
                            ai_0.a().a(-1, this.var_int_p - -8, this.var_int_q);
                            ai_0.a().a(1, this.var_int_p - 8, this.var_int_q);
                            if (this.var_int_p - this.var_a_bT_a.uf > 0) {
                                this.var_int_x = -1;
                            } else if (this.var_int_p - this.var_a_bT_a.uf < 0) {
                                this.var_int_x = 1;
                            }
                            this.var_int_r = c_0.int_a(this.var_int_p - this.var_a_bT_a.uf) / 10 * this.var_int_x;
                            this.var_int_s = -10;
                        }
                    } else if (this.var_a_bT_a.uh == 4) {
                        this.var_int_w = 4;
                        if (this.var_int_p - this.var_a_bT_a.uf > 0) {
                            this.var_int_x = -1;
                        } else if (this.var_int_p - this.var_a_bT_a.uf < 0) {
                            this.var_int_x = 1;
                        }
                        this.var_int_r = c_0.int_a(this.var_int_p - this.var_a_bT_a.uf) / 9 * this.var_int_x;
                        this.var_int_s = 0;
                    } else {
                        this.var_int_p = this.var_a_bT_a.uf;
                        this.var_int_q = this.var_a_bT_a.ug;
                        this.var_a_bT_a = null;
                    }
                }
            }
            switch (this.var_int_w) {
                case 1: {
                    this.A();
                    break;
                }
                case 2: {
                    this.B();
                    break;
                }
                case 3: {
                    this.D();
                    break;
                }
                case 4: {
                    this.F();
                    break;
                }
                case 5: {
                    this.u();
                    break;
                }
                case 6: {
                    if (this.var_byte_h <= 0) {
                        this.var_int_S = 0;
                    } else if (this.ba == 10) {
                        this.var_int_p += this.var_int_r;
                    } else if (this.var_int_S <= 1) {
                        ++this.var_int_t;
                        this.var_int_S = this.var_int_t > 6 ? 0 : 1;
                        if (this.var_int_t > 10) {
                            this.var_int_t = 0;
                        }
                    }
                    if (this.var_int_S != 7 && this.var_int_S != 12 && (a.ba.h(this.var_int_p, this.var_int_q + 1) & 2) != 2) {
                        this.var_int_r = 0;
                        this.var_int_s = 0;
                        this.var_int_w = 4;
                        this.var_int_S = 7;
                    }
                    if (this.var_boolean_q) break;
                    ++this.var_int_v;
                    if (this.var_int_v > 10) {
                        if ((a.ba.h(this.var_int_p, this.var_int_q + 1) & 2) != 2) {
                            this.var_int_q += 5;
                        } else {
                            this.var_int_S = 0;
                        }
                    }
                    if (this.var_int_v <= 50) break;
                    this.var_int_v = 0;
                    this.var_a_bT_a = null;
                }
                default: {
                    break;
                }
                case 9: {
                    this.x();
                    break;
                }
                case 10: {
                    this.G();
                    break;
                }
                case 12: {
                    this.w();
                    break;
                }
                case 14: {
                    ++this.var_int_t;
                    if (this.var_int_t > 30) {
                        this.var_int_t = 0;
                    }
                    if (this.var_int_t % 15 < 5) {
                        this.var_int_S = 0;
                        break;
                    }
                    this.var_int_S = 1;
                    break;
                }
                case 16: {
                    this.v();
                }
            }
            if (this.var_byte_h > 0) {
                this.var_int_S = 23;
                this.var_byte_h = (byte)(this.var_byte_h - 1);
            }
            if (this.var_short_h != 0 || this.var_short_i != 0) {
                this.a(this.var_short_h, this.var_short_i);
                this.var_short_h = 0;
                this.var_short_i = 0;
            }
            if (this.var_short_arr_a != null) {
                if (this.var_short_arr_a[0] == 0) {
                    this.var_short_arr_a[0] = (short)(this.var_short_arr_a[0] + 1);
                    ax_0.a(60, this, 1);
                } else if (this.var_short_arr_a[0] < 10) {
                    this.var_short_arr_a[0] = (short)(this.var_short_arr_a[0] + 1);
                } else {
                    this.var_int_p = this.var_short_arr_a[1];
                    this.var_int_q = this.var_short_arr_a[2];
                    this.var_short_arr_a = null;
                    ax_0.a(60, this, 1);
                    if (this.var_boolean_q) {
                        if ((a.ba.h(this.var_int_p, this.var_int_q) & 2) != 2) {
                            this.var_int_w = 4;
                            c_0.a_c_0_a().b(a.am.var_a_bo_0_arr_a[38], 1);
                        } else {
                            a.aY.a().eb();
                            c_0.a_c_0_a().b(a.am.var_a_bo_0_arr_a[38], 0);
                        }
                    }
                }
            }
            if (this.var_int_w != 10) {
                this.aw = 0;
            }
            if (this.var_boolean_w) {
                this.var_int_S = 17;
                if (ai_0.jW % 4 == 0) {
                    ax_0.h(1, this.var_int_p, this.var_int_q + ai_0.ko, 1);
                }
                if (this.var_boolean_q && (var1_13 = System.currentTimeMillis()) - this.var_long_m >= 1000L) {
                    a.u_0.c("%= " + this.var_a_aK_a.R);
                    this.var_long_m = var1_13;
                    this.var_long_c += this.var_long_d * (long)this.var_a_aK_a.R / 100L;
                    this.var_long_b += this.var_long_e * (long)this.var_a_aK_a.R / 100L;
                    if (this.var_long_c < this.var_long_d) {
                        a.am.a("+" + this.var_long_d * (long)this.var_a_aK_a.R / 100L + " " + a.aA.fH, this.var_int_p, this.var_int_q - this.var_int_P - 20, 0, -1, 9);
                    }
                    if (this.var_long_b < this.var_long_e) {
                        a.am.a("+" + this.var_long_e * (long)this.var_a_aK_a.R / 100L + " " + a.aA.fI, this.var_int_p, this.var_int_q - this.var_int_P - 20, 0, -2, 10);
                    }
                    a.aY.a().j((byte)2);
                }
            }
            if (this.var_boolean_x) {
                if (this.var_boolean_q) {
                    c_0.var_boolean_G = true;
                    this.var_int_w = 3;
                    this.var_int_s = -8;
                    if (this.var_int_q <= a.ba.pN - 240) {
                        this.var_boolean_x = false;
                        c_0.var_boolean_G = false;
                        this.var_int_w = 4;
                    }
                } else {
                    this.var_int_w = 3;
                    this.var_int_s = -8;
                    if (this.var_int_q <= a.ba.pN - 240) {
                        this.var_int_s = 0;
                        this.var_boolean_x = false;
                        this.var_int_s = 0;
                        this.var_int_w = 1;
                    }
                }
            }
            this.H();
            this.ai();
            if (this.aB == 934) {
                if (ai_0.var_long_P - this.var_long_u > 0L) {
                    ++this.bq;
                    if (this.bq > this.var_int_arr_h.length - 1) {
                        this.bq = 0;
                        this.var_long_u = ai_0.var_long_P + (long)a.u_0.b(2000, 3500);
                        this.var_int_arr_h = this.var_int_arr_g;
                        if (a.u_0.g(2) == 0) {
                            this.var_int_arr_h = this.var_int_arr_f;
                        }
                    }
                } else {
                    this.bq = 0;
                }
            }
            this.aj();
        }
    }

    private void q() {
        if (this.var_a_ba_0_arr_a != null) {
            int n2 = 0;
            while (n2 < this.var_a_ba_0_arr_a.length) {
                if (this.var_a_ba_0_arr_a[n2] != null) {
                    if (this.var_a_ba_0_arr_a[n2].var_a_m_h != null) {
                        if (!this.var_a_ba_0_arr_a[n2].fP) {
                            this.var_a_ba_0_arr_a[n2].var_a_m_h.void_e();
                            this.var_a_ba_0_arr_a[n2].var_a_m_h.var_a_c_0_g = this;
                            if (this.var_boolean_q) {
                                c_0.a_c_0_a();
                                c_0.a_c_0_a();
                                new Random().nextInt(11);
                            }
                            int n3 = this.var_a_ba_0_arr_a[n2].var_a_m_h.cm >> 1;
                            if (this.var_a_ba_0_arr_a[n2].var_a_m_h.p()) {
                                n3 = this.var_a_ba_0_arr_a[n2].var_a_m_h.int_b() + 20;
                            }
                            a.am.b(this.var_a_ba_0_arr_a[n2].var_a_m_h.cp, this.var_a_ba_0_arr_a[n2].var_a_m_h.cq - n3, this.var_int_x);
                            this.var_a_ba_0_arr_a[n2].fP = true;
                        }
                    } else if (this.var_a_ba_0_arr_a[n2].t != null && !this.var_a_ba_0_arr_a[n2].fP) {
                        if (this.var_a_ba_0_arr_a[n2].t.var_int_y >= 0) {
                            this.var_a_ba_0_arr_a[n2].t.Y();
                        }
                        a.am.b(this.var_a_ba_0_arr_a[n2].t.var_int_p, this.var_a_ba_0_arr_a[n2].t.var_int_q - (this.var_a_ba_0_arr_a[n2].t.var_int_P >> 1), this.var_int_x);
                        this.var_a_ba_0_arr_a[n2].fP = true;
                    }
                    ++this.var_a_ba_0_arr_a[n2].sW;
                    if (this.var_a_ba_0_arr_a[n2].sW >= this.var_a_ba_0_arr_a[n2].var_a_bv_h.a.length) {
                        this.var_a_ba_0_arr_a[n2] = null;
                    }
                }
                ++n2;
            }
        }
        if (this.aH >= 0 && this.var_a_bv_b != null && ai_0.jW % 2 == 0) {
            ++this.aH;
            if (this.aH >= this.var_a_bv_b.a.length) {
                this.aH = -1;
                this.var_a_bv_b = null;
            }
        }
    }

    private void r() {
        if (this.var_a_bl_0_b != null) {
            bl_0 bl_02 = this.var_a_bl_0_b;
            this.var_a_bl_0_b = null;
            bl_02.eY();
        }
    }

    private void s() {
        if (ai_0.jW % 20 == 0 && this.var_int_y >= 0) {
            c_0 c_02;
            this.var_boolean_t = true;
            int n2 = 0;
            while (n2 < a.am.U.size()) {
                c_02 = null;
                try {
                    c_02 = (c_0)a.am.U.elementAt(n2);
                }
                catch (Exception exception) {}
                if (c_02 != null && !c_02.equals(this) && (c_02.var_int_q == this.var_int_q && a.u_0.j(c_02.var_int_p - this.var_int_p) < 35 || this.var_int_q - c_02.var_int_q < 32 && this.var_int_q - c_02.var_int_q > 0 && a.u_0.j(c_02.var_int_p - this.var_int_p) < 24)) {
                    this.var_boolean_t = false;
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < a.am.var_a_O_Y.size()) {
                c_02 = null;
                try {
                    c_02 = (bv_0)a.am.var_a_O_Y.elementAt(n2);
                }
                catch (Exception exception) {}
                if (c_02 != null && ((bv_0)c_02).q == this.var_int_q && a.u_0.j(((bv_0)c_02).p - this.var_int_p) < 24) {
                    this.var_boolean_t = false;
                }
                ++n2;
            }
        }
    }

    private void t() {
        if (this.var_int_w != 14 && this.var_int_w != 5) {
            Z[] zArray;
            if (this.var_a_bo_0_a != null && (this.var_a_c_0_a != null && this.boolean_b(this.var_a_c_0_a) && this.var_a_c_0_a.var_int_w == 14 || this.var_a_m_a != null && this.var_a_m_a.cy == 0)) {
                if (!this.var_boolean_q) {
                    this.var_int_w = (a.ba.h(this.var_int_p, this.var_int_q) & 2) == 2 ? 1 : 6;
                    this.var_int_v = 0;
                }
                this.aI = 0;
                this.var_a_bo_0_a = null;
                this.var_a_bo_0_b = null;
                this.var_a_bv_e = null;
                this.var_a_bv_d = null;
                this.var_a_bv_c = null;
                this.aL = 0;
                this.aK = 0;
                this.aJ = 0;
                this.var_a_m_a = null;
                this.var_a_c_0_a = null;
                this.var_a_ba_0_arr_a = null;
                this.var_a_bT_a = null;
                this.var_a_bx_0_a = null;
                if ((a.ba.h(this.var_int_p, this.var_int_q) & 2) != 2) {
                    this.at = 5;
                }
            }
            if (this.var_a_bo_0_a != null && this.var_a_bx_0_a == null && this.a_Z_arr_a() != null && this.aI >= this.a_Z_arr_a().length) {
                if (!this.var_boolean_q) {
                    this.var_int_w = (a.ba.h(this.var_int_p, this.var_int_q) & 2) == 2 ? 1 : 6;
                    this.var_int_v = 0;
                }
                this.aI = 0;
                this.var_a_bo_0_a = null;
                this.var_a_bo_0_b = null;
                this.var_a_bv_e = null;
                this.var_a_bv_d = null;
                this.var_a_bv_c = null;
                this.aL = 0;
                this.aK = 0;
                this.aJ = 0;
                this.var_a_bx_0_a = null;
                if ((a.ba.h(this.var_int_p, this.var_int_q) & 2) != 2) {
                    this.at = 5;
                }
            }
            if ((zArray = this.a_Z_arr_a()) != null && this.aI >= 0 && this.aI <= zArray.length - 1) {
                if (zArray[this.aI].hq != 0) {
                    this.var_a_bv_c = a.am.var_a_bv_arr_a[zArray[this.aI].hq - 1];
                    this.aP = 0;
                    this.aM = 0;
                    this.aJ = 0;
                }
                if (zArray[this.aI].ht != 0) {
                    this.var_a_bv_d = a.am.var_a_bv_arr_a[zArray[this.aI].ht - 1];
                    this.aQ = 0;
                    this.aN = 0;
                    this.aK = 0;
                }
                if (zArray[this.aI].hw != 0) {
                    this.var_a_bv_e = a.am.var_a_bv_arr_a[zArray[this.aI].hw - 1];
                    this.aR = 0;
                    this.aO = 0;
                    this.aL = 0;
                }
                int n2 = this.aI;
                if (zArray != null && zArray[n2] != null && n2 >= 0 && n2 <= zArray.length - 1 && zArray[n2].hz != 0) {
                    int n3 = zArray[n2].hz;
                    if (zArray[n2].hz >= 100) {
                        aV aV2 = this.var_a_m_a == null ? this.var_a_c_0_a : this.var_a_m_a;
                        if (aV2 != null) {
                            int n4;
                            int n5;
                            int n6 = a.u_0.j(aV2.int_a() - this.var_int_p);
                            if (n6 > (n5 = a.u_0.j(aV2.int_b() - this.var_int_q)) * 4) {
                                n4 = 0;
                            } else {
                                n4 = aV2.int_b() < this.var_int_q ? -3 : 3;
                                if (aV2 instanceof bi_0) {
                                    aV2 = (bi_0)aV2;
                                    if (((bi_0)aV2).fq) {
                                        n4 = -20;
                                    }
                                }
                            }
                            this.var_a_aO_a = new aO(this, n3 - 100, this.var_a_bo_0_b, this.var_int_p + (zArray[n2].hA - 10) * this.var_int_x, this.var_int_q + zArray[n2].hB + n4);
                            if (this.var_a_aK_a != null) {
                                if (this.var_a_aK_a.a.K == 1) {
                                    a.aZ.a();
                                    a.a.ah.s(19, 100);
                                } else if (this.var_a_aK_a.a.K == 3) {
                                    a.aZ.a();
                                    a.a.ah.s(15, 30);
                                } else if (this.var_a_aK_a.a.K == 5) {
                                    a.aZ.a();
                                    a.a.ah.s(16, 30);
                                } else if (this.var_a_aK_a.a.K == 11) {
                                    a.aZ.a();
                                    a.a.ah.s(26, 30);
                                }
                            }
                        } else if (this.var_boolean_Q || this.var_boolean_P) {
                            this.R();
                        }
                    } else {
                        this.var_a_bx_0_a = new bx_0(this, a.am.var_a_bB_arr_a[n3 - 1]);
                        this.var_a_bx_0_a.up = 10;
                        this.var_a_bx_0_a.uq = this.var_int_p + zArray[n2].hA;
                        this.var_a_bx_0_a.ur = this.var_int_q + zArray[n2].hB;
                    }
                }
                if ((this.var_a_m_a != null || !this.var_boolean_q && this.var_a_c_0_a != null || this.var_boolean_q && this.var_a_c_0_a != null && (this.boolean_b(this.var_a_c_0_a) || this.boolean_i()) && this.var_a_bx_0_a == null && this.var_a_aO_a == null) && this.aI == zArray.length - 1) {
                    this.S();
                }
                if (!this.var_boolean_q) {
                    aV aV3 = null;
                    if (this.var_a_m_a != null) {
                        aV3 = this.var_a_m_a;
                    } else if (this.var_a_c_0_a != null) {
                        aV3 = this.var_a_c_0_a;
                    }
                    if (aV3 != null) {
                        if (a.u_0.j(((aV)aV3).int_a() - this.var_int_p) < 10) {
                            this.var_int_p = ((aV)aV3).int_a() > this.var_int_p ? (this.var_int_p -= 10) : (this.var_int_p += 10);
                        }
                        if (((aV)aV3).int_a() > this.var_int_p) {
                            this.var_int_x = 1;
                            return;
                        }
                        this.var_int_x = -1;
                    }
                }
            }
        }
    }

    public final void a(int n2, int n3) {
        a.aU.dE();
        a.u_0.c("REST POINT x= " + n2 + " y= " + n3);
        this.var_a_bT_a = null;
        if (this.var_int_q - n3 == 0) {
            this.var_int_p = n2;
            var_boolean_F = false;
            var_boolean_G = false;
        } else {
            this.var_int_w = 16;
            this.var_int_u = n2;
            this.var_int_v = n3;
            this.var_int_t = 0;
            c_0.a_c_0_a().ar = n2;
            c_0.a_c_0_a().as = n3;
        }
    }

    private void u() {
        this.var_boolean_v = false;
        if (this.var_boolean_w) {
            this.var_boolean_w = false;
            a.aZ.a();
            a.aY.a().j((byte)3);
        }
        ++this.var_int_t;
        this.var_int_p += (this.var_int_u - this.var_int_p) / 4;
        this.var_int_q = this.var_int_t > 7 ? (this.var_int_q += (this.var_int_v - this.var_int_q) / 4) : (this.var_int_q += this.var_int_t - 10);
        if (a.u_0.j(this.var_int_u - this.var_int_p) < 4 && a.u_0.j(this.var_int_v - this.var_int_q) < 10) {
            this.var_int_p = this.var_int_u;
            this.var_int_q = this.var_int_v;
            this.var_int_w = 14;
            if (this.var_boolean_q) {
                a.am.a_am_a().cS();
                a.aY.a().eb();
            }
        }
        this.var_int_S = 23;
    }

    private void v() {
        a.aU.dE();
        ai_0.cD();
        this.var_a_bT_a = null;
        ++this.var_int_t;
        this.var_int_p += (this.var_int_u - this.var_int_p) / 4;
        this.var_int_q = this.var_int_t > 7 ? (this.var_int_q += (this.var_int_v - this.var_int_q) / 4) : (this.var_int_q += this.var_int_t - 10);
        if (a.u_0.j(this.var_int_u - this.var_int_p) < 4 && a.u_0.j(this.var_int_v - this.var_int_q) < 10) {
            this.var_int_p = this.var_int_u;
            this.var_int_q = this.var_int_v;
            this.var_int_w = 1;
            this.var_int_v = 0;
            var_boolean_F = false;
            a.aY.a().eb();
        }
        this.var_int_S = 23;
    }

    private void w() {
        this.ax = 0;
        ++this.var_int_t;
        if (this.var_int_x == 1) {
            if ((a.ba.h(this.var_int_p + this.var_int_Q, this.var_int_q - this.var_int_R) & 4) == 4) {
                this.var_int_r = 0;
            }
        } else if ((a.ba.h(this.var_int_p - this.var_int_Q, this.var_int_q - this.var_int_R) & 8) == 8) {
            this.var_int_r = 0;
        }
        if (this.var_int_q > this.var_int_P && a.ba.c(this.var_int_p, this.var_int_q - this.var_int_P + 24, 8192)) {
            if (!a.ba.c(this.var_int_p, this.var_int_q, 2)) {
                this.var_int_w = 4;
                this.var_int_t = 0;
                this.var_int_u = 0;
                this.var_int_s = 1;
            } else {
                this.var_int_q = a.ba.n(this.var_int_q);
            }
        }
        this.var_int_p += this.var_int_r;
        this.var_int_q += this.var_int_s;
        if (this.var_int_q < 0) {
            this.var_int_s = 0;
            this.var_int_q = 0;
        }
        if (this.var_int_s == 0) {
            if ((a.ba.h(this.var_int_p, this.var_int_q) & 2) != 2) {
                this.var_int_w = 4;
                c_0 c_02 = this;
                this.var_int_r = (NamekCycle.speed(c_02, c_02.var_int_H) >> 1) * this.var_int_x;
                this.var_int_u = 0;
                this.var_int_t = 0;
            }
        } else if (this.var_int_s < 0) {
            ++this.var_int_s;
            if (this.var_int_s == 0) {
                this.var_int_s = 1;
            }
        } else {
            if (this.var_int_s < 20 && this.var_int_t % 5 == 0) {
                ++this.var_int_s;
            }
            if (this.var_int_s > 3) {
                this.var_int_s = 3;
            }
            if ((a.ba.h(this.var_int_p, this.var_int_q + 3) & 2) == 2 && this.var_int_q <= a.ba.o(this.var_int_q + 3)) {
                this.var_int_s = 0;
                this.var_int_r = 0;
                this.var_int_q = a.ba.o(this.var_int_q + 3);
            }
        }
        if (this.var_int_r > 0) {
            --this.var_int_r;
        } else if (this.var_int_r < 0) {
            ++this.var_int_r;
        }
    }

    private void x() {
        this.var_boolean_v = false;
        if (this.var_boolean_w) {
            this.var_boolean_w = false;
            a.aZ.a();
            a.aY.a().j((byte)3);
        }
        this.var_int_p += this.var_int_r * this.var_int_x;
        this.var_int_q += this.var_int_aq;
        ++this.var_int_aq;
        this.var_int_S = this.var_int_t == 0 ? 7 : 23;
        if (this.var_int_aq == -3) {
            this.var_int_S = 8;
        } else if (this.var_int_aq == -2) {
            this.var_int_S = 9;
        } else if (this.var_int_aq == -1) {
            this.var_int_S = 10;
        } else if (this.var_int_aq == 0) {
            this.var_int_S = 11;
        }
        if (this.var_int_aq == 0) {
            this.var_int_w = 6;
            this.var_int_v = 0;
            ((bT)this.var_a_O_f.firstElement()).uh = 4;
            this.var_int_t = 0;
            this.var_int_s = 1;
        }
    }

    public void y() {
        this.var_boolean_M = true;
        l_0.b(new D(107, this.var_int_p, this.var_int_q + 25, 3, 15, 1));
    }

    public final void z() {
        this.var_boolean_M = false;
        l_0.b(new D(107, this.var_int_p, this.var_int_q + 25, 3, 10, 1));
    }

    private void A() {
        this.var_boolean_r = false;
        this.var_boolean_s = false;
        this.var_int_r = 0;
        this.var_int_s = 0;
        ++this.var_int_t;
        if (this.var_int_t > 30) {
            this.var_int_t = 0;
        }
        this.var_int_S = this.var_int_t % 15 < 5 ? 0 : 1;
        this.X();
        if (!this.var_boolean_q) {
            ++this.var_int_v;
            if (this.var_int_v > 50) {
                this.var_int_v = 0;
                this.var_a_bT_a = null;
            }
        }
        this.void_c();
        if (this.var_boolean_q && a.am.U.size() != 0 && a.ba.pU == 50) {
            c_0 c_02 = (c_0)a.am.U.elementAt(0);
            if (!c_02.var_boolean_L) {
                if (c_02.var_int_w != 2) {
                    c_02.b(this.var_int_p - 45, this.var_int_q, 0);
                }
                System.currentTimeMillis();
                if (a.u_0.j(this.var_int_p - 45 - c_02.var_int_p) <= 10) {
                    c_02.var_boolean_L = true;
                }
            } else {
                if (c_02.var_int_w != 2) {
                    c_02.b(this.var_int_p + 45, this.var_int_q, 0);
                }
                System.currentTimeMillis();
                if (a.u_0.j(this.var_int_p + 45 - c_02.var_int_p) <= 10) {
                    c_02.var_boolean_L = false;
                }
            }
            if (ai_0.jW % 100 == 0) {
                c_02.a("C\u1eafc c\u00f9m cum");
            }
        }
    }

    private void void_c() {
        if (!(this.var_boolean_Z || this.var_boolean_ag || this.var_boolean_af || this.var_boolean_W || this.var_boolean_X || this.var_byte_n == 1 || this.var_boolean_q && !var_boolean_an && this.var_short_n >= 0 || !this.var_boolean_q && this.var_short_n >= 0)) {
            ++this.ax;
            c_0 c_02 = this;
            if (CaptainCollectionAura.a(c_02, c_02.var_int_J) >= 9) {
                c_0 c_03 = this;
                if (CaptainCollectionAura.a(c_03, c_03.var_int_J) < 14) {
                    if (!(this.ax != 40 && this.ax != 50 || ai_0.cg)) {
                        ai_0.a().a(-1, this.var_int_p + 8, this.var_int_q);
                        ai_0.a().a(1, this.var_int_p - 8, this.var_int_q);
                        this.void_b(1);
                    }
                    if (this.ax > 50) {
                        switch (this.var_int_D) {
                            case 0: {
                                if (ai_0.jW % 25 == 0) {
                                    ax_0.a(114, this, 1);
                                }
                                c_0 c_04 = this;
                                if (CaptainCollectionAura.a(c_04, c_04.var_int_J) < 13 || ai_0.jW % 4 != 0) break;
                                ax_0.a(132, this, 1);
                                return;
                            }
                            case 1: {
                                if (ai_0.jW % 4 == 0) {
                                    ax_0.a(132, this, 1);
                                }
                                c_0 c_05 = this;
                                if (CaptainCollectionAura.a(c_05, c_05.var_int_J) >= 13 && ai_0.jW % 12 == 0) {
                                    ax_0.a(114, this, 1);
                                }
                                c_0 c_06 = this;
                                if (CaptainCollectionAura.a(c_06, c_06.var_int_J) < 13 || ai_0.jW % 25 != 0) break;
                                ax_0.a(131, this, 1);
                                return;
                            }
                            case 2: {
                                if (ai_0.jW % 4 == 0) {
                                    ax_0.a(131, this, 1);
                                }
                                c_0 c_07 = this;
                                if (CaptainCollectionAura.a(c_07, c_07.var_int_J) < 13 || ai_0.jW % 25 != 0) break;
                                ax_0.a(114, this, 1);
                            }
                        }
                    }
                }
            }
        }
    }

    private void B() {
        if (this.var_int_p >= a.am.kZ && this.var_int_p <= a.am.kZ + ai_0.jZ) {
            if (this.var_byte_n == 0) {
                a.aZ.a();
                if (ai_0.jW % 8 == 0) {
                    a.a.ah.s(1, 10);
                }
            } else {
                a.aZ.a();
                if (ai_0.jW % 8 == 0) {
                    a.a.ah.s(24, 20);
                }
            }
        }
        this.ax = 0;
        this.var_boolean_v = false;
        if (this.var_boolean_w) {
            this.var_boolean_w = false;
            a.aZ.a();
            a.aY.a().j((byte)3);
        }
        int n2 = 0;
        if (!this.var_boolean_q && this.var_a_bT_a != null) {
            n2 = c_0.int_a(this.var_int_p - this.var_a_bT_a.uf);
        }
        ++this.var_int_t;
        if (this.var_int_t >= 10) {
            this.var_int_t = 0;
            this.var_int_G = 0;
        }
        this.var_int_S = (this.var_int_t >> 1) + 2;
        this.var_int_p = (a.ba.h(this.var_int_p, this.var_int_q - 1) & 0x40) == 64 ? (this.var_int_p += this.var_int_r >> 1) : (this.var_int_p += this.var_int_r);
        if (this.var_int_x == 1) {
            if (a.ba.c(this.var_int_p + this.var_int_Q, this.var_int_q - this.var_int_R, 4)) {
                if (this.var_boolean_q) {
                    this.var_int_r = 0;
                    this.var_int_p = a.ba.o(this.var_int_p + this.var_int_Q) - this.var_int_Q;
                } else {
                    this.C();
                }
            }
        } else if (a.ba.c(this.var_int_p - this.var_int_Q - 1, this.var_int_q - this.var_int_R, 8)) {
            if (this.var_boolean_q) {
                this.var_int_r = 0;
                this.var_int_p = a.ba.o(this.var_int_p - this.var_int_Q - 1) + a.ba.aA + this.var_int_Q;
            } else {
                this.C();
            }
        }
        if (this.var_boolean_q) {
            if (this.var_int_r > 0) {
                --this.var_int_r;
            } else if (this.var_int_r < 0) {
                ++this.var_int_r;
            } else {
                if (this.var_int_p - this.ar != 0 && this.var_boolean_q) {
                    a.aY.a().eb();
                }
                this.var_int_w = 1;
                this.var_int_G = 0;
            }
        }
        if ((a.ba.h(this.var_int_p, this.var_int_q) & 2) != 2) {
            if (this.var_boolean_q) {
                if (this.var_int_p - this.ar != 0 || this.var_int_q - this.as != 0) {
                    a.aY.a().eb();
                }
                this.var_int_S = 7;
                this.var_int_w = 4;
                this.at = 0;
                this.var_int_r = 3 * this.var_int_x;
                this.var_int_u = 0;
            } else {
                this.C();
            }
        }
        if (!this.var_boolean_q && this.var_a_bT_a != null && c_0.int_a(this.var_int_p - this.var_a_bT_a.uf) > n2) {
            this.C();
        }
        ai_0.a().a(this.var_int_x, this.var_int_p - (this.var_int_x << 3), this.var_int_q);
        this.X();
        this.void_b(2);
    }

    private void C() {
        this.var_int_w = 6;
        this.var_int_v = 0;
        this.var_int_r = 0;
        this.var_int_s = 0;
        this.var_int_u = 0;
        this.var_int_t = 0;
    }

    private static int int_a(int n2) {
        return n2 > 0 ? n2 : -n2;
    }

    private void D() {
        block25: {
            int n2;
            block27: {
                block26: {
                    this.J();
                    this.void_b(3);
                    this.ax = 0;
                    this.var_boolean_v = false;
                    if (this.var_boolean_w) {
                        this.var_boolean_w = false;
                        a.aZ.a();
                        a.aY.a().j((byte)3);
                    }
                    this.var_int_p += this.var_int_r;
                    this.var_int_q += this.var_int_s;
                    if (this.var_int_q < 0) {
                        this.var_int_q = 0;
                        this.var_int_s = -1;
                    }
                    ++this.var_int_s;
                    if (this.var_int_s > 0) {
                        this.var_int_s = 0;
                    }
                    if (this.var_boolean_q || this.var_a_bT_a == null) break block25;
                    n2 = this.var_a_bT_a.uf - this.var_int_p;
                    if (n2 <= 0) break block26;
                    if (this.var_int_r > n2) {
                        this.var_int_r = n2;
                    }
                    if (this.var_int_r < 0) break block27;
                    break block25;
                }
                if (n2 >= 0) break block27;
                if (this.var_int_r < n2) {
                    this.var_int_r = n2;
                }
                if (this.var_int_r <= 0) break block25;
            }
            this.var_int_r = n2;
        }
        if (this.var_int_x == 1) {
            if ((a.ba.h(this.var_int_p + this.var_int_Q, this.var_int_q - 1) & 4) == 4 && this.var_int_p <= a.ba.o(this.var_int_p + this.var_int_Q) + 12) {
                this.var_int_p = a.ba.o(this.var_int_p + this.var_int_Q) - this.var_int_Q;
                this.var_int_r = 0;
            }
        } else if ((a.ba.h(this.var_int_p - this.var_int_Q, this.var_int_q - 1) & 8) == 8 && this.var_int_p >= a.ba.o(this.var_int_p - this.var_int_Q) + 12) {
            this.var_int_p = a.ba.o(this.var_int_p + 24 - this.var_int_Q) + this.var_int_Q;
            this.var_int_r = 0;
        }
        if (this.var_int_s == 0) {
            if (this.var_boolean_q) {
                this.E();
            } else {
                this.C();
            }
        }
        if (this.var_boolean_q && !var_boolean_F && this.boolean_f()) {
            a.aY.a().eb();
            if (a.a.aa.aI()) {
                return;
            }
            if (a.ba.R()) {
                var_boolean_F = true;
                a.aY.a().el();
            } else {
                a.aY.a().ea();
            }
            var_boolean_G = true;
            var_boolean_F = true;
            ai_0.cx();
            ai_0.cw();
            a.aU.dC();
        } else {
            if (this.var_int_w != 16 && (a.ba.c(this.var_int_p, this.var_int_q - this.var_int_P + 24, 8192) || this.var_int_q < 0)) {
                this.var_int_w = 4;
                this.var_int_t = 0;
                this.var_int_u = 0;
                this.var_int_s = 1;
                this.at = 0;
                if (this.var_int_q < 0) {
                    this.var_int_q = 0;
                }
                this.var_int_q = a.ba.n(this.var_int_q + 25);
                ai_0.cx();
            }
            if (this.var_int_v < 0) {
                ++this.var_int_v;
            }
            this.var_int_S = 7;
            if (!this.var_boolean_q && this.var_a_bT_a != null && this.var_int_q < this.var_a_bT_a.ug) {
                this.C();
            }
        }
    }

    private void E() {
        this.var_int_K = this.var_int_q;
        this.var_int_t = 0;
        this.var_int_u = 0;
        this.var_int_w = 10;
        this.var_int_r = this.var_int_x << 2;
        this.var_int_s = 0;
        this.var_int_q = a.ba.n(this.var_int_q) + 12;
        if (!(!this.var_boolean_q || this.var_int_p - this.ar == 0 && this.var_int_q - this.as == 0 || a.u_0.j(c_0.a_c_0_a().var_int_p - c_0.a_c_0_a().ar) <= 96 && a.u_0.j(c_0.a_c_0_a().var_int_q - c_0.a_c_0_a().as) <= 24)) {
            a.aY.a().eb();
        }
    }

    private void F() {
        block28: {
            block31: {
                int n2;
                block33: {
                    block32: {
                        block30: {
                            block29: {
                                if (this.var_boolean_ac) break block28;
                                this.ax = 0;
                                if (this.var_int_q + 4 < a.ba.pN) break block29;
                                this.var_int_w = 1;
                                if (this.var_boolean_q) {
                                    a.aZ.a();
                                    a.a.ah.s(1, 10);
                                }
                                this.var_int_s = 0;
                                this.var_int_r = 0;
                                this.var_int_v = 0;
                                break block28;
                            }
                            if (this.var_int_q % 24 == 0 && (a.ba.h(this.var_int_p, this.var_int_q) & 2) == 2) {
                                this.at = 0;
                                if (this.var_boolean_q) {
                                    if (this.var_int_q - this.as > 0 || this.var_int_p - this.ar != 0 || this.var_int_q - this.as < 0) {
                                        a.aY.a().eb();
                                    }
                                    this.var_int_s = 0;
                                    this.var_int_r = 0;
                                    this.var_int_u = 0;
                                    this.var_int_t = 0;
                                    this.var_int_w = 1;
                                    this.var_int_v = 0;
                                    return;
                                }
                                this.C();
                                this.var_int_S = 0;
                                ai_0.a().a(-1, this.var_int_p - -8, this.var_int_q);
                                ai_0.a().a(1, this.var_int_p - 8, this.var_int_q);
                                this.void_b(1);
                            }
                            if (this.at <= 0) break block30;
                            --this.at;
                            this.var_int_q = this.at % 10 > 5 ? ++this.var_int_q : --this.var_int_q;
                            break block28;
                        }
                        this.var_int_S = this.var_int_s < -4 ? 7 : 12;
                        this.var_int_p += this.var_int_r;
                        if (this.var_boolean_q || this.var_a_bT_a == null) break block31;
                        n2 = this.var_a_bT_a.uf - this.var_int_p;
                        if (n2 <= 0) break block32;
                        if (this.var_int_r > n2) {
                            this.var_int_r = n2;
                        }
                        if (this.var_int_r < 0) break block33;
                        break block31;
                    }
                    if (n2 >= 0) break block33;
                    if (this.var_int_r < n2) {
                        this.var_int_r = n2;
                    }
                    if (this.var_int_r <= 0) break block31;
                }
                this.var_int_r = n2;
            }
            ++this.var_int_s;
            if (this.var_int_s > 8) {
                this.var_int_s = 8;
            }
            if (this.var_a_bo_0_b == null) {
                this.var_int_q += this.var_int_s;
            }
            if (this.var_int_x == 1) {
                if ((a.ba.h(this.var_int_p + this.var_int_Q, this.var_int_q - 1) & 4) == 4 && this.var_int_p <= a.ba.o(this.var_int_p + this.var_int_Q) + 12) {
                    this.var_int_p = a.ba.o(this.var_int_p + this.var_int_Q) - this.var_int_Q;
                    this.var_int_r = 0;
                }
            } else if ((a.ba.h(this.var_int_p - this.var_int_Q, this.var_int_q - 1) & 8) == 8 && this.var_int_p >= a.ba.o(this.var_int_p - this.var_int_Q) + 12) {
                this.var_int_p = a.ba.o(this.var_int_p + 24 - this.var_int_Q) + this.var_int_Q;
                this.var_int_r = 0;
            }
            if (this.var_int_s > 3 && (this.var_int_K == 0 || this.var_int_K <= a.ba.n(this.var_int_q + 3)) && (a.ba.h(this.var_int_p, this.var_int_q + 3) & 2) == 2) {
                if (this.var_boolean_q) {
                    this.var_int_K = 0;
                    this.var_int_s = 0;
                    this.var_int_r = 0;
                    this.var_int_u = 0;
                    this.var_int_t = 0;
                    this.var_int_q = a.ba.o(this.var_int_q + 3);
                    this.var_int_w = 1;
                    if (this.var_boolean_q) {
                        a.aZ.a();
                        a.a.ah.s(1, 10);
                    }
                    this.var_int_v = 0;
                    ai_0.a().a(-1, this.var_int_p - -8, this.var_int_q);
                    ai_0.a().a(1, this.var_int_p - 8, this.var_int_q);
                    this.void_b(1);
                    if (this.var_int_q - this.as > 0) {
                        if (this.var_boolean_q) {
                            a.aY.a().eb();
                            return;
                        }
                    } else if ((this.var_int_p - this.ar != 0 || this.var_int_q - this.as < 0) && this.var_boolean_q) {
                        a.aY.a().eb();
                        return;
                    }
                } else {
                    this.C();
                    this.var_int_q = a.ba.o(this.var_int_q + 3);
                    this.var_int_S = 0;
                    ai_0.a().a(-1, this.var_int_p - -8, this.var_int_q);
                    ai_0.a().a(1, this.var_int_p - 8, this.var_int_q);
                    this.void_b(1);
                    this.var_a_bT_a = null;
                }
            } else {
                this.var_int_S = 12;
                if (!this.var_boolean_q) {
                    if ((a.ba.h(this.var_int_p, this.var_int_q + 1) & 2) == 2) {
                        this.var_int_S = 0;
                    }
                    if (this.var_a_bT_a != null && this.var_int_q > this.var_a_bT_a.ug) {
                        this.C();
                        this.var_int_q = a.ba.o(this.var_int_q + 3);
                        this.var_a_bT_a = null;
                    }
                }
            }
        }
    }

    private void G() {
        int n2 = this.var_byte_n == 1 && !this.var_boolean_q ? 2 : 1;
        this.J();
        if (this.var_int_w == 16 || !a.ba.c(this.var_int_p, this.var_int_q - this.var_int_P + 24, 8192) && this.var_int_q >= 0) {
            boolean bl2;
            int n3;
            int n4;
            int n5;
            block41: {
                n5 = this.var_int_q;
                n4 = this.aB;
                if (var_short_arr_d.length > 0) {
                    n3 = 0;
                    while (n3 < var_short_arr_d.length) {
                        if (var_short_arr_d[n3] == n4) {
                            bl2 = true;
                            break block41;
                        }
                        ++n3;
                    }
                }
                bl2 = false;
            }
            if (bl2) {
                if (ai_0.jW % 3 == 0) {
                    ++this.var_int_t;
                }
                if (this.var_int_t > 4) {
                    this.var_int_t = 0;
                }
                this.var_int_S = this.var_int_t + 2;
            } else {
                ++this.var_int_t;
                if (this.var_int_t >= 9) {
                    this.var_int_t = 0;
                    if (!this.var_boolean_q) {
                        this.var_int_s = 0;
                        this.var_int_r = 0;
                    }
                    this.var_int_G = 0;
                }
                this.var_int_S = 8;
                if (a.u_0.j(this.var_int_r) <= 4 && this.var_boolean_q) {
                    if (this.var_a_bT_a != null) {
                        n4 = c_0.int_a(this.var_int_p - this.var_a_bT_a.uf);
                        this.var_int_S = n4 > (n3 = c_0.int_a(this.var_int_q - this.var_a_bT_a.ug)) * 10 ? 8 : (n4 > n3 && n4 > 48 && n3 > 32 ? 8 : 7);
                    } else {
                        if (this.var_int_s < 0) {
                            this.var_int_s = 0;
                        }
                        if (this.var_int_s > 16) {
                            this.var_int_s = 16;
                        }
                        this.var_int_S = 7;
                    }
                }
                if (!this.var_boolean_q) {
                    if (c_0.int_a(this.var_int_r) < 2) {
                        this.var_int_r = (this.var_int_x << 1) * n2;
                    }
                    if (this.var_int_s != 0) {
                        this.var_int_S = 7;
                    }
                    if (c_0.int_a(this.var_int_r) <= 2) {
                        ++this.var_int_u;
                        if (this.var_int_u > 32) {
                            this.var_int_w = 4;
                            this.var_int_r = 0;
                            this.var_int_s = 0;
                        }
                    }
                }
            }
            if (this.var_int_x == 1) {
                if (a.ba.c(this.var_int_p + this.var_int_Q, this.var_int_q - 1, 4)) {
                    this.var_int_r = 0;
                    this.var_int_p = a.ba.o(this.var_int_p + this.var_int_Q) - this.var_int_Q;
                    if (this.var_int_s == 0) {
                        this.var_a_bT_a = null;
                    }
                }
            } else if (a.ba.c(this.var_int_p - this.var_int_Q - 1, this.var_int_q - 1, 8)) {
                this.var_int_r = 0;
                this.var_int_p = a.ba.o(this.var_int_p - this.var_int_Q - 1) + a.ba.aA + this.var_int_Q;
                if (this.var_int_s == 0) {
                    this.var_a_bT_a = null;
                }
            }
            this.var_int_p += this.var_int_r * n2;
            this.var_int_q += this.var_int_s * n2;
            if (!this.var_boolean_D && n5 - this.var_int_q == 0) {
                ++this.ax;
                ++this.av;
                this.aw += !this.var_boolean_N ? 1 : -1;
                if (this.av == 10) {
                    this.av = 0;
                    boolean bl3 = this.var_boolean_N = !this.var_boolean_N;
                }
                if (this.ax > 20) {
                    this.at = 10;
                    if (ai_0.jW % 3 == 0) {
                        ax_0.b(111, this.var_int_p + (this.var_int_x == 1 ? -17 : 27), this.var_int_q + this.aw + 13, 1, this.var_int_x != 1 ? 2 : 0);
                    }
                }
            }
            if (this.var_boolean_q) {
                if (this.var_int_r > 0) {
                    --this.var_int_r;
                } else if (this.var_int_r < 0) {
                    ++this.var_int_r;
                } else if (this.var_int_s == 0) {
                    this.var_int_w = 4;
                    this.K();
                    a.aY.a().eb();
                }
                if ((a.ba.h(this.var_int_p, this.var_int_q + 20) & 2) == 2 || (a.ba.h(this.var_int_p, this.var_int_q + 40) & 2) == 2) {
                    if (this.var_int_s == 0) {
                        this.at = 0;
                    }
                    this.var_int_K = 0;
                    this.var_int_s = 0;
                    this.var_int_r = 0;
                    this.var_int_u = 0;
                    this.var_int_t = 0;
                    this.var_int_w = 4;
                    this.void_b(3);
                }
                if (c_0.int_a(this.var_int_p - this.ar) > 96 || c_0.int_a(this.var_int_q - this.as) > 24) {
                    a.aY.a().eb();
                }
            }
        } else {
            if (this.var_int_q - this.var_int_P < 0) {
                this.var_int_q = this.var_int_P;
            }
            this.var_int_S = 7;
            this.var_int_w = 4;
            this.var_int_r = 0;
            this.var_int_u = 0;
            this.var_a_bT_a = null;
        }
    }

    private void H() {
        ++this.var_int_ae;
        if (this.var_int_ae > this.var_byte_arr_a.length - 1) {
            this.var_int_ae = 0;
        }
        ++this.var_int_af;
        if (this.var_int_af > 1000) {
            this.var_int_af = 0;
        }
        if (this.var_boolean_C && !this.var_boolean_D) {
            this.var_int_aj = this.var_int_q;
            if (this.var_int_ag == 0) {
                if (this.var_int_ai - this.var_int_p >= this.var_int_ao) {
                    this.var_int_ai -= this.var_int_ao;
                    return;
                }
                this.var_int_ai = this.var_int_p;
                this.var_boolean_D = true;
                this.var_boolean_E = false;
                return;
            }
            if (this.var_int_ag == 2) {
                if (this.var_int_p - this.var_int_ai >= this.var_int_ao) {
                    this.var_int_ai += this.var_int_ao;
                    return;
                }
                this.var_int_ai = this.var_int_p;
                this.var_boolean_D = true;
                this.var_boolean_E = false;
                return;
            }
        } else {
            if (this.var_boolean_D) {
                if (!(this.var_int_w != 14 && this.var_int_h - this.var_int_q >= 24 || this.var_int_h - this.var_int_q >= 24 || this.var_boolean_E)) {
                    this.var_boolean_C = false;
                    this.var_boolean_D = false;
                    this.var_boolean_E = true;
                    this.var_int_an = 0;
                }
                this.var_int_S = this.var_int_t % 15 < 5 ? 0 : 1;
                this.var_int_ag = this.var_int_x;
                this.void_c();
                if (this.var_int_ag < 0) {
                    this.var_int_ag = 0;
                    this.var_int_ak = -19;
                } else if (this.var_int_ag == 1) {
                    this.var_int_ag = 2;
                    this.var_int_ak = -31;
                    if (this.var_boolean_A) {
                        this.var_int_ak = -38;
                    }
                }
                this.var_int_al = this.a_Z_arr_a() != null ? -15 : -17;
                this.var_int_aj = this.var_int_q;
                this.var_int_ai = this.var_int_p;
                return;
            }
            if (this.var_boolean_E) {
                if (this.var_int_ag == 0) {
                    if (this.var_int_ai > a.am.kZ - 100) {
                        this.var_int_ai -= 20;
                        return;
                    }
                    this.var_boolean_C = false;
                    this.var_boolean_D = false;
                    this.var_boolean_E = false;
                    return;
                }
                if (this.var_int_ag == 2) {
                    if (this.var_int_ai < a.am.kZ + ai_0.jZ + 50) {
                        this.var_int_ai += 20;
                        return;
                    }
                    this.var_boolean_C = false;
                    this.var_boolean_D = false;
                    this.var_boolean_E = false;
                    return;
                }
            } else if (!(this.var_boolean_C && this.var_boolean_D && this.var_boolean_E)) {
                this.var_int_ai = a.am.kZ - 100;
                this.var_int_aj = a.am.la - 100;
            }
        }
    }

    private static void I() {
        if (a.m.var_a_A_arr_a[50].d == null) {
            a.m.var_a_A_arr_a[50].d = new bq_0();
            String string = "/Mob/50";
            if ("".getClass().getResourceAsStream(string) != null) {
                a.m.var_a_A_arr_a[50].d.u(String.valueOf(string) + "/data");
                a.m.var_a_A_arr_a[50].d.bW = a.af.b(String.valueOf(string) + "/img.png");
            } else {
                a.aY.a().K(50);
            }
            a.m.var_a_O_j.b("50");
        }
    }

    public void a(int[] nArray) {
        ++this.ay;
        if (this.ay > nArray.length - 1) {
            this.ay = 0;
        }
        this.az = nArray[this.ay];
    }

    public final void b(q_0 q_02) {
        if (EgoIntroBossMux.isBossActor(this)) {
            return;
        }
        if (this.var_int_z == -30111) {
            return;
        }
        if (this.var_int_ai > a.am.kZ && this.var_int_ai < a.am.kZ + ai_0.jZ) {
            if (this.var_boolean_q) {
                if (this.var_boolean_E || this.var_boolean_C || this.var_boolean_D) {
                    if (this.var_short_b >= var_short_a) {
                        bM bM2 = a.af.a_bM_a(String.valueOf(this.var_java_lang_String_k) + (this.var_short_b - var_short_a) + "_1");
                        if (bM2 != null) {
                            bM2.a(this.var_int_af / 2 % bM2.tN, this.var_int_ai, this.var_int_aj + this.aw, this.var_int_ag, 3, q_02);
                        }
                        return;
                    }
                    if (this.var_boolean_B) {
                        this.a(this.var_int_arr_e);
                        if (a.m.var_a_A_arr_a[50] != null && a.m.var_a_A_arr_a[50].d != null) {
                            a.m.var_a_A_arr_a[50].d.c(q_02, this.az, this.var_int_ai + (this.var_int_x == 1 ? -8 : 8), this.var_int_aj + 35, this.var_int_x == 1 ? 0 : 1, 0);
                            return;
                        }
                        c_0.I();
                        return;
                    }
                    if (this.var_boolean_A) {
                        q_02.a(var_javax_microedition_lcdui_Image_l, 0, this.var_byte_arr_a[this.var_int_ae] * 60, 60, 60, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                        return;
                    }
                    if (this.var_int_ah == 0) {
                        if (!this.var_boolean_z) {
                            q_02.a(var_javax_microedition_lcdui_Image_d, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                            return;
                        }
                        q_02.a(var_javax_microedition_lcdui_Image_h, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                        return;
                    }
                    if (this.var_int_ah == 1) {
                        if (!this.var_boolean_z) {
                            q_02.a(var_javax_microedition_lcdui_Image_f, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                            return;
                        }
                        q_02.a(var_javax_microedition_lcdui_Image_j, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                        return;
                    }
                }
            } else if (!this.var_boolean_q) {
                if (this.var_short_b >= var_short_a) {
                    bM bM3 = a.af.a_bM_a(String.valueOf(this.var_java_lang_String_k) + (this.var_short_b - var_short_a) + "_1");
                    if (bM3 != null) {
                        bM3.a(this.var_int_af / 2 % bM3.tN, this.var_int_ai, this.var_int_aj + this.aw, this.var_int_ag, 3, q_02);
                    }
                    return;
                }
                if (this.var_boolean_B) {
                    this.a(this.var_int_arr_e);
                    if (a.m.var_a_A_arr_a[50] != null && a.m.var_a_A_arr_a[50].d != null) {
                        a.m.var_a_A_arr_a[50].d.c(q_02, this.az, this.var_int_ai + (this.var_int_x == 1 ? -8 : 8), this.var_int_aj + 35, this.var_int_x == 1 ? 0 : 1, 0);
                        return;
                    }
                    c_0.I();
                    return;
                }
                if (this.var_boolean_A) {
                    q_02.a(var_javax_microedition_lcdui_Image_l, 0, this.var_byte_arr_a[this.var_int_ae] * 60, 60, 60, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                    return;
                }
                if (this.var_boolean_D) {
                    if (this.var_int_ah == 0) {
                        if (!this.var_boolean_z) {
                            q_02.a(var_javax_microedition_lcdui_Image_d, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                            return;
                        }
                        q_02.a(var_javax_microedition_lcdui_Image_h, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                        return;
                    }
                    if (this.var_int_ah == 1) {
                        if (!this.var_boolean_z) {
                            q_02.a(var_javax_microedition_lcdui_Image_f, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                            return;
                        }
                        q_02.a(var_javax_microedition_lcdui_Image_j, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                    }
                }
            }
        }
    }

    private void J() {
        int n2;
        int n3;
        if (this.var_boolean_q) {
            n3 = 0;
            n2 = -1;
            ab[] abArray = this.var_a_ab_arr_c;
            int n4 = 0;
            while (n4 < abArray.length) {
                if (abArray[n4] != null && (abArray[n4].a.aK == 24 || abArray[n4].a.aK == 23)) {
                    n2 = abArray[n4].a.al >= 0 ? (int)((short)(var_short_a + abArray[n4].a.al)) : (int)abArray[n4].a.aj;
                    n3 = 1;
                    break;
                }
                ++n4;
            }
            this.var_boolean_z = false;
            this.var_boolean_B = false;
            this.var_boolean_A = false;
            this.var_short_b = (short)-1;
            if (n2 == 349 || n2 == 350 || n2 == 351) {
                this.var_boolean_z = true;
            } else if (n2 == 396) {
                this.var_boolean_A = true;
            } else if (n2 == 532) {
                this.var_boolean_B = true;
            } else if (n2 >= var_short_a) {
                this.var_short_b = (short)n2;
            }
            this.var_boolean_y = n3;
            if (a.ba.Q()) {
                this.var_boolean_y = false;
            }
        }
        if (this.var_boolean_y) {
            if (this.var_int_h - this.var_int_q <= 20) {
                this.var_int_am = this.var_int_p;
            }
            if (this.var_int_an < 100) {
                this.var_int_an = a.u_0.j(this.var_int_am - this.var_int_p);
            }
            if (this.var_int_an >= 70 && this.var_int_h - this.var_int_q > 30 && !this.var_boolean_C && !this.var_boolean_E) {
                n3 = this.var_int_D;
                this.var_int_ag = n2 = this.var_int_x;
                this.var_int_ah = n3;
                this.var_int_ao = 30;
                if (this.var_int_ag < 0) {
                    this.var_int_ag = 0;
                    this.var_int_ai = a.am.kZ + ai_0.jZ + 50;
                    this.var_int_ak = -19;
                } else if (this.var_int_ag == 1) {
                    this.var_int_ag = 2;
                    this.var_int_ai = a.am.kZ - 100;
                    this.var_int_ak = -33;
                }
                this.var_int_al = -17;
                this.var_int_aj = this.var_int_q;
                this.var_int_ae = 0;
                this.var_int_af = 0;
                this.var_boolean_D = false;
                this.var_boolean_E = false;
                this.var_boolean_C = true;
            }
        }
    }

    private void K() {
        boolean bl2 = true;
        int n2 = 0;
        while (n2 < 150) {
            if ((a.ba.h(this.var_int_p, this.var_int_q + n2) & 2) == 2 || this.var_int_q + n2 > a.ba.pL * a.ba.aA - 24) {
                bl2 = false;
                break;
            }
            n2 += 24;
        }
        if (bl2) {
            this.at = 40;
        }
    }

    public final void L() {
        this.M();
        this.N();
        this.O();
    }

    public final void M() {
        if (this.var_int_D == 0) {
            this.aF = 0;
        }
    }

    public final void N() {
        if (this.var_int_D == 0) {
            this.aD = 57;
        } else if (this.var_int_D == 1) {
            this.aD = 59;
        } else if (this.var_int_D == 2) {
            this.aD = 57;
        }
    }

    public final void O() {
        if (this.var_int_D == 0) {
            this.aC = 58;
        } else if (this.var_int_D == 1) {
            this.aC = 60;
        } else if (this.var_int_D == 2) {
            this.aC = 58;
        }
    }

    public final boolean boolean_g() {
        return this.var_a_aK_a != null && this.var_a_aK_a.a.w();
    }

    public final boolean boolean_h() {
        return this.var_a_aK_a != null && this.var_a_aK_a.a.x();
    }

    public final boolean boolean_i() {
        return this.var_a_aK_a != null && this.var_a_aK_a.a.v();
    }

    public final boolean j() {
        return !this.var_boolean_P && this.var_a_aK_a != null && (this.var_a_aK_a.a.K == 10 || this.var_a_aK_a.a.K == 11);
    }

    public final void void_a(bo_0 bo_02, int n2) {
        if (Bind23Runtime.blocksCaster(this, 0L)) {
            return;
        }
        this.var_boolean_S = false;
        if (!(this.var_boolean_al || this.var_boolean_q && this.var_a_aK_a.a.K == 9 && this.var_long_c <= this.var_long_d / 10L)) {
            if (this.var_boolean_q) {
                if (this.bi != 0) {
                    return;
                }
                if (this.var_a_m_a == null && this.var_a_c_0_a == null) {
                    this.R();
                }
                if (this.var_a_m_a != null && (this.var_a_m_a.cy == 1 || this.var_a_m_a.cy == 0)) {
                    this.R();
                }
                if (this.var_a_c_0_a != null && (this.var_a_c_0_a.var_int_w == 14 || this.var_a_c_0_a.var_int_w == 5)) {
                    this.R();
                }
                if (this.var_a_aK_a.a.K == 23) {
                    if (this.var_a_c_0_a != null && this.var_a_c_0_a.bi != 0) {
                        return;
                    }
                    if (this.var_a_m_a != null && this.var_a_m_a.bi != 0) {
                        return;
                    }
                    if (this.bi != 0) {
                        return;
                    }
                }
                if (this.var_boolean_ak || this.var_boolean_ai) {
                    return;
                }
            }
            if (!(this.var_boolean_q && this.var_a_aO_a != null || a.ba.T())) {
                long l2 = System.currentTimeMillis();
                if (this.var_boolean_q) {
                    if (this.boolean_i() && this.var_a_c_0_a == null && this.var_a_aK_a.a.K != 7) {
                        return;
                    }
                    if (l2 - this.var_a_aK_a.az < (long)BrolyCollection397.cooldown(this.var_a_aK_a, this)) {
                        if (BlackRoseBoss.hasRoseCostume(this)) {
                            // empty if block
                        }
                        this.var_a_aK_a.eF = true;
                        return;
                    }
                    this.var_a_aK_a.az = l2;
                    BlackRoseBoss.onCostumeSkill(this);
                    SkillBuffHud.onSkillCast(this.var_a_aK_a);
                    MasterCostumeBonus.onSkillCast(this.var_a_aK_a);
                    this.var_long_b = this.var_a_aK_a.a.gE == 2 ? 1L : (this.var_a_aK_a.a.gE != 1 ? (this.var_long_b -= u_0.reduceTdhsKiCost(this.var_a_aK_a.ok)) : (this.var_long_b -= u_0.reduceTdhsKiCost((long)this.var_a_aK_a.ok * this.var_long_e / 100L)));
                    if (r_0.a().var_a_a_H_b == null || !a.a.x.boolean_h(r_0.a().var_a_a_H_b, 218)) {
                        --c_0.a_c_0_a().var_int_ab;
                        if (c_0.a_c_0_a().var_int_ab < 0) {
                            c_0.a_c_0_a().var_int_ab = 0;
                        }
                        if (r_0.a().var_a_a_H_b != null) {
                            r_0.a().var_a_a_H_b.yg = c_0.a_c_0_a().var_int_ab;
                        }
                    }
                    a.am.a_am_a().dP = true;
                    a.am.a_am_a().var_long_ai = 0L;
                    if (this.var_long_b < 0L) {
                        this.var_long_b = 0L;
                    }
                }
                if (this.var_boolean_q) {
                    if (this.var_a_aK_a.a.K == 10) {
                        a.aY.a().j((byte)4);
                    }
                    if (this.var_a_aK_a.a.K == 11) {
                        a.aY.a().j((byte)4);
                    }
                    if (this.var_a_aK_a.a.K == 7) {
                        a.aZ.a();
                        a.a.ah.s(22, 50);
                    }
                    if (this.var_a_aK_a.a.K == 6) {
                        a.aY.a().j((byte)0);
                        a.am.a_am_a().dE = true;
                        a.aZ.a();
                        a.a.ah.s(21, 50);
                    }
                    if (this.var_a_aK_a.a.K == 8) {
                        if (!this.var_boolean_w) {
                            a.aZ.a();
                            a.aY.a().j((byte)1);
                            this.var_boolean_w = true;
                            this.var_long_m = this.var_long_n = System.currentTimeMillis();
                        } else {
                            a.aY.a().j((byte)3);
                            this.var_boolean_w = false;
                            a.aZ.a();
                        }
                    }
                    if (this.var_a_aK_a.a.K == 13) {
                        if (this.var_byte_n != 0) {
                            a.am.a_am_a().lK = 0;
                            return;
                        }
                        if (this.var_boolean_O) {
                            return;
                        }
                        a.aZ.a();
                        a.a.ah.s(23, 20);
                        a.aY.a().j((byte)6);
                        this.aU = 0;
                        this.var_boolean_aa = true;
                        return;
                    }
                    if (this.var_a_aK_a.a.K == 14) {
                        a.aZ.a();
                        a.a.ah.s(23, 20);
                        a.aY.a().j((byte)7);
                        if (this.var_int_w != 5 && this.var_int_w != 14 && this.var_long_c > 0L) {
                            this.b(true);
                        }
                    }
                    if (this.var_a_aK_a.a.K == 21) {
                        a.aY.a().j((byte)10);
                        return;
                    }
                    if (this.var_a_aK_a.a.K == 12) {
                        a.aY.a().j((byte)8);
                    }
                    if (this.var_a_aK_a.a.K == 19) {
                        a.aY.a().j((byte)9);
                        return;
                    }
                }
                if (this.var_byte_n == 1 && bo_02.rX >= 35 && bo_02.rX <= 41) {
                    bo_02 = a.am.var_a_bo_0_arr_a[106];
                }
                if (bo_02.rX >= 128 && bo_02.rX <= 134) {
                    bo_02 = a.am.var_a_bo_0_arr_a[bo_02.rX - 65];
                    if (this.var_a_c_0_a != null) {
                        this.var_int_p = this.var_a_c_0_a.var_int_p;
                        this.var_int_q = this.var_a_c_0_a.var_int_q;
                        this.var_a_bT_a = null;
                    }
                    if (this.var_a_m_a != null) {
                        this.var_int_p = this.var_a_m_a.cp;
                        this.var_int_q = this.var_a_m_a.cq;
                        this.var_a_bT_a = null;
                    }
                    ax_0.h(60, this.var_int_p, this.var_int_q, 1);
                    this.var_boolean_aj = true;
                }
                if (bo_02.rX >= 107 && bo_02.rX <= 113) {
                    bo_02 = a.am.var_a_bo_0_arr_a[bo_02.rX - 44];
                    l_0.b(new D(23, this.var_int_p, this.var_int_q + this.var_int_P / 2, 3, 2, 1));
                }
                if (this.var_boolean_q && this.var_a_aK_a != null && this.var_a_aK_a.a != null && this.var_a_aK_a.a.K == 17) {
                    n2 = 0;
                }
                this.b(bo_02, n2);
                GokuMuiControlPause.onNativeCast(this);
            }
        }
    }

    public static void P() {
        a.am.a_am_a().lK = 0;
        c_0.a_c_0_a().void_a(a.am.var_a_bo_0_arr_a[c_0.a_c_0_a().var_a_aK_a.Q], a.ba.c(c_0.a_c_0_a().var_int_p, c_0.a_c_0_a().var_int_q, 2) ? 0 : 1);
    }

    public final void Q() {
        if (this.var_boolean_q && this.bi != 0) {
            a.am.a_am_a().lK = 0;
            return;
        }
        if (!this.var_boolean_q || !this.var_boolean_v && !this.var_boolean_i) {
            long l2 = System.currentTimeMillis();
            if (this.var_boolean_q && l2 - this.var_a_aK_a.az < (long)BrolyCollection397.cooldown(this.var_a_aK_a, this)) {
                if (BlackRoseBoss.hasRoseCostume(this)) {
                    // empty if block
                }
                this.var_a_aK_a.eF = true;
            } else {
                if (this.var_a_aK_a.a.K == 10) {
                    boolean bl2 = this.var_boolean_Q;
                    this.b(false);
                    if (!bl2 && this.var_boolean_Q) {
                        BlackRoseBoss.startCostumeSpiritBombVisual(this);
                    }
                }
                if (this.var_a_aK_a.a.K == 11) {
                    this.b(true);
                }
            }
        } else {
            a.am.a_am_a().lK = 0;
        }
    }

    public final void R() {
        this.var_boolean_Q = false;
        this.var_boolean_R = false;
        this.var_boolean_P = false;
        this.var_boolean_O = false;
        if (this.var_boolean_q && this.var_int_w != 14 && this.var_int_w != 5) {
            this.var_boolean_I = false;
        }
        a.am.a_am_a().lK = 0;
    }

    public final boolean boolean_a(bo_0 bo_02, int n2) {
        if (bo_02 == null) {
            return false;
        }
        this.R();
        this.var_boolean_S = false;
        this.var_boolean_O = true;
        this.var_boolean_P = true;
        this.b(bo_02, n2);
        return true;
    }

    public final void b(boolean bl2) {
        if (!this.var_boolean_O) {
            a.am.a_am_a().lK = 0;
            if (bl2) {
                if (!this.var_boolean_R) {
                    this.aU = 0;
                    this.var_int_ac = 50000;
                    this.aT = 0;
                    this.var_long_m = System.currentTimeMillis();
                    if (this.var_boolean_q) {
                        this.var_boolean_I = true;
                        if (this.var_int_D == 1) {
                            a.aY.a().j((byte)4);
                        }
                        if (a.ba.pU == 170 && this.var_int_D != 1) {
                            a.aY.a().j((byte)4);
                        }
                    }
                    if (this.var_int_D == 1) {
                        a.aZ.a();
                        a.a.ah.s(27, 30);
                    }
                    if (a.ba.pU == 170 && this.var_int_D != 1) {
                        a.aZ.a();
                        a.a.ah.s(27, 30);
                    }
                    this.var_boolean_R = true;
                    BlackRoseBoss.startRoseMakankoCharge(this);
                    return;
                }
            } else if (!this.var_boolean_Q) {
                if (this.var_boolean_q) {
                    a.am.a_am_a().lK = 0;
                    this.var_boolean_I = true;
                    a.aY.a().j((byte)4);
                }
                this.var_boolean_P = false;
                this.aU = 0;
                this.var_boolean_Q = true;
                this.aT = 0;
                this.var_int_ac = 50000;
            }
        }
    }

    public final void b(bo_0 bo_02, int n2) {
        this.var_a_bo_0_a = bo_02;
        if (bo_02.rX >= 0 && bo_02.rX <= 6) {
            int n3 = a.u_0.b(0, bo_02.rX + 4) - 1;
            if (n3 < 0) {
                n3 = 0;
            }
            if (n3 > 6) {
                n3 = 6;
            }
            this.var_a_bo_0_b = a.am.var_a_bo_0_arr_a[n3];
        } else if (bo_02.rX >= 14 && bo_02.rX <= 20) {
            int n4 = a.u_0.b(0, bo_02.rX - 14 + 4) - 1;
            if (n4 < 0) {
                n4 = 0;
            }
            if (n4 > 6) {
                n4 = 6;
            }
            this.var_a_bo_0_b = a.am.var_a_bo_0_arr_a[n4 + 14];
        } else if (bo_02.rX >= 28 && bo_02.rX <= 34) {
            int n5 = a.u_0.b(0, (this.var_byte_n == 1 ? 105 : bo_02.rX) - (this.var_byte_n == 1 ? 105 : 28) + 4) - 1;
            if (n5 < 0) {
                n5 = 0;
            }
            if (n5 > 6) {
                n5 = 6;
            }
            if (this.var_byte_n == 1) {
                n5 = 0;
            }
            this.var_a_bo_0_b = a.am.var_a_bo_0_arr_a[n5 + (this.var_byte_n == 1 ? 105 : 28)];
        } else if (bo_02.rX >= 63 && bo_02.rX <= 69) {
            int n6 = a.u_0.b(0, bo_02.rX - 63 + 4) - 1;
            if (n6 < 0) {
                n6 = 0;
            }
            if (n6 > 6) {
                n6 = 6;
            }
            this.var_a_bo_0_b = a.am.var_a_bo_0_arr_a[n6 + 63];
        } else if (bo_02.rX >= 107 && bo_02.rX <= 109) {
            int n7 = a.u_0.b(0, bo_02.rX - 107 + 4) - 1;
            if (n7 < 0) {
                n7 = 0;
            }
            if (n7 > 6) {
                n7 = 6;
            }
            this.var_a_bo_0_b = a.am.var_a_bo_0_arr_a[n7 + 107];
        } else {
            this.var_a_bo_0_b = bo_02;
        }
        this.aS = n2;
        this.aI = 0;
        this.aR = 0;
        this.aQ = 0;
        this.aP = 0;
        this.aO = 0;
        this.aN = 0;
        this.aM = 0;
        this.aL = 0;
        this.aK = 0;
        this.aJ = 0;
        this.var_a_bv_c = null;
        this.var_a_bv_d = null;
        this.var_a_bv_e = null;
        this.var_int_s = 0;
    }

    public final Z[] a_Z_arr_a() {
        if (this.var_a_bo_0_a == null) {
            return null;
        }
        if (this.var_a_bo_0_b == null) {
            return null;
        }
        return this.aS == 0 ? this.var_a_bo_0_b.a : this.var_a_bo_0_b.b;
    }

    public final void S() {
        if (this.var_boolean_q) {
            bo_0 bo_02 = this.var_a_bo_0_b;
            if (this.var_a_aO_a != null) {
                bo_02 = this.var_a_aO_a.c;
            }
            if (bo_02 != null) {
                O o = new O("vMob");
                O o2 = new O("vChar");
                if (this.var_a_c_0_a != null) {
                    o2.b(this.var_a_c_0_a);
                } else if (this.var_a_m_a != null) {
                    o.b(this.var_a_m_a);
                }
                this.var_a_ba_0_arr_a = new ba_0[o.size() + o2.size()];
                int n2 = 0;
                while (n2 < o.size()) {
                    this.var_a_ba_0_arr_a[n2] = new ba_0();
                    this.var_a_ba_0_arr_a[n2].var_a_bv_h = a.am.var_a_bv_arr_a[bo_02.rY - 1];
                    if (!this.boolean_g()) {
                        this.var_a_ba_0_arr_a[n2].var_a_m_h = (m)o.elementAt(n2);
                    }
                    ++n2;
                }
                n2 = 0;
                while (n2 < o2.size()) {
                    this.var_a_ba_0_arr_a[n2 + o.size()] = new ba_0();
                    this.var_a_ba_0_arr_a[n2 + o.size()].var_a_bv_h = a.am.var_a_bv_arr_a[bo_02.rY - 1];
                    this.var_a_ba_0_arr_a[n2 + o.size()].t = (c_0)o2.elementAt(n2);
                    ++n2;
                }
                n2 = 0;
                if (this.var_a_m_a != null) {
                    n2 = 1;
                } else if (this.var_a_c_0_a != null) {
                    n2 = 2;
                }
                if (o.size() == 0 && o2.size() == 0) {
                    this.R();
                }
                if (this.var_boolean_q && !this.boolean_g() && !this.var_boolean_S) {
                    a.aY.a().a(o, o2, n2);
                    this.var_boolean_S = true;
                    return;
                }
            }
        } else {
            bo_0 bo_03 = this.var_a_bo_0_b;
            if (this.var_a_aO_a != null) {
                bo_03 = this.var_a_aO_a.c;
            }
            if (bo_03 != null) {
                if (this.var_a_m_arr_a != null) {
                    this.var_a_ba_0_arr_a = new ba_0[this.var_a_m_arr_a.length];
                    int n3 = 0;
                    while (n3 < this.var_a_m_arr_a.length) {
                        this.var_a_ba_0_arr_a[n3] = new ba_0();
                        this.var_a_ba_0_arr_a[n3].var_a_bv_h = a.am.var_a_bv_arr_a[bo_03.rY - 1];
                        this.var_a_ba_0_arr_a[n3].var_a_m_h = this.var_a_m_arr_a[n3];
                        ++n3;
                    }
                    this.var_a_m_arr_a = null;
                    return;
                }
                if (this.var_a_c_0_arr_b != null) {
                    this.var_a_ba_0_arr_a = new ba_0[this.var_a_c_0_arr_b.length];
                    int n4 = 0;
                    while (n4 < this.var_a_c_0_arr_b.length) {
                        this.var_a_ba_0_arr_a[n4] = new ba_0();
                        this.var_a_ba_0_arr_a[n4].var_a_bv_h = a.am.var_a_bv_arr_a[bo_03.rY - 1];
                        this.var_a_ba_0_arr_a[n4].t = this.var_a_c_0_arr_b[n4];
                        ++n4;
                    }
                    this.var_a_c_0_arr_b = null;
                }
            }
        }
    }

    public final boolean boolean_k() {
        return this.var_int_p < a.am.kZ ? true : this.var_int_p > a.am.kZ + a.am.kO;
    }

    public final boolean boolean_b() {
        if (this.var_int_q < a.am.la) {
            return false;
        }
        if (this.var_int_q > a.am.la + a.am.kP + 30) {
            return false;
        }
        if (this.boolean_k()) {
            return false;
        }
        return this.var_boolean_af ? false : !this.var_boolean_ag;
    }

    public final void a(int n2, int n3, int n4) {
        this.var_int_l = n2;
        this.var_int_m = n3;
        this.var_int_n = 10;
    }

    public final void c(boolean bl2) {
        this.var_boolean_T = bl2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void c(q_0 q_02) {
        block149: {
            block159: {
                int n2;
                int n3;
                int n4;
                int n5;
                block160: {
                    bP bP2;
                    block161: {
                        block157: {
                            bM bM2;
                            block158: {
                                block156: {
                                    block147: {
                                        Object object;
                                        block152: {
                                            block155: {
                                                block154: {
                                                    block153: {
                                                        block151: {
                                                            block150: {
                                                                if (EgoIntroBossMux.renderBoss(this, q_02)) {
                                                                    EgoBlindnessCombat.drawTarget(this, q_02);
                                                                    return;
                                                                }
                                                                GokuUiZIntro.render(this, q_02);
                                                                if (this.var_java_lang_String_h != null) {
                                                                    if ("SI\u00caU TH\u1ea6N XAIYAN".equalsIgnoreCase(this.var_java_lang_String_h)) {
                                                                        EgoBlindnessCombat.drawTarget(this, q_02);
                                                                        return;
                                                                    }
                                                                    if ("SI\u00caU TH\u1ea6N XAYAN".equalsIgnoreCase(this.var_java_lang_String_h)) {
                                                                        EgoBlindnessCombat.drawTarget(this, q_02);
                                                                        return;
                                                                    }
                                                                    if ("SI\u00caU TH\u1ea6N XAYDA".equalsIgnoreCase(this.var_java_lang_String_h)) {
                                                                        EgoBlindnessCombat.drawTarget(this, q_02);
                                                                        return;
                                                                    }
                                                                    if ("SI\u00caU TH\u1ea6N SAIYAN".equalsIgnoreCase(this.var_java_lang_String_h)) {
                                                                        EgoBlindnessCombat.drawTarget(this, q_02);
                                                                        return;
                                                                    }
                                                                }
                                                                BlackRoseBoss.noteCostumeEquipment(this);
                                                                RoseAccessoryFix.beginFrame(this, q_02);
                                                                if (!RoseRenderOrder.deferFull(this, q_02) && BlackRoseBoss.renderStrict(this, q_02)) {
                                                                    EgoBlindnessCombat.drawTarget(this, q_02);
                                                                    return;
                                                                }
                                                                this.patchSyncActiveVisual();
                                                                BackVisualRegistry.ensure(this.aE);
                                                                RoseLayerFix.drawPetBefore(this, q_02);
                                                                BeastCollectionBackAura.drawBehind(this, q_02);
                                                                NamekCycle.beforeDraw(q_02, this);
                                                                if (this.var_boolean_M) break block149;
                                                                if (!this.var_boolean_aq) break block150;
                                                                this.g(q_02);
                                                                break block149;
                                                            }
                                                            if (!this.var_boolean_T) break block151;
                                                            if (this.var_boolean_p) {
                                                                a.am.lf = this.var_int_p - a.am.kQ;
                                                                a.am.lg = this.var_int_q - a.am.kT - 1;
                                                                if (!ai_0.ck) {
                                                                    a.am.lf += a.am.kY * this.var_int_x;
                                                                }
                                                            }
                                                            break block149;
                                                        }
                                                        c_0 c_02 = this;
                                                        if (!RoamingMiniRender.visible(c_02, c_02.boolean_b())) break block149;
                                                        if (this.var_a_br_0_a != null) {
                                                            object = this.var_a_br_0_a;
                                                            int n6 = 32;
                                                            n5 = 32;
                                                            int n7 = n4 = ai_0.jW % 10 > 5 ? 1 : 0;
                                                            if (((br_0)object).ub > 0) {
                                                                n6 = ((br_0)object).uc;
                                                                n5 = ((br_0)object).ud;
                                                                n4 = 0;
                                                            }
                                                            aq_0.a(q_02, ((br_0)object).am, ((br_0)object).tS, ((br_0)object).tY, ((br_0)object).tU + 3 + n4, n6, n5, ((br_0)object).tR == 1 ? 0 : 2, bp_0.se);
                                                        }
                                                        if (this.var_int_ai <= a.am.kZ || this.var_int_ai >= a.am.kZ + ai_0.jZ) break block147;
                                                        if (!this.var_boolean_q) break block152;
                                                        if (!this.var_boolean_E && !this.var_boolean_C && !this.var_boolean_D) break block147;
                                                        c_0 c_03 = this;
                                                        if (NamekCycle.backPart(c_03, c_03.var_short_b) < var_short_a) break block153;
                                                        c_0 c_04 = this;
                                                        object = a.af.a_bM_a(String.valueOf(this.var_java_lang_String_k) + (NamekCycle.backPart(c_04, c_04.var_short_b) - var_short_a) + "_0");
                                                        if (object != null) {
                                                            ((bM)object).a(this.var_int_af / 2 % ((bM)object).tN, this.var_int_ai, this.var_int_aj + this.aw, this.var_int_ag, 3, q_02);
                                                        }
                                                        break block147;
                                                    }
                                                    c_0 c_05 = this;
                                                    if (NamekCycle.backVisible(c_05, c_05.var_boolean_B)) break block147;
                                                    c_0 c_06 = this;
                                                    if (!NamekCycle.backVisible(c_06, c_06.var_boolean_A)) break block154;
                                                    q_02.a(var_javax_microedition_lcdui_Image_m, 0, this.var_byte_arr_a[this.var_int_ae] * 60, 60, 60, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                                                    break block147;
                                                }
                                                if (this.var_int_ah != 2) break block155;
                                                c_0 c_07 = this;
                                                if (!NamekCycle.backVisible(c_07, c_07.var_boolean_z)) {
                                                    q_02.a(var_javax_microedition_lcdui_Image_g, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                                                    break block147;
                                                } else {
                                                    q_02.a(var_javax_microedition_lcdui_Image_k, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                                                }
                                                break block147;
                                            }
                                            if (this.var_int_ah == 1) {
                                                c_0 c_08 = this;
                                                if (!NamekCycle.backVisible(c_08, c_08.var_boolean_z)) {
                                                    q_02.a(var_javax_microedition_lcdui_Image_e, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                                                    break block147;
                                                } else {
                                                    q_02.a(var_javax_microedition_lcdui_Image_i, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                                                }
                                            }
                                            break block147;
                                        }
                                        if (!this.var_boolean_q) {
                                            c_0 c_09 = this;
                                            if (NamekCycle.backPart(c_09, c_09.var_short_b) >= var_short_a) {
                                                c_0 c_010 = this;
                                                object = a.af.a_bM_a(String.valueOf(this.var_java_lang_String_k) + (NamekCycle.backPart(c_010, c_010.var_short_b) - var_short_a) + "_0");
                                                if (object != null) {
                                                    ((bM)object).a(this.var_int_af / 2 % ((bM)object).tN, this.var_int_ai, this.var_int_aj + this.aw, this.var_int_ag, 3, q_02);
                                                }
                                            } else {
                                                c_0 c_011 = this;
                                                if (!NamekCycle.backVisible(c_011, c_011.var_boolean_B)) {
                                                    c_0 c_012 = this;
                                                    if (NamekCycle.backVisible(c_012, c_012.var_boolean_A)) {
                                                        q_02.a(var_javax_microedition_lcdui_Image_m, 0, this.var_byte_arr_a[this.var_int_ae] * 60, 60, 60, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                                                    } else if (this.var_boolean_D) {
                                                        if (this.var_int_ah == 2) {
                                                            c_0 c_013 = this;
                                                            if (!NamekCycle.backVisible(c_013, c_013.var_boolean_z)) {
                                                                q_02.a(var_javax_microedition_lcdui_Image_g, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                                                            } else {
                                                                q_02.a(var_javax_microedition_lcdui_Image_k, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                                                            }
                                                        } else if (this.var_int_ah == 1) {
                                                            c_0 c_014 = this;
                                                            if (!NamekCycle.backVisible(c_014, c_014.var_boolean_z)) {
                                                                q_02.a(var_javax_microedition_lcdui_Image_e, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                                                            } else {
                                                                q_02.a(var_javax_microedition_lcdui_Image_i, 0, this.var_byte_arr_a[this.var_int_ae] * 40, 50, 40, this.var_int_ag, this.var_int_ai + this.var_int_ak, this.var_int_aj + this.var_int_al + this.aw, 0);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (a.ba.U() && this.var_int_q >= a.ba.pN - 48 || this.var_boolean_h) break block149;
                                    if (this.var_boolean_ac && ai_0.jW % 2 == 0) {
                                        q_02.p(16185600);
                                        if (this.var_a_c_0_d != null) {
                                            q_02.b(this.var_int_p, this.var_int_q - this.var_int_P / 2, this.var_a_c_0_d.var_int_p, this.var_a_c_0_d.var_int_q - this.var_a_c_0_d.var_int_P / 2);
                                        }
                                        if (this.var_a_m_c != null) {
                                            q_02.b(this.var_int_p, this.var_int_q - this.var_int_P / 2, this.var_a_m_c.cp, this.var_a_m_c.cq - this.var_a_m_c.cm / 2);
                                        }
                                    }
                                    if (!this.var_boolean_q) break block156;
                                    if (BlackRoseBoss.hasRoseCostume(this)) break block157;
                                    if (!var_boolean_an) break block158;
                                }
                                if (!(this.var_short_n >= 0 || this.var_int_w != 1 && this.var_int_w != 6 || a.af.a() - this.var_long_r <= 0L || this.var_boolean_Z)) {
                                    c_0 c_015 = this;
                                    if (CaptainCollectionAura.a(c_015, c_015.var_int_J) >= 16) {
                                        int n8 = 7598;
                                        c_0 c_016 = this;
                                        if (CaptainCollectionAura.a(c_016, c_016.var_int_J) >= 17) {
                                            n8 = 7676;
                                        }
                                        c_0 c_017 = this;
                                        if (CaptainCollectionAura.a(c_017, c_017.var_int_J) >= 18) {
                                            n8 = 7677;
                                        }
                                        c_0 c_018 = this;
                                        if (CaptainCollectionAura.a(c_018, c_018.var_int_J) >= 19) {
                                            n8 = 7678;
                                        }
                                        if (CaptainCollectionAura.renderPower(this) >= 160000000000L) {
                                            n8 = 16800;
                                        } else if (CaptainCollectionAura.renderPower(this) >= 120000000000L) {
                                            n8 = 16799;
                                        } else if (CaptainCollectionAura.renderPower(this) >= 100000000000L) {
                                            n8 = 16798;
                                        } else if (CaptainCollectionAura.renderPower(this) >= 80010000000L) {
                                            n8 = 7677;
                                        }
                                        if (n8 != -1) {
                                            J j = aq_0.a[n8];
                                            if (j == null) {
                                                aq_0.B(n8);
                                            } else {
                                                n8 = ai_0.jW / 4 % 4 * (q_0.b(j.V) / 4);
                                                q_02.a(j.V, 0, n8, q_0.a(j.V), q_0.b(j.V) / 4, 0, this.var_int_p, this.var_int_q + 2, 33);
                                            }
                                        }
                                    }
                                }
                            }
                            if (!(this.var_boolean_q && !var_boolean_am || this.var_short_n < 0 || this.var_int_w != 1 && this.var_int_w != 6 || ai_0.var_a_aa_0_a.br || a.af.a() - this.var_long_r <= 0L || (bM2 = a.af.a_bM_a(String.valueOf(this.var_java_lang_String_l) + this.var_short_n + "_0")) == null)) {
                                bM2.a(ai_0.jW / 4 % bM2.tN, this.var_int_p, this.var_int_q, this.var_int_x == 1 ? 0 : 2, 33, q_02);
                            }
                        }
                        this.i(q_02);
                        if (this.var_short_o != -1) {
                            if (this.var_a_bM_b != null) {
                                this.var_a_bM_b.a(ai_0.jW / 4 % this.var_a_bM_b.tN, this.var_int_p, this.var_int_q + 3, this.var_int_x == 1 ? 0 : 2, 33, q_02);
                            } else {
                                this.var_a_bM_b = a.af.a_bM_a(String.valueOf(this.var_java_lang_String_m) + this.var_short_o + "_0");
                            }
                        }
                        this.d(q_02);
                        if (this.var_int_n > 0) {
                            if (ai_0.jW % 2 == 0) {
                                this.a(q_02, this.var_int_l, this.var_int_m, this.var_int_x, 25, true);
                            } else if (this.var_int_n > 5) {
                                this.a(q_02, this.var_int_l, this.var_int_m, this.var_int_x, 7, true);
                            }
                        }
                        if (!this.boolean_b() && this.var_a_bo_0_a != null && (this.var_a_bo_0_a.rX < 70 || this.var_a_bo_0_a.rX > 76) && (this.var_a_bo_0_a.rX < 77 || this.var_a_bo_0_a.rX > 83)) break block159;
                        if (this.var_int_w == 15 || this.var_short_arr_a != null && this.var_short_arr_a[0] > 0) break block149;
                        az_0 az_02 = a.am.var_a_az_0_arr_a[this.int_b(this.aB)];
                        n5 = var_int_arr_arr_arr_a[this.var_int_S][0][2] - az_02.a[c_0.var_int_arr_arr_arr_a[this.var_int_S][0][0]].ar + 5;
                        if (this.var_boolean_u && !this.var_boolean_q) break block160;
                        if (this.var_boolean_q) break block161;
                        if (NamekSquadWorldChain.dormantOrFuture(this)) {
                            bP2 = bP.L;
                        }
                        if (a.ba.pU == 113 && this.var_int_q >= 360) break block160;
                    }
                    if (this.var_boolean_q) {
                        n4 = n5 + 5;
                        this.a(q_02, this.var_int_p, this.var_int_q - n4 + 3);
                    } else {
                        n4 = c_0.var_a_c_0_b.var_a_k_0_a != null && this.var_int_N == c_0.var_a_c_0_b.var_a_k_0_a.fy ? 1 : 0;
                        n3 = this.var_byte_e != 3 && this.var_byte_e != 5 ? 0 : 1;
                        int n9 = n2 = this.var_byte_e == 4 ? 1 : 0;
                        if (this.var_java_lang_String_h.startsWith("$")) {
                            this.var_java_lang_String_h = this.var_java_lang_String_h.substring(1);
                            this.var_boolean_W = true;
                        }
                        if (this.var_java_lang_String_h.startsWith("#")) {
                            this.var_java_lang_String_h = this.var_java_lang_String_h.substring(1);
                            this.var_boolean_X = true;
                        }
                        if (c_0.a_c_0_a().var_a_c_0_a != null && c_0.a_c_0_a().var_a_c_0_a.equals(this)) {
                            this.a(q_02, this.var_int_p, this.var_int_q - (n5 += 5) + 3);
                        }
                        int n10 = n5 + bP.k.z();
                        bP2 = bP.L;
                        if (this.var_boolean_W || this.var_boolean_X) {
                            bP2 = bP.N;
                        } else if (n3 != 0) {
                            bP2 = bP.F;
                        } else if (n2 != 0) {
                            bP2 = bP.G;
                        } else if (n4 != 0) {
                            bP2 = bP.H;
                        }
                        if (a.ba.pU == 170) {
                            if (this.var_int_ap == 2325) {
                                bP2 = bP.var_a_bP_q;
                            } else if (this.var_int_ap == 2323) {
                                bP2 = bP.p;
                            }
                        }
                        if (NamekSquadWorldChain.dormantOrFuture(this)) {
                            bP2 = bP.L;
                        }
                        if ((this.var_boolean_t || n3 != 0 || n2 != 0) && n4 == 0) {
                            if (a.af.jK == 1) {
                                bP2.a(q_02, this.var_java_lang_String_h, this.var_int_p, this.var_int_q - n10, 2, bP.I);
                            } else {
                                bP2.a(q_02, this.var_java_lang_String_h, this.var_int_p, this.var_int_q - n10, 2);
                            }
                            n10 += bP.k.z();
                        }
                        if (n4 != 0) {
                            if (c_0.a_c_0_a().var_a_c_0_a != null && c_0.a_c_0_a().var_a_c_0_a.equals(this)) {
                                bP2.a(q_02, this.var_java_lang_String_h, this.var_int_p, this.var_int_q - n10, 2, bP.I);
                            } else if (this.var_a_c_0_a == null) {
                                bP2.a(q_02, this.var_java_lang_String_h, this.var_int_p - 10, this.var_int_q - n10 + 3, 0, bP.o);
                                this.a(q_02, this.var_int_p - 16, this.var_int_q - n10 + 10);
                            }
                        }
                    }
                }
                BadgeRender.draw(this, q_02, n5);
                if (this.var_a_bo_0_a == null || this.a_Z_arr_a() == null || this.aI >= this.a_Z_arr_a().length) {
                    this.g(q_02);
                }
                if (this.var_a_bx_0_a != null) {
                    this.var_a_bx_0_a.aN(q_02);
                }
                if (this.var_a_aO_a != null) {
                    this.var_a_aO_a.ay(q_02);
                }
                this.e(q_02);
                RoseLayerFix.renderMountBefore(this, q_02);
                if (this.var_short_o != -1) {
                    if (this.var_a_bM_c != null) {
                        this.var_a_bM_c.a(ai_0.jW / 4 % this.var_a_bM_c.tN, this.var_int_p, this.var_int_q + 8, this.var_int_x == 1 ? 0 : 2, 33, q_02);
                    } else {
                        this.var_a_bM_c = a.af.a_bM_a(String.valueOf(this.var_java_lang_String_m) + this.var_short_o + "_1");
                    }
                }
                if (!BlackRoseBoss.hasRoseCostume(this)) {
                    if (var_boolean_an) {
                        if (this.var_int_w != 1 && this.var_int_w != 6) {
                            this.var_long_r = a.af.a() + 1500L;
                            this.var_boolean_U = true;
                            this.var_boolean_V = true;
                        } else if (a.af.a() - this.var_long_r > 0L) {
                            if (this.var_boolean_Z) {
                                if (ai_0.jW % 2 == 0) {
                                    ++this.aV;
                                }
                                if (this.aV > 6) {
                                    this.aV = 0;
                                }
                                q_02.a(ai_0.var_javax_microedition_lcdui_Image_arr_e[this.aV], this.var_int_p, this.var_int_q + 9, 33);
                            } else {
                                c_0 c_019 = this;
                                if (CaptainCollectionAura.a(c_019, c_019.var_int_J) >= 14 && !ai_0.cg) {
                                    n4 = 0;
                                    if (a.af.a() - this.var_long_r > -1000L && this.var_boolean_U) {
                                        n4 = 1;
                                        this.var_boolean_U = false;
                                    }
                                    if (a.af.a() - this.var_long_r > -500L && this.var_boolean_V) {
                                        n4 = 1;
                                        this.var_boolean_V = false;
                                    }
                                    if (n4 != 0) {
                                        ai_0.a().a(-1, this.var_int_p - -8, this.var_int_q);
                                        ai_0.a().a(1, this.var_int_p - 8, this.var_int_q);
                                        this.void_b(1);
                                    }
                                }
                                c_0 c_020 = this;
                                if (CaptainCollectionAura.a(c_020, c_020.var_int_J) == 14) {
                                    if (ai_0.jW % 2 == 0) {
                                        ++this.aV;
                                    }
                                    if (this.aV > 6) {
                                        this.aV = 0;
                                    }
                                    q_02.a(ai_0.var_javax_microedition_lcdui_Image_arr_d[this.aV], this.var_int_p, this.var_int_q + 9, 33);
                                } else {
                                    c_0 c_021 = this;
                                    if (CaptainCollectionAura.a(c_021, c_021.var_int_J) == 15) {
                                        if (ai_0.jW % 2 == 0) {
                                            ++this.aV;
                                        }
                                        if (this.aV > 6) {
                                            this.aV = 0;
                                        }
                                        q_02.a(ai_0.var_javax_microedition_lcdui_Image_arr_e[this.aV], this.var_int_p, this.var_int_q + 9, 33);
                                    } else {
                                        c_0 c_022 = this;
                                        if (CaptainCollectionAura.a(c_022, c_022.var_int_J) >= 16) {
                                            n4 = -1;
                                            c_0 c_023 = this;
                                            if (CaptainCollectionAura.a(c_023, c_023.var_int_J) >= 16) {
                                                c_0 c_024 = this;
                                                if (CaptainCollectionAura.a(c_024, c_024.var_int_J) < 18) {
                                                    n4 = 7599;
                                                }
                                            }
                                            if (n4 != -1) {
                                                J j = aq_0.a[7599];
                                                if (j == null) {
                                                    aq_0.B(7599);
                                                } else {
                                                    n2 = ai_0.jW / 4 % 4 * (q_0.b(j.V) / 4);
                                                    q_02.a(j.V, 0, n2, q_0.a(j.V), q_0.b(j.V) / 4, 0, this.var_int_p, this.var_int_q + 2, 33);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if ((!this.var_boolean_q || var_boolean_am) && this.var_short_n >= 0) {
                        if (this.var_int_w != 1 && this.var_int_w != 6) {
                            this.var_long_r = a.af.a() + 1500L;
                            this.var_boolean_U = true;
                            this.var_boolean_V = true;
                        } else if (!ai_0.var_a_aa_0_a.br && !ai_0.cg) {
                            bM bM3;
                            n4 = 0;
                            if (a.af.a() - this.var_long_r > -1000L && this.var_boolean_U) {
                                n4 = 1;
                                this.var_boolean_U = false;
                            }
                            if (a.af.a() - this.var_long_r > -500L && this.var_boolean_V) {
                                n4 = 1;
                                this.var_boolean_V = false;
                            }
                            if (n4 != 0) {
                                ai_0.a().a(-1, this.var_int_p - -8, this.var_int_q);
                                ai_0.a().a(1, this.var_int_p - 8, this.var_int_q);
                                this.void_b(1);
                            }
                            if (a.af.a() - this.var_long_r > 0L && (bM3 = a.af.a_bM_a(String.valueOf(this.var_java_lang_String_l) + this.var_short_n + "_1")) != null) {
                                bM3.a(ai_0.jW / 4 % bM3.tN, this.var_int_p, this.var_int_q + 2, this.var_int_x == 1 ? 0 : 2, 33, q_02);
                            }
                        }
                    }
                }
                RoseCollectionAuraMux.paint(this, q_02, this.var_int_p, this.var_int_q, this.var_int_x);
                RoseAccessoryFix.flushBack(this, q_02);
                BlackRoseBoss.renderCostumeFull(this, q_02);
                RoseLayerFix.renderMountAfter(this, q_02);
                RoseLayerFix.drawPetAfter(this, q_02);
                this.j(q_02);
                if (this.var_boolean_ao || this.var_short_c == 0 || this.var_short_d == 0 || this.var_int_w == 14) break block149;
                n4 = 0;
                n3 = this.var_int_p - 30;
                n2 = this.var_int_q - 15;
                if (a.u_0.j(this.var_int_q - this.var_short_d) > 150) {
                    if (this.var_int_q > this.var_short_d) {
                        n4 = 7;
                        n3 = this.var_int_p;
                        n2 = this.var_int_q - 15 - 60;
                    } else {
                        n4 = 5;
                        n3 = this.var_int_p;
                        n2 = this.var_int_q - 15 + 60;
                    }
                } else if (this.var_int_p > this.var_short_c) {
                    n4 = 2;
                } else if (this.var_int_p <= this.var_short_c) {
                    n3 = this.var_int_p + 30;
                }
                if (ai_0.jW % 10 >= 5) {
                    if (a.u_0.j(this.var_int_p - this.var_short_c) > 100) {
                        q_02.a(a.am.var_javax_microedition_lcdui_Image_bs, 0, 0, 13, 16, n4, n3, n2, bp_0.se);
                        BeastCollectionFootAura.drawInFront(this, q_02);
                        EgoBlindnessCombat.drawTarget(this, q_02);
                        return;
                    }
                    if (a.u_0.j(this.var_int_p - this.var_short_c) < 50) {
                        q_02.a(aa_0.var_javax_microedition_lcdui_Image_Z, this.var_short_c + -30, this.var_short_d - 60 + 5, 0);
                    }
                }
                break block149;
            }
            if (this.var_a_bo_0_a != null) {
                this.aI = this.a_Z_arr_a().length;
                this.var_a_bo_0_a = null;
            }
            this.var_a_ba_0_arr_a = null;
            this.var_a_bv_a = null;
            this.var_a_bv_b = null;
            this.aG = -1;
            this.aH = -1;
        }
        BeastCollectionFootAura.drawInFront(this, q_02);
        EgoBlindnessCombat.drawTarget(this, q_02);
    }

    private void d(q_0 q_02) {
        if (this.var_int_z == -30111) {
            return;
        }
        int n2 = 0;
        while (n2 < this.var_a_O_g.size()) {
            D d2 = (D)this.var_a_O_g.elementAt(n2);
            if (d2.eA >= 201) {
                d2.p(q_02);
            }
            ++n2;
        }
    }

    private void e(q_0 q_02) {
        if (RoseZAssistFx.shouldHideProjectile(this)) {
            return;
        }
        if (this.var_int_z == -30111) {
            return;
        }
        if (this.var_a_ba_0_arr_a != null) {
            int n2 = 0;
            while (n2 < this.var_a_ba_0_arr_a.length) {
                if (this.var_a_ba_0_arr_a[n2] != null) {
                    if (this.var_a_ba_0_arr_a[n2].var_a_m_h != null) {
                        int n3 = this.var_a_ba_0_arr_a[n2].var_a_m_h.cq;
                        if (this.var_a_ba_0_arr_a[n2].var_a_m_h instanceof bi_0) {
                            n3 = this.var_a_ba_0_arr_a[n2].var_a_m_h.cq - 60;
                        }
                        if (this.var_a_ba_0_arr_a[n2].var_a_m_h instanceof bg_0) {
                            n3 = this.var_a_ba_0_arr_a[n2].var_a_m_h.cq - 50;
                        }
                        if (this.var_a_ba_0_arr_a[n2].var_a_m_h instanceof b_0) {
                            n3 = this.var_a_ba_0_arr_a[n2].var_a_m_h.cq - 40;
                        }
                        aq_0.b(q_02, this.var_a_ba_0_arr_a[n2].u(), this.var_a_ba_0_arr_a[n2].var_a_m_h.cp, n3, 0, 33);
                    } else if (this.var_a_ba_0_arr_a[n2].t != null) {
                        aq_0.b(q_02, this.var_a_ba_0_arr_a[n2].u(), this.var_a_ba_0_arr_a[n2].t.var_int_p, this.var_a_ba_0_arr_a[n2].t.var_int_q, 0, 33);
                    }
                }
                ++n2;
            }
        }
        if (this.aH >= 0 && this.var_a_bv_b != null) {
            aq_0.b(q_02, this.var_a_bv_b.a[this.aH].gk, this.var_int_p + this.var_a_bv_b.a[this.aH].gi, this.var_int_q + this.var_a_bv_b.a[this.aH].gj, 0, 3);
        }
    }

    public final void a(q_0 q_02, int n2, int n3) {
        int n4 = (int)((long)((int)this.var_long_c * 100) / this.var_long_d) / 10 - 1;
        if (n4 < 0) {
            n4 = 0;
        }
        if (n4 > 9) {
            n4 = 9;
        }
        if (!this.var_boolean_q) {
            q_02.a(a.m.r, 0, 6 * (9 - n4), 9, 6, 0, n2, n3 - bP.k.z() - 6, 3);
        }
        if (this.var_byte_e != 0 || c_0.a_c_0_a().var_byte_g != 0 && this.var_byte_g != 0 && (this.var_byte_g == 8 || c_0.a_c_0_a().var_byte_g == 8 || this.var_byte_g != c_0.a_c_0_a().var_byte_g)) {
            this.aW = (int)(this.var_long_c * 100L / this.var_long_d * (long)this.aX) / 100;
            n4 = (int)(this.var_long_c * 100L / this.var_long_d);
            this.var_javax_microedition_lcdui_Image_n = n4 < 30 ? a.am.var_javax_microedition_lcdui_Image_bj : (n4 < 60 ? a.am.var_javax_microedition_lcdui_Image_bk : a.am.var_javax_microedition_lcdui_Image_bm);
            int n5 = q_0.a(a.am.var_javax_microedition_lcdui_Image_bl);
            int n6 = q_0.b(a.am.var_javax_microedition_lcdui_Image_bl);
            n4 = n5 * n4 / 100;
            q_02.a(a.am.var_javax_microedition_lcdui_Image_bl, n2 - (n5 >> 1), n3 - 1, 20);
            if (this.aW >= 5 || ai_0.jW % 6 < 3) {
                q_02.a(this.var_javax_microedition_lcdui_Image_n, 0, 0, n4, n6, 0, n2 - (n5 >> 1), n3 - 1, 20);
            }
        }
    }

    public final void f(q_0 q_02) {
        if (EgoIntroBossMux.isBossActor(this)) {
            return;
        }
        if (this.var_int_z == -30111) {
            return;
        }
        if (!(this.var_boolean_T || this.aB == 377 || this.aC == 471 || this.var_boolean_h || this.var_boolean_x)) {
            byte by2 = a.ba.aA;
            if (!(a.ba.pU >= 114 && a.ba.pU <= 120 || a.ba.pU == 127 || a.ba.pU == 128 || a.ba.c(this.var_int_g + by2 / 2, this.var_int_h + 1, 4))) {
                if (a.ba.g((this.var_int_g - by2 / 2) / by2, (this.var_int_h + 1) / by2) == 0) {
                    q_02.f(this.var_int_g / by2 * by2, (this.var_int_h - 30) / by2 * by2, 100, 100);
                } else if (a.ba.g((this.var_int_g + by2 / 2) / by2, (this.var_int_h + 1) / by2) == 0) {
                    q_02.f(this.var_int_g / by2 * by2, (this.var_int_h - 30) / by2 * by2, by2, 100);
                } else if (a.ba.c(this.var_int_g - by2 / 2, this.var_int_h + 1, 8)) {
                    q_02.f(this.var_int_g / 24 * by2, (this.var_int_h - 30) / by2 * by2, by2, 100);
                }
            }
            q_02.a(a.ba.bN, this.var_int_g, this.var_int_h, 3);
            q_02.f(a.am.kZ, a.am.la - ai_0.ko, a.am.kO, a.am.kP + 2 * ai_0.ko);
        }
    }

    public final void T() {
        int n2 = 0;
        this.var_int_g = this.var_int_p;
        if (a.ba.c(this.var_int_p, this.var_int_q, 2)) {
            this.var_int_h = this.var_int_q;
        } else {
            this.var_int_h = this.var_int_q;
            while (n2 < 30) {
                ++n2;
                this.var_int_h += 24;
                if (!a.ba.c(this.var_int_g, this.var_int_h, 2)) continue;
                if (this.var_int_h % 24 == 0) break;
                this.var_int_h -= this.var_int_h % 24;
                return;
            }
        }
    }

    private void g(q_0 q_02) {
        if (this.var_int_z == -30111) {
            return;
        }
        try {
            if (this.var_boolean_aq) {
                this.a(q_02, this.bu, this.bv, this.var_int_x, this.var_int_S, false);
            } else if (this.var_boolean_u) {
                if (this.var_boolean_q) {
                    if (ai_0.jW % 50 != 48 && ai_0.jW % 50 != 90) {
                        aq_0.b(q_02, 1195, this.var_int_p, this.var_int_q - 18, 0, 3);
                    } else {
                        aq_0.b(q_02, 1196, this.var_int_p, this.var_int_q - 18, 0, 3);
                    }
                    return;
                }
            } else {
                this.a(q_02, this.var_int_p, this.var_int_q + this.aw, this.var_int_x, this.var_int_S, true);
            }
        }
        catch (Exception exception) {}
    }

    public final void a(q_0 q_02, short[] sArray, int n2, int n3, int n4, boolean bl2) {
        if (BlackRoseBoss.suppressNativeRoseLayer(this)) {
            return;
        }
        int n5 = 0;
        int n6 = 0;
        if (this.var_int_w == 6) {
            n5 = 8;
            n6 = 17;
        }
        if (this.var_int_w == 1) {
            if (this.var_int_t % 15 < 5) {
                n5 = 8;
                n6 = 17;
            } else {
                n5 = 8;
                n6 = 18;
            }
        }
        if (this.var_int_w == 2) {
            if (this.var_int_S <= 3) {
                n5 = 7;
                n6 = 17;
            } else {
                n5 = 7;
                n6 = 18;
            }
        }
        if (this.var_int_w == 3 || this.var_int_w == 9) {
            n5 = 5;
            n6 = 20;
        }
        if (this.var_int_w == 4) {
            if (this.var_int_S == 8) {
                n5 = 5;
                n6 = 16;
            } else {
                n5 = 5;
                n6 = 20;
            }
        }
        if (this.var_int_w == 10) {
            if (this.var_int_S == 8) {
                n5 = 0;
                n6 = 23;
            } else {
                n5 = 5;
                n6 = 22;
            }
        }
        if (this.var_byte_h > 0) {
            n5 = 5;
            n6 = 18;
        }
        if (this.var_a_bo_0_a != null && this.a_Z_arr_a() != null && this.aI < this.a_Z_arr_a().length) {
            n5 = -1;
            n6 = 17;
        }
        ++this.aY;
        if (this.aY > 10000) {
            this.aY = 0;
        }
        int n7 = this.aY / 4 % sArray.length;
        if (!bl2) {
            if (sArray.length == 2) {
                n7 = 1;
            }
            if (sArray.length == 3) {
                if (sArray[2] >= 0) {
                    n7 = 2;
                    if (ai_0.jW % 10 > 5) {
                        n7 = 1;
                    }
                } else {
                    n7 = 1;
                }
            }
        } else if (sArray.length > 1 && (n7 == 0 || n7 == 1) && this.var_int_w != 1 && this.var_int_w != 6) {
            this.aY = 0;
            n7 = 0;
            if (ai_0.jW % 10 > 5) {
                n7 = 1;
            }
        }
        aq_0.b(q_02, sArray[n7], n2 + (n4 == 1 ? -n5 : n5), n3 - n6, n4 == 1 ? 0 : 2, bp_0.se);
    }

    public final boolean boolean_a(int n2) {
        az_0 az_02 = a.am.var_a_az_0_arr_a[this.aB];
        az_0 az_03 = a.am.var_a_az_0_arr_a[this.aC];
        az_0 az_04 = a.am.var_a_az_0_arr_a[this.aD];
        int n3 = 0;
        while (n3 < var_int_arr_arr_arr_a.length) {
            if (n2 == az_02.a[c_0.var_int_arr_arr_arr_a[n3][0][0]].J) {
                return true;
            }
            if (n2 == az_03.a[c_0.var_int_arr_arr_arr_a[n3][1][0]].J) {
                return true;
            }
            if (n2 == az_04.a[c_0.var_int_arr_arr_arr_a[n3][2][0]].J) {
                return true;
            }
            ++n3;
        }
        return false;
    }

    public final void a(q_0 q_02, int n2, int n3, int n4) {
        az_0 az_02 = a.am.var_a_az_0_arr_a[this.aB];
        aq_0.b(q_02, az_02.a[c_0.var_int_arr_arr_arr_a[0][0][0]].J, n2, n3, 0, 10);
    }

    public final void b(q_0 q_02, int n2, int n3, int n4) {
        az_0 az_02 = a.am.var_a_az_0_arr_a[this.aB];
        aq_0.b(q_02, az_02.a[c_0.var_int_arr_arr_arr_a[0][0][0]].J, n2 + var_int_arr_arr_arr_a[0][0][1] + az_02.a[c_0.var_int_arr_arr_arr_a[0][0][0]].aq - 3, n3 + 3, n4, 36);
    }

    public final void a(q_0 q_02, int n2, int n3, int n4, int n5, boolean bl2) {
        VegetaEgoHeadFrames.beforeDraw(this, n5);
        RoseAccessoryFix.renderBack(this, q_02, n2, n3, n4, bl2);
        if (BlackRoseBoss.suppressNativeRoseLayer(this)) {
            return;
        }
        this.var_a_az_0_a = a.am.var_a_az_0_arr_a[this.aB];
        this.var_a_az_0_b = a.am.var_a_az_0_arr_a[this.aC];
        this.var_a_az_0_c = a.am.var_a_az_0_arr_a[this.aD];
        if (this.aE >= 0 && this.var_int_w != 14) {
            if (!f_0.a.containsKey(String.valueOf(this.aE))) {
                f_0.a.put(String.valueOf(this.aE), new f_0());
                a.aY.a().X(this.aE);
            } else {
                f_0 f_02 = (f_0)f_0.a.get(String.valueOf(this.aE));
                if (f_02.e != null && bl2) {
                    this.a(q_02, f_02.e, n2, n3, n4, true);
                }
            }
        }
        int n6 = 2;
        int n7 = 24;
        int n8 = bp_0.sa;
        int n9 = -1;
        if (n4 == 1) {
            n6 = 0;
            n7 = 0;
            n8 = 0;
            n9 = 1;
        }
        if (this.var_int_w == 14) {
            if (ai_0.jW % 4 > 0) {
                q_02.a(bk_0.bS, n2, n3 - this.var_int_P - 11, 3);
            }
            int n10 = 0;
            if (this.aB == 89 || this.aB == 457 || this.aB == 460 || this.aB == 461 || this.aB == 462 || this.aB == 463 || this.aB == 464 || this.aB == 465 || this.aB == 466) {
                n10 = 15;
            }
            if (this.aB == 1291) {
                n10 = 23;
            }
            aq_0.b(q_02, 834, n2, n3 - var_int_arr_arr_arr_a[n5][2][2] + this.var_a_az_0_c.a[c_0.var_int_arr_arr_arr_a[n5][2][0]].ar - 2 + n10, n6, bp_0.rZ);
            aq_0.b(q_02, 79, n2, n3 - this.var_int_P - 8, 0, 33);
            aq_0.b(q_02, this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].J, n2 + (var_int_arr_arr_arr_a[n5][0][1] + this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].aq) * n9, n3 - var_int_arr_arr_arr_a[n5][0][2] + this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].ar, n6, n7);
            this.b(q_02, n5, n3 - var_int_arr_arr_arr_a[n5][2][2] + this.var_a_az_0_c.a[c_0.var_int_arr_arr_arr_a[n5][2][0]].ar);
            if (c_0.boolean_b(this.aB)) {
                az_0 az_02 = a.am.var_a_az_0_arr_a[this.int_b(this.aB)];
                aq_0.b(q_02, az_02.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].J, n2 + (var_int_arr_arr_arr_a[n5][0][1] + az_02.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].aq) * n9, n3 - var_int_arr_arr_arr_a[n5][0][2] + az_02.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].ar, n6, n7);
            } else {
                aq_0.b(q_02, this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].J, n2 + (var_int_arr_arr_arr_a[n5][0][1] + this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].aq) * n9, n3 - var_int_arr_arr_arr_a[n5][0][2] + this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].ar, n6, n7);
            }
            int n11 = n3 - var_int_arr_arr_arr_a[n5][2][2] + this.var_a_az_0_c.a[c_0.var_int_arr_arr_arr_a[n5][2][0]].ar;
            int n12 = n5;
            q_0 q_03 = q_02;
            c_0 c_02 = this;
            try {
                if (c_02.var_short_p != -1) {
                    if (c_0.c(n12)) {
                        if (c_02.var_a_bM_g != null) {
                            c_02.var_a_bM_g.a(ai_0.jW / 4 % c_02.var_a_bM_g.tN, c_02.var_int_p + var_int_arr_arr_b[n12][0] * (c_02.var_int_x == 1 ? 1 : -1), n11 + var_int_arr_arr_b[n12][1], c_02.var_int_x == 1 ? 0 : 2, 33, q_03);
                        } else {
                            c_02.var_a_bM_g = a.af.a_bM_a(String.valueOf(c_02.var_java_lang_String_o) + c_02.var_java_lang_String_p + c_02.var_short_p);
                        }
                    } else if (c_02.var_a_bM_e != null) {
                        c_02.var_a_bM_e.a(ai_0.jW / 4 % c_02.var_a_bM_e.tN, c_02.var_int_p + var_int_arr_arr_b[n12][0] * (c_02.var_int_x == 1 ? 1 : -1), n11 + var_int_arr_arr_b[n12][1], c_02.var_int_x == 1 ? 0 : 2, 33, q_03);
                    } else {
                        c_02.var_a_bM_e = a.af.a_bM_a(String.valueOf(c_02.var_java_lang_String_o) + c_02.var_short_p);
                    }
                }
            }
            catch (Exception exception) {}
            this.a(q_02, n2 + (var_int_arr_arr_arr_a[n5][0][1] + this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].aq) * n9, n3 - var_int_arr_arr_arr_a[n5][0][2] + this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].ar, n6, n7);
        } else {
            this.b(q_02, n5, n3 - var_int_arr_arr_arr_a[n5][2][2] + this.var_a_az_0_c.a[c_0.var_int_arr_arr_arr_a[n5][2][0]].ar);
            try {
                if (c_0.boolean_b(this.aB)) {
                    az_0 az_03 = a.am.var_a_az_0_arr_a[this.int_b(this.aB)];
                    aq_0.b(q_02, az_03.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].J, n2 + (var_int_arr_arr_arr_a[n5][0][1] + az_03.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].aq) * n9, n3 - var_int_arr_arr_arr_a[n5][0][2] + az_03.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].ar, n6, n7);
                } else {
                    aq_0.b(q_02, this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].J, n2 + (var_int_arr_arr_arr_a[n5][0][1] + this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].aq) * n9, n3 - var_int_arr_arr_arr_a[n5][0][2] + this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].ar, n6, n7);
                }
                aq_0.b(q_02, this.var_a_az_0_b.a[c_0.var_int_arr_arr_arr_a[n5][1][0]].J, n2 + (var_int_arr_arr_arr_a[n5][1][1] + this.var_a_az_0_b.a[c_0.var_int_arr_arr_arr_a[n5][1][0]].aq) * n9, n3 - var_int_arr_arr_arr_a[n5][1][2] + this.var_a_az_0_b.a[c_0.var_int_arr_arr_arr_a[n5][1][0]].ar, n6, n7);
                aq_0.b(q_02, this.var_a_az_0_c.a[c_0.var_int_arr_arr_arr_a[n5][2][0]].J, n2 + (var_int_arr_arr_arr_a[n5][2][1] + this.var_a_az_0_c.a[c_0.var_int_arr_arr_arr_a[n5][2][0]].aq) * n9, n3 - var_int_arr_arr_arr_a[n5][2][2] + this.var_a_az_0_c.a[c_0.var_int_arr_arr_arr_a[n5][2][0]].ar, n6, n7);
                this.a(q_02, n2 + (var_int_arr_arr_arr_a[n5][0][1] + this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].aq) * n9, n3 - var_int_arr_arr_arr_a[n5][0][2] + this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].ar, n6, n7);
            }
            catch (Exception exception) {}
        }
        int n13 = this.var_int_P = this.var_byte_n != 1 && !this.var_boolean_ag ? var_int_arr_arr_arr_a[0][0][2] + this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[0][0][0]].ar + 10 : 60;
        n4 = a.u_0.j(this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].ar) >= 22 ? (this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].ar < 0 ? this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].ar + 5 : this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].ar - 5) : this.var_a_az_0_a.a[c_0.var_int_arr_arr_arr_a[n5][0][0]].ar;
        this.aZ = n3 - var_int_arr_arr_arr_a[n5][0][2] + n4;
        if (!(this.var_int_w != 1 || this.var_int_y <= 0 || this.var_boolean_g || this.j() || this.var_boolean_aa || this.var_a_bo_0_a != null || n5 == 23 || this.aE >= 0 || (ai_0.jW + this.var_int_y) % 30 != 0 && !this.var_boolean_v)) {
            q_02.a(this.var_int_D == 1 ? var_javax_microedition_lcdui_Image_c : var_javax_microedition_lcdui_Image_b, n2 + n9 * -2, n3 - 32 + (this.var_int_D == 1 ? 10 : 11) - n5, n8);
        }
        if (this.var_a_D_a != null) {
            this.var_a_D_a.p(q_02);
        }
        if (this.var_a_D_b != null) {
            this.var_a_D_b.p(q_02);
        }
        if (this.var_int_x == 1) {
            if (this.var_byte_g != 0 && this.var_byte_g != -1) {
                aq_0.b(q_02, this.var_int_ap, this.var_int_p - 10, this.var_int_q - this.var_int_P - 30 + (ai_0.jW % 20 > 10 ? ai_0.jW % 4 / 2 : 0), 2, 0);
                return;
            }
        } else if (this.var_byte_g != 0 && this.var_byte_g != -1) {
            aq_0.b(q_02, this.var_int_ap, this.var_int_p, this.var_int_q - this.var_int_P - 30 + (ai_0.jW % 20 > 10 ? ai_0.jW % 4 / 2 : 0), 0, 0);
        }
    }

    public final void h(q_0 q_02) {
        if (EgoIntroBossMux.isBossActor(this)) {
            return;
        }
        if (this.var_int_z == -30111) {
            return;
        }
        this.ax = 0;
        Z[] zArray = this.a_Z_arr_a();
        this.var_int_S = zArray[this.aI].hp;
        this.g(q_02);
        if (this.var_int_x == 1) {
            if (this.var_a_bv_c != null) {
                if (this.aM == 0) {
                    this.aM = zArray[this.aI].hr;
                }
                if (this.aP == 0) {
                    this.aP = zArray[this.aI].hs;
                }
                aq_0.b(q_02, this.var_a_bv_c.a[this.aJ].gk, this.var_int_p + this.aM + this.var_a_bv_c.a[this.aJ].gi, this.var_int_q + this.aP + this.var_a_bv_c.a[this.aJ].gj, 0, 3);
                ++this.aJ;
                if (this.aJ >= this.var_a_bv_c.a.length) {
                    this.var_a_bv_c = null;
                    this.aP = 0;
                    this.aM = 0;
                    this.aJ = 0;
                }
            }
            if (this.var_a_bv_d != null) {
                if (this.aN == 0) {
                    this.aN = zArray[this.aI].hu;
                }
                if (this.aQ == 0) {
                    this.aQ = zArray[this.aI].hv;
                }
                aq_0.b(q_02, this.var_a_bv_d.a[this.aK].gk, this.var_int_p + this.aN + this.var_a_bv_d.a[this.aK].gi, this.var_int_q + this.aQ + this.var_a_bv_d.a[this.aK].gj, 0, 3);
                ++this.aK;
                if (this.aK >= this.var_a_bv_d.a.length) {
                    this.var_a_bv_d = null;
                    this.aQ = 0;
                    this.aN = 0;
                    this.aK = 0;
                }
            }
            if (this.var_a_bv_e != null) {
                if (this.aO == 0) {
                    this.aO = zArray[this.aI].hx;
                }
                if (this.aR == 0) {
                    this.aR = zArray[this.aI].hy;
                }
                aq_0.b(q_02, this.var_a_bv_e.a[this.aL].gk, this.var_int_p + this.aO + this.var_a_bv_e.a[this.aL].gi, this.var_int_q + this.aR + this.var_a_bv_e.a[this.aL].gj, 0, 3);
                ++this.aL;
                if (this.aL >= this.var_a_bv_e.a.length) {
                    this.var_a_bv_e = null;
                    this.aR = 0;
                    this.aO = 0;
                    this.aL = 0;
                }
            }
        } else {
            if (this.var_a_bv_c != null) {
                if (this.aM == 0) {
                    this.aM = zArray[this.aI].hr;
                }
                if (this.aP == 0) {
                    this.aP = zArray[this.aI].hs;
                }
                aq_0.b(q_02, this.var_a_bv_c.a[this.aJ].gk, this.var_int_p - this.aM - this.var_a_bv_c.a[this.aJ].gi, this.var_int_q + this.aP + this.var_a_bv_c.a[this.aJ].gj, 2, 3);
                ++this.aJ;
                if (this.aJ >= this.var_a_bv_c.a.length) {
                    this.var_a_bv_c = null;
                    this.aJ = 0;
                    this.aM = 0;
                    this.aP = 0;
                }
            }
            if (this.var_a_bv_d != null) {
                if (this.aN == 0) {
                    this.aN = zArray[this.aI].hu;
                }
                if (this.aQ == 0) {
                    this.aQ = zArray[this.aI].hv;
                }
                aq_0.b(q_02, this.var_a_bv_d.a[this.aK].gk, this.var_int_p - this.aN - this.var_a_bv_d.a[this.aK].gi, this.var_int_q + this.aQ + this.var_a_bv_d.a[this.aK].gj, 2, 3);
                ++this.aK;
                if (this.aK >= this.var_a_bv_d.a.length) {
                    this.var_a_bv_d = null;
                    this.aK = 0;
                    this.aN = 0;
                    this.aQ = 0;
                }
            }
            if (this.var_a_bv_e != null) {
                if (this.aO == 0) {
                    this.aO = zArray[this.aI].hx;
                }
                if (this.aR == 0) {
                    this.aR = zArray[this.aI].hy;
                }
                aq_0.b(q_02, this.var_a_bv_e.a[this.aL].gk, this.var_int_p - this.aO - this.var_a_bv_e.a[this.aL].gi, this.var_int_q + this.aR + this.var_a_bv_e.a[this.aL].gj, 2, 3);
                ++this.aL;
                if (this.aL >= this.var_a_bv_e.a.length) {
                    this.var_a_bv_e = null;
                    this.aL = 0;
                    this.aO = 0;
                    this.aR = 0;
                }
            }
        }
        ++this.aI;
    }

    public final void b(int n2, int n3, int n4) {
        if (n4 != 1 && a.u_0.j(n2 - this.var_int_p) <= 100 && a.u_0.j(n3 - this.var_int_q) <= 300) {
            int n5 = 0;
            int n6 = 0;
            int n7 = n2 - this.var_int_p;
            int n8 = n3 - this.var_int_q;
            if (n7 == 0 && n8 == 0) {
                n6 = 1;
                this.var_int_v = 0;
            } else if (n8 == 0) {
                n6 = 2;
                if (n7 > 0) {
                    n5 = 1;
                }
                if (n7 < 0) {
                    n5 = -1;
                }
            } else if (n8 != 0) {
                if (n8 < 0) {
                    n6 = 3;
                }
                if (n8 > 0) {
                    n6 = 4;
                }
                if (n7 < 0) {
                    n5 = -1;
                }
                if (n7 > 0) {
                    n5 = 1;
                }
            }
            this.var_a_O_f.b(new bT(n2, n3, n6, n5));
            if (this.var_int_w != 6) {
                this.ba = this.var_int_w;
            }
            this.var_int_w = 6;
            this.var_int_v = 0;
        } else {
            this.a(this.var_int_p, this.var_int_q, 10);
            this.var_int_p = n2;
            this.var_int_q = n3;
            this.var_a_O_f.aL();
            this.var_int_w = 6;
            this.var_int_v = 0;
            this.var_a_bT_a = null;
            this.var_int_S = 25;
        }
    }

    private void U() {
        block63: {
            int n2;
            int n3;
            int n4;
            aV aV2;
            int n5;
            int n6;
            int n7;
            int n8;
            int n9;
            int[] nArray;
            int n10;
            block67: {
                block64: {
                    if (a.am.dL) {
                        return;
                    }
                    long l2 = a.af.a();
                    if (c_0.a_c_0_a().var_a_bo_0_a != null || c_0.a_c_0_a().var_a_bx_0_a != null || c_0.a_c_0_a().var_a_aO_a != null) {
                        this.var_long_s = l2 + 800L;
                        return;
                    }
                    if (l2 < this.var_long_s && (this.var_a_m_a != null && this.var_a_m_a.var_long_B > 0L && this.var_a_m_a.cy != 0 && this.var_a_m_a.cy != 1 || this.var_a_bv_0_a != null && this.var_a_bv_0_a.w != 15 || this.var_a_c_0_a != null && this.var_a_c_0_a.var_int_w != 15 && !this.var_a_c_0_a.var_boolean_u || this.var_a_bk_0_a != null)) {
                        return;
                    }
                    if (var_boolean_Y && this.var_a_c_0_a != null && (this.var_a_c_0_a.var_int_w == 15 || this.var_a_c_0_a.var_boolean_u)) {
                        this.var_a_c_0_a = null;
                    }
                    if (ai_0.jW % 2 == 0 || this.boolean_b(this.var_a_c_0_a)) break block63;
                    n10 = 0;
                    if (this.var_a_bH_a != null && (this.var_a_bH_a.tE == 0 || this.var_a_bH_a.tE == 1 || this.var_a_bH_a.tE == 3 || this.var_a_bH_a.tE == 5)) {
                        n10 = 40;
                    }
                    nArray = new int[]{-1, -1, -1, -1};
                    n9 = a.am.kZ - 10;
                    n8 = a.am.kZ + ai_0.jZ + 10;
                    n7 = a.am.la;
                    n6 = a.am.la + ai_0.ka - a.am.kX + 10;
                    if (var_boolean_Y) {
                        n5 = 0;
                        if (this.var_a_m_a != null && this.var_a_m_a.var_long_B > 0L && this.var_a_m_a.cy != 1 && this.var_a_m_a.cy != 0) {
                            n5 = n9 <= this.var_a_m_a.cp && this.var_a_m_a.cp <= n8 && n7 <= this.var_a_m_a.cq && this.var_a_m_a.cq <= n6 ? 1 : 0;
                        } else if (this.var_a_bv_0_a != null && this.var_a_bv_0_a.w != 15) {
                            n5 = n9 <= this.var_a_bv_0_a.p && this.var_a_bv_0_a.p <= n8 && n7 <= this.var_a_bv_0_a.q && this.var_a_bv_0_a.q <= n6 ? 1 : 0;
                        } else if (this.var_a_c_0_a != null && this.var_a_c_0_a.var_int_w != 15 && !this.var_a_c_0_a.var_boolean_u) {
                            n5 = n9 <= this.var_a_c_0_a.var_int_p && this.var_a_c_0_a.var_int_p <= n8 && n7 <= this.var_a_c_0_a.var_int_q && this.var_a_c_0_a.var_int_q <= n6 ? 1 : 0;
                        } else if (this.var_a_bk_0_a != null) {
                            int n11 = n5 = n9 <= this.var_a_bk_0_a.qP && this.var_a_bk_0_a.qP <= n8 && n7 <= this.var_a_bk_0_a.qQ && this.var_a_bk_0_a.qQ <= n6 ? 1 : 0;
                        }
                        if (n5 != 0) {
                            return;
                        }
                        var_boolean_Y = false;
                    }
                    n9 = c_0.a_c_0_a().var_int_p - 80;
                    n8 = c_0.a_c_0_a().var_int_p + 80;
                    n7 = c_0.a_c_0_a().var_int_q - 30;
                    n6 = c_0.a_c_0_a().var_int_q + 30;
                    if (this.var_a_bv_0_a != null && this.var_a_bv_0_a.var_a_o_0_a.cU == 6) {
                        n9 = c_0.a_c_0_a().var_int_p - 20;
                        n8 = c_0.a_c_0_a().var_int_p + 20;
                        n7 = c_0.a_c_0_a().var_int_q - 10;
                        n6 = c_0.a_c_0_a().var_int_q + 10;
                    }
                    if (this.var_a_bv_0_a == null) {
                        n5 = 0;
                        while (n5 < a.am.var_a_O_Y.size()) {
                            aV2 = (bv_0)a.am.var_a_O_Y.elementAt(n5);
                            if (aV2.w != 15) {
                                n4 = Math.abs(c_0.a_c_0_a().var_int_p - aV2.p);
                                n2 = n4 > (n3 = Math.abs(c_0.a_c_0_a().var_int_q - aV2.q)) ? n4 : n3;
                                n9 = c_0.a_c_0_a().var_int_p - 80;
                                n8 = c_0.a_c_0_a().var_int_p + 80;
                                n7 = c_0.a_c_0_a().var_int_q - 30;
                                n6 = c_0.a_c_0_a().var_int_q + 30;
                                if (aV2.var_a_o_0_a.cU == 6) {
                                    n9 = c_0.a_c_0_a().var_int_p - 20;
                                    n8 = c_0.a_c_0_a().var_int_p + 20;
                                    n7 = c_0.a_c_0_a().var_int_q - 10;
                                    n6 = c_0.a_c_0_a().var_int_q + 10;
                                }
                                if (n9 <= aV2.p && aV2.p <= n8 && n7 <= aV2.q && aV2.q <= n6 && (this.var_a_bv_0_a == null || n2 < nArray[1])) {
                                    this.var_a_bv_0_a = aV2;
                                    nArray[1] = n2;
                                }
                            }
                            ++n5;
                        }
                    } else {
                        if (n9 <= this.var_a_bv_0_a.p && this.var_a_bv_0_a.p <= n8 && n7 <= this.var_a_bv_0_a.q && this.var_a_bv_0_a.q <= n6) {
                            this.void_a(1);
                            return;
                        }
                        this.W();
                        n5 = 0;
                        while (n5 < a.am.var_a_O_Y.size()) {
                            aV2 = (bv_0)a.am.var_a_O_Y.elementAt(n5);
                            if (aV2.w != 15) {
                                n4 = Math.abs(c_0.a_c_0_a().var_int_p - aV2.p);
                                n2 = n4 > (n3 = Math.abs(c_0.a_c_0_a().var_int_q - aV2.q)) ? n4 : n3;
                                n9 = c_0.a_c_0_a().var_int_p - 80;
                                n8 = c_0.a_c_0_a().var_int_p + 80;
                                n7 = c_0.a_c_0_a().var_int_q - 30;
                                n6 = c_0.a_c_0_a().var_int_q + 30;
                                if (aV2.var_a_o_0_a.cU == 6) {
                                    n9 = c_0.a_c_0_a().var_int_p - 20;
                                    n8 = c_0.a_c_0_a().var_int_p + 20;
                                    n7 = c_0.a_c_0_a().var_int_q - 10;
                                    n6 = c_0.a_c_0_a().var_int_q + 10;
                                }
                                if (n9 <= aV2.p && aV2.p <= n8 && n7 <= aV2.q && aV2.q <= n6 && (this.var_a_bv_0_a == null || n2 < nArray[1])) {
                                    this.var_a_bv_0_a = aV2;
                                    nArray[1] = n2;
                                }
                            }
                            ++n5;
                        }
                    }
                    if (this.var_a_bk_0_a != null) break block64;
                    n5 = 0;
                    while (n5 < a.am.V.size()) {
                        block65: {
                            block66: {
                                aV2 = (bk_0)a.am.V.elementAt(n5);
                                n4 = Math.abs(c_0.a_c_0_a().var_int_p - ((bk_0)aV2).qP);
                                int n12 = n2 = n4 > (n3 = Math.abs(c_0.a_c_0_a().var_int_q - ((bk_0)aV2).qQ)) ? n4 : n3;
                                if (n4 > 48 || n3 > 48 || this.var_a_bk_0_a != null && n2 >= nArray[3]) break block65;
                                if (a.am.a_am_a().lK == 0) break block66;
                                a.am.a_am_a();
                                if (a.am.G() && ((bk_0)aV2).b.aK != 9) break block65;
                            }
                            this.var_a_bk_0_a = aV2;
                            nArray[3] = n2;
                        }
                        ++n5;
                    }
                    break block67;
                }
                if (n9 <= this.var_a_bk_0_a.qP && this.var_a_bk_0_a.qP <= n8 && n7 <= this.var_a_bk_0_a.qQ && this.var_a_bk_0_a.qQ <= n6) {
                    this.void_a(3);
                    return;
                }
                this.var_a_bk_0_a = null;
                n5 = 0;
                while (n5 < a.am.V.size()) {
                    block68: {
                        block69: {
                            aV2 = (bk_0)a.am.V.elementAt(n5);
                            n4 = Math.abs(c_0.a_c_0_a().var_int_p - ((bk_0)aV2).qP);
                            int n13 = n2 = n4 > (n3 = Math.abs(c_0.a_c_0_a().var_int_q - ((bk_0)aV2).qQ)) ? n4 : n3;
                            if (n9 > ((bk_0)aV2).qP || ((bk_0)aV2).qP > n8 || n7 > ((bk_0)aV2).qQ || ((bk_0)aV2).qQ > n6 || this.var_a_bk_0_a != null && n2 >= nArray[3]) break block68;
                            if (a.am.a_am_a().lK == 0) break block69;
                            a.am.a_am_a();
                            if (a.am.G() && ((bk_0)aV2).b.aK != 9) break block68;
                        }
                        this.var_a_bk_0_a = aV2;
                        nArray[3] = n2;
                    }
                    ++n5;
                }
            }
            n9 = c_0.a_c_0_a().var_int_p - c_0.a_c_0_a().int_e() - 10;
            n8 = c_0.a_c_0_a().var_int_p + c_0.a_c_0_a().int_e() + 10;
            n7 = c_0.a_c_0_a().var_int_q - c_0.a_c_0_a().int_f() - n10 - 20;
            n6 = c_0.a_c_0_a().var_int_q + c_0.a_c_0_a().int_f() + 20;
            if (n6 > c_0.a_c_0_a().var_int_q + 30) {
                n6 = c_0.a_c_0_a().var_int_q + 30;
            }
            if (this.var_a_m_a == null) {
                n5 = 0;
                while (n5 < a.am.var_a_O_X.size()) {
                    aV2 = (m)a.am.var_a_O_X.elementAt(n5);
                    if (((m)aV2).var_long_B > 0L && ((m)aV2).cy != 0 && ((m)aV2).cy != 1) {
                        n4 = Math.abs(c_0.a_c_0_a().var_int_p - ((m)aV2).cp);
                        int n14 = n2 = n4 > (n3 = Math.abs(c_0.a_c_0_a().var_int_q - ((m)aV2).cq)) ? n4 : n3;
                        if (n9 <= ((m)aV2).cp && ((m)aV2).cp <= n8 && n7 <= ((m)aV2).cq && ((m)aV2).cq <= n6 && (this.var_a_m_a == null || n2 < nArray[0])) {
                            this.var_a_m_a = aV2;
                            nArray[0] = n2;
                        }
                    }
                    ++n5;
                }
            } else {
                if (this.var_a_m_a.cy != 1 && this.var_a_m_a.cy != 0 && n9 <= this.var_a_m_a.cp && this.var_a_m_a.cp <= n8 && n7 <= this.var_a_m_a.cq && this.var_a_m_a.cq <= n6) {
                    this.void_a(0);
                    return;
                }
                this.var_a_m_a = null;
                n5 = 0;
                while (n5 < a.am.var_a_O_X.size()) {
                    aV2 = (m)a.am.var_a_O_X.elementAt(n5);
                    if (((m)aV2).var_long_B > 0L && ((m)aV2).cy != 0 && ((m)aV2).cy != 1) {
                        n4 = Math.abs(c_0.a_c_0_a().var_int_p - ((m)aV2).cp);
                        int n15 = n2 = n4 > (n3 = Math.abs(c_0.a_c_0_a().var_int_q - ((m)aV2).cq)) ? n4 : n3;
                        if (n9 <= ((m)aV2).cp && ((m)aV2).cp <= n8 && n7 <= ((m)aV2).cq && ((m)aV2).cq <= n6 && (this.var_a_m_a == null || n2 < nArray[0])) {
                            this.var_a_m_a = aV2;
                            nArray[0] = n2;
                        }
                    }
                    ++n5;
                }
            }
            if (this.var_a_c_0_a == null) {
                n5 = 0;
                while (n5 < a.am.U.size()) {
                    aV2 = (c_0)a.am.U.elementAt(n5);
                    if (aV2.var_int_w != 15 && !aV2.var_boolean_u && this.var_short_h == 0 && this.var_short_i == 0) {
                        n4 = Math.abs(c_0.a_c_0_a().var_int_p - aV2.var_int_p);
                        int n16 = n2 = n4 > (n3 = Math.abs(c_0.a_c_0_a().var_int_q - aV2.var_int_q)) ? n4 : n3;
                        if (n9 <= aV2.var_int_p && aV2.var_int_p <= n8 && n7 <= aV2.var_int_q && aV2.var_int_q <= n6 && (this.var_a_c_0_a == null || n2 < nArray[2])) {
                            this.var_a_c_0_a = aV2;
                            nArray[2] = n2;
                        }
                    }
                    ++n5;
                }
            } else {
                if (n9 <= this.var_a_c_0_a.var_int_p && this.var_a_c_0_a.var_int_p <= n8 && n7 <= this.var_a_c_0_a.var_int_q && this.var_a_c_0_a.var_int_q <= n6 && this.var_a_c_0_a.var_int_w != 15 && !this.var_a_c_0_a.var_boolean_u) {
                    this.void_a(2);
                    return;
                }
                this.var_a_c_0_a = null;
                n5 = 0;
                while (n5 < a.am.U.size()) {
                    aV2 = (c_0)a.am.U.elementAt(n5);
                    if (aV2.var_int_w != 15 && !aV2.var_boolean_u && this.var_short_h == 0 && this.var_short_i == 0) {
                        n4 = Math.abs(c_0.a_c_0_a().var_int_p - aV2.var_int_p);
                        int n17 = n2 = n4 > (n3 = Math.abs(c_0.a_c_0_a().var_int_q - aV2.var_int_q)) ? n4 : n3;
                        if (n9 <= aV2.var_int_p && aV2.var_int_p <= n8 && n7 <= aV2.var_int_q && aV2.var_int_q <= n6 && (this.var_a_c_0_a == null || n2 < nArray[2])) {
                            this.var_a_c_0_a = aV2;
                            nArray[2] = n2;
                        }
                    }
                    ++n5;
                }
            }
            n5 = -1;
            int n18 = 0;
            while (n18 < nArray.length) {
                if (n5 == -1) {
                    if (nArray[n18] != -1) {
                        n5 = n18;
                    }
                } else if (nArray[n18] < nArray[n5] && nArray[n18] != -1) {
                    n5 = n18;
                }
                ++n18;
            }
            this.void_a(n5);
            if (this.var_boolean_q && this.boolean_l()) {
                if (this.var_a_m_a != null && !this.var_a_m_a.aJ) {
                    this.var_a_m_a = null;
                }
                this.var_a_bv_0_a = null;
                this.var_a_bk_0_a = null;
            }
        }
    }

    private void void_a(int n2) {
        if (n2 == 0) {
            this.W();
            this.var_a_c_0_a = null;
            this.var_a_bk_0_a = null;
        } else if (n2 == 1) {
            this.var_a_m_a = null;
            this.var_a_c_0_a = null;
            this.var_a_bk_0_a = null;
        } else if (n2 == 2) {
            this.var_a_m_a = null;
            this.W();
            this.var_a_bk_0_a = null;
        } else if (n2 == 3) {
            this.var_a_m_a = null;
            this.W();
            this.var_a_c_0_a = null;
        }
    }

    public static boolean a(c_0 c_02) {
        int n2 = a.am.kZ;
        int n3 = a.am.kZ + ai_0.jZ;
        int n4 = a.am.la + 10;
        int n5 = a.am.la + a.am.kP;
        return c_02.var_int_w != 15 && !c_02.var_boolean_u && n2 <= c_02.var_int_p && c_02.var_int_p <= n3 && n4 <= c_02.var_int_q && c_02.var_int_q <= n5;
    }

    public final boolean boolean_l() {
        return this.var_byte_e == 4 || this.var_byte_e == 3;
    }

    public final void void_b(c_0 c_02) {
        this.var_int_x = this.var_int_p < c_02.var_int_p ? 1 : -1;
        this.var_a_c_0_d = c_02;
        this.var_boolean_ac = true;
    }

    public final void b(m m2) {
        this.var_int_x = this.var_int_p < m2.cp ? 1 : -1;
        this.var_a_m_c = m2;
        this.var_boolean_ac = true;
    }

    public final void V() {
        if (c_0.a_c_0_a().var_a_bo_0_a == null && c_0.a_c_0_a().var_a_bx_0_a == null && c_0.a_c_0_a().var_a_aO_a == null && c_0.a_c_0_a().a_Z_arr_a() == null || this.var_a_O_d.size() != 0) {
            aV aV2;
            this.var_a_O_d.aL();
            int n2 = 0;
            int n3 = a.am.kZ + 10;
            int n4 = a.am.kZ + ai_0.jZ - 10;
            int n5 = a.am.la + 10;
            int n6 = a.am.la + a.am.kP;
            int n7 = 0;
            while (n7 < a.am.U.size()) {
                aV2 = (c_0)a.am.U.elementAt(n7);
                if (((c_0)aV2).var_int_w != 15 && !((c_0)aV2).var_boolean_u && n3 <= ((c_0)aV2).var_int_p && ((c_0)aV2).var_int_p <= n4 && n5 <= ((c_0)aV2).var_int_q && ((c_0)aV2).var_int_q <= n6 && ((c_0)aV2).var_int_y != -114 && (a.ba.pU != 129 || a.ba.pU == 129 && c_0.a_c_0_a().var_int_q > 264)) {
                    this.var_a_O_d.b(aV2);
                    if (this.var_a_c_0_a != null && aV2.equals(this.var_a_c_0_a)) {
                        n2 = this.var_a_O_d.size();
                    }
                }
                ++n7;
            }
            if (this.var_boolean_q && this.boolean_l()) {
                a.u_0.c("co the tan cong nguoi");
                n7 = 0;
                while (n7 < a.am.var_a_O_X.size()) {
                    aV2 = (m)a.am.var_a_O_X.elementAt(n7);
                    a.am.a_am_a();
                    if (!a.am.a((m)aV2)) {
                        a.u_0.c("khong the tan cong quai");
                        this.var_a_m_a = null;
                    } else {
                        a.u_0.c("co the tan ong quai");
                        this.var_a_O_d.b(aV2);
                        if (this.var_a_m_a != null) {
                            n2 = this.var_a_O_d.size();
                        }
                    }
                    ++n7;
                }
                this.var_a_bv_0_a = null;
                this.var_a_bk_0_a = null;
                if (this.var_a_O_d.size() > 0) {
                    if (n2 >= this.var_a_O_d.size()) {
                        n2 = 0;
                    }
                    this.a(this.var_a_O_d.elementAt(n2));
                } else {
                    this.var_a_m_a = null;
                    this.W();
                    this.var_a_c_0_a = null;
                    this.var_a_bk_0_a = null;
                    var_boolean_Y = false;
                }
            } else {
                n7 = 0;
                while (n7 < a.am.V.size()) {
                    aV2 = (bk_0)a.am.V.elementAt(n7);
                    if (n3 <= ((bk_0)aV2).qP && ((bk_0)aV2).qP <= n4 && n5 <= ((bk_0)aV2).qQ && ((bk_0)aV2).qQ <= n6) {
                        this.var_a_O_d.b(aV2);
                        if (this.var_a_bk_0_a != null && aV2.equals(this.var_a_bk_0_a)) {
                            n2 = this.var_a_O_d.size();
                        }
                    }
                    ++n7;
                }
                n7 = 0;
                while (n7 < a.am.var_a_O_X.size()) {
                    aV2 = (m)a.am.var_a_O_X.elementAt(n7);
                    if (((m)aV2).cy != 1 && ((m)aV2).cy != 0 && n3 <= ((m)aV2).cp && ((m)aV2).cp <= n4 && n5 <= ((m)aV2).cq && ((m)aV2).cq <= n6) {
                        this.var_a_O_d.b(aV2);
                        if (this.var_a_m_a != null && aV2.equals(this.var_a_m_a)) {
                            n2 = this.var_a_O_d.size();
                        }
                    }
                    ++n7;
                }
                n7 = 0;
                while (n7 < a.am.var_a_O_Y.size()) {
                    aV2 = (bv_0)a.am.var_a_O_Y.elementAt(n7);
                    if (((bv_0)aV2).w != 15 && n3 <= ((bv_0)aV2).p && ((bv_0)aV2).p <= n4 && n5 <= ((bv_0)aV2).q && ((bv_0)aV2).q <= n6) {
                        this.var_a_O_d.b(aV2);
                        if (this.var_a_bv_0_a != null && aV2.equals(this.var_a_bv_0_a)) {
                            n2 = this.var_a_O_d.size();
                        }
                    }
                    ++n7;
                }
                if (this.var_a_O_d.size() > 0) {
                    if (n2 >= this.var_a_O_d.size()) {
                        n2 = 0;
                    }
                    this.a(this.var_a_O_d.elementAt(n2));
                } else {
                    this.var_a_m_a = null;
                    this.W();
                    this.var_a_c_0_a = null;
                    this.var_a_bk_0_a = null;
                    var_boolean_Y = false;
                }
            }
        }
    }

    private void W() {
        if (this.var_boolean_q && this.var_a_bv_0_a != null) {
            if (!ai_0.var_a_aD_a.ew) {
                var_a_d_0_a = null;
            }
            this.var_a_bv_0_a = null;
        }
    }

    private void X() {
        if (!ai_0.cg) {
            if (a.ba.c(this.var_int_p, this.var_int_q + 1, 1024)) {
                a.ba.d(this.var_int_p, this.var_int_q + 1, 512);
                a.ba.d(this.var_int_p, this.var_int_q - 2, 512);
            }
            if (a.ba.c(this.var_int_p - a.ba.aA, this.var_int_q + 1, 512)) {
                a.ba.e(this.var_int_p - a.ba.aA, this.var_int_q + 1, 512);
                a.ba.e(this.var_int_p - a.ba.aA, this.var_int_q - 2, 512);
            }
            if (a.ba.c(this.var_int_p + a.ba.aA, this.var_int_q + 1, 512)) {
                a.ba.e(this.var_int_p + a.ba.aA, this.var_int_q + 1, 512);
                a.ba.e(this.var_int_p + a.ba.aA, this.var_int_q - 2, 512);
            }
        }
    }

    public final void a(long l2, long l3, boolean bl2, boolean bl3) {
        if (EgoAbsorbCombat.absorbOrDodge(this, l2, l3)) {
            return;
        }
        if (GokuUiGroundReaction.nativeIncoming(this, l2, l3)) {
            return;
        }
        if (BrolyZReaction215.nativeIncomingOrEgo(this, l2, l3)) {
            return;
        }
        if (DeathArena.blockPrepDamage(this)) {
            return;
        }
        if (BlackRoseBoss.blockIncomingDamage(this)) {
            return;
        }
        l2 = KarinStoryQuest.reduceIncoming(this, l2);
        l3 = KarinStoryQuest.reduceIncoming(this, l3);
        l2 = SatelliteSystem.reduceIncoming(this, l2);
        l3 = SatelliteSystem.reduceIncoming(this, l3);
        l2 = BrolyZCard505.reduceIncoming(this, l2);
        this.var_boolean_m = bl2;
        this.var_boolean_l = bl3;
        this.var_long_c -= l2;
        this.var_long_b -= l3;
        a.am.a_am_a().dQ = true;
        a.am.a_am_a().var_long_ak = 0L;
        a.am.a_am_a().dP = true;
        a.am.a_am_a().var_long_ai = 0L;
        if (this.var_long_c < 0L) {
            this.var_long_c = 0L;
        }
        if (this.var_long_b < 0L) {
            this.var_long_b = 0L;
        }
        if (bl3 || !bl3 && this.var_byte_e != 4) {
            int n2;
            int n3;
            int n4;
            int n5;
            int n6;
            String string;
            if (l2 <= 0L) {
                if (this.var_boolean_q) {
                    string = a.aA.dy;
                    n6 = this.var_int_p;
                    n5 = this.var_int_q - this.var_int_P;
                    n4 = 0;
                    n3 = -2;
                    n2 = 7;
                } else {
                    string = a.aA.dy;
                    n6 = this.var_int_p;
                    n5 = this.var_int_q - this.var_int_P;
                    n4 = 0;
                    n3 = -2;
                    n2 = 4;
                }
            } else {
                string = "-" + l2;
                n6 = this.var_int_p;
                n5 = this.var_int_q - this.var_int_P;
                n4 = 0;
                n3 = -2;
                n2 = !bl2 ? 0 : 3;
            }
            a.am.a(string, n6, n5, n4, n3, n2);
        }
        if (l2 > 0L) {
            this.var_byte_h = (byte)6;
        }
        ax_0.a(80, this, 1);
        if (this.var_boolean_n) {
            this.var_boolean_n = false;
            var_boolean_G = false;
            this.a((short)this.var_int_g, (short)this.var_int_h);
        }
    }

    public final void Y() {
        a.am.a_am_a().dQ = true;
        a.am.a_am_a().var_long_ak = 0L;
        a.am.a_am_a().dP = true;
        a.am.a_am_a().var_long_ai = 0L;
        this.var_byte_h = (byte)6;
        ax_0.a(8, this, 1);
        this.var_boolean_K = true;
        this.au = 0;
    }

    public final void a(short s, short s2) {
        this.var_byte_n = 0;
        this.var_boolean_aa = false;
        if (!this.var_boolean_q || !this.var_boolean_n) {
            if (this.var_boolean_q) {
                this.var_boolean_I = true;
                int n2 = 0;
                while (n2 < a.am.U.size()) {
                    ((c_0)a.am.U.elementAt((int)n2)).var_int_aa = -9999;
                    ++n2;
                }
                if (ai_0.var_a_aa_0_a != null && ai_0.var_a_aa_0_a.var_a_d_0_e != null) {
                    ai_0.var_a_aa_0_a.var_a_d_0_e = null;
                }
                if (ai_0.var_a_aa_0_b != null && ai_0.var_a_aa_0_b.var_a_d_0_e != null) {
                    ai_0.var_a_aa_0_b.var_a_d_0_e = null;
                }
            }
            this.var_int_w = 5;
            this.var_int_u = s;
            this.var_int_v = s2;
            this.var_int_t = 0;
            this.var_long_c = 0L;
            this.var_int_Z = -9999;
            this.var_int_aa = -9999;
            if (this.var_boolean_q && this.var_a_aK_a != null && this.var_a_aK_a.a.K != 14) {
                this.R();
            }
            this.var_byte_e = 0;
        }
    }

    public final void b(short s, short s2) {
        this.var_short_h = s;
        this.var_short_i = s2;
    }

    public final void Z() {
        this.var_long_c = this.var_long_d;
        this.var_long_b = this.var_long_e;
        this.var_int_w = 1;
        this.var_int_v = 0;
        this.var_int_u = 0;
        this.var_int_t = 0;
        ax_0.a(109, this, 2);
        a.am.a_am_a().N = null;
        a.am.cQ = true;
        BlackRoseBoss.onCostumeRevive(this);
    }

    public final boolean boolean_m() {
        if (this.var_a_ab_arr_a == null) {
            return false;
        }
        int n2 = 0;
        while (n2 < this.var_a_ab_arr_a.length) {
            if (this.var_a_ab_arr_a[n2] != null && this.var_a_ab_arr_a[n2].a.aK == 6) {
                a.aY.a().a((byte)0, (byte)1, (byte)-1, this.var_a_ab_arr_a[n2].a.aj);
                return true;
            }
            ++n2;
        }
        return false;
    }

    private static boolean boolean_n() {
        return a.ba.pU == 1 || a.ba.pU == 27 || a.ba.pU == 72 || a.ba.pU == 10 || a.ba.pU == 17 || a.ba.pU == 22 || a.ba.pU == 32 || a.ba.pU == 38 || a.ba.pU == 43 || a.ba.pU == 48;
    }

    public final boolean dh$canAttack0(c_0 c_02) {
        return c_02 != null && c_0.a_c_0_a().var_a_aK_a != null && c_0.a_c_0_a().var_a_aK_a.a.gF != 2 && (c_0.a_c_0_a().var_a_aK_a.a.gF != 4 || c_02.var_int_w == 14 || c_02.var_int_w == 5) ? (c_02.var_byte_e == 3 && c_0.a_c_0_a().var_byte_e == 3 || c_0.a_c_0_a().var_byte_e == 5 || c_02.var_byte_e == 5 || c_0.a_c_0_a().var_byte_e == 1 && c_02.var_byte_e == 1 || c_0.a_c_0_a().var_byte_e == 4 && c_02.var_byte_e == 4 || c_0.a_c_0_a().var_int_Z >= 0 && c_0.a_c_0_a().var_int_Z == c_02.var_int_y || c_0.a_c_0_a().var_int_aa >= 0 && c_0.a_c_0_a().var_int_aa == c_02.var_int_y && !c_0.boolean_n() || c_02.var_int_aa >= 0 && c_02.var_int_aa == c_0.a_c_0_a().var_int_y && !c_0.boolean_n() || c_0.a_c_0_a().var_byte_g == 8 && c_02.var_byte_g != 0 || c_0.a_c_0_a().var_byte_g != 0 && c_02.var_byte_g == 8 || c_0.a_c_0_a().var_byte_g != c_02.var_byte_g && c_0.a_c_0_a().var_byte_g != 0 && c_02.var_byte_g != 0) && c_02.var_int_w != 14 && c_02.var_int_w != 5 : false;
    }

    public static void aa() {
        c_0.a_c_0_a().var_a_q_a = null;
        int n2 = 0;
        while (n2 < c_0.a_c_0_a().var_a_ab_arr_a.length) {
            if (c_0.a_c_0_a().var_a_ab_arr_a[n2] != null && c_0.a_c_0_a().var_a_ab_arr_a[n2].a.aK == 8) {
                c_0.a_c_0_a().var_a_ab_arr_a[n2] = null;
            }
            ++n2;
        }
        bv_0.ff();
    }

    public final int int_a() {
        return this.var_int_p;
    }

    public final int int_b() {
        return this.var_int_q;
    }

    public final int int_c() {
        return 32;
    }

    public final int int_d() {
        return 24;
    }

    public final void a(Object object) {
        if (object instanceof m) {
            this.var_a_m_a = (m)object;
            this.W();
            this.var_a_c_0_a = null;
            this.var_a_bk_0_a = null;
        } else if (object instanceof bv_0) {
            c_0.a_c_0_a().var_a_m_a = null;
            c_0.a_c_0_a().W();
            c_0.a_c_0_a().var_a_bv_0_a = (bv_0)object;
            c_0.a_c_0_a().var_a_c_0_a = null;
            c_0.a_c_0_a().var_a_bk_0_a = null;
        } else if (object instanceof c_0) {
            c_0.a_c_0_a().var_a_m_a = null;
            c_0.a_c_0_a().W();
            c_0.a_c_0_a().var_a_c_0_a = (c_0)object;
            c_0.a_c_0_a().var_a_bk_0_a = null;
        } else if (object instanceof bk_0) {
            c_0.a_c_0_a().var_a_m_a = null;
            c_0.a_c_0_a().W();
            c_0.a_c_0_a().var_a_c_0_a = null;
            c_0.a_c_0_a().var_a_bk_0_a = (bk_0)object;
        }
        var_boolean_Y = true;
    }

    public final void void_i() {
    }

    public final boolean boolean_e() {
        return false;
    }

    public final boolean boolean_o() {
        return this.var_a_m_a != null || this.var_a_c_0_a != null && this.boolean_b(this.var_a_c_0_a);
    }

    private void void_b(int n2) {
        if (!ai_0.cg) {
            if (n2 == 1) {
                l_0.b(new D(19, this.var_int_p - 5, this.var_int_q + 20, 2, 1, -1));
                return;
            }
            if (n2 == 2) {
                if (this.var_boolean_q && this.var_byte_n == 1) {
                    return;
                }
                if (this.var_boolean_j && ai_0.jW % 5 == 0) {
                    l_0.b(new D(22, this.var_int_p - 5, this.var_int_q + 35, 2, 1, -1));
                    return;
                }
            } else if (n2 == 3 && this.var_int_h - this.var_int_q <= 5) {
                l_0.b(new D(19, this.var_int_p - 5, this.var_int_h + 20, 2, 1, -1));
            }
        }
    }

    public static boolean boolean_a(byte by2) {
        boolean bl2 = true;
        int n2 = 0;
        while (n2 < a.am.var_a_O_Z.size()) {
            S s = (S)a.am.var_a_O_Z.elementAt(n2);
            if (s != null) {
                if (s.J == by2) {
                    return true;
                }
                bl2 = false;
            }
            ++n2;
        }
        return bl2;
    }

    public final void ab() {
        if (this.var_boolean_ac) {
            this.var_boolean_ac = false;
            this.var_a_c_0_d = null;
            this.var_a_m_c = null;
        } else {
            this.bi = 0;
            this.var_a_c_0_d = null;
            this.var_a_m_c = null;
        }
    }

    public final void ac() {
        this.var_boolean_ad = false;
        this.var_a_D_a = null;
    }

    public final void void_k() {
        this.var_boolean_ai = false;
    }

    public final void ad() {
        if (this.bi != 0) {
            this.bi = 0;
        }
        if (this.var_boolean_ac) {
            this.var_boolean_ac = false;
        }
        if (this.var_boolean_ad) {
            this.var_boolean_ad = false;
        }
        this.var_a_D_a = null;
        this.var_a_c_0_d = null;
        this.var_a_m_c = null;
        this.var_boolean_ai = false;
        this.var_boolean_ak = false;
    }

    public final void a(short s, short s2, byte by2) {
        this.var_boolean_af = true;
        this.var_short_l = s;
        this.var_short_m = s2;
        this.var_byte_o = by2;
        this.bj = 0;
        if (this.var_boolean_q) {
            if (ai_0.var_a_aa_0_a != null) {
                ai_0.var_a_aa_0_a.bJ();
            }
            if (ai_0.var_a_aa_0_b != null) {
                ai_0.var_a_aa_0_b.bJ();
            }
        }
    }

    public final void ae() {
        this.var_boolean_ah = false;
    }

    public final void af() {
        this.var_boolean_ag = false;
        var_boolean_G = false;
        this.bk = 0;
    }

    public final void void_a(byte by2) {
        this.bk = 0;
        if (by2 == 4 || by2 == 5) {
            if (this.var_boolean_q) {
                a.aY.a().n(by2);
            }
            l_0.b(new D(34, this.var_int_p, this.var_int_q + 12, 2, 1, -1));
        }
        if (by2 == 6) {
            l_0.b(new D(38, this.var_int_p, this.var_int_q + 12, 2, 1, -1));
        }
        if (this.var_boolean_q) {
            ai_0.var_a_aa_0_a.bI();
            var_boolean_G = true;
        }
        this.var_boolean_ag = true;
        this.var_boolean_j = by2 != 1;
    }

    public final void void_l() {
        this.var_boolean_ak = false;
    }

    public final void ag() {
        this.bm = this.aB;
        this.bn = this.aD;
        this.bo = this.aC;
        this.bp = this.aE;
    }

    public final void a(int n2, int n3, int n4, int n5) {
        if (n2 != -1) {
            this.aB = n2;
        }
        if (n3 != -1) {
            this.aD = n3;
        }
        if (n4 != -1) {
            this.aC = n4;
        }
        if (n5 != -1) {
            this.aE = n5;
        }
    }

    public final void ah() {
        if (this.bm != -1) {
            this.aB = this.bm;
            this.bm = -1;
        }
        if (this.bn != -1) {
            this.aD = this.bn;
            this.bn = -1;
        }
        if (this.bo != -1) {
            this.aC = this.bo;
            this.bo = -1;
        }
        if (this.bp != -1) {
            this.aE = this.bp;
            this.bp = -1;
        }
    }

    private D a_D_a(int n2) {
        int n3 = 0;
        while (n3 < this.var_a_O_g.size()) {
            D d2 = (D)this.var_a_O_g.elementAt(n3);
            if (d2.eA == n2) {
                return d2;
            }
            ++n3;
        }
        return null;
    }

    public final void a(D d2) {
        this.b(0, d2.eA);
        this.var_a_O_g.b(d2);
    }

    public final void b(int n2, int n3) {
        if (n2 == -1) {
            this.var_a_O_g.aL();
        } else if (this.a_D_a(n3) != null) {
            this.var_a_O_g.a(this.a_D_a(n3));
        }
    }

    private void i(q_0 q_02) {
        if (this.var_int_z == -30111) {
            return;
        }
        int n2 = 0;
        while (n2 < this.var_a_O_g.size()) {
            D d2 = (D)this.var_a_O_g.elementAt(n2);
            if (d2.eL == 0) {
                boolean bl2 = true;
                if (d2.eM == 0) {
                    bl2 = this.var_int_w == 1 || this.var_int_w == 6;
                }
                if (bl2) {
                    d2.p(q_02);
                }
            }
            ++n2;
        }
    }

    private void j(q_0 q_02) {
        if (this.var_int_z == -30111) {
            return;
        }
        int n2 = 0;
        while (n2 < this.var_a_O_g.size()) {
            D d2 = (D)this.var_a_O_g.elementAt(n2);
            if (d2.eL == 1) {
                boolean bl2 = true;
                if (d2.eM == 0) {
                    bl2 = this.var_int_w == 1 || this.var_int_w == 6;
                }
                if (bl2) {
                    d2.p(q_02);
                }
            }
            ++n2;
        }
    }

    private void ai() {
        int n2 = 0;
        while (n2 < this.var_a_O_g.size()) {
            ((D)this.var_a_O_g.elementAt(n2)).aB();
            ++n2;
        }
    }

    public final int int_h() {
        return this.var_int_U + this.var_int_V;
    }

    private void a(q_0 q_02, int n2, int n3, int n4, int n5) {
        if (this.aB == 934 && (this.var_int_w == 1 || this.var_int_w == 6)) {
            if (var_a_bM_a == null || c_0.var_a_bM_a.cj == null) {
                Image image = a.af.b("/redeye.png");
                var_a_bM_a = new bM(image, 14, 10);
                return;
            }
            if (this.var_int_arr_h[this.bq] != -1) {
                int n6 = 8;
                if (n4 == 2) {
                    n6 = -8;
                }
                var_a_bM_a.a(this.var_int_arr_h[this.bq], n2 + n6, n3 + 15, n4, n5, q_02);
            }
        }
    }

    private static boolean boolean_b(int n2) {
        int n3 = 0;
        while (n3 < var_int_arr_arr_a.length) {
            if (var_int_arr_arr_a[n3][0] == n2) {
                return true;
            }
            ++n3;
        }
        return false;
    }

    private void aj() {
        if (c_0.boolean_b(this.aB)) {
            ++this.br;
            if (this.br <= 10000) {
                return;
            }
        }
        this.br = 0;
    }

    private int int_b(int n2) {
        int n3 = 0;
        while (n3 < var_int_arr_arr_a.length) {
            if (var_int_arr_arr_a[n3][0] == n2) {
                return var_int_arr_arr_a[n3][this.br / 4 % var_int_arr_arr_a[n3].length];
            }
            ++n3;
        }
        return n2;
    }

    private void b(q_0 q_02, int n2, int n3) {
        try {
            if (this.var_short_p != -1) {
                if (c_0.c(n2)) {
                    if (this.var_a_bM_f != null) {
                        this.var_a_bM_f.a(ai_0.jW / 4 % this.var_a_bM_f.tN, this.var_int_p + var_int_arr_arr_b[n2][0] * (this.var_int_x == 1 ? 1 : -1), n3 + var_int_arr_arr_b[n2][1], this.var_int_x == 1 ? 0 : 2, 33, q_02);
                    } else {
                        this.var_a_bM_f = a.af.a_bM_a(String.valueOf(this.var_java_lang_String_n) + this.var_java_lang_String_p + this.var_short_p);
                    }
                } else if (this.var_a_bM_d != null) {
                    this.var_a_bM_d.a(ai_0.jW / 4 % this.var_a_bM_d.tN, this.var_int_p + var_int_arr_arr_b[n2][0] * (this.var_int_x == 1 ? 1 : -1), n3 + var_int_arr_arr_b[n2][1], this.var_int_x == 1 ? 0 : 2, 33, q_02);
                } else {
                    this.var_a_bM_d = a.af.a_bM_a(String.valueOf(this.var_java_lang_String_n) + this.var_short_p);
                }
            }
        }
        catch (Exception exception) {}
    }

    private static boolean c(int n2) {
        return n2 == 2 || n2 == 3 || n2 == 4 || n2 == 5 || n2 == 6 || n2 == 9 || n2 == 10 || n2 == 13 || n2 == 14 || n2 == 15 || n2 == 16 || n2 == 26 || n2 == 27 || n2 == 28 || n2 == 29;
    }

    public final void c(short s) {
        short s2 = -1;
        short s3 = -1;
        if (this.var_a_m_a != null) {
            s2 = (short)this.var_a_m_a.cp;
            s3 = (short)this.var_a_m_a.cq;
        }
        if (this.var_a_c_0_a != null && !this.var_a_c_0_a.var_boolean_W && !this.var_a_c_0_a.var_boolean_X) {
            s2 = (short)this.var_a_c_0_a.var_int_p;
            s3 = (short)this.var_a_c_0_a.var_int_q;
        }
        a.aY.a().a((byte)s, (byte)this.var_int_x, s2, s3);
    }

    public final void a(short s, boolean bl2, byte by2, byte by3, byte by4, short s2, byte by5) {
        this.var_boolean_ao = true;
        this.var_long_v = ai_0.var_long_P + 10000L;
        this.var_short_q = s;
        this.var_boolean_ap = bl2;
        this.var_byte_p = by2;
        this.var_int_x = by4;
        this.bs = 0;
        this.bt = 0;
        long l2 = a.af.a();
        if (this.var_boolean_q) {
            this.var_a_aK_a.az = l2;
            this.var_long_b = this.var_a_aK_a.a.gE == 2 ? 1L : (this.var_a_aK_a.a.gE != 1 ? (this.var_long_b -= (long)this.var_a_aK_a.ok) : (this.var_long_b -= (long)this.var_a_aK_a.ok * this.var_long_e / 100L));
            if (r_0.a().var_a_a_H_b == null || !a.a.x.boolean_h(r_0.a().var_a_a_H_b, 218)) {
                --c_0.a_c_0_a().var_int_ab;
                if (c_0.a_c_0_a().var_int_ab < 0) {
                    c_0.a_c_0_a().var_int_ab = 0;
                }
                if (r_0.a().var_a_a_H_b != null) {
                    r_0.a().var_a_a_H_b.yg = c_0.a_c_0_a().var_int_ab;
                }
            }
            a.am.a_am_a().dP = true;
            a.am.a_am_a().var_long_ai = 0L;
            if (this.var_long_b < 0L) {
                this.var_long_b = 0L;
            }
        }
        if (s == 24) {
            a.am.a(18, 0, by3, this.a_c_0_c(), null, 3, s2, (short)0);
            a.am.a(21, 0, by3, this.a_c_0_c(), null, 1, s2, (short)0);
        } else if (s == 25) {
            a.am.a(19, 0, by3, this.a_c_0_c(), null, 3, s2, (short)0);
            a.am.a(22, 0, by3, this.a_c_0_c(), null, 1, s2, (short)0);
        } else if (s == 26) {
            a.am.a(20, 0, by3, this.a_c_0_c(), null, 3, s2, (short)0);
            a.am.a(23, 0, by3, this.a_c_0_c(), null, 1, s2, (short)0);
        }
        if (this.var_byte_p == 1) {
            if (!this.var_boolean_ap) {
                this.var_byte_arr_b = new byte[]{20, 20, 20, 20, 20, 20, 19};
                this.var_byte_arr_c = new byte[]{20};
                this.var_byte_arr_d = new byte[1];
            } else {
                this.var_byte_arr_b = new byte[]{31, 31, 31, 31, 31, 31, 30};
                this.var_byte_arr_c = new byte[]{31};
                this.var_byte_arr_d = new byte[]{12};
            }
        }
        if (this.var_byte_p == 2) {
            if (!this.var_boolean_ap) {
                this.var_byte_arr_b = new byte[]{20};
                this.var_byte_arr_c = new byte[]{13, 13, 13, 14, 14, 14};
                this.var_byte_arr_d = new byte[1];
            } else {
                this.var_byte_arr_b = new byte[]{31};
                this.var_byte_arr_c = new byte[]{26, 26, 26, 27, 27, 27};
                this.var_byte_arr_d = new byte[]{12};
            }
        }
        if (this.var_byte_p == 4) {
            if (!this.var_boolean_ap) {
                this.var_byte_arr_b = new byte[]{17, 17, 17, 18, 18, 18};
                this.var_byte_arr_c = new byte[]{18};
                this.var_byte_arr_d = new byte[1];
            } else {
                this.var_byte_arr_b = new byte[]{7, 7, 7, 12, 12, 12, 12};
                this.var_byte_arr_c = new byte[]{12};
                this.var_byte_arr_d = new byte[]{12};
            }
        }
        if (this.var_byte_p == 3) {
            if (!this.var_boolean_ap) {
                this.var_byte_arr_b = new byte[]{24, 24, 24, 17, 17, 17, 18, 18, 18};
                this.var_byte_arr_c = new byte[]{20};
                this.var_byte_arr_d = new byte[1];
                return;
            }
            this.var_byte_arr_b = new byte[]{23, 23, 23, 7, 7, 7, 12, 12, 12, 12};
            this.var_byte_arr_c = new byte[]{31};
            this.var_byte_arr_d = new byte[]{12};
        }
    }

    public final void a(int n2, short s, ap_0 ap_02, short s2, short s3, byte by2, ap_0[] ap_0Array, byte by3) {
        this.bt = n2;
        this.var_short_q = s;
        this.bs = 0;
        this.var_a_ap_0_a = ap_02;
        this.var_long_w = a.af.a() + (long)s2;
        if (this.bt == 1) {
            if (this.var_short_q == 24) {
                a.am.a(18, 1, by2, this, null, 3, s2, (short)0);
                a.am.a(24, 0, by2, this, this.var_a_ap_0_a, 1, s2, s3);
            }
            if (this.var_short_q == 25) {
                a.am.a(19, 0, by2, this, null, 3, s2, (short)0);
                a.am.a(25, 0, by2, this, this.var_a_ap_0_a, 1, s2, s3);
            }
            if (this.var_short_q == 26) {
                a.am.a(20, 0, by2, this, null, 3, s2, (short)0);
                a.am.a(26, by3, by2, ap_02.oU, ap_02.oV, 1, 0, s2, ap_0Array);
            }
        }
    }

    public final c_0 a_c_0_c() {
        c_0 c_02 = new c_0();
        new c_0().var_int_y = this.var_int_y;
        c_02.var_int_p = this.var_int_p;
        c_02.var_int_q = this.var_int_q;
        c_02.var_int_x = this.var_int_x;
        if (this.var_a_ab_arr_c != null) {
            c_02.var_a_ab_arr_c = new ab[this.var_a_ab_arr_c.length];
            int n2 = 0;
            while (n2 < this.var_a_ab_arr_c.length) {
                if (this.var_a_ab_arr_c[n2] == null) {
                    c_02.var_a_ab_arr_c[n2] = null;
                } else {
                    ab[] abArray = c_02.var_a_ab_arr_c;
                    ab ab2 = this.var_a_ab_arr_c[n2];
                    ab ab3 = new ab();
                    new ab().a = ab2.a;
                    if (ab2.L != null) {
                        ab3.L = new O("item.options");
                        int n3 = 0;
                        while (n3 < ab2.L.size()) {
                            H h = new H();
                            new H().a = ((H)ab2.L.elementAt((int)n3)).a;
                            h.fq = ((H)ab2.L.elementAt((int)n3)).fq;
                            ab3.L.b(h);
                            ++n3;
                        }
                    }
                    ab3.jh = ab2.jh;
                    ab3.ji = ab2.ji;
                    ab3.jj = ab2.jj;
                    ab3.jk = ab2.jk;
                    ab3.bT = ab2.bT;
                    ab3.jm = ab2.jm;
                    ab3.jn = ab2.jn;
                    ab3.jo = ab2.jo;
                    ab3.jp = ab2.jp;
                    ab3.jq = ab2.jq;
                    ab3.jr = ab2.jr;
                    ab3.js = ab2.js;
                    ab3.jv = ab2.jv;
                    ab3.bU = ab2.bU;
                    abArray[n2] = ab3;
                }
                ++n2;
            }
        }
        return c_02;
    }

    public final boolean d(int n2) {
        if (this.var_a_ab_arr_c != null) {
            int n3 = 0;
            while (n3 < this.var_a_ab_arr_c.length) {
                if (this.var_a_ab_arr_c[n3] != null && this.var_a_ab_arr_c[n3].a != null && this.var_a_ab_arr_c[n3].a.aj == 1265) {
                    return true;
                }
                ++n3;
            }
        }
        a.u_0.b("tim kiem id cai trang 1265 ko tim thay");
        return false;
    }

    public final boolean boolean_b(c_0 c_02) {
        if (DH23.blockPlayerAttack(c_02)) {
            return false;
        }
        return this.dh$canAttack0(c_02);
    }

    private void patchSyncActiveVisual() {
        if (this == var_a_c_0_b) {
            ab[] abArray = this.var_a_ab_arr_c;
            if (this.var_a_ab_arr_c != null) {
                bK bK2 = null;
                PetFollower.set(-1);
                for (int i = 0; i < abArray.length; ++i) {
                    bK bK3;
                    ab ab2 = abArray[i];
                    if (ab2 == null || (bK3 = ab2.a) == null) continue;
                    if (bK3.aK != 27) {
                        if (bK3.aK != 11) continue;
                        bK2 = bK3;
                        continue;
                    }
                    PetFollower.set(bK3.aj);
                }
                this.aE = bK2 != null ? (int)bK2.al : -1;
            }
        }
    }

    public final void blackRoseSpecialStunPulse() {
        this.blackRoseStunUntil = this.var_long_c > 0L ? System.currentTimeMillis() + 180L : 0L;
    }

    public final void blackRoseSpecialStunClear() {
        this.blackRoseStunUntil = 0L;
    }

    public void roseDrawAllowedOriginalEffects(q_0 q_02) {
        byte by2;
        if (this.var_a_aK_a != null && this.var_a_aK_a.a != null && this.var_a_aK_a.a.K == 10) {
            return;
        }
        if (this.var_boolean_w || this.var_a_aK_a != null && this.var_a_aK_a.a != null && ((by2 = this.var_a_aK_a.a.K) == 1 || by2 == 3 || by2 == 5 || by2 == 9 || by2 == 11)) {
            this.j(q_02);
        }
    }

    public final boolean patchRoseMountFlying() {
        return this.var_boolean_y && (this.var_boolean_C || this.var_boolean_D || this.var_boolean_E);
    }

    public final int gokuUiCombatAnim() {
        return this.var_int_S;
    }
}

