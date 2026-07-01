package com.thlion.vanilla_upgrade;

import com.thlion.vanilla_upgrade.utils.UpgradeGameRules;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.fabricmc.fabric.api.registry.FlattenableBlockRegistry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VanillaUpgradeMod implements ModInitializer {
	public static final String MOD_ID = "vanilla_upgrade";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        UpgradeGameRules.register();

        this.updateItemComponents();
        this.updateShovelFlattenables();
	}

    private void updateItemComponents() {
        DefaultItemComponentEvents.MODIFY.register(context -> context.modify(
            Items.CAKE,
            builder -> builder.set(DataComponents.MAX_STACK_SIZE, 3)
        ));
    }

    private void updateShovelFlattenables() {
        FlattenableBlockRegistry.register(Blocks.PODZOL, Blocks.DIRT.defaultBlockState());
        FlattenableBlockRegistry.register(Blocks.MYCELIUM, Blocks.DIRT.defaultBlockState());
        FlattenableBlockRegistry.register(Blocks.COARSE_DIRT, Blocks.DIRT.defaultBlockState());
        FlattenableBlockRegistry.register(Blocks.ROOTED_DIRT, Blocks.DIRT.defaultBlockState());

        FlattenableBlockRegistry.register(Blocks.WARPED_NYLIUM, Blocks.NETHERRACK.defaultBlockState());
        FlattenableBlockRegistry.register(Blocks.CRIMSON_NYLIUM, Blocks.NETHERRACK.defaultBlockState());

        FlattenableBlockRegistry.register(Blocks.SOUL_SAND, Blocks.SOUL_SOIL.defaultBlockState());
    }

    @Contract("_ -> new")
    public static @NotNull Identifier makeIdentifier(String key) {
        return Identifier.fromNamespaceAndPath(MOD_ID, key);
    }
}
