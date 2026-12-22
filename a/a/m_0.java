/*
 * Decompiled with CFR 0.152.
 */
package a.a;

import a.a.H;
import a.a.e_0;
import a.a.l_0;
import a.a.n_0;
import a.a.r_0;
import a.aE;
import a.ai_0;
import a.bl_0;
import patch.PowerLimit;
import patch.SatelliteSystem;
import patch.SaveIsolation;
import patch.SaveV6Extras;
import patch.SingleSaveBridge;

/*
 * Renamed from a.a.M
 */
public final class m_0
implements aE {
    private static final m_0 a = new m_0();
    private static final int zg = 4;
    private static final int zh = 5;
    private H d;

    private m_0() {
    }

    public static void fr() {
        a.gj();
    }

    public void a(int n2, Object object) {
        if (n2 == 4) {
            this.gk();
            return;
        }
        if (n2 == 5) {
            SaveV6Extras.clearPending();
            ai_0.var_a_ak_0_a = null;
            this.d = null;
        }
    }

    private void gj() {
        SaveIsolation.resetUi();
        try {
            String string = "";
            if (r_0.a().au()) {
                string = n_0.e(r_0.a().var_a_a_H_b);
            }
            l_0.B(string);
            System.out.println(">>>> OFFLINE SAVE CODE: editor chars=" + string.length());
        }
        catch (Throwable throwable) {
            e_0.B(throwable.getMessage() == null ? "Kh\u00f4ng th\u1ec3 t\u1ea1o m\u00e3 save" : throwable.getMessage());
        }
    }

    static void C(String string) {
        try {
            m_0.a.d = n_0.a(string);
            String string2 = "Kh\u00f4i ph\u1ee5c nh\u00e2n v\u1eadt " + m_0.a.d.r + "?\nS\u1ee9c m\u1ea1nh: " + m_0.a.d.bT + "\nNhi\u1ec7m v\u1ee5: " + m_0.a.d.yk + "\nMap: " + m_0.a.d.vP;
            ai_0.b(string2, new bl_0("Kh\u00f4i ph\u1ee5c", a, 4, null), new bl_0("T\u1eeb ch\u1ed1i", a, 5, null));
        }
        catch (Throwable throwable) {
            m_0.a.d = null;
            e_0.B(throwable.getMessage() == null ? "M\u00e3 save kh\u00f4ng h\u1ee3p l\u1ec7" : throwable.getMessage());
        }
    }

    private void gk() {
        SaveIsolation.resetUi();
        ai_0.var_a_ak_0_a = null;
        H h = this.d;
        this.d = null;
        if (h == null) {
            e_0.B("Kh\u00f4ng c\u00f2n d\u1eef li\u1ec7u \u0111\u1ec3 kh\u00f4i ph\u1ee5c");
            return;
        }
        SatelliteSystem.accountReset();
        PowerLimit.accountReset();
        if (!SingleSaveBridge.commit(h)) {
            e_0.B("Kh\u00f4ng th\u1ec3 ghi save v\u00e0o RMS");
            return;
        }
        ai_0.var_a_aX_a.dO();
        SaveV6Extras.applyRuntimeVitals();
        e_0.B("\u0110\u00e3 kh\u00f4i ph\u1ee5c nh\u00e2n v\u1eadt " + h.r);
        System.out.println(">>>> OFFLINE SAVE CODE: imported name=" + h.r);
    }
}

