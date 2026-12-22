/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.C;
import a.O;
import a.am;
import a.bh_0;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.lang.reflect.Field;
import patch.CDRD;
import patch.CDRDNativeClock;
import patch.DT;
import patch.DTNativeClock;
import patch.KKRBDKB;
import patch.KKRBridge;
import patch.KKRClan;
import patch.NamekCycle;
import patch.PlayerScope;
import patch.ServerGameClock;
import patch.WukongMountain;

public final class ClanHollywoodBot {
    private static final String BOT_NAME = "Mr. Hollywood";
    private static final int BOT_ID = 1999000001;
    private static int messageId = 1700000000;

    private ClanHollywoodBot() {
    }

    public static void decorateRoster(O o) {
        try {
            if (o == null || o.size() <= 0) {
                return;
            }
            if (!ClanHollywoodBot.containsHollywood(o)) {
                int n2 = 1627;
                int n3 = 1629;
                int n4 = 1628;
                int n5 = (int)(ServerGameClock.nowMillis() / 1000L);
                C c2 = KKRBridge.makeMember(1999000001, n2, n3, n4, BOT_NAME, (byte)2, 100000000000L, n5);
                o.b(c2);
            }
            ClanHollywoodBot.syncNativeMemberCount(o.size());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean containsHollywood(O o) {
        try {
            for (int i = 0; i < o.size(); ++i) {
                Object e2 = o.elementAt(i);
                if (e2 == null) continue;
                Field[] fieldArray = e2.getClass().getFields();
                for (int j = 0; j < fieldArray.length; ++j) {
                    Object object;
                    Field field = fieldArray[j];
                    if (field.getType() != String.class || !BOT_NAME.equals(object = field.get(e2))) continue;
                    return true;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static void syncNativeMemberCount(int n2) {
        try {
            c_0 c_02 = KKRBridge.playerChar();
            if (c_02 == null) {
                return;
            }
            Object object = null;
            Field[] fieldArray = c_02.getClass().getFields();
            for (int i = 0; i < fieldArray.length; ++i) {
                Field field = fieldArray[i];
                if (!"a".equals(field.getName()) || !"a.K".equals(field.getType().getName())) continue;
                object = field.get(c_02);
                break;
            }
            if (object == null) {
                return;
            }
            Field[] fieldArray2 = object.getClass().getFields();
            for (int i = 0; i < fieldArray2.length; ++i) {
                Field field = fieldArray2[i];
                if (!"fB".equals(field.getName()) || field.getType() != Integer.TYPE) continue;
                field.setInt(object, n2);
                break;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean handleAction(int n2, byte[] byArray) {
        if (n2 != -51 || byArray == null) {
            return false;
        }
        if (!KKRClan.hasClan()) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n3 = dataInputStream.readUnsignedByte();
            if (n3 != 0) {
                return false;
            }
            String string = dataInputStream.readUTF();
            if (string == null) {
                string = "";
            }
            if ((string = string.trim()).length() == 0) {
                return true;
            }
            c_0 c_02 = KKRBridge.playerChar();
            String string2 = c_02 == null ? "B\u1ea1n" : KKRBridge.charName(c_02);
            int n4 = c_02 == null ? 0 : KKRBridge.charId(c_02);
            ClanHollywoodBot.addChat(n4, string2, string, (byte)2);
            if ("time".equalsIgnoreCase(string)) {
                ClanHollywoodBot.addTimeReplies();
            }
            ClanHollywoodBot.markClanChatUpdated();
            return true;
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static void addTimeReplies() {
        ClanHollywoodBot.addBot(ClanHollywoodBot.statusPorunga());
        ClanHollywoodBot.addBot(ClanHollywoodBot.statusWukong());
        ClanHollywoodBot.addBot(ClanHollywoodBot.statusCDRD());
        ClanHollywoodBot.addBot(ClanHollywoodBot.statusChest());
        ClanHollywoodBot.addBot(ClanHollywoodBot.statusDT());
        ClanHollywoodBot.addBot(ClanHollywoodBot.statusBDKB());
    }

    private static void addBot(String string) {
        if (string != null && string.length() > 0) {
            ClanHollywoodBot.addChat(1999000001, BOT_NAME, string, (byte)0);
        }
    }

    private static String statusBDKB() {
        try {
            long l2;
            if (KKRBDKB.isActive() && (l2 = KKRBDKB.remainingMillis()) > 0L) {
                return ClanHollywoodBot.status("B\u1ea3n \u0110\u1ed3 Kho B\u00e1u", l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return ClanHollywoodBot.ready("B\u1ea3n \u0110\u1ed3 Kho B\u00e1u");
    }

    private static String statusDT() {
        try {
            int n2 = DT.nativePhase();
            long l2 = DTNativeClock.nowMillis();
            long l3 = 0L;
            if (n2 == 1) {
                l3 = DT.nativeClearEndAt() - l2;
            } else if (n2 == 2) {
                l3 = DT.nativeHuntEndAt() - l2;
            } else {
                long l4 = ClanHollywoodBot.staticLong(DT.class, "cooldownEndAt");
                l3 = l4 - l2;
            }
            if (l3 > 0L) {
                return ClanHollywoodBot.status("Doanh Tr\u1ea1i", l3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return ClanHollywoodBot.ready("Doanh Tr\u1ea1i");
    }

    private static String statusChest() {
        try {
            long l2;
            long l3 = ClanHollywoodBot.chestClaimTime();
            if (l3 > 0L && (l2 = l3 + 18000000L - ServerGameClock.nowMillis()) > 0L) {
                return ClanHollywoodBot.status("R\u01b0\u01a1ng G\u1ed7", l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return ClanHollywoodBot.ready("R\u01b0\u01a1ng G\u1ed7");
    }

    private static long chestClaimTime() {
        try {
            String string = PlayerScope.key("kkr_dh23_v1");
            byte[] byArray = KKRBridge.rmsRead(string);
            if (byArray == null) {
                return 0L;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            if (dataInputStream.available() < 4) {
                return 0L;
            }
            dataInputStream.readInt();
            if (dataInputStream.available() < 8) {
                return 0L;
            }
            dataInputStream.readLong();
            if (dataInputStream.available() < 4) {
                return 0L;
            }
            dataInputStream.readInt();
            if (dataInputStream.available() < 8) {
                return 0L;
            }
            dataInputStream.readLong();
            if (dataInputStream.available() < 8) {
                return 0L;
            }
            return dataInputStream.readLong();
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static String statusCDRD() {
        try {
            long l2;
            long l3;
            long l4 = CDRDNativeClock.nowMillis();
            long l5 = CDRD.getCooldownUntil();
            boolean bl2 = ClanHollywoodBot.staticBoolean(CDRD.class, "active");
            if (bl2 && (l3 = (l2 = ClanHollywoodBot.staticLong(CDRD.class, "endAt")) - l4) > 0L) {
                return ClanHollywoodBot.status("Con \u0110\u01b0\u1eddng R\u1eafn \u0110\u1ed9c", l3);
            }
            l2 = l5 - l4;
            if (l2 > 0L) {
                return ClanHollywoodBot.status("Con \u0110\u01b0\u1eddng R\u1eafn \u0110\u1ed9c", l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return ClanHollywoodBot.ready("Con \u0110\u01b0\u1eddng R\u1eafn \u0110\u1ed9c");
    }

    private static String statusWukong() {
        try {
            long l2 = WukongMountain.active() ? WukongMountain.remaining() : WukongMountain.cooldownRemaining();
            if (l2 > 0L) {
                return ClanHollywoodBot.status("Ng\u0169 H\u00e0nh S\u01a1n", l2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return ClanHollywoodBot.ready("Ng\u0169 H\u00e0nh S\u01a1n");
    }

    private static String statusPorunga() {
        try {
            long l2 = NamekCycle.nativeCallReadyAt();
            long l3 = l2 - ServerGameClock.nowMillis();
            if (l2 > 0L && l3 > 0L) {
                return ClanHollywoodBot.status("G\u1ecdi R\u1ed3ng Th\u1ea7n Porunga", l3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return ClanHollywoodBot.ready("G\u1ecdi R\u1ed3ng Th\u1ea7n Porunga");
    }

    private static long staticLong(Class clazz, String string) {
        try {
            Field field = clazz.getDeclaredField(string);
            field.setAccessible(true);
            return field.getLong(null);
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static boolean staticBoolean(Class clazz, String string) {
        try {
            Field field = clazz.getDeclaredField(string);
            field.setAccessible(true);
            return field.getBoolean(null);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static String ready(String string) {
        return string + " : S\u1eb5n S\u00e0ng";
    }

    private static String status(String string, long l2) {
        return string + " : " + ClanHollywoodBot.formatTime(l2);
    }

    private static String formatTime(long l2) {
        if (l2 < 0L) {
            l2 = 0L;
        }
        long l3 = (l2 + 999L) / 1000L;
        long l4 = l3 / 3600L;
        long l5 = l3 % 3600L / 60L;
        long l6 = l3 % 60L;
        StringBuffer stringBuffer = new StringBuffer();
        ClanHollywoodBot.append2(stringBuffer, l4);
        stringBuffer.append(':');
        ClanHollywoodBot.append2(stringBuffer, l5);
        stringBuffer.append(':');
        ClanHollywoodBot.append2(stringBuffer, l6);
        return stringBuffer.toString();
    }

    private static void append2(StringBuffer stringBuffer, long l2) {
        if (l2 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l2);
    }

    private static void addChat(int n2, String string, String string2, byte by2) {
        try {
            bh_0 bh_02 = new bh_0();
            bh_02.qk = 0;
            bh_02.qj = ClanHollywoodBot.nextMessageId();
            bh_02.ql = n2;
            bh_02.hq = string == null ? "" : string;
            bh_02.aE = by2;
            bh_02.aJ = ServerGameClock.nowMillis() / 1000L;
            bh_02.an = new String[]{string2};
            bh_02.aD = 0;
            bh_0.a(bh_02, 0, false);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int nextMessageId() {
        if (++messageId > 1998000000) {
            messageId = 1700000001;
        }
        return messageId;
    }

    private static void markClanChatUpdated() {
        try {
            am.dC = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

