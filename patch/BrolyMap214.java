/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.O;
import a.am;
import a.ba;
import a.bv_0;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import patch.BrolyReturn401;
import patch.BrolyWorldBoss214;
import patch.BrolyZWorldBoss215;
import patch.BulmaMissionPowerGate413;
import patch.KKRBridge;
import patch.NewPlanetVegeta215;
import patch.PlayerScope;

public final class BrolyMap214 {
    public static final int ICE_MAP = 214;
    private static final int ARU_MAP = 0;
    private static final int BULMA = 7;
    private static final int RETURN_PILOT = 25;
    private static final int ICE_GROUND_Y = 552;
    private static final int ICE_ARRIVAL_Y = 456;
    private static int missionOptionIndex = -1;
    private static int missionStage;
    private static String missionOwner;
    private static bv_0 returnPilot;

    private BrolyMap214() {
    }

    public static synchronized void installMap(String[][] stringArray) {
        if (stringArray == null || stringArray.length < 172) {
            NewPlanetVegeta215.installMap(stringArray);
            return;
        }
        String[] stringArray2 = null;
        int n2 = -1;
        for (int i = 0; i < stringArray.length; ++i) {
            String[] stringArray3 = stringArray[i];
            if (stringArray3 == null) {
                if (i < 170 || n2 >= 0) continue;
                n2 = i;
                continue;
            }
            if (stringArray3.length < 14) continue;
            if ("214".equals(stringArray3[0])) {
                NewPlanetVegeta215.installMap(stringArray);
                return;
            }
            if (!"212".equals(stringArray3[0])) continue;
            stringArray2 = stringArray3;
        }
        if (stringArray2 == null || n2 < 0) {
            NewPlanetVegeta215.installMap(stringArray);
            return;
        }
        String[] stringArray4 = new String[stringArray2.length];
        System.arraycopy(stringArray2, 0, stringArray4, 0, stringArray4.length);
        stringArray4[0] = "214";
        stringArray4[1] = "L\u1ee5c \u0110\u1ecba B\u0103ng Gi\u00e1";
        stringArray4[2] = "1";
        stringArray4[10] = "[]";
        stringArray4[11] = "[]";
        stringArray4[12] = "[]";
        stringArray[n2] = stringArray4;
        NewPlanetVegeta215.installMap(stringArray);
    }

    public static synchronized Object decorate(Object object, int n2, int n3) {
        if (n2 == 7 && n3 == 0) {
            missionStage = 0;
            missionOwner = null;
            try {
                int n4;
                String[] stringArray = object == null ? null : (String[])BrolyMap214.field(object, "aH");
                int[] nArray = object == null ? null : (int[])BrolyMap214.field(object, "df");
                int[] nArray2 = object == null ? null : (int[])BrolyMap214.field(object, "dg");
                missionOptionIndex = n4 = stringArray == null ? 0 : stringArray.length;
                String[] stringArray2 = new String[n4 + 1];
                int[] nArray3 = new int[n4 + 1];
                int[] nArray4 = new int[n4 + 1];
                if (n4 > 0) {
                    System.arraycopy(stringArray, 0, stringArray2, 0, n4);
                    if (nArray != null) {
                        System.arraycopy(nArray, 0, nArray3, 0, Math.min(nArray.length, n4));
                    }
                    if (nArray2 != null) {
                        System.arraycopy(nArray2, 0, nArray4, 0, Math.min(nArray2.length, n4));
                    }
                }
                stringArray2[n4] = "Nhi\u1ec7m v\u1ee5";
                nArray3[n4] = 5;
                nArray4[n4] = 0;
                return NewPlanetVegeta215.decorate(BrolyMap214.menu(object == null ? "Bulma \u0111ang ch\u1edd b\u1ea1n." : (String)BrolyMap214.field(object, "hY"), stringArray2, nArray3, nArray4), n2, n3);
            }
            catch (Throwable throwable) {
                return NewPlanetVegeta215.decorate(object, n2, n3);
            }
        }
        if (n2 == 25 && n3 == 214) {
            try {
                return NewPlanetVegeta215.decorate(BrolyMap214.menu("T\u00e0u Capsule \u0111\u00e3 s\u1eb5n s\u00e0ng. B\u1ea1n mu\u1ed1n tr\u1edf v\u1ec1 L\u00e0ng Aru?", new String[]{"Tr\u1edf v\u1ec1", "\u0110\u00f3ng"}, new int[]{0, 1}, new int[]{0, 0}), n2, n3);
            }
            catch (Throwable throwable) {
                return NewPlanetVegeta215.decorate(object, n2, n3);
            }
        }
        return NewPlanetVegeta215.decorate(object, n2, n3);
    }

    private static Object field(Object object, String string) throws Exception {
        return object.getClass().getField(string).get(object);
    }

    private static Object menu(String string, String[] stringArray, int[] nArray, int[] nArray2) throws Exception {
        Class<?> clazz = Class.forName("a.a.a.C$a");
        return clazz.getConstructor(String.class, String[].class, int[].class, int[].class).newInstance(string, stringArray, nArray, nArray2);
    }

    public static synchronized boolean onNpcSelectPacket$rawR412(byte[] byArray) {
        if (byArray == null || byArray.length < 3) {
            return false;
        }
        int n2 = (byArray[0] & 0xFF) << 8 | byArray[1] & 0xFF;
        int n3 = byArray[2] & 0xFF;
        int n4 = ba.pU;
        if (n4 == 0 && n2 == 7) {
            Object object;
            if (missionStage == 1) {
                object = PlayerScope.id();
                if (missionOwner != null && missionOwner.equals(object)) {
                    missionStage = 0;
                    missionOwner = null;
                    if (n3 == 0) {
                        KKRBridge.capsuleTravel(214, 1000, 456);
                    }
                    return true;
                }
                missionStage = 0;
            }
            if (n3 != missionOptionIndex || missionOptionIndex < 0) {
                return false;
            }
            object = am.a((short)7);
            if (object == null) {
                return true;
            }
            missionStage = 1;
            missionOwner = PlayerScope.id();
            am.a(new String[]{"\u0110i", "T\u1eeb ch\u1ed1i"}, (bv_0)object);
            KKRBridge.npcMenuText("Frieza \u0111\u00e3 b\u1ea5t ng\u1edd xu\u1ea5t hi\u1ec7n tr\u00ean Tr\u00e1i \u0110\u1ea5t, d\u1eabn theo hai ng\u01b0\u1eddi Saiyan l\u1ea1 m\u1eb7t. Goku v\u00e0 Vegeta \u0111ang \u0111\u1ed1i \u0111\u1ea7u v\u1edbi h\u1ecd t\u1ea1i v\u00f9ng b\u0103ng gi\u00e1, nh\u01b0ng m\u1ed9t ngu\u1ed3n s\u1ee9c m\u1ea1nh kh\u1ee7ng khi\u1ebfp v\u1eeba b\u00f9ng ph\u00e1t \u1edf \u0111\u00f3. T\u00f4i lo r\u1eb1ng m\u1ecdi chuy\u1ec7n \u0111ang v\u01b0\u1ee3t kh\u1ecfi t\u1ea7m ki\u1ec3m so\u00e1t. C\u1eadu c\u00f3 mu\u1ed1n \u0111\u1ebfn xem chuy\u1ec7n g\u00ec \u0111ang x\u1ea3y ra kh\u00f4ng?", (bv_0)object);
            return true;
        }
        if (n4 == 214 && n2 == 25) {
            if (n3 == 0) {
                BrolyReturn401.depart(0, 312, 432);
            }
            return true;
        }
        return false;
    }

    public static synchronized void tick() {
        BrolyZWorldBoss215.tick();
        NewPlanetVegeta215.tick();
        BrolyReturn401.tick();
        BrolyWorldBoss214.tick();
        if (ba.pU != 214 || am.var_a_O_Y == null) {
            returnPilot = null;
            return;
        }
        O o = am.var_a_O_Y;
        if (returnPilot != null && o.contains(returnPilot)) {
            return;
        }
        try {
            bv_0 bv_02 = new bv_0(25, 0, 200, 552, 25, 0);
            BrolyMap214.renamePilot(bv_02);
            o.b(bv_02);
            returnPilot = bv_02;
        }
        catch (Throwable throwable) {
            returnPilot = null;
        }
    }

    private static void renamePilot(bv_0 bv_02) {
        try {
            for (Field field : bv_0.class.getFields()) {
                Object object;
                if (!"a".equals(field.getName()) || Modifier.isStatic(field.getModifiers()) || (object = field.get(bv_02)) == null) continue;
                object.getClass().getField("r").set(object, "Phi c\u00f4ng Capsule");
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean allowCapsule(boolean bl2, int n2, int n3) {
        return NewPlanetVegeta215.allowCapsule(bl2 || n2 == 214 && n3 == 0 || n2 == 0 && n3 == 214, n2, n3);
    }

    public static synchronized boolean onNpcSelectPacket(byte[] byArray) {
        if (NewPlanetVegeta215.handle(byArray)) {
            return true;
        }
        return BulmaMissionPowerGate413.handle(byArray);
    }
}

