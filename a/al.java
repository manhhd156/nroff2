/*
 * Decompiled with CFR 0.152.
 */
package a;

import a.aK;
import a.aq;

public final class al {
    public static aq e = new aq("VSKILL");

    public static void b(aK aK2) {
        e.put(new Short(aK2.Q), aK2);
    }

    public static aK a(short s) {
        return (aK)e.get(new Short(s));
    }
}

