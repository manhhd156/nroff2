/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.e_0;
import a.a.k_0;
import a.a.l_0;
import a.a.n_0;
import a.a.r_0;
import a.aY;

public final class SV {
    private SV() {
    }

    public static String[] prepend(String[] stringArray) {
        if (stringArray == null) {
            return new String[]{"L\u01b0u d\u1eef li\u1ec7u", "Tho\u00e1t k\u1eb9t", "Th\u00f4ng b\u00e1o"};
        }
        String[] stringArray2 = new String[stringArray.length + 3];
        stringArray2[0] = "L\u01b0u d\u1eef li\u1ec7u";
        stringArray2[1] = "Tho\u00e1t k\u1eb9t";
        stringArray2[2] = "Th\u00f4ng b\u00e1o";
        System.arraycopy(stringArray, 0, stringArray2, 3, stringArray.length);
        return stringArray2;
    }

    public static void saveNow() {
        try {
            r_0 r_02 = r_0.a();
            if (r_02 != null && r_02.au() && r_02.var_a_a_H_b != null) {
                if (!r_02.as()) {
                    e_0.B("Kh\u00f4ng th\u1ec3 ghi d\u1eef li\u1ec7u v\u00e0o b\u1ed9 nh\u1edb");
                    return;
                }
            } else {
                e_0.B("Ch\u01b0a c\u00f3 d\u1eef li\u1ec7u nh\u00e2n v\u1eadt \u0111\u1ec3 l\u01b0u");
                return;
            }
            n_0.e(r_02.var_a_a_H_b);
            if (!k_0.i(r_02.var_a_a_H_b)) {
                e_0.B("Kh\u00f4ng th\u1ec3 c\u1eadp nh\u1eadt d\u1eef li\u1ec7u \u0111\u00e3 l\u01b0u");
                return;
            }
            e_0.B("\u0110\u00e3 l\u01b0u d\u1eef li\u1ec7u");
            return;
        }
        catch (Exception exception) {
            String string = exception.getMessage();
            if (string == null || string.length() == 0) {
                string = "Kh\u00f4ng th\u1ec3 l\u01b0u d\u1eef li\u1ec7u";
            }
            e_0.B(string);
            return;
        }
    }

    public static void exportCode() {
        try {
            r_0 r_02 = r_0.a();
            if (r_02 != null && r_02.au() && r_02.var_a_a_H_b != null) {
                if (!r_02.as()) {
                    e_0.B("Kh\u00f4ng th\u1ec3 ghi d\u1eef li\u1ec7u v\u00e0o b\u1ed9 nh\u1edb");
                    return;
                }
            } else {
                e_0.B("Ch\u01b0a c\u00f3 d\u1eef li\u1ec7u nh\u00e2n v\u1eadt \u0111\u1ec3 l\u01b0u");
                return;
            }
            String string = n_0.e(r_02.var_a_a_H_b);
            if (!k_0.i(r_02.var_a_a_H_b)) {
                e_0.B("\u0110\u00e3 t\u1ea1o m\u00e3 nh\u01b0ng kh\u00f4ng th\u1ec3 c\u1eadp nh\u1eadt RMS");
            }
            l_0.B(string);
            return;
        }
        catch (Exception exception) {
            String string = exception.getMessage();
            if (string == null || string.length() == 0) {
                string = "Kh\u00f4ng th\u1ec3 t\u1ea1o m\u00e3 nh\u00e2n v\u1eadt";
            }
            e_0.B(string);
            return;
        }
    }

    public static void saveAndExit() {
        try {
            r_0 r_02 = r_0.a();
            if (r_02 != null && r_02.au() && r_02.var_a_a_H_b != null) {
                if (!r_02.as()) {
                    e_0.B("Kh\u00f4ng th\u1ec3 l\u01b0u, ch\u01b0a tho\u00e1t nh\u00e2n v\u1eadt");
                    return;
                }
            } else {
                e_0.B("Ch\u01b0a c\u00f3 d\u1eef li\u1ec7u nh\u00e2n v\u1eadt \u0111\u1ec3 l\u01b0u");
                return;
            }
            n_0.e(r_02.var_a_a_H_b);
            if (!k_0.i(r_02.var_a_a_H_b)) {
                e_0.B("Kh\u00f4ng th\u1ec3 l\u01b0u, ch\u01b0a tho\u00e1t nh\u00e2n v\u1eadt");
                return;
            }
            aY.a().er();
            return;
        }
        catch (Exception exception) {
            String string = exception.getMessage();
            if (string == null || string.length() == 0) {
                string = "Kh\u00f4ng th\u1ec3 l\u01b0u v\u00e0 tho\u00e1t";
            }
            e_0.B(string);
            return;
        }
    }
}

