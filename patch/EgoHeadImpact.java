/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.EgoFlight;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;
import patch.EgoStoneCombat;

public final class EgoHeadImpact {
    public static final int SLOT = 18;
    private static final int PT1_START = 4;
    private static final int PT1_HIT = 6;
    private static final int PT2_START = 7;
    private static final int DAMAGE_FRAME = 12;
    private static final int THROW_FRAME = 18;
    private static final int FLIGHT_MS = 180;
    private static final int[] PIVOT_X = new int[]{13, 14, 16, 11, 13, 14, 18, 13, 11, 15, 16, 18, 13, 9, 9, 15, 17, 17, 14, 14, 14, 11};
    private static final int[] PIVOT_Y = new int[]{47, 51, 54, 62, 46, 39, 40, 43, 48, 50, 50, 48, 52, 50, 50, 45, 46, 43, 43, 43, 43, 44};
    private static final int[] DURATION = new int[]{56, 56, 56, 56, 59, 59, 59, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 59};
    private static final int[] FRAME_START = new int[DURATION.length + 1];
    private static c_0 ego;
    private static c_0 player;
    private static Field stunUntil;
    private static long priorStun;
    private static long writtenStun;
    private static int oldX;
    private static int oldY;
    private static int teleX;
    private static int teleY;
    private static int rushX;
    private static int throwX;
    private static int throwY;
    private static int targetThrowX;
    private static long throwStarted;
    private static boolean caught;
    private static boolean thrown;
    private static boolean aborted;

    private EgoHeadImpact() {
    }

    public static String[] expandNames(String[] stringArray) {
        String[] stringArray2 = new String[Math.max(stringArray.length, 19)];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return EgoStoneCombat.expandNames(stringArray2);
    }

    public static int[] expandCounts(int[] nArray) {
        int[] nArray2 = new int[Math.max(nArray.length, 19)];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return EgoStoneCombat.expandCounts(nArray2);
    }

    public static int[][] expandInts(int[][] nArray) {
        int[][] nArrayArray = new int[Math.max(nArray.length, 19)][];
        System.arraycopy(nArray, 0, nArrayArray, 0, nArray.length);
        return EgoStoneCombat.expandInts(nArrayArray);
    }

    public static Image[][] expandImages(Image[][] imageArray) {
        Image[][] imageArrayArray = new Image[Math.max(imageArray.length, 19)][];
        System.arraycopy(imageArray, 0, imageArrayArray, 0, imageArray.length);
        return EgoStoneCombat.expandImages(imageArrayArray);
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        stringArray[18] = "HeadImpact";
        nArray[18] = DURATION.length;
        nArray2[18] = PIVOT_X;
        nArray3[18] = PIVOT_Y;
        nArray4[18] = DURATION;
        EgoStoneCombat.addSlots(stringArray, nArray, nArray2, nArray3, nArray4);
    }

    public static boolean isTestLight(int n2) {
        return EgoStoneCombat.headImpactDue(n2);
    }

    private static int clamp(int n2, int n3, int n4) {
        return Math.max(n3, Math.min(n4, n2));
    }

    private static void put(c_0 c_02, int n2, int n3) {
        if (c_02 != null) {
            EgoFlight.put(c_02, n2, n3);
        }
    }

    private static Field stunField() throws Exception {
        if (stunUntil == null) {
            stunUntil = c_0.class.getDeclaredField("blackRoseStunUntil");
            stunUntil.setAccessible(true);
        }
        return stunUntil;
    }

    private static void lock(long l2) {
        if (!caught || player == null || DH23Access.hp(player) <= 0L) {
            return;
        }
        try {
            Field field = EgoHeadImpact.stunField();
            long l3 = Math.max(field.getLong(player), l2 + 650L);
            field.setLong(player, l3);
            writtenStun = l3;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void unlock(boolean bl2) {
        if (!caught || player == null) {
            return;
        }
        try {
            Field field = EgoHeadImpact.stunField();
            long l2 = field.getLong(player);
            if (bl2) {
                field.setLong(player, 0L);
            } else if (l2 <= writtenStun) {
                field.setLong(player, Math.max(System.currentTimeMillis(), priorStun));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        caught = false;
    }

    public static synchronized void beginIfSelected(c_0 c_02, c_0 c_03, long l2) {
        if (EgoLightCombat.currentMoveForTest() != 18) {
            return;
        }
        EgoHeadImpact.reset();
        if (c_02 == null || c_03 == null || DH23Access.hp(c_03) <= 0L) {
            return;
        }
        ego = c_02;
        player = c_03;
        oldX = DH23Access.x(c_02);
        oldY = DH23Access.ypos(c_02);
        teleX = Math.max(20, DH23Access.x(c_03) - 50);
        teleY = DH23Access.ypos(c_03);
        rushX = DH23Access.x(c_03) - 13;
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        int n3;
        int n4;
        int n5;
        if (n2 != 18 || c_02 != ego || c_03 != player || aborted) {
            return;
        }
        if (DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L) {
            EgoHeadImpact.unlock(true);
            aborted = true;
            return;
        }
        int n6 = EgoHeadImpact.clamp((int)Math.max(0L, l2 - l3), 0, FRAME_START[DURATION.length]);
        for (n5 = 0; n5 < DURATION.length - 1 && n6 >= FRAME_START[n5 + 1]; ++n5) {
        }
        if (n5 < 2) {
            EgoHeadImpact.put(c_02, oldX, oldY);
        } else if (n5 < 4) {
            EgoHeadImpact.put(c_02, teleX, teleY);
        } else if (!caught && n6 >= FRAME_START[4]) {
            n4 = EgoHeadImpact.clamp(n6 - FRAME_START[4], 0, FRAME_START[7] - FRAME_START[4]);
            n3 = FRAME_START[7] - FRAME_START[4];
            EgoHeadImpact.put(c_02, teleX + (rushX - teleX) * n4 / n3, teleY);
        }
        if (caught) {
            EgoHeadImpact.lock(l2);
            if (!thrown) {
                EgoHeadImpact.put(player, DH23Access.x(c_02) + 13, DH23Access.ypos(c_02));
            } else {
                n4 = EgoHeadImpact.clamp((int)Math.max(0L, l2 - throwStarted), 0, 180);
                n3 = throwX + (targetThrowX - throwX) * n4 / 180;
                int n7 = 48 * n4 * (180 - n4) / 32400;
                EgoHeadImpact.put(player, n3, throwY - n7);
            }
        }
    }

    public static synchronized void onFrameEnd(c_0 c_02, c_0 c_03, int n2, int n3, long l2) {
        if (EgoLightCombat.currentMoveForTest() != 18 || c_02 != ego || c_03 != player || aborted) {
            return;
        }
        if (n3 == 6 && !caught) {
            int n4 = Math.abs(DH23Access.x(c_03) - DH23Access.x(c_02));
            int n5 = Math.abs(DH23Access.ypos(c_03) - DH23Access.ypos(c_02));
            if (n4 > 27 || n5 > 48 || DH23Access.hp(c_03) <= 0L) {
                aborted = true;
                return;
            }
            caught = true;
            try {
                priorStun = EgoHeadImpact.stunField().getLong(c_03);
            }
            catch (Throwable throwable) {
                priorStun = 0L;
            }
            EgoHeadImpact.lock(l2);
            EgoHeadImpact.put(c_03, DH23Access.x(c_02) + 13, DH23Access.ypos(c_02));
        }
        if (!caught) {
            return;
        }
        if (n3 == 12) {
            DH23Access.damage(c_03, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        }
        if (n3 == 18 && !thrown) {
            thrown = true;
            throwX = DH23Access.x(c_03);
            throwY = DH23Access.ypos(c_03);
            targetThrowX = throwX + 100;
            throwStarted = l2;
        }
    }

    public static synchronized boolean shouldAbort() {
        return aborted;
    }

    public static synchronized int faceForMove(int n2, int n3, int n4) {
        return n3 == 18 ? 1 : n2;
    }

    public static synchronized void reset() {
        EgoHeadImpact.unlock(player != null && DH23Access.hp(player) <= 0L);
        ego = null;
        player = null;
        priorStun = 0L;
        writtenStun = 0L;
        caught = false;
        thrown = false;
        aborted = false;
    }

    static {
        for (int i = 0; i < DURATION.length; ++i) {
            EgoHeadImpact.FRAME_START[i + 1] = FRAME_START[i] + DURATION[i];
        }
    }
}

