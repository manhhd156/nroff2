/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.r_0;
import a.a.w_0;
import a.am;
import a.ba;
import a.bk_0;
import a.c_0;
import a.m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.DH23Chest;
import patch.FutureMilestoneSync;
import patch.OfflineTraining;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.Store;

public final class SatelliteSystem {
    private static final int MAX_SAT = 16;
    private static final int MAX_MOB = 96;
    private static final int RADIUS = 200;
    private static final long LIFE = 1800000L;
    private static final long REGEN_INTERVAL = 30000L;
    private static final int SAVE_VERSION = 2;
    private static final String SAVE_BASE = "satellite_state_v1";
    private static final String SAVE_SHORT = "satv2";
    private static final bk_0[] sats = new bk_0[16];
    private static final long[] ends = new long[16];
    private static final int[] maps = new int[16];
    private static final int[] types = new int[16];
    private static final int[] centerX = new int[16];
    private static final int[] centerY = new int[16];
    private static short nextId = (short)-20000;
    private static H owner;
    private static long lastKiHeal;
    private static long lastHpHeal;
    private static long lastPower;
    private static long lastPotential;
    private static boolean statInit;
    private static final m[] mobRefs;
    private static final long[] mobHp;
    private static final boolean[] provoked;
    private static int trackedMap;
    private static boolean wisdomPending;
    private static long wisdomPendingUntil;
    private static boolean loaded;
    private static String loadedKey;

    private SatelliteSystem() {
    }

    private static H runtimeOwner() {
        try {
            r_0 r_02 = r_0.a();
            return r_02 == null ? null : r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static String stateKey() {
        try {
            return PlayerScope.key(SAVE_SHORT);
        }
        catch (Throwable throwable) {
            return SAVE_SHORT;
        }
    }

    private static String legacyStateKey() {
        try {
            return PlayerScope.key(SAVE_BASE);
        }
        catch (Throwable throwable) {
            return SAVE_BASE;
        }
    }

    private static void removeRendered() {
        if (am.V == null) {
            return;
        }
        for (int i = 0; i < sats.length; ++i) {
            if (sats[i] == null || !am.V.contains(sats[i])) continue;
            am.V.a(sats[i]);
        }
    }

    private static void resetRuntime() {
        SatelliteSystem.removeRendered();
        for (int i = 0; i < sats.length; ++i) {
            SatelliteSystem.clearSlot(i);
        }
        SatelliteSystem.clearMobTracking();
        lastKiHeal = 0L;
        lastHpHeal = 0L;
        trackedMap = -1;
        owner = null;
        statInit = false;
    }

    private static void ensureLoaded() {
        Object object;
        String string = SatelliteSystem.stateKey();
        if (loaded && loadedKey != null && loadedKey.equals(string)) {
            H h = SatelliteSystem.runtimeOwner();
            if (h != null && h != owner) {
                SatelliteSystem.initStats(h);
            }
            return;
        }
        SatelliteSystem.resetRuntime();
        loaded = true;
        loadedKey = string;
        long l2 = ServerGameClock.nowMillis();
        try {
            object = Store.read(string);
            boolean bl2 = false;
            if (object == null || ((byte[])object).length == 0) {
                object = Store.read(SatelliteSystem.legacyStateKey());
                boolean bl3 = bl2 = object != null && ((byte[])object).length > 0;
            }
            if (object != null && ((byte[])object).length > 0) {
                int n2;
                int n3;
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream((byte[])object));
                int n4 = dataInputStream.readInt();
                if (n4 == 1 || n4 == 2) {
                    int n5 = dataInputStream.readInt();
                    if (n5 < 0) {
                        n5 = 0;
                    }
                    if (n5 > 16) {
                        n5 = 16;
                    }
                    for (int i = 0; i < n5; ++i) {
                        bk_0 bk_02;
                        n3 = dataInputStream.readInt();
                        n2 = dataInputStream.readInt();
                        int n6 = dataInputStream.readInt();
                        int n7 = dataInputStream.readInt();
                        long l3 = dataInputStream.readLong();
                        if (n3 < 342 || n3 > 345 || l3 <= l2) continue;
                        int n8 = SatelliteSystem.freeSlotNoSave();
                        short s = nextId;
                        if ((nextId = (short)(nextId - 1)) < -32000) {
                            nextId = (short)-20000;
                        }
                        SatelliteSystem.sats[n8] = bk_02 = new bk_0(-2, s, (short)n3, n6, n7, 200);
                        SatelliteSystem.ends[n8] = l3;
                        SatelliteSystem.maps[n8] = n2;
                        SatelliteSystem.types[n8] = n3;
                        SatelliteSystem.centerX[n8] = n6;
                        SatelliteSystem.centerY[n8] = n7;
                        if (am.V == null || n2 != ba.pU) continue;
                        am.V.b(bk_02);
                    }
                }
                if (bl2) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                        dataOutputStream.writeInt(2);
                        n3 = 0;
                        for (n2 = 0; n2 < sats.length; ++n2) {
                            if (sats[n2] == null || ends[n2] <= l2) continue;
                            ++n3;
                        }
                        dataOutputStream.writeInt(n3);
                        for (n2 = 0; n2 < sats.length; ++n2) {
                            if (sats[n2] == null || ends[n2] <= l2) continue;
                            dataOutputStream.writeInt(types[n2]);
                            dataOutputStream.writeInt(maps[n2]);
                            dataOutputStream.writeInt(centerX[n2]);
                            dataOutputStream.writeInt(centerY[n2]);
                            dataOutputStream.writeLong(ends[n2]);
                        }
                        dataOutputStream.flush();
                        Store.write(string, byteArrayOutputStream.toByteArray());
                    }
                    catch (Throwable throwable) {}
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if ((object = (Object)SatelliteSystem.runtimeOwner()) != null) {
            SatelliteSystem.initStats((H)object);
        }
    }

    public static void save() {
        SatelliteSystem.ensureLoaded();
        if (loadedKey == null) {
            return;
        }
        long l2 = ServerGameClock.nowMillis();
        try {
            int n2;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(2);
            int n3 = 0;
            for (n2 = 0; n2 < sats.length; ++n2) {
                if (sats[n2] == null || ends[n2] <= l2) continue;
                ++n3;
            }
            dataOutputStream.writeInt(n3);
            for (n2 = 0; n2 < sats.length; ++n2) {
                if (sats[n2] == null || ends[n2] <= l2) continue;
                dataOutputStream.writeInt(types[n2]);
                dataOutputStream.writeInt(maps[n2]);
                dataOutputStream.writeInt(centerX[n2]);
                dataOutputStream.writeInt(centerY[n2]);
                dataOutputStream.writeLong(ends[n2]);
            }
            dataOutputStream.flush();
            Store.write(loadedKey, byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean use(H h, w_0 w_02) {
        int n2;
        if (h == null || w_02 == null) {
            return false;
        }
        int n3 = w_02.cG;
        if (n3 < 342 || n3 > 345) {
            return false;
        }
        SatelliteSystem.ensureLoaded();
        SatelliteSystem.cleanup();
        int n4 = ba.pU;
        long l2 = ServerGameClock.nowMillis();
        int n5 = 0;
        for (n2 = 0; n2 < sats.length; ++n2) {
            if (sats[n2] == null || maps[n2] != n4 || ends[n2] <= l2 || ++n5 < 3) continue;
            e_0.B("T\u1ed1i \u0111a 3 v\u1ec7 tinh trong c\u00f9ng 1 b\u1ea3n \u0111\u1ed3");
            return true;
        }
        n2 = SatelliteSystem.freeSlot();
        short s = nextId;
        if ((nextId = (short)(nextId - 1)) < -32000) {
            nextId = (short)-20000;
        }
        bk_0 bk_02 = new bk_0(-2, s, (short)n3, h.cp, h.cq, 200);
        if (am.V != null) {
            am.V.b(bk_02);
        }
        SatelliteSystem.sats[n2] = bk_02;
        SatelliteSystem.ends[n2] = l2 + 1800000L;
        SatelliteSystem.maps[n2] = n4;
        SatelliteSystem.types[n2] = n3;
        SatelliteSystem.centerX[n2] = h.cp;
        SatelliteSystem.centerY[n2] = h.cq;
        owner = h;
        if (n3 == 342) {
            lastKiHeal = l2;
        }
        if (n3 == 345) {
            lastHpHeal = l2;
        }
        SatelliteSystem.initStats(h);
        --w_02.xh;
        if (w_02.xh <= 0) {
            w_02.clear();
        }
        SatelliteSystem.save();
        DH23Chest.saveAndRefresh(h);
        e_0.B("\u0110\u00e3 tri\u1ec3n khai v\u1ec7 tinh. Hi\u1ec7u l\u1ef1c 30 ph\u00fat trong ph\u1ea1m vi qu\u1ef9 \u0111\u1ea1o.");
        return true;
    }

    public static void tick(bk_0 bk_02) {
        if (bk_02 == null) {
            return;
        }
        SatelliteSystem.ensureLoaded();
        long l2 = ServerGameClock.nowMillis();
        for (int i = 0; i < sats.length; ++i) {
            if (sats[i] != bk_02) continue;
            if (ends[i] > 0L && l2 >= ends[i]) {
                if (am.V != null) {
                    am.V.a(bk_02);
                }
                SatelliteSystem.clearSlot(i);
                SatelliteSystem.save();
            }
            return;
        }
    }

    public static void globalTick() {
        int n2;
        long l2;
        long l3;
        c_0 c_02;
        Object object;
        OfflineTraining.tick();
        FutureMilestoneSync.tick();
        SatelliteSystem.ensureLoaded();
        long l4 = ServerGameClock.nowMillis();
        int n3 = ba.pU;
        boolean bl2 = false;
        for (int i = 0; i < sats.length; ++i) {
            object = sats[i];
            if (object == null) continue;
            if (ends[i] > 0L && l4 >= ends[i]) {
                if (am.V != null) {
                    am.V.a(object);
                }
                SatelliteSystem.clearSlot(i);
                bl2 = true;
                continue;
            }
            if (am.V == null) continue;
            if (maps[i] == n3) {
                if (am.V.contains(object)) continue;
                am.V.b(object);
                continue;
            }
            if (!am.V.contains(object)) continue;
            am.V.a(object);
        }
        if (bl2) {
            SatelliteSystem.save();
        }
        if ((c_02 = c_0.a_c_0_a()) == null) {
            return;
        }
        object = SatelliteSystem.runtimeOwner();
        if (object != null && object != owner) {
            SatelliteSystem.initStats((H)object);
        }
        boolean bl3 = SatelliteSystem.inRange(342, c_02.var_int_p, c_02.var_int_q);
        boolean bl4 = SatelliteSystem.inRange(343, c_02.var_int_p, c_02.var_int_q);
        boolean bl5 = SatelliteSystem.inRange(344, c_02.var_int_p, c_02.var_int_q);
        boolean bl6 = SatelliteSystem.inRange(345, c_02.var_int_p, c_02.var_int_q);
        if (bl3) {
            if (lastKiHeal == 0L) {
                lastKiHeal = l4;
            }
            if (l4 - lastKiHeal >= 30000L) {
                l3 = c_02.var_long_e / 20L;
                if (l3 < 1L) {
                    l3 = 1L;
                }
                if ((l2 = c_02.var_long_b + l3) > c_02.var_long_e) {
                    l2 = c_02.var_long_e;
                }
                c_02.var_long_b = l2;
                lastKiHeal = l4;
            }
        } else {
            lastKiHeal = l4;
        }
        if (bl6) {
            if (lastHpHeal == 0L) {
                lastHpHeal = l4;
            }
            if (l4 - lastHpHeal >= 30000L) {
                l3 = c_02.var_long_d / 20L;
                if (l3 < 1L) {
                    l3 = 1L;
                }
                if ((l2 = c_02.var_long_c + l3) > c_02.var_long_d) {
                    l2 = c_02.var_long_d;
                }
                c_02.var_long_c = l2;
                lastHpHeal = l4;
            }
        } else {
            lastHpHeal = l4;
        }
        if (trackedMap != n3) {
            SatelliteSystem.clearMobTracking();
            trackedMap = n3;
        }
        boolean bl7 = false;
        if (am.var_a_O_X != null) {
            int n4 = am.var_a_O_X.size();
            for (int i = 0; i < n4; ++i) {
                boolean bl8;
                Object e2 = am.var_a_O_X.elementAt(i);
                if (!(e2 instanceof m)) continue;
                m m2 = (m)e2;
                n2 = SatelliteSystem.mobSlot(m2);
                long l5 = mobHp[n2];
                boolean bl9 = bl8 = l5 >= 0L && m2.var_long_B < l5;
                if (bl4 && bl8 && l5 > 0L && SatelliteSystem.inRange(343, m2.cp, m2.cq)) {
                    bl7 = true;
                    wisdomPending = true;
                    wisdomPendingUntil = l4 + 1200L;
                }
                if (bl5 && SatelliteSystem.inRange(344, m2.cp, m2.cq)) {
                    if (bl8 || m2.var_long_C > 0L && m2.var_long_B > 0L && m2.var_long_B < m2.var_long_C) {
                        SatelliteSystem.provoked[n2] = true;
                    }
                    if (m2.var_a_c_0_f == c_02 && !provoked[n2]) {
                        m2.c(c_02);
                    }
                }
                SatelliteSystem.mobHp[n2] = m2.var_long_B;
                if (m2.var_long_B > 0L) continue;
                SatelliteSystem.provoked[n2] = false;
            }
        }
        if (owner != null) {
            if (!statInit) {
                SatelliteSystem.initStats(owner);
            }
            long l6 = SatelliteSystem.owner.bT - lastPower;
            long l7 = SatelliteSystem.owner.bU - lastPotential;
            int n5 = n2 = bl4 && (bl7 || wisdomPending && l4 <= wisdomPendingUntil) ? 1 : 0;
            if (n2 != 0 && (l6 > 0L || l7 > 0L)) {
                if (l6 > 0L) {
                    SatelliteSystem.owner.bT += l6 / 5L;
                }
                if (l7 > 0L) {
                    SatelliteSystem.owner.bU += l7 / 5L;
                }
                wisdomPending = false;
            } else if (wisdomPending && l4 > wisdomPendingUntil) {
                wisdomPending = false;
            }
            lastPower = SatelliteSystem.owner.bT;
            lastPotential = SatelliteSystem.owner.bU;
        }
    }

    public static long reduceIncoming(c_0 c_02, long l2) {
        SatelliteSystem.ensureLoaded();
        if (l2 <= 0L || c_02 == null) {
            return l2;
        }
        c_0 c_03 = c_0.a_c_0_a();
        if (c_02 != c_03) {
            return l2;
        }
        if (!SatelliteSystem.inRange(344, c_03.var_int_p, c_03.var_int_q)) {
            return l2;
        }
        if (!SatelliteSystem.hasProvokedAttacker(c_03)) {
            return l2;
        }
        return l2 - l2 / 5L;
    }

    public static boolean allowMobTarget(m m2, c_0 c_02) {
        SatelliteSystem.ensureLoaded();
        if (m2 == null || c_02 == null) {
            return true;
        }
        c_0 c_03 = c_0.a_c_0_a();
        if (c_02 != c_03) {
            return true;
        }
        if (!SatelliteSystem.inRange(344, c_03.var_int_p, c_03.var_int_q)) {
            return true;
        }
        if (!SatelliteSystem.inRange(344, m2.cp, m2.cq)) {
            return true;
        }
        if (m2.var_long_C > 0L && m2.var_long_B > 0L && m2.var_long_B < m2.var_long_C) {
            return true;
        }
        for (int i = 0; i < mobRefs.length; ++i) {
            if (mobRefs[i] != m2 || !provoked[i]) continue;
            return true;
        }
        return false;
    }

    private static boolean hasProvokedAttacker(c_0 c_02) {
        for (int i = 0; i < mobRefs.length; ++i) {
            boolean bl2;
            m m2 = mobRefs[i];
            if (m2 == null || m2.var_long_B <= 0L) continue;
            boolean bl3 = bl2 = provoked[i] || m2.var_long_C > 0L && m2.var_long_B < m2.var_long_C;
            if (!bl2 || m2.var_a_c_0_f != c_02 || !SatelliteSystem.inRange(344, m2.cp, m2.cq)) continue;
            return true;
        }
        return false;
    }

    private static void initStats(H h) {
        owner = h;
        if (h != null) {
            lastPower = h.bT;
            lastPotential = h.bU;
            statInit = true;
        } else {
            lastPower = 0L;
            lastPotential = 0L;
            statInit = false;
        }
    }

    private static boolean inRange(int n2, int n3, int n4) {
        long l2 = ServerGameClock.nowMillis();
        int n5 = ba.pU;
        for (int i = 0; i < sats.length; ++i) {
            long l3;
            long l4;
            if (sats[i] == null || types[i] != n2 || maps[i] != n5 || ends[i] <= l2 || (l4 = (long)n3 - (long)centerX[i]) * l4 + (l3 = (long)n4 - (long)centerY[i]) * l3 > 40000L) continue;
            return true;
        }
        return false;
    }

    private static int mobSlot(m m2) {
        int n2 = -1;
        for (int i = 0; i < mobRefs.length; ++i) {
            if (mobRefs[i] == m2) {
                return i;
            }
            if (n2 >= 0 || mobRefs[i] != null) continue;
            n2 = i;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        SatelliteSystem.mobRefs[n2] = m2;
        SatelliteSystem.mobHp[n2] = m2.var_long_B;
        SatelliteSystem.provoked[n2] = false;
        return n2;
    }

    private static void clearMobTracking() {
        for (int i = 0; i < mobRefs.length; ++i) {
            SatelliteSystem.mobRefs[i] = null;
            SatelliteSystem.mobHp[i] = -1L;
            SatelliteSystem.provoked[i] = false;
        }
        wisdomPending = false;
    }

    private static void cleanup() {
        long l2 = ServerGameClock.nowMillis();
        boolean bl2 = false;
        for (int i = 0; i < sats.length; ++i) {
            if (sats[i] == null || l2 < ends[i]) continue;
            if (am.V != null) {
                am.V.a(sats[i]);
            }
            SatelliteSystem.clearSlot(i);
            bl2 = true;
        }
        if (bl2) {
            SatelliteSystem.save();
        }
    }

    private static int freeSlotNoSave() {
        for (int i = 0; i < sats.length; ++i) {
            if (sats[i] != null) continue;
            return i;
        }
        if (am.V != null) {
            am.V.a(sats[0]);
        }
        SatelliteSystem.clearSlot(0);
        return 0;
    }

    private static int freeSlot() {
        return SatelliteSystem.freeSlotNoSave();
    }

    private static void clearSlot(int n2) {
        SatelliteSystem.sats[n2] = null;
        SatelliteSystem.ends[n2] = 0L;
        SatelliteSystem.maps[n2] = -1;
        SatelliteSystem.types[n2] = 0;
        SatelliteSystem.centerX[n2] = 0;
        SatelliteSystem.centerY[n2] = 0;
    }

    static {
        mobRefs = new m[96];
        mobHp = new long[96];
        provoked = new boolean[96];
        trackedMap = -1;
    }

    public static void accountReset() {
        byte[] byArray = new byte[8];
        byArray[3] = 2;
        Store.write(SatelliteSystem.stateKey(), byArray);
        SatelliteSystem.resetRuntime();
        loaded = false;
        loadedKey = null;
        owner = null;
    }
}

