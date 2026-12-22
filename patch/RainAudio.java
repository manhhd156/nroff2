/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.media.Control
 *  javax.microedition.media.Manager
 *  javax.microedition.media.Player
 *  javax.microedition.media.control.VolumeControl
 */
package patch;

import a.ai_0;
import java.io.InputStream;
import javax.microedition.media.Control;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public final class RainAudio {
    private static Player player;
    private static InputStream stream;
    private static boolean active;

    private RainAudio() {
    }

    public static void sync(boolean bl2) {
        if (!ai_0.cz) {
            RainAudio.stop();
            return;
        }
        if (bl2) {
            if (!active) {
                RainAudio.start();
            }
        } else if (active || player != null) {
            RainAudio.stop();
        }
    }

    private static void start() {
        try {
            stream = Class.forName("patch.RainAudio").getResourceAsStream("/music/1.wav");
            if (stream == null) {
                return;
            }
            player = Manager.createPlayer((InputStream)stream, (String)"audio/x-wav");
            player.realize();
            player.prefetch();
            player.setLoopCount(-1);
            Control control = player.getControl("VolumeControl");
            if (control instanceof VolumeControl) {
                ((VolumeControl)control).setLevel(30);
            }
            player.start();
            active = true;
        }
        catch (Throwable throwable) {
            RainAudio.stop();
        }
    }

    public static void stop() {
        Player player = RainAudio.player;
        RainAudio.player = null;
        active = false;
        if (player != null) {
            try {
                player.stop();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                player.close();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        InputStream inputStream = stream;
        stream = null;
        if (inputStream != null) {
            try {
                inputStream.close();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }
}

