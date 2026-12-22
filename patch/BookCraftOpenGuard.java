/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.a.e_0;
import a.a.y;
import patch.ModeState;

public final class BookCraftOpenGuard {
    private BookCraftOpenGuard() {
    }

    private static boolean isBookCraft() {
        int n2 = ModeState.get();
        return n2 >= 530 && n2 <= 536;
    }

    public static void safeInit() {
        if (BookCraftOpenGuard.isBookCraft()) {
            return;
        }
        y.fI();
    }

    private static void nativeOptionInit() {
    }

    private static void nativeMessage(String string) {
        System.out.println(string);
    }

    public static void reportFailure(Throwable throwable) {
        String string = throwable == null ? "Unknown" : throwable.getClass().getName();
        String string2 = throwable == null ? "" : throwable.getMessage();
        String string3 = "Loi mo bang che tao: " + string;
        if (string2 != null && string2.length() > 0) {
            if (string2.length() > 65) {
                string2 = string2.substring(0, 65);
            }
            string3 = string3 + " (" + string2 + ")";
        }
        try {
            e_0.B(string3);
        }
        catch (Throwable throwable2) {
            // empty catch block
        }
        try {
            if (throwable != null) {
                throwable.printStackTrace();
            }
        }
        catch (Throwable throwable3) {
            // empty catch block
        }
    }
}

