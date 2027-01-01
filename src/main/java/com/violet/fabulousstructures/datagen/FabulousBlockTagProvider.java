package com.violet.fabulousstructures.datagen;

import com.violet.fabulousstructures.block.FabulousBlocks;
import com.violet.fabulousstructures.core.FabulousStructures;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class FabulousBlockTagProvider extends BlockTagsProvider {
    public FabulousBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, FabulousStructures.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(BlockTags.WALLS)
                .add(FabulousBlocks.VOIDSTONE_WALL.key())
                .add(FabulousBlocks.POLISHED_VOIDSTONE_WALL.key())
                .add(FabulousBlocks.VOIDSTONE_BRICK_WALL.key());
        this.tag(BlockTags.BEACON_BASE_BLOCKS)
                .add(FabulousBlocks.LATICITE_BLOCK.key());
    }
}
