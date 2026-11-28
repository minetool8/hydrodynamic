package mhz.hydroupgrade.mechanics;

import mhz.hydroupgrade.config.Config;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class inventoryWeight {
    private inventoryWeight() {}

    /** Returns a vertical-velocity offset: negative = sinks, positive = floats. */
    public static double cal_Buoyancy(Player player) {
        Config cfg = Config.get();
        if (!cfg.inventoryWeight_isEnable) return 0.0;

        double total = 0.0;
        Inventory inv = player.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack stack = inv.getItem(i);
            if (stack.isEmpty()) continue;

            double itemWeight = stack.getCount();
            String name = stack.getHoverName().toString();
            int count = stack.getCount();

            if (!stack.isStackable()) {
                itemWeight /= 24.0;
                if (name.contains("block")) {
                    if (name.contains("iron")) itemWeight += count * 2;
                    else if (name.contains("gold")) itemWeight += count * 4;
                    else if (name.contains("diamond")) itemWeight += count * 3;
                    else if (name.contains("wood")) itemWeight -= count * 1.5;
                    else itemWeight += count * 2;
                }
            } else {
                if (name.contains("iron")) itemWeight += count * 1.5;
                else if (name.contains("gold")) itemWeight += count * 4;
                else if (name.contains("diamond")) itemWeight += count * 1.7;
                else if (name.contains("wood")) itemWeight -= count * 1.5;
                else if (name.contains("leather")) itemWeight -= count * 2;
                else itemWeight += count * 0.25;
            }
            total += itemWeight;
        }

        return Mth.clamp(total / 192.0 * -1.0, -0.02, 0.01) * cfg.inventoryWeight_scale;
    }
}
