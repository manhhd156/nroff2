/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.H;
import a.I;
import a.W;
import a.aK;
import a.bu_0;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import patch.BrolyZCard505;
import patch.CollectionCardBonus;
import patch.CollectionFragmentSystem;
import patch.CollectionOffline;
import patch.DH23Access;
import patch.GiftCodeClaimStore;
import patch.GokuMuiCardBonus;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.VegetaEgoCollectionBonus;

public final class BrolyCollection397 {
    private static final String EQUIP_KEY = "broly_dbs_collection_equipped_v1";
    private static final String BASE = "/broly214/player/Parado/frame_00";
    private static final int[] WIDTHS = new int[]{41, 41, 41, 43, 41, 41};
    private static final int[] HEIGHTS = new int[]{66, 65, 64, 63, 64, 65};
    private static final Image[] IDLE = new Image[6];
    private static final boolean[] ATTEMPTED = new boolean[6];
    private static String rageAccount = "";
    private static long lastHitMillis;
    private static long lastStackMillis;
    private static int rageStacks;
    private static boolean sessionLookedUp;
    private static Method sessionGetter;
    private static Field sessionStats;

    private BrolyCollection397() {
    }

    public static boolean unlocked() {
        try {
            return CollectionFragmentSystem.level(23) > 0;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int level() {
        try {
            return Math.min(3, Math.max(0, CollectionFragmentSystem.level(23)));
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static boolean equipped() {
        try {
            byte[] byArray = GiftCodeClaimStore.a(PlayerScope.key(EQUIP_KEY));
            return byArray != null && byArray.length > 0 && byArray[0] == 1;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static int equippedOthers() {
        int n2 = 0;
        try {
            Class<?> clazz = Class.forName("patch.CollectionOffline");
            Field field = clazz.getDeclaredField("equipped");
            field.setAccessible(true);
            byte[] byArray = (byte[])field.get(null);
            if (byArray != null) {
                for (byte by2 : byArray) {
                    if (by2 == 0) continue;
                    ++n2;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (GokuMuiCardBonus.equipped()) {
                ++n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (VegetaEgoCollectionBonus.equipped()) {
                ++n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n2;
    }

    public static boolean handle(int n2, int n3) {
        if (n2 != 1 || n3 != 24) {
            return false;
        }
        if (!BrolyCollection397.unlocked()) {
            return true;
        }
        try {
            if (!BrolyCollection397.equipped() && BrolyCollection397.equippedOthers() >= 5) {
                KKRBridge.msg("S\u1ed5 s\u01b0u t\u1ea7m ch\u1ec9 s\u1eed d\u1ee5ng t\u1ed1i \u0111a 5 th\u1ebb.");
                return true;
            }
            GiftCodeClaimStore.a(PlayerScope.key(EQUIP_KEY), new byte[]{(byte)(!BrolyCollection397.equipped() ? 1 : 0)});
            CollectionCardBonus.refreshPlayerStats();
            CollectionOffline.handle(0, 0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    private static H option(int n2, int n3, String string) {
        H h = new H(77, n2);
        h.C = (byte)n3;
        bu_0 bu_02 = new bu_0();
        bu_02.hL = string;
        h.a = bu_02;
        return h;
    }

    public static void configure(I i) {
        if (i == null) {
            return;
        }
        i.ft = 17641;
        i.A = "\u0110\u00e1nh tr\u00fang nh\u1eadn 1 c\u1ed9ng d\u1ed3n Cu\u1ed3ng N\u1ed9 (t\u1ed1i \u0111a 5). M\u1ed7i l\u1ea7n c\u1ed9ng d\u1ed3n c\u00e1ch nhau \u00edt nh\u1ea5t 0,5 gi\u00e2y; sau 5 gi\u00e2y kh\u00f4ng \u0111\u00e1nh tr\u00fang, m\u1ea5t h\u1ebft c\u1ed9ng d\u1ed3n.";
        i.a = new H[]{BrolyCollection397.option(10, 0, "N\u1ed9i t\u1ea1i m\u1edf kh\u00f3a:\nGi\u1ea3m #% h\u1ed3i chi\u00eau\nk\u1ef9 n\u0103ng c\u1eadn chi\u1ebfn."), BrolyCollection397.option(0, 1, "Lv.1: Cu\u1ed3ng N\u1ed9 +0,5% m\u1ed7i c\u1ed9ng d\u1ed3n"), BrolyCollection397.option(0, 2, "Lv.2: Cu\u1ed3ng N\u1ed9 +1% m\u1ed7i c\u1ed9ng d\u1ed3n"), BrolyCollection397.option(0, 3, "Lv.3: Cu\u1ed3ng N\u1ed9 +2% m\u1ed7i c\u1ed9ng d\u1ed3n")};
        i.I = (byte)(BrolyCollection397.equipped() && BrolyCollection397.level() > 0 ? 1 : 0);
    }

    public static int cooldown(aK aK2, c_0 c_02) {
        if (aK2 == null) {
            return BrolyZCard505.shieldCooldown(aK2, c_02, 0);
        }
        int n2 = aK2.oh;
        if (n2 <= 0 || !BrolyCollection397.unlocked() || !BrolyCollection397.melee(aK2)) {
            return BrolyZCard505.shieldCooldown(aK2, c_02, n2);
        }
        try {
            if (c_02 != DH23Access.player()) {
                return BrolyZCard505.shieldCooldown(aK2, c_02, n2);
            }
        }
        catch (Throwable throwable) {
            return BrolyZCard505.shieldCooldown(aK2, c_02, n2);
        }
        return BrolyZCard505.shieldCooldown(aK2, c_02, Math.max(1, (int)((long)n2 * 90L / 100L)));
    }

    public static int cooldownUi(aK aK2) {
        if (aK2 == null) {
            return BrolyZCard505.shieldCooldownUi(aK2, 0);
        }
        int n2 = aK2.oh;
        return BrolyZCard505.shieldCooldownUi(aK2, n2 > 0 && BrolyCollection397.unlocked() && BrolyCollection397.melee(aK2) ? Math.max(1, (int)((long)n2 * 90L / 100L)) : n2);
    }

    public static boolean melee(aK aK2) {
        if (aK2 == null) {
            return false;
        }
        W w = aK2.a;
        if (w == null) {
            return false;
        }
        int n2 = w.K & 0xFF;
        return n2 == 0 || n2 == 2 || n2 == 4 || n2 == 9 || n2 == 17;
    }

    public static int countForSlots(int n2) {
        return n2 + (BrolyCollection397.equipped() && BrolyCollection397.level() > 0 ? 1 : 0);
    }

    private static boolean isLocalPlayerStats(Object object) {
        try {
            Object object2;
            if (!sessionLookedUp) {
                sessionLookedUp = true;
                object2 = Class.forName("a.a.r");
                sessionGetter = ((Class)object2).getMethod("a", new Class[0]);
                sessionStats = ((Class)object2).getField("b");
            }
            if (sessionGetter == null || sessionStats == null) {
                return false;
            }
            object2 = sessionGetter.invoke(null, new Object[0]);
            return object2 != null && sessionStats.get(object2) == object;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized long rageDamage(long l2, Object object, aK aK2) {
        if (l2 <= 0L || object == null || aK2 == null) {
            return l2;
        }
        try {
            long l3;
            if (!BrolyCollection397.isLocalPlayerStats(object)) {
                return l2;
            }
            int n2 = BrolyCollection397.level();
            if (n2 <= 0 || !BrolyCollection397.equipped()) {
                rageStacks = 0;
                return l2;
            }
            String string = PlayerScope.key("broly_dbs_collection_rage_v1");
            if (!string.equals(rageAccount)) {
                rageAccount = string;
                rageStacks = 0;
                lastHitMillis = 0L;
                lastStackMillis = 0L;
            }
            if ((l3 = ServerGameClock.nowMillis()) <= 0L) {
                l3 = System.currentTimeMillis();
            }
            if (lastHitMillis == 0L || l3 < lastHitMillis || l3 - lastHitMillis >= 5000L) {
                rageStacks = 0;
                lastStackMillis = 0L;
            }
            if (lastStackMillis == 0L || l3 < lastStackMillis || l3 - lastStackMillis >= 500L) {
                if (rageStacks < 5) {
                    ++rageStacks;
                }
                lastStackMillis = l3;
            }
            lastHitMillis = l3;
            int n3 = n2 == 1 ? 5 : (n2 == 2 ? 10 : 20);
            int n4 = rageStacks * n3;
            long l4 = l2 / 1000L * (long)n4 + l2 % 1000L * (long)n4 / 1000L;
            return l4 >= Long.MAX_VALUE - l2 ? Long.MAX_VALUE : l2 + l4;
        }
        catch (Throwable throwable) {
            return l2;
        }
    }

    public static boolean draw(q_0 q_02, int n2, int n3) {
        if (q_02 == null || q_02.a == null) {
            return false;
        }
        try {
            long l2;
            try {
                l2 = ServerGameClock.nowMillis();
            }
            catch (Throwable throwable) {
                l2 = System.currentTimeMillis();
            }
            int n4 = (int)(l2 / 170L % 6L);
            if (n4 < 0) {
                n4 += 6;
            }
            if (!ATTEMPTED[n4]) {
                BrolyCollection397.ATTEMPTED[n4] = true;
                try {
                    BrolyCollection397.IDLE[n4] = Image.createImage((String)(BASE + n4 + ".png"));
                }
                catch (Throwable throwable) {
                    BrolyCollection397.IDLE[n4] = null;
                }
            }
            if (IDLE[n4] == null) {
                return false;
            }
            Graphics graphics = q_02.a;
            int n5 = WIDTHS[n4];
            int n6 = HEIGHTS[n4];
            graphics.drawRegion(IDLE[n4], 0, 0, n5, n6, 0, n2 - n5 / 2, n3 - 5 - n6, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}

