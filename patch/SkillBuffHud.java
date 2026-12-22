/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.aK;
import a.ai_0;
import a.aq_0;
import a.bP;
import a.q_0;
import patch.ServerGameClock;

public final class SkillBuffHud {
    private static final int COUNT = 3;
    private static final int TYPE_TRANSFORM = 0;
    private static final int TYPE_SHIELD = 1;
    private static final int TYPE_WHISTLE = 2;
    private static final int K_TRANSFORM = 13;
    private static final int K_SHIELD = 19;
    private static final int K_WHISTLE = 21;
    private static final int[] icon = new int[3];
    private static final long[] until = new long[3];
    private static final long[] order = new long[3];
    private static long sequence;

    private SkillBuffHud() {
    }

    private static int typeForK(int n2) {
        if (n2 == 13) {
            return 0;
        }
        if (n2 == 19) {
            return 1;
        }
        if (n2 == 21) {
            return 2;
        }
        return -1;
    }

    private static int fallbackIcon(int n2) {
        if (n2 == 13) {
            return 718;
        }
        if (n2 == 19) {
            return 3784;
        }
        if (n2 == 21) {
            return 3781;
        }
        return 0;
    }

    public static void onSkillCast(aK aK2) {
        try {
            if (aK2 == null || aK2.a == null) {
                return;
            }
            byte by2 = aK2.a.K;
            int n2 = SkillBuffHud.typeForK(by2);
            if (n2 < 0) {
                return;
            }
            int n3 = aK2.a.gG;
            if (n3 <= 0) {
                n3 = SkillBuffHud.fallbackIcon(by2);
            }
            SkillBuffHud.icon[n2] = n3;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void onServerBuff(int n2, int n3) {
        try {
            int n4 = SkillBuffHud.typeForK(n2);
            if (n4 < 0 || n3 <= 0) {
                return;
            }
            long l2 = ServerGameClock.nowMillis();
            if (icon[n4] <= 0) {
                SkillBuffHud.icon[n4] = SkillBuffHud.fallbackIcon(n2);
            }
            if (order[n4] == 0L || until[n4] <= l2) {
                SkillBuffHud.order[n4] = ++sequence;
            }
            SkillBuffHud.until[n4] = l2 + (long)n3;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void onServerBuffRemoved(int n2) {
        try {
            int n3 = SkillBuffHud.typeForK(n2);
            if (n3 < 0) {
                return;
            }
            SkillBuffHud.icon[n3] = 0;
            SkillBuffHud.until[n3] = 0L;
            SkillBuffHud.order[n3] = 0L;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static String timeText(long l2) {
        long l3 = (l2 + 999L) / 1000L;
        if (l3 < 0L) {
            l3 = 0L;
        }
        long l4 = l3 / 60L;
        long l5 = l3 % 60L;
        if (l4 > 0L) {
            return String.valueOf(l4) + ":" + (l5 < 10L ? "0" : "") + String.valueOf(l5);
        }
        return String.valueOf(l5) + "s";
    }

    private static int nextByOrder(long l2, long l3) {
        int n2 = -1;
        long l4 = Long.MAX_VALUE;
        for (int i = 0; i < 3; ++i) {
            if (until[i] <= l2) {
                SkillBuffHud.until[i] = 0L;
                SkillBuffHud.icon[i] = 0;
                SkillBuffHud.order[i] = 0L;
                continue;
            }
            long l5 = order[i];
            if (l5 <= l3 || l5 >= l4) continue;
            l4 = l5;
            n2 = i;
        }
        return n2;
    }

    public static void drawHud(q_0 q_02) {
        if (q_02 == null) {
            return;
        }
        try {
            int n2;
            long l2 = ServerGameClock.nowMillis();
            int n3 = ai_0.jZ;
            long l3 = -1L;
            for (int i = 0; i < 3 && (n2 = SkillBuffHud.nextByOrder(l2, l3)) >= 0; ++i) {
                l3 = order[n2];
                int n4 = n3 - 32 - i * 24;
                int n5 = 55;
                if (n4 >= 16) {
                    int n6 = icon[n2];
                    if (n6 > 0) {
                        aq_0.b(q_02, n6, n4, n5, 0, 3);
                    }
                    bP.c.a(q_02, SkillBuffHud.timeText(until[n2] - l2), n4, n5 + 15, 2, bP.f);
                    continue;
                }
                break;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void clear() {
        for (int i = 0; i < 3; ++i) {
            SkillBuffHud.icon[i] = 0;
            SkillBuffHud.until[i] = 0L;
            SkillBuffHud.order[i] = 0L;
        }
        sequence = 0L;
    }
}

