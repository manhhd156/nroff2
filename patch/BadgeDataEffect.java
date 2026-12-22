/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.af;
import a.i_0;
import a.q_0;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

public final class BadgeDataEffect {
    private static int cachedEffect = Integer.MIN_VALUE;
    private static int cachedScale = -1;
    private static Image image;
    private static short[] dx;
    private static short[] dy;
    private static short[] sequence;

    private BadgeDataEffect() {
    }

    private static void reset() {
        image = null;
        dx = null;
        dy = null;
        sequence = null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private static boolean load(int n2) {
        int n3;
        int n4;
        int n5;
        FilterInputStream filterInputStream;
        InputStream inputStream;
        block43: {
            block42: {
                block41: {
                    int n6 = q_0.fT;
                    if (n6 < 1 || n6 > 4) {
                        n6 = 1;
                    }
                    if (n2 == cachedEffect && n6 == cachedScale && image != null && sequence != null) {
                        return true;
                    }
                    cachedEffect = n2;
                    cachedScale = n6;
                    BadgeDataEffect.reset();
                    inputStream = null;
                    filterInputStream = null;
                    image = af.c("/effectdata/" + n2 + "/img.png");
                    inputStream = i_0.a("/x" + n6 + "/effectdata/" + n2 + "/data");
                    if (image != null && inputStream != null) break block41;
                    boolean bl2 = false;
                    try {
                        if (filterInputStream != null) {
                            filterInputStream.close();
                        } else if (inputStream != null) {
                            inputStream.close();
                        }
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    return bl2;
                }
                filterInputStream = new DataInputStream(inputStream);
                int n7 = ((DataInputStream)filterInputStream).readByte();
                for (n5 = 0; n5 < n7; ++n5) {
                    ((DataInputStream)filterInputStream).readByte();
                    ((DataInputStream)filterInputStream).readUnsignedByte();
                    ((DataInputStream)filterInputStream).readUnsignedByte();
                    ((DataInputStream)filterInputStream).readUnsignedByte();
                    ((DataInputStream)filterInputStream).readUnsignedByte();
                }
                n5 = ((DataInputStream)filterInputStream).readShort();
                if (n5 > 0) break block42;
                boolean bl3 = false;
                try {
                    if (filterInputStream != null) {
                        filterInputStream.close();
                    } else if (inputStream != null) {
                        inputStream.close();
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                return bl3;
            }
            dx = new short[n5];
            dy = new short[n5];
            for (n4 = 0; n4 < n5; ++n4) {
                n3 = ((DataInputStream)filterInputStream).readByte();
                short s = 0;
                short s2 = 0;
                for (int i = 0; i < n3; ++i) {
                    short s3 = ((DataInputStream)filterInputStream).readShort();
                    short s4 = ((DataInputStream)filterInputStream).readShort();
                    ((DataInputStream)filterInputStream).readByte();
                    if (i != 0) continue;
                    s = s3;
                    s2 = s4;
                }
                BadgeDataEffect.dx[n4] = s;
                BadgeDataEffect.dy[n4] = s2;
            }
            n4 = ((DataInputStream)filterInputStream).readShort();
            if (n4 > 0) break block43;
            n3 = 0;
            try {
                if (filterInputStream != null) {
                    filterInputStream.close();
                } else if (inputStream != null) {
                    inputStream.close();
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return n3 != 0;
        }
        sequence = new short[n4];
        for (n3 = 0; n3 < n4; ++n3) {
            BadgeDataEffect.sequence[n3] = ((DataInputStream)filterInputStream).readShort();
        }
        n3 = 1;
        try {
            if (filterInputStream != null) {
                filterInputStream.close();
            } else if (inputStream != null) {
                inputStream.close();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return n3 != 0;
        catch (Throwable throwable) {
            try {
                BadgeDataEffect.reset();
                n5 = 0;
                return n5 != 0;
            }
            catch (Throwable throwable2) {
                throw throwable2;
            }
            finally {
                try {
                    if (filterInputStream != null) {
                        filterInputStream.close();
                    } else if (inputStream != null) {
                        inputStream.close();
                    }
                }
                catch (Throwable throwable3) {}
            }
        }
    }

    public static boolean draw(int n2, q_0 q_02, int n3, int n4) {
        try {
            if (!BadgeDataEffect.load(n2)) {
                return false;
            }
            int n5 = (int)(System.currentTimeMillis() / 105L % (long)sequence.length);
            short s = sequence[n5];
            if (s < 0 || s >= dx.length) {
                s = 0;
            }
            q_02.a(image, n3 + dx[s], n4 + dy[s], 33);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}

