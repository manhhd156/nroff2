/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.c_0;
import a.q_0;
import javax.microedition.lcdui.Image;
import patch.DH23Access;
import patch.EgoChaseMotion;
import patch.EgoIntroDamageMux;

public final class EgoHeavyCombat {
    private static final String[] NAMES = new String[]{"Attack_Heavy", "Attack_Heavy_Agachado", "Teletransporte_Chao", "Attack_Heavy_Frente", "Teletransporte_Chao"};
    private static final int[] COUNT = new int[]{9, 9, 4, 15, 4};
    private static final int[][] FRAME_MS = new int[][]{{59, 59, 118, 176, 118, 59, 59, 59, 59}, {59, 118, 59, 59, 118, 118, 118, 59, 59}, {56, 56, 56, 56}, {59, 59, 176, 59, 59, 59, 59, 59, 59, 59, 59, 59, 118, 59, 118}, {56, 56, 56, 56}};
    private static final int[][] PX = new int[][]{{10, 14, 22, 34, 34, 19, 11, 10, 11}, {10, 16, 27, 19, 24, 28, 23, 14, 13}, {13, 14, 16, 11}, {10, 9, 12, 12, 10, 19, 16, 17, 20, 40, 40, 40, 38, 34, 15}, {13, 14, 16, 11}};
    private static final int[][] PY = new int[][]{{46, 48, 47, 43, 43, 41, 48, 50, 47}, {39, 39, 36, 45, 42, 40, 40, 43, 49}, {47, 51, 54, 62}, {46, 40, 35, 35, 39, 38, 34, 47, 39, 42, 44, 42, 40, 51, 42}, {47, 51, 54, 62}};
    private static final Image[][] CACHE = new Image[5][];
    private static final int HEAVY = 0;
    private static final int AGACHADO = 1;
    private static final int TELE = 2;
    private static final int FRENTE = 3;
    private static final int TELE_RETURN = 4;
    private static c_0 owner;
    private static c_0 victim;
    private static int move;
    private static int frame;
    private static int finished;
    private static int face;
    private static long started;
    private static int teleOldX;
    private static int teleOldY;
    private static int teleNewX;
    private static int sweepEndX;
    private static int sweepCenterX;
    private static boolean teleMoved;
    private static int returnOldX;
    private static int returnOldY;
    private static int returnNewX;
    private static int returnFace;
    private static boolean returnMoved;

    private EgoHeavyCombat() {
    }

    public static synchronized boolean active(c_0 c_02) {
        return c_02 != null && c_02 == owner && move >= 0;
    }

    public static synchronized int moveForTest() {
        return move;
    }

    public static synchronized int frameForTest() {
        return frame;
    }

    public static synchronized void reset() {
        owner = null;
        victim = null;
        move = -1;
        frame = 0;
        finished = -1;
        started = 0L;
        teleMoved = false;
        returnMoved = false;
    }

    public static synchronized boolean begin(c_0 c_02, c_0 c_03, long l2) {
        if (c_02 == null || c_03 == null || move >= 0 || DH23Access.hp(c_02) <= 0L || DH23Access.hp(c_03) <= 0L) {
            return false;
        }
        owner = c_02;
        victim = c_03;
        int n2 = DH23Access.x(c_03) - DH23Access.x(c_02);
        face = n2 == 0 ? EgoChaseMotion.direction(c_02) : (n2 < 0 ? -1 : 1);
        EgoHeavyCombat.start(0, l2);
        return true;
    }

    private static int abs(int n2) {
        return n2 < 0 ? -n2 : n2;
    }

    private static int clamp(int n2, int n3, int n4) {
        return n2 < n3 ? n3 : (n2 > n4 ? n4 : n2);
    }

    private static void configureTele() {
        int n2;
        if (owner == null) {
            return;
        }
        teleOldX = DH23Access.x(owner);
        teleOldY = DH23Access.ypos(owner);
        sweepCenterX = victim != null ? DH23Access.x(victim) : teleOldX;
        int n3 = n2 = teleOldX <= sweepCenterX ? -1 : 1;
        if (sweepCenterX < 132) {
            n2 = 1;
        } else if (sweepCenterX > 1788) {
            n2 = -1;
        }
        teleNewX = EgoHeavyCombat.clamp(sweepCenterX + n2 * 100, 16, 1904);
        sweepEndX = EgoHeavyCombat.clamp(sweepCenterX - n2 * 100, 16, 1904);
        face = n2 < 0 ? 1 : -1;
        teleMoved = false;
    }

    private static void configureReturnTele() {
        int n2;
        if (owner == null) {
            return;
        }
        returnOldX = DH23Access.x(owner);
        returnOldY = DH23Access.ypos(owner);
        int n3 = victim != null && DH23Access.hp(victim) > 0L ? DH23Access.x(victim) : sweepCenterX;
        int n4 = n2 = returnOldX >= n3 ? 1 : -1;
        if (n3 < 42) {
            n2 = 1;
        } else if (n3 > 1878) {
            n2 = -1;
        }
        returnNewX = EgoHeavyCombat.clamp(n3 + n2 * 18, 16, 1904);
        returnFace = returnNewX > n3 ? -1 : 1;
        returnMoved = false;
    }

    private static void start(int n2, long l2) {
        move = n2;
        frame = 0;
        finished = -1;
        started = l2;
        if (n2 == 2) {
            EgoHeavyCombat.configureTele();
        }
        if (n2 == 4) {
            EgoHeavyCombat.configureReturnTele();
        }
        if (n2 == 3 && owner != null) {
            DH23Access.setX(owner, teleNewX);
            DH23Access.setY(owner, teleOldY);
        }
    }

    private static int durationBefore(int n2, int n3) {
        int n4 = 0;
        for (int i = 0; i < n3; ++i) {
            n4 += FRAME_MS[n2][i];
        }
        return n4;
    }

    private static void setBossX(int n2) {
        if (owner == null) {
            return;
        }
        DH23Access.setX(owner, n2);
        DH23Access.setY(owner, teleOldY);
    }

    private static int interpolate(int n2, int n3, long l2, int n4) {
        if (n4 <= 0) {
            return n3;
        }
        return n2 + (int)((long)(n3 - n2) * (long)EgoHeavyCombat.clamp((int)l2, 0, n4) / (long)n4);
    }

    private static void updatePosePosition(long l2) {
        if (owner == null) {
            return;
        }
        if (move == 2) {
            if (l2 >= (long)(FRAME_MS[2][0] + FRAME_MS[2][1])) {
                EgoHeavyCombat.setBossX(teleNewX);
                teleMoved = true;
            } else {
                EgoHeavyCombat.setBossX(teleOldX);
            }
        } else if (move == 4) {
            if (l2 >= (long)(FRAME_MS[4][0] + FRAME_MS[4][1])) {
                if (!returnMoved) {
                    if (victim != null && DH23Access.hp(victim) > 0L) {
                        int n2;
                        int n3 = DH23Access.x(victim);
                        int n4 = n2 = returnOldX >= n3 ? 1 : -1;
                        if (n3 < 42) {
                            n2 = 1;
                        } else if (n3 > 1878) {
                            n2 = -1;
                        }
                        returnNewX = EgoHeavyCombat.clamp(n3 + n2 * 18, 16, 1904);
                        returnFace = returnNewX > n3 ? -1 : 1;
                    }
                    returnMoved = true;
                }
                DH23Access.setX(owner, returnNewX);
                DH23Access.setY(owner, returnOldY);
                face = returnFace;
            } else {
                DH23Access.setX(owner, returnOldX);
                DH23Access.setY(owner, returnOldY);
            }
        } else if (move == 3) {
            int n5 = EgoHeavyCombat.durationBefore(3, 9);
            int n6 = EgoHeavyCombat.durationBefore(3, 10);
            int n7 = EgoHeavyCombat.durationBefore(3, 11);
            int n8 = EgoHeavyCombat.durationBefore(3, 12);
            int n9 = EgoHeavyCombat.durationBefore(3, 13);
            int n10 = sweepCenterX - face * 50;
            int n11 = sweepCenterX + face * 50;
            if (l2 <= (long)n5) {
                EgoHeavyCombat.setBossX(teleNewX);
            } else if (l2 <= (long)n6) {
                EgoHeavyCombat.setBossX(EgoHeavyCombat.interpolate(teleNewX, n10, l2 - (long)n5, n6 - n5));
            } else if (l2 <= (long)n7) {
                EgoHeavyCombat.setBossX(EgoHeavyCombat.interpolate(n10, sweepCenterX, l2 - (long)n6, n7 - n6));
            } else if (l2 <= (long)n8) {
                EgoHeavyCombat.setBossX(EgoHeavyCombat.interpolate(sweepCenterX, n11, l2 - (long)n7, n8 - n7));
            } else if (l2 <= (long)n9) {
                EgoHeavyCombat.setBossX(EgoHeavyCombat.interpolate(n11, sweepEndX, l2 - (long)n8, n9 - n8));
            } else {
                EgoHeavyCombat.setBossX(sweepEndX);
            }
        }
    }

    private static void hit(c_0 c_02, int n2, int n3) {
        int n4;
        if (c_02 == null || DH23Access.hp(c_02) <= 0L || owner == null) {
            return;
        }
        if (!(n2 == 0 && n3 == 3 || n2 == 1 && n3 == 3 || n2 == 3 && n3 >= 9 && n3 <= 11)) {
            return;
        }
        int n5 = DH23Access.x(c_02) - DH23Access.x(owner);
        int n6 = DH23Access.ypos(c_02) - DH23Access.ypos(owner);
        int n7 = n4 = n2 == 3 ? 78 : 70;
        if (EgoHeavyCombat.abs(n5) > n4 || EgoHeavyCombat.abs(n6) > 48) {
            return;
        }
        if (n2 != 3 && n5 * face < -8) {
            return;
        }
        try {
            DH23Access.damage(c_02, EgoIntroDamageMux.adjustOutgoingDamage(1L, -30402));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean tick(c_0 c_02, c_0 c_03, long l2) {
        if (!EgoHeavyCombat.active(c_02)) {
            return false;
        }
        if (DH23Access.hp(c_02) <= 0L) {
            EgoHeavyCombat.reset();
            return false;
        }
        c_0 c_04 = victim != null ? victim : c_03;
        for (int i = 0; i < 6 && move >= 0; ++i) {
            long l3 = Math.max(0L, l2 - started);
            int n2 = 0;
            int n3 = COUNT[move] - 1;
            for (int j = 0; j < COUNT[move]; ++j) {
                if (l3 >= (long)(n2 += FRAME_MS[move][j]) && j > finished) {
                    if (move == 2 || move == 3 || move == 4) {
                        EgoHeavyCombat.updatePosePosition(n2);
                    }
                    EgoHeavyCombat.hit(c_04, move, j);
                    finished = j;
                }
                if (l3 >= (long)n2) continue;
                n3 = j;
                break;
            }
            frame = n3;
            if (l3 < (long)n2) {
                if (move == 2 || move == 3 || move == 4) {
                    EgoHeavyCombat.updatePosePosition(l3);
                }
                return true;
            }
            long l4 = started + (long)n2;
            if (l2 - l4 > 140L) {
                l4 = l2;
            }
            if (move < 3) {
                EgoHeavyCombat.start(move + 1, l4);
                continue;
            }
            if (move == 3) {
                EgoHeavyCombat.setBossX(sweepEndX);
                EgoHeavyCombat.start(4, l4);
                continue;
            }
            DH23Access.setX(owner, returnNewX);
            DH23Access.setY(owner, returnOldY);
            EgoHeavyCombat.reset();
            return false;
        }
        return move >= 0;
    }

    private static Image load(int n2, int n3) {
        if (CACHE[n2] == null) {
            EgoHeavyCombat.CACHE[n2] = new Image[COUNT[n2]];
        }
        if (CACHE[n2][n3] == null) {
            String string = n3 < 10 ? "00" + n3 : (n3 < 100 ? "0" + n3 : "" + n3);
            try {
                EgoHeavyCombat.CACHE[n2][n3] = Image.createImage((String)("/x1/ego_heavy/" + NAMES[n2] + "_" + string + ".png"));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return CACHE[n2][n3];
    }

    public static synchronized boolean render(c_0 c_02, q_0 q_02) {
        if (!EgoHeavyCombat.active(c_02) || q_02 == null) {
            return false;
        }
        try {
            Image image = EgoHeavyCombat.load(move, frame);
            if (image != null) {
                int n2 = image.getWidth();
                int n3 = image.getHeight();
                int n4 = PX[move][frame];
                int n5 = PY[move][frame];
                int n6 = face < 0 ? n2 - n4 : n4;
                q_02.a(image, 0, 0, n2, n3, face < 0 ? 2 : 0, DH23Access.x(c_02) - n6, DH23Access.ypos(c_02) - n5, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return true;
    }

    static {
        move = -1;
        frame = 0;
        finished = -1;
        face = 1;
        started = 0L;
    }
}

