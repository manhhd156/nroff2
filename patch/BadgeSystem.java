/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.H;
import a.ab;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.BadgeMissingDataGuard;
import patch.BadgeUI;
import patch.KKRBridge;
import patch.NativeWorldChat;
import patch.PlayerScope;
import patch.RoamingMiniBadge;
import patch.Store;
import patch.WolfHerculeBoss;
import patch.WorldBossBadgeRegistry;

public final class BadgeSystem {
    private static final String KEY = "badge_native_v2";
    private static final int MAGIC = 1111770930;
    private static String loadedScope = "";
    private static long dayKey;
    private static long goldToday;
    private static int itemPickToday;
    private static int plus7Today;
    private static int shenron1;
    private static int worldBossKills;
    private static int hardQuest;
    private static int wolf;
    private static int chest12;
    private static boolean top1;
    private static boolean fan;
    private static boolean em;
    private static int activeEffect;
    private static int[] owned;
    private static long nextTick;
    private static c_0 lastWorldBossActor;
    private static long lastWorldBossAt;

    private BadgeSystem() {
    }

    public static synchronized void tick() {
        BadgeSystem.ensureLoaded();
        BadgeSystem.resetDayIfNeeded();
        long l2 = System.currentTimeMillis();
        if (l2 < nextTick) {
            return;
        }
        nextTick = l2 + 5000L;
        BadgeSystem.checkMotherDragon();
    }

    private static long currentDayKey() {
        return (System.currentTimeMillis() + 25200000L) / 86400000L;
    }

    private static void clearState() {
        dayKey = BadgeSystem.currentDayKey();
        goldToday = 0L;
        itemPickToday = 0;
        plus7Today = 0;
        shenron1 = 0;
        worldBossKills = 0;
        hardQuest = 0;
        wolf = 0;
        chest12 = 0;
        top1 = false;
        fan = false;
        em = false;
        activeEffect = -1;
        owned = new int[0];
        nextTick = 0L;
        lastWorldBossActor = null;
        lastWorldBossAt = 0L;
    }

    private static void resetDayIfNeeded() {
        long l2 = BadgeSystem.currentDayKey();
        if (dayKey == 0L) {
            dayKey = l2;
            return;
        }
        if (dayKey != l2) {
            dayKey = l2;
            goldToday = 0L;
            itemPickToday = 0;
            plus7Today = 0;
            BadgeSystem.save();
        }
    }

    private static void ensureLoaded() {
        String string;
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string = "none";
        }
        if (string == null) {
            string = "none";
        }
        if (string.equals(loadedScope)) {
            return;
        }
        loadedScope = string;
        BadgeSystem.clearState();
        byte[] byArray = null;
        try {
            byArray = Store.read(PlayerScope.key(KEY));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (byArray == null || byArray.length == 0) {
            return;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1111770930) {
                return;
            }
            dayKey = dataInputStream.readLong();
            goldToday = dataInputStream.readLong();
            itemPickToday = dataInputStream.readInt();
            plus7Today = dataInputStream.readInt();
            shenron1 = dataInputStream.readInt();
            worldBossKills = dataInputStream.readInt();
            hardQuest = dataInputStream.readInt();
            wolf = dataInputStream.readInt();
            chest12 = dataInputStream.readInt();
            top1 = dataInputStream.readBoolean();
            fan = dataInputStream.readBoolean();
            em = dataInputStream.readBoolean();
            activeEffect = dataInputStream.readInt();
            int n2 = dataInputStream.readInt();
            if (n2 < 0 || n2 > 128) {
                n2 = 0;
            }
            owned = new int[n2];
            for (int i = 0; i < n2; ++i) {
                BadgeSystem.owned[i] = dataInputStream.readInt();
            }
            if (activeEffect != -1 && !BadgeSystem.isOwnedNoLoad(activeEffect)) {
                activeEffect = -1;
            }
        }
        catch (Throwable throwable) {
            BadgeSystem.clearState();
        }
        BadgeSystem.resetDayIfNeeded();
    }

    private static void save() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1111770930);
            dataOutputStream.writeLong(dayKey);
            dataOutputStream.writeLong(goldToday);
            dataOutputStream.writeInt(itemPickToday);
            dataOutputStream.writeInt(plus7Today);
            dataOutputStream.writeInt(shenron1);
            dataOutputStream.writeInt(worldBossKills);
            dataOutputStream.writeInt(hardQuest);
            dataOutputStream.writeInt(wolf);
            dataOutputStream.writeInt(chest12);
            dataOutputStream.writeBoolean(top1);
            dataOutputStream.writeBoolean(fan);
            dataOutputStream.writeBoolean(em);
            dataOutputStream.writeInt(activeEffect);
            dataOutputStream.writeInt(owned.length);
            for (int i = 0; i < owned.length; ++i) {
                dataOutputStream.writeInt(owned[i]);
            }
            dataOutputStream.flush();
            Store.write(PlayerScope.key(KEY), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean isOwnedNoLoad(int n2) {
        if (owned == null) {
            return false;
        }
        for (int i = 0; i < owned.length; ++i) {
            if (owned[i] != n2) continue;
            return true;
        }
        return false;
    }

    public static synchronized boolean isOwned(int n2) {
        BadgeSystem.ensureLoaded();
        return BadgeSystem.isOwnedNoLoad(n2);
    }

    private static void unlock(int n2) {
        if (BadgeSystem.isUnavailableEffect(n2) || BadgeSystem.isOwnedNoLoad(n2)) {
            return;
        }
        int[] nArray = new int[owned.length + 1];
        System.arraycopy(owned, 0, nArray, 0, owned.length);
        nArray[BadgeSystem.owned.length] = n2;
        owned = nArray;
        activeEffect = n2;
        BadgeSystem.save();
        BadgeSystem.hollywood("\u00ca, c\u00f3 1 c\u00e1i danh hi\u1ec7u ho\u00e0n th\u00e0nh r\u1ed3i k\u00eca");
        if (n2 == 253) {
            BadgeSystem.hollywood("\u0111m tao bi\u1ebft ngay m\u00e0y gay m\u00e0");
        }
    }

    private static void hollywood(String string) {
        NativeWorldChat.hollywoodFormatted("[Th\u1ebf gi\u1edbi] Mr. Hollywood: " + string);
    }

    public static synchronized void onGroundCurrency(int n2, int n3) {
        BadgeSystem.ensureLoaded();
        BadgeSystem.resetDayIfNeeded();
        if (n2 != 9 || n3 <= 0 || BadgeSystem.isOwnedNoLoad(218)) {
            return;
        }
        long l2 = goldToday + (long)n3;
        if (l2 < goldToday) {
            l2 = Long.MAX_VALUE;
        }
        if ((goldToday = l2) >= 1000000000L) {
            BadgeSystem.unlock(218);
        }
        BadgeSystem.save();
    }

    public static synchronized void onGroundItemPicked(int n2, int n3) {
        BadgeSystem.ensureLoaded();
        BadgeSystem.resetDayIfNeeded();
        if (BadgeSystem.isOwnedNoLoad(224)) {
            return;
        }
        if (itemPickToday < 500) {
            ++itemPickToday;
        }
        if (itemPickToday >= 500) {
            BadgeSystem.unlock(224);
        }
        BadgeSystem.save();
    }

    public static synchronized void onUpgradeResult(boolean bl2, int n2) {
        BadgeSystem.ensureLoaded();
        BadgeSystem.resetDayIfNeeded();
        if (!bl2 || n2 != 6 || BadgeSystem.isOwnedNoLoad(221)) {
            return;
        }
        if (plus7Today < 5) {
            ++plus7Today;
        }
        if (plus7Today >= 5) {
            BadgeSystem.unlock(221);
        }
        BadgeSystem.save();
    }

    public static synchronized void onShenronSummoned(int n2) {
        BadgeSystem.ensureLoaded();
        if (n2 != 1 || BadgeSystem.isOwnedNoLoad(219)) {
            return;
        }
        if (shenron1 < 100) {
            ++shenron1;
        }
        if (shenron1 >= 100) {
            BadgeSystem.unlock(219);
        }
        BadgeSystem.save();
    }

    public static synchronized void onDailyQuestClaim(int n2) {
        BadgeSystem.ensureLoaded();
        if (n2 != 2 || BadgeSystem.isOwnedNoLoad(223)) {
            return;
        }
        if (hardQuest < 10) {
            ++hardQuest;
        }
        if (hardQuest >= 10) {
            BadgeSystem.unlock(223);
        }
        BadgeSystem.save();
    }

    public static synchronized void onSuperLeagueFinish(boolean bl2, int n2) {
        BadgeSystem.ensureLoaded();
        if (!bl2 || n2 != 1 || BadgeSystem.isOwnedNoLoad(222)) {
            return;
        }
        top1 = true;
        BadgeSystem.unlock(222);
        BadgeSystem.save();
    }

    public static synchronized void onWoodChestOpened(int n2) {
        BadgeSystem.ensureLoaded();
        if (n2 != 12 || BadgeSystem.isOwnedNoLoad(240) && BadgeSystem.isOwnedNoLoad(242) && BadgeSystem.isOwnedNoLoad(243)) {
            return;
        }
        if (chest12 < 30) {
            ++chest12;
        }
        if (chest12 >= 10) {
            BadgeSystem.unlock(240);
        }
        if (chest12 >= 20) {
            BadgeSystem.unlock(242);
        }
        if (chest12 >= 30) {
            BadgeSystem.unlock(243);
        }
        BadgeSystem.save();
    }

    public static synchronized void onWolfSatisfied() {
        BadgeSystem.ensureLoaded();
        if (BadgeSystem.isOwnedNoLoad(215)) {
            return;
        }
        if (wolf < 20) {
            ++wolf;
        }
        if (wolf >= 20) {
            BadgeSystem.unlock(215);
        }
        BadgeSystem.save();
    }

    public static synchronized void onBossDead(c_0 c_02) {
        BadgeSystem.ensureLoaded();
        if (c_02 == null) {
            return;
        }
        boolean bl2 = false;
        try {
            if (WolfHerculeBoss.isBossActor(c_02) && !BadgeSystem.isOwnedNoLoad(215)) {
                if (wolf < 20) {
                    ++wolf;
                }
                if (wolf >= 20) {
                    BadgeSystem.unlock(215);
                }
                bl2 = true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (!BadgeSystem.isOwnedNoLoad(220) && WorldBossBadgeRegistry.isWorldBossActor(c_02)) {
                long l2 = System.currentTimeMillis();
                if (c_02 != lastWorldBossActor || l2 - lastWorldBossAt > 3000L) {
                    lastWorldBossActor = c_02;
                    lastWorldBossAt = l2;
                    if (worldBossKills < 300) {
                        ++worldBossKills;
                    }
                    if (worldBossKills >= 300) {
                        BadgeSystem.unlock(220);
                    }
                    bl2 = true;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (bl2) {
            BadgeSystem.save();
        }
    }

    public static synchronized void onLocalChat(String string) {
        BadgeSystem.ensureLoaded();
        if (string == null || BadgeSystem.isOwnedNoLoad(228)) {
            return;
        }
        if ("t\u00f4i y\u00eau mr. hollywood".equals(string.trim().toLowerCase())) {
            fan = true;
            BadgeSystem.unlock(228);
            BadgeSystem.save();
        }
    }

    public static synchronized boolean beforeWorldChat(String string) {
        BadgeSystem.ensureLoaded();
        BadgeSystem.resetDayIfNeeded();
        if (string == null || string.trim().length() == 0) {
            return false;
        }
        Object object = KKRBridge.player();
        int n2 = KKRBridge.playerGem(object);
        if (n2 < 5) {
            KKRBridge.msg("B\u1ea1n kh\u00f4ng \u0111\u1ee7 5 ng\u1ecdc \u0111\u1ec3 chat k\u00eanh th\u1ebf gi\u1edbi");
            return false;
        }
        KKRBridge.setPlayerGem(object, n2 - 5);
        KKRBridge.savePlayer();
        String string2 = KKRBridge.playerName(object);
        if (string2 == null || string2.length() == 0) {
            string2 = "Ng\u01b0\u1eddi ch\u01a1i";
        }
        NativeWorldChat.playerFormatted("[Th\u1ebf gi\u1edbi] " + string2 + ": " + string);
        if (!BadgeSystem.isOwnedNoLoad(253) && "t\u00f4i b\u1ecb gay".equals(string.trim().toLowerCase())) {
            em = true;
            BadgeSystem.unlock(253);
            BadgeSystem.save();
        }
        return false;
    }

    private static void checkMotherDragon() {
        if (BadgeSystem.isOwnedNoLoad(256)) {
            return;
        }
        if (BadgeSystem.babyDragonCount() >= 7) {
            BadgeSystem.unlock(256);
        }
    }

    private static Field field(Class clazz, String string) throws Exception {
        Field field = clazz.getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static boolean isPermanentItem(Object object, int n2) {
        if (object == null) {
            return false;
        }
        try {
            Object object2;
            Class<?> clazz = object.getClass();
            int n3 = BadgeSystem.field(clazz, "cG").getInt(object);
            int n4 = BadgeSystem.field(clazz, "xh").getInt(object);
            if (n3 != n2 || n4 <= 0) {
                return false;
            }
            try {
                Method method = clazz.getDeclaredMethod("av", new Class[0]);
                method.setAccessible(true);
                object2 = method.invoke(object, new Object[0]);
                if (object2 instanceof Boolean && ((Boolean)object2).booleanValue()) {
                    return false;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            int n5 = BadgeSystem.field(clazz, "xk").getInt(object);
            object2 = (int[])BadgeSystem.field(clazz, "cE").get(object);
            int[] nArray = (int[])BadgeSystem.field(clazz, "cF").get(object);
            if (object2 != null && nArray != null) {
                if (n5 > ((Object)object2).length) {
                    n5 = ((Object)object2).length;
                }
                if (n5 > nArray.length) {
                    n5 = nArray.length;
                }
                for (int i = 0; i < n5; ++i) {
                    if (object2[i] != 93 || nArray[i] <= 0) continue;
                    return false;
                }
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean hasPermanentIn(Object object, String string, int n2) {
        try {
            Object object2 = BadgeSystem.field(object.getClass(), string).get(object);
            if (object2 == null || !object2.getClass().isArray()) {
                return false;
            }
            int n3 = Array.getLength(object2);
            for (int i = 0; i < n3; ++i) {
                Object object3 = Array.get(object2, i);
                if (!BadgeSystem.isPermanentItem(object3, n2)) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static int babyDragonCount() {
        int n2 = 0;
        try {
            Object object = KKRBridge.player();
            if (object == null) {
                return 0;
            }
            for (int i = 1765; i <= 1771; ++i) {
                if (!BadgeSystem.hasPermanentIn(object, "e", i) && !BadgeSystem.hasPermanentIn(object, "d", i) && !BadgeSystem.hasPermanentIn(object, "f", i)) continue;
                ++n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n2;
    }

    private static boolean isUnavailableEffect(int n2) {
        return n2 == 216 || n2 == 226 || n2 == 247;
    }

    private static int rowId(Object object) {
        try {
            if (!(object instanceof ab)) {
                return -1;
            }
            return BadgeUI.rowKey(object);
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static int itemByRow(int n2) {
        switch (n2) {
            case 750: 
            case 762: {
                return 1286;
            }
            case 751: 
            case 763: {
                return 1287;
            }
            case 752: 
            case 764: {
                return 1289;
            }
            case 753: 
            case 765: {
                return 1290;
            }
            case 754: 
            case 766: {
                return 1291;
            }
            case 755: 
            case 767: {
                return 1292;
            }
            case 756: 
            case 768: {
                return 1293;
            }
            case 757: 
            case 769: {
                return 1294;
            }
            case 758: 
            case 770: {
                return 1295;
            }
            case 759: 
            case 771: {
                return 1296;
            }
            case 760: 
            case 772: {
                return 1299;
            }
            case 761: 
            case 773: {
                return 1300;
            }
            case 901: 
            case 948: {
                return 1392;
            }
            case 902: 
            case 949: {
                return 1393;
            }
            case 903: 
            case 950: {
                return 1394;
            }
            case 904: 
            case 951: {
                return 1457;
            }
            case 905: 
            case 952: {
                return 1514;
            }
            case 955: 
            case 956: {
                return 1790;
            }
            case 997: 
            case 998: {
                return 1297;
            }
        }
        return -1;
    }

    private static int effectByItem(int n2) {
        switch (n2) {
            case 1286: {
                return 215;
            }
            case 1287: {
                return 216;
            }
            case 1289: {
                return 218;
            }
            case 1290: {
                return 219;
            }
            case 1291: {
                return 220;
            }
            case 1292: {
                return 221;
            }
            case 1293: {
                return 222;
            }
            case 1294: {
                return 223;
            }
            case 1295: {
                return 224;
            }
            case 1296: {
                return 225;
            }
            case 1297: {
                return 226;
            }
            case 1299: {
                return 228;
            }
            case 1300: {
                return 229;
            }
            case 1392: {
                return 240;
            }
            case 1393: {
                return 242;
            }
            case 1394: {
                return 243;
            }
            case 1457: {
                return 247;
            }
            case 1514: {
                return 253;
            }
            case 1790: {
                return 256;
            }
        }
        return -1;
    }

    private static boolean isOwnedTabRow(int n2) {
        return n2 >= 762 && n2 <= 773 || n2 >= 948 && n2 <= 952 || n2 == 956 || n2 == 998;
    }

    public static synchronized String buyLabel(String string, Object object) {
        BadgeSystem.ensureLoaded();
        BadgeSystem.resetDayIfNeeded();
        int n2 = BadgeSystem.rowId(object);
        int n3 = BadgeSystem.itemByRow(n2);
        if (n3 < 0) {
            return string;
        }
        int n4 = BadgeSystem.effectByItem(n3);
        BadgeSystem.prepareProgress(object, n4);
        if (BadgeSystem.isOwnedTabRow(n2)) {
            if (!BadgeSystem.isOwnedNoLoad(n4)) {
                return "Ch\u01b0a s\u1edf h\u1eefu";
            }
            return activeEffect == n4 ? "Th\u00e1o" : "S\u1eed d\u1ee5ng";
        }
        return "Xem ti\u1ebfn \u0111\u1ed9";
    }

    public static synchronized int displayCost(int n2, Object object) {
        return BadgeSystem.itemByRow(BadgeSystem.rowId(object)) >= 0 ? 0 : n2;
    }

    public static synchronized boolean handleTitleShopAction(Object object) {
        if (BadgeMissingDataGuard.block(object)) {
            return true;
        }
        BadgeSystem.ensureLoaded();
        BadgeSystem.resetDayIfNeeded();
        int n2 = BadgeSystem.rowId(object);
        int n3 = BadgeSystem.itemByRow(n2);
        if (n3 < 0) {
            return false;
        }
        int n4 = BadgeSystem.effectByItem(n3);
        if (BadgeSystem.isUnavailableEffect(n4)) {
            KKRBridge.msg("Danh hi\u1ec7u ch\u01b0a kh\u1ea3 d\u1ee5ng trong th\u1eddi \u0111i\u1ec3m hi\u1ec7n t\u1ea1i");
            return true;
        }
        if (BadgeSystem.isOwnedTabRow(n2)) {
            if (!BadgeSystem.isOwnedNoLoad(n4)) {
                KKRBridge.msg("B\u1ea1n ch\u01b0a s\u1edf h\u1eefu danh hi\u1ec7u n\u00e0y.\n" + BadgeSystem.conditionText(n4) + "\nHo\u00e0n th\u00e0nh " + BadgeSystem.progressPercent(n4) + "%");
                return true;
            }
            if (activeEffect == n4) {
                activeEffect = -1;
                BadgeSystem.save();
                KKRBridge.msg("\u0110\u00e3 th\u00e1o danh hi\u1ec7u");
            } else {
                activeEffect = n4;
                BadgeSystem.save();
                KKRBridge.msg("\u0110\u00e3 s\u1eed d\u1ee5ng danh hi\u1ec7u");
            }
            return true;
        }
        if (BadgeSystem.isOwnedNoLoad(n4)) {
            KKRBridge.msg("Danh hi\u1ec7u \u0111\u00e3 ho\u00e0n th\u00e0nh.\nHo\u00e0n th\u00e0nh 100%");
        } else {
            KKRBridge.msg(BadgeSystem.conditionText(n4) + "\nHo\u00e0n th\u00e0nh " + BadgeSystem.progressPercent(n4) + "%");
        }
        return true;
    }

    private static void prepareProgress(Object object, int n2) {
        try {
            if (!(object instanceof ab)) {
                return;
            }
            ab ab2 = (ab)object;
            H[] hArray = ab2.b;
            int n3 = BadgeSystem.progressPercent(n2);
            int n4 = 0;
            if (hArray != null) {
                for (int i = 0; i < hArray.length; ++i) {
                    if (hArray[i] == null || hArray[i].a == null || hArray[i].a.ui == 220) continue;
                    ++n4;
                }
            }
            H[] hArray2 = new H[n4 + 1];
            int n5 = 0;
            if (hArray != null) {
                for (int i = 0; i < hArray.length; ++i) {
                    if (hArray[i] == null || hArray[i].a == null || hArray[i].a.ui == 220) continue;
                    hArray2[n5++] = hArray[i];
                }
            }
            hArray2[n5] = new H(220, n3);
            ab2.b = hArray2;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int progressPercent(int n2) {
        int n3 = RoamingMiniBadge.progressPercent(n2);
        if (n3 != -1) {
            return n3;
        }
        if (BadgeSystem.isOwnedNoLoad(n2)) {
            return 100;
        }
        long l2 = 0L;
        long l3 = 1L;
        switch (n2) {
            case 215: {
                l2 = wolf;
                l3 = 20L;
                break;
            }
            case 216: 
            case 225: 
            case 226: 
            case 229: 
            case 247: {
                return 0;
            }
            case 218: {
                l2 = goldToday;
                l3 = 1000000000L;
                break;
            }
            case 219: {
                l2 = shenron1;
                l3 = 100L;
                break;
            }
            case 220: {
                l2 = worldBossKills;
                l3 = 300L;
                break;
            }
            case 221: {
                l2 = plus7Today;
                l3 = 5L;
                break;
            }
            case 222: {
                l2 = top1 ? 1L : 0L;
                l3 = 1L;
                break;
            }
            case 223: {
                l2 = hardQuest;
                l3 = 10L;
                break;
            }
            case 224: {
                l2 = itemPickToday;
                l3 = 500L;
                break;
            }
            case 228: {
                l2 = fan ? 1L : 0L;
                l3 = 1L;
                break;
            }
            case 240: {
                l2 = chest12;
                l3 = 10L;
                break;
            }
            case 242: {
                l2 = chest12;
                l3 = 20L;
                break;
            }
            case 243: {
                l2 = chest12;
                l3 = 30L;
                break;
            }
            case 253: {
                l2 = em ? 1L : 0L;
                l3 = 1L;
                break;
            }
            case 256: {
                l2 = BadgeSystem.babyDragonCount();
                l3 = 7L;
                break;
            }
            default: {
                return 0;
            }
        }
        long l4 = l2 * 100L / l3;
        if (l4 < 0L) {
            l4 = 0L;
        }
        if (l4 > 100L) {
            l4 = 100L;
        }
        return (int)l4;
    }

    private static String conditionText(int n2) {
        String string = RoamingMiniBadge.conditionText(n2);
        if (string != null) {
            return string;
        }
        switch (n2) {
            case 215: {
                return "\u0110\u00e1nh b\u1ea1i ho\u1eb7c cho X\u01b0\u01a1ng S\u00f3i 20 l\u1ea7n";
            }
            case 216: {
                return "Danh hi\u1ec7u ch\u01b0a kh\u1ea3 d\u1ee5ng trong th\u1eddi \u0111i\u1ec3m hi\u1ec7n t\u1ea1i";
            }
            case 218: {
                return "Nh\u1eb7t \u0111\u1ee7 1 t\u1ef7 v\u00e0ng trong 1 ng\u00e0y";
            }
            case 219: {
                return "\u01af\u1edbc R\u1ed3ng Th\u1ea7n t\u1eeb Ng\u1ecdc 1 Sao 100 l\u1ea7n";
            }
            case 220: {
                return "H\u1ea1 t\u1ed5ng c\u1ed9ng 300 Boss Th\u1ebf Gi\u1edbi";
            }
            case 221: {
                return "\u0110\u1eadp 5 trang b\u1ecb l\u00ean +7 trong 1 ng\u00e0y";
            }
            case 222: {
                return "\u0110\u1ea1t Top 1 \u0110\u1ea1i H\u1ed9i V\u00f5 \u0110\u00e0i Si\u00eau H\u1ea1ng";
            }
            case 223: {
                return "Ho\u00e0n th\u00e0nh 10 Nhi\u1ec7m V\u1ee5 Kh\u00f3 t\u1ea1i B\u00f2 M\u1ed9ng";
            }
            case 224: {
                return "Nh\u1eb7t \u0111\u1ed3 500 l\u1ea7n trong 1 ng\u00e0y";
            }
            case 225: {
                return "Danh hi\u1ec7u ch\u01b0a kh\u1ea3 d\u1ee5ng trong th\u1eddi \u0111i\u1ec3m hi\u1ec7n t\u1ea1i";
            }
            case 226: {
                return "Danh hi\u1ec7u ch\u01b0a kh\u1ea3 d\u1ee5ng trong th\u1eddi \u0111i\u1ec3m hi\u1ec7n t\u1ea1i";
            }
            case 228: {
                return "Chat: t\u00f4i y\u00eau mr. hollywood";
            }
            case 229: {
                return "Danh hi\u1ec7u ch\u01b0a kh\u1ea3 d\u1ee5ng trong th\u1eddi \u0111i\u1ec3m hi\u1ec7n t\u1ea1i";
            }
            case 240: {
                return "M\u1edf R\u01b0\u01a1ng G\u1ed7 C\u1ea5p 12 10 l\u1ea7n";
            }
            case 242: {
                return "M\u1edf R\u01b0\u01a1ng G\u1ed7 C\u1ea5p 12 20 l\u1ea7n";
            }
            case 243: {
                return "M\u1edf R\u01b0\u01a1ng G\u1ed7 C\u1ea5p 12 30 l\u1ea7n";
            }
            case 247: {
                return "Danh hi\u1ec7u ch\u01b0a kh\u1ea3 d\u1ee5ng trong th\u1eddi \u0111i\u1ec3m hi\u1ec7n t\u1ea1i";
            }
            case 253: {
                return "Chat th\u1ebf gi\u1edbi: t\u00f4i b\u1ecb gay";
            }
            case 256: {
                return "S\u1edf h\u1eefu \u0111\u1ee7 7 R\u1ed3ng Nh\u00ed v\u0129nh vi\u1ec5n";
            }
        }
        return "Danh hi\u1ec7u";
    }

    static {
        activeEffect = -1;
        owned = new int[0];
    }

    public static synchronized int activeEffectForRender() {
        BadgeSystem.ensureLoaded();
        return activeEffect;
    }
}

