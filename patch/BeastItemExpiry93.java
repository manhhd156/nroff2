/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.r_0;
import a.a.w_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import patch.BadgeActionRefresh;
import patch.GiftCodeClaimStore;
import patch.ServerGameClock;

public final class BeastItemExpiry93 {
    private static final int OPTION_DAYS = 93;
    private static final int MAGIC = 1480872083;
    private static final long DAY_MS = 86400000L;
    private static final long TICK_MS = 1500L;
    private static final Hashtable deadlines = new Hashtable();
    private static String storeKey;
    private static H previousPlayer;
    private static long lastTick;

    private BeastItemExpiry93() {
    }

    private static void restore(String string) {
        deadlines.clear();
        try {
            byte[] byArray = GiftCodeClaimStore.a(string);
            if (byArray == null || byArray.length < 8) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.readInt() != 1480872083) {
                dataInputStream.close();
                return;
            }
            int n2 = dataInputStream.readInt();
            if (n2 < 0 || n2 > 8192) {
                dataInputStream.close();
                return;
            }
            for (int i = 0; i < n2; ++i) {
                String string2 = dataInputStream.readUTF();
                long l2 = dataInputStream.readLong();
                if (l2 <= 0L) continue;
                deadlines.put(string2, new Long(l2));
            }
            dataInputStream.close();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void persist() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(1480872083);
            int n2 = deadlines.size();
            dataOutputStream.writeInt(n2);
            Enumeration enumeration = deadlines.keys();
            while (enumeration.hasMoreElements()) {
                String string = (String)enumeration.nextElement();
                Long l2 = (Long)deadlines.get(string);
                if (l2 == null) continue;
                dataOutputStream.writeUTF(string);
                dataOutputStream.writeLong(l2);
            }
            dataOutputStream.flush();
            GiftCodeClaimStore.a(storeKey, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int findDurationIndex(w_0 w_02) {
        if (w_02 == null || w_02.cG < 0 || w_02.xh <= 0 || w_02.cE == null || w_02.cF == null) {
            return -1;
        }
        int n2 = w_02.xk;
        if (n2 > 32) {
            n2 = 32;
        }
        if (n2 < 0) {
            return -1;
        }
        for (int i = 0; i < n2; ++i) {
            if (w_02.cE[i] != 93 || w_02.cF[i] < 1 || w_02.cF[i] > 36500) continue;
            return i;
        }
        return -1;
    }

    private static String itemKey(w_0 w_02) {
        long l2 = -3750763034362895579L;
        l2 = (l2 ^ (long)w_02.cG) * 1099511628211L;
        int n2 = w_02.xk;
        if (n2 > 32) {
            n2 = 32;
        }
        for (int i = 0; i < n2; ++i) {
            int n3 = w_02.cE[i];
            if (n3 == 93 || n3 < 0) continue;
            l2 = (l2 ^ (long)n3) * 1099511628211L;
            l2 = (l2 ^ (long)w_02.cF[i]) * 1099511628211L;
        }
        return Long.toHexString(l2);
    }

    private static int remainingDays(long l2, long l3) {
        if (l2 >= l3) {
            return 0;
        }
        long l4 = l3 - l2;
        long l5 = (l4 + 86400000L - 1L) / 86400000L;
        return (int)Math.min(36500L, l5);
    }

    private static int scan(w_0[] w_0Array, long l2) {
        int n2 = 0;
        if (w_0Array == null) {
            return n2;
        }
        for (int i = 0; i < w_0Array.length; ++i) {
            long l3;
            w_0 w_02 = w_0Array[i];
            int n3 = BeastItemExpiry93.findDurationIndex(w_02);
            if (n3 < 0) continue;
            String string = BeastItemExpiry93.itemKey(w_02);
            Long l4 = (Long)deadlines.get(string);
            if (l4 == null) {
                l3 = l2 + (long)w_02.cF[n3] * 86400000L;
                deadlines.put(string, new Long(l3));
                n2 |= 1;
            } else {
                l3 = l4;
            }
            int n4 = BeastItemExpiry93.remainingDays(l2, l3);
            if (n4 <= 0) {
                w_02.clear();
                n2 |= 2;
                continue;
            }
            if (w_02.cF[n3] == n4) continue;
            w_02.cF[n3] = n4;
            if (w_02.xi == 93) {
                w_02.xj = n4;
            }
            n2 |= 4;
        }
        return n2;
    }

    public static synchronized void tick() {
        try {
            H h;
            r_0 r_02 = r_0.a();
            H h2 = h = r_02 == null ? null : r_02.var_a_a_H_b;
            if (h == null) {
                previousPlayer = null;
                return;
            }
            long l2 = ServerGameClock.nowMillis();
            if (l2 < 946684800000L) {
                return;
            }
            String string = h.r == null ? "" : h.r;
            String string2 = "item_exp93_v1_" + string;
            if (h != previousPlayer || storeKey == null || !storeKey.equals(string2)) {
                storeKey = string2;
                previousPlayer = h;
                BeastItemExpiry93.restore(string2);
                lastTick = Long.MIN_VALUE;
            }
            if (lastTick != Long.MIN_VALUE && l2 >= lastTick && l2 - lastTick < 1500L) {
                return;
            }
            lastTick = l2;
            int n2 = BeastItemExpiry93.scan(h.b, l2);
            n2 |= BeastItemExpiry93.scan(h.c, l2);
            n2 |= BeastItemExpiry93.scan(h.d, l2);
            n2 |= BeastItemExpiry93.scan(h.e, l2);
            n2 |= BeastItemExpiry93.scan(h.f, l2);
            if (((n2 |= BeastItemExpiry93.scan(h.g, l2)) & 1) != 0) {
                BeastItemExpiry93.persist();
            }
            if ((n2 & 2) != 0) {
                BadgeActionRefresh.refreshNow();
                r_02.fL();
            } else if ((n2 & 4) != 0) {
                r_02.fL();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    static {
        lastTick = Long.MIN_VALUE;
    }
}

