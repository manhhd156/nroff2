/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.X;
import a.a.H;
import a.a.r;
import a.a.w;
import a.a.y;
import a.ab;
import a.bK;
import a.bW;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Random;
import patch.CollectionFragmentWheel;
import patch.GodWheel;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.WheelVipPatch;

public final class GodWheelFix {
    /**
     * Số ô tối đa của Rương phụ (gốc 128). Mỗi ô chiếm 32 byte trong mã save, mà cả mã save chỉ
     * được 30000 byte (a.a.N) — vượt quá là "Lưu & thoát" báo lỗi, nên đừng nâng thêm nhiều.
     */
    public static final int MAX = 500;
    private static final int OPT_HP = 77;
    private static final int OPT_KI = 103;
    private static final int OPT_DMG = 50;
    private static final int OPT_EXPIRE = 185;
    private static final int[] metaId = new int[MAX];
    private static final int[] metaQty = new int[MAX];
    private static final int[] metaHp = new int[MAX];
    private static final int[] metaKi = new int[MAX];
    private static final int[] metaDmg = new int[MAX];
    private static final int[] metaLife = new int[MAX];
    private static int metaN;
    private static boolean loaded;
    private static String metaKey;
    private static final Random RNG;
    private static final int[] MATERIAL_POOL;
    private static final int EXP_MAX = 256;
    private static final int[] expId;
    private static final int[] expHp;
    private static final int[] expKi;
    private static final int[] expDmg;
    private static final int[] expLife;
    private static final long[] expAt;
    private static int expN;
    private static boolean expLoaded;
    private static String expKey;
    private static long lastExpireCheck;
    private static boolean expNeedMigration;
    private static int previewCursor;
    private static final ab[] previewItems;
    private static final int[] previewIndex;
    private static int previewN;
    private static int selectedIndex;
    private static final int[] WL_ALL;
    private static final int[] WL_HP;
    private static final int[] WL_KI;
    private static final int[] WL_DMG;

    private GodWheelFix() {
    }

    public static int[] rollOne(int n2) {
        return CollectionFragmentWheel.rollOne(n2);
    }

    private static String expiryKey() {
        try {
            return PlayerScope.key("godwheel_expiry_v1");
        }
        catch (Throwable throwable) {
            return "godwheel_expiry_v1";
        }
    }

    private static void loadExpiry() {
        expN = 0;
        try {
            byte[] byArray = X.a(expKey);
            if (byArray == null) {
                expNeedMigration = true;
                return;
            }
            expNeedMigration = false;
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = dataInputStream.readUnsignedByte();
            if (n2 != 1) {
                return;
            }
            int n3 = dataInputStream.readUnsignedShort();
            if (n3 > 256) {
                n3 = 256;
            }
            for (int i2 = 0; i2 < n3; ++i2) {
                GodWheelFix.expId[i2] = dataInputStream.readInt();
                GodWheelFix.expHp[i2] = dataInputStream.readInt();
                GodWheelFix.expKi[i2] = dataInputStream.readInt();
                GodWheelFix.expDmg[i2] = dataInputStream.readInt();
                GodWheelFix.expLife[i2] = dataInputStream.readInt();
                GodWheelFix.expAt[i2] = dataInputStream.readLong();
            }
            expN = n3;
        }
        catch (Throwable throwable) {
            expN = 0;
        }
    }

    private static void saveExpiry() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeShort(expN);
            for (int i2 = 0; i2 < expN; ++i2) {
                dataOutputStream.writeInt(expId[i2]);
                dataOutputStream.writeInt(expHp[i2]);
                dataOutputStream.writeInt(expKi[i2]);
                dataOutputStream.writeInt(expDmg[i2]);
                dataOutputStream.writeInt(expLife[i2]);
                dataOutputStream.writeLong(expAt[i2]);
            }
            dataOutputStream.flush();
            X.a(expKey, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void syncExpiry() {
        if (PlayerScope.changed("fs2_wheel_exp")) {
            expLoaded = false;
            expKey = null;
        }
        String string = GodWheelFix.expiryKey();
        if (!expLoaded || expKey == null || !expKey.equals(string)) {
            expKey = string;
            expLoaded = true;
            GodWheelFix.loadExpiry();
        }
    }

    private static void registerExpiry(int n2, int n3, int n4, int n5, int n6) {
        int n7;
        if (n6 <= 0) {
            return;
        }
        GodWheelFix.syncExpiry();
        if (expN >= 256) {
            n7 = 0;
            for (int i2 = 1; i2 < expN; ++i2) {
                if (expAt[i2] >= expAt[n7]) continue;
                n7 = i2;
            }
            GodWheelFix.removeExpiryRecord(n7);
        }
        n7 = expN++;
        GodWheelFix.expId[n7] = n2;
        GodWheelFix.expHp[n7] = n3;
        GodWheelFix.expKi[n7] = n4;
        GodWheelFix.expDmg[n7] = n5;
        GodWheelFix.expLife[n7] = n6;
        GodWheelFix.expAt[n7] = ServerGameClock.nowMillis() + (long)n6 * 3600000L;
        GodWheelFix.saveExpiry();
    }

    private static void removeExpiryRecord(int n2) {
        if (n2 < 0 || n2 >= expN) {
            return;
        }
        for (int i2 = n2; i2 < expN - 1; ++i2) {
            GodWheelFix.expId[i2] = expId[i2 + 1];
            GodWheelFix.expHp[i2] = expHp[i2 + 1];
            GodWheelFix.expKi[i2] = expKi[i2 + 1];
            GodWheelFix.expDmg[i2] = expDmg[i2 + 1];
            GodWheelFix.expLife[i2] = expLife[i2 + 1];
            GodWheelFix.expAt[i2] = expAt[i2 + 1];
        }
        --expN;
    }

    private static boolean matchesExpiry(w w2, int n2) {
        if (w2 == null || w2.av() || w2.cG != expId[n2]) {
            return false;
        }
        try {
            return w2.L(77) == expHp[n2] && w2.L(103) == expKi[n2] && w2.L(50) == expDmg[n2] && w2.L(185) == expLife[n2];
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean clearMatching(w[] wArray, int n2) {
        if (wArray == null) {
            return false;
        }
        for (int i2 = 0; i2 < wArray.length; ++i2) {
            w w2 = wArray[i2];
            if (!GodWheelFix.matchesExpiry(w2, n2)) continue;
            w2.clear();
            return true;
        }
        return false;
    }

    private static boolean clearMatching(H h2, int n2) {
        if (h2 == null) {
            return false;
        }
        if (GodWheelFix.clearMatching(h2.e, n2)) {
            return true;
        }
        if (GodWheelFix.clearMatching(h2.b, n2)) {
            return true;
        }
        if (GodWheelFix.clearMatching(h2.c, n2)) {
            return true;
        }
        if (GodWheelFix.clearMatching(h2.d, n2)) {
            return true;
        }
        if (GodWheelFix.clearMatching(h2.f, n2)) {
            return true;
        }
        return GodWheelFix.clearMatching(h2.g, n2);
    }

    private static void migrateLegacyArray(w[] wArray) {
        if (wArray == null) {
            return;
        }
        for (int i2 = 0; i2 < wArray.length; ++i2) {
            int n2;
            w w2 = wArray[i2];
            if (w2 == null || w2.av() || GodWheelFix.indexOf(w2.cG) < 0) continue;
            try {
                n2 = w2.L(185);
            }
            catch (Throwable throwable) {
                continue;
            }
            if (n2 < 1 || n2 > 3) continue;
            int n3 = w2.L(77);
            int n4 = w2.L(103);
            int n5 = w2.L(50);
            if (n3 <= 0 || n4 <= 0 || n5 <= 0) continue;
            GodWheelFix.registerExpiry(w2.cG, n3, n4, n5, n2);
        }
    }

    private static void migrateLegacyTimedItems(H h2) {
        if (h2 == null || !expNeedMigration) {
            return;
        }
        expNeedMigration = false;
        GodWheelFix.migrateLegacyArray(h2.e);
        GodWheelFix.migrateLegacyArray(h2.b);
        GodWheelFix.migrateLegacyArray(h2.c);
        GodWheelFix.migrateLegacyArray(h2.d);
        GodWheelFix.migrateLegacyArray(h2.f);
        GodWheelFix.migrateLegacyArray(h2.g);
        GodWheelFix.saveExpiry();
    }

    public static void expireTick() {
        H h2;
        long l2 = ServerGameClock.nowMillis();
        if (l2 - lastExpireCheck < 2000L) {
            return;
        }
        lastExpireCheck = l2;
        GodWheelFix.syncExpiry();
        // MOD: tắt expiry Wheel Vip — không migrate/restore/clear
        if (false) {
            try {
                r r2 = r.a();
                h2 = r2 == null ? null : r2.b;
            }
            catch (Throwable throwable) {
                return;
            }
            if (h2 == null) {
                return;
            }
            GodWheelFix.migrateLegacyTimedItems(h2);
            GodWheelFix.restoreExpiryOptions(h2);
            if (expN <= 0) {
                return;
            }
            boolean bl2 = false;
            int n2 = 0;
            while (n2 < expN) {
                if (l2 >= expAt[n2]) {
                    if (GodWheelFix.clearMatching(h2, n2)) {
                        bl2 = true;
                    }
                    GodWheelFix.removeExpiryRecord(n2);
                    continue;
                }
                ++n2;
            }
            GodWheelFix.saveExpiry();
            if (bl2) {
                try {
                    GodWheel.savePlayer(h2);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
    }

    public static void tickAndExpire() {
        GodWheelFix.expireTick();
        GodWheel.tick();
    }

    private static String key() {
        try {
            return PlayerScope.key("godwheel_chest_meta_v2");
        }
        catch (Throwable throwable) {
            return "godwheel_chest_meta_v2";
        }
    }

    private static int indexOf(int n2) {
        if (WheelVipPatch.isWheelItem(n2)) {
            return 0;
        }
        return -1;
    }

    private static int rnd(int n2) {
        if (n2 <= 1) {
            return 1;
        }
        return 1 + RNG.nextInt(n2);
    }

    private static void gen(int n2, int n3, int n4) {
        GodWheelFix.metaId[n2] = n3;
        GodWheelFix.metaQty[n2] = n4;
        if (WheelVipPatch.isWheelItem(n3)) {
            GodWheelFix.metaHp[n2] = WheelVipPatch.pack(WheelVipPatch.rollPct(), WheelVipPatch.rollPct(), WheelVipPatch.rollPct());
            GodWheelFix.metaKi[n2] = WheelVipPatch.rollPct();
            GodWheelFix.metaDmg[n2] = WheelVipPatch.rollPct();
            GodWheelFix.metaLife[n2] = WheelVipPatch.rollLife();
            return;
        }
        GodWheelFix.metaHp[n2] = 0;
        GodWheelFix.metaKi[n2] = 0;
        GodWheelFix.metaDmg[n2] = 0;
        GodWheelFix.metaLife[n2] = 0;
    }

    private static void loadMeta() {
        metaN = 0;
        try {
            byte[] byArray = X.a(metaKey);
            if (byArray == null) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n2 = dataInputStream.readUnsignedByte();
            if (n2 != 2) {
                return;
            }
            int n3 = dataInputStream.readUnsignedShort();
            if (n3 > MAX) {
                n3 = MAX;
            }
            for (int i2 = 0; i2 < n3; ++i2) {
                GodWheelFix.metaId[i2] = dataInputStream.readInt();
                GodWheelFix.metaQty[i2] = dataInputStream.readInt();
                GodWheelFix.metaHp[i2] = dataInputStream.readInt();
                GodWheelFix.metaKi[i2] = dataInputStream.readInt();
                GodWheelFix.metaDmg[i2] = dataInputStream.readInt();
                GodWheelFix.metaLife[i2] = dataInputStream.readInt();
            }
            metaN = n3;
        }
        catch (Throwable throwable) {
            metaN = 0;
        }
    }

    private static void saveMeta() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(2);
            dataOutputStream.writeShort(metaN);
            for (int i2 = 0; i2 < metaN; ++i2) {
                dataOutputStream.writeInt(metaId[i2]);
                dataOutputStream.writeInt(metaQty[i2]);
                dataOutputStream.writeInt(metaHp[i2]);
                dataOutputStream.writeInt(metaKi[i2]);
                dataOutputStream.writeInt(metaDmg[i2]);
                dataOutputStream.writeInt(metaLife[i2]);
            }
            dataOutputStream.flush();
            X.a(metaKey, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void syncMeta() {
        int n2;
        if (PlayerScope.changed("fs2_wheel_meta")) {
            loaded = false;
            metaKey = null;
        }
        String string = GodWheelFix.key();
        if (!loaded || metaKey == null || !metaKey.equals(string)) {
            metaKey = string;
            loaded = true;
            previewCursor = 0;
            previewN = 0;
            selectedIndex = -1;
            GodWheelFix.loadMeta();
        }
        if ((n2 = GodWheel.chestN) < 0) {
            n2 = 0;
        }
        if (n2 > MAX) {
            n2 = MAX;
        }
        boolean bl2 = metaN != n2;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 < metaN && metaId[i2] == GodWheel.chestId[i2] && metaQty[i2] == GodWheel.chestQty[i2]) continue;
            GodWheelFix.gen(i2, GodWheel.chestId[i2], GodWheel.chestQty[i2]);
            bl2 = true;
        }
        metaN = n2;
        if (bl2) {
            GodWheelFix.saveMeta();
        }
    }

    public static void addChest(int n2, int n3) {
        if (n3 <= 0) {
            return;
        }
        GodWheelFix.syncMeta();
        if (GodWheel.chestN < GodWheel.chestId.length) {
            int n4 = GodWheel.chestN;
            GodWheel.chestId[n4] = n2;
            GodWheel.chestQty[n4] = n3;
            GodWheel.chestN = n4 + 1;
            GodWheelFix.gen(n4, n2, n3);
            metaN = GodWheel.chestN;
            GodWheelFix.saveMeta();
            return;
        }
        for (int i2 = 0; i2 < GodWheel.chestN; ++i2) {
            if (GodWheel.chestId[i2] != n2) continue;
            long l2 = (long)GodWheel.chestQty[i2] + (long)n3;
            GodWheel.chestQty[i2] = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
            GodWheelFix.metaQty[i2] = GodWheel.chestQty[i2];
            GodWheelFix.saveMeta();
            return;
        }
    }

    private static int stackOf(int id) {
        for (int i = 0; i < GodWheel.chestN; ++i) {
            if (GodWheel.chestId[i] == id) {
                return i;
            }
        }
        return -1;
    }

    /** Số ô trống mà addChestAll cần. Mỗi phần tử là {id, số lượng}. */
    public static int slotsFor(int[][] rewards) {
        int slots = 0;
        for (int i = 0; i < rewards.length; ++i) {
            int id = rewards[i][0];
            boolean stacked = false;
            if (!WheelVipPatch.isWheelItem(id)) {
                stacked = stackOf(id) >= 0;
                for (int j = 0; j < i && !stacked; ++j) {
                    stacked = rewards[j][0] == id;
                }
            }
            if (!stacked) {
                ++slots;
            }
        }
        return slots;
    }

    /**
     * Thêm nhiều món rồi lưu 1 lần. Món có chỉ số ngẫu nhiên chiếm ô riêng, món khác cộng dồn.
     * Nơi gọi phải kiểm tra đủ chỗ bằng slotsFor trước.
     */
    public static void addChestAll(int[][] rewards) {
        GodWheelFix.syncMeta();
        for (int i = 0; i < rewards.length; ++i) {
            int id = rewards[i][0];
            int quantity = rewards[i][1];
            int slot = WheelVipPatch.isWheelItem(id) ? -1 : stackOf(id);
            if (slot < 0) {
                slot = GodWheel.chestN++;
                GodWheel.chestId[slot] = id;
                GodWheel.chestQty[slot] = quantity;
                GodWheelFix.gen(slot, id, quantity);
                metaN = GodWheel.chestN;
            } else {
                long total = (long)GodWheel.chestQty[slot] + (long)quantity;
                GodWheel.chestQty[slot] = total > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)total;
                GodWheelFix.metaQty[slot] = GodWheel.chestQty[slot];
            }
        }
        GodWheelFix.saveMeta();
        GodWheel.saveChest();
    }

    private static a.H[] optionsFor(int n2) {
        if (n2 >= 0 && n2 < metaN && WheelVipPatch.isWheelItem(metaId[n2])) {
            return WheelVipPatch.options(metaHp[n2], metaKi[n2], metaDmg[n2], metaLife[n2]);
        }
        return new a.H[0];
    }

    private static int previewSlotFor(int n2) {
        GodWheelFix.syncMeta();
        int n3 = GodWheel.chestN;
        if (n3 <= 0) {
            return -1;
        }
        if (previewCursor >= n3 || previewCursor < 0) {
            previewCursor = 0;
            previewN = 0;
            selectedIndex = -1;
        }
        for (int i2 = 0; i2 < 2; ++i2) {
            int n4 = i2 == 0 ? previewCursor : 0;
            int n5 = i2 == 0 ? n3 : previewCursor;
            for (int i3 = n4; i3 < n5; ++i3) {
                if (GodWheel.chestId[i3] != n2) continue;
                previewCursor = i3 + 1;
                return i3;
            }
        }
        return -1;
    }

    public static ab makeSideShopItem(int n2) {
        bK bK2;
        try {
            bK2 = bW.a((short)n2);
        }
        catch (Throwable throwable) {
            return null;
        }
        if (bK2 == null) {
            return null;
        }
        int n3 = GodWheelFix.previewSlotFor(n2);
        ab ab2 = new ab();
        ab2.a = bK2;
        ab2.jk = 99;
        ab2.jo = 0;
        ab2.jq = 0;
        ab2.M = 0L;
        ab2.b = GodWheelFix.optionsFor(n3);
        try {
            if (bK2.aK == 5) {
                ab2.g(y.a(n2), y.b(n2), y.c(n2), -1);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (previewN < MAX) {
            GodWheelFix.previewItems[GodWheelFix.previewN] = ab2;
            GodWheelFix.previewIndex[GodWheelFix.previewN] = n3;
            ++previewN;
        }
        return ab2;
    }

    public static void noteSelected(Object object) {
        selectedIndex = -1;
        if (!(object instanceof ab)) {
            return;
        }
        for (int i2 = 0; i2 < previewN; ++i2) {
            if (previewItems[i2] != object) continue;
            selectedIndex = previewIndex[i2];
            return;
        }
    }

    private static int freeCount(H h2) {
        if (h2 == null || h2.e == null) {
            return 0;
        }
        int n2 = 0;
        for (int i2 = 0; i2 < h2.e.length; ++i2) {
            w w2 = h2.e[i2];
            if (w2 != null && !w2.av()) continue;
            ++n2;
        }
        return n2;
    }

    private static int firstFree(H h2) {
        if (h2 == null || h2.e == null) {
            return -1;
        }
        for (int i2 = 0; i2 < h2.e.length; ++i2) {
            w w2 = h2.e[i2];
            if (w2 != null && !w2.av()) continue;
            return i2;
        }
        return -1;
    }

    private static w buildReward(int n2, int n3) {
        w w2 = w.b(n2, 1, -1, 0);
        if (w2 != null && n3 >= 0 && n3 < metaN && WheelVipPatch.isWheelItem(n2)) {
            w2.v(77, WheelVipPatch.hp(metaHp[n3]));
            w2.v(103, WheelVipPatch.stat(metaKi[n3]));
            w2.v(50, WheelVipPatch.stat(metaDmg[n3]));
            w2.v(5, WheelVipPatch.critDmg(metaHp[n3]));
            w2.v(14, WheelVipPatch.critRate(metaHp[n3]));
            if (metaLife[n3] > 0) {
                w2.v(185, metaLife[n3]);
                GodWheelFix.registerExpiry(n2, WheelVipPatch.hp(metaHp[n3]), WheelVipPatch.stat(metaKi[n3]), WheelVipPatch.stat(metaDmg[n3]), metaLife[n3]);
            }
        }
        return w2;
    }

    private static int totalQtyForId(int n2) {
        long l2 = 0L;
        for (int i2 = 0; i2 < GodWheel.chestN; ++i2) {
            if (GodWheel.chestId[i2] != n2) continue;
            l2 += (long)GodWheel.chestQty[i2];
        }
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    private static boolean legacyAdd(H h2, int n2, int n3) {
        int n4;
        if (n3 <= 0) {
            return true;
        }
        if (h2 == null || h2.e == null) {
            return false;
        }
        for (n4 = 0; n4 < h2.e.length; ++n4) {
            w w2 = h2.e[n4];
            if (w2 == null || w2.av() || w2.cG != n2 || w2.xh <= 0) continue;
            long l2 = (long)w2.xh + (long)n3;
            w2.xh = l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
            return true;
        }
        n4 = GodWheelFix.firstFree(h2);
        if (n4 < 0) {
            return false;
        }
        h2.e[n4] = w.b(n2, n3, -1, 0);
        return h2.e[n4] != null;
    }

    public static boolean addInv(H h2, int n2, int n3) {
        int n4;
        if (n3 <= 0) {
            return true;
        }
        GodWheelFix.syncMeta();
        if (GodWheelFix.indexOf(n2) < 0) {
            return GodWheelFix.legacyAdd(h2, n2, n3);
        }
        if (h2 == null || h2.e == null || GodWheelFix.freeCount(h2) < n3) {
            return false;
        }
        int n5 = GodWheelFix.totalQtyForId(n2);
        if (n3 == n5) {
            int n6 = 0;
            for (int i2 = 0; i2 < GodWheel.chestN && n6 < n3; ++i2) {
                if (GodWheel.chestId[i2] != n2) continue;
                int n7 = GodWheel.chestQty[i2];
                for (int i3 = 0; i3 < n7 && n6 < n3; ++n6, ++i3) {
                    int n8 = GodWheelFix.firstFree(h2);
                    if (n8 < 0) {
                        return false;
                    }
                    w w2 = GodWheelFix.buildReward(n2, i2);
                    if (w2 == null) {
                        return false;
                    }
                    h2.e[n8] = w2;
                }
            }
            return n6 == n3;
        }
        int n9 = selectedIndex;
        if (n9 < 0 || n9 >= GodWheel.chestN || GodWheel.chestId[n9] != n2) {
            n9 = -1;
            for (n4 = 0; n4 < GodWheel.chestN; ++n4) {
                if (GodWheel.chestId[n4] != n2) continue;
                n9 = n4;
                break;
            }
        }
        if (n9 < 0) {
            return false;
        }
        for (n4 = 0; n4 < n3; ++n4) {
            int n10 = GodWheelFix.firstFree(h2);
            if (n10 < 0) {
                return false;
            }
            w w3 = GodWheelFix.buildReward(n2, n9);
            if (w3 == null) {
                return false;
            }
            h2.e[n10] = w3;
        }
        return true;
    }

    public static void removeChest(int n2) {
        GodWheelFix.syncMeta();
        if (n2 < 0 || n2 >= GodWheel.chestN) {
            return;
        }
        for (int i2 = n2; i2 < metaN - 1; ++i2) {
            GodWheelFix.metaId[i2] = metaId[i2 + 1];
            GodWheelFix.metaQty[i2] = metaQty[i2 + 1];
            GodWheelFix.metaHp[i2] = metaHp[i2 + 1];
            GodWheelFix.metaKi[i2] = metaKi[i2 + 1];
            GodWheelFix.metaDmg[i2] = metaDmg[i2 + 1];
            GodWheelFix.metaLife[i2] = metaLife[i2 + 1];
        }
        if (metaN > 0) {
            --metaN;
        }
        GodWheel.removeChest(n2);
        previewCursor = 0;
        previewN = 0;
        selectedIndex = -1;
        GodWheelFix.saveMeta();
    }

    static {
        RNG = new Random();
        MATERIAL_POOL = new int[]{220, 221, 222, 223, 224, 441, 442, 443, 444, 445, 446, 447, 188, 189, 190};
        expId = new int[256];
        expHp = new int[256];
        expKi = new int[256];
        expDmg = new int[256];
        expLife = new int[256];
        expAt = new long[256];
        previewItems = new ab[MAX];
        previewIndex = new int[MAX];
        selectedIndex = -1;
        WL_ALL = new int[]{1731, 1732, 1553, 1693, 1632, 1741, 1742, 1743, 1476, 1657, 1667, 1503, 1504, 1744, 1745, 1746, 1587, 1590, 1557, 1669, 1670, 1675, 1679, 1680, 1751, 1502, 1539, 1531, 1562, 1574, 1577, 1687, 1688, 1689, 1467, 1722, 1681, 1702, 1713, 1735, 1603, 1733, 1734, 1724, 1711, 1550, 1551, 1573, 1631, 1458, 1609, 1613, 1039, 1040, 1046, 1107, 1114, 1188, 1202, 1203, 1207, 1224, 1225, 1226, 1243, 1244, 1256, 1318, 1347, 1414, 1435, 1452, 1482, 1497, 1564, 1568, 1596, 1597, 1611, 1620, 1621, 1622, 1629, 1630, 1633, 1654, 1668, 1682, 1683, 1686, 1712, 1714, 1727, 1729, 1748, 78, 467, 468, 469, 470, 471, 740, 741, 745, 766, 767, 768, 769, 770, 771, 772, 773, 774, 775, 776, 777, 778, 779, 780, 781, 782, 783, 784, 785, 786, 787, 788, 789, 790, 791, 792, 793, 794, 800, 801, 802, 803, 804, 805, 814, 815, 816, 817, 822, 823, 852, 865, 954, 955, 966, 982, 983, 994, 995, 996, 997, 998, 999, 1000, 1001, 1007, 1013, 1021, 1022, 1023, 1024, 1025, 1026, 1027, 1028, 1030, 1031, 1047, 1100, 1108, 1109, 1110, 1111, 1112, 1113, 1128, 1129, 1130, 1137, 1138, 1139, 1140, 1142, 1149, 1158, 1159, 1160, 1161, 1162, 1163, 1164, 1185, 1186, 1197, 1206, 1213, 1223, 1230, 1231, 1254, 1301, 1303, 1344, 1358, 1359, 1360, 1361, 1386, 1456, 1478, 1479, 1515, 1519, 1520, 1572, 1617, 1618, 1619, 1623, 1624, 1626, 1694, 1699, 1706, 1721, 1772, 1773, 1806, 346, 347, 348, 349, 350, 351, 396, 532, 733, 734, 735, 743, 744, 746, 795, 849, 897, 920, 1092, 1131, 1144, 1172, 1252, 1253, 1272, 1273, 1345, 1346, 1363, 1443, 1455, 1465, 1466, 1468, 1477, 1487, 1513, 1534, 1541, 1554, 1555, 1563, 1578, 1625, 1676, 1677, 1678, 1704, 1749};
        WL_HP = new int[]{30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 15, 10, 5, 5, 5, 5, 8, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 10, 15, 15, 10, 10, 15, 15, 10, 15, 10, 15, 15, 10, 10, 10, 10, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 5, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 18, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 10, 15, 15, 10, 15, 15, 15, 15, 15, 15, 10};
        WL_KI = new int[]{30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 15, 10, 5, 5, 5, 5, 8, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 10, 15, 15, 10, 10, 15, 15, 10, 18, 10, 15, 15, 10, 10, 10, 10, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 5, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 10, 15, 15, 10, 15, 15, 15, 15, 15, 15, 10};
        WL_DMG = new int[]{30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 18, 10, 5, 5, 5, 5, 8, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 10, 15, 15, 10, 10, 15, 15, 10, 15, 10, 15, 15, 10, 10, 10, 10, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 5, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 10, 15, 15, 10, 15, 15, 15, 15, 15, 15, 10};
    }

    private static boolean hasExactInArray(w[] wArray, int n2) {
        if (wArray == null) {
            return false;
        }
        for (int i2 = 0; i2 < wArray.length; ++i2) {
            if (!GodWheelFix.matchesExpiry(wArray[i2], n2)) continue;
            return true;
        }
        return false;
    }

    private static boolean restoreInArray(w[] wArray, int n2) {
        if (wArray == null) {
            return false;
        }
        for (int i2 = 0; i2 < wArray.length; ++i2) {
            w w2 = wArray[i2];
            if (w2 == null || w2.av() || w2.cG != expId[n2] || w2.L(77) != expHp[n2] || w2.L(103) != expKi[n2] || w2.L(50) != expDmg[n2] || w2.L(185) > 0) continue;
            w2.v(185, expLife[n2]);
            return true;
        }
        return false;
    }

    private static void restoreExpiryOptions(H h2) {
        if (h2 == null) {
            return;
        }
        // MOD: tắt expiry Wheel Vip — không restore option 185 vào item
        if (false) {
            if (expN <= 0) {
                return;
            }
            boolean bl2 = false; 
            for (int i2 = 0; i2 < expN; ++i2) {
                if (GodWheelFix.hasExactInArray(h2.e, i2) || GodWheelFix.hasExactInArray(h2.b, i2) || GodWheelFix.hasExactInArray(h2.c, i2) || GodWheelFix.hasExactInArray(h2.d, i2) || GodWheelFix.hasExactInArray(h2.f, i2) || GodWheelFix.hasExactInArray(h2.g, i2) || !GodWheelFix.restoreInArray(h2.e, i2) && !GodWheelFix.restoreInArray(h2.b, i2) && !GodWheelFix.restoreInArray(h2.c, i2) && !GodWheelFix.restoreInArray(h2.d, i2) && !GodWheelFix.restoreInArray(h2.f, i2) && !GodWheelFix.restoreInArray(h2.g, i2)) continue;
                bl2 = true;
            }
            if (bl2) {
                GodWheel.savePlayer(h2);
            }
        }
    }
}

