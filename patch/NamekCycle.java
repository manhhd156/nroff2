/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.D;
import a.a.e_0;
import a.am;
import a.aq_0;
import a.ba;
import a.bk_0;
import a.bv_0;
import a.c_0;
import a.d_0;
import a.l_0;
import a.m;
import a.q_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Random;
import javax.microedition.lcdui.Image;
import patch.BGAccess;
import patch.NamekChat;
import patch.NamekRepair;
import patch.NamekSpawn;
import patch.Notice;
import patch.PlayerScope;
import patch.PorungaPraise;
import patch.PorungaServerChat;
import patch.PorungaVisual;
import patch.PorungaWishUI;
import patch.PorungaWishes;
import patch.ServerGameClock;
import patch.Store;

public final class NamekCycle {
    private static final int WAIT = 0;
    private static final int FOSSILS = 1;
    private static final int TOUCHED = 2;
    private static final int BALLS = 3;
    private static final long CYCLE_MS = 10800000L;
    private static final long STONE_MS = 60000L;
    private static final long CLEAN_MS = 30000L;
    private static final int ALL = 127;
    private static final String STORE_BASE = "namek_cycle_v3";
    public static final int[] POOL = new int[]{8, 9, 10, 11, 12, 13, 25, 31, 32, 33, 34, 40, 43};
    private static final int[] DELIVER_X = new int[]{348, 372, 396, 420, 444, 468, 492};
    private static final String[] CARRY_PATHS = new String[]{"/SmallImage/Small2280.png", "/SmallImage/Small2281.png", "/SmallImage/Small2282.png", "/SmallImage/Small2283.png", "/SmallImage/Small2284.png", "/SmallImage/Small2285.png", "/SmallImage/Small2286.png"};
    private static final Random RNG = new Random();
    private static boolean loaded;
    private static String loadedKey;
    public static int phase;
    private static long nextCycleAt;
    private static long transformAt;
    private static long callReadyAt;
    public static int carriedStar;
    public static int collectedMask;
    public static int deliveredMask;
    public static final int[] maps;
    public static final int[] stars;
    public static final int[] xs;
    public static final int[] ys;
    private static long nextTick;
    private static long nextReminder;
    private static long nextHeavyTalk;
    private static long nextStoneNotice;
    private static int uiStage;
    private static int summonStage;
    private static long summonAt;
    private static int summonX;
    private static int summonY;
    private static int speedCounter;
    private static final Image[] carryImages;

    private NamekCycle() {
    }

    private static void clearArrays() {
        for (int i = 0; i < 7; ++i) {
            NamekCycle.maps[i] = -1;
            NamekCycle.stars[i] = i + 1;
            NamekCycle.xs[i] = -1;
            NamekCycle.ys[i] = -1;
        }
    }

    private static void ensureLoaded() {
        String string;
        if (PlayerScope.changed("fs2_namek")) {
            loaded = false;
            loadedKey = null;
        }
        try {
            string = PlayerScope.key(STORE_BASE);
        }
        catch (Throwable throwable) {
            string = STORE_BASE;
        }
        if (string == null) {
            string = STORE_BASE;
        }
        if (loaded && string.equals(loadedKey)) {
            return;
        }
        loadedKey = string;
        loaded = true;
        phase = 0;
        nextCycleAt = 0L;
        transformAt = 0L;
        callReadyAt = 0L;
        carriedStar = 0;
        collectedMask = 0;
        deliveredMask = 0;
        uiStage = 0;
        summonStage = 0;
        NamekCycle.clearArrays();
        try {
            DataInputStream dataInputStream;
            int n2;
            byte[] byArray = Store.read(string);
            if (byArray != null && byArray.length > 0 && (n2 = (dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray))).readInt()) == 3) {
                phase = dataInputStream.readInt();
                nextCycleAt = dataInputStream.readLong();
                transformAt = dataInputStream.readLong();
                callReadyAt = dataInputStream.readLong();
                carriedStar = dataInputStream.readInt();
                collectedMask = dataInputStream.readInt();
                deliveredMask = dataInputStream.readInt();
                for (int i = 0; i < 7; ++i) {
                    NamekCycle.maps[i] = dataInputStream.readInt();
                    NamekCycle.stars[i] = dataInputStream.readInt();
                    NamekCycle.xs[i] = dataInputStream.readInt();
                    NamekCycle.ys[i] = dataInputStream.readInt();
                }
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        NamekCycle.startCycle(ServerGameClock.nowMillis());
    }

    public static void save() {
        if (!loaded || loadedKey == null) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(3);
            dataOutputStream.writeInt(phase);
            dataOutputStream.writeLong(nextCycleAt);
            dataOutputStream.writeLong(transformAt);
            dataOutputStream.writeLong(callReadyAt);
            dataOutputStream.writeInt(carriedStar);
            dataOutputStream.writeInt(collectedMask);
            dataOutputStream.writeInt(deliveredMask);
            for (int i = 0; i < 7; ++i) {
                dataOutputStream.writeInt(maps[i]);
                dataOutputStream.writeInt(stars[i]);
                dataOutputStream.writeInt(xs[i]);
                dataOutputStream.writeInt(ys[i]);
            }
            dataOutputStream.flush();
            Store.write(loadedKey, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void shuffle(int[] nArray) {
        for (int i = nArray.length - 1; i > 0; --i) {
            int n2 = RNG.nextInt(i + 1);
            int n3 = nArray[i];
            nArray[i] = nArray[n2];
            nArray[n2] = n3;
        }
    }

    private static void startCycle(long l2) {
        int n2;
        int[] nArray = new int[POOL.length];
        int[] nArray2 = new int[]{1, 2, 3, 4, 5, 6, 7};
        for (n2 = 0; n2 < POOL.length; ++n2) {
            nArray[n2] = POOL[n2];
        }
        NamekCycle.shuffle(nArray);
        NamekCycle.shuffle(nArray2);
        for (n2 = 0; n2 < 7; ++n2) {
            NamekCycle.maps[n2] = nArray[n2];
            NamekCycle.stars[n2] = nArray2[n2];
            NamekCycle.xs[n2] = -1;
            NamekCycle.ys[n2] = -1;
        }
        phase = 1;
        nextCycleAt = 0L;
        transformAt = 0L;
        callReadyAt = 0L;
        carriedStar = 0;
        collectedMask = 0;
        deliveredMask = 0;
        uiStage = 0;
        summonStage = 0;
        nextReminder = 0L;
        nextHeavyTalk = 0L;
        NamekCycle.save();
    }

    private static int indexForMap(int n2) {
        for (int i = 0; i < 7; ++i) {
            if (maps[i] != n2) continue;
            return i;
        }
        return -1;
    }

    private static int mapHeightPixels() {
        int n2 = ba.pN;
        if (n2 <= 0) {
            n2 = ba.pL * ba.aA;
        }
        return n2;
    }

    private static int snapDown(int n2, int n3) {
        int n4 = NamekCycle.mapHeightPixels();
        int n5 = ba.aA;
        if (n5 <= 0) {
            n5 = 24;
        }
        if (n3 < 0) {
            n3 = 0;
        }
        while (n3 < n4) {
            try {
                if (ba.c(n2, n3, 2)) {
                    return n3;
                }
            }
            catch (Throwable throwable) {
                return -1;
            }
            n3 += n5;
        }
        return -1;
    }

    private static boolean choosePosition(int n2) {
        return NamekSpawn.choose(n2);
    }

    private static boolean existsId(int n2) {
        try {
            if (am.V == null) {
                return false;
            }
            for (int i = 0; i < am.V.size(); ++i) {
                Object e2 = am.V.elementAt(i);
                if (!(e2 instanceof bk_0)) continue;
                bk_0 bk_02 = (bk_0)e2;
                if (bk_02.b == null || (bk_02.b.aj & 0xFFFF) != n2) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static void removeId(int n2) {
        try {
            if (am.V == null) {
                return;
            }
            for (int i = am.V.size() - 1; i >= 0; --i) {
                Object e2 = am.V.elementAt(i);
                if (!(e2 instanceof bk_0)) continue;
                bk_0 bk_02 = (bk_0)e2;
                if (bk_02.b == null || (bk_02.b.aj & 0xFFFF) != n2) continue;
                am.V.a(e2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void removeNamekGround() {
        NamekCycle.removeId(362);
        for (int i = 353; i <= 359; ++i) {
            NamekCycle.removeId(i);
        }
    }

    private static void spawnAt(int n2, int n3, int n4) {
        try {
            m m2 = new m();
            m2.cp = n3;
            m2.cq = n4;
            m2.cI = 0;
            BGAccess.drop5(m2, n2, 1, -1, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void ensureSelectedGround() {
        int n2 = ba.pU;
        if (n2 == 22) {
            int n3 = NamekCycle.indexForMap(22);
            if (n3 >= 0) {
                for (int i = 0; i < POOL.length; ++i) {
                    int n4 = POOL[i];
                    if (NamekCycle.indexForMap(n4) >= 0) {
                        continue;
                    }
                    NamekCycle.maps[n3] = n4;
                    NamekCycle.xs[n3] = -1;
                    NamekCycle.ys[n3] = -1;
                    NamekCycle.save();
                    break;
                }
            }
            NamekCycle.removeNamekGround();
            return;
        }
        int n5 = NamekCycle.indexForMap(n2);
        if (n5 < 0) {
            return;
        }
        if (xs[n5] < 0 && !NamekCycle.choosePosition(n5)) {
            return;
        }
        if (phase != 1 && phase != 2) {
            if (phase == 3) {
                int n6;
                int n7 = stars[n5];
                int n8 = 1 << n7 - 1;
                NamekCycle.removeId(362);
                if ((collectedMask & n8) == 0 && (deliveredMask & n8) == 0 && !NamekCycle.existsId(n6 = 352 + n7)) {
                    NamekCycle.spawnAt(n6, xs[n5], ys[n5]);
                }
            }
        } else if (!NamekCycle.existsId(362)) {
            NamekCycle.spawnAt(362, xs[n5], ys[n5]);
        }
    }

    private static void ensureDeliveredGround() {
    }

    private static void maybeDeliver(c_0 c_02) {
        if (carriedStar <= 0 || ba.pU != 7 || c_02 == null) {
            return;
        }
        if (Math.abs(c_02.var_int_p - 300) <= 130 && Math.abs(c_02.var_int_q - 432) <= 100) {
            int n2 = 1 << carriedStar - 1;
            deliveredMask |= n2;
            carriedStar = 0;
            nextHeavyTalk = 0L;
            NamekCycle.save();
            NamekCycle.ensureDeliveredGround();
        }
    }

    public static void beforeDraw(q_0 q_02, c_0 c_02) {
        if (c_02 != null && c_02 == c_0.a_c_0_a()) {
            NamekCycle.tick(c_02);
            NamekChat.nearby();
            PorungaPraise.tick();
            NamekCycle.drawBack(q_02, c_02);
        }
    }

    private static void tick(c_0 c_02) {
        NamekCycle.cancelWishIfLeftMoori();
        NamekCycle.ensureLoaded();
        NamekRepair.repair();
        long l2 = ServerGameClock.nowMillis();
        if (summonStage == 4 && l2 - summonAt >= 600L) {
            NamekCycle.removeNamekGround();
            phase = 0;
            nextCycleAt = l2 + 10800000L;
            transformAt = 0L;
            callReadyAt = 0L;
            carriedStar = 0;
            collectedMask = 0;
            deliveredMask = 0;
            summonStage = 0;
            uiStage = 0;
            nextReminder = 0L;
            nextHeavyTalk = 0L;
            NamekCycle.save();
            PorungaPraise.start();
            e_0.B("Dieu uoc cua nguoi da thanh hien thuc, gio thi bien di!");
        }
        if (phase == 0 && nextCycleAt > 0L && l2 >= nextCycleAt) {
            NamekCycle.startCycle(l2);
        }
        if (phase == 2 && transformAt > 0L && l2 >= transformAt) {
            phase = 3;
            transformAt = 0L;
            NamekCycle.removeId(362);
            NamekCycle.save();
        }
        NamekCycle.maybeDeliver(c_02);
        if (l2 >= nextTick) {
            nextTick = l2 + 900L;
            if (phase == 1 || phase == 2 || phase == 3) {
                NamekCycle.ensureSelectedGround();
            }
            NamekCycle.ensureDeliveredGround();
        }
        if (phase == 1 && l2 >= nextReminder) {
            nextReminder = l2 + 31536000000L;
            try {
                PorungaServerChat.show(c_02, "Porunga \u0111ang g\u1ecdi b\u1ea1n t\u1edbi");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (carriedStar > 0 && l2 >= nextHeavyTalk) {
            nextHeavyTalk = l2 + 4500L;
            try {
                c_02.a("N\u1eb7ng qu\u00e1");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (summonStage == 1 && l2 - summonAt >= 2200L) {
            try {
                am am2 = am.a_am_a();
                if (am2 != null) {
                    am2.dG = true;
                    am2.o(summonX, summonY);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            summonStage = 2;
            summonAt = l2;
        } else if (summonStage == 2 && l2 - summonAt >= 900L) {
            summonStage = 3;
            NamekCycle.showWish();
        }
    }

    public static boolean handlePickup(bk_0 bk_02) {
        NamekCycle.ensureLoaded();
        if (bk_02 == null || bk_02.b == null) {
            return false;
        }
        int n2 = bk_02.b.aj & 0xFFFF;
        c_0 c_02 = c_0.a_c_0_a();
        long l2 = ServerGameClock.nowMillis();
        if (n2 == 362 && (phase == 1 || phase == 2) && NamekCycle.indexForMap(ba.pU) >= 0) {
            if (phase == 1) {
                phase = 2;
                transformAt = l2 + 60000L;
                NamekCycle.save();
            }
            if (l2 >= nextStoneNotice) {
                nextStoneNotice = l2 + 1200L;
                NamekChat.fossil("Ch\u1ec9 l\u00e0 m\u1ed9t vi\u00ean \u0111\u00e1");
            }
            try {
                if (c_02 != null) {
                    c_02.var_a_bk_0_a = null;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return true;
        }
        if (n2 >= 353 && n2 <= 359) {
            int n3 = n2 - 352;
            int n4 = 1 << n3 - 1;
            if (ba.pU == 7 && (deliveredMask & n4) != 0) {
                try {
                    if (c_02 != null) {
                        c_02.var_a_bk_0_a = null;
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                return true;
            }
            int n5 = NamekCycle.indexForMap(ba.pU);
            if (phase == 3 && n5 >= 0 && stars[n5] == n3 && (collectedMask & n4) == 0) {
                if (carriedStar > 0) {
                    Notice.push("B\u1ea1n \u0111ang mang m\u1ed9t vi\u00ean ng\u1ecdc r\u1ed3ng r\u1ed3i");
                    try {
                        if (c_02 != null) {
                            c_02.var_a_bk_0_a = null;
                        }
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    return true;
                }
                try {
                    if (am.V != null) {
                        am.V.a(bk_02);
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                collectedMask |= n4;
                carriedStar = n3;
                nextHeavyTalk = 0L;
                NamekCycle.save();
                try {
                    if (c_02 != null) {
                        c_02.var_a_bk_0_a = null;
                        c_02.a("N\u1eb7ng qu\u00e1");
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                return true;
            }
        }
        return false;
    }

    public static int speed(c_0 c_02, int n2) {
        NamekCycle.ensureLoaded();
        if (c_02 == null || c_02 != c_0.a_c_0_a() || carriedStar <= 0) {
            return n2;
        }
        if (n2 <= 0) {
            return n2;
        }
        int n3 = n2 * 3;
        int n4 = n3 / 10;
        int n5 = n3 % 10;
        int n6 = speedCounter++;
        if (n5 > 0 && n6 % 10 < n5) {
            ++n4;
        }
        if (n4 < 1) {
            n4 = 1;
        }
        return n4;
    }

    public static short backPart(c_0 c_02, short s) {
        NamekCycle.ensureLoaded();
        if (c_02 != null && c_02 == c_0.a_c_0_a() && carriedStar > 0) {
            return -1;
        }
        return s;
    }

    public static boolean backVisible(c_0 c_02, boolean bl2) {
        NamekCycle.ensureLoaded();
        if (c_02 != null && c_02 == c_0.a_c_0_a() && carriedStar > 0) {
            return false;
        }
        return bl2;
    }

    private static void drawBack(q_0 q_02, c_0 c_02) {
        if (q_02 != null && c_02 != null && c_02 == c_0.a_c_0_a()) {
            try {
                if (ba.pU == 7) {
                    for (int i = 1; i <= 7; ++i) {
                        int n2 = 1 << i - 1;
                        if ((deliveredMask & n2) == 0) continue;
                        aq_0.a(q_02, 2279 + i, PorungaVisual.ballX(DELIVER_X[i - 1], i, summonStage, summonAt), PorungaVisual.ballY(i, summonStage, summonAt), 0, 3);
                    }
                }
                if (carriedStar >= 1 && carriedStar <= 7 && !c_02.var_boolean_M) {
                    int n3 = c_02.var_int_x == 1 ? -5 : 7;
                    aq_0.a(q_02, 2279 + carriedStar, c_02.var_int_p + n3, c_02.var_int_q - 12, 0, 3);
                }
            }
            catch (Throwable throwable) {}
        }
    }

    private static int npcFrom(byte[] byArray) {
        if (byArray == null || byArray.length < 2) {
            return -1;
        }
        return (byArray[0] & 0xFF) << 8 | byArray[1] & 0xFF;
    }

    private static int selectFrom(byte[] byArray) {
        if (byArray == null || byArray.length < 3) {
            return -1;
        }
        return byArray[2] & 0xFF;
    }

    private static void dialog(String string, String[] stringArray, int n2) {
        try {
            bv_0 bv_02 = am.a((short)8);
            if (bv_02 == null) {
                return;
            }
            am.a(stringArray, bv_02);
            d_0.a_d_0_a(string, 100000, bv_02);
            uiStage = n2;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void showMain() {
        NamekCycle.dialog("\u1ed2, ng\u1ecdc r\u1ed3ng nam\u1ebfc, b\u1ea1n th\u1eadt l\u00e0 may m\u1eafn\nn\u1ebfu t\u00ecm \u0111\u1ee7 7 vi\u00ean s\u1ebd \u0111\u01b0\u1ee3c R\u1ed3ng Thi\u00eang Nam\u1ebfc ban cho \u0111i\u1ec1u \u01b0\u1edbc", new String[]{"H\u01b0\u1edbng d\u1eabn", "G\u1ecdi r\u1ed3ng", "T\u1eeb ch\u1ed1i"}, 1);
    }

    private static void showGuide() {
        NamekCycle.dialog("H\u00e3y t\u00ecm \u0111\u1ee7 7 vi\u00ean Ng\u1ecdc R\u1ed3ng Namek v\u00e0 mang t\u1eebng vi\u00ean v\u1ec1 g\u1ea7n ta.\nKhi mang ng\u1ecdc, ng\u01b0\u01a1i s\u1ebd di chuy\u1ec3n ch\u1eadm h\u01a1n.", new String[]{"\u0110\u00f3ng"}, 6);
    }

    private static void showWait() {
        NamekCycle.dialog("Ng\u1ecdc b\u1ea9n qu\u00e1, xin ch\u1edd em 30 gi\u00e2y n\u1eefa \u0111\u1ec3 lau b\u00f3ng ng\u1ecdc, g\u1ecdi R\u1ed3ng m\u1edbi hi\u1ec7n linh", new String[]{"\u0110\u00f3ng"}, 2);
    }

    private static void showIncantation() {
        NamekCycle.dialog("TAKKARABUTO...POPPORUNGA...PUPIRITTOPA, h\u1ee1i r\u1ed3ng thi\u00eang mau mau th\u1ee9c d\u1eady", new String[]{"\u0110\u00f3ng"}, 3);
    }

    private static void showWish() {
        NamekCycle.dialog("H\u00e3y n\u00f3i cho em \u0111i\u1ec1u \u01b0\u1edbc c\u1ee7a anh \u0111\u1ec3 em d\u1ecbch l\u1ea1i cho Ng\u00e0i Porunga", PorungaWishUI.options(), 4);
    }

    private static void beginSummon() {
        c_0 c_02 = c_0.a_c_0_a();
        if (c_02 == null) {
            return;
        }
        summonX = c_02.var_int_p;
        summonY = NamekCycle.snapDown(c_02.var_int_p, c_02.var_int_q);
        if (summonY < 0) {
            summonY = c_02.var_int_q;
        }
        try {
            summonX = 420;
            summonY = 432;
            l_0.n(20);
            l_0.n(25);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            l_0.b(new D(20, summonX, summonY - 77, 2, 8, 1));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        summonStage = 1;
        summonAt = ServerGameClock.nowMillis();
        uiStage = 0;
    }

    private static void finishWish() {
        l_0.n(20);
        l_0.n(25);
        am am2 = am.a_am_a();
        if (am2 != null) {
            am2.dG = false;
        }
        l_0.b(new D(37, summonX, summonY - 77, 3, 1, -1));
        summonStage = 4;
        summonAt = ServerGameClock.nowMillis();
        uiStage = 0;
    }

    public static boolean onNpcOpenPacket(byte[] byArray) {
        if (NamekCycle.blockCargoPacket(byArray)) {
            return true;
        }
        NamekCycle.ensureLoaded();
        if (NamekCycle.npcFrom(byArray) == 8 && ba.pU == 7 && deliveredMask == 127) {
            if (summonStage == 3) {
                NamekCycle.showWish();
                return true;
            }
            if (summonStage > 0) {
                return true;
            }
            NamekCycle.showMain();
            return true;
        }
        return false;
    }

    public static boolean onNpcSelectPacket(byte[] byArray) {
        byte[] arg0;
        if (NamekCycle.blockCargoPacket(byArray)) {
            return true;
        }
        NamekCycle.ensureLoaded();
        if (NamekCycle.npcFrom(arg0) != 8 || ba.pU != 7 || uiStage == 0) {
            return false;
        }
        int n2 = NamekCycle.selectFrom(arg0);
        if (uiStage == 1) {
            if (n2 == 0) {
                NamekCycle.showGuide();
            } else if (n2 == 1) {
                long l2 = ServerGameClock.nowMillis();
                if (callReadyAt == 0L) {
                    callReadyAt = l2 + 30000L;
                    NamekCycle.save();
                    NamekCycle.showWait();
                } else if (l2 < callReadyAt) {
                    NamekCycle.showWait();
                } else {
                    NamekCycle.showIncantation();
                }
            } else {
                uiStage = 0;
            }
            return true;
        }
        if (uiStage == 2) {
            uiStage = 0;
            return true;
        }
        if (uiStage == 3) {
            NamekCycle.beginSummon();
            return true;
        }
        if (uiStage == 4) {
            PorungaWishes.apply(n2);
            NamekCycle.finishWish();
            return true;
        }
        if (uiStage == 5) {
            uiStage = 0;
            return true;
        }
        if (uiStage == 6) {
            NamekCycle.showMain();
            return true;
        }
        return true;
    }

    static {
        maps = new int[7];
        stars = new int[7];
        xs = new int[7];
        ys = new int[7];
        carryImages = new Image[7];
        POOL = new int[]{8, 9, 10, 11, 12, 13, 25, 31, 32, 33, 34, 43};
    }

    public static void debugClearTime() {
        NamekCycle.ensureLoaded();
        if (callReadyAt > 0L) {
            callReadyAt = ServerGameClock.nowMillis() - 1L;
            NamekCycle.save();
        }
    }

    public static long nativeNextCycleAt() {
        NamekCycle.ensureLoaded();
        return nextCycleAt;
    }

    public static long nativeTransformAt() {
        NamekCycle.ensureLoaded();
        return transformAt;
    }

    public static long nativeCallReadyAt() {
        NamekCycle.ensureLoaded();
        return callReadyAt;
    }

    public static boolean blockNativeCapsule() {
        NamekCycle.ensureLoaded();
        if (carriedStar > 0) {
            Notice.push("Kh\u00f4ng th\u1ec3 d\u00f9ng Capsule khi \u0111ang mang Ng\u1ecdc R\u1ed3ng Namek.");
            return true;
        }
        return false;
    }

    private static boolean blockCargoPacket(byte[] byArray) {
        NamekCycle.ensureLoaded();
        if (carriedStar > 0 && NamekCycle.npcFrom(byArray) == 11) {
            Notice.push("Kh\u00f4ng th\u1ec3 r\u1eddi Namek khi \u0111ang mang Ng\u1ecdc R\u1ed3ng.");
            return true;
        }
        return false;
    }

    private static void cancelWishIfLeftMoori() {
        NamekCycle.ensureLoaded();
        if (ba.pU != 7 && (callReadyAt > 0L || summonStage > 0)) {
            try {
                l_0.n(20);
                l_0.n(25);
                am am2 = am.a_am_a();
                if (am2 != null) {
                    am2.dG = false;
                }
            }
            catch (Throwable throwable) {}
            NamekCycle.removeNamekGround();
            phase = 0;
            nextCycleAt = ServerGameClock.nowMillis() + 10800000L;
            transformAt = 0L;
            callReadyAt = 0L;
            carriedStar = 0;
            collectedMask = 0;
            deliveredMask = 0;
            summonStage = 0;
            uiStage = 0;
            summonAt = 0L;
            nextReminder = 0L;
            nextHeavyTalk = 0L;
            nextStoneNotice = 0L;
            nextTick = 0L;
            NamekCycle.save();
            Notice.push("\u0110i\u1ec1u \u01b0\u1edbc \u0111\u00e3 b\u1ecb h\u1ee7y v\u00ec b\u1ea1n r\u1eddi L\u00e0ng Moori.");
        }
    }
}

