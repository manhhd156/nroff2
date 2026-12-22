/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.TextBox
 */
package a;

import a.aA;
import a.ai_0;
import a.bN;
import a.bj;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextBox;
import main.GameMidlet;

/*
 * Renamed from a.ag
 */
final class ag_0
implements CommandListener {
    private bj d;
    private final TextBox a;

    ag_0(bj bj2, TextBox textBox) {
        this.d = bj2;
        this.a = textBox;
    }

    public final void a(Command command, Displayable displayable) {
        if (command.getLabel().equals(aA.cs)) {
            this.d.t(this.a.getString());
        }
        bN.a(GameMidlet.var_main_GameMidlet_a);
        ai_0.var_a_ai_0_b.setFullScreenMode(true);
        this.d.fz = true;
    }

    public void commandAction(Command command, Displayable displayable) {
        this.a(command, displayable);
    }
}

