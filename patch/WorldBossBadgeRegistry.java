/*
 * Decompiled with CFR 0.152.
 */
package patch;

import a.c_0;
import patch.BG;
import patch.CR;
import patch.ChilledLock;
import patch.DH23Access;
import patch.GC;
import patch.GalaxyWarriorChain;
import patch.GohanBeastWorldBoss;
import patch.NamekSquadWorldChain;
import patch.RabbitWorldBossHub;
import patch.WolfHerculeBoss;

public final class WorldBossBadgeRegistry {
    private WorldBossBadgeRegistry() {
    }

    public static boolean isWorldBossActor(c_0 c_02) {
        int n2;
        if (c_02 == null) {
            return false;
        }
        try {
            if (GohanBeastWorldBoss.isBossActor(c_02)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            n2 = DH23Access.z(c_02);
        }
        catch (Throwable throwable) {
            return false;
        }
        if (n2 == -30402) {
            return true;
        }
        try {
            if (CR.isCooler(n2)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (GC.isGold(n2)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (BG.isBoss(n2)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (ChilledLock.isBoss(n2)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n2 == -30111 || n2 == -30112 || n2 == -30113 || n2 == -30102) {
            return true;
        }
        try {
            if (NamekSquadWorldChain.isBossId(n2)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (GalaxyWarriorChain.isBossId(n2)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (RabbitWorldBossHub.isRabbitId(n2)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (n2 == -30116) {
            return true;
        }
        try {
            if (WolfHerculeBoss.isBossActor(c_02)) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }
}

