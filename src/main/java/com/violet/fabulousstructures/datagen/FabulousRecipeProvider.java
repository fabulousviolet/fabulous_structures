package com.violet.fabulousstructures.datagen;

import com.violet.fabulousstructures.block.FabulousBlocks;
import com.violet.fabulousstructures.core.FabulousStructures;
import com.violet.fabulousstructures.item.FabulousItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.Set;

public class FabulousRecipeProvider extends RecipeProvider {
    public FabulousRecipeProvider(
            BootstrapContext<Recipe<?>> recipeOutput,
            BootstrapContext<Advancement> advancementOutput
    ) {
        super(recipeOutput, advancementOutput);
    }

    public static MultiRegistryBootstrap create() {
        return new MultiRegistryBootstrap() {
            @Override
            public Set<ResourceKey<? extends Registry<?>>> requestedRegistries() {
                return Set.of(Registries.RECIPE, Registries.ADVANCEMENT);
            }

            @Override
            public void run(MultiRegistryBootstrap.BootstrapGetter registries) {
                new FabulousRecipeProvider(registries.get(Registries.RECIPE), registries.get(Registries.ADVANCEMENT)).buildRecipes();
            }
        };
    }

    String modId = FabulousStructures.MODID + ":";
    @Override
    protected void buildRecipes() {
        
        this.threeByThreePacker(RecipeCategory.MISC, FabulousItems.LATICITE_CHUNK,FabulousItems.LATICITE_DUST);
        this.shapeless(RecipeCategory.MISC,FabulousItems.LATICITE_DUST,9)
                .requires(FabulousItems.LATICITE_CHUNK)
                .unlockedBy(getHasName(FabulousItems.LATICITE_CHUNK),this.has(FabulousItems.LATICITE_CHUNK))
                .save(output,modId+"unpack_laticite_chunk");
        this.threeByThreePacker(RecipeCategory.MISC, FabulousBlocks.LATICITE_BLOCK,FabulousItems.LATICITE_INGOT);
        this.shapeless(RecipeCategory.MISC,FabulousItems.LATICITE_INGOT,9)
                .requires(FabulousBlocks.LATICITE_BLOCK)
                .unlockedBy(getHasName(FabulousBlocks.LATICITE_BLOCK),this.has(FabulousBlocks.LATICITE_BLOCK))
                .save(output,modId+"unpack_laticite_block");
        this.shapeless(RecipeCategory.TRANSPORTATION,FabulousItems.ACTIVATED_WIND_CHARGE)
                .requires(FabulousItems.LATICITE_DUST)
                .requires(Items.WIND_CHARGE)
                .unlockedBy(getHasName(FabulousItems.LATICITE_DUST),has(FabulousItems.LATICITE_DUST))
                .save(output,modId+"activated_wind_charge_ct");
        this.oreCooking(SmeltingRecipe::new,List.of(FabulousItems.LATICITE_CHUNK),RecipeCategory.MISC, CookingBookCategory.MISC,FabulousItems.LATICITE_INGOT,1.0F,200,"_from_smelting_");
        this.oreCooking(BlastingRecipe::new,List.of(FabulousItems.LATICITE_CHUNK),RecipeCategory.MISC, CookingBookCategory.MISC,FabulousItems.LATICITE_INGOT,1.0F,100,"_from_blasting_");
        this.shaped(RecipeCategory.TRANSPORTATION,FabulousItems.REINFORCED_ELYTRA)
                .define('A',FabulousItems.LATICITE_INGOT)
                .define('B',Items.ELYTRA)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy(getHasName(Items.ELYTRA),has(Items.ELYTRA))
                .save(output,modId+"reinforced_elytra_ct");

        this.chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, FabulousBlocks.CHISELED_VOIDSTONE, Ingredient.of(FabulousBlocks.VOIDSTONE_SLAB)).unlockedBy(getHasName(FabulousBlocks.VOIDSTONE),has(FabulousBlocks.VOIDSTONE)).save(output,modId+"chiseled_voidstone_from_voidstone_ct");
        this.chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, FabulousBlocks.CHISELED_VOIDSTONE, Ingredient.of(FabulousBlocks.POLISHED_VOIDSTONE_SLAB)).unlockedBy(getHasName(FabulousBlocks.POLISHED_VOIDSTONE),has(FabulousBlocks.POLISHED_VOIDSTONE)).save(output,modId+"chiseled_voidstone_from_polished_voidstone_ct");
        this.chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, FabulousBlocks.CHISELED_VOIDSTONE, Ingredient.of(FabulousBlocks.VOIDSTONE_BRICK_SLAB)).unlockedBy(getHasName(FabulousBlocks.VOIDSTONE_BRICKS),has(FabulousBlocks.VOIDSTONE_BRICKS)).save(output,modId+"chiseled_voidstone_from_voidstone_bricks_ct");
        this.cut(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.POLISHED_VOIDSTONE,FabulousBlocks.VOIDSTONE);
        this.cut(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICKS,FabulousBlocks.POLISHED_VOIDSTONE);
        this.slab(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_SLAB,FabulousBlocks.VOIDSTONE);
        this.slab(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.POLISHED_VOIDSTONE_SLAB,FabulousBlocks.POLISHED_VOIDSTONE);
        this.slab(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICK_SLAB,FabulousBlocks.VOIDSTONE_BRICKS);
        this.stairBuilder(FabulousBlocks.VOIDSTONE_STAIRS, Ingredient.of(FabulousBlocks.VOIDSTONE)).unlockedBy(getHasName(FabulousBlocks.VOIDSTONE),has(FabulousBlocks.VOIDSTONE)).save(output,modId+"voidstone_stairs_ct");
        this.stairBuilder(FabulousBlocks.POLISHED_VOIDSTONE_STAIRS, Ingredient.of(FabulousBlocks.POLISHED_VOIDSTONE)).unlockedBy(getHasName(FabulousBlocks.POLISHED_VOIDSTONE),has(FabulousBlocks.POLISHED_VOIDSTONE)).save(output,modId+"polished_voidstone_stairs_ct");
        this.stairBuilder(FabulousBlocks.VOIDSTONE_BRICK_STAIRS, Ingredient.of(FabulousBlocks.VOIDSTONE_BRICKS)).unlockedBy(getHasName(FabulousBlocks.VOIDSTONE_BRICKS),has(FabulousBlocks.VOIDSTONE_BRICKS)).save(output,modId+"voidstone_brick_stairs_ct");
        this.wall(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_WALL,FabulousBlocks.VOIDSTONE);
        this.wall(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.POLISHED_VOIDSTONE_WALL,FabulousBlocks.POLISHED_VOIDSTONE);
        this.wall(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICK_WALL,FabulousBlocks.VOIDSTONE_BRICKS);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_SLAB,FabulousBlocks.VOIDSTONE,2);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_STAIRS,FabulousBlocks.VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_WALL,FabulousBlocks.VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.CHISELED_VOIDSTONE,FabulousBlocks.VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.POLISHED_VOIDSTONE,FabulousBlocks.VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.POLISHED_VOIDSTONE_SLAB,FabulousBlocks.VOIDSTONE,2);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.POLISHED_VOIDSTONE_STAIRS,FabulousBlocks.VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.POLISHED_VOIDSTONE_WALL,FabulousBlocks.VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICKS,FabulousBlocks.VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICK_SLAB,FabulousBlocks.VOIDSTONE,2);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICK_STAIRS,FabulousBlocks.VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICK_WALL,FabulousBlocks.VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.CHISELED_VOIDSTONE,FabulousBlocks.POLISHED_VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.POLISHED_VOIDSTONE_SLAB,FabulousBlocks.POLISHED_VOIDSTONE,2);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.POLISHED_VOIDSTONE_STAIRS,FabulousBlocks.POLISHED_VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.POLISHED_VOIDSTONE_WALL,FabulousBlocks.POLISHED_VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICKS,FabulousBlocks.POLISHED_VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICK_SLAB,FabulousBlocks.POLISHED_VOIDSTONE,2);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICK_STAIRS,FabulousBlocks.POLISHED_VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICK_WALL,FabulousBlocks.POLISHED_VOIDSTONE);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.CHISELED_VOIDSTONE,FabulousBlocks.VOIDSTONE_BRICKS);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICK_SLAB,FabulousBlocks.VOIDSTONE_BRICKS,2);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICK_STAIRS,FabulousBlocks.VOIDSTONE_BRICKS);
        this.stonecutting(RecipeCategory.BUILDING_BLOCKS,FabulousBlocks.VOIDSTONE_BRICK_WALL,FabulousBlocks.VOIDSTONE_BRICKS);
    }
    
    private void stonecutting(RecipeCategory category, ItemLike result, ItemLike base){
        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(base),
                        category,
                        result,
                        1
                )
                .unlockedBy(
                        getHasName(base),
                        has(base)
                )
                .save(output, modId + getItemName(result) + "_from_" + getItemName(base)+ "_stonecutting");
    }
    private void stonecutting(RecipeCategory category, ItemLike result, ItemLike base,int count){
        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(base),
                        category,
                        result,
                        count
                )
                .unlockedBy(
                        getHasName(base),
                        has(base)
                )
                .save(output, modId + getItemName(result) + "_from_" + getItemName(base)+ "_stonecutting");
    }

    protected <T extends AbstractCookingRecipe> void oreCooking(AbstractCookingRecipe.Factory<T> factory, List<ItemLike> smeltables, RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result, float experience, int cookingTime, String fromDesc) {
        for (ItemLike item : smeltables) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(item), craftingCategory, cookingCategory, result, experience, cookingTime, factory).unlockedBy(getHasName(item), this.has(item)).save(output, modId + getItemName(result) + fromDesc + "_" + getItemName(item));
        }

    }
}
