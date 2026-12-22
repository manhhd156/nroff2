/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.midlet.MIDlet
 */
package a;

import a.ai_0;
import a.q_0;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;
import main.GameMidlet;

public abstract class bN
extends Canvas
implements Runnable {
    public static boolean ge;

    public static void a(GameMidlet gameMidlet) {
        Display.getDisplay((MIDlet)gameMidlet).setCurrent((Displayable)ai_0.var_a_ai_0_b);
    }

    public bN() {
        this.setFullScreenMode(true);
        int n2 = super.getWidth();
        int n3 = super.getHeight();
        int n4 = n2;
        q_0.fT = n2 * n3 >= 2073600 ? 1 : (n4 * n3 >= 691200 ? 1 : (n4 * n3 > 153600 ? 1 : 1));
    }

    public int v() {
        System.out.println("DONT USE getHeight, PLEASE USE getHeightz()");
        return -1;
    }

    public int w() {
        System.out.println("DONT USE getWidth, PLEASE USE getWidthz()");
        return -1;
    }

    public final int x() {
        int n2 = super.getWidth();
        return n2 / q_0.fT + (n2 % q_0.fT == 0 ? 0 : 1);
    }

    public final int y() {
        int n2 = super.getHeight();
        return n2 / q_0.fT + (n2 % q_0.fT == 0 ? 0 : 1);
    }

    protected final void pointerDragged(int n2, int n3) {
        this.h(n2 /= q_0.fT, n3 /= q_0.fT);
    }

    protected final void pointerPressed(int n2, int n3) {
        this.i(n2 /= q_0.fT, n3 /= q_0.fT);
    }

    protected final void pointerReleased(int n2, int n3) {
        this.j(n2 /= q_0.fT, n3 /= q_0.fT);
    }

    protected abstract void h(int var1, int var2);

    protected abstract void i(int var1, int var2);

    protected abstract void j(int var1, int var2);

    protected abstract void cu();

    public void run() {
        try {
            Thread.sleep(100L);
        }
        catch (Exception exception) {}
        ge = true;
        while (ge) {
            long l2 = System.currentTimeMillis();
            this.cu();
            this.repaint();
            this.serviceRepaints();
            long l3 = System.currentTimeMillis() - l2;
            try {
                if (l3 < 9L) {
                    long l4;
                    do {
                        l4 = System.currentTimeMillis();
                        Thread.sleep(9L - l3);
                    } while (System.currentTimeMillis() - l4 < 9L - l3);
                    continue;
                }
                Thread.sleep(1L);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}

