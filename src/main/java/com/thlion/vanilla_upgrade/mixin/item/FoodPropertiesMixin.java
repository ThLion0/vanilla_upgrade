package com.thlion.vanilla_upgrade.mixin.item;

import com.thlion.vanilla_upgrade.utils.OriginalFoodProperties;
import net.minecraft.world.food.FoodProperties;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FoodProperties.class)
public class FoodPropertiesMixin implements OriginalFoodProperties {
    @Mutable
    @Shadow
    @Final
    private boolean canAlwaysEat;

    @Unique
    private boolean vanillaUpgrade$originalCanAlwaysEat;

    @Inject(
        method = "<init>",
        at = @At("TAIL")
    )
    public void on(int nutrition, float saturation, boolean canAlwaysEat, CallbackInfo ci) {
        this.vanillaUpgrade$originalCanAlwaysEat = canAlwaysEat;
        this.canAlwaysEat = true;
    }

    @Override
    public boolean vanilla_upgrade$canAlwaysEat() {
        return this.vanillaUpgrade$originalCanAlwaysEat;
    }
}
