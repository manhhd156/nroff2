/*
 * Decompiled with CFR 0.152.
 */
package patch;

import patch.ServerGameClock;

public final class PorungaVisual {
    private PorungaVisual() {
    }

    private static int targetX(int n2) {
        return 420 + (n2 - 4) * 4;
    }

    private static long elapsed(long l2) {
        long l3 = ServerGameClock.nowMillis() - l2;
        return l3 < 0L ? 0L : l3;
    }

    public static int ballX(int n2, int n3, int n4, long l2) {
        if (n4 <= 0 || l2 <= 0L) {
            return n2;
        }
        int n5 = PorungaVisual.targetX(n3);
        long l3 = PorungaVisual.elapsed(l2);
        if (n4 == 1) {
            if (l3 >= 900L) {
                return n5;
            }
            return n2 + (int)((long)(n5 - n2) * l3 / 900L);
        }
        if (n4 == 2) {
            if (l3 >= 700L) {
                return n2;
            }
            return n5 + (int)((long)(n2 - n5) * l3 / 700L);
        }
        if (n4 == 4) {
            long l4 = l3 >= 600L ? 600L : l3;
            return n2 + (int)((long)((n3 - 4) * 12) * l4 / 600L);
        }
        return n2;
    }

    public static int ballY(int n2, int n3, long l2) {
        if (n3 <= 0 || l2 <= 0L) {
            return 432;
        }
        long l3 = PorungaVisual.elapsed(l2);
        int n4 = 432 + ((n2 & 1) == 0 ? -5 : 2);
        if (n3 == 1) {
            if (l3 >= 900L) {
                return n4;
            }
            int n5 = 432;
            return n4 + (int)((long)(432 - n4) * l3 / 900L);
        }
        if (n3 == 2) {
            if (l3 < 350L) {
                int n6 = n4 + (int)((long)(432 - n4) * l3 / 700L);
                return n6 - (int)(18L * l3 / 350L);
            }
            if (l3 < 700L) {
                int n7 = n4 + (int)((long)(432 - n4) * l3 / 700L);
                return n7 - 18 + (int)(18L * (l3 - 350L) / 350L);
            }
        } else if (n3 == 4) {
            long l4 = l3 >= 600L ? 600L : l3;
            return n4 - (int)((long)(18 + Math.abs(n2 - 4) * 2) * l4 / 600L);
        }
        return 432;
    }
}

