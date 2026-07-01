package com.thlion.vanilla_upgrade.mixin.entity;

import com.thlion.vanilla_upgrade.utils.BetterKeepInventoryState;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerEntityMixin implements BetterKeepInventoryState {
    @Unique
    private boolean vanilla_upgrade$betterKeepInventoryPenalty;

    @Inject(
        method = "getBaseExperienceReward",
        at = @At("RETURN"),
        cancellable = true
    )
    private void dropExperienceWithBetterKeepInventory(ServerLevel level, CallbackInfoReturnable<Integer> cir) {
        Player player = (Player) (Object) this;

        if (this.vanilla_upgrade$betterKeepInventoryPenalty) {
            cir.setReturnValue(Math.min(player.experienceLevel * 7, 100));
        }
    }

    @Override
    public boolean vanilla_upgrade$hasBetterKeepInventoryPenalty() {
        return this.vanilla_upgrade$betterKeepInventoryPenalty;
    }

    @Override
    public void vanilla_upgrade$setBetterKeepInventoryPenalty(boolean value) {
        this.vanilla_upgrade$betterKeepInventoryPenalty = value;
    }
}
