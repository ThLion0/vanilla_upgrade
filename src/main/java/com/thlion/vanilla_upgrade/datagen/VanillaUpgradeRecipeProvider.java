package com.thlion.vanilla_upgrade.datagen;

import com.thlion.vanilla_upgrade.VanillaUpgradeMod;
import com.thlion.vanilla_upgrade.items.ArmorStandVariants;
import com.thlion.vanilla_upgrade.items.ItemFrameVariants;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class VanillaUpgradeRecipeProvider extends FabricRecipeProvider {
    public VanillaUpgradeRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public @NotNull String getName() {
        return "Vanilla Upgrade Recipes";
    }

    @Override
    protected @NotNull RecipeProvider createRecipeProvider(HolderLookup.@NotNull Provider registries, @NotNull RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                this.generateArmorStandRecipes();
                this.generateItemFrameRecipes();
            }

            private void generateArmorStandRecipes() {
                this.armorStandRecipe(
                    "armor_stand_with_arms",
                    ArmorStandVariants.ARMOR_STAND_WITH_ARMS.getStackTemplate(),
                    " / ",
                    "///",
                    "/_/"
                );

                this.armorStandRecipe(
                    "small_armor_stand",
                    ArmorStandVariants.SMALL_ARMOR_STAND.getStackTemplate(),
                    " / ",
                    "/_/"
                );

                this.armorStandRecipe(
                    "small_armor_stand_with_arms",
                    ArmorStandVariants.SMALL_ARMOR_STAND_WITH_ARMS.getStackTemplate(),
                    "///",
                    "/_/"
                );
            }

            private void armorStandRecipe(String id, ItemStackTemplate result, String ... pattern) {
                Map<Character, Ingredient> key = new LinkedHashMap<>();
                key.put('/', Ingredient.of(Items.STICK));
                key.put('_', Ingredient.of(Items.SMOOTH_STONE_SLAB));

                this.output.accept(
                    recipeKey(id),
                    new ShapedRecipe(craftingCommonInfo(), craftingBookInfo(), ShapedRecipePattern.of(key, List.of(pattern)), result),
                    null
                );
            }

            private void generateItemFrameRecipes() {
                this.shapelessRecipe(
                    "invisible_item_frame",
                    ItemFrameVariants.INVISIBLE_ITEM_FRAME.getStackTemplate(),
                    Items.ITEM_FRAME,
                    Items.PHANTOM_MEMBRANE
                );

                this.shapelessRecipe(
                    "invisible_glow_item_frame",
                    ItemFrameVariants.INVISIBLE_GLOW_ITEM_FRAME.getStackTemplate(),
                    Items.GLOW_ITEM_FRAME,
                    Items.PHANTOM_MEMBRANE
                );

                this.shapelessRecipe("clear_item_frame", new ItemStackTemplate(Items.ITEM_FRAME), Items.ITEM_FRAME);
                this.shapelessRecipe("clear_glow_item_frame", new ItemStackTemplate(Items.GLOW_ITEM_FRAME), Items.GLOW_ITEM_FRAME);
            }

            private void shapelessRecipe(String id, ItemStackTemplate result, Item ... ingredients) {
                this.output.accept(
                    recipeKey(id),
                    new ShapelessRecipe(
                        craftingCommonInfo(),
                        craftingBookInfo(),
                        result,
                        Arrays.stream(ingredients).map(Ingredient::of).toList()
                    ),
                    null
                );
            }
        };
    }

    @Contract(value = " -> new", pure = true)
    private static Recipe.@NotNull CommonInfo craftingCommonInfo() {
        return RecipeBuilder.createCraftingCommonInfo(true);
    }

    @Contract(" -> new")
    private static CraftingRecipe.@NotNull CraftingBookInfo craftingBookInfo() {
        return RecipeBuilder.createCraftingBookInfo(RecipeCategory.MISC, null);
    }

    private static @NotNull ResourceKey<Recipe<?>> recipeKey(String path) {
        return ResourceKey.create(Registries.RECIPE, VanillaUpgradeMod.makeIdentifier(path));
    }
}
