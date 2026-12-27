package sircow.macesplus.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sircow.macesplus.util.MaceCooldowns;

@Mixin(GuiGraphics.class)
public class GuiGraphicsMixin {
    @Redirect(method = "renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;"))
    private Item macesPlus$skipNonBlusteringMaceOverlay(ItemStack stack) {
        return MaceCooldowns.cooldownItem(stack);
    }
}
