/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.midlet.MIDlet
 */
package main;

import a.a.r_0;
import a.ai_0;
import a.aw_0;
import a.bN;
import a.g_0;
import a.p_0;
import javax.microedition.midlet.MIDlet;
import patch.BrolyZPersistence215;

public class GameMidlet
extends MIDlet {
    public static String var_java_lang_String_a;
    public static int var_int_a;
    public static String var_java_lang_String_b;
    public static int var_int_b;
    public static int c;
    private static ai_0 var_a_ai_0_a;
    public static GameMidlet var_main_GameMidlet_a;
    private static boolean var_boolean_a;
    public static boolean var_boolean_b;

    static {
        var_java_lang_String_a = "112.213.94.23";
        var_int_a = 14445;
        c = 248;
    }

    public GameMidlet() {
        var_main_GameMidlet_a = this;
    }

    protected void destroyApp(boolean bl2) {
        BrolyZPersistence215.flush();
        r_0.a().as();
    }

    protected void pauseApp() {
        BrolyZPersistence215.flush();
        r_0.a().as();
    }

    public void startApp() {
        if (!var_boolean_a) {
            ai_0 ai_02 = var_a_ai_0_a = new ai_0();
            r_0.a().fK();
            System.out.println("[OFFLINE] bootstrap state loaded");
            new Thread(ai_02).start();
            aw_0.a().a(g_0.a());
            aw_0.b().a(g_0.a());
            aw_0.b().eW = false;
            p_0.aO();
            p_0.aM();
            ai_0.var_a_aG_a = new p_0();
            bN.a(var_main_GameMidlet_a);
            System.out.println(">> OFFLINE: splash routing (create-char or enter-game at frame 150)");
            var_boolean_a = true;
        }
    }

    public final void a() {
        BrolyZPersistence215.flush();
        r_0.a().as();
        bN.ge = false;
        System.gc();
        this.notifyDestroyed();
    }
}

