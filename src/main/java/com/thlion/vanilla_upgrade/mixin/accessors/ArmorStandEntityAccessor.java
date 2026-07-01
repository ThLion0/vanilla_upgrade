package com.thlion.vanilla_upgrade.mixin.accessors;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.decoration.ArmorStand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ArmorStand.class)
public interface ArmorStandEntityAccessor {
    @Accessor("BABY_DIMENSIONS")
    static EntityDimensions getBabyDimensions() {
        throw new AssertionError();
    }
}
