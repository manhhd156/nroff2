/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import patch.GiftCodeClaimStore;
import patch.ModernGearUpgradeFix;

public final class UpgradeStatMigration {
    private static final String KEY_PREFIX = "upgrade_stat_overflow_migration_v1|";
    private static final int MAX_DOWNS = 12;
    private static final int MAX_SEQUENCES = 128;
    private static final int MAX_BASES = 64;
    private static final long UINT = 0x100000000L;

    private UpgradeStatMigration() {
    }

    public static void migrate(Object object) {
        Object object2;
        if (object == null) {
            return;
        }
        String string = "";
        int n2 = 0;
        try {
            object2 = UpgradeStatMigration.field(object, "r").get(object);
            if (object2 != null) {
                string = String.valueOf(object2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            n2 = ((Number)UpgradeStatMigration.field(object, "aX").get(object)).intValue();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        object2 = KEY_PREFIX + string + "|" + n2;
        try {
            byte[] byArray = GiftCodeClaimStore.a((String)object2);
            if (byArray != null && byArray.length > 0 && byArray[0] == 1) {
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        int n3 = 0;
        int n4 = 0;
        String[] stringArray = new String[]{"b", "c", "d", "e", "f", "g"};
        for (int i = 0; i < stringArray.length; ++i) {
            try {
                Object object3 = UpgradeStatMigration.field(object, stringArray[i]).get(object);
                int[] nArray = UpgradeStatMigration.scan(object3);
                n3 += nArray[0];
                n4 += nArray[1];
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        try {
            byte[] byArray = new byte[]{1, (byte)(n3 > 255 ? 255 : n3), (byte)(n4 > 255 ? 255 : n4)};
            GiftCodeClaimStore.a((String)object2, byArray);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static Field field(Object object, String string) throws Exception {
        return object.getClass().getField(string);
    }

    private static int intField(Object object, String string) throws Exception {
        return ((Number)UpgradeStatMigration.field(object, string).get(object)).intValue();
    }

    private static void setIntField(Object object, String string, int n2) throws Exception {
        UpgradeStatMigration.field(object, string).setInt(object, n2);
    }

    private static int[] intArray(Object object, String string) throws Exception {
        return (int[])UpgradeStatMigration.field(object, string).get(object);
    }

    private static int[] scan(Object object) {
        int n2 = 0;
        int n3 = 0;
        if (object == null || !object.getClass().isArray()) {
            return new int[]{0, 0};
        }
        int n4 = Array.getLength(object);
        for (int i = 0; i < n4; ++i) {
            Object object2 = Array.get(object, i);
            if (object2 == null) continue;
            try {
                int n5;
                if (UpgradeStatMigration.intField(object2, "cG") < 0 || UpgradeStatMigration.intField(object2, "xh") <= 0) continue;
                int[] nArray = UpgradeStatMigration.intArray(object2, "cE");
                int[] nArray2 = UpgradeStatMigration.intArray(object2, "cF");
                int n6 = UpgradeStatMigration.intField(object2, "xk");
                if (n6 < 0) {
                    n6 = 0;
                }
                if (n6 > nArray.length) {
                    n6 = nArray.length;
                }
                if ((n5 = UpgradeStatMigration.opt(nArray, nArray2, n6, 72)) <= 0 || n5 > 7) continue;
                int n7 = UpgradeStatMigration.opt(nArray, nArray2, n6, 209);
                if (n7 < 0) {
                    n7 = 0;
                }
                if (n7 > 12) {
                    ++n3;
                    continue;
                }
                int n8 = UpgradeStatMigration.primaryIndex(nArray, n6);
                int n9 = UpgradeStatMigration.optionIndex(nArray, n6, 27);
                if (n9 < 0) {
                    n9 = UpgradeStatMigration.optionIndex(nArray, n6, 28);
                }
                n9 = ModernGearUpgradeFix.filterSecondary(object2, n9, n8);
                if (n8 < 0 && n9 < 0) continue;
                int n10 = n8 >= 0 ? nArray2[n8] : 0;
                int n11 = n9 >= 0 ? nArray2[n9] : 0;
                MigrationResult migrationResult = UpgradeStatMigration.recover(n10, n8 >= 0, n11, n9 >= 0, n5, n7);
                if (migrationResult.overflowed) {
                    ++n3;
                    continue;
                }
                boolean bl2 = false;
                if (n8 >= 0 && migrationResult.primaryUnique && migrationResult.havePrimary && migrationResult.primary >= 0 && migrationResult.primary != n10) {
                    nArray2[n8] = migrationResult.primary;
                    bl2 = true;
                }
                if (n9 >= 0 && migrationResult.secondaryUnique && migrationResult.haveSecondary && migrationResult.secondary >= 0 && migrationResult.secondary != n11) {
                    nArray2[n9] = migrationResult.secondary;
                    bl2 = true;
                }
                if (bl2) {
                    if (n6 > 0) {
                        UpgradeStatMigration.setIntField(object2, "xi", nArray[0]);
                        UpgradeStatMigration.setIntField(object2, "xj", nArray2[0]);
                    }
                    try {
                        Method method = object2.getClass().getMethod("fU", new Class[0]);
                        method.invoke(object2, new Object[0]);
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    ++n2;
                }
                if ((n8 < 0 || migrationResult.primaryUnique && migrationResult.havePrimary) && (n9 < 0 || migrationResult.secondaryUnique && migrationResult.haveSecondary)) continue;
                ++n3;
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return new int[]{n2, n3};
    }

    private static int primaryIndex(int[] nArray, int n2) {
        int[] nArray2 = new int[]{47, 6, 0, 7, 14, 22, 23};
        for (int i = 0; i < nArray2.length; ++i) {
            int n3 = UpgradeStatMigration.optionIndex(nArray, n2, nArray2[i]);
            if (n3 < 0) continue;
            return n3;
        }
        return -1;
    }

    private static int optionIndex(int[] nArray, int n2, int n3) {
        for (int i = 0; i < n2; ++i) {
            if (nArray[i] != n3) continue;
            return i;
        }
        return -1;
    }

    private static int opt(int[] nArray, int[] nArray2, int n2, int n3) {
        int n4 = UpgradeStatMigration.optionIndex(nArray, n2, n3);
        return n4 < 0 ? 0 : nArray2[n4];
    }

    private static MigrationResult recover(int n2, boolean bl2, int n3, boolean bl3, int n4, int n5) {
        MigrationResult migrationResult = new MigrationResult();
        int n6 = n4 + n5;
        int n7 = n4 + 2 * n5;
        if (n7 < 1 || n7 > 31) {
            migrationResult.overflowed = true;
            return migrationResult;
        }
        byte[] byArray = new byte[n7];
        UpgradeStatMigration.enumerate(migrationResult, byArray, 0, 0, 0, n6, n5, n4, n2, bl2, n3, bl3);
        if (migrationResult.sequenceCount >= 128) {
            migrationResult.overflowed = true;
        }
        return migrationResult;
    }

    private static void enumerate(MigrationResult migrationResult, byte[] byArray, int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl2, int n9, boolean bl3) {
        if (migrationResult.overflowed || migrationResult.sequenceCount >= 128) {
            migrationResult.overflowed = true;
            return;
        }
        int n10 = n2 - n4;
        if (n2 == byArray.length) {
            if (n3 == n7 && n4 == n5 && n10 == n6) {
                ++migrationResult.sequenceCount;
                UpgradeStatMigration.processSequence(migrationResult, byArray, n8, bl2, n9, bl3);
            }
            return;
        }
        if (n4 < n5 && n3 < 7) {
            byArray[n2] = 1;
            UpgradeStatMigration.enumerate(migrationResult, byArray, n2 + 1, n3 + 1, n4 + 1, n5, n6, n7, n8, bl2, n9, bl3);
        }
        if (n10 < n6 && (n3 == 2 || n3 == 4 || n3 == 6)) {
            byArray[n2] = -1;
            UpgradeStatMigration.enumerate(migrationResult, byArray, n2 + 1, n3 - 1, n4, n5, n6, n7, n8, bl2, n9, bl3);
        }
    }

    private static void processSequence(MigrationResult migrationResult, byte[] byArray, int n2, boolean bl2, int n3, boolean bl3) {
        int n4;
        int[] nArray;
        int[] nArray2;
        if (bl2 && n2 > 0) {
            nArray2 = UpgradeStatMigration.reverseAll(n2, byArray);
        } else {
            int[] nArray3 = new int[1];
            nArray2 = nArray3;
            nArray3[0] = n2;
        }
        int[] nArray4 = nArray2;
        if (bl3 && n3 > 0) {
            nArray = UpgradeStatMigration.reverseAll(n3, byArray);
        } else {
            int[] nArray5 = new int[1];
            nArray = nArray5;
            nArray5[0] = n3;
        }
        int[] nArray6 = nArray;
        if (bl2 && n2 > 0 && nArray4.length == 0 || bl3 && n3 > 0 && nArray6.length == 0) {
            return;
        }
        if (nArray4.length > 64 || nArray6.length > 64) {
            migrationResult.overflowed = true;
            return;
        }
        if (bl2) {
            for (n4 = 0; n4 < nArray4.length; ++n4) {
                UpgradeStatMigration.addPrimary(migrationResult, UpgradeStatMigration.applyCorrect(nArray4[n4], byArray));
            }
        }
        if (bl3) {
            for (n4 = 0; n4 < nArray6.length; ++n4) {
                UpgradeStatMigration.addSecondary(migrationResult, UpgradeStatMigration.applyCorrect(nArray6[n4], byArray));
            }
        }
    }

    private static void addPrimary(MigrationResult migrationResult, int n2) {
        if (!migrationResult.havePrimary) {
            migrationResult.primary = n2;
            migrationResult.havePrimary = true;
            migrationResult.primaryUnique = true;
        } else if (migrationResult.primary != n2) {
            migrationResult.primaryUnique = false;
        }
    }

    private static void addSecondary(MigrationResult migrationResult, int n2) {
        if (!migrationResult.haveSecondary) {
            migrationResult.secondary = n2;
            migrationResult.haveSecondary = true;
            migrationResult.secondaryUnique = true;
        } else if (migrationResult.secondary != n2) {
            migrationResult.secondaryUnique = false;
        }
    }

    private static int[] reverseAll(int n2, byte[] byArray) {
        int[] nArray = new int[64];
        int n3 = 1;
        nArray[0] = n2;
        for (int i = byArray.length - 1; i >= 0; --i) {
            int[] nArray2 = new int[64];
            int n4 = 0;
            for (int j = 0; j < n3; ++j) {
                int[] nArray3 = byArray[i] > 0 ? UpgradeStatMigration.prevPlus(nArray[j], 10) : UpgradeStatMigration.prevMinus(nArray[j], 11);
                for (int i2 = 0; i2 < nArray3.length; ++i2) {
                    int n5 = nArray3[i2];
                    boolean bl2 = false;
                    for (int i3 = 0; i3 < n4; ++i3) {
                        if (nArray2[i3] != n5) continue;
                        bl2 = true;
                        break;
                    }
                    if (bl2) continue;
                    if (n4 >= 64) {
                        return new int[0];
                    }
                    nArray2[n4++] = n5;
                }
            }
            if (n4 == 0) {
                return new int[0];
            }
            nArray = nArray2;
            n3 = n4;
        }
        int[] nArray4 = new int[n3];
        System.arraycopy(nArray, 0, nArray4, 0, n3);
        return nArray4;
    }

    private static int[] prevPlus(int n2, int n3) {
        int n4;
        int[] nArray = new int[16];
        int n5 = 0;
        if (n2 > 0 && UpgradeStatMigration.forwardPlusOld(n4 = n2 - 1, n3) == n2) {
            nArray[n5++] = n4;
        }
        for (n4 = 0; n4 <= 8; ++n4) {
            long l2 = (long)n3 * (long)n2 - (long)n4 * 0x100000000L;
            if (l2 <= 0L) continue;
            long l3 = l2 / (100L + (long)n3);
            for (long i = l3 - 4L; i <= l3 + 4L; ++i) {
                int n6;
                long l4;
                if (i < 1L || i > Integer.MAX_VALUE || (l4 = (long)n2 - i) < 0L || l4 > Integer.MAX_VALUE || UpgradeStatMigration.forwardPlusOld(n6 = (int)l4, n3) != n2) continue;
                boolean bl2 = false;
                for (int j = 0; j < n5; ++j) {
                    if (nArray[j] != n6) continue;
                    bl2 = true;
                    break;
                }
                if (bl2 || n5 >= nArray.length) continue;
                nArray[n5++] = n6;
            }
        }
        int[] nArray2 = new int[n5];
        System.arraycopy(nArray, 0, nArray2, 0, n5);
        return nArray2;
    }

    private static int[] prevMinus(int n2, int n3) {
        int n4;
        int[] nArray = new int[16];
        int n5 = 0;
        if (n2 < Integer.MAX_VALUE && UpgradeStatMigration.forwardMinusOld(n4 = n2 + 1, n3) == n2) {
            nArray[n5++] = n4;
        }
        long l2 = 100L - (long)n3;
        for (int i = 0; i <= 8; ++i) {
            long l3 = (long)n3 * (long)n2 - (long)i * 0x100000000L;
            if (l3 <= 0L) continue;
            long l4 = l3 / l2;
            for (long j = l4 - 4L; j <= l4 + 4L; ++j) {
                int n6;
                long l5;
                if (j < 1L || j > Integer.MAX_VALUE || (l5 = (long)n2 + j) < 0L || l5 > Integer.MAX_VALUE || UpgradeStatMigration.forwardMinusOld(n6 = (int)l5, n3) != n2) continue;
                boolean bl2 = false;
                for (int i2 = 0; i2 < n5; ++i2) {
                    if (nArray[i2] != n6) continue;
                    bl2 = true;
                    break;
                }
                if (bl2 || n5 >= nArray.length) continue;
                nArray[n5++] = n6;
            }
        }
        int[] nArray2 = new int[n5];
        System.arraycopy(nArray, 0, nArray2, 0, n5);
        return nArray2;
    }

    private static int oldDelta(int n2, int n3) {
        int n4 = n2 * n3;
        int n5 = n4 / 100;
        return n5 < 1 ? 1 : n5;
    }

    private static int forwardPlusOld(int n2, int n3) {
        return n2 + UpgradeStatMigration.oldDelta(n2, n3);
    }

    private static int forwardMinusOld(int n2, int n3) {
        return n2 - UpgradeStatMigration.oldDelta(n2, n3);
    }

    private static int applyCorrect(int n2, byte[] byArray) {
        long l2 = n2;
        for (int i = 0; i < byArray.length; ++i) {
            long l3;
            if (byArray[i] > 0) {
                l3 = l2 * 10L / 100L;
                if (l3 < 1L) {
                    l3 = 1L;
                }
                if ((l2 += l3) <= Integer.MAX_VALUE) continue;
                l2 = Integer.MAX_VALUE;
                continue;
            }
            l3 = l2 * 11L / 100L;
            if (l3 < 1L) {
                l3 = 1L;
            }
            if ((l2 -= l3) >= 0L) continue;
            l2 = 0L;
        }
        return (int)l2;
    }

    private static final class MigrationResult {
        boolean overflowed;
        boolean primaryUnique;
        boolean secondaryUnique;
        boolean havePrimary;
        boolean haveSecondary;
        int primary;
        int secondary;
        int sequenceCount;

        private MigrationResult() {
        }
    }
}

