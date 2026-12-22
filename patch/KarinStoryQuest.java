/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.c_0;
import patch.DH23Access;
import patch.KarinLadder;
import patch.KarinQuestBridge;
import patch.PlayerScope;

public final class KarinStoryQuest {
    private static final String SCOPE = "karin_story_scope";
    private static final String MIG_KEY = "karin_mig1";
    private static boolean scopeReady;
    private static boolean migrated;
    private static c_0 tau;
    private static int tauMode;
    private static long nextMove;
    private static long nextAttack;
    private static final String[][] MAIN;
    private static final String[][][] STEPS;

    private KarinStoryQuest() {
    }

    private static Object player() {
        try {
            return KarinQuestBridge.player();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void sync(Object object, boolean bl2) {
        if (object == null) {
            return;
        }
        try {
            KarinQuestBridge.sync(object, bl2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void scope() {
        try {
            if (!scopeReady || PlayerScope.changed(SCOPE)) {
                KarinStoryQuest.cleanupTau();
                scopeReady = true;
                migrated = false;
            }
        }
        catch (Throwable throwable) {
            scopeReady = true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void migrateIfNeeded() {
        KarinStoryQuest.scope();
        migrated = true;
    }

    public static String[] main(int n2) {
        if (n2 < 8 || n2 > 11) {
            return null;
        }
        return MAIN[n2 - 8];
    }

    public static String[][] steps(int n2) {
        if (n2 < 8 || n2 > 11) {
            return null;
        }
        return STEPS[n2 - 8];
    }

    public static String dialogue(int n2, int n3) {
        if (n2 == 8 && n3 == 2) {
            return "T\u1ed1t l\u1eafm, con l\u00e0m ta b\u1ea5t ng\u1edd \u0111\u1ea5y. B\u00e2y gi\u1edd h\u00e3y \u0111i \u0111\u1ebfn Th\u00e1p Karin";
        }
        if (n2 == 9 && n3 == 0) {
            return "H\u1eafn s\u1eafp \u0111\u1ebfn \u0111\u00e2y, h\u00e3y gi\u00fap ta \u0111\u1ed1i ph\u00f3 v\u1edbi T\u00e0u P\u1ea3y P\u1ea3y. H\u00e3y c\u1ea9n th\u1eadn, h\u1eafn r\u1ea5t m\u1ea1nh.";
        }
        if (n2 == 9 && n3 == 2) {
            return "H\u00e3y mau l\u00ean Th\u00e1p Karin v\u00e0 n\u00f3i chuy\u1ec7n v\u1edbi Th\u1ea7n M\u00e8o Karin";
        }
        if (n2 == 9 && n3 == 3) {
            return "C\u00f3 ph\u1ea3i ng\u01b0\u01a1i v\u1eeba chi\u1ebfn \u0111\u1ea5u v\u1edbi T\u00e0u P\u1ea3y P\u1ea3y kh\u00f4ng?\nTa tuy m\u00f9 nh\u01b0ng c\u00f3 th\u1ec3 \u0111\u1ecdc \u0111\u01b0\u1ee3c \u00fd ngh\u0129 c\u1ee7a ng\u01b0\u01a1i.\nNg\u01b0\u01a1i ch\u01b0a ph\u1ea3i l\u00e0 \u0111\u1ed1i th\u1ee7 c\u1ee7a h\u1eafn \u0111\u00e2u.\nT\u00ecm ta l\u00e0 \u0111\u00fang r\u1ed3i, \u0111\u1ec3 ta d\u1ea1y ng\u01b0\u01a1i v\u00e0i chi\u00eau. Ng\u01b0\u01a1i s\u1eb5n s\u00e0ng ch\u01b0a?";
        }
        if (n2 == 10 && n3 == 2) {
            return "C\u1ea3m \u01a1n \u0111\u00e3 gi\u00fap ch\u00fang t\u00f4i. Xin h\u00e3y nh\u1eadn vi\u00ean ng\u1ecdc r\u1ed3ng 6 sao n\u00e0y nh\u01b0 m\u00f3n qu\u00e0 c\u1ea3m \u01a1n";
        }
        if (n2 == 10 && n3 == 3) {
            return "Ta th\u1eadt s\u1ef1 h\u00e3nh di\u1ec7n v\u1ec1 con. Gi\u1edd ta kh\u00f4ng c\u00f2n g\u00ec \u0111\u1ec3 d\u1ea1y cho con, nh\u01b0ng c\u00f3 ng\u01b0\u1eddi c\u00f2n gi\u1ecfi h\u01a1n ta.\n\u0110\u00f3 l\u00e0 s\u01b0 ph\u1ee5 c\u1ee7a ta %10. Nh\u1ea5t \u0111\u1ecbnh ng\u00e0i s\u1ebd thu nh\u1eadn con l\u00e0m \u0111\u1ec7 t\u1eed, con r\u00e1ng h\u1ecdc th\u00e0nh t\u00e0i nh\u00e9.";
        }
        if (n2 == 11 && n3 == 1) {
            return "Ch\u00e0o c\u1eadu b\u00e9, ch\u00e1u c\u00f3 ph\u1ea3i ch\u00e1u n\u1ed9i \u00f4ng %2 ph\u1ea3i kh\u00f4ng?\nTa c\u0169ng \u0111\u00e3 g\u1eb7p ch\u00e1u m\u1ed9t l\u1ea7n h\u1ed3i ch\u00e1u c\u00f2n b\u00e9 x\u00edu.\nCh\u00e1u mu\u1ed1n ta nh\u1eadn l\u00e0m \u0111\u1ec7 t\u1eed \u00e0? H\u00e3y \u0111i \u0111\u00e1nh m\u1ea5y con %12 \u1edf quanh \u0111\u00e2y th\u1ec3 hi\u1ec7n t\u00e0i n\u0103ng tr\u01b0\u1edbc nh\u00e9.";
        }
        if (n2 == 11 && n3 == 4) {
            return "T\u1ed1t l\u1eafm, b\u00e2y gi\u1edd con \u0111\u00e3 ch\u00ednh th\u1ee9c tr\u1edf th\u00e0nh \u0111\u1ec7 t\u1eed c\u1ee7a ta.\nTa s\u1ebd d\u1ea1y con m\u1ed9t tuy\u1ec7t chi\u00eau \u0111\u1eb7c bi\u1ec7t.\nH\u00e3y ti\u1ebfp t\u1ee5c t\u1eadp luy\u1ec7n \u0111\u1ec3 gia t\u0103ng s\u1ee9c m\u1ea1nh.";
        }
        if (n2 == 11 && n3 == 8) {
            return "Gi\u1edd \u0111\u00e2y s\u1ee9c m\u1ea1nh c\u1ee7a con \u0111\u00e3 ti\u1ebfn b\u1ed9 h\u01a1n r\u1ea5t nhi\u1ec1u r\u1ed3i.\nB\u00e2y gi\u1edd con h\u00e3y v\u1ec1 nh\u00e0 xin \u00f4ng %2 r\u1eb1ng con s\u1ebd v\u00e0o bang h\u1ed9i nh\u00e9.\n\u0110i \u0111i con, n\u00f3i kh\u00e9o l\u00e3o \u1ea5y nh\u00e9.";
        }
        return null;
    }

    public static int specialMapMatch(Object object, int n2) {
        int n3;
        int n4;
        if (object != null) {
            n4 = KarinQuestBridge.task(object);
            n3 = KarinQuestBridge.step(object);
            if (n4 == 9) {
                if (n3 == 2) {
                    if (n2 == 46) {
                        return 1;
                    }
                    return 0;
                }
                return 0;
            }
            if (n4 == 10 && n3 >= 0 && n3 <= 2) {
                return 0;
            }
        }
        if (object == null) {
            return -1;
        }
        n4 = KarinQuestBridge.task(object);
        n3 = KarinQuestBridge.step(object);
        if (n4 == 8 && n3 == 3) {
            return n2 == 47 ? 1 : 0;
        }
        if (n4 == 9 && n3 == 0) {
            return 0;
        }
        if (n4 == 9 && n3 == 2) {
            return n2 == 46 ? 1 : 0;
        }
        if (n4 == 11 && n3 == 0) {
            int n5 = KarinQuestBridge.planet(object) == 0 ? 5 : (KarinQuestBridge.planet(object) == 1 ? 13 : 20);
            return n2 == n5 ? 1 : 0;
        }
        return -1;
    }

    public static boolean canStartKarinChallenge() {
        KarinStoryQuest.migrateIfNeeded();
        Object object = KarinStoryQuest.player();
        if (object == null) {
            return true;
        }
        if (KarinQuestBridge.task(object) > 10) {
            return true;
        }
        return KarinQuestBridge.task(object) == 10 && KarinQuestBridge.step(object) == 0;
    }

    public static boolean canStartYajiroChallenge() {
        KarinStoryQuest.migrateIfNeeded();
        Object object = KarinStoryQuest.player();
        if (object == null) {
            return true;
        }
        return KarinQuestBridge.task(object) > 10 || KarinQuestBridge.task(object) == 10 && KarinQuestBridge.step(object) >= 1;
    }

    public static void onLadderWin(int n2) {
        Object object;
        if (n2 == 0 && (object = KarinStoryQuest.player()) != null && KarinQuestBridge.task(object) == 10 && KarinQuestBridge.step(object) == 0) {
            KarinStoryQuest.setStep(object, 1, "\u0110\u00e3 \u0111\u00e1nh th\u1eafng Th\u1ea7n M\u00e8o. H\u00e3y xu\u1ed1ng R\u1eebng Karin ti\u00eau di\u1ec7t T\u00e0u P\u1ea3y P\u1ea3y.");
        }
    }

    private static void setStep(Object object, int n2, String string) {
        if (object == null) {
            return;
        }
        KarinQuestBridge.setStep(object, n2);
        KarinQuestBridge.setProgress(object, 0);
        KarinStoryQuest.sync(object, false);
        if (string != null && string.length() > 0) {
            DH23Access.message(string);
        }
    }

    private static boolean spawnTau(int n2) {
        if (am.U == null) {
            return false;
        }
        for (int i = am.U.size() - 1; i >= 0; --i) {
            c_0 c_02;
            Object e2 = am.U.elementAt(i);
            if (!(e2 instanceof c_0) || DH23Access.z(c_02 = (c_0)e2) != -309 || !DH23Access.alive(c_02)) continue;
            tau = c_02;
            tauMode = n2;
            nextMove = 0L;
            nextAttack = 0L;
            return true;
        }
        tau = null;
        tauMode = 0;
        return false;
    }

    private static void cleanupTau() {
        tau = null;
        tauMode = 0;
        nextMove = 0L;
        nextAttack = 0L;
    }

    public static long reduceIncoming(c_0 c_02, long l2) {
        if (c_02 == null) {
            return l2;
        }
        if (l2 <= 0L) {
            return l2;
        }
        int n2 = DH23Access.z(c_02);
        if (n2 == -309) {
            Object object = KarinStoryQuest.player();
            if (object != null && KarinQuestBridge.task(object) == 10 && KarinQuestBridge.step(object) == 1) {
                return l2;
            }
            return 0L;
        }
        if (n2 == -308 && l2 > 100L) {
            return 100L;
        }
        return l2;
    }

    public static void onMapEntered(int n2) {
        KarinStoryQuest.migrateIfNeeded();
        Object object = KarinStoryQuest.player();
        if (object != null) {
            if (n2 == 46 && KarinQuestBridge.task(object) == 9 && KarinQuestBridge.step(object) == 2) {
                KarinStoryQuest.setStep(object, 3, "\u0110\u00e3 tho\u00e1t kh\u1ecfi T\u00e0u P\u1ea3y P\u1ea3y. H\u00e3y n\u00f3i chuy\u1ec7n v\u1edbi Th\u1ea7n M\u00e8o Karin.");
            }
            if (n2 != 47) {
                KarinStoryQuest.cleanupTau();
            }
            return;
        }
        KarinStoryQuest.cleanupTau();
    }

    public static void tick() {
        KarinStoryQuest.migrateIfNeeded();
        KarinStoryQuest.repairSkippedKarinChallenge();
        Object object = KarinStoryQuest.player();
        if (object == null) {
            KarinStoryQuest.cleanupTau();
            return;
        }
        int n2 = ba.pU;
        int n3 = KarinQuestBridge.task(object);
        int n4 = KarinQuestBridge.step(object);
        if (n2 == 47 && n3 == 9 && n4 == 1) {
            KarinStoryQuest.spawnTau(1);
            return;
        }
        if (n2 == 47 && n3 == 9 && n4 == 2) {
            KarinStoryQuest.spawnTau(1);
            return;
        }
        if (n2 == 47 && n3 == 10 && n4 == 1) {
            KarinStoryQuest.spawnTau(2);
            return;
        }
        KarinStoryQuest.cleanupTau();
    }

    static {
        MAIN = new String[][]{{"8", "Nhi\u1ec7m v\u1ee5 t\u00ecm ng\u1ecdc", "Ng\u1ecdc r\u1ed3ng 7 sao \u0111ang b\u1ecb b\u1ecdn %14 c\u01b0\u1edbp \u0111i.\n\u0110\u00e1nh b\u1ea1i ch\u00fang \u0111\u1ec3 t\u00ecm l\u1ea1i r\u1ed3i \u0111i t\u00ecm Th\u00e1p Karin.\n- Th\u01b0\u1edfng 15.000 s\u1ee9c m\u1ea1nh\n- Th\u01b0\u1edfng 15.000 ti\u1ec1m n\u0103ng"}, {"9", "Nhi\u1ec7m v\u1ee5 Th\u1ea7n M\u00e8o", "T\u00ecm \u0111\u01b0\u1eddng \u0111\u1ebfn Karin\nN\u00f3i chuy\u1ec7n v\u1edbi B\u00f2 M\u1ed9ng\nKhi \u0111\u1ee5ng \u0111\u1ed9 T\u00e0u P\u1ea3y P\u1ea3y h\u00e3y mau ch\u00f3ng bay l\u00ean Th\u00e1p Karin"}, {"10", "Nhi\u1ec7m v\u1ee5 Th\u1ea7n M\u00e8o", "H\u1ecdc v\u00f5 v\u1edbi Th\u1ea7n M\u00e8o\nXu\u1ed1ng R\u1eebng Karin ti\u00eau di\u1ec7t T\u00e0u P\u1ea3y P\u1ea3y\n\u0110em ng\u1ecdc v\u1ec1 cho \u00f4ng %2\n- Th\u01b0\u1edfng 15.000 s\u1ee9c m\u1ea1nh\n- Th\u01b0\u1edfng 15.000 ti\u1ec1m n\u0103ng"}, {"11", "Nhi\u1ec7m v\u1ee5 b\u00e1i s\u01b0", "T\u00ecm \u0111\u01b0\u1eddng t\u1edbi %11, tr\u00f2 chuy\u1ec7n v\u1edbi %10 v\u00e0 xin l\u00e0m \u0111\u1ec7 t\u1eed. Sau \u0111\u00f3 ti\u1ebfp t\u1ee5c t\u1eadp luy\u1ec7n \u0111\u1ea1t c\u00e1c m\u1ed1c s\u1ee9c m\u1ea1nh."}};
        STEPS = new String[][][]{{{"8", "\u0110\u1ea1t 40.000 s\u1ee9c m\u1ea1nh", "1", "\u0110\u1ea1t 40.000 s\u1ee9c m\u1ea1nh", "-1", "-1", "30"}, {"8", "T\u00ecm vi\u00ean ng\u1ecdc r\u1ed3ng 7 sao", "1", "T\u00ecm vi\u00ean ng\u1ecdc r\u1ed3ng 7 sao", "-1", "-3", "31"}, {"8", "\u0110em ng\u1ecdc v\u1ec1 cho %2", "1", "T\u00ecm th\u1ea5y vi\u00ean ng\u1ecdc r\u1ed3ng 7 sao r\u1ed3i, \u0111em v\u1ec1 cho %2 n\u00e0o!", "-2", "-2", "32"}, {"8", "T\u00ecm Th\u00e1p Karin", "1", "", "-1", "47", "33"}}, {{"9", "N\u00f3i chuy\u1ec7n v\u1edbi B\u00f2 M\u1ed9ng", "1", "", "17", "47", "34"}, {"9", "\u0110\u1ee5ng \u0111\u1ed9 T\u00e0u P\u1ea3y P\u1ea3y", "1", "", "-1", "47", "35"}, {"9", "B\u1ecf ch\u1ea1y l\u00ean Th\u00e1p Karin", "1", "", "-1", "46", "36"}, {"9", "N\u00f3i chuy\u1ec7n v\u1edbi Th\u1ea7n M\u00e8o", "1", "", "18", "46", "37"}}, {{"10", "\u0110\u00e1nh th\u1eafng Th\u1ea7n M\u00e8o", "1", "", "-1", "46", "38"}, {"10", "Ti\u00eau di\u1ec7t T\u00e0u P\u1ea3y P\u1ea3y", "1", "", "-1", "47", "39"}, {"10", "N\u00f3i chuy\u1ec7n v\u1edbi B\u00f2 M\u1ed9ng", "1", "", "17", "47", "40"}, {"10", "B\u00e1o c\u00e1o v\u1edbi %2", "1", "", "-2", "-2", "41"}}, {{"11", "L\u00ean \u0111\u01b0\u1eddng", "1", "", "-1", "-9", "38"}, {"11", "Ch\u00e0o h\u1ecfi %10", "1", "H\u00e3y t\u1edbi g\u1eb7p %10, \u00f4ng \u1ea5y \u0111ang \u0111\u1ee9ng kia k\u00eca", "-5", "-9", "39"}, {"11", "\u0110\u1ea1t 200k s\u1ee9c m\u1ea1nh", "1", "Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 ho\u00e0n th\u00e0nh nhi\u1ec7m v\u1ee5 !", "-1", "-1", "40"}, {"11", "Di\u1ec7t 10 con %12", "10", "Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 ho\u00e0n th\u00e0nh nhi\u1ec7m v\u1ee5 !", "-1", "-9", "41"}, {"11", "B\u00e1o c\u00e1o v\u1edbi %10", "1", "Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 ho\u00e0n th\u00e0nh nhi\u1ec7m v\u1ee5 !", "-5", "-9", "42"}, {"11", "\u0110\u1ea1t 500k s\u1ee9c m\u1ea1nh", "1", "Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 ho\u00e0n th\u00e0nh nhi\u1ec7m v\u1ee5 !", "-1", "-1", "43"}, {"11", "\u0110\u1ea1t 550k s\u1ee9c m\u1ea1nh", "1", "Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 ho\u00e0n th\u00e0nh nhi\u1ec7m v\u1ee5 !", "-1", "-1", "44"}, {"11", "\u0110\u1ea1t 600k s\u1ee9c m\u1ea1nh", "1", "Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 ho\u00e0n th\u00e0nh nhi\u1ec7m v\u1ee5 !", "-1", "-1", "45"}, {"11", "B\u00e1o c\u00e1o v\u1edbi %10", "1", "", "-5", "-9", "46"}}};
    }

    public static void onTauDamagedPlayer(int n2, long l2) {
        if (n2 == -309 && l2 > 0L && ba.pU == 47) {
            KarinStoryQuest.migrateIfNeeded();
            Object object = KarinStoryQuest.player();
            if (object != null && KarinQuestBridge.task(object) == 9 && KarinQuestBridge.step(object) == 1) {
                KarinStoryQuest.setStep(object, 2, "T\u00e0u P\u1ea3y P\u1ea3y qu\u00e1 m\u1ea1nh! H\u00e3y mau ch\u1ea1y l\u00ean Th\u00e1p Karin.");
            }
        }
    }

    public static void onKarinTalk(Object object, int n2, int n3) {
        if (object != null && n2 == 18 && n3 == 46) {
            KarinStoryQuest.migrateIfNeeded();
            if (KarinQuestBridge.task(object) == 9 && KarinQuestBridge.step(object) == 3) {
                DH23Access.message("C\u00f3 ph\u1ea3i ng\u01b0\u01a1i v\u1eeba chi\u1ebfn \u0111\u1ea5u v\u1edbi T\u00e0u P\u1ea3y P\u1ea3y kh\u00f4ng?\nNg\u01b0\u01a1i ch\u01b0a ph\u1ea3i l\u00e0 \u0111\u1ed1i th\u1ee7 c\u1ee7a h\u1eafn \u0111\u00e2u.\nT\u00ecm ta l\u00e0 \u0111\u00fang r\u1ed3i, \u0111\u1ec3 ta d\u1ea1y ng\u01b0\u01a1i v\u00e0i chi\u00eau. H\u00e3y th\u00e1ch \u0111\u1ea5u v\u1edbi ta ngay n\u00e0o!");
                KarinQuestBridge.setTask(object, 10);
                KarinQuestBridge.setStep(object, 0);
                KarinQuestBridge.setProgress(object, 0);
                KarinQuestBridge.sync(object, false);
                KarinLadder.ensureKarinStoryStage();
            }
        }
    }

    public static void repairSkippedKarinChallenge() {
        KarinLadder.repairSkippedStoryKarin();
    }

    public static void onStoryNpcTalk(Object object, int n2, int n3) {
        block2: {
            int n4;
            int n5;
            block6: {
                block5: {
                    block4: {
                        int n6;
                        int n7;
                        block3: {
                            if (object == null) break block2;
                            KarinStoryQuest.migrateIfNeeded();
                            n7 = KarinQuestBridge.task(object);
                            n6 = KarinQuestBridge.step(object);
                            if (n7 != 10) break block3;
                            if (n6 == 2 && n2 == 17 && n3 == 47) {
                                KarinStoryQuest.setStep(object, 3, KarinStoryQuest.dialogue(10, 2));
                            }
                            break block2;
                        }
                        if (n7 != 11 || n6 != 1) break block2;
                        int n8 = KarinQuestBridge.planet(object);
                        if (n8 == 0) break block4;
                        if (n8 == 1) break block5;
                        n5 = 15;
                        n4 = 20;
                        break block6;
                    }
                    n5 = 13;
                    n4 = 5;
                    break block6;
                }
                n5 = 14;
                n4 = 13;
            }
            if (n2 == n5 && n3 == n4) {
                KarinStoryQuest.setStep(object, 2, KarinStoryQuest.dialogue(11, 1));
            }
        }
    }

    public static void afterTauKilled() {
        int n2;
        Object object = KarinStoryQuest.player();
        if (object != null && KarinQuestBridge.task(object) == 10 && (n2 = KarinQuestBridge.step(object)) >= 1 && n2 <= 3) {
            KarinStoryQuest.setStep(object, 2, "H\u00e3y n\u00f3i chuy\u1ec7n v\u1edbi B\u00f2 M\u1ed9ng tr\u01b0\u1edbc khi tr\u1edf v\u1ec1 b\u00e1o c\u00e1o.");
        }
    }
}

