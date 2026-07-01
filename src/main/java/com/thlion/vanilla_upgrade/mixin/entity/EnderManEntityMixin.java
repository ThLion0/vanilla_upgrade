package com.thlion.vanilla_upgrade.mixin.entity;

import com.thlion.vanilla_upgrade.utils.UpgradeGameRules;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.EnderMan;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.world.entity.monster.EnderMan$EndermanTakeBlockGoal")
public abstract class EnderManEntityMixin extends Goal {
    @Shadow
    @Final
    private EnderMan enderman;

    @Inject(
        method = "canUse",
        at = @At("HEAD"),
        cancellable = true
    )
    public void onCanUse(@NotNull CallbackInfoReturnable<Boolean> cir) {
        if (!getServerLevel(this.enderman).getGameRules().get(UpgradeGameRules.ENDER_MAN_GRIEFING)) {
            cir.setReturnValue(false);
        }
    }
}
