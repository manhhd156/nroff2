/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package a.a;

import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

public final class R {
    private static final int zi = 1397313586;
    private static boolean gU;
    private static short[] w;
    private static short[] x;
    private static int[] db;
    private static int[] dc;
    static Class a;

    private R() {
    }

    public static Image e(String string) {
        int n2 = R.c(string);
        if (n2 < 0 || !R.aE()) {
            return null;
        }
        byte[] byArray = R.a(n2);
        if (byArray == null) {
            return null;
        }
        try {
            return Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
        }
        catch (Exception exception) {
            return null;
        }
    }

    private static int c(String string) {
        if (string == null) {
            return -1;
        }
        String string2 = "/SmallImage/Small";
        int n2 = string.indexOf(string2);
        int n3 = string.length() - 4;
        if (n2 < 0 || n3 <= n2 + string2.length()) {
            return -1;
        }
        if (string.charAt(n3) != '.' || string.charAt(n3 + 1) != 'p' || string.charAt(n3 + 2) != 'n' || string.charAt(n3 + 3) != 'g') {
            return -1;
        }
        try {
            return Integer.parseInt(string.substring(n2 + string2.length(), n3));
        }
        catch (Exception exception) {
            return -1;
        }
    }

    /*
     * Loose catch block
     */
    private static boolean aE() {
        FilterInputStream filterInputStream;
        block27: {
            block25: {
                block26: {
                    InputStream inputStream;
                    block23: {
                        block24: {
                            if (gU) {
                                return w != null;
                            }
                            gU = true;
                            filterInputStream = null;
                            Class<?> clazz = a;
                            if (clazz == null) {
                                try {
                                    clazz = a = Class.forName("a.a.R");
                                }
                                catch (ClassNotFoundException classNotFoundException) {
                                    throw new NoClassDefFoundError(classNotFoundException.getMessage());
                                }
                            }
                            if ((inputStream = clazz.getResourceAsStream("/x1/smallimage.idx")) != null) break block23;
                            if (filterInputStream == null) break block24;
                            try {
                                filterInputStream.close();
                            }
                            catch (Exception exception) {}
                        }
                        return false;
                    }
                    filterInputStream = new DataInputStream(inputStream);
                    if (((DataInputStream)filterInputStream).readInt() == 1397313586) break block25;
                    if (filterInputStream == null) break block26;
                    try {
                        filterInputStream.close();
                    }
                    catch (Exception exception) {}
                }
                return false;
            }
            int n2 = ((DataInputStream)filterInputStream).readUnsignedShort();
            ((DataInputStream)filterInputStream).readInt();
            w = new short[n2];
            x = new short[n2];
            db = new int[n2];
            dc = new int[n2];
            int n3 = 0;
            while (n3 < n2) {
                R.w[n3] = ((DataInputStream)filterInputStream).readShort();
                R.x[n3] = ((DataInputStream)filterInputStream).readShort();
                R.db[n3] = ((DataInputStream)filterInputStream).readInt();
                R.dc[n3] = ((DataInputStream)filterInputStream).readInt();
                ++n3;
            }
            if (filterInputStream == null) break block27;
            try {
                filterInputStream.close();
            }
            catch (Exception exception) {}
        }
        return true;
        catch (Exception exception) {
            block28: {
                try {
                    w = null;
                    x = null;
                    db = null;
                    dc = null;
                    if (filterInputStream == null) break block28;
                }
                catch (Throwable throwable) {
                    if (filterInputStream != null) {
                        try {
                            filterInputStream.close();
                        }
                        catch (Exception exception2) {}
                    }
                    throw throwable;
                }
                try {
                    filterInputStream.close();
                }
                catch (Exception exception3) {}
            }
            return false;
        }
    }

    private static int V(int n2) {
        int n3 = 0;
        int n4 = w.length - 1;
        while (n3 <= n4) {
            int n5 = n3 + n4 >>> 1;
            int n6 = w[n5] & 0xFFFF;
            if (n6 == n2) {
                return n5;
            }
            if (n6 < n2) {
                n3 = n5 + 1;
                continue;
            }
            n4 = n5 - 1;
        }
        return -1;
    }

    /*
     * Exception decompiling
     */
    private static byte[] a(int var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[TRYBLOCK]], but top level block is 18[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static boolean a(InputStream inputStream, int n2) throws Exception {
        while (n2 > 0) {
            long l2 = inputStream.skip(n2);
            if (l2 > 0L) {
                n2 -= (int)l2;
                continue;
            }
            if (inputStream.read() >= 0) {
                --n2;
                continue;
            }
            return false;
        }
        return true;
    }
}

