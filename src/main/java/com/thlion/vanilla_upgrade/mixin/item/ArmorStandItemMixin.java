package com.thlion.vanilla_upgrade.mixin.item;

import com.thlion.vanilla_upgrade.mixin.accessors.ArmorStandEntityAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ArmorStandItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Consumer;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ArmorStandItem.class)
public class ArmorStandItemMixin<T extends Entity> {
    @Redirect(
        method = "useOn",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/EntityDimensions;makeBoundingBox(DDD)Lnet/minecraft/world/phys/AABB;")
    )
    public AABB makeBoundingBox(EntityDimensions dimensions, double x, double y, double z, @NotNull UseOnContext context) {
        EntityDimensions entityDimensions = this.hasSmallEntityComponent(context.getItemInHand())
            ? ArmorStandEntityAccessor.getBabyDimensions()
            : dimensions;

        return entityDimensions.makeBoundingBox(x, y, z);
    }

    @Redirect(
        method = "useOn",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/EntityType;create(Lnet/minecraft/server/level/ServerLevel;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/EntitySpawnReason;ZZ)Lnet/minecraft/world/entity/Entity;"
        )
    )
    public @Nullable T createArmorStand(
        @NonNull EntityType<T> entityType,
        ServerLevel level,
        Consumer<T> postSpawnConfig,
        BlockPos spawnPos,
        EntitySpawnReason spawnReason,
        boolean tryMoveDown,
        boolean movedUp,
        @NotNull UseOnContext context
    ) {
        boolean shouldAlignPosition = tryMoveDown && !this.hasSmallEntityComponent(context.getItemInHand());

        return entityType.create(level, postSpawnConfig, spawnPos, spawnReason, shouldAlignPosition, movedUp);
    }

    @Unique
    private boolean hasSmallEntityComponent(@NotNull ItemStack itemStack) {
        TypedEntityData<?> entityData = itemStack.get(DataComponents.ENTITY_DATA);
        if (entityData == null) return false;

        CompoundTag tag = entityData.copyTagWithoutId();
        return tag.getBoolean("Small").orElse(false);
    }
}
