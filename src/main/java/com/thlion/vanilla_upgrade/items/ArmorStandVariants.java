package com.thlion.vanilla_upgrade.items;

import com.thlion.vanilla_upgrade.utils.ItemVariant;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomModelData;
import net.minecraft.world.item.component.TypedEntityData;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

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
        protected ArmorStandVariant(Item item, DataComponentPatch components) {
            super(item, components);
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

            DataComponentPatch.Builder components = DataComponentPatch.builder()
                .set(DataComponents.ENTITY_DATA, TypedEntityData.of(EntityType.ARMOR_STAND, compoundTag))
                .set(DataComponents.CUSTOM_MODEL_DATA, customModelData);

            Component itemName = getItemTranslationWithFallback(isSmall, showArms);
            if (itemName != null) {
                components.set(DataComponents.ITEM_NAME, itemName);
            }

            return new ArmorStandVariant(Items.ARMOR_STAND, components.build());
        }

        @Contract("true, _ -> !null; false, true -> !null")
        private static @Nullable Component getItemTranslationWithFallback(boolean isSmall, boolean hasArms) {
            if (isSmall) {
                String fallback = hasArms
                    ? "Small Armor Stand With Arms"
                    : "Small Armor Stand";

                return Component.translatableWithFallback(
                    "item.vanilla_upgrade.small_armor_stand",
                    fallback
                );
            } else if (hasArms) {
                return Component.translatableWithFallback(
                    "item.vanilla_upgrade.armor_stand_with_arms",
                    "Armor Stand With Arms"
                );
            }

            return null;
        }
    }
}
