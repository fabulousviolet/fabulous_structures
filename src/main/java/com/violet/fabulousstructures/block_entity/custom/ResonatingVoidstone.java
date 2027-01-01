package com.violet.fabulousstructures.block_entity.custom;

import com.violet.fabulousstructures.block_entity.FabulousBlockEntities;
import com.violet.fabulousstructures.core.FabulousStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.entity.BrushableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class ResonatingVoidstone extends BrushableBlockEntity {
    public ResonatingVoidstone(BlockPos worldPosition, BlockState blockState) {
        super(worldPosition, blockState);
        setLootTable(ResourceKey.create(
                        Registries.LOOT_TABLE,
                        Identifier.fromNamespaceAndPath(
                                FabulousStructures.MODID,
                                "archaeology/resonating_voidstone"
                        )
                ),
                0L);
    }
}
