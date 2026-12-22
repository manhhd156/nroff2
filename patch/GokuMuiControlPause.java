/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ba;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import javax.microedition.lcdui.Image;
import patch.BeastControlPause;
import patch.DH23Access;
import patch.EgoControlPause;
import patch.GokuUiBossBridge;
import patch.NativeControlDuration;

public final class GokuMuiControlPause {
    private static final String[] OWNERS = new String[]{"patch.GokuUiBossBridge", "patch.GokuUiFlight", "patch.GokuUiLightCombat", "patch.GokuUiMediumCombat", "patch.GokuUiHeavyCombat", "patch.GokuUiSpecialCombat", "patch.GokuUiSparkingCombat", "patch.GokuUiAltSpecial", "patch.GokuUiThirdSpecial", "patch.GokuUiKameCombat", "patch.GokuUiSecretCombat", "patch.GokuUiGuidingCombat", "patch.GokuUiGodlyCombat", "patch.GokuUiUltimateCombat", "patch.GokuUiUltimateClock", "patch.GokuUiGroundReaction"};
    private static c_0 actor;
    private static long beganAt;
    private static long expiresAt;
    private static int hurtIndex;
    private static int facing;
    private static final Image[] HURTS;

    private GokuMuiControlPause() {
    }

    private static int category(Object object) {
        if (object == null) {
            return 0;
        }
        String string = "";
        try {
            Class<?> clazz = object.getClass();
            Object object2 = clazz.getField("H").get(object);
            Object object3 = clazz.getField("I").get(object);
            string = String.valueOf(object2).toLowerCase() + " " + String.valueOf(object3).toLowerCase();
        }
        catch (Throwable throwable) {
            return 0;
        }
        if (string.indexOf("th\u00e1i d\u01b0\u01a1ng") >= 0 || string.indexOf("thai duong") >= 0 || string.indexOf("solar flare") >= 0) {
            return 1;
        }
        if (string.indexOf("d\u1ecbch chuy\u1ec3n") >= 0 || string.indexOf("dich chuyen") >= 0 || string.indexOf("instant transmission") >= 0) {
            return 2;
        }
        if (string.indexOf("th\u00f4i mi\u00ean") >= 0 || string.indexOf("thoi mien") >= 0 || string.indexOf("hypnosis") >= 0) {
            return 3;
        }
        if (string.indexOf("tr\u00f3i") >= 0 || string.indexOf("troi") >= 0 || string.indexOf("binding") >= 0) {
            return 4;
        }
        return 0;
    }

    private static Object skillOf(c_0 c_02) {
        try {
            Field[] fieldArray = c_02.getClass().getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!field.getName().equals("a") || !field.getType().getName().equals("a.aK")) continue;
                Object object = field.get(c_02);
                if (object == null) {
                    return null;
                }
                return object.getClass().getField("a").get(object);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static boolean selectedBoss(c_0 c_02, c_0 c_03) {
        try {
            Field[] fieldArray = c_02.getClass().getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!field.getName().equals("a") || !field.getType().getName().equals("a.c")) continue;
                return field.get(c_02) == c_03;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static boolean inRange(c_0 c_02, c_0 c_03, int n2) {
        int n3 = DH23Access.x(c_02) - DH23Access.x(c_03);
        int n4 = DH23Access.ypos(c_02) - DH23Access.ypos(c_03);
        if (n3 < 0) {
            n3 = -n3;
        }
        if (n4 < 0) {
            n4 = -n4;
        }
        if (n2 == 1) {
            return n3 <= 280 && n4 <= 170;
        }
        if (GokuMuiControlPause.selectedBoss(c_02, c_03)) {
            return n3 <= 500 && n4 <= 240;
        }
        return n3 <= 150 && n4 <= 100;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void onNativeCast(c_0 c_02) {
        BeastControlPause.onNativeCast(c_02);
        EgoControlPause.onNativeCast(c_02);
        try {
            if (c_02 == null || c_02 != DH23Access.player() || ba.pU != 211) {
                return;
            }
            int n2 = GokuMuiControlPause.category(GokuMuiControlPause.skillOf(c_02));
            if (n2 == 0) {
                return;
            }
            if (!GokuUiBossBridge.ready()) {
                return;
            }
            c_0 c_03 = actor;
            if (c_03 == null || !GokuUiBossBridge.isBossActor(c_03)) {
                return;
            }
            if (DH23Access.hp(c_03) <= 0L || !GokuMuiControlPause.inRange(c_02, c_03, n2)) {
                return;
            }
            long l2 = System.currentTimeMillis();
            long l3 = n2 == 1 ? 2800L : (n2 == 2 ? 1800L : (n2 == 3 ? 3500L : 4000L));
            long l4 = NativeControlDuration.millis(c_02, n2);
            Class<GokuMuiControlPause> clazz = GokuMuiControlPause.class;
            synchronized (GokuMuiControlPause.class) {
                if (beganAt <= 0L || expiresAt <= l2) {
                    beganAt = l2;
                    hurtIndex = DH23Access.random(2) & 1;
                    int n3 = facing = DH23Access.x(c_02) >= DH23Access.x(c_03) ? 1 : -1;
                }
                if (l2 + l4 > expiresAt) {
                    expiresAt = l2 + l4;
                }
                // ** MonitorExit[var7_6] (shouldn't be in output)
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        {
            return;
        }
    }

    public static synchronized void bind(c_0 c_02) {
        if (c_02 == null || !GokuUiBossBridge.isBossActor(c_02)) {
            return;
        }
        if (actor != c_02) {
            actor = c_02;
            beganAt = 0L;
            expiresAt = 0L;
        }
    }

    private static boolean clock(String string) {
        String string2 = string.toLowerCase();
        if (string2.indexOf("carry") >= 0 || string2.indexOf("accum") >= 0 || string2.indexOf("ticks") >= 0 || string2.indexOf("duration") >= 0) {
            return false;
        }
        return string2.indexOf("at") >= 0 || string2.indexOf("since") >= 0 || string2.indexOf("time") >= 0 || string2.indexOf("until") >= 0 || string2.indexOf("next") >= 0 || string2.indexOf("paused") >= 0 || string2.indexOf("last") >= 0 || string2.indexOf("firstwave") >= 0;
    }

    private static void shiftTimers(long l2) {
        if (l2 <= 0L) {
            return;
        }
        for (int i = 0; i < OWNERS.length; ++i) {
            try {
                Class<?> clazz = Class.forName(OWNERS[i]);
                Field[] fieldArray = clazz.getDeclaredFields();
                for (int j = 0; j < fieldArray.length; ++j) {
                    Field field = fieldArray[j];
                    if (!Modifier.isStatic(field.getModifiers()) || field.getType() != Long.TYPE || !GokuMuiControlPause.clock(field.getName())) continue;
                    field.setAccessible(true);
                    long l3 = field.getLong(null);
                    if (l3 <= 0L || l3 >= Long.MAX_VALUE - l2) continue;
                    field.setLong(null, l3 + l2);
                }
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public static synchronized boolean blocked(c_0 c_02) {
        if (c_02 == null || c_02 != actor || beganAt <= 0L) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        if (DH23Access.hp(c_02) <= 0L) {
            beganAt = 0L;
            expiresAt = 0L;
            return false;
        }
        if (l2 < expiresAt) {
            return true;
        }
        long l3 = l2 - beganAt;
        beganAt = 0L;
        expiresAt = 0L;
        GokuMuiControlPause.shiftTimers(l3);
        return false;
    }

    public static boolean intercept(c_0 c_02) {
        try {
            return GokuMuiControlPause.blocked(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (q_02 == null || !GokuMuiControlPause.blocked(c_02)) {
            return false;
        }
        try {
            int n2 = hurtIndex;
            Image image = HURTS[n2];
            if (image == null) {
                GokuMuiControlPause.HURTS[n2] = image = Image.createImage((String)(n2 == 0 ? "/x1/gokuui_z/reaction/Dano_Chao1.png" : "/x1/gokuui_z/reaction/Dano_Chao2.png"));
            }
            int n3 = n2 == 0 ? 39 : 34;
            int n4 = n2 == 0 ? 52 : 50;
            int n5 = n2 == 0 ? 23 : 12;
            int n6 = DH23Access.x(c_02) - (facing < 0 ? n3 - n5 : n5);
            int n7 = DH23Access.ypos(c_02) - n4;
            q_02.a(image, 0, 0, n3, n4, facing < 0 ? 2 : 0, n6, n7, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized void clear() {
        actor = null;
        beganAt = 0L;
        expiresAt = 0L;
    }

    static {
        HURTS = new Image[2];
    }
}

