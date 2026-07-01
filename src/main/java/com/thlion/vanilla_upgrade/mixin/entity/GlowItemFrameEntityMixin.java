package com.thlion.vanilla_upgrade.mixin.entity;

import com.thlion.vanilla_upgrade.items.ItemFrameVariants;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.GlowItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GlowItemFrame.class)
public abstract class GlowItemFrameEntityMixin extends Entity {
    public GlowItemFrameEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Inject(
        method = "getFrameItemStack",
        at = @At("HEAD"),
        cancellable = true
    )
    public void onGetFrameItemStack(@NotNull CallbackInfoReturnable<ItemStack> cir) {
        ItemStack itemStack = ItemFrameVariants.getItemFrameVariant(true, this.isInvisible());

        cir.setReturnValue(itemStack);
    }
}
