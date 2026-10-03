package com.violet.fabulousstructures.datagen;

import com.violet.fabulous_adventures.datagen.FabulousBlockLoottableProvider;
import com.violet.fabulous_adventures.item.FabulousItems;
import com.violet.fabulousstructures.core.FabulousStructures;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.SingleRegistryBootstrap;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.data.worldgen.Structures;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.StructureTags;
import net.minecraft.util.valueproviders.FloatProviders;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.*;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;


import java.util.Collections;
import java.util.List;
import java.util.function.BiConsumer;

public class FabulousChestLoot implements LootTableSubProvider {
    private final LootTableSubProvider.Context output;
    private final HolderGetter<Enchantment> enchantments;
    private final HolderGetter<Structure> structures;
    FabulousChestLoot(LootTableSubProvider.Context output){
        this.output = output;
        this.enchantments = output.lookup(Registries.ENCHANTMENT);
        this.structures = output.lookup(Registries.STRUCTURE);
    }
    public static SingleRegistryBootstrap<LootTable> create() {
        return new LootTableProvider(Collections.emptySet(), List.of(
                new LootTableProvider.SubProviderEntry(FabulousChestLoot::new, LootContextParamSets.CHEST)
        ));
    }
    @Override
    public void run() {

        output.accept(
                ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(FabulousStructures.MODID, "chests/mining_rift_regular")),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.between(1, 2))
                                        .add(LootItem.lootTableItem(Items.GOLDEN_APPLE).setWeight(20).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2))))
                                        .add(LootItem.lootTableItem(Items.ENCHANTED_GOLDEN_APPLE))
                                        .add(LootItem.lootTableItem(Items.NAME_TAG).setWeight(20))
                                        .add(LootItem.lootTableItem(Items.BUCKET).setWeight(10))
                                        .add(LootItem.lootTableItem(Items.BOOK).setWeight(10).apply(EnchantRandomlyFunction.randomApplicableEnchantment(this.enchantments)))
                                        .add(LootItem.lootTableItem(Items.GOLDEN_PICKAXE).setWeight(5).apply(EnchantRandomlyFunction.randomApplicableEnchantment(this.enchantments)))
                                        .add(EmptyLootItem.emptyItem().setWeight(5))
                        )
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.between(3, 6))
                                        .add(LootItem.lootTableItem(Items.IRON_INGOT).setWeight(15).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 5))))
                                        .add(LootItem.lootTableItem(Items.GOLD_INGOT).setWeight(10).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))
                                        .add(LootItem.lootTableItem(Items.REDSTONE).setWeight(5).apply(SetItemCountFunction.setCount(ContextIntProviders.between(4, 9))))
                                        .add(LootItem.lootTableItem(Items.EMERALD).setWeight(5).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 5))))
                                        .add(LootItem.lootTableItem(Items.DIAMOND).setWeight(3).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2))))
                                        .add(LootItem.lootTableItem(Items.COAL).setWeight(10).apply(SetItemCountFunction.setCount(ContextIntProviders.between(3, 8))))
                                        .add(LootItem.lootTableItem(Items.BREAD).setWeight(15).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))
                                        .add(LootItem.lootTableItem(Items.GLOW_BERRIES).setWeight(15).apply(SetItemCountFunction.setCount(ContextIntProviders.between(3, 6))))
                                        .add(LootItem.lootTableItem(Items.DARK_OAK_LOG).setWeight(15).apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 5))))
                                        .add(LootItem.lootTableItem(Items.RAW_GOLD_BLOCK).setWeight(3).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2))))
                        )
        );
        output.accept(
                ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(FabulousStructures.MODID, "chests/mining_rift_lodge")),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.between(1, 3))
                                        .add(LootItem.lootTableItem(Items.GOLDEN_APPLE).setWeight(20).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2))))
                                        .add(LootItem.lootTableItem(Items.ENCHANTED_GOLDEN_APPLE))
                                        .add(LootItem.lootTableItem(Items.BOOK).setWeight(10).apply(EnchantRandomlyFunction.randomApplicableEnchantment(this.enchantments)))
                                        .add(LootItem.lootTableItem(Items.DIAMOND_PICKAXE).setWeight(2))
                                        .add(LootItem.lootTableItem(Items.IRON_PICKAXE).setWeight(10).apply(EnchantRandomlyFunction.randomApplicableEnchantment(this.enchantments)))
                                        .add(LootItem.lootTableItem(Items.WRITABLE_BOOK).setWeight(10))
                                        .add(LootItem.lootTableItem(Items.DIAMOND).setWeight(7).apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4))))
                                        .add(LootItem.lootTableItem(Items.GOLD_BLOCK).setWeight(10).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2))))
                                        .add(LootItem.lootTableItem(Items.POTION).setWeight(15).apply(SetPotionFunction.setPotion(Potions.LONG_NIGHT_VISION)))
                                        .add(LootItem.lootTableItem(FabulousItems.EMPTY_ADVANCED_MAP).setWeight(10))
                                        .add(EmptyLootItem.emptyItem().setWeight(5))
                        )
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.exactly(1))
                                        .add(LootItem.lootTableItem(Items.BURIED_MINESHAFT_MAP).setWeight(30).apply(
                                                                ExplorationMapFunction.makeExplorationMap(this.structures.getOrThrow(StructureTags.MINESHAFT))
                                                                        .setMapDecoration(MapDecorationTypes.MINESHAFT)
                                                                        .setZoom((byte) 1)
                                                                        .setSkipKnownStructures(false)

                                                        )
                                                        .apply(SetNameFunction.setName(Component.literal("Exploration Map"), SetNameFunction.Target.ITEM_NAME))
                                        )
                                        .add(LootItem.lootTableItem(Items.DESERT_VILLAGE_MAP).setWeight(30).apply(
                                                                ExplorationMapFunction.makeExplorationMap(this.structures.getOrThrow(StructureTags.ON_DESERT_VILLAGE_MAPS))
                                                                        .setMapDecoration(MapDecorationTypes.DESERT_VILLAGE)
                                                                        .setZoom((byte) 1)
                                                                        .setSkipKnownStructures(false)
                                                        )
                                                        .apply(SetNameFunction.setName(Component.literal("Exploration Map"), SetNameFunction.Target.ITEM_NAME))
                                        )
                                        .add(LootItem.lootTableItem(Items.BURIED_TRIAL_CHAMBERS_MAP).setWeight(10).apply(
                                                                ExplorationMapFunction.makeExplorationMap(this.structures.getOrThrow(StructureTags.ON_BURIED_TRIAL_CHAMBERS_MAPS))
                                                                        .setMapDecoration(MapDecorationTypes.TRIAL_CHAMBERS)
                                                                        .setZoom((byte) 1)
                                                                        .setSkipKnownStructures(false)
                                                        )
                                                        .apply(SetNameFunction.setName(Component.literal("Exploration Map"), SetNameFunction.Target.ITEM_NAME))
                                        )
                                        .add(LootItem.lootTableItem(Items.SAVANNA_VILLAGE_MAP).setWeight(30).apply(
                                                                ExplorationMapFunction.makeExplorationMap(this.structures.getOrThrow(StructureTags.ON_SAVANNA_VILLAGE_MAPS))
                                                                        .setMapDecoration(MapDecorationTypes.SAVANNA_VILLAGE)
                                                                        .setZoom((byte) 1)
                                                                        .setSkipKnownStructures(false)
                                                        )
                                                        .apply(SetNameFunction.setName(Component.literal("Exploration Map"), SetNameFunction.Target.ITEM_NAME))
                                        )
                        )
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.between(3, 5))
                                        .add(LootItem.lootTableItem(Items.STRING).setWeight(20).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))
                                        .add(LootItem.lootTableItem(Items.BREAD).setWeight(20).apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4))))
                                        .add(LootItem.lootTableItem(Items.GOLD_NUGGET).setWeight(20).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 12))))
                                        .add(LootItem.lootTableItem(Items.DARK_OAK_PLANKS).setWeight(20).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 5))))
                                        .add(LootItem.lootTableItem(Items.IRON_INGOT).setWeight(10).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))
                                        .add(EmptyLootItem.emptyItem().setWeight(10))
                        )
        );
        output.accept(
                ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(FabulousStructures.MODID, "chests/mining_rift_shaft")),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.between(3, 5))
                                        .add(LootItem.lootTableItem(Items.IRON_INGOT).setWeight(15).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 5))))
                                        .add(LootItem.lootTableItem(Items.GOLD_INGOT).setWeight(15).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 4))))
                                        .add(LootItem.lootTableItem(Items.REDSTONE).setWeight(15).apply(SetItemCountFunction.setCount(ContextIntProviders.between(4, 12))))
                                        .add(LootItem.lootTableItem(Items.EMERALD).setWeight(10).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 5))))
                                        .add(LootItem.lootTableItem(Items.DIAMOND).setWeight(5).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))
                                        .add(LootItem.lootTableItem(Items.COAL).setWeight(15).apply(SetItemCountFunction.setCount(ContextIntProviders.between(3, 8))))
                                        .add(LootItem.lootTableItem(Items.GLOW_BERRIES).setWeight(15).apply(SetItemCountFunction.setCount(ContextIntProviders.between(3, 7))))
                                        .add(LootItem.lootTableItem(Items.RAW_GOLD_BLOCK).setWeight(10).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2))))
                        )
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.between(1, 2))
                                        .add(LootItem.lootTableItem(Items.GOLDEN_APPLE).setWeight(20).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2))))
                                        .add(LootItem.lootTableItem(Items.ENCHANTED_GOLDEN_APPLE))
                                        .add(LootItem.lootTableItem(Items.BUCKET).setWeight(10))
                                        .add(LootItem.lootTableItem(Items.BOOK).setWeight(10).apply(EnchantRandomlyFunction.randomApplicableEnchantment(this.enchantments)))
                                        .add(LootItem.lootTableItem(Items.IRON_PICKAXE).setWeight(5).apply(EnchantRandomlyFunction.randomApplicableEnchantment(this.enchantments)))
                                        .add(EmptyLootItem.emptyItem().setWeight(4))
                        )

        );

    }

}
