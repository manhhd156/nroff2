/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.j_0;
import java.io.InputStream;
import java.util.Random;
import java.util.Vector;

/*
 * Renamed from a.i
 */
public class i_0 {
    private Random a;
    Vector b;
    private int[] q;

    public i_0(int n2, int n3, int n4, int n5) {
        this.a = new Random();
        this.b = new Vector();
        this.q = new int[]{0xFF0000, 0xFFFF00, 65280, 0xFFFFFF, 255, 65535, 0xF0F0F0, 0xC0C0C0};
        int n6 = 0;
        while (n6 < 72) {
            this.b.addElement(new j_0(n2, n3, Math.abs(this.a.nextInt() % 8) + 3, n6 * 5, this.q[Math.abs(this.a.nextInt() % this.q.length)]));
            ++n6;
        }
    }

    public i_0() {
    }

    public static InputStream a(String string) {
        return "".getClass().getResourceAsStream(string);
    }
}

