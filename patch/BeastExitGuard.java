/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.bv_0;
import a.c_0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import patch.BillCerealExitNpc;
import patch.BrolyMap214;
import patch.DH23Access;
import patch.KKRBridge;
import patch.PlayerScope;
import patch.Store;

public final class BeastExitGuard {
    private static final int BASE_MAP = 213;
    private static final int BAMBOO_MAP = 27;
    private static final int NPC_ID = 25;
    private static final int GUARD_X = 112;
    private static final int GUARD_Y = 504;
    private static bv_0 activeNpc;
    private static int entryX;
    private static int entryY;
    private static String entryOwner;
    private static volatile boolean pendingArrival;

    private BeastExitGuard() {
    }

    public static synchronized void tick() {
        BrolyMap214.tick();
        try {
            if (ba.pU != 213 || am.var_a_O_Y == null) {
                activeNpc = null;
                return;
            }
            if (activeNpc != null && am.var_a_O_Y.contains(activeNpc)) {
                return;
            }
            bv_0 bv_02 = new bv_0(25, 0, 112, 504, 25, 0);
            BeastExitGuard.rename(bv_02);
            activeNpc = bv_02;
            am.var_a_O_Y.b(bv_02);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void rename(bv_0 bv_02) {
        try {
            for (Field field : bv_0.class.getFields()) {
                if (Modifier.isStatic(field.getModifiers()) || !field.getName().equals("a") || !field.getType().getName().equals("a.o")) continue;
                Object object = field.get(bv_02);
                if (object != null) {
                    object.getClass().getField("r").set(object, "L\u00ednh canh");
                }
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static Object decorate(Object object, int n2, int n3) {
        if (n2 != 25 || n3 != 213) {
            return null;
        }
        try {
            Class<?> clazz = Class.forName("a.a.a.C$a");
            Constructor<?> constructor = clazz.getConstructor(String.class, String[].class, int[].class, int[].class);
            return constructor.newInstance("Tr\u1edf v\u1ec1 l\u1ed1i v\u00e0o", new String[]{"Tr\u1edf v\u1ec1", "\u0110\u00f3ng"}, new int[]{0, 1}, new int[]{0, 0});
        }
        catch (Throwable throwable) {
            return object;
        }
    }

    public static synchronized void captureEntry() {
        try {
            if (ba.pU != 27) {
                return;
            }
            c_0 c_02 = DH23Access.player();
            if (c_02 == null) {
                return;
            }
            int n2 = KKRBridge.charX(c_02);
            int n3 = KKRBridge.charY(c_02);
            if (n2 < 20 || n2 > 2400 || n3 < 0 || n3 > 900) {
                return;
            }
            entryX = n2;
            entryY = n3;
            entryOwner = PlayerScope.id();
            byte[] byArray = new byte[8];
            for (int i = 0; i < 4; ++i) {
                byArray[i] = (byte)(n2 >>> 24 - i * 8);
                byArray[i + 4] = (byte)(n3 >>> 24 - i * 8);
            }
            Store.write(PlayerScope.key("beast_base_entrance_return_v1"), byArray);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static synchronized int[] returnPosition() {
        try {
            String string = PlayerScope.id();
            if (entryX >= 20 && entryY >= 0 && string != null && string.equals(entryOwner)) {
                return new int[]{entryX, entryY};
            }
            byte[] byArray = Store.read(PlayerScope.key("beast_base_entrance_return_v1"));
            if (byArray != null && byArray.length == 8) {
                int n2 = 0;
                int n3 = 0;
                for (int i = 0; i < 4; ++i) {
                    n2 = n2 << 8 | byArray[i] & 0xFF;
                    n3 = n3 << 8 | byArray[i + 4] & 0xFF;
                }
                if (n2 >= 20 && n2 <= 2400 && n3 >= 0 && n3 <= 900) {
                    return new int[]{n2, n3};
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return new int[]{480, 306};
    }

    public static boolean handle(int n2, int n3, int n4) {
        if (n2 != 25 || n3 != 213) {
            return false;
        }
        if (n4 == 0) {
            int[] nArray = BeastExitGuard.returnPosition();
            try {
                pendingArrival = true;
                KKRBridge.capsuleTravel(27, nArray[0], nArray[1]);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return true;
    }

    public static boolean arrivalYOverride() {
        if (pendingArrival && ba.pU == 27) {
            pendingArrival = false;
            return true;
        }
        return false;
    }

    public static boolean allowCapsule(boolean bl2, int n2, int n3) {
        if (n2 == 27 && n3 == 213) {
            return BrolyMap214.allowCapsule(true, n2, n3);
        }
        return BrolyMap214.allowCapsule(BillCerealExitNpc.allowCapsule(bl2, n2, n3), n2, n3);
    }

    static {
        entryX = -1;
        entryY = -1;
    }
}

