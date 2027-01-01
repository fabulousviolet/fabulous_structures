package com.violet.fabulousstructures.core;

import com.violet.fabulousstructures.datagen.*;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;


@EventBusSubscriber(modid = FabulousStructures.MODID)
public class FabulousStructuresDatagen {
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        var lookupProvider = event.getReloadableLookupProvider();
        event.createReloadableRegistryObjects(
                new RegistrySetBuilder()
                        .add(Registries.LOOT_TABLE,FabulousChestLoot.create())
                        .add(Registries.LOOT_TABLE, FabulousBrushablesLoottableProvider.create())
                        .add(Registries.LOOT_TABLE, FabulousBlockLoottableProvider.create())
                        .add(RecipeProvider.asBootstrap(FabulousRecipeProvider::new))
        );
        generator.addProvider(true,new FabulousModelProvider(output));
        generator.addProvider(true,new FabulousBlockTagProvider(output, lookupProvider));
        generator.addProvider(true,new FabulousEquipmentAssetProvider(output));
    }
}
