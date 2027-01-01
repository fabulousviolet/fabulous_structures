package com.violet.fabulousstructures.datagen;

import com.violet.fabulousstructures.block.FabulousBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.SingleRegistryBootstrap;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.Collections;
import java.util.List;
import java.util.Set;

public class FabulousBlockLoottableProvider extends BlockLootSubProvider {
    protected FabulousBlockLoottableProvider( Context context) {
        super(Set.of(), FeatureFlags.DEFAULT_FLAGS, context);
    }

    public static SingleRegistryBootstrap<LootTable> create() {
        return new LootTableProvider(Collections.emptySet(), List.of(
                new LootTableProvider.SubProviderEntry(FabulousBlockLoottableProvider::new, LootContextParamSets.BLOCK)
        ));
    }

    @Override
    protected void generate() {
        dropSelf(FabulousBlocks.VOIDSTONE.get());
        dropSelf(FabulousBlocks.VOIDSTONE_WALL.get());
        add(FabulousBlocks.VOIDSTONE_SLAB.get(),
                block -> createSlabItemTable(FabulousBlocks.VOIDSTONE_SLAB.get()))
                ;
        dropSelf(FabulousBlocks.VOIDSTONE_STAIRS.get());
        dropSelf(FabulousBlocks.VOIDSTONE_BRICKS.get());
        add(FabulousBlocks.VOIDSTONE_BRICK_SLAB.get(),
                block -> createSlabItemTable(FabulousBlocks.VOIDSTONE_BRICK_SLAB.get()))
        ;
        dropSelf(FabulousBlocks.VOIDSTONE_BRICK_STAIRS.get());
        dropSelf(FabulousBlocks.VOIDSTONE_BRICK_WALL.get());
        dropSelf(FabulousBlocks.POLISHED_VOIDSTONE.get());
        add(FabulousBlocks.POLISHED_VOIDSTONE_SLAB.get(),
                block -> createSlabItemTable(FabulousBlocks.POLISHED_VOIDSTONE_SLAB.get()))
        ;
        dropSelf(FabulousBlocks.POLISHED_VOIDSTONE_STAIRS.get());
        dropSelf(FabulousBlocks.POLISHED_VOIDSTONE_WALL.get());
        dropSelf(FabulousBlocks.CHISELED_VOIDSTONE.get());

        dropWhenSilkTouch(FabulousBlocks.RESONATING_VOIDSTONE.get());

        dropSelf(FabulousBlocks.LATICITE_BLOCK.get());

    }
    @Override
    protected Iterable<Block> getKnownBlocks() {
        return FabulousBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
