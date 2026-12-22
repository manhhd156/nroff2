/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.H;
import a.a.e_0;
import a.a.r_0;
import a.a.w_0;
import a.am;
import a.bE;
import a.bv_0;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import patch.DiscipleCapBoost;
import patch.DiscipleCapGuard;
import patch.KaioLimitMenu;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.Store;

public final class PowerLimit {
    private static final long TIMER = 9000000L;
    private static final long NEAR = 200000L;
    private static final long GOLD = 500000000L;
    private static final long KING_SHOW = 17000000000L;
    private static final int SAVE_MAGIC = 1347180082;
    private static final int SAVE_BYTES = 23;
    private static final long[] CAPS = new long[]{17999999999L, 19999999999L, 24999999999L, 29999999999L, 39999999999L, 50010000000L, 60010000000L, 70010000000L, 80010000000L, 100000000000L, 120000000000L, 160000000000L, 200000000000L};
    private static String loadedFor;
    private static int selfLevel;
    private static int discipleLevel;
    private static long selfEnd;
    private static long discipleEnd;
    private static boolean pendingSave;
    private static String pendingName;
    private static int pendingSelfLevel;
    private static int pendingDiscipleLevel;
    private static long pendingSelfEnd;
    private static long pendingDiscipleEnd;
    private static bE selfHud;
    private static bE discipleHud;
    private static long lastHudSecond;
    private static boolean ticking;
    private static final bv_0[] kingRefs;
    private static final int[] kingX;
    private static final int[] kingY;
    private static final int[] HPKI;
    private static final int[] DAME;
    private static final int[] ARMOR;
    private static final int[] CRIT;

    private PowerLimit() {
    }

    public static boolean kingVisible(H h) {
        return h != null && h.bT >= 17000000000L;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean onNpcSelect(int n2, int n3, int n4) {
        int n5;
        if (n2 == 43) {
            return false;
        }
        H h = PowerLimit.player();
        if (h == null) {
            return false;
        }
        DiscipleCapBoost.sync(h);
        if (n2 == 42) {
            int n6;
            if (!PowerLimit.kingVisible(h)) {
                return true;
            }
            if (n4 == 4) return true;
            if (n4 < 0 || n4 > 3) return false;
            int n7 = n6 = n4 >= 2 ? discipleLevel : selfLevel;
            if (n6 >= 7) {
                PowerLimit.msg("T\u1eeb b\u1eadc 8 tr\u1edf \u0111i h\u00e3y \u0111\u1ebfn T\u1ed5 S\u01b0 Kaio");
                return true;
            }
            if (n4 == 0) {
                PowerLimit.start(false);
                return true;
            }
            if (n4 == 1) {
                PowerLimit.instant(false);
                return true;
            }
            if (n4 == 2) {
                PowerLimit.start(true);
                return true;
            }
            PowerLimit.instant(true);
            return true;
        }
        if (n2 != 43 || !PowerLimit.kaioMenuActive(h)) return false;
        if (n4 == 6) return true;
        if (n4 < 2 || n4 > 5) return false;
        int n8 = n5 = n4 >= 4 ? discipleLevel : selfLevel;
        if (n5 < 7) {
            PowerLimit.msg("B\u1eadc n\u00e0y do Qu\u1ed1c V\u01b0\u01a1ng x\u1eed l\u00fd");
            return true;
        }
        if (n4 == 2) {
            PowerLimit.start(false);
            return true;
        }
        if (n4 == 3) {
            PowerLimit.instant(false);
            return true;
        }
        if (n4 == 4) {
            PowerLimit.start(true);
            return true;
        }
        PowerLimit.instant(true);
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void tick() {
        if (ticking) {
            return;
        }
        ticking = true;
        try {
            H h = PowerLimit.player();
            if (h == null) {
                PowerLimit.clearHud();
                return;
            }
            DiscipleCapBoost.sync(h);
            long l2 = ServerGameClock.nowMillis();
            boolean bl2 = false;
            if (selfEnd > 0L && l2 >= selfEnd) {
                selfEnd = 0L;
                if (selfLevel < CAPS.length - 1) {
                    ++selfLevel;
                    e_0.B("Gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh c\u1ee7a b\u1ea1n \u0111\u00e3 \u0111\u01b0\u1ee3c t\u0103ng l\u00ean 1 b\u1eadc");
                }
                bl2 = true;
            }
            if (discipleEnd > 0L && l2 >= discipleEnd) {
                discipleEnd = 0L;
                if (discipleLevel < CAPS.length - 1) {
                    ++discipleLevel;
                    e_0.B("Gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh c\u1ee7a \u0111\u1ec7 t\u1eed \u0111\u00e3 \u0111\u01b0\u1ee3c t\u0103ng l\u00ean 1 b\u1eadc");
                }
                bl2 = true;
            }
            if (PowerLimit.clamp(h)) {
                bl2 = true;
            }
            PowerLimit.updateKing(h);
            PowerLimit.updateHud(l2);
            if (bl2) {
                PowerLimit.save(h);
            }
        }
        catch (Throwable throwable) {
        }
        finally {
            ticking = false;
        }
    }

    public static void accountReset() {
        try {
            if (loadedFor != null) {
                Store.write(PowerLimit.keyFor(loadedFor), new byte[0]);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        loadedFor = null;
        discipleLevel = 0;
        selfLevel = 0;
        discipleEnd = 0L;
        selfEnd = 0L;
        PowerLimit.clearHud();
        for (int i = 0; i < kingRefs.length; ++i) {
            PowerLimit.kingRefs[i] = null;
        }
    }

    public static void writePlayerSave(Object object, DataOutputStream dataOutputStream) {
        if (dataOutputStream == null) {
            return;
        }
        try {
            String string;
            int n2 = 0;
            int n3 = 0;
            long l2 = 0L;
            long l3 = 0L;
            H h = object instanceof H ? (H)object : null;
            String string2 = string = h == null ? null : h.r;
            if (pendingSave && PowerLimit.sameName(string, pendingName)) {
                n2 = pendingSelfLevel;
                n3 = pendingDiscipleLevel;
                l2 = pendingSelfEnd;
                l3 = pendingDiscipleEnd;
            } else {
                H h2 = PowerLimit.player();
                if (h2 != null && h != null && (h2 == h || PowerLimit.sameName(h2.r, string)) && loadedFor != null) {
                    n2 = selfLevel;
                    n3 = discipleLevel;
                    l2 = selfEnd;
                    l3 = discipleEnd;
                } else if (h != null) {
                    n2 = PowerLimit.levelFor(Math.max(h.bT, h.bU));
                    n3 = PowerLimit.levelFor(Math.max(h.cj, h.ck));
                }
            }
            if (n2 < 0 || n2 >= CAPS.length) {
                n2 = 0;
            }
            if (n3 < 0 || n3 >= CAPS.length) {
                n3 = 0;
            }
            dataOutputStream.writeInt(1347180082);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeByte(n2);
            dataOutputStream.writeByte(n3);
            dataOutputStream.writeLong(l2);
            dataOutputStream.writeLong(l3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void readPlayerSave(Object object, DataInputStream dataInputStream) {
        pendingSave = false;
        pendingName = null;
        loadedFor = null;
        try {
            if (!(object instanceof H) || dataInputStream == null || dataInputStream.available() < 23) {
                return;
            }
            int n2 = dataInputStream.readInt();
            if (n2 != 1347180082) {
                return;
            }
            int n3 = dataInputStream.readUnsignedByte();
            if (n3 != 1) {
                return;
            }
            int n4 = dataInputStream.readUnsignedByte();
            int n5 = dataInputStream.readUnsignedByte();
            long l2 = dataInputStream.readLong();
            long l3 = dataInputStream.readLong();
            if (n4 < 0 || n4 >= CAPS.length || n5 < 0 || n5 >= CAPS.length) {
                return;
            }
            H h = (H)object;
            pendingSave = true;
            pendingName = h.r;
            pendingSelfLevel = n4;
            pendingDiscipleLevel = n5;
            pendingSelfEnd = l2;
            pendingDiscipleEnd = l3;
        }
        catch (Throwable throwable) {
            pendingSave = false;
            pendingName = null;
        }
    }

    public static long selfCap() {
        H h = PowerLimit.player();
        if (h == null) {
            return CAPS[0];
        }
        DiscipleCapBoost.sync(h);
        return CAPS[selfLevel];
    }

    public static long discipleCap() {
        H h = PowerLimit.player();
        if (h == null) {
            return CAPS[0];
        }
        DiscipleCapBoost.sync(h);
        return CAPS[discipleLevel];
    }

    public static void start(boolean bl2) {
        long l2;
        int n2;
        H h = PowerLimit.player();
        if (h == null) {
            return;
        }
        DiscipleCapBoost.sync(h);
        if (bl2 && !h.gN) {
            PowerLimit.msg("B\u1ea1n ch\u01b0a c\u00f3 \u0111\u1ec7 t\u1eed");
            return;
        }
        int n3 = n2 = bl2 ? discipleLevel : selfLevel;
        if (n2 >= CAPS.length - 1) {
            PowerLimit.msg("S\u1ee9c m\u1ea1nh \u0111\u00e3 \u0111\u1ea1t gi\u1edbi h\u1ea1n t\u1ed1i \u0111a");
            return;
        }
        if (!PowerLimit.tierOK(h, bl2, n2)) {
            return;
        }
        long l3 = l2 = bl2 ? discipleEnd : selfEnd;
        if (l2 > ServerGameClock.nowMillis()) {
            PowerLimit.msg("Ti\u1ebfn tr\u00ecnh m\u1edf gi\u1edbi h\u1ea1n \u0111ang \u0111\u01b0\u1ee3c th\u1ef1c hi\u1ec7n");
            return;
        }
        long l4 = bl2 ? h.cj : h.bT;
        long l5 = CAPS[n2];
        long l6 = l5 - 200000L;
        if (l6 < 0L) {
            l6 = 0L;
        }
        if (l4 < l6) {
            PowerLimit.msg("Ch\u01b0a \u0111\u1ee7 s\u1ee9c m\u1ea1nh. C\u1ea7n \u0111\u1ea1t \u00edt nh\u1ea5t " + l6 + " \u0111\u1ec3 b\u1eaft \u0111\u1ea7u m\u1edf gi\u1edbi h\u1ea1n");
            return;
        }
        long l7 = ServerGameClock.nowMillis() + 9000000L;
        if (bl2) {
            discipleEnd = l7;
        } else {
            selfEnd = l7;
        }
        PowerLimit.save(h);
        PowerLimit.updateHud(ServerGameClock.nowMillis());
        PowerLimit.msg(bl2 ? "\u0110\u00e3 b\u1eaft \u0111\u1ea7u m\u1edf gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh \u0111\u1ec7 t\u1eed trong 2 gi\u1edd 30 ph\u00fat" : "\u0110\u00e3 b\u1eaft \u0111\u1ea7u m\u1edf gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh trong 2 gi\u1edd 30 ph\u00fat");
    }

    public static void instant(boolean bl2) {
        int n2;
        H h = PowerLimit.player();
        if (h == null) {
            return;
        }
        DiscipleCapBoost.sync(h);
        if (bl2 && !h.gN) {
            PowerLimit.msg("B\u1ea1n ch\u01b0a c\u00f3 \u0111\u1ec7 t\u1eed");
            return;
        }
        int n3 = n2 = bl2 ? discipleLevel : selfLevel;
        if (n2 >= CAPS.length - 1) {
            PowerLimit.msg("S\u1ee9c m\u1ea1nh \u0111\u00e3 \u0111\u1ea1t gi\u1edbi h\u1ea1n t\u1ed1i \u0111a");
            return;
        }
        if (!PowerLimit.tierOK(h, bl2, n2)) {
            return;
        }
        if (h.bS < 500000000L) {
            PowerLimit.msg("C\u1ea7n 500 tri\u1ec7u v\u00e0ng \u0111\u1ec3 m\u1edf gi\u1edbi h\u1ea1n ngay");
            return;
        }
        h.bS -= 500000000L;
        if (bl2) {
            ++discipleLevel;
            discipleEnd = 0L;
        } else {
            ++selfLevel;
            selfEnd = 0L;
        }
        PowerLimit.syncGold(h);
        PowerLimit.save(h);
        PowerLimit.updateHud(ServerGameClock.nowMillis());
        PowerLimit.msg(bl2 ? "Gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh c\u1ee7a \u0111\u1ec7 t\u1eed \u0111\u00e3 \u0111\u01b0\u1ee3c t\u0103ng l\u00ean 1 b\u1eadc" : "Gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh c\u1ee7a b\u1ea1n \u0111\u00e3 \u0111\u01b0\u1ee3c t\u0103ng l\u00ean 1 b\u1eadc");
    }

    private static boolean clamp(H h) {
        c_0 c_02;
        boolean bl2 = false;
        long l2 = CAPS[selfLevel];
        if (h.bT > l2) {
            h.bT = l2;
            bl2 = true;
        }
        if (h.bU > l2) {
            h.bU = l2;
            bl2 = true;
        }
        if (h.xx > HPKI[selfLevel]) {
            h.xx = HPKI[selfLevel];
            bl2 = true;
        }
        if (h.xy > HPKI[selfLevel]) {
            h.xy = HPKI[selfLevel];
            bl2 = true;
        }
        if (h.xz > DAME[selfLevel]) {
            h.xz = DAME[selfLevel];
            bl2 = true;
        }
        if (h.xA > ARMOR[selfLevel]) {
            h.xA = ARMOR[selfLevel];
            bl2 = true;
        }
        if (h.xB > CRIT[selfLevel]) {
            h.xB = CRIT[selfLevel];
            bl2 = true;
        }
        if (h.gN) {
            long l3 = CAPS[discipleLevel];
            if (h.cj > l3) {
                h.cj = l3;
                bl2 = true;
            }
            if (h.ck > l3) {
                h.ck = l3;
                bl2 = true;
            }
            if (h.yq > DiscipleCapGuard.hpki()[discipleLevel]) {
                h.yq = DiscipleCapGuard.hpki()[discipleLevel];
                bl2 = true;
            }
            if (h.yr > DiscipleCapGuard.hpki()[discipleLevel]) {
                h.yr = DiscipleCapGuard.hpki()[discipleLevel];
                bl2 = true;
            }
            if (h.ys > DiscipleCapGuard.dame()[discipleLevel]) {
                h.ys = DiscipleCapGuard.dame()[discipleLevel];
                bl2 = true;
            }
            if (h.yt > DiscipleCapGuard.armor()[discipleLevel]) {
                h.yt = DiscipleCapGuard.armor()[discipleLevel];
                bl2 = true;
            }
            if (h.yu > DiscipleCapGuard.crit()[discipleLevel]) {
                h.yu = DiscipleCapGuard.crit()[discipleLevel];
                bl2 = true;
            }
        }
        if ((c_02 = c_0.a_c_0_a()) != null && c_02.var_long_a > l2) {
            c_02.var_long_a = l2;
        }
        return bl2;
    }

    public static void ensure(H h) {
        int n2;
        String string;
        try {
            string = PlayerScope.id();
        }
        catch (Throwable throwable) {
            string = "none";
        }
        if (string == null) {
            string = "none";
        }
        if (string.equals(loadedFor)) {
            return;
        }
        loadedFor = string;
        discipleEnd = 0L;
        selfEnd = 0L;
        selfLevel = PowerLimit.levelFor(Math.max(h.bT, h.bU));
        discipleLevel = PowerLimit.levelFor(Math.max(h.cj, h.ck));
        boolean bl2 = false;
        if (pendingSave && PowerLimit.sameName(h.r, pendingName)) {
            selfLevel = pendingSelfLevel;
            discipleLevel = pendingDiscipleLevel;
            selfEnd = pendingSelfEnd;
            discipleEnd = pendingDiscipleEnd;
            pendingSave = false;
            pendingName = null;
            bl2 = true;
        }
        if (!bl2) {
            byte[] byArray = null;
            try {
                byArray = Store.read(PowerLimit.keyFor(string));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (byArray != null && byArray.length >= 19) {
                try {
                    DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                    n2 = dataInputStream.readUnsignedByte();
                    if (n2 == 1) {
                        int n3 = dataInputStream.readUnsignedByte();
                        int n4 = dataInputStream.readUnsignedByte();
                        long l2 = dataInputStream.readLong();
                        long l3 = dataInputStream.readLong();
                        if (n3 >= 0 && n3 < CAPS.length) {
                            selfLevel = n3;
                        }
                        if (n4 >= 0 && n4 < CAPS.length) {
                            discipleLevel = n4;
                        }
                        selfEnd = l2;
                        discipleEnd = l3;
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        long l4 = ServerGameClock.nowMillis();
        n2 = 0;
        if (selfEnd > 0L && l4 >= selfEnd) {
            selfEnd = 0L;
            if (selfLevel < CAPS.length - 1) {
                ++selfLevel;
            }
            n2 = 1;
        }
        if (discipleEnd > 0L && l4 >= discipleEnd) {
            discipleEnd = 0L;
            if (discipleLevel < CAPS.length - 1) {
                ++discipleLevel;
            }
            n2 = 1;
        }
        PowerLimit.clamp(h);
        if (n2 != 0) {
            PowerLimit.save(h);
        }
    }

    private static int levelFor(long l2) {
        if (l2 < 0L) {
            l2 = 0L;
        }
        for (int i = 0; i < CAPS.length; ++i) {
            if (l2 > CAPS[i]) continue;
            return i;
        }
        return CAPS.length - 1;
    }

    private static void save(H h) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeByte(selfLevel);
            dataOutputStream.writeByte(discipleLevel);
            dataOutputStream.writeLong(selfEnd);
            dataOutputStream.writeLong(discipleEnd);
            dataOutputStream.flush();
            Store.write(PowerLimit.keyFor(loadedFor == null ? PlayerScope.id() : loadedFor), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            r_0.a().as();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean sameName(String string, String string2) {
        return string == string2 || string != null && string2 != null && string.equals(string2);
    }

    private static String keyFor(String string) {
        int n2 = string == null ? 0 : string.hashCode();
        return "pl2" + Integer.toHexString(n2);
    }

    private static H player() {
        try {
            r_0 r_02 = r_0.a();
            return r_02 == null ? null : r_02.var_a_a_H_b;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void syncGold(H h) {
        try {
            c_0 c_02 = c_0.a_c_0_a();
            if (c_02 != null) {
                c_02.var_long_l = h.bS;
                c_02.var_java_lang_String_e = String.valueOf(h.bS);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void msg(String string) {
        try {
            e_0.B(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void updateHud(long l2) {
        long l3 = l2 / 1000L;
        if (l3 == lastHudSecond) {
            return;
        }
        lastHudSecond = l3;
        selfHud = PowerLimit.oneHud(selfHud, selfEnd, l2, "GLSM b\u1ea3n th\u00e2n:");
        discipleHud = PowerLimit.oneHud(discipleHud, discipleEnd, l2, "GLSM \u0111\u1ec7 t\u1eed:");
    }

    private static bE oneHud(bE bE2, long l2, long l3, String string) {
        try {
            int n2;
            if (l2 <= l3) {
                if (bE2 != null && am.var_a_O_aa != null) {
                    am.var_a_O_aa.removeElement(bE2);
                }
                return null;
            }
            long l4 = (l2 - l3 + 999L) / 1000L;
            int n3 = n2 = l4 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l4;
            if (bE2 == null) {
                bE2 = new bE();
            }
            bE2.a((byte)0, string, n2);
            if (am.var_a_O_aa != null && !am.var_a_O_aa.contains(bE2)) {
                am.var_a_O_aa.b(bE2);
            }
            return bE2;
        }
        catch (Throwable throwable) {
            return bE2;
        }
    }

    private static void clearHud() {
        try {
            if (selfHud != null && am.var_a_O_aa != null) {
                am.var_a_O_aa.removeElement(selfHud);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (discipleHud != null && am.var_a_O_aa != null) {
                am.var_a_O_aa.removeElement(discipleHud);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        discipleHud = null;
        selfHud = null;
        lastHudSecond = -1L;
    }

    private static void updateKing(H h) {
        try {
            if (am.var_a_O_Y == null) {
                return;
            }
            boolean bl2 = PowerLimit.kingVisible(h);
            for (int i = 0; i < am.var_a_O_Y.size(); ++i) {
                Object e2 = am.var_a_O_Y.elementAt(i);
                if (!(e2 instanceof bv_0)) continue;
                bv_0 bv_02 = (bv_0)e2;
                if (bv_02.var_a_o_0_a == null || bv_02.var_a_o_0_a.cU != 42) continue;
                int n2 = PowerLimit.kingSlot(bv_02);
                if (bl2) {
                    if (bv_02.p >= -5000) continue;
                    bv_02.p = kingX[n2];
                    bv_02.q = kingY[n2];
                    continue;
                }
                if (bv_02.p <= -5000) continue;
                PowerLimit.kingX[n2] = bv_02.p;
                PowerLimit.kingY[n2] = bv_02.q;
                bv_02.p = -10000;
                bv_02.q = -10000;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int kingSlot(bv_0 bv_02) {
        int n2 = -1;
        for (int i = 0; i < kingRefs.length; ++i) {
            if (kingRefs[i] == bv_02) {
                return i;
            }
            if (n2 >= 0 || kingRefs[i] != null) continue;
            n2 = i;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        PowerLimit.kingRefs[n2] = bv_02;
        PowerLimit.kingX[n2] = bv_02.p;
        PowerLimit.kingY[n2] = bv_02.q;
        return n2;
    }

    static {
        HPKI = new int[]{220000, 240000, 300000, 350000, 400000, 450000, 500000, 525000, 550000, 575000, 600000, 625000, 650000};
        DAME = new int[]{11000, 12000, 15000, 18000, 20000, 22000, 24000, 24500, 25000, 26000, 28000, 30000, 32000};
        ARMOR = new int[]{550, 600, 700, 800, 1000, 1200, 1400, 1500, 1600, 1700, 1800, 1900, 2000};
        CRIT = new int[]{4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16};
        lastHudSecond = -1L;
        kingRefs = new bv_0[8];
        kingX = new int[8];
        kingY = new int[8];
    }

    public static boolean kaioMenuActive(H h) {
        KaioLimitMenu.reset();
        return false;
    }

    private static int tierBit(int n2, int n3) {
        block47: {
            block50: {
                block49: {
                    block48: {
                        if (n3 < 7) break block47;
                        if (n3 <= 9) break block48;
                        if (n3 == 10) break block49;
                        if (n3 == 11) break block50;
                        break block47;
                    }
                    switch (n2) {
                        case 555: {
                            return 1;
                        }
                        case 556: {
                            return 2;
                        }
                        case 557: {
                            return 1;
                        }
                        case 558: {
                            return 2;
                        }
                        case 559: {
                            return 1;
                        }
                        case 560: {
                            return 2;
                        }
                        case 561: {
                            return 16;
                        }
                        case 562: {
                            return 4;
                        }
                        case 563: {
                            return 8;
                        }
                        case 564: {
                            return 4;
                        }
                        case 565: {
                            return 8;
                        }
                        case 566: {
                            return 4;
                        }
                        case 567: {
                            return 8;
                        }
                    }
                    return 0;
                }
                switch (n2) {
                    case 650: {
                        return 1;
                    }
                    case 651: {
                        return 2;
                    }
                    case 652: {
                        return 1;
                    }
                    case 653: {
                        return 2;
                    }
                    case 654: {
                        return 1;
                    }
                    case 655: {
                        return 2;
                    }
                    case 656: {
                        return 16;
                    }
                    case 657: {
                        return 4;
                    }
                    case 658: {
                        return 8;
                    }
                    case 659: {
                        return 4;
                    }
                    case 660: {
                        return 8;
                    }
                    case 661: {
                        return 4;
                    }
                    case 662: {
                        return 8;
                    }
                }
                return 0;
            }
            switch (n2) {
                case 1048: {
                    return 1;
                }
                case 1049: {
                    return 1;
                }
                case 1050: {
                    return 1;
                }
                case 1051: {
                    return 2;
                }
                case 1052: {
                    return 2;
                }
                case 1053: {
                    return 2;
                }
                case 1054: {
                    return 4;
                }
                case 1055: {
                    return 4;
                }
                case 1056: {
                    return 4;
                }
                case 1057: {
                    return 8;
                }
                case 1058: {
                    return 8;
                }
                case 1059: {
                    return 8;
                }
                case 1060: {
                    return 16;
                }
                case 1061: {
                    return 16;
                }
                case 1062: {
                    return 16;
                }
            }
            return 0;
        }
        return 0;
    }

    private static boolean tierOK(H h, boolean bl2, int n2) {
        int n3;
        if (n2 < 7) {
            return true;
        }
        if (n2 > 11) {
            return false;
        }
        w_0[] w_0Array = bl2 ? h.b : h.d;
        int n4 = 0;
        for (int i = 0; w_0Array != null && i < w_0Array.length; ++i) {
            w_0 w_02 = w_0Array[i];
            if (w_02 == null || w_02.av()) continue;
            n4 |= PowerLimit.tierBit(w_02.cG, n2);
        }
        int n5 = 0;
        if (n4 & true) {
            ++n5;
        }
        if ((n4 & 2) != 0) {
            ++n5;
        }
        if ((n4 & 4) != 0) {
            ++n5;
        }
        if ((n4 & 8) != 0) {
            ++n5;
        }
        if ((n4 & 0x10) != 0) {
            ++n5;
        }
        if (n5 >= (n3 = n2 == 7 ? 1 : (n2 == 8 ? 3 : 5))) {
            return true;
        }
        if (n2 == 7) {
            PowerLimit.msg("C\u1ea7n m\u1eb7c \u00edt nh\u1ea5t 1 m\u00f3n trang b\u1ecb Th\u1ea7n Linh");
            return false;
        }
        if (n2 == 8) {
            PowerLimit.msg("C\u1ea7n m\u1eb7c \u00edt nh\u1ea5t 3 m\u00f3n trang b\u1ecb Th\u1ea7n Linh");
            return false;
        }
        if (n2 == 9) {
            PowerLimit.msg("C\u1ea7n m\u1eb7c \u0111\u1ee7 5 m\u00f3n trang b\u1ecb Th\u1ea7n Linh");
            return false;
        }
        if (n2 == 10) {
            PowerLimit.msg("C\u1ea7n m\u1eb7c \u0111\u1ee7 5 m\u00f3n trang b\u1ecb H\u1ee7y Di\u1ec7t");
            return false;
        }
        PowerLimit.msg("C\u1ea7n m\u1eb7c \u0111\u1ee7 5 m\u00f3n trang b\u1ecb Thi\u00ean S\u1ee9");
        return false;
    }

    private static long legacySelf(H h, long l2, long l3) {
        long l4;
        if (h == null) {
            return 0L;
        }
        if (h.bT < 0L) {
            h.bT = 0L;
        }
        if (h.bU < 0L) {
            h.bU = 0L;
        }
        if (h.bT >= 1000000000000L) {
            h.bT = 1000000000000L;
            return 0L;
        }
        if (l2 < 0L) {
            l2 = 0L;
        }
        if (l3 < 0L) {
            l3 = 0L;
        }
        long l5 = l2 > (l4 = 1000000000000L - h.bT) ? l4 : l2;
        long l6 = l3 > l4 ? l4 : l3;
        h.bT += l5;
        if (l6 > 0L) {
            h.bU = h.bU > Long.MAX_VALUE - l6 ? Long.MAX_VALUE : (h.bU += l6);
        }
        return l5;
    }

    private static long legacyDisciple(H h, long l2, long l3) {
        long l4;
        if (h == null) {
            return 0L;
        }
        if (!h.gN) {
            return 0L;
        }
        if (h.cj < 0L) {
            h.cj = 0L;
        }
        if (h.cj > 1000000000000L) {
            h.cj = 1000000000000L;
        }
        if (h.ck < 0L) {
            h.ck = 0L;
        }
        if (h.ck > 1000000000000L) {
            h.ck = 1000000000000L;
        }
        if (h.cj >= 1000000000000L) {
            h.cj = 1000000000000L;
            if (h.ck > 1000000000000L) {
                h.ck = 1000000000000L;
            }
            return 0L;
        }
        if (l2 < 0L) {
            l2 = 0L;
        }
        if (l3 < 0L) {
            l3 = 0L;
        }
        long l5 = l2 > (l4 = 1000000000000L - h.cj) ? l4 : l2;
        long l6 = l3 > l4 ? l4 : l3;
        long l7 = 1000000000000L - h.ck;
        if (l7 < 0L) {
            l7 = 0L;
        }
        if (l6 > l7) {
            l6 = l7;
        }
        h.cj += l5;
        h.ck += l6;
        return l5;
    }

    public static long addSelf(H h, long l2, long l3) {
        long l4;
        long l5;
        if (h == null) {
            return 0L;
        }
        if (h != PowerLimit.player()) {
            return PowerLimit.legacySelf(h, l2, l3);
        }
        DiscipleCapBoost.sync(h);
        if (l2 < 0L) {
            l2 = 0L;
        }
        if (l3 < 0L) {
            l3 = 0L;
        }
        if ((l5 = h.bT) >= (l4 = CAPS[selfLevel])) {
            h.bT = l4;
            return 0L;
        }
        long l6 = PowerLimit.scaleGain(l5, l2);
        long l7 = PowerLimit.scaleGain(l5, l3);
        long l8 = l4 - l5;
        if (l6 > l8) {
            l6 = l8;
        }
        h.bT += l6;
        long l9 = h.bU;
        long l10 = l4 - l9;
        if (l10 < 0L) {
            l10 = 0L;
        }
        if (l7 > l10) {
            l7 = l10;
        }
        h.bU += l7;
        return l6;
    }

    public static long addDisciple(H h, long l2, long l3) {
        long l4;
        long l5;
        if (h == null) {
            return 0L;
        }
        if (!h.gN) {
            return 0L;
        }
        if (h != PowerLimit.player()) {
            return PowerLimit.legacyDisciple(h, l2, l3);
        }
        DiscipleCapBoost.sync(h);
        if (l2 < 0L) {
            l2 = 0L;
        }
        if (l3 < 0L) {
            l3 = 0L;
        }
        if ((l5 = h.cj) >= (l4 = CAPS[discipleLevel])) {
            h.cj = l4;
            return 0L;
        }
        long l6 = PowerLimit.scaleGain(l5, l2);
        long l7 = PowerLimit.scaleGain(l5, l3);
        long l8 = l4 - l5;
        if (l6 > l8) {
            l6 = l8;
        }
        h.cj += l6;
        long l9 = h.ck;
        long l10 = l4 - l9;
        if (l10 < 0L) {
            l10 = 0L;
        }
        if (l7 > l10) {
            l7 = l10;
        }
        h.ck += l7;
        return l6;
    }

    public static boolean canSelfUpgrade(H h, int n2, long l2) {
        int n3;
        int n4;
        int n5;
        if (h == null) {
            return false;
        }
        if (l2 <= 0L) {
            return true;
        }
        DiscipleCapBoost.sync(h);
        int n6 = selfLevel;
        if (n2 == 0) {
            n5 = h.xx;
            n4 = HPKI[n6];
            n3 = 20;
        } else if (n2 == 1) {
            n5 = h.xy;
            n4 = HPKI[n6];
            n3 = 20;
        } else if (n2 == 2) {
            n5 = h.xz;
            n4 = DAME[n6];
            n3 = 1;
        } else if (n2 == 3) {
            n5 = h.xA;
            n4 = ARMOR[n6];
            n3 = 1;
        } else {
            if (n2 != 4) {
                return false;
            }
            n5 = h.xB;
            n4 = CRIT[n6];
            n3 = 1;
        }
        if ((long)n5 + l2 * (long)n3 > (long)n4) {
            if (n6 < 12) {
                PowerLimit.msg("Vui l\u00f2ng m\u1edf gi\u1edbi h\u1ea1n s\u1ee9c m\u1ea1nh");
            } else {
                PowerLimit.msg("Ch\u1ec9 s\u1ed1 \u0111\u00e3 \u0111\u1ea1t gi\u1edbi h\u1ea1n t\u1ed1i \u0111a");
            }
            return false;
        }
        return true;
    }

    public static boolean canDiscipleAutoUpgrade(H h, int n2, long l2) {
        int n3;
        int n4;
        int n5;
        if (h == null) {
            return false;
        }
        if (!h.gN) {
            return false;
        }
        if (l2 <= 0L) {
            return true;
        }
        DiscipleCapBoost.sync(h);
        int n6 = discipleLevel;
        if (n2 == 0) {
            n5 = h.yq;
            n4 = DiscipleCapBoost.HPKI[n6];
            n3 = 20;
        } else if (n2 == 1) {
            n5 = h.yr;
            n4 = DiscipleCapBoost.HPKI[n6];
            n3 = 20;
        } else if (n2 == 2) {
            n5 = h.ys;
            n4 = DiscipleCapBoost.DAME[n6];
            n3 = 1;
        } else if (n2 == 3) {
            n5 = h.yt;
            n4 = DiscipleCapBoost.ARMOR[n6];
            n3 = 1;
        } else {
            if (n2 != 4) {
                return false;
            }
            n5 = h.yu;
            n4 = DiscipleCapBoost.CRIT[n6];
            n3 = 1;
        }
        return (long)n5 + l2 * (long)n3 <= (long)n4;
    }

    public static void enforce(H h) {
        if (h == null) {
            return;
        }
        if (h != PowerLimit.player()) {
            return;
        }
        DiscipleCapBoost.sync(h);
        PowerLimit.clamp(h);
    }

    private static long scaleGain(long l2, long l3) {
        if (l3 <= 0L) {
            return 0L;
        }
        long l4 = 1L;
        if (l2 >= 160000000000L) {
            l4 = 60L;
        } else if (l2 >= 120000000000L) {
            l4 = 50L;
        } else if (l2 >= 100000000000L) {
            l4 = 40L;
        } else if (l2 >= 80000000000L) {
            l4 = 30L;
        } else if (l2 >= 60000000000L) {
            l4 = 20L;
        } else if (l2 >= 50000000000L) {
            l4 = 10L;
        } else if (l2 >= 40000000000L) {
            l4 = 5L;
        }
        long l5 = l3 / l4;
        if (l5 <= 0L) {
            return 1L;
        }
        return l5;
    }
}

