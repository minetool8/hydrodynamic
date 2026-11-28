package mhz.hydroupgrade.client;

import mhz.hydroupgrade.Utils.playerDataStorage;
import mhz.hydroupgrade.config.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;

/** The diving gadget overlay (depth pointer + lung-pressure gauge). */
public final class GadgetHud {
    /** Slide-in animation offset (pixels). */
    public static int gadgetPos = 0;

    private GadgetHud() {}

    public static void render(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        Config cfg = Config.get();
        if (player == null || !cfg.isEnable || !Config.isCompatible || player.isCreative()) return;

        // slide the gadget up while in water, hide it below the screen edge otherwise
        if (player.isInWaterOrBubble()) {
            gadgetPos = gadgetPos + (-gadgetPos / 8);
        } else {
            gadgetPos = gadgetPos + (32 + Math.abs(cfg.gadget_pos_y) - gadgetPos) / 8;
        }

        if (!cfg.gadget_enable) return;

        int x = g.guiWidth() / 2 + cfg.gadget_pos_x;
        int y = g.guiHeight() + cfg.gadget_pos_y + gadgetPos;

        int pressureVal = (int) Math.round(Mth.clamp(
                playerDataStorage.getStoredPlayerLungPressureVal(player) / (double) cfg.lungPressure_maxDif * 6.0,
                0.0, 6.0));

        renderUtils.drawSprite(g, "diving_gadget_base", x, y, 1.0F, 0.0F);
        if (pressureVal > 0) {
            renderUtils.drawSprite(g, "diving_gadget_lungpressure_" + pressureVal, x - 7, y - 8, 1.0F, 0.0F);
        }

        int maxDepth = cfg.waterSurface;
        int step = cfg.depthPressure_depthStep;
        float depthBar = (float) (Mth.clamp(maxDepth - player.position().y, 0.0, step) / step * 270.0);
        renderUtils.drawSprite(g, "diving_gadget_depth_pointer", x - 7, y + 5.5F, 1.0F, depthBar - 135.0F);
    }
}
