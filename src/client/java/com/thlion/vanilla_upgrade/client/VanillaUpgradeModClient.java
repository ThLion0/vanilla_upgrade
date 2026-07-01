package com.thlion.vanilla_upgrade.client;

import com.thlion.vanilla_upgrade.items.ArmorStandVariants;
import com.thlion.vanilla_upgrade.items.ItemFrameVariants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;

public class VanillaUpgradeModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
            .register((creativeTab) -> {
                creativeTab.insertAfter(Items.ARMOR_STAND, ArmorStandVariants.ARMOR_STAND_WITH_ARMS.getStack());
                creativeTab.insertAfter(Items.ARMOR_STAND, ArmorStandVariants.SMALL_ARMOR_STAND.getStack());
                creativeTab.insertAfter(Items.ARMOR_STAND, ArmorStandVariants.SMALL_ARMOR_STAND_WITH_ARMS.getStack());

                creativeTab.insertAfter(Items.ITEM_FRAME, ItemFrameVariants.INVISIBLE_ITEM_FRAME.getStack());
                creativeTab.insertAfter(Items.GLOW_ITEM_FRAME, ItemFrameVariants.INVISIBLE_GLOW_ITEM_FRAME.getStack());
            });
	}
}