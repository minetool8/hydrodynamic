package mhz.hydroupgrade.mechanics;

import mhz.hydroupgrade.Utils.playerDataStorage;
import mhz.hydroupgrade.config.Config;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public final class lungPressureDifference {
    private lungPressureDifference() {}

    public static void run(Player player) {
        Config cfg = Config.get();
        if (player.isInWaterOrBubble()) {
            double currentY = player.position().y;
            double lungY = playerDataStorage.getStoredPlayerLungPressure(player);
            double pressureDifferenceInblock = Math.abs(currentY - lungY);

            // lung slowly adapts toward the current depth
            lungY += Mth.clamp((currentY - lungY) / 6.0,
                    -cfg.lungPressure_adaptionSpeed, cfg.lungPressure_adaptionSpeed);

            if (pressureDifferenceInblock > cfg.lungPressure_maxDif) {
                pressureDifferenceInblock -= pressureDifferenceInblock / 3.0;
                player.setAirSupply(player.getAirSupply() - 2);
                lungY += (currentY - lungY) / 4.0;
                player.hurt(player.level().damageSources().drown(), cfg.lungPressure_damageScale);
            }

            playerDataStorage.storePlayerLungPressure(player, lungY);
            playerDataStorage.storePlayerLungPressureVal(player, pressureDifferenceInblock);
        } else {
            playerDataStorage.storePlayerLungPressure(player, player.position().y);
        }
    }
}
