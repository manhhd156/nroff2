/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.O;
import a.af;
import a.am;
import a.ba;
import a.bv_0;
import a.q_0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import javax.microedition.lcdui.Image;
import patch.BrolyZPersistence215;
import patch.KKRBridge;

public final class NewPlanetVegeta215 {
    private static final int MAP_STATION = 26;
    private static final int MAP_VEGETA = 215;
    private static final int PARAGUS_ID = 1;
    private static final int PILOT_ID = 25;
    private static final String INVITATION = "Ho\u00e0ng t\u1eed Vegeta! Ta l\u00e0 Paragus, m\u1ed9t chi\u1ebfn binh Saiyan s\u1ed1ng s\u00f3t. Ta \u0111\u00e3 x\u00e2y d\u1ef1ng m\u1ed9t qu\u00ea h\u01b0\u01a1ng m\u1edbi cho d\u00e2n t\u1ed9c ch\u00fang ta. Xin h\u00e3y c\u00f9ng ta \u0111\u1ebfn T\u00e2n h\u00e0nh tinh Vegeta v\u00e0 tr\u1edf th\u00e0nh v\u1ecb vua c\u1ee7a n\u00f3!";
    private static bv_0 paragus;
    private static bv_0 pilot;
    private static Image background;
    private static boolean backgroundLoadAttempted;

    private NewPlanetVegeta215() {
    }

    public static synchronized void installMap(String[][] stringArray) {
        if (stringArray == null) {
            return;
        }
        String[] stringArray2 = null;
        int n2 = -1;
        for (int i = 0; i < stringArray.length; ++i) {
            String[] stringArray3 = stringArray[i];
            if (stringArray3 == null || stringArray3.length == 0) {
                if (i < 170 || n2 >= 0) continue;
                n2 = i;
                continue;
            }
            if ("215".equals(stringArray3[0])) {
                return;
            }
            if (!"212".equals(stringArray3[0]) || stringArray3.length < 14) continue;
            stringArray2 = stringArray3;
        }
        if (stringArray2 == null || n2 < 0) {
            return;
        }
        String[] stringArray4 = new String[stringArray2.length];
        System.arraycopy(stringArray2, 0, stringArray4, 0, stringArray2.length);
        stringArray4[0] = "215";
        stringArray4[1] = "T\u00e2n h\u00e0nh tinh Vegeta";
        stringArray4[2] = "1";
        stringArray4[10] = "[]";
        stringArray4[11] = "[]";
        stringArray4[12] = "[]";
        stringArray[n2] = stringArray4;
    }

    public static Object decorate(Object object, int n2, int n3) {
        if (n3 == 26 && n2 == 1) {
            Object object2 = NewPlanetVegeta215.menu(INVITATION, new String[]{"\u0110i", "T\u1eeb ch\u1ed1i"});
            return object2 != null ? object2 : object;
        }
        if (n3 == 215 && n2 == 25) {
            Object object3 = NewPlanetVegeta215.menu("T\u00e0u Capsule \u0111\u00e3 s\u1eb5n s\u00e0ng. B\u1ea1n mu\u1ed1n tr\u1edf v\u1ec1 Tr\u1ea1m t\u00e0u v\u0169 tr\u1ee5?", new String[]{"Tr\u1edf v\u1ec1", "\u0110\u00f3ng"});
            return object3 != null ? object3 : object;
        }
        return object;
    }

    private static Object menu(String string, String[] stringArray) {
        try {
            Class<?> clazz = Class.forName("a.a.a.C$a");
            Constructor<?> constructor = clazz.getConstructor(String.class, String[].class, int[].class, int[].class);
            int[] nArray = new int[stringArray.length];
            int[] nArray2 = new int[stringArray.length];
            for (int i = 0; i < stringArray.length; ++i) {
                nArray[i] = i;
            }
            return constructor.newInstance(string, stringArray, nArray, nArray2);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static boolean handle(byte[] byArray) {
        if (byArray == null || byArray.length < 3) {
            return false;
        }
        int n2 = (byArray[0] & 0xFF) << 8 | byArray[1] & 0xFF;
        int n3 = byArray[2] & 0xFF;
        if (ba.pU == 26 && n2 == 1) {
            if (n3 == 0) {
                BrolyZPersistence215.capsuleTravel(215, 960, 456);
            }
            return true;
        }
        if (ba.pU == 215 && n2 == 25) {
            if (n3 == 0) {
                BrolyZPersistence215.capsuleTravel(26, 620, 264);
            }
            return true;
        }
        return false;
    }

    public static synchronized void tick() {
        if (ba.pU == 26) {
            pilot = null;
            NewPlanetVegeta215.installParagus();
        } else if (ba.pU == 215) {
            paragus = null;
            NewPlanetVegeta215.installReturnPilot();
        } else {
            paragus = null;
            pilot = null;
        }
    }

    private static void installParagus() {
        try {
            O o = am.var_a_O_Y;
            if (o == null) {
                return;
            }
            bv_0 bv_02 = am.a((short)1);
            if (bv_02 == null || !o.contains(bv_02)) {
                bv_02 = new bv_0(1, 0, 690, 264, 1, 0);
                o.b(bv_02);
            }
            KKRBridge.setCharPos(bv_02, 690, 264);
            NewPlanetVegeta215.rename(bv_02, "Paragus");
            paragus = bv_02;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void installReturnPilot() {
        try {
            O o = am.var_a_O_Y;
            if (o == null) {
                return;
            }
            if (pilot != null && o.contains(pilot)) {
                return;
            }
            bv_0 bv_02 = am.a((short)25);
            if (bv_02 == null || !o.contains(bv_02)) {
                bv_02 = new bv_0(25, 0, 72, 552, 25, 0);
                o.b(bv_02);
            }
            KKRBridge.setCharPos(bv_02, 72, 552);
            NewPlanetVegeta215.rename(bv_02, "Phi c\u00f4ng Capsule");
            pilot = bv_02;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void rename(bv_0 bv_02, String string) {
        try {
            Field[] fieldArray = bv_0.class.getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Object object;
                Field field = fieldArray[i];
                if (!"a".equals(field.getName()) || Modifier.isStatic(field.getModifiers()) || (object = field.get(bv_02)) == null) continue;
                object.getClass().getField("r").set(object, string);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean allowCapsule(boolean bl2, int n2, int n3) {
        return bl2 || n2 == 215 || n3 == 215;
    }

    public static synchronized void draw(q_0 q_02) {
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        if (!backgroundLoadAttempted) {
            backgroundLoadAttempted = true;
            try {
                background = af.c("/mapBackGround/595.png");
                if (background == null) {
                    background = Image.createImage((String)"/x1/mapBackGround/595.png");
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (background != null) {
            q_02.a(background, 0, -72, 20);
        }
    }
}

