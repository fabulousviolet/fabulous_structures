package com.violet.fabulousstructures.datagen;

import com.violet.fabulous_adventures.item.FabulousItems;
import com.violet.fabulousstructures.core.FabulousStructures;
import com.violet.fabulousstructures.map_decoration.FabulousMapDecorationTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.StructureTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.*;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.function.BiConsumer;

public record FabulousChestLoot(HolderLookup.Provider registries) implements LootTableSubProvider {

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        output.accept(
                ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(FabulousStructures.MODID, "chests/mining_rift_regular")),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(UniformGenerator.between(1.0F, 2.0F))
                                        .add(LootItem.lootTableItem(Items.GOLDEN_APPLE).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                                        .add(LootItem.lootTableItem(Items.ENCHANTED_GOLDEN_APPLE))
                                        .add(LootItem.lootTableItem(Items.NAME_TAG).setWeight(20))
                                        .add(LootItem.lootTableItem(Items.BUCKET).setWeight(10))
                                        .add(LootItem.lootTableItem(Items.BOOK).setWeight(10).apply(EnchantRandomlyFunction.randomApplicableEnchantment(this.registries)))
                                        .add(LootItem.lootTableItem(Items.GOLDEN_PICKAXE).setWeight(5).apply(EnchantRandomlyFunction.randomApplicableEnchantment(this.registries)))
                                        .add(EmptyLootItem.emptyItem().setWeight(5))
                        )
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(UniformGenerator.between(3.0F, 6.0F))
                                        .add(LootItem.lootTableItem(Items.IRON_INGOT).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 5.0F))))
                                        .add(LootItem.lootTableItem(Items.GOLD_INGOT).setWeight(10).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F))))
                                        .add(LootItem.lootTableItem(Items.REDSTONE).setWeight(5).apply(SetItemCountFunction.setCount(UniformGenerator.between(4.0F, 9.0F))))
                                        .add(LootItem.lootTableItem(Items.EMERALD).setWeight(5).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 5.0F))))
                                        .add(LootItem.lootTableItem(Items.DIAMOND).setWeight(3).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                                        .add(LootItem.lootTableItem(Items.COAL).setWeight(10).apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 8.0F))))
                                        .add(LootItem.lootTableItem(Items.BREAD).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F))))
                                        .add(LootItem.lootTableItem(Items.GLOW_BERRIES).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 6.0F))))
                                        .add(LootItem.lootTableItem(Items.DARK_OAK_LOG).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 5.0F))))
                                        .add(LootItem.lootTableItem(Items.RAW_GOLD_BLOCK).setWeight(3).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                        )
        );
        output.accept(
                ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(FabulousStructures.MODID, "chests/mining_rift_lodge")),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(UniformGenerator.between(1.0F, 3.0F))
                                        .add(LootItem.lootTableItem(Items.GOLDEN_APPLE).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                                        .add(LootItem.lootTableItem(Items.ENCHANTED_GOLDEN_APPLE))
                                        .add(LootItem.lootTableItem(Items.BOOK).setWeight(10).apply(EnchantRandomlyFunction.randomApplicableEnchantment(this.registries)))
                                        .add(LootItem.lootTableItem(Items.DIAMOND_PICKAXE).setWeight(2))
                                        .add(LootItem.lootTableItem(Items.IRON_PICKAXE).setWeight(10).apply(EnchantRandomlyFunction.randomApplicableEnchantment(this.registries)))
                                        .add(LootItem.lootTableItem(Items.WRITABLE_BOOK).setWeight(10))
                                        .add(LootItem.lootTableItem(Items.DIAMOND).setWeight(7).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F))))
                                        .add(LootItem.lootTableItem(Items.GOLD_BLOCK).setWeight(10).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                                        .add(LootItem.lootTableItem(Items.POTION).setWeight(15).apply(SetPotionFunction.setPotion(Potions.LONG_NIGHT_VISION)))
                                        .add(LootItem.lootTableItem(FabulousItems.EMPTY_ADVANCED_MAP).setWeight(10))
                                        .add(EmptyLootItem.emptyItem().setWeight(5))
                        )
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ConstantValue.exactly(1.0F))
                                        .add(LootItem.lootTableItem(Items.MAP).setWeight(30).apply(
                                                                ExplorationMapFunction.makeExplorationMap()
                                                                        .setDestination(StructureTags.MINESHAFT)
                                                                        .setMapDecoration(FabulousMapDecorationTypes.MINESHAFT)
                                                                        .setZoom((byte) 1)
                                                                        .setSkipKnownStructures(false)

                                                        )
                                                        .apply(SetNameFunction.setName(Component.literal("Exploration Map"), SetNameFunction.Target.ITEM_NAME))
                                        )
                                        .add(LootItem.lootTableItem(Items.MAP).setWeight(30).apply(
                                                                ExplorationMapFunction.makeExplorationMap()
                                                                        .setDestination(StructureTags.ON_DESERT_VILLAGE_MAPS)
                                                                        .setMapDecoration(MapDecorationTypes.DESERT_VILLAGE)
                                                                        .setZoom((byte) 1)
                                                                        .setSkipKnownStructures(false)
                                                        )
                                                        .apply(SetNameFunction.setName(Component.literal("Exploration Map"), SetNameFunction.Target.ITEM_NAME))
                                        )
                                        .add(LootItem.lootTableItem(Items.MAP).setWeight(10).apply(
                                                                ExplorationMapFunction.makeExplorationMap()
                                                                        .setDestination(StructureTags.ON_TRIAL_CHAMBERS_MAPS)
                                                                        .setMapDecoration(MapDecorationTypes.TRIAL_CHAMBERS)
                                                                        .setZoom((byte) 1)
                                                                        .setSkipKnownStructures(false)
                                                        )
                                                        .apply(SetNameFunction.setName(Component.literal("Exploration Map"), SetNameFunction.Target.ITEM_NAME))
                                        )
                                        .add(LootItem.lootTableItem(Items.MAP).setWeight(30).apply(
                                                                ExplorationMapFunction.makeExplorationMap()
                                                                        .setDestination(StructureTags.ON_SAVANNA_VILLAGE_MAPS)
                                                                        .setMapDecoration(MapDecorationTypes.SAVANNA_VILLAGE)
                                                                        .setZoom((byte) 1)
                                                                        .setSkipKnownStructures(false)
                                                        )
                                                        .apply(SetNameFunction.setName(Component.literal("Exploration Map"), SetNameFunction.Target.ITEM_NAME))
                                        )
                        )
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(UniformGenerator.between(3.0F, 5.0F))
                                        .add(LootItem.lootTableItem(Items.STRING).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F))))
                                        .add(LootItem.lootTableItem(Items.BREAD).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F))))
                                        .add(LootItem.lootTableItem(Items.GOLD_NUGGET).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 12.0F))))
                                        .add(LootItem.lootTableItem(Items.DARK_OAK_PLANKS).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 5.0F))))
                                        .add(LootItem.lootTableItem(Items.IRON_INGOT).setWeight(10).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F))))
                                        .add(EmptyLootItem.emptyItem().setWeight(10))
                        )
        );
        output.accept(
                ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(FabulousStructures.MODID, "chests/mining_rift_shaft")),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(UniformGenerator.between(3.0F, 5.0F))
                                        .add(LootItem.lootTableItem(Items.IRON_INGOT).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 5.0F))))
                                        .add(LootItem.lootTableItem(Items.GOLD_INGOT).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 4.0F))))
                                        .add(LootItem.lootTableItem(Items.REDSTONE).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(4.0F, 12.0F))))
                                        .add(LootItem.lootTableItem(Items.EMERALD).setWeight(10).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 5.0F))))
                                        .add(LootItem.lootTableItem(Items.DIAMOND).setWeight(5).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F))))
                                        .add(LootItem.lootTableItem(Items.COAL).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 8.0F))))
                                        .add(LootItem.lootTableItem(Items.GLOW_BERRIES).setWeight(15).apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 7.0F))))
                                        .add(LootItem.lootTableItem(Items.RAW_GOLD_BLOCK).setWeight(10).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                        )
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(UniformGenerator.between(1.0F, 2.0F))
                                        .add(LootItem.lootTableItem(Items.GOLDEN_APPLE).setWeight(20).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                                        .add(LootItem.lootTableItem(Items.ENCHANTED_GOLDEN_APPLE))
                                        .add(LootItem.lootTableItem(Items.BUCKET).setWeight(10))
                                        .add(LootItem.lootTableItem(Items.BOOK).setWeight(10).apply(EnchantRandomlyFunction.randomApplicableEnchantment(this.registries)))
                                        .add(LootItem.lootTableItem(Items.IRON_PICKAXE).setWeight(5).apply(EnchantRandomlyFunction.randomApplicableEnchantment(this.registries)))
                                        .add(EmptyLootItem.emptyItem().setWeight(4))
                        )

        );

    }
}
