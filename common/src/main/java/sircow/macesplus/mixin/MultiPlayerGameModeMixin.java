package sircow.macesplus.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sircow.macesplus.util.MaceCooldowns;

@Mixin(MultiPlayerGameMode.class)
public class MultiPlayerGameModeMixin {
    @Redirect(method = "performUseItemOn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;"))
    private Item macesPlus$skipNonBlusteringMaceUseOn(ItemStack stack) {
        return MaceCooldowns.cooldownItem(stack);
    }

    @Inject(method = "useItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;startPrediction(Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/client/multiplayer/prediction/PredictiveAction;)V"), cancellable = true)
    private void macesPlus$skipNonBlusteringMaceUse(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        if (player.getCooldowns().isOnCooldown(MaceCooldowns.cooldownItem(player.getItemInHand(hand)))) {
            cir.setReturnValue(InteractionResult.PASS);
        }
    }
}
