/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import patch.DH23Access;
import patch.EgoFlight;
import patch.EgoIntroDamageMux;
import patch.EgoLightCombat;

public final class EgoGrabCombat {
    public static final int SLOT = 15;
    private static final int TELE_END = 4;
    private static final int RUSH_END = 9;
    private static final int PT1_END = 14;
    private static final int PT2_END = 17;
    private static final int FINAL_END = 24;
    private static final int THROW_FRAME = 24;
    private static final int KICK_START = 25;
    private static final int KICK_END = 36;
    private static final int THROW_FLIGHT_MS = 180;
    private static final int[] PX = new int[]{13, 14, 16, 11, 15, 12, 12, 9, 11, 9, 14, 30, 27, 21, 19, 19, 19, 21, 57, 67, 48, 61, 14, 13, 13, 19, 12, 13, 24, 22, 99, 107, 108, 25, 16, 12};
    private static final int[] PY = new int[]{47, 51, 54, 62, 46, 45, 48, 50, 47, 50, 51, 38, 35, 39, 40, 40, 40, 41, 197, 34, 42, 48, 49, 46, 46, 53, 49, 51, 50, 47, 47, 50, 48, 43, 49, 51};
    private static final int[] DUR = new int[]{56, 56, 56, 56, 50, 50, 50, 50, 50, 67, 133, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 67, 180, 67, 67, 67, 67, 133, 67, 67, 67, 67, 67, 67};
    private static c_0 ego;
    private static c_0 player;
    private static int direction;
    private static int oldX;
    private static int oldY;
    private static int teleX;
    private static int rushTargetX;
    private static int airborneX;
    private static int landedX;
    private static int landedY;
    private static int throwStartX;
    private static int thrownX;
    private static int thrownY;
    private static boolean caught;
    private static boolean thrown;
    private static boolean throwLanded;
    private static boolean aborted;
    private static boolean released;
    private static Field stunField;
    private static long priorStun;

    private EgoGrabCombat() {
    }

    public static void addSlot(String[] stringArray, int[] nArray, int[][] nArray2, int[][] nArray3, int[][] nArray4) {
        if (stringArray.length <= 15 || nArray.length <= 15 || nArray2.length <= 15 || nArray3.length <= 15 || nArray4.length <= 15) {
            throw new IllegalStateException("Ego Grab requires slot 15");
        }
        stringArray[15] = "Grab";
        nArray[15] = PX.length;
        nArray2[15] = PX;
        nArray3[15] = PY;
        nArray4[15] = DUR;
    }

    public static synchronized void beginIfSelected(c_0 c_02, c_0 c_03, long l2) {
        EgoGrabCombat.reset();
        if (c_02 == null || c_03 == null || EgoLightCombat.currentMoveForTest() != 15) {
            return;
        }
        ego = c_02;
        player = c_03;
        oldX = DH23Access.x(c_02);
        oldY = DH23Access.ypos(c_02);
        int n2 = DH23Access.x(c_03);
        direction = n2 < oldX ? -1 : 1;
        teleX = n2 - direction * 70;
        rushTargetX = n2;
        airborneX = n2 + direction * 9;
        landedX = airborneX + 50;
        landedY = oldY;
        priorStun = 0L;
    }

    private static int frameAt(long l2) {
        long l3 = 0L;
        for (int i = 0; i < DUR.length; ++i) {
            if (l2 >= (l3 += (long)DUR[i])) continue;
            return i;
        }
        return DUR.length - 1;
    }

    private static int between(int n2, int n3, int n4) {
        return Math.min(n4, Math.max(n3, n2));
    }

    private static int startTimeOf(int n2) {
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            n3 += DUR[i];
        }
        return n3;
    }

    private static void reposition(c_0 c_02, int n2, int n3) {
        if (c_02 != null) {
            EgoFlight.put(c_02, n2, n3);
        }
    }

    private static Field getStunField() throws Exception {
        if (stunField == null) {
            stunField = c_0.class.getDeclaredField("blackRoseStunUntil");
            stunField.setAccessible(true);
        }
        return stunField;
    }

    private static void holdStun(long l2) {
        if (player == null) {
            return;
        }
        try {
            Field field = EgoGrabCombat.getStunField();
            long l3 = field.getLong(player);
            if (l3 < l2 + 750L) {
                field.setLong(player, l2 + 750L);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void releaseStun(long l2) {
        if (released || player == null || !caught) {
            return;
        }
        released = true;
        try {
            Field field = EgoGrabCombat.getStunField();
            field.setLong(player, Math.max(l2, priorStun));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void carryByHand(int n2, int n3, int n4, boolean bl2) {
        int n5 = 13;
        int n6 = -20;
        if (n2 == 9) {
            n5 = 14;
            n6 = -29;
        } else if (n2 == 10) {
            n5 = 13;
            n6 = -27;
        } else if (n2 == 11) {
            n5 = -8;
            n6 = -19;
        } else if (n2 == 17) {
            n5 = -14;
            n6 = -41;
        } else if (n2 == 18) {
            n5 = -17;
            n6 = 15;
        }
        if (bl2) {
            EgoGrabCombat.reposition(player, n3 + direction * 13, n4);
        } else {
            EgoGrabCombat.reposition(player, n3 + direction * n5, n4 + n6 + 23);
        }
    }

    private static int validFloor(int n2, int n3) {
        int n4 = EgoFlight.groundAt(n2, n3);
        if (n4 >= 0) {
            return n4;
        }
        for (int i = 10; i <= 60; i += 10) {
            n4 = EgoFlight.groundAt(n2 - i, n3);
            if (n4 >= 0) {
                landedX = n2 - i;
                return n4;
            }
            n4 = EgoFlight.groundAt(n2 + i, n3);
            if (n4 < 0) continue;
            landedX = n2 + i;
            return n4;
        }
        landedX = oldX;
        return oldY;
    }

    public static synchronized void tick(c_0 c_02, c_0 c_03, long l2, int n2, long l3) {
        int n3;
        int n4;
        if (n2 != 15 || c_02 != ego || c_03 != player || aborted) {
            return;
        }
        if (DH23Access.hp(ego) <= 0L || DH23Access.hp(player) <= 0L) {
            aborted = true;
            EgoGrabCombat.releaseStun(l2);
            return;
        }
        int n5 = (int)Math.max(0L, Math.min(5000L, l2 - l3));
        int n6 = EgoGrabCombat.frameAt(n5);
        if (n6 < 2) {
            EgoGrabCombat.reposition(ego, oldX, oldY);
        } else if (n6 < 4) {
            EgoGrabCombat.reposition(ego, teleX, oldY);
        } else if (n6 < 9 && !caught) {
            n4 = EgoGrabCombat.between(n5 - 224, 0, 200);
            n3 = teleX + (rushTargetX - teleX) * n4 / 200;
            EgoGrabCombat.reposition(ego, n3, oldY);
        }
        if (!caught) {
            return;
        }
        EgoGrabCombat.holdStun(l2);
        if (n6 < 9) {
            EgoGrabCombat.carryByHand(n6, DH23Access.x(ego), oldY, true);
            return;
        }
        if (n6 < 14) {
            n4 = EgoGrabCombat.between(n5 - 474, 0, 400);
            n3 = airborneX + direction * (n4 / 65 % 3) * 3;
            int n7 = oldY - n4 * 85 / 400;
            EgoGrabCombat.reposition(ego, n3, n7);
            EgoGrabCombat.carryByHand(n6, n3, n7, false);
            return;
        }
        if (n6 < 17) {
            n4 = airborneX + direction * 6;
            EgoGrabCombat.reposition(ego, n4, oldY - 85);
            EgoGrabCombat.carryByHand(n6, n4, oldY - 85, false);
            return;
        }
        if (n6 < 20) {
            n4 = airborneX;
            n3 = oldY - 85;
            if (n6 == 18) {
                n4 -= 20;
                n3 += 20;
            } else if (n6 == 19) {
                n4 += 50;
                n3 += 20;
            }
            EgoGrabCombat.reposition(ego, n4, n3);
            EgoGrabCombat.carryByHand(n6, n4, n3, false);
            return;
        }
        if (n6 < 23) {
            if (n6 == 20) {
                landedX = airborneX + 50;
                landedY = EgoGrabCombat.validFloor(landedX, oldY - 85);
            }
            EgoGrabCombat.reposition(ego, landedX, landedY);
            EgoGrabCombat.carryByHand(n6, landedX, landedY, true);
            return;
        }
        if (n6 == 23) {
            EgoGrabCombat.reposition(ego, landedX, landedY);
            if (!thrown) {
                EgoGrabCombat.carryByHand(n6, landedX, landedY, true);
            }
            return;
        }
        if (n6 == 24) {
            EgoGrabCombat.reposition(ego, landedX, landedY);
            if (thrown) {
                n4 = EgoGrabCombat.between(n5 - EgoGrabCombat.startTimeOf(24), 0, 180);
                n3 = throwStartX + (thrownX - throwStartX) * n4 / 180;
                int n8 = 48 * n4 * (180 - n4) / 32400;
                EgoGrabCombat.reposition(player, n3, thrownY - n8);
            }
            return;
        }
        if (n6 >= 25 && n6 < 36 && thrown) {
            if (!throwLanded) {
                EgoGrabCombat.reposition(player, thrownX, thrownY);
                throwLanded = true;
            }
            n4 = n6 >= 30 && n6 <= 32 ? 20 : 50;
            direction = 1;
            EgoGrabCombat.reposition(ego, DH23Access.x(player) - n4, thrownY);
            if (n6 >= 30 && n6 <= 32) {
                EgoGrabCombat.reposition(player, DH23Access.x(ego) + n4, thrownY);
            }
        }
    }

    public static synchronized void onFrameEnd(c_0 c_02, c_0 c_03, int n2, int n3, long l2) {
        int n4;
        if (ego != c_02 || player != c_03 || aborted) {
            return;
        }
        if (n3 == 7 && !caught) {
            n4 = Math.abs(DH23Access.x(player) - DH23Access.x(ego));
            int n5 = Math.abs(DH23Access.ypos(player) - DH23Access.ypos(ego));
            if (n4 > 27 || n5 > 48 || DH23Access.hp(player) <= 0L) {
                aborted = true;
                return;
            }
            try {
                priorStun = EgoGrabCombat.getStunField().getLong(player);
            }
            catch (Throwable throwable) {
                priorStun = 0L;
            }
            caught = true;
            EgoGrabCombat.holdStun(l2);
            EgoGrabCombat.carryByHand(n3, DH23Access.x(ego), DH23Access.ypos(ego), true);
            DH23Access.damage(player, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        }
        if (!caught) {
            return;
        }
        if (n3 == 23 && !thrown) {
            thrown = true;
            throwLanded = false;
            throwStartX = DH23Access.x(player);
            thrownX = throwStartX + direction * 100;
            thrownY = landedY;
        }
        if (n3 == 30 || n3 == 31 || n3 == 32) {
            DH23Access.damage(player, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
            n4 = DH23Access.x(player) + 50;
            EgoGrabCombat.reposition(player, n4, thrownY);
            EgoGrabCombat.reposition(ego, n4 - 20, thrownY);
        }
        if (n3 == 35) {
            EgoGrabCombat.releaseStun(l2);
        }
    }

    public static synchronized boolean shouldAbort() {
        return aborted;
    }

    public static synchronized int faceForMove(int n2, int n3, int n4) {
        if (n3 != 15 || ego == null) {
            return n2;
        }
        if (n4 >= 25) {
            return 1;
        }
        return direction;
    }

    public static synchronized void reset() {
        EgoGrabCombat.releaseStun(System.currentTimeMillis());
        ego = null;
        player = null;
        caught = false;
        thrown = false;
        throwLanded = false;
        aborted = false;
        released = false;
        priorStun = 0L;
    }
}

