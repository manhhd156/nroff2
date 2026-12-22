/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.W;
import a.aK;
import a.aa_0;
import a.ai_0;
import a.am;
import a.an_0;
import a.ba;
import a.c_0;
import a.u_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Calendar;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.SuperLeagueAccess;
import patch.SuperLeagueActorRuntime;
import patch.SuperLeagueCombat;
import patch.SuperLeagueRingOut;
import patch.SuperLeagueSpawn;
import patch.SuperLeagueVariety;
import patch.TournamentSelfDestructScope;

public final class KKRSuperLeagueExact {
    private static final int MAGIC = 1263750194;
    private static final int VERSION = 2;
    private static final int MAP = 113;
    private static final int BOT_Z = -20001;
    private static final long PREP_MS = 5000L;
    private static final long FIGHT_MS = 180000L;
    private static final String TITLE_TOP = "Top 100 Cao Th\u1ee7";
    private static final String TITLE_PICK = "Ch\u1ecdn \u0111\u1ed1i th\u1ee7";
    private static final String GUIDE = "Gi\u1ea3i Si\u00eau H\u1ea1ng m\u1edf 24/7. C\u00f3 99 cao th\u1ee7, ng\u01b0\u1eddi ch\u01a1i m\u1edbi b\u1eaft \u0111\u1ea7u \u1edf h\u1ea1ng 100. Th\u1eafng s\u1ebd \u0111\u1ed5i h\u1ea1ng v\u1edbi \u0111\u1ed1i th\u1ee7; thua gi\u1eef nguy\u00ean h\u1ea1ng. M\u1ed7i tr\u1eadn k\u00e9o d\u00e0i 180 gi\u00e2y. Trong Top 10 kh\u00f4ng \u0111\u01b0\u1ee3c th\u00e1ch \u0111\u1ea5u cao h\u01a1n qu\u00e1 2 h\u1ea1ng. Th\u01b0\u1edfng ng\u00e0y: h\u1ea1ng 1 nh\u1eadn 600 ng\u1ecdc, h\u1ea1ng 2-10 nh\u1eadn 120, h\u1ea1ng 11-20 nh\u1eadn 30, h\u1ea1ng 21-50 nh\u1eadn 10.";
    private static final String[] NAME = new String[]{"Mr. Hollywood", "DucTiep", "PiLong", "tuanlong", "PeterGriffin", "tphucv", "Th\u1eafng Ng\u1ecdt", "Hisam", "Cer", "EiuAPhuc", "Vincent", "Hachiware", "songoku999", "zzVegetaZz", "kenpro123", "ngocrongvip", "hoangtuvn", "satthu69", "blackgoku", "kamehame", "superbroly", "jirenTop", "beerusVN", "gogeta2005", "vegitoBlue", "mabu2000", "piccoloPro", "trunks2012", "krillin99", "yamchaVIP", "tien123", "chaos2009", "panCute", "gotenksPro", "futureboy", "thanhkiem", "longden99", "huydiet", "phongthan", "tieuquy", "meomeo123", "gaubong99", "chienthan", "thienlong", "hacknao", "nobitaVN", "xuka2008", "chaienPro", "dekhiem", "soidaica", "anhhung123", "sieunhanDo", "rongden", "rongvang", "rongxanh", "satthukid", "luffyVN", "zoro999", "sanjiPro", "ace2010", "narutovn", "sasuke999", "itachiPro", "madaraVN", "minato123", "kakashi88", "obito2000", "painPro", "gaaraVN", "boruto99", "gameover", "tryhardVN", "noobmaster", "prokiller", "bossmini", "chickenPro", "afkplayer", "lagqua", "ping999", "farmthue", "traidat01", "namekpro", "xaydaVIP", "bunmaCute", "chichi2000", "android17", "android18", "cellmax", "freezaPro", "coolerVN", "omega999", "shenronVN", "porungaPro", "kaioshin", "whisVN", "zenoTop", "grandpriest", "gamer2k", "vipcuoicung"};
    private static final int[] KKR_HEAD_SET = new int[]{950, 31, 30, 27, 64, 32, 32};
    private static final int[] KKR_BODY_SET = new int[]{951, 157, 157, 147, 71, 67, 10};
    private static final int[] KKR_LEG_SET = new int[]{952, 158, 158, 148, 72, 68, 11};
    private static final long[] HP = KKRSuperLeagueExact.buildHp();
    private static final long[] KI = KKRSuperLeagueExact.buildKi();
    private static final long[] ATK = KKRSuperLeagueExact.buildAtk();
    private static final int[] ARMOR = KKRSuperLeagueExact.buildArmor();
    private static final long[] POWER = KKRSuperLeagueExact.buildPower();
    private static final int[] HEAD = KKRSuperLeagueExact.buildHeads();
    private static final int[] BODY = KKRSuperLeagueExact.buildBodies();
    private static final int[] LEG = KKRSuperLeagueExact.buildLegs();
    private static final int[] slots = new int[100];
    private static boolean loaded;
    private static String loadedKey;
    private static int tickets;
    private static int wins;
    private static int losses;
    private static long dailyStamp;
    private static boolean active;
    private static boolean preparing;
    private static long prepareUntil;
    private static long fightUntil;
    private static int targetRank;
    private static int originRank;
    private static int targetProfile;
    private static c_0 bot;

    private static long curve(int n2, long l2, long l3) {
        long l4 = 99L - (long)n2;
        long l5 = l2 + (l3 - l2) * l4 * l4 / 9604L;
        if (n2 == 1) {
            return l5;
        }
        l5 /= 3L;
        if (n2 >= 50) {
            l5 /= 6L;
        }
        return l5;
    }

    private static long[] buildHp() {
        long[] lArray = new long[99];
        for (int i = 1; i <= 99; ++i) {
            lArray[i - 1] = KKRSuperLeagueExact.curve(i, 5000000L, 100000000L);
        }
        lArray[0] = 100000000L;
        return lArray;
    }

    private static long[] buildKi() {
        long[] lArray = new long[99];
        for (int i = 0; i < 99; ++i) {
            lArray[i] = HP[i];
        }
        return lArray;
    }

    private static long[] buildAtk() {
        long[] lArray = new long[99];
        for (int i = 1; i <= 99; ++i) {
            lArray[i - 1] = KKRSuperLeagueExact.curve(i, 10000L, 100000L);
        }
        lArray[0] = 100000L;
        return lArray;
    }

    private static int[] buildArmor() {
        int[] nArray = new int[99];
        for (int i = 1; i <= 99; ++i) {
            nArray[i - 1] = (int)KKRSuperLeagueExact.curve(i, 100L, 1000L);
        }
        nArray[0] = 1000;
        return nArray;
    }

    private static long[] buildPower() {
        long[] lArray = new long[99];
        for (int i = 0; i < 99; ++i) {
            lArray[i] = HP[i] + KI[i] + ATK[i] * 100L + (long)ARMOR[i] * 1000L;
        }
        return lArray;
    }

    private static int setIndexForProfile(int n2) {
        if (n2 == 0) {
            return 0;
        }
        return (n2 - 1) % KKR_HEAD_SET.length;
    }

    private static int[] buildHeads() {
        int[] nArray = new int[99];
        for (int i = 0; i < 99; ++i) {
            nArray[i] = SuperLeagueVariety.head(i + 1);
        }
        return nArray;
    }

    private static int[] buildBodies() {
        int[] nArray = new int[99];
        for (int i = 0; i < 99; ++i) {
            nArray[i] = SuperLeagueVariety.body(i + 1);
        }
        return nArray;
    }

    private static int[] buildLegs() {
        int[] nArray = new int[99];
        for (int i = 0; i < 99; ++i) {
            nArray[i] = SuperLeagueVariety.leg(i + 1);
        }
        return nArray;
    }

    private KKRSuperLeagueExact() {
    }

    private static String stateKey() {
        return PlayerScope.key("kkr_super_exact_v2");
    }

    private static void defaults() {
        for (int i = 0; i < 99; ++i) {
            KKRSuperLeagueExact.slots[i] = i + 1;
        }
        KKRSuperLeagueExact.slots[99] = 0;
        tickets = 3;
        wins = 0;
        losses = 0;
        dailyStamp = 0L;
    }

    private static boolean validSlots() {
        boolean[] blArray = new boolean[100];
        for (int i = 0; i < 100; ++i) {
            int n2 = slots[i];
            if (n2 < 0 || n2 > 99 || blArray[n2]) {
                return false;
            }
            blArray[n2] = true;
        }
        return true;
    }

    private static synchronized void ensureLoaded() {
        String string = KKRSuperLeagueExact.stateKey();
        if (loaded && string.equals(loadedKey)) {
            return;
        }
        KKRSuperLeagueExact.defaults();
        try {
            DataInputStream dataInputStream;
            byte[] byArray = KKRBridge.rmsRead(string);
            if (byArray != null && byArray.length > 0 && (dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray))).readInt() == 1263750194 && dataInputStream.readInt() == 2) {
                tickets = dataInputStream.readInt();
                wins = dataInputStream.readInt();
                losses = dataInputStream.readInt();
                dailyStamp = dataInputStream.readLong();
                for (int i = 0; i < 100; ++i) {
                    KKRSuperLeagueExact.slots[i] = dataInputStream.readInt();
                }
                if (!KKRSuperLeagueExact.validSlots()) {
                    KKRSuperLeagueExact.defaults();
                }
                if (tickets < 0) {
                    tickets = 0;
                }
                if (tickets > 3) {
                    tickets = 3;
                }
            }
        }
        catch (Throwable throwable) {
            KKRSuperLeagueExact.defaults();
        }
        loaded = true;
        loadedKey = string;
    }

    private static synchronized void save() {
        KKRSuperLeagueExact.ensureLoaded();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1263750194);
            dataOutputStream.writeInt(2);
            dataOutputStream.writeInt(tickets);
            dataOutputStream.writeInt(wins);
            dataOutputStream.writeInt(losses);
            dataOutputStream.writeLong(dailyStamp);
            for (int i = 0; i < 100; ++i) {
                dataOutputStream.writeInt(slots[i]);
            }
            dataOutputStream.flush();
            KKRBridge.rmsWrite(KKRSuperLeagueExact.stateKey(), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int rank0() {
        for (int i = 0; i < 100; ++i) {
            if (slots[i] != 0) continue;
            return i + 1;
        }
        return 100;
    }

    public static int rank() {
        KKRSuperLeagueExact.ensureLoaded();
        return KKRSuperLeagueExact.rank0();
    }

    private static int profileAt(int n2) {
        return n2 >= 1 && n2 <= 100 ? slots[n2 - 1] : -1;
    }

    private static boolean sameDay(long l2, long l3) {
        if (l2 <= 0L || l3 <= 0L) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(l2);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(l3);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    private static synchronized void refreshDaily() {
        KKRSuperLeagueExact.ensureLoaded();
        long l2 = ServerGameClock.nowMillis();
        if (dailyStamp == 0L) {
            dailyStamp = l2;
            KKRSuperLeagueExact.save();
            return;
        }
        if (KKRSuperLeagueExact.sameDay(dailyStamp, l2)) {
            return;
        }
        int n2 = KKRSuperLeagueExact.rank0();
        int n3 = 0;
        if (n2 == 1) {
            n3 = 600;
        } else if (n2 >= 2 && n2 <= 10) {
            n3 = 120;
        } else if (n2 >= 11 && n2 <= 20) {
            n3 = 30;
        } else if (n2 >= 21 && n2 <= 50) {
            n3 = 10;
        }
        try {
            if (n3 > 0) {
                Object object = KKRBridge.player();
                KKRBridge.setPlayerGem(object, KKRBridge.playerGem(object) + n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (tickets < 3) {
            ++tickets;
        }
        dailyStamp = l2;
        KKRSuperLeagueExact.save();
        try {
            KKRBridge.savePlayer();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static Object menu() {
        KKRSuperLeagueExact.refreshDaily();
        int n2 = KKRSuperLeagueExact.rank0();
        String string = tickets > 0 ? "Mi\u1ec5n ph\u00ed\nC\u00f2n " + tickets + " v\u00e9" : "Thi \u0111\u1ea5u";
        String string2 = "\u0110\u1ea1i h\u1ed9i v\u00f5 thu\u1eadt Si\u00eau H\u1ea1ng\ndi\u1ec5n ra 24/7 k\u1ec3 c\u1ea3 ng\u00e0y l\u1ec5 v\u00e0 ch\u1ee7 nh\u1eadt\nH\u1ea1ng hi\u1ec7n t\u1ea1i:" + n2;
        String[] stringArray = new String[]{"Top 100\nCao Th\u1ee7", "H\u01b0\u1edbng d\u1eabn\nth\u00eam", string, "\u01afu ti\u00ean\n\u0111\u1ea5u ngay", "V\u1ec1\n\u0110\u1ea1i H\u1ed9i\nV\u00f5 Thu\u1eadt"};
        int[] nArray = new int[]{5, 5, 5, 5, 5};
        int[] nArray2 = new int[]{0, 0, 0, 0, 0};
        try {
            Class<?> clazz = Class.forName("a.a.a.C$a");
            Constructor<?> constructor = clazz.getConstructor(String.class, String[].class, int[].class, int[].class);
            return constructor.newInstance(string2, stringArray, nArray, nArray2);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static void handleMenu(int n2) {
        KKRSuperLeagueExact.refreshDaily();
        if (n2 == 0) {
            KKRSuperLeagueExact.showList(0);
            return;
        }
        if (n2 == 1) {
            try {
                Class<?> clazz = Class.forName("a.a.Z");
                Method method = clazz.getMethod("c", Integer.TYPE, String.class);
                method.invoke(null, 22, GUIDE);
            }
            catch (Throwable throwable) {
                SuperLeagueAccess.message(GUIDE);
            }
            return;
        }
        if (n2 == 2) {
            if (KKRSuperLeagueExact.rank0() <= 1) {
                SuperLeagueAccess.message("B\u1ea1n \u0111ang \u1edf h\u1ea1ng 1.");
            } else {
                KKRSuperLeagueExact.showList(1);
            }
            return;
        }
        if (n2 == 3) {
            int n3 = KKRSuperLeagueExact.rank0();
            if (n3 <= 1) {
                SuperLeagueAccess.message("B\u1ea1n \u0111ang \u1edf h\u1ea1ng 1.");
            } else {
                KKRSuperLeagueExact.start(n3 - 1);
            }
            return;
        }
        if (n2 == 4) {
            KKRSuperLeagueExact.reset(true);
            KKRBridge.teleport(52, 335, 336);
        }
    }

    private static String rewardText(int n2) {
        if (n2 == 1) {
            return "+600 ng\u1ecdc/ ng\u00e0y";
        }
        if (n2 >= 2 && n2 <= 10) {
            return "+120 ng\u1ecdc/ ng\u00e0y";
        }
        if (n2 >= 11 && n2 <= 20) {
            return "+30 ng\u1ecdc/ ng\u00e0y";
        }
        if (n2 >= 21 && n2 <= 50) {
            return "+10 ng\u1ecdc/ ng\u00e0y";
        }
        return "";
    }

    private static String pname(int n2) {
        return n2 >= 1 && n2 <= 99 ? NAME[n2 - 1] : "";
    }

    private static String fmt(long l2) {
        try {
            return u_0.c(l2);
        }
        catch (Throwable throwable) {
            return Long.toString(l2);
        }
    }

    public static String nameForRank(int n2) {
        KKRSuperLeagueExact.ensureLoaded();
        int n3 = KKRSuperLeagueExact.profileAt(n2);
        if (n3 == 0) {
            c_0 c_02 = SuperLeagueAccess.player();
            String string = c_02 == null ? null : SuperLeagueAccess.name(c_02);
            return string == null || string.length() == 0 ? "B\u1ea1n" : string;
        }
        return KKRSuperLeagueExact.pname(n3);
    }

    private static an_0 rowFor(int n2) {
        an_0 an_02 = new an_0();
        an_02.mS = n2;
        an_02.mQ = -1;
        int n3 = KKRSuperLeagueExact.profileAt(n2);
        if (n3 == 0) {
            c_0 c_02 = SuperLeagueAccess.player();
            if (c_02 != null) {
                an_02.mR = SuperLeagueAccess.id(c_02);
                an_02.mP = SuperLeagueAccess.head(c_02);
                an_02.H = (short)SuperLeagueAccess.body(c_02);
                an_02.I = (short)SuperLeagueAccess.leg(c_02);
            }
            an_02.ah = KKRSuperLeagueExact.nameForRank(n2);
            long l2 = c_02 == null ? 0L : SuperLeagueAccess.maxHp(c_02);
            long l3 = c_02 == null ? 0L : SuperLeagueAccess.attack(c_02);
            an_02.aj = "HP:" + KKRSuperLeagueExact.fmt(l2) + "\nS\u1ee9c \u0111\u00e1nh:" + KKRSuperLeagueExact.fmt(l3) + "\nGi\u00e1p:0\nTh\u1eafng/Thua: " + wins + "/" + losses;
        } else {
            int n4 = n3 - 1;
            an_02.mR = 990000 + n3;
            an_02.mP = HEAD[n4];
            an_02.H = (short)BODY[n4];
            an_02.I = (short)LEG[n4];
            an_02.ah = NAME[n4];
            an_02.aj = "HP:" + KKRSuperLeagueExact.fmt(HP[n4]) + "\nS\u1ee9c \u0111\u00e1nh:" + KKRSuperLeagueExact.fmt(ATK[n4]) + "\nGi\u00e1p:" + ARMOR[n4] + "\nTh\u1eafng/Thua: 0/0";
        }
        an_02.ai = KKRSuperLeagueExact.rewardText(n2);
        return an_02;
    }

    public static void showList(int n2) {
        block6: {
            KKRSuperLeagueExact.ensureLoaded();
            try {
                aa_0 aa_02 = KKRSuperLeagueExact.screen();
                if (aa_02 == null || aa_02.G == null) {
                    throw new Exception();
                }
                aa_02.G.aL();
                int n3 = KKRSuperLeagueExact.rank0();
                int n4 = n2 == 0 ? 1 : Math.max(1, n3 - 5);
                int n5 = n2 == 0 ? 100 : Math.min(100, n3 + 5);
                for (int i = n4; i <= n5; ++i) {
                    aa_02.G.b(KKRSuperLeagueExact.rowFor(i));
                }
                KKRSuperLeagueExact.setScreenTitle(aa_02, n2 == 0 ? TITLE_TOP : TITLE_PICK);
                aa_02.f((byte)0);
                aa_02.bq();
            }
            catch (Throwable throwable) {
                if (n2 == 0) {
                    StringBuffer stringBuffer = new StringBuffer("TOP 100 CAO TH\u1ee6\n");
                    for (int i = 1; i <= 100; ++i) {
                        stringBuffer.append(i).append('.').append(KKRSuperLeagueExact.nameForRank(i));
                        if (i >= 100) continue;
                        stringBuffer.append('\n');
                    }
                    SuperLeagueAccess.message(stringBuffer.toString());
                }
                int n6 = KKRSuperLeagueExact.rank0();
                if (n6 <= 1) break block6;
                KKRSuperLeagueExact.start(n6 - 1);
            }
        }
    }

    public static boolean onListAction(int n2, Object object) {
        if (n2 != 9999 || !(object instanceof an_0) || ba.pU != 113) {
            return false;
        }
        try {
            aa_0 aa_02 = KKRSuperLeagueExact.screen();
            String string = KKRSuperLeagueExact.getScreenTitle(aa_02);
            if (aa_02 == null || string == null) {
                return false;
            }
            an_0 an_02 = (an_0)object;
            if (TITLE_PICK.equals(string)) {
                try {
                    aa_02.bJ();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                KKRSuperLeagueExact.start(an_02.mS);
                return true;
            }
            if (TITLE_TOP.equals(string)) {
                SuperLeagueAccess.message("Kh\u00f4ng th\u1ec3 th\u00e1ch \u0111\u1ea5u trong danh s\u00e1ch Top 100");
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static int gems() {
        try {
            Object object = KKRBridge.player();
            return KKRBridge.playerGem(object);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static void setGems(int n2) {
        try {
            Object object = KKRBridge.player();
            KKRBridge.setPlayerGem(object, Math.max(0, n2));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void start(int n2) {
        KKRSuperLeagueExact.ensureLoaded();
        KKRSuperLeagueExact.refreshDaily();
        if (ba.pU != 113) {
            return;
        }
        if (active) {
            SuperLeagueAccess.message("B\u1ea1n \u0111ang thi \u0111\u1ea5u.");
            return;
        }
        int n3 = KKRSuperLeagueExact.rank0();
        if (n2 < 1 || n2 > 100 || n2 >= n3 || KKRSuperLeagueExact.profileAt(n2) == 0) {
            SuperLeagueAccess.message("Kh\u00f4ng th\u1ec3 th\u00e1ch \u0111\u1ea5u \u0111\u1ed1i th\u1ee7 n\u00e0y.");
            return;
        }
        if (n2 < 10 && n3 - n2 > 2) {
            SuperLeagueAccess.message("Kh\u00f4ng th\u1ec3 thi \u0111\u1ea5u tr\u00ean m\u00ecnh 2 h\u1ea1ng");
            return;
        }
        if (tickets <= 0 && KKRSuperLeagueExact.gems() < 1) {
            SuperLeagueAccess.message("B\u1ea1n kh\u00f4ng \u0111\u1ee7 ng\u1ecdc, c\u00f2n thi\u1ebfu 1 ng\u1ecdc n\u1eefa");
            return;
        }
        originRank = n3;
        targetRank = n2;
        targetProfile = KKRSuperLeagueExact.profileAt(n2);
        active = true;
        preparing = true;
        if (!KKRSuperLeagueExact.spawn()) {
            active = false;
            preparing = false;
            targetRank = 0;
            targetProfile = 0;
            SuperLeagueAccess.message("Kh\u00f4ng th\u1ec3 t\u1ea1o \u0111\u1ed1i th\u1ee7 Si\u00eau H\u1ea1ng.");
        }
    }

    private static aa_0 screen() {
        try {
            Field[] fieldArray = ai_0.class.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"a".equals(field.getName()) || field.getType() != aa_0.class) continue;
                field.setAccessible(true);
                Object object = field.get(null);
                if (!(object instanceof aa_0)) continue;
                return (aa_0)object;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void setScreenTitle(aa_0 aa_02, String string) {
        if (aa_02 == null) {
            return;
        }
        try {
            Field[] fieldArray = aa_0.class.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"S".equals(field.getName()) || field.getType() != String.class) continue;
                field.setAccessible(true);
                field.set(aa_02, string);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static String getScreenTitle(aa_0 aa_02) {
        if (aa_02 == null) {
            return null;
        }
        try {
            Field[] fieldArray = aa_0.class.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"S".equals(field.getName()) || field.getType() != String.class) continue;
                field.setAccessible(true);
                Object object = field.get(aa_02);
                return object instanceof String ? (String)object : null;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static boolean startActor() {
        return SuperLeagueActorRuntime.spawn();
    }

    private static void stopActor() {
        SuperLeagueActorRuntime.cleanup();
    }

    private static void setLong(Object object, String string, long l2) {
        try {
            Field[] fieldArray = object.getClass().getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != Long.TYPE) continue;
                field.setAccessible(true);
                field.setLong(object, l2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setInt(Object object, String string, int n2) {
        try {
            Field[] fieldArray = object.getClass().getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != Integer.TYPE) continue;
                field.setAccessible(true);
                field.setInt(object, n2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setByte(Object object, String string, byte by2) {
        try {
            Field[] fieldArray = object.getClass().getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!string.equals(field.getName()) || field.getType() != Byte.TYPE) continue;
                field.setAccessible(true);
                field.setByte(object, by2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static c_0 findActor() {
        return SuperLeagueActorRuntime.find();
    }

    private static void move(c_0 c_02, int n2, int n3) {
        if (c_02 == null) {
            return;
        }
        SuperLeagueAccess.setX(c_02, n2);
        SuperLeagueAccess.setY(c_02, n3);
        KKRSuperLeagueExact.setInt(c_02, "g", n2);
        KKRSuperLeagueExact.setInt(c_02, "h", n3);
    }

    private static void invokeDH(String string, Class[] classArray, Object[] objectArray) {
    }

    private static void prepareEffect(c_0 c_02, boolean bl2) {
    }

    private static void clearEffect(c_0 c_02, boolean bl2) {
    }

    private static void hud(c_0 c_02, c_0 c_03, long l2) {
    }

    private static void hudSync(c_0 c_02, c_0 c_03, long l2) {
    }

    private static void hudClear() {
    }

    private static void mirror() {
    }

    private static Object nativeScreen() {
        AccessibleObject accessibleObject;
        int n2;
        AccessibleObject[] accessibleObjectArray;
        try {
            accessibleObjectArray = am.class.getDeclaredMethods();
            for (n2 = 0; n2 < accessibleObjectArray.length; ++n2) {
                accessibleObject = accessibleObjectArray[n2];
                if (!"a".equals(((Method)accessibleObject).getName()) || ((Method)accessibleObject).getParameterTypes().length != 0 || ((Method)accessibleObject).getReturnType() != am.class) continue;
                ((Method)accessibleObject).setAccessible(true);
                return ((Method)accessibleObject).invoke(null, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            accessibleObjectArray = am.class.getDeclaredFields();
            for (n2 = 0; n2 < accessibleObjectArray.length; ++n2) {
                accessibleObject = accessibleObjectArray[n2];
                if (!"a".equals(((Field)accessibleObject).getName()) || ((Field)accessibleObject).getType() != am.class) continue;
                ((Field)accessibleObject).setAccessible(true);
                return ((Field)accessibleObject).get(null);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static void nativeArenaStart() {
        try {
            Object object = KKRSuperLeagueExact.nativeScreen();
            if (object != null) {
                Method method = object.getClass().getMethod("al", new Class[0]);
                method.invoke(object, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void nativeFightTimerStart() {
        try {
            Object object = KKRSuperLeagueExact.nativeScreen();
            if (object != null) {
                Method method = object.getClass().getMethod("cZ", new Class[0]);
                method.invoke(object, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void nativeFightTimerStop() {
        try {
            Object object = KKRSuperLeagueExact.nativeScreen();
            if (object == null) {
                return;
            }
            Field field = object.getClass().getDeclaredField("ms");
            field.setAccessible(true);
            field.setInt(object, 0);
            field = object.getClass().getDeclaredField("al");
            field.setAccessible(true);
            field.setLong(object, 0L);
            field = object.getClass().getDeclaredField("am");
            field.setAccessible(true);
            field.setLong(object, 0L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean spawn() {
        return SuperLeagueSpawn.start();
    }

    public static void tick() {
        if (!active) {
            return;
        }
        if (ba.pU != 113) {
            KKRSuperLeagueExact.finish(false, "Thua r\u1ed3i");
            return;
        }
        c_0 c_02 = SuperLeagueAccess.player();
        if (c_02 == null) {
            return;
        }
        c_0 c_03 = KKRSuperLeagueExact.findActor();
        if (c_03 != null) {
            bot = c_03;
        }
        if (SuperLeagueAccess.hp(c_02) <= 0L || !SuperLeagueAccess.alive(c_02)) {
            KKRSuperLeagueExact.finish(false, "Thua r\u1ed3i");
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        if (preparing) {
            if (bot == null) {
                KKRSuperLeagueExact.finish(false, "Thua r\u1ed3i");
                return;
            }
            if (l2 >= prepareUntil) {
                preparing = false;
                prepareUntil = 0L;
                KKRSuperLeagueExact.setByte(c_02, "e", (byte)3);
                KKRSuperLeagueExact.setByte(bot, "e", (byte)3);
                KKRSuperLeagueExact.hudClear();
                KKRSuperLeagueExact.mirror();
                KKRSuperLeagueExact.nativeFightTimerStart();
                try {
                    c_02.a("OK");
                }
                catch (Throwable throwable) {
                    SuperLeagueAccess.message("OK");
                }
            }
            return;
        }
        if (SuperLeagueRingOut.isOut(c_02)) {
            KKRSuperLeagueExact.finish(false, "R\u01a1i kh\u1ecfi s\u00e0n \u0111\u1ea5u");
            return;
        }
        if (bot != null) {
            SuperLeagueCombat.tick(bot, c_02, l2);
        }
        if (bot == null || SuperLeagueAccess.hp(bot) <= 0L || !SuperLeagueAccess.alive(bot)) {
            KKRSuperLeagueExact.finish(true, null);
            return;
        }
        if (l2 >= fightUntil) {
            KKRSuperLeagueExact.finish(false, "H\u1ebft th\u1eddi gian thi \u0111\u1ea5u");
        }
    }

    public static void lose(String string) {
        if (active) {
            KKRSuperLeagueExact.finish(false, string == null ? "Thua r\u1ed3i" : string);
        }
    }

    public static boolean onBossDead(c_0 c_02) {
        W w;
        aK aK2;
        c_0 c_03 = SuperLeagueAccess.player();
        if (c_03 != null && c_03.var_boolean_q && (aK2 = c_03.var_a_aK_a) != null && (w = aK2.a) != null && TournamentSelfDestructScope.superLeagueSkill(w) == 14) {
            KKRSuperLeagueExact.finish(false, "B\ufffd\ufffd\ufffdn b\ufffd\ufffd\ufffd x\ufffd\ufffd\ufffd thua v\ufffd\ufffd s\ufffd\ufffd\ufffd d\ufffd\ufffd\ufffdng T\ufffd\ufffd\ufffd ph\ufffd\ufffdt n\ufffd\ufffd\ufffd.");
            return true;
        }
        if (active && ba.pU == 113 && SuperLeagueActorRuntime.owns(c_02)) {
            KKRSuperLeagueExact.finish(true, null);
            return true;
        }
        return false;
    }

    private static synchronized void finish(boolean bl2, String string) {
        if (!active) {
            return;
        }
        int n2 = KKRSuperLeagueExact.rank0();
        int n3 = targetRank;
        int n4 = targetProfile;
        active = false;
        preparing = false;
        prepareUntil = 0L;
        fightUntil = 0L;
        c_0 c_02 = SuperLeagueAccess.player();
        if (c_02 != null) {
            KKRSuperLeagueExact.clearEffect(c_02, true);
            KKRSuperLeagueExact.setByte(c_02, "e", (byte)0);
        }
        if (bot != null) {
            KKRSuperLeagueExact.clearEffect(bot, false);
            KKRSuperLeagueExact.setByte(bot, "e", (byte)0);
        }
        KKRSuperLeagueExact.hudClear();
        KKRSuperLeagueExact.nativeFightTimerStop();
        try {
            KKRSuperLeagueExact.stopActor();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        bot = null;
        if (bl2) {
            ++wins;
            if (n3 >= 1 && n3 <= 100 && n2 >= 1 && n2 <= 100 && KKRSuperLeagueExact.profileAt(n2) == 0) {
                KKRSuperLeagueExact.slots[n3 - 1] = 0;
                KKRSuperLeagueExact.slots[n2 - 1] = n4;
            }
            if (tickets <= 0 && KKRSuperLeagueExact.gems() > 0) {
                KKRSuperLeagueExact.setGems(KKRSuperLeagueExact.gems() - 2);
            }
        } else {
            ++losses;
            if (tickets > 0) {
                --tickets;
            } else if (KKRSuperLeagueExact.gems() > 0) {
                KKRSuperLeagueExact.setGems(KKRSuperLeagueExact.gems() - 3);
            }
        }
        targetRank = 0;
        targetProfile = 0;
        originRank = 0;
        KKRSuperLeagueExact.mirror();
        KKRSuperLeagueExact.save();
        try {
            KKRBridge.savePlayer();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        KKRSuperLeagueExact.returnToHub();
        if (bl2) {
            SuperLeagueAccess.message("Th\u1eafng r\u1ed3i haha, l\u00ean h\u1ea1ng " + KKRSuperLeagueExact.rank0());
        } else {
            SuperLeagueAccess.message(string == null ? "Thua r\u1ed3i" : string);
        }
    }

    public static void reset(boolean bl2) {
        active = false;
        preparing = false;
        prepareUntil = 0L;
        fightUntil = 0L;
        targetRank = 0;
        targetProfile = 0;
        originRank = 0;
        c_0 c_02 = SuperLeagueAccess.player();
        if (c_02 != null) {
            KKRSuperLeagueExact.clearEffect(c_02, true);
            KKRSuperLeagueExact.setByte(c_02, "e", (byte)0);
        }
        if (bot != null) {
            KKRSuperLeagueExact.clearEffect(bot, false);
            KKRSuperLeagueExact.setByte(bot, "e", (byte)0);
        }
        KKRSuperLeagueExact.hudClear();
        KKRSuperLeagueExact.nativeFightTimerStop();
        if (bl2) {
            try {
                KKRSuperLeagueExact.stopActor();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        bot = null;
        KKRSuperLeagueExact.mirror();
    }

    public static void returnToHub() {
        c_0 c_02 = SuperLeagueAccess.player();
        if (c_02 == null) {
            return;
        }
        int n2 = 250 + SuperLeagueAccess.random(201);
        KKRSuperLeagueExact.move(c_02, n2, 360);
        SuperLeagueAccess.setW(c_02, 1);
        SuperLeagueAccess.setScreenLock(false);
    }

    public static boolean isBotActive() {
        return active;
    }

    public static boolean isRuntimeActive() {
        return active;
    }

    public static boolean pauseBossAI() {
        return active;
    }

    public static boolean blockPlayerAttack(c_0 c_02) {
        return active && preparing;
    }

    public static boolean blockBossDamage(int n2) {
        if (active && preparing) {
            return SuperLeagueActorRuntime.isActorId(n2);
        }
        return false;
    }

    public static boolean isPreparing() {
        return active && preparing;
    }

    public static long prepareUntil() {
        return prepareUntil;
    }

    public static String opponentName() {
        return targetProfile >= 1 && targetProfile <= 99 ? NAME[targetProfile - 1] : "\u0110\u1ed1i th\u1ee7";
    }

    public static int head() {
        return targetProfile >= 1 && targetProfile <= 99 ? SuperLeagueVariety.head(targetProfile) : 32;
    }

    public static int body() {
        return targetProfile >= 1 && targetProfile <= 99 ? SuperLeagueVariety.body(targetProfile) : 67;
    }

    public static int leg() {
        return targetProfile >= 1 && targetProfile <= 99 ? SuperLeagueVariety.leg(targetProfile) : 68;
    }

    public static long powerForRank(int n2) {
        int n3 = KKRSuperLeagueExact.profileAt(n2);
        return n3 >= 1 && n3 <= 99 ? POWER[n3 - 1] : 0L;
    }

    public static int[][] skills() {
        return SuperLeagueVariety.skills(targetProfile >= 1 ? targetProfile : 1);
    }

    public static void debugClearTime() {
        KKRSuperLeagueExact.ensureLoaded();
        dailyStamp = 0L;
        KKRSuperLeagueExact.save();
    }

    static {
        tickets = 3;
    }
}

