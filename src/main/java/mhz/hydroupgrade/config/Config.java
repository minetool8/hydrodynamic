package mhz.hydroupgrade.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import mhz.hydroupgrade.HydroUpgradeProject;
import net.minecraftforge.fml.loading.FMLPaths;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/** Same JSON file and field names as the Fabric version: config/hydroUpgrade.json */
public class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = FMLPaths.CONFIGDIR.get().resolve("hydroUpgrade.json").toFile();

    public static boolean isCompatible = true;

    public boolean isEnable = true;
    public int waterSurface = 62;
    public boolean gadget_enable = true;
    public int gadget_pos_x = 116;
    public int gadget_pos_y = -28;

    public boolean surfaceLimiter_isEnable = true;

    public boolean inventoryWeight_isEnable = true;
    public float inventoryWeight_scale = 1.0F;

    public boolean depthPressure_isEnable = true;
    public int depthPressure_depthStep = 32;
    public float depthPressure_damageScale = 0.5F;

    public boolean lungPressure_isEnable = true;
    public float lungPressure_adaptionSpeed = 0.165F;
    public float lungPressure_maxDif = 5.0F;
    public float lungPressure_damageScale = 0.5F;

    private static Config INSTANCE;

    public static Config get() {
        if (INSTANCE == null) load();
        return INSTANCE;
    }

    public static void load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                INSTANCE = GSON.fromJson(reader, Config.class);
            } catch (IOException | RuntimeException e) {
                HydroUpgradeProject.LOGGER.error("Failed to read {}, using defaults", CONFIG_FILE, e);
                INSTANCE = new Config();
            }
            if (INSTANCE == null) INSTANCE = new Config(); // empty file
        } else {
            INSTANCE = new Config();
            save();
        }
    }

    public static void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(INSTANCE, writer);
        } catch (IOException e) {
            HydroUpgradeProject.LOGGER.error("Failed to save {}", CONFIG_FILE, e);
        }
    }
}
