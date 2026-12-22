/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
package patch;

import a.ba;
import a.c_0;
import a.q_0;
import java.lang.reflect.Field;
import javax.microedition.lcdui.Image;
import patch.BrolyZChase215;
import patch.BrolyZDamage215;
import patch.BrolyZKiEnergy215;
import patch.BrolyZNativeCombat498;
import patch.DH23Access;

public final class BrolyZEraserCannon215 {
    private static final int MAP = 215;
    private static final int REQUIRED_LIGHTS = 10;
    private static final long COOLDOWN_MS = 40000L;
    private static final long TELE_FRAME_MS = 56L;
    private static final long VAR_FRAME_MS = 53L;
    private static final int TELE_DISTANCE = 120;
    private static final int BULLET_SPEED = 1500;
    private static final int TELE = 0;
    private static final int MAIN = 1;
    private static final int VAR = 2;
    private static final int[] TELE_OX = new int[]{24, 24, 22, 17};
    private static final int[] TELE_OY = new int[]{68, 68, 57, 58};
    private static final int[] MAIN_OX = new int[]{40, 46, 54, 56, 54, 49, 40, 46, 54, 56, 54, 49, 63, 66, 65, 60, 56, 44, 43, 43, 41, 23, 26, 39, 50, 52, 67, 65, 52, 47, 29, 29, 29, 30};
    private static final int[] MAIN_OY = new int[]{73, 73, 73, 73, 73, 73, 73, 73, 73, 73, 73, 77, 145, 144, 142, 141, 139, 126, 137, 134, 130, 119, 122, 122, 122, 103, 96, 96, 98, 105, 66, 58, 58, 72};
    private static final int[] VAR_OX = new int[]{51, 53, 52, 51, 53, 52, 50, 53, 52, 51, 53, 52};
    private static final int[] VAR_OY = new int[]{94, 101, 95, 94, 101, 95, 94, 101, 95, 94, 101, 95};
    private static final int[] BALL_OX = new int[]{63, 60, 59, 59, 59, 63};
    private static final int[] BALL_OY = new int[]{60, 60, 61, 61, 61, 61};
    private static final int[] E1_OX = new int[]{62, 103, 153, 152, 163, 165, 165, 165, 165, 168};
    private static final int[] E1_OY = new int[]{56, 78, 103, 109, 116, 117, 117, 118, 118, 117};
    private static final int[] E2_OX = new int[]{38, 41, 53, 53, 53, 53, 53, 52};
    private static final int[] E2_OY = new int[]{38, 42, 54, 54, 54, 54, 54, 53};
    private static final int[] EX_OX = new int[]{70, 100, 162, 161, 162, 163, 161, 118, 117, 118, 102, 96, 97, 97, 41, 38, 38, 22};
    private static final int[] EX_OY = new int[]{77, 119, 202, 200, 201, 203, 201, 118, 104, 99, 101, 103, 113, 116, 117, 118, 117, 118};
    private static final Image[] teleImages = new Image[4];
    private static final Image[] mainImages = new Image[34];
    private static final Image[] varImages = new Image[12];
    private static final Image[] ballImages = new Image[6];
    private static final Image[] e1Images = new Image[10];
    private static final Image[] e2Images = new Image[8];
    private static final Image[] exImages = new Image[18];
    private static c_0 owner;
    private static c_0 victim;
    private static boolean casting;
    private static int phase;
    private static int frame;
    private static long startedAt;
    private static long nextFrameAt;
    private static long readyAt;
    private static int consumedLights;
    private static int originX;
    private static int castX;
    private static int castY;
    private static int face;
    private static int teleportX;
    private static boolean teleMoved;
    private static boolean contactHit;
    private static boolean usedVar;
    private static boolean shot;
    private static long projectileAt;
    private static int projectileStartX;
    private static int projectileY;
    private static int projectileFace;
    private static boolean projectileActive;
    private static long explosionAt;
    private static int explosionX;
    private static int explosionY;
    private static Field stunUntil;
    private static Field anchorX;
    private static Field anchorY;
    private static long previousStun;

    private BrolyZEraserCannon215() {
    }

    public static int requiredLightsForTest() {
        return 10;
    }

    public static long cooldownForTest() {
        return 40000L;
    }

    public static int teleportDistanceForTest() {
        return 120;
    }

    public static int bulletSpeedForTest() {
        return 1500;
    }

    public static int mainFramesForTest() {
        return 34;
    }

    public static int variantFramesForTest() {
        return 12;
    }

    public static synchronized boolean activeFor(c_0 c_02) {
        return casting && c_02 != null && owner == c_02 && ba.pU == 215;
    }

    public static synchronized void reset() {
        BrolyZEraserCannon215.releaseVictim(System.currentTimeMillis());
        owner = null;
        casting = false;
        phase = 0;
        frame = 0;
        startedAt = 0L;
        nextFrameAt = 0L;
        readyAt = 0L;
        consumedLights = 0;
        teleMoved = false;
        contactHit = false;
        usedVar = false;
        shot = false;
        projectileActive = false;
        projectileAt = 0L;
        explosionAt = 0L;
    }

    public static synchronized boolean readyFor(c_0 c_02, c_0 c_03, int n2, long l2, boolean bl2, int n3) {
        if (BrolyZKiEnergy215.currentKi() < 100) {
            return false;
        }
        if (ba.pU != 215 || c_02 == null || c_03 == null || bl2 || casting) {
            return false;
        }
        if (!DH23Access.alive(c_02) || !DH23Access.alive(c_03)) {
            return false;
        }
        if (n2 < consumedLights) {
            consumedLights = n2;
        }
        return n2 >= consumedLights + 10 && l2 >= readyAt;
    }

    private static int clampX(int n2) {
        return Math.max(55, Math.min(1865, n2));
    }

    public static synchronized boolean tryStart(c_0 c_02, c_0 c_03, long l2, int n2, int n3, int n4, int n5, boolean bl2) {
        if (!BrolyZEraserCannon215.readyFor(c_02, c_03, n5, l2, bl2, n3)) {
            return false;
        }
        if (!BrolyZKiEnergy215.spend(75)) {
            return false;
        }
        owner = c_02;
        victim = null;
        casting = true;
        phase = 0;
        frame = 0;
        startedAt = l2;
        nextFrameAt = l2 + 56L;
        originX = n2;
        castX = n2;
        castY = n3;
        int n6 = face = DH23Access.x(c_03) < n2 ? -1 : 1;
        if (DH23Access.x(c_03) == n2) {
            int n7 = face = n4 < 0 ? -1 : 1;
        }
        if (Math.abs((teleportX = BrolyZEraserCannon215.clampX(DH23Access.x(c_03) - face * 120)) - DH23Access.x(c_03)) < 70) {
            teleportX = BrolyZEraserCannon215.clampX(DH23Access.x(c_03) + face * 120);
        }
        face = DH23Access.x(c_03) < teleportX ? -1 : 1;
        teleMoved = false;
        contactHit = false;
        usedVar = false;
        shot = false;
        consumedLights = n5;
        readyAt = l2 + 40000L;
        return true;
    }

    private static long frameMs(int n2) {
        if (n2 == 32) {
            return 200L;
        }
        if (n2 >= 12 && n2 <= 20) {
            return 59L;
        }
        return 67L;
    }

    private static Field field(String string, Class clazz) {
        try {
            Field field = c_0.class.getDeclaredField(string);
            if (field.getType() != clazz) {
                return null;
            }
            field.setAccessible(true);
            return field;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static void setVictimPosition(c_0 c_02, int n2, int n3) {
    }

    private static void holdVictim(long l2) {
    }

    private static void releaseVictim(long l2) {
        if (victim != null) {
            try {
                if (stunUntil == null) {
                    stunUntil = BrolyZEraserCannon215.field("blackRoseStunUntil", Long.TYPE);
                }
                if (stunUntil != null) {
                    stunUntil.setLong(victim, Math.max(l2, previousStun));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        victim = null;
        previousStun = 0L;
    }

    private static void firstContact(c_0 c_02, long l2) {
        if (c_02 != null && DH23Access.alive(c_02) && Math.abs(DH23Access.x(c_02) - castX) <= 155 && Math.abs(DH23Access.ypos(c_02) - castY) <= 115) {
            contactHit = true;
            Math.max(1L, DH23Access.attack(owner) / 2L);
        }
    }

    private static void enterMainFrame(int n2, c_0 c_02, long l2) {
        if (n2 == 11 && !contactHit) {
            BrolyZEraserCannon215.firstContact(c_02, l2);
        }
        if (n2 == 30 && !shot) {
            BrolyZEraserCannon215.launch(l2);
        }
    }

    private static void launch(long l2) {
        shot = true;
        projectileStartX = castX + face * 42;
        projectileY = castY - 32;
        projectileFace = face;
        projectileAt = l2;
        projectileActive = true;
    }

    public static synchronized boolean tickActive(c_0 c_02, c_0 c_03, long l2) {
        if (!BrolyZEraserCannon215.activeFor(c_02)) {
            return false;
        }
        if (phase == 0) {
            int n2 = (int)((l2 - startedAt) / 56L);
            if (n2 >= 2 && !teleMoved) {
                teleMoved = true;
                castX = teleportX;
                BrolyZChase215.setAttackFeetX(c_02, castX);
                BrolyZChase215.setSpecialFacing(c_02, face);
            }
            if (n2 >= 4) {
                phase = 1;
                frame = 0;
                nextFrameAt = l2 + BrolyZEraserCannon215.frameMs(0);
            }
        } else {
            int n3 = 0;
            while (l2 >= nextFrameAt && n3++ < 48) {
                if (phase == 2) {
                    if (++frame >= 12) {
                        phase = 1;
                        frame = 26;
                        nextFrameAt += BrolyZEraserCannon215.frameMs(frame);
                        continue;
                    }
                    nextFrameAt += 53L;
                    continue;
                }
                if (++frame == 25 && contactHit && !usedVar) {
                    usedVar = true;
                    phase = 2;
                    frame = 0;
                    nextFrameAt += 53L;
                    continue;
                }
                if (frame >= 34) {
                    casting = false;
                    if (!projectileActive) {
                        BrolyZEraserCannon215.releaseVictim(l2);
                    }
                    return false;
                }
                BrolyZEraserCannon215.enterMainFrame(frame, c_03, l2);
                nextFrameAt += BrolyZEraserCannon215.frameMs(frame);
            }
        }
        if (victim != null) {
            BrolyZEraserCannon215.holdVictim(l2);
        }
        return true;
    }

    private static int ballX(long l2) {
        long l3 = Math.max(0L, l2 - projectileAt) * 1500L / 1000L;
        return projectileStartX + projectileFace * (int)Math.min(3000L, l3);
    }

    private static boolean crossed(int n2, int n3, int n4, int n5) {
        return Math.min(n2, n3) - n5 <= n4 && n4 <= Math.max(n2, n3) + n5;
    }

    public static synchronized void updateProjectile(c_0 c_02, c_0 c_03, long l2) {
        if (ba.pU != 215 || c_02 == null || c_02 != owner) {
            return;
        }
        if (projectileActive) {
            int n2 = BrolyZEraserCannon215.ballX(l2);
            int n3 = BrolyZEraserCannon215.ballX(Math.max(projectileAt, l2 - 80L));
            if (c_03 != null && DH23Access.alive(c_03) && BrolyZEraserCannon215.crossed(n3, n2, DH23Access.x(c_03), 52) && Math.abs(projectileY - (DH23Access.ypos(c_03) - 28)) <= 65) {
                projectileActive = false;
                explosionX = DH23Access.x(c_03);
                explosionY = DH23Access.ypos(c_03) - 30;
                explosionAt = l2;
                BrolyZNativeCombat498.damageRanged(c_03, Math.max(1L, BrolyZDamage215.eraserCannonAttack(c_02)));
                if (victim == c_03) {
                    BrolyZEraserCannon215.setVictimPosition(c_03, BrolyZEraserCannon215.clampX(DH23Access.x(c_03) + face * 100), DH23Access.ypos(c_03));
                }
                BrolyZEraserCannon215.releaseVictim(l2);
            } else if (n2 < -140 || n2 > 2060 || l2 - projectileAt > 2200L) {
                projectileActive = false;
                BrolyZEraserCannon215.releaseVictim(l2);
            }
        }
        if (victim != null && !projectileActive && !casting) {
            BrolyZEraserCannon215.releaseVictim(l2);
        }
    }

    private static String framePath(String string, int n2) {
        String string2 = n2 < 10 ? "00" : (n2 < 100 ? "0" : "");
        return "/brolyz215/erasercannon/" + string + "/frame_" + string2 + n2 + ".png";
    }

    private static Image load(Image[] imageArray, String string, int n2) {
        if (n2 < 0 || n2 >= imageArray.length) {
            return null;
        }
        if (imageArray[n2] == null) {
            try {
                imageArray[n2] = Image.createImage((String)BrolyZEraserCannon215.framePath(string, n2));
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        return imageArray[n2];
    }

    private static void draw(q_0 q_02, Image image, int n2, int n3, int n4, int n5, int n6) {
        if (image == null || q_02 == null) {
            return;
        }
        try {
            if (n6 < 0) {
                q_02.a(image, 0, 0, image.getWidth(), image.getHeight(), 2, n2 - image.getWidth() + n4, n3 - n5, 20);
            } else {
                q_02.a(image, n2 - n4, n3 - n5, 20);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static synchronized boolean render(q_0 q_02, c_0 c_02) {
        if (!BrolyZEraserCannon215.activeFor(c_02) || q_02 == null) {
            return false;
        }
        if (phase == 0) {
            int n2 = Math.min(3, (int)Math.max(0L, (System.currentTimeMillis() - startedAt) / 56L));
            BrolyZEraserCannon215.draw(q_02, BrolyZEraserCannon215.load(teleImages, "Tele", n2), n2 < 2 ? originX : castX, castY, TELE_OX[n2], TELE_OY[n2], face);
        } else if (phase == 2) {
            BrolyZEraserCannon215.draw(q_02, BrolyZEraserCannon215.load(varImages, "Var", frame), castX, castY, VAR_OX[frame], VAR_OY[frame], face);
        } else if (frame >= 0 && frame < mainImages.length) {
            BrolyZEraserCannon215.draw(q_02, BrolyZEraserCannon215.load(mainImages, "Main", frame), castX, castY, MAIN_OX[frame], MAIN_OY[frame], face);
        }
        return true;
    }

    public static synchronized void renderEffects(q_0 q_02) {
        int n2;
        if (q_02 == null || ba.pU != 215) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (projectileActive) {
            n2 = (int)(Math.max(0L, l2 - projectileAt) * 17L / 1000L % 6L);
            BrolyZEraserCannon215.draw(q_02, BrolyZEraserCannon215.load(ballImages, "Ball", n2), BrolyZEraserCannon215.ballX(l2), projectileY, BALL_OX[n2], BALL_OY[n2], projectileFace);
        }
        if (explosionAt > 0L && l2 - explosionAt >= 0L && l2 - explosionAt < 1200L) {
            n2 = (int)((l2 - explosionAt) * 20L / 1000L);
            int n3 = (int)((l2 - explosionAt) * 20L / 1000L);
            int n4 = (int)((l2 - explosionAt) * 17L / 1000L);
            if (n2 < 10) {
                BrolyZEraserCannon215.draw(q_02, BrolyZEraserCannon215.load(e1Images, "ExplosionGreen", n2), explosionX, explosionY, E1_OX[n2], E1_OY[n2], face);
            }
            if (n3 < 8) {
                BrolyZEraserCannon215.draw(q_02, BrolyZEraserCannon215.load(e2Images, "ExplosionSphere", n3), explosionX, explosionY, E2_OX[n3], E2_OY[n3], face);
            }
            if (n4 < 18) {
                BrolyZEraserCannon215.draw(q_02, BrolyZEraserCannon215.load(exImages, "Explosion28", n4), explosionX, explosionY, EX_OX[n4], EX_OY[n4], face);
            }
        } else if (explosionAt > 0L && l2 - explosionAt >= 1200L) {
            explosionAt = 0L;
        }
    }
}

