package com.violet.fabulousstructures.block_entity;

import com.violet.fabulousstructures.block.FabulousBlocks;
import com.violet.fabulousstructures.block_entity.custom.ResonatingVoidstone;
import com.violet.fabulousstructures.core.FabulousStructures;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BrushableBlockEntity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FabulousBlockEntities {


    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, FabulousStructures.MODID);

    public static void register(IEventBus event_bus) {
        BLOCK_ENTITY_TYPES.register(event_bus);
    }
}

