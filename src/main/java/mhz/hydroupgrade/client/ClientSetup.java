package mhz.hydroupgrade.client;

import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;

/** Client-only init. Only called when running on the physical client. */
public final class ClientSetup {
    private ClientSetup() {}

    public static void init() {
        // Config screen needs Cloth Config; without it, edit config/hydroUpgrade.json directly.
        if (ModList.get().isLoaded("cloth_config")) {
            ModLoadingContext.get().registerExtensionPoint(
                    ConfigScreenHandler.ConfigScreenFactory.class,
                    () -> new ConfigScreenHandler.ConfigScreenFactory((mc, parent) -> ConfigScreen.create(parent)));
        }
    }
}
