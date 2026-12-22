/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
package a;

import a.u_0;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Renamed from a.Q
 */
public final class q_0 {
    public Graphics a;
    public static int fT = 1;

    public final void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.a.fillArc(n2 *= fT, n3 *= fT, n4 *= fT, n5 *= fT, 0, 360);
    }

    public final void a(Image image, int n2, int n3, int n4) {
        if (image != null) {
            this.a.drawImage(image, n2 *= fT, n3 *= fT, n4);
        }
    }

    public final void a(Image image, float f, float f2, int n2) {
        if (image != null) {
            float f3 = f * (float)fT;
            float f4 = f2 * (float)fT;
            this.a.drawImage(image, (int)f3, (int)f4, n2);
        }
    }

    public final void b(int n2, int n3, int n4, int n5) {
        this.a.drawLine(n2 *= fT, n3 *= fT, n4 *= fT, n5 *= fT);
    }

    public final void a(int n2, int n3, int n4, int n5, int n6) {
        this.a.setColor(n6);
        this.a.fillRect(n2 *= fT, n3 *= fT, n4 *= fT, n5 *= fT);
    }

    public final void c(int n2, int n3, int n4, int n5) {
        this.e(n2, n3, n4, n5);
    }

    public final void d(int n2, int n3, int n4, int n5) {
        this.e(n2, n3, 1, n5);
        this.e(n2 + n4, n3, 1, n5);
        this.e(n2, n3, n4, 1);
        this.e(n2, n3 + n5, n4 + 1, 1);
    }

    public final void a(Image image, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        if (image != null) {
            this.a.drawRegion(image, n2 *= fT, n3 *= fT, n4 *= fT, n5 *= fT, n6, n7 *= fT, n8 *= fT, n9);
        }
    }

    public final void b(Image image, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        if (image != null) {
            this.a(image, 0, n3, n4, n5, n6, n7, n8, n9);
        }
    }

    public final void a(Image image, int n2, int n3, int n4, int n5) {
        int n6 = 0;
        while (n6 < n4 / q_0.a(image) + 1) {
            int n7 = 0;
            while (n7 < n5 / q_0.b(image) + 1) {
                this.a.drawImage(image, 0 + n6 * q_0.a(image), 0 + n7 * q_0.b(image), 0);
                ++n7;
            }
            ++n6;
        }
    }

    public static int a(float f, int n2, int n3) {
        u_0.c("blend color");
        f = n3 >> 16 & 0xFF;
        float f2 = n3 >> 8 & 0xFF;
        float f3 = n3 & 0xFF;
        f *= 0.4f;
        float f4 = f2 * 0.4f;
        float f5 = f3 * 0.4f;
        if (f > 255.0f) {
            f = 255.0f;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f4 > 255.0f) {
            f4 = 255.0f;
        }
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > 255.0f) {
            f5 = 255.0f;
        }
        return 0xFF000000 | (int)f << 16 | (int)f4 << 8 | (int)f5 & 0xFF;
    }

    public final void e(int n2, int n3, int n4, int n5) {
        this.a.fillRect(n2 *= fT, n3 *= fT, n4 *= fT, n5 *= fT);
    }

    public final int i() {
        return this.a.getTranslateX() / fT;
    }

    public final int j() {
        return this.a.getTranslateY() / fT;
    }

    public final void f(int n2, int n3, int n4, int n5) {
        this.a.setClip(n2 *= fT, n3 *= fT, n4 *= fT, n5 *= fT);
    }

    public final int k() {
        return this.a.getClipX();
    }

    public final int l() {
        return this.a.getClipY();
    }

    public final int m() {
        return this.a.getClipWidth();
    }

    public final int n() {
        return this.a.getClipHeight();
    }

    public final void p(int n2) {
        this.a.setColor(n2);
    }

    public final void e(int n2, int n3) {
        this.a.translate(n2 *= fT, n3 *= fT);
    }

    public static int a(Image image) {
        if (image == null) {
            return 0;
        }
        return image.getWidth() / fT;
    }

    public static int b(Image image) {
        if (image == null) {
            return 0;
        }
        return image.getHeight() / fT;
    }

    public static int c(Image image) {
        return image.getWidth();
    }

    public static int d(Image image) {
        return image.getHeight();
    }
}

