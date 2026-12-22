/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.bE;
import a.c_0;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.Store;

public final class PorungaTnsm {
    private static boolean loaded;
    private static String loadedKey;
    private static long until;
    private static long discipleUntil;

    private PorungaTnsm() {
    }

    private static void ensure() {
        Object object;
        Object object2;
        if (PlayerScope.changed("porunga_tnsm_scope_v2")) {
            loaded = false;
            loadedKey = null;
            until = 0L;
            discipleUntil = 0L;
        }
        String string = PlayerScope.key("porunga_tnsm_v2");
        if (loaded && loadedKey != null && loadedKey.equals(string)) {
            return;
        }
        loaded = true;
        loadedKey = string;
        until = 0L;
        discipleUntil = 0L;
        try {
            int n2;
            object2 = Store.read(string);
            if (object2 != null && ((byte[])object2).length > 0 && (n2 = ((String)(object = new String((byte[])object2))).indexOf(124)) >= 0) {
                until = Long.parseLong(((String)object).substring(0, n2));
                discipleUntil = Long.parseLong(((String)object).substring(n2 + 1));
                return;
            }
        }
        catch (Throwable throwable) {
            until = 0L;
            discipleUntil = 0L;
        }
        try {
            object2 = PlayerScope.key("porunga_tnsm_v1");
            object = Store.read((String)object2);
            if (object != null && ((Object)object).length > 0) {
                until = Long.parseLong(new String((byte[])object));
            }
        }
        catch (Throwable throwable) {
            until = 0L;
        }
        PorungaTnsm.save();
    }

    private static void save() {
        if (loadedKey == null) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer(String.valueOf(until));
        stringBuffer.append('|');
        stringBuffer.append(String.valueOf(discipleUntil));
        Store.write(loadedKey, stringBuffer.toString().getBytes());
    }

    public static void start() {
        PorungaTnsm.ensure();
        until = ServerGameClock.nowMillis() + 1800000L;
        PorungaTnsm.save();
        PorungaTnsm.syncHud();
    }

    public static void startDisciple() {
        PorungaTnsm.ensure();
        discipleUntil = ServerGameClock.nowMillis() + 1800000L;
        PorungaTnsm.save();
        PorungaTnsm.syncHud();
    }

    public static long remainingMillis() {
        PorungaTnsm.ensure();
        long l2 = until - ServerGameClock.nowMillis();
        return l2 > 0L ? l2 : 0L;
    }

    public static long discipleRemainingMillis() {
        PorungaTnsm.ensure();
        long l2 = discipleUntil - ServerGameClock.nowMillis();
        return l2 > 0L ? l2 : 0L;
    }

    public static boolean active() {
        PorungaTnsm.ensure();
        if (until > ServerGameClock.nowMillis()) {
            return true;
        }
        if (until != 0L) {
            until = 0L;
            PorungaTnsm.save();
        }
        return false;
    }

    public static boolean discipleActive() {
        PorungaTnsm.ensure();
        if (discipleUntil > ServerGameClock.nowMillis()) {
            return true;
        }
        if (discipleUntil != 0L) {
            discipleUntil = 0L;
            PorungaTnsm.save();
        }
        return false;
    }

    private static long twice(long l2) {
        if (l2 <= 0L) {
            return l2;
        }
        if (l2 > 0x3FFFFFFFFFFFFFFFL) {
            return Long.MAX_VALUE;
        }
        return l2 * 2L;
    }

    public static long apply(long l2) {
        return PorungaTnsm.active() ? PorungaTnsm.twice(l2) : l2;
    }

    public static long applyDisciple(long l2) {
        return PorungaTnsm.discipleActive() ? PorungaTnsm.twice(l2) : l2;
    }

    private static void syncOne(int n2, long l2) {
        int n3;
        long l3 = l2 - ServerGameClock.nowMillis();
        bE bE2 = bE.a(n2);
        if (l3 <= 0L) {
            if (bE2 != null && c_0.var_java_util_Vector_a != null) {
                c_0.var_java_util_Vector_a.removeElement(bE2);
            }
            return;
        }
        long l4 = (l3 + 999L) / 1000L;
        int n4 = n3 = l4 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l4;
        if (bE2 == null) {
            if (c_0.var_java_util_Vector_a != null) {
                c_0.var_java_util_Vector_a.addElement(new bE((short)n2, n3));
            }
            return;
        }
        int n5 = bE2.tj * 60 + bE2.ti;
        if (Math.abs(n5 - n3) > 2) {
            bE2.c(n3, false);
        }
    }

    public static void syncHud() {
        PorungaTnsm.ensure();
        long l2 = ServerGameClock.nowMillis();
        boolean bl2 = false;
        if (until <= l2 && until != 0L) {
            until = 0L;
            bl2 = true;
        }
        if (discipleUntil <= l2 && discipleUntil != 0L) {
            discipleUntil = 0L;
            bl2 = true;
        }
        if (bl2) {
            PorungaTnsm.save();
        }
        PorungaTnsm.syncOne(2280, until);
        PorungaTnsm.syncOne(2281, discipleUntil);
    }
}

