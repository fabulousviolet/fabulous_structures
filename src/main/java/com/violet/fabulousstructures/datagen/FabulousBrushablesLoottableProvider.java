package com.violet.fabulousstructures.datagen;

import com.violet.fabulousstructures.core.FabulousStructures;
import com.violet.fabulousstructures.item.FabulousItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.SingleRegistryBootstrap;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Collections;
import java.util.List;

public class FabulousBrushablesLoottableProvider implements LootTableSubProvider {
    private final LootTableSubProvider.Context output;

    public FabulousBrushablesLoottableProvider(LootTableSubProvider.Context output) {
        this.output = output;
    }
    @Override
    public void run() {
        output.accept(
                ResourceKey.create(
                        Registries.LOOT_TABLE,
                        Identifier.fromNamespaceAndPath(FabulousStructures.MODID,
                                "archaeology/resonating_voidstone"
                        )
                ),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.exactly(1))
                                        .add(
                                                LootItem.lootTableItem(FabulousItems.LATICITE_DUST)
                                        )
                        )
        );
    }

    public static SingleRegistryBootstrap<LootTable> create() {
        return new LootTableProvider(Collections.emptySet(), List.of(
                new LootTableProvider.SubProviderEntry(FabulousBrushablesLoottableProvider::new, LootContextParamSets.ARCHAEOLOGY)
        ));
    }
}
