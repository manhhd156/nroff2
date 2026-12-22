/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import a.q_0;
import java.util.Random;
import patch.BrolyZEraserBlow215;
import patch.BrolyZEraserCannon215;
import patch.BrolyZGiganticClaw215;
import patch.BrolyZGiganticStrike215;
import patch.BrolyZLariatExpress215;
import patch.BrolyZSpecial215;

public final class BrolyZEraserCannonBridge215 {
    private BrolyZEraserCannonBridge215() {
    }

    public static void reset() {
        BrolyZEraserCannon215.reset();
        BrolyZEraserBlow215.reset();
        BrolyZGiganticClaw215.reset();
        BrolyZGiganticStrike215.reset();
        BrolyZLariatExpress215.reset();
    }

    public static void updateProjectile(c_0 c_02, c_0 c_03, long l2) {
        BrolyZEraserCannon215.updateProjectile(c_02, c_03, l2);
        BrolyZEraserBlow215.updateProjectile(c_02, c_03, l2);
    }

    public static boolean activeFor(c_0 c_02) {
        return BrolyZEraserCannon215.activeFor(c_02) || BrolyZEraserBlow215.activeFor(c_02) || BrolyZGiganticClaw215.activeFor(c_02) || BrolyZGiganticStrike215.activeFor(c_02) || BrolyZLariatExpress215.activeFor(c_02);
    }

    public static boolean tickActive(c_0 c_02, c_0 c_03, long l2) {
        if (BrolyZLariatExpress215.activeFor(c_02)) {
            return BrolyZLariatExpress215.tickActive(c_02, c_03, l2);
        }
        if (BrolyZEraserCannon215.activeFor(c_02)) {
            BrolyZEraserCannon215.tickActive(c_02, c_03, l2);
            return true;
        }
        if (BrolyZEraserBlow215.activeFor(c_02)) {
            return BrolyZEraserBlow215.tickActive(c_02, c_03, l2);
        }
        if (BrolyZGiganticStrike215.activeFor(c_02)) {
            return BrolyZGiganticStrike215.tickActive(c_02, c_03, l2);
        }
        return BrolyZGiganticClaw215.tickActive(c_02, c_03, l2);
    }

    public static boolean readyFor(c_0 c_02, c_0 c_03, int n2, long l2, boolean bl2, int n3) {
        return BrolyZEraserCannon215.readyFor(c_02, c_03, n2, l2, bl2, n3) || BrolyZEraserBlow215.readyFor(c_02, c_03, n2, l2, bl2, n3) || BrolyZGiganticClaw215.readyFor(c_02, c_03, n2, l2, bl2, n3) || BrolyZGiganticStrike215.readyFor(c_02, c_03, n2, l2, bl2, n3) || BrolyZLariatExpress215.readyFor(c_02, c_03, n2, l2, bl2, n3);
    }

    public static boolean chooseRangedForTest(Random random) {
        return BrolyZEraserBlow215.chooseRangedForTest(random);
    }

    public static boolean tryStart(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, int n5, boolean bl2, boolean bl3) {
        if (BrolyZLariatExpress215.tryStart(c_02, c_03, l2, n2, n3, n4, n5, bl2)) {
            return true;
        }
        if (BrolyZGiganticStrike215.tryStart(c_02, c_03, l2, n2, n3, n4, n5, bl2)) {
            return true;
        }
        if (BrolyZEraserCannon215.tryStart(c_02, c_03, l2, n2, n3, n4, n5, bl2)) {
            return true;
        }
        if (BrolyZEraserBlow215.tryStart(c_02, c_03, l2, n2, n3, n4, n5, bl2, bl3)) {
            return true;
        }
        return BrolyZGiganticClaw215.tryStart(c_02, c_03, l2, n2, n3, n4, n5, bl2);
    }

    public static boolean render(q_0 q_02, c_0 c_02) {
        if (BrolyZLariatExpress215.render(q_02, c_02)) {
            return true;
        }
        if (BrolyZEraserCannon215.render(q_02, c_02)) {
            return true;
        }
        if (BrolyZEraserBlow215.render(q_02, c_02)) {
            return true;
        }
        if (BrolyZGiganticStrike215.render(q_02, c_02)) {
            return true;
        }
        return BrolyZGiganticClaw215.render(q_02, c_02);
    }

    public static void renderEffects(q_0 q_02) {
        BrolyZSpecial215.renderEffects(q_02);
        BrolyZEraserCannon215.renderEffects(q_02);
        BrolyZGiganticClaw215.renderEffects(q_02);
        BrolyZGiganticStrike215.renderEffects(q_02);
        BrolyZLariatExpress215.renderEffects(q_02);
    }
}

