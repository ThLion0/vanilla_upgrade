package com.thlion.vanilla_upgrade.mixin.block;

import com.thlion.vanilla_upgrade.utils.FoodConsumptionRules;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.CakeBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(CakeBlock.class)
public class CakeBlockMixin {
    @Redirect(
        method = "eat",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;canEat(Z)Z")
    )
    private static boolean canEat(Player player, boolean canAlwaysEat) {
        return FoodConsumptionRules.canEatCake(player);
    }
}
