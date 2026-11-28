package mhz.hydroupgrade.client;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import mhz.hydroupgrade.config.Config;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

/** Cloth Config screen (same categories/labels as the Fabric version). Loaded only if Cloth Config is present. */
public final class ConfigScreen {
    private ConfigScreen() {}

    public static Screen create(Screen parent) {
        Config cfg = Config.get();
        Config def = new Config();

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.literal("HydroUpgrade Config"))
                .setSavingRunnable(Config::save);
        ConfigEntryBuilder eb = builder.entryBuilder();

        ConfigCategory general = builder.getOrCreateCategory(Component.literal("General"));
        bool(general, eb, "Enable Mod", cfg.isEnable, def.isEnable, null, v -> cfg.isEnable = v);
        integer(general, eb, "Water Surface", cfg.waterSurface, def.waterSurface, "Default Water Surface Y.", Integer.MIN_VALUE, Integer.MAX_VALUE, v -> cfg.waterSurface = v);
        bool(general, eb, "Show Gadget GUI", cfg.gadget_enable, def.gadget_enable, null, v -> cfg.gadget_enable = v);
        integer(general, eb, "Gadget X", cfg.gadget_pos_x, def.gadget_pos_x, "Gadget Position X", Integer.MIN_VALUE, Integer.MAX_VALUE, v -> cfg.gadget_pos_x = v);
        integer(general, eb, "Gadget Y", cfg.gadget_pos_y, def.gadget_pos_y, "Gadget Position Y", Integer.MIN_VALUE, Integer.MAX_VALUE, v -> cfg.gadget_pos_y = v);

        ConfigCategory surface = builder.getOrCreateCategory(Component.literal("Surface Limiter"));
        bool(surface, eb, "Enable", cfg.surfaceLimiter_isEnable, def.surfaceLimiter_isEnable, null, v -> cfg.surfaceLimiter_isEnable = v);

        ConfigCategory weight = builder.getOrCreateCategory(Component.literal("Inventory Weight"));
        bool(weight, eb, "Enable", cfg.inventoryWeight_isEnable, def.inventoryWeight_isEnable,
                "Affects buoyancy in water, the heavier you are the more you sink.", v -> cfg.inventoryWeight_isEnable = v);
        flt(weight, eb, "Weight Scale", cfg.inventoryWeight_scale, def.inventoryWeight_scale, "Weight scaling ( 1.0 = 100% )", 0.0F, 10.0F, v -> cfg.inventoryWeight_scale = v);

        ConfigCategory depth = builder.getOrCreateCategory(Component.literal("Depth Pressure"));
        bool(depth, eb, "Enable", cfg.depthPressure_isEnable, def.depthPressure_isEnable,
                "Do damage when player dive too deep without protection.", v -> cfg.depthPressure_isEnable = v);
        integer(depth, eb, "Depth Pressure Step", cfg.depthPressure_depthStep, def.depthPressure_depthStep,
                "Distance between each pressure level.", 1, 512, v -> cfg.depthPressure_depthStep = v);
        flt(depth, eb, "Depth Pressure Damage Scaling", cfg.depthPressure_damageScale, def.depthPressure_damageScale,
                "Damage Scaling.", 0.0F, 100.0F, v -> cfg.depthPressure_damageScale = v);

        ConfigCategory lung = builder.getOrCreateCategory(Component.literal("Lung Pressure"));
        bool(lung, eb, "Enable", cfg.lungPressure_isEnable, def.lungPressure_isEnable, null, v -> cfg.lungPressure_isEnable = v);
        flt(lung, eb, "Adaptation Speed", cfg.lungPressure_adaptionSpeed, def.lungPressure_adaptionSpeed, null, 0.0F, 10.0F, v -> cfg.lungPressure_adaptionSpeed = v);
        flt(lung, eb, "Max Difference", cfg.lungPressure_maxDif, def.lungPressure_maxDif, null, 0.1F, 1000.0F, v -> cfg.lungPressure_maxDif = v);
        flt(lung, eb, "Damage Scaling", cfg.lungPressure_damageScale, def.lungPressure_damageScale, null, 0.0F, 100.0F, v -> cfg.lungPressure_damageScale = v);

        return builder.build();
    }

    private static void bool(ConfigCategory cat, ConfigEntryBuilder eb, String name, boolean value, boolean def,
                             String tooltip, Consumer<Boolean> save) {
        var b = eb.startBooleanToggle(Component.literal(name), value).setDefaultValue(def).setSaveConsumer(save);
        if (tooltip != null) b.setTooltip(Component.literal(tooltip));
        cat.addEntry(b.build());
    }

    private static void integer(ConfigCategory cat, ConfigEntryBuilder eb, String name, int value, int def,
                                String tooltip, int min, int max, Consumer<Integer> save) {
        var b = eb.startIntField(Component.literal(name), value).setDefaultValue(def).setMin(min).setMax(max).setSaveConsumer(save);
        if (tooltip != null) b.setTooltip(Component.literal(tooltip));
        cat.addEntry(b.build());
    }

    private static void flt(ConfigCategory cat, ConfigEntryBuilder eb, String name, float value, float def,
                            String tooltip, float min, float max, Consumer<Float> save) {
        var b = eb.startFloatField(Component.literal(name), value).setDefaultValue(def).setMin(min).setMax(max).setSaveConsumer(save);
        if (tooltip != null) b.setTooltip(Component.literal(tooltip));
        cat.addEntry(b.build());
    }
}
