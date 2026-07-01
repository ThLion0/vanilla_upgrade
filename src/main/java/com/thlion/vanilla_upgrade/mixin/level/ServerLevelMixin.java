package com.thlion.vanilla_upgrade.mixin.level;

import com.thlion.vanilla_upgrade.utils.UpgradeGameRules;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {
    @Shadow
    public abstract GameRules getGameRules();

    @Inject(
        method = "isAllowedToEnterPortal",
        at = @At("RETURN"),
        cancellable = true
    )
    public void modifyIsAllowedToEnterPortal(@NotNull Level toLevel, CallbackInfoReturnable<Boolean> cir) {
        if (toLevel.dimension() == Level.END && !this.getGameRules().get(UpgradeGameRules.ALLOW_ENTERING_END_USING_PORTALS)) {
            cir.setReturnValue(false);
        }
    }
}
