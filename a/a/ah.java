/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.media.Manager
 *  javax.microedition.media.Player
 *  javax.microedition.media.control.VolumeControl
 */
package a.a;

import a.ai_0;
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public final class ah {
    private static final int Hw = 39;
    private static final int Hx = 3;
    private static final Player[] var_javax_microedition_media_Player_arr_a;
    private static final InputStream[] var_java_io_InputStream_arr_a;
    private static final Player[] var_javax_microedition_media_Player_arr_b;
    private static final InputStream[] var_java_io_InputStream_arr_b;
    private static final boolean[] p;
    private static int Hy;
    private static int Hz;
    static Class var_java_lang_Class_a;

    static {
        var_javax_microedition_media_Player_arr_a = new Player[39];
        var_java_io_InputStream_arr_a = new InputStream[39];
        var_javax_microedition_media_Player_arr_b = new Player[3];
        var_java_io_InputStream_arr_b = new InputStream[3];
        p = new boolean[3];
        Hy = -1;
        Hz = -1;
    }

    private ah() {
    }

    public static void eu() {
    }

    public static void d() {
    }

    public static void s(int n2, int n3) {
        if (!ah.bd() || n2 < 0 || n2 >= 39) {
            return;
        }
        Player player = ah.a(n2, n3);
        if (player == null) {
            return;
        }
        try {
            if (player.getState() == 400) {
                return;
            }
            ah.a(player, n3, true);
            player.start();
        }
        catch (Throwable throwable) {
            System.out.println("[SOUND] effect start failed id=" + n2 + " " + throwable);
            ah.bl(n2);
        }
    }

    public static void A(int n2, int n3) {
        block5: {
            if (!ah.bd() || n2 < 0 || n2 >= 3) {
                return;
            }
            Player player = ah.a(n2, false, n3);
            if (player == null) {
                return;
            }
            Hz = n2;
            try {
                if (player.getState() == 400) {
                    return;
                }
                ah.a(player, n3, true);
                player.start();
            }
            catch (Throwable throwable) {
                System.out.println("[SOUND] music start failed id=" + n2 + " " + throwable);
                ah.bm(n2);
                if (Hz != n2) break block5;
                Hz = -1;
            }
        }
    }

    public static void B(int n2, int n3) {
        block5: {
            if (!ah.bd() || n2 < 0 || n2 >= 3) {
                return;
            }
            Player player = ah.a(n2, true, n3);
            if (player == null) {
                return;
            }
            Hy = n2;
            try {
                if (player.getState() == 400) {
                    return;
                }
                ah.a(player, n3, true);
                player.start();
            }
            catch (Throwable throwable) {
                System.out.println("[SOUND] loop start failed id=" + n2 + " " + throwable);
                ah.bm(n2);
                if (Hy != n2) break block5;
                Hy = -1;
            }
        }
    }

    public static boolean aJ(int n2) {
        if (n2 < 0 || n2 >= 3) {
            return false;
        }
        Player player = var_javax_microedition_media_Player_arr_b[n2];
        return Hy == n2 && player != null && player.getState() == 400;
    }

    public static boolean bc() {
        if (Hz < 0 || Hz >= 3) {
            return false;
        }
        Player player = var_javax_microedition_media_Player_arr_b[Hz];
        return player != null && player.getState() == 400;
    }

    public static void fa() {
        if (Hz < 0 || Hz >= 3) {
            return;
        }
        Player player = var_javax_microedition_media_Player_arr_b[Hz];
        if (player != null && player.getState() == 400) {
            try {
                player.stop();
            }
            catch (Throwable throwable) {}
        }
    }

    public static void fb() {
        if (!ah.bd() || Hz < 0 || Hz >= 3) {
            return;
        }
        Player player = var_javax_microedition_media_Player_arr_b[Hz];
        if (player == null) {
            return;
        }
        try {
            if (player.getState() != 400) {
                ah.a(player);
                ah.a(player, 21);
                player.start();
            }
        }
        catch (Throwable throwable) {
            System.out.println("[SOUND] airship resume failed " + throwable);
            ah.bm(Hz);
            Hz = -1;
        }
    }

    public static void iN() {
        int n2 = 0;
        while (n2 < 39) {
            ah.b(var_javax_microedition_media_Player_arr_a[n2]);
            ++n2;
        }
        n2 = 0;
        while (n2 < 3) {
            ah.b(var_javax_microedition_media_Player_arr_b[n2]);
            ++n2;
        }
        Hy = -1;
        Hz = -1;
    }

    private static boolean bd() {
        return ai_0.cz;
    }

    private static Player a(int n2, int n3) {
        Player player = var_javax_microedition_media_Player_arr_a[n2];
        if (player != null && player.getState() != 0) {
            ah.a(player, n3);
            return player;
        }
        a a2 = ah.a("/sound/" + n2 + ".wav", false, n3);
        if (a2 == null) {
            return null;
        }
        ah.var_javax_microedition_media_Player_arr_a[n2] = a2.var_javax_microedition_media_Player_a;
        ah.var_java_io_InputStream_arr_a[n2] = a2.var_java_io_InputStream_a;
        return a2.var_javax_microedition_media_Player_a;
    }

    private static Player a(int n2, boolean bl2, int n3) {
        a a2;
        Player player = var_javax_microedition_media_Player_arr_b[n2];
        if (player != null && player.getState() != 0 && p[n2] == bl2) {
            ah.a(player, n3);
            return player;
        }
        if (player != null) {
            ah.bm(n2);
        }
        if ((a2 = ah.a("/music/" + n2 + ".wav", bl2, n3)) == null) {
            return null;
        }
        ah.var_javax_microedition_media_Player_arr_b[n2] = a2.var_javax_microedition_media_Player_a;
        ah.var_java_io_InputStream_arr_b[n2] = a2.var_java_io_InputStream_a;
        ah.p[n2] = bl2;
        return a2.var_javax_microedition_media_Player_a;
    }

    private static a a(String string, boolean bl2, int n2) {
        a a2 = ah.a(string, "audio/x-wav", bl2, n2);
        if (a2 != null) {
            return a2;
        }
        return ah.a(string, "audio/wav", bl2, n2);
    }

    private static a a(String string, String string2, boolean bl2, int n2) {
        Player player;
        InputStream inputStream;
        block8: {
            inputStream = null;
            player = null;
            try {
                Class<?> clazz = var_java_lang_Class_a;
                if (clazz == null) {
                    try {
                        clazz = var_java_lang_Class_a = Class.forName("a.a.ah");
                    }
                    catch (ClassNotFoundException classNotFoundException) {
                        throw new NoClassDefFoundError(classNotFoundException.getMessage());
                    }
                }
                if ((inputStream = clazz.getResourceAsStream(string)) != null) break block8;
                return null;
            }
            catch (Throwable throwable) {
                System.out.println("[SOUND] create failed " + string + " " + string2 + " " + throwable);
                ah.c(player);
                ah.a(inputStream);
                return null;
            }
        }
        player = Manager.createPlayer((InputStream)inputStream, (String)string2);
        player.realize();
        player.prefetch();
        if (bl2) {
            player.setLoopCount(-1);
        }
        ah.a(player, n2);
        return new a(player, inputStream);
    }

    private static void a(Player player, int n2, boolean bl2) throws Exception {
        ah.a(player);
        if (bl2) {
            try {
                player.setMediaTime(0L);
            }
            catch (Throwable throwable) {}
        }
        ah.a(player, n2);
    }

    private static void a(Player player) throws Exception {
        int n2 = player.getState();
        if (n2 == 100) {
            player.realize();
            n2 = player.getState();
        }
        if (n2 == 200) {
            player.prefetch();
        }
    }

    private static void a(Player player, int n2) {
        block8: {
            if (player == null) {
                return;
            }
            if (n2 < 0) {
                n2 = 0;
            }
            if (n2 > 100) {
                n2 = 100;
            }
            try {
                VolumeControl volumeControl = (VolumeControl)player.getControl("VolumeControl");
                if (volumeControl == null) {
                    volumeControl = (VolumeControl)player.getControl("javax.microedition.media.control.VolumeControl");
                }
                if (volumeControl == null) break block8;
                try {
                    volumeControl.setMute(false);
                }
                catch (Throwable throwable) {}
                volumeControl.setLevel(ah.aP(n2));
            }
            catch (Throwable throwable) {}
        }
    }

    private static int aP(int n2) {
        if (n2 <= 0) {
            return 0;
        }
        int n3 = 30 + n2 * 70 / 100;
        if (n3 > 100) {
            n3 = 100;
        }
        return n3;
    }

    private static void b(Player player) {
        if (player == null || player.getState() == 0) {
            return;
        }
        try {
            if (player.getState() == 400) {
                player.stop();
            }
        }
        catch (Throwable throwable) {}
        try {
            player.setMediaTime(0L);
        }
        catch (Throwable throwable) {}
    }

    private static void bl(int n2) {
        if (n2 < 0 || n2 >= 39) {
            return;
        }
        ah.c(var_javax_microedition_media_Player_arr_a[n2]);
        ah.a(var_java_io_InputStream_arr_a[n2]);
        ah.var_javax_microedition_media_Player_arr_a[n2] = null;
        ah.var_java_io_InputStream_arr_a[n2] = null;
    }

    private static void bm(int n2) {
        if (n2 < 0 || n2 >= 3) {
            return;
        }
        ah.c(var_javax_microedition_media_Player_arr_b[n2]);
        ah.a(var_java_io_InputStream_arr_b[n2]);
        ah.var_javax_microedition_media_Player_arr_b[n2] = null;
        ah.var_java_io_InputStream_arr_b[n2] = null;
        ah.p[n2] = false;
    }

    private static void c(Player player) {
        if (player == null) {
            return;
        }
        try {
            player.stop();
        }
        catch (Throwable throwable) {}
        try {
            player.deallocate();
        }
        catch (Throwable throwable) {}
        try {
            player.close();
        }
        catch (Throwable throwable) {}
    }

    private static void a(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
        }
        catch (Exception exception) {}
    }

    private static final class a {
        final Player var_javax_microedition_media_Player_a;
        final InputStream var_java_io_InputStream_a;

        a(Player player, InputStream inputStream) {
            this.var_javax_microedition_media_Player_a = player;
            this.var_java_io_InputStream_a = inputStream;
        }
    }
}

