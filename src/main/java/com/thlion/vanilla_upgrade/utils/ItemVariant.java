package com.thlion.vanilla_upgrade.utils;

import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import org.jetbrains.annotations.NotNull;

public class ItemVariant {
    private final Item item;
    private final DataComponentPatch components;

    protected ItemVariant(@NotNull ItemStack itemStack) {
        this(itemStack.getItem(), itemStack.getComponentsPatch());
    }

    protected ItemVariant(Item item, DataComponentPatch components) {
        this.item = item;
        this.components = components;
    }

    public ItemStack getStack() {
        return this.getStackTemplate().create();
    }

    public ItemStackTemplate getStackTemplate() {
        return new ItemStackTemplate(this.item, this.components);
    }
}
