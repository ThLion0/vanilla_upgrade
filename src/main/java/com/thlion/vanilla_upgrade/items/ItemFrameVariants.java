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
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ItemFrameVariants {
    public static final ItemVariant INVISIBLE_ITEM_FRAME;
    public static final ItemVariant INVISIBLE_GLOW_ITEM_FRAME;

    static {
        INVISIBLE_ITEM_FRAME = ItemFrameVariant.create("invisible_item_frame", false);
        INVISIBLE_GLOW_ITEM_FRAME = ItemFrameVariant.create("invisible_glow_item_frame", true);
    }

    public static @NotNull ItemStack getItemFrameVariant(boolean isGlow, boolean isInvisible) {
        if (isGlow && isInvisible) {
            return INVISIBLE_GLOW_ITEM_FRAME.getStack();
        } else if (isGlow) {
            return new ItemStack(Items.GLOW_ITEM_FRAME);
        } else if (isInvisible) {
            return INVISIBLE_ITEM_FRAME.getStack();
        } else {
            return new ItemStack(Items.ITEM_FRAME);
        }
    }

    private static class ItemFrameVariant extends ItemVariant {
        protected ItemFrameVariant(Item item, DataComponentPatch components) {
            super(item, components);
        }

        public static @NotNull ItemFrameVariant create(String itemId, boolean isGlow) {
            CompoundTag compoundTag = new CompoundTag();
            compoundTag.putBoolean("Invisible", true);

            CustomModelData customModelData = new CustomModelData(
                List.of(),
                List.of(),
                List.of(itemId),
                List.of()
            );

            EntityType<?> entityType = isGlow
                ? EntityType.GLOW_ITEM_FRAME
                : EntityType.ITEM_FRAME;

            Item baseItem = isGlow
                ? Items.GLOW_ITEM_FRAME
                : Items.ITEM_FRAME;

            String translationFallback = isGlow
                ? "Invisible Glow Item Frame"
                : "Invisible Item Frame";

            Component itemTranslationKey = Component.translatableWithFallback(
                "item.vanilla_upgrade." + itemId,
                translationFallback
            );

            DataComponentPatch components = DataComponentPatch.builder()
                .set(DataComponents.ENTITY_DATA, TypedEntityData.of(entityType, compoundTag))
                .set(DataComponents.CUSTOM_MODEL_DATA, customModelData)
                .set(DataComponents.ITEM_NAME, itemTranslationKey)
                .build();

            return new ItemFrameVariant(baseItem, components);
        }
    }
}
