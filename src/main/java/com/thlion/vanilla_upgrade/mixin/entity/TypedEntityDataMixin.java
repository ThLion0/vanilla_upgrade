package com.thlion.vanilla_upgrade.mixin.entity;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TypedEntityData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(TypedEntityData.class)
public class TypedEntityDataMixin<IdType> {
    @Shadow
    @Final
    private IdType type;

    @Shadow
    @Final
    private CompoundTag tag;

    @Inject(
        method = "addToTooltip",
        at = @At("HEAD")
    )
    public void onAddToTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components, CallbackInfo ci) {
        if (this.type.getClass() == EntityType.class) {
            boolean isSmall = this.tag.getBoolean("ShowArms").orElse(false);
            if (this.type == EntityType.ARMOR_STAND && isSmall) {
                consumer.accept(
                    Component.translatable("item.vanilla_upgrade.armor_stand.with_arms")
                        .withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC)
                );
            }
        }
    }
}
