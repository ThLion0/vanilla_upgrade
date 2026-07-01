package com.thlion.vanilla_upgrade.mixin.item;

import com.thlion.vanilla_upgrade.utils.FoodConsumptionRules;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Consumable.class)
public class ConsumableMixin {
    @Redirect(
        method = "canConsume",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;canEat(Z)Z")
    )
    private boolean canConsume(@NotNull Player player, boolean canAlwaysEat, LivingEntity user, ItemStack stack) {
        return FoodConsumptionRules.canEat(player, stack);
    }

    @Inject(
        method = "onConsume",
        at = @At("HEAD"),
        cancellable = true
    )
    private void preventConsumptionWhenDisabled(Level level, LivingEntity user, ItemStack stack, CallbackInfoReturnable<ItemStack> cir) {
        if (user instanceof Player player && stack.has(DataComponents.FOOD) && !FoodConsumptionRules.canEat(player, stack)) {
            cir.setReturnValue(stack);
        }
    }
}
