/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import patch.BrolySparking214;
import patch.BrolyWorldBoss214;
import patch.BrolyZBattleStats215;
import patch.DH23Access;

public final class BrolyBattleStats395 {
    public static final long MAX_HP = 10000000000L;
    public static final long ARMOR = 15000L;
    private static final int REDUCTION_PER_STAGE = 4;
    private static final int MAX_STAGES = 9;
    private static Field nativeArmorField;
    private static boolean triedArmorField;

    private BrolyBattleStats395() {
    }

    public static void light(c_0 c_02, long l2) {
        BrolySparking214.damage(c_02, 300000L);
    }

    public static void airLight(c_0 c_02, long l2) {
        BrolySparking214.damage(c_02, 300000L);
    }

    public static void medium(c_0 c_02, long l2) {
        BrolySparking214.damage(c_02, 350000L);
    }

    public static void heavy(c_0 c_02, long l2) {
        BrolySparking214.damage(c_02, 400000L);
    }

    public static void charge(c_0 c_02, long l2) {
        BrolySparking214.damage(c_02, 350000L);
    }

    public static void fury(c_0 c_02, long l2) {
        BrolySparking214.damage(c_02, 400000L);
    }

    public static void heave(c_0 c_02, long l2) {
        BrolySparking214.damage(c_02, 400000L);
    }

    public static void impact(c_0 c_02, long l2) {
        BrolySparking214.damage(c_02, 400000L);
    }

    public static void meteor(c_0 c_02, long l2) {
        BrolySparking214.damage(c_02, 300000L);
    }

    public static void quake(c_0 c_02, long l2) {
        BrolySparking214.damage(c_02, 380000L);
    }

    public static void special(c_0 c_02, long l2) {
        DH23Access.damage(c_02, 380000L);
    }

    private static synchronized Field armorField() {
        if (!triedArmorField) {
            triedArmorField = true;
            try {
                Field field = c_0.class.getDeclaredField("g");
                if (field.getType() == Long.TYPE) {
                    field.setAccessible(true);
                    nativeArmorField = field;
                }
            }
            catch (Throwable throwable) {
                nativeArmorField = null;
            }
        }
        return nativeArmorField;
    }

    public static void initializeArmor(c_0 c_02) {
        if (c_02 == null || !BrolyWorldBoss214.isBossActor(c_02)) {
            return;
        }
        try {
            Field field = BrolyBattleStats395.armorField();
            if (field != null) {
                field.setLong(c_02, 15000L);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static int defenseStageForHp(long l2) {
        long l3 = Math.max(0L, Math.min(10000000000L, l2));
        long l4 = 10000000000L - l3;
        return (int)Math.min(9L, l4 * 10L / 10000000000L);
    }

    public static int damageReductionPercentForHp(long l2) {
        return 4 * BrolyBattleStats395.defenseStageForHp(l2);
    }

    public static long adjustIncoming(long l2, c_0 c_02) {
        if (l2 <= 0L || !BrolyWorldBoss214.isBossActor(c_02)) {
            return BrolyZBattleStats215.reduceIncoming(l2, c_02);
        }
        BrolyBattleStats395.initializeArmor(c_02);
        int n2 = BrolyBattleStats395.damageReductionPercentForHp(DH23Access.hp(c_02));
        long l3 = Math.max(1L, l2 - 15000L);
        long l4 = 100L - (long)n2;
        long l5 = l3 / 100L * l4 + l3 % 100L * l4 / 100L;
        l5 = Math.max(1L, l5);
        return BrolyZBattleStats215.reduceIncoming(l5, c_02);
    }
}

