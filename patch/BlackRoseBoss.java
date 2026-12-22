/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ab;
import a.ax_0;
import a.bK;
import a.bP;
import a.ba;
import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import patch.BlackRoseFinisherSupport;
import patch.BlackRoseIntroSupport;
import patch.FutureBlackChain;
import patch.RabbitWorldBossHub;
import patch.RoseAccessoryFix;
import patch.RoseControlLock;
import patch.RoseDamageFix;
import patch.RoseLayerFix;
import patch.RoseReflection;
import patch.RoseZAssistFx;
import patch.ServerGameClock;

public final class BlackRoseBoss {
    private static final String NAME = "GOKU BLACK ROSE";
    private static final String IDLE_PATH = "/x1/blackrose/main_72_Parado.png";
    private static final String DASH_PATH = "/x1/blackrose/main_72_Dash.png";
    private static final String HIT1_PATH = "/x1/blackrose/main_72_Dano_Chao1.png";
    private static final String HIT2_PATH = "/x1/blackrose/main_72_Dano_Chao2.png";
    private static final String ATK1_PATH = "/x1/blackrose/main_72_Attack_Light_1.png";
    private static final String ATK2_PATH = "/x1/blackrose/main_72_Attack_Light_2.png";
    private static final String ATK3_PATH = "/x1/blackrose/main_72_Attack_Light_3.png";
    private static final String MEDIUM_PATH = "/x1/blackrose/main_72_Attack_Medium.png";
    private static final String HEAVY_PATH = "/x1/blackrose/main_72_Attack_Heavy.png";
    private static final String JUMP_PATH = "/x1/blackrose/main_72_Pulando.png";
    private static final String LAND_PATH = "/x1/blackrose/main_72_CaidoAposPulo.png";
    private static final String TELEPORT_PATH = "/x1/blackrose/main_72_Teletransporte_Chao.png";
    private static final String AIR_LIGHT_PATH = "/x1/blackrose/main_72_Attack_Light_Aereo.png";
    private static final String AIR_MEDIUM_PATH = "/x1/blackrose/main_72_Attack_Medium_Aereo.png";
    private static final String AIR_HEAVY_PATH = "/x1/blackrose/main_72_Attack_Heavy_Aereo.png";
    private static final String AIR_HIT1_PATH = "/x1/blackrose/main_72_Dano_Aereo1.png";
    private static final String AIR_HIT2_PATH = "/x1/blackrose/main_72_Dano_Aereo2.png";
    private static final String CHARGE1_PATH = "/x1/blackrose/main_72_CarregandoKi_Stage1.png";
    private static final String CHARGE2_PATH = "/x1/blackrose/main_72_CarregandoKi_Stage2.png";
    private static final String CHARGE3_PATH = "/x1/blackrose/main_72_CarregandoKi_Stage3.png";
    private static final String SPARKING_PATH = "/x1/blackrose/main_72_Sparking.png";
    private static final String AURA1_PATH = "/x1/blackrose/aura_365_GokuBlackAura_Effect1.png";
    private static final String AURA2_PATH = "/x1/blackrose/aura_365_GokuBlackAura_Effect2.png";
    private static final String AURA3_PATH = "/x1/blackrose/aura_365_GokuBlackAura_Effect3.png";
    private static final String GOD_PT1_PATH = "/x1/blackrose/main_72_Special_GodSlicer_Chao_Pt1.png";
    private static final String GOD_PT2_PATH = "/x1/blackrose/main_72_Special_GodSlicer_Pt2.png";
    private static final String GOD_FINAL_PATH = "/x1/blackrose/main_72_Special_GodSlicer_Final.png";
    private static final String HIT_SWORD_PATH = "/x1/blackrose/hit_334_Hit_Sword.png";
    private static final String FIERCE_KICK_PATH = "/x1/blackrose/main_72_Special_FierceGodKick.png";
    private static final String EXTREME_ROSE_PATH = "/x1/blackrose/impact_335_Extreme_Rose.png";
    private static final String BLACK_KAME_PT1_PATH = "/x1/blackrose/main_72_Special_BlackKamehameha_Pt1.png";
    private static final String BLACK_KAME_PT2_PATH = "/x1/blackrose/main_72_Special_BlackKamehameha_Pt2.png";
    private static final String BLACK_KAME_FINAL_PATH = "/x1/blackrose/main_72_Special_BlackKamehameha_Final.png";
    private static final int[][] IDLE = new int[][]{{1, 1, 33, 51, 4242, 10000}, {35, 1, 33, 52, 4242, 10000}, {69, 1, 33, 52, 4242, 10000}, {103, 1, 33, 52, 4242, 10000}, {137, 1, 33, 51, 4242, 10000}, {171, 1, 33, 50, 4242, 10000}, {205, 1, 34, 49, 4118, 10000}, {240, 1, 33, 50, 4242, 10000}};
    private static final int[][] DASH = new int[][]{{1, 1, 81, 91, 7037, 6813}, {83, 1, 83, 89, 7108, 6854}};
    private static final int[][] HIT1 = new int[][]{{1, 1, 38, 50, 6053, 10000}};
    private static final int[][] HIT2 = new int[][]{{1, 1, 32, 50, 3750, 10000}};
    private static final int[][] ATK1 = new int[][]{{1, 1, 30, 53, 5000, 10000}, {32, 1, 40, 52, 3750, 10000}, {73, 1, 37, 52, 4054, 10000}};
    private static final int[][] ATK2 = new int[][]{{1, 1, 31, 55, 4839, 10000}, {33, 1, 41, 52, 3659, 10000}, {75, 1, 40, 52, 3500, 10000}};
    private static final int[][] ATK3 = new int[][]{{1, 1, 30, 53, 4667, 10000}, {32, 1, 37, 51, 4595, 10000}, {70, 1, 49, 51, 3469, 10000}, {120, 1, 82, 74, 3171, 10000}, {203, 1, 83, 81, 4096, 10000}, {287, 1, 45, 63, 3111, 10000}, {333, 1, 27, 63, 5185, 10000}};
    private static final int[][] MEDIUM = new int[][]{{1, 1, 37, 50, 4865, 10000}, {39, 1, 39, 50, 4359, 10000}, {79, 1, 38, 50, 4211, 10000}, {118, 1, 38, 50, 4211, 10000}};
    private static final int[][] HEAVY = new int[][]{{1, 1, 31, 51, 5484, 10000}, {33, 1, 30, 52, 6000, 10000}, {64, 1, 47, 57, 6809, 10000}, {112, 1, 92, 72, 3913, 8750}, {205, 1, 76, 65, 4737, 9231}, {282, 1, 60, 50, 5833, 10000}};
    private static final int[][] JUMP = new int[][]{{1, 1, 29, 60, 4828, 9833}, {31, 1, 34, 58, 4412, 9828}, {66, 1, 26, 53, 3846, 9811}, {93, 1, 27, 60, 3333, 9833}};
    private static final int[][] LAND = new int[][]{{1, 1, 28, 43, 5357, 10000}, {30, 1, 37, 43, 4865, 10000}};
    private static final int[][] TELEPORT = new int[][]{{1, 1, 26, 57, 5000, 10000}, {28, 1, 31, 57, 5161, 10000}, {60, 1, 31, 48, 5161, 11458}, {92, 1, 28, 45, 5357, 11111}, {121, 1, 29, 55, 4138, 10000}, {151, 1, 29, 55, 4138, 10000}, {181, 1, 53, 45, 5283, 10889}, {235, 1, 53, 45, 5283, 10889}, {289, 1, 52, 45, 5192, 10889}};
    private static final int[][] AIR_LIGHT = new int[][]{{1, 1, 29, 52, 4828, 10000}, {31, 1, 40, 53, 3500, 10000}, {72, 1, 40, 53, 3500, 10000}, {113, 1, 40, 53, 3500, 10000}, {154, 1, 29, 52, 4828, 10000}, {184, 1, 32, 56, 4375, 10000}};
    private static final int[][] AIR_MEDIUM = new int[][]{{1, 1, 29, 55, 4138, 10000}, {31, 1, 53, 45, 5283, 10667}, {85, 1, 53, 45, 5283, 10667}, {139, 1, 52, 45, 5192, 10667}, {192, 1, 34, 58, 4412, 9828}};
    private static final int[][] AIR_HEAVY = new int[][]{{1, 1, 28, 51, 5000, 10000}, {30, 1, 33, 55, 4848, 10000}, {64, 1, 40, 28, 3750, 11786}, {105, 1, 44, 41, 6818, 10976}, {150, 1, 59, 48, 5085, 9792}, {210, 1, 60, 37, 5000, 9730}, {271, 1, 49, 36, 6122, 10000}, {321, 1, 28, 51, 5000, 10392}};
    private static final int[][] AIR_HIT1 = new int[][]{{1, 1, 32, 51, 4688, 10392}};
    private static final int[][] AIR_HIT2 = new int[][]{{1, 1, 30, 52, 4000, 10385}};
    private static final int[][] CHARGE1 = new int[][]{{1, 1, 57, 55, 5263, 9091}, {59, 1, 60, 55, 5167, 9091}};
    private static final int[][] CHARGE2 = new int[][]{{1, 1, 75, 100, 5067, 9500}, {77, 1, 75, 102, 5067, 9412}, {153, 1, 77, 103, 5195, 9126}, {231, 1, 97, 106, 5155, 8962}, {329, 1, 111, 108, 5135, 8889}, {1, 110, 113, 108, 5133, 8704}};
    private static final int[][] CHARGE3 = new int[][]{{1, 1, 69, 98, 4493, 9490}, {71, 1, 67, 90, 4179, 9778}};
    private static final int[][] SPARKING = new int[][]{{1, 1, 27, 58, 4815, 10000}, {29, 1, 29, 49, 4828, 10000}, {59, 1, 103, 95, 4757, 7368}, {163, 1, 137, 117, 4891, 7094}, {301, 1, 151, 148, 5099, 6284}, {1, 150, 132, 122, 4848, 6967}};
    private static final int[][] AURA1 = new int[][]{{1, 1, 68, 97, 5000, 10000}, {70, 1, 68, 98, 4853, 10000}, {139, 1, 69, 96, 4783, 10000}};
    private static final int[][] AURA2 = new int[][]{{1, 1, 27, 15, -741, 11333}, {29, 1, 44, 18, 3864, 11111}, {74, 1, 51, 23, 4706, 10870}, {126, 1, 52, 25, 4615, 10800}, {179, 1, 49, 26, 5102, 10769}, {229, 1, 40, 25, 5750, 11600}};
    private static final int[][] AURA3 = new int[][]{{1, 1, 87, 103, 5172, 8447}, {89, 1, 86, 108, 5581, 8333}, {176, 1, 85, 104, 5412, 8365}};
    private static final int[][] GOD_PT1 = new int[][]{{1, 1, 54, 50, 4815, 10000}, {56, 1, 55, 50, 5636, 10000}, {112, 1, 56, 50, 6786, 10000}, {169, 1, 57, 50, 6667, 10000}, {227, 1, 65, 51, 6308, 10000}};
    private static final int[][] GOD_PT2 = new int[][]{{1, 1, 54, 44, 4259, 10455}, {56, 1, 51, 43, 4118, 10465}, {108, 1, 51, 43, 4118, 10465}};
    private static final int[][] GOD_FINAL = new int[][]{{1, 1, 43, 46, 4884, 10435}, {45, 1, 143, 35, 7413, 10571}, {189, 1, 144, 33, 7431, 11212}, {334, 1, 151, 43, 7550, 9535}, {486, 1, 29, 52, 4828, 10000}};
    private static final int[][] HIT_SWORD = new int[][]{{1, 1, 44, 82, 5455, 4878}, {46, 1, 67, 128, 5224, 5156}, {114, 1, 70, 135, 5286, 5037}, {185, 1, 79, 158, 4810, 5316}, {265, 1, 78, 158, 4872, 5190}, {344, 1, 69, 150, 4203, 5467}};
    private static final int[][] FIERCE_KICK = new int[][]{{1, 1, 29, 44, 4828, 10682}, {31, 1, 46, 86, 5870, 9302}, {78, 1, 61, 60, 5410, 9667}, {140, 1, 52, 52, 4231, 9808}, {193, 1, 42, 47, 4762, 9574}, {236, 1, 27, 45, 4444, 10000}};
    private static final int[][] EXTREME_ROSE = new int[][]{{1, 1, 43, 51, 9070, 5686}, {45, 1, 76, 93, 8684, 5591}, {122, 1, 94, 115, 8723, 4696}, {217, 1, 86, 133, 8605, 4737}};
    private static final int[][] BLACK_KAME_PT1 = new int[][]{{68, 498, 28, 51, 5000, 10000}, {255, 455, 33, 49, 4545, 10000}, {725, 282, 46, 49, 4348, 10000}, {868, 180, 57, 49, 5088, 10000}, {898, 1, 76, 52, 5263, 10000}, {468, 931, 80, 62, 5000, 10000}, {550, 960, 74, 61, 5000, 10000}, {489, 1, 73, 58, 5753, 9828}, {271, 777, 86, 97, 5581, 8351}, {903, 555, 108, 123, 5185, 7561}, {906, 165, 117, 118, 5470, 8051}, {55, 180, 61, 46, 5246, 10000}, {969, 790, 52, 65, 5000, 10000}, {629, 121, 50, 63, 4600, 10000}, {964, 100, 52, 64, 5000, 10000}, {964, 100, 52, 64, 5000, 10000}, {450, 440, 244, 99, 3361, 7273}, {450, 440, 244, 99, 3361, 7273}, {577, 170, 325, 101, 2523, 7327}};
    private static final int[][] BLACK_KAME_PT2 = new int[][]{{1, 106, 574, 101, 1446, 7228}, {1, 1, 573, 103, 1449, 7282}};
    private static final int[][] BLACK_KAME_FINAL = new int[][]{{1, 376, 282, 99, 2979, 7576}, {492, 735, 274, 48, 2701, 10000}, {409, 179, 37, 48, 4595, 10000}};
    private static final int ST_IDLE = 0;
    private static final int ST_CHASE = 1;
    private static final int ST_A1 = 2;
    private static final int ST_A2 = 3;
    private static final int ST_A3 = 4;
    private static final int ST_MEDIUM = 5;
    private static final int ST_HEAVY = 6;
    private static final int ST_HIT = 7;
    private static final int ST_JUMP = 8;
    private static final int ST_AIR1 = 9;
    private static final int ST_AIR2 = 10;
    private static final int ST_AIR3 = 11;
    private static final int ST_LAND = 12;
    private static final int ST_TELEPORT = 13;
    private static final int ST_CHARGE1 = 14;
    private static final int ST_CHARGE2 = 15;
    private static final int ST_CHARGE3 = 16;
    private static final int ST_SPARKING = 17;
    private static final int ST_GOD_SLICER = 18;
    private static final int ST_FIERCE_KICK = 19;
    private static final int ST_BLACK_KAME = 20;
    private static Image idleImage;
    private static Image dashImage;
    private static Image hit1Image;
    private static Image hit2Image;
    private static Image atk1Image;
    private static Image atk2Image;
    private static Image atk3Image;
    private static Image mediumImage;
    private static Image heavyImage;
    private static Image jumpImage;
    private static Image landImage;
    private static Image teleportImage;
    private static Image airLightImage;
    private static Image airMediumImage;
    private static Image airHeavyImage;
    private static Image airHit1Image;
    private static Image airHit2Image;
    private static Image charge1Image;
    private static Image charge2Image;
    private static Image charge3Image;
    private static Image sparkingImage;
    private static Image aura1Image;
    private static Image aura2Image;
    private static Image aura3Image;
    private static Image godPt1Image;
    private static Image godPt2Image;
    private static Image godFinalImage;
    private static Image hitSwordImage;
    private static Image fierceKickImage;
    private static Image extremeRoseImage;
    private static Image blackKamePt1Image;
    private static Image blackKamePt2Image;
    private static Image blackKameFinalImage;
    private static boolean imageTried;
    private static c_0 boundBoss;
    private static int state;
    private static long stateAt;
    private static long nextAttackAt;
    private static long lastHp;
    private static long hitUntil;
    private static boolean hitAlt;
    private static boolean damageDone;
    private static int stableGroundY;
    private static int controlledX;
    private static int attackCycle;
    private static boolean teleported;
    private static boolean teleportToCharge;
    private static boolean teleportToKame;
    private static boolean hitAir;
    private static int hitAirY;
    private static boolean godFinalDamageDone;
    private static long godHitFxAt;
    private static int godHitFxX;
    private static int godHitFxY;
    private static int godHitFxDir;
    private static boolean fierceDamageDone;
    private static long fierceImpactAt;
    private static int fierceImpactX;
    private static int fierceImpactY;
    private static int fierceImpactDir;
    private static boolean kameDamageDone;
    private static final int VISUAL_Y_OFFSET = 0;
    private static final int ATTACK_RANGE = 56;
    private static final int HOLD_DISTANCE = 46;
    private static final int SHOWCASE_DISTANCE = 125;
    private static final int[][] HOLY_PT1;
    private static final int[][] HOLY_FINAL;
    private static final int[][] HOLY_ZAMASU;
    private static final int[][] HOLY_PROJECTILE;
    private static final int[][] HOLY_AURA_BLACK;
    private static final int[][] HOLY_AURA_ZAMASU;
    private static Image holyAssistImage;
    private static Image holyProjectileImage;
    private static Image holyAuraImage;
    private static boolean holyDamageDone;
    private static int holyDir;
    private static int holyProjStartX;
    private static int holyProjStartY;
    private static int holyProjTargetX;
    private static int holyProjTargetY;
    private static int holyFlightMs;
    private static boolean holyThrowInit;
    private static final int[][] GSD_PT1;
    private static final int[][] GSD_FINAL;
    private static Image danceSheet0Image;
    private static Image danceSheet1Image;
    private static int danceDir;
    private static int danceHitStage;
    private static final int[][] ULT_PT1;
    private static final int[][] ULT_PT2;
    private static final int[][] ULT_FINAL;
    private static final int[][] CLONE_A1;
    private static final int[][] CLONE_A2;
    private static final int[][] CLONE_A3;
    private static final int[][] CLONE_A4;
    private static final int[][] CLONE_A5;
    private static final int[][] CLONE_AF;
    private static final int[][] CLONE_BASE;
    private static final int[][] CINE_PT1;
    private static final int[][] CINE_PT2;
    private static final int[][] CINE_PT3;
    private static final int[][] ULT_AURA;
    private static final int[][] HIT_DEFAULT;
    private static final int[][] BACKDROP;
    private static final int[][] FINAL_OVERLAY;
    private static final int[][] HUGE_SPIKE;
    private static final int[][] FULLSCREEN_FINAL;
    private static Image cloneAttackImage;
    private static Image cloneBaseImage;
    private static Image special2Image;
    private static Image hit0Image;
    private static Image ultBackdropImage;
    private static Image ultOverlayImage;
    private static Image ultSpikeImage;
    private static Image ultFullscreenImage;
    private static int ultDir;
    private static int ultTargetX;
    private static int ultTargetY;
    private static int ultHitStage;
    private static Image dragon1Image;
    private static Image dragon2Image;
    private static Image dragon3Image;
    private static Image dragon4Image;
    private static int[][] DRAGON1;
    private static int[][] DRAGON2;
    private static int[][] DRAGON3;
    private static int[][] DRAGON4;
    private static int dragonHitStage;
    private static int hitStreak;
    private static long lastHitAt;
    private static Image launchDashImage;
    private static boolean costumeEquipInit;
    private static int costumePrevItem;
    private static int costumeCurItem;
    private static boolean costumeIntroConsumed;
    private static boolean costumeTrackInit;
    private static int costumeLastX;
    private static int costumeLastY;
    public static long costumeMoveUntil;
    private static long costumeAirUntil;
    private static long costumeLastHp;
    private static long costumeHitUntil;
    private static int costumeAnimType;
    private static long costumeAnimStart;
    private static long costumeAnimUntil;
    private static c_0 costumeLastTarget;
    private static int costumeLastTargetId;
    private static long costumeLastAttackAt;
    private static int costumeHolyDir;
    private static int costumeHolyStartX;
    private static int costumeHolyStartY;
    private static int costumeHolyTargetX;
    private static int costumeHolyTargetY;
    private static long costumeOriginalUntil;
    private static long costumeNativeTransformUntil;
    private static long costumeChainFinisherUntil;

    private BlackRoseBoss() {
    }

    public static boolean renderIfBoss(c_0 c_02, q_0 q_02) {
        if (c_02 != null && c_02.var_int_z == -30111) {
            c_02.var_java_lang_String_h = NAME;
        }
        try {
            int n2;
            if (c_02 == null || q_02 == null || q_02.a == null || !NAME.equals(c_02.var_java_lang_String_h)) {
                return false;
            }
            BlackRoseBoss.loadImages();
            BlackRoseBoss.ensureAdvancedImages();
            BlackRoseBoss.ensureV73Images();
            BlackRoseBoss.ensureCinematicImages();
            BlackRoseBoss.ensureDanceImages();
            BlackRoseBoss.ensureHolyImages();
            if (idleImage == null) {
                return true;
            }
            c_02.var_boolean_k = true;
            c_02.var_byte_e = (byte)5;
            if (c_02.var_long_c > 0L) {
                c_02.var_int_w = 1;
            }
            long l2 = ServerGameClock.nowMillis();
            c_0 c_03 = null;
            try {
                c_03 = c_0.a_c_0_a();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (boundBoss != c_02) {
                boundBoss = c_02;
                BlackRoseIntroSupport.begin(c_02, l2);
                state = 0;
                stateAt = l2;
                nextAttackAt = l2 + 700L;
                lastHp = c_02.var_long_c;
                hitUntil = 0L;
                damageDone = false;
                stableGroundY = BlackRoseBoss.findGroundBelow(c_02.var_int_p, c_02.var_int_q);
                controlledX = c_02.var_int_p;
                attackCycle = 0;
                teleported = false;
                teleportToCharge = false;
                teleportToKame = false;
                hitAir = false;
                hitAirY = stableGroundY;
                godFinalDamageDone = false;
                godHitFxAt = 0L;
                fierceDamageDone = false;
                fierceImpactAt = 0L;
                kameDamageDone = false;
            }
            if (BlackRoseIntroSupport.renderIfActive(c_02, q_02, l2)) {
                return true;
            }
            if (BlackRoseIntroSupport.consumeEnded()) {
                BlackRoseBoss.setState(0, l2);
                nextAttackAt = l2 + 700L;
            }
            l2 = RoseControlLock.effectiveNow(c_02, l2);
            if (RoseControlLock.active(c_02)) {
                controlledX = c_02.var_int_p;
                stableGroundY = c_02.var_int_q;
                lastHp = c_02.var_long_c;
            } else {
                if (!BlackRoseBoss.isAirState(state) && state != 7) {
                    stableGroundY = BlackRoseBoss.findGroundBelow(controlledX, stableGroundY);
                    c_02.var_int_p = controlledX;
                    c_02.var_int_q = stableGroundY;
                } else {
                    c_02.var_int_p = controlledX;
                }
                if (c_02.var_long_c < lastHp && c_02.var_long_c > 0L) {
                    hitAir = BlackRoseBoss.isAirState(state);
                    hitAirY = c_02.var_int_q;
                    hitAlt = !hitAlt;
                    hitUntil = l2 + 155L;
                    BlackRoseBoss.setState(7, l2);
                    BlackRoseBoss.onBossHit(c_02, c_03, l2);
                    damageDone = false;
                }
                lastHp = c_02.var_long_c;
                if (c_03 != null && c_03 != c_02 && c_02.var_long_c > 0L) {
                    BlackRoseBoss.updateCombat(c_02, c_03, l2);
                    c_02.var_int_p = controlledX;
                    if (!BlackRoseBoss.isAirState(state) && state != 7) {
                        c_02.var_int_q = stableGroundY = BlackRoseBoss.findGroundBelow(controlledX, stableGroundY);
                    } else if (state == 7 && hitAir) {
                        c_02.var_int_q = hitAirY;
                    }
                } else {
                    if (!BlackRoseBoss.isCombatLocked(state)) {
                        BlackRoseBoss.setState(0, l2);
                    }
                    c_02.var_int_p = controlledX;
                    if (!BlackRoseBoss.isAirState(state)) {
                        c_02.var_int_q = stableGroundY;
                    }
                }
            }
            int n3 = c_02.var_int_q + 0;
            Graphics graphics = q_02.a;
            if (state == 25) {
                BlackRoseBoss.paintLaunchDashV73(graphics, c_02, l2, n3);
            } else if (state == 24) {
                BlackRoseBoss.paintDragonRush(graphics, c_02, l2, n3);
            } else if (state == 7 && l2 < hitUntil) {
                BlackRoseBoss.paintHitStableV73(graphics, c_02, n3);
            } else if (BlackRoseBoss.isAttackState(state)) {
                BlackRoseBoss.paintAttack(graphics, c_02, l2, n3);
            } else if (BlackRoseBoss.isAirState(state) || state == 12) {
                BlackRoseBoss.paintAir(graphics, c_02, l2, n3);
            } else if (state == 13) {
                BlackRoseBoss.paintTeleport(graphics, c_02, l2, n3);
            } else if (BlackRoseBoss.isChargeState(state)) {
                BlackRoseBoss.paintCharge(graphics, c_02, l2, n3);
            } else if (state == 18) {
                BlackRoseBoss.paintGodSlicer(graphics, c_02, l2, n3);
            } else if (state == 19) {
                BlackRoseBoss.paintFierceKick(graphics, c_02, l2, n3);
            } else if (state == 20) {
                BlackRoseBoss.paintBlackKame(graphics, c_02, l2, n3);
            } else if (state == 21) {
                BlackRoseBoss.paintHoly(graphics, c_02, l2, n3);
            } else if (state == 22) {
                BlackRoseBoss.paintDance(graphics, c_02, l2, n3);
            } else if (state == 23) {
                BlackRoseBoss.paintCloneCinematic(graphics, c_02, l2, n3);
            } else if (state == 1 && dashImage != null) {
                n2 = (int)(l2 / 65L % (long)DASH.length);
                BlackRoseBoss.draw(graphics, dashImage, DASH[n2], c_02.var_int_p, n3, c_02.var_int_x, true);
            } else {
                BlackRoseBoss.paintIdle(graphics, c_02, l2, n3);
            }
            n2 = c_02.var_int_p;
            int n4 = n3;
            try {
                bP.p.a(q_02, "Goku Black Rose", n2, n4 - 64, 2, bP.I);
                graphics.setColor(16758502);
                BlackRoseBoss.ignoreReleaseDebugString(graphics, NAME, n2, n4 - 64, 33);
                graphics.setColor(0xFFFFFF);
                BlackRoseBoss.ignoreReleaseDebugString(graphics, BlackRoseBoss.stateName(), n2, n4 - 50, 33);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return true;
        }
        catch (Throwable throwable) {
            BlackRoseBoss.paintSafeFallback(q_02.a, c_02);
            return true;
        }
    }

    private static void updateCombat(c_0 c_02, c_0 c_03, long l2) {
        if (c_03 != null && c_03.var_long_c <= 0L) {
            c_03.blackRoseSpecialStunClear();
        }
        if (c_03 == null || c_03.var_long_c <= 0L) {
            if (state != 0) {
                BlackRoseBoss.setState(0, l2);
            }
            damageDone = false;
            hitAir = false;
            c_02.var_int_p = controlledX;
            c_02.var_int_q = stableGroundY;
            nextAttackAt = l2 + 900L;
            return;
        }
        if (c_03 != null && state >= 13 && state <= 24) {
            c_03.blackRoseSpecialStunPulse();
        }
        if (state == 7) {
            hitAir = false;
            c_02.var_int_q = stableGroundY;
            if (l2 < hitUntil) {
                return;
            }
            if (hitStreak >= 3) {
                hitStreak = 0;
                dragonHitStage = 0;
                BlackRoseBoss.setState(0, l2);
                return;
            }
            c_02.var_int_q = stableGroundY;
            BlackRoseBoss.setState(0, l2);
            return;
        }
        if (state == 25) {
            BlackRoseBoss.updateLaunchDashV73(c_02, c_03, l2);
            c_02.var_int_p = controlledX;
            return;
        }
        if (state == 24) {
            BlackRoseBoss.updateDragonRush(c_02, c_03, l2);
            c_02.var_int_p = controlledX;
            return;
        }
        c_02.var_int_p = controlledX;
        int n2 = c_03.var_int_p - controlledX;
        int n3 = BlackRoseBoss.abs(n2);
        int n4 = c_02.var_int_x = n2 >= 0 ? 1 : -1;
        if (state == 7) {
            if (l2 < hitUntil) {
                if (hitAir) {
                    c_02.var_int_q = hitAirY;
                }
                return;
            }
            if (hitAir) {
                hitAir = false;
                BlackRoseBoss.setState(12, l2);
                return;
            }
            BlackRoseBoss.setState(n3 > 46 ? 1 : 0, l2);
        }
        if (BlackRoseBoss.isAirState(state) || state == 12) {
            BlackRoseBoss.updateAir(c_02, c_03, l2);
            c_02.var_int_p = controlledX;
            return;
        }
        if (state == 13) {
            BlackRoseBoss.updateTeleport(c_02, c_03, l2);
            c_02.var_int_p = controlledX;
            return;
        }
        if (BlackRoseBoss.isChargeState(state)) {
            BlackRoseBoss.updateCharge(c_02, l2);
            c_02.var_int_p = controlledX;
            c_02.var_int_q = stableGroundY;
            return;
        }
        if (state == 18) {
            BlackRoseBoss.updateGodSlicer(c_02, c_03, l2);
            c_02.var_int_p = controlledX;
            return;
        }
        if (state == 19) {
            BlackRoseBoss.updateFierceKick(c_02, c_03, l2);
            c_02.var_int_p = controlledX;
            return;
        }
        if (state == 20) {
            BlackRoseBoss.updateBlackKame(c_02, c_03, l2);
            c_02.var_int_p = controlledX;
            return;
        }
        if (state == 21) {
            BlackRoseBoss.updateHoly(c_02, c_03, l2);
            c_02.var_int_p = controlledX;
            return;
        }
        if (state == 22) {
            BlackRoseBoss.updateDance(c_02, c_03, l2);
            c_02.var_int_p = controlledX;
            return;
        }
        if (state == 23) {
            BlackRoseBoss.updateCloneCinematic(c_02, c_03, l2);
            c_02.var_int_p = controlledX;
            return;
        }
        if (BlackRoseBoss.isAttackState(state)) {
            BlackRoseBoss.updateAttack(c_02, c_03, l2);
            c_02.var_int_p = controlledX;
            return;
        }
        if (BlackRoseBoss.aiChoose(c_02, c_03, l2, n3)) {
            return;
        }
        if (n3 <= 56 && l2 >= nextAttackAt) {
            int n5;
            if ((n5 = ++attackCycle % 12) == 1 && mediumImage != null) {
                BlackRoseBoss.setState(5, l2);
            } else if (n5 == 2 && heavyImage != null) {
                BlackRoseBoss.setState(6, l2);
            } else if (n5 == 3 && jumpImage != null && airLightImage != null) {
                stableGroundY = BlackRoseBoss.findGroundBelow(controlledX, stableGroundY);
                BlackRoseBoss.setState(8, l2);
            } else if (n5 == 4 && teleportImage != null) {
                teleported = false;
                teleportToCharge = false;
                teleportToKame = false;
                BlackRoseBoss.setState(13, l2);
            } else if (n5 == 5 && charge1Image != null && charge2Image != null && charge3Image != null) {
                if (teleportImage != null) {
                    teleported = false;
                    teleportToCharge = true;
                    teleportToKame = false;
                    BlackRoseBoss.setState(13, l2);
                } else {
                    BlackRoseBoss.moveToShowcaseDistance(c_03);
                    BlackRoseBoss.setState(14, l2);
                }
            } else if (n5 == 6 && godPt1Image != null && godPt2Image != null && godFinalImage != null) {
                BlackRoseBoss.setState(18, l2);
                godFinalDamageDone = false;
                godHitFxAt = 0L;
            } else if (n5 == 7 && fierceKickImage != null) {
                BlackRoseBoss.setState(19, l2);
                fierceDamageDone = false;
                fierceImpactAt = 0L;
            } else if (n5 == 8 && blackKamePt1Image != null && blackKamePt2Image != null && blackKameFinalImage != null) {
                if (null != null) {
                    teleported = false;
                    teleportToCharge = false;
                    teleportToKame = true;
                    BlackRoseBoss.setState(13, l2);
                } else {
                    BlackRoseBoss.moveToShowcaseDistance(c_03);
                    BlackRoseBoss.setState(20, l2);
                    kameDamageDone = false;
                }
            } else if (n5 == 9) {
                BlackRoseBoss.moveToShowcaseDistance(c_03);
                c_02.var_int_x = holyDir = c_03.var_int_p >= controlledX ? 1 : -1;
                BlackRoseBoss.setState(21, l2);
                holyProjStartX = controlledX - holyDir * 26;
                holyProjStartY = stableGroundY - 185;
                holyDamageDone = false;
                holyThrowInit = false;
                holyFlightMs = 0;
            } else if (n5 == 10) {
                danceDir = c_03.var_int_p >= controlledX ? 1 : -1;
                controlledX = c_03.var_int_p - danceDir * 32;
                stableGroundY = c_03.var_int_q;
                c_02.var_int_x = danceDir;
                c_02.var_int_p = controlledX;
                c_02.var_int_q = stableGroundY;
                danceHitStage = 0;
                BlackRoseBoss.setState(22, l2);
            } else if (n5 == 11) {
                ultDir = c_03.var_int_p >= controlledX ? 1 : -1;
                ultTargetX = c_03.var_int_p;
                ultTargetY = c_03.var_int_q;
                controlledX = c_03.var_int_p - ultDir * 100;
                stableGroundY = c_03.var_int_q;
                ultHitStage = 0;
                BlackRoseBoss.setState(23, l2);
            } else {
                BlackRoseBoss.setState(2, l2);
            }
            damageDone = false;
            return;
        }
        if (n3 > 46) {
            int n6;
            int n7;
            if (state != 1) {
                BlackRoseBoss.setState(1, l2);
            }
            int n8 = (n7 = n3 - 46) > 220 ? 11 : (n6 = n7 > 100 ? 8 : 5);
            if (n6 > n7) {
                n6 = n7;
            }
            c_02.var_int_p = controlledX += n2 > 0 ? n6 : -n6;
        } else if (state != 0) {
            BlackRoseBoss.setState(0, l2);
        }
    }

    private static void updateTeleport(c_0 c_02, c_0 c_03, long l2) {
        if (teleportToKame) {
            BlackRoseBoss.moveToShowcaseDistance(c_03);
            c_02.var_int_p = controlledX;
            c_02.var_int_q = stableGroundY;
            c_02.var_int_x = c_03.var_int_p >= controlledX ? 1 : -1;
            teleported = false;
            teleportToKame = false;
            kameDamageDone = false;
            BlackRoseBoss.setState(20, l2);
            return;
        }
        long l3 = l2 - stateAt;
        int n2 = c_03.var_int_p - controlledX;
        c_02.var_int_x = n2 >= 0 ? 1 : -1;
        c_02.var_int_q = stableGroundY;
        if (!teleported && l3 >= 190L) {
            int n3;
            int n4 = n3 = controlledX < c_03.var_int_p ? -1 : 1;
            controlledX = teleportToCharge || teleportToKame ? c_03.var_int_p + n3 * 125 : c_03.var_int_p + (n3 < 0 ? 62 : -62);
            stableGroundY = BlackRoseBoss.findGroundBelow(controlledX, stableGroundY);
            c_02.var_int_p = controlledX;
            c_02.var_int_q = stableGroundY;
            c_02.var_int_x = c_03.var_int_p >= controlledX ? 1 : -1;
            teleported = true;
        }
        if (l3 >= 500L) {
            teleported = false;
            if (teleportToCharge) {
                teleportToCharge = false;
                teleportToKame = false;
                BlackRoseBoss.setState(14, l2);
            } else if (teleportToKame) {
                teleportToKame = false;
                BlackRoseBoss.setState(20, l2);
                kameDamageDone = false;
            } else {
                BlackRoseBoss.setState(2, l2);
            }
            damageDone = false;
        }
    }

    private static void moveToShowcaseDistance(c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return;
        }
        int n3 = n2 = controlledX < c_02.var_int_p ? -1 : 1;
        if (controlledX == c_02.var_int_p) {
            n2 = -1;
        }
        controlledX = c_02.var_int_p + n2 * 125;
        stableGroundY = BlackRoseBoss.findGroundBelow(controlledX, stableGroundY);
    }

    private static void updateCharge(c_0 c_02, long l2) {
        long l3 = l2 - stateAt;
        c_02.var_int_p = controlledX;
        c_02.var_int_q = stableGroundY;
        if (state == 14 && l3 >= 240L) {
            BlackRoseBoss.setState(15, l2);
        } else if (state == 15 && l3 >= 720L) {
            BlackRoseBoss.setState(16, l2);
        } else if (state == 16 && l3 >= 260L) {
            if (sparkingImage != null) {
                BlackRoseBoss.setState(17, l2);
            } else {
                BlackRoseBoss.finishAttack(l2);
            }
        } else if (state == 17 && l3 >= 520L) {
            BlackRoseBoss.finishAttack(l2);
        }
    }

    private static void updateGodSlicer(c_0 c_02, c_0 c_03, long l2) {
        long l3 = l2 - stateAt;
        int n2 = c_03.var_int_p - controlledX;
        int n3 = BlackRoseBoss.abs(n2);
        c_02.var_int_x = n2 >= 0 ? 1 : -1;
        c_02.var_int_q = stableGroundY;
        int n4 = 42;
        if (l3 >= 180L && l3 < 760L && n3 > n4) {
            int n5 = n3 - n4;
            if (n5 > 6) {
                n5 = 6;
            }
            c_02.var_int_p = controlledX += n2 > 0 ? n5 : -n5;
        }
        if (!damageDone && l3 >= 430L) {
            damageDone = true;
            if (BlackRoseBoss.abs(c_03.var_int_p - controlledX) <= 185) {
                BlackRoseBoss.doDamage(c_03, 1L);
                godHitFxAt = l2;
                godHitFxX = c_03.var_int_p;
                godHitFxY = c_03.var_int_q - 28;
                godHitFxDir = c_02.var_int_x;
            }
        }
        if (!godFinalDamageDone && l3 >= 815L) {
            godFinalDamageDone = true;
            if (BlackRoseBoss.abs(c_03.var_int_p - controlledX) <= 225) {
                BlackRoseBoss.doDamage(c_03, 1L);
                godHitFxAt = l2;
                godHitFxX = c_03.var_int_p;
                godHitFxY = c_03.var_int_q - 28;
                godHitFxDir = c_02.var_int_x;
            }
        }
        if (l3 >= 1080L) {
            godFinalDamageDone = false;
            BlackRoseBoss.finishAttack(l2);
        }
    }

    private static void updateFierceKick(c_0 c_02, c_0 c_03, long l2) {
        long l3 = l2 - stateAt;
        int n2 = c_03.var_int_p - controlledX;
        int n3 = BlackRoseBoss.abs(n2);
        c_02.var_int_x = n2 >= 0 ? 1 : -1;
        c_02.var_int_q = stableGroundY;
        if (l3 >= 80L && l3 < 300L && n3 > 28) {
            int n4 = n3 - 28;
            if (n4 > 10) {
                n4 = 10;
            }
            c_02.var_int_p = controlledX += n2 > 0 ? n4 : -n4;
            c_02.var_int_q = stableGroundY = BlackRoseBoss.findGroundBelow(controlledX, stableGroundY);
        }
        if (!fierceDamageDone && l3 >= 215L) {
            fierceDamageDone = true;
            if (BlackRoseBoss.abs(c_03.var_int_p - controlledX) <= 76) {
                BlackRoseBoss.doDamage(c_03, 1L);
                fierceImpactAt = l2;
                fierceImpactX = c_03.var_int_p + (c_02.var_int_x > 0 ? 8 : -8);
                fierceImpactY = c_03.var_int_q - 32;
                fierceImpactDir = c_02.var_int_x;
            }
        }
        if (l3 >= 485L) {
            fierceDamageDone = false;
            BlackRoseBoss.finishAttack(l2);
        }
    }

    private static void updateBlackKame(c_0 c_02, c_0 c_03, long l2) {
        long l3 = l2 - stateAt;
        c_02.var_int_p = controlledX;
        c_02.var_int_q = stableGroundY;
        if (!kameDamageDone && l3 >= 1010L) {
            int n2 = c_03.var_int_p - controlledX;
            boolean bl2 = c_02.var_int_x > 0 ? n2 >= 0 : n2 <= 0;
            int n3 = c_03.var_int_q - stableGroundY;
            if (n3 < 0) {
                n3 = -n3;
            }
            if (bl2 && BlackRoseBoss.abs(n2) <= 650 && n3 <= 110) {
                BlackRoseBoss.doDamage(c_03, 1L);
            }
            kameDamageDone = true;
        }
        if (l3 >= 1485L) {
            kameDamageDone = false;
            BlackRoseBoss.finishAttack(l2);
        }
    }

    private static void updateAir(c_0 c_02, c_0 c_03, long l2) {
        long l3;
        int n2;
        long l4 = l2 - stateAt;
        int n3 = c_03.var_int_p - controlledX;
        int n4 = BlackRoseBoss.abs(n3);
        int n5 = c_02.var_int_x = n3 >= 0 ? 1 : -1;
        if (state == 8) {
            int n6 = l4 < 260L ? (int)(l4 * 60L / 260L) : 60;
            c_02.var_int_q = stableGroundY - n6;
            if (l4 >= 360L) {
                BlackRoseBoss.setState(9, l2);
                damageDone = false;
            }
            return;
        }
        if (state == 12) {
            c_02.var_int_q = stableGroundY;
            if (l4 >= 220L) {
                BlackRoseBoss.finishAttack(l2);
            }
            return;
        }
        int n7 = n2 = state == 11 ? 55 : 60;
        if (state == 11 && l4 > 300L && (n2 = 55 - (int)((l3 = l4 - 300L) * 45L / 180L)) < 10) {
            n2 = 10;
        }
        c_02.var_int_q = stableGroundY - n2;
        if (n4 > 40) {
            int n8 = n4 - 40;
            if (n8 > 3) {
                n8 = 3;
            }
            c_02.var_int_p = controlledX += n3 > 0 ? n8 : -n8;
        }
        long l5 = state == 9 ? 165L : (l3 = state == 10 ? 165L : 260L);
        if (!damageDone && l4 >= l3) {
            damageDone = true;
            if (BlackRoseBoss.abs(c_03.var_int_p - controlledX) <= 64) {
                BlackRoseBoss.doDamage(c_03, 1L);
            }
        }
        if (state == 9 && l4 >= 350L) {
            BlackRoseBoss.setState(10, l2);
            damageDone = false;
        } else if (state == 10 && l4 >= 330L) {
            BlackRoseBoss.setState(11, l2);
            damageDone = false;
        } else if (state == 11 && l4 >= 500L) {
            stableGroundY = BlackRoseBoss.findGroundBelow(controlledX, stableGroundY);
            BlackRoseBoss.setState(12, l2);
            damageDone = false;
            c_02.var_int_q = stableGroundY;
        }
    }

    private static void updateAttack(c_0 c_02, c_0 c_03, long l2) {
        int n2 = c_03.var_int_p - controlledX;
        int n3 = BlackRoseBoss.abs(n2);
        c_02.var_int_x = n2 >= 0 ? 1 : -1;
        long l3 = l2 - stateAt;
        int n4 = 34;
        if (n3 > n4) {
            int n5 = n3 - n4;
            if (n5 > 4) {
                n5 = 4;
            }
            c_02.var_int_p = controlledX += n2 > 0 ? n5 : -n5;
        }
        long l4 = state == 2 ? 170L : (state == 3 ? 190L : (state == 4 ? 360L : (state == 5 ? 170L : 280L)));
        if (!damageDone && l3 >= l4) {
            damageDone = true;
            int n6 = BlackRoseBoss.abs(c_03.var_int_p - controlledX);
            if (n6 <= 64) {
                BlackRoseBoss.doDamage(c_03, 1L);
            }
        }
        if (state == 2 && l3 >= 360L) {
            BlackRoseBoss.setState(3, l2);
            damageDone = false;
        } else if (state == 3 && l3 >= 400L) {
            BlackRoseBoss.setState(4, l2);
            damageDone = false;
        } else if (state == 4 && l3 >= 650L) {
            BlackRoseBoss.finishAttack(l2);
        } else if (state == 5 && l3 >= 310L) {
            BlackRoseBoss.finishAttack(l2);
        } else if (state == 6 && l3 >= 455L) {
            BlackRoseBoss.finishAttack(l2);
        }
    }

    private static void finishAttack(long l2) {
        long l3;
        switch (state) {
            case 2: 
            case 3: 
            case 4: {
                l3 = 300L;
                break;
            }
            case 5: {
                l3 = 350L;
                break;
            }
            case 6: {
                l3 = 450L;
                break;
            }
            case 9: 
            case 10: 
            case 11: {
                l3 = 350L;
                break;
            }
            case 18: {
                l3 = 650L;
                break;
            }
            case 19: {
                l3 = 700L;
                break;
            }
            case 20: {
                l3 = 1000L;
                break;
            }
            case 21: {
                l3 = 1100L;
                break;
            }
            case 22: {
                l3 = 1200L;
                break;
            }
            case 23: {
                l3 = 2200L;
                break;
            }
            default: {
                l3 = 500L;
            }
        }
        nextAttackAt = l2 + l3;
        BlackRoseBoss.setState(0, l2);
        damageDone = false;
    }

    private static void doDamage(c_0 c_02, long l2) {
        if (c_02 == null) {
            return;
        }
        long l3 = c_02.var_long_d;
        long l4 = l2;
        if (l3 > 0L) {
            int n2;
            switch (state) {
                case 2: {
                    n2 = 120;
                    break;
                }
                case 3: {
                    n2 = 150;
                    break;
                }
                case 4: {
                    n2 = 200;
                    break;
                }
                case 5: {
                    n2 = 240;
                    break;
                }
                case 6: {
                    n2 = 320;
                    break;
                }
                case 9: {
                    n2 = 140;
                    break;
                }
                case 10: {
                    n2 = 160;
                    break;
                }
                case 11: {
                    n2 = 220;
                    break;
                }
                case 18: {
                    n2 = 280;
                    break;
                }
                case 19: {
                    n2 = 550;
                    break;
                }
                case 20: {
                    n2 = 800;
                    break;
                }
                case 21: {
                    n2 = 700;
                    break;
                }
                case 22: {
                    n2 = 270;
                    break;
                }
                case 23: {
                    n2 = 400;
                    break;
                }
                case 24: {
                    n2 = 180;
                    break;
                }
                default: {
                    n2 = 100;
                }
            }
            l4 = l3 / 10000L * (long)n2 + l3 % 10000L * (long)n2 / 10000L;
            if (l4 < 1L) {
                l4 = 1L;
            }
        }
        try {
            long l5 = RoseReflection.hp(c_02);
            c_02.a(RoseDamageFix.roseDamage(), 0L, false, false);
            RoseReflection.after(c_02, l5);
        }
        catch (Throwable throwable) {
            try {
                c_02.var_long_c -= l4;
                if (c_02.var_long_c < 0L) {
                    c_02.var_long_c = 0L;
                }
                if (c_02.var_long_c == 0L) {
                    c_02.y();
                }
            }
            catch (Throwable throwable2) {
                // empty catch block
            }
        }
    }

    private static boolean isAttackState(int n2) {
        return n2 == 2 || n2 == 3 || n2 == 4 || n2 == 5 || n2 == 6;
    }

    private static boolean isAirState(int n2) {
        return n2 == 8 || n2 == 9 || n2 == 10 || n2 == 11 || n2 == 25;
    }

    private static boolean isChargeState(int n2) {
        return n2 == 14 || n2 == 15 || n2 == 16 || n2 == 17;
    }

    private static void setState(int n2, long l2) {
        state = n2;
        stateAt = l2;
    }

    private static String stateName() {
        switch (state) {
            case 0: {
                return "IDLE";
            }
            case 1: {
                return "CHASE/DASH";
            }
            case 2: {
                return "A1";
            }
            case 3: {
                return "A2";
            }
            case 4: {
                return "A3";
            }
            case 5: {
                return "MED";
            }
            case 6: {
                return "HEAVY";
            }
            case 7: {
                return "HIT-SAME-BODY";
            }
            case 8: {
                return "PREP-FLY";
            }
            case 9: {
                return "AIR1";
            }
            case 10: {
                return "AIR2";
            }
            case 11: {
                return "AIR3";
            }
            case 12: {
                return "LAND";
            }
            case 13: {
                return "TP";
            }
            case 14: {
                return "CHG1";
            }
            case 15: {
                return "CHG2";
            }
            case 16: {
                return "CHG3";
            }
            case 17: {
                return "SPARK";
            }
            case 18: {
                return "SLICER";
            }
            case 19: {
                return "KICK";
            }
            case 20: {
                return "KAME";
            }
            case 21: {
                return "HOLY";
            }
            case 22: {
                return "DANCE";
            }
            case 23: {
                return "ULT";
            }
            case 24: {
                return "DRAGON-RUSH";
            }
            case 25: {
                return "LAUNCH>PREP-FLY";
            }
        }
        return "UNKNOWN";
    }

    private static void paintIdle(Graphics graphics, c_0 c_02, long l2, int n2) {
        int n3 = (int)(l2 / 135L % (long)IDLE.length);
        BlackRoseBoss.draw(graphics, idleImage, IDLE[n3], c_02.var_int_p, n2, c_02.var_int_x, true);
    }

    private static void paintHit(Graphics graphics, c_0 c_02, int n2) {
        if (hitAir) {
            if (hitAlt && airHit1Image != null) {
                BlackRoseBoss.draw(graphics, airHit1Image, AIR_HIT1[0], c_02.var_int_p, n2, c_02.var_int_x, true);
            } else if (airHit2Image != null) {
                BlackRoseBoss.draw(graphics, airHit2Image, AIR_HIT2[0], c_02.var_int_p, n2, c_02.var_int_x, true);
            } else {
                BlackRoseBoss.paintIdle(graphics, c_02, ServerGameClock.nowMillis(), n2);
            }
        } else if (hitAlt && hit1Image != null) {
            BlackRoseBoss.draw(graphics, hit1Image, HIT1[0], c_02.var_int_p, n2, c_02.var_int_x, true);
        } else if (hit2Image != null) {
            BlackRoseBoss.draw(graphics, hit2Image, HIT2[0], c_02.var_int_p, n2, c_02.var_int_x, true);
        } else {
            BlackRoseBoss.paintIdle(graphics, c_02, ServerGameClock.nowMillis(), n2);
        }
    }

    private static void paintAttack(Graphics graphics, c_0 c_02, long l2, int n2) {
        long l3 = l2 - stateAt;
        if (state == 2 && atk1Image != null) {
            int n3 = l3 < 100L ? 0 : (l3 < 230L ? 1 : 2);
            BlackRoseBoss.draw(graphics, atk1Image, ATK1[n3], c_02.var_int_p, n2, c_02.var_int_x, true);
        } else if (state == 3 && atk2Image != null) {
            int n4 = l3 < 95L ? 0 : (l3 < 255L ? 1 : 2);
            BlackRoseBoss.draw(graphics, atk2Image, ATK2[n4], c_02.var_int_p, n2, c_02.var_int_x, true);
        } else if (state == 4 && atk3Image != null) {
            int n5 = (int)(l3 / 80L);
            if (n5 < 0) {
                n5 = 0;
            }
            if (n5 >= ATK3.length) {
                n5 = ATK3.length - 1;
            }
            BlackRoseBoss.draw(graphics, atk3Image, ATK3[n5], c_02.var_int_p, n2, c_02.var_int_x, true);
        } else if (state == 5 && mediumImage != null) {
            int n6 = l3 < 60L ? 0 : (l3 < 178L ? 1 : (l3 < 238L ? 2 : 3));
            BlackRoseBoss.draw(graphics, mediumImage, MEDIUM[n6], c_02.var_int_p, n2, c_02.var_int_x, true);
        } else if (state == 6 && heavyImage != null) {
            int n7 = l3 < 56L ? 0 : (l3 < 112L ? 1 : (l3 < 168L ? 2 : (l3 < 336L ? 3 : (l3 < 392L ? 4 : 5))));
            BlackRoseBoss.draw(graphics, heavyImage, HEAVY[n7], c_02.var_int_p, n2, c_02.var_int_x, true);
        } else {
            BlackRoseBoss.paintIdle(graphics, c_02, l2, n2);
        }
    }

    private static void paintAir(Graphics graphics, c_0 c_02, long l2, int n2) {
        long l3 = l2 - stateAt;
        if (state == 8 && jumpImage != null) {
            int n3 = l3 < 145L ? 0 : (l3 < 225L ? 1 : (l3 < 295L ? 2 : 3));
            BlackRoseBoss.draw(graphics, jumpImage, JUMP[n3], c_02.var_int_p, n2, c_02.var_int_x, true);
        } else if (state == 9 && airLightImage != null) {
            int n4 = (int)(l3 / 58L);
            if (n4 >= AIR_LIGHT.length) {
                n4 = AIR_LIGHT.length - 1;
            }
            BlackRoseBoss.draw(graphics, airLightImage, AIR_LIGHT[n4], c_02.var_int_p, n2, c_02.var_int_x, true);
        } else if (state == 10 && airMediumImage != null) {
            int n5 = (int)(l3 / 66L);
            if (n5 >= AIR_MEDIUM.length) {
                n5 = AIR_MEDIUM.length - 1;
            }
            BlackRoseBoss.draw(graphics, airMediumImage, AIR_MEDIUM[n5], c_02.var_int_p, n2, c_02.var_int_x, true);
        } else if (state == 11 && airHeavyImage != null) {
            int n6 = (int)(l3 / 62L);
            if (n6 >= AIR_HEAVY.length) {
                n6 = AIR_HEAVY.length - 1;
            }
            BlackRoseBoss.draw(graphics, airHeavyImage, AIR_HEAVY[n6], c_02.var_int_p, n2, c_02.var_int_x, true);
        } else if (state == 12 && landImage != null) {
            int n7 = l3 < 105L ? 0 : 1;
            BlackRoseBoss.draw(graphics, landImage, LAND[n7], c_02.var_int_p, n2, c_02.var_int_x, true);
        } else {
            BlackRoseBoss.paintIdle(graphics, c_02, l2, n2);
        }
    }

    private static void paintTeleport(Graphics graphics, c_0 c_02, long l2, int n2) {
        if (teleportImage == null) {
            BlackRoseBoss.paintIdle(graphics, c_02, l2, n2);
            return;
        }
        long l3 = l2 - stateAt;
        int n3 = (int)(l3 / 55L);
        if (n3 < 0) {
            n3 = 0;
        }
        if (n3 >= TELEPORT.length) {
            n3 = TELEPORT.length - 1;
        }
        BlackRoseBoss.draw(graphics, teleportImage, TELEPORT[n3], c_02.var_int_p, n2, c_02.var_int_x, true);
    }

    private static void paintCharge(Graphics graphics, c_0 c_02, long l2, int n2) {
        int n3;
        long l3 = l2 - stateAt;
        if (state == 14 && aura1Image != null) {
            n3 = (int)(l2 / 59L % (long)AURA1.length);
            BlackRoseBoss.draw(graphics, aura1Image, AURA1[n3], c_02.var_int_p, n2, c_02.var_int_x, false);
        } else if (state == 15 && aura2Image != null) {
            n3 = (int)(l2 / 67L % (long)AURA2.length);
            BlackRoseBoss.draw(graphics, aura2Image, AURA2[n3], c_02.var_int_p, n2, c_02.var_int_x, false);
        } else if ((state == 16 || state == 17) && aura3Image != null) {
            n3 = (int)(l2 / 63L % (long)AURA3.length);
            BlackRoseBoss.draw(graphics, aura3Image, AURA3[n3], c_02.var_int_p, n2, c_02.var_int_x, false);
        }
        if (state == 14 && charge1Image != null) {
            n3 = l3 < 120L ? 0 : 1;
            BlackRoseBoss.draw(graphics, charge1Image, CHARGE1[n3], c_02.var_int_p, n2, c_02.var_int_x, false);
        } else if (state == 15 && charge2Image != null) {
            n3 = (int)(l3 / 59L % (long)CHARGE2.length);
            BlackRoseBoss.draw(graphics, charge2Image, CHARGE2[n3], c_02.var_int_p, n2, c_02.var_int_x, false);
        } else if (state == 16 && charge3Image != null) {
            n3 = l3 < 130L ? 0 : 1;
            BlackRoseBoss.draw(graphics, charge3Image, CHARGE3[n3], c_02.var_int_p, n2, c_02.var_int_x, false);
        } else if (state == 17 && sparkingImage != null) {
            n3 = (int)(l3 / 78L);
            if (n3 < 0) {
                n3 = 0;
            }
            if (n3 >= SPARKING.length) {
                n3 = SPARKING.length - 1;
            }
            BlackRoseBoss.draw(graphics, sparkingImage, SPARKING[n3], c_02.var_int_p, n2, c_02.var_int_x, false);
        } else {
            BlackRoseBoss.paintIdle(graphics, c_02, l2, n2);
        }
    }

    private static void paintGodSlicer(Graphics graphics, c_0 c_02, long l2, int n2) {
        long l3;
        int n3;
        long l4 = l2 - stateAt;
        if (l4 < 250L && godPt1Image != null) {
            int n4 = (int)(l4 / 50L);
            if (n4 < 0) {
                n4 = 0;
            }
            if (n4 >= GOD_PT1.length) {
                n4 = GOD_PT1.length - 1;
            }
            BlackRoseBoss.draw(graphics, godPt1Image, GOD_PT1[n4], c_02.var_int_p, n2, c_02.var_int_x, false);
        } else if (l4 < 717L && godPt2Image != null) {
            long l5 = l4 - 250L;
            n3 = l5 < 67L ? 0 : (l5 < 400L ? 1 : 2);
            BlackRoseBoss.draw(graphics, godPt2Image, GOD_PT2[n3], c_02.var_int_p, n2, c_02.var_int_x, false);
        } else if (godFinalImage != null) {
            long l6 = l4 - 717L;
            n3 = l6 < 59L ? 0 : (l6 < 177L ? 1 : (l6 < 236L ? 2 : (l6 < 295L ? 3 : 4)));
            BlackRoseBoss.draw(graphics, godFinalImage, GOD_FINAL[n3], c_02.var_int_p, n2, c_02.var_int_x, false);
        } else {
            BlackRoseBoss.paintIdle(graphics, c_02, l2, n2);
        }
        if (hitSwordImage != null && godHitFxAt > 0L && (l3 = l2 - godHitFxAt) >= 0L && l3 < 336L) {
            n3 = (int)(l3 / 56L);
            if (n3 >= HIT_SWORD.length) {
                n3 = HIT_SWORD.length - 1;
            }
            BlackRoseBoss.draw(graphics, hitSwordImage, HIT_SWORD[n3], godHitFxX, godHitFxY, godHitFxDir, false);
        }
    }

    private static void paintFierceKick(Graphics graphics, c_0 c_02, long l2, int n2) {
        long l3;
        long l4 = l2 - stateAt;
        if (fierceKickImage != null) {
            int n3 = l4 < 133L ? 0 : (l4 < 200L ? 1 : (l4 < 267L ? 2 : (l4 < 334L ? 3 : (l4 < 401L ? 4 : 5))));
            BlackRoseBoss.draw(graphics, fierceKickImage, FIERCE_KICK[n3], c_02.var_int_p, n2, c_02.var_int_x, false);
        } else {
            BlackRoseBoss.paintIdle(graphics, c_02, l2, n2);
        }
        if (extremeRoseImage != null && fierceImpactAt > 0L && (l3 = l2 - fierceImpactAt) >= 0L && l3 < 280L) {
            int n4 = (int)(l3 / 67L);
            if (n4 < 0) {
                n4 = 0;
            }
            if (n4 >= EXTREME_ROSE.length) {
                n4 = EXTREME_ROSE.length - 1;
            }
            BlackRoseBoss.draw(graphics, extremeRoseImage, EXTREME_ROSE[n4], fierceImpactX, fierceImpactY, fierceImpactDir, false);
        }
    }

    private static void paintBlackKame(Graphics graphics, c_0 c_02, long l2, int n2) {
        Image image;
        long l3 = l2 - stateAt;
        if (l3 < 952L) {
            int n3;
            Image image2;
            int n4 = (int)(l3 / 56L);
            if (n4 < 0) {
                n4 = 0;
            }
            if (n4 > 16) {
                n4 = 16;
            }
            if ((image2 = (n3 = n4 < 15 ? n4 : n4 + 2) != 0 && n3 != 1 && n3 != 2 && n3 != 3 && n3 != 4 && n3 != 7 && n3 != 11 && n3 != 13 && n3 != 14 ? blackKamePt2Image : blackKamePt1Image) == null) {
                BlackRoseBoss.paintIdle(graphics, c_02, l2, n2);
                return;
            }
            BlackRoseBoss.draw(graphics, image2, BLACK_KAME_PT1[n3], c_02.var_int_p, n2, c_02.var_int_x, false);
            return;
        }
        if (l3 < 1306L) {
            int n5 = (int)((l3 - 952L) / 59L);
            if (n5 < 0) {
                n5 = 0;
            }
            if (n5 > 5) {
                n5 = 5;
            }
            int n6 = n5 & 1;
            Image image3 = blackKamePt2Image;
            if (image3 == null) {
                BlackRoseBoss.paintIdle(graphics, c_02, l2, n2);
                return;
            }
            BlackRoseBoss.draw(graphics, image3, BLACK_KAME_PT2[n6], c_02.var_int_p, n2, c_02.var_int_x, false);
            return;
        }
        int n7 = (int)((l3 - 1306L) / 59L);
        if (n7 < 0) {
            n7 = 0;
        }
        if (n7 >= BLACK_KAME_FINAL.length) {
            n7 = BLACK_KAME_FINAL.length - 1;
        }
        if ((image = n7 == 2 ? blackKamePt1Image : blackKamePt2Image) == null) {
            BlackRoseBoss.paintIdle(graphics, c_02, l2, n2);
            return;
        }
        BlackRoseBoss.draw(graphics, image, BLACK_KAME_FINAL[n7], c_02.var_int_p, n2, c_02.var_int_x, false);
    }

    private static int findGroundBelow(int n2, int n3) {
        try {
            int n4;
            int n5;
            int n6;
            int n7;
            int n8 = ba.aA;
            if (n8 <= 0) {
                n8 = 24;
            }
            if (BlackRoseBoss.isGroundSolid(n2, n7 = n3 + 3)) {
                int n9 = BlackRoseBoss.topOfSolidColumn(n2, n7, n8);
                return n9;
            }
            int n10 = n8 * 7;
            for (n6 = 2; n6 <= n10 && (n5 = n3 - n6) >= 1; n6 += 2) {
                if (!BlackRoseBoss.isGroundSolid(n2, n5) || (n4 = BlackRoseBoss.topOfSolidColumn(n2, n5, n8)) > n3 + 2) continue;
                return n4;
            }
            n6 = n3 + n8 * 12;
            if (ba.pN > 0 && n6 > ba.pN - 1) {
                n6 = ba.pN - 1;
            }
            for (n5 = n3 + 4; n5 <= n6; n5 += 2) {
                if (!BlackRoseBoss.isGroundSolid(n2, n5)) continue;
                n4 = BlackRoseBoss.topOfSolidColumn(n2, n5, n8);
                int n11 = n4 - n3;
                if (n11 > 10) {
                    return n3 + 10;
                }
                return n4;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n3;
    }

    private static boolean isGroundSolid(int n2, int n3) {
        try {
            return (ba.h(n2, n3) & 2) == 2;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int topOfSolidColumn(int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7;
        int n8 = n3;
        for (n7 = 0; n7 < 16 && (n6 = n8 - n4) >= 1 && BlackRoseBoss.isGroundSolid(n2, n6); ++n7) {
            n8 = n6;
        }
        n7 = n8;
        for (n6 = 0; n6 < n4 + 4 && (n5 = n7 - 2) >= 1 && BlackRoseBoss.isGroundSolid(n2, n5); n6 += 2) {
            n7 = n5;
        }
        try {
            return ba.o(n7);
        }
        catch (Throwable throwable) {
            return n7;
        }
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static void loadImages() {
        if (imageTried) {
            return;
        }
        imageTried = true;
        try {
            idleImage = Image.createImage((String)IDLE_PATH);
        }
        catch (Throwable throwable) {
            idleImage = null;
        }
        try {
            dashImage = Image.createImage((String)DASH_PATH);
        }
        catch (Throwable throwable) {
            dashImage = null;
        }
        try {
            hit1Image = Image.createImage((String)HIT1_PATH);
        }
        catch (Throwable throwable) {
            hit1Image = null;
        }
        try {
            hit2Image = Image.createImage((String)HIT2_PATH);
        }
        catch (Throwable throwable) {
            hit2Image = null;
        }
        try {
            atk1Image = Image.createImage((String)ATK1_PATH);
        }
        catch (Throwable throwable) {
            atk1Image = null;
        }
        try {
            atk2Image = Image.createImage((String)ATK2_PATH);
        }
        catch (Throwable throwable) {
            atk2Image = null;
        }
        try {
            atk3Image = Image.createImage((String)ATK3_PATH);
        }
        catch (Throwable throwable) {
            atk3Image = null;
        }
        try {
            mediumImage = Image.createImage((String)MEDIUM_PATH);
        }
        catch (Throwable throwable) {
            mediumImage = null;
        }
        try {
            heavyImage = Image.createImage((String)HEAVY_PATH);
        }
        catch (Throwable throwable) {
            heavyImage = null;
        }
        try {
            jumpImage = Image.createImage((String)JUMP_PATH);
        }
        catch (Throwable throwable) {
            jumpImage = null;
        }
        try {
            landImage = Image.createImage((String)LAND_PATH);
        }
        catch (Throwable throwable) {
            landImage = null;
        }
        try {
            teleportImage = Image.createImage((String)TELEPORT_PATH);
        }
        catch (Throwable throwable) {
            teleportImage = null;
        }
        try {
            airLightImage = Image.createImage((String)AIR_LIGHT_PATH);
        }
        catch (Throwable throwable) {
            airLightImage = null;
        }
        try {
            airMediumImage = Image.createImage((String)AIR_MEDIUM_PATH);
        }
        catch (Throwable throwable) {
            airMediumImage = null;
        }
        try {
            airHeavyImage = Image.createImage((String)AIR_HEAVY_PATH);
        }
        catch (Throwable throwable) {
            airHeavyImage = null;
        }
        try {
            airHit1Image = Image.createImage((String)AIR_HIT1_PATH);
        }
        catch (Throwable throwable) {
            airHit1Image = null;
        }
        try {
            airHit2Image = Image.createImage((String)AIR_HIT2_PATH);
        }
        catch (Throwable throwable) {
            airHit2Image = null;
        }
        try {
            charge1Image = Image.createImage((String)CHARGE1_PATH);
        }
        catch (Throwable throwable) {
            charge1Image = null;
        }
        try {
            charge2Image = Image.createImage((String)CHARGE2_PATH);
        }
        catch (Throwable throwable) {
            charge2Image = null;
        }
        try {
            charge3Image = Image.createImage((String)CHARGE3_PATH);
        }
        catch (Throwable throwable) {
            charge3Image = null;
        }
        try {
            sparkingImage = Image.createImage((String)SPARKING_PATH);
        }
        catch (Throwable throwable) {
            sparkingImage = null;
        }
        try {
            aura1Image = Image.createImage((String)AURA1_PATH);
        }
        catch (Throwable throwable) {
            aura1Image = null;
        }
        try {
            aura2Image = Image.createImage((String)AURA2_PATH);
        }
        catch (Throwable throwable) {
            aura2Image = null;
        }
        try {
            aura3Image = Image.createImage((String)AURA3_PATH);
        }
        catch (Throwable throwable) {
            aura3Image = null;
        }
        try {
            godPt1Image = Image.createImage((String)GOD_PT1_PATH);
        }
        catch (Throwable throwable) {
            godPt1Image = null;
        }
        try {
            godPt2Image = Image.createImage((String)GOD_PT2_PATH);
        }
        catch (Throwable throwable) {
            godPt2Image = null;
        }
        try {
            godFinalImage = Image.createImage((String)GOD_FINAL_PATH);
        }
        catch (Throwable throwable) {
            godFinalImage = null;
        }
        try {
            hitSwordImage = Image.createImage((String)HIT_SWORD_PATH);
        }
        catch (Throwable throwable) {
            hitSwordImage = null;
        }
        try {
            fierceKickImage = Image.createImage((String)FIERCE_KICK_PATH);
        }
        catch (Throwable throwable) {
            fierceKickImage = null;
        }
        try {
            extremeRoseImage = Image.createImage((String)EXTREME_ROSE_PATH);
        }
        catch (Throwable throwable) {
            extremeRoseImage = null;
        }
        try {
            blackKamePt1Image = Image.createImage((String)BLACK_KAME_PT1_PATH);
        }
        catch (Throwable throwable) {
            blackKamePt1Image = null;
        }
        try {
            blackKamePt2Image = Image.createImage((String)BLACK_KAME_PT2_PATH);
        }
        catch (Throwable throwable) {
            blackKamePt2Image = null;
        }
        try {
            blackKameFinalImage = Image.createImage((String)BLACK_KAME_FINAL_PATH);
        }
        catch (Throwable throwable) {
            blackKameFinalImage = null;
        }
    }

    private static void draw(Graphics graphics, Image image, int[] nArray, int n2, int n3, int n4, boolean bl2) {
        int n5;
        if (graphics == null || image == null || nArray == null) {
            return;
        }
        int n6 = nArray[0];
        int n7 = nArray[1];
        int n8 = nArray[2];
        int n9 = nArray[3];
        int n10 = nArray[4] * n8 / 10000;
        int n11 = bl2 ? n9 : nArray[5] * n9 / 10000;
        int n12 = n2;
        int n13 = n3;
        int n14 = 0;
        if (n4 < 0) {
            n14 = 2;
            n5 = n12 - (n8 - n10);
        } else {
            n5 = n12 - n10;
        }
        int n15 = n13 - n11;
        graphics.drawRegion(image, n6, n7, n8, n9, n14, n5, n15, 20);
    }

    static {
        state = 0;
        HOLY_PT1 = new int[][]{{787, 176, 31, 48, 5161, 10000}, {729, 176, 56, 51, 4821, 9608}, {35, 444, 31, 54, 4839, 10185}, {711, 444, 31, 54, 4839, 10185}, {107, 448, 31, 54, 4516, 10185}, {593, 293, 39, 54, 3590, 10185}, {696, 440, 26, 58, 5000, 10172}, {847, 487, 27, 58, 4815, 10172}, {847, 487, 27, 58, 4815, 10172}};
        HOLY_FINAL = new int[][]{{42, 384, 32, 58, 3750, 10000}, {976, 1, 36, 97, 4444, 8763}, {42, 384, 32, 58, 3750, 10000}, {126, 388, 32, 58, 3750, 10000}, {126, 388, 32, 58, 3750, 10000}};
        HOLY_ZAMASU = new int[][]{{222, 56, 31, 52, 4194, 9808}, {1, 100, 31, 51, 4194, 10196}, {117, 1, 37, 52, 5135, 10000}, {38, 1, 40, 52, 5500, 10000}, {156, 1, 31, 57, 5161, 10000}, {189, 1, 31, 57, 5161, 10000}, {80, 1, 35, 55, 3143, 10000}, {1, 1, 35, 97, 3143, 8660}, {222, 1, 33, 53, 3030, 10189}, {103, 107, 31, 48, 5161, 10208}, {194, 110, 28, 45, 5000, 10444}};
        HOLY_PROJECTILE = new int[][]{{0, 0, 98, 95, 4694, 5158}, {98, 0, 106, 103, 5377, 5340}, {204, 0, 108, 115, 5278, 5391}};
        HOLY_AURA_BLACK = new int[][]{{1, 651, 87, 103, 5172, 8447}, {343, 636, 86, 108, 5581, 8333}, {544, 722, 85, 104, 5412, 8365}};
        HOLY_AURA_ZAMASU = new int[][]{{727, 717, 87, 103, 5172, 8447}, {105, 648, 86, 108, 5581, 8333}, {631, 722, 85, 104, 5412, 8365}};
        GSD_PT1 = new int[][]{{197, 402, 26, 50, 3846, 11000}, {206, 61, 60, 60, 4833, 9167}, {43, 326, 37, 56, 6216, 10000}, {857, 344, 35, 56, 6571, 10000}, {789, 347, 35, 56, 6571, 10000}, {711, 390, 35, 52, 4571, 10000}, {711, 390, 35, 52, 4571, 10000}, {465, 117, 60, 55, 2667, 9818}, {126, 123, 56, 55, 2857, 9818}, {984, 379, 32, 59, 4688, 9831}, {231, 186, 57, 49, 6667, 10408}, {559, 229, 53, 49, 6415, 10408}, {55, 228, 54, 49, 6481, 10408}, {55, 228, 54, 49, 6481, 10408}};
        GSD_FINAL = new int[][]{{145, 330, 37, 56, 3784, 9821}, {825, 153, 41, 71, 3415, 10141}, {552, 280, 39, 59, 4872, 9153}, {787, 226, 46, 58, 1957, 9483}, {773, 286, 41, 53, 2195, 10377}, {969, 915, 49, 100, 3469, 8900}, {271, 678, 42, 95, 2381, 8737}, {339, 280, 42, 55, 2381, 10182}};
        ULT_PT1 = new int[][]{{634, 305, 36, 58, 6389, 10000, 1}, {633, 55, 61, 64, 5082, 9062, 1}, {296, 165, 50, 58, 7400, 10000, 1}, {899, 435, 29, 58, 4828, 10000, 1}, {553, 437, 29, 58, 4828, 10000, 1}, {329, 403, 30, 58, 4667, 10000, 1}, {147, 885, 28, 58, 4643, 10000, 0}, {76, 438, 29, 58, 4828, 10000, 1}, {983, 221, 40, 50, 2750, 10400, 1}, {898, 55, 64, 61, 5625, 9344, 1}, {268, 61, 55, 63, 6545, 9048, 1}, {90, 885, 55, 98, 6545, 9184, 0}, {761, 914, 55, 93, 6545, 8817, 0}, {895, 118, 55, 60, 6545, 9500, 1}, {839, 89, 54, 62, 6296, 10000, 1}, {774, 1, 74, 54, 8243, 10000, 1}, {818, 972, 92, 51, 7065, 9608, 0}, {818, 915, 93, 55, 6989, 8909, 0}, {328, 1, 83, 53, 7831, 10000, 1}, {328, 1, 83, 53, 7831, 10000, 1}};
        ULT_PT2 = new int[][]{{79, 1, 81, 58, 3580, 10000, 1}, {162, 1, 81, 58, 3580, 10000, 1}, {245, 1, 81, 58, 3580, 10000, 1}};
        ULT_FINAL = new int[][]{{527, 120, 40, 81, 3250, 9630, 1}, {633, 1, 79, 52, 5696, 10000, 1}, {438, 878, 116, 51, 6897, 10000, 0}, {613, 541, 109, 56, 7339, 9107, 0}, {630, 944, 97, 51, 8247, 10000, 0}, {630, 944, 97, 51, 8247, 10000, 0}};
        CLONE_A1 = new int[][]{{353, 685, 123, 60, 5041, 9833, 0}, {604, 696, 121, 58, 5041, 10172, 0}, {325, 226, 171, 92, 5029, 9130, 0}, {888, 183, 134, 86, 5075, 11279, 0}, {852, 540, 113, 92, 5044, 12391, 0}, {1, 635, 96, 87, 5000, 14598, 0}, {391, 132, 128, 92, 5000, 15435, 0}, {743, 415, 146, 86, 5000, 17558, 0}, {144, 226, 179, 92, 4972, 18261, 0}, {681, 183, 205, 86, 4976, 21047, 0}, {715, 89, 242, 92, 5000, 21739, 0}, {715, 1, 268, 86, 5000, 24767, 0}, {1, 1, 304, 92, 5000, 25217, 0}};
        CLONE_A2 = new int[][]{{557, 421, 169, 60, 4911, 9833, 0}, {648, 542, 167, 58, 4910, 10172, 0}, {180, 132, 209, 92, 4928, 8043, 0}, {776, 271, 171, 86, 4912, 6395, 0}, {590, 327, 151, 92, 4901, 4891, 0}, {1, 547, 113, 86, 4867, 3023, 0}, {648, 602, 93, 92, 4839, 1630, 0}, {529, 542, 117, 86, 4872, -465, 0}, {1, 346, 135, 92, 4148, -2065, 0}, {424, 327, 164, 86, 4207, -4302, 0}};
        CLONE_A3 = new int[][]{{353, 685, 123, 60, 4959, 9833, 0}, {604, 696, 121, 58, 4959, 10172, 0}, {252, 747, 141, 48, 4965, 11458, 0}, {526, 1, 187, 124, 4973, 5806, 0}, {526, 127, 153, 123, 4967, 7154, 0}, {144, 320, 115, 124, 4957, 8790, 0}, {891, 415, 97, 123, 4948, 10407, 0}, {1, 220, 141, 124, 4965, 12016, 0}, {1, 95, 177, 123, 4972, 13740, 0}, {307, 1, 217, 129, 4977, 14884, 0}, {743, 359, 243, 54, 4979, 38333, 0}};
        CLONE_A4 = new int[][]{{225, 590, 155, 60, 5032, 9833, 0}, {483, 630, 159, 53, 5031, 11132, 0}, {99, 652, 163, 48, 5031, 12292, 0}, {557, 503, 293, 37, 5017, 13514, 0}, {1, 446, 249, 35, 5020, 14286, 0}, {743, 671, 202, 37, 5000, 13514, 0}, {855, 762, 158, 35, 5000, 14286, 0}, {727, 710, 184, 37, 5000, 13514, 0}, {743, 634, 234, 35, 5000, 14286, 0}, {1, 500, 274, 45, 5000, 12000, 0}, {498, 271, 276, 54, 5000, 11111, 0}};
        CLONE_A5 = new int[][]{{225, 590, 155, 60, 5032, 9833, 0}, {483, 630, 159, 53, 5031, 11132, 0}, {99, 702, 151, 46, 5033, 12826, 0}, {261, 320, 161, 88, 5031, 10114, 0}, {412, 415, 143, 88, 5035, 9091, 0}, {277, 500, 125, 88, 5040, 8068, 0}, {116, 547, 107, 88, 5047, 6705, 0}, {264, 652, 87, 88, 5057, 5568, 0}, {395, 747, 65, 88, 5077, 4318, 0}, {959, 89, 53, 88, 5094, 3068, 0}, {947, 671, 76, 89, 5000, 1685, 0}, {382, 595, 99, 88, 4949, 341, 0}, {404, 505, 123, 88, 4959, -1023, 0}, {261, 410, 149, 88, 4966, -2500, 0}};
        CLONE_AF = new int[][]{{478, 744, 110, 60, 5000, 9833, 0}, {1, 750, 114, 53, 5000, 11132, 0}, {478, 685, 124, 57, 5000, 10351, 0}, {180, 95, 124, 30, 5242, 15667, 0}, {117, 750, 126, 43, 5238, 13256, 0}, {727, 749, 126, 50, 5238, 10800, 0}, {590, 756, 126, 39, 5238, 11026, 0}, {117, 795, 126, 38, 5238, 11316, 0}};
        CLONE_BASE = new int[][]{{1, 103, 76, 76, 5000, 9079, 0}, {103, 99, 88, 88, 5000, 8636, 0}, {103, 1, 96, 96, 4896, 8438, 0}, {1, 1, 100, 100, 5100, 8100, 0}};
        CINE_PT1 = new int[][]{{474, 81, 33, 501, 5152, 10000, 0}, {290, 1, 85, 501, 5059, 10000, 0}};
        CINE_PT2 = new int[][]{{1, 1, 95, 504, 5053, 10000, 0}, {98, 1, 95, 504, 5053, 10000, 0}, {195, 1, 93, 504, 5054, 10000, 0}};
        CINE_PT3 = new int[][]{{290, 1, 85, 501, 5059, 10000, 0}, {474, 81, 33, 501, 5152, 10000, 0}};
        ULT_AURA = new int[][]{{422, 798, 68, 97, 5000, 10000, 0}, {816, 797, 68, 98, 4853, 10000, 0}, {886, 797, 69, 96, 4783, 10000, 0}};
        HIT_SWORD = new int[][]{{692, 283, 44, 82, 5455, 4878, 0}, {498, 292, 67, 128, 5224, 5156, 1}, {952, 204, 70, 135, 5286, 5037, 1}, {923, 412, 79, 158, 4810, 5316, 0}, {923, 710, 78, 158, 4872, 5190, 0}, {574, 197, 69, 150, 4203, 5467, 1}};
        HIT_DEFAULT = new int[][]{{403, 283, 287, 221, 5401, 4163, 0}, {403, 1, 333, 280, 5105, 4286, 0}, {1, 1, 400, 318, 5150, 4434, 0}, {321, 101, 114, 143, 3860, 5524, 1}, {197, 1, 122, 154, 3770, 5519, 1}};
        BACKDROP = new int[][]{{0, 0, 1200, 700, 5000, 5000, 0}};
        FINAL_OVERLAY = new int[][]{{0, 0, 1200, 700, 5000, 5000, 0}};
        HUGE_SPIKE = new int[][]{{0, 0, 351, 144, 3590, 4688, 0}};
        FULLSCREEN_FINAL = new int[][]{{0, 0, 720, 430, 5000, 5000, 0}, {720, 0, 720, 430, 5000, 5000, 0}, {1440, 0, 720, 430, 5000, 5000, 0}, {2160, 0, 720, 430, 5000, 5000, 0}, {2880, 0, 720, 430, 5000, 5000, 0}, {3600, 0, 720, 430, 5000, 5000, 0}};
        BlackRoseBoss.initAdvancedArrays();
    }

    private static void paintSafeFallback(Graphics graphics, c_0 c_02) {
        try {
            if (graphics != null && c_02 != null && idleImage != null && IDLE != null && IDLE.length != 0) {
                BlackRoseBoss.draw(graphics, idleImage, IDLE[0], c_02.var_int_p, c_02.var_int_q, c_02.var_int_x, false);
            }
        }
        catch (Throwable throwable) {}
    }

    private static void ensureHolyImages() {
        if (holyAssistImage == null) {
            try {
                holyAssistImage = Image.createImage((String)"/x1/blackrose/holy_zamasu_assist.png");
            }
            catch (Throwable throwable) {
                holyAssistImage = null;
            }
        }
        if (holyProjectileImage == null) {
            try {
                holyProjectileImage = Image.createImage((String)"/x1/blackrose/holy_projectile.png");
            }
            catch (Throwable throwable) {
                holyProjectileImage = null;
            }
        }
        if (holyAuraImage == null) {
            try {
                holyAuraImage = Image.createImage((String)"/x1/blackrose/holy_aura.png");
            }
            catch (Throwable throwable) {
                holyAuraImage = null;
            }
        }
    }

    private static void updateHoly(c_0 c_02, c_0 c_03, long l2) {
        long l3 = l2 - stateAt;
        c_02.var_int_p = controlledX;
        c_02.var_int_q = stableGroundY;
        c_02.var_int_x = holyDir;
        if (!holyThrowInit && l3 >= 1534L) {
            holyProjTargetX = c_03.var_int_p;
            holyProjTargetY = c_03.var_int_q - 28;
            int n2 = BlackRoseBoss.abs(holyProjTargetX - holyProjStartX);
            int n3 = BlackRoseBoss.abs(holyProjTargetY - holyProjStartY);
            int n4 = n3 <= n2 ? n2 : n3;
            if ((n4 = n4 * 1000 / 1200) < 80) {
                n4 = 80;
            }
            holyFlightMs = n4;
            holyThrowInit = true;
        }
        if (!holyDamageDone && holyThrowInit && l3 >= 1534L + (long)holyFlightMs) {
            BlackRoseBoss.doDamage(c_03, 1L);
            holyDamageDone = true;
        }
        if (l3 >= 2720L) {
            holyDamageDone = false;
            holyThrowInit = false;
            BlackRoseBoss.finishAttack(l2);
        }
    }

    private static void paintHoly(Graphics graphics, c_0 c_02, long l2, int n2) {
        long l3;
        int n3;
        int n4;
        long l4;
        block12: {
            int n5;
            int n6;
            int n7;
            block14: {
                int n8;
                block13: {
                    BlackRoseBoss.ensureHolyImages();
                    l4 = l2 - stateAt;
                    n2 -= 55;
                    n4 = holyDir;
                    if (n4 == 0) {
                        n4 = 1;
                    }
                    if (l4 >= 118L && l4 < 2714L) {
                        int n9 = controlledX - n4 * 52;
                        if (holyAuraImage != null) {
                            int n10 = controlledX;
                            n3 = (int)((l4 - 118L) / 63L % 3L);
                            BlackRoseBoss.draw(graphics, holyAuraImage, HOLY_AURA_BLACK[n3], n10, n2, n4, false);
                            BlackRoseBoss.draw(graphics, holyAuraImage, HOLY_AURA_ZAMASU[n3], n9, n2, n4, false);
                            if (holyAssistImage != null) {
                                l3 = l4 - 118L;
                                n3 = l3 < 59L ? 0 : (l3 < 354L ? 1 : (l3 < 413L ? 2 : (l3 < 708L ? 3 : (l3 < 767L ? 4 : (l3 < 826L ? 5 : (l3 < 2301L ? 6 : (l3 < 2360L ? 7 : (l3 < 2478L ? 8 : (l3 < 2537L ? 9 : (l3 < 2596L ? 10 : 10))))))))));
                                BlackRoseBoss.draw(graphics, holyAssistImage, HOLY_ZAMASU[n3], n9, n2, n4, false);
                            }
                        }
                    }
                    if (l4 < 118L || holyProjectileImage == null) break block12;
                    n7 = (int)((l4 - 118L) / 67L % 3L);
                    if (l4 >= 1534L) break block13;
                    n6 = holyProjStartX;
                    n5 = holyProjStartY;
                    break block14;
                }
                if (!holyThrowInit || (l3 = l4 - 1534L) > (long)(n8 = holyFlightMs)) break block12;
                n6 = holyProjStartX + (int)((long)(holyProjTargetX - holyProjStartX) * l3 / (long)n8);
                n5 = holyProjStartY + (int)((long)(holyProjTargetY - holyProjStartY) * l3 / (long)n8);
            }
            BlackRoseBoss.draw(graphics, holyProjectileImage, HOLY_PROJECTILE[n7], n6, n5, n4, false);
        }
        if (l4 < 1534L) {
            n3 = l4 < 59L ? 0 : (l4 < 118L ? 1 : (l4 < 177L ? 2 : (l4 < 472L ? 3 : (l4 < 531L ? 4 : (l4 < 826L ? 5 : (l4 < 885L ? 6 : (l4 < 1475L ? 7 : (l4 < 1534L ? 8 : 8))))))));
            if (n3 < 2) {
                BlackRoseBoss.draw(graphics, blackKamePt1Image, HOLY_PT1[2], c_02.var_int_p, n2, n4, false);
            }
            if (n3 != 6) {
                BlackRoseBoss.draw(graphics, blackKamePt1Image, HOLY_PT1[n3], c_02.var_int_p, n2, n4, false);
            } else {
                BlackRoseBoss.draw(graphics, blackKamePt2Image, HOLY_PT1[n3], c_02.var_int_p, n2, n4, false);
            }
        } else {
            l3 = l4 - 1534L;
            n3 = l3 < 885L ? 0 : (l3 < 944L ? 1 : (l3 < 1003L ? 2 : (l3 < 1062L ? 3 : (l3 < 1121L ? 4 : 4))));
            BlackRoseBoss.draw(graphics, blackKamePt1Image, HOLY_FINAL[n3], c_02.var_int_p, n2, n4, false);
        }
    }

    private static void ensureDanceImages() {
        if (danceSheet0Image == null) {
            try {
                danceSheet0Image = Image.createImage((String)"/x1/blackrose/gokublackrose_inimigo-sheet0.png");
            }
            catch (Throwable throwable) {
                danceSheet0Image = null;
            }
        }
        if (danceSheet1Image == null) {
            try {
                danceSheet1Image = Image.createImage((String)"/x1/blackrose/gokublackrose_inimigo-sheet1.png");
            }
            catch (Throwable throwable) {
                danceSheet1Image = null;
            }
        }
    }

    private static void updateDance(c_0 c_02, c_0 c_03, long l2) {
        long l3 = l2 - stateAt;
        c_02.var_int_p = controlledX;
        c_02.var_int_q = stableGroundY;
        c_02.var_int_x = danceDir;
        if (danceHitStage < 1 && l3 >= 1072L) {
            BlackRoseBoss.doDamage(c_03, 1L);
            danceHitStage = 1;
        }
        if (danceHitStage < 2 && l3 >= 1541L) {
            BlackRoseBoss.doDamage(c_03, 1L);
            danceHitStage = 2;
        }
        if (danceHitStage < 3 && l3 >= 2345L) {
            BlackRoseBoss.doDamage(c_03, 1L);
            danceHitStage = 3;
        }
        if (l3 >= 2613L) {
            danceHitStage = 0;
            BlackRoseBoss.finishAttack(l2);
        }
    }

    private static void paintDance(Graphics graphics, c_0 c_02, long l2, int n2) {
        long l3 = l2 - stateAt;
        int n3 = danceDir;
        int n4 = controlledX;
        int n5 = stableGroundY;
        if (l3 < 2077L) {
            int n6 = l3 < 201L ? 0 : (l3 < 268L ? 1 : (l3 < 335L ? 2 : (l3 < 402L ? 3 : (l3 < 1072L ? 4 : (l3 < 1206L ? 5 : (l3 < 1273L ? 6 : (l3 < 1340L ? 7 : (l3 < 1407L ? 8 : (l3 < 1541L ? 9 : (l3 < 1608L ? 10 : (l3 < 1675L ? 11 : (l3 < 2010L ? 12 : (l3 < 2077L ? 13 : 13)))))))))))));
            BlackRoseBoss.draw(graphics, danceSheet1Image, GSD_PT1[n6], n4, n5, n3, false);
        } else {
            int n7 = l3 < 2144L ? 0 : (l3 < 2211L ? 1 : (l3 < 2278L ? 2 : (l3 < 2345L ? 3 : (l3 < 2412L ? 4 : (l3 < 2479L ? 5 : (l3 < 2546L ? 6 : (l3 < 2613L ? 7 : 7)))))));
            BlackRoseBoss.draw(graphics, n7 != 5 && n7 != 6 ? danceSheet1Image : danceSheet0Image, GSD_FINAL[n7], n4, n5, n3, false);
        }
    }

    private static void ensureCinematicImages() {
        if (cloneAttackImage == null) {
            try {
                cloneAttackImage = Image.createImage((String)"/x1/blackrose/gokublackrose_clones_attack_sprite-sheet0.png");
            }
            catch (Throwable throwable) {
                cloneAttackImage = null;
            }
        }
        if (cloneBaseImage == null) {
            try {
                cloneBaseImage = Image.createImage((String)"/x1/blackrose/gokublackrose_clones_sprite-sheet0.png");
            }
            catch (Throwable throwable) {
                cloneBaseImage = null;
            }
        }
        if (special2Image == null) {
            try {
                special2Image = Image.createImage((String)"/x1/blackrose/gokublackrose_special2_effect-sheet0.png");
            }
            catch (Throwable throwable) {
                special2Image = null;
            }
        }
        if (hit0Image == null) {
            try {
                hit0Image = Image.createImage((String)"/x1/blackrose/hit_sprite-sheet0.png");
            }
            catch (Throwable throwable) {
                hit0Image = null;
            }
        }
        if (hit1Image == null) {
            try {
                hit1Image = Image.createImage((String)"/x1/blackrose/hit_sprite-sheet1.png");
            }
            catch (Throwable throwable) {
                hit1Image = null;
            }
        }
        if (ultBackdropImage == null) {
            try {
                ultBackdropImage = Image.createImage((String)"/x1/blackrose/ultimate_backdrop.png");
            }
            catch (Throwable throwable) {
                ultBackdropImage = null;
            }
        }
        if (ultOverlayImage == null) {
            try {
                ultOverlayImage = Image.createImage((String)"/x1/blackrose/ultimate_final_overlay.png");
            }
            catch (Throwable throwable) {
                ultOverlayImage = null;
            }
        }
        if (ultSpikeImage == null) {
            try {
                ultSpikeImage = Image.createImage((String)"/x1/blackrose/ultimate_spike_huge.png");
            }
            catch (Throwable throwable) {
                ultSpikeImage = null;
            }
        }
        if (ultFullscreenImage == null) {
            try {
                ultFullscreenImage = Image.createImage((String)"/x1/blackrose/ultimate_fullscreen_final_strip.png");
            }
            catch (Throwable throwable) {
                ultFullscreenImage = null;
            }
        }
    }

    private static void updateCloneCinematic(c_0 c_02, c_0 c_03, long l2) {
        BlackRoseFinisherSupport.update(c_02, c_03, l2);
        long l3 = l2 - stateAt;
        ultTargetX = c_03.var_int_p;
        ultTargetY = c_03.var_int_q;
        c_02.var_int_p = controlledX;
        c_02.var_int_q = stableGroundY;
        c_02.var_int_x = ultDir;
        if (ultHitStage < 1 && l3 >= 3600L) {
            BlackRoseFinisherSupport.chip(c_03, 1L);
            ultHitStage = 1;
        }
        if (ultHitStage < 2 && l3 >= 4500L) {
            BlackRoseFinisherSupport.chip(c_03, 1L);
            ultHitStage = 2;
        }
        if (ultHitStage < 3 && l3 >= 5150L) {
            BlackRoseFinisherSupport.chip(c_03, 1L);
            ultHitStage = 3;
        }
        if (ultHitStage < 4 && l3 >= 5900L) {
            BlackRoseFinisherSupport.chip(c_03, 1L);
            ultHitStage = 4;
        }
        if (ultHitStage < 5 && l3 >= 6810L) {
            BlackRoseFinisherSupport.chip(c_03, 1L);
            ultHitStage = 5;
        }
        if (ultHitStage < 6 && l3 >= 7540L) {
            BlackRoseFinisherSupport.chip(c_03, 1L);
            ultHitStage = 6;
        }
        if (ultHitStage < 7 && l3 >= 7866L) {
            BlackRoseFinisherSupport.chip(c_03, 1L);
            ultHitStage = 7;
        }
        if (l3 >= 9000L) {
            ultHitStage = 0;
            BlackRoseBoss.finishAttack(l2);
        }
    }

    private static void paintCloneCinematic(Graphics graphics, c_0 c_02, long l2, int n2) {
        BlackRoseBoss.ensureCinematicImages();
        BlackRoseBoss.ensureDanceImages();
        long l3 = l2 - stateAt;
        int n3 = ultDir;
        int n4 = ultTargetX;
        int n5 = ultTargetY;
        if (l3 >= 67L) {
            BlackRoseBoss.draw(graphics, ultBackdropImage, BACKDROP[0], n4, n5 - 40, 1, false);
        }
        if (l3 < 3000L) {
            int n6 = l3 < 67L ? 0 : (l3 < 133L ? 1 : (l3 < 333L ? 2 : (l3 < 400L ? 3 : (l3 < 733L ? 4 : (l3 < 1067L ? 5 : (l3 < 1133L ? 6 : (l3 < 1200L ? 7 : (l3 < 1267L ? 8 : (l3 < 1333L ? 9 : (l3 < 1400L ? 10 : (l3 < 1467L ? 11 : (l3 < 1533L ? 12 : (l3 < 2333L ? 13 : (l3 < 2400L ? 14 : (l3 < 2467L ? 15 : (l3 < 2533L ? 16 : (l3 < 2600L ? 17 : (l3 < 2933L ? 18 : (l3 < 3000L ? 19 : 19)))))))))))))))))));
            int n7 = controlledX;
            int n8 = stableGroundY;
            BlackRoseBoss.draw(graphics, ULT_PT1[n6][6] != 0 ? danceSheet1Image : danceSheet0Image, ULT_PT1[n6], n7, n8, n3, false);
            if (l3 >= 133L && l3 < 1400L) {
                int n9 = (int)((l3 - 133L) / 59L % 3L);
                BlackRoseBoss.draw(graphics, holyAuraImage, ULT_AURA[n9], n7, n8, n3, false);
            }
            if (l3 >= 2533L) {
                int n10 = (int)((l3 - 2533L) * 1400L / 1000L);
                if (n10 > 430) {
                    n10 = 430;
                }
                int n11 = controlledX + n3 * n10;
                int n12 = stableGroundY - 35;
                n6 = 0;
                BlackRoseBoss.draw(graphics, ultSpikeImage, HUGE_SPIKE[n6], n11, n12, n3, false);
                n11 = controlledX - n3 * n10;
                int n13 = -n3;
                BlackRoseBoss.draw(graphics, ultSpikeImage, HUGE_SPIKE[n6], n11, n12, n13, false);
            }
        } else if (l3 < 3200L) {
            long l4 = l3 - 3000L;
            int n14 = l4 < 67L ? 0 : (l4 < 133L ? 1 : (l4 < 200L ? 2 : 2));
            int n15 = controlledX;
            int n16 = stableGroundY;
            BlackRoseBoss.draw(graphics, ULT_PT2[n14][6] != 0 ? danceSheet1Image : danceSheet0Image, ULT_PT2[n14], n15, n16, n3, false);
        } else if (l3 < 7690L) {
            int n17 = (int)((l3 - 3200L) / 67L % 3L);
            int n18 = n4;
            int n19 = n5 + 70;
            BlackRoseBoss.draw(graphics, special2Image, CINE_PT2[n17], n18, n19, n3, false);
            n18 = n4 - n3 * 36;
            n19 = n5;
            n17 = 18;
            BlackRoseBoss.draw(graphics, ULT_PT1[n17][6] != 0 ? danceSheet1Image : danceSheet0Image, ULT_PT1[n17], n18, n19, n3, false);
            int n20 = (int)((l3 - 3200L) / 50L % 4L);
            n18 = n4 + -105;
            n19 = n5 + -135;
            BlackRoseBoss.draw(graphics, cloneBaseImage, CLONE_BASE[n20], n18, n19, n3, false);
            n18 = n4 + 105;
            n19 = n5 + -135;
            BlackRoseBoss.draw(graphics, cloneBaseImage, CLONE_BASE[n20], n18, n19, n3, false);
            n18 = n4 + -160;
            n19 = n5 + -70;
            BlackRoseBoss.draw(graphics, cloneBaseImage, CLONE_BASE[n20], n18, n19, n3, false);
            n18 = n4 + 160;
            n19 = n5 + -70;
            BlackRoseBoss.draw(graphics, cloneBaseImage, CLONE_BASE[n20], n18, n19, n3, false);
            if (l3 < 4050L) {
                long l5 = l3 - 3200L;
                n17 = l5 < 250L ? 0 : (l5 < 300L ? 1 : (l5 < 350L ? 2 : (l5 < 400L ? 3 : (l5 < 450L ? 4 : (l5 < 500L ? 5 : (l5 < 550L ? 6 : (l5 < 600L ? 7 : (l5 < 650L ? 8 : (l5 < 700L ? 9 : (l5 < 750L ? 10 : (l5 < 800L ? 11 : (l5 < 850L ? 12 : 12))))))))))));
                n18 = n4;
                n19 = n5;
                BlackRoseBoss.draw(graphics, cloneAttackImage, CLONE_A1[n17], n18, n19, n3, false);
            } else if (l3 < 4750L) {
                long l6 = l3 - 4050L;
                n17 = l6 < 250L ? 0 : (l6 < 300L ? 1 : (l6 < 350L ? 2 : (l6 < 400L ? 3 : (l6 < 450L ? 4 : (l6 < 500L ? 5 : (l6 < 550L ? 6 : (l6 < 600L ? 7 : (l6 < 650L ? 8 : (l6 < 700L ? 9 : 9)))))))));
                n18 = n4;
                n19 = n5;
                BlackRoseBoss.draw(graphics, cloneAttackImage, CLONE_A2[n17], n18, n19, n3, false);
            } else if (l3 < 5500L) {
                long l7 = l3 - 4750L;
                n17 = l7 < 250L ? 0 : (l7 < 300L ? 1 : (l7 < 350L ? 2 : (l7 < 400L ? 3 : (l7 < 450L ? 4 : (l7 < 500L ? 5 : (l7 < 550L ? 6 : (l7 < 600L ? 7 : (l7 < 650L ? 8 : (l7 < 700L ? 9 : (l7 < 750L ? 10 : 10))))))))));
                n18 = n4;
                n19 = n5;
                BlackRoseBoss.draw(graphics, cloneAttackImage, CLONE_A3[n17], n18, n19, n3, false);
            } else if (l3 < 6250L) {
                long l8 = l3 - 5500L;
                n17 = l8 < 250L ? 0 : (l8 < 300L ? 1 : (l8 < 350L ? 2 : (l8 < 400L ? 3 : (l8 < 450L ? 4 : (l8 < 500L ? 5 : (l8 < 550L ? 6 : (l8 < 600L ? 7 : (l8 < 650L ? 8 : (l8 < 700L ? 9 : (l8 < 750L ? 10 : 10))))))))));
                n18 = n4;
                n19 = n5;
                BlackRoseBoss.draw(graphics, cloneAttackImage, CLONE_A4[n17], n18, n19, n3, false);
            } else if (l3 < 7090L) {
                long l9 = l3 - 6250L;
                n17 = l9 < 320L ? 0 : (l9 < 360L ? 1 : (l9 < 400L ? 2 : (l9 < 440L ? 3 : (l9 < 480L ? 4 : (l9 < 520L ? 5 : (l9 < 560L ? 6 : (l9 < 600L ? 7 : (l9 < 640L ? 8 : (l9 < 680L ? 9 : (l9 < 720L ? 10 : (l9 < 760L ? 11 : (l9 < 800L ? 12 : (l9 < 840L ? 13 : 13)))))))))))));
                n18 = n4;
                n19 = n5;
                BlackRoseBoss.draw(graphics, cloneAttackImage, CLONE_A5[n17], n18, n19, n3, false);
            } else if (l3 < 7690L) {
                long l10 = l3 - 7090L;
                n17 = l10 < 250L ? 0 : (l10 < 300L ? 1 : (l10 < 350L ? 2 : (l10 < 400L ? 3 : (l10 < 450L ? 4 : (l10 < 500L ? 5 : (l10 < 550L ? 6 : (l10 < 600L ? 7 : 7)))))));
                n18 = n4;
                n19 = n5;
                BlackRoseBoss.draw(graphics, cloneAttackImage, CLONE_AF[n17], n18, n19, n3, false);
            }
            if (l3 >= 3600L && l3 < 3780L) {
                n17 = (int)((l3 - 3600L) / 45L % 4L);
                n18 = n4;
                n19 = n5 - 25;
                BlackRoseBoss.draw(graphics, HIT_DEFAULT[n17][6] != 0 ? hit1Image : hit0Image, HIT_DEFAULT[n17], n18, n19, n3, false);
            }
            if (l3 >= 4500L && l3 < 4680L) {
                n17 = (int)((l3 - 4500L) / 45L % 4L);
                n18 = n4;
                n19 = n5 - 25;
                BlackRoseBoss.draw(graphics, HIT_DEFAULT[n17][6] != 0 ? hit1Image : hit0Image, HIT_DEFAULT[n17], n18, n19, n3, false);
            }
            if (l3 >= 5150L && l3 < 5330L) {
                n17 = (int)((l3 - 5150L) / 45L % 4L);
                n18 = n4;
                n19 = n5 - 25;
                BlackRoseBoss.draw(graphics, HIT_DEFAULT[n17][6] != 0 ? hit1Image : hit0Image, HIT_DEFAULT[n17], n18, n19, n3, false);
            }
            if (l3 >= 5900L && l3 < 6080L) {
                n17 = (int)((l3 - 5900L) / 45L % 4L);
                n18 = n4;
                n19 = n5 - 25;
                BlackRoseBoss.draw(graphics, HIT_DEFAULT[n17][6] != 0 ? hit1Image : hit0Image, HIT_DEFAULT[n17], n18, n19, n3, false);
            }
            if (l3 >= 6810L && l3 < 6990L) {
                n17 = (int)((l3 - 6810L) / 45L % 4L);
                n18 = n4;
                n19 = n5 - 25;
                BlackRoseBoss.draw(graphics, HIT_DEFAULT[n17][6] != 0 ? hit1Image : hit0Image, HIT_DEFAULT[n17], n18, n19, n3, false);
            }
            if (l3 >= 7540L && l3 < 7720L) {
                n17 = (int)((l3 - 7540L) / 45L % 4L);
                n18 = n4;
                n19 = n5 - 25;
                BlackRoseBoss.draw(graphics, HIT_DEFAULT[n17][6] != 0 ? hit1Image : hit0Image, HIT_DEFAULT[n17], n18, n19, n3, false);
            }
        } else if (l3 < 8631L) {
            long l11 = l3 - 7690L;
            int n21 = l11 < 118L ? 0 : (l11 < 176L ? 1 : (l11 < 235L ? 2 : (l11 < 294L ? 3 : (l11 < 882L ? 4 : (l11 < 941L ? 5 : 5)))));
            int n22 = n4 - n3 * 130;
            int n23 = n5;
            BlackRoseBoss.draw(graphics, ULT_FINAL[n21][6] != 0 ? danceSheet1Image : danceSheet0Image, ULT_FINAL[n21], n22, n23, n3, false);
            if (l3 >= 7780L) {
                BlackRoseBoss.draw(graphics, ultOverlayImage, FINAL_OVERLAY[0], n4, n5 - 40, 1, false);
            }
            if (l3 >= 7866L && l3 < 8199L) {
                n21 = (int)((l3 - 7866L) / 56L % 6L);
                BlackRoseBoss.draw(graphics, HIT_SWORD[n21][6] != 0 ? hit1Image : hit0Image, HIT_SWORD[n21], n4, n5 - 20, n3, false);
            }
        }
    }

    private static void initAdvancedArrays() {
        DRAGON1 = new int[][]{{1, 1, 37, 43, 4865, 10000, 0}, {39, 1, 44, 38, 4318, 10526, 0}, {84, 1, 44, 38, 4318, 10526, 0}};
        DRAGON2 = new int[][]{{1, 1, 40, 52, 3750, 10000, 0}, {42, 1, 29, 52, 4138, 10000, 0}, {72, 1, 40, 53, 3250, 10000, 0}, {113, 1, 53, 45, 5283, 10667, 0}, {167, 1, 39, 50, 4359, 10000, 0}, {207, 1, 42, 49, 3810, 10000, 0}, {250, 1, 36, 53, 5833, 9811, 0}};
        DRAGON3 = new int[][]{{1, 1, 46, 29, 6739, 12414, 0}, {48, 1, 42, 63, 5000, 9365, 0}, {91, 1, 37, 55, 5676, 10000, 0}, {129, 1, 29, 46, 5172, 10870, 0}, {159, 1, 32, 56, 4375, 10000, 0}};
        DRAGON4 = new int[][]{{1, 1, 42, 56, 5000, 9464, 0}, {44, 1, 52, 57, 5000, 9298, 0}, {97, 1, 64, 55, 5000, 9273, 0}, {162, 1, 86, 78, 4186, 9359, 0}, {249, 1, 113, 120, 3628, 9500, 0}, {363, 1, 144, 133, 2986, 9624, 0}, {1, 135, 142, 128, 2254, 9453, 0}, {144, 135, 161, 124, 2422, 9839, 0}, {306, 135, 166, 116, 2349, 10431, 0}, {1, 264, 168, 108, 2381, 11204, 0}, {170, 264, 48, 40, 48869, 30250, 0}};
    }

    private static void ensureAdvancedImages() {
        try {
            if (dragon1Image == null) {
                dragon1Image = Image.createImage((String)"/x1/blackrose/main_72_Dragon_Rush_Pt1.png");
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (dragon2Image == null) {
                dragon2Image = Image.createImage((String)"/x1/blackrose/main_72_Dragon_Rush_Pt2.png");
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (dragon3Image == null) {
                dragon3Image = Image.createImage((String)"/x1/blackrose/main_72_Dragon_Rush_Pt3.png");
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (dragon4Image == null) {
                dragon4Image = Image.createImage((String)"/x1/blackrose/main_72_Dragon_Rush_Pt4.png");
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void prepareHoly(c_0 c_02, c_0 c_03, long l2) {
        BlackRoseBoss.moveToShowcaseDistance(c_03);
        c_02.var_int_x = holyDir = c_03.var_int_p >= controlledX ? 1 : -1;
        holyProjStartX = controlledX - holyDir * 26;
        holyProjStartY = stableGroundY - 185;
        holyDamageDone = false;
        holyThrowInit = false;
        holyFlightMs = 0;
        BlackRoseBoss.setState(21, l2);
    }

    private static void prepareDance(c_0 c_02, c_0 c_03, long l2) {
        danceDir = c_03.var_int_p >= controlledX ? 1 : -1;
        controlledX = c_03.var_int_p - danceDir * 32;
        stableGroundY = c_03.var_int_q;
        c_02.var_int_x = danceDir;
        c_02.var_int_p = controlledX;
        c_02.var_int_q = stableGroundY;
        danceHitStage = 0;
        BlackRoseBoss.setState(22, l2);
    }

    private static void prepareUlt(c_0 c_02, long l2) {
        ultDir = c_02.var_int_p >= controlledX ? 1 : -1;
        ultTargetX = c_02.var_int_p;
        ultTargetY = c_02.var_int_q;
        controlledX = c_02.var_int_p - ultDir * 100;
        stableGroundY = c_02.var_int_q;
        ultHitStage = 0;
        BlackRoseBoss.setState(23, l2);
    }

    private static void startTeleport(boolean bl2, boolean bl3, long l2) {
        teleported = false;
        teleportToCharge = bl2;
        teleportToKame = bl3;
        BlackRoseBoss.setState(13, l2);
    }

    private static boolean aiChoose(c_0 c_02, c_0 c_03, long l2, int n2) {
        if (l2 < nextAttackAt) {
            return false;
        }
        c_02.var_int_x = c_03.var_int_p >= controlledX ? 1 : -1;
        int n3 = attackCycle % 18;
        ++attackCycle;
        switch (n3) {
            case 0: {
                if (n2 > 62) {
                    BlackRoseBoss.setState(1, l2);
                    break;
                }
                BlackRoseBoss.setState(2, l2);
                break;
            }
            case 1: {
                BlackRoseBoss.setState(18, l2);
                godFinalDamageDone = false;
                godHitFxAt = 0L;
                break;
            }
            case 2: {
                if (n2 > 62) {
                    BlackRoseBoss.setState(1, l2);
                    break;
                }
                BlackRoseBoss.setState(5, l2);
                break;
            }
            case 3: {
                BlackRoseBoss.setState(19, l2);
                fierceDamageDone = false;
                fierceImpactAt = 0L;
                break;
            }
            case 4: {
                if (n2 < 110) {
                    BlackRoseBoss.startTeleport(false, true, l2);
                    break;
                }
                BlackRoseBoss.moveToShowcaseDistance(c_03);
                BlackRoseBoss.setState(20, l2);
                kameDamageDone = false;
                break;
            }
            case 5: {
                if (n2 > 62) {
                    BlackRoseBoss.setState(1, l2);
                    break;
                }
                BlackRoseBoss.setState(2, l2);
                break;
            }
            case 6: {
                BlackRoseBoss.prepareHoly(c_02, c_03, l2);
                break;
            }
            case 7: {
                if (n2 > 62) {
                    BlackRoseBoss.setState(1, l2);
                    break;
                }
                BlackRoseBoss.setState(6, l2);
                break;
            }
            case 8: {
                BlackRoseBoss.prepareDance(c_02, c_03, l2);
                break;
            }
            case 9: {
                dragonHitStage = 0;
                BlackRoseBoss.setState(24, l2);
                break;
            }
            case 10: {
                BlackRoseBoss.startTeleport(true, false, l2);
                break;
            }
            case 11: {
                if (n2 > 62) {
                    BlackRoseBoss.setState(1, l2);
                    break;
                }
                BlackRoseBoss.setState(2, l2);
                break;
            }
            case 12: {
                BlackRoseBoss.setState(25, l2);
                break;
            }
            case 13: {
                BlackRoseBoss.setState(18, l2);
                godFinalDamageDone = false;
                godHitFxAt = 0L;
                break;
            }
            case 14: {
                BlackRoseBoss.startTeleport(false, true, l2);
                break;
            }
            case 15: {
                BlackRoseBoss.prepareHoly(c_02, c_03, l2);
                break;
            }
            case 16: {
                if (n2 > 62) {
                    BlackRoseBoss.setState(1, l2);
                    break;
                }
                BlackRoseBoss.setState(5, l2);
                break;
            }
            case 17: {
                BlackRoseBoss.prepareUlt(c_03, l2);
                break;
            }
            default: {
                return false;
            }
        }
        damageDone = false;
        return true;
    }

    private static void updateDragonRush(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        int n3;
        long l3 = l2 - stateAt;
        int n4 = c_03.var_int_p - controlledX;
        c_02.var_int_x = n3 = n4 >= 0 ? 1 : -1;
        if ((l3 >= 550L && l3 < 1300L || l3 >= 2300L && l3 < 3400L) && (n2 = BlackRoseBoss.abs(n4)) > 30) {
            int n5 = n2 - 30;
            if (n5 > 7) {
                n5 = 7;
            }
            controlledX += n3 * n5;
        }
        c_02.var_int_p = controlledX;
        if (l3 < 1300L) {
            c_02.var_int_q = stableGroundY;
        } else if (l3 < 2300L) {
            long l4 = l3 - 1300L;
            int n6 = (int)(l4 * 55L / 320L);
            if (n6 > 55) {
                n6 = 55;
            }
            c_02.var_int_q = stableGroundY - n6;
        } else {
            long l5 = l3 - 2300L;
            int n7 = 55;
            if (l5 > 700L) {
                int n8 = (int)((l5 - 700L) * 55L / 450L);
                if (n8 > 55) {
                    n8 = 55;
                }
                n7 -= n8;
            }
            c_02.var_int_q = stableGroundY - n7;
        }
        if (dragonHitStage < 1 && l3 >= 430L) {
            BlackRoseBoss.doDamage(c_03, 1L);
            dragonHitStage = 1;
        }
        if (dragonHitStage < 2 && l3 >= 760L) {
            BlackRoseBoss.doDamage(c_03, 1L);
            dragonHitStage = 2;
        }
        if (dragonHitStage < 3 && l3 >= 980L) {
            BlackRoseBoss.doDamage(c_03, 1L);
            dragonHitStage = 3;
        }
        if (dragonHitStage < 4 && l3 >= 1190L) {
            BlackRoseBoss.doDamage(c_03, 1L);
            dragonHitStage = 4;
        }
        if (dragonHitStage < 5 && l3 >= 1550L) {
            BlackRoseBoss.doDamage(c_03, 1L);
            dragonHitStage = 5;
        }
        if (dragonHitStage < 6 && l3 >= 2050L) {
            BlackRoseBoss.doDamage(c_03, 1L);
            dragonHitStage = 6;
        }
        if (dragonHitStage < 7 && l3 >= 2580L) {
            BlackRoseBoss.doDamage(c_03, 1L);
            dragonHitStage = 7;
        }
        if (dragonHitStage < 8 && l3 >= 3150L) {
            BlackRoseBoss.doDamage(c_03, 1L);
            dragonHitStage = 8;
        }
        if (l3 >= 3550L) {
            dragonHitStage = 0;
            c_02.var_int_q = stableGroundY;
            nextAttackAt = l2 + 1000L;
            BlackRoseBoss.setState(0, l2);
            damageDone = false;
        }
    }

    private static void paintDragonRush(Graphics graphics, c_0 c_02, long l2, int n2) {
        int n3;
        long l3 = l2 - stateAt;
        if (l3 < 600L) {
            int n4 = l3 < 300L ? 0 : (l3 < 500L ? 1 : 2);
            if (dragon1Image != null) {
                BlackRoseBoss.draw(graphics, dragon1Image, DRAGON1[n4], c_02.var_int_p, n2, c_02.var_int_x, true);
            }
            return;
        }
        if (l3 < 1300L) {
            int n5 = (int)((l3 - 600L) / 100L);
            if (n5 < 0) {
                n5 = 0;
            }
            if (n5 > 6) {
                n5 = 6;
            }
            if (dragon2Image != null) {
                BlackRoseBoss.draw(graphics, dragon2Image, DRAGON2[n5], c_02.var_int_p, n2, c_02.var_int_x, true);
            }
            return;
        }
        if (l3 < 2300L) {
            long l4 = l3 - 1300L;
            int n6 = l4 < 200L ? 0 : (l4 < 700L ? 1 : (l4 < 800L ? 2 : (l4 < 900L ? 3 : 4)));
            if (dragon3Image != null) {
                BlackRoseBoss.draw(graphics, dragon3Image, DRAGON3[n6], c_02.var_int_p, n2, c_02.var_int_x, true);
            }
            return;
        }
        long l5 = l3 - 2300L;
        if (l5 < 100L) {
            n3 = 0;
        } else if (l5 < 200L) {
            n3 = 1;
        } else if (l5 < 400L) {
            n3 = 2;
        } else {
            n3 = 3 + (int)((l5 - 400L) / 100L);
            if (n3 > 10) {
                n3 = 10;
            }
        }
        if (dragon4Image != null) {
            BlackRoseBoss.draw(graphics, dragon4Image, DRAGON4[n3], c_02.var_int_p, n2, c_02.var_int_x, true);
        }
    }

    private static void ensureV73Images() {
        if (launchDashImage == null) {
            try {
                launchDashImage = Image.createImage((String)"/x1/blackrose/main_72_SendoLancado_CIMA.png");
            }
            catch (Throwable throwable) {
                launchDashImage = null;
            }
        }
    }

    private static void paintHitStableV73(Graphics graphics, c_0 c_02, int n2) {
        hitAir = false;
        BlackRoseBoss.paintIdle(graphics, c_02, ServerGameClock.nowMillis(), n2);
    }

    private static void paintLaunchDashV73(Graphics graphics, c_0 c_02, long l2, int n2) {
        if (launchDashImage != null) {
            int[] nArray = new int[]{0, 0, 49, 32, 5000, 10000, 0};
            BlackRoseBoss.draw(graphics, launchDashImage, nArray, c_02.var_int_p, n2 - 22, c_02.var_int_x, true);
            return;
        }
        BlackRoseBoss.paintIdle(graphics, c_02, l2, n2);
    }

    private static void updateLaunchDashV73(c_0 c_02, c_0 c_03, long l2) {
        long l3 = l2 - stateAt;
        c_02.var_int_x = c_03.var_int_p >= controlledX ? 1 : -1;
        c_02.var_int_p = controlledX;
        int n2 = (int)(l3 * 42L / 135L);
        if (n2 > 42) {
            n2 = 42;
        }
        c_02.var_int_q = stableGroundY - n2;
        if (l3 >= 135L) {
            BlackRoseBoss.setState(8, l2);
            stateAt = l2 - 180L;
            damageDone = false;
        }
    }

    private static void onBossHit(c_0 c_02, c_0 c_03, long l2) {
        hitAir = false;
        hitAirY = stableGroundY;
        hitStreak = 0;
        lastHitAt = l2;
        int n2 = c_03 != null && c_03.var_int_p >= controlledX ? -1 : 1;
        c_02.var_int_p = controlledX += n2 * 5;
        c_02.var_int_q = stableGroundY;
        hitUntil = l2 + 190L;
    }

    private static boolean isCombatLocked(int n2) {
        return BlackRoseBoss.isAttackState(n2) || BlackRoseBoss.isAirState(n2) || BlackRoseBoss.isChargeState(n2) || n2 == 7 || n2 == 12 || n2 == 13 || n2 == 18 || n2 == 19 || n2 == 20 || n2 == 21 || n2 == 22 || n2 == 23 || n2 == 24 || n2 == 25;
    }

    public static boolean renderStrict(c_0 c_02, q_0 q_02) {
        block9: {
            if (c_02 != null && c_02.var_int_z == -30111) {
                c_02.var_java_lang_String_h = NAME;
            }
            if (c_02 != null && q_02 != null && (c_02 == boundBoss || NAME.equals(c_02.var_java_lang_String_h))) {
                block8: {
                    try {
                        if (!BlackRoseBoss.renderIfBoss(c_02, q_02)) break block8;
                        break block9;
                    }
                    catch (Throwable throwable) {}
                }
                try {
                    if (q_02.a != null) {
                        BlackRoseBoss.paintSafeFallback(q_02.a, c_02);
                    }
                }
                catch (Throwable throwable) {}
            } else {
                return false;
            }
        }
        return true;
    }

    public static boolean blockIncomingDamage(c_0 c_02) {
        if (RoseReflection.bypassAttackLock(c_02)) {
            return FutureBlackChain.blockOrIntro(c_02);
        }
        if (c_02 != null && c_02.var_int_z == -30111) {
            c_02.var_java_lang_String_h = NAME;
        }
        if (FutureBlackChain.blockOrIntro(c_02)) {
            return true;
        }
        return c_02 != null && NAME.equals(c_02.var_java_lang_String_h) && state >= 13 && state <= 24;
    }

    private static void ignoreReleaseDebugString(Graphics graphics, String string, int n2, int n3, int n4) {
    }

    private static boolean costumeHasItem(c_0 c_02, int n2) {
        ab[] abArray;
        if (c_02 != null && (abArray = c_02.var_a_ab_arr_c) != null) {
            for (int i = 0; i < abArray.length; ++i) {
                bK bK2;
                ab ab2 = abArray[i];
                if (ab2 == null || (bK2 = ab2.a) == null || bK2.aj != n2) {
                    continue;
                }
                return true;
            }
        }
        return false;
    }

    public static int costumeEquippedId(c_0 c_02) {
        if (BlackRoseBoss.costumeHasItem(c_02, 1731)) {
            return 1731;
        }
        if (BlackRoseBoss.costumeHasItem(c_02, 1732)) {
            return 1732;
        }
        return 0;
    }

    public static boolean hasRoseCostume(c_0 c_02) {
        return BlackRoseBoss.costumeEquippedId(c_02) == 1731;
    }

    public static void noteCostumeEquipment(c_0 c_02) {
        if (c_02 != null && c_0.a_c_0_a() == c_02) {
            int n2 = BlackRoseBoss.costumeEquippedId(c_02);
            if (!costumeEquipInit) {
                costumeEquipInit = true;
                costumePrevItem = n2;
                costumeCurItem = n2;
            } else if (n2 != costumeCurItem) {
                costumePrevItem = costumeCurItem;
                costumeCurItem = n2;
                costumeIntroConsumed = false;
            }
        }
    }

    private static boolean shouldCostumeIntro(c_0 c_02) {
        if (c_02 != null && c_0.a_c_0_a() == c_02 && !costumeIntroConsumed && costumePrevItem == 1732 && costumeCurItem == 1731) {
            costumeIntroConsumed = true;
            return true;
        }
        return false;
    }

    private static void paintCostumeSeq(Graphics graphics, Image image, int[][] nArray, c_0 c_02, long l2, int n2, long l3, int n3) {
        if (image != null && nArray != null && nArray.length != 0) {
            int n4 = (int)((l2 - l3) / (long)n3 % (long)nArray.length);
            if (n4 < 0) {
                n4 = 0;
            }
            BlackRoseBoss.draw(graphics, image, nArray[n4], c_02.var_int_p, n2, c_02.var_int_x, true);
        }
    }

    public static void onCostumeSkill(c_0 c_02) {
        int n2;
        int n3;
        BlackRoseBoss.rememberCostumeAttackTarget(c_02);
        if (c_02 != null && c_02.var_a_aK_a != null && c_02.var_a_aK_a.a != null && c_02.var_a_aK_a.a.K == 10) {
            return;
        }
        if (c_02 == null) {
            return;
        }
        if (c_0.a_c_0_a() != c_02) {
            return;
        }
        if (!BlackRoseBoss.hasRoseCostume(c_02)) {
            return;
        }
        if (c_02.var_a_aK_a == null) {
            return;
        }
        if (c_02.var_a_aK_a.a == null) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        String string = c_02.var_a_aK_a.a.H;
        if (string == null) {
            string = c_02.var_a_aK_a.a.I;
        }
        int n4 = c_02.var_a_aK_a.a.K;
        if (BlackRoseBoss.costumeNameHas(string, "Qu\u1ea3 c\u1ea7u K\u00eanh Khi")) {
            BlackRoseBoss.prepareCostumeHoly(c_02);
            n3 = 8;
            n2 = 6000;
        } else if (BlackRoseBoss.costumeNameHas(string, "Qu\u1ea3 C\u1ea7u K\u00eanh Khi")) {
            BlackRoseBoss.prepareCostumeHoly(c_02);
            n3 = 8;
            n2 = 6000;
        } else if (BlackRoseBoss.costumeNameHas(string, "Qu\u1ea3 c\u1ea7u k\u00eanh khi")) {
            BlackRoseBoss.prepareCostumeHoly(c_02);
            n3 = 8;
            n2 = 6000;
        } else if (BlackRoseBoss.costumeNameHas(string, "Qu\u1ea3 C\u1ea7u k\u00eanh khi")) {
            BlackRoseBoss.prepareCostumeHoly(c_02);
            n3 = 8;
            n2 = 6000;
        } else if (BlackRoseBoss.costumeNameHas(string, "K\u00eanh Khi")) {
            BlackRoseBoss.prepareCostumeHoly(c_02);
            n3 = 8;
            n2 = 6000;
        } else if (BlackRoseBoss.costumeNameHas(string, "K\u00eanh khi")) {
            BlackRoseBoss.prepareCostumeHoly(c_02);
            n3 = 8;
            n2 = 6000;
        } else if (n4 == 10) {
            BlackRoseBoss.prepareCostumeHoly(c_02);
            n3 = 8;
            n2 = 6000;
        } else if (BlackRoseBoss.costumeNameHas(string, "Kaioken")) {
            costumeHitUntil = 0L;
            n3 = 10;
            n2 = 550;
        } else {
            if (BlackRoseBoss.costumeNameHas(string, "Kamejoko")) {
                costumeAnimType = 2;
                costumeAnimStart = l2;
                costumeAnimUntil = l2 + 1485L;
                costumeOriginalUntil = 0L;
                return;
            }
            if (BlackRoseBoss.costumeNameHas(string, "Antomic")) {
                costumeAnimType = 2;
                costumeAnimStart = l2;
                costumeAnimUntil = l2 + 1485L;
                costumeOriginalUntil = 0L;
                return;
            }
            if (BlackRoseBoss.costumeNameHas(string, "Masenko")) {
                costumeAnimType = 2;
                costumeAnimStart = l2;
                costumeAnimUntil = l2 + 1485L;
                costumeOriginalUntil = 0L;
                return;
            }
            if (BlackRoseBoss.costumeNameHas(string, "Makankosappo")) {
                BlackRoseBoss.costumeSetAnimV3(c_02, 8, l2);
                return;
            }
            if (n4 == 1) {
                BlackRoseBoss.costumeSetAnimV3(c_02, 8, l2);
                return;
            }
            if (n4 == 3) {
                costumeAnimType = 2;
                costumeAnimStart = l2;
                costumeAnimUntil = l2 + 1485L;
                costumeOriginalUntil = 0L;
                return;
            }
            if (n4 == 5) {
                costumeAnimType = 2;
                costumeAnimStart = l2;
                costumeAnimUntil = l2 + 1485L;
                costumeOriginalUntil = 0L;
                return;
            }
            if (n4 == 11) {
                costumeOriginalUntil = l2 + 1100L;
                costumeAnimUntil = 0L;
                return;
            }
            if (n4 == 9) {
                costumeOriginalUntil = l2 + 900L;
                costumeAnimUntil = 0L;
                return;
            }
            if (BlackRoseBoss.costumeNameHas(string, "H\u00f3a kh\u1ec9") || BlackRoseBoss.costumeNameHas(string, "h\u00f3a kh\u1ec9") || BlackRoseBoss.costumeNameHas(string, "h\u00f3a th\u00e0nh kh\u1ec9") || BlackRoseBoss.costumeNameHas(string, "Bi\u1ebfn h\u00ecnh")) {
                n4 = c_02.var_a_aK_a.oh;
                if (n4 <= 0) {
                    n4 = 30000;
                }
                costumeOriginalUntil = l2 + (long)n4;
                costumeNativeTransformUntil = l2 + (long)n4;
                costumeAnimUntil = 0L;
                return;
            }
            n3 = 7;
            n2 = 600;
            if (BlackRoseBoss.costumeNameHas(string, "Khi\u00ean n\u0103ng l\u01b0\u1ee3ng")) {
                n3 = 4;
                n2 = 700;
            } else if (BlackRoseBoss.costumeNameHas(string, "T\u00e1i t\u1ea1o n\u0103ng l\u01b0\u1ee3ng")) {
                n3 = 4;
                n2 = 900;
            } else if (BlackRoseBoss.costumeNameHas(string, "D\u1ecbch chuy\u1ec3n t\u1ee9c th\u1eddi")) {
                n3 = 3;
                n2 = 420;
            } else if (BlackRoseBoss.costumeNameHas(string, "D\u1ecbch Chuy\u1ec3n T\u1ee9c Th\u1eddi")) {
                n3 = 3;
                n2 = 420;
            } else if (BlackRoseBoss.costumeNameHas(string, "D\u1ecbch chuy\u1ec3n")) {
                n3 = 3;
                n2 = 420;
            } else if (BlackRoseBoss.costumeNameHas(string, "D\u1ecbch Chuy\u1ec3n")) {
                n3 = 3;
                n2 = 420;
            } else if (BlackRoseBoss.costumeNameHas(string, "Th\u00e1i D\u01b0\u01a1ng H\u1ea1 San")) {
                n3 = 12;
                n2 = 600;
            } else if (BlackRoseBoss.costumeNameHas(string, "\u0111\u1ea5m Dragon")) {
                n3 = 1;
                n2 = 450;
            } else if (BlackRoseBoss.costumeNameHas(string, "\u0110\u1ea5m Dragon")) {
                n3 = 1;
                n2 = 450;
            } else if (BlackRoseBoss.costumeNameHas(string, "\u0111\u1ea5m Demon")) {
                n3 = 9;
                n2 = 500;
            } else if (BlackRoseBoss.costumeNameHas(string, "\u0110\u1ea5m Demon")) {
                n3 = 9;
                n2 = 500;
            } else if (BlackRoseBoss.costumeNameHas(string, "\u0111\u1ea5m Galick")) {
                n3 = 10;
                n2 = 550;
            } else if (BlackRoseBoss.costumeNameHas(string, "\u0110\u1ea5m Galick")) {
                n3 = 10;
                n2 = 550;
            } else if (BlackRoseBoss.costumeNameHas(string, "Li\u00ean ho\u00e0n")) {
                n3 = 10;
                n2 = 550;
            } else if (BlackRoseBoss.costumeNameHas(string, "Tr\u1ecb th\u01b0\u01a1ng")) {
                n3 = 12;
                n2 = 800;
            } else if (BlackRoseBoss.costumeNameHas(string, "Tr\u00f3i")) {
                n3 = 5;
                n2 = 700;
            } else if (BlackRoseBoss.costumeNameHas(string, "Ma phong ba")) {
                n3 = 5;
                n2 = 850;
            } else if (BlackRoseBoss.costumeNameHas(string, "Ma Phong Ba")) {
                n3 = 5;
                n2 = 850;
            } else if (BlackRoseBoss.costumeNameHas(string, "Th\u00f4i Mi\u00ean")) {
                n3 = 12;
                n2 = 650;
            } else if (BlackRoseBoss.costumeNameHas(string, "Th\u00f4i mi\u00ean")) {
                n3 = 12;
                n2 = 650;
            } else if (BlackRoseBoss.costumeNameHas(string, "Hu\u00fdt S\u00e1o")) {
                n3 = 12;
                n2 = 600;
            } else if (BlackRoseBoss.costumeNameHas(string, "Hu\u00fdt s\u00e1o")) {
                n3 = 12;
                n2 = 600;
            } else if (BlackRoseBoss.costumeNameHas(string, "Bi\u1ebfn S\u00f4c\u00f4la")) {
                n3 = 5;
                n2 = 700;
            } else if (BlackRoseBoss.costumeNameHas(string, "T\u1ef1 ph\u00e1t n\u1ed5")) {
                n3 = 13;
                n2 = 900;
            } else if (BlackRoseBoss.costumeNameHas(string, "bom hi sinh")) {
                n3 = 13;
                n2 = 900;
            } else if (BlackRoseBoss.costumeNameHas(string, "\u0110\u1ebb tr\u1ee9ng")) {
                n3 = 12;
                n2 = 700;
            } else if (n4 == 0) {
                n3 = 1;
                n2 = 450;
            } else if (n4 == 6) {
                n3 = 3;
                n2 = 420;
            } else if (n4 == 7) {
                n3 = 4;
                n2 = 700;
            } else if (n4 == 12) {
                n3 = 5;
                n2 = 800;
            }
        }
        costumeAnimType = n3;
        costumeAnimStart = l2;
        costumeAnimUntil = l2 + (long)n2;
        costumeLastTarget = c_02.var_a_c_0_a;
        if (costumeLastTarget != null) {
            costumeLastTargetId = BlackRoseBoss.costumeLastTarget.var_int_z;
            costumeLastAttackAt = l2;
        }
    }

    public static void onAnyBossDead(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        if (!BlackRoseBoss.isTerminalChainBoss(c_02)) {
            return;
        }
        c_0 c_03 = c_0.a_c_0_a();
        if (c_03 == null) {
            return;
        }
        if (!BlackRoseBoss.hasRoseCostume(c_03)) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        if (l2 < costumeChainFinisherUntil) {
            return;
        }
        BlackRoseBoss.startCostumeChainFinisher(c_03, c_02, l2);
        costumeLastTarget = null;
        costumeLastTargetId = 0;
        costumeLastAttackAt = 0L;
    }

    public static boolean renderCostumeFull(c_0 c_02, q_0 q_02) {
        if (c_02 != null && q_02 != null && BlackRoseBoss.hasRoseCostume(c_02) && q_02.a != null) {
            BlackRoseBoss.loadImages();
            if (idleImage != null) {
                long l2 = ServerGameClock.nowMillis();
                if (l2 < costumeChainFinisherUntil) {
                    controlledX = c_02.var_int_p;
                    stableGroundY = c_02.var_int_q;
                    BlackRoseBoss.paintCloneCinematic(q_02.a, c_02, l2, c_02.var_int_q);
                    return true;
                }
                if (l2 < costumeNativeTransformUntil) {
                    return false;
                }
                if (BlackRoseBoss.shouldCostumeIntro(c_02)) {
                    BlackRoseIntroSupport.begin(c_02, l2);
                }
                if (!BlackRoseIntroSupport.renderIfActive(c_02, q_02, l2)) {
                    Graphics graphics = q_02.a;
                    int n2 = c_02.var_int_q;
                    if (!costumeTrackInit) {
                        costumeTrackInit = true;
                        costumeLastX = c_02.var_int_p;
                        costumeLastY = c_02.var_int_q;
                        costumeLastHp = c_02.var_long_c;
                    }
                    if (BlackRoseBoss.abs(c_02.var_int_p - costumeLastX) > 1) {
                        costumeMoveUntil = l2 + 220L;
                    }
                    if (BlackRoseBoss.abs(c_02.var_int_q - costumeLastY) > 2) {
                        costumeAirUntil = l2 + 260L;
                    }
                    if (c_02.var_long_c < costumeLastHp && (costumeAnimType != 11 || l2 >= costumeAnimUntil)) {
                        costumeHitUntil = l2 + 260L;
                    }
                    costumeLastX = c_02.var_int_p;
                    costumeLastY = c_02.var_int_q;
                    costumeLastHp = c_02.var_long_c;
                    BlackRoseBoss.maintainRoseShieldSparking(c_02, l2);
                    if (l2 < costumeAnimUntil) {
                        int n3 = costumeAnimType;
                        switch (n3) {
                            case 1: {
                                BlackRoseBoss.paintCostumeSeq(graphics, atk1Image, ATK1, c_02, l2, n2, costumeAnimStart, 75);
                                break;
                            }
                            case 2: {
                                BlackRoseBoss.ensureAdvancedImages();
                                state = 20;
                                stateAt = costumeAnimStart;
                                BlackRoseBoss.paintBlackKame(graphics, c_02, l2, n2);
                                break;
                            }
                            case 3: {
                                BlackRoseBoss.paintCostumeSeq(graphics, teleportImage, TELEPORT, c_02, l2, n2, costumeAnimStart, 65);
                                break;
                            }
                            case 4: {
                                BlackRoseBoss.paintCostumeSeq(graphics, sparkingImage, SPARKING, c_02, l2, n2, costumeAnimStart, 90);
                                break;
                            }
                            case 5: {
                                long l3 = l2 - costumeAnimStart;
                                if (l3 < 300L) {
                                    BlackRoseBoss.paintCostumeSeq(graphics, godPt1Image, GOD_PT1, c_02, l2, n2, costumeAnimStart, 80);
                                    break;
                                }
                                if (l3 < 620L) {
                                    BlackRoseBoss.paintCostumeSeq(graphics, godPt2Image, GOD_PT2, c_02, l2, n2, costumeAnimStart, 80);
                                    break;
                                }
                                BlackRoseBoss.paintCostumeSeq(graphics, godFinalImage, GOD_FINAL, c_02, l2, n2, costumeAnimStart, 80);
                                break;
                            }
                            case 6: {
                                BlackRoseBoss.paintCostumeSeq(graphics, fierceKickImage, FIERCE_KICK, c_02, l2, n2, costumeAnimStart, 75);
                                break;
                            }
                            case 8: {
                                BlackRoseBoss.paintCostumeHolyVisual(graphics, c_02, l2, n2);
                                return true;
                            }
                            case 9: {
                                BlackRoseBoss.paintCostumeSeq(graphics, atk2Image, ATK2, c_02, l2, n2, costumeAnimStart, 75);
                                return true;
                            }
                            case 10: {
                                BlackRoseBoss.paintCostumeSeq(graphics, atk3Image, ATK3, c_02, l2, n2, costumeAnimStart, 75);
                                return true;
                            }
                            case 11: {
                                BlackRoseBoss.paintCostumeSeq(graphics, mediumImage, MEDIUM, c_02, l2, n2, costumeAnimStart, 80);
                                return true;
                            }
                            case 12: {
                                BlackRoseBoss.paintCostumeSeq(graphics, charge3Image, CHARGE3, c_02, l2, n2, costumeAnimStart, 90);
                                return true;
                            }
                            case 13: {
                                BlackRoseBoss.paintCostumeSeq(graphics, idleImage, IDLE, c_02, l2, n2, 0L, 135);
                                BlackRoseBoss.paintCostumeSeq(graphics, extremeRoseImage, EXTREME_ROSE, c_02, l2, n2, costumeAnimStart, 70);
                                return true;
                            }
                            default: {
                                BlackRoseBoss.paintCostumeSeq(graphics, heavyImage, HEAVY, c_02, l2, n2, costumeAnimStart, 75);
                                break;
                            }
                        }
                    } else if (l2 < costumeHitUntil) {
                        BlackRoseBoss.paintCostumeSeq(graphics, hit1Image, HIT1, c_02, l2, n2, 0L, 90);
                    } else if (l2 < costumeAirUntil) {
                        BlackRoseBoss.paintCostumeSeq(graphics, airLightImage, AIR_LIGHT, c_02, l2, n2, 0L, 85);
                    } else {
                        RoseLayerFix.suppressDashOnMount(c_02);
                        if (l2 < costumeMoveUntil) {
                            BlackRoseBoss.paintCostumeSeq(graphics, dashImage, DASH, c_02, l2, n2, 0L, 65);
                        } else {
                            BlackRoseBoss.paintCostumeSeq(graphics, idleImage, IDLE, c_02, l2, n2, 0L, 135);
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    private static boolean costumeNameHas(String string, String string2) {
        if (string == null) {
            return false;
        }
        if (string2 == null) {
            return false;
        }
        return string.indexOf(string2) >= 0;
    }

    private static void prepareCostumeHoly(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        int n2 = c_02.var_int_x;
        if (n2 == 0) {
            n2 = 1;
        }
        costumeHolyDir = n2;
        costumeHolyStartX = c_02.var_int_p - n2 * 26;
        costumeHolyStartY = c_02.var_int_q - 95;
        c_0 c_03 = c_02.var_a_c_0_a;
        if (c_03 != null) {
            costumeHolyTargetX = c_03.var_int_p;
            costumeHolyTargetY = c_03.var_int_q - 24;
        } else {
            costumeHolyTargetX = c_02.var_int_p + n2 * 220;
            costumeHolyTargetY = c_02.var_int_q - 30;
        }
    }

    private static void paintCostumeHolyVisual(Graphics graphics, c_0 c_02, long l2, int n2) {
        long l3;
        long l4 = stateAt;
        int n3 = controlledX;
        int n4 = stableGroundY;
        int n5 = holyDir;
        int n6 = holyProjStartX;
        int n7 = holyProjStartY;
        int n8 = holyProjTargetX;
        int n9 = holyProjTargetY;
        int n10 = holyFlightMs;
        boolean bl2 = holyThrowInit;
        long l5 = costumeAnimUntil - costumeAnimStart;
        if (l5 <= 0L) {
            l5 = 6000L;
        }
        if ((l3 = (l2 - costumeAnimStart) * 2719L / l5) < 0L) {
            l3 = 0L;
        }
        if (l3 > 2719L) {
            l3 = 2719L;
        }
        long l6 = costumeAnimStart + l3;
        stateAt = costumeAnimStart;
        controlledX = c_02.var_int_p;
        stableGroundY = c_02.var_int_q;
        holyDir = costumeHolyDir;
        holyProjStartX = costumeHolyStartX;
        holyProjStartY = costumeHolyStartY;
        holyProjTargetX = costumeHolyTargetX;
        holyProjTargetY = costumeHolyTargetY;
        holyFlightMs = 1185;
        holyThrowInit = true;
        BlackRoseBoss.paintCostumeZamasuGuaranteed(graphics, c_02, l2, n2);
        BlackRoseBoss.paintHoly(graphics, c_02, l6, n2);
        BlackRoseBoss.paintCostumeZamasuGuaranteed(graphics, c_02, l2, n2);
        stateAt = l4;
        controlledX = n3;
        stableGroundY = n4;
        holyDir = n5;
        holyProjStartX = n6;
        holyProjStartY = n7;
        holyProjTargetX = n8;
        holyProjTargetY = n9;
        holyFlightMs = n10;
        holyThrowInit = bl2;
    }

    private static void costumeSetAnimV3(c_0 c_02, int n2, long l2) {
        if (n2 == 8 && RoseZAssistFx.hasActiveFor(c_02)) {
            return;
        }
        if (c_02 == null) {
            return;
        }
        BlackRoseBoss.prepareCostumeHoly(c_02);
        if (costumeAnimType == n2 && l2 < costumeAnimUntil && l2 - costumeAnimStart > 500L) {
            costumeOriginalUntil = 0L;
            costumeAnimType = n2;
            costumeAnimStart = l2 - 906L;
            costumeAnimUntil = l2 + 720L;
            RoseZAssistFx.begin(c_02);
            return;
        }
        costumeOriginalUntil = 0L;
        costumeAnimType = n2;
        costumeAnimStart = l2;
        costumeAnimUntil = l2 + 3700L;
        RoseZAssistFx.begin(c_02);
    }

    private static void paintCostumeZamasuGuaranteed(Graphics graphics, c_0 c_02, long l2, int n2) {
        long l3;
        if (graphics == null) {
            return;
        }
        if (c_02 == null) {
            return;
        }
        BlackRoseBoss.ensureHolyImages();
        if (holyAssistImage == null) {
            return;
        }
        int n3 = c_02.var_int_x;
        if (n3 == 0) {
            n3 = 1;
        }
        if ((l3 = l2 - costumeAnimStart) < 0L) {
            l3 = 0L;
        }
        int n4 = (int)(l3 * 11L / (costumeAnimUntil - costumeAnimStart));
        BlackRoseBoss.draw(graphics, holyAssistImage, HOLY_ZAMASU[n4], c_02.var_int_p - n3 * 52, n2 - 55, n3, false);
    }

    public static void startCostumeSpiritBombVisual(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        if (!BlackRoseBoss.hasRoseCostume(c_02)) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        costumeOriginalUntil = 0L;
        BlackRoseBoss.prepareCostumeHoly(c_02);
        costumeAnimType = 8;
        costumeAnimStart = l2;
        costumeAnimUntil = l2 + 6000L;
        costumeLastTarget = c_02.var_a_c_0_a;
    }

    public static void nativeSpiritBombFx(int n2, int n3, int n4, int n5) {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 != null && BlackRoseBoss.hasRoseCostume(c_02)) {
            return;
        }
        ax_0.h(n2, n3, n4, n5);
    }

    public static boolean hideNativeSpiritBombParticle() {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return false;
        }
        if (!BlackRoseBoss.hasRoseCostume(c_02)) {
            return false;
        }
        if (c_02.var_a_aK_a == null) {
            return false;
        }
        if (c_02.var_a_aK_a.a == null) {
            return false;
        }
        if (c_02.var_a_aK_a.a.K != 10) {
            return false;
        }
        return c_02.var_boolean_Q || c_02.var_boolean_P;
    }

    public static boolean suppressNativeRoseLayer0(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        if (!BlackRoseBoss.hasRoseCostume(c_02)) {
            return false;
        }
        return ServerGameClock.nowMillis() >= costumeNativeTransformUntil;
    }

    private static void maintainRoseShieldSparking(c_0 c_02, long l2) {
        if (c_02 == null) {
            return;
        }
        if (!c_02.var_boolean_w) {
            return;
        }
        if (l2 < costumeAnimUntil) {
            if (costumeAnimType != 4) {
                return;
            }
        } else if (costumeAnimType != 4) {
            costumeAnimType = 4;
            costumeAnimStart = l2;
        }
        costumeAnimUntil = l2 + 250L;
    }

    public static void onCostumeRevive(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        if (c_0.a_c_0_a() != c_02) {
            return;
        }
        if (!BlackRoseBoss.hasRoseCostume(c_02)) {
            return;
        }
        costumeMoveUntil = 0L;
        costumeAirUntil = 0L;
        costumeLastHp = 0L;
        costumeHitUntil = 0L;
        costumeAnimStart = 0L;
        costumeAnimUntil = 0L;
        costumeLastAttackAt = 0L;
        costumeOriginalUntil = 0L;
        costumeNativeTransformUntil = 0L;
        costumeLastX = 0;
        costumeLastY = 0;
        costumeAnimType = 0;
        costumeLastTargetId = 0;
        costumeHolyDir = 0;
        costumeHolyStartX = 0;
        costumeHolyStartY = 0;
        costumeHolyTargetX = 0;
        costumeHolyTargetY = 0;
        costumeLastTarget = null;
        costumeEquipInit = false;
        costumeTrackInit = false;
        costumeIntroConsumed = true;
    }

    private static boolean isTerminalChainBoss(c_0 c_02) {
        if (RabbitWorldBossHub.isRabbitActor(c_02)) {
            return true;
        }
        if (c_02 == null) {
            return false;
        }
        int n2 = c_02.var_int_z;
        return n2 == -30003 || n2 == -30010 || n2 == -30102 || n2 == -30110 || n2 == -30111 || n2 == -30202;
    }

    private static void startCostumeChainFinisher(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null) {
            return;
        }
        if (c_03 == null) {
            return;
        }
        costumeAnimUntil = 0L;
        costumeHitUntil = 0L;
        costumeChainFinisherUntil = l2 + 9000L;
        controlledX = c_02.var_int_p;
        stableGroundY = c_02.var_int_q;
        stateAt = l2;
        ultTargetX = c_03.var_int_p;
        ultTargetY = c_03.var_int_q;
        c_02.var_int_x = ultDir = c_03.var_int_p >= c_02.var_int_p ? 1 : -1;
        ultHitStage = 0;
        BlackRoseFinisherSupport.startTimelineVisual(c_03, c_02, l2);
    }

    private static void rememberCostumeAttackTarget(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        if (c_0.a_c_0_a() != c_02) {
            return;
        }
        if (!BlackRoseBoss.hasRoseCostume(c_02)) {
            return;
        }
        c_0 c_03 = c_02.var_a_c_0_a;
        if (c_03 == null) {
            return;
        }
        costumeLastTarget = c_03;
        costumeLastTargetId = c_03.var_int_z;
        costumeLastAttackAt = ServerGameClock.nowMillis();
    }

    public static boolean isRoseMakankoVisualActive() {
        block4: {
            block5: {
                c_0 c_02 = c_0.a_c_0_a();
                if (c_02 == null || !BlackRoseBoss.hasRoseCostume(c_02) || costumeAnimType != 8 || ServerGameClock.nowMillis() >= costumeAnimUntil || c_02.var_a_aK_a == null || c_02.var_a_aK_a.a == null) break block4;
                if (c_02.var_a_aK_a.a.K == 1) break block5;
                String string = c_02.var_a_aK_a.a.H;
                if (string == null) {
                    string = c_02.var_a_aK_a.a.I;
                }
                if (string == null || string.indexOf("Makankosappo") < 0) break block4;
            }
            return true;
        }
        return false;
    }

    public static void paintRoseZAssistEffect(q_0 q_02, c_0 c_02, int n2) {
        int n3;
        if (q_02 == null) {
            return;
        }
        if (c_02 == null) {
            return;
        }
        if (q_02.a == null) {
            return;
        }
        BlackRoseBoss.ensureHolyImages();
        if (holyAssistImage == null) {
            return;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 >= HOLY_ZAMASU.length) {
            n2 = HOLY_ZAMASU.length - 1;
        }
        if ((n3 = c_02.var_int_x) == 0) {
            n3 = 1;
        }
        int n4 = c_02.var_int_p - n3 * 52;
        int n5 = c_02.var_int_q - 55;
        BlackRoseBoss.draw(q_02.a, holyAssistImage, HOLY_ZAMASU[n2], n4, n5, n3, false);
    }

    public static void startRoseMakankoCharge(c_0 c_02) {
        if (c_02 == null) {
            return;
        }
        if (c_0.a_c_0_a() != c_02) {
            return;
        }
        if (!BlackRoseBoss.hasRoseCostume(c_02)) {
            return;
        }
        if (c_02.var_a_aK_a == null) {
            return;
        }
        if (c_02.var_a_aK_a.a == null) {
            return;
        }
        String string = c_02.var_a_aK_a.a.H;
        if (string == null) {
            string = c_02.var_a_aK_a.a.I;
        }
        if ((string == null || string.indexOf("Makankosappo") < 0) && c_02.var_a_aK_a.a.K != 1) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        BlackRoseBoss.prepareCostumeHoly(c_02);
        costumeOriginalUntil = 0L;
        costumeAnimType = 8;
        costumeAnimStart = l2;
        costumeAnimUntil = l2 + 3700L;
        RoseZAssistFx.begin(c_02);
    }

    public static boolean suppressNativeRoseLayer(c_0 c_02) {
        return BlackRoseBoss.suppressNativeRoseLayer0(c_02) & (RoseAccessoryFix.isAccessoryPass() ^ true);
    }

    public static boolean isRoseAuraIdle(c_0 c_02) {
        if (c_02 == null) {
            return false;
        }
        if (c_0.a_c_0_a() != c_02) {
            return false;
        }
        if (!BlackRoseBoss.hasRoseCostume(c_02)) {
            return false;
        }
        long l2 = ServerGameClock.nowMillis();
        if (l2 < costumeAnimUntil) {
            return false;
        }
        if (l2 < costumeHitUntil) {
            return false;
        }
        if (l2 < costumeAirUntil) {
            return false;
        }
        if (l2 < costumeMoveUntil) {
            return false;
        }
        if (l2 < costumeChainFinisherUntil) {
            return false;
        }
        if (l2 < costumeNativeTransformUntil) {
            return false;
        }
        if (l2 < costumeOriginalUntil) {
            return false;
        }
        if (c_02.var_boolean_O) {
            return false;
        }
        if (c_02.var_boolean_Q) {
            return false;
        }
        if (c_02.var_boolean_P) {
            return false;
        }
        return !c_02.var_boolean_R;
    }
}

