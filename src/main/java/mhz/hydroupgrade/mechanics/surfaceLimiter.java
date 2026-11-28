package mhz.hydroupgrade.mechanics;

import mhz.hydroupgrade.Utils.playerDataStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class surfaceLimiter {
    private surfaceLimiter() {}

    public static void run(ServerPlayer player) {
        if (player.isInWaterOrBubble()) {
            player.setNoGravity(true);

            Vec3 prevVec = playerDataStorage.getStoredPlayerVelocity(player);
            double playerPosY = player.position().y;
            float playerBuoyancy = (player.getAirSupply() - 200) / 20000.0F;
            double playerVelY = 0.0;

            double surfaceY = find_surface(playerPosY + 0.05, player);
            boolean isCancel = check_nerbyCancel(player);
            playerBuoyancy += (float) inventoryWeight.cal_Buoyancy(player);

            if (!isCancel) {
                double target = playerPosY;
                if (player.isCrouching()) {
                    target += 0.4;
                } else if (player.getXRot() < 10.0F) {
                    target += 1.54;
                } else {
                    target += 1.78;
                }

                playerVelY += playerBuoyancy;
                if (target > surfaceY) {
                    playerVelY = (surfaceY - target) / 4.0;
                } else {
                    playerVelY += Mth.clamp(prevVec.y, -100.0, surfaceY - target);
                }

                player.setDeltaMovement(prevVec.x, playerVelY, prevVec.z);
                player.hurtMarked = true;
            }
        } else {
            player.setNoGravity(false);
        }
    }

    public static double find_surface(double y, Player player) {
        var level = player.level();
        int x = (int) player.position().x;
        int z = (int) player.position().z;
        while (level.getBlockState(new BlockPos(x, (int) y, z)).liquid()) {
            y += 0.05;
        }
        return y + level.getBlockState(new BlockPos(x, (int) (y - 0.05), z)).getFluidState().getOwnHeight() - 1.0;
    }

    public static boolean check_nerbyCancel(Player player) {
        boolean isCancel = false;
        var level = player.level();
        for (int x = player.getBlockX() - 1; x <= player.getBlockX() + 1; x++) {
            for (int y = player.getBlockY() - 1; y <= player.getBlockY() + 1; y++) {
                for (int z = player.getBlockZ() - 1; z <= player.getBlockZ() + 1; z++) {
                    if (level.getBlockState(new BlockPos(x, y, z)).isSolid()) {
                        isCancel = true;
                    }
                }
            }
        }
        AABB boxCollide = AABB.ofSize(
                new Vec3(player.position().x, player.position().y + 1, player.position().z),
                1.5, 1.5, 1.5);
        if (!level.getEntityCollisions(player, boxCollide).isEmpty()) {
            isCancel = true;
        }
        return isCancel;
    }
}
