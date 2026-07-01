package com.thlion.vanilla_upgrade.mixin.entity;

import com.thlion.vanilla_upgrade.items.ArmorStandVariants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ArmorStand.class)
public abstract class ArmorStandEntityMixin {
    @Shadow
    public abstract boolean isSmall();

    @Shadow
    public abstract boolean showArms();

    @Shadow
    public abstract InteractionResult interact(Player player, InteractionHand hand, Vec3 location);

    @Inject(
        method = "getPickResult",
        at = @At("HEAD"),
        cancellable = true
    )
    public void injectGetPickResult(@NotNull CallbackInfoReturnable<ItemStack> cir) {
        ItemStack itemStack = ArmorStandVariants.getArmorStandVariant(this.isSmall(), this.showArms());

        cir.setReturnValue(itemStack);
    }

    @Redirect(
        method = "brokenByPlayer",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;popResource(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/item/ItemStack;)V")
    )
    private void popArmorStandVariant(Level level, BlockPos pos, @NotNull ItemStack itemStack) {
        ItemStack stack = ArmorStandVariants.getArmorStandVariant(this.isSmall(), this.showArms());
        Component customName = itemStack.get(DataComponents.CUSTOM_NAME);

        if (customName != null) {
            stack.set(DataComponents.CUSTOM_NAME, customName);
        }

        Block.popResource(level, pos, stack);
    }

    @Inject(
        method = "interact",
        at = @At("HEAD"),
        cancellable = true
    )
    public void injectInteract(@NonNull Player player, InteractionHand hand, Vec3 location, CallbackInfoReturnable<InteractionResult> cir) {
        if (player.level().isClientSide()) {
            return;
        }

        if (!player.isCrouching()) {
            return;
        }

        ItemStack itemStack = player.getItemInHand(hand);

        if (!itemStack.isEmpty()) {
            return;
        }

        ArmorStand self = (ArmorStand) (Object) this;

        if (!self.canBeSeenByAnyone()) {
            return;
        }

        if (player instanceof ServerPlayer serverPlayer) {
            serverPlayer.connection.send(
                new ClientboundSetActionBarTextPacket(Component.literal("Hello, World!"))
            );
        }

        cir.setReturnValue(InteractionResult.SUCCESS_SERVER.withoutItem());
    }
}
