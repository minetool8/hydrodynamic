package mhz.hydroupgrade.client;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.math.Axis;
import mhz.hydroupgrade.HydroUpgradeProject;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

import java.io.InputStream;
import java.util.HashMap;

public final class renderUtils {
    private static final HashMap<String, int[]> SIZE_CACHE = new HashMap<>();

    private renderUtils() {}

    private static ResourceLocation tex(String spriteName) {
        return new ResourceLocation(HydroUpgradeProject.MOD_ID, "textures/gui/" + spriteName + ".png");
    }

    private static int[] getImageSize(String spriteName) {
        if (SIZE_CACHE.containsKey(spriteName)) {
            return SIZE_CACHE.get(spriteName);
        }
        try (InputStream stream = Minecraft.getInstance().getResourceManager().open(tex(spriteName));
             NativeImage img = NativeImage.read(stream)) {
            int[] size = new int[]{img.getWidth(), img.getHeight()};
            SIZE_CACHE.put(spriteName, size);
            return size;
        } catch (Exception e) {
            return new int[]{256, 256};
        }
    }

    /** Draws a centered sprite at (x, y), scaled and rotated (degrees) around its center. */
    public static void drawSprite(GuiGraphics context, String spriteName, float x, float y, float scale, float rotationDeg) {
        ResourceLocation texture = tex(spriteName);
        int[] size = getImageSize(spriteName);
        int w = size[0];
        int h = size[1];

        context.pose().pushPose();
        context.pose().translate(x, y, 0.0F);
        context.pose().mulPose(Axis.ZP.rotationDegrees(rotationDeg));
        context.pose().scale(scale, scale, 1.0F);
        context.blit(texture, -w / 2, -h / 2, 0.0F, 0.0F, w, h, w, h);
        context.pose().popPose();
    }
}
