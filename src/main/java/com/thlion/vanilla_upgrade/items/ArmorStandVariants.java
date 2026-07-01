package com.thlion.vanilla_upgrade.items;

import com.thlion.vanilla_upgrade.utils.ItemVariant;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomModelData;
import net.minecraft.world.item.component.TypedEntityData;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ArmorStandVariants {
    public static final ItemVariant ARMOR_STAND_WITH_ARMS;
    public static final ItemVariant SMALL_ARMOR_STAND;
    public static final ItemVariant SMALL_ARMOR_STAND_WITH_ARMS;

    static {
        ARMOR_STAND_WITH_ARMS = ArmorStandVariant.create("armor_stand_with_arms", false, true);
        SMALL_ARMOR_STAND = ArmorStandVariant.create("small_armor_stand", true, false);
        SMALL_ARMOR_STAND_WITH_ARMS = ArmorStandVariant.create("small_armor_stand_with_arms", true, true);
    }

    @Contract("false, false -> new")
    public static @NotNull ItemStack getArmorStandVariant(boolean isSmall, boolean hasArms) {
        if (isSmall && hasArms) {
            return ArmorStandVariants.SMALL_ARMOR_STAND_WITH_ARMS.getStack();
        } else if (isSmall) {
            return ArmorStandVariants.SMALL_ARMOR_STAND.getStack();
        } else if (hasArms) {
            return ArmorStandVariants.ARMOR_STAND_WITH_ARMS.getStack();
        } else {
            return new ItemStack(Items.ARMOR_STAND);
        }
    }

    private static class ArmorStandVariant extends ItemVariant {
        protected ArmorStandVariant(ItemStack itemStack) {
            super(itemStack);
        }

        public static @NotNull ArmorStandVariant create(@NotNull String modelName, boolean isSmall, boolean showArms) {
            CompoundTag compoundTag = new CompoundTag();
            compoundTag.putBoolean("Small", isSmall);
            compoundTag.putBoolean("ShowArms", showArms);

            CustomModelData customModelData = new CustomModelData(
                List.of(),
                List.of(),
                List.of(modelName),
                List.of()
            );

            ItemStack itemStack = new ItemStack(Items.ARMOR_STAND);
            itemStack.set(DataComponents.ENTITY_DATA, TypedEntityData.of(EntityType.ARMOR_STAND, compoundTag));
            itemStack.set(DataComponents.CUSTOM_MODEL_DATA, customModelData);

            if (isSmall) {
                itemStack.set(
                    DataComponents.ITEM_NAME,
                    Component.translatableWithFallback(
                        "item.vanilla_upgrade.small_armor_stand",
                        "Small Armor Stand"
                    )
                );
            }

            return new ArmorStandVariant(itemStack);
        }
    }
}
