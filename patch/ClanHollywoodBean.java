/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.C;
import a.am;
import a.bh_0;
import a.c_0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Vector;
import patch.KKRBridge;
import patch.KKRClan;
import patch.PlayerScope;
import patch.ServerGameClock;

public final class ClanHollywoodBean {
    private static final long COOLDOWN_MS = 1200000L;
    private static final String RMS_BASE = "khb1";
    private static int requestMessageId = 1688000000;

    private ClanHollywoodBean() {
    }

    public static boolean handleAction(int n2, byte[] byArray) {
        if (n2 != -51 || byArray == null || !KKRClan.hasClan()) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n3 = dataInputStream.readUnsignedByte();
            if (n3 != 1) {
                return false;
            }
            ClanHollywoodBean.handleBeanRequest();
            return true;
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static void handleBeanRequest() {
        int n2;
        int n3;
        long l2 = ServerGameClock.nowMillis();
        long l3 = ClanHollywoodBean.readNextAllowed();
        if (l3 > l2) {
            KKRBridge.msg("B\u1ea1n c\u00f3 th\u1ec3 xin \u0111\u1eadu sau " + ClanHollywoodBean.format(l3 - l2));
            return;
        }
        Object object = KKRBridge.player();
        if (object == null) {
            KKRBridge.msg("Kh\u00f4ng th\u1ec3 nh\u1eadn \u0111\u1eadu l\u00fac n\u00e0y");
            return;
        }
        String string = KKRBridge.playerName(object);
        long l4 = l2;
        if (string != null) {
            l4 ^= (long)string.hashCode() << 32 ^ (long)string.length();
        }
        if (!ClanHollywoodBean.addStackAndRefresh(object, n3 = (n2 = 2 + new Random(l4).nextInt(6)) + 58, 10)) {
            KKRBridge.msg("H\u00e0nh trang \u0111\u00e3 \u0111\u1ea7y, c\u1ea7n ch\u1ed7 tr\u1ed1ng \u0111\u1ec3 nh\u1eadn \u0111\u1eadu th\u1ea7n");
            return;
        }
        int n4 = ClanHollywoodBean.readClaimCount() + 1;
        ClanHollywoodBean.writeState(l2 + 1200000L, n4);
        ClanHollywoodBean.addNativeBeanRequest(string, 10, 10);
        ClanHollywoodBean.decorateCurrentRoster();
        KKRBridge.msg("Mr.Hollywood \u0111\u00e3 cho b\u1ea1n \u0111\u1eadu th\u1ea7n c\u1ea5p " + n2);
    }

    private static void addNativeBeanRequest(String string, int n2, int n3) {
        try {
            bh_0 bh_02 = new bh_0();
            bh_02.qk = 1;
            bh_02.qj = ClanHollywoodBean.nextRequestMessageId();
            c_0 c_02 = KKRBridge.playerChar();
            bh_02.ql = c_02 == null ? 0 : KKRBridge.charId(c_02);
            bh_02.hq = string == null ? "B\u1ea1n" : string;
            bh_02.aE = (byte)2;
            bh_02.aJ = ServerGameClock.nowMillis() / 1000L;
            bh_02.qn = n2;
            bh_02.qo = n3;
            bh_02.aD = 0;
            bh_0.a(bh_02, 0, false);
            am.dC = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static synchronized int nextRequestMessageId() {
        if (++requestMessageId > 1997000000) {
            requestMessageId = 1688000001;
        }
        return requestMessageId;
    }

    private static boolean addStackAndRefresh(Object object, int n2, int n3) {
        try {
            Class<?> clazz = Class.forName("a.a.H");
            Class<?> clazz2 = Class.forName("patch.DH23Chest");
            Method method = clazz2.getMethod("addStack", clazz, Integer.TYPE, Integer.TYPE);
            Object object2 = method.invoke(null, object, n2, n3);
            if (!(object2 instanceof Boolean) || !((Boolean)object2).booleanValue()) {
                return false;
            }
            try {
                Method method2 = clazz2.getMethod("saveAndRefresh", clazz);
                method2.invoke(null, object);
            }
            catch (Throwable throwable) {
                KKRBridge.savePlayer();
            }
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static String rmsKey() {
        return "khb1_" + PlayerScope.id();
    }

    private static long readNextAllowed() {
        try {
            byte[] byArray = KKRBridge.rmsRead(ClanHollywoodBean.rmsKey());
            if (byArray == null || byArray.length < 8) {
                return 0L;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            return dataInputStream.readLong();
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    private static int readClaimCount() {
        try {
            byte[] byArray = KKRBridge.rmsRead(ClanHollywoodBean.rmsKey());
            if (byArray == null || byArray.length < 12) {
                return 0;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            dataInputStream.readLong();
            return dataInputStream.readInt();
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private static void writeState(long l2, int n2) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeLong(l2);
            dataOutputStream.writeInt(n2);
            dataOutputStream.flush();
            KKRBridge.rmsWrite(ClanHollywoodBean.rmsKey(), byteArrayOutputStream.toByteArray());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void decorateCurrentRoster() {
        try {
            Object object = Class.forName("a.ai").getField("a").get(null);
            if (object == null) {
                return;
            }
            Object object2 = object.getClass().getField("A").get(object);
            ClanHollywoodBean.decorateRoster(object2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void decorateRoster(Object object) {
        Object object2;
        if (!(object instanceof Vector)) {
            return;
        }
        int n2 = ClanHollywoodBean.readClaimCount();
        if (n2 <= 0) {
            return;
        }
        String string = null;
        try {
            object2 = KKRBridge.player();
            if (object2 != null) {
                string = KKRBridge.playerName(object2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        object2 = (Vector)object;
        try {
            for (int i = 0; i < ((Vector)object2).size(); ++i) {
                Object e2 = ((Vector)object2).elementAt(i);
                if (!(e2 instanceof C)) continue;
                C c2 = (C)e2;
                if ("Mr. Hollywood".equals(c2.var_java_lang_String_w)) {
                    c2.ew = n2;
                    continue;
                }
                if (string == null || !string.equals(c2.var_java_lang_String_w)) continue;
                c2.ex = n2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static String format(long l2) {
        if (l2 < 0L) {
            l2 = 0L;
        }
        long l3 = (l2 + 999L) / 1000L;
        long l4 = l3 / 3600L;
        long l5 = l3 % 3600L / 60L;
        long l6 = l3 % 60L;
        StringBuffer stringBuffer = new StringBuffer();
        ClanHollywoodBean.append2(stringBuffer, l4);
        stringBuffer.append(':');
        ClanHollywoodBean.append2(stringBuffer, l5);
        stringBuffer.append(':');
        ClanHollywoodBean.append2(stringBuffer, l6);
        return stringBuffer.toString();
    }

    private static void append2(StringBuffer stringBuffer, long l2) {
        if (l2 < 10L) {
            stringBuffer.append('0');
        }
        stringBuffer.append(l2);
    }
}

