/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aa_0;
import a.av_0;
import a.bP;
import java.io.DataInputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class q {
    public int dr;
    public short[] var_short_arr_g;
    public short u;
    public String[] d;
    public String[] e;
    public String[] f;
    public String[] var_java_lang_String_arr_g;
    public short v;

    public q(short s, byte by2, String string, String string2, String[] stringArray, short[] sArray, short s2, String[] stringArray2) {
        this.u = s;
        this.dr = by2;
        this.d = bP.g.a(string, aa_0.id - 20);
        this.e = bP.k.a(string2, aa_0.id - 20);
        this.f = stringArray;
        this.var_short_arr_g = sArray;
        this.v = s2;
        this.var_java_lang_String_arr_g = stringArray2;
    }

    public q() {
    }

    public static byte[] a(av_0 av_02) {
        try {
            int n2 = av_02.java_io_DataInputStream_a().readInt();
            if (n2 > 1) {
                byte[] byArray = new byte[n2];
                av_02.java_io_DataInputStream_a().read(byArray);
                return byArray;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return null;
    }

    public static byte[] a(DataInputStream dataInputStream) {
        try {
            byte[] byArray = new byte[dataInputStream.readInt()];
            dataInputStream.read(byArray);
            return byArray;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static String a(String string, String string2, String string3) {
        int n2;
        StringBuffer stringBuffer = new StringBuffer();
        while ((n2 = string.indexOf(string2)) != -1) {
            stringBuffer.append(String.valueOf(string.substring(0, n2)) + string3);
            string = string.substring(n2 + string2.length());
        }
        stringBuffer.append(string);
        return stringBuffer.toString();
    }

    public static String a(int n2) {
        long l2 = (long)n2 * 1000L;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone("GMT+7"));
        calendar.setTime(new Date(l2));
        int n3 = calendar.get(11);
        calendar.get(12);
        int n4 = calendar.get(5);
        int n5 = calendar.get(2) + 1;
        n2 = calendar.get(1);
        return String.valueOf(n4) + "/" + n5 + "/" + n2 + " " + n3 + "h";
    }

    public static String b(int n2) {
        int n3 = 0;
        if (n2 > 60) {
            n3 = n2 / 60;
            n2 %= 60;
        }
        int n4 = 0;
        if (n3 > 60) {
            n4 = n3 / 60;
            n3 %= 60;
        }
        int n5 = 0;
        if (n4 > 24) {
            n5 = n4 / 24;
            n4 %= 24;
        }
        String string = "";
        if (n5 > 0) {
            string = String.valueOf(string) + n5;
            string = String.valueOf(string) + "d";
            string = String.valueOf(string) + n4 + "h";
        } else if (n4 > 0) {
            string = String.valueOf(string) + n4;
            string = String.valueOf(string) + "h";
            string = String.valueOf(string) + n3 + "'";
        } else {
            string = n3 > 9 ? String.valueOf(string) + n3 : String.valueOf(string) + "0" + n3;
            string = String.valueOf(string) + ":";
            string = n2 > 9 ? String.valueOf(string) + n2 : String.valueOf(string) + "0" + n2;
        }
        return string;
    }

    public static String a(long l2) {
        String string = "";
        long l3 = l2 / 1000L + 1L;
        int n2 = 0;
        while ((long)n2 < l3) {
            if (l2 < 1000L) {
                string = String.valueOf(l2) + string;
                break;
            }
            long l4 = l2 % 1000L;
            string = l4 == 0L ? ".000" + string : (l4 < 10L ? ".00" + l4 + string : (l4 < 100L ? ".0" + l4 + string : "." + l4 + string));
            l2 /= 1000L;
            ++n2;
        }
        return string;
    }

    public static String c(int n2) {
        int n3 = 0;
        if (n2 > 60) {
            n3 = n2 / 60;
        }
        n2 = 0;
        if (n3 > 60) {
            n2 = n3 / 60;
            n3 %= 60;
        }
        int n4 = 0;
        if (n2 > 24) {
            n4 = n2 / 24;
            n2 %= 24;
        }
        String string = "";
        if (n4 > 0) {
            string = String.valueOf(string) + n4;
            string = String.valueOf(string) + "d";
            string = String.valueOf(string) + n2 + "h";
        } else if (n2 > 0) {
            string = String.valueOf(string) + n2;
            string = String.valueOf(string) + "h";
            string = String.valueOf(string) + n3 + "'";
        } else {
            if (n3 == 0) {
                n3 = 1;
            }
            string = String.valueOf(string) + n3;
            string = String.valueOf(string) + "ph";
        }
        return string;
    }
}

