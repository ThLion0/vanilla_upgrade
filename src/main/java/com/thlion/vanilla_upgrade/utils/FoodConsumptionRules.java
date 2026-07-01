package com.thlion.vanilla_upgrade.utils;

import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public final class FoodConsumptionRules {
    private FoodConsumptionRules() {
    }

    public static boolean canEat(@NotNull Player player, @NotNull ItemStack stack) {
        FoodProperties foodProperties = stack.get(DataComponents.FOOD);
        if (foodProperties == null) {
            return true;
        }

        return player.canEat(shouldAlwaysAllowEating(player, getOriginalCanAlwaysEat(foodProperties)));
    }

    public static boolean canEatCake(@NotNull Player player) {
        return player.canEat(shouldAlwaysAllowEating(player, false));
    }

    private static boolean shouldAlwaysAllowEating(@NotNull Player player, boolean originalCanAlwaysEat) {
        if (originalCanAlwaysEat) {
            return true;
        }

        if (player.level().isClientSide()) {
            return true;
        }

        if (player.level() instanceof ServerLevel serverLevel) {
            return serverLevel.getGameRules().get(UpgradeGameRules.ALLOW_EATING_WHEN_FULL);
        }

        return false;
    }

    private static boolean getOriginalCanAlwaysEat(@NotNull FoodProperties foodProperties) {
        //noinspection ConstantValue
        if ((Object) foodProperties instanceof OriginalFoodProperties originalFoodProperties) {
            return originalFoodProperties.vanilla_upgrade$canAlwaysEat();
        }

        return foodProperties.canAlwaysEat();
    }
}
