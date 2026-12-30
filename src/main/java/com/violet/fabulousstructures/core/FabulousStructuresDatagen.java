package com.violet.fabulousstructures.core;

import com.violet.fabulous_adventures.datagen.FabulousBlockLoottableProvider;
import com.violet.fabulousstructures.datagen.FabulousChestLoot;
import com.violet.fabulousstructures.datagen.FabulousModelProvider;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import javax.xml.crypto.Data;
import java.util.Collections;
import java.util.List;

@EventBusSubscriber(modid = FabulousStructures.MODID)
public class FabulousStructuresDatagen {
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        event.createReloadableRegistryObjects(
                new RegistrySetBuilder()
                        .add(Registries.LOOT_TABLE,FabulousChestLoot.create())
        );
        generator.addProvider(true,new FabulousModelProvider(output));
    }
}
