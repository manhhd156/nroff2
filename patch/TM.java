/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.a.H;
import a.a.J;
import a.a.aa;
import a.a.e_0;
import a.a.h_0;
import a.a.r_0;
import a.a.w_0;
import a.a.x;
import a.aE;
import a.ba;
import a.c_0;
import a.m;
import a.q_0;
import a.x_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Image;
import patch.BDKBLoot;
import patch.DT;
import patch.KKRBDKB;
import patch.NativeTimerSync;
import patch.PlayerScope;
import patch.ServerGameClock;

public final class TM
implements aE {
    public static final TM INSTANCE = new TM();
    private static final int ITEM_MAP = 611;
    private static final int FIRST_MAP = 135;
    private static final int LAST_MAP = 138;
    private static final int EXIT_MAP = 5;
    private static final long DURATION = 1800000L;
    private static final int[] EXPECTED = new int[]{13, 8, 9, 5};
    private static boolean active;
    private static boolean pendingInput;
    private static long inputAt;
    private static int level;
    private static long endAt;
    private static boolean collapsing;
    private static long collapseAt;
    private static int lastCountdown;
    private static int clearedMask;
    private static final long[] killedMask;
    private static long trapLastHit;
    private static Image trapSpikeImg;
    private static int trapCurrentFrame;
    private static int lastMap;

    private TM() {
    }

    public void a(int n2, Object object) {
        KKRBDKB.onMenuAction(n2);
    }

    public static boolean handleInput(byte[] byArray) {
        return KKRBDKB.handleInput(byArray);
    }

    private static void openLevelInput() {
        TM.loadSession();
        if (active) {
            if (collapsing) {
                TM.msg("B\u1ea3n \u0111\u1ed3 kho b\u00e1u \u0111ang s\u1eadp, kh\u00f4ng th\u1ec3 v\u00e0o l\u1ea1i");
                return;
            }
            if (ServerGameClock.nowMillis() >= endAt) {
                TM.startCollapse();
                return;
            }
            if (!TM.isTreasureMap(ba.pU)) {
                ba.pW = level;
                TM.msg("Quay l\u1ea1i B\u1ea3n \u0111\u1ed3 kho b\u00e1u c\u1ea5p " + level);
                aa.d(135, 60, 336);
                return;
            }
            TM.msg("B\u1ea1n \u0111ang \u1edf trong B\u1ea3n \u0111\u1ed3 kho b\u00e1u c\u1ea5p " + level);
            return;
        }
        H h = TM.player();
        if (h == null) {
            return;
        }
        if (!TM.hasItem(h, 611)) {
            TM.msg("B\u1ea1n c\u1ea7n B\u1ea3n \u0111\u1ed3 kho b\u00e1u \u0111\u1ec3 tham gia");
            return;
        }
        J.tmPrompt("Nh\u1eadp c\u1ea5p B\u1ea3n \u0111\u1ed3 kho b\u00e1u (1-110)", "Ch\u1ec9 nh\u1eadp s\u1ed1 nguy\u00ean t\u1eeb 1 \u0111\u1ebfn 110");
        pendingInput = true;
        inputAt = ServerGameClock.nowMillis();
    }

    private static void enter(int n2) {
        H h = TM.player();
        if (h == null) {
            return;
        }
        if (!TM.consumeItem(h, 611)) {
            TM.msg("B\u1ea1n kh\u00f4ng c\u00f2n B\u1ea3n \u0111\u1ed3 kho b\u00e1u");
            return;
        }
        level = n2;
        lastMap = 135;
        active = true;
        collapsing = false;
        lastCountdown = -1;
        clearedMask = 0;
        for (int i = 0; i < killedMask.length; ++i) {
            TM.killedMask[i] = 0L;
        }
        endAt = ServerGameClock.nowMillis() + 1800000L;
        ba.pW = n2;
        h_0.tmResetRespawn();
        TM.saveSession();
        TM.msg("\u0110\u00e3 m\u1edf B\u1ea3n \u0111\u1ed3 kho b\u00e1u c\u1ea5p " + n2 + " - th\u1eddi gian 30 ph\u00fat");
        aa.d(135, 60, 336);
    }

    public static void tick() {
        KKRBDKB.tick();
        NativeTimerSync.tick();
    }

    private static void startCollapse() {
        if (!active || collapsing) {
            return;
        }
        collapsing = true;
        TM.clearPersistedSession();
        collapseAt = ServerGameClock.nowMillis();
        lastCountdown = -1;
    }

    private static void exitDungeon() {
        active = false;
        collapsing = false;
        pendingInput = false;
        level = 0;
        endAt = 0L;
        collapseAt = 0L;
        lastCountdown = -1;
        clearedMask = 0;
        for (int i = 0; i < killedMask.length; ++i) {
            TM.killedMask[i] = 0L;
        }
        ba.pW = 0;
        aa.d(5, 1068, 408);
        lastMap = 0;
        TM.clearPersistedSession();
    }

    public static void scaleMob(m m2) {
        KKRBDKB.scaleMob(m2);
    }

    public static int scaleGoldQty(m m2, int n2, int n3) {
        return KKRBDKB.scaleGoldQty(m2, n2, n3);
    }

    public static long scaleRewardMobHp(long l2) {
        return KKRBDKB.scaleRewardMobHp(l2);
    }

    public static int scaleRewardBase(int n2) {
        return KKRBDKB.scaleRewardBase(n2);
    }

    public static boolean preventRespawn(m m2) {
        return KKRBDKB.preventRespawn(m2);
    }

    public static void onMobDefeated(m m2) {
        BDKBLoot.onMobDefeated(m2);
        KKRBDKB.onMobDefeated(m2);
    }

    public static void onBossKilled(String string, int n2, int n3) {
        TM.scopeSync();
        TM.dropCampBossLoot(n2, n3);
        KKRBDKB.onBossKilled(string, n2, n3);
    }

    public static int getLevel() {
        return KKRBDKB.getLevel();
    }

    public static boolean isActive() {
        return KKRBDKB.isActive();
    }

    private static int statMultiplierPercent() {
        int n2 = level;
        if (n2 < 1) {
            n2 = 1;
        }
        long l2 = 10000L;
        for (int i = 1; i < n2; ++i) {
            l2 = (l2 * 10498L + 5000L) / 10000L;
        }
        return (int)((l2 + 50L) / 100L);
    }

    private static int rewardMultiplierPercent() {
        if (level < 1) {
            return 100;
        }
        return 110 + (level - 1) * 90 / 109;
    }

    private static long scaleLong(long l2, int n2) {
        if (l2 <= 0L) {
            return l2;
        }
        if (l2 > 7750000000000000L) {
            return Long.MAX_VALUE;
        }
        long l3 = l2 * (long)n2 / 100L;
        return l3 < 1L ? 1L : l3;
    }

    private static int bitCount(long l2) {
        int n2 = 0;
        while (l2 != 0L) {
            l2 &= l2 - 1L;
            ++n2;
        }
        return n2;
    }

    private static boolean isTreasureMap(int n2) {
        return n2 >= 135 && n2 <= 138;
    }

    private static String mapName(int n2) {
        switch (n2) {
            case 135: {
                return "\u0110\u1ed9ng h\u1ea3i t\u1eb7c";
            }
            case 136: {
                return "Hang B\u1ea1ch Tu\u1ed9c";
            }
            case 137: {
                return "\u0110\u1ed9ng kho b\u00e1u";
            }
            case 138: {
                return "C\u1ea3ng h\u1ea3i t\u1eb7c";
            }
        }
        return "B\u1ea3n \u0111\u1ed3 kho b\u00e1u";
    }

    private static H player() {
        r_0 r_02 = r_0.a();
        return r_02 == null ? null : r_02.var_a_a_H_b;
    }

    private static boolean hasItem(H h, int n2) {
        if (h == null || h.e == null) {
            return false;
        }
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (w_02 == null || w_02.av() || w_02.cG != n2 || w_02.xh <= 0) continue;
            return true;
        }
        return false;
    }

    private static boolean consumeItem(H h, int n2) {
        if (h == null || h.e == null) {
            return false;
        }
        for (int i = 0; i < h.e.length; ++i) {
            w_0 w_02 = h.e[i];
            if (w_02 == null || w_02.av() || w_02.cG != n2 || w_02.xh <= 0) continue;
            --w_02.xh;
            if (w_02.xh <= 0) {
                w_02.clear();
            }
            r_0.a().fL();
            return true;
        }
        return false;
    }

    private static void msg(String string) {
        e_0.B(string);
    }

    static {
        lastCountdown = -1;
        killedMask = new long[4];
    }

    public static long treasureBossHp() {
        return KKRBDKB.treasureBossHp();
    }

    public static int treasureBossDamage() {
        return KKRBDKB.treasureBossDamage();
    }

    private static void tickTrap(long l2) {
        int n2;
        int[] nArray;
        int n3;
        c_0 c_02;
        if (active && !collapsing && ba.pU == 135 && (trapCurrentFrame = TM.trapFrame(l2)) == 4 && (c_02 = c_0.a_c_0_a()) != null && c_02.var_int_q >= 936 && c_02.var_int_q <= 1048 && (n3 = c_02.var_int_p / 24) >= 12 && n3 <= 42 && (nArray = ba.bB) != null && (n2 = 39 * ba.pK + n3) >= 0 && n2 < nArray.length && nArray[n2] == 8 && l2 - trapLastHit >= 1000L) {
            trapLastHit = l2;
            long l3 = c_02.var_long_d / 10L;
            if (l3 < 1L) {
                l3 = 1L;
            }
            c_02.a(l3, 0L, false, false);
        }
    }

    private static void dropTreasureBossLoot(int n2, int n3) {
        block9: {
            int n4;
            block6: {
                int n5;
                block8: {
                    int n6;
                    block7: {
                        int n7;
                        block5: {
                            n5 = w_0.treasureRoll90(100);
                            int n8 = level - 1;
                            if (n8 < 0) {
                                n8 = 0;
                            }
                            int n9 = 1 + n8 * 2 / 109;
                            n7 = n9 + 3 + n8 * 3 / 109;
                            n6 = n7 + 5 + n8 * 4 / 109;
                            if (n5 >= n9) break block5;
                            n4 = 14;
                            break block6;
                        }
                        if (n5 >= n7) break block7;
                        n4 = 15;
                        break block6;
                    }
                    if (n5 >= n6) break block8;
                    n4 = 16;
                    break block6;
                }
                if (n5 >= 90) break block9;
                n4 = 17;
            }
            m m2 = new m();
            m2.cp = n2;
            m2.cq = n3;
            m2.cI = 1;
            int n10 = h_0.a(m2, n4, 1);
            H h = TM.player();
            if (n10 >= 0 && h != null && x.boolean_h(h, 219)) {
                h_0.d(n10, false);
            }
        }
    }

    private static int trapFrame(long l2) {
        long l3 = l2 % 3000L;
        if (l3 < 1000L) {
            return 0;
        }
        if (l3 < 1100L) {
            return 1;
        }
        if (l3 < 1200L) {
            return 2;
        }
        if (l3 < 1300L) {
            return 3;
        }
        if (l3 < 2000L) {
            return 4;
        }
        if (l3 < 2100L) {
            return 3;
        }
        if (l3 < 2200L) {
            return 2;
        }
        if (l3 < 2300L) {
            return 1;
        }
        return 0;
    }

    public static void drawTrap(q_0 q_02) {
        KKRBDKB.drawTrap(q_02);
    }

    public static boolean canTravelTo(int n2) {
        return KKRBDKB.canTravelTo(n2);
    }

    public static void dropMobGold(m m2) {
        KKRBDKB.dropMobGold(m2);
    }

    public static boolean canContinue() {
        return KKRBDKB.canContinue();
    }

    public static void resumeSession() {
        KKRBDKB.resumeSession();
    }

    private static String sessionKey() {
        return PlayerScope.key("tms_v2");
    }

    private static void clearPersistedSession() {
        x_0.a(TM.sessionKey(), new byte[]{0});
    }

    private static void saveSession() {
        if (!active) {
            return;
        }
        if (collapsing) {
            TM.clearPersistedSession();
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeInt(1414353713);
        dataOutputStream.writeInt(level);
        dataOutputStream.writeLong(endAt);
        dataOutputStream.writeInt(clearedMask);
        dataOutputStream.writeInt(lastMap);
        dataOutputStream.writeLong(killedMask[0]);
        dataOutputStream.writeLong(killedMask[1]);
        dataOutputStream.writeLong(killedMask[2]);
        dataOutputStream.writeLong(killedMask[3]);
        dataOutputStream.flush();
        x_0.a(TM.sessionKey(), byteArrayOutputStream.toByteArray());
    }

    private static void loadSession() {
        byte[] byArray = x_0.byte_arr_a(TM.sessionKey());
        if (byArray == null) {
            return;
        }
        if (byArray.length < 56) {
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
        if (dataInputStream.readInt() != 1414353713) {
            return;
        }
        int n2 = dataInputStream.readInt();
        long l2 = dataInputStream.readLong();
        int n3 = dataInputStream.readInt();
        int n4 = dataInputStream.readInt();
        long l3 = dataInputStream.readLong();
        long l4 = dataInputStream.readLong();
        long l5 = dataInputStream.readLong();
        long l6 = dataInputStream.readLong();
        if (n2 < 1) {
            TM.clearPersistedSession();
            return;
        }
        if (n2 > 110) {
            TM.clearPersistedSession();
            return;
        }
        if (l2 <= ServerGameClock.nowMillis()) {
            active = false;
            collapsing = false;
            TM.clearPersistedSession();
            return;
        }
        active = true;
        collapsing = false;
        pendingInput = false;
        level = n2;
        endAt = l2;
        clearedMask = n3 & 0xF;
        if (n4 < 135) {
            n4 = 135;
        } else if (n4 > 138) {
            n4 = 135;
        }
        lastMap = n4;
        TM.killedMask[0] = l3;
        TM.killedMask[1] = l4;
        TM.killedMask[2] = l5;
        TM.killedMask[3] = l6;
        ba.pW = n2;
    }

    public static boolean canTravelToPersist(int n2) {
        return KKRBDKB.canTravelToPersist(n2);
    }

    public static long remainingMillis() {
        return KKRBDKB.remainingMillis();
    }

    public static int countAliveEnemies() {
        return KKRBDKB.countAliveEnemies();
    }

    public static long adjustTreasureMobDamage(m m2, long l2) {
        return KKRBDKB.adjustTreasureMobDamage(m2, l2);
    }

    public static void dropCampMobLoot(m m2) {
        DT.dropCampMobGold(m2);
    }

    private static void dropCampBossLoot(int n2, int n3) {
        DT.dropKKRBossLoot(n2, n3);
    }

    private static void dropCampAt(int n2, int n3, int n4) {
        m m2 = new m();
        m2.cp = n2;
        m2.cq = n3;
        m2.cI = 1;
        DT.autoAttract(h_0.tm$drop5(m2, n4, 1, 0, 0));
    }

    public static boolean canSpawnTreasureBoss() {
        return KKRBDKB.canSpawnTreasureBoss();
    }

    private static void scopeSync() {
        if (PlayerScope.changed("treasure_map")) {
            active = false;
            pendingInput = false;
            inputAt = 0L;
            level = 0;
            endAt = 0L;
            collapsing = false;
            collapseAt = 0L;
            lastCountdown = -1;
            clearedMask = 0;
            trapLastHit = 0L;
            trapCurrentFrame = 0;
            lastMap = 0;
            TM.killedMask[0] = 0L;
            TM.killedMask[1] = 0L;
            TM.killedMask[2] = 0L;
            TM.killedMask[3] = 0L;
            ba.pW = 0;
            TM.loadSession();
        }
    }
}

