package mhz.hydroupgrade;

import mhz.hydroupgrade.Utils.playerDataStorage;
import mhz.hydroupgrade.config.Config;
import mhz.hydroupgrade.mechanics.depthPressure;
import mhz.hydroupgrade.mechanics.lungPressureDifference;
import mhz.hydroupgrade.mechanics.surfaceLimiter;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Logic that runs on the logical server (integrated or dedicated). */
@Mod.EventBusSubscriber(modid = HydroUpgradeProject.MOD_ID)
public class CommonEvents {

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.START || !Config.isCompatible) return;

        Config cfg = Config.get();
        for (ServerPlayer player : event.getServer().getPlayerList().getPlayers()) {
            if (cfg.isEnable && !player.isCreative()) {
                if (cfg.surfaceLimiter_isEnable) {
                    surfaceLimiter.run(player);
                } else if (player.isNoGravity()) {
                    player.setNoGravity(false);
                }
                if (cfg.depthPressure_isEnable) depthPressure.run(player);
                if (cfg.lungPressure_isEnable) lungPressureDifference.run(player);
            }
            if (player.isCreative() && player.isNoGravity()) {
                player.setNoGravity(false);
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() instanceof ServerPlayer sp) {
            playerDataStorage.removePlayer(sp);
        }
    }
}
