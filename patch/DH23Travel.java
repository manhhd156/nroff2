/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.ba;
import patch.DH23Access;
import patch.KKRBridge;

public final class DH23Travel
implements Runnable {
    private static int pendingMap = -1;
    private static int pendingX;
    private static int pendingY;
    private static boolean worker;

    private DH23Travel() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean teleport(int n2, int n3, int n4) {
        if (KKRBridge.teleport(n2, n3, n4)) {
            DH23Travel.clearIf(n2);
            return true;
        }
        if (n2 != 186 && n2 != 52) {
            return false;
        }
        Class<DH23Travel> clazz = DH23Travel.class;
        synchronized (DH23Travel.class) {
            pendingMap = n2;
            pendingX = n3;
            pendingY = n4;
            if (!worker) {
                worker = true;
                new Thread(new DH23Travel()).start();
            }
            // ** MonitorExit[var3_3] (shouldn't be in output)
            return true;
        }
    }

    private static synchronized void clearIf(int n2) {
        if (pendingMap == n2) {
            pendingMap = -1;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void run() {
        for (int i = 0; i < 50; ++i) {
            Class<DH23Travel> clazz = DH23Travel.class;
            // MONITORENTER : patch.DH23Travel.class
            int n2 = pendingMap;
            int n3 = pendingX;
            int n4 = pendingY;
            if (n2 < 0) {
                worker = false;
                // MONITOREXIT : clazz
                return;
            }
            // MONITOREXIT : clazz
            int n5 = ba.pU;
            if (n5 == n2) {
                Class<DH23Travel> clazz2 = DH23Travel.class;
                // MONITORENTER : patch.DH23Travel.class
                pendingMap = -1;
                worker = false;
                // MONITOREXIT : clazz2
                return;
            }
            if (n2 == 186 && n5 != 52 && n5 != 186 || n2 == 52 && n5 != 186 && n5 != 52) {
                Class<DH23Travel> clazz3 = DH23Travel.class;
                // MONITORENTER : patch.DH23Travel.class
                pendingMap = -1;
                worker = false;
                // MONITOREXIT : clazz3
                return;
            }
            try {
                Thread.sleep(100L);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (!KKRBridge.teleport(n2, n3, n4)) continue;
            Class<DH23Travel> clazz4 = DH23Travel.class;
            // MONITORENTER : patch.DH23Travel.class
            pendingMap = -1;
            worker = false;
            // MONITOREXIT : clazz4
            return;
        }
        Class<DH23Travel> clazz = DH23Travel.class;
        // MONITORENTER : patch.DH23Travel.class
        pendingMap = -1;
        worker = false;
        // MONITOREXIT : clazz
        try {
            DH23Access.message("Khong the tai san dau, hay thu lai.");
            return;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

