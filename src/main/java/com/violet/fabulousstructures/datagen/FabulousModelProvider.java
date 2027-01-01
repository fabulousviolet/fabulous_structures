package com.violet.fabulousstructures.datagen;

import com.violet.fabulousstructures.block.FabulousBlocks;
import com.violet.fabulousstructures.core.FabulousStructures;
import com.violet.fabulousstructures.item.FabulousItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.neoforged.neoforge.registries.DeferredBlock;

public class FabulousModelProvider extends ModelProvider {
    public FabulousModelProvider(PackOutput output) {
        super(output, FabulousStructures.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        createBlockFamily(
                blockModels,
                FabulousBlocks.VOIDSTONE,
                FabulousBlocks.VOIDSTONE_STAIRS,
                FabulousBlocks.VOIDSTONE_SLAB,
                FabulousBlocks.VOIDSTONE_WALL
        );
        createBlockFamily(
                blockModels,
                FabulousBlocks.POLISHED_VOIDSTONE,
                FabulousBlocks.POLISHED_VOIDSTONE_STAIRS,
                FabulousBlocks.POLISHED_VOIDSTONE_SLAB,
                FabulousBlocks.POLISHED_VOIDSTONE_WALL
        );
        createBlockFamily(
                blockModels,
                FabulousBlocks.VOIDSTONE_BRICKS,
                FabulousBlocks.VOIDSTONE_BRICK_STAIRS,
                FabulousBlocks.VOIDSTONE_BRICK_SLAB,
                FabulousBlocks.VOIDSTONE_BRICK_WALL
        );
        blockModels.createTrivialBlock(FabulousBlocks.CHISELED_VOIDSTONE.get(), TexturedModel.COLUMN);
        blockModels.createTrivialCube(FabulousBlocks.RESONATING_VOIDSTONE.get());
        blockModels.createTrivialCube(FabulousBlocks.LATICITE_BLOCK.get());
        itemModels.generateFlatItem(FabulousItems.LATICITE_CHUNK.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(FabulousItems.LATICITE_DUST.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(FabulousItems.LATICITE_INGOT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(FabulousItems.ACTIVATED_WIND_CHARGE.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateElytra(FabulousItems.REINFORCED_ELYTRA.get());
    }
    private void createBlockFamily(
            BlockModelGenerators models,
            DeferredBlock<Block> base,
            DeferredBlock<StairBlock> stairs,
            DeferredBlock<SlabBlock> slab,
            DeferredBlock<WallBlock> wall
    ) {
        var family = models.family(base.get());

        family.stairs(stairs.get());
        family.slab(slab.get());
        family.wall(wall.get());
    }

}
