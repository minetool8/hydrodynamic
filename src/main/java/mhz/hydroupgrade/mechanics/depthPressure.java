package mhz.hydroupgrade.mechanics;

import mhz.hydroupgrade.Utils.playerDataStorage;
import mhz.hydroupgrade.config.Config;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public final class depthPressure {
    private depthPressure() {}

    public static void run(Player player) {
        Config cfg = Config.get();
        int surface = cfg.waterSurface;
        int step = cfg.depthPressure_depthStep;

        float damage = (float) Mth.clamp(
                Math.floor((surface - player.position().y) / step) * cfg.depthPressure_damageScale,
                0.0, 2.0);

        if (damage > 0.0F && playerDataStorage.canDamage(player)) {
            player.hurt(player.level().damageSources().drown(), damage);
            playerDataStorage.setCooldown(player, 15);
        }
        playerDataStorage.tick();
    }
}
