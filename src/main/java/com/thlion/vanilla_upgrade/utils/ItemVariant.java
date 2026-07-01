package com.thlion.vanilla_upgrade.utils;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;

public class ItemVariant {
    private final ItemStack itemStack;

    protected ItemVariant(ItemStack itemStack) {
        this.itemStack = itemStack;
    }

    public ItemStack getStack() {
        return this.itemStack.copy();
    }

    public ItemStackTemplate getStackTemplate() {
        return new ItemStackTemplate(
            this.itemStack.getItem(),
            this.itemStack.getComponentsPatch()
        );
    }
}
