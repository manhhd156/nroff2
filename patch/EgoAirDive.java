/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.EgoAirMedium;
import patch.EgoFlight;
import patch.EgoIntro;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;
import patch.EgoMediumCombat;

public final class EgoAirDive {
    private static final int N = 10;
    private static final int[] PX = new int[]{15, 12, 8, 19, 25, 25, 22, 19, 15, 15};
    private static final int[] PY = new int[]{51, 54, 58, 45, 117, 113, 117, 39, 47, 53};
    private static final int[] MS = new int[]{59, 59, 59, 59, 59, 59, 59, 59, 59, 59};
    private static final Image[] IMAGES = new Image[10];
    private static final int NONE = 0;
    private static final int ATTACK = 1;
    private static final int LANDING = 2;
    private static c_0 actor;
    private static c_0 victim;
    private static int state;
    private static int facing;
    private static int currentFrame;
    private static int lastCompleted;
    private static int diveX;
    private static int diveStartY;
    private static int diveEndY;
    private static int targetInitialY;
    private static long started;
    private static long lastStep;
    private static long nextDecision;
    private static long nextAllowed;
    private static boolean strikeDone;
    private static Field stunField;

    private EgoAirDive() {
    }

    public static synchronized void reset() {
        actor = null;
        victim = null;
        state = 0;
        currentFrame = 0;
        lastCompleted = -1;
        started = 0L;
        lastStep = 0L;
        nextDecision = 0L;
        nextAllowed = 0L;
        strikeDone = false;
    }

    public static synchronized boolean active(c_0 c_02) {
        return c_02 != null && actor == c_02 && state == 1;
    }

    public static synchronized int stateForTest() {
        return state;
    }

    public static synchronized int frameForTest() {
        return currentFrame;
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static int clamp(int n2, int n3, int n4) {
        return n2 < n3 ? n3 : (n2 > n4 ? n4 : n2);
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2) {
        int n2;
        int n3;
        int n4;
        if (c_02 == null || DH23Access.hp(c_02) <= 0L) {
            EgoAirDive.reset();
            return false;
        }
        if (state != 0 && actor != c_02) {
            EgoAirDive.reset();
            return false;
        }
        if (state == 0) {
            if (l2 < nextAllowed || l2 < nextDecision || EgoFlight.modeForTest() != 3 || EgoFlight.dashElapsed(c_02) < 180L || c_03 == null || DH23Access.hp(c_03) <= 0L || EgoIntro.playing() || EgoAirMedium.active(c_02) || EgoLightCombat.active(c_02) || EgoMediumCombat.active(c_02)) {
                return false;
            }
            n4 = DH23Access.x(c_03);
            n2 = EgoFlight.groundAt(n4, n3 = DH23Access.ypos(c_03));
            if (n2 < 0 || n2 - n3 < 48 || EgoAirDive.abs(n4 - DH23Access.x(c_02)) > 260) {
                return false;
            }
            nextDecision = l2 + 1100L;
            if (DH23Access.random(100) >= 25) {
                return false;
            }
            EgoAirDive.begin(c_02, c_03, l2);
        }
        if (state == 1) {
            int n5;
            long l3 = l2 - started;
            if (l3 < 0L) {
                l3 = 0L;
            }
            n2 = 0;
            int n6 = 9;
            for (n5 = 0; n5 < 10; ++n5) {
                if (l3 >= (long)(n2 += MS[n5]) && n5 > lastCompleted) {
                    if (!(n5 != 4 && n5 != 5 || strikeDone)) {
                        EgoAirDive.hitIfCrossing();
                    }
                    lastCompleted = n5;
                }
                if (l3 >= (long)n2) continue;
                n6 = n5;
                break;
            }
            currentFrame = n6;
            n5 = EgoAirDive.clamp((int)(l3 - 175L), 0, 295);
            int n7 = diveStartY + (diveEndY - diveStartY) * n5 / 295;
            EgoFlight.put(c_02, diveX, n7);
            if (l3 >= (long)n2 && n6 == 9) {
                EgoFlight.put(c_02, diveX, diveEndY);
                state = 2;
                lastStep = l2;
                nextAllowed = l2 + 5000L;
                EgoFlight.setDivePhase(5, l2);
            }
            return true;
        }
        if (state == 2) {
            n4 = DH23Access.x(c_02);
            n2 = EgoFlight.groundAt(n4, n3 = DH23Access.ypos(c_02));
            if (n2 >= n3) {
                int n8;
                int n9;
                long l4 = l2 - lastStep;
                if (l4 < 0L) {
                    l4 = 0L;
                }
                if (l4 > 100L) {
                    l4 = 100L;
                }
                if ((n9 = (int)(225L * l4 / 1000L)) < 1) {
                    n9 = 1;
                }
                if ((n8 = n3 + n9) >= n2 - 1) {
                    EgoFlight.put(c_02, n4, n2);
                    EgoFlight.setDivePhase(6, l2);
                    state = 0;
                    actor = null;
                    victim = null;
                } else {
                    EgoFlight.put(c_02, n4, n8);
                }
                lastStep = l2;
            } else {
                state = 0;
                actor = null;
                victim = null;
            }
            return true;
        }
        return false;
    }

    private static void begin(c_0 c_02, c_0 c_03, long l2) {
        actor = c_02;
        victim = c_03;
        state = 1;
        facing = EgoFlight.direction() < 0 ? -1 : 1;
        diveX = DH23Access.x(c_03);
        targetInitialY = DH23Access.ypos(c_03);
        diveStartY = targetInitialY - 30;
        int n2 = EgoFlight.groundAt(diveX, diveStartY);
        diveEndY = targetInitialY + 54;
        if (n2 >= 0) {
            diveEndY = Math.min(diveEndY, n2 - 5);
        }
        if (diveEndY < diveStartY + 8) {
            diveEndY = diveStartY + 8;
        }
        currentFrame = 0;
        lastCompleted = -1;
        strikeDone = false;
        started = l2;
        lastStep = l2;
        EgoFlight.put(actor, diveX, diveStartY);
    }

    private static void hitIfCrossing() {
        if (strikeDone || actor == null || victim == null || DH23Access.hp(victim) <= 0L) {
            return;
        }
        int n2 = DH23Access.x(victim);
        int n3 = DH23Access.ypos(victim);
        if (EgoAirDive.abs(n2 - diveX) > 38 || EgoAirDive.abs(n3 - targetInitialY) > 55) {
            return;
        }
        int n4 = EgoFlight.groundAt(n2, n3);
        int n5 = n2;
        if (n4 < 0) {
            int[] nArray = new int[]{-12, 12, -24, 24, -40, 40};
            for (int i = 0; i < nArray.length; ++i) {
                int n6 = n2 + nArray[i];
                int n7 = EgoFlight.groundAt(n6, n3);
                if (n7 < 0) continue;
                n4 = n7;
                n5 = n6;
                break;
            }
        }
        if (n4 < 0) {
            return;
        }
        strikeDone = true;
        DH23Access.damage(victim, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        if (DH23Access.hp(victim) > 0L) {
            EgoFlight.put(victim, n5, n4);
            try {
                if (stunField == null) {
                    stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
                    stunField.setAccessible(true);
                }
                stunField.setLong(victim, System.currentTimeMillis() + 2000L);
            }
            catch (Throwable throwable) {
                try {
                    victim.blackRoseSpecialStunPulse();
                }
                catch (Throwable throwable2) {
                    // empty catch block
                }
            }
        }
    }

    private static Image image(int n2) {
        if (IMAGES[n2] == null) {
            try {
                EgoAirDive.IMAGES[n2] = Image.createImage((String)("/x1/ego_medium_air_baixo/Attack_Medium_Aereo_Baixo_00" + n2 + ".png"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return IMAGES[n2];
    }

    public static synchronized boolean render(c_0 c_02, q_0 q_02) {
        if (state != 1 || actor != c_02 || q_02 == null) {
            return false;
        }
        Image image = EgoAirDive.image(currentFrame);
        if (image != null) {
            try {
                int n2 = image.getWidth();
                int n3 = image.getHeight();
                int n4 = facing < 0 ? n2 - PX[currentFrame] : PX[currentFrame];
                q_02.a(image, 0, 0, n2, n3, facing < 0 ? 2 : 0, DH23Access.x(c_02) - n4, DH23Access.ypos(c_02) - PY[currentFrame], 20);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return true;
    }

    static {
        facing = 1;
        lastCompleted = -1;
    }
}

