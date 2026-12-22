/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.util.Random;
import patch.BrolyZNativeCombat498;
import patch.BrolyZSparking215;
import patch.DH23Access;

public final class BrolyZDamage215 {
    public static final int TEST_DAMAGE = 1;
    private static final Random RNG = new Random();
    private static final long PROJECTILE_RESET_MS = 4000L;
    private static long groundProjectileLast;
    private static long airProjectileLast;
    private static long groundProjectileBudget;
    private static long airProjectileBudget;
    private static long strikeRemaining;

    private BrolyZDamage215() {
    }

    private static synchronized long roll(int n2, int n3) {
        return (long)n2 + (long)RNG.nextInt(n3 - n2 + 1);
    }

    static long damageWithBuff(long l2, boolean bl2, boolean bl3) {
        if (!bl2 || l2 <= 0L) {
            return l2;
        }
        return l2 * (bl3 ? 150L : 130L) / 100L;
    }

    private static long boost(long l2) {
        return BrolyZDamage215.damageWithBuff(l2, BrolyZSparking215.damageBoostActive(), false);
    }

    private static void deal(c_0 c_02, long l2) {
        if (l2 <= 0L || c_02 == null || !DH23Access.alive(c_02)) {
            return;
        }
        BrolyZNativeCombat498.damage(c_02, BrolyZDamage215.boost(l2));
    }

    private static void dealRanged(c_0 c_02, long l2) {
        if (l2 <= 0L || c_02 == null || !DH23Access.alive(c_02)) {
            return;
        }
        BrolyZNativeCombat498.damageRanged(c_02, BrolyZDamage215.boost(l2));
    }

    public static void hit(c_0 c_02) {
        BrolyZDamage215.light(c_02);
    }

    public static void hitFinisher(c_0 c_02) {
        BrolyZDamage215.heavy(c_02);
    }

    public static void light(c_0 c_02) {
        BrolyZDamage215.deal(c_02, BrolyZDamage215.roll(150000, 220000));
    }

    public static void medium(c_0 c_02) {
        BrolyZDamage215.deal(c_02, BrolyZDamage215.roll(200000, 300000));
    }

    public static void heavy(c_0 c_02) {
        BrolyZDamage215.deal(c_02, BrolyZDamage215.roll(250000, 400000));
    }

    public static void eraserBlow(c_0 c_02) {
        BrolyZDamage215.deal(c_02, BrolyZDamage215.roll(300000, 450000));
    }

    public static void giganticClaw(c_0 c_02) {
        BrolyZDamage215.deal(c_02, BrolyZDamage215.roll(350000, 450000));
    }

    public static void lariat(c_0 c_02) {
        BrolyZDamage215.deal(c_02, BrolyZDamage215.roll(350000, 500000));
    }

    private static synchronized long projectileShare(boolean bl2) {
        long l2;
        long l3 = System.currentTimeMillis();
        long l4 = bl2 ? airProjectileLast : groundProjectileLast;
        long l5 = l2 = bl2 ? airProjectileBudget : groundProjectileBudget;
        if (l4 == 0L || l3 < l4 || l3 - l4 > 4000L) {
            l2 = BrolyZDamage215.roll(300000, 400000);
        }
        long l6 = Math.min(l2, BrolyZDamage215.roll(65000, 85000));
        l2 -= l6;
        if (bl2) {
            airProjectileLast = l3;
            airProjectileBudget = l2;
        } else {
            groundProjectileLast = l3;
            groundProjectileBudget = l2;
        }
        return l6;
    }

    public static void specialGround(c_0 c_02) {
        BrolyZDamage215.dealRanged(c_02, BrolyZDamage215.projectileShare(false));
    }

    public static void specialAir(c_0 c_02) {
        BrolyZDamage215.dealRanged(c_02, BrolyZDamage215.projectileShare(true));
    }

    public static long eraserCannonAttack(c_0 c_02) {
        return BrolyZDamage215.boost(BrolyZDamage215.roll(300000, 450000));
    }

    public static synchronized void strikeFirst(c_0 c_02) {
        long l2 = BrolyZDamage215.roll(350000, 450000);
        long l3 = l2 * 45L / 100L;
        strikeRemaining = l2 - l3;
        BrolyZDamage215.deal(c_02, l3);
    }

    public static synchronized void strikeFinisher(c_0 c_02) {
        long l2 = strikeRemaining;
        strikeRemaining = 0L;
        if (l2 <= 0L) {
            l2 = BrolyZDamage215.roll(350000, 450000);
        }
        BrolyZDamage215.deal(c_02, l2);
    }

    public static void ultimate(c_0 c_02) {
        long l2;
        if (c_02 == null || !DH23Access.alive(c_02)) {
            return;
        }
        long l3 = Math.max(DH23Access.hp(c_02), DH23Access.maxHp(c_02));
        if (l3 < 1L) {
            l3 = 1L;
        }
        long l4 = l2 = l3 > 9223372036854775L ? 0x3FFFFFFFFFFFFFFFL : l3 * 1000L;
        if (l2 < 10000000000L) {
            l2 = 10000000000L;
        }
        BrolyZNativeCombat498.damageRanged(c_02, l2);
    }
}

