package com.thlion.vanilla_upgrade.mixin.entity;

import com.thlion.vanilla_upgrade.utils.UpgradeGameRules;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EnderDragon.class)
public class EnderDragonEntityMixin {
    @Redirect(
        method = "checkWalls",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/server/level/ServerLevel;removeBlock(Lnet/minecraft/core/BlockPos;Z)Z"
        )
    )
    public boolean onCheckWalls(@NotNull ServerLevel level, BlockPos blockPos, boolean movedByPiston) {
        if (!level.getGameRules().get(UpgradeGameRules.ENDER_DRAGON_GRIEFING)) {
            return false;
        }

        return level.removeBlock(blockPos, movedByPiston);
    }
}
