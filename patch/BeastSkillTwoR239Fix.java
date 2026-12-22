/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import a.c_0;
import patch.BeastKiEnergy;
import patch.BeastSkillTwoNearFix;
import patch.DH23Access;
import patch.EgoFlight;
import patch.GohanBeastWorldBoss;

public final class BeastSkillTwoR239Fix {
    private static final int[] GRAB_X = new int[]{18, 16, 12, 7, 0};
    private static final int[] GRAB_LIFT = new int[]{18, 18, 17, 15, 13};
    private static final int[] SPIN_X = new int[]{5, 7, 12, 2};
    private static final int[] SPIN_LIFT = new int[]{17, 18, 8, -3};
    private static final int RAY_TIP_X = 60;
    private static final int RAY_TIP_FEET_LIFT = 124;
    private static final int THROW_MS = 150;
    private static int releaseX;
    private static int releaseY;
    private static int landingX;
    private static int landingY;
    private static int kickX;
    private static int kickY;
    private static boolean airborne;

    private BeastSkillTwoR239Fix() {
    }

    public static synchronized void reset() {
        kickY = 0;
        kickX = 0;
        landingY = 0;
        landingX = 0;
        releaseY = 0;
        releaseX = 0;
        airborne = false;
    }

    public static int visualFace(int n2, int n3, int n4) {
        if (n3 != 1) {
            return n2;
        }
        return n4 == 5 ? n2 : -n2;
    }

    public static boolean allowStart(boolean bl2, c_0 c_02, c_0 c_03) {
        if (!bl2 || c_02 == null || c_03 == null) {
            return false;
        }
        int n2 = Math.abs(DH23Access.x(c_03) - DH23Access.x(c_02));
        return n2 > 140 || n2 <= 30;
    }

    private static int clamp(int n2) {
        int n3 = ba.pM > 85 ? ba.pM - 35 : 1920;
        return Math.max(35, Math.min(n3, n2));
    }

    private static void pin(c_0 c_02, int n2, int n3) {
        EgoFlight.put(c_02, BeastSkillTwoR239Fix.clamp(n2), Math.max(25, n3));
    }

    private static int blend(int n2, int n3, int n4, int n5) {
        int n6 = Math.max(0, Math.min(n5, n4));
        return n2 + (n3 - n2) * n6 / n5;
    }

    public static synchronized boolean interceptEvent(int n2, int n3, long l2, c_0 c_02, c_0 c_03, int n4, int n5, int n6, boolean bl2) {
        if (n4 != 1 || !bl2 || c_02 == null || c_03 == null) {
            return false;
        }
        if (n2 == 4 && n3 == 1) {
            releaseX = DH23Access.x(c_02) + n5 * 2;
            releaseY = n6 - 2;
            landingX = BeastSkillTwoR239Fix.clamp(DH23Access.x(c_02) + n5 * 60);
            landingY = Math.max(25, n6 - 124);
            kickX = BeastSkillTwoR239Fix.clamp(landingX - n5 * 21);
            kickY = landingY - 18;
            airborne = true;
            BeastSkillTwoNearFix.onEvent(n2, n3, l2, c_02, true, -n5);
            return true;
        }
        if (n2 == 5 && n3 == 2) {
            if (airborne) {
                EgoFlight.put(c_02, kickX, kickY);
            }
            return true;
        }
        if (n2 == 5 && n3 == 6) {
            if (airborne && DH23Access.alive(c_03)) {
                int n7 = DH23Access.x(c_03);
                int n8 = DH23Access.ypos(c_03);
                int n9 = DH23Access.x(c_02) + n5 * 21;
                int n10 = DH23Access.ypos(c_02) + 3;
                if (Math.abs(n9 - n7) <= 16 && Math.abs(n10 - (n8 - 15)) <= 16) {
                    DH23Access.damage(c_03, GohanBeastWorldBoss.rollBaseDamage());
                    BeastKiEnergy.gain(25);
                    c_03.blackRoseSpecialStunPulse();
                }
            }
            return true;
        }
        return false;
    }

    public static synchronized void anchor(long l2, c_0 c_02, c_0 c_03, int n2, int n3, int n4, int n5, int n6, boolean bl2) {
        if (n2 != 1 || !bl2 || c_02 == null || c_03 == null || !DH23Access.alive(c_03)) {
            return;
        }
        int n7 = DH23Access.x(c_02);
        if (n3 == 2) {
            int n8 = Math.max(0, Math.min(n4, GRAB_X.length - 1));
            BeastSkillTwoR239Fix.pin(c_03, n7 + n5 * GRAB_X[n8], n6 - GRAB_LIFT[n8]);
        } else if (n3 == 3) {
            int n9 = n4 & 3;
            int n10 = n9 + 1 & 3;
            int n11 = (int)(l2 * 15L % 1000L);
            int n12 = SPIN_X[n9] + (SPIN_X[n10] - SPIN_X[n9]) * n11 / 1000;
            int n13 = SPIN_LIFT[n9] + (SPIN_LIFT[n10] - SPIN_LIFT[n9]) * n11 / 1000;
            BeastSkillTwoR239Fix.pin(c_03, n7 + n5 * n12, n6 - n13);
        } else if (n3 == 4) {
            if (!airborne || n4 == 0) {
                BeastSkillTwoR239Fix.pin(c_03, n7 + n5 * 2, n6 - 2);
            } else {
                int n14 = (int)Math.max(0L, l2 - 70L);
                BeastSkillTwoR239Fix.pin(c_03, BeastSkillTwoR239Fix.blend(releaseX, landingX, n14, 150), BeastSkillTwoR239Fix.blend(releaseY, landingY, n14, 150));
            }
        } else if (n3 == 5 && airborne) {
            if (n4 >= 2 && n4 <= 6) {
                EgoFlight.put(c_02, kickX, kickY);
            }
            if (n4 <= 6) {
                BeastSkillTwoR239Fix.pin(c_03, landingX, landingY);
            } else if (n4 == 7) {
                BeastSkillTwoR239Fix.pin(c_03, landingX, n6 - 32);
            } else {
                BeastSkillTwoR239Fix.pin(c_03, landingX, n6);
            }
        }
    }

    public static int[] spinAnchorForTest(int n2, long l2) {
        int n3 = n2 & 3;
        int n4 = n3 + 1 & 3;
        int n5 = (int)(l2 * 15L % 1000L);
        return new int[]{SPIN_X[n3] + (SPIN_X[n4] - SPIN_X[n3]) * n5 / 1000, SPIN_LIFT[n3] + (SPIN_LIFT[n4] - SPIN_LIFT[n3]) * n5 / 1000};
    }

    public static int throwTargetForTest(int n2, int n3) {
        return n2 + n3 * 60;
    }

    public static int[] effectRayFlightForTest(int n2, int n3, int n4, int n5) {
        return new int[]{BeastSkillTwoR239Fix.blend(n2 + n4 * 2, n2 + n4 * 60, n5, 150), BeastSkillTwoR239Fix.blend(n3 - 2, n3 - 124, n5, 150)};
    }

    public static int[] kickAnchorForTest(int n2, int n3, int n4) {
        return new int[]{n2 - n4 * 21, n3 - 18};
    }
}

