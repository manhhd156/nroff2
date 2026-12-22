/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import java.lang.reflect.Field;
import patch.BrolyKiCharge214;
import patch.BrolyZKiCharge215;
import patch.BrolyZReaction215;
import patch.BrolyZShellPowered215;
import patch.BrolyZWorldBoss215;
import patch.DH23Access;

public final class BrolyZBattleStats215 {
    public static final long MAX_HP = 10000000000L;
    public static final long ARMOR = 20000L;
    public static final int STAGE_COUNT = 9;
    public static final int REDUCTION_PER_STAGE = 5;
    public static final int MAX_REDUCTION_PERCENT = 45;
    private static Field nativeArmorField;
    private static boolean attemptedArmorField;
    private static c_0 stageActor;
    private static int highestStage;

    private BrolyZBattleStats215() {
    }

    public static synchronized void tick(c_0 c_02) {
        BrolyZBattleStats215.initializeArmor(c_02);
        BrolyZReaction215.tick(c_02);
    }

    private static Field armorField() {
        if (attemptedArmorField) {
            return nativeArmorField;
        }
        attemptedArmorField = true;
        try {
            Field[] fieldArray = c_0.class.getDeclaredFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"g".equals(field.getName()) || field.getType() != Long.TYPE) continue;
                field.setAccessible(true);
                nativeArmorField = field;
                break;
            }
        }
        catch (Throwable throwable) {
            nativeArmorField = null;
        }
        return nativeArmorField;
    }

    public static void initializeArmor(c_0 c_02) {
        if (c_02 == null || !BrolyZWorldBoss215.isBossActor(c_02)) {
            return;
        }
        try {
            Field field = BrolyZBattleStats215.armorField();
            if (field != null) {
                field.setLong(c_02, 20000L);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static int defenseStageForHp(long l2) {
        long l3 = Math.max(0L, Math.min(10000000000L, l2));
        return (int)Math.min(9L, (10000000000L - l3) * 10L / 10000000000L);
    }

    public static int damageReductionPercentForHp(long l2) {
        return 5 * BrolyZBattleStats215.defenseStageForHp(l2);
    }

    private static int stageForActor(c_0 c_02) {
        int n2;
        if (stageActor != c_02) {
            stageActor = c_02;
            highestStage = 0;
        }
        if ((n2 = BrolyZBattleStats215.defenseStageForHp(DH23Access.hp(c_02))) > highestStage) {
            highestStage = n2;
        }
        return highestStage;
    }

    public static synchronized long reduceIncoming(long l2, c_0 c_02) {
        if (c_02 == null || !BrolyZWorldBoss215.isBossActor(c_02)) {
            return BrolyKiCharge214.reduceIncoming(l2, c_02);
        }
        if (l2 <= 0L) {
            return l2;
        }
        if (BrolyZShellPowered215.blocksDamage(c_02)) {
            return 0L;
        }
        BrolyZBattleStats215.initializeArmor(c_02);
        int n2 = BrolyZBattleStats215.stageForActor(c_02) * 5;
        long l3 = Math.max(1L, l2 - 20000L);
        long l4 = 100L - (long)n2;
        long l5 = l3 / 100L * l4 + l3 % 100L * l4 / 100L;
        l5 = Math.max(1L, l5);
        return BrolyZKiCharge215.reduceIncoming(l5, c_02);
    }
}

