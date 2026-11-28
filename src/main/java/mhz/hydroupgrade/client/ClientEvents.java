package mhz.hydroupgrade.client;

import mhz.hydroupgrade.HydroUpgradeProject;
import mhz.hydroupgrade.Utils.playerDataStorage;
import mhz.hydroupgrade.config.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public final class ClientEvents {
    private ClientEvents() {}

    /** Game-bus events (client tick). */
    @Mod.EventBusSubscriber(modid = HydroUpgradeProject.MOD_ID, value = Dist.CLIENT)
    public static final class GameBus {
        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END) return;
            LocalPlayer player = Minecraft.getInstance().player;
            if (player != null && Config.get().isEnable && Config.isCompatible) {
                playerDataStorage.storePlayerVelocity(player);
            }
        }
    }

    /** Mod-bus events (overlay registration). */
    @Mod.EventBusSubscriber(modid = HydroUpgradeProject.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static final class ModBus {
        @SubscribeEvent
        public static void registerOverlays(RegisterGuiOverlaysEvent event) {
            event.registerAboveAll("diving_gadget", (gui, graphics, partialTick, width, height) -> GadgetHud.render(graphics));
        }
    }
}
