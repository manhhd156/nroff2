/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.am;
import a.bv;
import a.t_0;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;

public final class n {
    private static final int wZ = 256;
    static Class a;

    private n() {
    }

    public static void fI() {
        if (am.var_a_bv_arr_a != null && am.var_a_bv_arr_a.length > 0) {
            return;
        }
        if (n.ar()) {
            return;
        }
        am.var_a_bv_arr_a = new bv[256];
        int n2 = 0;
        while (n2 < 256) {
            bv bv2 = new bv();
            bv2.a = new t_0[0];
            am.var_a_bv_arr_a[n2] = bv2;
            ++n2;
        }
        System.out.println(">>>>>> OFFLINE: NR_effect fallback initialized, count=256");
    }

    /*
     * Loose catch block
     */
    private static boolean ar() {
        int n2;
        FilterInputStream filterInputStream;
        InputStream inputStream;
        block38: {
            block37: {
                inputStream = null;
                filterInputStream = null;
                Class<?> clazz = a;
                if (clazz == null) {
                    try {
                        clazz = a = Class.forName("a.a.n");
                    }
                    catch (ClassNotFoundException classNotFoundException) {
                        throw new NoClassDefFoundError(classNotFoundException.getMessage());
                    }
                }
                if ((inputStream = clazz.getResourceAsStream("/update_data/effect")) != null) break block37;
                try {
                    if (filterInputStream != null) {
                        filterInputStream.close();
                    } else if (inputStream != null) {
                        inputStream.close();
                    }
                }
                catch (Exception exception) {}
                return false;
            }
            filterInputStream = new DataInputStream(inputStream);
            n2 = ((DataInputStream)filterInputStream).readUnsignedShort();
            if (n2 > 0 && n2 <= 2048) break block38;
            try {
                if (filterInputStream != null) {
                    filterInputStream.close();
                } else if (inputStream != null) {
                    inputStream.close();
                }
            }
            catch (Exception exception) {}
            return false;
        }
        bv[] bvArray = new bv[n2];
        int n3 = 0;
        while (n3 < n2) {
            bv bv2 = new bv();
            ((DataInputStream)filterInputStream).readUnsignedShort();
            int n4 = ((DataInputStream)filterInputStream).readUnsignedByte();
            bv2.a = new t_0[n4];
            int n5 = 0;
            while (n5 < n4) {
                t_0 t_02 = new t_0();
                t_02.gk = ((DataInputStream)filterInputStream).readShort();
                t_02.gi = ((DataInputStream)filterInputStream).readByte();
                t_02.gj = ((DataInputStream)filterInputStream).readByte();
                bv2.a[n5] = t_02;
                ++n5;
            }
            bvArray[n3] = bv2;
            ++n3;
        }
        am.var_a_bv_arr_a = bvArray;
        System.out.println(">>>>>> OFFLINE: bundled NR_effect loaded, count=" + n2);
        try {
            if (filterInputStream != null) {
                filterInputStream.close();
            } else if (inputStream != null) {
                inputStream.close();
            }
        }
        catch (Exception exception) {}
        return true;
        catch (Exception exception) {
            try {
                System.out.println(">>>>>> OFFLINE: bundled NR_effect failed: " + exception);
                am.var_a_bv_arr_a = null;
            }
            catch (Throwable throwable) {
                try {
                    if (filterInputStream != null) {
                        filterInputStream.close();
                    } else if (inputStream != null) {
                        inputStream.close();
                    }
                }
                catch (Exception exception2) {}
                throw throwable;
            }
            try {
                if (filterInputStream != null) {
                    filterInputStream.close();
                } else if (inputStream != null) {
                    inputStream.close();
                }
            }
            catch (Exception exception3) {}
            return false;
        }
    }
}

