/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.A;
import a.a.F;
import a.a.H;
import a.a.O;
import a.a.S;
import a.a.a.c_0;
import a.a.aa;
import a.a.d_0;
import a.a.r_0;
import a.am;
import a.ba;
import a.bm_0;
import a.bv_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import patch.BeastSecretBase;
import patch.BrolyMap214;
import patch.DH23Access;
import patch.KKRBridge;
import patch.KKRDH23;
import patch.KKRSuperLeagueExact;
import patch.KKRTierCup;
import patch.KaioLimitMenu;
import patch.OsinKilisBuff;
import patch.ServerGameClock;

public final class DH23 {
    private static int superTargetRank;
    private static boolean botActive;
    private static boolean preparing;
    private static long prepareUntil;
    private static long fightUntil;
    private static long hudDeadline;
    private static int hudKey;
    private static boolean menuBhmSubmenu;
    private static boolean menuEnergyConfirmSubmenu;

    private DH23() {
    }

    private static H player() {
        try {
            r_0 r_02 = r_0.a();
            return r_02 == null ? null : r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static int getRewardLevel() {
        return ba.pU == 186 ? KKRDH23.getRewardLevel() : 0;
    }

    public static int getOpponent() {
        return ba.pU == 186 ? KKRDH23.getOpponent() : 1;
    }

    public static boolean isBotActive() {
        if (KKRTierCup.isBotActive()) {
            return true;
        }
        if (ba.pU != 186) {
            if (ba.pU != 113) {
                return false;
            }
        } else {
            return KKRDH23.isBotActive();
        }
        return KKRSuperLeagueExact.isBotActive();
    }

    public static boolean isRuntimeActive() {
        if (KKRTierCup.isRuntimeActive()) {
            return true;
        }
        if (ba.pU != 186) {
            if (ba.pU != 113) {
                return false;
            }
        } else {
            return KKRDH23.isRuntimeActive();
        }
        return KKRSuperLeagueExact.isRuntimeActive();
    }

    public static boolean pauseBossAI() {
        if (KKRTierCup.pauseBossAI()) {
            return true;
        }
        if (ba.pU != 186) {
            if (ba.pU != 113) {
                return false;
            }
        } else {
            return KKRDH23.pauseBossAI();
        }
        return KKRSuperLeagueExact.pauseBossAI();
    }

    public static boolean blockPlayerAttack(a.c_0 c_02) {
        if (KKRTierCup.blockPlayerAttack(c_02)) {
            return true;
        }
        if (ba.pU != 186) {
            if (ba.pU != 113) {
                return false;
            }
        } else {
            return KKRDH23.blockPlayerAttack(c_02);
        }
        return KKRSuperLeagueExact.blockPlayerAttack(c_02);
    }

    public static boolean blockBossDamage(int n2) {
        if (KKRTierCup.blockBossDamage(n2)) {
            return true;
        }
        if (ba.pU != 186) {
            if (ba.pU != 113) {
                return false;
            }
        } else {
            return KKRDH23.blockBossDamage(n2);
        }
        return KKRSuperLeagueExact.blockBossDamage(n2);
    }

    public static boolean isPreparingState() {
        if (KKRTierCup.isPreparing()) {
            return true;
        }
        if (ba.pU == 186) {
            return KKRDH23.isPreparingState();
        }
        if (ba.pU == 113) {
            return KKRSuperLeagueExact.isPreparing();
        }
        return false;
    }

    public static long getPrepareUntilState() {
        if (KKRTierCup.isRuntimeActive()) {
            return KKRTierCup.prepareUntil();
        }
        if (ba.pU == 186) {
            return KKRDH23.getPrepareUntilState();
        }
        if (ba.pU == 113) {
            return KKRSuperLeagueExact.prepareUntil();
        }
        return 0L;
    }

    public static String getOpponentName() {
        if (KKRTierCup.isRuntimeActive()) {
            return KKRTierCup.opponentName();
        }
        if (ba.pU == 186) {
            return KKRDH23.getOpponentName();
        }
        if (ba.pU == 113) {
            return KKRSuperLeagueExact.opponentName();
        }
        return "\u0110\u1ed1i th\u1ee7";
    }

    public static void showGuide() {
        KKRDH23.showGuide();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean handleNpcPacket(byte[] byArray) {
        int n2;
        int n3;
        block6: {
            block7: {
                if (KKRDH23.handleNpcPacket(byArray)) {
                    return true;
                }
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                n3 = dataInputStream.readUnsignedShort();
                n2 = dataInputStream.readUnsignedByte();
                if (n3 != 23 || ba.pU != 52) break block6;
                if (n2 != 1) break block7;
                return KKRTierCup.menuHandleSelect(23, 52, n2);
            }
            return KKRTierCup.menuHandleSelect(23, 52, n2);
        }
        try {
            if (n3 != 22 || ba.pU != 113) return F.m0(byArray);
            DH23.handleSuperMenu(n2);
            return true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return F.m0(byArray);
    }

    private static void applyPrepareEffect(a.c_0 c_02, boolean bl2) {
        if (c_02 == null) {
            return;
        }
        DH23Access.setV(c_02, true);
        DH23Access.setAc(c_02, 10);
        DH23Access.setAd(c_02, 10);
        DH23Access.setO(c_02, ServerGameClock.nowMillis());
        DH23Access.setI(c_02, true);
        if (bl2) {
            DH23Access.setScreenLock(true);
        }
    }

    private static void clearPrepareEffect(a.c_0 c_02, boolean bl2) {
        if (c_02 == null) {
            return;
        }
        DH23Access.setV(c_02, false);
        DH23Access.setAc(c_02, 0);
        DH23Access.setAd(c_02, 0);
        DH23Access.setI(c_02, false);
        if (bl2) {
            DH23Access.setScreenLock(false);
        }
    }

    public static void tick() {
        KKRTierCup.tick();
        KKRDH23.tick();
        if (ba.pU != 186) {
            KKRSuperLeagueExact.tick();
        }
    }

    public static void loseCurrent(String string) {
        if (KKRTierCup.isRuntimeActive()) {
            KKRTierCup.lose(string);
            return;
        }
        if (ba.pU == 186) {
            KKRDH23.loseCurrent(string);
            return;
        }
        KKRSuperLeagueExact.lose(string);
    }

    public static void onBossDeadRouter(a.c_0 c_02) {
        if (KKRTierCup.onBossDead(c_02)) {
            return;
        }
        if (ba.pU == 186) {
            KKRDH23.onBossDeadRouter(c_02);
            return;
        }
        if (KKRSuperLeagueExact.onBossDead(c_02)) {
            return;
        }
        d_0.tm$bossDead0(c_02);
    }

    private static void handleSuperMenu(int n2) {
        KKRSuperLeagueExact.handleMenu(n2);
    }

    private static void resetSuper(boolean bl2) {
        KKRSuperLeagueExact.reset(bl2);
    }

    private static int ratio1000(long l2, long l3) {
        if (l3 <= 0L || l2 <= 0L) {
            return 0;
        }
        if (l2 >= l3) {
            return 1000;
        }
        long l4 = l2 * 1000L / l3;
        if (l4 < 1L) {
            l4 = 1L;
        }
        if (l4 > 1000L) {
            l4 = 1000L;
        }
        return (int)l4;
    }

    private static String playerName() {
        Object object;
        try {
            object = DH23Access.name(DH23Access.player());
            if (object != null && ((String)object).length() > 0) {
                return object;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        object = DH23.player();
        return object != null && ((H)object).r != null ? ((H)object).r : "\u0110\u1ea5u th\u1ee7";
    }

    private static void installHud(a.c_0 c_02, a.c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || l2 <= 0L) {
            return;
        }
        long l3 = l2 - ServerGameClock.nowMillis();
        if (l3 < 1000L) {
            l3 = 1000L;
        }
        int n2 = (int)Math.min(32760L, (l3 + 999L) / 1000L);
        bm_0 bm_02 = new bm_0(0, 113, DH23.playerName(), DH23.getOpponentName(), 1000, (short)n2);
        bm_02.aK = l2 - (long)n2 * 1000L;
        bm_02.ri = DH23.ratio1000(DH23Access.hp(c_02), DH23Access.maxHp(c_02));
        bm_02.rj = DH23.ratio1000(DH23Access.hp(c_03), DH23Access.maxHp(c_03));
        bm_02.rk = 4;
        bm_02.rl = 6;
        bm_02.rm = 1;
        bm_02.rn = 0;
        bm_02.ro = 0;
        am.var_a_bm_0_a = bm_02;
        am.md = 1;
        hudDeadline = l2;
        hudKey = superTargetRank;
    }

    private static void syncHud(a.c_0 c_02, a.c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null) {
            return;
        }
        if (am.var_a_bm_0_a == null || hudDeadline != l2 || hudKey != superTargetRank) {
            DH23.installHud(c_02, c_03, l2);
            return;
        }
        try {
            am.var_a_bm_0_a.ri = DH23.ratio1000(DH23Access.hp(c_02), DH23Access.maxHp(c_02));
            am.var_a_bm_0_a.rj = DH23.ratio1000(DH23Access.hp(c_03), DH23Access.maxHp(c_03));
            am.var_a_bm_0_a.hx = DH23.playerName();
            am.var_a_bm_0_a.hy = DH23.getOpponentName();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void clearHud() {
        try {
            if (am.var_a_bm_0_a != null && am.var_a_bm_0_a.ad == 113) {
                am.var_a_bm_0_a = null;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        hudDeadline = 0L;
        hudKey = -1;
    }

    public static int head(a.c_0 c_02) {
        if (ba.pU == 186) {
            return KKRDH23.head(c_02);
        }
        if (ba.pU == 113) {
            return KKRSuperLeagueExact.head();
        }
        return DH23Access.head(c_02);
    }

    public static int body(a.c_0 c_02) {
        if (ba.pU == 186) {
            return KKRDH23.body(c_02);
        }
        if (ba.pU == 113) {
            return KKRSuperLeagueExact.body();
        }
        return DH23Access.body(c_02);
    }

    public static int leg(a.c_0 c_02) {
        if (ba.pU == 186) {
            return KKRDH23.leg(c_02);
        }
        if (ba.pU == 113) {
            return KKRSuperLeagueExact.leg();
        }
        return DH23Access.leg(c_02);
    }

    public static int[][] skillsBase() {
        return new int[][]{{0, 1, 320, 100}, {1, 1, 650, 100}, {3, 1, 280, 100}};
    }

    public static int[][] skills() {
        if (ba.pU == 186) {
            return KKRDH23.skills();
        }
        if (ba.pU == 113) {
            return KKRSuperLeagueExact.skills();
        }
        return DH23.skillsBase();
    }

    public static boolean kkrShouldLose(a.c_0 c_02) {
        return false;
    }

    public static synchronized void debugClearTime() {
        KKRDH23.debugClearTime();
        KKRSuperLeagueExact.debugClearTime();
    }

    private static c_0.a superMenu() {
        return (c_0.a)KKRSuperLeagueExact.menu();
    }

    private static c_0.a menuBhmMenu(int n2, int n3, H h) {
        if (n2 != 21 || n3 != 42 && n3 != 43 && n3 != 44) {
            return null;
        }
        menuBhmSubmenu = false;
        return new c_0.a("Ng\u01b0\u01a1i t\u00ecm ta c\u00f3 vi\u1ec7c g\u00ec?", new String[]{"C\u1eeda h\u00e0ng b\u00f9a", "N\u00e2ng c\u1ea5p\nV\u1eadt ph\u1ea9m", "N\u00e2ng c\u1ea5p\nB\u00f4ng tai\nPorata", "M\u1edf ch\u1ec9 s\u1ed1\nB\u00f4ng tai\nPorata", "L\u00e0m ph\u00e9p\nNh\u1eadp \u0111\u00e1", "Nh\u1eadp\nNg\u1ecdc R\u1ed3ng"}, new int[]{0, 11, 11, 11, 11, 11}, new int[]{0, 510, 521, 522, 512, 513});
    }

    private static void menuShowBHMSubmenu() {
        try {
            bv_0 bv_02 = am.a((short)21);
            if (bv_02 == null) {
                menuBhmSubmenu = false;
                return;
            }
            am.a(new String[]{"B\u00f9a 1 gi\u1edd", "B\u00f9a 8 gi\u1edd", "B\u00f9a 1 th\u00e1ng"}, bv_02);
            KKRBridge.npcMenuText("C\u1eeda h\u00e0ng b\u00f9a", bv_02);
        }
        catch (Throwable throwable) {
            menuBhmSubmenu = false;
        }
    }

    public static boolean menuHandleSelect(int n2, int n3, int n4) {
        if (KKRTierCup.menuHandleSelect(n2, n3, n4)) {
            return true;
        }
        if (KKRDH23.menuHandleSelect(n2, n3, n4)) {
            return true;
        }
        if (n2 == 23 && n3 == 52) {
            if (n4 == 1) {
                DH23.resetSuper(true);
                aa.d(113, 384, 360);
                return true;
            }
            return n4 == 3;
        }
        if (n2 == 22 && n3 == 113) {
            DH23.handleSuperMenu(n4);
            return true;
        }
        if (OsinKilisBuff.handleSelect(n2, n3, n4)) {
            return true;
        }
        if (n2 == 44 && n3 == 52) {
            if (menuEnergyConfirmSubmenu) {
                menuEnergyConfirmSubmenu = false;
                if (n4 == 0) {
                    S.i(165, F.energyMapPos(165), 5);
                }
                return true;
            }
            if (n4 == 1) {
                menuEnergyConfirmSubmenu = true;
                DH23.menuShowEnergyConfirm();
                return true;
            }
        }
        menuEnergyConfirmSubmenu = false;
        if (KaioLimitMenu.handle(n2, n3, n4)) {
            return true;
        }
        if (n2 != 21 || n3 != 42 && n3 != 43 && n3 != 44) {
            return false;
        }
        if (menuBhmSubmenu) {
            menuBhmSubmenu = false;
            if (n4 == 0) {
                O.ap(6);
            } else if (n4 == 1) {
                O.ap(7);
            } else if (n4 == 2) {
                O.ap(8);
            }
            return true;
        }
        if (n4 == 0) {
            menuBhmSubmenu = true;
            DH23.menuShowBHMSubmenu();
            return true;
        }
        return false;
    }

    public static c_0.a menuAppendEnergy(c_0.a a2) {
        int n2 = a2.aH.length;
        String[] stringArray = new String[n2 + 1];
        int[] nArray = new int[n2 + 1];
        int[] nArray2 = new int[n2 + 1];
        System.arraycopy(a2.aH, 0, stringArray, 0, n2);
        System.arraycopy(a2.df, 0, nArray, 0, n2);
        System.arraycopy(a2.dg, 0, nArray2, 0, n2);
        stringArray[n2] = "B\u00ecnh h\u1ebft\nn\u0103ng l\u01b0\u1ee3ng";
        nArray[n2] = 3;
        nArray2[n2] = 165;
        return new c_0.a(a2.hY, stringArray, nArray, nArray2);
    }

    public static c_0.a menuRoute(int n2, int n3, H h) {
        if (n2 == 111 && n3 == 203) {
            return DH23.ruinsTrunksMenu();
        }
        Object object = KKRTierCup.menuRoute(n2, n3, h);
        if (object != null) {
            return (c_0.a)object;
        }
        c_0.a a2 = KKRDH23.menuRoute(n2, n3, h);
        if (a2 != null) {
            return a2;
        }
        c_0.a a3 = DH23.menuBhmMenu(n2, n3, h);
        if (a3 != null) {
            return a3;
        }
        if (n2 == 22 && n3 == 113) {
            return DH23.superMenu();
        }
        c_0.a a4 = c_0.a0(n2, n3, h);
        a4 = DH23.appendCalichRuinsMenu(a4, n2, n3);
        if (n2 == 44 && n3 == 52 && a4 != null) {
            return DH23.menuAppendEnergy(a4);
        }
        return a4;
    }

    private static void menuShowEnergyConfirm() {
        if (!DH23.energyGate()) {
            return;
        }
        try {
            bv_0 bv_02 = am.a((short)44);
            if (bv_02 == null) {
                menuEnergyConfirmSubmenu = false;
                return;
            }
            am.a(new String[]{"OK", "T\u1eeb ch\u1ed1i"}, bv_02);
            KKRBridge.npcMenuText("Cadic \u0111\u00e3 b\u1ecb ph\u00f9 th\u1ee7y Babidi th\u00f4i mi\u00ean h\u00e3y mang B\u00ecnh H\u1ebft N\u0103ng L\u01b0\u1ee3ng \u0111\u1ebfn h\u00fat c\u1ea1n n\u0103ng l\u01b0\u1ee3ng t\u00e0 \u00e1c trong c\u1eadu \u1ea5y", bv_02);
        }
        catch (Throwable throwable) {
            menuEnergyConfirmSubmenu = false;
        }
    }

    private static boolean energyGate() {
        H h = DH23.player();
        if (h == null || !h.gN || h.aZ != 1) {
            menuEnergyConfirmSubmenu = false;
            DH23Access.message("C\u1ea7n c\u00f3 \u0111\u1ec7 t\u1eed Mab\u01b0 \u0111\u1ec3 v\u00e0o khu v\u1ef1c n\u00e0y.");
            return false;
        }
        if (h.cj < 40000000000L) {
            menuEnergyConfirmSubmenu = false;
            DH23Access.message("\u0110\u1ec7 t\u1eed Mab\u01b0 c\u1ea7n \u0111\u1ea1t \u00edt nh\u1ea5t 40 t\u1ec9 s\u1ee9c m\u1ea1nh.");
            return false;
        }
        return true;
    }

    public static c_0.a appendCalichRuinsMenu(c_0.a a2, int n2, int n3) {
        if (a2 != null && n2 == 38 && (n3 == 27 || n3 == 28 || n3 == 29 || n3 == 102) && a2.aH != null && a2.df != null && a2.dg != null) {
            int n4 = a2.aH.length;
            String[] stringArray = new String[n4 + 1];
            int[] nArray = new int[n4 + 1];
            int[] nArray2 = new int[n4 + 1];
            System.arraycopy(a2.aH, 0, stringArray, 0, n4);
            System.arraycopy(a2.df, 0, nArray, 0, n4);
            System.arraycopy(a2.dg, 0, nArray2, 0, n4);
            stringArray[n4] = "\u0110\u1ebfn T\u01b0\u01a1ng lai\nhoang t\u00e0n";
            nArray[n4] = 4;
            nArray2[n4] = 201;
            return new c_0.a(a2.hY, stringArray, nArray, nArray2);
        }
        return a2;
    }

    public static void patchRuinsNpcTemplates(String[][] stringArray) {
        if (stringArray != null && stringArray.length > 94) {
            String[] stringArray2 = new String[]{"111", "Trunks", "270", "271", "272", "1364"};
            stringArray[93] = stringArray2;
            stringArray2 = new String[]{"112", "Mai", "1258", "1259", "1260", "11417"};
            stringArray[94] = stringArray2;
        }
    }

    private static c_0.a ruinsTrunksMenu() {
        return new c_0.a("C\u1eadu mu\u1ed1n quay v\u1ec1 qu\u00e1 kh\u1ee9 ch\u1ee9?", new String[]{"Quay v\u1ec1\nQu\u00e1 kh\u1ee9", "T\u1eeb ch\u1ed1i"}, new int[]{4, 0}, new int[]{5, 0});
    }

    private static void fmSetMob(int n2, int n3, String string, long l2, int n4, int n5, int n6, int n7) {
        if (m.var_a_A_arr_a[n2] == null) {
            m.var_a_A_arr_a[n2] = new A();
        }
        A a2 = m.var_a_A_arr_a[n2];
        a2.y = (byte)n3;
        a2.v = string;
        a2.H = l2;
        a2.w = (byte)n4;
        a2.x = (byte)n5;
        a2.z = (byte)n6;
        a2.A = (byte)n7;
    }

    private static void fmPutMap(String[][] stringArray, int n2, String string, String string2, String string3, String string4) {
        String[] stringArray2 = new String[]{String.valueOf(n2), string, "10", "15", "[0,2,100,23,8]", "0", "2", "100", "23", "8", string2, string3, string4, "0"};
        stringArray[n2] = stringArray2;
    }

    public static void patchRobotMobTemplate() {
        if (m.var_a_A_arr_a == null || m.var_a_A_arr_a.length < 139) {
            A[] aArray = new A[139];
            if (m.var_a_A_arr_a != null) {
                System.arraycopy(m.var_a_A_arr_a, 0, aArray, 0, m.var_a_A_arr_a.length);
            }
            m.var_a_A_arr_a = aArray;
        }
        DH23.fmSetMob(119, 1, "Robot tu\u1ea7n tra h\u1ecfng", 5000000L, 100, 2, 25, 5);
        DH23.fmSetMob(120, 4, "Drone trinh s\u00e1t h\u1ecfng", 3000000L, 120, 3, 13, 5);
        DH23.fmSetMob(121, 1, "Robot c\u1eadn chi\u1ebfn ph\u1ebf li\u1ec7u", 7000000L, 90, 3, 25, 7);
        DH23.fmSetMob(122, 4, "Drone c\u1ea3m t\u1eed", 2500000L, 140, 4, 13, 8);
        DH23.fmSetMob(123, 1, "Turret di \u0111\u1ed9ng", 8000000L, 60, 1, 47, 8);
        DH23.fmSetMob(124, 1, "Robot ph\u00f2ng v\u1ec7 Capsule", 10000000L, 110, 2, 43, 8);
        DH23.fmSetMob(125, 4, "Drone b\u1ea3o v\u1ec7 Capsule", 6000000L, 130, 3, 43, 7);
        DH23.fmSetMob(126, 1, "B\u00f3ng th\u1ea7n kh\u00ed", 12000000L, 100, 3, 47, 9);
        DH23.fmSetMob(127, 4, "B\u00f3ng th\u1ea7n kh\u00ed bay", 8000000L, 140, 3, 47, 9);
        DH23.fmSetMob(128, 1, "Ph\u00e2n th\u00e2n Black", 8000000L, 33, 2, 43, 5);
        DH23.fmSetMob(129, 4, "Ph\u00e2n th\u00e2n Black bay", 5000000L, 33, 2, 43, 5);
        DH23.fmSetMob(130, 1, "M\u1ea3nh th\u1ea7n kh\u00ed Zamasu", 8000000L, 100, 3, 43, 7);
        DH23.fmSetMob(131, 4, "Th\u1ea7n kh\u00ed Zamasu b\u1ea5t \u1ed5n", 5000000L, 140, 4, 47, 9);
        DH23.fmSetMob(132, 1, "Turret di \u0111\u1ed9ng", 8000000L, 110, 3, 48, 8);
        DH23.fmSetMob(133, 4, "Drone trinh s\u00e1t", 5000000L, 135, 4, 44, 10);
        DH23.fmSetMob(134, 4, "Con m\u1eaft th\u1ea7n kh\u00ed", 5000000L, 125, 4, 46, 11);
        DH23.fmSetMob(135, 1, "Robot ph\u00f2ng v\u1ec7 Capsule Mk-II", 10000000L, 115, 3, 43, 8);
        DH23.fmSetMob(136, 4, "Drone Capsule Sentinel", 6000000L, 135, 4, 43, 8);
        DH23.fmSetMob(137, 1, "B\u00f3ng th\u1ea7n kh\u00ed Zamasu", 12000000L, 105, 3, 47, 9);
        DH23.fmSetMob(138, 4, "B\u00f3ng th\u1ea7n kh\u00ed Zamasu bay", 8000000L, 145, 4, 47, 10);
    }

    public static void patchRuinsMap(String[][] stringArray) {
        BrolyMap214.installMap(stringArray);
        BeastSecretBase.installMap(stringArray);
        if (stringArray != null && stringArray.length > 210) {
            DH23.fmPutMap(stringArray, 201, "T\u01b0\u01a1ng lai hoang t\u00e0n", "[\\\"[\\\"Ph\u00eda \u0110\u00f4ng hoang t\u00e0n\\\",1992,408,2016,432,0,0,202,60,432]\\\"]", "[\"[119,80,5000000,360,432]\",\"[119,80,5000000,680,432]\",\"[119,80,5000000,1050,432]\",\"[119,80,5000000,1430,432]\",\"[119,80,5000000,1740,432]\",\"[120,80,3000000,520,300]\",\"[120,80,3000000,900,270]\",\"[120,80,3000000,1320,310]\",\"[120,80,3000000,1650,280]\"]", "[]");
            DH23.fmPutMap(stringArray, 202, "Ph\u00eda \u0110\u00f4ng hoang t\u00e0n", "[\\\"[\\\"T\u01b0\u01a1ng lai hoang t\u00e0n\\\",0,408,24,432,0,0,201,1956,432]\\\",\\\"[\\\"Ph\u00eda T\u00e2y hoang t\u00e0n\\\",1992,408,2016,432,0,0,206,60,432]\\\"]", "[\"[119,82,5000000,330,432]\",\"[119,82,5000000,760,432]\",\"[119,82,5000000,1210,432]\",\"[119,82,5000000,1680,432]\",\"[121,82,7000000,520,432]\",\"[121,82,7000000,980,432]\",\"[121,82,7000000,1450,432]\",\"[121,82,7000000,1850,432]\",\"[120,82,3000000,620,285]\",\"[120,82,3000000,1120,300]\",\"[120,82,3000000,1580,275]\"]", "[]");
            DH23.fmPutMap(stringArray, 206, "Ph\u00eda T\u00e2y hoang t\u00e0n", "[\\\"[\\\"Ph\u00eda \u0110\u00f4ng hoang t\u00e0n\\\",0,408,24,432,0,0,202,1956,432]\\\",\\\"[\\\"Ph\u00eda Nam hoang t\u00e0n\\\",1992,408,2016,432,0,0,207,60,432]\\\"]", "[\"[128,84,8000000,300,432]\",\"[128,84,8000000,520,432]\",\"[128,84,8000000,750,432]\",\"[128,84,8000000,980,432]\",\"[128,84,8000000,1210,432]\",\"[128,84,8000000,1440,432]\",\"[128,84,8000000,1680,432]\",\"[128,84,8000000,1900,432]\",\"[129,84,5000000,420,285]\",\"[129,84,5000000,850,305]\",\"[129,84,5000000,1280,275]\",\"[129,84,5000000,1710,295]\"]", "[]");
            DH23.fmPutMap(stringArray, 207, "Ph\u00eda Nam hoang t\u00e0n", "[\\\"[\\\"Ph\u00eda T\u00e2y hoang t\u00e0n\\\",0,408,24,432,0,0,206,1956,432]\\\",\\\"[\\\"Ph\u00eda B\u1eafc hoang t\u00e0n\\\",1992,408,2016,432,0,0,208,60,432]\\\"]", "[\"[128,86,8000000,300,432]\",\"[128,86,8000000,620,432]\",\"[128,86,8000000,950,432]\",\"[128,86,8000000,1280,432]\",\"[128,86,8000000,1640,432]\",\"[129,86,5000000,480,285]\",\"[129,86,5000000,1450,290]\",\"[130,86,8000000,790,432]\",\"[130,86,8000000,1840,432]\",\"[131,86,5000000,1170,275]\"]", "[]");
            DH23.fmPutMap(stringArray, 208, "Ph\u00eda B\u1eafc hoang t\u00e0n", "[\\\"[\\\"Ph\u00eda Nam hoang t\u00e0n\\\",0,408,24,432,0,0,207,1956,432]\\\",\\\"[\\\"Ga ng\u1ea7m Kh\u00e1ng chi\u1ebfn\\\",1992,408,2016,432,0,0,203,60,432]\\\"]", "[\"[132,88,8000000,320,432]\",\"[132,88,8000000,620,432]\",\"[132,88,8000000,920,432]\",\"[132,88,8000000,1220,432]\",\"[132,88,8000000,1520,432]\",\"[132,88,8000000,1820,432]\",\"[133,88,5000000,500,295]\",\"[133,88,5000000,880,275]\",\"[133,88,5000000,1260,300]\",\"[133,88,5000000,1640,285]\"]", "[]");
            DH23.fmPutMap(stringArray, 203, "Ga ng\u1ea7m Kh\u00e1ng chi\u1ebfn", "[\\\"[\\\"Ph\u00eda B\u1eafc hoang t\u00e0n\\\",0,408,24,432,0,0,208,1956,432]\\\",\\\"[\\\"Capsule Corp hoang t\u00e0n\\\",1992,408,2016,432,0,0,204,60,432]\\\"]", "[]", "[[112,840,432],[111,1180,432]]");
            DH23.fmPutMap(stringArray, 204, "Capsule Corp hoang t\u00e0n", "[\\\"[\\\"Ga ng\u1ea7m Kh\u00e1ng chi\u1ebfn\\\",0,408,24,432,0,0,203,1956,432]\\\",\\\"[\\\"C\u0103n c\u1ee9 Zamasu\\\",1992,408,2016,432,0,0,205,60,432]\\\"]", "[\"[135,92,10000000,300,432]\",\"[135,92,10000000,540,432]\",\"[135,92,10000000,780,432]\",\"[135,92,10000000,1030,432]\",\"[135,92,10000000,1280,432]\",\"[135,92,10000000,1530,432]\",\"[135,92,10000000,1810,432]\",\"[136,92,6000000,420,285]\",\"[136,92,6000000,760,305]\",\"[136,92,6000000,1100,275]\",\"[136,92,6000000,1450,300]\",\"[136,92,6000000,1780,280]\"]", "[]");
            DH23.fmPutMap(stringArray, 205, "C\u0103n c\u1ee9 Zamasu", "[\\\"[\\\"Capsule Corp hoang t\u00e0n\\\",0,408,24,432,0,0,204,1956,432]\\\",\\\"[\\\"\u0110\u1ea1i l\u1ed9 Zamasu\\\",1992,408,2016,432,0,0,210,60,432]\\\"]", "[\"[137,95,12000000,330,432]\",\"[137,95,12000000,690,432]\",\"[137,95,12000000,1060,432]\",\"[137,95,12000000,1430,432]\",\"[137,95,12000000,1800,432]\",\"[138,95,8000000,500,285]\",\"[138,95,8000000,1180,275]\",\"[138,95,8000000,1680,295]\",\"[134,95,6000000,880,250]\",\"[130,95,8000000,1540,432]\",\"[131,95,5000000,1930,270]\"]", "[]");
            DH23.fmPutMap(stringArray, 210, "\u0110\u1ea1i l\u1ed9 Zamasu", "[\\\"[\\\"C\u0103n c\u1ee9 Zamasu\\\",0,408,24,432,0,0,205,1956,432]\\\",\\\"[\\\"\u0110\u1ea1i l\u1ed9 giao chi\u1ebfn\\\",1992,408,2016,432,0,0,209,60,432]\\\"]", "[]", "[]");
            DH23.fmPutMap(stringArray, 209, "\u0110\u1ea1i l\u1ed9 giao chi\u1ebfn", "[\\\"[\\\"\u0110\u1ea1i l\u1ed9 Zamasu\\\",0,408,24,432,0,0,210,1956,432]\\\"]", "[]", "[]");
        }
    }
}

