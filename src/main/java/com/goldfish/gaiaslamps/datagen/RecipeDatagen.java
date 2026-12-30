package com.goldfish.gaiaslamps.datagen;

import java.util.concurrent.CompletableFuture;

import com.goldfish.gaiaslamps.GaiasLamps;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.core.HolderLookup.Provider;

public class RecipeDatagen extends RecipeProvider {
    public RecipeDatagen(PackOutput output, CompletableFuture<Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput consumer) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, GaiasLamps.OAK_LAMP_ITEM.get())
                .requires(Items.OAK_LOG)
                .requires(Items.TORCH)
                .unlockedBy("has_oak_log", has(Items.OAK_LOG))
                .unlockedBy("has_torch", has(Items.TORCH))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, GaiasLamps.BIRCH_LAMP_ITEM.get())
                .requires(Items.BIRCH_LOG)
                .requires(Items.TORCH)
                .unlockedBy("has_birch_log", has(Items.BIRCH_LOG))
                .unlockedBy("has_torch", has(Items.TORCH))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, GaiasLamps.ACACIA_LAMP_ITEM.get())
                .requires(Items.ACACIA_LOG)
                .requires(Items.TORCH)
                .unlockedBy("has_acacia_log", has(Items.ACACIA_LOG))
                .unlockedBy("has_torch", has(Items.TORCH))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, GaiasLamps.CHERRY_LAMP_ITEM.get())
                .requires(Items.CHERRY_LOG)
                .requires(Items.TORCH)
                .unlockedBy("has_cherry_log", has(Items.CHERRY_LOG))
                .unlockedBy("has_torch", has(Items.TORCH))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, GaiasLamps.JUNGLE_LAMP_ITEM.get())
                .requires(Items.JUNGLE_LOG)
                .requires(Items.TORCH)
                .unlockedBy("has_jungle_log", has(Items.JUNGLE_LOG))
                .unlockedBy("has_torch", has(Items.TORCH))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, GaiasLamps.SPRUCE_LAMP_ITEM.get())
                .requires(Items.SPRUCE_LOG)
                .requires(Items.TORCH)
                .unlockedBy("has_spruce_log", has(Items.SPRUCE_LOG))
                .unlockedBy("has_torch", has(Items.TORCH))
                .save(consumer);
    }

    public static class Runner extends RecipeDatagen {
        public Runner(PackOutput output, CompletableFuture<Provider> registries) {
            super(output, registries);
        }
    }
}