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
import patch.DH23Access;
import patch.EgoGroundReaction;
import patch.EgoIntro;
import patch.NativeControlDuration;
import patch.OfflineZone;

public final class EgoControlPause {
    private static final String[] OWNERS = new String[]{"patch.EgoChaseMotion", "patch.EgoFlight", "patch.EgoLightCombat", "patch.EgoMediumCombat", "patch.EgoHeavyCombat", "patch.EgoKiSelector", "patch.EgoSpecialCombat", "patch.EgoSparkingCombat", "patch.EgoAbsorbCombat", "patch.EgoAgachadoCombo", "patch.EgoBlindnessCombat", "patch.EgoBlindnessCinema", "patch.EgoEnergyFlashCombat", "patch.EgoGrabCombat", "patch.EgoHakaiBall", "patch.EgoHakaiFinish", "patch.EgoHeadImpact", "patch.EgoStoneCombat", "patch.EgoThirstLeve", "patch.EgoThirstMux", "patch.EgoThirstBaixoLeve", "patch.EgoThirstFrenteLeve", "patch.EgoThirstMedio", "patch.EgoThirstBaixoMedio", "patch.EgoThirstPesada", "patch.EgoThirstSpecial", "patch.EgoThirstFinisher", "patch.EgoHakaiUltimate", "patch.EgoUltimateFinishing", "patch.EgoAirMedium", "patch.EgoAirDive", "patch.EgoDragonLightHit", "patch.EgoAirHeavySelector", "patch.EgoCombatSelector"};
    private static final String[] HURT_PATHS = new String[]{"/x1/ego_reaction/Dano_Chao1.png", "/x1/ego_reaction/Dano_Chao2.png"};
    private static final int[] HURT_ANCHOR_X = new int[]{21, 12};
    private static final Image[] HURTS = new Image[2];
    private static c_0 actor;
    private static long beganAt;
    private static long expiresAt;
    private static int hurtIndex;
    private static int facing;

    private EgoControlPause() {
    }

    private static boolean inArena() {
        return ba.pU == 212 && OfflineZone.current() == 0;
    }

    private static int category(Object object) {
        String string;
        if (object == null) {
            return 0;
        }
        try {
            Class<?> clazz = object.getClass();
            string = String.valueOf(clazz.getField("H").get(object)).toLowerCase() + " " + String.valueOf(clazz.getField("I").get(object)).toLowerCase();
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
            for (Field field : c_02.getClass().getFields()) {
                if (!"a".equals(field.getName()) || !"a.aK".equals(field.getType().getName())) continue;
                Object object = field.get(c_02);
                return object == null ? null : object.getClass().getField("a").get(object);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static boolean selectedBoss(c_0 c_02, c_0 c_03) {
        try {
            for (Field field : c_02.getClass().getFields()) {
                if (!"a".equals(field.getName()) || !"a.c".equals(field.getType().getName())) continue;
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
        if (EgoControlPause.selectedBoss(c_02, c_03)) {
            return n3 <= 500 && n4 <= 240;
        }
        return n3 <= 150 && n4 <= 100;
    }

    public static synchronized void onNativeCast(c_0 c_02) {
        try {
            if (c_02 == null || c_02 != DH23Access.player() || !EgoControlPause.inArena()) {
                return;
            }
            int n2 = EgoControlPause.category(EgoControlPause.skillOf(c_02));
            if (n2 == 0 || EgoIntro.playing()) {
                return;
            }
            c_0 c_03 = actor;
            if (c_03 == null || DH23Access.z(c_03) != -30402 || DH23Access.hp(c_03) <= 0L) {
                return;
            }
            if (!EgoControlPause.inRange(c_02, c_03, n2)) {
                return;
            }
            long l2 = System.currentTimeMillis();
            long l3 = NativeControlDuration.millis(c_02, n2);
            EgoGroundReaction.finishForControl(l2);
            if (beganAt <= 0L || expiresAt <= l2) {
                beganAt = l2;
                hurtIndex = DH23Access.random(2) & 1;
                int n3 = facing = DH23Access.x(c_02) >= DH23Access.x(c_03) ? 1 : -1;
            }
            if (l2 + l3 > expiresAt) {
                expiresAt = l2 + l3;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void bind(c_0 c_02) {
        try {
            if (c_02 == null || !EgoControlPause.inArena() || DH23Access.z(c_02) != -30402 || DH23Access.hp(c_02) <= 0L) {
                return;
            }
            if (actor != c_02) {
                actor = c_02;
                beganAt = 0L;
                expiresAt = 0L;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean clock(String string) {
        String string2 = string.toLowerCase();
        if (string2.indexOf("carry") >= 0 || string2.indexOf("accum") >= 0 || string2.indexOf("duration") >= 0 || string2.indexOf("stun") >= 0 || string2.indexOf("ticks") >= 0 || string2.indexOf("health") >= 0 || string2.indexOf("hp") >= 0 || string2.indexOf("damagecount") >= 0) {
            return false;
        }
        return string2.indexOf("at") >= 0 || string2.indexOf("since") >= 0 || string2.indexOf("time") >= 0 || string2.indexOf("until") >= 0 || string2.indexOf("next") >= 0 || string2.indexOf("paused") >= 0 || string2.indexOf("last") >= 0 || string2.indexOf("start") >= 0 || string2.indexOf("began") >= 0 || string2.indexOf("launched") >= 0 || string2.indexOf("created") >= 0 || string2.indexOf("tick") >= 0 || string2.indexOf("step") >= 0 || string2.indexOf("allowed") >= 0;
    }

    private static void shiftTimers(long l2) {
        if (l2 <= 0L) {
            return;
        }
        for (int i = 0; i < OWNERS.length; ++i) {
            try {
                Field[] fieldArray = Class.forName(OWNERS[i]).getDeclaredFields();
                for (int j = 0; j < fieldArray.length; ++j) {
                    Field field = fieldArray[j];
                    int n2 = field.getModifiers();
                    if (!Modifier.isStatic(n2) || Modifier.isFinal(n2) || field.getType() != Long.TYPE || !EgoControlPause.clock(field.getName())) continue;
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

    public static synchronized boolean isPaused(c_0 c_02) {
        return c_02 != null && c_02 == actor && beganAt > 0L && System.currentTimeMillis() < expiresAt;
    }

    static synchronized void shiftReactionTimers(long l2) {
        EgoControlPause.shiftTimers(l2);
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
        EgoControlPause.shiftTimers(l3);
        return false;
    }

    public static boolean intercept(c_0 c_02) {
        try {
            if (EgoControlPause.blocked(c_02)) {
                EgoGroundReaction.syncHp(c_02);
                return true;
            }
            long l2 = System.currentTimeMillis();
            EgoGroundReaction.observeHp(c_02, l2);
            return EgoGroundReaction.interceptTick(c_02, DH23Access.player(), l2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean render(c_0 c_02, q_0 q_02) {
        if (q_02 == null) {
            return false;
        }
        if (!EgoControlPause.blocked(c_02)) {
            return EgoGroundReaction.render(c_02, q_02);
        }
        try {
            int n2 = hurtIndex;
            Image image = HURTS[n2];
            if (image == null) {
                EgoControlPause.HURTS[n2] = image = Image.createImage((String)HURT_PATHS[n2]);
            }
            int n3 = image.getWidth();
            int n4 = image.getHeight();
            int n5 = HURT_ANCHOR_X[n2];
            int n6 = DH23Access.x(c_02) - (facing < 0 ? n3 - n5 : n5);
            int n7 = DH23Access.ypos(c_02) - n4 + 1;
            q_02.a(image, 0, 0, n3, n4, facing < 0 ? 2 : 0, n6, n7, 20);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static synchronized void clear() {
        EgoGroundReaction.reset();
        actor = null;
        beganAt = 0L;
        expiresAt = 0L;
    }
}

