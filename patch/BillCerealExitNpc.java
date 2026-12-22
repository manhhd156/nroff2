/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.am;
import a.ba;
import a.bv_0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import patch.KKRBridge;

public final class BillCerealExitNpc {
    private static final int EGO_MAP = 212;
    private static final int BILL_MAP = 154;
    private static final int BILL_NPC = 55;
    private static final int NPC_X = 112;
    private static final int NPC_Y = 504;
    private static bv_0 activeNpc;

    private BillCerealExitNpc() {
    }

    public static synchronized void tick() {
        try {
            if (ba.pU != 212 || am.var_a_O_Y == null) {
                activeNpc = null;
                return;
            }
            if (activeNpc != null && am.var_a_O_Y.contains(activeNpc)) {
                return;
            }
            bv_0 bv_02 = new bv_0(55, 0, 112, 504, 55, 0);
            BillCerealExitNpc.rename(bv_02);
            am.var_a_O_Y.b(bv_02);
            activeNpc = bv_02;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void rename(bv_0 bv_02) {
        try {
            Field field = bv_0.class.getField("a");
            Object object = field.get(bv_02);
            if (object != null) {
                object.getClass().getField("r").set(object, "Bill");
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static Object decorate(Object object, int n2, int n3) {
        if (n2 != 55 || n3 != 212) {
            return object;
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

    public static boolean handle(int n2, int n3, int n4) {
        if (n2 != 55 || n3 != 212) {
            return false;
        }
        if (n4 == 0) {
            KKRBridge.capsuleTravel(154, 480, 336);
        }
        return true;
    }

    public static boolean allowCapsule(boolean bl2, int n2, int n3) {
        return n2 == 154 && n3 == 212 || bl2;
    }
}

