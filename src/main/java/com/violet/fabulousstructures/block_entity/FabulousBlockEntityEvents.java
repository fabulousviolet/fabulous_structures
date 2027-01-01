package com.violet.fabulousstructures.block_entity;

import com.violet.fabulousstructures.block.FabulousBlocks;
import com.violet.fabulousstructures.core.FabulousStructures;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;

@EventBusSubscriber(
        modid = FabulousStructures.MODID
)
public class FabulousBlockEntityEvents {

    @SubscribeEvent
    public static void onBlockEntityTypeAddBlocks(
            BlockEntityTypeAddBlocksEvent event
    ) {
        event.modify(
                BlockEntityTypes.BRUSHABLE_BLOCK,
                FabulousBlocks.RESONATING_VOIDSTONE.get()
        );
    }
}
