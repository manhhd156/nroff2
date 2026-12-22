/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import java.util.Hashtable;
import patch.BadgeStatBonus;
import patch.KKRBridge;
import patch.VegetaEgoCollectionBonus;
import patch.WhisLadder;

public final class BadgeTitleStatBonus {
    private static final Hashtable FIELDS = new Hashtable();

    private BadgeTitleStatBonus() {
    }

    private static int s(int n2) {
        try {
            return BadgeStatBonus.sum(n2);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static Field field(Object object, String string) throws Exception {
        Field field = (Field)FIELDS.get(string);
        if (field == null) {
            try {
                field = object.getClass().getField(string);
            }
            catch (Throwable throwable) {
                field = object.getClass().getDeclaredField(string);
            }
            field.setAccessible(true);
            FIELDS.put(string, field);
        }
        return field;
    }

    private static int g(Object object, String string) {
        try {
            return BadgeTitleStatBonus.field(object, string).getInt(object);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static void set(Object object, String string, int n2) {
        try {
            BadgeTitleStatBonus.field(object, string).setInt(object, n2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static long addSat(long l2, long l3) {
        if (l3 > 0L && l2 > Long.MAX_VALUE - l3) {
            return Long.MAX_VALUE;
        }
        if (l3 < 0L && l2 < Long.MIN_VALUE - l3) {
            return Long.MIN_VALUE;
        }
        return l2 + l3;
    }

    private static long plusPercent(long l2, int n2) {
        if (n2 == 0 || l2 == 0L) {
            return l2;
        }
        long l3 = l2 / 100L;
        long l4 = l2 % 100L;
        long l5 = BadgeTitleStatBonus.addSat(l3 * (long)n2, l4 * (long)n2 / 100L);
        return BadgeTitleStatBonus.addSat(l2, l5);
    }

    private static int clampPositive(long l2) {
        if (l2 <= 0L) {
            return 0;
        }
        if (l2 >= Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }

    private static int cap(int n2, int n3) {
        if (n2 < 0) {
            return 0;
        }
        return n2 > n3 ? n3 : n2;
    }

    private static void applyTitle(Object object) {
        Object object2;
        if (object == null) {
            return;
        }
        try {
            object2 = KKRBridge.player();
        }
        catch (Throwable throwable) {
            return;
        }
        if (object != object2) {
            return;
        }
        int n2 = BadgeTitleStatBonus.s(6) + BadgeTitleStatBonus.s(48) + (BadgeTitleStatBonus.s(2) + BadgeTitleStatBonus.s(22)) * 1000;
        int n3 = BadgeTitleStatBonus.s(7) + BadgeTitleStatBonus.s(48) + (BadgeTitleStatBonus.s(2) + BadgeTitleStatBonus.s(23)) * 1000;
        int n4 = BadgeTitleStatBonus.s(0);
        int n5 = BadgeTitleStatBonus.s(47);
        int n6 = BadgeTitleStatBonus.s(77);
        int n7 = BadgeTitleStatBonus.s(103);
        int n8 = BadgeTitleStatBonus.s(49) + BadgeTitleStatBonus.s(50) + BadgeTitleStatBonus.s(147) + BadgeTitleStatBonus.s(-1);
        BadgeTitleStatBonus.set(object, "xH", BadgeTitleStatBonus.clampPositive(BadgeTitleStatBonus.plusPercent(BadgeTitleStatBonus.addSat(BadgeTitleStatBonus.g(object, "xH"), n2), n6)));
        BadgeTitleStatBonus.set(object, "xI", BadgeTitleStatBonus.clampPositive(BadgeTitleStatBonus.plusPercent(BadgeTitleStatBonus.addSat(BadgeTitleStatBonus.g(object, "xI"), n3), n7)));
        BadgeTitleStatBonus.set(object, "vR", BadgeTitleStatBonus.clampPositive(BadgeTitleStatBonus.plusPercent(BadgeTitleStatBonus.addSat(BadgeTitleStatBonus.g(object, "vR"), n4), n8)));
        BadgeTitleStatBonus.set(object, "xD", BadgeTitleStatBonus.clampPositive(BadgeTitleStatBonus.addSat(BadgeTitleStatBonus.g(object, "xD"), n5)));
        BadgeTitleStatBonus.set(object, "xE", BadgeTitleStatBonus.cap(BadgeTitleStatBonus.g(object, "xE") + BadgeTitleStatBonus.s(14), 100));
        BadgeTitleStatBonus.set(object, "xJ", BadgeTitleStatBonus.cap(BadgeTitleStatBonus.g(object, "xJ") + BadgeTitleStatBonus.s(108), 90));
        BadgeTitleStatBonus.set(object, "xK", BadgeTitleStatBonus.cap(BadgeTitleStatBonus.g(object, "xK") + BadgeTitleStatBonus.s(94), 86));
        BadgeTitleStatBonus.set(object, "xL", BadgeTitleStatBonus.cap(BadgeTitleStatBonus.g(object, "xL") + BadgeTitleStatBonus.s(80), 100));
        BadgeTitleStatBonus.set(object, "xM", BadgeTitleStatBonus.cap(BadgeTitleStatBonus.g(object, "xM") + BadgeTitleStatBonus.s(81), 100));
        BadgeTitleStatBonus.set(object, "xN", BadgeTitleStatBonus.cap(BadgeTitleStatBonus.g(object, "xN") + BadgeTitleStatBonus.s(95), 100));
        BadgeTitleStatBonus.set(object, "xO", BadgeTitleStatBonus.cap(BadgeTitleStatBonus.g(object, "xO") + BadgeTitleStatBonus.s(96), 100));
        BadgeTitleStatBonus.set(object, "xP", BadgeTitleStatBonus.cap(BadgeTitleStatBonus.g(object, "xP") + BadgeTitleStatBonus.s(97), 100));
        BadgeTitleStatBonus.set(object, "xQ", BadgeTitleStatBonus.cap(BadgeTitleStatBonus.g(object, "xQ") + BadgeTitleStatBonus.s(98), 100));
        BadgeTitleStatBonus.set(object, "xR", BadgeTitleStatBonus.cap(BadgeTitleStatBonus.g(object, "xR") + BadgeTitleStatBonus.s(99), 100));
        BadgeTitleStatBonus.set(object, "xS", BadgeTitleStatBonus.cap(BadgeTitleStatBonus.g(object, "xS") + BadgeTitleStatBonus.s(100), 100));
        BadgeTitleStatBonus.set(object, "xT", BadgeTitleStatBonus.cap(BadgeTitleStatBonus.g(object, "xT") + BadgeTitleStatBonus.s(101), 100));
        BadgeTitleStatBonus.set(object, "xU", BadgeTitleStatBonus.clampPositive(BadgeTitleStatBonus.addSat(BadgeTitleStatBonus.g(object, "xU"), BadgeTitleStatBonus.s(153))));
        BadgeTitleStatBonus.set(object, "xV", BadgeTitleStatBonus.clampPositive(BadgeTitleStatBonus.addSat(BadgeTitleStatBonus.g(object, "xV"), BadgeTitleStatBonus.s(160))));
    }

    public static void applyPostStats(Object object) {
        try {
            VegetaEgoCollectionBonus.applyPostStats(object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BadgeTitleStatBonus.applyTitle(object);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        BadgeTitleStatBonus.applyWhisLv100(object);
    }

    private static void addWhisPct(Object object, String string) {
        int n2 = BadgeTitleStatBonus.g(object, string);
        if (n2 > 0) {
            BadgeTitleStatBonus.set(object, string, BadgeTitleStatBonus.clampPositive(BadgeTitleStatBonus.plusPercent(n2, 3)));
        }
    }

    private static void applyWhisLv100(Object object) {
        if (object != null) {
            try {
                if (object == KKRBridge.player() && WhisLadder.completedLv100()) {
                    BadgeTitleStatBonus.addWhisPct(object, "xH");
                    BadgeTitleStatBonus.addWhisPct(object, "xI");
                    BadgeTitleStatBonus.addWhisPct(object, "vR");
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }
}

