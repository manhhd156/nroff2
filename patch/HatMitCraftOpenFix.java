/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.midlet.MIDlet
 */
package patch;

import a.O;
import a.a.e_0;
import a.a.j_0;
import a.aD;
import a.ai_0;
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;
import main.GameMidlet;
import patch.BookCraftOpenGuard;
import patch.ModeState;

public final class HatMitCraftOpenFix
implements Runnable {
    private static final int MAX_RETRIES = 3;
    private final aD menuControl;
    private final O menu;
    private final int craftMode;
    private int retries;

    private HatMitCraftOpenFix(aD aD2, O o) {
        this.menuControl = aD2;
        this.menu = o;
        this.craftMode = -1;
    }

    private HatMitCraftOpenFix(int n2) {
        this.menuControl = null;
        this.menu = null;
        this.craftMode = n2;
    }

    private static boolean queue(Runnable runnable) {
        try {
            GameMidlet gameMidlet = GameMidlet.var_main_GameMidlet_a;
            if (gameMidlet == null) {
                return false;
            }
            Display display = Display.getDisplay((MIDlet)gameMidlet);
            if (display == null) {
                return false;
            }
            display.callSerially(runnable);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static void report(String string) {
        try {
            e_0.B(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void showMenu(aD aD2, O o) {
        HatMitCraftOpenFix hatMitCraftOpenFix = new HatMitCraftOpenFix(aD2, o);
        if (!HatMitCraftOpenFix.queue(hatMitCraftOpenFix)) {
            hatMitCraftOpenFix.run();
        }
    }

    public static void open(int n2) {
        HatMitCraftOpenFix hatMitCraftOpenFix = new HatMitCraftOpenFix(n2);
        if (!HatMitCraftOpenFix.queue(hatMitCraftOpenFix)) {
            hatMitCraftOpenFix.run();
        }
    }

    @Override
    public void run() {
        if (this.craftMode < 0) {
            if (this.menuControl == null || this.menu == null) {
                HatMitCraftOpenFix.report("Khong the mo menu Ba Hat Mit");
                return;
            }
            try {
                if (this.menuControl.ew && this.retries++ < 3 && HatMitCraftOpenFix.queue(this)) {
                    return;
                }
                this.menuControl.ew = false;
                this.menuControl.a(this.menu);
                if (!this.menuControl.ew) {
                    HatMitCraftOpenFix.report("Khong the hien thi menu Ba Hat Mit");
                }
            }
            catch (Throwable throwable) {
                HatMitCraftOpenFix.report("Loi khi mo menu Ba Hat Mit");
            }
            return;
        }
        try {
            aD aD2 = ai_0.var_a_aD_a;
            if (aD2 != null && aD2.ew && this.retries++ < 3 && HatMitCraftOpenFix.queue(this)) {
                return;
            }
            if (aD2 != null) {
                aD2.ew = false;
            }
            try {
                j_0.d();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            j_0.ap(this.craftMode);
            if (ModeState.get() != this.craftMode) {
                HatMitCraftOpenFix.report("Che do che tao khong duoc mo, vui long thu lai");
            }
        }
        catch (Throwable throwable) {
            BookCraftOpenGuard.reportFailure(throwable);
        }
    }
}

