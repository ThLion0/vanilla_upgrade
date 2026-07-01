package com.thlion.vanilla_upgrade.mixin.entity;

import com.thlion.vanilla_upgrade.utils.BetterKeepInventoryState;
import com.thlion.vanilla_upgrade.utils.UpgradeGameRules;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.level.gamerules.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public class ServerPlayerEntityMixin {
    @Unique
    private static final int HUNGER_DURATION_TICKS = 6 * 20;
    @Unique
    private static final int HUNGER_AMPLIFIER = 128;
    @Unique
    private static final int SLOWNESS_DURATION_TICKS = 15 * 20;
    @Unique
    private static final int SLOWNESS_AMPLIFIER = 0;

    @Inject(
        method = "die",
        at = @At("HEAD")
    )
    private void markBetterKeepInventoryDeath(DamageSource source, CallbackInfo ci) {
        ServerPlayer player = (ServerPlayer) (Object) this;

        ((BetterKeepInventoryState) player).vanilla_upgrade$setBetterKeepInventoryPenalty(
            !player.isSpectator()
                && player.level().getGameRules().get(GameRules.KEEP_INVENTORY)
                && player.level().getGameRules().get(UpgradeGameRules.BETTER_KEEP_INVENTORY)
        );
    }

    @Inject(
        method = "restoreFrom",
        at = @At("TAIL")
    )
    private void applyBetterKeepInventoryPenalty(ServerPlayer oldPlayer, boolean restoreAll, CallbackInfo ci) {
        if (restoreAll || !((BetterKeepInventoryState) oldPlayer).vanilla_upgrade$hasBetterKeepInventoryPenalty()) {
            return;
        }

        ServerPlayer player = (ServerPlayer) (Object) this;

        player.experienceLevel = 0;
        player.totalExperience = 0;
        player.experienceProgress = 0.0F;
        player.addEffect(new MobEffectInstance(MobEffects.HUNGER, HUNGER_DURATION_TICKS, HUNGER_AMPLIFIER));
        player.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, SLOWNESS_DURATION_TICKS, SLOWNESS_AMPLIFIER));
        ((BetterKeepInventoryState) oldPlayer).vanilla_upgrade$setBetterKeepInventoryPenalty(false);
    }
}
