package sircow.macesplus.util;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.enchantment.Enchantment;
import sircow.macesplus.enchantment.ModEnchantments;

public final class MaceCooldowns {
    private MaceCooldowns() {}

    public static Item cooldownItem(ItemStack stack) {
        if (stack.getItem() instanceof MaceItem && !hasBlustering(stack)) {
            return Items.AIR;
        }

        return stack.getItem();
    }

    private static boolean hasBlustering(ItemStack stack) {
        for (Object2IntMap.Entry<Holder<Enchantment>> entry : stack.getEnchantments().entrySet()) {
            if (entry.getKey().is(ModEnchantments.BLUSTERING)) return true;
        }

        return false;
    }
}
