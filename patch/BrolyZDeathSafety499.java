/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.BrolyZChase215;
import patch.BrolyZEraserBlow215;
import patch.BrolyZEraserCannon215;
import patch.BrolyZGiganticClaw215;
import patch.BrolyZGiganticStrike215;
import patch.BrolyZLariatExpress215;
import patch.BrolyZReaction215;
import patch.BrolyZWorldBoss215;

public final class BrolyZDeathSafety499 {
    private static c_0 lastCleaned;

    private BrolyZDeathSafety499() {
    }

    public static void onNativeBossDead(c_0 c_02) {
        if (c_02 == null || !BrolyZWorldBoss215.isBossActor(c_02)) {
            return;
        }
        BrolyZWorldBoss215.onBossDead(c_02);
    }

    public static synchronized void resetTransient() {
        try {
            BrolyZGiganticClaw215.reset();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BrolyZGiganticStrike215.reset();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BrolyZLariatExpress215.reset();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BrolyZEraserBlow215.reset();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BrolyZEraserCannon215.reset();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BrolyZChase215.reset();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            BrolyZReaction215.reset();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized void cleanup(c_0 c_02) {
        if (c_02 == null || !BrolyZWorldBoss215.isBossActor(c_02)) {
            return;
        }
        if (lastCleaned == c_02) {
            return;
        }
        lastCleaned = c_02;
        BrolyZDeathSafety499.resetTransient();
    }
}

