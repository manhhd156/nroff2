/*
 * Decompiled with CFR 0.152.
 */
package patch;

import java.lang.reflect.Field;
import patch.BeastCollectionBackAura;
import patch.BeastCollectionFootAura;
import patch.CaptainCollectionAura;
import patch.CollectionCardBonus;
import patch.CollectionScopeReset;
import patch.CollectionSpecialRenderer;
import patch.PlayerScope;
import patch.RoseCollectionAuraMux;

public final class CollectionRuntimeGuard {
    private static String playerScope;
    private static boolean boundReady;
    private static long nextBindAttempt;
    private static final String[] BIND_FIELDS;
    private static final String[] CAPTAIN_FIELDS;
    private static final String[] ROSE_FIELDS;
    private static final String[] BEAST_BACK;
    private static final String[] BEAST_FOOT;
    private static long nextCaptain;
    private static long nextRose;
    private static long nextBeastBack;
    private static long nextBeastFoot;
    private static boolean captainReady;
    private static boolean roseReady;
    private static boolean beastBackReady;
    private static boolean beastFootReady;
    private static boolean roseIdleReady;
    private static long nextRoseIdle;
    private static final String[] ROSE_IDLE_FIELDS;

    private CollectionRuntimeGuard() {
    }

    private static Object readField(Class clazz, String string) {
        try {
            Field field = clazz.getDeclaredField(string);
            field.setAccessible(true);
            return field.get(null);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean present(Class clazz, String[] stringArray) {
        for (int i = 0; i < stringArray.length; ++i) {
            if (CollectionRuntimeGuard.readField(clazz, stringArray[i]) != null) continue;
            return false;
        }
        return true;
    }

    private static long now() {
        try {
            return System.currentTimeMillis();
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    public static synchronized boolean skipBoundInit() {
        String string;
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            return true;
        }
        if (string == null || "none".equals(string) || "noname".equals(string)) {
            return true;
        }
        if (!string.equals(playerScope)) {
            try {
                CollectionScopeReset.resetCollectorStatics();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            playerScope = string;
            boundReady = false;
            nextBindAttempt = 0L;
        }
        if (boundReady) {
            return true;
        }
        long l2 = CollectionRuntimeGuard.now();
        if (nextBindAttempt != 0L && l2 >= 0L && l2 < nextBindAttempt) {
            return true;
        }
        if (CollectionRuntimeGuard.present(CollectionCardBonus.class, BIND_FIELDS)) {
            boundReady = true;
            return true;
        }
        nextBindAttempt = l2 + 2000L;
        return false;
    }

    private static boolean skipImage(Class clazz, String[] stringArray, int n2) {
        long l2;
        switch (n2) {
            case 0: {
                if (!captainReady) break;
                return true;
            }
            case 1: {
                if (!roseReady) break;
                return true;
            }
            case 2: {
                if (!beastBackReady) break;
                return true;
            }
            default: {
                if (!beastFootReady) break;
                return true;
            }
        }
        if (CollectionRuntimeGuard.present(clazz, stringArray)) {
            switch (n2) {
                case 0: {
                    captainReady = true;
                    break;
                }
                case 1: {
                    roseReady = true;
                    break;
                }
                case 2: {
                    beastBackReady = true;
                    break;
                }
                default: {
                    beastFootReady = true;
                }
            }
            return true;
        }
        long l3 = CollectionRuntimeGuard.now();
        switch (n2) {
            case 0: {
                l2 = nextCaptain;
                break;
            }
            case 1: {
                l2 = nextRose;
                break;
            }
            case 2: {
                l2 = nextBeastBack;
                break;
            }
            default: {
                l2 = nextBeastFoot;
            }
        }
        if (l2 != 0L && l3 >= 0L && l3 < l2) {
            return true;
        }
        long l4 = l3 + 3000L;
        switch (n2) {
            case 0: {
                nextCaptain = l4;
                break;
            }
            case 1: {
                nextRose = l4;
                break;
            }
            case 2: {
                nextBeastBack = l4;
                break;
            }
            default: {
                nextBeastFoot = l4;
            }
        }
        return false;
    }

    public static synchronized boolean skipCaptainImage() {
        return CollectionRuntimeGuard.skipImage(CaptainCollectionAura.class, CAPTAIN_FIELDS, 0);
    }

    public static synchronized boolean skipRoseImage() {
        return CollectionRuntimeGuard.skipImage(RoseCollectionAuraMux.class, ROSE_FIELDS, 1);
    }

    public static synchronized boolean skipBeastBackImage() {
        return CollectionRuntimeGuard.skipImage(BeastCollectionBackAura.class, BEAST_BACK, 2);
    }

    public static synchronized boolean skipBeastFootImage() {
        return CollectionRuntimeGuard.skipImage(BeastCollectionFootAura.class, BEAST_FOOT, 3);
    }

    public static synchronized boolean skipRoseIdleImage() {
        if (roseIdleReady) {
            return true;
        }
        if (CollectionRuntimeGuard.present(CollectionSpecialRenderer.class, ROSE_IDLE_FIELDS)) {
            roseIdleReady = true;
            return true;
        }
        long l2 = CollectionRuntimeGuard.now();
        if (nextRoseIdle != 0L && l2 >= 0L && l2 < nextRoseIdle) {
            return true;
        }
        nextRoseIdle = l2 + 3000L;
        return false;
    }

    static {
        BIND_FIELDS = new String[]{"ensureLoaded", "equippedField", "statsManagerGet", "statsManagerPlayer", "recalcMethod", "stMaxHp", "stMaxKi", "stDamage", "stArmor", "stCrit", "stReduce", "stHpRegen30", "stKiRegen30", "stSpeed"};
        CAPTAIN_FIELDS = new String[]{"captainBack", "captainFoot", "porungaBack", "oozaruLv1Back", "oozaruLv2Back", "oozaruLv2Foot", "oozaruLv3Back", "oozaruLv3Foot"};
        ROSE_FIELDS = new String[]{"roseBack", "roseFoot"};
        BEAST_BACK = new String[]{"back"};
        BEAST_FOOT = new String[]{"aura"};
        ROSE_IDLE_FIELDS = new String[]{"roseIdle"};
    }
}

