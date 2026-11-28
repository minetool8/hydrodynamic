package mhz.hydroupgrade;

import com.mojang.logging.LogUtils;
import mhz.hydroupgrade.client.ClientSetup;
import mhz.hydroupgrade.config.Config;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.slf4j.Logger;

@Mod(HydroUpgradeProject.MOD_ID)
public class HydroUpgradeProject {
    public static final String MOD_ID = "hydroupgradeproject";
    public static final Logger LOGGER = LogUtils.getLogger();

    public HydroUpgradeProject() {
        Config.load();
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ClientSetup.init();
        }
        LOGGER.info("HydroUpgrade Started!");
    }
}
