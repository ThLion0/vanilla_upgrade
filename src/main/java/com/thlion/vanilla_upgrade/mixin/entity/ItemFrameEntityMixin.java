package com.thlion.vanilla_upgrade.mixin.entity;

import com.thlion.vanilla_upgrade.items.ItemFrameVariants;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemFrame.class)
public abstract class ItemFrameEntityMixin extends Entity {
    public ItemFrameEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Inject(
        method = "getFrameItemStack",
        at = @At("HEAD"),
        cancellable = true
    )
    public void onGetFrameItemStack(@NotNull CallbackInfoReturnable<ItemStack> cir) {
        ItemStack itemStack = ItemFrameVariants.getItemFrameVariant(false, this.isInvisible());

        cir.setReturnValue(itemStack);
    }
}
